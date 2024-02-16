/**
 *
 */
package jp.co.groony.hm.logic;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CHanyouMastDao;
import jp.co.groony.hm.dao.ChangeDateTimeDao;
import jp.co.groony.hm.dao.ChargeTicketsDao;
import jp.co.groony.hm.dao.ConsumptionTaxRateDao;
import jp.co.groony.hm.dao.CourseTicketsDao;
import jp.co.groony.hm.dao.CourseTicketsDetailsDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDataTransitionDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.GoodsTaxDao;
import jp.co.groony.hm.dao.GoodsWorkDao;
import jp.co.groony.hm.dao.MaterialExpDao;
import jp.co.groony.hm.dao.ProcessRoundDao;
import jp.co.groony.hm.dao.SalesTaxKbnDao;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.hm.dto.ChangeDateTimeDto;
import jp.co.groony.hm.dto.ChargeTicketsDto;
import jp.co.groony.hm.dto.ChmMaterialGroupExpDto;
import jp.co.groony.hm.dto.CourseTicketsDetailsDto;
import jp.co.groony.hm.dto.CourseTicketsDto;
import jp.co.groony.hm.dto.GoodsDataTransitionDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsTaxDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.dto.ProcessRoundDto;
import jp.co.groony.hm.dto.SalesTaxKbnDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrCalc;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;


/**
 * 商品管理共通ロジック
 * @author T.Anzawa
 *
 */
public class GoodsLogic{

	/**
	 * 会社汎用マスタ DAO
	 */
	public CHanyouMastDao cHanyouMastDao;

	/**
	 * 営業時間DAO
	 */
	public ChangeDateTimeDao changeDateTimeDao;
	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;
	/**
	 * 商品詳細TBL DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;
	/**
	 * 業務商品TBL DAO
	 */
	public GoodsWorkDao goodsWorkDao;
	/**
	 * 原材料TBL 拡張DAO
	 */
	public MaterialExpDao materialExpDao;
	/**
	 * 商品データ移行管理TBL DAO
	 */
	public GoodsDataTransitionDao goodsDataTransitionDao;

	/**
	 * コースチケットTBL DAO
	 */
	public CourseTicketsDao courseTicketsDao;

	/**
	 * コースチケット詳細TBL DAO
	 */
	public CourseTicketsDetailsDao courseTicketsDetailsDao;

	/**
	 * 工程回目DAO
	 */
	public ProcessRoundDao processRoundDao;

	/**
	 * チャージチケットTBL DAO
	 */
	public ChargeTicketsDao chargeTicketsDao;

	/**
	 * 売上税区分 DAO
	 */
	public SalesTaxKbnDao salesTaxKbnDao;

	/**
	 * 売上税区分 DAO
	 */
	public GoodsTaxDao goodsTaxDao;

	/**
	 * 消費税率
	 */
	public ConsumptionTaxRateDao consumptionTaxRateDao;

	/**
	 * 商品データ移行管理情報取得
	 * @throws IOException
	 */
	public GoodsDataTransitionDto selGoodsDataTransition(final Integer companyCd) throws IOException{

		GoodsDataTransitionDto gdtDto = this.goodsDataTransitionDao.selectById(companyCd);

		if( null == gdtDto ) {
			gdtDto = new GoodsDataTransitionDto();
		}

		//インポート・エクスポート処理結果ファイルの内容を設定
		gdtDto.setGdtImportResult(GrFile.readTextFile(this.getImportResultFilePath(companyCd), "UTF-8", true, 1000));
		gdtDto.setGdtExportResult(GrFile.readTextFile(this.getExportResultFilePath(companyCd), "UTF-8", true, 1000));


		//エクスポートファイル有無の設定
		gdtDto.setGdtExportExist(this.isExistGoodsExportFile(companyCd));

		return gdtDto;
	}

