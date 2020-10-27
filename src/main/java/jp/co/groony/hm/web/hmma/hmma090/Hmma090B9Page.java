package jp.co.groony.hm.web.hmma.hmma090;



import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.dto.GoodsSectionStaffDto;
import jp.co.groony.hm.dto.HansokuUserDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * スタッフと商品部門の紐付け
 * @author ikemoto
 */
public class Hmma090B9Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 選択肢
	 */
	@PageScope
	public List<FormListDto> tenpoGroupItems;
	/**
	 * 店舗コード
	 *
	 * スタッフ一覧から渡される
	 */
	@SubapplicationScope
	public Integer tenpoGroup;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * スタッフリスト
	 */
	@PageScope
	public List<HansokuUserDto> hansokuUserItems;
	@PageScope
	public Integer hansokuUserIndex;

	/**
	 * スタッフ名
	 */
	@PageScope
	public String haUserName;

	/**
	 * 部門リスト
	 */
	@PageScope
	public List<GoodsSectionDto> goodsSectionDtoItems;
	@PageScope
	public Integer goodsSectionDtoIndex;

	/**
	 * 部門名
	 */
	@PageScope
	public String sectionName;

	/**
	 * 選択済み部門
	 */
	@PageScope
	public List<GoodsSectionDto> selectedGoodsSectionItems;
	/**
	 * 選択済み部門 インデックス
	 */
	@PageScope
	public Integer selectedGoodsSectionIndex;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 販促ユーザDTO
	 * スタッフ一覧からわたされたデフォルト選択スタッフ
	 */
	@SubapplicationScope
	public HansokuUserDto targetHansokuUserDto;

	/**
	 * 選択したスタッフ
	 */
	@PageScope
	public HansokuUserDto selectedHansokuUserDto;

	/**
	 * 商品グループのスクロール位置
	 */
	@PageScope
	public Integer goodsGroupScroll;

	/**
	 * 商品のスクロール位置
	 */
	@PageScope
	public Integer goodsScroll;

	/**
	 * 選択済み商品のスクロール位置
	 */
	@PageScope
	public Integer selectedGoodsScroll;

	/**
	 * 選択済み商品追加フラグ（最下部にスクロールするために使用する）
	 */
	@PageScope
	public boolean selectedGoodsAddFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090B9Logic hmma090B9Logic;

	/**
	 * 部門全体
	 */
	public static final int SECTION_ALL = -1;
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

		//店舗の設定
		if (this.tenpoGroupItems == null) {
			this.tenpoGroupItems = this.tenpoGroupLogic.getTenpoGroupLis(
					this.hansokuUserDto.getCompanyCd(),
					this.hansokuUserDto.getHaUserId(), true, true, true);
		}

    	//スタッフリストの作成
    	initStaffList();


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

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * スタッフリストの作成
	 */
	private void initStaffList() {

    	if (this.hansokuUserItems != null) {
    		this.hansokuUserItems.clear();
    	}
    	if (this.goodsSectionDtoItems != null) {
    		this.goodsSectionDtoItems.clear();
    	}
    	if (this.selectedGoodsSectionItems != null) {
    		this.selectedGoodsSectionItems.clear();
    	}
    	this.selectedHansokuUserDto = null;

    	if (this.selectedGoodsSectionItems == null) {
    		this.selectedGoodsSectionItems = new ArrayList<GoodsSectionDto>();
    	}

		//スタッフ一覧
		this.hansokuUserItems = this.hmma090B9Logic.getHansokuUserList(this.getHansokuUserDto().getCompanyCd(), this.tenpoGroup);

		//選択スタッフ
		if (this.targetHansokuUserDto != null) {
			for (HansokuUserDto hansokuUserDto : this.hansokuUserItems) {
				if (this.targetHansokuUserDto.getHaUserId().equals(hansokuUserDto.getHaUserId())) {
					//スタッフ一覧からデフォルト選択スタッフが渡された
					this.selectedHansokuUserDto = hansokuUserDto;
					break;
				}
			}
			//デフォルト選択スタッフが無い場合はリストの先頭スタッフを選択
			if (this.selectedHansokuUserDto == null) {
        		if (this.hansokuUserItems != null && this.hansokuUserItems.size() > 0) {
        			this.selectedHansokuUserDto = this.hansokuUserItems.get(0);
        		}
			}
		} else {

    		if (this.hansokuUserItems != null && this.hansokuUserItems.size() > 0) {
    			this.selectedHansokuUserDto = this.hansokuUserItems.get(0);
    		}
		}

		if (this.selectedHansokuUserDto == null) {
			return;
		}

		//部門一覧
		this.goodsSectionDtoItems = this.hmma090B9Logic.getGoodsSectionItems(this.getHansokuUserDto().getCompanyCd());
		if (this.goodsSectionDtoItems != null && this.goodsSectionDtoItems.size() > 0) {
			//部門全体
			GoodsSectionDto goodsSectionDto = new GoodsSectionDto();
        	goodsSectionDto.setSectionCd(-1);
        	goodsSectionDto.setCompanyCd(this.getHansokuUserDto().getCompanyCd());
        	goodsSectionDto.setSectionName("すべて");
        	goodsSectionDto.setDspOrder(0);
        	this.goodsSectionDtoItems.add(0, goodsSectionDto);
		}

		//スタッフに紐付く部門
		this.selectedHansokuUserDto.setSelectedGoodsSectionItems(staffSelectedGoodsSectionItems());
		this.selectedGoodsSectionItems = this.selectedHansokuUserDto.getSelectedGoodsSectionItems();

		//部門一覧の選択
		for (GoodsSectionDto goodsSectionDto : this.goodsSectionDtoItems) {
			for (GoodsSectionDto selectGoodsSectionDto : this.selectedGoodsSectionItems) {
				if (goodsSectionDto.getSectionCd().equals(selectGoodsSectionDto.getSectionCd())) {
					goodsSectionDto.setSelectFlg(true);
					break;
				}
			}
		}

		//商品グループのスクロール位置の初期化
		this.goodsGroupScroll = 0;
		//商品のスクロール位置の初期化
		this.goodsScroll = 0;
		//選択済み商品のスクロール位置の初期化
		this.selectedGoodsScroll = 0;
		//選択済み商品追加フラグオフ
		this.selectedGoodsAddFlg = false;
	}

	/**
	 * スタッフに紐付く部門
	 */
	private List<GoodsSectionDto> staffSelectedGoodsSectionItems() {

		List<GoodsSectionDto> addGoodsSectionDtoList = new ArrayList<GoodsSectionDto>();
		List<GoodsSectionStaffDto> goodsSectionStaffDtoList = this.hmma090B9Logic.getStaffSection(this.getHansokuUserDto().getCompanyCd(), this.selectedHansokuUserDto.getHaUserId());
		if (goodsSectionStaffDtoList != null) {
    		for (GoodsSectionStaffDto goodsSectionStaffDto : goodsSectionStaffDtoList) {
    			for (GoodsSectionDto goodsSectionDto : this.goodsSectionDtoItems) {
    				if (goodsSectionStaffDto.getSectionCd().equals(goodsSectionDto.getSectionCd())) {
    					addGoodsSectionDtoList.add(goodsSectionDto.clone());
    					break;
    				}
    			}
    		}
		}

		//部門全体
		if (this.selectedHansokuUserDto.isAllSectionAttacheFlg()) {
			if (this.goodsSectionDtoItems != null && this.goodsSectionDtoItems.size() > 0 && SECTION_ALL == this.goodsSectionDtoItems.get(0).getSectionCd()) {
				addGoodsSectionDtoList.add(this.goodsSectionDtoItems.get(0).clone());
			}
		}

		return addGoodsSectionDtoList;
	}

	/**
	 * スタッフ選択
	 * @return
	 */
	public Class<?> doSelectHansokuUser(){

		//選択されたスタッフを取得する
		this.selectedHansokuUserDto = this.hansokuUserItems.get(this.hansokuUserIndex);

		//スタッフに紐付く部門
		if (this.selectedHansokuUserDto.getSelectedGoodsSectionItems() == null) {
			this.selectedHansokuUserDto.setSelectedGoodsSectionItems(staffSelectedGoodsSectionItems());
		}
		this.selectedGoodsSectionItems = this.selectedHansokuUserDto.getSelectedGoodsSectionItems();

		//部門の選択
		for (GoodsSectionDto goodsSectionDto : this.goodsSectionDtoItems) {
			boolean selectFlg = false;
			for (GoodsSectionDto selectGoodsSectionDto : this.selectedGoodsSectionItems) {
				if (goodsSectionDto.getSectionCd().equals(selectGoodsSectionDto.getSectionCd()) && !selectGoodsSectionDto.isDelFlg()) {
					selectFlg = true;
					break;
				}
			}
			goodsSectionDto.setSelectFlg(selectFlg);
		}

		//商品スクロール位置を初期化
		this.goodsScroll = 0;

		return null;
	}

	/**
	 * 部門選択
	 * @return
	 */
	public Class<?> doSelectGoodsSection(){

		GoodsSectionDto selectGoodsSectionDto = this.goodsSectionDtoItems.get(this.goodsSectionDtoIndex).clone();

		//選択済みの場合何もしない
		if(selectGoodsSectionDto.isSelectFlg()) return null;

		//部門全体が選択済みなら終了
		if (this.selectedHansokuUserDto.isAllSectionAttacheFlg()) {
			return null;
		}

		selectGoodsSectionDto.setAddFlg(true);
		selectGoodsSectionDto.setDelFlg(false);

		//部門全体
		if (SECTION_ALL == selectGoodsSectionDto.getSectionCd()) {

    		//スタッフに部門全体を設定
			this.selectedHansokuUserDto.setAllSectionAttacheFlg(true);

    		//部門の選択解除
			for (GoodsSectionDto goodsSectionDto : this.selectedHansokuUserDto.getSelectedGoodsSectionItems()) {
        		goodsSectionDto.setAddFlg(false);
        		goodsSectionDto.setDelFlg(true);
			}
    		for(GoodsSectionDto goodsSectionDto : this.goodsSectionDtoItems){
				goodsSectionDto.setSelectFlg(false);
    		}
		}

		//選択された部門を選択済み部門一覧に追加する
		for (GoodsSectionDto goodsSectionDto : this.selectedHansokuUserDto.getSelectedGoodsSectionItems()) {
			//リストにあれば削除（削除したものが残ってる）
			if (goodsSectionDto.getSectionCd().equals(selectGoodsSectionDto.getSectionCd())) {
				this.selectedHansokuUserDto.getSelectedGoodsSectionItems().remove(goodsSectionDto);
				break;
			}
		}
		this.selectedHansokuUserDto.getSelectedGoodsSectionItems().add(selectGoodsSectionDto);

		this.selectedGoodsSectionItems = this.selectedHansokuUserDto.getSelectedGoodsSectionItems();

		//選択済みにする
		this.goodsSectionDtoItems.get(this.goodsSectionDtoIndex).setSelectFlg(true);

		//選択済み部門追加フラグをオンにする（画面表示時に選択済み商品が最下部にスクロールする）
		this.selectedGoodsAddFlg = true;

		return null;
	}

	/**
	 * 選択済み部門の削除
	 * @return
	 */
	public Class<?> doDeleteGoodsSection(){

		//選択された選択済み部門を取得
		GoodsSectionDto delGoodsSection  = this.selectedGoodsSectionItems.get(this.selectedGoodsSectionIndex);

		//部門全体
		if (SECTION_ALL == delGoodsSection.getSectionCd()) {
			this.selectedHansokuUserDto.setAllSectionAttacheFlg(false);
		}

		//現在表示中の部門に削除する部門がある場合、選択済みを解除する
		for(GoodsSectionDto goodsSectionDto : this.goodsSectionDtoItems){
			if(goodsSectionDto.getSectionCd().equals(delGoodsSection.getSectionCd())){
				goodsSectionDto.setSelectFlg(false);
				break;
			}
		}

		//選択済み一覧から削除する
		//this.selectedGoodsSectionItems.remove(delGoodsSection);
		delGoodsSection.setAddFlg(false);
		delGoodsSection.setDelFlg(true);

		for (GoodsSectionDto goodsSectionDto : this.selectedHansokuUserDto.getSelectedGoodsSectionItems()) {
			if (delGoodsSection.getSectionCd().equals(goodsSectionDto.getSectionCd())) {
				//this.selectedHansokuUserDto.getSelectedGoodsSectionItems().remove(goodsSectionDto);
        		goodsSectionDto.setAddFlg(false);
        		goodsSectionDto.setDelFlg(true);
				break;
			}
		}

		return null;

	}

	/**
	 * 部門未選択
	 *
	 * @return
	 */
	public boolean isDeleteGoodsSection() {
		return this.selectedGoodsSectionItems.get(this.selectedGoodsSectionIndex).isDelFlg();
	}

	/**
	 * 保存ボタン
	 * @return
	 */
	public Class<?> doUpdate(){

		this.hmma090B9Logic.update(this.getHansokuUserDto().getCompanyCd(), this.hansokuUserItems, this.getHansokuUserDto().getHaUserId());
		FacesMessageUtil.addInfoMessage("Iapp000b");

		return null;
	}

	/**
	 * 所属店舗検索
	 * @return
	 */
	public Class<?> doSerchTenpo(){

		this.targetHansokuUserDto = null;

    	//スタッフリストの作成
    	initStaffList();

		return null;
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ（商品グループ）
	 * @return　cssのクラス名
	 */
	public String getHansokuUserRowStyleClass(){

		if(this.hansokuUserItems.get(this.hansokuUserIndex).getHaUserId().equals(this.selectedHansokuUserDto.getHaUserId())) return "goodsGroupSelected";

		return (this.hansokuUserIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * スタッフの選択
	 */
	public String getdoSelectHansokuUserLinkOnclick() {

		return "linkSubmit('includeChildBody:hmma090B9Form:hansokuUserItems:" + this.hansokuUserIndex + ":doSelectHansokuUser')";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ（商品）
	 * @return　cssのクラス名
	 */
	public String getGoodsSectionRowStyleClass(){

		if(this.goodsSectionDtoItems.get(this.goodsSectionDtoIndex).isSelectFlg()) return "goodsSelected";

		return (this.goodsSectionDtoIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * 部門の選択
	 */
	public String getdoSelectGoodsSectionLinkOnclick(){

		//選択済みの商品は押せないようにする
		if(this.goodsSectionDtoItems.get(this.goodsSectionDtoIndex).isSelectFlg()) return null;

		return "linkSubmit('includeChildBody:hmma090B9Form:goodsSectionDtoItems:" + this.goodsSectionDtoIndex+ ":doSelectGoodsSection')";
	}

	/**
	 * 選択済み部門の選択
	 */
	public String getdoDeleteGoodsSectionLinkOnclick(){

		return "linkSubmit('includeChildBody:hmma090B9Form:selectedGoodsSectionItems:" + this.selectedGoodsSectionIndex + ":doDeleteGoodsSection')";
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

	/**
	 * 選択済み部門の有無
	 * @return
	 */
	public boolean isExistsSelectedGoodsSection(){
		if(this.selectedGoodsSectionItems!= null && this.selectedGoodsSectionItems.size() > 0){
			boolean existsFlg = false;
			for (GoodsSectionDto goodsSectionDto : this.selectedGoodsSectionItems) {
				if (!goodsSectionDto.isDelFlg()) {
					existsFlg = true;
					break;
				}
			}
			return existsFlg;
		}else{
			return false;
		}
	}

}
