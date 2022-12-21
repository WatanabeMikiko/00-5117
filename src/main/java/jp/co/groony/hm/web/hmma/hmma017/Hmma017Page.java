/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;



import java.io.IOException;
import java.sql.Date;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuSKey;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HirePurchaseImportDataTransitionDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuGroupItemDto;
import jp.co.groony.hm.dto.KokyakuGroupItemOptionDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.SalesDataTransitionDto;
import jp.co.groony.hm.logic.HmHirePurchaseImportDataLogic;
import jp.co.groony.hm.logic.HmKokyakuDataIOLogic;
import jp.co.groony.hm.logic.HmSalesDataIOLogic;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrStr;


/**
 * ページクラスの機能階層スーパークラス
 * [顧客管理機能]
 * @author matuda
 *
 */
public abstract class Hmma017Page extends HmmaPage{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 存在チェック用の顧客名（ajaxパラメータ）
	 */
	@PageScope
	public String chkKyaName;
	/**
	 * 存在チェック用のメールアドレス（ajaxパラメータ）
	 */
	@PageScope
	public String chkKyaMailAddress;
	/**
	 * 存在チェック用の会員番号（ajaxパラメータ）
	 */
	@PageScope
	public String chkKyaKaiinNo;
	/**
	 * 存在チェック用のメールアドレスNG（ajaxパラメータ）
	 */
	@PageScope
	public String ngKyaMailAddress;
//	/**
//	 * 存在チェック用の会員番号NG（ajaxパラメータ）
//	 */
//	@PageScope
//	public String ngKyaKaiin;

	/**
	 * 売り上げデータインポートの認証用パスワード
	 */
	@PageScope
	public String chkAuthority;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * テンプレート一覧画面のメルマガ番号
	 */
	@SubapplicationScope
	public Integer mgNoPd01700;
	/**
	 * テンプレート一覧画面のテンプレート名【検索キー】
	 */
	@SubapplicationScope
	public String schMgtName;
	/**
	 * テンプレート一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01700;
	/**
	 * テンプレート一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01700;
	/**
	 * テンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit01700;
	/**
	 * 顧客一覧
	 */
	@PageScope
	public List<KokyakuDto> kokyakuItems;
//↓↓↓↓↓↓↓↓検索項目↓↓↓↓↓↓↓↓↓
	/**
	 * 検索条件項目(検索タイプ)
	 */
	@SubapplicationScope
	public int searchType;
	/**
	 * 顧客区分　個人:1　企業:2
	 */
	@SubapplicationScope
	public String kyaKbn;
	/**
	 * 検索条件項目（検索顧客名）
	 */
	@SubapplicationScope
	public String kyaNameCond;
	/**
	 * 検索条件項目（検索メールアドレス）
	 */
	@SubapplicationScope
	public String kyaMailAddressCond;
	/**
	 * 検索条件項目（検索住所）
	 */
	@SubapplicationScope
	public String kyaAddressCond;
	/**
	 * 検索条件項目（都道府県コード）
	 */
	@SubapplicationScope
	public String kyaAddCdCond;
	/**
	 * 検索条件項目（担当営業コード）
	 */
	@SubapplicationScope
	public String kyaTantouCdCond;
	/**
	 * 検索条件項目（顧客グループコード）
	 */
	@SubapplicationScope
	// public Integer kokyakuGroupCodeCond;
	// 2018/5/29 変更
	public Integer[] kokyakuGroupCodeCond;
	/**
	 * 検索条件項目（読者グループコード）
	 */
	@SubapplicationScope
	public Integer mgNoCond;
	/**
	 * 検索条件項目（顧客インポート履歴コード）
	 */
	@SubapplicationScope
	public String kirSearchKeyCond;
	/**
	 * 検索条件項目（月コード）
	 */
	@SubapplicationScope
	public String birthdayMMCond;
	/**
	 * 検索条件項目（売上担当者コード）
	 */
	@SubapplicationScope
	public String schSalesTantouCd;
	/**
	 * 検索条件項目（売上店舗コード）
	 */
	@SubapplicationScope
	public String schOfficeCd;
	/**
	 * 検索条件項目（診療詳細区分）
	 */
	@SubapplicationScope
	public String schMedicalDetailKbn;
	/**
	 * 検索条件項目（1：来店動機グループ or 2：来店動機 ラジオ）
	 */
	@SubapplicationScope
	public String kyaDoukiCdCondKbn;

