/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.StepMailGoodsRankDto;
import jp.co.groony.hm.web.hmma.hmma090.UpLoadFileDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * ステップメール LiveMembersお知らせ
 * @author shirokawa
 */
public class Hmma00570Page extends Hmma005Page {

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
//	@TimestampConverter(pattern="yyyy-MM-dd HH:mm")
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
//	@Required(target="doHmma00560,doHmma00515,doHmma00509,doHmma00510,doHmma00559,doHmma00561")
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

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * タイトル
	 */
	@Required(target="doHmma00560")
	@Length(maximum=100, target="doHmma00560")
	@SubapplicationScope
	public String roTitle;

	/**
	 * 本文（本文に含まれる画像リンクは絶対URL）
	 */
	@Required(target="doHmma00560")
	@Length(maximum=18000, target="doHmma00560")
	@SubapplicationScope
	public String roText;

	/**
	 * 投稿店舗コードリスト
	 */
	@PageScope
	public List<FormListDto> roToukouOfficeCdItems;
	/**
	 * 投稿店舗コード
	 */
	@Required
	@SubapplicationScope
	public Integer roToukouOfficeCd;

	/**
	 * 投稿スタッフIDリスト
	 */
	@PageScope
	public List<FormListDto> roToukouUserIdItems;

	/**
	 * 投稿スタッフID
	 */
	@SubapplicationScope
	public String roToukouUserId;

	/**
	 * カテゴリコードリスト
	 */
	@PageScope
	public List<FormListDto> categoryCdItems;
	/**
	 * カテゴリコード
	 * 複数選択
	 */
	@SubapplicationScope
	public Integer[] categoryCd;

	/**
	 * アイキャッチ画像アップロードファイル
	 */
	@PageScope
	public UploadedFile roEyeCatchingImgFile;

	/**
	 * アイキャッチ画像 絶対URL
	 */
	@SubapplicationScope
	public String roEyeCatchingImgUrl;

	/**
	 * htmlアップロード画像
	 */
	@PageScope
	public UploadedFile htmlImageFile;

	/**
	 * htmlアップロード画像リスト
	 */
	@SubapplicationScope
	public List<UpLoadFileDto> htmlImageFileItems;
	@PageScope
	public int htmlImageFileIndex;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * TinyMCE
	 */
	@SubapplicationScope
	public String TinyMCE;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * アイキャッチアップロード画像有無
	 */
	@PageScope
	public boolean attachFileEyecatchImgFlg = false;

	/**
	 * 画像の一時フォルダ
	 */
	@SubapplicationScope
	public String tempDir;

	/**
	 * htmlアップロード画像有無
	 */
	@PageScope
	public boolean attachFileOshiraseHtmlImgFlg = false;

	/**
	 * お知らせフラグ
	 */
	@SubapplicationScope
	public boolean oshiraseFlag;

//	/**
//	 * ステップ項目
//	 */
//	@SubapplicationScope
//	public Integer stmgStepItemCd;
//
//	/**
//	 * 配信条件日数
//	 */
//	@SubapplicationScope
//	public Integer stmgStepDay;
//
//	/**
//	 * ステップメールの登録店舗
//	 */
//	@SubapplicationScope
//	public Integer stmgOfficeCd;
//
//	/**
//	 * ステップメール特定商品
//	 */
//	@SubapplicationScope
//	public List<StepMailGoodsRankDto> stepMailGoodsRankItems;
//
//	/**
//	 * メールフラグ
//	 */
//	@SubapplicationScope
//	public boolean stmgMailFlag;
//
//	/**
//	 * お知らせフラグ
//	 */
//	@SubapplicationScope
//	public boolean stmgOshiraseFlag;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00570Logic hmma00570Logic;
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
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//所属店舗リスト
		List<OfficeDto> officeDtoList = this.hmma00570Logic.getOfficeDtoList(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());
		if (officeDtoList != null) {

			//投稿店舗リスト
			this.roToukouOfficeCdItems = new ArrayList<FormListDto>();

			List<Integer> koukaiOfficeCdList = new ArrayList<Integer>();
			for (OfficeDto officeDto : officeDtoList) {
				this.roToukouOfficeCdItems.add(new FormListDto(officeDto.getOfName(),officeDto.getOfficeCd().toString()));
				koukaiOfficeCdList.add(officeDto.getOfficeCd());
			}

		}

		//カテゴリリストの取得
		this.categoryCdItems = this.hmma00570Logic.getCategoryMstDtoList(this.hansokuUserDto.getCompanyCd());

		//投稿スタッフIDリスト
		if (this.roToukouOfficeCd == null) {
			if (this.roToukouOfficeCdItems != null && this.roToukouOfficeCdItems.size() > 0) {
				this.roToukouOfficeCd = Integer.parseInt(this.roToukouOfficeCdItems.get(0).getValue());
			}
		}
		if (this.roToukouOfficeCd != null) {
			this.roToukouUserIdItems = this.hmma00570Logic.getHansokuUserDtoList(this.hansokuUserDto.getCompanyCd(), this.roToukouOfficeCd);
		}

