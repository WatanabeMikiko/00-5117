/**
 * 商品管理－作業時間
 */
package jp.co.groony.hm.web.hmma.hmma024;


import java.io.IOException;
import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsGroupDto;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 作業時間
 * @author abe
 *
 */
public class Hmma02415Page extends Hmma024Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02415Logic hmma02415Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02415";

	/**
	 * オフィス名
	 */
	@PageScope
	public String ofName;

	/**
	 * 表示用オフィス名
	 */
	@PageScope
	public String ofNameDisp;

	/**
	 * 商品明細リストIndex
	 */
	@PageScope
	public int goodsDetailsIndex;

	/**
	 * 作業時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp workingHours;

	/**
	 * 作業時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp gddLastReservationTime;

	/**
	 * 商品グループ作業時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp groupWorkingHours;

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String groupName;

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

		// 画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//商品情報の取得
		this.goodsDto4Upd =
			this.goodsLogic.selGoodsById(this.getHansokuUserDto().getCompanyCd(), this.goodsId);

		this.goodsName = this.goodsDto4Upd.getGdsGoodsName();

		GoodsGroupDto goodsGroupDto = this.hmma02415Logic.selectGoodsGroupWorkingHours(this.getHansokuUserDto().getCompanyCd(), this.goodsDto4Upd.getGdsGoodsGroup());
		this.groupWorkingHours = goodsGroupDto.getWorkingHours();
		this.groupName = goodsGroupDto.getGoodsGroupName();

		//商品詳細情報の取得
		this.goodsDetailsItems =
			this.goodsLogic.selGoodsDetailsWorkingHoursByTenpoGroup(
					goodsDto4Upd.getCompanyCd(), goodsDto4Upd.getGdsGoodsId(), goodsDto4Upd.getGdsGoodsGroup(), goodsDto4Upd.getTenpoGroupNo());

		return null;
	}

	/**
	 * 描画前処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<?> prerender() throws IOException {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getGoodsDetailsrowClass() {

		String ret = (goodsDetailsIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;

		return ret;
	}
}
