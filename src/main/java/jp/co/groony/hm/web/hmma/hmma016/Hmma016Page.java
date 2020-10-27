/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma016;



import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URLEncoder;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import javax.mail.MessagingException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.dto.TantouEigyouDto;
import jp.co.groony.hm.logic.HmHansokuUserLogic;
import jp.co.groony.hm.logic.HmMailDataIOLogic;
import jp.co.groony.hm.logic.HmMailProAppLogic;
import jp.co.groony.hm.logic.HmMailProDivideLogic;
import jp.co.groony.hm.logic.HmMailProFolderLogic;
import jp.co.groony.hm.logic.HmMailProStatLogic;
import jp.co.groony.hm.logic.HmMailTemplateDataIOLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.mail.MailUtility;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.container.annotation.tiger.Binding;
import org.seasar.framework.container.annotation.tiger.BindingType;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * ジョイントメール機能　スーパークラス
 * @author ootsubo
 *
 */
public abstract class Hmma016Page extends HmmaPage{

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	/**
	 * 検索条件[状態]の項目値
	 */
	public static final String STAT_ALL_VALUE = "all";
	/**
	 * 検索条件[状態]の項目ラベル
	 */
	public static final String STAT_ALL_LABEL = "【全て表示】";

	/**
	 * メール番号保持セッションキー
	 */
	public static final String MAIL_NO_SAVE_01600 = "MAIL_NO_SAVE_01600";

	/**
	 * 一覧から選択された行番号の履歴
	 */
	public static final String LIST_SELECT_IDX_01600 = "LIST_SELECT_IDX_01600";

	/**
	 * 一覧から選択された行番号の履歴
	 */
	public static final String LIST_SELECT_IDX_01604 = "LIST_SELECT_IDX_01604";

	/**
	 * 一覧から選択された行番号の履歴
	 */
	public static final String LIST_SELECT_IDX_01605 = "LIST_SELECT_IDX_01605";

	/**
	 * 添付ファイル名リスト保持セッションキー
	 */
	public static final String ATTACHE_FILE_NAME_SAVE_01600 = "ATTACHE_FILE_NAME_SAVE_01600";

	/**
	 * メール一覧画面ID
	 */
	protected static final String HMMA01600_VIEWID = "hmma01600.html";
	/**
	 * アドレス帳登録画面ID
	 */
	protected static final String HMMA01603_VIEWID = "hmma01603.html";
	/**
	 * 送信履歴画面ID
	 */
	protected static final String HMMA01604_VIEWID = "hmma01604.html";
	/**
	 * 受信履歴画面ID
	 */
	protected static final String HMMA01605_VIEWID = "hmma01605.html";
	/**
	 * メール内容画面ID (メール一覧から表示される内容)
	 */
	protected static final String HMMA01602_VIEWID = "hmma01602.html";
	/**
	 * メール内容画面ID (受信履歴から表示される内容)
	 */
	protected static final String HMMA01607_VIEWID = "hmma01607.html";
	/**
	 * メール内容画面ID (送信履歴から表示される内容)
	 */
	protected static final String HMMA01608_VIEWID = "hmma01608.html";
	/**
	 * メール送信画面ID
	 */
	protected static final String HMMA01606_VIEWID = "hmma01606.html";
	/**
	 * テンプレート一覧画面ID
	 */
	protected static final String HMMA01609_VIEWID = "hmma01609.html";
	/**
	 * テンプレート新規登録画面ID
	 */
	protected static final String HMMA01610_VIEWID = "hmma01610.html";
	/**
	 * テンプレート詳細画面ID
	 */
	protected static final String HMMA01611_VIEWID = "hmma01611.html";
	/**
	 * テンプレート編集画面ID
	 */
	protected static final String HMMA01612_VIEWID = "hmma01612.html";
	/**
	 * アドレス選択画面ID(モーダルダイアログ)
	 */
	protected static final String HMMA01614If_VIEWID = "hmma01614If.html";
	/**
	 * メールグループ一覧画面ID
	 */
	protected static final String HMMA01615_VIEWID = "hmma01615.html";
	/**
	 * メールアドレス一覧画面ID
	 */
	protected static final String HMMA01618_VIEWID = "hmma01618.html";
	/**
	 * テンプレート参照画面ID(モーダルダイアログ)
	 */
	protected static final String HMMA01620If_VIEWID = "hmma01620If.html";
	/**
	 * テンプレート詳細画面ID(モーダルダイアログ)
	 */
	protected static final String HMMA01621_VIEWID = "hmma01621.html";
	/**
	 * メール送信確認画面ID
	 */
	protected static final String HMMA01624_VIEWID = "hmma01624.html";
	/**
	 * 下書きメール一覧画面ID
	 */
	protected static final String HMMA01625_VIEWID = "hmma01625.html";
	/**
	 * 署名選択画面ID(モーダルダイアログ)
	 */
	protected static final String HMMA01626_VIEWID = "hmma01626.html";
	/**
	 * メールデータインポート画面ID
	 */
	protected static final String HMMA01627_VIEWID = "hmma01627.html";
	/**
	 * メールデータエクスポート画面ID
	 */
	protected static final String HMMA01628_VIEWID = "hmma01628.html";
	/**
	 * 状況の追加・編集・削除画面ID
	 */
	protected static final String HMMA01630_VIEWID = "hmma01630.html";
	/**
	 * フォルダの追加・編集・削除画面ID
	 */
	protected static final String HMMA01631_VIEWID = "hmma01631.html";
	/**
	 * 自動振り分けの追加・編集・削除画面ID
	 */
	protected static final String HMMA01632_VIEWID = "hmma01632.html";
	/**
	 * メールテンプレートデータインポート画面ID
	 */
	protected static final String HMMA01634_VIEWID = "hmma01634.html";
	/**
	 * メールテンプレートデータエクスポート画面ID
	 */
	protected static final String HMMA01635_VIEWID = "hmma01635.html";


