package jp.co.groony.hm.web.hmma.hmma090;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CustomizeReservationReceptDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 会員番号設定
 * @author shirokawa
 */
public class Hmma090H1Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 連続番号
	 */
	@Required
	@PageScope
	public Integer sequenceValue;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma090H1Logic hmma090H1Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090H1";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		return null;
	}
	
	/**
	 * @return
	 */
	public Class<?> prerender(){
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();
		
		// 画面表示値取得
		CustomizeReservationReceptDto customizeReservationRecept = this.hmma090H1Logic
				.selectById(this.hansokuUserDto.getCompanyCd());
		
		sequenceValue = 0;
		if(customizeReservationRecept != null) sequenceValue = customizeReservationRecept.getSeqNo();

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		
	}
	
	/**
	 * 設定ボタン
	 * @return
	 * @throws Exception 
	 */
	public Class<?> doSetting() throws Exception{
		
		//画面のデータをDBに設定する
		this.hmma090H1Logic.update(this.hansokuUserDto.getCompanyCd(), sequenceValue);
		FacesMessageUtil.addInfoMessage("Iapp1965");
		return null;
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
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

}
