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
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CHanyouMastDao;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.EcPropertyDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.GoodsWorkDetailsDao;
import jp.co.groony.hm.dao.KeiyakuHoukokuDao;
import jp.co.groony.hm.dao.KeiyakuOfficeFileSizeLimitDao;
import jp.co.groony.hm.dao.KounyuOfficeFileSizeLimitDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.OfficeRaitenDokiDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dao.ProcessDao;
import jp.co.groony.hm.dao.ProcessDetailsDao;
import jp.co.groony.hm.dao.SalesTaxKbnDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.EcPropertyDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KeiyakuOfficeFileSizeLimitDto;
import jp.co.groony.hm.dto.KounyuOfficeFileSizeLimitDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.OfficeRaitenDokiDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.ProcessDetailsDto;
import jp.co.groony.hm.dto.ProcessDto;
import jp.co.groony.hm.dto.SalesTaxKbnDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;
import jp.co.groony.hm.logic.OutsideKokyakuRezeptLinkLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 店舗・営業所の登録ウインドウ（インライン）　ロジック
 * @author T.Anzawa
 *
 */
public class Hmma00222IfLogic extends Hmma002Logic {

	/**
	 * 営業所情報格納DAOクラス
	 */
	public OfficeDao officeDao;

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
	 * 業務商品明細DAO
	 */
	public GoodsWorkDetailsDao goodsWorkDetailsDao;

	/**
	 * ECサイト用属性データDAO
	 */
	public EcPropertyDao ecPropertyDao;

	/**
	 * 工程詳細DAO
	 */
	public ProcessDetailsDao processDetailsDao;

	/**
	 * 工程DAO
	 */
	public ProcessDao processDao;

	/**
	 * 契約報告DAO
	 */
	public KeiyakuHoukokuDao keiyakuHoukokuDao;

	/**
	 * 店舗ファイル容量制限（契約報告）DAO
	 */
	public KeiyakuOfficeFileSizeLimitDao keiyakuOfficeFileSizeLimitDao;

	/**
	 * 店舗ファイル容量制限（購入）DAO
	 */
	public KounyuOfficeFileSizeLimitDao kounyuOfficeFileSizeLimitDao;

	/**
	 * 売上税区分DAO
	 */
	public SalesTaxKbnDao salesTaxKbnDao;

	/**
	 * 汎用マスタ（会社用）Dao
	 */
	public CHanyouMastDao cHanyouMastDao;

	/**
	 * 店舗来店動機Dao
	 */
	public OfficeRaitenDokiDao officeRaitenDokiDao;

	/**
	 * 会社情報格納DAOクラス
	 */
	public CompanyDao companyDao;

	/**
	 * 他社レセコン csv顧客連携ロジック
	 */
	public OutsideKokyakuRezeptLinkLogic outsideKokyakuRezeptLinkLogic;

