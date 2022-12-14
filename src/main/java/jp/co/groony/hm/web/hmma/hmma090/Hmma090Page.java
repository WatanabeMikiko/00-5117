/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;



import java.io.IOException;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.List;

import org.apache.commons.lang.ArrayUtils;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ShiftPatternTransitionDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.ShiftPatternLogic;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.web.hmma.hmma017.Hmma017B1Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * マスタメンテ機能　スーパークラス
 * @author shirokawa
 *
 */
public abstract class Hmma090Page extends HmmaPage{

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 所属グループ名
	 */
	@SubapplicationScope
	public String syozokuTenpoGroupName;

	/**
	 * ユーザグループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum09044;
	/**
	 * ユーザグループ一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType09044;
	/**
	 * ユーザグループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit09044;

	/**
	 * ユーザグループ一覧画面のユーザ一覧リスト
	 */
	@SubapplicationScope
	public List<HansokuUserDto> haUserItems;

	/**
	 * 権限店舗グループ区分
	 */
	@PageScope
	public String kengenTenpoGroupKbn;

	/**
	 * 選択店舗グループ名
	 */
	@PageScope
	public String selectTenpoGroupName;

	/**
	 * 検索条件店舗グループコード　
	 */
	@SubapplicationScope
	@Required
	public String tenpoGroup;

	/**
	 * 調査範囲
	 */
	@SubapplicationScope
	public String rfMonthly;

	/**
	 * 調査範囲表示用
	 */
	@SubapplicationScope
	public String rfMonthlyDisp;

	/**
	 * 検索条件店舗グループコード
	 */
	@SubapplicationScope
	@Required
	public String schTenpoGroup;

	/**
	 * 検索条件項目（店舗グループリスト）
	 */
	@PageScope
	public List<FormListDto> schTenpoGroupItems;

	/**
	 * 戻るボタン表示フラグ
	 * @author shimajiri;2010/12/10
	 */
	@SubapplicationScope
	public boolean isbackBtnFlg;

	/**
	 * 選択店舗（オフィスコード）（営業設定からの引き継ぎ用）
	 */
	@SubapplicationScope
	public Integer selectOffice;

	/**
	 * 有効機能
	 */
	@PageScope
	public String[] appFunctionCds;

	/**
	 * 定数 定休日ラジオボタン 選択無し
	 */
	public static final String TEIKYU_RADIO_NONE = "0";

	/**
	 * 定数 定休日ラジオボタン 毎週
	 */
	public static final String TEIKYU_RADIO_WEEKLY = "1";

	/**
	 * 定数 定休日ラジオボタン 特定曜日
	 */
	public static final String TEIKYU_RADIO_SPECIFICATION = "2";

	/**
	 * 遷移元 担当者表示順 店舗選択フラグ
	 */
	@SubapplicationScope
	public boolean prevHmma09083Flg = false;

	/*----------------------------------------------*/
	/* LiveMembers 設定権限							*/
	/*----------------------------------------------*/

	/**
	 * 権限(基本設定 閲覧)
	 */
	@PageScope
	public boolean kihonBtnFlg;

	/**
	 * 権限(店舗情報設定 閲覧)
	 */
	@PageScope
	public boolean tenpoBtnFlg;

	/**
	 * 権限(会員募集設定 閲覧)
	 */
	@PageScope
	public boolean kaiinBtnFlg;

	/**
	 * 権限(座席数設定 閲覧)
	 */
	@PageScope
	public boolean zasekiBtnFlg;

	/**
	 * 権限(お知らせ管理 閲覧)
	 */
	@PageScope
	public boolean oshiraseBtnFlg;

	/**
	 * 権限(バナー設定 閲覧)
	 */
	@PageScope
	public boolean banerBtnFlg;

	/**
	 * 権限(テキスト設定 閲覧)
	 */
	@PageScope
	public boolean textBtnFlg;

	/**
	 * 権限(予約メール事前通知日数初期値 閲覧)
	 */
	@PageScope
	public boolean jizenMailBtnFlg;

	/**
	 * 権限(会員ランクマスタ 閲覧)
	 */
	@PageScope
	public boolean memberRankBtnFlg;

	/**
	 * 権限(トラッキング 閲覧)
	 */
	@PageScope
	public boolean trackingBtnFlg;

	/**
	 * 権限(新規予約フォーム 閲覧)
	 */
	@PageScope
	public boolean newReservationFormBtnFlg;

	/**
	 * 権限(デジタル診察券 閲覧)
	 */
	@PageScope
	public boolean patientRegistrationCardBtnFlg;

	/**
	 * LiveMembers関連設定からの遷移
	 */
	@SubapplicationScope
	public boolean lmSetting;

