/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.KokyakuLoginDto;

/**
 * 顧客マスタDao
 * @author matuda, T.Anzawa
 *
 */
@S2Dao(bean=KokyakuLoginDto.class)
public interface KokyakuLoginDao {

	/**
	 * @return
	 */
	public List<KokyakuLoginDto> selectAll();

	/**
	 * 会社コード内の全顧客データ取得
	 * @param companyCd
	 * @return
	 */
	@Arguments( { "company_cd" })
	public List<KokyakuLoginDto> selectAllByCompanyCd( Integer companyCd );

	/**
	 * 職業コードによるデータ取得
	 * @param syokugyoCd
	 * @return
	 */
	@Arguments( { "kya_syokugyo_cd" })
	public List<KokyakuLoginDto> selectBySyokugyoCd(String syokugyoCd);
	/**
	 * 業種コードによるデータ取得
	 * @param gyosyuCd
	 * @return
	 */
	@Arguments( { "kya_gyosyu_cd" })
	public List<KokyakuLoginDto> selectByGyosyuCd(String gyosyuCd);

	/**
	 * 顧客名による検索
	 * @param companyCd
	 * @param kyaName
	 * @param kyaKbn
	 * @return
	 */
	@Arguments( { "company_cd","kya_name","kya_kbn" })
	public List<KokyakuLoginDto> selectByKyaName( Integer companyCd, String kyaName, String kyaKbn);

	/**
	 * メールアドレによる検索
	 * @param companyCd
	 * @param chkKyaMailAddress
	 * @return
	 */
	@Arguments( { "company_cd","kya_mail_address" })
	public List<KokyakuLoginDto> selectByKyaMailAddress( Integer companyCd, String chkKyaMailAddress );

	/**
	 * 会員番号による検索
	 * @param companyCd
	 * @param kyaKaiinNo
	 * @return
	 */
	@Arguments( { "company_cd","kya_kaiin_no" })
	public List<KokyakuLoginDto> selectByKyaKaiinNo( Integer companyCd, String kyaKaiinNo );

	/**
	 * 会員番号と会員NOによる検索
	 * @param companyCd
	 * @param kyaKaiinNo
	 * @return
	 */
	@Arguments( { "company_cd","kokyaku_cd" })
	public KokyakuLoginDto selectByCoKyaNo( Integer companyCd, Integer kokyakuCd );

	/**
	 * 会員番号と会員NOとパスワードによる検索
	 * @param companyCd
	 * @param kyaKaiinNo
	 * @param kyaPass
	 * @return
	 */
	@Arguments( { "company_cd","kokyaku_cd","kya_pass" })
	public KokyakuLoginDto selectByCoKyaPass( Integer companyCd, Integer kokyakuCd,String kyaPass );

	/**
	 * 顧客コードによる顧客情報検索
	 * @author fukuie
	 * @param kokyakuCd
	 * @return
	 */
	@Arguments( { "kokyaku_cd"})
	public KokyakuLoginDto selectByKokyakuCd(Integer kokyakuCd);

