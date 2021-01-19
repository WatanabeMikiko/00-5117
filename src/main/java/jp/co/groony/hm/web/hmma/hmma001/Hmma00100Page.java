/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

/**
 * ユーザ一覧
 * @author ootsubo
 *
 */
public class Hmma00100Page extends Hmma001Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00100Logic hmma00100Logic;

	/**
	 * ユーザ削除失敗フラグ
	 */
	@PageScope
	public boolean userDeleteFail;

	/**
	 * ユーザ削除対象ユーザ名
	 */
	@PageScope
	public String userDeleteName;

	/**
	 * ユーザ一覧のインデックス
	 */
	public int haUserIndex;

	/**
	 * ユーザ名
	 */
	@SubapplicationScope
	public String haUserName;

	/**
	 * １会社につき一人の管理ユーザを示すフラグ
	 */
	public boolean haAdminUserFlg;

	/**
	 * 販促ユーザグループ名
	 */
	@SubapplicationScope
	public String haUserGrpName;

	/**
	 * 役割区分名称
	 */
	@SubapplicationScope
	public String roleKbnText;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit00100Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit00100Index;

	/**
	 * ユーザID
	 * 編集画面・権限設定画面へ引き渡す
	 */
	@SubapplicationScope
	public String haUserIdReg;

	/**
	 * ユーザグループコード
	 * 権限設定画面へ引き渡す
	 */
	@SubapplicationScope
	public Integer haUserGrpCd;

	/**
	 * 所属店舗グループNO
	 */
	@SubapplicationScope
	public Integer syozokuGroupNo;

	/**
	 * 上位店舗グループNO
	 */
	@SubapplicationScope
	public Integer upperGroupNo;

	/**
	 * 店舗グループ名
	 */
	@SubapplicationScope
	public String tenpoGroupName;

	/**
	 * RINXフィード投稿閲覧範囲
	 */
	@SubapplicationScope
	public String rinxFeedTenpoGroupName;

	/**
	 * 幹部フラグ
	 */
	@SubapplicationScope
	public boolean executiveFlg;

	/**
	 * 登録上限数
	 */
	@PageScope
	public int comAppCnt;

	/**
	 * 現在登録されているユーザ数
	 */
	@PageScope
	public int haUserCnt;

	/**
	 * 店舗グループを残す会社のフラグ
	 */
	@PageScope
	public boolean tenpogroupCompany;

