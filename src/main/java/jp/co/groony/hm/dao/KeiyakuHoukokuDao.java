/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KeiyakuHoukokuDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 *
 * 契約報告テーブルDAO
 *
 * @author ootsubo
 *
 */
@S2Dao(bean=KeiyakuHoukokuDto.class)
public interface KeiyakuHoukokuDao {

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param khCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"kh.*, " +
				"GET_ITEM_NAME('" + HmConst.HCD_KH_SHIHARAI_KBN + "', kh.kh_shiharai_kbn) AS khShiharaiKbnName, " +
				"CASE " +
					"WHEN kh.co_app_accunt < 10 " +
					"THEN GET_ITEM_NAME('" + HmConst.HCD_APP_ACCUNT + "', cast( kh.co_app_accunt as varchar ) ) " +
					"ELSE cast( kh.co_app_accunt as varchar ) || '人まで' " +
					"END AS coAppAccuntName, " +
				"GET_ITEM_NAME('" + HmConst.HCD_MAIL_BOX_SIZE + "', cast( kh.co_mail_box_size as varchar ) ) AS coMailBoxSizeName, " +
				"GET_ITEM_NAME('" + HmConst.HCD_MAIL_APP_CNT + "', cast( kh.co_mail_app_cnt as varchar ) ) AS coMailAppCntName, " +
				"CASE " +
					"WHEN kh.co_app_group = true " +
					"THEN '有り' " +
					"ELSE '無し' " +
					"END AS coAppGroupName, " +
				"GET_ITEM_NAME('" + HmConst.HCD_MAIL_FOLDER_CNT + "', cast( kh.co_mail_folder_cnt as varchar ) ) AS coMailFolderCntName, " +
				"GET_ITEM_NAME('" + HmConst.HCD_KOKYAKU_RECORD_CNT + "', cast( kh.co_kokyaku_record_cnt as varchar ) ) AS coKokyakuRecordCntName " +
			"FROM " +
				"keiyaku_houkoku kh " +
			"/*BEGIN*/ " +
			"WHERE " +
			"/*IF khCd!=null*/AND kh.kh_cd = /*khCd*/1/*END*/ " +
			"/*END*/ "
			)
	@Arguments( { "khCd" } )
	public KeiyakuHoukokuDto selectById(Integer khCd);

	/**
	 * 件数取得
	 * @param khStatCond
	 * @param khSyubetuCond
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM  " +
				"keiyaku_houkoku " +
			"/*BEGIN*/ " +
			"WHERE " +
			"/*IF khStatCond!=null*/kh_stat = /*khStatCond*/3/*END*/ " +
			"/*IF khSyubetuCond!=null*/AND kh_syubetu = /*khSyubetuCond*/1/*END*/ " +
			"/*IF khSyoriFlg==true*/AND kh_syori_date IS NOT NULL/*END*/ " +
			"/*IF coTaEigyoCd != null*/AND ta_eigyo_cd = /*coTaEigyoCd*//*END*/ " +
			"/*END*/ "
			)
	@Arguments( {"khStatCond", "khSyubetuCond", "coTaEigyoCd", "khSyoriFlg"} )
	public int selectCntByInputCond(String khStatCond, String khSyubetuCond, String coTaEigyoCd );

	/**
	 * 画面入力された検索条件によるデータ取得
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"GET_ITEM_NAME('" + HmConst.HCD_KH_WORK_STAT + "', kh.kh_stat) AS khStatName, " +
				"GET_ITEM_NAME('" + HmConst.HCD_KH_SYUBETU + "', kh.kh_syubetu) AS khSyubetuName, " +
				"GET_ITEM_NAME('" + HmConst.HCD_KH_BATCH_STAT + "', kh.kh_batch_stat) AS khBatchStatName, " +
//				"CASE " +
//					"WHEN kh.kh_edited_flg = false " +
//					"THEN null " +
//					"ELSE kh.kh_bikou " +
//					"END AS khBikouDisp " +
				"kh.kh_bikou AS khBikouDisp " +
			"FROM " +
				"keiyaku_houkoku kh " +
			"/*BEGIN*/ " +
			"WHERE " +
				"/*IF khStatCond != null*/kh_stat = /*khStatCond*//*END*/ " +
				"/*IF khSyubetuCond != null*/AND kh_syubetu = /*khSyubetuCond*//*END*/ " +
				"/*IF coTaEigyoCd != null*/AND ta_eigyo_cd = /*coTaEigyoCd*//*END*/ " +
			"/*END*/ " +
			"/*BEGIN*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KH_CD_DESC*/ ORDER BY kh.kh_cd DESC /*END*/" +
