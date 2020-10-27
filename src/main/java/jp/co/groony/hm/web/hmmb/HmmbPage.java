/**
 *
 */
package jp.co.groony.hm.web.hmmb;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLDecoder;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmPage;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.RedirectScope;

/**
 * ページクラスのサブシステム階層スーパークラス
 * [Hmmbサブシステム]
 * @author shimajiri
 *
 */
public abstract class HmmbPage extends HmPage {

	/**
	 * 販売促進ユーザ（ログイン者）
	 * ※本コンポーネントはセッションスコープです。
	 */
	protected HansokuUserDto hansokuUserDto;

	/**
	 * 会社コード(セッションタイムアウト用)
	 */
	@RedirectScope
	public Integer sessionCompanyCd;

	/**
	 * HttpSession
	 * @author shimajiri
	 */
	public HttpSession session;

	/**
	 * HttpServletResponse
	 * @author shimajiri
	 */
	public HttpServletResponse response;

	/**
	 * HttpServletRequest
	 * @author shimajiri
	 */
	public HttpServletRequest request;

//	/**
//	 *
//	 */
//	@SubapplicationScope
//	public String icoAccount;
//	/**
//	 *
//	 */
//	@SubapplicationScope
//	public String icoFolder;
//	/**
//	 *
//	 */
//	@SubapplicationScope
//	public String icoNewMail;
//	/**
//	 *
//	 */
//	@SubapplicationScope
//	public String icoSituation;
//	/**
//	 *
//	 */
//	@SubapplicationScope
//	public String icoComment;
//	/**
//	 *
//	 */
//	@SubapplicationScope
//	public String icoClip;
//	/**
//	 *
//	 */
//	@SubapplicationScope
//	public String icoReceive;
//	/**
//	 *
//	 */
//	@SubapplicationScope
//	public String ico00;
//	/**
//	 *
//	 */
//	@SubapplicationScope
//	public String ico01;
//	/**
//	 *
//	 */
//	@SubapplicationScope
//	public String ico02;
//	/**
//	 *
//	 */
//	@SubapplicationScope
//	public String ico03;
//	/**
//	 *
//	 */
//	@SubapplicationScope
//	public String ico04;
//	/**
//	 *
//	 */
//	@SubapplicationScope
//	public String ico05;
//	/**
//	 *
//	 */
//	@SubapplicationScope
//	public String ico06;
//	/**
//	 *
//	 */
//	@SubapplicationScope
//	public String ico07;
//	/**
//	 *
//	 */
//	@SubapplicationScope
//	public String ico08;
//	/**
//	 *
//	 */
//	@SubapplicationScope
//	public String ico09;
//	/**
//	 *
//	 */
//	@SubapplicationScope
//	public String icoAsterisk;
//	/**
//	 *
//	 */
//	@SubapplicationScope
//	public String icoSharp;
//	/**
//	 *
//	 */
//	@SubapplicationScope
//	public String icoMemo;

	/**
	 *
	 */
	@RedirectScope
	public boolean logoutFlg;

	/**
	 * コンストラクタ
	 */
	public HmmbPage() {
		super();
	}

