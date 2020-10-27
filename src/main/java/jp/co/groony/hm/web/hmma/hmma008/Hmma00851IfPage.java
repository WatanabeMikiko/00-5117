/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma008;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.LetterTmpIndividualDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.hm.logic.HmKokyakuDataIOLogic;
import jp.co.groony.hm.logic.HmKokyakuKanriGroupLogic;
import jp.co.groony.hm.web.hmma.hmma005.Hmma00554IfPage;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

import org.apache.commons.lang.StringUtils;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * メルマガ個別指定顧客設定ウインドウ（インライン）
 * @author T.Anzawa
 *
 */
public class Hmma00851IfPage extends Hmma008Page {

	/**
	 * 後納縦位置
	 */
	@SubapplicationScope
	public float fputKouY;

	/**
	 * 後納横位置
	 */
	@SubapplicationScope
	public float fputKouX;

	/**
	 * 郵便番号枠縦位置
	 */
	@SubapplicationScope
	public float fputAddNoY;

	/**
	 * 郵便番号枠横位置
	 */
	@SubapplicationScope
	public float fputAddNoX;

	/**
	 * 宛先縦位置
	 */
	@SubapplicationScope
	public float fputAtesakiY;

	/**
	 * 宛先横位置
	 */
	@SubapplicationScope
	public float fputAtesakiX;

	/**
	 * 宛先住所縦位置
	 */
	@SubapplicationScope
	public float fputAtesakiAddY;

	/**
	 * 宛先住所横位置
	 */
	@SubapplicationScope
	public float fputAtesakiAddX;

	/**
	 * 差出人縦位置
	 */
	@SubapplicationScope
	public float fputSashiY;

	/**
	 * 差出人縦位置
	 */
	@SubapplicationScope
	public float fputSashiX;

	/**
	 * 差出人住所縦位置
	 */
	@SubapplicationScope
	public float fputSashiAddY;

	/**
	 * 差出人住所縦位置
	 */
	@SubapplicationScope
	public float fputSashiAddX;

	/**
	 * 差出人郵便番号縦位置
	 */
	@SubapplicationScope
	public float fputSashiAddNoY;

	/**
	 * 差出人郵便番号横位置
	 */
	@SubapplicationScope
	public float fputSashiAddNoX;

	/**
	 * 用紙サイズ（縦）
	 */
	@SubapplicationScope
	public float fputFormY;

	/**
	 * 用紙サイズ（横）
	 */
	@SubapplicationScope
	public float fputFormX;

	@SubapplicationScope
	public boolean blnDoPrevDisabled;

	@SubapplicationScope
	public boolean blnDoNextDisabled;
/*----------------------------------------------*/
/* 親画面からの入力パラメータ					*/
/*----------------------------------------------*/

	/**
	 * サブウインドウの戻り先
	 */
	@PageScope
	public Class<?> windowRetPage;

	/**
	 * 宛先郵便番号フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeAtePost;

	/**
	 * 宛先住所フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeAteAddress;

	/**
	 * 宛先氏名フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeAte;

	/**
	 * 差出人郵便番号フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeSashiPost;

	/**
	 * 差出人住所フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeSashiAddress;

	/**
	 * 差出人氏名フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeSashi;

	/**
	 * 宛先住所改行入力領域
	 */
	@SubapplicationScope
	public String putTextAteAddress;

	/**
	 * 宛先氏名改行入力領域
	 */
	@SubapplicationScope
	public String putTextAte;

	/**
	 * 差出人住所改行入力領域
	 */
	@SubapplicationScope
	public String putTextSashiAddress;

	/**
	 * 差出人住所改行入力領域
	 */
	@SubapplicationScope
	public String putTextSashi;

	/**
	 * 宛先住所テキスト開始位置
	 */
	@SubapplicationScope
	public String putAteAddTP;

	/**
	 * 宛先指名テキスト開始位置
	 */
	@SubapplicationScope
	public String putAteTP;

	/**
	 * 差出人住所テキスト開始位置
	 */
	@SubapplicationScope
	public String putSashiAddTP;

	/**
	 * 差出人氏名テキスト開始位置
	 */
	@SubapplicationScope
	public String putSashiTP;


	/**
	 * 印刷の種類１
	 */
	@SubapplicationScope
	@Required(target="doNext")
	public String pRegType1;
	/**
	 * 印刷の種類２
	 */
	@SubapplicationScope
	@Required(target="doNext")
	public String pRegType2;

	/**
	 * 変更前の印刷の種類１
	 */
	@SubapplicationScope
	public String prePRegType1;

	/**
	 * 変更前の印刷の種類２
	 */
	@SubapplicationScope
	public String prePRegType2;

	/**
	 * 印刷の向き
	 */
	@SubapplicationScope
	public Boolean putPrintDest;

	/**
	 * テキストの向き
	 */
	@SubapplicationScope
	public Boolean putTextDest;

	/**
	 * 変更前の印刷の向き
	 */
	@SubapplicationScope
	public Boolean prePutPrintDest;

	/**
	 * 変更前のテキストの向き
	 */
	@SubapplicationScope
	public Boolean prePutTextDest;

	/**
	 * 変更前の顧客コード
	 */
	@SubapplicationScope
	public Integer preKokyakuCd;

	/**
	 * 郵便番号枠
	 */
	@SubapplicationScope
	public String putAddWaku;
	/**
	 * ポストカード上部記載文字
	 */
	@SubapplicationScope
	public String putPostCardStr;

	/**
	 * 切手スペース
	 */
	@SubapplicationScope
	public Boolean putPostSp;
	/**
	 * 差出人
	 */
	@SubapplicationScope
	public String pDmSender;

	/**
	 * 配信先区分
	 */
	@SubapplicationScope
	public String mgTargetKbn;
	/**
	 * 配信設定（アドレス）
	 */
	@SubapplicationScope
	public String mgTargetTadd;

	/**
	 * 宛先
	 */
	@SubapplicationScope
	public Boolean putAtesaki;

	/**
	 * 差出人
	 */
	@SubapplicationScope
	public Boolean putSashi;

	/**
	 * 用紙サイズ（縦）
	 */
	@SubapplicationScope
	public double putFormY;

	/**
	 * 用紙サイズ（横）
	 */
	@SubapplicationScope
	public double putFormX;

	/**
	 * フォント
	 */
	@SubapplicationScope
	public String putFont;

	/**
	 * 後納縦位置
	 */
	@SubapplicationScope
	public double putKouY;

	/**
	 * 後納横位置
	 */
	@SubapplicationScope
	public double putKouX;

	/**
	 * 郵便番号枠縦位置
	 */
	@SubapplicationScope
	public double putAddNoY;

	/**
	 * 郵便番号枠横位置
	 */
	@SubapplicationScope
	public double putAddNoX;

