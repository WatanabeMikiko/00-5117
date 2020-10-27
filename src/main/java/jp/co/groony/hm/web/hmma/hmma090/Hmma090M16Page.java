package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.RankUpPatientRegistrationCardDto;
import jp.co.groony.util.GrStr;

public class Hmma090M16Page extends Hmma090Page {

	/**
	 * 商品グループ
	 */
	@PageScope
	public List<GoodsGroupDto> goodsGroupItems;
	/**
	 * 商品グループ インデックス
	 */
	@PageScope
	public Integer goodsGroupIndex;
	/**
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;

	/**
	 * 商品
	 */
	@PageScope
	public List<GoodsDto> goodsItems;
	/**
	 * 商品 インデックス
	 */
	@PageScope
	public Integer goodsIndex;
	/**
	 * 商品名 （選択済み商品でも同じGoodsDtoを使用しているため使用される）
	 */
	@PageScope
	public String gdsGoodsName;

	/**
	 * 選択済み商品
	 */
	@SubapplicationScope
	public List<GoodsDto> selectedGoodsItems;
	/**
	 * 選択済み商品 インデックス
	 */
	@PageScope
	public Integer selectedGoodsIndex;

	/**
	 * 選択した商品グループ
	 */
	@PageScope
	public String selectedGoodsGroup;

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
	 * priorityOrderForIns
	 */
	@SubapplicationScope
	public Integer priorityOrderForIns;

	 /**
	  *  選択店舗グループ名
	 */
	@SubapplicationScope
	public String selectInsTenpoGroupName;

	/**
	 * 店舗リスト
	 */
	@SubapplicationScope
	public List<FormListDto> insTenpoGroupItems;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String insTenpoGroup;

	/**
	 * templateImgeFile
	 */
	@SubapplicationScope
	public UploadedFile templateImgeFile;

	/**
	 * rankUpPatientCardImg
	 */
	@SubapplicationScope
	public UploadedFile rankUpPatientCardImg;

	/**
	 * ruprcImage
	 */
	@SubapplicationScope
	public UploadedFile ruprcImage;

	/**
	 * templateImgeUrl
	 */
	@SubapplicationScope
	public String templateImgeUrl;

	/**
	 * templateImgeDisplayFlg
	 */
	@SubapplicationScope
	public boolean templateImgeDisplayFlg = false;

	/**
	 * rankUpPatientCardItems
	 */
	@SubapplicationScope
	public List<RankUpPatientRegistrationCardDto> rankUpPatientCardItems;

	/**
	 * rankUpPatientCardIndex
	 */
	@SubapplicationScope
	public int rankUpPatientCardIndex;

	/**
	 * 自分を除いた親店舗グループ格納リスト
	 */
	@SubapplicationScope
	public List<Integer> parentTenpoGroupList;

	/**
	 * 自分を含めた子店舗グループ格納リスト
	 */
	@SubapplicationScope
	public List<Integer> childTenpoGroupList;

	/**
	 * tenpoGroupNameDisp
	 */
	@SubapplicationScope
	public String tenpoGroupNameDisp;

	/**
	 * ruprcPriority
	 */
	@SubapplicationScope
	public Integer ruprcPriority;

	/**
	 * goodsIdItems
	 */
	@SubapplicationScope
	public List<String> goodsIdItems;

	/**
	 * goodsNameItems
	 */
	@SubapplicationScope
	public List<String> goodsNameItems;

	/**
	 * schRuprcNo
	 */
	@SubapplicationScope
	public Integer schRuprcNo;

	/**
	 * rankupEditDto
	 */
	@SubapplicationScope
	public RankUpPatientRegistrationCardDto rankupEditDto;

	/**
	 * goodsEditFlag
	 */
	@SubapplicationScope
	public boolean goodsEditFlag;

	/**
	 * selectedGoodsItemsBackup
	 */
	@SubapplicationScope
	public List<GoodsDto> selectedGoodsItemsBackup;
	/**
	 * 選択済み商品追加フラグ（最下部にスクロールするために使用する）
	 */
	@PageScope
	public boolean selectedGoodsAddFlg;

	/**
	 * hmma090M16Logic
	 */
	public transient Hmma090M16Logic hmma090M16Logic;

	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//対応不可能商品リストの取得
		if(schRuprcNo != null && schRuprcNo != 0) {
			this.rankupEditDto = this.rankUpPatientCardItems.get(this.rankUpPatientCardIndex);

			if(this.rankupEditDto != null && !this.rankupEditDto.getRuprcNo().equals(schRuprcNo) && !this.rankupEditDto.isEditFlag()) {
				this.selectedGoodsItems = this.hmma090M16Logic.getSelectedGoodsByRuprc(this.hansokuUserDto.getCompanyCd(), this.schRuprcNo);
			}else {
				this.selectedGoodsItems = this.rankupEditDto.getGoodsList();
			}

		}else if(this.selectedGoodsItems == null){
			this.selectedGoodsItems = new ArrayList<GoodsDto>();
		}

		this.selectedGoodsItemsBackup = this.selectedGoodsItems;

