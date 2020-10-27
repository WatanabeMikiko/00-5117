/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;
import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailProDivideConditionDto;
import jp.co.groony.hm.dto.MailProDivideDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.logic.HmKokyakuKanriGroupLogic;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ジョイントメール振分条件の設定画面
 * @author ootsubo
 *
 */
public class Hmma01632Page extends Hmma016Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01632Logic hmma01632Logic;

	/**
	 * 顧客グループ共通ロジック
	 */
	public transient HmKokyakuKanriGroupLogic hmKokyakuKanriGroupLogic;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 振分ルールリストのインデックス
	 */
	public int mpdIndex;

	/**
	 * 振分ルールリスト(全部)
	 */
	@SubapplicationScope
	public List<MailProDivideDto> mpdItems;

	/**
	 * 現在選択している振分条件リスト内のインデックス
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
	 * 振分ルール名称
	 */
	@SubapplicationScope
	public String mpdName;

	/**
	 * 振分ルール名称(入力値)
	 */
	@PageScope
//	@Required(target="doAddInsert")
	@Length(maximum=100, target="doAddInsert")
	public String mpdNameInput;

	/**
	 * 振分先フォルダNo
	 */
	@PageScope
	public String mpfDivide;

	/**
	 * 振分先フォルダリスト
	 */
	@PageScope
	public List<FormListDto> mpfDivideItems;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	// 振分条件リスト↓
	/**
	 * 振分条件リストのインデックス
	 */
	public int mpdcExpIndex;

	/**
	 * 振分条件入力項目リスト
	 */
	@PageScope
	public List<MailProDivideConditionExpDto> mpdcExpItems;

	/**
	 * 振分条件[メールグループ]が
	 * 選択されていることを示すフラグ
	 */
	@PageScope
	public boolean condMakFlg;

	/**
	 * 振分条件文字列
	 */
	@PageScope
	@Length(maximum=100, target="doAddInsert")
	public String mpdText;

	/**
	 * 振分条件リスト
	 */
	@PageScope
	public List<FormListDto> mpdItemItems;

	/**
	 * 振分条件
	 */
	@PageScope
	@Required(target="doAddInsert")
	public String mpdItem;

	/**
	 * メールグループリスト
	 */
	@PageScope
	public List<FormListDto> mailGrpCdItems;

	/**
	 * メールグループ
	 */
	@PageScope
	@Required(target="doAddInsert")
	public Integer mailGrpCd;

	/**
	 * 選択された条件区分
	 */
	public String selMpdItem;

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

		// 振分ルールリストを取得
		this.mpdItems =
			this.hmma01632Logic.getMpdList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );

		// 振分条件入力項目リスト
		this.mpdcExpItems = new ArrayList<MailProDivideConditionExpDto>();
		this.mpdcExpItems.add( new MailProDivideConditionExpDto() );
		this.mpdcExpItems.get(0).setMpdItemItems(
				this.hmCommonLogic.getFormList( null, HmConst.HCD_MPD_COND ) );
		this.mpdcExpItems.get(0).setMailGrpCdItems(
				this.hmKokyakuKanriGroupLogic.getKyaKanrilGrpFormList( this.hansokuUserDto.getCompanyCd() ) );

		// 振分先フォルダリスト取得
		this.mpfDivideItems = this.getMpfList();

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

		// 選択した条件区分により入力項目が変わるので、表示を切り分けるためのフラグを設定する
		for( MailProDivideConditionExpDto mpdceDto	 : this.mpdcExpItems ) {

			if( true == HmConst.MPD_COND_MAIL_GROUP.equals( mpdceDto.getMpdItem() ) ) {
				mpdceDto.setMpdText( null );
				mpdceDto.setCondMakFlg( true );
			} else {
				mpdceDto.setMailGrpCd( null );
				mpdceDto.setCondMakFlg( false );
			}
		}

		return null;
	}

	/**
	 * ジョイントメールフォルダ一覧取得処理
	 * @author ootsubo
	 * @return
	 */
	public List<FormListDto> getMpfList() {

		// フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		List<MailProFolderDto> mpdDtoList =
			this.hmma01632Logic.getMpfList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo, true );

		for( MailProFolderDto mpfDto : mpdDtoList ) {

				// 基本フォルダは振り分け対象から省く
				if( true == mpfDto.isMpfStdFlg() ) {
					continue;
				}

				final FormListDto fldto =
					 new FormListDto( mpfDto.getMpfName(), mpfDto.getMpfNo().toString() );

				 formList.add(fldto);
		}

		return formList;
	}

	/**
	 * 編集
	 * @return
	 */
	public Class doEdit() {

		if( null != this.mpdItems.get( this.mpdIndex ) ) {

			// 入力欄に、選択された振分ルールの情報設定
			MailProDivideDto mpdDto =
				this.mpdItems.get( this.mpdIndex );
			this.mpdcExpItems = new ArrayList<MailProDivideConditionExpDto>();
			for( MailProDivideConditionDto mpdcDto	: mpdDto.getMpdcList() ) {

				this.mpdcExpItems.add( this.setMpdceDto(mpdcDto) );
			}
			this.mpdNameInput = mpdDto.getMpdName();
			this.mpfDivide = mpdDto.getMpfNo().toString();

			this.inputFormTitle = "編集：" + mpdDto.getMpdName();
		}

		this.selectedIdx = this.mpdIndex;

		this.dispInputObjFlg = true;
		this.insDataInputFlg = false;

		return null;
	}

	/**
	 * 振分テーブルDTOから拡張DTOに値を移す
	 * @param mpdceDto
	 * @return
	 */
	private MailProDivideConditionExpDto setMpdceDto( final MailProDivideConditionDto mpdcDto ) {

		MailProDivideConditionExpDto mpdceDto =
			new MailProDivideConditionExpDto();

		mpdceDto.setCompanyCd( mpdcDto.getCompanyCd() );
		mpdceDto.setMpaNo( mpdcDto.getMpaNo() );
		mpdceDto.setMpdNo( mpdcDto.getMpdNo() );
		mpdceDto.setMpdCondNo( mpdcDto.getMpdCondNo() );
		mpdceDto.setMpdItem( mpdcDto.getMpdItem() );
		mpdceDto.setMpdText( mpdcDto.getMpdText() );
		mpdceDto.setMailGrpCd( mpdcDto.getMailGrpCd() );
		if( null != mpdcDto.getMailGrpCd() ) {
			mpdceDto.setCondMakFlg( true );
		}
		mpdceDto.setRegUser( mpdcDto.getRegUser() );
		mpdceDto.setRegDate( mpdcDto.getRegDate() );
		mpdceDto.setUpdUser( mpdcDto.getUpdUser() );
		mpdceDto.setTimestamp( mpdcDto.getTimestamp() );
		mpdceDto.setNewFlg( mpdcDto.isNewFlg() );

		mpdceDto.setMpdItemItems( this.hmCommonLogic.getFormList( null, HmConst.HCD_MPD_COND ) );
		mpdceDto.setMailGrpCdItems( this.hmKokyakuKanriGroupLogic.getKyaKanrilGrpFormList( this.hansokuUserDto.getCompanyCd() ) );

		return mpdceDto;
	}

	/**
	 * 振分条件拡張DTOからテーブルDTOに値を移す
	 * @param mpdceDto
	 * @return
	 */
	private MailProDivideConditionDto setMpdcDto( final MailProDivideConditionExpDto mpdceDto, boolean newFlg ) {

		MailProDivideConditionDto mpdcDto =
			new MailProDivideConditionDto();

		mpdcDto.setCompanyCd( mpdceDto.getCompanyCd() );
		mpdcDto.setMpaNo( mpdceDto.getMpaNo() );
		mpdcDto.setMpdNo( mpdceDto.getMpdNo() );
		mpdcDto.setMpdCondNo( mpdceDto.getMpdCondNo() );
		mpdcDto.setMpdItem( mpdceDto.getMpdItem() );
		if( false == HmConst.MPD_COND_MAIL_GROUP.equals( mpdcDto.getMpdItem() ) ) {
			mpdcDto.setMpdText( mpdceDto.getMpdText() );
		} else if( true == HmConst.MPD_COND_MAIL_GROUP.equals( mpdcDto.getMpdItem() ) ) {
			mpdcDto.setMailGrpCd( mpdceDto.getMailGrpCd() );
		}
		mpdcDto.setRegUser( mpdceDto.getRegUser() );
		mpdcDto.setRegDate( mpdceDto.getRegDate() );
		mpdcDto.setUpdUser( mpdceDto.getUpdUser() );
		mpdcDto.setTimestamp( mpdceDto.getTimestamp() );
		mpdcDto.setNewFlg( newFlg );

		return mpdcDto;
	}

	/**
	 * ルール削除
	 * @return
	 */
	public Class doDelete() {

		if( null != this.mpdItems.get( this.mpdIndex ) ) {

			MailProDivideDto mpdDto =
				this.mpdItems.get( this.mpdIndex );

			// 既にDBにレコードが存在する情報は削除対象リストに追加する
			if( false == mpdDto.isNewFlg() ) {

				// 削除
				this.hmma01632Logic.deleteMpd( mpdDto );
			}

			this.mpdItems.remove( this.mpdIndex );
		}

		// 入力情報を初期化
		this.selectedIdx = null;
		this.mpdNameInput = null;
		this.mpfDivide = null;
		this.mpdcExpItems = new ArrayList<MailProDivideConditionExpDto>();
		this.mpdcExpItems.add( new MailProDivideConditionExpDto() );
		this.mpdcExpItems.get(0).setMpdItemItems(
				this.hmCommonLogic.getFormList( null, HmConst.HCD_MPD_COND ) );
		this.mpdcExpItems.get(0).setMailGrpCdItems(
				this.hmKokyakuKanriGroupLogic.getKyaKanrilGrpFormList( this.hansokuUserDto.getCompanyCd() ) );

		return null;
	}

	/**
	 * 条件追加
	 * @return
	 */
	public Class doAddCond() {

		this.mpdcExpItems.add(
				new MailProDivideConditionExpDto(
						this.hmCommonLogic.getFormList( null, HmConst.HCD_MPD_COND ),
						null,
						null,
						this.hmKokyakuKanriGroupLogic.getKyaKanrilGrpFormList( this.hansokuUserDto.getCompanyCd() ),
						null,
						true)
				);

		return null;
	}

	/**
	 * 条件削除
	 * @return
	 */
	public Class doCondDelete() {

		if( null != this.mpdcExpItems.get( this.mpdcExpIndex ) ) {

			MailProDivideConditionExpDto mpdcExpDto =
				this.mpdcExpItems.get( this.mpdcExpIndex );

			// 既にDBにレコードが存在する情報は削除対象リストに追加する
			if( false == mpdcExpDto.isNewFlg() ) {

				// 削除
				this.hmma01632Logic.deleteMpdc( mpdcExpDto );
			}

			this.mpdcExpItems.remove( this.mpdcExpIndex );
		}

		return null;
	}

	/**
	 * 登録
	 * @return
	 */
	public Class doAddInsert() {

		// 入力値チェック
		this.hmma01632Logic.validateInputData(
				this.mpdItems,
				this.mpdNameInput,
				this.mpfDivide,
				this.mpdcExpItems,
				this.selectedIdx );

		MailProDivideDto mpdDto = new MailProDivideDto();

		// 新たに追加された振分条件の場合
		if( null == this.selectedIdx ) {

			mpdDto.setCompanyCd( this.hansokuUserDto.getCompanyCd() );
			mpdDto.setMpaNo( this.selMpaNo );
			mpdDto.setMpdName( this.mpdNameInput );
			mpdDto.setNewFlg( true );
			mpdDto.setMpdcList( new ArrayList<MailProDivideConditionDto>() );
			mpdDto.setMpfNo( Integer.valueOf( this.mpfDivide ) );
			mpdDto.setRegUser( this.hansokuUserDto.getHaUserId() );
			mpdDto.setRegDate( GrDate.getSysTimestamp() );
			mpdDto.setUpdUser( this.hansokuUserDto.getHaUserId() );
			mpdDto.setTimestamp( GrDate.getSysTimestamp() );
			for( MailProDivideConditionExpDto mpdceDto : this.mpdcExpItems ) {

				mpdDto.getMpdcList().add( this.setMpdcDto( mpdceDto, true ) );
			}

			this.mpdItems.add( mpdDto );
			this.hmma01632Logic.insertMpd( mpdDto );

			// 設定後のメッセージ表示
			Object[] args = { "振分ルール" };
			FacesMessageUtil.addInfoMessage( "Iapp1205", args );

		// 既存の振分条件を編集した場合
		} else {

			if( null == this.mpdItems.get( this.selectedIdx ) ) {
				this.selectedIdx = null;
				this.mpdNameInput = null;
				return null;
			}

			mpdDto = this.mpdItems.get( this.selectedIdx );
			mpdDto.setMpdName( this.mpdNameInput );
			mpdDto.setMpdcList( new ArrayList<MailProDivideConditionDto>() );
			mpdDto.setUpdUser( this.hansokuUserDto.getHaUserId() );
			for( MailProDivideConditionExpDto mpdceDto : this.mpdcExpItems ) {

				mpdDto.getMpdcList().add( this.setMpdcDto( mpdceDto, mpdceDto.isNewFlg() ) );
			}

			this.hmma01632Logic.updateMpd( mpdDto );

			// 設定後のメッセージ表示
			Object[] args = { "振分ルール" };
			FacesMessageUtil.addInfoMessage( "Iapp1206", args );
		}


		// 入力項目初期化
		this.mpdNameInput = null;
		this.mpfDivide = null;
		this.mpdcExpItems = new ArrayList<MailProDivideConditionExpDto>();
		this.mpdcExpItems.add( new MailProDivideConditionExpDto() );
		this.mpdcExpItems.get(0).setMpdItemItems(
				this.hmCommonLogic.getFormList( null, HmConst.HCD_MPD_COND ) );
		this.mpdcExpItems.get(0).setMailGrpCdItems(
				this.hmKokyakuKanriGroupLogic.getKyaKanrilGrpFormList( this.hansokuUserDto.getCompanyCd() ) );
		this.selectedIdx = null;

		this.dispInputObjFlg = false;

		return null;
	}

	/**
	 * 戻るボタン
	 * @return
	 */
	public Class doBack() {

		this.mpdItems = null;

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
		this.mpdNameInput = null;
		this.mpfDivide = null;
		this.mpdcExpItems = new ArrayList<MailProDivideConditionExpDto>();
		this.mpdcExpItems.add( new MailProDivideConditionExpDto( true ) );
		this.mpdcExpItems.get(0).setMpdItemItems(
				this.hmCommonLogic.getFormList( null, HmConst.HCD_MPD_COND ) );
		this.mpdcExpItems.get(0).setMailGrpCdItems(
				this.hmKokyakuKanriGroupLogic.getKyaKanrilGrpFormList( this.hansokuUserDto.getCompanyCd() ) );
		this.selectedIdx = null;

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
			this.hmma01632Logic.getMpfRowList( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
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
						return 	"selectMpf('hmma01632Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
					}

				} else {
					return 	"selectMpf('hmma01632Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
				}
			}
		}

		return 	"selectMpf('hmma01632Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getMpdrowStyleClass() {
		return ( this.mpdIndex + 1 ) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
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

		return 	"linkSubmit('includeChildBody:hmma01632Form:selListMpaNoItems:" + this.selListMpaNoIndex + ":doSelMpa');";
	}

	/**
	 * [この条件を削除]オンクリックイベント
	 * @return
	 */
	public String getDoCondDeleteLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01632Form:mpdcExpItems:" + this.mpdcExpIndex + ":doCondDelete');";
	}

	/**
	 * [編集]オンクリックイベント
	 * @return
	 */
	public String getDoEditLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01632Form:mpdItems:" + this.mpdIndex + ":doEdit');";
	}

	/**
	 * [削除]オンクリックイベント
	 * @return
	 */
	public String getDoDeleteLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01632Form:mpdItems:" + this.mpdIndex + ":doDelete');";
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
