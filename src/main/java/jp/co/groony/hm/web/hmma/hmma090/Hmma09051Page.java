/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.AccountingYearDto;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 年度（決算期）設定
 * @author shimajiri;2010/08/03
 */
public class Hmma09051Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 開始期
	 * @author shimajiri;2010/08/04
	 */
	@Required(target="doInsert")
	public Integer insPeriod;

	/**
	 * 開始月
	 * @author shimajiri;2010/08/03
	 */
	@Required(target="doInsert")
	public Integer insBeginning;

	/**
	 * 期末リスト
	 * @author shimajiri;2010/08/10
	 */
	@PageScope
	public List<FormListDto> insBeginningItems;

	/**
	 * 期末
	 * @author shimajiri;2010/08/04
	 */
	@Required(target="doInsert")
	public Integer insEnding;

	/**
	 * 期末リスト
	 * @author shimajiri;2010/08/10
	 */
	@PageScope
	public List<FormListDto> insEndingItems;

	/**
	 * 開始月表示フラグ
	 * @author shimajiri;2010/08/04
	 */
	public boolean beginFlg;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 会計期リスト
	 * @author shimajiri;2010/08/04
	 */
	@PageScope
	public List<AccountingPeriodDto> periodItems;

	/**
	 * 会計期Index
	 * @author shimajiri;2010/08/04
	 */
	@PageScope
	public int periodIndex;

	/**
	 * 期
	 * @author shimajiri;2010/08/04
	 */
	public Integer period;

	/**
	 * 期首
	 * @author shimajiri;2010/08/04
	 */
	public String dispBeginning;

	/**
	 * 期末
	 * @author shimajiri;2010/08/04
	 */
	public String dispEnding;

	/**
	 * 備考
	 * @author shimajiri;2010/08/04
	 */
	public String note;

	/**
	 * 決算期リスト表示フラグ
	 * @author shimajiri;2010/08/04
	 */
	@PageScope
	public boolean dispFlg;

	/*----------------------------------------------*/
	/* 画面遷移用									*/
	/*----------------------------------------------*/
	/**
	 *
	 * @author shimajiri;2010/08/04
	 */
	@SubapplicationScope
	public Integer apNoPara;

	/*----------------------------------------------*/
	/* ロジック使用									*/
	/*----------------------------------------------*/
	/**
	 * 開始期
	 * @author shimajiri;2010/08/05
	 */
	@PageScope
	public Integer beginPeriod;

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri;2010/08/03
	 */
	public transient Hmma09051Logic hmma09051Logic;

	/**
	 * 画面ID
	 * @author shimajiri;2010/08/03
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09051";

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/08/03
	 * @throws Exception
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
			this.hmma09051Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		this.insBeginningItems = this.insEndingItems = this.hmma09051Logic.getMonthList();

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09051Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2010/08/03
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();
		// 会計期リスト取得
		this.periodItems = this.hmma09051Logic.getPeriodList(this.getHansokuUserDto().getCompanyCd());
		this.dispFlg = this.periodItems.size() == 0 ? false:true;

		AccountingYearDto dto = this.hmma09051Logic.getBeginYear(this.getHansokuUserDto().getCompanyCd());

		this.insBeginning = this.hmma09051Logic.getBegin(dto);
		this.insEnding = this.hmma09051Logic.getEnd(dto);
		this.beginFlg = this.insBeginning != null ? false:true;
		if(dto != null){
			this.beginPeriod = this.insPeriod = dto.getStartPeriod();
		}

		return null;
	}

	/**
	 * 権限設定
	 * @author shimajiri;2010/08/03
	 */
	public void setAuthority(){

	}

	/**
	 * 登録(更新？)
	 * @author shimajiri;2010/08/03
	 * @return
	 */
	public Class doInsert() throws Exception {

		if(this.insBeginning != null && this.insEnding != null && this.insBeginning.equals(this.insEnding)){
			throw new SRuntimeException("Wapp1911");
		}

		if(this.insPeriod != null && this.beginPeriod != null/* && this.insPeriod != this.beginPeriod*/){
			//初回以外

			//会計開始期更新
			this.hmma09051Logic.updateBegining(
					this.getHansokuUserDto().getCompanyCd(),
					this.getHansokuUserDto().getHaUserId(),
					this.insPeriod,
					this.insEnding);

			//会計期更新
			this.hmma09051Logic.updatePeriod(
					this.getHansokuUserDto().getCompanyCd(),
					this.getHansokuUserDto().getHaUserId(),
					this.insEnding,
					this.insPeriod);

			//会計期更新(リスト)
			this.hmma09051Logic.updatePeriodList(
					this.getHansokuUserDto().getCompanyCd(),
					this.getHansokuUserDto().getHaUserId(),
					this.insPeriod);

		}else{
			// 登録ロジック
			this.hmma09051Logic.insertBiginnig(
					this.getHansokuUserDto().getCompanyCd(),
					this.insPeriod,
					this.insEnding,
					this.getHansokuUserDto().getHaUserId());

			this.hmma09051Logic.insertPeriod(
					this.getHansokuUserDto().getCompanyCd(),
					this.insPeriod,
					this.insBeginning,
					this.insEnding,
					this.getHansokuUserDto().getHaUserId());
		}
		return null;
	}

	/**
	 * 更新
	 * @author shimajiri;2010/08/03
	 * @return
	 */
	public Class doHmma09052() {
		this.apNoPara = this.periodItems.get(this.periodIndex).getApNo();
		return Hmma09052Page.class;
	}
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/*------色変え---------*/
	/**
	 * 色変え
	 * @author shimajiri;2010/08/03
	 * @return
	 */
	public String getperiodListrowStyleClass(){
		return (this.periodIndex + 1) % 2 == 0 ? HmConst.CLASS_CELL_RIGHT :
			HmConst.CLASS_CELL_RIGHT + HmConst.CLASS_TABLE_ALT ;
	}
	/*------Onclickイベント---------*/
	/**
	 *
	 * @author shimajiri;2010/08/04
	 * @return
	 */
	public String getupdateLinkOnclick(){

		return "linkSubmit('includeChildBody:hmma09051Form:periodItems:" + this.periodIndex + ":doHmma09052')";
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
