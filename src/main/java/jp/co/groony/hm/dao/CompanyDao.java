/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.TantouEigyouDto;

/**
 * 販促アプリの購入会社テーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=CompanyDto.class)
public interface CompanyDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<CompanyDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @return
	 */
	@Arguments("company_cd")
	public CompanyDto selectById(Integer companyCd);

	/**
	 * 主キーによる店舗情報表示用データ取得
	 * @param companyCd
	 * @return
	 */
	@Sql(	"SELECT " +
			"	GET_ITEM_NAME( /* HmConst.HCD_KEIYAKU_KBN*/'0000000017', co.co_keiyaku_kbn) AS co_keiyaku_kbn_name," +
			"	GET_ITEM_NAME( /* HmConst.HCD_GYOUSYU_CD*/'0000000002', co.co_gyousyu_cd) AS co_gyousyu_name," +
			"	GET_ITEM_NAME( /* HmConst.HCD_SEX_CD*/'0000000006', co.co_tan_sex_cd) AS co_tan_sex," +
			"	GET_ITEM_NAME( /* HmConst.HCD_SEX_CD*/'0000000006', co.co_ket_sex_cd) AS co_ket_sex," +
			"	(SELECT ta_name FROM tantou_eigyou te WHERE te.ta_eigyo_cd = co.co_ta_eigyo_cd ) AS co_ta_name," +
			"	co.co_post_no1 AS co_post_no," +
			"	GET_ADDRESS( co.co_add_cd, co.co_address1, co.co_address2, co.co_address3 ) AS co_address ," +
			"	co.co_tel1 AS co_tel," +
			"	co.co_tan_tel1 AS co_tan_tel," +
			"	co.co_tan_m_tel1 AS co_tan_m_tel," +
			"	co.co_ket_tel1 AS co_ket_tel," +
			"	co.co_ket_m_tel1 AS co_ket_m_tel," +
			"	TO_CHAR(co.reg_date,'YYYY/mm/dd') AS co_reg_date," +
			"	CASE WHEN ( SELECT 1 FROM kounyu_service ks WHERE ks.company_cd = co.company_cd LIMIT 1 ) IS NULL THEN TRUE ELSE FALSE END AS delDispFlg," +
			"	co.* " +
			"FROM " +
			"	company co " +
			"WHERE " +
			"	co.company_cd = /*companyCd*/1")
	@Arguments( "companyCd" )
	public CompanyDto dipCompanyById(Integer companyCd);

	/**
	 * 社名チェック
	 * @param TaName
	 * @return
	 */
	@Arguments("co_sya_mei")
	public List<TantouEigyouDto> chkCoSyaMei(String coSyaMei);

	/**
	 * ログインURLチェック
	 * @param TaName
	 * @return
	 */
	@Arguments("co_login_Url")
	public List<CompanyDto> chkCoLoginUrl(String coLoginUrl);

	/**
	 * 業種チェック
	 * @param gyousyuCd
	 * @return
	 */
	@Arguments("co_gyousyu_cd")
	public List<TantouEigyouDto> selectByGyousyuCd(String gyousyuCd);


	/**
	 * 検索キー項目によるグループ企業検索
	 * @author matuda
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	te.ta_name AS co_ta_name," +
			"	GET_ADDRESS(co.co_add_cd,co.co_address1,co.co_address2,co.co_address3) AS co_address ," +
			"	COALESCE( co.co_tel1, '　') AS co_tel," +
			"	/*IF skey.cutCoSyaMeiSize>0*/CASE WHEN /*skey.cutCoSyaMeiSize*/15 < CHAR_LENGTH( co.co_sya_mei ) THEN SUBSTR( co.co_sya_mei,1,/*skey.cutCoSyaMeiSize*/15) || '...' ELSE COALESCE(co.co_sya_mei, '　') END AS coCutSyaMeiDsp,/*END*/ " +
			"	/*IF skey.cutCoAddSize>0*/CASE WHEN /*skey.cutCoAddSize*/10 < CHAR_LENGTH( GET_ADDRESS(co.co_add_cd,co.co_address1,co.co_address2,co.co_address3) ) THEN SUBSTR( GET_ADDRESS(co.co_add_cd,co.co_address1,co.co_address2,co.co_address3),1,/*skey.cutCoAddSize*/10) || '...' ELSE COALESCE( GET_ADDRESS(co.co_add_cd,co.co_address1,co.co_address2,co.co_address3), '　') END AS coCutAddDsp,/*END*/ " +
			"	/*IF skey.cutCoTaNameSize>0*/CASE WHEN /*skey.cutCoTaNameSize*/10 < CHAR_LENGTH( te.ta_name ) THEN SUBSTR( te.ta_name,1,/*skey.cutCoTaNameSize*/10) || '...' ELSE COALESCE( te.ta_name, '　') END AS coCutTaNameDsp,/*END*/ " +
			"	co.* " +
			"FROM " +
			"	company_group cg JOIN company co ON cg.grp_company_cd = co.company_cd LEFT OUTER JOIN tantou_eigyou te ON co.co_ta_eigyo_cd = te.ta_eigyo_cd " +
			"WHERE " +
			"/*IF skey.schCompanyCd!=null*/cg.company_cd = /*skey.schCompanyCd*/1/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/ORDER BY co.reg_date ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_DESC*/ORDER BY co.reg_date DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_SYAMEI_ASC*/ORDER BY co.co_sya_mei ASC, co.reg_date DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_SYAMEI_DESC*/ORDER BY co.co_sya_mei DESC, co.reg_date ASC/*END*/;")
	@Arguments( { "skey", "sortType" })
	public List<CompanyDto> selGkigyouBySchKey(CompanySKey skey, String sortType);

	/**
	 * 社名による検索（データ件数取得）
	 * @param coSyaMei
	 * @return
	 * @author ootsubo
	 */
	@Sql("SELECT " +
			"	count(1) " +
			"FROM " +
			"	company co " +
			"WHERE " +
			"	co.co_sya_mei LIKE '%' || /*coSyaMei*/'' || '%' " +
			"OR " +
			"	co.co_furigana LIKE '%' || /*coSyaMei*/'' || '%' ;")
	@Arguments( "coSyaMei" )
	public int selectCntByCoSyaMei( String coSyaMei );

	/**
	 * 社名による検索
	 * @param coSyaMei
	 * @return
	 * @author ootsubo - matsuda
	 */
	@Sql (
			"SELECT " +
				"co.*, " +
				"(SELECT ta_name from tantou_eigyou te where te.ta_eigyo_cd = co.co_ta_eigyo_cd ) as co_ta_name, " +
				"(SELECT GET_ITEM_NAME('" + HmConst.HCD_TANTOU_ROLE_KBN + "', te.ta_role ) from tantou_eigyou te where te.ta_eigyo_cd = co.co_ta_eigyo_cd ) as co_tan_yaku_mei, " +
				"GET_ADDRESS(co.co_add_cd,co.co_address1,co.co_address2,co.co_address3) AS co_address , " +
				"co.co_tel1 AS co_tel, " +
				"co.co_tan_tel1 AS co_tan_tel, " +
				"co.co_tan_m_tel1 AS co_tan_m_tel, " +
				"CASE WHEN ( SELECT 1 FROM kounyu_service ks WHERE ks.company_cd = co.company_cd LIMIT 1 ) IS NULL THEN TRUE ELSE FALSE END AS delDispFlg, " +
				"CASE " +
			    	"WHEN 15 < CHAR_LENGTH( GET_ADDRESS(co.co_add_cd,co.co_address1,co.co_address2,co.co_address3) ) " +
			    	"THEN SUBSTR( GET_ADDRESS(co.co_add_cd,co.co_address1,co.co_address2,co.co_address3), 1, 15 ) || '...' " +
			    	"ELSE GET_ADDRESS(co.co_add_cd,co.co_address1,co.co_address2,co.co_address3) " +
			    	"END AS co_address_cut " +
			"FROM " +
				"company co " +
			"WHERE " +
				"co.co_sya_mei LIKE '%' || /*coSyaMei*/'' || '%' " +
				"OR " +
				"co.co_furigana LIKE '%' || /*coSyaMei*/'' || '%' " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_SYAMEI_ASC */ ORDER BY co.co_kashira ASC, co.company_cd ASC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_SYAMEI_DESC*/ ORDER BY co.co_kashira DESC, co.company_cd DESC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_ADDRESS_ASC */ ORDER BY co_address ASC, co.company_cd ASC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_ADDRESS_DESC*/ ORDER BY co_address DESC, co.company_cd DESC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TA_NAME_ASC */ ORDER BY co_ta_name ASC, co.company_cd ASC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TA_NAME_DESC*/ ORDER BY co_ta_name DESC, co.company_cd DESC/*END*/" +
			"/*IF sortType==null*/ ORDER BY co.co_kashira ASC, co.co_furigana ASC, co.company_cd ASC/*END*/" +
			" OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/ "
			)
	@Arguments( { "sortType", "coSyaMei", "dispCntFrom", "dispCnt"} )
	public List<CompanyDto> selectByCoSyaMei( String sortType, String coSyaMei, int dispCntFrom, int dispCnt );

	/**
	 * 複数条件による検索（データ件数取得）
	 * @param coSyaMei
	 * @return
	 * @author ootsubo - matsuda
	 */
	@Sql(
			"SELECT " +
			"	count(1) " +
			"FROM " +
			"	company co " +
			"/*BEGIN*/ " +
			"WHERE " +
			"	/*IF khKbnCondition!=null*//*$khKbnCondition*//*END*/ " +
			"	/*IF coAddCd!=null*/AND co.co_add_cd = /*coAddCd*/1/*END*/ " +
			"	/*IF coGyousyuCd!=null*/AND co.co_gyousyu_cd = /*coGyousyuCd*/1/*END*/ " +
			"	/*IF coTaEigyoCd!=null*/AND co.co_ta_eigyo_cd = /*coTaEigyoCd*/1/*END*/ " +
			"/*END*/ ;")
	@Arguments( {"khKbnCondition","coAddCd","coGyousyuCd","coTaEigyoCd"} )
	public int selectCntByMultiple( String khKbnCondition, String coAddCd, String coGyousyuCd, String coTaEigyoCd );
	/**
	 * 複数条件による検索
	 * @param coSyaMei
	 * @return
	 * @author ootsubo - matsuda
	 */
	@Sql (
			"SELECT " +
				"co.*, " +
				"(SELECT ta_name from tantou_eigyou te where te.ta_eigyo_cd = co.co_ta_eigyo_cd ) as co_ta_name, " +
				"(SELECT GET_ITEM_NAME('" + HmConst.HCD_TANTOU_ROLE_KBN + "', te.ta_role ) from tantou_eigyou te where te.ta_eigyo_cd = co.co_ta_eigyo_cd ) as co_tan_yaku_mei, " +
				"GET_ADDRESS(co.co_add_cd,co.co_address1,co.co_address2,co.co_address3) AS co_address , " +
				"co.co_tel1 AS co_tel, " +
				"co.co_tan_tel1 AS co_tan_tel, " +
				"co.co_tan_m_tel1 AS co_tan_m_tel, " +
				"CASE WHEN ( SELECT 1 FROM kounyu_service ks WHERE ks.company_cd = co.company_cd LIMIT 1 ) IS NULL THEN TRUE ELSE FALSE END AS delDispFlg, " +
				"CASE " +
			    	"WHEN 15 < CHAR_LENGTH( GET_ADDRESS(co.co_add_cd,co.co_address1,co.co_address2,co.co_address3) ) " +
			    	"THEN SUBSTR( GET_ADDRESS(co.co_add_cd,co.co_address1,co.co_address2,co.co_address3), 1, 15 ) || '...' " +
			    	"ELSE GET_ADDRESS(co.co_add_cd,co.co_address1,co.co_address2,co.co_address3) " +
			    	"END AS co_address_cut " +
			"FROM " +
				"company co " +
			"/*BEGIN*/ " +
			"WHERE " +
				"/*IF khKbnCondition!=null*//*$khKbnCondition*//*END*/ " +
				"/*IF coAddCd!=null*/AND co.co_add_cd = /*coAddCd*/1/*END*/ " +
				"/*IF coGyousyuCd!=null*/AND co.co_gyousyu_cd = /*coGyousyuCd*/1/*END*/ " +
				"/*IF coTaEigyoCd!=null*/AND co.co_ta_eigyo_cd = /*coTaEigyoCd*/1/*END*/ " +
			"/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_SYAMEI_ASC */ ORDER BY co.co_kashira ASC, co.company_cd ASC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_SYAMEI_DESC*/ ORDER BY co.co_kashira DESC, co.company_cd DESC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_ADDRESS_ASC */ ORDER BY co_address ASC, co.company_cd ASC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_ADDRESS_DESC*/ ORDER BY co_address DESC, co.company_cd DESC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TA_NAME_ASC */ ORDER BY co_ta_name ASC, co.company_cd ASC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TA_NAME_DESC*/ ORDER BY co_ta_name DESC, co.company_cd DESC/*END*/" +
			"/*IF sortType==null*/ ORDER BY co.co_kashira ASC, co.co_furigana ASC, co.company_cd ASC/*END*/" +
			" OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/ "
			)
	@Arguments( { "sortType", "khKbnCondition","coAddCd","coGyousyuCd","coTaEigyoCd", "dispCntFrom", "dispCnt"} )
	public List<CompanyDto> selectByMultiple( String sortType, String khKbnCondition, String coAddCd, String coGyousyuCd, String coTaEigyoCd, int dispCntFrom, int dispCnt );

	/**
	 * 頭文字による検索（データ件数取得）
	 * @param coSyaMei
	 * @return
	 * @author ootsubo
	 */
	@Sql("SELECT " +
			"	count(1) " +
			"FROM " +
			"	company co " +
			"WHERE " +
			"	co.co_kashira ~ /*kashiraMoji*/ ;")
	@Arguments("kashiraMoji")
	public int selectCntByKashiraMoji( String kashiraMoji );
	/**
	 * 頭文字による検索
	 * @param coSyaMei
	 * @return
	 * @author ootsubo - matsuda
	 */
	@Sql (
			"SELECT " +
				"co.*, " +
				"(SELECT ta_name from tantou_eigyou te where te.ta_eigyo_cd = co.co_ta_eigyo_cd ) as co_ta_name, " +
				"(SELECT GET_ITEM_NAME('" + HmConst.HCD_TANTOU_ROLE_KBN + "', te.ta_role ) from tantou_eigyou te where te.ta_eigyo_cd = co.co_ta_eigyo_cd ) as co_tan_yaku_mei, " +
				"GET_ADDRESS(co.co_add_cd,co.co_address1,co.co_address2,co.co_address3) AS co_address , " +
				"co.co_tel1 AS co_tel, " +
				"co.co_tan_tel1 AS co_tan_tel, " +
				"co.co_tan_m_tel1 AS co_tan_m_tel, " +
				"CASE WHEN ( SELECT 1 FROM kounyu_service ks WHERE ks.company_cd = co.company_cd LIMIT 1 ) IS NULL THEN TRUE ELSE FALSE END AS delDispFlg, " +
				"CASE " +
			    	"WHEN 15 < CHAR_LENGTH( GET_ADDRESS(co.co_add_cd,co.co_address1,co.co_address2,co.co_address3) ) " +
			    	"THEN SUBSTR( GET_ADDRESS(co.co_add_cd,co.co_address1,co.co_address2,co.co_address3), 1, 15 ) || '...' " +
			    	"ELSE GET_ADDRESS(co.co_add_cd,co.co_address1,co.co_address2,co.co_address3) " +
			    	"END AS co_address_cut " +
			"FROM " +
				"company co " +
			"WHERE " +
				"co.co_kashira ~ /*kashiraMoji*/'お' " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_SYAMEI_ASC */ ORDER BY co.co_kashira ASC, co.company_cd ASC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_SYAMEI_DESC*/ ORDER BY co.co_kashira DESC, co.company_cd DESC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_ADDRESS_ASC */ ORDER BY co_address ASC, co.company_cd ASC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_ADDRESS_DESC*/ ORDER BY co_address DESC, co.company_cd DESC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TA_NAME_ASC */ ORDER BY co_ta_name ASC, co.company_cd ASC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TA_NAME_DESC*/ ORDER BY co_ta_name DESC, co.company_cd DESC/*END*/" +
			"/*IF sortType==null*/ ORDER BY co.co_kashira ASC, co.co_furigana ASC, co.company_cd ASC/*END*/" +
			" OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/ "
			)
	@Arguments( { "sortType", "kashiraMoji", "dispCntFrom", "dispCnt"} )
	public List<CompanyDto> selectByKashiraMoji( String sortType, String kashiraMoji, int dispCntFrom, int dispCnt );


	/**
	 * 検索キー項目によるデータ件数取得
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	count(1) " +
			"FROM " +
			"	company co " +
			"/*BEGIN*/ " +
			"WHERE " +
			"/*IF skey.khKbnCondition!=null*//*$skey.khKbnCondition*//*END*/ " +
			"/*IF skey.schCoSyaMei!=null*/AND(co.co_sya_mei LIKE '%' || /*skey.schCoSyaMei*/'会社' || '%' OR co.co_furigana LIKE '%' || /*skey.schCoSyaMei*/'カイシャ' || '%' )/*END*/ " +
			"/*IF skey.schCoAddCd!=null*/AND co.co_add_cd= /*skey.schCoAddCd*/'1'/*END*/ " +
			"/*IF skey.schCoGyousyuCd!=null*/AND co.co_gyousyu_cd = /*skey.schCoGyousyuCd*/'1'/*END*/ " +
			"/*IF skey.schCoTaEigyouCd!=null*/AND co.co_ta_eigyo_cd = /*skey.schCoTaEigyouCd*/'1'/*END*/ " +
			"/*IF skey.schCoKashira!=null*/AND co.co_kashira ~ /*skey.schCoKashira*/'あ'/*END*/ " +
			"/*END*/")
	@Arguments( {"skey"})
	public int selCntBySchKey(CompanySKey skey);


	/**
	 * 検索キー項目によるページデータ検索
	 * @author matuda
	 * @return
	 */
	@Sql("SELECT " +
			"	GET_ITEM_NAME( /* HmConst.HCD_KEIYAKU_KBN*/'0000000017', co.co_keiyaku_kbn) AS co_keiyaku_kbn_name, " +
			"	te.ta_name AS co_ta_name, " +
			"	(SELECT GET_ITEM_NAME(/* HmConst.HCD_TANTOU_ROLE_KBN*/'0000000016', te.ta_role ) FROM tantou_eigyou te WHERE te.ta_eigyo_cd = co.co_ta_eigyo_cd ) AS co_tan_yaku_mei, " +
			"	GET_ADDRESS(co.co_add_cd,co.co_address1,co.co_address2,co.co_address3) AS co_address , " +
			"	COALESCE( co.co_tel1, '　') AS co_tel, " +
			"	co.co_tan_tel1 AS co_tan_tel, " +
			"	co.co_tan_m_tel1 AS co_tan_m_tel, " +
			"	( SELECT login_date FROM user_connection WHERE company_cd = co.company_cd ORDER BY login_date DESC OFFSET 0 LIMIT 1 ) AS loginDate, " +
			"	CASE WHEN ( SELECT 1 FROM kounyu_service ks WHERE ks.company_cd = co.company_cd LIMIT 1 ) IS NULL THEN TRUE ELSE FALSE END AS delDispFlg, " +
			"	/*IF skey.cutCoSyaMeiSize>0*/CASE WHEN /*skey.cutCoSyaMeiSize*/15 < CHAR_LENGTH( co.co_sya_mei ) THEN SUBSTR( co.co_sya_mei,1,/*skey.cutCoSyaMeiSize*/15) || '...' ELSE COALESCE(co.co_sya_mei, '　') END AS coCutSyaMeiDsp,/*END*/ " +
			"	/*IF skey.cutCoAddSize>0*/CASE WHEN /*skey.cutCoAddSize*/10 < CHAR_LENGTH( GET_ADDRESS(co.co_add_cd,co.co_address1,co.co_address2,co.co_address3) ) THEN SUBSTR( GET_ADDRESS(co.co_add_cd,co.co_address1,co.co_address2,co.co_address3),1,/*skey.cutCoAddSize*/10) || '...' ELSE COALESCE( GET_ADDRESS(co.co_add_cd,co.co_address1,co.co_address2,co.co_address3), '　') END AS coCutAddDsp,/*END*/ " +
			"	/*IF skey.cutCoTaNameSize>0*/CASE WHEN /*skey.cutCoTaNameSize*/10 < CHAR_LENGTH( te.ta_name ) THEN SUBSTR( te.ta_name,1,/*skey.cutCoTaNameSize*/10) || '...' ELSE COALESCE( te.ta_name, '　') END AS coCutTaNameDsp,/*END*/ " +
			"	co.* " +
			"FROM " +
			"	company co LEFT OUTER JOIN tantou_eigyou te ON co.co_ta_eigyo_cd = te.ta_eigyo_cd " +
			"/*BEGIN*/ " +
			"WHERE " +
			"/*IF skey.khKbnCondition!=null*//*$skey.khKbnCondition*//*END*/ " +
			"/*IF skey.schCoSyaMei!=null*/AND(co.co_sya_mei LIKE '%' || /*skey.schCoSyaMei*/'会社' || '%' OR co.co_furigana LIKE '%' || /*skey.schCoSyaMei*/'カイシャ' || '%' )/*END*/ " +
			"/*IF skey.schCoAddCd!=null*/AND co.co_add_cd= /*skey.schCoAddCd*/'1'/*END*/ " +
			"/*IF skey.schCoGyousyuCd!=null*/AND co.co_gyousyu_cd = /*skey.schCoGyousyuCd*/'1'/*END*/ " +
			"/*IF skey.schCoTaEigyouCd!=null*/AND co.co_ta_eigyo_cd = /*skey.schCoTaEigyouCd*/'1'/*END*/ " +
			"/*IF skey.schCoKashira!=null*/AND co.co_kashira ~ /*skey.schCoKashira*/'あ'/*END*/ " +
			"/*IF skey.schOutCompanyCd>0*/AND (co.company_cd <> /*skey.schOutCompanyCd*/'1')/*END*/ " +
			"/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_COMPANYCD_ASC */ ORDER BY co.company_cd ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_COMPANYCD_DESC*/ ORDER BY co.company_cd DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_SYAMEI_ASC */ ORDER BY co.co_kashira ASC, co.company_cd ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_SYAMEI_DESC*/ ORDER BY co.co_kashira DESC, co.company_cd DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_ADDRESS_ASC */ ORDER BY co_address ASC, co.company_cd ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_ADDRESS_DESC*/ ORDER BY co_address DESC, co.company_cd DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TA_NAME_ASC */ ORDER BY co_ta_name ASC, co.company_cd ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TA_NAME_DESC*/ ORDER BY co_ta_name DESC, co.company_cd DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_COMPANY_TIMESTAMP_ASC */ ORDER BY co.upd_date ASC, co.company_cd ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_COMPANY_TIMESTAMP_DESC*/ ORDER BY co.upd_date DESC, co.company_cd DESC/*END*/ " +
			"/*IF sortType==null*/ ORDER BY co.co_kashira ASC, co.co_furigana ASC, co.company_cd ASC/*END*/ " +
			" OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10;")
	@Arguments( { "skey", "sortType", "dispCntFrom", "dispCnt" })
	public List<CompanyDto> selPageBySchKey(CompanySKey skey, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 購入サービスによる会社一覧取得
	 * @author matuda
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"company com " +
				"JOIN kounyu_service ks ON com.company_cd = ks.company_cd " +
			"WHERE " +
				"ks.service_cd = /*serviceCd*/ "
			)
	@Arguments( { "serviceCd" })
	public List<CompanyDto> selectByKounyuService( String serviceCd );


	/**
	 * 顧客インポート・エクスポート情報取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"get_item_name('"+HmConst.HCD_KOKYAKU_INPORT_STATUS+"', inport_status) AS kokyakuImportStatusName, " +
				"get_item_name('"+HmConst.HCD_KOKYAKU_EXPORT_STATUS+"', export_status) AS kokyakuExportStatusName " +
			"FROM " +
				"company " +
			"WHERE " +
				"company_cd = /*companyCd*/"
			)
	@Arguments("companyCd")
	public CompanyDto selectKokyakuIoData(Integer companyCd);
	
	/**
	 * 顧客インポート・エクスポート情報取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"get_item_name('"+HmConst.HCD_KOKYAKU_INPORT_STATUS+"', inport_status) AS kokyakuImportStatusName, " +
				"get_item_name('"+HmConst.HCD_KOKYAKU_EXPORT_STATUS + "', isa_export_status) AS kokyakuExportStatusName " +
			"FROM " +
				"company " +
			"WHERE " +
				"company_cd = /*companyCd*/"
			)
	@Arguments("companyCd")
	public CompanyDto selectKokyakuIoDataIsaCsv(Integer companyCd);
	
	/**
	 * 顧客インポート・エクスポート情報取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"get_item_name('"+HmConst.HCD_KOKYAKU_INPORT_STATUS+"', inport_status) AS kokyakuImportStatusName, " +
				"get_item_name('"+HmConst.HCD_KOKYAKU_EXPORT_STATUS + "', kfbd_export_status) AS kokyakuExportStatusName " +
			"FROM " +
				"company " +
			"WHERE " +
				"company_cd = /*companyCd*/"
			)
	@Arguments("companyCd")
	public CompanyDto selectKokyakuIoDataKfbdCsv(Integer companyCd);
	
	/**
	 * 顧客インポート・エクスポート情報取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"get_item_name('"+HmConst.HCD_KOKYAKU_EXPORT_STATUS + "', s_export_status) AS kokyakuExportStatusName " +
			"FROM " +
				"company " +
			"WHERE " +
				"company_cd = /*companyCd*/"
			)
	@Arguments("companyCd")
	public CompanyDto selectKokyakuIoDataSalesDetailsCsv(Integer companyCd);

	/**
	 * POS契約可能台数取得
	 * @author shimajiri;2010/12/03
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT co_pos_term_cnt " +
			"FROM company " +
			"WHERE company_cd = /*companyCd*/ "
	)
	@Arguments({"companyCd"})
	public Integer selectPosTermCnt(Integer companyCd);

	/**
	 * 会社キーによる会社コード取得
	 * @author ootsubo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"com.company_cd " +
			"FROM " +
				"company com " +
			"WHERE " +
				"com.co_login_url = /*companyKey*/ "
			)
	@Arguments( { "companyKey" })
	public Integer selectCompanyCdByCompanyKey( String companyKey );

	/**
	 * POS管理（会社単位）とJOINしてSELECT
	 * 
	 * ・POS管理（会社単位）の会社コード
	 * ・新商品金額適用年月日
	 * ・新商品金額適用済フラグ
	 * を取得
	 * 
	 * @return
	 */
	@Sql(
			"SELECT " +
				"c.*, " +
				"psmc.company_cd AS psmc_company_cd, " +
				"psmc.apply_new_price_date, " +
				"psmc.apply_new_price_flag " +
			"FROM " +
				"company c " +
			"LEFT JOIN " +
				"pos_system_manage_company psmc " +
			"ON c.company_cd = psmc.company_cd " +
			"/*BEGIN*/WHERE " +
				"/*IF coSyaMeiCond!=null && coSyaMeiCond!='' */" +
					"AND ((c.co_sya_mei LIKE '%' || /*coSyaMeiCond*/'' || '%') " +
						"OR (c.co_furigana LIKE '%' || /*coSyaMeiCond*/'ショウ' || '%')) " +
				"/*END*/" +
			"/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_COMPANYCD_ASC*/ORDER BY c.company_cd ASC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_COMPANYCD_DESC*/ORDER BY c.company_cd DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_SYAMEI_ASC*/ORDER BY c.co_kashira ASC, c.company_cd ASC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_SYAMEI_DESC*/ORDER BY c.co_kashira DESC, c.company_cd DESC /*END*/"
			)
	@Arguments( { "coSyaMeiCond", "sortType" })
	public List<CompanyDto> selectPsmcApplyNewPriceDate(String coSyaMeiCond, String sortType);
	
	/**
	 * 会社存在チェック
	 * @param 会社コード
	 * @return 有:true,無:false
	 */
	@Sql("SELECT count(1) > 0 from company where company_cd = /*companyCd*/")
	@Arguments( { "companyCd" })
	public boolean isCompanyCd(Integer companyCd);

