/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.web.hmma.hmma023.Hmma02300Page;
import jp.co.groony.hm.web.hmma.hmma023.Hmma02310Page;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 曜日別一時間あたりの必要人数の算出
 * @author shimajiri
 *
 */
public class Hmma02202Page extends Hmma022Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 横方向テーブルリスト（曜日別必要人数）
	 */
	@PageScope
	public List<WidthTableDto> wtItems;

	/**
	 * タイトル（職種名）
	 */
	@PageScope
	public String wtTitle;

	/**
	 * 内容リスト（職種ごとの曜日別必要人数リスト）
	 */
	@PageScope
	public List<String> wtDataItems;

	/**
	 * 内容（職種ごとの曜日別必要人数リスト）
	 */
	@PageScope
	public String wtData;

	/**
	 * 横方向テーブルリストインデックス
	 */
	@PageScope
	public Integer wtIndex;

	/**
	 * 汎用マスタリスト（曜日）
	 */
	@PageScope
	public List<HanyouMastDto> weekItems;

	/**
	 * アイテムコード（曜日コード）
	 */
	@PageScope
	public String itemCd;

	/**
	 * アイテム名（曜日名）
	 */
	@PageScope
	public String itemName;

	/**
	 * 汎用マスタ（曜日）インデックス
	 */
	@PageScope
	public Integer weekIndex;

	/**
	 * 曜日
	 */
	@SubapplicationScope
	public String week;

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
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 営業分析編集権限フラグ
	 */
	@PageScope
	public boolean authAnalyzeEdit;


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma022_hmma02202";

	/**
	 * 画面ロジック
	 */
	public Hmma02202Logic hmma02202Logic;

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

		//他サブアプリケーションから分析開始・終了年月日が受け渡された場合設定する
		if(this.analyzeStaRedirect != null && this.analyzeEndRedirect != null){
			this.analyzeSta = this.analyzeStaRedirect;
			this.analyzeStaRedirect = null;
			this.analyzeEnd = this.analyzeEndRedirect;
			this.analyzeEndRedirect = null;
		}
		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//他サブアプリケーションから店舗グループが受け渡された場合設定する
		if(this.schTenpoGroupRedirect != null){
			this.schTenpoGroup = this.schTenpoGroupRedirect;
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

		// レイアウト情報設定
		this.setInfoForLayout();

		//店舗グループ名設定
		this.setTenpoGroupName();

		this.authAnalyzeEdit = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_ANALYZE, HmConst.FUNC_CD_ANALYZE_EDIT);

		return null;
	}

	/**
	 * 時間帯別必要人数の表の作成
	 * @return
	 */
	public Class doCreate() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//曜日一覧取得
		this.weekItems = this.hmma02202Logic.selectWeekList(this.getHansokuUserDto().getCompanyCd(),this.analyzeSta,this.analyzeEnd,officeCd);

		//表の作成
		this.wtItems = this.hmma02202Logic.selectCustomerPerJobTableWtDto(this.getHansokuUserDto().getCompanyCd(),this.analyzeSta,this.analyzeEnd,officeCd,this.weekItems);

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

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//曜日一覧取得
		this.weekItems = this.hmma02202Logic.selectWeekList(this.getHansokuUserDto().getCompanyCd(),this.analyzeStaPara,this.analyzeEndPara,officeCd);

		//表の作成
		this.wtItems = this.hmma02202Logic.selectCustomerPerJobTableWtDto(this.getHansokuUserDto().getCompanyCd(),this.analyzeStaPara,this.analyzeEndPara,officeCd,this.weekItems);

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
	public Class doHmma02200() {

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02200Page.class;
	}

	/**
	 * 画面遷移（詳細画面）
	 * @return
	 */
	public Class doHmma02224() {

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02224Page.class;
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
	 * スタッフ必要人数算出
	 * @author shimajiri;2010/08/10
	 * @return
	 */
	public Class doHmma02202(){

		return Hmma02202Page.class;
	}

	/**
	 * 天候別販売分析
	 * @author shimajiri;2010/08/10
	 * @return
	 */
	public Class doHmma02204(){

		if(this.analyzeStaPara != null && this.analyzeEndPara != null){
			//分析せず画面遷移する場合は分析した時のデータに戻す
			this.analyzeSta = this.analyzeStaPara;
			this.analyzeEnd = this.analyzeEndPara;
		}
		return Hmma02204Page.class;
	}

	/**
	 * 売上高別行程比較
	 * @author shimajiri;2010/08/10
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeStaRedirect,analyzeEndRedirect,schTenpoGroupRedirect")
	public Class doHmma02300(){

		if(this.analyzeStaPara != null && this.analyzeEndPara != null){
			//分析せず画面遷移する場合は分析した時のデータに戻す
			this.analyzeSta = this.analyzeStaPara;
			this.analyzeEnd = this.analyzeEndPara;
		}

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;
		this.schTenpoGroupRedirect = this.schTenpoGroup;

		return Hmma02300Page.class;
	}

	/**
	 * 売上高別行程比較２
	 * @author shimajiri;2010/08/10
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeStaRedirect,analyzeEndRedirect,schTenpoGroupRedirect")
	public Class doHmma02310(){

		if(this.analyzeStaPara != null && this.analyzeEndPara != null){
			//分析せず画面遷移する場合は分析した時のデータに戻す
			this.analyzeSta = this.analyzeStaPara;
			this.analyzeEnd = this.analyzeEndPara;
		}

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;
		this.schTenpoGroupRedirect = this.schTenpoGroup;

		return Hmma02310Page.class;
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

	/*----------------------------------------------*/
	/* ダイナミックプロパティ					　　*/
	/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String getwtrowStyleClass() {
		// 最大入客数
		if(this.wtIndex == this.wtItems.size() - 2) return HmConst.CLASS_CELL_RIGHT + HmConst.CLASS_CELL_TOTAL;
		// 平均入客数
		if(this.wtIndex == this.wtItems.size() - 1) return HmConst.CLASS_CELL_RIGHT + HmConst.CLASS_CELL_TOTAL;

		return ( this.wtIndex + 1) % 2 == 0 ? HmConst.CLASS_CELL_RIGHT
				: HmConst.CLASS_TABLE_SUN + HmConst.CLASS_CELL_RIGHT ;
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

	/**
	 * 曜日リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getweekLinkOnclick(){
		return "callHmma02224('" + this.weekItems.get(this.weekIndex).getItemCd() + "')";
	}

}
