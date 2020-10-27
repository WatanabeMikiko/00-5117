package jp.co.groony.hm.web.hmml.hmml030;

import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01081Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02004Page;

/**
 * LMアプリ用会員ページ － チャージ・プリペイド・金券残高
 *
 */
public class Hmml03081Page extends Hmml01081Page{

	/**
	 * 画面ロジック
	 */
	public transient Hmml03081Logic hmml03081Logic;

	/**
	 * 初期化メソッド
	 * @return Class
	 */
	@Override
	public Class<Hmml01081Page> initialize() {

		this.allDataCnt = this.hmml03081Logic.CountTickets(
			this.kokyakuLoginDto.getCompanyCd(),this.kokyakuLoginDto.getKyaKaiinNo(),true,true);

		super.initialize();

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	@Override
	public Class<Hmml01081Page> prerender() throws IOException {

		//必要項目の設定等を行う
		this.lmappSetSessionStatus(true, hmml03081Logic);
		if(sortType==null){
		this.sortType = HmConst.SORT_LIMITDATE_DESC;
		}
		super.prerender();
		return null;
		}
	/**
	 * 自画面内ページ遷移
	 *
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml03081Page() {
		return Hmml03081Page.class;
	}

	/**
	 * 戻る処理
	 * @return Class
	 */
	public Class<? extends HmmlPage> doPrevious() {
		return Hmml02004Page.class;
	}

	/**
	 * ソート切り替え(有効期限順）
	 * @return
	 */
	public boolean isLimitDateSort() {
		if(HmConst.SORT_LIMITDATE_DESC.equals(sortType)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * ソート切り替え(残高少ない)
	 * @return
	 */
	public boolean isUseable() {
		if(HmConst.SORT_UN_USED_AVAILABLE_PRICE_ASC.equals(sortType)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * ソート切り替え(残高多い)
	 * @return
	 */
	public boolean isUseableMany() {
		if(HmConst.SORT_UN_USED_AVAILABLE_PRICE_DESC.equals(sortType)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 有効期限の有無
	 */
	public boolean isLimitDateFlg() {
		if (limitDate != null){
			return true;
		}else {
			return false;
		}
	}

	/**
	 * LMアプリ用のレイアウトHTML指定
	 * @return String
	 */
	@Override
	public String getLayout() {
		return HmConst.HMML_APP_LAYOUT_HTML;
	}
}