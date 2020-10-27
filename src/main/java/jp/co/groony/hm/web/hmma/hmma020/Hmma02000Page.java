/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma020;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.MailProDivideDto;
import jp.co.groony.hm.dto.MailProDivideRowDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.dto.MailProStatDto;
import jp.co.groony.hm.dto.MailProStatRowDto;
import jp.co.groony.hm.web.hmma.dto.HansokuUserRowDto;
import jp.co.groony.hm.web.hmma.hmma001.Hmma00100Page;
import jp.co.groony.hm.web.hmma.hmma002.Hmma00200Page;
import jp.co.groony.hm.web.hmma.hmma002.Hmma00221Page;
import jp.co.groony.hm.web.hmma.hmma003.Hmma00300Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 各種設定-ジョイントメールの設定
 * @author ootsubo
 *
 */
public class Hmma02000Page extends Hmma020Page {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 自画面ID
	 */
	public static final String PAGE_ID = "hmma02000.html";
	
	/**
	 * 画面ロジック
	 */
	public transient Hmma02000Logic hmma02000Logic;
	
	/**
	 * 残り登録可能アプリ数
	 */
	@SubapplicationScope
	public Integer balanceAppCnt;
	
	/**
	 * 新規追加アプリを識別するための仮のアプリ番号の固定値
	 */
	private static final String KARI_MPA_NAME = "kari";
	
	/**
	 * 新規追加アプリを識別するための仮のアプリ番号
	 */
	@PageScope
	public Integer newCnt = 0;
	
/*----------------------------------------------*/
/* 削除対象データ								*/
/*----------------------------------------------*/
	/**
	 * 削除対象メールアプリNo
	 */
	@SubapplicationScope
	public String mpaDelTar;

	/**
	 * 削除対象メールアプリリスト
	 */
	@SubapplicationScope
	public List<FormListDto> mpaDelTarItems;
	
/*----------------------------------------------*/
/* 編集対象データ								*/
/*----------------------------------------------*/
	/**
	 * 編集対象メールアプリ一覧インデックス
	 */
	public int mpaEditTarIndex;

	/**
	 * 編集対象メールアプリ一覧
	 */
	@SubapplicationScope
	public List<MailProAppExpDto> mpaEditTarItems;

	/**
	 * 編集対象メールアプリ名(リンク用)
	 */
	public String mpaName;
	
	/**
	 * 編集対象メールアプリ選択フラグ
	 */
	public boolean selected;
	