	/**
	 * 画面上部 メッセージの表示・非表示
	 * @return
	 */
	public String getMessageDispStyle() {

		if( true == this.hasMessageChk() ) {
			return "display:inline;";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 画面上部 メッセージの表示・非表示の可否
	 * @return
	 */
	public boolean isExistMsg() {

		return this.hasMessageChk();
	}

	/**
	 * 表示メッセージの有無
	 * @return
	 */
	private boolean hasMessageChk() {

		boolean dispFlg = false;
		FacesMessage[] fmArrayAll = FacesMessageUtil.getAllMessages();
		if( null != fmArrayAll && 0 < fmArrayAll.length ) {
			for( FacesMessage fm : fmArrayAll ) {
				if( null != fm.getSummary() && 0 < fm.getSummary().length() ) {
					if( 0 > fm.getSummary().indexOf( HmConst.FACES_MESSAGE_VALID_ERROR_SUMMARY )
							&& 0 > fm.getSummary().indexOf( HmConst.FACES_MESSAGE_CONVERT_ERROR_SUMMARY ) ) {
						dispFlg = true;
					}
				}
			}
		}

		if( true == FacesMessageUtil.hasMessages() && true == dispFlg ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * １ページブロックのページ数取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	protected int getPageBlockLimit(){

		//パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "defalt.pageblock.limit");
		return integerParam.intValue();
	}
	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	protected int getIniPageLimit(){

		//パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "defalt.page.limit");
		return integerParam.intValue();
	}

	public HansokuUserDto getHansokuUserDto() {
		return hansokuUserDto;
	}

	public void setHansokuUserDto(HansokuUserDto hansokuUserDto) {
		this.hansokuUserDto = hansokuUserDto;
	}

	/**
	 * ファイルダウンロード処理
	 * @throws IOException
	 */
	protected void dlFile( final String fileName, final String pfilePath ) throws IOException {

		// 拡張子
		String ext = GrFile.getExtention( fileName );
		// ファイルパス
		String filePath = pfilePath + File.separator + fileName;
		// ダウンロード時のファイル名
		String dlFileName =
			GrDate.getSysDateTimeStr("yyMMddHHmmssSSS");

		// 10/12/16 ootsubo hmmbにPCブラウザの判別は不要だが、デバッグ時の為に処理を残す。
		if( 0 <= this.getUserAgent( true ).toLowerCase().indexOf( "safari" )
				&& 0 > this.getUserAgent( true ).toLowerCase().indexOf( "chrome" ) ) {

			// Safariの場合
			this.response.setContentType( "binary/octet-stream" );
		} else if( 0 <= this.getUserAgent( true ).toLowerCase().indexOf( "kddi" ) ) {

			// ezwebの場合
//			this.response.setContentType( "application/octet-stream" );
//			this.dlFileAuMobile( filePath );
//			return;
		} else {

			// その他
			this.response.setContentType( "application/octet-stream" );
		}

		// http content-disposition ヘッダーを初期化し、
		// 添付ファイルと既定のファイル名を指定
		String disHeader = "Attachment;Filename=\"" + dlFileName + "." + ext + "\"";
		String ret = this.getEncodedStringByBrowser( URLDecoder.decode( fileName , "utf-8" ) );
		if( false == GrStr.isBlank( ret ) ) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader( "Content-Disposition", disHeader );

		// ファイルをバイト単位で応答オブジェクトに転送
		File fileToDownload = new File( filePath );
		FileInputStream fileInputStream = new FileInputStream( fileToDownload );
		OutputStream out = this.response.getOutputStream();

		int i;
		IOException iOException = null;
		try {
			while( ( i = fileInputStream.read() ) != -1 ) {
				out.write(i);
			}

		} catch( IOException e ) {

			iOException = e;

		} finally {

			// 入出力ストリームを閉じる
			fileInputStream.close();
			out.close();

			if( null != iOException ) {
				throw iOException;
			}

			// レスポンス出力が完了したことを通知する
			final FacesContext context = FacesContext.getCurrentInstance();
			context.responseComplete();
		}
	}

	/**
	 * ユーザエージェントを返す
	 * @param allLength
	 * 		   false:100文字目までを返す
	 * 　　　　true :全lengthで返す
	 * @return
	 */
	protected String getUserAgent( final boolean allLength ){
		String agent = request.getHeader("user-agent");

		if (!GrStr.isBlank(agent)) {

			if( true == allLength ) {
				return agent;
			} else {
				if (agent.length() > 100) {
					return agent.substring(0, 100);
				} else {
					return agent;
				}
			}
		} else {
			return "";
		}
	}

	/**
	 * 画面に必要なパラメータをURLに追加。
	 * (jsessionidも付加する。)
	 * @throws IOException
	 *
	 */
	protected String getUrlDefaultParamHmmb() {

		return ";jsessionid=" + this.request.getRequestedSessionId() +
				"?sessionCompanyCd=" + this.getHansokuUserDto().getCompanyCd() +
				"&ts=" + GrDate.getSysDateTimeStr("yyyyMMddHHmmsss");
	}

//	/**
//	 * 絵文字コード
//	 */
//	public void setIco(final HttpServletRequest request){
//		// ユーザエージェント
//		String agent = request.getHeader("user-agent");
//		// docomo
//		if( agent.matches( ".*DoCoMo.*" ) ){
//
//			this.icoAccount	= "&#xE6D3;";
//			this.icoFolder	= "&#xE683;";
//			this.icoNewMail	= "<font color='#2752c0'>&#xE6CF;</font>";
//			this.icoSituation = "&#xE6FB;";
//			this.icoComment	= "&#xE691;";
//			this.icoClip = "&#xE730;";
//			this.icoReceive	="&#xE735;";
//			this.ico00 = "<font color='#333333'>&#xE6EB;</font>";
//			this.ico01 = "<font color='#333333'>&#xE6E2;</font>";
//			this.ico02 = "<font color='#333333'>&#xE6E3;</font>";
//			this.ico03 = "<font color='#333333'>&#xE6E4;</font>";
//			this.ico04 = "<font color='#333333'>&#xE6E5;</font>";
//			this.ico05 = "<font color='#333333'>&#xE6E6;</font>";
//			this.ico06 = "<font color='#333333'>&#xE6E7;</font>";
//			this.ico07 = "<font color='#333333'>&#xE6E8;</font>";
//			this.ico08 = "<font color='#333333'>&#xE6E9;</font>";
//			this.ico09 = "<font color='#333333'>&#xE6EA;</font>";
//			this.icoAsterisk = "<font color='#333333'>[*]</font>";
//			this.icoSharp = "<font color='#333333'>[#]</font>";
//			this.icoMemo = "<font color='#333333'>&#xE689;</font>";
//
//		}
//		// au
//		else if( agent.matches( ".*KDDI.*|.*UP\\.Browser.*" ) ){
//
//			this.icoAccount	= "<img localsrc='129'/>";
//			this.icoFolder	= "<img localsrc='79'/>";
//			this.icoNewMail	= "<img localsrc='151'/>";
//			this.icoSituation = "<img localsrc='2'/>";
//			this.icoComment	= "<img localsrc='86'/>";
//			this.icoClip = "<img localsrc='143'/>";
//			this.icoReceive	= "<img localsrc='154'/>";
//			this.ico00 = "<img localsrc='325'/>";
//			this.ico01 = "<img localsrc='180'/>";
//			this.ico02 = "<img localsrc='181'/>";
//			this.ico03 = "<img localsrc='182'/>";
//			this.ico04 = "<img localsrc='183'/>";
//			this.ico05 = "<img localsrc='184'/>";
//			this.ico06 = "<img localsrc='185'/>";
//			this.ico07 = "<img localsrc='186'/>";
//			this.ico08 = "<img localsrc='187'/>";
//			this.ico09 = "<img localsrc='188'/>";
//			this.icoAsterisk = "[*]";
//			this.icoSharp = "[#]";
//			this.icoMemo = "<img localsrc='103'/>";
//
//		}
//		// j-phone・vodafone・softbank
//		else if( agent.matches( ".*J-PHONE.*|.*SoftBank.*|.*Vodafone.*" ) ){
//
//			this.icoAccount	= "&#xE03F;";
//			this.icoFolder	= "&#xE11E;";
//			this.icoNewMail	= "&#xE102;";
//			this.icoSituation = "&#xE021;";
//			this.icoComment	= "&#xE057;";
//			this.icoClip = "&#xE112;";
//			this.icoReceive	="&#xE101;";
//			this.ico00 = "&#xE225;";
//			this.ico01 = "&#xE21C;";
//			this.ico02 = "&#xE21D;";
//			this.ico03 = "&#xE21E;";
//			this.ico04 = "&#xE21F;";
//			this.ico05 = "&#xE220;";
//			this.ico06 = "&#xE221;";
//			this.ico07 = "&#xE222;";
//			this.ico08 = "&#xE223;";
//			this.ico09 = "&#xE224;";
//			this.icoAsterisk = "[*]";
//			this.icoSharp = "[#]";
//			this.icoMemo = "&#xE301;";
//		}
//
//	}

}
