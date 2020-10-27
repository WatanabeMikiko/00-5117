/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PosSystemManageDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 *
 * 担当者切り替え待ち時間
 * @author fukuie
 *
 */
public class Hmma09048Page extends Hmma090Page  {

	/**
	 * 画面ロジック
	 */
	public transient Hmma09048Logic hmma09048Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09048";

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	@PageScope
	public int psmAutoLogoutTime;

	/**
	 * 更新前自社情報（画面にない項目の保持用）
	 */
	@SubapplicationScope
	public PosSystemManageDto PoDto;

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

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma09048Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		this.PoDto = hmma09048Logic.selectByPosSysLogoutTime(this.getHansokuUserDto().getCompanyCd());

		this.psmAutoLogoutTime = this.PoDto.getPsmAutoLogoutTime();


		return null;
	}
	/**
	 *
	 *
	 */

	/**
	 * @return
	 */
	public Class prerender() {
//		たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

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

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * 更新
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public String doUpdate() throws IOException {

		//更新処理
		hmma09048Logic.update(this);

		return null;
	}


	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ページ遷移									*/
	/*----------------------------------------------*/

}
