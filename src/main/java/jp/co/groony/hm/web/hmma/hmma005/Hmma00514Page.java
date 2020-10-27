/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.Hashtable;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MgTemplateDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.StepMailGoodsRankDto;
import jp.co.groony.hm.web.hmma.hmma090.UpLoadFileDto;
import jp.co.groony.util.GrStr;

/**
 * メルマガ作成
 * テンプレートの選択
 *
 * @author ikemoto
 *
 */
public class Hmma00514Page extends Hmma005Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * 配信日時区分
	 */
	@SubapplicationScope
	public String smgSendKbn;
	/**
	 * 配信日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	public Timestamp smgSendDate;
	/**
	 * 配信時間(HH:mm)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm")
	public Timestamp smgSendTime;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 配信先区分
	 */
	@SubapplicationScope
	public String mgTargetKbn;
	/**
	 * アドレス区分
	 */
	@SubapplicationScope
	public String mgTargetTadd;
	/**
	 * メルマガ送信アカウント
	 */
	@SubapplicationScope
	public String mgFromMadd;
	/**
	 * 送信者表示名
	 */
	@SubapplicationScope
	public String mgFromName;
	/**
	 * メルマガ番号（プルダウン）
	 */
	@SubapplicationScope
	public Integer mgNoPd;
	/**
	 * メルマガテンプレート番号（プルダウン）
	 */
	@SubapplicationScope
	@Required(target="doHmma00512")
	public Integer mgtNoPd;
	/**
	 * 配信メルマガタイトル
	 */
	@SubapplicationScope
	public String smgTitle;
	/**
	 * 配信メルマガ本文
	 */
	@SubapplicationScope
	public String smgText;
	/**
	 * 配信メルマガフッター
	 */
	@SubapplicationScope
	public String smgFooter;

	/**
	 * 添付ファイル
	 */
	@PageScope
	public UploadedFile attachFile;

	/**
	 * 添付ファイル名
	 */
	@SubapplicationScope
	public String attachFileName;

	/**
	 * 添付ファイル名リストインデックス
	 */
	public int attachFileNameIndex;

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
	 * 配信設定（顧客区分）
	 */
	@SubapplicationScope
	public String mgTargetKokbn;
	/**
	 * 配信設定（性別）
	 */
	@SubapplicationScope
	public String mgTargetSex;
	/**
	 * 配信設定（エリア）
	 */
	@SubapplicationScope
	public String mgTargetArea;
	/**
	 * 配信設定（職業）
	 */
	@SubapplicationScope
	public String mgTargetJob;
	/**
	 * 配信設定（年代）
	 */
	@SubapplicationScope
	public String mgTargetGene;

	/**
	 * 顧客グループコード
	 */
	@SubapplicationScope
	public Integer kyaKanriGrpCd;
	/**
	 * 顧客グループリスト
	 */
	@SubapplicationScope
	public List<FormListDto> kyaKanriGrpCdItems;

	/**
	 * 書式区分（ラジオボタン）
	 */
	@SubapplicationScope
	public String smgTxtFormat;

	/**
	 * メール画像
	 */
	@PageScope
	public UploadedFile attachFileHtmlImg;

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
	public String smgTextText;

	/**
	 * 一時メール内容（書式HTML用）
	 */
	@SubapplicationScope
	public String smgTextHtml;

	/**
	 * 一時フッター内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String smgFooterText;

	/**
	 * 一時フッター内容（書式HTML用）
	 */
	@SubapplicationScope
	public String smgFooterHtml;

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String smgTempDir;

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
	 * 解除リンク有無
	 */
	@SubapplicationScope
	public boolean smgQuitLink;

	/**
	 * 本文作成方法
	 */
	@SubapplicationScope
	public String mgTextMethod;

	/**
	 * テンプレート名（検索条件）
	 */
	@PageScope
	public String schMgtName;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * アドレス区分リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetTaddItems;
	/**
	 * メルマガリスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> mgNoPdItems;
	/**
	 * メルマガテンプレートリスト（プルダウン用）
	 */
	@PageScope
	public List<MgTemplateDto> mgtNoPdItems;
	/**
	 * メルマガテンプレートインデックス
	 */
	@PageScope
	public int mgtNoPdIndex;
	/**
	 * 配信メルマガ添付画像テンポラリフォルダの添付画像URL
	 */
	@PageScope
	public String smgTempImageUrl;
	/**
	 * 配信メルマガ添付画像テンポラリフォルダの添付画像
	 */
	@PageScope
	public String smgTempImage;

	/**
	 * 配信設定（顧客区分）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetKokbnItems;
	/**
	 * 配信設定（性別）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetSexItems;
	/**
	 * 配信設定（エリア）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetAreaItems;
	/**
	 * 配信設定（職業）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetJobItems;
	/**
	 * 配信設定（年代）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetGeneItems;
	/**
	 * 配信除外者登録人数
	 */
	@PageScope
	public Integer mgExceptKokyakuCnt;
	/**
	 * 個別指定人数
	 */
	@PageScope
	public Integer mgIndividualKokyakuCnt;

	/**
	 * テンプレート名
	 */
	@PageScope
	public String mgtName;


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class windowRetPage;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガ添付画像テンポラリフォルダに添付画像が登録されているか
	 */
	@PageScope
	public boolean smgTempImageFlg;

	/**
	 * 添付ファイル処理フラグ
	 * ※trueの場合initialize実行時に添付ファイルをダウンロードする
	 */
	public boolean attachProcFlg;

	/**
	 * 選択された添付ファイルのリスト内インデックス
	 */
	public int selAttachIdx;

	/**
	 * ウインドウ制御変数(hidden)
	 */
	@PageScope
	public String windowCtrl;

	/**
	 * 配信先設定：読者グループ
	 */
	@PageScope
	public boolean docGrp;

	/**
	 * 配信先設定：顧客絞り込み
	 */
	@PageScope
	public boolean focusCustomer;

	/**
	 * 配信先設定：読者グループ
	 */
	@PageScope
	public boolean selectCustomer;

	/**
	 * メルマガ配信先区分が「顧客登録者に配信する」かどうかのフラグ
	 */
	@SubapplicationScope
	public boolean mgTargetkbnKokyakuFlg;

	/**
	 * 配信先区分フラグ（顧客登録者から個別指定して配信する）
	 */
	@SubapplicationScope
	public boolean mgTargetKbnIndividualFlg;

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
	 * ステップ項目
	 */
	@SubapplicationScope
	public Integer stmgStepItemCd;

	/**
	 * 配信条件日数
	 */
	@SubapplicationScope
	public Integer stmgStepDay;

	/**
	 * ステップメールの登録店舗
	 */
	@SubapplicationScope
	public Integer stmgOfficeCd;

	/**
	 * 特定商品ID（パラメータ用）
	 */
	@SubapplicationScope
	public String goodsId4Param;

	/**
	 * ステップメール特定商品
	 */
	@SubapplicationScope
	public List<StepMailGoodsRankDto> stepMailGoodsRankItems;

	/**
	 * お知らせフラグ
	 */
	@SubapplicationScope
	public boolean oshiraseFlag = false;

	/**
	 * タイトル
	 */
	@SubapplicationScope
	public String roTitle;

	/**
	 * 本文（本文に含まれる画像リンクは絶対URL）
	 */
	@SubapplicationScope
	public String roText;

	/**
	 * 投稿店舗コード
	 */
	@SubapplicationScope
	public Integer roToukouOfficeCd;

	/**
	 * 投稿スタッフID
	 */
	@SubapplicationScope
	public String roToukouUserId;

	/**
	 * カテゴリコード
	 * 複数選択
	 */
	@SubapplicationScope
	public Integer[] categoryCd;

	/**
	 * アイキャッチ画像 絶対URL
	 */
	@SubapplicationScope
	public String roEyeCatchingImgUrl;

	/**
	 * htmlアップロード画像リスト
	 */
	@SubapplicationScope
	public List<UpLoadFileDto> htmlImageFileItems;

	/**
	 * 画像の一時フォルダ
	 */
	@SubapplicationScope
	public String tempDir;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00514;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00514;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00514;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00514;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00514;

	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit00514Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@SubapplicationScope
	public String value;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@SubapplicationScope
	public int pageLimit00514Index;

	/**
	 * 配信メルマガ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00514;
	/**
	 * 配信メルマガ一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00514;
	/**
	 * 配信メルマガ一覧画面の１ページのデータ表示件数【検索キー】
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00514;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00501Logic hmma00501Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma005_hmma00501";

	/**
	 * 画面ID（ステップメール）
	 */
	private static final String PAGE_ID_STEP_MAIL = "hmma_hmma005_hmma00557";

	/**
	 * メルマガ作成確認画面Viewid
	 */
	private static final String HMMA00502_VIEWID = "hmma00502.html";
	/**
	 * 顧客除外
	 */
	private static final String HMMA00550IF_VIEWID = "hmma00550If.html";
	/**
	 * 顧客指定
	 */
	private static final String HMMA00551IF_VIEWID = "hmma00551If.html";

	/**
	 * 会社TBL DAO
	 */
	public CompanyDao companyDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		if (isStepMail()) {
    		//画面権限のチェック
    		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID_STEP_MAIL, PAGE_ID_STEP_MAIL)){
    			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
    		}
		} else {

    		//画面権限のチェック
    		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
    			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
    		}
		}


		if (GrStr.isBlank(this.pageLimit00514)) {
			this.pageLimit00514 = "10";
		}
		//テンプレートの検索
		this.mgtSerch(false);

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

    	//今月送信可能メルマガ件数
    	this.getMailSendAbleCnt();

        //前画面での情報が入力されていればリンクを有効にする
    	//「2. 送信元情報の入力」のリンクを有効にするか否か
        if ( this.mgFromMadd != null && this.mgFromName != null) {
        	this.pan2Flg = true;
        } else {
        	this.pan2Flg = false;
        }
    	//「3. 本文の作成」のリンクを有効にするか否か
        if (this.pan2Flg && this.mgFromMadd != null && this.mgFromName != null) {
        	this.pan3Flg = true;
        } else {
        	this.pan3Flg = false;
        }
    	//「4. 配信日時の入力」のリンクを有効にするか否か
        if (this.pan3Flg && (this.mgTextMethod != null || this.mgtNoPd != null)
        		&& this.smgTxtFormat != null && this.smgTitle != null && this.smgText != null
        		&& (this.smgSendKbn != null || isStepMail() && stmgStepDay != null)) {
        	this.pan4Flg = true;
        } else {
        	this.pan4Flg = false;
        }
    	//「5. 登録内容の確認」のリンクを有効にするか否か
        if (this.pan4Flg && (this.smgSendKbn != null || isStepMail() && stmgStepDay != null)) {
        	this.pan5Flg = true;
        } else {
        	this.pan5Flg = false;
        }
		return null;
	}

	/**
	 * 検索ボタン処理
	 * @return
	 */
	public Class doSerch() throws IOException {

		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.mgtSerch(true);

		return null;
	}

	/**
	 * テンプレートの検索
	 * @return
	 * @throws IOException
	 */
	public Class mgtSerch(final boolean initPageFlg) throws IOException {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit00514Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//全件数取得
		this.allDataCnt =
			this.mailMagazineLogic.getMgTemplateDtoListCnt(this.getHansokuUserDto().getCompanyCd(), this.schMgtName);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//メルマガテンプレートリスト（プルダウン）の設定　※Ajaxで変えられるのでprerenderで設定
		this.mgtNoPdItems =
			this.mailMagazineLogic.getMgTemplateDtoList(
					this.getHansokuUserDto().getCompanyCd(), this.schMgtName,
					this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00514 == null ? 0 : this.page00514;
		this.clkPrevFlg = this.clkPrevFlg00514 == null ? false : this.clkPrevFlg00514;
		this.clkNextFlg = this.clkNextFlg00514 == null ? false : this.clkNextFlg00514;
		this.clkLastFlg = this.clkLastFlg00514 == null ? false : this.clkLastFlg00514;
		this.lastPageNum = this.lastPageNum00514 == null ? 0 : this.lastPageNum00514;

		this.page00514 = null;
		this.clkPrevFlg00514 = null;
		this.clkNextFlg00514 = null;
		this.clkLastFlg00514 = null;
		this.lastPageNum00514 = null;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit00514Items.get( this.pageLimit00514Index );

		this.pageLimit00514 = formListDto.getValue();

		//再検索
		this.mgtSerch(true);

		return null;
	}


	/**
	 * 本文入力画面への遷移
	 * @return
	 * @throws IOException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param,oshiraseFlag,roTitle,roText,roToukouOfficeCd,roToukouUserId,categoryCd,roEyeCatchingImgUrl,htmlImageFileItems,tempDir")
	public Class doHmma00512() throws IOException {

		return Hmma00512Page.class;
	}

	/**
	 * テンプレート詳細画面への遷移
	 * @return
	 * @throws IOException
	 */
	public Class doHmma00525() throws IOException {

		return Hmma00525Page.class;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo, mgNoPd00500,pageNum00500,sortType00500,pageLimit00500")
	public Class doHmma00500() {

		//一覧画面に遷移
		return Hmma00500Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param,oshiraseFlag,roTitle,roText,roToukouOfficeCd,roToukouUserId,categoryCd,roEyeCatchingImgUrl,htmlImageFileItems,tempDir")
	public Class doHmma00510() {

		//本文作成方法
		return Hmma00510Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param,oshiraseFlag,roTitle,roText,roToukouOfficeCd,roToukouUserId,categoryCd,roEyeCatchingImgUrl,htmlImageFileItems,tempDir")
	public Class doHmma00554If() {

		//配信先の選択
		return Hmma00554IfPage.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param,oshiraseFlag,roTitle,roText,roToukouOfficeCd,roToukouUserId,categoryCd,roEyeCatchingImgUrl,htmlImageFileItems,tempDir")
	public Class doHmma00509() {

		//送信元情報
		return Hmma00509Page.class;
	}

	/**
	 * 「4. 配信日時の入力」のリンク
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param,oshiraseFlag,roTitle,roText,roToukouOfficeCd,roToukouUserId,categoryCd,roEyeCatchingImgUrl,htmlImageFileItems,tempDir")
	public Class doHmma00516() {

		return Hmma00516Page.class;
	}

	/**
	 * 「3. 配信日の入力」のリンク（ステップメール）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param,oshiraseFlag,roTitle,roText,roToukouOfficeCd,roToukouUserId,categoryCd,roEyeCatchingImgUrl,htmlImageFileItems,tempDir")
	public Class doHmma00559() {

		return Hmma00559Page.class;
	}

	/**
	 * 「5. 登録内容の確認」のリンク
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param,oshiraseFlag,roTitle,roText,roToukouOfficeCd,roToukouUserId,categoryCd,roEyeCatchingImgUrl,htmlImageFileItems,tempDir")
	public Class doHmma00502() {
		//登録内容の確認
		return Hmma00502Page.class;
	}

	/**
	 * 「4. 登録内容の確認」のリンク（ステップメール）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param,oshiraseFlag,roTitle,roText,roToukouOfficeCd,roToukouUserId,categoryCd,roEyeCatchingImgUrl,htmlImageFileItems,tempDir")
	public Class doHmma00560() {
		//登録内容の確認
		return Hmma00560Page.class;
	}

	/**
	 * 「特定商品選択」のリンク（ステップメール）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param,oshiraseFlag,roTitle,roText,roToukouOfficeCd,roToukouUserId,categoryCd,roEyeCatchingImgUrl,htmlImageFileItems,tempDir")
	public Class doHmma00561() {
		//特定商品選択
		return Hmma00561Page.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		if (isStepMail()) {
			this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID_STEP_MAIL, "doHmma00500-999");
		} else {
			this.doHmma00500999AuthFlg = true;
		}

		this.doHmma00400999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00400-999");
		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
		this.doHmma00600999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00600-999");
		this.doHmma00700999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00700-999");
		this.doHmma00557999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00557-999");
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma00514Page.class;
	}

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
		this.pageNum00514 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00514;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00514;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00514 = pageLimit;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSmgrowStyleClass() {
		return (mgtNoPdIndex + 1) % 2 == 0 ? "table_alt" : "";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00514Form:pageLimit00514Items:" + this.pageLimit00514Index + ":doSelectPageLimit');";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage005('00514','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage005('00514','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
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
	 * テンプレート名のオンクリックイベント
	 * @return
	 */
	public String getmgtNameLinkOnclick() {

		return 	"gotoHmma00525('" + this.mgtNoPdItems.get(this.mgtNoPdIndex).getMgtNo() + "');";
	}

	/**
	 * 選択ボタンのオンクリックイベント
	 * @return
	 */
	public String getmgtNameButtonOnclick() {

		return 	"gotoHmma00512('" + this.mgtNoPdItems.get(this.mgtNoPdIndex).getMgtNo() + "');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit00514Items.get( this.pageLimit00514Index );

		if( null == this.pageLimit00514 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00514 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * メルマガ管理タブのクラス
	 * @return　
	 */
	public String getmailMazineTabClass() {

        if (this.stmgStepItemCd == null) {
        	return "stay";
        } else {
        	return "off";
        }
	}

	/**
	 * ステップメール管理タブのクラス
	 * @return　
	 */
	public String getstepMailTabClass() {

        if (this.stmgStepItemCd == null) {
        	return "off";
        } else {
        	return "stay";
        }
	}

	/**
	 * ステップメールか否か
	 * @return
	 */
	public boolean isStepMail() {

        if (this.stmgStepItemCd == null) {
        	return false;
		} else {
			return true;
		}
	}

	/**
	 * 特定商品メールか否か
	 *
	 * @return
	 */
	public boolean isStepMailGoods() {

		if (HmConst.STEP_MAIL_GOODS.equals(this.stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}
}
