/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CourseTicketsDetailsDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dto.CourseTicketsDetailsDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * ご予約 サービスの選択 ロジッククラス
 *
 * @author kakuta
 *
 */
public class Hmmk01014Logic extends Hmmk010Logic {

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
	 * コースチケット明細Dao
	 */
	public transient CourseTicketsDetailsDao courseTicketsDetailsDao;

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
	public boolean validate(Hmmk01014Page page, KokyakuLoginDto kokyakuLoginDto, String reservationGoodsGroupNotDoubleFlg) {

		// 2018/10/8 追加(start)
		boolean goodsGroupDblFlg = false;
		int goodsGroupCnt;
		// 2018/10/8 追加(end)

		// 2018/10/24 追加
		boolean allGoodsGroupDblFlg = false;

		int cnt = 0;
		// 商品選択チェック
		for (RsvGoodsGroupDto rsvGoodsGroupDto : page.rsvGoodsGroupDtoItems) {

			// 2018/10/8 追加
			goodsGroupCnt = 0;
			// 2018/10/24 追加
			goodsGroupDblFlg = false;

			List<RsvGoodsDto> rsvGoodsDtoItems = rsvGoodsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGoodsDto : rsvGoodsDtoItems) {
				if (null != rsvGoodsDto.getGoodsCheck() && rsvGoodsDto.getGoodsCheck().booleanValue()) {

					// 2018/10/16 各商品グループ毎で重複不可フラグ存在時のみチェック
					if(rsvGoodsDto.getGoodsGroupDoubleNoFlg()) {
						// 2018/10/8 同一グループ商品存在確認
						// 2018/10/8 追加(start)
						goodsGroupCnt++;
						if (goodsGroupCnt > 1){
							goodsGroupDblFlg = true;
							allGoodsGroupDblFlg = true;
						}
						// 2018/10/8 追加(end)
					}

					cnt++;
//					break;
				}
			}

			// 2018/10/24 追加(start)
			// 各商品グループ毎で重複不可フラグ存在時のみ対象
			// 商品グループごとに重複不可箇所にメッセージ表示
			if(goodsGroupDblFlg){
				FacesMessageUtil.addErrorComponentMessage(FacesContext.getCurrentInstance(),
					"includeChildBody:hmmk01014Form:rsvGoodsGroupDtoItems:"
					+ page.rsvGoodsGroupDtoItems.indexOf(rsvGoodsGroupDto) + ":goodsGroupName", "Eapp4113");
			}
			// 2018/10/24 追加(end)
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

		// 2018/10/8 追加(start)
		// 同一グループ商品存在時エラー出力
		// Eapp4112=このカテゴリは、一つの商品しか選択出来ません。
		// （2018/10/24 下記１行更新）
		// if (HmConst.HM_CUSTOMIZE_ON.equals(reservationGoodsGroupNotDoubleFlg) && goodsGroupDblFlg){
		if (HmConst.HM_CUSTOMIZE_ON.equals(reservationGoodsGroupNotDoubleFlg) && allGoodsGroupDblFlg){
			throw new SRuntimeException("Eapp4112");
		}
		// 2018/10/8 追加(end)

		return true;
	}


	// 2018/10/8 追加(start)
	// 商品二重選択可否フラグ（フラグが存在する場合に二重化不可とする）
	public boolean getReservationGoodsDoubleFlg(Integer companyCd, Integer officeCd) {
		String hmReservationGoodsDoubleFlg = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMK_RESERVATION_GOODS_GROUP_NOT_DOUBLE);
		if(hmReservationGoodsDoubleFlg != null && !hmReservationGoodsDoubleFlg.trim().equals("")){
			if(HmConst.HM_CUSTOMIZE_ON.equals(hmReservationGoodsDoubleFlg)){
				return true;
			} else {
				String[] office_list = hmReservationGoodsDoubleFlg.split("[, :;\\.]");
				for (String s : office_list) {
					if(s.equals(officeCd.toString())){
						return true;
					}
				}
			}
		}