	/**
	 * 選択されたアプリのリストインデックス
	 */
	@SubapplicationScope
	public int selectedMpaIdx;
	
/*----------------------------------------------*/
/* 入力・表示データ								*/
/*----------------------------------------------*/
	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	@Required(target="doAddMailApp,doEdit,doSetting")
	@Email(target="doAddMailApp,doEdit,doSetting", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doAddMailApp,doEdit,doSetting")
	public String mpaMailAddInput;
	
	/**
	 * メールアカウント
	 */
	@SubapplicationScope
	@Required(target="doAddMailApp,doEdit,doSetting")
	@Length(maximum=100, target="doAddMailApp,doEdit,doSetting")
	public String mpaAccountInput;
	
	/**
	 * メールパスワード
	 */
	@SubapplicationScope
	@Required(target="doAddMailApp,doEdit,doSetting")
	@Length(maximum=100, target="doAddMailApp,doEdit,doSetting")
	public String mpaPasswordInput;
	
	/**
	 * SMTP認証アカウント
	 */
	@SubapplicationScope
	@Length(maximum=100, target="doAddMailApp,doEdit,doSetting")
	public String smtpAccountInput;
	
	/**
	 * SMTP認証パスワード
	 */
	@SubapplicationScope
	@Length(maximum=100, target="doAddMailApp,doEdit,doSetting")
	public String smtpPasswordInput;
	
	/**
	 * SMTPサーバ
	 */
	@SubapplicationScope
	@Required(target="doAddMailApp,doEdit,doSetting")
	@Length(maximum=100, target="doAddMailApp,doEdit,doSetting")
	public String smtpServerInput;
	
	/**
	 * POP3サーバ
	 */
	@SubapplicationScope
	@Required(target="doAddMailApp,doEdit,doSetting")
	@Length(maximum=100, target="doAddMailApp,doEdit,doSetting")
	public String pop3ServerInput;
	
	/**
	 * SMTPポート
	 */
	@SubapplicationScope
	@Required(target="doAddMailApp,doEdit,doSetting")
	@Length(maximum=100, target="doAddMailApp,doEdit,doSetting")
	public String smtpPortInput;
	
	/**
	 * POP3ポート
	 */
	@SubapplicationScope
	@Required(target="doAddMailApp,doEdit,doSetting")
	@Length(maximum=100, target="doAddMailApp,doEdit,doSetting")
	public String pop3PortInput;

	/**
	 * メールアプリ名(入力値)
	 */
	@SubapplicationScope
	@Required(target="doAddMailApp,doEdit,doSetting")
	@Length(maximum=30, target="doAddMailApp,doEdit,doSetting")
	public String mpaNameInput;
	
	/**
	 * smtp認証の有無
	 */
	@SubapplicationScope
	public boolean smtpAuthInput;
	
	/**
	 * SSLによる送信の有無
	 */
	@SubapplicationScope
	public boolean smtpsFlgInput;
	
	/**
	 * SSLによる受信の有無
	 */
	@SubapplicationScope
	public boolean pop3sFlgInput;
	
	/**
	 * 受信サーバにメールを保持するかどうかの判断フラグ
	 */
	@SubapplicationScope
	public boolean saveRecMailInput;
	
	/**
	 * 指定期間経過後に
	 * 受信サーバからメール削除フラグ
	 */
	@SubapplicationScope
	public boolean mpaTermDeleteFlgInput;
	
	/**
	 * 受信後にサーバから削除する期間日数
	 */
	@SubapplicationScope
	public Integer mpaTermDeleteDaysInput;
	
	/**
	 * ごみ箱からメールを削除した場合、
	 * メールサーバからもメールを削除するフラグ
	 */
	@SubapplicationScope
	public boolean mpaCompleteDeleteFlgInput;

	/**
	 * 状況一覧のインデックス
	 */
	public int mpsIndex;

	/**
	 * 状況リスト(行)
	 */
	@SubapplicationScope
	public List<MailProStatRowDto> mpsRowItems;
	
	/**
	 * 状況リスト(列)
	 */
	@SubapplicationScope
	public List<MailProStatDto> mpsColItems;

	/**
	 * 状況名称
	 */
	@SubapplicationScope
	public String mpsName;

	/**
	 * フォルダリストインデックス
	 */
	public int mpfIndex;

	/**
	 * フォルダリスト(行)
	 */
	@SubapplicationScope
	public List<MailProFolderRowDto> mpfRowItems;
	
	/**
	 * フォルダリスト(列)
	 */
	@SubapplicationScope
	public List<MailProFolderDto> mpfColItems;

	/**
	 * フォルダ名
	 */
	@SubapplicationScope
	public String mpfName;
	
	/**
	 * 振分リストインデックス
	 */
	public int mpdIndex;

	/**
	 * 振分リスト(行)
	 */
	@SubapplicationScope
	public List<MailProDivideRowDto> mpdRowItems;
	
	/**
	 * 振分リスト(列)
	 */
	@SubapplicationScope
	public List<MailProDivideDto> mpdColItems;

	/**
	 * 振分名
	 */
	@SubapplicationScope
	public String mpdName;
	
	/**
	 * 販促ユーザリスト(行)
	 */
	@SubapplicationScope
	public List<HansokuUserRowDto> haUserRowItems;
	
	/**
	 * 販促ユーザリスト(列)
	 */
	@SubapplicationScope
	public List<HansokuUserDto> haUserColItems;
	
	/**
	 * ユーザ名
	 */
	@SubapplicationScope
	public String haUserName;
	
	/**
	 * ユーザ選択フラグ
	 */
	@SubapplicationScope
	public boolean userSelected;
	
	/**
	 * ユーザ選択フラグ(全てチェック)
	 */
	@SubapplicationScope
	public boolean allUserCheck;
	
	/**
	 * 現在使用しているメールボックスの容量
	 */
	@PageScope
	public String mailBoxUsedSize;
	
	/**
	 * 署名番号
	 */
	@SubapplicationScope
	public String smsNo;
	
	/**
	 * 署名リスト
	 */
	@SubapplicationScope
	public List<FormListDto> smsNoItems;
	
/*----------------------------------------------*/
/* その他										*/
/*----------------------------------------------*/
	/**
	 * 画面に表示するメッセージID
	 */
	public String messageId;
	
	/**
	 * ダミーのhidden値
	 */
	public int chkDumHide;
	
	/**
	 * 入力不可フラグ
	 */
	@PageScope
	public boolean inputDisabledFlg;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * (各種設定からの遷移時、登録後・削除後のみ実行)
	 * @return
	 */
	public Class initialize() throws IOException {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// 削除対象メールアプリリスト取得
		this.mpaDelTarItems = 
			this.hmMailProAppLogic.getMpaList( this.hansokuUserDto.getCompanyCd() );
		
		// 編集対象メールアプリ取得
		this.mpaEditTarItems = 
			this.hmma02000Logic.getMailAppList( this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId() );
		
		// 画面初期表示時はメールアプリ一覧の先頭の情報を表示する
		// 09/04/09 削除後や更新後は最後に選択していたアプリを表示するよう修正
		this.setFirstDispData();
		
		// 追加登録可能アプリ数取得
		this.balanceAppCnt = 
			this.hmma02000Logic.getBalaceAppCnt( this.hansokuUserDto.getCompanyCd(), this.mpaEditTarItems.size() );
		
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// 設定・削除後のメッセージ表示
		if( null != this.messageId ) {
			FacesMessageUtil.addInfoMessage( this.messageId );
		}
		this.messageId = null;
		
		//レイアウト情報設定
		this.setInfoForLayout();
		
		// 編集対象アプリリストを削除対象アプリリストに反映
		this.reflectList();
		
		// 署名一覧取得
		this.smsNoItems = 
			this.hmSendMailSignatureLogic.getSmsList( this.hansokuUserDto.getCompanyCd() );
		
		// 現在使用しているメールボックスの容量取得
		this.mailBoxUsedSize = 
			this.hmma02000Logic.getMailBoxUsedSize( this.hansokuUserDto.getCompanyCd() );
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			this.inputDisabledFlg = true;
		} else {
			this.inputDisabledFlg = false;
		}
		
		return null;
	}
	
