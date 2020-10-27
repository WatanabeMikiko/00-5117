/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.IntegerConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;

/**
 *
 * LiveMembers設定
 * 金額、施術時間の表示
 *
 * @author ikemoto
 *
 */
public class Hmma090M5Page extends Hmma090Page  {

	/**
	 * 画面ロジック
	 */
	public transient Hmma090M5Logic hmma090M5Logic;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 会員ページ予約受付
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean kaiinPageReservationFlag;

	/**
	 * 金額表示
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean displayServicePriceFlg;

	/**
	 * 税込み
	 */
	@PageScope
	@Required(target="doUpdate")
	public String lmGoodsDispTaxKbn;

	/**
	 * 施術時間表示
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean displayServiceTimeFlg;

	/**
	 * 電話番号登録
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean requiredKokyakuTel;

	/**
	 * 同一顧客予約可能数
	 */
	@PageScope
	@Required(target="doUpdate")
	@RegularExpression(messageId="Eapp1935",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doUpdate")
	public Integer possibleCount;

	/**
	 * 予約受付時間
	 */
	@PageScope
	@Required(target="doUpdate")
	@LongRange(target="doUpdate", minimum = 0, maximum = 23)
	@IntegerConverter(target="doUpdate")
	public Integer psmReservationImpossibleOnTime;

	/**
	 * 予約キャンセル締切時間
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 9999, target="doUpdate")
	@IntegerConverter(target="doUpdate")
	public Integer cancelLimitTimeHour;

	/**
	 * 新規予約フォーム
	 * タグの制御でnewReservationFormFlg使ってるので名前を変えて
	 * newReservationFormFlgColにした
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean newReservationFormFlgCol;

	/**
	 * TOPログイン
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean topLoginFlg;

	/**
	 * 担当者自動振り分けフラグ（true：有効、false：無効）
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean autoStaffAssignFlg;

	/**
	 * 店舗インデックス
	 */
	@PageScope
	public int reservationTextManagementIndex;

	/**
	 * 予約管理アラート設定リスト
	 */
	@PageScope
	public List<ReservationTextManagementDto> reservationTextManagementItems;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 表示用店舗名
	 */
	@SubapplicationScope
	public String ofNameDisp;

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 会員ページ予約受付（一括反映）
	 */
	@PageScope
	public boolean ikkatuKaiinPageReservationFlag;

	/**
	 * 金額表示（一括反映）
	 */
	@PageScope
	public boolean ikkatuDisplayServicePriceFlg;

	/**
	 * 税込み（一括反映）
	 */
	@PageScope
	public String ikkatuLmGoodsDispTaxKbn;

	/**
	 * 施術時間表示（一括反映）
	 */
	@PageScope
	public boolean ikkatuDisplayServiceTimeFlg;

	/**
	 * 電話番号登録（一括反映）
	 */
	@PageScope
	public boolean ikkatuRequiredKokyakuTel;

	/**
	 * 同一顧客予約可能数（一括反映）
	 */
	@PageScope
	public Integer ikkatuPossibleCount;

	/**
	 * 予約受付時間（一括反映）
	 */
	@PageScope
	public Integer ikkatuPsmReservationImpossibleOnTime;

	/**
	 * 予約キャンセル締切時間（一括反映）
	 */
	@PageScope
	public Integer ikkatuCancelLimitTimeHour;

	/**
	 * 新規予約フォーム（一括反映）
	 */
	@PageScope
	public boolean ikkatuNewReservationFormFlg;

	/**
	 * TOPログイン（一括反映）
	 */
	@PageScope
	public boolean ikkatuTopLoginFlg;

	/**
	 * 担当者自動振り分け（一括反映）
	 */
	@PageScope
	public boolean ikkatuAutoStaffAssignFlg;

	/**
	 * メールに表示する店舗名（一括反映） 1:店舗名のみ、2:会社名 店舗名、3:会社名のみ
	 */
	@PageScope
	public List<FormListDto> ikkatuMailTenpoNameKbnItems;
	@PageScope
	@Required(target="doUpdate")
	public Integer ikkatuMailTenpoNameKbn;

	/**
	 * メールに表示する店舗名 1:店舗名のみ、2:会社名 店舗名、3:会社名のみ
	 */
	@PageScope
	public List<FormListDto> mailTenpoNameKbnItems;
	@PageScope
	@Required(target="doUpdate")
	public Integer mailTenpoNameKbn;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page090M5;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg090M5;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum090M5;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg090M5;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg090M5;

	/**
	 * 店舗グループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum090M5;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit090M5Items;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit090M5Index;

	/**
	 * 店舗グループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit090M5;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 編集権限有無
	 */
	@PageScope
	public boolean lMServiceFuncEdit;

	/**
	 * カスタマイズ ホットヨガ
	 */
	@PageScope
	public boolean hotyogaFlg;

	/**
	 * カスタマイズ OMG
	 */
	@PageScope
	public boolean omgFlg;

	/**
	 * リロードエッジ検証のため、リロードエッジのみ新規フォーム、TOPログインを表示
	 * リロードエッジ検証が終わったらこの処理を外す
	 */
	@PageScope
	public boolean reload_h_flg;

	/**
	 * 担当者自動振分設定フラグ
	 */
	@PageScope
	public boolean autoStaffAssignSettingFlg;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.search(false);

    	//会員ページ予約受付（一括反映）
    	this.ikkatuKaiinPageReservationFlag = false;

    	//金額表示（一括反映）
    	this.ikkatuDisplayServicePriceFlg = false;

    	//税込み（一括反映）
    	this.ikkatuLmGoodsDispTaxKbn = "0";

    	//施術時間表示（一括反映）
    	this.ikkatuDisplayServiceTimeFlg = false;

    	//電話番号登録（一括反映）
    	this.ikkatuRequiredKokyakuTel = false;

    	//同一顧客予約可能数（一括反映）
    	this.ikkatuPossibleCount = 0;

    	//予約受付時間（一括反映）
    	this.ikkatuPsmReservationImpossibleOnTime = 0;

    	//新規予約フォーム
    	this.ikkatuNewReservationFormFlg = false;

    	//TOPログイン
    	this.ikkatuTopLoginFlg = false;

    	//担当者自動振り分け
    	this.ikkatuAutoStaffAssignFlg = false;

    	//LM設定の権限
    	this.hmma090M5Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	//編集権限有無
    	this.lMServiceFuncEdit = this.hmma090M5Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
    			"29", "2");

