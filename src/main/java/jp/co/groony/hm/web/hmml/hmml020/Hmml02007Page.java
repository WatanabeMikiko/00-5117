package jp.co.groony.hm.web.hmml.hmml020;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationOshiraseCategoryDto;
import jp.co.groony.hm.dto.ReservationOshiraseDto;
import jp.co.groony.hm.dto.StepOshiraseCategoryDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml030.Hmml03090Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * LiveMembersアプリ お知らせ詳細
 *
 * @author ikemoto
 */
public class Hmml02007Page extends HmmlPage{

	/*----------------------------------------------*/
	/* 画面入力パラメータ */
	/*----------------------------------------------*/
	/**
	 * 選択お知らせID
	 */
	@SubapplicationScope
	public Integer reservationOshiraseId;

	/**
	 * ステップメール番号
	 */
	@SubapplicationScope
	public Integer stmgNo;
	/**
	 * 配信日時
	 */
	@SubapplicationScope
	public Timestamp stmgSendDatetime;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * NWEアイコンフラグ
	 */
	@PageScope
	public boolean mainNewIconFlg;

	/**
	 * 公開日時
	 */
	@TimestampConverter(pattern = "yyyy年M月d日 HH:mm")
	@PageScope
	public Timestamp mainRoKoukaiDate;

	/**
	 * 投稿者
	 */
	@PageScope
	public String mainRoToukouUserName;

	/**
	 * カテゴリ名
	 */
	@PageScope
	public String mainCategoryName;

	/**
	 * タイトル
	 */
	@PageScope
	public String mainRoTitle;

	/**
	 * 本文
	 */
	@PageScope
	public String mainRoText;

	/**
	 * お知らせ一覧
	 */
	@PageScope
	public List<ReservationOshiraseDto> oshiraseDtoItems;
	@PageScope
	public int oshiraseDtoIndex;

	@PageScope
	public int oshiraseNewCnt;


	/**
	 * タイトル（一覧）
	 */
	@PageScope
    public String roTitle;

    /**
     * 本文（本文に含まれる画像リンクは絶対URL）（一覧）
     */
	@PageScope
    public String roText;

    /**
     * 公開指定日時（一覧）
     */
	@TimestampConverter(pattern = "yyyy年M月d日")
    public Timestamp roKoukaiDate;

    /**
     * 投稿スタッフ名（一覧）
     */
	@PageScope
    public String roToukouUserName;

    /**
     * アイキャッチ画像 絶対URL（一覧）
     */
	@PageScope
    public String roEyeCatchingImgUrl;


/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 遷移元 Class (戻り先画面)
	 */
	@SubapplicationScope
	public Class<? extends HmmlPage> hmml02007PreviousPageClass;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml02007Logic hmml02007Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<?> initialize() {

		if(this.appPageRestoreData != null) {
			this.hmml02007Logic.restorePage(Hmml02007Page.class, this, this.appPageRestoreData);
			this.appPageRestoreData = null;
		}

		if(this.hmml02007PreviousPageClass == null) {
			if(null != this.previousViewId){
				if(0 < this.previousViewId.indexOf("hmml02007")){
					//遷移元がお知らせ詳細の場合、戻り先設定済みであれば更新せず、未設定の場合ホームへ（マルチログイン対応後は店舗トップ）
					if(this.hmml02007PreviousPageClass == null){
						if(this.isLmappMultiLogin()) {
							this.hmml02007PreviousPageClass = Hmml02004Page.class;
						}else {
							this.hmml02007PreviousPageClass = Hmml02003Page.class;
						}
					}
				}else if(0 < this.previousViewId.indexOf("hmml02004")){
					//遷移元が店舗トップの場合、店舗トップへ
					this.hmml02007PreviousPageClass = Hmml02004Page.class;
				}else if(0 < this.previousViewId.indexOf("hmml02002")){
					//遷移元がスタートページの場合、ホームへ
					this.hmml02007PreviousPageClass = Hmml02003Page.class;
				}else if(0 < this.previousViewId.indexOf("hmml02012")){
					//遷移元がスタートページ（マルチログイン対応後）の場合、ホームへ戻るが、直接戻れないのでここではエラーページを入れておく
					this.hmml02007PreviousPageClass = Hmml02000Page.class;
				}else{
					//特定画面以外の戻り先はお知らせ一覧へ
					this.hmml02007PreviousPageClass = Hmml02006Page.class;
				}
			}else{
				//遷移元が無い場合はお知らせ一覧へ
				this.hmml02007PreviousPageClass = Hmml02006Page.class;
			}
		}

    	//お知らせ取得
    	ReservationOshiraseDto reservationOshiraseDto = this.hmml02007Logic.getOshiraseDto(this.sCompanyCd, this.reservationOshiraseId, this.stmgNo, this.stmgSendDatetime, this.sKokyakuCd);

    	//NWEアイコンフラグ
		if (reservationOshiraseDto.getRoKoukaiDate() == null) {
			this.mainNewIconFlg = false;
		} else {

    		//投稿日が1週間以内
    		int def = GrDate.differenceDays(GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "SECOND"), reservationOshiraseDto.getRoKoukaiDate());
    		if (def <= 7) {
    			this.mainNewIconFlg = true;
    		} else {
    			this.mainNewIconFlg = false;
    		}
		}

