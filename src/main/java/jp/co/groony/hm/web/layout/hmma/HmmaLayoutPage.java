/**
 *
 */
package jp.co.groony.hm.web.layout.hmma;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PageHelpFilePathDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageHelpFilePathDto;
import jp.co.groony.hm.dto.RolePageMappingDto;
import jp.co.groony.hm.dto.ServiceDto;
import jp.co.groony.hm.dto.UserServicePartDto;
import jp.co.groony.hm.logic.HmServiceLogic;
import jp.co.groony.hm.util.exception.HmmaSessionTimeoutException;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.web.hmma.hmma028.Hmma02808Page;
import jp.co.groony.hm.web.layout.UserServiceExpDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * Hmma layout
 * @author h.ikemoto & ootsubo
 *
 */
public class HmmaLayoutPage extends HmmaPage{

	/**
	 * 現在表示しているページ名
	 */
	@SubapplicationScope
	public String pageId;

	/**
	 * ブラウザから取得した会社コード
	 * DBに登録する接続情報を識別するために使用
	 */
	@SubapplicationScope
	public Integer layoutCompanyCd;

	/**
	 * ブラウザから取得したユーザID
	 * DBに登録する接続情報を識別するために使用
	 */
	@SubapplicationScope
	public String layoutHaUserId;

	/**
	 * サービスに関する共通処理ロジック
	 */
	public transient HmServiceLogic hmServiceLogic;

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(HmmaLayoutPage.class);

/*----------------------------------------------*/
/* メニュー関連									*/
/*----------------------------------------------*/
	/**
	 * ログインユーザ名（表示用）
	 */
	public String haUserName;

	/**
	 * 社名（表示用）
	 */
	public String coSyaMei;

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
	 * セールスウェアメニューリストのIndex
	 */
	@PageScope
	public int salesAppMenuIndex;

	/**
	 * セールスウェアメニューリスト
	 */
	@PageScope
	public List<UserServiceExpDto> salesAppMenuItems;

	/**
	 * グループウェアメニューリストのIndex
	 */
	@PageScope
	public int groupAppMenuIndex;

	/**
	 * グループウェアメニューリスト
	 */
	@PageScope
	public List<UserServiceExpDto> groupAppMenuItems;

	/**
	 * POSメニューリストのIndex
	 */
	@PageScope
	public int posAppMenuIndex;

	/**
	 * POSメニューリスト
	 */
	@PageScope
	public List<UserServiceExpDto> posAppMenuItems;

	/**
	 * その他メニューリストのIndex
	 */
	@PageScope
	public int ie6EtcAppMenuIndex;

	/**
	 * その他メニューリスト
	 */
	@PageScope
	public List<FormListDto> ie6EtcAppMenuItems;

	/**
	 * その他メニュー
	 */
	@PageScope
	public String ie6EtcAppMenu;

	/**
	 * セレクトボックス内で選択されているアプリ番号
	 */
	@PageScope
	public int nowDispEtcAppMenu;

	/**
	 * サービスの遷移先画面ID(hidden)
	 */
	public String srvPageId;

	/**
	 * サービスの遷移先画面ID(hidden)
	 */
	public String serviceCd;

	/**
	 * サービス名
	 */
	public String serviceName;

	/**
	 * ヘルプファイルマスタTBL DAO
	 */
	public PageHelpFilePathDao pageHelpFilepathDao;

	/**
	 * 表示対象サービスの情報
	 */
	@SubapplicationScope
	public UserServiceExpDto dispTargetServiceInfo;

	/**
	 * ECサイトの契約有無
	 */
	@PageScope
	public boolean ecSiteAble;

	/**
	 * ToDoリストの件数
	 */
	@PageScope
	public Integer toDoListCnt;

	/**
	 * ユーザ所属店舗
	 */
	@PageScope
	public List<OfficeDto> userOfficeDtoItems;
	public int userOfficeDtoIndex;

	/**
	 * 容量制限オーバーしたユーザ所属店舗
	 */
	@PageScope
	public List<OfficeDto> limitSizeOverUserOfficeDtoItems;

	/**
	 * 営業所名
	 */
	@PageScope
	public String ofName;

	/**
	 * お知らせ
	 */
	@PageScope
	public String notice;

	/**
	 * コード追加
	 */
	@PageScope
	public String addCode;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * サイドメニューロジック
	 */
	public HmmaAppMenuLogic hmmaAppMenuLogic;

	/**
	 * 管理者であることを示すフラグ
	 */
	public boolean adminFlg;

	/**
	 * サイドメニュー表示フラグ
	 */
	@SubapplicationScope
	public int sideMenuOpenflg;

/*----------------------------------------------*/
/* デバッグ用変数								*/
/*----------------------------------------------*/
	/**
	 * ホスト名
	 */
	public String hostName;

