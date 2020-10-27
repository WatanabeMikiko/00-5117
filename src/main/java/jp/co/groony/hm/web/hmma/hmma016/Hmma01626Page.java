/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.dto.SendMailSignatureDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;



/**
 * 署名選択画面
 * @author ootsubo
 *
 */
public class Hmma01626Page extends Hmma016Page {
	
/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma016_hmma01626";
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01626Logic hmma01626Logic;
	
/*----------------------------------------------*/
/* 検索条件項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 一覧項目										*/
/*----------------------------------------------*/
	/**
	 * 署名一覧のインデックス
	 */
	public int signatureIndex;

	/**
	 * 署名一覧リスト
	 */
	@PageScope
	public List<SendMailSignatureDto> signatureItems;

	/**
	 * 署名名称
	 */
	@PageScope
	public String smsName;
	
	/**
	 * 署名内容
	 */
	@PageScope
	public String smsText;
	
	/**
	 * 一覧から選択された署名番号
	 */
	@SubapplicationScope
	public Integer selSmsNo;
	
	/**
	 * 一覧から選択された署名内容
	 */
	@SubapplicationScope
	public String selSmsText;
	
/*----------------------------------------------*/
/* 保持項目(送信画面01606の情報)				*/
/*----------------------------------------------*/
	/**
	 * TO
	 */
	@SubapplicationScope
	public String mtToAddress;
	
	/**
	 * CC
	 */
	@SubapplicationScope
	public String mtCcAddress;
	
	/**
	 * Bcc
	 */
	@SubapplicationScope
	public String mtBccAddress;
	
	/**
	 * 件名
	 */
	@SubapplicationScope
	@Required(target="doSendMail")
	public String subject;
	
	/**
	 * 本文
	 */
	@SubapplicationScope
	@Required(target="doSendMail")
	public String smdText;
	
	/**
	 * 署名
	 */
	@SubapplicationScope
	public String signature;
	
	/**
	 * 添付ファイル名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileNameItems;
	
	/**
	 * 添付ファイル名ハッシュテーブル
	 */
	@SubapplicationScope
	public Hashtable<String, Integer> attachFileNameHt;
	
	/**
	 * 添付ファイルリスト連番
	 */
	@SubapplicationScope
	public int attachIdx;
	
	/**
	 * CCで自分にメールを送信するかどうかの判断フラグ
	 */
	@SubapplicationScope
	public boolean selfSendFlg;
	
	/**
	 * 開封確認要求フラグ
	 */
	@SubapplicationScope
	public boolean confirmOpenFlg;
	
	/**
	 * メールテンプレート番号
	 */
	@SubapplicationScope
	public Integer refMptNo;
	
	/**
	 * 転送フラグ
	 */
	@SubapplicationScope
	public boolean fwFlg;
	
	/**
	 * 返信フラグ
	 * 返信時に送信画面で使用する
	 */
	@SubapplicationScope
	public boolean reFlg;
	
	/**
	 * 送信者のアプリNO
	 * 内容表示画面で設定される
	 */
	@SubapplicationScope
	public Integer initSendMpaNo;
	
	/**
	 * 下書きメールアプリ番号
	 */
	@SubapplicationScope
	public Integer ssmMpaNo;
	
	/**
	 * 下書きメール番号
	 */
	@SubapplicationScope
	public Integer ssmNo;
	
	/**
	 * 返信対象のメールを[処理済み]に設定するフラグ
	 */
	@SubapplicationScope
	public boolean reMailStatusChangeFlg;
	
	/**
	 * 選択署名No
	 * 01606 01620 01624 01626
	 */
	@SubapplicationScope
	public String selSignature;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// 画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		// 署名データ検索
		this.searchSignature();
		
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// レイアウト情報設定
//		super.prerender();
		this.clearMessages();
		
		return null;
	}
	
	/**
	 * 署名データ一覧取得処理
	 * @return
	 */
	private void searchSignature() {

		this.signatureItems = 
			this.hmma01626Logic.selectSignature( this.hansokuUserDto.getCompanyCd() );
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getsignaturerowStyleClass() {
		
		return (this.signatureIndex + 1) % 2 == 0 ? "" : "table_alt";
	}
	
	/**
	 * 署名名称オンクリックイベント
	 * @return
	 */
	public String getSmsNameLinkOnclick() {
		
		if( null == this.signatureItems || 
				0 == this.signatureItems.size() ) {
			return "self.window.close();";
		}
		
		SendMailSignatureDto sendMailSignatureDto = 
			this.signatureItems.get( this.signatureIndex );
		
		return 	"clickDecide('" + sendMailSignatureDto.getSmsNo()  + "');";
	}
	
	/**
	 * 選択ボタンオンクリックイベント
	 * @return
	 */
	public String getDoDecideLinksOnclick() {
		
		if( null == this.signatureItems || 
				0 == this.signatureItems.size() ) {
			return "self.window.close();";
		}
		
		SendMailSignatureDto sendMailSignatureDto = 
			this.signatureItems.get( this.signatureIndex );
		
		return 	"clickDecide('" + sendMailSignatureDto.getSmsNo()  + "');";
	}
	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return null;
	}
}
