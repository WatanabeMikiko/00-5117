/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;

import jp.co.groony.util.GrDate;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 販促アプリの購入会社テーブルDTO
 * @author ootsubo
 *
 */
@Bean(table="company")
public class CompanyDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -4255727089358811254L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 会社名
	 */
	private String coSyaMei;

	/**
	 * フリガナ
	 */
	private String coFurigana;

	/**
	 * 頭文字
	 */
	private String coKashira;

	/**
	 * 郵便番号1
	 */
	private String coPostNo1;

	/**
	 * 郵便番号2
	 */
	private String coPostNo2;

	/**
	 * 都道府県コード
	 */
	private String coAddCd;

	/**
	 * 住所１
	 */
	private String coAddress1;

	/**
	 * 住所２
	 */
	private String coAddress2;

	/**
	 * 住所３
	 */
	private String coAddress3;

	/**
	 * 業種コード
	 */
	private String coGyousyuCd;

	/**
	 * メールアドレス
	 */
	private String coMailAddress;

	/**
	 * 電話番号(市外局番)
	 */
	private String coTel1;

	/**
	 * 電話番号(市内局番)
	 */
	private String coTel2;

	/**
	 * 電話番号(利用者番号)
	 */
	private String coTel3;

	/**
	 * FAX番号(市外局番)
	 */
	private String coFax1;

	/**
	 * FAX番号(市内局番)
	 */
	private String coFax2;

	/**
	 * FAX番号(利用者番号)
	 */
	private String coFax3;

	/**
	 * 担当者電話番号(市外局番)
	 */
	private String coTanTel1;

	/**
	 * 担当者電話番号(市内局番)
	 */
	private String coTanTel2;

	/**
	 * 担当者電話番号(加入者番号)
	 */
	private String coTanTel3;

	/**
	 * 担当者携帯電話番号(1～3桁)
	 */
	private String coTanMTel1;

	/**
	 * 担当者携帯電話番号(4～7桁)
	 */
	private String coTanMTel2;

	/**
	 * 担当者携帯電話番号(8～11桁)
	 */
	private String coTanMTel3;

	/**
	 * 担当者年齢
	 */
	private Integer coTanAge;

	/**
	 * 担当者性別コード
	 */
	private String coTanSexCd;

	/**
	 * 担当者役職
	 */
	private String coTanYaku;

	/**
	 * 担当者登録日付
	 */
	private Date coTanRegDate;

	/**
	 * 決裁者名
	 */
	private String coKetName;

	/**
	 * 決裁者メールアドレス
	 */
	private String coKetMail;

	/**
	 * 決裁者電話番号(市外局番)
	 */
	private String coKetTel1;

	/**
	 * 決裁者電話番号(市内局番)
	 */
	private String coKetTel2;

	/**
	 * 決裁者電話番号(加入者番号)
	 */
	private String coKetTel3;

	/**
	 * 決裁者携帯電話番号(1～3桁)
	 */
	private String coKetMTel1;

	/**
	 * 決裁者携帯電話番号(4～7桁)
	 */
	private String coKetMTel2;

	/**
	 * 決裁者携帯電話番号(8～11桁)
	 */
	private String coKetMTel3;

	/**
	 * 決裁者年齢
	 */
	private Integer coKetAge;

	/**
	 * 決裁者性別コード
	 */
	private String coKetSexCd;

	/**
	 * 決裁者役職
	 */
	private String coKetYaku;

	/**
	 * 決裁者備考
	 */
	private String coKetBikou;

	/**
	 * 決裁者登録日付
	 */
	private Date coKetRegDate;

	/**
	 * 備考
	 */
	private String coBikou;

	/**
	 * アプリケーション利用アカウント数
	 */
	private Integer coAppAccunt;

	/**
	 * メールBOXサイズ
	 */
	private Integer coMailBoxSize;

	/**
	 * メールアプリケーション数(アカウント数)
	 */
	private Integer coMailAppCnt;

	/**
	 * メールフォルダ数
	 */
	//private Integer coMailFolderCnt;

	/**
	 * グループ
	 */
	private boolean coAppGroup;

	/**
	 * メルマガサービス購入数
	 */
	private Integer coMgKounyuCnt;

	/**
	 * メルマガ総配信数
	 */
	private Integer coMgTotalSendcnt;

	/**
	 * メルマガ毎月配信追加数
	 */
	private Integer coMgMonthlyAddCnt;

	/**
	 * 顧客管理レコード数
	 */
	private Integer coKokyakuRecordCnt;

	/**
	 * 担当営業コード
	 */
	private String coTaEigyoCd;

	/**
	 * 契約区分
	 */
	private String coKeiyakuKbn;

	/**
	 * 顧客データエクスポートステータス
	 */
	private String exportStatus;

	/**
	 * 顧客データエクスポート予定件数
	 */
	private Integer exportAllcnt;

	/**
	 * 顧客データエクスポート済み件数
	 */
	private Integer exportCnt;

	/**
	 * 顧客データエクスポートエラー件数
	 */
	private Integer exportErrcnt;

	/**
	 * 顧客データエクスポートパーセント
	 */
	private Integer exPercent;

	/**
	 * 顧客データエクスポート日付
	 */
	private Timestamp exportDatetime;

	/**
	 * 顧客データインポートステータス
	 */
	private String inportStatus;

	/**
	 * 顧客データインポート予定件数
	 */
	private Integer inportAllcnt;

	/**
	 * 顧客データインポート済み件数
	 */
	private Integer inportCnt;

	/**
	 * 顧客データインポートエラー件数
	 */
	private Integer inportErrcnt;

	/**
	 * 顧客データインポートパーセント
	 */
	private Integer inPercent;


	/**
	 * 顧客データインポート日付
	 */
	private Timestamp inportDatetime;

	/**
	 * 顧客データインポートファイル名
	 */
	private String importFile;

	/**
	 * パスワード有効期限区分
	 */
	private String coPassvalidPeriodKbn;

	/**
	 * パスワード有効日数
	 */
	private String coPassvalidDays;

	/**
	 * 現在使用しているメールボックスの容量
	 */
	private BigDecimal coMailBoxUsedSize;

	/**
	 * ログインＵＲＬ
	 */
	private String coLoginUrl;

	/**
	 * 店舗数
	 */
	private Integer coTenpoCnt;

	/**
	 * POS端末数
	 */
	private Integer coPosTermCnt;

	/**
	 * POS区分
	 */
	private String coPosKbn;

	/**
	 * 登録ユーザ
	 */
	private String regUser;

	/**
	 * 登録日付
	 */
	private Timestamp regDate;

	/**
	 * 更新ユーザ
	 */
	private String updUser;

	/**
	 * 更新日付
	 */
	private Timestamp timestamp;

	/**
	 * 住所(文字数制限)
	 */
	private String coAddressCut;

	/**
	 * メルマガ配信数追加購入の回数券使用回数
	 */
	private Integer coMgKounyuCntUse;

	/**
	 * 社名
	 */
	private String coKaiinSyaMei;

	/**
	 * 顧客データ格納ディレクトリ名
	 */
	private String coKokyakuFolderName;

	/**
	 * 顧客データ格納ディレクトリ内ファイル数
	 */
	private Integer coKokyakuFolderCnt;

	/**
	 * 会社ロゴ
	 */
	private String coLogoImage;

	/**
	 * 他社連携レセコンコード
	 */
	private String outsideRezeptCd;

	/**
	 * 他社連携レセコン 会社識別子
	 */
	private String outsideRezeptLinkKey;

	/**
	 * 他社連携レセコンOCR有無
	 */
	private boolean outsideOcrFlg;

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/


	/**
	 * 一覧表示項目（顧客名表示用）
	 */
	private String coCutSyaMeiDsp;

	/**
	 * 一覧表示項目（住所表示用）
	 */
	private String coCutAddDsp;

	/**
	 * 一覧表示項目(電話番号)
	 */
	private String coTelDsp;

	/**
	 * 一覧表示項目(当社担当名)
	 */
	private String coCutTaNameDsp;

	/**
	 * リスト中で選択されている事を示す
	 */
	private boolean selected;

	/**
	 * 削除チェックボックスの入力値
	 */
	private boolean delflg;

	/**
	 * 削除チェックボックスの表示フラグ
	 */
	private boolean delDispFlg;

	/**
	 * 担当営業役名
	 */
	public String coTanYakuMei;

	/**
	 * 担当営業名
	 */
	private String coTaName;

	/**
	 * 契約区分名
	 */
	private String coKeiyakuKbnName;

	/**
	 * 業種名
	 */
	private String coGyousyuName;

	/**
	 * 郵便番号
	 */
	private String coPostNo;

	/**
	 * 都道府県+市区町村+その他住所
	 */
	private String coAddress;

	/**
	 * 電話番号(表示用)
	 */
	private String coTel;

	/**
	 * 担当者名
	 */
	private String coTanName;

	/**
	 * 担当者電話番号(表示用)
	 */
	private String coTanTel;

	/**
	 * 担当者携帯電話番号(表示用)
	 */
	private String coTanMTel;

	/**
	 * 決裁者電話番号(表示用)
	 */
	private String coKetTel;

	/**
	 * 決裁者携帯電話番号(表示用)
	 */
	private String coKetMTel;

	/**
	 * 担当者性別
	 */
	private String coTanSex;

	/**
	 * 決裁者性別
	 */
	private String coKetSex;

	/**
	 * インポート処理ステータス名称
	 */
	private String kokyakuImportStatusName;
	/**
	 * インポート処理結果ファイルの内容
	 */
	private String kokyakuImportResult;
	/**
	 * エクスポート処理ステータス名称
	 */
	private String kokyakuExportStatusName;
	/**
	 * エクスポート処理結果ファイルの内容
	 */
	private String kokyakuExportResult;
	/**
	 * エクスポートファイルの有無
	 */
	private boolean kokyakuExportExist;
	/**
	 * 顧客データインポート日付
	 */
	private String inportDatetimeStr;
	/**
	 * 顧客データエクスポート日付
	 */
	private String exportDatetimeStr;

	/**
	 * 最終ログイン日時
	 */
	private Timestamp loginDate;

	/**
	 * POS管理（会社単位）の会社コード
	 */
	private Integer psmcCompanyCd;

	/**
	 * 新商品金額適用年月日
	 */
	private Timestamp applyNewPriceDate;

	/**
	 * 新商品金額適用済フラグ
	 */
	private boolean applyNewPriceFlag;

	/**
	 * 新商品金額適用年月日設定フラグ
	 */
	private boolean applyNewPriceDateSetFlag;

	
	//interview sheet export export status
	private String isaExportStatus;
	
	private Integer isaExportAllcnt;

	private Integer isaExportCnt;

	private Integer isaExportErrcnt;

	private Integer isaExPercent;

	private Timestamp isaExportDatetime;
	
	//beauty diagnosis export status
	private String kfbdExportStatus;
	
	private Integer kfbdExportAllcnt;

	private Integer kfbdExportCnt;

	private Integer kfbdExportErrcnt;

	private Integer kfbdExPercent;

	private Timestamp kfbdExportDatetime;
	
	//accounting details sales status
	private String salesExportStatus;
	
	private Integer salesExportAllcnt;

	private Integer salesExportCnt;

	private Integer salesExportErrcnt;

	private Integer salesExPercent;

	private Timestamp salesExportDatetime;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * クローン
	 */
	public CompanyDto clone() {

		CompanyDto cloneDto = new CompanyDto();

		cloneDto.companyCd = this.companyCd;
		cloneDto.coSyaMei = this.coSyaMei;
		cloneDto.coFurigana = this.coFurigana;
		cloneDto.coKashira = this.coKashira;
		cloneDto.coPostNo1 = this.coPostNo1;
		cloneDto.coPostNo2 = this.coPostNo2;
		cloneDto.coAddCd = this.coAddCd;
		cloneDto.coAddress1 = this.coAddress1;
		cloneDto.coAddress2 = this.coAddress2;
		cloneDto.coAddress3 = this.coAddress3;
		cloneDto.coGyousyuCd = this.coGyousyuCd;
		cloneDto.coMailAddress = this.coMailAddress;
		cloneDto.coTel1 = this.coTel1;
		cloneDto.coTel2 = this.coTel2;
		cloneDto.coTel3 = this.coTel3;
		cloneDto.coFax1 = this.coFax1;
		cloneDto.coFax2 = this.coFax2;
		cloneDto.coFax3 = this.coFax3;
		cloneDto.coTanTel1 = this.coTanTel1;
		cloneDto.coTanTel2 = this.coTanTel2;
		cloneDto.coTanTel3 = this.coTanTel3;
		cloneDto.coTanMTel1 = this.coTanMTel1;
		cloneDto.coTanMTel2 = this.coTanMTel2;
		cloneDto.coTanMTel3 = this.coTanMTel3;
		cloneDto.coTanAge = this.coTanAge;
		cloneDto.coTanSexCd = this.coTanSexCd;
		cloneDto.coTanYaku = this.coTanYaku;
		cloneDto.coTanRegDate = this.coTanRegDate;
		cloneDto.coKetName = this.coKetName;
		cloneDto.coKetMail = this.coKetMail;
		cloneDto.coKetTel1 = this.coKetTel1;
		cloneDto.coKetTel2 = this.coKetTel2;
		cloneDto.coKetTel3 = this.coKetTel3;
		cloneDto.coKetMTel1 = this.coKetMTel1;
		cloneDto.coKetMTel2 = this.coKetMTel2;
		cloneDto.coKetMTel3 = this.coKetMTel3;
		cloneDto.coKetAge = this.coKetAge;
		cloneDto.coKetSexCd = this.coKetSexCd;
		cloneDto.coKetYaku = this.coKetYaku;
		cloneDto.coKetBikou = this.coKetBikou;
		cloneDto.coKetRegDate = this.coKetRegDate;
		cloneDto.coBikou = this.coBikou;
		cloneDto.coAppAccunt = this.coAppAccunt;
		cloneDto.coMailBoxSize = this.coMailBoxSize;
		cloneDto.coMailAppCnt = this.coMailAppCnt;
		//cloneDto.coMailFolderCnt = this.coMailFolderCnt;
		cloneDto.coAppGroup = this.coAppGroup;
		cloneDto.coMgKounyuCnt = this.coMgKounyuCnt;
		cloneDto.coMgTotalSendcnt = this.coMgTotalSendcnt;
		cloneDto.coKokyakuRecordCnt = this.coKokyakuRecordCnt;
		cloneDto.coTaEigyoCd = this.coTaEigyoCd;
		cloneDto.coKeiyakuKbn = this.coKeiyakuKbn;
		cloneDto.exportStatus = this.exportStatus;
		cloneDto.exportAllcnt = this.exportAllcnt;
		cloneDto.exportCnt = this.exportCnt;
		cloneDto.exportErrcnt = this.exportErrcnt;
		cloneDto.exPercent = this.exPercent;
		cloneDto.exportDatetime = this.exportDatetime;
		
		cloneDto.isaExportStatus = this.isaExportStatus;
		cloneDto.isaExportAllcnt = this.isaExportAllcnt;
		cloneDto.isaExportCnt = this.isaExportCnt;
		cloneDto.isaExportErrcnt = this.isaExportErrcnt;
		cloneDto.isaExPercent = this.isaExPercent;
		cloneDto.isaExportDatetime = this.isaExportDatetime;
		
		cloneDto.kfbdExportStatus = this.kfbdExportStatus;
		cloneDto.kfbdExportAllcnt = this.kfbdExportAllcnt;
		cloneDto.kfbdExportCnt = this.kfbdExportCnt;
		cloneDto.kfbdExportErrcnt = this.kfbdExportErrcnt;
		cloneDto.kfbdExPercent = this.kfbdExPercent;
		cloneDto.kfbdExportDatetime = this.kfbdExportDatetime;
		
		cloneDto.inportStatus = this.inportStatus;
		cloneDto.inportAllcnt = this.inportAllcnt;
		cloneDto.inportCnt = this.inportCnt;
		cloneDto.inportErrcnt = this.inportErrcnt;
		cloneDto.inPercent = this.inPercent;
		cloneDto.inportDatetime = this.inportDatetime;
		cloneDto.importFile = this.importFile;
		cloneDto.coPassvalidPeriodKbn = this.coPassvalidPeriodKbn;
		cloneDto.coPassvalidDays = this.coPassvalidDays;
		cloneDto.regUser = this.regUser;
		cloneDto.regDate = this.regDate;
		cloneDto.updUser = this.updUser;
		cloneDto.timestamp = this.timestamp;
		cloneDto.coAddressCut = this.coAddressCut;
		cloneDto.coCutSyaMeiDsp = this.coCutSyaMeiDsp;
		cloneDto.coCutAddDsp = this.coCutAddDsp;
		cloneDto.coTelDsp = this.coTelDsp;
		cloneDto.coCutTaNameDsp = this.coCutTaNameDsp;
		cloneDto.selected = this.selected;
		cloneDto.delflg = this.delflg;
		cloneDto.delDispFlg = this.delDispFlg;
		cloneDto.coTanYakuMei = this.coTanYakuMei;
		cloneDto.coTaName = this.coTaName;
		cloneDto.coKeiyakuKbnName = this.coKeiyakuKbnName;
		cloneDto.coGyousyuName = this.coGyousyuName;
		cloneDto.coPostNo = this.coPostNo;
		cloneDto.coAddress = this.coAddress;
		cloneDto.coTel = this.coTel;
		cloneDto.coTanName = this.coTanName;
		cloneDto.coTanTel = this.coTanTel;
		cloneDto.coTanMTel = this.coTanMTel;
		cloneDto.coKetTel = this.coKetTel;
		cloneDto.coKetMTel = this.coKetMTel;
		cloneDto.coTanSex = this.coTanSex;
		cloneDto.coKetSex = this.coKetSex;
		cloneDto.coLoginUrl = this.coLoginUrl;

		return cloneDto;

	}



	/**
	 * キー情報設定
	 */
	public void setPkey(Integer companyCd){

		this.companyCd = companyCd;
	}

	/**
	 * システム設定
	 */
	public void setSysInfo(String regUser, Timestamp regDate, String updUser, Timestamp timestamp){

		//登録者
		if(null != regUser){
			this.regUser = regUser;
		}
		//登録日付
		if(null != regDate){
			this.regDate = regDate;
		}
		//更新者
		if(null != updUser){
			this.updUser = updUser;
		}
		//更新日付
		if(null != timestamp){
			this.timestamp = timestamp;
		}
	}

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return coSyaMei
	 */
	@Column("co_sya_mei")
	public String getCoSyaMei() {
		return coSyaMei;
	}

	/**
	 * @param coSyaMei 設定する coSyaMei
	 */
	public void setCoSyaMei(String coSyaMei) {
		this.coSyaMei = coSyaMei;
	}

	/**
	 * @return coFurigana
	 */
	@Column("co_furigana")
	public String getCoFurigana() {
		return coFurigana;
	}

	/**
	 * @param coFurigana 設定する coFurigana
	 */
	public void setCoFurigana(String coFurigana) {
		this.coFurigana = coFurigana;
	}

	/**
	 * @return coKashira
	 */
	@Column("co_kashira")
	public String getCoKashira() {
		return coKashira;
	}

	/**
	 * @param coKashira 設定する coKashira
	 */
	public void setCoKashira(String coKashira) {
		this.coKashira = coKashira;
	}

	public String getCoPostNo1() {
		return coPostNo1;
	}

	public void setCoPostNo1(String coPostNo1) {
		this.coPostNo1 = coPostNo1;
	}

	public String getCoPostNo2() {
		return coPostNo2;
	}

	public void setCoPostNo2(String coPostNo2) {
		this.coPostNo2 = coPostNo2;
	}

	/**
	 * @return coAddCd
	 */
	@Column("co_add_cd")
	public String getCoAddCd() {
		return coAddCd;
	}

	/**
	 * @param coAddCd 設定する coAddCd
	 */
	public void setCoAddCd(String coAddCd) {
		this.coAddCd = coAddCd;
	}

	/**
	 * @return coAddress1
	 */
	@Column("co_address1")
	public String getCoAddress1() {
		return coAddress1;
	}

	/**
	 * @param coAddress1 設定する coAddress1
	 */
	public void setCoAddress1(String coAddress1) {
		this.coAddress1 = coAddress1;
	}

	/**
	 * @return coAddress2
	 */
	@Column("co_address2")
	public String getCoAddress2() {
		return coAddress2;
	}

	/**
	 * @param coAddress2 設定する coAddress2
	 */
	public void setCoAddress2(String coAddress2) {
		this.coAddress2 = coAddress2;
	}

	/**
	 * @return coGyousyuCd
	 */
	@Column("co_gyousyu_cd")
	public String getCoGyousyuCd() {
		return coGyousyuCd;
	}

	/**
	 * @param coGyousyuCd 設定する coGyousyuCd
	 */
	public void setCoGyousyuCd(String coGyousyuCd) {
		this.coGyousyuCd = coGyousyuCd;
	}

	/**
	 * @return coMailAddress
	 */
	@Column("co_mail_address")
	public String getCoMailAddress() {
		return coMailAddress;
	}

	/**
	 * @param coMailAddress 設定する coMailAddress
	 */
	public void setCoMailAddress(String coMailAddress) {
		this.coMailAddress = coMailAddress;
	}

	/**
	 * @return coTanTel
	 */
	@Column("co_tan_tel")
	public String getCoTanTel() {
		return coTanTel;
	}

	/**
	 * @param coTanTel 設定する coTanTel
	 */
	public void setCoTanTel(String coTanTel) {
		this.coTanTel = coTanTel;
	}

	/**
	 * @return coTanMTel
	 */
	@Column("co_tan_m_tel")
	public String getCoTanMTel() {
		return coTanMTel;
	}

	/**
	 * @param coTanMTel 設定する coTanMTel
	 */
	public void setCoTanMTel(String coTanMTel) {
		this.coTanMTel = coTanMTel;
	}

	/**
	 * @return coTanAge
	 */
	@Column("co_tan_age")
	public Integer getCoTanAge() {
		return coTanAge;
	}

	/**
	 * @param coTanAge 設定する coTanAge
	 */
	public void setCoTanAge(Integer coTanAge) {
		this.coTanAge = coTanAge;
	}

	/**
	 * @return coTanSexCd
	 */
	@Column("co_tan_sex_cd")
	public String getCoTanSexCd() {
		return coTanSexCd;
	}

	/**
	 * @param coTanSexCd 設定する coTanSexCd
	 */
	public void setCoTanSexCd(String coTanSexCd) {
		this.coTanSexCd = coTanSexCd;
	}

	/**
	 * @return coTanYaku
	 */
	@Column("co_tan_yaku")
	public String getCoTanYaku() {
		return coTanYaku;
	}

	/**
	 * @param coTanYaku 設定する coTanYaku
	 */
	public void setCoTanYaku(String coTanYaku) {
		this.coTanYaku = coTanYaku;
	}

	/**
	 * @return coTanRegDate
	 */
	@Column("co_tan_reg_date")
	public Date getCoTanRegDate() {
		return coTanRegDate;
	}

	/**
	 * @param coTanRegDate 設定する coTanRegDate
	 */
	public void setCoTanRegDate(Date coTanRegDate) {
		this.coTanRegDate = coTanRegDate;
	}

	/**
	 * @return coKetName
	 */
	@Column("co_ket_name")
	public String getCoKetName() {
		return coKetName;
	}

	/**
	 * @param coKetName 設定する coKetName
	 */
	public void setCoKetName(String coKetName) {
		this.coKetName = coKetName;
	}

	/**
	 * @return coKetMail
	 */
	@Column("co_ket_mail")
	public String getCoKetMail() {
		return coKetMail;
	}

	/**
	 * @param coKetMail 設定する coKetMail
	 */
	public void setCoKetMail(String coKetMail) {
		this.coKetMail = coKetMail;
	}


	public String getCoKetMTel1() {
		return coKetMTel1;
	}

	public void setCoKetMTel1(String coKetMTel1) {
		this.coKetMTel1 = coKetMTel1;
	}

	public String getCoKetMTel2() {
		return coKetMTel2;
	}

	public void setCoKetMTel2(String coKetMTel2) {
		this.coKetMTel2 = coKetMTel2;
	}

	public String getCoKetMTel3() {
		return coKetMTel3;
	}

	public void setCoKetMTel3(String coKetMTel3) {
		this.coKetMTel3 = coKetMTel3;
	}

	public String getCoKetTel1() {
		return coKetTel1;
	}

	public void setCoKetTel1(String coKetTel1) {
		this.coKetTel1 = coKetTel1;
	}

	public String getCoKetTel2() {
		return coKetTel2;
	}

	public void setCoKetTel2(String coKetTel2) {
		this.coKetTel2 = coKetTel2;
	}

	public String getCoKetTel3() {
		return coKetTel3;
	}

	public void setCoKetTel3(String coKetTel3) {
		this.coKetTel3 = coKetTel3;
	}

	/**
	 * @return coKetAge
	 */
	@Column("co_ket_age")
	public Integer getCoKetAge() {
		return coKetAge;
	}

	/**
	 * @param coKetAge 設定する coKetAge
	 */
	public void setCoKetAge(Integer coKetAge) {
		this.coKetAge = coKetAge;
	}

	/**
	 * @return coKetSexCd
	 */
	@Column("co_ket_sex_cd")
	public String getCoKetSexCd() {
		return coKetSexCd;
	}

	/**
	 * @param coKetSexCd 設定する coKetSexCd
	 */
	public void setCoKetSexCd(String coKetSexCd) {
		this.coKetSexCd = coKetSexCd;
	}

	/**
	 * @return coKetYaku
	 */
	@Column("co_ket_yaku")
	public String getCoKetYaku() {
		return coKetYaku;
	}

	/**
	 * @param coKetYaku 設定する coKetYaku
	 */
	public void setCoKetYaku(String coKetYaku) {
		this.coKetYaku = coKetYaku;
	}

	/**
	 * @return coKetBikou
	 */
	@Column("co_ket_bikou")
	public String getCoKetBikou() {
		return coKetBikou;
	}

	/**
	 * @param coKetBikou 設定する coKetBikou
	 */
	public void setCoKetBikou(String coKetBikou) {
		this.coKetBikou = coKetBikou;
	}

	/**
	 * @return coKetRegDate
	 */
	@Column("co_ket_reg_date")
	public Date getCoKetRegDate() {
		return coKetRegDate;
	}

	/**
	 * @param coKetRegDate 設定する coKetRegDate
	 */
	public void setCoKetRegDate(Date coKetRegDate) {
		this.coKetRegDate = coKetRegDate;
	}

	/**
	 * @return coBikou
	 */
	@Column("co_bikou")
	public String getCoBikou() {
		return coBikou;
	}

	/**
	 * @param coBikou 設定する coBikou
	 */
	public void setCoBikou(String coBikou) {
		this.coBikou = coBikou;
	}

	public Integer getCoAppAccunt() {
		return coAppAccunt;
	}

	public void setCoAppAccunt(Integer coAppAccunt) {
		this.coAppAccunt = coAppAccunt;
	}

	/**
	 * @return coKeiyakuKbn
	 */
	@Column("co_keiyaku_kbn")
	public String getCoKeiyakuKbn() {
		return coKeiyakuKbn;
	}

	/**
	 * @param coKeiyakuKbn 設定する coKeiyakuKbn
	 */
	public void setCoKeiyakuKbn(String coKeiyakuKbn) {
		this.coKeiyakuKbn = coKeiyakuKbn;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate 設定する regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser 設定する updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return coTel
	 */
	@Column("co_tel")
	public String getCoTel() {
		return coTel;
	}

	/**
	 * @param coTel 設定する coTel
	 */
	public void setCoTel(String coTel) {
		this.coTel = coTel;
	}

	/**
	 * @return selected
	 */
	public boolean isSelected() {
		return selected;
	}

	/**
	 * @param selected 設定する selected
	 */
	public void setSelected(boolean selected) {
		this.selected = selected;
	}

	/**
	 * @return coTaName
	 */
	public String getCoTaName() {
		return coTaName;
	}

	/**
	 * @param coTaName 設定する coTaName
	 */
	public void setCoTaName(String coTaName) {
		this.coTaName = coTaName;
	}

	/**
	 * @return coAddress
	 */
	public String getCoAddress() {
		return coAddress;
	}

	/**
	 * @param coAddress 設定する coAddress
	 */
	public void setCoAddress(String coAddress) {
		this.coAddress = coAddress;
	}

	public boolean isDelflg() {
		return delflg;
	}

	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	public String getCoTanYakuMei() {
		return coTanYakuMei;
	}

	public void setCoTanYakuMei(String coTanYakuMei) {
		this.coTanYakuMei = coTanYakuMei;
	}

	public String getCoTel1() {
		return coTel1;
	}

	public void setCoTel1(String coTel1) {
		this.coTel1 = coTel1;
	}

	public String getCoTel2() {
		return coTel2;
	}

	public void setCoTel2(String coTel2) {
		this.coTel2 = coTel2;
	}

	public String getCoTel3() {
		return coTel3;
	}

	public void setCoTel3(String coTel3) {
		this.coTel3 = coTel3;
	}

	public String getCoTanMTel1() {
		return coTanMTel1;
	}

	public void setCoTanMTel1(String coTanMTel1) {
		this.coTanMTel1 = coTanMTel1;
	}

	public String getCoTanMTel2() {
		return coTanMTel2;
	}

	public void setCoTanMTel2(String coTanMTel2) {
		this.coTanMTel2 = coTanMTel2;
	}

	public String getCoTanMTel3() {
		return coTanMTel3;
	}

	public void setCoTanMTel3(String coTanMTel3) {
		this.coTanMTel3 = coTanMTel3;
	}

	public String getCoTanTel1() {
		return coTanTel1;
	}

	public void setCoTanTel1(String coTanTel1) {
		this.coTanTel1 = coTanTel1;
	}

	public String getCoTanTel2() {
		return coTanTel2;
	}

	public void setCoTanTel2(String coTanTel2) {
		this.coTanTel2 = coTanTel2;
	}

	public String getCoTanTel3() {
		return coTanTel3;
	}

	public void setCoTanTel3(String coTanTel3) {
		this.coTanTel3 = coTanTel3;
	}

	@Column("co_mg_kounyu_cnt")
	public Integer getCoMgKounyuCnt() {
		return coMgKounyuCnt;
	}

	public void setCoMgKounyuCnt(Integer coMgKounyuCnt) {
		this.coMgKounyuCnt = coMgKounyuCnt;
	}

	@Column("co_mg_total_sendcnt")
	public Integer getCoMgTotalSendcnt() {
		return coMgTotalSendcnt;
	}

	public void setCoMgTotalSendcnt(Integer coMgTotalSendcnt) {
		this.coMgTotalSendcnt = coMgTotalSendcnt;
	}

	public String getCoTaEigyoCd() {
		return coTaEigyoCd;
	}

	public void setCoTaEigyoCd(String coTaEigyoCd) {
		this.coTaEigyoCd = coTaEigyoCd;
	}

	public String getCoKeiyakuKbnName() {
		return coKeiyakuKbnName;
	}

	public void setCoKeiyakuKbnName(String coKeiyakuKbnName) {
		this.coKeiyakuKbnName = coKeiyakuKbnName;
	}

	public String getCoPostNo() {
		return coPostNo;
	}

	public void setCoPostNo(String coPostNo) {
		this.coPostNo = coPostNo;
	}

	public String getCoGyousyuName() {
		return coGyousyuName;
	}

	public void setCoGyousyuName(String coGyousyuName) {
		this.coGyousyuName = coGyousyuName;
	}

	public String getCoTanName() {
		return coTanName;
	}

	public void setCoTanName(String coTanName) {
		this.coTanName = coTanName;
	}

	public String getCoKetSex() {
		return coKetSex;
	}

	public void setCoKetSex(String coKetSex) {
		this.coKetSex = coKetSex;
	}

	public String getCoTanSex() {
		return coTanSex;
	}

	public void setCoTanSex(String coTanSex) {
		this.coTanSex = coTanSex;
	}

	/**
	 * @return coAppGroup
	 */
	public boolean isCoAppGroup() {
		return coAppGroup;
	}

	/**
	 * @param coAppGroup 設定する coAppGroup
	 */
	public void setCoAppGroup(boolean coAppGroup) {
		this.coAppGroup = coAppGroup;
	}

	/**
	 * @return coKokyakuRecordCnt
	 */
	public Integer getCoKokyakuRecordCnt() {
		return coKokyakuRecordCnt;
	}

	/**
	 * @param coKokyakuRecordCnt 設定する coKokyakuRecordCnt
	 */
	public void setCoKokyakuRecordCnt(Integer coKokyakuRecordCnt) {
		this.coKokyakuRecordCnt = coKokyakuRecordCnt;
	}

	/**
	 * @return coMailAppCnt
	 */
	public Integer getCoMailAppCnt() {
		return coMailAppCnt;
	}

	/**
	 * @param coMailAppCnt 設定する coMailAppCnt
	 */
	public void setCoMailAppCnt(Integer coMailAppCnt) {
		this.coMailAppCnt = coMailAppCnt;
	}

	/**
	 * @return coMailFolderCnt
	 */
	/*
	public Integer getCoMailFolderCnt() {
		return coMailFolderCnt;
	}
	*/

	/**
	 * @param coMailFolderCnt 設定する coMailFolderCnt
	 */
	/*
	public void setCoMailFolderCnt(Integer coMailFolderCnt) {
		this.coMailFolderCnt = coMailFolderCnt;
	}
	*/
	/**
	 * @param coMailBoxSize 設定する coMailBoxSize
	 */
	public void setCoMailBoxSize(Integer coMailBoxSize) {
		this.coMailBoxSize = coMailBoxSize;
	}

	/**
	 * @return coMailBoxSize
	 */
	public Integer getCoMailBoxSize() {
		return coMailBoxSize;
	}

	public String getCoKetMTel() {
		return coKetMTel;
	}

	public void setCoKetMTel(String coKetMTel) {
		this.coKetMTel = coKetMTel;
	}

	public String getCoKetTel() {
		return coKetTel;
	}

	public void setCoKetTel(String coKetTel) {
		this.coKetTel = coKetTel;
	}

	public boolean isDelDispFlg() {
		return delDispFlg;
	}

	public void setDelDispFlg(boolean delDispFlg) {
		this.delDispFlg = delDispFlg;
	}

	public String getCoAddress3() {
		return coAddress3;
	}

	public void setCoAddress3(String coAddress3) {
		this.coAddress3 = coAddress3;
	}

	/**
	 * @return coFax1
	 */
	public String getCoFax1() {
		return coFax1;
	}

	/**
	 * @param coFax1 設定する coFax1
	 */
	public void setCoFax1(String coFax1) {
		this.coFax1 = coFax1;
	}

	/**
	 * @return coFax2
	 */
	public String getCoFax2() {
		return coFax2;
	}

	/**
	 * @param coFax2 設定する coFax2
	 */
	public void setCoFax2(String coFax2) {
		this.coFax2 = coFax2;
	}

	/**
	 * @return coFax3
	 */
	public String getCoFax3() {
		return coFax3;
	}

	/**
	 * @param coFax3 設定する coFax3
	 */
	public void setCoFax3(String coFax3) {
		this.coFax3 = coFax3;
	}

	/**
	 * @return exportStatus
	 */
	@Column("export_status")
	public String getExportStatus() {
		return exportStatus;
	}
	
	
	/**
	 * @return coAddressCut
	 */
	public String getCoAddressCut() {
		return coAddressCut;
	}

	/**
	 * @param exportStatus 設定する exportStatus
	 */
	public void setExportStatus(String exportStatus) {
		this.exportStatus = exportStatus;
	}

	/**
	 * @return inportStatus
	 */
	@Column("inport_status")
	public String getInportStatus() {
		return inportStatus;
	}

	/**
	 * @param inportStatus 設定する inportStatus
	 */
	public void setInportStatus(String inportStatus) {
		this.inportStatus = inportStatus;
	}

	/**
	 * @return exportDatetime
	 */
	@Column("export_datetime")
	public Timestamp getExportDatetime() {
		return exportDatetime;
	}

	/**
	 * @param exportDatetime 設定する exportDatetime
	 */
	public void setExportDatetime(Timestamp exportDatetime) {
		this.exportDatetime = exportDatetime;
	}

	/**
	 * @return inportDatetime
	 */
	@Column("inport_datetime")
	public Timestamp getInportDatetime() {
		return inportDatetime;
	}

	/**
	 * @param inportDatetime 設定する inportDatetime
	 */
	public void setInportDatetime(Timestamp inportDatetime) {
		this.inportDatetime = inportDatetime;
	}

	/**
	 * @return exPercent
	 */
	@Column("ex_percent")
	public Integer getExPercent() {
		return exPercent;
	}

	/**
	 * @param exPercent 設定する exPercent
	 */
	public void setExPercent(Integer exPercent) {
		this.exPercent = exPercent;
	}

	/**
	 * @return exportAllcnt
	 */
	@Column("export_allcnt")
	public Integer getExportAllcnt() {
		return exportAllcnt;
	}

	/**
	 * @param exportAllcnt 設定する exportAllcnt
	 */
	public void setExportAllcnt(Integer exportAllcnt) {
		this.exportAllcnt = exportAllcnt;
	}

	/**
	 * @return exportCnt
	 */
	@Column("export_cnt")
	public Integer getExportCnt() {
		return exportCnt;
	}

	/**
	 * @param exportCnt 設定する exportCnt
	 */
	public void setExportCnt(Integer exportCnt) {
		this.exportCnt = exportCnt;
	}

	/**
	 * @return exportErrcnt
	 */
	@Column("export_errcnt")
	public Integer getExportErrcnt() {
		return exportErrcnt;
	}

	/**
	 * @param exportErrcnt 設定する exportErrcnt
	 */
	public void setExportErrcnt(Integer exportErrcnt) {
		this.exportErrcnt = exportErrcnt;
	}

	/**
	 * @return inPercent
	 */
	@Column("in_percent")
	public Integer getInPercent() {
		return inPercent;
	}

	/**
	 * @param inPercent 設定する inPercent
	 */
	public void setInPercent(Integer inPercent) {
		this.inPercent = inPercent;
	}

	/**
	 * @return inportAllcnt
	 */
	@Column("inport_allcnt")
	public Integer getInportAllcnt() {
		return inportAllcnt;
	}

	/**
	 * @param inportAllcnt 設定する inportAllcnt
	 */
	public void setInportAllcnt(Integer inportAllcnt) {
		this.inportAllcnt = inportAllcnt;
	}

	/**
	 * @return inportCnt
	 */
	@Column("inport_cnt")
	public Integer getInportCnt() {
		return inportCnt;
	}

	/**
	 * @param inportCnt 設定する inportCnt
	 */
	public void setInportCnt(Integer inportCnt) {
		this.inportCnt = inportCnt;
	}

	/**
	 * @return inportErrcnt
	 */
	@Column("inport_errcnt")
	public Integer getInportErrcnt() {
		return inportErrcnt;
	}

	/**
	 * @param inportErrcnt 設定する inportErrcnt
	 */
	public void setInportErrcnt(Integer inportErrcnt) {
		this.inportErrcnt = inportErrcnt;
	}


	/**
	 * @param coAddressCut 設定する coAddressCut
	 */
	public void setCoAddressCut(String coAddressCut) {
		this.coAddressCut = coAddressCut;
	}

	/**
	 * @return importFile
	 */
	@Column("import_file")
	public String getImportFile() {
		return importFile;
	}

	/**
	 * @param importFile 設定する importFile
	 */
	public void setImportFile(String importFile) {
		this.importFile = importFile;
	}

	@Column("co_passvalid_days")
	public String getCoPassvalidDays() {
		return coPassvalidDays;
	}

	public void setCoPassvalidDays(String coPassvalidDays) {
		this.coPassvalidDays = coPassvalidDays;
	}

	@Column("co_passvalid_period_kbn")
	public String getCoPassvalidPeriodKbn() {
		return coPassvalidPeriodKbn;
	}

	public void setCoPassvalidPeriodKbn(String coPassvalidPeriodKbn) {
		this.coPassvalidPeriodKbn = coPassvalidPeriodKbn;
	}

	public String getCoCutAddDsp() {
		return coCutAddDsp;
	}

	public void setCoCutAddDsp(String coCutAddDsp) {
		this.coCutAddDsp = coCutAddDsp;
	}

	public String getCoCutSyaMeiDsp() {
		return coCutSyaMeiDsp;
	}

	public void setCoCutSyaMeiDsp(String coCutSyaMeiDsp) {
		this.coCutSyaMeiDsp = coCutSyaMeiDsp;
	}

	public String getCoCutTaNameDsp() {
		return coCutTaNameDsp;
	}

	public void setCoCutTaNameDsp(String coCutTaNameDsp) {
		this.coCutTaNameDsp = coCutTaNameDsp;
	}

	public String getCoTelDsp() {
		return coTelDsp;
	}

	public void setCoTelDsp(String coTelDsp) {
		this.coTelDsp = coTelDsp;
	}

	/**
	 * @return coMailBoxUsedSize
	 */
	@Column("co_mail_box_used_size")
	public BigDecimal getCoMailBoxUsedSize() {
		return coMailBoxUsedSize;
	}

	/**
	 * @param coMailBoxUsedSize 設定する coMailBoxUsedSize
	 */
	public void setCoMailBoxUsedSize(BigDecimal coMailBoxUsedSize) {
		this.coMailBoxUsedSize = coMailBoxUsedSize;
	}

	/**
	 * @return coMgKounyuCntUse
	 */
	@Column("co_mg_kounyu_cnt_use")
	public Integer getCoMgKounyuCntUse() {
		return coMgKounyuCntUse;
	}

	/**
	 * @param coMgKounyuCntUse 設定する coMgKounyuCntUse
	 */
	public void setCoMgKounyuCntUse(Integer coMgKounyuCntUse) {
		this.coMgKounyuCntUse = coMgKounyuCntUse;
	}

	@Column("co_login_url")
	public String getCoLoginUrl() {
		return coLoginUrl;
	}

	public void setCoLoginUrl(String coLoginUrl) {
		this.coLoginUrl = coLoginUrl;
	}

	/**
	 * @return kokyakuExportExist
	 */
	public boolean isKokyakuExportExist() {
		return kokyakuExportExist;
	}

	/**
	 * @param kokyakuExportExist 設定する kokyakuExportExist
	 */
	public void setKokyakuExportExist(boolean kokyakuExportExist) {
		this.kokyakuExportExist = kokyakuExportExist;
	}

	/**
	 * @return kokyakuExportResult
	 */
	public String getKokyakuExportResult() {
		return kokyakuExportResult;
	}

	/**
	 * @param kokyakuExportResult 設定する kokyakuExportResult
	 */
	public void setKokyakuExportResult(String kokyakuExportResult) {
		this.kokyakuExportResult = kokyakuExportResult;
	}

	/**
	 * @return kokyakuExportStatusName
	 */
	public String getKokyakuExportStatusName() {
		return kokyakuExportStatusName;
	}

	/**
	 * @param kokyakuExportStatusName 設定する kokyakuExportStatusName
	 */
	public void setKokyakuExportStatusName(String kokyakuExportStatusName) {
		this.kokyakuExportStatusName = kokyakuExportStatusName;
	}

	/**
	 * @return kokyakuImportResult
	 */
	public String getKokyakuImportResult() {
		return kokyakuImportResult;
	}

	/**
	 * @param kokyakuImportResult 設定する kokyakuImportResult
	 */
	public void setKokyakuImportResult(String kokyakuImportResult) {
		this.kokyakuImportResult = kokyakuImportResult;
	}

	/**
	 * @return kokyakuImportStatusName
	 */
	public String getKokyakuImportStatusName() {
		return kokyakuImportStatusName;
	}

	/**
	 * @param kokyakuImportStatusName 設定する kokyakuImportStatusName
	 */
	public void setKokyakuImportStatusName(String kokyakuImportStatusName) {
		this.kokyakuImportStatusName = kokyakuImportStatusName;
	}

	/**
	 * @return exportDatetimeStr
	 */
	public String getExportDatetimeStr() {
		this.exportDatetimeStr = GrDate.timestampToStr( this.exportDatetime, "yyyy年MM月dd日 HH時mm分" );
		return this.exportDatetimeStr;
	}

	/**
	 * @param exportDatetimeStr 設定する exportDatetimeStr
	 */
	public void setExportDatetimeStr(String exportDatetimeStr) {
		this.exportDatetimeStr = exportDatetimeStr;
	}

	/**
	 * @return inportDatetimeStr
	 */
	public String getInportDatetimeStr() {
		this.inportDatetimeStr = GrDate.timestampToStr( this.inportDatetime, "yyyy年MM月dd日 HH時mm分" );
		return this.inportDatetimeStr;
	}

	/**
	 * @param inportDatetimeStr 設定する inportDatetimeStr
	 */
	public void setInportDatetimeStr(String inportDatetimeStr) {
		this.inportDatetimeStr = inportDatetimeStr;
	}

	/**
	 * @return coMgMonthlyAddCnt
	 */
	public Integer getCoMgMonthlyAddCnt() {
		return coMgMonthlyAddCnt;
	}

	/**
	 * @param coMgMonthlyAddCnt 設定する coMgMonthlyAddCnt
	 */
	public void setCoMgMonthlyAddCnt(Integer coMgMonthlyAddCnt) {
		this.coMgMonthlyAddCnt = coMgMonthlyAddCnt;
	}

	/**
	 * @return coPosTermCnt
	 */
	public Integer getCoPosTermCnt() {
		return coPosTermCnt;
	}

	/**
	 * @param coPosTermCnt 設定する coPosTermCnt
	 */
	public void setCoPosTermCnt(Integer coPosTermCnt) {
		this.coPosTermCnt = coPosTermCnt;
	}

	/**
	 * @return coTenpoCnt
	 */
	public Integer getCoTenpoCnt() {
		return coTenpoCnt;
	}

	/**
	 * @param coTenpoCnt 設定する coTenpoCnt
	 */
	public void setCoTenpoCnt(Integer coTenpoCnt) {
		this.coTenpoCnt = coTenpoCnt;
	}

	@Column("co_kaiin_sya_mei")
	public String getCoKaiinSyaMei() {
		return coKaiinSyaMei;
	}

	public void setCoKaiinSyaMei(String coKaiinSyaMei) {
		this.coKaiinSyaMei = coKaiinSyaMei;
	}

	/**
	 * @return coKokyakuFolderCnt
	 */
	@Column("co_kokyaku_folder_cnt")
	public Integer getCoKokyakuFolderCnt() {
		return coKokyakuFolderCnt;
	}

	/**
	 * @param coKokyakuFolderCnt 設定する coKokyakuFolderCnt
	 */
	public void setCoKokyakuFolderCnt(Integer coKokyakuFolderCnt) {
		this.coKokyakuFolderCnt = coKokyakuFolderCnt;
	}

	/**
	 * @return coKokyakuFolderName
	 */
	@Column("co_kokyaku_folder_name")
	public String getCoKokyakuFolderName() {
		return coKokyakuFolderName;
	}

	/**
	 * @param coKokyakuFolderName 設定する coKokyakuFolderName
	 */
	public void setCoKokyakuFolderName(String coKokyakuFolderName) {
		this.coKokyakuFolderName = coKokyakuFolderName;
	}

	/**
	 * @return loginDate
	 */
	public Timestamp getLoginDate() {
		return loginDate;
	}

	/**
	 * @param loginDate セットする loginDate
	 */
	public void setLoginDate(Timestamp loginDate) {
		this.loginDate = loginDate;
	}

	/**
	 * @return coPosKbn
	 */
	@Column("co_pos_kbn")
	public String getCoPosKbn() {
		return coPosKbn;
	}

	/**
	 * @param coPosKbn セットする coPosKbn
	 */
	public void setCoPosKbn(String coPosKbn) {
		this.coPosKbn = coPosKbn;
	}

	/**
	 * @return coLogoImage
	 */
	@Column("co_logo_image")
	public String getCoLogoImage() {
		return coLogoImage;
	}

	/**
	 * @param coLogoImage セットする coLogoImage
	 */
	public void setCoLogoImage(String coLogoImage) {
		this.coLogoImage = coLogoImage;
	}



	/**
	 * @param psmcCompanyCd セットする psmcCompanyCd
	 */
	public void setPsmcCompanyCd(Integer psmcCompanyCd) {
		this.psmcCompanyCd = psmcCompanyCd;
	}



	/**
	 * @return psmcCompanyCd
	 */
	public Integer getPsmcCompanyCd() {
		return psmcCompanyCd;
	}



	/**
	 * @param applyNewPriceDate セットする applyNewPriceDate
	 */
	public void setApplyNewPriceDate(Timestamp applyNewPriceDate) {
		this.applyNewPriceDate = applyNewPriceDate;
	}



	/**
	 * @return applyNewPriceDate
	 */
	public Timestamp getApplyNewPriceDate() {
		return applyNewPriceDate;
	}



	/**
	 * @param applyNewPriceFlag セットする applyNewPriceFlag
	 */
	public void setApplyNewPriceFlag(boolean applyNewPriceFlag) {
		this.applyNewPriceFlag = applyNewPriceFlag;
	}



	/**
	 * @return applyNewPriceFlag
	 */
	public boolean isApplyNewPriceFlag() {
		return applyNewPriceFlag;
	}



	/**
	 * @param applyNewPriceDateSetFlag セットする applyNewPriceDateSetFlag
	 */
	public void setApplyNewPriceDateSetFlag(boolean applyNewPriceDateSetFlag) {
		this.applyNewPriceDateSetFlag = applyNewPriceDateSetFlag;
	}



	/**
	 * @return applyNewPriceDateSetFlag
	 */
	public boolean isApplyNewPriceDateSetFlag() {
		return applyNewPriceDateSetFlag;
	}



	public String getOutsideRezeptCd() {
		return outsideRezeptCd;
	}



	public void setOutsideRezeptCd(String outsideRezeptCd) {
		this.outsideRezeptCd = outsideRezeptCd;
	}



	public String getOutsideRezeptLinkKey() {
		return outsideRezeptLinkKey;
	}



	public void setOutsideRezeptLinkKey(String outsideRezeptLinkKey) {
		this.outsideRezeptLinkKey = outsideRezeptLinkKey;
	}



	public boolean isOutsideOcrFlg() {
		return outsideOcrFlg;
	}



	public void setOutsideOcrFlg(boolean outsideOcrFlg) {
		this.outsideOcrFlg = outsideOcrFlg;
	}

	
	

	/**
	 * @return isaExportStatus
	 */
	@Column("isa_export_status")
	public String getIsaExportStatus() {
		return isaExportStatus;
	}
	
	public void setIsaExportStatus(String isaExportStatus) {
		this.isaExportStatus = isaExportStatus;
	}
	
	/**
	 * @return isaExportDatetime
	 */
	@Column("isa_export_datetime")
	public Timestamp getIsaExportDatetime() {
		return isaExportDatetime;
	}
	
	public void setIsaExportDatetime(Timestamp isaExportDatetime) {
		this.isaExportDatetime = isaExportDatetime;
	}
	
	/**
	 * @return isaExportAllcnt
	 */
	@Column("isa_export_allcnt")
	public Integer getIsaExportAllcnt() {
		return isaExportAllcnt;
	}
	
	public void setIsaExportAllcnt(Integer isaExportAllcnt) {
		this.isaExportAllcnt = isaExportAllcnt;
	}
	
	/**
	 * @return isaExportCnt
	 */
	@Column("isa_export_cnt")
	public Integer getIsaExportCnt() {
		return isaExportCnt;
	}
	
	public void setIsaExportCnt(Integer isaExportCnt) {
		this.isaExportCnt = isaExportCnt;
	}
	
	/**
	 * @return isaExportErrcnt
	 */
	@Column("isa_export_errcnt")
	public Integer getIsaExportErrcnt() {
		return isaExportErrcnt;
	}
	
	public void setIsaExportErrcnt(Integer isaExportErrcnt) {
		this.isaExportErrcnt = isaExportErrcnt;
	}
	
	/**
	 * @return isaExPercent
	 */
	@Column("isa_ex_percent")
	public Integer getIsaExPercent() {
		return isaExPercent;
	}
	
	public void setIsaExPercent(Integer isaExPercent) {
		this.isaExPercent = isaExPercent;
	}
	
	/**
	 * @return kfbdExportDatetimeStr
	 */
	public String getIsaExportDatetimeStr() {
		this.exportDatetimeStr = GrDate.timestampToStr( this.isaExportDatetime, "yyyy年MM月dd日 HH時mm分" );
		return this.exportDatetimeStr;
	}

	
	/**
	 * @return kfbdExportStatus
	 */
	@Column("kfbd_export_status")
	public String getKfbdExportStatus() {
		return kfbdExportStatus;
	}
	
	public void setKfbdExportStatus(String kfbdExportStatus) {
		this.kfbdExportStatus = kfbdExportStatus;
	}
	
	/**
	 * @return kfbdExportDatetime
	 */
	@Column("kfbd_export_datetime")
	public Timestamp getKfbdExportDatetime() {
		return kfbdExportDatetime;
	}
	
	public void setKfbdExportDatetime(Timestamp kfbdExportDatetime) {
		this.kfbdExportDatetime = kfbdExportDatetime;
	}
	
	/**
	 * @return kfbdExportAllcnt
	 */
	@Column("kfbd_export_allcnt")
	public Integer getKfbdExportAllcnt() {
		return kfbdExportAllcnt;
	}
	
	public void setKfbdExportAllcnt(Integer kfbdExportAllcnt) {
		this.kfbdExportAllcnt = kfbdExportAllcnt;
	}
	
	/**
	 * @return kfbdExportCnt
	 */
	@Column("kfbd_export_cnt")
	public Integer getKfbdExportCnt() {
		return kfbdExportCnt;
	}
	
	public void setKfbdExportCnt(Integer kfbdExportCnt) {
		this.kfbdExportCnt = kfbdExportCnt;
	}
	
	/**
	 * @return kfbdExportErrcnt
	 */
	@Column("kfbd_export_errcnt")
	public Integer getKfbdExportErrcnt() {
		return kfbdExportErrcnt;
	}
	
	public void setKfbdExportErrcnt(Integer kfbdExportErrcnt) {
		this.kfbdExportErrcnt = kfbdExportErrcnt;
	}
	
	/**
	 * @return kfbdExPercent
	 */
	@Column("kfbd_ex_percent")
	public Integer getKfbdExPercent() {
		return kfbdExPercent;
	}
	
	public void setKfbdExPercent(Integer kfbdExPercent) {
		this.kfbdExPercent = kfbdExPercent;
	}
	
	/**
	 * @return kfbdExportDatetimeStr
	 */
	public String getKfbdExportDatetimeStr() {
		this.exportDatetimeStr = GrDate.timestampToStr( this.kfbdExportDatetime, "yyyy年MM月dd日 HH時mm分" );
		return this.exportDatetimeStr;
	}
	
	
	/**
	 * @return salesExportStatus
	 */
	@Column("s_export_status")
	public String getSalesExportStatus() {
		return salesExportStatus;
	}
	
	public void setSalesExportStatus(String salesExportStatus) {
		this.salesExportStatus = salesExportStatus;
	}
	
	/**
	 * @return salesExportDatetime
	 */
	@Column("s_export_datetime")
	public Timestamp getSalesExportDatetime() {
		return salesExportDatetime;
	}
	
	public void setSalesExportDatetime(Timestamp salesExportDatetime) {
		this.salesExportDatetime = salesExportDatetime;
	}
	
	/**
	 * @return salesExportAllcnt
	 */
	@Column("s_export_allcnt")
	public Integer getSalesExportAllcnt() {
		return salesExportAllcnt;
	}
	
	public void setSalesExportAllcnt(Integer salesExportAllcnt) {
		this.salesExportAllcnt = salesExportAllcnt;
	}
	
	/**
	 * @return salesExportCnt
	 */
	@Column("s_export_cnt")
	public Integer getSalesExportCnt() {
		return salesExportCnt;
	}
	
	public void setSalesExportCnt(Integer salesExportCnt) {
		this.salesExportCnt = salesExportCnt;
	}
	
	/**
	 * @return salesExportErrcnt
	 */
	@Column("s_export_errcnt")
	public Integer getSalesExportErrcnt() {
		return salesExportErrcnt;
	}
	
	public void setSalesExportErrcnt(Integer salesExportErrcnt) {
		this.salesExportErrcnt = salesExportErrcnt;
	}
	
	/**
	 * @return salesExPercent
	 */
	@Column("s_ex_percent")
	public Integer getSalesExPercent() {
		return salesExPercent;
	}
	
	public void setSalesExPercent(Integer salesExPercent) {
		this.salesExPercent = salesExPercent;
	}
	
	/**
	 * @return salesExportDatetimeStr
	 */
	public String getSalesExportDatetimeStr() {
		this.exportDatetimeStr = GrDate.timestampToStr( this.salesExportDatetime, "yyyy年MM月dd日 HH時mm分" );
		return this.exportDatetimeStr;
	}
	
	


}