	/**
	 * 画面初期表示時にメールアプリ一覧の先頭の情報を表示する 
	 * 09/04/09 削除後や更新後は最後に選択していたアプリを表示するよう修正
	 */
	private void setFirstDispData() {
		 
		if( null == this.mpaEditTarItems || 0 == this.mpaEditTarItems.size() ) {
			this.selectedMpaIdx = 0;
			 return;
		}
		int dispIdx = 0; 
		if( this.mpaEditTarItems.size() > this.selectedMpaIdx && null != this.mpaEditTarItems.get( this.selectedMpaIdx ) ) {
			dispIdx = this.selectedMpaIdx;
		} else {
			this.selectedMpaIdx = 0;
		}
			
		MailProAppExpDto mpaDto = 
			this.mpaEditTarItems.get( dispIdx );
		
		if( null != mpaDto ) {
			
			// 画面表示項目に値を渡す
			// 名称
			this.mpaNameInput = mpaDto.getMpaName();
			// メールアドレス
			this.mpaMailAddInput = mpaDto.getMpaMailAddress();
			// メールアカウント
			this.mpaAccountInput = mpaDto.getMpaAccount();
			// メールパスワード
			this.mpaPasswordInput = mpaDto.getMpaPassword();
			// SMTP認証アカウント
			this.smtpAccountInput = mpaDto.getSmtpAccount();
			// SMTP認証パスワード
			this.smtpPasswordInput = mpaDto.getSmtpPassword();
			// SMTPサーバ
			this.smtpServerInput = mpaDto.getSmtpServer();
			// POP3サーバ
			this.pop3ServerInput = mpaDto.getPop3Server();
			// SMTPポート
			this.smtpPortInput = mpaDto.getSmtpPort();
			// POP3ポート
			this.pop3PortInput = mpaDto.getPop3Port();
			// smtp認証の有無
			this.smtpAuthInput = mpaDto.isSmtpAuth();
			// SSLによる送信フラグ
			this.smtpsFlgInput = mpaDto.isSmtpsFlg();
			// SSLによる受信フラグ
			this.pop3sFlgInput = mpaDto.isPop3sFlg();
			// 受信後のメール保持設定
			this.saveRecMailInput = mpaDto.isSaveRecMail();
			// 指定期間経過後に削除を行うかどうか
			this.mpaTermDeleteFlgInput = mpaDto.isMpaTermDeleteFlg();
			// 削除指定経過期間
			this.mpaTermDeleteDaysInput = mpaDto.getMpaTermDeleteDays();
			// メールデータ削除後にサーバからメールを削除するかどうか
			this.mpaCompleteDeleteFlgInput = mpaDto.isMpaCompleteDeleteFlg();
			// ジョイントメール状況リスト
			this.mpsRowItems = mpaDto.getMpsRowList();
			// ジョイントメールフォルダリスト
			this.mpfRowItems = mpaDto.getMpfRowList();
			// ジョイントメール振分リスト
			this.mpdRowItems = mpaDto.getMpdRowList();
			// 販促ユーザリスト
			this.haUserRowItems = mpaDto.getHaUserRowList();
			// 権限保持ユーザ全選択フラグ
			this.allUserCheck = mpaDto.isAllUserCheck();
			// 署名番号
			this.smsNo = mpaDto.getSmsNo() == null ? null : mpaDto.getSmsNo().toString();
		} 
	}
	
