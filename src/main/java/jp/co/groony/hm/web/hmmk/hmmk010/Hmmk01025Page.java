/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.sql.Timestamp;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;

/**
 * ご予約 サービスグループ選択 ページクラス
 *
 * @author nishiki
 *
 */
public class Hmmk01025Page extends Hmmk010Page {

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
	//↑////////OMGカスタマイズ用追加//////////////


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
	public transient Hmmk01025Logic hmmk01025Logic;
	public transient Hmmk01026Logic hmmk01026Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		// コースチケット
		if (this.ticketsSelectedFlg || this.monthlyMembershipFeePaymentSelectedFlg) {
			// 選択されたサービス(商品)
			this.serviceItems = this.hmmk01025Logic.getServiceItemListTickets(this.rsvCourseTicketItems, this.rsvMonthlyMembershipFeePaymentItems);
			// 選択されたサービスに要する時間
			this.serviceTotalTimeTickets = this.hmmk01025Logic.getServiceTotalTimeTickets(this.rsvCourseTicketItems);
			// total time for Monthly Membership
			this.serviceTotalTimeMMTickets = this.hmmk01025Logic.getServiceTotalTimeTickets(this.rsvMonthlyMembershipFeePaymentItems);
		} else {
			// 選択されたサービス(商品)
			this.serviceItems = this.hmmk01025Logic.getServiceItemListUndecidedTickets();
			// 選択されたサービスに要する時間
			this.serviceTotalTimeTickets = this.hmmk01025Logic.getServiceTotalTimeUndecidedTickets();
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		this.JudgmentCustomizeCompany();

		this.addUrlParam();


		if (null == this.checkGoodsGroupItems ||
				null == this.chkboxOfficeCd
			|| this.officeCd.intValue() != this.chkboxOfficeCd.intValue()) // 店舗変更された場合のチェック
		{
			this.chkboxOfficeCd = this.officeCd.intValue();
			this.checkGoodsGroupItems = this.hmmk01025Logic.getGoodsGroupNameList(this.kokyakuLoginDto.getCompanyCd(), this.officeCd);
		}

		return null;
	}

	Timestamp a;

	/**
	 * 「ご予約 商品の選択」画面遷移
	 * @return
	 */
	public Class<?> doHmmk01026() {

		boolean noSelectFlg = true;
		// 未選択確認
		for(SelectBoxDto sbxDto :checkGoodsGroupItems){
			if(sbxDto.checked){
				noSelectFlg = false;
				break;
			}
		}

		if(!this.ticketsSelectedFlg &&  !this.monthlyMembershipFeePaymentSelectedFlg && noSelectFlg){
				// 未選択エラー
				FacesMessageUtil.addWarnMessage("Eapp4110");
				return null;
		}
//		// 「未定」はOMG版では使用しない
//		if(noSelectFlg){
//			// 選択されたサービス(商品) 未定
//			this.serviceItems = this.hmmk01026Logic.getServiceItemListUndecided();
//
//			// 選択されたサービスに要する時間 未定
//			this.serviceTotalTime = this.hmmk01026Logic.getServiceTotalTimeUndecided();
//
//			// 選択されたサービスの合計金額
//			this.serviceTotalPrice = 0;
//
//			if(null != this.copyGoodsGroupDtoItems){
//				this.rsvGoodsGroupDtoItems = hmmk01026Logic.getRsvGoodsGroupDtoCopy(this.copyGoodsGroupDtoItems);
//			}
//
//			// 「未定」グループデータ作成
//			RsvGoodsGroupDto undecidedGrpDto = new RsvGoodsGroupDto();
//			undecidedGrpDto.setCompanyCd(this.kokyakuLoginDto.getCompanyCd());
//			undecidedGrpDto.setGoodsGroup(null);
//			undecidedGrpDto.setGoodsGroupName(Hmmk010Logic.UNDECIDED_NAME);
//			undecidedGrpDto.setDspOrder(null);
//			// 「未定」作業時間
//			Calendar cal = Calendar.getInstance();
//			cal.clear();
//			cal.add(Calendar.HOUR_OF_DAY, Hmmk010Logic.UNDECIDED_TIME);	// 作業時間は1時間
//			Timestamp undecidedTimestamp = new Timestamp(cal.getTimeInMillis());
//			undecidedGrpDto.setWorkingHours(undecidedTimestamp);
//			// 「未定」商品データ作成
//			List<RsvGoodsDto> rsvGoodsDtoList = new ArrayList<RsvGoodsDto>();
//			RsvGoodsDto undecidedGdsDto = new RsvGoodsDto();
//			undecidedGdsDto.setGoodsId(null);
//			undecidedGdsDto.setGoodsName(Hmmk010Logic.UNDECIDED_NAME);
//			undecidedGdsDto.setWorkingHours(undecidedTimestamp);
//			undecidedGdsDto.setGoodsCheck(false);
//			undecidedGdsDto.setGoodsPrice(0); //料金
//			rsvGoodsDtoList.add(undecidedGdsDto);
//			undecidedGrpDto.setRsvGoodsDtoItems(rsvGoodsDtoList);
//			this.rsvGoodsGroupDtoItems = new ArrayList<RsvGoodsGroupDto>();
//			this.rsvGoodsGroupDtoItems.add(undecidedGrpDto);
//
//
//			return Hmmk01015Page.class;
//		}
		return Hmmk01026Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMK_LAYOUT_HTML;
	}
}
