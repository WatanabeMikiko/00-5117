/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.zip.ZipException;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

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

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MemberRankDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.hm.logic.PublicKaiinNoLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

/**
 * 顧客個人新規登録
 * @author matuda
 *
 */
public class Hmma01701Page extends Hmma017Page{


	public static final String TARGET_EVENT = "doInsert,doWarningOK";
/*----------------------------------------------*/
/* FEJのためパスワード追加（後で消す）									*/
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
	private final String ROLE_KBN = null;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01701";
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
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doInsert")
//	public String kyaPostNo2;
	/**
	 * 都道府県コード
	 */
	@PageScope
	public String kyaAddCd;
	/**
	 * 住所1(市町村)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String kyaAddress1;
	/**
	 * 住所2(区番地建物)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String kyaAddress2;
	/**
	 * 住所3(予備)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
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
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doInsert")
//	public String kyaTel2;
//	/**
//	 * 電話番号3
//	 */
//	@PageScope
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doInsert")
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
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0008",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doInsert")
//	public String kyaMTel2;
//	/**
//	 * 携帯番号3
//	 */
//	@PageScope
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0008",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doInsert")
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
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0038",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doInsert")
//	public String kyaFax2;
//	/**
//	 * FAX番号3
//	 */
//	@PageScope
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0038",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doInsert")
//	public String kyaFax3;
	/**
	 * ホームページURL
	 */
	@PageScope
	@RegularExpression( messageId="Eapp0023",pattern =HmConst.PATTERN_URL, target=TARGET_EVENT)
	@Length(maximum=100, target=TARGET_EVENT)
	public String kyaHpUrl;
	/**
	 * メールアドレス
	 */
	@PageScope
	@Email(target=TARGET_EVENT, pattern=HmConst.EMAIL_VALIDATOR_PATTERN_CHECK)
	@Length(maximum=100, target=TARGET_EVENT)
	public String kyaMailAddress;
	/**
	 * メールアドレス区分
	 */
	@PageScope
	public String makKbn;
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
//	/**
//	 * 会員番号
//	 */
//	@PageScope
//	@Length(maximum=20, target="doInsert")
//	@RegularExpression( messageId="Eapp0005",pattern = "[0-9a-zA-Z]+(-[0-9a-zA-Z]+)*", target="doInsert")
//	public String kyaKaiinNo;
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
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doInsert")
//	public String kyaKinmuSakiTel2;
//	/**
//	 * 勤務先電話3
//	 */
//	@PageScope
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doInsert")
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
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doInsert")
//	public String kyaKinmuSakiPost2;
	/**
	 * 勤務先都道府県コード
	 */
	@PageScope
	public String kyaKinmuSakiAddCd;
	/**
	 * 勤務先住所1(市町村)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String kyaKinmuSakiAdd1;
	/**
	 * 勤務先住所2(区番地建物)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String kyaKinmuSakiAdd2;
	/**
	 * 勤務先住所3(予備)
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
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
	 * 最新来店日(yyyy/MM/dd)
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd", target=TARGET_EVENT)
	public Timestamp kyaLastPurchaseDay;
	/**
	 * 最新来店時間(HH:mm)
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
//	/**
//	 * チェックボックスダミー
//	 */
//	@PageScope
//	public String dummyChk;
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
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String insOfficeName;
	/**
	 *保険 事業所住所
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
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
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String insuredNameSei;
	/**
	 *被保険者・世帯主 名前（名）
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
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
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String insuredAddress1;
	/**
	 *被保険者・世帯主 住所２
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
	public String insuredAddress2;
	/**
	 *被保険者・世帯主 住所３
	 */
	@PageScope
	@Length(maximum=50, target=TARGET_EVENT)
	@RegularExpression( messageId="Eapp0010",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target=TARGET_EVENT)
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
	 * ダミー顧客フラグ
	 */
	@PageScope
	public boolean kyaDummyFlag;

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
	public List kyaAddCdItems;
	/**
	 * 都道府県リスト(勤務先)
	 */
	@PageScope
	public List kyaKinmuSakiAddCdItems;
	/**
	 * メールアドレス区分リスト
	 */
	@PageScope
	public List<FormListDto> makKbnItems;
	/**
	 * メール区分リスト
	 */
	@PageScope
	public List<FormListDto> kyaMailGrpCdItems;
	/**
	 * 職業リスト
	 */
	@PageScope
	public List<FormListDto> kyaSyokugyoCdItems;

	/**
	 * 会員番号発行用オフィスコードリスト
	 */
	@SubapplicationScope
	public List<FormListDto> kaiinNoOfficeCdItems;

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

	//ビューティーラッシュ add 2020/12/21 end

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