	/**
	 * 編集対象アプリリストを削除対象アプリリストに反映
	 * @return　
	 */
	private void reflectList() {
		
		if( null == this.mpaEditTarItems ) {
			return;
		}
		
		this.mpaDelTarItems = new ArrayList<FormListDto>();
		
		for( MailProAppExpDto mpaeDto : this.mpaEditTarItems ) {
			
			String mpaNo = mpaeDto.getMpaNo() != null ? mpaeDto.getMpaNo().toString() : mpaeDto.getKariMpaNo();
			
			FormListDto flDto = 
				new FormListDto( mpaeDto.getMpaName(), mpaNo );
			
			this.mpaDelTarItems.add( flDto );
		}
	}

	/**
	 * メールアプリ削除
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="messageId")
	public Class doDelete() throws IOException {
		
		if( true == GrStr.isBlank( this.mpaDelTar ) 
				|| null == this.mpaEditTarItems ) {
			return Hmma02000Page.class;
		}
		
		// 削除
		try {
			this.hmma02000Logic.doDelete( this.mpaEditTarItems, this.mpaDelTar, this.hansokuUserDto );
		} catch( NotSingleRowUpdatedRuntimeException e ) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
		
		// 残り登録可能数をインクリメント
		this.balanceAppCnt++;
		
		// 削除後の表示メッセージ設定
		this.messageId = "Iapp1201";
		
		// 初期表示に戻す
		this.setFirstDispData();
		
		return null;
	}

	/**
	 * メールアプリ追加
	 * @return
	 */
	public Class doAddMailApp() {

		// 現在表示しているアプリの情報を保持（最初の1件目の追加時以外）
		if( null != this.mpaEditTarItems
				&& 0 < this.mpaEditTarItems.size() ) {
			
			// 表示していたアプリの入力値チェック
			this.hmma02000Logic.validateInputData( 
					this.hansokuUserDto.getCompanyCd(),
					this.mpaEditTarItems, 
					this.mpaMailAddInput, 
					this.mpaNameInput, 
					this.selectedMpaIdx );
		
			MailProAppExpDto nowDispMpaDto =
				this.mpaEditTarItems.get( this.selectedMpaIdx );
			
			if( null != nowDispMpaDto ) {
				
				nowDispMpaDto.setMpaMailAddress( this.mpaMailAddInput );
				nowDispMpaDto.setMpaAccount( this.mpaAccountInput );
				nowDispMpaDto.setMpaPassword( this.mpaPasswordInput );
				nowDispMpaDto.setSmtpServer( this.smtpServerInput );
				nowDispMpaDto.setPop3Server( this.pop3ServerInput );
				nowDispMpaDto.setSmtpPort( this.smtpPortInput );
				nowDispMpaDto.setPop3Port( this.pop3PortInput );
				nowDispMpaDto.setMpaName( this.mpaNameInput );
				nowDispMpaDto.setSmtpAuth( this.smtpAuthInput );
				if( false == this.smtpAuthInput ) {
					nowDispMpaDto.setSmtpAccount( null );
					nowDispMpaDto.setSmtpPassword( null );
				} else {
					nowDispMpaDto.setSmtpAccount( this.smtpAccountInput );
					nowDispMpaDto.setSmtpPassword( this.smtpPasswordInput );
				}
				nowDispMpaDto.setSmtpsFlg( this.smtpsFlgInput );
				nowDispMpaDto.setPop3sFlg( this.pop3sFlgInput );
				nowDispMpaDto.setSaveRecMail( this.saveRecMailInput );
				nowDispMpaDto.setMpaTermDeleteFlg( this.mpaTermDeleteFlgInput );
				nowDispMpaDto.setMpaTermDeleteDays( this.mpaTermDeleteDaysInput );
				nowDispMpaDto.setMpaCompleteDeleteFlg( this.mpaCompleteDeleteFlgInput );
				nowDispMpaDto.setMpsRowList( this.mpsRowItems );
				nowDispMpaDto.setMpfRowList( this.mpfRowItems );
				nowDispMpaDto.setMpdRowList( this.mpdRowItems );
				nowDispMpaDto.setHaUserRowList( this.haUserRowItems );
				nowDispMpaDto.setAllUserCheck( this.allUserCheck );
				nowDispMpaDto.setSmsNo( this.smsNo == null ? null : Integer.valueOf( this.smsNo ) ); 
			}
		}
		
		// 新規メールアプリの初期情報設定
		MailProAppExpDto mpaDto = 
			new MailProAppExpDto();
		
		// リストに保持
		this.setMailProStdData( mpaDto );
		this.mpaEditTarItems.add( mpaDto );
		
		// 画面入力値を設定
		this.mpaNameInput = mpaDto.getMpaName();
		this.mpaMailAddInput = null;
		this.mpaAccountInput = null;
		this.mpaPasswordInput = null;
		this.smtpAccountInput = null;
		this.smtpPasswordInput = null;
		this.smtpServerInput = null;
		this.pop3ServerInput = null;
		this.smtpPortInput = this.hmCommonLogic.getStrParam(null, null, "smtp.port");
		this.pop3PortInput = this.hmCommonLogic.getStrParam(null, null, "pop3.port");
		this.smtpAuthInput = true;
		this.smtpsFlgInput = false;
		this.pop3sFlgInput = false;
		this.saveRecMailInput = false;
		this.mpaTermDeleteFlgInput = false;
		this.mpaTermDeleteDaysInput = null;
		this.mpaCompleteDeleteFlgInput = true;
		this.mpsRowItems = mpaDto.getMpsRowList();
		this.mpfRowItems = mpaDto.getMpfRowList();
		this.mpdRowItems = mpaDto.getMpdRowList();
		this.haUserRowItems = mpaDto.getHaUserRowList();
		this.allUserCheck = false;
		this.smsNo = mpaDto.getSmsNo() == null ? null : mpaDto.getSmsNo().toString();
		
		// 現在選択されているインデックス値を保持
		this.selectedMpaIdx = this.mpaEditTarItems.size() - 1;
		// 残り登録可能数をデクリメント
		this.balanceAppCnt--;
		// 新規追加の件数をインクリメント
		this.newCnt++;
		
		return null;
	}
	
