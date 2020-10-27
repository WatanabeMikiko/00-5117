/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;
import jp.co.groony.util.GrZip;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * メール内容の表示画面スーパークラス
 * @author ootsubo
 *
 */
public class Hmma016MailDetailPage extends Hmma016Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma016MailDetailLogic hmma016MailDetailLogic;

/*----------------------------------------------*/
/* 入力項目										*/
/*----------------------------------------------*/
/* 09/07/15 全てPageScopeだったが、
　 別ウィンドウでヘッダ情報を表示するよう修正した為、
　 一部の変数をSubapplicationScopeに変更
*/
	/**
	 * 状況リスト非表示フラグ
	 */
	@SubapplicationScope
	public boolean dispMpsListFlg;

	/**
	 * 状況番号
	 */
	@SubapplicationScope
	public String mpsNoInput;

	/**
	 * 状況リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mpsNoInputItems;

	/**
	 * 販促ユーザ(担当者)ID
	 */
	@SubapplicationScope
	public String haUserIdInput;

	/**
	 * フォルダリスト
	 */
	@SubapplicationScope
	public List<FormListDto> mpfNoInputItems;

	/**
	 * フォルダ番号
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	public String mpfNoInput;

	/**
	 * 販促ユーザ(担当者)リスト
	 */
	@SubapplicationScope
	public List<FormListDto> haUserIdInputItems;

	/**
	 * 緊急有無
	 */
	@SubapplicationScope
	public boolean emgFlgInput;

	/**
	 * 開封状況リスト
	 */
	@SubapplicationScope
	public List<FormListDto> readedStsInputItems;

	/**
	 * 開封状況
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	public String readedStsInput;

	/**
	 * コメント
	 */
	@SubapplicationScope
	@Length(maximum=5000, target="doUpdate")
	public String commentInput;

	/**
	 * 履歴表示対象アドレス
	 */
	@SubapplicationScope
	@Required
	public String histDispAddress;

	/**
	 * 履歴表示対象アドレスリスト
	 * ※送信データの内容表示時のみ使用
	 */
	@SubapplicationScope
	public List<FormListDto> histDispAddressItems;

/*----------------------------------------------*/
/* 表示項目										*/
/*----------------------------------------------*/
/* 09/07/09 全てPageScopeだったが、
　 別ウィンドウでヘッダ情報を表示するよう修正した為、
　 一部の変数をSubapplicationScopeに変更
*/
	/**
	 * 日時
	 */
	@SubapplicationScope
	public String mdDateDisp;

	/**
	 * 件名
	 */
	@SubapplicationScope
	public String subjectDisp;

	/**
	 * 宛先(TO)情報
	 * (「アドレス【名称】」の形式)
	 */
	@SubapplicationScope
	public String toInfoDisp;

	/**
	 * 宛先(CC)情報
	 * (「アドレス【名称】」の形式)
	 */
	@SubapplicationScope
	public String ccInfoDisp;

	/**
	 * 宛先(BCC)情報
	 * (「アドレス【名称】」の形式)
	 */
	@SubapplicationScope
	public String bccInfoDisp;

	/**
	 * 差出人名
	 */
	@SubapplicationScope
	public String fromNameDisp;

	/**
	 * 差出人アドレス
	 */
	@SubapplicationScope
	public String fromAddressDisp;

	/**
	 * 添付ファイル名リストのインデックス
	 */
	public int attachFileNameIndex;

	/**
	 * 添付ファイル名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileNameItems;

	/**
	 * 添付ファイル名
	 */
	@SubapplicationScope
	public String attachFileName;

	/**
	 * 本文(表示用)
	 */
	@SubapplicationScope
	public String bodyDisp;

	/**
	 * 本文(元の文字列)
	 */
	@SubapplicationScope
	public String body;

	/**
	 * 本文(text)
	 */
	@SubapplicationScope
	public String bodyText;

	/**
	 * 本文(html)
	 */
	@SubapplicationScope
	public String bodyHtml;

	/**
	 * 前のメールへのリンク表示フラグ
	 */
	@SubapplicationScope
	public boolean prevDispFlg;

	/**
	 * 次のメールへのリンク表示フラグ
	 */
	@SubapplicationScope
	public boolean nextDispFlg;

	/**
	 * 最終更新者
	 */
	@SubapplicationScope
	public String dispUpdUser;

	/**
	 * 最終更新日時
	 */
	@SubapplicationScope
	public String dispUpdDate;

