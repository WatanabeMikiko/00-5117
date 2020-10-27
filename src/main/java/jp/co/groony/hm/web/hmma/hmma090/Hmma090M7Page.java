/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.internal.ValidatorChain;
import javax.faces.validator.Validator;
import javax.faces.validator.ValidatorException;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.IntegerConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;
import org.seasar.teeda.extension.validator.TRequiredValidator;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationOshiraseCategoryDto;
import jp.co.groony.hm.dto.ReservationOshiraseDto;
import jp.co.groony.hm.dto.ReservationOshiraseOfficeDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * LiveMembers設定
 * お知らせ作成
 *
 * @author ikemoto
 *
 */
public class Hmma090M7Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

	/**
	 * お知らせID
	 */
	@SubapplicationScope
	public Integer reservationOshiraseId;

	/**
	 * 操作区分 1:編集、2:コピー
	 */
	@SubapplicationScope
	public String opeKbn;
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * タイトル
	 */
	@Required(target="doHmma090M8")
	@Length(maximum=100, target="doHmma090M8")
	@SubapplicationScope
    public String roTitle;

    /**
     * 本文（本文に含まれる画像リンクは絶対URL）
     */
	@Required(target="doHmma090M8")
	@Length(maximum=18000, target="doHmma090M8")
	@SubapplicationScope
    public String roText;

    /**
     * 公開日区分 1:[非公開]、2:[今すぐ公開]、3:[公開日指定]
     */
	@Required(target="doHmma090M8")
	@SubapplicationScope
    public String roKoukaiKbn;

    /**
     * 公開指定日時
     */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
    public Timestamp releaseday;
	@SubapplicationScope
	@LongRange(target="doHmma090M8", minimum = 0, maximum = 23)
	@IntegerConverter()
    public Integer releaseday_h;
	@SubapplicationScope
	@LongRange(target="doHmma090M8", minimum = 0, maximum = 59)
	@IntegerConverter()
    public Integer releaseday_m;

	/**
	 * 公開範囲区分（店舗:1、顧客:2）
	 */
	@Required(target="doHmma090M8")
	@SubapplicationScope
	public String roRangeKbn;

    /**
     * 公開店舗コードリスト
     */
	@PageScope
    public List<FormListDto> koukaiOfficeCdItems;
    /**
     * 公開店舗コード
     * 複数選択
     * ※ダイナミックバリデータあり
     */
	@SubapplicationScope
    public Integer[] koukaiOfficeCd;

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
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 公開顧客数
	 */
	@PageScope
	public Integer kokyakuCnt;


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
	public boolean attachFileHtmlImgFlg = false;

	/**
	 * カテゴリ作成の呼び出し画面
	 */
	@SubapplicationScope
	public String categorySourcePage;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090M7Logic hmma090M7Logic;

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

		boolean iniFlg = false;

		//公開区分
		if (this.roKoukaiKbn == null) {
			this.roKoukaiKbn = "1";
			iniFlg = true;
		}

		//公開範囲区分
		if(this.roRangeKbn == null) {
			this.roRangeKbn = "1";
		}

		//所属店舗リスト
		List<OfficeDto> officeDtoList = this.hmma090M7Logic.getOfficeDtoList(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());
		if (officeDtoList != null) {

    		//投稿店舗リスト
    		this.roToukouOfficeCdItems = new ArrayList<FormListDto>();
    		//公開店舗リスト
    		this.koukaiOfficeCdItems = new ArrayList<FormListDto>();

    		List<Integer> koukaiOfficeCdList = new ArrayList<Integer>();
			for (OfficeDto officeDto : officeDtoList) {
				this.roToukouOfficeCdItems.add(new FormListDto(officeDto.getOfName(),officeDto.getOfficeCd().toString()));
				this.koukaiOfficeCdItems.add(new FormListDto(officeDto.getOfName(),officeDto.getOfficeCd().toString()));

				koukaiOfficeCdList.add(officeDto.getOfficeCd());
			}

			//公開店舗のデフォルトは所属店舗全て
			if (iniFlg) {
				this.koukaiOfficeCd = (Integer[])koukaiOfficeCdList.toArray(new Integer[0]);
			}
		}

		//カテゴリリストの取得
		this.categoryCdItems = this.hmma090M7Logic.getCategoryMstDtoList(this.hansokuUserDto.getCompanyCd());

        //投稿スタッフIDリスト
		if (this.roToukouOfficeCd == null) {
			if (this.roToukouOfficeCdItems != null && this.roToukouOfficeCdItems.size() > 0) {
				this.roToukouOfficeCd = Integer.parseInt(this.roToukouOfficeCdItems.get(0).getValue());
			}
		}
		if (this.roToukouOfficeCd != null) {
            this.roToukouUserIdItems = this.hmma090M7Logic.getHansokuUserDtoList(this.hansokuUserDto.getCompanyCd(), this.roToukouOfficeCd);
		}


		//編集 or コピー
		if (iniFlg && this.reservationOshiraseId != null && !GrStr.isBlank(this.opeKbn)) {

        	//お知らせの取得
        	this.getOshirase();
		}

		//公開顧客数
		this.kokyakuCnt = this.hmma090M7Logic.getKokyakuCnt(this.request.getRequestedSessionId());

    	//LM設定の権限
    	this.hmma090M7Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

		return null;
	}

	/**
	 * @return
	 * @throws IOException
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
			this.attachFileHtmlImgFlg = true;
		} else {
			this.attachFileHtmlImgFlg = false;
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
	 * 投稿店舗に所属するスタッフのリスト
	 *
	 * @return
	 */
	public Class<?> doRoToukouUserIdList() {

		if (this.roToukouOfficeCd != null) {
            this.roToukouUserIdItems = this.hmma090M7Logic.getHansokuUserDtoList(this.hansokuUserDto.getCompanyCd(), this.roToukouOfficeCd);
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

			UpLoadFileDto upLoadFileDto = this.hmma090M7Logic.uploadHtmlImage(this.htmlImageFile, this.tempDir, this.hansokuUserDto);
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

			this.roEyeCatchingImgUrl =  this.hmma090M7Logic.uploadEyecatchImage(this.roEyeCatchingImgFile, this.tempDir, this.hansokuUserDto);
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

		this.hmma090M7Logic.deleteEyecatchImage(this.tempDir, this.hansokuUserDto);

		this.roEyeCatchingImgUrl = null;

		return null;
	}

	/**
	 * 確認画面へ
	 *
	 * @return
	 */
	public Class<?> doHmma090M8() throws Exception {

		//公開日指定
		if ("3".equals(this.roKoukaiKbn)) {
			//日時必須
			if (this.releaseday == null || this.releaseday_h == null || this.releaseday_m == null) {
				throw new SRuntimeException("Eapp1973");
			}
		}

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

		return Hmma090M8Page.class;

	}

	/**
	 * お知らせの取得
	 * @throws IOException
	 */
	private void getOshirase() throws IOException {

        //お知らせ取得
        ReservationOshiraseDto reservationOshiraseDto = this.hmma090M7Logic.getReservationOshiraseDto(this.getHansokuUserDto().getCompanyCd(), this.reservationOshiraseId);
        if (reservationOshiraseDto != null) {

            //タイトル
            this.roTitle = reservationOshiraseDto.getRoTitle();
            //本文（本文に含まれる画像リンクは絶対URL）
            this.TinyMCE = reservationOshiraseDto.getRoText();
            //公開日区分 1:[非公開]、2:[今すぐ公開]、3:[公開日指定]
            this.roKoukaiKbn = reservationOshiraseDto.getRoKoukaiKbn();
            //公開日時
            if ("3".equals(this.roKoukaiKbn)) {
                this.releaseday = reservationOshiraseDto.getRoKoukaiDate();
                this.releaseday_h = Integer.parseInt(GrDate.timestampToStr(reservationOshiraseDto.getRoKoukaiDate(), "HH"));
                this.releaseday_m = Integer.parseInt(GrDate.timestampToStr(reservationOshiraseDto.getRoKoukaiDate(), "mm"));
            }

            //投稿店舗コード
            this.roToukouOfficeCd = reservationOshiraseDto.getRoToukouOfficeCd();

            //投稿スタッフID
            this.roToukouUserId = reservationOshiraseDto.getRoToukouUserId();

            //アイキャッチ画像 絶対URL
            this.roEyeCatchingImgUrl = reservationOshiraseDto.getRoEyeCatchingImgUrl();

            //公開範囲区分
            this.roRangeKbn = reservationOshiraseDto.getRoRangeKbn();

        }

        //公開店舗の取得
        List<ReservationOshiraseOfficeDto> officeDtoList = this.hmma090M7Logic.getOfficeDtoList(this.getHansokuUserDto().getCompanyCd(), this.reservationOshiraseId);
        if (officeDtoList != null) {
        	List<Integer> list = new ArrayList<Integer>();
        	for (ReservationOshiraseOfficeDto dto : officeDtoList) {
        		list.add(dto.getOfficeCd());
        	}
        	this.koukaiOfficeCd = (Integer[])list.toArray(new Integer[0]);
        }

    	//公開顧客をテンポラリへ移動
    	this.hmma090M7Logic.moveToTemp(this.getHansokuUserDto().getCompanyCd(), this.reservationOshiraseId,
    			this.request.getRequestedSessionId(), this.getHansokuUserDto().getHaUserId());

        //カテゴリの取得
        List<ReservationOshiraseCategoryDto> categoryDtoList = this.hmma090M7Logic.getCategoryDtoList(this.getHansokuUserDto().getCompanyCd(), this.reservationOshiraseId);
        if (categoryDtoList != null) {
        	List<Integer> list = new ArrayList<Integer>();
        	for (ReservationOshiraseCategoryDto dto : categoryDtoList) {
        		list.add(dto.getReservationOshiraseCategoryCd());
        	}
        	this.categoryCd = (Integer[])list.toArray(new Integer[0]);
        }

        //画像をテンポラリフォルダへ移動し、画像srcをテンポラリフォルダに変更
        if (this.hmma090M7Logic.isExistsImage(this.getHansokuUserDto().getCompanyCd(), this.reservationOshiraseId)) {

			this.tempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();

        	//画像をテンポラリへ移動
        	this.hmma090M7Logic.imageToTemp(this.getHansokuUserDto().getCompanyCd(), this.reservationOshiraseId, this.tempDir);

        	if (reservationOshiraseDto != null) {
            	this.TinyMCE = this.hmma090M7Logic.toTempPath(this.reservationOshiraseId, this.tempDir, reservationOshiraseDto.getRoText());
            	this.roEyeCatchingImgUrl = this.hmma090M7Logic.toTempPath(this.reservationOshiraseId, this.tempDir, reservationOshiraseDto.getRoEyeCatchingImgUrl());
        	}

        	//html画像リスト
        	this.htmlImageFileItems = this.hmma090M7Logic.getTempHtmlImageFileDtoList(this.getHansokuUserDto().getCompanyCd(), this.tempDir);
        }
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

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
		return "setRichTextSubmit('includeChildBody:hmma090M7Form:htmlImageFileItems:"+this.htmlImageFileIndex+":doHtmlImageDelete');";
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
	 * 顧客選択
	 * @return
	 */
	public Class<?> doHmma090M9() {

		return Hmma090M9Page.class;
	}

	/**
	 * 新規カテゴリ作成
	 * @return
	 */
	public Class<?> doHmma090Mabc() {

		this.categorySourcePage = "Hmma090M7";
		return Hmma090M11Page.class;
	}

	/**
	 * 戻る
	 * @return
	 * @throws IOException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="reservationOshiraseId")
	public Class<?> doBack() throws IOException {

		//テンポラリ公開顧客の削除
    	this.hmma090M7Logic.delTmpIndividualBySessionId(this.request.getRequestedSessionId());
    	//テンポラリ画像の削除
    	this.hmma090M7Logic.delTempImage(this.hansokuUserDto.getCompanyCd(), this.tempDir);

		//編集 or コピー
		if (this.reservationOshiraseId != null && !GrStr.isBlank(this.opeKbn)) {

			return Hmma090M12Page.class;
		} else {
			return Hmma090M6Page.class;
		}
	}

	/**
	 * 編集
	 * @return
	 *
	 */
	public boolean isEdit() {

		if (this.reservationOshiraseId != null && !GrStr.isBlank(this.opeKbn) && "1".equals(this.opeKbn)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * コピーして新規作成
	 *
	 * @return
	 */
	public boolean isCopy() {

		if (this.reservationOshiraseId != null && !GrStr.isBlank(this.opeKbn) && "2".equals(this.opeKbn)) {
			return true;
		} else {
			return false;
		}
	}

/*----------------------------------------------*/
/* ダイナミックバリデータ								*/
/*----------------------------------------------*/

	/**
	 * 公開店舗コードバリデータ
	 * @return
	 */
	public Validator getKoukaiOfficeCdValidator(){
		ValidatorChain validatorChain = new ValidatorChain();
		//公開範囲区分が（店舗:1）の場合だけ必須。
		TRequiredValidator required = new TRequiredValidator(){
			@Override
			public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException {
				//公開範囲区分の値を取り出す
				UIInput roRangeKbnUii = (UIInput)component.findComponent("roRangeKbn");
				String roRangeKbn = null;
				if(roRangeKbnUii != null && roRangeKbnUii.getSubmittedValue() != null){
					roRangeKbn = roRangeKbnUii.getSubmittedValue().toString();
				}
				//公開範囲区分が"1"のときだけバリデーションを行う
				if("1".equals(roRangeKbn)){
					super.validate(context, component, value);
				}
			}
		};
		required.setTarget("doHmma090M8");
		validatorChain.add(required);
		return validatorChain;
	}

}

