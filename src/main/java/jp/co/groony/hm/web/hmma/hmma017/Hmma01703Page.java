/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import org.apache.commons.lang.ArrayUtils;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TextareaSeparatorCharacterConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.BarCodeRelationDto;
import jp.co.groony.hm.dto.DisKojinKokyakuItemDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupLinkDto;
import jp.co.groony.hm.dto.KokyakuKarteImagesDto;
import jp.co.groony.hm.dto.KokyakuMemberRankDto;
import jp.co.groony.hm.dto.KokyakuMileageDto;
import jp.co.groony.hm.dto.KokyakuRezeptDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.hm.web.hmma.hmma021.Hmma021E1Page;
import jp.co.groony.hm.web.hmma.logic.KarteLogic;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 顧客個人詳細
 * @author matuda
 *
 */
public class Hmma01703Page extends Hmma017Page{

	/**
	 * カルテ画像デフォルトイメージパス
	 */
	private static final String KARTE_DEFAULT_IMG_SRC = "../../../img/hmma017/ico_camera_noimage.png";

/*----------------------------------------------*/
/* FEJのためパスワード追加（後で消す）			*/
/*----------------------------------------------*/

	@PageScope
	public String kyaPass;

//	public boolean inputAblePass;


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01703";

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	@PageScope
	public String kokyakuGroupTub;
    /*----------------------------------------------*/
    /* 画面入力項目									*/
    /*----------------------------------------------*/

    /*----------------------------------------------*/
    /* 画面表示項目									*/
    /*----------------------------------------------*/

	/**
	 * タブ用顧客グループ
	 */
	@SubapplicationScope
	public List<KokyakuKanriGroupDto> kokyakuKanriGroupDtoItems;

	@SubapplicationScope
	public int kokyakuKanriGroupDtoIndex;

	/*----------------------------------------------*/
	/* 表示のみ										*/
	/*----------------------------------------------*/

	/**
	 * 郵便番号
	 */
	@PageScope
	public String kyaPostNo;
	/**
	 * 都道府県名
	 */
	@PageScope
	public String kyaAddDsp;
	/**
	 * 住所
	 */
	@PageScope
	public String kyaAddressDsp;
	/**
	 * 年代
	 */
	@PageScope
	public String kyaNendaiDsp;
	/**
	 * 勤務先郵便番号
	 */
	@PageScope
	public String kyaKinmuSakiPostDsp;
	/**
	 * 勤務先住所
	 */
	@PageScope
	public String kyaKinmuSakiAddDsp;
	/**
	 * 勤務先電話番号
	 */
	@PageScope
	public String kyaKinmuSakiTelDsp;
	/**
	 * 電話番号
	 */
	@PageScope
	public String kyaTelDsp;
	/**
	 * 携帯電話番号
	 */
	@PageScope
	public String kyaMTelDsp;
	/**
	 * FAX番号
	 */
	@PageScope
	public String kyaFaxDsp;
	/**
	 * 当社担当名
	 */
	@PageScope
	public String haUserName;
	/**
	 * メールアドレス区分
	 */
	@PageScope
	public String makKbn;
	/**
	 * メールアドレス区分名
	 */
	@PageScope
	public String makKbnDsp;
	/**
	 * 顧客グループリスト
	 */
	@PageScope
	public List<KokyakuKanriGroupLinkDto> kokyakuKanriGroupLinkItems;
	/**
	 * 顧客グループ名
	 */
	@PageScope
	public String kokyakuGroupName;
	/**
	 * 性別
	 */
	@PageScope
	public String kyaSexDsp;
	/**
	 * 血液型
	 */
	@PageScope
	public String kyaBtypeDsp;
	/**
	 * 職業
	 */
	@PageScope
	public String kyaSyokugyoDsp;
	/**
	 * DM宛先住所 個人：1　勤務先：2
	 */
	@PageScope
	public String dmAddressKbnDsp;
	/**
	 * 購入回数
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,##0")
	public Integer kyaVisitCount;
	/**
	 * 最新購入・来店日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp kyaLastPurchaseDate;
	/**
	 * 来店周期
	 */
	@PageScope
	public Integer kyaRaitenCycle;
	/**
	 * 支払額合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public BigDecimal kyaSalesTotal;
	/**
	 * 売掛金残高
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public BigDecimal kyaReceivableTotal;
	/**
	 * バーコード
	 */
	@PageScope
	public List<BarCodeRelationDto> barCodeRelationItems;
	/**
	 * 所属店舗リスト
	 */
	@PageScope
	public List<OfficeDto> kokyakuOfficeItems;
	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;
	/**
	 * 表示用店舗名
	 * 略称有り：略称表示/略称無し：店舗名表示
	 */
	@PageScope
	public String ofNameDisp;
	/**
	 * マイレージ詳細リンク
	 */
	@PageScope
	public String mileageLink;
	/**
	 * 初回来店動機(表示用)
	 */
	@PageScope
	public String kyaDoukiDisp;

	/**
	 * 初回来店動機登録日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp kyaDoukiDate;

	/**
	 * 会員ランク名
	 */
	@PageScope
	public String memberRankName;

	/**
	 * 会員有効期間（開始）
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doInsert")
	public Timestamp rankLimitStartDate;

	/**
	 * 会員有効期間（終了）
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doInsert")
	public Timestamp rankLimitEndDate;

	/**
	 *保険者情報の有無
	 */
	@PageScope
	public boolean insuranceFlg;
	/**
	 *保険開始日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp medicalDate;
	/**
	 *保険者番号
	 */
	@PageScope
	public String insuranceNumber;
	/**
	 *記号（暗号化した値で保存される）
	 */
	@PageScope
	public String insSymbol;
	/**
	 *番号（暗号化した値で保存される）
	 */
	@PageScope
	public String insNumber;
	/**
	 *保険 資格取得日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp licenseDate;
	/**
	 *保険 期限
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp licenseLimitDate;
	/**
	 *保険 事業所名
	 */
	@PageScope
	public String insOfficeName;
	/**
	 *保険 事業所住所
	 */
	@PageScope
	public String insOfficeAddress;
	/**
	 *保険 続柄（本人：1、家族：2、退職世帯主別/準世帯主：3）
	 */
	@PageScope
	public String relationshipKbnDsp;
	/**
	 *保険 負担割合（3割：1、未収10割：2、就学前2割：3、前期高齢1割：4、前期高齢2割：5、前期高齢3割：6、...
	 */
	@PageScope
	public String burdenRatioKbnDsp;
	/**
	 *被保険者・世帯主 名前（姓）
	 */
	@PageScope
	public String insuredNameSei;
	/**
	 *被保険者・世帯主 名前（名）
	 */
	@PageScope
	public String insuredNameMei;
	/**
	 *被保険者・世帯主 フリガナ
	 */
	@PageScope
	public String insuredNameKana;
	/**
	 *被保険者・世帯主 性別（男：1、女：2）
	 */
	@PageScope
	public String insuredGenderKbnDsp;
	/**
	 *被保険者・世帯主 郵便番号
	 */
	@PageScope
	public String insuredPostNo;
	/**
	 *被保険者・世帯主 都道府県コード
	 */
	@PageScope
	public String insuredAddCdDsp;
	/**
	 *被保険者・世帯主 住所１
	 */
	@PageScope
	public String insuredAddress1;
	/**
	 *被保険者・世帯主 住所２
	 */
	@PageScope
	public String insuredAddress2;
	/**
	 *被保険者・世帯主 住所３
	 */
	@PageScope
	public String insuredAddress3;
	/**
	 *被保険者・世帯主 電話番号
	 */
	@PageScope
	public String insuredTel;
	/**
	 *医療助成の有無
	 */
	@PageScope
	public boolean assistFlg;
	/**
	 *医療助成種別
	 */
	@PageScope
	public String assistType;
	/**
	 *医療助成 患者負担
	 */
	@PageScope
	public String assistBurdenRatio;
	/**
	 *医療助成 公費番号
	 */
	@PageScope
	public String assistPublicNumber;
	/**
	 *医療助成 市区町村
	 */
	@PageScope
	public String assistPublicName;
	/**
	 *医療助成 受給者番号
	 */
	@PageScope
	public String assistRecipientNumber;
	/**
	 *医療助成 開始日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp assistLicenseDate;
	/**
	 *医療助成 期限
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp assistLimitDate;

	/**
	 *保険者名
	 */
	@PageScope
	public String insuranceName;
	/**
	 *保険者種別
	 */
	@PageScope
	public String insuranceType;

	/**
	 *前回保険証切替指示日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp insuranceSwitchLastTime;
	/*----------------------------------------------*/
	/* ＤＢ項目										*/
	/*----------------------------------------------*/
	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaNameDsp;
	/**
	 * 顧客名
	 */
	@SubapplicationScope
	public String kyaName;
	/**
	 * フリガナ
	 */
	@SubapplicationScope
	public String kyaFurigana;
	/**
	 * 敬称
	 */
	@SubapplicationScope
	public String kyaKeisyo;
	/**
	 * 生年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Date kyaBirthday;
	/**
	 * ホームページURL
	 */
	@SubapplicationScope
	public String kyaHpUrl;
	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	public String kyaMailAddress;
	/**
	 * メルマガ/ステップメール購読フラグ
	 */
	@SubapplicationScope
	public boolean mgFlg;
	/**
	 * アフターフォローメール購読フラグ
	 */
	@SubapplicationScope
	public boolean afmailFlg;
	/**
	 * ニュースレター購読フラグ
	 */
	@SubapplicationScope
	public boolean nlmailFlg;
	/**
	 * LMアプリプッシュ通知対象フラグ
	 */
	@SubapplicationScope
	public boolean lmappPushFlg;
	/**
	 * アンケート通知フラグ
	 */
	@SubapplicationScope
	public boolean enqFlg;
	/**
	 * 会員番号
	 */
	@SubapplicationScope
	public String kyaKaiinNo;
	/**
	 * 勤務先名
	 */
	@SubapplicationScope
	public String kyaKinmuSakiMei;
	/**
	 * 部署名
	 */
	@SubapplicationScope
	public String kyaBsyo;
	/**
	 * 役職名
	 */
	@SubapplicationScope
	public String kyaYakusyoku;
	/**
	 * 連名１(姓)
	 */
	@SubapplicationScope
	public String kyaRenmei1Sei;
	/**
	 * 連名１(名)
	 */
	@SubapplicationScope
	public String kyaRenmei1Mei;
	/**
	 * 連名２(姓)
	 */
	@SubapplicationScope
	public String kyaRenmei2Sei;
	/**
	 * 連名２(名)
	 */
	@SubapplicationScope
	public String kyaRenmei2Mei;
	/**
	 * 連名３(姓)
	 */
	@SubapplicationScope
	public String kyaRenmei3Sei;
	/**
	 * 連名３(名)
	 */
	@SubapplicationScope
	public String kyaRenmei3Mei;
	/**
	 * 連名４(姓)
	 */
	@SubapplicationScope
	public String kyaRenmei4Sei;
	/**
	 * 連名４(名)
	 */
	@SubapplicationScope
	public String kyaRenmei4Mei;
	/**
	 * 備考
	 */
	@SubapplicationScope
	@TextareaSeparatorCharacterConverter
	public String kyaBikou;
	/**
	 * DM配信フラグ
	 */
	@SubapplicationScope
	public boolean kyaDmFlg;
	/**
	 * DM宛先住所 個人：1　勤務先：2
	 */
	@SubapplicationScope
	public String dmAddressKbn;
	/**
	 * DM宛先に勤務先名を表示フラグ
	 */
	@SubapplicationScope
	public boolean kyaKinmuSakiDmFlg;
	/**
	 * DM宛先に部署名を表示フラグ
	 */
	@SubapplicationScope
	public boolean kyaBsyoDmFlg;
	/**
	 * DM宛先に役職名を表示フラグ
	 */
	@SubapplicationScope
	public boolean kyaYakusyokuDmFlg;
	/**
	 * 登録日付
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * 累計ポイント
	 */
	@SubapplicationScope
	public Integer kyaPoint;

