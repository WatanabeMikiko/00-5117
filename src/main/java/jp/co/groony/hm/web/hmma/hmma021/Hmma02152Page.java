/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.SalesExpDto;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 商品別売上＞営業日詳細
 *
 * @author matuda
 */
public class Hmma02152Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 遷移元との連携項目（パラメータ） */
	/*----------------------------------------------*/

	/**
	 * 選択日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Date openDate;
	/**
	 * 選択曜日
	 */
	@PageScope
	public String selectWeekText;
	/**
	 * 時間帯　時間別
	 */
	@PageScope
	@Required
	public Integer timely;
	/**
	 * 選択中商品名　商品別＞時間別・商品別＞曜日別
	 */
	@PageScope
	public String selectGoodsName;
	/**
	 * 選択中商品ＩＤ 商品別＞時間別・商品別＞曜日別
	 */
	@PageScope
	public String selectGoodsId;


	/*----------------------------------------------*/
	/* 子画面との連携項目 */
	/*----------------------------------------------*/
	/**
	 * オフィスコード
	 */
	@PageScope
	public Integer officeCd;
	/**
	 * 端末番号
	 */
	@PageScope
	public String salTermId;
	/**
	 * レシートＮｏ（購入商品詳細画面・ポイント詳細画面）
	 */
	@PageScope
	public Integer salesNo;
//
//	/**
//	 * サブウインドウの戻り先
//	 */
//	@SubapplicationScope
//	public Class windowRetPage;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02152";

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 */
	@PageScope
	public String groupName;
	// ↓↓↓↓↓↓↓↓内訳一覧↓↓↓↓↓↓↓↓
	/**
	 * 売上時間別のIndex
	 */
	@PageScope
	public int saleTimeIndex;

	/**
	 * 売上時間別リスト
	 */
	@PageScope
	public List<SalesExpDto> saleTimeItems;

	/**
	 * 会計時間
	 */
	@PageScope
	@TimestampConverter(pattern = "HH:mm:ss")
	public Timestamp salSalesDate;

	/**
	 * 会員番号
	 */
	@PageScope
	public String salKaiinNo;

	/**
	 * 顧客名(購入明細へのパラメータ)
	 */
	@PageScope
	public String salKyaName;

	/**
	 * 文字数カット顧客名
	 */
	@PageScope
	public String selCutKyaNameDsp;

	/**
	 * 販売数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sadAmountSum;

	/**
	 * 当社担当者名(購入明細へのパラメータ)
	 */
	@PageScope
	public String salHaUserName;

	/**
	 * 文字数カット当社担当者名
	 */
	@PageScope
	public String selCutHaUserNameDsp;

	/**
	 * 購入金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long salTotalSum;

	/**
	 * 割引金額(購入明細へのパラメータ)
	 */
	@PageScope
	public Integer salDiscountPrice;

	/**
	 * ポイント発生分
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer salAccrualPoint;

	/**
	 * ポイント消費分
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer salUsePoint;

	/**
	 * 累計ポイント
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer salTotalPoint;

	// ↑↑↑↑↑↑↑内訳一覧↑↑↑↑↑↑↑

//	/**
//	 * １ページのデータ件数リスト
//	 */
//	@SubapplicationScope
//	public List<FormListDto> pageLimit02152Items;

	/**
	 * 時間帯リスト（営業開始基準時間から２４時間）
	 */
	@PageScope
	public List<FormListDto> timelyItems;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/
//
//	/**
//	 * テンプレート一覧画面のページ番号
//	 */
//	@SubapplicationScope
//	public int pageNum02152;

	/**
	 * テンプレート一覧画面のソートタイプ(集計ページパラメータ)
	 */
	@SubapplicationScope
	public String sortType02152;

//	/**
//	 * テンプレート一覧画面の１ページのデータ表示件数
//	 */
//	@SubapplicationScope
//	@Required
//	public String pageLimit02152;

	/**
	 * 売上TBL 検索キー(売上集計で使用の為@SubapplicationScope)
	 */
	@SubapplicationScope
	public SalesSKey skey;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ
	 */
	@PageScope
	public boolean listSelected;

//	/**
//	 * １ページ目表示フラグ(ページ遷移:false比較表選択:true)
//	 */
//	@SubapplicationScope
//	public boolean initPageFlg;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02152Logic hmma02152Logic;

	/**
	 * 顧客共通ロジック
	 */
	public transient KokyakuLogic kokyakuLogic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		 // 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd() || null == this.openDate || null == this.selectGoodsId)
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd =
			this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//商品名取得
		this.selectGoodsName = this.hmma02152Logic.getGoodsDto(this.hansokuUserDto.getCompanyCd(), this.selectGoodsId).getGdsGoodsName();
//		// 戻り値セット
//		this.windowRetPage = Hmma02152Page.class;
//		// １ページのデータ件数リストの設定
//		this.pageLimit02152Items = this.hmCommonLogic.getFormList(null,HmConst.HCD_LISTNUM_CD);