	/**
	 * 商品名存在チェック
	 * @return true : 同一商品名あり
	 */
	public boolean chkGoodsName(final Integer companyCd, final String chkGoodsName,String goodsGroup){

		//引数チェック
		if(null == companyCd || GrStr.isBlank(chkGoodsName) ){
			throw new SRuntimeException("Eapp0003");
		}

		//商品名で検索
		int ret = this.goodsDao.selCntByGoodsName(companyCd, chkGoodsName,goodsGroup);

		if(0==ret){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * 商品情報の取得
	 * @throws IOException
	 */
	public GoodsDto selGoodsById(final Integer companyCd, final String goodsId) throws IOException{

		if(null == goodsId) return null;

		return this.goodsDao.selectById(companyCd, goodsId);
	}

	/**
	 * 商品情報の取得
	 * @throws IOException
	 */
	public GoodsWorkDto selGoodsWorkById(final Integer companyCd, final String goodsId) throws IOException{

		if(null == goodsId) return null;

		return this.goodsWorkDao.selectById(companyCd, goodsId);
	}

	/**
	 * 商品明細情報の取得
	 * @throws IOException
	 */
	public List<GoodsDetailsDto> selGoodsDetailsByTenpoGroupNo2(
			final Integer companyCd,
			final String gddGoodsId,
			final Integer tenpoGroupNo) throws IOException{

		if(null == gddGoodsId) return null;

		return this.goodsDetailsDao.selectByTenpoGroupNo2(companyCd, gddGoodsId, tenpoGroupNo);
	}

	/**
	 * 商品明細情報(作業時間含む)の取得
	 * @return 商品明細リスト
	 * @throws IOException
	 */
	public List<GoodsDetailsDto> selGoodsDetailsWorkingHoursByTenpoGroup(
			final Integer companyCd,
			final String gddGoodsId,
			final String gddGoodsGroup,
			final Integer tenpoGroupNo) throws IOException{

		if(null == gddGoodsId) return null;

		return this.goodsDetailsDao.selectWorkingHoursByTenpoGroup(companyCd, gddGoodsId, gddGoodsGroup, tenpoGroupNo);
	}

	/**
	 * 原材料グループリストの取得
	 * @param
	 * 	Integer companyCd[必須]
	 * 	Integer goodsId[任意] : 商品IDを指定すると、[指定商品がこの原材料を使用しているかフラグ]が設定されます。
	 */
	public List<ChmMaterialGroupExpDto> selMaterialGroupItems(final Integer companyCd, final String goodsId){

		//会社汎用マスタより原材料グループリストを取得
		List<CHanyouMastDto> cmgDtoItems = this.cHanyouMastDao.selectByHanyouCd(companyCd, HmConst.HCD_MATERIAL_GROUP);

		//返却用リストを用意
		List<ChmMaterialGroupExpDto> retCmgDtoItems = new ArrayList<ChmMaterialGroupExpDto>();

        for(CHanyouMastDto chmDto : (List<CHanyouMastDto>) cmgDtoItems){

        	ChmMaterialGroupExpDto cmgDto = new ChmMaterialGroupExpDto();
        	cmgDto.setCompanyCd(chmDto.getCompanyCd());
        	cmgDto.setHanyouCd(chmDto.getHanyouCd());
        	cmgDto.setItemCd(chmDto.getItemCd());
        	cmgDto.setItemName(chmDto.getItemName());
        	cmgDto.setDspOrder(chmDto.getDspOrder());
        	if(null == goodsId){
        		cmgDto.setMaterialItems(this.materialExpDao.selectMaterialList(companyCd, chmDto.getItemCd()));
        	}else{
        		cmgDto.setMaterialItems(this.materialExpDao.selectMaterialListForGoods(companyCd, chmDto.getItemCd(), goodsId));
        	}
        	//返却用リストに設定
        	retCmgDtoItems.add(cmgDto);
        }

		return retCmgDtoItems;
	}

	/**
	 * 商品情報エクスポートファイルの有無
	 * @throws IOException
	 */
	public boolean isExistGoodsExportFile(final Integer companyCd) throws IOException{

		return GrFile.isExistFile(this.getExportFilePath(companyCd));

	}

	/**
	 * 商品情報エクスポートファイルパスの取得
	 * @throws IOException
	 */
	public String getExportFilePath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.GOODS_FOLDER_NAME + File.separator +
			HmConst.GOODS_EXPORT_FOLDER_NAME + File.separator +
			HmConst.GOODS_EXPORT_FNAME;

		return ret;
	}

	/**
	 * 商品情報エクスポート処理結果ファイルパスの取得
	 * @throws IOException
	 */
	public String getExportResultFilePath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.GOODS_FOLDER_NAME + File.separator +
			HmConst.GOODS_EXPORT_FOLDER_NAME + File.separator +
			HmConst.GOODS_EXPORT_RESULT_FNAME;

		return ret;
	}