/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(CompanyDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(CompanyDto dto);

	/**
	 * パスワード有効期限区分、パスワード有効日数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET co_passvalid_period_kbn=/*passValidPeriodKbn*/, co_passvalid_days=/*passValidDays*/ ,upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "passValidPeriodKbn", "passValidDays", "updUser"})
	public int updatePassValid(Integer companyCd, String passValidPeriodKbn, String passValidDays, String updUser);
	/**
	 * メルマガ総配信数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET co_mg_total_sendcnt=/*coMgTotalSendCnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "coMgTotalSendCnt", "updUser"})
	public int updateCoMgTotalSendCnt(Integer companyCd, int coMgTotalSendCnt, String updUser);
	/**
	 * 顧客データエクスポートステータスの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET export_status=/*exportStatus*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportStatus", "updUser"})
	public int updateExportStatus(Integer companyCd, String exportStatus, String updUser);
	/**
	 * 顧客データエクスポート日時の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET export_datetime=/*exportDatetime*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportDatetime", "updUser"})
	public int updateExportDatetime(Integer companyCd, Timestamp exportDatetime, String updUser);
	/**
	 * 顧客データエクスポート予定数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET export_allcnt=/*exportAllCnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportAllCnt", "updUser"})
	public int updateSmgSendAllCnt(Integer companyCd, int exportAllCnt, String updUser);
	/**
	 * 顧客データエクスポート済み件数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET export_cnt=/*exportCnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"company", "exportCnt", "updUser"})
	public int updateSmgSendCnt(Integer company, int exportCnt, String updUser);
	/**
	 * 顧客データエクスポートエラー件数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET export_errcnt=/*exportErrcnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportErrcnt", "updUser"})
	public int updateExportErrCnt(Integer companyCd, int exportErrcnt, String updUser);
	/**
	 * 顧客データエクスポート処理パーセントの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET ex_percent=/*exPercent*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exPercent", "updUser"})
	public int updateExPercent(Integer companyCd, int exPercent, String updUser);

	/**
	 * 顧客データインポートステータスの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET inport_status=/*importStatus*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importStatus", "updUser"})
	public int updateImportStatus(Integer companyCd, String importStatus, String updUser);
	/**
	 * 顧客データインポート日時の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET inport_datetime=/*importDatetime*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importDatetime", "updUser"})
	public int updateImportDatetime(Integer companyCd, Timestamp importDatetime, String updUser);
	/**
	 * 顧客データインポートエラー件数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET inport_errcnt=/*importErrcnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importErrcnt", "updUser"})
	public int updateImportErrCnt(Integer companyCd, int importErrcnt, String updUser);
	/**
	 * 顧客データインポート処理パーセントの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET in_percent=/*impPercent*/, upd_user=/*updUser*/, /*IF fileName != null*/import_file=/*fileName*/,/*END*/ upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "impPercent", "updUser", "fileName"})
	public int updateImpPercent(Integer companyCd, int impPercent, String updUser, String fileName );
	/**
	 * 顧客データインポートファイル名の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET import_file=/*importFile*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importFile", "updUser"})
	public int updateImpFile(Integer companyCd, String importFile, String updUser);

//	/**
//	 * メール格納ディレクトリ使用サイズ更新
//	 * ※排他制御はかかりません。
//	 * @param
//	 * @return
//	 */
//	@Sql("UPDATE company SET co_mail_box_used_size=/*MailBoxUsedSize*/ WHERE company_cd=/*companyCd*/ ")
//	@Arguments( {"companyCd", "MailBoxUsedSize"})
//	public int updateMailBoxUsedSize(Integer companyCd, long MailBoxUsedSize);

	/**
	 * メール格納ディレクトリ使用サイズ更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET co_mail_box_used_size= co_mail_box_used_size + /*MailBoxUsedSize*/ WHERE company_cd=/*companyCd*/ ")
	@Arguments( {"companyCd", "MailBoxUsedSize"})
	public int updateMailBoxUsedSize(Integer companyCd, long MailBoxUsedSize);


