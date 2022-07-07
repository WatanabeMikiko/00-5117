/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CardReconciliationDao;
import jp.co.groony.hm.dao.CardTypeDao;
import jp.co.groony.hm.dto.CardReconciliationDto;
import jp.co.groony.hm.dto.CardReconciliationForExportDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.hm.web.hmma.hmma017.PageBackUpDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * クレジットカード消込
 * @author minamikawa
 */
public class Hmma021E1Page extends Hmma021Page {

	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class windowRetPage;

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021E1";

	/**
	 * 消込処理DAO
	 */
	public CardReconciliationDao CardReconciliationDao;

	/**
	 * カードタイプDAO
	 */
	public CardTypeDao cardTypeDao;


//ページクラスのプロパティ
	/**
	 * 消込一覧
	 */
	@PageScope
	public List<CardReconciliationDto> cardReconciliationItems;
	/**
	 * 消込
	 */
	@PageScope
	public CardReconciliationDto cardReconciliationDto;

//検索項目
	/**
	 * 支払年月日　開始
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doSerch")
	public Timestamp paymentDateSta;

	/**
	 * 支払年月日　終了
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doSerch")
	public Timestamp paymentDateEnd;

	/**
	 * 検索条件項目（カード会社名）
	 */
	@SubapplicationScope
	public List<FormListDto> cardCorpNameItems;
	@SubapplicationScope
	public Integer cardCorpName;

	/**
	 * 検索条件項目（支払店舗検索）
	 */
	@SubapplicationScope
	public List<FormListDto> schOfficeCdItems;
	@SubapplicationScope
	public Integer schOfficeCd;


	/**
	 * 消込処理で検索
	 */
	@SubapplicationScope
	public List<FormListDto> reconSearchFlgItems;
	@SubapplicationScope
	public String reconSearchFlg;

	/**
	 * 売上区分検索
	 */
	@SubapplicationScope
	public List<FormListDto> schSalesDivisionItems;
	@SubapplicationScope
	public String schSalesDivision;

	/**
	 *  顧客名検索
	 */
	@SubapplicationScope
	public String kyaNameCond;

//一覧表示項目
	/**
	 * 一括日付設定チェック
	 */
	public boolean setChk;

	/**
	 * 会社コード
	 */
	public Integer companyCd;

	/**
	 * 店舗コード
	 */
	public Integer officeCd;
	/**
	 * 表示用店舗名称
	 */
	public String officeNameDisp;

	/**
	 * 端末ID
	 */
	public String crTermId;

	/**
	 * 消込番号
	 */
	public Integer cardReconciliationNo;

	/**
	 * レシート番号
	 */
	public Integer salesNo;

	/**
	 * カード種別コード
	 */
	public Integer cardTypeCd;

	/**
	 * カード会社名
	 */
	public String cardTypeName;

	/**
	 * 会員番号
	 */
	@PageScope
	public String kaiinNo;

	/**
	 * 顧客名
	 */
	public String kyaName;

	/**
	 * カード支払日
	 */
	public Timestamp paidDate;

	/**
	 * 売上区分（通常技術）
	 */
	public boolean technicFlag;

	/**
	 * 売上区分（店販）
	 */
	public boolean storeSalesFlag;

	/**
	 * 売上区分（コースチケット）
	 */
	public boolean courseTicketFlag;

	/**
	 * 売上区分（チャージチケット）
	 */
	public boolean chargeTicketFlag;

	/**
	 * 売上区分（表示文字列）
	 */
	public String salesDivision;

	/**
	 * 支払金額
	 */
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer paidAmount;

	/**
	 * 入金額
	 */
	@NumberConverter(pattern="#,##0;#,##0")
	public Integer depositAmount;

	/**
	 * 残高
	 */
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer remainderAmount;

	/**
	 * 備考
	 */
	public String note;

	/**
	 * 作業者
	 */
	public String shopOperator;

	/**
	 * 消込処理フラグ
	 */
	public boolean reconciliationFlag;

	/**
	 * 消込処理日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp reconciliationDate;

	/**
	 * 返品フラグ
	 */
	public boolean returnedFlag;

	/**
	 * 登録ユーザ
	 */
	public String regUser;

