package jp.co.groony.hm.web.hmml;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;

import org.apache.log4j.Logger;
import org.krysalis.barcode4j.impl.upcean.EAN13Bean;
import org.krysalis.barcode4j.impl.upcean.EAN13LogicImpl;
import org.krysalis.barcode4j.output.bitmap.BitmapCanvasProvider;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ChangeDateTimeDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuLmappRegistrationDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.ChangeDateTimeDto;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

public class HmmlAppLogic extends HmmlLogic{

	/**
	 * 営業所・店舗DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 営業時間Dao
	 */
	public ChangeDateTimeDao changeDateTimeDao;

	/**
	 * 顧客LiveMembersアプリ登録情報DAO
	 */
	public KokyakuLmappRegistrationDao kokyakuLmappRegistrationDao;

	/**
	 * 顧客マスタDao
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * ログイン処理（顧客コードから）
	 * ※ログインに失敗した場合はメッセージ例外を返却します。
	 *  SRuntimeException("Wapp0005") : ログインID未登録
	 *  SRuntimeException("Wapp0006") : パスワードが異なる
	 *  @param 顧客コード
	 *  @param パスワード
	 * @return ログインユーザ情報
	 * @throws SRuntimeException
	 */
	public KokyakuLoginDto loginProcByKokyakuCd(Integer kokyakuCd, String password) throws SRuntimeException {

		//パスワード入力必須チェック
		if(null == kokyakuCd || null == password){
			throw new SRuntimeException("Wapp0009");
		}

		//顧客コードからユーザ取得
		KokyakuLoginDto kyaDto = this.kokyakuLoginDao.selectByKokyakuCd(kokyakuCd);

		if(kyaDto == null){
			// 未登録
			throw new SRuntimeException("Wapp0005");
		}
		if(true != password.equals(kyaDto.getKyaPass())) {
			// ログイン失敗
			throw new SRuntimeException("Wapp0006");
		}

		return kyaDto;
	}

	/**
	 * ログイン処理（顧客LiveMembersアプリ登録情報から）
	 *  ※ログインに失敗した場合はメッセージ例外を返却します。
	 *  SRuntimeException("Wapp0009") : 入力必須チェック
	 *  SRuntimeException("Wapp5021") : ログインID未登録
	 *  SRuntimeException("Wapp0006") : パスワードが異なる
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @param appPassword
	 * @return
	 * @throws SRuntimeException
	 */
	public KokyakuLoginDto loginProcByCompanyCdOfficeCdKokyakuCdAppPassword(Integer companyCd, Integer officeCd, Integer kokyakuCd, String appPassword) throws SRuntimeException {

		//入力必須チェック
		if(null == companyCd || null == officeCd || null == kokyakuCd || null == appPassword){
			throw new SRuntimeException("Wapp0009");
		}

		if(!this.isLmAppUseFlag(companyCd, kokyakuCd)) {
			//LMアプリ利用不可
			throw new SRuntimeException("Wapp5021");
		}

		KokyakuLmappRegistrationDto klr = this.kokyakuLmappRegistrationDao.selectByIdExcludeDeleteFlag(companyCd, officeCd, kokyakuCd, appPassword);

		if(klr == null) {
			//顧客LiveMembersアプリ登録情報なし
			throw new SRuntimeException("Wapp5021");
		}

		if(!HmConst.KOKYAKU_LMAPP_REGISTRATION_USE.equals(klr.getAppStatusKbn())) {
			//アプリ状態区分 利用中以外
			throw new SRuntimeException("Wapp5021");
		}

		//顧客コードからユーザ取得
		KokyakuLoginDto kyaDto = this.kokyakuLoginDao.selectByCoKyaNo(klr.getCompanyCd(), klr.getKokyakuCd());

		if(kyaDto == null){
			// 未登録
			throw new SRuntimeException("Wapp0005");
		}

		kyaDto.setOfficeCd(klr.getOfficeCd());

		return kyaDto;
	}

