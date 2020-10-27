package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GenerationDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 年代設定
 *
 * @author kyoya
 */
public class Hmma090C2Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090C2";

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 名称（登録フォーム）
	 */
	@PageScope
	@Required(target = "doInsert")
	public String insGenName;

	/**
	 * 年齢幅（登録フォーム）
	 */
	@PageScope
	@Required(target = "doInsert")
	@LongRange(minimum = 0, maximum = 999, target = "doInsert")
	public Integer insGenHaba;

	/**
	 * 並び順（登録フォーム）
	 */
	@PageScope
	@LongRange(minimum = 1, maximum = 999, target = "doInsert")
	public Integer insDspOrder;

	/**
	 * 名称（更新フォーム）
	 */
	@PageScope
	@Required(target = "doUpdate")
	public String genName;

	/**
	 * 年齢幅（更新フォーム）
	 */
	@PageScope
	@Required(target = "doUpdate")
	@LongRange(minimum = 0, maximum = 999, target = "doUpdate")
	public Integer genHaba;

	/**
	 * 並び順（更新フォーム）
	 */
	@PageScope
	@LongRange(minimum = 1, maximum = 999, target = "doUpdate")
	public Integer dspOrder;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 年代一覧
	 */
	@SubapplicationScope
	public List<GenerationDto> generationItems;

	/**
	 * 年代リスト インデックス
	 */
	@PageScope
	public Integer generationIndex;

	/**
	 * 年代コード
	 */
	public String generationCd;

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
	public transient Hmma090C2Logic hmma090C2Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,
				PAGE_ID, null)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 所属店舗グループ設定
		this.syozokuTenpoGroupName = this.hmma090C2Logic.getTenpoGroupName(this
				.getHansokuUserDto().getTenpoGroupNo());

		// 年代一覧設定
		this.generationItems = this.hmma090C2Logic.getGenerationItems(this);

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();
		// 権限設定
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
	 *
	 * @return
	 */
	public Class doInsert() {

		hmma090C2Logic.insGeneration(this);

		this.insGenName = null;
		this.insGenHaba = null;
		this.insDspOrder = null;

		// 年代一覧再取得
		this.generationItems = this.hmma090C2Logic.getGenerationItems(this);

		return null;
	}

	/**
	 * 更新ボタンクリック
	 *
	 * @return
	 */
	public Class doUpdate() {

		hmma090C2Logic.updGeneration(this);

		// 年代一覧再取得
		this.generationItems = this.hmma090C2Logic.getGenerationItems(this);

		return null;
	}

	/**
	 * 削除ボタンクリック
	 *
	 * @return
	 */
	public Class doDelete() {

		// 削除
		this.hmma090C2Logic.delGeneration(this.generationItems
				.get(this.generationIndex));

		// 年代一覧再取得
		this.generationItems = this.hmma090C2Logic.getGenerationItems(this);

		return null;
	}

	/**
	 * 削除ボタンオンクリックイベント
	 *
	 * @return
	 */
	public String getDoDeleteLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma090C2Form:generationItems:"
				+ this.generationIndex + ":doDelete');";
	}

	/**
	 * 削除ボタンのダイナミックプロパティ
	 *
	 * @return
	 */
	public String getDoDeleteLinkStyle() {

		return HmConst.OPERATOR_KBN_LESS.equals(this.generationItems.get(
				this.generationIndex).getOperatorKbn()) ? "display:none;"
				: "display:inline;";

	}

	/**
	 * 比較演算子が未満の判定
	 */
	public boolean isOperatorKbnLess() {
		return HmConst.OPERATOR_KBN_LESS.equals(this.generationItems.get(
				this.generationIndex).getOperatorKbn());
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ（対応不可能商品）
	 *
	 * @return　cssのクラス名
	 */
	public String getGenerationrowsStyleClass() {
		return (this.generationIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT
				: null;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