	/**
	 * 検索条件項目（来店動機グループコード）
	 */
	@SubapplicationScope
	public String kyaDoukiGroupCdCond;

	/**
	 * 検索条件項目（来店動機コード）
	 */
	@SubapplicationScope
	public String kyaDoukiCdCond;

	/**
	 * 検索条件項目（頭文字）
	 */
	@SubapplicationScope
	public String kashiraMoji;
	/**
	 * 基本検索項目
	 */
	@SubapplicationScope
	public String kihonSerchName;
	/**
	 * 顧客TBL 検索キー
	 */
	@SubapplicationScope
	public KokyakuSKey skey;

	/**
	 * 会員番号（検索キー）
	 */
	@SubapplicationScope
	public String schKyaKaiinNo;

	/**
	 * 検索条件項目（会員ランクコード）
	 */
	@SubapplicationScope
	public Integer schMemberRankCd;

	/**
	 * 検索条件項目（期限切れ間近）
	 */
	@SubapplicationScope
	public boolean schMemberRankLimitFlg;

	/**
	 * 検索条件項目（期限切れ間近 区分）
	 * 1:会員ランクごとに設定した日付で絞込み
	 * 2:日後に期限切れ
	 */
	@SubapplicationScope
	public String schMemberRankLimitNoticeKbn;

	/**
	 * 検索条件項目（期限切れ間近 日後）
	 */
	@SubapplicationScope
	@LongRange(minimum = 0, maximum = 99999999)
	public Integer schMemberRankLimitOverDay;

	/**
	 * 売掛金残高なし(検索キー)
	 */
	@SubapplicationScope
	public boolean schZandakaZeroFlg017A0;
	/**
	 * 売掛金残高なし(検索キー)
	 */
	@SubapplicationScope
	public boolean schZandakaZeroFlg017A1;
	/**
	 * 誕生日/設立日（検索キー）
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern="yyyy/MM/dd", target="doSerchByMultiple")
	public Date schKyaBirthday;
	/**
	 * 顧客電話番号1（市外局番）（検索キー）
	 */
	@SubapplicationScope
	public String schKyaTel1;
	/**
	 * 顧客電話番号2（市内局番）（検索キー）
	 */
	@SubapplicationScope
	public String schKyaTel2;
	/**
	 * 顧客電話番号3（加入者番号）（検索キー）
	 */
	@SubapplicationScope
	public String schKyaTel3;
	/**
	 * FAX番号1（市外局番）（検索キー）
	 */
	@SubapplicationScope
	public String schKyaFax1;
	/**
	 * FAX番号2（市外局番）（検索キー）
	 */
	@SubapplicationScope
	public String schKyaFax2;
	/**
	 * FAX番号2（市外局番）（検索キー）
	 */
	@SubapplicationScope
	public String schKyaFax3;
	/**
	 * 最新来店日From（検索キー）
	 */
	@SubapplicationScope
	public String schKyaLastPurchaseDateFrom;
	/**
	 * 最新来店日To（検索キー）
	 */
	@SubapplicationScope
	public String schKyaLastPurchaseDateTo;
	/**
	 * 職業コード：個人（検索キー）
	 */
	@SubapplicationScope
	public String schKyaSyokugyoCd;
	/**
	 * 業種コード：企業（検索キー）
	 */
	@SubapplicationScope
	public String schKyaGyosyuCd;
	/**
	 * 郵便番号1（検索キー）
	 */
	@SubapplicationScope
	public String schKyaPostNo1;
	/**
	 * 郵便番号2（検索キー）
	 */
	@SubapplicationScope
	public String schKyaPostNo2;
	/**
	 * 血液型:個人（検索キー）
	 */
	@SubapplicationScope
	public String schKyaBType;
	/**
	 * 性別:個人（検索キー）
	 */
	@SubapplicationScope
	public String schKyaSex;
	/**
	 * 宛先不明メールアドレスのみ（検索キー）
	 */
	@SubapplicationScope
	public boolean unKnownMailAdd;
	/**
	 * 新規客（検索キー）
	 */
	@SubapplicationScope
	public boolean newVisiterFlg;

	/**
	 * 検索条件項目（コースチケット複数検索）
	 */
	@SubapplicationScope
	public boolean schCourseTicketsMultiFlg;

	/**
	 * 検索条件項目（コースチケット複数検索）個別保存用
	 */
	@SubapplicationScope
	public boolean saveSchCourseTicketsMultiFlg;

