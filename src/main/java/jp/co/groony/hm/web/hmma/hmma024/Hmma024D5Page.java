/**
 * 商品管理
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsWorkDetailsDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.web.hmma.hmma024.Hmma024D5Page;
import jp.co.groony.util.GrFile;

/**
 * 使用回数算出表示設定ページクラス
 *
 */
public class Hmma024D5Page extends Hmma024Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 店舗グループマッピング Dao
	 */
	public transient TenpoGroupMappingDao tenpoGroupMappingDao;

	/**
	 * 業務商品紐付DAO
	 */
	public GoodsWorkDetailsDao goodsWorkDetailsDao;

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * 店舗名(表示用)
	 */
	@PageScope
	public String ofNameDisp;

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String groupName;

	/**
	 * 商品明細リストIndex
	 */
	@PageScope
	public int goodsDetailsTempIndex;

	/**
	 * 商品明細リスト(バックアップ)
	 */
	@PageScope
	public List<GoodsWorkDetailsDto> goodsWorkDetailsTempItems;

	/**
	 * 商品明細リスト
	 */
	@SubapplicationScope
	public List<GoodsWorkDetailsDto> goodsWorkDetailsTempDtoItems;

	/**
	 * 業務商品一覧インデックス
	 */
	@SubapplicationScope
	public Integer goodsWorkDetailsTempDtoIndex;

	/**
	 * 業務商品名
	 */
	@PageScope
	public String wGoodsName;

	/**
	 * 一括フラグ
	 */
	@SubapplicationScope
	public boolean setFlg;

	/**
	 * 業務商品並び替えリスト
	 */
	@SubapplicationScope
	public List<GoodsWorkDetailsDto> goodsWorkDetailsDtoItems;

	/**
	 * 商品ID
	 */
	@SubapplicationScope
	public String gdsGoodsId;
	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit024D5Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit024D5Index;

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page024D5;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg024D5;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum024D5;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg024D5;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg024D5;

	/**
	 * スタッフ表示順 店舗一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum024D5;
	/**
	 * スタッフ表示順 店舗一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType024D5;
	/**
	 * スタッフ表示順 店舗一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit024D5;

	/**
	 * 前へブロッククリックフラグ
	 */
	@PageScope
	public boolean clkPrevBlockFlg;
	/**
	 * 次へブロッククリックフラグ
	 */
	@PageScope
	public boolean clkNextBlockFlg;
	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg024D5;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg024D5;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化処理
	 * @return Class
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit024D5Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		this.blnInitFlg = true;

		this.wGoodsName = this.goodsWorkName;

		//店舗一覧