/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(CompanyDto dto);

	/**
	 * 店舗コードシーケンスを取得する
	 * @return company_cd
	 */
	@Sql( "SELECT NEXTVAL('company_company_cd_seq') AS seq")
	public Integer getNextvalCompanyCdSeq();

	/**
	 * ログインURLの取得
	 *
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"SELECT co_login_url from company where company_cd = /*companyCd*/"
		)
	@Arguments( { "companyCd" })
	public String getCoLoginUrl(Integer companyCd);
	
	
	/**
	 * this will update the export percentage for ISA
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET isa_ex_percent = /*exPercent*/, upd_user = /*updUser*/, upd_date = CURRENT_TIMESTAMP WHERE company_cd = /*companyCd*/")
	@Arguments( {"companyCd", "exPercent", "updUser"})
	public int updateIsaExPercent(Integer companyCd, int exPercent, String updUser);
	
	
	/**
	 * this will update the export status for ISA
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET isa_export_status=/*exportStatus*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( { "companyCd", "exportStatus", "updUser"})
	public int updateIsaExportStatus(Integer companyCd, String exportStatus, String updUser);
	
	/**
	 * this will update the export date and time for ISA
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET isa_export_datetime=/*exportDatetime*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportDatetime", "updUser"})
	public int updateIsaExportDatetime(Integer companyCd, Timestamp exportDatetime, String updUser);

	/**
	 * this will update the export error count for ISA
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET isa_export_errcnt=/*exportErrcnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportErrcnt", "updUser"})
	public int updateIsaExportErrCnt(Integer companyCd, int exportErrcnt, String updUser);
	
	
	/**
	 * this will update the export percentage for Beauty Diagnosis
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET kfbd_ex_percent = /*exPercent*/, upd_user = /*updUser*/, upd_date = CURRENT_TIMESTAMP WHERE company_cd = /*companyCd*/")
	@Arguments( {"companyCd", "exPercent", "updUser"})
	public int updateKfbdExPercent(Integer companyCd, int exPercent, String updUser);
	
	
	/**
	 * this will update the export status for Beauty Diagnosis
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET kfbd_export_status=/*exportStatus*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( { "companyCd", "exportStatus", "updUser"})
	public int updateKfbdExportStatus(Integer companyCd, String exportStatus, String updUser);
	
	/**
	 * this will update the export date and time for Beauty Diagnosis
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET kfbd_export_datetime=/*exportDatetime*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportDatetime", "updUser"})
	public int updateKfbdExportDatetime(Integer companyCd, Timestamp exportDatetime, String updUser);

	/**
	 * this will update the export error count for Beauty Diagnosis
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET kfbd_export_errcnt=/*exportErrcnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportErrcnt", "updUser"})
	public int updateKfbdExportErrCnt(Integer companyCd, int exportErrcnt, String updUser);
	
	

	
	/**
	 * this will update the export status for Accounting details sales
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET s_export_status=/*exportStatus*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( { "companyCd", "exportStatus", "updUser"})
	public int updateSalesExportStatus(Integer companyCd, String exportStatus, String updUser);
	
	/**
	 * this will update the export date and time for ISA
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET s_export_datetime=/*exportDatetime*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportDatetime", "updUser"})
	public int updateSalesExportDatetime(Integer companyCd, Timestamp exportDatetime, String updUser);

	/**
	 * this will update the export error count for ISA
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET s_export_errcnt=/*exportErrcnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportErrcnt", "updUser"})
	public int updateSalesExportErrCnt(Integer companyCd, int exportErrcnt, String updUser);
	
	/**
	 * this will update the export percentage for Beauty Diagnosis
	 * @param
	 * @return
	 */
	@Sql("UPDATE company SET s_ex_percent = /*exPercent*/, upd_user = /*updUser*/, upd_date = CURRENT_TIMESTAMP WHERE company_cd = /*companyCd*/")
	@Arguments( {"companyCd", "exPercent", "updUser"})
	public int updateSalesExPercent(Integer companyCd, int exPercent, String updUser);
	
}