	/**
	 * 検索条件項目（コースチケット有効期限切れ）
	 */
	@SubapplicationScope
	public String schCourseTicketsLimit;

	/**
	 * 検索条件項目（コースチケット残枚数）
	 */
	@SubapplicationScope
	public String schCourseTicketsRemnantCount;

	/**
	 * 検索条件項目（チャージチケット複数検索）
	 */
	@SubapplicationScope
	public boolean schChargeTicketsMultiFlg;

	/**
	 * 検索条件項目（チャージチケット複数検索）
	 */
	@SubapplicationScope
	public boolean saveSchChargeTicketsMultiFlg;

	/**
	 * 検索条件項目（チャージチケット有効期限切れ）
	 */
	@SubapplicationScope
	public String schChargeTicketsLimit;

	/**
	 * 検索開始年月日
	 */
	@SubapplicationScope
	public String schSalesTermSta;

	/**
	 * 検索終了年月日
	 */
	@SubapplicationScope
	public String schSalesTermEnd;

	/**
	 * 売上合計 開始
	 */
	@SubapplicationScope
	public Integer schSalesTotalSta;

	/**
	 * 売上合計 終了
	 */
	@SubapplicationScope
	public Integer schSalesTotalEnd;

	/**
	 * 商品切替（1：商品グループID、2：商品Id）
	 */
	@SubapplicationScope
	public String schGoodsKbn;

	/**
	 * 商品グループID（保持用）
	 */
	@SubapplicationScope
	public String schGoodsGroup;

	/**
	 * 商品ID（保持用）
	 */
	@SubapplicationScope
	public String schGoodsId;

	/**
	 * 所属店舗
	 */
	@SubapplicationScope
	public String schKokyakuOfficeCd;

	/**
	 * 診察券番号
	 */
	@SubapplicationScope
	public String schPatientRegistrationCardNumber;

	/**
	 * 他社レセコン連携の有無
	 */
	@PageScope
	public boolean outsideRezeptLinkFlg;

	/**
	 * 他社レセコン連携の種別
	 */
	@PageScope
	public String outsideRezeptCd;


//↓↓↓↓↓↓↓↓顧客グループ項目検索項目↓↓↓↓↓↓↓↓↓
	/**
	 * 顧客グループ（検索キー）
	 */
	@SubapplicationScope
	public List<KokyakuKanriGroupDto> schKokyakuKanriGroupDtoItems;

	@SubapplicationScope
	public int schKokyakuKanriGroupDtoIndex;

	/**
	 * 入力項目のリスト（検索キー）
	 */
	@SubapplicationScope
	public List<KokyakuGroupItemDto> schKokyakuGroupItemDtoItems;

	@SubapplicationScope
	public int schKokyakuGroupItemDtoIndex;

	/**
	 * リスト形式入力項目の選択肢のリスト（検索キー）
	 */
	@SubapplicationScope
	public List<KokyakuGroupItemOptionDto> schKokyakuGroupItemOptionDtoItems;

	@SubapplicationScope
	public int schKokyakuGroupItemOptionDtoIndex;

	/**
	 * 通知設定されている顧客グループ項目コード（検索キー）
	 */
	@SubapplicationScope
	public Integer schNoticeKgiItemCd;

	/**
	 * 通知設定されている顧客グループ項目の有無（検索キー）
	 */
	@SubapplicationScope
	public boolean schKgiNoticeFlg;

	/**
	 *顧客グループ
	 */
	@SubapplicationScope
	public Integer schKokyakuGroupCode;

	/**
	 * 通知検索の日前
	 */
	@SubapplicationScope
	@LongRange(minimum = 0, maximum = 100)
	@RegularExpression(messageId="Wapp0010",pattern = HmConst.PATTERN_HNKAKU_SUJI)
	public Integer noticeKgiItemDayBefore;


//↑↑↑↑↑↑↑↑顧客グループ項目検索項目↑↑↑↑↑↑↑↑

	/**
	 * 検索入力フォームを開いているかどうか、
	 * 判断するためのフラグ
	 */
	@SubapplicationScope
	public boolean searchOpendFlg;

	@SubapplicationScope
	public String salesImportAuth;

	/**
	 * 他店舗顧客検索フラグ
	 */
	@SubapplicationScope
	public boolean otherOfficeSearchFlag;

