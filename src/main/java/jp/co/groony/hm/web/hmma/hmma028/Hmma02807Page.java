package jp.co.groony.hm.web.hmma.hmma028;

import java.io.IOException;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 予約管理-電子カルテオープンダイアログ
 * @author shirokawa
 */
public class Hmma02807Page extends Hmma028Page {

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
	 * 電子カルテURI(iOSにて使用)
	 */
	@PageScope
	public String electronicChartURI;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma028_hmma02807";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02807Logic hmma02807Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() {
		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class<?> prerender() throws IOException {

		if (this.isMacOriPad()) {
			this.electronicChartURI = this.hmma02807Logic.getKarteAppLinkUrl(
					this.hansokuUserDto.getCompanyCd(), this.officeCd, this.termId, this.reservationCd, this.hansokuUserDto.getHaUserId());
		}

		return null;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

}
