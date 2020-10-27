package jp.co.groony.hm.web.hmma.hmma003;

import jp.co.groony.hm.HmConst;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;


/**
 * 表示の設定
 * @author ikemoto
 *
 */
public class Hmma00303Page extends Hmma003Page {


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * お知らせ内容(管理者入力用)
	 */
	@Length(maximum = 100 ,target="doUpdate")
	@PageScope
	public String cimMessage;

	/**
	 * お知らせ内容(一般ユーザ閲覧用)
	 */
	@PageScope
	public String cimMessageDisp;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 管理者であることを示すフラグ
	 */
	@PageScope
	public boolean adminFlg = false;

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
	public transient Hmma00303Logic hmma00303Logic;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		if (HmConst.USER_ROLE_ADMIN.equals(this.hansokuUserDto.getRoleKbn())) {
			this.adminFlg = true;
		}

		// グループウェアを契約しているかチェック
		enableGwFlg = this.hmma00303Logic.isBuyGroupWare(this.hansokuUserDto.getCompanyCd(), "3");

		// メッセージ取得
		this.cimMessage = this.hmma00303Logic.getCimMessage(this.hansokuUserDto.getCompanyCd());
		this.cimMessageDisp = this.cimMessage;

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

		return null;
	}

	/**
	 * 更新処理
	 * @return
	 */
	public Class doUpdate() {
		this.hmma00303Logic.updateCompanyInfoMessage(this.hansokuUserDto, this);
		return null;
	}


	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}



}
