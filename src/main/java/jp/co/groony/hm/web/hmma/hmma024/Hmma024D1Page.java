/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.PageMoveDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 領収書区分登録ページクラス
 * @author kakuta
 *
 */
public class Hmma024D1Page extends Hmma024Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/**
	 * 商品名
	 */
	@SubapplicationScope
	public String schGoodsName024D1;
	/**
	 * 商品グループ
	 */
	@SubapplicationScope
	public String schGoodsGroup024D1;
	/**
	 * 商品グループリスト
	 */
	@SubapplicationScope
	public List<FormListDto> schGoodsGroup024D1Items;

	/*----------------------------------------------*/
	/* 領収書区分商品一覧項目						*/
	/*----------------------------------------------*/
	/**
	 * 商品リストインデックス
	 */
	@PageScope
	public int syohinIndex;
	/**
	 * 商品リスト
	 */
	@PageScope
	public List<GoodsDto> syohinItems;
	/**
	 * 商品コード
	 */
	@PageScope
	public String gdsPublicGoodsCd;
	/**
	 * システム商品コード
	 */
	@PageScope
	public String gdsGoodsId;
	/**
	 * 商品名
	 */
	@PageScope
	public String gdsGoodsName;
	/**
	 * 商品グループ
	 */
	@PageScope
	public String gdsGoodsGroupName;
	/**
	 * 領収書区分
	 */
	@PageScope
	@Required
	public String receiptGroupingCd;
	/**
	 * 領収書区分リスト
	 */
	@PageScope
	public List<FormListDto> receiptGroupingCdItems;
	/**
	 * 編集可否フラグ
	 */
	@PageScope
	public boolean editFlg;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page024D1;
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg024D1;
	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum024D1;
	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg024D1;
	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg024D1;
	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit024D1Items;
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit024D1Index;
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma024D1Logic hmma024D1Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma024D1";

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		// 店舗登録あり
		if(this.isTenpo()){

			// 商品グループ
			if(null == this.schGoodsGroup024D1Items){
				this.schGoodsGroup024D1Items = this.hmma024D1Logic.selectListGoodsGroup(this.getHansokuUserDto().getCompanyCd());
			}

			// 領収書区分
			if(null == this.receiptGroupingCdItems){
				this.receiptGroupingCdItems = this.hmma024D1Logic.selectListReceiptGrouping(this.getHansokuUserDto().getCompanyCd());
			}

			//１ページのデータ件数リストの設定
			if(null == this.pageLimit024D1Items){
				this.pageLimit024D1Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
			}
	
			if(null == this.syohinItems){
				//商品検索
				this.goodsSerch(false);
			}

		}

		return null;
	}

	/**
	 * 保存
	 * @return
	 */
	public Class<?> doSave() {

		for (GoodsDto gDto : this.syohinItems) {
			if (gDto.isEditFlg()) {
				//更新
				this.hmma024D1Logic.saveReceiptGroupingGoods(gDto, this.getHansokuUserDto());
				gDto.setEditFlg(false);
			}
		}
		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page024D1 == null ? 0 : this.page024D1;
		this.clkPrevFlg = this.clkPrevFlg024D1 == null ? false : this.clkPrevFlg024D1;
		this.clkNextFlg = this.clkNextFlg024D1 == null ? false : this.clkNextFlg024D1;
		this.clkLastFlg = this.clkLastFlg024D1 == null ? false : this.clkLastFlg024D1;
		this.lastPageNum = this.lastPageNum024D1 == null ? 0 : this.lastPageNum024D1;

		this.page024D1 = null;
		this.clkPrevFlg024D1 = null;
		this.clkNextFlg024D1 = null;
		this.clkLastFlg024D1 = null;
		this.lastPageNum024D1 = null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma024D1Page.class;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum024D1 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum024D1;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit024D1;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit024D1 = pageLimit;
	}
	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void goodsSerch( final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma024D1Logic.selectGoodsCnt(this, this.hansokuUserDto);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品一覧の取得（ページ単位）
		this.syohinItems = this.hmma024D1Logic.selectGoodsList(this, this.hansokuUserDto);

	}

	/**
	 * 検索
	 * @return
	 */
	public Class<?> doSerch() {

		this.goodsSerch(true);

		return null;
	}

	/*----------------------------------------------*/
	/* 画面遷移メソッド								*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSyohinrowStyleClass() {
		return (this.syohinIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024D1('024D1','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024D1('024D1','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024D1('024D1','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024D1('024D1','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024D1('024D1','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024D1('024D1','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma024D1Form:pageLimit024D1Items:" + this.pageLimit024D1Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit024D1Items.get( this.pageLimit024D1Index );

		this.pageLimit024D1 = formListDto.getValue();

		//再検索
		this.goodsSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit024D1Items.get( this.pageLimit024D1Index );

		if( null == this.pageLimit024D1 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit024D1 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 領収書区分onchange設定
	 * @return
	 */
	public String getReceiptGroupingCdOnchange() {

		return 	"chgReceiptGroupingCd(" + this.syohinIndex + ");";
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