//		this.searchOfficeItems(false);

		return null;
	}

	/**
	 * 描画前処理
	 * @return Class
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		if(this.isTenpo()){
			//レイアウト情報設定
			this.setInfoForLayout();

			//表示件数リスト選択時処理
			this.searchOfficeItems(false);

		}
		return null;
	}

	/**
	 * 検索一覧取得処理
	 * @param 初期ページフラグ
	 */
	private void searchOfficeItems(boolean initPageFlg) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.tenpoGroupMappingDao.selectCntByTenpoGroupNo(this.hansokuUserDto.getTenpoGroupNo());

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		if(GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02401.html")){
			if(this.tenpoGroup == null){
				//店舗一覧取得
				this.goodsWorkDetailsTempDtoItems = this.goodsWorkDetailsDao.selectOfficeCd(Integer.valueOf(this.tenpoGroupWork), this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);
			} else {
				//店舗一覧取得
				this.goodsWorkDetailsTempDtoItems = this.goodsWorkDetailsDao.selectOfficeCd(Integer.valueOf(this.tenpoGroup), this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

				//バックアップ
				this.goodsWorkDetailsTempItems = new ArrayList<GoodsWorkDetailsDto>();
				for (GoodsWorkDetailsDto gdDto : this.goodsWorkDetailsTempDtoItems) {
					this.goodsWorkDetailsTempItems.add(gdDto.clone());
				}
			}
		} else {
			if(this.tenpoGroup == null){
				//店舗一覧取得
				this.goodsWorkDetailsTempDtoItems = this.goodsWorkDetailsDao.selectOfficeCd(Integer.valueOf(this.hansokuUserDto.getTenpoGroupNo()), this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);
			} else {
				//店舗一覧取得
				this.goodsWorkDetailsTempDtoItems = this.goodsWorkDetailsDao.selectOfficeCd(Integer.valueOf(this.tenpoGroup), this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

				//バックアップ
				this.goodsWorkDetailsTempItems = new ArrayList<GoodsWorkDetailsDto>();
				for (GoodsWorkDetailsDto gdDto : this.goodsWorkDetailsTempDtoItems) {
					this.goodsWorkDetailsTempItems.add(gdDto.clone());
				}
			}
		}
	}

	/**
	 * 使用回数算出-表示順の並び替え(一括)
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ", setFlg, goodsWorkDetailsTempDtoItems, goodsWorkDetailsDtoItems, goodsWorkDto4Upd")
	public Class<?> doHmma024D6_1() {

		this.setFlg = true;
		//使用回数算出-表示順の並び替え画面に遷移
		return Hmma024D6Page.class;
	}

	/**
	 * 使用回数算出-表示順の並び替え(店舗ごと)
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ", setFlg, goodsWorkDetailsTempDtoItems, goodsWorkDetailsTempDtoIndex, goodsWorkDetailsDtoItems, goodsWorkDto4Upd")
	public Class<?> doTempo() {

		this.setFlg = false;
		//使用回数算出-表示順の並び替え画面に遷移
		return Hmma024D6Page.class;
	}

	/**
	 * 設定ボタン処理
	 * @return Class
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",blnInitFlg, goodsWorkDetailsTempDtoItems")
	public Class<?> doSetValue() {

		//遷移元画面に遷移
		Class<?> page = null;
		if (this.editKbn == 0) {
			page = Hmma02401Page.class;
		} else if (this.editKbn == 1) {
			page = Hmma02417Page.class;
		}
		return page;
	}

	/**
	 * 遷移元画面に遷移
	 * @return Class
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",blnInitFlg, gdsGoodsId")
	public Class<?> doBack() {
		// 遷移元画面に遷移
		if (this.editKbn == null) {
			this.gdsGoodsId = this.goodsWorkDto4Upd.getGwGoodsWorkId();
			return Hmma02416Page.class;
		} else if (this.editKbn == 0) {
			return Hmma02401Page.class;
		} else if (this.editKbn == 1) {
			return Hmma02417Page.class;
		}
		return null;
	}

	/*----------------------------------------------*/
	/* ページ遷移									*/
	/*----------------------------------------------*/
	/**
	 * ページ遷移操作情報セット
	 */
	private void settingPageNumInfo() {

		this.page = this.page024D5 == null ? 0 : this.page024D5;
		this.clkPrevFlg = this.clkPrevFlg024D5 == null ? false : this.clkPrevFlg024D5;
		this.clkNextFlg = this.clkNextFlg024D5 == null ? false : this.clkNextFlg024D5;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg024D5 == null ? false : this.clkPrevBlockFlg024D5;
		this.clkNextBlockFlg = this.clkNextBlockFlg024D5 == null ? false : this.clkNextBlockFlg024D5;
		this.clkLastFlg = this.clkLastFlg024D5 == null ? false : this.clkLastFlg024D5;
		this.lastPageNum = this.lastPageNum024D5 == null ? 0 : this.lastPageNum024D5;

		this.page024D5 = null;
		this.clkPrevFlg024D5 = null;
		this.clkNextFlg024D5 = null;
		this.clkPrevBlockFlg024D5 = null;
		this.clkNextBlockFlg024D5 = null;
		this.clkLastFlg024D5 = null;
		this.lastPageNum024D5 = null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma024D5Page.class;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum024D5 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum024D5;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit024D5;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit024D5 = pageLimit;
	}

    /**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('024D5','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('024D5','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('024D5','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('024D5','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('024D5','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('024D5','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma024D5Form:pageLimit024D5Items:" + this.pageLimit024D5Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit024D5Items.get( this.pageLimit024D5Index );

		this.pageLimit024D5 = formListDto.getValue();

		//再検索
		this.searchOfficeItems(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit024D5Items.get( this.pageLimit024D5Index );

		if( null == this.pageLimit024D5 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit024D5 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String getgoodsDetailsRowsClass() {
		String ret = (goodsWorkDetailsTempDtoIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
		return ret;
	}

	/**
	 * 店舗設定するボタン オンクリックイベント
	 * @return JavaScript文字列
	 */
	public String getdoTempoLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma024D5Form:goodsWorkDetailsTempDtoItems:" + this.goodsWorkDetailsTempDtoIndex + ":doTempo');";
	}
	/*----------------------------------------------*/
	/* レイアウト									*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return レイアウトHTML名
	 */
	public String getLayout(){
		return HmConst.HMMA_LAYOUT_HTML;
	}
}