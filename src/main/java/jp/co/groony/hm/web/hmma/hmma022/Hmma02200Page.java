/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmma.hmma023.Hmma02300Page;
import jp.co.groony.hm.web.hmma.hmma023.Hmma02310Page;
import jp.co.groony.hm.web.hmma.hmma025.Hmma02500Page;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 営業分析メニュー
 * @author ootsubo
 *
 */
public class Hmma02200Page extends Hmma022Page {

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	/**
	 * 自画面ID
	 */
	private final String PAGE_ID = "hmma_hmma022_hmma02200";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02200Logic hmma02200Logic;

/*----------------------------------------------*/
/* 入力項目										*/
/*----------------------------------------------*/
	/**
	 * 分析開始年月日
	 */
	@SubapplicationScope
	@Required(
			target="doHmma02201,doHmma02202,doHmma02203,doHmma02204,doHmma02205,doHmma02206,doHmma02212,doHmma02226,doHmma02219,doHmma02230,doHmma02300,doHmma02310,doHmma02500,doHmma02252")
	@TimestampConverter(
			pattern="yyyy/MM/dd",
			target="doHmma02201,doHmma02202,doHmma02203,doHmma02204,doHmma02205,doHmma02206,doHmma02212,doHmma02226,doHmma02219,doHmma02230,doHmma02300,doHmma02310,doHmma02500,doHmma02252")
	public Timestamp analyzeSta;

	/**
	 * 分析終了年月日
	 */
	@SubapplicationScope
	@Required(
			target="doHmma02201,doHmma02202,doHmma02203,doHmma02204,doHmma02205,doHmma02206,doHmma02212,doHmma02226,doHmma02219,doHmma02230,doHmma02300,doHmma02310,doHmma02500,doHmma02252")
	@TimestampConverter(
			pattern="yyyy/MM/dd",
			target="doHmma02201,doHmma02202,doHmma02203,doHmma02204,doHmma02205,doHmma02206,doHmma02212,doHmma02226,doHmma02219,doHmma02230,doHmma02300,doHmma02310,doHmma02500,doHmma02252")
	public Timestamp analyzeEnd;

	/**
	 * 分析開始年月日（他サブアプリケーション遷移用）
	 */
	@RedirectScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doHmma02300,doHmma02310,doHmma02500")
	public Timestamp analyzeStaRedirect;

	/**
	 * 分析終了年月日（他サブアプリケーション遷移用）
	 */
	@RedirectScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doHmma02300,doHmma02310,doHmma02500")
	public Timestamp analyzeEndRedirect;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		this.checkAuthority();

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		// 画面初期値設定
		this.setFirstValue();

		//アフターフォロー分析で選択した顧客をクリア
		this.hmma02200Logic.allSelectOff(this.request.getRequestedSessionId());

		return null;
	}

	/**
	 * 画面権限チェック
	 *
	 */
	private void checkAuthority() throws Exception {

		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, PAGE_ID ) ) {
			throw new Exception( this.labelHelper.getLabelValue( "E0000002" ) );
		}
	}

	/**
	 * 画面初期値設定
	 *
	 */
	private void setFirstValue() {

		//他サブアプリケーションから分析開始・終了年月日が受け渡された場合設定する
		if(this.analyzeStaRedirect != null && this.analyzeEndRedirect != null){
			this.analyzeSta = this.analyzeStaRedirect;
			this.analyzeStaRedirect = null;
			this.analyzeEnd = this.analyzeEndRedirect;
			this.analyzeEndRedirect = null;
		}

		if( null != this.analyzeSta && null != this.analyzeEnd ) {
			// 入力値チェック
			this.analyzeValidation(this.analyzeSta,this.analyzeEnd);
			return;
		}

		// 分析開始・終了期間の初期値とする日付の計算値を取得
		// マシン日付から当変数の値を日加算した日付を初期値とする
		final Integer startDayAgo =
			this.hmCommonLogic.getIntegerParam( null, null, "analyze.start.day" );
		final Integer endDayAgo =
			this.hmCommonLogic.getIntegerParam( null, null, "analyze.end.day" );

		this.analyzeSta = GrDate.addDate( GrDate.getSysTimestamp(), startDayAgo );
		this.analyzeEnd = GrDate.addDate( GrDate.getSysTimestamp(), endDayAgo );
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// 画面表示制御
		this.setDispObject();

		return null;
	}

	/**
	 * 画面表示ボタン設定
	 *
	 */
	private void setDispObject() {

	}

/*----------------------------------------------*/
/* ページ遷移メソッド(顧客動向分析)				*/
/*----------------------------------------------*/
	/**
	 * [購入動向分析]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeSta,analyzeEnd")
	@Override
	public Class doHmma02219() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		return Hmma02219Page.class;

	}

	/**
	 * [RFM分析]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class doHmma02500() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02500Page.class;
	}

	/**
	 * [再来店分析]ページ遷移（理美容のみ表示）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeSta,analyzeEnd")
	@Override
	public Class doHmma02206() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		return Hmma02206Page.class;

	}

/*----------------------------------------------*/
/* ページ遷移メソッド(商品売れ筋分析)			*/
/*----------------------------------------------*/

	/**
	 * [客層別注文傾向（レコメンド分析）]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeSta,analyzeEnd")
	public Class doHmma02203() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		return Hmma02203Page.class;

	}

	/**
	 * [商品グループ別購買層分析]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeSta,analyzeEnd")
	public Class doHmma02226() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		return Hmma02226Page.class;

	}

/*----------------------------------------------*/
/* ページ遷移メソッド(販売促進分析)				*/
/*----------------------------------------------*/

	/**
	 * [クーポン測定]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeSta,analyzeEnd")
	public Class doHmma02212() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		return Hmma02212Page.class;

	}

	/**
	 * [来店動機別反響分析]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeSta,analyzeEnd")
	public Class<Hmma02253Page> doHmma02253() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		return Hmma02253Page.class;

	}

	/**
	 * [来店動機分析]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeSta,analyzeEnd")
	public Class<Hmma02252Page> doHmma02252() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		return Hmma02252Page.class;

	}

/*----------------------------------------------*/
/* ページ遷移メソッド(店舗分析)					*/
/*----------------------------------------------*/

	/**
	 * [FLコストの算出]ページ遷移（飲食のみ表示）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeSta,analyzeEnd")
	public Class doHmma02201() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		return Hmma02201Page.class;

	}

	/**
	 * [原材料分析]ページ遷移（飲食のみ表示）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeSta,analyzeEnd")
	public Class doHmma02205() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		return Hmma02205Page.class;

	}

	/**
	 * [曜日別1時間当たり必要人数の算出]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeSta,analyzeEnd")
	public Class doHmma02202() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		return Hmma02202Page.class;

	}

	/**
	 * [売上高別高低比較]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class doHmma02300() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02300Page.class;

	}

	/**
	 * [売上高別高低比較2]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class doHmma02310() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02310Page.class;

	}

	/**
	 * [天候別入客数・売上高・販売数]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeSta,analyzeEnd")
	public Class doHmma02204() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		return Hmma02204Page.class;

	}

	/**
	 * アフターフォロー分析へ遷移
	 */
	@Override
	public Class doHmma02230() {

		return Hmma02230Page.class;
	}

	/**
	 * リピート率分析へ遷移
	 * セルトリカスタマイズ
	 */
	public Class doHmma02270() {

		return Hmma02270Page.class;
	}


/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/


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
}
