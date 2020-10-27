/**
 * @author shimajiri;2010/09/10
 */
package jp.co.groony.hm.web.hmmb.hmmb016;

import java.io.IOException;

import jp.co.groony.hm.HmConst;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 送信内容確認
 * @author shimajiri;2010/09/10
 *
 */
public class Hmmb01604SendPage extends Hmmb016Page{

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * To
	 * @author shimajiri;2010/09/10
	 */
	@SubapplicationScope
	public String mtToAddress;

	/**
	 * Cc
	 * @author shimajiri;2010/09/10
	 */
	@SubapplicationScope
	public String mtCcAddress;

	/**
	 * Bcc
	 * @author shimajiri;2010/09/10
	 */
	@SubapplicationScope
	public String mtBccAddress;

	/**
	 * 件名
	 * @author shimajiri;2010/09/10
	 */
	@SubapplicationScope
	public String subject;

	/**
	 * 本文
	 */
	@SubapplicationScope
	public String smdBodyText;
	
	/**
	 * 署名
	 */
	@SubapplicationScope
	public String signatureText;

	/**
	 * 本文(署名を付加したもの)
	 */
	@SubapplicationScope
	public String smdTextSend;

	/**
	 * 本文
	 */
	@SubapplicationScope
	public String smdText;

	/**
	 * 下書きメール番号
	 */
	@SubapplicationScope
	public Integer ssmNo;

	/**
	 * CCで自分にメールを送信するかどうかの判断フラグ
	 */
	@SubapplicationScope
	public boolean selfSendFlg;

	/**
	 * 返信フラグ
	 * 返信時に送信画面で使用する
	 */
	@SubapplicationScope
	public boolean reFlg;

	/**
	 * 返信対象のメールを[処理済み]に設定するフラグ
	 */
	@SubapplicationScope
	public boolean reMailStatusChangeFlg;

	/**
	 * 開封確認要求フラグ
	 */
	@SubapplicationScope
	public boolean confirmOpenFlg;

	/*----------------------------------------------*/
	/* 画面定数										*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri:2010/09/10
	 */
	public transient Hmmb01604SendLogic hmmb01604SendLogic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/09/10
	 * @return
	 */
	public Class initialize() {
		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2010/09/10
	 * @return
	 */
	public Class prerender() {
		// FROM名称
		this.fromNameDisp = 
			this.hmmb01604SendLogic.fromName( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );

		return null;
	}

	/**
	 * 送信
	 * @author shimajiri;2010/09/10
	 * @return
	 */
	public Class doSender() throws Exception {
		// 本文と署名を結合する
		this.smdTextSend = this.smdBodyText + "\n\n\n" + ( this.signatureText == null ? "" : this.signatureText );
		// 送信
		this.mailSendErrorMsgNo = this.hmmb01604SendLogic.mailSend( this, this.hansokuUserDto );
		// 下書きメールを送信した場合
		if( null != this.ssmNo ) {
			// 下書きメール削除
			this.hmmb01604SendLogic.deleteSaveMail( this, this.hansokuUserDto );
			// 下書きメール番号を初期化
			this.ssmNo = null;
		}
		
		this.selfSendFlg = false;
		
		// 10/12/03 ootsubo メール送信後は、フォルダ一覧画面に遷移するよう修正。
		// 要望次第では、返信の際は、直前に表示していたフォルダのメール一覧画面に遷移するよう修正する。
//		// 受信フォルダに設定
//		this.selMpfNo = 
//			this.hmmb01604SendLogic.mailProFolderDao.selectByMpfName(
//					this.getHansokuUserDto().getCompanyCd(), this.selMpaNo, HmConst.MP_STD_FOLDER_REC);
//		return Hmmb01602Page.class;
		return Hmmb01601Page.class;
	}
	
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/*---------------Link変更-----------------------*/
	/**
	 * アカウントメニュー
	 * @author shimajiri;2010/09/10
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb01601Href() throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01601.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo;
	}

	/**
	 * メインメニュー
	 * @author shimajiri;2010/09/02
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb00001Href()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb000/hmmb00001.html"
		+ this.getUrlDefaultParamHmmb();
	}
	
	/**
	 * HMMB用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMB_LAYOUT_HTML;
	}
}
