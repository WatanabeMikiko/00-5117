/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;
import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.dto.MailProStatDto;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ジョイントメール状況の設定画面
 * @author ootsubo
 *
 */
public class Hmma01630Page extends Hmma016Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01630Logic hmma01630Logic;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 状況リストのインデックス
	 */
	public int mpsIndex;

	/**
	 * 状況リスト(全部)
	 */
	@SubapplicationScope
	public List<MailProStatDto> mpsItems;

	/**
	 * 現在選択している状況リスト内のインデックス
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
	 * 状況名称
	 */
	@SubapplicationScope
	public String mpsName;

	/**
	 * 状況名称(入力値)
	 */
	@PageScope
	@Required(target="doAddInsert")
	@Length(maximum=100, target="doAddInsert")
	public String mpsNameInput;

	/**
	 * カラー区分
	 */
	@PageScope
	@Required(target="doAddInsert")
	public String mpsColor;

	/**
	 * カラーリスト
	 */
	@PageScope
	public List<FormListDto> mpsColorItems;

	/**
	 * 並び順
	 */
	@PageScope
	@NumberLength(integralMax=4, target="doSetDispOrder")
	public Integer mpsDispOrder;

	/**
	 * 並び順(入力値)
	 */
	@PageScope
	@NumberLength(integralMax=4, target="doAddInsert")
	public Integer mpsDispOrderInput;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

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
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 状況リストを取得
		this.mpsItems = this.getMpsList();

		// カラーリストを取得
		this.mpsColorItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MPS_COLOR );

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
	 * 状況一覧取得
	 * @return
	 */
	private List<MailProStatDto> getMpsList() {

		return this.hmma01630Logic.getMpsList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
	}

	/**
	 * 編集
	 * @return
	 */
	public Class doEdit() {

		if( null != this.mpsItems.get( this.mpsIndex ) ) {

			MailProStatDto mpsDto =
				this.mpsItems.get( this.mpsIndex );

			// 入力欄に、選択された状況の情報設定
			this.mpsNameInput = mpsDto.getMpsName();
			this.mpsColor = mpsDto.getMpsColor();
			this.mpsDispOrderInput = mpsDto.getMpsDispOrder();

			this.inputFormTitle = "編集：" + mpsDto.getMpsName();
		}

		this.selectedIdx = this.mpsIndex;

		this.dispInputObjFlg = true;
		this.insDataInputFlg = false;

		return null;
	}

	/**
	 * 削除
	 * @return
	 */
	public Class doDelete() {

		if( null != this.mpsItems.get( this.mpsIndex ) ) {

			MailProStatDto mpsDto =
				this.mpsItems.get( this.mpsIndex );

			// 既にDBにレコードが存在する情報は削除対象リストに追加する
			if( false == mpsDto.isNewFlg() ) {

				// 既にメール受信データに割り当てられている状態は削除できない
				this.hmma01630Logic.validateDelete( mpsDto.getCompanyCd(), mpsDto.getMpsNo() );

				// 削除
				this.hmma01630Logic.deleteMps( mpsDto );
			}

			this.mpsItems.remove( this.mpsIndex );
		}

		// 入力情報を初期化
		this.selectedIdx = null;
		this.mpsNameInput = null;
		this.mpsColor = null;
		this.mpsDispOrderInput = null;

		// 削除後のメッセージ表示
		Object obj[] = {1};
		FacesMessageUtil.addInfoMessage( "Iapp0001", obj );

		return null;
	}

	/**
	 * 追加
	 * @return
	 */
	public Class doAddInsert() {

		// 入力値チェック
		this.hmma01630Logic.validateInputData(
				this.mpsItems,
				this.mpsNameInput,
				this.mpsDispOrderInput,
				this.selectedIdx );

		MailProStatDto mpsDto = new MailProStatDto();

		// 新たに追加された状況の場合
		if( null == this.selectedIdx ) {

			mpsDto.setMpsName( this.mpsNameInput );
			mpsDto.setMpsColor( this.mpsColor );
			mpsDto.setMpsDispOrder( this.mpsDispOrderInput );
			mpsDto.setMpsStdFlg( false );
			mpsDto.setNewFlg( true );
			mpsDto.setCompanyCd( this.hansokuUserDto.getCompanyCd() );
			mpsDto.setMpaNo( this.selMpaNo );
			mpsDto.setRegUser( this.hansokuUserDto.getHaUserId() );
			mpsDto.setRegDate( GrDate.getSysTimestamp() );
			mpsDto.setUpdUser( this.hansokuUserDto.getHaUserId() );
			mpsDto.setTimestamp( GrDate.getSysTimestamp() );
			this.mpsItems.add( mpsDto );
			this.hmma01630Logic.insertMps( mpsDto );

			// 設定後のメッセージ表示
			Object[] args = { "状況" };
			FacesMessageUtil.addInfoMessage( "Iapp1205", args );

		// 既存の状況を編集した場合
		} else {

			if( null == this.mpsItems.get( this.selectedIdx ) ) {
				this.selectedIdx = null;
				this.mpsNameInput = null;
				this.mpsColor = null;
				this.mpsDispOrderInput = null;
				return null;
			}

			mpsDto = this.mpsItems.get( this.selectedIdx );
			mpsDto.setMpsName( this.mpsNameInput );
			mpsDto.setMpsColor( this.mpsColor );
			mpsDto.setMpsDispOrder( this.mpsDispOrderInput );
			mpsDto.setUpdUser( this.hansokuUserDto.getHaUserId() );
			this.hmma01630Logic.updateMps( mpsDto );

			// 設定後のメッセージ表示
			Object[] args = { "状況" };
			FacesMessageUtil.addInfoMessage( "Iapp1206", args );
		}

		this.selectedIdx = null;
		this.mpsNameInput = null;
		this.mpsColor = null;
		this.mpsDispOrderInput = null;

		this.dispInputObjFlg = false;

		// 状況リストを取得
		this.mpsItems = this.getMpsList();

		return null;
	}

	/**
	 * 表示順序設定
	 * @return
	 */
	public Class doSetDispOrder() {

		this.hmma01630Logic.updateMpsList( this.mpsItems, this.hansokuUserDto.getHaUserId() );

		// 設定後のメッセージ表示
		FacesMessageUtil.addInfoMessage( "Iapp1202" );

		// 状況リストを取得
		this.mpsItems = this.getMpsList();

		return null;
	}

	/**
	 * 戻るボタン
	 * @return
	 */
	public Class doBack() {

		this.mpsItems = null;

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
		this.mpsNameInput = null;
		this.mpsColor = null;
		this.mpsDispOrderInput = null;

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
			this.hmma01630Logic.getMpfRowList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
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
						return 	"selectMpf('hmma01630Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
					}

				} else {
					return 	"selectMpf('hmma01630Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
				}
			}
		}

		return 	"selectMpf('hmma01630Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getMpsrowStyleClass() {
		return ( this.mpsIndex + 1 ) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 編集ボタンの活性・不活性
	 * @return
	 */
	public boolean getdoEditDisabled() {

		// 基本状況の場合のみ編集不可
		if( null != this.mpsItems
				&& 0 < this.mpsItems.size()
				&& null != this.mpsItems.get( this.mpsIndex ) ) {

			MailProStatDto mpsDto =
				this.mpsItems.get( this.mpsIndex );

			if( true == mpsDto.isMpsStdFlg() ) {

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

		// 基本状況の場合のみ削除不可
		if( null != this.mpsItems
				&& 0 < this.mpsItems.size()
				&& null != this.mpsItems.get( this.mpsIndex ) ) {

			MailProStatDto mpsDto =
				this.mpsItems.get( this.mpsIndex );

			if( true == mpsDto.isMpsStdFlg() ) {

				return true;
			}
		}

		return false;
	}

	/**
	 * 『状態』表示カラー設定
	 * @return
	 */
	public String getMpsColorSampleStyleClass() {

		if( null != this.mpsItems
				&& 0 < this.mpsItems.size()
				&& null != this.mpsItems.get( this.mpsIndex ) ) {

			MailProStatDto mpsDto =
				this.mpsItems.get( this.mpsIndex );

			if( true == HmConst.MPS_COLOR_BLACK.equals( mpsDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_BLACK;
			} else if( true == HmConst.MPS_COLOR_RED.equals( mpsDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_RED;
			} else if( true == HmConst.MPS_COLOR_BLUE.equals( mpsDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_BLUE;
			} else if( true == HmConst.MPS_COLOR_GREEN.equals( mpsDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_GREEN;
			} else if( true == HmConst.MPS_COLOR_ORANGE.equals( mpsDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_ORANGE;
			} else if( true == HmConst.MPS_COLOR_YELLOW.equals( mpsDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_YELLOW;
			} else if( true == HmConst.MPS_COLOR_GRAY.equals( mpsDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_GRAY;
			} else if( true == HmConst.MPS_COLOR_BROWN.equals( mpsDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_BROWN;
			}
		}

		// デフォルトは黒
		return HmConst.MPS_STYLE_BLACK;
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

		return 	"linkSubmit('includeChildBody:hmma01630Form:selListMpaNoItems:" + this.selListMpaNoIndex + ":doSelMpa');";
	}

	/**
	 * [編集]オンクリックイベント
	 * @return
	 */
	public String getDoEditLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01630Form:mpsItems:" + this.mpsIndex + ":doEdit');";
	}

	/**
	 * [削除]オンクリックイベント
	 * @return
	 */
	public String getDoDeleteLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01630Form:mpsItems:" + this.mpsIndex + ":doDelete');";
	}

	/**
	 * [編集する]ボタン表示・非表示
	 * @return
	 */
	public String getDoEditLinksStyle() {

		if( null != this.mpsItems && this.mpsIndex < this.mpsItems.size() ) {
			MailProStatDto mpsDto = this.mpsItems.get( this.mpsIndex );

			if( true == mpsDto.isMpsStdFlg() ) {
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

		if( null != this.mpsItems && this.mpsIndex < this.mpsItems.size() ) {
			MailProStatDto mpsDto = this.mpsItems.get( this.mpsIndex );

			if( true == mpsDto.isMpsStdFlg() ) {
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