	/**
	 * PKEY項目によるデータ取得
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"GET_ADDRESS(kya_add_cd, kya_address1, kya_address2, kya_address3) AS kyaAddressDsp, " +
				"CASE WHEN 20 < CHAR_LENGTH(GET_ADDRESS(kya_add_cd, kya_address1, kya_address2, kya_address3)) THEN SUBSTR(GET_ADDRESS(kya_add_cd, kya_address1, kya_address2, kya_address3),1,20) || '...' ELSE GET_ADDRESS(kya_add_cd, kya_address1, kya_address2, kya_address3) END AS kyaCutAddressDsp, " +
				"GET_ITEM_NAME(/* HmConst.HCD_SEX_CD*/'0000000006', kya_sex )  AS kyaSexDsp " +
			"FROM " +
				"KOKYAKU " +
			"WHERE " +
				"kokyaku_cd = /*kokyakuCd*/ "
			)
	@Arguments( { "kokyaku_cd" })
	public KokyakuLoginDto selectById(Integer kokyakuCd);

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
	 * 会社コード、メールアドレスにて検索し更新日付で降順ソートする
	 * @param companyCd
	 * @param kyaMailAddress
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"KOKYAKU " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND kya_mail_address = /*kyaMailAddress*/ " +
				"ORDER BY upd_date DESC"
			)
	@Arguments( { "companyCd","kyaMailAddress" })
	public List<KokyakuLoginDto> selectByCompanyCdMailAddressOrderUpd( Integer companyCd, String kyaMailAddress );

	/**
	 * 会社コード、メールアドレスの該当件数取得
	 * @param companyCd
	 * @param kyaMailAddress
	 * @return
	 */
	@Sql(
			"SELECT " +
				"COUNT(*) " +
			"FROM " +
				"KOKYAKU " +
			"WHERE " +
				"company_cd = /*companyCd*/ AND kya_mail_address = /*kyaMailAddress*/ "
			)
	@Arguments( { "companyCd","kyaMailAddress" })
	public int selectByCompanyCdMailAddressCount( Integer companyCd, String kyaMailAddress );


	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("kokyakuCd")
	public int insert(KokyakuLoginDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(KokyakuLoginDto dto);

	/**
	 * メルマガフラグの更新
	 * ※排他制御はかかりません。
	 */
	@Sql("UPDATE kokyaku SET mg_flg=/*mgFlg*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE kokyaku_cd=/*kokyakuCd*/")
	@Arguments( {"kokyakuCd", "mgFlg", "updUser"})
	public int updateMgFlg(Integer kokyakuCd, boolean mgFlg, String updUser);


	/**
	 * アンケート通知フラグの更新
	 * ※排他制御はかかりません。
	 */
	@Sql("UPDATE kokyaku SET enq_flg=/*enqFlg*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE kokyaku_cd=/*kokyakuCd*/")
	@Arguments( {"kokyakuCd", "enqFlg", "updUser"})
	public int updateEnqFlg(Integer kokyakuCd, boolean enqFlg, String updUser);

	/**
	 * 担当者コードの更新
	 * ※排他制御はかかりません。
	 */
	@Sql("UPDATE kokyaku SET kya_tantou_cd=/*kyaTantouCd*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE kokyaku_cd=/*kokyakuCd*/")
	@Arguments( {"kokyakuCd", "kyaTantouCd", "updUser"})
	public int updateKyaTantouCd(Integer kokyakuCd, String kyaTantouCd, String updUser);

	/**
	 * マイ店舗（オフィスコード）の更新
	 * ※排他制御はかかりません。
	 */
	@Sql("UPDATE kokyaku SET kya_my_tenpo=/*myTenpoOfficeCd*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE kokyaku_cd=/*kokyakuCd*/")
	@Arguments( {"kokyakuCd", "myTenpoOfficeCd", "updUser"})
	public int updateKyaMyTenpo(Integer kokyakuCd, Integer myTenpoOfficeCd, String updUser);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(KokyakuLoginDto dto);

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
	public KokyakuLoginDto selByMailAddress( Integer companyCd, String kyaMailAddress );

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
				"kokyaku.* " +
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
	public List<KokyakuLoginDto> selMailAddressNotNull( Integer companyCd, String kyaName, String kyaMailAddress, Integer kyaGrpCd, int dispCntFrom, int dispCnt);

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
	public List<KokyakuLoginDto> selByMailGroup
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

	/**
	 * 複数条件によるメールグループ単位の検索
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
				"/*IF kyaMailGrpCd != null*/AND kya_mail_grp_cd = /*kyaMailGrpCd*//*END*/ " +
				"/*IF kyaMailGrpCd == null*/AND kya_mail_grp_cd is null/*END*/ " +
				"/*IF kyaKbn != null*/AND kya_kbn = /*kyaKbn*//*END*/ " +
				"/*IF kyaName != null*/AND ( ( kya_name LIKE '%' || /*kyaName*/ || '%' ) OR ( kya_furigana LIKE '%' || /*kyaName*/ || '%' ) )/*END*/ " +
				"/*IF kyaAddCd != null*/AND kya_add_cd = /*kyaAddCd*//*END*/ " +
				"/*IF kyaTantouCdCond != null*/AND kya_tantou_cd = /*kyaTantouCdCond*//*END*/ " +
			"ORDER BY kya_name ASC, reg_date DESC "
			)
	@Arguments( { "cutAddressSize", "cutMailAddressSize", "companyCd", "kyaMailGrpCd", "kyaKbn",  "kyaName", "kyaAddCd", "kyaTantouCdCond" })
	public List<KokyakuLoginDto> selectByMultiple
	( Integer cutAddressSize, Integer cutMailAddressSize, Integer companyCd, Integer kyaMailGrpCd, String kyaKbn, String kyaName, String kyaAddCd, String kyaTantouCdCond );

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
//	public List<KokyakuLoginDto> selectByKashiMailGrp( Integer cutAddressSize, Integer cutMailAddressSize, Integer companyCd, Integer kyaMailGrpCd, String kashiraMoji );

	/**
	 * 会社コード・メールアドレスによる削除
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"kokyaku " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"kya_mail_address = /*kyaMailAddress*/ "
			)
	@Arguments( {"companyCd","kyaMailAddress"})
	public int deleteByMailAddress(Integer companyCd, String kyaMailAddress);

	/**
	 * 会社コード・会員番号による削除
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"kokyaku " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"kya_kaiin_no = /*kyaKaiinNo*/ "
			)
	@Arguments( {"companyCd","kyaKaiinNo"})
	public int deleteByKaiinNo(Integer companyCd, String kyaKaiinNo);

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
	public KokyakuLoginDto selectByKaiinNo(Integer companyCd, String kyaKaiinNo);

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

	/**
	 * 年代の更新
	 * @param companyCd		会社コード
	 * @param kokyakuCd		顧客コード
	 * @param kyaNendai		年代
	 * @return
	 * @author kakuta
	 */
	@Sql(
			"UPDATE " +
				"kokyaku " +
			"SET " +
				"kya_nendai = /*kyaNendai*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"kokyaku_cd = /*kokyakuCd*/ "
			)
	@Arguments({ "companyCd", "kokyakuCd", "kyaNendai"})
	public int updateKyaNendai( Integer companyCd, Integer kokyakuCd, String kyaNendai );

	/**
	 * メールアドレスによる検索
	 * @param dto
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"kokyaku " +
			"WHERE " +
				"kya_mail_address = /*chkKyaMailAddress*/ "
			)
	@Arguments( {"chkKyaMailAddress"})
	public List<KokyakuLoginDto> selectByMailAdress(String chkKyaMailAddress);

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
				"kya_mail_address = /*chkKyaMailAddress*/ "
			)
	@Arguments( {"chkKyaMailAddress"})
	public int updateErrCount(String chkKyaMailAddress);

	/**
	 * メール配信希望を無効にする
	 * @param dto
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"kokyaku " +
			"SET " +
				"mg_flg = false, enq_flg = false " +
			"WHERE " +
				"kokyaku_cd = /*kokyakuCd*/ "
			)
	@Arguments( { "kokyakuCd" })
	public int updateMailFlg(Integer kokyakuCd);

	/**
	 * RF値による検索
	 * @param dto
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"kokyaku " +
			"WHERE " +
				"kokyaku.company_cd = /*companyCd*/ AND " +
				"kokyaku.kya_mail_address IS NOT NULL " +
				"kokyaku.kya_last_purchase_date BETWEEN /*rDateTo*/ AND /*rDateFrom*/ AND " +
				"kokyaku.kya_kaiin_no " +
				"IN(SELECT " +
						"sales.sal_kaiin_no " +
					"FROM " +
						"sales " +
					"WHERE " +
						"sales.company_cd = /*companyCd*/ AND " +
						"sales.sal_returned_flg = '0' AND " +
						"sales.sal_sales_date BETWEEN /*fDateFrom*/ AND /*fDateTo*/ " +
					"GROUP BY " +
						"sales.sal_kaiin_no " +
					"HAVING " +
						"COUNT(DISTINCT(sales.sal_group_no)) BETWEEN /*fValueFrom*/ AND /*fValueTo*/" +
				")"

			)
	@Arguments( {"companyCd" , "rDateFrom" , "rDateTo" , "fValueFrom" , "fValueTo" , "fDateFrom" , "fDateTo"})
	public List<KokyakuLoginDto> selectByRfValue(Integer companyCd, Timestamp rDateFrom, Timestamp rDateTo, Integer fValueFrom, Integer fValueTo, Timestamp fDateFrom, Timestamp fDateTo);


	/**
	 * 顧客シーケンスネクスト取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('kokyaku_kya_kaiin_no_seq') AS SEQ")
	public String getCurrvalKyaKaiinNoSeq();

	/**
	 * 顧客シーケンスネクスト取得
	 * @return
	 */
	@Sql("SELECT NEXTVAL('kokyaku_kya_kaiin_no_seq') AS SEQ")
	public String getNextvalKyaKaiinNoSeq();
}

