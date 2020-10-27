/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;


import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.UserServiceDto;
import jp.co.groony.hm.web.hmma.hmma001.Hmma00100Page;
import jp.co.groony.hm.web.hmma.hmma002.Hmma00221Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02400Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02420Page;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * LM設定
 *
 */
public class Hmma090M4Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 権限(スタッフ管理)
	 */
	@PageScope
	public boolean doHmma090StaffAuthFlg;

	/**
	 * 権限(営業管理)
	 */
	@PageScope
	public boolean doHmma090EigyoAuthFlg;

	/**
	 * 権限(商品用設定)
	 */
	@PageScope
	public boolean doHmma090GoodsAuthFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma090M4Logic hmma090M4Logic;



/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

    	// 権限の取得
    	this.doHmma090StaffAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma090_hmma09000", "doHmma090Staff");
    	this.doHmma090EigyoAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma090_hmma09000", "doHmma090Eigyo");
    	UserServiceDto userServiceDto = this.hmma090M4Logic.getUserServiceDto(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), HmConst.SERVICE_CD_GOODS);
    	if (userServiceDto != null) {
    		this.doHmma090GoodsAuthFlg = true;
    	} else {
    		this.doHmma090GoodsAuthFlg = false;
    	}

    	//LM設定の権限
    	this.hmma090M4Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	//新規予約フォーム有効
    	this.newReservationFormFlg = this.hmma090M4Logic.isNewReservationFormFlg(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo());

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
		//権限設定
		this.setAuthority();

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * その他LiveMembersに関わる設定
	 * いずれかに権限有り
	 *
	 * @return
	 */
	public boolean isOtherAuthFlg() {

		if (this.isHaAdminUserFlgMenu() || this.doHmma090StaffAuthFlg || this.doHmma090EigyoAuthFlg || this.doHmma090GoodsAuthFlg) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ユーザ登録・編集画面遷移処理（サブメニュー）
	 * @return
	 */
	public Class<?> doFinishHmma00100() {

		return Hmma00100Page.class;
	}

	/**
	 * 自社情報の編集画面遷移処理（サブメニュー）
	 * @return
	 */
	public Class<?> doFinishHmma00221() {

		return Hmma00221Page.class;
	}

	/**
	 * 商品一覧
	 * @return
	 */
	public Class<?> doHmma02400() {

		return Hmma02400Page.class;
	}

	/**
	 * 商品グループ
	 * @return
	 */
	public Class<?> doHmma02420() {

		return Hmma02420Page.class;
	}
}
