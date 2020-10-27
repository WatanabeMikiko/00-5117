package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.RepHmma021g0SummaryGroupDto;
import jp.co.groony.hm.dto.RepHmma021g0SummaryGroupMappingDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 店舗来店集計表設定
 * @author h.takahashi
 */
public class Hmma090L2Page extends Hmma090Page {

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * グループ名
	 */
	@PageScope
	@Required(target="doInsert")
	public String insGroupName;

	/**
	 * 詳細区分(1:診療詳細、2:商品グループ)
	 */
	@PageScope
	@Required(target="doInsert")
	public String insDetailKbn;

	/**
	 * 並び順
	 */
	@Required(target="doInsert")
	@NumberLength(integralMax=3, target="doInsert")
	@PageScope
	public Integer insDspOrder;


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 店舗来店集計表－集計グループ一覧
	 */
	@SubapplicationScope
	public List<RepHmma021g0SummaryGroupDto> summaryGroupItems;

	/**
	 * 店舗来店集計表－集計グループ一覧 インデックス
	 */
	@PageScope
	public Integer summaryGroupIndex;

	/**
	 * グループコード
	 */
	@PageScope
	public Integer groupCd;

	/**
	 * グループ名
	 */
	@Required(target="doUpdate")
	@PageScope
	public String groupName;

	/**
	 * 詳細区分(1:診療詳細、2:商品グループ)
	 */
	@Required(target="doUpdate")
	@PageScope
	public String detailKbn;

	/**
	 * 並び順
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=3, target="doUpdate")
	@PageScope
	public Integer dspOrder;

	/**
	 * 商品グループ一覧
	 */
	@PageScope
	public List<GoodsGroupDto> goodsGroupItems;

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;

	/**
	 * 店舗来店集計表－集計グループ一覧
	 */
	@SubapplicationScope
	public List<RepHmma021g0SummaryGroupMappingDto> summaryGroupMappingItems;

	/**
	 * 店舗来店集計表－集計グループ一覧 インデックス
	 */
	@PageScope
	public Integer summaryGroupMappingIndex;

	/**
	 * 商品グループ名
	 */
	@PageScope
	public boolean mappingFlg;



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
	 * 画面ロジック
	 */
	public transient Hmma090L2Logic hmma090L2Logic;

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

		insDetailKbn = HmConst.SUMMARY_GROUP_DETAIL_KBN_MEDICAL_DETAILS;
		
		// 店舗来店集計表－集計グループ一覧設定
		this.summaryGroupItems = this.hmma090L2Logic.getSummaryGroupItems(this);
		
		// 商品グループ一覧設定
		this.goodsGroupItems = this.hmma090L2Logic.getGoodsGroupItems(this);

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
	private void setAuthority() {

	}

	/**
	 * 追加ボタンクリック
	 * @return
	 */
	public Class<?> doInsert(){

		hmma090L2Logic.insSummaryGroup(this);

		this.insGroupName = null;
		this.insDetailKbn = HmConst.SUMMARY_GROUP_DETAIL_KBN_MEDICAL_DETAILS;
		this.insDspOrder = null;

		// 店舗来店集計表－集計グループ一覧再取得
		this.summaryGroupItems = this.hmma090L2Logic.getSummaryGroupItems(this);

		return null;
	}

	/**
	 * 更新ボタンクリック
	 * @return
	 */
	public Class<?> doUpdate() {

		for (RepHmma021g0SummaryGroupDto dto : this.summaryGroupItems) {
			//更新
			this.hmma090L2Logic.updSummaryGroup(dto, this.getHansokuUserDto());
		}

		// 店舗来店集計表－集計グループ一覧再取得
		this.summaryGroupItems = this.hmma090L2Logic.getSummaryGroupItems(this);

		return null;
	}

	/**
	 * 削除ボタンクリック
	 * @return
	 */
	public Class<?> doDelete() {

		//削除
		this.hmma090L2Logic.delSummaryGroup(this.summaryGroupItems.get(this.summaryGroupIndex));

		// 店舗来店集計表－集計グループ一覧再取得
		this.summaryGroupItems = this.hmma090L2Logic.getSummaryGroupItems(this);

		return null;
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
	 * 削除ボタンオンクリックイベント
	 * @return
	 */
	public String getMappingFlgOnclick() {
		return 	"linkSubmit('includeChildBody:hmma090L2Form:summaryGroupItems:" + this.summaryGroupIndex + "summaryGroupMappingItems:" + this.summaryGroupMappingIndex + ":doCheck');";
	}

	/**
	 * 削除ボタンオンクリックイベント
	 * @return
	 */
	public String getDoDeleteLinkOnclick() {
		return 	"linkSubmit('includeChildBody:hmma090L2Form:summaryGroupItems:" + this.summaryGroupIndex + ":doDelete');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ（対応不可能商品）
	 * @return　cssのクラス名
	 */
	public String getHelprowsStyleClass() {
		return (this.summaryGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * 集計グループ－詳細区分－診療詳細のValue
	 */
	public String getInsDetailKbn1Value(){

		return HmConst.SUMMARY_GROUP_DETAIL_KBN_MEDICAL_DETAILS;
	}

	/**
	 * 集計グループ－詳細区分－商品グループのValue
	 */
	public String getInsDetailKbn2Value(){

		return HmConst.SUMMARY_GROUP_DETAIL_KBN_GOODS_GROUP;
	}

	/**
	 * 集計グループ－詳細区分－診療詳細のValue
	 */
	public String getDetailKbn1Value(){

		return HmConst.SUMMARY_GROUP_DETAIL_KBN_MEDICAL_DETAILS;
	}

	/**
	 * 集計グループ－詳細区分－商品グループのValue
	 */
	public String getDetailKbn2Value(){

		return HmConst.SUMMARY_GROUP_DETAIL_KBN_GOODS_GROUP;
	}

}
