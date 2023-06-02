/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CourseTicketsDetailsDto;
import jp.co.groony.hm.dto.CourseTicketsDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 販売済コースチケット登録
 * @author ikemoto
 *
 */
public class Hmma02478Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 選択したチケットの商品ID
	 */
	@PageScope
	@Required( messageId="Eapp1257", target="doInsert")
	public String ticketGoodsId;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 有効期限
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd", target="doInsert")
	public Timestamp limitDate;

	/**
	 * チケットID
	 */
	@PageScope
	@Length(maximum=100, target="doInsert")
	public String ticketsNoRemarks;

	/**
	 * チケット名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 合計施術時間
	 */
	@PageScope
	public Timestamp totalWorkingMins;

	/**
	 * 合計利用金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer totalAvailablePrice;

	/**
	 * 顧客CD
	 */
	@PageScope
	@Required( messageId="Eapp1258", target="doInsert")
	public String kokyakuCd;

	/**
	 * 顧客
	 */
	@PageScope
	public String kyaName;

	/**
	 * 会員番号
	 */
	@PageScope
	public String kaiinNo;

	/**
	 * 公開会員番号
	 */
	@PageScope
	public String publicKaiinNo;

	/**
	 * 販売済コースチケット明細
	 */
	@PageScope
	public List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsItems;
	@PageScope
	public int salesCourseTicketsDetailsIndex;

	/**
	 * 回数
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer salesRoundNo;

	/**
	 * 施術名称
	 */
	@PageScope
	public String ctdName;

	/**
	 * 施術時間
	 */
	@PageScope
	public Timestamp workingMins;

	/**
	 * 金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer availablePrice;

	/**
	 * 利用済み区分
	 */
	@PageScope
	public String usedKbn;
	/**
	 * 利用日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp usedDate;
	/**
	 * 商品グループ
	 */
	@PageScope
	public String goodsGroup;

	/**
	 * チケット利用可能日数
	 */
	@PageScope
	public Integer limitDays;

	/**
	 * 購入店舗リスト
	 */
	@PageScope
	public List<FormListDto> officeCdItems;

	/**
	 * 購入店舗
	 */
	@SubapplicationScope
	@Required( messageId="Eapp1309", target="doInsert")
	public Integer officeCd;

	/**
	 * 担当者リスト
	 */
	@PageScope
	public List<FormListDto> tantouIdItems;
	/**
	 * 担当者
	 */
	@SubapplicationScope
	public String tantouId;
	/**
	 * 担当者ラベル
	 */
	@PageScope
	public String tantouIdLabel;

	/**
	 * 契約日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd", target="doInsert")
	public Timestamp regDate;

	/**
	 * 実日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd", target="doInsert")
	public Timestamp actualDate;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02478Logic hmma02478Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02400";


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.blnInitFlg = true;

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if(!this.isTenpo()){

			throw new SRuntimeException("Wapp0015");
		}

    	//購入店舗リスト
    	officeCdItems = hmma02478Logic.getOfficeList(this.hansokuUserDto.getCompanyCd());

		//担当者リスト
    	tantouIdItems = hmma02478Logic.getTantouList(this.hansokuUserDto.getCompanyCd());

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();


		if(this.isTenpo()){

		}

		return null;
	}

	/**
	 * 商品の選択後に実行
	 * @return
	 */
	public Class<?> doSelectGoods() {

		if (GrStr.isBlank(ticketGoodsId)) {

			return null;
		}

		//商品の取得
		GoodsDto goodsDto = hmma02478Logic.getGoodsIdDto(getHansokuUserDto().getCompanyCd(), ticketGoodsId);

		//コースチケットの取得
		CourseTicketsDto courseTicketsDto = hmma02478Logic.getCourseTicketsDto(getHansokuUserDto().getCompanyCd(), ticketGoodsId);

		//コースチケット明細の取得
		List<CourseTicketsDetailsDto> courseTicketsDetailsDtoList = hmma02478Logic.getCourseTicketsDetailsDtoList(getHansokuUserDto().getCompanyCd(), ticketGoodsId);

    	//チケット名
    	goodsName = goodsDto.getGdsGoodsName();
    	//商品グループ
    	goodsGroup = goodsDto.getGdsGoodsGroup();

    	//合計施術時間
    	totalWorkingMins = courseTicketsDto.getTotalWorkingMins();
    	//合計利用金額
    	totalAvailablePrice = courseTicketsDto.getTotalAvailablePrice();

    	//チケット利用可能日数
    	limitDays = courseTicketsDto.getLimitDays();

    	//明細
    	salesCourseTicketsDetailsItems.clear();
    	for (CourseTicketsDetailsDto courseTicketsDetailsDto : courseTicketsDetailsDtoList) {
			SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = new SalesCourseTicketsDetailsDto();

			salesCourseTicketsDetailsDto.setCompanyCd(courseTicketsDetailsDto.getCompanyCd());
			//回数
			salesCourseTicketsDetailsDto.setSalesRoundNo(courseTicketsDetailsDto.getRoundNo());
			//商品ID
			salesCourseTicketsDetailsDto.setGoodsId(courseTicketsDetailsDto.getGoodsId());
			//販売時施術名称
			salesCourseTicketsDetailsDto.setCtdName(courseTicketsDetailsDto.getCtdName());
			//販売時施術時間
			salesCourseTicketsDetailsDto.setWorkingMins(courseTicketsDetailsDto.getWorkingMins());
			//販売時利用金額
			salesCourseTicketsDetailsDto.setAvailablePrice(courseTicketsDetailsDto.getAvailablePrice());
			//利用済み区分
			salesCourseTicketsDetailsDto.setUsedKbn("0");
			//販売時最低施術間隔（日数）
			salesCourseTicketsDetailsDto.setMedicalIntervalDays(courseTicketsDetailsDto.getMedicalIntervalDays());

    		salesCourseTicketsDetailsItems.add(salesCourseTicketsDetailsDto);
		}

		return null;
	}

	/**
	 * 登録
	 * @return
	 * @throws ParseException 
	 */
	public Class<?> doInsert() throws ParseException {

		//実日-本日
		Timestamp actualToDay = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "HOUR");
		//本日
		Timestamp today = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "HOUR");

		//契約日が未入力の場合で有効期限が過去日（有効期限＜本日）
		if(this.regDate == null && this.limitDate != null && GrDate.compareToTimestamp(this.limitDate, today) < 0 ){
			throw new SRuntimeException("Wapp1254");
		}

		//契約日（未入力時は本日）
		Timestamp regDateTemp = this.regDate;
		if(regDateTemp == null)regDateTemp = today;

		//実日（未入力時は本日）
		Timestamp actDateTemp = this.actualDate;
		if(actDateTemp == null)actDateTemp = actualToDay;

		//有効期限が入力されている場合で有効期限が契約日前（有効期限＜契約日）
		if(this.limitDate != null && GrDate.compareToTimestamp(this.limitDate, regDateTemp) < 0){
			throw new SRuntimeException("Wapp1255");
		}

		//使用済みチケットの使用日が未入力
		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.salesCourseTicketsDetailsItems) {
			if ("1".equals(salesCourseTicketsDetailsDto.getUsedKbn()) && salesCourseTicketsDetailsDto.getUsedDate() == null) {
				throw new SRuntimeException("Wapp1320");
			}
		}

		//チケットIDの重複チェック
    	hmma02478Logic.checkTicketId(getHansokuUserDto().getCompanyCd(), ticketsNoRemarks);

		//コースチケットの登録
		hmma02478Logic.insertSalesCourseTickets(this);

		return Hmma02474Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class doBack() {

		return Hmma02474Page.class;
	}

	/**
	 * 商品インポートボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma02404Disabled() {

		//権限チェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02404")){
			return true;
		}
		return false;
	}

	/**
	 * 商品エクスポートのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma02405Disabled() {

		//権限チェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02405")){
			return true;
		}
		return false;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * チケット利用のオンクリックイベント
	 * @return
	 */
	public String getusedKbnLnkOnclick() {

		return 	"changeUsedKbn(" + this.salesCourseTicketsDetailsIndex + ")";

	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getdetailsrowStyleClass() {

		return (salesCourseTicketsDetailsIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;

	}

	/**
	 * チケット利用の画像
	 * @return
	 */
	public boolean isTickestUsed() {

		//チケット利用済み
		if (isUsedTicket()) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 行単位の識別子
	 *
	 * @return
	 */
	public String getdetailsrowName() {

		return "detailsrow:" + salesCourseTicketsDetailsIndex;

	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ								*/
/*----------------------------------------------*/

	/**
	 * インポートボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoHmma02404LinkClass() {

		if (this.getDoHmma02404Disabled()) {
			return "btn btn_10c_disabled mr2 fleft";
		} else {
			return "btn btn_10c mr2 fleft";
		}
	}

	/**
	 * エクスポートボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoHmma02405LinkClass() {

		if (this.getDoHmma02405Disabled()) {
			return "btn btn_10c_disabled fleft ie6hackFloat";
		} else {
			return "btn btn_10c fleft ie6hackFloat";
		}
	}

	/**
	 * 合計施術時間の表示
	 *
	 * @return
	 */
	public int getTotalWorkingMinsDsp() {

		return GrDate.TimestampToMinute(totalWorkingMins);
	}

	/**
	 * 施術時間の表示
	 *
	 * @return
	 */
	public int getworkingMinsDsp() {

		return GrDate.TimestampToMinute(this.salesCourseTicketsDetailsItems.get(this.salesCourseTicketsDetailsIndex).getWorkingMins());
	}

	/**
	 * チケットが利用済みか否か
	 * @return
	 */
	public boolean isUsedTicket() {

		if ("1".equals(this.salesCourseTicketsDetailsItems.get(this.salesCourseTicketsDetailsIndex).getUsedKbn())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 施術名称の有無
	 * @return
	 */
	public boolean isExistsCtdName() {

		if (this.salesCourseTicketsDetailsItems.get(this.salesCourseTicketsDetailsIndex).getCtdName() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * チケットの選択有無
	 *
	 * @return
	 */
	public boolean isExistsGoodsId() {

		if (GrStr.isBlank(ticketGoodsId)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 顧客の選択有無
	 *
	 * @return
	 */
	public boolean isExistsKokyaku() {

		if (GrStr.isBlank(kaiinNo)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 顧客名の表示
	 * @return
	 */
	public String getkokyakuDspStyle() {

		if (isExistsKokyaku()) {
			return "display:block;";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 顧客が無い場合の表示
	 * @return
	 */
	public String getnoKokyakuDspStyle() {

		if (isExistsKokyaku()) {
			return "display:none;";
		} else {
			return "display:block;";
		}
	}

}

