package jp.co.groony.hm.web.hmma.hmma090;



import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.HansokuUserDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * スタッフ対応不可能商品選択
 * @author shirokawa
 */
public class Hmma09085Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * スタッフ名
	 */
	@PageScope
	public String staffName;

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
	@PageScope
	public List<GoodsDto> selectedGoodsItems;
	/**
	 * 選択済み商品 インデックス
	 */
	@PageScope
	public Integer selectedGoodsIndex;
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 販促ユーザDTO
	 */
	@SubapplicationScope
	public HansokuUserDto targetHansokuUserDto;
	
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
	public transient Hmma09085Logic hmma09085Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09085";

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
		
		if(this.targetHansokuUserDto == null) {
			return Hmma09081Page.class;
		} else {
			this.staffName = this.targetHansokuUserDto.getHaUserName();
		}
		
		//対応不可能商品リストの取得
		this.selectedGoodsItems = this.hmma09085Logic.getHaUserNotGoodsList(this.targetHansokuUserDto.getCompanyCd(), this.targetHansokuUserDto.getHaUserId());
		
		//商品グループ取得
		this.goodsGroupItems = this.hmma09085Logic.getGoodsGroupList(this.targetHansokuUserDto.getCompanyCd(), this.targetHansokuUserDto.getTenpoGroupNo());
		
		//商品グループが正常に取得されている場合
		if(this.goodsGroupItems != null && this.goodsGroupItems.size() > 0){
			//最初の商品グループを選択状態にする
			this.selectedGoodsGroup = this.goodsGroupItems.get(0).getGoodsGroup();
			//最初の商品グループの商品を取得する
			this.goodsItems = this.hmma09085Logic.getGoodsList(this.targetHansokuUserDto.getCompanyCd(), this.targetHansokuUserDto.getTenpoGroupNo(), this.selectedGoodsGroup, this.selectedGoodsItems);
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
		this.goodsItems = this.hmma09085Logic.getGoodsList(this.targetHansokuUserDto.getCompanyCd(), this.targetHansokuUserDto.getTenpoGroupNo(), this.selectedGoodsGroup, this.selectedGoodsItems);
		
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
		this.hmma09085Logic.updateHaUserNotGoods(this.targetHansokuUserDto.getCompanyCd(), this.targetHansokuUserDto.getHaUserId(), this.selectedGoodsItems, this.getHansokuUserDto().getHaUserId());
		
		//スタッフ設定画面へ戻る
		return Hmma09082Page.class;
		
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/
	
	/**
	 * スタッフ設定画面へ戻る
	 */
	public Class<?> doHmma09082(){
		return Hmma09082Page.class;
	}
	
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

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
		
		return "linkSubmit('includeChildBody:hmma09085Form:goodsGroupItems:" + this.goodsGroupIndex + ":doSelectGoodsGroup')";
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
		
		return "linkSubmit('includeChildBody:hmma09085Form:goodsItems:" + this.goodsIndex + ":doSelectGoods')";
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
		
		return "linkSubmit('includeChildBody:hmma09085Form:selectedGoodsItems:" + this.selectedGoodsIndex + ":doDeleteGoods')";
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

}
