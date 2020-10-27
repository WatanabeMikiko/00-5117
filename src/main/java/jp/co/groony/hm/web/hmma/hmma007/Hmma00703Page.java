/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma007;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.MgsmSendCountDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.MgTemplateDto;
import jp.co.groony.hm.dto.MgsmSendCountDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * @author T.Anzawa
 *
 */
public class Hmma00703Page extends Hmma007Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * メルマガ情報（更新用）
	 */
	@SubapplicationScope
	public List<MgTemplateDto> mgtDtoForUpdItems;

	/**
	 * メルマガテンプレートコード（必須）
	 */
	@SubapplicationScope
	public Integer mgtNo;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガテンプレート名
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	public String mgtName;
	/**
	 * 配信メルマガタイトル
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=200, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	public String mgtTitle;
	/**
	 * 添付画像
	 */
	@PageScope
	public UploadedFile uploadedFile;
	/**
	 * 画像削除チェック
	 */
	@PageScope
	public boolean delOption;
	/**
	 * 配信メルマガ本文
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=18000, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	public String mgtText;
	/**
	 * 配信メルマガフッター
	 */
	@PageScope
	@Length(maximum=3000, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	public String mgtFooter;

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
	@Required(target="doUpdate")
	public String mgtTxtFormat;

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
	public String mgtTextText;

	/**
	 * 一時メール内容（書式HTML用）
	 */
	@SubapplicationScope
	public String mgtTextHtml;

	/**
	 * 一時フッター内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String mgtFooterText;

	/**
	 * 一時フッター内容（書式HTML用）
	 */
	@SubapplicationScope
	public String mgtFooterHtml;

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String mgtTempDir;

	/**
	 * アップロード画像の伸縮率
	 */
	@PageScope
	@LongRange(minimum = 10, maximum = 300, target="doAddAttachFileHtmlImg")
	public Integer expandRate;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガ画像
	 */
	@PageScope
	public String mgtImage;
	/**
	 * メルマガ画像URL
	 */
	@PageScope
	public String imageUrl;
	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;

	/**
	 * 今月配信可能件数
	 */
	@PageScope
	public int monthsendAbleCnt;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガテンプレート名（更新前）
	 */
	@PageScope
	public String mgtNameOld;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 画像の有無
	 */
	@PageScope
	public boolean mgtImageFlg;

	/**
	 * 添付ファイル処理フラグ
	 * ※trueの場合initialize実行時に添付ファイルをダウンロードする
	 */
	public boolean attachProcFlg;

	/**
	 * 選択された添付ファイルのリスト内インデックス
	 */
	public int selAttachIdx;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma00703Logic hmma00703Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma007_hmma00703";

	/**
	 * 会社TBL DAO
	 */
	public CompanyDao companyDao;

	/**
	 * 月別配信総数(DI対象)
	 */
	public MgsmSendCountDao mgsmSendCountDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面入力パラメータチェック
		if(null == this.mgtDtoForUpdItems) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		/*
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		*/

		//メルマガリスト（プルダウン）の設定
		//this.mgNoPdItems = this.mailMagazineLogic.getMgFormList2(this.hansokuUserDto.getCompanyCd());

		// 添付ファイルダウンロード
		if( true == this.attachProcFlg ) {
			this.attachProc();
			this.attachProcFlg = false;
			return null;
		}

		//画面情報の初期設定
		if(GrStr.isBlank(this.mgtName)){
			if(null != this.mgtDtoForUpdItems.get(0).getMgtImage()){
				if (this.attachFileNameItems == null || this.attachFileNameItems.size() == 0) {
    				//配信メルマガ添付画像フォルダから、配信メルマガ添付画像テンポラリフォルダに画像コピー
    				this.hmma00703Logic.copySmgImage2Smgtmp(this.mgtDtoForUpdItems.get(0).getMgtNo(), this.getHansokuUserDto());
				}
			}else{
				if (this.attachFileNameItems == null || this.attachFileNameItems.size() == 0) {
    				//配信メルマガ添付画像テンポラリフォルダを削除
    				this.hmma00703Logic.delSmgtmpDir(this.hansokuUserDto);
				}
			}
		}

		//画面情報の初期設定
		if(GrStr.isBlank(this.mgtName)){
			this.setInitPageInfo();
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		//月間配信可能数
		Integer monthlyCnt = this.hmCommonLogic.getIntegerParam(hansokuUserDto.getCompanyCd(), null, "mg.init.purchase.cnt");
		CompanyDto coDto = this.companyDao.selectById(hansokuUserDto.getCompanyCd());

		//配信月のメルマガ総配信数を取得
		int allMgSendCnt = 0;
		MgsmSendCountDto mgsmSendCountDto = mgsmSendCountDao.selectById(hansokuUserDto.getCompanyCd(),
				mailMagazineLogic.getSendMonth(hansokuUserDto.getCompanyCd(), GrDate.getSysTimestamp()));
		if (mgsmSendCountDto != null) {
			allMgSendCnt = mgsmSendCountDto.getMgsmCount();
		}

		// 限定検索設定を取得する
		boolean isLimitedDisplayKokyaku1 = super.isLimitedDisplayKokyaku1() & !isAllTenpoUser(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());

		//配信月に配信予定の配信対象顧客数の合計を取得
		int kokyakuCnt2 = this.mailMagazineLogic.getTotalCntForSendExpectedMg(
				hansokuUserDto.getCompanyCd(), GrDate.getSysTimestamp(), isLimitedDisplayKokyaku1, this.hansokuUserDto.getHaUserId());

		//回数券の利用回数から回数券の残数を取得
		Integer addCnt = this.hmCommonLogic.getIntegerParam(hansokuUserDto.getCompanyCd(), null, "mg.adda.purchase.cnt");
		addCnt = coDto.getCoMgKounyuCnt().intValue() * addCnt.intValue();
		if (coDto.getCoMgKounyuCntUse() == null) {
			coDto.setCoMgKounyuCntUse(0);
		}
		Integer kaisuuZan = addCnt - coDto.getCoMgKounyuCntUse();
		//今月配信可能件数（３００-今月配信数-今月配信予定数＋回数件の残数)
		//配信済み、予定が３００以内ならば（３００-今月配信数-今月配信予定数＋回数券の残数)
		if ((monthlyCnt - allMgSendCnt - kokyakuCnt2) > 0) {
			this.monthsendAbleCnt = monthlyCnt - allMgSendCnt - kokyakuCnt2 + kaisuuZan;

		//超えている場合は回数券の残数
		} else {
			this.monthsendAbleCnt = kaisuuZan;
		}
		if (this.monthsendAbleCnt < 0) {
			this.monthsendAbleCnt = 0;
		}

		return null;
	}

	/**
	 * メルマガテンプレートの更新
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schMgtName,pageNum00700,sortType00700,pageLimit00700")
	public Class<?> doUpdate()
	throws SRuntimeException, IOException {

		//データチェック
//		this.hmCommonLogic.validateUploadImg(this.uploadedFile);

		//HTMLの場合、画像ファイルがアップロードされているかチェック
		if (HmConst.MG_FORMAT_HTML.equals(mgtTxtFormat)) {
    		if (!this.hmCommonLogic.isExistHtmlImg(this.mgtText+this.mgtFooter)) {
    			FacesMessageUtil.addInfoMessage("Eapp0041");
    			return null;
    		}
		}

		if (GrStr.isBlank(this.mgtText)) { this.mgtText = ""; }
		if (GrStr.isBlank(this.mgtFooter)) { this.mgtFooter = ""; }
		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		this.mgtText = this.mgtText.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.mgtText = this.mgtText.replace("\\", "/");
		this.mgtFooter = this.mgtFooter.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.mgtFooter = this.mgtFooter.replace("\\", "/");

		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + this.mgtTempDir + "/";
		String destStr = this.mgtDtoForUpdItems.get(0).getMgtNo() + "/";
		this.mgtText = this.mgtText.replace(srcStr, destStr);
		this.mgtFooter = this.mgtFooter.replace(srcStr, destStr);

		this.mgtDtoForUpdItems.get(0).setMgtText(this.mgtText);
		this.mgtDtoForUpdItems.get(0).setMgtFooter(this.mgtFooter);
		this.mgtDtoForUpdItems.get(0).setMgtTextFormat(this.mgtTxtFormat);

		//更新
		this.hmma00703Logic.doUpdate(this);

		//一時フォルダからメルマガNoフォルダへHTML画像を移動
		this.hmma00703Logic.moveMgttmp(this);

		//イメージフォルダのパス
		String imagePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.SMG_FOLDER_NAME + File.separator + this.mgtDtoForUpdItems.get(0).getMgtNo() + File.separator +
			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator;

		//HTMLで未使用のファイルを削除
		this.hmCommonLogic.deleteNoUseHtmlImgFile(this.mgtText + this.mgtFooter, imagePath);

		//ファイルアップロード
		if(null != this.attachFileNameItems && this.attachFileNameItems.size() > 0){
			this.hmma00703Logic.copySmgTmpImage2Smg(this.mgtDtoForUpdItems.get(0).getMgtNo(), this.hansokuUserDto);
		}
		return Hmma00700Page.class;
	}

	/**
	 * メルマガテンプレートの削除
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doDelete() {

		//削除
		this.hmma00703Logic.deleteById(this);

		//一覧画面に遷移
		return Hmma00700Page.class;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schMgtName,pageNum00700,sortType00700,pageLimit00700")
	public Class<?> doHmma00700() {

		//一覧画面に遷移
		return Hmma00700Page.class;
	}

	/**
	 * 詳細画面遷移
	 * @return
	 */
	public Class<?> doHmma00702() {

		//詳細画面に遷移
		return Hmma00702Page.class;
	}

	/**
	 * 添付ファイル参照ボタン
	 * @return
	 * @throws IOException
	 */
	public Class<?> doRefAttachFile() throws IOException{

		//物理パスの生成
		String attachFilePath =
    		this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.MGT_FOLDER_NAME + File.separator +
			this.mgtDtoForUpdItems.get(0).getMgtNo() + File.separator +
			this.mgtDtoForUpdItems.get(0).getMgtImage();

		this.hmmaCommonLogic.refDownloadFile( this.response, this.facesContext, attachFilePath );

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00400999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00400-999");
		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00500-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
		this.doHmma00600999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00600-999");
		this.doHmma00557999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00557-999");
	}

	/**
	 * 画面情報の初期設定
	 */
	private void setInitPageInfo() throws IOException {

		//画面情報の初期設定
		//this.mgNoPd = this.mgtDtoForUpd.getMgNo();
		this.mgtName = this.mgtDtoForUpdItems.get(0).getMgtName();
		/* 2009/03/30 ikemoto 複数添付対応
		if(this.mgtDtoForUpd.isMgtImageFlg()){
			this.mgtImage = this.mgtDtoForUpd.getMgtImage();
			this.imageUrl = this.mgtDtoForUpd.getImageUrl() + "?newwindow=true";
		}
		*/
		this.mgtTitle = this.mgtDtoForUpdItems.get(0).getMgtTitle();
		this.mgtText = this.mgtDtoForUpdItems.get(0).getMgtText();
		this.mgtFooter = this.mgtDtoForUpdItems.get(0).getMgtFooter();
		this.regDate = this.mgtDtoForUpdItems.get(0).getRegDate();
		this.mgtTxtFormat = this.mgtDtoForUpdItems.get(0).getMgtTextFormat();

		//テキストの画面表示
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.mgtTxtFormat)) {
    		this.mgtTextText = this.mgtText;
    		this.mgtFooterText = this.mgtFooter;
		} else {
        	this.mgtTextHtml = this.mgtText;
        	this.mgtFooterHtml = this.mgtFooter;
		}

		//添付ファイルの参照
		if ("true".equals(this.mgtDtoForUpdItems.get(0).getMgtImage()) && this.attachFileNameItems == null) {

			this.attachFileNameItems = new ArrayList<String>();
			this.attachFileNameHt = new Hashtable<String, Integer>();
			String td = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.MGT_FOLDER_NAME + File.separator +
    			this.mgtDtoForUpdItems.get(0).getMgtNo().toString() + File.separator +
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

		//画面制御情報の設定
		this.mgtImageFlg = this.mgtDtoForUpdItems.get(0).isMgtImageFlg();

		//画面保持情報の設定
		this.mgtNameOld = this.mgtDtoForUpdItems.get(0).getMgtName();

	}

	/**
	 * 画像URL[ダイナミックプロパティ]
	 * @return
	 */
	public String getImageUrlHref(){
		return this.imageUrl;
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
			this.hmma00703Logic.uploadImage2Smgtmp(this.attachFile, this.hansokuUserDto, this.attachIdx);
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
			HmConst.MGT_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + File.separator +
			this.attachIdx + File.separator;

			GrFile.moveFile( filePath + srcFileName, filePath + destFileName );
	}

	/**
	 * 添付ファイル一覧ダイナミックプロパティ
	 */
	public String getOpenAttachHref() throws IOException {

		return "hmma00703.html?attachProcFlg=true" + "&selAttachIdx=" + this.attachFileNameIndex;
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
    			HmConst.MGT_FOLDER_NAME + File.separator +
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
			HmConst.MGT_FOLDER_NAME + File.separator +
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
			if (GrStr.isBlank(this.mgtTempDir)) {
				this.mgtTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}
			// ファイル名
			//配信メルマガ添付画像テンポラリフォルダに画像をアップロード
			this.attachFileHtmlImgUrl = this.hmma00703Logic.uploadHtmlImage2Smgtmp(this.attachFileHtmlImg, this.mgtTempDir, this.hansokuUserDto, this.expandRate);
			this.expandRate = null;
			this.attachFileHtmlImgFlg = true;
			this.attachFileHtmlImgFlgOffsetTop = true;

    		//htmlで使用している画像の合計サイズチェック
    		String buf = this.hmCommonLogic.getStrParam(null, null, "html.mail.total.image.size");
    		long limSizeNum = new Long(buf.substring(0, buf.indexOf("-")));
    		String limSizeStr = buf.substring(buf.indexOf("-")+1, buf.length());
    		List<String> fList = this.hmCommonLogic.getFilePathFromHtmlImg(this.mgtText + this.mgtFooter);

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

}
