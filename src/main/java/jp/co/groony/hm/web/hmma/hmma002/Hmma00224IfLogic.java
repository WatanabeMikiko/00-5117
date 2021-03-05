/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma090/Hmma09055Page.java,v 1.4 2010/09/07 03:53:33 anzawa Exp $
 * VERSION   : $Revision: 1.4 $
 * DATE      : $Date: 2010/09/07 03:53:33 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.EcPropertyDao;
import jp.co.groony.hm.dao.EcSiteLayoutDao;
import jp.co.groony.hm.dao.EcSiteLayoutUserCssDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.EcPropertyDto;
import jp.co.groony.hm.dto.EcSiteLayoutDto;
import jp.co.groony.hm.dto.EcSiteLayoutUserCssDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 店舗・営業所の編集ウインドウ（インライン）　ロジック
 * @author T.Anzawa
 *
 */
public class Hmma00224IfLogic extends Hmma002Logic {

	/**
	 * 店舗情報格納DAOクラス
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 営業所情報格納DAOクラス
	 */
	public OfficeDao officeDao;

	/**
	 * ECサイト用属性データDAO
	 */
	public EcPropertyDao ecPropertyDao;

	/**
	 * ECサイトデザインレイアウトDAO
	 */
	public EcSiteLayoutDao ecSiteLayoutDao;

	/**
	 * ECサイトデザインレイアウトの店舗アップロードcssDAO
	 */
	public EcSiteLayoutUserCssDao ecSiteLayoutUserCssDao;

	/**
	 * 予約ページ設定
	 */
	public ReservationTextManagementDao reservationTextManagementDao;

	/**
	 * 店舗の更新
	 */
	public void updOffice(Hmma00224IfPage page)  throws IOException{

		//頭文字
		if (!GrStr.isBlank(page.officeDto.getOfKname())) {
			String buf = GrStr.zenkakuHiraganaToZenkakuKatakana(page.officeDto.getOfKname());
			page.officeDto.setOfKashira(buf.substring(0, 1));
		}

		//アップロードされた店舗ロゴファイルがある場合、一時格納フォルダから移動
		if(page.uplOfficeImageFileFlg){
			//ショップロゴ保存フォルダ
			String receiptImageDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				page.getHansokuUserDto().getCompanyCd() +
				File.separator +
				HmConst.OFFICE_FOLDER_NAME +
				File.separator +
				page.officeDto.getOfficeCd() +
				File.separator +
				HmConst.OFFICE_LOGO_FOLDER_NAME;
			//削除先パス
			String dFilePath = receiptImageDir + File.separator + page.orgOfficeImageFileName;
			//旧ファイルを削除
			GrFile.del(dFilePath);
			//移動元パス
			String mFilePath = receiptImageDir + File.separator + HmConst.TEMP_FOLDER_NAME + File.separator + page.officeLogoImageFileName;
			//移動先パス
			String wFilePath = receiptImageDir + File.separator +  page.officeLogoImageFileName;
			//移動
			GrFile.moveFile(mFilePath,wFilePath);

			//元ファイル名を更新
			page.orgOfficeImageFileName = page.officeLogoImageFileName;

			//店舗ロゴ アップロードフラグを戻す
			page.uplOfficeImageFileFlg = false;

		} else if (page.delOfficeImageFileFlg) {
			//ショップロゴ保存フォルダ
			String receiptImageDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				page.getHansokuUserDto().getCompanyCd() +
				File.separator +
				HmConst.OFFICE_FOLDER_NAME +
				File.separator +
				page.officeDto.getOfficeCd() +
				File.separator +
				HmConst.OFFICE_LOGO_FOLDER_NAME;
			//削除先パス
			String dFilePath = receiptImageDir + File.separator + page.orgOfficeImageFileName;
			//旧ファイルを削除
			GrFile.del(dFilePath);

			//元ファイル名を更新
			page.orgOfficeImageFileName = null;

			//店舗ロゴ 削除フラグを戻す
			page.delOfficeImageFileFlg = false;
		}

		//アップロードされた店舗バナーファイルがある場合、一時格納フォルダから移動
		if(page.uplOfficeBannerFileFlg){
			//ショップロゴ保存フォルダ
			String receiptImageDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				page.getHansokuUserDto().getCompanyCd() +
				File.separator +
				HmConst.OFFICE_FOLDER_NAME +
				File.separator +
				page.officeDto.getOfficeCd() +
				File.separator +
				HmConst.OFFICE_BANNER_FOLDER_NAME;
			//削除先パス
			String dFilePath = receiptImageDir + File.separator + page.orgOfficeBannerFileName;
			//旧ファイルを削除
			GrFile.del(dFilePath);
			//移動元パス
			String mFilePath = receiptImageDir + File.separator + HmConst.TEMP_FOLDER_NAME + File.separator + page.officeBannerFileName;
			//移動先パス
			String wFilePath = receiptImageDir + File.separator +  page.officeBannerFileName;
			//移動
			GrFile.moveFile(mFilePath,wFilePath);

			//元ファイル名を更新
			page.orgOfficeBannerFileName = page.officeBannerFileName;

			//店舗バナー アップロードフラグを戻す
			page.uplOfficeBannerFileFlg = false;

		}

		//更新
		TenpoGroupDto tGDto = new TenpoGroupDto();
		tGDto = this.tenpoGroupDao.selectByGroupKbn(page.officeDto.getOfficeCd());
		tGDto.setTenpoGroupName(page.officeDto.getOfName());
		tGDto.setUpdUser(page.getHansokuUserDto().getHaUserId());

		this.tenpoGroupDao.update(tGDto);

		this.officeDao.update(page.officeDto);

	}

