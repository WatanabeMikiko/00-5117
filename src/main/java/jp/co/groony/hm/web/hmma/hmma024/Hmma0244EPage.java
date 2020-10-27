/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsInOutInputTempDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 店舗選択ウィンドウ
 * @author
 */
public class Hmma0244EPage extends Hmma024Page {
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

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofNameDisp;
	/**
	 * 店舗選択フラグ
	 */
	@PageScope
	public boolean selectedFlg;

	/**
	 * 店舗選択リストインデックス
	 */
	public int shopSelectIndex;

	/**
	 * 決定フラグ
	 */
	@PageScope
	public boolean confirmFlag;

	/**
	 * 店舗CD
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 店舗グループNO
	 */
	public Integer tenpoGroupNo;

	/**
	 * 店舗グループ名
	 */
	public String tenpoGroupNameDisp;

	/**
	 * 店舗選択リスト
	 */
	@PageScope
	public List<TenpoGroupDto> shopSelectItems;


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
	public transient Hmma0244ELogic hmma0244ELogic;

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

		// 移動先店舗リスト設定
		this.shopSelectItems = this.hmma0244ELogic.shopSelectListExcludeSelf(
				this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo(), this.schTenpoGroup);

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

	/**
	 * ページ遷移
	 * @return
	 */
	public Class<?> doMove0244D() {
		return Hmma0244DPage.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return null;
	}
/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/


}
