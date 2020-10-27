/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.text.ParseException;

import javax.faces.internal.FacesMessageUtil;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.convert.IntegerConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PosSystemManageDto;

/**
 * 当月内予備日数 ページ
 */
public class Hmma09038Page extends Hmma090Page  {
	
	/**
	 * Logger
	 */
	@SuppressWarnings("unused")
	private static Logger logger = Logger.getLogger(Hmma09038Page.class);

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer selectOffice;

	/**
	 * 店舗名
	 */
	@PageScope
	public String officeName;

	/**
	 * 当月内予備日数
	 */
	@PageScope
	@Required(target="doUpdate")
	@LongRange(target="doUpdate", minimum = 0, maximum = 30)
	@IntegerConverter(target="doUpdate")
	public Integer preliminaryDays;

	/*----------------------------------------------*/
	/* 更新用保持リスト								*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 削除リスト									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09038";

	/**
	 * 画面ロジック
	 */
	public transient Hmma09038Logic hmma09038Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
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
			this.hmma09038Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09038Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		//当月内予備日数の設定
		this.format();

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws ParseException{
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		//this.setAuthority();

		return null;
	}

	/**
	 * 初期化処理
	 */
	public void format(){

		//店舗名
		this.officeName = this.hmma09038Logic.officeDao.selectById(this.selectOffice).getOfName();

		//POS管理取得
		PosSystemManageDto psm = this.hmma09038Logic.getPosSystemManage(this.getHansokuUserDto().getCompanyCd(), this.selectOffice);

		//オンタイムから予約不可時間
		if(psm != null && psm.getPreliminaryDays() != null){
			this.preliminaryDays = psm.getPreliminaryDays();
		}else{
			this.preliminaryDays = 0;
		}
	}

	/**
	 * 当月内予備日数設定
	 * @return
	 */
	public Class doUpdate() {
		
		this.hmma09038Logic.updatePreliminaryDays(this.getHansokuUserDto().getCompanyCd(), this.selectOffice, this.preliminaryDays, this.getHansokuUserDto().getHaUserId());
		
		//メッセージ設定
		FacesMessageUtil.addInfoMessage("Iapp1987");
		
		return null;
	}

	/*----------------------------------------------*/
	/* メソッド										*/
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
}