	/**
	 * 新規予約フォーム有効
	 */
	@SubapplicationScope
	public boolean newReservationFormFlg;
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * シフト共通ロジック
	 */
	public transient ShiftPatternLogic shiftPatternLogic;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * メンテナンス画面の引継項目
	 */
	public static final String TAKE_OVER_PROPERTIES_09000 =
		"officeCd,ofName,year,month,targetStaffNames,prevHmma09083Flg";

/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/

	/**
	 *　店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 店舗グループ初期処理
	 * groupFlg:true=グループ単位　false=単独店舗単位
	 */
	protected void initTenpoGroup(boolean groupFlg){

		//店舗グループリスト取得
		List<TenpoGroupDto> tenpoGroupItems =
			this.tenpoGroupLogic.getTenpoGroup(
					this.getHansokuUserDto().getCompanyCd(),	//会社コード
					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
					groupFlg,										//所属権限グループ表示
					groupFlg, 										//権限内店舗グループ表示
					true);										//権限内単独店舗表示

		//リストが存在しなかった場合NULLを設定してリターン
		if(tenpoGroupItems.size() == 0){
			this.schTenpoGroup = null;
			this.selectTenpoGroupName = null;
			this.kengenTenpoGroupKbn = null;
			return;
		}

		//権限店舗グループ区分セット
		this.kengenTenpoGroupKbn = this.tenpoGroupLogic.kengenTnpoGroupDto.getTenpoGroupKbn();

		//初期店舗グループセット
		TenpoGroupDto selTenpoGroupDto = null;
		if( GrStr.isBlank(this.schTenpoGroup)  ){
			//選択店舗グループがNULLの場合、リストの先頭を設定
			selTenpoGroupDto = tenpoGroupItems.get(0);
		}else{
			//選択店舗グループが設定済みの場合、リスト内に選択店舗グループがあるか検索
			for(TenpoGroupDto tenpoGroupDto : tenpoGroupItems){
				if(this.schTenpoGroup.equals(tenpoGroupDto.getTenpoGroupNo().toString())){
					//リスト内に選択店舗グループがある場合、その店舗を設定
					selTenpoGroupDto = tenpoGroupDto;
					break;
				}
			}
			//リスト内に選択店舗グループがない場合、その店舗グループは選択できないため、リストの先頭を設定
			if(selTenpoGroupDto == null)selTenpoGroupDto = tenpoGroupItems.get(0);
		}

		//選択店舗グループNO設定
		this.schTenpoGroup = selTenpoGroupDto.getTenpoGroupNo().toString();

		//選択店舗グループ名設定
		this.selectTenpoGroupName = selTenpoGroupDto.getTenpoGroupName();

		//選択店舗グループ区分設定
		//this.selectTenpoGroupKbn = selTenpoGroupDto.getTenpoGroupKbn();

	}

	/**
	 * インポート／エクスポート進捗状況取得
	 * ※Ajax関数
	 * @throws IOException
	 */
	public ShiftPatternTransitionDto ajaxGetProgress() throws IOException{

		ShiftPatternTransitionDto dto = this.shiftPatternLogic.selShiftPatternTransition(this.getHansokuUserDto().getCompanyCd());

		return dto;
	}

//	/**
//	 * 店舗グループ処理
//	 */
//	protected void tenpoGroup(){
//		//店舗グループリスト取得
//		this.schTenpoGroupItems =
//			this.tenpoGroupLogic.getTenpoGroupLis(
//					this.getHansokuUserDto().getCompanyCd(),	//会社コード
//					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
//					false,										//所属権限グループ表示
//					false, 										//権限内店舗グループ表示
//					true);										//権限内単独店舗表示
//		//店舗グループ初期値セット(リスト存在する場合)
//		if( GrStr.isBlank(this.schTenpoGroup) && this.schTenpoGroupItems.size() >= 1 )
//			this.schTenpoGroup = this.schTenpoGroupItems.get(0).getValue();
//		//選択店舗グループ名取得
//		if( !GrStr.isBlank(this.schTenpoGroup) )
//			this.selectTenpoGroupName =
//				this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();
//		//権限店舗グループ区分セット
//		if( this.schTenpoGroupItems.size() >= 1 )
//			this.kengenTenpoGroupKbn = this.tenpoGroupLogic.kengenTnpoGroupDto.getTenpoGroupKbn();
//	}
//
//	/**
//	 * 店舗グループ処理（グループ単位）
//	 */
//	protected void tenpoGroupGroup(){
//		//店舗グループリスト取得
//		this.schTenpoGroupItems =
//			this.tenpoGroupLogic.getTenpoGroupLis(
//					this.getHansokuUserDto().getCompanyCd(),	//会社コード
//					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
//					true,										//所属権限グループ表示
//					true, 										//権限内店舗グループ表示
//					true);										//権限内単独店舗表示
//		//店舗グループ初期値セット(リスト存在する場合)
//		if( GrStr.isBlank(this.schTenpoGroup) && this.schTenpoGroupItems.size() >= 1 )
//			this.schTenpoGroup = this.schTenpoGroupItems.get(0).getValue();
//		//選択店舗グループ名取得
//		if( !GrStr.isBlank(this.schTenpoGroup) )
//			this.selectTenpoGroupName =
//				this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();
//		//権限店舗グループ区分セット
//		if( this.schTenpoGroupItems.size() >= 1 )
//			this.kengenTenpoGroupKbn = this.tenpoGroupLogic.kengenTnpoGroupDto.getTenpoGroupKbn();
//	}