	/**
	 * 店舗取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public OfficeDto getOffice(Integer companyCd, Integer officeCd){
		return this.officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);
	}

	/**
	 * 営業設定から定休日を作成する
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public String getTeikilyuubi(Integer companyCd, Integer officeCd){

		List<ChangeDateTimeDto> cdtList = this.changeDateTimeDao.selectByOfficeCd(companyCd, officeCd);

		List<String> weekList = new ArrayList<String>();
		weekList.add(HmConst.WEEK_MONDAY);
		weekList.add(HmConst.WEEK_TUESDAY);
		weekList.add(HmConst.WEEK_WEDNESDAY);
		weekList.add(HmConst.WEEK_THURSDAY);
		weekList.add(HmConst.WEEK_FRIDAY);
		weekList.add(HmConst.WEEK_SATURDAY);
		weekList.add(HmConst.WEEK_SUNDAY);

		StringBuilder ret = new StringBuilder();

		for(String week : weekList){
			for(ChangeDateTimeDto cdtDto : cdtList){
				if(week.equals(cdtDto.getCdtWeekCd())){
					if(cdtDto.getTeikyuFlg() || cdtDto.isTeikyuFirstFlg() || cdtDto.isTeikyuSecondFlg() || cdtDto.isTeikyuThirdFlg() || cdtDto.isTeikyuFourthFlg() || cdtDto.isTeikyuFifthFlg()){
						if(HmConst.WEEK_MONDAY.equals(cdtDto.getCdtWeekCd())){
							ret.append("月");
						}else if(HmConst.WEEK_TUESDAY.equals(cdtDto.getCdtWeekCd())){
							ret.append("火");
						}else if(HmConst.WEEK_WEDNESDAY.equals(cdtDto.getCdtWeekCd())){
							ret.append("水");
						}else if(HmConst.WEEK_THURSDAY.equals(cdtDto.getCdtWeekCd())){
							ret.append("木");
						}else if(HmConst.WEEK_FRIDAY.equals(cdtDto.getCdtWeekCd())){
							ret.append("金");
						}else if(HmConst.WEEK_SATURDAY.equals(cdtDto.getCdtWeekCd())){
							ret.append("土");
						}else if(HmConst.WEEK_SUNDAY.equals(cdtDto.getCdtWeekCd())){
							ret.append("日");
						}
						if(cdtDto.getTeikyuFlg()){
							ret.append("曜日毎週");
						}else if(cdtDto.isTeikyuFirstFlg() || cdtDto.isTeikyuSecondFlg() || cdtDto.isTeikyuThirdFlg() || cdtDto.isTeikyuFourthFlg() || cdtDto.isTeikyuFifthFlg()){
							ret.append("曜日");
							if(cdtDto.isTeikyuFirstFlg()){
								ret.append("第1");
							}
							if(cdtDto.isTeikyuSecondFlg()){
								ret.append("第2");
							}
							if(cdtDto.isTeikyuThirdFlg()){
								ret.append("第3");
							}
							if(cdtDto.isTeikyuFourthFlg()){
								ret.append("第4");
							}
							if(cdtDto.isTeikyuFifthFlg()){
								ret.append("第5");
							}
						}
						ret.append("\r\n");
					}
					break;
				}
			}
		}

		return ret.toString();
	}

	/**
	 * 営業設定から営業時間を作成する
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public String getEigiyouJikan(Integer companyCd, Integer officeCd){

		List<ChangeDateTimeDto> cdtList = this.changeDateTimeDao.selectByOfficeCd(companyCd, officeCd);

		List<String> weekList = new ArrayList<String>();
		weekList.add(HmConst.WEEK_MONDAY);
		weekList.add(HmConst.WEEK_TUESDAY);
		weekList.add(HmConst.WEEK_WEDNESDAY);
		weekList.add(HmConst.WEEK_THURSDAY);
		weekList.add(HmConst.WEEK_FRIDAY);
		weekList.add(HmConst.WEEK_SATURDAY);
		weekList.add(HmConst.WEEK_SUNDAY);

		StringBuilder ret = new StringBuilder();

		for(String week : weekList){
			for(ChangeDateTimeDto cdtDto : cdtList){
				if(week.equals(cdtDto.getCdtWeekCd())){
					if(HmConst.WEEK_MONDAY.equals(cdtDto.getCdtWeekCd())){
						ret.append("月");
					}else if(HmConst.WEEK_TUESDAY.equals(cdtDto.getCdtWeekCd())){
						ret.append("火");
					}else if(HmConst.WEEK_WEDNESDAY.equals(cdtDto.getCdtWeekCd())){
						ret.append("水");
					}else if(HmConst.WEEK_THURSDAY.equals(cdtDto.getCdtWeekCd())){
						ret.append("木");
					}else if(HmConst.WEEK_FRIDAY.equals(cdtDto.getCdtWeekCd())){
						ret.append("金");
					}else if(HmConst.WEEK_SATURDAY.equals(cdtDto.getCdtWeekCd())){
						ret.append("土");
					}else if(HmConst.WEEK_SUNDAY.equals(cdtDto.getCdtWeekCd())){
						ret.append("日");
					}
					ret.append("曜日");
					ret.append(GrDate.timeToStr(cdtDto.getCdtStartTime(), "HH:mm"));
					ret.append("～");
					ret.append(GrDate.timeToStr(cdtDto.getCdtEndTime(), "HH:mm"));
					ret.append("\r\n");
					break;
				}
			}
		}

		return ret.toString();
	}

	/**
	 * ページクラスのPageScopeとSubapplicationScopeの内容をバックアップする
	 * @param cls
	 * @param page
	 * @return
	 */
	public <T extends HmmlPage> HashMap<String, Object> backupPage(Class<T> cls, T page) {

		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put("pageClassName", cls.getName());

		this.backupPageField(cls, page, map);

		return map;
	}

