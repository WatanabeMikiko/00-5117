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
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SendEnqTmpKokyakuDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;


/**
 * アンケート－個別指定顧客登録
 * @author T.Anzawa
 *
 */
public class Hmma01360IfPage extends Hmma013Page {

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
	 * 一時メール内容（書式HTML用）
	 */
	@SubapplicationScope
	public String senqTextHtmlBuf;

	/**
	 * 一時フッタ内容（書式HTML用）
	 */
	@SubapplicationScope
	public String senqFooterHtmlBuf;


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

	/**
	 * その他条件の表示
	 */
	@PageScope
	public boolean step1otherOpen;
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
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01360IfLogic hmma01360IfLogic;

	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;

//	/**
//	 * セッションオブジェクト
//	 */
//	public HttpSession session;


	/**
	 * 選択した顧客のセッションキー
	 */
	private static final String SELECTED_KOKYAKU_LIST_KEY = "hmma01360If_selected_kokyaku";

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
	public Integer page01360If;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01360If;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01360If;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01360If;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01360If;

	/**
	 * 配信メルマガ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01360If;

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

		//検索結果の一覧
		this.kokyakuItems = new ArrayList<KokyakuDto>();

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//2010/03/31 ikemoto ウイザード化により、個別指定固定に変更
		this.senqTargetKbn = HmConst.SENQ_TARGETKBN_INDIVIDUAL;

		//都道府県リストの設定
		this.schKyaAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);

		//アドレス区分リストの設定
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


//		// 顧客グループリスト
		this.senqTargetKyaKanriGrpItems =
			this.hmKokyakuKanriGroupLogic.getKyaKanrilGrpFormList( this.hansokuUserDto.getCompanyCd() );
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

    	//戻るボタン押下でデータを戻す必要があるため、テンポラリ配信リストからバックアップ
    	this.hmma01360IfLogic.regBakIndividual(this.request.getRequestedSessionId());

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

    	//検索顧客数
        if (this.kokyakuItems != null) {
        	this.kokyakuCnt = this.kokyakuItems.size();
        } else {
        	this.kokyakuCnt = 0;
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
			this.hmma01360IfLogic.selCountKokyakuPage(this.hansokuUserDto.getCompanyCd(), this);
		this.kokyakuCnt = this.allDataCnt;

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 顧客一覧の取得（ページ単位）
		this.kokyakuItems =
			this.hmma01360IfLogic.selKokyakuPage(this.hansokuUserDto.getCompanyCd(), this, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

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

		this.page = this.page01360If == null ? 0 : this.page01360If;
		this.clkPrevFlg = this.clkPrevFlg01360If == null ? false : this.clkPrevFlg01360If;
		this.clkNextFlg = this.clkNextFlg01360If == null ? false : this.clkNextFlg01360If;
		this.clkLastFlg = this.clkLastFlg01360If == null ? false : this.clkLastFlg01360If;
		this.lastPageNum = this.lastPageNum01360If == null ? 0 : this.lastPageNum01360If;

		this.page01360If = null;
		this.clkPrevFlg01360If = null;
		this.clkNextFlg01360If = null;
		this.clkLastFlg01360If = null;
		this.lastPageNum01360If = null;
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
			if ((tmpAllDataCnt%Hmma01360IfPage.TMP_INDIVIDUAL_DISP_CNT) == 0) {
				this.tmpNowPageNum = tmpAllDataCnt/Hmma01360IfPage.TMP_INDIVIDUAL_DISP_CNT;
			} else {
				this.tmpNowPageNum = (int)Math.floor(tmpAllDataCnt/Hmma01360IfPage.TMP_INDIVIDUAL_DISP_CNT)+1;
			}
		}

		List<SendEnqTmpKokyakuDto> list;
		int tmpDispCntFrom = 0;
		if (tmpAllDataCnt > 0) {
   			tmpDispCntFrom =(this.tmpNowPageNum-1)*Hmma01360IfPage.TMP_INDIVIDUAL_DISP_CNT;
    		list = this.enqueteLogic.selTmpIndividualBySessionId(
    				this.request.getRequestedSessionId(), tmpDispCntFrom, Hmma01360IfPage.TMP_INDIVIDUAL_DISP_CNT);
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
		if(this.hmma01360IfLogic.isExistTmpIndividualKokyaku(this.request.getRequestedSessionId(), this.kokyakuCd)){
			return null;
		}
		//テンポラリ配信リストに追加
		this.hmma01360IfLogic.regTmpIndividualKokyaku(this.request.getRequestedSessionId(), this.kokyakuCd, this.getHansokuUserDto().getHaUserId());

		return this.enqueteLogic.selTmpIndividualByKokyakuCd(this.request.getRequestedSessionId(), this.kokyakuCd);

	}

	/**
	 * すべて追加ボタン
	 * @return
	 */
	public Class doAllAddButton() throws IOException {

		this.hmma01360IfLogic.addAllTmpIndividual(this.hansokuUserDto.getCompanyCd(), this);

		//検索し直してボタンの状態を変える
		this.doSerch(false);

		return null;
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
	public String doDecide() {

		senqTextHtml = senqTextHtmlBuf;
		senqFooterHtml = senqFooterHtmlBuf;

		if( false == GrStr.isBlank( this.senqSendTimeStr ) ) {
			this.senqSendTime = GrDate.strToTimestamp( "1970/01/01 " + this.senqSendTimeStr, "yyyy/MM/dd HH:mm" );
		}

		this.clearSenqTarget();

		//バックアップ配信リストの削除
		this.hmma01360IfLogic.delBakIndividual(this.request.getRequestedSessionId());


		return this.windowRetPage;
	}

	/**
	 * 戻るボタン処理
	 */
	public String doBackPage() throws IOException {

		senqTextHtml = senqTextHtmlBuf;
		senqFooterHtml = senqFooterHtmlBuf;

		if( false == GrStr.isBlank( this.senqSendTimeStr ) ) {
			this.senqSendTime = GrDate.strToTimestamp( "1970/01/01 " + this.senqSendTimeStr, "yyyy/MM/dd HH:mm" );
		}

		//編集を元に戻す
		this.doEditClear();

		this.clearSenqTarget();

		//バックアップからテンポラリ配信リストへ戻す
		this.hmma01360IfLogic.restrTmpIndividual(this.request.getRequestedSessionId());

		return this.windowRetPage;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/



	/**
	 *  追加ボタンの押下ダイナミックプロパティ
	 * @return　function名
	 */
	public String getAddButtonOnclick() {
		return "addTableRow(" + this.kokyakuItems.get(this.kokyakuIndex).getCompanyCd()+", "+this.kokyakuItems.get(this.kokyakuIndex).getKokyakuCd() + ");";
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
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage013('01360If','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage013('01360If','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01360If = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01360If;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return Hmma01360IfPage.TMP_INDIVIDUAL_DISP_CNT.toString();
	}

}
