/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;
import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.dto.MailProStatDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.logic.HmMailProUpdMailBoxUsedSizeLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ジョイントメール一覧
 * @author ootsubo
 *
 */
public class Hmma01600Page extends Hmma016Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private final String PAGE_ID = "hmma_hmma016_hmma01600";

	/**
	 * 設定項目判断値(フォルダ移動)
	 */
	public final String MOVE_FOLDER = "1";

	/**
	 * 設定項目の項目値(状況 nullラベル)
	 */
	public final String UPD_INFO_MPS_NULL_VALUE = "mpsNull";

	/**
	 * 設定項目の項目ラベル(状況 nullラベル)
	 */
	public final String UPD_INFO_MPS_NULL_LABEL = "状況";

	/**
	 * 設定項目の項目値(担当 nullラベル)
	 */
	public final String UPD_INFO_HAUSER_NULL_VALUE = "haUserNull";

	/**
	 * 設定項目の項目ラベル(担当 nullラベル)
	 */
	public final String UPD_INFO_HAUSER_NULL_LABEL = "担当";

	/**
	 * 設定項目の項目値(緊急 nullラベル)
	 */
	public final String UPD_INFO_EMG_NULL_VALUE = "emgNull";

	/**
	 * 設定項目の項目ラベル(緊急 nullラベル)
	 */
	public final String UPD_INFO_EMG_NULL_LABEL = "緊急";

	/**
	 * 設定項目の項目値(開封状況 nullラベル)
	 */
	public final String UPD_INFO_READEDSTS_NULL_VALUE = "readedStsNull";

	/**
	 * 設定項目の項目ラベル(開封状況 nullラベル)
	 */
	public final String UPD_INFO_READEDSTS_NULL_LABEL = "開封状況";

	/**
	 * 設定項目の項目値(設定解除)
	 */
	public final String UPD_INFO_CLEAR_VALUE = "clear";

	/**
	 * 設定項目の項目ラベル(設定解除)
	 */
	public final String UPD_INFO_CLEAR_LABEL = "【設定解除】";

	/**
	 * 緊急設定選択リストの項目値(設定しない)
	 */
	public final String EMG_CLEAR_VALUE = "clear";

	/**
	 * 緊急設定選択リストの項目ラベル(設定しない)
	 */
	public final String EMG_CLEAR_LABEL = "設定解除";

	/**
	 * 緊急設定選択リストの項目値(設定する)
	 */
	public final String EMG_SET_VALUE = "emg";

	/**
	 * 緊急設定選択リストの項目ラベル(設定する)
	 */
	public final String EMG_SET_LABEL = "設定する";

	/**
	 * 添付ファイル有無での検索条件(無し)
	 */
	public static final String SEARCH_APPEND_NOT_EXSIT = "1";

	/**
	 * 添付ファイル有無での検索条件(有り)
	 */
	public static final String SEARCH_APPEND_EXSIT = "2";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01600Logic hmma01600Logic;

	/**
	 * メールディスク空き容量が無くなったときのメッセージ
	 */
	public static final String NO_DISK_MESSAGE = "Iapp1162";

	/**
	 * メッセージID
	 */
	@PageScope
	public String messageId;

	/**
	 * ディレクトリ内ファイル数オーバーメッセージID
	 */
	@PageScope
	public String messageIdDirLimitOver;

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmma01600Page.class);

	/**
	 * ディスク使用容量更新ロジック
	 */
	public transient HmMailProUpdMailBoxUsedSizeLogic hmMailProUpdMailBoxUsedSizeLogic;

/*----------------------------------------------*/
/* 表示設定項目									*/
/*----------------------------------------------*/
	/**
	 * 状況リスト
	 */
	@PageScope
	public List<FormListDto> mpsNoItems;

	/**
	 * 状況リスト非表示フラグ
	 */
	@PageScope
	public boolean dispMpsListFlg;

	/**
	 * 販促ユーザ(担当者)リスト
	 */
	@PageScope
	public List<FormListDto> haUserIdItems;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit01600Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit01600Index;

	/**
	 * 汎用検索項目リスト
	 */
	@PageScope
	public List<FormListDto> searchHanyouCondItems;

	/**
	 * 利用サイズ
	 */
	@PageScope
	public BigDecimal coMailBoxUsedSize;

/*----------------------------------------------*/
/* 一括設定項目									*/
/*----------------------------------------------*/
	/**
	 * 移動対象フォルダNo
	 */
	@PageScope
	public String mpfNoInput;
	/**
	 * 移動対象フォルダNo
	 */
	@PageScope
	public String mpfNoInputTop;
	/**
	 * 移動対象フォルダNo
	 */
	@PageScope
	public String mpfNoInputBottom;
	/**
	 * 移動対象フォルダリスト
	 */
	@PageScope
	public List<FormListDto> mpfNoInputTopItems;
	/**
	 * 移動対象フォルダリスト
	 */
	@PageScope
	public List<FormListDto> mpfNoInputBottomItems;

	/**
	 * 設定対象振り分けルールNo
	 */
	@PageScope
	public String mpdNoInput;
	/**
	 * 設定対象振り分けルールNo
	 */
	@PageScope
	public String mpdNoInputTop;
	/**
	 * 設定対象振り分けルールNo
	 */
	@PageScope
	public String mpdNoInputBottom;
	/**
	 * 設定対象振り分けルールリスト
	 */
	@PageScope
	public List<FormListDto> mpdNoInputTopItems;
	/**
	 * 設定対象振り分けルールリスト
	 */
	@PageScope
	public List<FormListDto> mpdNoInputBottomItems;

	/**
	 * 設定対象状態番号
	 */
	@PageScope
	public String mpsNoInput;
	/**
	 * 設定対象状態番号
	 */
	@PageScope
	@Required
	public String mpsNoInputTop;
	/**
	 * 設定対象状態番号
	 */
	@PageScope
	@Required
	public String mpsNoInputBottom;
	/**
	 * 設定対象状態リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mpsNoInputTopItems;
	/**
	 * 設定対象状態リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mpsNoInputBottomItems;

	/**
	 * 設定対象担当者コード
	 */
	@PageScope
	public String haUserIdInput;
	/**
	 * 設定対象担当者コード
	 */
	@PageScope
	@Required
	public String haUserIdInputTop;
	/**
	 * 設定対象担当者コード
	 */
	@PageScope
	@Required
	public String haUserIdInputBottom;
	/**
	 * 設定対象担当者リスト
	 */
	@SubapplicationScope
	public List<FormListDto> haUserIdInputTopItems;
	/**
	 * 設定対象担当者リスト
	 */
	@SubapplicationScope
	public List<FormListDto> haUserIdInputBottomItems;

	/**
	 * 緊急設定有無
	 */
	@PageScope
	public String emgInput;
	/**
	 * 緊急設定有無
	 */
	@PageScope
	@Required
	public String emgInputTop;
	/**
	 * 緊急設定有無
	 */
	@PageScope
	@Required
	public String emgInputBottom;
	/**
	 * 緊急設定有無選択肢リスト
	 */
	@SubapplicationScope
	public List<FormListDto> emgInputTopItems;
	/**
	 * 緊急設定有無選択肢リスト
	 */
	@SubapplicationScope
	public List<FormListDto> emgInputBottomItems;

	/**
	 * フォルダ移動または振分ルールの
	 * どちらを設定するのか判断する値
	 * 1：フォルダ移動
	 * 2：振分ルール
	 */
	@PageScope
	public String selUpdInfo;
	/**
	 * フォルダ移動または振分ルールの
	 * どちらを設定するのか判断する値
	 * (上部ラジオボタン)
	 * 1：フォルダ移動
	 * 2：振分ルール
	 */
	@PageScope
	public String selUpdInfoTop;
	/**
	 * フォルダ移動または振分ルールの
	 * どちらを設定するのか判断する値
	 * (下部ラジオボタン)
	 * 1：フォルダ移動
	 * 2：振分ルール
	 */
	@PageScope
	public String selUpdInfoBottom;

	/**
	 * 開封状況
	 */
	@PageScope
	public String readedStsInput;
	/**
	 * 開封状況
	 */
	@PageScope
	@Required
	public String readedStsInputTop;
	/**
	 * 開封状況
	 */
	@PageScope
	@Required
	public String readedStsInputBottom;
	/**
	 * 開封状況リスト
	 */
	@SubapplicationScope
	public List<FormListDto> readedStsInputTopItems;
	/**
	 * 開封状況リスト
	 */
	@SubapplicationScope
	public List<FormListDto> readedStsInputBottomItems;

/*----------------------------------------------*/
/* メール一覧項目								*/
/*----------------------------------------------*/
	/**
	 * メール一覧リストインデックス
	 */
	public int mailDataIndex;

	/**
	 * メール一覧リスト
	 */
	@PageScope
	public List<MailDataDto> mailDataItems;

	/**
	 * 画面入力用削除フラグ
	 */
	@PageScope
	public boolean chkFlgInput;

	/**
	 * 日時
	 */
	@PageScope
	public Timestamp mdDate;

	/**
	 * 日時(文字列)
	 */
	@PageScope
	public String mdDateStr;

	/**
	 * 状態名称
	 */
	@PageScope
	public String mpsName;

	/**
	 * 緊急フラグ
	 */
	@PageScope
	public boolean emgFlg;

	/**
	 * 添付ファイル有無フラグ
	 */
	@PageScope
	public boolean appendFlg;

	/**
	 * 件名
	 */
	@PageScope
	public String subject;

	/**
	 * 件名有無フラグ
	 */
	@PageScope
	public boolean subjectFlg;

	/**
	 * 宛先／差出人名
	 */
	@PageScope
	public String name;

	/**
	 * 宛先／差出人メールアドレス
	 */
	@PageScope
	public String address;

	/**
	 * 担当者名
	 */
	@PageScope
	public String haUserName;

	/**
	 * 一覧ヘッダ(宛先／差出人名)
	 */
	@SubapplicationScope
	public String nameTitle;

	/**
	 * 一覧ヘッダ(宛先／差出人メールアドレス)
	 */
	@PageScope
	public String addressTitle;

	/**
	 * コメント
	 */
	@PageScope
	public String comment;

	/**
	 * コメント(表示用)
	 */
	@PageScope
	public String commentDisp;

	// プレビューにより更新された値保持項目
	/**
	 * 更新日付（文字列）
	 */
	@PageScope
	public String timestampStrPrevUpd;


/*----------------------------------------------*/
/* 制御項目 									*/
/*----------------------------------------------*/
	/**
	 * アプリ選択ボタン押下フラグ
	 */
	public boolean mpaBtnClick;

	/**
	 * ガジェットからの遷移フラグ
	 */
	public boolean fromGadgetRedirectFlg;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01600;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01600;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01600;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01600;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01600;