	/**
	 * 基本情報設定
	 * @param mpaDto
	 */
	private void setMailProStdData( MailProAppExpDto mpaDto ) {
		
		// アプリ名
		String mpaName = 
			this.hmma02000Logic.getNewMpaName( this.mpaEditTarItems );
		mpaDto.setMpaName( mpaName );
		
		// ポート番号
		mpaDto.setSmtpPort( this.hmCommonLogic.getStrParam(null, null, "smtp.port") );
		mpaDto.setPop3Port( this.hmCommonLogic.getStrParam(null, null, "pop3.port") );
		
		// 登録前の仮のアプリ識別番号
		mpaDto.setKariMpaNo( KARI_MPA_NAME + this.newCnt );
		// 新規追加を示すフラグ
		mpaDto.setNewFlg(true);
		
		// 基本状況設定
		List<MailProStatDto> mpsList = new ArrayList<MailProStatDto>();
		mpsList.add( new MailProStatDto( HmConst.MP_STD_STAT_YET, HmConst.MPS_COLOR_RED, true, true, 1 ) );
		mpsList.add( new MailProStatDto( HmConst.MP_STD_STAT_END, HmConst.MPS_COLOR_BLACK, true, true, 2 ) );
		mpaDto.setMpsRowList( this.hmma02000Logic.setMpsRowList( mpsList ) );
		
		// 基本フォルダ設定
		List<MailProFolderDto> mpfList = new ArrayList<MailProFolderDto>();
		List<HanyouMastDto> hmList = this.hmma02000Logic.getHmList( HmConst.HCD_MPF_STD );
		for( HanyouMastDto hmDto : hmList ) {
			
			// フォルダを一意に識別するための文字列
			String rndStr = 
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" + 
				this.hansokuUserDto.getCompanyCd() + "_" +
				this.hansokuUserDto.getHaUserId() + "_" +
				GrStr.getRandomStr();
			mpfList.add( new MailProFolderDto( hmDto.getItemName(), hmDto.getDspOrder(), true, true, rndStr ) );
		}
		mpaDto.setMpfRowList( this.hmma02000Logic.setMpfRowList( mpfList ) );
		
		// 販促ユーザリスト取得
		List<HansokuUserRowDto> haUserRowList = 
			this.hmma02000Logic.getHaUserRowList( this.hansokuUserDto.getCompanyCd() );
		mpaDto.setHaUserRowList( haUserRowList );
	}
	