	/**
	 * 引継項目
	 */
	public static final String TAKE_OVER_PROPERTIES_017 =
		"pageNum01700,sortType01700,pageLimit01700,searchType," +
		"kyaKbn,kyaNameCond,kyaMailAddressCond,kyaAddressCond," +
		"kyaAddCdCond,kyaTantouCdCond,kokyakuGroupCodeCond,mgNoCond,kirSearchKeyCond,birthdayMMCond,kyaDoukiCdCond,kyaDoukiCdCondKbn,kyaDoukiGroupCdCond," +
		"kashiraMoji,kihonSerchName,skey,kokyakuItems," +
    	"schKyaKaiinNo,schKyaBirthday,schKyaTel1,schKyaTel2,schMemberRankCd,schMemberRankLimitFlg,schMemberRankLimitNoticeKbn,schMemberRankLimitOverDay," +
    	"schKyaTel3,schKyaFax1,schKyaFax2,schKyaFax3," +
    	"schKyaLastPurchaseDateFrom,schKyaLastPurchaseDateTo," +
    	"schKyaSyokugyoCd,schKyaGyosyuCd,schKyaPostNo1," +
    	"schKyaPostNo2,schKyaBType,unKnownMailAdd,newVisiterFlg,schSalesTermSta,schSalesTermEnd,schSalesTotalSta,schSalesTotalEnd,schGoodsId,schGoodsKbn,schGoodsGroup,schSalesTantouCd,schOfficeCd,schMedicalDetailKbn,searchOpendFlg,kokyakuTuikaFlg," +
    	"schCourseTicketsMultiFlg,schCourseTicketsLimit,schCourseTicketsRemnantCount,schChargeTicketsMultiFlg,schChargeTicketsLimit," +
    	"doHmma017DeleteAuthFlg,doHmma017CstmImpAuthFlg,doHmma017CstmExpAuthFlg," +
    	"doHmma017AddrRefAuthFlg,doHmma017MailRefAuthFlg," +
    	"schKokyakuKanriGroupDtoItems,schKokyakuKanriGroupDtoIndex,schKokyakuGroupItemDtoItems,schKokyakuGroupItemDtoIndex,schKokyakuGroupItemOptionDtoItems,schKokyakuGroupItemOptionDtoIndex,schNoticeKgiItemCd,schKgiNoticeFlg,schKokyakuGroupCode,noticeKgiItemDayBefore" +
    	",schKyaSex,schKokyakuOfficeCd,saveSchCourseTicketsMultiFlg,saveSchChargeTicketsMultiFlg,otherOfficeSearchFlag,schPatientRegistrationCardNumber";

	public static final String TAKE_OVER_PROPERTIES_021E1 =
		"schKyaKaiinNo";
	/**
	 * 画面ID
	 */
	public static final String PAGE_ID = "hmma_hmma017_hmma01700";

	/**
	 * 一覧から選択されたグループ情報の番号
	 * (編集画面で使用)（顧客グループ項目編集でも使用）
	 */
	@SubapplicationScope
	public Integer selKokyakuGroupCode;

	/**
	 * 顧客管理の検索条件制限月数パラメータ
	 */
	public static final String HMMA017_LIMIT_MONTH = "hmma017.limit.month";

	/**
	 * 顧客管理の検索条件件数制限なしパラメータ
	 */
	public static final String HMMA017_LIMIT_NO_COUNT = "hmma017.limit.no.count";

	/**
	 * 顧客管理の検索条件制限月数
	 */
	@SubapplicationScope
	public int limitMonth;

/*----------------------------------------------*/
/* 検索条件項目	Hmma0178用						*/
/*----------------------------------------------*/
	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit01780Items;

	/**
	 * 基本検索項目
	 */
	@SubapplicationScope
	public String serchType;

	/**
	 * 検索条件項目（顧客グループ名）
	 */
	@SubapplicationScope
	public String kokyakuGroupNameCond;

/*----------------------------------------------*/
/* ページ遷移変数等					Hmma0178用	*/
/*----------------------------------------------*/
	/**
	 *顧客グループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01780;
	/**
	 * 顧客グループ一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01780;
	/**
	 * 顧客グループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01780;

	/**
	 *顧客グループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01710;

	/**
	 * 顧客グループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01710;

/*----------------------------------------------*/
/* 一覧項目							Hmma0178用	*/
/*----------------------------------------------*/

	/**
	 * 顧客グループ一覧リスト
	 */
	@SubapplicationScope
	public List<KokyakuKanriGroupDto> kokyakuKanriGroupItems;

