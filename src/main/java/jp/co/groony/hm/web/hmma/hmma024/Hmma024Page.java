/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;



import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.ArrayUtils;
import org.seasar.framework.container.annotation.tiger.Binding;
import org.seasar.framework.container.annotation.tiger.BindingType;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ApproachGoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.GoodsWorkDetailsDao;
import jp.co.groony.hm.dto.ApproachGoodsDto;
import jp.co.groony.hm.dto.ChangeDateTimeDto;
import jp.co.groony.hm.dto.ChmMaterialGroupExpDto;
import jp.co.groony.hm.dto.CourseTicketsDetailsDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDataTransitionDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsOptionMappingDto;
import jp.co.groony.hm.dto.GoodsSpecificEquipmentDto;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.dto.GoodsWorkLinkDto;
import jp.co.groony.hm.dto.KokyakuGroupGoodsAmountDto;
import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDetailsDto;
import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDto;
import jp.co.groony.hm.dto.ProcessDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsHistoryDto;
import jp.co.groony.hm.logic.GoodsGroupLogic;
import jp.co.groony.hm.logic.GoodsGroupWorkLogic;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.hm.logic.GoodsWorkLogic;
import jp.co.groony.hm.logic.HmServiceLogic;
import jp.co.groony.hm.logic.MasterMenteLogic;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.web.hmma.hmma090.Hmma090A3Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

/**
 * 商品管理の機能階層スーパークラス
 * @author T.Anzawa
 *
 */
public abstract class Hmma024Page extends HmmaPage{

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	@PageScope
	public SalesMonthlyMembershipFeeGoodsDto salesMonthlyMembershipFeeGoodsDto;
	/**
	 * 存在チェック用の商品名（ajaxパラメータ）
	 */
	@PageScope
	public String chkGoodsName;
	/**
	 * ポイント付与単位名称
	 */
	@PageScope
	public String pointCreatePriceName;
	/**
	 * 回目
	 */
	@PageScope
	public Integer roundNo;

	/**
	 * 回目
	 */
	@PageScope
	public Integer mmfgdRoundNo;
	/**
	 * 店舗グループ（ajaxパラメータ）
	 */
	@PageScope
	public String changeTenpoGroupNo;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 商品登録、編集画面で選択したタブのindex
	 */
	@SubapplicationScope
	public Integer currentTabIndex;


	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02400;
	/**
	 * 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02400;
	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02400;
	/**
	 * 商品一覧画面の検索キー（商品ID）
	 */
	@SubapplicationScope
	public String schGoodsId;
	/**
	 * 商品一覧画面の検索キー（メーカー番号）
	 */
	@SubapplicationScope
	public String schMakerCd;
	/**
	 * 商品一覧画面の検索キー（商品名）
	 */
	@SubapplicationScope
	public String schGoodsName;
	/**
	 * 商品一覧画面の検索キー（頭文字 ※正規表現）
	 */
	@SubapplicationScope
	public String schKashira;
	/**
	 * 商品一覧画面の絞込みキー（商品グループ）
	 */
	@SubapplicationScope
	public String schGoodsGroup;
	/**
	 * 商品一覧画面の絞込みキー（診療区分）
	 */
	@SubapplicationScope
	public String schMedicalKbn;
	/**
	 * 商品一覧画面の絞込みキー（原材料グループ）
	 */
	@SubapplicationScope
	public String schMaterialGroup;
	/**
	 * 商品一覧画面の絞込みキー（店舗コード）
	 */
	@SubapplicationScope
	public Integer schOfficeCd;
	/**
	 * 商品一覧画面の絞込みキー（店舗グループNO）
	 */
	@SubapplicationScope
	public Integer schTenpoGroupNoSingle;

	/**
	 * 商品一覧画面の店舗コード単独フラグ
	 */
	@SubapplicationScope
	public boolean singleOffice;

	/**
	 * 商品一覧画面の店舗名
	 */
	@SubapplicationScope
	public String schOfficeName;

	/**
	 * 購入済月会費商品履歴
	 */
	@SubapplicationScope
	public SalesMonthlyMembershipFeeGoodsHistoryDto salesMonthlyMembershipFeeGoodsHistoryDto;

	/**
	 * 購入済月会費商品DTO
	 *
	 */
	@SubapplicationScope
	public SalesMonthlyMembershipFeeGoodsDto targetSalesMonthlyMembershipFeeGoodsDto;

	/**
	 * 編集可能
	 */
	@SubapplicationScope
	public boolean isEditEnabled;

	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum24EF1;

	/**
	 * 月会費制-購入一覧１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit24EF1;
	/**
	 * 月会費制-購入一覧絞込みキー（部門コード）
	 */
	@SubapplicationScope
	public Integer schSectionCd;

//	/**
//	 * 検索入力フォームを開いているかどうか、
//	 * 判断するためのフラグ
//	 */
//	@SubapplicationScope
//	public boolean searchOpendFlg;

	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02470;
	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02470;

	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum024E4;

	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit024E4;

	/**
	 * 商品一覧画面の引継項目
	 */
	public static final String TAKE_OVER_PROPERTIES_02400 =
		"pageNum02400,sortType02400,pageLimit02400,schGoodsId,schGoodsName,schmakerCd," +
		"schMaterialGroup,schKashira,schGoodsGroup,schTenpoGroup,selectSalesKbnTab02400,schOfficeCd,taiouGoodsItems,optionCheck,schSectionCd";

	/**
	 * よく使う商品 店舗一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02460;
	/**
	 * よく使う商品 店舗一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02460;
	/**
	 * よく使う商品 店舗一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02460;

	/**
	 * お勧め商品 店舗一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02465;
	/**
	 * お勧め商品 店舗一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02465;
	/**
	 * お勧め商品 店舗一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02465;

	/**
	 * 在庫管理 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02440;
	/**
	 * 在庫管理 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02440;

	/**
	 * 在庫管理 入出庫履歴一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType0244A;
	/**
	 * 在庫管理 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02440;

	/**
	 * 棚卸 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02442;
//	棚卸ソート機能無し
//	/**
//	 * 棚卸 商品一覧画面のソートタイプ
//	 */
//	@SubapplicationScope
//	public String sortType02442;
	/**
	 * 棚卸 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02442;

	/**
	 * 過去の棚卸一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02443;
//	過去の棚卸一覧ソート機能無し
//	/**
//	 * 過去の棚卸一覧画面のソートタイプ
//	 */
//	@SubapplicationScope
//	public String sortType02443;
	/**
	 * 過去の棚卸一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02443;

	/**
	 * 適正在庫設定画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02445;
	/**
	 * 適正在庫設定画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02445;
	/**
	 * 適正在庫設定画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02445;

	/**
	 * 注文リスト一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02446;
//	注文リスト一覧ソート機能無し
//	/**
//	 * 注文リスト一覧画面のソートタイプ
//	 */
//	@SubapplicationScope
//	public String sortType02446;
	/**
	 * 注文リスト一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02446;

	/**
	 * 注文リスト作成画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02447;
//	注文リスト作成ソート機能無し
//	/**
//	 * 注文リスト作成画面のソートタイプ
//	 */
//	@SubapplicationScope
//	public String sortType02447;
	/**
	 * 注文リスト作成画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02447;

	/**
	 * 注文リスト閲覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02448;
//	注文リスト閲覧ソート機能無し
//	/**
//	 * 注文リスト閲覧画面のソートタイプ
//	 */
//	@SubapplicationScope
//	public String sortType02448;
	/**
	 * 注文リスト閲覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02448;

	/**
	 * 在庫管理 入庫管理一覧のページ番号
	 */
	@SubapplicationScope
	public int pageNum02449;
	/**
	 * 在庫管理 入庫管理一覧の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02449;

	/**
	 * 検索条件項目（商品名）
	 */
	@SubapplicationScope
	public String schGoodsName02484;

	/**
	 * 検索条件項目（商品グループ）
	 */
	@SubapplicationScope
	public String schGoodsGroup02484;

	/**
	 * 検索条件項目（店舗名）
	 */
	@SubapplicationScope
	public String schOfficeCd02484;

	/**
	 * 新商品金額登録画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02484;
	/**
	 * 新商品金額登録画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02484;
	/**
	 * 新商品金額登録画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02484;

	/**
	 * 入出庫履歴一覧のページ番号
	 */
	@SubapplicationScope
	public int pageNum0244A;

	/**
	 * 入出庫履歴一覧のデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit0244A;

	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum0244B;
	/**
	 * 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType0244B;
	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit0244B;

	/**
	 * 税率一括設定画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum024B2;
	/**
	 * 税率一括設定画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType024B2;
	/**
	 * 税率一括設定画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit024B2;

	/**
	 * 領収書区分登録画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum024D1;
	/**
	 * 領収書区分登録画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType024D1;
	/**
	 * 領収書区分登録画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit024D1;

	/**
	 * Sort type of monthly membership list screen
	 */
	@SubapplicationScope
	public String sortType024E6;

	/**
	 * Page number on the monthly membership list screen
	 */
	@SubapplicationScope
	public int pageNum024E6A1;

	/**
	 * Page number 更新履歴
	 */
	@SubapplicationScope
	public int pageNum024F2;

	/**
	 * Number of data displayed per page on the monthly membership list screen
	 */
	@SubapplicationScope
	@Required
	public String pageLimit024E6A1;

	/**
	 * 更新履歴画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit024F2;

	/**
	 * Sort type of sales monthly membership history list screen
	 */
	@SubapplicationScope
	public String sortType024E6A1;

	/**
	 * page number for E7 Screen
	 */
	@SubapplicationScope
	public int pageNum024E7;

	/**
	 * Number of data displayed per page on the e7 screen
	 */
	@SubapplicationScope
	@Required
	public String pageLimit024E7;

	/**
	 * Sort type of e7 screen
	 */
	@SubapplicationScope
	public String sortType024E7;

	/**
	 * page number for E8 Screen
	 */
	@SubapplicationScope
	public int pageNum024E8;

