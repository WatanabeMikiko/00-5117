/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma025;

import jp.co.groony.hm.dto.RfValuesDto;
import jp.co.groony.hm.dto.TenpoGroupDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;


/**
 * RF値設定ダイアログ（インライン）
 *
 * @author shirokawa
 *
 */
public class Hmma02502IfPage extends Hmma025Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 調査範囲
	 */
	@PageScope
	public String rfMonthly;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 閉じるフラグ
	 */
	public boolean closeFlg;

	/**
	 * RF値設定フラグ
	 */
	public boolean rfValueSetFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

//	/**
//	 * 画面ID
//	 */
//	private static final String PAGE_ID = "hmma_hmma025_hmma02502";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 *
	 * @return
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

//		//画面権限のチェック
//		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
//			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
//		}

		//対象日数から各調査範囲を選択状態にする
		switch(this.rfvFDays){
		case 30://1ヵ月
			this.rfMonthly = "1";
			this.rfMonthlyDisp = "1ヵ月";
			break;
		case 90://3ヵ月
			this.rfMonthly = "3";
			this.rfMonthlyDisp = "3ヵ月";
			break;
		case 180://6ヵ月
			this.rfMonthly = "6";
			this.rfMonthlyDisp = "6ヵ月";
			break;
		case 360://1年
			this.rfMonthly = "12";
			this.rfMonthlyDisp = "1年";
			break;
		case 720://2年
			this.rfMonthly = "24";
			this.rfMonthlyDisp = "2年";
			break;
		default:
			//対象日数が想定外の場合1ヵ月を選択状態にする
			this.rfMonthly = "1";
			this.rfMonthlyDisp = "1ヵ月";
		}

		this.closeFlg = false;
		this.rfValueSetFlg = false;
		TenpoGroupDto selTenpoGroupDto = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup));
		this.selectTenpoGroupName = selTenpoGroupDto.getTenpoGroupName();

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

//		//レイアウト情報設定
//		this.setInfoForLayout();

		//権限設定
		//this.setAuthority(PAGE_ID);

		return null;
	}

//	/**
//	 * HMMA用のレイアウトHTML指定
//	 * @return
//	 */
//	public String getLayout(){
//
//		return HmConst.HMMA_LAYOUT_HTML;
//	}

	/**
	 * RF値変更（マスタ）
	 * @return
	 */
	public Class doRfValuesChange(){

		//データ取得
		RfValuesDto rfvDto = this.rfmAnalyzeLogic.selectRFValues(this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup));
		//設定値によりRF値更新
		this.rfmAnalyzeLogic.setRfValues(this.rfMonthly, rfvDto, this.getHansokuUserDto(), Integer.valueOf(this.schTenpoGroup),"Iapp1252");
		//更新データ取得
		rfvDto = this.rfmAnalyzeLogic.selectRFValues(this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup));

		//RF値（F-対象日数）設定
		this.rfvFDays = rfvDto.getRfvFDays();

		this.closeFlg = true;
		this.rfValueSetFlg = true;

		return null;
	}

	/**
	 * RF値変更（一時）
	 * @return
	 */
	public Class doRfValuesTempChange(){

		//設定値によりRF値更新（一時）
		RfValuesDto rfvDto = this.rfmAnalyzeLogic.setTempRfValues(this.rfMonthly,new RfValuesDto());

		//RF値（F-対象日数）設定
		this.rfvFDays = rfvDto.getRfvFDays();

		this.closeFlg = true;

		return null;
	}

}
