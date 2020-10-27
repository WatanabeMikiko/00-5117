/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.RfValuesDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.web.hmma.logic.RfmAnalyzeLogic;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * RF値設定
 * @author T.Anzawa
 *
 */
public class Hmma09031Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	

	/**
	 * 調査範囲
	 */
	@PageScope
	public String rfMonthly;
	
	/**
	 * RF値
	 */
	@PageScope
	public RfValuesDto rfvDto;
	
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit09031Items;
	
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	
	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit09031Index;	
	
	/**
	 * 店舗グループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit09031;	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page09031;
	
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg09031;
	
	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum09031;
	
	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg09031;
	
	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg09031;	
	
	/**
	 * 店舗グループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum09031;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	/**
	 * 店舗リスト
	 */
	@PageScope
	public List<FormListDto> tempoGroupItems;

	
	/**
	 * 店舗リスト（表示用）
	 */
	@PageScope
	public List<TenpoGroupDto> tempoGroupDisplayItems;

	/**
	 * 店舗リストIndex（表示用）
	 */
	@PageScope
	public int tempoGroupDisplayIndex;	
	
	/**
	 * 店舗名
	 */
	@PageScope
	@Required
	public Integer tempoGroup;
	
	/**
	 * 
	 */
	@PageScope
	public Integer selectTempoGroup;
	
	/**
	 * 店舗名
	 */
	@PageScope
	public String tenpoGroupName;

	/**
	 * 表示用店舗名（表示用）
	 */
	@PageScope
	public String tenpoGroupNameDisp;

	/**
	 * RF値（表示用）
	 */
	@PageScope
	public String rfValue;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmma09031Logic hmma09031Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09031";
	/**
	 * 店舗グループロジック
	 */
	public transient TenpoGroupLogic tenpoGroupLogic;
	/**
	 * RFM分析ロジック
	 */
	public RfmAnalyzeLogic rfmAnalyzeLogic;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 * @throws Exception 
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
			this.hmma09031Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());
		
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender(){
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();
		
//		this.rfvDto = this.hmma09031Logic.selRfValuesByTenpoGroup(this.getHansokuUserDto().getCompanyCd(),this.selectTempoGroup);
		
//		//RF値・現在設定取得
//		this.rfvDto = this.rfmAnalyzeLogic.selectRFValues(this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.selectTempoGroup));
//		
//		//RF値が存在しない場合、1ヵ月を選択状態にする
//		if(rfvDto == null){
//			this.rfMonthly = "1";
//		}else{
//			//対象日数から各調査範囲を選択状態にする
//			switch(rfvDto.getRfvFDays()){
//			case 30://1ヵ月
//				this.rfMonthly = "1";
//				break;
//			case 90://3ヵ月
//				this.rfMonthly = "3";
//				break;
//			case 180://6ヵ月
//				this.rfMonthly = "6";
//				break;
//			case 360://1年
//				this.rfMonthly = "12";
//				break;
//			case 720://2年
//				this.rfMonthly = "24";
//				break;
//			default:
//				//対象日数が想定外の場合1ヵ月を選択状態にする
//				this.rfMonthly = "1";
//			}
//		}
		
		serch(false);
		
		return null;
	}
	
	public void serch(final boolean initPageFlg) {

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit09031Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);		
		
		// ページ遷移操作情報セット
		this.settingPageNumInfo();		

		List<TenpoGroupDto> tempoGroupDisplayItemsCount;

		// 表示データ取得
		tempoGroupDisplayItemsCount = 
			this.tenpoGroupLogic.getTenpoGroup(
					this.getHansokuUserDto().getCompanyCd(),
					this.getHansokuUserDto().getHaUserId(), false, false, true);			
		
		//全件数取得
		if (tempoGroupDisplayItemsCount != null) {
			this.allDataCnt = tempoGroupDisplayItemsCount.size();
		} else {
			this.allDataCnt = 0;
		}		

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);			
		
		// 表示データ取得
		this.tempoGroupDisplayItems = 
			this.tenpoGroupLogic.getTenpoGroupLimit(
					this.getHansokuUserDto().getCompanyCd(),
					this.getHansokuUserDto().getHaUserId(), false, false, true, this.dispCntFrom, this.dispCntTo);	
		
		Integer intLoop = 0;
		String strVar = "";
		for(intLoop=0; this.tempoGroupDisplayItems.size() > intLoop; intLoop++)
		{
			strVar = setRfValueToList(this.tempoGroupDisplayItems.get(intLoop).getTenpoGroupNo()) + "ヶ月";
			this.tempoGroupDisplayItems.get(intLoop).setRfValue(strVar);
		}		
		
		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
	}
	
	
	
	public String setRfValueToList(Integer intGroupNo){

		
		//RF値・現在設定取得
		this.rfvDto = this.rfmAnalyzeLogic.selectRFValues(this.hansokuUserDto.getCompanyCd(), Integer.valueOf(intGroupNo));
		
		//RF値が存在しない場合、1ヵ月を選択状態にする
		if(rfvDto == null){
			this.rfMonthly = "1";
		}else{
			//対象日数から各調査範囲を選択状態にする
			switch(rfvDto.getRfvFDays()){
			case 30://1ヵ月
				this.rfMonthly = "1";
				break;
			case 90://3ヵ月
				this.rfMonthly = "3";
				break;
			case 180://6ヵ月
				this.rfMonthly = "6";
				break;
			case 360://1年
				this.rfMonthly = "12";
				break;
			case 720://2年
				this.rfMonthly = "24";
				break;
			default:
				//対象日数が想定外の場合1ヵ月を選択状態にする
				this.rfMonthly = "1";
			}
		}		
		return this.rfMonthly;
	}
	
	/**
	 * 設定
	 * @return
	 */
	public Class doSetting(){
		
		//設定値によりRF値更新
		this.rfmAnalyzeLogic.setRfValues(this.rfMonthly, this.rfvDto, this.getHansokuUserDto(),this.selectTempoGroup,"Iapp1908");
		
		return null;
		
	}
	
	/**
	 * 
	 * @return
	 */
	public Class doChangeTenpoGroup(){
		this.selectTempoGroup = this.tempoGroup;
		return null;
	}
	
	/**
	 * 権限設定
	 */
	private void setAuthority(){
		
	}
	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma09031Page.class;
	}	
	
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page09031 == null ? 0 : this.page09031;
		this.clkPrevFlg = this.clkPrevFlg09031 == null ? false : this.clkPrevFlg09031;
		this.clkNextFlg = this.clkNextFlg09031 == null ? false : this.clkNextFlg09031;
		this.clkLastFlg = this.clkLastFlg09031 == null ? false : this.clkLastFlg09031;
		this.lastPageNum = this.lastPageNum09031 == null ? 0 : this.lastPageNum09031;
		
		this.page09031 = null;
		this.clkPrevFlg09031 = null;
		this.clkNextFlg09031 = null;
		this.clkLastFlg09031 = null;
		this.lastPageNum09031 = null;
	}
	
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('09031','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage090('09031','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}	
	
	
	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {
		
		FormListDto formListDto = 
			this.pageLimit09031Items.get( this.pageLimit09031Index );
		
		if( null == this.pageLimit09031 ) {
			return "";
		}
		
		if( Integer.parseInt( this.pageLimit09031 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}	
	
	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {
		
		FormListDto formListDto = 
			this.pageLimit09031Items.get( this.pageLimit09031Index );
		
		this.pageLimit09031 = formListDto.getValue();
		
		//再検索
		this.serch(false);
		
		return null;
	}	
	
	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma09031Form:pageLimit09031Items:" + this.pageLimit09031Index + ":doSelectPageLimit');";
	}	
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getTempoGrouprowsStyleClass() {
		return (this.tempoGroupDisplayIndex + 1) % 2 == 0 ? "" : HmConst.CLASS_TABLE_ALT;
	}	
	
	/**
	 * 設定するボタンオンクリックイベント
	 * @return
	 */
	public String getshowRfValuesConfigOnclick() {
		return "openRfValuesDialogMaster(" + this.tempoGroupDisplayItems.get(this.tempoGroupDisplayIndex).getTenpoGroupNo() +");" ;
	}

	
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum09031 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum09031;
	}	
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		
		return this.pageLimit09031;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit09031 = pageLimit;
	}    
	
}