	/**
	 * Number of data displayed per page on the e8 screen
	 */
	@SubapplicationScope
	@Required
	public String pageLimit024E8;

	/**
	 * Sort type of e8 screen
	 */
	@SubapplicationScope
	public String sortType024E8;

	/**
	 * page number for E9 Screen
	 */
	@SubapplicationScope
	public int pageNum024E9;

	/**
	 * Number of data displayed per page on the e7 screen
	 */
	@SubapplicationScope
	@Required
	public String pageLimit024E9;

	/**
	 * Sort type of e9 screen
	 */
	@SubapplicationScope
	public String sortType024E9;

	/*----------------------------------------------*/
	/* 商品登録画面、商品編集画面 								*/
	/*----------------------------------------------*/
	/**
	 * 編集区分(0:新規、1:編集)
	 */
	@SubapplicationScope
	public Integer editKbn;
	/**
	 * 工程回目編集区分(0:All、1:List Row)
	 */
	@SubapplicationScope
	public Integer processRoundEditKbn = -1;
	/*----------------------------------------------*/
	/* １．商品基本情報 							*/
	/*----------------------------------------------*/
	/**
	 * 登録日時
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * 所属店舗グループ（プルダウン）
	 */
	@SubapplicationScope
	@Required(target="doInsert,doUpdate")
	public Integer tenpoGroup;
	/**
	 * 所属店舗グループ
	 * 所属店舗グループを変更した場合、店舗一覧を取り直すための比較用
	 */
	@SubapplicationScope
	public Integer tenpoGroupHid;
	/**
	 * 商品グループ（プルダウン）
	 */
	@SubapplicationScope
	@Required(target="doInsert,doUpdate")
	public String goodsGroup;
	/**
	 * 商品ID
	 */
	@SubapplicationScope
	public String goodsId;
	/**
	 * 商品グループ（選択リストが空の場合、値がポストされないのでこちらに保存）
	 */
	@SubapplicationScope
	@Required(target="doInsert,doUpdate")
	public String goodsGroupSelected;
	/**
	 * 商品名
	 */
	@SubapplicationScope
	@Required(target="doInsert,doUpdate,doHmma02406a,doHmma02406c")
	@Length(maximum=100, target="doInsert,doUpdate,doHmma02406a,doHmma02406c")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert,doUpdate,doHmma02406a,doHmma02406c")
	public String goodsName;
	/**
	 * 商品名（更新前）
	 */
	@SubapplicationScope
	public String goodsNameOld;
	/**
	 * 商品名フリガナ
	 */
	@SubapplicationScope
	@Length(maximum=100, target="doInsert,doUpdate")
	@RegularExpression( messageId="Eapp0014",pattern = "^[ァ-ヶー 　０-９]*$", target="doInsert,doUpdate")
	public String goodsNameKana;
	/**
	 * 商品略称
	 */
	@SubapplicationScope
	@Length(maximum=10, target="doInsert,doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert,doUpdate")
	public String abbreviateGoodsName;
	/**
	 * 商品金額フラグ（0：一括、1：店舗ごと）
	 */
	@SubapplicationScope
	//@Required(target="doInsert,doUpdate,doSetValue") チケットでdisabledにしたとき値が取れないので外した ikemoto
	public String gdsGoodsPriceFlg;
	/**
	 * アプローチ商品フラグ（0：一括、1：店舗ごと）
	 */
	@SubapplicationScope
	public String gdsApproachFlg;
	/**
	 * 工程編集フラグ（0：一括、1：店舗ごと）
	 */
	@SubapplicationScope
	public String processSetFlg;
	/**
	 * 商品金額
	 */
	@SubapplicationScope
	@Required(target="doHmma02406a")
	@NumberLength(integralMax=6, target="doInsert,doUpdate,doSetValue,doHmma02406a")
	@NumberConverter(pattern="#,###")
	public Integer gddGoodsPrice;
	/**
	 * 商品原価
	 */
	@SubapplicationScope
	@NumberLength(integralMax=6, target="doInsert,doUpdate,doSetValue,doHmma02406a")
	@NumberConverter(pattern="#,##0")
	public Integer gddGoodsCost;
	/**
	 * 金額手動入力フラグ
	 */
	@SubapplicationScope
	public boolean gddPriceInputFlg;
	/**
	 * 商品画像
	 */
	@SubapplicationScope
	@Binding(bindingType=BindingType.MAY)
	public UploadedFile uploadedFile;
	/**
	 * 商品画像ファイル名
	 */
	@SubapplicationScope
	public String goodsImage;
	/**
	 * ポイントフラグ（0：一括、1：店舗ごと）
	 */
	@SubapplicationScope
//	@Required(target="doInsert,doUpdate,doSetValue")
	public String gdsPointFlg;
	/**
	 * ポイント区分
	 */
	@SubapplicationScope
	public String gddPointKbn;
//	/**
//	 * 手動設定ポイント
//	 */
//	@SubapplicationScope
//	@Required(target="doInser,doUpdatet,doSetValue")
//	@NumberLength(integralMax=9, target="doInsert,doUpdate,doSetValue")
//	public Integer gddManualPoint;
	/**
	 * レコメンド対応フラグ
	 */
	@SubapplicationScope
	public boolean recomendFlg;
	/**
	 * 売上区分
	 */
	@SubapplicationScope
	@Required(target="doInsert,doUpdate,doSetValue")
	public String goodsSalesKbn;

	/**
	 * 商品ごと作業時間
	 */
	@SubapplicationScope
	@Required(target="doInsert,doUpdate,doSetValue")
	public String workTimeFlg;
	/**
	 * 商品ごとの作業時間（時間）
	 */
	@SubapplicationScope
	@Required(target="doInsert,doUpdate,doSetValue")
	public String workTimeHh;
	/**
	 * 商品ごとの作業時間（分）
	 * 更新でnullのとき、リストの先頭（-1）が選択され、IEで値が取れたり、取れなかったりするので必須エラーに引っかかるから
	 * RequiredのtargetからdoUpdateを外す
	 *
	 */
	@SubapplicationScope
	@Required(target="doInsert,doSetValue")
	public String workTimeMm;
	/**
	 * 商品ごとの作業時間（時間）リスト
	 */
	@SubapplicationScope
	public List<HashMap<String, String>> workTimeHhItems;
	/**
	 * 商品ごとの作業時間（分）リスト
	 */
	@SubapplicationScope
	public List<HashMap<String, String>> workTimeMmItems;

	/**
	 * 商品ごとの最終予約可能時間（時間）
	 */
	@SubapplicationScope
	@Required(target="doInsert,doUpdate,doSetValue")
	public String lastReservationTimeHh;
	/**
	 * 商品ごとの最終予約可能時間（分）
	 * 更新でnullのとき、リストの先頭（-1）が選択され、IEで値が取れたり、取れなかったりするので必須エラーに引っかかるから
	 * RequiredのtargetからdoUpdateを外す
	 *
	 */
	@SubapplicationScope
	@Required(target="doInsert,doSetValue")
	public String lastReservationTimeMm;
	/**
	 * 商品ごとの最終予約可能時間（時間）リスト
	 */
	@SubapplicationScope
	public List<HashMap<String, String>> lastReservationTimeHhItems;
	/**
	 * 商品ごとの最終予約可能時間（分）リスト
	 */
	@SubapplicationScope
	public List<HashMap<String, String>> lastReservationTimeMmItems;

	/**
	 * 仕入先フラグ（0：一括、1：店舗ごと）
	 */
	@SubapplicationScope
	public String gdsSupplierFlg;
	/**
	 * 仕入先（プルダウン）
	 */
	@SubapplicationScope
	public Integer gddSupplierCd;
	/**
	 * 仕入先名
	 */
	@SubapplicationScope
	public String gddSupplierName;
	/**
	 * 同一業務商品（プルダウン）
	 */
	@SubapplicationScope
	@Required(target="doInsertGoodsWork,doUpdateGoodsWork")
	public String sameGoodsSell;
	/**
	 * 同一店販商品（プルダウン）
	 */
	@SubapplicationScope
	@Required(target="doInsert,doUpdate")
	public String sameGoodsWork;
	/**
	 * 公開商品コード
	 */
	@SubapplicationScope
	@Length(maximum=20, target="doInsert,doUpdate")
	@RegularExpression(messageId="Wapp0021",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, target="doInsert,doUpdate")
	public String gdsPublicGoodsCd;
	/**
	 * メーカー品番
	 */
	@SubapplicationScope
	@Length(maximum=20, target="doInsert,doUpdate")
	@RegularExpression(messageId="Wapp0021",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, target="doInsert,doUpdate")
	public String gdsManufacturerPartNumber;
	/**
	 * 診療区分
	 */
	@SubapplicationScope
	@Required(target="doInsert,doUpdate")
	public String medicalKbn;
	/**
	 * 実費・物販区分
	 */
	@SubapplicationScope
	@Required(target="doInsert,doUpdate")
	public String actualExpenseGoodsSaleKbn;
	/**
	 * トータル時間算出フラグ（0：一括、1：店舗ごと）
	 */
	@SubapplicationScope
	public String totalTimeFlg;
	/**
	 * トータル時間算出区分
	 */
	@SubapplicationScope
	public Boolean totalTimeKbn;
	/**
	 * 業務商品紐付フラグ（0：一括、1：店舗ごと）
	 */
	@SubapplicationScope
	public String goodsWorkLinkFlg;

	//業務商品
	/**
	 * 業務商品ID
	 */
	@SubapplicationScope
	public String goodsWorkId;
	/**
	 * 業務商品名
	 */
	@SubapplicationScope
	@Required(target="doInsertGoodsWork,doUpdateGoodsWork")
	@Length(maximum=100, target="doInsertGoodsWork,doUpdateGoodsWork")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsertGoodsWork,doUpdateGoodsWork")
	public String goodsWorkName;

    /**
     * 合計回数
     */
	@SubapplicationScope
    public Integer totalSubscriptionRound;

	/**
     * 期限日
     */
	@SubapplicationScope
	public Integer deadLine;

