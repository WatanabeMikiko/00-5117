package jp.co.groony.hm.web.hmmb.hmmb016;

import java.io.IOException;

import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 添付ファイル表示画面
 * @author ootsubo
 */
public class Hmmb01607Page extends Hmmb016Page {
	
	@SubapplicationScope
	public String dataPath;
	
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws IOException {
		
		return null;
	}
	
	/**
	 * 画像表示サーブレットのパス
	 * @return
	 */
	public String getAttachDataSrc() {
		
		return "./hmmb01606.html?ts=" + GrDate.getSysDateTimeStr("yyyyMMddHHmmsss");
	}
}
