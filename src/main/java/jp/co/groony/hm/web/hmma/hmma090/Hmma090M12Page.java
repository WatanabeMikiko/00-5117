/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationOshiraseCategoryDto;
import jp.co.groony.hm.dto.ReservationOshiraseDto;
import jp.co.groony.hm.dto.ReservationOshiraseOfficeDto;
import jp.co.groony.util.GrStr;

/**
 * LiveMembers設定
 * お知らせ内容
 *
 * @author ikemoto
 *
 */
public class Hmma090M12Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

	/**
	 * お知らせID
	 */
	@SubapplicationScope
	public Integer reservationOshiraseId;


/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * タイトル
	 */
	@PageScope
    public String roTitle;

    /**
     * 本文（本文に含まれる画像リンクは絶対URL）
     */
	@SubapplicationScope
    public String roText;

    /**
     * 公開日区分 1:[非公開]、2:[今すぐ公開]、3:[公開日指定]
     */
	@PageScope
    public String roKoukaiKbn;

	/**
	 * 公開日時
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy年MM月dd日 HH:mm")
	public Timestamp roKoukaiDate;

	/**
	 * 公開範囲区分（店舗:1、顧客:2）
	 */
	@PageScope
	public String roRangeKbn;

	/**
	 * 公開店舗名
	 */
	@PageScope
	public List<ReservationOshiraseOfficeDto> koukaiOfficeNameItems;
	@PageScope
	public int koukaiOfficeNameIndex;
	@PageScope
	public String ofName;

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
	public List<ReservationOshiraseCategoryDto> categoryNameItems;
	@PageScope
	public int categoryNameIndex;
	@PageScope
	public String rocCategoryName;

    /**
     * アイキャッチ画像 絶対URL
     */
	@PageScope
    public String roEyeCatchingImgUrl;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 操作区分 1:編集、2:コピー
	 */
	@SubapplicationScope
	public String opeKbn;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * アイキャッチアップロード画像有無
	 */
	@PageScope
	public boolean attachFileEyecatchImgFlg = false;

	/**
	 * 編集権限有無
	 */
	@PageScope
	public boolean lMServiceFuncEdit;

	/**
	 * 削除権限
	 */
	@PageScope
	public boolean deleteable;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090M12Logic hmma090M12Logic;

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

        //お知らせ取得
        ReservationOshiraseDto reservationOshiraseDto = this.hmma090M12Logic.getReservationOshiraseDto(this.getHansokuUserDto().getCompanyCd(), this.reservationOshiraseId);
        if (reservationOshiraseDto != null) {

            //タイトル
            this.roTitle = reservationOshiraseDto.getRoTitle();
            //本文（本文に含まれる画像リンクは絶対URL）
            this.roText = reservationOshiraseDto.getRoText();
            //公開日区分 1:[非公開]、2:[今すぐ公開]、3:[公開日指定]
            this.roKoukaiKbn = reservationOshiraseDto.getRoKoukaiKbn();
            //公開日時
            this.roKoukaiDate = reservationOshiraseDto.getRoKoukaiDate();

            //投稿店舗名
            this.roToukouOfficeName = reservationOshiraseDto.getRoToukouOfficeName();

            //投稿スタッフ名
            this.roToukouUserName = reservationOshiraseDto.getRoToukouUserName();

            //投稿スタッフ性別
            this.roToukouUserSex = reservationOshiraseDto.getHaUserSex();

            //アイキャッチ画像 絶対URL
            this.roEyeCatchingImgUrl = reservationOshiraseDto.getRoEyeCatchingImgUrl();

            this.roRangeKbn = reservationOshiraseDto.getRoRangeKbn();

            //削除権限
            this.deleteable = this.hmma090M12Logic.isDeleteable(this.getHansokuUserDto().getCompanyCd(), this.reservationOshiraseId, reservationOshiraseDto.getRoToukouOfficeCd(), this.getHansokuUserDto().getHaUserId());

        }

        //公開顧客数
        this.kokyakuCnt = this.hmma090M12Logic.getKokyakuCnt(this.getHansokuUserDto().getCompanyCd(), this.reservationOshiraseId);

        //公開店舗名リストの取得
        this.koukaiOfficeNameItems = this.hmma090M12Logic.getOfficeDtoList(this.getHansokuUserDto().getCompanyCd(), this.reservationOshiraseId);

        //カテゴリ名リストの取得
        this.categoryNameItems = this.hmma090M12Logic.getCategoryDtoList(this.getHansokuUserDto().getCompanyCd(), this.reservationOshiraseId);

    	//LM設定の権限
    	this.hmma090M12Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	//編集権限有無
    	this.lMServiceFuncEdit = this.hmma090M12Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
    			"29", "10");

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
	 * 編集
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="reservationOshiraseId, opeKbn")
	public Class<?> doEdit() {

    	//操作区分 1:編集
    	this.opeKbn = "1";
		return Hmma090M7Page.class;
	}

	/**
	 * お知らせ内容をコピーして新規作成
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="reservationOshiraseId, opeKbn")
	public Class<?> doCopy() {

    	//操作区分 2:コピー
    	this.opeKbn = "2";
		return Hmma090M7Page.class;
	}

	/**
	 * 削除
	 *
	 * @return
	 * @throws IOException
	 */
	public Class<?> doDel() throws IOException {

		this.hmma090M12Logic.del(this.getHansokuUserDto().getCompanyCd(), this.reservationOshiraseId);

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
	 * 公開範囲区分が店舗
	 * @return
	 */
	public boolean isRoRangeKbnOffice() {
		return "1".equals(this.roRangeKbn);
	}

}