	/**
	 * 宛先縦位置
	 */
	@SubapplicationScope
	public double putAtesakiY;

	/**
	 * 宛先横位置
	 */
	@SubapplicationScope
	public double putAtesakiX;

	/**
	 * 宛先住所縦位置
	 */
	@SubapplicationScope
	public double putAtesakiAddY;

	/**
	 * 宛先住所横位置
	 */
	@SubapplicationScope
	public double putAtesakiAddX;

	/**
	 * 差出人縦位置
	 */
	@SubapplicationScope
	public double putSashiY;

	/**
	 * 差出人縦位置
	 */
	@SubapplicationScope
	public double putSashiX;

	/**
	 * 差出人住所縦位置
	 */
	@SubapplicationScope
	public double putSashiAddY;

	/**
	 * 差出人住所縦位置
	 */
	@SubapplicationScope
	public double putSashiAddX;


	/**
	 * ラベルの数
	 */
	@SubapplicationScope
	public String dmLblCount;

	/**
	 * 顧客区分（個人）
	 */
	@PageScope
	public boolean senqPersonal;

	/**
	 * 顧客区分（個人）検索条件保持用
	 */
	@PageScope
	public boolean protectSenqPersonal;

	/**
	 * 顧客区分（企業）
	 */
	@PageScope
	public boolean senqCompany;

	/**
	 * 顧客区分（企業）検索条件保持用
	 */
	@PageScope
	public boolean protectSenqCompany;

	/**
	 * 性別（男）
	 */
	@PageScope
	public boolean senqMan;

	/**
	 * 性別（男）検索条件保持用
	 */
	@PageScope
	public boolean protectSenqMan;

	/**
	 * 性別（女）
	 */
	@PageScope
	public boolean senqWoman;

	/**
	 * 性別（女）検索条件保持用
	 */
	@PageScope
	public boolean protectSenqWoman;

	/**
	 * メール種別（PC）
	 */
	@PageScope
	public boolean senqPc;

	/**
	 * メール種別（PC）検索条件保持用
	 */
	@PageScope
	public boolean protectSenqPc;

	/**
	 * メール種別（携帯）
	 */
	@PageScope
	public boolean senqMobile;

	/**
	 * メール種別（携帯）検索条件保持用
	 */
	@PageScope
	public boolean protectSenqMobile;

	/**
	 * 誕生日月
	 */
	@PageScope
	public String birthdayMMCond;

	/**
	 * 誕生日月 検索条件保持用
	 */
	@PageScope
	public String protectBirthdayMMCond;

	/**
	 * 誕生日月リスト
	 */
	@PageScope
	public List<FormListDto> birthdayMMCondItems;

	/**
	 * 誕生日月リスト 検索条件保持用
	 */
	@SubapplicationScope
	public List<FormListDto> protectBirthdayMMCondItems;

	/**
	 * 新規客
	 */
	@PageScope
	public boolean newVisiterFlg;

	/**
	 * 新規客 検索条件保持用
	 */
	@PageScope
	public boolean protectNewVisiterFlg;

	/**
	 * 検索開始年月日 開始
	 */
	@PageScope
	public String schSalesTermSta;

	/**
	 * 検索開始年月日 開始 検索条件保持用
	 */
	@PageScope
	public String protectSchSalesTermSta;

	/**
	 * 検索終了年月日 終了
	 */
	@PageScope
	public String schSalesTermEnd;

	/**
	 * 検索終了年月日 終了 検索条件保持用
	 */
	@PageScope
	public String protectSchSalesTermEnd;

	/**
	 * 売上合計 開始
	 */
	@PageScope
	public Integer schSalesTotalSta;

	/**
	 * 売上合計 終了
	 */
	@PageScope
	public Integer schSalesTotalEnd;

	/**
	 * 売上合計 開始 検索条件保持用
	 */
	@PageScope
	public Integer protectSchSalesTotalSta;

	/**
	 * 売上合計 終了 検索条件保持用
	 */
	@PageScope
	public Integer protectSchSalesTotalEnd;

	/**
	 * 最終来店日 開始
	 */
	@PageScope
	public String schKyaLastPurchaseDateFrom;
	/**
	 * 最終来店日 終了
	 */
	@PageScope
	public String schKyaLastPurchaseDateTo;

	/**
	 * 最終来店日 開始 検索条件保持用
	 */
	@PageScope
	public String protectSchKyaLastPurchaseDateFrom;
	/**
	 * 最終来店日 終了 検索条件保持用
	 */
	@PageScope
	public String protectSchKyaLastPurchaseDateTo;

	/**
	 * 売上担当者コード
	 */
	@PageScope
	public String schSalesTantouCd;

	/**
	 * 売上担当者コード 検索条件保持用
	 */
	@PageScope
	public String protectSchSalesTantouCd;

	/**
	 * 売上店舗リスト
	 */
	@PageScope
	public List<FormListDto> schSalesTantouCdItems;

	/**
	 * 売上店舗リスト 検索条件保持用
	 */
	@SubapplicationScope
	public List<FormListDto> protectSchSalesTantouCdItems;

	/**
	 * 売上店舗コード
	 */
	@PageScope
	public String schOfficeCd;

	/**
	 * 売上店舗コード 検索条件保持用
	 */
	@PageScope
	public String protectSchOfficeCd;

	/**
	 * 売上担当者リスト
	 */
	@PageScope
	public List<FormListDto> schOfficeCdItems;

	/**
	 * 売上担当者リスト 検索条件保持用
	 */
	@SubapplicationScope
	public List<FormListDto> protectSchOfficeCdItems;

	/**
	 * 商品ID
	 */
	@PageScope
	public String schGoodsId;

	/**
	 * 商品ID 検索条件保持用
	 */
	@PageScope
	public String protectSchGoodsId;

	/**
	 * 来店動機コード
	 */
	@PageScope
	public String schDoukiCd;

	/**
	 * 来店動機コード 検索条件保持用
	 */
	@PageScope
	public String protectSchDoukiCd;

	/**
	 * 来店動機リスト
	 */
	@PageScope
	public List<FormListDto> schDoukiCdItems;

	/**
	 * 来店動機リスト 検索条件保持用
	 */
	@SubapplicationScope
	public List<FormListDto> protectSchDoukiCdItems;

	/**
	 * Live Members
	 */
	@PageScope
	public boolean liveMembersFlg;

	/**
	 * Live Members 検索条件保持用
	 */
	@PageScope
	public boolean protectLiveMembersFlg;

	/**
	 * コースチケット複数検索
	 */
	@PageScope
	public boolean schCourseTicketsMultiFlg;

	/**
	 * コースチケット複数検索 検索条件保持用
	 */
	@PageScope
	public boolean protectSchCourseTicketsMultiFlg;

	/**
	 * コースチケット有効期限切れ
	 */
	@PageScope
	public String schCourseTicketsLimit;