	/**
	 * カルテ
	 */
	@SubapplicationScope
	@TextareaSeparatorCharacterConverter
	public String kyaKarte;

	/**
	 * 公開会員番号
	 */
	@SubapplicationScope
	public String kyaPublicKaiinNo;

	/**
	 * バーコード
	 */
	@PageScope
	public String manufacturerPartNumber;

	/**
	 * LMアプリ使用可能フラグ
	 */
	@SubapplicationScope
	public boolean lmAppUseFlag;

	/**
	 * ダミー顧客フラグ
	 */
	@SubapplicationScope
	public boolean kyaDummyFlag;

	/**
	 * 診察券番号
	 */
	@SubapplicationScope
	public String patientRegistrationCardNumber;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客情報（更新用）
	 */
	@SubapplicationScope
	public KokyakuDto kyaDtoForUpd;

	/**
	 * 用途別顧客情報表示項目(個人）DTO
	 */
	@PageScope
	public DisKojinKokyakuItemDto itemDto;

	/**
	 * 顧客コード
	 */
	@SubapplicationScope
	public Integer kokyakuCd;

	/**
	 * 顧客管理グループリンク情報（更新用）
	 */
	@SubapplicationScope
	public List<KokyakuKanriGroupLinkDto> kkglDtoForUpd;

	/**
	 * 顧客カルテ画像ファイル名1
	 */
	@SubapplicationScope
	public String karteImageFileName1;

	/**
	 * 顧客カルテ画像ファイル名2
	 */
	@SubapplicationScope
	public String karteImageFileName2;

	/**
	 * 顧客カルテ画像ファイル名3
	 */
	@SubapplicationScope
	public String karteImageFileName3;

	/**
	 * 顧客カルテ画像ファイル名4
	 */
	@SubapplicationScope
	public String karteImageFileName4;

	/**
	 * 顧客カルテ画像ファイル名5
	 */
	@SubapplicationScope
	public String karteImageFileName5;

	/**
	 * 顧客カルテ画像ファイル名6
	 */
	@SubapplicationScope
	public String karteImageFileName6;

	/**
	 * 顧客カルテ画像名1
	 */
	@SubapplicationScope
	public String karteImageName1;

	/**
	 * 顧客カルテ画像名2
	 */
	@SubapplicationScope
	public String karteImageName2;

	/**
	 * 顧客カルテ画像名3
	 */
	@SubapplicationScope
	public String karteImageName3;

	/**
	 * 顧客カルテ画像名4
	 */
	@SubapplicationScope
	public String karteImageName4;

	/**
	 * 顧客カルテ画像名5
	 */
	@SubapplicationScope
	public String karteImageName5;

	/**
	 * 顧客カルテ画像名6
	 */
	@SubapplicationScope
	public String karteImageName6;

	/**
	 * 顧客カルテ画像アップロードフラグ1
	 */
	@PageScope
	public boolean uplKarteImageFileFlg1;
	/**
	 * 顧客カルテ画像アップロードフラグ2
	 */
	@PageScope
	public boolean uplKarteImageFileFlg2;
	/**
	 * 顧客カルテ画像アップロードフラグ3
	 */
	@PageScope
	public boolean uplKarteImageFileFlg3;
	/**
	 * 顧客カルテ画像アップロードフラグ4
	 */
	@PageScope
	public boolean uplKarteImageFileFlg4;
	/**
	 * 顧客カルテ画像アップロードフラグ5
	 */
	@PageScope
	public boolean uplKarteImageFileFlg5;
	/**
	 * 顧客カルテ画像アップロードフラグ6
	 */
	@PageScope
	public boolean uplKarteImageFileFlg6;

	/**
	 * 顧客カルテ画像1
	 */
	@PageScope
	public UploadedFile karteImageFile1;
	/**
	 * 顧客カルテ画像2
	 */
	@PageScope
	public UploadedFile karteImageFile2;
	/**
	 * 顧客カルテ画像3
	 */
	@PageScope
	public UploadedFile karteImageFile3;
	/**
	 * 顧客カルテ画像4
	 */
	@PageScope
	public UploadedFile karteImageFile4;
	/**
	 * 顧客カルテ画像5
	 */
	@PageScope
	public UploadedFile karteImageFile5;
	/**
	 * 顧客カルテ画像6
	 */
	@PageScope
	public UploadedFile karteImageFile6;

	/**
	 * 顧客カルテ画像番号1
	 */
	@SubapplicationScope
	public Integer krtImageNo1;

	/**
	 * 顧客カルテ画像番号2
	 */
	@SubapplicationScope
	public Integer krtImageNo2;

	/**
	 * 顧客カルテ画像番号3
	 */
	@SubapplicationScope
	public Integer krtImageNo3;

	/**
	 * 顧客カルテ画像番号4
	 */
	@SubapplicationScope
	public Integer krtImageNo4;

	/**
	 * 顧客カルテ画像番号5
	 */
	@SubapplicationScope
	public Integer krtImageNo5;

	/**
	 * 顧客カルテ画像番号6
	 */
	@SubapplicationScope
	public Integer krtImageNo6;

	/**
	 * 顧客カルテ画像削除フラグ1
	 */
	@PageScope
	public boolean delKarteImageFileFlg1;
	/**
	 * 顧客カルテ画像削除フラグ2
	 */
	@PageScope
	public boolean delKarteImageFileFlg2;
	/**
	 * 顧客カルテ画像削除フラグ3
	 */
	@PageScope
	public boolean delKarteImageFileFlg3;
	/**
	 * 顧客カルテ画像削除フラグ4
	 */
	@PageScope
	public boolean delKarteImageFileFlg4;
	/**
	 * 顧客カルテ画像削除フラグ5
	 */
	@PageScope
	public boolean delKarteImageFileFlg5;
	/**
	 * 顧客カルテ画像削除フラグ6
	 */
	@PageScope
	public boolean delKarteImageFileFlg6;

	/**
	 * カルテ画像描画エリア1
	 */
	@PageScope
	public String karteImageBox1;
	/**
	 * カルテ画像描画エリア2
	 */
	@PageScope
	public String karteImageBox2;
	/**
	 * カルテ画像描画エリア3
	 */
	@PageScope
	public String karteImageBox3;
	/**
	 * カルテ画像描画エリア4
	 */
	@PageScope
	public String karteImageBox4;
	/**
	 * カルテ画像描画エリア5
	 */
	@PageScope
	public String karteImageBox5;
	/**
	 * カルテ画像描画エリア6
	 */
	@PageScope
	public String karteImageBox6;

//	/**
//	 * ＰＯＳ管理システム情報
//	 */
//	@PageScope
//	public PosSystemManageDto posSysDto;

	/**
	 * LiveMembers 登録済フラグ
	 */
	@PageScope
	public boolean liveMembersRegisterFlag;

	/**
	 * LiveMembers 登録URL
	 */
	@PageScope
	public String liveMembersRegisterUrl;

	/**
	 * LiveMembers ログインURL
	 */
	@PageScope
	public String liveMembersLoginUrl;

	/**
	 * 有効機能
	 */
	@PageScope
	public String[] appFunctionCds;

	/**
	 * マイレージ 一覧
	 */
	@SubapplicationScope
	public List<KokyakuMileageDto> kmMileageItems;

	/**
	 * 施術履歴画面の戻り先
	 */
	@SubapplicationScope
	public Class<?> hmma01797BackPage;

	/**
	 * Live Membersアプリ利用状況確認画面の戻り先
	 */
	@SubapplicationScope
	public Class<?> hmma01713BackPage;

	/**
	 * セルフ属性登録店舗名
	 */
	@PageScope
	public String selfRegistrationOfficeName;
	/**
	 * セルフ属性登録URL
	 */
	@PageScope
	public String selfRegistrationUrl;

	/**
	 * コースチケット履歴画面
	 */
	@SubapplicationScope
	public Class<?> hmma01711BackPage;

	/**
	 * チャージチケット履歴画面
	 */
	@SubapplicationScope
	public Class<?> hmma017D1BackPage;

	//ビューティーラッシュ add 2020/12/21 start
	/**
	 * Course tickets goods_id
	 */
	@SubapplicationScope
	public String course;

	/**
	 * Charge staff
	 */
	@SubapplicationScope
	public String chargeUserId;

	/**
	 * Spa staff
	 */
	@SubapplicationScope
	public String spaUserId;

	/**
	 * Referral customer
	 */
	@SubapplicationScope
	public Integer shokaisyaCd;

	/**
	 * Registration date for referral
	 */
	@SubapplicationScope
	public Date admissionDate;

	/**
	 * End date for referral
	 */
	@SubapplicationScope
	public Date experienceDate;

	@PageScope
	public String chargeUserName;

	@PageScope
	public String spaUserName;

	@SubapplicationScope
	public String shokaisyaName;

	@PageScope
	public String admissionDateDisp;

	@PageScope
	public String experienceDateDisp;

	//ビューティーラッシュ add 2020/12/21 end
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客編集（個人）ボタンの権限フラグ
	 */
	@PageScope
	public boolean doHmma01705999AuthFlg;
	/**
	 * ホームページリンクフラグ
	 */
	@PageScope
	public boolean goKyaHpUrlFlg;

	/**
	 * POSを使用しているかどうかフラグ
	 */
	@PageScope
	public boolean doPosUseFlg;

	/**
	 * 顧客グループ項目の編集有効
	 */
	@PageScope
	public boolean itemAble;

	/**
	 * メルマガ用表示フラグ（購読メルマガリンクの表示）
	 */
	@PageScope
	public boolean mgDspFlg;

	/**
	 * メルマガ用表示フラグ（配信履歴リンクの表示）
	 */
	@PageScope
	public boolean mgSendDspFlg;

	/**
	 * 購入用表示フラグ
	 */
	@PageScope
	public boolean salesDspFlg;

	/**
	 * コースチケット用表示フラグ
	 */
	@PageScope
	public boolean ticketsDspFlg;