	/**
	 * 店舗の登録
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public void insOffice(Hmma00222IfPage page, OfficeDto officeDto) throws IOException, InterruptedException {

    	//頭文字
		if (!GrStr.isBlank(officeDto.getOfKname())) {
			String buf = GrStr.zenkakuHiraganaToZenkakuKatakana(officeDto.getOfKname());
			officeDto.setOfKashira(buf.substring(0, 1));
		}

		officeDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		this.officeDao.insert(officeDto);

		Integer officeCd = officeDao.getCurrvalCoCdSeq();

		//2重登録対策 オフィス番号がNULLの場合またこの登録ロジックに来てしまう事があるため、次回更新となるようにオフィス番号を設定する
		officeDto.setOfficeCd(officeCd);

		TenpoGroupMappingDto tGMDto = new TenpoGroupMappingDto();

		TenpoGroupDto tGDto  = new TenpoGroupDto();

		//単独店舗グループ追加(TenpoGroupに追加)

		tGDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());

		tGDto.setTenpoGroupName(officeDto.getOfName());

		tGDto.setTenpoGroupKbn("1");

		tGDto.setSysInfo(page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		this.tenpoGroupDao.insert(tGDto);

		//全店グループに登録店舗を追加(TenpoGroupMappingに追加)

		TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectTenpoGroupKbn(page.getHansokuUserDto().getCompanyCd());

		tGMDto.setTenpoGroupNo(tenpoGroupDto.getTenpoGroupNo());		//店舗グループNo

		tGMDto.setOfficeCd(officeCd);				//オフィスコード

		tGMDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());	//会社コード

		tGMDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		this.tenpoGroupMappingDao.insert(tGMDto);

		//単独店舗グループに登録店舗を追加(TenpoGroupMappingに追加)

		tGMDto.setTenpoGroupNo(tenpoGroupDao.getCurrvalTgNoSeq());

		this.tenpoGroupMappingDao.insert(tGMDto);

		//POS管理テーブルにレシートの初期値を設定して追加

		PosSystemManageDto psmDto = new PosSystemManageDto();

		psmDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		psmDto.setOfficeCd(officeCd);
		psmDto.setPsmReceiptTenNm(officeDto.getOfName());
		psmDto.setPsmReceiptTenTel(officeDto.getOfTel1());
		if(!GrStr.isBlank(officeDto.getOfAddCd()) || !GrStr.isBlank(officeDto.getOfAddress1()) || !GrStr.isBlank(officeDto.getOfAddress2()) || !GrStr.isBlank(officeDto.getOfAddress3())){
			psmDto.setPsmReceiptTenAdd(
				(!GrStr.isBlank(officeDto.getOfAddCd()) ? this.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD,officeDto.getOfAddCd()) : "") +
				(!GrStr.isBlank(officeDto.getOfAddress1()) ? officeDto.getOfAddress1() : "") +
				(!GrStr.isBlank(officeDto.getOfAddress2()) ? officeDto.getOfAddress2() : "") +
				(!GrStr.isBlank(officeDto.getOfAddress3()) ? officeDto.getOfAddress3() : "")
			);
		}
		psmDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		psmDto.setRegDate(GrDate.getSysTimestamp());
		psmDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		psmDto.setTimestamp(GrDate.getSysTimestamp());

		this.posSystemManageDao.insert(psmDto);

		//売上区分テーブルに初期値を設定して追加

		SalesTaxKbnDto stkDto = new SalesTaxKbnDto();

		stkDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		stkDto.setOfficeCd(officeDao.getCurrvalCoCdSeq());
		stkDto.setTaxKbn("0");
		stkDto.setSyncKeyDate(new Timestamp(System.currentTimeMillis()));
		stkDto.setSyncKbn("0");
		stkDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		stkDto.setRegDate(GrDate.getSysTimestamp());
		stkDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		stkDto.setTimestamp(GrDate.getSysTimestamp());
		// 税区区分（技術）を追加
		stkDto.setSalesKbn(HmConst.GOODS_SALES_KBN_TECH);
		this.salesTaxKbnDao.insert(stkDto);
		// 税区区分（店販）を追加
		stkDto.setSalesKbn(HmConst.GOODS_SALES_KBN_SELL);
		this.salesTaxKbnDao.insert(stkDto);

		//一括設定されている商品を登録
		if( this.addGoodsDetails(officeCd, tenpoGroupDto.getTenpoGroupNo(), page.getHansokuUserDto()) > 0 ) {
			page.addTenpoFlag = true;
		}
		//一括設定されている業務商品を登録
		if( this.addGoodsWorkDetails(officeCd, tenpoGroupDto.getTenpoGroupNo(), page.getHansokuUserDto()) > 0 ) {
			page.addTenpoFlag = true;
		}
		//一括設定されている工程を登録
		this.addProcess(officeCd, page.getHansokuUserDto());
		//一括設定されている工程を登録
		this.addProcessDetails(officeCd, page.getHansokuUserDto());

		//容量制限のデフォルト5Gを登録
		KeiyakuOfficeFileSizeLimitDto keiyakuOfficeFileSizeLimitDto = new KeiyakuOfficeFileSizeLimitDto();
    	keiyakuOfficeFileSizeLimitDto.setKhCd(keiyakuHoukokuDao.selectMaxKhCdByCompanyCd(page.getHansokuUserDto().getCompanyCd()));
    	keiyakuOfficeFileSizeLimitDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
    	keiyakuOfficeFileSizeLimitDto.setOfficeCd(officeCd);
    	keiyakuOfficeFileSizeLimitDto.setSizeLimit(HmConst.SIZE_LIMIT_DEFAULT);
    	keiyakuOfficeFileSizeLimitDto.setRegUser(HmConst.WEB_SYSTEM_USERID);
    	keiyakuOfficeFileSizeLimitDto.setRegDate(GrDate.getSysTimestamp());
    	keiyakuOfficeFileSizeLimitDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
    	keiyakuOfficeFileSizeLimitDto.setTimestamp(GrDate.getSysTimestamp());
    	keiyakuOfficeFileSizeLimitDao.insert(keiyakuOfficeFileSizeLimitDto);
		keiyakuOfficeFileSizeLimitDto = null;

		KounyuOfficeFileSizeLimitDto kounyuOfficeFileSizeLimitDto = new KounyuOfficeFileSizeLimitDto();
    	kounyuOfficeFileSizeLimitDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
    	kounyuOfficeFileSizeLimitDto.setOfficeCd(officeCd);
    	kounyuOfficeFileSizeLimitDto.setSizeLimit(HmConst.SIZE_LIMIT_DEFAULT);
    	kounyuOfficeFileSizeLimitDto.setRegUser(HmConst.WEB_SYSTEM_USERID);
    	kounyuOfficeFileSizeLimitDto.setRegDate(GrDate.getSysTimestamp());
    	kounyuOfficeFileSizeLimitDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
    	kounyuOfficeFileSizeLimitDto.setTimestamp(GrDate.getSysTimestamp());
        kounyuOfficeFileSizeLimitDao.insert(kounyuOfficeFileSizeLimitDto);
        kounyuOfficeFileSizeLimitDto = null;

        // 店舗来店動機を追加
        List<CHanyouMastDto> lstRaitenDoki = cHanyouMastDao.selectByHanyouCd(
        		page.getHansokuUserDto().getCompanyCd(), HmConst.HCD_RAITEN_CD);
        OfficeRaitenDokiDto officeRaitenDokiDto = null;
        for(CHanyouMastDto dtoRaiten : lstRaitenDoki) {
        	officeRaitenDokiDto = new OfficeRaitenDokiDto();
        	officeRaitenDokiDto.setCompanyCd(dtoRaiten.getCompanyCd());
        	officeRaitenDokiDto.setHanyouCd(dtoRaiten.getHanyouCd());
        	officeRaitenDokiDto.setItemCd(dtoRaiten.getItemCd());
        	officeRaitenDokiDto.setOfficeCd(officeCd);
        	officeRaitenDokiDto.setDspOrder(dtoRaiten.getDspOrder());
        	officeRaitenDokiDto.setDspFlag(true);
        	officeRaitenDokiDto.setRegUser(HmConst.WEB_SYSTEM_USERID);
        	officeRaitenDokiDto.setRegDate(GrDate.getSysTimestamp());
        	officeRaitenDokiDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
        	officeRaitenDokiDto.setUpdDate(GrDate.getSysTimestamp());
        	officeRaitenDokiDto.setSyncKbn("0");
        	officeRaitenDokiDto.setSyncKeyDate(GrDate.getSysTimestamp());
        	officeRaitenDokiDao.insert(officeRaitenDokiDto);
        }

        //他社レセコン連携
        if (page.outsideRezeptLinkFlg) {

			String OUTSIDE_REZEPT_DATA = null;
			CompanyDto companyDto = this.companyDao.selectById(page.getHansokuUserDto().getCompanyCd());
			if (companyDto != null && !GrStr.isBlank(companyDto.getOutsideRezeptCd())) {
				OUTSIDE_REZEPT_DATA = this.outsideKokyakuRezeptLinkLogic.getOutsideRezeptCsvFolder(companyDto.getOutsideRezeptCd());
			}

			if (!GrStr.isBlank(OUTSIDE_REZEPT_DATA)) {

				String csvDir = "";

				csvDir = officeDto.getCompanyCd() + "-" + officeDto.getOfficeCd() + "-" +GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "0";
				this.officeDao.updateOutsideRezept(officeDto.getCompanyCd(), officeDto.getOfficeCd(),
						csvDir, GrStr.makeRandomString(16), page.getHansokuUserDto().getHaUserId());

				GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir);

				//csv連携フォルダ(pk用)
				GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "pk");
				GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "pk" + File.separator  + "tmp");
				GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "pk" + File.separator  + "customers");
				GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "pk" + File.separator  + "visit");
				GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "pk" + File.separator  + "linkage_key");
				GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "pk" + File.separator  + "customers_err");
				GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "pk" + File.separator  + "visit_err");
				GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "pk" + File.separator  + "linkage_key_err");

				//csv連携フォルダ(rezept用)
				GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "rezept");
				GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "rezept" + File.separator  + "customers");
				GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "rezept" + File.separator  + "customers_err");

				//OCRアプリ用（取込内容の生データ）
				GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "ocr");
				GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "ocr" + File.separator + "pk");
				GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "ocr" + File.separator + "pk"+ File.separator + "customers");
				GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "ocr" + File.separator + "rezept");
				GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "ocr" + File.separator + "rezept"+ File.separator + "customers");
				GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "ocr" + File.separator + "rezept"+ File.separator + "customers_err");

				//OCR取込フォーマット済みデータフォルダ
				GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "pk" + File.separator  + "ocr_data");
				GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "rezept" + File.separator  + "ocr_data");

				//パーミッションの変更
				if (hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY).equals("http://localhost:8080/")) {
					// Windows環境下でのテスト用
				} else {
					// Linux環境下
					 Runtime runtime = Runtime.getRuntime();
			         Process process = runtime.exec("chmod -R 777 " + OUTSIDE_REZEPT_DATA + File.separator  + csvDir);
					 process.waitFor();
					 process.destroy();
				}
			}
        }

	}

	/**
	 * 一括設定されている商品を登録する
	 * @param officeCd			オフィスコード
	 * @param tenpoGroupNo		店舗グループNO
	 * @param hansokuUserDto	販売促進ユーザDTO
	 * @return
	 * @author kakuta
	 */
	private int addGoodsDetails(Integer officeCd, Integer tenpoGroupNo, HansokuUserDto hansokuUserDto) {

		List<GoodsDetailsDto> gdList =
			this.goodsDetailsDao.selectAddGoodsDetails(hansokuUserDto.getCompanyCd(), officeCd, hansokuUserDto.getHaUserId());

		if (gdList != null && gdList.size() > 0) {
			return this.goodsDetailsDao.insertList(gdList);
		}

		return 0;

	}

