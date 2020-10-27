/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.EnqueteDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SendEnqTmpKokyakuDto;
import jp.co.groony.hm.logic.EnqueteLogic;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;


/**
 * アンケート－個別指定顧客登録 （ウイザード化）
 * @author ikemoto
 *
 */
public class Hmma013110Page extends Hmma013Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

	/**
	 * アンケート番号(一覧からの遷移)
	 */
	@SubapplicationScope
	public Integer enqNo;

	/**
	 * アンケート名
	 * ※半角カナ入力不可
	 */
	@SubapplicationScope
	public String enqName;
	/**
	 * 公開開始日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	public Timestamp enqOpenDate;
	/**
	 * 公開開始時間(HH:mm)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm")
	public Timestamp enqOpenTime;

	/**
	 * 公開開始時間(時)
	 */
	@SubapplicationScope
	public String enqOpenTimeHour;

	/**
	 * 公開開始時間(分)
	 */
	@SubapplicationScope
	public String enqOpenTimeMin;

	/**
	 * 公開終了日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	public Timestamp enqCloseDate;
	/**
	 * 公開終了時間(HH:mm)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm")
	public Timestamp enqCloseTime;

	/**
	 * 公開開始時間(時)
	 */
	@SubapplicationScope
	public String enqCloseTimeHour;

	/**
	 * 公開開始時間(分)
	 */
	@SubapplicationScope
	public String enqCloseTimeMin;

	/**
	 * 公開期間無期限フラグ
	 */
	@SubapplicationScope
	public boolean enqNoTermLimit;
	/**
	 * 備考
	 */
	@SubapplicationScope
	public String enqNote;

	/**
	 * 基本設問フラグ（名前）
	 */
	@SubapplicationScope
	public Boolean nameflg;
	/**
	 * 基本設問フラグ（ニックネーム）
	 */
	@SubapplicationScope
	public Boolean nickflg;
	/**
	 * 基本設問フラグ（電話番号）
	 */
	@SubapplicationScope
	public Boolean telflg;
	/**
	 * 基本設問フラグ（年齢）
	 */
	@SubapplicationScope
	public Boolean ageflg;
	/**
	 * 基本設問フラグ（性別）
	 */
	@SubapplicationScope
	public Boolean sexflg;
	/**
	 * 基本設問フラグ（職業）
	 */
	@SubapplicationScope
	public Boolean jobflg;
	/**
	 * 基本設問フラグ（メルアド）
	 */
	@SubapplicationScope
	public Boolean maddflg;
	/**
	 * 基本設問フラグ（都道府県）
	 */
	@SubapplicationScope
	public Boolean addcdflg;
	/**
	 * 基本設問フラグ（住所）
	 */
	@SubapplicationScope
	public Boolean addflg;
	/**
	 * 基本設問フラグ（年収）
	 */
	@SubapplicationScope
	public Boolean incomeflg;
	/**
	 * 基本設問フラグ（家族構成）
	 */
	@SubapplicationScope
	public Boolean familyflg;

	/**
	 * 設問区分
	 */
	@SubapplicationScope
	public String enqqKbn;
	/**
	 * 設問一覧のIndex
	 */
	@SubapplicationScope
	public int enqQuestionIndex;
	/**
	 * 設問一覧
	 */
	@SubapplicationScope
	public List<EnqQuestionExpDto> enqQuestionItems;
	/**
	 * 設問一覧の項目（順序）
	 */
	@SubapplicationScope
	public Integer enqqDispOrder;
	/**
	 * 設問一覧の項目（設問テキスト）
	 */
	@SubapplicationScope
	public String enqqText;

	/**
	 * 設問一覧の項目（必須フラグ）
	 */
	@SubapplicationScope
	public boolean enqqRequiredFlg;


	/**
	 * アンケート公開タイプ
	 */
	@SubapplicationScope
	public String enqOpenType;

	/**
	 * アンケート公開タイプリスト
	 */
	public List<FormListDto> enqOpenTypeItems;

	/**
	 * アンケート送信対象クライアント
	 */
	@SubapplicationScope
	public String enqSendClient;

	/**
	 * アンケート送信対象クライアントリスト
	 */
	public List<FormListDto> enqSendClientItems;
	/**
	 * テキストリンク
	 */
	@SubapplicationScope
	public String linktext;

	/**
	 * 背景色
	 */
	@SubapplicationScope
	public String bgcolfield;
	/**
	 * フォント色
	 */
	@SubapplicationScope
	public String fontcolfield;
	/**
	 * ボーダー色
	 */
	@SubapplicationScope
	public String bdcolfield;