//		時間帯リスト取得（営業時間帯未登録は0時~23時）
		if( null == this.timelyItems )this.timelyItems =
			this.hmma02152Logic.getTimelyFormList( this.hansokuUserDto.getCompanyCd(), officeCd );

		// 検索
		this.serch();

//		if( null != this.timely || null != this.weekText ){
//			if( null != this.timely ){
//				this.groupName = timely.toString() + "時台";
//			}else{
//				this.groupName = this.weekText + "曜日";
//			}
//		}

		return null;
	}

	/**
	 * 描画前処理
	 *
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 表示件数リスト選択時処理
		if (true == this.listSelected) {
			this.doSerch();
		}
		this.listSelected = false;

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 再表示ボタン処理
	 */
	public Class<?> doSerch() {

//		// １ページ目表示フラグセット
//		this.initPageFlg = true;
		// 購入履歴取得
		this.serch();

		return null;
	}

	/**
	 * 検索一覧取得処理
	 *
	 * @param initPageFlg
	 * @param skey
	 */
	private void serch() {
		//時間帯指定ない場合現在の時間帯取得（デフォルト値）
		if( null == this.timely )this.timely = Integer.valueOf(HmConst.TIMELY_ALLCD).intValue();

//		// 検索キーセット
//		this.skey = this.hmma02152Logic.skeySetByDay(this.hansokuUserDto
//				.getCompanyCd(), 																		// 会社コードセット
//				upSalesDate, 																			// 検索日(Timestamp)
//				this.hmCommonLogic.getIntegerParam(null, null,"hmma02152.kyaName.cutsize"), 			// 顧客名表示文字数
//				this.hmCommonLogic.getIntegerParam(null, null,"hmma02152.huName.cutsize"));			// 担当者表示文字数

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd =
			this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//検索キー生成
		this.skey = new SalesSKey();
		//検索キーセット
		this.skey.setSchCompanyCd(this.hansokuUserDto.getCompanyCd()); //会社コードセット
		this.skey.setSchOfficeCd(officeCd); 							//オフィスコードセット
		this.skey.setCutKyaNameSize( this.hmCommonLogic.getIntegerParam(null, null,"hmma02152.kyaName.cutsize") );		//顧客名表示文字数
		this.skey.setCutSalHuNameSize(this.hmCommonLogic.getIntegerParam(null, null,"hmma02152.huName.cutsize")	);		//担当者表示文字数
		this.skey.setSchOpenDate( openDate );	//検索営業日取得
		this.skey.setIsZeinuki( this.dispZeinuki );	//税抜フラグ取得


		if( null != this.skey && null != this.timely ){
			//時間帯セット
			if( this.timely == Integer.valueOf(HmConst.TIMELY_ALLCD).intValue() ){
				//全時間帯指定の場合時間帯nullで検索なし。
				this.skey.setTimely( null );
			}else{
				//時間帯検索キー指定
				if( this.timely <= 9 ){
					this.skey.setTimely("0" + Integer.toString( this.timely ));
				}else{
					this.skey.setTimely(Integer.toString( this.timely ));
				}
			}

		}


//		if( null != this.skey && null != this.timely && null != this.weekCd ){
//			if( null != this.timely ){
//				//時間帯セット
//				if( this.timely <= 9 ){
//					this.skey.setTimely("0" + Integer.toString( this.timely ));
//				}else{
//					this.skey.setTimely(Integer.toString( this.timely ));
//				}
//			}else{
//				//曜日帯セット
//				this.skey.setWeekCd(this.weekCd);
//			}
//
//		}





//		// 営業曜日が存在しない場合は検索中止
//		if (null == this.skey) {
//			return;
//		}

		if (GrStr.isBlank(this.sortType02152))
			this.sortType02152 = HmConst.SORT_SALES_DATE_ASC;

//		// 全件数取得
//		this.allDataCnt = this.hmma02152Logic.getSalesExpCntByGoodsId(this.skey, this.selectGoodsId);

//		// ページ遷移情報を設定
//		this.setPageMoveInfo(this.initPageFlg);
		// 購入履歴の取得（ページ単位）
		this.saleTimeItems = this.hmma02152Logic.getSalesExpLisByGoodsId(
				// ソート初期値登録(購入日付降順)
				this.skey, this.selectGoodsId, this.sortType02152, 0,0);

		//選択曜日取得
		this.selectWeekText = GrDate.getDayOfWeek( openDate );

	}

