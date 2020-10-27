package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PosSystemManageDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * バーコード設定
 */
public class Hmma09101Page extends Hmma090Page {
	/*-----------------------------------------------*/
	/*-画面入力項目									-*/
	/*-----------------------------------------------*/

	/*-----------------------------------------------*/
	/*-画面表示項目									-*/
	/*-----------------------------------------------*/
	/**
	 * 店舗インデックス
	 */
	@PageScope
	public int posSystemManageIndex;

	/**
	 * バーコード設定リスト
	 */
	@PageScope
	public List<PosSystemManageDto> posSystemManageItems;

	/**
	 * Teedaが設定するフィールド
	 */
	@PageScope
	public boolean psmBarCodeReserve;

	/**
	 * Teedaが設定するフィールド
	 */
	@PageScope
	public boolean psmBarCodeAccount;

	/**
	 * Teedaが設定するフィールド
	 */
	@PageScope
	public boolean psmBarCodeStock;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/*-----------------------------------------------*/
	/*-画面メンバ									-*/
	/*-----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09101";

	/**
	 * 画面ロジック
	 */
	public Hmma09101Logic hmma09101Logic;

	/*-----------------------------------------------*/
	/*-メソッド										-*/
	/*-----------------------------------------------*/
	/**
	 * 初期処理
	 *
	 * @return
	 */
	public Class<?> initialize() throws Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,
				PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 所属店舗グループ設定
		this.syozokuTenpoGroupName = this.hmma09101Logic.getTenpoGroupName(this
				.getHansokuUserDto().getTenpoGroupNo());

		// 一覧項目
		if (this.posSystemManageItems == null)
			this.posSystemManageItems = this.hmma09101Logic
					.getPosSystemManage(this.getHansokuUserDto());

		return null;
	}

	/**
	 * 描画前処理
	 *
	 * @return
	 */
	public Class<?> prerender() {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 設定するボタン
	 *
	 * @return
	 */
	public Class<?> doSetPsmReceiptChangeKbn() {
		this.hmma09101Logic.update(this.posSystemManageItems, this.getHansokuUserDto().getHaUserId());
		FacesMessageUtil.addInfoMessage("Iapp1937");
		return null;
	}

	/*-----------------------------------------------*/
	/*-画面遷移										-*/
	/*-----------------------------------------------*/

	/*----------------------------------------------*/
	/* プロパティ 　　 */
	/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ */
	/*----------------------------------------------*/
	/**
	 * 色変え
	 */
	public String getPosSystemManageRowStyleClass() {

		String ret = "";

		// 奇数行
		if ((this.posSystemManageIndex) % 2 == 0)
			ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

}
