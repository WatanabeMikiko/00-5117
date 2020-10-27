/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.EnqTemplateDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;



/**
 * テンプレート参照
 * @author ikemoto
 *
 */
public class Hmma013119Page extends Hmma013Page {

	/**
	 * アンケート名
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
	 * アンケート公開タイプリスト
	 */
	public List<FormListDto> enqOpenTypeItems;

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
	 * アンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo4Param;

	/**
	 * テンプレート名
	 */
	@SubapplicationScope
	public String enqtNameCond;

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
	 * アドレス区分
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
	public String senqTargetArea;
	/**
	 * 配信設定（職業）
	 */
	@SubapplicationScope
	public String senqTargetJob;
	/**
	 * 配信設定（年代）
	 */
	@SubapplicationScope
	public String senqTargetGene;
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
	 * フッター
	 */
	@SubapplicationScope
	public String senqFooter;

	/**
	 * 書式区分（ラジオボタン）
	 */
	@SubapplicationScope
	public String senqTextFormat;

	/**
	 * 顧客グループコード
	 */
	@SubapplicationScope
	public String senqTargetKyaKanriGrp;
	/**
	 * 顧客グループリスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetKyaKanriGrpItems;

	/**
	 * ANDまたはOR
	 */
	@SubapplicationScope
	public String schAndor;

	/**
	 * キーワード
	 */
	@SubapplicationScope
	public String schKyaKeyWord;

	/**
	 * 一覧からの遷移ならばtrue
	 *
	 */
	@SubapplicationScope
	public boolean fromListFlg;
/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma013119Logic hmma013119Logic;

	/**
	 * テンプレが選択されたことを示すフラグ
	 */
	@PageScope
	public boolean selectedFlg;

/*----------------------------------------------*/
/* 検索条件項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 一覧項目										*/
/*----------------------------------------------*/
	/**
	 * テンプレ一覧リストインデックス
	 */
	public int enqtRefIndex;

	/**
	 * テンプレ一覧リスト
	 */
	@PageScope
	public List<EnqTemplateDto> enqtRefItems;

	/**
	 * テンプレート名
	 */
	@PageScope
	public String enqtName;

	/**
	 * テンプレート名(文字数制限)
	 */
	@PageScope
	public String enqtNameCut;

	/**
	 * テンプレートDTO
	 * ※親画面に返す
	 */
	@SubapplicationScope
	public EnqTemplateDto refEnqtDto;

/*----------------------------------------------*/
/* 保持項目				*/
/*----------------------------------------------*/

	/**
	 * 件名
	 */
	@SubapplicationScope
	public String subject;

	/**
	 * 本文
	 */
	@SubapplicationScope
	public String smdText;

	/**
	 * 署名
	 */
	@SubapplicationScope
	public String signature;

	/**
	 * 添付ファイル名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileNameItems;

	/**
	 * 添付ファイル名ハッシュテーブル
	 */
	@SubapplicationScope
	public Hashtable<String, Integer> attachFileNameHt;

	/**
	 * 添付ファイルリスト連番
	 */
	@SubapplicationScope
	public int attachIdx;

	/**
	 * CCで自分にメールを送信するかどうかの判断フラグ
	 */
	@SubapplicationScope
	public boolean selfSendFlg;

	/**
	 * 開封確認要求フラグ
	 */
	@SubapplicationScope
	public boolean confirmOpenFlg;

	/**
	 * テンプレート番号
	 */
	@SubapplicationScope
	public Integer refEnqtNo;

/*----------------------------------------------*/
/* 保持項目(その他)								*/
/*----------------------------------------------*/
	/**
	 * テンプレ番号
	 * ※詳細画面へ渡す
	 */
	@SubapplicationScope
	public Integer enqtNo;

	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public String windowRetPage;
	/**
	 * 個別指定顧客ウインドウに渡すアンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo4Winp;

	/**
	 * アンケート公開タイプ
	 * (01320から引き継ぎ)
	 */
	@SubapplicationScope
	public String enqOpenType;
	/**
	 * アンケート送信対象クライアント
	 * (01320から引き継ぎ)
	 */
	@SubapplicationScope
	public String enqSendClient;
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