	/**
	 * 一括設定されている業務商品を登録する
	 * @param officeCd			店舗コード
	 * @param tenpoGroupNo		店舗グループNO
	 * @param hansokuUserDto	販売促進ユーザDTO
	 * @return
	 * @author kakuta
	 */
	private int addGoodsWorkDetails(Integer officeCd, Integer tenpoGroupNo, HansokuUserDto hansokuUserDto) {

		List<GoodsWorkDetailsDto> gdList =
			this.goodsWorkDetailsDao.selectAddGoodsWorkDetails(hansokuUserDto.getCompanyCd(), officeCd, hansokuUserDto.getHaUserId());

		if (gdList != null && gdList.size() > 0) {
			return this.goodsWorkDetailsDao.insertList(gdList);
		}

		return 0;
	}

	/**
	 * 一括設定されている工程を登録する
	 * @param officeCd			オフィスコード
	 * @param tenpoGroupNo		店舗グループNO
	 * @param hansokuUserDto	販売促進ユーザDTO
	 * @return
	 * @author kakuta
	 */
	private int addProcessDetails(Integer officeCd, HansokuUserDto hansokuUserDto) {

		List<ProcessDetailsDto> pdList =
			this.processDetailsDao.selectAddProcessDetailsList(hansokuUserDto.getCompanyCd(), officeCd, hansokuUserDto.getHaUserId());

		if (pdList != null && pdList.size() > 0) {
			return this.processDetailsDao.insertList(pdList);
		}

		return 0;

	}