	/**
     * 利用回数/月間
     */
	@SubapplicationScope
	@Required(target="doHmma024E6")
    public  Integer usageFrequency;

    /**
     * 利用回数/月間
     */
    @SubapplicationScope
    public boolean  subscriptionUsageCountFlag;

    /**
     * 売上計上日
     */
    @SubapplicationScope
    public Integer salesPostingDate;

    /**
     * チケット合計施術時間（分）
     */
    @PageScope
    public Integer totalSubscriptionWorkingMins;

	/**
	 * 業務商品名（更新前）
	 */
	@SubapplicationScope
	public String goodsWorkNameOld;
	/**
	 * 業務商品名フリガナ
	 */
	@SubapplicationScope
	@Length(maximum=100, target="doInsertGoodsWork,doUpdateGoodsWork")
	@RegularExpression( messageId="Eapp0014",pattern = "^[ァ-ヶー 　０-９]*$", target="doInsertGoodsWork,doUpdateGoodsWork")
	public String goodsWorkNameKana;
	/**
	 * 所属店舗グループ（プルダウン）（業務商品用）
	 */
	@SubapplicationScope
	@Required(target="doInsertGoodsWork,doUpdateGoodsWork")
	public Integer tenpoGroupWork;
	/**
	 * 所属店舗グループ（業務商品用）
	 * 所属店舗グループを変更した場合、店舗一覧を取り直すための比較用
	 */
	@SubapplicationScope
	public Integer tenpoGroupWorkHid;
	/**
	 * 業務商品グループ（プルダウン）
	 */
	@SubapplicationScope
	@Required(target="doInsertGoodsWork,doUpdateGoodsWork")
	public String goodsGroupWork;
	/**
	 * 業務商品グループ（選択リストが空の場合、値がポストされないのでこちらに保存）
	 */
	@SubapplicationScope
	@Required(target="doInsertGoodsWork,doUpdateGoodsWork")
	public String goodsGroupWorkSelected;
	/**
	 * 同一店販商品（選択リストが空の場合、値がポストされないのでこちらに保存）
	 */
	@SubapplicationScope
//	@Required(target="doInsertGoodsWork,doUpdateGoodsWork")
	public String sameGoodsSellSelected;
	/**
	 * 同一業務商品（選択リストが空の場合、値がポストされないのでこちらに保存）
	 */
	@SubapplicationScope
//	@Required(target="doInsertGoodsWork,doUpdateGoodsWork")
	public String sameGoodsWorkSelected;
	/**
	 * 仕入先フラグ（0：一括、1：店舗ごと）（業務商品用）
	 */
	@SubapplicationScope
	public String gwSupplierFlg;
	/**
	 * 仕入先（プルダウン）（業務商品用）
	 */
	@SubapplicationScope
	public Integer gwdSupplierCd;
	/**
	 * 仕入先名（業務商品用）
	 */
	@SubapplicationScope
	public String gwdSupplierName;
	/**
	 * 商品原価フラグ（0：一括、1：店舗ごと）（業務商品用）
	 */
	@SubapplicationScope
	public String gwGoodsCostFlg;
	/**
	 * 商品原価（業務商品用）
	 */
	@SubapplicationScope
	@NumberLength(integralMax=6, target="doInsertGoodsWork,doUpdateGoodsWork")
	@NumberConverter(pattern="#,##0")
	public Integer gwdGoodsCost;

	/**
	 * 公開商品コード（業務商品用）
	 */
	@SubapplicationScope
	@Length(maximum=20, target="doInsertGoodsWork,doUpdateGoodsWork")
	@RegularExpression(messageId="Wapp0021",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, target="doInsertGoodsWork,doUpdateGoodsWork")
	public String gwPublicGoodsCd;
	/**
	 * メーカー品番（業務商品用）
	 */
	@SubapplicationScope
	@Length(maximum=20, target="doInsertGoodsWork,doUpdateGoodsWork")
	@RegularExpression(messageId="Wapp0021",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, target="doInsertGoodsWork,doUpdateGoodsWork")
	public String gwManufacturerPartNumber;
	/**
	 * 使用回数算出区分（true：表示、false：非表示）
	 */
	@SubapplicationScope
	public Boolean usageCountKbn;
	/**
	 * 使用回数算出表示順
	 */
	@SubapplicationScope
	public Integer usageCountDspOrder;
	/**
	 * チケット（回数券）区分
	 */
	@SubapplicationScope
	@Required(target="doInsert,doUpdate")
	public String gdsTicketKbn;

	/**
	 * 会計時指定フラグ
	 */
	@SubapplicationScope
	public Boolean ticketAccountInputFlg;

	/**
	 * コースチケット利用可能日数フラグ（falseで無期限）
	 */
	@SubapplicationScope
	public Boolean limitDaysFlg;
	/**
	 * コースチケット利用可能日数
	 */
	@SubapplicationScope
	public Integer limitDays;
	/**
	 * コースチケット詳細表示リスト
	 */
	@SubapplicationScope
	public List<CourseTicketsDetailsDto> courseTicketsDetailsDtoItems;
	/**
	 * コースチケット詳細表示リスト
	 */
	@SubapplicationScope
	public List<CourseTicketsDetailsDto> courseTicketsDetailsDtoDispItems;
	/**
	 * コースチケット詳細リストインデックス
	 */
	@SubapplicationScope
	public int courseTicketsDetailsDtoDispIndex;

	/**
	 * コースチケット詳細
	 */
	@SubapplicationScope
	public CourseTicketsDetailsDto courseTicketsDetailsDto;

	/**
	 * コースチケット商品金額フラグ（0：一括、1：店舗ごと）
	 */
	@SubapplicationScope
	public String gdsCourseTicketPriceFlg;

	/**
	 * 月会費詳細リスト
	 */
	@SubapplicationScope
	public List<MonthlyMembershipFeeGoodsDetailsDto> monthlyMembershipFeeGoodsDetailsDtoItems;

	/**
	 * Items List of SalesMonthlyMembershipFeeGoodsDetailsDto
	 */
	@SubapplicationScope
	public List<SalesMonthlyMembershipFeeGoodsDetailsDto> salesMonthlyMembershipFeeGoodsDetailsDtoItems;

	/**
	 * チャージチケット利用可能日数フラグ（falseで無期限）
	 */
	@SubapplicationScope
	public Boolean chargeLimitDaysFlg;
	/**
	 * チャージチケット利用可能日数
	 */
	@SubapplicationScope
	public Integer chargeLimitDays;

	/**
	 * コースチケット頭金最低金額
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,###")
	public Integer courseGdsHandselMin;

	/**
	 * チャージチケット頭金最低金額
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,###")
	public Integer chargeGdsHandselMin;

	/**
	 * チャージチケット チケット販売金額
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,###")
	public Integer chargeInitialGoodsPrice;

	/**
	 * チャージチケット チャージ(入金)金額
	 */
	@SubapplicationScope
	@NumberConverter(pattern="#,###")
	public Integer chargeInitialAvailablePrice;

	/**
	 * Live Membersへの表示設定フラグ（0：一括、1：店舗ごと）
	 */
	@SubapplicationScope
	@Required(target="doInsert,doUpdate,doSetValue")
	public String gdsServiceDispFlg;

	@SubapplicationScope
	public Boolean gddLivemembersExcludeShop;

	/**
	 * サービス表示区分
	 */
	@SubapplicationScope
	public Boolean gdsServiceDispKbn;

	/**
	 * 帳票区分
	 */
	@SubapplicationScope
	@Required(target="doInsert,doUpdate")
	public String gdsReportKbn;

	/**
	 * 領収書区分
	 */
	@SubapplicationScope
	@Required(target="doInsert,doUpdate")
	public String receiptGroupingCd;

	/**
	 * 商品個別消費税
	 */
	@SubapplicationScope
	@Required(target="doInsert,doUpdate")
	public String goodsTax;

	/**
	 * 一括用アプローチ商品一覧
	 */
	@SubapplicationScope
	public List<GoodsDto> lumpApproachGoodsDtoItems;

	/**
	 * 所属店舗グループ名（店舗ごと設定時のリスト表示時に使用するHidden項目）
	 */
	@SubapplicationScope
	@Required(target="doInsert,doUpdate")
	public String tenpoGroupNameHid;

	/**
	 * 所属店舗グループ名（店舗ごと設定時のリスト表示時に使用するHidden項目）（業務商品用）
	 */
	@SubapplicationScope
	@Required(target="doInsertGoodsWork,doUpdateGoodsWork")
	public String tenpoGroupWorkNameHid;

	/**
	 * 除外店舗一覧
	 */
	@SubapplicationScope
	public List<FormListDto> excludeShopDtoItems;

	/**
	 * 除外店舗一覧(商品区分が業務の場合)
	 */
	@SubapplicationScope
	public List<FormListDto> excludeBusinessUseShopDtoItems;

	/**
	 * 除外店舗一覧(連結文字列)
	 */
	@SubapplicationScope
	public String strExcludeShopList;

	/**
	 * 除外店舗一覧(商品区分が業務の場合)(連結文字列)
	 */
	@SubapplicationScope
	public String strExcludeBusinessUseShopList;

	/**
	 * 除外店舗一覧(連結文字列)
	 * 除外店舗一覧を変更した場合、店舗一覧を取り直すための比較用
	 */
	@SubapplicationScope
	public String strExcludeShopListHid;

	/**
	 * 除外店舗一覧(商品区分が業務の場合)(連結文字列)
	 * 除外店舗一覧を変更した場合、店舗一覧を取り直すための比較用
	 */
	@SubapplicationScope
	public  String strExcludeBusinessUseShopListHid;

	/**
	 * 除外された商品明細リスト(insert時に使用)
	 */
	@SubapplicationScope
	public List<GoodsDetailsDto> removedGoodsDetailsItems;

	/**
	 * 除外された業務商品明細リスト(insert時に使用)
	 */
	@SubapplicationScope
	public List<GoodsWorkDetailsDto> removedGoodsWorkDetailsItems;