		//商品グループ取得
		this.goodsGroupItems = this.hmma090M16Logic.getGoodsGroupList(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getTenpoGroupNo());

		//商品グループが正常に取得されている場合
		if(this.goodsGroupItems != null && this.goodsGroupItems.size() > 0){
			//最初の商品グループを選択状態にする
			this.selectedGoodsGroup = this.goodsGroupItems.get(0).getGoodsGroup();
			//最初の商品グループの商品を取得する
			this.goodsItems = this.hmma090M16Logic.getGoodsList(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getTenpoGroupNo(), this.selectedGoodsGroup, this.selectedGoodsItems);
		}else{
			//商品グループが無い時、商品に空のリストを入れる
			this.goodsItems = new ArrayList<GoodsDto>();
		}

		//商品グループのスクロール位置の初期化
		this.goodsGroupScroll = 0;
		//商品のスクロール位置の初期化
		this.goodsScroll = 0;
		//選択済み商品のスクロール位置の初期化
		this.selectedGoodsScroll = 0;
		//選択済み商品追加フラグオフ
		this.selectedGoodsAddFlg = false;

		this.hmma090M16Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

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
	 * 商品グループ選択
	 * @return
	 */
	public Class<?> doSelectGoodsGroup(){

		//選択された商品グループを取得する
		this.selectedGoodsGroup = this.goodsGroupItems.get(this.goodsGroupIndex).getGoodsGroup();

		//商品一覧を取得
		this.goodsItems = this.hmma090M16Logic.getGoodsList(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getTenpoGroupNo(), this.selectedGoodsGroup, this.selectedGoodsItems);

		//商品スクロール位置を初期化
		this.goodsScroll = 0;

		return null;
	}

	/**
	 * 商品選択
	 * @return
	 */
	public Class<?> doSelectGoods(){

		//選択済みの場合何もしない（削除フラグを代用）
		if(this.goodsItems.get(this.goodsIndex).isDelflg()) return null;

		//選択された商品を選択済み商品一覧に追加する
		this.selectedGoodsItems.add(this.goodsItems.get(this.goodsIndex));

		//選択済みにする（削除フラグを代用）
		this.goodsItems.get(this.goodsIndex).setDelflg(true);

		//選択済み商品追加フラグをオンにする（画面表示時に選択済み商品が最下部にスクロールする）
		this.selectedGoodsAddFlg = true;

		return null;
	}

	/**
	 * 選択済み商品の選択（削除）
	 * @return
	 */
	public Class<?> doDeleteGoods(){

		//選択された選択済み商品を取得
		GoodsDto delGoods  = this.selectedGoodsItems.get(this.selectedGoodsIndex);

		//現在表示中の商品に削除する商品がある場合、選択済みを解除する（削除フラグを代用）
		for(GoodsDto goods : this.goodsItems){
			if(goods.getGdsGoodsId().equals(delGoods.getGdsGoodsId())){
				goods.setDelflg(false);
				break;
			}
		}

		//選択済み一覧から削除する
		this.selectedGoodsItems.remove(delGoods);

		return null;

	}

	/**
	 * 商品のすべて選択
	 * @return
	 */
	public Class<?> doAllSelectGoods(){

		//表示中の商品すべてに対して選択処理を行う
		for(GoodsDto goods : this.goodsItems){
			//選択済みの場合何もしない（削除フラグを代用）
			if(goods.isDelflg()) continue;

			//選択済み商品に追加する
			this.selectedGoodsItems.add(goods);

			//選択済みにする（削除フラグを代用）
			goods.setDelflg(true);
		}

		//選択済み商品追加フラグをオンにする（画面表示時に選択済み商品が最下部にスクロールする）
		this.selectedGoodsAddFlg = true;

		return null;
	}

	/**
	 * 選択済み商品のすべて解除
	 * @return
	 */
	public Class<?> doAllDeleteGoods(){

		//現在表示中の商品の選択済みを解除する（削除フラグを代用）
		//※元々未選択の商品も含まれている可能性があるが最終的にすべて未選択となるため全商品に対して行う（判別させると2重ループになりパフォーマンスが悪くなる）
		for(GoodsDto goods : this.goodsItems){
			goods.setDelflg(false);
		}

		//選択済み一覧をすべて削除する
		this.selectedGoodsItems.clear();

		//選択済み商品スクロール位置を初期化
		this.selectedGoodsScroll = 0;

		return null;

	}

	/**
	 * 保存ボタン
	 * @return
	 */
	public Class<?> doUpdate(){

		//スタッフ対応不可能商品の更新
		this.updateRankupPatientRegistrationCardGoods( );

		//スタッフ設定画面へ戻る
		return Hmma090M15Page.class;

	}