//	/**
//	 * ＰＯＳ管理システム情報
//	 */
//	@PageScope
//	public PosSystemManageDto posSysDto;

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
	 * ダミー顧客フラグ表示
	 */
	@PageScope
	public boolean dummyflagDisp;
	//ビューティーラッシュ add 2021/02/08 start
	@PageScope
	public boolean visible;
	//ビューティーラッシュ add 2021/02/10 end
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01701Logic hmma01701Logic;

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
	//ビューティーラッシュ add 2021/02/08 start
		this.visible = this.isCustomerBeautyRashi();
	//ビューティーラッシュ add 2021/02/10 end

		//担当者リストの取得
		this.kyaTantouCdItems = this.hmma01701Logic.getTantouLis(this.hansokuUserDto.getCompanyCd(), this.ROLE_KBN);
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
		//メール区分リスト
		this.kyaMailGrpCdItems = this.hmma01701Logic.getMailGroupLis(this.hansokuUserDto.getCompanyCd());
		//顧客グループリスト
		this.kokyakuGroupItems =
			this.hmma01701Logic.getKokyakuKanriGropupData(this.hansokuUserDto.getCompanyCd());
		//職業リストを取得
		this.kyaSyokugyoCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_JOB_CD);
		//当社担当者初期値ログイン者ＩＤセット
		if(GrStr.isBlank(this.kyaTantouCd)) this.kyaTantouCd = getHansokuUserDto().getHaUserId();
		//DM宛先住所初期値（個人）セット
		if(GrStr.isBlank(this.dmAddressKbn)) this.dmAddressKbn = "1";
		//購入回数初期値セット
		if( null == this.kyaVisitCount) this.kyaVisitCount = 0;
		//累計ポイント初期値セット
		if( null == this.kyaPoint) this.kyaPoint = 0;
		//メールマガ購読リスト取得
		List<String> tkbnList = new ArrayList<String>();
		tkbnList.add(HmConst.MG_TARGETKBN_FORMREGIST);
		this.mailMagazineItems = this.hmma01701Logic.getMailMagazineLis(this.hansokuUserDto.getCompanyCd(), null, tkbnList);
		//メールマガジンリスト表示フラグセット
		if( this.mailMagazineItems.size() >0 )this.mgLisDspFlg = true;
		//来店動機リストを取得
		this.kyaDoukiCdItems = this.hmCommonLogic.getFormList(this.hansokuUserDto.getCompanyCd(), HmConst.HCD_RAITEN_CD);

//		//ＰＯＳシステム管理取得
//		this.posSysDto = this.hmma01701Logic.getPosSystemManage(this.hansokuUserDto.getCompanyCd());
//		//累計ポイント (ＰＯＳ管理TBLのポイントシステム有効を確認)
//		if(  null != this.posSysDto && this.posSysDto.isPsmPointActive()){
//			this.kyaPointDspFlg = true;
//		}else{
//			this.kyaPointDspFlg = false;
//		}
		this.kyaPointDspFlg = this.hmma01701Logic.getPointActive(this.hansokuUserDto.getCompanyCd());

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma01701Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

		//FEJのためパスワード追加
