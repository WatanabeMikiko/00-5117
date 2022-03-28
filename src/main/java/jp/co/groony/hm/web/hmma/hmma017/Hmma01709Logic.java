package jp.co.groony.hm.web.hmma.hmma017;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KarteDao;
import jp.co.groony.hm.dao.KarteFeatureBeautyDiagnosisDao;
import jp.co.groony.hm.dao.KarteSettingDao;
import jp.co.groony.hm.dao.ReservationDetailsDao;
import jp.co.groony.hm.dto.DisKojinKokyakuItemDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KarteDto;
import jp.co.groony.hm.dto.KarteFeatureBeautyDiagnosisDto;
import jp.co.groony.hm.dto.KarteSettingDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 顧客個人詳細（電子カルテ）ロジック
 * @author shirokawa
 */
public class Hmma01709Logic extends Hmma017Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 予約明細Dao
	 */
	public ReservationDetailsDao reservationDetailsDao;

	/**
	 * カルテ設定DAO
	 */
	public KarteSettingDao karteSettingDao;

	/**
	 * カルテ情報 DAO
	 */
	public KarteDao karteDao;

	/**
	 * 電子カルテビューティー診断情報Dao
	 */
	public KarteFeatureBeautyDiagnosisDao karteFeatureBeautyDiagnosisDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