	/**
	 * 除外されたアプローチ商品明細リスト(insert時に使用)
	 */
	@SubapplicationScope
	public List<ApproachGoodsDto> removedApproachGoodsItems;

	/**
	 * 呼び出し元オブジェクト（在庫管理表上の注文対象選択商品反映を制御するために利用）
	 */
	@SubapplicationScope
	@Required(target="doCreateOrderList,doHmma02447,doAddGoods")
	public String invokerObject02447;
	/*----------------------------------------------*/
	/* ４．使用原材料情報 	 						*/
	/*----------------------------------------------*/
	/**
	 * 原材料グループリスト
	 */
	@SubapplicationScope
	public List<ChmMaterialGroupExpDto> materialGroupItems;
	/**
	 * 商品登録・編集画面の引継項目
	 */
	public static final String TAKE_OVER_PROPERTIES_024010203 =
		"regDate,editKbn," +
		"tenpoGroup,tenpoGroupHid,goodsGroup,goodsTax,goodsGroupSelected," +
		"goodsName,goodsNameOld,goodsNameKana,abbreviateGoodsName," +
		"gdsGoodsPriceFlg,gddGoodsPrice,gddPriceInputFlg," +
		"uploadedFile," +
		"gdsPointFlg,gddPointKbn," +
		"recomendFlg," +
		"materialGroupItems,goodsDto4Upd,materialGroupItems4Upd,goodsSalesKbn, " +
		"workTimeFlg,workTimeHh,workTimeMm,workTimeHhItems,workTimeMmItems," +	// 商品ごとの作業時間 関連項目
		"lastReservationTimeHh,lastReservationTimeMm,lastReservationTimeHhItems,lastReservationTimeMmItems," +
		"gdsSupplierFlg,gddSupplierCd,gddSupplierName," +
		"gdsPublicGoodsCd,gdsManufacturerPartNumber," +
		//業務商品
		"tenpoGroupWork,tenpoGroupWorkHid,goodsGroupWork,goodsGroupWorkSelected," +
		"goodsWorkName,goodsWorkNameOld,goodsWorkNameKana," +
		"gwSupplierFlg,gwdSupplierCd,gwdSupplierName,goodsWorkDto4Upd" +
		",gwGoodsCostFlg,gwdGoodsCost" +
		//チケット
		",gdsTicketKbn,limitDays,limitDaysFlg,courseTicketsDetailsDtoItems,chargeLimitDays,chargeLimitDaysFlg,subscriptionUsageCountFlag,courseGdsHandselMin,chargeGdsHandselMin,chargeInitialGoodsPrice,chargeInitialAvailablePrice" +
		",monthlyMembershipFeeGoodsDetailsDtoItems,usageFrequency,deadline,salesPostingDate" +
		//指名料、入会金
		",gdsServiceDispKbn,gdsReportKbn" +
		//選択したタブ
		",currentTabIndex" +
		//特定機材
		",goodsSpecificEquipmentItems,goodsEquipmentSettingFlg, mmgoodsEquipmentSettingFlg, goodsEquipmentSettingRoundNo, mmgoodsEquipmentSettingRoundNo" +
		//アプローチ商品
		",gdsApproachFlg,lumpApproachGoodsDtoItems" +
		// Live Membersへの表示設定フラグ
		", gdsServiceDispFlg, gddLivemembersExcludeShop" +
		// 除外店舗
		", excludeShopDtoItems, excludeBusinessUseShopDtoItems" +
		", strExcludeShopList, strExcludeBusinessUseShopList" +
		", strExcludeShopListHid, strExcludeBusinessUseShopListHid" +
		", tenpoGroupNameHid, tenpoGroupWorkNameHid" +
		// フレキシブルコースチケット
		", ticketAccountInputFlg" +
		// 商品原価
		", gddGoodsCost" +
		// 診療区分
		", medicalKbn"+
		// トータル時間算出フラグ
		", totalTimeFlg"+
		// トータル時間算出区分
		", totalTimeKbn"+
		// 業務商品紐付フラグ
		", goodsWorkLinkFlg" +
		// 実費・物販区分
		", actualExpenseGoodsSaleKbn";


	/**
	 * 商品詳細登録・編集画面の引継項目
	 */
	public static final String TAKE_OVER_PROPERTIES_02406070809 = "goodsDetailsItems,kokyakuGroupGoodsAmountItems," +
		"goodsText,sdGoodsText,sdGoodsTextHtml,gdsSdGoodsTextKbn,goodsImageItems,thumbnailImageUrl,tempFolder,tempFolder2," +
		"goodsWorkDetailsItems,approachGoodsItems,processDetailsItems," +
		"removedGoodsDetailsItems,removedGoodsWorkDetailsItems,removedApproachGoodsItems, goodsWorkLinkItems, goodsWorkListItems, courseTicketsDetailsDto";

	/*----------------------------------------------------------------------------------------------*/
	/* 商品金額画面・ポイント設定画面・セール設定・タイムセール設定									*/
	/*----------------------------------------------------------------------------------------------*/
	/**
	 * 商品明細リスト
	 */
	@SubapplicationScope
	public List<GoodsDetailsDto> goodsDetailsItems;

	/**
	 * アプローチ商品明細リスト
	 */
	@SubapplicationScope
	public List<ApproachGoodsDto> approachGoodsItems;

	/**
	 * 顧客グループごと商品金額
	 */
	@SubapplicationScope
	public List<KokyakuGroupGoodsAmountDto> kokyakuGroupGoodsAmountItems;

	/**
	 * 業務商品紐付明細リスト
	 */
	@SubapplicationScope
	public List<GoodsWorkLinkDto> goodsWorkLinkItems;

	/**
	 * サムネイル画像
	 */
	@Binding(bindingType=BindingType.MAY)
	@SubapplicationScope
    public UploadedFile uploadThumbnailFile;

	/**
	 * 詳細画像
	 */
	@Binding(bindingType=BindingType.MAY)
	@SubapplicationScope
	public UploadedFile uploadImageFile;

	/**
	 * ECサイト商品説明
	 */
	@SubapplicationScope
	@Length(maximum=5000, target="doInsert,doUpdate,doSetValue")
	public String goodsText;

	/**
	 * SD物販商品説明（テキスト形式）
	 */
	@SubapplicationScope
	@Length(maximum=5000, target="doInsert,doUpdate,doSetValue")
	public String sdGoodsText;

	/**
	 * SD物販商品説明（HTML形式）
	 */
	@SubapplicationScope
	@Length(maximum=5000, target="doInsert,doUpdate,doSetValue")
	public String sdGoodsTextHtml;
	/**
	 * SD物販商品説明文 形式区分(1:テキスト、2:html)
	 */
	@SubapplicationScope
	public String gdsSdGoodsTextKbn;

	/**
	 * HPBクーポン名
	 */
	@SubapplicationScope
	@Length(maximum=500, target="doInsert,doUpdate")
	@RegularExpression(messageId="Wapp0008", pattern = "[^｡-ﾟ]*", target="doInsert,doUpdate")
	public String hpbCouponName;

	/**
	 * 商品フッタフリーペース
	 */
	@SubapplicationScope
	@Length(maximum=5000, target="doInsert,doUpdate,doSetValue")
	public String gdsFooterFreeSpace;

	/**
	 * 商品画像
	 */
	@SubapplicationScope
	public List<String> goodsImageItems;

	/**
	 * サムネイル画像URL
	 */
	@SubapplicationScope
	public String thumbnailImageUrl;

	/**
	 * サムネイル画像URL(部位アイコン)
	 */
	@SubapplicationScope
	public String thumbnailImageUrlCourseTickets;

	/**
	 * 画像のテンポラリフォルダ名
	 */
	@SubapplicationScope
	public String tempFolder;

	/**
	 * 画像のテンポラリフォルダ名(部位アイコン用)
	 */
	@SubapplicationScope
	public String tempFolder2;

	/**
	 * 業務商品リスト
	 */
	@SubapplicationScope
	public List<GoodsWorkDto> goodsWorkListItems;

	/**
	 * 業務商品明細リスト
	 */
	@SubapplicationScope
	public List<GoodsWorkDetailsDto> goodsWorkDetailsItems;

	/**
	 * 工程詳細リスト
	 */
	@SubapplicationScope
	public List<ProcessDetailsDto> processDetailsItems;

	/*----------------------------------------------------------------------------------------------*/
	/* 更新用DTO									*/
	/*----------------------------------------------------------------------------------------------*/
	/**
	 * 商品情報（更新用）
	 */
	@SubapplicationScope
	public GoodsDto goodsDto4Upd;

	@SubapplicationScope
	public MonthlyMembershipFeeGoodsDto monthlyMembershipFeeGoodsDto;

	/**
	 * 原材料グループリスト（更新用）
	 */
	@SubapplicationScope
	public List<ChmMaterialGroupExpDto> materialGroupItems4Upd;
	/**
	 * 業務商品情報（更新用）
	 */
	@SubapplicationScope
	public GoodsWorkDto goodsWorkDto4Upd;

	/*----------------------------------------------*/
	/* 6．特定機材を選択する 	 						*/
	/*----------------------------------------------*/

	/**
	 * 選択特定機材
	 */
	@SubapplicationScope
	public List<GoodsSpecificEquipmentDto> goodsSpecificEquipmentItems;

	/**
	 * コースチケット特定機材設定範囲
	 */
	@SubapplicationScope
	public Integer goodsEquipmentSettingFlg;

	/**
	 * コースチケット特定機材設定範囲（バックアップ）
	 */
	@SubapplicationScope
	public Integer goodsEquipmentSettingFlgBackup;

	/**
	 * 月額券固有の装備設定範囲。
	 */
	@SubapplicationScope
	public Integer mmgoodsEquipmentSettingFlg;

	/**
	 * 月額券固有の装備設定範囲。（バックアップ）
	 */
	@SubapplicationScope
	public Integer mmgoodsEquipmentSettingFlgBackup;

	/**
	 * コースチケット特定機材の設定対象回数
	 */
	@SubapplicationScope
	public Integer goodsEquipmentSettingRoundNo;