	/**
	 * ページのメンバをmapにセットする
	 * @param cls
	 * @param page
	 * @param map
	 */
	private void backupPageField(Class<?> cls, Object page, HashMap<String, Object> map) {

		Class<?> superCls = cls.getSuperclass();
		if(superCls != null) {
			this.backupPageField(superCls, page, map);
		}

		boolean setFlag;
		for (Field field : cls.getDeclaredFields()) {
			setFlag = false;
			Annotation[] annotationArray = field.getAnnotations();
			for(Annotation annotation : annotationArray) {
				if(annotation instanceof PageScope
						|| annotation instanceof SubapplicationScope) {
					setFlag = true;
					break;
				}
			}
			if(setFlag) {
				try {
					if(field.get(page) != null) {
						map.put(field.getName(), field.get(page));
					}
				} catch (Exception e) {
				}
			}
		}

	}

	/**
	 * ページクラスのPageScopeとSubapplicationScopeの内容をバックアップから復元する
	 * @param cls
	 * @param page
	 * @param map
	 */
	public <T extends HmmlPage> void restorePage(Class<T> cls, T page, HashMap<String, Object> map) {

		if(!cls.getName().equals(map.get("pageClassName"))) {
			return;
		}

		this.restorePageField(cls, page, map);

	}

	/**
	 * mapからページのメンバにセットする
	 * @param cls
	 * @param page
	 * @param map
	 */
	private void restorePageField(Class<?> cls, Object page, HashMap<String, Object> map) {

		Class<?> superCls = cls.getSuperclass();
		if(superCls != null) {
			this.restorePageField(superCls, page, map);
		}

		boolean setFlag;
		for (Field field : cls.getDeclaredFields()) {
			setFlag = false;
			Annotation[] annotationArray = field.getAnnotations();
			for(Annotation annotation : annotationArray) {
				if(annotation instanceof PageScope
						|| annotation instanceof SubapplicationScope) {
					setFlag = true;
					break;
				}
			}
			if(setFlag) {
				try {
					field.set(page, map.get(field.getName()));
				} catch (Exception e) {
				}
			}
		}

	}

	/**
	 * LMアプリ使用可能フラグ取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public boolean isLmAppUseFlag(Integer companyCd, Integer kokyakuCd) {
		return this.kokyakuDao.isLmAppUseFlag(companyCd, kokyakuCd);
	}

	/**
	 * 顧客バーコードのイメージ取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public String getKokyakuBarCodeImgUrl(Integer companyCd, Integer kokyakuCd, Logger clog) {

		String strKokyakuCd = new DecimalFormat("0000000000").format(kokyakuCd);
		if(strKokyakuCd.length() != 10) {
			clog.error("バーコード画像作成時、顧客コード10桁以外 kokyakuCd:" + kokyakuCd + " strKokyakuCd:" + strKokyakuCd + " strKokyakuCd.length():" + strKokyakuCd.length());
			return null;
		}

		String barcodeFirst2Digits = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.PATIENT_REGISTRATION_CARD_BARCODE_FIRST_2_DIGITS);

		if(barcodeFirst2Digits == null || barcodeFirst2Digits.length() != 2 || !Pattern.compile("\\A\\d{2}\\z").matcher(barcodeFirst2Digits).find()) {
			clog.warn("バーコード画像作成時、パラメータの発行バーコード先頭2桁が不正 barcodeFirst2Digits:" + barcodeFirst2Digits);
			return null;
		}

		String barcodeValue = barcodeFirst2Digits + strKokyakuCd;
		if(barcodeValue.length() != 12) {
			clog.error("バーコード画像作成時、バーコードデータ12桁以外 barcodeValue:" + barcodeValue + " barcodeValue.length():" + barcodeValue.length());
			return null;
		}

		try {
			EAN13LogicImpl.validateMessage(barcodeValue);
			String calcCheckDigit = String.valueOf(EAN13LogicImpl.calcChecksum(barcodeValue));
			barcodeValue += calcCheckDigit;
			EAN13LogicImpl.validateMessage(barcodeValue);
		}catch(Exception e) {
			clog.warn("バーコード画像作成時、チェックデジット付与エラー barcodeValue:" + barcodeValue, e);
			return null;
		}

		clog.debug("バーコード画像作成時、バーコード値 barcodeValue:" + barcodeValue);

		String imgUrl = null;

		try {
			String path =
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.LM_BARCODEIMG_TEMP_FOLDER_NAME + File.separator;
			GrFile.makeDirectory(path);

			File file = new File(path + barcodeValue + ".png");
			if(file.exists()) {
				file.delete();
			}

			EAN13Bean barcodeBean = new EAN13Bean();
			barcodeBean.setHeight(8d);

			FileOutputStream outputStream = new FileOutputStream(file);
			BitmapCanvasProvider canvas = new BitmapCanvasProvider(outputStream, "image/x-png", 640, BufferedImage.TYPE_BYTE_BINARY, false, 0);
			barcodeBean.generateBarcode(canvas, barcodeValue);
			canvas.finish();
			outputStream.close();

			imgUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
					HmConst.LM_BARCODEIMG_TEMP_FOLDER_NAME + "/" +
					barcodeValue + ".png";

		}catch(Exception e) {
			clog.error("バーコード画像作成時にエラーが発生しました。", e);
		}

		return imgUrl;
	}

}