    	//公開日時
    	this.mainRoKoukaiDate = reservationOshiraseDto.getRoKoukaiDate();

    	//投稿者
    	this.mainRoToukouUserName = reservationOshiraseDto.getRoToukouUserName();

    	//タイトル
    	this.mainRoTitle = reservationOshiraseDto.getRoTitle();

    	//本文
    	this.mainRoText = reservationOshiraseDto.getRoText();

    	//カテゴリ名
    	this.mainCategoryName = "";
    	//カテゴリ取得
    	if(this.reservationOshiraseId != null) {
        	List<ReservationOshiraseCategoryDto> reservationOshiraseCategoryDtoList = this.hmml02007Logic.getOshiraseCategoryDtoList(sCompanyCd, this.reservationOshiraseId);
    		if (reservationOshiraseCategoryDtoList != null) {
        		int idx = 0;
        		for (ReservationOshiraseCategoryDto dto : reservationOshiraseCategoryDtoList) {
        			this.mainCategoryName += dto.getRocCategoryName();

        			if (reservationOshiraseCategoryDtoList.size()-1 != idx) {
        				this.mainCategoryName += "<span class='slash'>/</span>";
        			}
        			idx++;
        		}
    		}
    	}else if(this.stmgNo != null) {
    		List<StepOshiraseCategoryDto> stepOshiraseCategoryDtoList = this.hmml02007Logic.getStepOshiraseCategoryDtoList(sCompanyCd, this.stmgNo);
    		if (stepOshiraseCategoryDtoList != null) {
        		int idx = 0;
        		for (StepOshiraseCategoryDto dto : stepOshiraseCategoryDtoList) {
        			this.mainCategoryName += dto.getRocCategoryName();

        			if (stepOshiraseCategoryDtoList.size()-1 != idx) {
        				this.mainCategoryName += "<span class='slash'>/</span>";
        			}
        			idx++;
        		}
    		}
    	}


		//お知らせ 新着5件
		this.oshiraseDtoItems = this.hmml02007Logic.getOshiraseDtoList(this.sCompanyCd, this.sOfficeCd, this.sKokyakuCd, this.reservationOshiraseId);
		if (this.oshiraseDtoItems != null) {
			this.oshiraseNewCnt = this.oshiraseDtoItems.size();
		}

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {

		//必要項目の設定等を行う
		boolean officeFlag = this.sOfficeCd != null;

		//マルチログイン対応後は店舗が必須
		if(this.isLmappMultiLogin()){
			officeFlag = true;
		}

		this.lmappSetSessionStatus(officeFlag, hmml02007Logic);

		//マルチログイン対応後はログアウト状態を許さない
		if(this.isLmappMultiLogin() && (this.logoutStatus == null || this.logoutStatus)){
			return Hmml02000Page.class;
		}

		return null;
	}

	/**
	 * 戻る
	 *
	 * @return
	 */
	public Class<? extends HmmlPage> doBackPage() {
		Class<? extends HmmlPage> ret = this.hmml02007PreviousPageClass;
		this.hmml02007PreviousPageClass = null;
		return ret;
	}

