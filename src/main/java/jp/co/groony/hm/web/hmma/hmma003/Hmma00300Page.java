package jp.co.groony.hm.web.hmma.hmma003;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.logic.HmMailProAppLogic;
import jp.co.groony.hm.web.layout.UserServiceExpDto;
import jp.co.groony.hm.web.layout.hmma.HmmaAppMenuLogic;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * 表示の設定
 * @author ikemoto
 *
 */
public class Hmma00300Page extends Hmma003Page {

	/**
	 * JMメールアカウント共通ロジック
	 */
	public HmMailProAppLogic hmMailProAppLogic;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * ユーザ情報
	 */
	@PageScope
	public HansokuUserDto userInfoDto;

	/**
	 * サービス名
	 */
	@PageScope
	public String serviceName;

	/**
	 * 表示アクティブ
	 */
	@PageScope
	public boolean active;

	/**
	 * グループ並び順
	 */
	@PageScope
	@Required(target="doUpdate")
	@LongRange(minimum = 0, maximum = 9999, target="doUpdate")
	public Integer dispOrder;

	/**
	 * サービス並び順
	 */
	@PageScope
	@Required(target="doUpdate")
	@LongRange(minimum = 0, maximum = 9999, target="doUpdate")
	public Integer usDispOrder;

	/**
	 * 最初に表示されるサービス
	 */
	@PageScope
	@Required(target="doUpdate")
	public String initServiceCd;

	/**
	 * 最初に表示されるサービスのリスト
	 */
	@PageScope
	public List<FormListDto> initServiceCdItems;

	/**
	 * 最初に表示される画面
	 */
	@PageScope
	@Required(target="doUpdate")
	public String initPartId;

	/**
	 * 最初に表示される画面のリスト
	 */
	@PageScope
	public List<FormListDto> initPartIdItems;

	/**
	 * 最初に表示する顧客View
	 */
	@PageScope
	@Required(target="doUpdate")
	public String initKokyakuYoutoKbn;

	/**
	 * 最初に表示する顧客Viewのリスト
	 */
	@PageScope
	public List<FormListDto> initKokyakuYoutoKbnItems;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 管理者であることを示すフラグ
	 */
	@PageScope
	public boolean adminFlg = false;

	/**
	 * ジョイントメール権限の有無
	 */
	@PageScope
	public boolean enableJmFlg = false;

	/**
	 * グループウェア権限の有無
	 */
	@PageScope
	public boolean enableGwFlg = false;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00300Logic hmma00300Logic;

	/**
	 * サイドメニューロジック
	 */
	public HmmaAppMenuLogic hmmaAppMenuLogic;

/*----------------------------------------------*/
/* ToDo情報に関する項目							*/
/*----------------------------------------------*/
	/**
	 * dhtmlxCombo NullLabel
	 */
	private static final String DHTMLXCOMBO_NULL_LABEL = "--";

	/**
	 * 繰越区分
	 */
	@PageScope
	@Required( target="doUpdate" )
	public String takeoverKbn;

	/**
	 * 繰越区分リスト
	 */
	@PageScope
	public List<FormListDto> takeoverKbnItems;

	/**
	 * アラート通知時間
	 */
	@PageScope
	@Required( target="doUpdate" )
	public String alertTime;

	/**
	 * アラート通知時間リスト
	 */
	@PageScope
	public List<FormListDto> alertTimeItems;

/*----------------------------------------------*/
/* アプリメニューに関するオブジェクト			*/
/*----------------------------------------------*/
	/**
	 * デフォルト表示メニューリストのIndex
	 */
	@PageScope
	public int defaultAppMenuIndex;

	/**
	 * デフォルト表示メニューリスト
	 */
	@PageScope
	public List<UserServiceExpDto> defaultAppMenuItems;

	/**
	 * 設定された並び順（デフォルト表示メニュー）
	 */
	@PageScope
	public String defaultAppMenuOrder;

	/**
	 * その他として表示するメニューリストのIndex
	 */
	@PageScope
	public int etcAppMenuIndex;

	/**
	 * その他として表示するメニューリスト
	 */
	@PageScope
	public List<UserServiceExpDto> etcAppMenuItems;

