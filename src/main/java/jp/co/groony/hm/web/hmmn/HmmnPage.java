/**
 * 
 */
package jp.co.groony.hm.web.hmmn;

import jp.co.groony.hm.HmPage;
import jp.co.groony.hm.dto.TantouEigyouDto;
import jp.co.groony.hm.logic.HmTantouEigyouLogic;
import jp.co.groony.hm.web.layout.hmmn.HmmnHeaderPage;

/**
 * ページクラスのサブシステム階層スーパークラス
 * [Hmmnサブシステム]
 * @author T.Anzawa
 *
 */
public abstract class HmmnPage extends HmPage {
	
	/**
	 * 担当営業ユーザ（ログイン者）
	 * ※本コンポーネントはセッションスコープです。
	 */
	protected TantouEigyouDto tantouEigyouDto;
	
	/**
	 * [レイアウト]HMMNヘッダーのPageクラス
	 */
	private HmmnHeaderPage hmmnHeaderPage;
	
	/**
	 * 担当営業処理共通ロジック
	 */
	public transient HmTantouEigyouLogic hmTantouEigyouLogic; 

	
	/**
	 * コンストラクタ
	 */
	public HmmnPage() {
		super();
		
	}

	/**
	 * １ページブロックのページ数取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	protected int getPageBlockLimit(){

		//パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(null, null, "defalt.pageblock.limit");
		return integerParam.intValue();
	}
	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	protected int getIniPageLimit(){
		
		//パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(null, null, "defalt.page.limit");
		return integerParam.intValue();
	}

	/**
	 * レイアウト情報設定
	 *
	 */
	protected void setInfoForLayout(){

		//ヘッダのログイン者名表示
		this.getHmmnHeaderPage().setTaName(this.tantouEigyouDto.getTaName());
	  
		// 不要なメッセージを消去
		this.clearMessages();
	}
	
	public HmmnHeaderPage getHmmnHeaderPage() {
		return hmmnHeaderPage;
	}

	public void setHmmnHeaderPage(HmmnHeaderPage hmmnHeaderPage) {
		this.hmmnHeaderPage = hmmnHeaderPage;
	}

	public TantouEigyouDto getTantouEigyouDto() {
		return tantouEigyouDto;
	}
	
	public void setTantouEigyouDto(TantouEigyouDto tantouEigyouDto) {
		this.tantouEigyouDto = tantouEigyouDto;
	}
}
