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

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.StringUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ChargeTicketsDao;
import jp.co.groony.hm.dao.CourseTicketsDao;
import jp.co.groony.hm.dao.CourseTicketsDetailsDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.GoodsMaterialDao;
import jp.co.groony.hm.dao.GoodsOptionDao;
import jp.co.groony.hm.dao.GoodsOptionMappingDao;
import jp.co.groony.hm.dao.GoodsSpecificEquipmentDao;
import jp.co.groony.hm.dao.GoodsTaxDao;
import jp.co.groony.hm.dao.GoodsWorkDao;
import jp.co.groony.hm.dao.GoodsWorkDetailsDao;
import jp.co.groony.hm.dao.MarketingCouponDao;
import jp.co.groony.hm.dao.MonthlyMembershipFeeGoodsDao;
import jp.co.groony.hm.dao.MonthlyMembershipFeeGoodsDeatailsDao;
import jp.co.groony.hm.dao.ProcessDetailsDao;
import jp.co.groony.hm.dao.ProcessRoundDao;
import jp.co.groony.hm.dto.ApproachGoodsDto;
import jp.co.groony.hm.dto.ChargeTicketsDto;
import jp.co.groony.hm.dto.ChmMaterialGroupExpDto;
import jp.co.groony.hm.dto.CourseTicketsDetailsDto;
import jp.co.groony.hm.dto.CourseTicketsDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsMaterialDto;
import jp.co.groony.hm.dto.GoodsOptionDto;
import jp.co.groony.hm.dto.GoodsOptionMappingDto;
import jp.co.groony.hm.dto.GoodsSpecificEquipmentDto;
import jp.co.groony.hm.dto.GoodsTaxDto;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.dto.GoodsWorkLinkDto;
import jp.co.groony.hm.dto.KokyakuGroupGoodsAmountDto;
import jp.co.groony.hm.dto.MarketingCouponDto;
import jp.co.groony.hm.dto.MaterialExpDto;
import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDetailsDto;
import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDto;
import jp.co.groony.hm.dto.ProcessDetailsDto;
import jp.co.groony.hm.dto.ProcessRoundDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 商品編集　ロジック
 * @author T.Anzawa
 *
 */
public class Hmma02403Logic extends Hmma024Logic {

	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 商品明細TBL DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 商品TBL DAO
	 */
	public GoodsWorkDao goodsWorkDao;

	/**
	 * 商品オプション DAO
	 */
	public GoodsOptionDao goodsOptionDao;

	/**
	 * 業務商品明細TBL DAO
	 */
	public GoodsWorkDetailsDao goodsWorkDetailsDao;

	/**
	 * 原材料TBL DAO
	 */
	public GoodsMaterialDao goodsMaterialDao;

	/**
	 * クーポンマスタTBL DAO
	 * @author shimajiri;2010/10/26
	 */
	public MarketingCouponDao marketingCouponDao;

	/**
	 * コースチケットTBL DAO
	 */
	public CourseTicketsDao courseTicketsDao;

	/**
	 * コースチケット詳細TBL DAO
	 */
	public CourseTicketsDetailsDao courseTicketsDetailsDao;
    /**
     *月会費商品DAO
     */
    public MonthlyMembershipFeeGoodsDao monthlyMembershipFeeGoodsDao;
    /**
     * 月会費商品D詳細DAO
     */
    public MonthlyMembershipFeeGoodsDeatailsDao  monthlyMembershipFeeGoodsDeatailsDao;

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
	 * オプション商品DAO
	 */
	public GoodsOptionMappingDao goodsOptionMappingDao;

	/**
	 * 商品個別消費税DAO
	 */
	public GoodsTaxDao goodsTaxDao;

	/**
	 * 画面ロジック
	 */
	public transient Hmma02400Logic hmma02400Logic;

