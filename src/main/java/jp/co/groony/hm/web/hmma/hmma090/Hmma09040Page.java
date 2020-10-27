/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;



import java.sql.Timestamp;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ConsumptionTaxRateDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.DoubleRange;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 消費税率のメンテナンス
 * @author T.Anzawa
 */
public class Hmma09040Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 開始年月日（追加用）
	 */
	@Required(target="doInsert")
	@TimestampConverter(pattern="yyyy/MM/dd")
	@PageScope
	public Timestamp ctrStartDateForIns;
	/**
	 * 終了年月日（追加用）
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@PageScope
	public Timestamp ctrEndDateForIns;
	/**
	 * 消費税率（追加用）
	 */
	@Required(target="doInsert")
	@DoubleRange(minimum=0.000, maximum=100.000)
	@RegularExpression(pattern = "\\d*|\\d*.\\d{1,3}",target="doUpdate",messageId="Eapp1909")
	@PageScope
	public Float ctrRateForIns;

	/**
	 * 消費税率リストインデックス
	 */
	@PageScope
	public int ctrIndex;
	/**
	 * 消費税率リスト
	 */
	@PageScope
	public List<ConsumptionTaxRateDto> ctrItems;
	/**
	 * 消費税率リスト項目（開始年月日）
	 */
	@Required(target="doUpdate")
	@TimestampConverter(pattern="yyyy/MM/dd")
	@PageScope
	public Timestamp ctrStartDate;
	/**
	 * 消費税率リスト項目（終了年月日）
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@PageScope
	public Timestamp ctrEndDate;
	/**
	 * 消費税率リスト項目（消費税率）
	 */
	@Required(target="doUpdate")
	@DoubleRange(minimum=0.000, maximum=100.000)
	@RegularExpression(pattern = "\\d*|\\d*.\\d{1,3}",target="doUpdate",messageId="Eapp1909")
	@PageScope
	public Float ctrRate;



/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma09040Logic hmma09040Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09040";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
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
			this.hmma09040Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		if(this.isTenpo()){
			//消費税率の取得
			this.ctrItems = this.hmma09040Logic.selConsumptionTaxRateByCompanyCd(this.getHansokuUserDto().getCompanyCd());
		}

		return null;
	}

	/**
	 * 追加
	 */
	public Class<?> doInsert(){

		//登録（汎用マスタ）
		this.hmma09040Logic.insConsumptionTaxRate(this);

		//入力領域のクリア
		this.ctrStartDateForIns = null;
		this.ctrEndDateForIns = null;
		this.ctrRateForIns = null;

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class<?> doUpdate() {

		//期間チェック
		for(ConsumptionTaxRateDto baseCtrDto:this.ctrItems){
			//チェック用
			Timestamp ctrStartDate = baseCtrDto.getCtrStartDate();
			Timestamp ctrEndData = baseCtrDto.getCtrEndDate();
			//更新する終了年月日が未入力の場合9999/12/31を設定
			if(ctrEndData == null){
				ctrEndData = GrDate.strToTimestamp( "9999/12/31 23:59:59", "yyyy/MM/dd hh:mm:ss" );
			}
			//開始年月日と終了年月日の大小チェック
			if(ctrStartDate.compareTo(ctrEndData) > 0){
				throw new SRuntimeException("Wapp1904");
			}
			//開始年月日と終了年月日が重複していないかチェック
			for(ConsumptionTaxRateDto ctrDto : this.ctrItems/*int ctrIndex = 0 ; ctrIndex < ctrItems.size() ; ctrIndex++*/){
				//参照した終了年月日が未入力の場合9999/12/31を設定
				if(ctrDto.getCtrEndDate() == null){
					ctrDto.setCtrEndDate(GrDate.strToTimestamp( "9999/12/31 23:59:59", "yyyy/MM/dd hh:mm:ss" ));
				}
				//更新用開始年月日 <= 参照終了年月日 && 更新用終了年月日 >= 参照開始年月日 && 追加用ID != 参照ID　の時エラー
				if((ctrStartDate.compareTo(ctrDto.getCtrEndDate()) <= 0) && (ctrEndData.compareTo(ctrDto.getCtrStartDate()) >= 0) && (!baseCtrDto.getCtrId().equals(ctrDto.getCtrId()))){
					throw new SRuntimeException("Wapp1905");
				}
			}
		}

		//消費税率の取得
		List<ConsumptionTaxRateDto> tempCtrItems = this.hmma09040Logic.selConsumptionTaxRateByCompanyCd(this.getHansokuUserDto().getCompanyCd());

		//変更されている場合のみ更新
		for(ConsumptionTaxRateDto ctr : this.ctrItems){
			//同一エントリを検索する
			for(ConsumptionTaxRateDto tempCtr : tempCtrItems){
				if(	ctr.getCtrId().equals(tempCtr.getCtrId()) &&
					ctr.getCompanyCd().equals(tempCtr.getCompanyCd()) )
				{
					//変更されている場合更新する
					if(!(ctr.getCtrStartDate().equals(tempCtr.getCtrStartDate()) &&
						ctr.getCtrEndDate().equals(tempCtr.getCtrEndDate()) &&
						ctr.getCtrRate().equals(tempCtr.getCtrRate()) &&
						ctr.getRegUser().equals(tempCtr.getRegUser()) &&
						ctr.getRegDate().equals(tempCtr.getRegDate()) &&
						ctr.getUpdUser().equals(tempCtr.getUpdUser()) &&
						ctr.getTimestamp().equals(tempCtr.getTimestamp()) ))
					{
						//更新
						this.hmma09040Logic.updConsumptionTaxRate(ctr,this.getHansokuUserDto());

						FacesMessageUtil.addInfoMessage("Iapp1967");
					}
					break;
				}
			}
		}

		return null;
	}

	/**
	 * 削除
	 * @return
	 */
	public Class<?> doDelete() {

		//削除
		this.hmma09040Logic.delConsumptionTaxRate(this.ctrItems.get(this.ctrIndex));

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {
		return (this.ctrIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * 更新
	 * @author shimajiri;2010/07/28
	 * @return
	 */
	public String getupdateLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma09040Form:ctrItems:"+this.ctrIndex+":doUpdate');";
	}

	/**
	 * 削除
	 * @author shimajiri;2010/07/28
	 * @return
	 */
	public String getdeleteLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma09040Form:ctrItems:"+this.ctrIndex+":doDelete');";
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