//	/**
//	 * メニュー画面遷移
//	 *
//	 * @return
//	 */
//	@TakeOver(type = TakeOverType.INCLUDE)
//	public Class doHmma02100() {
//
//		// メニュー画面に遷移
//		return Hmma02100Page.class;
//	}
//
//	/**
//	 * 会計売上画面遷移
//	 *
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
//	public Class doHmma02103() {
//
//		//商品別日付売上
//		return Hmma02103Page.class;
//	}
//
//	/**
//	 * 担当別売上画面遷移
//	 *
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
//	public Class doHmma02123() {
//
//		return Hmma02123Page.class;
//	}
//
//	/**
//	 * 客層別売上画面遷移
//	 *
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
//	public Class doHmma02133() {
//
//		return Hmma02133Page.class;
//	}
//
//	/**
//	 * 日別画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
//	public Class doHmma02113() {
//
//		return Hmma02113Page.class;
//	}
//
//	/**
//	 * 月別画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
//	public Class doHmma02115() {
//
//		return Hmma02115Page.class;
//	}
//
//	/**
//	 * 年別画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
//	public Class doHmma02117() {
//
//		return Hmma02117Page.class;
//	}
//
//	/**
//	 * 時間帯別画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.EXCLUDE)
//	public Class doHmma02111() {
//
//		this.weekCd = null;
//		this.weekText = null;
//
//		return Hmma02111Page.class;
//	}
//
//	/**
//	 * 曜日別画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.EXCLUDE )
//	public Class doHmma02119() {
//
//		this.timely = null;
//
//		return Hmma02119Page.class;
//	}
//	/**
//	 * 戻る
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.EXCLUDE ,properties="pageNum02152" )
//	public Class doBackPage() {
//
//		return this.windowRetPage2;
//
//	}
	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

//	/**
//	 * 詳細画面遷移ボタン
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.EXCLUDE)
//	public Class doHmma02141() {
//
//		//次画面へのパラメータ
//		this.salesNo = this.saleTimeItems.get(this.saleTimeIndex).getSalesNo();
//
//		return Hmma02141Page.class;
//	}


	/**
	 * 会員番号リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getSalKaiinNoLinkOnclick(){

		String ret = null;

		//顧客情報取得
		SalesExpDto selDto = this.saleTimeItems.get(this.saleTimeIndex);
		if(HmConst.KYA_KBN_KOJIN.equals(selDto.getKyaKbn())){
			//顧客詳細（個人）ウインドウの呼び出しJavaScript関数を指定
			ret = HmConst.JS_CALL_KOKYAKUKJ + "(" + selDto.getKokyakuCd() + "," + HmConst.KOKYAKU_VIEWKBN_KIHON + ")";
		}else{
			//顧客詳細（企業）ウインドウの呼び出しJavaScript関数を指定
			ret = HmConst.JS_CALL_KIGYO + "(" + selDto.getKokyakuCd() + "," + HmConst.KOKYAKU_VIEWKBN_KIHON + ")";
		}

		return ret;
	}

	/**
	 * 詳細onclickのダイナミックプロパティ
	 * @return
	 */
	public String getDoHmma02141Onclick(){

		//会計詳細ウインドウの呼び出しJavaScript関数を指定
//		return HmConst.JS_CALL_SALES + "(" + this.saleTimeItems.get(this.saleTimeIndex).getSalesNo() + ")";
		return HmConst.JS_CALL_SALES + "(" + this.officeCd + "," + this.salTermId + "," + this.salesNo + ")";

	}

//	/**
//	 * ページ番号ゲッター
//	 */
//	@Override
//	public void setPageNum(int pageNum) {
//		this.pageNum02152 = pageNum;
//	}
//
//	/**
//	 * ページ番号セッター
//	 */
//	@Override
//	public int getPageNum() {
//		return this.pageNum02152;
//	}
//
//	/**
//	 * １ページのデータ表示件数設定 ※画面子クラスで実装する
//	 */
//	@Override
//	public String getPageLimit() {
//
//		return this.pageLimit02152;
//	}
//
//	/**
//	 * １ページのデータ表示件数取得 ※画面子クラスで実装する
//	 */
//	@Override
//	public void setPageLimit(String pageLimit) {
//		this.pageLimit02152 = pageLimit;
//	}

	/**
	 * 時間別内訳の当社担当者名ツールチップのダイナミックプロパティ
	 *
	 * @return
	 */
	public String getHuNameTpTitle() {
		return this.saleTimeItems.get(this.saleTimeIndex).getSalHaUserName();
	}

	/**
	 * 時間別内訳の店舗名ツールチップのダイナミックプロパティ
	 *
	 * @return
	 */
	public String getKyaNameTpTitle() {
		return this.saleTimeItems.get(this.saleTimeIndex).getSalKyaName();
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getSaleTimerowStyleClass() {
		return (saleTimeIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN
				: HmConst.CLASS_ODD;
	}

//	/**
//	 * HMMN用のレイアウトHTML指定
//	 *
//	 * @return
//	 */
//	public String getLayout() {
//
//		return HmConst.HMMA_LAYOUT_HTML;
//	}

	/**
	 * 公開会員番号
	 * @return
	 */
	public String getPublicKaiinNo(){
		if(this.saleTimeItems == null || this.saleTimeItems.size() == 0)return null;
		return this.kokyakuLogic.getPublicKaiinNo(this.hansokuUserDto.getCompanyCd(), this.saleTimeItems.get(this.saleTimeIndex).getSalKaiinNo());
	}

}