	/**
	 * コースチケット特定機材の設定対象回数
	 */
	@SubapplicationScope
	public Integer mmgoodsEquipmentSettingRoundNo;

	/*----------------------------------------------*/
	/* 7．オプション商品	 	 					*/
	/*----------------------------------------------*/

	/**
	 * オプション商品チェック
	 */
	@SubapplicationScope
	public Boolean 	optionCheck;

	/**
	 * 対応商品
	 */
	@SubapplicationScope
	public List<GoodsOptionMappingDto> taiouGoodsItems;

	/**
	 * オプション対象
	 */
	@SubapplicationScope
	public Boolean optionGoodsEnable;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * POS飲食用フラグ
	 */
	@PageScope
	public boolean posRestrantFlg;

	/**
	 * POS理美容用フラグ
	 */
	@PageScope
	public boolean posBarberFlg;

	/**
	 * 所属グループ名
	 */
	@SubapplicationScope
	public String syozokuTenpoGroupName;

	/**
	 * 権限店舗グループ区分
	 */
	@PageScope
	public String kengenTenpoGroupKbn;

	/**
	 * 選択店舗グループ名
	 */
	@PageScope
	public String selectTenpoGroupName;

	/**
	 * 有効機能
	 */
	@PageScope
	public String[] appFunctionCds;

	/**
	 * 検索条件店舗グループコード　［詳細（会計）以外］
	 */
	@SubapplicationScope
	public String schTenpoGroup;

	/**
	 * 選択中売上区分タブ
	 */
	@SubapplicationScope
	public String selectSalesKbnTab02400;

	/**
	 * 選択中売上区分タブ
	 */
	@SubapplicationScope
	public String selectSalesKbnTab02484;

	/**
	 * 注文リスト入力一時保存データ読込フラグ
	 */
	@SubapplicationScope
	public boolean orderListInputTempSaveDataLoadFlag;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 商品共通ロジック
	 */
	public transient GoodsLogic goodsLogic;

	/**
	 * マスタメンテ共通ロジック
	 */
	public transient MasterMenteLogic masterMenteLogic;

	/**
	 * サービス共通ロジック
	 */
	public transient HmServiceLogic hmServiceLogic;

	/**
	 * 店舗グループテキスト共通ロジック
	 */
	public transient TenpoGroupLogic tenpoGroupLogic;

	/**
	 * 商品グループ共通ロジック
	 */
	public transient GoodsGroupLogic goodsGroupLogic;

	/**
	 * 業務商品共通ロジック
	 */
	public transient GoodsWorkLogic goodsWorkLogic;

	/**
	 * 業務用商品グループ共通ロジック
	 */
	public transient GoodsGroupWorkLogic goodsGroupWorkLogic;

	/**
	 * 商品明細DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * アプローチ商品DAO
	 */
	public ApproachGoodsDao approachGoodsDao;

	/**
	 * 業務商品明細DAO
	 */
	public GoodsWorkDetailsDao goodsWorkDetailsDao;

	/**
	 * 商品グループDAO
	 */
	public GoodsGroupDao goodsGroupDao;

	/*----------------------------------------------*/
	/* 画面遷移メソッド								*/
	/*----------------------------------------------*/

	/**
	 * 商品一覧
	 * @return
	 */
	public Class<?> doHmma02400() throws IOException {

		return Hmma02400Page.class;
	}

	/**
	 * 商品グループ
	 * @return
	 */
	public Class<?> doHmma02420(){
		return Hmma02420Page.class;
	}

	/**
	 * 原材料グループ
	 * @return
	 */
	public Class<?> doHmma02421(){
		return Hmma02421Page.class;
	}

	/**
	 * 原材料
	 * @return
	 */
	public Class<?> doHmma02422(){
		return Hmma02422Page.class;
	}

	/**
	 * 在庫管理
	 * @return
	 */
	public Class<?> doHmma02440(){
		if(GrStr.isBlank(this.pageLimit02440))this.pageLimit02440 = Integer.valueOf(this.getIniPageLimit()).toString();
		return Hmma02440Page.class;
	}

	/**
	 * チケット管理（コース）
	 * @return
	 */
	public Class<?> doHmma02474(){
		return Hmma02474Page.class;
	}

	/**
	 * 月会費制商品管理
	 * @return
	 */
	public Class<?> doHmma024E5(){
		return Hmma024E5Page.class;
	}

	/**
	 * チケット管理（チャージ）
	 * @return
	 */
	public Class<?> doHmma02477(){
		return Hmma02477Page.class;
	}

	/**
	 * チケット管理（解約コース）
	 * @return
	 */
	public Class<?> doHmma02485(){
		return Hmma02485Page.class;
	}

	/**
	 * チケット管理（解約チャージ）
	 * @return
	 */
	public Class<?> doHmma02486(){
		return Hmma02486Page.class;
	}

	/**
	 * 特定機材管理
	 * @return
	 */
	public Class<?> doHmma02495(){
		return Hmma02495Page.class;
	}

	/**
	 * 商品予約可能日時登録
	 * @return
	 */
	public Class<?> doHmma024A8(){
		return Hmma024A8Page.class;
	}

	/**
	 * 商品工程設定
	 * @return
	 */
	public Class<?> doHmma090A3(){
		return Hmma090A3Page.class;
	}

	/**
	 * 特定コースチケット売上分析設定
	 * @return
	 */
	public Class<?> doHmma024E1(){
		return Hmma024E1Page.class;
	}
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 商品名存在チェック
	 * @return
	 * 		true  : 同一の商品名あり
	 * 		false : 同一の商品名なし
	 */
	public boolean ajaxChkGoodsName(){

		if(null == this.chkGoodsName) throw new SRuntimeException("Eapp0001");

		//存在チェック
		boolean ret = this.goodsLogic.chkGoodsName(this.hansokuUserDto.getCompanyCd(), this.chkGoodsName, this.schGoodsGroup);
		return ret;
	}

	/**
	 * 商品グループの取得
	 *
	 * @return 商品グループリスト
	 */
	public String ajaxChangeTenpoGroup(){

		if(GrStr.isBlank(this.changeTenpoGroupNo)) {
			return null;
		}

		//商品グループリストの取得
		List<FormListDto> flList =
			this.goodsGroupLogic.getFormList(
					this.getHansokuUserDto().getCompanyCd(),
					Integer.valueOf(this.changeTenpoGroupNo));

		String ret = JSON.encode(flList);

		return ret;
	}

	/**
	 * インポート／エクスポート進捗状況取得
	 * ※Ajax関数
	 * @throws IOException
	 */
	public GoodsDataTransitionDto ajaxGetProgress() throws IOException{

		GoodsDataTransitionDto dto = this.goodsLogic.selGoodsDataTransition(this.getHansokuUserDto().getCompanyCd());

		return dto;
	}

	/**
	 * 商品画像ファイル参照ボタン
	 * @return
	 * @throws IOException
	 */
	public Class<?> refGoodsImageFile(final GoodsDto goodsDto) throws IOException{

		//物理パスの生成
		String filePath =
    		this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.GOODS_FOLDER_NAME + File.separator +
			goodsDto.getGdsGoodsId() + File.separator +
			HmConst.GOODS_IMG_FOLDER_NAME + File.separator +
			goodsDto.getGdsGoodsImage();
		this.hmmaCommonLogic.refDownloadFile( this.response, this.facesContext, filePath );

		return null;
	}

	/**
	 * 業務商品グループの取得
	 * @return 業務商品グループリスト
	 */
	public String ajaxChangeTenpoGroupWork(){

		if(GrStr.isBlank(this.changeTenpoGroupNo)) {
			return null;
		}

		//業務商品グループリストの取得
		List<FormListDto> flList =
			this.goodsGroupWorkLogic.getFormList(
					this.getHansokuUserDto().getCompanyCd(),
					Integer.valueOf(this.changeTenpoGroupNo));

		String ret = JSON.encode(flList);

		return ret;

	}

	/**
	 * 業務商品名存在チェック
	 * @return
	 * 		true  : 同一の商品名あり
	 * 		false : 同一の商品名なし
	 */
	public boolean ajaxChkGoodsWorkName(){

		if(null == this.chkGoodsName) throw new SRuntimeException("Eapp0001");

		//存在チェック
		boolean ret = this.goodsWorkLogic.chkGoodsWorkName(this.hansokuUserDto.getCompanyCd(), this.chkGoodsName, this.schGoodsGroup);
		return ret;
	}