	/**
	 * マスタメンテTOP画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma09000() {
		this.lmSetting = false;

		//マスタメンテTOP画面に遷移
		return Hmma09000Page.class;
	}

//	/**
//	 * 商品グループメンテ画面遷移
//	 * @return
//	 */
//	public Class doHmma09020() {
//
//		return Hmma02420Page.class;
//	}
//
//	/**
//	 * 原材料グループメンテ画面遷移
//	 * @return
//	 */
//	public Class doHmma09021() {
//
//		return Hmma02421Page.class;
//	}

//	/**
//	 * 原材料名メンテ画面遷移
//	 * @return
//	 */
//	public Class doHmma09022() {
//
//		return Hmma02422Page.class;
//	}

	/**
	 * RＦ値メンテ画面遷移
	 * @return
	 */
	public Class<?> doHmma09031() {

		return Hmma09031Page.class;
	}
	/**
	 * 座席数メンテ画面遷移
	 * @return
	 */
	public Class<?> doHmma09032() {

		return Hmma09032Page.class;
	}

	/**
	 * 営業メンテ画面遷移（営業時間・休日設定）
	 * @return
	 */
	public Class<?> doHmma09033() {

		return Hmma09033Page.class;
	}
	/**
	 * 座席数メンテ画面遷移
	 * @return
	 */
	public Class<?> doHmma09035() {

		return Hmma09035Page.class;
	}

	/**
	 * 消費税の扱いメンテ画面遷移
	 * @return
	 */
	public Class<?> doHmma090A8() {

		return Hmma090A8Page.class;
	}

	/**
	 * 消費税率メンテ画面遷移
	 * @return
	 */
	public Class<?> doHmma09040() {

		return Hmma09040Page.class;
	}

	/**
	 * 商品個別消費税率メンテ画面遷移
	 * @return
	 */
	public Class<?> doHmma090A6() {

		return Hmma090A6Page.class;
	}

	/**
	 * 来店動機メンテ画面遷移
	 * @return
	 */
	public Class<?> doHmma09041() {

		return Hmma09041Page.class;
	}

	/**
	 * 来店動機グループメンテ画面遷移
	 * @return
	 */
	public Class<?> doHmma090E1() {

		return Hmma090E1Page.class;
	}

	/**
	 * 特定割引名目メンテ画面遷移
	 * @return
	 */
	public Class<?> doHmma09094() {

		return Hmma09094Page.class;
	}

	/**
	 * 割引メンテ画面遷移
	 * @return
	 */
	public Class<?> doHmma09102() {

		return Hmma09102Page.class;
	}

	/**
	 * 社販メンテ画面遷移
	 * @return
	 */
	public Class<?> doHmma09095() {

		return Hmma09095Page.class;
	}

	/**
	 * チケットID入力メンテ画面遷移
	 * @return
	 */
	public Class<?> doHmma09096() {

		return Hmma09096Page.class;
	}

	/**
	 * 電子マネー・クレジットカード種類メンテ画面遷移
	 * @return
	 */
	public Class<?> doHmma09097() {

		return Hmma09097Page.class;
	}

	/**
	 * 商品券種類メンテ画面遷移
	 * @return
	 */
	public Class<?> doHmma09100() {

		return Hmma09100Page.class;
	}

	/**
	 * 職種メンテ画面遷移
	 * @return
	 */
	public Class<?> doHmma09098() {

		return Hmma09098Page.class;
	}

	/**
	 * ポイントメンテ画面遷移
	 * @return
	 */
	public Class<?> doHmma09043() {

		return Hmma09043Page.class;
	}

	/**
	 * 店舗グループ一覧画面遷移
	 * @return
	 */
	public Class<?> doHmma09044() {

		return Hmma09044Page.class;
	}

	/**
	 * レシート表示メンテ画面遷移
	 * @return
	 */
	public Class<?> doHmma09045() {

		return Hmma09045Page.class;
	}

	/**
	 * 担当者切り替え表示メンテ画面遷移
	 * @return
	 */
	public Class<?> doHmma09048() {

		return Hmma09048Page.class;
	}