	/**
	 * インポート・エクスポートのメール種類(受信)
	 */
	protected static final String RECEIVE_DATA = "1";
	/**
	 * 書式区分（テキスト）
	 */
	protected static final String SMD_SEND_FORMAT_TEXT = "1";
	/**
	 * 書式区分（HTML）
	 */
	protected static final String SMD_SEND_FORMAT_HTML = "2";

/*----------------------------------------------*/
/* ページ遷移変数等								*/
/*----------------------------------------------*/
	/**
	 * ジョイントメール一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01600;
	/**
	 * ジョイントメール一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01600;
	/**
	 * ジョイントメール一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01600;

	/**
	 * メール送信履歴画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01604;
	/**
	 * メール送信履歴画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01604;
	/**
	 * メール送信履歴画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01604;

	/**
	 * メール受信履歴画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01605;
	/**
	 * メール受信履歴画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01605;
	/**
	 * メール受信履歴画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01605;

	/**
	 * メールテンプレート一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01609;
	/**
	 * メールテンプレート一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01609;
	/**
	 * メールテンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01609;

	/**
	 * アドレス選択画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01614If;

	/**
	 * アドレス選択画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01614If;

	/**
	 * メールグループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01615;
	/**
	 * メールグループ一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01615;
	/**
	 * メールグループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01615;

	/**
	 * メールアドレス一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01618;
	/**
	 * メールアドレス一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01618;
	/**
	 * メールアドレス一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01618;

	/**
	 * メールグループ追加画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01619;

	/**
	 * メールテンプレート参照画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01620If;
	/**
	 * メールテンプレート参照画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01620If;
	/**
	 * メールテンプレート参照画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01620If;
	/**
	 * メール下書き一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01625;

	/**
	 * メール下書き一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01625;
	/**
	 * メール下書き一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01625;

/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/
	/**
	 * ジョイントメール状況共通ロジック
	 */
	public transient HmMailProStatLogic hmMailProStatLogic;

	/**
	 * ジョイントメールフォルダ共通ロジック
	 */
	public transient HmMailProFolderLogic hmMailProFolderLogic;

	/**
	 * ジョイントメール振り分けルール共通ロジック
	 */
	public transient HmMailProDivideLogic hmMailProDivideLogic;

	/**
	 * 販促ユーザ共通ロジック
	 */
	public transient HmHansokuUserLogic hmHansokuUserLogic;

	/**
	 * メールデータ移行処理共通ロジック
	 */
	public transient HmMailDataIOLogic hmMailDataIOLogic;

	/**
	 * メールテンプレートデータ移行処理共通ロジック
	 */
	public transient HmMailTemplateDataIOLogic hmMailTemplateDataIOLogic;

	/**
	 * ジョイントメールアプリ共通ロジック
	 */
	public transient HmMailProAppLogic hmMailProAppLogic;


/*----------------------------------------------*/
/* ヘッダ部分の共通メンバ						*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* アプリ一覧項目								*/
/*----------------------------------------------*/
	/**
	 * 選択アプリリスト
	 */
	@SubapplicationScope
	public List<MailProAppDto> selListMpaNoItems;

	/**
	 * 選択アプリリスト インデックス
	 */
	@PageScope
	public int selListMpaNoIndex;

	/**
	 * アプリ名
	 */
	@PageScope
	public String mpaName;

	/**
	 * メールアドレス
	 */
	@PageScope
	public String mpaMailAddress;

	/**
	 * アプリ番号
	 */
	@PageScope
	public Integer mpaNo;

	/**
	 * 表示順序
	 */
	@PageScope
	public Integer mpaDispOrder;

	/**
	 * 選択アプリNo
	 */
	@SubapplicationScope
	public String selListMpaNo;

	/**
	 * 選択されているアプリ番号
	 */
	@SubapplicationScope
	public Integer selMpaNo;

/*----------------------------------------------*/
/* フォルダ一覧項目								*/
/*----------------------------------------------*/
	/**
	 * フォルダ一覧リスト(行)のインデックス
	 */
	public int mpfRowIndex;

	/**
	 * フォルダ一覧リスト(行)
	 */
	@SubapplicationScope
	public List<MailProFolderRowDto> mpfRowItems;

	/**
	 * フォルダ一覧リスト(列)のインデックス
	 */
	public int mpfColIndex;

	/**
	 * フォルダ一覧リスト(列)
	 */
	@SubapplicationScope
	public List<MailProFolderDto> mpfColItems;

	/**
	 * フォルダ名
	 */
	public String mpfName;

	/**
	 * フォルダ番号
	 */
	public Integer mpfNo;

	/**
	 * フォルダ内未読メール数
	 */
	public Integer notReadedCnt;

	/**
	 * 選択されているフォルダ名
	 */
	@SubapplicationScope
	public String selMpfName;

	/**
	 * 選択されているフォルダ番号
	 */
	@SubapplicationScope
	public Integer selMpfNo;