/*----------------------------------------------*/
/* 検索条件										*/
/*----------------------------------------------*/
	/**
	 * ユーザグループリスト
	 */
	@SubapplicationScope
	public List<FormListDto> haUserGrpCdSerachItems;

	/**
	 * 役割
	 */
	@SubapplicationScope
	public List<FormListDto> roleKbnSearchItems;

	/**
	 * 店舗グループ
	 */
	@SubapplicationScope
	public List<FormListDto> tenpoGroupNoSearchItems;

	/**
	 * フィード投稿閲覧範囲（検索条件）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> rinxFeedRenpoGroupNoSearchItems;

	/**
	 * 幹部フラグ（検索条件）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> executiveFlgSearchItems;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00100;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00100;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00100;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00100;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00100;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//ユーザ削除失敗フラグ
		this.userDeleteFail = false;

		//１ページのデータ件数リストの設定
		this.pageLimit00100Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		this.getSearchCondtion();

		this.haUserSerch(false);

		//店舗グループを残す会社のフラグの設定
//		this.tenpogroupCompany = false;
//		try {
//			String[] customizeTenpogroupCompanyCdList = this.hmProp.rPropStr(HmConst.HMMA_TENPOGROUP_COMPANY_PROPKEY).split(",");
//			for(String customizeTenpogroupCompanyCd : customizeTenpogroupCompanyCdList){
//				Integer cCompanyCd = Integer.parseInt(customizeTenpogroupCompanyCd);
//				if(this.hansokuUserDto.getCompanyCd().equals(cCompanyCd)){
//					//店舗グループ機能あり
//					this.tenpogroupCompany = true;
//					break;
//				}
//			}
//		} catch(Exception e) {
//			//店舗グループ機能なし
//			this.tenpogroupCompany = false;
//		}
		this.tenpogroupCompany = this.isTenpoGroupCompany();

		return null;
	}

	/**
	 * 検索条件入力項目取得
	 *
	 */
	private void getSearchCondtion() {

		// ユーザグループリストを取得
		this.haUserGrpCdSerachItems =
			this.hmHaUserGroupLogic.getHaUserGrpList( this.hansokuUserDto.getCompanyCd() );

		// 役割リスト取得
		this.roleKbnSearchItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_USER_ROLE );

		// 店舗グループNOリスト取得
		this.tenpoGroupNoSearchItems =
			this.tenpoGroupLogic.getTenpoGroupLis(
					this.hansokuUserDto.getCompanyCd(),
					this.hansokuUserDto.getHaUserId(), true, true, true);

		//フィード投稿閲覧範囲（検索条件）リスト設定
		this.rinxFeedRenpoGroupNoSearchItems = this.tenpoGroupNoSearchItems;
		//幹部フラグ（検索条件）リスト設定
		this.executiveFlgSearchItems = this.hmCommonLogic.getFormList(this.hmCommonLogic.getIntegerParam(null, null, HmConst.COMPANY_CODE_RINX) , HmConst.HCD_KANBU_FLG );
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// 登録上限数・現在登録されているユーザ数取得
		this.comAppCnt = this.hmma00100Logic.getComAppCnt( this.hansokuUserDto.getCompanyCd() );
		this.haUserCnt = this.hmma00100Logic.getHaUserCnt( this.hansokuUserDto.getCompanyCd() );

		return null;
	}

	/**
	 * ユーザ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void haUserSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//初期検索
		if(GrStr.isBlank(this.sortType00100)){
			//デフォルトソートはスタッフ表示順及びユーザ名の昇順
			if(isSpredUserDispOrder()){
				this.sortType00100 = HmConst.SORT_HA_USER_DSP_ORDER_ASC;
			}else {
				this.sortType00100 = HmConst.SORT_HA_USERNAME_ASC;
			}
		}

		Integer grpCd = null == this.haUserGrpCdSerach ? null : Integer.valueOf( this.haUserGrpCdSerach );

		// 全件数取得
		this.allDataCnt =
			this.hmma00100Logic.selectHaUserAllCnt(this, grpCd);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		if(tenpoGroupNoSearch == null){
			//店舗グループが未選択になった場合ソート設定
			if(isSpredUserDispOrder()){
				this.sortType00100 = HmConst.SORT_HA_USER_DSP_ORDER_ASC;
			}else {
				this.sortType00100 = HmConst.SORT_HA_USERNAME_ASC;
			}
		}

		// ユーザ一覧の取得（ページ単位）
		this.haUserItems = this.hmma00100Logic.selectHaUser(this, grpCd);

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00100 == null ? 0 : this.page00100;
		this.clkPrevFlg = this.clkPrevFlg00100 == null ? false : this.clkPrevFlg00100;
		this.clkNextFlg = this.clkNextFlg00100 == null ? false : this.clkNextFlg00100;
		this.clkLastFlg = this.clkLastFlg00100 == null ? false : this.clkLastFlg00100;
		this.lastPageNum = this.lastPageNum00100 == null ? 0 : this.lastPageNum00100;

		this.page00100 = null;
		this.clkPrevFlg00100 = null;
		this.clkNextFlg00100 = null;
		this.clkLastFlg00100 = null;
		this.lastPageNum00100 = null;
	}

	/**
	 * 検索ボタン処理
	 */
	public Class<?> doSerch() {

		// データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.haUserSerch(true);

		return null;
	}

	/**
	 * ユーザ削除処理
	 * @return
	 */
	public Class<?> doDelete() throws IOException {

		if( null == this.haUserItems.get( haUserIndex ) ) {
			return null;
		}
		HansokuUserDto haUserDto =
			this.haUserItems.get( haUserIndex );

		this.haUserIdReg = haUserDto.getHaUserId();

		// 既に存在しないユーザの場合はSRuntimeExceptionをthrowする。
		// （削除後にブラウザの戻るボタン等で戻り、画面には表示されているがデータは無い場合等）
		HansokuUserDto dto =
			this.hmma00100Logic.selectHaUser( this.getHansokuUserDto().getCompanyCd(), this.haUserIdReg );
		if( null == dto ) {
			throw new SRuntimeException("Wapp0002");
		}

		// ユーザ削除
		this.userDeleteFail = true;
		this.userDeleteName = haUserDto.getHaUserName();

		int cnt = this.hmma00100Logic.doDelete( haUserDto );

		//ユーザ削除成功
		this.userDeleteFail = false;

		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());

		// 再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.haUserSerch(true);

		return null;
	}

	/**
	 * 責任者設定
	 * @return
	 */
	public Class<?> doUpdateAdministrator() {

		if( null == this.haUserItems.get( haUserIndex ) ) {
			return null;
		}
		HansokuUserDto haUserDto =
			this.haUserItems.get( haUserIndex );

		this.haUserIdReg = haUserDto.getHaUserId();

		// 既に存在しないユーザの場合はSRuntimeExceptionをthrowする。
		// （削除後にブラウザの戻るボタン等で戻り、画面には表示されているがデータは無い場合等）
		HansokuUserDto dto =
			this.hmma00100Logic.selectHaUser( this.getHansokuUserDto().getCompanyCd(), this.haUserIdReg );
		if( null == dto ) {
			throw new SRuntimeException("Wapp0002");
		}

		Integer allTenpoGroupNo = tenpoGroupLogic.getAllTenpoGroupNo(this.getHansokuUserDto().getCompanyCd());
		if (haUserDto.getTenpoGroupNo() != null && !haUserDto.getTenpoGroupNo().equals(allTenpoGroupNo)) {
			throw new SRuntimeException("Wapp1017");
		}

		// 更新
		int cnt = this.hmma00100Logic.updateAdministrator( this, haUserDto );
		//全権限付与
		this.hmma00100Logic.updateHaUserAboutFuncAll( this, haUserDto );
		this.session.setAttribute( HmConst.HMMA_LOGIN_USER_SESSION_KEY, this.hansokuUserDto );
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0002", olist.toArray());

		// 再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.haUserSerch(true);

		return null;
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 登録画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="haUserItems,haUserNameSearch,haUserGrpCdSerach,roleKbnSearch,tenpoGroupNoSearch,pageNum00100,sortType00100,pageLimit00100")
	public Class<?> doHmma00101() {

		return Hmma00101Page.class;
	}

	/**
	 * インポート画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="haUserItems,haUserNameSearch,haUserGrpCdSerach,roleKbnSearch,tenpoGroupNoSearch,pageNum00100,sortType00100,pageLimit00100")
	public Class<?> doHmma00117() {

		//2010/06/03 ikemoto インポートのウイザード化
		//return Hmma00109Page.class;
		return Hmma00117Page.class;
	}

	/**
	 * エクスポート画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="haUserItems,haUserNameSearch,haUserGrpCdSerach,roleKbnSearch,tenpoGroupNoSearch,pageNum00100,sortType00100,pageLimit00100")
	public Class<?> doHmma00110() {

		return Hmma00110Page.class;
	}

	/**
	 * 詳細画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="haUserItems,haUserIdReg,haUserNameSearch,haUserGrpCdSerach,roleKbnSearch,tenpoGroupNoSearch,pageNum00100,sortType00100,pageLimit00100")
	public Class<?> doHmma00104() {

		if( null == this.haUserItems.get( haUserIndex ) ) {
			return null;
		}
		HansokuUserDto haUserDto =
			this.haUserItems.get( haUserIndex );

		this.haUserIdReg = haUserDto.getHaUserId();

		// 既に存在しないユーザの場合はSRuntimeExceptionをthrowする。
		// （削除後にブラウザの戻るボタン等で戻り、画面には表示されているがデータは無い場合等）
		HansokuUserDto dto =
			this.hmma00100Logic.selectHaUser( this.getHansokuUserDto().getCompanyCd(), this.haUserIdReg );
		if( null == dto ) {
			throw new SRuntimeException("Wapp0002");
		}

		return Hmma00104Page.class;
	}

	/**
	 * 権限設定画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="haUserItems,haUserIdReg,haUserName,haUserGrpCd,haUserGrpName,haUserNameSearch,haUserGrpCdSerach,roleKbnSearch,tenpoGroupNoSearch,pageNum00100,sortType00100,pageLimit00100")
	public Class<?> doHmma00105() {

		if( null == this.haUserItems.get( haUserIndex ) ) {
			return null;
		}
		HansokuUserDto haUserDto =
			this.haUserItems.get( haUserIndex );

		this.haUserIdReg = haUserDto.getHaUserId();

		// 既に存在しないユーザの場合はSRuntimeExceptionをthrowする。
		// （削除後にブラウザの戻るボタン等で戻り、画面には表示されているがデータは無い場合等）
		HansokuUserDto dto =
			this.hmma00100Logic.selectHaUser( this.getHansokuUserDto().getCompanyCd(), this.haUserIdReg );
		if( null == dto ) {
			throw new SRuntimeException("Wapp0002");
		}

		this.haUserIdReg = haUserDto.getHaUserId();
		this.haUserName = haUserDto.getHaUserName();
		this.haUserGrpCd = haUserDto.getHaUserGrpCd();
		this.haUserGrpName = haUserDto.getHaUserGrpName();

		return Hmma00105Page.class;
	}

	/**
	 * グループ一覧画面への遷移
	 * @return
	 */
	@TakeOver(
			type=TakeOverType.INCLUDE,
			properties="haUserItems,haUserNameSearch,haUserGrpCdSerach,roleKbnSearch,tenpoGroupNoSearch,pageNum00100,sortType00100,pageLimit00100")
	public Class<?> doHmma00106() {
		return Hmma00106Page.class;
	}

	/**
	 * 店舗グループ一覧画面への遷移
	 * @return
	 */
	@TakeOver(
			type=TakeOverType.INCLUDE,
			properties="haUserItems,haUserNameSearch,haUserGrpCdSerach,roleKbnSearch,tenpoGroupNoSearch,pageNum00100,sortType00100,pageLimit00100,syozokuGroupNo,upperGroupNo")
	public Class<?> doHmma00113() {

		this.syozokuGroupNo = this.hansokuUserDto.getTenpoGroupNo();
		this.upperGroupNo = null;

		return Hmma00113Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma00100Page.class;
	}