	/**
	 * 会員募集設定画面遷移
	 * @return
	 */
	@TakeOver(type = TakeOverType.EXCLUDE, properties = "mcCouponMastNoSelected")
	public Class<?> doHmma09049() {
		this.lmSetting = true;

		return Hmma09049Page.class;
	}

	/**
	 * 年度設定画面遷移
	 * @return
	 */
	public Class<?> doHmma09051() {

		return Hmma09051Page.class;
	}

	/**
	 * 単価係数設定画面遷移
	 * @return
	 */
	public Class<?> doHmma09037() {

		return Hmma09037Page.class;
	}

	/**
	 * 端末設定画面遷移
	 * @author shimajiri;2010/12/03
	 * @return
	 */
	public Class<?> doHmma09060() {

		return Hmma09060Page.class;
	}

//	/**
//	 * 商品工程設定画面 遷移
//	 * @return
//	 */
//	public Class<?> doHmma090A3() {
//
//		return Hmma090A3Page.class;
//	}

	/**
	 * レシート発行画面 遷移
	 * @author T.Ohuchi 2014/05/06 ADD
	 * @return
	 */
	public Class<?> doHmma090B1() {

		return Hmma090B1Page.class;
	}

	/**
	 * 担当者休日設定画面遷移
	 * @return
	 */
	public Class<?> doHmma09081() {

		return Hmma09081Page.class;
	}

	/**
	 * 担当者表示順指定画面遷移
	 * @return
	 */
	public Class<?> doHmma09083() {

		return Hmma09083Page.class;
	}

	/**
	 * 金券おつり設定画面遷移
	 * @return
	 */
	public Class<?> doHmma09020() {

		return Hmma09020Page.class;
	}

	/**
	 * 決済代行会社設定画面遷移
	 * @return
	 */
	public Class<?> doHmma09070() {

		return Hmma09070Page.class;
	}

	/**
	 * 決済手数料設定画面遷移
	 * @return
	 */
	public Class<?> doHmma09071() {

		return Hmma09071Page.class;
	}

	/**
	 * 送料設定画面遷移
	 * @return
	 */
	public Class<?> doHmma09074() {

		return Hmma09074Page.class;
	}

	/**
	 * メール通知
	 * @return
	 */
	public Class<?> doHmma09062() {

		return Hmma09062Page.class;
	}

	/**
	 * 自動送信メール内容
	 * @return
	 */
	public Class<?> doHmma09063() {

		return Hmma09063Page.class;
	}

	/**
	 * 仕入先一覧
	 * @return
	 */
	public Class<?> doHmma09090() {
		return Hmma09090Page.class;
	}

	/**
	 * カード消込設定
	 * @return
	 */
	public Class<?> doHmma090A0() {
		return Hmma090A0Page.class;
	}

	/**
	 * 会員番号設定
	 * @return
	 */
	public Class<?> doHmma090A1() {
		return Hmma090A1Page.class;
	}

	/**
	 * 商品コード設定
	 * @return
	 */
	public Class<?> doHmma090A2() {
		return Hmma090A2Page.class;
	}

	/**
	 * 新規客簡易登録設定
	 * @return
	 */
	public Class<?> doHmma090C0() {
		return Hmma090C0Page.class;
	}

	/**
	 * メディア容量管理
	 * @return
	 */
	public Class<?> doHmma090B2() {
		return Hmma090B2Page.class;
	}

	/**
	 * 年代設定
	 * @return
	 */
	public Class<?> doHmma090C2() {
		return Hmma090C2Page.class;
	}

	/**
	 * 年代種別設定
	 * @return
	 */
	public Class<?> doHmma090C3() {
		return Hmma090C3Page.class;
	}

	/**
	 * カスタマイズ受付票番号設定
	 * @return
	 */
	public Class<?> doHmma090H1() {
		return Hmma090H1Page.class;
	}

	/**
	 * LiveMembersの予約終了後のテキストマスタ
	 * @return
	 */
	public Class<?> doHmma090I0() {
		return Hmma090I0Page.class;
	}

	/**
	 * 施術スタッフ指名の初期値
	 * @return
	 */
	public Class<?> doHmma09001() {
		return Hmma09001Page.class;
	}

	/**
	 * LiveMembersトラッキングタグ
	 * @return
	 */
	public Class<?> doHmma090I3() {
		return Hmma090I3Page.class;
	}

	/**
	 * 予約管理アラート設定
	 * @return
	 */
	public Class<?> doHmma090E2() {
		return Hmma090E2Page.class;
	}

	/**
	 * バーコード設定
	 * @return
	 */
	public Class<?> doHmma09101() {
		return Hmma09101Page.class;
	}

	/**
	 * クレジットカード決済画面 遷移
	 * @author T.Ohuchi 2014/06/19 ADD
	 * @return
	 */
	public Class<?> doHmma090D1() {

		return Hmma090D1Page.class;
	}