	/**
	 * 選択されているフォルダのリスト内のインデックス(行)
	 */
	@SubapplicationScope
	public int selMpfRowIdx;

	/**
	 * 選択されているフォルダのリスト内のインデックス(列)
	 */
	@SubapplicationScope
	public int selMpfColIdx;
/*----------------------------------------------*/
/* ヘッダ部分の共通メンバ　ここまで				*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 一覧画面の検索条件・制御項目					*/
/*----------------------------------------------*/
	/**
	 * 状況番号
	 */
	@SubapplicationScope
	public String mpsNo;

	/**
	 * 販促ユーザ(担当者)ID
	 */
	@SubapplicationScope
	public String haUserId;

	/**
	 * 汎用検索項目
	 */
	@SubapplicationScope
	@Required(target="doSearchHanyou")
	public String searchHanyouCond;

	/**
	 * 差出人情報
	 */
	@SubapplicationScope
	public String searchFromInfo;

	/**
	 * 宛先情報
	 */
	@SubapplicationScope
	public String searchToInfo;

	/**
	 * 件名
	 */
	@SubapplicationScope
	public String searchSubject;

	/**
	 * コメント
	 */
	@SubapplicationScope
	public String searchComment;

	/**
	 * 本文
	 */
	@SubapplicationScope
	public String searchBody;

	/**
	 * 期間(開始)
	 */
	@SubapplicationScope
	@TimestampConverter(
			pattern="yyyy/MM/dd",
			target="doSearch")
	// 09/09/18 ootsubo [戻る]や単一セッションによる複数ブラウザの操作等で、
	// 値を保持するかどうかで、とりあえず下記の選択肢から１を採用。
	// １．上記操作により値が失われるが、日付にそぐわない書式が入力された場合、[検索]ボタン以外ではconverterが走らない。
	// ２．どの操作によっても値を保持する事が出来るが、[検索]以外のボタンによるサブミットでvalidationされてしまう。
//	@TimestampConverter(
//			pattern="yyyy/MM/dd",
//			target="doSearch,doHmma01600,doHmma01602,doHmma01606,doHmma01609,doHmma01615,doHmma01625," +
//					"doHmma01627,doHmma01628,doHmma01630,doHmma01631,doHmma01632")
	public Timestamp searchTermSta;

	/**
	 * 期間(終了)
	 */
	@SubapplicationScope
	@TimestampConverter(
			pattern="yyyy/MM/dd",
			target="doSearch")
	// 09/09/18 ootsubo [戻る]や単一セッションによる複数ブラウザの操作等で、
	// 値を保持するかどうかで、とりあえず下記の選択肢から１を採用。
	// １．上記操作により値が失われるが、日付にそぐわない書式が入力された場合、[検索]ボタン以外ではconverterが走らない。
	// ２．どの操作によっても値を保持する事が出来るが、[検索]以外のボタンによるサブミットでvalidationされてしまう。
//	@TimestampConverter(
//			pattern="yyyy/MM/dd",
//			target="doSearch,doHmma01600,doHmma01602,doHmma01606,doHmma01609,doHmma01615,doHmma01625," +
//					"doHmma01627,doHmma01628,doHmma01630,doHmma01631,doHmma01632")
	public Timestamp searchTermEnd;

	/**
	 * 添付ファイル有無
	 */
	@SubapplicationScope
	public String searchAppend;

	/**
	 * 添付ファイル有無選択リスト
	 */
	@PageScope
	public List<FormListDto> searchAppendItems;

	/**
	 * 検索入力フォームを開いているかどうか、
	 * 判断するためのフラグ
	 */
	@SubapplicationScope
	public boolean searchOpendFlg;

	/**
	 * 汎用検索文字列
	 */
	@SubapplicationScope
	public String searchHanyouText;

	/**
	 * 一覧表示区分
	 * 10/06/08
	 */
	@SubapplicationScope
	public String dispMailListKbn;
	/**
	 * ノーマル
	 */
	@SubapplicationScope
	public static final String DISP_NORMAL = "1";
	/**
	 * スプリット
	 */
	@SubapplicationScope
	public static final String DISP_SPLIT = "2";

/*----------------------------------------------*/
/* メール内容表示画面メンバ						*/
/*----------------------------------------------*/
	/**
	 * 宛先／差出人アドレス
	 * ※アドレス登録画面・履歴画面等で使用する
	 */
	@SubapplicationScope
	public String mailAddressDisp;

	/**
	 * 送・受信データの判断フラグ
	 * false:受信 true：送信
	 */
	@SubapplicationScope
	public boolean smdFlg;

	/**
	 * メール番号
	 * (一覧画面から受け取る)
	 */
	@SubapplicationScope
	public Integer mdNo;

	/**
	 * メール一覧画面制御項目
	 * 選択されているメールインデックス
	 */
	@SubapplicationScope
	public int selMailDataIndex;

	/**
	 * メール受信番号
	 * (受信履歴画面から受け取る)
	 */
	@SubapplicationScope
	public Integer rmdNo;

	/**
	 * 受信履歴画面制御項目
	 * 選択されているメールインデックス
	 */
	@SubapplicationScope
	public int selRmdHistIndex;

	/**
	 * メール送信番号
	 * (送信履歴画面から受け取る)
	 */
	@SubapplicationScope
	public Integer smdNo;

	/**
	 * 送信履歴画面制御項目
	 * 選択されているメールインデックス
	 */
	@SubapplicationScope
	public int selSmdHistIndex;