	/**
	 * チャージチケット用表示フラグ
	 */
	@PageScope
	public boolean chargeDspFlg;

	/**
	 * カルテ編集の権限フラグ
	 */
	@PageScope
	public boolean doKarteEditFlg;

	/**
	 * クレジットカード消込用表示フラグ
	 */
	@PageScope
	public boolean crDspFlg;

	/**
	 * 所属店舗顧客検索フラグ
	 */
	@PageScope
	public boolean kokyakuOfficeSearchFlag;

	/**
	 * 電子カルテ権限フラグ
	 */
	@PageScope
	public boolean karteAuthFlg;

	/**
	 * 顧客管理編集権限フラグ
	 */
	@PageScope
	public boolean authKokyakuEdit;

	/**
	 * 売上管理閲覧権限フラグ
	 */
	@PageScope
	public boolean authUriageBrowse;

	/**
	 * 会員ランク機能フラグ
	 */
	@PageScope
	public boolean customizeMemberRankFlg;

	/**
	 * 会員ランク 有効期間表示有無
	 */
	@PageScope
	public boolean rankLimitDspFlg;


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

	/**
	* ダミー顧客フラグ表示
	*/
	@PageScope
	public boolean dummyflagDisp;

	/*----------------------------------------------*/
	/* 用途別情報表示項目フラグ						*/
	/*----------------------------------------------*/
	/**
	 * 顧客グループ表示フラグ
	 */
	@PageScope
	public boolean dkoKokyakuGrp;

	/**
	 * 登録日付表示フラグ
	 */
	@PageScope
	public boolean dkoRegDate;

	/**
	 * 担当表示フラグ（当社担当）
	 */
	@PageScope
	public boolean dkoTantou;

	/**
	 * 氏名表示フラグ
	 */
	@PageScope
	public boolean dkoName;

	/**
	 * フリガナ表示フラグ
	 */
	@PageScope
	public boolean dkoFurigana;

	/**
	 * 敬称表示フラグ
	 */
	@PageScope
	public boolean dkoKeisyo;

	/**
	 * 性別表示フラグ
	 */
	@PageScope
	public boolean dkoSex;

	/**
	 * 血液型表示フラグ
	 */
	@PageScope
	public boolean dkoBType;

	/**
	 * 郵便番号表示フラグ
	 */
	@PageScope
	public boolean dkoPostNo;

	/**
	 * 都道府県表示フラグ
	 */
	@PageScope
	public boolean dkoAdd;

	/**
	 * 住所表示フラグ
	 */
	public boolean dkoAddress;

	/**
	 * 生年月日表示フラグ
	 */
	@PageScope
	public boolean dkoBirthday;

	/**
	 * 電話番号表示フラグ
	 */
	public boolean dkoTel;

	/**
	 * 携帯電話番号表示フラグ
	 */
	@PageScope
	public boolean dkoMTel;

	/**
	 * FAX番号表示フラグ
	 */
	public boolean dkoFax;

	/**
	 * ホームページURL表示フラグ
	 */
	@PageScope
	public boolean dkoHpUrl;

	/**
	 * メールアドレス表示フラグ
	 */
	@PageScope
	public boolean dkoMailAddress;

	/**
	 * 会員番号表示フラグ
	 */
	@PageScope
	public boolean dkoKaiinNo;

	/**
	 * 職業表示フラグ
	 */
	@PageScope
	public boolean dkoSyokugyo;

	/**
	 * 勤務先名表示フラグ
	 */
	@PageScope
	public boolean dkoKinmuSakiMei;

	/**
	 * 部署名表示フラグ
	 */
	@PageScope
	public boolean dkoBusyo;

	/**
	 * 役職表示フラグ
	 */
	@PageScope
	public boolean dkoYakus;

	/**
	 * 勤務先住所表示フラグ
	 */
	@PageScope
	public boolean dkoKinmuSakiAdd;

	/**
	 * 勤務先電話番号表示フラグ
	 */
	@PageScope
	public boolean dkoKinmuSakiTel;

	/**
	 * 備考表示フラグ
	 */
	@PageScope
	public boolean dkoBikou;

	/**
	 * 来店周期表示フラグ
	 */
	@PageScope
	public boolean dkoRaitenCycle;

	/**
	 * 支払額合計表示フラグ
	 */
	@PageScope
	public boolean dkoSalesTotal;

	/*----------------------------------------------*/
	/* 項目notNull表示フラグ						*/
	/*----------------------------------------------*/
	/**
	 * 当社担当名
	 */
	@PageScope
	public boolean haUserNameDspFlg;
	/**
	 * フリガナ
	 */
	@PageScope
	public boolean kyaFuriganaDspFlg;
	/**
	 * 敬称
	 */
	@PageScope
	public boolean kyaKeisyoDspFlg;
	/**
	 * 性別
	 */
	@PageScope
	public boolean kyaSexDspFlg;
	/**
	 * 血液型
	 */
	@PageScope
	public boolean kyaBtypeDspFlg;
	/**
	 * 住所（郵便番号・都道府県・住所）
	 */
	@PageScope
	public boolean kyaAddressDspFlg;
	/**
	 * 生年月日
	 */
	@PageScope
	public boolean kyaBirthdayDspFlg;
	/**
	 * 年代
	 */
	@PageScope
	public boolean kyaNendaiDspFlg;
	/**
	 * 電話番号
	 */
	@PageScope
	public boolean kyaTelDspFlg;
	/**
	 * 携帯電話番号
	 */
	@PageScope
	public boolean kyaMTelDspFlg;
	/**
	 * FAX番号
	 */
	@PageScope
	public boolean kyaFaxDspFlg;
	/**
	 * ホームページURL
	 */
	@PageScope
	public boolean kyaHpUrlDspFlg;
	/**
	 * メールアドレス
	 */
	@PageScope
	public boolean kyaMailAddressDspFlg;
	/**
	 * メールアドレス区分名
	 */
	@PageScope
	public boolean makKbnDspFlg;
	/**
	 * 顧客グループリスト
	 */
	@PageScope
	public boolean kokyakuKanriGroupDspFlg;
	/**
	 * メルマガ購読フラグ
	 */
	@PageScope
	public boolean mgFlgDspFlg;
	/**
	 * アンケート通知フラグ
	 */
	@PageScope
	public boolean enqFlgDspFlg;
	/**
	 * 会員番号
	 */
	@PageScope
	public boolean kyaKaiinNoDspFlg;
	/**
	 * 職業
	 */
	@PageScope
	public boolean kyaSyokugyoDspFlg;
	/**
	 * 勤務先名
	 */
	@PageScope
	public boolean kyaKinmuSakiMeiDspFlg;
	/**
	 * 部署名
	 */
	@PageScope
	public boolean kyaBsyoDspFlg;
	/**
	 * 役職名
	 */
	@PageScope
	public boolean kyaYakusyokuDspFlg;
	/**
	 * 勤務先電話番号
	 */
	@PageScope
	public boolean kyaKinmuSakiTelDspFlg;
	/**
	 * 勤務先住所(郵便番号住所)
	 */
	@PageScope
	public boolean kyaKinmuSakiAddDspFlg;
	/**
	 * 連名１(姓/名)
	 */
	@PageScope
	public boolean kyaRenmei1DspFlg;
	/**
	 * 連名２(姓/名)
	 */
	@PageScope
	public boolean kyaRenmei2DspFlg;
	/**
	 * 連名３(姓/名)
	 */
	@PageScope
	public boolean kyaRenmei3DspFlg;
	/**
	 * 連名４(姓/名)
	 */
	@PageScope
	public boolean kyaRenmei4DspFlg;
	/**
	 * 購入回数
	 */
	@PageScope
	public boolean kyaVisitCountDspFlg;
	/**
	 * 最新購入・来店日
	 */
	@PageScope
	public boolean kyaLastPurchaseDateDspFlg;
	/**
	 * 累計ポイント
	 */
	@PageScope
	public boolean kyaPointDspFlg;
	/**
	 * 備考
	 */
	@PageScope
	public boolean kyaBikouDspFlg;
	/**
	 * DM配信フラグ
	 */
	@PageScope
	public boolean kyaDmFlgDspFlg;
	/**
	 * DM宛先住所 個人：1　勤務先：2
	 */
	@PageScope
	public boolean dmAddressKbnDspFlg;
	/**
	 * DM宛先表示フラグ（勤務先・部署・役職名）
	 */
	@PageScope
	public boolean kyaDmAitesakiDspFlg;

	/**
	 * メール配信対象除外フラグ
	 */
	@PageScope
	public boolean sendMailJyogaiFlg;

	/**
	 * 来店周期表示フラグ
	 */
	@PageScope
	public boolean kyaRaitenCycleFlg;

	/**
	 * 支払額合計表示フラグ
	 */
	@PageScope
	public boolean kyaSalesTotalFlg;

	/**
	 * 売掛金残高表示フラグ
	 */
	@PageScope
	public boolean kyaReceivableTotalDspFlg;

	/*----------------------------------------------*/
	/* 他機能連携									*/
	/*----------------------------------------------*/
	/**
	 * クレジットカード消込引渡し会員特定ID（
	 */
	@RedirectScope
	public String kyaKokyakuCdFor021E1;
	/**
	 * POS SYSTEM MANAGE情報
	 */
	@SubapplicationScope
	public PosSystemManageCompanyDto posSystemManageCompanyDto;

	@SubapplicationScope
	public boolean posUsed;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01703Logic hmma01703Logic;

	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;

	/**
	 * 電子カルテ用共通ロジック
	 */
	public transient KarteLogic karteLogic;
	//ビューティーラッシュ add 2021/02/08 start
	@PageScope
	public boolean isvisible;
	//ビューティーラッシュ add 2021/02/08 end
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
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
	 * 変更画面遷移
	 * @return
	 */
	public Class<?> doHmma01705() {

		//変更画面に遷移
		return Hmma01705Page.class;
	}

	/**
	 * 電子カルテ画面遷移
	 * @return
	 */
	public Class<?> doHmma01709() {
		return Hmma01709Page.class;
	}

	//t.minamikawa
	/**
	 * クレジットカード消込画面遷移
	 * @return
	 */
	public Class<?> doHmma021E1() {

		this.kyaKokyakuCdFor021E1 = this.kokyakuCd.toString();

		//クレジットカード消込画面に遷移
		return Hmma021E1Page.class;
	}