	/**
	 * コースチケット有効期限切れ 検索条件保持用
	 */
	@PageScope
	public String protectSchCourseTicketsLimit;

	/**
	 * コースチケット有効期限切れリスト
	 */
	@SubapplicationScope
	public List<FormListDto> schCourseTicketsLimitItems;

	/**
	 * コースチケット有効期限切れリスト 検索条件保持用
	 */
	@SubapplicationScope
	public List<FormListDto> protectSchCourseTicketsLimitItems;

	/**
	 * コースチケット残枚数
	 */
	@PageScope
	public String schCourseTicketsRemnantCount;

	/**
	 * コースチケット残枚数 検索条件保持用
	 */
	@PageScope
	public String protectSchCourseTicketsRemnantCount;

	/**
	 * コースチケット残枚数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> schCourseTicketsRemnantCountItems;

	/**
	 * コースチケット残枚数リスト 検索条件保持用
	 */
	@SubapplicationScope
	public List<FormListDto> protectSchCourseTicketsRemnantCountItems;

	/**
	 * チャージチケット複数検索
	 */
	@PageScope
	public boolean schChargeTicketsMultiFlg;

	/**
	 * チャージチケット複数検索 検索条件保持用
	 */
	@PageScope
	public boolean protectSchChargeTicketsMultiFlg;

	/**
	 * チャージチケット有効期限切れ
	 */
	@PageScope
	public String schChargeTicketsLimit;

	/**
	 * チャージチケット有効期限切れ 検索条件保持用
	 */
	@PageScope
	public String protectSchChargeTicketsLimit;

	/**
	 * コースチケット有効期限切れリスト
	 */
	@SubapplicationScope
	public List<FormListDto> schChargeTicketsLimitItems;

	/**
	 * コースチケット有効期限切れリスト 検索条件保持用
	 */
	@SubapplicationScope
	public List<FormListDto> protectSchChargeTicketsLimitItems;

/*----------------------------------------------*/
/* 選択商品情報項目								*/
/*----------------------------------------------*/
	/**
	 * 商品ID
	 */
	@PageScope
	public String gdsGoodsId;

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

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客一覧Index
	 */
	@PageScope
	public int kokyakuIndex;
	/**
	 * 顧客一覧
	 */
	@PageScope
	public List<KokyakuDto> kokyakuItems;
	/**
	 * 顧客一覧、個別指定顧客リスト項目（顧客名）
	 */
	@PageScope
	public String kyaName;
	/**
	 * 顧客一覧、個別指定顧客リスト項目（住所）
	 */
	@PageScope
	public String kyaAddressDsp;
	/**
	 * 顧客一覧、個別指定顧客リスト項目（メルアド）
	 */
	@PageScope
	public String kyaMailAddress;
	/**
	 * 都道府県リスト
	 */
	@SubapplicationScope
	public List<FormListDto> schKyaAddCdItems;

	/**
	 * 都道府県（エリア）
	 */
	@SubapplicationScope
	public String[] schKyaAddCd;

	/**
	 * 配信設定（顧客区分）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetKokbnItems;
	/**
	 * 配信設定（性別）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetSexItems;
	/**
	 * 配信設定（エリア）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetAreaItems;

	/**
	 * 配信設定（職業）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetJobItems;
	/**
	 * 配信設定（年代）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetGeneItems;
	/**
	 * 配信設定（顧客グループ）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> kyaKanriGrpCdItems;

	/**
	 * 選択顧客リスト
	 */
	@PageScope
	public List<KokyakuDto> selectedokyakuItems;

	/**
	 * 「2. 宛先の選択」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan2Flg = false;
	/**
	 * 「3. 送信内容の確認」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan3Flg = false;

	@SubapplicationScope
	public boolean stepLevel3;

	/**
     * 0:1枚に単一顧客を印刷,1:1枚に複数顧客を印刷
	 */
	@SubapplicationScope
	public String putSheeruKyaku;

	/**
	 * 個人呼称
     * 0:様,1:殿
	 */
	@SubapplicationScope
	public String putKojinSyo;

	/**
	 * 企業呼称
     * 0:担当者抜き(御中),1:担当者(様),2:担当者＋代表者(様)※2部印刷
	 */
	@SubapplicationScope
	public String putKigyoSyo;

	/**
	 * 所属店舗名（ラベル表示用）
	 */
	@PageScope
	public String schOfficeName;

	/**
	 * 検索条件項目（会員ランクリスト）
	 */
	@PageScope
	public List<FormListDto> schMemberRankCdItems;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客名（検索キー）
	 */
	@PageScope
	public String schKyaName;

	/**
	 * メールアドレス（検索キー）
	 */
	@PageScope
	public String schKyaMailAddress;
	/**
	 * 郵便番号（検索キー）
	 */
	@PageScope
	public String schKyaPostNo1;
	/**
	 * 住所（検索キー）
	 */
	@PageScope
	public String schKyaAddress;
	/**
	 * 備考（検索キー）
	 */
	@PageScope
	public String schKyaBikou;

	/**
	 * 顧客コード（追加ボタン押下時に渡される）
	 */
	@PageScope
	public Integer kokyakuCd;

	/**
	 * 会社コード（追加ボタン押下時に渡される）
	 */
	@PageScope
	public Integer companyCd;

	/**
	 * 配信設定（顧客区分）
	 */
	@SubapplicationScope
	public boolean mgTargetKokbn;

	/**
	 * 配信設定（性別）
	 */
	@SubapplicationScope
	//public String mgTargetSex;
	public boolean mgTargetSex;


	/**
	 * 配信設定（エリア）
	 */
	@SubapplicationScope
	public String[] mgTargetArea;

	/**
	 * 配信設定（エリア）検索条件保持用
	 */
	@SubapplicationScope
	public String[] protectMgTargetAreaItems;

	/**
	 * 配信設定（職業）
	 */
	@SubapplicationScope
	public String[] mgTargetJob;

	/**
	 * 配信設定（職業）検索条件保持用
	 */
	@SubapplicationScope
	public String[] protectMgTargetJobItems;

	/**
	 * 配信設定（年代）
	 */
	@SubapplicationScope
	public String[] mgTargetGene;

	/**
	 * 配信設定（年代）検索条件保持用
	 */
	@SubapplicationScope
	public String[] protectMgTargetGeneItems;

	/**
	 * 配信設定（顧客グループ）
	 */
	@SubapplicationScope
	public Integer[] kyaKanriGrpCd;

	/**
	 * 配信設定（顧客グループ)検索条件保持用
	 */
	@SubapplicationScope
	public Integer[] protectKyaKanriGrpCdItems;

	/**
	 * ANDまたはOR
	 */
	@PageScope
	public String schAndor;

	/**
	 * ANDまたはOR 検索条件保持用
	 */
	@PageScope
	public String protectSchAndor;

