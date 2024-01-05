/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ChargeTicketsDao;
import jp.co.groony.hm.dao.CourseTicketsDao;
import jp.co.groony.hm.dao.CourseTicketsDetailsDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.GoodsMaterialDao;
import jp.co.groony.hm.dao.GoodsOptionMappingDao;
import jp.co.groony.hm.dao.GoodsSpecificEquipmentDao;
import jp.co.groony.hm.dao.GoodsTaxDao;
import jp.co.groony.hm.dao.GoodsWorkDao;
import jp.co.groony.hm.dao.GoodsWorkDetailsDao;
import jp.co.groony.hm.dao.MonthlyMembershipFeeGoodsDao;
import jp.co.groony.hm.dao.MonthlyMembershipFeeGoodsDeatailsDao;
import jp.co.groony.hm.dao.ProcessDetailsDao;
import jp.co.groony.hm.dao.ProcessRoundDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.ApproachGoodsDto;
import jp.co.groony.hm.dto.ChargeTicketsDto;
import jp.co.groony.hm.dto.ChmMaterialGroupExpDto;
import jp.co.groony.hm.dto.CourseTicketsDetailsDto;
import jp.co.groony.hm.dto.CourseTicketsDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsMaterialDto;
import jp.co.groony.hm.dto.GoodsOptionMappingDto;
import jp.co.groony.hm.dto.GoodsSpecificEquipmentDto;
import jp.co.groony.hm.dto.GoodsTaxDto;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.dto.GoodsWorkLinkDto;
import jp.co.groony.hm.dto.KokyakuGroupGoodsAmountDto;
import jp.co.groony.hm.dto.MaterialExpDto;
import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDetailsDto;
import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDto;
import jp.co.groony.hm.dto.ProcessDetailsDto;
import jp.co.groony.hm.dto.ProcessRoundDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 商品の新規登録　ロジック
 * @author T.Anzawa
 *
 */
public class Hmma02401Logic extends Hmma024Logic {

	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;
    /**
     * 月会費商品Dao
     */
    public MonthlyMembershipFeeGoodsDao monthlyMembershipFeeGoodsDao;

    /**
     *月会費商品詳細Dao
     */
    public MonthlyMembershipFeeGoodsDeatailsDao monthlyMembershipFeeGoodsDetailsDao;

	/**
	 * 商品明細TBL DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 原材料TBL DAO
	 */
	public GoodsMaterialDao goodsMaterialDao;

	/**
	 * 店舗グループマッピングTBL DAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;

	/**
	 * 業務用商品TBL DAO
	 */
	public GoodsWorkDao goodsWorkDao;

	/**
	 * 業務商品明細TBL DAO
	 */
	public GoodsWorkDetailsDao goodsWorkDetailsDao;

	/**
	 * コースチケットTBL DAO
	 */
	public CourseTicketsDao courseTicketsDao;

	/**
	 * コースチケット詳細TBL DAO
	 */
	public CourseTicketsDetailsDao courseTicketsDetailsDao;

	/**
	 * チャージチケットTBL DAO
	 */
	public ChargeTicketsDao chargeTicketsDao;

	/**
	 * 特定機材利用商品TBL DAO
	 */
	public GoodsSpecificEquipmentDao goodsSpecificEquipmentDao;

	/**
	 * 工程詳細DAO
	 */
	public ProcessDetailsDao processDetailsDao;

	/**
	 * 工程回目DAO
	 */
	public ProcessRoundDao processRoundDao;

	/**
	 * INSERTデータのメルマガテンプレート番号
	 */
	private String insGoodsId;

	/**
	 * INSERTデータの業務商品ID
	 */
	private String insGoodsWorkId;

	/**
	 * オプション商品DAO
	 */
	public GoodsOptionMappingDao goodsOptionMappingDao;

	/**
	 * 商品個別消費税DAO
	 */
	public GoodsTaxDao goodsTaxDao;

	/**
	 * 商品共通ロジック
	 */
	public transient GoodsLogic goodsLogic;

	/**
	 * 画像の登録
	 *
	 * @param page
	 * @param insGoodsId
	 * @throws IOException
	 */
	public void insImageFile(final Hmma02401Page page, String insGoodsId) throws IOException {

		String realDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
		String rootUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);


		String srcPath =
			realDir + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			page.getHansokuUserDto().getCompanyCd() + File.separator +
			HmConst.GOODS_FOLDER_NAME + File.separator +
			"temp" + File.separator + page.tempFolder;

		String wFilePath =
				realDir + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				page.getHansokuUserDto().getCompanyCd() + File.separator +
				HmConst.GOODS_FOLDER_NAME + File.separator +
				insGoodsId + File.separator +
				HmConst.GOODS_IMG_FOLDER_NAME;

		//サムネイル画像
		if (!GrStr.isBlank(page.thumbnailImageUrl)) {
    		GrFile.copyFile(
    				srcPath + File.separator +  HmConst.GOODS_THUMBNAIL_FOLDER_NAME + File.separator + GrFile.getFnameFromUrl(page.thumbnailImageUrl),
    				wFilePath + File.separator + "thumbnail." + GrFile.getExtention(GrFile.getFnameFromUrl(page.thumbnailImageUrl)));
		}

		//商品詳細画像
		int idx = 1;
		if (page.goodsImageItems != null && page.goodsImageItems.size() > 0) {
			for (String imageUrl : page.goodsImageItems) {
    			String tmpImagePath = imageUrl.replace(rootUrl, realDir + File.separator);
    			tmpImagePath = tmpImagePath.replace("/", File.separator);
        		GrFile.copyFile(tmpImagePath, wFilePath + File.separator + HmConst.GOODS_DETAIL_FOLDER_NAME + File.separator +
        		String.format("%1$03d", idx) + "-" + GrFile.getFnameFromUrl(imageUrl));
        		idx++;
			}
		}

