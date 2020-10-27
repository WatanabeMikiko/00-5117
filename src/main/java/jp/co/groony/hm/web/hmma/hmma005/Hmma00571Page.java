/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmma.hmma090.UpLoadFileDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * ステップメール 送信選択
 * @author shirokawa
 */
public class Hmma00571Page extends Hmma005Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * タイトル
	 */
	@Required(target="doHmma00565")
	@Length(maximum=100, target="doHmma00565")
	@SubapplicationScope
	public String roTitle;

	/**
	 * 本文（本文に含まれる画像リンクは絶対URL）
	 */
	@Required(target="doHmma00565")
	@Length(maximum=18000, target="doHmma00565")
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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00571Logic hmma00571Logic;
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
		List<OfficeDto> officeDtoList = this.hmma00571Logic.getOfficeDtoList(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());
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
		this.categoryCdItems = this.hmma00571Logic.getCategoryMstDtoList(this.hansokuUserDto.getCompanyCd());

		//投稿スタッフIDリスト
		if (this.roToukouOfficeCd == null) {
			if (this.roToukouOfficeCdItems != null && this.roToukouOfficeCdItems.size() > 0) {
				this.roToukouOfficeCd = Integer.parseInt(this.roToukouOfficeCdItems.get(0).getValue());
			}
		}
		if (this.roToukouOfficeCd != null) {
			this.roToukouUserIdItems = this.hmma00571Logic.getHansokuUserDtoList(this.hansokuUserDto.getCompanyCd(), this.roToukouOfficeCd);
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

			UpLoadFileDto upLoadFileDto = this.hmma00571Logic.uploadHtmlImage(this.htmlImageFile, this.tempDir, this.hansokuUserDto);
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

			this.roEyeCatchingImgUrl =  this.hmma00571Logic.uploadEyecatchImage(this.roEyeCatchingImgFile, this.tempDir, this.hansokuUserDto);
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

		this.hmma00571Logic.deleteEyecatchImage(this.tempDir, this.hansokuUserDto);

		this.roEyeCatchingImgUrl = null;

		return null;
	}

	/**
	 * 確認画面へ
	 *
	 * @return
	 */
	public Class<?> doHmma00565() throws Exception {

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

		return Hmma00565Page.class;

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