	/*----------------------------------------------*/
	/* 保持・画面制御項目				Hmma0178用	*/
	/*----------------------------------------------*/

	/**
	 * 引継項目
	 */
	public static final String TAKE_OVER_PROPERTIES_0178 =
		"pageLimit01780Items,serchType,kokyakuGroupNameCond," +
		"pageNum01780,sortType01780,pageLimit01780," +
		"kokyakuKanriGroupItems,selKokyakuGroupCode";
	/**
	 * 権限-削除
	 */
	@SubapplicationScope
	public boolean doHmma017DeleteAuthFlg;
	/**
	 * 権限-顧客データのインポート
	 */
	@SubapplicationScope
	public boolean doHmma017CstmImpAuthFlg;
	/**
	 * 権限-顧客データのエクスポート
	 */
	@SubapplicationScope
	public boolean doHmma017CstmExpAuthFlg;
	/**
	 * 権限-住所の閲覧
	 */
	@SubapplicationScope
	public boolean doHmma017AddrRefAuthFlg;
	/**
	 * 権限-住所の追加
	 */
	@SubapplicationScope
	public boolean doHmma017AddrAddAuthFlg;
	/**
	 * 権限-住所の編集
	 */
	@SubapplicationScope
	public boolean doHmma017AddrModAuthFlg;
	/**
	 * 権限-メールアドレスの閲覧
	 */
	@SubapplicationScope
	public boolean doHmma017MailRefAuthFlg;
	/**
	 * 権限-メールアドレスの追加
	 */
	@SubapplicationScope
	public boolean doHmma017MailAddAuthFlg;
	/**
	 * 権限-メールアドレスの編集
	 */
	@SubapplicationScope
	public boolean doHmma017MailModAuthFlg;
	/**
	 * 権限-ポイントの編集
	 */
	@SubapplicationScope
	public boolean doHmma017PointAuthFlg;
	/**
	 * 権限-ログインパスワードの閲覧・編集
	 */
	@SubapplicationScope
	public boolean doHmma017PwAuthFlg;
	/**
	 * 権限-売掛入金
	 */
	@SubapplicationScope
	public boolean doHmma017RecievableDeposit;
	/**
	 * 顧客追加登録フラグ
	 */
	@SubapplicationScope
	public boolean kokyakuTuikaFlg;

	/**
	 * 顧客の一括操作、インポート、エクスポート機能の表示切替
	 */
	@SubapplicationScope
	public boolean customersDataImportEnableFlg;

	/**
	 * 大量顧客などでエクスポートを実行すると危険な会社は抑制(無効に)するためのフラグ (true:無効、false:有効)
	 */
	@SubapplicationScope
	public boolean dataExportDisableFlg;

/*----------------------------------------------*/
/* 保持・画面制御項目				Hmma01711用	*/
/*----------------------------------------------*/

	/**
	 * 残役務表示フラグ
	 */
	@SubapplicationScope
	public boolean checkbox1 = true;

	/**
	 * 有効期限切れ表示フラグ
	 */
	@SubapplicationScope
	public boolean checkbox2 = true;

/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/
	/**
	 * メルマガ共通ロジック
	 */
	public transient KokyakuLogic kokyakuLogic;

	/**
	 * 顧客移行処理共通ロジック
	 */
	public transient HmKokyakuDataIOLogic hmKokyakuDataIOLogic;

	/**
	 * 売上移行処理共通ロジック
	 */
	public transient HmSalesDataIOLogic hmSalesDataIOLogic;

	/**
	 * 顧客移行処理共通ロジック
	 */
	public transient HmHirePurchaseImportDataLogic hmHirePurchaseImportDataLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 顧客名存在チェック(個人)
	 * @return
	 * 		true  : 同一の顧客名あり
	 * 		false : 同一の顧客名なし
	 */
	public boolean ajaxChkKyaNameKojin(){

		if(null == this.chkKyaName ) throw new SRuntimeException("Eapp0001");

		//存在チェック
		boolean ret = this.kokyakuLogic.chkKyaName(this.hansokuUserDto.getCompanyCd(),this.chkKyaName,HmConst.KYA_KBN_KOJIN);
		return ret;
	}
	/**
	 * 顧客名存在チェック(企業)
	 * @return
	 * 		true  : 同一の顧客名あり
	 * 		false : 同一の顧客名なし
	 */
	public boolean ajaxChkKyaNameKigyo(){

		if(null == this.chkKyaName ) throw new SRuntimeException("Eapp0001");

		//存在チェック
		boolean ret = this.kokyakuLogic.chkKyaName(this.hansokuUserDto.getCompanyCd(),this.chkKyaName,HmConst.KYA_KBN_KIGYO);
		return ret;
	}

