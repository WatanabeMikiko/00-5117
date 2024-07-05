/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuExpRfmAnalyzeDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 顧客マスタ拡張Dao(RFM分析用)
 * @author shirokawa
 *
 */
@S2Dao(bean=KokyakuExpRfmAnalyzeDto.class)
public interface KokyakuExpRfmAnalyzeDao{

	/**
	 * RFM分析期間からRF値を取得
	 * @param companyCd			会社コード
	 * @param tenpoGroupNo		店舗グループコード
	 * @param rDateFrom			R値 対象期間 開始日付
	 * @param rDateTo			R値 対象期間 終了日付
	 * @param fValueFrom		F値 来店回数範囲 開始値
	 * @param fValueTo			F値 来店回数範囲 終了値
	 * @param fDateFrom			F値 対象期間 開始日付
	 * @param fDateTo			F値 対象期間 終了日付
	 * @param mgTargetArea		対象 エリア
	 * @param mgTargetSex		対象 性別
	 * @param mgTargetTantou	対象 担当スタッフID
	 * @param mgTargetJob		対象 職業
	 * @param mgTargetGene		対象 年代
	 * @return 顧客マスタ拡張Dtoリスト
	 */
	@Sql(
			"SELECT " +
				"kya.*," +
				"to_date(to_char(current_timestamp,'YYYY-MM-DD'),'YYYY-MM-DD') - to_date(to_char(sal2.kyaexrfma_last_sal_open_date,'YYYY-MM-DD'),'YYYY-MM-DD') AS kyaexrfmaRValue, " +//最新購入日
				"sal1.kyaexrfma_purchase_frequency " +//購入回数（RFM分析期間中）
				",(SELECT consumer_kbn_cd FROM consumer_kbn ck WHERE ck.company_cd = kya.company_cd AND ck.generation_cd = kya.kya_nendai AND ck.sex = kya.kya_sex) AS consumerKbnCd " +
			"FROM " +
				"kokyaku kya " +
			"INNER JOIN ( " +// sal1 RFM分析期間内 会員番号, 来店回数(会計回数)
				"SELECT " +
					"sales.sal_kaiin_no, " +
					"COUNT(DISTINCT( sales.office_cd || '-' || sales.sal_term_id || '-' || sales.sal_group_no )) AS kyaexrfma_purchase_frequency " +
				"FROM " +
					"sales " +
				"WHERE " +
					"sales.company_cd = /*companyCd*/ AND " +
					"sales.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL +"' AND " +
					"tochar(sales.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') BETWEEN to_char(cast(/*fDateFrom*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND to_char(cast(/*fDateTo*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND " +
					"sales.sal_kaiin_no IS NOT NULL AND " +
					"/*IF mgTargetTantou != null*/ sales.sal_ha_user_id = /*mgTargetTantou*/ AND /*END*/ " +
					"EXISTS ( " +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.tenpo_group_no = /*tenpoGroupNo*/ AND " +
							"tgm.office_cd = sales.office_cd " +
					") " +
				"GROUP BY " +
					"sales.sal_kaiin_no " +
			") sal1 " +
			"ON " +
				"kya.kya_kaiin_no = sal1.sal_kaiin_no " +
			"INNER JOIN ( " +// sal2 会員番号, 最終来店日時
				"SELECT " +
					"sales.sal_kaiin_no," +
					"MAX(sales.sal_open_date) AS kyaexrfma_last_sal_open_date " +
				"FROM " +
					"sales " +
				"WHERE " +
					"sales.company_cd = /*companyCd*/ AND " +
					"sales.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL +"' AND " +
					"tochar(sales.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') BETWEEN to_char(cast(/*fDateFrom*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND to_char(cast(/*fDateTo*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND " +
					"sales.sal_kaiin_no IS NOT NULL AND " +
					"/*IF mgTargetTantou != null*/ sales.sal_ha_user_id = /*mgTargetTantou*/ AND /*END*/ " +
					"EXISTS (" +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.tenpo_group_no = /*tenpoGroupNo*/ AND " +
							"tgm.office_cd = sales.office_cd " +
					") " +
				"GROUP BY " +
					"sales.sal_kaiin_no " +
			") sal2 " +
			"ON " +
				"kya.kya_kaiin_no = sal2.sal_kaiin_no " +
			"WHERE " +
				"kya.company_cd = /*companyCd*/ " +
				"/*IF mgTargetArea != null*/AND kya.kya_add_cd = /*mgTargetArea*/ /*END*/ " +
				"/*IF mgTargetSex != null*/AND kya.kya_sex = /*mgTargetSex*/ /*END*/ " +
				"/*IF mgTargetJob != null*/AND kya.kya_syokugyo_cd = /*mgTargetJob*/ /*END*/ " +
				"/*IF mgTargetGene != null*/AND kya.kya_nendai = /*mgTargetGene*/ /*END*/ "
			)
	@Arguments( {"companyCd" , "tenpoGroupNo" , "fDateFrom" , "fDateTo" , "mgTargetArea" , "mgTargetSex" , "mgTargetTantou" , "mgTargetJob" , "mgTargetGene" })
	public List<KokyakuExpRfmAnalyzeDto> selectByDate(Integer companyCd, Integer tenpoGroupNo, Timestamp fDateFrom, Timestamp fDateTo, String mgTargetArea, String mgTargetSex, String mgTargetTantou, String mgTargetJob, String mgTargetGene);

