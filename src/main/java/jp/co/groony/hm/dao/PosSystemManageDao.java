/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PosSystemManageDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * POS管理DAO
 * @author Administrator
 */
@S2Dao(bean=PosSystemManageDto.class)
public interface PosSystemManageDao {

	/**
	 * @return
	 */
	public List<PosSystemManageDto> selectAll();

	/**
	 * @param companyCd
	 * @return
	 */
	@SqlFile
	@Arguments("company_cd")
	public PosSystemManageDto selectById(Integer companyCd);

	/**
	 * 会社コードとオフィスコードをキーにPOS管理DTOを取得する。
	 *
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @return PosSystemManageDto POS管理DTO
	 */
	@Arguments({"company_cd","office_cd"})
	public PosSystemManageDto selectByCoOfId(Integer companyCd,Integer officeCd);

	/**
	 * 会社コードとオフィスコードをキーにPOS管理DTOを取得する。
	 * ※SQLファイルを書かないと検索キーがNULLの場合もエラーにならず、入っているキーのみで検索されてしまうための対策バージョン
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @return PosSystemManageDto POS管理DTO
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"pos_system_manage " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ "
			)
	@Arguments({"companyCd","officeCd"})
	public PosSystemManageDto selectById2(Integer companyCd,Integer officeCd);

	/**
	 * @param companyCd,officeCd
	 * @return List<PosSystemManageDto>
	 */
	@Arguments({"company_cd","office_cd"})
	public List<PosSystemManageDto> selectByCoOfIdList(Integer companyCd,Integer officeCd);

