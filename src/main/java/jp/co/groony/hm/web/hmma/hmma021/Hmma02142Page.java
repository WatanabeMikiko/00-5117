/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.IOException;
import java.math.BigDecimal;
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
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 会計別売上－会計別
 * @author matuda
 */
public class Hmma02142Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 遷移元との連携項目（パラメータ） */
	/*----------------------------------------------*/
	/**
	 * 選択中顧客担当コード(販促ユーザーID)
	 */
	@PageScope
	public String selectHaUserId;
	/**
	 * 選択中消費者種別コード（汎用マスター　アイテムコード）
	 */
	@PageScope
	public String selectSalConsumerKbn;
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

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02142";

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/
	/**
	 * 選択中項目名
	 */
	@PageScope
	public String selectName;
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
	 * 来店人数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salHeadCount;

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
	 * 文字数カットレジ担当者名
	 */
	@PageScope
	public String selCutRegUserNameDsp;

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

	/**
	 * 客単価（表示用）
	 */
	@PageScope
	public String sumSalTotalPerHeadCntDisp;

	/**
	 * 新規顧客フラグ
	 */
	@PageScope
	public boolean firstVisitFlg;

	/**
	 * 指名フラグ
	 */
	@PageScope
	public boolean salNominateFlg;

	// ↑↑↑↑↑↑↑内訳一覧↑↑↑↑↑↑↑

	/**
	 * 時間帯リスト（営業開始基準時間から２４時間）
	 */
	@PageScope
	public List<FormListDto> timelyItems;

	/**
	 * 時間帯　時間別
	 */
	@PageScope
	@Required
	public Integer timely;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	/**
	 * テンプレート一覧画面のソートタイプ(集計ページパラメータ)
	 */
	@PageScope
	public String sortType02142;

	/**
	 * 売上TBL 検索キー
	 */
	@PageScope
	public SalesSKey skey;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ
	 */
	@PageScope
	public boolean listSelected;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02142Logic hmma02142Logic;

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
		if (null == this.hansokuUserDto.getCompanyCd()
				|| null == this.openDate
				|| null == this.schTenpoGroup )
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//選択店舗グループ名取得
		this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();
		//選択販促ユーザをDBから取得
		if( !GrStr.isBlank(this.selectHaUserId) )this.selectName = this.hmma02142Logic.getHansokuUserDto(this.hansokuUserDto.getCompanyCd(), this.selectHaUserId).getHaUserName();
		//選択消費者種別取得
		/* Change start n.shinki 年代マスタの設定 */
//		if( !GrStr.isBlank(this.selectSalConsumerKbn) )this.selectName = this.hmCommonLogic.getItemName(HmConst.HCD_CONSUMER_KBN, this.selectSalConsumerKbn );
		if( !GrStr.isBlank(this.selectSalConsumerKbn) )this.selectName = this.hmma02142Logic.getConsumerKbnName( this.hansokuUserDto.getCompanyCd(), this.selectSalConsumerKbn);
		/* Change end n.shinki 年代マスタの設定 */

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//時間帯リスト取得（営業時間帯未登録は0時~23時）
		if( null == this.timelyItems )this.timelyItems = this.hmma02142Logic.getTimelyFormList( this.hansokuUserDto.getCompanyCd(), officeCd);

		// 検索
		this.serch();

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

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		//時間帯指定ない場合現在の時間帯取得（デフォルト値）
		if( null == this.timely )this.timely = Integer.valueOf(HmConst.TIMELY_ALLCD).intValue();
		//検索キー生成
		this.skey = new SalesSKey();
		//検索キーセット
		this.skey.setSchCompanyCd(this.hansokuUserDto.getCompanyCd()); 														//会社コードセット
		this.skey.setCutKyaNameSize( this.hmCommonLogic.getIntegerParam(null, null,"hmma02142.kyaName.cutsize") );			//顧客名表示文字数
		this.skey.setCutSalHuNameSize(this.hmCommonLogic.getIntegerParam(null, null,"hmma02142.huName.cutsize")	);			//担当者表示文字数
		this.skey.setSchOpenDate( this.openDate );																			//検索営業日取得
		this.skey.setSchSalKyaTantouCd( GrStr.isBlank( this.selectHaUserId ) ? null : this.selectHaUserId );				//顧客担当コード
		this.skey.setSchSalConsumerKbn( GrStr.isBlank( this.selectSalConsumerKbn ) ? null : this.selectSalConsumerKbn );	//消費者区分コード
		this.skey.setSchSalReturnedFlg( HmConst.POS_RETURNED_SAL );															//返品伝票区分(購入データ)
		this.skey.setSchOfficeCd(officeCd);																					//支店コード（店舗コード）
		this.skey.setFirstAndRepeaterFlg(true);																				//新規・リピート取得フラグ
		this.skey.setIsZeinuki(this.dispZeinuki);																			//新規・リピート取得フラグ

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

		if (GrStr.isBlank(this.sortType02142))
			this.sortType02142 = HmConst.SORT_SALES_DATE_ASC;

		// 購入履歴の取得（ページ単位）
		this.saleTimeItems = this.hmma02142Logic.getSalesExpLis(
				// ソート初期値登録(購入日付降順)
				this.skey, this.sortType02142, 0 , 0 );

		// 返品(負数)、税抜対応
		for(SalesExpDto salExpDto : this.saleTimeItems) {

			if(0 > salExpDto.getSalHeadCount() || 0 > salExpDto.getSalTotalSum()) {
				// 客数、売上高が 0 未満の場合 客単価 を 0 とする
				salExpDto.setSalTotalPerHeadCnt(BigDecimal.ZERO);
			}

		}


		//選択曜日取得
		this.selectWeekText = GrDate.getDayOfWeek( this.openDate );

	}


	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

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
		return HmConst.JS_CALL_SALES + "(" + this.officeCd + "," + this.salTermId + "," + this.salesNo + ")";

	}



	/**
	 * 時間別内訳の当社担当者名ツールチップのダイナミックプロパティ
	 *
	 * @return
	 */
	public String getHuNameTpTitle() {
		return this.saleTimeItems.get(this.saleTimeIndex).getSalHaUserName();
	}

	/**
	 * 時間別内訳のレジ担当者名ツールチップのダイナミックプロパティ
	 *
	 * @return
	 */
	public String getRegNameTpTitle() {
		return this.saleTimeItems.get(this.saleTimeIndex).getSalRegUserName();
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

		String ret = "";

		//奇数行
		if(( this.saleTimeIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		//右揃え
		ret += HmConst.CLASS_CELL_RIGHT;

		return ret;

	}
	/**
	 * 選択項目名表示制御
	 * @return 選択項目が有る場合表示（担当者別・客層別からリンク）
	 */
	public String getSelectNameDspStyle(){

		if( !GrStr.isBlank(this.selectName ) ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}
	}

	/**
	 * 公開会員番号
	 * @return
	 */
	public String getPublicKaiinNo(){
		if(this.saleTimeItems == null || this.saleTimeItems.size() == 0)return null;
		return this.kokyakuLogic.getPublicKaiinNo(this.hansokuUserDto.getCompanyCd(), this.saleTimeItems.get(this.saleTimeIndex).getSalKaiinNo());
	}

}
