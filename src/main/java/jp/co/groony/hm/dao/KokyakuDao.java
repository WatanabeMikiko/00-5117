/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ExportKokyakuDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuGroupItemDto;
import jp.co.groony.hm.dto.SendEnqueteDto;

/**
 * 顧客マスタDao
 * @author matuda, T.Anzawa
 *
 */
@S2Dao(bean=KokyakuDto.class)
public interface KokyakuDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
	public List<KokyakuDto> selectAll();

	/**
	 * 会社コード内の全顧客データ取得
	 * @param companyCd
	 * @return
	 */
	@Arguments( { "company_cd" })
	public List<KokyakuDto> selectAllByCompanyCd( Integer companyCd );


	/**
	 * 顧客名による検索
	 * @param companyCd
	 * @param kyaName
	 * @param kyaKbn
	 * @return
	 */
	@Arguments( { "company_cd","kya_name","kya_kbn" })
	public List<KokyakuDto> selectByKyaName( Integer companyCd, String kyaName, String kyaKbn);

	/**
	 * メールアドレによる検索
	 * @param companyCd
	 * @param chkKyaMailAddress
	 * @return
	 */
	@Arguments( { "company_cd","kya_mail_address" })
	public List<KokyakuDto> selectByKyaMailAddress( Integer companyCd, String chkKyaMailAddress );

	/**
	 * 会員番号による検索
	 * @param companyCd
	 * @param kyaKaiinNo
	 * @return
	 */
	@Arguments( { "company_cd","kya_kaiin_no" })
	public List<KokyakuDto> selectByKyaKaiinNo( Integer companyCd, String kyaKaiinNo );

	/**
	 * 公開会員番号による検索
	 * @param companyCd
	 * @param kyaKaiinNo
	 * @return
	 */
	@Arguments( { "company_cd","kya_public_kaiin_no" })
	public List<KokyakuDto> selectByKyaPublicKaiinNo( Integer companyCd, String kyaPublicKaiinNo );

	/**
	 * 会員番号と会員NOによる検索
	 * @param companyCd
	 * @param kyaKaiinNo
	 * @return
	 */
	@Arguments( { "company_cd","kya_kaiin_no" })
	public KokyakuDto selectByCoKyaNo( Integer companyCd, String kyaKaiinNo );

	/**
	 * 会員番号と会員NOとパスワードによる検索
	 * @param companyCd
	 * @param kyaKaiinNo
	 * @param kyaPass
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"KOKYAKU " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				" AND kokyaku_cd = /*kokyakuCd*/ " +
				" AND kya_pass = /*kyaPass*/ "
			)
	@Arguments( { "companyCd","kokyakuCd","kyaPass" })
	public KokyakuDto selectByCoKyaPass( Integer companyCd, Integer kokyakuCd,String kyaPass );

	/**
	 * PKEY項目によるデータ取得
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"*, " +
            	"coalesce(null, '〒' || kya_post_no1 || ' ', '') || GET_ADDRESS(kya_add_cd, kya_address1, kya_address2, kya_address3) AS kyaAddressDsp, " +
            	"CASE " +
            		"WHEN 20 < CHAR_LENGTH(GET_ADDRESS(kya_add_cd, kya_address1, kya_address2, kya_address3)) THEN " +
            			"coalesce(null, '〒' || kya_post_no1 || ' ', '') || " +
            			"SUBSTR(GET_ADDRESS(kya_add_cd, kya_address1, kya_address2, kya_address3),1,20) || '...' " +
            		"ELSE " +
            			"coalesce(null, '〒' || kya_post_no1 || ' ', '') || " +
            			"GET_ADDRESS(kya_add_cd, kya_address1, kya_address2, kya_address3) " +
            		"END AS kyaCutAddressDsp " +
			"FROM " +
				"KOKYAKU " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				" and kokyaku_cd = /*kokyakuCd*/ "
			)
	@Arguments( { "companyCd", "kokyakuCd" })
	public KokyakuDto selectById(Integer companyCd, Integer kokyakuCd);

	/**
	 * PKEY項目によるデータ取得
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"KOKYAKU.*, " +
				"KOKYAKU.KYA_NAME AS KYA_NAME_GRP, " +
				"KOKYAKU.kya_tel1 AS kyaTelDsp, " +
				"hansoku_user.ha_user_name, " +
            	"coalesce(null, '〒' || KOKYAKU.kya_post_no1 || ' ', '') || GET_ADDRESS(KOKYAKU.kya_add_cd, KOKYAKU.kya_address1, KOKYAKU.kya_address2, KOKYAKU.kya_address3) AS kyaAddressDsp, " +
            	"CASE " +
            		"WHEN 20 < CHAR_LENGTH(GET_ADDRESS(KOKYAKU.kya_add_cd, KOKYAKU.kya_address1, KOKYAKU.kya_address2, KOKYAKU.kya_address3)) THEN " +
            			"coalesce(null, '〒' || KOKYAKU.kya_post_no1 || ' ', '') || " +
            			"SUBSTR(GET_ADDRESS(KOKYAKU.kya_add_cd, KOKYAKU.kya_address1, KOKYAKU.kya_address2, KOKYAKU.kya_address3),1,20) || '...' " +
            		"ELSE " +
            			"coalesce(null, '〒' || KOKYAKU.kya_post_no1 || ' ', '') || " +
            			"GET_ADDRESS(KOKYAKU.kya_add_cd, KOKYAKU.kya_address1, KOKYAKU.kya_address2, KOKYAKU.kya_address3) " +
            		"END AS kyaCutAddressDsp " +
			"FROM " +
				"KOKYAKU left outer join hansoku_user on (hansoku_user.company_cd = /*companyCd*/ and KOKYAKU.kya_tantou_cd = hansoku_user.ha_user_id) " +
			"WHERE " +
				"KOKYAKU.kokyaku_cd = /*kokyakuCd*/ " +
			"AND " +
				"KOKYAKU.company_cd = /*companyCd*/ "
			)
	@Arguments( { "companyCd", "kokyakuCd" })
	public KokyakuDto selectByCompanyKokyaku(Integer companyCd, Integer kokyakuCd);

	/**
	 * PKEY項目による表示用データ取得
	 * @param kokyakuCd
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "kokyakuCd"})
	public KokyakuDto selectByIdDsp(Integer companyCd, Integer kokyakuCd);

	public static final String SEL_PAGE_BY_SCH_KEY_FROM_WHERE =
			"FROM  kokyaku ko " +

			//会員ランク
		"	/*IF skey.memberRankEnableFlg*/ " +
				"left outer join kokyaku_member_rank kmr on (kmr.company_cd = ko.company_cd and kmr.kokyaku_cd = ko.kokyaku_cd and kmr.delete_flag != true) " +
				"left outer join member_rank mr on (mr.company_cd = kmr.company_cd and mr.member_rank_cd = kmr.member_rank_cd) " +
		"	/*END*/ " +

			"LEFT OUTER JOIN hansoku_user hu " +
			"ON ko.company_cd = hu.company_cd AND ko.kya_tantou_cd = hu.ha_user_id " +

			"LEFT OUTER JOIN c_hanyou_mast chm " +
			"ON chm.company_cd = ko.company_cd AND chm.hanyou_cd = '0000000001' AND chm.item_cd = ko.kya_douki " +

			"LEFT OUTER JOIN ( " +
				"SELECT company_cd, kvi_kaiin_no, sum(kvi_visit_count) kvi_visit_count " +
				"FROM kokyaku_visit_info " +
				"WHERE company_cd = /*skey.schCompanyCd*/ " +
				"GROUP BY company_cd, kvi_kaiin_no " +
			") kvi " +
			"ON kvi.company_cd = ko.company_cd AND kvi.kvi_kaiin_no = ko.kya_kaiin_no " +

			"LEFT OUTER JOIN ( " +
				"SELECT company_cd, sal_kaiin_no, sum(sal_sale_proceeds) total " +
				"FROM sales " +
				"WHERE company_cd = /*skey.schCompanyCd*/ " +
				"GROUP BY company_cd, sal_kaiin_no " +
			") sal " +
			"ON sal.company_cd = ko.company_cd AND sal.sal_kaiin_no = ko.kya_kaiin_no " +

			"/*IF skey.schKyaGrpCd != null*/ " +
			"JOIN ( " +
				"SELECT " +
					"kokyaku_cd " +
				"FROM " +
					"kokyaku_kanri_group_link " +
				"WHERE kokyaku_group_code = /*skey.schKyaGrpCd*/ " +
			") kyagrp " +
			"ON ko.kokyaku_cd = kyagrp.kokyaku_cd " +
			"/*END*/ " +

			"/*IF skey.schKyaGrpCdMultiple != null*/ " +
			"JOIN ( " +
            // 2018/6/5 変更（顧客数の重複防止）
			//	"SELECT " +
				"SELECT distinct " +
					"kokyaku_cd " +
				"FROM kokyaku_kanri_group_link " +
				"WHERE kokyaku_group_code in /*skey.schKyaGrpCdMultiple*/(1) " +
			") kyagrp " +
			"ON ko.kokyaku_cd = kyagrp.kokyaku_cd " +
			"/*END*/ " +

			"/*IF skey.mgNoSearchKey != null*/ " +
			"JOIN ( " +
				"select * from ( " +
					"select kokyaku_cd from mg_individual where mg_no = /*skey.mgNoSearchKey*/ " +
					"union " +
					"select kokyaku_cd from mg_reader_byform where mg_no = /*skey.mgNoSearchKey*/ " +
				") as t1  " +
				"except select kokyaku_cd from mail_rejection_kokyaku where mg_no = /*skey.mgNoSearchKey*/ " +
			") mrb " +
			"ON ko.kokyaku_cd = mrb.kokyaku_cd " +
			"/*END*/ " +

			"/*IF skey.schKokyakuOfficeCd != null*/ " +
			"INNER JOIN ( " +
				"SELECT * FROM kokyaku_office_mapping " +
				"WHERE company_cd = /*skey.schCompanyCd*/ " +
				"AND office_cd = /*skey.schKokyakuOfficeCd*/ ) kom " +
			"ON ko.company_cd = kom.company_cd " +
			"AND ko.kokyaku_cd = kom.kokyaku_cd " +
			"/*END*/ " +

            "	/*IF skey.schKokyakuOfficeCd == null && skey.limitedDisplayKokyaku1 == true*/" + // 限定検索の条件：所属店舗が指定されておらず限定検索設定が有効の場合、顧客検索の対象をログインユーザーの所属店舗内に限定する
            "	INNER JOIN" +
                    " (" +
                     " SELECT DISTINCT" +
                            " kom.company_cd" +
                           ", kom.kokyaku_cd" +
                       " FROM kokyaku_office_mapping kom" +
                      " INNER JOIN tenpo_group_mapping tgm" +
                         " ON kom.company_cd = tgm.company_cd" +
                        " AND kom.office_cd = tgm.office_cd" +
                      " INNER JOIN hansoku_user usr" +
                         " ON tgm.company_cd = usr.company_cd" +
                        " AND tgm.tenpo_group_no = usr.tenpo_group_no" +
                      " WHERE usr.company_cd = /*skey.schCompanyCd*/" +
                        " AND usr.ha_user_id = /*skey.hansokuUserId*/" +
                    " ) ldk" +
                 " ON ko.company_cd = ldk.company_cd" +
                " AND ko.kokyaku_cd = ldk.kokyaku_cd" +
            "	/*END*/ " +

			"/*BEGIN*/ " +
			"WHERE " +
			"/*IF skey.schCompanyCd!=null*/(ko.company_cd = /*skey.schCompanyCd*/1)/*END*/ " +

            //会員ランク名
            "/*IF skey.memberRankCd !=null*/AND (kmr.member_rank_cd = /*skey.memberRankCd*/)/*END*/ " +
            //会員ランク 未設定
            "/*IF skey.memberRankUnsetFlg*/AND (kmr.member_rank_cd is null)/*END*/ " +

            //会員ランク 期限切れ間近のお知らせ
            "/*IF skey.memberRankNoticeFlg*/ " +
				"and mr.member_rank_limit_flg = true " +
				"and mr.member_rank_notice_day is not null " +
				"and kmr.rank_limit_end_date is not null " +
				"and to_char(cast(kmr.rank_limit_end_date as date)-mr.member_rank_notice_day, 'yyyymmdd') <= to_char(current_timestamp, 'yyyymmdd') " +
            "/*END*/ " +

            //日後に期限切れ
            "/*IF skey.memberRankLimitOverDay != null*/ " +
				"and mr.member_rank_limit_flg = true " +
				"and kmr.rank_limit_end_date is not null " +
				"and to_char(cast(kmr.rank_limit_end_date as date)-/*skey.memberRankLimitOverDay*/, 'yyyymmdd') <= to_char(current_timestamp, 'yyyymmdd') " +
            "/*END*/ " +

			"/*IF skey.schKyaName!=null*/AND ((replace(replace( " +
			"translate(lower(ko.kya_name), " +
			"'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', " +
			"'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz') " +
			", '　', ''), ' ', '') LIKE '%' || /*skey.schKyaName*/'顧客' || '%') " +
			"or (replace(replace(ko.kya_furigana, '　', ''), ' ', '') LIKE '%' || /*skey.schKyaName*/'aaa' || '%')) " +
			"/*END*/ " +
			"/*IF skey.schKyaAddCd!=null*/AND (ko.kya_add_cd = /*skey.schKyaAddCd*/'1')/*END*/ " +
			"/*IF skey.schKyaAddCdMultiple!=null*/AND (ko.kya_add_cd in /*skey.schKyaAddCdMultiple*/(1))/*END*/ " +
			"/*IF skey.schKyaAddress!=null*/AND (GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) LIKE '%' || /*skey.schKyaAddress*/'西' || '%' )/*END*/ " +
			"/*IF skey.schKyaAddress1!=null*/AND (ko.kya_address1 LIKE '%' || /*skey.schKyaAddress1*/'西' || '%')/*END*/ " +
			"/*IF skey.schKyaAddress2!=null*/AND (ko.kya_address2 LIKE '%' || /*skey.schKyaAddress2*/'西' || '%')/*END*/ " +
			"/*IF skey.schKyaMailAddress!=null*/AND (ko.kya_mail_address LIKE '%' || /*skey.schKyaMailAddress*/'@' || '%')/*END*/ " +
			"/*IF skey.maddNullExceptFlg==true*/AND (ko.kya_mail_address IS NOT NULL and ko.kya_mail_address != '')/*END*/ " +
			"/*IF skey.schKyaKbn!=null*/AND (ko.kya_kbn = /*skey.schKyaKbn*/'1')/*END*/ " +
			"/*IF skey.schKyaKbnMultiple!=null*/AND (ko.kya_kbn in /*skey.schKyaKbnMultiple*/(1))/*END*/ " +
			"/*IF skey.schMakKbn!=null*/AND (ko.mak_kbn = /*skey.schMakKbn*/'1')/*END*/ " +
			"/*IF skey.schMakKbnMultiple!=null*/AND (ko.mak_kbn in /*skey.schMakKbnMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaSex!=null && skey.schKyaSex!=\"0\"*/AND (ko.kya_sex = /*skey.schKyaSex*/'1')/*END*/ " +
            "/*IF skey.schKyaSex!=null && skey.schKyaSex==\"0\"*/AND (ko.kya_sex IS NULL OR ko.kya_sex = '') AND (ko.kya_kbn = '1')/*END*/ " +
			"/*IF skey.schKyaSexMultiple!=null*/AND (ko.kya_sex in /*skey.schKyaSexMultiple*/(1))/*END*/ " +
			"/*IF skey.schKyaSyokugyoCd!=null*/AND (ko.kya_syokugyo_cd = /*skey.schKyaSyokugyoCd*/'1')/*END*/ " +
			"/*IF skey.schKyaSyokugyoCdMultiple!=null*/AND (ko.kya_syokugyo_cd in /*skey.schKyaSyokugyoCdMultiple*/(1))/*END*/ " +
			"/*IF skey.schKyaNendai!=null*/AND (ko.kya_nendai = /*skey.schKyaNendai*/'1')/*END*/ " +
			"/*IF skey.schKyaNendaiMultiple!=null*/AND (ko.kya_nendai in /*skey.schKyaNendaiMultiple*/(1))/*END*/ " +
			"/*IF skey.schMgFlg=='true' */AND (ko.mg_flg IS TRUE)/*END*/ " +
			"/*IF skey.schMgFlg=='false' */AND (ko.mg_flg IS FALSE)/*END*/ " +
			"/*IF skey.schKyaKashira!=null*/AND (SUBSTR(ltrim(replace(replace(ko.kya_furigana,'　',''),'（','')),1,1) ~ /*skey.schKyaKashira*/'[カキクケコ]')/*END*/ " +
			"/*IF skey.schKyaTantouCd!=null*/AND (ko.kya_tantou_cd = /*skey.schKyaTantouCd*/'1')/*END*/ " +
			"/*IF skey.schOutKokyakuCd>0*/AND (ko.kokyaku_cd <> /*skey.schOutKokyakuCd*/'1')/*END*/ " +
			"/*IF skey.schKirSearchKey!=null*/AND (ko.kir_search_key = /*skey.schKirSearchKey*/'2009-07-30 10:19:53.518_matu')/*END*/ " +
			"/*IF skey.schEnqFlg=='true' */AND (ko.enq_flg IS TRUE)/*END*/ " +
			"/*IF skey.schEnqFlg=='false' */AND (ko.enq_flg IS FALSE)/*END*/ " +
			//顧客詳細検索追加条件 START
			"/*IF skey.schKyaTel1!=null*/AND ( ko.kya_tel1 = /*skey.schKyaTel1*/'011' )/*END*/ " +
			"/*IF skey.schKyaTel2!=null*/AND ( ko.kya_tel2 = /*skey.schKyaTel2*/'555' )/*END*/ " +
			"/*IF skey.schKyaTel3!=null*/AND ( ko.kya_tel3 = /*skey.schKyaTel3*/'8888' )/*END*/ " +
			"/*IF skey.schKyaFax1!=null*/AND ( ko.kya_fax1 = /*skey.schKyaFax1*/'011' )/*END*/ " +
			"/*IF skey.schKyaFax2!=null*/AND ( ko.kya_fax2 = /*skey.schKyaFax2*/'555' )/*END*/ " +
			"/*IF skey.schKyaFax3!=null*/AND ( ko.kya_fax3 = /*skey.schKyaFax3*/'8888' )/*END*/ " +
			"/*IF skey.schKyaBirthday!=null*/AND (ko.kya_birthday = /*skey.schKyaBirthday*/'1')/*END*/ " +
			"/*IF skey.schKyaPostNo1!=null*/AND ( ko.kya_Post_No1 = /*skey.schKyaPostNo1*/'065' )/*END*/ " +
			"/*IF skey.schKyaPostNo2!=null*/AND ( ko.kya_Post_No2 = /*skey.schKyaPostNo2*/'0018' )/*END*/ " +
			"/*IF skey.schKyaKaiinNo!=null*/AND (ko.kya_public_kaiin_no LIKE /*skey.schKyaKaiinNo*/'1' || '%')/*END*/ " +
			"/*IF skey.schKyaBType!=null*/AND (ko.kya_b_type = /*skey.schKyaBType*/'1')/*END*/ " +
			"/*IF skey.schKyaGyosyuCd!=null*/AND (ko.kya_gyosyu_cd = /*skey.schKyaGyosyuCd*/'1')/*END*/ " +
			"/*IF kokyakuCdList != null*/ AND ko.kokyaku_cd IN /*kokyakuCdList*/(1)/*END*/ " +
			"/*IF skey.unKnownMailAdd*/AND (ko.kya_mail_send_error_count >= 3 AND ko.mg_flg = false AND ko.enq_flg = false)/*END*/ " +
			"/*IF skey.schBirthdayMM != null*/AND cast( to_char( ko.kya_birthday, 'MM' ) as integer ) = CAST(/*skey.schBirthdayMM*/ as integer)/*END*/ " +
			"/*IF skey.newVisiterFlg*/ " +
				"AND ko.kya_kaiin_no IN (  " +
					"SELECT sal_kaiin_no  " +
					"FROM sales  " +
					"WHERE company_cd = /*skey.schCompanyCd*/ " +
					"AND sal_kaiin_no IS NOT null " +
					"GROUP BY sal_kaiin_no " +
					"HAVING to_char( min(sal_sales_date), 'yyyy/MM/dd' ) >= /*skey.schSalesTermSta*/ " +
					"AND to_char( min(sal_sales_date), 'yyyy/MM/dd' ) <= /*skey.schSalesTermEnd*/ ) " +
			"/*END*/ " +
			"/*IF skey.schSalesTotalSta!=null || skey.schSalesTotalEnd!=null*/ " +
				"AND ko.kya_kaiin_no IN ( " +
					"SELECT ko.kya_kaiin_no " +
					"FROM kokyaku ko " +

					"LEFT OUTER JOIN sales sal " +
					"ON ko.kya_kaiin_no = sal.sal_kaiin_no " +

					"WHERE ko.company_cd = /*skey.schCompanyCd*/ " +
					"AND sal.sal_kaiin_no IS NOT null " +

					"/*IF skey.schSalesTermSta != null*/ " +
						"AND to_char( sal_sales_date, 'yyyy/MM/dd' ) >= /*skey.schSalesTermSta*/ " +
					"/*END*/ " +

					"/*IF skey.schSalesTermEnd != null*/ " +
					"AND to_char( sal_sales_date, 'yyyy/MM/dd' ) <= /*skey.schSalesTermEnd*/ " +
					"/*END*/ " +

					"GROUP BY ko.kya_kaiin_no " +
					"HAVING " +
					"/*IF skey.schSalesTotalSta != null*/ " +
					"coalesce( sum(sal.sal_total), 0) >= (/*skey.schSalesTotalSta*/ * 10000) " +
					"/*END*/ " +

					"/*IF skey.schSalesTotalSta != null && skey.schSalesTotalEnd != null*/ " +
					"AND " +
					"/*END*/ " +

					"/*IF skey.schSalesTotalEnd != null*/ " +
					"coalesce( sum(sal.sal_total), 0) <= (/*skey.schSalesTotalEnd*/ * 10000) " +
					"/*END*/ " +
				") " +
			"/*END*/ " +

			"/*IF skey.schGoodsId!=null*/ " +
				"AND ko.kya_kaiin_no IN ( " +
					"SELECT distinct sal.sal_kaiin_no " +
					"FROM sales sal " +

					"INNER JOIN sales_details sd " +
					"ON sd.company_cd = /*skey.schCompanyCd*/ " +
					"AND sal.company_cd = sd.company_cd " +
					"AND sal.office_cd = sd.office_cd " +
					"AND sal.sal_term_id = sd.sad_term_id " +
					"AND sal.sales_no = sd.sales_no " +

					"WHERE sal.company_cd = /*skey.schCompanyCd*/ " +
					"AND sal.sal_kaiin_no IS NOT null " +
					"AND sd.sad_goods_id = /*skey.schGoodsId*/ " +
					"/*IF skey.schSalesTermSta != null*/AND to_char( sal.sal_sales_date, 'yyyy/MM/dd' ) >= /*skey.schSalesTermSta*//*END*/ " +
					"/*IF skey.schSalesTermEnd != null*/AND to_char( sal.sal_sales_date, 'yyyy/MM/dd' ) <= /*skey.schSalesTermEnd*//*END*/ " +
				") " +
			"/*END*/ " +

			"/*IF skey.schKyaLastPurchaseDateFrom!=null || skey.schKyaLastPurchaseDateTo!=null*/ " +
				"AND ko.kya_kaiin_no IN ( " +
					"SELECT sal.sal_kaiin_no " +
					"FROM sales sal " +
					"WHERE sal.company_cd = /*skey.schCompanyCd*/ " +
					"AND sal.sal_kaiin_no IS NOT null " +
					"GROUP BY sal.sal_kaiin_no " +
					"HAVING " +
					"/*IF skey.schKyaLastPurchaseDateFrom != null*/to_char( max( sal.sal_sales_date ), 'yyyy/MM/dd') >= /*skey.schKyaLastPurchaseDateFrom*//*END*/ " +
					"/*IF skey.schKyaLastPurchaseDateFrom != null && skey.schKyaLastPurchaseDateTo != null*/AND/*END*/ " +
					"/*IF skey.schKyaLastPurchaseDateTo != null*/to_char( max( sal.sal_sales_date ), 'yyyy/MM/dd') <= /*skey.schKyaLastPurchaseDateTo*//*END*/ " +
				") " +
			"/*END*/ " +

			"/*IF skey.schOfficeCd!=null || skey.schSalesTantouCd!=null*/ " +
				"AND ko.kya_kaiin_no IN ( " +
					"SELECT DISTINCT a_tbl.sal_kaiin_no \n" +
					"FROM sales a_tbl \n" +
					"WHERE a_tbl.company_cd = /*skey.schCompanyCd*/ \n" +
					"AND a_tbl.sal_kaiin_no IS NOT null \n" +
					"/*IF skey.schOfficeCd!=null*/ AND a_tbl.office_cd = CAST(/*skey.schOfficeCd*/ as integer) /*END*/" +
					"/*IF skey.schSalesTantouCd!=null*/ AND a_tbl.sal_ha_user_id = /*skey.schSalesTantouCd*/ /*END*/" +
					"/*IF skey.schSalesTermSta!=null*/ AND to_char(a_tbl.sal_sales_date, 'yyyy/MM/dd') >= /*skey.schSalesTermSta*/ /*END*/" +
					"/*IF skey.schSalesTermEnd!=null*/ AND to_char(a_tbl.sal_sales_date, 'yyyy/MM/dd') <= /*skey.schSalesTermEnd*/ /*END*/" +
				") " +
			"/*END*/ " +

			"/*IF skey.schKyaDouki!=null*/AND (ko.kya_douki = /*skey.schKyaDouki*/'0')/*END*/ " +
			"/*IF skey.schCourseTicketsFlg*/ " +
				// コースチケット保持 絞込み検索開始
				// コースチケット所持顧客（複数/単数 - 有効期限内または無期限)の絞込
				"AND ko.kya_kaiin_no IN ( " +
					"SELECT course_tbl.kaiin_no " +
					"FROM ( " +
						"SELECT  sal.company_cd  ,sal.office_cd  ,sal.term_id ,sal.sales_course_tickets_no ,sal.kaiin_no " +
							",sal.limit_date ,sal.total_round ,sal_detail.used_cnt , " +
							"CASE WHEN sal.total_round - sal_detail.used_cnt >= 0  THEN " +
								"sal.total_round - sal_detail.used_cnt  ELSE 0 " +
							"END AS rest_cnt " +
						"FROM  ( " +
							"SELECT  company_cd ,office_cd ,term_id ,sales_course_tickets_no ,kaiin_no ,limit_date ,total_round " +
							"FROM  sales_course_tickets " +
							"WHERE company_cd = /*skey.schCompanyCd*/ AND delete_flag = 'false' AND kaiin_no IS NOT NULL " +
							"AND ( to_char( limit_date , 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd') OR limit_date IS NULL ) " +
						") sal " +
						"LEFT JOIN  ( " +
							"SELECT company_cd, office_cd, term_id, sales_course_tickets_no, " +
								"COUNT (CASE WHEN used_kbn = '1' THEN 1 ELSE NULL END) AS used_cnt " +
							"FROM sales_course_tickets_details " +
							"GROUP BY company_cd, office_cd, term_id, sales_course_tickets_no " +
						") sal_detail " +
						"ON sal.company_cd = sal_detail.company_cd AND sal.office_cd  = sal_detail.office_cd " +
						"AND sal.term_id = sal_detail.term_id AND sal.sales_course_tickets_no = sal_detail.sales_course_tickets_no " +
						"GROUP BY  sal.company_cd  ,sal.office_cd  ,sal.term_id ,sal.sales_course_tickets_no ,sal.kaiin_no " +
						",sal.limit_date ,sal.total_round ,used_cnt ) course_tbl " +
					"WHERE course_tbl.rest_cnt > 0 " +
					"GROUP BY  course_tbl.company_cd ,course_tbl.kaiin_no " +
					"/*IF skey.schCourseTicketsMultiFlg==false*/ HAVING count(course_tbl.kaiin_no) = 1 /*END*/ " +
				") " +
				// コースチケット期間・枚数の絞込
				"AND ko.kya_kaiin_no IN ( " +
					"SELECT " +
						"course_tbl.kaiin_no " +
					"FROM ( " +
						"SELECT " +
							"sal.company_cd " +
							",sal.office_cd " +
							",sal.term_id " +
							",sal.sales_course_tickets_no " +
							",sal.kaiin_no " +
							",sal.limit_date " +
							",sal.total_round " +
							",sal_detail.used_cnt " +
							",CASE WHEN sal.total_round - sal_detail.used_cnt >= 0 " +
								"THEN sal.total_round - sal_detail.used_cnt " +
								"ELSE 0 " +
							"END AS rest_cnt " +
						"FROM ( " +
							"SELECT " +
								"company_cd " +
								",office_cd " +
								",term_id " +
								",sales_course_tickets_no " +
								",kaiin_no " +
								",limit_date " +
								",total_round " +
							"FROM sales_course_tickets " +
							"WHERE company_cd  = /*skey.schCompanyCd*/ " +
							"AND delete_flag = 'false' " +
							"AND kaiin_no IS NOT NULL " +
							"AND ( to_char( limit_date , 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd') OR limit_date IS NULL ) " +
							// 有効期限設定時(有効期限設定チケット、有効期限内、指定期間 で検索)
							"/*IF skey.schCourseTicketsLimit != null*/ " +
								"AND limit_date IS NOT NULL " +
								"AND to_char( limit_date , 'yyyymmdd') <= " +
								"/*IF skey.schCourseTicketsLimit==1 */ to_char( current_timestamp + '1 months' , 'yyyymmdd' ) /*END*/ " +
								"/*IF skey.schCourseTicketsLimit==2 */ to_char( current_timestamp + '2 months' , 'yyyymmdd' ) /*END*/ " +
								"/*IF skey.schCourseTicketsLimit==3 */ to_char( current_timestamp + '3 months' , 'yyyymmdd' ) /*END*/ " +
								"/*IF skey.schCourseTicketsLimit==4 */ to_char( current_timestamp + '3 days' , 'yyyymmdd' ) /*END*/ " +
								"/*IF skey.schCourseTicketsLimit==5 */ to_char( current_timestamp + '7 days' , 'yyyymmdd' ) /*END*/ " +
								"/*IF skey.schCourseTicketsLimit==6 */ to_char( current_timestamp + '14 days' , 'yyyymmdd') /*END*/ " +
								"/*IF skey.schCourseTicketsLimit==7 */ to_char( current_timestamp + '21 days' , 'yyyymmdd' ) /*END*/ " +
							"/*END*/ " +
						") sal " +

						"LEFT JOIN ( " +
							// 販売コースチケット詳細よりチケット枚数の使用数を取得
							"SELECT " +
								"company_cd, " +
								"office_cd, " +
								"term_id, " +
								"sales_course_tickets_no, " +
								"COUNT (CASE WHEN used_kbn = '1' THEN 1 ELSE NULL END) AS used_cnt " +
							"FROM sales_course_tickets_details " +
							"GROUP BY company_cd, office_cd, term_id, sales_course_tickets_no " +
						") sal_detail " +
						"ON sal.company_cd = sal_detail.company_cd " +
						"AND sal.office_cd  = sal_detail.office_cd " +
						"AND sal.term_id = sal_detail.term_id " +
						"AND sal.sales_course_tickets_no = sal_detail.sales_course_tickets_no " +
						"GROUP BY sal.company_cd, sal.office_cd, sal.term_id, sal.sales_course_tickets_no, sal.kaiin_no, " +
							"sal.limit_date, sal.total_round, used_cnt " +
					") course_tbl " +
					"WHERE course_tbl.rest_cnt <> 0 " +
					"/*IF skey.schCourseTicketsRemnantCount != null*/ " +
					"AND ( course_tbl.rest_cnt <= /*skey.schCourseTicketsRemnantCount*/'100') " +
					"/*END*/ " +
					"GROUP BY course_tbl.kaiin_no " +
				") " +
				// コースチケット絞込検索 終了
				"/*END*/ " +

				"/*IF skey.schChargeTicketsFlg*/ " +
					// チャージチケット
					// チャージチケット所持顧客（複数/単数 ・ 有効期限切れとなっていない)の絞込
					"AND ko.kya_kaiin_no IN ( " +
						"SELECT kaiin_no FROM sales_charge_tickets " +
						"WHERE company_cd = /*skey.schCompanyCd*/ AND delete_flag = 'false' AND kaiin_no IS NOT NULL " +
						"AND limit_date IS NOT NULL " +
						"AND to_char( limit_date , 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd') " +
						"AND ( total_available_price - total_used_price > 0 ) " +
						"GROUP BY company_cd , kaiin_no " +
						"/*IF skey.schChargeTicketsMultiFlg==false*/ HAVING count(kaiin_no) = 1/*END*/ " +
					") " +
					// チャージチケット保持 期限絞込み検索開始
					"AND ko.kya_kaiin_no IN ( " +
						"SELECT " +
							"kaiin_no " +
						"FROM sales_charge_tickets " +
						"WHERE company_cd = /*skey.schCompanyCd*/ " +
						"AND delete_flag = 'false' " +
						"AND kaiin_no IS NOT NULL " +
						"AND total_available_price - total_used_price > 0 " +
						// 有効期限設定時(有効期限設定、期限切れでない、検索日時から指定期間 で検索)
						"/*IF skey.schChargeTicketsLimit != null*/ " +
							"AND limit_date IS NOT NULL " +
							"AND to_char( limit_date , 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd') " +
							"AND to_char( limit_date , 'yyyymmdd') <= " +
							"/*IF skey.schChargeTicketsLimit==1 */ to_char( current_timestamp + '1 months' , 'yyyymmdd' ) /*END*/ " +
							"/*IF skey.schChargeTicketsLimit==2 */ to_char( current_timestamp + '2 months' , 'yyyymmdd' ) /*END*/ " +
							"/*IF skey.schChargeTicketsLimit==3 */ to_char( current_timestamp + '3 months' , 'yyyymmdd' ) /*END*/ " +
							"/*IF skey.schChargeTicketsLimit==4 */ to_char( current_timestamp + '3 days' , 'yyyymmdd' ) /*END*/ " +
							"/*IF skey.schChargeTicketsLimit==5 */ to_char( current_timestamp + '7 days' , 'yyyymmdd' ) /*END*/ " +
							"/*IF skey.schChargeTicketsLimit==6 */ to_char( current_timestamp + '14 days' , 'yyyymmdd' ) /*END*/ " +
							"/*IF skey.schChargeTicketsLimit==7 */ to_char( current_timestamp + '21 days' , 'yyyymmdd' ) /*END*/ " +
						"/*END*/ " +
						"GROUP BY kaiin_no " +
					") " +
					// チャージチケット絞込検索 終了
				"/*END*/ " +

			//顧客詳細検索追加条件 END
			"/*END*/ ";

	public static final String SEL_PAGE_BY_SCH_KEY_ORDER_BY =
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/ORDER BY ko.reg_date ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_DESC*/ORDER BY ko.reg_date DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY ko.kya_name ASC, ko.reg_date DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY ko.kya_name DESC, ko.reg_date DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_ASC*/ORDER BY ko.kya_mail_address ASC, ko.reg_date DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_DESC*/ORDER BY ko.kya_mail_address DESC, ko.reg_date DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_ADDRESS_ASC*/ORDER BY ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3, ko.kya_name, ko.kokyaku_cd/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_ADDRESS_DESC*/ORDER BY ko.kya_add_cd DESC, ko.kya_address1 DESC, ko.kya_address2 DESC, ko.kya_address3 DESC, ko.kya_name DESC, ko.kokyaku_cd DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USERNAME_ASC*/ORDER BY ko.kya_tantou_cd ASC, ko.reg_date ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USERNAME_DESC*/ORDER BY ko.kya_tantou_cd DESC, ko.reg_date DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_KAIIN_NO_ASC*/ORDER BY ko.kya_public_kaiin_no ASC, kya_public_kaiin_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_KAIIN_NO_DESC*/ORDER BY ko.kya_public_kaiin_no DESC, kya_public_kaiin_no DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_LIVE_MEMBERS_ASC*/ORDER BY is_live_members ASC, kya_public_kaiin_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_LIVE_MEMBERS_DESC*/ORDER BY is_live_members DESC, kya_public_kaiin_no DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TOTAL_SALES_ASC*/ORDER BY total_flag ASC, total ASC, kya_public_kaiin_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TOTAL_SALES_DESC*/ORDER BY total_flag DESC, total DESC, kya_public_kaiin_no DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_VISIT_COUNT_ASC*/ORDER BY kvi_visit_count_flag ASC, kvi_visit_count ASC, kya_public_kaiin_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_VISIT_COUNT_DESC*/ORDER BY kvi_visit_count_flag DESC, kvi_visit_count DESC, kya_public_kaiin_no DESC/*END*/ " +

			 //会員ランク順（nullは常に最後に表示）
			"/*IF skey.memberRankEnableFlg*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MEMBER_RANK_NUMBER_ASC*/ORDER BY coalesce(mr.member_rank_number, " + HmConst.MEMBER_RANK_UNSET_CODE + ") ASC, ko.kya_furigana ASC, ko.reg_date DESC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MEMBER_RANK_NUMBER_DESC*/ORDER BY coalesce(mr.member_rank_number, -1) DESC, ko.kya_furigana ASC, ko.reg_date DESC/*END*/ " +
			"/*END*/ ";

	/**
	 * 検索キー項目によるデータ件数取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +

			SEL_PAGE_BY_SCH_KEY_FROM_WHERE
		)
	@Arguments( {"skey", "kokyakuCdList"})
	public int selCntBySchKey(KokyakuSKey skey, List<Integer> kokyakuCdList);

	/**
	 * 会員番号リストから顧客データを取得する
	 * @param companyCd
	 * @param kyaKaiinNoList
	 * @return
	 */
	@Sql(
			"SELECT * FROM kokyaku ko " +
					"WHERE ko.company_cd = /*companyCd*/ " +
					"/*IF kyaKaiinNoList != null && kyaKaiinNoList.size() > 0*/ " +
					"AND ko.kya_kaiin_no IN /*kyaKaiinNoList*/('a')" +
					"--ELSE " +
					"AND ko.kya_kaiin_no IN ('')" +
					"/*END*/ "
		)
	@Arguments( {"companyCd", "kyaKaiinNoList"})
	public List<KokyakuDto> selectBySalKaiinNoList(Integer companyCd, List<String> kyaKaiinNoList);

	/**
	 * 上記、selCntBySchKeyに顧客グループ項目での検索条件を追加
	 * @param skey
	 * @param kokyakuCdList
	 * @param kokyakuGrpItemSql
	 * @param noticeKokyakuGroupItemDto
	 * @return
	 */
	@Sql(
            "SELECT " +
            "	count(1) " +

            KOKYAKU_LIST_SQL
        )
	@Arguments( {"skey", "kokyakuCdList", "kokyakuGrpItemSql", "noticeKokyakuGroupItemDto"})
	public int selCntBySchKeyAndKokyakuGrpItem(KokyakuSKey skey, List<Integer> kokyakuCdList,
			String kokyakuGrpItemSql, KokyakuGroupItemDto noticeKokyakuGroupItemDto);

	/**
	 * 検索キー項目によるページデータ検索
	 * @param  int dispCntを0とした場合はリミットがかかりません。
	 * 			String sortTypeをnullとした場合はソートがかかりません。
	 * @author T.Anzawa
	 * @return
	 */
	@Sql(
			"SELECT " +
				"distinct ko.kya_mail_address, " +

				//会員ランク
            "	/*IF skey.memberRankEnableFlg*/ " +
            		"mr.member_rank_name, " +
            		"coalesce(mr.member_rank_number, -1), " +
            		"coalesce(mr.member_rank_number, " + HmConst.MEMBER_RANK_UNSET_CODE + "), " +
            "	/*END*/ " +

				"GET_ADDRESS(ko.kya_kinmu_saki_add_cd, ko.kya_kinmu_saki_add1, ko.kya_kinmu_saki_add2, ko.kya_kinmu_saki_add3) AS kyaKinmuSakiAddDsp, " +
				"ko.kya_kinmu_saki_tel1 AS kyaKinmuSakiTelDsp, " +
				"ko.kya_kinmu_saki_post1 AS kyaKinmuSakiPostDsp, " +
				"ko.kya_post_no1 AS kyaPostNo, " +
				"ko.kya_tel1 AS kyaTelDsp, " +
				"CASE WHEN ko.kya_tel1 IS NULL AND ko.kya_tel2 IS NULL AND ko.kya_tel3 IS NULL THEN FALSE ELSE TRUE END AS kyaTelDspFlg, " +
				"ko.kya_m_tel1 AS kyaMTelDsp, " +
				"coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || 	GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) AS kyaAddressDsp, " +
				"/*IF skey.cutAddressSize>0*/ " +
				"CASE WHEN /*skey.cutAddressSize*/20 < CHAR_LENGTH(GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3)) THEN " +
					"coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || " +
					"SUBSTR(GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3),1,/*skey.cutAddressSize*/35) || '...' " +
				"ELSE " +
					"coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || " +
					"GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) " +
				"END AS kyaCutAddressDsp, " +
				"CASE WHEN /*skey.cutAddressSize*/20 < CHAR_LENGTH(GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3)) THEN " +
					"SUBSTR(GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3),1,/*skey.cutAddressSize*/35) || '...' " +
				"ELSE  " +
					"GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) " +
				"END AS kyaCutAddressDsp2, " +
				"/*END*/  " +
				"CASE WHEN ko.kya_add_cd IS NULL AND ko.kya_address1 IS NULL AND  ko.kya_address2 IS NULL AND ko.kya_address3 IS NULL THEN FALSE ELSE TRUE END AS kyaAddressDspFlg, " +
				"/*IF skey.cutMeilSize>0*/CASE WHEN /*skey.cutMeilSize*/15 < CHAR_LENGTH( ko.kya_mail_address ) THEN SUBSTR( ko.kya_mail_address,1,/*skey.cutMeilSize*/25) || '...' ELSE ko.kya_mail_address END AS kyaCutMailAddressDsp,/*END*/ " +
				"/*IF skey.cutNameSize>0*/CASE WHEN /*skey.cutNameSize*/10 < CHAR_LENGTH( ko.kya_Name ) THEN SUBSTR( ko.kya_Name,1,/*skey.cutNameSize*/10) || '...' ELSE ko.kya_Name END AS kyaCutNameDsp,/*END*/ " +
				"/*IF skey.cutHuNameSize>0*/CASE WHEN /*skey.cutHuNameSize*/10 < CHAR_LENGTH( hu.ha_user_name ) THEN SUBSTR( hu.ha_user_name,1,/*skey.cutHuNameSize*/10) || '...' ELSE hu.ha_user_name END AS kyaCutHaUserNameDsp,/*END*/ " +
				"CASE WHEN ko.kya_name = 'null　null' THEN '' ELSE ko.kya_name END AS kyaNameDsp, " +
				"CASE WHEN ko.kya_kbn = '1' THEN true ELSE false END AS kojinFlg, " +
				"GET_ITEM_NAME(/* HmConst.HCD_TARGET_KBN*/'0000000009', ko.mak_kbn )  AS makKbnDsp, " +
				"ko.*, " +
				"ko.kya_name as kya_name_grp, " +
				"CASE WHEN ko.kya_pass is not null THEN 0 ELSE 1 END as is_live_members, " +
				"chm.item_name as kya_douki_disp, " +
				"kvi.kvi_visit_count as kvi_visit_count, " +
				"CASE WHEN kvi.kvi_visit_count is null THEN 0 ELSE 1 END as kvi_visit_count_flag, " +
				"sal.total as total, " +
				"CASE WHEN sal.total is null THEN 0 ELSE 1 END as total_flag " +

			SEL_PAGE_BY_SCH_KEY_FROM_WHERE +

			SEL_PAGE_BY_SCH_KEY_ORDER_BY +

			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "
		)
	@Arguments( { "skey", "sortType", "dispCntFrom", "dispCnt", "kokyakuCdList" })
	public List<KokyakuDto> selPageBySchKey(KokyakuSKey skey, String sortType, int dispCntFrom, int dispCnt, List<Integer> kokyakuCdList);


	/**
	 * 顧客管理 一覧、エクスポート
	 */
	public static final String KOKYAKU_LIST_SQL =
            "FROM " +
            "	kokyaku ko " +
            " " +
            //	--初回来店動機グループ
            "	/*IF skey.schKyaDoukiGroup!=null*/ " +
            "    inner join raiten_doki_group_mapping dokigm " +
            "    on (ko.company_cd = dokigm.company_cd and dokigm.hanyou_cd = '0000000001' " +
            "    and ko.kya_douki = dokigm.item_cd and raiten_doki_group_cd = CAST(/*skey.schKyaDoukiGroup*/ as integer)) " +
            "	/*END*/ " +
            " " +
            //	--他社レセコン連携
            "	LEFT OUTER JOIN kokyaku_rezept ON ko.company_cd = kokyaku_rezept.company_cd AND ko.kokyaku_cd = kokyaku_rezept.kokyaku_cd " +

            "	LEFT OUTER JOIN hansoku_user hu ON ko.company_cd = hu.company_cd AND ko.kya_tantou_cd = hu.ha_user_id " +
            "	LEFT OUTER JOIN c_hanyou_mast chm ON chm.company_cd = ko.company_cd AND chm.hanyou_cd = '0000000001' AND chm.item_cd = ko.kya_douki " +
            "	LEFT OUTER JOIN ( " +
            "		SELECT company_cd, kvi_kaiin_no, sum(kvi_visit_count) kvi_visit_count " +
            "		FROM kokyaku_visit_info " +
            "		WHERE company_cd = /*skey.schCompanyCd*/ " +
            "		GROUP BY company_cd, kvi_kaiin_no " +
            "	) kvi ON kvi.company_cd = ko.company_cd AND kvi.kvi_kaiin_no = ko.kya_kaiin_no " +
            //累計売上高 重いから削除
            //"	LEFT OUTER JOIN ( " +
            //"		SELECT company_cd, sal_kaiin_no, sum(sal_sale_proceeds) total " +
            //"		FROM sales " +
            //"		WHERE company_cd = /*skey.schCompanyCd*/ " +
            //"		GROUP BY company_cd, sal_kaiin_no " +
            //"	) sal ON sal.company_cd = ko.company_cd AND sal.sal_kaiin_no = ko.kya_kaiin_no " +
            " " +
            //--顧客グループ項目の日付通知。値が登録されている顧客のみ
            "	/*IF noticeKokyakuGroupItemDto != null*/ " +
            "	inner join kokyaku_group_kokyaku_info kgki on (kgki.company_cd = /*noticeKokyakuGroupItemDto.companyCd*/ " +
            "		and kgki.kokyaku_group_code = /*noticeKokyakuGroupItemDto.kokyakuGroupCode*/ and kgki.kgi_item_cd = /*noticeKokyakuGroupItemDto.kgiItemCd*/ and kgki.item_value is not null " +
            "		and ko.company_cd = kgki.company_cd and ko.kokyaku_cd = kgki.kokyaku_cd) " +
            "	/*END*/ " +
            " " +
            "	/*IF skey.schKyaGrpCd != null*/ " +
            "	JOIN ( " +
            "			SELECT " +
            "				kokyaku_cd " +
            "			FROM " +
            "				kokyaku_kanri_group_link " +
            "			WHERE " +
            "				kokyaku_group_code = /*skey.schKyaGrpCd*/ " +
            "		) kyagrp ON ko.kokyaku_cd = kyagrp.kokyaku_cd " +
            "	/*END*/ " +
            "	/*IF skey.schKyaGrpCdMultiple != null*/ " +
            "	JOIN ( " +
            // 2018/6/5 変更（顧客数の重複防止）
            // "			SELECT " +
            "			SELECT distinct " +
            "				kokyaku_cd " +
            "			FROM " +
            "				kokyaku_kanri_group_link " +
            "			WHERE " +
            "				kokyaku_group_code in /*skey.schKyaGrpCdMultiple*/(1) " +
            "		) kyagrp ON ko.kokyaku_cd = kyagrp.kokyaku_cd " +
            "	/*END*/ " +
            "	/*IF skey.mgNoSearchKey != null*/ " +
            "	JOIN ( " +
            "		(select * from " +
            "		( " +
            "    		select kokyaku_cd from mg_individual where mg_no = /*skey.mgNoSearchKey*/ " +
            "    		union " +
            "    		select kokyaku_cd from mg_reader_byform where mg_no = /*skey.mgNoSearchKey*/ " +
            "		) as t1 " +
            "		except select kokyaku_cd from mail_rejection_kokyaku where mg_no = /*skey.mgNoSearchKey*/) " +
            "		) mrb ON ko.kokyaku_cd = mrb.kokyaku_cd " +
            "	/*END*/ " +
            "	/*IF skey.schKokyakuOfficeCd != null*/ " +
            "	INNER JOIN ( " +
            "		SELECT * FROM kokyaku_office_mapping " +
            "		WHERE company_cd = /*skey.schCompanyCd*/ " +
            "		AND office_cd = /*skey.schKokyakuOfficeCd*/ ) kom " +
            "	ON ko.company_cd = kom.company_cd " +
            "	AND ko.kokyaku_cd = kom.kokyaku_cd " +
            "	/*END*/ " +
            "	/*IF skey.schKokyakuOfficeCd == null && skey.limitedDisplayKokyaku1 == true*/" + // 限定検索の条件：所属店舗が指定されておらず限定検索設定が有効の場合、顧客検索の対象をログインユーザーの所属店舗内に限定する
            "	INNER JOIN" +
                    " (" +
                     " SELECT DISTINCT" +
                            " kom.company_cd" +
                           ", kom.kokyaku_cd" +
                       " FROM kokyaku_office_mapping kom" +
                      " INNER JOIN tenpo_group_mapping tgm" +
                         " ON kom.company_cd = tgm.company_cd" +
                        " AND kom.office_cd = tgm.office_cd" +
                      " INNER JOIN hansoku_user usr" +
                         " ON tgm.company_cd = usr.company_cd" +
                        " AND tgm.tenpo_group_no = usr.tenpo_group_no" +
                      " WHERE usr.company_cd = /*skey.schCompanyCd*/" +
                        " AND usr.ha_user_id = /*skey.hansokuUserId*/" +
                    " ) ldk" +
                 " ON ko.company_cd = ldk.company_cd " +
                " AND ko.kokyaku_cd = ldk.kokyaku_cd " +
            "	/*END*/ " +

            	//会員ランク
            "	/*IF skey.memberRankEnableFlg*/ " +
            		"left outer join kokyaku_member_rank kmr on (kmr.company_cd = ko.company_cd and kmr.kokyaku_cd = ko.kokyaku_cd and kmr.delete_flag != true) " +
            		"left outer join member_rank mr on (mr.company_cd = kmr.company_cd and mr.member_rank_cd = kmr.member_rank_cd) " +
            "	/*END*/ " +

            //顧客グループ
            "LEFT JOIN ( " +
            	"SELECT " +
            		"array_to_string(array_agg(kokyaku_group_code),':') AS kokyaku_group_code, " +
            		"kokyaku_cd AS kkgl_kokyaku_cd " +
            	"FROM kokyaku_kanri_group_link " +
            	"GROUP BY kokyaku_cd " +
            ") kkgl "+
            "ON " +
            "	ko.kokyaku_cd = kkgl.kkgl_kokyaku_cd  " +

            //WHERE句
            "/*BEGIN*/ " +
            "WHERE " +
            "/*IF skey.schCompanyCd!=null*/(ko.company_cd = /*skey.schCompanyCd*/1)/*END*/ " +
            "/*IF skey.schKyaName!=null*/AND ((replace(replace( " +
            "translate(lower(ko.kya_name), 'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', 'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz') " +
            ", '　', ''), ' ', '') LIKE '%' || /*skey.schKyaName*/'顧客' || '%') " +
            "or (replace(replace(lower(ko.kya_furigana), '　', ''), ' ', '') LIKE '%' || /*skey.schKyaName*/'aaa' || '%'))/*END*/ " +
            "/*IF skey.schKyaAddCd!=null*/AND (ko.kya_add_cd = /*skey.schKyaAddCd*/'1')/*END*/ " +
            "/*IF skey.schKyaAddCdMultiple!=null*/AND (ko.kya_add_cd in /*skey.schKyaAddCdMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaAddress!=null*/AND (GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) LIKE '%' || /*skey.schKyaAddress*/'西' || '%' )/*END*/ " +
            "/*IF skey.schKyaAddress1!=null*/AND (ko.kya_address1 LIKE '%' || /*skey.schKyaAddress1*/'西' || '%')/*END*/ " +
            "/*IF skey.schKyaAddress2!=null*/AND (ko.kya_address2 LIKE '%' || /*skey.schKyaAddress2*/'西' || '%')/*END*/ " +
            "/*IF skey.schKyaMailAddress!=null*/AND (ko.kya_mail_address LIKE '%' || /*skey.schKyaMailAddress*/'@' || '%')/*END*/ " +
            "/*IF skey.maddNullExceptFlg==true*/AND (ko.kya_mail_address IS NOT NULL and ko.kya_mail_address != '')/*END*/ " +
            "/*IF skey.schKyaKbn!=null*/AND (ko.kya_kbn = /*skey.schKyaKbn*/'1')/*END*/ " +
            "/*IF skey.schKyaKbnMultiple!=null*/AND (ko.kya_kbn in /*skey.schKyaKbnMultiple*/(1))/*END*/ " +
            "/*IF skey.schMakKbn!=null*/AND (ko.mak_kbn = /*skey.schMakKbn*/'1')/*END*/ " +
            "/*IF skey.schMakKbnMultiple!=null*/AND (ko.mak_kbn in /*skey.schMakKbnMultiple*/(1))/*END*/ " +

            //会員ランク名
            "/*IF skey.memberRankCd !=null*/AND (kmr.member_rank_cd = /*skey.memberRankCd*/)/*END*/ " +
            //会員ランク 未設定
            "/*IF skey.memberRankUnsetFlg*/AND (kmr.member_rank_cd is null)/*END*/ " +

            //会員ランク 期限切れ間近のお知らせ
            "/*IF skey.memberRankNoticeFlg*/ " +
				"and mr.member_rank_limit_flg = true " +
				"and mr.member_rank_notice_day is not null " +
				"and kmr.rank_limit_end_date is not null " +
				"and to_char(cast(kmr.rank_limit_end_date as date)-mr.member_rank_notice_day, 'yyyymmdd') <= to_char(current_timestamp, 'yyyymmdd') " +
            "/*END*/ " +


            //日後に期限切れ
            "/*IF skey.memberRankLimitOverDay != null*/ " +
				"and mr.member_rank_limit_flg = true " +
				"and kmr.rank_limit_end_date is not null " +
				"and to_char(cast(kmr.rank_limit_end_date as date)-/*skey.memberRankLimitOverDay*/, 'yyyymmdd') <= to_char(current_timestamp, 'yyyymmdd') " +
            "/*END*/ " +

            " " +
            //--性別
            "/*IF skey.schKyaSex!=null && skey.schKyaSex!=\"0\"*/AND (ko.kya_sex = /*skey.schKyaSex*/'1')/*END*/ " +
            "/*IF skey.schKyaSex!=null && skey.schKyaSex==\"0\"*/AND (ko.kya_sex IS NULL OR ko.kya_sex = '') AND (ko.kya_kbn = '1')/*END*/ " +
            " " +
            "/*IF skey.schKyaSexMultiple!=null*/AND (ko.kya_sex in /*skey.schKyaSexMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaSyokugyoCd!=null*/AND (ko.kya_syokugyo_cd = /*skey.schKyaSyokugyoCd*/'1')/*END*/ " +
            "/*IF skey.schKyaSyokugyoCdMultiple!=null*/AND (ko.kya_syokugyo_cd in /*skey.schKyaSyokugyoCdMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaNendai!=null*/AND (ko.kya_nendai = /*skey.schKyaNendai*/'1')/*END*/ " +
            "/*IF skey.schKyaNendaiMultiple!=null*/AND (ko.kya_nendai in /*skey.schKyaNendaiMultiple*/(1))/*END*/ " +
            "/*IF skey.schMgFlg==\"true\" */AND (ko.mg_flg IS TRUE)/*END*/ " +
            "/*IF skey.schMgFlg==\"false\" */AND (ko.mg_flg IS FALSE)/*END*/ " +
            "/*IF skey.schKyaKashira!=null*/AND (SUBSTR(ltrim(replace(replace(ko.kya_furigana,'　',''),'（','')),1,1) ~ /*skey.schKyaKashira*/'[カキクケコ]')/*END*/ " +
            "/*IF skey.schKyaTantouCd!=null*/AND (ko.kya_tantou_cd = /*skey.schKyaTantouCd*/'1')/*END*/ " +
            "/*IF skey.schOutKokyakuCd>0*/AND (ko.kokyaku_cd <> /*skey.schOutKokyakuCd*/'1')/*END*/ " +
            "/*IF skey.schKirSearchKey!=null*/AND (ko.kir_search_key = /*skey.schKirSearchKey*/'2009-07-30 10:19:53.518_matu')/*END*/ " +
            "/*IF skey.schEnqFlg==\"true\" */AND (ko.enq_flg IS TRUE)/*END*/ " +
            "/*IF skey.schEnqFlg==\"false\" */AND (ko.enq_flg IS FALSE)/*END*/ " +
            //--顧客詳細検索追加条件 START
            "/*IF skey.schKyaTel1!=null*/AND ( replace(ko.kya_tel1, '-', '') like /*skey.schKyaTel1*/ || '%' or replace(ko.kya_m_tel1, '-', '') like /*skey.schKyaTel1*/ || '%')/*END*/ " +
            "/*IF skey.schKyaFax1!=null*/AND ( replace(ko.kya_fax1, '-', '') like /*skey.schKyaFax1*/ || '%' )/*END*/ " +
            "/*IF skey.schKyaBirthday!=null*/AND (ko.kya_birthday = /*skey.schKyaBirthday*/'1')/*END*/ " +
            " " +
            "/*IF skey.schKyaPostNo1!=null*/AND ( ko.kya_Post_No1 = /*skey.schKyaPostNo1*/'065' )/*END*/ " +
            "/*IF skey.schKyaPostNo2!=null*/AND ( ko.kya_Post_No2 = /*skey.schKyaPostNo2*/'0018' )/*END*/ " +
            "/*IF skey.schKyaKaiinNo!=null */AND (ko.kya_public_kaiin_no LIKE /*skey.schKyaKaiinNo*/'1' || '%')/*END*/ " +
            "/*IF skey.schKaiinFlg==true */AND (ko.kya_kaiin_no is not null)/*END*/ " +
            "/*IF skey.schKyaBType!=null*/AND (ko.kya_b_type = /*skey.schKyaBType*/'1')/*END*/ " +
            "/*IF skey.schKyaGyosyuCd!=null*/AND (ko.kya_gyosyu_cd = /*skey.schKyaGyosyuCd*/'1')/*END*/ " +
            "/*IF kokyakuCdList != null*/ AND ko.kokyaku_cd IN /*kokyakuCdList*/(1)/*END*/ " +
            "/*IF skey.unKnownMailAdd*/AND (ko.kya_mail_send_error_count >= 3 AND ko.mg_flg = false AND ko.enq_flg = false)/*END*/ " +
            "/*IF kokyakuGrpItemSql != null*/ AND exists (select kokyaku_cd from kokyaku_group_kokyaku_info where kokyaku_group_kokyaku_info.kokyaku_cd = ko.kokyaku_cd and /*$kokyakuGrpItemSql*/)/*END*/ " +
            " " +
            "/*IF skey.schBirthdayMM != null*/AND cast( to_char( ko.kya_birthday, 'MM' ) as integer ) = CAST(/*skey.schBirthdayMM*/ as integer)/*END*/ " +

			"/*IF skey.patientRegistrationCardNumber!=null*/ AND (ko.patient_registration_card_number LIKE /*skey.patientRegistrationCardNumber*/ || '%') /*END*/ " +

            //-- 売上に関する絞込み
            //"/*IF skey.newVisiterFlg*/ " +
            //"AND ko.kya_kaiin_no IN ( " +
            //	"SELECT sal_kaiin_no "
            //	"FROM sales " +
            //	"WHERE company_cd = /*skey.schCompanyCd*/ " +
            //	"AND sal_kaiin_no IS NOT null " +
            //	"GROUP BY sal_kaiin_no " +
            //	"HAVING to_char( min(sal_sales_date), 'yyyy/MM/dd' ) >= /*skey.schSalesTermSta*/ " +
            //	"AND to_char( min(sal_sales_date), 'yyyy/MM/dd' ) <= /*skey.schSalesTermEnd*/ ) " +
            //"/*END*/ " +
            //"/*IF skey.schSalesTotalSta != null*/AND total >= (/*skey.schSalesTotalSta*/ * 10000) /*END*/ " +
            //"/*IF skey.schSalesTotalEnd != null*/AND total <= (/*skey.schSalesTotalEnd*/ * 10000)/*END*/ " +
            //" " +
            //"/*IF skey.schGoodsGroupId!=null*/AND ko.kya_kaiin_no IN ( SELECT distinct sal.sal_kaiin_no FROM sales sal JOIN sales_details sd ON sal.company_cd = sd.company_cd AND sal.office_cd = sd.office_cd AND sal.sal_term_id = sd.sad_term_id AND sal.sales_no = sd.sales_no WHERE sal.company_cd = /*skey.schCompanyCd*/ AND sal.sal_kaiin_no IS NOT null AND sd.sad_goods_group = /*skey.schGoodsGroupId*/ /*IF skey.schSalesTermSta != null*/AND to_char( sal.sal_sales_date, 'yyyy/MM/dd' ) >= /*skey.schSalesTermSta*//*END*/ /*IF skey.schSalesTermEnd != null*/AND to_char( sal.sal_sales_date, 'yyyy/MM/dd' ) <= /*skey.schSalesTermEnd*/ AND sal.company_cd = /*skey.schCompanyCd*/ /*END*/)/*END*/ " +
            //"/*IF skey.schGoodsId!=null*/AND ko.kya_kaiin_no IN ( SELECT distinct sal.sal_kaiin_no FROM sales sal JOIN sales_details sd ON sal.company_cd = sd.company_cd AND sal.office_cd = sd.office_cd AND sal.sal_term_id = sd.sad_term_id AND sal.sales_no = sd.sales_no WHERE sal.company_cd = /*skey.schCompanyCd*/ AND sal.sal_kaiin_no IS NOT null AND sd.sad_goods_id = /*skey.schGoodsId*/ /*IF skey.schSalesTermSta != null*/AND to_char( sal.sal_sales_date, 'yyyy/MM/dd' ) >= /*skey.schSalesTermSta*//*END*/ /*IF skey.schSalesTermEnd != null*/AND to_char( sal.sal_sales_date, 'yyyy/MM/dd' ) <= /*skey.schSalesTermEnd*/ AND sal.company_cd = /*skey.schCompanyCd*/ /*END*/)/*END*/ " +
            //" " +
            //"/*IF skey.schKyaLastPurchaseDateFrom!=null || skey.schKyaLastPurchaseDateTo!=null*/AND ko.kya_kaiin_no IN ( SELECT sal.sal_kaiin_no FROM sales sal WHERE sal.company_cd = /*skey.schCompanyCd*/ AND sal.sal_kaiin_no IS NOT null GROUP BY sal.sal_kaiin_no HAVING /*IF skey.schKyaLastPurchaseDateFrom != null*/to_char( max( sal.sal_sales_date ), 'yyyy/MM/dd') >= /*skey.schKyaLastPurchaseDateFrom*//*END*/ /*IF skey.schKyaLastPurchaseDateFrom != null && skey.schKyaLastPurchaseDateTo != null*/AND/*END*/ /*IF skey.schKyaLastPurchaseDateTo != null*/to_char( max( sal.sal_sales_date ), 'yyyy/MM/dd') <= /*skey.schKyaLastPurchaseDateTo*//*END*/ )/*END*/ " +
            //"/*IF skey.schOfficeCd!=null || skey.schSalesTantouCd!=null*/AND ko.kya_kaiin_no IN ( SELECT a_tbl.sal_kaiin_no FROM ( SELECT	sal.sales_no, sal.sal_kaiin_no,	sal.office_cd, sal.sal_ha_user_id FROM sales sal WHERE sal.company_cd = /*skey.schCompanyCd*/ AND sal.sal_kaiin_no IS NOT null /*IF skey.schSalesTermSta != null*/AND to_char( sal_sales_date, 'yyyy/MM/dd' ) >= /*skey.schSalesTermSta*//*END*/ /*IF skey.schSalesTermEnd != null*/AND to_char( sal_sales_date, 'yyyy/MM/dd' ) <= /*skey.schSalesTermEnd*//*END*/ ) a_tbl JOIN ( SELECT sal.sal_kaiin_no, max( sal.sales_no ) AS sales_no FROM	sales sal WHERE	sal.company_cd = /*skey.schCompanyCd*/ AND sal.sal_kaiin_no IS NOT null	/*IF skey.schSalesTermSta != null*/AND to_char( sal_sales_date, 'yyyy/MM/dd' ) >= /*skey.schSalesTermSta*//*END*/ /*IF skey.schSalesTermEnd != null*/AND to_char( sal_sales_date, 'yyyy/MM/dd' ) <= /*skey.schSalesTermEnd*//*END*/	GROUP BY sal.sal_kaiin_no ) b_tbl ON a_tbl.sales_no = b_tbl.sales_no WHERE /*IF skey.schOfficeCd!=null*/ a_tbl.office_cd = /*skey.schOfficeCd*/ /*END*/ /*IF skey.schOfficeCd!=null && skey.schSalesTantouCd!=null*/ AND /*END*/ /*IF skey.schSalesTantouCd!=null*/ a_tbl.sal_ha_user_id = /*skey.schSalesTantouCd*/ /*END*/ )/*END*/ " +

            //	新規客、最終来店日（売上店舗は必須。新規客は売上期間も必須、。顧客の全売上が検索対象。）
            "/*IF skey.schOfficeCd!=null || (skey.newVisiterFlg || skey.schKyaLastPurchaseDateFrom!=null || skey.schKyaLastPurchaseDateTo!=null)*/ " +
                "and ko.kya_kaiin_no in ( " +

                "select k.kya_kaiin_no from kokyaku k " +
                "inner join sales s " +
                "on (k.company_cd = s.company_cd and s.office_cd = CAST(/*skey.schOfficeCd*/ as integer) and k.kya_kaiin_no = s.sal_kaiin_no) " +

                "where " +
                "k.company_cd = /*skey.schCompanyCd*/ " +
                "and k.kya_kaiin_no is not null " +

                "group by k.kya_kaiin_no " +
                "having true " +
                "/*IF skey.newVisiterFlg*/and to_char(min(s.sal_open_date), 'yyyy/MM/dd') between /*skey.schSalesTermSta*/ and /*skey.schSalesTermEnd*//*END*/ " +
                "/*IF skey.schKyaLastPurchaseDateFrom!=null*/and to_char(max(s.sal_open_date), 'yyyy/MM/dd') >= /*skey.schKyaLastPurchaseDateFrom*//*END*/ " +
                "/*IF skey.schKyaLastPurchaseDateTo!=null*/and to_char(max(s.sal_open_date), 'yyyy/MM/dd') <= /*skey.schKyaLastPurchaseDateTo*//*END*/ " +
                ") " +
            "/*END*/" +

            //	合計金額、売上担当者、商品（売上期間、売上店舗は必須。売上期間内の売上のみ検索対象）
            "/*IF (skey.schOfficeCd!=null && skey.schSalesTermSta!=null && skey.schSalesTermEnd!=null) || (skey.schSalesTotalSta!=null || skey.schSalesTotalEnd!=null || skey.schSalesTantouCd!=null || skey.schGoodsGroupId!=null || skey.schGoodsId!=null)*/ " +
                "and ko.kya_kaiin_no in ( " +

                "select k.kya_kaiin_no from kokyaku k " +
                "inner join sales s " +
                "on (k.company_cd = s.company_cd and s.office_cd = CAST(/*skey.schOfficeCd*/ as integer) and k.kya_kaiin_no = s.sal_kaiin_no " +
                "and to_char(s.sal_open_date, 'yyyy/MM/dd') between /*skey.schSalesTermSta*/ and /*skey.schSalesTermEnd*/) " +

                "where " +
                "k.company_cd = /*skey.schCompanyCd*/ " +
                "and k.kya_kaiin_no is not null " +

                "/*IF skey.schSalesTantouCd!=null*/and s.sal_ha_user_id = /*skey.schSalesTantouCd*//*END*/ " +

                "/*IF skey.schGoodsGroupId!=null || skey.schGoodsId!=null*/ " +
                    "and exists ( " +
                    "select 1 from sales_details sd " +
                    "where " +
                    "sd.company_cd = s.company_cd " +
                    "and sd.sales_no = s.sales_no " +
                    "and sd.office_cd = s.office_cd " +
                    "and sd.sad_term_id = s.sal_term_id " +
                    "and sd.sad_amount > 0 " +
                    "/*IF skey.schGoodsGroupId!=null*/and sd.sad_goods_group = /*skey.schGoodsGroupId*//*END*/ " +
                    "/*IF skey.schGoodsId!=null*/and sd.sad_goods_id = /*skey.schGoodsId*//*END*/ " +
                    ") " +
                "/*END*/" +

                "group by k.kya_kaiin_no " +

                "/*IF skey.schSalesTotalSta!=null || skey.schSalesTotalEnd!=null*/ " +
                    "having true " +
                    "/*IF skey.schSalesTotalSta!=null*/and sum(coalesce(sal_sale_proceeds, 0)) >= (/*skey.schSalesTotalSta*/ * 10000)/*END*/ " +
                    "/*IF skey.schSalesTotalEnd!=null*/and sum(coalesce(sal_sale_proceeds, 0)) <= (/*skey.schSalesTotalEnd*/ * 10000)/*END*/ " +
                "/*END*/" +
                ") " +
            "/*END*/" +

            "/*IF skey.schMedicalDetailKbn != null*/ " +
            //-- 診療詳細区分絞込検索 開始
            "AND ko.kya_kaiin_no IN " +
            "( " +
            "	SELECT DISTINCT " +
            "		sal_kaiin_no " +
            "	FROM " +
            "		sales sal " +
            "	INNER JOIN " +
            "		reservation rsv " +
            "	ON " +
            "		sal.company_cd = rsv.company_cd " +
            "	AND " +
            "		sal.office_cd = rsv.sal_office_cd " +
            "	AND " +
            "		sal.sal_term_id = rsv.sal_term_id " +
            "	AND " +
            "		sal.sales_no = rsv.sales_no " +
            "	AND " +
            "		sal.company_cd = /*skey.schCompanyCd*/ " +
            "	WHERE " +
            "		rsv.medical_detail_kbn = /*skey.schMedicalDetailKbn*/ " +
            "	AND " +
            "		sal_kaiin_no IS NOT NULL " +
            "	/*IF skey.schSalesTermSta != null*/ " +
            "	AND " +
            "		to_char( sal.sal_open_date, 'yyyy/MM/dd' ) >= /*skey.schSalesTermSta*/ " +
            "	/*END*/ " +
            "	/*IF skey.schSalesTermEnd != null*/ " +
            "	AND " +
            "		to_char( sal.sal_open_date, 'yyyy/MM/dd' ) <= /*skey.schSalesTermEnd*/ " +
            "	/*END*/ " +
            ") " +
            //-- 診療詳細区分絞込検索 終了
            "/*END*/ " +
            "/*IF skey.schKyaDouki!=null*/AND (ko.kya_douki = /*skey.schKyaDouki*/'0')/*END*/ " +
            " " +
            "/*IF skey.schCourseTicketsFlg*/ " +
            //-- コースチケット保持 絞込み検索開始
            //-- コースチケット所持顧客（複数/単数 - 有効期限内または無期限)の絞込
            "AND ko.kya_kaiin_no IN ( SELECT course_tbl.kaiin_no FROM ( SELECT  sal.company_cd  ,sal.office_cd  ,sal.term_id ,sal.sales_course_tickets_no ,sal.kaiin_no ,sal.limit_date ,sal.total_round ,sal_detail.used_cnt ,CASE  WHEN sal.total_round - sal_detail.used_cnt >= 0  THEN sal.total_round - sal_detail.used_cnt  ELSE 0 END AS rest_cnt FROM  ( SELECT  company_cd ,office_cd ,term_id ,sales_course_tickets_no ,kaiin_no ,limit_date ,total_round FROM  sales_course_tickets WHERE company_cd = /*skey.schCompanyCd*/ AND delete_flag = 'false' AND kaiin_no IS NOT NULL AND ( to_char( limit_date , 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd') OR limit_date IS NULL ) ) sal  LEFT JOIN  ( SELECT company_cd, office_cd, term_id, sales_course_tickets_no, COUNT (CASE WHEN used_kbn = '1' THEN 1 ELSE NULL END) AS used_cnt FROM sales_course_tickets_details GROUP BY company_cd, office_cd, term_id, sales_course_tickets_no ) sal_detail ON sal.company_cd = sal_detail.company_cd AND sal.office_cd  = sal_detail.office_cd AND sal.term_id = sal_detail.term_id AND sal.sales_course_tickets_no = sal_detail.sales_course_tickets_no  GROUP BY  sal.company_cd  ,sal.office_cd  ,sal.term_id ,sal.sales_course_tickets_no ,sal.kaiin_no ,sal.limit_date ,sal.total_round ,used_cnt ) course_tbl WHERE course_tbl.rest_cnt > 0 GROUP BY  course_tbl.company_cd ,course_tbl.kaiin_no /*IF skey.schCourseTicketsMultiFlg==false*/ HAVING count(course_tbl.kaiin_no) = 1 /*END*/ ) " +
            //-- コースチケット期間・枚数の絞込
            "AND ko.kya_kaiin_no IN " +
            "( " +
            "    SELECT " +
            "        course_tbl.kaiin_no " +
            "    FROM " +
            "    ( " +
            "	    SELECT " +
            "	         sal.company_cd " +
            "	        ,sal.office_cd " +
            "	        ,sal.term_id " +
            "	        ,sal.sales_course_tickets_no " +
            "	        ,sal.kaiin_no " +
            "	        ,sal.limit_date " +
            "	        ,sal.total_round " +
            "	        ,sal_detail.used_cnt " +
            "	        ,CASE " +
            "	            WHEN sal.total_round - sal_detail.used_cnt >= 0 " +
            "	                THEN sal.total_round - sal_detail.used_cnt " +
            "	                ELSE 0 " +
            "	            END AS rest_cnt " +
            "	    FROM " +
            "	        ( " +
            "	         SELECT " +
            "	             company_cd " +
            "	            ,office_cd " +
            "	            ,term_id " +
            "	            ,sales_course_tickets_no " +
            "	            ,kaiin_no " +
            "	            ,limit_date " +
            "	            ,total_round " +
            "	         FROM " +
            "	            sales_course_tickets " +
            "	         WHERE " +
            "	               company_cd  = /*skey.schCompanyCd*/ " +
            "	           AND delete_flag = 'false' " +
            "	           AND kaiin_no IS NOT NULL " +
            "	           AND ( to_char( limit_date , 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd') OR limit_date IS NULL ) " +
            //               -- 有効期限設定時(有効期限設定チケット、指定期間 で検索)
            "               /*IF skey.schCourseTicketsLimit != null*/ " +
            "	           AND limit_date IS NOT NULL " +
            "               AND to_char( limit_date , 'yyyymmdd') <= " +
            "                  /*IF skey.schCourseTicketsLimit==1 */ to_char( current_timestamp + '1 months' , 'yyyymmdd' ) /*END*/ " +
            "                  /*IF skey.schCourseTicketsLimit==2 */ to_char( current_timestamp + '2 months' , 'yyyymmdd' ) /*END*/ " +
            "                  /*IF skey.schCourseTicketsLimit==3 */ to_char( current_timestamp + '3 months' , 'yyyymmdd' ) /*END*/ " +
            "                  /*IF skey.schCourseTicketsLimit==4 */ to_char( current_timestamp + '3 days' , 'yyyymmdd' ) /*END*/ " +
            "                  /*IF skey.schCourseTicketsLimit==5 */ to_char( current_timestamp + '7 days' , 'yyyymmdd' ) /*END*/ " +
            "                  /*IF skey.schCourseTicketsLimit==6 */ to_char( current_timestamp + '14 days' , 'yyyymmdd' ) /*END*/ " +
            "                  /*IF skey.schCourseTicketsLimit==7 */ to_char( current_timestamp + '21 days' , 'yyyymmdd' ) /*END*/ " +
            "              /*END*/ " +
            "	        ) sal " +
            "	        LEFT JOIN " +
            //	        -- 販売コースチケット詳細よりチケット枚数の使用数を取得
            "	        ( " +
            "	            SELECT " +
            "	                company_cd, " +
            "	                office_cd, " +
            "	                term_id, " +
            "	                sales_course_tickets_no, " +
            "	                COUNT (CASE WHEN used_kbn = '1' THEN 1 ELSE NULL END) AS used_cnt " +
            "	            FROM " +
            "	                sales_course_tickets_details " +
            "	            GROUP BY " +
            "	                company_cd, " +
            "	                office_cd, " +
            "	                term_id, " +
            "	                sales_course_tickets_no " +
            "	        ) sal_detail " +
            "	        ON " +
            "	             sal.company_cd = sal_detail.company_cd " +
            "	         AND sal.office_cd  = sal_detail.office_cd " +
            "	         AND sal.term_id = sal_detail.term_id " +
            "	         AND sal.sales_course_tickets_no = sal_detail.sales_course_tickets_no " +
            "	    GROUP BY " +
            "	          sal.company_cd " +
            "	         ,sal.office_cd " +
            "	         ,sal.term_id " +
            "	         ,sal.sales_course_tickets_no " +
            "	         ,sal.kaiin_no " +
            "	         ,sal.limit_date " +
            "	         ,sal.total_round " +
            "	         ,used_cnt " +
            "	    ) course_tbl " +
            "    WHERE " +
            "             course_tbl.rest_cnt <> 0 " +
            "	/*IF skey.schCourseTicketsRemnantCount != null*/ " +
            "       AND ( course_tbl.rest_cnt <= /*skey.schCourseTicketsRemnantCount*/'100') " +
            "    /*END*/ " +
            "    group by " +
            "      course_tbl.kaiin_no " +
            ") " +
            //-- コースチケット絞込検索 終了
            "/*END*/ " +
            " " +
            "/*IF skey.schChargeTicketsFlg*/ " +
            //-- チャージチケット
            //-- チャージチケット所持顧客（複数/単数 ・ 有効期限切れとなっていない)の絞込
            "AND ko.kya_kaiin_no IN ( SELECT kaiin_no FROM sales_charge_tickets WHERE company_cd = /*skey.schCompanyCd*/ AND delete_flag = 'false' AND kaiin_no IS NOT NULL AND limit_date IS NOT NULL AND to_char( limit_date , 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd') AND ( total_available_price - total_used_price > 0 ) GROUP BY company_cd , kaiin_no /*IF skey.schChargeTicketsMultiFlg==false*/ HAVING count(kaiin_no) = 1/*END*/ ) " +
            //-- チャージチケット保持 期限絞込み検索開始
            "AND ko.kya_kaiin_no IN " +
            "( " +
            "    SELECT " +
            "        kaiin_no " +
            "    FROM " +
            "        sales_charge_tickets " +
            "    WHERE " +
            "            company_cd  = /*skey.schCompanyCd*/ " +
            "        AND delete_flag = 'false' " +
            "        AND kaiin_no IS NOT NULL " +
            "        AND total_available_price - total_used_price > 0 " +
            //        -- 有効期限設定時(有効期限設定、期限切れでない、検索日時から指定期間 で検索)
            "        /*IF skey.schChargeTicketsLimit != null*/ " +
            "        AND limit_date IS NOT NULL " +
            "        AND to_char( limit_date , 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd') " +
            "        AND to_char( limit_date , 'yyyymmdd') <= " +
            "            /*IF skey.schChargeTicketsLimit==1 */ to_char( current_timestamp + '1 months' , 'yyyymmdd' ) /*END*/ " +
            "            /*IF skey.schChargeTicketsLimit==2 */ to_char( current_timestamp + '2 months' , 'yyyymmdd' ) /*END*/ " +
            "            /*IF skey.schChargeTicketsLimit==3 */ to_char( current_timestamp + '3 months' , 'yyyymmdd' ) /*END*/ " +
            "            /*IF skey.schChargeTicketsLimit==4 */ to_char( current_timestamp + '3 days' , 'yyyymmdd' ) /*END*/ " +
            "            /*IF skey.schChargeTicketsLimit==5 */ to_char( current_timestamp + '7 days' , 'yyyymmdd' ) /*END*/ " +
            "            /*IF skey.schChargeTicketsLimit==6 */ to_char( current_timestamp + '14 days' , 'yyyymmdd' ) /*END*/ " +
            "            /*IF skey.schChargeTicketsLimit==7 */ to_char( current_timestamp + '21 days' , 'yyyymmdd' ) /*END*/ " +
            "        /*END*/ " +
            "    GROUP BY " +
            "         kaiin_no " +
            ") " +
            //-- チャージチケット絞込検索 終了
            "/*END*/ " +
            " " +
            //--顧客詳細検索追加条件 END
            "/*END*/ ";

	/**
	 * 上記、selPageBySchKeyに顧客グループ項目での検索条件を追加
	 * @param skey
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 * @param kokyakuCdList
	 * @param kokyakuGrpItemSql
	 * @param noticeKokyakuGroupItemDto
	 * @return
	 */
	@Sql(
            "SELECT " +
            "	distinct ko.kya_mail_address, " +
            "    GET_ADDRESS(ko.kya_kinmu_saki_add_cd, ko.kya_kinmu_saki_add1, ko.kya_kinmu_saki_add2, ko.kya_kinmu_saki_add3) AS kyaKinmuSakiAddDsp, " +
            "    ko.kya_kinmu_saki_tel1 AS kyaKinmuSakiTelDsp, " +
            "    ko.kya_kinmu_saki_post1 AS kyaKinmuSakiPostDsp, " +
            "    ko.kya_post_no1 AS kyaPostNo, " +
            "	ko.kya_tel1 AS kyaTelDsp, " +
            "	CASE WHEN ko.kya_tel1 IS NULL AND ko.kya_tel2 IS NULL AND ko.kya_tel3 IS NULL THEN FALSE ELSE TRUE END AS kyaTelDspFlg, " +
            "	ko.kya_m_tel1 AS kyaMTelDsp, " +
            "	coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || 	GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) AS kyaAddressDsp, " +
            "	/*IF skey.cutAddressSize>0*/ " +
            "	CASE " +
            "		WHEN /*skey.cutAddressSize*/20 < CHAR_LENGTH(coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3)) THEN " +
            "			SUBSTR(coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3),1,/*skey.cutAddressSize*/35) || '...' " +
            "		ELSE " +
            "			coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) " +
            "	END AS kyaCutAddressDsp,/*END*/ " +
            "	CASE WHEN ko.kya_add_cd IS NULL AND ko.kya_address1 IS NULL AND  ko.kya_address2 IS NULL AND ko.kya_address3 IS NULL THEN FALSE ELSE TRUE END AS kyaAddressDspFlg, " +
            "	/*IF skey.cutMeilSize>0*/CASE WHEN /*skey.cutMeilSize*/15 < CHAR_LENGTH( ko.kya_mail_address ) THEN SUBSTR( ko.kya_mail_address,1,/*skey.cutMeilSize*/25) || '...' ELSE ko.kya_mail_address END AS kyaCutMailAddressDsp,/*END*/ " +
            "	/*IF skey.cutNameSize>0*/CASE WHEN /*skey.cutNameSize*/10 < CHAR_LENGTH( ko.kya_Name ) THEN SUBSTR( ko.kya_Name,1,/*skey.cutNameSize*/10) || '...' ELSE ko.kya_Name END AS kyaCutNameDsp,/*END*/ " +
            "	/*IF skey.cutHuNameSize>0*/CASE WHEN /*skey.cutHuNameSize*/10 < CHAR_LENGTH( hu.ha_user_name ) THEN SUBSTR( hu.ha_user_name,1,/*skey.cutHuNameSize*/10) || '...' ELSE hu.ha_user_name END AS kyaCutHaUserNameDsp,/*END*/ " +
            "	CASE WHEN ko.kya_name = 'null　null' THEN '' ELSE ko.kya_name END AS kyaNameDsp, " +
            "	CASE WHEN ko.kya_kbn = '1' THEN true ELSE false END AS kojinFlg, " +
            "	GET_ITEM_NAME(/* HmConst.HCD_TARGET_KBN*/'0000000009', ko.mak_kbn )  AS makKbnDsp, " +
            " " +
            //--顧客グループ項目の日付通知（年ごと。検索日が２月末以外）
            "	/*IF noticeKokyakuGroupItemDto != null && noticeKokyakuGroupItemDto.kgiItemNoticeKbn == 2 && noticeKokyakuGroupItemDto.noticeSearchDateIsFebEnd == false*/ " +
            "	case when " +
            "		to_char(to_timestamp(/*noticeKokyakuGroupItemDto.noticeSearchDate*/, 'YYYY-MM-DD'), 'MM/DD') = substr(kgki.item_value, 6, 11) " +
            "		and to_date(kgki.item_value, 'YYYY/MM/DD') <= current_date " +
            "		and mod(to_number(to_char(to_timestamp(/*noticeKokyakuGroupItemDto.noticeSearchDate*/, 'YYYY-MM-DD'), 'YYYY'), '9999') - to_number(substr(kgki.item_value, 0, 5), '9999'), /*noticeKokyakuGroupItemDto.kgiItemNoticeEvery*/) = 0 then true else false " +
            "	end as notice_every_flg, " +
            "	/*END*/ " +
            //--顧客グループ項目の日付通知（年ごと。検索日が２月末）
            "	/*IF noticeKokyakuGroupItemDto != null && noticeKokyakuGroupItemDto.kgiItemNoticeKbn == 2 && noticeKokyakuGroupItemDto.noticeSearchDateIsFebEnd == true*/ " +
            "	case when " +
            "    ((to_char(to_date(substr(kgki.item_value, 0, 5) || '/02/29', 'YYYY/MM/DD'), 'DD') = '29' and substr(kgki.item_value, 6, 11) = '02/29') " +
            "    or " +
            "    (to_char(to_date(substr(kgki.item_value, 0, 5) || '/02/29', 'YYYY/MM/DD'), 'DD') != '29' and substr(kgki.item_value, 6, 11) = '02/28')) --うるう年以外の2/28 " +
            "		and to_date(kgki.item_value, 'YYYY/MM/DD') <= current_date " +
            "		and mod(to_number(to_char(to_timestamp(/*noticeKokyakuGroupItemDto.noticeSearchDate*/, 'YYYY-MM-DD'), 'YYYY'), '9999') - to_number(substr(kgki.item_value, 0, 5), '9999'), /*noticeKokyakuGroupItemDto.kgiItemNoticeEvery*/) = 0 then true else false " +
            "	end as notice_every_flg, " +
            "	/*END*/ " +
            //--顧客グループ項目の日付通知（月ごと。月末以外）
            "	/*IF noticeKokyakuGroupItemDto != null && noticeKokyakuGroupItemDto.kgiItemNoticeKbn == 1 && noticeKokyakuGroupItemDto.noticeSearchDateIsMonthEnd == false*/ " +
            "	case when " +
            "    to_char(to_timestamp(/*noticeKokyakuGroupItemDto.noticeSearchDate*/, 'YYYY-MM-DD'), 'DD') = substr(kgki.item_value, 9, 11) " +
            "		and to_date(kgki.item_value, 'YYYY/MM/DD') <= current_date " +
            "    and mod(months_between( " +
            "    date_trunc('month', to_timestamp(/*noticeKokyakuGroupItemDto.noticeSearchDate*/, 'YYYY-MM-DD'))::date, date_trunc('month', to_date(kgki.item_value, 'YYYY/MM/DD'))::date " +
            "    ), /*noticeKokyakuGroupItemDto.kgiItemNoticeEvery*/) = 0 then true else false " +
            "	end as notice_every_flg, " +
            "	/*END*/ " +
            //--顧客グループ項目の日付通知（月ごと。月末）
            "	/*IF noticeKokyakuGroupItemDto != null && noticeKokyakuGroupItemDto.kgiItemNoticeKbn == 1 && noticeKokyakuGroupItemDto.noticeSearchDateIsMonthEnd == true*/ " +
            "	case when " +
            "    substr(kgki.item_value, 9, 11) between '28' and '31' " +
            "    and to_char(DATE_TRUNC('month', to_timestamp(kgki.item_value, 'YYYY/MM/DD') + '1 months') + '-1 days', 'DD') = substr(kgki.item_value, 9, 11)--月末のみ " +
            "		and to_date(kgki.item_value, 'YYYY/MM/DD') <= current_date " +
            "    and mod(months_between( " +
            "    date_trunc('month', to_timestamp(/*noticeKokyakuGroupItemDto.noticeSearchDate*/, 'YYYY-MM-DD'))::date, date_trunc('month', to_date(kgki.item_value, 'YYYY/MM/DD'))::date " +
            "    ), /*noticeKokyakuGroupItemDto.kgiItemNoticeEvery*/) = 0 then true else false " +
            "	end as notice_every_flg, " +
            "	/*END*/ " +
            "	/*IF noticeKokyakuGroupItemDto != null*/ " +
            "    kgki.item_value as kgki_notice_item_value, " +
            "	/*END*/ " +
            "	ko.*, " +

            	//会員ランク
            "	/*IF skey.memberRankEnableFlg*/ " +
            		"mr.member_rank_name, " +
            		"coalesce(mr.member_rank_number, -1), " +
            		"coalesce(mr.member_rank_number, " + HmConst.MEMBER_RANK_UNSET_CODE + "), " +
            "	/*END*/ " +

            	//他社レセコン連携
            	"kokyaku_rezept.rezept_link_key, " +

            "	ko.kya_name as kya_name_grp, " +
            "	CASE " +
            "		WHEN ko.kya_pass is not null " +
            "		THEN 0 " +
            "		ELSE 1 " +
            "		END as is_live_members, " +
            "	chm.item_name as kya_douki_disp, " +
            "	kvi.kvi_visit_count as kvi_visit_count, " +
            "	CASE " +
            "		WHEN kvi.kvi_visit_count is null " +
            "		THEN 0 " +
            "		ELSE 1 " +
            "		END as kvi_visit_count_flag " +


            //累計売上高 重いから削除
            /*
            "	sal.total as total, " +
            "	CASE " +
            "		WHEN sal.total is null " +
            "		THEN 0 " +
            "		ELSE 1 " +
            "		END as total_flag " +
            */

            KOKYAKU_LIST_SQL +

            "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KGKI_NOTICE_ITEM_ASC*/ORDER BY kgki_notice_item_value ASC, ko.reg_date DESC/*END*/ " +
            "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KGKI_NOTICE_ITEM_DESC*/ORDER BY kgki_notice_item_value DESC, ko.reg_date DESC/*END*/ " +
            "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/ORDER BY ko.reg_date ASC/*END*/ " +
            "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_DESC*/ORDER BY ko.reg_date DESC/*END*/ " +
            "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY ko.kya_furigana ASC, ko.reg_date DESC/*END*/ " +
            "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY ko.kya_furigana DESC, ko.reg_date DESC/*END*/ " +
            "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_ASC*/ORDER BY ko.kya_mail_address ASC, ko.reg_date DESC/*END*/ " +
            "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_DESC*/ORDER BY ko.kya_mail_address DESC, ko.reg_date DESC/*END*/ " +
            "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_ADDRESS_ASC*/ORDER BY ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3, ko.kya_name, ko.kokyaku_cd/*END*/ " +
            "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_ADDRESS_DESC*/ORDER BY ko.kya_add_cd DESC, ko.kya_address1 DESC, ko.kya_address2 DESC, ko.kya_address3 DESC, ko.kya_name DESC, ko.kokyaku_cd DESC/*END*/ " +
            "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USERNAME_ASC*/ORDER BY ko.kya_tantou_cd ASC, ko.reg_date ASC/*END*/ " +
            "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USERNAME_DESC*/ORDER BY ko.kya_tantou_cd DESC, ko.reg_date DESC/*END*/ " +
            "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_KAIIN_NO_ASC*/ORDER BY ko.kya_public_kaiin_no ASC, kya_public_kaiin_no ASC/*END*/ " +
            "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_KAIIN_NO_DESC*/ORDER BY ko.kya_public_kaiin_no DESC, kya_public_kaiin_no DESC/*END*/ " +
            "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_LIVE_MEMBERS_ASC*/ORDER BY is_live_members ASC, kya_public_kaiin_no ASC/*END*/ " +
            "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_LIVE_MEMBERS_DESC*/ORDER BY is_live_members DESC, kya_public_kaiin_no DESC/*END*/ " +

            "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PATIENT_REG_NUM_ASC*/ORDER BY ko.patient_registration_card_number ASC/*END*/ " +
            "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PATIENT_REG_NUM_DESC*/ORDER BY ko.patient_registration_card_number DESC/*END*/ " +

            //"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TOTAL_SALES_ASC*/ORDER BY total_flag ASC, total ASC, kya_public_kaiin_no ASC/*END*/ " +
            //"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TOTAL_SALES_DESC*/ORDER BY total_flag DESC, total DESC, kya_public_kaiin_no DESC/*END*/ " +
            "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_VISIT_COUNT_ASC*/ORDER BY kvi_visit_count_flag ASC, kvi_visit_count ASC, kya_public_kaiin_no ASC/*END*/ " +
            "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_VISIT_COUNT_DESC*/ORDER BY kvi_visit_count_flag DESC, kvi_visit_count DESC, kya_public_kaiin_no DESC/*END*/ " +

            //会員ランク順（nullは常に最後に表示）
            "/*IF skey.memberRankEnableFlg*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MEMBER_RANK_NUMBER_ASC*/ORDER BY coalesce(mr.member_rank_number, " + HmConst.MEMBER_RANK_UNSET_CODE + ") ASC, ko.kya_furigana ASC, ko.reg_date DESC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MEMBER_RANK_NUMBER_DESC*/ORDER BY coalesce(mr.member_rank_number, -1) DESC, ko.kya_furigana ASC, ko.reg_date DESC/*END*/ " +
			"/*END*/ " +


            " " +
            "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "

		)
	@Arguments( { "skey", "sortType", "dispCntFrom", "dispCnt", "kokyakuCdList", "kokyakuGrpItemSql", "noticeKokyakuGroupItemDto" })
	public List<KokyakuDto> selPageBySchKeyAndKokyakuGrpItem(KokyakuSKey skey, String sortType, int dispCntFrom, int dispCnt, List<Integer> kokyakuCdList,
			String kokyakuGrpItemSql, KokyakuGroupItemDto noticeKokyakuGroupItemDto);

