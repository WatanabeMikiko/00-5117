package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KarteSettingDto;

/**
 * カルテ設定DAO
 * @author shirokawa
 */
@S2Dao(bean=KarteSettingDto.class)
public interface KarteSettingDao {

	/**
	 * @return
	 */
	public KarteSettingDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd" })
	public KarteSettingDto selectById(Integer companyCd, Integer officeCd);

	/**
	 * カルテ設定取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"o.company_cd, " +
				"o.office_cd, " +
				"COALESCE(ks.karte_type, " + HmConst.KARTE_TYPE_SALON + ") AS karte_type, " +
				"ks.reg_user, " +
				"ks.reg_date, " +
				"ks.upd_user, " +
				"ks.upd_date " +
			"FROM " +
				"office o " +
			"LEFT JOIN " +
				"karte_setting ks " +
			"ON " +
				"o.company_cd = ks.company_cd " +
				"AND o.office_cd = ks.office_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
				"AND o.office_cd = /*officeCd*/ ")
	@Arguments({ "companyCd", "officeCd" })
	public KarteSettingDto selectKarteSetting(Integer companyCd, Integer officeCd);

	/**
	 * 店舗グループNoで取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(
			"SELECT " +
				"o.company_cd, " +
				"o.office_cd, " +
				"ks.karte_type, " +
				"CASE ks.karte_type " +
					"WHEN " + HmConst.KARTE_TYPE_NONE +	" THEN '未設定' " +
					"WHEN " + HmConst.KARTE_TYPE_SALON +	" THEN '理容室／美容室' " +
					"WHEN " + HmConst.KARTE_TYPE_ESTE +	" THEN 'エステティックサロン' " +
					"WHEN " + HmConst.KARTE_TYPE_REZEPT +" THEN '整体・整骨' " +
					"WHEN " + HmConst.KARTE_TYPE_RELAX +	" THEN 'リラクゼーション' " +
					"WHEN " + HmConst.KARTE_TYPE_NAIL +	" THEN 'ネイル' " +
					"WHEN " + HmConst.KARTE_TYPE_DATSUMOU + " THEN '脱毛サロン' " +
					"WHEN " + HmConst.KARTE_TYPE_OZAKI_CLINIC + " THEN 'オザキクリニック（※Android版のみ対応）' " +
					"WHEN " + HmConst.KARTE_TYPE_SPRED + " THEN 'スプレッド（※Android版のみ対応）' " +
					"ELSE '' " +
				"END AS karte_type_disp, " +
				"o.of_name, " +
				"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			"FROM " +
				"office o " +
			"LEFT JOIN " +
				"karte_setting ks " +
			"ON " +
				"ks.company_cd = /*companyCd*/ " +
				"AND o.company_cd = ks.company_cd " +
				"AND o.office_cd = ks.office_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
				"AND EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group_mapping tgm " +
					"WHERE " +
						"tgm.company_cd = /*companyCd*/ " +
						"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
						"AND o.company_cd = tgm.company_cd " +
						"AND o.office_cd = tgm.office_cd " +
				") " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_SORT_NO_ASC*/ORDER BY o.of_sort_no ASC, o.office_cd ASC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_SORT_NO_DESC*/ORDER BY o.of_sort_no DESC, o.office_cd DESC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_KNAME_ASC*/ORDER BY o.of_kname ASC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_KNAME_DESC*/ORDER BY o.of_kname DESC/*END*/ " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 ")
	@Arguments( { "companyCd", "tenpoGroupNo", "sortType", "dispCntFrom", "dispCnt" } )
	public List<KarteSettingDto> selectOnCompany(Integer companyCd, Integer tenpoGroupNo, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * @param karteSettingDto
	 * @return
	 */
	public int insert(KarteSettingDto karteSettingDto);

	/**
	 * @param karteSettingDto
	 * @return
	 */
	public int update(KarteSettingDto karteSettingDto);

	/**
	 * @param karteSettingDto
	 * @return
	 */
	public int delete(KarteSettingDto karteSettingDto);

}