/*----------------------------------------------*/
/* ソートメソッド								*/
/*----------------------------------------------*/
	/**
	 * ユーザ名ソートボタン処理
	 * @return
	 */
	public Class<?> doHaUserNameSort() {

		//データ検索
		this.sortType00100 = true == HmConst.SORT_HA_USERNAME_ASC.equals( this.sortType00100 ) ? HmConst.SORT_HA_USERNAME_DESC : HmConst.SORT_HA_USERNAME_ASC;
		this.haUserSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * ユーザグループ名ソートボタン処理
	 * @return
	 */
	public Class<?> doHaUserGrpNameSort() {

		//データ検索
		this.sortType00100 = true == HmConst.SORT_HA_USERGRP_ASC.equals( this.sortType00100 ) ? HmConst.SORT_HA_USERGRP_DESC : HmConst.SORT_HA_USERGRP_ASC;
		this.haUserSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}


/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * ユーザ名ソートボタン▲（昇順）活性・不活性
	 * @return
	 */
	public String getHaUserNameSortAscStyle(){

		return true == HmConst.SORT_HA_USERNAME_ASC.equals( this.sortType00100 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * ユーザ名ソートボタン▼（降順）活性・不活性
	 * @return
	 */
	public String getHaUserNameSortDescStyle(){

		return true == HmConst.SORT_HA_USERNAME_DESC.equals( this.sortType00100 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * ユーザグループ名ソートボタン▲（昇順）活性・不活性
	 * @return
	 */
	public String getHaUserGrpNameSortAscStyle(){

		return true == HmConst.SORT_HA_USERGRP_ASC.equals( this.sortType00100 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * ユーザグループ名ソートボタン▼（降順）活性・不活性
	 * @return
	 */
	public String getHaUserGrpNameSortDescStyle(){

		return true == HmConst.SORT_HA_USERGRP_DESC.equals( this.sortType00100 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getHaUserrowStyleClass() {
		return (this.haUserIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * ユーザ登録ボタンの活性・不活性
	 * @return
	 */
	public boolean getdoHmma00101Disabled() {

		return this.hmma00100Logic.validateUserInsert( this.hansokuUserDto.getCompanyCd() );
	}

	/**
	 * 削除ボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getdoHmma00101LinkClass() {

		if( this.getdoHmma00101Disabled() ) {
			return "btn btn_10c_disabled fleft mr2";
		} else {
			return "btn btn_10c fleft mr2";
		}
	}

	/**
	 * ユーザインポートボタンの活性・不活性
	 * @return
	 */
	public boolean getdoHmma00117Disabled() {

		return this.hmma00100Logic.validateUserInsert( this.hansokuUserDto.getCompanyCd() );
	}

	/**
	 * 削除ボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getdoHmma00117LinkClass() {

		if( this.getdoHmma00117Disabled() ) {
			return "btn btn_12c_disabled fleft mr2";
		} else {
			return "btn btn_12c fleft mr2";
		}
	}

	/**
	 * 削除ボタンの活性・不活性
	 * @return
	 */
	public boolean getdoDeleteDisabled() {

		// 役割[管理者]の場合のみ削除不可
		if( null != this.haUserItems
				&& 0 < this.haUserItems.size()
				&& null != this.haUserItems.get( this.haUserIndex ) ) {

			HansokuUserDto hansokuUserDto =
				 this.haUserItems.get( this.haUserIndex );

			if( HmConst.USER_ROLE_ADMIN.equals( hansokuUserDto.getRoleKbn() )
					&& true == hansokuUserDto.isHaAdminUserFlg() ) {

				return true;
			}
		}

		return false;
	}

	/**
	 * 削除ボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoDeleteLinkClass() {

		if (this.getdoDeleteDisabled()) {
			return "btn btn_3c_disabled fleft";
		} else {
			return "btn btn_3c fleft";
		}
	}

	/**
	 * 編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma00104LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00100Form:haUserItems:" + this.haUserIndex + ":doHmma00104');";

	}

	/**
	 * 削除ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoDeleteLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00100Form:haUserItems:" + this.haUserIndex + ":doDelete');";

	}

	/**
	 * 権限ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma00105LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00100Form:haUserItems:" + this.haUserIndex + ":doHmma00105');";

	}

	/**
	 * 責任者ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoUpdateAdministratorLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00100Form:haUserItems:" + this.haUserIndex + ":doUpdateAdministrator');";

	}

	/**
	 * ユーザ編集での削除リンク オンクリックイベント
	 * @return
	 */
	public String getdoDeleteUserLinkHref() {

		try {
			return this.hmCommonLogic.getViewUrl() + "hmma/hmma017/hmma01707.html?kyaTantouCdCond="
								+ URLEncoder.encode(this.haUserItems.get( this.haUserIndex ).getHaUserId(), "utf-8");
    	} catch( Exception e ) {
			return "";
		}
	}

	/**
	 * 権限設定ボタンの活性・不活性
	 * @return
	 */
	public boolean getdoHmma00105Disabled() {

		// 役割[管理者]の場合のみ権限設定変更不可
		if( null != this.haUserItems
				&& 0 < this.haUserItems.size()
				&& null != this.haUserItems.get( this.haUserIndex ) ) {

			HansokuUserDto hansokuUserDto =
				 this.haUserItems.get( this.haUserIndex );

			if( HmConst.USER_ROLE_ADMIN.equals( hansokuUserDto.getRoleKbn() )
					&& true == hansokuUserDto.isHaAdminUserFlg() ) {

				return true;
			}
		}

		return false;
	}

	/**
	 * 削除ボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getdoHmma00105LinkClass() {

		if (this.getdoHmma00105Disabled()) {
			return "btn btn_5c_disabled fleft";
		} else {
			return "btn btn_5c fleft";
		}
	}

	/**
	 * 責任者として設定するボタンの活性・不活性
	 * @return
	 */
	public boolean getDoUpdateAdministratorDisabled() {

		// 役割[管理者]の場合のみ権限設定変更不可
		if( null != this.haUserItems
				&& 0 < this.haUserItems.size()
				&& null != this.haUserItems.get( this.haUserIndex ) ) {

			HansokuUserDto hansokuUserDto =
				 this.haUserItems.get( this.haUserIndex );
			//管理者権限あり
			//if( HmConst.USER_ROLE_ADMIN.equals( hansokuUserDto.getRoleKbn() ) && !hansokuUserDto.isHaLoginLockFlg() ) {
			if( HmConst.USER_ROLE_ADMIN.equals( hansokuUserDto.getRoleKbn() ) ) {
				return false;
			}
		}

		return true;
	}

	/**
	 * 削除ボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoUpdateAdministratorLinkClass() {

		if (this.getDoUpdateAdministratorDisabled()) {
			return "btn btn_6c_disabled fleft";
		} else {
			return "btn btn_6c fleft";
		}
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage001('00100','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage001('00100','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage001('00100','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage001('00100','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage001('00100','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage001('00100','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit00100Items.get( this.pageLimit00100Index );

		this.pageLimit00100 = formListDto.getValue();

		//再検索
		this.haUserSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00100Form:pageLimit00100Items:" + this.pageLimit00100Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit00100Items.get( this.pageLimit00100Index );

		if( null == this.pageLimit00100 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00100 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00100 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00100;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00100;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00100 = pageLimit;
	}

	/**
	 * ユーザ登録数が上限に達している事を示す
	 * @return
	 */
	public boolean isLimitUserCount() {

		return this.hmma00100Logic.validateUserInsert( this.hansokuUserDto.getCompanyCd() );
	}

	/**
	 * POSサービス購入判断
	 * @return
	 */
	public boolean isPosOwn() {

		return this.hmmaCommonLogic.isOwn(this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_POS );
	}

	/**
	 * RINXフィード投稿閲覧範囲表示/非表示
	 * @return
	 */
	public boolean isRinxFeedTenpoGroupFlag() {
		return !GrStr.isBlank(this.haUserItems.get(haUserIndex).getRinxFeedTenpoGroupName());
	}
	/**
	 * スタッフ表示順カスタマイズ
	 * @return
	 */
	public boolean isSpredUserDispOrder() {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.SPREAD_USER_DISP_ORDER));
	}
}