/*----------------------------------------------*/
/* 保持・画面制御項目							*/
/*----------------------------------------------*/
/* 09/07/15 全てPageScopeだったが、
　 別ウィンドウでヘッダ情報を表示するよう修正した為、
　 一部の変数をSubapplicationScopeに変更
*/
	/**
	 * 選択された添付ファイルのリスト内インデックス
	 */
	public int selAttacheFileNameIndex;

	/**
	 * 添付ファイル表示フラグ（添付ファイルの有無）
	 */
	@SubapplicationScope
	public boolean appendDispFlg;

	/**
	 * アドレス帳登録許可フラグ
	 */
	@PageScope
	public boolean validateAddFlg;

	/**
	 * 送信者のアプリNO
	 * 返信・転送時に送信画面で使用する
	 */
	@SubapplicationScope
	public Integer initSendMpaNo;

	/**
	 * TO
	 * 返信・転送時に送信画面で使用する
	 */
	@SubapplicationScope
	public String mtToAddress;

	/**
	 * CC
	 * 再送時に送信画面で使用する
	 */
	@SubapplicationScope
	public String mtCcAddress;

	/**
	 * Bcc
	 * 再送時に送信画面で使用する
	 */
	@SubapplicationScope
	public String mtBccAddress;

	/**
	 * 件名
	 * 返信・転送時に送信画面で使用する
	 */
	@SubapplicationScope
	public String subject;

	/**
	 * 本文
	 * 返信・転送時に送信画面で使用する
	 */
	@SubapplicationScope
	public String smdText;

	/**
	 * 転送フラグ
	 * 転送時に送信画面で使用する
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
	 * 画面に表示するメッセージID
	 */
	@SubapplicationScope
	public String messageId;

	/**
	 * 本文部のコンテンツタイプ
	 */
	@SubapplicationScope
	public String bodyContentType;

	/**
	 * htmlメール表示許可フラグ
	 */
	@SubapplicationScope
	public boolean dispHtmlMail;

	/**
	 * ヘッダ情報ファイル パス
	 */
	@SubapplicationScope
	public String headTextPath;

	/**
	 * メール情報更新日付
	 */
	@PageScope
	public String mailDataUpdDate;

	/**
	 * エラーメッセージ番号
	 * ※直接エラーをthrowすると、
	 * replace後にメッセージが破棄されてしまう為、
	 * メッセージNoを保持して、replace後にthrowさせる為に必要。
	 * 10/06/23 replace処理がsafari以外で発生しない為、
	 * 不要と思われるが一応残しておく。
	 */
	@PageScope
	public String errorMsgNo;

	/**
	 * URL直接アクセスフラグ
	 */
	@PageScope
	public boolean directAccessFlg;

	/**
	 * 本文中メールアドレスリンククリック時に
	 * 設定される送信先アドレス
	 */
	@PageScope
	public String mailToAddress;

	/**
	 * 直リン用URL root
	 */
	@PageScope
	public String viewUrlStr;
	
	/**
	 * アカウント参照権限の有無
	 */
	@PageScope
	public boolean authFlg;
	
	/**
	 * 対象のアドレスが顧客データとして登録されているかどうか
	 * true  : 既登録
	 * false : 未登録
	 */
	public boolean realizeKokyakuFlg;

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

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {
		
		// 10/10/08 ootsubo URL直接アクセス時の為に対象アカウントの権限のチェックを行う
		this.authFlg = this.hmma016MailDetailLogic.checkMpaHaveAuthority(
				this.hansokuUserDto.getCompanyCd(), this.selMpaNo, this.hansokuUserDto.getHaUserId() );
		if( false == this.authFlg ) {
			FacesMessageUtil.addInfoMessage( "Iapp1163" );
			return null;
		}

		// 10/11/05 ootsubo 直リン用URL取得方法変更
		try {
			this.viewUrlStr = this.hmProp.rPropStr("hm.login.root");
			String[] path = this.request.getRequestURI().split( "/" );
			this.viewUrlStr += path[1] + "/" + path[2] + "/";
		} catch( Exception e ) {
			this.viewUrlStr = this.hmProp.rPropStr("hmma.webapp.view.url");
		}
		
		if( null == this.selListMpaNoItems ) {
			this.selListMpaNoItems =
				this.hmMailProAppLogic.getMpaList( this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), null, null );
		}

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		super.prerender();

		// 画面権限のチェック
		this.checkAuthority();

		// 表示対象のメール番号取得
		// 11/02/08 ootsubo 
		// キャッシュの上限を超えてブラウザの[戻る]で戻ってきた場合、
		// サーバに値が行かない状態でリダイレクトされてしまうので、
		// エラーをthrowせず、一覧画面に遷移するよう修正。
		if( false == this.getMailNo() ) {
			return Hmma01600Page.class;
		}

		// 画面遷移制御項目設定
		this.setDispInfo();

		// メール情報取得
		boolean smdFlg = this.getMailData();
		// 送信・受信の違いによる表示項目を判断する為のフラグ
		if( true == GrStr.isBlank( this.selMpfName ) ) {
			MailProFolderDto mailProFolderDto = this.hmMailProFolderLogic.getMpfDto( this.hansokuUserDto.getCompanyCd(), this.selMpaNo, this.selMpfNo );
			if( null != mailProFolderDto ) {
				this.selMpfName = mailProFolderDto.getMpfName();
			}
		}

		if( false == HmConst.MP_STD_FOLDER_SEND.equals( this.selMpfName )
				&& false == HmConst.MP_STD_FOLDER_BOX.equals( this.selMpfName )
				&& false == smdFlg) {
			this.dispMpsListFlg = true;
		} else {
			this.dispMpsListFlg = false;
		}
		// 開封状況
		if( null == this.mdDto || false == this.mdDto.isReadedFlg() ) {
			this.readedStsInput = HmConst.MAIL_READ_STS_NO;
		} else {
			this.readedStsInput = HmConst.MAIL_READ_STS_YES;
		}

		// 入力項目リスト取得
		this.setInputList( smdFlg );

		if( null != this.messageId ) {
			List<Object> olist = new ArrayList<Object>();
			olist.add(1);
			FacesMessageUtil.addInfoMessage( this.messageId, olist.toArray() );
		}
		this.messageId = null;

		// メールフォルダ一覧取得
		// 未読件数を取得する為に毎回フォルダデータを取得し直す
		this.mpfRowItems =
			this.hmma016MailDetailLogic.getMpfRowList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );

		if( false == GrStr.isBlank( this.errorMsgNo ) ) {
//			throw new SRuntimeException( this.errorMsgNo );
			FacesMessageUtil.addInfoMessage( this.errorMsgNo );
		}

		// 10/02/05 ootsubo URL直接アクセス時、JMに必要な初期データを取得・設定する。
		this.settingsInitJmData();

		return null;
	}

	/**
	 * URL直接アクセス時、JMに必要な初期データを取得・設定する。
	 *
	 */
	private void settingsInitJmData() {

		if( true == this.directAccessFlg ) {
			this.hansokuUserDto.setMailDetailDirectFlg( false );
			this.directAccessFlg = false;
			// URLクエリから受け取ったフォルダから既に移動されている場合があるので、
			// 最新のDBデータから保存フォルダ番号を取得
			this.selMpfNo = this.mdDto.getMpfNo();
//			this.mpsNo = this.mdDto.getMpsNo().toString();
			this.prevNoSideMenuFlg = true;
			int rowIdx = 0;
			for( MailProFolderRowDto mpfRowDto2 : this.mpfRowItems ) {
				int colIdx = 0;
				boolean isEnd = false;
				for( MailProFolderDto mpfColDto : mpfRowDto2.getMpfColItems() ) {
					if( mpfColDto.getMpfNo().equals( this.selMpfNo ) ) {
						this.selMpfRowIdx = rowIdx;
						this.selMpfColIdx = colIdx;
						isEnd = true;
					}
					colIdx++;
				}
				rowIdx++;
				if( true == isEnd ) {
					break;
				}
			}

			// 直接URLアクセスの場合、『前へ』・『次へ』はdisabledにする。
			this.prevDispFlg = true;
			this.nextDispFlg = true;
			this.selMailDataIndex = 0;
			this.mailDataAllCnt = 1;
			this.selRmdHistIndex = 0;
			this.rmdHistAllCnt = 1;
			this.selSmdHistIndex = 0;
			this.smdHistAllCnt = 1;
			// メールの『状況』が不特定なので、一覧に戻る際は『全て表示』による絞込みとする。
			this.mpsNo = STAT_ALL_VALUE;
		}
	}

	/**
	 * 画面権限チェック
	 *
	 */
	protected void checkAuthority() throws Exception {

		// 子クラスで実装
	}

	/**
	 * 入力項目リスト取得
	 *
	 */
	protected void setInputList( final boolean smdFlg ) throws Exception {

		// メール状況リスト取得
		this.mpsNoInputItems =
			this.hmMailProStatLogic.getMpsList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo, null );
		// 販促ユーザ(担当者)リスト取得
		this.haUserIdInputItems =
			this.hmHansokuUserLogic.getTaEigyouList( this.hansokuUserDto.getCompanyCd(), null );
		// フォルダリスト取得
		Integer mpfNo =
			this.hmma016MailDetailLogic.getNotInFolderNo( smdFlg, this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
		this.mpfNoInputItems =
			this.hmMailProFolderLogic.getMpfList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo, mpfNo );
		// 開封状況リスト
		this.readedStsInputItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_READ_STS );
	}

	/**
	 * 履歴表示対象のアドレスリストを取得
	 * @return
	 */
	protected List<FormListDto> getHistDispAddressList
	( final List<String> toList, final List<String> ccList, final List<String> bccList ) {

		Hashtable<String, String> ht = new Hashtable<String, String>();

		List<FormListDto> li = new ArrayList<FormListDto>();

		if( null != toList ) {
			for( String toAdd : toList ) {

				if( null == ht.get( toAdd ) ) {
					li.add( new FormListDto( toAdd, toAdd ) );
					ht.put( toAdd, toAdd );
				}
			}
		}
		if( null != ccList ) {
			for( String ccAdd : ccList ) {

				if( null == ht.get( ccAdd ) ) {
					li.add( new FormListDto( ccAdd, ccAdd ) );
					ht.put( ccAdd, ccAdd );
				}
			}
		}
		if( null != bccList ) {
			for( String bccAdd : bccList ) {

				if( null == ht.get( bccAdd ) ) {
					li.add( new FormListDto( bccAdd, bccAdd ) );
					ht.put( bccAdd, bccAdd );
				}
			}
		}

		return li;
	}

	/**
	 * 画面遷移制御項目設定
	 */
	protected void setDispInfo() {

		// 子クラスで実装
	}

	/**
	 * 表示対象のメール番号取得
	 * @return
	 */
	protected boolean getMailNo() {
		
		return true;

		// 子クラスで実装
	}

	/**
	 * メール情報取得
	 *
	 */
	protected boolean getMailData() throws IOException {

		// DBデータ取得
		this.mdDto = this.hmma016MailDetailLogic.getMailData( this, this.hansokuUserDto.getCompanyCd() );

		if( null == this.mdDto ) {
			return false;
		} else {
			// 開封状況更新
			if( false == this.mdDto.isReadedFlg() ) {
				this.hmma016MailDetailLogic.updateRmdReaded( this.mdDto );
				this.mdDto.setReadedFlg( true );
			}
		}
		
		// 11/03/16 ootsubo 該当のアドレスが顧客データとして既登録かどうかフラグに保持。
		this.realizeKokyakuFlg = 
			this.hmma016MailDetailLogic.isRealizeKokyakuData( this.mdDto.getCompanyCd(), this.mdDto.getAddress() );

		// 更新時の排他制御の為にhiddenでtimestampを保持
		this.mailDataUpdDate = this.mdDto.getTimestamp().toString();

		// 画面入力項目にデータを渡す
		if( null != mdDto.getMpsNo() ) {
			this.mpsNoInput = this.mdDto.getMpsNo().toString();
		} else {
			this.mpsNoInput = null;
		}
		if( null != mdDto.getHaUserId() ) {
			this.haUserIdInput = this.mdDto.getHaUserId();
		} else {
			this.haUserIdInput = this.hansokuUserDto.getHaUserId();
		}
		this.emgFlgInput = this.mdDto.isEmgFlg();
		if( null != this.mdDto.getComment() ) {
			this.commentInput = this.mdDto.getComment();
		} else {
			this.commentInput = null;
		}
		if( null != this.mdDto.getMpfNo() ) {
			this.mpfNoInput = this.mdDto.getMpfNo().toString();
		}

		// 最終更新者と日時
		this.dispUpdUser =
			this.hmma016MailDetailLogic.selectHaUserName(
					this.hansokuUserDto.getCompanyCd(), this.mdDto.getUpdUser() );
		this.dispUpdDate = GrDate.timestampToStr( this.mdDto.getTimestamp(), "yyyy年MM月dd日 HH時mm分ss秒" );

    	// メール情報格納ディレクトリパス
    	String mailDir =
    		this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			this.mdDto.getMpaNo() +
    		File.separator +
    		this.mdDto.getMpfNo() +
    		File.separator +
    		this.mdDto.getStorageFolderName() +
    		File.separator +
    		this.mailNo;

//    	// ↓09/06/25 ootsubo メール本文をテキストファイルから取得するよう修正
//    	// 本文テキストファイル取得
//		String bodyTextFilePath = mailDir + File.separator + this.mailNo + ".txt";
//		this.body = "";
//		if( true == GrFile.isExistFile( bodyTextFilePath ) ) {
//			this.body = GrFile.getTextFile( bodyTextFilePath, "utf-8" );
//		}
		// メール情報格納xmlファイルからメール情報を取得
		MailInfoDto miDto = null;
		try {
			miDto = (MailInfoDto)GrFile.deserialize( mailDir + File.separator + this.mailNo + ".xml" );
		} catch( Exception e ) {

			this.mdDateDisp = this.mdDto.getMdDateStr();					// 日時
			this.subjectDisp = GrStr.sanitizing( this.mdDto.getSubject().replace( "\r\n", "" ).replace( "\n", "" ) );	// 件名
			this.fromAddressDisp = this.mdDto.getAddress();				// 差出人アド
			this.fromNameDisp = this.mdDto.getName();						// 差出人名

			// 添付ファイル
			this.attachFileNameItems =
				GrFile.getFileNameListInDir( mailDir + File.separator + HmConst.ATTACH_FOLDER_NAME );
			// アドレス帳への登録許可判断
			this.validateAddFlg =
				this.hmma016MailDetailLogic.validateAddressAuth( this.hansokuUserDto, this.mdDto.getAddress() );

//			boolean html = GrFile.isExistFile( mailDir + File.separator + this.mailNo + ".html" );
//			// 本文部のコンテンツタイプ
//			this.bodyContentType = html == false ? HmConst.CONTENT_TYPE_PLAIN : HmConst.CONTENT_TYPE_HTML;
//			this.smdTxtFormat = html == false ? SMD_SEND_FORMAT_TEXT : SMD_SEND_FORMAT_HTML;

			return this.mdDto.isSmdFlg();
		}
    	// ↑09/06/25 ootsubo

		// 本文部のコンテンツタイプ
//		this.bodyContentType = miDto.getBodyContentType();
//		this.smdTxtFormat = HmConst.CONTENT_TYPE_PLAIN.equals( miDto.getBodyContentType() ) ? SMD_SEND_FORMAT_TEXT : SMD_SEND_FORMAT_HTML;
//		this.dispHtmlMail = HmConst.CONTENT_TYPE_PLAIN.equals( miDto.getBodyContentType() ) ? false : true;
		boolean html = GrFile.isExistFile( mailDir + File.separator + this.mailNo + ".html" );
		// 本文部のコンテンツタイプ
		this.bodyContentType = html == false ? HmConst.CONTENT_TYPE_PLAIN : HmConst.CONTENT_TYPE_HTML;
		this.smdTxtFormat = html == false ? SMD_SEND_FORMAT_TEXT : SMD_SEND_FORMAT_HTML;
		this.dispHtmlMail = html;

    	// ↓09/06/25 ootsubo メール本文をテキストファイルから取得するよう修正
    	// 本文内容取得
		this.body = "";
		String bodyTextFilePath = mailDir + File.separator + this.mailNo + ".txt";
		if( true == GrFile.isExistFile( bodyTextFilePath ) ) {
			this.bodyText = GrFile.getTextFile( bodyTextFilePath, "utf-8" );
			this.body = this.bodyText;
		} else {
			this.bodyText = "";
		}
		String bodyHtmlFilePath = mailDir + File.separator + this.mailNo + ".html";
		if( true == GrFile.isExistFile( bodyHtmlFilePath ) ) {
			this.bodyHtml = GrFile.getTextFile( bodyHtmlFilePath, "utf-8" );
			this.body = this.bodyHtml;
		} else {
			this.bodyHtml = "";
		}

		this.mdDateDisp =
			miDto.getDate() != null ? miDto.getDate() : "";					// 日時
		this.subjectDisp =
			miDto.getSubject() != null ? GrStr.sanitizing( miDto.getSubject().replace( "\r\n", "" ).replace( "\n", "" ) ) : "";	// 件名
		this.fromAddressDisp =
			miDto.getSendAddress() != null ? miDto.getSendAddress() : "";	// 差出人アド
		this.fromNameDisp =
			miDto.getSendName() != null ? miDto.getSendName() : "";			// 差出人名
		if( true == this.fromAddressDisp.equals( this.fromNameDisp ) ) {
			this.fromNameDisp = "";
		}
		// 宛先(TO)情報
		this.toInfoDisp = null;
		if( null != miDto.getToInfoList() ) {
			for( String str : miDto.getToInfoList() ) {
				if( null == this.toInfoDisp ) {
					this.toInfoDisp = str;
				} else {
					this.toInfoDisp += "、" + str;
				}
			}
		}
		this.toInfoDisp = this.toInfoDisp != null ? this.toInfoDisp : "";
		// 宛先(CC)情報
		this.ccInfoDisp = null;
		if( null != miDto.getCcInfoList() ) {
			for( String str : miDto.getCcInfoList() ) {
				if( null == this.ccInfoDisp ) {
					this.ccInfoDisp = str;
				} else {
					this.ccInfoDisp += "、" + str;
				}
			}
		}
		this.ccInfoDisp = this.ccInfoDisp != null ? this.ccInfoDisp : "";
		// 宛先(BCC)情報
		this.bccInfoDisp = null;
		if( null != miDto.getBccInfoList() ) {
			for( String str : miDto.getBccInfoList() ) {
				if( null == this.bccInfoDisp ) {
					this.bccInfoDisp = str;
				} else {
					this.bccInfoDisp += "、" + str;
				}
			}
		}
		this.bccInfoDisp = this.bccInfoDisp != null ? this.bccInfoDisp : "";

		// 本文
		if( false == GrFile.isExistFile( bodyTextFilePath )
				&& false == GrFile.isExistFile( bodyHtmlFilePath ) ) {
			this.body = miDto.getBody();
		}

		this.bodyDisp = GrStr.sanitizing( this.body );
		// ハイパーリンク設定
		this.bodyDisp = this.bodyDisp.replaceAll( HmConst.PATTERN_URL, "<a href='$0' target='_blank'>$0</a>");
		String strTemp = this.bodyDisp.replace( "\r\n", "\n" );
		String[] strs = strTemp.split( "\n" );
		StringBuilder sb = new StringBuilder();
		for( String str : strs ) {
			if( false == GrStr.isBlank( sb.toString() ) ) {
				sb.append( "\n" );
			}
			if( true == str.matches( HmConst.PATTERN_MAIL_ADDRESS_IN_STRING ) ) {
				if( 0 > str.toLowerCase().indexOf( "http" ) ) {
					sb.append( str.replaceAll( HmConst.PATTERN_MAIL_ADDRESS, "<a onclick=\"mailAddClk('mailToAddress','$0','doMailtoClick');\">$0</a>" ) );
				} else {
					sb.append( str );
				}
			} else {
				sb.append( str );
			}
		}
		this.bodyDisp = sb.toString();

		// 添付ファイル
		this.attachFileNameItems =
			GrFile.getFileNameListInDir( mailDir + File.separator + HmConst.ATTACH_FOLDER_NAME );

		// 添付ファイルの有無
		if( null != this.attachFileNameItems && 0 < this.attachFileNameItems.size() ) {
			this.appendDispFlg = true;
		} else {
			this.appendDispFlg = false;
		}

		// アドレス帳への登録許可判断
		this.validateAddFlg =
			this.hmma016MailDetailLogic.validateAddressAuth( this.hansokuUserDto, this.mdDto.getAddress() );

		// 送信データの場合のみ、履歴を表示する対象のアドレスを選択させる
		if( true == this.smdFlg ) {
			this.histDispAddressItems =
				this.getHistDispAddressList( miDto.getToAddressList(), miDto.getCcAddressList(), miDto.getBccAddressList() );
		}

		return this.mdDto.isSmdFlg();
	}

	/**
	 * メール送信画面での送信者の初期値を設定する
	 *
	 */
	protected void setInitSendMpaNo() {

		// 子クラスで実装
	}

	/**
	 * 開封確認メッセージ送信時処理
	 * @return
	 */
	public Class doSendConfirmOpen() {

		this.hmma016MailDetailLogic.updConfirmOpenStatus( this, true );

		return null;
	}

	/**
	 * 開封確認メッセージ非送信時処理
	 * @return
	 */
	public Class doNotSendConfirmOpen() {

		this.hmma016MailDetailLogic.updConfirmOpenStatus( this, false );

		return null;
	}

	/**
	 * ファイル一括ダウンロード処理
	 * @throws IOException
	 */
	public void doAttachProcAll() throws IOException {

		// ZIPファイルを生成してダウンロードさせる。

		if( null == this.mdDto ) {
			this.mdDto = this.hmma016MailDetailLogic.getMailData( this, this.hansokuUserDto.getCompanyCd() );
			if( null == this.mdDto ) {
				return;
			}
		}

		String attachFilePath =
    		this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) +
    		File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator +
			this.mdDto.getMpaNo() +
			File.separator +
			this.mdDto.getMpfNo() +
			File.separator +
			this.mdDto.getStorageFolderName() +
    		File.separator +
    		this.mailNo;

		File zipf  = new File( attachFilePath + File.separator + "attachFile.zip" );
		// 既に存在している場合は圧縮ファイル生成は行わない。
		if( false == zipf.exists() ) {
			File root  = new File( attachFilePath + File.separator + HmConst.ATTACH_FOLDER_NAME );
			GrZip.createZip(
					attachFilePath + File.separator + HmConst.ATTACH_FOLDER_NAME,
					attachFilePath + File.separator + "attachFile.zip",
					root.list() );
		}

		this.dlFile( "attachFile.zip", attachFilePath );
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 履歴確認画面遷移
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +														// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +															// 一覧検索条件
				"mpfRowItems,mpfColItems," +												// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +				// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +				// 一覧のページ情報
				"smdFlg,mdDto," +															// 内容表示メール情報
				"mdNo,selMailDataIndex,mailDataAllCnt," +