//	/**
//	 * メルマガ配信除外顧客のデータ件数取得
//	 *
//	 * @author T.Anzawa
//	 * @return
//	 */
//	@SqlFile
//	@Arguments( { "companyCd", "mgNo", "schKyaMailAddress", "schKyaName" })
//	public int selCntMgExceptKokyaku(Integer companyCd, Integer mgNo, String schKyaMailAddress, String schKyaName);
	/**
	 * メルマガ配信除外顧客の取得（ページ）
	 *
	 * @author T.Anzawa
	 * @param Integer addDspSize(I/)[任意] : 住所カットサイズ（指定しない場合はNULL）
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "mgNo", "schKyaMailAddress", "schKyaName", "addDspSize", "sortType", "dispCntFrom", "dispCnt" })
	public List<KokyakuDto> selPageMgExceptKokyaku(Integer companyCd, Integer mgNo, String schKyaMailAddress, String schKyaName, int addDspSize, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * メルマガ個別指定配信顧客の取得（ページ）
	 *
	 * @author T.Anzawa
	 * @param boolean maddNullExceptFlg(I/)[任意] : メルアドNULL除外フラグ（trueの場合、メルアドがNULLのデータは取得しない）
	 * @param String schMgFlg(I/)[任意] : メルマガ購読フラグ（NULL or "true" or "false"）
	 * @param Integer addDspSize(I/)[任意] : 住所カットサイズ（指定しない場合はNULL）
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "mgNo", "maddNullExceptFlg", "schMgFlg", "addDspSize", "sortType", "dispCntFrom", "dispCnt" })
	public List<KokyakuDto> selMgIndividualKokyaku(Integer companyCd, Integer mgNo, boolean maddNullExceptFlg, String schMgFlg, int addDspSize, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * メルマガ個別指定配信顧客の件数取得（メルマガの編集画面で使っているため登録フォームからの顧客は含まない）
	 *
	 * @author ikemoto
	 * @param boolean maddNullExceptFlg(I/)[任意] : メルアドNULL除外フラグ（trueの場合、メルアドがNULLのデータは取得しない）
	 * @param String schMgFlg(I/)[任意] : メルマガ購読フラグ（NULL or "true" or "false"）
	 * @param Integer addDspSize(I/)[任意] : 住所カットサイズ（指定しない場合はNULL）
	 * @return
	 */
	@Sql(
        "SELECT count(1) " +
        "FROM " +
        "	mg_individual mi INNER JOIN " +
        "    ( " +
        "        SELECT * FROM kokyaku " +
        "        EXCEPT " +
        "        SELECT " +
        "        ko3.* " +
        "        FROM " +
        "        (SELECT * FROM mail_rejection_kokyaku WHERE mg_no = /*mgNo*/28) mrej INNER JOIN kokyaku ko3 ON mrej.kokyaku_cd = ko3.kokyaku_cd " +
        "    ) as ko ON mi.kokyaku_cd = ko.kokyaku_cd " +
        "WHERE " +
        "mi.company_cd = /*companyCd*/ and mi.mg_no = /*mgNo*/4 " +
        "/*IF maddNullExceptFlg==true*/AND (ko.kya_mail_address IS NOT NULL)/*END*/ " +
        "/*IF schMgFlg=='true' */AND (ko.mg_flg IS TRUE)/*END*/ " +
        "/*IF schMgFlg=='false' */AND (ko.mg_flg IS FALSE)/*END*/"
			)
	@Arguments( { "companyCd", "mgNo", "maddNullExceptFlg", "schMgFlg" })
	public int selMgIndividualKokyakuCnt(Integer companyCd, Integer mgNo, boolean maddNullExceptFlg, String schMgFlg);

