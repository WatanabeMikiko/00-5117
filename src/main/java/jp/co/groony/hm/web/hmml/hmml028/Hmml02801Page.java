package jp.co.groony.hm.web.hmml.hmml028;

import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml008.Hmml00801Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * LMアプリ用会員ページ － 来店履歴表示画面
 */
public class Hmml02801Page extends Hmml00801Page{

	/**
	 * スタッフ
	 */
	@SubapplicationScope
	public String staffName;

	/**
	 * 商品名
	 */
	@PageScope
	public String sadCutGoodsNameDsp;

	/**
	 * 店舗名（詳細へ引継ぎ）
	 */
	@SubapplicationScope
	public String paramOfName;

	/**
	 * 店舗名カナ（詳細へ引継ぎ）
	 */
	@SubapplicationScope
	public String paramOfKname;

	/**
	 * 店舗アイキャッチ画像URL（詳細へ引継ぎ）
	 */
	@SubapplicationScope
	public String paramSyoukaiEyeCatchingImgUrl;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml02801Logic hmml02801Logic;


	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	@Override
	public Class<? extends HmmlPage> prerender() throws IOException {
		super.prerender();

		//必要項目の設定等を行う
		this.lmappSetSessionStatus(true, hmml02801Logic);

		return null;

	}

	/**
	 * 戻る
	 *
	 * @return
	 */
	public Class<? extends HmmlPage> doBackPage() {
		return Hmml02800Page.class;
	}

	/**
	 * HMML用のレイアウトHTML指定
	 *
	 * @return
	 */
	@Override
	public String getLayout() {

		return HmConst.HMML_APP_LAYOUT_HTML;
	}

	/**
	 * カルテ画像1 モーダル用
	 * @return
	 */
	public String getremodalKarteImage1Src(){
		return super.getKarteImage1Src();
	}

	/**
	 * カルテ画像2 モーダル用
	 * @return
	 */
	public String getremodalKarteImage2Src(){
		return super.getKarteImage2Src();
	}

	/**
	 * カルテ画像3 モーダル用
	 * @return
	 */
	public String getremodalKarteImage3Src(){
		return super.getKarteImage3Src();
	}

	/**
	 * カルテ画像4 モーダル用
	 * @return
	 */
	public String getremodalKarteImage4Src(){
		return super.getKarteImage4Src();
	}

	/**
	 * 電子カルテあるか？
	 * @return
	 */
	@Override
	public boolean isKarte(){

		if (this.karte != null && this.karte.getRegDate() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 来店日時
	 *
	 * @return
	 */
	public String getsalSalesDateJP() {
		 return GrDate.timestampToStr(this.salSalesDate, "yyyy年MM月dd日（E）HH:mm");
	}

	/**
	 * 店舗画像の有無
	 *
	 * @return
	 */
	public boolean isExistssyoukaiEyeCatchingImg() {
		return !GrStr.isBlank(this.paramSyoukaiEyeCatchingImgUrl);
	}

	/**
	 * 店舗画像
	 *
	 * @return
	 */
	public String getsyoukaiEyeCatchingImgSrc() {
		return this.paramSyoukaiEyeCatchingImgUrl;
	}
}