/*----------------------------------------------*/
/* 親画面との連携項目							*/
/*----------------------------------------------*/
	/**
	 * アンケート番号(回答フォーム用hmma01320)
	 */
	@SubapplicationScope
	public Integer enqNo4Param;
	/**
	 * アンケート番号（パラメータ）
	 */
	@PageScope
	public Integer enqNo4Winp;
	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public String windowRetPage;
	/**
	 * 個別指定人数
	 */
	@SubapplicationScope
	public Integer senqIndividualKokyakuCnt;
	/**
	 * 個別指定人数（初期）
	 */
	@SubapplicationScope
	public Integer iniSenqIndividualKokyakuCnt;
	/**
	 * 差分顧客人数
	 */
	@SubapplicationScope
	public Integer sabunKokyakuCnt;

	/**
	 * 配信先区分
	 */
	@SubapplicationScope
	public String senqTargetKbn;

	/**
	 * 送信元メールアドレス
	 */
	@SubapplicationScope
	public String senqFromMadd;
	/**
	 * 送信元表示名
	 */
	@SubapplicationScope
	public String senqFromName;
	/**
	 * 配信日時区分（ラジオボタン）
	 */
	@SubapplicationScope
	public String senqSendKbn;
	/**
	 * タイトル
	 */
	@SubapplicationScope
	public String senqSubject;
	/**
	 * 配信日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	public Timestamp senqSendDate;
	/**
	 * 配信時間(HH:mm)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm")
	public Timestamp senqSendTime;
	/**
	 * 配信時間(HH:mm)String
	 */
	@SubapplicationScope
	public String senqSendTimeStr;
	/**
	 * メール本文
	 */
	@SubapplicationScope
	public String senqText;
	/**
	 * 署名
	 */
	@SubapplicationScope
	public String senqFooter;
	/**
	 * メール画像アップロードURL
	 */
	@SubapplicationScope
	public String attachFileHtmlImgUrl;

	/**
	 * メール画像アップロード有無
	 */
	@SubapplicationScope
	public boolean attachFileHtmlImgFlg;

	/**
	 * 一時メール内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String senqTextText;

	/**
	 * 一時メール内容（書式HTML用）
	 */
	@SubapplicationScope
	public String senqTextHtml;

	/**
	 * 一時フッター内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String senqFooterText;

	/**
	 * 一時フッター内容（書式HTML用）
	 */
	@SubapplicationScope
	public String senqFooterHtml;

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String enqTempDir;

	/**
	 * 書式区分
	 */
	@SubapplicationScope
	public String senqTextFormat;

	/**
	 * 本文作成方法
	 */
	@SubapplicationScope
	public String mgTextMethod;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客一覧Index
	 */
	@PageScope
	public int kokyakuIndex;
	/**
	 * 顧客一覧
	 */
	@PageScope
	public List<KokyakuDto> kokyakuItems;
	/**
	 * 顧客一覧、個別指定顧客リスト項目（顧客名）
	 */
	@PageScope
	public String kyaName;
	/**
	 * 顧客一覧、個別指定顧客リスト項目（住所）
	 */
	@PageScope
	public String kyaCutAddressDsp;
	/**
	 * 顧客一覧、個別指定顧客リスト項目（メルアド）
	 */
	@PageScope
	public String kyaMailAddress;
	/**
	 * 都道府県リスト
	 */
	@SubapplicationScope
	public List<FormListDto> schKyaAddCdItems;
	/**
	 * 配信設定（アドレス区分）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetTaddItems;
	/**
	 * 配信設定（顧客区分）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetKokbnItems;
	/**
	 * 配信設定（性別）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetSexItems;
	/**
	 * 配信設定（エリア）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetAreaItems;
	/**
	 * 配信設定（職業）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetJobItems;
	/**
	 * 配信設定（年代）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetGeneItems;
	/**
	 * 配信設定（顧客グループ）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetKyaKanriGrpItems;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客名（検索キー）
	 */
	@PageScope
	public String schKyaName;

	/**
	 * メールアドレス（検索キー）
	 */
	@PageScope
	public String schKyaMailAddress;
	/**
	 * 郵便番号（検索キー）
	 */
	@PageScope
	public String schKyaPostNo1;
	/**
	 * 住所（検索キー）
	 */
	@PageScope
	public String schKyaAddress;
	/**
	 * 備考（検索キー）
	 */
	@PageScope
	public String schKyaBikou;



	/**
	 * 配信設定（アドレス区分）
	 */
	@SubapplicationScope
	public String senqTargetTadd;
	/**
	 * 配信設定（顧客区分）
	 */
	@SubapplicationScope
	public String senqTargetKokbn;
	/**
	 * 配信設定（性別）
	 */
	@SubapplicationScope
	public String senqTargetSex;
	/**
	 * 配信設定（エリア）
	 */
	@SubapplicationScope
	public String[] senqTargetArea;

	/**
	 * 配信設定（エリア）検索条件保持用
	 */
	@SubapplicationScope
	public String[] protectSenqTargetAreaItems;

	/**
	 * 配信設定（職業）
	 */
	@SubapplicationScope
	public String[] senqTargetJob;

	/**
	 * 配信設定（職業）検索条件保持用
	 */
	@SubapplicationScope
	public String[] protectSenqTargetJobItems;

	/**
	 * 配信設定（年代）
	 */
	@SubapplicationScope
	public String[] senqTargetGene;

	/**
	 * 配信設定（年代）検索条件保持用
	 */
	@SubapplicationScope
	public String[] protectSenqTargetGeneItems;

	/**
	 * 配信設定（顧客グループ）
	 */
	@SubapplicationScope
	public Integer[] senqTargetKyaKanriGrp;

	/**
	 * 配信設定（顧客グループ)検索条件保持用
	 */
	@SubapplicationScope
	public Integer[] protectSenqTargetKyaKanriGrpItems;

	/**
	 * ANDまたはOR
	 */
	@PageScope
	public String schAndor;

	/**
	 * ANDまたはOR 検索条件保持用
	 */
	@PageScope
	public String protectSchAndor;

	/**
	 * キーワード
	 */
	@PageScope
	public String schKyaKeyWord;

	/**
	 * キーワード検索条件保持用
	 */
	@PageScope
	public String protectSchKyaKeyWord;

	/**
	 * 顧客区分（個人）
	 */
	@PageScope
	public boolean senqPersonal;

	/**
	 * 顧客区分（個人）検索条件保持用
	 */
	@PageScope
	public boolean protectSenqPersonal;

	/**
	 * 顧客区分（企業）
	 */
	@PageScope
	public boolean senqCompany;

	/**
	 * 顧客区分（企業）検索条件保持用
	 */
	@PageScope
	public boolean protectSenqCompany;
	/**
	 * 性別（男）
	 */
	@PageScope
	public boolean senqMan;

	/**
	 * 性別（男）検索条件保持用
	 */
	@PageScope
	public boolean protectSenqMan;
	/**
	 * 性別（女）
	 */
	@PageScope
	public boolean senqWoman;

	/**
	 * 性別（女）検索条件保持用
	 */
	@PageScope
	public boolean protectSenqWoman;

	/**
	 * メール種別（PC）
	 */
	@PageScope
	public boolean senqPc;

	/**
	 * メール種別（PC）検索条件保持用
	 */
	@PageScope
	public boolean protectSenqPc;

	/**
	 * メール種別（携帯）
	 */
	@PageScope
	public boolean senqMobile;

	/**
	 * メール種別（携帯）検索条件保持用
	 */
	@PageScope
	public boolean protectSenqMobile;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 「2. 送信元情報の入力」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan2Flg = false;
	/**
	 * 「3. 本文の作成」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan3Flg = false;
	/**
	 * 「4. 配信日時の入力」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan4Flg = false;
	/**
	 * 「5. 登録内容の確認」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan5Flg = false;

	/**
	 * 検索顧客数
	 */
	@PageScope
	public Integer kokyakuCnt;

	/**
	 * 選択顧客数
	 */
	@PageScope
	public Integer selectedKokyakuCnt;

	/**
	 * その他条件の表示
	 */
	@PageScope
	public boolean step1otherOpen;

	/**
	 * 一覧からの遷移ならばtrue
	 *
	 */
	@SubapplicationScope
	public boolean fromListFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * アンケート共通ロジック
	 */
	public transient EnqueteLogic enqueteLogic;
	/**
	 * 画面ロジック
	 */
	public transient Hmma013110Logic hmma013110Logic;
	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;