	//アンケートフォームまで戻った時用の編集内容保存
	@SubapplicationScope
	public String backSenqFromMadd;
	@SubapplicationScope
	public String backSenqFromName;
	@SubapplicationScope
	public String backSenqSubject;
	@SubapplicationScope
	public Timestamp backSenqSendDate;
	@SubapplicationScope
	public Timestamp backSenqSendTime;
	@SubapplicationScope
	public String backSenqText;
	@SubapplicationScope
	public String backSenqFooter;
	@SubapplicationScope
	public String backSenqSendKbn ;
	@SubapplicationScope
	public String backSenqTargetKokbn;
	@SubapplicationScope
	public String backSenqTargetTadd;
	@SubapplicationScope
	public String backSenqTargetSex;
	@SubapplicationScope
	public String backSenqTargetArea;
	@SubapplicationScope
	public String backSenqTargetJob;
	@SubapplicationScope
	public String backSenqTargetGene;
	@SubapplicationScope
	public String backSenqTargetKyaKanriGrp;
	@SubapplicationScope
	public String backSchAndor;
	@SubapplicationScope
	public String backSchKyaKeyWord;
	@SubapplicationScope
	public String backEnqName;
	@SubapplicationScope
	public String backSenqTargetKbnName;
	@SubapplicationScope
	public String backSenqTextFormat;
	@SubapplicationScope
	public String backSenqTextText;
	@SubapplicationScope
	public String backSenqFooterText;
	@SubapplicationScope
	public String backSenqTextHtml;
	@SubapplicationScope
	public String backSenqFooterHtml;
	@SubapplicationScope
	public boolean backSenqTargetKbnKokyakuFlg;
	@SubapplicationScope
	public boolean backSenqTargetKbnIndividualFlg;

	/**
	 * 本文作成方法
	 */
	@SubapplicationScope
	public String mgTextMethod;
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page013119;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg013119;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum013119;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg013119;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg013119;

	/**
	 * メールテンプレート参照画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum013119;
	/**
	 * メールテンプレート参照画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType013119;
	/**
	 * メールテンプレート参照画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit013119;

	/**
	 * テンプレート挿入時に
	 * 既に入力されている本文を残すかどうかの判断フラグ
	 */
	@SubapplicationScope
	public boolean saveAlreadyInputBody;

	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit013119Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@SubapplicationScope
	public String value;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@SubapplicationScope
	public int pageLimit013119Index;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * アンケートページの埋め込みhtml
	 * またはURL
	 * (01320から引き継ぎ)
	 */
	@SubapplicationScope
	public String htmlCode;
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

		if( false == GrFile.getFnameFromUrl( this.previousViewId ).equals( "hmma01395.html" ) ) {
			this.saveAlreadyInputBody = true;
		}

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

		// メールテンプレートデータ検索
		this.searchMailTemplate( false );

