/**
 *
 * @author shimajiri;2010/08/04
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 会計期変更
 * @author shimajiri;2010/08/04
 *
 */
public class Hmma09052Page extends Hmma090Page{

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 *
	 * @author shimajiri;2010/08/04
	 */
	@SubapplicationScope
	public Integer apNoPara;
	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 期
	 * @author shimajiri;2010/08/04
	 */
	@PageScope
	public Integer period;

	/**
	 * 期首
	 * @author shimajiri;2010/08/04
	 */
	@PageScope
	public String beginning;

	/**
	 * 期末年
	 * @author shimajiri;2010/08/04
	 */
	@Required(target="doUpdate")
	public Integer endYear;

	/**
	 * 期末月
	 * @author shimajiri;2010/08/04
	 */
	@Required(target="doUpdate")
	public Integer endMonth;

	/**
	 * 期末月リスト
	 * @author shimajiri;2010/08/10
	 */
	@PageScope
	public List<FormListDto> endMonthItems;

	/**
	 * 備考
	 * @author shimajiri;2010/08/04
	 */
	@Length(maximum=200,target="doUpdate")
	public String note;

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri;2010/08/04
	 */
	public transient Hmma09052Logic hmma09052Logic;

	/**
	 * 画面ID
	 * @author shimajiri;2010/08/04
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09052";

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @author shimajiri;2010/08/04
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma09052Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		this.endMonthItems = this.hmma09052Logic.getMonthList();

		AccountingPeriodDto dto = this.hmma09052Logic.getPeriod(this.getHansokuUserDto().getCompanyCd(),this.apNoPara ) ;

		if(dto != null){
			this.period = dto.getPeriod();
			this.beginning = GrDate.dateToStr(dto.getBeginning(), "yyyy/MM/dd");
			this.endYear = this.hmma09052Logic.getEndYear(dto);
			this.endMonth = this.hmma09052Logic.getEndMonth(dto);
			this.note = dto.getNote();
		}

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09052Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2010/08/04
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
	 * @author shimajiri;2010/08/04
	 */
	public void setAuthority(){

	}

	/**
	 * 更新
	 * @author shimajiri;2010/08/04
	 */
	public Class doUpdate()throws Exception{
		this.hmma09052Logic.updateBegin(this.getHansokuUserDto().getCompanyCd(), this.apNoPara, this.endYear, this.endMonth,this.note);
		this.hmma09052Logic.updateBeginList(this.getHansokuUserDto().getCompanyCd(), this.apNoPara, this.endYear, this.endMonth,this.getHansokuUserDto().getHaUserId());
		this.hmma09052Logic.updateBegining(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), period, this.endMonth);
		return Hmma09051Page.class;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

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