	/**
	 * ECサイト用属性データを取得し、ページクラスに設定
	 *
	 * @param page
	 * @param officeDto
	 * @throws IOException
	 */
	public void setPageEcProperty(Hmma00224IfPage page, OfficeDto officeDto) throws IOException {

		EcPropertyDto ecPropertyDto = this.ecPropertyDao.selectById(officeDto.getCompanyCd(), officeDto.getOfficeCd());

		if (ecPropertyDto == null) {
			return;
		}

		String realPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
		String urlPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		String srcPath =
				realPath + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				page.getHansokuUserDto().getCompanyCd() + File.separator +
				HmConst.EC_SITE_DIR + File.separator + officeDto.getOfficeCd();

		String wFilePath =
			realPath + File.separator +
			HmConst.EC_SITE_DIR + File.separator +
			"temp" + File.separator + page.tempFolder;


    	//販売事業者（ECサイト）
    	page.ecpBusinessPerson = ecPropertyDto.getEcpBusinessPerson();
    	//販売責任者（ECサイト）
    	page.ecpPersonInCharge = ecPropertyDto.getEcpPersonInCharge();
    	//お問合せ先（ECサイト）
    	page.ecpContactInformation = ecPropertyDto.getEcpContactInformation();
    	//お支払い方法（ECサイト）
    	page.ecpPaymentMethod = ecPropertyDto.getEcpPaymentMethod();
    	//料金説明（ECサイト）
    	page.ecpPrice = ecPropertyDto.getEcpPrice();
    	//返品・キャンセル（ECサイト）
    	page.ecpReturnedGoods = ecPropertyDto.getEcpReturnedGoods();
    	//引渡し期限
        page.ecpDeliveryTime = ecPropertyDto.getEcpDeliveryTime();
    	//お支払時期
        page.ecpPaymentTime = ecPropertyDto.getEcpPaymentTime();
    	//申込有効期限
    	page.ecpValidityTime = ecPropertyDto.getEcpValidityTime();

    	//プライバシーポリシー（ECサイト）
    	page.ecpPrivacyPolicy = ecPropertyDto.getEcpPrivacyPolicy();

    	//ユーザ新規登録有効
    	page.ecpUserRegAbleFlg = ecPropertyDto.isEcpUserRegAbleFlg();

    	//一見様許可
    	page.ecpNotRegularCustomer = ecPropertyDto.isEcpNotRegularCustomer();

    	// フリースペース
    	page.ecpCommonHeaderFreeSpace = ecPropertyDto.getEcpCommonHeaderFreeSpace();
    	page.ecpCommonFooterFreeSpace = ecPropertyDto.getecpCommonFooterFreeSpace();
    	page.ecpCommonSidebarFreeSpace = ecPropertyDto.getEcpCommonSidebarFreeSpace();
    	page.ecpTopHeaderFreeSpace = ecPropertyDto.getEcpTopHeaderFreeSpace();
    	page.ecpTopFooterFreeSpace = ecPropertyDto.getEcpTopFooterFreeSpace();

    	//ロゴ画像URL（ECサイト）
    	if (!GrStr.isBlank(ecPropertyDto.getEcpLogoFile())) {

    		//テンポラリフォルダへ画像をコピー
    		page.ecpLogoFileImage = wFilePath + File.separator + HmConst.EC_TEMP_LOGO_DIR + File.separator + ecPropertyDto.getEcpLogoFile();
    		GrFile.copyFile(
    				srcPath + File.separator + ecPropertyDto.getEcpLogoFile(), page.ecpLogoFileImage);

    		//画像URL
			page.ecpLogoFileImage = page.ecpLogoFileImage.replace(realPath + File.separator, urlPath);
			page.ecpLogoFileImage = page.ecpLogoFileImage.replace(File.separator, "/");
    	}

    	//メイン画像URL（ECサイト）
    	if (!GrStr.isBlank(ecPropertyDto.getEcpMainimgFile())) {

    		//テンポラリフォルダへ画像をコピー
    		page.ecpMainimgFileImage = wFilePath + File.separator + HmConst.EC_TEMP_MAINIMG_DIR + File.separator + ecPropertyDto.getEcpMainimgFile();
    		GrFile.copyFile(
    				srcPath + File.separator + ecPropertyDto.getEcpMainimgFile(), page.ecpMainimgFileImage);

    		//画像URL
			page.ecpMainimgFileImage = page.ecpMainimgFileImage.replace(realPath + File.separator, urlPath);
			page.ecpMainimgFileImage = page.ecpMainimgFileImage.replace(File.separator, "/");
    	}
    	//商品ノーイメージ画像URL（ECサイト）
    	if (!GrStr.isBlank(ecPropertyDto.getEcpNoimageFile())) {

    		//テンポラリフォルダへ画像をコピー
    		page.ecpNoimageFileImage = wFilePath + File.separator + HmConst.EC_TEMP_NOIMAGE_DIR + File.separator + ecPropertyDto.getEcpNoimageFile();
    		GrFile.copyFile(
    				srcPath + File.separator + ecPropertyDto.getEcpNoimageFile(), page.ecpNoimageFileImage);

    		//画像URL
			page.ecpNoimageFileImage = page.ecpNoimageFileImage.replace(realPath + File.separator, urlPath);
			page.ecpNoimageFileImage = page.ecpNoimageFileImage.replace(File.separator, "/");
    	}
    	//商品ノーイメージサムネイル画像URL（ECサイト）
    	if (!GrStr.isBlank(ecPropertyDto.getEcpNoimageSFile())) {

    		//テンポラリフォルダへ画像をコピー
    		page.ecpNoimageSFileImage = wFilePath + File.separator + HmConst.EC_TEMP_NOIMAGE_S_DIR + File.separator + ecPropertyDto.getEcpNoimageSFile();
    		GrFile.copyFile(
    				srcPath + File.separator + ecPropertyDto.getEcpNoimageSFile(), page.ecpNoimageSFileImage);

    		//画像URL
			page.ecpNoimageSFileImage = page.ecpNoimageSFileImage.replace(realPath + File.separator, urlPath);
			page.ecpNoimageSFileImage = page.ecpNoimageSFileImage.replace(File.separator, "/");
    	}

    	//レイアウト番号
    	page.ecpLayoutNo = ecPropertyDto.getEcpLayoutNo();

    	//残り在庫表示数
    	page.ecpStockDisplayLimit = ecPropertyDto.getEcpStockDisplayLimit();


	}

