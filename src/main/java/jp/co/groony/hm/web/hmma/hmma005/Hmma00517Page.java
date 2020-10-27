/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.StepMailGoodsRankDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * メルマガ作成
 * テンプレート登録画面
 *
 * @author ikemoto
 *
 */
public class Hmma00517Page extends Hmma005Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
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
	 * アドレス区分名称
	 */
	@PageScope
	public String mgTargetTaddName;
	/**
	 * 配信先区分名称
	 */
	@PageScope
	public String mgTargetKbnName;
	/**
	 * 配信先（顧客区分）名称
	 */
	@PageScope
	public String mgTargetKokbnName;
	/**
	 * 配信先（性別）名称
	 */
	@PageScope
	public String mgTargetSexName;
	/**
	 * 配信先（エリア）名称
	 */
	@PageScope
	public String mgTargetAreaName;
	/**
	 * 配信先（職業）名称
	 */
	@PageScope
	public String mgTargetJobName;
	/**
	 * 配信先（年代）名称
	 */
	@PageScope
	public String mgTargetGeneName;

	/**
	 * テスト送信先メールアドレス
	 */
	@PageScope
	public String sendTestMadd;

	/**
	 * テンプレート名
	 */
	@PageScope
	@Required(target="doTemplateReg")
	@Length(maximum=100, target="doTemplateReg")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doTemplateReg")
	public String mgtName;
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
	 * ANDまたはOR
	 */
	@PageScope
	public boolean schAndorFlg;

	/**
	 * キーワード
	 */
	@PageScope
	public boolean schKyaKeyWordFlg;

	/**
	 * 配信先（顧客グループ名）
	 */
	@PageScope
	public String kyaKanriGrpName;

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
	 * メルマガ配信日時区分が「日時指定配信」かどうかのフラグ
	 */
	@PageScope
	public boolean smgSendDatetimeTimerFlg;

	/**
	 * 配信先区分フラグ（顧客登録者から個別指定して配信する）
	 */
	@SubapplicationScope
	public boolean mgTargetKbnIndividualFlg;

	/**
	 * HTMLで使用している画像ファイルの物理パス
	 */
	@PageScope
	public List<String> htmlImgFileList;

	/**
	 * 新規登録テンプレート番号
	 */
	@PageScope
	public Integer insMgtNo;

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

	/**
	 * 画面ロジック
	 */
	public transient Hmma00517Logic hmma00517Logic;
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

		return null;
	}

	/**
	 * メルマガテンプレート登録トランザクション
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo, mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,mgTargetKbn,mgNoPd,mgTargetTadd,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,kyaKanriGrpCdItems,schAndor,schKyaKeyWord,mgTargetTaddItems,mgTargetKokbnItems,mgTargetSexItems,mgTargetAreaItems,mgTargetJobItems,mgTargetGeneItems,windowRetPage,mgFromMadd,mgFromName,mgTextMethod,smgTxtFormat,smgTitle,smgText,smgFooter,attachFileName,attachFileNameItems,attachFileNameHt,attachIdx,attachFileHtmlImgUrl,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,smgQuitLink,mgtNoPd,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param")
	public Class doTemplateReg()
	throws SRuntimeException, IOException {

		//データチェック
//		this.hmCommonLogic.validateUploadImg(this.uploadedFile);

		//登録
		this.hmma00517Logic.doInsert(this);
		this.insMgtNo = this.hmma00517Logic.getInsMgtNo();

		//テンプレート保存のため本文の保持
		String smgTextBuf = this.smgText;
		String smgFooterBuf = this.smgFooter;

		if (GrStr.isBlank(this.smgFooter)) { this.smgFooter = ""; }
		if (GrStr.isBlank(this.smgText)) { this.smgText = ""; }
		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		this.smgText = this.smgText.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.smgText = this.smgText.replace("\\", "/");
		this.smgFooter = this.smgFooter.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.smgFooter = this.smgFooter.replace("\\", "/");

		//tempフォルダ名がnullならば画像なし、またはテンプレートからの本文生成
		if (!GrStr.isBlank(this.smgTempDir)) {
    		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
			String srcStr = "";
			if (!this.isStepMail()) {

				srcStr = HmConst.SMG_FOLDER_NAME + "/" + HmConst.TEMP_FOLDER_NAME + "/" + this.smgTempDir + "/";
			} else {

				srcStr = HmConst.SMG_STEP_FOLDER_NAME + "/" + HmConst.TEMP_FOLDER_NAME + "/" + this.smgTempDir + "/";
			}
    		String destStr = HmConst.MGT_FOLDER_NAME + "/" + insMgtNo + "/";
    		this.smgText = this.smgText.replace(srcStr, destStr);
    		this.smgFooter = this.smgFooter.replace(srcStr, destStr);
		}

		//テンプレートからの作成ならば画像を配信メールフォルダにコピーして
		//URLを書き換える
		String mgtRegex = ".*company/[0-9]+/mgt/[0-9]+/mghtmlimg.*";
		if (this.smgText.matches(mgtRegex) || this.smgFooter.matches(mgtRegex)) {
    		//本文のsrcで使用しているURLをテンプレートフォルダから正規フォルダへ書き換える
    		String srcStr = HmConst.MGT_FOLDER_NAME + "/[0-9]+/" + HmConst.MG_HTML_IMG_FOLDER_NAME;
    		String destStr = HmConst.MGT_FOLDER_NAME + "/" + this.insMgtNo + "/" + HmConst.MG_HTML_IMG_FOLDER_NAME;
    		this.smgText = this.smgText.replaceAll(srcStr, destStr);
    		this.smgFooter = this.smgFooter.replaceAll(srcStr, destStr);
		}

		//更新
		this.hmma00517Logic.updMgTemplate(this);

		//一時フォルダからメルマガNoフォルダへHTML画像を移動
		if (!this.isStepMail()) {

			this.hmma00517Logic.moveMgttmp(this);
		} else {

			this.hmma00517Logic.moveMgttmpStep(this);
		}

		//イメージフォルダのパス
		String imagePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.MGT_FOLDER_NAME + File.separator + this.insMgtNo + File.separator +
			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator;

		//HTMLで未使用のファイルを削除（フッタはテンプレートに保存しないので対象外）
		this.hmCommonLogic.deleteNoUseHtmlImgFile(this.smgText, imagePath);

		//ファイルアップロード
		if(null != this.attachFileNameItems && this.attachFileNameItems.size() > 0){
			if (!this.isStepMail()) {

				this.hmma00517Logic.copySmgTmpImage2Smg(this.hmma00517Logic.getInsMgtNo(), this.hansokuUserDto);
			} else {

				this.hmma00517Logic.copyStmgTmpImage2Stmg(this.hmma00517Logic.getInsMgtNo(), this.hansokuUserDto);
			}
		}

		//本文を元に戻す
		this.smgText = smgTextBuf;
		this.smgFooter = smgFooterBuf;

		//本文確認画面に遷移
		return Hmma00515Page.class;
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
	@TakeOver(type=TakeOverType.INCLUDE, properties="schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo, mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,mgTargetKbn,mgNoPd,mgTargetTadd,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,kyaKanriGrpCdItems,schAndor,schKyaKeyWord,mgTargetTaddItems,mgTargetKokbnItems,mgTargetSexItems,mgTargetAreaItems,mgTargetJobItems,mgTargetGeneItems,windowRetPage,mgFromMadd,mgFromName,mgTextMethod,smgTxtFormat,smgTitle,smgText,smgFooter,attachFileName,attachFileNameItems,attachFileNameHt,attachIdx,attachFileHtmlImgUrl,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,smgQuitLink,mgtNoPd,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param")
	public Class doTemplateCancel() {

		//本文確認画面に遷移
		return Hmma00515Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo, mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,mgTargetKbn,mgNoPd,mgTargetTadd,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,kyaKanriGrpCdItems,schAndor,schKyaKeyWord,mgTargetTaddItems,mgTargetKokbnItems,mgTargetSexItems,mgTargetAreaItems,mgTargetJobItems,mgTargetGeneItems,windowRetPage,mgFromMadd,mgFromName,mgTextMethod,smgTxtFormat,smgTitle,smgText,smgFooter,attachFileName,attachFileNameItems,attachFileNameHt,attachIdx,attachFileHtmlImgUrl,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,smgQuitLink,mgtNoPd,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param")
	public Class doHmma00554If() {

		//配信先の選択
		return Hmma00554IfPage.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo, mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,mgTargetKbn,mgNoPd,mgTargetTadd,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,kyaKanriGrpCdItems,schAndor,schKyaKeyWord,mgTargetTaddItems,mgTargetKokbnItems,mgTargetSexItems,mgTargetAreaItems,mgTargetJobItems,mgTargetGeneItems,windowRetPage,mgFromMadd,mgFromName,mgTextMethod,smgTxtFormat,smgTitle,smgText,smgFooter,attachFileName,attachFileNameItems,attachFileNameHt,attachIdx,attachFileHtmlImgUrl,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,smgQuitLink,mgtNoPd,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param")
	public Class doHmma00509() {

		//送信元情報入力
		return Hmma00509Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo, mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,mgTargetKbn,mgNoPd,mgTargetTadd,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,kyaKanriGrpCdItems,schAndor,schKyaKeyWord,mgTargetTaddItems,mgTargetKokbnItems,mgTargetSexItems,mgTargetAreaItems,mgTargetJobItems,mgTargetGeneItems,windowRetPage,mgFromMadd,mgFromName,mgTextMethod,smgTxtFormat,smgTitle,smgText,smgFooter,attachFileName,attachFileNameItems,attachFileNameHt,attachIdx,attachFileHtmlImgUrl,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,smgQuitLink,mgtNoPd,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param")
	public Class doHmma00510() {

		//本文作成方法
		return Hmma00510Page.class;
	}

	/**
	 * 「4. 配信日時の入力」のリンク
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param")
	public Class doHmma00516() {

		return Hmma00516Page.class;
	}

	/**
	 * 「3. 配信日時の入力」のリンク（ステップメール）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param")
	public Class doHmma00559() {

		return Hmma00559Page.class;
	}

	/**
	 * 「5. 登録内容の確認」のリンク
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param")
	public Class doHmma00502() {
		//登録内容の確認
		return Hmma00502Page.class;
	}

	/**
	 * 「4. 登録内容の確認」のリンク（ステップメール）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param")
	public Class doHmma00560() {
		//登録内容の確認
		return Hmma00560Page.class;
	}

	/**
	 * 「特定商品選択」のリンク（ステップメール）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param")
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
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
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