	/**
	 * 商品情報インポートファイルパスの取得
	 * @throws IOException
	 */
	public String getImportFilePath(final Integer companyCd) throws IOException{

		GoodsDataTransitionDto gdtDto = this.goodsDataTransitionDao.selectById(companyCd);
		if(GrStr.isBlank(gdtDto.getGdtImportFile())){
			return null;
		}

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.GOODS_FOLDER_NAME + File.separator +
			HmConst.GOODS_IMPORT_FOLDER_NAME + File.separator +
			gdtDto.getGdtImportFile();

		return ret;
	}

	/**
	 * 商品情報インポート処理結果ファイルパスの取得
	 * @throws IOException
	 */
	public String getImportResultFilePath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.GOODS_FOLDER_NAME + File.separator +
			HmConst.GOODS_IMPORT_FOLDER_NAME + File.separator +
			HmConst.GOODS_IMPORT_RESULT_FNAME;

		return ret;
	}

	/**
	 * コースチケットの取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public CourseTicketsDto getCourseTicketsDto(Integer companyCd, String goodsId) {

		return courseTicketsDao.selectById(companyCd, goodsId);
	}

	/**
	 * コースチケット詳細の取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public List<CourseTicketsDetailsDto> getCourseTicketsDetailsDtoList(Integer companyCd, String goodsId) {
		return courseTicketsDetailsDao.selectByGoodsId(companyCd, goodsId);
	}

	/**
	 * コースチケット詳細の取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public List<CourseTicketsDetailsDto> getCourseTicketsDetailsDtoList(Integer companyCd, Integer officeCd,
			String goodsId) {
		List<CourseTicketsDetailsDto> ctdList = new ArrayList<CourseTicketsDetailsDto>();
		List<ProcessRoundDto> prList = null;

		ctdList = courseTicketsDetailsDao.selectByGoodsId(companyCd, goodsId);

		for (CourseTicketsDetailsDto ctdDto : ctdList) {

			prList = processRoundDao.getProcessListByGoodsIdAndOfficeCd(ctdDto.getCompanyCd(), officeCd,
					ctdDto.getGoodsId(), ctdDto.getRoundNo());
			ctdDto.setProcessRoundItems(null);

			if (prList != null && prList.size() > 0) {

				// 編集時にHmma02406aで工程金額が表示されないので修正
				for (ProcessRoundDto processRoundDto : prList) {
					if (HmConst.MONEY_DIVISION_PRICE.equals(processRoundDto.getMoneyDivisionKbn())) {
						// 円
						processRoundDto.setMoney(processRoundDto.getMoneyDivision());
					} else {
						// %
						processRoundDto.setDivision(processRoundDto.getMoneyDivision());
					}
				}
				ctdDto.setProcessRoundItems(prList);
			}
		}

		return ctdList;
	}

	/**
	 * チャージチケットの取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public ChargeTicketsDto getChargeTicketsDto(Integer companyCd, String goodsId) {

		return chargeTicketsDao.selectById(companyCd, goodsId);
	}

	/**
	 * 商品が店舗グループで使用可能か否か
	 *
	 * @param companyCd
	 * @param tenpoGroupDtoList
	 * @param goodsId
	 * @return
	 */
	public boolean isGoodsUseableInTenpoGroup(Integer companyCd, List<TenpoGroupDto> tenpoGroupDtoList, String goodsId) {


		//店舗グループ番号リスト
		ArrayList<Integer> tenpoGroupNolist = new ArrayList<Integer>();
		for (TenpoGroupDto tenpoGroupDto : tenpoGroupDtoList) {
			tenpoGroupNolist.add(tenpoGroupDto.getTenpoGroupNo());
		}

		if (goodsDao.selectCntByTenpoGroupNo(companyCd, tenpoGroupNolist, goodsId) > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品IDから公開商品コードを取得
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public String getPublicGoodsCd(Integer companyCd, String goodsId){

		GoodsDto gds = this.goodsDao.selectById(companyCd, goodsId);

		if(gds == null){
			return null;
		}

		return gds.getGdsPublicGoodsCd();

	}

	/**
	 * {商品ID:公開商品コード}が格納された会社単位のHashMapを作成し返す
	 * companyCdがnullだった場合は、要素0のMapではなくnullを返す
	 * @param companyCd 会社コード
	 * @return HashMap<String, String>
	 */
	public HashMap<String, String> getGdsPublicGoodsCdMap(Integer companyCd) {
		if (companyCd == null) {
			return null;
		}
		HashMap<String, String> publicGoodsCdMap = new HashMap<String, String>();
		List<GoodsDto> publicGoodsCdList = this.goodsDao.selectGdsPublicGoodsCdList(companyCd);
		if (null != publicGoodsCdList) {
			for (GoodsDto goodsForPublicGoodsCd : publicGoodsCdList) {
				String keyGoodsId           = goodsForPublicGoodsCd.getGdsGoodsId();
				String valuePublicGoodsId   = goodsForPublicGoodsCd.getGdsPublicGoodsCd();
				publicGoodsCdMap.put(
						keyGoodsId,
						valuePublicGoodsId
				);
			}
		}
		return publicGoodsCdMap;
	}

	/**
	 * 商品リストを取得する
	 * @param companyCd 会社コード
	 * @param goodsGroup  商品グループ
	 * @param officeCd 店舗コード
	 * @return 商品リスト
	 */
	public List<GoodsDto> getGoodsList(Integer companyCd, String goodsGroup, Integer officeCd) {
		// 会社コード、商品グループ、売上区分(技術) で商品を取得
		return this.goodsDao.selByGoodsGroupAndSalesKbnServiceDisp(companyCd, goodsGroup, HmConst.GOODS_SALES_KBN_TECH, officeCd);
	}

	/** OMGカスタマイズ
	 * 商品リストを取得する
	 * @param companyCd 会社コード
	 * @param goodsGroup  商品グループ
	 * @parm  goodsIdList 商品ID (オプション商品に紐付く商品)
						※nullの場合は通常商品のみを取得する
	 * @param officeCd 店舗コード
	 * @return 商品リスト
	 */
	public List<GoodsDto> getOptionGoodsList(Integer companyCd, String goodsGroup, List<String> goodsIdList, Integer officeCd) {
		// 会社コード、商品グループ、売上区分(技術) で商品を取得
		if(goodsIdList == null)
			// オプション商品以外の商品取得
			return this.goodsDao.selByGoodsGroupAndSalesKbnServiceDisp_ignoreOption(companyCd, goodsGroup, HmConst.GOODS_SALES_KBN_TECH, officeCd);
		else
			// 紐付くオプション商品取得
			return this.goodsDao.selByGoodsGroupAndSalesKbnServiceDispAndGoodsID(companyCd, goodsGroup, HmConst.GOODS_SALES_KBN_TECH, goodsIdList, officeCd);
	}

	/**
	 * 取り扱い対象外の商品ID取得処理
	 * @param CompanyCd 会社コード
	 * @param tenpoGroupNoList 店舗コードリスト
	 * @return 商品ID（カンマ区切り）
	 *
 	 * @author k.watabe
	 */
	public String getGoodsExcludeShop(Integer CompanyCd, ArrayList<Integer> tenpoGroupNoList) throws Exception {
		String goodsId = "";
		if (tenpoGroupNoList.size() > 0) {
			List<GoodsDetailsDto> gdList = goodsDetailsDao.selectForGoodsExcludeShop(CompanyCd, tenpoGroupNoList);
			for (GoodsDetailsDto gd : gdList) {
				if (goodsId.length() > 0) {
						goodsId += ",";
				}
				goodsId += gd.getGdsGoodsId();
			}
		}
		return goodsId;
	}

	/**
	 * 税込価格取得
	 * @param companyCd 会社コード
	 * @param goodsId 商品ID
	 * @param officeCd 店舗コード
	 * @return
	 */
	public Integer getTaxInPrice(Integer companyCd, String goodsId, Integer officeCd) {

		// 商品個別消費税コード 取得
		// 売上区分 取得
		Integer taxCd;
		String salesKbn;
		{
			GoodsDto g = goodsDao.selectByGoodsId(companyCd, goodsId);
			if (g == null) {
				return 0;
			}
			taxCd = g.getGdsGoodsTaxCd();
			salesKbn = g.getGdsSalesKbn();
		}

		// 商品金額 取得
		Integer price;
		{
			GoodsDetailsDto gd = goodsDetailsDao.selectByGoodsId(companyCd, officeCd, goodsId);
			if (gd == null) {
				return 0;
			}
			price = gd.getGddGoodsPrice();
		}

		// 税区分 取得
		String taxKbn;
		{
			SalesTaxKbnDto stk = salesTaxKbnDao.selectById(companyCd, officeCd, salesKbn);
			if (stk == null) {
				return 0;
			}
			taxKbn = stk.getTaxKbn();
		}

		// 商品の税区分が「税込」の場合
		if (HmConst.TAX_KBN_ZEIKOMI.equals(taxKbn)) {
			return price;
		}
		// 商品の税区分が「税抜」の場合
		if (HmConst.TAX_KBN_ZEINUKI.equals(taxKbn)) {

			// 税率 取得
			Float taxRate;
			if (taxCd == null) {
				taxRate = consumptionTaxRateDao.selectCtrRate(companyCd);
			}
			else {
				GoodsTaxDto gt = goodsTaxDao.selectById(taxCd, companyCd);
				if (gt == null) {
					return 0;
				}
				taxRate = (float)gt.getGoodsTaxRate();
			}

			return GrCalc.calcTaxInPrice(price, taxRate);
		}
		// 商品の税区分が「非課税」の場合
		if (HmConst.TAX_KBN_HIKAZEI.equals(taxKbn)) {
			return price;
		}

		return 0;
	}

	/**
	 * 税抜価格取得
	 * @param companyCd 会社コード
	 * @param goodsId 商品ID
	 * @param officeCd 店舗コード
	 * @return
	 */
	public Integer getTaxOutPrice(Integer companyCd, String goodsId, Integer officeCd) {

		// 商品個別消費税コード 取得
		// 売上区分 取得
		Integer taxCd;
		String salesKbn;
		{
			GoodsDto g = goodsDao.selectByGoodsId(companyCd, goodsId);
			if (g == null) {
				return 0;
			}
			taxCd = g.getGdsGoodsTaxCd();
			salesKbn = g.getGdsSalesKbn();
		}

		// 商品金額 取得
		Integer price;
		{
			GoodsDetailsDto gd = goodsDetailsDao.selectByGoodsId(companyCd, officeCd, goodsId);
			if (gd == null) {
				return 0;
			}
			price = gd.getGddGoodsPrice();
		}

		// 税区分 取得
		String taxKbn;
		{
			SalesTaxKbnDto stk = salesTaxKbnDao.selectById(companyCd, officeCd, salesKbn);
			if (stk == null) {
				return 0;
			}
			taxKbn = stk.getTaxKbn();
		}

		// 商品の税区分が「税込」の場合
		if (HmConst.TAX_KBN_ZEIKOMI.equals(taxKbn)) {

			// 税率 取得
			Float taxRate;
			if (taxCd == null) {
				taxRate = consumptionTaxRateDao.selectCtrRate(companyCd);
			}
			else {
				GoodsTaxDto gt = goodsTaxDao.selectById(taxCd, companyCd);
				if (gt == null) {
					return 0;
				}
				taxRate = (float)gt.getGoodsTaxRate();
			}

			return GrCalc.calcTaxOutPrice(price, taxRate);
		}
		// 商品の税区分が「税抜」の場合
		if (HmConst.TAX_KBN_ZEINUKI.equals(taxKbn)) {
			return price;
		}
		// 商品の税区分が「非課税」の場合
		if (HmConst.TAX_KBN_HIKAZEI.equals(taxKbn)) {
			return price;
		}

		return 0;
	}

	/**
	 * 税区分取得
	 * @param companyCd 会社コード
	 * @param goodsId 商品ID
	 * @param officeCd 店舗コード
	 * @return
	 */
	public String getTaxKbn(Integer companyCd, String goodsId, Integer officeCd) {

		// 売上区分 取得
		GoodsDto gDto = goodsDao.selectByGoodsId(companyCd, goodsId);
		if (gDto == null) return null;
		String salesKbn = gDto.getGdsSalesKbn();

		// 税区分 取得
		SalesTaxKbnDto stkDto = salesTaxKbnDao.selectById(companyCd, officeCd, salesKbn);
		if (stkDto == null) return null;
		return stkDto.getTaxKbn();
	}

	/**
	 * 税込価格取得
	 * @param companyCd 会社コード
	 * @param goodsId 商品ID
	 * @param officeCd 店舗コード
	 * @param price 金額
	 * @return
	 */
	public Integer getTaxIn(Integer companyCd, String goodsId, Integer officeCd, Integer price) {

		// 商品個別消費税コード 取得
		// 売上区分 取得
		Integer taxCd;
		String salesKbn;
		{
			GoodsDto gDto = goodsDao.selectByGoodsId(companyCd, goodsId);
			if (gDto == null) {
				return 0;
			}
			taxCd = gDto.getGdsGoodsTaxCd();
			salesKbn = gDto.getGdsSalesKbn();
		}

		// 税区分 取得
		String taxKbn;
		{
			SalesTaxKbnDto stkDto = salesTaxKbnDao.selectById(companyCd, officeCd, salesKbn);
			if (stkDto == null) {
				return 0;
			}
			taxKbn = stkDto.getTaxKbn();
		}

		// 商品の税区分が「税込」の場合
		if (HmConst.TAX_KBN_ZEIKOMI.equals(taxKbn)) {
			return price;
		}
		// 商品の税区分が「税抜」の場合
		if (HmConst.TAX_KBN_ZEINUKI.equals(taxKbn)) {

			// 税率 取得
			Float taxRate;
			if (taxCd == null) {
				taxRate = consumptionTaxRateDao.selectCtrRate(companyCd);
			}
			else {
				GoodsTaxDto gtDto = goodsTaxDao.selectById(taxCd, companyCd);
				if (gtDto == null) {
					return 0;
				}
				taxRate = (float)gtDto.getGoodsTaxRate();
			}

			return GrCalc.calcTaxInPrice(price, taxRate);
		}
		// 商品の税区分が「非課税」の場合
		if (HmConst.TAX_KBN_HIKAZEI.equals(taxKbn)) {
			return price;
		}

		return 0;
	}

	/**
	 * 店舗ごとの営業時間最大値、予約可能時間最大値を取得する
	 * @param companyCd  会社コード
	 * @param tenpoGroup 所属店舗グループ
	 * @return
	 */
	public List<ChangeDateTimeDto> selectChangeDateTime(Integer companyCd, Integer tenpoGroup) {
		List<ChangeDateTimeDto> lstChangeDateTime = new ArrayList<ChangeDateTimeDto>();
		lstChangeDateTime = changeDateTimeDao.selectMaxTimeOfficeByCompanyCd(companyCd,tenpoGroup);
		return lstChangeDateTime;
	}

	/**
	 * 内税税抜き価格取得
	 * @param companyCd 会社コード
	 * @param goodsId 商品ID
	 * @param officeCd 店舗コード
	 * @param price 金額
	 * @return
	 */
	public Integer getTaxOut(Integer companyCd, String goodsId, Integer officeCd, Integer price) {

		// 商品個別消費税コード 取得
		// 売上区分 取得
		Integer taxCd;
		{
			GoodsDto gDto = goodsDao.selectByGoodsId(companyCd, goodsId);
			if (gDto == null) {
				return 0;
			}
			taxCd = gDto.getGdsGoodsTaxCd();
		}
		// 税率 取得
		Float taxRate;
		if (taxCd == null) {
			taxRate = consumptionTaxRateDao.selectCtrRate(companyCd);
		}
		else {
			GoodsTaxDto gtDto = goodsTaxDao.selectById(taxCd, companyCd);
			if (gtDto == null) {
				return 0;
			}
			taxRate = (float)gtDto.getGoodsTaxRate();
		}

		return GrCalc.calcTaxOutPrice(price, taxRate);
	}

	/**
	 * 外税税込価格取得
	 * @param companyCd 会社コード
	 * @param goodsId 商品ID
	 * @param officeCd 店舗コード
	 * @param price 金額
	 * @return
	 */
	public Integer getTaxOutZikomi(Integer companyCd, String goodsId, Integer officeCd, Integer price) {

		// 商品個別消費税コード 取得
		// 売上区分 取得
		Integer taxCd;
		{
			GoodsDto gDto = goodsDao.selectByGoodsId(companyCd, goodsId);
			if (gDto == null) {
				return 0;
			}
			taxCd = gDto.getGdsGoodsTaxCd();
		}
		// 税率 取得
		Float taxRate;
		if (taxCd == null) {
			taxRate = consumptionTaxRateDao.selectCtrRate(companyCd);
		}
		else {
			GoodsTaxDto gtDto = goodsTaxDao.selectById(taxCd, companyCd);
			if (gtDto == null) {
				return 0;
			}
			taxRate = (float)gtDto.getGoodsTaxRate();
		}

		return GrCalc.calcTaxInPrice(price, taxRate);

	}
}