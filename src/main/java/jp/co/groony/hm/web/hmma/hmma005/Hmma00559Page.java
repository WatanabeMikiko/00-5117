/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.Hashtable;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.StepMailGoodsRankDto;
import jp.co.groony.hm.web.hmma.hmma090.UpLoadFileDto;

/**
 *
 * 配信日の入力（ステップメール）
 *
 * @author ikemoto
 *
 */
public class Hmma00559Page extends Hmma005Page {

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
	 * 配信日時区分（ラジオボタン）
	 */
	@SubapplicationScope
	public String smgSendKbn;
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
	 * 配信時間(時)
	 */
	@PageScope
	public String smgSendTimeHour;

	/**
	 * 配信時間(分)
	 */
	@PageScope
	public String smgSendTimeMin;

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
	 * 配信条件日数
	 */
	@SubapplicationScope
	@Required(target="doHmma00560,doHmma00515,doHmma00509,doHmma00510,doHmma00559,doHmma00561")
	public Integer stmgStepDay;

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
	 * 配信顧客数
	 */
	@SubapplicationScope
	public Integer mgSendKokyakuCnt;

	/**
	 * 配信時間(時)
	 */
	@PageScope
	public List<FormListDto> smgSendTimeHourItems;

	/**
	 * 配信時間(分)
	 */
	@PageScope
	public List<FormListDto> smgSendTimeMinItems;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class windowRetPage;
	/**
	 * 会社情報（回数券利用数の更新で使う）hiddenで保存するためリストを使用
	 */
	@SubapplicationScope
	public List<CompanyDto> coDtoItems;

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
	private static final String PAGE_ID = "hmma_hmma005_hmma00557";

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

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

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
        		&& stmgStepDay != null) {
        	this.pan4Flg = true;
        } else {
        	this.pan4Flg = false;
        }
    	//「5. 登録内容の確認」のリンクを有効にするか否か
        if (this.pan4Flg && this.stmgStepDay != null) {
        	this.pan5Flg = true;
        } else {
        	this.pan5Flg = false;
        }

		return null;
	}

	/**
	 * 配信日時確認画面への遷移
	 * @return
	 * @throws IOException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,coDtoItems,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,mgSendKokyakuCnt,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param,oshiraseFlag,roTitle,roText,roToukouOfficeCd,roToukouUserId,categoryCd,roEyeCatchingImgUrl,htmlImageFileItems,tempDir")
	public Class doHmma00560() throws IOException {

		//配信日のチェック
		if (!validate()) {
			return null;
		}

		return Hmma00560Page.class;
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
	public Class doHmma00515() {

		//配信日のチェック
		if (!validate()) {
			return null;
		}

		//本文確認
		return Hmma00515Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param,oshiraseFlag,roTitle,roText,roToukouOfficeCd,roToukouUserId,categoryCd,roEyeCatchingImgUrl,htmlImageFileItems,tempDir")
	public Class doHmma00509() throws IOException {

		//配信日のチェック
		if (!validate()) {
			return null;
		}

		//送信元情報
		return Hmma00509Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param,oshiraseFlag,roTitle,roText,roToukouOfficeCd,roToukouUserId,categoryCd,roEyeCatchingImgUrl,htmlImageFileItems,tempDir")
	public Class doHmma00510() throws IOException {

		//配信日のチェック
		if (!validate()) {
			return null;
		}

		//本文作成方法
		return Hmma00510Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param,oshiraseFlag,roTitle,roText,roToukouOfficeCd,roToukouUserId,categoryCd,roEyeCatchingImgUrl,htmlImageFileItems,tempDir")
	public Class doHmma00559() throws IOException {

		//配信日時入力
		return Hmma00559Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgSendKbn,mgNoPd,mgtNoPd,smgTitle,smgSendDate,smgSendTime,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param,oshiraseFlag,roTitle,roText,roToukouOfficeCd,roToukouUserId,categoryCd,roEyeCatchingImgUrl,htmlImageFileItems,tempDir")
	public Class doHmma00561() throws IOException {

		//配信日のチェック
		if (!validate()) {
			return null;
		}

		//特定商品選択
		return Hmma00561Page.class;
	}

	/**
	 * 誕生日メールのみ配信日に0可能
	 * 誕生日メール以外は配信日に0不可
	 * @return
	 */
	private boolean validate() {

		//誕生日メールのみ配信日に0可能
		if (this.isStepMailBirthday()) {

			if (!(this.stmgStepDay >= 0 && this.stmgStepDay <= 999)) {
				FacesMessageUtil.addInfoMessage("Wapp1056");
				return false;
			}

		//誕生日メール以外は配信日に0不可
		} else {
			if (!(this.stmgStepDay >= 1 && this.stmgStepDay <= 999)) {
				FacesMessageUtil.addInfoMessage("Wapp1057");
				return false;
			}
		}

		return true;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00500-999");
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
	 * step4と5の矢印画像
	 * @return　
	 */
	public String getstep4to5ImgSrc() {

        if (this.pan4Flg && this.pan5Flg) {
        	return "../../../img/hmma/step/step_on_end.gif";
        } else {
        	return "../../../img/hmma/step/step_on_off_.gif";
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

	/**
	 * 誕生日メールか否か
	 *
	 * @return
	 */
	public boolean isStepMailBirthday() {

		if (HmConst.STEP_MAIL_BIRTHDAY.equals(this.stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 新規来店メールか否か
	 *
	 * @return
	 */
	public boolean isStepMailFirstSales() {

		if (HmConst.STEP_MAIL_FIRST_SALES.equals(this.stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 2回目来店メールか否か
	 *
	 * @return
	 */
	public boolean isStepMailSecondSales() {

		if (HmConst.STEP_MAIL_SECOND_SALES.equals(this.stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 3回目来店メールか否か
	 *
	 * @return
	 */
	public boolean isStepMailThirdSales() {

		if (HmConst.STEP_MAIL_THIRD_SALES.equals(this.stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 4回目以降来店メールか否か
	 *
	 * @return
	 */
	public boolean isStepMailFourthSales() {

		if (HmConst.STEP_MAIL_FOURTH_SALES.equals(this.stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}
}