	/**
	 * 自前バリデーション
	 * @return true : バリデーションエラーあり
	 */
	protected boolean myValidate(
			boolean goodsNameFlag,
			boolean goodsPriceFlag,
			boolean pointFlag,
			boolean saleFlag,
			boolean timeSaleFlag){

		boolean retflg = false;

		//同一商品名チェック
		if (goodsNameFlag) {
			if(!this.goodsName.equals(this.goodsNameOld) && this.goodsLogic.chkGoodsName(this.getHansokuUserDto().getCompanyCd(), this.goodsName,this.goodsGroup)){
	    		this.facesMessageHelper.addWarnMessage("Wapp1248");
				retflg = true;
			}
		}

		//金額入力チェック
		if (goodsPriceFlag) {
			// コースチケット　会計時指定でない場合
			if(!this.ticketAccountInputFlg) {
				if (HmConst.REGISTER_ALL.equals(this.gdsGoodsPriceFlg)) {
					if(!this.gddPriceInputFlg){
						if(this.gddGoodsPrice == null){
							throw new SRuntimeException("Eapp1241");
						}
					}
				} else {
					if (this.goodsDetailsItems != null && this.goodsDetailsItems.size() > 0) {
						for (GoodsDetailsDto gdDto: this.goodsDetailsItems) {
							if(gdDto.isOfUsePosTerm() && !gdDto.isGddPriceInputFlg() && gdDto.getGddGoodsPrice() == null){
								throw new SRuntimeException("Eapp1241");
							}
						}
					} else {
						throw new SRuntimeException("Eapp1241");
					}
				}
			}
		}

		// 商品ごと作業時間チェック
		if( HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn) && HmConst.REGISTER_ALL.equals(this.workTimeFlg) ) {
			boolean setHh = true;
			if(null == this.workTimeHh || 0 > Integer.parseInt(this.workTimeHh)) {
				setHh = false;
			}
			boolean setMm = true;
			if(null == this.workTimeMm || 0 > Integer.parseInt(this.workTimeMm)) {
				setMm = false;
			}
			//通常技術の場合、作業時間が設定されていないとエラーにする。
			if(this.gdsTicketKbn.equals(HmConst.GDS_TICKET_KBN_NOT_TICKET) && true != setHh && true != setMm) {
	    		this.facesMessageHelper.addWarnMessage("Wapp1252");
				retflg = true;
			}
			if(true != setHh && true == setMm) {
	    		this.facesMessageHelper.addWarnMessage("Wapp1250");
				retflg = true;
			}
			if(true == setHh && true != setMm) {
	    		this.facesMessageHelper.addWarnMessage("Wapp1251");
				retflg = true;
			}
			if((true == setHh && true == setMm) && (0 == Integer.parseInt(this.workTimeHh) && 0 == Integer.parseInt(this.workTimeMm))) {
	    		this.facesMessageHelper.addWarnMessage("Wapp1252");
				retflg = true;
			}
			if((true == setHh && true == setMm) && (20 == Integer.parseInt(this.workTimeHh) && 0 != Integer.parseInt(this.workTimeMm))) {
	    		this.facesMessageHelper.addWarnMessage("Wapp1253");
				retflg = true;
			}

			// 予約可能時間
			boolean setResHh = true;
			if(null == this.lastReservationTimeHh || 0 > Integer.parseInt(this.lastReservationTimeHh)) {
				setResHh = false;
			}
			boolean setResMm = true;
			if(null == this.lastReservationTimeMm || 0 > Integer.parseInt(this.lastReservationTimeMm)) {
				setResMm = false;
			}
			if(true != setResHh && true == setResMm) {
	    		this.facesMessageHelper.addWarnMessage("Wapp1311");
				retflg = true;
			}
			if(true == setResHh && true != setResMm) {
	    		this.facesMessageHelper.addWarnMessage("Wapp1312");
				retflg = true;
			}
//最終予約可能時間が、0:00もありえるのでコメントアウト
//			if((true == setResHh && true == setResMm) && (0 == Integer.parseInt(this.lastReservationTimeHh) && 0 == Integer.parseInt(this.lastReservationTimeMm))) {
//	    		this.facesMessageHelper.addWarnMessage("Wapp1313");
//				retflg = true;
//			}
			if((true == setResHh && true == setResMm)) {
				List<ChangeDateTimeDto> lstChangeDateTime = goodsLogic.selectChangeDateTime(this.getHansokuUserDto().getCompanyCd(), this.tenpoGroup);
				try {
					boolean excludeShopFlg = false;
					Integer officeCd = null;
					for(ChangeDateTimeDto dtoChangeDateTime : lstChangeDateTime) {
						if (this.excludeShopDtoItems != null) {
							excludeShopFlg = false;
							for (FormListDto flDto : this.excludeShopDtoItems) {
								officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(flDto.getValue()));
								if (dtoChangeDateTime.getOfficeCd().equals(officeCd)) {
									excludeShopFlg = true;
									break;
								}
							}
							if(excludeShopFlg) {
								continue;
							}
						}
						// 営業時間と比較
						Date dtStart = GrDate.strToDate3(GrDate.timeToStr(dtoChangeDateTime.getCdtStartTime(), "HH:mm"), "HH:mm");
						Date dtEnd = GrDate.strToDate3(GrDate.timeToStr(dtoChangeDateTime.getCdtEndTime(), "HH:mm"), "HH:mm");
						if(!isLastReservationRegist(dtStart, dtEnd)) {
							this.facesMessageHelper.addWarnMessage("Wapp1314", new String[]{ dtoChangeDateTime.getOfName() });
							retflg = true;
						}

						// 予約可能時間と比較
						dtStart = GrDate.strToDate3(GrDate.timeToStr(dtoChangeDateTime.getCdtReservationPossibleStartTime(), "HH:mm"), "HH:mm");
						dtEnd = GrDate.strToDate3(GrDate.timeToStr(dtoChangeDateTime.getCdtReservationPossibleEndTime(), "HH:mm"), "HH:mm");
						if(!isLastReservationRegist(dtStart, dtEnd)) {
							this.facesMessageHelper.addWarnMessage("Wapp1315", new String[]{ dtoChangeDateTime.getOfName() });
							retflg = true;
						}
					}
				} catch(ParseException e) {}
			}
		} else if( HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn) && HmConst.REGISTER_UNIT.equals(this.workTimeFlg) ) {
			if (this.goodsDetailsItems != null) {
    			for(GoodsDetailsDto gdDto : this.goodsDetailsItems) {
    				if (gdDto.getWorkingHours() == null) {
    		    		this.facesMessageHelper.addWarnMessage("Wapp1252");
    					retflg = true;
    					break;
    				}
    			}
			} else {
	    		this.facesMessageHelper.addWarnMessage("Wapp1252");
				retflg = true;
			}
		} else {

		}

		//コースチケット利用期限
		if (HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn)
				&& HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(gdsTicketKbn)
				&& !this.ticketAccountInputFlg) {
    		//必須
    		if (limitDaysFlg && limitDays == null) {
	    		this.facesMessageHelper.addWarnMessage("Eapp1249");
				retflg = true;
    		}
			//6桁以内
    		if (limitDaysFlg && limitDays != null) {
    			if ((limitDays.toString()).length() > 6) {
    	    		this.facesMessageHelper.addWarnMessage("Eapp1251");
    				retflg = true;
    			}
    		}
		}

		//コースチケット未入力
		if (HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn)
				&& HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(gdsTicketKbn)
				&& !this.ticketAccountInputFlg) {
			if (courseTicketsDetailsDtoItems == null || courseTicketsDetailsDtoItems.size() == 0) {
	    		this.facesMessageHelper.addWarnMessage("Eapp1248");
				retflg = true;
			}
		}

		//チャージチケット利用期限
		if (HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn) && HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(gdsTicketKbn) ) {
			//必須
    		if (chargeLimitDaysFlg && chargeLimitDays == null) {
	    		this.facesMessageHelper.addWarnMessage("Eapp1249");
				retflg = true;
    		}
			//6桁以内
    		if (chargeLimitDaysFlg && chargeLimitDays != null) {
    			if ((chargeLimitDays.toString()).length() > 6) {
    	    		this.facesMessageHelper.addWarnMessage("Eapp1251");
    				retflg = true;
    			}
    		}
		}

		//コースチケット頭金最低金額
		if (HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn)
				&& HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(gdsTicketKbn)
				&& !this.ticketAccountInputFlg) {
			if (courseGdsHandselMin == null) {
	    		this.facesMessageHelper.addWarnMessage("Eapp1250");
	    		retflg = true;
			} else {
				//6桁以内
    			if ((courseGdsHandselMin.toString()).length() > 6) {
    	    		this.facesMessageHelper.addWarnMessage("Eapp1252");
    				retflg = true;
    			}
			}
		}

		//チャージチケット頭金最低金額
		if (HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn) && HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(gdsTicketKbn)) {
			if (chargeGdsHandselMin == null) {
	    		this.facesMessageHelper.addWarnMessage("Eapp1250");
	    		retflg = true;
			} else {
				//6桁以内
    			if ((chargeGdsHandselMin.toString()).length() > 6) {
    	    		this.facesMessageHelper.addWarnMessage("Eapp1252");
    				retflg = true;
    			}
			}
		}

		//チャージチケット チケット販売金額
		if (HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn) && HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(gdsTicketKbn)) {
			if (chargeInitialGoodsPrice == null) {
	    		this.facesMessageHelper.addWarnMessage("Eapp1318");
	    		retflg = true;
			} else {
				//6桁以内
    			if ((chargeInitialGoodsPrice.toString()).length() > 6) {
    	    		this.facesMessageHelper.addWarnMessage("Eapp1319");
    				retflg = true;
    			}
			}
		}

		//チャージチケット チャージ(入金)金額
		if (HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn) && HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(gdsTicketKbn)) {
			if (chargeInitialAvailablePrice == null) {
	    		this.facesMessageHelper.addWarnMessage("Eapp1320");
	    		retflg = true;
			} else {
				//6桁以内
    			if ((chargeInitialAvailablePrice.toString()).length() > 6) {
    	    		this.facesMessageHelper.addWarnMessage("Eapp1321");
    				retflg = true;
    			}
			}
		}
		//月会費商品の入力チェック
		if (HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn) && HmConst.GDS_TICKET_KBN_MONTHLY_SUBSCRIPTION_TICKET.equals(gdsTicketKbn)) {

			if (subscriptionUsageCountFlag == true) {
				if (usageFrequency == null) {
					this.facesMessageHelper.addWarnMessage("Eapp1322");
					retflg = true;
				}
			}

			if (salesPostingDate == null) {
				this.facesMessageHelper.addWarnMessage("Eapp1323");
				retflg = true;
			}
			if (totalSubscriptionRound == null || totalSubscriptionWorkingMins == null) {
				this.facesMessageHelper.addWarnMessage("Eapp1324");
				retflg = true;
			}
			if (deadLine == null) {
				this.facesMessageHelper.addWarnMessage("Eapp1325");
				retflg = true;
			}

		//商品工程
		if (HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn)
				&& (HmConst.GDS_TICKET_KBN_NOT_TICKET.equals(gdsTicketKbn)
						|| HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(gdsTicketKbn))) {
    		if(HmConst.REGISTER_ALL.equals(this.gdsGoodsPriceFlg)) {
    			if (this.processDetailsItems != null && this.processDetailsItems.size() > 0) {
    				// 1つでも設定されているかチェック
    				boolean settingFlg = false;
    				int price = 0;
    				int div = 0;
    				Integer moneyDivisionKbn = null;
    				for (ProcessDetailsDto pdDto : this.processDetailsItems) {
    					if (pdDto.isDeleteFlg()) {
    						continue;
    					}
    					if (pdDto.getMoneyDivision() != null) {
    						settingFlg = true;
    						moneyDivisionKbn = pdDto.getMoneyDivisionKbn();
    						if (HmConst.MONEY_DIVISION_PRICE.equals(pdDto.getMoneyDivisionKbn())) {
    							price += pdDto.getMoneyDivision();
    						} else {
    							div += pdDto.getMoneyDivision();
    						}
    					}
    				}
    				if (settingFlg) {
    					if (HmConst.MONEY_DIVISION_PRICE.equals(moneyDivisionKbn)) {
    						 if (price != this.gddGoodsPrice) {
    							 //エラーメッセージ
    							 this.facesMessageHelper.addErrorMessage("Eapp1269");
    			    				retflg = true;
    						 }
    					} else {
    						 if (div != 100) {
    							 //エラーメッセージ
    							 this.facesMessageHelper.addErrorMessage("Eapp1270");
    			    				retflg = true;
    						 }
    					}

    					//会計時入力で金額分配率区分が円ならばエラー
    					if (this.gddPriceInputFlg && HmConst.MONEY_DIVISION_PRICE.equals(this.processDetailsItems.get(0).getMoneyDivisionKbn())) {

							 //エラーメッセージ
							 this.facesMessageHelper.addErrorMessage("Eapp1310");
							 retflg = true;
    					}
    				}
    			}
    		} else {
    		    if (this.goodsDetailsItems != null) {
	    			for (GoodsDetailsDto gdDto: this.goodsDetailsItems) {
	    				if (gdDto.getProcessDetailsItems() == null) {
	    					continue;
	    				}
	    				if (gdDto.getProcessDetailsItems() != null && gdDto.getProcessDetailsItems().size() > 0) {
	    					// 1つでも設定されているかチェック
	    					boolean settingFlg = false;
	    					int price = 0;
	    					int div = 0;
	    					Integer moneyDivisionKbn = null;
	    					for (ProcessDetailsDto pdDto : gdDto.getProcessDetailsItems()) {
	    						if (pdDto.isDeleteFlg()) {
	    							continue;
	    						}
	    						if (pdDto.getMoneyDivision() != null) {
	    							settingFlg = true;
	    							moneyDivisionKbn = pdDto.getMoneyDivisionKbn();
	    							if (HmConst.MONEY_DIVISION_PRICE.equals(pdDto.getMoneyDivisionKbn())) {
	    								price += pdDto.getMoneyDivision();
	    							} else {
	    								div += pdDto.getMoneyDivision();
	    							}
	    						}
	    					}
	    					if (settingFlg) {
	    						if (HmConst.MONEY_DIVISION_PRICE.equals(moneyDivisionKbn)) {
	    							 if (price != gdDto.getGddGoodsPrice()) {
	    								//エラーメッセージ
	    								this.facesMessageHelper.addErrorMessage("Eapp1269");
	    			    				retflg = true;
	    			    				break;
	    							 }
	    						} else {
	    							 if (div != 100) {
	    								//エラーメッセージ
	    								this.facesMessageHelper.addErrorMessage("Eapp1270");
	    			    				retflg = true;
	    			    				break;
	    							 }
	    						}

            					//会計時入力で金額分配率区分が円ならばエラー
            					if (gdDto.isGddPriceInputFlg() && HmConst.MONEY_DIVISION_PRICE.equals(gdDto.getProcessDetailsItems().get(0).getMoneyDivisionKbn())) {

        							 //エラーメッセージ
        							 this.facesMessageHelper.addErrorMessage("Eapp1310");
        							 retflg = true;
            					}
	    					}
	    				}
	    			}
    		    }
    		}
		}

		//追加オプション
		if (this.isCustomizeOMG()) {
			if (this.optionCheck != null && this.optionCheck.booleanValue()) {
				if (this.taiouGoodsItems == null || this.taiouGoodsItems.size() == 0) {
					//エラーメッセージ
					this.facesMessageHelper.addErrorMessage("Eapp1286");
    				retflg = true;
				} else {
					int cnt = 0;
					for (GoodsOptionMappingDto gomDto: this.taiouGoodsItems) {
						if (gomDto.isTaiouGoodsDeleteFlg() != null && !gomDto.isTaiouGoodsDeleteFlg()) {
							cnt++;
							break;
						}
					}
					if (cnt == 0) {
						//エラーメッセージ
						this.facesMessageHelper.addErrorMessage("Eapp1286");
	    				retflg = true;
					}
				}
			}

		}

		}

	return retflg;}
	/**
	 * 自前バリデーション（業務商品用）
	 * @return true : バリデーションエラーあり
	 */
	protected boolean myValidateGoodsWork(
			boolean goodsWorkNameFlag){

		boolean retflg = false;

		//同一商品名チェック
		if (goodsWorkNameFlag) {
			if(!this.goodsWorkName.equals(this.goodsWorkNameOld) && this.goodsWorkLogic.chkGoodsWorkName(this.getHansokuUserDto().getCompanyCd(), this.goodsWorkName,this.goodsGroupWork)){
				this.facesMessageHelper.addWarnMessage("Wapp1248");
				retflg = true;
			}
		}

		return retflg;
	}

	/**
	 * 商品金額登録一括
	 */
	public boolean isGoodsPriceAll(){

		return HmConst.REGISTER_ALL.equals(this.gdsGoodsPriceFlg);
	}

	/**
	 * 商品金額店舗ごと登録
	 */
	public boolean isGoodsPriceUnit(){

		return HmConst.REGISTER_UNIT.equals(this.gdsGoodsPriceFlg);
	}

	/**
	 * ポイント一括登録
	 */
	public boolean isPointAll(){

		return HmConst.REGISTER_ALL.equals(this.gdsPointFlg);
	}

	/**
	 * ポイント店舗ごと登録
	 */
	public boolean isPointUnit(){

		return HmConst.REGISTER_UNIT.equals(this.gdsPointFlg);
	}

	/**
	 * 仕入先一括登録
	 */
	public boolean isSupplierAll(){
		if(!GrStr.isBlank(this.gdsSupplierFlg)){
			return HmConst.REGISTER_ALL.equals(this.gdsSupplierFlg);
		}else{
			return HmConst.REGISTER_ALL.equals(this.gwSupplierFlg);
		}
	}

	/**
	 * 仕入先店舗ごと登録
	 */
	public boolean isSupplierUnit(){
		if(!GrStr.isBlank(this.gdsSupplierFlg)){
			return HmConst.REGISTER_UNIT.equals(this.gdsSupplierFlg);
		}else{
			return HmConst.REGISTER_UNIT.equals(this.gwSupplierFlg);
		}
	}

	/**
	 * 商品原価(業務商品)一括登録
	 */
	public boolean isGoodsCostAll(){
		return HmConst.REGISTER_ALL.equals(this.gwGoodsCostFlg);
	}

	/**
	 * 商品原価(業務商品)店舗ごと登録
	 */
	public boolean isGoodsCostUnit(){
		return HmConst.REGISTER_UNIT.equals(this.gwGoodsCostFlg);
	}

	/**
	 * 商品インポート画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
	public Class<?> doHmma02404() {

		return Hmma02404Page.class;
	}

	/**
	 * 商品エクスポート画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
	public Class<?> doHmma02405() {

		return Hmma02405Page.class;
	}

	// 2018/9/11 チケット#2897対応 追加(start)
	// 表示順が変わるため２箇所それぞれにメソッド準備 Agrp(A Group)とBgrp(B Group)
	/**
	 * 商品一覧の権限フラグ
	 */
	public boolean isHmma02400AgrpAuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma024_hmma02400", "hmma_hmma024_hmma02400");
	}

	/**
	 * 商品一覧の権限フラグ
	 */
	public boolean isHmma02400BgrpAuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma024_hmma02400", "hmma_hmma024_hmma02400");
	}