	/**
	 * 更新対象メール情報
	 */
	@SubapplicationScope
	public MailDataDto mdDto;

	/**
	 * 表示対象のメール番号
	 */
	@SubapplicationScope
	public Integer mailNo;

	/**
	 * メール一覧画面制御項目
	 * メール一覧件数
	 * ※offset指定なしで全件分
	 */
	@SubapplicationScope
	public int mailDataAllCnt;

	/**
	 * 受信履歴画面制御項目
	 * メール一覧件数
	 * ※offset指定なしで全件分
	 */
	@SubapplicationScope
	public int rmdHistAllCnt;

	/**
	 * 送信履歴画面制御項目
	 * メール一覧件数
	 * ※offset指定なしで全件分
	 */
	@SubapplicationScope
	public int smdHistAllCnt;

/*----------------------------------------------*/
/* メールグループ一覧画面保持項目				*/
/*----------------------------------------------*/
//	/**
//	 * メールグループ一覧画面に遷移する前のページID
//	 * ※メールグループ登録・編集画面、アドレス一覧・顧客追加画面、
//	 * 　テンプレ各画面との間で保持する必要がある。
//	 * 　詳しくは変数の仕様箇所参照
//	 */
//	@SubapplicationScope
//	public String prevMailGrpPageId;

/*----------------------------------------------*/
/* アドレス一覧画面検索条件						*/
/*----------------------------------------------*/
	/**
	 * 顧客名
	 */
	@SubapplicationScope
	public String kyaNameCond01618;

	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	public String kyaMailAddressCond01618;

/*----------------------------------------------*/
/* テンプレデータ検索条件						*/
/* 01609,01620Ifで使用							*/
/*----------------------------------------------*/
	/**
	 * テンプレート名
	 */
	@SubapplicationScope
	public String mptNameCond;

	/**
	 * メールカテゴリNo
	 */
	@SubapplicationScope
	public String mptCatNoCond;

	/**
	 * メールカテゴリNoリスト
	 */
	@SubapplicationScope
	public List<FormListDto> mptCatNoCondItems;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * サイドメニューからの選択により遷移してきたことを判断するフラグ
	 * falseまたはnull:サイドメニューからの遷移
	 * true:サイドメニュー以外からの遷移
	 */
	@SubapplicationScope
	public Boolean prevNoSideMenuFlg;

	/**
	 * 担当営業ユーザ（ログイン者）
	 * ※本コンポーネントはセッションスコープです。
	 * 管理からジョイントメールを開いた場合に使用
	 */
	protected TantouEigyouDto tantouEigyouDto;

	/**
	 * テンプレート挿入時に
	 * 既に入力されている本文を残すかどうかの判断フラグ
	 */
	@SubapplicationScope
	public boolean saveAlreadyInputBody;

	/**
	 * アドレス登録画面に遷移する前のページID
	 * ※テンプレ一覧画面との間で保持する必要がある。
	 * 　詳しくは変数の仕様箇所参照
	 */
	@SubapplicationScope
	public String prevAddPageId;

	/**
	 * テンプレ一覧画面に遷移する前のページID
	 * ※テンプレ登録・詳細画面との間で保持する必要がある。
	 * 　詳しくは変数の仕様箇所参照
	 */
	@SubapplicationScope
	public String prevMtPageId;

	/**
	 * メール送信画面に遷移する前のページID
	 * ※送信画面とテンプレ各画面との間で保持する必要がある。
	 * 　詳しくは変数の仕様箇所参照
	 */
	@SubapplicationScope
	public String prevSendPageId;

	/**
	 * メール送信に失敗した際のエラーメッセージ番号
	 * 24→00,25で使用
	 */
	@SubapplicationScope
	public String mailSendErrorMsgNo;

/*----------------------------------------------*/
/* 送信メール形式制御用変数						*/
/*----------------------------------------------*/
	/**
	 * 書式区分（ラジオボタン）
	 */
	@SubapplicationScope
	@Required(target="doHmma01624")
	public String smdTxtFormat;

	/**
	 * メール画像
	 */
	@PageScope
	@Binding(bindingType=BindingType.MAY)
	public UploadedFile attachFileHtmlImg;

	/**
	 * メール画像ファイル名
	 */
	@SubapplicationScope
	public String attachFileHtmlImgName;

	/**
	 * メール画像アップロードURL
	 */
	@SubapplicationScope
	public String attachFileHtmlImgUrl;

	/**
	 * メール画像アップロード有無
	 */
	@SubapplicationScope
	public boolean attachFileHtmlImgFlg = false;

	/**
	 * メール画像アップロード有無（ロード後ページ内移動用フラグ）
	 */
	@PageScope
	public boolean attachFileHtmlImgFlgOffsetTop = false;

	/**
	 * 一時メール内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String smdBodyText;

	/**
	 * 一時メール内容（書式HTML用）
	 */
	@SubapplicationScope
	public String smdBodyHtml;

	/**
	 * 一時フッター内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String signatureText;

	/**
	 * 一時フッター内容（書式HTML用）
	 */
	@SubapplicationScope
	public String signatureHtml;

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String smdHtmlTempDir;

/*----------------------------------------------*/
/* 一覧-splitterに関する変数					*/
/*----------------------------------------------*/
	/**
	 * 一覧内の選択されている行のインデックス
	 */
	@SubapplicationScope
	public String nowPreviewIdx;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {

		this.session.setAttribute( MAIL_NO_SAVE_01600, null );

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		if( true == this.hansokuUserDto.isGroonyAdminFlg() ) {
			// 不要なメッセージを消去
			// 10/10/04 ootsubo hmmnとの絡みが既にない為、この分岐に入ってくる事はない。
			this.clearMessages();
		} else {
			this.setInfoForLayout();
		}

		return null;
	}

