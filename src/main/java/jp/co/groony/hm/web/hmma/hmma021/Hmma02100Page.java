/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;


import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.web.hmma.hmma017.Hmma017A0Page;

/**
 * 売上集計メニュー
 * @author matuda
 *
 */
public class Hmma02100Page extends HmmaPage {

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
	 * クレジットカード消込用表示フラグ
	 */
	@PageScope
	public boolean crDspFlg;

	/**
	 * 予約変更履歴有効
	 */
	@PageScope
	public boolean reservationChangeLogFlg;


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma021_hmma02100";

	public PosSystemManageCompanyDao posSystemManageCompanyDao;
	public PosSystemManageCompanyDto posSystemManageCompanyDto;

	/**
	 * 画面ロジック
	 */
	public transient Hmma02100Logic hmma02100Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//予約変更履歴カスタマイズ判定
		this.reservationChangeLogFlg = this.hmCommonLogic.isCustomizeReservationChangeLog(this.hansokuUserDto.getCompanyCd());

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//クレジットカード消込 表示判定
		this.crDspFlg = this.getCardReconciliationUse(this.hansokuUserDto.getCompanyCd());


		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 会計売上画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02103() {

		return Hmma02103Page.class;
	}
	/**
	 * 商品別売上画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02113() {

		return Hmma02113Page.class;
	}
//	/**
//	 * 担当別売上画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.NEVER)
//	public Class<?> doHmma02123() {
//
//		return Hmma02123Page.class;
//	}
	/**
	 * 客層別売上画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02133() {

		return Hmma02133Page.class;
	}
	/**
	 * 売上実績会計別画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02181() {

		return Hmma02181Page.class;
	}
	/**
	 * 売上実績担当別画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02183() {

		if(isCustomizeScissors()) {
			return Hmma02185Page.class;
		} else {
			return Hmma02183Page.class;
		}
	}
	/**
	 * 店舗比較表画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021A0() {

		return Hmma021A0Page.class;
	}

	/**
	 * 技術・店販売上表画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021B0() {
		return Hmma021B0Page.class;
	}

	/**
	 * 売上分配画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02191() {
		return Hmma02191Page.class;
	}

	/**
	 * 売上管理－店舗別－営業日報
	 * @return Class
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021C1() {

		return Hmma021C1Page.class;
	}

	/**
	 * 売上管理－担当別－報告
	 * @return Class
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021D1() {

		return Hmma021D1Page.class;
	}

	/**
	 * 予約変更履歴
	 * @return Class
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02148() {

		return Hmma02148Page.class;
	}

// 20140414 T.Ohuchi ADD START
	/**
	 * 売上管理－商品別－報告
	 * @return Class
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021F1() {

		return Hmma021F1Page.class;
	}
// 20140414 T.Ohuchi ADD END
	/**
	 * 売上管理－店舗来店集計表遷移
	 * @return Class
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021G0() {

		return Hmma021G0Page.class;
	}
	/**
	 * 売上管理－店舗売上推計表遷移
	 * @return Class
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021H0() {

		return Hmma021H0Page.class;
	}
	/**
	 * 売上管理－店舗売上来店総括表遷移
	 * @return Class
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021J0() {

		return Hmma021J0Page.class;
	}
//minamikawa start
	/**
	 * クレジットカード消込画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021E1() {

		return Hmma021E1Page.class;
	}
	/**
	 * クレジットカード消込使用状態取得
	 * @author t.minamikawa
	 * @param companyCd  会社コード
	 * @return
	 */
	public boolean getCardReconciliationUse(Integer companyCd) {
		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(companyCd);
		if (posSystemManageCompanyDto != null && posSystemManageCompanyDto.getCardReconciliationFlag() != null) {
			return posSystemManageCompanyDto.getCardReconciliationFlag();
		} else {
			return false;
		}
	}

//minamikawa end

	/**
	 * 店舗売上集計表－日別[モック用]
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021K0() {

		return Hmma021K0Page.class;
	}
	/**
	 * 担当別売上集計表－日別[モック用]
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021L0() {

		return Hmma021L0Page.class;
	}

	/**
	 * 専用帳票出力
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021M0() {

		return Hmma021M0Page.class;
	}

	/**
	 * 売掛金管理
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma017A0() {
		return Hmma017A0Page.class;
	}

	/**
	 * スタッフ別入金ランキング
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02187() {
		return Hmma02187Page.class;
	}

	/**
	 * 割引集計表
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021N0() {
		return Hmma021N0Page.class;
	}

	/**
	 * 請求統計表遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021O0() {

		return Hmma021O0Page.class;
	}

	/**
	 * 純売上表遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021O2() {

		return Hmma021O2Page.class;
	}


	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