//	/**
//	 * メルマガ配信対象顧客（顧客登録者に配信）の取得
//	 *
//	 * 以下の条件にすべて適合する顧客を取得します。
//	 * ・メルアドあり
//	 * ・メルマガ購読フラグ=true
//	 * ・絞込み条件
//	 * ・メルマガ配信除外顧客として登録されていない
//	 *
//	 * @author T.Anzawa
//	 * @param mgDto(I/) [必須]: メルマガ情報
//	 * @return
//	 */
//	@SqlFile
//	@Arguments( { "mgDto", "kokyakuCdList" })
//	public List<KokyakuDto> selMgKokyaku(MailMagazineDto mgDto, List<Integer> kokyakuCdList);

//	/**
//	 * メルマガ配信対象顧客（顧客登録者に配信。除外顧客を含む）の取得
//	 *
//	 * 以下の条件にすべて適合する顧客を取得します。
//	 * ・メルアドあり
//	 * ・メルマガ購読フラグ=true
//	 * ・絞込み条件
//	 *
//	 * @author ikemoto
//	 * @param mgDto(I/) [必須]: メルマガ情報
//	 * @return
//	 */
//	@SqlFile
//	@Arguments( { "mgDto", "kokyakuCdList" })
//	public List<KokyakuDto> selMgKokyakuHoldException (MailMagazineDto mgDto, List<Integer> kokyakuCdList);

