/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsTaxDto;

/**
 * 商品個別消費税率のメンテナンス
 * @author ube
 */
public class Hmma090A6Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 商品個別消費税名称（追加用）
	 */
	@PageScope
	@Required(target = "doInsert")
	public String insGoodsTaxName;

	/**
	 * 商品個別消費税率（追加用）
	 */
	@PageScope
	@Required(target = "doInsert")
	@LongRange(minimum = 0, maximum = 100, target = "doInsert")
	public Double insGoodsTax;

	/**
	 * 商品個別軽減税率（追加用）
	 */
	@PageScope
	public boolean insVatReliefFlag;

	/**
	 * 商品個別消費税名称（更新用）
	 */
	@PageScope
	@Required(target = "doUpdate")
	public String goodsTaxName;

	/**
	 * 商品個別消費税率（更新用）
	 */
	@PageScope
	@Required(target = "doUpdate")
	@LongRange(minimum = 0, maximum = 100, target = "doUpdate")
	public Float goodsTaxRate;

	/**
	 * 商品個別軽減税率（更新用）
	 */
	@PageScope
	public boolean vatReliefFlag;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 商品個別消費税DTO
	 */
	@SubapplicationScope
	public List<GoodsTaxDto> goodsTaxItems;

	/**
	 * 商品個別消費税率インデックス
	 */
	@PageScope
	public Integer goodsTaxIndex;

	/**
	 * 商品個別消費税率コード
	 */
	public Integer goodsTaxCd;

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
	public transient Hmma090A6Logic hmma090A6Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090A6";

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,
				PAGE_ID, null)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		// 所属店舗グループ設定
		this.syozokuTenpoGroupName = this.hmma090A6Logic.getTenpoGroupName(this
				.getHansokuUserDto().getTenpoGroupNo());

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// 権限設定
		this.setAuthority();

		// 商品個別消費税率一覧設定
		this.goodsTaxItems = this.hmma090A6Logic.getGoodsTaxItems(this);

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * 追加ボタンクリック
	 *
	 * @return
	 */
	public Class<?> doInsert(){

		// 登録（商品個別消費税）
		this.hmma090A6Logic.insGoodsTax(this);

		// 入力領域のクリア
		this.insGoodsTaxName = null;
		this.insGoodsTax = null;

		return null;
	}

	/**
	 * 更新ボタンクリック
	 *
	 * @return
	 */
	public Class<?> doUpdate() {

		// 更新（商品個別消費税）
		this.hmma090A6Logic.updGoodsTax(this);

		return null;
	}

	/**
	 * 削除ボタンクリック
	 *
	 * @return
	 */
	public Class<?> doDelete() {

		// 削除（商品個別消費税）
		this.hmma090A6Logic.delGoodsTax(this.goodsTaxItems.get(this.goodsTaxIndex));

		return null;
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGoodsTaxrowsStyleClass() {
		return (this.goodsTaxIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * 削除
	 *
	 * @return
	 */
	public String getDoDeleteLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma090A6Form:goodsTaxItems:"+this.goodsTaxIndex+":doDelete');";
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
