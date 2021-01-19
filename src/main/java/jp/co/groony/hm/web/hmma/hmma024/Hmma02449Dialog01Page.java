/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsStocktakingDetailsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrFile;

/**
 * 承認依頼ウィンドウ
 * @author kubota
 */
public class Hmma02449Dialog01Page extends HmmaPage {
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 承認ユーザ（プルダウン）
	 */
	@PageScope
	public String authUserList;

	/**
	 * 承認ユーザ
	 */
	@PageScope
	public List<FormListDto> authUserListItems;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 承認タイトル
	 */
	@PageScope
	public String authTitle;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 承認機能コード
	 */
	public String funcCd = "0" ;

	/**
	 * 呼び出し元画面ＩＤ(ダイアログ閉じる＆再起動操作を行うとpreviousViewIdの値が活用できないため、インタフェース追加)
	 */
	public String invoker ;

	/**
	 * 商品棚卸明細リスト
	 */
	@SubapplicationScope
	public List<GoodsStocktakingDetailsDto> goodsStocktakingDetailsItems;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * ユーザリストのリスト
	 */
//	public List<HansokuUserDto> tgelItems;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02449Dialog01Logic hmma02449Dialog01Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// サービス権限の決定
		if( true == GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02442.html") ) {
			// 棚卸画面からの起動の場合
			this.funcCd = HmConst.FUNC_CD_STOCK_AUTH ;
			this.authTitle = "棚卸内容" ;
		} else if ( true == GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02447.html") ) {
			// 注文画面からの起動の場合
			this.funcCd = HmConst.FUNC_CD_ORDER_AUTH ;
			this.authTitle = "注文内容" ;
		} else if ( true == GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02449.html") ) {
			// 入庫画面からの起動の場合
			this.funcCd = HmConst.FUNC_CD_INBOUND_AUTH ;
			this.authTitle = "入庫内容" ;
		} else {
			if ( null != this.invoker ) {
				if( true == this.invoker.equals("hmma02442") ) {
					// 棚卸画面からの起動の場合
					this.funcCd = HmConst.FUNC_CD_STOCK_AUTH ;
					this.authTitle = "棚卸内容" ;
				} else if ( true == this.invoker.equals("hmma02447") ) {
					// 注文画面からの起動の場合
					this.funcCd = HmConst.FUNC_CD_ORDER_AUTH ;
					this.authTitle = "注文内容" ;
				} else if ( true == this.invoker.equals("hmma02449") ) {
					// 入庫画面からの起動の場合
					this.funcCd = HmConst.FUNC_CD_INBOUND_AUTH ;
					this.authTitle = "入庫内容" ;
				}
			}
		}

		// 承認者リスト
		FormListDto fldto ;
		// 承認者リストの設定
		ArrayList<FormListDto> formWorkList = new ArrayList<FormListDto>();

		// 承認ユーザーリストの作成
		// 責任者ユーザーの追加
		List<HansokuUserDto> adminUserList = this.hmma02449Dialog01Logic.selectHaAdminUser(this.getHansokuUserDto().getCompanyCd());
		for(HansokuUserDto adminUserInfo : adminUserList) {
			if (null != adminUserInfo) {
				fldto = new FormListDto(adminUserInfo.getHaUserName() + "(" + adminUserInfo.getHaUserId() + ")", adminUserInfo.getHaUserId());
				formWorkList.add(fldto);
			}
		}

		// 承認権限保有ユーザーの追加
		List<HansokuUserDto> authUserList = new ArrayList<HansokuUserDto>();
		if(isSpredUserDispOrder()) {
			authUserList = this.hmma02449Dialog01Logic.selectHaAuthUserCst(this.getHansokuUserDto().getCompanyCd(), this.funcCd);
		}else {
			authUserList = this.hmma02449Dialog01Logic.selectHaAuthUser(this.getHansokuUserDto().getCompanyCd(), this.funcCd);
		}
		for(HansokuUserDto authUserInfo : authUserList) {
			if (null != authUserInfo) {
				// 責任者ユーザーとして既に登録済みか確認する
				boolean duplicationFlg = false ;
				for(HansokuUserDto adminUserInfo : adminUserList) {
					if (authUserInfo.getHaUserId().equals(adminUserInfo.getHaUserId())) {
						duplicationFlg = true ;
						break ;
					}
				}

				if ( false == duplicationFlg ) {
					// 責任者ユーザーとして未登録の場合
					fldto = new FormListDto(authUserInfo.getHaUserName() + "(" + authUserInfo.getHaUserId() + ")", authUserInfo.getHaUserId());
					formWorkList.add(fldto);
				}
			}
		}

		// 承認スキップ選択肢の追加
		if( true == this.funcCd.equals(HmConst.FUNC_CD_ORDER_AUTH) ){
			fldto = new FormListDto("(承認スキップ)", HmConst.SKIP_AUTH_USER_ID );
			formWorkList.add(fldto);
		}

		// 承認ユーザーリストの設定
		this.authUserListItems = formWorkList ;

		return null;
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

		return null;
	}

	/**
	 * スタッフ表示順カスタマイズ
	 * @return
	 */
	public boolean isSpredUserDispOrder() {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.SPREAD_USER_DISP_ORDER));
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
}
