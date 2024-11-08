/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Timestamp;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HirePurchaseSearchKey;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.ReceivableDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.web.hmma.hmma021.Hmma02100Page;
import jp.co.groony.hm.web.hmma.hmma021.Hmma021E1Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 売掛管理 - 売掛入金一覧
 * @author css m.fujiwara
 * @since 2014.06.16
 *
 */
public class Hmma017A8Page extends Hmma017Page{

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma017_hmma017A8";

	/**
	 * 画面ロジック
	 */
	public Hmma017A8Logic hmma017A8Logic;

	/**
	 * 当社担当区分（null:区分条件解除）
	 */
	public final String ROLE_KBN = null;

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/**
	 * 分割払TBL、売掛金支払履歴TBL 検索キー
	 */
	@SubapplicationScope
	public HirePurchaseSearchKey hirePurchaseSearchKey;
	/**
	 * 売掛出力対象期間From（検索キー）
	 */
	@SubapplicationScope
	public String schReceivableDateFrom;
	/**
	 * 売掛出力対象期間To（検索キー）
	 */
	@SubapplicationScope
	public String schReceivableDateTo;
	/**
	 * 顧客名（検索キー）
	 */
	@SubapplicationScope
	public String schKyaName;
	/**
	 * レジ担当者（検索キー）
	 */
	@SubapplicationScope
	public String schRegTantouCd;
	/**
	 * 施術担当者（検索キー）
	 */
	@SubapplicationScope
	public String schSalesTantouCd;
	/**
	 * 検索条件項目（担当者リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> kyaTantouCdCondItems;
	/**
	 * 検索条件項目（売上担当者リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> schSalesTantouCdItems;
	/**
	 * 検索条件項目（売上店舗リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> schOfficeCdItems;

	/**
	 * 検索条件項目（入金日From）
	 */
	@SubapplicationScope
	public String schPaidDateFrom;
	/**
	 * 検索条件項目(入金日To)
	 */
	@SubapplicationScope
	public String schPaidDateTo;

	/**
	 * 検索条件項目(返品を除く)
	 */
	@SubapplicationScope
	public boolean schReturnExclude;
	/**
	 * 検索条件項目(解約を除く)
	 */
	@SubapplicationScope
	public boolean schCancelExclude;

	/**
	 * 検索条件項目(ダミー入金を除く)
	 */
	@PageScope
	public boolean schDummyExclude;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 売掛入金一覧
	 */
	@PageScope
	public List<ReceivableDto> receivableItems;
	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;
	/**
	 * 会員番号
	 */
	@PageScope
	public String kaiinNo;
	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaName;
	/**
	 * 商品コード
	 */
	@PageScope
	public String goodsId;
	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;
	/**
	 * 金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer goodsPrice;
	/**
	 * 数量
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer amount;
	/**
	 * 合計金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer total;
	/**
	 * 支払日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp receivableDate;
	/**
	 * 頭金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer handsel;
	/**
	 * 売掛金入金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer receipts;
	/**
	 * 当日売掛金残高
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer receivable;
	/**
	 * 前回売掛金入金日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp receivableLastUpdate;
	/**
	 * レジ担当者
	 */
	@PageScope
	public String haUserName;
	/**
	 * 施術担当者
	 */
	@PageScope
	public String salHaUserName;
	/**
	 * 返品フラグ
	 */
	@PageScope
	public boolean returnFlag;
	/**
	 * コースチケット解約フラグ
	 */
	@PageScope
	public boolean courseCancelFlag;
	/**
	 * チャージチケット解約フラグ
	 */
	@PageScope
	public boolean chargeCancelFlag;
	/**
	 * 売掛入金一覧のIndex
	 */
	public int receivableIndex;
	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit017A8Items;
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit017A8Index;
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 売掛金入金合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long receiptsTotal;

