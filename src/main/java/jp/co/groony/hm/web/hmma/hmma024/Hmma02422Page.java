/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;



import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MaterialDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 原材料名のメンテナンス
 * @author T.Anzawa
 *
 */
public class Hmma02422Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 順序（追加用）
	 */
	@Required(target="doInsert")
	@NumberLength(integralMax=9, target="doInsert")
	@PageScope
	public Integer matDispOrderForIns;
	/**
	 * 原材料名（追加用）
	 */
	@Required(target="doInsert")
	@Length(maximum=100, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	@PageScope
	public String matMaterialNameForIns;
	/**
	 * 原材料グループコード（追加用）
	 */
	@Required(target="doInsert")
	@PageScope
	public String matMaterialGroupForIns;

	/**
	 * 原材料リストインデックス
	 */
	@PageScope
	public int materialIndex;
	/**
	 * 原材料リスト
	 */
	@PageScope
	public List<MaterialDto> materialItems;
	/**
	 * 原材料リスト項目（原材料コード）
	 */
	@PageScope
	public Integer matMaterialCd;
	/**
	 * 原材料リスト項目（原材料名）
	 */
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	@PageScope
	public String matMaterialName;
	/**
	 * 原材料リスト項目（順序）
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	@PageScope
	public Integer matDispOrder;
	/**
	 * 原材料リスト項目（原材料グループ）
	 */
	@Required(target="doUpdate")
	@PageScope
	public String matMaterialGroup;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 *　原材料グループ ドロップダウンリスト（追加用）
	 */
	@PageScope
	public List<FormListDto> matMaterialGroupForInsItems;
	/**
	 *　原材料グループ ドロップダウンリスト
	 */
	@PageScope
	public List<FormListDto> matMaterialGroupItems;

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
	public transient Hmma02422Logic hmma02422Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02422";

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
			this.hmma02422Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//原材料グループ ドロップダウンリスト（追加用）の設定
		this.matMaterialGroupForInsItems = this.hmCommonLogic.getFormList(this.getHansokuUserDto().getCompanyCd(), HmConst.HCD_MATERIAL_GROUP);

		//原材料グループ ドロップダウンリストの設定
		this.matMaterialGroupItems = this.hmCommonLogic.getFormList(this.getHansokuUserDto().getCompanyCd(), HmConst.HCD_MATERIAL_GROUP);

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

		//原材料リストの取得
		this.materialItems = this.hmma02422Logic.selMaterialList(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * 追加
	 */
	public Class doInsert(){

		//登録
		this.hmma02422Logic.insMaterial(this);

		//入力項目の初期化
		this.matDispOrderForIns = null;
		this.matMaterialNameForIns = null;

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() {

		//原材料リストの取得
		List<MaterialDto> tempMaterialItems = this.hmma02422Logic.selMaterialList(this.getHansokuUserDto().getCompanyCd());

		//変更されている場合のみ更新
		for(MaterialDto material : this.materialItems){
			//同一エントリを検索する
			for(MaterialDto tempMaterial : tempMaterialItems){
				if(	material.getCompanyCd().equals(tempMaterial.getCompanyCd()) &&
					material.getMatMaterialCd().equals(tempMaterial.getMatMaterialCd()) )
				{
					//変更されている場合更新する
					if(!(material.getMatMaterialGroup().equals(tempMaterial.getMatMaterialGroup()) &&
						material.getMatMaterialName().equals(tempMaterial.getMatMaterialName()) &&
						material.getMatDispOrder().equals(tempMaterial.getMatDispOrder()) &&
						material.getRegUser().equals(tempMaterial.getRegUser()) &&
						material.getRegDate().equals(tempMaterial.getRegDate()) &&
						material.getUpdUser().equals(tempMaterial.getUpdUser()) &&
						material.getTimestamp().equals(tempMaterial.getTimestamp()) ))
					{
						//更新
						this.hmma02422Logic.updMaterial(material, this.getHansokuUserDto());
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
	 * @throws Exception
	 */
	public Class doDelete() throws Throwable {

		//削除
		this.hmma02422Logic.delMaterial(this.materialItems.get(this.materialIndex));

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
	public String getMatrowStyleClass() {
		return (this.materialIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * 削除
	 * @author shimajiri;2010/07/26
	 * @return
	 */
	public String getdeleteLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma09022Form:materialItems:"+this.materialIndex+":doDelete');";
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
