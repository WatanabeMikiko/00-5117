/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.zip.ZipException;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;
import javax.net.ssl.HttpsURLConnection;

import org.apache.log4j.Logger;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

import com.sun.org.apache.xerces.internal.impl.xpath.regex.ParseException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.BarCodeRelationDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupLinkDto;
import jp.co.groony.hm.dto.KokyakuMemberRankDto;
import jp.co.groony.hm.dto.KokyakuRezeptDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MemberRankDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.hm.logic.OfficeDtoComparatorByOfSortNo;
import jp.co.groony.hm.logic.PublicKaiinNoLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrLooseTrustHttpsURLConnection;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

/**
 * 顧客個人編集
 * @author matuda
 */
public class Hmma01705Page extends Hmma017Page{


	public static final String TARGET_EVENT = "doUpdate,doWarningOK";
/*----------------------------------------------*/
/* FEJのためパスワード追加（後で消す）			*/
/*----------------------------------------------*/

	@PageScope
	@Length(maximum=30, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0006",pattern = HmConst.PATTERN_HNKAKU_EISUJI, target=TARGET_EVENT)
	public String kyaPass;

//	public boolean inputAblePass;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 当社担当区分（null:区分条件解除）
	 */
	public final String ROLE_KBN = null;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01705";
	/**
	 * メールnullフラグ
	 */
	@PageScope
	public boolean mailNullFlg;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 担当者コード(当社担当者)
	 */
	@PageScope
	public String kyaTantouCd;
	/**
	 * 顧客名(姓)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	public String kyaNameSei;
	/**
	 * 顧客名(名)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	public String kyaNameMei;
	/**
	 * フリガナ
	 */
	@PageScope
	@Required(target=TARGET_EVENT)
	@Length(maximum=200, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0014",pattern = HmConst.PATTERN_ZENKAKU_KATAKANA_ZENKAKKO, target=TARGET_EVENT)
	public String kyaFurigana;
	/**
	 * 敬称
	 */
	@PageScope
	@Length(maximum=100, target=TARGET_EVENT)
	public String kyaKeisyo;
	/**
	 * 性別
	 */
	@PageScope
	public String kyaSex;
	/**
	 * 血液型
	 */
	@PageScope
	public String kyaBType;
	/**
	 * 郵便番号1
	 */
	@PageScope
	@Length(maximum=30, target=TARGET_EVENT)
	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target=TARGET_EVENT)
	public String kyaPostNo1;
//	/**
//	 * 郵便番号2
//	 */
//	@PageScope
//	@Length(maximum=4, target="doUpdate")
//	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doUpdate")
//	public String kyaPostNo2;
	/**
	 * 都道府県コード
	 */
	@PageScope
	public String kyaAddCd;
	/**
	 * 都道府県名
	 */
	@PageScope
	public String kyaAddNm;
	/**
	 * 住所1(市町村)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0056",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String kyaAddress1;
	/**
	 * 住所2(区番地建物)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0057",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String kyaAddress2;
	/**
	 * 住所3(予備)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0058",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String kyaAddress3;
	/**
	 * 生年月日
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd", target=TARGET_EVENT)
	public Date kyaBirthday;
	/**
	 * 年代
	 */
	@PageScope
	public String kyaNendai;
	/**
	 * 電話番号1
	 */
	@PageScope
	@Length(maximum=30, target=TARGET_EVENT)
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target=TARGET_EVENT)
	public String kyaTel1;
//	/**
//	 * 電話番号2
//	 */
//	@PageScope
//	@Length(maximum=4, target="doUpdate")
//	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doUpdate")
//	public String kyaTel2;
//	/**
//	 * 電話番号3
//	 */
//	@PageScope
//	@Length(maximum=4, target="doUpdate")
//	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doUpdate")
//	public String kyaTel3;
	/**
	 * 携帯番号1
	 */
	@PageScope
	@Length(maximum=30, target=TARGET_EVENT)
	@RegularExpression(messageId="Eapp0008",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target=TARGET_EVENT)
	public String kyaMTel1;
//	/**
//	 * 携帯番号2
//	 */
//	@PageScope
//	@Length(maximum=4, target="doUpdate")
//	@RegularExpression(messageId="Eapp0008",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doUpdate")
//	public String kyaMTel2;
//	/**
//	 * 携帯番号3
//	 */
//	@PageScope
//	@Length(maximum=4, target="doUpdate")
//	@RegularExpression(messageId="Eapp0008",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doUpdate")
//	public String kyaMTel3;
	/**
	 * FAX番号1
	 */
	@PageScope
	@Length(maximum=30, target=TARGET_EVENT)
	@RegularExpression(messageId="Eapp0038",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target=TARGET_EVENT)
	public String kyaFax1;
//	/**
//	 * FAX番号2
//	 */
//	@PageScope
//	@Length(maximum=4, target="doUpdate")
//	@RegularExpression(messageId="Eapp0038",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doUpdate")
//	public String kyaFax2;
//	/**
//	 * FAX番号3
//	 */
//	@PageScope
//	@Length(maximum=4, target="doUpdate")
//	@RegularExpression(messageId="Eapp0038",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doUpdate")
//	public String kyaFax3;
	/**
	 * ホームページURL
	 */
	@PageScope
	@RegularExpression( messageId="Eapp0023",pattern = HmConst.PATTERN_URL, target=TARGET_EVENT)
	@Length(maximum=100, target=TARGET_EVENT)
	public String kyaHpUrl;
	/**
	 * メールアドレス
	 */
	@PageScope
	@Email(target=TARGET_EVENT, pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target=TARGET_EVENT)
	public String kyaMailAddress;
	/**
	 * メールアドレス区分
	 */
	@PageScope
	public String makKbn;
	/**
	 * メールアドレス区分名
	 */
	@PageScope
	public String makKbnNm;
	/**
	 * 顧客グループ一覧リストインデックス
	 */
	public int kokyakuGroupIndex;
	/**
	 * 顧客グループリスト
	 */
	@SubapplicationScope
	public List<KokyakuKanriGroupDto> kokyakuGroupItems;
	/**
	 * 顧客グループ名
	 */
	@PageScope
	public String kokyakuGroupName;
	/**
	 * 顧客グループチェックフラグ
	 */
	@PageScope
	public boolean checkFlag;
	/**
	 * メルマガ/ステップメール購読フラグ
	 */
	@PageScope
	public boolean mgFlg;
	/**
	 * アフターフォローメール購読フラグ
	 */
	@PageScope
	public boolean afmailFlg;
	/**
	 * ニュースレター購読フラグ
	 */
	@PageScope
	public boolean nlmailFlg;
	/**
	 * LMアプリプッシュ通知対象フラグ
	 */
	@PageScope
	public boolean lmappPushFlg;
	/**
	 * DM配信フラグ
	 */
	@PageScope
	public boolean kyaDmFlg;
	/**
	 * アンケート通知フラグ
	 */
	@PageScope
	public boolean enqFlg;
	/**
	 * 会員番号（表向きの会員番号は公開会員番号になったため、保持させておくだけ）
	 */
	@PageScope
//	@Length(maximum=20, target="doUpdate")
//	@RegularExpression( messageId="Eapp0005",pattern = "[0-9a-zA-Z]+(-[0-9a-zA-Z]+)*", target="doUpdate")
	public String kyaKaiinNo;
	/**
	 * 公開会員番号
	 */
	@PageScope
	@Length(maximum=20, target=TARGET_EVENT)
	@RegularExpression(messageId="Wapp0021",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, target=TARGET_EVENT)
	public String kyaPublicKaiinNo;
	/**
	 * 職業コード
	 */
	@PageScope
	public String kyaSyokugyoCd;
	/**
	 * 勤務先名
	 */
	@PageScope
	@Length(maximum=200, target=TARGET_EVENT)
	public String kyaKinmuSakiMei;
	/**
	 * 部署名
	 */
	@PageScope
	@Length(maximum=200, target=TARGET_EVENT)
	public String kyaBsyo;
	/**
	 * 役職名
	 */
	@PageScope
	@Length(maximum=200, target=TARGET_EVENT)
	public String kyaYakusyoku;
	/**
	 * 勤務先電話1
	 */
	@PageScope
	@Length(maximum=30, target=TARGET_EVENT)
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target=TARGET_EVENT)
	public String kyaKinmuSakiTel1;
