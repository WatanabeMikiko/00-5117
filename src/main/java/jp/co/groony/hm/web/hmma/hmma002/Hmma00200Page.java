/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KounyuServiceDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 各種設定メニュー
 * 
 * @author h.ikemoto
 *
 */
public class Hmma00200Page extends Hmma002Page{

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	
	/**
	 * 購入サービスリスト
	 */
	@PageScope
	public List<KounyuServiceDto> serviceItems;
	
	@SubapplicationScope
	public List<HansokuUserDto> adminItems;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	
	/**
	 * 画面ロジック
	 */
	public transient Hmma00200Logic hmma00200Logic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	
	/**
	 * @return
	 */
	public Class initialize() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//購入サービスの取得
		this.serviceItems = hmma00200Logic.getKounyuService(this.hansokuUserDto.getCompanyCd());
		
		
		
		return null;
	}

	/**
	 * ジョイントメール契約の有無
	 */
	public boolean isEnableMailPRO() {
		for(KounyuServiceDto srvDto : (List<KounyuServiceDto>) serviceItems){
			if (HmConst.SERVICE_CD_PRO.equals(srvDto.getServiceCd())) {
				return true;
			}
		}
		return false;
	}

	/**
	 * DM契約の有無
	 */
	public boolean isEnableDM() {
		for(KounyuServiceDto srvDto : (List<KounyuServiceDto>) serviceItems){
			if (HmConst.SERVICE_CD_DM.equals(srvDto.getServiceCd())) {
				return true;
			}
		}
		return false;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
        //レイアウト情報設定
        this.setInfoForLayout();
        
		return null;
	}
	

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
}
