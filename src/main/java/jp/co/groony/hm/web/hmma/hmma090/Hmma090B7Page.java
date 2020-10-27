package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsSectionDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 部門設定
 * @author kyoya
 */
public class Hmma090B7Page extends Hmma090Page {

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090B7";

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 部門名
	 */
	@PageScope
	@Required(target="doInsert")
	@Length(maximum=100, target="doInsert")
	public String insSectionName;

	/**
	 * 略称名
	 */
	@PageScope
	@Length(maximum=5, target="doInsert")
	public String insSectionNameShort;

	/**
	 * 並び順
	 */
	@Required(target="doInsert")
	@NumberLength(integralMax=3, target="doInsert")
	@PageScope
	public Integer insDspOrder;


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 部門一覧
	 */
	@SubapplicationScope
	public List<GoodsSectionDto> goodsSectionItems;

	/**
	 * 部門リスト インデックス
	 */
	@PageScope
	public Integer goodsSectionIndex;

	/**
	 * 部門ID
	 */
	@PageScope
	public Integer sectionCd;

	/**
	 * 部門名
	 */
	@Required(target="doUpdate")
	@PageScope
	@Length(maximum=100, target="doUpdate")
	public String sectionName;

	/**
	 * 略称名
	 */
	@PageScope
	@Length(maximum=5, target="doUpdate")
	public String sectionNameShort;

	/**
	 * 並び順
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=3, target="doUpdate")
	@PageScope
	public Integer dspOrder;



/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma090B7Logic hmma090B7Logic;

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

		// 部門一覧設定
		this.goodsSectionItems = this.hmma090B7Logic.getGoodsSectionItems(this);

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

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority() {

	}

	/**
	 * 追加ボタンクリック
	 * @return
	 */
	public Class doInsert(){

		hmma090B7Logic.insGoodsSection(this);

		this.insSectionName = null;
		this.insSectionNameShort = null;
		this.insDspOrder = null;

		// 部門一覧再取得
		this.goodsSectionItems = this.hmma090B7Logic.getGoodsSectionItems(this);

		return null;
	}

	/**
	 * 更新ボタンクリック
	 * @return
	 */
	public Class<?> doUpdate() {

		for (GoodsSectionDto gsDto : this.goodsSectionItems) {
			//更新
			this.hmma090B7Logic.updGoodsSection(gsDto, this.getHansokuUserDto());
		}

		// 部門一覧再取得
		this.goodsSectionItems = this.hmma090B7Logic.getGoodsSectionItems(this);

		return null;
	}

	/**
	 * 削除ボタンクリック
	 * @return
	 */
	public Class doDelete() {

		//削除
		this.hmma090B7Logic.delGoodsSection(this.goodsSectionItems.get(this.goodsSectionIndex));

		// 部門一覧再取得
		this.goodsSectionItems = this.hmma090B7Logic.getGoodsSectionItems(this);

		return null;
	}

	/**
	 * 削除ボタンオンクリックイベント
	 * @return
	 */
	public String getDoDeleteLinkOnclick() {
		return 	"linkSubmit('includeChildBody:hmma090B7Form:goodsSectionItems:" + this.goodsSectionIndex + ":doDelete');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ（対応不可能商品）
	 * @return　cssのクラス名
	 */
	public String getHelprowsStyleClass() {
		return (this.goodsSectionIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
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
