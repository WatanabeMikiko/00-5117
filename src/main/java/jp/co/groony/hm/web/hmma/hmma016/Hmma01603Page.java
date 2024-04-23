/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.hm.logic.HmKokyakuKanriGroupLogic;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * アドレス帳登録
 * @author ootsubo
 *
 */
public class Hmma01603Page extends Hmma016Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma016_hmma01603";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01603Logic hmma01603Logic;

	/**
	 * 顧客グループテーブル共通ロジック
	 */
	public transient HmKokyakuKanriGroupLogic hmKokyakuKanriGroupLogic;

	/**
	 * 顧客共通ロジック
	 */
	public transient KokyakuLogic kokyakuLogic;

	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;

/*----------------------------------------------*/
/* 入力項目										*/
/*----------------------------------------------*/
	/**
	 * 顧客区分
	 */
	@PageScope
	@Required(target="doInsert")
	public String kyaKbnInput;

	/**
	 * 顧客区分リスト
	 */
	@PageScope
	public List<FormListDto> kyaKbnInputItems;

	/**
	 * 顧客グループ選択フラグ
	 */
	@PageScope
	public boolean checkFlag;

	/**
	 * 顧客グループ名
	 */
	@PageScope
	public String kokyakuGroupName;

	/**
	 * 顧客グループリスト
	 */
	@PageScope
	public List<KokyakuKanriGroupDto> kyaMailGrpCdItems;

	/**
	 * 社名
	 */
	@PageScope
	@Length(maximum=200, target="doInsert")
	@RegularExpression( messageId="Eapp0009",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doInsert")
	public String kyaName;

	/**
	 * 顧客名(姓)
	 */
	@PageScope
	@Length(maximum=50, target="doInsert")
	@RegularExpression( messageId="Eapp0009",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doInsert")
	public String kyaNameSei;

	/**
	 * 顧客名(名)
	 */
	@PageScope
	@Length(maximum=50, target="doInsert")
	@RegularExpression( messageId="Eapp0009",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doInsert")
	public String kyaNameMei;

	/**
	 * フリガナ
	 */
	@PageScope
	@Length(maximum=200, target="doInsert")
	@RegularExpression( messageId="Eapp0014",pattern = "^[ァ-ヶー 　]*$", target="doInsert")
	public String kyaFurigana;

	/**
	 * メールアドレス
	 */
	@PageScope
	@Required(target="doInsert")
	@Email(target="doInsert", pattern=HmConst.EMAIL_VALIDATOR_PATTERN_CHECK)
	@Length(maximum=100, target="doInsert")
	public String kyaMailAddress;

	/**
	 * メールアドレス区分
	 */
	@PageScope
	@Required(target="doInsert")
	public String makKbn;

	/**
	 * メールアドレス区分リスト
	 */
	@PageScope
	public List<FormListDto> makKbnItems;

	/**
	 * メルマガ購読フラグ
	 */
	@PageScope
	public boolean mgFlg;

	/**
	 * アンケート通知フラグ
	 */
	@PageScope
	public boolean enqFlg;

	/**
	 * 電話番号1
	 */
	@PageScope
	@Length(maximum=30, target="doInsert")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doInsert")
	public String kyaTel1;

//	/**
//	 * 電話番号2
//	 */
//	@PageScope
//	@Length(maximum=10, target="doInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doInsert")
//	public String kyaTel2;
//
//	/**
//	 * 電話番号3
//	 */
//	@PageScope
//	@Length(maximum=10, target="doInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doInsert")
//	public String kyaTel3;

	/**
	 * 携帯番号1
	 */
	@PageScope
	@Length(maximum=30, target="doInsert")
	@RegularExpression(messageId="Eapp0008",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doInsert")
	public String kyaMTel1;

//	/**
//	 * 携帯番号2
//	 */
//	@PageScope
//	@Length(maximum=10, target="doInsert")
//	@RegularExpression(messageId="Eapp0008",pattern = "[0-9]+" , target="doInsert")
//	public String kyaMTel2;
//
//	/**
//	 * 携帯番号3
//	 */
//	@PageScope
//	@Length(maximum=10, target="doInsert")
//	@RegularExpression(messageId="Eapp0008",pattern = "[0-9]+" , target="doInsert")
//	public String kyaMTel3;

	/**
	 * 生年月日
	 */
	@PageScope
	@DateTimeConverter(
			pattern="yyyy/MM/dd",
			target="doInsert")
	public Date kyaBirthday;

	/**
	 * 年代
	 */
	@PageScope
	public String kyaNendai;

	/**
	 * 年代リスト
	 */
	@PageScope
	public List<FormListDto> kyaNendaiItems;

	/**
	 * 性別
	 */
	@PageScope
	public String kyaSex;

	/**
	 * 性別リスト
	 */
	@PageScope
	public List<FormListDto> kyaSexItems;

	/**
	 * 郵便番号1
	 */
	@PageScope
	@Length(maximum=30, target="doInsert")
	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doInsert")
	public String kyaPostNo1;

//	/**
//	 * 郵便番号2
//	 */
//	@PageScope
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0020",pattern = "[0-9]+" , target="doInsert")
//	public String kyaPostNo2;

	/**
	 * 都道府県コード
	 */
	@PageScope
	public String kyaAddCd;

	/**
	 * 都道府県リスト
	 */
	@PageScope
	public List<FormListDto> kyaAddCdItems;

	/**
	 * 住所1(市町村)
	 */
	@PageScope
	@Length(maximum=50, target="doInsert")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doInsert")
	public String kyaAddress1;

	/**
	 * 住所2(区番地建物)
	 */
	@PageScope
	@Length(maximum=50, target="doInsert")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doInsert")
	public String kyaAddress2;

	/**
	 * 住所3(予備)
	 */
	@PageScope
	@Length(maximum=50, target="doInsert")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doInsert")
	public String kyaAddress3;

	/**
	 * 職業コード
	 */
	@PageScope
	public String kyaSyokugyoCd;

	/**
	 * 職業リスト
	 */
	@PageScope
	public List<FormListDto> kyaSyokugyoCdItems;

	/**
	 * 業種コード
	 */
	@PageScope
	public String kyaGyousyuCd;

	/**
	 * 業種リスト
	 */
	@PageScope
	public List<FormListDto> kyaGyousyuCdItems;

	/**
	 * 登録日付
	 */
	@PageScope
	public Timestamp regDate;

	/**
	 * 備考
	 */
	@PageScope
	@Length(maximum=2000, target="doInsert")
	public String kyaBikou;

/*----------------------------------------------*/
/* 保持・画面制御項目							*/
/*----------------------------------------------*/
	/**
	 * 顧客名重複チェック用(ajaxからの引数)
	 */
	public String chkKyaName;

	/**
	 * 前画面
	 */
	@PageScope
	public String prevPageId;

	/**
	 * ウィンドウクローズフラグ
	 */
	@PageScope
	public boolean closeFlg;

	/**
	 * 既登録済みフラグ
	 */
	@PageScope
	public boolean alreadyInsFlg;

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

		// 画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if( false == GrFile.getFnameFromUrl( this.previousViewId ).equals( HMMA01603_VIEWID ) ) {
			this.prevPageId = GrFile.getFnameFromUrl( this.previousViewId );
		}

		// メールグループリスト
		this.kyaMailGrpCdItems = this.hmKokyakuKanriGroupLogic.getKyaKanrilGrpList( this.hansokuUserDto.getCompanyCd() );
		// 顧客区分リストの設定
		this.kyaKbnInputItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_KOKYAKU_KBN );
		// 性別リストの設定
		this.kyaSexItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_SEX_CD );
		// 年代リストの設定
		this.kyaNendaiItems = this.generationLogic.getFormList(this.hansokuUserDto.getCompanyCd());
		// 都道府県リストを取得
		this.kyaAddCdItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_AREA_CD );
		// メールアドレス区分リスト
		this.makKbnItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_TARGET_KBN );
		// 職業リストを取得
		this.kyaSyokugyoCdItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_JOB_CD );
		// 業種リストを取得
		this.kyaGyousyuCdItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_GYOUSYU_CD );

		// メールアドレス
		this.kyaMailAddress = this.mailAddressDisp;

		this.hmma01603Logic.validateInputData( this, this.hansokuUserDto );

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
//		super.prerender();
		this.clearMessages();

		if( true == this.closeFlg && false == this.alreadyInsFlg ) {
			FacesMessageUtil.addInfoMessage( "Iapp1169" );
		}

		return null;
	}

	/**
	 * 郵便番号から住所を設定
	 */
	public void doSetAddressByZipCode() {

		String[] address = GrStr.getaddressByZipCode(this.kyaPostNo1);
		if (address != null) {
    		//都道府県
			this.kyaAddCd = this.hmmaCommonLogic.hmCommonLogic.getAreaCode(address[0]);
    		//市・区
    		this.kyaAddress1 = address[1] + address[2];
		} else {
			this.kyaAddCd = null;
    		this.kyaAddress1 = null;
    		if (!GrStr.isBlank(this.kyaPostNo1)) {
    			throw new SRuntimeException("Eapp0047");
    		}
		}
	}

	/**
	 * 登録
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// メール一覧検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
//				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
//				"pageNum01605,pageLimit01605,sortType01605," +					// 受信履歴のページ情報
//				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
//				"mdNo,selMailDataIndex," +
//				"smdNo,selSmdHistIndex," +
//				"rmdNo,selRmdHistIndex," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doInsert() throws IOException {

		// 入力チェック
		this.hmma01603Logic.validateInputData( this, this.hansokuUserDto );

		this.hmma01603Logic.insertKya( this, this.hansokuUserDto );

		// 自画面に遷移し、画面を閉じる。
		this.closeFlg = true;
		return null;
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
						return 	"selectMpf('hmma01603Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
					}

				} else {
					return 	"selectMpf('hmma01603Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
				}
			}
		}

		return 	"selectMpf('hmma01603Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
	}

	/**
	 * 登録完了後表示設定
	 * @return
	 */
	public String getafterMessageDispStyle() {

		if( false == this.closeFlg ) {
			return "display:none;";
		} else {
			return "display:'';";
		}
	}

	/**
	 * 登録ボタン(リンク)のdisabledによるクラス指定
	 * @return
	 * @throws IOException
	 */
	public String getDoInsertLinkClass() throws IOException {

		if( true == this.alreadyInsFlg ) {
			return "btn btn_5c_disabled centerAuto";
		} else {
			return "btn btn_5c centerAuto";
		}
	}

	/**
	 * 登録ボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoInsertDisabled() throws IOException {

		if( true == this.alreadyInsFlg ) {
			return true;
		} else {
			return false;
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

		return null;
	}

}