	/**
	 * メールアドレス存在チェック
	 * @return
	 * 		true  : 同一のメールアドレスあり
	 * 		false : 同一のメールアドレスなし
	 */
	public boolean ajaxChkKyaMailAddress(){

		if(null == this.chkKyaMailAddress ) throw new SRuntimeException("Eapp0001");

		//存在チェック
		boolean ret = this.kokyakuLogic.chkKyaMailAddress(this.hansokuUserDto.getCompanyCd(),this.chkKyaMailAddress);
		return ret;
	}

	/**
	 * 会員番号存在チェック
	 * @return
	 * 		true  : 同一の会員番号あり
	 * 		false : 同一の会員番号なし
	 */
	public boolean ajaxChkKyaKaiinNo(){

		if(null == this.chkKyaKaiinNo) throw new SRuntimeException("Eapp0001");

		//存在チェック
		boolean ret = this.kokyakuLogic.chkKyaKaiinNo(this.hansokuUserDto.getCompanyCd(),this.chkKyaKaiinNo);
		return ret;
	}

	/**
	 * インポート／エクスポート進捗状況取得
	 * ※Ajax関数
	 * @throws IOException
	 */
	public KokyakuDataIoDto ajaxGetProgress() throws IOException{

		CompanyDto comDto = this.hmKokyakuDataIOLogic.selectKokyakuDataTransition( this.getHansokuUserDto().getCompanyCd() );

		KokyakuDataIoDto kokyakuDataIoDto =
			new KokyakuDataIoDto(
					comDto.getKokyakuImportStatusName(),
					comDto.getKokyakuImportResult(),
					comDto.getKokyakuExportStatusName(),
					comDto.getKokyakuExportResult(),
					comDto.isKokyakuExportExist(),
					comDto.getExPercent(),
					comDto.getExportDatetime(),
					comDto.getInPercent(),
					comDto.getInportDatetime(),
					comDto.getImportFile()
					);

		return kokyakuDataIoDto;
	}


	/**
	 * progress bar ajax request for interview sheet export to csv
	 * ※Ajax関数
	 * @throws IOException
	 */
	public KokyakuDataIoDto ajaxGetProgressIsa() throws IOException{

		CompanyDto comDto = this.hmKokyakuDataIOLogic.selectKokyakuDataTransitionIsa( this.getHansokuUserDto().getCompanyCd() );

		KokyakuDataIoDto kokyakuDataIoDto =
			new KokyakuDataIoDto(
					comDto.getKokyakuExportStatusName(),
					comDto.getKokyakuExportResult(),
					comDto.isKokyakuExportExist(),
					comDto.getIsaExPercent(),
					comDto.getIsaExportDatetime()
					);

		return kokyakuDataIoDto;
	}

	/**
	 * progress bar ajax request for beauty diagnosis to export csv
	 * ※Ajax関数
	 * @throws IOException
	 */
	public KokyakuDataIoDto ajaxGetProgressKfbd() throws IOException{

		CompanyDto comDto = this.hmKokyakuDataIOLogic.selectKokyakuDataTransitionKfbd( this.getHansokuUserDto().getCompanyCd() );

		KokyakuDataIoDto kokyakuDataIoDto =
			new KokyakuDataIoDto(
					comDto.getKokyakuExportStatusName(),
					comDto.getKokyakuExportResult(),
					comDto.isKokyakuExportExist(),
					comDto.getKfbdExPercent(),
					comDto.getKfbdExportDatetime()
					);

		return kokyakuDataIoDto;
	}




	/**
	 * インポート／エクスポート進捗状況取得
	 * ※Ajax関数
	 * @throws IOException
	 */
	public SalesDataIoDto ajaxGetSalesInportProgress() throws IOException{

		SalesDataTransitionDto sdtDto = this.hmSalesDataIOLogic.selSalesDataTransition(this.getHansokuUserDto().getCompanyCd());

		SalesDataIoDto salesDataIoDto =
			new SalesDataIoDto(
					GrStr.nullChanged(sdtDto.getSdtImportStatusName(),""),
					GrStr.nullChanged(sdtDto.getSdtImportResult(),""),
					GrStr.nullChanged(sdtDto.getSdtExportStatusName(),""),
					GrStr.nullChanged(sdtDto.getSdtExportResult(),""),
					sdtDto.isSdtExportExist(),
					sdtDto.getSdtExportPercent(),
					sdtDto.getSdtExportDatetime(),
					sdtDto.getSdtImportPercent(),
					sdtDto.getSdtImportDatetime(),
					GrStr.nullChanged(sdtDto.getSdtImportFile(),"")
					);

		return salesDataIoDto;
	}

