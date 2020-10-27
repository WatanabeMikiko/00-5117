package jp.co.groony.hm.web.hmml.hmml020;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml000.Hmml00000Page;

/**
 * LiveMembersアプリ エラー画面
 * @author shirokawa
 */
public class Hmml02000Page extends Hmml00000Page {

	@Override
	public Class<? extends HmmlPage> initialize() {
		return null;
	}

	@Override
	public Class<? extends HmmlPage> prerender() {
		return null;
	}

	public String getLayout() {
		return HmConst.HMML_APP_LAYOUT_HTML;
	}

}
