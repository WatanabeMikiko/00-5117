/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma052;

import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * @author shimajiri
 *
 */
public class Hmma05203Page extends Hmma052Page{

	/*-------------------------------------------*/
	/*-画面表示項目								-*/
	/*-------------------------------------------*/
	/**
	 * 販促ユーザIndex
	 */
	public int haUserIndex;

	/**
	 * 販促ユーザリスト
	 */
	@SubapplicationScope
	public List<RestrictionHaUserDto> haUserItems;

	/**
	 * 拘束したい人フラグ
	 */
	@SubapplicationScope
	public boolean restrictionFlg;

	/**
	 * 販促ユーザ名
	 */
	@SubapplicationScope
	public String haUserName;

	/**
	 * 販促ユーザID
	 */
	@SubapplicationScope
	public String haUserId;
	/**
	 * 販促ユーザメールアドレス
	 */
	@SubapplicationScope
	public String haUserMail;

	/**
	 * 拘束時間
	 */
	@Required(target="doSearch")
	public String restrictionTime;

	/**
	 * 拘束時間リスト
	 */
	public List<FormListDto> restrictionTimeItems;

	/**
	 * 候補Index
	 */
	public int candidatureIndex;

	/**
	 * 候補リスト
	 */
	@PageScope
	public List<RestrictionHaUserDto> candidatureItems;

	/**
	 * 候補No
	 */
	public Integer candidatureNo;

	/**
	 * 選択候補フラグ
	 */
	public boolean candidatureCheck;

	/**
	 * 候補日付
	 */
	public String candidatureDate;

	/**
	 * 候補時間
	 */
	public String candidatureTime;
	/**
	 * 開始時刻リスト
	 */
	@SubapplicationScope
	public List<FormListDto> restrictionHourInputItems;
	/**
	 * 開始時刻
	 */
	@Required(target="doSearch")
	@PageScope
	public String restrictionHourInput;
	/**
	 * 開始分刻リスト
	 */
	@SubapplicationScope
	public List<FormListDto> restrictionMinuteInputItems;
	/**
	 * 開始分刻
	 */
	@Required(target="doSearch")
	@PageScope
	public String restrictionMinuteInput;
	/**
	 * 検索用(時)
	 */
	public String hour;
	/**
	 * 検索用(分)
	 */
	public String minutes;
	/**
	 * 
	 */
	public String tags;
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma052_hmma05203";
	/*----------------------------------------------*/
	/* 前のページパラメータ							*/
	/*----------------------------------------------*/

	/**
	 * 選択日付
	 */
	@SubapplicationScope
	public String today;
	/**
	 * 検索条件をリスト内から選択した事を示すフラグ
	 */
	@SubapplicationScope
	public boolean listSelected;

	/**
	 * 基準日
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date kijyunDate;

	/**
	 * 今日から何日・何週・何カ月、前・先
	 * 前なら数値に符号(-)が付く
	 * 例：日→今日が4/1で表示が5/9なら38
	 * 　　月→今日が4/1で表示が3月なら-1
	 * 　　週→今日が4/1で表示が4/12～4/18なら2
	 */
	@SubapplicationScope
	public String daysCnt;
	/**
	 * スケジュール開始日付
	 */
	@SubapplicationScope
	public String eventStartDate;
	/**
	 * 基準日セレクト日付('M/d/yyyy')
	 * yuiカレンダーselect日付
	 */
	@SubapplicationScope
	public String selDate;
	/**
	 * 基準日セレクト月('M/yyyy')
	 * yuiカレンダー表示月
	 */
	@SubapplicationScope
	public String selMonth;

	/*----------------------------------------------*/
	/* ロジック										*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	@PageScope
	public Hmma05203Logic hmma05203Logic;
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
		// 拘束時間リスト取得
		this.restrictionTimeItems = 
			this.hmma05203Logic.hmCommonLogic.getFormList(null, HmConst.HCD_RESTRICTION_TIME);
		// 販促ユーザリスト取得
		this.haUserItems = this.hmma05203Logic.getHaUserList(this);
		int cnt = 1;
		for( RestrictionHaUserDto dto : haUserItems ) {
			
			if( cnt == 10 ) {
				
				dto.setTags( "<br/>" );
				
				cnt = 1;
			} else {
				cnt++;
			}
		}
		
		// 時間リスト作成
		this.restrictionHourInputItems = 
			this.hmma05203Logic.hmCommonLogic.getFormList(null, HmConst.HCD_SEND_HOUR_CD);
		this.restrictionHourInputItems.add( 0, new FormListDto( "--", "--" ) );
		this.restrictionMinuteInputItems = 
			this.hmCommonLogic.getFormList(null, HmConst.HCD_15_MINUTE_INTERVAL);
		this.restrictionMinuteInputItems.add( 0, new FormListDto( "--", "--" ) );
		return null;
	}
	/**
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		//レイアウト情報設定
		this.setInfoForLayout();
//		//権限設定
//		this.setAuthority();
		return null;
	}
	/**
	 * 検索メソッド
	 * @return
	 */
	public Class doSearch()throws Exception {
		this.candidatureItems = this.hmma05203Logic.getRestrictionList(this);
		return null;
	}
	/**
	 * 選択メンバーにメール送信
	 * @return
	 */
	public Class doTransmit()throws Exception {
		this.hmma05203Logic.mailSend(this);
		return null;
	}
	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/
	public Class doHmma05200() {
		return Hmma05200Page.class;
	}
	/*-----------------------------------------------*/
	/*-プロパティ									-*/
	/*-----------------------------------------------*/
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		return HmConst.HMMA_LAYOUT_HTML;
	}
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 検索結果がないとき隠す
	 */
	public String getcandidatureStyle(){
		return this.candidatureItems == null ? "display:none;":"display:inline;"; 
	}
	
	
}

