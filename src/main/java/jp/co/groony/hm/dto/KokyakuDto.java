/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 顧客マスタ dto
 * @author Administrator
 */
@Bean(table="kokyaku")
public class KokyakuDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5618982880402075886L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;


	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 顧客区分（元は顧客グループでした）
	 */
	private String kyaKbn;

	/**
	 * 当社担当コード(販売促進の利用者）
	 */
	private String kyaTantouCd;

	/**
	 * 顧客名
	 */
	private String kyaName;

	/**
	 * 2010/07/20 ikemoto 企業でのグループ会社名表示用
	 */
	private String kyaNameGrp;

	/**
	 * 顧客名（姓）
	 */
	private String kyaNameSei;

	/**
	 * 顧客名（名）
	 */
	private String kyaNameMei;

	/**
	 * フリガナ
	 */
	private String kyaFurigana;

	/**
	 * 頭文字
	 */
	private String kyaKashira;

	/**
	 * 敬称
	 */
	private String kyaKeisyo;

	/**
	 * 性別
	 */
	private String kyaSex;

	/**
	 * 血液型
	 */
	private String kyaBType;

	/**
	 * 郵便番号１
	 */
	private String kyaPostNo1;

	/**
	 * 郵便番号２
	 */
	private String kyaPostNo2;

	/**
	 * 都道府県コード
	 */
	private String kyaAddCd;

	/**
	 * 住所１
	 */
	private String kyaAddress1;

	/**
	 * 住所２
	 */
	private String kyaAddress2;

	/**
	 * 住所３
	 */
	private String kyaAddress3;

	/**
	 *
	 */
	private String kyaNendai;

	/**
	 * 誕生日（設立日）
	 */
	private Date kyaBirthday;

	/**
	 * 電話番号（市外局番）
	 */
	private String kyaTel1;

	/**
	 * 携帯電話番号（1～3桁）
	 */
	private String kyaMTel1;

	/**
	 * FAX番号１
	 */
	private String kyaFax1;

	/**
	 * FAX番号２
	 */
	private String kyaFax2;

	/**
	 * FAX番号３
	 */
	private String kyaFax3;

	/**
	 * ホームページURL
	 */
	private String kyaHpUrl;

	/**
	 * メールアドレス
	 */
	private String kyaMailAddress;

	/**
	 *
	 */
	private Integer kyaMailGrpCd;

	/**
	 * 会員番号
	 */
	private String kyaKaiinNo;

	/**
	 * 職業コード
	 */
	private String kyaSyokugyoCd;

	/**
	 * 勤務先名
	 */
	private String kyaKinmuSakiMei;

	/**
	 * 部署
	 */
	private String kyaBsyo;

	/**
	 * 役職
	 */
	private String kyaYakusyoku;

	/**
	 * 勤務先郵便番号1
	 */
	private String kyaKinmuSakiPost1;

	/**
	 * 勤務先郵便番号2
	 */
	private String kyaKinmuSakiPost2;

	/**
	 * 勤務先都道府県コード
	 */
	private String kyaKinmuSakiAddCd;

	/**
	 * 勤務先住所１
	 */
	private String kyaKinmuSakiAdd1;

	/**
	 * 勤務先住所２
	 */
	private String kyaKinmuSakiAdd2;

	/**
	 * 勤務先住所３
	 */
	private String kyaKinmuSakiAdd3;

	/**
	 * 勤務先電話番号１
	 */
	private String kyaKinmuSakiTel1;

	/**
	 * 勤務先電話番号２
	 */
	private String kyaKinmuSakiTel2;

	/**
	 * 勤務先電話番号３
	 */
	private String kyaKinmuSakiTel3;

	/**
	 * 備考
	 */
	private String kyaBikou;

	/**
	 * 業種コード
	 */
	private String kyaGyosyuCd;

	/**
	 * 連名１
	 */
	private String kyaRenmei1Sei;

	/**
	 *
	 */
	private String kyaRenmei1Mei;

	/**
	 * 連名２
	 */
	private String kyaRenmei2Sei;

	/**
	 *
	 */
	private String kyaRenmei2Mei;

	/**
	 * 連名３
	 */
	private String kyaRenmei3Sei;

	/**
	 *
	 */
	private String kyaRenmei3Mei;

	/**
	 * 連名４
	 */
	private String kyaRenmei4Sei;

	/**
	 *
	 */
	private String kyaRenmei4Mei;

	/**
	 * 担当者名
	 */
	private String kyaTanName;

	/**
	 * 担当者メールアドレス
	 */
	private String kyaTanMail;

	/**
	 * 担当者電話番号１
	 */
	private String kyaTanTel1;

	/**
	 * 担当者電話番号２
	 */
	private String kyaTanTel2;

	/**
	 * 担当者電話番号３
	 */
	private String kyaTanTel3;

	/**
	 * 担当者携帯電話番号１
	 */
	private String kyaTanMTel1;

	/**
	 * 担当者携帯電話番号２
	 */
	private String kyaTanMTel2;

	/**
	 * 担当者携帯電話番号３
	 */
	private String kyaTanMTel3;

	/**
	 * 担当者年齢
	 */
	private Integer kyaTanAge;

	/**
	 * 担当者性別
	 */
	private String kyaTanSex;

	/**
	 * 担当者部署名
	 */
	private String kyaTanBsyo;

	/**
	 * 担当者部課名
	 */
	private String kyaTanBuka;

	/**
	 * 担当者役職
	 */
	private String kyaTanYaku;

	/**
	 * 担当者備考
	 */
	private String kyaTanBikou;

	/**
	 * 担当者登録日付
	 */
	private Date kyaTanRegDate;

	/**
	 * 決裁者名
	 */
	private String kyaKetName;

	/**
	 * 決裁者メールアドレス
	 */
	private String kyaKetMail;

	/**
	 * 決裁者電話番号１
	 */
	private String kyaKetTel1;

	/**
	 * 決裁者電話番号２
	 */
	private String kyaKetTel2;

	/**
	 * 決裁者電話番号３
	 */
	private String kyaKetTel3;

	/**
	 * 決裁者携帯電話番号１
	 */
	private String kyaKetMTel1;

	/**
	 * 決裁者携帯電話番号２
	 */
	private String kyaKetMTel2;

	/**
	 * 決裁者携帯電話番号３
	 */
	private String kyaKetMTel3;

	/**
	 * 決裁者年齢
	 */
	private Integer kyaKetAge;

	/**
	 * 決裁者性別
	 */
	private String kyaKetSex;

	/**
	 * 決裁者部署名
	 */
	private String kyaKetBsyo;

	/**
	 * 決裁者部課名
	 */
	private String kyaKetBuka;

	/**
	 * 決裁者役職
	 */
	private String kyaKetYaku;

	/**
	 * 決裁者備考
	 */
	private String kyaKetBikou;

	/**
	 * 決裁者登録日付
	 */
	private Date kyaKetRegDate;

	/**
	 * 代表者名
	 */
	private String kyaDaiName;

	/**
	 * 代表者メールアドレス
	 */
	private String kyaDaiMail;

	/**
	 * 代表者電話番号１
	 */
	private String kyaDaiTel1;

	/**
	 * 代表者電話番号２
	 */
	private String kyaDaiTel2;

	/**
	 * 代表者電話番号３
	 */
	private String kyaDaiTel3;

	/**
	 * 代表者携帯電話番号1
	 */
	private String kyaDaiMTel1;

	/**
	 * 代表者携帯電話番号２
	 */
	private String kyaDaiMTel2;

	/**
	 * 代表者携帯電話番号３
	 */
	private String kyaDaiMTel3;

	/**
	 * 代表者年齢
	 */
	private Integer kyaDaiAge;

	/**
	 * 代表者性別
	 */
	private String kyaDaiSex;

	/**
	 * 代表者役職
	 */
	private String kyaDaiYaku;

	/**
	 * 代表者備考
	 */
	private String kyaDaiBikou;

	/**
	 * 代表者登録日付
	 */
	private Date kyaDaiRegDate;

	/**
	 * 資本金
	 */
	private String kyaShohon;

	/**
	 * 従業員数
	 */
	private String kyaEmp;

	/**
	 * 年商
	 */
	private String kyaNensyou;

	/**
	 * 最終購入日
	 */
	private Timestamp kyaLastPurchaseDate;

	/**
	 * メルマガ購読フラグ
	 */
	private boolean mgFlg;

	/**
	 * アフターフォローメール購読フラグ
	 */
	private boolean afmailFlg = true;

	/**
	 * ニュースレター購読フラグ
	 */
	private boolean nlmailFlg = true;

	/**
	 * LMアプリプッシュ通知対象フラグ
	 */
	private boolean lmappPushFlg;

	/**
	 * アンケート対象フラグ
	 */
	private boolean enqFlg;

	/**
	 * アドレス区分
	 */
	private String makKbn;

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
	 * 電話番号（市内局番）
	 */
	private String kyaTel2;

	/**
	 * 電話番号（加入者番号）
	 */
	private String kyaTel3;

	/**
	 * 携帯電話番号（4～7桁）
	 */
	private String kyaMTel2;

	/**
	 * 携帯電話番号（8～11桁）
	 */
	private String kyaMTel3;

	/**
	 * DM配信フラグ(Default=trueのためtrueで初期化する。)
	 */
	private boolean kyaDmFlg = true;

	/**
	 * 初回来店動機
	 */
	private String kyaDouki;

	/**
	 * 初回来店動機(表示用)
	 */
	private String kyaDoukiDisp;

	/**
	 * 初回来店動機登録日
	 */
	private Timestamp kyaDoukiDate;

	/**
	 * 累計売上高
	 */
	private Integer total;

	/**
	 * 累計来店回数
	 */
	private Integer kviVisitCount;

	/**
	 *
	 */
	private boolean kyaYakusyokuDmFlg;

	/**
	 *
	 */
	private String dmAddressKbn;

	/**
	 *
	 */
	private boolean kyaKinmuSakiDmFlg;

	/**
	 *
	 */
	private boolean kyaBsyoDmFlg;

	/**
	 * 累計ポイント
	 */
	private Integer kyaPoint;

	/**
	 * 来店回数
	 */
	private Integer kyaVisitCount;

	/**
	 * 来店周期
	 */
	private Integer kyaVisitAvg;

	/**
	 * 顧客インポート履歴検索キー
	 */
	private String kirSearchKey;

	/**
	 * メール配信エラー回数
	 */
	private Integer kyaMailSendErrorCount;

	/**
	 * 客のパスワード
	 */
	private String kyaPass;

	/**
	 * 顧客データ格納ディレクトリ名
	 */
	private String kyaStorageFolderName;

	/**
	 * マイ店舗（オフィスコード）
	 */
	private Integer kyaMyTenpo;

	/**
	 * 会員ページ初回ログインフラグ
	 */
	private boolean kyaKaiinFirstLoginFlg;

	/**
	 * 通知検索で選択された項目値
	 */
	private String kgkiNoticeItemValue;

	/**
	 * 登録元サービス（0:以外、1:ライブメンバーPCサイト）
	 */
	private String regKbn;

	/**
	 * カルテ
	 */
	private String kyaKarte;

	/**
	 * 公開会員番号
	 */
	private String kyaPublicKaiinNo;

	/**
	 * 年代による仮の生年月日
	 */
	private Date kyaTempBirthday;

	/**
	 * 登録顧客店舗
	 */
	private Integer kyaRegOfficeCd;

	/**
	 * 簡易登録ユーザフラグ
	 */
	private boolean kyaSimpleRegFlg;

	/**
	 * レセコン連携用顧客コード
	 */
	private String kyaPrimaryKokyakuCd;

	/**
	 * LM登録日付
	 */
	private Timestamp lmRegistDate;

	/**
	 * LMアプリ使用可能フラグ
	 */
	private Boolean lmAppUseFlag;

	/**
	 * ダミー顧客フラグ
	 */
	private boolean kyaDummyFlag;

	/**
	 * 診察券番号
	 */
	private String patientRegistrationCardNumber;

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/

	/**
	 * 顧客名null排除（表示用）
	 */
	private String kyaNameDsp;
	/**
	 * 顧客名（表示用）
	 */
	private String kyaCutNameDsp;
	/**
	 * 郵便番号（表示用）
	 */
	private String kyaPostNo;
	/**
	 * 都道府県（表示用）
	 */
	private String kyaAddDsp;
	/**
	 * 住所（表示用）
	 */
	private String kyaAddressDsp;
	/**
	 * 文字カットした住所（表示用）
	 */
	private String kyaCutAddressDsp;
	/**
	 * 文字カットした住所（表示用）
	 * ※郵便番号なし
	 */
	private String kyaCutAddressDsp2;
	/**
	 * 住所表示フラグ
	 */
	private boolean kyaAddressDspFlg;
	/**
	 * 文字カットしたメルアド（表示用）
	 */
	private String kyaCutMailAddressDsp;
	/**
	 * 勤務先郵便番号（表示用）
	 */
	private String kyaKinmuSakiPostDsp;
	/**
	 * 勤務先都道府県（表示用）
	 */
	private String kyakinmuSakiAddCdDsp;
	/**
	 * 勤務先住所（表示用）
	 */
	private String kyaKinmuSakiAddDsp;
	/**
	 * 文字カットした勤務先住所（表示用）
	 */
	private String kyaCutKinmuSakiAddDsp;
	/**
	 * 勤務先電話番号（表示用）
	 */
	private String kyaKinmuSakiTelDsp;
	/**
	 * 電話番号（表示用）
	 */
	private String kyaTelDsp;
	/**
	 * 電話番号表示フラグ
	 */
	private boolean kyaTelDspFlg;
	/**
	 * 携帯電話番号（表示用）
	 */
	private String kyaMTelDsp;
	/**
	 * FAX番号（表示用）
	 */
	private String kyaFaxDsp;
	/**
	 * 当社担当名（表示用）
	 */
	private String haUserName;
	/**
	 * 文字カットした担当者（表示用）
	 */
	private String kyaCutHaUserNameDsp;
	/**
	 * 性別（表示用）
	 */
	private String kyaSexDsp;
	/**
	 * 血液型（表示用）
	 */
	private String kyaBtypeDsp;
	/**
	 * 職業（表示用）
	 */
	private String kyaSyokugyoDsp;
	/**
	 * 業種（表示用）
	 */
	private String kyaGyosyuDsp;
	/**
	 * アドレス区分名（表示用）
	 */
	private String makKbnDsp;
	/**
	 * メールグループ名（表示用）
	 */
	private String mailGrpMaiDsp;
	/**
	 * 担当者電話番号（表示用）
	 */
	private String kyaTanTelDsp;
	/**
	 * 担当者携帯電話番号（表示用）
	 */
	private String kyaTanMTelDsp;
	/**
	 * 担当者性別（表示用）
	 */
	private String kyaTanSexDsp;
	/**
	 * 決裁者電話番号（表示用）
	 */
	private String kyaKetTelDsp;
	/**
	 * 決裁者携帯電話番号（表示用）
	 */
	private String kyaKetMTelDsp;
	/**
	 * 決裁者性別（表示用）
	 */
	private String kyaKetSexDsp;
	/**
	 * 代表者電話番号（表示用）
	 */
	private String kyaDaiTelDsp;
	/**
	 * 代表者携帯電話番号（表示用）
	 */
	private String kyaDaiMTelDsp;
	/**
	 * 代表者性別（表示用）
	 */
	private String kyaDaiSexDsp;
	/**
	 * 年代（表示用）
	 */
	private String kyaNendaiDsp;
	/**
	 * 削除チェックボックスの入力値
	 */
	private boolean delflg;

	/**
	 * 個人・企業判断フラグ
	 * false:個人　true:企業
	 */
	private boolean kigyouFlg;

	/**
	 * 顧客区分(表示用)
	 */
	private String kyaKbnDsp;
	/**
	 * アンケート送信ステータス名称（表示用）
	 */
	private String kyaSecSendStatusName;

	/**
	 * 顧客情報インポート時のエラーを示すフラグ
	 */
	private boolean importError;

	/**
	 * 個人フラグ 個人：true　個人以外(企業)：false
	 */
	private boolean kojinFlg;

	/**
	 * 企業宛名
	 * 0:担当者、1:代表者
	 */
	private String kigyoAtenaKbn;

	/**
	 *
	 * @author shimajiri
	 */
	private String kyaAddName;

	/**
	 * 所属店舗
	 */
	private String kokyakuOfficeStr;

	//------一括登録項目------
	/**
	 * 顧客グループ登録許可フラグ
	 */
	private boolean selectFlg;

	/**
	 * 顧客選択で追加された
	 */
	private boolean addFlg;

	/**
	 * メルマガ読者登録日付
	 */
	private Timestamp mgRegDate;

	/**
	 * 予約メール事前通知日数（0は通知しない）
	 */
	private Integer kyaReservationMaildays;

	/**
	 * 選択フラグ
	 */
	private boolean kyaCheck;

	/**
	 * 初回来店日
	 */
	private Date firstDate;

	/**
	 * 顧客年齢
	 */
	private Integer kyaAge;

	/**
	 * 顧客グループ項目日付通知に一致
	 */
	private boolean noticeEveryFlg;

	/**
	 * groonyレセコン連携用 生年月日文字列
	 * yyyy-mm-ddでフォーマット
	 */
	private String kyaBirthdayStr;

	/**
	 * 会員ランク名
	 */
	private String memberRankName;


	/**
	 * 他社レセコン連携
	 * 連携キー
	 */
	private String rezeptLinkKey;

