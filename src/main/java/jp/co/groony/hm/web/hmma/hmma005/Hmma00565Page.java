/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.MailSignatureDto;
import jp.co.groony.hm.dto.MgTemplateDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.StepMailGoodsRankDto;
import jp.co.groony.hm.dto.StepOshiraseCategoryDto;
import jp.co.groony.hm.dto.StepSendMailMagazineDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.web.hmma.hmma090.UpLoadFileDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * ステップメール編集
 *
 * @author ikemoto
 *
 */
public class Hmma00565Page extends Hmma005Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガ情報（更新用）
	 * ※編集確認画面への出力情報でもある。
	 */
	@SubapplicationScope
	public List<StepSendMailMagazineDto> smgDtoForUpdItems;

	/**
	 * 配信メルマガ番号
	 */
	@SubapplicationScope
	public Integer stmgNo;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガ送信アカウント
	 */
	@SubapplicationScope
	@Required(target="doHmma00568")
	@Email(target="doHmma00568", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doHmma00568")
	public String mgFromMadd;
	/**
	 * 送信者表示名
	 */
	@SubapplicationScope
	@Required(target="doHmma00568")
	@Length(maximum=100, target="doHmma00568")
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
	@Required(target="doHmma00568")
	@Length(maximum=200, target="doHmma00568")
	public String smgTitle;

	/**
	 * 添付画像（アップロードファイル）
	 */
	@SubapplicationScope
	public UploadedFile uploadedFile;
	/**
	 * 配信メルマガ本文
	 */
	@SubapplicationScope
	@Required(target="doHmma00568")
	@Length(maximum=18000, target="doHmma00568")
	public String smgText;
	/**
	 * 配信メルマガフッター
	 */
	@SubapplicationScope
	@Length(maximum=3000, target="doHmma00568")
	public String smgFooter;

	/**
	 * 添付ファイル
	 */
	@SubapplicationScope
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
	@Required(target="doHmma00568")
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
	 * メール画像アップロード有無（ロード後ページ内移動用フラグ）
	 */
	@PageScope
	public boolean attachFileHtmlImgFlgOffsetTop = false;


	/**
	 * アップロード画像の伸縮率
	 */
	@PageScope
	@LongRange(minimum = 10, maximum = 300, target="doAddAttachFileHtmlImg")
	public Integer expandRate;

	/**
	 * 署名コード
	 */
	@PageScope
	public Integer mgSignatureCd;
	/**
	 * 署名リスト
	 */
	@PageScope
	public List<FormListDto> mgSignatureCdItems;

	/**
	 * 配信停止
	 */
	@SubapplicationScope
	public boolean stopMailFlg;

	/**
	 * 配信条件日数
	 */
	@SubapplicationScope
	@Required(target="doHmma00568")
	public Integer stmgStepDay;

	/**
	 * 特定商品ID
	 */
	@SubapplicationScope
	public String goodsId4Param;

	/**
	 * 配信ステータス名称
	 */
	@PageScope
	public String smgSendStatusName;

	/**
	 * 配信状況
	 */
	@PageScope
	public String stmgSendStatus;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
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
	 * 特定商品名
	 */
	@SubapplicationScope
	public String stepGoodsName;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String ofName;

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
	 * ウインドウ制御変数(hidden)
	 */
	@PageScope
	public String windowCtrl;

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
	public transient Hmma00565Logic hmma00565Logic;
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
		this.windowRetPage = Hmma00565Page.class;

		//テンプレート適応
		if (this.mgtNoPd != null) {
			this.doApplyTemplate();
			this.mgtNoPd = null;
			return null;
		}

		//画面情報の初期設定
		if( GrFile.getFnameFromUrl(this.previousViewId).equals("hmma00564.html") ){

			if(this.smgDtoForUpdItems.get(0).isStmgImage()){
				if (this.attachFileNameItems == null || this.attachFileNameItems.size() == 0) {
    				//配信メルマガ添付画像フォルダから、配信メルマガ添付画像テンポラリフォルダに画像コピー
    				this.hmma00565Logic.copyStmgImage2Stmgtmp(this.smgDtoForUpdItems.get(0).getStmgNo(), this.getHansokuUserDto());
				}
			}else{
				if (this.attachFileNameItems == null || this.attachFileNameItems.size() == 0) {
    				//配信メルマガ添付画像テンポラリフォルダを削除
    				this.hmma00565Logic.delStmgtmpDir(this.hansokuUserDto);
				}
			}

		}

		if( GrFile.getFnameFromUrl(this.previousViewId).equals("hmma00564.html") ){
    		//画面情報の初期設定
    		this.setInitPageInfo();

    		//店舗名取得
    		OfficeDto officeDto = this.hmma00565Logic.getOfficeDto(this.stmgOfficeCd);
    		this.ofName = officeDto.getOfName();
    		officeDto = null;
		}

		//特定商品名
		if (this.isStepMailGoods()) {
			GoodsDto goodsDto = this.hmma00565Logic.getGoodsDto(this.hansokuUserDto.getCompanyCd(), this.goodsId4Param);
			if (goodsDto != null) {
				this.stepGoodsName = goodsDto.getGdsGoodsName();
				goodsDto = null;
			}
		}

		//投稿店舗名
		OfficeDto roToukouOfficeDto = this.hmma00565Logic.getOfficeDto(this.getHansokuUserDto().getCompanyCd(), this.roToukouOfficeCd);
		if (roToukouOfficeDto != null) {
			this.roToukouOfficeName = roToukouOfficeDto.getOfName();
		}

		//投稿スタッフ
		HansokuUserDto roToukouUserDto = this.hmma00565Logic.getHansokuUserDto(this.getHansokuUserDto().getCompanyCd(), this.roToukouUserId);
		if (roToukouUserDto != null) {
			this.roToukouUserName = roToukouUserDto.getHaUserName();
			this.roToukouUserSex = roToukouUserDto.getHaUserSex();
		}

		//カテゴリ名
		this.categoryNameItems = this.hmma00565Logic.getCategoryNameList(this.getHansokuUserDto().getCompanyCd(), this.categoryCd);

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
	 * @throws IOException
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

    	//メルマガ署名の一覧を返す
    	this.mgSignatureCdItems = hmma00565Logic.getMgSignatureDtoList(this.hansokuUserDto.getCompanyCd());

		//配信メルマガ添付画像テンポラリフォルダの添付画像の設定
		if(null != (this.smgTempImage = this.hmma00565Logic.getStmgTempImage(this.hansokuUserDto))){
			//画像あり
			this.smgTempImageFlg = true;
			this.smgTempImageUrl =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
				HmConst.COMPANY_FOLDER_NAME + "/" +
				this.hansokuUserDto.getCompanyCd() + "/" +
				HmConst.SMG_STEP_FOLDER_NAME + "/" +
				HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + "/" +
				this.smgTempImage;
		}else{
			//画像なし
			this.smgTempImageFlg = false;
			this.smgTempImage = null;
			this.smgTempImageUrl = null;
		}

		//現在の配信ステータスの取得
		StepSendMailMagazineDto stepSendMailMagazineDto = this.hmma00565Logic.getStepSendMailMagazineDto(this.hansokuUserDto.getCompanyCd(), this.stmgNo);
    	this.stmgSendStatus = stepSendMailMagazineDto.getStmgSendStatus();
		this.smgSendStatusName = stepSendMailMagazineDto.getStmgSendStatusName();
		stepSendMailMagazineDto = null;

		//配信中か否か
		this.execMailSend = this.hmma00565Logic.isExecMailSend(this.stmgNo);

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
	 * 編集確認画面遷移
	 * @return
	 * @throws IOException
	 */
	public Class doHmma00568() throws IOException, java.text.ParseException {

		//配信日のチェック
		if (!validate()) {
			return null;
		}

		//HTMLの場合、画像ファイルがアップロードされているかチェック
		if (HmConst.MG_FORMAT_HTML.equals(smgTxtFormat)) {

			this.smgTextHtml = this.smgText;
			this.smgFooterHtml = this.smgFooter;

    		if (!this.hmCommonLogic.isExistHtmlImg(this.smgText+this.smgFooter)) {
    			FacesMessageUtil.addInfoMessage("Eapp0041");
    			return null;
    		}
		}

		//画面入力情報を配信メルマガ情報（更新用）に設定
		this.setSmgDtoForUpd();

		return Hmma00568Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class doHmma00564() {

		return Hmma00564Page.class;
	}

	/**
	 * 署名リストからの選択で署名の更新
	 * @return
	 * @throws IOException
	 */
	public Class doChangeSignature() throws IOException {

		MailSignatureDto dto = hmma00565Logic.getMgSignatureDto(this.hansokuUserDto.getCompanyCd(), this.mgSignatureCd);

    	//テキスト
    	if ("1".equals(this.smgTxtFormat)) {
		    smgFooterText = dto.getSigText();
    	}	else {
		    smgFooterHtml = dto.getSigText().replaceAll("\n", "<br/>");
		    smgFooterHtml = dto.getSigText().replaceAll("\r\n", "<br/>");
    	}

		return null;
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
	 * 添付画像解除
	 * @return
	 * @throws IOException
	 */
	public Class doCancelImage() throws IOException {

		this.hmma00565Logic.delStmgtmpDir(this.hansokuUserDto);

		return null;
	}

	/**
	 * 画面情報設定
	 */
	private void setInitPageInfo() throws IOException {

		this.smgTitle = this.smgDtoForUpdItems.get(0).getStmgTitle();
		this.smgText = this.smgDtoForUpdItems.get(0).getStmgText();
		this.smgFooter = this.smgDtoForUpdItems.get(0).getStmgFooter();

		this.mgFromMadd = this.smgDtoForUpdItems.get(0).getMgFromMadd();
		this.mgFromName = this.smgDtoForUpdItems.get(0).getMgFromName();
		this.smgTxtFormat = this.smgDtoForUpdItems.get(0).getStmgTextFormat();

		//テキストの画面表示
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.smgTxtFormat)) {
    		this.smgTextText = this.smgText;
    		this.smgFooterText = this.smgFooter;
		} else {
        	this.smgTextHtml = this.smgText;
        	this.smgFooterHtml = this.smgFooter;
		}

		//添付ファイルの参照
		if (this.smgDtoForUpdItems.get(0).isStmgImage() && this.attachFileNameItems == null) {

			this.attachFileNameItems = new ArrayList<String>();
			this.attachFileNameHt = new Hashtable<String, Integer>();
			String td = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.SMG_STEP_FOLDER_NAME + File.separator +
    			this.smgDtoForUpdItems.get(0).getStmgNo().toString() + File.separator +
    			HmConst.SMG_IMG_FOLDER_NAME;

			// ファイル名
			String fileName = "";

			List<File> dList = GrFile.getFileListSortByTime( td, false );
			for(File mgDir : (List<File>) dList){
				//フォルダ内のファイルを取得
				List<File> fList = GrFile.getFileListInDir( td + File.separator + mgDir.getName());
				for(File mgFile : (List<File>) fList){
					fileName = mgFile.getName();
        			// 画面表示用のファイル名リスト
        			this.attachFileNameItems.add( fileName );
        			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
        			this.attachFileNameHt.put( fileName, new Integer(mgDir.getName()) );
				}
    			// リストの連番
    			this.attachIdx = new Integer(mgDir.getName());
			}
		}

    	//ステップ項目
    	this.stmgStepItemCd = this.smgDtoForUpdItems.get(0).getStmgStepItemCd();
    	//配信条件日数
    	this.stmgStepDay = this.smgDtoForUpdItems.get(0).getStmgStepDay();
    	//ステップメールの登録店舗
    	this.stmgOfficeCd = this.smgDtoForUpdItems.get(0).getOfficeCd();
    	//特定商品ID
    	this.goodsId4Param = this.smgDtoForUpdItems.get(0).getStmgGoodsId();
    	//配信を停止する
    	if (HmConst.SMG_SEND_STATUS_STOP.equals(this.smgDtoForUpdItems.get(0).getStmgSendStatus())) {

    		this.stopMailFlg = true;
    	} else {
    		this.stopMailFlg = false;
    	}

		//お知らせタイトル
		this.roTitle = this.smgDtoForUpdItems.get(0).getStmgOshiraseTitle();
		//お知らせ本文（本文に含まれる画像リンクは絶対URL）
		this.roText = this.smgDtoForUpdItems.get(0).getStmgOshiraseText();
		//お知らせ投稿店舗コード
		this.roToukouOfficeCd = this.smgDtoForUpdItems.get(0).getStmgOshiraseToukouOfficeCd();
		//お知らせ投稿スタッフID
		this.roToukouUserId = this.smgDtoForUpdItems.get(0).getStmgOshiraseToukouUserId();

		//お知らせアイキャッチ画像 絶対URL
		this.roEyeCatchingImgUrl = this.smgDtoForUpdItems.get(0).getStmgOshiraseEyeCatchingImgUrl();

		//お知らせカテゴリの取得
		List<StepOshiraseCategoryDto> categoryDtoList = this.hmma00565Logic.getCategoryDtoList(this.getHansokuUserDto().getCompanyCd(), this.smgDtoForUpdItems.get(0).getStmgNo());
		if (categoryDtoList != null) {
			List<Integer> list = new ArrayList<Integer>();
			for (StepOshiraseCategoryDto dto : categoryDtoList) {
				list.add(dto.getReservationOshiraseCategoryCd());
			}
			this.categoryCd = (Integer[])list.toArray(new Integer[0]);
		}

		//お知らせ画像をテンポラリフォルダへ移動し、画像srcをテンポラリフォルダに変更
		if (this.hmma00565Logic.isExistsImage(this.getHansokuUserDto().getCompanyCd(), this.smgDtoForUpdItems.get(0).getStmgNo())) {

			this.tempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();

			//画像をテンポラリへ移動
			this.hmma00565Logic.imageToTemp(this.getHansokuUserDto().getCompanyCd(), this.smgDtoForUpdItems.get(0).getStmgNo(), this.tempDir);

			this.roText = this.hmma00565Logic.toTempPath(this.smgDtoForUpdItems.get(0).getStmgNo(), this.tempDir, this.smgDtoForUpdItems.get(0).getStmgOshiraseText());
			this.roEyeCatchingImgUrl = this.hmma00565Logic.toTempPath(this.smgDtoForUpdItems.get(0).getStmgNo(), this.tempDir, this.smgDtoForUpdItems.get(0).getStmgOshiraseEyeCatchingImgUrl());

			//html画像リスト
			this.htmlImageFileItems = this.hmma00565Logic.getTempHtmlImageFileDtoList(this.getHansokuUserDto().getCompanyCd(), this.tempDir);
		}

		//メール有効フラグ
		this.mailFlag = this.smgDtoForUpdItems.get(0).isStmgMailFlag();
		//お知らせ有効フラグ
		this.oshiraseFlag = this.smgDtoForUpdItems.get(0).isStmgOshiraseFlag();

	}

	/**
	 * 画面入力情報を配信メルマガ情報（更新用）に設定
	 */
	private void setSmgDtoForUpd() {

		this.smgDtoForUpdItems.get(0).setMgFromMadd(this.mgFromMadd);
		this.smgDtoForUpdItems.get(0).setMgFromName(this.mgFromName);
		this.smgDtoForUpdItems.get(0).setMmtNo(this.mgtNoPd);	//状態維持のために。
		this.smgDtoForUpdItems.get(0).setStmgTitle(this.smgTitle);

		this.smgDtoForUpdItems.get(0).setStmgText(this.smgText);
		this.smgDtoForUpdItems.get(0).setStmgFooter(this.smgFooter);

		//配信停止
		this.smgDtoForUpdItems.get(0).setStopMailFlg(this.stopMailFlg);
		//配信条件日数
		this.smgDtoForUpdItems.get(0).setStmgStepDay(this.stmgStepDay);
		//特定商品ID
		this.smgDtoForUpdItems.get(0).setStmgGoodsId(this.goodsId4Param);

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
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo, mgNoPd00500,pageNum00500,sortType00500,pageLimit00500")
	public Class doHmma00500() {

		//一覧画面に遷移
		return Hmma00500Page.class;
	}

	/**
	 * テンプレート一覧画面へ遷移
	 *
	 * @return
	 */
	public Class doHmma00526() {

		//テンプレート一覧画面に遷移
		return Hmma00526Page.class;
	}

	/**
	 * 特定商品選択画面へ遷移
	 *
	 * @return
	 */
	public Class doHmma00566() {

		//特定商品選択画面に遷移
		return Hmma00566Page.class;
	}

	/**
	 * テンプレート適用ボタン押下
	 * @return
	 * @throws IOException
	 */
	public Class doApplyTemplate() throws IOException {

		if(null == this.mgtNoPd){
			return null;
		}

		//テンプレート情報の取得
		final MgTemplateDto mgtDto = this.mailMagazineLogic.selMgTemplateById(this.mgtNoPd);

		//画面項目に適用する。
		this.smgTitle = mgtDto.getMgtTitle();
		this.smgText = mgtDto.getMgtText();
		//this.smgFooter = mgtDto.getMgtFooter();
		this.smgTxtFormat = mgtDto.getMgtTextFormat();

		//テキストの画面表示
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.smgTxtFormat)) {
    		this.smgTextText = this.smgText;
    		//this.smgFooterText = this.smgFooter;
		} else {
        	this.smgTextHtml = this.smgText;
        	//this.smgFooterHtml = this.smgFooter;
		}

		this.attachFileNameItems = new ArrayList<String>();
		this.attachFileNameHt = new Hashtable<String, Integer>();
		//配信メルマガ添付画像テンポラリフォルダにテンプレートの登録画像をコピー
		if("true".equals(mgtDto.getMgtImage())){
			this.hmma00565Logic.copyMgtImage2Stmgtmp(this.mgtNoPd, this.hansokuUserDto);

    		//添付ファイルの参照
			String td =
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.hansokuUserDto.getCompanyCd() + File.separator +
    			HmConst.SMG_STEP_FOLDER_NAME + File.separator +
    			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId();

			// ファイル名
			String fileName = "";

			List<File> dList = GrFile.getFileListSortByTime( td, false );
			for(File mgDir : (List<File>) dList){
				//フォルダ内のファイルを取得
				List<File> fList = GrFile.getFileListInDir( td + File.separator + mgDir.getName());
				for(File mgFile : (List<File>) fList){
					fileName = mgFile.getName();
        			// 画面表示用のファイル名リスト
        			this.attachFileNameItems.add( fileName );
        			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
        			this.attachFileNameHt.put( fileName, new Integer(mgDir.getName()) );
				}
    			// リストの連番
    			this.attachIdx = new Integer(mgDir.getName());
			}
		}

		//HTMLメール画像が存在すればtempフォルダにコピーする
		String mgtHtmlImg =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.MGT_FOLDER_NAME + File.separator +
			this.mgtNoPd + File.separator + HmConst.MG_HTML_IMG_FOLDER_NAME;
		if (GrFile.isExistDirectory(mgtHtmlImg)) {
			//添付フォルダがなければ生成
			if (GrStr.isBlank(this.smgTempDir)) {
				this.smgTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}

    		String smgtmpDir =
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.hansokuUserDto.getCompanyCd() + File.separator + HmConst.SMG_STEP_FOLDER_NAME + File.separator +
    			HmConst.TEMP_FOLDER_NAME + File.separator + this.smgTempDir + File.separator +
    			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator ;

    		GrFile.copyDirectory(mgtHtmlImg, smgtmpDir);
		}

		return null;
	}

	/**
	 * 配信メルマガ添付画像URL[ダイナミックプロパティ]
	 * @return
	 */
	public String getSmgTempImageUrlHref(){
		//prerenderでセットされた値を返却
		return this.smgTempImageUrl;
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
	 * 添付ファイル追加
	 * @return
	 */
	public void doAddAttachFile() throws IOException {

		if( null != this.attachFile ) {

			if( null == this.attachFileNameItems ) {
				this.attachFileNameItems = new ArrayList<String>();
			}
			if( null == this.attachFileNameHt ) {
				this.attachFileNameHt = new Hashtable<String, Integer>();
			}

			// リストの連番
			this.attachIdx++;

			// ファイル名
			String fileName = GrFile.getFileName( this.attachFile.getName() );
			// 既に同名のファイルがアップロードされている場合は、ファイル名に連番を振る。
			String newName = this.getAttachFileName( fileName, this.attachFileNameItems );

			// 画面表示用のファイル名リスト
			this.attachFileNameItems.add( newName );

			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
			this.attachFileNameHt.put( newName, this.attachIdx );

			//配信メルマガ添付画像テンポラリフォルダに画像をアップロード
			this.hmma00565Logic.uploadImage2Stmgtmp(this.attachFile, this.hansokuUserDto, this.attachIdx);
			// ファイル名が変更されている場合は物理ファイルリネイム
			if( false == fileName.equals( newName ) ) {
				this.renameAttachFile( fileName, newName );
			}
		}

		this.attachFile = null;
	}

	/**
	 * ファイル名リネーム
	 * @param srcFileName
	 * @param destFileName
	 */
	private void renameAttachFile( final String srcFileName, final String destFileName )
	throws IOException {

		String filePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.SMG_STEP_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + File.separator +
			this.attachIdx + File.separator;

			GrFile.moveFile( filePath + srcFileName, filePath + destFileName );
	}

	/**
	 * 添付ファイル一覧ダイナミックプロパティ
	 */
	public String getOpenAttachHref() throws IOException {

		return "hmma00565.html?attachProcFlg=true" + "&selAttachIdx=" + this.attachFileNameIndex;
	}

	/**
	 * 添付ファイル削除
	 *
	 */
	public void doDelAttach() throws IOException {

		if( null != this.attachFileNameItems &&
				0 < this.attachFileNameItems.size() ) {

			Integer attachIdx =
				this.attachFileNameHt.get( this.attachFileNameItems.get( this.attachFileNameIndex ) );

			String filePath =
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.hansokuUserDto.getCompanyCd() + File.separator +
    			HmConst.SMG_STEP_FOLDER_NAME + File.separator +
    			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + File.separator +
    			attachIdx + File.separator;

			// ファイル削除
			GrFile.del( filePath );

			// リストからの削除
			this.attachFileNameItems.remove( this.attachFileNameIndex );
		}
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
	 * アップロード画像のソース
	 * @return
	 * @throws IOException
	 */
	public String getAttachFileHtmlImgUrlSrc() throws IOException{
		if (GrStr.isBlank(this.attachFileHtmlImgUrl)) {
			return "";
		} else {
			return this.attachFileHtmlImgUrl;
		}
	}

	/**
	 * メール画像アップロード
	 * @return
	 */
	public void doAddAttachFileHtmlImg() throws IOException, InterruptedException {

		if( null != this.attachFileHtmlImg ) {

//			// アップロードファイル名チェック
//			if( true == GrFile.invalidName( GrFile.getFileName( this.attachFileHtmlImg.getName() ) ) ) {
//	    		Object[] args = { this.attachFileHtmlImg.getName() };
//	    		throw new SRuntimeException( "Wapp0003", args );
//			}
			// アップロードファイル拡張子チェック
			if( false == GrFile.isImageFile( this.attachFileHtmlImg.getName(), false ) ) {
				Object[] args = { this.attachFileHtmlImg.getName() };
				throw new SRuntimeException( "Wapp0004", args );
			}

			//添付フォルダがなければ生成
			if (GrStr.isBlank(this.smgTempDir)) {
				this.smgTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}
			// ファイル名
			//配信メルマガ添付画像テンポラリフォルダに画像をアップロード
			this.attachFileHtmlImgUrl = this.hmma00565Logic.uploadHtmlImage2Stmgtmp(this.attachFileHtmlImg, this.smgTempDir, this.hansokuUserDto, this.expandRate);
			this.expandRate = null;
			this.attachFileHtmlImgFlg = true;
			this.attachFileHtmlImgFlgOffsetTop = true;

    		//htmlで使用している画像の合計サイズチェック
    		String buf = this.hmCommonLogic.getStrParam(null, null, "html.mail.total.image.size");
    		long limSizeNum = new Long(buf.substring(0, buf.indexOf("-")));
    		String limSizeStr = buf.substring(buf.indexOf("-")+1, buf.length());
    		List<String> fList = this.hmCommonLogic.getFilePathFromHtmlImg(this.smgText + this.smgFooter);

    		long fSize = 0;
        	for(String fpath : (List<String>) fList) {
        		File f = new File(fpath);
        		if (f != null) {
        			fSize += f.length();
        		}
        	}
    		if (fSize > limSizeNum) {
    			this.attachFileHtmlImgUrl = "";
    			this.attachFileHtmlImgFlg = false;
    			this.attachFileHtmlImgFlgOffsetTop = false;	//フラグ戻さないと画像にスクロールされる
    			Object[] args = { "メルマガ本文", limSizeStr };
    			throw new SRuntimeException("Eapp0035",args);
    		}
		}
		this.attachFile = null;
	}

	/**
	 * お知らせ
	 * @return
	 */
	public Class<?> doHmma00571() {
		return Hmma00571Page.class;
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
		TenpoGroupDto tenpoGroupDto = this.hmma00565Logic.selectTenpoGroupById(this.hansokuUserDto.getTenpoGroupNo());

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
	 * 配信ステータス画像のダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getSmgSendStatusImgSrc() throws IOException{

		String ret = null;
		ret = this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) +
				"/hmma005/smgSendStatus_" + this.stmgSendStatus + ".gif";

		return ret;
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
