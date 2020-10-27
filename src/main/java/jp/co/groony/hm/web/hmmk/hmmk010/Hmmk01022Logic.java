/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.util.GrCopy;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * ご予約 オプションサービスの選択 ロジッククラス
 *
 * @author nishiki
 *
 */
public class Hmmk01022Logic extends Hmmk010Logic {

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

//	/**
//	 * 入力項目の確認
//	 *
//	 * @param page hmmk01017Pageクラス
//	 * @param kokyakuLoginDto 顧客ログインDTO
//	 * @return true:OK false:NG
//	 */
//	public boolean validate(Hmmk01014Page page, KokyakuLoginDto kokyakuLoginDto) {
//
//		int cnt = 0;
//		// 商品選択チェック
//		for (RsvGoodsGroupDto rsvGoodsGroupDto : page.rsvGoodsGroupDtoItems) {
//			List<RsvGoodsDto> rsvGoodsDtoItems = rsvGoodsGroupDto.getRsvGoodsDtoItems();
//			for(RsvGoodsDto rsvGoodsDto : rsvGoodsDtoItems) {
//				if (null != rsvGoodsDto.getGoodsCheck() && rsvGoodsDto.getGoodsCheck().booleanValue()) {
//					cnt++;
////					break;
//				}
//			}
//		}
//
//		if (page.isCustomizeHotyoga()) {
//			if (cnt == 0) {
//				throw new SRuntimeException("Eapp4107");
//			}
//			if (cnt != 1) {
//				throw new SRuntimeException("Eapp4108");
//			}
//		}
//
//		if (cnt == 0) {
//			return false;
//		}
//
//		return true;
//	}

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

				//商品説明文
				rsvGdsDto.setGdsSdGoodsText(GrStr.newlineToBrtag(gdsDto.getGdsSdGoodsText()));

				//チケット（回数券）区分
				rsvGdsDto.setGdsTicketKbn(gdsDto.getGdsTicketKbn());

				rsvGdsDto.setGoodsCheck(false);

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
	 *
	 * @return 商品グループ単位の商品リスト
	 */
	public List<RsvGoodsGroupDto> getGoodsGroupIdListCustom(Integer companyCd, Integer officeCd, List<String> goodsIdList) {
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
					rsvGdsDto.setGoodsPrice(gdsDetailsDto.getGddGoodsPrice());
				} else {
					rsvGdsDto.setGoodsPrice(0);
				}

				rsvGdsDto.setGoodsCheck(false);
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
	public List<ReservationDetailsDto> getServiceItemList(List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {

		List<ReservationDetailsDto> serviceItemList = new ArrayList<ReservationDetailsDto>();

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
	 * 選択されたサービスの総作業時間を取得する。
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return 総作業時間
	 */
	public Calendar getServiceTotalTime(List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {

		Calendar totalTime = Calendar.getInstance();
		totalTime.clear();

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

		return totalTime;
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
					totalPrice += rsvGdsDto.getGoodsPrice();
				}
			}
		}

		return totalPrice;
	}

//	/**
//	 * 未定のリストを取得する。
//	 *
//	 * @return List 予約詳細 Dto リスト
//	 */
//	public List<ReservationDetailsDto> getServiceItemListUndecided() {
//
//		List<ReservationDetailsDto> serviceItemList = new ArrayList<ReservationDetailsDto>();
//		ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();
//
//		// 商品グループ
//		reservationDetailsDto.setGoodsGroup(null);
//		// 商品ID
//		reservationDetailsDto.setGoodsId(null);
//		// 商品グループ名
//		reservationDetailsDto.setGoodsGroupName(Hmmk010Logic.UNDECIDED_NAME);
//		// 商品名
//		reservationDetailsDto.setGoodsName(Hmmk010Logic.UNDECIDED_NAME);
//
//		serviceItemList.add(reservationDetailsDto);
//
//		return serviceItemList;
//	}
//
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
//
//	/**
//	 * 商品グループ絞り込みチェックボックス用に商品グループを取得する(OMGカスタマイズ)
//	 * @param companyCd 会社コード
//	 * @param officeCd  オフィスコード
//	 * @return List 商品グループ名リスト
//	 */
//	public List<SelectBoxDto> getGoodsGroupNameList(Integer companyCd, Integer officeCd) {
//		// 商品グループ一覧取得
//		List<GoodsGroupDto> goodsGroupTempItems = this.getGoodsGroupList(companyCd, officeCd);
//
//		// 戻り値
//		List<SelectBoxDto> retList = new ArrayList<SelectBoxDto>();
//		for(GoodsGroupDto gdsGrpDto : goodsGroupTempItems) {
//			SelectBoxDto selectBoxDto = new SelectBoxDto();
//			List<GoodsDto> goodsItems;
//			// 商品一覧取得
//			goodsItems = this.getOptionGoodsList(gdsGrpDto.getCompanyCd(), gdsGrpDto.getGoodsGroup(), null);
//
//			if(0 >= goodsItems.size())
//				continue;	// 商品が存在しない場合は次のグループへ
//
//			else{
//				selectBoxDto.setChecked(true);
//				selectBoxDto.setNeme(gdsGrpDto.getGoodsGroupName());
//				retList.add(selectBoxDto);
//			}
//		}
//		return retList;
//	}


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


}
