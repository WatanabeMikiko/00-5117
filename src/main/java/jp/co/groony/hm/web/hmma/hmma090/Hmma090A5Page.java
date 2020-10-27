package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserHelpDto;
import jp.co.groony.hm.dto.HansokuUserDto;

/**
 * ヘルプ設定
 * @author kyoya
 */
public class Hmma090A5Page extends Hmma090Page {

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090A5";

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * ヘルプ日
	 */
	@PageScope
	@Required(target="doInsert")
	@TimestampConverter(pattern="yyyy/MM/dd", target="doInsert")
	public Timestamp insHelpDate;

	/**
	 * オフィスCD
	 */
	@PageScope
	@Required(target="doInsert")
	public String insOfficeCd;

	/**
	 * ヘルプ開始時間
	 */
	@PageScope
	@Required(target="doInsert")
	@TimestampConverter(pattern="HH:mm", target="doInsert")
	public Timestamp insHelpStart;

	/**
	 * ヘルプ終了時間
	 */
	@PageScope
	@Required(target="doInsert")
	@TimestampConverter(pattern="HH:mm", target="doInsert")
	public Timestamp insHelpEnd;

	/**
	 * 移動時間(分)
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 999, target="doInsert")
	public Integer insTransitMinutes;


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * オフィスグループ
	 */
	@PageScope
	public List<FormListDto> insOfficeCdItems;

	/**
	 * 所属店舗
	 */
	public String tenpoGroupName;

	/**
	 * スタッフ名
	 */
	@PageScope
	public String staffName;

	/**
	 * ヘルプ一覧
	 */
	@SubapplicationScope
	public List<HaUserHelpDto> haUserHelpItems;

	/**
	 * ヘルプリスト インデックス
	 */
	@PageScope
	public Integer haUserHelpIndex;

	/**
	 * ヘルプ日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp helpDate;

	/**
	 * ヘルプ店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * ヘルプ店舗名
	 */
	@PageScope
	public String ofNameDisp;

	/**
	 * 出勤時間
	 */
	@PageScope
	@DateTimeConverter(pattern = "HH:mm")
	public Timestamp helpStartTime;

	/**
	 * 退勤時間
	 */
	@PageScope
	@DateTimeConverter(pattern = "HH:mm")
	public Timestamp helpEndTime;

	/**
	 * 移動時間(分)
	 */
	@PageScope
	public Integer transitMinutes;



/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 一覧ソートタイプ
	 */
	@PageScope
	public String sortType090A5;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 販促ユーザDTO
	 */
	@SubapplicationScope
	public HansokuUserDto targetHansokuUserDto;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma090A5Logic hmma090A5Logic;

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

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if(this.targetHansokuUserDto == null) {
			return Hmma09081Page.class;
		}

		//スタッフ名設定
		this.staffName = this.targetHansokuUserDto.getHaUserName();

		// オフィスCDリスト取得
		this.insOfficeCdItems = this.hmma090A5Logic.getOfficeItems(
				this.targetHansokuUserDto.getCompanyCd(),
				this.targetHansokuUserDto.getTenpoGroupNo());

		// デフォルトソートタイプ設定
		this.sortType090A5 = HmConst.SORT_HELPDATE_ASC;

		// ヘルプ一覧設定
		this.haUserHelpItems = this.hmma090A5Logic.getHaUserHelpItems(this);

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();
		// 所属店舗設定
		this.tenpoGroupName = this.targetHansokuUserDto.getTenpoGroupName();

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority() {

	}

	/**
	 * ヘルプ日付ソートボタン処理
	 * @return
	 */
	public Class doHelpDateSort() throws Exception {

		// ソートタイプ変更
		this.sortType090A5 = true == HmConst.SORT_HELPDATE_ASC.equals( this.sortType090A5 ) ? HmConst.SORT_HELPDATE_DESC : HmConst.SORT_HELPDATE_ASC;

		// ヘルプ一覧設定
		this.haUserHelpItems = this.hmma090A5Logic.getHaUserHelpItems(this);

		return null;
	}

	/**
	 * ヘルプ店舗ソートボタン処理
	 * @return
	 */
	public Class doHelpOfficeNameSort() throws Exception {

		// ソートタイプ変更
		this.sortType090A5 = true == HmConst.SORT_OF_SORT_NO_ASC.equals( this.sortType090A5 ) ? HmConst.SORT_OF_SORT_NO_DESC : HmConst.SORT_OF_SORT_NO_ASC;

		// ヘルプ一覧設定
		this.haUserHelpItems = this.hmma090A5Logic.getHaUserHelpItems(this);

		return null;
	}

	/**
	 * 追加ボタンクリック
	 * @return
	 */
	public Class doInsert(){

		hmma090A5Logic.insHansokuUserHelp(this);

		this.insHelpDate = null;
		this.insOfficeCd = null;
		this.insHelpStart = null;
		this.insHelpEnd = null;
		this.insTransitMinutes = null;

		// ヘルプ一覧再取得
		this.haUserHelpItems = this.hmma090A5Logic.getHaUserHelpItems(this);

		return null;
	}

	/**
	 * 削除ボタンクリック
	 * @return
	 */
	public Class doDelete() {

		//削除
		this.hmma090A5Logic.delHansokuUserHelp(this.haUserHelpItems.get(this.haUserHelpIndex));

		// ヘルプ一覧再取得
		this.haUserHelpItems = this.hmma090A5Logic.getHaUserHelpItems(this);

		return null;
	}

	/**
	 * 削除ボタンオンクリックイベント
	 * @return
	 */
	public String getDoDeleteLinkOnclick() {
		return 	"linkSubmit('includeChildBody:hmma090A5Form:haUserHelpItems:" + this.haUserHelpIndex + ":doDelete');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ（対応不可能商品）
	 * @return　cssのクラス名
	 */
	public String getHelprowsStyleClass() {
		return (this.haUserHelpIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * ヘルプ日付ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getHelpDateSortAscStyle(){

		return true == HmConst.SORT_HELPDATE_ASC.equals( this.sortType090A5 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * ヘルプ日付ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getHelpDateSortDescStyle(){

		return true == HmConst.SORT_HELPDATE_DESC.equals( this.sortType090A5 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * ヘルプ店舗ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getHelpOfficeNameSortAscStyle(){

		return true == HmConst.SORT_OF_SORT_NO_ASC.equals( this.sortType090A5 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * ヘルプ店舗ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getHelpOfficeNameSortDescStyle(){

		return true == HmConst.SORT_OF_SORT_NO_DESC.equals( this.sortType090A5 ) ? "display:inline;" : "display:none;";

	}

	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
