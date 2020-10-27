/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.SalesTaxKbnDto;

/**
 * 消費税の扱いのメンテナンス
 * @author ube
 *
 */
public class Hmma090A8Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 消費税の扱いインデックス
	 */
	@PageScope
	public int salesTaxKbnIndex;

	/**
	 * 消費税の扱いリスト
	 */
	@PageScope
	public List<SalesTaxKbnDto> salesTaxKbnItems;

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

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/**
	 * 税区分（技術）選択リスト
	 */
	@SubapplicationScope
	public List<FormListDto> taxKbnTechItems;

	/**
	 * 税区分（技術）
	 */
	@SubapplicationScope
	@Required
	public String taxKbnTech;

	/**
	 * 税区分（店販）選択リスト
	 */
	@SubapplicationScope
	public List<FormListDto> taxKbnSellItems;

	/**
	 * 税区分（店販）
	 */
	@SubapplicationScope
	@Required
	public String taxKbnSell;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090A8Logic hmma090A8Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090A8";

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception{

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		// 所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090A8Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		// 税区分リスト取得
		taxKbnTechItems = this.hmma090A8Logic.getTaxKbnList();

		// 税区分リスト取得
		taxKbnSellItems = this.hmma090A8Logic.getTaxKbnList();

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender(){

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// 権限設定
		this.setAuthority();

		// 売上税区分リスト取得
		salesTaxKbnItems = this.hmma090A8Logic.getSalesTaxKbnItems(this);

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * 設定ボタンクリック
	 *
	 * @return
	 */
	public Class doUpdate() {

		// 更新
		this.hmma090A8Logic.updSalesTaxKbn(this);

		FacesMessageUtil.addInfoMessage("Iapp1968");

		return null;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSalesTaxKbnRowStyleClass(){

		return (this.salesTaxKbnIndex + 1) % 2 == 0 ? "" : HmConst.CLASS_TABLE_ALT;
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