//	/**
//	 * メルマガ配信対象顧客（購読フォーム登録者に配信）の取得
//	 *
//	 * 以下の条件にすべて適合する顧客を取得します。
//	 * ・購読登録フォームからの登録顧客
//	 * ・メルアドあり
//	 * ・メルマガ購読フラグ=true
//	 *
//	 * @author T.Anzawa
//	 * @return
//	 */
//	@SqlFile
//	@Arguments( { "companyCd", "mgNo", "makKbn" })
//	public List<KokyakuDto> selMgKokyakuByForm(Integer companyCd, Integer mgNo, String makKbn);

	/**
	 * メルマガ購読登録していない顧客リストを取得
	 */
	@SqlFile
	@Arguments( { "companyCd", "mgNo", "makKbn" })
	public List<KokyakuDto> selKokyakuMgNotReader(Integer companyCd, Integer mgNo, String makKbn);

	/**
	 * アンケート通知メール配信対象顧客（顧客に配信）の取得
	 *
	 * 以下の条件にすべて適合する顧客を取得します。
	 * ・メルアドあり
	 * ・アンケート通知メールフラグ=true
	 * ・絞込み条件
	 * ・配信除外顧客として登録されていない
	 * ・送信管理TBLに登録されていない
	 *
	 * @author T.Anzawa
	 * @param senqDto(I/) [必須]: アンケート通知メール配信情報
	 * @return
	 */
	@SqlFile
	@Arguments( { "senqDto", "kokyakuCdList" })
	public List<KokyakuDto> selSenqKokyaku(SendEnqueteDto senqDto, List<Integer> kokyakuCdList);

	/**
	 * アンケート回答キーで顧客情報を取得①（論理的には1レコードのみ）
	 * @author T.Anzawa
	 * @param secRepKey : 回答キーはランダム文字列
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "secRepKey" })
	public List<KokyakuDto> selKokyakuByRepKey1(Integer companyCd, String secRepKey);

//	/**
//	 * アンケート回答キーで顧客情報を取得②（論理的には1レコードのみ）
//	 * @author T.Anzawa
//	 * @param secRepKey : 回答キーはメールアドレス
//	 * @return
//	 */
//	@SqlFile
//	@Arguments( { "companyCd", "enqNo", "kyaMailAddress" })
//	public List<KokyakuDto> selKokyakuByRepKey2(Integer companyCd, Integer enqNo, String kyaMailAddress);

	/**
	 * 会社コードによる検索(件数)
	 * @author ootsubo
	 * @param dto
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"KOKYAKU " +
			"WHERE " +
				"COMPANY_CD = /*companyCd*/ "
			)
	@Arguments( {"companyCd"})
	public int selectByCompanyCd(Integer companyCd);


	/**
	 * 検索キー項目によるグループ企業検索
	 * @author matuda
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "skey", "sortType" })
	public List<KokyakuDto> selGkigyouBySchKey(Integer companyCd, KokyakuSKey skey, String sortType);

//	/**
//	 * グループ企業の会員番号リスト取得（購入履歴で使用）
//	 * @author matuda
//	 * @return
//	 */
////	@Sql(
////			"SELECT " +
////				"kya_kaiin_no " +
////			"FROM " +
////				"kokyaku " +
////			"WHERE " +
////				"kokyaku_cd = /*kokyakuCd*/ "
////			)
//	@SqlFile
//	@Arguments( { "kokyakuCd" })
//	public List<String> selKaiinNoByGkigyou( Integer kokyakuCd );

	/**
	 * アンケートメール配信除外顧客の取得（ページ）
	 *
	 * @author T.Anzawa
	 * @param boolean maddNullExceptFlg(I/)[任意] : メルアドNULL除外フラグ（trueの場合、メルアドがNULLのデータは取得しない）
	 * @param String schEnqFlg(I/)[任意] : アンケート通知メールフラグ（NULL or "true" or "false"）
	 * @param Integer addDspSize(I/)[任意] : 住所カットサイズ（カットしない場合はNULL指定）
	 * @param String sortType(I/)[任意] : ソートタイプ（ソートしない場合はNULL指定）
	 * @param int dispCnt(I/)[任意] : 取得件数（件数指定しない場合は0指定）
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "enqNo", "maddNullExceptFlg", "schEnqFlg", "addDspSize", "sortType", "dispCntFrom", "dispCnt" })
	public List<KokyakuDto> selSenqExceptKokyaku(Integer companyCd, Integer enqNo, boolean maddNullExceptFlg, String schEnqFlg, Integer addDspSize, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * アンケートメール個別指定配信顧客の取得（ページ）
	 *
	 * @author T.Anzawa
	 * @param boolean maddNullExceptFlg(I/)[任意] : メルアドNULL除外フラグ（trueの場合、メルアドがNULLのデータは取得しない）
	 * @param String schEnqFlg(I/)[任意] : アンケート通知メールフラグ（NULL or "true" or "false"）
	 * @param Integer addDspSize(I/)[任意] : 住所カットサイズ（カットしない場合はNULL指定）
	 * @param boolean secRegExpFlg(I/)[任意] : 送信管理TBL登録済み除外フラグ（trueの場合、送信管理TBLに登録済みのデータは取得しない）
	 * @param String sortType(I/)[任意] : ソートタイプ（ソートしない場合はNULL指定）
	 * @param int dispCnt(I/)[任意] : 取得件数（件数指定しない場合は0指定）
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "enqNo", "maddNullExceptFlg", "schEnqFlg", "addDspSize", "secRegExpFlg", "sortType", "dispCntFrom", "dispCnt" })
	public List<KokyakuDto> selSenqIndividualKokyaku(Integer companyCd, Integer enqNo, boolean maddNullExceptFlg, String schEnqFlg, Integer addDspSize, boolean secRegExpFlg, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * メールアドレスによる検索
	 * @author ootsubo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"kokyaku " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"kya_mail_address = /*kyaMailAddress*/ "
			)
	@Arguments( { "companyCd", "kyaMailAddress" })
	public KokyakuDto selByMailAddress( Integer companyCd, String kyaMailAddress );

	/**
	 * メールアドレスが登録されている顧客のみを検索(トータル件数)
	 * @author ootsubo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"kokyaku " +
				"/*IF kyaGrpCd != null*/ " +
				"JOIN ( " +
						"SELECT " +
							"kokyaku_cd " +
						"FROM " +
							"kokyaku_kanri_group_link " +
						"WHERE " +
							"kokyaku_group_code = /*kyaGrpCd*/ " +
					") kyagrp ON kokyaku.kokyaku_cd = kyagrp.kokyaku_cd " +
				"/*END*/ " +
			"WHERE " +
				"kokyaku.company_cd = /*companyCd*/ " +
				"AND " +
				"kokyaku.kya_mail_address is not null " +
				"/*IF kyaName!=null*/AND ( ( kokyaku.kya_name LIKE '%' || /*kyaName*/ || '%' ) OR ( kokyaku.kya_furigana LIKE '%' || /*kyaName*/ || '%' ) )/*END*/ " +
				"/*IF kyaMailAddress!=null*/AND kokyaku.kya_mail_address LIKE '%' || /*kyaMailAddress*/ || '%'/*END*/ "
			)
	@Arguments( { "companyCd", "kyaName", "kyaMailAddress", "kyaGrpCd" })
	public int selCntMailAddressNotNull( Integer companyCd, String kyaName, String kyaMailAddress, Integer kyaGrpCd );

	/**
	 * メールアドレスが登録されている顧客のみを検索
	 * @author ootsubo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"kokyaku.* ," +
				"CASE WHEN kya_name = E'' THEN kya_mail_address ELSE kya_name END AS kyaAddName " +
				"FROM " +
				"kokyaku " +
				"/*IF kyaGrpCd != null*/ " +
				"JOIN ( " +
						"SELECT " +
							"kokyaku_cd " +
						"FROM " +
							"kokyaku_kanri_group_link " +
						"WHERE " +
							"kokyaku_group_code = /*kyaGrpCd*/ " +
					") kyagrp ON kokyaku.kokyaku_cd = kyagrp.kokyaku_cd " +
				"/*END*/ " +
			"WHERE " +
				"kokyaku.company_cd = /*companyCd*/ " +
				"AND " +
				"kokyaku.kya_mail_address is not null " +
				"/*IF kyaName!=null*/AND ( ( kokyaku.kya_name LIKE '%' || /*kyaName*/ || '%' ) OR ( kokyaku.kya_furigana LIKE '%' || /*kyaName*/ || '%' ) )/*END*/ " +
				"/*IF kyaMailAddress!=null*/AND kokyaku.kya_mail_address LIKE '%' || /*kyaMailAddress*/ || '%'/*END*/ " +
			"ORDER BY kya_furigana ASC " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 "
			)
	@Arguments( { "companyCd", "kyaName", "kyaMailAddress", "kyaGrpCd", "dispCntFrom", "dispCnt" })
	public List<KokyakuDto> selMailAddressNotNull( Integer companyCd, String kyaName, String kyaMailAddress, Integer kyaGrpCd, int dispCntFrom, int dispCnt);

	/**
	 * メールグループによる検索(トータル件数)
	 * @author ootsubo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"kokyaku " +
			"WHERE " +
				"kokyaku.company_cd = /*companyCd*/ " +
				"AND " +
				"kokyaku.kya_mail_address is not null " +
				"/*IF kyaMailGrpCd != null*/AND 0 < ( select count(1) from kokyaku_kanri_group_link where kokyaku_cd = kokyaku.kokyaku_cd AND kokyaku_group_code = /*kyaMailGrpCd*/ )/*END*/ " +
				"/*IF kyaMailGrpCd == null*/AND 0 = ( select count(1) from kokyaku_kanri_group_link where kokyaku_cd = kokyaku.kokyaku_cd )/*END*/ " +
				"/*IF kyaName!=null*/AND ( ( kokyaku.kya_name LIKE '%' || /*kyaName*/ || '%' ) OR ( kokyaku.kya_furigana LIKE '%' || /*kyaName*/ || '%' ) )/*END*/ " +
				"/*IF kyaMailAddress!=null*/AND kokyaku.kya_mail_address LIKE '%' || /*kyaMailAddress*/ || '%'/*END*/ "
			)
	@Arguments( { "companyCd", "kyaMailGrpCd", "kyaName", "kyaMailAddress" })
	public int selCntByMailGroup( Integer companyCd, Integer kyaMailGrpCd, String kyaName, String kyaMailAddress );

	/**
	 * ジョイントメールに関する顧客の情報を取得するSELECT句
	 */
	public static final String SELECT_ABOUT_MAIL_PRO =
		"SELECT " +
			"*, " +
			"GET_ADDRESS(kya_add_cd, kya_address1, kya_address2, kya_address3) AS kyaAddressDsp, " +
			"GET_ADDRESS(kya_kinmu_saki_add_cd, kya_kinmu_saki_add1, kya_kinmu_saki_add2, kya_kinmu_saki_add3) AS kyaKinmuSakiAddDsp, " +
			"kya_tel1 AS kyaTelDsp, " +
			"kya_m_tel1 AS kyaMTelDsp, " +
		    "kya_kinmu_saki_tel1 AS kyaKinmuSakiTelDsp, " +
		    "( SELECT ha_user_name FROM hansoku_user WHERE company_cd = kokyaku.company_cd AND ha_user_id = kokyaku.kya_tantou_cd )AS haUserName, " +
		    "CASE " +
		    	"WHEN kya_kbn = '1' " +
		    	"THEN false " +
		    	"ELSE true " +
		    	"END as kigyouFlg, " +
		    "/*IF cutAddressSize > 0*/ " +
		    "CASE " +
		    	"WHEN /*cutAddressSize*/ < CHAR_LENGTH( GET_ADDRESS(kya_add_cd, kya_address1, kya_address2, kya_address3) ) " +
		    	"THEN SUBSTR( GET_ADDRESS(kya_add_cd, kya_address1, kya_address2, kya_address3), 1, /*cutAddressSize*/ ) || '...' " +
		    	"ELSE GET_ADDRESS(kya_add_cd, kya_address1, kya_address2, kya_address3) " +
		    	"END AS kyaCutAddressDsp, " +
		    "CASE " +
		    	"WHEN /*cutAddressSize*/ < CHAR_LENGTH( GET_ADDRESS(kya_kinmu_saki_add_cd, kya_kinmu_saki_add1, kya_kinmu_saki_add2, kya_kinmu_saki_add3) ) " +
		    	"THEN SUBSTR( GET_ADDRESS(kya_kinmu_saki_add_cd, kya_kinmu_saki_add1, kya_kinmu_saki_add2, kya_kinmu_saki_add3), 1, /*cutAddressSize*/ ) || '...' " +
		    	"ELSE GET_ADDRESS(kya_kinmu_saki_add_cd, kya_kinmu_saki_add1, kya_kinmu_saki_add2, kya_kinmu_saki_add3) " +
		    	"END AS kyaCutKinmuSakiAddDsp, " +
		    "/*END*/ " +
		    "/*IF cutMailAddressSize > 0*/ " +
		    "CASE " +
			    "WHEN /*cutMailAddressSize*/ < CHAR_LENGTH( kya_mail_address ) " +
		    	"THEN SUBSTR( kya_mail_address, 1, /*cutMailAddressSize*/ ) || '...' " +
		    	"ELSE kya_mail_address " +
		    	"END AS kyaCutMailAddressDsp " +
		    "/*END*/ ";

	/**
	 * メールグループによる検索
	 * @author ootsubo
	 * @return
	 */
	@Sql(
			SELECT_ABOUT_MAIL_PRO +
			"FROM " +
				"kokyaku " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"kya_mail_address is not null " +
				"/*IF kyaMailGrpCd != null*/AND 0 < ( select count(1) from kokyaku_kanri_group_link where kokyaku_cd = kokyaku.kokyaku_cd AND kokyaku_group_code = /*kyaMailGrpCd*/ )/*END*/ " +
				"/*IF kyaMailGrpCd == null*/AND 0 = ( select count(1) from kokyaku_kanri_group_link where kokyaku_cd = kokyaku.kokyaku_cd )/*END*/ " +
				"/*IF kyaName!=null*/AND ( ( kokyaku.kya_name LIKE '%' || /*kyaName*/ || '%' ) OR ( kokyaku.kya_furigana LIKE '%' || /*kyaName*/ || '%' ) )/*END*/ " +
				"/*IF kyaMailAddress!=null*/AND kokyaku.kya_mail_address LIKE '%' || /*kyaMailAddress*/ || '%'/*END*/ " +
			"/*BEGIN*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY kya_name ASC, reg_date DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY kya_name DESC, reg_date DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_ADDRESS_ASC*/ORDER BY kya_add_cd, kya_address1, kya_address2, kya_address3, kya_name, kokyaku_cd/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_ADDRESS_DESC*/ORDER BY kya_add_cd DESC, kya_address1 DESC, kya_address2 DESC, kya_address3 DESC, kya_name DESC, kokyaku_cd DESC/*END*/ " +
			"/*END*/ " +
			"/*IF dispCntFrom > -1 && dispCnt > -1*/OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*//*END*/ "
			)
	@Arguments( { "cutAddressSize", "cutMailAddressSize", "companyCd", "kyaMailGrpCd", "kyaName", "kyaMailAddress", "sortType", "dispCntFrom", "dispCnt" })
	public List<KokyakuDto> selByMailGroup
	( Integer cutAddressSize, Integer cutMailAddressSize, Integer companyCd, Integer kyaMailGrpCd, String kyaName, String kyaMailAddress, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 担当コードによる検索
	 * @author ootsubo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"kokyaku " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"kya_tantou_cd = /*kyaTantouCd*/ "
			)
	@Arguments( { "companyCd", "kyaTantouCd" })
	public int selCntByKyaTantouCd( Integer companyCd, String kyaTantouCd );

//	/**
//	 * 複数条件によるメールグループ単位の検索
//	 * @author ootsubo
//	 * @return
//	 */
//	@Sql(
//			SELECT_ABOUT_MAIL_PRO +
//			"FROM " +
//				"kokyaku " +
//			"WHERE " +
//				"company_cd = /*companyCd*/ " +
//				"AND " +
//				"kya_mail_address is not null " +
//				"/*IF kyaMailGrpCd != null*/AND kya_mail_grp_cd = /*kyaMailGrpCd*//*END*/ " +
//				"/*IF kyaMailGrpCd == null*/AND kya_mail_grp_cd is null/*END*/ " +
//				"/*IF kyaKbn != null*/AND kya_kbn = /*kyaKbn*//*END*/ " +
//				"/*IF kyaName != null*/AND ( ( kya_name LIKE '%' || /*kyaName*/ || '%' ) OR ( kya_furigana LIKE '%' || /*kyaName*/ || '%' ) )/*END*/ " +
//				"/*IF kyaAddCd != null*/AND kya_add_cd = /*kyaAddCd*//*END*/ " +
//				"/*IF kyaTantouCdCond != null*/AND kya_tantou_cd = /*kyaTantouCdCond*//*END*/ " +
//			"ORDER BY kya_name ASC, reg_date DESC "
//			)
//	@Arguments( { "cutAddressSize", "cutMailAddressSize", "companyCd", "kyaMailGrpCd", "kyaKbn",  "kyaName", "kyaAddCd", "kyaTantouCdCond" })
//	public List<KokyakuDto> selectByMultiple
//	( Integer cutAddressSize, Integer cutMailAddressSize, Integer companyCd, Integer kyaMailGrpCd, String kyaKbn, String kyaName, String kyaAddCd, String kyaTantouCdCond );

//	/**
//	 * 顧客名頭文字によるメールグループ単位の検索
//	 * @author ootsubo
//	 * @return
//	 */
//	@Sql(
//			SELECT_ABOUT_MAIL_PRO +
//			"FROM " +
//				"kokyaku " +
//			"WHERE " +
//				"company_cd = /*companyCd*/ " +
//				"AND " +
//				"kya_mail_address is not null " +
//				"/*IF kyaMailGrpCd != null*/AND kya_mail_grp_cd = /*kyaMailGrpCd*//*END*/ " +
//				"/*IF kyaMailGrpCd == null*/AND kya_mail_grp_cd is null/*END*/ " +
//				"/*IF kashiraMoji != null*/AND ( SUBSTR( ltrim( replace( kya_furigana,'　', '' ) ), 1, 1 ) ~ /*kashiraMoji*/ )/*END*/ " +
//			"ORDER BY kya_name ASC, reg_date DESC "
//			)
//	@Arguments( { "cutAddressSize", "cutMailAddressSize", "companyCd", "kyaMailGrpCd", "kashiraMoji" })
//	public List<KokyakuDto> selectByKashiMailGrp( Integer cutAddressSize, Integer cutMailAddressSize, Integer companyCd, Integer kyaMailGrpCd, String kashiraMoji );


	/**
	 * 顧客管理 一覧、エクスポート
	 */
	public static final String KOKYAKU_SEL_BY_EXPORT_SQL =
        "SELECT " +
        "	GET_ITEM_NAME(/* HmConst.HCD_AREA_CD*/'0000000001', ko.kya_kinmu_saki_add_cd ) AS kyakinmuSakiAddCdDsp, " +
        "   GET_ADDRESS(ko.kya_kinmu_saki_add_cd, ko.kya_kinmu_saki_add1, ko.kya_kinmu_saki_add2, ko.kya_kinmu_saki_add3) AS kyaKinmuSakiAddDsp, " +
        "   ko.kya_kinmu_saki_tel1 AS kyaKinmuSakiTelDsp, " +
        "   ko.kya_kinmu_saki_post1 AS kyaKinmuSakiPostDsp, " +
        "   ko.kya_post_no1 AS kyaPostNo, " +
        "	ko.kya_tel1 AS kyaTelDsp, " +
        "	ko.kya_m_tel1 AS kyaMTelDsp, " +
        "	ko.kya_fax1 AS kyaFaxDsp, " +
        "	ko.kya_tan_tel1 AS kyaTanTelDsp, " +
        "	ko.kya_ket_tel1 AS kyaKetTelDsp, " +
        "	ko.kya_Dai_tel1 AS kyaDaiTelDsp, " +
        "	ko.kya_tan_m_tel1 AS kyaTanMTelDsp, " +
        "	ko.kya_ket_m_tel1 AS kyaKetMTelDsp, " +
        "	ko.kya_Dai_m_tel1 AS kyaDaiMTelDsp, " +
        "	GET_ITEM_NAME(/* HmConst.HCD_AREA_CD*/'0000000001', ko.kya_add_cd ) AS kyaAddDsp, " +
        "	GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) AS kyaAddressDsp, " +
        "	GET_ITEM_NAME(/* HmConst.HCD_TARGET_KBN*/'0000000009', ko.mak_kbn )  AS makKbnDsp, " +
        "	GET_ITEM_NAME(/* HmConst.HCD_SEX_CD*/'0000000006', ko.kya_sex )  AS kyaSexDsp, " +
        "	GET_ITEM_NAME(/* HmConst.HCD_BTYPE_CD*/'0000000007', ko.kya_b_type )  AS kyaBtypeDsp, " +
        "	GET_ITEM_NAME(/* HmConst.HCD_GENERATION_KBN*/'0000000010', ko.kya_nendai )  AS kyaNendaiDsp, " +
        "	GET_ITEM_NAME(/* HmConst.HCD_JOB_CD*/'0000000003', ko.kya_syokugyo_cd )  AS kyaSyokugyoDsp, " +
        "	GET_ITEM_NAME(/* HmConst.HCD_GYOUSYU_CD*/'0000000002', ko.kya_gyosyu_cd )  AS kyaGyosyuDsp, " +
        "	GET_ITEM_NAME(/* HmConst.HCD_SEX_CD*/'0000000006', ko.kya_tan_sex )  AS kyaTanSexDsp, " +
        "	GET_ITEM_NAME(/* HmConst.HCD_SEX_CD*/'0000000006', ko.kya_ket_sex )  AS kyaKetSexDsp, " +
        "	GET_ITEM_NAME(/* HmConst.HCD_SEX_CD*/'0000000006', ko.kya_Dai_sex )  AS kyaDaiSexDsp, " +
        "	kkgl.kokyaku_group_code, " +
        "	ko.* " +
        KOKYAKU_LIST_SQL;

	/**
	 * エクスポート情報取得
	 * @param companyCd
	 * @param kojinFlg
	 * @param kigyouFlg
	 * @return
	 */
	@Sql(
		KOKYAKU_SEL_BY_EXPORT_SQL +
        "ORDER BY ko.kokyaku_cd " +
        "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "
	)
	@Arguments( {"skey", "dispCntFrom", "dispCnt", "kokyakuCdList", "kokyakuGrpItemSql", "noticeKokyakuGroupItemDto"})
	public List<ExportKokyakuDto> selByExport(KokyakuSKey skey, int dispCntFrom, int dispCnt, List<Integer> kokyakuCdList,
			String kokyakuGrpItemSql, KokyakuGroupItemDto noticeKokyakuGroupItemDto);

	/**
	 * 他社レセコン連携
	 * エクスポート情報取得
	 * @param companyCd
	 * @param kojinFlg
	 * @param kigyouFlg
	 * @return
	 */
	@Sql(
		"select *, " +
        "GET_ITEM_NAME(/* HmConst.HCD_RELATIONSHIP_KBN*/'0000000155', kokyaku_rezept.relationship_kbn ) AS relationshipKbnDsp, " +
        "GET_ITEM_NAME(/* HmConst.HCD_BURDEN_RATIO_KBN*/'0000000156', kokyaku_rezept.burden_ratio_kbn ) AS burdenRatioKbnDsp, " +
        "GET_ITEM_NAME(/* HmConst.HCD_SEX_CD*/'0000000006', kokyaku_rezept.insured_gender_kbn ) AS insuredGenderKbnDsp, " +
        "GET_ITEM_NAME(/* HmConst.HCD_AREA_CD*/'0000000001', kokyaku_rezept.insured_add_cd ) AS insuredAddCdDsp " +
		"from " +
		"(" + KOKYAKU_SEL_BY_EXPORT_SQL + ") as def_kokyaku " +
		"left outer join kokyaku_rezept " +
		"on (kokyaku_rezept.company_cd = def_kokyaku.company_cd and kokyaku_rezept.kokyaku_cd = def_kokyaku.kokyaku_cd) " +
        "ORDER BY def_kokyaku.kokyaku_cd " +
        "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "
	)
	@Arguments( {"skey", "dispCntFrom", "dispCnt", "kokyakuCdList", "kokyakuGrpItemSql", "noticeKokyakuGroupItemDto"})
	public List<ExportKokyakuDto> selByExport_outside_rezept(KokyakuSKey skey, int dispCntFrom, int dispCnt, List<Integer> kokyakuCdList,
			String kokyakuGrpItemSql, KokyakuGroupItemDto noticeKokyakuGroupItemDto);

	/**
	 * 会社コード・会員番号による検索
	 * @param dto
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"kokyaku " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"kya_kaiin_no = /*kyaKaiinNo*/ "
			)
	@Arguments( {"companyCd","kyaKaiinNo"})
	public KokyakuDto selectByKaiinNo(Integer companyCd, String kyaKaiinNo);

	/**
	 * 会社コードを指定し、会社コード、顧客コード、会員番号、公開会員番号のリストを取得する
     * 商品管理-チャージチケットエクスポート用
     * @param companyCd
	 * @return 会社コード、顧客コード、会員番号、公開会員番号だけが格納されたKokyakuDtoリスト
	 */
	@Sql(
			"SELECT " +
				"ko.company_cd, ko.kokyaku_cd, ko.kya_kaiin_no, ko.kya_public_kaiin_no " +
			"FROM kokyaku ko " +
			"WHERE " +
				"ko.company_cd = /*companyCd*/"
			)
	@Arguments( {"companyCd"})
	public List<KokyakuDto> selectKyaPublicKaiinNoList(Integer companyCd);

//	/**
//	 * メールアドレスによる検索
//	 * 検索条件に会社コードが含まれていないのでバッチ処理以外では使わない
//	 * @param dto
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//				"* " +
//			"FROM " +
//				"kokyaku " +
//			"WHERE " +
//				"kya_mail_address = /*chkKyaMailAddress*/ "
//			)
//	@Arguments( {"chkKyaMailAddress"})
//	public List<KokyakuDto> selectByMailAdress(String chkKyaMailAddress);

//	/**
//	 * RF値による検索
//	 * @param dto
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//				"* " +
//			"FROM " +
//				"kokyaku " +
//			"WHERE " +
//				"kokyaku.company_cd = /*companyCd*/ AND " +
//				"kokyaku.kya_mail_address IS NOT NULL " +
//				"kokyaku.kya_last_purchase_date BETWEEN /*rDateTo*/ AND /*rDateFrom*/ AND " +
//				"kokyaku.kya_kaiin_no " +
//				"IN(SELECT " +
//						"sales.sal_kaiin_no " +
//					"FROM " +
//						"sales " +
//					"WHERE " +
//						"sales.company_cd = /*companyCd*/ AND " +
//						"sales.sal_returned_flg = '0' AND " +
//						"sales.sal_sales_date BETWEEN /*fDateFrom*/ AND /*fDateTo*/ " +
//					"GROUP BY " +
//						"sales.sal_kaiin_no " +
//					"HAVING " +
//						"COUNT(DISTINCT(sales.sal_group_no)) BETWEEN /*fValueFrom*/ AND /*fValueTo*/" +
//				")"
//
//			)
//	@Arguments( {"companyCd" , "rDateFrom" , "rDateTo" , "fValueFrom" , "fValueTo" , "fDateFrom" , "fDateTo"})
//	public List<KokyakuDto> selectByRfValue(Integer companyCd, Timestamp rDateFrom, Timestamp rDateTo, Integer fValueFrom, Integer fValueTo, Timestamp fDateFrom, Timestamp fDateTo);

// 20100325 Hamada Add Start
//	/**
//	 *  テスト用ダミークエリ
//	 */
//	@Sql(
//			"SELECT " +
//				" * " +
//			"FROM " +
//				"kokyaku " +
//			"WHERE " +
//				"company_cd = 93 " +
//			"AND " +
////				"(kya_name = 'どこも' " +
////				"OR kya_name = 'えゆー' " +
////				"OR kya_name = 'そふと' " +
//				" kya_name = '浜田' " +
//			"ORDER BY kokyaku_cd asc "
//	)
//	@Arguments( {"companyCd"})
//	public List<KokyakuDto> selectByRfValueDummy(Integer companyCd);