	/**
	 * 商品編集
	 * @param  ページクラス
	 */
	public int updGoods(final Hmma02403Page page)
	{
		int cnt = 0;
		//商品TBL更新
		final GoodsDto goodsDto4Upd = this.setGoodsDto(page);
		try{

    		//顧客グループごとの金額設定有り
    		if (page.kokyakuGroupGoodsAmountItems != null && page.kokyakuGroupGoodsAmountItems.size() > 0) {
    			goodsDto4Upd.setGdsKokyakuGrpAmountFlg(true);
    		} else {
    			goodsDto4Upd.setGdsKokyakuGrpAmountFlg(false);
    		}

			cnt = this.goodsDao.update(goodsDto4Upd);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		if(page.posRestrantFlg){
			//商品使用材料TBLの削除・登録
			this.goodsMaterialDao.deleteByGoodsId(goodsDto4Upd.getCompanyCd(), goodsDto4Upd.getGdsGoodsId());
	        for(ChmMaterialGroupExpDto cmgDto : (List<ChmMaterialGroupExpDto>) page.materialGroupItems){
	            for(MaterialExpDto matDto : (List<MaterialExpDto>) cmgDto.getMaterialItems()){
	            	if(matDto.isGoodsUseFlg()){
	            		GoodsMaterialDto gmDto = new GoodsMaterialDto();
	            		gmDto.setCompanyCd(matDto.getCompanyCd());
	            		gmDto.setGoodsId(goodsDto4Upd.getGdsGoodsId());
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
		this.saveReceiptGroupingGoods(goodsDto4Upd, page.getHansokuUserDto());

		return cnt;
	}

	/**
	 * 画面情報を商品テーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private GoodsDto setGoodsDto(final Hmma02403Page page){

		GoodsDto goodsDto = new GoodsDto();

		//会社コード
		goodsDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		//商品ID
		goodsDto.setGdsGoodsId(page.goodsDto4Upd.getGdsGoodsId());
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
		//公開商品コード
		goodsDto.setGdsPublicGoodsCd(page.gdsPublicGoodsCd);
		//メーカー品番
		goodsDto.setGdsManufacturerPartNumber(page.gdsManufacturerPartNumber);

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
		//ポイントが画面に表示されていない場合nullになりupdateの制約が発生する
		if (page.gdsPointFlg == null) {
			page.gdsPointFlg = HmConst.REGISTER_ALL;
		}
		goodsDto.setGdsPointFlg(page.gdsPointFlg);

		//売上区分
		goodsDto.setGdsSalesKbn(page.goodsSalesKbn);

		//レコメンド対応フラグ
		if(page.posBarberFlg){
			goodsDto.setGdsRecomendFlg(page.recomendFlg);
		}

		//ECサイト商品説明
		goodsDto.setGdsGoodsText(page.goodsText);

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
		if(page.gdsApproachFlg != null) {
			goodsDto.setGdsApproachFlg(page.gdsApproachFlg);
		} else {
    		//nullのときに0：一括を入れる。
			goodsDto.setGdsApproachFlg(HmConst.REGISTER_ALL);
		}

		// LiveMembersへの表示設定フラグ（0：一括、1：店舗ごと）
		goodsDto.setGdsServiceDispFlg(page.gdsServiceDispFlg);

		goodsDto.setSysInfo(
				page.goodsDto4Upd.getRegUser(), page.goodsDto4Upd.getRegDate(), page.getHansokuUserDto().getHaUserId(), page.goodsDto4Upd.getTimestamp());

		//商品フッタフリーペース
		goodsDto.setGdsFooterFreeSpace(page.gdsFooterFreeSpace);

		//商品個別消費税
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
     * 月会費削除
     * @param  ページクラス
     *
     */
    public void delMonthlySubscription(Hmma02403Page page) {

        MonthlyMembershipFeeGoodsDto monthlyMembershipFeeGoodsDto = monthlyMembershipFeeGoodsDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.goodsDto4Upd.getGdsGoodsId());
        if (monthlyMembershipFeeGoodsDto != null) {
            monthlyMembershipFeeGoodsDao.delete(monthlyMembershipFeeGoodsDto);
        }
    }

	/**
	 * 商品明細編集
	 * @param  ページクラス
	 * @return 更新件数
	 *
 	 * @author kakuta
	 */
	public int[] updGoodsDetails(Hmma02403Page page) {

		int cnt = 0;

		/**
		 * クーポンに設定ある時、変更不可
		 * @author shimajiri;2010/10/26
		 */
		List<MarketingCouponDto> list = new ArrayList<MarketingCouponDto>();
		list = this.marketingCouponDao.selectMkGoodsByCoCdAndGdId(page.getHansokuUserDto().getCompanyCd(),  page.goodsId);
		if(list != null && list.size() != 0){
			if(page.gdsGoodsPriceFlg.equals("0")){
				if(page.gddPriceInputFlg == true){
					throw new SRuntimeException("Wapp1249");
				}
			}else{
				for(GoodsDetailsDto detailsDto:page.goodsDetailsItems){
					if(detailsDto.isGddPriceInputFlg()){
						throw new SRuntimeException("Wapp1249");
					}
				}
			}
		}

		// 編集対象商品に同一商品が定義されている場合に対向商品の同一商品をクリアーする
		if ( null != page.sameGoodsWorkSelected && null != page.oldSameGoodsWorkId && false == page.sameGoodsWorkSelected.equals(page.oldSameGoodsWorkId) ) {
			// 同一商品が変更されている場合
			this.hmma02400Logic.clearSameGoodsSellInfo(page.getHansokuUserDto().getCompanyCd(), page.goodsId) ;
		}

		// 2010/10/14 hamada add
		// 対象店舗が減る場合もあるので先にdelete文を発行
		this.goodsDetailsDao.deleteBeforInsert(page.getHansokuUserDto().getCompanyCd()
											,page.goodsId);
		if (page.goodsDetailsItems == null) {
			setNewTenpoItems(page);
		}

		// 自商品の明細情報を登録する
		boolean unsetSameGoodsIdFlg = false ;
		for (GoodsDetailsDto gdDto : page.goodsDetailsItems) {
			// 2010/10/14 hamada add
//			//商品コードがnullの場合、新規とみなしてInsertする。
//			if (gdDto.getGddGoodsId() == null) {
//				gdDto.setGddGoodsId(page.goodsDto4Upd.getGdsGoodsId());
//				gdDto.setSysInfo(
//						page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(),
//						page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
//				cnt += this.goodsDetailsDao.insert(this.setGoodsDetailsDto(page, gdDto));
//			} else {
//				cnt += this.goodsDetailsDao.update(this.setGoodsDetailsDto(page, gdDto));
//			}

			gdDto.setGddGoodsId(page.goodsDto4Upd.getGdsGoodsId());
			gdDto.setSysInfo(
					page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(),
					page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
			GoodsDetailsDto goodsDetails = this.setGoodsDetailsDto(page, gdDto) ;
			cnt += this.goodsDetailsDao.insert(goodsDetails);

			if ( null != page.sameGoodsWorkSelected && false == page.sameGoodsWorkSelected.equals(page.oldSameGoodsWorkId) ) {
				if ( null != goodsDetails.getGddSameGoodsWorkId() ) {
					GoodsWorkDetailsDto goodsWorkDetails = this.goodsWorkDetailsDao.selectById(
							goodsDetails.getCompanyCd(), goodsDetails.getGddSameGoodsWorkId(), goodsDetails.getOfficeCd()) ;
					if ( null != goodsWorkDetails && null != goodsWorkDetails.getGwdSameGoodsSellId()
							&& !"0".equals(goodsWorkDetails.getGwdSameGoodsSellId())
							&& goodsDetails.getGddSameGoodsWorkId() != goodsWorkDetails.getGwdSameGoodsSellId()) {
						unsetSameGoodsIdFlg = true ;
					}
				}
			}
		}

		// 対向商品の同一商品情報を設定する
		if ( false == unsetSameGoodsIdFlg ) {
			for (GoodsDetailsDto gdDto : page.goodsDetailsItems) {
				GoodsDetailsDto goodsDetails = this.setGoodsDetailsDto(page, gdDto) ;
				if ( null != goodsDetails.getGddSameGoodsWorkId() ) {
					GoodsWorkDetailsDto goodsWorkDetails = this.goodsWorkDetailsDao.selectById(goodsDetails.getCompanyCd(), goodsDetails.getGddSameGoodsWorkId(), goodsDetails.getOfficeCd()) ;
					if ( null != goodsWorkDetails && (null == goodsWorkDetails.getGwdSameGoodsSellId() || true == goodsWorkDetails.getGwdSameGoodsSellId().equals("0")) ) {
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
	 */
	private GoodsDetailsDto setGoodsDetailsDto(Hmma02403Page page, GoodsDetailsDto gdDto) {

		if (HmConst.REGISTER_ALL.equals(page.gdsGoodsPriceFlg)) {
			//価格入力フラグ（ture：価格を入力する。false：価格固定）
			gdDto.setGddPriceInputFlg(page.gddPriceInputFlg);
			//商品金額(税込)
			if(!page.gddPriceInputFlg){
				gdDto.setGddGoodsPrice(page.gddGoodsPrice);
			}else{
				gdDto.setGddGoodsPrice(0);
			}
			//商品原価
			gdDto.setGddGoodsCost(page.gddGoodsCost);
		}
		if (HmConst.REGISTER_ALL.equals(page.gdsPointFlg)) {
			//ポイント区分（無、自動、手動）
			gdDto.setGddPointKbn(page.gddPointKbn);
		}
		//仕入先（売上区分が店販のときだけ設定する）
		if(HmConst.GOODS_SALES_KBN_SELL.equals(page.goodsSalesKbn)){
			if(HmConst.REGISTER_ALL.equals(page.gdsSupplierFlg)){
				gdDto.setGddSupplierCd(page.gddSupplierCd);
			}
		}else{
			gdDto.setGddSupplierCd(null);
		}
		//同一商品
		if("0" != page.sameGoodsWorkSelected){
			gdDto.setGddSameGoodsWorkId(page.sameGoodsWorkSelected);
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
			gdDto.setTotalTimeKbn(gdDto.isTotalTimeKbn());
		}

		gdDto.setUpdUser(page.getHansokuUserDto().getHaUserId());

		return gdDto;
	}

	/**
	 * アプローチ商品更新
	 * @param  ページクラス
	 *
	 */
	public void updApproachGoods(Hmma02403Page page) {


		// 対象店舗が減る場合もあるので先にdelete文を発行
		this.approachGoodsDao.deleteBySellGoodsId(page.getHansokuUserDto().getCompanyCd(), page.goodsDto4Upd.getGdsGoodsId());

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
	private ApproachGoodsDto setApproachGoodsDto(Hmma02403Page page, String approachGoodsId, ApproachGoodsDto approachGoodsDto) {

		//アプローチ商品ID
		approachGoodsDto.setApproachGoodsId(approachGoodsId);

		//販売商品ID
		approachGoodsDto.setSellGoodsId(page.goodsDto4Upd.getGdsGoodsId());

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
	 * 商品情報削除
	 * @param
	 * @return
	 */
	public int deleteGoods(Hmma02403Page page) throws IOException {

		GoodsDto goodsDto = new GoodsDto();
		//キー情報の設定
		goodsDto.setCompanyCd(page.goodsDto4Upd.getCompanyCd());
		goodsDto.setGdsGoodsId(page.goodsDto4Upd.getGdsGoodsId());
		goodsDto.setSysInfo(null, null, null, page.goodsDto4Upd.getTimestamp());	//排他情報の設定

		//削除
		int cnt = 0;
		try{
			//DB削除
			cnt = this.goodsDao.delete(goodsDto);
		}catch (NotSingleRowUpdatedRuntimeException e){
    		//排他警告
			throw new SRuntimeException("Wapp0001");
		}

		//商品画像フォルダの削除
		GrFile.del(
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				page.getHansokuUserDto().getCompanyCd() + File.separator +
				HmConst.GOODS_FOLDER_NAME + File.separator +
				page.goodsDto4Upd.getGdsGoodsId()
		);

		//画像テンポラリフォルダの削除
		this.deleteImageTempDir(page);

		return cnt;
	}

	/**
	 * 店舗変更時にItemsを再セットする
	 * @param page
	 */
	public void setNewTenpoItems(Hmma02403Page page) {
		page.goodsDetailsItems =
			goodsDetailsDao.selectByTenpoGroupNo(Integer.valueOf(page.tenpoGroup));
	}

	/**
	 * 顧客グループごと商品金額
	 * @param  companyCd
	 * @param  goodsId
	 * @param  顧客グループごと商品金額
	 */
	public void updKokyakuGroupGoodsAmount(Integer companyCd, String goodsId, List<KokyakuGroupGoodsAmountDto> kokyakuGroupGoodsAmountItems) {

		kokyakuGroupGoodsAmountDao.deleteByKgaGoodsId(companyCd, goodsId);
		for (KokyakuGroupGoodsAmountDto kokyakuGroupGoodsAmountDto : kokyakuGroupGoodsAmountItems) {
			kokyakuGroupGoodsAmountDto.setKgaGoodsId(goodsId);
			kokyakuGroupGoodsAmountDao.insert(kokyakuGroupGoodsAmountDto);
		}
	}

	/**
	 * 顧客グループごと商品金額削除
	 * @param  companyCd
	 * @param  goodsId
	 * @param  顧客グループごと商品金額
	 */
	public void delKokyakuGroupGoodsAmount(Integer companyCd, String goodsId) {

		kokyakuGroupGoodsAmountDao.deleteByKgaGoodsId(companyCd, goodsId);
	}

	/**
	 * 画像ファイルをテンポラリにコピー
	 * @return 詳細画像のリスト
	 *
	 */
	public List<String> copyImageTotemp(Hmma02403Page page) throws IOException {

		List<String> imageFileList = new ArrayList<String>();

		String realDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
		String rootUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		String destPath =
			realDir + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			page.getHansokuUserDto().getCompanyCd() + File.separator +
			HmConst.GOODS_FOLDER_NAME + File.separator +
			"temp" + File.separator + page.tempFolder;

		//テンポラリフォルダの削除
		GrFile.del(destPath);

		String wFilePath =
				realDir + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				page.getHansokuUserDto().getCompanyCd() + File.separator +
				HmConst.GOODS_FOLDER_NAME + File.separator +
				page.goodsDto4Upd.getGdsGoodsId() + File.separator +
				HmConst.GOODS_IMG_FOLDER_NAME;

		//サムネイル画像
		if (!GrStr.isBlank(page.goodsDto4Upd.getGdsGoodsImage())) {
    		GrFile.copyFile(
    				wFilePath + File.separator + page.goodsDto4Upd.getGdsGoodsImage(),
    				destPath + File.separator +  HmConst.GOODS_THUMBNAIL_FOLDER_NAME + File.separator + page.goodsDto4Upd.getGdsGoodsImage()
    				);
		}


		String imageFileUrl = destPath.replace(realDir + File.separator, rootUrl);
		imageFileUrl = imageFileUrl.replace(File.separator, "/");
		//商品詳細画像
		List<File> flist = GrFile.getFileListSortByName(wFilePath + File.separator + HmConst.GOODS_DETAIL_FOLDER_NAME);
		for (File file : flist) {
			//ローカル環境でThumbs.dbが勝手にできる
			if (!"Thumbs.db".equals(file.getName())) {
				//ファイル名についてる番号を取る
				String fname = file.getName();
				fname = fname.substring(4, fname.length());
				GrFile.copyFile(wFilePath + File.separator + HmConst.GOODS_DETAIL_FOLDER_NAME + File.separator + file.getName(),
						destPath + File.separator + HmConst.GOODS_IMG_FOLDER_NAME + File.separator + fname);

				//画像URLをリストに詰める
				imageFileList.add(imageFileUrl + "/" + HmConst.GOODS_IMG_FOLDER_NAME + "/" + fname);
			}
		}

		return imageFileList;
	}

	/**
	 * 画像の更新
	 *
	 * @param page
	 * @param insGoodsId
	 * @throws IOException
	 */
	public void updImageFile(final Hmma02403Page page) throws IOException {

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
				page.goodsDto4Upd.getGdsGoodsId() + File.separator +
				HmConst.GOODS_IMG_FOLDER_NAME;

		//サムネイル画像削除
		List<File> imageDir = GrFile.getFileListInDir(wFilePath);
		if (imageDir != null) {
    		for (File file : imageDir) {
    			if (file.getName().indexOf("thumbnail") == 0) {
    				file.delete();
    			}
    		}
		}
		//サムネイル画像
		if (!GrStr.isBlank(page.thumbnailImageUrl)) {
    		GrFile.copyFile(
    				srcPath + File.separator +  HmConst.GOODS_THUMBNAIL_FOLDER_NAME + File.separator + GrFile.getFnameFromUrl(page.thumbnailImageUrl),
    				wFilePath + File.separator + "thumbnail." + GrFile.getExtention(GrFile.getFnameFromUrl(page.thumbnailImageUrl)));
		}

		//詳細画像フォルダ削除
		GrFile.del(wFilePath + File.separator + HmConst.GOODS_DETAIL_FOLDER_NAME);
   		GrFile.makeDirectory(wFilePath + File.separator + HmConst.GOODS_DETAIL_FOLDER_NAME);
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

		//部位アイコンファイルが存在しているか
		boolean isBannerFileExist = false;
		if(page.isCustomizeRinx()){
			for (CourseTicketsDetailsDto courseTicketsDetailsDto : page.courseTicketsDetailsDtoItems){
				if(!GrStr.isBlank(courseTicketsDetailsDto.getThumbnailImageUrl())){
					isBannerFileExist = true;
				}
			}
		}

		//画像が無ければ商品フォルダを削除
		if (GrStr.isBlank(page.thumbnailImageUrl) && !isBannerFileExist && (page.goodsImageItems == null || page.goodsImageItems.size() == 0)) {
			GrFile.del(
    			realDir + File.separator +
    				HmConst.COMPANY_FOLDER_NAME + File.separator +
    				page.getHansokuUserDto().getCompanyCd() + File.separator +
    				HmConst.GOODS_FOLDER_NAME + File.separator +
    				page.goodsDto4Upd.getGdsGoodsId()
			);
		}

	}

	/**
	 * 画像テンポラリフォルダの削除
	 * @param page
	 */
	public void deleteImageTempDir(final Hmma02403Page page) throws IOException {

		//テンポラリフォルダの削除
		if (GrStr.isBlank(page.tempFolder)) {
    		GrFile.del(
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			page.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.GOODS_FOLDER_NAME + File.separator +
    			"temp" + File.separator + page.tempFolder
			);
		}
	}

	/**
	 * セール設定有りのレコード数取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public int getSaleActiveCnt(Integer companyCd, String goodsId) {
		return goodsDetailsDao.selectSaleActiveCnt(companyCd, goodsId);
	}

	/**
	 * タイムセール設定有りのレコード数取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public int getTimesaleActiveCnt(Integer companyCd, String goodsId) {
		return goodsDetailsDao.selectTimesaleActiveCnt(companyCd, goodsId);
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
	 * 工程回目取得
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param roundNo
	 * @return 商品明細リスト
	 */
	public List<ProcessRoundDto> getProcessRoundList(Integer companyCd, Integer officeCd, String goodsId,
			Integer roundNo) {
		List<ProcessRoundDto> prList = processRoundDao.getProcessListByGoodsIdAndOfficeCd(companyCd, officeCd, goodsId,
				roundNo);

		return prList;
	}

	/**
	 * 月会費更新
	 *
	 * @param  ページクラス
	 * @throws IOException
	 *
	 */
	public void updateMonthlySubscription(Hmma02403Page page) throws IOException {
		MonthlyMembershipFeeGoodsDto monthlyMembershipFeeGoodsDto = monthlyMembershipFeeGoodsDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.goodsDto4Upd.getGdsGoodsId());
		boolean ticketsInsFlg = false;

		if (monthlyMembershipFeeGoodsDto == null) {
			monthlyMembershipFeeGoodsDto = new MonthlyMembershipFeeGoodsDto();
			//新規登録
			ticketsInsFlg = true;
		} else {
			//更新
			ticketsInsFlg = false;
		}
		//利用回数/月間
		if (page.subscriptionUsageCountFlag) {
			monthlyMembershipFeeGoodsDto.setUsageFrequency(page.usageFrequency);
		} else {
			monthlyMembershipFeeGoodsDto.setUsageFrequency(0);
		}
		//更新ユーザ
		monthlyMembershipFeeGoodsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		//特定機材設定範囲
		monthlyMembershipFeeGoodsDto.setGoodsEquipmentSettingFlg(page.mmgoodsEquipmentSettingFlg);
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
		if (ticketsInsFlg) {
			//会社コード
			monthlyMembershipFeeGoodsDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			//商品ID
			monthlyMembershipFeeGoodsDto.setGoodsId(page.goodsDto4Upd.getGdsGoodsId());
			//登録ユーザ
			monthlyMembershipFeeGoodsDto.setRegUser(page.getHansokuUserDto().getRegUser());
			//登録日付
			monthlyMembershipFeeGoodsDto.setRegDate(GrDate.getSysTimestamp());
			//更新日付
			monthlyMembershipFeeGoodsDto.setTimestamp(GrDate.getSysTimestamp());
			monthlyMembershipFeeGoodsDao.insert(monthlyMembershipFeeGoodsDto);
		} else {
			try {
				monthlyMembershipFeeGoodsDao.update(monthlyMembershipFeeGoodsDto);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}

		int roundNo = 1;
		//月会費更新詳細
		for(MonthlyMembershipFeeGoodsDetailsDto monthlyMembershipFeeGoodsDetailsDto : page.monthlyMembershipFeeGoodsDetailsDtoItems) {
			MonthlyMembershipFeeGoodsDetailsDto dto = monthlyMembershipFeeGoodsDeatailsDao.selectById(
					page.getHansokuUserDto().getCompanyCd(), page.goodsDto4Upd.getGdsGoodsId(), roundNo);
			if (dto != null) {
				 //施術名称
				dto.setSmmfgName(monthlyMembershipFeeGoodsDetailsDto.getSmmfgName());
		        //施術工程略称
				dto.setAbbreviateSmmfgName(monthlyMembershipFeeGoodsDetailsDto.getAbbreviateSmmfgName());
		        //施術時間
				dto.setWorkingMins(monthlyMembershipFeeGoodsDetailsDto.getWorkingMins());
		        //利用金額
				dto.setAvalablePrice(monthlyMembershipFeeGoodsDetailsDto.getAvalablePrice());
				// 最低施術間隔（日数）
				dto.setMedicalIntervalDays(monthlyMembershipFeeGoodsDetailsDto.getMedicalIntervalDays());
		        //更新ユーザ
				dto.setUpdUser(page.getHansokuUserDto().getHaUserId());
				try {
					monthlyMembershipFeeGoodsDeatailsDao.update(dto);
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			} else {
				//会社コード
				monthlyMembershipFeeGoodsDetailsDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
				//商品ID
				monthlyMembershipFeeGoodsDetailsDto.setGoodsId(page.goodsDto4Upd.getGdsGoodsId());
				//回目
				monthlyMembershipFeeGoodsDetailsDto.setRoundNo(roundNo);
				//登録ユーザ
				monthlyMembershipFeeGoodsDetailsDto.setRegUser(page.getHansokuUserDto().getHaUserId());
				//登録日付
				monthlyMembershipFeeGoodsDetailsDto.setRegDate(GrDate.getSysTimestamp());
				//更新ユーザ
				monthlyMembershipFeeGoodsDetailsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
				//更新日付
				monthlyMembershipFeeGoodsDetailsDto.setTimestamp(GrDate.getSysTimestamp());
				monthlyMembershipFeeGoodsDeatailsDao.insert(monthlyMembershipFeeGoodsDetailsDto);
			}
			roundNo++;
		}

		//不要なレコードを削除
		monthlyMembershipFeeGoodsDeatailsDao.deleteByAfterRoundNo(page.getHansokuUserDto().getCompanyCd(), page.goodsDto4Upd.getGdsGoodsId(), roundNo);
	}
	/**
	 * コースチケット削除
	 * @param  ページクラス
	 *
	 */
	public void delCourseTickets(Hmma02403Page page) {

		CourseTicketsDto courseTicketsDto = courseTicketsDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.goodsDto4Upd.getGdsGoodsId());

		if (courseTicketsDto != null) {
			courseTicketsDao.delete(courseTicketsDto);
		}
	}

	/**
	 * コースチケット更新
	 * @param  ページクラス
	 * @throws IOException
	 *
	 */
	public void updCourseTickets(Hmma02403Page page) throws IOException {

		CourseTicketsDto courseTicketsDto = courseTicketsDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.goodsDto4Upd.getGdsGoodsId());
		boolean ticketsInsFlg = false;

		if (courseTicketsDto == null) {
			courseTicketsDto = new CourseTicketsDto();
			//新規登録
        	ticketsInsFlg = true;
		} else {
			//更新
        	ticketsInsFlg = false;
		}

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
    	courseTicketsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());

    	//特定機材設定範囲
    	courseTicketsDto.setGoodsEquipmentSettingFlg(page.goodsEquipmentSettingFlg);

    	if (ticketsInsFlg) {
        	//会社コード
        	courseTicketsDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
        	//商品コード
        	courseTicketsDto.setGoodsId(page.goodsDto4Upd.getGdsGoodsId());

        	courseTicketsDto.setRegUser(page.getHansokuUserDto().getHaUserId());
        	courseTicketsDto.setRegDate(GrDate.getSysTimestamp());
        	courseTicketsDto.setTimestamp(GrDate.getSysTimestamp());

        	courseTicketsDao.insert(courseTicketsDto);
    	} else {

    		try {
    			courseTicketsDao.update(courseTicketsDto);
    		}catch (NotSingleRowUpdatedRuntimeException e){
    			//排他エラー
    			throw new SRuntimeException("Wapp0001");
    		}
    	}

    	//コースチケット詳細
    	if(page.isCustomizeRinx()){
			//アップロードフォルダ削除
        	String realDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
        	String wFilePath =
    				realDir + File.separator +
    				HmConst.COMPANY_FOLDER_NAME + File.separator +
    				page.getHansokuUserDto().getCompanyCd() + File.separator +
    				HmConst.GOODS_FOLDER_NAME + File.separator +
    				page.goodsDto4Upd.getGdsGoodsId()  + File.separator +  COURCE_TIKET_FOLDER ;
        	GrFile.del(wFilePath);
		}
    	int roundNo = 1;
    	for (CourseTicketsDetailsDto courseTicketsDetailsDto : page.courseTicketsDetailsDtoItems) {
    		CourseTicketsDetailsDto dto =
    			courseTicketsDetailsDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.goodsDto4Upd.getGdsGoodsId(), roundNo);
    		if (dto != null) {
    			//施術名称
            	dto.setCtdName(courseTicketsDetailsDto.getCtdName());
            	//施術時間（分）
            	dto.setWorkingMins(GrDate.minuteToTimestamp(courseTicketsDetailsDto.getInputWorkingMins()));
            	//利用金額
            	dto.setAvailablePrice(courseTicketsDetailsDto.getAvailablePrice());
            	dto.setUpdUser(page.getHansokuUserDto().getHaUserId());
            	//施術略称
            	dto.setAbbreviateCtdName(courseTicketsDetailsDto.getAbbreviateCtdName());
            	// 最低施術間隔（日数）
            	dto.setMedicalIntervalDays(courseTicketsDetailsDto.getMedicalIntervalDays());
            	if (page.isCustomizeRinx() && !GrStr.isBlank(courseTicketsDetailsDto.getThumbnailImageUrl())) {
            		//部位アイコン
                	dto.setRoundBanner(GrFile.getFnameFromUrl(courseTicketsDetailsDto.getThumbnailImageUrl()));
                	//部位アイコンアップロード
                	insImageFileCourseTickets(page, courseTicketsDetailsDto.getGoodsId(), roundNo, dto.getRoundBanner());
            	}

            	try {
            		courseTicketsDetailsDao.update(dto);
        		}catch (NotSingleRowUpdatedRuntimeException e){
        			//排他エラー
        			throw new SRuntimeException("Wapp0001");
        		}
    		} else {

                //会社コード
            	courseTicketsDetailsDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
            	//商品コード
            	courseTicketsDetailsDto.setGoodsId(page.goodsDto4Upd.getGdsGoodsId());
            	//回数
            	courseTicketsDetailsDto.setRoundNo(roundNo);
            	//施術時間（分）
            	courseTicketsDetailsDto.setWorkingMins(GrDate.minuteToTimestamp(courseTicketsDetailsDto.getInputWorkingMins()));
            	courseTicketsDetailsDto.setRegUser(page.getHansokuUserDto().getHaUserId());
            	courseTicketsDetailsDto.setRegDate(GrDate.getSysTimestamp());
            	courseTicketsDetailsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
            	courseTicketsDetailsDto.setTimestamp(GrDate.getSysTimestamp());
            	if (page.isCustomizeRinx() && !GrStr.isBlank(courseTicketsDetailsDto.getThumbnailImageUrl())) {
            		//施術バナー
                	courseTicketsDetailsDto.setRoundBanner(GrFile.getFnameFromUrl(courseTicketsDetailsDto.getThumbnailImageUrl()));
                	//画像保存
                	insImageFileCourseTickets(page,page.goodsDto4Upd.getGdsGoodsId(),roundNo,courseTicketsDetailsDto.getRoundBanner());
            	}
            	courseTicketsDetailsDao.insert(courseTicketsDetailsDto);
    		}
        	roundNo++;
    	}

    	// Process Round Update
		if (HmConst.REGISTER_ALL.equals(page.gdsCourseTicketPriceFlg)) {
			this.processRoundDao.updateDeleteFlgAll(page.goodsDto4Upd.getCompanyCd(), page.goodsDto4Upd.getGdsGoodsId(),
					page.getHansokuUserDto().getHaUserId());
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
					this.processRoundDao.updateDeleteFlgUnit(ctdDto.getCompanyCd(), gdDto.getOfficeCd(), ctdDto.getGoodsId(),
							ctdDto.getRoundNo(), page.getHansokuUserDto().getHaUserId());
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
    	//不要なレコードを削除
    	courseTicketsDetailsDao.deleteByAfterRoundNo(page.getHansokuUserDto().getCompanyCd(), page.goodsDto4Upd.getGdsGoodsId(), roundNo);
    	processRoundDao.deleteByAfterRoundNo(page.getHansokuUserDto().getCompanyCd(), page.goodsDto4Upd.getGdsGoodsId(), roundNo);
	}

	/**
	 * コースチケット詳細の工程
	 * 
	 * @param ページクラス
	 * @throws IOException
	 *
	 */
	public void upsertCourseTicketsDetailProcess(Hmma02403Page page) throws IOException {

		// コースチケット詳細
		int roundNo = 0;
		// 会計時指定 - コースチケット詳細の工程
		if (page.ticketAccountInputFlg) {
			if (null != page.courseTicketsDetailsDto && null != page.courseTicketsDetailsDto.getProcessRoundItems()) {
				for (GoodsDetailsDto gdDto : page.goodsDetailsItems) {
					for (ProcessRoundDto prDto : page.courseTicketsDetailsDto.getProcessRoundItems()) {
						prDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
						prDto.setOfficeCd(gdDto.getOfficeCd());
						prDto.setPrcGoodsId(page.goodsDto4Upd.getGdsGoodsId());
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
	 * チャージチケット削除
	 * @param  ページクラス
	 *
	 */
	public void delChargeTickets(Hmma02403Page page) {

		ChargeTicketsDto chargeTicketsDto = chargeTicketsDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.goodsDto4Upd.getGdsGoodsId());

		if (chargeTicketsDto != null) {
			chargeTicketsDao.delete(chargeTicketsDto);
		}
	}

	/**
	 * チャージチケット更新
	 * @param  ページクラス
	 *
	 */
	public void updChargeTickets(Hmma02403Page page) {

		ChargeTicketsDto chargeTicketsDto = chargeTicketsDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.goodsDto4Upd.getGdsGoodsId());
		boolean ticketsInsFlg = false;

		if (chargeTicketsDto == null) {
			chargeTicketsDto = new ChargeTicketsDto();
			//新規登録
        	ticketsInsFlg = true;
		} else {
			//更新
        	ticketsInsFlg = false;
		}

    	//利用可能日数
    	if (page.chargeLimitDaysFlg) {
    		chargeTicketsDto.setLimitDays(page.chargeLimitDays);
    	} else {
    		chargeTicketsDto.setLimitDays(0);
    	}
    	chargeTicketsDto.setInitialGoodsPrice(page.chargeInitialGoodsPrice);
    	chargeTicketsDto.setInitialAvailablePrice(page.chargeInitialAvailablePrice);
    	chargeTicketsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
    	chargeTicketsDto.setInsuranceFlag(page.insuranceFlag);

    	if (ticketsInsFlg) {
        	//会社コード
        	chargeTicketsDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
        	//商品コード
        	chargeTicketsDto.setGoodsId(page.goodsDto4Upd.getGdsGoodsId());

        	chargeTicketsDto.setRegUser(page.getHansokuUserDto().getHaUserId());
        	chargeTicketsDto.setRegDate(GrDate.getSysTimestamp());
        	chargeTicketsDto.setTimestamp(GrDate.getSysTimestamp());

        	chargeTicketsDao.insert(chargeTicketsDto);
    	} else {

    		try {
    			chargeTicketsDao.update(chargeTicketsDto);
    		}catch (NotSingleRowUpdatedRuntimeException e){
    			//排他エラー
    			throw new SRuntimeException("Wapp0001");
    		}
    	}
	}

	/**
	 * 特定機材利用商品更新
	 * @param  ページクラス
	 *
	 */
	public void updGoodsSpecificEquipment(Hmma02403Page page) {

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

		//対象商品に紐付く特定機材を削除
		this.delGoodsSpecificEquipment(page);

		if (page.goodsSpecificEquipmentItems.size() == 0) {
			return;
		}

		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		String hansokuUser = page.getHansokuUserDto().getHaUserId();
		String goodsId = page.goodsDto4Upd.getGdsGoodsId();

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

			this.insertGoodsSpecificEquipmentDtoList(companyCd, hansokuUser, goodsSpecificEquipmentDtoList, goodsId, null, null);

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

    					this.insertGoodsSpecificEquipmentDtoList(companyCd, hansokuUser, goodsSpecificEquipmentDtoList, goodsId, i+1, null);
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
            			this.insertGoodsSpecificEquipmentDtoList(companyCd, hansokuUser, goodsSpecificEquipmentDtoList, goodsId, null, null);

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
								goodsId, null, i + 1);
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
								goodsId, null, null);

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
	private void insertGoodsSpecificEquipmentDtoList(Integer companyCd, String hansokuUser, List<GoodsSpecificEquipmentDto> goodsSpecificEquipmentDtoList, String goodsId, Integer roundNo, Integer mmfgdRoundNo) {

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
        	goodsSpecificEquipmentDto.setGdsGoodsId(goodsId);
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

	/**
	 * 紐付け業務商品更新
	 * @param  ページクラス
	 *
	 */
	public void updGoodsWorkLink(Hmma02403Page page) {


		// 対象店舗が減る場合もあるので先にdelete文を発行
		this.goodsWorkLinkDao.deleteByGoodsWorkId(page.getHansokuUserDto().getCompanyCd(), page.goodsId);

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
	private GoodsWorkLinkDto setGoodsWorkDto(Hmma02403Page page, GoodsWorkLinkDto gwDto, GoodsWorkDto goodsWorkDto) {

		//会社コード
		gwDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		//商品ID（店舗コード+"-"+端末ID+"-"+シーケンス）
		gwDto.setGoodsId(page.goodsDto4Upd.getGdsGoodsId());
		//店舗コード
		gwDto.setOfficeCd(gwDto.getOfficeCd());
		//業務商品ID
		if(goodsWorkDto.getGoodsWorkId() != null){
			gwDto.setGoodsWorkId(goodsWorkDto.getGoodsWorkId());
		} else {
			gwDto.setGoodsWorkId(goodsWorkDto.getGwGoodsWorkId());
		}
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

	/**
	 * 特定機材利用商品の削除
	 * @param  ページクラス
	 *
	 */
	public void delGoodsSpecificEquipment(Hmma02403Page page) {

		this.goodsSpecificEquipmentDao.deleteByGoodsId(page.getHansokuUserDto().getCompanyCd(), page.goodsDto4Upd.getGdsGoodsId());

	}

	/**
	 * 工程詳細の登録・更新・削除
	 * @author kakuta
	 *
	 * @param hmma02403Page
	 */
	public void updProcessDetails(Hmma02403Page page) {

		if(HmConst.REGISTER_ALL.equals(page.gdsGoodsPriceFlg)) {
			this.processDetailsDao.updateDeleteFlgAll(page.goodsDto4Upd.getCompanyCd(), page.goodsDto4Upd.getGdsGoodsId(), page.getHansokuUserDto().getHaUserId());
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
				this.processDetailsDao.updateDeleteFlgUnit(gdDto.getCompanyCd(), gdDto.getOfficeCd(), gdDto.getGddGoodsId(), page.getHansokuUserDto().getHaUserId());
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
	 * 工程詳細の削除
	 *
	 * @param hmma02403Page
	 */
	public void delProcessDetails(Hmma02403Page page) {

		for (GoodsDetailsDto gdDto: page.goodsDetailsItems) {
			this.processDetailsDao.deleteByGoodsId(gdDto.getCompanyCd(), gdDto.getGddGoodsId());
		}
	}

	/**
	 * 工程詳細の削除
	 *
	 * @param hmma02403Page
	 */
	public void delProcessRound(Hmma02403Page page, Integer roundNo) {

		this.processRoundDao.deleteByGoodsIdRoundNo(page.getHansokuUserDto().getCompanyCd(),
				page.goodsDto4Upd.getGdsGoodsId(), roundNo);
	}

	/**
	 * 工程詳細の削除
	 *
	 * @param hmma02403Page
	 */
	public void delProcessRoundAfterRoundNo(Hmma02403Page page, Integer roundNo) {

		processRoundDao.deleteByAfterRoundNo(page.getHansokuUserDto().getCompanyCd(), page.goodsDto4Upd.getGdsGoodsId(),
				roundNo);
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
	 * 月会費商品取得
	 *
	 * @param
	 * @return
	 */
	public MonthlyMembershipFeeGoodsDto selectMMFGoods(final Integer companyCd, final String goodsId) {

		return this.monthlyMembershipFeeGoodsDao.selectById(companyCd, goodsId);
	}

	/**
	 * 月会費商品チケット詳細
	 *
	 * @param
	 * @return
	 */
	public List<MonthlyMembershipFeeGoodsDetailsDto> selectMMFGoodsDetails(final Integer companyCd,
			final String goodsId) {

		return this.monthlyMembershipFeeGoodsDeatailsDao.selectByGoodsId(companyCd, goodsId);
	}

	/**
	 * オプション商品の登録・更新・削除
	 *
	 * @param hmma02403Page
	 */
	public void updGoodsOption(Hmma02403Page page) {

		for (GoodsOptionMappingDto gomDto: page.taiouGoodsItems) {
			gomDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			gomDto.setOptGoodsId(page.goodsId);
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
	public void delGoodsOption(Hmma02403Page page) {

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
	 * 商品一覧取得
	 * @param
	 * @return
	 */
	public List<GoodsWorkDto> selectGoodsWorkList(final Integer companyCd, final Integer tenpoGroup){
		return this.goodsWorkDao.selectGoodsWorkList(companyCd, HmConst.GOODS_SALES_KBN_WORK, tenpoGroup);
	}

	/**
	 * 商品オプション一覧取得
	 * @param companyCd
	 * @param gdsoptGoodsId
	 * @return
	 */
	public List<GoodsOptionDto> selectGoodsOption(final Integer companyCd, final String gdsoptGoodsId) {
		return goodsOptionDao.selectItemById(companyCd, gdsoptGoodsId);
	}
	/**
	 * 商品オプション削除
	 * @param companyCd
	 * @param gdsoptGoodsId
	 * @return
	 */
	public int deleteGoodsOption(Integer companyCd, String gdsoptGoodsId) {
		return goodsOptionDao.delete(companyCd, gdsoptGoodsId);
	}
	/**
	 * 商品オプション追加
	 * @param companyCd
	 * @param gdsoptGoodsId
	 * @return
	 */
	public int insertGoodsOption(GoodsOptionDto goodsOptionDto) {
		return goodsOptionDao.insert(goodsOptionDto);
	}

	/**
	 * 取り扱い対象外の商品ID取得処理
	 * @param page ページクラス
	 * @return 商品ID（カンマ区切り）
	 *
 	 * @author k.watabe
	 */
	public String getExcludeGoodsId(Hmma02403Page page) throws Exception {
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
				} else if (page.tenpoGroup != null) {
					tenpoGroupNoList.add(new Integer(page.tenpoGroup));
				}
			}
		} catch (NumberFormatException e) {
			throw new Exception(e);
		} catch (UnsupportedEncodingException e) {
			throw new Exception(e);
		}
		if (tenpoGroupNoList.size() > 0) {
			List<GoodsDetailsDto> gdList = goodsDetailsDao.selectForGoodsExcludeShop(page.getHansokuUserDto().getCompanyCd(), tenpoGroupNoList);
			for (GoodsDetailsDto gd : gdList) {
				if (StringUtil.isNotEmpty(gd.getGddGoodsId())) {
					if (goodsId.length() > 0) {
						goodsId += ",";
					}
					goodsId += gd.getGddGoodsId();
				}
			}
		}
		return goodsId;
	}

	/**
	 * 商品個別消費税（会社単位）リスト取得
	 */
	public List<FormListDto> getGoodsTaxItems(final Hmma02403Page page){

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
	 * コースチケットの有無
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public boolean isExistsCourseTicket(Integer companyCd, String goodsId) {

		if (courseTicketsDao.selectById(companyCd, goodsId) != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 保険商品支払の有無
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public String getChargeTicketInsFlag(Integer companyCd, String goodsId) {

		ChargeTicketsDto chargeTicketsDto = chargeTicketsDao.selectById(companyCd, goodsId);

		if (null != chargeTicketsDto) {
			return chargeTicketsDto.getInsuranceFlag();
		}

		return null;
	}

	/**
	 * 商品情報の取得
	 * @throws IOException
	 */
	public GoodsDto selGoodsById(final Integer companyCd, final String goodsId) throws IOException{

		if(null == goodsId) return null;

		return this.goodsDao.selectGoodsForUpdate(companyCd, goodsId);
	}

	/**
	 * 画像の登録(コースチケット部位アイコン)
	 *
	 * @param page
	 * @param insGoodsId
	 * @throws IOException
	 */
	public void insImageFileCourseTickets(final Hmma02403Page page, String insGoodsId, Integer roundNo, String FileName) throws IOException {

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
}