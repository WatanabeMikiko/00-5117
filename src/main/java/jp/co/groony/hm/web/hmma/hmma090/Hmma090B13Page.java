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
 * 領収書 設定
 *
 * ケイズを除く柔整が対象
 *
 */
public class Hmma090B13Page extends Hmma090Page{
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
	 * 領収書設定リスト
	 */
	@PageScope
	public List<PosSystemManageDto> posSystemManageItems;

	/**
	 * 領収書 宛名
	 */
	@PageScope
	@Required(target = "doSetPsmReceiptChangeKbn")
	public String psmReceiptNameKbn;

	/**
	 * 領収書 宛名リスト
	 */
	@PageScope
	public List<FormListDto> psmReceiptNameKbnItems;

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
	//private static final String PAGE_ID = "hmma_hmma090_hmma090B1";

	/**
	 * 画面ロジック
	 */
	public  Hmma090B13Logic hmma090B13Logic;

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
/*
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
*/
		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090B13Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		if (this.posSystemManageItems == null)
			this.posSystemManageItems = this.hmma090B13Logic.getPosSystemManage(this.getHansokuUserDto());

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

		//領収書 宛名リスト
		this.psmReceiptNameKbnItems = new ArrayList<FormListDto>();
		fldto = new FormListDto("顧客名を印字する", "0");
		this.psmReceiptNameKbnItems.add(fldto);
		fldto = new FormListDto("印字しない", "1");
		this.psmReceiptNameKbnItems.add(fldto);

		return null;
	}

	/**
	 * 設定するボタン
	 * @return
	 */
	public Class doSetPsmReceiptChangeKbn() {
		this.hmma090B13Logic.update(this.posSystemManageItems,this.getHansokuUserDto().getHaUserId());
		FacesMessageUtil.addInfoMessage("Iapp000e");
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

}