	/**
	 * Live Members利用状況確認画面
	 * @return
	 */
	public Class<?> doHmma01713() {
		this.hmma01713BackPage = Hmma01703Page.class;
		//Live Members利用状況確認画面に遷移
		return Hmma01713Page.class;
	}


	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException,Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//画面入力パラメータチェック
		if(null == this.kokyakuCd) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//顧客情報の取得
		kyaDtoForUpd = this.hmma01703Logic.getKokyakuDspData(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
		//初回来店動機の取得
		kyaDtoForUpd.setKyaDoukiDisp(this.hmma01703Logic.getRaitenDoukiDisp(this.getHansokuUserDto().getCompanyCd(), kyaDtoForUpd.getKyaDouki()));
		//初回来店動機登録日
		this.kyaDoukiDate = this.kyaDtoForUpd.getKyaDoukiDate();
		//顧客管理グループリンク情報の取得
		kkglDtoForUpd = this.hmma01703Logic.getKokyakuKanriGropupLinkData(this.kokyakuCd);
		loadKarteImage();

		//顧客グループのタブ表示用
		kokyakuKanriGroupDtoItems = this.hmma01703Logic.getKokyakuGrpTub(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);

//		//ＰＯＳシステム管理取得
//		this.posSysDto = this.hmma01703Logic.getPosSystemManage(this.hansokuUserDto.getCompanyCd());

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma01703Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

		//カルテ編集権限があるか
		this.doKarteEditFlg = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_KOKYAKU, HmConst.FUNC_CD_KOKYAKU_EDIT);

		//初期表示基本情報
		this.doKihon();

		// 表示データ取得
		this.kmMileageItems = this.hmma01703Logic.getKmMileageItems(this, 0, 0);

		// マイレージのリンク文字列を設定
		this.setMileageDetailsSrc();

		//ページにセット
		this.setPageInfo();

		//顧客グループ項目の編集権限（とりあえずはFEJのみで利用可、最終的には全ての会社で使う
		itemAble = this.hmma01703Logic.isItemAble(this.hansokuUserDto.getCompanyCd());

		//顧客グループタブの選択を初期化
       	selKokyakuGroupCode = null;

		//FEJのためパスワード追加
//		this.inputAblePass = hmma01703Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd());
//		if (this.inputAblePass) {
			this.kyaPass = this.kyaDtoForUpd.getKyaPass();
//		}

		if (kyaDtoForUpd.getKyaPass() != null && !"".equals(kyaDtoForUpd.getKyaPass())) {
			this.liveMembersRegisterFlag = true;
			this.liveMembersLoginUrl = this.hmCommonLogic.getLiveMembersLoginUrl(kyaDtoForUpd.getCompanyCd(), kyaDtoForUpd.getKokyakuCd());
		} else {
			this.liveMembersRegisterFlag = false;
			//所属店舗グループ内の一番小さいオフィスコードを取得
			this.liveMembersRegisterUrl = this.hmma01703Logic.getLiveMembersRegisterUrl(kyaDtoForUpd.getCompanyCd(), kyaDtoForUpd.getKyaKaiinNo(), this.hansokuUserDto.getTenpoGroupNo());
		}

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma01703Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

        // バーコード
        this.barCodeRelationItems = this.hmma01703Logic.barCodeRelationDao.selectAllByKokyakuCd(kyaDtoForUpd.getCompanyCd(), kyaDtoForUpd.getKokyakuCd(), 5);

        this.kokyakuOfficeSearchFlag = this.hmma01703Logic.isKokyakuOfficeSearchFlag(this.getHansokuUserDto().getCompanyCd());
		this.kokyakuOfficeItems = this.officeDao.selectByKomKokyakuCd(kyaDtoForUpd.getCompanyCd(), kyaDtoForUpd.getKokyakuCd());

		//セルフ属性登録店舗
		OfficeDto selfRegistrationOffice = this.hmma01703Logic.getSelfRegistrationOffice(this.getHansokuUserDto(), this.kyaDtoForUpd);

		//セルフ属性登録URL
		if(selfRegistrationOffice != null){
			this.selfRegistrationOfficeName = selfRegistrationOffice.getOfNameDisp();
			this.selfRegistrationUrl = this.hmProp.rPropStr( HmConst.HMML_WEBAPP_ROOT_PROPKEY ) + "view/hmml/hmml011/hmml01100.html" +
					"?companyCd=" + this.getHansokuUserDto().getCompanyCd().toString() +
					"&officeCd=" + selfRegistrationOffice.getOfficeCd().toString() +
					"&kokyakuCd=" + this.kokyakuCd.toString();
		}else{
			this.selfRegistrationOfficeName = null;
			this.selfRegistrationUrl = null;
		}


        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();
        if (this.customizeMemberRankFlg) {

        	KokyakuMemberRankDto kokyakuMemberRankDto = this.hmma01703Logic.getKokyakuMemberRankDto(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
        	if (kokyakuMemberRankDto != null) {

				//会員ランク名
				this.memberRankName = kokyakuMemberRankDto.getMemberRankName();
				//有効期間
				if (kokyakuMemberRankDto.isMemberRankLimitFlg()) {
					//会員有効期間（開始）
					this.rankLimitStartDate = kokyakuMemberRankDto.getRankLimitStartDate();
					//会員有効期間（終了）
					this.rankLimitEndDate = kokyakuMemberRankDto.getRankLimitEndDate();
				} else {
					this.rankLimitStartDate = null;
					this.rankLimitEndDate = null;
				}

				//有効期間表示有無
				if (this.rankLimitStartDate != null && this.rankLimitEndDate != null) {
					this.rankLimitDspFlg = true;
				} else {
					this.rankLimitDspFlg = false;
				}
        	}
        }

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;

        	//顧客 他社レセコン連携 保険情報
        	this.setKokyakuRezept();
        }

		//ダミー顧客フラグ表示
		this.dummyflagDisp = this.isDummyflagDisp();