	/**
	 * 一意の添付ファイル名を返す
	 * ※ファイル名が重複した場合は末尾に連番を振る
	 * @param fileName
	 * @return
	 */
	protected String getAttachFileName( final String fileName, final List<String> attachFileNameList )
	throws IOException {

		String extNew = GrFile.getExtention( fileName );
		String noExtNameNew = GrFile.getNoExtencionFileName( fileName );

		Integer max = null;
		for( String oldFileName : attachFileNameList ) {

			String extOld = GrFile.getExtention( oldFileName );
			String noExtNameOld = GrFile.getNoExtencionFileName( oldFileName );

			if( -1 < noExtNameOld.indexOf( noExtNameNew )
					&& extNew.equals( extOld ) ) {

				String numStr =
					noExtNameOld.substring( noExtNameNew.length() );

				if( GrStr.isBlank( numStr ) ) {
					max = 0;
					continue;
				}

				// 末尾の文字が数値以外の場合は、無視する。
				// (マイナスや少数以下も無視)
				if( true == GrStr.isMatchRegularExpression( numStr, "^[0-9]+$" ) ) {

					if( null == max || max < Integer.valueOf( numStr ) ) {
						max = Integer.valueOf( numStr );
					}
				}
			}
		}

		if( null != max ) {
			max++;
			String retName = noExtNameNew + max.toString() + "." + extNew;
			return retName;
		} else {
			return fileName;
		}
	}

	/**
	 * 添付ファイル追加
	 * @param attachFile
	 * @param attachFileNameItems
	 * @param attachFileNameHt
	 * @param attachIdx
	 * @param tempFolderName
	 * @return  List<Object> オブジェクトのリストで各画面のクラス変数にセットする値を返す。
	 * 			(0)．UploadedFile（アップロード添付ファイル）
	 * 			(1)．List<String>（添付ファイル名リスト）
	 * 			(2)．Hashtable<String, Integer>（添付ファイル名ハッシュテーブル）
	 * 			(3)．int（添付ファイルリスト連番）
	 *
	 * @throws IOException
	 */
	public List<Object> doAddAttachFile
	( UploadedFile attachFile, List<String> attachFileNameItems, Hashtable<String, Integer> attachFileNameHt, int attachIdx, final String tempFolderName )
	throws IOException {

		List<Object> ret = new ArrayList<Object>();

		if( null != attachFile ) {

			if( null == attachFileNameItems ) {
				attachFileNameItems = new ArrayList<String>();
			}
			if( ( null == attachFileNameHt || 0 >= attachFileNameHt.size() ) ) {
				attachFileNameHt = new Hashtable<String, Integer>();
			}

			// リストの連番
			attachIdx++;

			// ファイル名
			String fileName = GrFile.cutFileNameByByteLength( GrFile.getFileName( attachFile.getName() ), 50 );
			// 既に同名のファイルがアップロードされている場合は、ファイル名に連番を振る。
			String newName = this.getAttachFileName( fileName, attachFileNameItems );

			// 画面表示用のファイル名リスト
			attachFileNameItems.add( newName );

			// UrlEncode後のファイル名
			String encodedFileName = URLEncoder.encode( newName, "utf-8" );

			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
			attachFileNameHt.put( encodedFileName, attachIdx );

			// 送信メール添付ファイルテンポラリフォルダにファイルをアップロード
			String haUserTmpDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				this.hansokuUserDto.getCompanyCd() +
				File.separator +
				HmConst.USER_FOLDER_NAME +
				File.separator +
				this.hansokuUserDto.getHaUserDataDir() +
				File.separator +
				tempFolderName +
				File.separator +
				attachIdx;
			uploadAttachFileTmp( haUserTmpDir, attachFile, encodedFileName );

			// ファイル名が変更されている場合は物理ファイルリネイム
			if( false == fileName.equals( newName ) ) {
				this.renameAttachFile( fileName, newName, haUserTmpDir );
			}
		}

		attachFile = null;

		ret.add( attachFile );
		ret.add( attachFileNameItems );
		ret.add( attachFileNameHt );
		ret.add( attachIdx );
		return ret;

	}

	/**
	 * 添付ファイルアップロード
	 */
	protected void uploadAttachFileTmp
	( final String haUserTmpDir, final UploadedFile attachFile, final String encodedFileName ) throws IOException {
		// 子クラスで実装
	}

	/**
	 * ファイル名リネーム
	 * @param srcFileName
	 * @param destFileName
	 */
	private void renameAttachFile( final String srcFileName, final String destFileName, final String filePath )
	throws IOException {

			GrFile.moveFile( filePath + File.separator + srcFileName, filePath + File.separator + destFileName );
	}