	/**
	 * RF値による検索
	 * @param companyCd			会社コード
	 * @param tenpoGroupNo		店舗グループコード
	 * @param rDateFrom			R値 対象期間 開始日付
	 * @param rDateTo			R値 対象期間 終了日付
	 * @param fValueFrom		F値 来店回数範囲 開始値
	 * @param fValueTo			F値 来店回数範囲 終了値
	 * @param fDateTo			F値 対象期間 終了日付
	 * @param mgTargetArea		対象 エリア
	 * @param mgTargetSex		対象 性別
	 * @param mgTargetTantou	対象 担当スタッフID
	 * @param mgTargetJob		対象 職業
	 * @param mgTargetGene		対象 年代
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return 顧客マスタ拡張Dtoリスト
	 */
	@Sql(
			"SELECT " +
				"kya.*," +
				"sal2.kyaexrfma_last_sal_open_date," +//最新購入日
				"sal2.kyaexrfma_purchase_frequency_total," +//購入回数（累計）
				"sal2.kyaexrfma_purchasing_price_total " +//購入金額（累計）
			"FROM " +
				"kokyaku kya " +
			"INNER JOIN ( " +//sal2は全期間の累計データ
				"SELECT " +
					"sales.sal_kaiin_no," +
					"MAX(sales.sal_open_date) AS kyaexrfma_last_sal_open_date," +
					"COUNT(DISTINCT( sales.office_cd || '-' || sales.sal_term_id || '-' || sales.sal_group_no )) AS kyaexrfma_purchase_frequency_total," +
					"SUM(sales.sal_total) AS kyaexrfma_purchasing_price_total " +
				"FROM " +
					"sales " +
				"WHERE " +
					"sales.company_cd = /*companyCd*/ AND " +
					"sales.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL +"' AND " +
					"tochar(sales.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') <= to_char(cast(/*fDateTo*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND " +
					"sales.sal_kaiin_no IS NOT NULL AND " +
					"/*IF mgTargetTantou != null*/sales.sal_ha_user_id = /*mgTargetTantou*/ AND /*END*/" +
					"EXISTS (" +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.tenpo_group_no = /*tenpoGroupNo*/ AND " +
							"tgm.office_cd = sales.office_cd " +
					") " +
				"GROUP BY " +
					"sales.sal_kaiin_no " +
				"HAVING " +
					"MAX(tochar(sales.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "')) BETWEEN to_char(cast(/*rDateTo*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND to_char(cast(/*rDateFrom*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') " +