		return null;
	}

	/**
	 * 顧客カルテ画像の取得
	 */
	private void loadKarteImage() {
		List<KokyakuKarteImagesDto> karteImageItems = this.hmma01703Logic.getKokyakuKarteImages(this.kokyakuCd);
		this.karteImageFileName1 = karteImageItems.get(0).getFileName();
		this.karteImageFileName2 = karteImageItems.get(1).getFileName();
		this.karteImageFileName3 = karteImageItems.get(2).getFileName();
		this.karteImageFileName4 = karteImageItems.get(3).getFileName();
		this.karteImageFileName5 = karteImageItems.get(4).getFileName();
		this.karteImageFileName6 = karteImageItems.get(5).getFileName();
		this.karteImageName1 = karteImageItems.get(0).getImageName();
		this.karteImageName2 = karteImageItems.get(1).getImageName();
		this.karteImageName3 = karteImageItems.get(2).getImageName();
		this.karteImageName4 = karteImageItems.get(3).getImageName();
		this.karteImageName5 = karteImageItems.get(4).getImageName();
		this.karteImageName6 = karteImageItems.get(5).getImageName();
		this.uplKarteImageFileFlg1 = false;
		this.uplKarteImageFileFlg2 = false;
		this.uplKarteImageFileFlg3 = false;
		this.uplKarteImageFileFlg4 = false;
		this.uplKarteImageFileFlg5 = false;
		this.uplKarteImageFileFlg6 = false;
		this.delKarteImageFileFlg1 = false;
		this.delKarteImageFileFlg2 = false;
		this.delKarteImageFileFlg3 = false;
		this.delKarteImageFileFlg4 = false;
		this.delKarteImageFileFlg5 = false;
		this.delKarteImageFileFlg6 = false;
		this.krtImageNo1 = karteImageItems.get(0).getKrtImageNo();
		this.krtImageNo2 = karteImageItems.get(1).getKrtImageNo();
		this.krtImageNo3 = karteImageItems.get(2).getKrtImageNo();
		this.krtImageNo4 = karteImageItems.get(3).getKrtImageNo();
		this.krtImageNo5 = karteImageItems.get(4).getKrtImageNo();
		this.krtImageNo6 = karteImageItems.get(5).getKrtImageNo();
		this.karteImageBox1 = getKarteImageBoxSrc(1, this.karteImageFileName1, this.uplKarteImageFileFlg1);
		this.karteImageBox2 = getKarteImageBoxSrc(2, this.karteImageFileName2, this.uplKarteImageFileFlg2);
		this.karteImageBox3 = getKarteImageBoxSrc(3, this.karteImageFileName3, this.uplKarteImageFileFlg3);
		this.karteImageBox4 = getKarteImageBoxSrc(4, this.karteImageFileName4, this.uplKarteImageFileFlg4);
		this.karteImageBox5 = getKarteImageBoxSrc(5, this.karteImageFileName5, this.uplKarteImageFileFlg5);
		this.karteImageBox6 = getKarteImageBoxSrc(6, this.karteImageFileName6, this.uplKarteImageFileFlg6);
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//ページにセット
		this.setPageInfo();

		//権限設定
		this.setAuthority();

		return null;
	}


	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo(){

		//顧客情報ページにセット
		this.kyaPostNo = this.kyaDtoForUpd.getKyaPostNo();
		this.kyaAddDsp = this.kyaDtoForUpd.getKyaAddDsp();
		this.kyaAddressDsp = this.kyaDtoForUpd.getKyaAddressDsp();
		this.kyaNendaiDsp = this.kyaDtoForUpd.getKyaNendaiDsp();
		this.kyaKinmuSakiPostDsp = this.kyaDtoForUpd.getKyaKinmuSakiPostDsp();
		this.kyaKinmuSakiAddDsp = this.kyaDtoForUpd.getKyaKinmuSakiAddDsp();
		this.kyaKinmuSakiTelDsp = this.kyaDtoForUpd.getKyaKinmuSakiTelDsp();
		this.kyaTelDsp = this.kyaDtoForUpd.getKyaTelDsp();
		this.kyaMTelDsp = this.kyaDtoForUpd.getKyaMTelDsp();
		this.kyaFaxDsp = this.kyaDtoForUpd.getKyaFaxDsp();
		this.haUserName = this.kyaDtoForUpd.getHaUserName();
		this.makKbn = this.kyaDtoForUpd.getMakKbn();
		this.makKbnDsp = this.kyaDtoForUpd.getMakKbnDsp();
		this.kyaDoukiDisp = this.kyaDtoForUpd.getKyaDoukiDisp();


		// 顧客グループ
		this.kokyakuKanriGroupLinkItems = this.kkglDtoForUpd;

		this.kyaSexDsp = this.kyaDtoForUpd.getKyaSexDsp();
		this.kyaBtypeDsp = this.kyaDtoForUpd.getKyaBtypeDsp();
		this.kyaSyokugyoDsp = this.kyaDtoForUpd.getKyaSyokugyoDsp();
		this.kyaNameDsp = this.kyaDtoForUpd.getKyaNameDsp();
		this.kyaName = this.kyaDtoForUpd.getKyaNameDsp();		//「null null」回避の為kyaNameDspをセット
		this.kyaFurigana = this.kyaDtoForUpd.getKyaFurigana();
		this.kyaKeisyo = this.kyaDtoForUpd.getKyaKeisyo();
		this.kyaBirthday = this.kyaDtoForUpd.getKyaBirthday();
		this.kyaHpUrl = this.kyaDtoForUpd.getKyaHpUrl();
		this.kyaMailAddress = this.kyaDtoForUpd.getKyaMailAddress();
		this.mgFlg = this.kyaDtoForUpd.isMgFlg();
		this.afmailFlg = this.kyaDtoForUpd.isAfmailFlg();
		this.nlmailFlg = this.kyaDtoForUpd.isNlmailFlg();
		this.lmappPushFlg = this.kyaDtoForUpd.isLmappPushFlg();
		this.enqFlg = this.kyaDtoForUpd.isEnqFlg();
		this.kyaKaiinNo = this.kyaDtoForUpd.getKyaKaiinNo();
		this.kyaKinmuSakiMei = this.kyaDtoForUpd.getKyaKinmuSakiMei();
		this.kyaBsyo = this.kyaDtoForUpd.getKyaBsyo();
		this.kyaYakusyoku = this.kyaDtoForUpd.getKyaYakusyoku();
		this.kyaRenmei1Sei = this.kyaDtoForUpd.getKyaRenmei1Sei();
		this.kyaRenmei1Mei = this.kyaDtoForUpd.getKyaRenmei1Mei();
		this.kyaRenmei2Sei = this.kyaDtoForUpd.getKyaRenmei2Sei();
		this.kyaRenmei2Mei = this.kyaDtoForUpd.getKyaRenmei2Mei();
		this.kyaRenmei3Sei = this.kyaDtoForUpd.getKyaRenmei3Sei();
		this.kyaRenmei3Mei = this.kyaDtoForUpd.getKyaRenmei3Mei();
		this.kyaRenmei4Sei = this.kyaDtoForUpd.getKyaRenmei4Sei();
		this.kyaRenmei4Mei = this.kyaDtoForUpd.getKyaRenmei4Mei();
		this.kyaVisitCount = this.kyaDtoForUpd.getKyaVisitCount();
		this.kyaLastPurchaseDate = this.kyaDtoForUpd.getKyaLastPurchaseDate();
		this.kyaBikou = this.kyaDtoForUpd.getKyaBikou();
		this.dmAddressKbn = this.kyaDtoForUpd.getDmAddressKbn();
		this.kyaDmFlg = this.kyaDtoForUpd.isKyaDmFlg();
		this.kyaKinmuSakiDmFlg = this.kyaDtoForUpd.isKyaKinmuSakiDmFlg();
		this.kyaBsyoDmFlg = this.kyaDtoForUpd.isKyaBsyoDmFlg();
		this.kyaYakusyokuDmFlg = this.kyaDtoForUpd.isKyaYakusyokuDmFlg();
		this.regDate = this.kyaDtoForUpd.getRegDate();
		this.kyaPoint = this.hmma01703Logic.getKokyakuPoint(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
		this.kyaKarte = this.kyaDtoForUpd.getKyaKarte();
		this.kyaPublicKaiinNo = this.kyaDtoForUpd.getKyaPublicKaiinNo();
		this.lmAppUseFlag = this.kyaDtoForUpd.getLmAppUseFlag();
		this.kyaDummyFlag = this.kyaDtoForUpd.isKyaDummyFlag();
		this.patientRegistrationCardNumber = this.kyaDtoForUpd.getPatientRegistrationCardNumber();

		if( !GrStr.isBlank(this.kyaHpUrl) )this.goKyaHpUrlFlg = true;
		if( HmConst.DM_KYA_ADD_KBN_KOJIN.equals(this.dmAddressKbn) )this.dmAddressKbnDsp = "個人";
		if( HmConst.DM_KYA_ADD_KBN_KINMU.equals(this.dmAddressKbn) )this.dmAddressKbnDsp = "勤務先";

		//メール送信対象からの除外表示
   	   	int limitErrCnt = this.hmCommonLogic.getIntegerParam( null, null, "err.mail.limit.count" );

		if ((!this.mgFlg || !this.enqFlg) && this.kyaDtoForUpd.getKyaMailSendErrorCount() >= limitErrCnt) {
			this.sendMailJyogaiFlg = true;
		} else {
			this.sendMailJyogaiFlg = false;
		}

		if (this.doPosUseFlg) {
    		//来店周期
    		kyaRaitenCycle = this.kyaDtoForUpd.getKyaVisitAvg();
		}

		//クレジットカード消込用表示
		this.crDspFlg = this.hmma01703Logic.getCardReconciliationUse(this.hansokuUserDto.getCompanyCd());

		//null項目チェック
		this.notNulFlgSet();
		//ビューティーラッシュ add 2020/12/21 start
		this.chargeUserId =  this.kyaDtoForUpd.getChargeUserId();
		this.spaUserId = this.kyaDtoForUpd.getSpaUserId();
		this.course = this.kyaDtoForUpd.getCourse();
		this.chargeUserName = this.kyaDtoForUpd.getChargeUserName();
		this.spaUserName = this.kyaDtoForUpd.getSpaUserName();
		this.shokaisyaName = this.kyaDtoForUpd.getShokaisyaName();
		this.admissionDate =  this.kyaDtoForUpd.getAdmissionDate();
		this.experienceDate  = this.kyaDtoForUpd.getExperienceDate();
		this.admissionDateDisp = this.setDateDisp(this.admissionDate);
		this.experienceDateDisp = this.setDateDisp(this.experienceDate);
		//ビューティーラッシュ add 2020/12/21 end
		//ビューティーラッシュ add 2021/02/08 start
		this.isvisible = this.isCustomerBeautyRashi();
		//ビューティーラッシュ add 2021/02/08 end

	}

	/**
	 * 項目表示フラグセット
	 */
	public void setDispFlg(){

		//項目表示フラグセット
		this.dkoKokyakuGrp = this.itemDto.isDkoKokyakuGrp();
		this.dkoRegDate = this.itemDto.isDkoRegDate();
		this.dkoTantou = this.itemDto.isDkoTantou();
		this.dkoName = this.itemDto.isDkoName();
		this.dkoFurigana = this.itemDto.isDkoFurigana();
		this.dkoKeisyo = this.itemDto.isDkoKeisyo();
		this.dkoSex = this.itemDto.isDkoSex();
		this.dkoBType = this.itemDto.isDkoBType();
		this.dkoPostNo = this.itemDto.isDkoPostNo();
		this.dkoAdd = this.itemDto.isDkoAdd();
		this.dkoAddress = this.itemDto.isDkoAddress();
		this.dkoBirthday = this.itemDto.isDkoBirthday();
		this.dkoTel = this.itemDto.isDkoTel();
		this.dkoMTel = this.itemDto.isDkoMTel();
		this.dkoFax = this.itemDto.isDkoFax();
		this.dkoHpUrl = this.itemDto.isDkoHpUrl();
		this.dkoMailAddress = this.itemDto.isDkoMailAddress();
		this.dkoKaiinNo = this.itemDto.isDkoKaiinNo();
		this.dkoSyokugyo = this.itemDto.isDkoSyokugyo();
		this.dkoKinmuSakiMei = this.itemDto.isDkoKinmuSakiMei();
		this.dkoBusyo = this.itemDto.isDkoBusyo();
		this.dkoYakus = this.itemDto.isDkoYakus();
		this.dkoKinmuSakiAdd = this.itemDto.isDkoKinmuSakiAdd();
		this.dkoKinmuSakiTel = this.itemDto.isDkoKinmuSakiTel();
		this.dkoBikou = this.itemDto.isDkoBikou();
		this.dkoRaitenCycle = this.itemDto.isDkoRaitenCycle();
		this.dkoSalesTotal = this.itemDto.isDkoSalesTotal();

	}

	/**
	 * 基本情報表示
	 * @return
	 */
	public Class<?> doKihon(){

		//ページにセット
		this.setPageInfo();

		//全項目表示
		this.itemDto = this.hmma01703Logic.itemAllTrue(this);

		this.ticketsDspFlg = true;

		//件数取得
		int ticketsCnt = hmma01703Logic.getSalesCancelCourseTicketsCount(getHansokuUserDto().getCompanyCd(),kyaKaiinNo);
		if (ticketsCnt == 0) {
			this.ticketsDspFlg = false;
		}

		// チャージチケット件数取得
		this.chargeDspFlg = (hmma01703Logic.getChargeTicketsCount(getHansokuUserDto().getCompanyCd(), kyaKaiinNo) > 0);

//		//購入表示項目取得
//		DisKojinKokyakuItemDto posItemDto = this.hmma01703Logic.getDipItem(
//				this.hansokuUserDto.getCompanyCd(),
//				HmConst.INIT_KOKYAKU_YOUTO_URIAGE);
//		if (posItemDto != null) {
//    		itemDto.setDkoRaitenCycle(posItemDto.isDkoRaitenCycle());
//    		itemDto.setDkoSalesTotal(posItemDto.isDkoSalesTotal());
//		}

		if (this.doPosUseFlg) {
    		this.kyaSalesTotal =
    			this.hmma01703Logic.getKyaSalesTotal(this.hansokuUserDto.getCompanyCd(), this.kyaDtoForUpd.getKyaKaiinNo());
    		this.kyaReceivableTotal =
    			this.hmma01703Logic.getKyaReceivableTotal(this.hansokuUserDto.getCompanyCd(), this.kyaDtoForUpd.getKyaKaiinNo());
		}

		//表示項目セット
		this.setDispFlg();

		return null;
	}

	/**
	 * 顧客グループタブ項目
	 * @return
	 */
	public Class<?> doHmma01793() {

		if (kokyakuKanriGroupDtoItems != null && kokyakuKanriGroupDtoItems.size() > 0) {
        	selKokyakuGroupCode = kokyakuKanriGroupDtoItems.get(kokyakuKanriGroupDtoIndex).getKokyakuGroupCode();
    		return Hmma01793Page.class;
		} else {
			return null;
		}
	}

	/**
	 * 顧客グループタブ項目
	 * @return
	 */
	public Class<?> doHmma01710() {

		return Hmma01710Page.class;
	}

	/**
	 * 施術履歴画面へ遷移
	 * @return
	 */
	public Class<?> doHmma01797() {
		this.hmma01797BackPage = Hmma01703Page.class;
    	return Hmma01797Page.class;
	}

	/**
	 * コースチケット履歴画面遷移
	 * @return
	 */
	public Class<?> doHmma01711() {
		this.hmma01711BackPage = Hmma01703Page.class;
		return Hmma01711Page.class;
	}

	/**
	 * チャージチケット履歴画面遷移
	 * @return
	 */
	public Class<?> doHmma017D1() {
		this.hmma017D1BackPage = Hmma01703Page.class;
		return Hmma017D1Page.class;
	}

	/**
	 * notNullフラグセット
	 */
	public void notNulFlgSet(){

		//当社担当名
		if(!GrStr.isBlank(this.haUserName)){
			this.haUserNameDspFlg = true;
		}else{
			this.haUserNameDspFlg = false;
		}
		//フリガナ
		if(!GrStr.isBlank(this.kyaFurigana)){
			this.kyaFuriganaDspFlg = true;
		}else{
			this.kyaFuriganaDspFlg = false;
		}
		//敬称
		if(!GrStr.isBlank(this.kyaKeisyo)){
			this.kyaKeisyoDspFlg = true;
		}else{
			this.kyaKeisyoDspFlg = false;
		}
		//性別
		if(!GrStr.isBlank(this.kyaSexDsp)){
			this.kyaSexDspFlg = true;
		}else{
			this.kyaSexDspFlg = false;
		}
		//血液型
		if(!GrStr.isBlank(this.kyaBtypeDsp)){
			this.kyaBtypeDspFlg = true;
		}else{
			this.kyaBtypeDspFlg = false;
		}
		//郵便番号・都道府県・住所
		if( !GrStr.isBlank(this.kyaPostNo) || !GrStr.isBlank(this.kyaAddDsp) || !GrStr.isBlank(this.kyaAddressDsp)){
			this.kyaAddressDspFlg = true;
		}else{
			this.kyaAddressDspFlg = false;
		}
		//生年月日
		if(null != this.kyaBirthday){
			this.kyaBirthdayDspFlg = true;
		}else{
			this.kyaBirthdayDspFlg = false;
		}
		//年代
		if(!GrStr.isBlank(this.kyaNendaiDsp)){
			this.kyaNendaiDspFlg = true;
		}else{
			this.kyaNendaiDspFlg = false;
		}
		//電話番号
		if(!GrStr.isBlank(this.kyaTelDsp)){
			this.kyaTelDspFlg = true;
		}else{
			this.kyaTelDspFlg = false;
		}
		//携帯電話番号
		if(!GrStr.isBlank(this.kyaMTelDsp)){
			this.kyaMTelDspFlg = true;
		}else{
			this.kyaMTelDspFlg = false;
		}
		//FAX番号
		if(!GrStr.isBlank(this.kyaFaxDsp)){
			this.kyaFaxDspFlg = true;
		}else{
			this.kyaFaxDspFlg = false;
		}
		//ホームページURL
		if(!GrStr.isBlank(this.kyaHpUrl)){
			this.kyaHpUrlDspFlg = true;
		}else{
			this.kyaHpUrlDspFlg = false;
		}
		//メールアドレス
		if(!GrStr.isBlank(this.kyaMailAddress)){
			this.kyaMailAddressDspFlg = true;
		}else{
			this.kyaMailAddressDspFlg = false;
		}
		//メールアドレス区分名
		if(!GrStr.isBlank(this.makKbnDsp)){
			this.makKbnDspFlg = true;
		}else{
			this.makKbnDspFlg = false;
		}
		//顧客グループリスト
		if( 0 < this.kkglDtoForUpd.size() ){
			this.kokyakuKanriGroupDspFlg = true;
		}else{
			this.kokyakuKanriGroupDspFlg = false;
		}
		//メルマガ購読フラグ(必須boolean)
		this.mgFlgDspFlg = true;
		//アンケート通知フラグ(必須boolean)
		this.enqFlgDspFlg = true;
		//会員番号
		if(!GrStr.isBlank(this.kyaPublicKaiinNo)){
			this.kyaKaiinNoDspFlg = true;
		}else{
			this.kyaKaiinNoDspFlg = false;
		}
		//職業
		if(!GrStr.isBlank(this.kyaSyokugyoDsp)){
			this.kyaSyokugyoDspFlg = true;
		}else{
			this.kyaSyokugyoDspFlg = false;
		}
		//勤務先名
		if(!GrStr.isBlank(this.kyaKinmuSakiMei)){
			this.kyaKinmuSakiMeiDspFlg = true;
		}else{
			this.kyaKinmuSakiMeiDspFlg = false;
		}
		//部署名
		if(!GrStr.isBlank(this.kyaBsyo)){
			this.kyaBsyoDspFlg = true;
		}else{
			this.kyaBsyoDspFlg = false;
		}
		//役職名
		if(!GrStr.isBlank(this.kyaYakusyoku)){
			this.kyaYakusyokuDspFlg = true;
		}else{
			this.kyaYakusyokuDspFlg = false;
		}
		//勤務先電話番号
		if(!GrStr.isBlank(this.kyaKinmuSakiTelDsp)){
			this.kyaKinmuSakiTelDspFlg = true;
		}else{
			this.kyaKinmuSakiTelDspFlg = false;
		}
		//勤務先　郵便番号・住所
		if( !GrStr.isBlank(this.kyaKinmuSakiPostDsp) || !GrStr.isBlank(this.kyaKinmuSakiAddDsp) ){
			this.kyaKinmuSakiAddDspFlg = true;
		}else{
			this.kyaKinmuSakiAddDspFlg = false;
		}
		//連名１(姓/名)
		if( !GrStr.isBlank(this.kyaRenmei1Sei) || !GrStr.isBlank(this.kyaRenmei1Mei) ){
			this.kyaRenmei1DspFlg = true;
		}else{
			this.kyaRenmei1DspFlg = false;
		}
		//連名２(姓/名)
		if( !GrStr.isBlank(this.kyaRenmei2Sei) || !GrStr.isBlank(this.kyaRenmei2Mei) ){
			this.kyaRenmei2DspFlg = true;
		}else{
			this.kyaRenmei2DspFlg = false;
		}
		//連名３(姓/名)
		if( !GrStr.isBlank(this.kyaRenmei3Sei) || !GrStr.isBlank(this.kyaRenmei3Mei) ){
			this.kyaRenmei3DspFlg = true;
		}else{
			this.kyaRenmei3DspFlg = false;
		}
		//連名４姓/名)
		if( !GrStr.isBlank(this.kyaRenmei4Sei) || !GrStr.isBlank(this.kyaRenmei4Mei) ){
			this.kyaRenmei4DspFlg = true;
		}else{
			this.kyaRenmei4DspFlg = false;
		}
		//購入回数
		if( null != this.kyaVisitCount){
			this.kyaVisitCountDspFlg = true;
		}else{
			this.kyaVisitCountDspFlg = false;
		}
		//最新購入・来店日
		if(null != this.kyaLastPurchaseDate){
			this.kyaLastPurchaseDateDspFlg = true;
		}else{
			this.kyaLastPurchaseDateDspFlg = false;
		}
		//累計ポイント (ＰＯＳ管理TBLのポイントシステム有効を確認)
//		if(  null != this.posSysDto && this.posSysDto.isPsmPointActive()){
//			this.kyaPointDspFlg = true;
//			//累計ポイントnullチェック
//			if( null == this.kyaPoint )this.kyaPoint = 0;
//
//		}else{
//			this.kyaPointDspFlg = false;
//		}
		this.kyaPointDspFlg = this.hmma01703Logic.getPointActive(this.hansokuUserDto.getCompanyCd());
		if (this.kyaPointDspFlg && null == this.kyaPoint ) this.kyaPoint = 0;

		//備考
		if( !GrStr.isBlank(this.kyaBikou)){
			this.kyaBikouDspFlg = true;
		}else{
			this.kyaBikouDspFlg = false;
		}
		//DM配信フラグ(必須boolean)
		this.kyaDmFlgDspFlg = true;
		//DM宛先住所(必須項目)
		this.dmAddressKbnDspFlg = true;
		//DM宛先表示フラグ
		if( kyaKinmuSakiDmFlg || kyaBsyoDmFlg || kyaYakusyokuDmFlg ){
			this.kyaDmAitesakiDspFlg = true;
		}else{
			this.kyaDmAitesakiDspFlg = false;
		}
		//来店周期
		if( null != this.kyaRaitenCycle ){
			this.kyaRaitenCycleFlg = true;
		}else{
			this.kyaRaitenCycleFlg = false;
		}
		//支払額合計
		if( null != this.kyaSalesTotal ){
			this.kyaSalesTotalFlg = true;
		}else{
			this.kyaSalesTotalFlg = false;
		}
		//売掛金残高
		if( null != this.kyaReceivableTotal ){
			this.kyaReceivableTotalDspFlg = true;
		}else{
			this.kyaReceivableTotalDspFlg = false;
		}
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma01703Page.class;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 権限設定
	 */
	public void setAuthority(){

		super.setAuthority();

		//編集ボタン権限
		this.doHmma01705999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01705-999");

		//メルマガ用表示
		this.mgDspFlg = this.hmma01703Logic.getDspRole(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_MM);
		if (mgDspFlg) {

			//購読メルマガ件数
    		List<String> tkbnList = new ArrayList<String>();
    		tkbnList.add(HmConst.MG_TARGETKBN_FORMREGIST);
    		int mgCnt = this.hmma01703Logic.getMailMagazineLisCnt(this.hansokuUserDto.getCompanyCd(), this.kokyakuCd, tkbnList);
    		if (mgCnt == 0) {
    			mgDspFlg = false;
    		}
    		//メルマガ配信履歴件数
    		int mgSendCnt = this.mailMagazineLogic.sendMgRirekiCnt(this.getHansokuUserDto().getCompanyCd(), kokyakuCd);
    		if (mgSendCnt == 0) {
    			mgSendDspFlg = false;
    		} else {
    			mgSendDspFlg = true;
    		}
		}

		// 電子カルテ権限の判定
//		boolean isKarteUsed = this.hmma01703Logic.getDspRole(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto
//				.getCompanyCd(), HmConst.SERVICE_CD_TABLET);

		this.salesDspFlg = true;

		this.posUsed = true;

//		if (isKarteUsed) {
//
//			// 電子カルテのサービス権限の詳細をチェックする
//			boolean isKarteAuthFlg = this.karteLogic.isHaveAuthority(this.hansokuUserDto.getTenpoGroupNo(),
//					HmConst.SERVICE_CD_TABLET);
//
//			if (isKarteAuthFlg) {
//
//				// 電子カルテ単独の権限の場合
//				int res = this.karteLogic.getPosUnUsed(this.hansokuUserDto.getTenpoGroupNo());
//
//				if (this.kokyakuOfficeItems.size() == res) {
//					// 所属店舗が全部電子カルテを使っていなかったら電子カルテ用の履歴を表示
//					this.posUsed = false;
//				}
//			}
//		}

		if (this.posUsed) {
			// 全件数取得
			int salesCnt = this.hmma01703Logic.getSalesAllCount(this.hansokuUserDto.getCompanyCd(), this.kyaDtoForUpd
					.getKyaKaiinNo());
			if (salesCnt == 0) {
				this.salesDspFlg = false;
			}

		} else {

			// 件数が0の場合は出さない
			int count = this.hmma01703Logic.getKarteCuount(this.hansokuUserDto.getCompanyCd(), this.kyaDtoForUpd
					.getKyaKaiinNo());

			if (count == 0) {
				this.salesDspFlg = false;
			}
		}

		this.karteAuthFlg = this.hmma01703Logic.getDspRole(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto
				.getCompanyCd(), HmConst.SERVICE_CD_TABLET);

		//顧客管理編集権限取得
		this.authKokyakuEdit = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_KOKYAKU, HmConst.FUNC_CD_KOKYAKU_EDIT);

		//売上管理閲覧権限取得
		this.authUriageBrowse = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_URIAGE, HmConst.FUNC_CD_URIAGE_READ);

	}

	/**
	 * ＨＰアドレスリンクgoKyaHpUrl
	 * get + 先頭大文字にしてId名　＋Href
	 */
	public String getGoKyaHpUrlHref() {
		return this.kyaHpUrl;
	}


	/**
	 * 住所表示フラグ
	 */
	public boolean isDkoAddressAll() {

		return this.dkoPostNo && this.dkoAdd && this.dkoAddress;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * 顧客グループタブオンクリックイベント
	 * @return
	 */
	public String getkokyakuGroupTubOnclick() {

		//自画面以外はオンクリック可能
		if (selKokyakuGroupCode != null && kokyakuKanriGroupDtoItems != null && kokyakuKanriGroupDtoItems.size() > 0) {

        	Integer tubKGrpCd = kokyakuKanriGroupDtoItems.get(kokyakuKanriGroupDtoIndex).getKokyakuGroupCode();
			if (tubKGrpCd.compareTo(selKokyakuGroupCode) == 0) {
				return "";
			}
		}
		return 	"linkSubmit('includeChildBody:hmma01703Form:kokyakuKanriGroupDtoItems:" + this.kokyakuKanriGroupDtoIndex + ":doHmma01793');";
	}

	/**
	 * 顧客グループタブ選択の有無表示
	 * @return
	 */
	public String getkokyakuGroupTubClass() {

		//自画面の場合タブの色を変える
		if (selKokyakuGroupCode != null && kokyakuKanriGroupDtoItems != null && kokyakuKanriGroupDtoItems.size() > 0) {

        	Integer tubKGrpCd = kokyakuKanriGroupDtoItems.get(kokyakuKanriGroupDtoIndex).getKokyakuGroupCode();
			if (tubKGrpCd.compareTo(selKokyakuGroupCode) == 0) {
				return "stay";
			}
		}
		return "";
	}

	/**
	 * メールアドレス区分の画像
	 * @return
	 */
	public String getMakKbnImgSrc() {

		if (kyaMailAddressDspFlg) {
			if (HmConst.MAK_KBN_PC.equals(makKbn)) {
				return "../../../img/hmma/icon/pc.png";
			} else {
				return "../../../img/hmma/icon/mobile.png";
			}
		}
		return "";
	}

	/**
	 * 顧客名の有無
	 * @return
	 */
	public boolean isNullNameValue() {

		if (GrStr.isBlank(kyaName)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * カルテの表示有無
	 * @return
	 */
	public boolean isDspKyaKarte() {

		if (doPosUseFlg && !GrStr.isBlank(kyaKarte)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * メールアドレスmailto
	 * @return
	 */
	public String getKyaMailAddressMailToHref() {

		if (kyaMailAddressDspFlg) {
			return "mailto:" + kyaMailAddress;
		}
		return "";
	}

	/**
	 * 会員番号の有無
	 * @return
	 */
	public boolean isBlankKyaKaiinNo() {

		if (GrStr.isBlank(this.kyaPublicKaiinNo)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 会員募集設定の有効
	 * @return
	 */
	public boolean isKaiinBosyu() {

		if (ArrayUtils.indexOf(appFunctionCds, HmConst.APP_FUNCTION_CTRL_KAIIN_BOSYU) >= 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * カルテ画像1をアップロードする
	 * @return
	 * @throws Exception
	 */
	public Class<?> doKarteImageUpLoad1() throws Exception {

		if(null == this.karteImageFile1) return null;
		String filename = this.hmma01703Logic.getSaveFileName(GrFile.getFileName(this.karteImageFile1.getName()), 1);
		this.delKarteImageFileFlg1 = false;
		this.uplKarteImageFileFlg1 =
			this.hmma01703Logic.uploadKarteImageFile(this.karteImageFile1, getKarteImageFolderPath(true, true), filename);

		this.karteImageFileName1 = filename;
		this.karteImageBox1 = getKarteImageBoxSrc(1, this.karteImageFileName1, this.uplKarteImageFileFlg1);
		return null;
	}

	/**
	 * カルテ画像2をアップロードする
	 * @return
	 * @throws Exception
	 */
	public Class<?> doKarteImageUpLoad2() throws Exception {
		if(null == this.karteImageFile2) return null;
		String filename = this.hmma01703Logic.getSaveFileName(GrFile.getFileName(this.karteImageFile2.getName()), 2);
		this.delKarteImageFileFlg2 = false;
		this.uplKarteImageFileFlg2
			= this.hmma01703Logic.uploadKarteImageFile(this.karteImageFile2, getKarteImageFolderPath(true, true), filename);
		this.karteImageFileName2 = filename;
		this.karteImageBox2 = getKarteImageBoxSrc(2, this.karteImageFileName2, this.uplKarteImageFileFlg2);
		return null;
	}

	/**
	 * カルテ画像3をアップロードする
	 * @return
	 * @throws Exception
	 */
	public Class<?> doKarteImageUpLoad3() throws Exception {
		if(null == this.karteImageFile3) return null;
		String filename = this.hmma01703Logic.getSaveFileName(GrFile.getFileName(this.karteImageFile3.getName()), 3);
		this.delKarteImageFileFlg3 = false;
		this.uplKarteImageFileFlg3
			= this.hmma01703Logic.uploadKarteImageFile(this.karteImageFile3, getKarteImageFolderPath(true, true), filename);
		this.karteImageFileName3 = filename;
		this.karteImageBox3 = getKarteImageBoxSrc(3, this.karteImageFileName3, this.uplKarteImageFileFlg3);
		return null;
	}

	/**
	 * カルテ画像4をアップロードする
	 * @return
	 * @throws Exception
	 */
	public Class<?> doKarteImageUpLoad4() throws Exception {
		if(null == this.karteImageFile4) return null;
		String filename = this.hmma01703Logic.getSaveFileName(GrFile.getFileName(this.karteImageFile4.getName()), 4);
		this.delKarteImageFileFlg4 = false;
		this.uplKarteImageFileFlg4
			= this.hmma01703Logic.uploadKarteImageFile(this.karteImageFile4, getKarteImageFolderPath(true, true), filename);
		this.karteImageFileName4 = filename;
		this.karteImageBox4 = getKarteImageBoxSrc(4, this.karteImageFileName4, this.uplKarteImageFileFlg4);
		return null;
	}

	/**
	 * カルテ画像5をアップロードする
	 * @return
	 * @throws Exception
	 */
	public Class<?> doKarteImageUpLoad5() throws Exception {
		if(null == this.karteImageFile5) return null;
		String filename = this.hmma01703Logic.getSaveFileName(GrFile.getFileName(this.karteImageFile5.getName()), 5);
		this.delKarteImageFileFlg5 = false;
		this.uplKarteImageFileFlg5
			= this.hmma01703Logic.uploadKarteImageFile(this.karteImageFile5, getKarteImageFolderPath(true, true), filename);
		this.karteImageFileName5 = filename;
		this.karteImageBox5 = getKarteImageBoxSrc(5, this.karteImageFileName5, this.uplKarteImageFileFlg5);
		return null;
	}

	/**
	 * カルテ画像6をアップロードする
	 * @return
	 * @throws Exception
	 */
	public Class<?> doKarteImageUpLoad6() throws Exception {
		if(null == this.karteImageFile6) return null;
		String filename = this.hmma01703Logic.getSaveFileName(GrFile.getFileName(this.karteImageFile6.getName()), 6);
		this.delKarteImageFileFlg6 = false;
		this.uplKarteImageFileFlg6
			= this.hmma01703Logic.uploadKarteImageFile(this.karteImageFile6, getKarteImageFolderPath(true, true), filename);
		this.karteImageFileName6 = filename;
		this.karteImageBox6 = getKarteImageBoxSrc(6, this.karteImageFileName6, this.uplKarteImageFileFlg6);
		return null;
	}

	/**
	 * カルテ画像の存在チェック
	 * @param filename
	 * @return
	 */
	private Boolean isExistKarteImage(String filename, boolean uploadImgFlg) {

		StringBuffer sbFullPath = new StringBuffer();
		if(null == filename) return false;

		String folderPath = getKarteImageFolderPath(uploadImgFlg, true);
		if(null == folderPath) return false;
		sbFullPath.append(folderPath);
		sbFullPath.append(filename);

		return GrFile.isExistFile(sbFullPath.toString());
	}

	/**
	 * カルテ画像フォルダのパスを取得する
	 * @return
	 */
	private String getKarteImageFolderPath(boolean uploadImgFlg, boolean isFull) {
		try {
			StringBuffer sbFullPath = new StringBuffer();
			if(isFull) {
				sbFullPath.append(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
				sbFullPath.append(File.separator);
			}
			sbFullPath.append(HmConst.COMPANY_FOLDER_NAME);
			sbFullPath.append(File.separator);
			sbFullPath.append(this.getHansokuUserDto().getCompanyCd());
			sbFullPath.append(File.separator);
			sbFullPath.append(HmConst.KKANRI_FOLDER_NAME);
			sbFullPath.append(File.separator);
			sbFullPath.append(HmConst.KOKYAKU_KARTE_FOLDER_NAME);
			sbFullPath.append(File.separator);
			String kokyakuFolder = String.format("%06d", this.kokyakuCd / HmConst.KOKYAKU_KARTE_SEPARATE_SIZE);
			sbFullPath.append(kokyakuFolder);
			sbFullPath.append(File.separator);
			sbFullPath.append(this.kokyakuCd);
			sbFullPath.append(File.separator);
			if(uploadImgFlg) {
				sbFullPath.append(HmConst.TEMP_FOLDER_NAME);
				sbFullPath.append(File.separator);
			}
			return sbFullPath.toString();
		} catch (IOException e) {
			return null;
		}
	}

	/**
	 * カルテ画像のソースを取得する
	 * @param filename
	 * @param flag
	 * @return
	 */
	private String getKarteImageSrc(String filename, boolean flag) {
		String src = KARTE_DEFAULT_IMG_SRC;
		if(isExistKarteImage(filename, flag)) {
			String folderPath = getKarteImageFolderPath(flag, false);
			folderPath = folderPath.replace(File.separator, "/");
			StringBuffer sbSrc = new StringBuffer();
			sbSrc.append("hmma017A5.html?printType=");
			sbSrc.append(HmConst.PRINT_TYPE_BINARY );
			sbSrc.append("&dataPath=");
			sbSrc.append(folderPath);
			sbSrc.append(filename);
			sbSrc.append("&newwindow=true");
			src = sbSrc.toString();
		}
		return src;
	}

	/**
	 * 画像登録
	 * @return
	 * @throws Exception
	 */
	public Class<?> doRegistKarteImage() throws Exception {

		this.hmma01703Logic.doRegistKarteImage(this
				, getKarteImageFolderPath(true, true)
				, getKarteImageFolderPath(false, true));

		this.loadKarteImage();

		return null;
	}

	/**
	 * カルテ画像削除1
	 * @return
	 * @throws Exception
	 */
	public Class<?> doDeleteKarte1() throws Exception {
		if(null != karteImageFileName1) {
			this.uplKarteImageFileFlg1 = false;
			this.delKarteImageFileFlg1 = true;
			this.karteImageFile1 = null;
			this.karteImageFileName1 = null;
			this.karteImageName1 = null;
			this.karteImageBox1 = getKarteImageBoxSrc(1, this.karteImageFileName1, this.uplKarteImageFileFlg1);
		}
		return null;
	}

	/**
	 * カルテ画像削除2
	 * @return
	 * @throws Exception
	 */
	public Class<?> doDeleteKarte2() throws Exception {
		if(null != karteImageFileName2) {
			this.uplKarteImageFileFlg2 = false;
			this.delKarteImageFileFlg2 = true;
			this.karteImageFile2 = null;
			this.karteImageFileName2 = null;
			this.karteImageName2 = null;
			this.karteImageBox2 = getKarteImageBoxSrc(2, this.karteImageFileName2, this.uplKarteImageFileFlg2);
		}
		return null;
	}

	/**
	 * カルテ画像削除3
	 * @return
	 * @throws Exception
	 */
	public Class<?> doDeleteKarte3() throws Exception {
		if(null != karteImageFileName3) {
			this.uplKarteImageFileFlg3 = false;
			this.delKarteImageFileFlg3 = true;
			this.karteImageFile3 = null;
			this.karteImageFileName3 = null;
			this.karteImageName3 = null;
			this.karteImageBox3 = getKarteImageBoxSrc(3, this.karteImageFileName3, this.uplKarteImageFileFlg3);
		}
		return null;
	}

	/**
	 * カルテ画像削除4
	 * @return
	 * @throws Exception
	 */
	public Class<?> doDeleteKarte4() throws Exception {
		if(null != karteImageFileName4) {
			this.uplKarteImageFileFlg4 = false;
			this.delKarteImageFileFlg4 = true;
			this.karteImageFile4 = null;
			this.karteImageFileName4 = null;
			this.karteImageName4 = null;
			this.karteImageBox4 = getKarteImageBoxSrc(4, this.karteImageFileName4, this.uplKarteImageFileFlg4);
		}
		return null;
	}

	/**
	 * カルテ画像削除5
	 * @return
	 * @throws Exception
	 */
	public Class<?> doDeleteKarte5() throws Exception {
		if(null != karteImageFileName5) {
			this.uplKarteImageFileFlg5 = false;
			this.delKarteImageFileFlg5 = true;
			this.karteImageFile5 = null;
			this.karteImageFileName5 = null;
			this.karteImageName5 = null;
			this.karteImageBox5 = getKarteImageBoxSrc(5, this.karteImageFileName5, this.uplKarteImageFileFlg5);
		}
		return null;
	}

	/**
	 * カルテ画像削除6
	 * @return
	 * @throws Exception
	 */
	public Class<?> doDeleteKarte6() throws Exception {
		if(null != karteImageFileName6) {
			this.uplKarteImageFileFlg6 = false;
			this.delKarteImageFileFlg6 = true;
			this.karteImageFile6 = null;
			this.karteImageFileName6 = null;
			this.karteImageName6 = null;
			this.karteImageBox6 = getKarteImageBoxSrc(6, this.karteImageFileName6, this.uplKarteImageFileFlg6);
		}
		return null;
	}

	/**
	 * カルテ画像イメージエリアのソースを取得する
	 * @param idx
	 * @param filename
	 * @param flag
	 * @return
	 */
	private String getKarteImageBoxSrc(Integer idx, String filename, boolean flag) {
		StringBuffer src = new StringBuffer();
		if(null != filename) {
			src.append("<a onclick='openKaruteImageDialog(");
			src.append(idx);
			src.append(");'>");
		}
		src.append("<img id='karteImage");
		src.append(idx);
		src.append("' src='");
		src.append(getKarteImageSrc(filename, flag));
		src.append("' class='hm017KarteImage' />");
		if(null != filename) {
			src.append("</a>");
		}
		return src.toString();
	}

	/**
	 * @return
	 */
	public String getOfNameDispCutTitle() {
		return this.ofName;
	}

	/**
	 * @return
	 */
	public String getOfNameDispCut() {
		if (this.ofNameDisp != null && this.ofNameDisp.length() > 14) {
			return this.ofNameDisp.substring(0, 13) + "...";
		}
		return this.ofNameDisp;
	}

	/**
	 * @return
	 */
	public String getKokyakuGroupNameCutTitle() {
		return this.kokyakuGroupName;
	}

	/**
	 * @return
	 */
	public String getKokyakuGroupNameCut() {
		if (this.kokyakuGroupName != null && this.kokyakuGroupName.length() > 14) {
			return this.kokyakuGroupName.substring(0, 13) + "...";
		}
		return this.kokyakuGroupName;
	}

	/**
	 * マイレージ詳細のソースを設定する
	 * @return
	 */
	private void setMileageDetailsSrc() {
		StringBuffer src = new StringBuffer();

		for (KokyakuMileageDto dto:this.kmMileageItems){
			src = src.delete(0, src.length());
			src.append("<a onclick='openMileageDetail(");
			src.append(dto.getKyaMileageNo());
			src.append(");'>");
			src.append(dto.getKyaMileageName());
			src.append("</a>");

			dto.setMileageLink(src.toString());
		}
	}

	/**
	 * 会員ランクの有無
	 *
	 * @return
	 */
	public boolean isNullMemberRankName() {
		return (this.memberRankName == null);
	}

	/**
	 * 顧客 他社レセコン連携 保険情報
	 *
	 * @throws NoSuchPaddingException
	 * @throws NoSuchAlgorithmException
	 * @throws UnsupportedEncodingException
	 * @throws BadPaddingException
	 * @throws IllegalBlockSizeException
	 * @throws InvalidKeyException
	 */
	public void setKokyakuRezept() throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException, UnsupportedEncodingException {

		KokyakuRezeptDto kokyakuRezeptDto = this.hmma01703Logic.getKokyakuRezeptDto(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd, this.outsideRezeptCd);

		if (kokyakuRezeptDto != null) {
			//保険者情報の有無
			this.insuranceFlg = kokyakuRezeptDto.isInsuranceFlg();
			//保険開始日
			this.medicalDate = kokyakuRezeptDto.getMedicalDate();
			//保険者番号
			this.insuranceNumber = kokyakuRezeptDto.getInsuranceNumber();
			//記号（暗号化した値で保存される）
			this.insSymbol = kokyakuRezeptDto.getInsSymbol();
			//番号（暗号化した値で保存される）
			this.insNumber = kokyakuRezeptDto.getInsNumber();
			//保険 資格取得日
			this.licenseDate = kokyakuRezeptDto.getLicenseDate();
			//保険 期限
			this.licenseLimitDate = kokyakuRezeptDto.getLicenseLimitDate();
			//保険 事業所名
			this.insOfficeName = kokyakuRezeptDto.getInsOfficeName();
			//保険 事業所住所
			this.insOfficeAddress = kokyakuRezeptDto.getInsOfficeAddress();
			//保険 続柄（本人：1、家族：2、退職世帯主別/準世帯主：3）
			this.relationshipKbnDsp = kokyakuRezeptDto.getRelationshipKbnDsp();
			//保険 負担割合（3割：1、未収10割：2、就学前2割：3、前期高齢1割：4、前期高齢2割：5、前期高齢3割：6、...
			this.burdenRatioKbnDsp = kokyakuRezeptDto.getBurdenRatioKbnDsp();
			//被保険者・世帯主 名前（姓）
			this.insuredNameSei = kokyakuRezeptDto.getInsuredNameSei();
			//被保険者・世帯主 名前（名）
			this.insuredNameMei = kokyakuRezeptDto.getInsuredNameMei();
			//被保険者・世帯主 フリガナ
			this.insuredNameKana = kokyakuRezeptDto.getInsuredNameKana();
			//被保険者・世帯主 性別（男：1、女：2）
			this.insuredGenderKbnDsp = kokyakuRezeptDto.getInsuredGenderKbnDsp();
			//被保険者・世帯主 郵便番号
			this.insuredPostNo = kokyakuRezeptDto.getInsuredPostNo();
			//被保険者・世帯主 都道府県コード
			this.insuredAddCdDsp = kokyakuRezeptDto.getInsuredAddCdDsp();
			//被保険者・世帯主 住所１
			this.insuredAddress1 = kokyakuRezeptDto.getInsuredAddress1();
			//被保険者・世帯主 住所２
			this.insuredAddress2 = kokyakuRezeptDto.getInsuredAddress2();
			//被保険者・世帯主 住所３
			this.insuredAddress3 = kokyakuRezeptDto.getInsuredAddress3();
			//被保険者・世帯主 電話番号
			this.insuredTel = kokyakuRezeptDto.getInsuredTel();
			//医療助成の有無
			this.assistFlg = kokyakuRezeptDto.isAssistFlg();
			if (this.assistFlg) {
				//医療助成種別
				this.assistType = kokyakuRezeptDto.getAssistType();
				//医療助成 患者負担
				this.assistBurdenRatio = kokyakuRezeptDto.getAssistBurdenRatio();
				//医療助成 公費番号
				this.assistPublicNumber = kokyakuRezeptDto.getAssistPublicNumber();
				String[] ref = GrStr.getAidName(this.assistPublicNumber);
				if (ref != null) {
					this.assistPublicName = ref[0];
				}
				//医療助成 受給者番号
				this.assistRecipientNumber = kokyakuRezeptDto.getAssistRecipientNumber();
				//医療助成 開始日
				this.assistLicenseDate = kokyakuRezeptDto.getAssistLicenseDate();
				//医療助成 期限
				this.assistLimitDate = kokyakuRezeptDto.getAssistLimitDate();
			}

			//保険者名
			this.insuranceName = kokyakuRezeptDto.getInsuranceName();
			//保険者種別
			this.insuranceType = kokyakuRezeptDto.getInsuranceType();
			//前回保険証切替指示日
			this.insuranceSwitchLastTime = kokyakuRezeptDto.getInsuranceSwitchLastTime();

		}

	}

	/**
	 * 前回保険証切替指示日の有無
	 * @return
	 */
	public boolean isNullInsuranceSwitchLastTime() {
		return this.insuranceSwitchLastTime == null;
	}

	//ビューティーラッシュ add 2020/12/21 start
	/**
	 *
	 * @param displayDate
	 * @return
	 */
	private String setDateDisp(Date displayDate) {

		if(displayDate == null) {
			return null;
		}

		Calendar cal = Calendar.getInstance();
		cal.setTime(displayDate);

		StringBuilder dateStrBuilder = new StringBuilder();
		dateStrBuilder.append(cal.get(Calendar.YEAR)).append("年").append(cal.get(Calendar.MONTH) + 1)
		.append("月").append(cal.get(Calendar.DATE)).append("日");

		return dateStrBuilder.toString();
	}
	//ビューティーラッシュ add 2020/12/21 end
}

