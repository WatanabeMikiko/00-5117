/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma000;

import jp.co.groony.hm.web.hmma.HmmaPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 顧客子画面
 * @author h.yamada
 *
 */
public class Hmma0001Page extends HmmaPage {

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma000_hmma0001";

	/**
	 * 権限-住所の閲覧
	 */
	@PageScope
	public boolean doHmma000AddrRefAuthFlg;

	/**
	 * 権限-メールアドレスの閲覧
	 */
	@SubapplicationScope
	public boolean doHmma000MailRefAuthFlg;

	/**
	 * 権限設定
	 */
	protected void setAuthority(){
		this.doHmma000AddrRefAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma000AddrRef-999");
		this.doHmma000MailRefAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma000MailRef-999");
	}
}
