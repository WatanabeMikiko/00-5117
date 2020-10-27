/**
 * 商品管理
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * よく使う商品 商品登録 画面
 * @author abe
 *
 */
public class Hmma02461Page extends Hmma024Page {

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02461";

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02461Logic hmma02461Logic;

	/**
	 * オフィスコード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 商品ID 並び順は表示順を表している
	 */
	@PageScope
	public List<String> goodsIdItems;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化
	 * @return Class
	 */
	public Class<?> initialize() throws Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		return null;
	}

	/**
	 * 描画前
	 * @return Class
	 */
	public Class<?> prerender() {
		return null;
	}

	/*----------------------------------------------*/
	/* 画面遷移メソッド								*/
	/*----------------------------------------------*/
	/**
	 * 商品一覧
	 * @return Class
	 */
	public Class<?> doHmma02400() {
		return Hmma02400Page.class;
	}

	/**
	 * 商品グループ
	 * @return Class
	 */
	public Class<?> doHmma02420(){
		return Hmma02420Page.class;
	}

	/**
	 * よく使う商品 店舗一覧画面
	 * @return Class
	 */
	public Class<?> doHmma02460(){
		return Hmma02460Page.class;
	}

	/**
	 * 更新処理
	 * @return
	 */
	public Class<?> doUpdate() {

		if(null != this.goodsIdItems && 0 < this.goodsIdItems.size()) {
			// よく使う商品登録
			int cnt = this.hmma02461Logic.registGoodsFrequently(this.hansokuUserDto.getCompanyCd(), this.officeCd,
																	this.goodsIdItems, this.hansokuUserDto.getHaUserId());

			if(this.goodsIdItems.size() != cnt) {
				System.out.println("よく使う商品に重複が存在した。");
			}
		} else {
			// よく使う商品 全削除
			this.hmma02461Logic.allDeleteGoodsFrequently(this.hansokuUserDto.getCompanyCd(), this.officeCd);
		}

		//システム更新OKのときメッセージの表示
		FacesMessageUtil.addInfoMessage("Iapp000e");

		return null;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 商品グループ iFrame Src
	 * @return URL
	 */
	public String getgroupFrameSrc() {
		return "./hmma02462.html";

	}

	/**
	 * 商品 iFrame Src
	 * @return URL
	 */
	public String getgoodsFrameSrc() {
		return "./hmma02463.html";

	}

	/**
	 * よく使う商品一覧 iFrame Src
	 * @return URL
	 */
	public String getfrequentryFrameSrc() {
		return "./hmma02464.html";

	}



	/*----------------------------------------------*/
	/* レイアウト									*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return HMMAレイアウトHTML 文字列
	 */
	public String getLayout(){
		return HmConst.HMMA_LAYOUT_HTML;
	}

}