//	/**
//	 * 勤務先電話2
//	 */
//	@PageScope
//	@Length(maximum=4, target="doUpdate")
//	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doUpdate")
//	public String kyaKinmuSakiTel2;
//	/**
//	 * 勤務先電話3
//	 */
//	@PageScope
//	@Length(maximum=4, target="doUpdate")
//	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doUpdate")
//	public String kyaKinmuSakiTel3;
	/**
	 * 勤務先郵便1
	 */
	@PageScope
	@Length(maximum=30, target=TARGET_EVENT)
	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target=TARGET_EVENT)
	public String kyaKinmuSakiPost1;
//	/**
//	 * 勤務先郵便2
//	 */
//	@PageScope
//	@Length(maximum=4, target="doUpdate")
//	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doUpdate")
//	public String kyaKinmuSakiPost2;
	/**
	 * 勤務先都道府県コード
	 */
	@PageScope
	public String kyaKinmuSakiAddCd;
	/**
	 * 勤務先都道府県名
	 */
	@PageScope
	public String kyaKinmuSakiAddNm;
	/**
	 * 勤務先住所1(市町村)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0056",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String kyaKinmuSakiAdd1;
	/**
	 * 勤務先住所2(区番地建物)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0057",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String kyaKinmuSakiAdd2;
	/**
	 * 勤務先住所3(予備)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0058",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String kyaKinmuSakiAdd3;
	/**
	 * 連名１(姓)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0009",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String kyaRenmei1Sei;
	/**
	 * 連名１(名)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0009",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String kyaRenmei1Mei;
	/**
	 * 連名２(姓)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0009",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String kyaRenmei2Sei;
	/**
	 * 連名２(名)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0009",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String kyaRenmei2Mei;
	/**
	 * 連名３(姓)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0009",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String kyaRenmei3Sei;
	/**
	 * 連名３(名)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0009",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String kyaRenmei3Mei;
	/**
	 * 連名４(姓)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0009",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String kyaRenmei4Sei;
	/**
	 * 連名４(名)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0009",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String kyaRenmei4Mei;
	/**
	 * 購入回数
	 */
	@PageScope
	@Length(maximum=2000, target=TARGET_EVENT)
	public Integer kyaVisitCount;
	/**
	 * ポイント残高
	 */
	@PageScope
	@Length(maximum=2000, target=TARGET_EVENT)
	public Integer kyaPoint;
	/**
	 * 最新購入・来店日(yyyy/MM/dd)
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd", target=TARGET_EVENT)
	public Timestamp kyaLastPurchaseDay;
	/**
	 * 最新購入・来店時間(HH:mm)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="HH:mm", target=TARGET_EVENT)
	public Timestamp kyaLastPurchaseTime;
	/**
	 * 備考
	 */
	@PageScope
	@Length(maximum=1000, target=TARGET_EVENT)
	public String kyaBikou;
	/**
	 * DM宛先住所 個人：1　勤務先：2
	 */
	@PageScope
	public String dmAddressKbn;
	/**
	 * DM宛先に勤務先名を表示フラグ
	 */
	@PageScope
	public boolean kyaKinmuSakiDmFlg;
	/**
	 * DM宛先に部署名を表示フラグ
	 */
	@PageScope
	public boolean kyaBsyoDmFlg;
	/**
	 * DM宛先に役職名を表示フラグ
	 */
	@PageScope
	public boolean kyaYakusyokuDmFlg;
	/**
	 * 来店動機コード
	 */
	@PageScope
	public String kyaDoukiCd;
	/**
	 * 初回来店動機登録日(yyyy/MM/dd)
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd", target=TARGET_EVENT)
	public Timestamp kyaDoukiDateDay;
	/**
	 * 初回来店動機登録日(HH:mm)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="HH:mm", target=TARGET_EVENT)
	public Timestamp kyaDoukiDateTime;
//	↓↓↓↓↓↓↓↓メールマガジンリスト↓↓↓↓↓↓↓↓↓
	/**
	 * メールマガジンIndx
	 */
	@PageScope
	public int mailMagazineIndex;
	/**
	 * メールマガジンリスト
	 */
	@PageScope
	public List<MailMagazineDto> mailMagazineItems;
	/**
	 * 配信先（アドレスＰＣ or 携帯）名称
	 */
	@PageScope
	public String mgTargetTaddName;
	/**
	 * セレクトフラグ
	 */
	@PageScope
	public boolean selectFlg;
	/**
	 * メルマガ名称
	 */
	@PageScope
	public String mgName;
	/**
	 * チェックボックスダミー
	 */
	@PageScope
	public String dummyChk;