	/**
	 * 返信先情報取得
	 * @return
	 * @throws FileNotFoundException
	 * @throws IOException
	 * @throws MessagingException
	 */
	protected String getReplyToInfo( final Integer mpaNo, final Integer mpfNo, final String storageFolderName, final Integer mailNo ) {

		String ret = null;

		try {

			String headFilePath =
	    		this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) +
	    		File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				this.hansokuUserDto.getCompanyCd() +
				File.separator +
				HmConst.MAIL_FOLDER_NAME +
				File.separator +
				mpaNo +
				File.separator +
				mpfNo +
				File.separator +
				storageFolderName +
	    		File.separator +
	    		mailNo +
	    		File.separator +
	    		"header_" + mailNo + ".txt";

			if( true == GrFile.isExistFile( headFilePath ) ) {
				FileInputStream is = new FileInputStream( headFilePath );
				MimeMessage message = new MimeMessage( null, is );
			   	// 返信先情報
			   	InternetAddress addrReplyTo = null;
			   	String replyToAdd = null;
			   	String replyToName = null;

			   	try {

			   		try {
			   			addrReplyTo = (InternetAddress)message.getReplyTo()[0];
			   			replyToAdd = addrReplyTo.getAddress().replace( "\"", "" );
			   		} catch( Exception e ) {

			   		}

			   		String[] reply = message.getHeader( "Reply-To" );
			   		if( 0 <= reply[0].toLowerCase().indexOf( "=?iso-2022-jp?b?" ) ) {

			   			if( true == GrStr.isBlank( replyToAdd ) ) {
			   				replyToAdd = MailUtility.getAddressFromHeader( reply[0] );
				   		}
			   			replyToName =  GrStr.convForSomeEncode( MailUtility.jisToXWindowsIso2022Jp( reply[0] ) );
			   		} else {
			   			if( false == GrStr.isBlank( addrReplyTo.getPersonal() ) ) {
			   				replyToName = GrStr.convForSomeEncode( addrReplyTo.getPersonal() );
			   			} else if( false == GrStr.isBlank( replyToAdd ) ) {
			   				replyToName = replyToAdd;
			   			}
			   		}
			   	} catch( Exception e ) {
			   	}
			   	if( false == GrStr.isBlank( replyToName ) && false == GrStr.isBlank( replyToAdd ) ) {
			   		if( false == replyToName.equals( replyToAdd ) ) {
			   			ret = replyToName + "<" + replyToAdd + ">;";
			   		} else {
			   			ret = replyToAdd + ";";
			   		}
			   	} else if( true == GrStr.isBlank( replyToName ) && false == GrStr.isBlank( replyToAdd ) ) {
			   		ret = replyToAdd + ";";
			   	} else {
			   		ret = null;
			   	}
			}
		} catch( Exception e ) {

		}

