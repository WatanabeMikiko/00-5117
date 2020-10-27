/**
 * 
 * @author shimajiri;2010/08/31
 */
package jp.co.groony.hm.web.hmmb.hmmb016;

import java.io.IOException;
import java.util.List;

import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.util.GrFile;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * ジョイントメール - フォルダ一覧
 * @author shimajiri;2010/08/31
 *
 */
public class Hmmb01601Page extends Hmmb016Page{

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * フォルダリスト
	 * @author shimajiri;2010/08/31
	 */
	public List<MailProFolderDto> folderItems;

	/**
	 * フォルダIndex
	 * @author shimajiri;2010/08/31
	 */
	public int folderIndex;
	
	/**
	 * フォルダ名
	 * @author shimajiri;2010/08/31
	 */
	public String mpfName;
	
	/**
	 * フォルダ内未読メール数
	 */
	public Integer notReadedCnt;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * メッセージID
	 */
	@PageScope
	public String messageId;
	
	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmmb01602Page.class);

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * メールディスク空き容量が無くなったときのメッセージ
	 */
	public static final String NO_DISK_MESSAGE = "Iapp1162";

	/**
	 * 画面ロジック
	 * @author shimajiri;2010/08/31
	 */
	public transient Hmmb01601Logic hmmb01601Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/08/31
	 * @return
	 */
	public Class initialize() throws Exception{

		this.mpaName = this.hmmb01601Logic.getMailProAppName(this.hansokuUserDto.getCompanyCd(), this.selMpaNo);
		this.doReceive();
		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2010/08/31
	 * @return
	 */
	public Class prerender() {
		
		// フォルダ取得
		this.folderItems = this.hmmb01601Logic.getMpfRowList(this.getHansokuUserDto().getCompanyCd(), this.selMpaNo);
		return null;
	}
	
	/**
	 * 受信
	 * @return
	 */
	public Class doReceive() throws IOException, MessagingException {
		
		// メール受信(ディスク容量に空きがある場合のみ)
		if( false == NO_DISK_MESSAGE.equals( this.messageId ) ) {
			
			this.ReceiveMail( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
		}
		
		return null;
	}

	/**
	 * メール受信
	 * @param companyCd
	 * @param mpaNo
	 * @throws IOException
	 * @throws MessagingException
	 */
	public void ReceiveMail( final Integer companyCd, final Integer mpaNo ) throws IOException, MessagingException {
		
		String wbootFilePath = hmProp.rPropStr( "stask.mailrec.wbootfile.path" );
   		// メール受信タスクの２重起動制御ファイルの確認
		if( true == GrFile.isExistFile( wbootFilePath ) ) {
			clog.error( "[hmma01600Page]" + "会社：" + companyCd + "　アプリ：" + mpaNo +"　メール受信タスクの２重起動制御ファイル[" + wbootFilePath + "]が存在する為、受信処理を行わない" );
			return;
		}
		
		this.hmmb01601Logic.doReceiveMail( companyCd, mpaNo );
	}
	
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/*-Link変更-------------------------------------*/
	/**
	 * ジョイントメールtop（アカウント切り替え）
	 * @author shimajiri;2010/08/31
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb01600Href()throws IOException{
		
		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01600.html"
		+ this.getUrlDefaultParamHmmb();
		
	}
	
	/**
	 * フォルダ移動
	 * @author shimajiri;2010/08/31
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb01602Href()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01602.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&selMpfNo=" + this.folderItems.get(this.folderIndex).getMpfNo()
		+ "&initPageFlg=true";
		
	}

	/**
	 * 新規メール作成
	 * @author shimajiri;2010/08/31
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb01604Href()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01604.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&ssmNo="
		+ "&mailNo=";
		
	}
	
	/**
	 * アドレス帳
	 * @author shimajiri;2010/08/31
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb01605Href()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01605.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&initPageFlg=true";
		
	}

	/**
	 * メインメニュー
	 * @author shimajiri;2010/08/31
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
	
	/**
	 * 未読件数の表示フラグ
	 * @return
	 */
	public boolean isNoReadCntDisp() {
		
		if( null == this.folderItems || 0 == this.folderItems.size() ) {
			return false;
		}
		
		if( 0 < this.folderItems.get( this.folderIndex ).getNotReadedCnt() ) {
			return true;
		}
		
		return false;
	}
}
