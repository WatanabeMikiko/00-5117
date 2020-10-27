/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma053;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CHanyouMastDto;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 会社別休日区分登録
 * @author shimajiri
 *
 */
public class Hmma05303Page extends Hmma053Page{

	/*----------------------------------------------*/
	/*-画面メンバ									*/
	/*----------------------------------------------*/
	/**
	 * 休日区分リスト
	 */
	@PageScope
	public List<CHanyouMastDto> holidayItems;

	/**
	 * 休日区分Index
	 */
	@PageScope
	public int holidayIndex;

	/**
	 * 休日区分名
	 */
	@Length(maximum=100,target="doUpHoliday")
	@Required(target="doUpHoliday")
	@PageScope
	public String itemName;

	/**
	 * 休日区分コード
	 */
	@PageScope
	public String itemCd;

	/**
	 * 休日区分表示順序
	 */
	@PageScope
	@NumberConverter( pattern="#,###,##0", target="doUpHoliday" )
	public Integer dspOrder;

	/**
	 * 休日区分名(登録用)
	 */
	@Length(maximum=100,target="doInsHoliday")
	@Required(target="doInsHoliday")
	@PageScope
	public String holidayName;

	/**
	 * 休日区分表示順序（登録用）
	 */
	@PageScope
	@NumberConverter( pattern="#,###,##0", target="doInsHoliday" )
	public Integer holidayDisp;
	/*----------------------------------------------*/
	/* 前画面パラメータ								*/
	/*----------------------------------------------*/

	/**
	 * 月初日（シフトの取得に使用）
	 */
	@SubapplicationScope
	public String monthHeadDay;

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma053_hmma05303";

	/*----------------------------------------------*/
	/* ロジック										*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	@PageScope
	public Hmma05303Logic hmma05303Logic;
	/*----------------------------------------------*/
	/*-メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		//レイアウト情報設定
		this.setInfoForLayout();
//		//権限設定
//		this.setAuthority();
		this.holidayItems = this.hmma05303Logic.getList(this);
		return null;
	}
	/**
	 * 設定
	 * @author shimajiri
	 * @return
	 */
	public Class doUpHoliday() {
		int cnt = this.hmma05303Logic.updateHoliday(this);
		Object[] args = { cnt };
		FacesMessageUtil.addInfoMessage( "Iapp0002", args );
		return null;
	}
	/**
	 * 登録
	 * @author shimajiri
	 * @return
	 */
	public Class doInsHoliday() {
		this.hmma05303Logic.holidayIns(this);
		this.holidayDisp = null;
		this.holidayName = null;
		return null;
	}
	/**
	 * 削除
	 * @author shimajiri
	 * @return
	 */
	public Class doDelHoliday() {
		String cd = this.holidayItems.get(this.holidayIndex).getItemCd();
		this.hmma05303Logic.holidayDel(this, cd);
		int cnt = 1;
		Object[] args = { cnt };
		FacesMessageUtil.addInfoMessage( "Iapp0001", args );
		return null;
	}
	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/
	/**
	 * シフト表に戻る
	 * @author shimajiri
	 * @return
	 */
	public Class doHmma05301() {
		return Hmma05301Page.class;
	}
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 休日区分なしのとき非表示
	 * @author shimajiri
	 * @return
	 */
	public String getholidayTableStyle(){
		return this.holidayItems.size() != 0 ? "display:inline;" : "display:none;" ;
	}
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


}
