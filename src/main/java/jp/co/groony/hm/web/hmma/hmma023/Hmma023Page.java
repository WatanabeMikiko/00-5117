/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma023;



import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.web.hmma.hmma022.Hmma02200Page;
import jp.co.groony.hm.web.hmma.hmma022.Hmma02201Page;
import jp.co.groony.hm.web.hmma.hmma022.Hmma02202Page;
import jp.co.groony.hm.web.hmma.hmma022.Hmma02204Page;
import jp.co.groony.hm.web.hmma.hmma022.Hmma02205Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 営業分析　スーパークラス
 * @author ootsubo
 *
 */
public abstract class Hmma023Page extends HmmaPage{

	/*----------------------------------------------*/
	/* 店舗グループ									*/
	/*----------------------------------------------*/

	/**
	 * 検索条件店舗グループコード　［詳細（会計）以外］
	 */
	@SubapplicationScope
//	@Required	initializeでチェックつけたからコメントアウト：@shimajiri:2010/11/02
	public String schTenpoGroup;
	/**
	 * 検索条件項目（店舗グループリスト）
	 */
	@PageScope
	public List<FormListDto> schTenpoGroupItems;

	/**
	 * 権限店舗グループ区分
	 */
	@PageScope
	public String kengenTenpoGroupKbn;

	/**
	 * 選択店舗グループ名
	 */
	@PageScope
	public String selectTenpoGroupName;

	/**
	 * 選択店舗グループ区分
	 */
	@PageScope
	public String selectTenpoGroupKbn;

	/**
	 * 検索条件店舗グループコード　［詳細（会計）以外］
	 * @author shimajiri;2010/08/10
	 */
	@RedirectScope
	public String schTenpoGroupRedirect;


	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 売上高（Hmma02301）
	 */
	public final int SALES = 1;
	/**
	 * 入客数（Hmma02302）
	 */
	public final int HEAD_COUNT = 2;
	/**
	 * 客席回転数（Hmma02303）
	 */
	public final int HEAD_PAR_SEAT = 3;
	/**
	 * 一人当たり単価（Hmma02304）
	 */
	public final int SALES_PAR_HEAD = 4;
	/**
	 * 一人当たり注文数（HMMA02305）
	 */
	public final int AMOUNT_PAR_HEAD = 5;

	/**
	 * 客層別入客数平均は別のクラスで独自に行っている。
	 */

	/**
	 * 割引利用率平均（HMMA02307）
	 */
	public final int DISCOUNT_PAR_SALES = 7;
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
//	/**
//	* POS区分
//	*/
//	@PageScope
//	public String posKbn;
	/**
	 *　店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;

	/**
	 * 分析開始年月日(戻る対策)
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@PageScope
	public Timestamp analyzeStaPara;

	/**
	 * 分析終了年月日(戻る対策)
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@PageScope
	public Timestamp analyzeEndPara;

	/**
	 * 分析開始年月日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeSta;

	/**
	 * 分析終了年月日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeEnd;

	/**
	 * 分析開始年月日（他サブアプリケーション遷移用）
	 */
	@RedirectScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doHmma02202,doHmma02204")
	public Timestamp analyzeStaRedirect;

	/**
	 * 分析終了年月日（他サブアプリケーション遷移用）
	 */
	@RedirectScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doHmma02202,doHmma02204")
	public Timestamp analyzeEndRedirect;

	/*----------------------------------------------*/
	/* ロジック										*/
	/*----------------------------------------------*/
//	/**
//	 * 店舗グループ処理
//	 */
//	protected void tenpoGroup(){
//		//店舗グループリスト取得
//		this.schTenpoGroupItems =
//			this.tenpoGroupLogic.getTenpoGroupLis(
//					this.getHansokuUserDto().getCompanyCd(),	//会社コード
//					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
//					false,										//所属権限グループ表示
//					false, 										//権限内店舗グループ表示
//					true);										//権限内単独店舗表示
//		//店舗グループ初期値セット(リスト存在する場合)
//		if( GrStr.isBlank(this.schTenpoGroup) && this.schTenpoGroupItems.size() >= 1 )
//			this.schTenpoGroup = this.schTenpoGroupItems.get(0).getValue();
//		//選択店舗グループ名取得
//		if( !GrStr.isBlank(this.schTenpoGroup) )
//			this.selectTenpoGroupName =
//				this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();
//		//権限店舗グループ区分セット
//		if( this.schTenpoGroupItems.size() >= 1 )
//			this.kengenTenpoGroupKbn = this.tenpoGroupLogic.kengenTnpoGroupDto.getTenpoGroupKbn();
//	}