	/**
	 * 所属店舗名（ラベル表示用）
	 */
	@PageScope
	public String schOfficeName;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/**
	 * データ検索フラグ(検索を行っていない場合は false)
	 */
	@PageScope
	public boolean searchDataFlag;
	/**
	 * 顧客コード(顧客名リンクのパラメータで使用)
	 */
	@SubapplicationScope
	public Integer kokyakuCd;
	/**
	 * 戻りページ項目維持DTO
	 */
	@SubapplicationScope
	public PageBackUpDto pageBackUpDto;
	/**
	 * 現ページ番号
	 */
	@SubapplicationScope
	public int pageNum017A8;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/**
	 * POSを使用しているかどうかフラグ
	 */
	@PageScope
	public boolean doPosUseFlg;
	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class<?> windowRetPage;
	/**
	 * 50音検索の表示
	 */
	@PageScope
	public boolean dropDownS50Flg;
	/**
	 * 顧客一覧の顧客区分個人フラグ 顧客区分による画面遷移制御
	 */
	@SubapplicationScope
	public boolean kojinFlg;

	/**
	 * クレジットカード消込用表示フラグ
	 */
	@PageScope
	public boolean crDspFlg;

	/**
	 * 売上管理編集権限フラグ
	 */
	@PageScope
	public boolean authUriageEdit;

	/**
	 * 所属店舗リスト内の店舗が１件の場合は true
	 */
	@PageScope
	public Boolean singleOffice;

	/**
	 * 全店以外所属フラグ
	 */
	@PageScope
	public Boolean affiliationNotAllOffice;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page017A8;
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg017A8;
	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum017A8;
	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg017A8;
	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg017A8;
	/**
	 * １ページのデータ表示件数
	 */
	@PageScope
	@Required
	public String pageLimit017A8;

	/*----------------------------------------------*/
	/* 選択商品情報項目								*/
	/*----------------------------------------------*/
	/**
	 * 商品ID
	 */
	@PageScope
	public String gdsGoodsId;
	/**
	 * 公開商品コード
	 */
	@PageScope
	public String gdsPublicGoodsCd;
	/**
	 * 商品名
	 */
	@PageScope
	public String gdsGoodsName;
	/**
	 * 商品グループ名称
	 */
	@PageScope
	public String gdsGoodsGroupName;
	/**
	 * 商品金額フラグ
	 */
	@PageScope
	public boolean goodsPriceFlg;
	/**
	 * 商品金額
	 */
	@NumberConverter(pattern="#,##0円")
	@PageScope
	public Integer gddGoodsPrice;
	/**
	 * 金額手動入力フラグ
	 */
	@PageScope
	public boolean gddPriceInputFlg;
	/**
	 * ダミー入金フラグ
	 */
	@PageScope
	public boolean dummyPaymentFlag;
	/**
	 * 選択フラグ
	 */
	@PageScope
	public boolean selectFlag;

	/*----------------------------------------------*/
	/* CSVエクスポート								*/
	/*----------------------------------------------*/
	/**
	 * CSVエクスポート時にtrue
	 */
	@PageScope
	public boolean csvExportFlg = false;
	/**
	 * tempフォルダー(CSV出力)
	 */
	@PageScope
	public String tmpFolder = "";

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// ログインユーザーの所属店舗グループが単独かどうかを確認
		TenpoGroupDto dto = this.hmma017A8Logic.getUserTenpoGroup(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());
		this.affiliationNotAllOffice = (dto != null && !"0".equals(dto.getTenpoGroupKbn()));

		//サブウインドウの戻り先ページを設定
		this.windowRetPage = Hmma017A8Page.class;
		//検索条件の取得
		//１ページのデータ件数リストの設定
		this.pageLimit017A8Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		//担当者リストの取得
		this.kyaTantouCdCondItems = this.hmma017A8Logic.getTantouLis(this.hansokuUserDto.getCompanyCd(), this.ROLE_KBN);
    	// 売上担当者リストの取得
		this.schSalesTantouCdItems = this.hmma017A8Logic.getTantouLis(this.hansokuUserDto.getCompanyCd(), this.ROLE_KBN);
		// 売上店舗リストの取得
		this.schOfficeCdItems = this.hmma017A8Logic.getOfficeList(this.hansokuUserDto.getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.isLimitedDisplayKokyaku1() & this.affiliationNotAllOffice);