	/**
	 * 更新ユーザ
	 */
	public String updUser;

	/**
	 * 登録日付
	 *
	 */
	public Timestamp regDate;

	/**
	 * 更新日付
	 */
	public Timestamp timestamp;

	/**
	 * 合計（支払額）
	 */
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sumPaidAmount;

	/**
	 * 合計（入金額）Integer
	 */
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sumDepositAmount;

	/**
	 * 合計（残高）Integer
	 */
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sumRemainderAmount;

	/**
	 * 消込処理解除フラグ
	 */
	public boolean cancelFlag;

	/**
	 * 作業者（表示用）
	 */
	public String updUserName;

//検索でも一覧でもない項目
	/**
	 * 一括消込年月日
	 */
	@Required(target="doBundleDate")
	@TimestampConverter(pattern="yyyy/MM/dd", target="doBundleDate")
	@PageScope
	public Timestamp bundleDate;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit021E1Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit021E1Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ表示件数
	 */
	@PageScope
	@Required
	public String pageLimit021E1;

	/**
	 * LlitBox戻りページ項目維持DTO
	 */
	@SubapplicationScope
	public PageBackUpDto pageBackUpDto;

	/**
	 * クレジットカード消込引渡し会員特定ID（顧客コードリダイレクト用）
	 */
	@SubapplicationScope
	public String kyaKokyakuCdFor021E1;
	/**
	 * クレジットカード消込引渡し会員特定ID（顧客コード保持用）
	 */
	@SubapplicationScope
	public String kyaKokyakuCd;
	/**
	 * 消込処理日（021E2からのRedirect用）
	 */
	@SubapplicationScope
	public Timestamp listDateRD;
	/**
	 * 消込処理日（save用）
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp svListDateRD;

	/**
	 * １ページのデータ表示件数
	 */
	@PageScope
	@Required
	public String remainderAmountClass;

//PDF
	/**
	 * 最大値
	 */
	@PageScope
	public Long max1;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page021E1;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg021E1;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum021E1;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg021E1;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg021E1;

	/*----------------------------------------------*/
	/*PDF印刷										*/
	/*----------------------------------------------*/

	/**
	 * pdfのプリント時にtrue、画面のonroadでpdfを表示する（PDF印刷）
	 */
	@PageScope
	public boolean pdfPrintFlg = false;
	/**
	 * ユーザデータURL（PDF印刷）
	 */
	@PageScope
	public String hmDataUrl = "";

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * テンプレート一覧画面のソートタイプ(集計ページパラメータ)
	 */
	@SubapplicationScope
	public String sortType021E1;

	// ---------カレンダー表示用--------
	/**
	 * 選択可能最終日
	 */
	@PageScope
	public Date selMaxDate;

	/**
	 * カレンダー選択した事を示すフラグ
	 */
	@PageScope
	public boolean calendarSelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ
	 */
	@PageScope
	public boolean listSelected;

	/**
	 * 偶数奇数の
	 */
	@PageScope
	public Integer cardReconciliationIndex;

	/**
	 * 個人詳細からの遷移時に顧客名を表示するかどうかのフラグ
	 */
	@PageScope
	public boolean dspNameFlg;
	/**
	 * 個人詳細からの遷移時に顧客名を表示する時の顧客名
	 */
	@PageScope
	public String kokyakuName;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * 売上管理編集権限フラグ
	 */
	@PageScope
	public boolean authUriageEdit;


	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma021E1Logic hmma021E1Logic;

	@SubapplicationScope
	public int pageNum021E1;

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
		if (null == this.hansokuUserDto.getCompanyCd())
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//サブウインドウの戻り先ページを設定
		this.windowRetPage = Hmma021E1Page.class;

		if(GrStr.isBlank(this.sortType021E1)){
			//デフォルトソート 昇順
			this.sortType021E1 = HmConst.SORT_SALES_NO_ASC;
		}

		this.kyaKokyakuCd = this.kyaKokyakuCdFor021E1;
		this.svListDateRD = this.listDateRD;