					"and COUNT(DISTINCT( sales.office_cd || '-' || sales.sal_term_id || '-' || sales.sal_group_no )) BETWEEN /*fValueFrom*/ AND /*fValueTo*/ " +
			") sal2 " +
			"ON " +
				"kya.kya_kaiin_no = sal2.sal_kaiin_no " +
			"WHERE " +
				"kya.company_cd = /*companyCd*/ " +
				"/*IF mgTargetArea != null*/AND kya.kya_add_cd = /*mgTargetArea*/ /*END*/ " +
				"/*IF mgTargetSex != null*/AND kya.kya_sex = /*mgTargetSex*/ /*END*/ " +
				"/*IF mgTargetJob != null*/AND kya.kya_syokugyo_cd = /*mgTargetJob*/ /*END*/ " +
				"/*IF mgTargetGene != null*/AND kya.kya_nendai = /*mgTargetGene*/ /*END*/ " +
			"/*BEGIN*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYAEXRFMA_LAST_SAL_OPEN_DATE_ASC*/ORDER BY kyaexrfma_last_sal_open_date ASC /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYAEXRFMA_LAST_SAL_OPEN_DATE_DESC*/ORDER BY kyaexrfma_last_sal_open_date DESC /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYAEXRFMA_PURCHASE_FREQUENCY_ASC*/ORDER BY kyaexrfma_purchase_frequency ASC /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYAEXRFMA_PURCHASE_FREQUENCY_DESC*/ORDER BY kyaexrfma_purchase_frequency DESC /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYAEXRFMA_PURCHASE_FREQUENCY_TOTAL_ASC*/ORDER BY kyaexrfma_purchase_frequency_total ASC /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYAEXRFMA_PURCHASE_FREQUENCY_TOTAL_DESC*/ORDER BY kyaexrfma_purchase_frequency_total DESC /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYAEXRFMA_PURCHASING_PRICE_ASC*/ORDER BY kyaexrfma_purchasing_price ASC /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYAEXRFMA_PURCHASING_PRICE_DESC*/ORDER BY kyaexrfma_purchasing_price DESC /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYAEXRFMA_PURCHASING_PRICE_TOTAL_ASC*/ORDER BY kyaexrfma_purchasing_price_total ASC /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYAEXRFMA_PURCHASING_PRICE_TOTAL_DESC*/ORDER BY kyaexrfma_purchasing_price_total DESC /*END*/ " +
			"/*END*/ " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "
			)
	@Arguments( {"companyCd" , "tenpoGroupNo" , "rDateFrom" , "rDateTo" , "fValueFrom" , "fValueTo" , "fDateTo" , "mgTargetArea" , "mgTargetSex" , "mgTargetTantou" , "mgTargetJob" , "mgTargetGene" , "sortType" , "dispCntFrom" , "dispCnt" })
	public List<KokyakuExpRfmAnalyzeDto> selectByRfValue(Integer companyCd, Integer tenpoGroupNo, Timestamp rDateFrom, Timestamp rDateTo, Integer fValueFrom, Integer fValueTo, Timestamp fDateTo, String mgTargetArea, String mgTargetSex, String mgTargetTantou, String mgTargetJob, String mgTargetGene, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * RF値による検索の件数取得
	 * @param companyCd			会社コード
	 * @param tenpoGroupNo		店舗グループコード
	 * @param rDateFrom			R値 対象期間 開始日付
	 * @param rDateTo			R値 対象期間 終了日付
	 * @param fValueFrom		F値 来店回数範囲 開始値
	 * @param fValueTo			F値 来店回数範囲 終了値
	 * @param fDateTo			F値 対象期間 終了日付
	 * @param mgTargetArea		対象 エリア
	 * @param mgTargetSex		対象 性別
	 * @param mgTargetTantou	対象 担当スタッフID
	 * @param mgTargetJob		対象 職業
	 * @param mgTargetGene		対象 年代
	 * @return 件数
	 */
	@Sql(
			"SELECT " +
				"COUNT(*) " +
			"FROM " +
				"kokyaku kya " +
			"INNER JOIN ( " +//sal2 R値 期間内から 会員番号, 最新来店(会計)日を取得
				"SELECT " +
					"sales.sal_kaiin_no," +
					"MAX(sales.sal_open_date) AS kyaexrfma_last_sal_open_date " +
				"FROM " +
					"sales " +
				"WHERE " +
					"sales.company_cd = /*companyCd*/ AND " +
					"sales.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL +"' AND " +
					"tochar(sales.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') <= to_char(cast(/*fDateTo*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND " +
					"sales.sal_kaiin_no IS NOT NULL AND " +
					"/*IF mgTargetTantou != null*/sales.sal_ha_user_id = /*mgTargetTantou*/ AND /*END*/" +
					"EXISTS (" +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.tenpo_group_no = /*tenpoGroupNo*/ AND " +
							"tgm.office_cd = sales.office_cd " +
					")" +
				"GROUP BY " +
					"sales.sal_kaiin_no " +
				"HAVING " +
					"MAX(tochar(sales.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "')) BETWEEN to_char(cast(/*rDateTo*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND to_char(cast(/*rDateFrom*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') " +

					"and COUNT(DISTINCT( sales.office_cd || '-' || sales.sal_term_id || '-' || sales.sal_group_no )) BETWEEN /*fValueFrom*/ AND /*fValueTo*/ " +
			") sal2 " +
			"ON " +
				"kya.kya_kaiin_no = sal2.sal_kaiin_no " +
			"WHERE " +
				"kya.company_cd = /*companyCd*/ " +
				"/*IF mgTargetArea != null*/AND kya.kya_add_cd = /*mgTargetArea*/ /*END*/ " +
				"/*IF mgTargetSex != null*/AND kya.kya_sex = /*mgTargetSex*/ /*END*/ " +
				"/*IF mgTargetJob != null*/AND kya.kya_syokugyo_cd = /*mgTargetJob*/ /*END*/ " +
				"/*IF mgTargetGene != null*/AND kya.kya_nendai = /*mgTargetGene*/ /*END*/ "
			)
	@Arguments( {"companyCd" , "tenpoGroupNo" , "rDateFrom" , "rDateTo" , "fValueFrom" , "fValueTo" , "fDateTo" , "mgTargetArea" , "mgTargetSex" , "mgTargetTantou" , "mgTargetJob" , "mgTargetGene" })
	public int selCntByRfValue(Integer companyCd, Integer tenpoGroupNo, Timestamp rDateFrom, Timestamp rDateTo, Integer fValueFrom, Integer fValueTo, Timestamp fDateTo, String mgTargetArea, String mgTargetSex, String mgTargetTantou, String mgTargetJob, String mgTargetGene);

	public static final String SELECT_RF_KOKYAKU_1 =
		"SELECT kya.* ";
	public static final String SELECT_RF_KOKYAKU_2 =
		"SELECT COUNT(1) ";
	public static final String SELECT_RF_KOKYAKU_3 =
		"FROM " +
			"kokyaku kya " +
		"INNER JOIN ( " +//sal2は全期間の累計データ
			"SELECT " +
				"sales.sal_kaiin_no," +
				"MAX(sales.sal_open_date) AS kyaexrfma_last_sal_open_date," +
				"COUNT(DISTINCT( sales.office_cd || '-' || sales.sal_term_id || '-' || sales.sal_group_no )) AS kyaexrfma_purchase_frequency_total," +
				"SUM(sales.sal_total) AS kyaexrfma_purchasing_price_total " +
			"FROM " +
				"sales " +
			"WHERE " +
				"sales.company_cd = /*companyCd*/ AND " +
				"sales.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL +"' AND " +
				"tochar(sales.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') <= to_char(cast(/*fDateTo*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND " +
				"sales.sal_kaiin_no IS NOT NULL AND " +
				"EXISTS (" +
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group_mapping tgm " +
					"WHERE " +
						"tgm.tenpo_group_no = /*tenpoGroupNo*/ AND " +
						"tgm.office_cd = sales.office_cd " +
				") " +
			"GROUP BY " +
				"sales.sal_kaiin_no " +
			"HAVING " +
				"MAX(tochar(sales.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "')) BETWEEN to_char(cast(/*rDateTo*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND to_char(cast(/*rDateFrom*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') " +

				"and COUNT(DISTINCT( sales.office_cd || '-' || sales.sal_term_id || '-' || sales.sal_group_no )) BETWEEN /*fValueFrom*/ AND /*fValueTo*/ " +
		") sal2 " +
		"ON " +
			"kya.kya_kaiin_no = sal2.sal_kaiin_no " +
		"WHERE " +
			"kya.company_cd = /*companyCd*/ " +
		"AND" +
			" kya.kya_mail_address IS NOT NULL ";

	/**
	 * RF対象顧客取得（待ちドメインの携帯ユーザのみ）
	 * @param companyCd			会社コード
	 * @param tenpoGroupNo		店舗グループコード
	 * @param rDateFrom			R値 対象期間 開始日付
	 * @param rDateTo			R値 対象期間 終了日付
	 * @param fValueFrom		F値 来店回数範囲 開始値
	 * @param fValueTo			F値 来店回数範囲 終了値
	 * @param fDateTo			F値 対象期間 終了日付
	 * @param dispCnfFrom
	 * @param dispCnt
	 * @return	顧客マスタDtoリスト
	 */
	@Sql(
			SELECT_RF_KOKYAKU_1 + SELECT_RF_KOKYAKU_3 +
			"AND substr(kya.kya_mail_address, strpos(kya.kya_mail_address, '@')+1, 50) = /*carrDomain*/ " +
			"AND kya.nlmail_flg = true " +
			"ORDER BY kya.kokyaku_cd " +
			"OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/ "
			)
	@Arguments( {"companyCd", "tenpoGroupNo", "carrDomain", "rDateFrom", "rDateTo", "fValueFrom", "fValueTo", "fDateTo", "dispCntFrom", "dispCnt" })
	public List<KokyakuDto> selSendTargetWaitCareer(Integer companyCd, Integer tenpoGroupNo, String carrDomain, Timestamp rDateFrom, Timestamp rDateTo, Integer fValueFrom, Integer fValueTo, Timestamp fDateTo, int dispCntFrom, int dispCnt);

	/**
	 * RF対象顧客取得（得待ちドメインの携帯ユーザ以外）
	 * @param companyCd			会社コード
	 * @param tenpoGroupNo		店舗グループコード
	 * @param rDateFrom			R値 対象期間 開始日付
	 * @param rDateTo			R値 対象期間 終了日付
	 * @param fValueFrom		F値 来店回数範囲 開始値
	 * @param fValueTo			F値 来店回数範囲 終了値
	 * @param fDateTo			F値 対象期間 終了日付
	 * @param dispCnfFrom
	 * @param dispCnt
	 * @return	顧客マスタDtoリスト
	 */
	@Sql(
			SELECT_RF_KOKYAKU_1 + SELECT_RF_KOKYAKU_3 +
			"AND substr(kya.kya_mail_address, strpos(kya.kya_mail_address, '@')+1, 50) " +
				"NOT IN (SELECT item_cd FROM hanyou_mast WHERE hanyou_cd = '0000000063') " +
			"AND kya.nlmail_flg = true " +
			"ORDER BY kya.kokyaku_cd " +
			"OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/ "
			)
	@Arguments( {"companyCd", "tenpoGroupNo", "rDateFrom", "rDateTo", "fValueFrom", "fValueTo", "fDateTo", "dispCntFrom", "dispCnt" })
	public List<KokyakuDto> selSendTargetNoWaitCareer(Integer companyCd, Integer tenpoGroupNo, Timestamp rDateFrom, Timestamp rDateTo, Integer fValueFrom, Integer fValueTo, Timestamp fDateTo, int dispCntFrom, int dispCnt);

	/**
	 * RF対象件数取得（待ちドメインの携帯ユーザのみ）
	 * @param companyCd			会社コード
	 * @param tenpoGroupNo		店舗グループコード
	 * @param carrDomain		ドメイン名
	 * @param rDateFrom			R値 対象期間 開始日付
	 * @param rDateTo			R値 対象期間 終了日付
	 * @param fValueFrom		F値 来店回数範囲 開始値
	 * @param fValueTo			F値 来店回数範囲 終了値
	 * @param fDateTo			F値 対象期間 終了日付
	 * @return	件数
	 */
	@Sql(
			SELECT_RF_KOKYAKU_2 + SELECT_RF_KOKYAKU_3 +
			"AND substr(kya.kya_mail_address, strpos(kya.kya_mail_address, '@')+1, 50) = /*carrDomain*/ "
			+ "AND kya.nlmail_flg = true "
			)
	@Arguments( {"companyCd", "tenpoGroupNo", "carrDomain", "rDateFrom", "rDateTo", "fValueFrom", "fValueTo", "fDateTo" })
	public int selSendTargetWaitCareerCount(Integer companyCd, Integer tenpoGroupNo, String carrDomain, Timestamp rDateFrom, Timestamp rDateTo, Integer fValueFrom, Integer fValueTo, Timestamp fDateTo);

	/**
	 * RF対象件数取得（得待ちドメインの携帯ユーザ以外）
	 * @param companyCd			会社コード
	 * @param tenpoGroupNo		店舗グループコード
	 * @param rDateFrom			R値 対象期間 開始日付
	 * @param rDateTo			R値 対象期間 終了日付
	 * @param fValueFrom		F値 来店回数範囲 開始値
	 * @param fValueTo			F値 来店回数範囲 終了値
	 * @param fDateTo			F値 対象期間 終了日付
	 * @return	件数
	 */
	@Sql(
			SELECT_RF_KOKYAKU_2 + SELECT_RF_KOKYAKU_3 +
			"AND substr(kya.kya_mail_address, strpos(kya.kya_mail_address, '@')+1, 50) " +
				"NOT IN (SELECT item_cd FROM hanyou_mast WHERE hanyou_cd = '0000000063') "
			+ "AND kya.nlmail_flg = true "
			)
	@Arguments( {"companyCd", "tenpoGroupNo", "rDateFrom", "rDateTo", "fValueFrom", "fValueTo", "fDateTo" })
	public int selSendTargetNoWaitCareerCount(Integer companyCd, Integer tenpoGroupNo, Timestamp rDateFrom, Timestamp rDateTo, Integer fValueFrom, Integer fValueTo, Timestamp fDateTo);