//			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KH_KEIYAKUDATE_ASC*/ ORDER BY kh.kh_keiyaku_date ASC, kh.kh_cd DESC /*END*/" +
//			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KH_KEIYAKUDATE_DESC*/ ORDER BY kh.kh_keiyaku_date DESC, kh.kh_cd DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KH_KEIYAKUDATE_ASC*/ ORDER BY kh.reg_date ASC, kh.kh_cd DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KH_KEIYAKUDATE_DESC*/ ORDER BY kh.reg_date DESC, kh.kh_cd DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KH_STAT_ASC*/ ORDER BY kh.kh_stat ASC, kh.kh_cd DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KH_STAT_DESC*/ ORDER BY kh.kh_stat DESC, kh.kh_cd DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_SYAMEI_ASC*/ ORDER BY co_sya_mei ASC, kh.kh_cd DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CO_SYAMEI_DESC*/ ORDER BY co_sya_mei DESC, kh.kh_cd DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KH_SYUBETU_ASC*/ ORDER BY kh.kh_syubetu ASC, kh.kh_cd DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KH_SYUBETU_DESC*/ ORDER BY kh.kh_syubetu DESC, kh.kh_cd DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KH_SAGYOKAKUNIN_ASC*/ ORDER BY kh.kh_sagyo_kakunin ASC, kh.kh_cd DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KH_SAGYOKAKUNIN_DESC*/ ORDER BY kh.kh_sagyo_kakunin DESC, kh.kh_cd DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KH_KEIRIKAKUNIN_ASC*/ ORDER BY kh.kh_keiri_kakunin ASC, kh.kh_cd DESC /*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KH_KEIRIKAKUNIN_DESC*/ ORDER BY kh.kh_keiri_kakunin DESC, kh.kh_cd DESC /*END*/" +
			"/*END*/ " +
			"OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/ "
			)
	@Arguments( {"khStatCond", "khSyubetuCond", "coTaEigyoCd", "sortType", "dispCntFrom", "dispCnt"} )
	public List<KeiyakuHoukokuDto> selectByInputCond(String khStatCond, String khSyubetuCond, String coTaEigyoCd, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 会社コードをキーに、最新の契約情報のデータ数を取得する。
	 * @param companyCd
	 * @param khCd
	 * @return
	 * @author ootsubo
	 */
	@SqlFile
	@Arguments( {"companyCd", "khCd"} )
	public int selectNewKeiyakuOnCompany(Integer companyCd, Integer khCd);

	/**
	 * 会社コードをキーに、その会社のひとつ前の契約情報を取得する。
	 * @param companyCd
	 * @param khCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"keiyaku_houkoku " +
			"WHERE " +
				"kh_cd = ( " +
					"SELECT  " +
						"max(kh_cd) " +
					"FROM  " +
						"keiyaku_houkoku " +
					"WHERE  " +
						"company_cd = /*companyCd*/ " +
						"AND " +
						"kh_cd < /*khCd*/ " +
					"GROUP BY  " +
						"company_cd " +
					") "
			)
	@Arguments( {"companyCd", "khCd"} )
	public KeiyakuHoukokuDto selectOldKeiyakuOnCompany(Integer companyCd, Integer khCd);

	/**
	 * 会社コード・担当確認をキーに、前後の契約を取得する。
	 * @param companyCd
	 * @param khCondition
	 * @param khSagyoKakunin
	 * @param khKeiriKakunin
	 * @return
	 * @author ootsubo
	 */
	@SqlFile
	@Arguments( {"companyCd", "khCondition", "khSagyoKakunin", "khKeiriKakunin"} )
	public KeiyakuHoukokuDto selectOtherKeiyaku(Integer companyCd, String khCondition, Boolean khSagyoKakunin, Boolean khKeiriKakunin);

	/**
	 * 会社コードをキーに、その会社の最新の契約情報を取得する。
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@SqlFile
	@Arguments( {"companyCd"} )
	public KeiyakuHoukokuDto selectBeforeKeiyaku(Integer companyCd);

	/**
	 * 各会社の最新且つ処理済みの契約コードを取得
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"MAX(kh_cd) " +
			"FROM " +
				"keiyaku_houkoku " +
			"WHERE " +
				"kh_stat = '"+HmConst.KH_WORK_STAT_END+"' " +
			"GROUP BY " +
				"company_cd "
			)
	public List<Integer> selectStatEnd();

	/**
	 * 会社で最大の契約済み契約コード
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"select max(kh_cd) from keiyaku_houkoku where company_cd = /*companyCd*/ and kh_stat = '" + HmConst.KH_WORK_STAT_END + "'"
			)
	public Integer selectMaxKhCdByCompanyCd(Integer companyCd);


	/**
	 * 契約報告コードシーケンスカレント取得
	 * @return
	 * @author ootsubo
	 */
	@Sql("SELECT CURRVAL('keiyaku_houkoku_kh_cd_seq') AS SEQ")
	public int getCurrvalKhCdSeq();




	/**
	 * 担当営業コードでの取得
	 * @param taEigyoCd
	 * @return
	 * @author matsuda
	 */
	@Arguments("ta_eigyo_cd")
	public List<KeiyakuHoukokuDto> selectByTaEigyoCd(String taEigyoCd);

	/**
	 * 追加・解約処理待ちの契約を取得
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"keiyaku_houkoku " +
			"WHERE " +
				"kh_stat = '"+HmConst.KH_WORK_STAT_END+"' " +
				"AND " +
				"kh_batch_stat = '"+HmConst.KH_BATCH_STAT_WAIT+"' " +
				"AND " +
				"kh_monthly_flg = false " +
				"AND " +
				"kh_riyou_date <= /*timestamp*/ " +
			"ORDER BY " +
				"kh_cd asc "
			)
	public List<KeiyakuHoukokuDto> selectWaitAddCancel( Timestamp timestamp );

	/**
	 * 利用開始日が引数の日数以内に迫っている処理されていない契約を取得。
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"GET_ITEM_NAME('" + HmConst.HCD_KH_SYUBETU + "', kh_syubetu) AS khSyubetuName " +
			"FROM " +
				"keiyaku_houkoku " +
			"WHERE " +
				"kh_stat != '"+HmConst.KH_WORK_STAT_END+"' " +
				"AND " +
				"kh_riyou_date <= /*timestamp*/ " +
			"ORDER BY " +
				"kh_cd asc "
			)
	public List<KeiyakuHoukokuDto> selectNotCheckYet( Timestamp timestamp );

	/**
	 * 全件検索
	 * @return
	 */
	public List<KeiyakuHoukokuDto> selectAll();

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("khCd")
	public int insert(KeiyakuHoukokuDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(KeiyakuHoukokuDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(KeiyakuHoukokuDto dto);

}