	/**
	 * 編集対象変更
	 *
	 */
	public void doEdit() {
		
		// 表示していたアプリ情報の入力値チェック
		this.hmma02000Logic.validateInputData( 
				this.hansokuUserDto.getCompanyCd(),
				this.mpaEditTarItems, 
				this.mpaMailAddInput, 
				this.mpaNameInput, 
				this.selectedMpaIdx );
		
		// 表示していたアプリの情報を保持
		MailProAppExpDto nowDispMpaDto =
			this.mpaEditTarItems.get( this.selectedMpaIdx );
		if( null != nowDispMpaDto ) {
			
			nowDispMpaDto.setMpaMailAddress( this.mpaMailAddInput );
			nowDispMpaDto.setMpaAccount( this.mpaAccountInput );
			nowDispMpaDto.setMpaPassword( this.mpaPasswordInput );
			nowDispMpaDto.setSmtpServer( this.smtpServerInput );
			nowDispMpaDto.setPop3Server( this.pop3ServerInput );
			nowDispMpaDto.setSmtpPort( this.smtpPortInput );
			nowDispMpaDto.setPop3Port( this.pop3PortInput );
			nowDispMpaDto.setMpaName( this.mpaNameInput );
			nowDispMpaDto.setSmtpAuth( this.smtpAuthInput );
			if( false == this.smtpAuthInput ) {
				nowDispMpaDto.setSmtpAccount( null );
				nowDispMpaDto.setSmtpPassword( null );
			} else {
				nowDispMpaDto.setSmtpAccount( this.smtpAccountInput );
				nowDispMpaDto.setSmtpPassword( this.smtpPasswordInput );
			}
			nowDispMpaDto.setSmtpsFlg( this.smtpsFlgInput );
			nowDispMpaDto.setPop3sFlg( this.pop3sFlgInput );
			nowDispMpaDto.setSaveRecMail( this.saveRecMailInput );
			nowDispMpaDto.setMpaTermDeleteFlg( this.mpaTermDeleteFlgInput );
			nowDispMpaDto.setMpaTermDeleteDays( this.mpaTermDeleteDaysInput );
			nowDispMpaDto.setMpaCompleteDeleteFlg( this.mpaCompleteDeleteFlgInput );
			nowDispMpaDto.setMpsRowList( this.mpsRowItems );
			nowDispMpaDto.setMpfRowList( this.mpfRowItems );
			nowDispMpaDto.setMpdRowList( this.mpdRowItems );
			nowDispMpaDto.setHaUserRowList( this.haUserRowItems );
			nowDispMpaDto.setAllUserCheck( this.allUserCheck );
			nowDispMpaDto.setSmsNo( this.smsNo == null ? null : Integer.valueOf( this.smsNo ) );
		}
		
		// 選択されたアプリの情報を設定
		if( null != this.mpaEditTarItems
				&& 0 < this.mpaEditTarItems.size() 
				&& null != this.mpaEditTarItems.get( this.mpaEditTarIndex ) ) {
			
			MailProAppExpDto mpaDto = 
				this.mpaEditTarItems.get( this.mpaEditTarIndex );
			
			// アプリリスト内の変数から画面に表示する変数へ値を渡す
			if( null != mpaDto ) {
				this.mpaNameInput = mpaDto.getMpaName();
				this.mpaMailAddInput = mpaDto.getMpaMailAddress();
				this.mpaAccountInput = mpaDto.getMpaAccount();
				this.mpaPasswordInput = mpaDto.getMpaPassword();
				this.smtpAccountInput = mpaDto.getSmtpAccount();
				this.smtpPasswordInput = mpaDto.getSmtpPassword();
				this.smtpServerInput = mpaDto.getSmtpServer();
				this.pop3ServerInput = mpaDto.getPop3Server();
				this.smtpPortInput = mpaDto.getSmtpPort();
				this.pop3PortInput = mpaDto.getPop3Port();
				this.smtpAuthInput =  mpaDto.isSmtpAuth();
				this.smtpsFlgInput = mpaDto.isSmtpsFlg();
				this.pop3sFlgInput = mpaDto.isPop3sFlg();
				this.saveRecMailInput =  mpaDto.isSaveRecMail();
				this.mpaTermDeleteFlgInput = mpaDto.isMpaTermDeleteFlg();
				this.mpaTermDeleteDaysInput = mpaDto.getMpaTermDeleteDays();
				this.mpaCompleteDeleteFlgInput = mpaDto.isMpaCompleteDeleteFlg();
				this.mpsRowItems = mpaDto.getMpsRowList();
				this.mpfRowItems = mpaDto.getMpfRowList();
				this.mpdRowItems = mpaDto.getMpdRowList();
				this.haUserRowItems = mpaDto.getHaUserRowList();
				this.allUserCheck = mpaDto.isAllUserCheck();
				this.smsNo = mpaDto.getSmsNo() == null ? null : mpaDto.getSmsNo().toString();
			}
		}
		
		// 選択された情報のインデックスを保持
		this.selectedMpaIdx = this.mpaEditTarIndex;
	}

