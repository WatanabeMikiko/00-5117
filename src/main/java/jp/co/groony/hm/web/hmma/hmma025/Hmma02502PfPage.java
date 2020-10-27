/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma025;


/**
 * RF値設定ダイアログ（親フレーム）
 * 
 * @author shirokawa
 *
 */
public class Hmma02502PfPage extends Hmma025Page{

/*----------------------------------------------*/
/* 親画面からの入力パラメータ					*/
/*----------------------------------------------*/	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 */
	public Class initialize() {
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
	public String gethmma02502IfframeSrc(){
		return "./hmma02502If.html?schTenpoGroup=" + this.schTenpoGroup + "&rfvFDays=" + this.rfvFDays.toString() + "&newwindow=true";
	}
}