	/**
	 * インポート／エクスポート進捗状況取得
	 * ※Ajax関数
	 * @throws IOException
	 */
	public HirePurchaseDataIoDto ajaxGetReceivableImportProgress() throws IOException{

		HirePurchaseImportDataTransitionDto hdtDto =
			this.hmHirePurchaseImportDataLogic.selectHirePurchaseImportDataTransition(this.getHansokuUserDto().getCompanyCd());

		HirePurchaseDataIoDto hirePurchaseDataIoDto =
			new HirePurchaseDataIoDto(
					hdtDto.getHdtImportStatusName(),
					hdtDto.getHdtImportResult(),
					hdtDto.getHdtImportPercent(),
					hdtDto.getHdtImportDatetime(),
					hdtDto.getHdtImportFile());

		return hirePurchaseDataIoDto;
	}

	/**
	 * 権限設定
	 */
	public void setAuthority(){
		this.doHmma017DeleteAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma017Delete-999");
		this.doHmma017CstmImpAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01783-999");
		this.doHmma017CstmExpAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01708-999");
		this.doHmma017AddrRefAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma017AddrRef-999");
		this.doHmma017AddrAddAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma017AddrAdd-999");
		this.doHmma017AddrModAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma017AddrMod-999");
		this.doHmma017MailRefAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma017MailRef-999");
		this.doHmma017MailAddAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma017MailAdd-999");
		this.doHmma017MailModAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma017MailMod-999");
		this.doHmma017PointAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma017Point-999");
		this.doHmma017PwAuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma017Pw-999");
		this.doHmma017RecievableDeposit = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma017_hmma017A9", "hmma_hmma017_hmma017A9");
		this.dataExportDisableFlg = this.isDataExportDisable();
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01700() {

		//一覧画面に遷移
		return Hmma01700Page.class;
	}

	/**
	 * 新規登録画面遷移(個人)
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01701() {

		// 新規登録画面(個人)に遷移
		return Hmma01701Page.class;
	}

	/**
	 * 新規登録画面遷移（企業）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01702() {

		//新規登録画面（企業）に遷移
		return Hmma01702Page.class;
	}

	/**
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01703() {

		//新規登録画面（企業）に遷移
		return Hmma01703Page.class;
	}

	/**
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01710() {

		return Hmma01710Page.class;
	}

	/**
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01704() {

		//新規登録画面（企業）に遷移
		return Hmma01704Page.class;
	}


	/**
	 * 一括登録画面遷移
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01707() {

		//一括登録画面に遷移
		return Hmma01707Page.class;
	}

	/**
	 * 顧客エクスポート画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01708() {

		//顧客グループ画面に遷移
		return Hmma01708Page.class;
	}

	/**
	 * 顧客グループ画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01780() {

		//顧客グループ画面に遷移
		return Hmma01780Page.class;
	}

	/**
	 * 顧客グループ登録画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01781() {

		//顧客グループ画面に遷移
		return Hmma01781Page.class;
	}

	/**
	 * 顧客インポート画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01783() {

		//顧客グループ画面に遷移
		return Hmma01783Page.class;
	}

	/**
	 * 売上インポート画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017 + ",salesImportAuth")
	public Class<?> doHmma01787() {

		//顧客グループ画面に遷移
		return Hmma01787Page.class;
	}

	/**
	 * 未払顧客一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma017A0() {

		//初期表示100件にSET
//		this.setPageLimit("100");

		//未払顧客一覧画面に遷移
		return Hmma017A0Page.class;
	}

	/**
	 * 売掛金管理 - 売掛入金一覧画面遷移
	 * @author css m.fujiwara
	 * @since 2014.06.16
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma017A8() {

		//売掛金管理 - 売掛入金一覧画面遷移
		return Hmma017A8Page.class;
	}

	/**
	 * マイレージ管理画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma017B1() {

		//マイレージ管理画面に遷移
		return Hmma017B1Page.class;
	}

	/**
	 *  売掛金インポート画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma017C1() {
		return Hmma017C1Page.class;
	}

	/**
	 * 売り上げインポート認証
	 * @return
	 */
	public boolean ajaxChkAuthorityPassword() {
		boolean blnChk = false;

		if (this.chkAuthority == null) {
			return blnChk;
		}

		String strValue = this.hmCommonLogic.getStrParam( null, null, "hmma01787.check.password");
		if (this.chkAuthority.equals(strValue)) {
			blnChk = true;
		}
		return blnChk;
	}

	/**
     * ダイナミックプロパティdoHmma01701個人新規追加 2008-12-19削除
     * @return
     */
    public boolean getDoHmma01701Disabled() {

    	if(this.kokyakuTuikaFlg ){
    		 return false;
    	}else{
    		 return true;
    	}
    }

    /**
     * ダイナミックプロパティdoHmma01702企業新規追加
     * @return
     */
    public boolean getDoHmma01702Disabled() {

    	if(this.kokyakuTuikaFlg ){
    		 return false;
    	}else{
    		 return true;
    	}
    }

    /**
     * 顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
     *
     * @return
     */
    protected boolean isCustomersDataImportEnable() {

		String paramValue = this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA017_CUSTOMERS_DATA_IMPORT_ENABLE);

		//データが無ければ有効
		if (paramValue == null) {
			return true;
		}

		if (HmConst.HMMA017_CUSTOMERS_DATA_IMPORT_ENABLE_ON.equals(paramValue)) {
			return true;
		} else {
			return false;
		}

    }

