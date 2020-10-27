package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.util.GrStr;

/**
 * 特定コースチケット売上分析設定画面
 * @author a.satou
 *
 */
public class Hmma024E2Page extends Hmma024Page {

	/**
	 * 画面ロジック
	 */
	public transient Hmma024E2Logic hmma024E2Logic;

	/**
	 * 店舗グループマッピング Dao
	 */
	public transient TenpoGroupMappingDao tenpoGroupMappingDao;
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 全てチェックフラグ
	 */
	@PageScope
	public boolean allChk;

	/**
	 * 選択したチケットの商品ID
	 */
	@PageScope
	public String ticketGoodsId;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * オフィス名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 表示用オフィス名
	 */
	@SubapplicationScope
	public String ofNameDisp;

	/**
	 * コースチケット名
	 */
	@SubapplicationScope
	public String goodsName;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma024E2";

	/**
	 * 特定コースチケットリスト
	 */
	@SubapplicationScope
	public List<PosSystemManageDto> posSystemManageItems;

	/**
	 * 特定コースチケットリストのインデックス
	 */
	public int posSystemManageIndex;

	/**
	 * オフィスコード
	 * 編集画面へ引き渡す
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 院内回数券ＭＡＸ商品ID一括フラグ(TRUE:一括、FALSE:店舗ごと)
	 */
	@SubapplicationScope
	public String ticketsMaxGoodsIdFlg;

	/**
	 * 一括設定用フラグ
	 */
	@SubapplicationScope
	public boolean allSetSW;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

//		//画面権限のチェック
//		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
//			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
//		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma024E2Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma024E2Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		//一括の場合 "0"、店舗ごとの場合"1"
		if(allSetSW){
			this.ticketsMaxGoodsIdFlg = "0";
		} else {
			this.ticketsMaxGoodsIdFlg = "1";
		}
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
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
	 * 商品の選択後に実行
	 * @return
	 */
	public Class<?> doSelectGoods() {

		if (GrStr.isBlank(ticketGoodsId)) {

			return null;
		}

		//商品の取得
		GoodsDto goodsDto = hmma024E2Logic.getGoodsIdDto(getHansokuUserDto().getCompanyCd(), ticketGoodsId);

    	//チケット名
    	goodsName = goodsDto.getGdsGoodsName();
    	//チケットID
    	goodsId = ticketGoodsId;
    	//商品グループ
    	goodsGroup = goodsDto.getGdsGoodsGroup();

		return null;
	}

	/**
	 * 登録
	 * @return
	 */
	public Class<?> doInsert() {

		//コースチケットの登録
		hmma024E2Logic.insertTicketsMaxGoodsId(this);

		return Hmma024E1Page.class;
	}
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * 編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma024E2LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma024E2Form:posSystemManageItems:" + this.posSystemManageIndex + ":doHmma024E2');";
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma024E2Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class doBack() {

		return Hmma024E1Page.class;
	}

	/**
	 * 使用回数算出-表示順の並び替え(店舗ごと)
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties="posSystemManageItems, posSystemManageIndex")
	public Class<?> doHmma024E2() {

		//使用回数算出-表示順の並び替え画面に遷移
		return Hmma024E2Page.class;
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
	 * チケットの選択有無
	 *
	 * @return
	 */
	public boolean isExistsGoodsId() {

		if (GrStr.isBlank(ticketGoodsId)) {
			return false;
		} else {
			return true;
		}
	}
}