package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PosSystemManageDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * レシート発行　設定
 * @author T.Ohuchi
 */
public class Hmma090B1Page extends Hmma090Page{
/*-----------------------------------------------*/
/*-画面入力項目									-*/
/*-----------------------------------------------*/

/*-----------------------------------------------*/
/*-画面表示項目									-*/
/*-----------------------------------------------*/
	/**
	 * 店舗インデックス
	 */
	@PageScope
	public int posSystemManageIndex;

	/**
	 * レシート発行設定リスト
	 */
	@PageScope
	public List<PosSystemManageDto> posSystemManageItems;

	/**
	 * レシート発行区分
	 */
	@PageScope
	@Required(target = "doSetPsmReceiptChangeKbn")
	public String receiptKbn;

	/**
	 * レシート発行区分リスト
	 */
	@PageScope
	public List<FormListDto> receiptKbnItems;

	/**
	 * レシート出力タイプ
	 */
	@PageScope
	@Required(target = "doSetPsmReceiptChangeKbn")
	public String psmReceiptOutputType;

	/**
	 * レシート出力タイプリスト
	 */
	@PageScope
	public List<FormListDto> psmReceiptOutputTypeItems;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 表示用店舗名
	 */
	@SubapplicationScope
	public String ofNameDisp;

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer officeCd;

/*-----------------------------------------------*/
/*-画面メンバ									-*/
/*-----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090B1";

	/**
	 * 画面ロジック
	 */
	public  Hmma090B1Logic hmma090B1Logic;

/*-----------------------------------------------*/
/*-メソッド										-*/
/*-----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090B1Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		if (this.posSystemManageItems == null)
			this.posSystemManageItems = this.hmma090B1Logic.getPosSystemManage(this.getHansokuUserDto());

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		FormListDto fldto = null;

		//レシート発行区分リスト
		this.receiptKbnItems = new ArrayList<FormListDto>();
		fldto = new FormListDto("はい", "0");
		this.receiptKbnItems.add(fldto);
		fldto = new FormListDto("いいえ", "1");
		this.receiptKbnItems.add(fldto);

    	//レシート出力タイプリスト
    	this.psmReceiptOutputTypeItems = new ArrayList<FormListDto>();
		fldto = new FormListDto("レシートのみ出力", "0");
		this.psmReceiptOutputTypeItems.add(fldto);
		fldto = new FormListDto("レシートと接骨院向け領収証を出力", "1");
		this.psmReceiptOutputTypeItems.add(fldto);
		fldto = new FormListDto("接骨院向け領収証のみ出力", "2");
		this.psmReceiptOutputTypeItems.add(fldto);

		return null;
	}

	/**
	 * 設定するボタン
	 * @return
	 */
	public Class doSetPsmReceiptChangeKbn() {
		this.hmma090B1Logic.update(this.posSystemManageItems,this.getHansokuUserDto().getHaUserId());
		FacesMessageUtil.addInfoMessage("Iapp1934");
		return null;
	}

	/*-----------------------------------------------*/
	/*-画面遷移										-*/
	/*-----------------------------------------------*/

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 色変え
	 */
	public String getPosSystemManageRowStyleClass(){

		String ret = "";

		//奇数行
		if((this.posSystemManageIndex) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

	/**
	 * リスト 自動発行の表示
	 * @return
	 */
	public String gettd_receiptKbnStyle() {

		if (this.isCustomizeNotKeizAndJyusei()) {
			return "padding-left:5; width:80px;";
		} else {
			return "padding-left:5;";
		}
	}

	/**
	 * リスト 出力タイプの表示
	 * @return
	 */
	public String gettd_psmReceiptOutputTypeStyle() {

		if (this.isCustomizeNotKeizAndJyusei()) {
			return "padding-left:5;";
		} else {
			return "padding-left:5; display:none;";
		}
	}
}