// 2018/9/11 チケット#2897対応 追加(end)

	/**
	 * 商品のインポートの権限フラグ
	 */
	public boolean isHmma02404AuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma024_hmma02404", "hmma_hmma024_hmma02404");
	}

	/**
	 * 商品のエクスポートの権限フラグ
	 */
	public boolean isHmma02405AuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma024_hmma02405", "hmma_hmma024_hmma02405");
	}

	/**
	 * 商品グループの権限フラグ
	 */
	public boolean isHmma02420AuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma024_hmma02420", "hmma_hmma024_hmma02420");
	}

	/**
	 * よく使う商品の権限フラグ
	 */
	public boolean isHmma02460AuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma024_hmma02460", "hmma_hmma024_hmma02460");
	}

	/**
	 * 原材料グループの権限フラグ
	 */
	public boolean isHmma02421AuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma024_hmma02421", "hmma_hmma024_hmma02421");
	}

	/**
	 * 商材料の権限フラグ
	 */
	public boolean isHmma02422AuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma024_hmma02422", "hmma_hmma024_hmma02422");
	}

	/**
	 * 在庫管理の権限フラグ
	 */
	public boolean isHmma02440AuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma024_hmma02440", "hmma_hmma024_hmma02440");
	}

	/**
	 * 商品工程設定の権限フラグ
	 */
	public boolean isHmma090A3AuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma090_hmma090A3", "hmma_hmma090_hmma090A3");
	}

	/**
	 * お奨め店販商品設定の有効
	 * @return
	 */
	public boolean isShopSalesAble() {

		if (ArrayUtils.indexOf(appFunctionCds, HmConst.APP_FUNCTION_CTRL_BUPAN) >= 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 予約受付カスタマイズ(OMG)判定
	 * @return
	 */
	public boolean isCustomizeOMG() {

		String hmmlCustomizeOMG =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMML_CUSTOMIZE_OMG);

		if (HmConst.HM_CUSTOMIZE_ON.equals(hmmlCustomizeOMG)) {
			return true;
		}

		String hmmkCustomizeOMG =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMK_CUSTOMIZE_OMG);

		if (HmConst.HM_CUSTOMIZE_ON.equals(hmmkCustomizeOMG)) {
			return true;
		}

		return false;
	}

	/**
	 * 分析期間入力チェック
	 * 　チェック項目
	 * 　１．開始日が終了日よりも過去日で入力されているかどうか
	 * 　２．分析最大期間を超過しているかどうか
	 * @param analyzeSta
	 * @param analyzeEnd
	 */
	protected void showDateValidation(final Timestamp fromDate,final Timestamp toDate) {

		//開始日入力チェック
		if(fromDate == null){
			throw new SRuntimeException("Eapp1221");
		}

		//終了日入力チェック
		if(toDate == null){
			throw new SRuntimeException("Eapp1222");
		}

		// 開始日が終了日より未来日の場合は入力エラー
		final String staStr		= GrDate.timestampToStr( fromDate, "yyyyMMdd" );
		final long   staLong	= Long.valueOf( staStr );
		final String endStr		= GrDate.timestampToStr( toDate, "yyyyMMdd" );
		final long   endLong	= Long.valueOf( endStr );
		if( staLong > endLong ) {
			throw new SRuntimeException( "Iapp1221" );
		}

		// 終了日に未来日が入力された場合はエラー
		final String nowtimeStr		= GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyyMMdd" );
		final long   nowtimeLong	= Long.valueOf( nowtimeStr );
		if( endLong > nowtimeLong ) {
			throw new SRuntimeException( "Iapp1223" );
		}
	}

	/**
	 * サブ画面の表示リストを取得する（除外店舗変更時）
	 */
	protected void getSubApplicationList() {

		if (this.goodsDetailsItems == null) {
			this.goodsDetailsItems =
				goodsDetailsDao.selectByTenpoGroupNo(Integer.valueOf(this.tenpoGroup));
		}

		if (this.approachGoodsItems == null) {
			this.approachGoodsItems = approachGoodsDao.selectByTenpoGroupNo(Integer.valueOf(this.tenpoGroup), null);
		}
	}

	/**
	 * 表示リストから除外店舗分を除去する
	 */
	protected void removeSubApplicationList() {

		// 除外店舗一覧に値がある店舗は除去
		if (this.excludeShopDtoItems != null && this.excludeShopDtoItems.size() > 0) {

			Iterator<GoodsDetailsDto> it = this.goodsDetailsItems.iterator();

			this.removedGoodsDetailsItems = new ArrayList<GoodsDetailsDto>();
			Integer officeCd = null;

			while (it.hasNext()) {
				GoodsDetailsDto goodsDetailsDto = it.next();
				for (FormListDto formListDto : this.excludeShopDtoItems) {
					if (formListDto.getValue() == null) {
						continue;
					}
					officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(formListDto.getValue()));
					if (officeCd != null &&  officeCd.equals(goodsDetailsDto.getOfficeCd())){
						this.removedGoodsDetailsItems.add(goodsDetailsDto);
						it.remove();
					}
				}
			}


    		Iterator<ApproachGoodsDto> it2 = this.approachGoodsItems.iterator();

			this.removedApproachGoodsItems = new ArrayList<ApproachGoodsDto>();

			while (it2.hasNext()) {
    			ApproachGoodsDto approachGoodsDto = it2.next();
    			for (FormListDto formListDto : this.excludeShopDtoItems) {
					if (formListDto.getValue() == null) {
						continue;
					}
					officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(formListDto.getValue()));
					if (officeCd != null &&  officeCd.equals(approachGoodsDto.getOfficeCd())){
						this.removedApproachGoodsItems.add(approachGoodsDto);
						it2.remove();
					}
    			}
    		}
		}
	}

	/**
	 * サブ画面の表示リストを取得する（業務用）（除外店舗変更時）
	 */
	protected void getSubApplicationListWork() {

		if (this.goodsWorkDetailsItems == null) {
			this.goodsWorkDetailsItems =
				goodsWorkDetailsDao.selectByTenpoGroupNo(Integer.valueOf(this.tenpoGroupWork));
		}
	}

	/**
	 * 表示リストから除外店舗分を除去する（業務用）
	 */
	protected void removeSubApplicationListWork() {

		// 除外店舗一覧に値がある店舗は除去
		if (this.excludeBusinessUseShopDtoItems != null && this.excludeBusinessUseShopDtoItems.size() > 0) {

			Iterator<GoodsWorkDetailsDto> it = this.goodsWorkDetailsItems.iterator();

			this.removedGoodsWorkDetailsItems = new ArrayList<GoodsWorkDetailsDto>();
			Integer officeCd = null;

			while (it.hasNext()) {
				GoodsWorkDetailsDto goodsWorkDetailsDto = it.next();
				for (FormListDto formListDto : this.excludeBusinessUseShopDtoItems) {
					if (formListDto.getValue() == null) {
						continue;
					}
					officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(formListDto.getValue()));
					if (officeCd != null &&  officeCd.equals(goodsWorkDetailsDto.getOfficeCd())){
						this.removedGoodsWorkDetailsItems.add(goodsWorkDetailsDto);
						it.remove();
					}
				}
			}
		}
	}
	/**
	 * ステータスを取得
	 *
	 * @return
	 */
	public List<FormListDto> getStatusList() {
		HashMap<Integer, String> map = new HashMap<Integer, String>();
		map.put(HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_CONTINUE, "継続");
		map.put(HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_RECEIVABLE, "売掛");
		map.put(HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_ADJOURNMENT, "休会");
		map.put(HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_WITHDRAWAL, "退会");
		map.put(HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_SUSPEND, "停止");

		List<FormListDto> statusList = new ArrayList<FormListDto>();
		for (Map.Entry<Integer, String> entry : map.entrySet()) {
			statusList.add(new FormListDto(entry.getValue(), entry.getKey().toString()));
		}

		return statusList;
	}

	/**
	 * 決済方法を取得
	 * @return
	 */
	public List<FormListDto> getPaymentList() {
		HashMap<Integer, String> map = new HashMap<Integer, String>();
		map.put(HmConst.SALES_MONTHLY_MEMBERSHIP_PAYMENT_METHOD_DIRECT_DEBIT, "口座振替");
		map.put(HmConst.SALES_MONTHLY_MEMBERSHIP_PAYMENT_METHOD_CREDIT_CARD, "カード決済");
		map.put(HmConst.SALES_MONTHLY_MEMBERSHIP_PAYMENT_METHOD_TRANSFER, "振込み");

		List<FormListDto> payment = new ArrayList<FormListDto>();
		for (Map.Entry<Integer, String> entry : map.entrySet()) {
			payment.add(new FormListDto(entry.getValue(), entry.getKey().toString()));
		}

		return payment;
	}
	/**
	 * LiveMembersへの表示設定フラグの一括登録判定処理
	 */
	public boolean isGdsServiceDispFlgAll(){
		return HmConst.REGISTER_ALL.equals(this.gdsServiceDispFlg);
	}

	/**
	 * LiveMembersへの表示設定フラグの店舗ごと登録判定処理
	 */
	public boolean isGdsServiceDispFlgUnit(){
		return HmConst.REGISTER_UNIT.equals(this.gdsServiceDispFlg);
	}

	/**
	 * 最終予約可能時間が登録可能かチェックする
	 * @param dtStart 開始時刻
	 * @param dtEnd 終了時刻
	 * @return true:可、false:不可
	 */
	private boolean isLastReservationRegist(Date dtStart, Date dtEnd) {
		Date dtCheckTime = null;
		if (null == dtStart || null == dtEnd) {
			return true;
		}

		try {
			dtCheckTime = GrDate.strToDate3(this.lastReservationTimeHh + ":" + this.lastReservationTimeMm, "HH:mm");
		} catch(ParseException e) { return true; }
		if(null == dtCheckTime ) { return true; }

		if (dtStart.compareTo(dtEnd) >= 0) {
			if (dtCheckTime.compareTo(dtStart) < 0 && dtCheckTime.compareTo(dtEnd) <= 0 ) {
				dtCheckTime = GrDate.addDate(dtCheckTime, 1);
			}
			dtEnd = GrDate.addDate(dtEnd, 1);
		}

		try {
			if(null != dtStart && dtCheckTime.compareTo(dtStart) < 0) {
				return false;
			} else if(null != dtEnd) {
				Calendar cal = Calendar.getInstance();
				Date dtCheckWorkTime = null;
				if (!this.workTimeHh.equals("-1") && !this.workTimeMm.equals("-1")) {
					dtCheckWorkTime = GrDate.strToDate3(this.workTimeHh + ":" + this.workTimeMm, "HH:mm");
				} else {
					GoodsGroupDto goodsGroupDto = this.goodsGroupDao.selectById(this.getHansokuUserDto().getCompanyCd(), this.goodsGroup);
					dtCheckWorkTime = GrDate.strToDate3(GrDate.timestampToStr(goodsGroupDto.getWorkingHours(), "HH:mm"), "HH:mm");
				}
				cal.setTime(dtCheckWorkTime);
				Date dtAddCheckTime = GrDate.addHour(dtCheckTime, cal.get(Calendar.HOUR));
				dtAddCheckTime = GrDate.addMinute(dtAddCheckTime, cal.get(Calendar.MINUTE));
				if(dtAddCheckTime.compareTo(dtEnd) > 0) {
					return false;
				}
			}
		} catch(ParseException e) {
			if(dtCheckTime.compareTo(dtEnd) > 0) {
				return false;
			}
		}
		return true;
	}
	/**
	 * 入出庫管理設定カスタマイズ判定を設定
	 * @return
	 */
	public boolean isHmma0244AGoodsInOutHistoryCustomize() {

		return HmConst.HM_CUSTOMIZE_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA_CUSTOMIZE_GOODS_IN_OUT_HISTORY));

	}

	/**
	 * 注文リスト保存カスタマイズ
	 * @return
	 */
	public boolean isHmma024CustomizeOrderListSave() {

		return HmConst.HM_CUSTOMIZE_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA024_CUSTOMIZE_ORDER_LIST_SAVE));
	}

}