package jp.co.groony.hm.web.hmml.hmml028;

import java.io.IOException;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KarteImgDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml008.Hmml00801Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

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

	/**
	 * 電子カルテ画像行リスト
	 */
	@PageScope
	public List<List<KarteImgDto>> karteImgTblItemsItems;
	/**
	 * 電子カルテ画像列リスト
	 */
	@PageScope
	public List<KarteImgDto> karteImgTblItems;
	/**
	 * 電子カルテ画像行インデックス
	 */
	@PageScope
	public int karteImgTblItemsIndex;
	/**
	 * 電子カルテ画像列インデックス
	 */
	@PageScope
	public int karteImgTblIndex;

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
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		super.initialize();

		this.karteImgTblItemsItems = this.hmml02801Logic.getKarteImgTblItemsItems(this.karteImgItems);

		return null;
	}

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
	 * カルテ画像
	 * @return
	 */
	public String getKarteImageTag(){
		return "					<td>\r\n" +
				"						<div class=\"master_imagebox\" data-remodal-target=\"" + getKarteImageTagRemodal() + "\">\r\n" +
				"							<div class=\"thumbnail\">\r\n" +
				"								<div class=\"centered\">\r\n" +
				"									<img src=\"" + getKarteImageTagSrc() +  "\" />\r\n" +
				"								</div>\r\n" +
				"							</div>\r\n" +
				"						</div>\r\n" +
				"						<div class=\"remodal modal_karte\" data-remodal-id=\"" + getKarteImageTagRemodal() + "\" data-remodal-options=\"hashTracking:false\">\r\n" +
				"							<button data-remodal-action=\"close\" class=\"remodal-close\"></button>\r\n" +
				"							<div>\r\n" +
				"								<img src=\"" + getKarteImageTagSrc() +  "\" />\r\n" +
				"							</div>\r\n" +
				"						</div>\r\n" +
				"					</td>";
	}

	/**
	 * カルテ画像 remodal用
	 * @return
	 */
	private String getKarteImageTagSrc(){
		if(this.karteImgTblItems == null)return "";
		if(this.karteImgTblItems.get(this.karteImgTblIndex) == null)return "";
		return this.hmml00801Logic.getImage(this.karte.getCompanyCd(), this.karte.getOfficeCd(),
				this.karte.isImageServerSaveFlag(), this.karteImgTblItems.get(this.karteImgTblIndex).getImagePath(),
				this.karteType, this.karte.getKyaSex(), this.karteImgTblItems.get(this.karteImgTblIndex).getImageNo());
	}

	/**
	 * カルテ画像 data-remodal-target用
	 * @return
	 */
	private String getKarteImageTagRemodal(){
		if(this.karteImgTblItems == null)return "";
		if(this.karteImgTblItems.get(this.karteImgTblIndex) == null)return "";
		return "modal" + String.valueOf(this.karteImgTblItems.get(this.karteImgTblIndex).getImageNo());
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