		//本文（本文に含まれる画像リンクは絶対URL）
		this.TinyMCE = this.roText;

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

		//htmlアップロードファイルの有無
		if (this.htmlImageFileItems != null && this.htmlImageFileItems.size() > 0) {
			this.attachFileOshiraseHtmlImgFlg = true;
		} else {
			this.attachFileOshiraseHtmlImgFlg = false;
		}

		//アイキャッチアップロード画像有無
		if (!GrStr.isBlank(roEyeCatchingImgUrl)) {
			this.attachFileEyecatchImgFlg = true;
		} else {
			this.attachFileEyecatchImgFlg = false;
		}

		return null;
	}

	/**
	 * html画像アップロード
	 *
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public Class<?> doHtmlImageUpLoad() throws IOException, InterruptedException {

		if (this.htmlImageFile != null) {

			// アップロードファイル拡張子チェック
			if( false == GrFile.isImageFile( this.htmlImageFile.getName(), false ) ) {
				Object[] args = { this.htmlImageFile.getName() };
				throw new SRuntimeException( "Wapp0004", args );
			}

			//一時フォルダ
			if (GrStr.isBlank(this.tempDir)) {
				this.tempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}

			if (this.htmlImageFileItems == null) {
				this.htmlImageFileItems = new ArrayList<UpLoadFileDto>();
			}

			UpLoadFileDto upLoadFileDto = this.hmma00570Logic.uploadHtmlImage(this.htmlImageFile, this.tempDir, this.hansokuUserDto);
			this.htmlImageFileItems.add(upLoadFileDto);
		}

		return null;
	}

	/**
	 * html画像表示削除
	 * ファイルは残す
	 *
	 * @return
	 */
	public Class<?> doHtmlImageDelete() {

		this.htmlImageFileItems.remove(this.htmlImageFileIndex);

		return null;
	}

	/**
	 * アイキャッチ画像アップロード
	 *
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public Class<?> doEyecatchImageUpLoad() throws IOException, InterruptedException {

		if (this.roEyeCatchingImgFile != null) {

			// アップロードファイル拡張子チェック
			if( false == GrFile.isImageFile( this.roEyeCatchingImgFile.getName(), false ) ) {
				Object[] args = { this.roEyeCatchingImgFile.getName() };
				throw new SRuntimeException( "Wapp0004", args );
			}

			//一時フォルダ
			if (GrStr.isBlank(this.tempDir)) {
				this.tempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}

			this.roEyeCatchingImgUrl =  this.hmma00570Logic.uploadEyecatchImage(this.roEyeCatchingImgFile, this.tempDir, this.hansokuUserDto);
		} else {
			this.roEyeCatchingImgUrl = null;
		}

		return null;
	}

	/**
	 * アイキャッチ画像削除
	 *
	 * @return
	 * @throws InterruptedException
	 * @throws IOException
	 */
	public Class<?> doEyecatchImageDelete() throws IOException, InterruptedException {

		this.hmma00570Logic.deleteEyecatchImage(this.tempDir, this.hansokuUserDto);

		this.roEyeCatchingImgUrl = null;

		return null;
	}

	/**
	 * 確認画面へ
	 *
	 * @return
	 */
	public Class<?> doHmma00560() throws Exception {

		//htmlで使用している画像の合計サイズチェック
		//3MB
		long limSizeNum = 3145728;
		List<String> fList = this.hmCommonLogic.getFilePathFromHtmlImg(this.roText);

		long fSize = 0;
		for(String fpath : (List<String>) fList) {

			fSize += GrFile.fileSize(fpath);
		}
		if (fSize > limSizeNum) {
			throw new SRuntimeException("Eapp1974");
		}

		this.oshiraseFlag = true;

		return Hmma00560Page.class;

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
	 * アップロードhtml画像
	 *
	 * @return
	 */
	public String gethtmlUploadImageSrc() {
		return this.htmlImageFileItems.get(this.htmlImageFileIndex).getFileUrl();
	}

	/**
	 * アップロードhtml画像サイズ
	 *
	 * @return
	 */
	public String gethtmlUploadImageSize() {
		return this.htmlImageFileItems.get(this.htmlImageFileIndex).getFileSize();
	}

	/**
	 * アップロードhtml画像削除
	 *
	 * @return
	 */
	public String getdoHtmlImageDeleteLinkOnclick() {
		return "setRichTextSubmit('includeChildBody:hmma00570Form:htmlImageFileItems:"+this.htmlImageFileIndex+":doHtmlImageDelete');";
	}

	/**
	 * アップロードアイキャッチ画像
	 *
	 * @return
	 */
	public String geteyecatchUploadImageSrc() {
		return this.roEyeCatchingImgUrl;
	}

}