		// 店舗リストに含まれている店舗が１件かどうかを確認
		this.singleOffice = (schOfficeCdItems.size() == 1);
		// 店舗リストに含まれている店舗が１件の場合、店舗名のラベルと店舗コードを取得
		if (this.singleOffice) {
			this.schOfficeCd = schOfficeCdItems.get(0).getValue();
			this.schOfficeName = schOfficeCdItems.get(0).getLabel();
		}

		//分割払TBL、売掛金支払履歴TBL 検索キー初期化
		if( null == this.hirePurchaseSearchKey)this.hirePurchaseSearchKey = new HirePurchaseSearchKey();

		//初期検索
		this.kokyakuSerchByMultiple(false);
		this.searchDataFlag = true;

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma017A8Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

        // 選択商品情報取得
        this.getGoodsInfo();

		//tempフォルダの作成
		if (GrStr.isBlank(this.tmpFolder)) {
			this.tmpFolder = "temp" + "/" +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
		}

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		//クレジットカード消込 表示判定
		this.crDspFlg = this.hmma017A8Logic.getCardReconciliationUse(this.hansokuUserDto.getCompanyCd());

		//売上管理－追加・編集・削除権限取得
		this.authUriageEdit = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_URIAGE, HmConst.FUNC_CD_URIAGE_EDIT);

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page017A8 == null ? 0 : this.page017A8;
		this.clkPrevFlg = this.clkPrevFlg017A8 == null ? false : this.clkPrevFlg017A8;
		this.clkNextFlg = this.clkNextFlg017A8 == null ? false : this.clkNextFlg017A8;
		this.clkLastFlg = this.clkLastFlg017A8 == null ? false : this.clkLastFlg017A8;
		this.lastPageNum = this.lastPageNum017A8 == null ? 0 : this.lastPageNum017A8;

		this.page017A8 = null;
		this.clkPrevFlg017A8 = null;
		this.clkNextFlg017A8 = null;
		this.clkLastFlg017A8 = null;
		this.lastPageNum017A8 = null;
	}

	/**
	 * 複数条件による検索ボタン処理
	 */
	public Class<?> doSerchByMultiple() {

		// データ検索
		this.kokyakuSerchByMultiple( true );

		return null;
	}

	/**
	 * 検索キーセット(複数検索条件検索)
	 * @return
	 */
	private void kokyakuSerchByMultiple( final boolean initPageFlg ){

		//検索一覧取得
		this.serch(initPageFlg);
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 */
	private void serch( final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//分割払TBL、売掛金支払履歴TBL 検索キー
		//デフォルト絞り込み条件セット
		//ログイン者会社コード
		this.hirePurchaseSearchKey.setSchCompanyCd(this.hansokuUserDto.getCompanyCd());

		//オプション絞込条件セット
		//売掛出力対象期間
		this.hirePurchaseSearchKey.setSchReceivableDateFrom(this.schReceivableDateFrom);
		this.hirePurchaseSearchKey.setSchReceivableDateTo(this.schReceivableDateTo);
		//売上店舗コード
		this.hirePurchaseSearchKey.setSchOfficeCd(this.schOfficeCd==null?null:Integer.parseInt(this.schOfficeCd));
		//顧客名
		this.hirePurchaseSearchKey.setSchKyaName(this.schKyaName);
		//レジ担当者コード
		this.hirePurchaseSearchKey.setSchRegTantouCd(this.schSalesTantouCd);
		//施術担当者コード
		this.hirePurchaseSearchKey.setSchSalesTantouCd(this.kyaTantouCdCond);
		//商品コード
		this.hirePurchaseSearchKey.setSchGoodsId(this.schGoodsId);
		//頭文字セット
		this.hirePurchaseSearchKey.setSchKyaKashira(this.kashiraMoji);
		//入金日
		this.hirePurchaseSearchKey.setSchPaidDateFrom(this.schPaidDateFrom);
		this.hirePurchaseSearchKey.setSchPaidDateTo(this.schPaidDateTo);
		//返品、解約を除く
		this.hirePurchaseSearchKey.setSchReturnExclude(this.schReturnExclude);
		this.hirePurchaseSearchKey.setSchCancelExclude(this.schCancelExclude);
		//ダミー入金を除く
		this.hirePurchaseSearchKey.setSchDummyExclude(this.schDummyExclude);

		// ログインユーザーＩＤ
		this.hirePurchaseSearchKey.setHaUserId(this.hansokuUserDto.getHaUserId());
		// 限定検索設定
		this.hirePurchaseSearchKey.setLimitedDisplayKokyaku1(this.isLimitedDisplayKokyaku1() & this.affiliationNotAllOffice);

		//一時テーブル作成
		this.hmma017A8Logic.createTempTable(this.hirePurchaseSearchKey.getSchCompanyCd());

		// 全件数取得
		this.allDataCnt =
			this.hmma017A8Logic.getHirePurchaseCnt(hirePurchaseSearchKey);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 売掛入金一覧の取得（ページ単位）
		this.receivableItems =
			this.hmma017A8Logic.selectAcountsReceivableList(
					hirePurchaseSearchKey,
					this.dispCntFrom-1,
					this.dispCntTo-this.dispCntFrom+1
				);

		if(this.allDataCnt==0) this.searchDataFlag = false;

		//一覧顧客アイコン制御
		if( !HmConst.KYA_KBN_KOJIN.equals(this.kyaKbn) ){
			this.kojinFlg = true;
		}else{
			this.kojinFlg = false;
		}

		//ページ維持項目セット
		this.pageBackUp();

		//売掛金入金合計
		this.receiptsTotal = this.hmma017A8Logic.getReceiptsTotal(this.hirePurchaseSearchKey);

		//一時テーブル削除
		this.hmma017A8Logic.deleteTempTable();

	}

	/**
	 * ページ維持項目セット
	 */
	public void pageBackUp(){

		//ページ維持項目ＤＴＯnull対策
		if( null == this.pageBackUpDto )this.pageBackUpDto = new PageBackUpDto();

		this.pageBackUpDto.setPageItems(this.pageItems);
		this.pageBackUpDto.setPage(this.page);
		this.pageBackUpDto.setNowPageFlg(this.nowPageFlg);
		this.pageBackUpDto.setClkLastFlg(this.clkLastFlg);
		this.pageBackUpDto.setLastPageNum(this.lastPageNum);
		this.pageBackUpDto.setClkPrevFlg(this.clkPrevFlg);
		this.pageBackUpDto.setClkNextFlg(this.clkNextFlg);
		this.pageBackUpDto.setClkPrevBlockFlg(this.clkPrevBlockFlg);
		this.pageBackUpDto.setClkNextBlockFlg(this.clkNextBlockFlg);
		this.pageBackUpDto.setDspPrevFlg(this.dspPrevFlg);
		this.pageBackUpDto.setDspNextFlg(this.dspNextFlg);
		this.pageBackUpDto.setDspPrevBlockFlg(this.dspPrevBlockFlg);
		this.pageBackUpDto.setDspNextBlockFlg(this.dspNextBlockFlg);
		this.pageBackUpDto.setAllDataCnt(this.allDataCnt);
		this.pageBackUpDto.setDispCntFrom(this.dispCntFrom);
		this.pageBackUpDto.setDispCntTo(this.dispCntTo);

	}

	/**
	 * 商品選択ボタン押下
	 * @return
	 */
	public Class<Hmma017A8Page> doSelectGoods() {

		this.getGoodsInfo();

		return null;
	}

	/**
	 * 商品情報取得
	 */
	private void getGoodsInfo() {

		// 選択された商品情報を取得
		if( GrStr.isBlank( this.schGoodsId ) == true ) {
			this.schGoodsId = null;
		} else {
			if( this.schGoodsId != null ) {
				GoodsDto goodsDto = this.hmma017A8Logic.getGoods( this.getHansokuUserDto().getCompanyCd(), this.schGoodsId );
				if( goodsDto != null ) {
					this.gdsGoodsId = goodsDto.getGdsGoodsId();
					this.gdsPublicGoodsCd = goodsDto.getGdsPublicGoodsCd();
					this.gdsGoodsGroupName = goodsDto.getGdsGoodsGroupName();
					this.gdsGoodsName = goodsDto.getGdsGoodsName();

					if( HmConst.REGISTER_ALL.equals( goodsDto.getGdsGoodsPriceFlg() ) ) {
						this.goodsPriceFlg = true;
						this.gddGoodsPrice = goodsDto.getGddGoodsPrice();
						this.gddPriceInputFlg = goodsDto.isGddPriceInputFlg();
					} else {
						this.goodsPriceFlg = false;
					}
				}
			}
		}
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma017A8Page.class;
	}

	/**
	 * 売上管理Top
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02100(){
		return Hmma02100Page.class;
	}

	/**
	 * クレジットカード消込画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021E1() {
		return Hmma021E1Page.class;
	}

	/**
	 * ダミー入金フラグの保存
	 * @return
	 */
	public Class<?> doDummySave() {
		//データ更新
		this.hmma017A8Logic.dummyFlagPaymentSave(this.receivableItems, this.getHansokuUserDto().getHaUserId());
		//更新メッセージを表示 「更新しました。」
		FacesMessageUtil.addInfoMessage("Iapp000b");
		//再検索
		this.serch(true);

		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * ページ番号セッター
	 */
	@Override
	public void setPageNum(int pageNum){

		this.pageNum017A8 = pageNum;
	}
	/**
	 * ページ番号ゲッター
	 */
	@Override
	public int getPageNum(){

		return this.pageNum017A8;
	}
	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit017A8;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {

		this.pageLimit017A8 = pageLimit;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 顧客グループ項目日付の通知
	 *
	 * @return　cssのクラス名
	 */
	public String getreceivablerowStyleClass() {
		String ret = "";

		//偶数行
		if(( this.receivableIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('017A8','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('017A8','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma017A8Form:pageLimit017A8Items:" + this.pageLimit017A8Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit017A8Items.get( this.pageLimit017A8Index );

		this.pageLimit017A8 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit017A8Items.get( this.pageLimit017A8Index );

		if( null == this.pageLimit017A8 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit017A8 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 顧客コードの有無
	 * @return
	 */
	public boolean isKokyakuCdEmpty() {
		if (this.receivableItems.get(this.receivableIndex).getKokyakuCd() == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品金額詳細にonclickイベントを設定
	 * @return
	 */
	public String getDoHmma02616Onclick() {

		return "callHmma02410('" + this.gdsGoodsId + "');";
	}

	/**
	 * 商品情報表示フラグ
	 * @return
	 */
	public boolean isGoodsSelected() {

		if( GrStr.isBlank( this.schGoodsId ) == true ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * リンク項目オンクリックイベント
	 * @return
	 */
	public String getDoHmma01703LinkOnclick() {

		String ret = null;

		//顧客情報取得
		ReceivableDto receivableDto = this.receivableItems.get(this.receivableIndex);
		if(HmConst.KYA_KBN_KOJIN.equals(receivableDto.getKyaKbn())){
			//顧客詳細（個人）ウインドウの呼び出しJavaScript関数を指定
			ret = HmConst.JS_CALL_KOKYAKUKJ + "(" + receivableDto.getKokyakuCd() + "," + HmConst.KOKYAKU_VIEWKBN_KIHON + ")";
		}else{
			//顧客詳細（企業）ウインドウの呼び出しJavaScript関数を指定
			ret = HmConst.JS_CALL_KIGYO + "(" + receivableDto.getKokyakuCd() + "," + HmConst.KOKYAKU_VIEWKBN_KIHON + ")";
		}

		return ret;
	}

	/**
	 * CSVデータのエクスポート
	 *
	 * @throws IOException
	 */
	public void doExport() throws IOException {

		this.csvExportFlg = false;

		//一時テーブル作成
		this.hmma017A8Logic.createTempTable(this.hirePurchaseSearchKey.getSchCompanyCd());

		// 売掛入金一覧の取得
		List<ReceivableDto> receivableDtoList =
			this.hmma017A8Logic.selectAcountsReceivableList(
					hirePurchaseSearchKey,
					0,
					0
				);

		//一時テーブル削除
		this.hmma017A8Logic.deleteTempTable();

		this.hmma017A8Logic.createExportFile(this.tmpFolder, receivableDtoList);
		receivableDtoList.clear();
		receivableDtoList = null;

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder +
			File.separator + HmConst.EXPDATA_CSV_PATH;

		final File file = new File(filename);
		this.response.setContentType( "binary/octet-stream" );

		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser( file.getName() );
		if( false == GrStr.isBlank( ret ) ) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader( "Content-Disposition", disHeader );
		OutputStream os = null;
		try {
			os = response.getOutputStream();
			os.write(FileUtil.getBytes(file));
		} catch (IOException e) {
			Throwable cause = e.getCause();
			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			} else {
//					System.out.println("user cancelled....");
			}
		} finally {
			try {
				if(null != os)os.close();
				os = null;
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();

		this.csvExportFlg = true;
	}

	/**
	 * 売掛入金画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma017A9() {
		return Hmma017A9Page.class;
	}

	/**
	 * 解約フラグ
	 * @return
	 */
	public boolean isCancelFlag(){
		//コースチケット解約かチャージチケット解約の場合は解約
		return this.courseCancelFlag || this.chargeCancelFlag;
	}

	/**
	 * 売掛発生期間
	 * @return
	 */
	public String getReceivableDateDisp(){

		if(GrStr.isBlank(this.hirePurchaseSearchKey.getSchReceivableDateFrom())
				&& GrStr.isBlank(this.hirePurchaseSearchKey.getSchReceivableDateTo())){
			return "-";
		}

		String ret = "";

		if(!GrStr.isBlank(this.hirePurchaseSearchKey.getSchReceivableDateFrom())){
			ret += this.hirePurchaseSearchKey.getSchReceivableDateFrom();
		}

		ret += " ～ ";

		if(!GrStr.isBlank(this.hirePurchaseSearchKey.getSchReceivableDateTo())){
			ret += this.hirePurchaseSearchKey.getSchReceivableDateTo();
		}

		return ret;

	}

	/**
	 * 売掛入金期間
	 * @return
	 */
	public String getPaidDateDisp(){

		if(GrStr.isBlank(this.hirePurchaseSearchKey.getSchPaidDateFrom())
				&& GrStr.isBlank(this.hirePurchaseSearchKey.getSchPaidDateTo())){
			return "-";
		}

		String ret = "";

		if(!GrStr.isBlank(this.hirePurchaseSearchKey.getSchPaidDateFrom())){
			ret += this.hirePurchaseSearchKey.getSchPaidDateFrom();
		}

		ret += " ～ ";

		if(!GrStr.isBlank(this.hirePurchaseSearchKey.getSchPaidDateTo())){
			ret += this.hirePurchaseSearchKey.getSchPaidDateTo();
		}

		return ret;

	}

	/**
	 * 店舗リストの店舗が１つならtrue（所属店舗・売上店舗共用）
	 * @return
	 */
	public boolean isSingleOffice() {return this.singleOffice;}

	/**
	 * 所属店舗リストの先頭店舗名（所属店舗・売上店舗共用）
	 * @return
	 */
	public String getSchOfficeName() {return this.schOfficeName;}

}


