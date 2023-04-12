/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約サービス選択画面
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * PC用会員ページ － 予約オプション選択画面
 * OMGカスタマイズ
 * @author nishiki
 *
 */
public class Hmml01007Page extends Hmml010Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 予約商品グループ単位のオプション商品リスト
	 * ※商品選択時ステータス記憶用
	 */

	/**
	 * サービス(商品グループ) Index
	 */
	@PageScope
	public Integer goodsGroupIndex;		// Teedaが使用する変数

	/**
	 * 商品グループ
	 */
	@PageScope
	public String goodsGroup;			// Teedaが使用する変数

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;		// Teedaが使用する変数

//	/**
//	 * 商品グループチェック
//	 */
	@PageScope
	public Boolean goodsGroupCheck;		// Teedaが使用する変数

	/**
	 * 作業時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp workingHours;		// Teedaが使用する変数

	/**
	 * 商品説明文
	 */
	@PageScope
	public String gdsSdGoodsText;		// Teedaが使用する変数


	/**
	 * 予約商品グループ単位リスト
	 */
	@PageScope
	public List<RsvGoodsDto> rsvGoodsDtoItems;
	@PageScope
	public RsvGoodsGroupDto rsvGoodsGroupDto;	// Teedaが設定
	@PageScope
	public RsvGoodsDto rsvGoodsDto;	// Teedaが設定
	@PageScope
	public String goodsName;	// Teedaが設定
	@PageScope
	public int goodsPrice;	// Teedaが設定
	@PageScope
	public String goodsId;	// Teedaが設定


	/**
	 * サービス(商品グループ) Index
	 */
	@PageScope
	public Integer rsvGoodsGroupDtoIndex;		// Teedaが使用する変数

	@PageScope
	public Integer optGoodsGroupDtoIndex;		// Teedaが使用する変数

	/**
	 * 商品グループ
	 */
	@PageScope
	public String rsvGoodsGroup;			// Teedaが使用する変数

	/**
	 * サービス(商品) Index
	 */
	@PageScope
	public Integer rsvGoodsDtoIndex;		// Teedaが使用する変数

	/**
	 * 商品チェック
	 */
	@PageScope
	public Boolean goodsCheck;		// Teedaが使用する変数


	/**
	 * 通常商品のみの施術トータル時間
	 */
	@PageScope
	public int rsvTime;		// Teedaが使用する変数

	/**
	 * 通常商品のみの施術トータル料金
	 */
	@PageScope
	public int rsvPrice;		// Teedaが使用する変数


	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/



	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml01007Logic hmml01007Logic;
	public transient Hmml01001Logic hmml01001Logic;

	/**
	 * 会社Dao
	 */
	public transient CompanyDao companyDao;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {
		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		if(null == this.sCompanyCd || null == this.sOfficeCd || null == this.rsvGoodsGroupDtoItems) {
			return Hmml01000Page.class;
		}


		// PC LiveMembers画面デザインを変更する会社コード取得
		Integer customizeCompanyCd = null;
		try {
			customizeCompanyCd = this.hmProp.rPropInt(HmmlPage.HMML_CUSTOMIZE_COMPANY_PROPKEY);
		} catch(Exception e) {
			customizeCompanyCd = null;
		}
		if(null != customizeCompanyCd && customizeCompanyCd.equals(this.sCompanyCd)) {
			this.customizeCompany = true;	// デザイン変更対応
		} else {
			this.customizeCompany = false;	// デザイン変更なし
		}

		if(null == this.sCompanyCd || null == this.sOfficeCd) {
			// Login Intercepter から遷移した場合は session情報が設定されている
			this.sCompanyCd = (Integer)this.session.getAttribute(SESSION_COMPANY_CD_NAME);
			this.sOfficeCd = (Integer)this.session.getAttribute(SESSION_OFFICE_CD_NAME);
			// session から 会社コード、オフィスコード削除
			this.session.removeAttribute(SESSION_COMPANY_CD_NAME);
			this.session.removeAttribute(SESSION_OFFICE_CD_NAME);

			if(null == this.sCompanyCd || null == this.sOfficeCd) {
				// URLが正しくありません。
				FacesMessageUtil.addErrorMessage("Eapp5001");
				return null;
			}
		}
		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> prerender() {
		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		if(null == this.sCompanyCd || null == this.sOfficeCd) {
			// URLが正しくありません。
			FacesMessageUtil.addErrorMessage("Eapp5001");
			return null;
		}

		if(true != this.sCompanyCd.equals(this.hmmlDataDto.getCompanyCd())) {
			// 会社コードが異なる場合
			return Hmml01000Page.class;
		}

		this.hasMessages = FacesMessageUtil.hasMessages();

		// 通常商品のトータル時間を格納
		//this.rsvGoodsGroupDtoItems = null;
		Calendar cal = hmml01001Logic.getServiceTotalTime(null, null, this.copyGoodsGroupDtoItems);
		this.rsvTime = 60 * cal.get(Calendar.HOUR) + cal.get(Calendar.MINUTE);

		// 通常商品の料金を格納
		// this.rsvGoodsGroupDtoItems = null;
		this.rsvPrice = hmml01001Logic.getServiceTotalPrice(this.sCompanyCd, this.sOfficeCd, this.copyGoodsGroupDtoItems);

		// HMML共通データ設定
		this.hmmlDataDto.setDisplayReservation(false);	// レイアウト予約 非表示
		this.hmmlDataDto.setGoodsGroupList(null);		// 商品グループリスト
		this.hmmlDataDto.setGoodsNameList(null);		// 商品グループ or 商品名称リスト
		this.hmmlDataDto.setGoodsIdList(null);			// 商品ID
		this.hmmlDataDto.setRsvStaffName(null);			// 担当スタッフ名
		this.hmmlDataDto.setRsvStaffImagePath(null);	// 担当スタッフ画像
		// 予約日付 時間設定
		this.hmmlDataDto.setRsvYy(null);
		this.hmmlDataDto.setRsvMm(null);
		this.hmmlDataDto.setRsvDd(null);
		this.hmmlDataDto.setRsvWeekDay(null);
		this.hmmlDataDto.setRsvStart(null);
		this.hmmlDataDto.setRsvEnd(null);

		return null;
	}


	/**
	 * 予約サービス選択画面遷移
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01000() {

		return Hmml01000Page.class;
	}

	/**
	 * 予約担当選択画面遷移
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01001() {

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		List<RsvGoodsGroupDto>  tmpList = new ArrayList<RsvGoodsGroupDto>();
		tmpList.addAll(this.copyGoodsGroupDtoItems);
		tmpList.addAll(this.optGoodsGroupDtoItems);
		this.rsvGoodsGroupDtoItems = tmpList;

		return Hmml01001Page.class;
	}

	/**
	 * 予約タイムテーブル07の予約ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getAncIdName(){
		return "service" + this.goodsGroupIndex.toString();
	}

	/**
	 * 作業時間を分単位で取得
	 * @return 分
	 */
	public String getWorkingMm() {
		return "0";
	}

	/**
	 * 予約タイムテーブル07の予約ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getAnchorIdName(){
		return "svc" + String.format("%1$05d", this.optGoodsGroupDtoIndex) + String.format("%1$05d", this.rsvGoodsDtoIndex);
	}

	/**
	 * 作業時間を分単位で取得
	 * @return 分
	 */
	public String getWorkingMinutes() {
		// オプション分の取得
		RsvGoodsGroupDto rsvGdsGroupDto = this.optGoodsGroupDtoItems.get(this.optGoodsGroupDtoIndex);
		List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
		RsvGoodsDto rsvGdsDto = rsvGdsDtoItems.get(this.rsvGoodsDtoIndex);
		Integer hh = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "HH"));
		Integer mm = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "mm"));
		Integer minutes = (hh * 60) + mm;
		return minutes.toString();
	}


	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}

}