//				"prevMailGrpPageId," +
				"mailAddressDisp," +														// アドレス登録画面で参照するメールアドレス
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"errorMsgNo")
	public Class doHistory() {

		if( false == this.smdFlg ) {

			// リスト版一覧での参照履歴消去
			this.session.setAttribute( LIST_SELECT_IDX_01605, null );

			this.mailAddressDisp = this.fromAddressDisp;
			return Hmma01605Page.class;
		} else {

			// リスト版一覧での参照履歴消去
			this.session.setAttribute( LIST_SELECT_IDX_01604, null );

			if( true == GrStr.isBlank( this.histDispAddress ) ) {
//				throw new SRuntimeException( "Wapp1166" );
				this.errorMsgNo = "Wapp1166";
				return null;
			}
			this.mailAddressDisp = this.histDispAddress;
			return Hmma01604Page.class;
		}
	}

	/**
	 * 再送信ボタン処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// 一覧検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
				"pageNum01605,pageLimit01605,sortType01605," +					// 受信履歴のページ情報
				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
				"mdNo,selMailDataIndex,mailDataAllCnt," +
				"rmdNo,selRmdHistIndex,rmdHistAllCnt," +
				"smdNo,selSmdHistIndex,smdHistAllCnt," +
//				"prevMailGrpPageId," +
				"mtToAddress,mtCcAddress,mtBccAddress,subject,smdText,,fwFlg,reFlg,initSendMpaNo," +		// メール送信画面に渡す情報
				"smdTxtFormat,smdBodyText,smdBodyHtml,signatureText,signatureHtml," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"smdHtmlTempDir")
	public Class doReSend() throws IOException {

		try {
			if( false == GrStr.isBlank( this.toInfoDisp ) ) {
				String[] tos = this.toInfoDisp.split( "、" );
				this.mtToAddress = "";
				for( String to : tos ) {
					int nameSta = to.indexOf( "【" );
					if( 0 > nameSta ) {
						this.mtToAddress += to + ";";
						continue;
					}
					String add = to.substring( 0, nameSta );
					String name = to.substring( nameSta+1, to.length() - 1 );
					if( true == GrStr.isMatchRegularExpression( add, HmConst.PATTERN_MAIL_ADDRESS )
							|| false == GrStr.isMatchRegularExpression( name, HmConst.PATTERN_MAIL_ADDRESS ) ) {

						this.mtToAddress += name + "<" + add + ">" + ";";
					} else if( false == GrStr.isMatchRegularExpression( add, HmConst.PATTERN_MAIL_ADDRESS )
							|| true == GrStr.isMatchRegularExpression( name, HmConst.PATTERN_MAIL_ADDRESS ) ) {

						this.mtToAddress += add + "<" + name + ">" + ";";
					}
				}
			}
			if( false == GrStr.isBlank( this.ccInfoDisp ) ) {
				String[] ccs = this.ccInfoDisp.split( "、" );
				this.mtCcAddress = "";
				for( String cc : ccs ) {
					int nameSta = cc.indexOf( "【" );
					if( 0 > nameSta ) {
						this.mtCcAddress += cc + ";";
						continue;
					}
					String add = cc.substring( 0, nameSta );
					String name = cc.substring( nameSta+1, cc.length() - 1 );
					if( true == GrStr.isMatchRegularExpression( add, HmConst.PATTERN_MAIL_ADDRESS )
							|| false == GrStr.isMatchRegularExpression( name, HmConst.PATTERN_MAIL_ADDRESS ) ) {

						this.mtCcAddress += name + "<" + add + ">" + ";";
					} else if( false == GrStr.isMatchRegularExpression( add, HmConst.PATTERN_MAIL_ADDRESS )
							|| true == GrStr.isMatchRegularExpression( name, HmConst.PATTERN_MAIL_ADDRESS ) ) {

						this.mtCcAddress += add + "<" + name + ">" + ";";
					}
				}
			}
			if( false == GrStr.isBlank( this.bccInfoDisp ) ) {
				String[] bccs = this.bccInfoDisp.split( "、" );
				this.mtBccAddress = "";
				for( String bcc : bccs ) {
					int nameSta = bcc.indexOf( "【" );
					if( 0 > nameSta ) {
						this.mtBccAddress += bcc + ";";
						continue;
					}
					String add = bcc.substring( 0, nameSta );
					String name = bcc.substring( nameSta+1, bcc.length() - 1 );
					if( true == GrStr.isMatchRegularExpression( add, HmConst.PATTERN_MAIL_ADDRESS )
							|| false == GrStr.isMatchRegularExpression( name, HmConst.PATTERN_MAIL_ADDRESS ) ) {

						this.mtBccAddress += name + "<" + add + ">" + ";";
					} else if( false == GrStr.isMatchRegularExpression( add, HmConst.PATTERN_MAIL_ADDRESS )
							|| true == GrStr.isMatchRegularExpression( name, HmConst.PATTERN_MAIL_ADDRESS ) ) {

						this.mtBccAddress += add + "<" + name + ">" + ";";
					}
				}
			}
		} catch( Exception e ) {
			this.mtToAddress = null;
			this.mtCcAddress = null;
			this.mtBccAddress = null;
		}

		this.subject = GrStr.unSanitizing( this.subjectDisp );

		this.bodyText = GrStr.isBlank( this.bodyText ) == true ? "" : this.bodyText;
		if( true == SMD_SEND_FORMAT_TEXT.equals( this.smdTxtFormat ) ) {
			this.smdBodyText = GrStr.unSanitizing( this.bodyText );
			this.smdBodyHtml = GrStr.unSanitizing( this.bodyText.replace( "\r\n", "<br/>" ) );
		} else {
			this.smdBodyText = this.bodyText;

			this.smdBodyHtml = GrStr.unSanitizing( this.bodyHtml );

			// html画像のコピー
			this.copyReFwMailHtmlImg( this.mdDto.getStorageFolderName(), this.mdDto.getMdNo() );
			// html内の画像パスを書き換える。
			this.smdBodyHtml = this.editReFwMailHtmlImgPath( this.smdBodyHtml );
		}

		this.fwFlg = false;
		this.reFlg = true;

		this.setInitSendMpaNo();

		if( null == this.mdDto ) {
			this.mdDto = this.hmma016MailDetailLogic.getMailData( this, this.hansokuUserDto.getCompanyCd() );
			if( null == this.mdDto ) {
				return null;
			}
		}

		return Hmma01606Page.class;
	}

	/**
	 * 返信ボタン処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// 一覧検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
				"pageNum01605,pageLimit01605,sortType01605," +					// 受信履歴のページ情報
				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
				"mdNo,selMailDataIndex,mailDataAllCnt," +
				"rmdNo,selRmdHistIndex,rmdHistAllCnt," +
				"smdNo,selSmdHistIndex,smdHistAllCnt," +
//				"prevMailGrpPageId," +
				"mtToAddress,subject,smdText,fwFlg,reFlg,initSendMpaNo," +		// メール送信画面に渡す情報
				"smdTxtFormat,smdBodyText,smdBodyHtml,signatureText,signatureHtml," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"smdHtmlTempDir")
	public Class doReMail() throws IOException {
		
		// 11/02/08 ootsubo メソッドの先頭で処理するよう修正。
		if( null == this.mdDto ) {
			this.mdDto = this.hmma016MailDetailLogic.getMailData( this, this.hansokuUserDto.getCompanyCd() );
			if( null == this.mdDto ) {
				return null;
			}
		}

		// 返信先情報設定
		String replyToInfo =
			this.getReplyToInfo( this.mdDto.getMpaNo(), this.mdDto.getMpfNo(), this.mdDto.getStorageFolderName(), this.mailNo );
		if( false == GrStr.isBlank( replyToInfo ) ) {
			this.mtToAddress = replyToInfo;
		} else {
			if( true == GrStr.isBlank( this.fromNameDisp ) ) {
				this.mtToAddress = 	this.fromAddressDisp + ";";
				this.fromNameDisp = "";
			} else {
				this.mtToAddress =
					this.fromNameDisp + "<" + this.fromAddressDisp + ">;";
			}
		}

		final String subjectDispTemp = GrStr.unSanitizing( this.subjectDisp );

		this.subject = "Re: " + subjectDispTemp;

		if( true == SMD_SEND_FORMAT_TEXT.equals( this.smdTxtFormat ) ) {
			String bodyTemp =
				"-----Original Message-----" + "\r\n" +
				"From：" + this.fromNameDisp + "【" + this.fromAddressDisp + "】" + "\r\n" +
				"Date：" + this.mdDateDisp + "\r\n" +
				"Subject：" + subjectDispTemp + "\r\n\r\n" +
//				"To：" + this.toInfoDisp + "\r\n" +
//				"Cc：" + this.ccInfoDisp + "\r\n\r\n" +
				( this.bodyText == null ? "" : this.bodyText );

			String[] strs = bodyTemp.split("\r\n");
			String body = "";
			for( String str : strs ) {
				body += str.replace( str, "> " + str + "\r\n");
			}
			this.bodyText = GrStr.isBlank( this.bodyText ) == true ? "" : this.bodyText;
			this.smdBodyText = GrStr.unSanitizing( body );
			this.smdBodyHtml =
				"-----Original Message-----" + "<br/>" +
				"From：" + this.fromNameDisp + "【" + this.fromAddressDisp + "】" + "<br/>" +
				"Date：" + this.mdDateDisp + "<br/>" +
				"Subject：" + subjectDispTemp + "<br/><br/>" +
				( this.bodyText == null ? "" : this.bodyText.replace( "\r\n", "<br/>" ) );
				;
		} else {
			String bodyTemp =
				"-----Original Message-----" + "\r\n" +
				"From：" + this.fromNameDisp + "【" + this.fromAddressDisp + "】" + "\r\n" +
				"Date：" + this.mdDateDisp + "\r\n" +
				"Subject：" + subjectDispTemp + "\r\n\r\n" +
//				"To：" + this.toInfoDisp + "\r\n" +
//				"Cc：" + this.ccInfoDisp + "\r\n\r\n" +
				( this.bodyText == null ? "" : this.bodyText );

			String[] strs = bodyTemp.split("\r\n");
			String body = "";
			for( String str : strs ) {
				body += str.replace( str, "> " + str + "\r\n");
			}
			this.smdBodyText = GrStr.unSanitizing( body );

			bodyTemp =
				"-----Original Message-----" + "<br/>" +
				"From：" + this.fromNameDisp + "【" + this.fromAddressDisp + "】" + "<br/>" +
				"Date：" + this.mdDateDisp + "<br/>" +
				"Subject：" + subjectDispTemp + "<br/><br/>" +
//				"To：" + this.toInfoDisp + "<br/>" +
//				"Cc：" + this.ccInfoDisp + "<br/><br/>" +
				( this.bodyHtml == null ? "" : this.bodyHtml );
			this.smdBodyHtml = GrStr.unSanitizing( bodyTemp );

			// html画像のコピー
			this.copyReFwMailHtmlImg( this.mdDto.getStorageFolderName(), this.mdDto.getMdNo() );
			// html内の画像パスを書き換える。
			this.smdBodyHtml = this.editReFwMailHtmlImgPath( this.smdBodyHtml );
		}

		this.fwFlg = false;
		this.reFlg = true;

		this.setInitSendMpaNo();

		// 11/02/08 ootsubo メソッドの先頭で処理するよう修正。
//		if( null == this.mdDto ) {
//			this.mdDto = this.hmma016MailDetailLogic.getMailData( this, this.hansokuUserDto.getCompanyCd() );
//			if( null == this.mdDto ) {
//				return null;
//			}
//		}

		// 09/12/23 ootsubo 返信時のメール形式の初期値はtextとする。
		this.smdTxtFormat = SMD_SEND_FORMAT_TEXT;

		return Hmma01606Page.class;
	}

	/**
	 * 転送ボタン処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// 一覧検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダINDEX
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
				"pageNum01605,pageLimit01605,sortType01605," +					// 受信履歴のページ情報
				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
				"mdNo,selMailDataIndex,mailDataAllCnt," +
				"rmdNo,selRmdHistIndex,rmdHistAllCnt," +
				"smdNo,selSmdHistIndex,smdHistAllCnt," +
//				"prevMailGrpPageId," +
				"mtToAddress,subject,smdText,fwFlg,reFlg,attachFileNameItems,initSendMpaNo," +	// メール送信画面に渡す情報
				"smdTxtFormat,smdBodyText,smdBodyHtml,signatureText,signatureHtml," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"smdHtmlTempDir")
	public Class doFwMail() throws IOException {
		
		// 11/02/08 ootsubo メソッドの先頭で処理するよう修正。
		if( null == this.mdDto ) {
			this.mdDto = this.hmma016MailDetailLogic.getMailData( this, this.hansokuUserDto.getCompanyCd() );
			if( null == this.mdDto ) {
				return null;
			}
		}

		if( true == GrStr.isBlank( this.fromNameDisp ) ) {
			this.fromNameDisp = "";
		}

		final String subjectDispTemp = GrStr.unSanitizing( this.subjectDisp );

		this.subject = "Fw: " + subjectDispTemp;

		if( true == SMD_SEND_FORMAT_TEXT.equals( this.smdTxtFormat ) ) {
			String bodyTemp =
				"-----Original Message-----" + "\r\n" +
				"From：" + this.fromNameDisp + "【" + this.fromAddressDisp + "】" + "\r\n" +
				"Date：" + this.mdDateDisp + "\r\n" +
				"Subject：" + subjectDispTemp + "\r\n\r\n" +
//				"To：" + this.toInfoDisp + "\r\n" +
//				"Cc：" + this.ccInfoDisp + "\r\n\r\n" +
				( this.bodyText == null ? "" : this.bodyText );

			String[] strs = bodyTemp.split("\r\n");
			String body = "";
			for( String str : strs ) {
				body += str.replace( str, "> " + str + "\r\n");
			}
			this.bodyText = GrStr.isBlank( this.bodyText ) == true ? "" : this.bodyText;
			this.smdBodyText = GrStr.unSanitizing( body );
			this.smdBodyHtml =
				"-----Original Message-----" + "<br/>" +
				"From：" + this.fromNameDisp + "【" + this.fromAddressDisp + "】" + "<br/>" +
				"Date：" + this.mdDateDisp + "<br/>" +
				"Subject：" + subjectDispTemp + "<br/><br/>" +
				( this.bodyText == null ? "" : this.bodyText.replace( "\r\n", "<br/>" ) );
		} else {
			String bodyTemp =
				"-----Original Message-----" + "\r\n" +
				"From：" + this.fromNameDisp + "【" + this.fromAddressDisp + "】" + "\r\n" +
				"Date：" + this.mdDateDisp + "\r\n" +
				"Subject：" + subjectDispTemp + "\r\n\r\n" +
//				"To：" + this.toInfoDisp + "\r\n" +
//				"Cc：" + this.ccInfoDisp + "\r\n\r\n" +
				( this.bodyText == null ? "" : this.bodyText );

			String[] strs = bodyTemp.split("\r\n");
			String body = "";
			for( String str : strs ) {
				body += str.replace( str, "> " + str + "\r\n");
			}
			this.smdBodyText = GrStr.unSanitizing( body );

			bodyTemp =
				"-----Original Message-----" + "<br/>" +
				"From：" + this.fromNameDisp + "【" + this.fromAddressDisp + "】" + "<br/>" +
				"Date：" + this.mdDateDisp + "<br/>" +
				"Subject：" + subjectDispTemp + "<br/><br/>" +
//				"To：" + this.toInfoDisp + "<br/>" +
//				"Cc：" + this.ccInfoDisp + "<br/><br/>" +
				( this.bodyHtml == null ? "" : this.bodyHtml );
			this.smdBodyHtml = GrStr.unSanitizing( bodyTemp );

			// html画像のコピー
			this.copyReFwMailHtmlImg( this.mdDto.getStorageFolderName(), this.mdDto.getMdNo() );
			// html内の画像パスを書き換える。
			this.smdBodyHtml = this.editReFwMailHtmlImgPath( this.smdBodyHtml );
		}

		this.fwFlg = true;
		this.reFlg = false;

		this.setInitSendMpaNo();

		// 11/02/08 ootsubo メソッドの先頭で処理するよう修正。
//		if( null == this.mdDto ) {
//			this.mdDto = this.hmma016MailDetailLogic.getMailData( this, this.hansokuUserDto.getCompanyCd() );
//			if( null == this.mdDto ) {
//				return null;
//			}
//		}

		return Hmma01606Page.class;
	}

	/**
	 * 本文中メールアドレスクリック時処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// 一覧検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダINDEX
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
				"pageNum01605,pageLimit01605,sortType01605," +					// 受信履歴のページ情報
				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
				"mdNo,selMailDataIndex,mailDataAllCnt," +
				"rmdNo,selRmdHistIndex,rmdHistAllCnt," +
				"smdNo,selSmdHistIndex,smdHistAllCnt," +
//				"prevMailGrpPageId," +
				"mtToAddress,fwFlg,reFlg,initSendMpaNo," +
//				"mtToAddress,subject,smdText,fwFlg,reFlg,attachFileNameItems,initSendMpaNo," +	// メール送信画面に渡す情報
//				"smdTxtFormat,smdBodyText,smdBodyHtml,signatureText,signatureHtml," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doMailtoClick() {

		// メール形式の初期値はtextとする。
		this.smdTxtFormat = SMD_SEND_FORMAT_TEXT;

		this.mtToAddress = this.mailToAddress;

		this.fwFlg = false;
		this.reFlg = false;

		this.setInitSendMpaNo();

		return Hmma01606Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 前のメール情報への遷移ボタン(画面上部) 活性・不活性
	 * @return
	 */
	public boolean getDoPrevMailTopDisabled() {

		return this.prevDispFlg;
	}

	/**
	 * 前のメール情報への遷移リンク(画面上部) 活性・不活性によるstyle
	 * @return
	 */
	public String getDoPrevMailTopLinkClass() {

		if( true == this.prevDispFlg ) {
			return "disabledLinkText";
		} else {
			return "";
		}
	}

	/**
	 * 次のメール情報への遷移ボタン(画面上部) 活性・不活性
	 * @return
	 */
	public boolean getDoNextMailTopDisabled() {

		return this.nextDispFlg;
	}

	/**
	 * 次のメール情報への遷移リンク(画面上部) 活性・不活性によるstyle
	 * @return
	 */
	public String getDoNextMailTopLinkClass() {

		if( true == this.nextDispFlg ) {
			return "disabledLinkText";
		} else {
			return "";
		}
	}

	/**
	 * 前のメール情報への遷移ボタン(画面下部) 活性・不活性
	 * @return
	 */
	public boolean getDoPrevMailBottomDisabled() {

		return this.prevDispFlg;
	}

	/**
	 * 前のメール情報への遷移リンク(画面下部) 活性・不活性によるstyle
	 * @return
	 */
	public String getDoPrevMailBottomLinkClass() {

		if( true == this.prevDispFlg ) {
			return "disabledLinkText";
		} else {
			return "";
		}
	}

	/**
	 * 次のメール情報への遷移ボタン(画面下部) 活性・不活性
	 * @return
	 */
	public boolean getDoNextMailBottomDisabled() {

		return this.nextDispFlg;
	}

	/**
	 * 次のメール情報への遷移リンク(画面下部) 活性・不活性によるstyle
	 * @return
	 */
	public String getDoNextMailBottomLinkClass() {

		if( true == this.nextDispFlg ) {
			return "disabledLinkText";
		} else {
			return "";
		}
	}

	/**
	 * アドレス帳登録画面遷移ボタン 活性・不活性
	 *
	 */
	public boolean getDoHmma01603Disabled() {

		return this.validateAddFlg;
	}

	/**
	 * ヘッダ情報参照 リンク先
	 * @return
	 */
	public String getheaderFileHref() {

		String url =
			"hmma01629.html" +
			"?rsDir=" + this.mdDto.getStorageFolderName() +
			"&smdFlg=" + this.smdFlg +
			"&mailNo=" + this.mailNo;

		return url;
	}

	/**
	 * 本文部のIFRAME
	 *
	 */
	public String getbodyFrameSrc() throws IOException {

		if( null == this.mdDto ) {
			this.mdDto = this.hmma016MailDetailLogic.getMailData( this, this.hansokuUserDto.getCompanyCd() );
			if( null == this.mdDto ) {
				return null;
			}
		}

		String htmlFilePath =
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			this.mdDto.getMpaNo() +
    		File.separator +
    		this.mdDto.getMpfNo() +
    		File.separator +
    		this.mdDto.getStorageFolderName() +
    		File.separator +
    		this.mailNo +
    		File.separator +
    		this.mailNo + ".html";

		return "hmma01633.html" +
				"?printType=" + HmConst.PRINT_TYPE_ASCII +
				"&dataPath=" + htmlFilePath;
	}

	/**
	 * 削除ボタン名称
	 * @return
	 */
	public String getdeleteBtnSrc() {

		if( null == this.mdDto ) {
			this.mdDto = this.hmma016MailDetailLogic.getMailData( this, this.hansokuUserDto.getCompanyCd() );
			if( null == this.mdDto ) {
				return "../../../img/hmma016/btn_delete4.gif";
			}
		}

		if( true == HmConst.MP_STD_FOLDER_BOX.equals( this.mdDto.getMpfName() ) ) {
			return "../../../img/hmma016/btn_delete_trash.gif";
		} else {
			return "../../../img/hmma016/btn_delete.gif";
		}
	}

	/**
	 * アドレス帳登録ボタン表示・非表示
	 * @return
	 */
	public String getdoHmma01603DispStyle() {

		if( true == this.validateAddFlg ) {
			return "display:none;";
		} else {
			return "display:inline;";
		}
	}

	/**
	 * 差出人情報オンクリックイベント
	 * @return
	 */
	public String getFromInfoLinkOnclick() {

		String to = true == GrStr.isBlank( this.fromNameDisp ) ? this.fromAddressDisp + ";" : this.fromNameDisp + "<" + this.fromAddressDisp + ">;";

		return "mailAddClk('mailToAddress','" + to + "','doMailtoClick');";
	}

	/**
	 * アドレス登録画面への遷移
	 */
	public String getDoHmma01603LinkHref() {

		String targetAddress = null;

		if( false == this.smdFlg ) {
			targetAddress = this.fromAddressDisp;
		} else {
			if( true == GrStr.isBlank( this.histDispAddress ) ) {
				if( null != this.histDispAddressItems && 0 < this.histDispAddressItems.size() ) {
					this.histDispAddress = this.histDispAddressItems.get(0).getValue();
				} else {
					return null;
				}
			}

			targetAddress = this.histDispAddress;
		}

		return "./hmma01603.html?newwindow=true&mailAddressDisp=" + targetAddress;
	}

	/**
	 * アドレス登録画面への遷移
	 */
	public String getDoHmma01603LinkFromHref() {

		return "./hmma01603.html?newwindow=true&mailAddressDisp=" + fromAddressDisp;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * text形式のメールの場合true
	 */
	public boolean isTextMail() throws IOException {

		if( true == this.dispHtmlMail ) {
			return false;
		}

		if( null == this.mdDto ) {
			this.mdDto = this.hmma016MailDetailLogic.getMailData( this.hansokuUserDto.getCompanyCd(), this.mailNo, this.smdFlg );
			if( null == this.mdDto ) {
				return true;
			}
		}

		if( null == this.bodyContentType
				|| true == HmConst.CONTENT_TYPE_PLAIN.equals( this.bodyContentType ) ) {
			return true;
		} else {

			String htmlFilePath =
	    		this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator  +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				this.hansokuUserDto.getCompanyCd() +
				File.separator +
				HmConst.MAIL_FOLDER_NAME +
				File.separator  +
				this.mdDto.getMpaNo() +
	    		File.separator +
	    		this.mdDto.getMpfNo() +
	    		File.separator +
	    		this.mdDto.getStorageFolderName() +
	    		File.separator +
	    		this.mailNo +
	    		File.separator +
	    		this.mailNo + ".html";

			if( false == GrFile.isExistFile( htmlFilePath ) ) {
				return true;
			} else {
				return false;
			}
		}
	}

	/**
	 * html形式のメールの場合true
	 */
	public boolean isHtmlMail() throws IOException {

		if( null == this.mdDto ) {
			this.mdDto = this.hmma016MailDetailLogic.getMailData( this.hansokuUserDto.getCompanyCd(), this.mailNo, this.smdFlg );
			if( null == this.mdDto ) {
				return false;
			}
		}

		if( false == this.dispHtmlMail && false == this.smdFlg ) {
			return false;
		}

		if( ( null == this.bodyContentType
				|| true == HmConst.CONTENT_TYPE_PLAIN.equals( this.bodyContentType ) )
				&& false == this.dispHtmlMail) {
			return false;
		} else {

			String htmlFilePath =
	    		this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator  +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				this.hansokuUserDto.getCompanyCd() +
				File.separator +
				HmConst.MAIL_FOLDER_NAME +
				File.separator  +
				this.mdDto.getMpaNo() +
	    		File.separator +
	    		this.mdDto.getMpfNo() +
	    		File.separator +
	    		this.mdDto.getStorageFolderName() +
	    		File.separator +
	    		this.mailNo +
	    		File.separator +
	    		this.mailNo + ".html";

			if( false == GrFile.isExistFile( htmlFilePath ) ) {
				return false;
			} else {

				return true;
			}
		}
	}

	/**
	 * ヘッダ情報の有無を判断する
	 *
	 */
	public boolean isheaderInfoFlg() throws IOException {

		if( null == this.mdDto ) {
			this.mdDto = this.hmma016MailDetailLogic.getMailData( this.hansokuUserDto.getCompanyCd(), this.mailNo, this.smdFlg );
			if( null == this.mdDto ) {
				return false;
			}
		}

	   	// メール情報格納ディレクトリパス
		String headerFilePath =
    		this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			this.mdDto.getMpaNo() +
    		File.separator +
    		this.mdDto.getMpfNo() +
    		File.separator +
    		this.mdDto.getStorageFolderName() +
    		File.separator +
    		this.mailNo +
    		File.separator +
    		HmConst.RECV_MAIL_HEADER_FILE_NAME + this.mailNo + ".txt";

		if( true == GrFile.isExistFile( headerFilePath ) ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 本文ダウンロードリンク 表示・非表示
	 * @return
	 * @throws IOException
	 */
	public boolean isBodyFileDownload() throws IOException {

		if( null == this.mdDto ) {
			this.mdDto = this.hmma016MailDetailLogic.getMailData( this.hansokuUserDto.getCompanyCd(), this.mailNo, this.smdFlg );
			if( null == this.mdDto ) {
				return false;
			}
		}

	   	// メール情報格納ディレクトリパス
		String filePath =
    		this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			this.mdDto.getMpaNo() +
    		File.separator +
    		this.mdDto.getMpfNo() +
    		File.separator +
    		this.mdDto.getStorageFolderName() +
    		File.separator +
    		this.mailNo +
    		File.separator +
    		this.mailNo;

		if( false == GrFile.isExistFile( filePath + ".txt" ) ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 開封確認に関するメッセージ表示
	 * @return
	 */
	public String getconfirmOpenTrStyle() {

		if( null == this.mdDto ) {
			this.mdDto = this.hmma016MailDetailLogic.getMailData( this.hansokuUserDto.getCompanyCd(), this.mailNo, this.smdFlg );
			if( null == this.mdDto ) {
				return "display:none;";
			}
		}

		if( false == this.smdFlg
				&& true == this.mdDto.isConfirmOpenFlg()
				&& true == HmConst.CONFIRM_OPEN_STATUS_YET.equals( this.mdDto.getConfirmOpenStatus() ) ) {
			return "display:'';";
		} else {
			return "display:none;";
		}
	}

	/**
	 * TO情報表示
	 * @return
	 */
	public boolean isDispToInfo() {

		if( true == GrStr.isBlank( this.toInfoDisp ) ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * CC情報表示
	 * @return
	 */
	public boolean isDispCcInfo() {

		if( true == GrStr.isBlank( this.ccInfoDisp ) ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * BCC情報表示
	 * @return
	 */
	public boolean isDispBccInfo() {

		if( true == GrStr.isBlank( this.bccInfoDisp ) ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 顧客登録・履歴対象アドレス表示・非表示
	 * @return
	 */
	public boolean isDispTargetAddress() {

		if( null != this.histDispAddressItems && 0 < this.histDispAddressItems.size() ) {
			return true;
		} else {
			return false;
		}
//		return false;
	}
}
