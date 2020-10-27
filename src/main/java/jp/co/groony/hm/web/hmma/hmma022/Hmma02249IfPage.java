package jp.co.groony.hm.web.hmma.hmma022;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;


/**
 * アフターフォロー分析
 * テンプレートの詳細（インラインフレーム）

 * @author kakuta
 */
public class Hmma02249IfPage extends Hmma022Page{

	/**
	 * メルマガ本文
	 */
	@SubapplicationScope
	public String afmtText;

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
}
