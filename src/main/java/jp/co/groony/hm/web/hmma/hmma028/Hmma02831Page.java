package jp.co.groony.hm.web.hmma.hmma028;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.ByteLength;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ContractIssueCourseTicketsDto;
import jp.co.groony.hm.dto.ContractIssueDto;
import jp.co.groony.hm.dto.ContractIssueGoodsSellDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 概要書面・契約書編集画面
 * @author shirokawa
 */
public class Hmma02831Page extends Hmma028Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 印字用 契約書番号
	 */
	@PageScope
	@ByteLength(maximum=20, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintContractNo;
	/**
	 * 印字用 担当者名
	 */
	@PageScope
	@ByteLength(maximum=34, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintTantouName;
	/**
	 * 印字用 契約日
	 */
	@PageScope
	public Timestamp ciPrintContractDate;
	/**
	 * 印字用 顧客 公開会員番号
	 */
	@PageScope
	@ByteLength(maximum=26, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintKyaPublicKaiinNo;
	/**
	 * 印字用 顧客 顧客名
	 */
	@PageScope
	@ByteLength(maximum=34, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintKyaName;
	/**
	 * 印字用 顧客 顧客名印字フラグ
	 */
	@PageScope
	public boolean ciPrintKyaNamePrintFlag;
	/**
	 * 印字用 顧客 フリガナ
	 */
	@PageScope
	@ByteLength(maximum=34, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintKyaFurigana;
	/**
	 * 印字用 顧客 誕生日
	 */
	@PageScope
	public Timestamp ciPrintKyaBirthday;
	/**
	 * 印字用 顧客 誕生日 年
	 */
	@PageScope
	@Required
	public Integer ciPrintKyaBirthdayYear;
	/**
	 * 印字用 顧客 誕生日 年リスト
	 */
	@PageScope
	public List<FormListDto> ciPrintKyaBirthdayYearItems;
	/**
	 * 印字用 顧客 誕生日 月
	 */
	@PageScope
	@Required
	public Integer ciPrintKyaBirthdayMonth;
	/**
	 * 印字用 顧客 誕生日 月リスト
	 */
	@PageScope
	public List<FormListDto> ciPrintKyaBirthdayMonthItems;
	/**
	 * 印字用 顧客 誕生日 日
	 */
	@PageScope
	@Required
	public Integer ciPrintKyaBirthdayDay;
	/**
	 * 印字用 顧客 誕生日 日リスト
	 */
	@PageScope
	public List<FormListDto> ciPrintKyaBirthdayDayItems;
	/**
	 * 印字用 顧客 誕生日和暦フラグ
	 */
	@PageScope
	public boolean ciPrintKyaBirthdayWarekiFlag;
	/**
	 * 印字用 顧客 郵便番号
	 */
	@PageScope
	@ByteLength(maximum=23, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintKyaPostNo;
	/**
	 * 印字用 顧客 住所
	 */
	@PageScope
	@ByteLength(maximum=92, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintKyaAddress;
	/**
	 * 印字用 顧客 電話番号
	 */
	@PageScope
	@ByteLength(maximum=24, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintKyaTel;
	/**
	 * 印字用 顧客 職業コード
	 */
	@PageScope
	public String ciPrintKyaSyokugyoCd;
	/**
	 * 印字用 顧客 職業コード 職業リスト
	 */
	@PageScope
	public List<FormListDto> ciPrintKyaSyokugyoCdItems;
	/**
	 * 印字用 顧客 勤務先名
	 */
	@PageScope
	@ByteLength(maximum=62, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintKyaKinmuSakiMei;
	/**
	 * 印字用 顧客 勤務先郵便番号
	 */
	@PageScope
	@ByteLength(maximum=19, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintKyaKinmuSakiPost;
	/**
	 * 印字用 顧客 勤務先住所
	 */
	@PageScope
	@ByteLength(maximum=62, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintKyaKinmuSakiAdd;
	/**
	 * 印字用 入会期間（開始）
	 */
	@PageScope
	public Timestamp ciPrintEntranceStartDate;
	/**
	 * 印字用 入会期間（終了）
	 */
	@PageScope
	public Timestamp ciPrintEntranceEndDate;
	/**
	 * 印字用 役務提供期間（開始）
	 */
	@PageScope
	public Timestamp ciPrintServiceStartDate;
	/**
	 * 印字用 役務提供期間（終了）
	 */
	@PageScope
	public Timestamp ciPrintServiceEndDate;
	/**
	 * 印字用 お支払 お支払方法区分
	 */
	@PageScope
	@Required
	public String ciPrintPaymentKbn;
	/**
	 * 印字用 お支払 お支払方法区分リスト
	 */
	@PageScope
	public List<FormListDto> ciPrintPaymentKbnItems;
	/**
	 * 印字用 お支払 お支払時期
	 */
	@PageScope
	public Timestamp ciPrintPaymentDate;
	/**
	 * 印字用 お支払 引落日
	 */
	@PageScope
	@LongRange(minimum = 1, maximum = 31)
	public Integer ciPrintPaymentDebitDay;
	/**
	 * 印字用 お支払 お支払回数
	 */
	@PageScope
	@Required
	public Integer ciPrintPaymentCount;
	/**
	 * 印字用 お支払 お支払回数リスト
	 */
	@PageScope
	public List<FormListDto> ciPrintPaymentCountItems;
	/**
	 * 印字用 お支払 クレジット会社名
	 */
	@PageScope
	@ByteLength(maximum=15, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintPaymentCreditCompanyName;
	/**
	 * 印字用 お支払 金額（初回）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer ciPrintPaymentAmountFirst;
	/**
	 * 印字用 お支払 金額（最終回）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer ciPrintPaymentAmountLast;
	/**
	 * 印字用 お支払 金額（通常各回）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer ciPrintPaymentAmountUsually;
	/**
	 * 印字用 お支払 その他の中
	 */
	@PageScope
	@ByteLength(maximum=21, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintPaymentOther;
	/**
	 * 印字用 お支払 金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer ciPrintPaymentAmount;
	/**
	 * 印字用 お支払2 有効
	 */
	@PageScope
	public boolean ciPrintPayment2Enable;
	/**
	 * 印字用 お支払2 お支払方法区分
	 */
	@PageScope
	@Required
	public String ciPrintPayment2Kbn;
	/**
	 * 印字用 お支払2 お支払方法区分リスト
	 */
	@PageScope
	public List<FormListDto> ciPrintPayment2KbnItems;
	/**
	 * 印字用 お支払2 お支払時期
	 */
	@PageScope
	public Timestamp ciPrintPayment2Date;
	/**
	 * 印字用 お支払2 お支払回数
	 */
	@PageScope
	@Required
	public Integer ciPrintPayment2Count;
	/**
	 * 印字用 お支払2 お支払回数リスト
	 */
	@PageScope
	public List<FormListDto> ciPrintPayment2CountItems;
	/**
	 * 印字用 お支払2 その他の中
	 */
	@PageScope
	@ByteLength(maximum=21, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintPayment2Other;
	/**
	 * 印字用 お支払2 金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer ciPrintPayment2Amount;
	/**
	 * 印字用 お支払3 有効
	 */
	@PageScope
	public boolean ciPrintPayment3Enable;
	/**
	 * 印字用 お支払3 お支払方法区分
	 */
	@PageScope
	@Required
	public String ciPrintPayment3Kbn;
	/**
	 * 印字用 お支払3 お支払方法区分リスト
	 */
	@PageScope
	public List<FormListDto> ciPrintPayment3KbnItems;
	/**
	 * 印字用 お支払3 お支払時期
	 */
	@PageScope
	public Timestamp ciPrintPayment3Date;
	/**
	 * 印字用 お支払3 お支払回数
	 */
	@PageScope
	@Required
	public Integer ciPrintPayment3Count;
	/**
	 * 印字用 お支払3 お支払回数リスト
	 */
	@PageScope
	public List<FormListDto> ciPrintPayment3CountItems;
	/**
	 * 印字用 お支払3 その他の中
	 */
	@PageScope
	@ByteLength(maximum=21, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintPayment3Other;
	/**
	 * 印字用 お支払3 金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer ciPrintPayment3Amount;
	/**
	 * 印字用 お支払 お支払時期（ショッピングクレジット入力用）
	 */
	@PageScope
	public Timestamp ciPrintPaymentDateForSCInput;
	/**
	 * 印字用 お支払 お支払回数（ショッピングクレジット入力用）
	 */
	@PageScope
	@Required
	public Integer ciPrintPaymentCountForSCInput;
	/**
	 * 印字用 お支払 お支払回数リスト（ショッピングクレジット入力用）
	 */
	@PageScope
	public List<FormListDto> ciPrintPaymentCountForSCInputItems;
	/**
	 * 印字用 会社情報 法人名
	 */
	@PageScope
	@ByteLength(maximum=52, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintCorporateName;
	/**
	 * 印字用 会社情報 代表者名
	 */
	@PageScope
	@ByteLength(maximum=52, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintCorporateRepresentativeName;
	/**
	 * 印字用 会社情報 郵便番号
	 */
	@PageScope
	@Length(maximum=30, target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack")
	public String ciPrintCorporatePostNo;
	/**
	 * 印字用 会社情報 住所
	 */
	@PageScope
	@ByteLength(maximum=60, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintCorporateAddress;
	/**
	 * 印字用 会社情報 電話
	 */
	@PageScope
	@ByteLength(maximum=52, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintCorporateTel;
	/**
	 * 印字用 会社情報（販売者）設定フラグ
	 */
	@PageScope
	public boolean ciPrintCorporateSellerFlag;
	/**
	 * 印字用 会社情報（販売者） 法人名
	 */
	@PageScope
	@ByteLength(maximum=46, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintCorporateSellerName;
	/**
	 * 印字用 会社情報（販売者） 代表者名
	 */
	@PageScope
	@ByteLength(maximum=46, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintCorporateSellerRepresentativeName;
	/**
	 * 印字用 会社情報（販売者） 郵便番号
	 */
	@PageScope
	@Length(maximum=30, target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack")
	public String ciPrintCorporateSellerPostNo;
	/**
	 * 印字用 会社情報（販売者） 住所
	 */
	@PageScope
	@ByteLength(maximum=46, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintCorporateSellerAddress;
	/**
	 * 印字用 会社情報（販売者） 電話
	 */
	@PageScope
	@ByteLength(maximum=46, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String ciPrintCorporateSellerTel;

	/**
	 * 店販商品の種類
	 */
	@PageScope
	@ByteLength(maximum=6, maximumMessageId="Wapp0024", target="doUpdateAndPdfOutline,doUpdateAndPdfClause,doUpdateAndBack", charSet="Shift_JIS")
	public String goodsSellKind;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 入会金合計金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer entranceFeeTotal;

	/**
	 * 役務合計金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer courseTicketsSaleProceedsTotal;

	/**
	 * 関連商品合計
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer goodsSelSaleProceedsTotal;

	/**
	 * お支払総額合計金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer saleProceedsTotal;

	//DTO内項目
	/**
	 * 契約書発行データ コースチケットNO
	 */
	@PageScope
	public Integer contractIssueCourseTicketsNo;

	/**
	 * 契約書発行データ 店販商品NO
	 */
	@PageScope
	public Integer contractIssueGoodsSellNo;

	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 販売時合計回数
	 */
	@PageScope
	public Integer totalRound;

	/**
	 * 販売時合計施術時間
	 */
	@PageScope
	public Timestamp totalWorkingMins;

	/**
	 * 数量
	 */
	@PageScope
	public Integer amount;

	/**
	 * 売上金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer saleProceeds;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 契約書発行データ
	 */
	@PageScope
	public ContractIssueDto contractIssueDto;

	/**
	 * 契約書発行データ（コースチケット）一覧
	 */
	@PageScope
	public List<ContractIssueCourseTicketsDto> contractIssueCourseTicketsItems;

	/**
	 * 契約書発行データ（店販商品）一覧
	 */
	@PageScope
	public List<ContractIssueGoodsSellDto> contractIssueGoodsSellItems;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * PDFのリンク先URL
	 */
	@PageScope
	public String pdfUrl;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma028_hmma02831";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02831Logic hmma02831Logic;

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
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		if(this.officeCd == null || this.termId == null || this.reservationCd == null){
			throw new Exception("パラメータ不正");
		}

		this.pdfUrl = null;

		//顧客 誕生日の年月日リストの設定
		this.ciPrintKyaBirthdayYearItems = this.hmma02831Logic.getYearFormList();
		this.ciPrintKyaBirthdayYearItems.add(0, new FormListDto("","0"));
		this.ciPrintKyaBirthdayMonthItems = this.hmma02831Logic.getMonthFormList();
		this.ciPrintKyaBirthdayMonthItems.add(0, new FormListDto("","0"));
		this.ciPrintKyaBirthdayDayItems = this.hmma02831Logic.getDayFormList();
		this.ciPrintKyaBirthdayDayItems.add(0, new FormListDto("","0"));

		//職業リストを取得
		this.ciPrintKyaSyokugyoCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_JOB_CD);

		//お支払方法区分リストを取得
		this.ciPrintPaymentKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_CONTRACT_ISSUE_PAYMENT_KBN);
		this.ciPrintPayment2KbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_CONTRACT_ISSUE_PAYMENT_KBN);
		this.ciPrintPayment3KbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_CONTRACT_ISSUE_PAYMENT_KBN);

		//印字用 お支払2 お支払方法区分リストからショッピングクレジットを取り除く
		for(FormListDto formListDto : this.ciPrintPayment2KbnItems) {
			if(HmConst.CONTRACT_ISSUE_PAYMENT_KBN_SHOPPING_CREDIT.equals(formListDto.getValue())) {
				this.ciPrintPayment2KbnItems.remove(formListDto);
				break;
			}
		}
		//印字用 お支払3 お支払方法区分リストからショッピングクレジットを取り除く
		for(FormListDto formListDto : this.ciPrintPayment3KbnItems) {
			if(HmConst.CONTRACT_ISSUE_PAYMENT_KBN_SHOPPING_CREDIT.equals(formListDto.getValue())) {
				this.ciPrintPayment3KbnItems.remove(formListDto);
				break;
			}
		}

		//お支払回数リスト作成（2～99）
		NumberFormat nf = NumberFormat.getInstance();
		nf.setMaximumIntegerDigits(2);
		nf.setMinimumIntegerDigits(2);
		this.ciPrintPaymentCountItems = new ArrayList<FormListDto>();
		this.ciPrintPayment2CountItems = new ArrayList<FormListDto>();
		this.ciPrintPayment3CountItems = new ArrayList<FormListDto>();
		for(Integer i = 2 ; i <= 99 ; i++){
			this.ciPrintPaymentCountItems.add(new FormListDto(nf.format(i), i.toString()));
			this.ciPrintPayment2CountItems.add(new FormListDto(nf.format(i), i.toString()));
			this.ciPrintPayment3CountItems.add(new FormListDto(nf.format(i), i.toString()));
		}
		this.ciPrintPaymentCountForSCInputItems = new ArrayList<FormListDto>();
		for(Integer i = 1 ; i <= 99 ; i++){
			this.ciPrintPaymentCountForSCInputItems.add(new FormListDto(nf.format(i), i.toString()));
		}

		this.setContractIssue();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();
		if(this.isTenpo()){

			//店舗グループ名設定
			this.setTenpoGroupName();
		}

		return null;
	}

	/**
	 * 郵便番号から住所を設定（印字用 顧客 住所）
	 */
	public void doSetKyaAddressByZipCode() {
		String[] address = GrStr.getaddressByZipCode(this.ciPrintKyaPostNo);
		if (address != null) {
			this.ciPrintKyaAddress = address[0] + address[1] + address[2];
		} else {
			this.ciPrintKyaAddress = null;
			if (!GrStr.isBlank(this.ciPrintKyaPostNo)) {
				throw new SRuntimeException("Eapp0047");
			}
		}
	}
	/**
	 * 郵便番号から住所を設定（印字用 顧客 勤務先住所）
	 */
	public void doSetKyaKinmuSakiAddByZipCode() {
		String[] address = GrStr.getaddressByZipCode(this.ciPrintKyaKinmuSakiPost);
		if (address != null) {
			this.ciPrintKyaKinmuSakiAdd = address[0] + address[1] + address[2];
		} else {
			this.ciPrintKyaKinmuSakiAdd = null;
			if (!GrStr.isBlank(this.ciPrintKyaKinmuSakiPost)) {
				throw new SRuntimeException("Eapp0047");
			}
		}
	}
	/**
	 * 郵便番号から住所を設定（印字用 会社情報 住所）
	 */
	public void doSetCorporateAddressByZipCode() {
		String[] address = GrStr.getaddressByZipCode(this.ciPrintCorporatePostNo);
		if (address != null) {
			this.ciPrintCorporateAddress = address[0] + address[1] + address[2];
		} else {
			this.ciPrintCorporateAddress = null;
			if (!GrStr.isBlank(this.ciPrintCorporatePostNo)) {
				throw new SRuntimeException("Eapp0047");
			}
		}
	}
	/**
	 * 郵便番号から住所を設定（印字用 会社情報（販売者） 住所）
	 */
	public void doSetCorporateSellerAddressByZipCode() {
		String[] address = GrStr.getaddressByZipCode(this.ciPrintCorporateSellerPostNo);
		if (address != null) {
			this.ciPrintCorporateSellerAddress = address[0] + address[1] + address[2];
		} else {
			this.ciPrintCorporateSellerAddress = null;
			if (!GrStr.isBlank(this.ciPrintCorporateSellerPostNo)) {
				throw new SRuntimeException("Eapp0047");
			}
		}
	}

	/**
	 * 保存してPDFイメージを確認する（概要書面）
	 * @return
	 * @throws IOException
	 */
	public Class<?> doUpdateAndPdfOutline() throws IOException{

		if(!this.validationContractIssue())return null;

		this.updateContractIssue();

		this.pdfUrl =
			"./hmma02832.html?officeCd=" + this.officeCd.toString() + "&termId=" + this.termId + "&reservationCd=" + this.reservationCd.toString() + "&pdfKbn=" + Hmma02832Page.PDF_KBN_OUTLINE + "&newwindow=true";

		return null;
	}

	/**
	 * 保存してPDFイメージを確認する（契約書）
	 * @return
	 * @throws IOException
	 */
	public Class<?> doUpdateAndPdfClause() throws IOException{

		if(!this.validationContractIssue())return null;

		this.updateContractIssue();

		this.pdfUrl =
			"./hmma02832.html?officeCd=" + this.officeCd.toString() + "&termId=" + this.termId + "&reservationCd=" + this.reservationCd.toString() + "&pdfKbn=" + Hmma02832Page.PDF_KBN_CLAUSE + "&newwindow=true";

		return null;
	}

	/**
	 * 保存して戻る
	 * @return
	 */
	public Class<?> doUpdateAndBack(){

		if(!this.validationContractIssue())return null;

		this.updateContractIssue();

		return Hmma02830Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doBack(){

		return Hmma02830Page.class;
	}

	/**
	 * 契約書発行データを取得して、画面の値に設定する
	 */
	private void setContractIssue(){

		this.contractIssueDto = this.hmma02831Logic.getContractIssue(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.termId, this.reservationCd);

		this.ciPrintContractNo = this.contractIssueDto.getCiPrintContractNo();
		this.ciPrintTantouName = this.contractIssueDto.getCiPrintTantouName();
		this.ciPrintContractDate = this.contractIssueDto.getCiPrintContractDate();
		this.ciPrintKyaPublicKaiinNo = this.contractIssueDto.getCiPrintKyaPublicKaiinNo();
		this.ciPrintKyaName = this.contractIssueDto.getCiPrintKyaName();
		this.ciPrintKyaNamePrintFlag = this.contractIssueDto.isCiPrintKyaNamePrintFlag();
		this.ciPrintKyaFurigana = this.contractIssueDto.getCiPrintKyaFurigana();
		this.ciPrintKyaBirthday = this.contractIssueDto.getCiPrintKyaBirthday();
		if(this.ciPrintKyaBirthday != null){
			this.ciPrintKyaBirthdayYear = Integer.parseInt(GrDate.timestampToStr(this.ciPrintKyaBirthday, "yyyy"));
			this.ciPrintKyaBirthdayMonth = Integer.parseInt(GrDate.timestampToStr(this.ciPrintKyaBirthday, "MM"));
			this.ciPrintKyaBirthdayDay = Integer.parseInt(GrDate.timestampToStr(this.ciPrintKyaBirthday, "dd"));
		}else{
			this.ciPrintKyaBirthdayYear = null;
			this.ciPrintKyaBirthdayMonth = null;
			this.ciPrintKyaBirthdayDay = null;
		}
		this.ciPrintKyaBirthdayWarekiFlag = this.contractIssueDto.isCiPrintKyaBirthdayWarekiFlag();
		this.ciPrintKyaPostNo = this.contractIssueDto.getCiPrintKyaPostNo();
		this.ciPrintKyaAddress = this.contractIssueDto.getCiPrintKyaAddress();
		this.ciPrintKyaTel = this.contractIssueDto.getCiPrintKyaTel();
		this.ciPrintKyaSyokugyoCd = this.contractIssueDto.getCiPrintKyaSyokugyoCd();
		this.ciPrintKyaKinmuSakiMei = this.contractIssueDto.getCiPrintKyaKinmuSakiMei();
		this.ciPrintKyaKinmuSakiPost = this.contractIssueDto.getCiPrintKyaKinmuSakiPost();
		this.ciPrintKyaKinmuSakiAdd = this.contractIssueDto.getCiPrintKyaKinmuSakiAdd();
		this.ciPrintEntranceStartDate = this.contractIssueDto.getCiPrintEntranceStartDate();
		this.ciPrintEntranceEndDate = this.contractIssueDto.getCiPrintEntranceEndDate();
		this.ciPrintServiceStartDate = this.contractIssueDto.getCiPrintServiceStartDate();
		this.ciPrintServiceEndDate = this.contractIssueDto.getCiPrintServiceEndDate();
		this.ciPrintPaymentKbn = this.contractIssueDto.getCiPrintPaymentKbn();
		this.ciPrintPaymentDate = this.contractIssueDto.getCiPrintPaymentDate();
		this.ciPrintPaymentDebitDay = this.contractIssueDto.getCiPrintPaymentDebitDay();
		this.ciPrintPaymentCount = this.contractIssueDto.getCiPrintPaymentCount();
		this.ciPrintPaymentCreditCompanyName = this.contractIssueDto.getCiPrintPaymentCreditCompanyName();
		this.ciPrintPaymentAmountFirst = this.contractIssueDto.getCiPrintPaymentAmountFirst();
		this.ciPrintPaymentAmountLast = this.contractIssueDto.getCiPrintPaymentAmountLast();
		this.ciPrintPaymentAmountUsually = this.contractIssueDto.getCiPrintPaymentAmountUsually();
		this.ciPrintPaymentOther = this.contractIssueDto.getCiPrintPaymentOther();
		this.ciPrintPaymentAmount = this.contractIssueDto.getCiPrintPaymentAmount();
		this.ciPrintPayment2Enable = this.contractIssueDto.isCiPrintPayment2Enable();
		this.ciPrintPayment2Kbn = this.contractIssueDto.getCiPrintPayment2Kbn();
		this.ciPrintPayment2Date = this.contractIssueDto.getCiPrintPayment2Date();
		this.ciPrintPayment2Count = this.contractIssueDto.getCiPrintPayment2Count();
		this.ciPrintPayment2Other = this.contractIssueDto.getCiPrintPayment2Other();
		this.ciPrintPayment2Amount = this.contractIssueDto.getCiPrintPayment2Amount();
		this.ciPrintPayment3Enable = this.contractIssueDto.isCiPrintPayment3Enable();
		this.ciPrintPayment3Kbn = this.contractIssueDto.getCiPrintPayment3Kbn();
		this.ciPrintPayment3Date = this.contractIssueDto.getCiPrintPayment3Date();
		this.ciPrintPayment3Count = this.contractIssueDto.getCiPrintPayment3Count();
		this.ciPrintPayment3Other = this.contractIssueDto.getCiPrintPayment3Other();
		this.ciPrintPayment3Amount = this.contractIssueDto.getCiPrintPayment3Amount();
		this.ciPrintPaymentDateForSCInput = this.contractIssueDto.getCiPrintPaymentDate();
		this.ciPrintPaymentCountForSCInput = this.contractIssueDto.getCiPrintPaymentCount();
		if(!this.ciPrintPayment2Enable && this.ciPrintPayment3Enable) {
			this.ciPrintPayment3Enable = false;
		}
		this.ciPrintCorporateName = this.contractIssueDto.getCiPrintCorporateName();
		this.ciPrintCorporateRepresentativeName = this.contractIssueDto.getCiPrintCorporateRepresentativeName();
		this.ciPrintCorporatePostNo = this.contractIssueDto.getCiPrintCorporatePostNo();
		this.ciPrintCorporateAddress = this.contractIssueDto.getCiPrintCorporateAddress();
		this.ciPrintCorporateTel = this.contractIssueDto.getCiPrintCorporateTel();
		this.ciPrintCorporateSellerFlag = this.contractIssueDto.isCiPrintCorporateSellerFlag();
		this.ciPrintCorporateSellerName = this.contractIssueDto.getCiPrintCorporateSellerName();
		this.ciPrintCorporateSellerRepresentativeName = this.contractIssueDto.getCiPrintCorporateSellerRepresentativeName();
		this.ciPrintCorporateSellerPostNo = this.contractIssueDto.getCiPrintCorporateSellerPostNo();
		this.ciPrintCorporateSellerAddress = this.contractIssueDto.getCiPrintCorporateSellerAddress();
		this.ciPrintCorporateSellerTel = this.contractIssueDto.getCiPrintCorporateSellerTel();

		this.contractIssueCourseTicketsItems = this.hmma02831Logic.getContractIssueCourseTickets(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.termId, this.reservationCd);
		this.contractIssueGoodsSellItems = this.hmma02831Logic.getContractIssueGoodsSell(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.termId, this.reservationCd);

		//表示項目設定
		this.entranceFeeTotal = this.contractIssueDto.getEntranceFeeTotal();
		this.courseTicketsSaleProceedsTotal = 0;
		for(ContractIssueCourseTicketsDto cict : this.contractIssueCourseTicketsItems){
			this.courseTicketsSaleProceedsTotal += cict.getSaleProceeds();
		}
		this.goodsSelSaleProceedsTotal = 0;
		for(ContractIssueGoodsSellDto cigs : this.contractIssueGoodsSellItems){
			this.goodsSelSaleProceedsTotal += cigs.getSaleProceeds();
		}
		this.saleProceedsTotal = this.entranceFeeTotal + this.courseTicketsSaleProceedsTotal + this.goodsSelSaleProceedsTotal;

	}

	/**
	 * 画面の値を検証する
	 * @return
	 */
	private boolean validationContractIssue(){

		//生年月日が入力されている場合
		if(this.ciPrintKyaBirthdayYear != 0 || this.ciPrintKyaBirthdayMonth != 0 || this.ciPrintKyaBirthdayDay != 0){
			//生年月日整合性チェック
			String kyaBirthday = this.ciPrintKyaBirthdayYear.toString() + "/" + this.ciPrintKyaBirthdayMonth.toString() + "/" + this.ciPrintKyaBirthdayDay.toString();
			if(!GrDate.isParseDate(kyaBirthday, HmConst.FORMAT_YYYYMMDD)){
				String[] args = {kyaBirthday};
				FacesMessageUtil.addInfoComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma02831Form:ciPrintKyaBirthday", "Wapp1281", args);
				return false;
			}
			//生年月日設定
			this.ciPrintKyaBirthday = GrDate.dateToTimestamp(GrDate.changeDate(this.ciPrintKyaBirthdayYear, this.ciPrintKyaBirthdayMonth, this.ciPrintKyaBirthdayDay));
		}else{
			this.ciPrintKyaBirthday = null;
		}

		return true;
	}

	/**
	 * 画面の値で契約書発行データを更新する
	 */
	private void updateContractIssue(){

		this.contractIssueDto.setContractIssueFlag(true);

		this.contractIssueDto.setCiPrintContractNo(this.ciPrintContractNo);
		this.contractIssueDto.setCiPrintTantouName(this.ciPrintTantouName);
		this.contractIssueDto.setCiPrintContractDate(this.ciPrintContractDate);
		this.contractIssueDto.setCiPrintKyaPublicKaiinNo(this.ciPrintKyaPublicKaiinNo);
		this.contractIssueDto.setCiPrintKyaName(this.ciPrintKyaName);
		this.contractIssueDto.setCiPrintKyaNamePrintFlag(this.ciPrintKyaNamePrintFlag);
		this.contractIssueDto.setCiPrintKyaFurigana(this.ciPrintKyaFurigana);
		this.contractIssueDto.setCiPrintKyaBirthday(this.ciPrintKyaBirthday);
		this.contractIssueDto.setCiPrintKyaBirthdayWarekiFlag(this.ciPrintKyaBirthdayWarekiFlag);
		this.contractIssueDto.setCiPrintKyaPostNo(this.ciPrintKyaPostNo);
		this.contractIssueDto.setCiPrintKyaAddress(this.ciPrintKyaAddress);
		this.contractIssueDto.setCiPrintKyaTel(this.ciPrintKyaTel);
		this.contractIssueDto.setCiPrintKyaSyokugyoCd(this.ciPrintKyaSyokugyoCd);
		this.contractIssueDto.setCiPrintKyaKinmuSakiMei(this.ciPrintKyaKinmuSakiMei);
		this.contractIssueDto.setCiPrintKyaKinmuSakiPost(this.ciPrintKyaKinmuSakiPost);
		this.contractIssueDto.setCiPrintKyaKinmuSakiAdd(this.ciPrintKyaKinmuSakiAdd);
		this.contractIssueDto.setCiPrintEntranceStartDate(this.ciPrintEntranceStartDate);
		this.contractIssueDto.setCiPrintEntranceEndDate(this.ciPrintEntranceEndDate);
		this.contractIssueDto.setCiPrintServiceStartDate(this.ciPrintServiceStartDate);
		this.contractIssueDto.setCiPrintServiceEndDate(this.ciPrintServiceEndDate);
		this.contractIssueDto.setCiPrintPaymentKbn(this.ciPrintPaymentKbn);
		if(HmConst.CONTRACT_ISSUE_PAYMENT_KBN_SHOPPING_CREDIT.equals(this.ciPrintPaymentKbn)) {
			this.contractIssueDto.setCiPrintPaymentDate(this.ciPrintPaymentDateForSCInput);
			this.contractIssueDto.setCiPrintPaymentCount(this.ciPrintPaymentCountForSCInput);
		}else {
			this.contractIssueDto.setCiPrintPaymentDate(this.ciPrintPaymentDate);
			this.contractIssueDto.setCiPrintPaymentCount(this.ciPrintPaymentCount);
		}
		this.contractIssueDto.setCiPrintPaymentDebitDay(this.ciPrintPaymentDebitDay);
		this.contractIssueDto.setCiPrintPaymentCreditCompanyName(this.ciPrintPaymentCreditCompanyName);
		this.contractIssueDto.setCiPrintPaymentAmountFirst(this.ciPrintPaymentAmountFirst);
		this.contractIssueDto.setCiPrintPaymentAmountLast(this.ciPrintPaymentAmountLast);
		this.contractIssueDto.setCiPrintPaymentAmountUsually(this.ciPrintPaymentAmountUsually);
		this.contractIssueDto.setCiPrintPaymentOther(this.ciPrintPaymentOther);
		this.contractIssueDto.setCiPrintPaymentAmount(this.ciPrintPaymentAmount);
		this.contractIssueDto.setCiPrintPayment2Enable(this.ciPrintPayment2Enable);
		this.contractIssueDto.setCiPrintPayment2Kbn(this.ciPrintPayment2Kbn);
		this.contractIssueDto.setCiPrintPayment2Date(this.ciPrintPayment2Date);
		this.contractIssueDto.setCiPrintPayment2Count(this.ciPrintPayment2Count);
		this.contractIssueDto.setCiPrintPayment2Other(this.ciPrintPayment2Other);
		this.contractIssueDto.setCiPrintPayment2Amount(this.ciPrintPayment2Amount);
		this.contractIssueDto.setCiPrintPayment3Enable(this.ciPrintPayment3Enable);
		this.contractIssueDto.setCiPrintPayment3Kbn(this.ciPrintPayment3Kbn);
		this.contractIssueDto.setCiPrintPayment3Date(this.ciPrintPayment3Date);
		this.contractIssueDto.setCiPrintPayment3Count(this.ciPrintPayment3Count);
		this.contractIssueDto.setCiPrintPayment3Other(this.ciPrintPayment3Other);
		this.contractIssueDto.setCiPrintPayment3Amount(this.ciPrintPayment3Amount);
		this.contractIssueDto.setCiPrintCorporateName(this.ciPrintCorporateName);
		this.contractIssueDto.setCiPrintCorporateRepresentativeName(this.ciPrintCorporateRepresentativeName);
		this.contractIssueDto.setCiPrintCorporatePostNo(this.ciPrintCorporatePostNo);
		this.contractIssueDto.setCiPrintCorporateAddress(this.ciPrintCorporateAddress);
		this.contractIssueDto.setCiPrintCorporateTel(this.ciPrintCorporateTel);
		this.contractIssueDto.setCiPrintCorporateSellerFlag(this.ciPrintCorporateSellerFlag);
		this.contractIssueDto.setCiPrintCorporateSellerName(this.ciPrintCorporateSellerName);
		this.contractIssueDto.setCiPrintCorporateSellerRepresentativeName(this.ciPrintCorporateSellerRepresentativeName);
		this.contractIssueDto.setCiPrintCorporateSellerPostNo(this.ciPrintCorporateSellerPostNo);
		this.contractIssueDto.setCiPrintCorporateSellerAddress(this.ciPrintCorporateSellerAddress);
		this.contractIssueDto.setCiPrintCorporateSellerTel(this.ciPrintCorporateSellerTel);

		this.hmma02831Logic.updateContractIssue(this.contractIssueDto, this.contractIssueGoodsSellItems, this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.termId, this.reservationCd);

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
	 * 役務内容の番号表示可否
	 * @return
	 */
	public boolean isContractIssueCourseTicketsNoDisp(){
		return contractIssueCourseTicketsItems.size() > 1;
	}

	/**
	 * 関連商品の番号表示可否
	 * @return
	 */
	public boolean isContractIssueGoodsSellNoDisp(){
		return contractIssueGoodsSellItems.size() > 1;
	}

	/**
	 * 販売時合計施術時間の表示
	 * @return
	 */
	public int getTotalWorkingMinsDisp(){
		return GrDate.TimestampToMinute(this.totalWorkingMins);
	}

	/**
	 * コースチケットの1回当たりの時間（平均値 小数点以下切捨て）
	 * @return
	 */
	public int getUnitWorkingMinsDisp(){
		return Double.valueOf(Math.ceil(Integer.valueOf(GrDate.TimestampToMinute(this.totalWorkingMins)).doubleValue() / this.totalRound.doubleValue())).intValue();
	}

	/**
	 * コースチケットの1回当たりの金額（平均値 小数点以下切捨て）
	 * @return
	 */
	@NumberConverter(pattern="#,###")
	public int getUnitCourseTicketsSaleProceeds(){
		return Double.valueOf(Math.ceil(this.saleProceeds.doubleValue() / this.totalRound.doubleValue())).intValue();
	}

	/**
	 * 店販商品の1個当たりの金額（平均値 小数点以下切捨て）
	 * @return
	 */
	@NumberConverter(pattern="#,###")
	public int getUnitGoodsSellSaleProceeds(){
		return Double.valueOf(Math.ceil(this.saleProceeds.doubleValue() / this.amount.doubleValue())).intValue();
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/


}
