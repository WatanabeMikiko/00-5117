/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.scope.PageScope;


/**
 * 予約管理ダイアログ（親フレーム）
 *
 * @author shirokawa
 *
 */
public class Hmma02801Page extends Hmma028Page{

/*----------------------------------------------*/
/* 親画面からの入力パラメータ					*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * ダイアログウィンドウ閉じるフラグ
	 */
	@PageScope
	public boolean windowCloseFlg;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class initialize() {

		if(this.tentativeFlg) {
			// 仮予約のとき
			if(this.officeCd == null || this.haUserId == null || this.haUserName == null || this.reservationCd == null || this.openDate == null || this.selectTime == null){
				//パラメータ不正なのでダイアログを閉じる
				this.windowCloseFlg = true;
				return null;
			}
		} else {
			// 仮予約でないときパラメタ不正
			if(this.reservationDialogKbn == null){
				//パラメータ不正なのでダイアログを閉じる
				this.windowCloseFlg = true;
				return null;
			}
			else if(Hmma02801Page.RESERVATION_DIALOG_KBN_NEW.equals(this.reservationDialogKbn)){
				//新規予約はオフィスコード、担当者、日付、時間が必要
				if(this.officeCd == null || this.haUserId == null || this.haUserName == null || this.openDate == null || this.selectTime == null){
					//パラメータ不正なのでダイアログを閉じる
					this.windowCloseFlg = true;
					return null;
				}
			}
			else if(Hmma02801Page.RESERVATION_DIALOG_KBN_EDIT.equals(this.reservationDialogKbn)){
				//予約編集はオフィスコード、端末ID、予約コード、担当者が必要
				if(this.officeCd == null || this.termId == null || this.reservationCd == null || this.haUserId == null || this.haUserName == null){
					//パラメータ不正なのでダイアログを閉じる
					this.windowCloseFlg = true;
					return null;
				}
			}else{
				//パラメータ不正なのでダイアログを閉じる
				this.windowCloseFlg = true;
				return null;
			}
		}

		this.windowCloseFlg = false;
		return null;
	}
	/**
	 * @return
	 */
	public Class prerender() {
		return null;
	}

	/**
	 * インラインフレームのURL作成
	 * @return
	 */
	public String gethmma02801frameSrc() throws UnsupportedEncodingException{
		//ダイアログを閉じる場合値を返さない
		if(this.windowCloseFlg)return "";

		// 仮予約
		if(this.tentativeFlg) {
			//会員選択へ
			return "./hmma02802.html?officeCd=" + this.officeCd + "&haUserId=" + URLEncoder.encode(this.haUserId,"utf-8") +
			"&haUserName=" + URLEncoder.encode(this.haUserName,"utf-8")
			+ "&termId=" + this.termId
			+ "&reservationCd=" + this.reservationCd
			+ "&openDate=" + URLEncoder.encode(GrDate.timestampToStr(this.openDate, HmConst.FORMAT_YYYYMMDD),"utf-8")
			+ "&selectTime=" + URLEncoder.encode(this.selectTime,"utf-8")
			+ "&tentativeFlg=" + this.tentativeFlg
			+ "&staffViewStartDate=" + URLEncoder.encode(GrDate.timestampToStr(this.staffViewStartDate, HmConst.FORMAT_YYYYMMDD),"utf-8");
		}

		// 新規
		if(Hmma02801Page.RESERVATION_DIALOG_KBN_NEW.equals(this.reservationDialogKbn)){
			//会員選択へ
			return "./hmma02802.html?officeCd=" + this.officeCd + "&haUserId=" + URLEncoder.encode(this.haUserId,"utf-8") +
			"&haUserName=" + URLEncoder.encode(this.haUserName,"utf-8")
			+ "&openDate=" + URLEncoder.encode(GrDate.timestampToStr(this.openDate, HmConst.FORMAT_YYYYMMDD),"utf-8")
			+ "&selectTime=" + URLEncoder.encode(this.selectTime,"utf-8")
			+ "&staffViewStartDate=" + URLEncoder.encode(GrDate.timestampToStr(this.staffViewStartDate, HmConst.FORMAT_YYYYMMDD),"utf-8");
		}

		if(Hmma02801Page.RESERVATION_DIALOG_KBN_EDIT.equals(this.reservationDialogKbn)){
			//予約確認・編集へ
			return "./hmma02804.html?officeCd=" + this.officeCd + "&termId=" + this.termId
			+ "&reservationCd=" + this.reservationCd + "&haUserId=" + URLEncoder.encode(this.haUserId,"utf-8")
			+ "&haUserName=" + URLEncoder.encode(this.haUserName,"utf-8") + "&frameWebRegFlg=" + this.frameWebRegFlg + "&frameMissMatch=" + this.frameMissMatch
			+ "&staffViewStartDate=" + URLEncoder.encode(GrDate.timestampToStr(this.staffViewStartDate, HmConst.FORMAT_YYYYMMDD),"utf-8");
		}

		//パラメータ不正なのでダイアログを閉じる
		return "";
	}
}
