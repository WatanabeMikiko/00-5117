package jp.co.groony.hm.web.hmma.hmma022;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmma.hmma025.Hmma02500Page;

/**
 * 予約一覧
 * AMサロン様カスタマイズ
 * @author shirokawa
 */
public class Hmma02272Page extends Hmma022Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 予約一覧
	 */
	@PageScope
	public List<Hmma02272ReservationListDto> reservationListItems;

	/**
	 * 予約一覧インデックス
	 */
	@PageScope
	public Integer reservationListIndex;

	/**
	 * 表示用予約ID
	 */
	@PageScope
	public String reservationIdDisp;

	/**
	 * 予約年月日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/M/d")
	public Timestamp reservationDate;

	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaName;

	/**
	 * 表示用年齢
	 */
	@PageScope
	public String kyaAgeDisp;

    /**
     * 売上金額
     */
	@PageScope
	@NumberConverter(pattern="\\#,##0;\\▲#,##0")
	public Integer sadSaleProceeds;

	/**
	 * 返金金額
	 */
	@PageScope
	@NumberConverter(pattern="\\#,##0;\\▲#,##0")
	public Integer returnPrice;

	/**
	 * 表示用入金金額
	 */
	@PageScope
	@NumberConverter(pattern="\\#,##0;\\▲#,##0")
	public Integer depositDisp;

	/**
	 * 商品名
	 */
	@PageScope
	public String gdsGoodsName;

	/**
	 * 表示用来店
	 */
	@PageScope
	public String visitDisp;

	/**
	 * 表示用支払い状況
	 */
	@PageScope
	public String paymentStatusDisp;

	/**
	 * 表示用支払い種別
	 */
	@PageScope
	public String paymentTypeDisp;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 分析開始年月日
	 * メニュー画面での入力値を保持する
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeSta;

	/**
	 * 分析終了年月日
	 * メニュー画面での入力値を保持する
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeEnd;

	/**
	 * 分析開始年月日
	 * メニュー画面での入力値を保持する
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp analyzeStaPara;

	/**
	 * 分析終了年月日
	 * メニュー画面での入力値を保持する
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp analyzeEndPara;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

//	/**
//	 * 画面ID
//	 */
//	@PageScope
//	private static final String PAGE_ID = "hmma_hmma022_hmma02271";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02272Logic hmma02272Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
//		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,PAGE_ID, PAGE_ID)) {
//			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
//		}

		//他サブアプリケーションから分析開始・終了年月日が受け渡された場合設定する
		if(this.analyzeStaRedirect != null && this.analyzeEndRedirect != null){
			this.analyzeSta = this.analyzeStaRedirect;
			this.analyzeStaRedirect = null;
			this.analyzeEnd = this.analyzeEndRedirect;
			this.analyzeEndRedirect = null;
		}

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//店舗グループセット
		this.initTenpoGroup(false);

		this.analyzeStaPara = this.analyzeSta;
		this.analyzeEndPara = this.analyzeEnd;

		//予約一覧集計作成
		this.createReservationList();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender()throws ParseException{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//店舗グループ名設定
		this.setTenpoGroupName();

		return null;
	}

	/**
	 * 店舗選択
	 * @return
	 */
	public Class<?> doSelectTenpoGroup() {

		//予約一覧集計作成
		this.createReservationList();

		return null;
	}

	/**
	 * 表の作成メソッド
	 * @return
	 */
	public Class<?> doCreate() {

		this.analyzeStaPara = this.analyzeSta;
		this.analyzeEndPara = this.analyzeEnd;

		//予約一覧集計作成
		this.createReservationList();

		return null;
	}

	/**
	 * 予約一覧集計作成
	 */
	public void createReservationList() {

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//予約一覧集計
		this.reservationListItems = this.hmma02272Logic.selectReservationList(this.getHansokuUserDto().getCompanyCd(), officeCd, this.analyzeStaPara, this.analyzeEndPara);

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

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String getReservationListRowStyleClass() {
		String ret = "";
		//偶数行
		if(( this.reservationListIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;
		return ret;
	}

	/**
	 * 表示用年齢のクラス
	 * @return
	 */
	public String getKyaAgeDispTdStyleClass() {
		String ret = HmConst.CLASS_RIGHT_BORDER;
		if(!"-".equals(this.kyaAgeDisp)) ret += HmConst.CLASS_CELL_RIGHT;
		return ret;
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
	 * 店舗グループアイコン設定
	 * @return
	 */
	public String gettenpoGroupIconStyleClass(){
		return HmConst.TENPO_GROUP_KBN_ONE.equals(this.selectTenpoGroupKbn) ? HmConst.CLASS_ICO_SHOP : HmConst.CLASS_ICO_GROUP;
	}

	/**
	 * RFM分析への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class<?> doHmma02500() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02500Page.class;
	}

}