	/**
	 * IP
	 */
	public String hostAddress;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() {

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//ログインユーザ名（表示用）の設定
		this.haUserName = this.hansokuUserDto.getHaUserName();
		this.coSyaMei = this.hansokuUserDto.getCoSyaMei();
		this.setAdminFlg( this.hansokuUserDto.getRoleKbn() );

		// マニュアルページへのリンク表示設定
		String pageId = GrFile.getFnameFromUrl( this.request.getRequestURL().toString() );
		PageHelpFilePathDto pageHelpFilepathDto =
			this.pageHelpFilepathDao.selectById(pageId);
		if( null != pageHelpFilepathDto ) {
			this.helpFilePath = pageHelpFilepathDto.getHelpFilePath();
		} else {
			this.helpFilePath = null;
		}

		// 表示メニューアプリリスト取得 10/04/23 ootsubo
		this.settingAppMenuList();

		// 11/02/03 ootsubo debug用 アプリサーバのIP・ホスト名を画面に表示。
		try {
			InetAddress local = InetAddress.getLocalHost();
			this.hostName = local.getHostName();
			this.hostAddress = local.getHostAddress();
		} catch( UnknownHostException e ) {
			e.printStackTrace();
		}

		//ECサイトの契約有無
		ecSiteAble = hmmaAppMenuLogic.isEcSiteAble(this.hansokuUserDto.getCompanyCd());
		// Show/hide HPB sync error notifications
		boolean dispHPBSyncErr = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, Hmma02808Page.PAGE_ID, Hmma02808Page.PAGE_ID);

		Integer toDoListCnt = this.hmServiceLogic.getToDoListCnt(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId());

		this.toDoListCnt = toDoListCnt ;

		//容量制限オーバーの表示
		if (this.isLimitSizeOver()) {

			//所属店舗名
			this.userOfficeDtoItems = this.hmmaAppMenuLogic.getUserOffice(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo());
			//容量制限オーバー所属店舗
			this.limitSizeOverUserOfficeDtoItems = new ArrayList<OfficeDto>();
   			for( Integer officeCd : (List<Integer>) this.hansokuUserDto.getLimitSizeOverOfficeCd() ) {
   				for( OfficeDto officeDto : (List<OfficeDto>) this.userOfficeDtoItems ) {
   					if (officeCd.equals(officeDto.getOfficeCd())) {
   						this.limitSizeOverUserOfficeDtoItems.add(officeDto);
   						break;
   					}
   				}
   			}

		}

