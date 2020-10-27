/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma029;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 店舗選択ウィンドウ
 * @author shirokawa
 */
public class Hmma02900Page extends HmmaPage {
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * グループ単位許可フラグ
	 */
	@PageScope
	public boolean groupFlg;

	/**
	 * 略称返却フラグ
	 */
	@PageScope
	public boolean shortNameFlg;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 店舗グループ拡張リストのリスト
	 */
	@PageScope
	public List<TenpoGroupExpListDto> tgelItems;

	/**
	 * 店舗グループ拡張リストのリストのインデックス
	 */
	@PageScope
	public Integer tgelIndex;

	/**
	 * 横線行モードフラグ
	 */
	@PageScope
	public boolean tgelBorderModeFlg;

	/**
	 * 横線行の横マスの数
	 */
	@PageScope
	public Integer tgelBorderHierarchyLevel;

	/**
	 * 店舗グループ拡張DTOリスト
	 */
	@PageScope
	public List<TenpoGroupExpDto> tgeItems;

	/**
	 * 店舗グループ拡張DTOリストのインデックス
	 */
	@PageScope
	public Integer tgeIndex;

	/**
	 * 店舗グループ名文字数カット
	 */
	@PageScope
	public String tenpoGroupCutNameDsp;

	/**
	 * 店舗グループ（全店＋店舗グループ）選択可能有無切替フラグ
	 */
	@PageScope
	public boolean group2Flg = true ;

	/**
	 * 店舗グループ（全店＋店舗グループ）選択可能有無切替フラグ
	 */
	@PageScope
	public String subGroupFlg ;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

//	/**
//	 * 画面ID
//	 */
//	@PageScope
//	private static final String PAGE_ID = "hmma_hmma029_hmma02900";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02900Logic hmma02900Logic;

	/**
	 *　店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws IOException, Exception {
		if (null != this.subGroupFlg) {
			if (this.subGroupFlg.equals("0")) {
				this.group2Flg = false ;
			}
		}

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

//		// 画面権限のチェック
//		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,PAGE_ID, PAGE_ID)) {
//			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
//		}

		//店舗グループ取得
		this.tgelItems = this.hmma02900Logic.selectTenpoGroupList(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId());									//権限内単独店舗表示

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

//	/**
//	 * HMMN用のレイアウトHTML指定
//	 * @return
//	 */
//	public String getLayout(){
//
//		return HmConst.HMMA_LAYOUT_HTML;
//	}

	/**
	 * 縦のマス数設定（グループのボタンが入っている部分）
	 * @return
	 */
	public String gettgeItemsRow1Rowspan(){
		return this.tgelItems.get(this.tgelIndex).getTgeItems().get(this.tgeIndex).getTgeRowCnt().toString();
	}

	/**
	 * 縦のマス数設定（グループのボタンが入っている部分）
	 * @return
	 */
	public String gettgeItemsRow2Rowspan(){
		return this.tgelItems.get(this.tgelIndex).getTgeItems().get(this.tgeIndex).getTgeRowCnt().toString();
	}

	/**
	 * 単独店舗のボタンのタイトル設定
	 * @return
	 */
	public String gettenpoBtnTitle(){
		return this.tgelItems.get(this.tgelIndex).getTgeItems().get(this.tgeIndex).getTenpoGroupName();
	}

	/**
	 * 単独店舗のボタンのオンクリック設定
	 * @return
	 */
	public String gettenpoBtnOnclick(){
		TenpoGroupDto tenpoGroupDto = this.tgelItems.get(this.tgelIndex).getTgeItems().get(this.tgeIndex);
		if(shortNameFlg){
			return "selectTenpoGroupReturn('" + tenpoGroupDto.getTenpoGroupNo().toString() + "','" + tenpoGroupDto.getTenpoGroupKbn() + "','" + (HmConst.TENPO_GROUP_KBN_ONE.equals(tenpoGroupDto.getTenpoGroupKbn()) ? HmConst.CLASS_ICO_SHOP : HmConst.CLASS_ICO_GROUP) + "','" + tenpoGroupDto.getTenpoGroupNameDisp() + "');";
		}
		else{
			return "selectTenpoGroupReturn('" + tenpoGroupDto.getTenpoGroupNo().toString() + "','" + tenpoGroupDto.getTenpoGroupKbn() + "','" + (HmConst.TENPO_GROUP_KBN_ONE.equals(tenpoGroupDto.getTenpoGroupKbn()) ? HmConst.CLASS_ICO_SHOP : HmConst.CLASS_ICO_GROUP) + "','" + tenpoGroupDto.getTenpoGroupName() + "');";
		}
	}