//	/**
//	 * 顧客項目取得
//	 *
//	 * @return 新規は項目データ初期化 更新はＤＢデータ取得
//	 */
//	public KokyakuDto getKokyakuDspData(final Integer companyCd, final Integer kokyakuCd) {
//
//		return this.kokyakuDao.selectByIdDsp(companyCd, kokyakuCd);
//	}

	/**
	 * 全項目表示設定
	 * @param page
	 */
	public DisKojinKokyakuItemDto itemAllTrue( final Hmma01709Page page ){

		DisKojinKokyakuItemDto itemDto = new DisKojinKokyakuItemDto();

		itemDto.setDkoKokyakuGrp(true);
		itemDto.setDkoRegDate(true);
		itemDto.setDkoTantou(true);
		itemDto.setDkoName(true);
		itemDto.setDkoFurigana(true);
		itemDto.setDkoKeisyo(true);
		itemDto.setDkoSex(true);
		itemDto.setDkoBType(true);
		itemDto.setDkoPostNo(true);
		itemDto.setDkoAdd(true);
		itemDto.setDkoAddress(true);
		itemDto.setDkoBirthday(true);
		itemDto.setDkoTel(true);
		itemDto.setDkoMTel(true);
		itemDto.setDkoFax(true);
		itemDto.setDkoHpUrl(true);
		itemDto.setDkoMailAddress(true);
		itemDto.setDkoKaiinNo(true);
		itemDto.setDkoSyokugyo(true);
		itemDto.setDkoKinmuSakiMei(true);
		itemDto.setDkoBusyo(true);
		itemDto.setDkoYakus(true);
		itemDto.setDkoKinmuSakiAdd(true);
		itemDto.setDkoKinmuSakiTel(true);
		itemDto.setDkoBikou(true);

		return itemDto;

	}

	/**
	 * クレジットカード消込使用状態取得
	 * @author t.minamikawa
	 *
	 * @param companyCd  会社コード
	 * @return
	 */
	public boolean getCardReconciliationUse(Integer companyCd) {
		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(companyCd);
		if (posSystemManageCompanyDto != null && posSystemManageCompanyDto.getCardReconciliationFlag() != null) {
			return posSystemManageCompanyDto.getCardReconciliationFlag();
		} else {
			return false;
		}
	}

	/**
	 * 予約のある年リストを取得
	 * @param companyCd
	 * @param tenpoGroup
	 * @param kaiinNo
	 * @return
	 */
	public List<FormListDto> getReservationYear(Integer companyCd, String kaiinNo){
		List<Integer> yearList = this.reservationDao.selectReservationYearByKaiinNo(companyCd, kaiinNo);
		List<FormListDto> formYearList = new ArrayList<FormListDto>();
		if(yearList != null && yearList.size() > 0){
			for(Integer year : yearList){
				formYearList.add(new FormListDto(year.toString(), year.toString()));
			}
		}else{
			Integer year = Integer.valueOf(GrDate.getNowYear());
			formYearList.add(new FormListDto(year.toString(), year.toString()));
		}

		return formYearList;
	}

	/**
	 * 予約リストの全件数を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param kaiinNo
	 * @param year
	 * @return
	 */
	public Integer selectCountReservationList(Integer companyCd, Integer officeCd, String kaiinNo, Integer year){
		return this.reservationDao.selectCountYearKarteReservation(companyCd, officeCd, kaiinNo, year);
	}

	/**
	 * 予約リストを取得する
	 * @param companyCd
	 * @param officeCd
	 * @param kaiinNo
	 * @param year
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	public List<ReservationDto> selectReservationList(Integer companyCd, Integer officeCd, String kaiinNo, Integer year, int dispCntFrom, int dispCnt){

		List<ReservationDto> reservationList = this.reservationDao.selectYearKarteReservation(companyCd, officeCd, kaiinNo, year, dispCntFrom, dispCnt);

		for(ReservationDto reservation : reservationList){
			List<ReservationDetailsDto> reservationDetailsList = this.reservationDetailsDao.selectGoodsByReservation(reservation.getCompanyCd(), reservation.getOfficeCd(), reservation.getTermId(), reservation.getReservationCd(), true);
			reservation.setReservationDetailsItems(reservationDetailsList);
		}

		return reservationList;
	}

	/**
	 * 店舗のカルテ種別を取得する
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public Integer selectKarteType(Integer companyCd, Integer officeCd){
		KarteSettingDto karteSetting = this.karteSettingDao.selectKarteSetting(companyCd, officeCd);
		return karteSetting.getKarteType();
	}

	/**
	 * カルテ情報を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public KarteDto selectKarte(Integer companyCd, Integer officeCd, String termId, Long reservationCd){
		return this.karteDao.selectKarte(companyCd, officeCd, termId, reservationCd);
	}

	/**
	 * 電子カルテビューティー診断一覧を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public List<KarteFeatureBeautyDiagnosisDto> selectKarteFeatureBeautyDiagnosis(Integer companyCd, Integer officeCd, String termId, Long reservationCd){

		//ベースにするデータを取得
		List<KarteFeatureBeautyDiagnosisDto> baseList = this.karteFeatureBeautyDiagnosisDao.selectKarteFeatureBeautyDiagnosisDispList(companyCd, officeCd, termId, reservationCd);

		//回答用リスト
		List<KarteFeatureBeautyDiagnosisDto> retList = new ArrayList<KarteFeatureBeautyDiagnosisDto>();

		for(KarteFeatureBeautyDiagnosisDto baseDto : baseList) {

			if(baseDto.getDetailsCategoryCd() != null) {
				if(baseDto.getDetailsCategoryCd() == 0) {
					//フリー回答の場合
					baseDto.setDetailsDisplay(replaceNewLineToBrTag(baseDto.getDetailsTextFreeAnswer()));
				}else {
					//フリー回答以外の場合
					baseDto.setDetailsDisplay(baseDto.getDetailsCategoryName());
				}
			}

			//回答用リストに追加済みか調べる
			boolean existFlag = false;
			for(KarteFeatureBeautyDiagnosisDto retDto : retList) {
				if(baseDto.getTitleCategoryCd().equals(retDto.getTitleCategoryCd())) {
					//回答用リストに追加済みの場合、小項目表示用に今回の値を追記する
					existFlag = true;
					retDto.setDetailsDisplay(retDto.getDetailsDisplay() + "、" + baseDto.getDetailsDisplay());
					break;
				}
			}

			//回答用リストに存在しなかった場合追加する
			if(!existFlag) {
				retList.add(baseDto);
			}

		}

		return retList;
	}

	/**
	 * 改行を<br/>に置換する
	 * @param val
	 * @return
	 */
	public String replaceNewLineToBrTag(String val){
		if(val == null)return null;
		return val.replace("\r\n", "\n").replace("\n", "<br/>");
	}

	/**
	 * 画像取得
	 * @param companyCd
	 * @param officeCd
	 * @param imageServerSaveFlag
	 * @param imagePath
	 * @param type
	 * @param sex
	 * @param index
	 * @return
	 */
	public String getImage(Integer companyCd, Integer officeCd, boolean imageServerSaveFlag, String imagePath, int type, String sex, int index){
		if(imageServerSaveFlag){
			//サーバ保存の場合
			if(!GrStr.isBlank(imagePath)){
				//画像が設定されている場合はその画像を表示
				return this.getKarteImage(companyCd, officeCd, imagePath);
			}else{
				//画像が設定されていない場合はデフォルト画像を表示
				return this.hmCommonLogic.getKarteDefaultImage(type, sex, index);
			}
		}else{
			//ローカル保存の場合はローカル保存用の画像を表示
			return "../../../img/karteimage/noimg_local.jpg";
		}
	}

	/**
	 * カルテ画像取得
	 * @param companyCd
	 * @param officeCd
	 * @param imagePath
	 * @return
	 */
	private String getKarteImage(Integer companyCd, Integer officeCd, String imagePath){
		try{
			String hmdataPath =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator;
			String karteImagePath =
				HmConst.COMPANY_FOLDER_NAME +
				File.separator  +
				companyCd.toString() +
				File.separator  +
				HmConst.OFFICE_FOLDER_NAME +
				File.separator  +
				officeCd.toString() +
				File.separator  +
				HmConst.TABLET_HISTORY_FOLDER_NAME +
				File.separator +
				imagePath;
			if(GrFile.isExistFile(hmdataPath + karteImagePath)){
				return "hmma017A5.html?printType=2&dataPath=" + karteImagePath + "&newwindow=true";
			}else{
				return "../../../img/karteimage/noimg.jpg";
			}
		}catch(Exception e){
			return "../../../img/karteimage/noimg.jpg";
		}
	}

	/**
	 * 店舗リスト取得
	 * スーパークラスのメソッドをオーバーライドした理由は、isLimitedDisplayKokyaku1 == true の時に実行するメソッドを変更したいため
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザーＩＤ
	 * @param isLimitadDisplayKokyaku1 限定検索設定
	 * @return 店舗リスト
	 */
	public List<FormListDto> getOfficeList(final Integer companyCd, String haUserId, boolean isLimitedDisplayKokyaku1) {

		// フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		// 販促ユーザ取得
		List<OfficeDto> officeDtoList = null;

		//[RINX] 顧客の参照範囲を店舗グループに限定
		if (isLimitedDisplayKokyaku1) {
			officeDtoList = this.officeDao.selectByUserId3(companyCd, haUserId); // ここで実行するメソッドを変更したいため、getOfficeList をオーバーライドした
		} else {
			officeDtoList = this.officeDao.selectByCoCd(companyCd);
		}

		for (OfficeDto officeDto : (List<OfficeDto>) officeDtoList) {
			if (!GrStr.isBlank(officeDto.getOfNameShort())) {
				final FormListDto fldto = new FormListDto(officeDto.getOfNameShort(),
						officeDto.getOfficeCd().toString());
				formList.add(fldto);
			} else {
				final FormListDto fldto = new FormListDto(officeDto.getOfName(), officeDto.getOfficeCd().toString());
				formList.add(fldto);
			}
		}

		return formList;
	}

	/**
	 * カルテ画像一覧情報を取得
	 * パラメータの設定の最大画像数まで取得
	 * @param karte
	 * @param companyCd
	 * @return
	 */
	public ArrayList< HashMap<String, Object>> getKarteImgInfo(KarteDto karte, Integer companyCd) {
		ArrayList< HashMap<String, Object>> karteList = new ArrayList< HashMap<String, Object>>();
		//パラメータより最大画像数を取得
		int maxCnt = Integer.parseInt(this.hmCommonLogic.getStrParam(companyCd, null, "karte.imeges.count"));

		//karteDtoのカルテ画像パスとLM表示フラグをリスト化
		//カルテ画像１
		if(karte.getImagePath1() != null){
			HashMap<String, Object> map = new HashMap<String, Object>();
			map.put("path", karte.getImagePath1());
			map.put("dispFlag", karte.isImage1LiveMembersDispFlag());
			karteList.add(map);
		}else {
			//カルテ画像１～４ではデフォルト画像があるためパスを空で入れる
			HashMap<String, Object> map = new HashMap<String, Object>();
			map.put("path", "");
			map.put("dispFlag", karte.isImage1LiveMembersDispFlag());
			karteList.add(map);
		}
		//カルテ画像２
		if(karte.getImagePath2() != null){
			HashMap<String, Object> map = new HashMap<String, Object>();
			map.put("path", karte.getImagePath2());
			map.put("dispFlag", karte.isImage2LiveMembersDispFlag());
			karteList.add(map);
		}else {
			HashMap<String, Object> map = new HashMap<String, Object>();
			map.put("path", "");
			map.put("dispFlag", karte.isImage2LiveMembersDispFlag());
			karteList.add(map);
		}
		//カルテ画像３
		if(karte.getImagePath3() != null){
			HashMap<String, Object> map = new HashMap<String, Object>();
			map.put("path", karte.getImagePath3());
			map.put("dispFlag", karte.isImage3LiveMembersDispFlag());
			karteList.add(map);
		}else {
			HashMap<String, Object> map = new HashMap<String, Object>();
			map.put("path", "");
			map.put("dispFlag", karte.isImage3LiveMembersDispFlag());
			karteList.add(map);
		}
		//カルテ画像４
		if(karte.getImagePath4() != null){
			HashMap<String, Object> map = new HashMap<String, Object>();
			map.put("path", karte.getImagePath4());
			map.put("dispFlag", karte.isImage4LiveMembersDispFlag());
			karteList.add(map);
		}else {
			HashMap<String, Object> map = new HashMap<String, Object>();
			map.put("path", "");
			map.put("dispFlag", karte.isImage4LiveMembersDispFlag());
			karteList.add(map);
		}
		//カルテ画像５～５０
		for (int i = 5 ; i <= maxCnt ; i++) {
			if (karte.getImagePath(i) != null){
				HashMap<String, Object> map = new HashMap<String, Object>();
				map.put("path", karte.getImagePath(i));
				map.put("dispFlag", karte.isImageLiveMembersDispFlag(i));
				karteList.add(map);
			}
		}

		return karteList;
	}


	/**
	 * カルテ画像のパスを一覧取得
	 * ネストしたリストで取得。４列複数行表示に使用
	 * @param karteImgInfoList
	 * @return
	 */
	public List<List<String>> getKarteImgPathList(ArrayList< HashMap<String, Object>> karteImgInfoList) {

		//カルテ画像総数
		int karteCount = (karteImgInfoList.size());

		//カルテ画像を４列表示するために画像総数から除算して切り上げし、必要行数を算出する
		int row = (int)Math.ceil(karteCount / 4.0);
		//親リスト
		List<List<String>> parentArray = new ArrayList<List<String>>();
		for (int i = 1; i <= row; i++){
			//子リスト
			List<String> childArray = new ArrayList<String>();

			for (int j = 1; j <= 4 ; j++){
				//カルテ画像のパスリストのインデックス算出
				int k = 4*i-(4-j)-1;
				//カルテ画像総数まで入れ込む
				if (k <= karteCount-1){
					HashMap<String, Object> map = karteImgInfoList.get(k);
					childArray.add((String) map.get("path"));

				} else{
					//カルテ画像総数を超えるようなら終了
					break;
				}
			}
			parentArray.add(childArray);
		}
		return parentArray;
	}

}