	/**
	 * 設定された並び順（その他として表示するメニュー）
	 */
	@PageScope
	public String etcAppMenuOrder;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//ユーザ情報の取得
		this.userInfoDto = this.hmma00300Logic.getUserInfo(
				this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());

		//最初に表示するアプリのリスト
		this.initServiceCdItems = this.hmma00300Logic.getInitServiceList(
				this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());
		this.initServiceCd = this.userInfoDto.getInitServiceCd();
		//最初に表示するアプリが選択されていない場合はリストの先頭を設定
		if (GrStr.isBlank(this.initServiceCd) && this.initServiceCdItems != null && this.initServiceCdItems.size() > 0) {
			this.initServiceCd = this.initServiceCdItems.get(0).getValue();
		}

		//最初に表示する画面のリスト
//		this.initPartIdItems = this.hmma00300Logic.getInitPageList(
//				this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), this.initServiceCd);
		//ジョイントメールの場合
    	if (HmConst.SERVICE_CD_PRO.equals(this.initServiceCd)) {
    		if (userInfoDto.getInitMailApp() != null && userInfoDto.getInitMailFolder() != null) {
    			this.initPartId = userInfoDto.getInitMailApp() +"-" + userInfoDto.getInitMailFolder();
    		}
		} else {
			this.initPartId = this.userInfoDto.getInitPartId();
		}
		//顧客情報で最初に表示する情報
		this.initKokyakuYoutoKbnItems = this.hmma00300Logic.getkokyakuKbnList(
				this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());
		this.initKokyakuYoutoKbn = this.userInfoDto.getInitKokyakuYoutoKbn();

        //ヒストリーバック対応の為、initializeからprerenderに移動しました。
//		if (HmConst.USER_ROLE_ADMIN.equals(this.hansokuUserDto.getRoleKbn())) {
//			adminFlg = true;
//		}

		// ToDo情報に関するデータ取得
		this.settingToDoData();

		// ジョイントメール操作権限のチェック
		this.enableJmFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma016_hmma01600", "hmma_hmma016_hmma01600");

		// グループウェアを契約しているかチェック
		enableGwFlg = this.hmma00300Logic.isBuyGroupWare(this.hansokuUserDto.getCompanyCd(), "3");
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

        //レイアウト情報設定
        this.setInfoForLayout();

        //ヒストリーバック対応の為、initializeからprerenderに移動しました。
		if (HmConst.USER_ROLE_ADMIN.equals(this.hansokuUserDto.getRoleKbn())) {
			adminFlg = true;
		}

