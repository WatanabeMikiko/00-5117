/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.File;
import java.io.IOException;
import java.util.Hashtable;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.StepMailGoodsRankDto;
import jp.co.groony.hm.dto.StepSendMailMagazineDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.web.hmma.hmma090.UpLoadFileDto;
import jp.co.groony.util.GrStr;

/**
 * ステップメール編集確認
 *
 * @author ikemoto
 *
 */
public class Hmma00568Page extends Hmma005Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

	/**
	 * 配信メルマガ番号
	 */
	@SubapplicationScope
	public Integer stmgNo;

	/**
	 * 配信メルマガ情報（更新用）
	 * ※編集確認画面への出力情報でもある。
	 */
	@SubapplicationScope
	public List<StepSendMailMagazineDto> smgDtoForUpdItems;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * テスト送信先メールアドレス
	 */
	@PageScope
	@Required(target="doSendTest")
	@Email(target="doSendTest", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	public String sendTestMadd;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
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
	 * 配信メルマガタイトル
	 */
	@SubapplicationScope
	public String smgTitle;
	/**
	 * メルマガテンプレート番号（プルダウン）
	 */
	@SubapplicationScope
	public Integer mgtNoPd;
	/**
	 * 配信メルマガ本文
	 */
	@SubapplicationScope
	public String smgText;
	/**
	 * メルマガ本文(携帯プレビュー)
	 */
	@PageScope
	public String mgtTextMobPrev;
	/**
	 * 配信メルマガフッター
	 */
	@SubapplicationScope
	public String smgFooter;
	/**
	 * 配信ステータス名称
	 */
	@PageScope
	public String smgSendStatusName;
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
	 * ステップ項目
	 */
	@PageScope
	public Integer stmgStepItemCd;

	/**
	 * 配信条件日数
	 */
	@PageScope
	public Integer stmgStepDay;

	/**
	 * ステップメールの登録店舗
	 */
	@PageScope
	public Integer stmgOfficeCd;

	/**
	 * 特定商品ID
	 */
	@PageScope
	public String goodsId4Param;


	/**
	 * 特定商品名
	 */
	@PageScope
	public String stepGoodsName;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * 配信状況
	 */
	@PageScope
	public String stmgSendStatus;

	/**
	 * 配信停止
	 */
	@SubapplicationScope
	public boolean stopMailFlg;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class windowRetPage;

	/**
	 * ステップメール特定商品
	 */
	@SubapplicationScope
	public List<StepMailGoodsRankDto> stepMailGoodsRankItems;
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
	 * HTMLで使用している画像ファイルの物理パス
	 */
	@PageScope
	public List<String> htmlImgFileList;

	/**
	 * メール本文のPREタグ表示有無フラグ
	 * 書式がテキストならば改行を表示するためPREタグを表示する
	 */
	@PageScope
	public boolean preFlg;

	/**
	 * ステップメール配信中ならばtrue
	 */
	@PageScope
	public boolean execMailSend;

	/**
	 * メール有効フラグ
	 */
	@SubapplicationScope
	public boolean mailFlag;

	/**
	 * お知らせフラグ
	 */
	@SubapplicationScope
	public boolean oshiraseFlag;

	/**
	 * お知らせタイトル
	 */
	@SubapplicationScope
	public String roTitle;

	/**
	 * お知らせ本文（本文に含まれる画像リンクは絶対URL）
	 */
	@SubapplicationScope
	public String roText;

	/**
	 * お知らせ投稿店舗コード
	 */
	@SubapplicationScope
	public Integer roToukouOfficeCd;

	/**
	 * お知らせ投稿スタッフID
	 */
	@SubapplicationScope
	public String roToukouUserId;

	/**
	 * お知らせカテゴリコード
	 * 複数選択
	 */
	@SubapplicationScope
	public Integer[] categoryCd;

	/**
	 * お知らせアイキャッチ画像 絶対URL
	 */
	@SubapplicationScope
	public String roEyeCatchingImgUrl;

	/**
	 * お知らせhtmlアップロード画像リスト
	 */
	@SubapplicationScope
	public List<UpLoadFileDto> htmlImageFileItems;
	@PageScope
	public int htmlImageFileIndex;

	/**
	 * お知らせ投稿店舗名
	 */
	@PageScope
	public String roToukouOfficeName;

	/**
	 * お知らせ投稿スタッフ名
	 */
	@PageScope
	public String roToukouUserName;

	/**
	 * お知らせ投稿スタッフ性別
	 */
	@PageScope
	public String roToukouUserSex;

	/**
	 * お知らせカテゴリ名
	 */
	@PageScope
	public List<String> categoryNameItems;
	@PageScope
	public int categoryNameIndex;
	@PageScope
	public String categoryName;

	/**
	 * お知らせアイキャッチアップロード画像有無
	 */
	@PageScope
	public boolean attachFileEyecatchImgFlg = false;

	/**
	 * お知らせ画像の一時フォルダ
	 */
	@SubapplicationScope
	public String tempDir;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00568Logic hmma00568Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma005_hmma00557";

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

		//画面入力パラメータチェック
		if(null == this.smgDtoForUpdItems) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//サブウインドウの戻り先ページを設定
		this.windowRetPage = Hmma00568Page.class;

		//特定商品名
		if (this.isStepMailGoods()) {
			GoodsDto goodsDto = this.hmma00568Logic.getGoodsDto(this.hansokuUserDto.getCompanyCd(), this.goodsId4Param);
			if (goodsDto != null) {
				this.stepGoodsName = goodsDto.getGdsGoodsName();
				goodsDto = null;
			}
		}

		//店舗名取得
		OfficeDto officeDto = this.hmma00568Logic.getOfficeDto(this.stmgOfficeCd);
		this.ofName = officeDto.getOfName();
		officeDto = null;

		//投稿店舗名
		OfficeDto roToukouOfficeDto = this.hmma00568Logic.getOfficeDto(this.getHansokuUserDto().getCompanyCd(), this.roToukouOfficeCd);
		if (roToukouOfficeDto != null) {
			this.roToukouOfficeName = roToukouOfficeDto.getOfName();
		}

		//投稿スタッフ
		HansokuUserDto roToukouUserDto = this.hmma00568Logic.getHansokuUserDto(this.getHansokuUserDto().getCompanyCd(), this.roToukouUserId);
		if (roToukouUserDto != null) {
			this.roToukouUserName = roToukouUserDto.getHaUserName();
			this.roToukouUserSex = roToukouUserDto.getHaUserSex();
		}

		//カテゴリ名
		this.categoryNameItems = this.hmma00568Logic.getCategoryNameList(this.getHansokuUserDto().getCompanyCd(), this.categoryCd);

		// 添付ファイルダウンロード
		if( true == this.attachProcFlg ) {
			this.attachProc();
			this.attachProcFlg = false;
			return null;
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		//画面情報の初期設定
		this.setInitPageInfo();

		//PREタグの表示有無
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.smgTxtFormat)) {
			this.preFlg = true;
		}

		//現在の配信ステータスの取得
		StepSendMailMagazineDto stepSendMailMagazineDto = this.hmma00568Logic.getStepSendMailMagazineDto(this.hansokuUserDto.getCompanyCd(), this.stmgNo);
		this.stmgSendStatus = stepSendMailMagazineDto.getStmgSendStatus();
		this.smgSendStatusName = stepSendMailMagazineDto.getStmgSendStatusName();
		stepSendMailMagazineDto = null;

		//配信中か否か
		this.execMailSend = this.hmma00568Logic.isExecMailSend(this.stmgNo);

		if (this.execMailSend) {
			FacesMessageUtil.addInfoMessage("Wapp1058");
		}

		//アイキャッチアップロード画像有無
		if (!GrStr.isBlank(this.roEyeCatchingImgUrl)) {
			this.attachFileEyecatchImgFlg = true;
		} else {
			this.attachFileEyecatchImgFlg = false;
		}

		return null;
	}

	/**
	 * 配信メルマガ情報の更新
	 * @throws IOException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo, mgNoPd00500,pageNum00500,sortType00500,pageLimit00500")
	public Class doSmgUpdate() throws IOException{

		//配信中か否か
		this.execMailSend = this.hmma00568Logic.isExecMailSend(this.stmgNo);

		if (this.execMailSend) {
			return null;
		}

		if (GrStr.isBlank(this.smgFooter)) { this.smgFooter = ""; }
		if (GrStr.isBlank(this.smgFooterHtml)) { this.smgFooterHtml = ""; }
		if (HmConst.SMG_SEND_FORMAT_HTML.equals(this.smgTxtFormat)) {
			this.smgText = this.smgTextHtml;
			this.smgFooter = this.smgFooterHtml;
		}
		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		this.smgText = this.smgText.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.smgText = this.smgText.replace("\\", "/");
		this.smgFooter = this.smgFooter.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.smgFooter = this.smgFooter.replace("\\", "/");

		//tempフォルダ名がnullならば画像なし、またはテンプレートからの本文生成
		if (!GrStr.isBlank(this.smgTempDir)) {
    		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
    		String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + this.smgTempDir + "/";
    		String destStr = this.smgDtoForUpdItems.get(0).getStmgNo() + "/";
    		this.smgText = this.smgText.replace(srcStr, destStr);
    		this.smgFooter = this.smgFooter.replace(srcStr, destStr);
		}
		//テンプレートからの作成ならば画像を配信メールフォルダにコピーして
		//URLを書き換える
		String mgtRegex = ".*company/[0-9]+/mgt/[0-9]+/mghtmlimg.*";
		if (this.smgText.matches(mgtRegex) || this.smgFooter.matches(mgtRegex)) {
    		//本文のsrcで使用しているURLをテンプレートフォルダから正規フォルダへ書き換える
    		String srcStr = HmConst.MGT_FOLDER_NAME + "/[0-9]+/" + HmConst.MG_HTML_IMG_FOLDER_NAME;
    		String destStr = HmConst.SMG_STEP_FOLDER_NAME + "/" + this.smgDtoForUpdItems.get(0).getStmgNo() + "/" + HmConst.MG_HTML_IMG_FOLDER_NAME;
    		this.smgText = this.smgText.replaceAll(srcStr, destStr);
    		this.smgFooter = this.smgFooter.replaceAll(srcStr, destStr);
		}

		this.smgDtoForUpdItems.get(0).setStmgText(this.smgText);
		this.smgDtoForUpdItems.get(0).setStmgFooter(this.smgFooter);
		this.smgDtoForUpdItems.get(0).setStmgTextFormat(this.smgTxtFormat);

		//配信条件日数
		this.smgDtoForUpdItems.get(0).setStmgStepDay(this.stmgStepDay);
		//特定商品ID
		this.smgDtoForUpdItems.get(0).setStmgGoodsId(this.goodsId4Param);

		//メール有効フラグ
		this.smgDtoForUpdItems.get(0).setStmgMailFlag(this.mailFlag);

		//配信メルマガ更新
		this.hmma00568Logic.updSendMailMagazine(this);

		//一時フォルダからメルマガNoフォルダへHTML画像を移動
		this.hmma00568Logic.moveSmgtmp(this);

		//イメージフォルダのパス
		String imagePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.SMG_STEP_FOLDER_NAME + File.separator + this.smgDtoForUpdItems.get(0).getStmgNo() + File.separator +
			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator;

		//HTMLで未使用のファイルを削除
		this.hmCommonLogic.deleteNoUseHtmlImgFile(this.smgText + this.smgFooter, imagePath);

		//お知らせ更新
		this.hmma00568Logic.oshiraseSave(this);

		//一覧画面に遷移
		return Hmma00557Page.class;
	}

	/**
	 * テストメール送信
	 * @throws IOException
	 */
	public Class doSendTest() throws IOException{

		//HTML内のファイルパスを取得
		this.htmlImgFileList = hmCommonLogic.getFilePathFromHtmlImg(this.smgText + this.smgFooter);

		//送信
		this.hmma00568Logic.sendTestMailMagazine(this);

		//正常送信完了メッセージ
		FacesMessageUtil.addInfoMessage("Iapp1051");

		return null;
	}

	/**
	 * 配信メルマガ一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo, mgNoPd00500,pageNum00500,sortType00500,pageLimit00500")
	public Class doHmma00500() {

		return Hmma00500Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class doHmma00565() throws IOException {

		return Hmma00565Page.class;
	}

	/**
	 * 画面情報設定
	 * @throws IOException
	 */
	private void setInitPageInfo() throws IOException {

		this.mgFromMadd = smgDtoForUpdItems.get(0).getMgFromMadd();
		this.mgFromName = smgDtoForUpdItems.get(0).getMgFromName();


		//配信メルマガ情報を画面表示項目に設定
		this.smgTitle = this.smgDtoForUpdItems.get(0).getStmgTitle();
		this.smgText = this.smgDtoForUpdItems.get(0).getStmgText();
		if (this.smgText != null) {
			this.mgtTextMobPrev = this.smgText.replace("\n", "<br/>");
		}
		this.smgFooter = this.smgDtoForUpdItems.get(0).getStmgFooter();

	}

	/**
	 * 添付ファイル参照ボタン
	 * @return
	 * @throws IOException
	 */
	public Class doRefAttachFile() throws IOException{

		//物理パスの生成
		String attachFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.SMG_STEP_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + File.separator +
			this.smgTempImage;

		this.hmmaCommonLogic.refDownloadFile( this.response, this.facesContext, attachFilePath );

		return null;
	}

	/**
	 * 配信メルマガ添付画像URL[ダイナミックプロパティ]
	 * @return
	 */
	public String getSmgTempImageUrlHref(){
		return this.smgTempImageUrl;
	}

	/**
	 * 配信ステータス画像のダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getSmgSendStatusImgSrc() throws IOException{

		String ret = null;
		ret = this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) +
				"/hmma005/smgSendStatus_" + this.smgDtoForUpdItems.get(0).getStmgSendStatus() + ".gif";

		return ret;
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
	 * 添付ファイルダウンロード処理
	 * @throws IOException
	 */
	protected void attachProc() throws IOException {

		if( null == this.attachFileNameItems ||
				0 >= this.attachFileNameItems.size() ) {
			return;
		}

		String fileName = this.attachFileNameItems.get( this.selAttachIdx );
		Integer idx = this.attachFileNameHt.get( fileName );

		String attachFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.SMG_STEP_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + File.separator +
			idx;

		this.dlAttachFile( fileName, attachFilePath );
	}

	/**
	 * 添付ファイル一覧ダイナミックプロパティ
	 */
	public String getOpenAttachHref() throws IOException {

		return "hmma00568.html?attachProcFlg=true" + "&selAttachIdx=" + this.attachFileNameIndex;
	}

	/**
	 * ステップメール（誕生月）否か
	 * @return
	 */
	public boolean isStepMailBirthday() {

		if (HmConst.STEP_MAIL_BIRTHDAY.equals(stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（特定商品）否か
	 * @return
	 */
	public boolean isStepMailGoods() {

		if (HmConst.STEP_MAIL_GOODS.equals(stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（新規来店）否か
	 * @return
	 */
	public boolean isStepMailFirstSales() {

		if (HmConst.STEP_MAIL_FIRST_SALES.equals(stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（2回目来店）否か
	 * @return
	 */
	public boolean isStepMailSecondSales() {

		if (HmConst.STEP_MAIL_SECOND_SALES.equals(stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（3回目来店）否か
	 * @return
	 */
	public boolean isStepMailThirdSales() {

		if (HmConst.STEP_MAIL_THIRD_SALES.equals(stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（4回目来店）否か
	 * @return
	 */
	public boolean isStepMailFourthSales() {

		if (HmConst.STEP_MAIL_FOURTH_SALES.equals(stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ログイン者の所属が単独店舗
	 */
	public boolean isUserBelongOffice() {

		//ログイン者の所属店舗グループ取得
		TenpoGroupDto tenpoGroupDto = this.hmma00568Logic.selectTenpoGroupById(this.hansokuUserDto.getTenpoGroupNo());

		if (tenpoGroupDto == null) {
			return false;
		}

		//全店所属ならば、所属店舗無し
		if (HmConst.TENPO_GROUP_KBN_ALL.equals(tenpoGroupDto.getTenpoGroupKbn())) {
			tenpoGroupDto = null;
			return false;

		//単独店舗
		} else if (HmConst.TENPO_GROUP_KBN_ONE.equals(tenpoGroupDto.getTenpoGroupKbn())) {

			tenpoGroupDto = null;
			return true;
		//店舗グループ
		} else {

			tenpoGroupDto = null;
			return false;
		}

	}

	/**
	 * 配信の再開
	 *
	 * @return
	 * @throws IOException
	 */
	public boolean isReopenMailSend() {

		//現在のステータスが「配信停止中」で「配信を停止する」が未チェック
		if (HmConst.SMG_SEND_STATUS_STOP.equals(this.stmgSendStatus) && !this.stopMailFlg) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * アップロードアイキャッチ画像
	 *
	 * @return
	 */
	public String geteyecatchUploadImageSrc() {
		return this.roEyeCatchingImgUrl;
	}

	/**
	 * 投稿スタッフの有無
	 * @return
	 */
	public boolean isExistsRoToukouUserName() {

		if (GrStr.isBlank(this.roToukouUserName)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 投稿スタッフアイコン
	 * @return
	 */
	public String getroToukouUserIconSrc() {

		if (GrStr.isBlank(this.roToukouUserSex)) {
			return "../../../img/hmma/icon/bis_other.png";
		}

		if ("1".equals(this.roToukouUserSex)) {
			return "../../../img/hmma/icon/bis_man.png";
		} else if ("2".equals(this.roToukouUserSex)) {
			return "../../../img/hmma/icon/bis_women.png";
		} else {
			return "../../../img/hmma/icon/bis_other.png";
		}
	}

	/**
	 * カテゴリリスト最終行
	 * @return
	 */
	public boolean isLastIndex_CategoryNameItems() {
		if (this.categoryNameItems != null && this.categoryNameItems.size()-1 == this.categoryNameIndex) {
			return true;
		} else {
			return false;
		}
	}

}