	/**
	 * 大量顧客などでエクスポートを実行すると危険な会社は抑制(無効に)するためのフラグ (true:無効、false:有効)
	 *
	 * @return
	 */
	protected boolean isDataExportDisable() {
		String paramValue = this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA017_DATA_EXPORT_DISABLE);

		// データが無ければ有効
		if (paramValue == null) {
			return false;
		}

		// 値が PARAM_ON なら 無効
		if (HmConst.PARAM_ON.equals(paramValue)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 顧客個人詳細の権限フラグ
	 */
	public boolean isHmma01703AuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma017_hmma01703", "hmma_hmma017_hmma01703");
	}

	/**
	 * 顧客個人詳細の権限フラグ
	 */
	public boolean isHmma01710AuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma017_hmma01710", "hmma_hmma017_hmma01710");
	}

	/**
	 * 顧客管理の検索条件制限月数を取得（未設定＝「3」ヶ月）
	 *
	 * @return
	 */
	public int getLimitMonth() {
		String resultParam = this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, HMMA017_LIMIT_MONTH);
		if (resultParam != null) {
			this.limitMonth = Integer.parseInt(resultParam);
		} else {
			this.limitMonth = 3;
		}
		return this.limitMonth;
	}

	/**
	 * 顧客管理の検索条件件数制限なし(true:制限なし)
	 *
	 * @return
	 */
	public boolean isLimitNoCount() {
		String resultParam = this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, HMMA017_LIMIT_NO_COUNT);
		if (resultParam != null && resultParam.equals(HmConst.PARAM_ON)) {
			return true;
		}
		return false;
	}

	/**
	 * 未連携顧客をレセコンから取込
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01770() {
		return Hmma01770Page.class;
	}

	/**
	 * 問診票のエクスポート
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma017E1() {
		return Hmma017E1Page.class;
	}

	/**
	 * Beauty診断のエクスポート
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma017E2() {
		return Hmma017E2Page.class;
	}


	/**
	 * 未連携顧客をレセコンへ出力
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01771() {
		return Hmma01771Page.class;
	}

	/**
	 * ダミー顧客フラグ表示
	 * @return
	 */
	protected boolean isDummyflagDisp() {

		String paramValue = this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA017_DUMMYFLAG_DISP);

		// データが無ければ非表示
		if (paramValue == null) {
			return false;
		}

		// 値が PARAM_ON なら 表示
		if (HmConst.PARAM_ON.equals(paramValue)) {
			return true;
		} else {
			return false;
		}
	}
	//ビューティーラッシュ add 2021/02/08 start
	/*
	 *to check customer is beauty rashi or not
	 */
	public boolean isCustomerBeautyRashi() {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.IS_CUSTOMER_BEAUTY_RASHI));
  }
	//ビューティーラッシュ add 2021/02/08 end
}