	/**
	 * 店舗グループを条件にして会員募集区分を取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"o.company_cd, " +
				"o.office_cd, " +
				"o.of_name, " +
				"psm.psm_kaiin_recruit_kbn, " +
				"psm.psm_live_members_qr_Kbn, "+
				"psm.psm_kaiin_coupon_mast_no, " +
				"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			"FROM " +
				"office o " +
			"LEFT JOIN " +
				"pos_system_manage psm " +
			"ON " +
				"o.office_cd = psm.office_cd " +
			"AND " +
				"o.company_cd = psm.company_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
			"AND " +
				"o.office_cd IN ( " +
					"SELECT office_cd FROM tenpo_group_mapping WHERE tenpo_group_no = /*tenpoGroupNo*/ ) " +
			"ORDER BY o.of_sort_no, o.office_cd"
			)
	@Arguments( { "companyCd", "tenpoGroupNo" })
	public List<PosSystemManageDto> selectByTenpoGroupNo(Integer companyCd, Integer tenpoGroupNo);

	@Sql(
			"SELECT " +
				"o.company_cd, " +
				"o.office_cd, " +
				"o.of_name, " +
				"psm.psm_ticket_change_kbn, " +
				"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			"FROM " +
				"office o " +
			"LEFT JOIN " +
				"pos_system_manage psm " +
			"ON " +
				"o.office_cd = psm.office_cd " +
			"AND " +
				"o.company_cd = psm.company_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
			"AND " +
				"o.office_cd IN ( " +
					"SELECT office_cd FROM tenpo_group_mapping WHERE tenpo_group_no = /*tenpoGroupNo*/ ) " +
			"ORDER BY o.of_sort_no, o.office_cd")
	@Arguments( { "companyCd", "tenpoGroupNo" })
	public List<PosSystemManageDto> selectTicketChangeKbnByTenpoGroupNo(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * @param companyCd
	 * @return
	 */
	@Arguments("company_cd")
	public List<PosSystemManageDto> selectByIdList(Integer companyCd);

	/**
	 * 引数のオフィスコード以外で引数の新規会員クーポンマスタ番号を使用している件数を取得
	 * @param companyCd 会社コード
	 * @param officeCd オフィスコード
	 * @param psmKaiinCouponMastNo 新規会員クーポンマスタ番号
	 * @return 件数
	 */
	@Sql(
			"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"pos_system_manage psm " +
			"WHERE " +
				"psm.company_cd = /*companyCd*/ " +
			"AND " +
				"psm.office_cd <> /*officeCd*/ " +
			"AND " +
				"psm.psm_kaiin_coupon_mast_no = /*psmKaiinCouponMastNo*/ "
			)
	@Arguments( { "companyCd", "officeCd", "psmKaiinCouponMastNo" })
	public int selectCountByMcCouponMastNo(Integer companyCd, Integer officeCd, Integer psmKaiinCouponMastNo);

	/**
	 * ポイントシステムを使用する店舗の件数を取得
	 * @param companyCd 会社コード
	 * @return 件数
	 */
	@Sql(
			"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"pos_system_manage psm " +
			"WHERE " +
				"psm.company_cd = /*companyCd*/ " +
			"AND " +
				"psm.psm_point_active = true "
			)
	@Arguments( { "companyCd" })
	public int selectPointSystemCountByCompanyCd(Integer companyCd);

	/**
	 * 店舗グループを条件にして会員募集区分を取得
	 * @param tenpoGroupNo
	 * @return 件数
	 */
	@Sql(
			"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"pos_system_manage psm " +
	  "INNER JOIN " +
				"tenpo_group_mapping tgm " +
			  "ON " +
				"psm.company_cd = tgm.company_cd " +
			"AND " +
				"psm.office_cd = tgm.office_cd " +
		  "WHERE " +
				"psm.company_cd = /*companyCd*/ " +
			"AND " +
				"tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"AND " +
				"psm.psm_point_active = true " +
			"AND " +
				"psm.psm_point_target = '2' "
			)
	@Arguments( { "companyCd", "tenpoGroupNo" })
	public int selectPointSystemGoodsCountByCompanyCdTenpoGroupNo(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * ポイントシステムを使用する店舗の件数を取得
	 * @param companyCd 会社コード
	 * @return 件数
	 */
	@Sql(
			"SELECT COUNT(1) " +
			  "FROM pos_system_manage psm " +
			 "WHERE psm.company_cd = /*companyCd*/ " +
			   "AND psm.psm_point_active = true "
			)
	@Arguments( { "companyCd" })
	public int selectPointActiveCount(Integer companyCd);

	/**
	 * 予約可能期間日数を取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"psm.psm_available_reserve_term " +
			"FROM " +
				"pos_system_manage psm " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"office_cd = /*officeCd*/ "
			)
	@Arguments({"companyCd","officeCd"})
	public int selectPsmAvailableReserveTermById(Integer companyCd,Integer officeCd);

	/**
	 * レシート発行区分を取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"o.company_cd, " +
				"o.office_cd, " +
				"o.of_name, " +
				"COALESCE(psm.receipt_kbn, '0') as receipt_kbn, " +
				"COALESCE(psm.psm_receipt_output_type, '0') as psm_receipt_output_type, " +
				"COALESCE(psm.psm_receipt_name_kbn, '0') as psm_receipt_name_kbn, " +
				"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			"FROM " +
				"office o " +
			"LEFT JOIN " +
				"pos_system_manage psm " +
			"ON " +
				"o.office_cd = psm.office_cd " +
			"AND " +
				"o.company_cd = psm.company_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
			"AND " +
				"o.office_cd IN ( " +
					"SELECT office_cd FROM tenpo_group_mapping WHERE tenpo_group_no = /*tenpoGroupNo*/ ) " +
			"ORDER BY o.of_sort_no, o.office_cd")
	@Arguments( { "companyCd", "tenpoGroupNo" })
	public List<PosSystemManageDto> selectReceiptChangeKbnByTenpoGroupNo(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * バーコード設定区分を取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"o.company_cd, " +
				"o.office_cd, " +
				"o.of_name, " +
				"psm.psm_barcode_reserve as psm_barcode_reserve, " +
				"psm.psm_barcode_account as psm_barcode_account,  " +
				"psm.psm_barcode_stock as psm_barcode_stock  " +
			"FROM " +
				"office o " +
			"LEFT JOIN " +
				"pos_system_manage psm " +
			"ON " +
				"o.office_cd = psm.office_cd " +
			"AND " +
				"o.company_cd = psm.company_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
			"AND " +
				"o.office_cd IN ( " +
					"SELECT office_cd FROM tenpo_group_mapping WHERE tenpo_group_no = /*tenpoGroupNo*/ ) " +
			"ORDER BY o.of_sort_no, o.office_cd")
	@Arguments( { "companyCd", "tenpoGroupNo" })
	public List<PosSystemManageDto> selectBarCodeKbnByTenpoGroupNo(Integer companyCd, Integer tenpoGroupNo);


	/**
	 * 削除猶予期間を取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"o.company_cd, " +
				"o.office_cd, " +
				"o.of_name, " +
				"psm.psm_simple_kya_del_grace_period_kbn " +
			"FROM " +
				"office o " +
			"LEFT JOIN " +
				"pos_system_manage psm " +
			"ON " +
				"o.office_cd = psm.office_cd " +
			"AND " +
				"o.company_cd = psm.company_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
				"AND o.office_cd = /*officeCd*/ "
	)
	@Arguments( { "companyCd", "officeCd" })
	public PosSystemManageDto selectDelGracePeriodKbnByTenpoGroupNo(Integer companyCd, Integer officeCd);


	/**
	 * @param dto
	 * @return
	 */
	public int insert(PosSystemManageDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(PosSystemManageDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(PosSystemManageDto dto);

	/**
	 * 割引税区分を取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"o.company_cd, " +
				"o.office_cd, " +
				"o.of_name, " +
				"psm.psm_discount_tax_kbn, " +
				"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			"FROM " +
				"office o " +
			"LEFT JOIN " +
				"pos_system_manage psm " +
			"ON " +
				"o.office_cd = psm.office_cd " +
			"AND " +
				"o.company_cd = psm.company_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
			"AND " +
				"o.office_cd IN ( " +
					"SELECT office_cd FROM tenpo_group_mapping WHERE tenpo_group_no = /*tenpoGroupNo*/ ) " +
			"ORDER BY o.of_sort_no, o.office_cd " +
			"OFFSET /*fromCnt*/ LIMIT /*toCnt*/ ")
	@Arguments( { "companyCd", "tenpoGroupNo", "fromCnt", "toCnt"})
	public List<PosSystemManageDto> selectPsmDiscountTaxKbnByTenpoGroupNo(Integer companyCd, Integer tenpoGroupNo,int fromCnt,int toCnt);

	/**
	 * 店舗グループに紐づく件数を取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(*) " +
			"FROM " +
				"office o " +
			"LEFT JOIN " +
				"pos_system_manage psm " +
			"ON " +
				"o.office_cd = psm.office_cd " +
			"AND " +
				"o.company_cd = psm.company_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
			"AND " +
				"o.office_cd IN ( " +
					"SELECT office_cd FROM tenpo_group_mapping WHERE tenpo_group_no = /*tenpoGroupNo*/ ) ")
	@Arguments( { "companyCd", "tenpoGroupNo" })
	public Integer selectCntByTenpoGroupNo(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * キャンセル数税区分を取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"o.company_cd, " +
				"o.office_cd, " +
				"o.of_name, " +
				"psm.psm_cancel_count_kbn, " +
				"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			"FROM " +
				"office o " +
			"LEFT JOIN " +
				"pos_system_manage psm " +
			"ON " +
				"o.office_cd = psm.office_cd " +
			"AND " +
				"o.company_cd = psm.company_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
			"AND " +
				"o.office_cd IN ( " +
					"SELECT office_cd FROM tenpo_group_mapping WHERE tenpo_group_no = /*tenpoGroupNo*/ ) " +
			"ORDER BY o.of_sort_no, o.office_cd " +
			"OFFSET /*fromCnt*/ LIMIT /*toCnt*/ ")
	@Arguments( { "companyCd", "tenpoGroupNo", "fromCnt", "toCnt"})
	public List<PosSystemManageDto> selectPsmCancelCountKbnByTenpoGroupNo(Integer companyCd, Integer tenpoGroupNo,int fromCnt,int toCnt);

	/**
	 * 予約管理アラートを取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"o.company_cd, " +
				"o.office_cd, " +
				"o.of_name, " +
				"psm.psm_alert_seat_full, " +
				"psm.psm_alert_staff_holiday, " +
				"psm.psm_alert_staff_time, " +
				"psm.psm_alert_staff_goods, " +
				"psm.psm_alert_max_equipment, " +
				"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			"FROM " +
				"office o " +
			"LEFT JOIN " +
				"pos_system_manage psm " +
			"ON " +
				"o.office_cd = psm.office_cd " +
			"AND " +
				"o.company_cd = psm.company_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
			"AND " +
				"o.office_cd IN ( " +
					"SELECT office_cd FROM tenpo_group_mapping WHERE tenpo_group_no = /*tenpoGroupNo*/ ) " +
			"ORDER BY o.of_sort_no, o.office_cd " +
			"OFFSET /*fromCnt*/ LIMIT /*toCnt*/ ")
	@Arguments( { "companyCd", "tenpoGroupNo", "fromCnt", "toCnt"})
	public List<PosSystemManageDto> selectPsmReservationAlertByTenpoGroupNo(Integer companyCd, Integer tenpoGroupNo,int fromCnt,int toCnt);

	/**
	 * 特定コースチケットを取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"Select "+
			"	psm.reg_user, " +
			"	psm.reg_date, " +
			"	psm.upd_date, " +
			"	psm.company_cd, "+
			"	psm.office_cd, "+
			"	psm.tickets_max_goods_id, "+
			"	o.of_name as ofNameDisp, "+
			"	g.gds_goods_name as goodsName " +
			"From pos_system_manage psm "+
			"Inner Join office o "+
			"	On (psm.company_cd = o.company_cd and psm.office_cd = o.office_cd) "+
			"Left Join goods g "+
			"	On (psm.company_cd = g.company_cd and psm.tickets_max_goods_id = g.gds_goods_id and psm.office_cd = o.office_cd) "+
			"Where "+
			"	psm.company_cd = /*companyCd*/ "+
			"group by psm.reg_user, psm.reg_date, psm.upd_date, psm.company_cd, psm.office_cd, psm.tickets_max_goods_id, o.of_name, g.gds_goods_name "+
			"order by office_cd " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 ")
	@Arguments( { "companyCd", "dispCntFrom", "dispCnt"})
	public List<PosSystemManageDto> selectPsmTicketsMaxGoodsId(Integer companyCd, int dispCntFrom, int dispCntTo);
}
