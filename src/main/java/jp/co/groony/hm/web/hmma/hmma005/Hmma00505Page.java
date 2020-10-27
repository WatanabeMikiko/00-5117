/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.SendMailMagazineDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 配信メルマガ編集確認
 * @author T.Anzawa
 *
 */
public class Hmma00505Page extends Hmma005Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

	/**
	 * 配信メルマガ番号
	 */
	@SubapplicationScope
	public Integer smgNo;

	/**
	 * 配信メルマガ情報（更新用）
	 * ※編集確認画面への出力情報でもある。
	 */
	@SubapplicationScope
	public List<SendMailMagazineDto> smgDtoForUpdItems;

	/**
	 * メルマガDTO
	 */
	@SubapplicationScope
	public List<MailMagazineDto> mgDtoItems;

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
	 * 会社情報（回数券利用数の更新で使う）
	 */
	@SubapplicationScope
	public List<CompanyDto> coDtoItems;

	/**
	 * 更新前配信顧客数
	 */
	@SubapplicationScope
	public int initSendCnt;

	/**
	 * 顧客グループコード
	 */
	@SubapplicationScope
	public Integer kyaKanriGrpCd;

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
	 * メルマガ名
	 */
	@PageScope
	public String mgName;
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
	 * 配信区分名称
	 */
	@PageScope
	public String smgSendKbnName;
	/**
	 * 配信メルマガタイトル
	 */
	@SubapplicationScope
	public String smgTitle;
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
	 * 配信日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp smgSendDate;
	/**
	 * 配信時間(HH:mm)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp smgSendTime;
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
	 * 配信除外顧客登録人数
	 */
	@SubapplicationScope
	public Integer mgExceptKokyakuCnt;
	/**
	 * 個別指定顧客登録人数
	 */
	@SubapplicationScope
	public Integer mgIndividualKokyakuCnt;

	/**
	 * 配信顧客数
	 */
	@SubapplicationScope
	public Integer mgSendKokyakuCnt;

	/**
	 * 配信メルマガ番号
	 */
	@SubapplicationScope
	public Integer mgNo;

	/**
	 * 配信先（顧客グループ名）
	 */
	@PageScope
	public String kyaKanriGrpName;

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
	 * ANDまたはOR
	 */
	@PageScope
	public boolean schAndorFlg;

	/**
	 * キーワード
	 */
	@PageScope
	public boolean schKyaKeyWordFlg;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 配信区分
	 */
	@SubapplicationScope
	public String smgSendKbn;

	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class windowRetPage;
	/**
	 * メルマガDTO（更新前）
	 */
	@SubapplicationScope
	public List<MailMagazineDto> preMgDtoItems;
	/**
	 * 配信先区分（更新前）
	 */
	@SubapplicationScope
	public String preMgTargetKbn;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガ添付画像テンポラリフォルダに添付画像が登録されているか
	 */
	@PageScope
	public boolean smgTempImageFlg;
	/**
	 * メルマガ配信先区分が「顧客登録者に配信する」かどうかのフラグ
	 */
	@PageScope
	public boolean mgTargetkbnKokyakuFlg;
	/**
	 * メルマガ配信日時区分が「日時指定配信」かどうかのフラグ
	 */
	@PageScope
	public boolean smgSendDatetimeTimerFlg;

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
	 * 配信先区分フラグ（顧客登録者から個別指定して配信する）
	 */
	@SubapplicationScope
	public boolean mgTargetKbnIndividualFlg;
	/**
	 * 配信先区分フラグ（購読登録フォームからの登録者のみに配信する）
	 */
	@SubapplicationScope
	public boolean mgTargetKbnFormregistFlg;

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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00505Logic hmma00505Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma005_hmma00505";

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

		//20100121 ikemoto
		//顧客の選択方法を「読者グループ、顧客絞り込み、個別」の3つから「個別」のみにする
		this.mgTargetKbn = HmConst.MG_TARGETKBN_INDIVIDUAL;

		//サブウインドウの戻り先ページを設定
		this.windowRetPage = Hmma00505Page.class;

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

    	//今月送信可能メルマガ件数
    	this.getMailSendAbleCnt();

		//画面情報の初期設定
		this.setInitPageInfo();

		//PREタグの表示有無
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.smgTxtFormat)) {
			this.preFlg = true;
		}

		return null;
	}

	/**
	 * 配信メルマガ情報の更新
	 * @throws IOException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo, mgNoPd00500,pageNum00500,sortType00500,pageLimit00500")
	public Class doSmgUpdate() throws IOException{

		//配信日時のチェック
		if(HmConst.SMG_SEND_DATETIME_TIMER.equals(this.smgSendKbn)){
			Integer minute;
			if(null != (minute = this.hmma00505Logic.chkSendDateTime(this.smgDtoForUpdItems.get(0).getSmgSendDatetime(), this.getHansokuUserDto()))){
				//配信日時が「現在日時+X分」以内であれば、警告メッセージを設定して自画面遷移。
				List<Object> olist = new ArrayList<Object>();
				olist.add(minute);
				FacesMessageUtil.addInfoMessage("Wapp1055", olist.toArray());
				return null;
			}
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
    		String destStr = this.smgDtoForUpdItems.get(0).getSmgNo() + "/";
    		this.smgText = this.smgText.replace(srcStr, destStr);
    		this.smgFooter = this.smgFooter.replace(srcStr, destStr);
		}
		//テンプレートからの作成ならば画像を配信メールフォルダにコピーして
		//URLを書き換える
		String mgtRegex = ".*company/[0-9]+/mgt/[0-9]+/mghtmlimg.*";
		if (this.smgText.matches(mgtRegex) || this.smgFooter.matches(mgtRegex)) {
    		//本文のsrcで使用しているURLをテンプレートフォルダから正規フォルダへ書き換える
    		String srcStr = HmConst.MGT_FOLDER_NAME + "/[0-9]+/" + HmConst.MG_HTML_IMG_FOLDER_NAME;
    		String destStr = HmConst.SMG_FOLDER_NAME + "/" + this.smgDtoForUpdItems.get(0).getSmgNo() + "/" + HmConst.MG_HTML_IMG_FOLDER_NAME;
    		this.smgText = this.smgText.replaceAll(srcStr, destStr);
    		this.smgFooter = this.smgFooter.replaceAll(srcStr, destStr);
		}

		this.smgDtoForUpdItems.get(0).setSmgText(this.smgText);
		this.smgDtoForUpdItems.get(0).setSmgFooter(this.smgFooter);
		this.smgDtoForUpdItems.get(0).setSmgTextFormat(this.smgTxtFormat);

		//配信メルマガ更新
		this.hmma00505Logic.updSendMailMagazine(this);

		//一時フォルダからメルマガNoフォルダへHTML画像を移動
		this.hmma00505Logic.moveSmgtmp(this);

		//イメージフォルダのパス
		String imagePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.SMG_FOLDER_NAME + File.separator + this.smgDtoForUpdItems.get(0).getSmgNo() + File.separator +
			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator;

		//HTMLで未使用のファイルを削除
		this.hmCommonLogic.deleteNoUseHtmlImgFile(this.smgText + this.smgFooter, imagePath);
		//一覧画面に遷移
		return Hmma00500Page.class;
	}

	/**
	 * テストメール送信
	 * @throws IOException
	 */
	public Class doSendTest() throws IOException{

		//HTML内のファイルパスを取得
		this.htmlImgFileList = hmCommonLogic.getFilePathFromHtmlImg(this.smgText + this.smgFooter);

		//送信
		this.hmma00505Logic.sendTestMailMagazine(this);

		//正常送信完了メッセージ
		FacesMessageUtil.addInfoMessage("Iapp1051");

		return null;
	}

	/**
	 * 配信メルマガ編集画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgNo,smgDtoForUpdItems,mgDtoItems,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,mgTargetKbnKokyakuFlg,mgTargetKbnIndividualFlg,mgTargetKbnFormregistFlg,coDtoItems,initSendCnt,mgtNoPd,smgTitle,smgSendKbn,smgSendDate,smgSendTime,smgText,smgFooter,preMgTargetKbn,preMgDtoItems,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink")
	public Class doHmma00504() {

		return Hmma00504Page.class;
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
	 * 画面情報設定
	 * @throws IOException
	 */
	private void setInitPageInfo() throws IOException {

		this.mgFromMadd = smgDtoForUpdItems.get(0).getMgFromMadd();
		this.mgFromName = smgDtoForUpdItems.get(0).getMgFromName();

		this.mgTargetkbnKokyakuFlg = false;
		this.mgTargetKbnIndividualFlg = false;

		//個別配信
		this.mgTargetkbnKokyakuFlg = false;
		this.mgIndividualKokyakuCnt = this.mailMagazineLogic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());
		this.mgTargetKbnIndividualFlg = true;


		//配信メルマガ情報を画面表示項目に設定
		this.smgSendStatusName = this.smgDtoForUpdItems.get(0).getSmgSendStatusName();
		this.smgTitle = this.smgDtoForUpdItems.get(0).getSmgTitle();
		this.smgSendDate = this.smgDtoForUpdItems.get(0).getSmgSendDatetime();
		this.smgSendTime = this.smgDtoForUpdItems.get(0).getSmgSendDatetime();
		this.smgText = this.smgDtoForUpdItems.get(0).getSmgText();
		if (this.smgText != null) {
			this.mgtTextMobPrev = this.smgText.replace("\n", "<br/>");
		}
		this.smgFooter = this.smgDtoForUpdItems.get(0).getSmgFooter();

		//画面保持項目
		this.smgSendKbn = this.smgDtoForUpdItems.get(0).getSmgSendKbn();
		this.smgSendKbnName = this.hmCommonLogic.getItemName(HmConst.HCD_SMG_SEND_KBN, this.smgSendKbn);	//編集画面で変更されているかもしれないので、名称をとりなおす。

		//メルマガ配信日時区分が「日時指定配信」かどうかのフラグ設定
		if(HmConst.SMG_SEND_DATETIME_TIMER.equals(this.smgDtoForUpdItems.get(0).getSmgSendKbn())){
			this.smgSendDatetimeTimerFlg = true;
		}else{
			this.smgSendDatetimeTimerFlg = false;
		}

		/*2009/03/25 ikemoto 複数ファイルアップのため
		//配信メルマガ添付画像テンポラリフォルダの添付画像の設定
		if(null != (this.smgTempImage = this.hmma00505Logic.getSmgTempImage(this.hansokuUserDto))){
			//画像あり
			this.smgTempImageFlg = true;
			this.smgTempImageUrl =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
				HmConst.COMPANY_FOLDER_NAME + "/" +
				this.hansokuUserDto.getCompanyCd() + "/" +
				HmConst.SMG_FOLDER_NAME + "/" +
				HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + "/" +
				this.smgTempImage;
		}else{
			//画像なし
			this.smgTempImageFlg = false;
			this.smgTempImage = null;
			this.smgTempImageUrl = null;
		}
		*/

		this.mgNo = this.mgDtoItems.get(0).getMgNo();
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
			HmConst.SMG_FOLDER_NAME + File.separator +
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
				"/hmma005/smgSendStatus_" + this.smgDtoForUpdItems.get(0).getSmgSendStatus() + ".gif";

		return ret;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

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
			HmConst.SMG_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + File.separator +
			idx;

		this.dlAttachFile( fileName, attachFilePath );
	}

	/**
	 * 添付ファイル一覧ダイナミックプロパティ
	 */
	public String getOpenAttachHref() throws IOException {

		return "hmma00505.html?attachProcFlg=true" + "&selAttachIdx=" + this.attachFileNameIndex;
	}

	/**
	 * 個別指定ウインドウの呼び出し
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgDtoForUpdItems,mgDtoItems,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,mgTargetKbnKokyakuFlg,mgTargetKbnIndividualFlg,mgTargetKbnFormregistFlg,coDtoItems,initSendCnt,windowRetPage,mgNo,mgFromMadd,mgFromName,mgNoPd,mgtNoPd,smgTitle,smgSendKbn,smgSendDate,smgSendTime,smgText,smgFooter,mgExceptKokyakuCnt,mgIndividualKokyakuCnt,smgSendKbnName,smgSendDatetimeTimerFlg,mgTargetKbnName,mgTargetkbnKokyakuFlg,mgTargetKokbnName,mgTargetSexName,mgTargetAreaName,mgTargetJobName,mgTargetGeneName,mgTargetTaddName,sendTestMadd,preMgTargetKbn,preMgDtoItems,kyaKanriGrpCd,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgSendKokyakuCnt")
	public Class doIndividualWindow() {

		return Hmma00553Page.class;
	}

}