		//初期検索
		this.reconciliationSerch( false );

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		//売上管理閲覧権限取得
		this.authUriageEdit = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_URIAGE, HmConst.FUNC_CD_URIAGE_EDIT);

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//検索項目 初期値セット
		// TODO 遷移元が変化する 判定を追加？
		//１ページのデータ件数リストの設定
		if(null == this.pageLimit021E1Items){
			this.pageLimit021E1Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}
		// カード会社リストの取得
		this.cardCorpNameItems = this.hmma021E1Logic.getCardCorpNameList(this.hansokuUserDto.getCompanyCd());
		// 消込処理リストの取得
		this.reconSearchFlgItems = this.hmma021E1Logic.getReconciliationItemList();
		// 支払店舗リストの取得
		this.schOfficeCdItems = this.hmma021E1Logic.getOfficeList(this.hansokuUserDto.getCompanyCd());
		// 売上区分リストの取得
		this.schSalesDivisionItems = this.hmma021E1Logic.getSalesDivisionItemList();

		//個人名 表示判定
		if( this.kyaKokyakuCd == null ) { //遷移元が個人詳細ではない
			this.dspNameFlg = false;
		} else {						  //個人詳細から遷移していたら顧客名を表示
			this.dspNameFlg = true;
			this.kokyakuName = this.hmma021E1Logic.getKyaNameByKyaKokyakuCd(this.hansokuUserDto.getCompanyCd(), this.kyaKokyakuCd);
		}

		//合計値の取得
		Integer da = this.hmma021E1Logic.getSumDepositAmount(this, this.hansokuUserDto.getCompanyCd());
		Integer pa = this.hmma021E1Logic.getSumPaidAmount(this, this.hansokuUserDto.getCompanyCd());
		Integer ra = pa - da;
		this.sumDepositAmount = da;
		this.sumPaidAmount = pa;
		this.sumRemainderAmount = ra;

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page021E1 == null ? 0 : this.page021E1;
		this.clkPrevFlg = this.clkPrevFlg021E1 == null ? false : this.clkPrevFlg021E1;
		this.clkNextFlg = this.clkNextFlg021E1 == null ? false : this.clkNextFlg021E1;
		this.clkLastFlg = this.clkLastFlg021E1 == null ? false : this.clkLastFlg021E1;
		this.lastPageNum = this.lastPageNum021E1 == null ? 0 : this.lastPageNum021E1;

		this.page021E1 = null;
		this.clkPrevFlg021E1 = null;
		this.clkNextFlg021E1 = null;
		this.clkLastFlg021E1 = null;
		this.lastPageNum021E1 = null;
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
	 * 検索リスト表示処理
	 */
	public Class<?> doSerch()  {

		this.reconciliationSerch( true );

		return null;

	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg/
	 * @param skey
	 */
	private void reconciliationSerch( final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		if(null == this.kaiinNo) {
			this.kaiinNo = this.hmma021E1Logic.getKaiinNoByKyaKokyakuCd(this.hansokuUserDto.getCompanyCd(), this.kyaKokyakuCd);
		}
		this.allDataCnt = this.hmma021E1Logic.getReconciliationCnt(this, this.hansokuUserDto.getCompanyCd());

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品一覧の取得（ページ単位）
		this.cardReconciliationItems = this.hmma021E1Logic.selectListsBySkey(this, this.hansokuUserDto.getCompanyCd());
	}

	/**
	 * 消込日付 一括設定処理
	 */
	public Class<?> doBundleDate()  {

		//日付設定
		this.hmma021E1Logic.setBundleDate(this.bundleDate, this.cardReconciliationItems);

		return null;

	}

	public Class<?> doSubmit()throws Exception {

		//データ更新
		int cnt = this.hmma021E1Logic.submitCardReconciliation(this.cardReconciliationItems);

		//更新メッセージを表示 「更新しました。」
		if(cnt != -1) {
			List<Object> olist = new ArrayList<Object>();
			olist.add(cnt);
			FacesMessageUtil.addInfoMessage("Iapp000b", olist.toArray());
		}

		//再検索
		this.reconciliationSerch( true );

		return null;
	}

	/**
	 * レシート番号表示
	 * @return
	 */
	public String getRctNo() {
		if(this.officeCd == null || this.crTermId == null || this.salesNo == null ) {
			return null;
		}
		return this.officeCd.toString() + "-" + this.crTermId + "-" + this.salesNo.toString();
	}

	/**
	 * カード会社表示
	 * @return
	 */
	public String getCardTypeName() {

		return this.cardTypeName = this.hmma021E1Logic.getCardTypeName(this.hansokuUserDto.getCompanyCd(), this.cardTypeCd);

	}

	/**
	 * 売上区分表示
	 * @return
	 */
	public String getSalesDivision() {

		this.salesDivision=null;

		this.technicFlag = this.hmma021E1Logic.getTechnicFlag(this.hansokuUserDto.getCompanyCd(), this.salesNo, this.cardTypeCd);
		this.storeSalesFlag = this.hmma021E1Logic.getStoreSalesFlag(this.hansokuUserDto.getCompanyCd(), this.salesNo, this.cardTypeCd);
		this.courseTicketFlag = this.hmma021E1Logic.getCourseTicketFlag(this.hansokuUserDto.getCompanyCd(), this.salesNo, this.cardTypeCd);
		this.chargeTicketFlag = this.hmma021E1Logic.getChargeTicketFlag(this.hansokuUserDto.getCompanyCd(), this.salesNo, this.cardTypeCd);

		StringBuffer str = new StringBuffer();
		String br = "<br/>";
		if(this.technicFlag){
			str.append("通常技術");
			str.append(br);
		}
		if(this.storeSalesFlag){
			str.append("店販");
			str.append(br);
		}
		if(this.courseTicketFlag){
			str.append("コースチケット");
			str.append(br);
		}
		if(this.chargeTicketFlag){
			str.append("チャージチケット");
			str.append(br);
		}
		this.salesDivision = str.toString();

		return this.salesDivision;

	}

	/**
	 * 表示用店舗名称表示
	 * @return
	 */
	public String getOfficeNameDisp() {

		return this.officeNameDisp = this.hmma021E1Logic.getOfficeNameDisp(this.hansokuUserDto.getCompanyCd(), this.officeCd);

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
	 * 消込処理日一覧画面遷移
	 * @return
	 */
	public Class<?> doHmma021E2() {
		//初期表示100件にSET
		this.setPageLimit("100");
		return Hmma021E2Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma021E1Page.class;
	}


	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum021E1 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum021E1;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit021E1;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit021E1 = pageLimit;
	}

	/**
	 * PDF印刷
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doPdfPrint() throws Exception {

		int max = hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma021E1.pdf.limit");
		// 全件数取得
		if(null == this.kaiinNo) {
			this.kaiinNo = this.hmma021E1Logic.getKaiinNoByKyaKokyakuCd(this.hansokuUserDto.getCompanyCd(), this.kyaKokyakuCd);
		}
		int cnt = this.hmma021E1Logic.getReconciliationCnt(this, this.hansokuUserDto.getCompanyCd());
		if (cnt > max) {
			String args[] = {String.valueOf(max)};
			throw new SRuntimeException("Eapp1229",args);
		}

		this.pdfPrintFlg = false;

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		//全件取得
		List<CardReconciliationForExportDto> exList =
			this.hmma021E1Logic.selectListsBySkeyForExport(this, this.hansokuUserDto.getCompanyCd());

		Integer sumPa = this.hmma021E1Logic.getSumPaidAmount(this, this.hansokuUserDto.getCompanyCd());
		Integer sumDa = this.hmma021E1Logic.getSumDepositAmount(this, this.hansokuUserDto.getCompanyCd());
		//pdfデータ生成
		this.hmma021E1Logic.createPdf(
				this.hansokuUserDto.getHaUserName(),
				this.tmpFolder,
				"クレジットカード消込リスト" ,
				sumPa,
				sumDa,
				exList
			);

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/


	/**
	 * 支払金額がマイナスの時、赤い字にするダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getPaidAmountClass() {

		String ret = "";
		Integer ra =  0;

		if(this.paidAmount == null) {
			return null;
		}

		ra = this.paidAmount ;
		//赤い字
		if( ra < 0 ) ret += " fRed ";

		return ret;

	}
	/**
	 * 入金額がマイナスの時、赤い字にするダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getdepositAmountClass() {

		String ret = "inputText inputTextNumber";
		Integer ra =  0;

		if(this.depositAmount == null) {
			return null;
		}

		ra = this.depositAmount ;
		//赤い字
		if( ra < 0 ) ret += " fRed ";

		return ret;

	}

	/**
	 * 残高がマイナスの時、赤い字にするダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getRemainderAmountClass() {

		String ret = "";
		Integer ra =  0;

		if(this.remainderAmount == null) {
			return null;
		}

		ra = this.remainderAmount ;
		//赤い字
		if( ra < 0 ) ret += " fRed ";

		return ret;

	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getTimelyrowStyleClass() {

		String ret = "";

		//右揃え
		ret += HmConst.CLASS_CELL_RIGHT;

		return ret;

	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('021E1','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('021E1','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage021('021E1','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma021E1Form:pageLimit021E1Items:" + this.pageLimit021E1Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit021E1Items.get( this.pageLimit021E1Index );

		this.pageLimit021E1 = formListDto.getValue();

		//再検索
		this.reconciliationSerch( true );

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit021E1Items.get( this.pageLimit021E1Index );

		if( null == this.pageLimit021E1 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit021E1 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * レシート番号ソートボタン処理
	 * @return
	 */
	public Class doSalesNoSort() throws Exception {

		// データ検索
		this.sortType021E1 = true == HmConst.SORT_SALES_NO_ASC.equals( this.sortType021E1 ) ? HmConst.SORT_SALES_NO_DESC : HmConst.SORT_SALES_NO_ASC;
		this.reconciliationSerch( true );

		return null;
	}

	/**
	 * カード支払日ソートボタン処理
	 * @return
	 */
	public Class doPaymentDateSort() throws Exception {

		// データ検索
		this.sortType021E1 = true == HmConst.SORT_PAYMENT_DATE_ASC.equals( this.sortType021E1 ) ? HmConst.SORT_PAYMENT_DATE_DESC : HmConst.SORT_PAYMENT_DATE_ASC;
		this.reconciliationSerch( true );

		return null;
	}

	/**
	 * レシート番号（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getSalesNoSortAscStyle(){

		return true == HmConst.SORT_SALES_NO_ASC.equals( this.sortType021E1 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * レシート番号（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getSalesNoSortDescStyle(){

		return true == HmConst.SORT_SALES_NO_DESC.equals( this.sortType021E1 ) ? "display:inline;" : "display:none;";
	}


	/**
	 * カード支払日（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getPaymentDateSortAscStyle(){

		return true == HmConst.SORT_PAYMENT_DATE_ASC.equals( this.sortType021E1 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * カード支払日（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getPaymentDateSortDescStyle(){

		return true == HmConst.SORT_PAYMENT_DATE_DESC.equals( this.sortType021E1 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getreconciliationrowStyleClass() {

		String ret = "";

		//偶数行
		if(( this.cardReconciliationIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

	/**
	 * 公開会員番号
	 * @return
	 */
	public String getPublicKaiinNo(){
		if(this.cardReconciliationItems == null || this.cardReconciliationItems.size() == 0 || this.cardReconciliationIndex == null)return null;
		return this.kokyakuLogic.getPublicKaiinNo(this.hansokuUserDto.getCompanyCd(), this.cardReconciliationItems.get(this.cardReconciliationIndex).getKaiinNo());
	}

	/**
	 * CSVエクスポート
	 * @throws IOException
	 */
	public void doExport() throws IOException, ParseException {

		int max = hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma021E1.csv.limit");
		// 全件数取得
		if(null == this.kaiinNo) {
			this.kaiinNo = this.hmma021E1Logic.getKaiinNoByKyaKokyakuCd(this.hansokuUserDto.getCompanyCd(), this.kyaKokyakuCd);
		}
		int cnt = this.hmma021E1Logic.getReconciliationCnt(this, this.hansokuUserDto.getCompanyCd());
		if (cnt > max) {
			String args[] = {String.valueOf(max)};
			throw new SRuntimeException("Eapp1230",args);
		}

		//全件取得
		List<CardReconciliationForExportDto> exList =
			this.hmma021E1Logic.selectListsBySkeyForExport(this, this.hansokuUserDto.getCompanyCd());

		this.exportCardReconciliationCSV(
				this.tmpFolder,
				exList);
	}

}