// 20100325 Hamada Add ENd


	/**
	 * 消費者種別による検索
	 * @param companyCd
	 * @param consumerKbn
	 * @return
	 */
	@Sql(	"SELECT " +
				"kya.* " +
			"FROM " +
				"kokyaku kya " +
			"LEFT OUTER JOIN consumer_kbn ck ON " +
				" kya.company_cd = ck.company_cd " +
				" AND kya.kya_nendai = ck.generation_cd " +
				" AND kya.kya_sex = ck.sex " +
			"WHERE " +
				"kya.company_cd = /*companyCd*/ " +
				"/*IF mgFlg == true*/ AND kya.kya_mail_address IS NOT NULL/*END*/ " +
				"/*IF mgFlg == true*/ AND kya.mg_flg/*END*/ " +
				"AND " +
				"CASE " +
					"WHEN /*consumerKbn*/ IS NULL THEN " +
						"kya_kaiin_no IS NOT NULL " +
						"AND " +
						"(kya.kya_sex IS NULL " +
						" OR(kya.kya_sex != '" + HmConst.SEX_MAN + "' " +
						"    AND kya.kya_sex != '" + HmConst.SEX_WOMAN + "') " +
						" OR kya.kya_nendai IS NULL) " +
					"ELSE " +
						" ck.consumer_kbn_cd = /*consumerKbn*/ " +
				"END " +
			"")
	@Arguments( {"companyCd" , "consumerKbn" , "mgFlg"})
	public List<KokyakuDto> selectByConsumerKbn(Integer companyCd,String consumerKbn,boolean mgFlg);

	/**
	 * 会社コード、顧客データ格納フォルダをグループ化して取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"company_cd, " +
				"kya_storage_folder_name " +
			"FROM " +
				"kokyaku " +
			"GROUP BY " +
				"company_cd, kya_storage_folder_name " +
			"ORDER BY " +
				"company_cd asc, kya_storage_folder_name asc "
			)
	public List<KokyakuDto> selectStorageFolderGroup();

	/**
	 * 会社コード、顧客データ格納フォルダをグループ化して取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"kokyaku " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"kya_storage_folder_name = /*kyaStorageFolderName*/ "
			)
	@Arguments( {"companyCd" , "kyaStorageFolderName"} )
	public List<KokyakuDto> selectByStorageFolderGroup( Integer companyCd, String kyaStorageFolderName );

	/**
	 * 会社コード、顧客データ格納フォルダをグループ化して取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"k.*, " +
				"klid.company_cd as klid_company_cd, " +
				"klid.kokyaku_cd as klid_kokyaku_cd, " +
				"klid.upd_kbn as klid_upd_kbn, " +
				"klid.storage_folder_name as klid_storage_folder_name " +
			"FROM " +
				"kokyaku_lucene_index_add klid " +
			"LEFT JOIN  " +
				"kokyaku k " +
			"ON " +
				"klid.company_cd = k.company_cd " +
			"AND " +
				"klid.kokyaku_cd = k.kokyaku_cd " +
			"WHERE " +
				"klid.company_cd = /*companyCd*/ " +
			"AND " +
				"klid.storage_folder_name = /*storageFolderName*/ " +
		    "/*IF procLimit != null*/ LIMIT /*procLimit*/ /*END*/ "
			)
	@Arguments( {"companyCd" , "storageFolderName", "procLimit"} )
	public List<KokyakuDto> selectByStorageFolderGroup2( Integer companyCd, String storageFolderName, Integer procLimit );

	/**
	 * 顧客のポイント取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"COALESCE(kya.kya_point,0) + COALESCE(SUM(sal.sal_accrual_point),0) - COALESCE(SUM(sal.sal_use_point),0) AS kokyaku_point " +
			"FROM " +
				"kokyaku kya " +
			"LEFT JOIN " +
				"point_add pa " +
			"ON " +
				"kya.company_cd = pa.company_cd " +
				"AND kya.kokyaku_cd = pa.kokyaku_cd " +
				"AND kya.kya_kaiin_no = pa.kya_kaiin_no " +
				"AND NOT add_flag " +
			"LEFT JOIN " +
				"sales sal " +
			"ON " +
				"sal.company_cd = pa.company_cd " +
				"AND sal.office_cd = pa.office_cd " +
				"AND sal.sal_term_id = pa.term_id " +
				"AND sal.sales_no = pa.sales_no " +
			"WHERE " +
				"kya.company_cd = /*companyCd*/ " +
				"AND kya.kokyaku_cd = /*kokyakuCd*/ " +
			"GROUP BY " +
				"kya.kya_point"
		)
	@Arguments({ "companyCd", "kokyakuCd" })
	public Integer selectKokyakuPoint(Integer companyCd, Integer kokyakuCd);

	/**
	 * 会員番号から顧客人数を取得
	 * @param companyCd
	 * @param kyaKaiinNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"COUNT(*) " +
			"FROM " +
				"kokyaku " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND kya_kaiin_no = /*kyaKaiinNo*/ "
			)
	@Arguments( {"companyCd","kyaKaiinNo"})
	public Integer selectCntByKaiinNo(Integer companyCd, String kyaKaiinNo);

	/**
	 * 会社内の会員番号が入っている顧客を全て取得する
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"kokyaku " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND kya_kaiin_no IS NOT NULL "
			)
	@Arguments( {"companyCd"})
	public int selectCntKaiinNoIsNotNull(Integer companyCd);

	/**
	 * 会社内の会員番号が入っている顧客を全て取得する
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"kokyaku " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND kya_kaiin_no IS NOT NULL " +
			"ORDER BY kokyaku_cd " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 "
			)
	@Arguments( {"companyCd", "dispCntFrom", "dispCnt"})
	public List<KokyakuDto> selectKaiinNoIsNotNull(Integer companyCd, int dispCntFrom, int dispCnt);

	/**
	 * 指定された日付に予約が入っていて誕生日の顧客を取得
	 * @param companyCd
	 * @param officeCd
	 * @param date
	 * @return
	 */
	@Sql(
			"SELECT " +
				"kya.* " +
			"FROM " +
				"kokyaku kya " +
			"INNER JOIN " +
				"reservation re " +
			"ON " +
				"re.company_cd = /*companyCd*/ " +
				"AND re.office_cd = /*officeCd*/ " +
				"AND to_char(re.reservation_date,'" + HmConst.FORMAT_YYYYMMDD + "') = to_char(cast(/*date*/ AS date),'" + HmConst.FORMAT_YYYYMMDD + "') " +
				"AND kya.kya_kaiin_no = re.kaiin_no " +
			"WHERE " +
				"kya.company_cd = /*companyCd*/ " +
				"AND to_char(kya.kya_birthday,'MM-DD') = to_char(cast(/*date*/ AS date),'MM-DD') "
			)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<KokyakuDto> selectReservationBirthday(Integer companyCd,Integer officeCd,Date date);

//	/**
//	 * POSの顧客一覧を取得
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//				"kokyaku.* " +
//			"FROM " +
//				"kokyaku " +
//			"INNER JOIN ( " +
//				"SELECT " +
//					"kounyu_service.company_cd " +
//				"FROM " +
//					"kounyu_service " +
//				"WHERE " +
//				"kounyu_service.srv_grp_cd = '" + HmConst.SRV_GRP_2_CD + "' " +
//				"AND (" +
//					"kounyu_service.service_cd = '" + HmConst.SERVICE_CD_POS + "' " +
//					"OR " +
//					"kounyu_service.service_cd = '" + HmConst.SERVICE_CD_POS_PORTAL + "' " +
//					") " +
//				"GROUP BY " +
//					"kounyu_service.company_cd" +
//			") as kounyu " +
//			"ON " +
//			"kokyaku.company_cd = kounyu.company_cd " +
//			"ORDER BY company_cd,kokyaku_cd"
//			)
//	public List<KokyakuDto> selectPosKokyaku();

	/**
	 * アフターフォロー顧客を取得
	 * @param sessionId		セッションID
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo	店舗グループNo
	 * @param startDate		開始日
	 * @param endDate		終了日
	 * @param dispCntFrom	開始行
	 * @param dispCnt		取得件数
	 * @return
	 */
	@Sql(
			"SELECT " +
				"CASE WHEN afmst.session_id IS NOT NULL THEN true ELSE false END AS kyaCheck, " +
				"s.first_date, " +
				"k.*, " +
				"CASE WHEN k.kya_kbn = '" + HmConst.KYA_KBN_KOJIN + "' THEN CAST(extract(year from age(k.kya_birthday)) AS int4) ELSE null END AS kyaAge, " +
				"hu.ha_user_name AS haUserName " +
			"FROM ( " +
				"SELECT " +
					"s.company_cd, " +
					"s.sal_kaiin_no, " +
					"MIN(s.sal_open_date) AS first_date " +
				"FROM " +
					"sales s " +
		  "INNER JOIN tenpo_group_mapping tgm " +
				  "ON s.company_cd = tgm.company_cd " +
				 "AND s.office_cd = tgm.office_cd " +
				 "AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			   "WHERE " +
					"s.company_cd = /*companyCd*/ " +
				"AND " +
					"s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				"AND " +
					"s.sal_kaiin_no IS NOT NULL " +
				"GROUP BY s.company_cd, s.sal_kaiin_no ) s " +
			"INNER JOIN ( " +
				"SELECT k.* " +
				"FROM " +
					"kokyaku k " +
				"WHERE " +
					"k.company_cd = /*companyCd*/ " +
				"AND " +
					"k.kya_mail_address IS NOT NULL ) k " +
			"ON " +
				"s.company_cd = k.company_cd " +
			"AND " +
				"s.sal_kaiin_no = k.kya_kaiin_no " +
			"LEFT JOIN " +
				"hansoku_user hu " +
			"ON " +
				"k.company_cd = hu.company_cd " +
			"AND " +
				"k.kya_tantou_cd = hu.ha_user_id " +
			"LEFT JOIN ( " +
				"SELECT * FROM after_follow_mail_send_temp afmst " +
				"WHERE afmst.session_id = /*sessionId*/ ) afmst " +
			"ON " +
				"k.kokyaku_cd = afmst.kokyaku_cd " +
			"WHERE " +
				"s.first_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"/*IF haUserId != null*/AND k.kya_tantou_cd = /*haUserId*//*END*/ " +
			"ORDER BY " +
				"k.kya_furigana, k.kya_name " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 "
		)
	@Arguments( { "sessionId", "companyCd", "tenpoGroupNo", "startDate", "endDate", "haUserId", "dispCntFrom", "dispCnt" })
	public List<KokyakuDto> selectKokyakuAfterFollowList(String sessionId, Integer companyCd, Integer tenpoGroupNo, Date startDate, Date endDate, String haUserId, int dispCntFrom, int dispCnt);

	/**
	 * アフターフォロー顧客件数を取得
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo	店舗グループNo
	 * @param startDate		開始日
	 * @param endDate		終了日
	 * @return
	 */
	@Sql(
			"SELECT COUNT(1) " +
			"FROM ( " +
				"SELECT " +
					"s.company_cd, " +
					"s.sal_kaiin_no, " +
					"MIN(s.sal_open_date) AS first_date " +
				"FROM " +
					"sales s " +
		  "INNER JOIN tenpo_group_mapping tgm " +
				  "ON s.company_cd = tgm.company_cd " +
				 "AND s.office_cd = tgm.office_cd " +
				 "AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
				"WHERE " +
					"s.company_cd = /*companyCd*/ " +
				"AND " +
					"s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				"AND " +
					"s.sal_kaiin_no IS NOT NULL " +
				"GROUP BY s.company_cd, s.sal_kaiin_no ) s " +
			"INNER JOIN ( " +
				"SELECT k.* " +
				"FROM kokyaku k " +
				"WHERE " +
					"k.company_cd = /*companyCd*/ " +
				"AND " +
					"k.kya_mail_address IS NOT NULL ) k " +
				"ON " +
					"s.company_cd = k.company_cd " +
				"AND " +
					"s.sal_kaiin_no = k.kya_kaiin_no " +
				"WHERE " +
					"s.first_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"/*IF haUserId != null*/AND k.kya_tantou_cd = /*haUserId*//*END*/ "
		)
	@Arguments( { "companyCd", "tenpoGroupNo", "startDate", "endDate", "haUserId" })
	public Integer selectKokyakuAfterFollowCount(Integer companyCd, Integer tenpoGroupNo, Date startDate, Date endDate, String haUserId);

	/**
	 * セッションIDをキーに件数を取得
	 * @author kakuta
	 *
	 * @param sessionId		セッションID
	 * @return
	 */
	@Sql(
			"SELECT COUNT(1) " +
			"FROM ( SELECT * FROM kokyaku WHERE company_cd = /*companyCd*/ ) k " +
			"INNER JOIN ( SELECT * FROM after_follow_mail_send_temp WHERE session_id = /*sessionId*/ ) afmst " +
			"ON afmst.kokyaku_cd = k.kokyaku_cd " +
			"LEFT JOIN hansoku_user hu " +
			"ON k.company_cd = hu.company_cd " +
			"AND k.kya_tantou_cd = hu.ha_user_id "
		)
	@Arguments({ "sessionId", "companyCd" })
	public Integer selectBySessionIdCount(String sessionId, Integer companyCd);

	/**
	 * セッションIDをキーに取得
	 * @author kakuta
	 *
	 * @param sessionId		セッションID
	 * @param dispCntFrom	開始行
	 * @param dispCnt		取得件数
	 * @return
	 */
	@Sql(
			"SELECT k.*, " +
				"CASE WHEN k.kya_kbn = '" + HmConst.KYA_KBN_KOJIN + "' THEN CAST(extract(year from age(k.kya_birthday)) AS int4) ELSE null END AS kyaAge, " +
				"hu.ha_user_name AS haUserName " +
			"FROM ( SELECT * FROM kokyaku WHERE company_cd = /*companyCd*/ ) k " +
			"INNER JOIN ( SELECT * FROM after_follow_mail_send_temp WHERE session_id = /*sessionId*/ ) afmst " +
			"ON afmst.kokyaku_cd = k.kokyaku_cd " +
			"LEFT JOIN hansoku_user hu " +
			"ON k.company_cd = hu.company_cd " +
			"AND k.kya_tantou_cd = hu.ha_user_id " +
			"ORDER BY k.kya_furigana, k.kya_name " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 "
		)
	@Arguments({ "sessionId", "companyCd", "dispCntFrom", "dispCnt" })
	public List<KokyakuDto> selectBySessionId(String sessionId, Integer companyCd, int dispCntFrom, int dispCnt);

	/**
	 * 予約管理での検索キーによる取得
	 * @param companyCd
	 * @param kyaName
	 * @param kyaSex
	 * @param kyaKaiinNo
	 * @param kyaTel
	 * @param kyaTantouCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"kokyaku " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"/*IF kyaName != null*/AND (replace(replace( " +
				"translate(lower(kya_name), 'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', 'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz') " +
				", '　', ''), ' ', '') LIKE '%' || /*kyaName*/ || '%' " +
				"OR replace(replace(lower(kya_furigana), '　', ''), ' ', '') LIKE '%' || /*kyaName*/ || '%' )/*END*/ " +
				"/*IF kyaSex != null*/AND kya_sex = /*kyaSex*/ /*END*/ " +
				"/*IF kyaKaiinNo != null */AND kya_public_kaiin_no LIKE /*kyaKaiinNo*/ || '%' /*END*/ " +
				"/*IF kyaTel != null*/AND (replace(kya_tel1, '-', '') like /*kyaTel*/ || '%' OR replace(kya_m_tel1, '-', '') like /*kyaTel*/ || '%' ) /*END*/ " +
				"/*IF kyaTantouCd != null*/AND kya_tantou_cd = /*kyaTantouCd*/ /*END*/ " +
				"order by kya_furigana, kokyaku_cd " +
			"OFFSET 0 LIMIT 100 "
		)
	@Arguments({ "companyCd", "kyaName", "kyaSex", "kyaKaiinNo", "kyaTel", "kyaTantouCd" })
	public List<KokyakuDto> selectReservationSearch(Integer companyCd, String kyaName, String kyaSex, String kyaKaiinNo, String kyaTel, String kyaTantouCd);

	/**
	 * POSで保有する顧客データが所属店舗に限定されている場合は、「他店舗の顧客を表示」で直接サーバから検索【件数】<br>
	 * ※外部予約(HPB)では検索キー側の氏名に空白が含まれるのでその対応<br>
	 * （本来は全て右辺と左辺の文字除去をあわせるべきではあるが・・・）
	 *
	 * @param companyCd
	 * @param kyaName
	 * @param kyaKaiinNo
	 * @param kyaTel
	 * @param limitedDisplayKokyaku1Flg true [RINX] 顧客の参照範囲を店舗グループに限定
	 * @return
	 */
	@Sql(
			"SELECT COUNT(1) " +
			"FROM kokyaku k " +

			// 限定検索設定有効時の結合条件：ログインユーザの所属店舗グループ内の顧客のみを検索する
			"/*IF limitedDisplayKokyaku1Flg*/ " +
			"INNER JOIN " +
			      "( SELECT DISTINCT " +
			               "o.company_cd " +
			             ", o.kokyaku_cd " +
			          "FROM kokyaku_office_mapping o " +
			         "INNER JOIN tenpo_group_mapping m " +
			            "ON m.company_cd = o.company_cd " +
			           "AND m.office_cd = o.office_cd " +
			         "INNER JOIN hansoku_user h " +
			            "ON h.company_cd = m.company_cd " +
			           "AND h.tenpo_group_no = m.tenpo_group_no " +
			         "WHERE h.company_cd = /*companyCd*/ " +
			           "AND h.ha_user_id = /*haUserId*/ " +
			      ") l " +
			   "ON k.company_cd = l.company_cd " +
			  "AND k.kokyaku_cd = l.kokyaku_cd " +
			"/*END*/ " +

			"WHERE " +
				// 会社コード
				"k.company_cd = /*companyCd*/ " +
				// なまえ
				"/*IF kyaName != null*/AND (replace(replace( " +
				"translate(lower(k.kya_name), 'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', 'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz') " +
				", '　', ''), ' ', '') LIKE '%' || /*kyaName*/ || '%' " +
				"OR replace(replace(lower(k.kya_furigana), '　', ''), ' ', '') LIKE '%' || replace(replace(/*kyaName*/, '　', ''), ' ', '') || '%' )/*END*/ " +
				// 会員番号
				"/*IF kyaKaiinNo != null */AND k.kya_public_kaiin_no LIKE /*kyaKaiinNo*/ || '%' /*END*/ " +
				// 電話番号
				"/*IF kyaTel != null*/AND (replace(k.kya_tel1, '-', '') like /*kyaTel*/ || '%' OR replace(k.kya_m_tel1, '-', '') like /*kyaTel*/ || '%' ) /*END*/ "
		)
	@Arguments({ "companyCd", "kyaName", "kyaKaiinNo", "kyaTel", "haUserId", "limitedDisplayKokyaku1Flg" })
	public Integer selectPosDirectSearchCount(Integer companyCd, String kyaName, String kyaKaiinNo, String kyaTel, String haUserId, boolean limitedDisplayKokyaku1Flg);

	/**
	 * POSで保有する顧客データが所属店舗に限定されている場合は、「他店舗の顧客を表示」で直接サーバから検索【一覧】<br>
	 * ※外部予約(HPB)では検索キー側の氏名に空白が含まれるのでその対応<br>
	 * （本来は全て右辺と左辺の文字除去をあわせるべきではあるが・・・）
	 *
	 * @param companyCd
	 * @param kyaName
	 * @param kyaKaiinNo
	 * @param kyaTel
	 * @param limitedDisplayKokyaku1Flg true [RINX] 顧客の参照範囲を店舗グループに限定
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(
			"SELECT k.* " +
			"FROM kokyaku k " +

			// 限定検索設定有効時の結合条件：ログインユーザの所属店舗グループ内の顧客のみを検索する
			"/*IF limitedDisplayKokyaku1Flg*/ " +
			"INNER JOIN " +
			      "( SELECT DISTINCT " +
			               "o.company_cd " +
			             ", o.kokyaku_cd " +
			          "FROM kokyaku_office_mapping o " +
			         "INNER JOIN tenpo_group_mapping m " +
			            "ON m.company_cd = o.company_cd " +
			           "AND m.office_cd = o.office_cd " +
			         "INNER JOIN hansoku_user h " +
			            "ON h.company_cd = m.company_cd " +
			           "AND h.tenpo_group_no = m.tenpo_group_no " +
			         "WHERE h.company_cd = /*companyCd*/ " +
			           "AND h.ha_user_id = /*haUserId*/ " +
			      ") l " +
			   "ON k.company_cd = l.company_cd " +
			  "AND k.kokyaku_cd = l.kokyaku_cd " +
			"/*END*/ " +

			"WHERE " +
				// 会社コード
				"k.company_cd = /*companyCd*/ " +

				// なまえ
				"/*IF kyaName != null*/AND (replace(replace( " +
				"translate(lower(k.kya_name), 'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', 'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz') " +
				", '　', ''), ' ', '') LIKE '%' || /*kyaName*/ || '%' " +
				"OR replace(replace(lower(k.kya_furigana), '　', ''), ' ', '') LIKE '%' || replace(replace(/*kyaName*/, '　', ''), ' ', '') || '%' )/*END*/ " +
				// 会員番号
				"/*IF kyaKaiinNo != null */AND k.kya_public_kaiin_no LIKE /*kyaKaiinNo*/ || '%' /*END*/ " +
				// 電話番号
				"/*IF kyaTel != null*/AND (replace(k.kya_tel1, '-', '') like /*kyaTel*/ || '%' OR replace(k.kya_m_tel1, '-', '') like /*kyaTel*/ || '%' ) /*END*/ " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/20 "
		)
	@Arguments({ "companyCd", "kyaName", "kyaKaiinNo", "kyaTel", "haUserId", "limitedDisplayKokyaku1Flg", "dispCntFrom", "dispCnt" })
	public List<KokyakuDto> selectPosDirectSearch(Integer companyCd, String kyaName, String kyaKaiinNo, String kyaTel, String haUserId, boolean limitedDisplayKokyaku1Flg, int dispCntFrom, int dispCnt);

	/**
	 * 指定日付で予約を行った簡易登録顧客の件数取得
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"kokyaku k " +
			"WHERE " +
				"k.company_cd = /*companyCd*/ " +
				"AND k.kya_simple_reg_flg " +
				"AND EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"reservation r " +
					"WHERE " +
						"r.company_cd = /*companyCd*/ " +
						"AND r.office_cd = /*officeCd*/ " +
						"AND r.company_cd = k.company_cd " +
						"AND NOT r.delete_flag " +
						"AND r.kaiin_no = k.kya_kaiin_no " +
						"AND date_trunc('day',r.reservation_date) = date_trunc('day',CAST(/*reservationDate*/ AS timestamp)) " +
				") ")
	@Arguments({"companyCd", "officeCd", "reservationDate"})
	public int selectCountReservationSimpleRegUserKokyaku(Integer companyCd, Integer officeCd , Timestamp reservationDate);

/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	@NoPersistentProperty("kokyakuCd")
	public int insert(KokyakuDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * @param dto
	 * @return
	 */
	public int update(KokyakuDto dto);

	/**
	 * メルマガフラグの更新
	 * ※排他制御はかかりません。
	 */
	@Sql("UPDATE kokyaku SET mg_flg=/*mgFlg*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/ and kokyaku_cd=/*kokyakuCd*/ and kya_mail_address=/*kyaMailAddress*/")
	@Arguments( {"companyCd", "kokyakuCd", "kyaMailAddress", "mgFlg", "updUser"})
	public int updateMgFlg(Integer companyCd, Integer kokyakuCd, String kyaMailAddress, boolean mgFlg, String updUser);

	/**
	 * アフターフォローメール購読フラグの更新
	 */
	@Sql("UPDATE kokyaku SET afmail_flg=/*afmailFlg*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/ and kokyaku_cd=/*kokyakuCd*/ and kya_mail_address=/*kyaMailAddress*/")
	@Arguments( {"companyCd", "kokyakuCd", "kyaMailAddress", "afmailFlg", "updUser"})
	public int updateAfmailFlg(Integer companyCd, Integer kokyakuCd, String kyaMailAddress, boolean afmailFlg, String updUser);

	/**
	 * ニュースレター購読フラグの更新
	 */
	@Sql("UPDATE kokyaku SET nlmail_flg=/*nlmailFlg*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/ and kokyaku_cd=/*kokyakuCd*/ and kya_mail_address=/*kyaMailAddress*/")
	@Arguments( {"companyCd", "kokyakuCd", "kyaMailAddress", "nlmailFlg", "updUser"})
	public int updateNlmailFlg(Integer companyCd, Integer kokyakuCd, String kyaMailAddress, boolean nlmailFlg, String updUser);

//	/**
//	 * アンケート通知フラグの更新
//	 * ※排他制御はかかりません。
//	 */
//	@Sql("UPDATE kokyaku SET enq_flg=/*enqFlg*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/ and kokyaku_cd=/*kokyakuCd*/")
//	@Arguments( {"companyCd", "kokyakuCd", "enqFlg", "updUser"})
//	public int updateEnqFlg(Integer companyCd, Integer kokyakuCd, boolean enqFlg, String updUser);

//	/**
//	 * 担当者コードの更新
//	 * ※排他制御はかかりません。
//	 */
//	@Sql("UPDATE kokyaku SET kya_tantou_cd=/*kyaTantouCd*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/ and kokyaku_cd=/*kokyakuCd*/")
//	@Arguments( {"companyCd", "kokyakuCd", "kyaTantouCd", "updUser"})
//	public int updateKyaTantouCd(Integer companyCd, Integer kokyakuCd, String kyaTantouCd, String updUser);


	/**
	 * 担当者コードの更新
	 * ※排他制御はかかりません。
	 */
	@Sql("UPDATE kokyaku SET kya_tantou_cd=/*kyaTantouCd*/ WHERE company_cd=/*companyCd*/ and kokyaku_cd=/*kokyakuCd*/")
	@Arguments( {"companyCd", "kokyakuCd", "kyaTantouCd"})
	public int updateKyaTantouCdBatch(Integer companyCd, Integer kokyakuCd, String kyaTantouCd);

//	/**
//	 * ポイント付与
//	 */
//	@Sql(
//			"UPDATE " +
//				"kokyaku " +
//			"SET " +
//				"kya_point = kya_point + (/*point*/), " +
//				"upd_user = /*updUser*/, " +
//				"upd_date = CURRENT_TIMESTAMP " +
//			"WHERE " +
//				"company_cd = /*companyCd*/ " +
//				"AND kokyaku_cd = /*kokyakuCd*/ "
//	)
//	@Arguments( {"companyCd", "kokyakuCd","point","updUser"} )
//	public int updateKyaPointAdd(Integer companyCd, Integer kokyakuCd, Integer point, String updUser);

	/**
	 * ユーザIDの更新
	 * @param companyCd
	 * @param haUserId		変更後ユーザID
	 * @param haUserIdOld	変更前ユーザID
	 * @param updDate
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"UPDATE " +
				"kokyaku " +
			"SET " +
				"kya_tantou_cd = /*haUserId*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"kya_tantou_cd = /*haUserIdOld*/ "
			)
	@Arguments({ "companyCd", "haUserId", "haUserIdOld"})
	public int updateHaUserId( Integer companyCd, String haUserId, String haUserIdOld );