//	↑↑↑↑↑↑↑↑メールマガジンリスト↑↑↑↑↑↑↑↑↑

	/**
	 * 会員番号発行用オフィスコード
	 */
	@PageScope
	public Integer kaiinNoOfficeCd;

	/**
	 * 所属店舗リストインデックス
	 */
	public int kokyakuOfficeIndex;
	/**
	 * 所属店舗リスト
	 */
	@SubapplicationScope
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
	 * 所属店舗フラグ
	 */
	@PageScope
	public boolean komFlg;

	/**
	 * 所属店舗の変更可フラグ
	 * true 変更不可
	 */
	public boolean komDisableFlg;

	/**
	 * groonyレセコン連携用顧客コード
	 */
	@PageScope
	public String KyaPrimaryKokyakuCd;

	/**
	 *保険者情報の有無
	 */
	@PageScope
	public boolean insuranceFlg;
	/**
	 *保険開始日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd", target=TARGET_EVENT)
	public Timestamp medicalDate;
	/**
	 *保険者番号
	 */
	@PageScope
	@Length(maximum=25, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_HNKAKU_SUJI, target=TARGET_EVENT)
	public String insuranceNumber;
	/**
	 *記号（暗号化した値で保存される）
	 */
	@PageScope
	@Length(maximum=20, target=TARGET_EVENT)
	public String insSymbol;
	/**
	 *番号（暗号化した値で保存される）
	 */
	@PageScope
	@Length(maximum=20, target=TARGET_EVENT)
	public String insNumber;
	/**
	 *保険 資格取得日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd", target=TARGET_EVENT)
	public Timestamp licenseDate;
	/**
	 *保険 期限
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd", target=TARGET_EVENT)
	public Timestamp licenseLimitDate;
	/**
	 *保険 事業所名
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0052",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String insOfficeName;
	/**
	 *保険 事業所住所
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0053",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String insOfficeAddress;
	/**
	 *保険 続柄（本人：1、家族：2、退職世帯主別/準世帯主：3）
	 */
	@PageScope
	public String relationshipKbn;
	@PageScope
	public List<FormListDto> relationshipKbnItems;
	/**
	 *保険 負担割合（3割：1、未収10割：2、就学前2割：3、前期高齢1割：4、前期高齢2割：5、前期高齢3割：6、...
	 */
	@PageScope
	public String burdenRatioKbn;
	@PageScope
	public List<FormListDto> burdenRatioKbnItems;
	/**
	 *被保険者・世帯主 名前（姓）
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0054",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String insuredNameSei;
	/**
	 *被保険者・世帯主 名前（名）
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0055",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String insuredNameMei;
	/**
	 *被保険者・世帯主 フリガナ
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0014",pattern = HmConst.PATTERN_ZENKAKU_KATAKANA_ZENKAKKO, target=TARGET_EVENT)
	public String insuredNameKana;
	/**
	 *被保険者・世帯主 性別（男：1、女：2）
	 */
	@PageScope
	public String insuredGenderKbn;
	@PageScope
	public List<FormListDto> insuredGenderKbnItems;
	/**
	 *被保険者・世帯主 郵便番号
	 */
	@PageScope
	@Length(maximum=10, target=TARGET_EVENT)
	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target=TARGET_EVENT)
	public String insuredPostNo;
	/**
	 *被保険者・世帯主 都道府県コード
	 */
	@PageScope
	public String insuredAddCd;
	@PageScope
	public List<FormListDto> insuredAddCdItems;
	/**
	 *被保険者・世帯主 住所１
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0056",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String insuredAddress1;
	/**
	 *被保険者・世帯主 住所２
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0057",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String insuredAddress2;
	/**
	 *被保険者・世帯主 住所３
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0058",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String insuredAddress3;
	/**
	 *被保険者・世帯主 電話番号
	 */
	@PageScope
	@Length(maximum=30, target=TARGET_EVENT)
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target=TARGET_EVENT)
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
	 *保険者名の取得用(ajax)
	 */
	@PageScope
	public String ajaxInsuranceNumber;

	/**
	 *保険者番号（変更前）
	 */
	@PageScope
	public String preInsuranceNumber;
	/**
	 *続柄（変更前）
	 */
	@PageScope
	public String preRelationshipKbn;
	/**
	 *負担割合（変更前）
	 */
	@PageScope
	public String preBurdenRatioKbn;

	/**
	 *保険開始日（変更前）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp preMedicalDate;

	/**
	 * 生年月日（変更前）
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date preKyaBirthday;

	/**
	 *保険証の切替
	 */
	@PageScope
	public boolean insuranceSwitchFlg;

	/**
	 *前回保険証切替指示日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp insuranceSwitchLastTime;

	/**
	 * 診察券番号
	 */
	@PageScope
	@Length(maximum=30, target=TARGET_EVENT)
	public String patientRegistrationCardNumber;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 当社担当者リスト
	 */
	@PageScope
	public List<FormListDto> kyaTantouCdItems;
	/**
	 * 性別リスト
	 */
	@PageScope
	public List<FormListDto> kyaSexItems;
	/**
	 * 血液型リスト
	 */
	@PageScope
	public List<FormListDto> kyaBTypeItems;
	/**
	 * 年代リスト
	 */
	@PageScope
	public List<FormListDto> kyaNendaiItems;
	/**
	 * 都道府県リスト
	 */
	@PageScope
	public List<FormListDto> kyaAddCdItems;
	/**
	 * 都道府県リスト(勤務先)
	 */
	@PageScope
	public List<FormListDto> kyaKinmuSakiAddCdItems;
	/**
	 * メールアドレス区分リスト
	 */
	@PageScope
	public List<FormListDto> makKbnItems;
	/**
	 * 職業リスト
	 */
	@PageScope
	public List<FormListDto> kyaSyokugyoCdItems;
	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;

	/**
	 * 会員番号発行用オフィスコードリスト
	 */
	@SubapplicationScope
	public List<FormListDto> kaiinNoOfficeCdItems;

	/**
	 * バーコード
	 */
	@PageScope
	public List<BarCodeRelationDto> barCodeRelationItems;

	/**
	 * 来店動機リスト
	 */
	@PageScope
	public List<FormListDto> kyaDoukiCdItems;

 	/**
	 * 会員ランクリスト
	 */
	@PageScope
	public List<FormListDto> memberRankCdItems;

	/**
	 * 会員ランクコード
	 */
	@PageScope
	public Integer memberRankCd;

	/**
	 * 会員有効期間（開始）
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = TARGET_EVENT)
	public Timestamp rankLimitStartDate;

	/**
	 * 会員有効期間（終了）
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = TARGET_EVENT)
	public Timestamp rankLimitEndDate;

	//ビューティーラッシュ add 2020/12/21 start
	/**
	 * Course tickets goods_id
	 */
	@PageScope
	@Length(maximum=2000, target=TARGET_EVENT)
	public String course;

	/**
	 * Charge staff
	 */
	@PageScope
	public String chargeUserId;

	/**
	 * Charge staff list
	 */
	@PageScope
	public List<FormListDto> chargeUserIdItems;

	/**
	 * Spa staff
	 */
	@PageScope
	public String spaUserId;

	/**
	 * Spa staff list
	 */
	@PageScope
	public List<FormListDto> spaUserIdItems;

	/**
	 * Referral customer
	 */
	@PageScope
	public Integer shokaisyaCd;

	/**
	 * Registration date for referral
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd", target=TARGET_EVENT)
	public Date admissionDate;

	/**
	 * End date for referral
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd", target=TARGET_EVENT)
	public Date experienceDate;

	@SubapplicationScope
	public String shokaisyaName;

	//ビューティーラッシュ add 2020/12/21 end
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客情報（更新用）
	 */
	@PageScope
	public KokyakuDto kyaDtoForUpd;
	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaName;
	/**
	 * 存在チェック用の変更前名前
	 */
	@PageScope
	public String kyaNameOld;
	/**
	 * 存在チェック用の変更前メールアドレス
	 */
	@PageScope
	public String kyaMailAddressOld;
//	/**
//	 * 存在チェック用の変更前会員番号
//	 */
//	@PageScope
//	public String kyaKaiinNoOld;
	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;
	/**
	 * 顧客コード
	 */
	@SubapplicationScope
	public Integer kokyakuCd;
	/**
	 * 顧客管理グループリンクリスト（更新用）
	 */
	@SubapplicationScope
	public List<KokyakuKanriGroupLinkDto> kkglDtoForUpd;

//	/**
//	 * ＰＯＳ管理システム情報
//	 */
//	@PageScope
//	public PosSystemManageDto posSysDto;

	/**
	 * 元ポイント残高
	 */
	@PageScope
	public Integer kyaPointOrg;

	/**
	 * 年代（更新前）
	 */
	@PageScope
	public String kyaNendaiBefore;

	/**
	 * 性別（更新前）
	 */
	@PageScope
	public String kyaSexBefore;

	/**
	 * バーコード
	 */
	@PageScope
	public String manufacturerPartNumber;

	/**
	 * ダミー顧客フラグ
	 */
	@SubapplicationScope
	public boolean kyaDummyFlag;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガリスト表示フラグ
	 */
	@PageScope
	public boolean mgLisDspFlg;

	/**
	 * 累計ポイント
	 */
	@PageScope
	public boolean kyaPointDspFlg;

	/**
	 * POSを使用しているかどうかフラグ
	 */
	@PageScope
	public boolean doPosUseFlg;

	/**
	 * 店舗毎の公開会員番号設定があるかどうかのフラグ
	 */
	@PageScope
	public boolean publicKaiinNoOfficeFlg;

	/**
	 * 公開会員番号の店舗毎固定値が設定されていて、
	 * ""またはnullのオフィスコード一覧（カンマ区切り）
	 */
	@PageScope
	public String officeFixedValueNotSetList;

	/**
	 * 所属店舗顧客検索フラグ
	 */
	@PageScope
	public boolean kokyakuOfficeSearchFlag;

	/**
	 * バーコード有効フラグ
	 */
	@PageScope
	public boolean barCodeValidFlg;

	/**
	 * 会員ランク機能フラグ
	 */
	@PageScope
	public boolean customizeMemberRankFlg;

	/**
	 * 選択した会員ランクの有効期間有無
	 */
	@PageScope
	public boolean selectMemberRankLimitFlg;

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
	 * 他社レセコン連携の種別(ajax用)
	 */
	@PageScope
	public String ajaxOutsideRezeptCd;

	/**
	 * 他社レセコン ワーニングOK押下
	 * key:ワーニングコード
	 */
	@PageScope
	public HashMap<String, Boolean> warningOKMap;
	/**
	 * 他社レセコン 現在ワーニングコード
	 */
	@PageScope
	public String warningCode;
	/**
	 * 他社レセコン 現在ワーニングメッセージ
	 */
	@PageScope
	public String warningMsg;

	/**
	 * LMアプリ登録フラグ
	 */
	@PageScope
	public boolean lmappRegistrationFlag;

	/**
	* ダミー顧客フラグ表示
	*/
	@PageScope
	public boolean dummyflagDisp;
	//ビューティーラッシュ add 2021/02/08 start
	@PageScope
	public boolean visible;
	//ビューティーラッシュ add 2021/02/08 end
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01705Logic hmma01705Logic;

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmma01706Page.class);

	/**
	 * 公開会員番号ロジック
	 */
	public transient PublicKaiinNoLogic publicKaiinNoLogic;

	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//顧客情報の取得
		kyaDtoForUpd = this.hmma01705Logic.getKokyakuDspData(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);

		//詳細画面ページ情報セット
		this.setPageInfo();

		//担当者リストの取得
		this.kyaTantouCdItems = this.hmma01705Logic.getTantouLis(this.hansokuUserDto.getCompanyCd(), this.ROLE_KBN);
		//性別リストの設定
		this.kyaSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);
		//血液型リストの設定
		this.kyaBTypeItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_BTYPE_CD);
		//年代リストの設定
		this.kyaNendaiItems = this.generationLogic.getFormList(this.hansokuUserDto.getCompanyCd());
		//都道府県リストを取得
		this.kyaAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//都道府県リストを取得（勤務先）
		this.kyaKinmuSakiAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//メールアドレス区分リスト
		this.makKbnItems =  this.hmCommonLogic.getFormList(null, HmConst.HCD_TARGET_KBN);
		//顧客グループリスト
		this.kokyakuGroupItems =
			this.hmma01705Logic.getKokyakuKanriGropupData(this.hansokuUserDto.getCompanyCd(), this.kokyakuCd, kkglDtoForUpd);
		//職業リストを取得
		this.kyaSyokugyoCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_JOB_CD);
		//メールマガ購読リスト取得
		List<String> tkbnList = new ArrayList<String>();
		tkbnList.add(HmConst.MG_TARGETKBN_FORMREGIST);
		this.mailMagazineItems = this.hmma01705Logic.getMailMagazineLis(this.hansokuUserDto.getCompanyCd(), this.kokyakuCd, tkbnList);
		//メールマガジンリスト表示フラグセット
		if( this.mailMagazineItems.size() >0 )this.mgLisDspFlg = true;
		//来店動機リストを取得
		this.kyaDoukiCdItems = this.hmCommonLogic.getFormList(this.hansokuUserDto.getCompanyCd(), HmConst.HCD_RAITEN_CD);

