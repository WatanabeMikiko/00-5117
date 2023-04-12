/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;


/**
 * ご予約 サービスの選択(OMG用) ページクラス
 *
 * @author nishiki
 *
 */
public class Hmmk01026Page extends Hmmk010Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 予約商品グループインデックス
	 */
	@PageScope
	public int rsvGoodsGroupDtoIndex;			// Teedaが設定

	/**
	 * 予約商品グループDTO
	 */
	@PageScope
	public RsvGoodsGroupDto rsvGoodsGroupDto;	// Teedaが設定

	/**
	 * 予約商品グループ名
	 */
	@PageScope
	public String goodsGroupName;				// Teedaが設定

	/**
	 * 予約商品リスト
	 */
	@PageScope
	public List<RsvGoodsDto> rsvGoodsDtoItems;	// Teedaが設定


	/**
	 * 予約商品Dインデックス
	 */
	@PageScope
	public int rsvGoodsDtoIndex;				// Teedaが設定

	/**
	 * 予約商品DTO
	 */
	@PageScope
	public RsvGoodsDto rsvGoodsDto;				// Teedaが設定

	/**
	 * 商品ID（オフィスコード+"-"+端末ID+"-"+シリアル）
	 * バックエンドから作成時 オフィスコード=0 端末ID=0
	 */
	@PageScope
	public String goodsId;						// Teedaが設定

	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;					// Teedaが設定

	/**
	 * 作業時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp workingHours;				// Teedaが設定

	/**
	 * 商品説明文
	 */
	@PageScope
	public String gdsSdGoodsText;				// Teedaが設定

	/**
	 * 商品チェック
	 */
	@PageScope
	public Boolean goodsCheck;					// Teedaが設定

	/**
	 * 料金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0円")
	public int goodsPrice;				// Teedaが設定

	/**
	 * 税込・税抜表示
	 */
	@PageScope
	public String goodsPriceTax;				// Teedaが設定

	/**
	 * 金額を会計時に入力
	 */
	@PageScope
	public boolean gddPriceInputFlg;

	/**
	 * 最終予約可能時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp gddLastReservationTime;

	@PageScope
	public boolean customizeOMG;

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	//↓////////OMGカスタマイズ用追加//////////////
	/**
	 * 予約希望日時(時間)選択ボックス
	 */
	@PageScope
	public List<FormListDto> revPreDatehourItems;

	/**
	 * 予約希望日時(分)選択ボックス
	 */
	@PageScope
	public List<FormListDto> revPreDateminItems;


	/** OMGカスタマイズ
	 * 商品グループ設定用 チェックボックス
	 */

	@PageScope
	public boolean checked; //Teedaが設定
	@PageScope
	public String name;     //Teedaが設定


	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmmk01026Logic hmmk01026Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//OMG
		this.customizeOMGFlg = this.isCustomizeOMG();
		//ホットヨガ
		this.customizeHotyogaFlg = this.isCustomizeHotyoga();

		//施術目安時間、料金の表示設定
		ReservationTextManagementDto reservationTextManagementDto = this.hmmk01026Logic.getReservationTextManagementDto(this.kokyakuLoginDto.getCompanyCd(), this.officeCd);
		if (reservationTextManagementDto != null) {
				this.displayServiceTimeFlg = reservationTextManagementDto.isDisplayServiceTimeFlg();
				this.displayServicePriceFlg = reservationTextManagementDto.isDisplayServicePriceFlg();
		} else {
			this.displayServiceTimeFlg = false;
			this.displayServicePriceFlg = false;
		}

		if ("".equals(this.tantouId)) this.tantouId = null;

		if (this.rsvGoodsGroupDtoItems == null)
			this.rsvGoodsGroupDtoItems = this.hmmk01026Logic.getGoodsGroupIdList(this.kokyakuLoginDto.getCompanyCd(), this.officeCd);

		// コースチケット
		if (this.ticketsSelectedFlg || this.monthlyMembershipFeePaymentSelectedFlg) {
			// 選択されたサービス(商品)
			this.serviceItems = this.hmmk01026Logic.getServiceItemListTickets(this.rsvCourseTicketItems, this.rsvMonthlyMembershipFeePaymentItems);
			// 選択されたサービスに要する時間
			this.serviceTotalTimeTickets = this.hmmk01026Logic.getServiceTotalTimeTickets(this.rsvCourseTicketItems);
			// total time for Monthly Membership
			this.serviceTotalTimeMMTickets = this.hmmk01026Logic.getServiceTotalTimeTickets(this.rsvMonthlyMembershipFeePaymentItems);
		} else {
			// 選択されたサービス(商品)
			this.serviceItems = this.hmmk01026Logic.getServiceItemListUndecidedTickets();
			// 選択されたサービスに要する時間
			this.serviceTotalTimeTickets = this.hmmk01026Logic.getServiceTotalTimeUndecidedTickets();
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		this.JudgmentCustomizeCompany();

		this.addUrlParam();


		if(null != this.copyGoodsGroupDtoItems){
			this.rsvGoodsGroupDtoItems = hmmk01026Logic.getRsvGoodsGroupDtoCopy(this.copyGoodsGroupDtoItems);
		}
		else{
			// Option以外の商品グループ単位の商品リストを取得(毎回取得する)
			this.rsvGoodsGroupDtoItems = this.hmmk01026Logic.getGoodsGroupIdListCustom(this.kokyakuLoginDto.getCompanyCd(), this.officeCd, null, this.preferredDate);
			if (//null == this.checkGoodsGroupItems ||
					null == this.chkboxOfficeCd
				|| this.officeCd.intValue() != this.chkboxOfficeCd.intValue()) // 店舗変更された場合のチェック
			{
				this.chkboxOfficeCd = this.officeCd.intValue();
				//this.checkGoodsGroupItems = this.hmmk01026Logic.getGoodsGroupNameList(this.kokyakuLoginDto.getCompanyCd(), this.officeCd);
			}

			// boolean allChkEmptyFlg = true; // 全チェックボックスOFF判定用
			// チェックされている商品グループ以外を削除
			for(SelectBoxDto chkGdsGroupDto : this.checkGoodsGroupItems){
				if(rsvGoodsGroupDtoItems == null)
					break;
				//選択リストでチェックされていない商品は削除する
				if(chkGdsGroupDto.isChecked() == false){
					for(RsvGoodsGroupDto rsvGdsGroupDto : this.rsvGoodsGroupDtoItems){
						if( (rsvGdsGroupDto.getGoodsGroupName()).contentEquals(chkGdsGroupDto.getName()) ){
							rsvGoodsGroupDtoItems.remove(rsvGdsGroupDto);
							break;
						}
					}
				}
			}
		}
		// オプション商品リスト初期化
		this.optGoodsGroupDtoItems = null;
		// 商品リストコピー初期化
		this.copyGoodsGroupDtoItems = null;

		if(this.ticketsSelectedFlg && 0 == rsvGoodsGroupDtoItems.size()) {
			// チケットを選択しているときは、初期化だけして担当者選択へ飛ばす
			return doHmmk01015();
		}

		return null;
	}

	/**
	 * 「ご予約 担当者の選択」画面遷移
	 * @return
	 */
	public Class<?> doHmmk01015() {

		/* Add start n.shinki 予約の排他制御の修正 */
		// セッションから会員番号を取得
		if (this.kokyakuLoginDto == null) {
			this.kokyakuLoginDto = (KokyakuLoginDto)this.session.getAttribute(HmConst.HMMK_LOGIN_USER_SESSION_KEY);
		}

		// 予約可能数のチェック
		if (!hmmk01026Logic.isReservationOK(this.kokyakuLoginDto.getCompanyCd(),this.reservationDto.getOfficeCd(),this.kokyakuLoginDto.getKyaKaiinNo())) {

			Integer count = hmmk01026Logic.getReservationPossibleCount();

			//予約不可能の場合、メッセージ表示
			List<Object> obj = new ArrayList<Object>();
			obj.add(count.toString());
			FacesMessageUtil.addWarnMessage("Wapp5006", obj.toArray());
			return null;
		}
		/* Add end n.shinki 予約の排他制御の修正 */

		this.customizeOMG = this.isCustomizeOMG();

		if(this.customizeOMG)
		{// OMGカスタマイズ
			List<String> goodsIdList = this.hmmk01026Logic.getSelectedGoodsID(rsvGoodsGroupDtoItems); // 選択商品ID取得
			if(null != goodsIdList && goodsIdList.size() == 0){
				;	// 未定(未選択)の場合は共通処理
			}
			else{
				//選択商品に対応するオプション商品取得
				this.optGoodsGroupDtoItems = this.hmmk01026Logic.getGoodsGroupIdListCustom(this.kokyakuLoginDto.getCompanyCd(), this.officeCd, goodsIdList, this.preferredDate);
				if(this.optGoodsGroupDtoItems.size() != 0)
				{// オプション商品あり
					// コピー作成
					if(this.copyGoodsGroupDtoItems == null){
						this.copyGoodsGroupDtoItems = hmmk01026Logic.getRsvGoodsGroupDtoCopy(this.rsvGoodsGroupDtoItems);
					}
					return Hmmk01022Page.class; // オプション選択画面へ
				}
				else{
					; //オプション商品なしの場合は共通処理
				}
			}
		}

		if (this.ticketsSelectedFlg == true || this.monthlyMembershipFeePaymentSelectedFlg == true || this.hmmk01026Logic.validate(this, this.kokyakuLoginDto)) {

			// 選択されたサービス(商品)
			this.serviceItems = this.hmmk01026Logic.getServiceItemList(this.rsvCourseTicketItems, this.rsvGoodsGroupDtoItems);

			// 選択されたサービスに要する時間
			this.serviceTotalTime = this.hmmk01026Logic.getServiceTotalTime(this.rsvCourseTicketItems, this.rsvMonthlyMembershipFeePaymentItems, this.rsvGoodsGroupDtoItems);

			// 選択されたサービスの合計金額
			this.serviceTotalPrice = this.hmmk01026Logic.getServiceTotalPrice(this.rsvGoodsGroupDtoItems);


		} else {
			if (this.isCustomizeOMG()) {
				// 未選択エラー
				FacesMessageUtil.addWarnMessage("Eapp4109");
				return null;
			}

			// 選択されたサービス(商品) 未定
			this.serviceItems = this.hmmk01026Logic.getServiceItemListUndecided();

			// 選択されたサービスに要する時間 未定
			this.serviceTotalTime = this.hmmk01026Logic.getServiceTotalTimeUndecided();

			// 選択されたサービスの合計金額 未定
			this.serviceTotalPrice = this.hmmk01026Logic.getServiceTotalPrice(this.rsvGoodsGroupDtoItems);

		}

		return Hmmk01015Page.class;
	}


	/**
	 * 前画面遷移
	 * @return
	 */
	public Class<?> doHmmk01025() {

		this.customizeOMG = this.isCustomizeOMG();

		return Hmmk01025Page.class;

	}


	/**
	 * 自画面遷移(商品グループ絞込み)
	 * @return Class
	 */
	public Class<? extends HmmkPage> doMoveSelfPage() {
		return Hmmk01014Page.class;
	}


	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * true 最終予約可能時間の設定無し
	 * @return
	 */
	public boolean isNullGddLastReservationTime() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.rsvGoodsGroupDtoItems.get(this.rsvGoodsGroupDtoIndex);
		List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
		RsvGoodsDto rsvGdsDto = rsvGdsDtoItems.get(this.rsvGoodsDtoIndex);

		if (rsvGdsDto.getGddLastReservationTime() == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMK_LAYOUT_HTML;
	}

	/**
	 * 作業時間を分単位で取得
	 * @return 分
	 */
	public String getWorkingMinutes() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.rsvGoodsGroupDtoItems.get(this.rsvGoodsGroupDtoIndex);
		List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
		RsvGoodsDto rsvGdsDto = rsvGdsDtoItems.get(this.rsvGoodsDtoIndex);

		Integer hh = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "HH"));
		Integer mm = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "mm"));
		Integer minutes = (hh * 60) + mm;
		return minutes.toString();
	}

	/**
	 * 商品グループ背景色
	 * @return
	 */
	public String getgoodsGroupBackgroundColorStyle() {

		RsvGoodsGroupDto rsvGoodsGroupDto = rsvGoodsGroupDtoItems.get(this.rsvGoodsGroupDtoIndex);
		if (!GrStr.isBlank(rsvGoodsGroupDto.getLmBackgroundColor())) {
			return "background-color:" + rsvGoodsGroupDto.getLmBackgroundColor() + ";";
		} else {
			return "";
		}
	}

	/**
	 * 商品グループ文字色
	 * @return
	 */
	private String getgoodsGroupFontColor() {

		RsvGoodsGroupDto rsvGoodsGroupDto = rsvGoodsGroupDtoItems.get(this.rsvGoodsGroupDtoIndex);
		if (!GrStr.isBlank(rsvGoodsGroupDto.getLmFontColor())) {
			return "color:" + rsvGoodsGroupDto.getLmFontColor() + ";";
		} else {
			return "";
		}
	}
	public String getgoodsGroupNameStyle() {
		return getgoodsGroupFontColor();
	}
}