	/**
	 * グループのボタンのタイトル設定
	 * @return
	 */
	public String getgroupBtnTitle(){
		return this.tgelItems.get(this.tgelIndex).getTgeItems().get(this.tgeIndex).getTenpoGroupName();
	}

	/**
	 * グループのボタンのスタイル設定
	 * @return
	 */
	public String getgroupBtnStyle(){
		Integer height = 37 * (this.tgelItems.get(this.tgelIndex).getTgeItems().get(this.tgeIndex).getTgeRowCnt() - this.tgelItems.get(this.tgelIndex).getTgeItems().get(this.tgeIndex).getTgeBorderCnt()) - 11;
		return "height:" + height.toString() + "px;";
	}

	/**
	 * グループのボタンのオンクリック設定
	 * @return
	 */
	public String getgroupBtnOnclick(){
		TenpoGroupDto tenpoGroupDto = this.tgelItems.get(this.tgelIndex).getTgeItems().get(this.tgeIndex);
		if(shortNameFlg){
			return "selectTenpoGroupReturn('" + tenpoGroupDto.getTenpoGroupNo().toString() + "','" + tenpoGroupDto.getTenpoGroupKbn() + "','" + (HmConst.TENPO_GROUP_KBN_ONE.equals(tenpoGroupDto.getTenpoGroupKbn()) ? HmConst.CLASS_ICO_SHOP : HmConst.CLASS_ICO_GROUP) + "','" + tenpoGroupDto.getTenpoGroupNameDisp() + "');";
		}
		else{
			return "selectTenpoGroupReturn('" + tenpoGroupDto.getTenpoGroupNo().toString() + "','" + tenpoGroupDto.getTenpoGroupKbn() + "','" + (HmConst.TENPO_GROUP_KBN_ONE.equals(tenpoGroupDto.getTenpoGroupKbn()) ? HmConst.CLASS_ICO_SHOP : HmConst.CLASS_ICO_GROUP) + "','" + tenpoGroupDto.getTenpoGroupName() + "');";
		}
	}

	/**
	 * 縦のマスのCSS設定（グループのボタンが入っている部分）
	 * @return
	 */
	public String gettgeItemsRow2StyleClass(){
		TenpoGroupDto tenpoGroupDto = this.tgelItems.get(this.tgelIndex).getTgeItems().get(this.tgeIndex);
		if (!this.groupFlg || !this.group2Flg && !this.gettenpoGroupKbnZero()) {
			if (HmConst.TENPO_GROUP_KBN_ALL.equals(tenpoGroupDto.getTenpoGroupKbn())) {
				return "folderDisable-w75";
			}
			return "folderDisable";
		}
		if (HmConst.TENPO_GROUP_KBN_ALL.equals(tenpoGroupDto.getTenpoGroupKbn())) {
			return "folder-w75";
		}
		return "folder";
	}


	/**
	 * グループのボタンのCSS設定
	 * @return
	 */
	public String getgroupBtnStyleClass(){
		TenpoGroupDto tenpoGroupDto = this.tgelItems.get(this.tgelIndex).getTgeItems().get(this.tgeIndex);
		if (!this.groupFlg || !this.group2Flg && !this.gettenpoGroupKbnZero()) {
			if (HmConst.TENPO_GROUP_KBN_ALL.equals(tenpoGroupDto.getTenpoGroupKbn())) {
				return "btnFolderDisable-w75";
			}
			return "btnFolderDisable";
		}
		if (HmConst.TENPO_GROUP_KBN_ALL.equals(tenpoGroupDto.getTenpoGroupKbn())) {
			return "btnFolder-w75";
		}
		return "btnFolder";
	}

	/**
	 * グループと単独店舗の切り替え
	 * @return
	 */
	public boolean gettenpoGroupKbnOne(){
		//店舗グループが単独店舗の時true、それ以外false
		if(HmConst.TENPO_GROUP_KBN_ONE.equals(this.tgelItems.get(this.tgelIndex).getTgeItems().get(this.tgeIndex).getTenpoGroupKbn())){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * グループと単独店舗の切り替え
	 * @return
	 */
	public boolean gettenpoGroupKbnZero(){
		//店舗グループが単独店舗の時true、それ以外false
		if(HmConst.TENPO_GROUP_KBN_ALL.equals(this.tgelItems.get(this.tgelIndex).getTgeItems().get(this.tgeIndex).getTenpoGroupKbn())){
			return true;
		}else{
			return false;
		}
	}
}
