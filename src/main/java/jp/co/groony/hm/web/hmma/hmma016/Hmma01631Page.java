/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;
import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ジョイントメールフォルダの設定画面
 * @author ootsubo
 *
 */
public class Hmma01631Page extends Hmma016Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01631Logic hmma01631Logic;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * フォルダリストのインデックス
	 */
	public int mpfIndex;

	/**
	 * フォルダリスト(全部)
	 */
	@SubapplicationScope
	public List<MailProFolderDto> mpfItems;

	/**
	 * 現在選択しているフォルダリスト内のインデックス
	 */
	@PageScope
	public Integer selectedIdx;

	/**
	 * 入力欄の表示文言
	 */
	@PageScope
	public String inputFormTitle;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * フォルダ名称
	 */
	@SubapplicationScope
	public String mpfName;

	/**
	 * フォルダ名称(入力値)
	 */
	@PageScope
	@Required(target="doAddInsert")
	@Length(maximum=30, target="doAddInsert")
	public String mpfNameInput;

	/**
	 * 並び順
	 */
	@PageScope
	@NumberLength(integralMax=4, target="doSetDispOrder")
	public Integer mpfDispOrder;

	/**
	 * 並び順(入力値)
	 */
	@PageScope
	@NumberLength(integralMax=4, target="doAddInsert")
	public Integer mpfDispOrderInput;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 入力項目欄表示フラグ
	 */
	@PageScope
	public boolean dispInputObjFlg;

	/**
	 * 追加・更新ボタンラベルフラグ
	 */
	@PageScope
	public boolean insDataInputFlg;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// フォルダリストを取得
		this.mpfItems = this.getMpfList();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		super.prerender();

		return null;
	}

	/**
	 * ジョイントメール設定画面からフォルダリストを受け取る
	 * （表示する行単位で保持されているフォルダのDTOを一つのリストにまとめる）
	 * @return
	 */
	private List<MailProFolderDto> getMpfList() {

		return this.hmma01631Logic.getMpfList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo, false );
	}

	/**
	 * 編集
	 * @return
	 */
	public Class doEdit() {

		if( null != this.mpfItems.get( this.mpfIndex ) ) {

			MailProFolderDto mpfDto =
				this.mpfItems.get( this.mpfIndex );

			// 入力欄に、選択されたフォルダの情報設定
			this.mpfNameInput = mpfDto.getMpfName();
			this.mpfDispOrderInput = mpfDto.getMpfDispOrder();

			this.inputFormTitle = "編集：" + mpfDto.getMpfName();
		}

		this.selectedIdx = this.mpfIndex;

		this.dispInputObjFlg = true;
		this.insDataInputFlg = false;

		return null;
	}

	/**
	 * 削除
	 * @return
	 */
	public Class doDelete() {

		Integer targetMpfNo = null;

		if( null != this.mpfItems.get( this.mpfIndex ) ) {

			MailProFolderDto mpfDto =
				this.mpfItems.get( this.mpfIndex );

			targetMpfNo = mpfDto.getMpfNo();

			// 既にDBにレコードが存在する情報は削除対象リストに追加する
			if( false == mpfDto.isNewFlg() ) {

				// 既に振分け規則に割り当てられている状態は削除できない
				this.hmma01631Logic.validateDelete( mpfDto.getCompanyCd(), mpfDto.getMpfNo() );

				// 削除
				this.hmma01631Logic.deleteMpf( mpfDto );
			}

			this.mpfItems.remove( this.mpfIndex );
		}

		// 入力情報を初期化
		this.selectedIdx = null;
		this.mpfNameInput = null;
		this.mpfDispOrderInput = null;

		// 削除後のメッセージ表示
		Object obj[] = {1};
		FacesMessageUtil.addInfoMessage( "Iapp0001", obj );

		// メールフォルダ一覧(サイドメニュー)取得
		this.mpfRowItems =
			this.hmma01631Logic.getMpfRowList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );

		// 選択されていたフォルダが削除された場合は、
		// 表示順序が先頭のフォルダに移動する。
		if( true == this.selMpfNo.equals( targetMpfNo ) ) {
			if( null != this.mpfRowItems && 0 < this.mpfRowItems.size() ) {
				if( null != this.mpfRowItems.get(0).getMpfColItems()
						&& 0 < this.mpfRowItems.get(0).getMpfColItems().size() ) {
					this.selMpfNo = this.mpfRowItems.get(0).getMpfColItems().get(0).getMpfNo();
					this.selMpfName = this.mpfRowItems.get(0).getMpfColItems().get(0).getMpfName();
					this.selMpfRowIdx = 0;
					this.selMpfColIdx = 0;
				}
			}
		}

		return null;
	}

	/**
	 * 登録
	 * @return
	 */
	public Class doAddInsert() throws IOException {

		// 入力値チェック
		this.hmma01631Logic.validateInputData(
				this.mpfItems,
				this.mpfNameInput,
				this.mpfDispOrderInput,
				this.selectedIdx );

		MailProFolderDto mpfDto = new MailProFolderDto();

		// 新たに追加されたフォルダの場合
		if( null == this.selectedIdx ) {

			mpfDto.setCompanyCd( this.hansokuUserDto.getCompanyCd() );
			mpfDto.setMpaNo( this.selMpaNo );
			mpfDto.setMpfName( this.mpfNameInput );
			mpfDto.setMpfDispOrder( this.mpfDispOrderInput );
			mpfDto.setMpfStdFlg( false );
			mpfDto.setNewFlg( true );
			mpfDto.setMpfStorageRecvName( HmConst.RECV_MAIL_FOLDER_NAME );
			mpfDto.setMpfStorageRecvCnt( 0 );
			mpfDto.setMpfStorageSendName( HmConst.SEND_MAIL_FOLDER_NAME );
			mpfDto.setMpfStorageSendCnt( 0 );
			mpfDto.setRegUser( this.hansokuUserDto.getHaUserId() );
			mpfDto.setRegDate( GrDate.getSysTimestamp() );
			mpfDto.setUpdUser( this.hansokuUserDto.getHaUserId() );
			mpfDto.setTimestamp( GrDate.getSysTimestamp() );

			this.mpfItems.add( mpfDto );

			this.hmma01631Logic.insertMpf( mpfDto );

			// 設定後のメッセージ表示
			Object[] args = { "フォルダ情報" };
			FacesMessageUtil.addInfoMessage( "Iapp1205", args );

		// 既存のフォルダを編集した場合
		} else {

			if(  null == this.mpfItems.get( this.selectedIdx ) ) {
				this.selectedIdx = null;
				this.mpfNameInput = null;
				this.mpfDispOrderInput = null;
				return null;
			}

			mpfDto = this.mpfItems.get( this.selectedIdx );
			mpfDto.setMpfName( this.mpfNameInput );
			mpfDto.setMpfDispOrder( this.mpfDispOrderInput );
			mpfDto.setUpdUser( this.hansokuUserDto.getHaUserId() );
			this.hmma01631Logic.updateMpf( mpfDto );

			// 設定後のメッセージ表示
			Object[] args = { "フォルダ情報" };
			FacesMessageUtil.addInfoMessage( "Iapp1206", args );
		}

		this.selectedIdx = null;
		this.mpfNameInput = null;
		this.mpfDispOrderInput = null;

		this.dispInputObjFlg = false;

		// フォルダリストを取得
		this.mpfItems = this.getMpfList();

		// メールフォルダ一覧(サイドメニュー)取得
		this.mpfRowItems =
			this.hmma01631Logic.getMpfRowList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );

		return null;
	}

	/**
	 * 表示順序設定
	 * @return
	 */
	public Class doSetDispOrder() {

		this.hmma01631Logic.updateMpfList( this.mpfItems, this.hansokuUserDto.getHaUserId() );

		// 設定後のメッセージ表示
		FacesMessageUtil.addInfoMessage( "Iapp1202" );

		// フォルダリストを取得
		this.mpfItems = this.getMpfList();

		// メールフォルダ一覧(サイドメニュー)取得
		this.mpfRowItems =
			this.hmma01631Logic.getMpfRowList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );

		return null;
	}

	/**
	 * 戻るボタン
	 * @return
	 */
	public Class doBack() {

		this.mpfItems = null;

		return Hmma01600Page.class;
	}

	/**
	 * 新規作成ボタン押下
	 * @return
	 */
	public Class doAddNew() {

		this.dispInputObjFlg = true;
		this.insDataInputFlg = true;

		this.inputFormTitle = "新規登録";
		this.selectedIdx = null;
		this.mpfNameInput = null;
		this.mpfDispOrderInput = null;

		return null;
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
			this.hmma01631Logic.getMpfRowList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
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

			} else {
				return false;
			}
		} else {
			return false;
		}

		return true;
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
			this.getMpAppFolderData();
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
			this.getMpAppFolderData();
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
			this.getMpAppFolderData();
		}

		return Hmma01632Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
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
						return 	"selectMpf('hmma01631Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
					}

				} else {
					return 	"selectMpf('hmma01631Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
				}
			}
		}

		return 	"selectMpf('hmma01631Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getMpfrowStyleClass() {
		return ( this.mpfIndex + 1 ) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 編集ボタンの活性・不活性
	 * @return
	 */
	public boolean getdoEditDisabled() {

		// 基本フォルダの場合のみ編集不可
		if( null != this.mpfItems
				&& 0 < this.mpfItems.size()
				&& null != this.mpfItems.get( this.mpfIndex ) ) {

			MailProFolderDto mpfDto =
				this.mpfItems.get( this.mpfIndex );

			if( true == mpfDto.isMpfStdFlg() ) {

				return true;
			}
		}

		return false;
	}

	/**
	 * 削除ボタンの活性・不活性
	 * @return
	 */
	public boolean getdoDeleteDisabled() {

		// 基本フォルダの場合のみ削除不可
		if( null != this.mpfItems
				&& 0 < this.mpfItems.size()
				&& null != this.mpfItems.get( this.mpfIndex ) ) {

			MailProFolderDto mpfDto =
				this.mpfItems.get( this.mpfIndex );

			if( true == mpfDto.isMpfStdFlg() ) {

				return true;
			}
		}

		return false;
	}

	/**
	 * 追加・更新ボタンラベル切り替え
	 * @return
	 */
	public String getDoAddInsertValue() {

		if( true == this.dispInputObjFlg ) {

			if( true == this.insDataInputFlg ) {

				return "追加する";
			} else {

				return "更新する";
			}
		}

		return "追加する";
	}

	/**
	 * アプリクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpaLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01631Form:selListMpaNoItems:" + this.selListMpaNoIndex + ":doSelMpa');";
	}

	/**
	 * [編集]オンクリックイベント
	 * @return
	 */
	public String getDoEditLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01631Form:mpfItems:" + this.mpfIndex + ":doEdit');";
	}

	/**
	 * [削除]オンクリックイベント
	 * @return
	 */
	public String getDoDeleteLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01631Form:mpfItems:" + this.mpfIndex + ":doDelete');";
	}

	/**
	 * [編集する]ボタン表示・非表示
	 * @return
	 */
	public String getDoEditLinksStyle() {

		if( null != this.mpfItems && this.mpfIndex < this.mpfItems.size() ) {
			MailProFolderDto mpfDto = this.mpfItems.get( this.mpfIndex );

			if( true == mpfDto.isMpfStdFlg() ) {
				return "display:none;";
			}
		}

		return "display:inline";
	}

	/**
	 * [削除する]ボタン表示・非表示
	 * @return
	 */
	public String getDoDeleteLinksStyle() {

		if( null != this.mpfItems && this.mpfIndex < this.mpfItems.size() ) {
			MailProFolderDto mpfDto = this.mpfItems.get( this.mpfIndex );

			if( true == mpfDto.isMpfStdFlg() ) {
				return "display:none;";
			}
		}

		return "display:inline";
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