	/**
	 * 一括設定されている工程を登録する
	 * @param officeCd
	 * @param hansokuUserDto
	 * @return
	 */
	private int addProcess(Integer officeCd, HansokuUserDto hansokuUserDto) {

		List<ProcessDto> processList = new ArrayList<ProcessDto>();

		List<Integer> processIdList = this.processDao.selectAllTenpoProcessIdList(hansokuUserDto.getCompanyCd(), officeCd);
		for(Integer processId : processIdList){
			//追加する工程IDのデータを取得する
			ProcessDto processDto = this.processDao.selectByProcessIdMinOfficeCd(hansokuUserDto.getCompanyCd(), processId);
			//オフィスコードを書き換える
			processDto.setOfficeCd(officeCd);
			//インサートするので登録、更新情報を書き換える
			processDto.setRegUser(hansokuUserDto.getHaUserId());
			processDto.setRegDate(GrDate.getSysTimestamp());
			processDto.setUpdUser(hansokuUserDto.getHaUserId());
			processDto.setTimestamp(GrDate.getSysTimestamp());

			processList.add(processDto);
		}

		if (processList != null && processList.size() > 0) {
			return this.processDao.insertList(processList);
		}

		return 0;
	}

	/**
	 * ECサイト用属性データの登録
	 *
	 * @param page
	 * @param officeDto
	 */
	public void insEcProperty(Hmma00222IfPage page, OfficeDto officeDto) throws IOException {

		EcPropertyDto ecPropertyDto = new EcPropertyDto();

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

    	//ロゴ画像ファイル名
    	ecPropertyDto.setEcpLogoFile(null);
    	//メイン画像ファイル名
    	ecPropertyDto.setEcpMainimgFile(null);
    	//商品ノーイメージ画像ファイル名
    	ecPropertyDto.setEcpNoimageFile(null);
    	//商品ノーイメージサムネイル画像ファイル名
    	ecPropertyDto.setEcpNoimageSFile(null);
    	//一見様許可
    	ecPropertyDto.setEcpNotRegularCustomer(page.ecpNotRegularCustomer);
    	//残り在庫表示数
    	ecPropertyDto.setEcpStockDisplayLimit(page.ecpStockDisplayLimit);

    	//ECサイト用属性データ登録
		this.ecPropertyDao.insert(ecPropertyDto);
		ecPropertyDto = null;

		//画像をテンポラリから本番に移動。DBにファイル名を更新
		this.updImageFile(page, officeDto);

	}

	/**
	 * 画像の更新
	 *
	 * @param page
	 * @param officeDto
	 * @throws IOException
	 */
	private void updImageFile(Hmma00222IfPage page, OfficeDto officeDto) throws IOException {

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

		//テンポラリフォルダの削除
		GrFile.del(srcPath);

    	//ECサイト用属性データ更新
		this.ecPropertyDao.updateImage(officeDto.getCompanyCd(), officeDto.getOfficeCd(),
				GrFile.getFnameFromUrl(page.ecpLogoFileImage),
				GrFile.getFnameFromUrl(page.ecpMainimgFileImage),
				GrFile.getFnameFromUrl(page.ecpNoimageFileImage),
				GrFile.getFnameFromUrl(page.ecpNoimageSFileImage));
	}

}