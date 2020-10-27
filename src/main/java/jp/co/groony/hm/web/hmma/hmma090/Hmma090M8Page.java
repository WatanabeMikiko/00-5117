/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrStr;

/**
 * LiveMembers設定
 * お知らせ作成 確認
 *
 * @author ikemoto
 *
 */
public class Hmma090M8Page extends Hmma090Page {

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
     * 公開日区分 1:[非公開]、2:[今すぐ公開]、3:[公開日指定]
     */
	@SubapplicationScope
    public String roKoukaiKbn;

    /**
     * 公開指定日時
     */
	@DateTimeConverter(pattern = "yyyy年MM月dd日")
	@SubapplicationScope
    public Timestamp releaseday;
	@NumberConverter(pattern = "00")
	@SubapplicationScope
    public Integer releaseday_h;
	@NumberConverter(pattern = "00")
	@SubapplicationScope
    public Integer releaseday_m;

	/**
	 * 公開範囲区分（店舗:1、顧客:2）
	 */
	@SubapplicationScope
	public String roRangeKbn;

    /**
     * 公開店舗コード
     * 複数選択
     */
	@SubapplicationScope
    public Integer[] koukaiOfficeCd;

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
	@PageScope
	public int htmlImageFileIndex;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 公開店舗名
	 */
	@PageScope
	public List<String> koukaiOfficeNameItems;
	@PageScope
	public int koukaiOfficeNameIndex;
	@PageScope
	public String koukaiOfficeName;

	/**
	 * 公開顧客数
	 */
	@PageScope
	public Integer kokyakuCnt;

	/**
	 * 投稿店舗名
	 */
	@PageScope
	public String roToukouOfficeName;

    /**
     * 投稿スタッフ名
     */
	@PageScope
    public String roToukouUserName;

    /**
     * 投稿スタッフ性別
     */
	@PageScope
    public String roToukouUserSex;

	/**
	 * カテゴリ名
	 */
	@PageScope
	public List<String> categoryNameItems;
	@PageScope
	public int categoryNameIndex;
	@PageScope
	public String categoryName;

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


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090M8Logic hmma090M8Logic;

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

    	//公開店舗名
    	this.koukaiOfficeNameItems = this.hmma090M8Logic.getOfficeNameList(this.getHansokuUserDto().getCompanyCd(), this.koukaiOfficeCd);

		//公開顧客数
		this.kokyakuCnt = this.hmma090M8Logic.getKokyakuCnt(this.request.getRequestedSessionId());

    	//投稿店舗名
    	OfficeDto roToukouOfficeDto = this.hmma090M8Logic.getOfficeDto(this.getHansokuUserDto().getCompanyCd(), this.roToukouOfficeCd);
    	if (roToukouOfficeDto != null) {
    		this.roToukouOfficeName = roToukouOfficeDto.getOfName();
    	}

    	//投稿スタッフ
    	HansokuUserDto roToukouUserDto = this.hmma090M8Logic.getHansokuUserDto(this.getHansokuUserDto().getCompanyCd(), this.roToukouUserId);
    	if (roToukouUserDto != null) {
    		this.roToukouUserName = roToukouUserDto.getHaUserName();
    		this.roToukouUserSex = roToukouUserDto.getHaUserSex();
    	}

    	//カテゴリ名
    	this.categoryNameItems = this.hmma090M8Logic.getCategoryNameList(this.getHansokuUserDto().getCompanyCd(), this.categoryCd);

    	//LM設定の権限
    	this.hmma090M8Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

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

		//アイキャッチアップロード画像有無
		if (!GrStr.isBlank(this.roEyeCatchingImgUrl)) {
			this.attachFileEyecatchImgFlg = true;
		} else {
			this.attachFileEyecatchImgFlg = false;
		}

		return null;
	}


	/**
	 * 完了
	 *
	 * @return
	 */
	public Class<?> doFinishSave() throws IOException {

		this.hmma090M8Logic.save(this);

		return Hmma090M6Page.class;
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
	 * アップロードアイキャッチ画像
	 *
	 * @return
	 */
	public String geteyecatchUploadImageSrc() {
		return this.roEyeCatchingImgUrl;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doHmma090M7() {

		return Hmma090M7Page.class;
	}

	/**
	 * 顧客リスト参照
	 * @return
	 */
	public Class<?> doHmma090M10() {

		return Hmma090M10Page.class;
	}

	/**
	 * 公開日区分 1:[非公開]
	 * @return
	 */
	public boolean isroKoukaiKbn1() {
		return "1".equals(roKoukaiKbn);
	}
	/**
	 * 公開日区分 2:[今すぐ公開]
	 * @return
	 */
	public boolean isroKoukaiKbn2() {
		return "2".equals(roKoukaiKbn);
	}
	/**
	 * 公開日区分 3:[公開日指定]
	 * @return
	 */
	public boolean isroKoukaiKbn3() {
		return "3".equals(roKoukaiKbn);
	}

	/**
	 * 公開店舗リスト最終行
	 * @return
	 */
	public boolean isLastIndex_KoukaiOfficeNameItems() {
		if (this.koukaiOfficeNameItems != null && this.koukaiOfficeNameItems.size()-1 == this.koukaiOfficeNameIndex) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 選択顧客無し
	 *
	 * @return
	 */
	public boolean isZeroKokyakuCnt() {

		if (this.kokyakuCnt == null || this.kokyakuCnt == 0 ) {
			return true;
		} else {
			return false;
		}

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

	/**
	 * 公開範囲区分が店舗
	 * @return
	 */
	public boolean isRoRangeKbnOffice() {
		return "1".equals(this.roRangeKbn);
	}

}