		return false;
	}
	// 2018/10/8 追加(end)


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
//		rsvGoodsDtoList.add(undecidedGdsDto);
//		undecidedGrpDto.setRsvGoodsDtoItems(rsvGoodsDtoList);
//		rsvGoodsGroupDtoList.add(undecidedGrpDto);

		// LiveMembers商品価格表示区分 取得
		String lmGoodsDispTaxKbn = officeDao.selectById(officeCd).getLmGoodsDispTaxKbn();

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

			// 2018/10/16 メソッド追加 商品グループ内での商品複数選択不可フラグ
			rsvGdsGrpDto.setGoodsGroupDoubleNoFlg(gdsGrpDto.getGoodsGroupDoubleNoFlg());

			rsvGoodsDtoList = new ArrayList<RsvGoodsDto>();
			// 商品一覧取得
			List<GoodsDto> goodsItems = goodsLogic.getGoodsList(gdsGrpDto.getCompanyCd(), gdsGrpDto.getGoodsGroup(), officeCd);
			if(0 >= goodsItems.size())
				continue;	// 商品が存在しない場合は次のグループへ

			for(GoodsDto gdsDto : goodsItems) {
				RsvGoodsDto rsvGdsDto = new RsvGoodsDto();

				// 2018/10/16 追加
				//商品グループ内での商品複数選択不可フラグ
				rsvGdsDto.setGoodsGroupDoubleNoFlg(gdsGrpDto.getGoodsGroupDoubleNoFlg());

				rsvGdsDto.setGoodsId(gdsDto.getGdsGoodsId());
				rsvGdsDto.setGoodsName(gdsDto.getGdsGoodsName());
				GoodsDetailsDto gdsDetailsDto = this.getGoodsDetailsDto(gdsDto.getCompanyCd(), gdsDto.getGdsGoodsId(), officeCd);
				if(gdsDto.getGdsTicketKbn().equals(HmConst.GDS_TICKET_KBN_COURSE_TICKET)) {
					// 商品がコースチケットの場合、一番最初の作業時間を表示する
					CourseTicketsDetailsDto dtoCourseTicketDetail = courseTicketsDetailsDao.selectByGoodsIdMinNo(companyCd, gdsDto.getGdsGoodsId());
					if(null != dtoCourseTicketDetail) {
						rsvGdsDto.setWorkingHours(GrDate.TimestampToUTC(dtoCourseTicketDetail.getWorkingMins()));
					}
				}
				if(null == rsvGdsDto.getWorkingHours()) {
					if(null != gdsDetailsDto && null != gdsDetailsDto.getWorkingHours()) {
						// 商品明細の作業時間が設定されている場合はそのまま設定する
						rsvGdsDto.setWorkingHours(gdsDetailsDto.getWorkingHours());
					} else {
						// 商品明細の作業時間が設定されていない場合は商品グループの作業時間を設定する
						rsvGdsDto.setWorkingHours(rsvGdsGrpDto.getWorkingHours());
					}
				}
//				// 料金の取得
//				if(null != gdsDetailsDto && null != gdsDetailsDto.getGddGoodsPrice()) {
//					rsvGdsDto.setGoodsPrice(gdsDetailsDto.getGddGoodsPrice() + gdsDto.getTax());
//				}else{
//					rsvGdsDto.setGoodsPrice(0);
//				}

				// 料金の取得
				if(null != gdsDetailsDto && null != gdsDetailsDto.getGddGoodsPrice()) {
					rsvGdsDto.setGoodsPrice(gdsDetailsDto.getGddGoodsPrice());

					// 内税
					if(gdsDto.getTaxKbn().equals("0")) {
							// 店舗.LiveMembers商品価格表示区分が税込のとき
							if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEIKOMI.equals(lmGoodsDispTaxKbn)) {
								rsvGdsDto.setGoodsPrice(goodsLogic.getTaxInPrice(companyCd, gdsDetailsDto.getGddGoodsId(), officeCd));
							}
							// 店舗.LiveMembers商品価格表示区分が税抜のとき
							else if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
								rsvGdsDto.setGoodsPrice(goodsLogic.getTaxOut(companyCd, gdsDetailsDto.getGddGoodsId(), officeCd, rsvGdsDto.getGoodsPrice()));
								//総額表示のため、税込み価格も取得
								rsvGdsDto.setGoodsPriceIncludeTaxDisp(goodsLogic.getTaxInPrice(companyCd, gdsDetailsDto.getGddGoodsId(), officeCd));
							}
					// 外税
					} else if(gdsDto.getTaxKbn().equals("1")) {
						// 店舗.LiveMembers商品価格表示区分が税込のとき
						if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEIKOMI.equals(lmGoodsDispTaxKbn)) {
							rsvGdsDto.setGoodsPrice(goodsLogic.getTaxOutZikomi(companyCd, gdsDetailsDto.getGddGoodsId(), officeCd, rsvGdsDto.getGoodsPrice()));
						}
						// 店舗.LiveMembers商品価格表示区分が税抜のとき
						else if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
							rsvGdsDto.setGoodsPrice(goodsLogic.getTaxOutPrice(companyCd, gdsDetailsDto.getGddGoodsId(), officeCd));
							//総額表示のため、税込み価格も取得
							rsvGdsDto.setGoodsPriceIncludeTaxDisp(goodsLogic.getTaxOutZikomi(companyCd, gdsDetailsDto.getGddGoodsId(), officeCd, rsvGdsDto.getGoodsPrice()));
						}
					}
				}else{
					rsvGdsDto.setGoodsPrice(0);
					rsvGdsDto.setGoodsPriceDisp(0);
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
	public List<ReservationDetailsDto> getServiceItemList(List<RsvGoodsGroupDto> rsvCourseTicketItems, List<RsvGoodsGroupDto> rsvMMTicketItems, List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {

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

						serviceItemList.add(reservationDetailsDto);
					}
				}
			}
		}

		if(null != rsvMMTicketItems) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvMMTicketItems) {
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

					serviceItemList.add(reservationDetailsDto);
				}
			}
		}

		return serviceItemList;
	}

	/**
	 * 選択されたサービスの総作業時間を取得する。
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return 総作業時間
	 */
	public Calendar getServiceTotalTime(List<RsvGoodsGroupDto> rsvCourseTicketItems, List<RsvGoodsGroupDto> rsvMMTicketItems, List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {

		Calendar totalTime = Calendar.getInstance();
		totalTime.clear();

		if(null != rsvCourseTicketItems) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvCourseTicketItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						Calendar calWorkingHours = GrDate.cnvTimestamp2Calendar(rsvGdsDto.getWorkingHours());
						totalTime.add(Calendar.HOUR_OF_DAY, calWorkingHours.get(Calendar.HOUR_OF_DAY));
						totalTime.add(Calendar.MINUTE, calWorkingHours.get(Calendar.MINUTE));
						totalTime.add(Calendar.SECOND, calWorkingHours.get(Calendar.SECOND));
					}
				}
			}
		}

		if(null != rsvMMTicketItems) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvMMTicketItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						Calendar calWorkingHours = GrDate.cnvTimestamp2Calendar(rsvGdsDto.getWorkingHours());
						totalTime.add(Calendar.HOUR_OF_DAY, calWorkingHours.get(Calendar.HOUR_OF_DAY));
						totalTime.add(Calendar.MINUTE, calWorkingHours.get(Calendar.MINUTE));
						totalTime.add(Calendar.SECOND, calWorkingHours.get(Calendar.SECOND));
					}
				}
			}
		}

		if(null != rsvGoodsGroupDtoItems) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						Calendar calWorkingHours = GrDate.cnvTimestamp2Calendar(rsvGdsDto.getWorkingHours());
						totalTime.add(Calendar.HOUR_OF_DAY, calWorkingHours.get(Calendar.HOUR_OF_DAY));
						totalTime.add(Calendar.MINUTE, calWorkingHours.get(Calendar.MINUTE));
						totalTime.add(Calendar.SECOND, calWorkingHours.get(Calendar.SECOND));
					}
				}
			}
		}

		return totalTime;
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

	//Hmmk010Logicに移動