		//テンポラリフォルダの削除
		GrFile.del(srcPath);

	}

	/**
	 * 画像の登録(コースチケット部位アイコン)
	 *
	 * @param page
	 * @param insGoodsId
	 * @throws IOException
	 */
	public void insImageFileCourseTickets(final Hmma02401Page page, String insGoodsId, Integer roundNo, String FileName) throws IOException {

		String realDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);

		String srcPath =
			realDir + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			page.getHansokuUserDto().getCompanyCd() + File.separator +
			HmConst.GOODS_FOLDER_NAME + File.separator +
			"temp" + File.separator + page.tempFolder2;

		String wFilePath =
				realDir + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				page.getHansokuUserDto().getCompanyCd() + File.separator +
				HmConst.GOODS_FOLDER_NAME + File.separator +
				insGoodsId  + File.separator +  COURCE_TIKET_FOLDER + File.separator +
				roundNo + File.separator +
				HmConst.GOODS_IMG_FOLDER_NAME;

		//アイコン画像
		if (!GrStr.isBlank(FileName)) {
    		GrFile.copyFile(
    				srcPath + File.separator +  HmConst.GOODS_THUMBNAIL_FOLDER_NAME + File.separator + FileName,
    				wFilePath + File.separator + FileName);
		}
	}

	/**
	 * 商品登録
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int insGoods(final Hmma02401Page page)
	{
		//商品TBL登録
		final GoodsDto goodsDto4Ins = this.setGoodsDto(page);
		//商品ＩＤ取得セット（オフィスコード:0+"-"+端末ID:0+"-"+シリアル）
		this.insGoodsId = "0-0-" + this.goodsDao.getNextvalGoodsIdSeq();
		goodsDto4Ins.setGdsGoodsId(this.insGoodsId);

		//顧客グループごとの金額設定有り
		if (page.kokyakuGroupGoodsAmountItems != null && page.kokyakuGroupGoodsAmountItems.size() > 0) {
			goodsDto4Ins.setGdsKokyakuGrpAmountFlg(true);
		} else {
			goodsDto4Ins.setGdsKokyakuGrpAmountFlg(false);
		}

		int cnt = this.goodsDao.insert(goodsDto4Ins);

		if(page.posRestrantFlg){
			//商品使用材料TBL登録
	        for(ChmMaterialGroupExpDto cmgDto : (List<ChmMaterialGroupExpDto>) page.materialGroupItems){
	            for(MaterialExpDto matDto : (List<MaterialExpDto>) cmgDto.getMaterialItems()){
	            	if(matDto.isGoodsUseFlg()){
	            		GoodsMaterialDto gmDto = new GoodsMaterialDto();
	            		gmDto.setCompanyCd(matDto.getCompanyCd());
	            		gmDto.setGoodsId(this.insGoodsId);
	            		gmDto.setMaterialCd(matDto.getMatMaterialCd());
	            		gmDto.setSysInfo(
	            				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
	            		//登録
	            		this.goodsMaterialDao.insert(gmDto);
	            	}
	            }
	        }
		}

		//更領収書区分登録
		this.saveReceiptGroupingGoods(goodsDto4Ins, page.getHansokuUserDto());

		return cnt;
	}

	/**
	 * 画面情報を商品テーブルDTOに設定
	 * @param  ページクラス
	 * @return 商品DTO
	 */
	private GoodsDto setGoodsDto(final Hmma02401Page page){

		GoodsDto goodsDto = new GoodsDto();

		//会社コード
		goodsDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		//店舗グループ
		goodsDto.setTenpoGroupNo(page.tenpoGroup);
		//商品グループ
		goodsDto.setGdsGoodsGroup(page.goodsGroup);
		//商品名
		goodsDto.setGdsGoodsName(page.goodsName);
		//フリガナ
		if(!GrStr.isBlank(page.goodsNameKana)){
			goodsDto.setGdsGoodsNameKana(page.goodsNameKana);
			goodsDto.setGdsGoodsKashira(page.goodsNameKana.substring(0,1));
		}
		//商品略称
		if (!GrStr.isBlank(page.abbreviateGoodsName)) {
			goodsDto.setGdsAbbreviateGoodsName(page.abbreviateGoodsName);
		}

		//商品金額フラグ（0：一括、1：店舗ごと）
		if (!GrStr.isBlank(page.gdsGoodsPriceFlg)) {	//gdsGoodsPriceFlgがnullになる場合があったので対策
			goodsDto.setGdsGoodsPriceFlg(page.gdsGoodsPriceFlg);
		} else {
			goodsDto.setGdsGoodsPriceFlg(HmConst.REGISTER_UNIT);
		}

		//サムネイル画像
		if (!GrStr.isBlank(page.thumbnailImageUrl)) {
			goodsDto.setGdsGoodsImage("thumbnail." + GrFile.getExtention(GrFile.getFnameFromUrl(page.thumbnailImageUrl)));
		}

		//ポイントフラグ（0：一括、1：店舗ごと）
		goodsDto.setGdsPointFlg(page.gdsPointFlg);

		//売上区分
		goodsDto.setGdsSalesKbn(page.goodsSalesKbn);

		//レコメンド対応フラグ
		if(page.posBarberFlg){
			goodsDto.setGdsRecomendFlg(page.recomendFlg);
		}

		//ECサイト商品説明
		goodsDto.setGdsGoodsText(page.goodsText);

		//商品フッタフリーペース
		goodsDto.setGdsFooterFreeSpace(page.gdsFooterFreeSpace);

		//SD物販商品説明
		//HTML形式
		if (page.gdsSdGoodsTextKbn != null && "2".equals(page.gdsSdGoodsTextKbn)) {
			goodsDto.setGdsSdGoodsText(page.sdGoodsTextHtml);
		//テキスト形式
		} else {
			goodsDto.setGdsSdGoodsText(page.sdGoodsText);
		}
		goodsDto.setGdsSdGoodsTextKbn(page.gdsSdGoodsTextKbn);

		//仕入先フラグ（0：一括、1：店舗ごと）（売上区分が店販のときだけ設定する）
		if(HmConst.GOODS_SALES_KBN_SELL.equals(page.goodsSalesKbn)){
			goodsDto.setGdsSupplierFlg(page.gdsSupplierFlg);
		}else{
			//売上区分が店販以外の場合、NULLになるとまずいので一括を設定する
			goodsDto.setGdsSupplierFlg(HmConst.REGISTER_ALL);
		}

		//チケット（回数券）区分
		goodsDto.setGdsTicketKbn(page.gdsTicketKbn);

		//頭金最低金額
		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(page.gdsTicketKbn)) {

			goodsDto.setGdsHandselMin(page.courseGdsHandselMin);
		} else if (HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(page.gdsTicketKbn)) {

			goodsDto.setGdsHandselMin(page.chargeGdsHandselMin);

		} else {
			goodsDto.setGdsHandselMin(0);
		}

		//サービス表示区分、帳票区分（商品区分が技術のときのみ入力）
		if(HmConst.GOODS_SALES_KBN_TECH.equals(page.goodsSalesKbn)){
			goodsDto.setGdsServiceDispKbn(page.gdsServiceDispKbn);
			goodsDto.setGdsReportKbn(page.gdsReportKbn);
		} else {
			goodsDto.setGdsServiceDispKbn(true);
			goodsDto.setGdsReportKbn(HmConst.GDS_REPORT_KBN_OTHER);
		}

		//アプローチ商品フラグ（0：一括、1：店舗ごと）
		goodsDto.setGdsApproachFlg(page.gdsApproachFlg);

		//公開商品コード
		goodsDto.setGdsPublicGoodsCd(page.gdsPublicGoodsCd);

		//メーカー品番
		goodsDto.setGdsManufacturerPartNumber(page.gdsManufacturerPartNumber);

		// LiveMembersへの表示設定フラグ（0：一括、1：店舗ごと）
		goodsDto.setGdsServiceDispFlg(page.gdsServiceDispFlg);

		goodsDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		// 商品個別消費税
		if( 0 < Integer.parseInt(page.goodsTax)){
			goodsDto.setGdsGoodsTaxCd(Integer.parseInt(page.goodsTax));
		} else {
			goodsDto.setGdsGoodsTaxCd(null);
		}

		// 保険診療区分
		if (!(HmConst.GOODS_SALES_KBN_TECH.equals(page.goodsSalesKbn) &&
				HmConst.GDS_TICKET_KBN_NOT_TICKET.equals(page.gdsTicketKbn)) ||
				GrStr.isBlank(page.medicalKbn) || "－".equals(page.medicalKbn) ||
				HmConst.MEDICAL_KBN_FREE.equals(page.medicalKbn)) {
			// 通常技術商品以外・診療区分が「－」「自由」の場合は保険診療外商品
			goodsDto.setGdsHealthInsuranceTreatmentKbn(HmConst.INSURANCE_PRACTICE_OUTSIDE);
		} else {
			goodsDto.setGdsHealthInsuranceTreatmentKbn(HmConst.HEALTH_INSURANCE_TREATMENT);
		}

		// 領収書区分
		goodsDto.setReceiptGroupingCd(page.receiptGroupingCd);

		// 診療区分
		if (!"－".equals(page.medicalKbn)) {
			goodsDto.setMedicalKbn(page.medicalKbn);
		} else {
			goodsDto.setMedicalKbn(null);
		}

		// トータル時間算出フラグ
		goodsDto.setTotalTimeFlg(page.totalTimeFlg);

		// 業務商品紐付フラグ
		goodsDto.setGoodsWorkLinkFlg(page.goodsWorkLinkFlg);

		// 実費・物販区分
		if (!"－".equals(page.actualExpenseGoodsSaleKbn)) {
			goodsDto.setActualExpenseGoodsSaleKbn(page.actualExpenseGoodsSaleKbn);
		} else {
			goodsDto.setActualExpenseGoodsSaleKbn(null);
		}

		// 売上区分＝技術の場合、最低施術間隔（日数）を設定する
		if (HmConst.GOODS_SALES_KBN_TECH.equals(page.goodsSalesKbn)) {
			goodsDto.setMedicalIntervalDays(page.medicalIntervalDays);
		}

		// HPBクーポン名
		goodsDto.setHpbCouponName(page.hpbCouponName);

		return goodsDto;
	}

	/**
	 * 登録した商品番号を取得
	 * @return
	 */
	public String getInsGoodsId() {

		return this.insGoodsId;
	}

	/**
	 * 商品明細登録
	 * @param  ページクラス
	 * @return 登録件数
	 *
 	 * @author kakuta
	 */
	public int[] insGoodsDetails(Hmma02401Page page) {

		int cnt = 0;

		if (page.goodsDetailsItems == null) {
			page.goodsDetailsItems =
				goodsDetailsDao.selectByTenpoGroupNo(Integer.valueOf(page.tenpoGroup));
		}

		//商品明細TBL登録
		boolean unsetSameGoodsIdFlg = false ;
		for (GoodsDetailsDto gdDto : page.goodsDetailsItems) {
			GoodsDetailsDto goodsDetails = this.setGoodsDetailsDto(page, gdDto) ;
			if ( null != goodsDetails.getGddSameGoodsWorkId() ) {
				GoodsWorkDetailsDto goodsWorkDetails = this.goodsWorkDetailsDao.selectById(
						goodsDetails.getCompanyCd(), goodsDetails.getGddSameGoodsWorkId(), goodsDetails.getOfficeCd()) ;
				if ( null != goodsWorkDetails && null != goodsWorkDetails.getGwdSameGoodsSellId()
						&& !"0".equals(goodsWorkDetails.getGwdSameGoodsSellId()) ) {
					unsetSameGoodsIdFlg = true ;
					break ;
				}
			}
		}

		for (GoodsDetailsDto gdDto : page.goodsDetailsItems) {
			GoodsDetailsDto goodsDetails = this.setGoodsDetailsDto(page, gdDto) ;
			if ( true == unsetSameGoodsIdFlg ) {
				goodsDetails.setGddSameGoodsWorkId(null) ;
			}
			cnt += this.goodsDetailsDao.insert(goodsDetails);
		}

		if ( false == unsetSameGoodsIdFlg ) {
			for (GoodsDetailsDto gdDto : page.goodsDetailsItems) {
				GoodsDetailsDto goodsDetails = this.setGoodsDetailsDto(page, gdDto) ;
				if ( null != goodsDetails.getGddSameGoodsWorkId() ) {
					GoodsWorkDetailsDto goodsWorkDetails = this.goodsWorkDetailsDao.selectById(goodsDetails.getCompanyCd(), goodsDetails.getGddSameGoodsWorkId(), goodsDetails.getOfficeCd()) ;
					if ( null != goodsWorkDetails && null == goodsWorkDetails.getGwdSameGoodsSellId() ) {
						this.goodsWorkDetailsDao.updateSameGoodsSellId(goodsDetails.getCompanyCd(), goodsDetails.getGddSameGoodsWorkId(), goodsDetails.getOfficeCd(), goodsDetails.getGddGoodsId()) ;
					}
				}
			}
		}

		int ret[] = new int[2];
		ret[0] = cnt;
		if ( false == unsetSameGoodsIdFlg ) {
			ret[1] = 0 ;
		} else {
			ret[1] = 1 ;
		}

		return ret;
	}

	/**
	 * 画面情報を商品明細テーブルDTOに設定
	 * @param  ページクラス
	 * @return 商品明細DTO
	 * @throws ParseException
	 */
	private GoodsDetailsDto setGoodsDetailsDto(Hmma02401Page page, GoodsDetailsDto gdDto) {

		//商品ID（オフィスコード+"-"+端末ID+"-"+シリアル）
		gdDto.setGddGoodsId(this.insGoodsId);
		if (HmConst.REGISTER_ALL.equals(page.gdsGoodsPriceFlg)) {
			//価格入力フラグ（ture：価格を入力する。false：価格固定）
			gdDto.setGddPriceInputFlg(page.gddPriceInputFlg);
			//商品金額(税込)
			if(!page.gddPriceInputFlg){
				gdDto.setGddGoodsPrice(page.gddGoodsPrice);
			}else{
				gdDto.setGddGoodsPrice(0);
			}
			//商品原価(税込)
			gdDto.setGddGoodsCost(page.gddGoodsCost);
		}
		if (HmConst.REGISTER_ALL.equals(page.gdsPointFlg)) {
			//ポイント区分（無、自動、手動）
			gdDto.setGddPointKbn(page.gddPointKbn);
		}
		//同一商品
		if("0" != page.sameGoodsWorkSelected){
			gdDto.setGddSameGoodsWorkId(page.sameGoodsWorkSelected);
		}
		//仕入先（売上区分が店販のときだけ設定する）
		if(HmConst.GOODS_SALES_KBN_SELL.equals(page.goodsSalesKbn)){
			if(HmConst.REGISTER_ALL.equals(page.gdsSupplierFlg)){
				gdDto.setGddSupplierCd(page.gddSupplierCd);
			}
		}else{
			gdDto.setGddSupplierCd(null);
		}

		// Live Membersへの表示設定
		if(HmConst.GOODS_SALES_KBN_SELL.equals(page.goodsSalesKbn)) {
			//店販ならば、LiveMembers非表示店舗フラグを非表示：falseにする
			gdDto.setGddLivemembersExcludeShop(false);
		} else if (HmConst.REGISTER_ALL.equals(page.gdsServiceDispFlg)) {
			// 一括を選択時
			gdDto.setGddLivemembersExcludeShop(page.gdsServiceDispKbn);
		}

		//トータル時間算出区分(true:設定する、false:設定しない)
		if(HmConst.REGISTER_ALL.equals(page.totalTimeFlg)) {
			gdDto.setTotalTimeKbn(page.totalTimeKbn);
		} else {
			gdDto.setTotalTimeKbn((gdDto.isTotalTimeKbn() == null) ? false : gdDto.isTotalTimeKbn());
		}

		gdDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(),
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		return gdDto;
	}

	/**
	 * アプローチ商品登録
	 * @param  ページクラス
	 *
	 */
	public void insApproachGoods(Hmma02401Page page) {

		//一括でアプローチ商品が無い場合は登録しない
		if (HmConst.REGISTER_ALL.equals(page.gdsApproachFlg) && !(page.lumpApproachGoodsDtoItems != null && page.lumpApproachGoodsDtoItems.size() > 0)) {
			return;
		}

		//店舗ごとでアプローチ商品が無い場合は登録しない
		if (HmConst.REGISTER_UNIT.equals(page.gdsApproachFlg) && !(page.approachGoodsItems != null && page.approachGoodsItems.size() > 0)) {
			return;
		}

		//一括のときは所属店舗グループが変更されていることがあるので店舗リストを取り直す
		if (HmConst.REGISTER_ALL.equals(page.gdsApproachFlg)) {
			page.approachGoodsItems =
				approachGoodsDao.selectByTenpoGroupNo(Integer.valueOf(page.tenpoGroup), null);
		}

		if (page.approachGoodsItems != null) {

    		//アプローチ商品TBL登録
    		for (ApproachGoodsDto approachGoodsDto : page.approachGoodsItems) {

    			//一括
    			if (HmConst.REGISTER_ALL.equals(page.gdsApproachFlg)) {

        			for (GoodsDto goodsDto : page.lumpApproachGoodsDtoItems) {
            			this.approachGoodsDao.insert(this.setApproachGoodsDto(page, goodsDto.getGdsGoodsId(), approachGoodsDto));
        			}

        		//店舗ごと
    			} else {

        			//アプローチ商品が無い場合は登録しない
    				if (approachGoodsDto.getOfficeApproachGoodsItems() == null || approachGoodsDto.getOfficeApproachGoodsItems().size() == 0) {
        				continue;
        			}

        			for (GoodsDto goodsDto : approachGoodsDto.getOfficeApproachGoodsItems()) {
            			this.approachGoodsDao.insert(this.setApproachGoodsDto(page, goodsDto.getGdsGoodsId(), approachGoodsDto));
        			}
    			}
    		}

		}
	}

	/**
	 * 画面情報をアプローチ商品テーブルDTOに設定
	 * @param  ページクラス
	 * @return アプローチ商品DTO
	 * @throws ParseException
	 */
	private ApproachGoodsDto setApproachGoodsDto(Hmma02401Page page, String approachGoodsId, ApproachGoodsDto approachGoodsDto) {

		//アプローチ商品ID
		approachGoodsDto.setApproachGoodsId(approachGoodsId);

		//販売商品ID
		approachGoodsDto.setSellGoodsId(this.insGoodsId);

    	//登録ユーザ
    	approachGoodsDto.setRegUser(page.getHansokuUserDto().getHaUserId());
    	//登録日付
    	approachGoodsDto.setRegDate(GrDate.getSysTimestamp());
    	//更新ユーザ
    	approachGoodsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
    	//更新日付
    	approachGoodsDto.setTimestamp(GrDate.getSysTimestamp());

		return approachGoodsDto;
	}

	/**
	 * 顧客グループごと商品金額
	 * @param  顧客グループごと商品金額
	 */
	public void insKokyakuGroupGoodsAmount(List<KokyakuGroupGoodsAmountDto> kokyakuGroupGoodsAmountItems) {

		for (KokyakuGroupGoodsAmountDto kokyakuGroupGoodsAmountDto : kokyakuGroupGoodsAmountItems) {
			kokyakuGroupGoodsAmountDto.setKgaGoodsId(this.insGoodsId);
			kokyakuGroupGoodsAmountDao.insert(kokyakuGroupGoodsAmountDto);
		}
	}

	/**
	 * 業務用商品登録
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int insGoodsWork(final Hmma02401Page page)
	{
		//商品TBL登録
		final GoodsWorkDto goodsWorkDto4Ins = this.setGoodsWorkDto(page);
		//商品ＩＤ取得セット（オフィスコード:0+"-"+端末ID:0+"-"+シリアル）
		this.insGoodsWorkId = "0-0-" + this.goodsDao.getNextvalGoodsIdSeq();
		goodsWorkDto4Ins.setGwGoodsWorkId(this.insGoodsWorkId);

		int cnt = this.goodsWorkDao.insert(goodsWorkDto4Ins);

		return cnt;
	}

	/**
	 * 画面情報を業務用商品テーブルDTOに設定
	 * @param  ページクラス
	 * @return 商品DTO
	 */
	private GoodsWorkDto setGoodsWorkDto(final Hmma02401Page page){

		GoodsWorkDto goodsWorkDto = new GoodsWorkDto();

		//会社コード
		goodsWorkDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		//店舗グループ
		goodsWorkDto.setTenpoGroupNo(page.tenpoGroupWork);
		//商品グループ
		goodsWorkDto.setGwGoodsGroupWork(page.goodsGroupWork);
		//商品名
		goodsWorkDto.setGwGoodsWorkName(page.goodsWorkName);
		//フリガナ
		if(!GrStr.isBlank(page.goodsWorkNameKana)){
			goodsWorkDto.setGwGoodsWorkNameKana(page.goodsWorkNameKana);
			goodsWorkDto.setGwGoodsWorkKashira(page.goodsWorkNameKana.substring(0,1));
		}

		//売上区分
		goodsWorkDto.setGwSalesKbn(page.goodsSalesKbn);

		//仕入先フラグ（0：一括、1：店舗ごと）
		goodsWorkDto.setGwSupplierFlg(page.gwSupplierFlg);

		//公開商品コード
		goodsWorkDto.setGwPublicGoodsCd(page.gwPublicGoodsCd);

		//メーカー品番
		goodsWorkDto.setGwManufacturerPartNumber(page.gwManufacturerPartNumber);

		goodsWorkDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		//商品原価フラグ（0：一括、1：店舗ごと）
		goodsWorkDto.setGwGoodsCostFlg(page.gwGoodsCostFlg);

		return goodsWorkDto;
	}

	/**
	 * 商品明細登録
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int[] insGoodsWorkDetails(Hmma02401Page page) {

		int cnt = 0;

		if (page.goodsWorkDetailsItems == null) {
			page.goodsWorkDetailsItems =
				goodsWorkDetailsDao.selectByTenpoGroupNo(Integer.valueOf(page.tenpoGroup));
		}

		//商品明細TBL登録
		boolean unsetSameGoodsWorkIdFlg = false ;
		for (GoodsWorkDetailsDto gwdDto : page.goodsWorkDetailsItems) {
			GoodsWorkDetailsDto goodsWorkDetails = this.setGoodsWorkDetailsDto(page, gwdDto) ;
			//同一商品を設定している場合
			if ( null != goodsWorkDetails.getGwdSameGoodsSellId() ) {
				//既に同一商品として扱われていないかチェック
				GoodsDetailsDto goodsDetails = this.goodsDetailsDao.selectById(goodsWorkDetails.getCompanyCd(), goodsWorkDetails.getGwdSameGoodsSellId(), goodsWorkDetails.getOfficeCd()) ;
				if ( null != goodsDetails && null != goodsDetails.getGddSameGoodsWorkId() ) {
					//既に同一商品として扱われていたらフラグをtrue
					unsetSameGoodsWorkIdFlg = true ;
					break ;
				}
			}
		}

		for (GoodsWorkDetailsDto gwdDto : page.goodsWorkDetailsItems) {
			GoodsWorkDetailsDto goodsWorkDetails = this.setGoodsWorkDetailsDto(page, gwdDto) ;
			//既に同一商品として扱われている場合
			if ( true == unsetSameGoodsWorkIdFlg ) {
				//同一商品をクリアする。
				goodsWorkDetails.setGwdSameGoodsSellId(null) ;
			}
			cnt += this.goodsWorkDetailsDao.insert(goodsWorkDetails);
		}

		if ( false == unsetSameGoodsWorkIdFlg ) {
			for (GoodsWorkDetailsDto gwdDto : page.goodsWorkDetailsItems) {
				GoodsWorkDetailsDto goodsWorkDetails = this.setGoodsWorkDetailsDto(page, gwdDto) ;
				if ( null != goodsWorkDetails.getGwdSameGoodsSellId() ) {
					GoodsDetailsDto goodsDetails = this.goodsDetailsDao.selectById(goodsWorkDetails.getCompanyCd(), goodsWorkDetails.getGwdSameGoodsSellId(), goodsWorkDetails.getOfficeCd()) ;
					if ( null != goodsDetails && null == goodsDetails.getGddSameGoodsWorkId() ) {
						this.goodsDetailsDao.updateSameGoodsWorkId(goodsWorkDetails.getCompanyCd(), goodsWorkDetails.getGwdSameGoodsSellId(), goodsWorkDetails.getOfficeCd(), goodsWorkDetails.getGwdGoodsWorkId()) ;
					}
				}
			}
		}

		if(page.setFlg) {
			if (page.goodsWorkDetailsDtoItems != null) {
				for (GoodsWorkDetailsDto gwdDto : page.goodsWorkDetailsDtoItems) {
					GoodsWorkDetailsDto goodsWorkDetails = this.setGoodsWorkDetailsDto(page, gwdDto) ;

					cnt += this.goodsWorkDetailsDao.updateGoodsWorkUsageCountDspOrder(goodsWorkDetails.getCompanyCd(), goodsWorkDetails.getGwdGoodsWorkId(),
							goodsWorkDetails.getGoodsWorkUsageCountKbn(), goodsWorkDetails.getGoodsWorkUsageCountDspOrder());
				}
			}
		} else {
			if (page.goodsWorkDetailsDtoItems != null) {
				for (GoodsWorkDetailsDto gwdDto : page.goodsWorkDetailsDtoItems) {
					GoodsWorkDetailsDto goodsWorkDetails = this.setGoodsWorkDetailsDto(page, gwdDto) ;

					cnt += this.goodsWorkDetailsDao.updateGoodsWorkUsageCountKbnAndDspOrder(goodsWorkDetails.getCompanyCd(),
							goodsWorkDetails.getOfficeCd(), goodsWorkDetails.getGwdGoodsWorkId(), goodsWorkDetails.getGoodsWorkUsageCountKbn(), goodsWorkDetails.getGoodsWorkUsageCountDspOrder());
				}
			}
		}

		int ret[] = new int[2];
		ret[0] = cnt;
		if ( false == unsetSameGoodsWorkIdFlg ) {
			ret[1] = 0 ;
		} else {
			ret[1] = 1 ;
		}

		return ret;
	}

	/**
	 * 画面情報を業務商品明細テーブルDTOに設定
	 * @param  ページクラス
	 * @return 業務商品明細DTO
	 */
	private GoodsWorkDetailsDto setGoodsWorkDetailsDto(Hmma02401Page page, GoodsWorkDetailsDto gwdDto) {

		if(gwdDto.getGwdGoodsWorkId() == null) {
			//商品ID（オフィスコード+"-"+端末ID+"-"+シリアル）
			gwdDto.setGwdGoodsWorkId(this.insGoodsWorkId);
		}

		//仕入先
		if(HmConst.REGISTER_ALL.equals(page.gwSupplierFlg)){
			gwdDto.setGwdSupplierCd(page.gwdSupplierCd);
		}

		//同一商品
		if("0" != page.sameGoodsSellSelected){
			gwdDto.setGwdSameGoodsSellId(page.sameGoodsSellSelected);
		}

		gwdDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(),
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		//商品原価
		if(HmConst.REGISTER_ALL.equals(page.gwGoodsCostFlg)){
			gwdDto.setGwdGoodsCost(page.gwdGoodsCost);
		}

		return gwdDto;
	}

	/**
	 * 商品明細取得
	 * @param  店舗グループ
	 * @return 商品明細リスト
	 */
	public List<GoodsDetailsDto> getGoodsDetailsList(Integer tenpoGroup) {

		List<GoodsDetailsDto> goodsDetailsItems = goodsDetailsDao.selectByTenpoGroupNo(tenpoGroup);

		return goodsDetailsItems;
	}

	/**
	 * コースチケット登録
	 * @param  ページクラス
	 * @throws IOException
	 *
	 */
	public void insCourseTickets(Hmma02401Page page) throws IOException {

		CourseTicketsDto courseTicketsDto = new CourseTicketsDto();

    	//会社コード
    	courseTicketsDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
    	//商品コード
    	courseTicketsDto.setGoodsId(this.insGoodsId);
    	//利用可能日数
    	if (page.limitDaysFlg) {
    		courseTicketsDto.setLimitDays(page.limitDays);
    	} else {
    		courseTicketsDto.setLimitDays(0);
    	}
    	//合計回数
    	courseTicketsDto.setTotalRound(page.totalRound);
    	//合計施術時間（分）
    	courseTicketsDto.setTotalWorkingMins(GrDate.minuteToTimestamp(page.totalWorkingMins));
    	//合計利用金額
    	courseTicketsDto.setTotalAvailablePrice(page.totalAvailablePrice);
    	courseTicketsDto.setRegUser(page.getHansokuUserDto().getHaUserId());
    	courseTicketsDto.setRegDate(GrDate.getSysTimestamp());
    	courseTicketsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
    	courseTicketsDto.setTimestamp(GrDate.getSysTimestamp());

    	//特定機材設定範囲
    	courseTicketsDto.setGoodsEquipmentSettingFlg(page.goodsEquipmentSettingFlg);

    	courseTicketsDao.insert(courseTicketsDto);

    	//コースチケット詳細
    	int roundNo = 1;
    	for (CourseTicketsDetailsDto courseTicketsDetailsDto : page.courseTicketsDetailsDtoItems) {

            //会社コード
        	courseTicketsDetailsDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
        	//商品コード
        	courseTicketsDetailsDto.setGoodsId(this.insGoodsId);
        	//回数
        	courseTicketsDetailsDto.setRoundNo(roundNo);
        	//施術時間（分）
        	courseTicketsDetailsDto.setWorkingMins(GrDate.minuteToTimestamp(courseTicketsDetailsDto.getInputWorkingMins()));
        	courseTicketsDetailsDto.setRegUser(page.getHansokuUserDto().getHaUserId());
        	courseTicketsDetailsDto.setRegDate(GrDate.getSysTimestamp());
        	courseTicketsDetailsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
        	courseTicketsDetailsDto.setTimestamp(GrDate.getSysTimestamp());

        	if(page.isCustomizeRinx() && !GrStr.isBlank(courseTicketsDetailsDto.getThumbnailImageUrl())) {
        		//施術バナー
            	courseTicketsDetailsDto.setRoundBanner(GrFile.getFnameFromUrl(courseTicketsDetailsDto.getThumbnailImageUrl()));
            	//画像保存
            	insImageFileCourseTickets(page,getInsGoodsId(),roundNo,courseTicketsDetailsDto.getRoundBanner());
        	}

        	courseTicketsDetailsDao.insert(courseTicketsDetailsDto);
        	roundNo++;
    	}

		// Process Round Insert
		if (HmConst.REGISTER_ALL.equals(page.gdsCourseTicketPriceFlg)) {
			for (GoodsDetailsDto gdDto : page.goodsDetailsItems) {
				for (CourseTicketsDetailsDto ctdDto : page.courseTicketsDetailsDtoItems) {
					for (ProcessRoundDto prDto : ctdDto.getProcessRoundItems()) {
						prDto.setCompanyCd(ctdDto.getCompanyCd());
						prDto.setOfficeCd(gdDto.getOfficeCd());
						prDto.setPrcGoodsId(ctdDto.getGoodsId());
						prDto.setPrcRoundNo(ctdDto.getRoundNo());
						prDto.setProcessSetFlg(HmConst.REGISTER_ALL);
						ProcessRoundDto selPrDto = this.processRoundDao.selectById(prDto.getCompanyCd(),
								prDto.getOfficeCd(), prDto.getPrcGoodsId(), prDto.getPrcRoundNo(),
								prDto.getProcessId());
						if (selPrDto == null) {
							prDto.setRegUser(page.getHansokuUserDto().getHaUserId());
							prDto.setRegDate(GrDate.getSysTimestamp());
							prDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
							prDto.setTimestamp(GrDate.getSysTimestamp());
							this.processRoundDao.insert(prDto);
						} else {
							prDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
							prDto.setTimestamp(selPrDto.getTimestamp());
							this.processRoundDao.update(prDto);
						}
					}
				}
			}
		} else {
			for (GoodsDetailsDto gdDto : page.goodsDetailsItems) {
				for (CourseTicketsDetailsDto ctdDto : page.courseTicketsDetailsDtoItems) {
					if (ctdDto.getProcessRoundItems() == null) {
						continue;
					}
					for (ProcessRoundDto prDto : ctdDto.getProcessRoundItems()) {
						prDto.setCompanyCd(ctdDto.getCompanyCd());
						prDto.setOfficeCd(gdDto.getOfficeCd());
						prDto.setPrcGoodsId(ctdDto.getGoodsId());
						prDto.setPrcRoundNo(ctdDto.getRoundNo());
						prDto.setProcessSetFlg(HmConst.REGISTER_UNIT);
						ProcessRoundDto selPrDto = this.processRoundDao.selectById(prDto.getCompanyCd(),
								prDto.getOfficeCd(), prDto.getPrcGoodsId(), prDto.getPrcRoundNo(),
								prDto.getProcessId());
						if (selPrDto == null) {
							prDto.setRegUser(page.getHansokuUserDto().getHaUserId());
							prDto.setRegDate(GrDate.getSysTimestamp());
							prDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
							prDto.setTimestamp(GrDate.getSysTimestamp());
							this.processRoundDao.insert(prDto);
						} else {
							prDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
							prDto.setTimestamp(selPrDto.getTimestamp());
							this.processRoundDao.update(prDto);
						}
					}
				}
			}
		}

    	if(page.isCustomizeRinx()){
    		String realDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
        	String srcPath =
        			realDir + File.separator +
        			HmConst.COMPANY_FOLDER_NAME + File.separator +
        			page.getHansokuUserDto().getCompanyCd() + File.separator +
        			HmConst.GOODS_FOLDER_NAME + File.separator +
        			"temp" + File.separator + page.tempFolder2;
        	GrFile.del(srcPath);
    	}
	}

		/**
		 * 月会費登録
		 * @param  ページクラス
		 * @throws IOException
		 *
		 */
		   public void insSubscriptionTickets(Hmma02401Page page) throws IOException {

			   MonthlyMembershipFeeGoodsDto monthlyMembershipFeeGoodsDto = new MonthlyMembershipFeeGoodsDto();
			   //会社コード
		        monthlyMembershipFeeGoodsDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		       //商品ID
		        monthlyMembershipFeeGoodsDto.setGoodsId(this.insGoodsId);
		    	//利用回数/月間
		    	if (page.subscriptionUsageCountFlag) {
		    		monthlyMembershipFeeGoodsDto.setUsageFrequency(page.usageFrequency);
		    	} else {
		    		monthlyMembershipFeeGoodsDto.setUsageFrequency(0);
		    	}
		        //登録ユーザ
		        monthlyMembershipFeeGoodsDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		        //登録日付
		        monthlyMembershipFeeGoodsDto.setRegDate(GrDate.getSysTimestamp());
		        //更新ユーザ
		        monthlyMembershipFeeGoodsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		       //特定機材設定範囲
		        monthlyMembershipFeeGoodsDto.setGoodsEquipmentSettingFlg(page.mmgoodsEquipmentSettingFlg);
		        //更新日付
		        monthlyMembershipFeeGoodsDto.setTimestamp(GrDate.getSysTimestamp());

		       //期限日
		        monthlyMembershipFeeGoodsDto.setDeadLine(page.deadLine);
		        //売上計上日
		        monthlyMembershipFeeGoodsDto.setSalesPostingDates(page.salesPostingDate);
		       //合計回数
		        monthlyMembershipFeeGoodsDto.setTotalRound(page.totalSubscriptionRound);
		        //合計施術時間(分)
		        monthlyMembershipFeeGoodsDto.setTotalWorkingMins(page.totalSubscriptionWorkingMins);
			    //合計利用金額
		        monthlyMembershipFeeGoodsDto.setTotalAvailablePrice(page.totalSubscriptionAvailablePrice);
		        monthlyMembershipFeeGoodsDao.insert(monthlyMembershipFeeGoodsDto);

		      //月会費更新詳細
		        int roundNo =1;

               for(MonthlyMembershipFeeGoodsDetailsDto monthlyMembershipFeeGoodsDetailsDto : page.monthlyMembershipFeeGoodsDetailsDtoItems) {
            	   //会社コード
                    monthlyMembershipFeeGoodsDetailsDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
                    //商品ID
                    monthlyMembershipFeeGoodsDetailsDto.setGoodsId(this.insGoodsId);
                    //回目
                    monthlyMembershipFeeGoodsDetailsDto.setRoundNo(roundNo);
                    //登録ユーザ
                    monthlyMembershipFeeGoodsDetailsDto.setRegUser(page.getHansokuUserDto().getHaUserId());
                    //登録日付
                    monthlyMembershipFeeGoodsDetailsDto.setRegDate(GrDate.getSysTimestamp());
                    //施術名称
                    monthlyMembershipFeeGoodsDetailsDto.setSmmfgName(monthlyMembershipFeeGoodsDetailsDto.getSmmfgName());
                    //施術工程略称
                    monthlyMembershipFeeGoodsDetailsDto.setAbbreviateSmmfgName(monthlyMembershipFeeGoodsDetailsDto.getAbbreviateSmmfgName());
                    //施術時間
                    monthlyMembershipFeeGoodsDetailsDto.setWorkingMins(monthlyMembershipFeeGoodsDetailsDto.getWorkingMins());
                    //利用金額
                    monthlyMembershipFeeGoodsDetailsDto.setAvalablePrice(monthlyMembershipFeeGoodsDetailsDto.getAvalablePrice());
                    //更新ユーザ
                    monthlyMembershipFeeGoodsDetailsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
                    //更新日付
                    monthlyMembershipFeeGoodsDetailsDto.setTimestamp(GrDate.getSysTimestamp());

                    monthlyMembershipFeeGoodsDetailsDao.insert(monthlyMembershipFeeGoodsDetailsDto);
                    roundNo++;
               }

	    }


	/**
	 * コースチケット詳細の工程
	 * 
	 * @param ページクラス
	 * @throws IOException
	 *
	 */
	public void upsertCourseTicketsDetailProcess(Hmma02401Page page) throws IOException {

		// コースチケット詳細
		int roundNo = 0;
		// 会計時指定 - コースチケット詳細の工程
		if (page.ticketAccountInputFlg) {
			if (null != page.courseTicketsDetailsDto && null != page.courseTicketsDetailsDto.getProcessRoundItems()) {
				for (GoodsDetailsDto gdDto : page.goodsDetailsItems) {
					for (ProcessRoundDto prDto : page.courseTicketsDetailsDto.getProcessRoundItems()) {
						prDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
						prDto.setOfficeCd(gdDto.getOfficeCd());
						prDto.setPrcGoodsId(this.insGoodsId);
						prDto.setPrcRoundNo(roundNo);
						prDto.setProcessSetFlg(HmConst.REGISTER_ALL);
						ProcessRoundDto selPrDto = this.processRoundDao.selectById(prDto.getCompanyCd(),
								prDto.getOfficeCd(), prDto.getPrcGoodsId(), prDto.getPrcRoundNo(),
								prDto.getProcessId());
						if (selPrDto == null) {
							prDto.setRegUser(page.getHansokuUserDto().getHaUserId());
							prDto.setRegDate(GrDate.getSysTimestamp());
							prDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
							prDto.setTimestamp(GrDate.getSysTimestamp());
							this.processRoundDao.insert(prDto);
						} else {
							prDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
							prDto.setTimestamp(selPrDto.getTimestamp());
							this.processRoundDao.update(prDto);
						}
					}
				}
			}
		}
	}

	/**
	 * チャージチケット登録
	 * @param  ページクラス
	 *
	 */
	public void insChargeTickets(Hmma02401Page page) {

		ChargeTicketsDto chargeTicketsDto = new ChargeTicketsDto();

    	//会社コード
    	chargeTicketsDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
    	//商品コード
    	chargeTicketsDto.setGoodsId(this.insGoodsId);
 	    chargeTicketsDto.setInsuranceFlag(page.insuranceFlag);
    	//利用可能日数
    	if (page.chargeLimitDaysFlg) {
    		chargeTicketsDto.setLimitDays(page.chargeLimitDays);
    	} else {
    		chargeTicketsDto.setLimitDays(0);
    	}
    	chargeTicketsDto.setInitialGoodsPrice(page.chargeInitialGoodsPrice);
    	chargeTicketsDto.setInitialAvailablePrice(page.chargeInitialAvailablePrice);
    	chargeTicketsDto.setRegUser(page.getHansokuUserDto().getHaUserId());
    	chargeTicketsDto.setRegDate(GrDate.getSysTimestamp());
    	chargeTicketsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
    	chargeTicketsDto.setTimestamp(GrDate.getSysTimestamp());

    	chargeTicketsDao.insert(chargeTicketsDto);

	}

	/**
	 * 特定機材利用商品登録
	 * @param  ページクラス
	 *
	 */
	public void insGoodsSpecificEquipment(Hmma02401Page page) {

		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(page.gdsTicketKbn)
				&& page.goodsEquipmentSettingFlgBackup != null
				&& !page.goodsEquipmentSettingFlgBackup.equals(page.goodsEquipmentSettingFlg)) {
			page.goodsSpecificEquipmentItems = new  ArrayList<GoodsSpecificEquipmentDto>();
		}
		if (HmConst.GDS_TICKET_KBN_MONTHLY_SUBSCRIPTION_TICKET.equals(page.gdsTicketKbn)
				&& page.mmgoodsEquipmentSettingFlgBackup != null
				&& !page.mmgoodsEquipmentSettingFlgBackup.equals(page.mmgoodsEquipmentSettingFlg)) {
			page.goodsSpecificEquipmentItems = new  ArrayList<GoodsSpecificEquipmentDto>();
		}

		if (page.goodsSpecificEquipmentItems == null) {
			return;
		}

		if (page.goodsSpecificEquipmentItems.size() == 0) {
			return;
		}

		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		String hansokuUser = page.getHansokuUserDto().getHaUserId();

        //選択された特定機材を機材連番でソート
        Collections.sort(page.goodsSpecificEquipmentItems, new GoodsSpecificEquipmentDtoComparatorByEquipmentId());

		List<GoodsSpecificEquipmentDto> goodsSpecificEquipmentDtoList = new ArrayList<GoodsSpecificEquipmentDto>();

		//通常技術の場合
		if (HmConst.GDS_TICKET_KBN_NOT_TICKET.equals(page.gdsTicketKbn) ) {

			//コースチケット施術回数が0のもののみ対象
			for (GoodsSpecificEquipmentDto goodsSpecificEquipmentDto : page.goodsSpecificEquipmentItems) {
    			if (goodsSpecificEquipmentDto.getRoundNo() == 0) {
    				goodsSpecificEquipmentDtoList.add(goodsSpecificEquipmentDto);
    			}
			}

			this.insertGoodsSpecificEquipmentDtoList(companyCd, hansokuUser, goodsSpecificEquipmentDtoList, null, null);

		} else if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(page.gdsTicketKbn) ) {

			//一括
			if (page.goodsEquipmentSettingFlg == 0) {
				//全ての施術に対して作成
				if (page.courseTicketsDetailsDtoItems != null) {

        			//コースチケット施術回数が0のもののみ対象
        			for (GoodsSpecificEquipmentDto goodsSpecificEquipmentDto : page.goodsSpecificEquipmentItems) {
            			if (goodsSpecificEquipmentDto.getRoundNo() == 0) {
            				goodsSpecificEquipmentDtoList.add(goodsSpecificEquipmentDto);
            			}
        			}

    				for (int i = 0; i < page.courseTicketsDetailsDtoItems.size(); i++) {

    					this.insertGoodsSpecificEquipmentDtoList(companyCd, hansokuUser, goodsSpecificEquipmentDtoList, i+1, null);
    				}
				}

			//施術ごと
			} else {

    			if (page.courseTicketsDetailsDtoItems != null) {

    				//コースチケット施術回数が0以外のもののみ対象
    				for (int i = 0; i < page.courseTicketsDetailsDtoItems.size(); i++) {

    					for (GoodsSpecificEquipmentDto goodsSpecificEquipmentDto : page.goodsSpecificEquipmentItems) {

        					if (i+1 == goodsSpecificEquipmentDto.getRoundNo()) {

                				goodsSpecificEquipmentDtoList.add(goodsSpecificEquipmentDto);
        					}
    					}
            			//施術回数単位で登録
            			this.insertGoodsSpecificEquipmentDtoList(companyCd, hansokuUser, goodsSpecificEquipmentDtoList, null, null);

        				goodsSpecificEquipmentDtoList = null;
        				goodsSpecificEquipmentDtoList = new ArrayList<GoodsSpecificEquipmentDto>();
    				}
    			}
			}
		} else if (HmConst.GDS_TICKET_KBN_MONTHLY_SUBSCRIPTION_TICKET.equals(page.gdsTicketKbn)) {

			// 一括
			if (page.mmgoodsEquipmentSettingFlg == 0) {
				// 全ての施術に対して作成
				if (page.monthlyMembershipFeeGoodsDetailsDtoItems != null) {

					// 月間チケット施術回数が0のもののみ対象 .
					for (GoodsSpecificEquipmentDto goodsSpecificEquipmentDto : page.goodsSpecificEquipmentItems) {
						if (goodsSpecificEquipmentDto.getMmfgdRoundNo() == 0) {
							goodsSpecificEquipmentDtoList.add(goodsSpecificEquipmentDto);
						}
					}

					for (int i = 0; i < page.monthlyMembershipFeeGoodsDetailsDtoItems.size(); i++) {

						this.insertGoodsSpecificEquipmentDtoList(companyCd, hansokuUser, goodsSpecificEquipmentDtoList,
								null, i + 1);
					}
				}

				// 施術ごと
			} else {

				if (page.monthlyMembershipFeeGoodsDetailsDtoItems != null) {

					// 月間チケット施術回数が0以外のもののみ対象.
					for (int i = 0; i < page.monthlyMembershipFeeGoodsDetailsDtoItems.size(); i++) {

						for (GoodsSpecificEquipmentDto goodsSpecificEquipmentDto : page.goodsSpecificEquipmentItems) {

							if (i + 1 == goodsSpecificEquipmentDto.getMmfgdRoundNo()) {

								goodsSpecificEquipmentDtoList.add(goodsSpecificEquipmentDto);
							}
						}
						// 施術回数単位で登録
						this.insertGoodsSpecificEquipmentDtoList(companyCd, hansokuUser, goodsSpecificEquipmentDtoList,
								null, null);

						goodsSpecificEquipmentDtoList = null;
						goodsSpecificEquipmentDtoList = new ArrayList<GoodsSpecificEquipmentDto>();
					}
				}
			}
		}
		goodsSpecificEquipmentDtoList = null;
	}

	/**
	 *
	 * @param companyCd
	 * @param hansokuUser
	 * @param goodsSpecificEquipmentDtoList
	 */
	private void insertGoodsSpecificEquipmentDtoList(Integer companyCd, String hansokuUser, List<GoodsSpecificEquipmentDto> goodsSpecificEquipmentDtoList, Integer roundNo, Integer mmfgdRoundNo) {

        if (goodsSpecificEquipmentDtoList == null) {
        	return;
        }

        Integer gseSerialNumber = 1;
        Integer preEquipmentId = null;

		for (GoodsSpecificEquipmentDto goodsSpecificEquipmentDto : goodsSpecificEquipmentDtoList) {

			if (goodsSpecificEquipmentDto.getEquipmentId().equals(preEquipmentId)) {
				gseSerialNumber++;
			} else {
				gseSerialNumber = 1;
			}

			//施術回数が指定されていれば使用
			if (roundNo != null) {
				goodsSpecificEquipmentDto.setRoundNo(roundNo);
			}

			//施術回数が指定されていれば使用
			if (mmfgdRoundNo != null) {
				goodsSpecificEquipmentDto.setMmfgdRoundNo(mmfgdRoundNo);
			}

        	//会社コード
        	goodsSpecificEquipmentDto.setCompanyCd(companyCd);
        	//商品ID
        	goodsSpecificEquipmentDto.setGdsGoodsId(this.insGoodsId);
        	//機材ID
        	goodsSpecificEquipmentDto.setGseSerialNumber(gseSerialNumber);
        	//登録ユーザ
        	goodsSpecificEquipmentDto.setRegUser(hansokuUser);
        	//登録日付
        	goodsSpecificEquipmentDto.setRegDate(GrDate.getSysTimestamp());
        	//更新ユーザ
        	goodsSpecificEquipmentDto.setUpdUser(hansokuUser);
        	//更新日付
        	goodsSpecificEquipmentDto.setTimestamp(GrDate.getSysTimestamp());

			this.goodsSpecificEquipmentDao.insert(goodsSpecificEquipmentDto);

			preEquipmentId = goodsSpecificEquipmentDto.getEquipmentId();
		}
	}

	public void insProcessDetails(Hmma02401Page page) {

		if(HmConst.REGISTER_ALL.equals(page.gdsGoodsPriceFlg)) {
			for (GoodsDetailsDto gdDto: page.goodsDetailsItems) {
				for (ProcessDetailsDto pdDto: page.processDetailsItems) {
					pdDto.setCompanyCd(gdDto.getCompanyCd());
					pdDto.setOfficeCd(gdDto.getOfficeCd());
					pdDto.setPrcGoodsId(gdDto.getGddGoodsId());
					pdDto.setProcessSetFlg(HmConst.REGISTER_ALL);
					ProcessDetailsDto selPdDto = this.processDetailsDao.selectById(
							pdDto.getCompanyCd(), pdDto.getOfficeCd(), pdDto.getPrcGoodsId(), pdDto.getProcessId());
					if (selPdDto == null) {
						pdDto.setRegUser(page.getHansokuUserDto().getHaUserId());
						pdDto.setRegDate(GrDate.getSysTimestamp());
						pdDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
						pdDto.setTimestamp(GrDate.getSysTimestamp());
						this.processDetailsDao.insert(pdDto);
					} else {
						pdDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
						pdDto.setTimestamp(selPdDto.getTimestamp());
						this.processDetailsDao.update(pdDto);
					}
				}
			}
		} else {
			for (GoodsDetailsDto gdDto: page.goodsDetailsItems) {
				if (gdDto.getProcessDetailsItems() == null) {
					continue;
				}
				for (ProcessDetailsDto pdDto: gdDto.getProcessDetailsItems()) {
					pdDto.setCompanyCd(gdDto.getCompanyCd());
					pdDto.setOfficeCd(gdDto.getOfficeCd());
					pdDto.setPrcGoodsId(gdDto.getGddGoodsId());
					pdDto.setProcessSetFlg(HmConst.REGISTER_UNIT);
					ProcessDetailsDto selPdDto = this.processDetailsDao.selectById(
							pdDto.getCompanyCd(), pdDto.getOfficeCd(), pdDto.getPrcGoodsId(), pdDto.getProcessId());
					if (selPdDto == null) {
						pdDto.setRegUser(page.getHansokuUserDto().getHaUserId());
						pdDto.setRegDate(GrDate.getSysTimestamp());
						pdDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
						pdDto.setTimestamp(GrDate.getSysTimestamp());
						this.processDetailsDao.insert(pdDto);
					} else {
						pdDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
						pdDto.setTimestamp(selPdDto.getTimestamp());
						this.processDetailsDao.update(pdDto);
					}
				}
			}
		}
	}

	/**
	 * オプション商品の登録・更新・削除
	 *
	 * @param hmma02403Page
	 */
	public void updGoodsOption(Hmma02401Page page) {

		for (GoodsOptionMappingDto gomDto: page.taiouGoodsItems) {
			gomDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			gomDto.setOptGoodsId(this.insGoodsId);
			gomDto.setRltGoodsId(gomDto.getRltGoodsId());
			GoodsOptionMappingDto selPdDto = this.goodsOptionMappingDao.selectById(
					gomDto.getCompanyCd(), gomDto.getOptGoodsId(), gomDto.getRltGoodsId());
			if (!gomDto.isTaiouGoodsDeleteFlg()) {
				// 削除フラグ=OFF
				if (selPdDto == null) {
					// 登録
					gomDto.setRegUser(page.getHansokuUserDto().getHaUserId());
					gomDto.setRegDate(GrDate.getSysTimestamp());
					gomDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
					gomDto.setUpdDate(GrDate.getSysTimestamp());
					this.goodsOptionMappingDao.insert(gomDto);
				} else {
					// 更新
					gomDto.setRegUser(selPdDto.getRegUser());
					gomDto.setRegDate(selPdDto.getRegDate());
					gomDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
					gomDto.setUpdDate(GrDate.getSysTimestamp());
					this.goodsOptionMappingDao.update(gomDto);
				}
			} else {
				if (selPdDto != null) {
					// 削除
					this.goodsOptionMappingDao.delete(gomDto);
				}
			}
		}
	}

	/**
	 * オプション商品の削除
	 *
	 * @param hmma02403Page
	 */
	public void delGoodsOption(Hmma02401Page page) {

		for (GoodsOptionMappingDto gomDto: page.taiouGoodsItems) {
			GoodsOptionMappingDto selPdDto = this.goodsOptionMappingDao.selectById(
					gomDto.getCompanyCd(), gomDto.getOptGoodsId(), gomDto.getRltGoodsId());
			if (selPdDto != null) {
				// 削除
				this.goodsOptionMappingDao.delete(gomDto);
			}
		}
	}

	/**
	 * 商品取得
	 * @param
	 * @return
	 */
	public GoodsDto selectGoods(final Integer companyCd, final String goodsId){

		return this.goodsDao.selectById2(companyCd, goodsId);
	}

	/**
	 * 商品一覧取得
	 * @param
	 * @return
	 */
	public List<GoodsDto> selectGoodsSellList(final Integer companyCd, final Integer tenpoGroup){
		return this.goodsDao.selectGoodsSellList(companyCd, HmConst.GOODS_SALES_KBN_SELL, tenpoGroup);
	}

	/**
	 * 商品一覧取得
	 * @param
	 * @return
	 */
	public List<GoodsWorkDto> selectGoodsWorkList(final Integer companyCd, final Integer tenpoGroup){
		return this.goodsWorkDao.selectGoodsWorkList(companyCd, HmConst.GOODS_SALES_KBN_WORK, tenpoGroup);
	}

	/**
	 * 取り扱い対象外の商品ID取得処理
	 * @param page ページクラス
	 * @return 商品ID（カンマ区切り）
	 *
 	 * @author k.watabe
	 */
	public String getExcludeGoodsId(Hmma02401Page page) throws Exception {
		String goodsId = "";
		ArrayList<Integer> tenpoGroupNoList = new ArrayList<Integer>();
		try {
			if (HmConst.TENPO_GROUP_NAME_ALL.equals(java.net.URLDecoder.decode(page.tenpoGroupNameHid,"UTF-8"))) {
				// 全店の場合
				if (page.selected024B1ExcludeShopDtoItems != null && page.selected024B1ExcludeShopDtoItems.size() > 0) {
					for (FormListDto tenpoGroupItem : page.tenpoGroupItems) {
						if (HmConst.TENPO_GROUP_NAME_ALL.equals(tenpoGroupItem.getLabel())) continue;
						String tenpoGroup = tenpoGroupItem.getValue();
						boolean excludeFlg = false;
						for (FormListDto exShopItem : page.selected024B1ExcludeShopDtoItems) {
							if (exShopItem.getValue().equals(tenpoGroup)) {
								excludeFlg = true;
								break;
							}
						}
						if (!excludeFlg) {
							tenpoGroupNoList.add(new Integer(tenpoGroup));
						}
					}
				}
			} else {
				// 店舗別の場合
				if (page.changeTenpoGroupNo != null) {
					tenpoGroupNoList.add(new Integer(page.changeTenpoGroupNo));
				}
			}
		} catch (NumberFormatException e) {
			throw new Exception(e);
		} catch (UnsupportedEncodingException e) {
			throw new Exception(e);
		}
		goodsId = goodsLogic.getGoodsExcludeShop(page.getHansokuUserDto().getCompanyCd(), tenpoGroupNoList);
		return goodsId;
	}

	/**
	 * 商品個別消費税（会社単位）リスト取得
	 */
	public List<FormListDto> getGoodsTaxItems(final Hmma02401Page page){

		// フォームリスト生成
		List <FormListDto> formListItems = new ArrayList<FormListDto>();

		// 商品個別消費税リスト生成
		List<GoodsTaxDto> goodsTaxItems = this.goodsTaxDao.selectListByCompanyCd(page.getHansokuUserDto()
				.getCompanyCd());

		// 先頭を空白に設定
		formListItems.add(new FormListDto("消費税", "0"));

		// 商品個別消費税リストをフォームリスト型に変換
		for( GoodsTaxDto dto : (List<GoodsTaxDto>) goodsTaxItems ){
			formListItems.add(new FormListDto(dto.getGoodsTaxName(), dto.getGoodsTaxCd().toString()));
		}

		// フォーム型商品個別消費税リストを返す
		return formListItems;
	}

	/**
	 * 業務商品紐付登録
	 * @param  ページクラス
	 *
	 */
	public void insGoodsWorkLink(Hmma02401Page page) {

		//一括で業務商品が無い場合は登録しない
		if (HmConst.REGISTER_ALL.equals(page.goodsWorkLinkFlg) && !(page.goodsWorkListItems != null && page.goodsWorkListItems.size() > 0)) {
			return;
		}

		//店舗ごとで業務商品が無い場合は登録しない
		if (HmConst.REGISTER_UNIT.equals(page.goodsWorkLinkFlg) && !(page.goodsWorkLinkItems != null && page.goodsWorkLinkItems.size() > 0)) {
			return;
		}

		//一括のときは所属店舗グループが変更されていることがあるので店舗リストを取り直す
		if (HmConst.REGISTER_ALL.equals(page.goodsWorkLinkFlg)) {
			page.goodsWorkLinkItems =
					goodsWorkLinkDao.selectWorkLinkByTenpoGroupNo(Integer.valueOf(page.tenpoGroup), null);
		}

		if (page.goodsWorkLinkItems != null) {

    		//業務商品紐付TBL登録
    		for (GoodsWorkLinkDto gwDto : page.goodsWorkLinkItems) {

    			//一括
    			if (HmConst.REGISTER_ALL.equals(page.goodsWorkLinkFlg)) {

        			for (GoodsWorkDto goodsWorkDto : page.goodsWorkListItems) {
            			this.goodsWorkLinkDao.insert(this.setGoodsWorkDto(page, gwDto, goodsWorkDto));
        			}

        		//店舗ごと
    			} else {

        			//業務商品が無い場合は登録しない
    				if (gwDto.getGoodsWorkDtoItems() == null || gwDto.getGoodsWorkDtoItems().size() == 0) {
        				continue;
        			}

    				for (GoodsWorkDto goodsWorkDto : gwDto.getGoodsWorkDtoItems()) {
            			this.goodsWorkLinkDao.insert(this.setGoodsWorkDto(page, gwDto, goodsWorkDto));
        			}
    			}
    		}

		}
	}

	/**
	 * 画面情報を業務商品紐付テーブルDTOに設定
	 * @param  ページクラス
	 * @return 業務商品紐付DTO
	 * @throws ParseException
	 */
	private GoodsWorkLinkDto setGoodsWorkDto(Hmma02401Page page, GoodsWorkLinkDto gwDto, GoodsWorkDto goodsWorkDto) {

		//会社コード
		gwDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		//商品ID（店舗コード+"-"+端末ID+"-"+シーケンス）
		gwDto.setGoodsId(this.insGoodsId);
		//店舗コード
		gwDto.setOfficeCd(gwDto.getOfficeCd());
		//業務商品ID
		gwDto.setGoodsWorkId(goodsWorkDto.getGwGoodsWorkId());
    	//登録ユーザ
		gwDto.setRegUser(page.getHansokuUserDto().getHaUserId());
    	//登録日付
		gwDto.setRegDate(GrDate.getSysTimestamp());
    	//更新ユーザ
		gwDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
    	//更新日付
		gwDto.setTimestamp(GrDate.getSysTimestamp());

		return gwDto;
	}

}
