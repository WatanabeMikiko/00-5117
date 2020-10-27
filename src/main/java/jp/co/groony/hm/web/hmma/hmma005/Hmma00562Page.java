/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.IOException;
import java.util.Collections;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.StepMailGoodsRankDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * 特定商品の優先順設定
 *
 * @author ikemoto
 */
public class Hmma00562Page extends Hmma005Page {

	/*----------------------------------------------*/
	/* 画面表示									*/
	/*----------------------------------------------*/

	/**
	 * ステップメール特定商品
	 */
	@SubapplicationScope
	public List<StepMailGoodsRankDto> stepMailGoodsRankItems;
	@PageScope
	public int stepMailGoodsRankIndex;

	/**
	 * 特定商品名
	 */
	@PageScope
	public String gdsGoodsName;

	/**
	 * 優先順
	 */
	@PageScope
	public Integer stgrRankNo;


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
	public Integer stmgStepDay;
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma005_hmma00557";

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目 */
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
	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.blnInitFlg = true;

		//店舗ごとの特定商品リスト
		if (this.stepMailGoodsRankItems != null) {
            //優先順位でソート
            Collections.sort(this.stepMailGoodsRankItems, new StepMailGoodsRankDtoComparator());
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

		// レイアウト情報設定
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
        		&& this.stmgStepDay != null) {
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
	@TakeOver(type=TakeOverType.INCLUDE, properties="mgtNoPd,smgTitle,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgFromMadd,mgFromName,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param")
	public Class doHmma00560() throws IOException {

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
	@TakeOver(type=TakeOverType.INCLUDE, properties="mgtNoPd,smgTitle,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgFromMadd,mgFromName,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param")
	public Class doHmma00509() throws IOException {

		//送信元情報
		return Hmma00509Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="mgtNoPd,smgTitle,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgFromMadd,mgFromName,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param")
	public Class doHmma00510() throws IOException {

		//本文作成方法
		return Hmma00510Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="mgtNoPd,smgTitle,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgFromMadd,mgFromName,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param")
	public Class doHmma00559() throws IOException {

		//配信日時入力
		return Hmma00559Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="mgtNoPd,smgTitle,smgText,smgFooter,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgFromMadd,mgFromName,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,smgQuitLink,mgTextMethod,stmgStepItemCd,stmgStepDay,stmgOfficeCd,stepMailGoodsRankItems,goodsId4Param")
	public Class doHmma00561() throws IOException {

		//配信日時入力
		return Hmma00561Page.class;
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

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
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
}