        //前画面での情報が入力されていればリンクを有効にする
    	//「2. 送信元情報の入力」のリンクを有効にするか否か
        if (this.enqNo4Param != null) {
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
        if (this.pan3Flg && this.mgTextMethod != null && this.senqTextFormat != null && this.senqSubject != null && this.senqText != null) {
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

		return null;
	}

	/**
	 * メールテンプレートデータ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void searchMailTemplate( final boolean initPageFlg ) {

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit013119Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// 初期検索時のソート順
		if( GrStr.isBlank( this.sortType013119 ) ) {
			// デフォルトソートはテンプレ名称の昇順
			this.sortType013119 = HmConst.SORT_ENQT_NAME_ASC;
		}

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt =
			this.hmma013119Logic.selectEnqtCnt( this.hansokuUserDto.getCompanyCd(), this.enqtNameCond );

		// ページ遷移情報を設定
		this.setPageMoveInfo( initPageFlg );

		// メールデータ一覧の取得（ページ単位）
		this.enqtRefItems =
			this.hmma013119Logic.selectEnqt( this, this.hansokuUserDto.getCompanyCd() );
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page013119 == null ? 0 : this.page013119;
		this.clkPrevFlg = this.clkPrevFlg013119 == null ? false : this.clkPrevFlg013119;
		this.clkNextFlg = this.clkNextFlg013119 == null ? false : this.clkNextFlg013119;
		this.clkLastFlg = this.clkLastFlg013119 == null ? false : this.clkLastFlg013119;
		this.lastPageNum = this.lastPageNum013119 == null ? 0 : this.lastPageNum013119;

		this.page013119 = null;
		this.clkPrevFlg013119 = null;
		this.clkNextFlg013119 = null;
		this.clkLastFlg013119 = null;
		this.lastPageNum013119 = null;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit013119Items.get( this.pageLimit013119Index );

		this.pageLimit013119 = formListDto.getValue();

		//再検索
		this.searchMailTemplate(true);

		return null;
	}

	/**
	 * 検索
	 * @return
	 */
	public Class doSearch() {

		// データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.searchMailTemplate(true);

		return null;
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 親画面に渡すメンバを設定する
	 * @author Administrator
	 *
	 */
	public Class doSelEnqt() {

		if( null == this.enqtRefItems
				|| 1 > this.enqtRefItems.size() ) {
			return null;
		}

		EnqTemplateDto enqtDto =
			this.enqtRefItems.get( this.enqtRefIndex );

		this.refEnqtDto = enqtDto;

		this.selectedFlg = true;

		return Hmma013115Page.class;
	}

	/**
	 * キャンセル
	 * @return
	 */
	public Class doHmma013113() {

		this.refEnqtDto = null;

		this.selectedFlg = true;

		return Hmma013113Page.class;
	}

	/**
	 * テンプレート詳細画面への遷移
	 * @return
	 */
	public Class doHmma013120() {

		EnqTemplateDto enqtDto = this.enqtRefItems.get( enqtRefIndex );

		this.enqtNo = enqtDto.getEnqtNo();

		return Hmma013120Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma013119Page.class;
	}

	/**
	 * 配信対象の選択画面へ遷移
	 */
	public Class doHmma013110() {

		return Hmma013110Page.class;
	}

	/**
	 * 送信元情報の入力画面へ遷移
	 */
	public Class doHmma013112() {

		return Hmma013112Page.class;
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
	 * 行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getEnqtRefrowStyleClass() {

		return (this.enqtRefIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * テンプレート名クリック時 オンクリックイベント
	 */
	public String getenqtNameLinksOnclick() {

		return "linkSubmit('includeChildBody:hmma013119Form:enqtRefItems:" + this.enqtRefIndex + ":doHmma013120')";
	}

	/**
	 * 選択ボタンクリック時 オンクリックイベント
	 */
	public String getenqtNameButtonOnclick() {

		return "linkSubmit('includeChildBody:hmma013119Form:enqtRefItems:" + this.enqtRefIndex + ":doSelEnqt')";
	}

	/**
	 * ページ遷移リンク ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage013('013119','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage013('013119','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksOnclick() {

		return "movePage013('013119','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 選択ボタン オンクリックイベント
	 * @return
	 */
	public String getdecideOnclick() {
		return "returnSelTemplate(" + this.enqtRefIndex + ")";
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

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
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum013119 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum013119;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit013119;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit013119 = pageLimit;
    }

	/**
	 * １ページブロックのページ数取得
	 * ※デフォルト値以外を使用するので、
	 * スーパークラス（HmPage）のメソッドをオーバライドする。
	 */
	protected int getPageBlockLimit(){

		//パラメータ取得
		Integer integerParam =
			this.hmCommonLogic.getIntegerParam(
					null,
					null,
					"mt.ref.pageblock.limit");
		return integerParam.intValue();
	}
	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用するので、
	 * スーパークラス（HmPage）のメソッドをオーバライドする。
	 */
	protected int getIniPageLimit(){

		//パラメータ取得
		Integer integerParam =
			this.hmCommonLogic.getIntegerParam(
					null,
					null,
					"mt.ref.page.limit");
		return integerParam.intValue();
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
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma013119Form:pageLimit013119Items:" + this.pageLimit013119Index + ":doSelectPageLimit');";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage013('013119','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage013('013119','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit013119Items.get( this.pageLimit013119Index );

		if( null == this.pageLimit013119 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit013119 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * step3と4の矢印画像
	 * @return　
	 */
	public String getstep3to4ImgSrc() {

        if (this.pan3Flg && this.pan4Flg) {
        	return "../../../img/hmma/step/step_on_end.gif";
        } else {
        	return "../../../img/hmma/step/step_on_off_.gif";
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
}