	/**
	 * 詳細画面遷移
	 *
	 * @return
	 */

	public Class<? extends HmmlPage> doHmml02007() {

		this.reservationOshiraseId = this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getReservationOshiraseId();
		this.stmgNo = this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getStmgNo();
		if(this.stmgNo != null) {
			this.stmgSendDatetime = this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getRoKoukaiDate();
		}

		return Hmml02007Page.class;
	}

	/**
	 * ログイン
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml03090() {
		this.appPageBackupData = this.hmml02007Logic.backupPage(Hmml02007Page.class, this);
		return Hmml03090Page.class;
	}

	/**
	 * 「詳細へ」のJavaScript取得
	 *
	 * @return JavaScript文字列
	 */
	public String getdoHmml02007LinkOnclick() {
		return "linkSubmit('includeChildBody:hmml02007Form:oshiraseDtoItems:" + this.oshiraseDtoIndex + ":doHmml02007');";
	}

	/**
	 * HMMLアプリ用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout() {
		return HmConst.HMML_APP_LAYOUT_HTML;
	}

	/**
	 * アイキャッチ画像 有無
	 *
	 * @return
	 */
	public boolean isExistsRoEyeCatchingImgUrl() {
		return !GrStr.isBlank(this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getRoEyeCatchingImgUrl());
	}

	/**
	 * アイキャッチ画像
	 *
	 * @return
	 */
	public String getroEyeCatchingImgUrlSrc() {
		return this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getRoEyeCatchingImgUrl();
	}

	/**
	 * NEWアイコン
	 *
	 * @return
	 */
	public boolean isNewIcon() {

		if (this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getRoKoukaiDate() == null) {
			return false;
		}

		//投稿日が1週間以内
		int def = GrDate.differenceDays(GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "SECOND"), this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getRoKoukaiDate());
		if (def <= 7) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * カテゴリ名
	 *
	 * @return
	 */
	public String getcategoryName() {

		ReservationOshiraseDto reservationOshiraseDto = this.oshiraseDtoItems.get(this.oshiraseDtoIndex);

		String ret = "";

		//売上明細取得
		if(reservationOshiraseDto.getReservationOshiraseId() != null) {
			List<ReservationOshiraseCategoryDto> dtoList = this.hmml02007Logic.getOshiraseCategoryDtoList(
					reservationOshiraseDto.getCompanyCd(), reservationOshiraseDto.getReservationOshiraseId());
			if (dtoList != null) {
				int idx = 0;
				for (ReservationOshiraseCategoryDto dto : dtoList) {
					ret += dto.getRocCategoryName();

					if (dtoList.size()-1 != idx) {
						ret += "<span class='slash'>/</span>";
					}
					idx++;
				}
			}
		}else if(reservationOshiraseDto.getStmgNo() != null) {
			List<StepOshiraseCategoryDto> dtoList = this.hmml02007Logic.getStepOshiraseCategoryDtoList(
					reservationOshiraseDto.getCompanyCd(), reservationOshiraseDto.getStmgNo());
			if (dtoList != null) {
				int idx = 0;
				for (StepOshiraseCategoryDto dto : dtoList) {
					ret += dto.getRocCategoryName();

					if (dtoList.size()-1 != idx) {
						ret += "<span class='slash'>/</span>";
					}
					idx++;
				}
			}
		}

		return ret;
	}

	/**
	 * 投稿者有無
	 * @return
	 */
	public boolean isToukouUserFlg() {

		if (this.mainRoToukouUserName != null) {
			return true;
		} else {
			return false;
		}
	}
	/**
	 * ほかに表示する新着のお知らせがない場合
	 * @return
	 */
	public boolean isNewInfoCnt() {

		if (this.oshiraseNewCnt != 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * HTMLタグ除去
	 *
	 * @return
	 */
	public String getReplaceRoText() {
		String s = this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getRoText();
		return s.replaceAll("<.+?>", "");
	}

	/**
	 * 戻り先がホーム画面か？（マルチログイン対応後）
	 * @return
	 */
	public boolean isPreviousHome() {
		return this.isLmappMultiLogin() && Hmml02000Page.class.equals(this.hmml02007PreviousPageClass);
	}

}