	/**
	 * アップロードしたcssを保存
	 *
	 * @param page
	 * @param officeDto
	 * @throws IOException
	 */
	public void updEcSiteLayoutUserCss(Hmma00224IfPage page, OfficeDto officeDto) throws IOException {

		String realDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);

		String srcPath =
			realDir + File.separator +
			HmConst.EC_SITE_DIR + File.separator +
			"temp" + File.separator + page.tempFolder + File.separator +
			"ec_site_layout" + File.separator;

		String wFilePath =
				realDir + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				page.getHansokuUserDto().getCompanyCd() + File.separator +
				HmConst.EC_SITE_DIR + File.separator + officeDto.getOfficeCd() + File.separator + "ec_site_layout" + File.separator;

		//店舗コードでクリア
		this.ecSiteLayoutUserCssDao.deleteByOfficeCd(officeDto.getCompanyCd(), officeDto.getOfficeCd());

		EcSiteLayoutUserCssDto ecSiteLayoutUserCssDto = null;
    	for (EcSiteLayoutDto ecSiteLayoutDto : page.ecSiteLayoutDtoItems) {

    		//アップロード有り
    		if (page.ecCssFileMap.get(ecSiteLayoutDto.getLayoutNo()) != null) {

    			ecSiteLayoutUserCssDto = new EcSiteLayoutUserCssDto();
    			//会社コード
    			ecSiteLayoutUserCssDto.setCompanyCd(officeDto.getCompanyCd());
    			//店舗コード
    			ecSiteLayoutUserCssDto.setOfficeCd(officeDto.getOfficeCd());
    			//レイアウト番号
    			ecSiteLayoutUserCssDto.setLayoutNo(ecSiteLayoutDto.getLayoutNo());
    			//cssファイル名
    			ecSiteLayoutUserCssDto.setLayoutCssFile(page.ecCssFileMap.get(ecSiteLayoutDto.getLayoutNo()));

    			this.ecSiteLayoutUserCssDao.insert(ecSiteLayoutUserCssDto);

    			//テンポラリフォルダからコピー
    			GrFile.del(wFilePath + ecSiteLayoutDto.getLayoutNo());
    			GrFile.makeDirectory(wFilePath + ecSiteLayoutDto.getLayoutNo());
        		GrFile.copyFile(
        				srcPath + ecSiteLayoutDto.getLayoutNo() + File.separator + ecSiteLayoutUserCssDto.getLayoutCssFile(),
        				wFilePath + ecSiteLayoutDto.getLayoutNo() + File.separator + File.separator + ecSiteLayoutUserCssDto.getLayoutCssFile());

    		//アップロード無し
    		} else {
    			//アップロード登録済みならば、再登録
    			if (!GrStr.isBlank(ecSiteLayoutDto.getLayoutCssFileTenpo())) {

        			ecSiteLayoutUserCssDto = new EcSiteLayoutUserCssDto();
        			//会社コード
        			ecSiteLayoutUserCssDto.setCompanyCd(officeDto.getCompanyCd());
        			//店舗コード
        			ecSiteLayoutUserCssDto.setOfficeCd(officeDto.getOfficeCd());
        			//レイアウト番号
        			ecSiteLayoutUserCssDto.setLayoutNo(ecSiteLayoutDto.getLayoutNo());
        			//cssファイル名
        			ecSiteLayoutUserCssDto.setLayoutCssFile(ecSiteLayoutDto.getLayoutCssFileTenpo());

        			this.ecSiteLayoutUserCssDao.insert(ecSiteLayoutUserCssDto);

        		//cssが初期化された
    			} else {

    				GrFile.del(wFilePath + ecSiteLayoutDto.getLayoutNo());
    			}
    		}
    	}
	}


	/**
	 * ECサイト用属性データの更新
	 *
	 * @param page
	 * @param officeDto
	 */
	public void updEcProperty(Hmma00224IfPage page, OfficeDto officeDto) throws IOException {

		EcPropertyDto ecPropertyDto = null;

		/*
		//ECサイトのチェックが付いていない場合は、ECサイト用属性データ削除。画像ファイルも削除
		if (!page.ofUseEcSite) {

			ecPropertyDto = this.ecPropertyDao.selectById(officeDto.getCompanyCd(), officeDto.getOfficeCd());
			if (ecPropertyDto != null) {
				this.ecPropertyDao.delete(ecPropertyDto);
				ecPropertyDto = null;
			}

    		//旧画像を削除
    		GrFile.del(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    				HmConst.COMPANY_FOLDER_NAME + File.separator +
    				page.getHansokuUserDto().getCompanyCd() + File.separator +
    				HmConst.EC_SITE_DIR + File.separator + officeDto.getOfficeCd());
    		return;
		}
		*/
		ecPropertyDto = new EcPropertyDto();
    	//会社コード
    	ecPropertyDto.setCompanyCd(officeDto.getCompanyCd());
    	//店舗コード
    	ecPropertyDto.setOfficeCd(officeDto.getOfficeCd());
    	//販売事業者
    	ecPropertyDto.setEcpBusinessPerson(page.ecpBusinessPerson);
    	//販売責任者
    	ecPropertyDto.setEcpPersonInCharge(page.ecpPersonInCharge);
    	//お問合せ先
    	ecPropertyDto.setEcpContactInformation(page.ecpContactInformation);
    	//お支払い方法
    	ecPropertyDto.setEcpPaymentMethod(page.ecpPaymentMethod);
    	//料金説明
    	ecPropertyDto.setEcpPrice(page.ecpPrice);
    	//返品・キャンセル
    	ecPropertyDto.setEcpReturnedGoods(page.ecpReturnedGoods);
    	//引渡し期限
    	ecPropertyDto.setEcpDeliveryTime(page.ecpDeliveryTime);
    	//お支払時期
    	ecPropertyDto.setEcpPaymentTime(page.ecpPaymentTime);
    	//申込有効期限
    	ecPropertyDto.setEcpValidityTime(page.ecpValidityTime);
    	//プライバシーポリシー
    	ecPropertyDto.setEcpPrivacyPolicy(page.ecpPrivacyPolicy);

    	//ユーザ新規登録有効
    	ecPropertyDto.setEcpUserRegAbleFlg(page.ecpUserRegAbleFlg);

    	//一見様許可
    	ecPropertyDto.setEcpNotRegularCustomer(page.ecpNotRegularCustomer);

    	// 全フリースペース
    	ecPropertyDto.setEcpCommonHeaderFreeSpace(page.ecpCommonHeaderFreeSpace);
    	ecPropertyDto.setecpCommonFooterFreeSpace(page.ecpCommonFooterFreeSpace);
    	ecPropertyDto.setEcpCommonSidebarFreeSpace(page.ecpCommonSidebarFreeSpace);
    	ecPropertyDto.setEcpTopHeaderFreeSpace(page.ecpTopHeaderFreeSpace);
    	ecPropertyDto.setEcpTopFooterFreeSpace(page.ecpTopFooterFreeSpace);

    	//残り在庫表示数
    	ecPropertyDto.setEcpStockDisplayLimit(page.ecpStockDisplayLimit);

    	//ロゴ画像ファイル名
    	ecPropertyDto.setEcpLogoFile(null);
    	//メイン画像ファイル名
    	ecPropertyDto.setEcpMainimgFile(null);
    	//商品ノーイメージ画像ファイル名
    	ecPropertyDto.setEcpNoimageFile(null);
    	//商品ノーイメージサムネイル画像ファイル名
    	ecPropertyDto.setEcpNoimageSFile(null);

    	//レイアウト番号
    	for (EcSiteLayoutDto ecSiteLayoutDto : page.ecSiteLayoutDtoItems) {
    		if (ecSiteLayoutDto.isLayoutSelectFlg()) {
    			ecPropertyDto.setEcpLayoutNo(ecSiteLayoutDto.getLayoutNo());
    			break;
    		}
    	}

		if (this.ecPropertyDao.selectCntById(officeDto.getCompanyCd(), officeDto.getOfficeCd()) == 0) {

        	//ECサイト用属性データ登録
    		this.ecPropertyDao.insert(ecPropertyDto);
		} else {

        	//ECサイト用属性データ更新
    		this.ecPropertyDao.update(ecPropertyDto);
		}

		ecPropertyDto = null;

		//旧画像を削除
		List<File> fileList = GrFile.getImgListInDir(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				page.getHansokuUserDto().getCompanyCd() + File.separator +
				HmConst.EC_SITE_DIR + File.separator + officeDto.getOfficeCd());
		if (fileList != null) {
    		for (File file : fileList) {
    			file.delete();
    		}
		}
		fileList = null;

		//テンポラリから画像をコピーしてDBにファイル名を更新
		this.updImageFile(page, officeDto);

	}

	/**
	 * 画像の更新
	 *
	 * @param page
	 * @param officeDto
	 * @throws IOException
	 */
	private void updImageFile(Hmma00224IfPage page, OfficeDto officeDto) throws IOException {

		String realDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);


		String srcPath =
			realDir + File.separator +
			HmConst.EC_SITE_DIR + File.separator +
			"temp" + File.separator + page.tempFolder;

		String wFilePath =
				realDir + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				page.getHansokuUserDto().getCompanyCd() + File.separator +
				HmConst.EC_SITE_DIR + File.separator + officeDto.getOfficeCd();

		//ロゴ画像
		if (!GrStr.isBlank(page.ecpLogoFileImage)) {
    		GrFile.copyFile(
    				srcPath + File.separator +  HmConst.EC_TEMP_LOGO_DIR + File.separator + GrFile.getFnameFromUrl(page.ecpLogoFileImage),
    				wFilePath + File.separator + GrFile.getFnameFromUrl(page.ecpLogoFileImage));
		}

		//メイン画像
		if (!GrStr.isBlank(page.ecpMainimgFileImage)) {
    		GrFile.copyFile(
    				srcPath + File.separator +  HmConst.EC_TEMP_MAINIMG_DIR + File.separator + GrFile.getFnameFromUrl(page.ecpMainimgFileImage),
    				wFilePath + File.separator + GrFile.getFnameFromUrl(page.ecpMainimgFileImage));
		}

		//商品ノーイメージ画像
		if (!GrStr.isBlank(page.ecpNoimageFileImage)) {
    		GrFile.copyFile(
    				srcPath + File.separator +  HmConst.EC_TEMP_NOIMAGE_DIR + File.separator + GrFile.getFnameFromUrl(page.ecpNoimageFileImage),
    				wFilePath + File.separator + GrFile.getFnameFromUrl(page.ecpNoimageFileImage));
		}

		//商品ノーイメージ（サムネイル）画像
		if (!GrStr.isBlank(page.ecpNoimageSFileImage)) {
    		GrFile.copyFile(
    				srcPath + File.separator +  HmConst.EC_TEMP_NOIMAGE_S_DIR + File.separator + GrFile.getFnameFromUrl(page.ecpNoimageSFileImage),
    				wFilePath + File.separator + GrFile.getFnameFromUrl(page.ecpNoimageSFileImage));
		}

    	//ECサイト用属性データ更新
		this.ecPropertyDao.updateImage(officeDto.getCompanyCd(), officeDto.getOfficeCd(),
				GrFile.getFnameFromUrl(page.ecpLogoFileImage),
				GrFile.getFnameFromUrl(page.ecpMainimgFileImage),
				GrFile.getFnameFromUrl(page.ecpNoimageFileImage),
				GrFile.getFnameFromUrl(page.ecpNoimageSFileImage));
	}

	/**
	 * 店舗ロゴファイルアップロード
	 * @param psmReceiptImageFile
	 * @param companyCd
	 * @param psmOfficeImageRate
	 */
	public boolean uplOfficeLogoImageFile(
			final UploadedFile psmReceiptImageFile,
			Integer companyCd,
			Integer officeCd,
			Integer psmOfficeImageRate) throws Exception{

		boolean uplImageFileFlg = false;

		//店舗ロゴファイルがある場合、ファイルをアップロード。
		if( null != psmReceiptImageFile ) {
			//バリデーション
			this.hmCommonLogic.validateUploadImg(psmReceiptImageFile);
			//店舗ロゴ保存フォルダ
			String receiptImageDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				companyCd +
				File.separator +
				HmConst.OFFICE_FOLDER_NAME +
				File.separator +
				officeCd +
				File.separator +
				HmConst.OFFICE_LOGO_FOLDER_NAME +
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
			FacesMessageUtil.addInfoMessage("Iapp1029");

		}

		return uplImageFileFlg;
	}

	/**
	 * ECサイトデザインレイアウトリスト
	 *
	 * @param page
	 * @param officeDto
	 */
	public List<EcSiteLayoutDto> getEcSiteLayoutDtoList(Integer companyCd, Integer officeCd) {

		return ecSiteLayoutDao.selectByOfficeCd(companyCd, officeCd);
	}

	/**
	 * 会員ページ予約受付フラグがtrueの件数を取得する。
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public int getCountByKaiinPageReservationFlag(Integer companyCd, Integer officeCd) {
		return reservationTextManagementDao.selectCountByKaiinPageReservationFlag(companyCd, officeCd);
	}

	/**
	 * 店舗バナーファイルアップロード
	 * @author kakuta
	 *
	 * @param officeBannerImageFile
	 * @param 会社コード
	 * @param 店舗コード
	 * @return true:ファイル、false:
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	public boolean uplOfficeBannerImageFile(UploadedFile officeBannerImageFile, Integer companyCd, Integer officeCd) throws SRuntimeException, IOException {
		boolean uplImageFileFlg = false;

		//店舗ロゴファイルがある場合、ファイルをアップロード。
		if( null != officeBannerImageFile ) {
			//バリデーション
			this.hmCommonLogic.validateUploadImg(officeBannerImageFile);
			//店舗ロゴ保存フォルダ
			String receiptImageDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				companyCd +
				File.separator +
				HmConst.OFFICE_FOLDER_NAME +
				File.separator +
				officeCd +
				File.separator +
				HmConst.OFFICE_BANNER_FOLDER_NAME +
				File.separator +
				HmConst.TEMP_FOLDER_NAME;

			//アップロード先パス（書き込み先）
			String wFilePath = receiptImageDir + File.separator + GrFile.getFileName(officeBannerImageFile.getName());
			//アップロード
			this.hmCommonLogic.uploadFile(officeBannerImageFile, wFilePath);

			uplImageFileFlg = true;

			//完了メッセージ。
			FacesMessageUtil.addInfoMessage("Iapp1030");

		}

		return uplImageFileFlg;
	}
}