/*----------------------------------------------*/
/* 保持項目										*/
/*----------------------------------------------*/
	/**
	 * メール一覧画面制御項目
	 * メール一覧件数
	 * ※offset指定なしで全件分
	 * hmma01602に渡す
	 */
	@SubapplicationScope
	public int mailDataAllCnt;

	/**
	 * htmlメール表示許可フラグ
	 * 初期化してhmma01602に渡す
	 */
	@SubapplicationScope
	public boolean dispHtmlMail;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception, IOException, MessagingException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.setInitData();

		//ディスク使用容量更新
		hmMailProUpdMailBoxUsedSizeLogic.setCompanyCd(this.hansokuUserDto.getCompanyCd());
		//バッチ（Hmma01698STask）では５分前だったけど画面では現在にした
		Timestamp timestamp = GrDate.getSysTimestamp();
		hmMailProUpdMailBoxUsedSizeLogic.updMailBoxUsedSize(timestamp);

		return null;
	}

	/**
	 * アプリケーションに必要なデータを取得
	 * @throws Exception
	 * @throws IOException
	 * @throws MessagingException
	 */
	private void setInitData() throws Exception, IOException, MessagingException {

		// 画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// アプリ情報とフォルダ情報を取得
		boolean isData = false;
		// ログイン直後、またはサイドメニューからの遷移の場合
		if( true == this.isInitPageMailPro() ) {

			// リスト版一覧での参照履歴消去
			this.session.setAttribute( LIST_SELECT_IDX_01600, null );
			this.session.setAttribute( LIST_SELECT_IDX_01604, null );
			this.session.setAttribute( LIST_SELECT_IDX_01605, null );

			isData = this.getInitMpAppFolderData();

			// メール受信(ディスク容量に空きがある場合のみ)
			// 09/03/30 ootsubo ユーザ操作による受信処理は出来るだけ行わないようにする。
			if( false == NO_DISK_MESSAGE.equals( this.messageId ) ) {
				// 受信メール格納フォルダが選択された場合のみ
				if( false == HmConst.MP_STD_FOLDER_SEND.equals( this.selMpfName )
						&& false == HmConst.MP_STD_FOLDER_BOX.equals( this.selMpfName ) ) {
					this.ReceiveMail( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
				}
			}
		} else {
			if( false == fromGadgetRedirectFlg ) {
				isData = this.getMpAppFolderData();
			} else {
				isData = this.getMpAppFolderDataFromGadget();
			}
		}

		this.prevNoSideMenuFlg = true;

		if( false == isData ) {
			return;
		}

		// メールデータ検索
		this.searchMailData( false );

		this.selUpdInfoTop = MOVE_FOLDER;
		this.selUpdInfoBottom = MOVE_FOLDER;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// メールアプリ一覧取得
		if( null == this.selListMpaNoItems || 0 == this.selListMpaNoItems.size() ) {
			this.setInitData();
		} else {
			// メールフォルダ一覧取得
			// 未読件数を取得する為に毎回フォルダデータを取得し直す
			this.mpfRowItems =
				this.hmma01600Logic.getMpfRowList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
		}

		// 状態表示設定
		if( false == HmConst.MP_STD_FOLDER_SEND.equals( this.selMpfName ) ) {
			this.dispMpsListFlg = true;
		} else {
			this.dispMpsListFlg = false;
		}

		// 検索条件の取得
		this.getSearchCondition();
		// 設定項目取得
		this.setInputItems();

		super.prerender();

		CompanyDto companyDto = this.hmma01600Logic.getCompanyDto(this.hansokuUserDto.getCompanyCd());
		//利用サイズ(表示用)
		coMailBoxUsedSize = companyDto.getCoMailBoxUsedSize();
		if (coMailBoxUsedSize != null) {
			if (coMailBoxUsedSize.signum() == -1) {
				coMailBoxUsedSize = new BigDecimal(0);
			}
		} else {
			coMailBoxUsedSize = new BigDecimal(0);
		}

		// メッセージ設定
		// メールボックスの容量について
		this.messageId =
			this.hmma01600Logic.checkMailBoxSize( companyDto );
		// アプリケーションが未登録の場合
		if( null == this.selListMpaNoItems || 1 > this.selListMpaNoItems.size() ) {
			this.messageId = "Iapp1163";
		}
		if( false == GrStr.isBlank( this.messageId ) ) {
			FacesMessageUtil.addInfoMessage( this.messageId );
		}
		this.messageId = null;

		// メール送信に失敗した際のメッセージ表示
		if( false == GrStr.isBlank( this.mailSendErrorMsgNo ) ) {
			FacesMessageUtil.addInfoMessage( this.mailSendErrorMsgNo );
			this.mailSendErrorMsgNo = null;
		}

		// メール一覧表示方法設定 10/06/16
		if( true == GrStr.isBlank( this.dispMailListKbn ) ) {
			if( true == GrStr.isBlank( this.getHansokuUserDto().getHaJmlistDispKbn() ) ) {
				this.dispMailListKbn = DISP_NORMAL;
			} else {
				this.dispMailListKbn = this.getHansokuUserDto().getHaJmlistDispKbn();
			}
		}

		return null;
	}

	/**
	 * 初期表示するアプリケーションがジョイントメール
	 * かつ、サイドメニューからのメニュークリックにより遷移してきた場合はtrueを返す
	 * @return
	 */
	private boolean isInitPageMailPro() {

		// ログインユーザの最新の情報を取得(ログイン後にユーザ情報が編集される事もあるため)
		HansokuUserDto haUserDto =
			this.hmma01600Logic.getHaUser( this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId() );

		if( ( null == this.prevNoSideMenuFlg || false == this.prevNoSideMenuFlg )
				&& PAGE_ID.equals( haUserDto.getInitPartId() )
				&& null != haUserDto.getInitMailApp()
				&& null != haUserDto.getInitMailFolder() ) {
			return true;
		}

		return false;
	}

	/**
	 * 検索条件の取得
	 *
	 */
	private void getSearchCondition() {

		// メール状況リスト取得
		this.mpsNoItems =
			this.hmMailProStatLogic.getMpsList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo, null );
		this.mpsNoItems.add( new FormListDto( STAT_ALL_LABEL, STAT_ALL_VALUE ) );
		// 販促ユーザ(担当者)リスト取得
		this.haUserIdItems =
			this.hmHansokuUserLogic.getTaEigyouList( this.hansokuUserDto.getCompanyCd(), null );
		// １ページのデータ件数リストの設定
		this.pageLimit01600Items =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_LISTNUM_CD );

		// 汎用検索項目リスト
		this.searchHanyouCondItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_SEARCH_CONDITION_CD );

		// 添付ファイル有無で検索する際の選択値
		this.searchAppendItems = new ArrayList<FormListDto>();
		this.searchAppendItems.add( new FormListDto( "無し", SEARCH_APPEND_NOT_EXSIT ) );
		this.searchAppendItems.add( new FormListDto( "有り", SEARCH_APPEND_EXSIT ) );
	}

	/**
	 * 設定項目取得
	 *
	 */
	private void setInputItems() {

		// メール状況リスト取得
		this.mpsNoInputTopItems =
			this.hmMailProStatLogic.getMpsList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo, null );
		// 10/06/16 split対応
		this.mpsNoInputSplitItems =
			this.hmMailProStatLogic.getMpsList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo, null );
		this.mpsNoInputTopItems.add( 0, new FormListDto( UPD_INFO_MPS_NULL_LABEL, UPD_INFO_MPS_NULL_VALUE ) );
		this.mpsNoInputTopItems.add( new FormListDto( UPD_INFO_CLEAR_LABEL, UPD_INFO_CLEAR_VALUE ) );
		this.mpsNoInputSplitItems.add( 0, new FormListDto( UPD_INFO_MPS_NULL_LABEL_SPLIT, UPD_INFO_MPS_NULL_VALUE ) );
		this.mpsNoInputSplitItems.add( new FormListDto( UPD_INFO_CLEAR_LABEL, UPD_INFO_CLEAR_VALUE ) );
		// 販促ユーザ(担当者)リスト取得
		this.haUserIdInputTopItems =
			this.hmHansokuUserLogic.getTaEigyouList( this.hansokuUserDto.getCompanyCd(), null );
		this.haUserIdInputSplitItems =
			this.hmHansokuUserLogic.getTaEigyouList( this.hansokuUserDto.getCompanyCd(), null );
		this.haUserIdInputTopItems.add( 0, new FormListDto( UPD_INFO_HAUSER_NULL_LABEL, UPD_INFO_HAUSER_NULL_VALUE ) );
		this.haUserIdInputTopItems.add( new FormListDto( UPD_INFO_CLEAR_LABEL, UPD_INFO_CLEAR_VALUE ) );
		this.haUserIdInputSplitItems.add( 0, new FormListDto( UPD_INFO_HAUSER_NULL_LABEL_SPLIT, UPD_INFO_HAUSER_NULL_VALUE ) );
		this.haUserIdInputSplitItems.add( new FormListDto( UPD_INFO_CLEAR_LABEL, UPD_INFO_CLEAR_VALUE ) );
		// 緊急設定有無リスト作成
		this.emgInputTopItems = new ArrayList<FormListDto>();
		this.emgInputTopItems.add( 0, new FormListDto( UPD_INFO_EMG_NULL_LABEL, UPD_INFO_EMG_NULL_VALUE ) );
		this.emgInputTopItems.add( new FormListDto( EMG_CLEAR_LABEL, EMG_CLEAR_VALUE ) );
		this.emgInputTopItems.add( new FormListDto( EMG_SET_LABEL, EMG_SET_VALUE ) );
		// 移動先フォルダリスト取得
		this.setMoveMpfList();
		// 振り分けルールリスト
		this.mpdNoInputTopItems =
			this.hmMailProDivideLogic.getMpdList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
		// 開封状況リスト
		this.readedStsInputTopItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_READ_STS );
		this.readedStsInputTopItems.add( 0, new FormListDto( UPD_INFO_READEDSTS_NULL_LABEL, UPD_INFO_READEDSTS_NULL_VALUE ) );

		// 画面下部の入力項目にコピー(問題無いのでそのまま代入)
		this.mpsNoInputBottomItems = this.mpsNoInputTopItems;
		this.haUserIdInputBottomItems = this.haUserIdInputTopItems;
		this.emgInputBottomItems = this.emgInputTopItems;
		this.mpfNoInputBottomItems = this.mpfNoInputTopItems;
		this.mpdNoInputBottomItems = this.mpdNoInputTopItems;
		this.readedStsInputBottomItems = this.readedStsInputTopItems;
	}

	/**
	 * アプリ情報とフォルダ情報を取得(サイドメニューからの遷移時)
	 * @return　データが存在しない場合はfalseを返す
	 */
	private boolean getInitMpAppFolderData() {

		// ログインユーザの最新の情報を取得(ログイン後にユーザ情報が編集される事もあるため)
		HansokuUserDto haUserDto =
			this.hmma01600Logic.getHaUser( this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId() );

		// メールアプリ一覧取得
		// 選択アプリリスト取得
		this.selListMpaNoItems =
			this.hmMailProAppLogic.getMpaList( this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), null, null );
		if( null != selListMpaNoItems && 1 <= this.selListMpaNoItems.size() ) {

			// 最初に表示するアプリを設定
			this.selMpaNo =
				this.hmma01600Logic.getInitMpaNo(
						haUserDto.getCompanyCd(),
						haUserDto.getInitMailApp(),
						this.hansokuUserDto.getHaUserId() );
			if( null == this.selMpaNo ) {
				return false;
			}
		} else {
			return false;
		}

		this.selListMpaNo = this.selMpaNo.toString();

		// メールフォルダ一覧取得
		this.mpfRowItems =
			this.hmma01600Logic.getMpfRowList( haUserDto.getCompanyCd(), this.selMpaNo );
		if( null != mpfRowItems && 1 <= this.mpfRowItems.size() ) {

			// 最初に表示するフォルダを設定
			MailProFolderRowDto mpfRowDto = this.mpfRowItems.get( this.selMpfRowIdx );
			if( null != mpfRowDto.getMpfColItems() && 1 <= mpfRowDto.getMpfColItems().size() ) {

				MailProFolderDto mpfDto = new MailProFolderDto();
				if( this.selMpaNo.equals( haUserDto.getInitMailApp() ) ) {
					mpfDto =
						this.hmma01600Logic.getInitMailFolder(
								haUserDto.getCompanyCd(),
								haUserDto.getInitMailApp(),
								haUserDto.getInitMailFolder() );
				} else {
					mpfDto =
						this.hmma01600Logic.getInitMailFolder(
								haUserDto.getCompanyCd(),
								this.selMpaNo );
				}
				this.selMpfNo = mpfDto.getMpfNo();
				this.selMpfName = mpfDto.getMpfName();
				if( HmConst.MP_STD_FOLDER_REC.equals( mpfDto.getMpfName() ) ) {
					this.nameTitle = "差出人";
					this.addressTitle = "差出人メールアドレス";
				} else if( HmConst.MP_STD_FOLDER_SEND.equals( mpfDto.getMpfName() ) ) {
					this.nameTitle = "宛先";
					this.addressTitle = "宛先メールアドレス";
				} else {
					this.nameTitle = "宛先／差出人";
					this.addressTitle = "宛先／差出人メールアドレス";
				}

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

			} else {
				return false;
			}
		} else {
			return false;
		}

		return true;
	}

	/**
	 * アプリ情報とフォルダ情報を取得
	 * @return　データが存在しない場合はfalseを返す
	 */
	private boolean getMpAppFolderData() {

		// メールアプリ一覧取得
		// 選択アプリリスト取得
		this.selListMpaNoItems =
			this.hmMailProAppLogic.getMpaList( this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), null, null );

		if( null == this.selListMpaNo ) {
			if( null != selListMpaNoItems && 1 <= this.selListMpaNoItems.size() ) {
				this.selMpaNo = this.selListMpaNoItems.get(0).getMpaNo();
			}
		} else {
			this.selMpaNo = Integer.valueOf( this.selListMpaNo );
		}

		// メールフォルダ一覧取得
		this.mpfRowItems =
			this.hmma01600Logic.getMpfRowList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
		if( null != mpfRowItems && 1 <= this.mpfRowItems.size() ) {

			// 最初に表示するフォルダを設定
			if( this.selMpfRowIdx >= this.mpfRowItems.size() ) {
				this.selMpfRowIdx = 0;
			}
			MailProFolderRowDto mpfRowDto = this.mpfRowItems.get( this.selMpfRowIdx );
			if( null != mpfRowDto.getMpfColItems() && 1 <= mpfRowDto.getMpfColItems().size() ) {
				if( this.selMpfColIdx >= mpfRowDto.getMpfColItems().size() ) {
					this.selMpfColIdx = 0;
				}
				MailProFolderDto mpfDto = mpfRowDto.getMpfColItems().get( this.selMpfColIdx );
				this.selMpfNo = mpfDto.getMpfNo();
				this.selMpfName = mpfDto.getMpfName();
				if( HmConst.MP_STD_FOLDER_REC.equals( mpfDto.getMpfName() ) ) {
					this.nameTitle = "差出人";
					this.addressTitle = "差出人メールアドレス";
				} else if( HmConst.MP_STD_FOLDER_SEND.equals( mpfDto.getMpfName() ) ) {
					this.nameTitle = "宛先";
					this.addressTitle = "宛先メールアドレス";
				} else {
					this.nameTitle = "宛先／差出人";
					this.addressTitle = "宛先／差出人メールアドレス";
				}

			} else {
				return false;
			}
		} else {
			return false;
		}

		return true;
	}

	/**
	 * アプリ情報とフォルダ情報を取得（ガジェットからの遷移時）
	 * @return　データが存在しない場合はfalseを返す
	 */
	private boolean getMpAppFolderDataFromGadget() {

		// メールアプリ一覧取得
		// 選択アプリリスト取得
		this.selListMpaNoItems =
			this.hmMailProAppLogic.getMpaList( this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), null, null );

		if( null == this.selListMpaNo ) {
			if( null != selListMpaNoItems && 1 <= this.selListMpaNoItems.size() ) {
				this.selMpaNo = this.selListMpaNoItems.get(0).getMpaNo();
			}
		} else {
			this.selMpaNo = Integer.valueOf( this.selListMpaNo );
		}

		// メールフォルダ一覧取得
		this.mpfRowItems =
			this.hmma01600Logic.getMpfRowList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
		if( null != mpfRowItems && 1 <= this.mpfRowItems.size() ) {

			for( int i=0; i<this.mpfRowItems.size(); i++ ) {

				MailProFolderRowDto mpfRowDto = this.mpfRowItems.get( i );

				for( int j=0; j<mpfRowDto.getMpfColItems().size(); j++ ) {

					MailProFolderDto mpfDto = mpfRowDto.getMpfColItems().get( j );

					if( true == mpfDto.getMpfNo().equals( this.selMpfNo ) ) {
						this.selMpfName = mpfDto.getMpfName();
						if( HmConst.MP_STD_FOLDER_REC.equals( mpfDto.getMpfName() ) ) {
							this.nameTitle = "差出人";
							this.addressTitle = "差出人メールアドレス";
						} else if( HmConst.MP_STD_FOLDER_SEND.equals( mpfDto.getMpfName() ) ) {
							this.nameTitle = "宛先";
							this.addressTitle = "宛先メールアドレス";
						} else {
							this.nameTitle = "宛先／差出人";
							this.addressTitle = "宛先／差出人メールアドレス";
						}

						this.selMpfRowIdx = i;
						this.selMpfColIdx = j;

						return true;
					}
				}
			}

		} else {
			return false;
		}

		this.selMpfRowIdx = 0;
		this.selMpfColIdx = 0;

		return true;
	}

	/**
	 * 移動先フォルダリスト取得
	 *
	 */
	private void setMoveMpfList() {

		boolean smdFlg = true == HmConst.MP_STD_FOLDER_SEND.equals( this.selMpfName ) ? true : false;
		boolean rmdFlg = true == HmConst.MP_STD_FOLDER_REC.equals( this.selMpfName ) ? true : false;

		Integer mpfNo = null;
		if( true == smdFlg && false == rmdFlg ) {
			mpfNo =
				this.hmma01600Logic.getNotInFolderNo( true, this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
		} else if( false == smdFlg && true == rmdFlg ) {
			mpfNo =
				this.hmma01600Logic.getNotInFolderNo( false, this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
		} else {
			this.mpfNoInputTopItems =
				this.hmMailProFolderLogic.getMpfList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo, this.selMpfNo );

			return;
		}

		this.mpfNoInputTopItems =
			this.hmMailProFolderLogic.getMpfList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo, mpfNo, this.selMpfNo );
	}

	/**
	 * メールデータ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void searchMailData( final boolean initPageFlg ) throws IOException {

		// split画面 選択メールインデックス初期化
		this.nowPreviewIdx = "0";

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 初期検索時のソート順
		if( GrStr.isBlank( this.sortType01600 ) ) {
			// デフォルトソートは日時の降順
			this.sortType01600 = HmConst.SORT_MP_DATE_DESC;
		}

		// 全件数取得
		this.allDataCnt =
			this.hmma01600Logic.selectCntByInputCond( this, this.hansokuUserDto.getCompanyCd() );

		// ページ遷移情報を設定
		this.setPageMoveInfo( initPageFlg );

		// メールデータ一覧の取得（ページ単位）
		this.mailDataItems =
			this.hmma01600Logic.selectByInputCond( this, this.hansokuUserDto.getCompanyCd() );

		// 09/12/22 ootsubo
		// 1.エスケープ文字に置換する。
		// ＃速度に影響があるならやめる（100件程度なので問題ないと思われるが）。
		Iterator itr = this.mailDataItems.iterator();
		MailDataDto mdDto = null;
        while(itr.hasNext()){

            mdDto = (MailDataDto)itr.next();

            //同じメールが複数件受信されている場合はリストから削除。（チケットID：#7320）
            //次ページに同じメールが、またがる場合もあるが、まれなので対応しない
            //取得件数もページ遷移がずれたらヤダから減らさない
            boolean existsFlg = false;
            if (mdDto.getUid() != null) {
    			for( MailDataDto mailDataDto : this.mailDataItems ) {
    				if (!mdDto.getMdNo().equals(mailDataDto.getMdNo()) && mdDto.getUid().equals(mailDataDto.getUid())) {
    					existsFlg = true;
    					break;
    				}
    			}
    			if (existsFlg) {
    				itr.remove();
    				continue;
    			}
            }

			mdDto.setSubject( GrStr.sanitizing( mdDto.getSubject().replace( "\r\n", "" ).replace( "\n", "" ) ) );
			mdDto.setCommentDisp( GrStr.sanitizing( mdDto.getComment() ).replace( "\r\n", "<br/>" ).replace( "\n", "<br/>" ) );
        }

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01600 == null ? 0 : this.page01600;
		this.clkPrevFlg = this.clkPrevFlg01600 == null ? false : this.clkPrevFlg01600;
		this.clkNextFlg = this.clkNextFlg01600 == null ? false : this.clkNextFlg01600;
		this.clkLastFlg = this.clkLastFlg01600 == null ? false : this.clkLastFlg01600;
		this.lastPageNum = this.lastPageNum01600 == null ? 0 : this.lastPageNum01600;

		this.page01600 = null;
		this.clkPrevFlg01600 = null;
		this.clkNextFlg01600 = null;
		this.clkLastFlg01600 = null;
		this.lastPageNum01600 = null;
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

		//ディスク使用容量更新
		hmMailProUpdMailBoxUsedSizeLogic.setCompanyCd(this.hansokuUserDto.getCompanyCd());
		//バッチ（Hmma01698STask）では５分前だったけど画面では現在にした
		Timestamp timestamp = GrDate.getSysTimestamp();
		hmMailProUpdMailBoxUsedSizeLogic.updMailBoxUsedSize(timestamp);

		// データ検索
		this.searchMailData( true );

		return null;
	}

	/**
	 * 削除ボタン(上部)押下時処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +														// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +															// 一覧検索条件
				"mpfRowItems,mpfColItems," +												// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +				// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +				// 一覧のページ情報
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doDeleteTop() throws Exception {

		this.doDelete();

		return null;
	}

	/**
	 * 削除ボタン(下部)押下時処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +														// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +															// 一覧検索条件
				"mpfRowItems,mpfColItems," +												// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +				// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +				// 一覧のページ情報
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doDeleteBottom() throws Exception {

		this.doDelete();

		return null;
	}

	/**
	 * 削除
	 * @return
	 */
	private void doDelete() throws Exception {

		// データ削除
		int cnt = this.hmma01600Logic.doDelete(
				this.hansokuUserDto.getCompanyCd(),
				this.mailDataItems,
				this.selMpaNo,
				this.selMpfName );
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage( "Iapp0001", olist.toArray() );

		//ゴミ箱から削除した場合はデータサイズの計算
		if (HmConst.MP_STD_FOLDER_BOX.equals(selMpfName)) {
    		//ディスク使用容量更新
    		hmMailProUpdMailBoxUsedSizeLogic.setCompanyCd(this.hansokuUserDto.getCompanyCd());
    		//バッチ（Hmma01698STask）では５分前だったけど画面では現在にした
    		Timestamp timestamp = GrDate.getSysTimestamp();
    		hmMailProUpdMailBoxUsedSizeLogic.updMailBoxUsedSize(timestamp);
		}

		// 再検索 ※削除ボタン押下時は常に1ページ目を表示。
		// 09/04/09 この一覧画面のみ削除後に１ページ目に戻らない。
		this.searchMailData( false );
	}

	/**
	 * 汎用文字列による検索
	 *
	 */
	public void doSearchHanyou() throws IOException {

		if( true == HmConst.MAIL_SEARCH_CONDITION_CD_FROM.equals( this.searchHanyouCond ) ) {
			this.searchFromInfo = this.searchHanyouText;
			this.searchToInfo = null;
			this.searchSubject = null;
			this.searchComment = null;
			this.searchBody = null;
		} else if( true == HmConst.MAIL_SEARCH_CONDITION_CD_TO.equals( this.searchHanyouCond ) ) {
			this.searchToInfo = this.searchHanyouText;
			this.searchFromInfo = null;
			this.searchSubject = null;
			this.searchComment = null;
			this.searchBody = null;
		} else if( true == HmConst.MAIL_SEARCH_CONDITION_CD_SUBJECT.equals( this.searchHanyouCond ) ) {
			this.searchSubject = this.searchHanyouText;
			this.searchFromInfo = null;
			this.searchToInfo = null;
			this.searchComment = null;
			this.searchBody = null;
		} else if( true == HmConst.MAIL_SEARCH_CONDITION_CD_BODY.equals( this.searchHanyouCond ) ) {
			this.searchBody = this.searchHanyouText;
			this.searchFromInfo = null;
			this.searchToInfo = null;
			this.searchSubject = null;
			this.searchComment = null;
		} else if( true == HmConst.MAIL_SEARCH_CONDITION_CD_COMMENT.equals( this.searchHanyouCond ) ) {
			this.searchComment = this.searchHanyouText;
			this.searchFromInfo = null;
			this.searchToInfo = null;
			this.searchSubject = null;
			this.searchBody = null;
		}

		this.searchMailData(true);
	}

	/**
	 * 検索
	 * @return
	 */
	public Class doSearch() throws IOException {

		// データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.searchMailData(true);

		return null;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit01600Items.get( this.pageLimit01600Index );

		this.pageLimit01600 = formListDto.getValue();

		this.doSearch();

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

		this.hmma01600Logic.doReceiveMail( companyCd, mpaNo );
	}

	/**
	 * 更新ボタン(上部)押下時処理
	 * @return
	 */
	public Class doUpdateTop() throws Exception {

		this.mpsNoInput = this.mpsNoInputTop;
		this.haUserIdInput = this.haUserIdInputTop;
		this.emgInput = this.emgInputTop;
		this.selUpdInfo = this.selUpdInfoTop;
		this.mpfNoInput = this.mpfNoInputTop;
		this.mpdNoInput = this.mpdNoInputTop;
		this.readedStsInput = this.readedStsInputTop;

		this.doUpdate();

		return null;
	}

	/**
	 * 更新ボタン(下部)押下時処理
	 * @return
	 */
	public Class doUpdateBottom() throws Exception {

		this.mpsNoInput = this.mpsNoInputBottom;
		this.haUserIdInput = this.haUserIdInputBottom;
		this.emgInput = this.emgInputBottom;
		this.selUpdInfo = this.selUpdInfoBottom;
		this.mpfNoInput = this.mpfNoInputBottom;
		this.mpdNoInput = this.mpdNoInputBottom;
		this.readedStsInput = this.readedStsInputBottom;

		this.doUpdate();

		return null;
	}

	/**
	 * 更新
	 *
	 */
	public Class doUpdate() throws Exception {

		this.mpsNoInput = true == UPD_INFO_MPS_NULL_VALUE.equals( this.mpsNoInput ) ? null : this.mpsNoInput;
		this.haUserIdInput = true == UPD_INFO_HAUSER_NULL_VALUE.equals( this.haUserIdInput ) ? null : this.haUserIdInput;
		this.emgInput = true == UPD_INFO_EMG_NULL_VALUE.equals( this.emgInput ) ? null : this.emgInput;
		this.readedStsInput = true == UPD_INFO_READEDSTS_NULL_VALUE.equals( this.readedStsInput ) ? null : this.readedStsInput;

		int cnt = this.hmma01600Logic.doUpdate( this );
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage( "Iapp0002", olist.toArray() );

		// 再検索
		this.searchMailData( false );

		// 入力項目初期化
		this.mpsNoInput = null;
		this.haUserIdInput = null;
		this.emgInput = null;
		this.selUpdInfo = MOVE_FOLDER;
		this.mpfNoInput = null;
		this.mpdNoInput = null;
		this.readedStsInput = null;
		this.mpsNoInputTop = null;
		this.haUserIdInputTop = null;
		this.emgInputTop = null;
		this.selUpdInfoTop = MOVE_FOLDER;
		this.mpfNoInputTop = null;
		this.mpdNoInputTop = null;
		this.readedStsInputTop = null;
		this.mpsNoInputBottom = null;
		this.haUserIdInputBottom = null;
		this.emgInputBottom = null;
		this.selUpdInfoBottom = MOVE_FOLDER;
		this.mpfNoInputBottom = null;
		this.mpdNoInputBottom = null;
		this.readedStsInputBottom = null;

		return null;
	}

	/**
	 * フォルダ移動ボタン(上部)押下時処理
	 * @return
	 */
	public Class doMoveTop() throws Exception {

		this.mpsNoInput = this.mpsNoInputTop;
		this.haUserIdInput = this.haUserIdInputTop;
		this.emgInput = this.emgInputTop;
		this.selUpdInfo = this.selUpdInfoTop;
		this.mpfNoInput = this.mpfNoInputTop;
		this.mpdNoInput = this.mpdNoInputTop;
		this.readedStsInput = this.readedStsInputTop;

		this.doMove();

		return null;
	}

	/**
	 * フォルダ移動ボタン(下部)押下時処理
	 * @return
	 */
	public Class doMoveBottom() throws Exception {

		this.mpsNoInput = this.mpsNoInputBottom;
		this.haUserIdInput = this.haUserIdInputBottom;
		this.emgInput = this.emgInputBottom;
		this.selUpdInfo = this.selUpdInfoBottom;
		this.mpfNoInput = this.mpfNoInputBottom;
		this.mpdNoInput = this.mpdNoInputBottom;
		this.readedStsInput = this.readedStsInputBottom;

		this.doMove();

		return null;
	}

	/**
	 * フォルダ移動
	 * @return
	 */
	private Class doMove() throws Exception {

		int cnt = this.hmma01600Logic.doMoveFolder( this );
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage( "Iapp1164", olist.toArray() );

		// 再検索
		this.searchMailData( false );

		// 入力項目初期化
		this.mpsNoInput = null;
		this.haUserIdInput = null;
		this.emgInput = null;
		this.selUpdInfo = MOVE_FOLDER;
		this.mpfNoInput = null;
		this.mpdNoInput = null;
		this.readedStsInput = null;
		this.mpsNoInputTop = null;
		this.haUserIdInputTop = null;
		this.emgInputTop = null;
		this.selUpdInfoTop = MOVE_FOLDER;
		this.mpfNoInputTop = null;
		this.mpdNoInputTop = null;
		this.readedStsInputTop = null;
		this.mpsNoInputBottom = null;
		this.haUserIdInputBottom = null;
		this.emgInputBottom = null;
		this.selUpdInfoBottom = MOVE_FOLDER;
		this.mpfNoInputBottom = null;
		this.mpdNoInputBottom = null;
		this.readedStsInputBottom = null;

		// split画面 選択メールインデックス初期化
		this.nowPreviewIdx = "0";

		return null;
	}

	/**
	 * 絞込条件初期化処理
	 */
	public void doClearSearchCondition() throws IOException {

		// 検索ボックスが閉じている場合は検索条件を初期化して再検索。
		this.mpsNo = null;
		this.haUserId = null;
		this.searchFromInfo = null;
		this.searchToInfo = null;
		this.searchSubject = null;
		this.searchComment = null;;
		this.searchBody = null;
		this.searchTermSta = null;
		this.searchTermEnd = null;
		this.searchAppend = null;
		this.searchHanyouCond = null;
		this.searchHanyouText = null;
		this.searchMailData( true );

		this.searchOpendFlg = false;
	}

	/**
	 * ごみ箱フォルダ内のメールを全て削除する
	 * @return
	 */
	public Class doDeleteAll() throws IOException {

		int cnt = this.hmma01600Logic.doDeleteAll( this );

		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage( "Iapp0001", olist.toArray() );

		//ディスク使用容量更新
		hmMailProUpdMailBoxUsedSizeLogic.setCompanyCd(this.hansokuUserDto.getCompanyCd());
		//バッチ（Hmma01698STask）では５分前だったけど画面では現在にした
		Timestamp timestamp = GrDate.getSysTimestamp();
		hmMailProUpdMailBoxUsedSizeLogic.updMailBoxUsedSize(timestamp);

		// 再検索 ※削除ボタン押下時は常に1ページ目を表示。
		// 09/04/09 この一覧画面のみ削除後に１ページ目に戻らない。
		this.searchMailData( false );

		// split画面 選択メールインデックス初期化
		this.nowPreviewIdx = "0";

		return null;
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * アプリ選択イベント
	 * ※オーバーライド
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="pageLimit01600,prevNoSideMenuFlg")
	public Class doSelMpa() throws IOException, MessagingException {

		// リスト版一覧での参照履歴消去
		this.session.setAttribute( LIST_SELECT_IDX_01600, null );
		this.session.setAttribute( LIST_SELECT_IDX_01604, null );
		this.session.setAttribute( LIST_SELECT_IDX_01605, null );

		this.mpaBtnClick = true;

		// 検索条件初期化 09/04/09 表示件数のみ保持するよう修正
		this.mpsNo = null;
		this.haUserId = null;
//		this.pageLimit01600 = null;
		this.searchFromInfo = null;
		this.searchToInfo = null;
		this.searchSubject = null;
		this.searchComment = null;
		this.searchBody = null;
		this.searchTermSta = null;
		this.searchTermEnd = null;
		this.searchAppend = null;
		this.searchHanyouText = null;

		// split画面 選択メールインデックス初期化
		this.nowPreviewIdx = "0";

		// アプリ選択時、先頭のフォルダを表示するため、フォルダ選択インデックスを初期化
		this.selMpfRowIdx = 0;
		this.selMpfColIdx = 0;

		// 10/04/20 ootsubo アカウントの選択操作方法変更につき修正。
		if( null != this.selListMpaNoItems && 0 < this.selListMpaNoItems.size() ) {
			MailProAppDto mailProAppDto = this.selListMpaNoItems.get( this.selListMpaNoIndex );
			this.selMpaNo = mailProAppDto.getMpaNo();
			this.selListMpaNo = this.selMpaNo.toString();
		} else {
			this.selMpaNo = null;
		}
//		this.selMpaNo = this.selListMpaNo == null ? null : Integer.valueOf( this.selListMpaNo );

		// メールフォルダ一覧取得
		this.mpfRowItems =
			this.hmma01600Logic.getMpfRowList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
		if( null != mpfRowItems && 1 <= this.mpfRowItems.size() ) {
			MailProFolderRowDto mpfRowDto = this.mpfRowItems.get(0);
			if( null != mpfRowDto.getMpfColItems() && 1 <= mpfRowDto.getMpfColItems().size() ) {
				MailProFolderDto mpfDto = mpfRowDto.getMpfColItems().get(0);
				this.selMpfNo = mpfDto.getMpfNo();
				this.selMpfName = mpfDto.getMpfName();
				if( HmConst.MP_STD_FOLDER_REC.equals( mpfDto.getMpfName() ) ) {
					this.nameTitle = "差出人";
					this.addressTitle = "差出人メールアドレス";
				} else if( HmConst.MP_STD_FOLDER_SEND.equals( mpfDto.getMpfName() ) ) {
					this.nameTitle = "宛先";
					this.addressTitle = "宛先メールアドレス";
				} else {
					this.nameTitle = "宛先／差出人";
					this.addressTitle = "宛先／差出人メールアドレス";
				}

				if( false == HmConst.MP_STD_FOLDER_SEND.equals( selMpfName ) ) {
				this.dispMpsListFlg = true;
				} else {
					this.dispMpsListFlg = false;
				}
			} else {
				return null;
			}
		} else {
			return null;
		}

		// メール受信(ディスク容量に空きがある場合のみ)
		if( false == NO_DISK_MESSAGE.equals( this.messageId ) ) {

			// 受信メール格納フォルダが選択された場合のみ
			if( false == HmConst.MP_STD_FOLDER_SEND.equals( selMpfName )
					&& false == HmConst.MP_STD_FOLDER_BOX.equals( selMpfName ) ) {
				this.ReceiveMail( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
			}
		}

		// データ検索
		this.searchMailData( true );

		this.mpsNoInput = null;
		this.haUserIdInput = null;
		this.emgInput = null;
		this.selUpdInfoTop = MOVE_FOLDER;
		this.selUpdInfoBottom = MOVE_FOLDER;
		this.mpfNoInput = null;
		this.mpdNoInput = null;
		this.readedStsInput = null;

		this.searchOpendFlg = false;

		return null;
	}

	/**
	 * フォルダ選択イベント
	 * ※オーバーライド
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="pageLimit01600,searchOpendFlg,prevNoSideMenuFlg")
	public Class doSelMpf() throws IOException, MessagingException {

		// リスト版一覧での参照履歴消去
		this.session.setAttribute( LIST_SELECT_IDX_01600, null );
		this.session.setAttribute( LIST_SELECT_IDX_01604, null );
		this.session.setAttribute( LIST_SELECT_IDX_01605, null );

		// 検索条件初期化
		// 09/04/09 表示件数のみ保持するよう修正
		// 09/06/04 検索項目全て保持するよう修正
//		this.mpsNo = null;
//		this.haUserId = null;
//		this.pageLimit01600 = null;
//		this.searchFromInfo = null;
//		this.searchToInfo = null;
//		this.searchSubject = null;
//		this.searchComment = null;
//		this.searchBody = null;
//		this.searchTermSta = null;
//		this.searchTermEnd = null;
//		this.searchAppend = null;

		// split画面 選択メールインデックス初期化
		this.nowPreviewIdx = "0";

		if( null != this.mpfRowItems
				&& null != this.mpfRowItems.get( this.mpfRowIndex ) ) {

			MailProFolderRowDto mpfRowDto =
				this.mpfRowItems.get( this.mpfRowIndex );

			if( null != mpfRowDto.getMpfColItems()
					&& null != mpfRowDto.getMpfColItems().get( this.mpfColIndex ) ) {

				this.selMpfRowIdx = this.mpfRowIndex;
				this.selMpfColIdx = this.mpfColIndex;

				MailProFolderDto mpfColDto =
					mpfRowDto.getMpfColItems().get( this.mpfColIndex );

				this.selMpaNo = mpfColDto.getMpaNo();
				this.selMpfNo = mpfColDto.getMpfNo();
				this.selMpfName = mpfColDto.getMpfName();
				if( HmConst.MP_STD_FOLDER_REC.equals( mpfColDto.getMpfName() ) ) {
					this.nameTitle = "差出人";
					this.addressTitle = "差出人メールアドレス";
				} else if( HmConst.MP_STD_FOLDER_SEND.equals( mpfColDto.getMpfName() ) ) {
					this.nameTitle = "宛先";
					this.addressTitle = "宛先メールアドレス";
				} else {
					this.nameTitle = "宛先／差出人";
					this.addressTitle = "宛先／差出人メールアドレス";
				}

				if( false == HmConst.MP_STD_FOLDER_SEND.equals( selMpfName ) ) {
					this.dispMpsListFlg = true;
				} else {
					this.dispMpsListFlg = false;
				}
			}
		}

//		// メール受信(ディスク容量に空きがある場合のみ)
//		if( false == NO_DISK_MESSAGE.equals( this.messageId ) ) {
//
//			// 受信メール格納フォルダが選択された場合のみ
//			if( false == HmConst.MP_STD_FOLDER_SEND.equals( selMpfName )
//					&& false == HmConst.MP_STD_FOLDER_BOX.equals( selMpfName ) ) {
//				this.ReceiveMail( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
//			}
//		}

		// データ検索
		this.searchMailData( true );

		this.mpsNoInput = null;
		this.haUserIdInput = null;
		this.emgInput = null;
		this.selUpdInfoTop = MOVE_FOLDER;
		this.selUpdInfoBottom = MOVE_FOLDER;
		this.mpfNoInput = null;
		this.mpdNoInput = null;
		this.readedStsInput = null;

		this.selListMpaNo = this.selMpaNo.toString();

		return null;
	}

	/**
	 * メール新規作成ページへの遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +														// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +															// 一覧検索条件
				"mpfRowItems,mpfColItems," +												// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +				// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +				// 一覧のページ情報
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doHmma01606() throws Exception, IOException, MessagingException {

		// メールアプリ一覧取得
		if( null == this.selListMpaNoItems || 0 == this.selListMpaNoItems.size() ) {
			this.setInitData();
		}

		return Hmma01606Page.class;
	}

	/**
	 * テンプレート一覧画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +														// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +															// 一覧検索条件
				"mpfRowItems,mpfColItems," +												// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +				// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +				// 一覧のページ情報
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doHmma01609() throws Exception, IOException, MessagingException {

		// メールアプリ一覧取得
		if( null == this.selListMpaNoItems || 0 == this.selListMpaNoItems.size() ) {
			this.setInitData();
		}

		return Hmma01609Page.class;
	}

	/**
	 * メールグループ一覧画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +														// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +															// 一覧検索条件
				"mpfRowItems,mpfColItems," +												// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +				// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," + 				// 一覧のページ情報
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doHmma01615() throws Exception, IOException, MessagingException {

		// メールアプリ一覧取得
		if( null == this.selListMpaNoItems || 0 == this.selListMpaNoItems.size() ) {
			this.setInitData();
		}

		return Hmma01615Page.class;
	}

	/**
	 * 未送信メール一覧画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +														// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +															// 一覧検索条件
				"mpfRowItems,mpfColItems," +												// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +				// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," + 				// 一覧のページ情報
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doHmma01625() throws Exception, IOException, MessagingException {

		// メールアプリ一覧取得
		if( null == this.selListMpaNoItems || 0 == this.selListMpaNoItems.size() ) {
			this.setInitData();
		}

		this.selMpfNo = this.hmMailProFolderLogic.selectYetSendMpfNo( this.getHansokuUserDto().getCompanyCd(), this.selMpaNo );
		this.selMpfName = HmConst.MP_STD_FOLDER_YET_SEND;

		if( null != this.mpfRowItems ) {
			int rowIdx = 0;
			int colIdx = 0;
			boolean find = false;
			for( MailProFolderRowDto mailProFolderRowDto : this.mpfRowItems ) {
				for( MailProFolderDto mailProFolderColDto : mailProFolderRowDto.getMpfColItems() ) {

					if( true == HmConst.MP_STD_FOLDER_YET_SEND.equals( mailProFolderColDto.getMpfName() ) ) {
						find = true;
						break;
					}
					colIdx++;
				}
				if( true == find ) {
					break;
				}
				colIdx = 0;
				rowIdx++;
			}
			this.selMpfRowIdx = rowIdx >= this.mpfRowItems.size() ? 0 : rowIdx;
			this.selMpfColIdx = colIdx >= this.mpfRowItems.get( rowIdx ).getMpfColItems().size() ? 0 : colIdx;
		}

		if( null != this.selMpaNo ) {
			this.selListMpaNo = this.selMpaNo.toString();
		}

		return Hmma01625Page.class;
	}

	/**
	 * メールデータインポート画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +														// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +															// 一覧検索条件
				"mpfRowItems,mpfColItems," +												// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +				// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," + 				// 一覧のページ情報
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doHmma01627() throws Exception, IOException, MessagingException {

		// メールアプリ一覧取得
		if( null == this.selListMpaNoItems || 0 == this.selListMpaNoItems.size() ) {
			this.setInitData();
		}

		return Hmma01627Page.class;
	}

	/**
	 * メールデータエクスポート画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +														// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +															// 一覧検索条件
				"mpfRowItems,mpfColItems," +												// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +				// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," + 				// 一覧のページ情報
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doHmma01628() throws Exception, IOException, MessagingException {

		// メールアプリ一覧取得
		if( null == this.selListMpaNoItems || 0 == this.selListMpaNoItems.size() ) {
			this.setInitData();
		}

		return Hmma01628Page.class;
	}

	/**
	 * 状況設定画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +														// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +															// 一覧検索条件
				"mpfRowItems,mpfColItems," +												// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +				// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," + 				// 一覧のページ情報
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doHmma01630() throws Exception, IOException, MessagingException {

		// メールアプリ一覧取得
		if( null == this.selListMpaNoItems || 0 == this.selListMpaNoItems.size() ) {
			this.setInitData();
		}

		return Hmma01630Page.class;
	}

	/**
	 * フォルダ設定画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +														// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +															// 一覧検索条件
				"mpfRowItems,mpfColItems," +												// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +				// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," + 				// 一覧のページ情報
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doHmma01631() throws Exception, IOException, MessagingException {

		// メールアプリ一覧取得
		if( null == this.selListMpaNoItems || 0 == this.selListMpaNoItems.size() ) {
			this.setInitData();
		}

		return Hmma01631Page.class;
	}

	/**
	 * 振分設定画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +														// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +															// 一覧検索条件
				"mpfRowItems,mpfColItems," +												// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +				// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," + 				// 一覧のページ情報
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doHmma01632() throws Exception, IOException, MessagingException {

		// メールアプリ一覧取得
		if( null == this.selListMpaNoItems || 0 == this.selListMpaNoItems.size() ) {
			this.setInitData();
		}

		return Hmma01632Page.class;
	}

	/**
	 * メール内容表示画面への遷移
	 */
	public Class doHmma01602() throws Exception, IOException, MessagingException {

		if( null == this.mailDataItems ) {
			return null;
		}

		MailDataDto mdDto = this.mailDataItems.get( this.mailDataIndex );

		// 選択されたメールのリスト内インデックス計算
		int i = 0;
		if( 1 >= this.pageNum01600 ) {
			i = 0;
		} else {
			int pageLimit = this.pageLimit01600 == null ? this.getIniPageLimit() : Integer.parseInt( this.pageLimit01600 );
			i = ( this.pageNum01600 - 1 ) * pageLimit;
		}
		int idx = this.mailDataIndex + i;

		this.mdNo = mdDto.getMdNo();
		this.smdFlg= mdDto.isSmdFlg();
		this.selMailDataIndex = idx;

		// メールアプリ一覧取得
		if( null == this.selListMpaNoItems || 0 == this.selListMpaNoItems.size() ) {
			this.setInitData();
		}

		// 一覧画面の検索条件での全件数を渡す。
		this.mailDataAllCnt = this.allDataCnt;
		// html表示フラグを初期化
		this.dispHtmlMail = false;

		return Hmma01602Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01600Page.class;
	}

/*----------------------------------------------*/
/* ソートメソッド 								*/
/*----------------------------------------------*/
	/**
	 * 日時ソートボタン処理
	 * @return
	 */
	public Class doMailDateSort() throws IOException {

		// データ検索
		this.sortType01600 = true == HmConst.SORT_MP_DATE_ASC.equals( this.sortType01600 ) ? HmConst.SORT_MP_DATE_DESC : HmConst.SORT_MP_DATE_ASC;
		this.searchMailData( true );	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 状態ソートボタン処理
	 * @return
	 */
	public Class doMpsSort() throws IOException {

		// データ検索
		this.sortType01600 = true == HmConst.SORT_MP_STAT_ASC.equals( this.sortType01600 ) ? HmConst.SORT_MP_STAT_DESC : HmConst.SORT_MP_STAT_ASC;
		this.searchMailData( true );	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 件名ファイル有無ソートボタン処理
	 * @return
	 */
	public Class doSubjectSort() throws IOException {

		// データ検索
		this.sortType01600 = true == HmConst.SORT_MP_SUBJECT_ASC.equals( this.sortType01600 ) ? HmConst.SORT_MP_SUBJECT_DESC : HmConst.SORT_MP_SUBJECT_ASC;
		this.searchMailData( true );	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 宛先／差出人名ソートボタン処理
	 * @return
	 */
	public Class doNameSort() throws IOException {

		// データ検索
		this.sortType01600 = true == HmConst.SORT_MP_NAME_ASC.equals( this.sortType01600 ) ? HmConst.SORT_MP_NAME_DESC : HmConst.SORT_MP_NAME_ASC;
		this.searchMailData( true );	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 担当者名ソートボタン処理
	 * @return
	 */
	public Class doHaUserSort() throws IOException {

		// データ検索
		this.sortType01600 = true == HmConst.SORT_MP_HAUSER_ASC.equals( this.sortType01600 ) ? HmConst.SORT_MP_HAUSER_DESC : HmConst.SORT_MP_HAUSER_ASC;
		this.searchMailData( true );	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 参照していたメールの行番号を取得
	 * @return
	 */
	public String ajaxGetListSelectIdx() throws IOException {

		Integer idx = (Integer)this.session.getAttribute( LIST_SELECT_IDX_01600 );
		this.session.setAttribute( LIST_SELECT_IDX_01600, null );

		return String.valueOf( idx );
//		return JSONSerializer.serialize( idx );
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 日時ソート（昇順）表示・非表示
	 * @return
	 */
	public String getMailDateSortAscStyle(){

		return true == HmConst.SORT_MP_DATE_ASC.equals( this.sortType01600 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 日時ソート（降順）表示・非表示
	 * @return
	 */
	public String getMailDateSortDescStyle(){

		return true == HmConst.SORT_MP_DATE_DESC.equals( this.sortType01600 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 状態ソート（昇順）表示・非表示
	 * @return
	 */
	public String getMpsSortAscStyle(){

		return true == HmConst.SORT_MP_STAT_ASC.equals( this.sortType01600 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 状態ソート（降順）表示・非表示
	 * @return
	 */
	public String getMpsSortDescStyle(){

		return true == HmConst.SORT_MP_STAT_DESC.equals( this.sortType01600 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 件名ソート（昇順）表示・非表示
	 * @return
	 */
	public String getSubjectSortAscStyle(){

		return true == HmConst.SORT_MP_SUBJECT_ASC.equals( this.sortType01600 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 件名ソート（降順）表示・非表示
	 * @return
	 */
	public String getSubjectSortDescStyle(){

		return true == HmConst.SORT_MP_SUBJECT_DESC.equals( this.sortType01600 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 宛先／差出人名ソート（昇順）表示・非表示
	 * @return
	 */
	public String getNameSortAscStyle(){

		return true == HmConst.SORT_MP_NAME_ASC.equals( this.sortType01600 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 宛先／差出人名ソート（降順）表示・非表示
	 * @return
	 */
	public String getNameSortDescStyle(){

		return true == HmConst.SORT_MP_NAME_DESC.equals( this.sortType01600 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 担当者ソート（昇順）表示・非表示
	 * @return
	 */
	public String getHaUserSortAscStyle(){

		return true == HmConst.SORT_MP_HAUSER_ASC.equals( this.sortType01600 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 担当者ソート（降順）表示・非表示
	 * @return
	 */
	public String getHaUserSortDescStyle(){

		return true == HmConst.SORT_MP_HAUSER_DESC.equals( this.sortType01600 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getMailDatarow_1StyleClass() {
		return (this.mailDataIndex + 1) % 2 == 0 ? "white row1 listItemsSubject" + this.mailDataIndex : "table_alt row1 listItemsSubject" + this.mailDataIndex;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getMailDatarow_2StyleClass() {
		return (this.mailDataIndex + 1) % 2 == 0 ? "comment listItemsSubject" + this.mailDataIndex : "table_alt comment listItemsSubject" + this.mailDataIndex;
	}

	/**
	 * メール受信リンク 表示・非表示
	 * @return
	 */
	public String getdoReceiveDispStyle() {

		if( true == NO_DISK_MESSAGE.equals( this.messageId ) ) {
			return "display:none;";
		} else {
			return "display:inline;";
		}
	}

	/**
	 * 『状態』表示カラー設定
	 * @return
	 */
	public String getMpsNameStyleClass() {

		if( null != this.mailDataItems
				&& null != this.mailDataItems.get( this.mailDataIndex ) ) {

			MailDataDto mdDto =
				this.mailDataItems.get( this.mailDataIndex );

			if( true == HmConst.MPS_COLOR_BLACK.equals( mdDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_BLACK;
			} else if( true == HmConst.MPS_COLOR_RED.equals( mdDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_RED;
			} else if( true == HmConst.MPS_COLOR_BLUE.equals( mdDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_BLUE;
			} else if( true == HmConst.MPS_COLOR_GREEN.equals( mdDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_GREEN;
			} else if( true == HmConst.MPS_COLOR_ORANGE.equals( mdDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_ORANGE;
			} else if( true == HmConst.MPS_COLOR_YELLOW.equals( mdDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_YELLOW;
			} else if( true == HmConst.MPS_COLOR_GRAY.equals( mdDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_GRAY;
			} else if( true == HmConst.MPS_COLOR_BROWN.equals( mdDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_BROWN;
			}
		}

		// デフォルトは黒
		return HmConst.MPS_STYLE_BLACK;
	}

	/**
	 * 件名クリック時 オンクリックイベント
	 */
	public String getsubjectLinksOnclick() {

		return "clickSubject('hmma01600Form'," + this.mailDataIndex + ")";
	}

	/**
	 * 件名表示スタイル
	 * @return
	 */
	public String getSubjectStyle() {

		if( null == this.mailDataItems ) {
			return null;
		}

		MailDataDto mdDto = this.mailDataItems.get( this.mailDataIndex );

		if( false == mdDto.isSmdFlg() ) {
			if( true == mdDto.isReadedFlg() ) {
				return "";
			} else {
				return "font-weight:bold;";
			}
		} else {
			return "";
		}
	}

	/**
	 * 検索ボタン(リンク) 活性・不活性化によるクラス
	 * @return
	 */
	public String getDoSearchLinkClass() {

		if( null == this.selListMpaNoItems || 1 > this.selListMpaNoItems.size() ) {
			return "btn_3c_disabled btn centerAuto";
		} else {
			return "btn_3c btn centerAuto";
		}
	}

	/**
	 * 検索ボタン 活性・不活性化
	 * @return
	 */
	public boolean getDoSearchDisabled() {

		if( null == this.selListMpaNoItems || 1 > this.selListMpaNoItems.size() ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 更新ボタン(リンク) 活性・不活性化
	 * @return
	 */
	public boolean getDoUpdateLinkDisabled() {

		if( null == this.selListMpaNoItems || 1 > this.selListMpaNoItems.size() ) {
			return true;
		} else {
			if( null == this.mailDataItems || 1 > this.mailDataItems.size() ) {
				return true;
			} else {
				return false;
			}
		}
	}

	/**
	 * 削除ボタン(上部) 活性・不活性化
	 * @return
	 */
	public boolean getDoDeleteTopDisabled() {

		if( null == this.selListMpaNoItems || 1 > this.selListMpaNoItems.size() ) {
			return true;
		} else {
			if( null == this.mailDataItems || 1 > this.mailDataItems.size() ) {
				return true;
			} else {
				return false;
			}
		}
	}

	/**
	 * 削除ボタン(下部) 活性・不活性化
	 * @return
	 */
	public boolean getDoDeleteBottomDisabled() {

		if( null == this.selListMpaNoItems || 1 > this.selListMpaNoItems.size() ) {
			return true;
		} else {
			if( null == this.mailDataItems || 1 > this.mailDataItems.size() ) {
				return true;
			} else {
				return false;
			}
		}
	}

	/**
	 * フォルダクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpfLinksOnclick() {

		if( null != this.mpfRowItems
				&& null != this.mpfRowItems.get( this.mpfRowIndex ) ) {

			MailProFolderRowDto mpfRowDto =
				this.mpfRowItems.get( this.mpfRowIndex );

			if( null != mpfRowDto.getMpfColItems()
					&& null != mpfRowDto.getMpfColItems().get( this.mpfColIndex ) ) {

				MailProFolderDto mpfColDto =
					mpfRowDto.getMpfColItems().get( this.mpfColIndex );

				if( null != mpfColDto ) {

					if( true == HmConst.MP_STD_FOLDER_YET_SEND.equals( mpfColDto.getMpfName() ) ) {
						return 	"selectYetSendFolder();";
					} else {
						return 	"selectMpf('hmma01600Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
					}

				} else {
					return 	"selectMpf('hmma01600Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
				}
			}
		}

		return 	"selectMpf('hmma01600Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
	}

	/**
	 * 汎用検索条件入力項目表示・非表示
	 * @return
	 */
	public String getSearchForms_1Style() {

		if( false == this.searchOpendFlg ) {
			return "display:'';";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 検索条件入力項目表示・非表示
	 * @return
	 */
	public String getSearchForms_2Class() {

		if( false == this.searchOpendFlg ) {
			return "switchMenu2_off";
		} else {
			return "switchMenu2_on";
		}
	}

	/**
	 * 宛先／差出人名ソート 説明文言
	 * @return
	 */
	public String getDoNameSortLinkTitle() {

		return this.nameTitle + "で並び替え";
	}

	/**
	 * 宛先／差出人アドレスソート 説明文言
	 * @return
	 */
	public String getDoAddressSortLinkTitle() {

		return this.addressTitle + "で並び替え";
	}

	/**
	 * 検索フォーム開閉ボタン画像
	 * @return
	 */
	public String getSearchOpenCloseSrc() {

		if( false == this.searchOpendFlg ) {
			return "../../../img/hmma016/btn_search_open.gif";
		} else {
			return "../../../img/hmma016/btn_search_close.gif";
		}
	}

	/**
	 * ごみ箱を空にするボタン表示・非表示(上部)
	 * @return
	 */
	public String getdoDeleteAllDispTopStyle() {

		if( true == HmConst.MP_STD_FOLDER_BOX.equals( this.selMpfName ) ) {
			if( null == this.mailDataItems
					|| 0 == this.mailDataItems.size() ) {
				return "display:none;";
			} else {
				return "display:inline;";
			}
		} else {
			return "display:none;";
		}
	}

	/**
	 * ごみ箱を空にするボタン表示・非表示(下部)
	 * @return
	 */
	public String getdoDeleteAllDispBottomStyle() {

		if( true == HmConst.MP_STD_FOLDER_BOX.equals( this.selMpfName ) ) {
			if( null == this.mailDataItems
					|| 0 == this.mailDataItems.size() ) {
				return "display:none;";
			} else {
				return "display:inline;";
			}
		} else {
			return "display:none;";
		}
	}

	/**
	 * ページ遷移リンク ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage01600('01600','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage01600('01600','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksOnclick() {

		return "movePage01600('01600','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * コメント表示非表示
	 * @return
	 */
	public String getdispCommentStyle() {

		if( null != this.mailDataItems
				&& this.mailDataIndex < this.mailDataItems.size() ) {

			MailDataDto mdDto =
				this.mailDataItems.get( this.mailDataIndex );

			if( true == GrStr.isBlank( mdDto.getComment() ) ) {
				return "display:none;";
			} else {
				return "display:'';";
			}
		} else {
			return "display:'';";
		}
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit01600Items.get( this.pageLimit01600Index );

		if( null == this.pageLimit01600 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit01600 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01600Form:pageLimit01600Items:" + this.pageLimit01600Index + ":doSelectPageLimit');";
	}

	/**
	 * アプリクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpaLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01600Form:selListMpaNoItems:" + this.selListMpaNoIndex + ":doSelMpa');";
	}


	/**
	 * 空セルのcolspan
	 * @return
	 */
	public String getEmpCellTopColspan() {

		if( true == HmConst.MP_STD_FOLDER_BOX.equals( this.selMpfName ) ) {
			if( null == this.mailDataItems
					|| 0 == this.mailDataItems.size() ) {
				return "0";
			} else {
				return "2";
			}
		} else {
			return "0";
		}
	}

	/**
	 * 空セルのcolspan
	 * @return
	 */
	public String getEmpCellBottomColspan() {

		if( true == HmConst.MP_STD_FOLDER_BOX.equals( this.selMpfName ) ) {
			if( null == this.mailDataItems
					|| 0 == this.mailDataItems.size() ) {
				return "0";
			} else {
				return "2";
			}
		} else {
			return "0";
		}
	}

	/**
	 * 緊急アイコン表示・非表示
	 * @return
	 */
	public String getDispEmgImgDiStyle() {

		if( null != this.mailDataItems
				&& null != this.mailDataItems.get( this.mailDataIndex ) ) {

			MailDataDto mdDto =
				this.mailDataItems.get( this.mailDataIndex );

			if( true == mdDto.isEmgFlg() ) {
				return "display:inline;";
			} else {
				return "display:none;";
			}
		}

		return "display:none;";
	}

	/**
	 * 絞込検索を開く
	 * @return
	 */
	public String getSearchOpenBtnStyle() {

		if( false == this.searchOpendFlg ) {
			return "display:inline;";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 絞込検索を閉じる
	 * @return
	 */
	public String getSearchCloseBtnStyle() {

		if( false == this.searchOpendFlg ) {
			return "display:none;";
		} else {
			return "display:inline;";
		}
	}

	/**
	 * [絞込条件をクリア]ボタン表示・非表示
	 * @return
	 */
	public String getDoClearSearchConditionLinkStyle() {

		if( true == GrStr.isBlank( this.mpsNo )
				&& true == GrStr.isBlank( this.haUserId )
				&& true == GrStr.isBlank( this.searchFromInfo )
				&& true == GrStr.isBlank( this.searchToInfo )
				&& true == GrStr.isBlank( this.searchSubject )
				&& true == GrStr.isBlank( this.searchComment )
				&& true == GrStr.isBlank( this.searchBody )
				&& null == this.searchTermSta
				&& null == this.searchTermEnd
				&& true == GrStr.isBlank( this.searchAppend )
				&& true == GrStr.isBlank( this.haUserId )
				&& true == GrStr.isBlank( this.haUserId ) ) {

			return "display:none;";

		} else {
			return "display:inline;";
		}
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * ページ番号セッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01600 = pageNum;
	}
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01600;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		return this.pageLimit01600;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01600 = pageLimit;
	}

	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	protected int getIniPageLimit(){

		//パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma016.mail.default.page.limit");
		return integerParam.intValue();
	}

	/**
	 * 絞り込み検索開閉文言切り替え
	 * @return
	 */
	public boolean isOpenSearch() {

		if( false == this.searchOpendFlg ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 絞り込み検索開閉文言切り替え
	 * @return
	 */
	public boolean isnotOpenSearch() {

		if( false == this.searchOpendFlg ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * メール一覧表示・非表示
	 * アカウントが存在しない・参照権限がない・アカウントが選択されていない場合
	 * @return
	 */
	public boolean isDispMailDataEtc() {

		if( null == this.selListMpaNoItems || 1 > this.selListMpaNoItems.size() || null == this.selMpaNo ) {
			return false;
		} else {
			return true;
		}
	}







/*****************************************以下splitter仕様実装コード*****************************************/

/*----------------------------------------------*/
/* ajax処理パラメータ							*/
/*----------------------------------------------*/
	// 選択表示
	public String mailDataIdxAjaxParam;
	public String mpaNoAjaxParam;
	public String mpfNoAjaxParam;
	public String mdNoAjaxParam;
	public boolean smdFlgAjaxParam;

	// 更新
	public String mpaNoAjaxParamUpd;
	public String mpfNoAjaxParamUpd;
	public String storageFolderNameAjaxParamUpd;
	public String mdNoAjaxParamUpd;
	public boolean smdFlgAjaxParamUpd;
	public boolean emgFlgAjaxParamUpd;
	public String mpsNoAjaxParamUpd;
	public String haUserIdAjaxParamUpd;
	public String mailDataUpdDateAjaxParamUpd;
	public String commentAjaxParamUpd;
	public String oldCommentAjaxParamUpd;

	/**
	 * 設定対象状態番号
	 */
	@PageScope
	@Required
	public String mpsNoInputSplit;
	/**
	 * 設定対象状態リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mpsNoInputSplitItems;

	/**
	 * 設定対象担当者コード
	 */
	@PageScope
	@Required
	public String haUserIdInputSplit;
	/**
	 * 設定対象担当者リスト
	 */
	@SubapplicationScope
	public List<FormListDto> haUserIdInputSplitItems;

	/**
	 * 緊急設定有無
	 */
	@PageScope
	@Required
	public boolean emgInputSplit;

	/**
	 * 設定項目の項目ラベル(状況 nullラベル)
	 */
	public final String UPD_INFO_MPS_NULL_LABEL_SPLIT = "--";

	/**
	 * 設定項目の項目ラベル(担当 nullラベル)
	 */
	public final String UPD_INFO_HAUSER_NULL_LABEL_SPLIT = "--";

/*----------------------------------------------*/
/* 送信画面への引き継ぎ値						*/
/*----------------------------------------------*/
	/**
	 * 本文中メールアドレスリンククリック時に
	 * 設定される送信先アドレス
	 */
	@PageScope
	public String mailToAddress;

	/**
	 * TO
	 * 返信・転送時に送信画面で使用する
	 */
	@SubapplicationScope
	public String mtToAddress;

	/**
	 * 送信者のアプリNO
	 * 返信・転送時に送信画面で使用する
	 */
	@SubapplicationScope
	public Integer initSendMpaNo;

	/**
	 * 送信者名
	 */
	@SubapplicationScope
	public String fromNameDisp;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 一覧のみの表示に変更
	 *
	 * 10/06/16
	 */
	public Class doChangeViewNormal() {

		this.dispMailListKbn = DISP_NORMAL;
		this.nowPreviewIdx = "0";

		try {
			this.hmma01600Logic.updateListDispKbn( this );
		} catch( Exception e ) {
			// no operation
		}

		return Hmma01600Page.class;
	}

	/**
	 * 2分割表示に変更
	 *
	 * 10/06/16
	 */
	public Class doChangeViewPreview() {

		this.dispMailListKbn = DISP_SPLIT;
		this.nowPreviewIdx = "0";
//		this.pageLimit01600 = "50";

		try {
			this.hmma01600Logic.updateListDispKbn( this );
		} catch( Exception e ) {
			// no operation
		}

		return Hmma01600Page.class;
	}

/*----------------------------------------------*/
/* ajax処理										*/
/*----------------------------------------------*/
	/**
	 * 選択したメール情報を取得
	 * @return
	 */
	public String ajaxSelectMailData() throws IOException {

		MailDetailDataJsonDto mailDetailDataJsonDto = new MailDetailDataJsonDto();

		try {
			mailDetailDataJsonDto = this.getMailData();
		} catch( Exception e ) {

		}

		if( false == GrStr.isBlank( mailDetailDataJsonDto.getBodyText() ) ) {
			mailDetailDataJsonDto.setBodyText( mailDetailDataJsonDto.getBodyText().replaceAll("\r\n", "\n") );
			mailDetailDataJsonDto.setBodyText( mailDetailDataJsonDto.getBodyText().replaceAll("\n", "<br/>") );
		}

		this.session.setAttribute( MAIL_NO_SAVE_01600, mailDetailDataJsonDto.getMdNo() );
		this.mailNo = mailDetailDataJsonDto.getMdNo();

		return JSON.encode( mailDetailDataJsonDto );
//		return JSONSerializer.serialize( mailDetailDataJsonDto );
	}

	/**
	 * メール内容の表示画面ロジック
	 */
	public transient Hmma016MailDetailLogic hmma016MailDetailLogic;

	/**
	 * メール情報取得
	 * @return
	 * @throws IOException
	 */
	public MailDetailDataJsonDto getMailData() throws IOException {

		this.session.setAttribute( ATTACHE_FILE_NAME_SAVE_01600, null );

		// DBデータ取得
		MailDataDto mailDataDto =
			this.hmma016MailDetailLogic.getMailData(
					this.getHansokuUserDto().getCompanyCd(),
					Integer.valueOf( this.mdNoAjaxParam ),
					this.smdFlgAjaxParam );

		MailDetailDataJsonDto mailDetailDataJsonDto = new MailDetailDataJsonDto();

		if( null == mailDataDto ) {
			return null;
		} else {
			// 開封状況更新
			if( false == mailDataDto.isReadedFlg() ) {
				this.hmma016MailDetailLogic.updateRmdReaded( mailDataDto );
				mailDetailDataJsonDto.setReadedFlg( true );
			}
		}

		// 11/03/16 ootsubo 該当のアドレスが顧客データとして既登録かどうかフラグに保持。
		mailDetailDataJsonDto.setRealizeKokyakuFlg( this.hmma016MailDetailLogic.isRealizeKokyakuData( mailDataDto.getCompanyCd(), mailDataDto.getAddress() ) );

		mailDetailDataJsonDto.setMdNo( mailDataDto.getMdNo() );
		mailDetailDataJsonDto.setMpaNo( mailDataDto.getMpaNo() );
		mailDetailDataJsonDto.setMpfNo( mailDataDto.getMpfNo() );
		mailDetailDataJsonDto.setSmdFlg( this.smdFlgAjaxParam );

		// 更新時の排他制御の為にhiddenでtimestampを保持
		mailDetailDataJsonDto.setMailDataUpdDate( mailDataDto.getTimestamp().toString() );

		// 画面入力項目にデータを渡す
		if( null != mailDataDto.getMpsNo() ) {
			mailDetailDataJsonDto.setMpsNo( mailDataDto.getMpsNo().toString() );
		} else {
			mailDetailDataJsonDto.setMpsNo( null );
		}
		if( null != mailDataDto.getHaUserId() ) {
			mailDetailDataJsonDto.setHaUserId( mailDataDto.getHaUserId() );
		} else {
			mailDetailDataJsonDto.setHaUserId( this.hansokuUserDto.getHaUserId() );
		}
		mailDetailDataJsonDto.setEmgFlg( mailDataDto.isEmgFlg() );
		if( null != mailDataDto.getComment() ) {
			mailDetailDataJsonDto.setComment( mailDataDto.getComment() );
		} else {
			mailDetailDataJsonDto.setComment( null );
		}
		if( null != mailDataDto.getMpfNo() ) {
			mailDetailDataJsonDto.setMpfNo( mailDataDto.getMpfNo() );
		}

		// 最終更新者と最終更新日時
		mailDetailDataJsonDto.setDispUpdUser(
				this.hmma016MailDetailLogic.selectHaUserName(
						this.hansokuUserDto.getCompanyCd(), mailDataDto.getUpdUser() )
		);
		mailDetailDataJsonDto.setDispUpdDate(
				GrDate.timestampToStr( mailDataDto.getTimestamp(), "yyyy年MM月dd日 HH時mm分ss秒" ) );

		// 添付ファイルの有無
		mailDetailDataJsonDto.setAppendFlg( mailDataDto.isAppendFlg() );

		// メール蓄積フォルダ名
		String storageFolderName = "";
		if( false == mailDataDto.isSmdFlg() ) {
			storageFolderName = mailDataDto.getStorageFolderName() == null ? HmConst.RECV_MAIL_FOLDER_NAME : mailDataDto.getStorageFolderName();
		} else {
			storageFolderName = mailDataDto.getStorageFolderName() == null ? HmConst.SEND_MAIL_FOLDER_NAME : mailDataDto.getStorageFolderName();
		}
		mailDataDto.setStorageFolderName( storageFolderName );
		mailDetailDataJsonDto.setStorageFolderName( storageFolderName );


    	String mailDir =
    		this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			mailDataDto.getMpaNo() +
    		File.separator +
    		mailDataDto.getMpfNo() +
    		File.separator +
    		mailDataDto.getStorageFolderName() +
    		File.separator +
    		mailDataDto.getMdNo();

		// メール情報格納xmlファイルからメール情報を取得
		MailInfoDto miDto = null;
		try {
			miDto = (MailInfoDto)GrFile.deserialize( mailDir + File.separator + this.mdNoAjaxParam + ".xml" );
		} catch( Exception e ) {

			mailDetailDataJsonDto.setMdDateStr( mailDataDto.getMdDateStr() );					// 日時
			mailDetailDataJsonDto.setSubject( GrStr.sanitizing( mailDataDto.getSubject().replace( "\r\n", "" ).replace( "\n", "" ) ) );	// 件名
			mailDetailDataJsonDto.setFromAdd( mailDataDto.getAddress() );				// 差出人アド
			mailDetailDataJsonDto.setFromName( mailDataDto.getName() );						// 差出人名
			if( true == GrStr.isBlank( mailDataDto.getName() ) ) {
				mailDetailDataJsonDto.setFromName( mailDataDto.getAddress() );
			}

//			// 添付ファイル
			mailDetailDataJsonDto.setAttachFileNameList(
				GrFile.getFileNameListInDir( mailDir + File.separator + HmConst.ATTACH_FOLDER_NAME ) );
			this.session.setAttribute( ATTACHE_FILE_NAME_SAVE_01600, mailDetailDataJsonDto.getAttachFileNameList() );
//			// アドレス帳への登録許可判断
//			this.validateAddFlg =
//				this.hmma016MailDetailLogic.validateAddressAuth( this.hansokuUserDto, mailDataDto.getAddress() );

//			boolean html = GrFile.isExistFile( mailDir + File.separator + this.mdNoAjaxParam + ".html" );
//			// 本文部のコンテンツタイプ
//			mailDetailDataJsonDto.setBodyContentType( html == false ? HmConst.CONTENT_TYPE_PLAIN : HmConst.CONTENT_TYPE_HTML );
//			mailDetailDataJsonDto.setSmdTxtFormat( html == false ? SMD_SEND_FORMAT_TEXT : SMD_SEND_FORMAT_HTML );

			// 直リンURL
			mailDetailDataJsonDto.setDirectAccessUrl( this.getDirectAccessUrl( mailDetailDataJsonDto ) );

			return mailDetailDataJsonDto;
		}
    	// ↑09/06/25 ootsubo

		// 本文部のコンテンツタイプ
//		mailDetailDataJsonDto.setBodyContentType( miDto.getBodyContentType() );
//		mailDetailDataJsonDto.setSmdTxtFormat( HmConst.CONTENT_TYPE_PLAIN.equals( miDto.getBodyContentType() ) ? SMD_SEND_FORMAT_TEXT : SMD_SEND_FORMAT_HTML );
//		mailDetailDataJsonDto.setDispHtmlMail( HmConst.CONTENT_TYPE_PLAIN.equals( miDto.getBodyContentType() ) ? false : true );
		boolean html = GrFile.isExistFile( mailDir + File.separator + this.mdNoAjaxParam + ".html" );
		// 本文部のコンテンツタイプ
		mailDetailDataJsonDto.setBodyContentType ( ( html == false ? HmConst.CONTENT_TYPE_PLAIN : HmConst.CONTENT_TYPE_HTML ) );
		mailDetailDataJsonDto.setSmdTxtFormat( ( html == false ? SMD_SEND_FORMAT_TEXT : SMD_SEND_FORMAT_HTML ) );
		mailDetailDataJsonDto.setDispHtmlMail( html );

    	// ↓09/06/25 ootsubo メール本文をテキストファイルから取得するよう修正
    	// 本文内容取得
		String bodyTextFilePath = mailDir + File.separator + mailDataDto.getMdNo() + ".txt";
		if( true == GrFile.isExistFile( bodyTextFilePath ) ) {
			mailDetailDataJsonDto.setBodyText( GrFile.getTextFile( bodyTextFilePath, "utf-8" ) );
		}
		String bodyHtmlFilePath = mailDir + File.separator + mailDataDto.getMdNo() + ".html";
		if( true == GrFile.isExistFile( bodyHtmlFilePath ) ) {
			mailDetailDataJsonDto.setBodyHtml( GrFile.getTextFile( bodyHtmlFilePath, "utf-8" ) );
		}

		mailDetailDataJsonDto.setMdDateStr(
				miDto.getDate() != null ? miDto.getDate() : "" );					// 日時
		mailDetailDataJsonDto.setSubject(
				miDto.getSubject() != null ? GrStr.sanitizing( miDto.getSubject().replace( "\r\n", "" ).replace( "\n", "" ) ) : "" );	// 件名
		mailDetailDataJsonDto.setFromAdd(
				miDto.getSendAddress() != null ? miDto.getSendAddress() : "" );	// 差出人アド
		mailDetailDataJsonDto.setFromName(
				miDto.getSendName() != null ? miDto.getSendName() : "" );			// 差出人名
		if( true == GrStr.isBlank( miDto.getSendName() ) ) {
			mailDetailDataJsonDto.setFromName( miDto.getSendAddress() );
		}

		// 宛先(TO)情報
		String toInfoDisp = null;
		if( null != miDto.getToInfoList() ) {
			for( String str : miDto.getToInfoList() ) {
				if( null == toInfoDisp ) {
					toInfoDisp = str;
				} else {
					toInfoDisp += "、" + str;
				}
			}
		}
		toInfoDisp = toInfoDisp != null ? toInfoDisp : "";
		mailDetailDataJsonDto.setToInfoDisp( toInfoDisp );
		// 宛先(CC)情報
		String ccInfoDisp = null;
		if( null != miDto.getCcInfoList() ) {
			for( String str : miDto.getCcInfoList() ) {
				if( null == ccInfoDisp ) {
					ccInfoDisp = str;
				} else {
					ccInfoDisp += "、" + str;
				}
			}
		}
		ccInfoDisp = ccInfoDisp != null ? ccInfoDisp : "";
		mailDetailDataJsonDto.setCcInfoDisp( ccInfoDisp );
		// 宛先(BCC)情報
		String bccInfoDisp = null;
		if( null != miDto.getBccInfoList() ) {
			for( String str : miDto.getBccInfoList() ) {
				if( null == bccInfoDisp ) {
					bccInfoDisp = str;
				} else {
					bccInfoDisp += "、" + str;
				}
			}
		}
		bccInfoDisp = bccInfoDisp != null ? bccInfoDisp : "";
		mailDetailDataJsonDto.setBccInfoDisp( bccInfoDisp );

		// 本文
		String bodyTemp = mailDetailDataJsonDto.getBodyText();
		if( false == GrFile.isExistFile( bodyTextFilePath )
				&& false == GrFile.isExistFile( bodyHtmlFilePath ) ) {
			bodyTemp = miDto.getBody();
		}
		mailDetailDataJsonDto.setBodyTextBase( bodyTemp );

		bodyTemp = GrStr.sanitizing( bodyTemp );
		// ハイパーリンク設定
		bodyTemp = bodyTemp.replaceAll( HmConst.PATTERN_URL, "<a href='$0' target='_blank'>$0</a>" );
		String strTemp = bodyTemp.replace( "\r\n", "\n" );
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
		mailDetailDataJsonDto.setBodyText( sb.toString() );

		// 添付ファイル
		mailDetailDataJsonDto.setAttachFileNameList(
				GrFile.getFileNameListInDir( mailDir + File.separator + HmConst.ATTACH_FOLDER_NAME ) );
		this.session.setAttribute( ATTACHE_FILE_NAME_SAVE_01600, mailDetailDataJsonDto.getAttachFileNameList() );
//
//		// アドレス帳への登録許可判断
//		this.validateAddFlg =
//			this.hmma016MailDetailLogic.validateAddressAuth( this.hansokuUserDto, mailDataDto.getAddress() );

		// 開封確認状況
		mailDetailDataJsonDto.setConfirmOpenStatus( mailDataDto.getConfirmOpenStatus() );

		// 直リンURL
		mailDetailDataJsonDto.setDirectAccessUrl( this.getDirectAccessUrl( mailDetailDataJsonDto ) );

		// htmlメールsrc
		if( true == mailDetailDataJsonDto.isDispHtmlMail() ) {
			mailDetailDataJsonDto.setHtmlMailSrc( getbodyFrameSrc( mailDetailDataJsonDto ) );
		}

		return mailDetailDataJsonDto;
	}

	// 画面からの受取値
	public String mailDataAllCntAjaxParam;
	public String selMpfRowIdxAjaxParam;
	public String selMpfColIdxAjaxParam;
	public String mailDataUpdDateAjaxParam;
	public String dispHtmlMailAjaxParam;
	public String pageLimit01600AjaxParam;
	public String pageNum01600AjaxParam;
	public String nowDateTimeAjaxParam;

	/**
	 * メール情報直リンクURL取得
	 * @return
	 */
	private String getDirectAccessUrl( final MailDetailDataJsonDto mailDetailDataJsonDto ) throws IOException {

		StringBuilder sb = new StringBuilder();

		// 10/11/05 ootsubo 直リン用URL取得方法変更
		try {
			sb.append( this.hmProp.rPropStr("hm.login.root") );
			String[] path = this.request.getRequestURI().split( "/" );
			sb.append( path[1] + "/" + path[2] + "/" );
		} catch( Exception e ) {
			sb.append( this.hmProp.rPropStr("hmma.webapp.view.url") );
		}

		sb.append( "hmma/hmma016/hmma01602.html" );

		sb.append( "?mdNo=" + this.mdNoAjaxParam );
//		sb.append( "&mailDataAllCnt=" + this.mailDataAllCntAjaxParam );
//		sb.append( "&selMailDataIndex=" + this.mailDataIdxAjaxParam );
		sb.append( "&selMpaNo=" + this.mpaNoAjaxParam );
		sb.append( "&selMpfNo=" + this.mpfNoAjaxParam );
//		sb.append( "&selMpfRowIdx=" + this.selMpfRowIdxAjaxParam );
//		sb.append( "&selMpfColIdx=" + this.selMpfColIdxAjaxParam );
//		sb.append( "&mailDataUpdDate=" + mailDetailDataJsonDto.getMailDataUpdDate() );
//		sb.append( "&dispHtmlMail=" + mailDetailDataJsonDto.isDispHtmlMail() );
		sb.append( "&smdFlg=" + this.smdFlgAjaxParam );
//		sb.append( "&errorMsgNo=" );
//		sb.append( "&pageLimit01600=" + this.pageLimit01600AjaxParam );
//		sb.append( "&pageNum01600=" + this.pageNum01600AjaxParam );
		sb.append( "&nowDateTime=" + GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyyMMddHHmmssSSS" ) );
		sb.append( "&directAccessFlg=true" );
		return sb.toString();
	}

	/**
	 * 本文部のIFRAME
	 *
	 */
	private String getbodyFrameSrc( final MailDetailDataJsonDto mailDetailDataJsonDto ) throws IOException {

		String htmlFilePath =
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			mailDetailDataJsonDto.getMpaNo() +
    		File.separator +
    		mailDetailDataJsonDto.getMpfNo() +
    		File.separator +
    		mailDetailDataJsonDto.getStorageFolderName() +
    		File.separator +
    		mailDetailDataJsonDto.getMdNo() +
    		File.separator +
    		mailDetailDataJsonDto.getMdNo() + ".html";

		return "hmma01633.html" +
				"?printType=" + HmConst.PRINT_TYPE_ASCII +
				"&dataPath=" + htmlFilePath;
	}

	/**
	 * 本文中メールアドレスクリック時処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +														// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +															// 一覧検索条件
				"mpfRowItems,mpfColItems," +												// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +				// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +				// 一覧のページ情報
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"smdTxtFormat,mtToAddress,initSendMpaNo" // メール送信画面に渡す情報
				)
	public Class doMailtoClick() {

		// メール形式の初期値はtextとする。
		this.smdTxtFormat = SMD_SEND_FORMAT_TEXT;

		this.mtToAddress = this.mailToAddress;

		this.initSendMpaNo = this.selMpaNo;

		return Hmma01606Page.class;
	}

	/**
	 * 開封確認メッセージ送信時処理
	 * @return
	 */
	public Class doSendConfirmOpen() {

		this.hmma016MailDetailLogic.updConfirmOpenStatus01600( this, true );

		return null;
	}

	/**
	 * 開封確認メッセージ非送信時処理
	 * @return
	 */
	public Class doNotSendConfirmOpen() {

		this.hmma016MailDetailLogic.updConfirmOpenStatus01600( this, false );

		return null;
	}


	/**
	 * メール情報更新
	 * @return
	 * @throws IOException
	 */
	public String ajaxUpdateMailData() throws Exception {

		MailDetailDataJsonDto mailDetailDataJsonDto = new MailDetailDataJsonDto();

		try {
			mailDetailDataJsonDto.setMpaNo( Integer.valueOf( this.mpaNoAjaxParamUpd ) );
			mailDetailDataJsonDto.setMdNo( Integer.valueOf( this.mdNoAjaxParamUpd ) );
			mailDetailDataJsonDto.setSmdFlg( this.smdFlgAjaxParamUpd );
			mailDetailDataJsonDto.setEmgFlg( this.emgFlgAjaxParamUpd );
			if( true == UPD_INFO_MPS_NULL_VALUE.equals( this.mpsNoAjaxParamUpd )
					|| true == UPD_INFO_CLEAR_VALUE.equals( this.mpsNoAjaxParamUpd ) ) {
				mailDetailDataJsonDto.setMpsNo( null );
			} else {
				mailDetailDataJsonDto.setMpsNo( this.mpsNoAjaxParamUpd );
			}
			if( null != mailDetailDataJsonDto.getMpsNo() ) {
				MailProStatDto mailProStatDto =
					this.hmMailProStatLogic.getMpsInfo(
							this.getHansokuUserDto().getCompanyCd(),
							Integer.valueOf( this.mpaNoAjaxParamUpd ),
							Integer.valueOf( this.mpsNoAjaxParamUpd ) );
				mailDetailDataJsonDto.setMpsName( mailProStatDto.getMpsName() );
				mailDetailDataJsonDto.setMpsDispClass( getMpsNameDispClass( mailProStatDto.getMpsColor() ) );
			}
			if( true == UPD_INFO_HAUSER_NULL_VALUE.equals( this.haUserIdAjaxParamUpd )
					|| true == UPD_INFO_CLEAR_VALUE.equals( this.haUserIdAjaxParamUpd ) ) {
				mailDetailDataJsonDto.setHaUserId(  null );
			} else {
				mailDetailDataJsonDto.setHaUserId( this.haUserIdAjaxParamUpd );
			}
			if( null != mailDetailDataJsonDto.getHaUserId() ) {
				HansokuUserDto hansokuUserDto =
					this.hmHansokuUserLogic.getByPkey(
							this.getHansokuUserDto().getCompanyCd(),
							this.haUserIdAjaxParamUpd );
				mailDetailDataJsonDto.setHaUserName( hansokuUserDto.getHaUserName() );
			}
			mailDetailDataJsonDto.setMailDataUpdDate( this.mailDataUpdDateAjaxParamUpd );
			mailDetailDataJsonDto.setComment( this.commentAjaxParamUpd );
			mailDetailDataJsonDto.setOldComment( this.oldCommentAjaxParamUpd );

			mailDetailDataJsonDto.setDispUpdUser( this.getHansokuUserDto().getHaUserName() );
			Timestamp timestamp = GrDate.getSysTimestamp();
			mailDetailDataJsonDto.setDispUpdDate( GrDate.timestampToStr( timestamp, "yyyy年MM月dd日 HH時mm分ss秒" ) );

			mailDetailDataJsonDto.setMpfNo( Integer.valueOf( this.mpfNoAjaxParamUpd ) );
			mailDetailDataJsonDto.setStorageFolderName( this.storageFolderNameAjaxParamUpd );

			int ret =
				this.hmma016MailDetailLogic.txUpdMailDataAjax(
						this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), mailDetailDataJsonDto, timestamp );
			mailDetailDataJsonDto.setMailDataUpdDate( timestamp.toString() );
			if( 0 == ret ) {
				// 排他エラーメッセージ設定
				mailDetailDataJsonDto.setDispMessage( "この情報は他のユーザによって更新されています。" );
			} else if( -1 == ret ) {
				// SQLエラー
				mailDetailDataJsonDto.setDispMessage( "SQLエラーが発生しました。" );
			} else if( -2 == ret ) {
				// その他エラー
				mailDetailDataJsonDto.setDispMessage( "システムエラーが発生しました。" );
			}

		} catch( Exception e ) {
			mailDetailDataJsonDto.setDispMessage( "システムエラーが発生しました。" );
		}

		return JSON.encode( mailDetailDataJsonDto );
//		return JSONSerializer.serialize( mailDetailDataJsonDto );
	}

	/**
	 * メール情報更新（状況のみ）
	 * @return
	 * @throws IOException
	 */
	public String ajaxUpdateMailDataStat() throws Exception {

		MailDetailDataJsonDto mailDetailDataJsonDto = new MailDetailDataJsonDto();

		try {

			MailProStatDto mailProStatDto =
				this.hmMailProStatLogic.getMpsInfo(
						this.getHansokuUserDto().getCompanyCd(),
						Integer.valueOf( this.mpaNoAjaxParamUpd ),
						this.hmMailProStatLogic.getMpsNoByMpsName(
								this.getHansokuUserDto().getCompanyCd(),
								Integer.valueOf( this.mpaNoAjaxParamUpd ),
								HmConst.MP_STD_STAT_END ) );
			mailDetailDataJsonDto.setMpsName( mailProStatDto.getMpsName() );
			mailDetailDataJsonDto.setMpsDispClass( getMpsNameDispClass( mailProStatDto.getMpsColor() ) );

			Timestamp timestamp = GrDate.getSysTimestamp();

			int ret =
				this.hmma016MailDetailLogic.txUpdMailDataStatAjax(
						this.getHansokuUserDto().getCompanyCd(),
						this.haUserIdAjaxParamUpd,
						this.getHansokuUserDto().getHaUserId(),
						Integer.valueOf( this.mpaNoAjaxParamUpd ),
						Integer.valueOf( this.mpfNoAjaxParamUpd ),
						Integer.valueOf( this.mdNoAjaxParamUpd ),
						mailProStatDto.getMpsNo(),
						this.smdFlgAjaxParamUpd,
						this.mailDataUpdDateAjaxParamUpd,
						timestamp);
			mailDetailDataJsonDto.setMpsNo( String.valueOf( mailProStatDto.getMpsNo() ) );

			mailDetailDataJsonDto.setHaUserId( this.haUserIdAjaxParamUpd );
			if( null != mailDetailDataJsonDto.getHaUserId() ) {
				HansokuUserDto hansokuUserDto =
					this.hmHansokuUserLogic.getByPkey(
							this.getHansokuUserDto().getCompanyCd(),
							this.haUserIdAjaxParamUpd );
				mailDetailDataJsonDto.setHaUserName( hansokuUserDto.getHaUserName() );
			}
			mailDetailDataJsonDto.setMailDataUpdDate( timestamp.toString() );
			mailDetailDataJsonDto.setDispUpdUser( this.getHansokuUserDto().getHaUserName() );
			mailDetailDataJsonDto.setDispUpdDate( GrDate.timestampToStr( timestamp, "yyyy年MM月dd日 HH時mm分ss秒" ) );

			if( 0 == ret ) {
				// 排他エラーメッセージ設定
				mailDetailDataJsonDto.setDispMessage( "この情報は他のユーザによって更新されています。" );
			} else if( -1 == ret ) {
				// SQLエラー
				mailDetailDataJsonDto.setDispMessage( "SQLエラーが発生しました。" );
			} else if( -2 == ret ) {
				// その他エラー
				mailDetailDataJsonDto.setDispMessage( "システムエラーが発生しました。" );
			}

		} catch( Exception e ) {
			mailDetailDataJsonDto.setDispMessage( "システムエラーが発生しました。" );
		}

		return JSON.encode( mailDetailDataJsonDto );
//		return JSONSerializer.serialize( mailDetailDataJsonDto );
	}

	/**
	 * 転送フラグ
	 */
	@SubapplicationScope
	public boolean fwFlg;

	/**
	 * 返信フラグ
	 */
	@SubapplicationScope
	public boolean reFlg;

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
				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
				"mdNo,selMailDataIndex,mailDataAllCnt," +
				"mtToAddress,subject,fwFlg,reFlg,initSendMpaNo," +		// メール送信画面に渡す情報
				"smdTxtFormat,smdBodyText,smdBodyHtml,signatureText,signatureHtml," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"subjectReFw,smdHtmlTempDir")
	public Class doReMail() throws IOException {

		// 返信先情報設定
		String replyToInfo =
			this.getReplyToInfo( this.selMpaNo, this.selMpfNo, this.storageFolderNameSplit, this.mdNoSplit );
		if( false == GrStr.isBlank( replyToInfo ) ) {
			this.mtToAddress = replyToInfo;
		} else {
			if( true == GrStr.isBlank( this.fromNameSplit ) ) {
				this.mtToAddress = 	this.fromAddSplit + ";";
				this.fromNameDisp = "";
			} else {
				if( false == this.fromNameSplit.equals( this.fromAddSplit ) ) {
					this.mtToAddress =
						this.fromNameSplit + "<" + this.fromAddSplit + ">;";
				} else {
					this.mtToAddress = 	this.fromAddSplit + ";";
				}
			}
		}

		final String subjectDispTemp = GrStr.unSanitizing( this.subjectSplitData );
		this.subjectReFw = "Re: " + subjectDispTemp;

//		this.smdTxtFormat = this.smdTxtFormatSplit;
		if( true == SMD_SEND_FORMAT_TEXT.equals( this.smdTxtFormatSplit ) ) {
			String bodyTemp =
				"-----Original Message-----" + "\r\n" +
				"From：" + this.fromNameSplit + "【" + this.fromAddSplit + "】" + "\r\n" +
				"Date：" + this.dateSplitData + "\r\n" +
				"Subject：" + subjectDispTemp + "\r\n\r\n" +
//				"To：" + this.toInfoDisp + "\r\n" +
//				"Cc：" + this.ccInfoDisp + "\r\n\r\n" +
				( this.bodySplitData == null ? "" : this.bodySplitData );

			String[] strs = bodyTemp.split("\r\n");
			String body = "";
			for( String str : strs ) {
				body += str.replace( str, "> " + str + "\r\n");
			}
//			this.bodyText = GrStr.isBlank( this.bodyText ) == true ? "" : this.bodyText;
			this.smdBodyText = GrStr.unSanitizing( body );
			this.smdBodyHtml =
				"-----Original Message-----" + "<br/>" +
				"From：" + this.fromNameSplit + "【" + this.fromAddSplit + "】" + "<br/>" +
				"Date：" + this.dateSplitData + "<br/>" +
				"Subject：" + subjectDispTemp + "<br/><br/>" +
				( this.bodySplitData == null ? "" : this.bodySplitData.replace( "\r\n", "<br/>" ) );
		} else {
			String bodyTemp =
				"-----Original Message-----" + "\r\n" +
				"From：" + this.fromNameSplit + "【" + this.fromAddSplit + "】" + "\r\n" +
				"Date：" + this.dateSplitData + "\r\n" +
				"Subject：" + subjectDispTemp + "\r\n\r\n" +
//				"To：" + this.toInfoDisp + "\r\n" +
//				"Cc：" + this.ccInfoDisp + "\r\n\r\n" +
				( this.bodySplitData == null ? "" : this.bodySplitData );

			String[] strs = bodyTemp.split("\r\n");
			String body = "";
			for( String str : strs ) {
				body += str.replace( str, "> " + str + "\r\n");
			}
			this.smdBodyText = GrStr.unSanitizing( body );

			bodyTemp =
				"-----Original Message-----" + "<br/>" +
				"From：" + this.fromNameSplit + "【" + this.fromAddSplit + "】" + "<br/>" +
				"Date：" + this.dateSplitData + "<br/>" +
				"Subject：" + subjectDispTemp + "<br/><br/>" +
//				"To：" + this.toInfoDisp + "<br/>" +
//				"Cc：" + this.ccInfoDisp + "<br/><br/>" +
				( this.bodySplitDataHtml == null ? "" : this.bodySplitDataHtml );
			this.smdBodyHtml = GrStr.unSanitizing( bodyTemp );

			// html画像のコピー
			this.copyReFwMailHtmlImg( this.storageFolderNameSplit, this.mdNoSplit );
			// html内の画像パスを書き換える。
			this.smdBodyHtml = this.editReFwMailHtmlImgPath( this.smdBodyHtml );
		}

		this.fwFlg = false;
		this.reFlg = true;

		this.initSendMpaNo = this.mpaNoSplit;

		this.mdDto = this.hmma016MailDetailLogic.getMailData( this.hansokuUserDto.getCompanyCd(), this.mdNoSplit, this.smdFlgSplit );
		if( null == this.mdDto ) {
			return null;
		}
		this.mdNo = this.mdDto.getMdNo();

		// 09/12/23 ootsubo 返信時のメール形式の初期値はtextとする。
		this.smdTxtFormat = SMD_SEND_FORMAT_TEXT;

		return Hmma01606Page.class;
	}

	/**
	 * 添付ファイル名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileNameItems;

	/**
	 * 転送ボタン処理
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
				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
				"mdNo,selMailDataIndex,mailDataAllCnt," +
				"mtToAddress,subject,fwFlg,reFlg,initSendMpaNo," +		// メール送信画面に渡す情報
				"smdTxtFormat,smdBodyText,smdBodyHtml,signatureText,signatureHtml," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"subjectReFw,attachFileNameItems,smdHtmlTempDir")
	public Class doFwMail() throws IOException {

		// 添付ファイル
		String mailDir =
    		this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			this.selMpaNo +
    		File.separator +
    		this.selMpfNo +
    		File.separator +
    		this.storageFolderNameSplit +
    		File.separator +
    		this.mdNoSplit;
		this.attachFileNameItems =
			GrFile.getFileNameListInDir( mailDir + File.separator + HmConst.ATTACH_FOLDER_NAME );

		final String subjectDispTemp = GrStr.unSanitizing( this.subjectSplitData );
		this.subjectReFw = "Fw: " + subjectDispTemp;

		this.smdTxtFormat = this.smdTxtFormatSplit;
		if( true == SMD_SEND_FORMAT_TEXT.equals( this.smdTxtFormatSplit ) ) {
			String bodyTemp =
				"-----Original Message-----" + "\r\n" +
				"From：" + this.fromNameSplit + "【" + this.fromAddSplit + "】" + "\r\n" +
				"Date：" + this.dateSplitData + "\r\n" +
				"Subject：" + subjectDispTemp + "\r\n\r\n" +
//				"To：" + this.toInfoDisp + "\r\n" +
//				"Cc：" + this.ccInfoDisp + "\r\n\r\n" +
				( this.bodySplitData == null ? "" : this.bodySplitData );

			String[] strs = bodyTemp.split("\r\n");
			String body = "";
			for( String str : strs ) {
				body += str.replace( str, "> " + str + "\r\n");
			}
			this.bodySplitData = GrStr.isBlank( this.bodySplitData ) == true ? "" : this.bodySplitData;
			this.smdBodyText = GrStr.unSanitizing( body );
			this.smdBodyHtml =
				"-----Original Message-----" + "<br/>" +
				"From：" + this.fromNameSplit + "【" + this.fromAddSplit + "】" + "<br/>" +
				"Date：" + this.dateSplitData + "<br/>" +
				"Subject：" + subjectDispTemp + "<br/><br/>" +
				( this.bodySplitData == null ? "" : this.bodySplitData.replace( "\r\n", "<br/>" ) );
		} else {
			String bodyTemp =
				"-----Original Message-----" + "\r\n" +
				"From：" + this.fromNameSplit + "【" + this.fromAddSplit + "】" + "\r\n" +
				"Date：" + this.dateSplitData + "\r\n" +
				"Subject：" + subjectDispTemp + "\r\n\r\n" +
//				"To：" + this.toInfoDisp + "\r\n" +
//				"Cc：" + this.ccInfoDisp + "\r\n\r\n" +
				( this.bodySplitData == null ? "" : this.bodySplitData );

			String[] strs = bodyTemp.split("\r\n");
			String body = "";
			for( String str : strs ) {
				body += str.replace( str, "> " + str + "\r\n");
			}
			this.smdBodyText = GrStr.unSanitizing( body );

			bodyTemp =
				"-----Original Message-----" + "<br/>" +
				"From：" + this.fromNameSplit + "【" + this.fromAddSplit + "】" + "<br/>" +
				"Date：" + this.dateSplitData + "<br/>" +
				"Subject：" + subjectDispTemp + "<br/><br/>" +
//				"To：" + this.toInfoDisp + "<br/>" +
//				"Cc：" + this.ccInfoDisp + "<br/><br/>" +
				( this.bodySplitDataHtml == null ? "" : this.bodySplitDataHtml );
			this.smdBodyHtml = GrStr.unSanitizing( bodyTemp );

			// html画像のコピー
			this.copyReFwMailHtmlImg( this.storageFolderNameSplit, this.mdNoSplit );
			// html内の画像パスを書き換える。
			this.smdBodyHtml = this.editReFwMailHtmlImgPath( this.smdBodyHtml );
		}

		this.fwFlg = true;
		this.reFlg = false;

		this.initSendMpaNo = this.mpaNoSplit;

		this.mdDto = this.hmma016MailDetailLogic.getMailData( this.hansokuUserDto.getCompanyCd(), this.mdNoSplit, this.smdFlgSplit );
		if( null == this.mdDto ) {
			return null;
		}
		this.mdNo = this.mdDto.getMdNo();

		return Hmma01606Page.class;
	}

	// 以下、プレビュー部分の画面項目
	@PageScope
	public Integer mpaNoSplit;
	@PageScope
	public Integer mpfNoSplit;
	@PageScope
	public Integer mdNoSplit;
	@PageScope
	public boolean smdFlgSplit;
	@PageScope
	public int dlAttachFileNameIndex;
	@PageScope
	public String headerFileName;
	@PageScope
	public String toInfoDispSplit;
	@PageScope
	public String ccInfoDispSplit;
	@PageScope
	public String bccInfoDispSplit;
	@PageScope
	public String subjectSplitData;
	@PageScope
	public String dateSplitData;
	@PageScope
	public String fromNameSplit;
	@PageScope
	public String fromAddSplit;
	@PageScope
	public String bodySplitData;
	@PageScope
	public String bodySplitDataHtml;
	@PageScope
	public String smdTxtFormatSplit;
	@RedirectScope
	public String subjectReFw;
	@PageScope
	public String mailDataUpdDateSplit;
	@PageScope
	public String storageFolderNameSplit;

	/**
	 * 添付ファイルダウンロード処理
	 * @throws IOException
	 */
	@SuppressWarnings("unchecked")
	public Class doAttachProc() throws IOException {

		String attachFilePath =
    		this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) +
    		File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator +
			this.mpaNoSplit +
			File.separator +
			this.mpfNoSplit +
			File.separator +
			this.storageFolderNameSplit +
    		File.separator +
    		this.mdNoSplit +
    		File.separator +
    		HmConst.ATTACH_FOLDER_NAME;

		List<String> dlAttachFileNameList =
			(List<String>)this.session.getAttribute( ATTACHE_FILE_NAME_SAVE_01600 );
		if( null == dlAttachFileNameList ) {
			return null;
		}

		// ファイル名
		String fileName = dlAttachFileNameList.get( this.dlAttachFileNameIndex );
		if( true == GrFile.isExistFile( attachFilePath + File.separator + URLEncoder.encode( fileName, "utf-8" ) ) ) {
			fileName = URLEncoder.encode( fileName, "utf-8" );
		}
		try {
			this.makeDlFileStream( attachFilePath, fileName );
		} catch( FileNotFoundException e ) {
			this.messageId = "Iapp1168";
			return null;
		}

		this.dlFile( fileName, attachFilePath );

		return Hmma01600Page.class;
	}

	/**
	 * 本文格納テキストファイルダウンロード処理
	 * @throws IOException
	 */
	public Class doDownloadBodyTextFile() throws IOException {

		String attachFilePath =
    		this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) +
    		File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator +
			this.mpaNoSplit +
			File.separator +
			this.mpfNoSplit +
			File.separator +
			this.storageFolderNameSplit +
    		File.separator +
    		this.mdNoSplit;

		String fileName =  this.mdNoSplit + ".txt";

		try {
			File fileToDownload = new File( attachFilePath + File.separator + fileName );
			new FileInputStream( fileToDownload );
		} catch( FileNotFoundException e ) {
			this.messageId = "Iapp1168";
			return null;
		}

		this.dlFile( fileName, attachFilePath );

		return Hmma01600Page.class;
	}

	/**
	 * メール新規作成ページへの遷移(差出人情報クリック時)
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +														// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +															// 一覧検索条件
				"mpfRowItems,mpfColItems," +												// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +				// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +				// 一覧のページ情報
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"mtToAddress")
	public Class doHmma01606ClickFromInfo() throws Exception, IOException, MessagingException {

		// メールアプリ一覧取得
		if( null == this.selListMpaNoItems || 0 == this.selListMpaNoItems.size() ) {
			this.setInitData();
		}

		return Hmma01606Page.class;
	}

	/**
	 * メール削除
	 * @return
	 */
	public Class doDeleteSplitData() throws Exception {

		if( null == this.selMpaNo ) {
			return null;
		}

		// データ削除
		int cnt = this.hmma016MailDetailLogic.deleteMailData( this, this.hansokuUserDto );
		if( -100 == cnt ) {
			return null;
		}

		if( true == this.hmma016MailDetailLogic.isMoveDustBox() ) {
			this.messageId = "Iapp1165";
		} else {
			this.messageId = "Iapp0001";
		}

		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage( this.messageId, olist.toArray() );

		// 再検索
		this.searchMailData( false );

		return null;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * メール一覧表示方法切り替え
	 * 10/06/16
	 * @return
	 */
	public boolean isNormalView() {
		if( true == GrStr.isBlank( this.dispMailListKbn ) ) {
			return true;
		} else {
			if( true == DISP_NORMAL.equals( this.dispMailListKbn ) ) {
				return true;
			} else {
				return false;
			}
		}
	}

	/**
	 * メール一覧表示方法切り替え
	 * 10/06/16
	 * @return
	 */
	public boolean isSplitView() {
		if( true == GrStr.isBlank( this.dispMailListKbn ) ) {
			return false;
		} else {
			if( true == DISP_NORMAL.equals( this.dispMailListKbn ) ) {
				return false;
			} else {

				if( null == this.mailDataItems || 0 == this.mailDataItems.size() ) {
					return false;
				} else {
					return true;
				}
			}
		}
	}

	/**
	 * 一覧表示リストが0件の場合
	 * @return
	 */
	public boolean isEmptyMailData() {

		if( null == this.mailDataItems || 0 == this.mailDataItems.size() ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 一覧表示切り替えアイコン 表示
	 * 10/06/16
	 * @return
	 */
	public String getDispListSrc() {
		if( true == GrStr.isBlank( this.dispMailListKbn ) ) {
			return "../../../img/hmma/buttons/ico_display_list_stay.gif";
		} else {
			if( true == DISP_SPLIT.equals( this.dispMailListKbn ) ) {
				return "../../../img/hmma/buttons/ico_display_list_off.gif";
			} else {
				return "../../../img/hmma/buttons/ico_display_list_stay.gif";
			}
		}
	}
	/**
	 * 一覧表示切り替えボタン 活性・不活性
	 * 10/06/16
	 * @return
	 */
	public boolean getDoChangeViewNormalDisabled() {
		if( true == GrStr.isBlank( this.dispMailListKbn ) ) {
			return true;
		} else {
			if( true == DISP_SPLIT.equals( this.dispMailListKbn ) ) {
				return false;
			} else {
				return true;
			}
		}
	}

	/**
	 * 一覧表示切り替えアイコン 表示
	 * 10/06/16
	 * @return
	 */
	public String getDispPreviewSrc() {
		if( true == GrStr.isBlank( this.dispMailListKbn ) ) {
			return "../../../img/hmma/buttons/ico_display_preview_off.gif";
		} else {
			if( true == DISP_SPLIT.equals( this.dispMailListKbn ) ) {
				return "../../../img/hmma/buttons/ico_display_preview_stay.gif";
			} else {
				return "../../../img/hmma/buttons/ico_display_preview_off.gif";
			}
		}
	}
	/**
	 * 一覧表示切り替えボタン 活性・不活性
	 * 10/06/16
	 * @return
	 */
	public boolean getDoChangeViewPreviewDisabled() {
		if( true == GrStr.isBlank( this.dispMailListKbn ) ) {
			return false;
		} else {
			if( true == DISP_SPLIT.equals( this.dispMailListKbn ) ) {
				return true;
			} else {
				return false;
			}
		}
	}

	/**
	 * 行選択Onclickイベント
	 * @return
	 */
	public String getMailDatarow_1Onclick() {

		MailDataDto mailDataDto =
			this.mailDataItems.get( this.mailDataIndex );

		String ret = "";

		ret =
			"selectTr(" +
			"this," +
			"'" + this.mailDataIndex + "'," +
			"'" + mailDataDto.getMpaNo() + "'," +
			"'" + mailDataDto.getMpfNo() + "'," +
			"'" + mailDataDto.getMdNo() + "'," +
			"'" + mailDataDto.isSmdFlg() + "'" +
			")";

		return ret;
	}

	/**
	 * 行選択Onclickイベント
	 * @return
	 */
	public String getMailDatarow_2Onclick() {

		MailDataDto mailDataDto =
			this.mailDataItems.get( this.mailDataIndex );

		String ret = "";

		ret =
			"selectTr(" +
			"this," +
			"'" + this.mailDataIndex + "'," +
			"'" + mailDataDto.getMpaNo() + "'," +
			"'" + mailDataDto.getMpfNo() + "'," +
			"'" + mailDataDto.getMdNo() + "'," +
			"'" + mailDataDto.isSmdFlg() + "'" +
			")";

		return ret;
	}

	/**
	 * 『状態』表示カラー設定
	 * @return
	 */
	private String getMpsNameDispClass( final String mpsColor ) {

		if( true == HmConst.MPS_COLOR_BLACK.equals( mpsColor ) ) {
			return HmConst.MPS_STYLE_BLACK;
		} else if( true == HmConst.MPS_COLOR_RED.equals( mpsColor ) ) {
			return HmConst.MPS_STYLE_RED;
		} else if( true == HmConst.MPS_COLOR_BLUE.equals( mpsColor ) ) {
			return HmConst.MPS_STYLE_BLUE;
		} else if( true == HmConst.MPS_COLOR_GREEN.equals( mpsColor ) ) {
			return HmConst.MPS_STYLE_GREEN;
		} else if( true == HmConst.MPS_COLOR_ORANGE.equals( mpsColor ) ) {
			return HmConst.MPS_STYLE_ORANGE;
		} else if( true == HmConst.MPS_COLOR_YELLOW.equals( mpsColor ) ) {
			return HmConst.MPS_STYLE_YELLOW;
		} else if( true == HmConst.MPS_COLOR_GRAY.equals( mpsColor ) ) {
			return HmConst.MPS_STYLE_GRAY;
		} else if( true == HmConst.MPS_COLOR_BROWN.equals( mpsColor ) ) {
			return HmConst.MPS_STYLE_BROWN;
		}

		// デフォルトは黒
		return HmConst.MPS_STYLE_BLACK;
	}

	/**
	 * 一覧行name属性
	 * @return
	 */
	public String getMailDatarow_1Name() {

		return String.valueOf( this.mailDataIndex );
	}

	/**
	 * 一覧行name属性
	 * @return
	 */
	public String getMailDatarow_2Name() {

		return String.valueOf( this.mailDataIndex );
	}

	/**
	 * 未読件数表示DOMクラス名
	 * @return
	 */
	public String getNoReadCntDispClass() {

		return "noReadCntDispClass" + String.valueOf( this.mpfRowIndex ) + String.valueOf( this.mpfColIndex );
	}

}