	/**
	 * メールアプリ情報設定
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="messageId,selectedMpaIdx")
	public Class doSetting() throws Exception {
		
		if( null == this.mpaEditTarItems ) {
			return null;
		}
		
		// 設定ボタン押下前に編集したアプリの入力値チェック
		this.hmma02000Logic.validateInputData( 
				this.hansokuUserDto.getCompanyCd(),
				this.mpaEditTarItems, 
				this.mpaMailAddInput, 
				this.mpaNameInput, 
				this.selectedMpaIdx );
		
		// 設定ボタン押下前に編集したアプリの情報を保持
		MailProAppExpDto nowDispMpaDto =
			this.mpaEditTarItems.get( this.selectedMpaIdx );
		if( null != nowDispMpaDto ) {
			
			nowDispMpaDto.setMpaMailAddress( this.mpaMailAddInput );
			nowDispMpaDto.setMpaAccount( this.mpaAccountInput );
			nowDispMpaDto.setMpaPassword( this.mpaPasswordInput );
			nowDispMpaDto.setSmtpServer( this.smtpServerInput );
			nowDispMpaDto.setPop3Server( this.pop3ServerInput );
			nowDispMpaDto.setSmtpPort( this.smtpPortInput );
			nowDispMpaDto.setPop3Port( this.pop3PortInput );
			nowDispMpaDto.setMpaName( this.mpaNameInput );
			nowDispMpaDto.setSmtpAuth( this.smtpAuthInput );
			if( false == this.smtpAuthInput ) {
				nowDispMpaDto.setSmtpAccount( null );
				nowDispMpaDto.setSmtpPassword( null );
			} else {
				nowDispMpaDto.setSmtpAccount( this.smtpAccountInput );
				nowDispMpaDto.setSmtpPassword( this.smtpPasswordInput );
			}
			nowDispMpaDto.setSmtpsFlg( this.smtpsFlgInput );
			nowDispMpaDto.setPop3sFlg( this.pop3sFlgInput );
			nowDispMpaDto.setSaveRecMail( this.saveRecMailInput );
			nowDispMpaDto.setMpaTermDeleteFlg( this.mpaTermDeleteFlgInput );
			nowDispMpaDto.setMpaTermDeleteDays( this.mpaTermDeleteDaysInput );
			nowDispMpaDto.setMpaCompleteDeleteFlg( this.mpaCompleteDeleteFlgInput );
			nowDispMpaDto.setMpsRowList( this.mpsRowItems );
			nowDispMpaDto.setMpfRowList( this.mpfRowItems );
			nowDispMpaDto.setMpdRowList( this.mpdRowItems );
			nowDispMpaDto.setHaUserRowList( this.haUserRowItems );
			nowDispMpaDto.setAllUserCheck( this.allUserCheck );
			nowDispMpaDto.setSmsNo( this.smsNo == null ? null : Integer.valueOf( this.smsNo ) );
		}
		
		// 登録・更新・削除
		try {
			this.hmma02000Logic.doSetting( 
					this.mpaEditTarItems, 
					this.hansokuUserDto );
		} catch( NotSingleRowUpdatedRuntimeException e ) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
		
		this.messageId = "Iapp1201";
		
		return null;
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * ユーザ登録・編集への遷移
	 * @return
	 */
	public Class doFinishHmma00100() {
		return Hmma00100Page.class;
	}
	
	/**
	 * 各種設定画面への遷移
	 * @return
	 */
	public Class doFinishHmma00200() {
		return Hmma00200Page.class;
	}
	
	/**
	 * 表示の設定画面遷移への処理
	 * @return
	 */
	public Class doFinishHmma00300() {
		return Hmma00300Page.class;
	}
	
	/**
	 * 自社情報の編集画面への遷移
	 * @return
	 */
	public Class doFinishHmma00221() {
		return Hmma00221Page.class;
	}
	
	/**
	 * 署名一覧画面への遷移
	 */
	public Class doHmma02004() {
		return Hmma02004Page.class;
	}
	
	/**
	 * 自画面への遷移（タブクリックによる）
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma02000() {
		return Hmma02000Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * アプリケーション追加ボタン 活性・不活性化
	 * @return
	 */
	public boolean getDoAddMailAppDisabled() {
		
		if( null == this.balanceAppCnt || 0 == this.balanceAppCnt ) {
			return true;
		} else {
			return false;
		}
	}
	