    	//メールに表示する店舗名 1:店舗名のみ、2:会社名 店舗名、3:会社名のみ
    	this.ikkatuMailTenpoNameKbnItems = new ArrayList<FormListDto>();
    	this.ikkatuMailTenpoNameKbnItems.add(new FormListDto("店舗名のみ", "1"));
    	this.ikkatuMailTenpoNameKbnItems.add(new FormListDto("会社名 店舗名", "2"));
    	this.ikkatuMailTenpoNameKbnItems.add(new FormListDto("会社名のみ", "3"));
    	this.mailTenpoNameKbnItems = this.ikkatuMailTenpoNameKbnItems;


		//カスタマイズ ホットヨガ
		this.hotyogaFlg = this.isCustomizeHotyoga();

		//カスタマイズ OMG
		this.omgFlg = this.isCustomizeOMG();


		//リロードエッジ検証のため、リロードエッジのみ新規フォーム、TOPログインを表示
		//リロードエッジ検証が終わったらこの処理を外す
		if (HmConst.HM_CUSTOMIZE_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, "reloadh"))) {
			this.reload_h_flg = true;
		} else {
			this.reload_h_flg = false;
		}

		//担当者自動振分設定フラグ
		this.autoStaffAssignSettingFlg
				= HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA090_AUTO_STAFF_ASSIGN_SETTING));

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		return null;

	}

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 *
	 * @param initPageFlg
	 */
	public void search(final boolean initPageFlg) {

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit090M5Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 表示データ件数取得
		this.allDataCnt = this.hmma090M5Logic.getOfficeCnt(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo());

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//料金、施術時間表示設定リストの取得
		this.reservationTextManagementItems = this.hmma090M5Logic.getReservationTextManagementDtoList(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo(),
				this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit090M5Items.get( this.pageLimit090M5Index );

		this.pageLimit090M5 = formListDto.getValue();

		//再検索
		this.search(true);

		return null;
	}


	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma090M5Page.class;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page090M5 == null ? 0 : this.page090M5;
		this.clkPrevFlg = this.clkPrevFlg090M5 == null ? false : this.clkPrevFlg090M5;
		this.clkNextFlg = this.clkNextFlg090M5 == null ? false : this.clkNextFlg090M5;
		this.clkLastFlg = this.clkLastFlg090M5 == null ? false : this.clkLastFlg090M5;
		this.lastPageNum = this.lastPageNum090M5 == null ? 0 : this.lastPageNum090M5;

		this.page090M5 = null;
		this.clkPrevFlg090M5 = null;
		this.clkNextFlg090M5 = null;
		this.clkLastFlg090M5 = null;
		this.lastPageNum090M5 = null;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * 更新
	 * @return
	 */
	public String doUpdate() throws IOException {

		//更新処理
		hmma090M5Logic.update(this.reservationTextManagementItems, this.hansokuUserDto.getHaUserId());

		FacesMessageUtil.addInfoMessage("Iapp000e");

		return null;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * 色変え
	 */
	public String getReservationTextManagementRowStyleClass(){

		String ret = "";

		//奇数行
		if((this.reservationTextManagementIndex) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090M5','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('090M5','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}


	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit090M5Items.get( this.pageLimit090M5Index );

		if( null == this.pageLimit090M5 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit090M5 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 一括 税区分
	 * 金額が非表示の場合に編集不可
	 * Disabledにすると値が取れないため、hiddenで持つ
	 * @return
	 */
	public String getikkatuLmGoodsDispTaxKbn_ope() {

		return this.ikkatuLmGoodsDispTaxKbn;
	}
	public void setikkatuLmGoodsDispTaxKbn_ope(String ikkatuLmGoodsDispTaxKbn_ope) {
	}

	/**
	 * 税区分
	 * 金額が非表示の場合に編集不可
	 * Disabledにすると値が取れないため、hiddenで持つ
	 * @return
	 */
	public String getlmGoodsDispTaxKbn_ope() {

		return this.reservationTextManagementItems.get(this.reservationTextManagementIndex).getLmGoodsDispTaxKbn();
	}
	public void setlmGoodsDispTaxKbn_ope(String lmGoodsDispTaxKbn_ope) {
	}

	/**
	 * 税区分
	 * 税込の可否（項目名）
	 * @return
	 */
	public String getlmGoodsDispTaxKbn1_opeTitleClass() {
		return this.getlmGoodsDispTaxKbn_opeTitleClass();
	}
	private String getlmGoodsDispTaxKbn_opeTitleClass() {
		if (this.isdisplayServicePriceFlg()) {
			return "ml2";
		} else {
			return "ml2 disabled";
		}
	}

	/**
	 * 税区分
	 * 税込の可否（radio disabled）
	 * @return
	 */
	public boolean getlmGoodsDispTaxKbn1_opeDisabled() {
		return this.getlmGoodsDispTaxKbn_opeDisabled();
	}
	private boolean getlmGoodsDispTaxKbn_opeDisabled() {
		if (this.isdisplayServicePriceFlg()) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 税区分
	 * 税抜の可否（項目名）
	 * @return
	 */
	public String getlmGoodsDispTaxKbn2_opeTitleClass() {
		return this.getlmGoodsDispTaxKbn_opeTitleClass();
	}

	/**
	 * 税区分
	 * ／の可否（項目名）
	 * @return
	 */
	public String getlmGoodsDispTaxKbn_sl_opeTitleClass() {
		return this.getlmGoodsDispTaxKbn_opeTitleClass();
	}

	/**
	 * 税区分
	 * 税抜の可否（radio disabled）
	 * @return
	 */
	public boolean getlmGoodsDispTaxKbn2_opeDisabled() {
		return this.getlmGoodsDispTaxKbn_opeDisabled();
	}

	/**
	 * 金額の表示可否
	 * @return
	 */
	private boolean isdisplayServicePriceFlg() {
		return this.reservationTextManagementItems.get(this.reservationTextManagementIndex).isDisplayServicePriceFlg();
	}

	/**
	 * 税区分
	 * 税込のname
	 * @return
	 */
	public String getlmGoodsDispTaxKbn1_opeTitleName() {
		return this.getlmGoodsDispTaxKbn_opeTitleName();
	}
	/**
	 * 税区分
	 * 税抜のname
	 * @return
	 */
	public String getlmGoodsDispTaxKbn2_opeTitleName() {
		return this.getlmGoodsDispTaxKbn_opeTitleName();
	}
	/**
	 * 税区分
	 * ／のname
	 * @return
	 */
	public String getlmGoodsDispTaxKbn_sl_opeTitleName() {
		return this.getlmGoodsDispTaxKbn_opeTitleName();
	}
	private String getlmGoodsDispTaxKbn_opeTitleName() {
		return "includeChildBody:hmma090M5Form:reservationTextManagementItems:" + this.reservationTextManagementIndex + ":lmGoodsDispTaxKbnTitle_ope";
	}

	/*----------------------------------------------*/
	/* ページ遷移									*/
	/*----------------------------------------------*/

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090M5Form:pageLimit090M5Items:" + this.pageLimit090M5Index + ":doSelectPageLimit');";
	}
	/*-----------ページ遷移操作-----------*/
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum090M5 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum090M5;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit090M5;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit090M5 = pageLimit;
	}

    /**
     * 一括設定の表示有無
     * @return
     */
    public boolean isIkkatuAble() {
    	if (this.allDataCnt > 1) {
    		return true;
    	} else {
    		return false;
    	}
    }

    /**
     * 新規フォーム、TOPログインの表示有無
     * @return
     */
    public boolean isNewformDisp() {

		//リロードエッジ検証のため、リロードエッジのみ新規フォーム、TOPログインを表示
		//リロードエッジ検証が終わったらこの処理を外す
    	if (hotyogaFlg || omgFlg) {
    		return false;
    	}
    	if (this.reload_h_flg) {
    		return true;
    	} else {
    		return false;
    	}

		//リロードエッジ検証が終わったらこのコメントを外す
    	//ホットヨガ、OMGは非表示
    	//return !hotyogaFlg && !omgFlg;
    }

    public void setNewformDisp(boolean newformDisp) {
    }
}