//	/**
//	 * 未定の作業時間を取得する。
//	 *
//	 * @return 総作業時間
//	 */
//	public Calendar getServiceTotalTimeUndecided() {
//
//		// 「未定」作業時間
//		Calendar cal = Calendar.getInstance();
//		cal.clear();
//		cal.add(Calendar.HOUR_OF_DAY, Hmmk010Logic.UNDECIDED_TIME);	// 作業時間は1時間
//
//		return cal;
//	}

	/**
	 * 選択されたサービスの総料金を取得する。
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return 料金合計
	 */
	public int getServiceTotalTaxPrice(Integer companyCd, Integer officeCd, List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {

		// LiveMembers商品価格表示区分 取得
		String lmGoodsDispTaxKbn = officeDao.selectById(officeCd).getLmGoodsDispTaxKbn();
		int totalValue = 0;
		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					// 店舗.LiveMembers商品価格表示区分が税込のとき
					if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEIKOMI.equals(lmGoodsDispTaxKbn)) {
						// 税込価格を取得
						totalValue += goodsLogic.getTaxInPrice(companyCd, rsvGdsDto.getGoodsId(), officeCd);
					}
					// 店舗.LiveMembers商品価格表示区分が税抜のとき
					else if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
						totalValue += goodsLogic.getTaxOutPrice(companyCd, rsvGdsDto.getGoodsId(), officeCd);
					}
				}
			}
		}
		return totalValue;
	}

	/**
	 * 選択されたサービスの総料金を取得する。(総額表示)
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return 料金合計
	 */
	public int getServiceTotalPriceIncludeTax(Integer companyCd, Integer officeCd, List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems, String lmGoodsDispTaxKbn) {

		int totalValue = 0;
		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
						// 税込価格を取得
						totalValue += goodsLogic.getTaxInPrice(companyCd, rsvGdsDto.getGoodsId(), officeCd);
					}
				}
			}
		}
		return totalValue;
	}
	/**
	 * // LiveMembers商品価格表示区分 取得
	 * @param officeCd
	 * @return LiveMembers商品価格表示区分
	 */
	public String getLmGoodsPriceTaxKbn(Integer officeCd) {
		return officeDao.selectById(officeCd).getLmGoodsDispTaxKbn();
	}
}
