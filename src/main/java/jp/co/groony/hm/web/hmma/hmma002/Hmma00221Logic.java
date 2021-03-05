/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma002;


import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;
import jp.co.groony.hm.logic.OutsideKokyakuRezeptLinkLogic;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 管理者情報の編集画面
 * @author ikemoto
 *
 */
public class Hmma00221Logic extends HmmaLogic {

	/**
	 * 会社情報格納DAOクラス
	 */
	public CompanyDao companyDao;

	/**
	 * 営業所情報格納DAOクラス
	 */
	public OfficeDao officeDao;

	/**
	 * 購入サービス格納DAOクラス
	 */
	public KounyuServiceDao kounyuServiceDao;

	/**
	 * 店舗情報格納DAOクラス
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 店舗マッピング情報格納DAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;

	/**
	 * POS管理DAO
	 */
	public PosSystemManageDao posSystemManageDao;

	/**
	 * 商品明細DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 他社レセコン csv顧客連携ロジック
	 */
	public OutsideKokyakuRezeptLinkLogic outsideKokyakuRezeptLinkLogic;

	/**
	 * 会社情報の取得
	 *
	 */
	public CompanyDto getCoInfo( Integer companyCd ) {
		return companyDao.selectById(companyCd);
	}

	/**
	 * 購入したサービスを取得
	 */
	public KounyuServiceDto getBuyPosService(Integer companyCd){
		return kounyuServiceDao.selectByGetPosId(companyCd);
	}