//	/**
//	 * 年代の更新
//	 * @param companyCd		会社コード
//	 * @param kokyakuCd		顧客コード
//	 * @param kyaNendai		年代
//	 * @return
//	 * @author kakuta
//	 */
//	@Sql(
//			"UPDATE " +
//				"kokyaku " +
//			"SET " +
//				"kya_nendai = /*kyaNendai*/ " +
//			"WHERE " +
//				"company_cd = /*companyCd*/ " +
//				"AND " +
//				"kokyaku_cd = /*kokyakuCd*/ "
//			)
//	@Arguments({ "companyCd", "kokyakuCd", "kyaNendai"})
//	public int updateKyaNendai( Integer companyCd, Integer kokyakuCd, String kyaNendai );

	/**
	 * メールアドレスごとにメール配信エラー回数を更新
	 * @param dto
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"kokyaku " +
			"SET " +
				"kya_mail_send_error_count = coalesce(kya_mail_send_error_count,'0')+1 " +
			"WHERE " +
				"company_cd = /*companyCd*/ and kya_mail_address = /*chkKyaMailAddress*/ "
			)
	@Arguments( {"companyCd", "chkKyaMailAddress"})
	public int updateErrCount(Integer companyCd, String chkKyaMailAddress);

	/**
	 * メール配信希望を無効にする
	 * @param dto
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"kokyaku " +
			"SET " +
				"mg_flg = false, enq_flg = false, afmail_flg = false, nlmail_flg = false " +
			"WHERE " +
				"company_cd = /*companyCd*/ and kokyaku_cd = /*kokyakuCd*/ "
			)
	@Arguments( { "companyCd", "kokyakuCd" })
	public int updateMailFlg(Integer companyCd, Integer kokyakuCd);

	/**
	 * カルテを更新する
	 * @param companyCd
	 * @param kokyakuCd
	 * @param kyaKarte
	 * @param updUser
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"kokyaku " +
			"SET " +
				"kya_karte = /*kyaKarte*/, " +
				"upd_user = /*updUser*/, " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ ")
	@Arguments( {"companyCd", "kokyakuCd", "kyaKarte", "updUser" } )
	public int updateKyaKarte(Integer companyCd, Integer kokyakuCd, String kyaKarte, String updUser);

	/**
	 * 年齢、年代、仮生年月日更新
	 * @param companyCd
	 * @param kokyakuCd
	 * @param kyaAge
	 * @param kyaTempBirthday
	 * @param kyaNendai
	 * @param updUser
	 * @return
	 */
	@Sql(	"UPDATE " +
				"kokyaku " +
			"SET " +
				"/*IF kyaAge != null*/ kya_age = /*kyaAge*/ , /*END*/ " +
				"/*IF kyaTempBirthday != null*/ kya_temp_birthday = /*kyaTempBirthday*/ , /*END*/ " +
				"/*IF kyaNendai != null*/ kya_nendai = /*kyaNendai*/ , /*END*/ " +
				"upd_user = /*updUser*/, " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ ")
	@Arguments({"companyCd", "kokyakuCd", "kyaAge", "kyaTempBirthday", "kyaNendai", "updUser"})
	public int updateKokyakuAgeNendai(Integer companyCd, Integer kokyakuCd, Integer kyaAge, Date kyaTempBirthday, String kyaNendai, String updUser);

	/**
	 * パスワードを更新する
	 * @param companyCd
	 * @param kokyakuCd
	 * @param kyaKarte
	 * @param updUser
	 * @return
	 */
	@Sql(	"UPDATE " +
				"kokyaku " +
			"SET " +
				"kya_pass = /*kyaPass*/, " +
				"upd_user = /*updUser*/, " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ ")
	@Arguments( {"companyCd", "kokyakuCd", "kyaPass", "updUser" } )
	public int updateKyaPass(Integer companyCd, Integer kokyakuCd, String kyaPass, String updUser);

	/**
	 * マイ店舗を更新する
	 * @param companyCd
	 * @param kokyakuCd
	 * @param kyaKarte
	 * @param updUser
	 * @return
	 */
	@Sql(	"UPDATE " +
				"kokyaku " +
			"SET " +
				"kya_my_tenpo = /*kyaMyTenpo*/, " +
				"upd_user = /*updUser*/, " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ ")
	@Arguments( {"companyCd", "kokyakuCd", "kyaMyTenpo", "updUser" } )
	public int updateKyaMyTenpo(Integer companyCd, Integer kokyakuCd, Integer kyaMyTenpo, String updUser);

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 会社コードによる削除
	 * @param dto
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd"})
	public int deleteByCompanyCd(Integer companyCd);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(KokyakuDto dto);

	/**
	 * 顧客コードシーケンスを取得する
	 * @return company_cd
	 */
	@Sql( "SELECT NEXTVAL('kokyaku_kokyaku_cd_seq') AS seq")
	public Integer getNextvalKokyakuCdSeq();

	/**
	 * 顧客コードシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('kokyaku_kokyaku_cd_seq') AS SEQ")
	public Integer getCurrvalKokyakuCdSeq();

//	/**
//	 * 会社コード・メールアドレスによる削除
//	 * @param dto
//	 * @return
//	 */
//	@Sql(
//			"DELETE FROM " +
//				"kokyaku " +
//			"WHERE " +
//				"company_cd = /*companyCd*/ " +
//				"AND " +
//				"kya_mail_address = /*kyaMailAddress*/ "
//			)
//	@Arguments( {"companyCd","kyaMailAddress"})
//	public int deleteByMailAddress(Integer companyCd, String kyaMailAddress);

//	/**
//	 * 会社コード・会員番号による削除
//	 * @param dto
//	 * @return
//	 */
//	@Sql(
//			"DELETE FROM " +
//				"kokyaku " +
//			"WHERE " +
//				"company_cd = /*companyCd*/ " +
//				"AND " +
//				"kya_kaiin_no = /*kyaKaiinNo*/ "
//			)
//	@Arguments( {"companyCd","kyaKaiinNo"})
//	public int deleteByKaiinNo(Integer companyCd, String kyaKaiinNo);

	/**
	 * メルマガでの配信先顧客検索FROM以下
	 */
	public static final String SELECT_BY_MG_TMP_INDIVIDUAL =
            "from " +
            "kokyaku ko " +

            "	/*IF skey.schOfficeCd == null && skey.limitedDisplayKokyaku1 == true*/" + // 限定検索の条件：所属店舗が指定されておらず限定検索設定が有効の場合、顧客検索の対象をログインユーザーの所属店舗内に限定する
            "	INNER JOIN" +
                    " (" +
                     " SELECT DISTINCT" +
                            " kom.company_cd" +
                           ", kom.kokyaku_cd" +
                       " FROM kokyaku_office_mapping kom" +
                      " INNER JOIN tenpo_group_mapping tgm" +
                         " ON kom.company_cd = tgm.company_cd" +
                        " AND kom.office_cd = tgm.office_cd" +
                      " INNER JOIN hansoku_user usr" +
                         " ON tgm.company_cd = usr.company_cd" +
                        " AND tgm.tenpo_group_no = usr.tenpo_group_no" +
                      " WHERE usr.company_cd = /*skey.schCompanyCd*/" +
                        " AND usr.ha_user_id = /*skey.hansokuUserId*/" +
                    " ) ldk" +
                 " ON ko.company_cd = ldk.company_cd" +
                " AND ko.kokyaku_cd = ldk.kokyaku_cd" +
            "	/*END*/ " +

            "left outer join mg_tmp_individual tmp on (session_id = /*sessionId*/ and tmp.kokyaku_cd = ko.kokyaku_cd) " +

			//会員ランク
		"	/*IF skey.memberRankEnableFlg*/ " +
				"left outer join kokyaku_member_rank kmr on (kmr.company_cd = ko.company_cd and kmr.kokyaku_cd = ko.kokyaku_cd and kmr.delete_flag != true) " +
				"left outer join member_rank mr on (mr.company_cd = kmr.company_cd and mr.member_rank_cd = kmr.member_rank_cd) " +
		"	/*END*/ " +

            "where " +
            "ko.kokyaku_cd is not null " +

            //会員ランク名
            "/*IF skey.memberRankCd !=null*/AND (kmr.member_rank_cd = /*skey.memberRankCd*/)/*END*/ " +
            //会員ランク 未設定
            "/*IF skey.memberRankUnsetFlg*/AND (kmr.member_rank_cd is null)/*END*/ " +

            //会員ランク 期限切れ間近のお知らせ
            "/*IF skey.memberRankNoticeFlg*/ " +
				"and mr.member_rank_limit_flg = true " +
				"and mr.member_rank_notice_day is not null " +
				"and kmr.rank_limit_end_date is not null " +
				"and to_char(cast(kmr.rank_limit_end_date as date)-mr.member_rank_notice_day, 'yyyymmdd') <= to_char(current_timestamp, 'yyyymmdd') " +
            "/*END*/ " +

            //日後に期限切れ
            "/*IF skey.memberRankLimitOverDay != null*/ " +
				"and mr.member_rank_limit_flg = true " +
				"and kmr.rank_limit_end_date is not null " +
				"and to_char(cast(kmr.rank_limit_end_date as date)-/*skey.memberRankLimitOverDay*/, 'yyyymmdd') <= to_char(current_timestamp, 'yyyymmdd') " +
            "/*END*/ " +

            "/*IF skey.schKyaName!=null*/AND ((replace(replace( " +
            "translate(lower(ko.kya_name), 'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', 'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz') " +
            ", '　', ''), ' ', '') LIKE '%' || /*skey.schKyaName*/'顧客' || '%') " +
            "or (replace(replace(ko.kya_furigana, '　', ''), ' ', '') LIKE '%' || /*skey.schKyaName*/'aaa' || '%'))/*END*/ " +

            "/*IF skey.schKyaAddress!=null*/AND (GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) LIKE '%' || /*skey.schKyaAddress*/'西' || '%' )/*END*/ " +
            "/*IF skey.schKyaMailAddress!=null*/AND (ko.kya_mail_address LIKE '%' || /*skey.schKyaMailAddress*/'@' || '%')/*END*/ " +
            "/*IF skey.schKyaPostNo1!=null*/AND ( ko.kya_Post_No1 = /*skey.schKyaPostNo1*/'065' )/*END*/ " +
            "/*IF skey.schKyaBikou!=null*/AND (ko.kya_bikou LIKE '%' || /*skey.schKyaBikou*/'@' || '%')/*END*/ " +

            "/*IF skey.schCompanyCd!=null*/AND (ko.company_cd = /*skey.schCompanyCd*/1)/*END*/ " +
            "/*IF skey.maddNullExceptFlg==true*/AND (ko.kya_mail_address IS NOT NULL and ko.kya_mail_address != '')/*END*/ " +
			"/*IF skey.mgNoSearchKeyMultiple != null*/ " +
            "and exists ( " +
            		"select * from " +
            		"( " +
                		"select mg_no, kokyaku_cd from mg_individual where mg_no in /*skey.mgNoSearchKeyMultiple*/(1) " +
                		"union " +
                		"select mg_no, kokyaku_cd from mg_reader_byform where mg_no in /*skey.mgNoSearchKeyMultiple*/(1) " +
            		") as t1 " +
            		"where not exists (select kokyaku_cd from mail_rejection_kokyaku rej where mg_no in /*skey.mgNoSearchKeyMultiple*/(1) and t1.mg_no = rej.mg_no and t1.kokyaku_cd = rej.kokyaku_cd) and t1.kokyaku_cd = ko.kokyaku_cd) " +
            "/*END*/ " +
            "/*IF skey.schKyaKbnMultiple!=null*/AND (ko.kya_kbn in /*skey.schKyaKbnMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaSexMultiple!=null*/AND (ko.kya_sex in /*skey.schKyaSexMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaNendaiMultiple!=null*/AND (ko.kya_nendai in /*skey.schKyaNendaiMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaAddCdMultiple!=null*/AND (ko.kya_add_cd in /*skey.schKyaAddCdMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaSyokugyoCdMultiple!=null*/AND (ko.kya_syokugyo_cd in /*skey.schKyaSyokugyoCdMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaGrpCdMultiple != null*/ " +
            "and exists ( " +
            			"SELECT " +
            				"kokyaku_cd " +
            			"FROM " +
            				"kokyaku_kanri_group_link kyagrp " +
            			"WHERE " +
            				"kokyaku_group_code in /*skey.schKyaGrpCdMultiple*/(1) and ko.kokyaku_cd = kyagrp.kokyaku_cd) " +
            "/*END*/ " +

            "/*IF skey.schBirthdayMM != null*/AND cast( to_char( ko.kya_birthday, 'MM' ) as integer ) = /*skey.schBirthdayMM*//*END*/ " +
            "/*IF skey.newVisiterFlg*/AND ko.kya_kaiin_no IN ( SELECT sal_kaiin_no FROM sales WHERE company_cd = /*skey.schCompanyCd*/ AND sal_kaiin_no IS NOT null GROUP BY sal_kaiin_no HAVING to_char( min(sal_sales_date), 'yyyy/MM/dd' ) >= /*skey.schSalesTermSta*/ AND to_char( min(sal_sales_date), 'yyyy/MM/dd' ) <= /*skey.schSalesTermEnd*/ )/*END*/" +
            "/*IF skey.schSalesTotalSta!=null || skey.schSalesTotalEnd!=null*/AND ko.kya_kaiin_no IN ( " +
            	"SELECT ko.kya_kaiin_no FROM kokyaku ko " +
            	"LEFT OUTER JOIN sales sal " +
            		"ON ko.kya_kaiin_no = sal.sal_kaiin_no  " +
            		"AND ko.company_cd = sal.company_cd " +
            	"WHERE ko.company_cd = /*skey.schCompanyCd*/ " +
            	"AND sal.sal_kaiin_no IS NOT null " +
	            "/*IF skey.schSalesTermSta != null*/AND to_char( sal_sales_date, 'yyyy/MM/dd' ) >= /*skey.schSalesTermSta*//*END*/ " +
	            "/*IF skey.schSalesTermEnd != null*/AND to_char( sal_sales_date, 'yyyy/MM/dd' ) <= /*skey.schSalesTermEnd*//*END*/" +
	            "GROUP BY ko.kya_kaiin_no " +
	            "HAVING " +
	            "/*IF skey.schSalesTotalSta != null*/coalesce( sum(sal.sal_sale_proceeds), 0) >= (/*skey.schSalesTotalSta*/ * 10000) /*END*/ " +
	            "/*IF skey.schSalesTotalSta != null && skey.schSalesTotalEnd != null*/AND/*END*/ " +
	            "/*IF skey.schSalesTotalEnd != null*/ coalesce( sum(sal.sal_sale_proceeds), 0) <= (/*skey.schSalesTotalEnd*/ * 10000)/*END*/" +
	            ")/*END*/ " +
	            "/*IF skey.schGoodsId!=null*/AND ko.kya_kaiin_no IN ( SELECT distinct sal.sal_kaiin_no FROM sales sal JOIN sales_details sd ON sal.company_cd = sd.company_cd AND sal.sales_no = sd.sales_no AND sal.office_cd = sd.office_cd AND sal.sal_term_id = sd.sad_term_id AND sd.company_cd = /*skey.schCompanyCd*/ WHERE sal.company_cd = /*skey.schCompanyCd*/ AND sal.sal_kaiin_no IS NOT null AND sd.sad_goods_id = /*skey.schGoodsId*/ /*IF skey.schSalesTermSta != null*/AND to_char( sal.sal_sales_date, 'yyyy/MM/dd' ) >= /*skey.schSalesTermSta*//*END*/ /*IF skey.schSalesTermEnd != null*/AND to_char( sal.sal_sales_date, 'yyyy/MM/dd' ) <= /*skey.schSalesTermEnd*/ AND sal.company_cd = /*skey.schCompanyCd*/ /*END*/" +
	            ")/*END*/ " +
	            "/*IF skey.schKyaLastPurchaseDateFrom!=null || skey.schKyaLastPurchaseDateTo!=null*/AND ko.kya_kaiin_no IN ( SELECT sal.sal_kaiin_no FROM sales sal WHERE sal.company_cd = /*skey.schCompanyCd*/ AND sal.sal_kaiin_no IS NOT null GROUP BY sal.sal_kaiin_no HAVING /*IF skey.schKyaLastPurchaseDateFrom != null*/to_char( max( sal.sal_sales_date ), 'yyyy/MM/dd') >= /*skey.schKyaLastPurchaseDateFrom*//*END*/ " +
	            "/*IF skey.schKyaLastPurchaseDateFrom != null && skey.schKyaLastPurchaseDateTo != null*/AND/*END*/ " +
	            "/*IF skey.schKyaLastPurchaseDateTo != null*/to_char( max( sal.sal_sales_date ), 'yyyy/MM/dd') <= /*skey.schKyaLastPurchaseDateTo*//*END*/ " +
            ")/*END*/ " +
            "/*IF skey.schOfficeCd!=null || skey.schSalesTantouCd!=null*/" +
			"AND ko.kya_kaiin_no IN ( " +
            	"SELECT DISTINCT a_tbl.sal_kaiin_no \n" +
            	"FROM sales a_tbl \n" +
            	"WHERE a_tbl.company_cd = /*skey.schCompanyCd*/ \n" +
            	"AND a_tbl.sal_kaiin_no IS NOT null \n" +
				"/*IF skey.schOfficeCd!=null*/ AND a_tbl.office_cd = /*skey.schOfficeCd*/ /*END*/" +
				"/*IF skey.schSalesTantouCd!=null*/ AND a_tbl.sal_ha_user_id = /*skey.schSalesTantouCd*/ /*END*/" +
				"/*IF skey.schSalesTermSta!=null*/ AND to_char(a_tbl.sal_sales_date, 'yyyy/MM/dd') >= /*skey.schSalesTermSta*/ /*END*/" +
				"/*IF skey.schSalesTermEnd!=null*/ AND to_char(a_tbl.sal_sales_date, 'yyyy/MM/dd') <= /*skey.schSalesTermEnd*/ /*END*/" +
            ")/*END*/ " +

            "/*IF skey.schMakKbnMultiple!=null*/AND (ko.mak_kbn in /*skey.schMakKbnMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaDouki!=null*/AND (ko.kya_douki = /*skey.schKyaDouki*/'0')/*END*/ " +
            "/*IF kokyakuCdList != null*/and ko.kokyaku_cd in /*kokyakuCdList*/(1)/*END*/ " +
			"/*IF skey.liveMembersFlg*/AND ko.kya_pass IS NOT NULL/*END*/ " +
			"/*IF skey.schCourseTicketsFlg*/ " + // コースチケット絞り込み条件
			"     AND ko.kya_kaiin_no IN ( "
				+ "SELECT course_tbl.kaiin_no "
				+ "FROM ( "
					+ "SELECT  "
						+ "sal.company_cd  "
						+ ",sal.office_cd  "
						+ ",sal.term_id "
						+ ",sal.sales_course_tickets_no "
						+ ",sal.kaiin_no "
						+ ",sal.limit_date "
						+ ",sal.total_round "
						+ ",sal_detail.used_cnt "
						+ ",CASE  WHEN sal.total_round - sal_detail.used_cnt >= 0  THEN sal.total_round - sal_detail.used_cnt  ELSE 0 END AS rest_cnt "
					+ "FROM  ( "
						+ "SELECT  "
							+ "company_cd "
							+ ",office_cd "
							+ ",term_id "
							+ ",sales_course_tickets_no "
							+ ",kaiin_no "
							+ ",limit_date "
							+ ",total_round "
							+ "FROM  sales_course_tickets "
							+ "WHERE company_cd = /*skey.schCompanyCd*/ "
							+ "AND delete_flag = 'false' "
							+ "AND kaiin_no IS NOT NULL "
							+ "AND ( to_char( limit_date , 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd') OR limit_date IS NULL ) ) sal  "
					+ "LEFT JOIN  ( "
						+ "SELECT "
							+ "company_cd, "
							+ "office_cd, "
							+ "term_id, "
							+ "sales_course_tickets_no, "
							+ "COUNT (CASE WHEN used_kbn = '1' THEN 1 ELSE NULL END) AS used_cnt "
						+ "FROM sales_course_tickets_details "
						+ "GROUP BY company_cd, office_cd, term_id, sales_course_tickets_no ) sal_detail "
						+ "ON sal.company_cd = sal_detail.company_cd "
						+ "AND sal.office_cd = sal_detail.office_cd "
						+ "AND sal.term_id = sal_detail.term_id "
						+ "AND sal.sales_course_tickets_no = sal_detail.sales_course_tickets_no  "
						+ "GROUP BY  sal.company_cd  ,sal.office_cd  ,sal.term_id ,sal.sales_course_tickets_no ,sal.kaiin_no "
							+ ",sal.limit_date ,sal.total_round ,used_cnt ) course_tbl "
						+ "WHERE course_tbl.rest_cnt > 0 "
						+ "GROUP BY  course_tbl.company_cd ,course_tbl.kaiin_no "
						+ "/*IF skey.schCourseTicketsMultiFlg==false*/ HAVING count(course_tbl.kaiin_no) = 1 /*END*/ ) " +
		    "     AND ko.kya_kaiin_no IN ( "
		    	+ "SELECT course_tbl.kaiin_no "
		    	+ "FROM ( "
		    		+ "SELECT   "
		    			+ "sal.company_cd  "
		    			+ ",sal.office_cd  "
		    			+ ",sal.term_id "
		    			+ ",sal.sales_course_tickets_no "
		    			+ ",sal.kaiin_no "
		    			+ ",sal.limit_date "
		    			+ ",sal.total_round  "
		    			+ ",sal_detail.used_cnt  "
		    			+ ",CASE   WHEN sal.total_round - sal_detail.used_cnt >= 0   THEN sal.total_round - sal_detail.used_cnt   ELSE 0  END AS rest_cnt  "
		    		+ "FROM   (  "
		    			+ "SELECT   "
		    				+ "company_cd  "
		    				+ ",office_cd  "
		    				+ ",term_id  "
		    				+ ",sales_course_tickets_no  "
		    				+ ",kaiin_no  "
		    				+ ",limit_date  "
		    				+ ",total_round  "
		    			+ "FROM   sales_course_tickets  "
		    			+ "WHERE  company_cd  = /*skey.schCompanyCd*/  "
		    			+ "AND delete_flag = 'false'  "
		    			+ "AND kaiin_no IS NOT NULL  "
		    			+ "AND ( to_char( limit_date , 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd') OR limit_date IS NULL )  "
		    			+ "/*IF skey.schCourseTicketsLimit != null*/  "
		    			+ "AND limit_date IS NOT NULL  AND to_char( limit_date , 'yyyymmdd') <=   "
		    			+ "/*IF skey.schCourseTicketsLimit==1 */ to_char( current_timestamp + '1 months' , 'yyyymmdd' ) /*END*/  "
		    			+ "/*IF skey.schCourseTicketsLimit==2 */ to_char( current_timestamp + '2 months' , 'yyyymmdd' ) /*END*/  "
		    			+ "/*IF skey.schCourseTicketsLimit==3 */ to_char( current_timestamp + '3 months' , 'yyyymmdd' ) /*END*/  "
		    			+ "/*IF skey.schCourseTicketsLimit==4 */ to_char( current_timestamp + '3 days' , 'yyyymmdd' ) /*END*/  "
		    			+ "/*IF skey.schCourseTicketsLimit==5 */ to_char( current_timestamp + '7 days' , 'yyyymmdd' ) /*END*/  "
		    			+ "/*IF skey.schCourseTicketsLimit==6 */ to_char( current_timestamp + '14 days' , 'yyyymmdd' ) /*END*/  "
		    			+ "/*IF skey.schCourseTicketsLimit==7 */ to_char( current_timestamp + '21 days' , 'yyyymmdd' ) /*END*/  "
		    			+ "/*END*/  ) sal   "
		    		+ "LEFT JOIN   (  "
		    			+ "SELECT  "
		    				+ "company_cd,  "
		    				+ "office_cd,  "
		    				+ "term_id,  "
		    				+ "sales_course_tickets_no,  "
		    				+ "COUNT (CASE WHEN used_kbn = '1' THEN 1 ELSE NULL END) AS used_cnt  "
		    			+ "FROM  sales_course_tickets_details  "
		    			+ "GROUP BY  company_cd,  office_cd,  term_id,  sales_course_tickets_no  ) sal_detail  "
		    		+ "ON  sal.company_cd = sal_detail.company_cd  "
		    		+ "AND sal.office_cd  = sal_detail.office_cd  "
		    		+ "AND sal.term_id = sal_detail.term_id  "
		    		+ "AND sal.sales_course_tickets_no = sal_detail.sales_course_tickets_no  "
		    		+ "GROUP BY   sal.company_cd   ,sal.office_cd   ,sal.term_id  ,sal.sales_course_tickets_no  ,sal.kaiin_no  "
		    		+ ",sal.limit_date  ,sal.total_round  ,used_cnt  ) course_tbl  "
		    		+ "WHERE   course_tbl.rest_cnt <> 0  "
		    		+ "/*IF skey.schCourseTicketsRemnantCount != null*/  AND ( course_tbl.rest_cnt <= /*skey.schCourseTicketsRemnantCount*/'100')  /*END*/  "
		    		+ "GROUP BY  course_tbl.kaiin_no ) " +
		    "/*END*/ "+
			"/*IF skey.schChargeTicketsFlg*/ " + // チャージチケット絞り込み条件
			"     AND ko.kya_kaiin_no IN ( "
				+ "SELECT kaiin_no "
				+ "FROM sales_charge_tickets "
				+ "WHERE company_cd = /*skey.schCompanyCd*/ "
				+ "AND delete_flag = 'false' "
				+ "AND kaiin_no IS NOT NULL "
				+ "AND limit_date IS NOT NULL "
				+ "AND to_char( limit_date , 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd') "
				+ "AND ( total_available_price - total_used_price > 0 ) "
				+ "GROUP BY company_cd , kaiin_no "
				+ "/*IF skey.schChargeTicketsMultiFlg==false*/ HAVING count(kaiin_no) = 1/*END*/ ) " +
			"     AND ko.kya_kaiin_no IN ( "
				+ "SELECT kaiin_no "
				+ "FROM sales_charge_tickets "
				+ "WHERE company_cd = /*skey.schCompanyCd*/ "
				+ "AND delete_flag = 'false' "
				+ "AND kaiin_no IS NOT NULL "
				+ "AND total_available_price - total_used_price > 0 "
				+ "/*IF skey.schChargeTicketsLimit != null*/  "
				+ "AND limit_date IS NOT NULL  "
				+ "AND to_char( limit_date , 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd')   "
				+ "AND to_char( limit_date , 'yyyymmdd') <=   "
				+ "/*IF skey.schChargeTicketsLimit==1 */ to_char( current_timestamp + '1 months' , 'yyyymmdd' ) /*END*/  "
				+ "/*IF skey.schChargeTicketsLimit==2 */ to_char( current_timestamp + '2 months' , 'yyyymmdd' ) /*END*/  "
				+ "/*IF skey.schChargeTicketsLimit==3 */ to_char( current_timestamp + '3 months' , 'yyyymmdd' ) /*END*/  "
				+ "/*IF skey.schChargeTicketsLimit==4 */ to_char( current_timestamp + '3 days' , 'yyyymmdd' ) /*END*/  "
				+ "/*IF skey.schChargeTicketsLimit==5 */ to_char( current_timestamp + '7 days' , 'yyyymmdd' ) /*END*/  "
				+ "/*IF skey.schChargeTicketsLimit==6 */ to_char( current_timestamp + '14 days' , 'yyyymmdd' ) /*END*/  "
				+ "/*IF skey.schChargeTicketsLimit==7 */ to_char( current_timestamp + '21 days' , 'yyyymmdd' ) /*END*/  "
				+ "/*END*/  "
				+ "GROUP BY  kaiin_no ) " +
			"/*END*/ " +
			"/*IF skey.schOfficeMapCd != null */ " + // 所属店舗絞り込み条件
			"     AND ko.kokyaku_cd IN ( "
				+ "SELECT kokyaku_cd "
				+ "FROM kokyaku_office_mapping "
				+ "WHERE company_cd = /*skey.schCompanyCd*/ "
				+ "AND office_cd = /*skey.schOfficeMapCd*/ "
				+ "GROUP BY kokyaku_cd ) " +
			"/*END*/ ";
	/**
	 * メルマガでの配信先顧客検索 （検索画面で使用するため、読者グループ、顧客グループなどの検索条件を複数対応）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param date
	 * @return
	 */
	@Sql(
            "select " +
            "ko.company_cd as company_cd, " +
            "ko.kokyaku_cd as kokyaku_cd, " +
            "case " +
            "when tmp.kokyaku_cd is null and mg_flg then false " +
            "else true end as add_flg, " +
            "kya_mail_address, " +
            "mg_flg, " +
            "kya_name " + SELECT_BY_MG_TMP_INDIVIDUAL +
            "order by ko.kya_name " +
            "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
			)
	@Arguments( { "skey", "sessionId" , "dispCntFrom", "dispCnt"})
	public List<KokyakuDto> selectByMgTmpIndividual(KokyakuSKey skey, String sessionId, int dispCntFrom, int dispCnt );

	/**
	 * LiveMembers お知らせ顧客検索 （検索画面で使用するため、読者グループ、顧客グループなどの検索条件を複数対応）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param date
	 * @return
	 */
	@Sql(
            "select " +
            "ko.company_cd as company_cd, " +
            "ko.kokyaku_cd as kokyaku_cd, " +
            "case " +
            "when tmp.kokyaku_cd is null then false " +
            "else true end as add_flg, " +
            "kya_name " + SELECT_BY_MG_TMP_INDIVIDUAL +
            "order by ko.kya_name " +
            "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
			)
	@Arguments( { "skey", "sessionId" , "dispCntFrom", "dispCnt"})
	public List<KokyakuDto> selectLM_OshiraseByMgTmpIndividual(KokyakuSKey skey, String sessionId, int dispCntFrom, int dispCnt );

	/**
	 * メルマガでの配信先顧客検索 （検索画面で使用するため、読者グループ、顧客グループなどの検索条件を複数対応）（件数取得）
	 * @param companyCd
	 * @param officeCd
	 * @param date
	 * @return
	 */
	@Sql("select count(1) " + SELECT_BY_MG_TMP_INDIVIDUAL)
	@Arguments( { "skey", "sesssionId" })
	public int selectCountByMgTmpIndividual(KokyakuSKey skey, String sessionId);

	/**
	 * 検索結果をメルマガテンポラリ配信リストへ登録
	 * @param companyCd
	 * @param officeCd
	 * @param date
	 * @return
	 */
	@Sql(
			"insert into mg_tmp_individual (kokyaku_cd, reg_user, reg_date, upd_user, upd_date, session_id) " +
            "select " +
            "ko.kokyaku_cd, " +
            "/*userId*/, current_timestamp, /*userId*/, current_timestamp, " +
            "/*sessionId*/ " +
            SELECT_BY_MG_TMP_INDIVIDUAL +" and tmp.kokyaku_cd is null and ko.mg_flg = true "
			)
	@Arguments( { "skey", "sessionId", "userId"})
	public void insertTmpMgIndividualByKokyaku(KokyakuSKey skey, String sessionId, String userId);

	/**
	 * 検索結果をメルマガテンポラリ配信リストへ登録
	 * LiveMembers お知らせ用
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param date
	 * @return
	 */
	@Sql(
			"insert into mg_tmp_individual (kokyaku_cd, reg_user, reg_date, upd_user, upd_date, session_id) " +
            "select " +
            "ko.kokyaku_cd, " +
            "/*userId*/, current_timestamp, /*userId*/, current_timestamp, " +
            "/*sessionId*/ " +
            SELECT_BY_MG_TMP_INDIVIDUAL +" and tmp.kokyaku_cd is null"
			)
	@Arguments( { "skey", "sessionId", "userId"})
	public void insertLM_OshiraseTmpMgIndividualByKokyaku(KokyakuSKey skey, String sessionId, String userId);


	/**
	 * メルマガでの配信先顧客検索（件数取得）
	 */
	public static final String SELECT_COUNT_BY_MAILMAGAZINE =
        "select count(1) from " +
        "( " +
        "select mg_no, kokyaku_cd, company_cd from mg_individual where company_cd = /*companyCd*/ and mg_no = /*mgNo*/ " +
        "and not exists (select 1 from mg_reader_byform where mg_reader_byform.company_cd = mg_individual.company_cd and " +
        "mg_reader_byform.mg_no = mg_individual.mg_no and mg_reader_byform.kokyaku_cd = mg_individual.kokyaku_cd) " +
        "union " +
        "select mg_no, kokyaku_cd, company_cd from mg_reader_byform where company_cd = /*companyCd*/ and mg_no = /*mgNo*/ " +
        ") mko, kokyaku ko " +
        "where " +
        "mko.company_cd = ko.company_cd " +
        "and mko.kokyaku_cd = ko.kokyaku_cd " +
        "and not exists " +
        "(select kokyaku_cd from mail_rejection_kokyaku mrej " +
        "where mrej.mg_no = mko.mg_no " +
        "and mrej.kokyaku_cd = mko.kokyaku_cd " +
        "and mrej.company_cd = mko.company_cd) ";

	/**
	 * メルマガでの配信先顧客検索（件数取得）
	 * @param companyCd
	 * @param mgNo
	 * @return
	 */
	@Sql(
		SELECT_COUNT_BY_MAILMAGAZINE +
        "and ko.kya_mail_address is not null " +
        "and ko.mg_flg = true "
			)
	@Arguments( { "companyCd", "mgNo" })
	public int selectCountByMailMagazine(int companyCd, int mgNo);

	/**
	 * メルマガでの配信先顧客検索（件数取得）メール無効分も含む
	 * @param companyCd
	 * @param mgNo
	 * @return
	 */
	@Sql(
		SELECT_COUNT_BY_MAILMAGAZINE
			)
	@Arguments( { "companyCd", "mgNo" })
	public int selectCountByMailMagazineWithMailAddressInvalid(int companyCd, int mgNo);

	/**
	 * メルマガでの配信先顧客検索（件数取得）
	 */
	public static final String SELECT_BY_MAILMAGAZINE =
        "select " +
        "ko.*, " +
        "coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2) AS kyaAddressDsp, " +
        "mko.mg_reg_date as mg_reg_date " +
        "from " +
        "( " +
        "select mg_no, kokyaku_cd, company_cd, null as mg_reg_date from mg_individual where company_cd = /*companyCd*/ and mg_no = /*mgNo*/ " +
        "and not exists (select 1 from mg_reader_byform where mg_reader_byform.company_cd = mg_individual.company_cd and " +
        "mg_reader_byform.mg_no = mg_individual.mg_no and mg_reader_byform.kokyaku_cd = mg_individual.kokyaku_cd) " +
        "union " +
        "select mg_no, kokyaku_cd, company_cd, reg_date as mg_reg_date from mg_reader_byform where company_cd = /*companyCd*/ and mg_no = /*mgNo*/ " +
        ") mko, kokyaku ko " +
        "where " +
        "mko.company_cd = ko.company_cd " +
        "and mko.kokyaku_cd = ko.kokyaku_cd " +
        "and not exists " +
        "(select kokyaku_cd from mail_rejection_kokyaku mrej " +
        "where mrej.mg_no = mko.mg_no " +
        "and mrej.kokyaku_cd = mko.kokyaku_cd " +
        "and mrej.company_cd = mko.company_cd) ";

	/**
	 * メルマガでの配信先顧客検索
	 * @param companyCd
	 * @param mgNo
	 * @return
	 */
	@Sql(
		SELECT_BY_MAILMAGAZINE +
        "and ko.kya_mail_address is not null " +
        "and ko.mg_flg = true " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY ko.kya_name ASC, ko.reg_date ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY ko.kya_name DESC, ko.reg_date ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_ASC*/ORDER BY ko.kya_mail_address ASC, ko.reg_date ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_DESC*/ORDER BY ko.kya_mail_address DESC, ko.reg_date ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_ADDRESS_ASC*/ORDER BY ko.kya_post_no1 ASC, ko.kya_add_cd ASC, ko.kya_address1 ASC, ko.reg_date ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_ADDRESS_DESC*/ORDER BY ko.kya_post_no1 DESC, ko.kya_add_cd DESC, ko.kya_address1 DESC, ko.reg_date ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/ORDER BY mko.mg_reg_date ASC, ko.reg_date ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_DESC*/ORDER BY mko.mg_reg_date DESC, ko.reg_date ASC/*END*/ " +
        "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
			)
	@Arguments( { "companyCd", "mgNo", "sortType", "dispCntFrom", "dispCnt" })
	public List<KokyakuDto> selectByMailMagazine(int companyCd, int mgNo, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * メルマガでの配信先顧客検索 メール無効分も含む
	 * @param companyCd
	 * @param mgNo
	 * @return
	 */
	@Sql(
		SELECT_BY_MAILMAGAZINE +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY ko.kya_name ASC, ko.reg_date ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY ko.kya_name DESC, ko.reg_date ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_ASC*/ORDER BY ko.kya_mail_address ASC, ko.reg_date ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MAIL_ADDRESS_DESC*/ORDER BY ko.kya_mail_address DESC, ko.reg_date ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_ADDRESS_ASC*/ORDER BY ko.kya_post_no1 ASC, ko.kya_add_cd ASC, ko.kya_address1 ASC, ko.reg_date ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_ADDRESS_DESC*/ORDER BY ko.kya_post_no1 DESC, ko.kya_add_cd DESC, ko.kya_address1 DESC, ko.reg_date ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/ORDER BY mko.mg_reg_date ASC, ko.reg_date ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_DESC*/ORDER BY mko.mg_reg_date DESC, ko.reg_date ASC/*END*/ " +
        "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
			)
	@Arguments( { "companyCd", "mgNo", "sortType", "dispCntFrom", "dispCnt" })
	public List<KokyakuDto> selectByMailMagazineWithMailAddressInvalid(int companyCd, int mgNo, String sortType, int dispCntFrom, int dispCnt);
	/**
	 * アンケートでの配信先顧客検索FROM以下
	 */
	public static final String SELECT_BY_ENQ_TMP_INDIVIDUAL =
            "from " +
            "kokyaku ko " +
            "left outer join send_enq_tmp_kokyaku tmp on (session_id = /*sessionId*/ and tmp.kokyaku_cd = ko.kokyaku_cd) " +
            "where " +
            "ko.kokyaku_cd is not null " +

            "/*IF skey.schKyaName!=null*/AND ((replace(replace( " +
            "translate(lower(ko.kya_name), 'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', 'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz') " +
            ", '　', ''), ' ', '') LIKE '%' || /*skey.schKyaName*/'顧客' || '%') " +
            "or (replace(replace(ko.kya_furigana, '　', ''), ' ', '') LIKE '%' || /*skey.schKyaName*/'aaa' || '%'))/*END*/ " +

            "/*IF skey.schKyaAddress!=null*/AND (GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) LIKE '%' || /*skey.schKyaAddress*/'西' || '%' )/*END*/ " +
            "/*IF skey.schKyaMailAddress!=null*/AND (ko.kya_mail_address LIKE '%' || /*skey.schKyaMailAddress*/'@' || '%')/*END*/ " +
            "/*IF skey.schKyaPostNo1!=null*/AND ( ko.kya_Post_No1 = /*skey.schKyaPostNo1*/'065' )/*END*/ " +
            "/*IF skey.schKyaBikou!=null*/AND (ko.kya_bikou LIKE '%' || /*skey.schKyaBikou*/'@' || '%')/*END*/ " +

            "/*IF skey.schCompanyCd!=null*/AND (ko.company_cd = /*skey.schCompanyCd*/1)/*END*/ " +
            "/*IF skey.maddNullExceptFlg==true*/AND (ko.kya_mail_address IS NOT NULL and ko.kya_mail_address != '')/*END*/ " +
            "/*IF skey.schKyaKbnMultiple!=null*/AND (ko.kya_kbn in /*skey.schKyaKbnMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaSexMultiple!=null*/AND (ko.kya_sex in /*skey.schKyaSexMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaNendaiMultiple!=null*/AND (ko.kya_nendai in /*skey.schKyaNendaiMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaAddCdMultiple!=null*/AND (ko.kya_add_cd in /*skey.schKyaAddCdMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaSyokugyoCdMultiple!=null*/AND (ko.kya_syokugyo_cd in /*skey.schKyaSyokugyoCdMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaGrpCdMultiple != null*/ " +
            "and exists ( " +
            			"SELECT " +
            				"kokyaku_cd " +
            			"FROM " +
            				"kokyaku_kanri_group_link kyagrp " +
            			"WHERE " +
            				"kokyaku_group_code in /*skey.schKyaGrpCdMultiple*/(1) and ko.kokyaku_cd = kyagrp.kokyaku_cd) " +
            "/*END*/ " +
            "/*IF skey.schMakKbnMultiple!=null*/AND (ko.mak_kbn in /*skey.schMakKbnMultiple*/(1))/*END*/ " +
            "/*IF kokyakuCdList != null*/and ko.kokyaku_cd in /*kokyakuCdList*/(1)/*END*/ ";

	/**
	 * アンケートでの配信先顧客検索 （検索画面で使用するため、顧客グループなどの検索条件を複数対応）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param date
	 * @return
	 */
	@Sql(
            "select " +
            "ko.company_cd as company_cd, " +
            "ko.kokyaku_cd as kokyaku_cd, " +
            "case " +
            "when tmp.kokyaku_cd is null and enq_flg then false " +
            "else true end as add_flg, " +
            "kya_mail_address, " +
            "enq_flg, " +
            "kya_name " + SELECT_BY_ENQ_TMP_INDIVIDUAL +
            "order by ko.kya_name " +
            "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
			)
	@Arguments( { "skey", "sessionId" , "dispCntFrom", "dispCnt"})
	public List<KokyakuDto> selectByEnqTmpIndividual(KokyakuSKey skey, String sessionId, int dispCntFrom, int dispCnt );

	/**
	 * アンケートでの配信先顧客検索 （検索画面で使用するため、顧客グループなどの検索条件を複数対応）（件数取得）
	 * @param companyCd
	 * @param officeCd
	 * @param date
	 * @return
	 */
	@Sql("select count(1) " + SELECT_BY_ENQ_TMP_INDIVIDUAL)
	@Arguments( { "skey", "sesssionId" })
	public int selectCountByEnqTmpIndividual(KokyakuSKey skey, String sessionId);

	/**
	 * 検索結果をアンケートテンポラリ配信リストへ登録
	 * @param companyCd
	 * @param officeCd
	 * @param date
	 * @return
	 */
	@Sql(
			"insert into send_enq_tmp_kokyaku (kokyaku_cd, reg_user, reg_date, upd_user, upd_date, session_id) " +
            "select " +
            "ko.kokyaku_cd, " +
            "/*userId*/, current_timestamp, /*userId*/, current_timestamp, " +
            "/*sessionId*/ " +
            SELECT_BY_ENQ_TMP_INDIVIDUAL +" and tmp.kokyaku_cd is null and ko.enq_flg = true "
			)
	@Arguments( { "skey", "sessionId", "userId"})
	public void insertTmpEnqIndividualByKokyaku(KokyakuSKey skey, String sessionId, String userId);

	/**
	 * アンケートメール個別指定配信顧客の件数取得
	 *
	 * @author ikemoto
	 * @return
	 */
	@Sql(
        "SELECT count(1) " +
        "FROM " +
        "send_enq_kokyaku senq INNER JOIN kokyaku ko ON senq.kokyaku_cd = ko.kokyaku_cd " +
        "WHERE " +
        "senq.company_cd = /*companyCd*/ and senq.enq_no = /*enqNo*/4 " +
        "/*IF maddNullExceptFlg==true*/AND (ko.kya_mail_address IS NOT NULL)/*END*/ " +
        "/*IF schEnqFlg=='true' */AND (ko.enq_flg IS TRUE)/*END*/ " +
        "/*IF schEnqFlg=='false' */AND (ko.enq_flg IS FALSE)/*END*/"
			)
	@Arguments( { "companyCd", "enqNo", "maddNullExceptFlg", "schEnqFlg" })
	public int selSenqIndividualKokyakuCnt(Integer companyCd, Integer enqNo, boolean maddNullExceptFlg, String schEnqFlg);

	/**
	 * 宛名印刷対象除外顧客検索SQL(住所が入力されていない顧客は対象外)
	 */
	public static final String SELECT_LETTER_TMP_INDIVIDUAL_EXCLUDE_KOKYAKU =
						"SELECT " +
						"ko.kokyaku_cd " +
						"FROM " +
						"kokyaku ko " +
						"WHERE " +
						"(ko.kokyaku_cd is not null AND ko.dm_address_kbn is null or ko.dm_address_kbn = '1') AND " +
						"((ko.kya_address1 is null AND ko.kya_address2 is null AND ko.kya_address3 is null)  " +
						"OR (ko.kya_address1  ='' AND ko.kya_address2  ='' AND ko.kya_address3  ='')) " +
						"/*IF skey.kyaDmFlg*/AND (ko.kya_dm_flg = true)/*END*/ " +
						"/*IF skey.schCompanyCd!=null*/AND (ko.company_cd = /*skey.schCompanyCd*/1)/*END*/ " +
						"UNION " +
						"SELECT " +
						"ko.kokyaku_cd " +
						"FROM " +
						"kokyaku ko " +
						"WHERE " +
						"(ko.kokyaku_cd is not null AND ko.dm_address_kbn = '2') AND " +
						"((ko.kya_kinmu_saki_add1 is null AND ko.kya_kinmu_saki_add2 is null AND ko.kya_kinmu_saki_add3 is null) " +
						"OR (ko.kya_kinmu_saki_add1  ='' AND ko.kya_kinmu_saki_add2  ='' AND ko.kya_kinmu_saki_add3  ='')) " +
						"/*IF skey.kyaDmFlg*/AND (ko.kya_dm_flg = true)/*END*/ " +
						"/*IF skey.schCompanyCd!=null*/AND (ko.company_cd = /*skey.schCompanyCd*/1)/*END*/ " ;

	/**
	 * アンケートでの配信先顧客検索FROM以下
	 */
	public static final String SELECT_BY_LETTER_TMP_INDIVIDUAL =
            "from " +
            "kokyaku ko " +

			//会員ランク
		"	/*IF skey.memberRankEnableFlg*/ " +
				"left outer join kokyaku_member_rank kmr on (kmr.company_cd = ko.company_cd and kmr.kokyaku_cd = ko.kokyaku_cd and kmr.delete_flag != true) " +
				"left outer join member_rank mr on (mr.company_cd = kmr.company_cd and mr.member_rank_cd = kmr.member_rank_cd) " +
		"	/*END*/ " +

            "	/*IF skey.schOfficeCd == null && skey.limitedDisplayKokyaku1 == true*/" + // 限定検索の条件：所属店舗が指定されておらず限定検索設定が有効の場合、顧客検索の対象をログインユーザーの所属店舗内に限定する
            "	INNER JOIN" +
                    " (" +
                     " SELECT DISTINCT" +
                            " kom.company_cd" +
                           ", kom.kokyaku_cd" +
                       " FROM kokyaku_office_mapping kom" +
                      " INNER JOIN tenpo_group_mapping tgm" +
                         " ON kom.company_cd = tgm.company_cd" +
                        " AND kom.office_cd = tgm.office_cd" +
                      " INNER JOIN hansoku_user usr" +
                         " ON tgm.company_cd = usr.company_cd" +
                        " AND tgm.tenpo_group_no = usr.tenpo_group_no" +
                      " WHERE usr.company_cd = /*skey.schCompanyCd*/" +
                        " AND usr.ha_user_id = /*skey.hansokuUserId*/" +
                    " ) ldk" +
                 " ON ko.company_cd = ldk.company_cd" +
                " AND ko.kokyaku_cd = ldk.kokyaku_cd" +
            "	/*END*/ " +

            "left outer join letter_tmp_individual tmp on (session_id = /*sessionId*/ and tmp.kokyaku_cd = ko.kokyaku_cd) " +
            "where " +
            "ko.kokyaku_cd is not null " +

            //会員ランク名
            "/*IF skey.memberRankCd !=null*/AND (kmr.member_rank_cd = /*skey.memberRankCd*/)/*END*/ " +
            //会員ランク 未設定
            "/*IF skey.memberRankUnsetFlg*/AND (kmr.member_rank_cd is null)/*END*/ " +

            //会員ランク 期限切れ間近のお知らせ
            "/*IF skey.memberRankNoticeFlg*/ " +
				"and mr.member_rank_limit_flg = true " +
				"and mr.member_rank_notice_day is not null " +
				"and kmr.rank_limit_end_date is not null " +
				"and to_char(cast(kmr.rank_limit_end_date as date)-mr.member_rank_notice_day, 'yyyymmdd') <= to_char(current_timestamp, 'yyyymmdd') " +
            "/*END*/ " +

            //日後に期限切れ
            "/*IF skey.memberRankLimitOverDay != null*/ " +
				"and mr.member_rank_limit_flg = true " +
				"and kmr.rank_limit_end_date is not null " +
				"and to_char(cast(kmr.rank_limit_end_date as date)-/*skey.memberRankLimitOverDay*/, 'yyyymmdd') <= to_char(current_timestamp, 'yyyymmdd') " +
            "/*END*/ " +

            "/*IF skey.schKyaName!=null*/AND ((replace(replace( " +
            "translate(lower(ko.kya_name), 'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', 'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz') " +
            ", '　', ''), ' ', '') LIKE '%' || /*skey.schKyaName*/'顧客' || '%') " +
            "or (replace(replace(ko.kya_furigana, '　', ''), ' ', '') LIKE '%' || /*skey.schKyaName*/'aaa' || '%'))/*END*/ " +

            "/*IF skey.schKyaAddress!=null*/AND (GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) LIKE '%' || /*skey.schKyaAddress*/'西' || '%' )/*END*/ " +
            "/*IF skey.schKyaMailAddress!=null*/AND (ko.kya_mail_address LIKE '%' || /*skey.schKyaMailAddress*/'@' || '%')/*END*/ " +
            "/*IF skey.schKyaPostNo1!=null*/AND ( ko.kya_Post_No1 = /*skey.schKyaPostNo1*/'065' )/*END*/ " +
            "/*IF skey.schKyaBikou!=null*/AND (ko.kya_bikou LIKE '%' || /*skey.schKyaBikou*/'@' || '%')/*END*/ " +

            "AND ko.kokyaku_cd not in (" + SELECT_LETTER_TMP_INDIVIDUAL_EXCLUDE_KOKYAKU  + ") " +
            "/*IF skey.kyaDmFlg*/AND (ko.kya_dm_flg = true)/*END*/ " +
            "/*IF skey.schCompanyCd!=null*/AND (ko.company_cd = /*skey.schCompanyCd*/1)/*END*/ " +
            "/*IF skey.schKyaKbnMultiple!=null*/AND (ko.kya_kbn in /*skey.schKyaKbnMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaSexMultiple!=null*/AND (ko.kya_sex in /*skey.schKyaSexMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaNendaiMultiple!=null*/AND (ko.kya_nendai in /*skey.schKyaNendaiMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaAddCdMultiple!=null*/AND (ko.kya_add_cd in /*skey.schKyaAddCdMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaSyokugyoCdMultiple!=null*/AND (ko.kya_syokugyo_cd in /*skey.schKyaSyokugyoCdMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaGrpCdMultiple != null*/ " +
            "and exists ( " +
            			"SELECT " +
            				"kokyaku_cd " +
            			"FROM " +
            				"kokyaku_kanri_group_link kyagrp " +
            			"WHERE " +
            				"kokyaku_group_code in /*skey.schKyaGrpCdMultiple*/(1) and ko.kokyaku_cd = kyagrp.kokyaku_cd) " +
            "/*END*/ " +

            "/*IF skey.schBirthdayMM != null*/AND cast( to_char( ko.kya_birthday, 'MM' ) as integer ) = /*skey.schBirthdayMM*//*END*/ " +
            "/*IF skey.newVisiterFlg*/AND ko.kya_kaiin_no IN ( " +
            	"SELECT sal_kaiin_no " +
            	"FROM sales " +
            	"WHERE company_cd = /*skey.schCompanyCd*/ " +
            	"AND sal_kaiin_no IS NOT null " +
            	"GROUP BY sal_kaiin_no " +
            	"HAVING to_char( min(sal_sales_date), 'yyyy/MM/dd' ) >= /*skey.schSalesTermSta*/ " +
            	"AND to_char( min(sal_sales_date), 'yyyy/MM/dd' ) <= /*skey.schSalesTermEnd*/ )" +
            "/*END*/" +
            "/*IF skey.schSalesTotalSta!=null || skey.schSalesTotalEnd!=null*/AND ko.kya_kaiin_no IN ( " +
            	"SELECT ko.kya_kaiin_no " +
            	"FROM kokyaku ko " +
            	"LEFT OUTER JOIN sales sal " +
            	"ON ko.kya_kaiin_no = sal.sal_kaiin_no " +
            	"AND ko.company_cd = sal.company_cd " +
            	"WHERE ko.company_cd = /*skey.schCompanyCd*/ " +
            	"AND sal.sal_kaiin_no IS NOT null " +
            	"/*IF skey.schSalesTermSta != null*/AND to_char( sal_sales_date, 'yyyy/MM/dd' ) >= /*skey.schSalesTermSta*//*END*/ " +
            	"/*IF skey.schSalesTermEnd != null*/AND to_char( sal_sales_date, 'yyyy/MM/dd' ) <= /*skey.schSalesTermEnd*//*END*/" +
            	"GROUP BY ko.kya_kaiin_no " +
            	"HAVING " +
            	"/*IF skey.schSalesTotalSta != null*/coalesce( sum(sal.sal_sale_proceeds), 0) >= (/*skey.schSalesTotalSta*/ * 10000) /*END*/ " +
            	"/*IF skey.schSalesTotalSta != null && skey.schSalesTotalEnd != null*/AND/*END*/ " +
            	"/*IF skey.schSalesTotalEnd != null*/ coalesce( sum(sal.sal_sale_proceeds), 0) <= (/*skey.schSalesTotalEnd*/ * 10000)/*END*/" +
            ")/*END*/ " +
            "/*IF skey.schGoodsId!=null*/AND ko.kya_kaiin_no IN ( SELECT distinct sal.sal_kaiin_no FROM sales sal JOIN sales_details sd ON sal.sales_no = sd.sales_no AND sd.company_cd = /*skey.schCompanyCd*/ WHERE sal.company_cd = /*skey.schCompanyCd*/ AND sal.sal_kaiin_no IS NOT null AND sd.sad_goods_id = /*skey.schGoodsId*/ " +
            	"/*IF skey.schSalesTermSta != null*/AND to_char( sal.sal_sales_date, 'yyyy/MM/dd' ) >= /*skey.schSalesTermSta*//*END*/ " +
            	"/*IF skey.schSalesTermEnd != null*/AND to_char( sal.sal_sales_date, 'yyyy/MM/dd' ) <= /*skey.schSalesTermEnd*/ AND sal.company_cd = /*skey.schCompanyCd*/ /*END*/" +
            ")/*END*/ " +
            "/*IF skey.schKyaLastPurchaseDateFrom!=null || skey.schKyaLastPurchaseDateTo!=null*/AND ko.kya_kaiin_no IN ( SELECT sal.sal_kaiin_no FROM sales sal WHERE sal.company_cd = /*skey.schCompanyCd*/ AND sal.sal_kaiin_no IS NOT null GROUP BY sal.sal_kaiin_no HAVING " +
            "	/*IF skey.schKyaLastPurchaseDateFrom != null*/to_char( max( sal.sal_sales_date ), 'yyyy/MM/dd') >= /*skey.schKyaLastPurchaseDateFrom*//*END*/ " +
            	"/*IF skey.schKyaLastPurchaseDateFrom != null && skey.schKyaLastPurchaseDateTo != null*/AND/*END*/ " +
            	"/*IF skey.schKyaLastPurchaseDateTo != null*/to_char( max( sal.sal_sales_date ), 'yyyy/MM/dd') <= /*skey.schKyaLastPurchaseDateTo*//*END*/ " +
            ")/*END*/ " +
            "/*IF skey.schOfficeCd!=null || skey.schSalesTantouCd!=null*/AND ko.kya_kaiin_no IN (" +
				"SELECT DISTINCT a_tbl.sal_kaiin_no \n" +
				"FROM sales a_tbl \n" +
				"WHERE a_tbl.company_cd = /*skey.schCompanyCd*/ \n" +
				"AND a_tbl.sal_kaiin_no IS NOT null \n" +
				"/*IF skey.schOfficeCd!=null*/ AND a_tbl.office_cd = CAST(/*skey.schOfficeCd*/ as integer) /*END*/" +
				"/*IF skey.schSalesTantouCd!=null*/ AND a_tbl.sal_ha_user_id = /*skey.schSalesTantouCd*/ /*END*/" +
				"/*IF skey.schSalesTermSta!=null*/ AND to_char(a_tbl.sal_sales_date, 'yyyy/MM/dd') >= /*skey.schSalesTermSta*/ /*END*/" +
				"/*IF skey.schSalesTermEnd!=null*/ AND to_char(a_tbl.sal_sales_date, 'yyyy/MM/dd') <= /*skey.schSalesTermEnd*/ /*END*/" +
            ")/*END*/ " +

            "/*IF skey.schMakKbnMultiple!=null*/AND (ko.mak_kbn in /*skey.schMakKbnMultiple*/(1))/*END*/ " +
            "/*IF skey.schKyaDouki!=null*/AND (ko.kya_douki = /*skey.schKyaDouki*/'0')/*END*/" +
            "/*IF skey.liveMembersFlg*/AND ko.kya_pass IS NOT NULL/*END*/ " +
			"/*IF skey.schCourseTicketsFlg*/ " + // コースチケット絞り込み条件
			"     AND ko.kya_kaiin_no IN ( "
				+ "SELECT course_tbl.kaiin_no "
				+ "FROM ( "
					+ "SELECT  "
						+ "sal.company_cd  "
						+ ",sal.office_cd  "
						+ ",sal.term_id "
						+ ",sal.sales_course_tickets_no "
						+ ",sal.kaiin_no "
						+ ",sal.limit_date "
						+ ",sal.total_round "
						+ ",sal_detail.used_cnt "
						+ ",CASE  WHEN sal.total_round - sal_detail.used_cnt >= 0  THEN sal.total_round - sal_detail.used_cnt  ELSE 0 END AS rest_cnt "
					+ "FROM  ( "
						+ "SELECT  "
							+ "company_cd "
							+ ",office_cd "
							+ ",term_id "
							+ ",sales_course_tickets_no "
							+ ",kaiin_no "
							+ ",limit_date "
							+ ",total_round "
						+ "FROM  sales_course_tickets "
						+ "WHERE company_cd = /*skey.schCompanyCd*/ "
						+ "AND delete_flag = 'false' "
						+ "AND kaiin_no IS NOT NULL "
						+ "AND ( to_char( limit_date , 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd') OR limit_date IS NULL ) ) sal  "
					+ "LEFT JOIN  ( "
						+ "SELECT "
							+ "company_cd, "
							+ "office_cd, term_id, "
							+ "sales_course_tickets_no, "
							+ "COUNT (CASE WHEN used_kbn = '1' THEN 1 ELSE NULL END) AS used_cnt "
						+ "FROM sales_course_tickets_details "
						+ "GROUP BY company_cd, office_cd, term_id, sales_course_tickets_no ) sal_detail "
					+ "ON sal.company_cd = sal_detail.company_cd "
					+ "AND sal.office_cd  = sal_detail.office_cd "
					+ "AND sal.term_id = sal_detail.term_id "
					+ "AND sal.sales_course_tickets_no = sal_detail.sales_course_tickets_no  "
					+ "GROUP BY  sal.company_cd  ,sal.office_cd  ,sal.term_id ,sal.sales_course_tickets_no ,sal.kaiin_no "
					+ ",sal.limit_date ,sal.total_round ,used_cnt ) course_tbl "
				+ "WHERE course_tbl.rest_cnt > 0 "
				+ "GROUP BY  course_tbl.company_cd ,course_tbl.kaiin_no "
				+ "/*IF skey.schCourseTicketsMultiFlg==false*/ HAVING count(course_tbl.kaiin_no) = 1 /*END*/ ) " +
		    "     AND ko.kya_kaiin_no IN ( "
		    	+ "SELECT course_tbl.kaiin_no "
		    	+ "FROM ( "
		    		+ "SELECT   "
		    			+ "sal.company_cd  "
		    			+ ",sal.office_cd  "
		    			+ ",sal.term_id "
		    			+ ",sal.sales_course_tickets_no "
		    			+ ",sal.kaiin_no "
		    			+ ",sal.limit_date "
		    			+ ",sal.total_round  "
		    			+ ",sal_detail.used_cnt  "
		    			+ ",CASE   WHEN sal.total_round - sal_detail.used_cnt >= 0   THEN sal.total_round - sal_detail.used_cnt   ELSE 0  END AS rest_cnt  "
		    		+ "FROM   (  "
		    			+ "SELECT   "
		    				+ "company_cd  "
		    				+ ",office_cd  "
		    				+ ",term_id  "
		    				+ ",sales_course_tickets_no  "
		    				+ ",kaiin_no  "
		    				+ ",limit_date  "
		    				+ ",total_round  "
		    			+ "FROM   sales_course_tickets  "
		    			+ "WHERE  company_cd  = /*skey.schCompanyCd*/  "
		    			+ "AND delete_flag = 'false'  "
		    			+ "AND kaiin_no IS NOT NULL  "
		    			+ "AND ( to_char( limit_date , 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd') OR limit_date IS NULL )  "
		    			+ "/*IF skey.schCourseTicketsLimit != null*/  "
	    				+ "AND limit_date IS NOT NULL  "
	    				+ "AND to_char( limit_date , 'yyyymmdd') <=   "
	    				+ "/*IF skey.schCourseTicketsLimit==1 */ to_char( current_timestamp + '1 months' , 'yyyymmdd' ) /*END*/  "
	    				+ "/*IF skey.schCourseTicketsLimit==2 */ to_char( current_timestamp + '2 months' , 'yyyymmdd' ) /*END*/  "
	    				+ "/*IF skey.schCourseTicketsLimit==3 */ to_char( current_timestamp + '3 months' , 'yyyymmdd' ) /*END*/  "
	    				+ "/*IF skey.schCourseTicketsLimit==4 */ to_char( current_timestamp + '3 days' , 'yyyymmdd' ) /*END*/  "
	    				+ "/*IF skey.schCourseTicketsLimit==5 */ to_char( current_timestamp + '7 days' , 'yyyymmdd' ) /*END*/  "
	    				+ "/*IF skey.schCourseTicketsLimit==6 */ to_char( current_timestamp + '14 days' , 'yyyymmdd' ) /*END*/  "
	    				+ "/*IF skey.schCourseTicketsLimit==7 */ to_char( current_timestamp + '21 days' , 'yyyymmdd' ) /*END*/  "
		    			+ "/*END*/  ) sal   "
		    		+ "LEFT JOIN   (  "
		    			+ "SELECT  "
		    				+ "company_cd,  "
		    				+ "office_cd,  "
		    				+ "term_id,  "
		    				+ "sales_course_tickets_no,  "
		    				+ "COUNT (CASE WHEN used_kbn = '1' THEN 1 ELSE NULL END) AS used_cnt  "
		    			+ "FROM  sales_course_tickets_details  "
		    			+ "GROUP BY  company_cd,  office_cd,  term_id,  sales_course_tickets_no  ) sal_detail  "
		    		+ "ON  sal.company_cd = sal_detail.company_cd  "
		    		+ "AND sal.office_cd  = sal_detail.office_cd  "
		    		+ "AND sal.term_id = sal_detail.term_id  "
		    		+ "AND sal.sales_course_tickets_no = sal_detail.sales_course_tickets_no  "
		    		+ "GROUP BY   sal.company_cd   ,sal.office_cd   ,sal.term_id  ,sal.sales_course_tickets_no  ,sal.kaiin_no  "
		    		+ ",sal.limit_date  ,sal.total_round  ,used_cnt  ) course_tbl  "
		    	+ "WHERE   course_tbl.rest_cnt <> 0  "
		    	+ "/*IF skey.schCourseTicketsRemnantCount != null*/  AND ( course_tbl.rest_cnt <= /*skey.schCourseTicketsRemnantCount*/'100')  /*END*/  "
		    	+ "GROUP BY  course_tbl.kaiin_no ) " +
		    "/*END*/ "+
			"/*IF skey.schChargeTicketsFlg*/ " + // チャージチケット絞り込み条件
			"     AND ko.kya_kaiin_no IN ( "
				+ "SELECT kaiin_no "
				+ "FROM sales_charge_tickets "
				+ "WHERE company_cd = /*skey.schCompanyCd*/ "
				+ "AND delete_flag = 'false' "
				+ "AND kaiin_no IS NOT NULL "
				+ "AND limit_date IS NOT NULL "
				+ "AND to_char( limit_date , 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd') "
				+ "AND ( total_available_price - total_used_price > 0 ) "
				+ "GROUP BY company_cd , kaiin_no "
				+ "/*IF skey.schChargeTicketsMultiFlg==false*/ HAVING count(kaiin_no) = 1/*END*/ ) " +
			"     AND ko.kya_kaiin_no IN ( "
				+ "SELECT kaiin_no "
				+ "FROM sales_charge_tickets "
				+ "WHERE company_cd = /*skey.schCompanyCd*/ "
				+ "AND delete_flag = 'false' "
				+ "AND kaiin_no IS NOT NULL "
				+ "AND total_available_price - total_used_price > 0 "
				+ "/*IF skey.schChargeTicketsLimit != null*/  "
				+ "AND limit_date IS NOT NULL  "
				+ "AND to_char( limit_date , 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd')   "
				+ "AND to_char( limit_date , 'yyyymmdd') <=   "
				+ "/*IF skey.schChargeTicketsLimit==1 */ to_char( current_timestamp + '1 months' , 'yyyymmdd' ) /*END*/  "
				+ "/*IF skey.schChargeTicketsLimit==2 */ to_char( current_timestamp + '2 months' , 'yyyymmdd' ) /*END*/  "
				+ "/*IF skey.schChargeTicketsLimit==3 */ to_char( current_timestamp + '3 months' , 'yyyymmdd' ) /*END*/  "
				+ "/*IF skey.schChargeTicketsLimit==4 */ to_char( current_timestamp + '3 days' , 'yyyymmdd' ) /*END*/  "
				+ "/*IF skey.schChargeTicketsLimit==5 */ to_char( current_timestamp + '7 days' , 'yyyymmdd' ) /*END*/  "
				+ "/*IF skey.schChargeTicketsLimit==6 */ to_char( current_timestamp + '14 days' , 'yyyymmdd' ) /*END*/  "
				+ "/*IF skey.schChargeTicketsLimit==7 */ to_char( current_timestamp + '21 days' , 'yyyymmdd' ) /*END*/  "
				+ "/*END*/  "
				+ "GROUP BY  kaiin_no ) " +
			"/*END*/ " +
			"/*IF kokyakuCdList != null*/and ko.kokyaku_cd in /*kokyakuCdList*/(1)/*END*/ ";

	/**
	 * 宛名での顧客検索 （検索画面で使用するため、読者グループ、顧客グループなどの検索条件を複数対応）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param date
	 * @return
	 */
	@Sql(
            "select " +
            "ko.company_cd as company_cd, " +
            "ko.kokyaku_cd as kokyaku_cd, " +
            "case " +
            "when tmp.kokyaku_cd is null then false " +
            "else true end as add_flg, " +
            "kya_mail_address, " +
            "coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2) AS kyaAddressDsp, " +
            "kya_name " + SELECT_BY_LETTER_TMP_INDIVIDUAL +
            "order by ko.kya_name " +
            "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
			)
	@Arguments( { "skey", "sessionId" , "dispCntFrom", "dispCnt"})
	public List<KokyakuDto> selectByLetterTmpIndividual(KokyakuSKey skey, String sessionId, int dispCntFrom, int dispCnt );


	/**
	 * 宛名検索結果をメルマガテンポラリ配信リストへ登録
	 * @param companyCd
	 * @param officeCd
	 * @param date
	 * @return
	 */
	@Sql(
			"insert into letter_tmp_individual (kokyaku_cd, reg_user, reg_date, upd_user, upd_date, session_id, selection_order) " +
            "select " +
            "ko.kokyaku_cd, " +
            "/*userId*/, current_timestamp, /*userId*/, current_timestamp, " +
            "/*sessionId*/ , " +
            "(SELECT COALESCE(MAX(selection_order),0) FROM letter_tmp_individual WHERE session_id = /*sessionId*/) + row_number() OVER(ORDER BY ko.kya_name ASC) " +
            SELECT_BY_LETTER_TMP_INDIVIDUAL +" and tmp.kokyaku_cd is null "
			)
	@Arguments( { "skey", "sessionId", "userId"})
	public void insertTmpLetterIndividualByKokyaku(KokyakuSKey skey, String sessionId, String userId);

	/**
	 * 宛名での顧客検索 （検索画面で使用するため、読者グループ、顧客グループなどの検索条件を複数対応）（件数取得）
	 * @return
	 */
	@Sql("select count(1) " + SELECT_BY_LETTER_TMP_INDIVIDUAL)
	@Arguments( { "skey", "sesssionId" })
	public int selectCountByLetterTmpIndividual(KokyakuSKey skey, String sessionId);

	/**
	 * 宛名での選択された顧客(来店動機、累計売上高、累計来店回数あり)
	 * 1件の顧客につき担当者用、代表者用の2レコード返す
	 *
	 * @return
	 */
	@Sql(
			"select * from " +
			"(select tmp.reg_date, '0' as kigyo_atena_kbn, ko.kya_name, ko.kokyaku_cd, ko.*, " +
			"coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2) AS kyaAddressDsp " +
			", CASE " +
				"WHEN ko.kya_pass is not null " +
				"THEN 0 " +
				"ELSE 1 " +
				"END as is_live_members, " +
			"chm.item_name as kya_douki_disp, " +
			"kvi.kvi_visit_count as kvi_visit_count, " +
			"CASE " +
				"WHEN kvi.kvi_visit_count is null " +
				"THEN 0 " +
				"ELSE 1 " +
				"END as kvi_visit_count_flag, " +
			"sal.total as total, " +
			"CASE " +
				"WHEN sal.total is null " +
				"THEN 0 " +
				"ELSE 1 " +
				"END as total_flag, " +
			"tmp.selection_order " +
			"from letter_tmp_individual tmp, kokyaku ko " +
			"LEFT OUTER JOIN c_hanyou_mast chm ON chm.company_cd = ko.company_cd AND chm.hanyou_cd = '0000000001' AND chm.item_cd = ko.kya_douki " +
			"LEFT OUTER JOIN ( " +
				"SELECT company_cd, kvi_kaiin_no, sum(kvi_visit_count) kvi_visit_count " +
				"FROM kokyaku_visit_info " +
				"WHERE company_cd = /*companyCd*/ " +
				"GROUP BY company_cd, kvi_kaiin_no " +
			") kvi ON kvi.company_cd = ko.company_cd AND kvi.kvi_kaiin_no = ko.kya_kaiin_no " +
			"LEFT OUTER JOIN ( " +
				"SELECT company_cd, sal_kaiin_no, sum(sal_total) total " +
				"FROM sales " +
				"WHERE company_cd = /*companyCd*/ " +
				"GROUP BY company_cd, sal_kaiin_no " +
			") sal ON sal.company_cd = ko.company_cd AND sal.sal_kaiin_no = ko.kya_kaiin_no " +
			"where " +
			"tmp.session_id = /*sessionId*/ " +
			"and ko.kokyaku_cd = tmp.kokyaku_cd " +
			"and ko.kya_tan_name is null and ko.kya_dai_name is null " +
			"union " +
			"select tmp.reg_date, '0' as kigyo_atena_kbn, ko.kya_name, ko.kokyaku_cd, ko.*, " +
			"coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2) AS kyaAddressDsp " +
			", CASE " +
				"WHEN ko.kya_pass is not null " +
				"THEN 0 " +
				"ELSE 1 " +
				"END as is_live_members, " +
			"chm.item_name as kya_douki_disp, " +
			"kvi.kvi_visit_count as kvi_visit_count, " +
			"CASE " +
				"WHEN kvi.kvi_visit_count is null " +
				"THEN 0 " +
				"ELSE 1 " +
				"END as kvi_visit_count_flag, " +
			"sal.total as total, " +
			"CASE " +
				"WHEN sal.total is null " +
				"THEN 0 " +
				"ELSE 1 " +
				"END as total_flag, " +
			"tmp.selection_order " +
			"from letter_tmp_individual tmp, kokyaku ko " +
			"LEFT OUTER JOIN c_hanyou_mast chm ON chm.company_cd = ko.company_cd AND chm.hanyou_cd = '0000000001' AND chm.item_cd = ko.kya_douki " +
			"LEFT OUTER JOIN ( " +
				"SELECT company_cd, kvi_kaiin_no, sum(kvi_visit_count) kvi_visit_count " +
				"FROM kokyaku_visit_info " +
				"WHERE company_cd = /*companyCd*/ " +
				"GROUP BY company_cd, kvi_kaiin_no " +
			") kvi ON kvi.company_cd = ko.company_cd AND kvi.kvi_kaiin_no = ko.kya_kaiin_no " +
			"LEFT OUTER JOIN ( " +
				"SELECT company_cd, sal_kaiin_no, sum(sal_total) total " +
				"FROM sales " +
				"WHERE company_cd = /*companyCd*/ " +
				"GROUP BY company_cd, sal_kaiin_no " +
			") sal ON sal.company_cd = ko.company_cd AND sal.sal_kaiin_no = ko.kya_kaiin_no " +
			"where " +
			"tmp.session_id = /*sessionId*/ " +
			"and ko.kokyaku_cd = tmp.kokyaku_cd " +
			"and ko.kya_tan_name is not null " +
			"union " +
			"select tmp.reg_date, '1' as kigyo_atena_kbn, ko.kya_name, ko.kokyaku_cd, ko.*, " +
			"coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2) AS kyaAddressDsp " +
			", CASE " +
				"WHEN ko.kya_pass is not null " +
				"THEN 0 " +
				"ELSE 1 " +
				"END as is_live_members, " +
			"chm.item_name as kya_douki_disp, " +
			"kvi.kvi_visit_count as kvi_visit_count, " +
			"CASE " +
				"WHEN kvi.kvi_visit_count is null " +
				"THEN 0 " +
				"ELSE 1 " +
				"END as kvi_visit_count_flag, " +
			"sal.total as total, " +
			"CASE " +
				"WHEN sal.total is null " +
				"THEN 0 " +
				"ELSE 1 " +
				"END as total_flag, " +
			"tmp.selection_order " +
			"from letter_tmp_individual tmp, kokyaku ko " +
			"LEFT OUTER JOIN c_hanyou_mast chm ON chm.company_cd = ko.company_cd AND chm.hanyou_cd = '0000000001' AND chm.item_cd = ko.kya_douki " +
			"LEFT OUTER JOIN ( " +
				"SELECT company_cd, kvi_kaiin_no, sum(kvi_visit_count) kvi_visit_count " +
				"FROM kokyaku_visit_info " +
				"WHERE company_cd = /*companyCd*/ " +
				"GROUP BY company_cd, kvi_kaiin_no " +
			") kvi ON kvi.company_cd = ko.company_cd AND kvi.kvi_kaiin_no = ko.kya_kaiin_no " +
			"LEFT OUTER JOIN ( " +
				"SELECT company_cd, sal_kaiin_no, sum(sal_total) total " +
				"FROM sales " +
				"WHERE company_cd = /*companyCd*/ " +
				"GROUP BY company_cd, sal_kaiin_no " +
			") sal ON sal.company_cd = ko.company_cd AND sal.sal_kaiin_no = ko.kya_kaiin_no " +
			"where " +
			"tmp.session_id = /*sessionId*/ " +
			"and ko.kokyaku_cd = tmp.kokyaku_cd " +
			"and ko.kya_dai_name is not null) t1 " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_KAIIN_NO_ASC*/order by kya_public_kaiin_no ASC, 1, 3, 4, 2 /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_KAIIN_NO_DESC*/order by kya_public_kaiin_no DESC, 1, 3, 4, 2 /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/order by 3 ASC, 1, kya_public_kaiin_no, 4, 2 /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/order by 3 DESC, 1, kya_public_kaiin_no, 4, 2 /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TOTAL_SALES_ASC*/ORDER BY total_flag ASC, total ASC, kya_public_kaiin_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TOTAL_SALES_DESC*/ORDER BY total_flag DESC, total DESC, kya_public_kaiin_no DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_VISIT_COUNT_ASC*/ORDER BY kvi_visit_count_flag ASC, kvi_visit_count ASC, kya_public_kaiin_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_VISIT_COUNT_DESC*/ORDER BY kvi_visit_count_flag DESC, kvi_visit_count DESC, kya_public_kaiin_no DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SELECTION_ORDER_ASC*/order by selection_order ASC, kya_public_kaiin_no ASC, 1, 3, 4, 2 /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SELECTION_ORDER_DESC*/order by selection_order DESC, kya_public_kaiin_no DESC, 1, 3, 4, 2 /*END*/ " +
            "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
			)
	@Arguments( { "sessionId" , "dispCntFrom", "dispCnt", "sortType", "companyCd"})
	public List<KokyakuDto> selecBy2RecordLetterWithCompanyCd(String sessionId, int dispCntFrom, int dispCnt, String sortType, int companyCd );

	/**
	 * 宛名での選択された顧客(来店動機、累計売上高、累計来店回数あり)
	 * 画面で「担当者＋代表者(様)※2部印刷」以外が選択された場合
	 * 1件の顧客につき１レコード返す
	 *
	 * @return
	 */
	@Sql(
			"select tmp.reg_date, ko.*, '0' as kigyo_atena_kbn, " +
			"coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2) AS kyaAddressDsp " +
			", CASE " +
				"WHEN ko.kya_pass is not null " +
				"THEN 0 " +
				"ELSE 1 " +
				"END as is_live_members, " +
			"chm.item_name as kya_douki_disp, " +
			"kvi.kvi_visit_count as kvi_visit_count, " +
			"CASE " +
				"WHEN kvi.kvi_visit_count is null " +
				"THEN 0 " +
				"ELSE 1 " +
				"END as kvi_visit_count_flag, " +
			"sal.total as total, " +
			"CASE " +
				"WHEN sal.total is null " +
				"THEN 0 " +
				"ELSE 1 " +
				"END as total_flag, " +
			"tmp.selection_order " +
			"from letter_tmp_individual tmp, kokyaku ko " +
			"LEFT OUTER JOIN c_hanyou_mast chm ON chm.company_cd = ko.company_cd AND chm.hanyou_cd = '0000000001' AND chm.item_cd = ko.kya_douki " +
			"LEFT OUTER JOIN ( " +
				"SELECT company_cd, kvi_kaiin_no, sum(kvi_visit_count) kvi_visit_count " +
				"FROM kokyaku_visit_info " +
				"WHERE company_cd = /*companyCd*/ " +
				"GROUP BY company_cd, kvi_kaiin_no " +
			") kvi ON kvi.company_cd = ko.company_cd AND kvi.kvi_kaiin_no = ko.kya_kaiin_no " +
			"LEFT OUTER JOIN ( " +
				"SELECT company_cd, sal_kaiin_no, sum(sal_total) total " +
				"FROM sales " +
				"WHERE company_cd = /*companyCd*/ " +
				"GROUP BY company_cd, sal_kaiin_no " +
			") sal ON sal.company_cd = ko.company_cd AND sal.sal_kaiin_no = ko.kya_kaiin_no " +
			"where " +
			"tmp.session_id = /*sessionId*/ " +
			"and ko.kokyaku_cd = tmp.kokyaku_cd " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_KAIIN_NO_ASC*/order by ko.kya_public_kaiin_no ASC, tmp.reg_date, ko.kya_name, ko.kokyaku_cd /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_KAIIN_NO_DESC*/order by ko.kya_public_kaiin_no DESC, tmp.reg_date, ko.kya_name, ko.kokyaku_cd /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/order by ko.kya_name ASC, tmp.reg_date, ko.kya_public_kaiin_no, ko.kokyaku_cd /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/order by ko.kya_name DESC, tmp.reg_date, ko.kya_public_kaiin_no, ko.kokyaku_cd /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TOTAL_SALES_ASC*/ORDER BY total_flag ASC, total ASC, kya_public_kaiin_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TOTAL_SALES_DESC*/ORDER BY total_flag DESC, total DESC, kya_public_kaiin_no DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_VISIT_COUNT_ASC*/ORDER BY kvi_visit_count_flag ASC, kvi_visit_count ASC, kya_public_kaiin_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_VISIT_COUNT_DESC*/ORDER BY kvi_visit_count_flag DESC, kvi_visit_count DESC, kya_public_kaiin_no DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SELECTION_ORDER_ASC*/order by tmp.selection_order ASC, ko.kya_public_kaiin_no ASC, tmp.reg_date, ko.kya_name, ko.kokyaku_cd /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SELECTION_ORDER_DESC*/order by tmp.selection_order DESC, ko.kya_public_kaiin_no DESC, tmp.reg_date, ko.kya_name, ko.kokyaku_cd /*END*/" +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
			)
	@Arguments( { "sessionId" , "dispCntFrom", "dispCnt", "sortType", "companyCd"})
	public List<KokyakuDto> selectBy1RecordLetterWithCompanyCd(String sessionId, int dispCntFrom, int dispCnt, String sortType, int companyCd);

	/**
	 * メルマガ/ステップメールフラグ送信一括更新
	 * @param companyCd
	 * @param sessionId
	 * @param mgFlg
	 * @param updUser
	 * @return
	 */
	@Sql("UPDATE" +
			" kokyaku" +
		" SET" +
			" mg_flg = /*mgFlg*/" +
			",upd_user = /*updUser*/" +
			",upd_date = CURRENT_TIMESTAMP" +
		" WHERE EXISTS(SELECT * FROM ko_atonece_tmp_individual WHERE kokyaku_cd = kokyaku.kokyaku_cd AND session_id = /*sessionId*/)" +
			" AND company_cd = /*companyCd*/")
	@Arguments( { "companyCd", "sessionId", "mgFlg", "updUser" } )
	public int updateMgFlgAtonece(Integer companyCd, String sessionId, boolean mgFlg, String updUser);

	/**
	 * アフターフォローメール送信フラグ一括更新
	 * @param companyCd 会社コード
	 * @param sessionId セッションID
	 * @param afmailFlg アフターフォローメール購読フラグ設定値
	 * @param updUser 更新ユーザ名
	 * @return 更新レコード数
	 */
	@Sql("UPDATE" +
			" kokyaku" +
		" SET" +
			" afmail_flg = /*afmailFlg*/" +
			",upd_user = /*updUser*/" +
			",upd_date = CURRENT_TIMESTAMP" +
		" WHERE EXISTS(SELECT * FROM ko_atonece_tmp_individual WHERE kokyaku_cd = kokyaku.kokyaku_cd AND session_id = /*sessionId*/)" +
			" AND company_cd = /*companyCd*/")
	@Arguments( { "companyCd", "sessionId", "afmailFlg", "updUser" } )
	public int updateAfmailFlgAtonece(Integer companyCd, String sessionId, boolean afmailFlg, String updUser);

	/**
	 * ニュースレター送信フラグ一括更新
	 * @param companyCd 会社コード
	 * @param sessionId セッションID
	 * @param nlmailFlg ニュースレター購読フラグ設定値
	 * @param updUser 更新ユーザ名
	 * @return 更新レコード数
	 */
	@Sql("UPDATE" +
			" kokyaku" +
		" SET" +
			" nlmail_flg = /*nlmailFlg*/" +
			",upd_user = /*updUser*/" +
			",upd_date = CURRENT_TIMESTAMP" +
		" WHERE EXISTS(SELECT * FROM ko_atonece_tmp_individual WHERE kokyaku_cd = kokyaku.kokyaku_cd AND session_id = /*sessionId*/)" +
			" AND company_cd = /*companyCd*/")
	@Arguments( { "companyCd", "sessionId", "nlmailFlg", "updUser" } )
	public int updateNlmailFlgAtonece(Integer companyCd, String sessionId, boolean nlmailFlg, String updUser);

	/**
	 * アンケート送信フラグ一括更新
	 * @param companyCd
	 * @param sessionId
	 * @param enqFlg
	 * @param updUser
	 * @return
	 */
	@Sql("UPDATE" +
			" kokyaku" +
		" SET" +
			" enq_flg = /*enqFlg*/" +
			",upd_user = /*updUser*/" +
			",upd_date = CURRENT_TIMESTAMP" +
		" WHERE EXISTS(SELECT * FROM ko_atonece_tmp_individual WHERE kokyaku_cd = kokyaku.kokyaku_cd AND session_id = /*sessionId*/)" +
			" AND company_cd = /*companyCd*/")
	@Arguments( {"companyCd", "sessionId", "enqFlg", "updUser"} )
	public int updateEnqFlgAtonece(Integer companyCd, String sessionId, boolean enqFlg, String updUser);


	/**
	 * 担当者一括更新
	 * @param companyCd
	 * @param sessionId
	 * @param kyaTantouCd
	 * @param updUser
	 * @return
	 */
	@Sql("UPDATE" +
			" kokyaku" +
		" SET" +
			" kya_tantou_cd = /*kyaTantouCd*/" +
			",upd_user = /*updUser*/" +
			",upd_date = CURRENT_TIMESTAMP" +
		" WHERE EXISTS(SELECT * FROM ko_atonece_tmp_individual WHERE kokyaku_cd = kokyaku.kokyaku_cd AND session_id = /*sessionId*/)" +
			" AND company_cd = /*companyCd*/")
	@Arguments( {"companyCd", "sessionId", "kyaTantouCd","updUser"} )
	public int updateKyaTantouCdAtonece(Integer companyCd, String sessionId, String kyaTantouCd, String updUser);

//	/**
//	 * 簡易登録フラグ一括更新
//	 * @param companyCd
//	 * @param sessionId
//	 * @param kyaSimpleRegFlg
//	 * @param updUser
//	 * @return
//	 */
//	@Sql("UPDATE" +
//			" kokyaku" +
//		" SET" +
//			" kya_simple_reg_flg = /*kyaSimpleRegFlg*/" +
//			",upd_user = /*updUser*/" +
//			",upd_date = CURRENT_TIMESTAMP" +
//		" WHERE EXISTS(SELECT * FROM ko_atonece_tmp_individual WHERE kokyaku_cd = kokyaku.kokyaku_cd AND session_id = /*sessionId*/)" +
//			" AND company_cd = /*companyCd*/")
//	@Arguments( {"companyCd", "sessionId", "kyaSimpleRegFlg","updUser"} )
//	public int updateKyaSimpleRegFlgAtonece(Integer companyCd, String sessionId, boolean kyaSimpleRegFlg, String updUser);


	/**
	 * 顧客シーケンスネクスト取得
	 * @return
	 */
	@Sql("SELECT NEXTVAL('kokyaku_kya_kaiin_no_seq') AS SEQ")
	public String getNextvalKyaKaiinNoSeq();

	/**
	 * 消費者区分の取得
	 *
	 * @param nendai
	 * @param sex
	 * @return
	 */
	@Sql(
			"select get_consumer_kbn(/*nendai*/, /*sex*/)"
			)
	@Arguments( { "nendai" , "sex"})
	public String getConsumerKbn(String nendai, String sex);

	/**
	 * 簡易登録顧客の削除猶予期間切れ顧客一覧を取得
	 * 本関数では以下の条件の顧客一覧を取得する
	 * ・簡易登録顧客である
	 * ・店舗のPOS端末から登録された顧客である(登録店舗コードがある)
	 * ・更新日時が削除猶期限よりも以前である(削除猶予期限は3ヶ月、半年、1年)
	 * ・売掛金が存在しない
	 * ・コースチケット・チャージチケットを購入していない
	 * @param companyCd
	 * @param officeCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT "+
			"    ko.* "+
			"FROM "+
			"    kokyaku ko "+
			"    LEFT JOIN "+ // 売掛金検索
			"        ( SELECT "+
			"	       company_cd "+
			"	     , office_cd "+
			"	     , kaiin_no "+
			"	  FROM "+
			"	      hire_purchase "+
			"	  WHERE  "+
			"	      delete_flg = false "+
			"	  GROUP BY  "+
			"	       company_cd "+
			"	     , office_cd "+
			"	     , kaiin_no  "+
			"	 ) AS hire "+
			"    ON "+
			"        hire.company_cd=ko.company_cd "+
			"    AND hire.office_cd=ko.kya_reg_office_cd "+
			"    AND hire.kaiin_no = ko.kya_kaiin_no "+
			"    LEFT JOIN "+  // コースチケット
			"        (  "+
			"            SELECT "+
			"                company_cd "+
			"              , office_cd "+
			"              , kaiin_no "+
			"            FROM "+
			"               sales_course_tickets "+
			"            WHERE "+
			"               delete_flag = false "+
			"            GROUP BY "+
			"                company_cd "+
			"              , office_cd "+
			"              , kaiin_no "+
			"         ) AS sal_course "+
			"    ON "+
			"        sal_course.company_cd=ko.company_cd "+
			"    AND sal_course.office_cd=ko.kya_reg_office_cd "+
			"    AND sal_course.kaiin_no = ko.kya_kaiin_no   "+
			"    LEFT JOIN "+  // チャージチケット
			"        (  "+
			"            SELECT "+
			"                company_cd "+
			"              , office_cd "+
			"              , kaiin_no "+
			"            FROM "+
			"               sales_charge_tickets "+
			"            WHERE "+
			"               delete_flag = false "+
			"            GROUP BY "+
			"                company_cd "+
			"              , office_cd "+
			"              , kaiin_no "+
			"         ) AS sal_charge "+
			"    ON "+
			"        sal_charge.company_cd=ko.company_cd "+
			"    AND sal_charge.office_cd=ko.kya_reg_office_cd "+
			"    AND sal_charge.kaiin_no = ko.kya_kaiin_no "+
			"WHERE  "+
			"  ko.company_cd=/*companyCd*/ "+
			"  AND ko.kya_reg_office_cd=/*officeCd*/ "+ // 顧客登録店舗が合致する
			"  AND ko.kya_simple_reg_flg = true "+      // 簡易登録ユーザ
			"  AND hire.kaiin_no IS NULL       "+       // 売掛金無し
			"  AND sal_course.kaiin_no IS NULL "+       // コースチケット購入無し
			"  AND sal_charge.kaiin_no IS NULL "+       // チャージチケット購入無し
			"  AND upd_date < " +                       // 更新日から削除猶予期間よりも古いユーザ
			"      /*IF kyaDelGracePeriodKbn==0*/ CAST( TO_CHAR( CURRENT_TIMESTAMP + '-3 months'  , 'yyyy-mm-dd') AS DATE)/*END*/ " +
			"      /*IF kyaDelGracePeriodKbn==1*/ CAST( TO_CHAR( CURRENT_TIMESTAMP + '-6 months'  , 'yyyy-mm-dd') AS DATE)/*END*/ " +
			"      /*IF kyaDelGracePeriodKbn==2*/ CAST( TO_CHAR( CURRENT_TIMESTAMP + '-12 months' , 'yyyy-mm-dd') AS DATE)/*END*/ "
		)
	@Arguments( {"companyCd", "officeCd", "kyaDelGracePeriodKbn"} )
	public List<KokyakuDto> selectByKyaSimpleRegDeleteKokyakuList( Integer companyCd , Integer officeCd , String kyaDelGracePeriodKbn );

	/**
	 * PKEY項目によるデータ取得
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
			"SELECT kokyaku_cd, kya_name, kya_kaiin_no " +
			"FROM " +
				"KOKYAKU " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				" and kokyaku_cd = /*kokyakuCd*/ "
			)
	@Arguments( { "companyCd", "kokyakuCd" })
	public KokyakuDto selectSimpleById(Integer companyCd, Integer kokyakuCd);

	/**
	 * レセコン連携用顧客コード更新
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql("UPDATE" +
			" kokyaku" +
		" SET" +
			" kya_primary_kokyaku_cd = HOST(inet_server_addr()) || '-' || TEXT(kokyaku_cd) " +
		" WHERE company_cd = /*companyCd*/ " +
		"   AND kokyaku_cd = /*kokyakuCd*/ ")
	@Arguments( { "companyCd", "kokyakuCd" } )
	public int updateForKyaPrimaryKokyakuCd(Integer companyCd, Integer kokyakuCd);

	/**
	 * メールアドレスの顧客が存在するか？
	 * @param companyCd
	 * @param kyaMailAddress
	 * @param notKokyakuCd
	 * @return
	 */
	@Sql(	"SELECT EXISTS(" +
				"SELECT " +
					"* " +
				"FROM " +
					"kokyaku " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND kya_mail_address = /*kyaMailAddress*/ " +
					"/*IF notKokyakuCd != null*/AND NOT kokyaku_cd = /*notKokyakuCd*//*END*/ " +
			") ")
	@Arguments({"companyCd", "kyaMailAddress", "notKokyakuCd"})
	public boolean isExistsKyaMailAddress(Integer companyCd, String kyaMailAddress, Integer notKokyakuCd);

	/**
	 * 会計データ移行の顧客一覧の件数
	 * @param companyCd
	 * @param kyaName
	 * @param kyaKaiinNo
	 * @param kyaTel
	 * @return
	 */
	@Sql(	"SELECT " +
				"count(1) " +
			"FROM " +
				"kokyaku k " +
			"WHERE " +
				"k.company_cd = /*companyCd*/ " +
				"/*IF kyaName != null*/AND ((replace(replace( " +
				"translate(lower(k.kya_name), 'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', 'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz') " +
				", '　', ''), ' ', '') LIKE '%' || /*kyaName*/'a' || '%') " +
				"or (replace(replace(lower(k.kya_furigana), '　', ''), ' ', '') LIKE '%' || /*kyaName*/'a' || '%'))/*END*/ " +
				"/*IF kyaKaiinNo != null*/AND (k.kya_public_kaiin_no LIKE /*kyaKaiinNo*/'1' || '%')/*END*/ " +
				"/*IF kyaTel != null*/AND ( replace(k.kya_tel1, '-', '') like /*kyaTel*/ || '%' or replace(k.kya_m_tel1, '-', '') like /*kyaTel*/ || '%')/*END*/ ")
	@Arguments({"companyCd", "kyaName", "kyaKaiinNo", "kyaTel"})
	public int selectCountKokyakuSalesMigration(Integer companyCd, String kyaName, String kyaKaiinNo, String kyaTel);

	/**
	 * 会計データ移行の顧客一覧
	 * @param companyCd
	 * @param kyaName
	 * @param kyaKaiinNo
	 * @param kyaTel
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(	"SELECT " +
				"k.*, " +
				"CASE WHEN k.kya_name = 'null　null' THEN '' ELSE k.kya_name END AS kyaNameDsp, " +
				"CASE WHEN k.kya_kbn = '1' THEN true ELSE false END AS kojinFlg, " +
				"CASE WHEN 20 < CHAR_LENGTH( k.kya_mail_address ) THEN SUBSTR( k.kya_mail_address,1,20) || '...' ELSE k.kya_mail_address END AS kyaCutMailAddressDsp, " +
				"coalesce(null, '〒' || k.kya_post_no1 || ' ', '') || GET_ADDRESS(k.kya_add_cd, k.kya_address1, k.kya_address2, k.kya_address3) AS kyaAddressDsp, " +
				"CASE " +
					"WHEN 25 < CHAR_LENGTH(coalesce(null, '〒' || k.kya_post_no1 || ' ', '') || GET_ADDRESS(k.kya_add_cd, k.kya_address1, k.kya_address2, k.kya_address3)) THEN " +
						"SUBSTR(coalesce(null, '〒' || k.kya_post_no1 || ' ', '') || GET_ADDRESS(k.kya_add_cd, k.kya_address1, k.kya_address2, k.kya_address3),1,25) || '...' " +
					"ELSE " +
						"coalesce(null, '〒' || k.kya_post_no1 || ' ', '') || GET_ADDRESS(k.kya_add_cd, k.kya_address1, k.kya_address2, k.kya_address3) " +
				"END AS kyaCutAddressDsp, " +
				"k.kya_tel1 AS kyaTelDsp " +
			"FROM " +
				"kokyaku k " +
			"WHERE " +
				"k.company_cd = /*companyCd*/ " +
				"/*IF kyaName != null*/AND ((replace(replace( " +
				"translate(lower(k.kya_name), 'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', 'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz') " +
				", '　', ''), ' ', '') LIKE '%' || /*kyaName*/'a' || '%') " +
				"or (replace(replace(lower(k.kya_furigana), '　', ''), ' ', '') LIKE '%' || /*kyaName*/'a' || '%'))/*END*/ " +
				"/*IF kyaKaiinNo != null*/AND (k.kya_public_kaiin_no LIKE /*kyaKaiinNo*/'1' || '%')/*END*/ " +
				"/*IF kyaTel != null*/AND ( replace(k.kya_tel1, '-', '') like /*kyaTel*/ || '%' or replace(k.kya_m_tel1, '-', '') like /*kyaTel*/ || '%')/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/ORDER BY k.reg_date ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_DESC*/ORDER BY k.reg_date DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LAST_PURCHASE_DATE_ASC*/ORDER BY k.kya_last_purchase_date ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LAST_PURCHASE_DATE_DESC*/ORDER BY k.kya_last_purchase_date DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY k.kya_furigana ASC, k.kya_name ASC, k.reg_date ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY k.kya_furigana DESC, k.kya_name DESC, k.reg_date DESC/*END*/ " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ ")
	@Arguments({"companyCd", "kyaName", "kyaKaiinNo", "kyaTel", "dispCntFrom", "dispCnt", "sortType"})
	public List<KokyakuDto> selectKokyakuSalesMigration(Integer companyCd, String kyaName, String kyaKaiinNo, String kyaTel, int dispCntFrom, int dispCnt, String sortType);

	/**
	 * 顧客の利用店舗のうち販促ユーザー所属外の店舗数をカウントする
	 * @param companyCd 会社コード
	 * @param kokyakuCd 顧客コード
	 * @param haUserId 販促ユーザーＩＤ
	 * @return  顧客の利用店舗のうち販促ユーザー所属外の店舗数
	 */
	@Sql(
			" SELECT COUNT(kom.office_cd)"
		  +   " FROM kokyaku_office_mapping kom"
		  +  " WHERE kokyaku_cd = /*kokyakuCd*/"
		  +    " AND company_cd = /*companyCd*/"
		  +    " AND NOT EXISTS"
		  +            " ( SELECT 1"
		  +                " FROM tenpo_group_mapping tgm"
		  +               " INNER JOIN hansoku_user usr"
		  +                  " ON tgm.company_cd = usr.company_cd"
		  +                 " AND tgm.tenpo_group_no = usr.tenpo_group_no"
		  +               " WHERE tgm.company_cd = kom.company_cd"
		  +                 " AND tgm.office_cd  = kom.office_cd"
		  +                 " AND usr.ha_user_id = /*haUserId*/"
		  +            " )"
		)
	@Arguments({"companyCd", "kokyakuCd", "haUserId"})
	public int countOutsideOfficeOfUser(Integer companyCd, Integer kokyakuCd, String haUserId);

	/**
	 * 顧客コードと生年月日と店舗コードによる検索
	 * @param companyCd
	 * @param kyaKaiinNo
	 * @param kyaPass
	 * @return
	 */
	@Sql(
		" SELECT " +
		"     * " +
		" FROM " +
		"     kokyaku k1 " +
		" WHERE " +
		"     k1.company_cd = /*companyCd*/ " +
		" AND k1.kokyaku_cd = /*kokyakuCd*/ " +
		" AND to_char(k1.kya_birthday, 'yyyymmdd') = /*birthday*/ " +
		" AND EXISTS( " +
		"         SELECT " +
		"             'X' " +
		"         FROM " +
		"             kokyaku_office_mapping kom1 " +
		"         WHERE " +
		"             kom1.office_cd = /*tenpoCd*/ " +
		"         AND k1.company_cd = kom1.company_cd " +
		"         AND k1.kokyaku_cd = kom1.kokyaku_cd " +
		"     ) "
			)
	@Arguments( { "companyCd", "kokyakuCd", "birthday", "tenpoCd" })
	public KokyakuDto selectMemberCertificationData( Integer companyCd, Integer kokyakuCd, String birthday, Integer tenpoCd);

	/**
	 * 顧客コードで取得
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
		"select " +
		"company_cd, " +
		"kya_name, " +
		"kya_mail_address, " +
		"kya_pass, " +
		"kya_my_tenpo " +
		"from kokyaku where kokyaku_cd = /*kokyakuCd*/"
		)
	@Arguments( { "kokyakuCd" })
	public KokyakuDto selectMailaddressByKokyakuCd(Integer kokyakuCd);

	/**
	 * 他社レセコン連携項目の更新
	 *
	 * ※排他制御はかかりません。
	 */
	@Sql(
		"update kokyaku set " +
		"kya_name = /*kokyakuDto.kyaName*/, " +
		"kya_furigana = /*kokyakuDto.kyaFurigana*/, " +
		"kya_name_sei = /*kokyakuDto.kyaNameSei*/, " +
		"kya_name_mei = /*kokyakuDto.kyaNameMei*/, " +
		"kya_sex = /*kokyakuDto.kyaSex*/, " +
		"kya_birthday = /*kokyakuDto.kyaBirthday*/, " +
		"kya_post_no1 = /*kokyakuDto.kyaPostNo1*/, " +
		"kya_add_cd = /*kokyakuDto.kyaAddCd*/, " +
		"kya_address1 = /*kokyakuDto.kyaAddress1*/, " +
		"kya_address2 = /*kokyakuDto.kyaAddress2*/, " +
		"kya_address3 = /*kokyakuDto.kyaAddress3*/, " +
		"kya_tel1 = /*kokyakuDto.kyaTel1*/, " +
		"kya_m_tel1 = /*kokyakuDto.kyaMTel1*/, " +
		"kya_mail_address = /*kokyakuDto.kyaMailAddress*/, " +
		"mak_kbn = /*kokyakuDto.makKbn*/, " +
		"kya_dm_flg = /*kokyakuDto.kyaDmFlg*/, " +
		"upd_user = /*kokyakuDto.updUser*/, " +
		"upd_date = /*kokyakuDto.timestamp*/ " +
		"where " +
		"company_cd = /*kokyakuDto.companyCd*/ " +
		"and kokyaku_cd = /*kokyakuDto.kokyakuCd*/"
		)
	@Arguments( {"kokyakuDto"})
	public int updateRezeptColumn(KokyakuDto kokyakuDto);

	/**
	 * 顧客コードにより削除
	 *
	 * ※排他制御はかかりません。
	 */
	@Sql(
		"delete from kokyaku where company_cd = /*companyCd*/ and kokyaku_cd = /*kokyakuCd*/"
		)
	@Arguments( {"companyCd", "kokyakuCd"})
	public int deleteByKokyakuCd(Integer companyCd, Integer kokyakuCd);

	/**
	 * LMアプリ使用可能フラグ取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"coalesce( " +
					"( " +
						"SELECT " +
							"lm_app_use_flag " +
						"FROM " +
							"kokyaku " +
						"WHERE " +
							"company_cd = /*companyCd*/ " +
							"AND kokyaku_cd = /*kokyakuCd*/ " +
					"), " +
				"false ) ")
	@Arguments({"companyCd", "kokyakuCd"})
	public boolean isLmAppUseFlag(Integer companyCd, Integer kokyakuCd);

	/**
	 * LMアプリ使用可能フラグ更新
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(	"UPDATE " +
				"kokyaku " +
			"SET " +
				"lm_app_use_flag = /*lmAppUseFlag*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ "
		)
	@Arguments({"companyCd", "kokyakuCd", "lmAppUseFlag"})
	public boolean updateLmAppUseFlag(Integer companyCd, Integer kokyakuCd, boolean lmAppUseFlag);

	//SQL for getting the interview questions and the answers

	/**
	 * 会計データ移行の顧客一覧
	 * @param companyCd
	 * @param fromDate
	 * @param toDate
	 * @param separator
	 * @param dispCntFrom
	 * @param dispCnt
	 * @author Amit
	 * @return
	 */
	@Sql("select  "
			+ "k.kokyaku_cd, "
			+ "k.kya_name, "
			+ "k.company_cd, "
			+ "coalesce(to_char(max(isa2.upd_date),'YYYY/MM/DD HH24:MI:SS')::text,'') as lastInputDateString, "
			+ "coalesce(string_agg(distinct(kom.office_cd)::text,/*separator*/),'') as officeCds, "
			+ "coalesce(string_agg(distinct(o.of_name)::text,/*separator*/),'') as officeNames, "
			+ "(select json_agg(to_json(iaa.*)) "
			+ "from (select "
			+ "isq.interview_sheet_question_cd::text as q_cd, "
			+ "question_text as q_text,  "
			+ "coalesce(string_agg(isa.interview_sheet_choices_cd::text, /*separator*/),'') as answerChoiceCds, "
			+ "(case "
			+ "	when coalesce(string_agg(isc.choices_text::text,/*separator*/),'') = '' then coalesce(isa.choices_text_free_answer,'') "
			+ "	else coalesce(string_agg(isc.choices_text::text,/*separator*/),'') "
			+ "end) as answerChoiceTexts   "
			+ "from interview_sheet_answer isa   "
			+ "left join interview_sheet_question isq  on isq.interview_sheet_question_cd = isa.interview_sheet_question_cd "
			+ "left join interview_sheet_choices isc on isc.interview_sheet_choices_cd  = isa.interview_sheet_choices_cd "
			+ "where isa.kokyaku_cd = k.kokyaku_cd "
			+ "group by isq.interview_sheet_question_cd, isq.question_text,isa.choices_text_free_answer "
			+ "having DATE_TRUNC('day', max(isa.upd_date)) BETWEEN /*fromDate*/ AND /*toDate*/) as iaa) as interviewAnswerJSON "
			+ "from kokyaku k "
			+ "inner join interview_sheet_answer isa2 on isa2.kokyaku_cd = k.kokyaku_cd "
			+ "inner join company c on c.company_cd  = k.company_cd "
			+ "left join kokyaku_office_mapping kom on kom.kokyaku_cd  = k.kokyaku_cd "
			+ "left join office o on o.office_cd = kom.office_cd "
			+ "where isa2.delete_flg = false and "
			+ "isa2.company_cd = /*companyCd*/ "
			+ "group by k.kokyaku_cd "
			+ "having DATE_TRUNC('day',max(isa2.upd_date)) BETWEEN /*fromDate*/ AND /*toDate*/ "
			+ "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({"companyCd", "fromDate", "toDate", "separator", "dispCntFrom","dispCnt"})
	public List<KokyakuDto> getKokyakuInterviewAnswerSheetForCSVExport(Integer companyCd, String fromDate, String toDate,String separator,Integer dispCntFrom, Integer dispCnt);

}

