package jp.co.groony.hm.web.hmml.hmml028;

import java.io.IOException;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesDetailsExpDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml008.Hmml00800Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02003Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02004Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * LMアプリ用会員ページ － 来店履歴表示画面
 */
public class Hmml02800Page extends Hmml00800Page{

	/**
	 * 店舗名
	 */
	@PageScope
    public String ofName;

	/**
	 * スタッフ
	 */
	@SubapplicationScope
	public String staffName;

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
	public transient Hmml02800Logic hmml02800Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	@Override
	public Class initialize() throws Exception {

		//50件表示
		this.pageLimit00800 = "50";

		return super.initialize();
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
		this.lmappSetSessionStatus(true, hmml02800Logic);

		return null;

	}

	/**
	 * 自画面内ページ遷移
	 *
	 * @return
	 */
	@Override
	public Class<? extends HmmlPage> doMoveSelfPage() {
		return Hmml02800Page.class;
	}

	/**
	 * 詳細画面遷移
	 *
	 * @return
	 */
	public Class doHmml02801() {

		this.officeCd = this.salesItems.get(this.salesIndex).getOfficeCd();

		this.salTermId = this.salesItems.get(this.salesIndex).getSalTermId();

		this.salesNo = this.salesItems.get(this.salesIndex).getSalesNo();

    	//スタッフ
    	this.staffName = this.salesItems.get(this.salesIndex).getSalHaUserName();

		//店舗名（詳細へ引継ぎ）
		this.paramOfName = this.salesItems.get(this.salesIndex).getOfName();

		//店舗名カナ（詳細へ引継ぎ）
		this.paramOfKname = this.salesItems.get(this.salesIndex).getOfKname();

		//店舗アイキャッチ画像URL（詳細へ引継ぎ）
		this.paramSyoukaiEyeCatchingImgUrl = this.salesItems.get(this.salesIndex).getSyoukaiEyeCatchingImgUrl();

		//paramDisplayHistoryPriceFlg
		this.paramDisplayHistoryPriceFlg = this.salesItems.get(this.salesIndex).getDisplayHistoryPriceFlg();
		
		return Hmml02801Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<? extends HmmlPage> doBackPage() {
		if(this.isLmappMultiLogin()) {
			return Hmml02004Page.class;
		}else {
			if(this.sOfficeCd == null) {
				return Hmml02003Page.class;
			}else {
				return Hmml02004Page.class;
			}
		}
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
	 * 来店日時
	 *
	 * @return
	 */
	public String getsalSalesDateJP() {
		 return GrDate.timestampToStr(this.salesItems.get(this.salesIndex).getSalSalesDate(), "yyyy年MM月dd日（E）");
	}

	/**
	 * 店舗画像の有無
	 *
	 * @return
	 */
	public boolean isExistssyoukaiEyeCatchingImg() {
		return !GrStr.isBlank(this.salesItems.get(this.salesIndex).getSyoukaiEyeCatchingImgUrl());
	}

	/**
	 * 店舗画像
	 *
	 * @return
	 */
	public String getsyoukaiEyeCatchingImgSrc() {
		return this.salesItems.get(this.salesIndex).getSyoukaiEyeCatchingImgUrl();
	}

	/**
	 * サービス名
	 *
	 * @return
	 */
	public String getsalesDetails() {

		SalesDto salesDto = this.salesItems.get(this.salesIndex);

		String ret = "";

		//売上明細取得
		List<SalesDetailsExpDto> salDataSubtotalItems = this.hmml02800Logic.getSalesDetailsExpDataList(
				salesDto.getCompanyCd(), salesDto.getOfficeCd(), salesDto.getSalTermId(), salesDto.getSalesNo());
		if (salDataSubtotalItems != null) {
    		int idx = 0;
    		for (SalesDetailsExpDto dto : salDataSubtotalItems) {
    			ret += dto.getSadCutGoodsNameDsp();

    			if (salDataSubtotalItems.size()-1 != idx) {
    				ret += "<span class='slash'>/</span>";
    			}
    			idx++;
    		}
		}

		return ret;
	}

	/**
	 * 「詳細へ」のJavaScript取得
	 *
	 * @return JavaScript文字列
	 */
	public String getdoHmml02801LinkOnclick() {
		return "linkSubmit('includeChildBody:hmml02800Form:salesItems:" + this.salesIndex + ":doHmml02801');";
	}

	/**
	 * 履歴有り
	 *
	 * @return
	 */
	public boolean isExistsHistory() {
		if (this.salesItems != null && this.salesItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 件数上限で表示
	 */
	public boolean isDspPrevNextFlg() {
		if(dspPrevFlg==true||dspNextFlg==true){
			return true;
		}else {
			return false;
		}
	}
}