	/**
	 * 所属店舗顧客検索設定
	 * @return
	 */
	public Class<?> doHmma090C1() {
		return Hmma090C1Page.class;
	}

	/**
	 * 割引計算順序区分設定
	 * @return
	 */
	public Class<?> doHmma090C9() {
		return Hmma090C9Page.class;
	}

	/**
	 * 所属店舗顧客検索設定
	 * @return
	 */
	public Class<?> doHmma017B1() {
		return Hmma017B1Page.class;
	}

	/**
	 * シフトパターン設定
	 * @return
	 */
	public Class<?> doHmma090B4() {
		return Hmma090B4Page.class;
	}

	/**
	 * シフトパターンのインポート
	 * @return
	 */
	public Class<?> doHmma090C4() {
		return Hmma090C4Page.class;
	}

	/**
	 * シフト表のエクスポート
	 * @return
	 */
	public Class<?> doHmma090C8() {
		return Hmma090C8Page.class;
	}

	/**
	 * シフト表設定
	 * @return
	 */
	public Class<?> doHmma09086() {
		return Hmma09086Page.class;
	}

	/**
	 * 部門設定
	 * @return
	 */
	public Class<?> doHmma090B7() {
		return Hmma090B7Page.class;
	}

	/**
	 * RF値設定の有効
	 * @return
	 */
	public boolean isHmma09031able() {

		if (ArrayUtils.indexOf(appFunctionCds, HmConst.APP_FUNCTION_CTRL_RF) >= 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 会員ページ予約受付設定の有効
	 * @return
	 */
	public boolean isHmma09080able() {

		if (ArrayUtils.indexOf(appFunctionCds, HmConst.APP_FUNCTION_CTRL_KAIIN_YOYAKU) >= 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ポイント設定の有効
	 * @return
	 */
	public boolean isHmma09044able() {

		if (ArrayUtils.indexOf(appFunctionCds, HmConst.APP_FUNCTION_CTRL_POINT) >= 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 会員募集設定の有効
	 * @return
	 */
	public boolean isHmma09049able() {

		if (ArrayUtils.indexOf(appFunctionCds, HmConst.APP_FUNCTION_CTRL_KAIIN_BOSYU) >= 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 割引設定
	 * @return
	 */
	public Class<?> doHmma090A7() {
		return Hmma090A7Page.class;
	}

	/**
	 * キャンセル数設定
	 * @return
	 */
	public Class<?> doHmma090A9() {
		return Hmma090A9Page.class;
	}

	/**
	 * 端末設定画面遷移
	 * @author shimajiri;2010/12/03
	 * @return
	 */
	public Class<?> doHmma090F0() {

		return Hmma090F0Page.class;
	}

	/**
	 * 電子カルテダウンロード
	 * @return
	 */
	public Class<?> doHmma090F2() {

		return Hmma090F2Page.class;
	}

	/**
	 * 電子カルテ設定
	 * @return
	 */
	public Class<?> doHmma090F3() {

		return Hmma090F3Page.class;
	}


	/**
	 *Beauty診断タイトル情報設定画面遷移
	 * @author T.Ohuchi 2014/08
	 * @return
	 */
	public Class<?> doHmma090G0() {

		return Hmma090G0Page.class;
	}

	/**
	 *Beauty診断項目情報設定画面遷移
	 * @author T.Ohuchi 2014/08
	 * @return
	 */
	public Class<?> doHmma090G1() {

		return Hmma090G1Page.class;
	}

	/**
	 *サムネイル画像情報設定画面遷移
	 * @author T.Ohuchi 2014/08
	 * @return
	 */
	public Class<?> doHmma090G2() {

		return Hmma090G2Page.class;
	}

	/**
	 *サムネイル画像項目情報設定画面遷移
	 * @author T.Ohuchi 2014/08
	 * @return
	 */
	public Class<?> doHmma090G3() {

		return Hmma090G3Page.class;
	}

	/**
	 *カルテ画像情報設定画面遷移
	 * @author T.Ohuchi 2014/08
	 * @return
	 */
	public Class<?> doHmma090G4() {

		return Hmma090G4Page.class;
	}

	/**
	 *契約書タイトル情報設定画面遷移
	 * @author T.Ohuchi 2014/08
	 * @return
	 */
	public Class<?> doHmma090G5() {

		return Hmma090G5Page.class;
	}

	/**
	 *契約条項情報設定画面遷移
	 * @author T.Ohuchi 2014/08
	 * @return
	 */
	public Class<?> doHmma090G6() {

		return Hmma090G6Page.class;
	}

	/**
	 * 勤怠管理サービスが登録されているか？
	 * @return
	 */
	public boolean isHaUserAttendanceEnable()
	{
		return this.hmmaCommonLogic.isOwn(this.getHansokuUserDto().getCompanyCd(), HmConst.SERVICE_CAT_CD_HA_USER_ATTENDANCE_CNT);
	}

	/**
	 * 書面設定
	 * @return
	 */
	public Class<?> doHmma090J0() {

		return Hmma090J0Page.class;
	}

	/**
	 * 有効無効設定
	 * @return
	 */
	public Class<?> doHmma090J2() {

		return Hmma090J2Page.class;
	}

	/**
	 * RINX イベント設定
	 * @return
	 */
	public Class<?> doHmma090D3() {

		return Hmma090D3Page.class;
	}

	/**
	 * RINXグループ一覧ページ遷移
	 * @return
	 */
	public Class<?> doHmma090D5() {
		return Hmma090D5Page.class;
	}

	/**
	 * セルフ属性登録設定
	 * @return
	 */
	public Class<?> doHmma090K0() {

		return Hmma090K0Page.class;
	}

	/**
	 * 営業時間
	 * @return
	 */
	public Class<?> doHmma09021() {
		return Hmma09021Page.class;
	}

	/**
	 * 日付指定営業時間
	 * @return
	 */
	public Class<?> doHmma09022() {
		return Hmma09022Page.class;
	}

	/**
	 * 予約単位時間
	 * @return
	 */
	public Class<?> doHmma09023() {
		return Hmma09023Page.class;
	}

	/**
	 * 休日
	 * @return
	 */
	public Class<?> doHmma09025() {
		return Hmma09025Page.class;
	}

	/**
	 * 座席数
	 * @return
	 */
	public Class<?> doHmma09030() {
		return Hmma09030Page.class;
	}

	/**
	 * 営業時間(一括設定)
	 * @return
	 */
	public Class<?> doHmma09034() {
		return Hmma09034Page.class;
	}

	/**
	 * 日付指定営業時間(一括設定)
	 * @return
	 */
	public Class<?> doHmma09026() {
		return Hmma09026Page.class;
	}

	/**
	 * 予約単位時間(一括設定)
	 * @return
	 */
	public Class<?> doHmma09027() {
		return Hmma09027Page.class;
	}

	/**
	 * 休日(一括設定)
	 * @return
	 */
	public Class<?> doHmma09029() {
		return Hmma09029Page.class;
	}

	/**
	 * 診療詳細設定
	 * @author h.takahashi 2015/10
	 * @return
	 */
	public Class<?> doHmma090L0() {
		return Hmma090L0Page.class;
	}

	/**
	 * 月間領収書設定
	 * @author h.takahashi 2015/10
	 * @return
	 */
	public Class<?> doHmma090L1() {
		return Hmma090L1Page.class;
	}

	/**
	 * 店舗来店集計表設定
	 * @author h.takahashi 2015/10
	 * @return
	 */
	public Class<?> doHmma090L2() {
		return Hmma090L2Page.class;
	}

	/**
	 * 保険対象商品割引設定
	 * @author h.takahashi 2015/11
	 * @return
	 */
	public Class<?> doHmma090L3() {
		return Hmma090L3Page.class;
	}

	/**
	 * LiveMembers設定
	 * @author h.takahashi 2015/11
	 * @return
	 */
	public Class<?> doHmma090M1() {
		this.lmSetting = true;
		return Hmma090M1Page.class;
	}

	/**
	 * 予約チャート画面設定
	 * @return
	 */
	public Class<?> doHmma090B8() {
		return Hmma090B8Page.class;
	}

	/**
	 * 会計データ移行
	 * @return
	 */
	public Class<?> doHmma09002() {

		return Hmma09002Page.class;
	}

	/**
	 * 当月内予備日数
	 * @return
	 */
	public Class<?> doHmma09038() {

		return Hmma09038Page.class;
	}

	/**
	 * 当月内予備日数(一括設定)
	 * @return
	 */
	public Class<?> doHmma09039() {

		return Hmma09039Page.class;
	}

	/**
	 * 領収書
	 * @return
	 */
	public Class<?> doHmma090B13() {

		return Hmma090B13Page.class;
	}

	/**
	 * LM設定
	 * @return
	 */
	public Class<?> doHmma090M4() {

		return Hmma090M4Page.class;
	}

	/**
	 * 基本設定
	 * @return
	 */
	public Class<?> doHmma090M5() {
		this.lmSetting = true;

		return Hmma090M5Page.class;
	}

	/**
	 * お知らせ管理
	 * @return
	 */
	public Class<?> doHmma090M6() {

		return Hmma090M6Page.class;
	}

	/**
	 * お知らせ管理
	 * @return
	 */
	public Class<?> doFinishHmma090M6() {

		return Hmma090M6Page.class;
	}

	/**
	 * デジタル診察券
	 * @return
	 */
	public Class<?> doHmma090M14() {

		return Hmma090M14Page.class;
	}

	/**
	 * ランクアップ診察券
	 * @return
	 */
	public Class<?> doHmma090M15() {

		return Hmma090M15Page.class;
	}

	/**
	 * 店舗情報設定 店舗選択画面
	 * @return
	 */
	public Class<?> doHmma090M20() {
		this.lmSetting = true;

		return Hmma090M20Page.class;
	}

	/**
	 * バナー設定 店舗選択画面
	 * @return
	 */
	public Class<?> doHmma090M22() {

		return Hmma090M22Page.class;
	}

	/**
	 * 会員種別マスタ
	 * @return
	 */
	public Class<?> doHmma09004() {
		return Hmma09004Page.class;
	}

	/**
	 * 新規予約フォーム一覧
	 * @return
	 */
	public Class<?> doHmma09005() {
		return Hmma09005Page.class;
	}

	/**
	 * クレジットカードリーダー設定画面
	 * @return
	 */
	public Class<?> doHmma090D7() {

		return Hmma090D7Page.class;
	}

	/**
	 * 売上レポートメール設定
	 * @return
	 */
	public Class<?> doHmma09012() {
		return Hmma09012Page.class;
	}

	/**
	 * コースチケット有効期限取扱設定
	 * @return
	 */
	public Class<?> doHmma090N1() {
		return Hmma090N1Page.class;
	}

	/**
	 * セルフ属性問診票のメンテナンス
	 * 
	 * @author Nidhi 2022/03
	 * @return
	 */
	public Class<?> doHmma090O0() {

		return Hmma090O0Page.class;
	}

	/**
	 * 与えられた時間の値が正常値がチェックする
	 * @param tsStart 開始
	 * @param tsEnd   終了
	 * @return<br>
	 *    true : 正常<br>
	 *   false : 異常<br>
	 */
	protected boolean isAvailableTime(Timestamp tsStart, Timestamp tsEnd) {
		if(tsStart == null || tsEnd == null ) return false;

		if (tsStart.compareTo(tsEnd) > 0) tsEnd = GrDate.addDate(tsEnd, 1);
		//0分はエラーにする。(24時間以上になることはないのでチェックしない)
		if (GrDate.differenceMinutes(tsStart, tsEnd) == 0) return false;

		return true;
	}

	/**
	 * 基本的に今後の時間入力はtimepickerを使うため新たにこのメソッドは使わない
	 *
	 * 与えられた時間の値が正常値がチェックする
	 * @param startHour 開始(時)
	 * @param startTime 開始(分)
	 * @param endHour   終了(時)
	 * @param endTime   終了(分)
	 * @return<br>
	 *    true : 正常<br>
	 *   false : 異常<br>
	 */
	@Deprecated
	protected boolean isAvailableTime(String startHour, String startMinute, String endHour, String endMinute) {
		if(GrStr.isBlank(startHour) || GrStr.isBlank(startMinute) ||
				GrStr.isBlank(endHour) || GrStr.isBlank(endMinute) ) return false;

		Timestamp tsStart = GrDate.convTimestamp(startHour, startMinute);
		Timestamp tsEnd = GrDate.convTimestamp(endHour, endMinute);
		if (tsStart.compareTo(tsEnd) > 0) tsEnd = GrDate.addDate(tsEnd, 1);
		//0分はエラーにする。(24時間以上になることはないのでチェックしない)
		if (GrDate.differenceMinutes(tsStart, tsEnd) == 0) return false;

		return true;
	}

	/**
	 * 開始時分１～終了時分１以内に開始時分２～終了時分２が含まれているかチェックする。
	 *
	 * @param tsStart1   開始時１
	 * @param tsEnd1     終了時１
	 * @param tsStart2   開始時２
	 * @param tsEnd2     終了時２
	 * @return true : 含まれる、false : 含まれない
	 */
	protected boolean isWithin(Timestamp tsStart1, Timestamp tsEnd1, Timestamp tsStart2, Timestamp tsEnd2) {
		if(tsStart1 == null || tsEnd1 == null || tsStart2 == null || tsEnd2 == null ) return false;

		if (tsStart1.compareTo(tsEnd1) > 0) tsEnd1 = GrDate.addDate(tsEnd1, 1);

		if (tsStart2.compareTo(tsEnd2) > 0) tsEnd2 = GrDate.addDate(tsEnd2, 1);

		//開始時分１～終了時分１以内に開始時分２～終了時分２が含まれている
		if (tsStart1.compareTo(tsStart2) <= 0 && tsStart1.compareTo(tsEnd2) <= 0
				&& tsEnd1.compareTo(tsStart2) >= 0 && tsEnd1.compareTo(tsEnd2) >= 0) return true;

		return false;
	}

	/**
	 * 基本的に今後の時間入力はtimepickerを使うため新たにこのメソッドは使わない
	 *
	 * 開始時分１～終了時分１以内に開始時分２～終了時分２が含まれているかチェックする。
	 * @author kakuta
	 *
	 * @param startHour1   開始時１
	 * @param startMinute1 開始分１
	 * @param endHour1     終了時１
	 * @param endMinute1   終了分１
	 * @param startHour2   開始時２
	 * @param startMinute2 開始分２
	 * @param endHour2     終了時２
	 * @param endMinute2   終了分２
	 * @return true : 含まれる、false : 含まれない
	 */
	@Deprecated
	protected boolean isWithin(String startHour1, String startMinute1, String endHour1, String endMinute1,
			String startHour2, String startMinute2, String endHour2, String endMinute2) {
		if(GrStr.isBlank(startHour1) || GrStr.isBlank(startMinute1) ||
				GrStr.isBlank(endHour1) || GrStr.isBlank(endMinute1) ||
				GrStr.isBlank(startHour2) || GrStr.isBlank(startMinute2) ||
				GrStr.isBlank(endHour2) || GrStr.isBlank(endMinute2) ) return false;

		Timestamp tsStart1 = GrDate.convTimestamp(startHour1, startMinute1);
		Timestamp tsEnd1 = GrDate.convTimestamp(endHour1, endMinute1);
		if (tsStart1.compareTo(tsEnd1) > 0) tsEnd1 = GrDate.addDate(tsEnd1, 1);

		Timestamp tsStart2 = GrDate.convTimestamp(startHour2, startMinute2);
		Timestamp tsEnd2 = GrDate.convTimestamp(endHour2, endMinute2);
		if (tsStart2.compareTo(tsEnd2) > 0) tsEnd2 = GrDate.addDate(tsEnd2, 1);

		//開始時分１～終了時分１以内に開始時分２～終了時分２が含まれている
		if (tsStart1.compareTo(tsStart2) <= 0 && tsStart1.compareTo(tsEnd2) <= 0
				&& tsEnd1.compareTo(tsStart2) >= 0 && tsEnd1.compareTo(tsEnd2) >= 0) return true;

		return false;
	}

	protected boolean isShiftAvailableTime(Timestamp tsStart, Timestamp tsEnd) {
		if(tsStart == null || tsEnd == null ) return false;

		Integer startTimeHour = getHourOfTheDay(tsStart);
		Integer startTimeMinitus = getMinutes(tsStart);

		Integer endTimeHour = getHourOfTheDay(tsEnd);
		Integer endTimeMinitus = getMinutes(tsEnd);

		return isTimeReverse(startTimeHour,startTimeMinitus,endTimeHour,endTimeMinitus);


	}

	private boolean isTimeReverse( Integer startTimeHour , Integer startTimeMinitus  , Integer endTimeHour , Integer endTimeMinitus ) {
		// 開始日と終了日が入力されている
		if( isTimeInput(startTimeHour, startTimeMinitus) && isTimeInput(endTimeHour, endTimeMinitus) ) {
			if( endTimeHour < startTimeHour ) {
				return false;
			} else {
				if( endTimeHour == startTimeHour ) {
					// 分でチェックする
					if( endTimeMinitus >= startTimeMinitus ) {
						return true;
					} else {
						return false;
					}
				}
			}
		} else {
			// 片方でも入力されていない場合チェックしない
			return true;
		}
		return true;
	}

	private boolean isTimeInput( Integer hour , Integer minitus ) {
		if( ( null == hour ) && ( null == minitus ) ) {
			return false;
		}
		return true;
	}

	/**
	 * getHourOfTheDay
	 * @param time
	 * @return
	 */
	public static Integer getHourOfTheDay(Timestamp time) {
		if(time == null) {
			return null;
		}
		Calendar cal = Calendar.getInstance();
		cal.setTime(time);
		return cal.get(Calendar.HOUR_OF_DAY);

	}

	/**
	 * getMinutes
	 * @param time
	 * @return
	 */
	public static Integer getMinutes(Timestamp time) {
		if(time == null) {
			return null;
		}
		Calendar cal = Calendar.getInstance();
		cal.setTime(time);
		return cal.get(Calendar.MINUTE);

	}

	public boolean isDiscountAtSales() {
		String hmmaCustomizeShift =
			this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, HmConst.HM_DISCOUNT_AT_SALES);

		if (hmmaCustomizeShift != null && HmConst.HM_CUSTOMIZE_SHIFT_ON.equals(hmmaCustomizeShift)) {
			return true;
		}
		return false;
	}

	/**
	 * ベリトランスの3Dセキュア設定値バリデーションを行う
	 * @param csaivUse3dsecure
	 * @param csaiv3dsecureVersion
	 */
	protected Boolean validate3dsecureParamVeritrans(Boolean csaivUse3dsecure, String csaiv3dsecureVersion) {
		if (true == csaivUse3dsecure && null == csaiv3dsecureVersion) {
			return false;
		}
		return true;
	}
}