//		//ＰＯＳシステム管理取得
//		this.posSysDto = this.hmma01705Logic.getPosSystemManage(this.hansokuUserDto.getCompanyCd());
//		//累計ポイント (ＰＯＳ管理TBLのポイントシステム有効を確認)
//		if(  null != this.posSysDto && this.posSysDto.isPsmPointActive()){
//			this.kyaPointDspFlg = true;
//		}else{
//			this.kyaPointDspFlg = false;
//		}
		this.kyaPointDspFlg = this.hmma01705Logic.getPointActive(this.hansokuUserDto.getCompanyCd());

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma01705Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

		//元ポイント設定
		this.kyaPointOrg = this.kyaPoint;

		//FEJのためパスワード追加
//		this.inputAblePass = hmma01705Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd());
//		if (this.inputAblePass) {
			this.kyaPass = this.kyaDtoForUpd.getKyaPass();
//		}

		// [sales]テーブルの消費者区分更新の判断の為、更新前の以下の値を保持。
		this.kyaNendaiBefore = this.kyaDtoForUpd.getKyaNendai();
		this.kyaSexBefore = this.kyaDtoForUpd.getKyaSex();

		//店舗毎の公開会員番号設定があるかどうかのフラグ設定
		this.publicKaiinNoOfficeFlg = this.publicKaiinNoLogic.isOfficePublicKaiinNoSetting(this.getHansokuUserDto().getCompanyCd());

		//店舗毎の設定の有無で処理を分ける
		if(this.publicKaiinNoOfficeFlg){

			//店舗一覧取得
			this.kaiinNoOfficeCdItems = this.hmma01705Logic.getOfficeList(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.isLimitedDisplayKokyaku1());

			//店舗毎固定値の設定が""またはnullのオフィスコード一覧を作成
			this.officeFixedValueNotSetList = null;
			for(FormListDto flDto : this.kaiinNoOfficeCdItems){
				if(!this.publicKaiinNoLogic.isOfficeFixedValue(this.getHansokuUserDto().getCompanyCd(), Integer.parseInt(flDto.getValue()))){
					if(this.officeFixedValueNotSetList == null){
						this.officeFixedValueNotSetList = flDto.getValue();
					}else{
						this.officeFixedValueNotSetList += "," + flDto.getValue();
					}
				}
			}

		}

		// 住所編集権限がないとき都道府県名称を設定
		if(!this.doHmma017AddrModAuthFlg) {
			// 住所
			for(FormListDto kyaAddDto : kyaAddCdItems) {
				if(kyaAddDto.getValue().equals(this.kyaAddCd)) {
					kyaAddNm = kyaAddDto.getLabel();
					break;
				}
			}
			// 勤務先住所
			for(FormListDto kyaKinmuAddDto : kyaKinmuSakiAddCdItems) {
				if(kyaKinmuAddDto.getValue().equals(this.kyaKinmuSakiAddCd)) {
					kyaKinmuSakiAddNm = kyaKinmuAddDto.getLabel();
					break;
				}
			}
		}

		// メール編集権限がないとき区分名称を設定
		if (!this.doHmma017MailModAuthFlg) {
			for(FormListDto kbnDto : makKbnItems) {
				if(kbnDto.getValue().equals(makKbn)) {
					makKbnNm = kbnDto.getLabel();
					break;
				}
			}
		}

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

        // バーコード
        this.barCodeRelationItems = this.hmma01705Logic.barCodeRelationDao.selectAllByKokyakuCd(kyaDtoForUpd.getCompanyCd(), kyaDtoForUpd.getKokyakuCd(), null);

        this.kokyakuOfficeSearchFlag = this.hmma01705Logic.isKokyakuOfficeSearchFlag(this.getHansokuUserDto().getCompanyCd());


        //[RINX] 顧客の参照範囲を店舗グループに限定
        if (this.isLimitedDisplayKokyaku1()) {
        	//ログイン者の所属店舗
        	this.kokyakuOfficeItems = this.officeDao.selectByUserId2(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId());

        	//顧客の所属店舗
        	List<OfficeDto> kokyakuMapOfficeDtoList = this.officeDao.selectKomFlg(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
        	for (OfficeDto kyaOfficeDto : kokyakuMapOfficeDtoList) {
        		if (kyaOfficeDto.isKomFlg()) {

            		//ログイン者の所属店舗に含まれる
            		boolean existsFlg = false;
            		for (OfficeDto userOfficeDto : this.kokyakuOfficeItems) {
            			if (kyaOfficeDto.getOfficeCd().equals(userOfficeDto.getOfficeCd())) {
            				existsFlg = true;
            				userOfficeDto.setKomFlg(true);
            				break;
            			}
            		}
            		//ログイン者の所属店舗に含まれない
            		if (!existsFlg) {
            			//変更不可
            			kyaOfficeDto.setKomDisableFlg(true);
            			this.kokyakuOfficeItems.add(kyaOfficeDto);
            		}
        		}
        	}

        	Collections.sort(this.kokyakuOfficeItems, new OfficeDtoComparatorByOfSortNo());

        } else {
        	this.kokyakuOfficeItems = this.officeDao.selectKomFlg(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
        }

        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();
        if (this.customizeMemberRankFlg) {
        	this.memberRankCdItems = this.hmma01705Logic.getMemberRankDtoList(this.getHansokuUserDto().getCompanyCd());

        	KokyakuMemberRankDto kokyakuMemberRankDto = this.hmma01705Logic.getKokyakuMemberRankDto(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
        	if (kokyakuMemberRankDto != null) {

				//会員ランクコード
				this.memberRankCd = kokyakuMemberRankDto.getMemberRankCd();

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

				//選択した会員ランクの有効期間有無
				this.selectMemberRankLimitFlg = kokyakuMemberRankDto.isMemberRankLimitFlg();

        	}
        }

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;

			//被保険者・世帯主 性別
			this.insuredGenderKbnItems = this.kyaSexItems;
			//被保険者・世帯主 都道府県コード
			this.insuredAddCdItems = this.kyaAddCdItems;

			this.warningOKMap = new HashMap<String, Boolean>();

        	//顧客 他社レセコン連携 保険情報
        	this.setKokyakuRezept();

        	if (this.insuranceFlg && !GrStr.isBlank(this.insuranceNumber)) {

				//保険 続柄
				this.relationshipKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_RELATIONSHIP_KBN);
				this.relationshipKbnItems = this.hmCommonLogic.getRelationshipKbnList(this.outsideRezeptCd, this.relationshipKbnItems, this.insuranceNumber);

				//保険 負担割合
				this.burdenRatioKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_BURDEN_RATIO_KBN);
				this.burdenRatioKbnItems = this.hmCommonLogic.getBurdenRatioKbnList(this.outsideRezeptCd, this.burdenRatioKbnItems, this.insuranceNumber);
        	}

        }

		//LMアプリ登録フラグ
		this.lmappRegistrationFlag = this.hmma01705Logic.getLmappRegistrationFlag(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);

		//ダミー顧客フラグ表示
		this.dummyflagDisp = this.isDummyflagDisp();

		//ビューティーラッシュ add 2020/12/21 start
		this.chargeUserIdItems =  this.hmma01705Logic.getAllStaffsList(this.hansokuUserDto.getCompanyCd(), this.ROLE_KBN);
		this.spaUserIdItems = this.hmma01705Logic.getAllStaffsList(this.hansokuUserDto.getCompanyCd(), this.ROLE_KBN);
		//ビューティーラッシュ add 2020/12/21 end

		return null;
	}


	/**
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 権限設定
		this.setAuthority();

		//名前（更新前）を設定
		this.kyaNameOld = this.kyaName;
		//メールアドレス（変更前）を設定
		this.kyaMailAddressOld = this.kyaMailAddress;
//		//会員番号（変更前）を設定
//		this.kyaKaiinNoOld = this.kyaKaiinNo;
		//レイアウト情報設定
		this.setInfoForLayout();

		//保険 続柄、負担割合のリスト
        if (this.outsideRezeptLinkFlg) {

        	//保険者名
        	this.setInsuranceName();

        	if (!GrStr.isBlank(this.insuranceNumber) && !GrStr.isBlank(this.hmCommonLogic.getInsuranceType(this.outsideRezeptCd, this.insuranceNumber))) {

				//保険 続柄
				List<FormListDto> relationshipKbnList = this.hmCommonLogic.getFormList(null, HmConst.HCD_RELATIONSHIP_KBN);
				this.relationshipKbnItems = this.hmCommonLogic.getRelationshipKbnList(this.outsideRezeptCd, relationshipKbnList, this.insuranceNumber);

				//保険 負担割合
				List<FormListDto> burdenRatioKbnList = this.hmCommonLogic.getFormList(null, HmConst.HCD_BURDEN_RATIO_KBN);
				this.burdenRatioKbnItems = this.hmCommonLogic.getBurdenRatioKbnList(this.outsideRezeptCd, burdenRatioKbnList, this.insuranceNumber);
        	} else {
        		if (this.relationshipKbnItems != null) {
        			this.relationshipKbnItems.clear();
        			this.relationshipKbnItems = null;
        		}
        		if (this.burdenRatioKbnItems != null) {
        			this.burdenRatioKbnItems.clear();
        			this.burdenRatioKbnItems = null;
        		}
        	}
        }

		return null;
	}

	/**
	 * 保険者番号から保険者名を取得
	 * ajaxでやってるので保険者番号のフォーカス移動と同時にsubmitボタン押下されると、保険者名が保存されないため
	 */
	private void setInsuranceName() {

		//保険者名が取れてない
		if (!GrStr.isBlank(this.insuranceNumber) && GrStr.isBlank(this.insuranceName)) {

			//保険者名、保険者種別
			String[] ref = this.hmCommonLogic.getInsuranceName(this.ajaxOutsideRezeptCd, this.ajaxInsuranceNumber);
			if (ref != null) {
				this.insuranceName = ref[0];
				this.insuranceType = ref[1];
			} else {
				this.insuranceName = "";
				this.insuranceType = "";
			}
		}
	}

	/**
	 * 患者の情報を被保険者欄に展開
	 */
	public void doSetpatient() {

		//被保険者・世帯主 名前（姓）
		this.insuredNameSei= this.kyaNameSei;
		//被保険者・世帯主 名前（名）
		this.insuredNameMei = this.kyaNameMei;
		//被保険者・世帯主 フリガナ
		this.insuredNameKana = this.kyaFurigana;
		//被保険者・世帯主 性別（男：1、女：2）
		this.insuredGenderKbn = this.kyaSex;
		//被保険者・世帯主 郵便番号
		this.insuredPostNo = this.kyaPostNo1;
		//被保険者・世帯主 都道府県コード
		this.insuredAddCd = this.kyaAddCd;
		//被保険者・世帯主 住所１
		this.insuredAddress1 = this.kyaAddress1;
		//被保険者・世帯主 住所２
		this.insuredAddress2 = this.kyaAddress2;
		//被保険者・世帯主 住所３
		this.insuredAddress3 = this.kyaAddress3;
		//被保険者・世帯主 電話番号
		if (!GrStr.isBlank(this.kyaMTel1)) {
			this.insuredTel = this.kyaMTel1;
		} else if (!GrStr.isBlank(this.kyaTel1)) {
			this.insuredTel = this.kyaTel1;
		}

	}

	/**
	 * 郵便番号から住所を設定（被保険者）
	 */
	public void doSetInsuredAddressByZipCode() {

		String[] address = GrStr.getaddressByZipCode(this.insuredPostNo);
		if (address != null) {
    		//都道府県
			this.insuredAddCd = this.hmCommonLogic.getAreaCode(address[0]);
    		//市・区
    		this.insuredAddress1 = address[1] + address[2];
		} else {
			this.insuredAddCd = null;
    		this.insuredAddress1 = null;
    		if (!GrStr.isBlank(this.insuredPostNo)) {
    			throw new SRuntimeException("Eapp0047");
    		}
		}
	}

	/**
	 * 郵便番号から住所を設定
	 */
	public void doSetAddressByZipCode() {

		String[] address = GrStr.getaddressByZipCode(this.kyaPostNo1);
		if (address != null) {
    		//都道府県
			this.kyaAddCd = this.hmCommonLogic.getAreaCode(address[0]);
    		//市・区
    		this.kyaAddress1 = address[1] + address[2];
		} else {
			this.kyaAddCd = null;
    		this.kyaAddress1 = null;
    		if (!GrStr.isBlank(this.kyaPostNo1)) {
    			throw new SRuntimeException("Eapp0047");
    		}
		}
	}

	/**
	 * 郵便番号から住所を設定
	 * 勤務先
	 */
	public void doSetKinmuSakiAddressByZipCode() {

		String[] address = GrStr.getaddressByZipCode(this.kyaKinmuSakiPost1);
		if (address != null) {
    		//都道府県
			this.kyaKinmuSakiAddCd = this.hmCommonLogic.getAreaCode(address[0]);
    		//市・区
    		this.kyaKinmuSakiAdd1 = address[1] + address[2];
		} else {
			this.kyaKinmuSakiAddCd = null;
    		this.kyaKinmuSakiAdd1 = null;
    		if (!GrStr.isBlank(this.kyaKinmuSakiPost1)) {
    			throw new SRuntimeException("Eapp0047");
    		}
		}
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
	 * 会員ランクの選択
	 *
	 * @return
	 */
	public Class<?> doChangeMemberRank() {

		//選択した会員ランクに有効期間があれば、有効期間の入力項目を表示する
		if (this.memberRankCd != null) {
			MemberRankDto memberRankDto = this.hmma01705Logic.getMemberRankDto(this.getHansokuUserDto().getCompanyCd(), this.memberRankCd);
			if (memberRankDto != null) {
				this.selectMemberRankLimitFlg = memberRankDto.isMemberRankLimitFlg();
			} else {
				this.selectMemberRankLimitFlg = false;
			}
		} else {
			this.selectMemberRankLimitFlg = false;
		}

		return null;
	}

	/**
	 * ワーニングでOK押下
	 *
	 * @return
	 * @throws SRuntimeException
	 * @throws IOException
	 * @throws ParseException
	 * @throws BadPaddingException
	 * @throws IllegalBlockSizeException
	 * @throws NoSuchPaddingException
	 * @throws NoSuchAlgorithmException
	 * @throws InvalidKeyException
	 * @throws ZipException
	 * @throws net.lingala.zip4j.exception.ZipException
	 * @throws java.text.ParseException
	 */
	public Class<?> doWarningOK() throws SRuntimeException, IOException, ParseException, InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException, ZipException, net.lingala.zip4j.exception.ZipException, java.text.ParseException {

		//OK押下を記録
		this.warningOKMap.put(this.warningCode, true);

		//登録処理
		return doUpdate();
	}

	/**
	 * 顧客個人更新トランザクション
	 * @return
	 * @throws IOException
	 * @throws java.text.ParseException
	 * @throws BadPaddingException
	 * @throws IllegalBlockSizeException
	 * @throws NoSuchPaddingException
	 * @throws NoSuchAlgorithmException
	 * @throws InvalidKeyException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017 + ",kokyakuCd,kyaDtoForUpd")
	public Class<?> doUpdate()
	throws IOException, java.text.ParseException, InvalidKeyException, SRuntimeException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {

		//データチェック
		this.hmma01705Logic.validateData(this);


		//他社レセコン連携
		if (this.outsideRezeptLinkFlg) {

			//保険情報有 入力チェック
			if (this.insuranceFlg) {

				if (this.preInsuranceNumber == null) {
					this.preInsuranceNumber = this.insuranceNumber;
				}
				if (this.preRelationshipKbn == null) {
					this.preRelationshipKbn = this.relationshipKbn;
				}
				if (this.preBurdenRatioKbn == null) {
					this.preBurdenRatioKbn = this.burdenRatioKbn;
				}
				if (this.preKyaBirthday == null) {
					this.preKyaBirthday = this.kyaBirthday;
				}
				if (this.preMedicalDate == null) {
					this.preMedicalDate = this.medicalDate;
				}

				//保険者番号、続柄、負担割合、生年月日、施術開始日のいずれかが変更されたら、ワーニングOKの状態をクリア
				if (!GrStr.compareString(this.insuranceNumber, this.preInsuranceNumber)
						|| !GrStr.compareString(this.relationshipKbn, this.preRelationshipKbn) || !GrStr.compareString(this.burdenRatioKbn, this.preBurdenRatioKbn)
						|| GrDate.compareToTimestamp(GrDate.dateToTimestamp(this.kyaBirthday), GrDate.dateToTimestamp(this.preKyaBirthday)) != 0
						|| GrDate.compareToTimestamp(this.medicalDate, this.preMedicalDate) != 0) {

					this.warningOKMap.clear();
					this.warningCode = null;
					this.warningMsg = null;

					this.preInsuranceNumber = this.insuranceNumber;
					this.preRelationshipKbn = this.relationshipKbn;
					this.preBurdenRatioKbn = this.burdenRatioKbn;
					this.preKyaBirthday = this.kyaBirthday;
					this.preMedicalDate = this.medicalDate;
				}
			}

			//所属店舗が無ければワーニング（連携出来ない）
			int ocnt = 0;
			for (OfficeDto officeDto : this.kokyakuOfficeItems) {
				if (officeDto.isKomFlg()) {
					ocnt++;
				}
			}
			if (ocnt == 0) {
				List<HashMap<String, String>> msgMapList = new ArrayList<HashMap<String, String>>();
				HashMap<String, String> msgMap = new HashMap<String, String>();
				msgMap.put("kbn", "w");
				msgMap.put("code", "MSG_page_01");
				msgMap.put("msg", "所属店舗が未選択のため、レセコンとの連携が出来ません。\nよろしいですか？");
				msgMapList.add(msgMap);
				//ワーニング表示判断
				if (this.warn_err_map(msgMapList) == 1) {
					return null;
				}
			} else {
				if ("MSG_page_01".equals(this.warningCode)) {
					this.warningCode = null;
					this.warningMsg = null;
				}
			}

			//保険情報有 入力チェック
			if (this.insuranceFlg) {

				//保険者名
				this.setInsuranceName();

				//保険開始日が未入力なら当日
				if (this.medicalDate == null) {
					this.medicalDate = GrDate.rdownTimestamp(GrDate.getSysTimestamp(),"HOUR");
				}

				//項目チェック
				this.hmma01705Logic.validateDataOutsideRezeptLink(this);

				//就学前のチェック
				List<HashMap<String, String>> checkRelationshipMapList = this.hmCommonLogic.checkKodomo(this.relationshipKbn, this.burdenRatioKbn, this.insuranceNumber, this.kyaBirthday, this.medicalDate);
				//ワーニング表示判断
				if (this.warn_err_map(checkRelationshipMapList) == 1) {
					return null;
				}

				//高齢者のチェック
				List<HashMap<String, String>> checkBurdenRatioMapList = this.hmCommonLogic.checkRoujin(this.outsideRezeptCd, this.relationshipKbn, this.burdenRatioKbn, this.insuranceNumber, this.kyaBirthday);
				//ワーニング表示判断
				if (this.warn_err_map(checkBurdenRatioMapList) == 1) {
					return null;
				}
			}

			//レセコンにあわせて必須項目追加
			//患者名は必須
			if (GrStr.isBlank(this.kyaNameSei) || GrStr.isBlank(this.kyaNameMei)) {
				Object[] args = {"","患者の名前"};
				throw new SRuntimeException("Eapp0048", args);
			}
			//患者の性別は必須
			if (GrStr.isBlank(this.kyaSex)) {
				Object[] args = {"","患者の性別"};
				throw new SRuntimeException("Eapp0048", args);
			}
		}

		//顧客管理グループリンク情報の取得
		if (this.kkglDtoForUpd == null) {
			this.kkglDtoForUpd = this.hmma01705Logic.getKokyakuKanriGropupLinkData(this.kokyakuCd);
		}

		//更新
		this.hmma01705Logic.doUpdate(this);

		//groonyレセコン連携モード時、公開会員番号をレセコンへ連携する
		if(this.isRezeptLinkMode(this.hansokuUserDto.getCompanyCd())){
			try{
				// groonyレセコン連携患者IDチェックURLの取得
				String url = this.getRezeptLinkKaiinNoSetterUrl(this.hansokuUserDto.getCompanyCd(), this.KyaPrimaryKokyakuCd, this.kyaPublicKaiinNo);

				// GETリクエスト送信し、結果を取得
				//HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
				HttpsURLConnection conn = GrLooseTrustHttpsURLConnection.makeConnection(new URL(url));

				InputStream in = conn.getInputStream();
				BufferedReader reader = new BufferedReader(new InputStreamReader(in));
				StringBuilder out = new StringBuilder();
				String line;
				while ((line = reader.readLine()) != null) {
					out.append(line);
				}
				reader.close();
			}catch(Exception ex){
				clog.info( "レセコン連携公開会員番号更新に失敗しました。" );
			}
		}

		//ポイントに変更がある場合はログを残す
		if(!this.hmma01705Logic.compareInteger(this.kyaPointOrg,this.kyaPoint)){
			clog.info( "[hmma01705Page]ポイント変更：会社コード［" + this.getHansokuUserDto().getCompanyCd() + "］顧客コード［" + this.kokyakuCd + "］変更前ポイント［" + this.kyaPointOrg + "］変更後ポイント［" + this.kyaPoint + "］" );
		}

		//詳細画面に遷移
		return Hmma01703Page.class;
	}

	/**
	 * HashMapリストのワーニングまたは、エラーを画面に表示する
	 * ワーニングの場合は戻り1
	 * エラーの場合はSRuntimeException。
	 *
	 * @param checkMapList
	 * @return
	 */
	private int warn_err_map(List<HashMap<String, String>> checkMapList) {

		//エラー
		for (HashMap<String, String> chk_map : checkMapList) {
			if ("e".equals(chk_map.get("kbn"))) {
				Object[] args = {chk_map.get("msg")};
				throw new SRuntimeException("Eapp0051", args);
			}
		}

		//ワーニング
		for (HashMap<String, String> chk_map : checkMapList) {
			if ("w".equals(chk_map.get("kbn"))) {

				String w_code = chk_map.get("code");
				//OKされてなければ、ワーニング表示
				if (this.warningOKMap.get(w_code) == null || !this.warningOKMap.get(w_code)) {
					this.warningCode = w_code;
					this.warningMsg = chk_map.get("msg");
					return 1;
				}
			}
		}
		this.warningCode = null;
		this.warningMsg = null;

		return 0;
	}

	/***
	 * パラメータマスタ（会社単位）からレセコン連携モードを取得
	 * @param 会社コード
	 * @return レセコン連携モード値
	 */
	public boolean isRezeptLinkMode(Integer companyCd) {
		String hmRezeptLinkMode = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_MODE);
		if(hmRezeptLinkMode != null && !hmRezeptLinkMode.trim().equals("")){
			return true;
		}

		return false;
	}

	/***
	 * groonyレセコン連携公開会員番号更新URLを生成して返す
	 * @param 会社コード
	 * @param レセコン連携用顧客コード
	 * @param 公開会員番号
	 * @param 保険区分
	 * @return レセコン連携公開会員番号更新URL
	 */
	public String getRezeptLinkKaiinNoSetterUrl(Integer companyCd, String kyaPrimaryKokyakuCd, String kyaPublicKaiinNo) {

		String urlRoot = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_URL_ROOT);

		if(urlRoot == null){
			return "";
		}

		String pageUrl = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_KAIINNOSETTER_URL);

		if(pageUrl == null){
			return "";
		}

		String url = urlRoot + pageUrl + "?";

		List<String> lstParam = new ArrayList<String>();
		if(kyaPrimaryKokyakuCd != null){
			lstParam.add("sysid=" + kyaPrimaryKokyakuCd);
		}else{
			lstParam.add("sysid=");
		}
		if(kyaPublicKaiinNo != null){
			lstParam.add("kyapublickai=" + kyaPublicKaiinNo);
		}else{
			lstParam.add("kyapublickai=");
		}

		for(String param : lstParam){
			url += param;
		}

		return url;
	}

	/**
	 * 顧客個人の削除
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class<?> doDelete()
	throws Exception{

		//削除
		this.hmma01705Logic.deleteById(this);

		//一覧画面に遷移
		return Hmma01700Page.class;
	}

	/**
	 * 会員番号自動発行ボタン
	 * @return
	 */
	public Class<?> doPublicKaiinNo() throws Exception{

		try{
			//公開会員番号を発行する
			this.kyaPublicKaiinNo = this.publicKaiinNoLogic.getNewPublicKaiinNo(this.getHansokuUserDto().getCompanyCd(), this.kaiinNoOfficeCd, this.getHansokuUserDto().getHaUserId());
		}catch(PublicKaiinNoLogic.PublicKaiinNoLogicException e){
			int exceptionCode = e.getExceptionCode();
			if(exceptionCode == PublicKaiinNoLogic.EXCEPTION_CODE_SEQUENCE_DIGIT_OVER){
				FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma01705Form:kyaPublicKaiinNo", "Iapp0013");
			}else{
				//桁数以外のエラーはExceptionをthrowする
				throw new Exception(e);
			}
		}

		return null;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getMailMagazinerowStyleClass() {
		return (this.mailMagazineIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * テーブルDTOからページ情報を設定する(顧客詳細画面から)
	 */
	public void setPageInfo(){

		//顧客情報ページにセット
		this.companyCd = this.kyaDtoForUpd.getCompanyCd();
		this.kyaPostNo1 = this.kyaDtoForUpd.getKyaPostNo1();
//		this.kyaPostNo2 = this.kyaDtoForUpd.getKyaPostNo2();
		this.kyaAddCd = this.kyaDtoForUpd.getKyaAddCd();
		this.kyaAddress1 = this.kyaDtoForUpd.getKyaAddress1();
		this.kyaAddress2 = this.kyaDtoForUpd.getKyaAddress2();
		this.kyaAddress3 = this.kyaDtoForUpd.getKyaAddress3();
		this.kyaNendai = this.kyaDtoForUpd.getKyaNendai();
		this.kyaKinmuSakiPost1 = this.kyaDtoForUpd.getKyaKinmuSakiPost1();
//		this.kyaKinmuSakiPost2 = this.kyaDtoForUpd.getKyaKinmuSakiPost2();
		this.kyaKinmuSakiAddCd = this.kyaDtoForUpd.getKyaKinmuSakiAddCd();
		this.kyaKinmuSakiAdd1 = this.kyaDtoForUpd.getKyaKinmuSakiAdd1();
		this.kyaKinmuSakiAdd2 = this.kyaDtoForUpd.getKyaKinmuSakiAdd2();
		this.kyaKinmuSakiAdd3 = this.kyaDtoForUpd.getKyaKinmuSakiAdd3();
		this.kyaKinmuSakiTel1 = this.kyaDtoForUpd.getKyaKinmuSakiTel1();
//		this.kyaKinmuSakiTel2 = this.kyaDtoForUpd.getKyaKinmuSakiTel2();
//		this.kyaKinmuSakiTel3 = this.kyaDtoForUpd.getKyaKinmuSakiTel3();
		this.kyaTel1 = this.kyaDtoForUpd.getKyaTel1();
//		this.kyaTel2 = this.kyaDtoForUpd.getKyaTel2();
//		this.kyaTel3 = this.kyaDtoForUpd.getKyaTel3();
		this.kyaMTel1 = this.kyaDtoForUpd.getKyaMTel1();
//		this.kyaMTel2 = this.kyaDtoForUpd.getKyaMTel2();
//		this.kyaMTel3 = this.kyaDtoForUpd.getKyaMTel3();
		this.kyaFax1 = this.kyaDtoForUpd.getKyaFax1();
//		this.kyaFax2 = this.kyaDtoForUpd.getKyaFax2();
//		this.kyaFax3 = this.kyaDtoForUpd.getKyaFax3();
		this.kyaTantouCd = this.kyaDtoForUpd.getKyaTantouCd();
		this.makKbn = this.kyaDtoForUpd.getMakKbn();
		this.kyaSex = this.kyaDtoForUpd.getKyaSex();
		this.kyaBType = this.kyaDtoForUpd.getKyaBType();
		this.kyaSyokugyoCd = this.kyaDtoForUpd.getKyaSyokugyoCd();
		this.kyaNameSei = this.kyaDtoForUpd.getKyaNameSei();
		this.kyaNameMei = this.kyaDtoForUpd.getKyaNameMei();
		this.regDate = this.kyaDtoForUpd.getRegDate();
		this.kyaVisitCount = this.kyaDtoForUpd.getKyaVisitCount();
		this.kyaPoint = this.kyaDtoForUpd.getKyaPoint();
		//最新購入・来店日を日付入力と時間入力に分割
		if( null != this.kyaDtoForUpd.getKyaLastPurchaseDate()){
			this.kyaLastPurchaseDay = this.hmma01705Logic.getDay(this.kyaDtoForUpd.getKyaLastPurchaseDate());
			this.kyaLastPurchaseTime = this.hmma01705Logic.getTime(this.kyaDtoForUpd.getKyaLastPurchaseDate());
		}

		this.kyaKaiinNo = this.kyaDtoForUpd.getKyaKaiinNo();
		this.kyaPublicKaiinNo = this.kyaDtoForUpd.getKyaPublicKaiinNo();
		this.kyaFurigana = this.kyaDtoForUpd.getKyaFurigana();

		this.kyaDoukiCd = this.kyaDtoForUpd.getKyaDouki();

		//初回来店動機登録日を日付入力と時間入力に分割
		if(this.kyaDoukiCd != null && null != this.kyaDtoForUpd.getKyaDoukiDate()){
			this.kyaDoukiDateDay = this.hmma01705Logic.getDay(this.kyaDtoForUpd.getKyaDoukiDate());
			this.kyaDoukiDateTime = this.hmma01705Logic.getTime(this.kyaDtoForUpd.getKyaDoukiDate());
		}

		//kokyakuCdがnullになる時が有る
		if (this.kokyakuCd == null) {
			this.kokyakuCd = this.kyaDtoForUpd.getKokyakuCd();
		}

		this.KyaPrimaryKokyakuCd = this.kyaDtoForUpd.getKyaPrimaryKokyakuCd();
		this.patientRegistrationCardNumber = this.kyaDtoForUpd.getPatientRegistrationCardNumber();

		//ビューティーラッシュ add 2020/12/21 start
		this.shokaisyaCd = this.kyaDtoForUpd.getShokaisyaCd();
		//ビューティーラッシュ add 2020/12/21 end
		//ビューティーラッシュ add 2021/02/08 start
		//to check customer is beauty rashi or not
		this.visible = this.isCustomerBeautyRashi();
		//ビューティーラッシュ add 2021/02/08 end
	}

	/**
	 * 住所表示styleダイナミックプロパティ
	 * @return
	 */
	public String getRowAddrStyle() {
		// 住所閲覧権限がない場合は非表示
		return this.doHmma017AddrRefAuthFlg ? "" : "display:none";
	}

	/**
	 * 勤務先住所表示styleダイナミックプロパティ
	 * @return
	 */
	public String getRowKinmuAddrStyle() {
		// 住所閲覧権限がない場合は非表示
		return this.doHmma017AddrRefAuthFlg ? "" : "display:none";
	}

	/**
	 * メールアドレス表示styleダイナミックプロパティ
	 * @return
	 */
	public String getCellMailStyle() {
		// メール閲覧権限がない場合は非表示
		return this.doHmma017MailRefAuthFlg ? "" : "display:none";
	}

	/**
	 * ログインパスワード表示styleダイナミックプロパティ
	 * @return
	 */
	public String getRowLoginPwStyle() {
		// 住所閲覧権限がない場合は非表示
		return this.doHmma017PwAuthFlg ? "" : "display:none";
	}

	/**
	 * 郵便番号readonlyダイナミックプロパティ
	 * @return
	 */
	public boolean getKyaPostNo1Readonly() {
		// 住所編集権限がない場合はReadonly
		return !this.doHmma017AddrModAuthFlg;
	}

	/**
	 * 市・区readonlyダイナミックプロパティ
	 * @return
	 */
	public boolean getKyaAddress1Readonly() {
		// 住所編集権限がない場合はReadonly
		return !this.doHmma017AddrModAuthFlg;
	}

	/**
	 * 番地readonlyダイナミックプロパティ
	 * @return
	 */
	public boolean getKyaAddress2Readonly() {
		// 住所編集権限がない場合はReadonly
		return !this.doHmma017AddrModAuthFlg;
	}

	/**
	 * アパート・マンションreadonlyダイナミックプロパティ
	 * @return
	 */
	public boolean getKyaAddress3Readonly() {
		// 住所編集権限がない場合はReadonly
		return !this.doHmma017AddrModAuthFlg;
	}

	/**
	 * メールアドレスreadonlyダイナミックプロパティ
	 * @return
	 */
	public boolean getKyaMailAddressReadonly() {
		// 住所編集権限がない場合はReadonly
		return !this.doHmma017MailModAuthFlg;
	}

	/**
	 * ポイントreadonlyダイナミックプロパティ
	 * @return
	 */
	public boolean getKyaPointReadonly() {
		// 住所編集権限がない場合はReadonly
		return !this.doHmma017PointAuthFlg;
	}

	/**
	 * 勤務先郵便番号readonlyダイナミックプロパティ
	 * @return
	 */
	public boolean getKyaKinmuSakiPost1Readonly() {
		// 住所編集権限がない場合はReadonly
		return !this.doHmma017AddrModAuthFlg;
	}

	/**
	 * 勤務先市・区readonlyダイナミックプロパティ
	 * @return
	 */
	public boolean getKyaKinmuSakiAdd1Readonly() {
		// 住所編集権限がない場合はReadonly
		return !this.doHmma017AddrModAuthFlg;
	}

	/**
	 * 勤務先番地readonlyダイナミックプロパティ
	 * @return
	 */
	public boolean getKyaKinmuSakiAdd2Readonly() {
		// 住所編集権限がない場合はReadonly
		return !this.doHmma017AddrModAuthFlg;
	}

	/**
	 * 勤務先アパート・マンションreadonlyダイナミックプロパティ
	 * @return
	 */
	public boolean getKyaKinmuSakiAdd3Readonly() {
		// 住所編集権限がない場合はReadonly
		return !this.doHmma017AddrModAuthFlg;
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
	 * バーコード表示のrowspan
	 * @return
	 */
	private int getbarCodeFrameRowspan() {

		//会員ランクの表示有
		if (this.customizeMemberRankFlg) {
			return 3;
		} else {
			return 2;
		}
	}
	public int getbarCodeFrame1Rowspan() {
		return getbarCodeFrameRowspan();
	}
	public int getbarCodeFrame2Rowspan() {
		return getbarCodeFrameRowspan();
	}

	/**
	 * 保険者名の取得
	 *
	 * @return 保険者名、種別
	 */
	public String ajaxGetInsuranceName(){

		HashMap<String, Object> map = new HashMap<String,Object>();

		if (GrStr.isBlank(this.ajaxInsuranceNumber)) {
			map.put("name", "");
			map.put("type", "");
		} else {

			this.ajaxInsuranceNumber = this.ajaxInsuranceNumber.trim();

			//保険者名、保険者種別
			String[] ref = this.hmCommonLogic.getInsuranceName(this.ajaxOutsideRezeptCd, this.ajaxInsuranceNumber);
			if (ref != null) {
				map.put("name", ref[0]);
				map.put("type", ref[1]);

				//保険 続柄（保存用）
				List<FormListDto> relationshipKbnList = this.hmCommonLogic.getFormList(null, HmConst.HCD_RELATIONSHIP_KBN);
				relationshipKbnList = this.hmCommonLogic.getRelationshipKbnList(this.ajaxOutsideRezeptCd, relationshipKbnList, this.ajaxInsuranceNumber);
				map.put("relationshipKbnList", relationshipKbnList);

				//保険 負担割合（保存用）
				List<FormListDto> burdenRatioKbnList = this.hmCommonLogic.getFormList(null, HmConst.HCD_BURDEN_RATIO_KBN);
				burdenRatioKbnList = this.hmCommonLogic.getBurdenRatioKbnList(this.ajaxOutsideRezeptCd, burdenRatioKbnList, this.ajaxInsuranceNumber);
				map.put("burdenRatioKbnList", burdenRatioKbnList);

			} else {
				map.put("name", "");
				map.put("type", "");
			}
		}

		return JSON.encode(map);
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

		KokyakuRezeptDto kokyakuRezeptDto = this.hmma01705Logic.getKokyakuRezeptDto(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd, this.outsideRezeptCd);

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
			this.relationshipKbn = kokyakuRezeptDto.getRelationshipKbn();
			//保険 負担割合（3割：1、未収10割：2、就学前2割：3、前期高齢1割：4、前期高齢2割：5、前期高齢3割：6、...
			this.burdenRatioKbn = kokyakuRezeptDto.getBurdenRatioKbn();
			//被保険者・世帯主 名前（姓）
			this.insuredNameSei = kokyakuRezeptDto.getInsuredNameSei();
			//被保険者・世帯主 名前（名）
			this.insuredNameMei = kokyakuRezeptDto.getInsuredNameMei();
			//被保険者・世帯主 フリガナ
			this.insuredNameKana = kokyakuRezeptDto.getInsuredNameKana();
			//被保険者・世帯主 性別（男：1、女：2）
			this.insuredGenderKbn = kokyakuRezeptDto.getInsuredGenderKbn();
			//被保険者・世帯主 郵便番号
			this.insuredPostNo = kokyakuRezeptDto.getInsuredPostNo();
			//被保険者・世帯主 都道府県コード
			this.insuredAddCd = kokyakuRezeptDto.getInsuredAddCd();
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
}