//		this.inputAblePass = hmma01701Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd());

		//店舗毎の公開会員番号設定があるかどうかのフラグ設定
		this.publicKaiinNoOfficeFlg = this.publicKaiinNoLogic.isOfficePublicKaiinNoSetting(this.getHansokuUserDto().getCompanyCd());

		//店舗毎の設定の有無で処理を分ける
		if(this.publicKaiinNoOfficeFlg){

			//店舗一覧取得
			this.kaiinNoOfficeCdItems = this.hmma01701Logic.getOfficeList(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.isLimitedDisplayKokyaku1());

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

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

        this.kokyakuOfficeSearchFlag = this.hmma01701Logic.isKokyakuOfficeSearchFlag(this.getHansokuUserDto().getCompanyCd());

        //[RINX] 顧客の参照範囲を店舗グループに限定
        if (this.isLimitedDisplayKokyaku1()) {
        	this.kokyakuOfficeItems = this.officeDao.selectByUserId2(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId());
        	//初期値選択済み
        	if (this.kokyakuOfficeItems != null) {
        		for (OfficeDto officeDto : this.kokyakuOfficeItems) {
        			officeDto.setKomFlg(true);
        		}
        	}

        } else {
        	this.kokyakuOfficeItems = this.officeDao.selectByCoCd(this.getHansokuUserDto().getCompanyCd());
        }

        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();
        if (this.customizeMemberRankFlg) {
        	this.memberRankCdItems = this.hmma01701Logic.getMemberRankDtoList(this.getHansokuUserDto().getCompanyCd());
        }

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;

			//保険者情報の有無 初期値
			this.insuranceFlg = true;

			//被保険者・世帯主 性別
			this.insuredGenderKbnItems = this.kyaSexItems;
			//被保険者・世帯主 都道府県コード
			this.insuredAddCdItems = this.kyaAddCdItems;

			this.warningOKMap = new HashMap<String, Boolean>();

			//店舗が1つしかなければ所属店舗を選択済みにする
			if (this.kokyakuOfficeItems != null && this.kokyakuOfficeItems.size() == 1) {
				this.kokyakuOfficeItems.get(0).setKomFlg(true);
			}
        }

		//ダミー顧客フラグ表示
		this.dummyflagDisp = this.isDummyflagDisp();

		//ビューティーラッシュ add 2020/12/21 start
		this.chargeUserIdItems =  this.hmma01701Logic.getAllStaffsList(this.hansokuUserDto.getCompanyCd(), this.ROLE_KBN);
		this.spaUserIdItems = this.hmma01701Logic.getAllStaffsList(this.hansokuUserDto.getCompanyCd(), this.ROLE_KBN);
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
	 * 会員ランクの選択
	 *
	 * @return
	 */
	public Class<?> doChangeMemberRank() {

		//選択した会員ランクに有効期間があれば、有効期間の入力項目を表示する
		if (this.memberRankCd != null) {
			MemberRankDto memberRankDto = this.hmma01701Logic.getMemberRankDto(this.getHansokuUserDto().getCompanyCd(), this.memberRankCd);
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
	 */
	public Class<?> doWarningOK() throws SRuntimeException, IOException, ParseException, InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException, ZipException, net.lingala.zip4j.exception.ZipException {

		//OK押下を記録
		this.warningOKMap.put(this.warningCode, true);

		//登録処理
		return doInsert();
	}

	/**
	 * 顧客登録トランザクション
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 * @throws ParseException
	 * @throws BadPaddingException
	 * @throws IllegalBlockSizeException
	 * @throws NoSuchPaddingException
	 * @throws NoSuchAlgorithmException
	 * @throws InvalidKeyException
	 * @throws ZipException
	 * @throws net.lingala.zip4j.exception.ZipException
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doInsert()
	throws SRuntimeException, IOException, ParseException, InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException, ZipException, net.lingala.zip4j.exception.ZipException {

		//データチェック
		this.hmma01701Logic.validateData(this);


		//他社レセコン連携
		if (this.outsideRezeptLinkFlg) {

			//保険情報有 入力チェック
			if (this.insuranceFlg) {

				//保険開始日が未入力なら当日
				if (this.medicalDate == null) {
					this.medicalDate = GrDate.rdownTimestamp(GrDate.getSysTimestamp(),"HOUR");
				}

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

				//項目チェック
				this.hmma01701Logic.validateDataOutsideRezeptLink(this);

				// 就学前のチェック
				List<HashMap<String, String>> checkRelationshipMapList = this.hmCommonLogic.checkKodomo(this.relationshipKbn, this.burdenRatioKbn, this.insuranceNumber, this.kyaBirthday, this.medicalDate);
				//メッセージ表示判断
				if (this.warn_err_map(checkRelationshipMapList) == 1) {
					return null;
				}

				//高齢者のチェック
				List<HashMap<String, String>> checkBurdenRatioMapList = this.hmCommonLogic.checkRoujin(this.outsideRezeptCd, this.relationshipKbn, this.burdenRatioKbn, this.insuranceNumber, this.kyaBirthday);
				//メッセージ表示判断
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

		//登録
		this.hmma01701Logic.doInsert(this);

		//一覧画面に遷移
		return Hmma01700Page.class;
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
				FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma01701Form:kyaPublicKaiinNo", "Iapp0013");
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
}