//	/**
//	 * RF値による検索
//	 * @param dto
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//				"kya.*," +
//				"sal2.kyaexrfma_last_sal_open_date," +//最新購入日
//				"sal1.kyaexrfma_purchase_frequency," +//購入回数（RFM分析期間中）
//				"sal1.kyaexrfma_purchasing_price," +//購入金額（RFM分析期間中）
//				"sal2.kyaexrfma_purchase_frequency_total," +//購入回数（累計）
//				"sal2.kyaexrfma_purchasing_price_total " +//購入金額（累計）
//			"FROM " +
//				"kokyaku kya " +
//			"INNER JOIN ( " +//sal1はRFM分析期間内のデータ
//				"SELECT " +
//					"sales.sal_kaiin_no," +
//					"COUNT(DISTINCT( sales.office_cd || '-' || sales.sal_term_id || '-' || sales.sal_group_no )) AS kyaexrfma_purchase_frequency," +
//					"SUM(sales.sal_total) AS kyaexrfma_purchasing_price " +
//				"FROM " +
//					"sales " +
//				"WHERE " +
//					"sales.company_cd = /*companyCd*/ AND " +
//					"sales.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL +"' AND " +
//					"tochar(sales.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') BETWEEN to_char(cast(/*fDateFrom*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND to_char(cast(/*fDateTo*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND " +
//					"sales.sal_kaiin_no IS NOT NULL AND " +
//					"EXISTS (" +
//						"SELECT " +
//							"* " +
//						"FROM " +
//							"tenpo_group_mapping tgm " +
//						"WHERE " +
//							"tgm.tenpo_group_no = /*tenpoGroupNo*/ AND " +
//							"tgm.office_cd = sales.office_cd " +
//					")" +
//				"GROUP BY " +
//					"sales.sal_kaiin_no " +
//				"HAVING " +
//					"COUNT(DISTINCT( sales.office_cd || '-' || sales.sal_term_id || '-' || sales.sal_group_no )) BETWEEN /*fValueFrom*/ AND /*fValueTo*/ " +
//			") sal1 " +
//			"ON " +
//				"kya.kya_kaiin_no = sal1.sal_kaiin_no " +
//			"INNER JOIN ( " +//sal2は全期間の累計データ
//				"SELECT " +
//					"sales.sal_kaiin_no," +
//					"MAX(sales.sal_open_date) AS kyaexrfma_last_sal_open_date," +
//					"COUNT(DISTINCT( sales.office_cd || '-' || sales.sal_term_id || '-' || sales.sal_group_no )) AS kyaexrfma_purchase_frequency_total," +
//					"SUM(sales.sal_total) AS kyaexrfma_purchasing_price_total " +
//				"FROM " +
//					"sales " +
//				"WHERE " +
//					"sales.company_cd = /*companyCd*/ AND " +
//					"sales.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL +"' AND " +
//					"tochar(sales.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') <= to_char(cast(/*fDateTo*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND " +
//					"sales.sal_kaiin_no IS NOT NULL AND " +
//					"EXISTS (" +
//						"SELECT " +
//							"* " +
//						"FROM " +
//							"tenpo_group_mapping tgm " +
//						"WHERE " +
//							"tgm.tenpo_group_no = /*tenpoGroupNo*/ AND " +
//							"tgm.office_cd = sales.office_cd " +
//					") " +
//				"GROUP BY " +
//					"sales.sal_kaiin_no " +
//				"HAVING " +
//					"MAX(tochar(sales.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "')) BETWEEN to_char(cast(/*rDateTo*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND to_char(cast(/*rDateFrom*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') " +
//			") sal2 " +
//			"ON " +
//				"kya.kya_kaiin_no = sal2.sal_kaiin_no " +
//			"WHERE " +
//				"kya.company_cd = /*companyCd*/ " +
//				"AND kya.kya_mail_address IS NOT NULL " +
//				" ORDER BY kya.kokyaku_cd " +
//				" OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/ "
//			)
//	@Arguments( {"companyCd" , "tenpoGroupNo" , "rDateFrom" , "rDateTo" , "fValueFrom" , "fValueTo" , "fDateFrom" , "fDateTo" , "mgTargetArea" , "mgTargetSex" , "mgTargetTantou" , "mgTargetJob" , "mgTargetGene" , "sortType" , "dispCntFrom" , "dispCnt" })
//	public List<KokyakuExpRfmAnalyzeDto> selectByRfValueBatch(Integer companyCd, Integer tenpoGroupNo, Timestamp rDateFrom, Timestamp rDateTo, Integer fValueFrom, Integer fValueTo, Timestamp fDateFrom, Timestamp fDateTo, String mgTargetArea, String mgTargetSex, String mgTargetTantou, String mgTargetJob, String mgTargetGene, String sortType, int dispCntFrom, int dispCnt);

