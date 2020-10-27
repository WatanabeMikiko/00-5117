/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.io.IOException;

import jp.co.groony.hm.dto.TentativeReservationDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 予約管理-新規会員ダイアログ（仮予約）
 * @author mcea-yamada
 */
public class Hmma02818Page extends Hmma028RegistKokyakuPage {


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * メールテキスト
	 */
	@PageScope
	public String mailText;

	/**
	 * キャンセルフラグ
	 */
	@PageScope
	public Boolean cancelFlag;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws IOException, Exception {
		super.initialize();

		TentativeReservationDto reservationDto = this.hmma028RegistKokyakuLogic.selectTentativeReservation(this.reservationCd);
		//予約取得できなかった場合
		if(reservationDto == null){
			//ダイアログウィンドウを閉じる
			this.windowCloseFlg = true;
			return null;
		}
		this.kyaNameSei = reservationDto.getKokyakuLastName();
		this.kyaNameMei = reservationDto.getKokyakuFirstName();
		this.kyaFurigana = reservationDto.getKokyakuFurigana();
		this.cancelFlag = reservationDto.getCancelFlag();
		// メール
		if(reservationDto.getCancelFlag()) {
			this.mailText = reservationDto.getCancelMailText();
		} else {
			this.mailText = reservationDto.getMailText();
		}

		return null;
	}

	/**
	 * 新規会員ダイアログへ
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="reservationDialogKbn,officeCd,termId,haUserId,haUserName,openDate,selectTime,tentativeFlg,reservationCd,reservationFrameKbn")
	public Class doHmma02818(){
		return Hmma02818Page.class;
	}

	/**
	 * 予約編集へ
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="reservationDialogKbn,officeCd,termId,haUserId,haUserName,openDate,selectTime,kokyakuCd,tentativeFlg,reservationCd,reservationFrameKbn")
	public Class doNext(){
		return Hmma02817Page.class;
	}
/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
}
