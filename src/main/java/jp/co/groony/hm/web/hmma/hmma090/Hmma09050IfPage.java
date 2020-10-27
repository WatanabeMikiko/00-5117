/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.dto.RfValuesDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.web.hmma.logic.RfmAnalyzeLogic;

import org.seasar.teeda.extension.annotation.scope.PageScope;


/**
 * RF値設定ダイアログ（インライン）
 *
 * @author shirokawa
 *
 */
public class Hmma09050IfPage extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * RF値
	 */
	@PageScope
	public RfValuesDto rfvDto;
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
	/**
	 * RFM分析ロジック
	 */
	public RfmAnalyzeLogic rfmAnalyzeLogic;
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

		//店舗グループ変更の場合RF値を読み込みなおす
			//RF値・現在設定取得
			this.rfvDto = this.rfmAnalyzeLogic.selectRFValues(this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.tenpoGroup));

			//RF値が存在しない場合、1か月を設定する
			if(this.rfvDto == null){
				//1ヵ月を設定
				this.rfmAnalyzeLogic.setRfValues("1", this.rfvDto, this.getHansokuUserDto(), Integer.valueOf(this.tenpoGroup),"Iapp1251");
				//更新データ取得
				this.rfvDto = this.rfmAnalyzeLogic.selectRFValues(this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.tenpoGroup));
			}


		//対象日数から各調査範囲を選択状態にする
		switch(this.rfvDto.getRfvFDays()){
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
		TenpoGroupDto selTenpoGroupDto = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.tenpoGroup));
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
	 * 設定
	 * @return
	 */
	public Class doSetting(){

//		//RF値設定
//		this.hmma09031Logic.setRfValues(rfMonthly, this.rfvDto, this.getHansokuUserDto(),this.selectTempoGroup);

		//設定値によりRF値更新
		this.rfmAnalyzeLogic.setRfValues(this.rfMonthly, this.rfvDto, this.getHansokuUserDto(), Integer.valueOf(this.tenpoGroup),"Iapp1908");

		return null;

	}

}