	/**
	 * キーワード
	 */
	@PageScope
	public String schKyaKeyWord;

	/**
	 * キーワード検索条件保持用
	 */
	@PageScope
	public String protectSchKyaKeyWord;

	/**
	 * 検索顧客数
	 */
	@PageScope
	public Integer kokyakuCnt;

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

	/**
	 * 検索条件項目（会員ランクコード）
	 */
	@PageScope
	public Integer schMemberRankCd;

	/**
	 * 検索条件項目（期限切れ間近）
	 */
	@PageScope
	public boolean schMemberRankLimitFlg;

	/**
	 * 検索条件項目（期限切れ間近 区分）
	 * 1:会員ランクごとに設定した日付で絞込み
	 * 2:日後に期限切れ
	 */
	@PageScope
	public String schMemberRankLimitNoticeKbn;

	/**
	 * 検索条件項目（期限切れ間近 日後）
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 99999999)
	public Integer schMemberRankLimitOverDay;

	/**
	 * 会員ランク機能フラグ
	 */
	@PageScope
	public boolean customizeMemberRankFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00851IfLogic hmma00851IfLogic;

	/**
	 * 選択した顧客のセッションキー
	 */
	public static final String SELECTED_KOKYAKU_LIST_KEY = "hmma00851If_selected_kokyaku";

//	/**
//	 * セッションオブジェクト
//	 */
//	public HttpSession session;

	/**
	 * 顧客グループテーブル共通ロジック
	 */
	public transient HmKokyakuKanriGroupLogic hmKokyakuKanriGroupLogic;

	/**
	 * 顧客移行処理共通ロジック
	 */
	public transient HmKokyakuDataIOLogic hmKokyakuDataIOLogic;

	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;

	/**
	 * その他条件の表示
	 */
	@PageScope
	public boolean step1otherOpen;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma008_hmma00800";

	/**
	 * 配信リストの１画面表示件数
	 */
	private static final Integer TMP_INDIVIDUAL_DISP_CNT = 100;


	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00851If;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00851If;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00851If;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00851If;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00851If;

	/**
	 * 配信メルマガ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00851If;

	/**
	 * 配信リストの現在表示されているページ番号（ajaxで受け取る）
	 */
	public int tmpNowPageNum = 1;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();
        if (this.customizeMemberRankFlg) {
        	this.schMemberRankCdItems = this.hmma00851IfLogic.getMemberRankDtoList(this.getHansokuUserDto().getCompanyCd());
        	this.schMemberRankCdItems.add(new FormListDto("会員ランク未設定", HmConst.MEMBER_RANK_UNSET_CODE));
        }


		this.clearSenqTarget();

    	// 選択商品情報取得
        this.getGoodsInfo();


        // 印刷の種類１、印刷の種類２が変わった場合は初期位置をクリアする
        if (!this.pRegType1.equals(this.prePRegType1)
        		|| !this.pRegType2.equals(this.prePRegType2)) {

        	this.putFormY = 0.0;
        }
        // 印刷の向き(disableの場合、postされてこないのでnullチェック)
        if (this.putFormY != 0.0) {

	        if (this.putPrintDest != null) {
	        	// 印刷の向きが変わったら初期位置変更
	        	this.putFormY = this.putPrintDest.equals(this.prePutPrintDest) ? this.putFormY : 0.0;
	        } else {
	        	// 変更前印刷の向きが存在する場合初期位置変更
	        	this.putFormY = this.prePutPrintDest == null ? this.putFormY : 0.0;
	        }
        }

        // テキストの向き(disableの場合、postされてこないのでnullチェック)
        if (this.putFormY != 0.0) {

	        if (this.putTextDest != null) {
	        	// テキストの向きが変わったら初期位置変更
	        	this.putFormY = this.putTextDest.equals(this.prePutTextDest) ? this.putFormY : 0.0;
	        } else {
	        	// 変更前印刷の向きが存在する場合初期位置変更
	        	this.putFormY = this.prePutTextDest == null ? this.putFormY : 0.0;
	        }

	        // 用紙が初期化されるタイミングにて
	        if (this.putFormY == 0.0) {
	        	// 手動フォント設定も初期化
	            this.initFontSetting();
	        }
        }

        this.prePRegType1 = this.pRegType1;
        this.prePRegType2 = this.pRegType2;
        this.prePutPrintDest = this.putPrintDest;
        this.prePutTextDest = this.putTextDest;


