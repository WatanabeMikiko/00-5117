/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma090;



/**
 * RF値設定ダイアログ（親フレーム）
 * 
 * @author shirokawa
 *
 */
public class Hmma09050PfPage extends Hmma090Page{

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
	public String gethmma09050IfframeSrc(){
		return "./hmma09050If.html?tenpoGroup=" + this.tenpoGroup ;
	}
}
