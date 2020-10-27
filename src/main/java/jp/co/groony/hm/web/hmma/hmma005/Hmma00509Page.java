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
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.StepMailGoodsRankDto;
import jp.co.groony.hm.logic.CompanyLogic;
import jp.co.groony.hm.web.hmma.hmma090.UpLoadFileDto;

/**
 * メルマガ作成
 * 送信元情報の入力
 *
 * @author ikemoto
 *
 */
public class Hmma00509Page extends Hmma005Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * 配信日時区分
	 */
	@SubapplicationScope
	public String smgSendKbn;
	/**
	 * メルマガテンプレート番号
	 */
	@SubapplicationScope
	public Integer mgtNoPd;
	/**
	 * 配信メルマガタイトル
	 */
	@SubapplicationScope
	public String smgTitle;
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
	 * 書式区分（ラジオボタン）
	 */
	@SubapplicationScope
	public String smgTxtFormat;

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
	 * 解除リンク有無
	 */
	@SubapplicationScope
	public boolean smgQuitLink;

	/**
	 * 本文作成方法
	 */
	@SubapplicationScope
	public String mgTextMethod;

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
	@Required(target="doHmma00510,doHmma00516,doHmma00502,doHmma00559,doHmma00560")
	@Email(target="doHmma00510,doHmma00516,doHmma00502,doHmma00559,doHmma00560", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doHmma00510,doHmma00516,doHmma00502,doHmma00559,doHmma00560")
	public String mgFromMadd;
	/**
	 * 送信者表示名
	 */
	@SubapplicationScope
	@Required(target="doHmma00510,doHmma00516,doHmma00502,doHmma00559,doHmma00560")
	@Length(maximum=100, target="doHmma00510,doHmma00516,doHmma00502,doHmma00559,doHmma00560")
	public String mgFromName;
	/**
	 * メルマガ番号（プルダウン）
	 */
	@SubapplicationScope
	public Integer mgNoPd;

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
	 * ANDまたはOR
	 */
	@SubapplicationScope
	public String schAndor;

	/**
	 * キーワード
	 */
	@SubapplicationScope
	public String schKyaKeyWord;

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
	 * 添付ファイル名
	 */
	@SubapplicationScope
	public String attachFileName;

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
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma005_hmma00501";

	/**
	 * 画面ID（ステップメール）
	 */
	private static final String PAGE_ID_STEP_MAIL = "hmma_hmma005_hmma00557";

	/**
	 * 会社TBL DAO
	 */
	public CompanyDao companyDao;

	/**
	 * アプリ利用会社共通ロジック
	 */
	public transient CompanyLogic companyLogic;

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

		//送信元メールアドレス
		mgFromMadd = companyLogic.getPkDomainMailAddress(hansokuUserDto.getCompanyCd());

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
	 * 本文作成方法の選択画面への遷移
	 * @return
	 * @throws IOException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param,oshiraseFlag,roTitle,roText,roToukouOfficeCd,roToukouUserId,categoryCd,roEyeCatchingImgUrl,htmlImageFileItems,tempDir")
	public Class doHmma00510() throws IOException {

		return Hmma00510Page.class;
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
	public Class doHmma00555() {

		//一覧画面に遷移
		return Hmma00555Page.class;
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

		//送信元の情報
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
		//登録内容の確認
		return Hmma00561Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param,oshiraseFlag,roTitle,roText,roToukouOfficeCd,roToukouUserId,categoryCd,roEyeCatchingImgUrl,htmlImageFileItems,tempDir")
	public Class doHmma00562() {


		//特定商品順位が未登録ならば送信元情報入力へ遷移
		if (this.stepMailGoodsRankItems != null && this.stepMailGoodsRankItems.size() == 1) {

    		//登録内容の確認
    		return Hmma00561Page.class;
		} else {

    		//登録内容の確認
    		return Hmma00562Page.class;
		}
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
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * step2と3の矢印画像
	 * @return　
	 */
	public String getstep2to3ImgSrc() {

        if (this.pan2Flg && this.pan3Flg) {
        	return "../../../img/hmma/step/step_on_end.gif";
        } else {
        	return "../../../img/hmma/step/step_on_off_.gif";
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