		//最初に表示する画面のリスト
		this.initPartIdItems = this.hmma00300Logic.getInitPageList(
				this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), this.initServiceCd);

		// 表示メニューアプリリスト取得 10/04/23 ootsubo
		this.settingAppMenuList();

		return null;
	}

	/**
	 * 表示メニューアプリリスト取得
	 * @param fromIndex
	 * @param cnt
	 * @return
	 */
	private void settingAppMenuList() {

		// 表示メニューアプリリスト取得
		this.defaultAppMenuItems =
			this.hmmaAppMenuLogic.selectByDispOrder(
					this.hansokuUserDto.getHaUserId(),
					this.hansokuUserDto.getCompanyCd(),
					null,
					1,
					5 );
		this.etcAppMenuItems =
			this.hmmaAppMenuLogic.selectByDispOrder(
					this.hansokuUserDto.getHaUserId(),
					this.hansokuUserDto.getCompanyCd(),
					null,
					6,
					null );
	}

	/**
	 * ToDo情報に関するデータ取得
	 *
	 */
	private void settingToDoData() {

		// 繰越区分リスト取得
		this.takeoverKbnItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_TI_TAKE_OVER_KBN );

		// アラート通知時間リスト取得
		this.alertTimeItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_5_MINUTE_INTERVAL );
		this.alertTimeItems.add( 0, new FormListDto( DHTMLXCOMBO_NULL_LABEL, DHTMLXCOMBO_NULL_LABEL ) );

		// 入力項目初期値設定
		this.takeoverKbn = this.getHansokuUserDto().getHaTodoTakeOverKbn();
		BigDecimal alertTimeDec = this.getHansokuUserDto().getHaTodoAlertTime();
		if( null != alertTimeDec ) {
			this.alertTime = alertTimeDec.toString();
			this.alertTimeItems.add( 0, new FormListDto( this.alertTime, this.alertTime ) );
		}
	}

	/**
	 * 最初に表示する画面リストの取得
	 * @return
	 */
	public List<FormListDto> ajaxCreatePageList() {

		//最初に表示する画面のリスト
		this.initPartIdItems = this.hmma00300Logic.getInitPageList(
				this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), this.initServiceCd);
		return this.initPartIdItems;
	}

	/**
	 * 表示設定の更新
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	public String doUpdate()
	throws SRuntimeException, IOException {

		//更新
		this.hmma00300Logic.doUpdate(this);

		// 10/04/23 ootsubo
		// 表示の設定変更時、ヘッダメニューの表示も再設定する為、
		// セッションで保持するメニュー情報を初期化する。
		this.session.setAttribute( HmConst.SESSION_DEFAULT_APP_MENU_KEY, null );
//		this.session.setAttribute( HmConst.SESSION_ETC_APP_MENU_KEY, null );
		this.session.setAttribute( HmConst.SESSION_SALES_APP_MENU_KEY, null );
		this.session.setAttribute( HmConst.SESSION_GROUP_APP_MENU_KEY, null );
		this.session.setAttribute( HmConst.SESSION_POS_APP_MENU_KEY, null );

		//ログイン情報の更新
		HansokuUserDto dto = hmma00300Logic.getUserInfo(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());
    	//更新ユーザ
    	this.hansokuUserDto.setUpdUser(dto.getUpdUser());
    	//更新日付
    	this.hansokuUserDto.setTimestamp(dto.getTimestamp());

    	/*
		//ジョイントメールの場合
    	if (HmConst.SERVICE_CD_PRO.equals(this.initServiceCd)) {
    		return "hmma_hmma016_hmma01600";
    	} else {
    		return this.getHansokuUserDto().getInitPartId();
    	}
    	*/

		FacesMessageUtil.addInfoMessage("Iapp1032");
    	return null;

	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ToDoに関する入力項目 表示・非表示
	 * （アプリ利用権限による）
	 * @return
	 */
	public boolean isToDo() {

		return this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, "hmma_hmma051_hmma05100", "hmma_hmma051_hmma05100" );
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * デフォルト表示メニューリスト内で
	 * 項目に一意となるキーを設定。
	 */
	public String getDefaultAppMenuRowValue() {

		if( null != this.defaultAppMenuItems ) {
			UserServiceExpDto userServiceExpDto =
				this.defaultAppMenuItems.get( this.defaultAppMenuIndex );
			return userServiceExpDto.getServiceCd();
		} else {
			return "";
		}
	}

	/**
	 * その他表示メニューリスト内で
	 * 項目に一意となるキーを設定。
	 */
	public String getEtcAppMenuRowValue() {

		if( null != this.etcAppMenuItems ) {
			UserServiceExpDto userServiceExpDto =
				this.etcAppMenuItems.get( this.etcAppMenuIndex );
			return userServiceExpDto.getServiceCd();
		} else {
			return "";
		}
	}

	/**
	 * デフォルト表示メニューリスト title
	 */
	public String getDefaultAppMenuRowTitle() {

		if( null != this.defaultAppMenuItems ) {
			UserServiceExpDto userServiceExpDto =
				this.defaultAppMenuItems.get( this.defaultAppMenuIndex );
			return userServiceExpDto.getServiceName();
		} else {
			return "";
		}
	}

	/**
	 * その他表示メニューリスト title
	 */
	public String getEtcAppMenuRowTitle() {

		if( null != this.etcAppMenuItems ) {
			UserServiceExpDto userServiceExpDto =
				this.etcAppMenuItems.get( this.etcAppMenuIndex );
			return userServiceExpDto.getServiceName();
		} else {
			return "";
		}
	}
}
