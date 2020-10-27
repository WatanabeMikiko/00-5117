/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ConsumptionTaxRateDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.GoodsTaxDao;
import jp.co.groony.hm.dao.SalesTaxKbnDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsTaxDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.util.GrCopy;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

/**
 * ご予約 サービスの選択 ロジッククラス
 *
 * @author kakuta
 *
 */
public class Hmmk01026Logic extends Hmmk010Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 商品 Dao
	 */
	public transient GoodsDao goodsDao;

	/**
	 * 商品明細 Dao
	 */
	public transient GoodsDetailsDao goodsDetailsDao;

	/**
	 * 売上税区分 Dao
	 */
	public transient SalesTaxKbnDao salesTaxKbnDao;

	/**
	 * 消費税 Dao
	 */
	public transient ConsumptionTaxRateDao consumptionTaxRateDao;

	/**
	 * 商品個別消費税 Dao
	 */
	public transient GoodsTaxDao goodsTaxDao;

	/**
	 * 商品管理共通ロジック
	 */
	public transient GoodsLogic goodsLogic;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 商品グループリストを取得する
	 * @param companyCd 会社コード
	 * @param officeCd  オフィスコード
	 * @return 商品グループリスト
	 */
	private List<GoodsGroupDto> getGoodsGroupList(Integer companyCd, Integer officeCd) {
		return this.goodsGroupDao.selectByOfficeCdServiceDisp(companyCd, officeCd);
	}

	/**
	 * 商品明細を取得する
	 * @param companyCd 会社コード
	 * @param goodsGroup  商品グループコード
	 * @return 商品リスト
	 */
	private GoodsDetailsDto getGoodsDetailsDto(Integer companyCd, String goodsId, Integer officeCd) {
		return this.goodsDetailsDao.selectById(companyCd, goodsId, officeCd);
	}

	/**
	 * 入力項目の確認
	 *
	 * @param page hmmk01017Pageクラス
	 * @param kokyakuLoginDto 顧客ログインDTO
	 * @return true:OK false:NG
	 */
	public boolean validate(Hmmk01026Page page, KokyakuLoginDto kokyakuLoginDto) {

		int cnt = 0;
		// 商品選択チェック
		for (RsvGoodsGroupDto rsvGoodsGroupDto : page.rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGoodsDtoItems = rsvGoodsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGoodsDto : rsvGoodsDtoItems) {
				if (null != rsvGoodsDto.getGoodsCheck() && rsvGoodsDto.getGoodsCheck().booleanValue()) {
					cnt++;
//					break;
				}
			}
		}

		if (page.isCustomizeHotyoga()) {
			if (cnt == 0) {
				throw new SRuntimeException("Eapp4107");
			}
			if (cnt != 1) {
				throw new SRuntimeException("Eapp4108");
			}
		}

		if (cnt == 0) {
			return false;
		}

		return true;
	}

	/**
	 * 商品グループ単位の商品リストを取得する
	 * @param companyCd 会社コード
	 * @param officeCd  オフィスコード
	 * @return 商品グループ単位の商品リスト
	 */
	public List<RsvGoodsGroupDto> getGoodsGroupIdList(Integer companyCd, Integer officeCd) {

		List<RsvGoodsGroupDto> rsvGoodsGroupDtoList = new ArrayList<RsvGoodsGroupDto>();
		List<RsvGoodsDto> rsvGoodsDtoList = new ArrayList<RsvGoodsDto>();

//		// 「未定」グループデータ作成
//		RsvGoodsGroupDto undecidedGrpDto = new RsvGoodsGroupDto();
//		undecidedGrpDto.setCompanyCd(companyCd);
//		undecidedGrpDto.setGoodsGroup(null);
//		undecidedGrpDto.setGoodsGroupName(Hmmk010Logic.UNDECIDED_NAME);
//		undecidedGrpDto.setDspOrder(null);
//		// 「未定」作業時間
//		Calendar cal = Calendar.getInstance();
//		cal.clear();
//		cal.add(Calendar.HOUR_OF_DAY, Hmmk010Logic.UNDECIDED_TIME);	// 作業時間は1時間
//		Timestamp undecidedTimestamp = new Timestamp(cal.getTimeInMillis());
//		undecidedGrpDto.setWorkingHours(undecidedTimestamp);
//		// 「未定」商品データ作成
//		List<RsvGoodsDto> rsvGoodsDtoList = new ArrayList<RsvGoodsDto>();
//		RsvGoodsDto undecidedGdsDto = new RsvGoodsDto();
//		undecidedGdsDto.setGoodsId(null);
//		undecidedGdsDto.setGoodsName(Hmmk010Logic.UNDECIDED_NAME);
//		undecidedGdsDto.setWorkingHours(undecidedTimestamp);
//		undecidedGdsDto.setGoodsCheck(false);
//		undecidedGdsDto.setGoodsPrice(0); //料金
//		rsvGoodsDtoList.add(undecidedGdsDto);
//		undecidedGrpDto.setRsvGoodsDtoItems(rsvGoodsDtoList);
//		rsvGoodsGroupDtoList.add(undecidedGrpDto);

		// 商品グループ一覧取得
		List<GoodsGroupDto> goodsGroupTempItems = this.getGoodsGroupList(companyCd, officeCd);
		for(GoodsGroupDto gdsGrpDto : goodsGroupTempItems) {
			RsvGoodsGroupDto rsvGdsGrpDto = new RsvGoodsGroupDto();
			rsvGdsGrpDto.setCompanyCd(gdsGrpDto.getCompanyCd());
			rsvGdsGrpDto.setGoodsGroup(gdsGrpDto.getGoodsGroup());
			rsvGdsGrpDto.setGoodsGroupName(gdsGrpDto.getGoodsGroupName());
			rsvGdsGrpDto.setDspOrder(gdsGrpDto.getDspOrder());
			rsvGdsGrpDto.setWorkingHours(gdsGrpDto.getWorkingHours());
			rsvGdsGrpDto.setLmBackgroundColor(gdsGrpDto.getLmBackgroundColor());
			rsvGdsGrpDto.setLmFontColor(gdsGrpDto.getLmFontColor());

			rsvGoodsDtoList = new ArrayList<RsvGoodsDto>();
			// 商品一覧取得
			List<GoodsDto> goodsItems = goodsLogic.getGoodsList(gdsGrpDto.getCompanyCd(), gdsGrpDto.getGoodsGroup(), officeCd);
			if(0 >= goodsItems.size())
				continue;	// 商品が存在しない場合は次のグループへ

			for(GoodsDto gdsDto : goodsItems) {
				RsvGoodsDto rsvGdsDto = new RsvGoodsDto();
				rsvGdsDto.setGoodsId(gdsDto.getGdsGoodsId());
				rsvGdsDto.setGoodsName(gdsDto.getGdsGoodsName());
				GoodsDetailsDto gdsDetailsDto = this.getGoodsDetailsDto(gdsDto.getCompanyCd(), gdsDto.getGdsGoodsId(), officeCd);
				if(null != gdsDetailsDto && null != gdsDetailsDto.getWorkingHours()) {
					// 商品明細の作業時間が設定されている場合はそのまま設定する
					rsvGdsDto.setWorkingHours(gdsDetailsDto.getWorkingHours());
				} else {
					// 商品明細の作業時間が設定されていない場合は商品グループの作業時間を設定する
					rsvGdsDto.setWorkingHours(rsvGdsGrpDto.getWorkingHours());
				}
				// 料金の取得
				if(null != gdsDetailsDto && null != gdsDetailsDto.getGddGoodsPrice()) {
					rsvGdsDto.setGoodsPrice(gdsDetailsDto.getGddGoodsPrice());
				}else{
					rsvGdsDto.setGoodsPrice(0);
				}

				//商品説明文
				rsvGdsDto.setGdsSdGoodsText(GrStr.newlineToBrtag(gdsDto.getGdsSdGoodsText()));

				//チケット（回数券）区分
				rsvGdsDto.setGdsTicketKbn(gdsDto.getGdsTicketKbn());

				rsvGdsDto.setGoodsCheck(false);

				//金額を会計時に入力
				rsvGdsDto.setGddPriceInputFlg(gdsDto.isGddPriceInputFlg());

				//最終予約可能時間
				rsvGdsDto.setGddLastReservationTime(gdsDto.getGddLastReservationTime());

				rsvGoodsDtoList.add(rsvGdsDto);
			}

			rsvGdsGrpDto.setRsvGoodsDtoItems(rsvGoodsDtoList);

			rsvGoodsGroupDtoList.add(rsvGdsGrpDto);
		}

		return rsvGoodsGroupDtoList;
	}
	/**
	 * 商品グループ単位の商品リストを取得する (オプション商品以外)
	 * @param companyCd 会社コード
	 * @param officeCd  オフィスコード
	 * @param preferredDate 予約希望日時
	 * @return 商品グループ単位の商品リスト
	 */
	public List<RsvGoodsGroupDto> getGoodsGroupIdListCustom(Integer companyCd, Integer officeCd, List<String> goodsIdList, Timestamp preferredDate) {
		List<RsvGoodsGroupDto> rsvGoodsGroupDtoList = new ArrayList<RsvGoodsGroupDto>();
		List<RsvGoodsDto> rsvGoodsDtoList = new ArrayList<RsvGoodsDto>();

		// 商品グループ一覧取得
		List<GoodsGroupDto> goodsGroupTempItems = this.getGoodsGroupList(companyCd, officeCd);

		for(GoodsGroupDto gdsGrpDto : goodsGroupTempItems) {
			rsvGoodsDtoList = new ArrayList<RsvGoodsDto>();
			List<GoodsDto> goodsItems;
			// 商品一覧取得
			goodsItems = goodsLogic.getOptionGoodsList(gdsGrpDto.getCompanyCd(), gdsGrpDto.getGoodsGroup(), goodsIdList, officeCd);

			if(0 >= goodsItems.size())
				continue;	// 商品が存在しない場合は次のグループへ

			RsvGoodsGroupDto rsvGdsGrpDto = new RsvGoodsGroupDto();
			rsvGdsGrpDto.setCompanyCd(gdsGrpDto.getCompanyCd());
			rsvGdsGrpDto.setGoodsGroup(gdsGrpDto.getGoodsGroup());
			rsvGdsGrpDto.setGoodsGroupName(gdsGrpDto.getGoodsGroupName());
			rsvGdsGrpDto.setDspOrder(gdsGrpDto.getDspOrder());
			rsvGdsGrpDto.setWorkingHours(gdsGrpDto.getWorkingHours());
			rsvGdsGrpDto.setLmBackgroundColor(gdsGrpDto.getLmBackgroundColor());
			rsvGdsGrpDto.setLmFontColor(gdsGrpDto.getLmFontColor());

			for(GoodsDto gdsDto : goodsItems) {
				RsvGoodsDto rsvGdsDto = new RsvGoodsDto();
				rsvGdsDto.setGoodsId(gdsDto.getGdsGoodsId());
				rsvGdsDto.setGoodsName(gdsDto.getGdsGoodsName());
				GoodsDetailsDto gdsDetailsDto = this.getGoodsDetailsDto(gdsDto.getCompanyCd(), gdsDto.getGdsGoodsId(), officeCd);
				if(null != gdsDetailsDto && null != gdsDetailsDto.getWorkingHours()) {
					// 商品明細の作業時間が設定されている場合はそのまま設定する
					rsvGdsDto.setWorkingHours(gdsDetailsDto.getWorkingHours());
				} else {
					// 商品明細の作業時間が設定されていない場合は商品グループの作業時間を設定する
					rsvGdsDto.setWorkingHours(rsvGdsGrpDto.getWorkingHours());
				}
				// 料金の設定
				if(null != gdsDetailsDto && null != gdsDetailsDto.getGddGoodsPrice()){

					// 税区分ごとの表示金額処理
					calcGoodsPriceIncludeTax(gdsDetailsDto, preferredDate);

					rsvGdsDto.setGoodsPrice(gdsDetailsDto.getGddGoodsPrice());
					rsvGdsDto.setGoodsPriceTax(gdsDetailsDto.getGddGoodsPriceTax());
					rsvGdsDto.setGoodsPriceTaxRate(gdsDetailsDto.getGddGoodsPriceTaxRate());
				} else {
					rsvGdsDto.setGoodsPrice(0);
					rsvGdsDto.setGoodsPriceTax("");
				}

				//商品説明文
				rsvGdsDto.setGdsSdGoodsText(GrStr.newlineToBrtag(gdsDto.getGdsSdGoodsText()));

				//チケット（回数券）区分
				rsvGdsDto.setGdsTicketKbn(gdsDto.getGdsTicketKbn());

				rsvGdsDto.setGoodsCheck(false);

				//金額を会計時に入力
				rsvGdsDto.setGddPriceInputFlg(gdsDto.isGddPriceInputFlg());

				//最終予約可能時間
				rsvGdsDto.setGddLastReservationTime(gdsDto.getGddLastReservationTime());

				rsvGoodsDtoList.add(rsvGdsDto);
			}

			rsvGdsGrpDto.setRsvGoodsDtoItems(rsvGoodsDtoList);
			rsvGoodsGroupDtoList.add(rsvGdsGrpDto);
		}

		return rsvGoodsGroupDtoList;
	}

	/**
	 * 選択された商品のリストを取得する。
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return List 予約詳細 Dto リスト
	 */
	public List<ReservationDetailsDto> getServiceItemList(List<RsvGoodsGroupDto> rsvCourseTicketItems, List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {

		List<ReservationDetailsDto> serviceItemList = new ArrayList<ReservationDetailsDto>();

		if(null != rsvCourseTicketItems) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvCourseTicketItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

						// 商品グループ
						reservationDetailsDto.setGoodsGroup(rsvGdsGroupDto.getGoodsGroup());
						// 商品ID
						reservationDetailsDto.setGoodsId(rsvGdsDto.getGoodsId());
						// 商品グループ名
						reservationDetailsDto.setGoodsGroupName(rsvGdsGroupDto.getGoodsGroupName());
						// 商品名
						reservationDetailsDto.setGoodsName(rsvGdsDto.getGoodsName());
						// 料金
						reservationDetailsDto.setReservationGoodsPrice(rsvGdsDto.getGoodsPrice());

						serviceItemList.add(reservationDetailsDto);
					}
				}
			}
		}

		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

					// 商品グループ
					reservationDetailsDto.setGoodsGroup(rsvGdsGroupDto.getGoodsGroup());
					// 商品ID
					reservationDetailsDto.setGoodsId(rsvGdsDto.getGoodsId());
					// 商品グループ名
					reservationDetailsDto.setGoodsGroupName(rsvGdsGroupDto.getGoodsGroupName());
					// 商品名
					reservationDetailsDto.setGoodsName(rsvGdsDto.getGoodsName());
					// 料金
					reservationDetailsDto.setReservationGoodsPrice(rsvGdsDto.getGoodsPrice());

					serviceItemList.add(reservationDetailsDto);
				}
			}
		}

		return serviceItemList;
	}

	/**
	 * 選択されたサービスの合計金額を取得する。
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return サービスの合計金額
	 */
	public int getServiceTotalPrice(List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {

		int totalPrice = 0;

		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					// 商品の税区分が税込の場合、そのまま加算
					if ("(税込)".equals(rsvGdsDto.getGoodsPriceTax())) {
						totalPrice += rsvGdsDto.getGoodsPrice();
					}

					// 商品の税区分が税抜の場合、消費税を加算してから加算
					else {
						BigDecimal b = new BigDecimal(rsvGdsDto.getGoodsPrice());
						b = b.multiply(new BigDecimal(100 + rsvGdsDto.getGoodsPriceTaxRate()));
						b = b.divide(new BigDecimal(100), BigDecimal.ROUND_DOWN);
						totalPrice += b.intValue();
					}

				}
			}
		}

		return totalPrice;
	}

	/**
	 * 未定のリストを取得する。
	 *
	 * @return List 予約詳細 Dto リスト
	 */
	public List<ReservationDetailsDto> getServiceItemListUndecided() {

		List<ReservationDetailsDto> serviceItemList = new ArrayList<ReservationDetailsDto>();
		ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

		// 商品グループ
		reservationDetailsDto.setGoodsGroup(null);
		// 商品ID
		reservationDetailsDto.setGoodsId(null);
		// 商品グループ名
		reservationDetailsDto.setGoodsGroupName(Hmmk010Logic.UNDECIDED_NAME);
		// 商品名
		reservationDetailsDto.setGoodsName(Hmmk010Logic.UNDECIDED_NAME);

		serviceItemList.add(reservationDetailsDto);

		return serviceItemList;
	}

	/**
	 * 未定の作業時間を取得する。
	 *
	 * @return 総作業時間
	 */
	public Calendar getServiceTotalTimeUndecided() {

		// 「未定」作業時間
		Calendar cal = Calendar.getInstance();
		cal.clear();
		cal.add(Calendar.HOUR_OF_DAY, Hmmk010Logic.UNDECIDED_TIME);	// 作業時間は1時間

		return cal;
	}

	/***
	 * @return 選択中の商品IDを取得する
	 */
	public List<String> getSelectedGoodsID(List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {
		List<String> GoodsIdList = new ArrayList<String>();
		// 選択されている商品IDを取得する
		for(RsvGoodsGroupDto rGdsGrpDto :rsvGoodsGroupDtoItems){
			List<RsvGoodsDto> rGdsItems = rGdsGrpDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rGdsDto : rGdsItems){
				// 商品選択でチェック済
				if(rGdsDto.getGoodsCheck())
					GoodsIdList.add(rGdsDto.getGoodsId());
			}
		}
		return GoodsIdList;
	}


	/**
	 * 商品グループリストのコピーを作成する
	 * @param rsvGoodsGroupDtoItems コピー元
	 * @return List 作成したコピー
	 */
	public List<RsvGoodsGroupDto> getRsvGoodsGroupDtoCopy(List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {
		if(null == rsvGoodsGroupDtoItems){
			return null;
		}

		List<RsvGoodsGroupDto> retGroupDtoItems = new ArrayList<RsvGoodsGroupDto>();
		for(RsvGoodsGroupDto groupDto : rsvGoodsGroupDtoItems){
			RsvGoodsGroupDto tmpGroupDto = new RsvGoodsGroupDto();
			tmpGroupDto = (RsvGoodsGroupDto) GrCopy.deepCopy(groupDto);
			List<RsvGoodsDto> tmpGoodsList = new ArrayList<RsvGoodsDto>();
			for(RsvGoodsDto goodsDto : groupDto.getRsvGoodsDtoItems()){
				RsvGoodsDto tmpGoodsDto = new RsvGoodsDto();
				tmpGoodsDto =  (RsvGoodsDto) GrCopy.deepCopy(goodsDto);
				tmpGoodsList.add(tmpGoodsDto);
			}
			tmpGroupDto.setRsvGoodsDtoItems(tmpGoodsList);
			retGroupDtoItems.add(tmpGroupDto);
		}
		return retGroupDtoItems;

	}

	/**
	 * 税種別を見て商品金額計算を行う
	 */
	public void calcGoodsPriceIncludeTax(GoodsDetailsDto gdsDetailsDto, Timestamp preferredDate) {

		// LiveMembers商品価格表示区分 取得
		String lmGoodsDispTaxKbn = officeDao.selectById(gdsDetailsDto.getOfficeCd()).getLmGoodsDispTaxKbn();

		// 売上税区分Tから税区分を取得する
		String takKbn = salesTaxKbnDao.selectById(gdsDetailsDto.getCompanyCd(), gdsDetailsDto.getOfficeCd(), goodsDao.selectById(gdsDetailsDto.getCompanyCd(), gdsDetailsDto.getGddGoodsId()).getGdsSalesKbn()).getTaxKbn();

		// 税率
		Float goodsTax = 0.0f;

		// 店舗.LiveMembers商品価格表示区分が税込のとき
		if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEIKOMI.equals(lmGoodsDispTaxKbn)) {
			gdsDetailsDto.setGddGoodsPriceTax("(税込)");

			// 税区分が税込、非課税の場合、そのままの金額なので処理なし
			// 税区分が税抜の場合
			if ("1".equals(takKbn)) {
				// 商品個別消費税コードを取得
				GoodsTaxDto goodsTaxDto = goodsTaxDao.selectByCompanyCdGoodsId(gdsDetailsDto.getCompanyCd(), gdsDetailsDto.getGddGoodsId());
				if (goodsTaxDto == null) {
					// 商品個別の消費税が取得できなかった場合、営業日で消費税マスタより消費税を取得
					goodsTax = consumptionTaxRateDao.selectCtrRateByCompanyCdDate(gdsDetailsDto.getCompanyCd(), preferredDate);
				}
				else {
					goodsTax = goodsTaxDto.getGoodsTaxRate();
				}

				BigDecimal b = new BigDecimal(gdsDetailsDto.getGddGoodsPrice());
				b = b.multiply(new BigDecimal(100 + goodsTax));
				b = b.divide(new BigDecimal(100), BigDecimal.ROUND_DOWN);

				// 商品金額計算
				gdsDetailsDto.setGddGoodsPrice(b.intValue());

				// 商品税率を設定
				gdsDetailsDto.setGddGoodsPriceTaxRate(goodsTax);
			}

		}

		// 店舗.LiveMembers商品価格表示区分が税抜のとき
		else if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
			gdsDetailsDto.setGddGoodsPriceTax("(税抜)");

			// 税区分が税抜、非課税の場合、そのままの金額なので処理なし
			// 税区分が税込の場合
			if ("0".equals(takKbn)) {
				// 商品個別消費税コードを取得
				GoodsTaxDto goodsTaxDto = goodsTaxDao.selectByCompanyCdGoodsId(gdsDetailsDto.getCompanyCd(), gdsDetailsDto.getGddGoodsId());
				if (goodsTaxDto == null) {
					// 商品個別の消費税が取得できなかった場合、営業日で消費税マスタより消費税を取得
					goodsTax = consumptionTaxRateDao.selectCtrRateByCompanyCdDate(gdsDetailsDto.getCompanyCd(), preferredDate);
				}
				else {
					goodsTax = goodsTaxDto.getGoodsTaxRate();
				}

				BigDecimal b = new BigDecimal(gdsDetailsDto.getGddGoodsPrice());
				b = b.multiply(new BigDecimal(goodsTax));
				b = b.divide(new BigDecimal(100 + goodsTax), BigDecimal.ROUND_DOWN);
				b = new BigDecimal(gdsDetailsDto.getGddGoodsPrice()).subtract(b);

				// 商品金額計算
				gdsDetailsDto.setGddGoodsPrice(b.intValue());

				// 商品税率を設定
				gdsDetailsDto.setGddGoodsPriceTaxRate(goodsTax);
			}
		}

	}

}
