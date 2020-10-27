/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.web.hmma.hmma023.Hmma02300Page;
import jp.co.groony.hm.web.hmma.hmma023.Hmma02310Page;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 必要人数の算出（時間帯別詳細）
 * @author shirokawa
 *
 */
public class Hmma02224Page extends Hmma022Page{
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	
	/**
	 * 曜日リスト
	 */
	@PageScope
	public List<FormListDto> weekItems;
	
	/**
	 * 曜日
	 */
	@Required
	@SubapplicationScope
	public String week;
	
	/**
	 * 時間リスト
	 */
	@PageScope
	public List<Integer> timeItems;
	
	/**
	 * 時間
	 */
	@PageScope
	public Integer time;
	
	/**
	 * 横方向テーブルリスト（時間帯別必要人数）
	 */
	@PageScope
	public List<WidthTableDto> wtItems;
	
	/**
	 * タイトル（職種名）
	 */
	@PageScope
	public String wtTitle;
	
	/**
	 * 内容リスト（職種ごとの時間帯別必要人数リスト）
	 */
	@PageScope
	public List<String> wtDataItems;
	
	/**
	 * 内容（職種ごとの時間帯別必要人数リスト）
	 */
	@PageScope
	public String wtData;
	
	/**
	 * 横方向テーブルリストインデックス
	 */
	@PageScope
	public Integer wtIndex;
	
	/**
	 * 分析開始年月日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	@SubapplicationScope
	public Timestamp analyzeSta;

	/**
	 * 分析終了年月日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	@SubapplicationScope
	public Timestamp analyzeEnd;
	
	/**
	 * 分析開始年月日
	 * メニュー画面での入力値を保持する
	 */
	@PageScope
	public Timestamp analyzeStaPara;
	
	/**
	 * 分析終了年月日
	 * メニュー画面での入力値を保持する
	 */
	@PageScope
	public Timestamp analyzeEndPara;

	/**
	 * 表の表示フラグ
	 */
	@PageScope
	public boolean dispFlg;
	
	/**
	 * 戻り先
	 */
	@SubapplicationScope
	public Class windowRetPage;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma022_hmma02224";
	/**
	 * 画面ロジック
	 */
	public Hmma02224Logic hmma02224Logic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	

	/**
	 * @return
	 */
	public Class initialize() throws Exception {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);
		
		//店舗グループセット
		this.initTenpoGroup(false);
		
		//時間帯別必要人数の表の作成
		this.doCreate();
		
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();				
		
		// レイアウト情報設定
		this.setInfoForLayout();
		
		//曜日リスト設定
		this.weekItems  = this.hmCommonLogic.getFormList(null, HmConst.HCD_WEEK_CD);
		
		//曜日の初期値設定
		if(this.week == null)this.week = this.weekItems.get(1).getLabel();
		
		return null;
	}
	
	/**
	 * 時間帯別必要人数の表の作成
	 * @return
	 */
	public Class doCreate() {
		
		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();				
		
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		
		//営業時間リストの取得
		this.timeItems = this.hmma02224Logic.createTimeList(this.getHansokuUserDto().getCompanyCd(),this.week,officeCd);
		
		//時間帯別必要人数の表の作成
		this.wtItems = this.hmma02224Logic.selectCustomerPerJobTableWtDto(this.getHansokuUserDto().getCompanyCd(),this.analyzeSta,this.analyzeEnd,this.week,officeCd,this.timeItems);
		
		//表の内容が無い場合非表示にする
		if(this.wtItems != null){
			this.dispFlg = true;
		}else{
			this.dispFlg = false;
		}
		
		this.analyzeStaPara = this.analyzeSta;
		this.analyzeEndPara = this.analyzeEnd;
		
		return null;
	}
	
	/**
	 * 時間帯別必要人数の表の作成（店舗選択時）
	 * @return
	 */
	public Class doSelectTenpoGroup() {
		
		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();				
		
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		
		//営業時間リストの取得
		this.timeItems = this.hmma02224Logic.createTimeList(this.getHansokuUserDto().getCompanyCd(),this.week,officeCd);
		
		//時間帯別必要人数の表の作成
		this.wtItems = this.hmma02224Logic.selectCustomerPerJobTableWtDto(this.getHansokuUserDto().getCompanyCd(),this.analyzeStaPara,this.analyzeEndPara,this.week,officeCd,this.timeItems);
		
		//表の内容が無い場合非表示にする
		if(this.wtItems != null){
			this.dispFlg = true;
		}else{
			this.dispFlg = false;
		}
		
		return null;
	}
	
	/**
	 * 画面遷移
	 * @return
	 */
	public Class doHmma02202() {
		
		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;
		
		return Hmma02202Page.class;
	}
	
	/**
	 * 画面遷移（登録画面）
	 * @return
	 */
	public Class doHmma02225() {
		
		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;
		
		//遷移元を設定
		this.windowRetPage = Hmma02202Page.class;
		
		return Hmma02225Page.class;
	}
	
	/**
	 * 売上高別高低比較へ遷移
	 * @return
	 */
	public Class doHmma02300() {
		
		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;
		
		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;
		this.schTenpoGroupRedirect = this.schTenpoGroup;
		
		return Hmma02300Page.class;
	}
	
	/**
	 * 売上高別高低比較２へ遷移
	 * @return
	 */
	public Class doHmma02310() {
		
		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;
		
		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;
		this.schTenpoGroupRedirect = this.schTenpoGroup;
		
		return Hmma02310Page.class;
	}
	
	/**
	 * 天候別販売分析へ遷移
	 * @return
	 */
	public Class doHmma02204() {
		
		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;
		
		return Hmma02204Page.class;
	}
	
	
	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/	

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
	
	/**
	 * 選択曜日の曜日コードから曜日を取得
	 * @return
	 */
	public String getweekText(){
		switch (Integer.valueOf(this.week)) {
		case 1:
			return "日";
		case 2:
			return "月";
		case 3:
			return "火";
		case 4:
			return "水";
		case 5:
			return "木";
		case 6:
			return "金";
		case 7:
			return "土";
		default:
			return "";
		}
	}
	
	/*----------------------------------------------*/
	/* ダイナミックプロパティ					　　*/
	/*----------------------------------------------*/	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 
	 * @return cssのクラス名
	 */
	public String getwtrowStyleClass() {
		String strVar = ( this.wtIndex + 1) % 2 == 0 ? "cellRight table_sun"
				: "cellRight";
		if (this.wtItems.get(this.wtIndex).getWtTitle() == "最大入客数"
		|| this.wtItems.get(this.wtIndex).getWtTitle() == "平均入客数") {
			strVar = "cellTotal cellRight";
		}
		
		return strVar;
	}
	
	/**
	 * 店舗切り替えボタン表示可否
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup(){
		
		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}
		
	}
}
