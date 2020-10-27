/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;



import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CHanyouMastDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 原材料グループのメンテナンス
 * @author T.Anzawa
 *
 */
public class Hmma02421Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 順序（追加用）
	 */
	@Required(target="doInsert")
	@NumberLength(integralMax=9, target="doInsert")
	@PageScope
	public Integer dspOrderForIns;
	/**
	 * 原材料グループ名（追加用）
	 */
	@Required(target="doInsert")
	@Length(maximum=100, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	@PageScope
	public String itemNameForIns;

	/**
	 * 原材料グループリストインデックス
	 */
	public int materialGIndex;
	/**
	 * 原材料グループリスト
	 */
	@PageScope
	public List<CHanyouMastDto> materialGItems;
	/**
	 * 原材料グループリスト項目（原材料グループID）
	 */
	@PageScope
	public String itemCd;
	/**
	 * 原材料グループリスト項目（原材料グループ名）
	 */
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	@PageScope
	public String itemName;
	/**
	 * 原材料グループリスト項目（順序）
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	@PageScope
	public Integer dspOrder;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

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
	public transient Hmma02421Logic hmma02421Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02421";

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

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma02421Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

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

		//汎用マスタの取得
		this.materialGItems = this.hmma02421Logic.selCHanyouMastByHcd(this.getHansokuUserDto().getCompanyCd(), HmConst.HCD_MATERIAL_GROUP);

		return null;
	}

	/**
	 * 追加
	 */
	public Class doInsert(){

		//登録（汎用マスタ）
		this.hmma02421Logic.insCHanyouMast(this);

		//入力領域のクリア
		this.dspOrderForIns = null;
		this.itemNameForIns = null;

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() {

		//汎用マスタの取得
		List<CHanyouMastDto> tempMaterialGItems = this.hmma02421Logic.selCHanyouMastByHcd(this.getHansokuUserDto().getCompanyCd(), HmConst.HCD_MATERIAL_GROUP);

		//変更されている場合のみ更新
		for(CHanyouMastDto materialG : this.materialGItems){
			//同一エントリを検索する
			for(CHanyouMastDto tempMaterialG : tempMaterialGItems){
				if(	materialG.getCompanyCd().equals(tempMaterialG.getCompanyCd()) &&
					materialG.getHanyouCd().equals(tempMaterialG.getHanyouCd()) &&
					materialG.getItemCd().equals(tempMaterialG.getItemCd()))
				{
					//変更されている場合更新する
					if(!(materialG.getItemName().equals(tempMaterialG.getItemName()) &&
						materialG.getDspOrder().equals(tempMaterialG.getDspOrder()) &&
						materialG.getRegUser().equals(tempMaterialG.getRegUser()) &&
						materialG.getRegDate().equals(tempMaterialG.getRegDate()) &&
						materialG.getUpdUser().equals(tempMaterialG.getUpdUser()) &&
						materialG.getTimestamp().equals(tempMaterialG.getTimestamp()) ))
					{
						//更新
						this.hmma02421Logic.updCHanyouMast(materialG,this.getHansokuUserDto());
					}
					break;
				}
			}
		}

		return null;
	}

	/**
	 * 削除
	 * @return
	 */
	public Class doDelete() {

		//削除
		this.hmma02421Logic.delMaterialGroup(this.materialGItems.get(this.materialGIndex));

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/*----------------------------------------------*/
	/* 画面遷移メソッド								*/
	/*----------------------------------------------*/

	/**
	 * 商品一覧
	 * @return
	 */
	public Class doHmma02400() {

		return Hmma02400Page.class;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getMarowStyleClass() {
		return (this.materialGIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * 削除
	 * @author shimajiri;2010/07/26
	 * @return
	 */
	public String getdeleteLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma09021Form:materialGItems:"+this.materialGIndex+":doDelete');";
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
