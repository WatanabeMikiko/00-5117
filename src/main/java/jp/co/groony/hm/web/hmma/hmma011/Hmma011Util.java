/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma011;


import jp.co.groony.util.GrStr;


/**
 * POPデザイン一覧画面
 * @author ikemoto
 *
 */
public class Hmma011Util {
	
	/**
	 * １つのタグ内で複数style属性が指定された場合にstyle属性を@区切りで一つにまとめる
	 * （javax.swing.text.html.HTMLEditorKit.ParserCallbackで複数style属性があると最後の属性しか処理できないため）
	 * 修正前：<span style="FONT-SIZE: 75px" style="font-family: ＭＳ 明朝;">
	 * 修正後：<span style="FONT-SIZE: 75px@font-family: ＭＳ 明朝;">
	 * 
	 * @param html
	 * @return 修正html
	 */
	public static String sepStyleAttr(String htmlStr) {
		
		String[] tags = htmlStr.split("<");
		String ret = "";
		
		for (int i = 0; i < tags.length; i++) {
			if (GrStr.isBlank(tags[i])) {
				continue;
			}
			//<p>タグなど属性がない場合
			if (tags[i].indexOf(" ") == -1) {
				ret += "<" + tags[i];
				continue;
			}
			String tagNm = tags[i].substring(0, tags[i].indexOf(" "));
			tags[i] = tags[i].replaceAll("STYLE", "style");
			tags[i] = tags[i].replaceAll("Style", "style");
			//styleが2つ以上含まれている
			String[] styles = tags[i].split("style=\"");
			if (styles.length >= 2) {
				String buf = "<" + tagNm + " " + "style=\""; 
				for (int n = 1; n < styles.length; n++) {
					styles[n] = styles[n].substring(0, styles[n].indexOf("\""));
					buf += styles[n] + "@";
				}
				buf = buf.substring(0, buf.lastIndexOf("@"));
				buf += "\">";
				ret += buf;
				ret += tags[i].substring(tags[i].lastIndexOf(">")+1, tags[i].length());
			} else {
				ret += "<" + tags[i];
			}
		}
		
		return ret;
	}
	
	
	
}