		//お知らせ取得
		this.notice = this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, HmConst.HMMA_NOTICE);

		//追加コード取得
		this.addCode = this.getAddCodeValue();

		return null;
	}

	/**
	 * パラメータコード:hmma.addFCodeから追加するコードを取得する。
	 */
	private String getAddCodeValue() {

		try {
			boolean judgeFlag = false;
			String addCodeParam = this.hmCommonLogic.getStrParam(	this.hansokuUserDto.getCompanyCd(),
					this.hansokuUserDto.getHaUserId(), HmConst.HMMA_ADDCODE);
			String[] addCodeParamSplit = addCodeParam.split(";");

			//責任者の場合
			if (HmConst.PARAM_ON.equals(addCodeParamSplit[1]) && this.hansokuUserDto.isHaAdminUserFlg()) {
				judgeFlag = true;
			}

			//管理者の場合
			if (HmConst.PARAM_ON.equals(addCodeParamSplit[2]) && !this.hansokuUserDto.isHaAdminUserFlg() &&
					HmConst.USER_ROLE_ADMIN.equals(this.hansokuUserDto.getRoleKbn())) {
				judgeFlag = true;
			}

			//一般ユーザの場合
			if (HmConst.PARAM_ON.equals(addCodeParamSplit[3]) && !this.hansokuUserDto.isHaAdminUserFlg() &&
					HmConst.USER_ROLE_NORMAL.equals(this.hansokuUserDto.getRoleKbn())) {
				judgeFlag = true;
			}

			if (judgeFlag) {
				return this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, addCodeParamSplit[0]);
			}
		} catch (Exception e) {
			//エラーの場合はログに残してnullを返す。
			clog.error("getAddCodeValueでエラーが発生しました。", e);
		}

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
		// セッション上にメニュー情報が保持されていなければ新たに取得する。

		// デフォルト表示メニューリスト
		List<UserServiceExpDto> defaultAppMenuList =
			(List<UserServiceExpDto>)this.session.getAttribute( HmConst.SESSION_DEFAULT_APP_MENU_KEY );
		if( null == defaultAppMenuList || 0 == defaultAppMenuList.size() ) {
			this.defaultAppMenuItems =
				this.hmmaAppMenuLogic.selectByDispOrder(
						this.hansokuUserDto.getHaUserId(),
						this.hansokuUserDto.getCompanyCd(),
						null,
						1,
						5 );
			this.session.setAttribute( HmConst.SESSION_DEFAULT_APP_MENU_KEY, this.defaultAppMenuItems );
		} else {
			this.defaultAppMenuItems = (List<UserServiceExpDto>)defaultAppMenuList;
		}

		// セールスウェアメニューリスト
		List<UserServiceExpDto> salesAppMenuList =
			(List<UserServiceExpDto>)this.session.getAttribute( HmConst.SESSION_SALES_APP_MENU_KEY );
		if( null == salesAppMenuList || 0 == salesAppMenuList.size() ) {
			this.salesAppMenuItems =
				this.hmmaAppMenuLogic.selectByDispOrder(
						this.hansokuUserDto.getHaUserId(),
						this.hansokuUserDto.getCompanyCd(),
						HmConst.SRV_GRP_1_CD,
						6,
						null);
			this.session.setAttribute( HmConst.SESSION_SALES_APP_MENU_KEY, this.salesAppMenuItems );
		} else {
			this.salesAppMenuItems = (List<UserServiceExpDto>)salesAppMenuList;
		}

		// グループウェアメニューリスト
		List<UserServiceExpDto> groupAppMenuList =
			(List<UserServiceExpDto>)this.session.getAttribute( HmConst.SESSION_GROUP_APP_MENU_KEY );
		if( null == groupAppMenuList || 0 == groupAppMenuList.size() ) {
			this.groupAppMenuItems =
				this.hmmaAppMenuLogic.selectByDispOrder(
						this.hansokuUserDto.getHaUserId(),
						this.hansokuUserDto.getCompanyCd(),
						HmConst.SRV_GRP_3_CD,
						6,
						null);
			this.session.setAttribute( HmConst.SESSION_GROUP_APP_MENU_KEY, this.groupAppMenuItems );
		} else {
			this.groupAppMenuItems = (List<UserServiceExpDto>)groupAppMenuList;
		}

		// POSメニューリスト
		List<UserServiceExpDto> posAppMenuList =
			(List<UserServiceExpDto>)this.session.getAttribute( HmConst.SESSION_POS_APP_MENU_KEY );
		if( null == posAppMenuList || 0 == posAppMenuList.size() ) {
			this.posAppMenuItems =
				this.hmmaAppMenuLogic.selectByDispOrder(
						this.hansokuUserDto.getHaUserId(),
						this.hansokuUserDto.getCompanyCd(),
						HmConst.SRV_GRP_2_CD,
						6,
						null);
			this.session.setAttribute( HmConst.SESSION_POS_APP_MENU_KEY, this.posAppMenuItems );
		} else {
			this.posAppMenuItems = (List<UserServiceExpDto>)posAppMenuList;
		}

		// 表示対象のアプリについての情報取得
		String servletPath = this.request.getServletPath().replace( "/", "_" );
		servletPath = servletPath.replace( ".html", "" );
		servletPath = servletPath.replace( "_view_", "" );

		this.dispTargetServiceInfo =
			this.hmmaAppMenuLogic.selectSrvMenuInfoByPageId(
					servletPath,
					this.hansokuUserDto.getCompanyCd(),
					this.hansokuUserDto.getHaUserId() );

		// 10/08/30 ootsubo ie6対応
		if( 0 <= this.getUserAgent( true ).indexOf( "MSIE 6.0" ) ) {
			this.settingEtcAppMenuListIe6();
		}
	}

	/**
	 * その他表示メニューアプリリスト取得（IE6の場合のみ）
	 *
	 */
	private void settingEtcAppMenuListIe6() {

		List<FormListDto> etcAppMenuList =
			(List<FormListDto>)this.session.getAttribute( HmConst.SESSION_ETC_APP_MENU_KEY );
		if( null == etcAppMenuList || 0 == etcAppMenuList.size() ) {

			if( null == this.ie6EtcAppMenuItems ) {
				this.ie6EtcAppMenuItems = new ArrayList<FormListDto>();
			}

			for( UserServiceExpDto userServiceExpDto : this.salesAppMenuItems ) {
				this.ie6EtcAppMenuItems.add( new FormListDto( userServiceExpDto.getServiceName(), userServiceExpDto.getServiceCd() ) );
			}
			for( UserServiceExpDto userServiceExpDto : this.groupAppMenuItems ) {
				this.ie6EtcAppMenuItems.add( new FormListDto( userServiceExpDto.getServiceName(), userServiceExpDto.getServiceCd() ) );
			}
			for( UserServiceExpDto userServiceExpDto : this.posAppMenuItems ) {
				this.ie6EtcAppMenuItems.add( new FormListDto( userServiceExpDto.getServiceName(), userServiceExpDto.getServiceCd() ) );
			}

			this.session.setAttribute( HmConst.SESSION_ETC_APP_MENU_KEY, this.ie6EtcAppMenuItems );

		} else {
			this.ie6EtcAppMenuItems = (List<FormListDto>)etcAppMenuList;
		}

		this.nowDispEtcAppMenu = 0;
		int cnt = 1;
		for( FormListDto formListDto : this.ie6EtcAppMenuItems ) {
			if( null != this.dispTargetServiceInfo && this.dispTargetServiceInfo.getServiceCd().equals( formListDto.getValue() ) ) {
				this.nowDispEtcAppMenu = cnt;
				break;
			}
			cnt++;
		}
	}