		return ret;
	}

	/**
	 * 返信・転送時のhtml画像のコピー
	 *
	 */
	protected void copyReFwMailHtmlImg( final String storageFolderName, final Integer mdNo ) throws IOException {

		// html画像がある場合はtempフォルダにコピーする。
		if( true == GrStr.isBlank( this.smdHtmlTempDir ) ) {
			this.smdHtmlTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
		}

		String srcDir =
			this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator +
			this.selMpaNo +
			File.separator +
			this.selMpfNo +
			File.separator +
			storageFolderName +
			File.separator +
			mdNo +
			File.separator +
			HmConst.MAIL_HTML_IMG_FOLDER_NAME;

		String destDir =
			this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator +
			HmConst.TEMP_FOLDER_NAME +
			File.separator +
			this.smdHtmlTempDir +
			File.separator +
			HmConst.MAIL_HTML_IMG_FOLDER_NAME;

		// フォルダ移動
		GrFile.copyDirectory( srcDir, destDir );
	}

	/**
	 * 返信・転送時のhtml内の画像パスを書き換える。
	 *
	 */
	protected String editReFwMailHtmlImgPath( final String bodyHtml ) {

		StringBuilder sb = new StringBuilder();

		String[] imgStrs = bodyHtml.split( "<img" );
		int cnt = 0;
		for( String temp : imgStrs ) {

			// html末尾の余分なコードを消去する。
			int idx = temp.toLowerCase().indexOf( "</html>" );
			if( 0 <= idx ) {
				temp = temp.substring( 0, idx + 7 );
			}

			if( 0 <= temp.indexOf( "id=\"attachFileHtmlImgUrl\"" ) ) {
				sb.append( "<img" + temp.replaceAll(
						"dataPath=company/.*/mailhtmlimg",
						"dataPath=company/" + this.hansokuUserDto.getCompanyCd() + "/mail/temp/" + this.smdHtmlTempDir + "/mailhtmlimg" ) );
			} else {
				if( cnt == 0 ) {
					sb.append( temp );
				} else {
					sb.append( "<img" + temp );
				}
			}

			cnt++;
		}

		return sb.toString();
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * アプリ選択イベント
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="pageLimit01600,prevNoSideMenuFlg,selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx")
	public Class doSelMpa() throws IOException, MessagingException {

		// リスト版一覧での参照履歴消去
		this.session.setAttribute( LIST_SELECT_IDX_01600, null );
		this.session.setAttribute( LIST_SELECT_IDX_01604, null );
		this.session.setAttribute( LIST_SELECT_IDX_01605, null );

		// 10/04/20 ootsubo アカウントの選択操作方法変更につき修正。
		if( null != this.selListMpaNoItems && 0 < this.selListMpaNoItems.size() ) {
			MailProAppDto mailProAppDto = this.selListMpaNoItems.get( this.selListMpaNoIndex );
			this.selListMpaNo = mailProAppDto.getMpaNo().toString();
		} else {
			this.selListMpaNo = null;
		}
//		this.selMpaNo = this.selListMpaNo == null ? null : Integer.valueOf( this.selListMpaNo );

		// アプリ選択時、先頭のフォルダを表示するため、フォルダ選択インデックスを初期化
		this.selMpfRowIdx = 0;
		this.selMpfColIdx = 0;

		// split画面 選択メールインデックス初期化
		this.nowPreviewIdx = "0";

		return Hmma01600Page.class;
	}

	/**
	 * フォルダ選択イベント
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"mpsNo,haUserId," +
				"pageLimit01600,searchOpendFlg,prevNoSideMenuFlg," +
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doSelMpf() throws IOException, MessagingException {

		// リスト版一覧での参照履歴消去
		this.session.setAttribute( LIST_SELECT_IDX_01600, null );
		this.session.setAttribute( LIST_SELECT_IDX_01604, null );
		this.session.setAttribute( LIST_SELECT_IDX_01605, null );

		if( null != this.mpfRowItems
				&& null != this.mpfRowItems.get( this.mpfRowIndex ) ) {

			MailProFolderRowDto mpfRowDto =
				this.mpfRowItems.get( this.mpfRowIndex );

			if( null != mpfRowDto.getMpfColItems()
					&& null != mpfRowDto.getMpfColItems().get( this.mpfColIndex ) ) {

				this.selMpfRowIdx = this.mpfRowIndex;
				this.selMpfColIdx = this.mpfColIndex;
			}
		}

		this.selListMpaNo = this.selMpaNo.toString();

		// split画面 選択メールインデックス初期化
		this.nowPreviewIdx = "0";

		return Hmma01600Page.class;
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
//				"prevAddPageId,prevMtPageId,prevMailGrpPageId,prevSendPageId," +			// 遷移前の画面のさらに一つ前の画面ID
				"prevAddPageId,prevMtPageId,prevSendPageId," +			// 遷移前の画面のさらに一つ前の画面ID
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doHmma01625() throws Exception, IOException, MessagingException {

		this.selMpfNo = this.hmMailProFolderLogic.selectYetSendMpfNo( this.getHansokuUserDto().getCompanyCd(), this.selMpaNo );
		this.selMpfName = HmConst.MP_STD_FOLDER_YET_SEND;

		if( null != this.mpfRowItems ) {
			int rowIdx = 0;
			int colIdx = 0;
			boolean find = false;
			for( MailProFolderRowDto mailProFolderRowDto : mpfRowItems ) {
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

		// split画面 選択メールインデックス初期化
		this.nowPreviewIdx = "0";

		return Hmma01625Page.class;
	}

	/**
	 * テンプレート一覧画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// 一覧画面検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
//				"pageNum01605,pageLimit01605,sortType01605," +					// 受信履歴のページ情報
//				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
//				"pageNum01609,pageLimit01609,sortType01609," +					// テンプレ一覧のページ情報
//				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
//				"mdNo,selMailDataIndex,mailDataAllCnt," +
//				"rmdNo,selRmdHistIndex,rmdHistAllCnt," +
//				"smdNo,selSmdHistIndex,smdHistAllCnt," +
//				"prevAddPageId,prevMtPageId,prevMailGrpPageId,prevSendPageId," +	// 遷移前の画面のさらに一つ前の画面ID
				"prevAddPageId,prevMtPageId,prevSendPageId," +	// 遷移前の画面のさらに一つ前の画面ID
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"mptNameCond,mptCatNoCond,mptCatNoCondItems")
	public Class doHmma01609() throws Exception, IOException, MessagingException {

		return Hmma01609Page.class;
	}

	/**
	 * メールグループ一覧画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// 一覧画面検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
//				"pageNum01605,pageLimit01605,sortType01605," +					// 受信履歴のページ情報
//				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
//				"pageNum01609,pageLimit01609,sortType01609," +					// テンプレ一覧のページ情報
//				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
//				"mdNo,selMailDataIndex,mailDataAllCnt," +
//				"rmdNo,selRmdHistIndex,rmdHistAllCnt," +
//				"smdNo,selSmdHistIndex,smdHistAllCnt," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doHmma01615() throws Exception, IOException, MessagingException {

		return Hmma01615Page.class;
	}

	/**
	 * 戻り先ページのクラスを返す
	 * @param prevPageId
	 * @return
	 */
	protected Class getPrevPageClass( final String prevPageId ) {

		if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01600_VIEWID ) ) {
			return Hmma01600Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01602_VIEWID ) ) {
			return Hmma01602Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01603_VIEWID ) ) {
			return Hmma01603Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01604_VIEWID ) ) {
			return Hmma01604Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01605_VIEWID ) ) {
			return Hmma01605Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01606_VIEWID ) ) {
			return Hmma01606Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01607_VIEWID ) ) {
			return Hmma01607Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01608_VIEWID ) ) {
			return Hmma01608Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01609_VIEWID ) ) {
			return Hmma01609Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01610_VIEWID ) ) {
			return Hmma01610Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01611_VIEWID ) ) {
			return Hmma01611Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01612_VIEWID ) ) {
			return Hmma01612Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01615_VIEWID ) ) {
			return Hmma01615Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01618_VIEWID ) ) {
			return Hmma01618Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01624_VIEWID ) ) {
			return Hmma01624Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01625_VIEWID ) ) {
			return Hmma01625Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01627_VIEWID ) ) {
			return Hmma01627Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01628_VIEWID ) ) {
			return Hmma01628Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01630_VIEWID ) ) {
			return Hmma01630Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01631_VIEWID ) ) {
			return Hmma01631Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01632_VIEWID ) ) {
			return Hmma01632Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01634_VIEWID ) ) {
			return Hmma01634Page.class;
		} else if( true == GrFile.getFnameFromUrl( prevPageId ).equals( HMMA01635_VIEWID ) ) {
			return Hmma01635Page.class;
		} else {
			return Hmma01600Page.class;
		}
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * フォルダ一覧のボタン 活性・不活性化
	 * @return
	 */
	public boolean getDoSelMpfDisabled() {

		return false;
	}

	// 09/07/01 ootsubo レイアウト変更に伴う改修
	// 10/04/20 ootsubo レイアウト変更に伴う改修
	/**
	 * アプリクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpaLinksOnclick() {

		// 子クラスで実装
		return 	"";
	}

	/**
	 * フォルダクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpfLinksOnclick() {

		// 子クラスで実装
		return 	"";
	}

	/**
	 * フォルダ名
	 * @return
	 */
	public String getMpfNameClass() {

		if( null != this.mpfRowItems
				&& null != this.mpfRowItems.get( this.mpfRowIndex ) ) {

			MailProFolderRowDto mpfRowDto =
				this.mpfRowItems.get( this.mpfRowIndex );

			if( null != mpfRowDto.getMpfColItems()
					&& null != mpfRowDto.getMpfColItems().get( this.mpfColIndex ) ) {

				MailProFolderDto mpfColDto =
					mpfRowDto.getMpfColItems().get( this.mpfColIndex );

				if( mpfColDto.getMpaNo().equals( this.selMpaNo )
						&& mpfColDto.getMpfNo().equals( this.selMpfNo ) ) {
					return mpfColDto.getNotReadedCnt() > 0 ? "lnkBtnSelNoReaded" : "lnkBtnSel";
				} else {
					return mpfColDto.getNotReadedCnt() > 0 ? "lnkBtnNoReaded" : "lnkBtn";
				}
			}
		}

		return "lnkBtn";
	}

	/**
	 * フォルダclass src
	 * @return
	 */
	public String getmpfIconClass() {

		if( null != this.mpfRowItems
				&& null != this.mpfRowItems.get( this.mpfRowIndex ) ) {

			MailProFolderRowDto mpfRowDto =
				this.mpfRowItems.get( this.mpfRowIndex );

			if( null != mpfRowDto.getMpfColItems()
					&& null != mpfRowDto.getMpfColItems().get( this.mpfColIndex ) ) {

				MailProFolderDto mpfColDto =
					mpfRowDto.getMpfColItems().get( this.mpfColIndex );

				if( true == HmConst.MP_STD_FOLDER_BOX.equals( mpfColDto.getMpfName() ) ) {
					if( this.mpfRowIndex == this.selMpfRowIdx
							&& this.mpfColIndex == this.selMpfColIdx ) {
						return "rbox_open";
					}
					return "rbox";
				} else {
					if( this.mpfRowIndex == this.selMpfRowIdx
							&& this.mpfColIndex == this.selMpfColIdx ) {
						return "mbox_open";
					}
				}

			}
		}

		return "mbox";
	}

	/**
	 * 未読メール数表示・非表示
	 * @return
	 */
	public String getnoReadCntDispStyle() {

		if( null != this.mpfRowItems
				&& null != this.mpfRowItems.get( this.mpfRowIndex ) ) {

			MailProFolderRowDto mpfRowDto =
				this.mpfRowItems.get( this.mpfRowIndex );

			if( null != mpfRowDto.getMpfColItems()
					&& null != mpfRowDto.getMpfColItems().get( this.mpfColIndex ) ) {

				MailProFolderDto mpfColDto =
					mpfRowDto.getMpfColItems().get( this.mpfColIndex );

				return mpfColDto.getNotReadedCnt() > 0 ? "display:inline;" : "display:none;";
			}
		}

		return "display:none;";
	}

	/**
	 * アカウント表示セル class
	 * @return
	 */
	public String getMpaCellClass() {

		try {

			if( null != this.selListMpaNoItems
					&& null != this.selListMpaNoItems.get( this.selListMpaNoIndex ) ) {

				MailProAppDto mailProAppDto =
					this.selListMpaNoItems.get( this.selListMpaNoIndex );

				if( true == this.selMpaNo.equals( mailProAppDto.getMpaNo() ) ) {
					return "stay";
				} else {
					return "off";
				}

			} else {
				return "off";
			}
		} catch( Exception e ) {
			return "off";
		}
	}


/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		if( true == this.hansokuUserDto.isGroonyAdminFlg() ) {
			return HmConst.HMMN_LAYOUT_HTML;
		} else {
			return HmConst.HMMA_LAYOUT_HTML;
		}
	}

	/**
	 * ログイン者が管理権限を持つかどうか判断
	 * @return
	 */
	public boolean isAdminFlg() {

		if( true == HmConst.USER_ROLE_ADMIN.equals( this.hansokuUserDto.getRoleKbn() ) ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * @return tantouEigyouDto
	 */
	public TantouEigyouDto getTantouEigyouDto() {
		return tantouEigyouDto;
	}

	/**
	 * @param tantouEigyouDto 設定する tantouEigyouDto
	 */
	public void setTantouEigyouDto(TantouEigyouDto tantouEigyouDto) {
		this.tantouEigyouDto = tantouEigyouDto;
	}
}
