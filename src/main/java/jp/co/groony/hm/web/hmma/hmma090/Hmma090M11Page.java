/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationOshiraseCategoryMstDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * LiveMembers設定
 * カテゴリ新規追加
 *
 * @author ikemoto
 *
 */
public class Hmma090M11Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

	/**
	 * カテゴリ作成の呼び出し画面
	 */
	@SubapplicationScope
	public String categorySourcePage;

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
/* 画面表示項目									*/
/*----------------------------------------------*/

    /**
     * カテゴリマスタリスト
     */
	@PageScope
    public List<ReservationOshiraseCategoryMstDto> categoryMstItems;
	@PageScope
    public int categoryMstIndex;

	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;

	/**
	 * カテゴリーコード
	 */
	@PageScope
	public Integer reservationOshiraseCategoryCd;

	/**
	 * カテゴリー名
	 */
	@PageScope
    public String rocCategoryName;

    /**
     * 並び順
     */
	@PageScope
    public Integer rocOrder;

    /**
     * カテゴリー区分 1:[お知らせ]、2:[おすすめメニュー]、3:[お得情報]、4:[その他]、ユーザが登録したカテゴリはnull
     */
	@PageScope
    public String rocCategoryKbn;


/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 追加カテゴリー名
	 */
	@PageScope
	@Required(target="doAdd")
    public String addRocCategoryName;


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 並び順
	 * カンマ区切り
	 */
	@PageScope
    public String sortindex;

    /**
     * 削除カテゴリマスタリスト
     */
	@PageScope
    public List<ReservationOshiraseCategoryMstDto> delCategoryMstItems;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/




/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090M11Logic hmma090M11Logic;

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

		//カテゴリマスタリスト
		this.categoryMstItems = this.hmma090M11Logic.getByCompanyCd(this.getHansokuUserDto().getCompanyCd());

    	//LM設定の権限
    	this.hmma090M11Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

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


		return null;
	}

	/**
	 * カテゴリ追加
	 *
	 * @return
	 */
	public Class<?> doAdd() {

		//画面の並びをItemsに反映
		this.sortCategoryMstItems();

		ReservationOshiraseCategoryMstDto dto = new ReservationOshiraseCategoryMstDto();

		dto.setCompanyCd(this.getHansokuUserDto().getCompanyCd());
		dto.setRocCategoryName(this.addRocCategoryName);
		this.categoryMstItems.add(dto);

		this.addRocCategoryName = null;

		return null;
	}

	/**
	 * カテゴリ削除
	 *
	 * @return
	 */
	public Class<?> doDel() {

		//画面の並びをItemsに反映
		this.sortCategoryMstItems();
		//並び替え後のindex
		Integer newIdx = this.currentIdx(this.categoryMstIndex);
		if (newIdx == null) {
			return null;
		}
		//削除を退避
		if (this.delCategoryMstItems == null) {
			this.delCategoryMstItems = new ArrayList<ReservationOshiraseCategoryMstDto>();
		}
		this.delCategoryMstItems.add(this.categoryMstItems.get(newIdx.intValue()));

		this.categoryMstItems.remove(newIdx.intValue());

		return null;
	}

	/**
	 * 保存
	 *
	 * @return
	 */
	public Class<?> doSave() {

		//画面の並びをItemsに反映
		this.sortCategoryMstItems();

		this.hmma090M11Logic.save(this.categoryMstItems, this.delCategoryMstItems, this.getHansokuUserDto().getHaUserId());

		return this.returnClass();
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doBack() {

		return this.returnClass();
	}

	private Class<?> returnClass() {

		if ("Hmma090M6".equals(this.categorySourcePage)) {

			return Hmma090M6Page.class;

		} else if ("Hmma090M7".equals(this.categorySourcePage)) {

			return Hmma090M7Page.class;
		} else {
			return null;
		}
	}

	/**
	 * 画面の並びをItemsに反映
	 */
	private void sortCategoryMstItems() {

		if (GrStr.isBlank(this.sortindex)) {
			return;
		}

		String[] idx_array = this.sortindex.split(",", 0);

		List<ReservationOshiraseCategoryMstDto> categoryMstList = new ArrayList<ReservationOshiraseCategoryMstDto>();

		for (String idx: idx_array){
			if (GrStr.isNumeric(idx)) {
				categoryMstList.add(this.categoryMstItems.get(Integer.parseInt(idx)));
			}
        }

		this.categoryMstItems.clear();
		this.categoryMstItems = null;
		this.categoryMstItems = categoryMstList;

	}
	/**
	 * 並び替え後のindex
	 *
	 * @param idx
	 * @return
	 */
	private Integer currentIdx(int oldIdx) {

		int newIdx = 0;

		if (GrStr.isBlank(this.sortindex)) {
			return null;
		}

		String[] idx_array = this.sortindex.split(",", 0);
		for (String idx: idx_array){
			if (GrStr.isNumeric(idx)) {
				if (oldIdx == Integer.parseInt(idx)) {
					return newIdx;
				}
				newIdx++;
			}
        }

		return null;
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
	 * 並び順保持
	 *
	 * @return
	 */
	public String getsortableliSortindex() {
		return String.valueOf(this.categoryMstIndex);
	}

	/**
	 * カテゴリ区分無し
	 * @return
	 */
	public boolean isNullRocCategoryKbn() {
		return GrStr.isBlank(this.categoryMstItems.get(this.categoryMstIndex).getRocCategoryKbn());
	}

	/**
	 * 削除ボタンオンクリックイベント
	 * @return
	 */
	public String getdoDelLinkOnclick() {
		return 	"sortLinkSubmit('includeChildBody:hmma090M11Form:categoryMstItems:" + this.categoryMstIndex + ":doDel');";
	}

}