/*----------------------------------------------*/
/* イベントハンドラ								*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* メニュークリックイベント						*/
/*----------------------------------------------*/
	/**
	 * デフォルト表示メニュークリック処理
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 */
	public String doFinishDefaultAppMenu(){

		if( null == this.hansokuUserDto.getCompanyCd() ) {
			this.hansokuUserDto = (HansokuUserDto)session.getAttribute(HmConst.HMMA_LOGIN_USER_SESSION_KEY);
		}
		if( null == this.hansokuUserDto ) {
			throw new HmmaSessionTimeoutException();
		}

		// 画面IDから権限を持つかを確認
		List<UserServicePartDto> spList =this.hmmaAppMenuLogic.getServicePages(
				this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(),
				this.defaultAppMenuItems.get(this.defaultAppMenuIndex).getServiceCd(), this.defaultAppMenuItems.get(this.defaultAppMenuIndex).getSrvPageId() );
		// 初期表示画面の権限がない場合はサービス内で権限を持つ画面を初期表示とする
		if (spList == null || spList.size() == 0) {
			RolePageMappingDto pageDto = this.hmmaAppMenuLogic.getServicePage(
					this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), this.defaultAppMenuItems.get(this.defaultAppMenuIndex).getServiceCd());
			return pageDto.getPageId();
		} else {
			UserServiceExpDto userServiceExpDto =
				this.defaultAppMenuItems.get(this.defaultAppMenuIndex);
			return userServiceExpDto.getSrvPageId();
		}
	}

	/**
	 * セールスウェアメニュークリック処理
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 */
	public String doFinishSalesAppMenu(){

		if( null == this.hansokuUserDto.getCompanyCd() ) {
			this.hansokuUserDto = (HansokuUserDto)session.getAttribute(HmConst.HMMA_LOGIN_USER_SESSION_KEY);
		}
		if( null == this.hansokuUserDto ) {
			throw new HmmaSessionTimeoutException();
		}

		// 画面IDから権限を持つかを確認
		List<UserServicePartDto> spList =this.hmmaAppMenuLogic.getServicePages(
				this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(),
				this.salesAppMenuItems.get(this.salesAppMenuIndex).getServiceCd(), this.salesAppMenuItems.get(this.salesAppMenuIndex).getSrvPageId() );
		// 初期表示画面の権限がない場合はサービス内で権限を持つ画面を初期表示とする
		if (spList == null || spList.size() == 0) {
			RolePageMappingDto pageDto = this.hmmaAppMenuLogic.getServicePage(
					this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), this.salesAppMenuItems.get(this.salesAppMenuIndex).getServiceCd());
			//ECサイトポータルの利用権限がなく、ECサイトポータルメニューアイコンが表示されている場合はエラー画面へページ遷移する
			if(pageDto == null){
				RolePageMappingDto notPageDto = this.hmmaAppMenuLogic.getNotServicePage(
						this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(),
						this.salesAppMenuItems.get(this.salesAppMenuIndex).getServiceCd(), this.salesAppMenuItems.get(this.salesAppMenuIndex).getSrvPageId());
				return notPageDto.getPageId();
			}
			return pageDto.getPageId();
		} else {
			UserServiceExpDto userServiceExpDto =
				this.salesAppMenuItems.get(this.salesAppMenuIndex);
			return userServiceExpDto.getSrvPageId();
		}
	}

	/**
	 * グループウェアメニュークリック処理
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 */
	public String doFinishGroupAppMenu(){

		if( null == this.hansokuUserDto.getCompanyCd() ) {
			this.hansokuUserDto = (HansokuUserDto)session.getAttribute(HmConst.HMMA_LOGIN_USER_SESSION_KEY);
		}
		if( null == this.hansokuUserDto ) {
			throw new HmmaSessionTimeoutException();
		}

		// 画面IDから権限を持つかを確認
		List<UserServicePartDto> spList =this.hmmaAppMenuLogic.getServicePages(
				this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(),
				this.groupAppMenuItems.get(this.groupAppMenuIndex).getServiceCd(), this.groupAppMenuItems.get(this.groupAppMenuIndex).getSrvPageId() );
		// 初期表示画面の権限がない場合はサービス内で権限を持つ画面を初期表示とする
		if (spList == null || spList.size() == 0) {
			RolePageMappingDto pageDto = this.hmmaAppMenuLogic.getServicePage(
					this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), this.groupAppMenuItems.get(this.groupAppMenuIndex).getServiceCd());
			return pageDto.getPageId();
		} else {
			UserServiceExpDto userServiceExpDto =
				this.groupAppMenuItems.get(this.groupAppMenuIndex);
			return userServiceExpDto.getSrvPageId();
		}
	}

	/**
	 * POSメニュークリック処理
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 */
	public String doFinishPosAppMenu(){

		if( null == this.hansokuUserDto.getCompanyCd() ) {
			this.hansokuUserDto = (HansokuUserDto)session.getAttribute(HmConst.HMMA_LOGIN_USER_SESSION_KEY);
		}
		if( null == this.hansokuUserDto ) {
			throw new HmmaSessionTimeoutException();
		}

		String pageId="";
		// 画面IDから権限を持つかを確認
		List<UserServicePartDto> spList =this.hmmaAppMenuLogic.getServicePages(
				this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(),
				this.posAppMenuItems.get(this.posAppMenuIndex).getServiceCd(), this.posAppMenuItems.get(this.posAppMenuIndex).getSrvPageId() );
		// 初期表示画面の権限がない場合はサービス内で権限を持つ画面を初期表示とする
		if (spList == null || spList.size() == 0) {
			RolePageMappingDto pageDto = this.hmmaAppMenuLogic.getServicePage(
					this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), this.posAppMenuItems.get(this.posAppMenuIndex).getServiceCd());
			return pageDto.getPageId();
		} else {
			UserServiceExpDto userServiceExpDto = this.posAppMenuItems.get(this.posAppMenuIndex);
			return userServiceExpDto.getSrvPageId();
		}
	}

	/**
	 * その他表示メニュークリック処理（IE6のみの処理）
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 */
	public String doFinishEtcAppMenu(){

		if( null == this.hansokuUserDto.getCompanyCd() ) {
			this.hansokuUserDto = (HansokuUserDto)session.getAttribute(HmConst.HMMA_LOGIN_USER_SESSION_KEY);
		}
		if( null == this.hansokuUserDto ) {
			throw new HmmaSessionTimeoutException();
		}

		List<FormListDto> etcAppMenuList =
			(List<FormListDto>)this.session.getAttribute( HmConst.SESSION_ETC_APP_MENU_KEY );
		if( null == etcAppMenuList ) {
			return null;
		}

		ServiceDto serviceDto = this.hmServiceLogic.selServiceById( this.ie6EtcAppMenu );

		// 画面IDから権限を持つかを確認
		List<UserServicePartDto> spList = this.hmmaAppMenuLogic.getServicePages(
				this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(),
				serviceDto.getServiceCd(), serviceDto.getSrvPageId() );
		// 初期表示画面の権限がない場合はサービス内で権限を持つ画面を初期表示とする
		if (spList == null || spList.size() == 0) {
			RolePageMappingDto pageDto = this.hmmaAppMenuLogic.getServicePage(
					this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), serviceDto.getServiceCd());
			return pageDto.getPageId();
		} else {
			return serviceDto.getSrvPageId();
		}
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 操作マニュアルページへのURL
	 * @return
	 * @throws IOException
	 */
	public String getGoHmma00018Href() throws IOException{
		return this.hmCommonLogic.getViewUrl() + "help/page_0_serviceManual/index.html";
	}

	/**
	 * デフォルト表示メニューの名称画像[ダイナミックプロパティ]
	 * @return
	 * @throws IOException
	 */
	public String getDoFinishDefaultAppMenuSrc() throws IOException{

		UserServiceExpDto userServiceExpDto =
			this.defaultAppMenuItems.get(this.defaultAppMenuIndex);

		try {
			if( null != this.dispTargetServiceInfo && this.dispTargetServiceInfo.getServiceCd().equals( userServiceExpDto.getServiceCd() ) ) {
				return "../../../img/hmma/menu/stay_" + this.defaultAppMenuItems.get(this.defaultAppMenuIndex).getSrvMenuImg();
			} else {
				return "../../../img/hmma/menu/" + this.defaultAppMenuItems.get(this.defaultAppMenuIndex).getSrvMenuImg();
			}
		} catch( Exception e ) {
			return "../../../img/hmma/menu/" + this.defaultAppMenuItems.get(this.defaultAppMenuIndex).getSrvMenuImg();
		}
	}
	/**
	 * デフォルト表示メニューのマウスオーバー[ダイナミックプロパティ]
	 * @return
	 * @throws IOException
	 */
	public String getDoFinishDefaultAppMenuOnmouseover() throws IOException{

		String ret = null;

		ret = "this.src='" + "../../../img/hmma/menu/on_" + this.defaultAppMenuItems.get(this.defaultAppMenuIndex).getSrvMenuImg() + "'";

		return ret;
	}
	/**
	 * デフォルト表示メニューのマウスアウト[ダイナミックプロパティ]
	 * @return
	 * @throws IOException
	 */
	public String getDoFinishDefaultAppMenuOnmouseout() throws IOException{

		UserServiceExpDto userServiceExpDto =
			this.defaultAppMenuItems.get(this.defaultAppMenuIndex);

		try {

			if( null != this.dispTargetServiceInfo && this.dispTargetServiceInfo.getServiceCd().equals( userServiceExpDto.getServiceCd() ) ) {
				return "this.src='" + "../../../img/hmma/menu/stay_" + userServiceExpDto.getSrvMenuImg() + "'";
			} else {
				return "this.src='" + "../../../img/hmma/menu/" + userServiceExpDto.getSrvMenuImg() + "'";
			}
		} catch( Exception e ) {
			return "this.src='" + "../../../img/hmma/menu/" + userServiceExpDto.getSrvMenuImg() + "'";
		}
	}

	/**
	 * セールスウェアメニューの名称画像[ダイナミックプロパティ]
	 * @return
	 * @throws IOException
	 */
	public String getDoFinishSalesAppMenuSrc() throws IOException{

		UserServiceExpDto userServiceExpDto =
			this.salesAppMenuItems.get(this.salesAppMenuIndex);

		try {

			if( null != this.dispTargetServiceInfo && this.dispTargetServiceInfo.getServiceCd().equals( userServiceExpDto.getServiceCd() ) ) {
				return "../../../img/hmma/menu/stay_" + this.salesAppMenuItems.get(this.salesAppMenuIndex).getSrvMenuImg();
			} else {
				return "../../../img/hmma/menu/" + this.salesAppMenuItems.get(this.salesAppMenuIndex).getSrvMenuImg();
			}
		} catch( Exception e ) {
			return "../../../img/hmma/menu/" + this.salesAppMenuItems.get(this.salesAppMenuIndex).getSrvMenuImg();
		}
	}
	/**
	 * セールスウェアメニューのマウスオーバー[ダイナミックプロパティ]
	 * @return
	 * @throws IOException
	 */
	public String getDoFinishSalesAppMenuOnmouseover() throws IOException{

		String ret = null;

		ret = "this.src='" + "../../../img/hmma/menu/on_" + this.salesAppMenuItems.get(this.salesAppMenuIndex).getSrvMenuImg() + "'";

		return ret;
	}
	/**
	 * セールスウェアメニューのマウスアウト[ダイナミックプロパティ]
	 * @return
	 * @throws IOException
	 */
	public String getDoFinishSalesAppMenuOnmouseout() throws IOException{

		UserServiceExpDto userServiceExpDto =
			this.salesAppMenuItems.get(this.salesAppMenuIndex);

		try {

			if( null != this.dispTargetServiceInfo && this.dispTargetServiceInfo.getServiceCd().equals( userServiceExpDto.getServiceCd() ) ) {
				return "this.src='" + "../../../img/hmma/menu/stay_" + userServiceExpDto.getSrvMenuImg() + "'";
			} else {
				return "this.src='" + "../../../img/hmma/menu/" + userServiceExpDto.getSrvMenuImg() + "'";
			}
		} catch( Exception e ) {
			return "this.src='" + "../../../img/hmma/menu/" + userServiceExpDto.getSrvMenuImg() + "'";
		}
	}

	/**
	 * グループウェアメニューの名称画像[ダイナミックプロパティ]
	 * @return
	 * @throws IOException
	 */
	public String getDoFinishGroupAppMenuSrc() throws IOException{

		UserServiceExpDto userServiceExpDto =
			this.groupAppMenuItems.get(this.groupAppMenuIndex);

		try {

			if( null != this.dispTargetServiceInfo && this.dispTargetServiceInfo.getServiceCd().equals( userServiceExpDto.getServiceCd() ) ) {
				return "../../../img/hmma/menu/stay_" + this.groupAppMenuItems.get(this.groupAppMenuIndex).getSrvMenuImg();
			} else {
				return "../../../img/hmma/menu/" + this.groupAppMenuItems.get(this.groupAppMenuIndex).getSrvMenuImg();
			}
		} catch( Exception e ) {
			return "../../../img/mma/menu/" + this.groupAppMenuItems.get(this.groupAppMenuIndex).getSrvMenuImg();
		}
	}
	/**
	 * グループウェアメニューのマウスオーバー[ダイナミックプロパティ]
	 * @return
	 * @throws IOException
	 */
	public String getDoFinishGroupAppMenuOnmouseover() throws IOException{

		String ret = null;

		ret = "this.src='" + "../../../img/hmma/menu/on_" + this.groupAppMenuItems.get(this.groupAppMenuIndex).getSrvMenuImg() + "'";

		return ret;
	}
	/**
	 * グループウェアメニューのマウスアウト[ダイナミックプロパティ]
	 * @return
	 * @throws IOException
	 */
	public String getDoFinishGroupAppMenuOnmouseout() throws IOException{

		UserServiceExpDto userServiceExpDto =
			this.groupAppMenuItems.get(this.groupAppMenuIndex);

		try {

			if( null != this.dispTargetServiceInfo && this.dispTargetServiceInfo.getServiceCd().equals( userServiceExpDto.getServiceCd() ) ) {
				return "this.src='" + "../../../img/hmma/menu/stay_" + userServiceExpDto.getSrvMenuImg() + "'";
			} else {
				return "this.src='" + "../../../img/hmma/menu/" + userServiceExpDto.getSrvMenuImg() + "'";
			}
		} catch( Exception e ) {
			return "this.src='" + "../../../img/hmma/menu/" + userServiceExpDto.getSrvMenuImg() + "'";
		}
	}

	/**
	 * POSメニューの名称画像[ダイナミックプロパティ]
	 * @return
	 * @throws IOException
	 */
	public String getDoFinishPosAppMenuSrc() throws IOException{

		UserServiceExpDto userServiceExpDto =
			this.posAppMenuItems.get(this.posAppMenuIndex);

		try {

			if( null != this.dispTargetServiceInfo && this.dispTargetServiceInfo.getServiceCd().equals( userServiceExpDto.getServiceCd() ) ) {
				return "../../../img/hmma/menu/stay_" + this.posAppMenuItems.get(this.posAppMenuIndex).getSrvMenuImg();
			} else {
				return "../../../img/hmma/menu/" + this.posAppMenuItems.get(this.posAppMenuIndex).getSrvMenuImg();
			}
		} catch( Exception e ) {
			return "../../../img/hmma/menu/" + this.posAppMenuItems.get(this.posAppMenuIndex).getSrvMenuImg();
		}
	}
	/**
	 * POSメニューのマウスオーバー[ダイナミックプロパティ]
	 * @return
	 * @throws IOException
	 */
	public String getDoFinishPosAppMenuOnmouseover() throws IOException{

		String ret = null;

		ret = "this.src='" + "../../../img/hmma/menu/on_" + this.posAppMenuItems.get(this.posAppMenuIndex).getSrvMenuImg() + "'";

		return ret;
	}
	/**
	 * POSメニューのマウスアウト[ダイナミックプロパティ]
	 * @return
	 * @throws IOException
	 */
	public String getDoFinishPosAppMenuOnmouseout() throws IOException{

		UserServiceExpDto userServiceExpDto =
			this.posAppMenuItems.get(this.posAppMenuIndex);

		try {

			if( null != this.dispTargetServiceInfo && this.dispTargetServiceInfo.getServiceCd().equals( userServiceExpDto.getServiceCd() ) ) {
				return "this.src='" + "../../../img/hmma/menu/stay_" + userServiceExpDto.getSrvMenuImg() + "'";
			} else {
				return "this.src='" + "../../../img/hmma/menu/" + userServiceExpDto.getSrvMenuImg() + "'";
			}

		} catch( Exception e ) {
			return "this.src='" + "../../../img/hmma/menu/" + userServiceExpDto.getSrvMenuImg() + "'";
		}
	}

	/**
	 * その他アプリ 表示画像
	 * @return
	 */
	public String getOtherAppSrc() throws IOException {

		if( null != this.dispTargetServiceInfo && 5 < this.dispTargetServiceInfo.getUsDispOrder() ) {
			return "../../../img/hmma/menu/stay_other_" + this.dispTargetServiceInfo.getSrvMenuImg();
		} else {
			return "../../../img/hmma/menu/menu_other.png";
		}
	}
	/**
	 * その他アプリ マウスオーバー[ダイナミックプロパティ]
	 * @return
	 * @throws IOException
	 */
	public String getOtherAppOnmouseover() throws IOException{

		if( null != this.dispTargetServiceInfo && 5 < this.dispTargetServiceInfo.getUsDispOrder() ) {
			return "this.src='" + "../../../img/hmma/menu/on_other_" + this.dispTargetServiceInfo.getSrvMenuImg() + "'";
		} else {
			return "this.src='" +  "../../../img/hmma/menu/on_menu_other.png" + "'";
		}
	}
	/**
	 * その他アプリ マウスアウト[ダイナミックプロパティ]
	 * @return
	 * @throws IOException
	 */
	public String getOtherAppOnmouseout() throws IOException{

		if( null != this.dispTargetServiceInfo && 5 < this.dispTargetServiceInfo.getUsDispOrder() ) {
			return "this.src='" +  "../../../img/hmma/menu/stay_other_" + this.dispTargetServiceInfo.getSrvMenuImg() + "'";
		} else {
			return "this.src='" +  "../../../img/hmma/menu/menu_other.png" + "'";
		}
	}

	/**
	 * メニュー 管理者設定表示・非表示
	 * @return
	 */
	public String getadminSettingDispStyle() {

		if( false == this.adminFlg ) {
			return "display:none;";
		} else {
			return "display:inline;";
		}
	}

	/**
	 * ログアウト処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public String getJumpHmma00000Href() {

		// ログインURLのキーが登録されている場合
		if( false == GrStr.isBlank( this.getHansokuUserDto().getCompanyKey() ) ) {
			try {

				String hmLoginRoot = hmProp.rPropStr( "hm.login.root" );

				if( 0 <= hmLoginRoot.indexOf( "localhost:8080" ) ) {
					return "../hmma000/hmma00000.html?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&logoutFlg=true";
				}

//				return "../hmma000/hmma00000.html?companyKey=" + this.getHansokuUserDto().getCompanyKey() + "&logoutFlg=true";
				return hmLoginRoot + this.getHansokuUserDto().getCompanyKey() + "?logoutFlg=true";
			} catch( Exception e ) {
				return "../hmma000/hmma00000.html?companyKey=" + this.getHansokuUserDto().getCompanyKey() + "&logoutFlg=true";
			}
		} else {
			return "../hmma000/hmma00000.html?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&logoutFlg=true";
		}

//		// ログインURLのキーが登録されている場合
//		if( false == GrStr.isBlank( this.getHansokuUserDto().getCompanyKey() ) ) {
//			try {
//
////				String hmLoginRoot = hmProp.rPropStr( "hm.login.root" );
//
////				if( 0 <= hmLoginRoot.indexOf( "localhost:8080" ) ) {
////					return "../hmma000/hmma00000.html?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&logoutFlg=true";
////				}
////
////				return hmLoginRoot + this.getHansokuUserDto().getCompanyKey() + "?logoutFlg=true";
//
//				return "../hmma000/hmma00000.html?companyKey=" + this.getHansokuUserDto().getCompanyKey() + "&logoutFlg=true";
//			} catch( Exception e ) {
////				return "../hmma000/hmma00000.html?companyKey=" + this.getHansokuUserDto().getCompanyKey() + "&logoutFlg=true";
//				return "../hmma000/hmma00000.html?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&logoutFlg=true";
//			}
//		} else {
//			return "../hmma000/hmma00000.html?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&logoutFlg=true";
//		}

	}

	/**
	 * @return companyCd
	 */
	public Integer getLayoutCompanyCd() {
		layoutCompanyCd = this.hansokuUserDto.getCompanyCd();
		return layoutCompanyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setLayoutCompanyCd(Integer layoutCompanyCd) {
		this.layoutCompanyCd = layoutCompanyCd;
	}

	/**
	 * @return haUserId
	 */
	public String getLayoutHaUserId() {
		layoutHaUserId = this.hansokuUserDto.getHaUserId();
		return layoutHaUserId;
	}

	/**
	 * @param haUserId 設定する haUserId
	 */
	public void setLayoutHaUserId(String layoutHaUserId) {
		this.layoutHaUserId = layoutHaUserId;
	}

	/**
	 * @param adminFlg 設定する adminFlg
	 */
	public void setAdminFlg(String roleKbn) {

		if( HmConst.USER_ROLE_ADMIN.equals( roleKbn ) ) {
			this.adminFlg = true;
		} else {
			this.adminFlg = false;
		}
	}

	/**
	 * 各画面毎のヘルプファイルのパス
	 */
	public String helpFilePath;
	/**
	 * ヘルプファイルパス
	 * @return
	 */
	public String getgoHmmaHelpHref() {

		if( false == GrStr.isBlank( this.helpFilePath ) ) {
			this.helpFilePath = this.helpFilePath.replace( "\r\n", "" );
			this.helpFilePath = this.helpFilePath.replace( "\n", "" );
			this.helpFilePath = this.helpFilePath.trim();
			return this.helpFilePath;
		} else {
			return "#";
		}
	}

	/**
	 * ヘルプファイルリンク表示・非表示
	 * @return
	 */
	public boolean isLinkhelpFile() {

		if( false == GrStr.isBlank( this.helpFilePath ) ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * その他のアプリ表示・非表示
	 * @return
	 */
	public boolean isEtcAppMenu() {

//		if( null == this.etcAppMenuItems || 0 == this.etcAppMenuItems.size() ) {
//			return false;
//		} else {
//			return true;
//		}

		if( ( null == this.salesAppMenuItems || 0 == this.salesAppMenuItems.size() )
				&& ( null == this.groupAppMenuItems || 0 == this.groupAppMenuItems.size() )
				&& ( null == this.posAppMenuItems || 0 == this.posAppMenuItems.size() ) ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * セールスウェアメニュー表示・非表示
	 * @return
	 */
	public boolean isDispSalesAppMenu() {

		if( null == this.salesAppMenuItems || 0 == this.salesAppMenuItems.size() ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * グループウェアメニュー表示・非表示
	 * @return
	 */
	public boolean isDispGroupAppMenu() {

		if( null == this.groupAppMenuItems || 0 == this.groupAppMenuItems.size() ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * POSメニュー表示・非表示
	 * @return
	 */
	public boolean isDispPosAppMenu() {

		if( null == this.posAppMenuItems || 0 == this.posAppMenuItems.size() ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * IE6の判定(否)
	 * @return
	 */
	public boolean isNotIE6() {
		if( 0 <= this.getUserAgent( true ).indexOf( "MSIE 6.0" ) ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 容量制限オーバー
	 * @return
	 */
	public boolean isLimitSizeOver() {

		if (this.hansokuUserDto.getLimitSizeOverOfficeCd() != null && this.hansokuUserDto.getLimitSizeOverOfficeCd().size() > 0) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * ログインユーザアイコン
	 * @return
	 */
	public String getHaUserIconSrc() {

		if (HmConst.SEX_MAN.equals(this.getHansokuUserDto().getHaUserSex())) {
			return "../../../img/hmma090/hmma090B2/bis_man.png";
		} else if (HmConst.SEX_WOMAN.equals(this.getHansokuUserDto().getHaUserSex())) {
			return "../../../img/hmma090/hmma090B2/bis_women.png";
		} else {
			return "../../../img/hmma090/hmma090B2/bis_man_gray.png";
		}
	}

	/**
	 * 所属店舗リストの最後
	 * @return
	 */
	public boolean isEndUserOfficeDtoItems() {
		if (this.userOfficeDtoIndex == this.userOfficeDtoItems.size()-1) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ページによってheadにタグが必要な場合入れる
	 * @return
	 */
	public String getCustomHeadTag(){

		String pageId = GrFile.getFnameFromUrl( this.request.getRequestURL().toString() );

		//予約管理ページはズームを禁止する（スクロールバーがずれる）
		if(GrStr.compareString(pageId, "hmma02800.html")){
			return "<script>(function(){if ((navigator.userAgent.indexOf('Android') > 0 && navigator.userAgent.indexOf('Mobile') > 0) || navigator.userAgent.indexOf('iPod') > 0 || (navigator.userAgent.indexOf('iPhone') > 0 && navigator.userAgent.indexOf('iPad') == -1)) {document.write('');}else if(navigator.userAgent.indexOf('Android') > 0){document.write('<meta name=\"viewport\" content=\"width=device-width,initial-scale=1.0,minimum-scale=1.0,maximum-scale=1.0,user-scalable=no\" />');}else if(navigator.userAgent.indexOf('iPad') > 0){document.write('<meta name=\"viewport\" content=\"width=device-width,initial-scale=1.0,minimum-scale=1.0,maximum-scale=1.0,user-scalable=no\" />');}else{}})();</script>";
		}

		return null;
	}
}