	/**
	 * アプリケーション追加ボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoAddMailAppLinkClass() {
		
		if( null == this.balanceAppCnt || 0 == this.balanceAppCnt ) {
			return "btn btn_5c_disabled fleft mr10";
		} else {
			return "btn btn_5c fleft mr10";
		}
	}
	
	/**
	 * 削除ボタン 活性・不活性化
	 * @return
	 */
	public boolean getDoDeleteDisabled() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return true;
		}
		
		return false;
	}
	
	/**
	 * 削除ボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoDeleteLinkClass() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return "btn btn_5c_disabled fleft mr10";
		}
		
		return "btn btn_5c fleft mr10";
	}
	
	
	/**
	 * アカウント名表示クラス
	 * @return
	 */
	public String getDoEditLinkClass() {
		
		try {
			
			if( this.selectedMpaIdx == this.mpaEditTarIndex ) {
				return "stay";
			} else {
				return "";
			}
				
		} catch( Exception e ) {
			return "";
		}
	}
	
	/**
	 * アカウント名オンクリックイベント
	 * @return
	 */
	public String getDoEditLinkOnclick() {
		
		try {
			
			if( null != this.mpaEditTarItems
					&& null != this.mpaEditTarItems.get( this.mpaEditTarIndex ) ) {
				return 	"linkSubmit('includeChildBody:hmma02000Form:mpaEditTarItems:" + this.mpaEditTarIndex + ":doEdit');";
			} else {
				return "";
			}
		} catch( Exception e ) {
			return "";
		}
	}
	
	
	
	/**
	 * メールアドレス入力オブジェクト 活性・不活性化
	 * @return
	 */
	public boolean getmpaMailAddInputDisabled() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return true;
		}
		
		return false;
	}
	
	/**
	 * メールアカウント入力オブジェクト 活性・不活性化
	 * @return
	 */
	public boolean getmpaAccountInputDisabled() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return true;
		}
		
		return false;
	}
	
	/**
	 * メールパスワード入力オブジェクト 活性・不活性化
	 * @return
	 */
	public boolean getmpaPasswordInputDisabled() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return true;
		}
		
		return false;
	}
	
	/**
	 * SMTPサーバ入力オブジェクト 活性・不活性化
	 * @return
	 */
	public boolean getsmtpServerInputDisabled() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return true;
		}
		
		return false;
	}
	
	/**
	 * POP3入力オブジェクト 活性・不活性化
	 * @return
	 */
	public boolean getpop3ServerInputDisabled() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return true;
		}
		
		return false;
	}
	
	/**
	 * SMTPポート入力オブジェクト 活性・不活性化
	 * @return
	 */
	public boolean getsmtpPortInputDisabled() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return true;
		}
		
		return false;
	}
	
	/**
	 * SMTPS有無オブジェクト 活性・不活性化
	 * @return
	 */
	public boolean getSmtpsFlgInputDisabled() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return true;
		}
		
		return false;
	}
	
	/**
	 * POP3ポート入力オブジェクト 活性・不活性化
	 * @return
	 */
	public boolean getpop3PortInputDisabled() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return true;
		}
		
		return false;
	}
	
	/**
	 * POP3S有無オブジェクト 活性・不活性化
	 * @return
	 */
	public boolean getPop3sFlgInputDisabled() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return true;
		}
		
		return false;
	}
	
	/**
	 * 名称入力オブジェクト 活性・不活性化
	 * @return
	 */
	public boolean getmpaNameInputDisabled() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return true;
		}
		
		return false;
	}
	
	/**
	 * SMTP認証設定オブジェクト 活性・不活性化
	 * @return
	 */
	public boolean getSmtpAuthInputDisabled() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return true;
		}
		
		return false;
	}
	
	
	/**
	 * 受信メール保存設定オブジェクト 活性・不活性化
	 * @return
	 */
	public boolean getSaveRecMailInputDisabled() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return true;
		}
		
		return false;
	}
	
	/**
	 * 受信メールをサーバから削除する設定オブジェクト 活性・不活性化
	 * @return
	 */
	public boolean getMpaTermDeleteFlgInputDisabled() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return true;
		}
		
		return false;
	}
	/**
	 * 削除指定期間設定オブジェクト 活性・不活性化
	 * @return
	 */
	public boolean getMpaTermDeleteDaysInputDisabled() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return true;
		}
		
		return false;
	}
	/**
	 * メールデータ削除時、受信メールをサーバから削除する設定オブジェクト 活性・不活性化
	 * @return
	 */
	public boolean getMpaCompleteDeleteFlgInputDisabled() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return true;
		}
		
		return false;
	}
	
	/**
	 * メールアプリ参照権限設定オブジェクト 活性・不活性化
	 * @return
	 */
	public boolean getAllUserCheckDisabled() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return true;
		}
		
		return false;
	}
	
	/**
	 * メールアプリ参照権限設定オブジェクト 活性・不活性化
	 * @return
	 */
	public boolean getUserSelectedDisabled() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return true;
		}
		
		return false;
	}
	
	/**
	 * 受信メール保存設定オブジェクト 活性・不活性化
	 * @return
	 */
	public boolean getsmsNoDisabled() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return true;
		}
		
		return false;
	}
	
	/**
	 * 設定ボタンリンク 活性・不活性化によるクラス
	 * @return
	 */
	public String getDoSettingLinkClass() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return "btn btn_5c_disabled centerAuto";
		}
		
		return "btn btn_5c centerAuto";
	}
	
	/**
	 * 設定ボタン 活性・不活性化
	 * @return
	 */
	public boolean getDoSettingDisabled() {
		
		if( null == this.mpaEditTarItems
				|| 1 > this.mpaEditTarItems.size() ) {
			return true;
		}
		
		return false;
	}
	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
}