	/**
	 * updateRankupPatientRegistrationCardGoods
	 * @param companyCd
	 * @param selectedGoodsList
	 */
	public void updateRankupPatientRegistrationCardGoods() {
		if (this.selectedGoodsItems != null && this.selectedGoodsItems.size() > 0) {

			/*
			 * Redirected for individual tenpo edit
			 */
			if (goodsEditFlag) {
				this.rankupEditDto = this.rankUpPatientCardItems.get(this.rankUpPatientCardIndex);
				if (this.rankupEditDto != null) {
					this.rankupEditDto.setGoodsList(selectedGoodsItems);
					StringBuffer sbGoodsName = new StringBuffer("");
					for (GoodsDto goodsDto : this.rankupEditDto.getGoodsList()) {

						if (GrStr.isBlank(sbGoodsName.toString())) {
							sbGoodsName.append(goodsDto.getGdsGoodsName());
						} else {
							sbGoodsName.append(", ").append(goodsDto.getGdsGoodsName());
						}


					}
					this.rankupEditDto.setGoodsName(sbGoodsName.toString());
					this.goodsIdItems = null;
					this.goodsNameItems = null;
				}else {

					throw new SRuntimeException("ランクアップ診察券対象チケットを選択してください。");
				}
			} else {
				/*
				 * Redirected from bulk setting section
				 */
				this.createGoodsInsertData(this.selectedGoodsItems);

			}

		}else {
			/*
			 * Reset when no goods are selected
			 */
			this.goodsIdItems = null;
			this.goodsNameItems = null;
			throw new SRuntimeException("ランクアップ診察券対象チケットを選択してください。");
		}
	}

	/**
	 * Set goodsId and goodsName lists
	 * @param goodsList
	 */
	private void createGoodsInsertData(List<GoodsDto> goodsList) {
		this.goodsIdItems =  new ArrayList<String>();
		this.goodsNameItems =new ArrayList<String>() ;


			for (GoodsDto goodsDto : goodsList) {
				this.goodsIdItems.add(goodsDto.getGdsGoodsId());
				this.goodsNameItems.add(goodsDto.getGdsGoodsName());

			}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ（商品グループ）
	 * @return　cssのクラス名
	 */
	public String getGoodsGroupRowStyleClass(){

		if(this.goodsGroupItems.get(this.goodsGroupIndex).getGoodsGroup().equals(this.selectedGoodsGroup)) return "goodsGroupSelected";

		return (this.goodsGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}


	/**
	 * 商品グループの選択
	 */
	public String getdoSelectGoodsGroupLinkOnclick() {

		return "linkSubmit('includeChildBody:hmma090M16Form:goodsGroupItems:" + this.goodsGroupIndex + ":doSelectGoodsGroup')";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ（商品）
	 * @return　cssのクラス名
	 */
	public String getGoodsRowStyleClass(){

		if(this.goodsItems.get(this.goodsIndex).isDelflg()) return "goodsSelected";

		return (this.goodsIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * 商品の選択
	 */
	public String getdoSelectGoodsLinkOnclick(){

		//選択済みの商品は押せないようにする（削除フラグを代用）
		if(this.goodsItems.get(this.goodsIndex).isDelflg()) return null;

		return "linkSubmit('includeChildBody:hmma090M16Form:goodsItems:" + this.goodsIndex + ":doSelectGoods')";
	}

	/**
	 * 商品のアイコンのクラス指定
	 * @return
	 */
	public String getGoodsSalesKbnIconStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsItems.get(this.goodsIndex).getGdsSalesKbn())){
			return "icoItemTeq";
		}
		else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsItems.get(this.goodsIndex).getGdsSalesKbn())){
			return "icoItemGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsItems.get(this.goodsIndex).getGdsSalesKbn())){
			return "icoItemUses";
		}
		return "";
	}

	/**
	 * 選択済み商品の選択
	 */
	public String getdoDeleteGoodsLinkOnclick(){

		return "linkSubmit('includeChildBody:hmma090M16Form:selectedGoodsItems:" + this.selectedGoodsIndex + ":doDeleteGoods')";
	}

	/**
	 * 選択済み商品のアイコンのクラス指定
	 * @return
	 */
	public String getSelectedGoodsSalesKbnIconStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.selectedGoodsItems.get(this.selectedGoodsIndex).getGdsSalesKbn())){
			return "icoItemTeq";
		}
		else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.selectedGoodsItems.get(this.selectedGoodsIndex).getGdsSalesKbn())){
			return "icoItemGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.selectedGoodsItems.get(this.selectedGoodsIndex).getGdsSalesKbn())){
			return "icoItemUses";
		}
		return "";
	}


	/**
	 * 選択済み商品の有無
	 * @return
	 */
	public boolean isExistsSelectedGoods(){
		if(this.selectedGoodsItems != null && this.selectedGoodsItems.size() > 0){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * Redirect to Hmma090M15Page
	 * @return
	 */
	public Class<?> doBack(){

		if(!this.goodsEditFlag) {
			/*
			 * Restore previous selected goods
			 */
			this.selectedGoodsItems = this.selectedGoodsItemsBackup;
			this.createGoodsInsertData(this.selectedGoodsItems);
		}else {
			/*
			 * Reset goods data when redirection to
			 * current page is for individual tenpo group edit
			 */
			this.goodsIdItems = null;
			this.goodsNameItems = null;
		}

		return Hmma090M15Page.class;
	}

}
