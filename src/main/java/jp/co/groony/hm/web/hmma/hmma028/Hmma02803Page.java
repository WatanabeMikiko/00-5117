/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.io.UnsupportedEncodingException;

import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 予約管理-新規会員ダイアログ
 * @author shirokawa
 */
public class Hmma02803Page extends Hmma028RegistKokyakuPage {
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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 新規会員ダイアログへ
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="reservationDialogKbn,officeCd,termId,haUserId,haUserName,openDate,selectTime,tentativeFlg,reservationCd,reservationFrameKbn,viewKbn,staffViewStartDate")
	public Class<?> doHmma02803(){
		return Hmma02803Page.class;
	}

	/**
	 * 予約編集へ
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="reservationDialogKbn,officeCd,termId,haUserId,haUserName,openDate,selectTime,kokyakuCd,tentativeFlg,reservationCd,reservationFrameKbn,insuranceKbn,insuranceKbnDisp,kokyakuRegistLinkFlag,viewKbn,staffViewStartDate")
	public Class<?> doNext(){
		return Hmma02804Page.class;
	}

	/**
	 * 決定ボタン
	 * @return
	 * @throws UnsupportedEncodingException
	 */
	public Class<?> doKyaInsert() throws UnsupportedEncodingException {
		this.kokyakuRegistLinkFlag = false;
		return super.doKyaInsert();
	}

	/**
	 * 顧客情報へボタン
	 * @return
	 * @throws UnsupportedEncodingException
	 */
	public Class<?> doKyaInsertKokyakuRegistLink() throws UnsupportedEncodingException {
		this.kokyakuRegistLinkFlag = true;
		return super.doKyaInsert();
	}

	/**
	 * 閉じる
	 * @return
	 */
	public Class<?> doClose(){
		//ダイアログウィンドウを閉じる
		this.windowCloseFlg = true;

		return null;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/


}
