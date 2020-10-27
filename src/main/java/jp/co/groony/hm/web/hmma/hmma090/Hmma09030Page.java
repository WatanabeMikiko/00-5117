/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.text.ParseException;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;

/**
 * 営業設定 座席数 (店舗別) ページ
 */
public class Hmma09030Page extends Hmma090Page  {

	/**
	 * Logger
	 */
	@SuppressWarnings("unused")
	private static Logger logger = Logger.getLogger(Hmma09030Page.class);

	/**
	 * 選択されている年
	 */
	@PageScope
	public boolean yearSelected;
	/**
	 * 座席数
	 */
	@PageScope
	public Integer scSeatCnt;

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
	private static final String PAGE_ID = "hmma_hmma090_hmma09030";

	/**
	 * 画面ロジック
	 */
	public transient Hmma09030Logic hmma09030Logic;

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
			this.hmma09030Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09030Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		//営業時間・営業切替時間・定休日の設定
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
	 * @author shimajiri;2010/12/09
	 */
	public void format(){

		//座席数
		try{
			this.scSeatCnt = this.hmma09030Logic.selectSeat(this.getHansokuUserDto().getCompanyCd(),this.selectOffice).getScSeatCount();
		}catch(NullPointerException e){
			this.scSeatCnt = 0;
		}
		//店舗名
		this.officeName = this.hmma09030Logic.officeDao.selectById(this.selectOffice).getOfName();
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

	/**
	 * 座席数が入力されている
	 */
	public boolean isSeatDisp(){
		return this.scSeatCnt != 0 ? true:false;
	}
}