	/**
	 * 店舗グループ初期処理
	 * groupFlg:true=グループ単位　false=単独店舗単位
	 */
	protected void initTenpoGroup(boolean groupFlg){

		//店舗グループリスト取得
		List<TenpoGroupDto> tenpoGroupItems =
			this.tenpoGroupLogic.getTenpoGroup(
					this.getHansokuUserDto().getCompanyCd(),	//会社コード
					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
					groupFlg,										//所属権限グループ表示
					groupFlg, 										//権限内店舗グループ表示
					true);										//権限内単独店舗表示

		//リストが存在しなかった場合NULLを設定してリターン
		if(tenpoGroupItems.size() == 0){
			this.schTenpoGroup = null;
			this.selectTenpoGroupName = null;
			this.kengenTenpoGroupKbn = null;
			return;
		}

		//権限店舗グループ区分セット
		this.kengenTenpoGroupKbn = this.tenpoGroupLogic.kengenTnpoGroupDto.getTenpoGroupKbn();

		//初期店舗グループセット
		TenpoGroupDto selTenpoGroupDto = null;
		if( GrStr.isBlank(this.schTenpoGroup)  ){
			//選択店舗グループがNULLの場合、リストの先頭を設定
			selTenpoGroupDto = tenpoGroupItems.get(0);
		}else{
			//選択店舗グループが設定済みの場合、リスト内に選択店舗グループがあるか検索
			for(TenpoGroupDto tenpoGroupDto : tenpoGroupItems){
				if(this.schTenpoGroup.equals(tenpoGroupDto.getTenpoGroupNo().toString())){
					//リスト内に選択店舗グループがある場合、その店舗を設定
					selTenpoGroupDto = tenpoGroupDto;
					break;
				}
			}
			//リスト内に選択店舗グループがない場合、その店舗グループは選択できないため、リストの先頭を設定
			if(selTenpoGroupDto == null)selTenpoGroupDto = tenpoGroupItems.get(0);
		}

		//選択店舗グループNO設定
		this.schTenpoGroup = selTenpoGroupDto.getTenpoGroupNo().toString();

		//選択店舗グループ名設定
		this.selectTenpoGroupName = selTenpoGroupDto.getTenpoGroupName();

		//選択店舗グループ区分設定
		this.selectTenpoGroupKbn = selTenpoGroupDto.getTenpoGroupKbn();

	}