//	/**
//	 * セッションオブジェクト
//	 */
//	public HttpSession session;
	/**
	 * 選択顧客リスト
	 */
	@PageScope
	public List<KokyakuDto> selectedokyakuItems;
	/**
	 * 選択した顧客のセッションキー
	 */
	private final String SELECTED_KOKYAKU_LIST_KEY = "hmma01360If_selected_kokyaku";
	/**
	 * 顧客コード（追加ボタン押下時に渡される）
	 */
	@PageScope
	public Integer kokyakuCd;

	/**
	 * 会社コード（追加ボタン押下時に渡される）
	 */
	@PageScope
	public Integer companyCd;

	/**
	 * 配信リストの１画面表示件数
	 */
	private static final Integer TMP_INDIVIDUAL_DISP_CNT = 100;


	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page013110;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg013110;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum013110;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg013110;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg013110;

	/**
	 * 配信メルマガ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum013110;

	/**
	 * 配信リストの現在表示されているページ番号（ajaxで受け取る）
	 */
	public int tmpNowPageNum = 1;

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

		//2010/03/31 ikemoto ウイザード化により、個別指定固定に変更
		this.senqTargetKbn = HmConst.SENQ_TARGETKBN_INDIVIDUAL;

		this.clearSenqTarget();

		//2010/07/14 ikemoto 一覧のメール作成からの遷移時
		//最初の一回だけ動かす。次画面からの遷移だと全てthis.fromListFlg = trueになるから
		if (this.previousViewId.indexOf("hmma013121") < 0) {
			this.fromListFlg = true;
			if (this.enqNo != null) {
				this.enqNo4Param = this.enqNo;
			}
			//アンケート通知メール配信情報の取得
			if (this.enqNo4Param != null) {
				EnqueteDto enqueteDto = this.enqueteLogic.selEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param);
				//表示項目のみ設定する
				this.enqName = enqueteDto.getEnqName();
				this.enqNoTermLimit = enqueteDto.isEnqNoTermLimit();
				this.enqCloseDate = enqueteDto.getEnqCloseDatetime();
				this.enqCloseTime = enqueteDto.getEnqCloseDatetime();
			}
		} else {
			this.fromListFlg = false;
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//選択顧客数
		if (this.selectedokyakuItems != null) {
			this.selectedKokyakuCnt = this.selectedokyakuItems.size();
		} else {
			this.selectedKokyakuCnt = 0;
		}

		//前画面での情報が入力されていればリンクを有効にする
		//「2. 送信元情報の入力」のリンクを有効にするか否か
		if (this.enqNo4Param != null
				&& this.senqFromMadd != null && this.senqFromName != null) {
			this.pan2Flg = true;
		} else {
			this.pan2Flg = false;
		}
		//「3. 本文の作成」のリンクを有効にするか否か
		if (this.pan2Flg && this.senqFromMadd != null && this.senqFromName != null) {
			this.pan3Flg = true;
		} else {
			this.pan3Flg = false;
		}
		//「4. 配信日時の入力」のリンクを有効にするか否か
		if (this.pan3Flg && this.mgTextMethod != null
				&& this.senqTextFormat != null && this.senqSubject != null && this.senqText != null
				&& this.senqSendKbn != null) {
			this.pan4Flg = true;
		} else {
			this.pan4Flg = false;
		}
		//「5. 登録内容の確認」のリンクを有効にするか否か
		if (this.pan4Flg && this.senqSendKbn != null) {
			this.pan5Flg = true;
		} else {
			this.pan5Flg = false;
		}

		//配信設定（アドレス区分）リストの設定
		if(null == this.senqTargetTaddItems) this.senqTargetTaddItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_TARGET_KBN);
		//配信設定（顧客区分）リストの設定
		if(null == this.senqTargetKokbnItems) this.senqTargetKokbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_KOKYAKU_KBN);
		//配信設定（性別）リストの設定
		if(null == this.senqTargetSexItems) this.senqTargetSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);
		//配信設定（エリア）リストの設定
		if(null == this.senqTargetAreaItems) this.senqTargetAreaItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//選択なし
		if (this.senqTargetAreaItems != null && this.senqTargetAreaItems.size() > 0
				&& !this.senqTargetAreaItems.get(0).getValue().equals("0")) {
			this.senqTargetAreaItems.add(0, new FormListDto(HmConst.SEARCH_LIST_NO_SELECT_STR, "0"));
		}
		//初期値
		if (this.senqTargetArea == null) {
			this.senqTargetArea = new String[1];
			this.senqTargetArea[0] = "0";
		}

		//配信設定（職業）リストの設定
		if(null == this.senqTargetJobItems) this.senqTargetJobItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_JOB_CD);
		//選択なし
		if (this.senqTargetJobItems != null && this.senqTargetJobItems.size() > 0
				&& !this.senqTargetJobItems.get(0).getValue().equals("0")) {
			this.senqTargetJobItems.add(0, new FormListDto(HmConst.SEARCH_LIST_NO_SELECT_STR, "0"));
		}
		//初期値
		if (this.senqTargetJob == null) {
			this.senqTargetJob = new String[1];
			this.senqTargetJob[0] = "0";
		}

		//配信設定（年代）リストの設定
		if(null == this.senqTargetGeneItems) this.senqTargetGeneItems = this.generationLogic.getFormList(this.hansokuUserDto.getCompanyCd());
		//選択なし
		if (this.senqTargetGeneItems != null && this.senqTargetGeneItems.size() > 0
				&& !this.senqTargetGeneItems.get(0).getValue().equals("0")) {
			this.senqTargetGeneItems.add(0, new FormListDto(HmConst.SEARCH_LIST_NO_SELECT_STR, "0"));
		}
		//初期値
		if (this.senqTargetGene == null) {
			this.senqTargetGene = new String[1];
			this.senqTargetGene[0] = "0";
		}

		//配信設定（顧客グループ）リストの設定
		if(null == this.senqTargetKyaKanriGrpItems) this.senqTargetKyaKanriGrpItems = this.hmKokyakuKanriGroupLogic.getKyaKanrilGrpFormList( this.hansokuUserDto.getCompanyCd() );
		//選択なし
		if (this.senqTargetKyaKanriGrpItems != null && this.senqTargetKyaKanriGrpItems.size() > 0
				&& !this.senqTargetKyaKanriGrpItems.get(0).getValue().equals("0")) {
			this.senqTargetKyaKanriGrpItems.add(0, new FormListDto(HmConst.SEARCH_LIST_NO_SELECT_STR, "0"));
		}
		//初期値
		if (this.senqTargetKyaKanriGrp == null) {
			this.senqTargetKyaKanriGrp = new Integer[1];
			this.senqTargetKyaKanriGrp[0] = 0;
		}

		return null;
	}

	/**
	 * 画面からの顧客検索処理
	 * @return
	 */
	public Class doTargetSerch() throws IOException {
		return doSerch(true);
	}

	/**
	 * 顧客検索処理
	 * @return
	 */
	public Class doSerch(final boolean initPageFlg) throws IOException {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt =
			this.hmma013110Logic.selCountKokyakuPage(this.hansokuUserDto.getCompanyCd(), this);
		this.kokyakuCnt = this.allDataCnt;

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 顧客一覧の取得（ページ単位）
		this.kokyakuItems =
			this.hmma013110Logic.selKokyakuPage(this.hansokuUserDto.getCompanyCd(), this, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

        //検索条件の保持
        if (this.senqTargetArea != null) {
            this.protectSenqTargetAreaItems = new String[this.senqTargetArea.length];
            System.arraycopy(this.senqTargetArea, 0, this.protectSenqTargetAreaItems, 0, this.senqTargetArea.length);
        } else {
        	this.protectSenqTargetAreaItems = null;
        }
        if (this.senqTargetJob != null) {
            this.protectSenqTargetJobItems = new String[this.senqTargetJob.length];
            System.arraycopy(this.senqTargetJob, 0, this.protectSenqTargetJobItems, 0, this.senqTargetJob.length);
        } else {
        	this.protectSenqTargetJobItems = null;
        }
        if (this.senqTargetGene != null) {
            this.protectSenqTargetGeneItems = new String[this.senqTargetGene.length];
            System.arraycopy(this.senqTargetGene, 0, this.protectSenqTargetGeneItems, 0, this.senqTargetGene.length);
        } else {
        	this.protectSenqTargetGeneItems = null;
        }
        if (this.senqTargetKyaKanriGrp != null) {
            this.protectSenqTargetKyaKanriGrpItems =new Integer[this.senqTargetKyaKanriGrp.length];
            System.arraycopy(this.senqTargetKyaKanriGrp, 0, this.protectSenqTargetKyaKanriGrpItems, 0, this.senqTargetKyaKanriGrp.length);
        } else {
        	this.protectSenqTargetKyaKanriGrpItems = null;
        }
    	this.protectSenqPersonal = this.senqPersonal;
    	this.protectSenqCompany = this.senqCompany;
    	this.protectSenqMan = this.senqMan;
    	this.protectSenqWoman = this.senqWoman;
    	this.protectSenqPc = this.senqPc;
    	this.protectSenqMobile = this.senqMobile;

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() throws IOException {

        //検索条件が変更されている可能性があるため保持してたものを戻す
        if (this.protectSenqTargetAreaItems != null) {
            this.senqTargetArea = new String[this.protectSenqTargetAreaItems.length];
            System.arraycopy(this.protectSenqTargetAreaItems, 0, this.senqTargetArea, 0, this.protectSenqTargetAreaItems.length);
        } else {
        	this.senqTargetArea = null;
        }
        if (this.protectSenqTargetJobItems != null) {
            this.senqTargetJob = new String[this.protectSenqTargetJobItems.length];
            System.arraycopy(this.protectSenqTargetJobItems, 0, this.senqTargetJob, 0, this.protectSenqTargetJobItems.length);
        } else {
        	this.senqTargetJob = null;
        }
        if (this.protectSenqTargetGeneItems != null) {
            this.senqTargetGene = new String[this.protectSenqTargetGeneItems.length];
            System.arraycopy(this.protectSenqTargetGeneItems, 0, this.senqTargetGene, 0, this.protectSenqTargetGeneItems.length);
        } else {
        	this.senqTargetGene = null;
        }
        if (this.protectSenqTargetKyaKanriGrpItems != null) {
            this.senqTargetKyaKanriGrp =new Integer[this.protectSenqTargetKyaKanriGrpItems.length];
            System.arraycopy(this.protectSenqTargetKyaKanriGrpItems, 0, this.senqTargetKyaKanriGrp, 0, this.protectSenqTargetKyaKanriGrpItems.length);
        } else {
        	this.senqTargetKyaKanriGrp = null;
        }
    	this.senqPersonal = this.protectSenqPersonal;
    	this.senqCompany = this.protectSenqCompany;
    	this.senqMan = this.protectSenqMan;
    	this.senqWoman = this.protectSenqWoman;
    	this.senqPc = this.protectSenqPc;
    	this.senqMobile = this.protectSenqMobile;

		return this.doSerch(false);
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page013110 == null ? 0 : this.page013110;
		this.clkPrevFlg = this.clkPrevFlg013110 == null ? false : this.clkPrevFlg013110;
		this.clkNextFlg = this.clkNextFlg013110 == null ? false : this.clkNextFlg013110;
		this.clkLastFlg = this.clkLastFlg013110 == null ? false : this.clkLastFlg013110;
		this.lastPageNum = this.lastPageNum013110 == null ? 0 : this.lastPageNum013110;

		this.page013110 = null;
		this.clkPrevFlg013110 = null;
		this.clkNextFlg013110 = null;
		this.clkLastFlg013110 = null;
		this.lastPageNum013110 = null;
	}

	/**
	 * 顧客検索結果のクリア
	 * @return
	 */
	public Class doClear() {

		this.kokyakuItems.clear();

		return null;
	}

	/**
	 * 個別指定顧客リスト編集内容を初期状態に戻す
	 * @return
	 */
	public Class doEditClear() throws IOException {

		//一覧の再検索
		if (this.kokyakuItems != null) {
			this.doSerch(false);
		}

		return null;
	}

	/**
	 *  宛先不明、メール受信拒否のメールアドレス
	 * @return
	 */
	public String getkyaMailAddressStyle() {
		if (!this.kokyakuItems.get(this.kokyakuIndex).isEnqFlg()) {
			return "color:red;";
		} else {
			return "";
		}
	}

	/**
	 * 顧客リストのアンケートフラグがtrueかどうか判定
	 * @return　
	 */
	public boolean isEnqFlg1() {

		if(true == this.kokyakuItems.get(this.kokyakuIndex).isEnqFlg()){
			return true;
		}else{
			return false;
		}
	}
	/**
	 * 顧客リストのアンケートフラグがfalseかどうか判定
	 * @return　
	 */
	public boolean isNotEnqFlg1() {

		if(true == this.kokyakuItems.get(this.kokyakuIndex).isEnqFlg()){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * 個別指定顧客リストの初期化
	 * @return
	 */
	public String ajaxInitSelectedList() {

		// 全件数取得
		int tmpAllDataCnt = this.enqueteLogic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());

   		//ページ番号が0ならば、最後のページを表示
		if (this.tmpNowPageNum == 0) {
			if ((tmpAllDataCnt%Hmma013110Page.TMP_INDIVIDUAL_DISP_CNT) == 0) {
				this.tmpNowPageNum = tmpAllDataCnt/Hmma013110Page.TMP_INDIVIDUAL_DISP_CNT;
			} else {
				this.tmpNowPageNum = (int)Math.floor(tmpAllDataCnt/Hmma013110Page.TMP_INDIVIDUAL_DISP_CNT)+1;
			}
		}

		List<SendEnqTmpKokyakuDto> list;
		int tmpDispCntFrom = 0;
		if (tmpAllDataCnt > 0) {
   			tmpDispCntFrom =(this.tmpNowPageNum-1)*Hmma013110Page.TMP_INDIVIDUAL_DISP_CNT;
    		list = this.enqueteLogic.selTmpIndividualBySessionId(
    				this.request.getRequestedSessionId(), tmpDispCntFrom, Hmma013110Page.TMP_INDIVIDUAL_DISP_CNT);
		} else {
			list = new ArrayList<SendEnqTmpKokyakuDto>();
		}
		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put("allcnt", tmpAllDataCnt);
		map.put("list", list);
		map.put("tmpNowPageNum", this.tmpNowPageNum);

        String ret = JSON.encode(map);
        list = null;
		return ret;
	}

	/**
	 * 個別指定顧客リストからの除外処理
	 * @return
	 */
	public String ajaxDelSelectedList() {

		SendEnqTmpKokyakuDto dto = this.enqueteLogic.delTmpIndividualByKokyakuCd(this.request.getRequestedSessionId(), this.kokyakuCd);
		int tmpAllDataCnt = this.enqueteLogic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());

		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put("allcnt", tmpAllDataCnt);
		map.put("dto", dto);

        String ret = JSON.encode(map);
		return ret;

	}

	/**
	 * すべて取消ボタン
	 * @return
	 */
	public Class doAllDelButton() throws IOException {

		this.enqueteLogic.delTmpIndividualBySessionId(this.request.getRequestedSessionId());

		//検索し直してボタンの状態を変える
		this.doSerch(false);

		return null;
	}

	/**
	 * 個別指定顧客リストへの追加処理
	 * @return
	 */
	public SendEnqTmpKokyakuDto ajaxAddSelectedList() {

		//個別指定顧客リストにいるかチェック
		if(this.hmma013110Logic.isExistTmpIndividualKokyaku(this.request.getRequestedSessionId(), this.kokyakuCd)){
			return null;
		}
		//テンポラリ配信リストに追加
		this.hmma013110Logic.regTmpIndividualKokyaku(this.request.getRequestedSessionId(), this.kokyakuCd, this.getHansokuUserDto().getHaUserId());

		return this.enqueteLogic.selTmpIndividualByKokyakuCd(this.request.getRequestedSessionId(), this.kokyakuCd);
	}

	/**
	 * すべて追加ボタン
	 * @return
	 */
	public Class doAllAddButton() throws IOException {

		this.hmma013110Logic.addAllTmpIndividual(this.hansokuUserDto.getCompanyCd(), this);

		//検索し直してボタンの状態を変える
		this.doSerch(false);

		return null;
	}

	/**
	 *  追加ボタンのラベルのダイナミックプロパティ
	 * @return　function名
	 */
	public boolean getAddButtonDisabled() {
		if (this.kokyakuItems.get(this.kokyakuIndex).isAddFlg()) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 *  追加ボタンのラベルのダイナミックプロパティ
	 * @return　function名
	 */
	public String getAddButtonClass() {
		if (this.kokyakuItems.get(this.kokyakuIndex).isAddFlg()) {
			return "addButtonMG_off";
		} else {
			return "addButtonMG";
		}
	}

	/**
	 *  追加ボタンの名のダイナミックプロパティ
	 * @return　function名
	 */
	public String getAddButtonName() {
		return "addButton"+this.kokyakuItems.get(this.kokyakuIndex).getCompanyCd()+"_"+this.kokyakuItems.get(this.kokyakuIndex).getKokyakuCd();
	}

	/**
	 *  追加ボタンの押下ダイナミックプロパティ
	 * @return　function名
	 */
	public String getAddButtonOnclick() {
		return "addTableRow(" + this.kokyakuItems.get(this.kokyakuIndex).getCompanyCd()+", "+this.kokyakuItems.get(this.kokyakuIndex).getKokyakuCd() + ");";
	}


	/**
	 * 検索条件クリア
	 * @return　
	 */
	private void clearSenqTarget() {

		senqTargetTadd = null;
		senqTargetKokbn = null;
		senqTargetSex = null;
		senqTargetArea = null;
		senqTargetJob = null;
		senqTargetGene = null;
		senqTargetKyaKanriGrp = null;

	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 決定ボタン処理
	 */

	@TakeOver(type=TakeOverType.INCLUDE, properties="enqNo,enqName,enqOpenDate,enqOpenTime,enqOpenTimeHour,enqOpenTimeMin,enqCloseDate,enqCloseTime,enqCloseTimeHour,enqCloseTimeMin,enqNoTermLimit,enqNote,nameflg,nickflg,telflg,ageflg,sexflg,jobflg,maddflg,addcdflg,addflg,incomeflg,familyflg,enqqKbn,enqQuestionIndex,enqQuestionItems,enqqDispOrder,enqqText,enqqRequiredFlg,enqOpenType,enqSendClient,linktext,bgcolfield,fontcolfield,bdcolfield,enqNo4Param,windowRetPage,senqIndividualKokyakuCnt,iniSenqIndividualKokyakuCnt,sabunKokyakuCnt,senqTargetKbn,senqFromMadd,senqFromName,senqSendKbn,senqSubject,senqSendDate,senqSendTime,senqSendTimeStr,senqText,senqFooter,attachFileHtmlImgUrl,attachFileHtmlImgFlg,senqTextText,senqTextHtml,senqFooterText,senqFooterHtml,enqTempDir,senqTextFormat,mgTextMethod,schKyaAddCdItems,senqTargetTaddItems,senqTargetKokbnItems,senqTargetSexItems,senqTargetAreaItems,senqTargetJobItems,senqTargetGeneItems,senqTargetKyaKanriGrpItems,schKyaMailAddress,senqTargetTadd,senqTargetKokbn,senqTargetSex,senqTargetArea,protectSenqTargetAreaItems,senqTargetJob,protectSenqTargetJobItems,senqTargetGene,protectSenqTargetGeneItems,senqTargetKyaKanriGrp,protectSenqTargetKyaKanriGrpItems,fromListFlg")
	public Class doDecide() {

		if( false == GrStr.isBlank( this.senqSendTimeStr ) ) {
			this.senqSendTime = GrDate.strToTimestamp( "1970/01/01 " + this.senqSendTimeStr, "yyyy/MM/dd HH:mm" );
		}

		this.clearSenqTarget();

		//顧客一覧へ
		return Hmma013111Page.class;
	}

	/**
	 * 戻るボタン処理
	 */
	public Class doBackPage() throws IOException {

		if( false == GrStr.isBlank( this.senqSendTimeStr ) ) {
			this.senqSendTime = GrDate.strToTimestamp( "1970/01/01 " + this.senqSendTimeStr, "yyyy/MM/dd HH:mm" );
		}

		//編集を元に戻す
		this.doEditClear();

		this.clearSenqTarget();

		//テンポラリ配信リストの削除
		this.enqueteLogic.delTmpIndividualBySessionId(this.request.getRequestedSessionId());

		return Hmma013108Page.class;
	}

	/**
	 * 送信元情報の入力画面へ遷移
	 */
	public Class doHmma013112() {

		return Hmma013112Page.class;
	}

	/**
	 * 本文の作成画面へ遷移
	 */
	public Class doHmma013113() {

		return Hmma013113Page.class;
	}

	/**
	 * 配信日時の入力画面へ遷移
	 */
	public Class doHmma013117() {

		return Hmma013117Page.class;
	}

	/**
	 * 登録内容の確認画面へ遷移
	 */
	public Class doHmma013118() {

		return Hmma013118Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 *  その他検索条件の表示
	 * @return　cssのクラス名
	 */
	public String getstep1otherStyle() {
		if (this.step1otherOpen) {
			return "";
		} else {
			return "display:none;";
		}
	}

	/**
	 * その他検索条件画像表示
	 * @return
	 */
	public String getopenCloseSrc() {
		if (this.step1otherOpen) {
			return "../../../img/hmma/buttons/close_detail.gif";
		} else {
			return "../../../img/hmma/buttons/open_detail.gif";
		}
	}

	/**
	 *  顧客一覧の住所ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKyaAddTp1Title() {
		return this.kokyakuItems.get(this.kokyakuIndex).getKyaAddressDsp();
	}

	/**
	 * 顧客一覧の偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getKorowStyleClass() {
		return (this.kokyakuIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * PCアンケートリンク
	 * @return
	 */
	public String getpcEnqFormHref() throws IOException {

		return this.hmProp.rPropStr("hmma.webapp.view.url") + "hmma/hmma013/hmma01322.html?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&enqNo=" + this.enqNo4Param;
	}

	/**
	 * 携帯アンケートリンク
	 * @return
	 */
	public String getmbEnqFormHref() throws IOException {

		return this.hmProp.rPropStr("hmmb.webapp.view.url") + "hmmb/hmmb013/hmmb01323.html?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&enqNo=" + this.enqNo4Param;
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

	/**
	 * 公開開始時間(HH時mm分)
	 */
	@TimestampConverter(pattern="HH時mm分")
	public Timestamp getenqOpenTimeDisp() {
		return this.enqOpenTime;
	}

	/**
	 * 公開終了時間(HH時mm分)
	 */
	@TimestampConverter(pattern="HH時mm分")
	public Timestamp getenqCloseTimeDisp() {
		return this.enqCloseTime;
	}

	/**
	 * 顧客検索結果の有無
	 * @return　
	 */
	public boolean isableKokyakuList() {

    	//検索顧客数
        if (this.kokyakuItems != null && this.kokyakuItems.size() > 0) {
        	return true;
        } else {
        	return false;
        }
	}


	/**
	 * step1と2の矢印画像
	 * @return　
	 */
	public String getstep1to2ImgSrc() {

        if (this.pan2Flg) {
        	return "../../../img/hmma/step/step_on_end.gif";
        } else {
        	return "../../../img/hmma/step/step_on_off_.gif";
        }
	}
	/**
	 * step2のパン屑クラス
	 * @return　
	 */
	public String getstep2PanClass() {

        if (this.pan2Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}

	/**
	 * step2と3の矢印画像
	 * @return　
	 */
	public String getstep2to3ImgSrc() {

        if (this.pan2Flg && this.pan3Flg) {
        	return "../../../img/hmma/step/step_end_end.gif";
        } else if (this.pan2Flg && !this.pan3Flg) {
        	return "../../../img/hmma/step/step_end_off.gif";
        } else {
        	return "../../../img/hmma/step/step_off_off_.gif";
        }
	}

	/**
	 * step3のパン屑クラス
	 * @return　
	 */
	public String getstep3PanClass() {

        if (this.pan3Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}

	/**
	 * step3と4の矢印画像
	 * @return　
	 */
	public String getstep3to4ImgSrc() {

        if (this.pan3Flg && this.pan4Flg) {
        	return "../../../img/hmma/step/step_end_end.gif";
        } else if (this.pan3Flg && !this.pan4Flg) {
        	return "../../../img/hmma/step/step_end_off.gif";
        } else {
        	return "../../../img/hmma/step/step_off_off_.gif";
        }
	}
	/**
	 * step4のパン屑クラス
	 * @return　
	 */
	public String getstep4PanClass() {

        if (this.pan4Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}

	/**
	 * step4と5の矢印画像
	 * @return　
	 */
	public String getstep4to5ImgSrc() {

        if (this.pan4Flg && this.pan5Flg) {
        	return "../../../img/hmma/step/step_end_end.gif";
        } else if (this.pan4Flg && !this.pan5Flg) {
        	return "../../../img/hmma/step/step_end_off.gif";
        } else {
        	return "../../../img/hmma/step/step_off_off_.gif";
        }
	}

	/**
	 * step5のパン屑クラス
	 * @return　
	 */
	public String getstep5PanClass() {

        if (this.pan5Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}

	/**
	 * アンケート作成タブのClass
	 * @return　
	 */
	public String getcreateEnqTabClass() {
		if (this.fromListFlg) {
			return "off";
		} else {
			return "stay";
		}
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage013('013110','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage013('013110','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum013110 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum013110;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return Hmma013110Page.TMP_INDIVIDUAL_DISP_CNT.toString();
	}

}