		// コースチケット複数検索の初期状態を有効
		this.schCourseTicketsMultiFlg = true;
		// コースチケット有効期限切れリストの取得
		this.schCourseTicketsLimitItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_TICKETS_LIMIT_MONTH);
		// コースチケット残枚数リストの取得
		this.schCourseTicketsRemnantCountItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_TICKETS_REMNANT_COUNT);
		// チャージチケット複数検索の初期状態を有効
		this.schChargeTicketsMultiFlg = true;
		// チャージチケット有効期限切れリストの取得
		this.schChargeTicketsLimitItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_TICKETS_LIMIT_MONTH);

        // パラメータの読込み
        saveSearchParameter();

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
		this.setAuthority(PAGE_ID);

		//都道府県リストの設定
		this.schKyaAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//選択なし
		if (this.schKyaAddCdItems != null && this.schKyaAddCdItems.size() > 0
				&& !this.schKyaAddCdItems.get(0).getValue().equals("0")) {
			this.schKyaAddCdItems.add(0, new FormListDto(HmConst.SEARCH_LIST_NO_SELECT_STR, "0"));
		}
		//初期値
		if (this.schKyaAddCd == null) {
			this.schKyaAddCd = new String[1];
			this.schKyaAddCd[0] = "0";
		}

		//配信設定（エリア）リストの設定
		if(null == this.mgTargetAreaItems) this.mgTargetAreaItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//選択なし
		if (this.mgTargetAreaItems != null && this.mgTargetAreaItems.size() > 0
				&& !this.mgTargetAreaItems.get(0).getValue().equals("0")) {
			this.mgTargetAreaItems.add(0, new FormListDto(HmConst.SEARCH_LIST_NO_SELECT_STR, "0"));
		}
		//初期値
		if (this.mgTargetArea == null) {
			this.mgTargetArea = new String[1];
			this.mgTargetArea[0] = "0";
		}

		//配信設定（職業）リストの設定
		if(null == this.mgTargetJobItems) this.mgTargetJobItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_JOB_CD);
		//選択なし
		if (this.mgTargetJobItems != null && this.mgTargetJobItems.size() > 0
				&& !this.mgTargetJobItems.get(0).getValue().equals("0")) {
			this.mgTargetJobItems.add(0, new FormListDto(HmConst.SEARCH_LIST_NO_SELECT_STR, "0"));
		}
		//初期値
		if (this.mgTargetJob == null) {
			this.mgTargetJob = new String[1];
			this.mgTargetJob[0] = "0";
		}

		//配信設定（年代）リストの設定
		if(null == this.mgTargetGeneItems) this.mgTargetGeneItems = this.generationLogic.getFormList(this.hansokuUserDto.getCompanyCd());
		//選択なし
		if (this.mgTargetGeneItems != null && this.mgTargetGeneItems.size() > 0
				&& !this.mgTargetGeneItems.get(0).getValue().equals("0")) {
			this.mgTargetGeneItems.add(0, new FormListDto(HmConst.SEARCH_LIST_NO_SELECT_STR, "0"));
		}
		//初期値
		if (this.mgTargetGene == null) {
			this.mgTargetGene = new String[1];
			this.mgTargetGene[0] = "0";
		}

		//配信設定（顧客グループ）リストの設定
		if(null == this.kyaKanriGrpCdItems) this.kyaKanriGrpCdItems = this.hmKokyakuKanriGroupLogic.getKyaKanrilGrpFormList( this.hansokuUserDto.getCompanyCd() );
		//選択なし
		if (this.kyaKanriGrpCdItems != null && this.kyaKanriGrpCdItems.size() > 0
				&& !this.kyaKanriGrpCdItems.get(0).getValue().equals("0")) {
			this.kyaKanriGrpCdItems.add(0, new FormListDto(HmConst.SEARCH_LIST_NO_SELECT_STR, "0"));
		}
		//初期値
		if (this.kyaKanriGrpCd == null) {
			this.kyaKanriGrpCd = new Integer[1];
			this.kyaKanriGrpCd[0] = 0;
		}


        //前画面での情報が入力されていればリンクを有効にする
    	//「2. 宛先の選択」のリンクを有効にするか否か
       	this.pan2Flg = true;

    	//「3. 送信内容の選択」のリンクを有効にするか否か

		int tmpCnt = this.hmma00851IfLogic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());
		this.stepLevel3= tmpCnt != 0;
        if (this.stepLevel3 == true) {
        	this.pan3Flg = true;
        } else {
        	this.pan3Flg = false;
        }

		// ログインユーザーの所属店舗グループが単独かどうかを確認
		TenpoGroupDto dto = this.hmma00851IfLogic.getUserTenpoGroup(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());
		this.affiliationNotAllOffice = (dto != null && !"0".equals(dto.getTenpoGroupKbn()));

        // 誕生日月リスト取得
    	this.birthdayMMCondItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_MONTH_CD);
    	// 売上担当者リストの取得
		this.schSalesTantouCdItems = this.hmma00851IfLogic.getTantouList(this.hansokuUserDto.getCompanyCd(), null, this.hansokuUserDto.getHaUserId(), this.isLimitedDisplayKokyaku1() & this.affiliationNotAllOffice);
		// 売上店舗リストの取得
		this.schOfficeCdItems = this.hmma00851IfLogic.getOfficeList(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), this.isLimitedDisplayKokyaku1() & this.affiliationNotAllOffice);
		// 来店動機リストの取得
		this.schDoukiCdItems = this.hmCommonLogic.getFormList(this.hansokuUserDto.getCompanyCd(), HmConst.HCD_RAITEN_CD);

		// 店舗リストに含まれている店舗が１件かどうかを確認
		this.singleOffice = (schOfficeCdItems.size() == 1);
		// 店舗リストに含まれている店舗が１件の場合、店舗名のラベルと店舗コードを取得
		/*
		if (this.singleOffice) {
			this.schOfficeCd = schOfficeCdItems.get(0).getValue();
			this.schOfficeName = schOfficeCdItems.get(0).getLabel();
		}
		*/

		// パラメータの読込み
		loadSearchParameter();

		return null;
	}

	/**
	 * 画面からの顧客検索処理
	 * @return
	 */
	public Class<?> doTargetSerch() throws IOException {
		return doSerch(true);
	}

	/**
	 * 顧客検索処理
	 * @return
	 */
	public Class<?> doSerch(final boolean initPageFlg) throws IOException {

		if( this.newVisiterFlg == true ) {
			if( GrStr.isBlank( this.schSalesTermSta ) == true || GrStr.isBlank( this.schSalesTermEnd ) == true ) {
				throw new SRuntimeException("Wapp1179");
			}
		}

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt =
			this.hmma00851IfLogic.selCountKokyakuPage(this.hansokuUserDto.getCompanyCd(), this);
		this.kokyakuCnt = this.allDataCnt;

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 顧客一覧の取得（ページ単位）
		this.kokyakuItems =
			this.hmma00851IfLogic.selKokyakuPage(this.hansokuUserDto.getCompanyCd(), this, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

        //検索条件の保持
        if (this.mgTargetArea != null) {
            this.protectMgTargetAreaItems = new String[this.mgTargetArea.length];
            System.arraycopy(this.mgTargetArea, 0, this.protectMgTargetAreaItems, 0, this.mgTargetArea.length);
        } else {
        	this.protectMgTargetAreaItems = null;
        }
        if (this.mgTargetJob != null) {
            this.protectMgTargetJobItems = new String[this.mgTargetJob.length];
            System.arraycopy(this.mgTargetJob, 0, this.protectMgTargetJobItems, 0, this.mgTargetJob.length);
        } else {
        	this.protectMgTargetJobItems = null;
        }
        if (this.mgTargetGene != null) {
            this.protectMgTargetGeneItems = new String[this.mgTargetGene.length];
            System.arraycopy(this.mgTargetGene, 0, this.protectMgTargetGeneItems, 0, this.mgTargetGene.length);
        } else {
        	this.protectMgTargetGeneItems = null;
        }
        if (this.kyaKanriGrpCd != null) {
            this.protectKyaKanriGrpCdItems =new Integer[this.kyaKanriGrpCd.length];
            System.arraycopy(this.kyaKanriGrpCd, 0, this.protectKyaKanriGrpCdItems, 0, this.kyaKanriGrpCd.length);
        } else {
        	this.protectKyaKanriGrpCdItems = null;
        }
    	this.protectSenqPersonal = this.senqPersonal;
    	this.protectSenqCompany = this.senqCompany;
    	this.protectSenqMan = this.senqMan;
    	this.protectSenqWoman = this.senqWoman;
    	this.protectSenqPc = this.senqPc;
    	this.protectSenqMobile = this.senqMobile;
    	this.protectNewVisiterFlg = this.newVisiterFlg;
    	this.protectSchSalesTermSta = this.schSalesTermSta;
    	this.protectSchSalesTermEnd = this.schSalesTermEnd;
    	if (this.birthdayMMCond != null) {
            this.protectBirthdayMMCond = this.birthdayMMCond;
        } else {
        	this.protectBirthdayMMCond = null;
        }
    	this.protectSchSalesTotalSta = this.schSalesTotalSta;
    	this.protectSchSalesTotalEnd = this.schSalesTotalEnd;
    	this.protectSchKyaLastPurchaseDateFrom = this.schKyaLastPurchaseDateFrom;
    	this.protectSchKyaLastPurchaseDateTo = this.schKyaLastPurchaseDateTo;
    	if (this.schSalesTantouCd != null) {
            this.protectSchSalesTantouCd = this.schSalesTantouCd;
        } else {
        	this.protectSchSalesTantouCd = null;
        }
    	if (this.schOfficeCd != null) {
            this.protectSchOfficeCd = this.schOfficeCd;
        } else {
        	this.protectSchOfficeCd = null;
        }
    	if (this.schDoukiCd != null) {
            this.protectSchDoukiCd = this.schDoukiCd;
        } else {
        	this.protectSchDoukiCd = null;
        }
    	this.protectSchGoodsId = this.schGoodsId;
    	this.protectLiveMembersFlg = this.liveMembersFlg;

    	// パラメータの保存
    	saveSearchParameter();

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() throws IOException {

        //検索条件が変更されている可能性があるため保持してたものを戻す
        if (this.protectMgTargetAreaItems != null) {
            this.mgTargetArea = new String[this.protectMgTargetAreaItems.length];
            System.arraycopy(this.protectMgTargetAreaItems, 0, this.mgTargetArea, 0, this.protectMgTargetAreaItems.length);
        } else {
        	this.mgTargetArea = null;
        }
        if (this.protectMgTargetJobItems != null) {
            this.mgTargetJob = new String[this.protectMgTargetJobItems.length];
            System.arraycopy(this.protectMgTargetJobItems, 0, this.mgTargetJob, 0, this.protectMgTargetJobItems.length);
        } else {
        	this.mgTargetJob = null;
        }
        if (this.protectMgTargetGeneItems != null) {
            this.mgTargetGene = new String[this.protectMgTargetGeneItems.length];
            System.arraycopy(this.protectMgTargetGeneItems, 0, this.mgTargetGene, 0, this.protectMgTargetGeneItems.length);
        } else {
        	this.mgTargetGene = null;
        }
        if (this.protectKyaKanriGrpCdItems != null) {
            this.kyaKanriGrpCd =new Integer[this.protectKyaKanriGrpCdItems.length];
            System.arraycopy(this.protectKyaKanriGrpCdItems, 0, this.kyaKanriGrpCd, 0, this.protectKyaKanriGrpCdItems.length);
        } else {
        	this.kyaKanriGrpCd = null;
        }
    	this.senqPersonal = this.protectSenqPersonal;
    	this.senqCompany = this.protectSenqCompany;
    	this.senqMan = this.protectSenqMan;
    	this.senqWoman = this.protectSenqWoman;
    	this.senqPc = this.protectSenqPc;
    	this.senqMobile = this.protectSenqMobile;
    	this.newVisiterFlg = this.protectNewVisiterFlg;
    	this.schSalesTermSta = this.protectSchSalesTermSta;
    	this.schSalesTermEnd = this.protectSchSalesTermEnd;
    	if (this.protectBirthdayMMCond != null) {
            this.birthdayMMCond = this.protectBirthdayMMCond;
        } else {
        	this.birthdayMMCond = null;
        }
    	this.schSalesTotalSta = this.protectSchSalesTotalSta;
    	this.schSalesTotalEnd = this.protectSchSalesTotalEnd;
    	this.schKyaLastPurchaseDateFrom = this.protectSchKyaLastPurchaseDateFrom;
    	this.schKyaLastPurchaseDateTo = this.protectSchKyaLastPurchaseDateTo;
    	if (this.protectSchSalesTantouCd != null) {
            this.schSalesTantouCd = this.protectSchSalesTantouCd;
        } else {
        	this.schSalesTantouCd = null;
        }
    	if (this.protectSchOfficeCd != null) {
            this.schOfficeCd = this.protectSchOfficeCd;
        } else {
        	this.schOfficeCd = null;
        }
    	if (this.protectSchDoukiCd != null) {
            this.schDoukiCd = this.protectSchDoukiCd;
        } else {
        	this.schDoukiCd = null;
        }
    	this.schGoodsId = this.protectSchGoodsId;
    	this.liveMembersFlg = this.protectLiveMembersFlg;

    	// パラメータの読込み
    	loadSearchParameter();

		return this.doSerch(false);
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00851If == null ? 0 : this.page00851If;
		this.clkPrevFlg = this.clkPrevFlg00851If == null ? false : this.clkPrevFlg00851If;
		this.clkNextFlg = this.clkNextFlg00851If == null ? false : this.clkNextFlg00851If;
		this.clkLastFlg = this.clkLastFlg00851If == null ? false : this.clkLastFlg00851If;
		this.lastPageNum = this.lastPageNum00851If == null ? 0 : this.lastPageNum00851If;

		this.page00851If = null;
		this.clkPrevFlg00851If = null;
		this.clkNextFlg00851If = null;
		this.clkLastFlg00851If = null;
		this.lastPageNum00851If = null;
	}

	/**
	 * 検索情報の保持<br>
	 * MEMO: Update 2014/8/27 m.kayahara<br>
	 * 現状コースチケット・チャージチケットのみ対応。<br>
	 * JavascriptでチェックボックスをDisableにしている関係により再描画時のチェックボックスが強制的に値がfalseとなってしまう。<br>
	 * 本関数では他の項目にて初期状態であれば有効、設定済みであれば値を保持する処理を行う<br>
	 * <br>
	 * 【保存タイミング】
	 * <li>初期化時</li>
	 * <li>検索時</li>
	 */
	private void saveSearchParameter() {

		// コースチケット複数検索フラグ
		if( GrStr.isBlank(this.schCourseTicketsLimit) && GrStr.isBlank(this.schCourseTicketsRemnantCount) ) {
			// コースチケットの検索を行わない場合は初期値(true)に戻す
			this.protectSchCourseTicketsMultiFlg = true;
		} else {
			this.protectSchCourseTicketsMultiFlg = this.schCourseTicketsMultiFlg;
		}

    	// コースチケット有効期限切れ
    	this.protectSchCourseTicketsLimit = this.schCourseTicketsLimit;

    	// コースチケット残枚数
    	this.protectSchCourseTicketsRemnantCount = this.schCourseTicketsRemnantCount;

		if( GrStr.isBlank( this.schChargeTicketsLimit ) ) {
			// チャージチケットの検索を行わない場合は初期値(true)に戻す
			this.protectSchChargeTicketsMultiFlg = true;
		} else {
			this.protectSchChargeTicketsMultiFlg = this.schChargeTicketsMultiFlg;
		}
    	// チャージチケット有効期限切れ
    	this.protectSchChargeTicketsLimit = this.schChargeTicketsLimit;
	}

	/**
	 * 検索情報の読込み<br>
	 * MEMO: Update 2014/8/27 m.kayahara<br>
	 * 現行、コースチケット・チャージチケットの複数所持フラグのみ対応<br>
	 * <br>
	 * 【保存タイミング】
	 * <li>描画前処理</li>
	 * <li>自ページ遷移時</li>
	 */
	private void loadSearchParameter() {
    	// コースチケット複数検索
    	this.schCourseTicketsMultiFlg = this.protectSchCourseTicketsMultiFlg;

    	// コースチケット有効期限切れ
    	this.schCourseTicketsLimit = this.protectSchCourseTicketsLimit;

    	// コースチケット残枚数
    	this.schCourseTicketsRemnantCount = this.protectSchCourseTicketsRemnantCount;

    	// チャージチケット複数検索
    	this.schChargeTicketsMultiFlg = this.protectSchChargeTicketsMultiFlg;

    	// チャージチケット有効期限切れ
    	this.schChargeTicketsLimit = this.protectSchChargeTicketsLimit;
	}

	/**
	 * 顧客検索結果のクリア
	 * @return
	 */
	public Class<?> doClear() {

		this.kokyakuItems.clear();

		return null;
	}

	/**
	 * 個別指定顧客リスト編集内容を初期状態に戻す
	 * @return
	 */
	public Class<?> doEditClear() throws IOException {

		//一覧の再検索
		if (this.kokyakuItems != null) {
			this.doSerch(false);
		}

		return null;
	}

	/**
	 * 個別指定顧客リストの初期化
	 * @return
	 */
	public String ajaxInitSelectedList() {

		// 全件数取得
		int tmpAllDataCnt = hmma00851IfLogic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());

   		//ページ番号が0ならば、最後のページを表示
		if (this.tmpNowPageNum == 0) {
			if ((tmpAllDataCnt%Hmma00851IfPage.TMP_INDIVIDUAL_DISP_CNT) == 0) {
				this.tmpNowPageNum = tmpAllDataCnt/Hmma00851IfPage.TMP_INDIVIDUAL_DISP_CNT;
			} else {
				this.tmpNowPageNum = (int)Math.floor(tmpAllDataCnt/Hmma00851IfPage.TMP_INDIVIDUAL_DISP_CNT)+1;
			}
		}

		List<LetterTmpIndividualDto> list;
		int tmpDispCntFrom = 0;
		if (tmpAllDataCnt > 0) {
   			tmpDispCntFrom =(this.tmpNowPageNum-1)*Hmma00851IfPage.TMP_INDIVIDUAL_DISP_CNT;
    		list = this.hmma00851IfLogic.selTmpIndividualBySessionId(
    				this.request.getRequestedSessionId(), tmpDispCntFrom, Hmma00851IfPage.TMP_INDIVIDUAL_DISP_CNT);
		} else {
			list = new ArrayList<LetterTmpIndividualDto>();
		}
		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put("allcnt", tmpAllDataCnt);
		map.put("list", list);
		map.put("tmpNowPageNum", this.tmpNowPageNum);

        String ret = JSON.encode(map);
        list = null;
		return ret;
	}

	/**
	 * 個別指定顧客リストからの除外処理
	 * @return
	 */
	public String ajaxDelSelectedList() {

		LetterTmpIndividualDto dto = this.hmma00851IfLogic.delTmpIndividualByKokyakuCd(this.request.getRequestedSessionId(), this.kokyakuCd, this.getHansokuUserDto().getHaUserId());
		int tmpAllDataCnt = this.hmma00851IfLogic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());

		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put("allcnt", tmpAllDataCnt);
		map.put("dto", dto);

        String ret = JSON.encode(map);
		return ret;
	}

	/**
	 * すべて取消ボタン
	 * @return
	 */
	public Class<?> doAllDelButton() throws IOException {

		this.hmma00851IfLogic.delTmpIndividualBySessionId(this.request.getRequestedSessionId());

		//検索し直してボタンの状態を変える
		this.doSerch(false);

		return null;
	}

	/**
	 * 個別指定顧客リストへの追加処理
	 * @return
	 */
	public LetterTmpIndividualDto ajaxAddSelectedList() {

		//個別指定顧客リストにいるかチェック
		if(this.hmma00851IfLogic.isExistTmpIndividualKokyaku(this.request.getRequestedSessionId(), this.kokyakuCd)){
			return null;
		}
		//テンポラリ配信リストに追加
		this.hmma00851IfLogic.regTmpIndividualKokyaku(this.request.getRequestedSessionId(), this.kokyakuCd, this.getHansokuUserDto().getHaUserId());

		return this.hmma00851IfLogic.selTmpIndividualByKokyakuCd(this.request.getRequestedSessionId(), this.kokyakuCd);
	}

	/**
	 * すべて追加ボタン
	 * @return
	 */
	public Class<?> doAllAddButton() throws IOException {

		this.hmma00851IfLogic.addAllTmpIndividual(this.hansokuUserDto.getCompanyCd(), this);

		//検索し直してボタンの状態を変える
		this.doSerch(false);

		return null;
	}

	/**
	 * 顧客検索結果の有無
	 * @return　
	 */
	public boolean isableKokyakuList() {

    	//検索顧客数
        if (this.kokyakuItems != null && this.kokyakuItems.size() > 0) {
        	return true;
        } else {
        	return false;
        }
	}

	/**
	 *  追加ボタンのラベルのダイナミックプロパティ
	 * @return　function名
	 */
	public boolean getAddButtonDisabled() {
		if (this.kokyakuItems.get(this.kokyakuIndex).isAddFlg()) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 *  追加ボタンのラベルのダイナミックプロパティ
	 * @return　function名
	 */
	public String getAddButtonClass() {
		if (this.kokyakuItems.get(this.kokyakuIndex).isAddFlg()) {
			return "addButtonMG_off";
		} else {
			return "addButtonMG";
		}
	}

	/**
	 *  追加ボタンの名のダイナミックプロパティ
	 * @return　function名
	 */
	public String getAddButtonName() {
		return "addButton"+this.kokyakuItems.get(this.kokyakuIndex).getCompanyCd()+"_"+this.kokyakuItems.get(this.kokyakuIndex).getKokyakuCd();
	}

	/**
	 *  追加ボタンの押下ダイナミックプロパティ
	 * @return　function名
	 */
	public String getAddButtonOnclick() {
		return "addTableRow(" + this.kokyakuItems.get(this.kokyakuIndex).getCompanyCd()+", "+this.kokyakuItems.get(this.kokyakuIndex).getKokyakuCd() + ");";
	}

	/**
	 * 顧客一覧の偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getKorowStyleClass() {
		return (this.kokyakuIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 顧客一覧のメルマガ購読フラグがtrueかどうか判定
	 * @return　
	 */
	public boolean isMgFlg1() {

		if(true == this.kokyakuItems.get(this.kokyakuIndex).isMgFlg()){
			return true;
		}else{
			return false;
		}
	}
	/**
	 * 顧客一覧のメルマガ購読フラグがfalseかどうか判定
	 * @return　
	 */
	public boolean isNotMgFlg1() {

		if(true == this.kokyakuItems.get(this.kokyakuIndex).isMgFlg()){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * DMユーザ定義用紙レイアウト編集へ遷移
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	public Class<?> doNext() throws IOException {
		// 宛先が0件

		int intChk = this.hmma00851IfLogic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());
		if (intChk == 0) {
			FacesMessageUtil.addInfoMessage("Eapp1083");
			return null;
		}
		this.clearSenqTarget();

		return doHmma00808();
	}

	/**
	 * @return
	 */
	public Class<?> doHmma00800() {
		this.session.setAttribute(Hmma00851IfPage.SELECTED_KOKYAKU_LIST_KEY, null);
		return Hmma00800Page.class;
	}

	/**
	 * @return
	 */
	public Class<?> doHmma00808() {

		this.session.setAttribute(Hmma00851IfPage.SELECTED_KOKYAKU_LIST_KEY, null);

		this.firstFlg = true;
		this.initFormFlg = false;
		this.initFlg = false;
		//用紙サイズが0ならば表示位置がセットされていない
		if (this.putFormY == 0.0) {
			this.setXYFlg = false;
		} else {
			this.setXYFlg = true;
		}
		//pdfの作成でエラーになる
		//this.blnConf = true;
		this.mgTargetKbn = "2";
		return Hmma00808Page.class;
	}


	/**
	 * 検索条件クリア
	 * @return　
	 */
	private void clearSenqTarget() {

//		mgTargetKokbn = null;
//		mgTargetSex = null;
		mgTargetArea = null;
		mgTargetJob = null;
		mgTargetGene = null;
		kyaKanriGrpCd = null;
		this.newVisiterFlg = false;
    	this.schSalesTermSta = null;
    	this.schSalesTermEnd = null;
    	this.schSalesTotalSta = null;
    	this.schSalesTotalEnd = null;
    	this.schKyaLastPurchaseDateFrom = null;
    	this.schKyaLastPurchaseDateTo = null;
    	this.schSalesTantouCd = null;
    	this.schOfficeCd = null;
    	this.schGoodsId = null;
    	this.schDoukiCd = null;
    	this.liveMembersFlg = false;

	}

	/**
	 * 決定ボタン処理
	 */
	public Class<?> doDecide() {

		return Hmma00800Page.class;
	}

	/**
	 * 戻るボタン処理
	 */
	public Class<?> doBackPage() throws IOException {

		//編集を元に戻す
		this.doEditClear();

		return Hmma00800Page.class;
	}

//	/**
//	 * 検索条件クリア
//	 * @return　
//	 */
//	private void clearMgTarget() {
//
////		mgTargetKokbn = null;
////		mgTargetSex = null;
//		mgTargetArea = null;
//		mgTargetJob = null;
//		mgTargetGene = null;
//		//kyaKanriGrpCd = null;
//
//	}

	/**
	 * 商品選択ボタン押下
	 * @return
	 */
	public Class<Hmma00554IfPage> doSelectGoods() {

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
				GoodsDto goodsDto = this.hmma00851IfLogic.getGoods( this.getHansokuUserDto().getCompanyCd(), this.schGoodsId );
				if( goodsDto != null ) {
					this.gdsGoodsId = goodsDto.getGdsGoodsId();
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
	 * 顧客グループ選択のdisabled
	 * @return
	 */
	public boolean getKyaKanriGrpCdDisabled() {
		if( this.kyaKanriGrpCdItems == null || this.kyaKanriGrpCdItems.size() == 0 ) {
			return true;
		} else {
			return false;
		}
	}

    /*----------------------------------------------*/
    /* プロパティ								　　*/
    /*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 *  その他検索条件の表示
	 * @return　cssのクラス名
	 */
	public String getstep1otherStyle() {
		if (this.step1otherOpen) {
			return "";
		} else {
			return "display:none;";
		}
	}

	/**
	 * その他検索条件画像表示
	 * @return
	 */
	public String getopenCloseSrc() {
		if (this.step1otherOpen) {
			return "../../../img/hmma/buttons/close_detail.gif";
		} else {
			return "../../../img/hmma/buttons/open_detail.gif";
		}
	}


	/**
	 * step1と2の矢印画像
	 * @return　
	 */
	public String getstep1to2ImgSrc() {

        if (this.pan2Flg) {
        	return "../../../img/hmma/step/step_end_on.gif";
        } else {
        	return "../../../img/hmma/step/step_on_off_.gif";
        }
	}
	/**
	 * step2のパン屑クラス
	 * @return　
	 */
	public String getstep2PanClass() {

        if (this.pan2Flg) {
        	return "stepOn";
        } else {
        	return "stepOff";
        }
	}

	/**
	 * step2と3の矢印画像
	 * @return　
	 */
	public String getstep2to3ImgSrc() {

        if (this.pan2Flg && this.pan3Flg) {
        	return "../../../img/hmma/step/step_on_end.gif";
        } else {
        	return "../../../img/hmma/step/step_on_off_.gif";
        }
	}

	/**
	 * step3のパン屑クラス
	 * @return　
	 */
	public String getstep3PanClass() {

        if (this.pan3Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage008('00851If','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage008('00851If','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00851If = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00851If;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return Hmma00851IfPage.TMP_INDIVIDUAL_DISP_CNT.toString();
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
	 * 手動フォント設定を初期化する。
	 */
	private void initFontSetting() {

		// 宛先郵便番号フォントサイズを初期化
		this.putFontSizeAtePost = BigDecimal.valueOf(22);
		// 宛先住所フォントサイズを初期化
		this.putFontSizeAteAddress = BigDecimal.valueOf(14);
		// 宛先氏名フォントサイズを初期化
		this.putFontSizeAte = BigDecimal.valueOf(20);
		// 差出人郵便番号フォントサイズを初期化
		this.putFontSizeSashiPost = BigDecimal.valueOf(11);
		// 差出人住所フォントサイズを初期化
		this.putFontSizeSashiAddress = BigDecimal.valueOf(11.5);
		// 差出人氏名フォントサイズを初期化
		this.putFontSizeSashi = BigDecimal.valueOf(12);
		// 宛先住所改行入力領域をクリア
		this.putTextAteAddress = StringUtils.EMPTY;
		// 宛先氏名改行入力領域をクリア
		this.putTextAte = StringUtils.EMPTY;
		// 差出人住所改行入力領域をクリア
		this.putTextSashiAddress = StringUtils.EMPTY;
		// 差出人氏名改行入力領域をクリア
		this.putTextSashi = StringUtils.EMPTY;
	}
}