	/**
	 * 営業所情報の取得
	 *
	 */
	public List<OfficeDto> getOfficeInfo( Integer companyCd ) {
		return officeDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 店舗グループの「全店」の行を取得
	 */
	public TenpoGroupDto selectTenpoGroupKbn(Integer companyCd)
	{
		return tenpoGroupDao.selectTenpoGroupKbn(companyCd);
	}

	/**
	 * 自社情報の更新、営業所の登録、更新削除を行う。
	 * @throws IOException
	 */
	public void update(Hmma00221Page page) throws IOException {

		if (page.coDto == null) {
        	page.coDto = this.getCoInfo(page.getHansokuUserDto().getCompanyCd());
		}

    	//社名
    	page.coDto.setCoSyaMei(page.coSyaMei);
    	//頭文字
		if (!GrStr.isBlank(page.coFurigana)) {
			page.coKashira = GrStr.zenkakuHiraganaToZenkakuKatakana(page.coFurigana);
			page.coKashira = page.coKashira.substring(0, 1);
		}
    	page.coDto.setCoKashira(page.coKashira);
    	//フリガナ
    	page.coDto.setCoFurigana(page.coFurigana);
    	//メールアドレス
    	page.coDto.setCoMailAddress(page.coMailAddress);
    	//郵便番号１
    	page.coDto.setCoPostNo1(page.coPostNo1);
//    	//郵便番号２
//    	page.coDto.setCoPostNo2(page.coPostNo2);
    	//都道府県コード
    	page.coDto.setCoAddCd(page.coAddCd);
    	//住所１
    	page.coDto.setCoAddress1(page.coAddress1);
    	//住所２
    	page.coDto.setCoAddress2(page.coAddress2);
    	//住所３
    	page.coDto.setCoAddress3(page.coAddress3);
    	//電話番号１
    	page.coDto.setCoTel1(page.coTel1);
    	//電話番号２
//    	page.coDto.setCoTel2(page.coTel2);
//    	//電話番号３
//    	page.coDto.setCoTel3(page.coTel3);
    	//FAX番号１
    	page.coDto.setCoFax1(page.coFax1);
    	//FAX番号２
//    	page.coDto.setCoFax2(page.coFax2);
//    	//FAX番号３
//    	page.coDto.setCoFax3(page.coFax3);
    	//備考
    	page.coDto.setCoBikou(page.coBikou);

    	if(page.havePosFlg){
        	//会員向け会社名
    		page.coDto.setCoKaiinSyaMei(page.coKaiinSyaMei);
        	//会社ロゴ
        	page.coDto.setCoLogoImage(page.coLogoImageFileName);
			//アップロードされた店舗ロゴファイルがある場合、一時格納フォルダから移動
			if(page.uplImageFileFlg){
				//ショップロゴ保存フォルダ
				String receiptImageDir =
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.COMPANY_FOLDER_NAME +
					File.separator +
					page.getHansokuUserDto().getCompanyCd() +
					File.separator +
					HmConst.COMPANY_LOGO_FOLDER_NAME;
				//削除先パス
				String dFilePath = receiptImageDir + File.separator + page.orgImageFileName;
				//旧ファイルを削除
				GrFile.del(dFilePath);
				//移動元パス
				String mFilePath = receiptImageDir + File.separator + HmConst.TEMP_FOLDER_NAME + File.separator + page.coLogoImageFileName;
				//移動先パス
				String wFilePath = receiptImageDir + File.separator +  page.coLogoImageFileName;
				//移動
				GrFile.moveFile(mFilePath,wFilePath);

				//元ファイル名を更新
				page.orgImageFileName = page.coLogoImageFileName;

				//会社ロゴ アップロードフラグを戻す
				page.uplImageFileFlg = false;
			} else if (page.delImageFileFlg) {
				//ショップロゴ保存フォルダ
				String receiptImageDir =
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.COMPANY_FOLDER_NAME +
					File.separator +
					page.getHansokuUserDto().getCompanyCd() +
					File.separator +
					HmConst.COMPANY_LOGO_FOLDER_NAME;
				//削除先パス
				String dFilePath = receiptImageDir + File.separator + page.orgImageFileName;
				//旧ファイルを削除
				GrFile.del(dFilePath);

				//元ファイル名を更新
				page.orgImageFileName = null;

				//会社ロゴ 削除フラグを戻す
				page.delImageFileFlg = false;
			}
		}

		//自社情報の更新
		companyDao.update(page.coDto);

    	//削除前に不要になる店舗グループを削除する
    	if(page.delOfficeItems != null && page.delOfficeItems.size() > 0){
    		List<TenpoGroupDto> delTgItems = this.selectDeleteTenpoGroup(page.getHansokuUserDto().getCompanyCd(),page.delOfficeItems);
    		for(TenpoGroupDto delTgDto:delTgItems){
    			this.tenpoGroupDao.delete(delTgDto);
    		}
    	}
    	if (page.delOfficeItems != null && page.delOfficeItems.size() > 0) {

    		//ECサイト画像フォルダ
    		String ecImageDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
        				File.separator +
        				HmConst.COMPANY_FOLDER_NAME + File.separator +
        				page.getHansokuUserDto().getCompanyCd() + File.separator +
        				HmConst.EC_SITE_DIR;

    		//他社レセコン連携 csv連携フォルダ
			String OUTSIDE_REZEPT_DATA = this.outsideKokyakuRezeptLinkLogic.getOutsideRezeptCsvFolder(page.coDto.getOutsideRezeptCd());

            //店舗削除
            for(OfficeDto delDto : (List<OfficeDto>) page.delOfficeItems){

            	List<TenpoGroupMappingDto> tenpoGroupMappingList =
            		this.tenpoGroupMappingDao.selectByOfficeCd(delDto.getOfficeCd());

            	for (int i = 0; i < tenpoGroupMappingList.size(); i++) {
            		TenpoGroupMappingDto tgmDto = tenpoGroupMappingList.get(i);
    	        	this.tenpoGroupMappingDao.delete(tgmDto);
    	        	TenpoGroupDto tenpoGroupDto = this.tenpoGroupDao.selectById(tgmDto.getTenpoGroupNo());

    	        	if (HmConst.TENPO_GROUP_KBN_ONE.equals(tenpoGroupDto.getTenpoGroupKbn())) {
    	            	this.tenpoGroupDao.delete(tenpoGroupDto);
    	        	}

            	}

            	this.officeDao.delete(delDto);

            	//ECサイト用画像を削除
            	GrFile.del(ecImageDir + File.separator + delDto.getOfficeCd());

            	//他社レセコン連携 csv連携用フォルダの削除
            	if (page.outsideRezeptLinkFlg && !GrStr.isBlank(OUTSIDE_REZEPT_DATA)) {
					//フォルダ有
					if (!GrStr.isBlank(delDto.getOutsideRezeptCsvDir())) {
						//csv連携フォルダ削除
						GrFile.del(OUTSIDE_REZEPT_DATA + File.separator  + delDto.getOutsideRezeptCsvDir());
					}
            	}

            }
            page.delOfficeItems.clear();
    	}
	}

	/**
	 * 削除店舗一覧から、不要店舗グループを取得する
	 * @param companyCd
	 * @param ofItems
	 * @return
	 */
	public List<TenpoGroupDto> selectDeleteTenpoGroup(Integer companyCd,List<OfficeDto> ofItems){

		List<Integer> tenpoGroupNoItems = new ArrayList<Integer>();
		for(OfficeDto ofDto:ofItems)tenpoGroupNoItems.add(ofDto.getOfficeCd());

		return this.tenpoGroupDao.selectDeleteTenpoGroup(companyCd,tenpoGroupNoItems);
	}

	/**
	 * 会社ロゴファイルアップロード
	 * @param psmReceiptImageFile
	 * @param companyCd
	 * @param psmOfficeImageRate
	 */
	public boolean uplCoLogoImageFile(
			final UploadedFile psmReceiptImageFile,
			Integer companyCd,
			Integer psmOfficeImageRate) throws Exception{

		boolean uplImageFileFlg = false;

		//会社ロゴファイルがある場合、ファイルをアップロード。
		if( null != psmReceiptImageFile ) {
			//バリデーション
			this.hmCommonLogic.validateUploadImg(psmReceiptImageFile);
			//ショップロゴ保存フォルダ
			String receiptImageDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				companyCd +
				File.separator +
				HmConst.COMPANY_LOGO_FOLDER_NAME +
				File.separator +
				HmConst.TEMP_FOLDER_NAME;

			//アップロード先パス（書き込み先）
			String wFilePath = receiptImageDir + File.separator + GrFile.getFileName(psmReceiptImageFile.getName());
			//アップロード
			this.hmCommonLogic.uploadFile(psmReceiptImageFile, wFilePath);

			uplImageFileFlg = true;

			//伸縮率が入力されている場合はサイズ変更
			if (psmOfficeImageRate != null) {
				this.hmCommonLogic.RescalerByDrawImage(wFilePath, psmOfficeImageRate, HmConst.RESCALER_PNG);
				psmOfficeImageRate = null;
			}

			//完了メッセージ。
			FacesMessageUtil.addInfoMessage("Iapp1027");

		}

		return uplImageFileFlg;
	}
}