/*----------------------------------------------*/
/* 制御項目等									*/
/*----------------------------------------------*/

	/**
	 * 会社コード
	 *
	 * 顧客luceneインデックス作成予定データ
	 */
	private Integer klidCompanyCd;

	/**
	 * 顧客コード
	 *
	 * 顧客luceneインデックス作成予定データ
	 */
	private Integer klidKokyakuCd;

	/**
	 * インデックス更新区分（1:登録、2:削除）
	 *
	 * 顧客luceneインデックス作成予定データ
	 */
	private String klidUpdKbn;

	/**
	 * 顧客格納ディレクトリ名
	 *
	 * 顧客luceneインデックス作成予定データ
	 */
	private String klidStorageFolderName;

	/**
	 * 選択順
	 */
	private Integer selectionOrder;

	/**
	 * 削除可否
	 * true の場合は削除可能
	 */
	private boolean deletable = true;

	//ビューティーラッシュ add 2020/12/21 start

	/*
	 * Course
	 */
	private String course;

	/**
	 * Charge staff
	 */
	private String chargeUserId;
	/**
	 * Spa staff
	 */
	private String spaUserId;

	/**
	 * referred customer
	 */
	private Integer shokaisyaCd;
	/**
	 * admission date
	 */
	private Date admissionDate;
	/**
	 * experience date
	 */
	private Date experienceDate;
	/**
	 * charge staff name
	 */
	private String chargeUserName;
	/**
	 * spa staff name
	 */
	private String spaUserName;
	/**
	 * referred customer name
	 */
	private String shokaisyaName;


	//ビューティーラッシュ add 2020/12/21 end

	//ビューティーラッシュ add 2021/02/08 start

	/**
	 *bloodType
	 */
	public String bloodType;

	/**
	 *selectedCourseTicket
	 */
	public boolean selectedCourseTicket;

	/**
	 *bloodtypeEtc
	 */

	private String bloodtypeEtc;
	/**
	 *contractCourseProductId
	 */

    private String contractCourseProductId;
    /**
     *facePhotoSaveDestination
     */
    private String facePhotoSaveDestination;


    //group office cds separated by '/' used in Hmma017E3DTask / Hmma017E1
    private String officeCds;

    //group office names separated by '/' used in Hmma017E3DTask / Hmma017E1
    private String officeNames;

    //group interview sheet answers JSON used in Hmma017E3DTask / Hmma017E1
    private String interviewAnswerJSON;

    //interview sheet answers last update date used in Hmma017E3DTask / Hmma017E1
    private String lastInputDateString;


	//ビューティーラッシュ add 2021/02/10 end
	/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * クローン
	 */
	public KokyakuDto clone() {

		KokyakuDto cloneDto = new KokyakuDto();

		cloneDto.kokyakuCd = this.kokyakuCd;
		cloneDto.companyCd = this.companyCd;
		cloneDto.kyaKbn = this.kyaKbn;
		cloneDto.kyaTantouCd = this.kyaTantouCd;
		cloneDto.kyaName = this.kyaName;
		cloneDto.kyaNameGrp = this.kyaNameGrp;
		cloneDto.kyaNameSei = this.kyaNameSei;
		cloneDto.kyaNameMei = this.kyaNameMei;
		cloneDto.kyaFurigana = this.kyaFurigana;
		cloneDto.kyaKeisyo = this.kyaKeisyo;
		cloneDto.kyaSex = this.kyaSex;
		cloneDto.kyaBType = this.kyaBType;
		cloneDto.kyaPostNo1 = this.kyaPostNo1;
		cloneDto.kyaPostNo2 = this.kyaPostNo2;
		cloneDto.kyaAddCd = this.kyaAddCd;
		cloneDto.kyaAddress1 = this.kyaAddress1;
		cloneDto.kyaAddress2 = this.kyaAddress2;
		cloneDto.kyaAddress3 = this.kyaAddress3;
		cloneDto.kyaNendai = this.kyaNendai;
		cloneDto.kyaBirthday = this.kyaBirthday;
		cloneDto.kyaTel1 = this.kyaTel1;
		cloneDto.kyaMTel1 = this.kyaMTel1;
		cloneDto.kyaFax1 = this.kyaFax1;
		cloneDto.kyaFax2 = this.kyaFax2;
		cloneDto.kyaFax3 = this.kyaFax3;
		cloneDto.kyaHpUrl = this.kyaHpUrl;
		cloneDto.kyaMailAddress = this.kyaMailAddress;
		cloneDto.kyaMailGrpCd = this.kyaMailGrpCd;
		cloneDto.kyaKaiinNo = this.kyaKaiinNo;
		cloneDto.kyaSyokugyoCd = this.kyaSyokugyoCd;
		cloneDto.kyaKinmuSakiMei = this.kyaKinmuSakiMei;
		cloneDto.kyaBsyo = this.kyaBsyo;
		cloneDto.kyaYakusyoku = this.kyaYakusyoku;
		cloneDto.kyaKinmuSakiPost1 = this.kyaKinmuSakiPost1;
		cloneDto.kyaKinmuSakiPost2 = this.kyaKinmuSakiPost2;
		cloneDto.kyaKinmuSakiAddCd = this.kyaKinmuSakiAddCd;
		cloneDto.kyakinmuSakiAddCdDsp = this.kyakinmuSakiAddCdDsp;
		cloneDto.kyaKinmuSakiAdd1 = this.kyaKinmuSakiAdd1;
		cloneDto.kyaKinmuSakiAdd2 = this.kyaKinmuSakiAdd2;
		cloneDto.kyaKinmuSakiAdd3 = this.kyaKinmuSakiAdd3;
		cloneDto.kyaKinmuSakiTel1 = this.kyaKinmuSakiTel1;
		cloneDto.kyaKinmuSakiTel2 = this.kyaKinmuSakiTel2;
		cloneDto.kyaKinmuSakiTel3 = this.kyaKinmuSakiTel3;
		cloneDto.kyaBikou = this.kyaBikou;
		cloneDto.kyaGyosyuCd = this.kyaGyosyuCd;
		cloneDto.kyaRenmei1Sei = this.kyaRenmei1Sei;
		cloneDto.kyaRenmei1Mei = this.kyaRenmei1Mei;
		cloneDto.kyaRenmei2Sei = this.kyaRenmei2Sei;
		cloneDto.kyaRenmei2Mei = this.kyaRenmei2Mei;
		cloneDto.kyaRenmei3Sei = this.kyaRenmei3Sei;
		cloneDto.kyaRenmei3Mei = this.kyaRenmei3Mei;
		cloneDto.kyaRenmei4Sei = this.kyaRenmei4Sei;
		cloneDto.kyaRenmei4Mei = this.kyaRenmei4Mei;
		cloneDto.kyaTanName = this.kyaTanName;
		cloneDto.kyaTanMail = this.kyaTanMail;
		cloneDto.kyaTanTel1 = this.kyaTanTel1;
		cloneDto.kyaTanTel2 = this.kyaTanTel2;
		cloneDto.kyaTanTel3 = this.kyaTanTel3;
		cloneDto.kyaTanMTel1 = this.kyaTanMTel1;
		cloneDto.kyaTanMTel2 = this.kyaTanMTel2;
		cloneDto.kyaTanMTel3 = this.kyaTanMTel3;
		cloneDto.kyaTanAge = this.kyaTanAge;
		cloneDto.kyaTanSex = this.kyaTanSex;
		cloneDto.kyaTanBsyo = this.kyaTanBsyo;
		cloneDto.kyaTanBuka = this.kyaTanBuka;
		cloneDto.kyaTanYaku = this.kyaTanYaku;
		cloneDto.kyaTanBikou = this.kyaTanBikou;
		cloneDto.kyaTanRegDate = this.kyaTanRegDate;
		cloneDto.kyaKetName = this.kyaKetName;
		cloneDto.kyaKetMail = this.kyaKetMail;
		cloneDto.kyaKetTel1 = this.kyaKetTel1;
		cloneDto.kyaKetTel2 = this.kyaKetTel2;
		cloneDto.kyaKetTel3 = this.kyaKetTel3;
		cloneDto.kyaKetMTel1 = this.kyaKetMTel1;
		cloneDto.kyaKetMTel2 = this.kyaKetMTel2;
		cloneDto.kyaKetMTel3 = this.kyaKetMTel3;
		cloneDto.kyaKetAge = this.kyaKetAge;
		cloneDto.kyaKetSex = this.kyaKetSex;
		cloneDto.kyaKetBsyo = this.kyaKetBsyo;
		cloneDto.kyaKetBuka = this.kyaKetBuka;
		cloneDto.kyaKetYaku = this.kyaKetYaku;
		cloneDto.kyaKetBikou = this.kyaKetBikou;
		cloneDto.kyaKetRegDate = this.kyaKetRegDate;
		cloneDto.kyaDaiName = this.kyaDaiName;
		cloneDto.kyaDaiMail = this.kyaDaiMail;
		cloneDto.kyaDaiTel1 = this.kyaDaiTel1;
		cloneDto.kyaDaiTel2 = this.kyaDaiTel2;
		cloneDto.kyaDaiTel3 = this.kyaDaiTel3;
		cloneDto.kyaDaiMTel1 = this.kyaDaiMTel1;
		cloneDto.kyaDaiMTel2 = this.kyaDaiMTel2;
		cloneDto.kyaDaiMTel3 = this.kyaDaiMTel3;
		cloneDto.kyaDaiAge = this.kyaDaiAge;
		cloneDto.kyaDaiSex = this.kyaDaiSex;
		cloneDto.kyaDaiYaku = this.kyaDaiYaku;
		cloneDto.kyaDaiBikou = this.kyaDaiBikou;
		cloneDto.kyaDaiRegDate = this.kyaDaiRegDate;
		cloneDto.kyaShohon = this.kyaShohon;
		cloneDto.kyaEmp = this.kyaEmp;
		cloneDto.kyaNensyou = this.kyaNensyou;
		cloneDto.kyaLastPurchaseDate = this.kyaLastPurchaseDate;
		cloneDto.mgFlg = this.mgFlg;
		cloneDto.lmappPushFlg = this.lmappPushFlg;
		cloneDto.enqFlg = this.enqFlg;
		cloneDto.makKbn = this.makKbn;
		cloneDto.regUser = this.regUser;
		cloneDto.regDate = this.regDate;
		cloneDto.updUser = this.updUser;
		cloneDto.timestamp = this.timestamp;
		cloneDto.kyaTel2 = this.kyaTel2;
		cloneDto.kyaTel3 = this.kyaTel3;
		cloneDto.kyaMTel2 = this.kyaMTel2;
		cloneDto.kyaMTel3 = this.kyaMTel3;
		cloneDto.kyaPostNo = this.kyaPostNo;
		cloneDto.kyaNameDsp = this.kyaNameDsp;
		cloneDto.kyaCutNameDsp = this.kyaCutNameDsp;
		cloneDto.kyaAddDsp = this.kyaAddDsp;
		cloneDto.kyaAddressDsp = this.kyaAddressDsp;
		cloneDto.kyaCutAddressDsp = this.kyaCutAddressDsp;
		cloneDto.kyaCutAddressDsp2 = this.kyaCutAddressDsp2;
		cloneDto.kyaAddressDspFlg = this.kyaAddressDspFlg;
		cloneDto.kyaCutMailAddressDsp = this.kyaCutMailAddressDsp;
		cloneDto.kyaKinmuSakiPostDsp = this.kyaKinmuSakiPostDsp;
		cloneDto.kyaKinmuSakiAddDsp = this.kyaKinmuSakiAddDsp;
		cloneDto.kyaKinmuSakiTelDsp = this.kyaKinmuSakiTelDsp;
		cloneDto.kyaTelDsp = this.kyaTelDsp;
		cloneDto.kyaTelDspFlg = this.kyaTelDspFlg;
		cloneDto.kyaMTelDsp = this.kyaMTelDsp;
		cloneDto.kyaFaxDsp = this.kyaFaxDsp;
		cloneDto.haUserName = this.haUserName;
		cloneDto.kyaCutHaUserNameDsp = this.kyaCutHaUserNameDsp;
		cloneDto.kyaSexDsp = this.kyaSexDsp;
		cloneDto.kyaBtypeDsp = this.kyaBtypeDsp;
		cloneDto.kyaSyokugyoDsp = this.kyaSyokugyoDsp;
		cloneDto.kyaGyosyuDsp = this.kyaGyosyuDsp;
		cloneDto.makKbnDsp = this.makKbnDsp;
		cloneDto.mailGrpMaiDsp = this.mailGrpMaiDsp;
		cloneDto.kyaTanTelDsp = this.kyaTanTelDsp;
		cloneDto.kyaTanMTelDsp = this.kyaTanMTelDsp;
		cloneDto.kyaTanSexDsp = this.kyaTanSexDsp;
		cloneDto.kyaKetTelDsp = this.kyaKetTelDsp;
		cloneDto.kyaKetMTelDsp = this.kyaKetMTelDsp;
		cloneDto.kyaKetSexDsp = this.kyaKetSexDsp;
		cloneDto.kyaDaiTelDsp = this.kyaDaiTelDsp;
		cloneDto.kyaDaiMTelDsp = this.kyaDaiMTelDsp;
		cloneDto.kyaDaiSexDsp = this.kyaDaiSexDsp;
		cloneDto.kyaNendaiDsp = this.kyaNendaiDsp;
		cloneDto.delflg = this.delflg;
		cloneDto.kyaKbnDsp = this.kyaKbnDsp;
		cloneDto.kyaSecSendStatusName = this.kyaSecSendStatusName;
		cloneDto.kyaPoint = this.kyaPoint;
		cloneDto.kyaVisitCount = this.kyaVisitCount;
		cloneDto.kirSearchKey = this.kirSearchKey;
		cloneDto.kyaMailSendErrorCount = this.kyaMailSendErrorCount;
		cloneDto.kyaPass = this.kyaPass;
		cloneDto.kigyoAtenaKbn = this.kigyoAtenaKbn;
		cloneDto.kyaYakusyokuDmFlg = this.kyaYakusyokuDmFlg;
		cloneDto.kyaKinmuSakiDmFlg = this.kyaKinmuSakiDmFlg;
		cloneDto.kyaBsyoDmFlg = this.kyaBsyoDmFlg;

    	cloneDto.kyaNameDsp = this.kyaNameDsp;
    	cloneDto.kyaCutNameDsp = this.kyaCutNameDsp;
    	cloneDto.kyaPostNo = this.kyaPostNo;
    	cloneDto.kyaAddDsp = this.kyaAddDsp;
    	cloneDto.kyaAddressDsp = this.kyaAddressDsp;
    	cloneDto.kyaCutAddressDsp = this.kyaCutAddressDsp;
    	cloneDto.kyaAddressDspFlg = this.kyaAddressDspFlg;
    	cloneDto.kyaCutMailAddressDsp = this.kyaCutMailAddressDsp;
    	cloneDto.kyaKinmuSakiPostDsp = this.kyaKinmuSakiPostDsp;
    	cloneDto.kyakinmuSakiAddCdDsp = this.kyakinmuSakiAddCdDsp;
    	cloneDto.kyaKinmuSakiAddDsp = this.kyaKinmuSakiAddDsp;
    	cloneDto.kyaCutKinmuSakiAddDsp = this.kyaCutKinmuSakiAddDsp;
    	cloneDto.kyaKinmuSakiTelDsp = this.kyaKinmuSakiTelDsp;
    	cloneDto.kyaTelDsp = this.kyaTelDsp;
    	cloneDto.kyaTelDspFlg = this.kyaTelDspFlg;
    	cloneDto.kyaMTelDsp = this.kyaMTelDsp;
    	cloneDto.kyaFaxDsp = this.kyaFaxDsp;
    	cloneDto.haUserName = this.haUserName;
    	cloneDto.kyaCutHaUserNameDsp = this.kyaCutHaUserNameDsp;
    	cloneDto.kyaSexDsp = this.kyaSexDsp;
    	cloneDto.kyaBtypeDsp = this.kyaBtypeDsp;
    	cloneDto.kyaSyokugyoDsp = this.kyaSyokugyoDsp;
    	cloneDto.kyaGyosyuDsp = this.kyaGyosyuDsp;
    	cloneDto.makKbnDsp = this.makKbnDsp;
    	cloneDto.mailGrpMaiDsp = this.mailGrpMaiDsp;
    	cloneDto.kyaTanTelDsp = this.kyaTanTelDsp;
    	cloneDto.kyaTanMTelDsp = this.kyaTanMTelDsp;
    	cloneDto.kyaTanSexDsp = this.kyaTanSexDsp;
    	cloneDto.kyaKetTelDsp = this.kyaKetTelDsp;
    	cloneDto.kyaKetMTelDsp = this.kyaKetMTelDsp;
    	cloneDto.kyaKetSexDsp = this.kyaKetSexDsp;
    	cloneDto.kyaDaiTelDsp = this.kyaDaiTelDsp;
    	cloneDto.kyaDaiMTelDsp = this.kyaDaiMTelDsp;
    	cloneDto.kyaDaiSexDsp = this.kyaDaiSexDsp;
    	cloneDto.kyaNendaiDsp = this.kyaNendaiDsp;
    	cloneDto.delflg = this.delflg;
    	cloneDto.kigyouFlg = this.kigyouFlg;
    	cloneDto.kyaKbnDsp = this.kyaKbnDsp;
    	cloneDto.kyaSecSendStatusName = this.kyaSecSendStatusName;
    	cloneDto.importError = this.importError;
    	cloneDto.kojinFlg = this.kojinFlg;
    	cloneDto.kigyoAtenaKbn = this.kigyoAtenaKbn;
		cloneDto.kyaPass = this.kyaPass;
		cloneDto.kyaMyTenpo = this.kyaMyTenpo;
		cloneDto.kyaCheck = this.kyaCheck;
		cloneDto.firstDate = this.firstDate;
		cloneDto.kyaAge = this.kyaAge;
		cloneDto.kyaPublicKaiinNo = this.kyaPublicKaiinNo;
		cloneDto.kyaTempBirthday = this.kyaTempBirthday;
		cloneDto.setKyaRegOfficeCd(this.getKyaRegOfficeCd());
		cloneDto.kyaSimpleRegFlg = this.kyaSimpleRegFlg;
		cloneDto.kyaDmFlg = this.kyaDmFlg;
		cloneDto.kyaDouki = this.kyaDouki;
		cloneDto.kyaDoukiDisp = this.kyaDoukiDisp;
		cloneDto.kviVisitCount = this.kviVisitCount;
		cloneDto.total = this.total;

		cloneDto.kyaPrimaryKokyakuCd = this.kyaPrimaryKokyakuCd;

		cloneDto.selectionOrder = this.selectionOrder;

		cloneDto.deletable = this.deletable;

		cloneDto.kyaDummyFlag = this.kyaDummyFlag;
		cloneDto.patientRegistrationCardNumber = this.patientRegistrationCardNumber;

		cloneDto.afmailFlg = this.afmailFlg;
		cloneDto.nlmailFlg = this.nlmailFlg;

		return cloneDto;
	}

	/**
	 * メルマガ購読フォーム仮顧客情報からデータセット
	 */
	public void setDataFromMkk(final MgKariKokyakuDto mkkDto){

		this.setKyaKbn(HmConst.KYA_KBN_KOJIN);	//個人で固定
		this.setKyaMailAddress(mkkDto.getMkkMailAddress());
		if(null == this.companyCd) this.setCompanyCd(mkkDto.getCompanyCd());
		if(!GrStr.isBlank(mkkDto.getMkkMakKbn())) this.setMakKbn(mkkDto.getMkkMakKbn());
		if(!GrStr.isBlank(mkkDto.getMkkName())) this.setKyaName(mkkDto.getMkkName());
		if(!GrStr.isBlank(mkkDto.getMkkNameSei())) this.setKyaNameSei(mkkDto.getMkkNameSei());
		if(!GrStr.isBlank(mkkDto.getMkkNameMei())) this.setKyaNameMei(mkkDto.getMkkNameMei());
		/*
		if(null != mkkDto.getMkkTel1()) this.setKyaTel1(mkkDto.getMkkTel1());
		if(null != mkkDto.getMkkTel2()) this.setKyaTel2(mkkDto.getMkkTel2());
		if(null != mkkDto.getMkkTel3()) this.setKyaTel3(mkkDto.getMkkTel3());
		*/
		String buf = "";
		if(!GrStr.isBlank(mkkDto.getMkkTel1())) { buf = mkkDto.getMkkTel1(); }
		if(!GrStr.isBlank(mkkDto.getMkkTel2())) { buf += mkkDto.getMkkTel2(); }
		if(!GrStr.isBlank(mkkDto.getMkkTel3())) { buf += mkkDto.getMkkTel3(); }
		this.setKyaTel1(buf);
		/*
		if(null != mkkDto.getMkkMTel1()) this.setKyaMTel1(mkkDto.getMkkMTel1());
		if(null != mkkDto.getMkkMTel2()) this.setKyaMTel2(mkkDto.getMkkMTel2());
		if(null != mkkDto.getMkkMTel3()) this.setKyaMTel3(mkkDto.getMkkMTel3());
		*/
		buf = "";
		if(!GrStr.isBlank(mkkDto.getMkkMTel1())) { buf = mkkDto.getMkkMTel1(); }
		if(!GrStr.isBlank(mkkDto.getMkkMTel2())) { buf += mkkDto.getMkkMTel2(); }
		if(!GrStr.isBlank(mkkDto.getMkkMTel3())) { buf += mkkDto.getMkkMTel3(); }
		this.setKyaMTel1(buf);

		if(null != mkkDto.getMkkBirthday()) this.setKyaBirthday(mkkDto.getMkkBirthday());
		if(!GrStr.isBlank(mkkDto.getMkkSex())) this.setKyaSex(mkkDto.getMkkSex());
		if(!GrStr.isBlank(mkkDto.getMkkPostNo1())) {
			this.setKyaPostNo1(mkkDto.getMkkPostNo1());
		}
		if(!GrStr.isBlank(mkkDto.getMkkAddCd())) this.setKyaAddCd(mkkDto.getMkkAddCd());
		if(!GrStr.isBlank(mkkDto.getMkkAddress1())) this.setKyaAddress1(mkkDto.getMkkAddress1());
		if(!GrStr.isBlank(mkkDto.getMkkAddress2())) this.setKyaAddress2(mkkDto.getMkkAddress2());
		if(!GrStr.isBlank(mkkDto.getMkkAddress3())) this.setKyaAddress3(mkkDto.getMkkAddress3());
		if(!GrStr.isBlank(mkkDto.getMkkSyokugyoCd())) this.setKyaSyokugyoCd(mkkDto.getMkkSyokugyoCd());
		if(!GrStr.isBlank(mkkDto.getMkkBikou())) this.setKyaBikou(mkkDto.getMkkBikou());
		this.setMgFlg(true);	//メルマガフラグはtrueに設定
		this.setAfmailFlg(true);
		this.setNlmailFlg(true);
		this.setLmappPushFlg(false);  //LMアプリプッシュ通知対象フラグ
		if(null == this.kokyakuCd) this.setEnqFlg(true);	//新規登録時であればアンケート通知メールフラグもtrueに設定
		if(null == this.getRegUser()) this.setRegUser(HmConst.WEB_SYSTEM_USERID);
		if(null == this.getRegDate()) this.setRegDate(GrDate.getSysTimestamp());
		this.setUpdUser(HmConst.WEB_SYSTEM_USERID);
		if(null == this.getTimestamp()) this.setTimestamp(GrDate.getSysTimestamp());
	}


	/**
	 * キー情報設定
	 */
	public void setPkey(Integer kokyakuCd){

		this.kokyakuCd = kokyakuCd;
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
	 * @return kokyakuCd
	 */
	@Column("kokyaku_cd")
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd 設定する kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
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
	 * @return kyaKbn
	 */
	@Column("kya_kbn")
	public String getKyaKbn() {
		return kyaKbn;
	}

	/**
	 * @param kyaKbn 設定する kyaKbn
	 */
	public void setKyaKbn(String kyaKbn) {
		this.kyaKbn = kyaKbn;
	}

	/**
	 * @return kyaTantouCd
	 */
	@Column("kya_tantou_cd")
	public String getKyaTantouCd() {
		return kyaTantouCd;
	}

	/**
	 * @param kyaTantouCd 設定する kyaTantouCd
	 */
	public void setKyaTantouCd(String kyaTantouCd) {
		this.kyaTantouCd = kyaTantouCd;
	}

	/**
	 * @return kyaName
	 */
	@Column("kya_name")
	public String getKyaName() {
		return kyaName;
	}

	/**
	 * @param kyaName 設定する kyaName
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	/**
	 * @return kyaFurigana
	 */
	@Column("kya_furigana")
	public String getKyaFurigana() {
		return kyaFurigana;
	}

	/**
	 * @param kyaFurigana 設定する kyaFurigana
	 */
	public void setKyaFurigana(String kyaFurigana) {
		this.kyaFurigana = kyaFurigana;
	}

	/**
	 * @return kyaKeisyo
	 */
	@Column("kya_keisyo")
	public String getKyaKeisyo() {
		return kyaKeisyo;
	}

	/**
	 * @param kyaKeisyo 設定する kyaKeisyo
	 */
	public void setKyaKeisyo(String kyaKeisyo) {
		this.kyaKeisyo = kyaKeisyo;
	}

	/**
	 * @return kyaSex
	 */
	@Column("kya_sex")
	public String getKyaSex() {
		return kyaSex;
	}

	/**
	 * @param kyaSex 設定する kyaSex
	 */
	public void setKyaSex(String kyaSex) {
		this.kyaSex = kyaSex;
	}

	/**
	 * @return kyaBType
	 */
	@Column("kya_b_type")
	public String getKyaBType() {
		return kyaBType;
	}

	/**
	 * @param kyaBType 設定する kyaBType
	 */
	public void setKyaBType(String kyaBType) {
		this.kyaBType = kyaBType;
	}

	/**
	 * @return kyaPostNo1
	 */
	@Column("kya_post_no1")
	public String getKyaPostNo1() {
		return kyaPostNo1;
	}

	/**
	 * @param kyaPostNo1 設定する kyaPostNo1
	 */
	public void setKyaPostNo1(String kyaPostNo1) {
		this.kyaPostNo1 = kyaPostNo1;
	}

	/**
	 * @return kyaPostNo2
	 */
	@Column("kya_post_no2")
	public String getKyaPostNo2() {
		return kyaPostNo2;
	}

	/**
	 * @param kyaPostNo2 設定する kyaPostNo2
	 */
	public void setKyaPostNo2(String kyaPostNo2) {
		this.kyaPostNo2 = kyaPostNo2;
	}

	/**
	 * @return kyaAddCd
	 */
	@Column("kya_add_cd")
	public String getKyaAddCd() {
		return kyaAddCd;
	}

	/**
	 * @param kyaAddCd 設定する kyaAddCd
	 */
	public void setKyaAddCd(String kyaAddCd) {
		this.kyaAddCd = kyaAddCd;
	}

	/**
	 * @return kyaAddress1
	 */
	@Column("kya_address1")
	public String getKyaAddress1() {
		return kyaAddress1;
	}

	/**
	 * @param kyaAddress1 設定する kyaAddress1
	 */
	public void setKyaAddress1(String kyaAddress1) {
		this.kyaAddress1 = kyaAddress1;
	}

	/**
	 * @return kyaAddress2
	 */
	@Column("kya_address2")
	public String getKyaAddress2() {
		return kyaAddress2;
	}

	/**
	 * @param kyaAddress2 設定する kyaAddress2
	 */
	public void setKyaAddress2(String kyaAddress2) {
		this.kyaAddress2 = kyaAddress2;
	}

	/**
	 * @return kyaBirthday
	 */
	@Column("kya_birthday")
	public Date getKyaBirthday() {
		return kyaBirthday;
	}

	/**
	 * @param kyaBirthday 設定する kyaBirthday
	 */
	public void setKyaBirthday(Date kyaBirthday) {
		this.kyaBirthday = kyaBirthday;
	}

	/**
	 * @return kyaTel1
	 */
	@Column("kya_tel1")
	public String getKyaTel1() {
		return kyaTel1;
	}

	/**
	 * @param kyaTel1 設定する kyaTel1
	 */
	public void setKyaTel1(String kyaTel1) {
		this.kyaTel1 = kyaTel1;
	}

	/**
	 * @return kyaMTel1
	 */
	@Column("kya_m_tel1")
	public String getKyaMTel1() {
		return kyaMTel1;
	}

	/**
	 * @param kyaMTel1 設定する kyaMTel1
	 */
	public void setKyaMTel1(String kyaMTel1) {
		this.kyaMTel1 = kyaMTel1;
	}

	/**
	 * @return kyaFax1
	 */
	@Column("kya_fax1")
	public String getKyaFax1() {
		return kyaFax1;
	}

	/**
	 * @param kyaFax1 設定する kyaFax1
	 */
	public void setKyaFax1(String kyaFax1) {
		this.kyaFax1 = kyaFax1;
	}

	/**
	 * @return kyaFax2
	 */
	@Column("kya_fax2")
	public String getKyaFax2() {
		return kyaFax2;
	}

	/**
	 * @param kyaFax2 設定する kyaFax2
	 */
	public void setKyaFax2(String kyaFax2) {
		this.kyaFax2 = kyaFax2;
	}

	/**
	 * @return kyaFax3
	 */
	@Column("kya_fax3")
	public String getKyaFax3() {
		return kyaFax3;
	}

	/**
	 * @param kyaFax3 設定する kyaFax3
	 */
	public void setKyaFax3(String kyaFax3) {
		this.kyaFax3 = kyaFax3;
	}

	/**
	 * @return kyaHpUrl
	 */
	@Column("kya_hp_url")
	public String getKyaHpUrl() {
		return kyaHpUrl;
	}

	/**
	 * @param kyaHpUrl 設定する kyaHpUrl
	 */
	public void setKyaHpUrl(String kyaHpUrl) {
		this.kyaHpUrl = kyaHpUrl;
	}

	/**
	 * @return kyaMailAddress
	 */
	@Column("kya_mail_address")
	public String getKyaMailAddress() {
		return kyaMailAddress;
	}

	/**
	 * @param kyaMailAddress 設定する kyaMailAddress
	 */
	public void setKyaMailAddress(String kyaMailAddress) {
		this.kyaMailAddress = kyaMailAddress;
	}

	/**
	 * @return kyaKaiinNo
	 */
	@Column("kya_kaiin_no")
	public String getKyaKaiinNo() {
		return kyaKaiinNo;
	}

	/**
	 * @param kyaKaiinNo 設定する kyaKaiinNo
	 */
	public void setKyaKaiinNo(String kyaKaiinNo) {
		this.kyaKaiinNo = kyaKaiinNo;
	}

	/**
	 * @return kyaSyokugyoCd
	 */
	@Column("kya_syokugyo_cd")
	public String getKyaSyokugyoCd() {
		return kyaSyokugyoCd;
	}

	/**
	 * @param kyaSyokugyoCd 設定する kyaSyokugyoCd
	 */
	public void setKyaSyokugyoCd(String kyaSyokugyoCd) {
		this.kyaSyokugyoCd = kyaSyokugyoCd;
	}

	/**
	 * @return kyaKinmuSakiMei
	 */
	@Column("kya_kinmu_saki_mei")
	public String getKyaKinmuSakiMei() {
		return kyaKinmuSakiMei;
	}

	/**
	 * @param kyaKinmuSakiMei 設定する kyaKinmuSakiMei
	 */
	public void setKyaKinmuSakiMei(String kyaKinmuSakiMei) {
		this.kyaKinmuSakiMei = kyaKinmuSakiMei;
	}

	/**
	 * @return kyaBsyo
	 */
	@Column("kya_bsyo")
	public String getKyaBsyo() {
		return kyaBsyo;
	}

	/**
	 * @param kyaBsyo 設定する kyaBsyo
	 */
	public void setKyaBsyo(String kyaBsyo) {
		this.kyaBsyo = kyaBsyo;
	}

	/**
	 * @return kyaYakusyoku
	 */
	@Column("kya_yakusyoku")
	public String getKyaYakusyoku() {
		return kyaYakusyoku;
	}

	/**
	 * @param kyaYakusyoku 設定する kyaYakusyoku
	 */
	public void setKyaYakusyoku(String kyaYakusyoku) {
		this.kyaYakusyoku = kyaYakusyoku;
	}
	@Column("kya_kinmu_saki_add_cd")
	public String getKyaKinmuSakiAddCd() {
		return kyaKinmuSakiAddCd;
	}

	public void setKyaKinmuSakiAddCd(String kyaKinmuSakiAddCd) {
		this.kyaKinmuSakiAddCd = kyaKinmuSakiAddCd;
	}
	@Column("kya_kinmu_saki_post1")
	public String getKyaKinmuSakiPost1() {
		return kyaKinmuSakiPost1;
	}

	public void setKyaKinmuSakiPost1(String kyaKinmuSakiPost1) {
		this.kyaKinmuSakiPost1 = kyaKinmuSakiPost1;
	}

	@Column("kya_kinmu_saki_post2")
	public String getKyaKinmuSakiPost2() {
		return kyaKinmuSakiPost2;
	}

	public void setKyaKinmuSakiPost2(String kyaKinmuSakiPost2) {
		this.kyaKinmuSakiPost2 = kyaKinmuSakiPost2;
	}

	/**
	 * @return kyaKinmuSakiAdd1
	 */
	@Column("kya_kinmu_saki_add1")
	public String getKyaKinmuSakiAdd1() {
		return kyaKinmuSakiAdd1;
	}

	/**
	 * @param kyaKinmuSakiAdd1 設定する kyaKinmuSakiAdd1
	 */
	public void setKyaKinmuSakiAdd1(String kyaKinmuSakiAdd1) {
		this.kyaKinmuSakiAdd1 = kyaKinmuSakiAdd1;
	}

	/**
	 * @return kyaKinmuSakiAdd2
	 */
	@Column("kya_kinmu_saki_add2")
	public String getKyaKinmuSakiAdd2() {
		return kyaKinmuSakiAdd2;
	}

	/**
	 * @param kyaKinmuSakiAdd2 設定する kyaKinmuSakiAdd2
	 */
	public void setKyaKinmuSakiAdd2(String kyaKinmuSakiAdd2) {
		this.kyaKinmuSakiAdd2 = kyaKinmuSakiAdd2;
	}

	/**
	 * @return kyaKinmuSakiAdd3
	 */
	@Column("kya_kinmu_saki_add3")
	public String getKyaKinmuSakiAdd3() {
		return kyaKinmuSakiAdd3;
	}

	/**
	 * @param kyaKinmuSakiAdd3 設定する kyaKinmuSakiAdd3
	 */
	public void setKyaKinmuSakiAdd3(String kyaKinmuSakiAdd3) {
		this.kyaKinmuSakiAdd3 = kyaKinmuSakiAdd3;
	}

	/**
	 * @return kyaKinmuSakiTel1
	 */
	@Column("kya_kinmu_saki_tel1")
	public String getKyaKinmuSakiTel1() {
		return kyaKinmuSakiTel1;
	}

	/**
	 * @param kyaKinmuSakiTel1 設定する kyaKinmuSakiTel1
	 */
	public void setKyaKinmuSakiTel1(String kyaKinmuSakiTel1) {
		this.kyaKinmuSakiTel1 = kyaKinmuSakiTel1;
	}

	/**
	 * @return kyaKinmuSakiTel2
	 */
	@Column("kya_kinmu_saki_tel2")
	public String getKyaKinmuSakiTel2() {
		return kyaKinmuSakiTel2;
	}

	/**
	 * @param kyaKinmuSakiTel2 設定する kyaKinmuSakiTel2
	 */
	public void setKyaKinmuSakiTel2(String kyaKinmuSakiTel2) {
		this.kyaKinmuSakiTel2 = kyaKinmuSakiTel2;
	}

	/**
	 * @return kyaKinmuSakiTel3
	 */
	@Column("kya_kinmu_saki_tel3")
	public String getKyaKinmuSakiTel3() {
		return kyaKinmuSakiTel3;
	}

	/**
	 * @param kyaKinmuSakiTel3 設定する kyaKinmuSakiTel3
	 */
	public void setKyaKinmuSakiTel3(String kyaKinmuSakiTel3) {
		this.kyaKinmuSakiTel3 = kyaKinmuSakiTel3;
	}

	/**
	 * @return kyaBikou
	 */
	@Column("kya_bikou")
	public String getKyaBikou() {
		return kyaBikou;
	}

	/**
	 * @param kyaBikou 設定する kyaBikou
	 */
	public void setKyaBikou(String kyaBikou) {
		this.kyaBikou = kyaBikou;
	}

	/**
	 * @return kyaGyosyuCd
	 */
	@Column("kya_gyosyu_cd")
	public String getKyaGyosyuCd() {
		return kyaGyosyuCd;
	}

	/**
	 * @param kyaGyosyuCd 設定する kyaGyosyuCd
	 */
	public void setKyaGyosyuCd(String kyaGyosyuCd) {
		this.kyaGyosyuCd = kyaGyosyuCd;
	}


	/**
	 * @return kyaTanName
	 */
	@Column("kya_tan_name")
	public String getKyaTanName() {
		return kyaTanName;
	}

	/**
	 * @param kyaTanName 設定する kyaTanName
	 */
	public void setKyaTanName(String kyaTanName) {
		this.kyaTanName = kyaTanName;
	}

	/**
	 * @return kyaTanMail
	 */
	@Column("kya_tan_mail")
	public String getKyaTanMail() {
		return kyaTanMail;
	}

	/**
	 * @param kyaTanMail 設定する kyaTanMail
	 */
	public void setKyaTanMail(String kyaTanMail) {
		this.kyaTanMail = kyaTanMail;
	}

	/**
	 * @return kyaTanTel1
	 */
	@Column("kya_tan_tel1")
	public String getKyaTanTel1() {
		return kyaTanTel1;
	}

	/**
	 * @param kyaTanTel1 設定する kyaTanTel1
	 */
	public void setKyaTanTel1(String kyaTanTel1) {
		this.kyaTanTel1 = kyaTanTel1;
	}

	/**
	 * @return kyaTanTel2
	 */
	@Column("kya_tan_tel2")
	public String getKyaTanTel2() {
		return kyaTanTel2;
	}

	/**
	 * @return kyaTanTel3
	 */
	@Column("kya_tan_tel3")
	public String getKyaTanTel3() {
		return kyaTanTel3;
	}

	/**
	 * @param kyaTanTel3 設定する kyaTanTel3
	 */
	public void setKyaTanTel3(String kyaTanTel3) {
		this.kyaTanTel3 = kyaTanTel3;
	}

	/**
	 * @param kyaTanTel2 設定する kyaTanTel2
	 */
	public void setKyaTanTel2(String kyaTanTel2) {
		this.kyaTanTel2 = kyaTanTel2;
	}

	/**
	 * @return kyaTanMTel1
	 */
	@Column("kya_tan_m_tel1")
	public String getKyaTanMTel1() {
		return kyaTanMTel1;
	}

	/**
	 * @param kyaTanMTel1 設定する kyaTanMTel1
	 */
	public void setKyaTanMTel1(String kyaTanMTel1) {
		this.kyaTanMTel1 = kyaTanMTel1;
	}

	/**
	 * @return kyaTanMTel2
	 */
	@Column("kya_tan_m_tel2")
	public String getKyaTanMTel2() {
		return kyaTanMTel2;
	}

	/**
	 * @param kyaTanMTel2 設定する kyaTanMTel2
	 */
	public void setKyaTanMTel2(String kyaTanMTel2) {
		this.kyaTanMTel2 = kyaTanMTel2;
	}

	/**
	 * @return kyaTanMTel3
	 */
	@Column("kya_tan_m_tel3")
	public String getKyaTanMTel3() {
		return kyaTanMTel3;
	}

	/**
	 * @param kyaTanMTel3 設定する kyaTanMTel3
	 */
	public void setKyaTanMTel3(String kyaTanMTel3) {
		this.kyaTanMTel3 = kyaTanMTel3;
	}

	/**
	 * @return kyaTanAge
	 */
	@Column("kya_tan_age")
	public Integer getKyaTanAge() {
		return kyaTanAge;
	}

	/**
	 * @param kyaTanAge 設定する kyaTanAge
	 */
	public void setKyaTanAge(Integer kyaTanAge) {
		this.kyaTanAge = kyaTanAge;
	}

	/**
	 * @return kyaTanSex
	 */
	@Column("kya_tan_sex")
	public String getKyaTanSex() {
		return kyaTanSex;
	}

	/**
	 * @param kyaTanSex 設定する kyaTanSex
	 */
	public void setKyaTanSex(String kyaTanSex) {
		this.kyaTanSex = kyaTanSex;
	}

	/**
	 * @return kyaTanBuka
	 */
	@Column("kya_tan_buka")
	public String getKyaTanBuka() {
		return kyaTanBuka;
	}

	/**
	 * @param kyaTanBuka 設定する kyaTanBuka
	 */
	public void setKyaTanBuka(String kyaTanBuka) {
		this.kyaTanBuka = kyaTanBuka;
	}

	/**
	 * @return kyaTanYaku
	 */
	@Column("kya_tan_yaku")
	public String getKyaTanYaku() {
		return kyaTanYaku;
	}

	/**
	 * @param kyaTanYaku 設定する kyaTanYaku
	 */
	public void setKyaTanYaku(String kyaTanYaku) {
		this.kyaTanYaku = kyaTanYaku;
	}

	/**
	 * @return kyaTanBikou
	 */
	@Column("kya_tan_bikou")
	public String getKyaTanBikou() {
		return kyaTanBikou;
	}

	/**
	 * @param kyaTanBikou 設定する kyaTanBikou
	 */
	public void setKyaTanBikou(String kyaTanBikou) {
		this.kyaTanBikou = kyaTanBikou;
	}

	/**
	 * @return kyaTanRegDate
	 */
	@Column("kya_tan_reg_date")
	public Date getKyaTanRegDate() {
		return kyaTanRegDate;
	}

	/**
	 * @param kyaTanRegDate 設定する kyaTanRegDate
	 */
	public void setKyaTanRegDate(Date kyaTanRegDate) {
		this.kyaTanRegDate = kyaTanRegDate;
	}

	/**
	 * @return kyaKetName
	 */
	@Column("kya_ket_name")
	public String getKyaKetName() {
		return kyaKetName;
	}

	/**
	 * @param kyaKetName 設定する kyaKetName
	 */
	public void setKyaKetName(String kyaKetName) {
		this.kyaKetName = kyaKetName;
	}

	/**
	 * @return kyaKetMail
	 */
	@Column("kya_ket_mail")
	public String getKyaKetMail() {
		return kyaKetMail;
	}

	/**
	 * @param kyaKetMail 設定する kyaKetMail
	 */
	public void setKyaKetMail(String kyaKetMail) {
		this.kyaKetMail = kyaKetMail;
	}

	/**
	 * @return kyaKetTel1
	 */
	@Column("kya_ket_tel1")
	public String getKyaKetTel1() {
		return kyaKetTel1;
	}

	/**
	 * @param kyaKetTel1 設定する kyaKetTel1
	 */
	public void setKyaKetTel1(String kyaKetTel1) {
		this.kyaKetTel1 = kyaKetTel1;
	}

	/**
	 * @return kyaKetTel2
	 */
	@Column("kya_ket_tel2")
	public String getKyaKetTel2() {
		return kyaKetTel2;
	}

	/**
	 * @param kyaKetTel2 設定する kyaKetTel2
	 */
	public void setKyaKetTel2(String kyaKetTel2) {
		this.kyaKetTel2 = kyaKetTel2;
	}

	/**
	 * @return kyaKetTel3
	 */
	@Column("kya_ket_tel3")
	public String getKyaKetTel3() {
		return kyaKetTel3;
	}

	/**
	 * @param kyaKetTel3 設定する kyaKetTel3
	 */
	public void setKyaKetTel3(String kyaKetTel3) {
		this.kyaKetTel3 = kyaKetTel3;
	}

	/**
	 * @return kyaKetMTel1
	 */
	@Column("kya_ket_m_tel1")
	public String getKyaKetMTel1() {
		return kyaKetMTel1;
	}

	/**
	 * @param kyaKetMTel1 設定する kyaKetMTel1
	 */
	public void setKyaKetMTel1(String kyaKetMTel1) {
		this.kyaKetMTel1 = kyaKetMTel1;
	}

	/**
	 * @return kyaKetMTel2
	 */
	@Column("kya_ket_m_tel2")
	public String getKyaKetMTel2() {
		return kyaKetMTel2;
	}

	/**
	 * @param kyaKetMTel2 設定する kyaKetMTel2
	 */
	public void setKyaKetMTel2(String kyaKetMTel2) {
		this.kyaKetMTel2 = kyaKetMTel2;
	}

	/**
	 * @return kyaKetMTel3
	 */
	@Column("kya_ket_m_tel3")
	public String getKyaKetMTel3() {
		return kyaKetMTel3;
	}

	/**
	 * @param kyaKetMTel3 設定する kyaKetMTel3
	 */
	public void setKyaKetMTel3(String kyaKetMTel3) {
		this.kyaKetMTel3 = kyaKetMTel3;
	}

	/**
	 * @return kyaKetAge
	 */
	@Column("kya_ket_age")
	public Integer getKyaKetAge() {
		return kyaKetAge;
	}

	/**
	 * @param kyaKetAge 設定する kyaKetAge
	 */
	public void setKyaKetAge(Integer kyaKetAge) {
		this.kyaKetAge = kyaKetAge;
	}

	/**
	 * @return kyaKetSex
	 */
	@Column("kya_ket_sex")
	public String getKyaKetSex() {
		return kyaKetSex;
	}

	/**
	 * @param kyaKetSex 設定する kyaKetSex
	 */
	public void setKyaKetSex(String kyaKetSex) {
		this.kyaKetSex = kyaKetSex;
	}

	/**
	 * @return kyaKetBuka
	 */
	@Column("kya_ket_buka")
	public String getKyaKetBuka() {
		return kyaKetBuka;
	}

	/**
	 * @param kyaKetBuka 設定する kyaKetBuka
	 */
	public void setKyaKetBuka(String kyaKetBuka) {
		this.kyaKetBuka = kyaKetBuka;
	}

	/**
	 * @return kyaKetYaku
	 */
	@Column("kya_ket_yaku")
	public String getKyaKetYaku() {
		return kyaKetYaku;
	}

	/**
	 * @param kyaKetYaku 設定する kyaKetYaku
	 */
	public void setKyaKetYaku(String kyaKetYaku) {
		this.kyaKetYaku = kyaKetYaku;
	}

	/**
	 * @return kyaKetBikou
	 */
	@Column("kya_ket_bikou")
	public String getKyaKetBikou() {
		return kyaKetBikou;
	}

	/**
	 * @param kyaKetBikou 設定する kyaKetBikou
	 */
	public void setKyaKetBikou(String kyaKetBikou) {
		this.kyaKetBikou = kyaKetBikou;
	}

	/**
	 * @return kyaDaiName
	 */
	@Column("kya_dai_name")
	public String getKyaDaiName() {
		return kyaDaiName;
	}

	/**
	 * @param kyaDaiName 設定する kyaDaiName
	 */
	public void setKyaDaiName(String kyaDaiName) {
		this.kyaDaiName = kyaDaiName;
	}

	/**
	 * @return kyaDaiMail
	 */
	@Column("kya_dai_mail")
	public String getKyaDaiMail() {
		return kyaDaiMail;
	}

	/**
	 * @param kyaDaiMail 設定する kyaDaiMail
	 */
	public void setKyaDaiMail(String kyaDaiMail) {
		this.kyaDaiMail = kyaDaiMail;
	}

	/**
	 * @return kyaDaiTel1
	 */
	@Column("kya_dai_tel1")
	public String getKyaDaiTel1() {
		return kyaDaiTel1;
	}

	/**
	 * @param kyaDaiTel1 設定する kyaDaiTel1
	 */
	public void setKyaDaiTel1(String kyaDaiTel1) {
		this.kyaDaiTel1 = kyaDaiTel1;
	}

	/**
	 * @return kyaDaiTel2
	 */
	@Column("kya_dai_tel2")
	public String getKyaDaiTel2() {
		return kyaDaiTel2;
	}

	/**
	 * @param kyaDaiTel2 設定する kyaDaiTel2
	 */
	public void setKyaDaiTel2(String kyaDaiTel2) {
		this.kyaDaiTel2 = kyaDaiTel2;
	}

	/**
	 * @return kyaDaiTel3
	 */
	@Column("kya_dai_tel3")
	public String getKyaDaiTel3() {
		return kyaDaiTel3;
	}

	/**
	 * @param kyaDaiTel3 設定する kyaDaiTel3
	 */
	public void setKyaDaiTel3(String kyaDaiTel3) {
		this.kyaDaiTel3 = kyaDaiTel3;
	}

	/**
	 * @return kyaDaiMTel1
	 */
	@Column("kya_dai_m_tel1")
	public String getKyaDaiMTel1() {
		return kyaDaiMTel1;
	}

	/**
	 * @param kyaDaiMTel1 設定する kyaDaiMTel1
	 */
	public void setKyaDaiMTel1(String kyaDaiMTel1) {
		this.kyaDaiMTel1 = kyaDaiMTel1;
	}

	/**
	 * @return kyaDaiMTel2
	 */
	@Column("kya_dai_m_tel2")
	public String getKyaDaiMTel2() {
		return kyaDaiMTel2;
	}

	/**
	 * @param kyaDaiMTel2 設定する kyaDaiMTel2
	 */
	public void setKyaDaiMTel2(String kyaDaiMTel2) {
		this.kyaDaiMTel2 = kyaDaiMTel2;
	}

	/**
	 * @return kyaDaiMTel3
	 */
	@Column("kya_dai_m_tel3")
	public String getKyaDaiMTel3() {
		return kyaDaiMTel3;
	}

	/**
	 * @param kyaDaiMTel3 設定する kyaDaiMTel3
	 */
	public void setKyaDaiMTel3(String kyaDaiMTel3) {
		this.kyaDaiMTel3 = kyaDaiMTel3;
	}

	/**
	 * @return kyaDaiAge
	 */
	@Column("kya_dai_age")
	public Integer getKyaDaiAge() {
		return kyaDaiAge;
	}

	/**
	 * @param kyaDaiAge 設定する kyaDaiAge
	 */
	public void setKyaDaiAge(Integer kyaDaiAge) {
		this.kyaDaiAge = kyaDaiAge;
	}

	/**
	 * @return kyaDaiSex
	 */
	@Column("kya_dai_sex")
	public String getKyaDaiSex() {
		return kyaDaiSex;
	}

	/**
	 * @param kyaDaiSex 設定する kyaDaiSex
	 */
	public void setKyaDaiSex(String kyaDaiSex) {
		this.kyaDaiSex = kyaDaiSex;
	}

	/**
	 * @return kyaDaiYaku
	 */
	@Column("kya_dai_yaku")
	public String getKyaDaiYaku() {
		return kyaDaiYaku;
	}

	/**
	 * @param kyaDaiYaku 設定する kyaDaiYaku
	 */
	public void setKyaDaiYaku(String kyaDaiYaku) {
		this.kyaDaiYaku = kyaDaiYaku;
	}

	/**
	 * @return kyaDaiBikou
	 */
	@Column("kya_dai_bikou")
	public String getKyaDaiBikou() {
		return kyaDaiBikou;
	}

	/**
	 * @param kyaDaiBikou 設定する kyaDaiBikou
	 */
	public void setKyaDaiBikou(String kyaDaiBikou) {
		this.kyaDaiBikou = kyaDaiBikou;
	}

	/**
	 * @return kyaShohon
	 */
	@Column("kya_shohon")
	public String getKyaShohon() {
		return kyaShohon;
	}

	/**
	 * @param kyaShohon 設定する kyaShohon
	 */
	public void setKyaShohon(String kyaShohon) {
		this.kyaShohon = kyaShohon;
	}

	/**
	 * @return kyaEmp
	 */
	@Column("kya_emp")
	public String getKyaEmp() {
		return kyaEmp;
	}

	/**
	 * @param kyaEmp 設定する kyaEmp
	 */
	public void setKyaEmp(String kyaEmp) {
		this.kyaEmp = kyaEmp;
	}

	/**
	 * @return kyaNensyou
	 */
	@Column("kya_nensyou")
	public String getKyaNensyou() {
		return kyaNensyou;
	}

	/**
	 * @param kyaNensyou 設定する kyaNensyou
	 */
	public void setKyaNensyou(String kyaNensyou) {
		this.kyaNensyou = kyaNensyou;
	}

	/**
	 * @return kyaLastPurchaseDate
	 */
	@Column("kya_last_purchase_date")
	public Timestamp getKyaLastPurchaseDate() {
		return kyaLastPurchaseDate;
	}

	/**
	 * @param kyaLastPurchaseDate 設定する kyaLastPurchaseDate
	 */
	public void setKyaLastPurchaseDate(Timestamp kyaLastPurchaseDate) {
		this.kyaLastPurchaseDate = kyaLastPurchaseDate;
	}

	/**
	 * @return mgFlg
	 */
	@Column("mg_flg")
	public boolean isMgFlg() {
		return mgFlg;
	}

	/**
	 * @param mgFlg 設定する mgFlg
	 */
	public void setMgFlg(boolean mgFlg) {
		this.mgFlg = mgFlg;
	}

	/**
	 * @return
	 */
	@Column("lmapp_push_flg")
	public boolean isLmappPushFlg() {
		return lmappPushFlg;
	}

	/**
	 * @param lmappPushFlg LMアプリプッシュ通知対象フラグ lmappPushFlg
	 */
	public void setLmappPushFlg(boolean lmappPushFlg) {
		this.lmappPushFlg = lmappPushFlg;
	}

	/**
	 * @return enqFlg
	 */
	@Column("enq_flg")
	public boolean isEnqFlg() {
		return enqFlg;
	}

	/**
	 * @param enqFlg 設定する enqFlg
	 */
	public void setEnqFlg(boolean enqFlg) {
		this.enqFlg = enqFlg;
	}

	/**
	 * @return makKbn
	 */
	@Column("mak_kbn")
	public String getMakKbn() {
		return makKbn;
	}

	/**
	 * @param makKbn 設定する makKbn
	 */
	public void setMakKbn(String makKbn) {
		this.makKbn = makKbn;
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
	 * @return kyaTel2
	 */
	@Column("kya_tel2")
	public String getKyaTel2() {
		return kyaTel2;
	}

	/**
	 * @param kyaTel2 設定する kyaTel2
	 */
	public void setKyaTel2(String kyaTel2) {
		this.kyaTel2 = kyaTel2;
	}

	/**
	 * @return kyaTel3
	 */
	@Column("kya_tel3")
	public String getKyaTel3() {
		return kyaTel3;
	}

	/**
	 * @param kyaTel3 設定する kyaTel3
	 */
	public void setKyaTel3(String kyaTel3) {
		this.kyaTel3 = kyaTel3;
	}

	/**
	 * @return kyaMTel2
	 */
	@Column("kya_m_tel2")
	public String getKyaMTel2() {
		return kyaMTel2;
	}

	/**
	 * @param kyaMTel2 設定する kyaMTel2
	 */
	public void setKyaMTel2(String kyaMTel2) {
		this.kyaMTel2 = kyaMTel2;
	}

	/**
	 * @return kyaMTel3
	 */
	@Column("kya_m_tel3")
	public String getKyaMTel3() {
		return kyaMTel3;
	}

	/**
	 * @param kyaMTel3 設定する kyaMTel3
	 */
	public void setKyaMTel3(String kyaMTel3) {
		this.kyaMTel3 = kyaMTel3;
	}

	public String getKyaAddressDsp() {
		return kyaAddressDsp;
	}

	public void setKyaAddressDsp(String kyaAddressDsp) {
		this.kyaAddressDsp = kyaAddressDsp;
	}

	public String getKyaMTelDsp() {
		return kyaMTelDsp;
	}

	public void setKyaMTelDsp(String kyaMTelDsp) {
		this.kyaMTelDsp = kyaMTelDsp;
	}

	public String getKyaTelDsp() {
		return kyaTelDsp;
	}

	public void setKyaTelDsp(String kyaTelDsp) {
		this.kyaTelDsp = kyaTelDsp;
	}

	public String getKyaCutAddressDsp() {
		return kyaCutAddressDsp;
	}

	public void setKyaCutAddressDsp(String kyaCutAddressDsp) {
		this.kyaCutAddressDsp = kyaCutAddressDsp;
	}

	/**
	 * @return kyaNameMei
	 */
	public String getKyaNameMei() {
		return kyaNameMei;
	}

	/**
	 * @param kyaNameMei 設定する kyaNameMei
	 */
	public void setKyaNameMei(String kyaNameMei) {
		this.kyaNameMei = kyaNameMei;
	}

	/**
	 * @return kyaNameSei
	 */
	public String getKyaNameSei() {
		return kyaNameSei;
	}

	/**
	 * @param kyaNameSei 設定する kyaNameSei
	 */
	public void setKyaNameSei(String kyaNameSei) {
		this.kyaNameSei = kyaNameSei;
	}

	/**
	 * @return kyaRenmei1Mei
	 */
	public String getKyaRenmei1Mei() {
		return kyaRenmei1Mei;
	}

	/**
	 * @param kyaRenmei1Mei 設定する kyaRenmei1Mei
	 */
	public void setKyaRenmei1Mei(String kyaRenmei1Mei) {
		this.kyaRenmei1Mei = kyaRenmei1Mei;
	}

	/**
	 * @return kyaRenmei1Sei
	 */
	public String getKyaRenmei1Sei() {
		return kyaRenmei1Sei;
	}

	/**
	 * @param kyaRenmei1Sei 設定する kyaRenmei1Sei
	 */
	public void setKyaRenmei1Sei(String kyaRenmei1Sei) {
		this.kyaRenmei1Sei = kyaRenmei1Sei;
	}

	/**
	 * @return kyaRenmei2Mei
	 */
	public String getKyaRenmei2Mei() {
		return kyaRenmei2Mei;
	}

	/**
	 * @param kyaRenmei2Mei 設定する kyaRenmei2Mei
	 */
	public void setKyaRenmei2Mei(String kyaRenmei2Mei) {
		this.kyaRenmei2Mei = kyaRenmei2Mei;
	}

	/**
	 * @return kyaRenmei2Sei
	 */
	public String getKyaRenmei2Sei() {
		return kyaRenmei2Sei;
	}

	/**
	 * @param kyaRenmei2Sei 設定する kyaRenmei2Sei
	 */
	public void setKyaRenmei2Sei(String kyaRenmei2Sei) {
		this.kyaRenmei2Sei = kyaRenmei2Sei;
	}

	/**
	 * @return kyaRenmei3Mei
	 */
	public String getKyaRenmei3Mei() {
		return kyaRenmei3Mei;
	}

	/**
	 * @param kyaRenmei3Mei 設定する kyaRenmei3Mei
	 */
	public void setKyaRenmei3Mei(String kyaRenmei3Mei) {
		this.kyaRenmei3Mei = kyaRenmei3Mei;
	}

	/**
	 * @return kyaRenmei3Sei
	 */
	public String getKyaRenmei3Sei() {
		return kyaRenmei3Sei;
	}

	/**
	 * @param kyaRenmei3Sei 設定する kyaRenmei3Sei
	 */
	public void setKyaRenmei3Sei(String kyaRenmei3Sei) {
		this.kyaRenmei3Sei = kyaRenmei3Sei;
	}

	/**
	 * @return kyaRenmei4Mei
	 */
	public String getKyaRenmei4Mei() {
		return kyaRenmei4Mei;
	}

	/**
	 * @param kyaRenmei4Mei 設定する kyaRenmei4Mei
	 */
	public void setKyaRenmei4Mei(String kyaRenmei4Mei) {
		this.kyaRenmei4Mei = kyaRenmei4Mei;
	}

	/**
	 * @return kyaRenmei4Sei
	 */
	public String getKyaRenmei4Sei() {
		return kyaRenmei4Sei;
	}

	/**
	 * @param kyaRenmei4Sei 設定する kyaRenmei4Sei
	 */
	public void setKyaRenmei4Sei(String kyaRenmei4Sei) {
		this.kyaRenmei4Sei = kyaRenmei4Sei;
	}

	/**
	 * @return kyaNendai
	 */
	public String getKyaNendai() {
		return kyaNendai;
	}

	/**
	 * @param kyaNendai 設定する kyaNendai
	 */
	public void setKyaNendai(String kyaNendai) {
		this.kyaNendai = kyaNendai;
	}

	/**
	 * @return dmAddressKbn
	 */
	public String isDmAddressKbn() {
		return dmAddressKbn;
	}

	/**
	 * @param dmAddressKbn 設定する dmAddressKbn
	 */
	public void setDmAddressKbn(String dmAddressKbn) {
		this.dmAddressKbn = dmAddressKbn;
	}

	/**
	 * @return kyaKinmuSakiDmFlg
	 */
	public boolean isKyaKinmuSakiDmFlg() {
		return kyaKinmuSakiDmFlg;
	}

	/**
	 * @param kyaKinmuSakiDmFlg 設定する kyaKinmuSakiDmFlg
	 */
	public void setKyaKinmuSakiDmFlg(boolean kyaKinmuSakiDmFlg) {
		this.kyaKinmuSakiDmFlg = kyaKinmuSakiDmFlg;
	}

	/**
	 * @return kyaYakusyokuDmFlg
	 */
	public boolean isKyaYakusyokuDmFlg() {
		return kyaYakusyokuDmFlg;
	}

	/**
	 * @param kyaYakusyokuDmFlg 設定する kyaYakusyokuDmFlg
	 */
	public void setKyaYakusyokuDmFlg(boolean kyaYakusyokuDmFlg) {
		this.kyaYakusyokuDmFlg = kyaYakusyokuDmFlg;
	}

	/**
	 * @return kyaAddress3
	 */
	public String getKyaAddress3() {
		return kyaAddress3;
	}

	/**
	 * @param kyaAddress3 設定する kyaAddress3
	 */
	public void setKyaAddress3(String kyaAddress3) {
		this.kyaAddress3 = kyaAddress3;
	}

	public String getHaUserName() {
		return haUserName;
	}

	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	public boolean isDelflg() {
		return delflg;
	}

	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	/**
	 * @return kyaKashira
	 */
	@Column("kya_kashira")
	public String getKyaKashira() {
		return kyaKashira;
	}

	public void setKyaKashira(String kyaKashira) {
		this.kyaKashira = kyaKashira;
	}

	public String getKyaCutMailAddressDsp() {
		return kyaCutMailAddressDsp;
	}

	public void setKyaCutMailAddressDsp(String kyaCutMailAddressDsp) {
		this.kyaCutMailAddressDsp = kyaCutMailAddressDsp;
	}

	public boolean isKyaBsyoDmFlg() {
		return kyaBsyoDmFlg;
	}

	public void setKyaBsyoDmFlg(boolean kyaBsyoDmFlg) {
		this.kyaBsyoDmFlg = kyaBsyoDmFlg;
	}

	/**
	 * @return kyaMailGrpCd
	 */
	public Integer getKyaMailGrpCd() {
		return kyaMailGrpCd;
	}

	/**
	 * @param kyaMailGrpCd 設定する kyaMailGrpCd
	 */
	@Column("kya_mail_grp_cd")
	public void setKyaMailGrpCd(Integer kyaMailGrpCd) {
		this.kyaMailGrpCd = kyaMailGrpCd;
	}

	public String getDmAddressKbn() {
		return dmAddressKbn;
	}

	public String getKyaFaxDsp() {
		return kyaFaxDsp;
	}

	public void setKyaFaxDsp(String kyaFaxDsp) {
		this.kyaFaxDsp = kyaFaxDsp;
	}

	public String getKyaKinmuSakiAddDsp() {
		return kyaKinmuSakiAddDsp;
	}

	public void setKyaKinmuSakiAddDsp(String kyaKinmuSakiAddDsp) {
		this.kyaKinmuSakiAddDsp = kyaKinmuSakiAddDsp;
	}

	public String getKyaKinmuSakiPostDsp() {
		return kyaKinmuSakiPostDsp;
	}

	public void setKyaKinmuSakiPostDsp(String kyaKinmuSakiPostDsp) {
		this.kyaKinmuSakiPostDsp = kyaKinmuSakiPostDsp;
	}

	public String getKyaKinmuSakiTelDsp() {
		return kyaKinmuSakiTelDsp;
	}

	public void setKyaKinmuSakiTelDsp(String kyaKinmuSakiTelDsp) {
		this.kyaKinmuSakiTelDsp = kyaKinmuSakiTelDsp;
	}

	public String getKyaPostNo() {
		return kyaPostNo;
	}

	public void setKyaPostNo(String kyaPostNo) {
		this.kyaPostNo = kyaPostNo;
	}

	public String getKyaCutNameDsp() {
		return kyaCutNameDsp;
	}

	public void setKyaCutNameDsp(String kyaCutNameDsp) {
		this.kyaCutNameDsp = kyaCutNameDsp;
	}

	/**
	 * @return kyaDaiMTelDsp
	 */
	public String getKyaDaiMTelDsp() {
		return kyaDaiMTelDsp;
	}

	/**
	 * @param kyaDaiMTelDsp 設定する kyaDaiMTelDsp
	 */
	public void setKyaDaiMTelDsp(String kyaDaiMTelDsp) {
		this.kyaDaiMTelDsp = kyaDaiMTelDsp;
	}

	/**
	 * @return kyaDaiTelDsp
	 */
	public String getKyaDaiTelDsp() {
		return kyaDaiTelDsp;
	}

	/**
	 * @param kyaDaiTelDsp 設定する kyaDaiTelDsp
	 */
	public void setKyaDaiTelDsp(String kyaDaiTelDsp) {
		this.kyaDaiTelDsp = kyaDaiTelDsp;
	}

	/**
	 * @return kyaKetMTelDsp
	 */
	public String getKyaKetMTelDsp() {
		return kyaKetMTelDsp;
	}

	/**
	 * @param kyaKetMTelDsp 設定する kyaKetMTelDsp
	 */
	public void setKyaKetMTelDsp(String kyaKetMTelDsp) {
		this.kyaKetMTelDsp = kyaKetMTelDsp;
	}

	/**
	 * @return kyaKetTelDsp
	 */
	public String getKyaKetTelDsp() {
		return kyaKetTelDsp;
	}

	/**
	 * @param kyaKetTelDsp 設定する kyaKetTelDsp
	 */
	public void setKyaKetTelDsp(String kyaKetTelDsp) {
		this.kyaKetTelDsp = kyaKetTelDsp;
	}

	/**
	 * @return kyaTanMTelDsp
	 */
	public String getKyaTanMTelDsp() {
		return kyaTanMTelDsp;
	}

	/**
	 * @param kyaTanMTelDsp 設定する kyaTanMTelDsp
	 */
	public void setKyaTanMTelDsp(String kyaTanMTelDsp) {
		this.kyaTanMTelDsp = kyaTanMTelDsp;
	}

	/**
	 * @return kyaTanTelDsp
	 */
	public String getKyaTanTelDsp() {
		return kyaTanTelDsp;
	}

	/**
	 * @param kyaTanTelDsp 設定する kyaTanTelDsp
	 */
	public void setKyaTanTelDsp(String kyaTanTelDsp) {
		this.kyaTanTelDsp = kyaTanTelDsp;
	}

	/**
	 * @return kyaBtypeDsp
	 */
	public String getKyaBtypeDsp() {
		return kyaBtypeDsp;
	}

	/**
	 * @param kyaBtypeDsp 設定する kyaBtypeDsp
	 */
	public void setKyaBtypeDsp(String kyaBtypeDsp) {
		this.kyaBtypeDsp = kyaBtypeDsp;
	}

	/**
	 * @return kyaSexDsp
	 */
	public String getKyaSexDsp() {
		return kyaSexDsp;
	}

	/**
	 * @param kyaSexDsp 設定する kyaSexDsp
	 */
	public void setKyaSexDsp(String kyaSexDsp) {
		this.kyaSexDsp = kyaSexDsp;
	}

	/**
	 * @return kyaSyokugyoDsp
	 */
	public String getKyaSyokugyoDsp() {
		return kyaSyokugyoDsp;
	}

	/**
	 * @param kyaSyokugyoDsp 設定する kyaSyokugyoDsp
	 */
	public void setKyaSyokugyoDsp(String kyaSyokugyoDsp) {
		this.kyaSyokugyoDsp = kyaSyokugyoDsp;
	}

	/**
	 * @return mailGrpMaiDsp
	 */
	public String getMailGrpMaiDsp() {
		return mailGrpMaiDsp;
	}

	/**
	 * @param mailGrpMaiDsp 設定する mailGrpMaiDsp
	 */
	public void setMailGrpMaiDsp(String mailGrpMaiDsp) {
		this.mailGrpMaiDsp = mailGrpMaiDsp;
	}

	/**
	 * @return kyaAddDsp
	 */
	public String getKyaAddDsp() {
		return kyaAddDsp;
	}

	/**
	 * @param kyaAddDsp 設定する kyaAddDsp
	 */
	public void setKyaAddDsp(String kyaAddDsp) {
		this.kyaAddDsp = kyaAddDsp;
	}

	public boolean isKyaAddressDspFlg() {
		return kyaAddressDspFlg;
	}

	public void setKyaAddressDspFlg(boolean kyaAddressDspFlg) {
		this.kyaAddressDspFlg = kyaAddressDspFlg;
	}

	public boolean isKyaTelDspFlg() {
		return kyaTelDspFlg;
	}

	public void setKyaTelDspFlg(boolean kyaTelDspFlg) {
		this.kyaTelDspFlg = kyaTelDspFlg;
	}

	public String getKyaGyosyuDsp() {
		return kyaGyosyuDsp;
	}

	public void setKyaGyosyuDsp(String kyaGyosyuDsp) {
		this.kyaGyosyuDsp = kyaGyosyuDsp;
	}

	public String getMakKbnDsp() {
		return makKbnDsp;
	}

	public void setMakKbnDsp(String makKbnDsp) {
		this.makKbnDsp = makKbnDsp;
	}

	public String getKyaDaiSexDsp() {
		return kyaDaiSexDsp;
	}

	public void setKyaDaiSexDsp(String kyaDaiSexDsp) {
		this.kyaDaiSexDsp = kyaDaiSexDsp;
	}

	public String getKyaKetSexDsp() {
		return kyaKetSexDsp;
	}

	public void setKyaKetSexDsp(String kyaKetSexDsp) {
		this.kyaKetSexDsp = kyaKetSexDsp;
	}

	public String getKyaTanSexDsp() {
		return kyaTanSexDsp;
	}

	public void setKyaTanSexDsp(String kyaTanSexDsp) {
		this.kyaTanSexDsp = kyaTanSexDsp;
	}

	/**
	 * @return kyaKetBsyo
	 */
	public String getKyaKetBsyo() {
		return kyaKetBsyo;
	}

	/**
	 * @param kyaKetBsyo 設定する kyaKetBsyo
	 */
	public void setKyaKetBsyo(String kyaKetBsyo) {
		this.kyaKetBsyo = kyaKetBsyo;
	}

	/**
	 * @return kyaTanBsyo
	 */
	public String getKyaTanBsyo() {
		return kyaTanBsyo;
	}

	/**
	 * @param kyaTanBsyo 設定する kyaTanBsyo
	 */
	public void setKyaTanBsyo(String kyaTanBsyo) {
		this.kyaTanBsyo = kyaTanBsyo;
	}

	/**
	 * @return kyaKetRegDate
	 */
	@Column("kya_ket_reg_date")
	public Date getKyaKetRegDate() {
		return kyaKetRegDate;
	}

	/**
	 * @param kyaKetRegDate 設定する kyaKetRegDate
	 */
	public void setKyaKetRegDate(Date kyaKetRegDate) {
		this.kyaKetRegDate = kyaKetRegDate;
	}

	/**
	 * @return kyaDaiRegDate
	 */
	@Column("kya_dai_reg_date")
	public Date getKyaDaiRegDate() {
		return kyaDaiRegDate;
	}

	/**
	 * @param kyaDaiRegDate 設定する kyaDaiRegDate
	 */
	public void setKyaDaiRegDate(Date kyaDaiRegDate) {
		this.kyaDaiRegDate = kyaDaiRegDate;
	}

	public String getKyaCutHaUserNameDsp() {
		return kyaCutHaUserNameDsp;
	}

	public void setKyaCutHaUserNameDsp(String kyaCutHaUserNameDsp) {
		this.kyaCutHaUserNameDsp = kyaCutHaUserNameDsp;
	}

	public String getKyaNendaiDsp() {
		return kyaNendaiDsp;
	}

	public void setKyaNendaiDsp(String kyaNendaiDsp) {
		this.kyaNendaiDsp = kyaNendaiDsp;
	}

	public String getKyakinmuSakiAddCdDsp() {
		return kyakinmuSakiAddCdDsp;
	}
	/**
	 * @return kigyouFlg
	 */
	public boolean isKigyouFlg() {
		return kigyouFlg;
	}

	public void setKyakinmuSakiAddCdDsp(String kyakinmuSakiAddCdDsp) {
		this.kyakinmuSakiAddCdDsp = kyakinmuSakiAddCdDsp;
	}


	/**
	 * @param kigyouFlg 設定する kigyouFlg
	 */
	public void setKigyouFlg(boolean kigyouFlg) {
		this.kigyouFlg = kigyouFlg;
	}

	/**
	 * @return kyaCutKinmuSakiAddDsp
	 */
	public String getKyaCutKinmuSakiAddDsp() {
		return kyaCutKinmuSakiAddDsp;
	}

	/**
	 * @param kyaCutKinmuSakiAddDsp 設定する kyaCutKinmuSakiAddDsp
	 */
	public void setKyaCutKinmuSakiAddDsp(String kyaCutKinmuSakiAddDsp) {
		this.kyaCutKinmuSakiAddDsp = kyaCutKinmuSakiAddDsp;
	}

	/**
	 * @return kyaKbnDsp
	 */
	public String getKyaKbnDsp() {
		return kyaKbnDsp;
	}

	/**
	 * @param kyaKbnDsp 設定する kyaKbnDsp
	 */
	public void setKyaKbnDsp(String kyaKbnDsp) {
		this.kyaKbnDsp = kyaKbnDsp;
	}

	public String getKyaNameDsp() {
		return kyaNameDsp;
	}

	public void setKyaNameDsp(String kyaNameDsp) {
		this.kyaNameDsp = kyaNameDsp;
	}

	public String getKyaSecSendStatusName() {
		return kyaSecSendStatusName;
	}

	public void setKyaSecSendStatusName(String secSendStatusName) {
		this.kyaSecSendStatusName = secSendStatusName;
	}

	/**
	 * @return importError
	 */
	public boolean isImportError() {
		return importError;
	}

	/**
	 * @param importError 設定する importError
	 */
	public void setImportError(boolean importError) {
		this.importError = importError;
	}

	public Integer getKyaPoint() {
		return kyaPoint;
	}

	public void setKyaPoint(Integer kyaPoint) {
		this.kyaPoint = kyaPoint;
	}

	public Integer getKyaVisitCount() {
		return kyaVisitCount;
	}

	public void setKyaVisitCount(Integer kyaVisitCount) {
		this.kyaVisitCount = kyaVisitCount;
	}

	public boolean isKojinFlg() {
		return kojinFlg;
	}

	public void setKojinFlg(boolean kojinFlg) {
		this.kojinFlg = kojinFlg;
	}

	@Column("kir_search_key")
	public String getKirSearchKey() {
		return kirSearchKey;
	}

	public void setKirSearchKey(String kirSearchKey) {
		this.kirSearchKey = kirSearchKey;
	}

	public boolean isSelectFlg() {
		return selectFlg;
	}

	public void setSelectFlg(boolean selectFlg) {
		this.selectFlg = selectFlg;
	}

	/**
	 * @return kyaMailSendErrorCount
	 */
	public Integer getKyaMailSendErrorCount() {
		if (this.kyaMailSendErrorCount == null) {
			return 0;
		} else {
			return kyaMailSendErrorCount;
		}
	}

	/**
	 * @param kyaMailSendErrorCount 設定する kyaMailSendErrorCount
	 */
	public void setKyaMailSendErrorCount(Integer kyaMailSendErrorCount) {
		this.kyaMailSendErrorCount = kyaMailSendErrorCount;
	}

	/**
	 * @return addFlg
	 */
	public boolean isAddFlg() {
		return addFlg;
	}

	/**
	 * @param addFlg 設定する addFlg
	 */
	public void setAddFlg(boolean addFlg) {
		this.addFlg = addFlg;
	}

	/**
	 * @return mgRegDate
	 */
	public Timestamp getMgRegDate() {
		return mgRegDate;
	}

	/**
	 * @param mgRegDate 設定する mgRegDate
	 */
	public void setMgRegDate(Timestamp mgRegDate) {
		this.mgRegDate = mgRegDate;
	}

	@Column("kya_pass")
	public String getKyaPass() {
		return kyaPass;
	}

	public void setKyaPass(String kyaPass) {
		this.kyaPass = kyaPass;
	}


	/**
	 * 待ちドメイン対象フラグ
	 */
	private boolean waitDomainFlg;


	/**
	 * @return waitDomainFlg
	 */
	public boolean isWaitDomainFlg() {
		return waitDomainFlg;
	}

	/**
	 * @param waitDomainFlg 設定する waitDomainFlg
	 */
	public void setWaitDomainFlg(boolean waitDomainFlg) {
		this.waitDomainFlg = waitDomainFlg;
	}

	/**
	 * @return kyaNameGrp
	 */
	@Column("kya_name_grp")
	public String getKyaNameGrp() {
		return kyaNameGrp;
	}

	/**
	 * @param kyaNameGrp 設定する kyaNameGrp
	 */
	public void setKyaNameGrp(String kyaNameGrp) {
		this.kyaNameGrp = kyaNameGrp;
	}

	/**
	 * @return kyaStorageFolderName
	 */
	@Column("kya_storage_folder_name")
	public String getKyaStorageFolderName() {
		return kyaStorageFolderName;
	}

	/**
	 * @param kyaStorageFolderName 設定する kyaStorageFolderName
	 */
	public void setKyaStorageFolderName(String kyaStorageFolderName) {
		this.kyaStorageFolderName = kyaStorageFolderName;
	}

	/**
	 * @return kigyoAtenaKbn
	 */
	public String getKigyoAtenaKbn() {
		return kigyoAtenaKbn;
	}

	/**
	 * @param kigyoAtenaKbn 設定する kigyoAtenaKbn
	 */
	public void setKigyoAtenaKbn(String kigyoAtenaKbn) {
		this.kigyoAtenaKbn = kigyoAtenaKbn;
	}

	/**
	 * @return klidCompanyCd
	 */
	public Integer getKlidCompanyCd() {
		return klidCompanyCd;
	}

	/**
	 * @param klidCompanyCd セットする klidCompanyCd
	 */
	public void setKlidCompanyCd(Integer klidCompanyCd) {
		this.klidCompanyCd = klidCompanyCd;
	}

	/**
	 * @return klidKokyakuCd
	 */
	public Integer getKlidKokyakuCd() {
		return klidKokyakuCd;
	}

	/**
	 * @param klidKokyakuCd セットする klidKokyakuCd
	 */
	public void setKlidKokyakuCd(Integer klidKokyakuCd) {
		this.klidKokyakuCd = klidKokyakuCd;
	}

	/**
	 * @return klidUpdKbn
	 */
	public String getKlidUpdKbn() {
		return klidUpdKbn;
	}

	/**
	 * @param klidUpdKbn セットする klidUpdKbn
	 */
	public void setKlidUpdKbn(String klidUpdKbn) {
		this.klidUpdKbn = klidUpdKbn;
	}

	/**
	 * @return klidStorageFolderName
	 */
	public String getKlidStorageFolderName() {
		return klidStorageFolderName;
	}

	/**
	 * @param klidStorageFolderName セットする klidStorageFolderName
	 */
	public void setKlidStorageFolderName(String klidStorageFolderName) {
		this.klidStorageFolderName = klidStorageFolderName;
	}

	/**
	 * @author shimajiri;2011/01/31
	 * @return kyaAddName
	 */
	public String getKyaAddName() {
		return kyaAddName;
	}

	/**
	 * @author shimajiri;2011/01/31
	 * @param kyaAddName セットする kyaAddName
	 */
	public void setKyaAddName(String kyaAddName) {
		this.kyaAddName = kyaAddName;
	}

	/**
	 * 予約メール事前通知日数（0は通知しない）
	 * @return kyaReservationMaildays
	 */
	@Column("kya_reservation_mail_days")
	public Integer getKyaReservationMaildays() {
		return kyaReservationMaildays;
	}

	/**
	 * 予約メール事前通知日数（0は通知しない）
	 * @param kyaReservationMaildays セットする kyaReservationMaildays
	 */
	public void setKyaReservationMaildays(Integer kyaReservationMaildays) {
		this.kyaReservationMaildays = kyaReservationMaildays;
	}

	/**
	 * マイ店舗（オフィスコード）
	 * @return kyaMyTenpo
	 */
	@Column("kya_my_tenpo")
	public Integer getKyaMyTenpo() {
		return kyaMyTenpo;
	}

	/**
	 * マイ店舗（オフィスコード）
	 * @param kyaMyTenpo セットする kyaMyTenpo
	 */
	public void setKyaMyTenpo(Integer kyaMyTenpo) {
		this.kyaMyTenpo = kyaMyTenpo;
	}

	/**
	 * @return kyaCheck
	 */
	public boolean isKyaCheck() {
		return kyaCheck;
	}

	/**
	 * @param kyaCheck セットする kyaCheck
	 */
	public void setKyaCheck(boolean kyaCheck) {
		this.kyaCheck = kyaCheck;
	}

	/**
	 * 初回来店日
	 * @return firstDate
	 */
	public Date getFirstDate() {
		return firstDate;
	}

	/**
	 * 初回来店日
	 * @param firstDate セットする firstDate
	 */
	public void setFirstDate(Date firstDate) {
		this.firstDate = firstDate;
	}

	/**
	 * 年齢
	 * @return kyaAge
	 */
	public Integer getKyaAge() {
		return kyaAge;
	}

	/**
	 * 年齢
	 * @param kyaAge セットする kyaAge
	 */
	public void setKyaAge(Integer kyaAge) {
		this.kyaAge = kyaAge;
	}

	/**
	 * @return kyaKaiinFirstLoginFlg
	 */
	public boolean isKyaKaiinFirstLoginFlg() {
		return kyaKaiinFirstLoginFlg;
	}

	/**
	 * @param kyaKaiinFirstLoginFlg セットする kyaKaiinFirstLoginFlg
	 */
	public void setKyaKaiinFirstLoginFlg(boolean kyaKaiinFirstLoginFlg) {
		this.kyaKaiinFirstLoginFlg = kyaKaiinFirstLoginFlg;
	}

	/**
	 * @return noticeEveryFlg
	 */
	public boolean isNoticeEveryFlg() {
		return noticeEveryFlg;
	}

	/**
	 * @param noticeEveryFlg セットする noticeEveryFlg
	 */
	public void setNoticeEveryFlg(boolean noticeEveryFlg) {
		this.noticeEveryFlg = noticeEveryFlg;
	}

	/**
	 * @return kyaVisitAvg
	 */
	public Integer getKyaVisitAvg() {
		return kyaVisitAvg;
	}

	/**
	 * @param kyaVisitAvg セットする kyaVisitAvg
	 */
	public void setKyaVisitAvg(Integer kyaVisitAvg) {
		this.kyaVisitAvg = kyaVisitAvg;
	}

	/**
	 * @return kgkiNoticeItemValue
	 */
	public String getKgkiNoticeItemValue() {
		return kgkiNoticeItemValue;
	}

	/**
	 * @param kgkiNoticeItemValue セットする kgkiNoticeItemValue
	 */
	public void setKgkiNoticeItemValue(String kgkiNoticeItemValue) {
		this.kgkiNoticeItemValue = kgkiNoticeItemValue;
	}

	/**
	 * @return regKbn
	 */
	public String getRegKbn() {
		return regKbn;
	}

	/**
	 * @param regKbn セットする regKbn
	 */
	public void setRegKbn(String regKbn) {
		this.regKbn = regKbn;
	}

	/**
	 * @return kyaKarte
	 */
	public String getKyaKarte() {
		return kyaKarte;
	}

	/**
	 * @param kyaKarte セットする kyaKarte
	 */
	public void setKyaKarte(String kyaKarte) {
		this.kyaKarte = kyaKarte;
	}

	/**
	 * @return kyaPublicKaiinNo
	 */
	public String getKyaPublicKaiinNo() {
		return kyaPublicKaiinNo;
	}

	/**
	 * @param kyaPublicKaiinNo セットする kyaPublicKaiinNo
	 */
	public void setKyaPublicKaiinNo(String kyaPublicKaiinNo) {
		this.kyaPublicKaiinNo = kyaPublicKaiinNo;
	}

	/**
	 * @return kyaTempBirthday
	 */
	public Date getKyaTempBirthday() {
		return kyaTempBirthday;
	}

	/**
	 * @param kyaTempBirthday セットする kyaTempBirthday
	 */
	public void setKyaTempBirthday(Date kyaTempBirthday) {
		this.kyaTempBirthday = kyaTempBirthday;
	}

	/**
	 * @param kyaRegOfficeCd セットする kyaRegOfficeCd
	 */
	public void setKyaRegOfficeCd(Integer kyaRegOfficeCd) {
		this.kyaRegOfficeCd = kyaRegOfficeCd;
	}

	/**
	 * @return kyaRegOfficeCd
	 */
	public Integer getKyaRegOfficeCd() {
		return kyaRegOfficeCd;
	}

	/**
	 * @param kyaSimpleRegFlg セットする kyaSimpleRegFlg
	 */
	public void setKyaSimpleRegFlg(boolean kyaSimpleRegFlg) {
		this.kyaSimpleRegFlg = kyaSimpleRegFlg;
	}

	/**
	 * @return kyaSimpleRegFlg
	 */
	@Column("kya_simple_reg_flg")
	public boolean isKyaSimpleRegFlg() {
		return kyaSimpleRegFlg;
	}

	/**
	 * @return kyaDmFlg
	 */
	@Column("kya_dm_flg")
	public boolean isKyaDmFlg() {
		return kyaDmFlg;
	}

	/**
	 * @param kyaDmFlg セットする kyaDmFlg
	 */
	public void setKyaDmFlg(boolean kyaDmFlg) {
		this.kyaDmFlg = kyaDmFlg;
	}

	/**
	 * @param kyaCutAddressDsp2 セットする kyaCutAddressDsp2
	 */
	public void setKyaCutAddressDsp2(String kyaCutAddressDsp2) {
		this.kyaCutAddressDsp2 = kyaCutAddressDsp2;
	}

	/**
	 * @return kyaCutAddressDsp2
	 */
	public String getKyaCutAddressDsp2() {
		return kyaCutAddressDsp2;
	}

	/**
	 * @param kokyakuOfficeStr セットする kokyakuOfficeStr
	 */
	public void setKokyakuOfficeStr(String kokyakuOfficeStr) {
		this.kokyakuOfficeStr = kokyakuOfficeStr;
	}

	/**
	 * @return kokyakuOfficeStr
	 */
	public String getKokyakuOfficeStr() {
		return kokyakuOfficeStr;
	}

	/**
	 * @param kyaDouki セットする kyaDouki
	 */
	public void setKyaDouki(String kyaDouki) {
		this.kyaDouki = kyaDouki;
	}

	/**
	 * @return kyaDouki
	 */
	public String getKyaDouki() {
		return kyaDouki;
	}

	/**
	 * @param total セットする subtotal
	 */
	public void setTotal(Integer total) {
		this.total = total;
	}

	/**
	 * @return total
	 */
	public Integer getTotal() {
		return total;
	}

	/**
	 * @param kviVisitCount セットする kviVisitCount
	 */
	public void setKviVisitCount(Integer kviVisitCount) {
		this.kviVisitCount = kviVisitCount;
	}

	/**
	 * @return kviVisitCount
	 */
	public Integer getKviVisitCount() {
		return kviVisitCount;
	}

	/**
	 * @param kyaDoukiDisp セットする kyaDoukiDisp
	 */
	public void setKyaDoukiDisp(String kyaDoukiDisp) {
		this.kyaDoukiDisp = kyaDoukiDisp;
	}

	/**
	 * @return kyaDoukiDisp
	 */
	public String getKyaDoukiDisp() {
		return kyaDoukiDisp;
	}

	/**
	 * @return kyaDoukiDate
	 */
	@Column("kya_douki_date")
	public Timestamp getKyaDoukiDate() {
		return kyaDoukiDate;
	}

	/**
	 * @param kyaDoukiDate セットする kyaDoukiDate
	 */
	public void setKyaDoukiDate(Timestamp kyaDoukiDate) {
		this.kyaDoukiDate = kyaDoukiDate;
	}

	/**
	 * @return kyaPrimaryKokyakuCd
	 */
	@Column("kya_primary_kokyaku_cd")
	public String getKyaPrimaryKokyakuCd() {
		return this.kyaPrimaryKokyakuCd;
	}

	/**
	 * @param kyaPrimaryKokyakuCd セットする kyaPrimaryKokyakuCd
	 */
	public void setKyaPrimaryKokyakuCd(String kyaPrimaryKokyakuCd) {
		this.kyaPrimaryKokyakuCd = kyaPrimaryKokyakuCd;
	}

	/**
	 * @return selectionOrder
	 */
	public Integer getSelectionOrder() {
		return selectionOrder;
	}

	/**
	 * @param selectionOrder セットする selectionOrder
	 */
	public void setSelectionOrder(Integer selectionOrder) {
		this.selectionOrder = selectionOrder;
	}

	/**
	 * @return kyaBirthdayStr
	 */
	public String getKyaBirthdayStr() {
		return kyaBirthdayStr;
	}

	/**
	 * @param kyaBirthdayStr セットする kyaBirthdayStr
	 */
	public void setKyaBirthdayStr(String kyaBirthdayStr) {
		this.kyaBirthdayStr = kyaBirthdayStr;
	}

	/**
	 * 削除可否を取得する
	 * @return 削除可否
	 */
	public boolean getDeletable() {return deletable;}

	/**
	 * 削除可否を設定する
	 * @param deletable 削除可否
	 */
	public void setDeletable(boolean deletable) {this.deletable = deletable;}

	public String getMemberRankName() {
		return memberRankName;
	}

	public void setMemberRankName(String memberRankName) {
		this.memberRankName = memberRankName;
	}

	/**
	 * @return lmRegistDate
	 */
	@Column("lm_regist_date")
	public Timestamp getLmRegistDate() {
		return lmRegistDate;
	}

	/**
	 * @param lmRegistDate 設定する lmRegistDate
	 */
	public void setLmRegistDate(Timestamp lmRegistDate) {
		this.lmRegistDate = lmRegistDate;
	}

	public String getRezeptLinkKey() {
		return rezeptLinkKey;
	}

	public void setRezeptLinkKey(String rezeptLinkKey) {
		this.rezeptLinkKey = rezeptLinkKey;
	}

	/**
	 * @return lmAppUseFlag
	 */
	@Column("lm_app_use_flag")
	public Boolean getLmAppUseFlag() {
		return lmAppUseFlag;
	}

	/**
	 * @param lmAppUseFlag セットする lmAppUseFlag
	 */
	public void setLmAppUseFlag(Boolean lmAppUseFlag) {
		this.lmAppUseFlag = lmAppUseFlag;
	}

	/**
	 * @return kyaDummyFlag
	 */
	@Column("kya_dummy_flag")
	public boolean isKyaDummyFlag() {
		return kyaDummyFlag;
	}

	/**
	 * @param kyaDummyFlag セットする kyaDummyFlag
	 */
	public void setKyaDummyFlag(boolean kyaDummyFlag) {
		this.kyaDummyFlag = kyaDummyFlag;
	}

	/**
	 * @return patientRegistrationCardNumber
	 */
	@Column("patient_registration_card_number")
	public String getPatientRegistrationCardNumber() {
		return patientRegistrationCardNumber;
	}

	/**
	 * @param patientRegistrationCardNumber セットする patientRegistrationCardNumber
	 */
	public void setPatientRegistrationCardNumber(String patientRegistrationCardNumber) {
		this.patientRegistrationCardNumber = patientRegistrationCardNumber;
	}

	//ビューティーラッシュ add 2020/12/21 start
	/**
	 * get course
	 * @return
	 */
	@Column("course")
	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	@Column("charge_user_id")
	public String getChargeUserId() {
		return chargeUserId;
	}

	public void setChargeUserId(String chargeUserId) {
		this.chargeUserId = chargeUserId;
	}

	@Column("spa_user_id")
	public String getSpaUserId() {
		return spaUserId;
	}

	public void setSpaUserId(String spaUserId) {
		this.spaUserId = spaUserId;
	}

	@Column("shokaisya_cd")
	public Integer getShokaisyaCd() {
		return shokaisyaCd;
	}

	public void setShokaisyaCd(Integer shokaisyaCd) {
		this.shokaisyaCd = shokaisyaCd;
	}

	@Column("admission_date")
	public Date getAdmissionDate() {
		return admissionDate;
	}

	public void setAdmissionDate(Date admissionDate) {
		this.admissionDate = admissionDate;
	}

	@Column("experience_date")
	public Date getExperienceDate() {
		return experienceDate;
	}

	public void setExperienceDate(Date experienceDate) {
		this.experienceDate = experienceDate;
	}

	public String getChargeUserName() {
		return chargeUserName;
	}

	public void setChargeUserName(String chargeUserName) {
		this.chargeUserName = chargeUserName;
	}

	public String getSpaUserName() {
		return spaUserName;
	}

	public void setSpaUserName(String spaUserName) {
		this.spaUserName = spaUserName;
	}

	public String getShokaisyaName() {
		return shokaisyaName;
	}

	public void setShokaisyaName(String shokaisyaName) {
		this.shokaisyaName = shokaisyaName;
	}

	//ビューティーラッシュ add 2020/12/21 end

	//ビューティーラッシュ add 2021/02/08 start
	/**
	 *
	 * @return
	 */
	public boolean isSelectedCourseTicket() {
		return selectedCourseTicket;
	}

	/**
	 *
	 * @param selectedCourseTicket
	 */
	public void setSelectedCourseTicket(boolean selectedCourseTicket) {
		this.selectedCourseTicket = selectedCourseTicket;
	}

	/**
	 *
	 * @return
	 */
	public String getBloodType() {
		return bloodType;
	}

	/**
	 *
	 * @param bloodType
	 */
	public void setBloodType(String bloodType) {
		this.bloodType = bloodType;
	}

	/**
	 *
	 * @return
	 */
	public String getBloodtypeEtc() {
		return bloodtypeEtc;
	}

	/**
	 *
	 * @param bloodtypeEtc
	 */
	public void setBloodtypeEtc(String bloodtypeEtc) {
		this.bloodtypeEtc = bloodtypeEtc;
	}

	/**
	 *
	 * @return
	 */
	public String getContractCourseProductId() {
		return contractCourseProductId;
	}

	/**
	 *
	 * @param contractCourseProductId
	 */
	public void setContractCourseProductId(String contractCourseProductId) {
		this.contractCourseProductId = contractCourseProductId;
	}

	/**
	 *
	 * @return
	 */
	public String getFacePhotoSaveDestination() {
		return facePhotoSaveDestination;
	}

	/**
	 *
	 * @param facePhotoSaveDestination
	 */
	public void setFacePhotoSaveDestination(String facePhotoSaveDestination) {
		this.facePhotoSaveDestination = facePhotoSaveDestination;
	}
	//ビューティーラッシュ add 2021/02/08 end



	//added by amit for interview sheet questions customer data export
	/**
	 *
	 * @return grpOfficeCds
	 */
	public String getOfficeCds() {
		return officeCds;
	}

	/**
	 *
	 * @param grpOfficeCds
	 */
	public void setOfficeCds(String officeCds) {
		this.officeCds = officeCds;
	}

	/**
	 *
	 * @return grpOfficeNames
	 */
	public String getOfficeNames() {
		return officeNames;
	}

	/**
	 *
	 * @param grpOfficeNames
	 */
	public void setOfficeNames(String officeNames) {
		this.officeNames = officeNames;
	}

	/**
	 *
	 * @return grpOfficeCds
	 */
	public String getInterviewAnswerJSON() {
		return interviewAnswerJSON;
	}

	/**
	 *
	 * @param grpOfficeCds
	 */
	public void setInterviewAnswerJSON(String interviewAnswerJSON) {
		this.interviewAnswerJSON = interviewAnswerJSON;
	}

	/**
	 *
	 * @return last update date time
	 */
	public String getLastInputDateString() {
		return lastInputDateString;
	}

	/**
	 *
	 * @param last update date time
	 */
	public void setLastInputDateString(String lastInputDateString) {
		this.lastInputDateString = lastInputDateString;
	}

	//added by amit for interview sheet questions customer data export

	/**
	 * @return afmailFlg
	 */
	public boolean isAfmailFlg() {
		return afmailFlg;
	}

	/**
	 * @param afmailFlg セットする afmailFlg
	 */
	public void setAfmailFlg(boolean afmailFlg) {
		this.afmailFlg = afmailFlg;
	}

	/**
	 * @return nlmailFlg
	 */
	public boolean isNlmailFlg() {
		return nlmailFlg;
	}

	/**
	 * @param nlmailFlg セットする nlmailFlg
	 */
	public void setNlmailFlg(boolean nlmailFlg) {
		this.nlmailFlg = nlmailFlg;
	}

}