//	/**
//	 * 配信件数取得
//	 * @param dto
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//				"COUNT(kya.kokyaku_cd) " +
//			"FROM " +
//				"kokyaku kya " +
//			"INNER JOIN ( " +//sal1はRFM分析期間内のデータ
//				"SELECT " +
//					"sales.sal_kaiin_no," +
//					"COUNT(DISTINCT( sales.office_cd || '-' || sales.sal_term_id || '-' || sales.sal_group_no )) AS kyaexrfma_purchase_frequency," +
//					"SUM(sales.sal_total) AS kyaexrfma_purchasing_price " +
//				"FROM " +
//					"sales " +
//				"WHERE " +
//					"sales.company_cd = /*companyCd*/ AND " +
//					"sales.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL +"' AND " +
//					"tochar(sales.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') BETWEEN to_char(cast(/*fDateFrom*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND to_char(cast(/*fDateTo*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND " +
//					"sales.sal_kaiin_no IS NOT NULL AND " +
//					"EXISTS (" +
//						"SELECT " +
//							"* " +
//						"FROM " +
//							"tenpo_group_mapping tgm " +
//						"WHERE " +
//							"tgm.tenpo_group_no = /*tenpoGroupNo*/ AND " +
//							"tgm.office_cd = sales.office_cd " +
//					")" +
//				"GROUP BY " +
//					"sales.sal_kaiin_no " +
//				"HAVING " +
//					"COUNT(DISTINCT( sales.office_cd || '-' || sales.sal_term_id || '-' || sales.sal_group_no )) BETWEEN /*fValueFrom*/ AND /*fValueTo*/ " +
//			") sal1 " +
//			"ON " +
//				"kya.kya_kaiin_no = sal1.sal_kaiin_no " +
//			"INNER JOIN ( " +//sal2は全期間の累計データ
//				"SELECT " +
//					"sales.sal_kaiin_no," +
//					"MAX(sales.sal_open_date) AS kyaexrfma_last_sal_open_date," +
//					"COUNT(DISTINCT( sales.office_cd || '-' || sales.sal_term_id || '-' || sales.sal_group_no )) AS kyaexrfma_purchase_frequency_total," +
//					"SUM(sales.sal_total) AS kyaexrfma_purchasing_price_total " +
//				"FROM " +
//					"sales " +
//				"WHERE " +
//					"sales.company_cd = /*companyCd*/ AND " +
//					"sales.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL +"' AND " +
//					"tochar(sales.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') <= to_char(cast(/*fDateTo*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND " +
//					"sales.sal_kaiin_no IS NOT NULL AND " +
//					"EXISTS (" +
//						"SELECT " +
//							"* " +
//						"FROM " +
//							"tenpo_group_mapping tgm " +
//						"WHERE " +
//							"tgm.tenpo_group_no = /*tenpoGroupNo*/ AND " +
//							"tgm.office_cd = sales.office_cd " +
//					") " +
//				"GROUP BY " +
//					"sales.sal_kaiin_no " +
//				"HAVING " +
//					"MAX(tochar(sales.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "')) BETWEEN to_char(cast(/*rDateTo*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND to_char(cast(/*rDateFrom*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') " +
//			") sal2 " +
//			"ON " +
//				"kya.kya_kaiin_no = sal2.sal_kaiin_no " +
//			"WHERE " +
//				"kya.company_cd = /*companyCd*/ " +
//				"AND kya.kya_mail_address IS NOT NULL "
//			)
//	@Arguments( {"companyCd" , "tenpoGroupNo" , "rDateFrom" , "rDateTo" , "fValueFrom" , "fValueTo" , "fDateFrom" , "fDateTo" , "mgTargetArea" , "mgTargetSex" , "mgTargetTantou" , "mgTargetJob" , "mgTargetGene" , "sortType" , "dispCntFrom" , "dispCnt" })
//	public Integer selectByRfValueBatchCount(Integer companyCd, Integer tenpoGroupNo, Timestamp rDateFrom, Timestamp rDateTo, Integer fValueFrom, Integer fValueTo, Timestamp fDateFrom, Timestamp fDateTo, String mgTargetArea, String mgTargetSex, String mgTargetTantou, String mgTargetJob, String mgTargetGene, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * RF値による検索をメルマガ、簡単宛名、アンケートのテンポラリ顧客に登録する
	 */
	public static final String SELECT_FOR_BATCH_MAIL_TMP =
			"SELECT " +
				"kya.kokyaku_cd, /*sessionId*/, /*userId*/, current_timestamp, /*userId*/, current_timestamp " +
			"FROM " +
				"kokyaku kya " +
			"INNER JOIN ( " +//sal2 R値 期間内から 会員番号, 最新来店(会計)日を取得
				"SELECT " +
					"sales.sal_kaiin_no," +
					"MAX(sales.sal_open_date) AS kyaexrfma_last_sal_open_date " +
				"FROM " +
					"sales " +
				"WHERE " +
					"sales.company_cd = /*companyCd*/ AND " +
					"sales.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL +"' AND " +
					"tochar(sales.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') <= to_char(cast(/*fDateTo*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND " +
					"sales.sal_kaiin_no IS NOT NULL AND " +
					"/*IF mgTargetTantou != null*/sales.sal_ha_user_id = /*mgTargetTantou*/ AND /*END*/" +
					"EXISTS (" +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.tenpo_group_no = /*tenpoGroupNo*/ AND " +
							"tgm.office_cd = sales.office_cd " +
					")" +
				"GROUP BY " +
					"sales.sal_kaiin_no " +
				"HAVING " +
					"MAX(tochar(sales.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "')) BETWEEN to_char(cast(/*rDateTo*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND to_char(cast(/*rDateFrom*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') " +

					"and COUNT(DISTINCT( sales.office_cd || '-' || sales.sal_term_id || '-' || sales.sal_group_no )) BETWEEN /*fValueFrom*/ AND /*fValueTo*/ " +
			") sal2 " +
			"ON " +
				"kya.kya_kaiin_no = sal2.sal_kaiin_no " +
			"WHERE " +
				"kya.company_cd = /*companyCd*/ " +
				"/*IF mgTargetArea != null*/AND kya.kya_add_cd = /*mgTargetArea*/ /*END*/ " +
				"/*IF mgTargetSex != null*/AND kya.kya_sex = /*mgTargetSex*/ /*END*/ " +
				"/*IF mgTargetJob != null*/AND kya.kya_syokugyo_cd = /*mgTargetJob*/ /*END*/ " +
				"/*IF mgTargetGene != null*/AND kya.kya_nendai = /*mgTargetGene*/ /*END*/ ";

	/**
	 * RF値による検索顧客をメルマガのテンポラリ顧客に登録する
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo		店舗グループコード
	 * @param rDateFrom		R値 対象期間 開始日付
	 * @param rDateTo			R値 対象期間 終了日付
	 * @param fValueFrom		F値 来店回数範囲 開始値
	 * @param fValueTo			F値 来店回数範囲 終了値
	 * @param fDateTo			F値 対象期間 終了日付
	 * @param mgTargetArea		対象 エリア
	 * @param mgTargetSex		対象 性別
	 * @param mgTargetTantou	対象 担当スタッフID
	 * @param mgTargetJob		対象 職業
	 * @param mgTargetGene		対象 年代
	 * @param sessionId		セッションID
	 * @param userId			販促ユーザID
	 * @return	INSERT 件数
	 */
	@Sql(
			"insert into mg_tmp_individual (kokyaku_cd, session_id, reg_user, reg_date, upd_user, upd_date) " +
			SELECT_FOR_BATCH_MAIL_TMP + "AND kya.kya_mail_address IS NOT NULL AND kya.mg_flg = TRUE "
			)
	@Arguments( {"companyCd" , "tenpoGroupNo" , "rDateFrom" , "rDateTo" , "fValueFrom" , "fValueTo" , "fDateTo" , "mgTargetArea" , "mgTargetSex" , "mgTargetTantou" , "mgTargetJob" , "mgTargetGene", "sessionId", "userId"})
	public int insertMgTmptByRfValue(Integer companyCd, Integer tenpoGroupNo, Timestamp rDateFrom, Timestamp rDateTo, Integer fValueFrom, Integer fValueTo, Timestamp fDateTo, String mgTargetArea, String mgTargetSex, String mgTargetTantou, String mgTargetJob, String mgTargetGene, String sessionId, String userId);

	/**
	 * RF値による検索顧客を簡単宛名のテンポラリ顧客に登録する
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo		店舗グループコード
	 * @param rDateFrom		R値 対象期間 開始日付
	 * @param rDateTo			R値 対象期間 終了日付
	 * @param fValueFrom		F値 来店回数範囲 開始値
	 * @param fValueTo			F値 来店回数範囲 終了値
	 * @param fDateTo			F値 対象期間 終了日付
	 * @param mgTargetArea		対象 エリア
	 * @param mgTargetSex		対象 性別
	 * @param mgTargetTantou	対象 担当スタッフID
	 * @param mgTargetJob		対象 職業
	 * @param mgTargetGene		対象 年代
	 * @param sessionId		セッションID
	 * @param userId			販促ユーザID
	 * @return	INSERT 件数
	 */
	@Sql(
			"insert into letter_tmp_individual (kokyaku_cd, session_id, reg_user, reg_date, upd_user, upd_date) " +
			SELECT_FOR_BATCH_MAIL_TMP +
			"AND CASE " +
				"WHEN kya.dm_address_kbn is null OR kya.dm_address_kbn = '1' THEN " +
					"(COALESCE(kya.kya_address1, '') || COALESCE(kya.kya_address2, '') || COALESCE(kya.kya_address3, '')) != '' " +
				"WHEN kya.dm_address_kbn = '2' THEN " +
					"(COALESCE(kya.kya_kinmu_saki_add1, '') || COALESCE(kya.kya_kinmu_saki_add2, '') || COALESCE(kya.kya_kinmu_saki_add3, '')) != '' " +
				"ELSE FALSE " +
			"END " +
			"AND kya.kya_dm_flg = TRUE  "
			)
	@Arguments( {"companyCd" , "tenpoGroupNo" , "rDateFrom" , "rDateTo" , "fValueFrom" , "fValueTo" , "fDateTo" , "mgTargetArea" , "mgTargetSex" , "mgTargetTantou" , "mgTargetJob" , "mgTargetGene", "sessionId", "userId"})
	public int insertLetterTmptByRfValue(Integer companyCd, Integer tenpoGroupNo, Timestamp rDateFrom, Timestamp rDateTo, Integer fValueFrom, Integer fValueTo, Timestamp fDateTo, String mgTargetArea, String mgTargetSex, String mgTargetTantou, String mgTargetJob, String mgTargetGene, String sessionId, String userId);

	/**
	 * RF値による検索顧客をアンケートのテンポラリ顧客に登録する
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo		店舗グループコード
	 * @param rDateFrom		R値 対象期間 開始日付
	 * @param rDateTo			R値 対象期間 終了日付
	 * @param fValueFrom		F値 来店回数範囲 開始値
	 * @param fValueTo			F値 来店回数範囲 終了値
	 * @param fDateTo			F値 対象期間 終了日付
	 * @param mgTargetArea		対象 エリア
	 * @param mgTargetSex		対象 性別
	 * @param mgTargetTantou	対象 担当スタッフID
	 * @param mgTargetJob		対象 職業
	 * @param mgTargetGene		対象 年代
	 * @param sessionId		セッションID
	 * @param userId			販促ユーザID
	 * @return	INSERT 件数
	 */
	@Sql(
			"insert into send_enq_tmp_kokyaku (kokyaku_cd, session_id, reg_user, reg_date, upd_user, upd_date) " +
			SELECT_FOR_BATCH_MAIL_TMP + "AND kya.kya_mail_address IS NOT NULL AND kya.enq_flg = TRUE "
			)
	@Arguments( {"companyCd" , "tenpoGroupNo" , "rDateFrom" , "rDateTo" , "fValueFrom" , "fValueTo" , "fDateTo" , "mgTargetArea" , "mgTargetSex" , "mgTargetTantou" , "mgTargetJob" , "mgTargetGene", "sessionId", "userId"})
	public int insertEnqTmptByRfValue(Integer companyCd, Integer tenpoGroupNo, Timestamp rDateFrom, Timestamp rDateTo, Integer fValueFrom, Integer fValueTo, Timestamp fDateTo, String mgTargetArea, String mgTargetSex, String mgTargetTantou, String mgTargetJob, String mgTargetGene, String sessionId, String userId);

}