	/**
	 * 店舗グループ名・区分設定処理
	 */
	protected void setTenpoGroupName(){
		//選択店舗グループ名・区分取得
		if( !GrStr.isBlank(this.schTenpoGroup) ){
			TenpoGroupDto selTenpoGroupDto = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup));
			//選択店舗グループ名設定
			this.selectTenpoGroupName = selTenpoGroupDto.getTenpoGroupName();
			//選択店舗グループ区分設定
			this.selectTenpoGroupKbn = selTenpoGroupDto.getTenpoGroupKbn();
		}

	}

	/**
	 * 分析期間入力チェック
	 * 　チェック項目
	 * 　１．開始日が終了日よりも過去日で入力されているかどうか
	 * 　２．分析最大期間を超過しているかどうか
	 */
	protected void analyzeValidation(final Timestamp analyzeSta,final Timestamp analyzeEnd) {

		//開始日入力チェック
		if(analyzeSta == null){
			throw new SRuntimeException("Eapp1231");
		}

		//終了日入力チェック
		if(analyzeEnd == null){
			throw new SRuntimeException("Eapp1232");
		}

		// 開始日が終了日より未来日の場合は入力エラー
		final String staStr = GrDate.timestampToStr( analyzeSta, "yyyyMMdd" );
		final long staLong = Long.valueOf( staStr );
		final String endStr = GrDate.timestampToStr( analyzeEnd, "yyyyMMdd" );
		final long endLong = Long.valueOf( endStr );
		if( staLong > endLong ) {
			throw new SRuntimeException( "Iapp1231" );
		}

		// 終了日に未来日が入力された場合はエラー
		final String nowtimeStr = GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyyMMdd" );
		final long nowtimeLong = Long.valueOf( nowtimeStr );
		if( endLong > nowtimeLong ) {
			throw new SRuntimeException( "Iapp1233" );
		}

		// 分析を行う限界の期間(月単位)を取得
		final Integer limitMonth =
			this.hmCommonLogic.getIntegerParam( null, null, "analyze.limit.month" );
		if( null == limitMonth || 0 == limitMonth) {
			// 限界期間が設定されていない場合はエラーなし
			return;
		}
		// 開始日付から分析期間の限界の日時を取得
		final Calendar staCal = Calendar.getInstance();
		staCal.setTime( analyzeSta );
		staCal.add( Calendar.MONTH, limitMonth );
		final java.util.Date limitDate = staCal.getTime();
		final String limitDateStr = GrDate.dateToStr( limitDate, "yyyyMMdd" );
		final long limitDateLong = Long.valueOf( limitDateStr );
		// 分析最大期間を超過している場合は入力エラー
		if( limitDateLong <= endLong ) {
			final List<Integer> li = new ArrayList<Integer>();
			li.add( limitMonth );
			throw new SRuntimeException( "Iapp1232", li.toArray() );
		}
	}

	/*----------------------------------------------*/
	/* 画面遷移メソッド								*/
	/*----------------------------------------------*/
	public Class doHmma02300(){

		if(this.analyzeStaPara != null && this.analyzeEndPara != null){
			//分析せず画面遷移する場合は分析した時のデータに戻す
			this.analyzeSta = this.analyzeStaPara;
			this.analyzeEnd = this.analyzeEndPara;
		}

		return Hmma02300Page.class;
	}
	/**
	 * 売上高平均
	 * @author shimajiri;2010/07/30
	 * @return
	 */
	public Class doHmma02301(){

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02301Page.class;
	}

	/**
	 * 入客数平均
	 * @author shimajiri;2010/07/30
	 * @return
	 */
	public Class doHmma02302(){

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02302Page.class;
	}

	/**
	 * 客席回転数平均
	 * @author shimajiri;2010/07/30
	 * @return
	 */
	public Class doHmma02303(){

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02303Page.class;
	}

	/**
	 * 一人当たり単価平均
	 * @author shimajiri;2010/07/30
	 * @return
	 */
	public Class doHmma02304(){

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02304Page.class;
	}

	/**
	 * 一人当たり注文数平均
	 * @author shimajiri;2010/07/30
	 * @return
	 */
	public Class doHmma02305(){

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02305Page.class;
	}

	/**
	 * 客層別入客数
	 * @author shimajiri;2010/08/03
	 * @return
	 */
	public Class doHmma02306(){

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02306Page.class;
	}

	/**
	 * 割引利用率
	 * @author shimajiri;2010/08/03
	 * @return
	 */
	public Class doHmma02307(){

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02307Page.class;
	}

	/**
	 * 天候割合
	 * @author shimajiri;2010/08/03
	 * @return
	 */
	public Class doHmma02308(){

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02308Page.class;
	}

	/**
	 * 曜日割合
	 * @author shimajiri;2010/08/03
	 * @return
	 */
	public Class doHmma02309(){

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02309Page.class;
	}

	/**
	 * 売上高別行程比較２
	 * @author shimajiri;2010/07/30
	 * @return
	 */
	public Class doHmma02310(){

		if(this.analyzeStaPara != null && this.analyzeEndPara != null){
			//分析せず画面遷移する場合は分析した時のデータに戻す
			this.analyzeSta = this.analyzeStaPara;
			this.analyzeEnd = this.analyzeEndPara;
		}

		return Hmma02310Page.class;
	}

	/**
	 * スタッフ必要人数算出
	 * @author shimajiri;2010/07/30
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeStaRedirect,analyzeEndRedirect,schTenpoGroupRedirect")
	public Class doHmma02202(){

		if(this.analyzeStaPara != null && this.analyzeEndPara != null){
			//分析せず画面遷移する場合は分析した時のデータに戻す
			this.analyzeSta = this.analyzeStaPara;
			this.analyzeEnd = this.analyzeEndPara;
		}
		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		this.schTenpoGroupRedirect = this.schTenpoGroup;

		return Hmma02202Page.class;
	}

	/**
	 * 天候別販売分析
	 * @author shimajiri;2010/07/30
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeStaRedirect,analyzeEndRedirect,schTenpoGroupRedirect")
	public Class doHmma02204(){

		if(this.analyzeStaPara != null && this.analyzeEndPara != null){
			//分析せず画面遷移する場合は分析した時のデータに戻す
			this.analyzeSta = this.analyzeStaPara;
			this.analyzeEnd = this.analyzeEndPara;
		}

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;
		this.schTenpoGroupRedirect = this.schTenpoGroup;

		return Hmma02204Page.class;
	}

	/**
	 * 営業分析メニュー
	 * @author shirokawa;2010/09/11
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeStaRedirect,analyzeEndRedirect,schTenpoGroupRedirect")
	public Class doHmma02200(){

		//分析せず画面遷移する場合は分析した時のデータに戻す
		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;
		this.schTenpoGroupRedirect = this.schTenpoGroup;

		return Hmma02200Page.class;
	}

	/**
	 * FLコスト
	 * @author shimajiri;2010/11/05
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeStaRedirect,analyzeEndRedirect,schTenpoGroupRedirect")
	public Class doHmma02201(){

		if(this.analyzeStaPara != null && this.analyzeEndPara != null){
			//分析せず画面遷移する場合は分析した時のデータに戻す
			this.analyzeSta = this.analyzeStaPara;
			this.analyzeEnd = this.analyzeEndPara;
		}

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;
		this.schTenpoGroupRedirect = this.schTenpoGroup;

		return Hmma02201Page.class;
	}

	/**
	 * 原材料
	 * @author shimajiri;2010/11/05
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeStaRedirect,analyzeEndRedirect,schTenpoGroupRedirect")
	public Class doHmma02205(){

		if(this.analyzeStaPara != null && this.analyzeEndPara != null){
			//分析せず画面遷移する場合は分析した時のデータに戻す
			this.analyzeSta = this.analyzeStaPara;
			this.analyzeEnd = this.analyzeEndPara;
		}

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;
		this.schTenpoGroupRedirect = this.schTenpoGroup;

		return Hmma02205Page.class;
	}

}