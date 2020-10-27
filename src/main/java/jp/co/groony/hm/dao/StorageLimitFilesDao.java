/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.StorageLimitFilesDto;
import jp.co.groony.hm.logic.FileTypeSizeDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 容量制限の対象ファイル
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=StorageLimitFilesDto.class)
public interface StorageLimitFilesDao {


	/**
	 * @param companyCd
	 * @param filePath
	 * @return
	 */
	@Sql(
		"select * from storage_limit_files where company_cd = /*companyCd*/ and file_path = /*filePath*/"
		)
	@Arguments({ "companyCd","filePath" })
	public StorageLimitFilesDto selectByKey(Integer companyCd, String filePath);

	/**
	 * ログイン者の所属店舗で容量制限を越えた店舗
	 * 別領域に移動されていないファイルが対象
	 *
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
        "select " +
        "tgm.office_cd " +
        "from tenpo_group_mapping tgm " +
        "left outer join kounyu_office_file_size_limit ofl " +
        "on (tgm.company_cd = ofl.company_cd and tgm.office_cd = ofl.office_cd) " +
        "inner join " +
        //以下、t2が店舗ごとのファイルサイズ合計
        "(select " +
        "company_cd, " +
        "office_cd, " +
        "sum(file_size) as file_size " +
        "from " +
        //以下、t1でファイルと店舗を紐付けファイルサイズを取得
        "( " +
        //ファイルに店舗が紐付いてるもの
        "select " +
        "tgm.company_cd, " +
        "tgm.office_cd, " +
        "sum(slf.file_size) as file_size " +
        "from tenpo_group_mapping tgm " +
        "inner join storage_limit_files slf " +
        "on (tgm.company_cd = slf.company_cd and tgm.office_cd = slf.office_cd and slf.move_flg = false) " +
        "where " +
        "tgm.company_cd = /*companyCd*/ " +
        "and tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
        "group by tgm.company_cd, tgm.office_cd " +
        "union all " +
        //ファイルに店舗の紐付けが無いもの
        "select " +
        "tgm.company_cd, " +
        "tgm.office_cd, " +
        "sum(slf.file_size) as file_size " +
        "from tenpo_group_mapping tgm " +
        //顧客所属店舗マッピングに有る最小店舗コードの店舗を紐付ける
        "inner join ( " +
        "select " +
        "company_cd, " +
        "min(office_cd) as office_cd, " +
        "kokyaku_cd " +
        "from kokyaku_office_mapping " +
        "where " +
        "company_cd = /*companyCd*/ " +
        "group by company_cd, kokyaku_cd " +
        ") as k " +
        "on (tgm.company_cd = k.company_cd and tgm.office_cd = k.office_cd) " +
        "inner join storage_limit_files slf " +
        "on (slf.office_cd is null and slf.kokyaku_cd is not null " +
        "and k.company_cd = slf.company_cd and k.kokyaku_cd = slf.kokyaku_cd and slf.move_flg = false) " +
        "where " +
        "tgm.company_cd = /*companyCd*/ " +
        "and tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
        "group by tgm.company_cd, tgm.office_cd) as t1 " +
        "group by company_cd, office_cd) as t2 " +
        //容量制限500Mbyteを切った店舗が対象（524288000が500Mbyte）
        "on (tgm.company_cd = t2.company_cd and tgm.office_cd = t2.office_cd and (coalesce(ofl.size_limit, 0) - 524288000 - t2.file_size) < 0) " +
        "where " +
        "tgm.company_cd = /*companyCd*/ " +
        "and tgm.tenpo_group_no = /*tenpoGroupNo*/"
		)
	@Arguments({ "companyCd","tenpoGroupNo" })
	public List<Integer> selectLimitSizeOverOffice(Integer companyCd, Integer tenpoGroupNo);


	/**
	 * 店舗ごとファイル一覧
	 */
	public static final String FILE_LIST =
        //ファイルに店舗が紐付いてるもの
        "select " +
        "file_path, " +
        "file_size, " +
        "company_cd, " +
        "office_cd, " +
        "kokyaku_cd, " +
        "item_cd, " +
        "reg_date " +
        "from " +
        "storage_limit_files " +
        "where company_cd = /*companyCd*/ " +
        "and office_cd = /*officeCd*/ " +
        "and move_flg = /*moveFlg*/ " +
        "union " +
        //ファイルに店舗の紐付けが無いもの
        "select " +
        "slf.file_path, " +
        "slf.file_size, " +
        "slf.company_cd, " +
        "k.office_cd, " +
        "slf.kokyaku_cd, " +
        "slf.item_cd, " +
        "slf.reg_date " +
        "from " +
        "storage_limit_files slf " +
        //顧客所属店舗マッピングに有る最小店舗コードの店舗を紐付ける
        "inner join ( " +
        "select " +
        "company_cd, " +
        "min(office_cd) as office_cd, " +
        "kokyaku_cd " +
        "from kokyaku_office_mapping " +
        "where " +
        "company_cd = /*companyCd*/ " +
        "group by company_cd, kokyaku_cd " +
        ") as k " +
        "on (slf.company_cd = k.company_cd and slf.kokyaku_cd = k.kokyaku_cd and k.office_cd = /*officeCd*/) " +
        "where slf.company_cd = /*companyCd*/ " +
        "and slf.office_cd is null " +
        "and slf.kokyaku_cd is not null " +
        "and slf.move_flg = /*moveFlg*/ ";

	/**
	 * 店舗ごとファイル一覧件数
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
        "select count(1) " +
        "from " +
        "( " + FILE_LIST + ") t1 " +
        "left outer join kokyaku ko " +
        "on (t1.company_cd = ko.company_cd and t1.kokyaku_cd = ko.kokyaku_cd) " +
        "where t1.company_cd = /*companyCd*/ " +
        "/*IF itemCdList!=null*/and t1.item_cd in /*itemCdList*/('1')/*END*/ " +
        "/*IF schRegDateFrom!=null*/and to_char(t1.reg_date, 'yyyy/mm/dd') >= /*schRegDateFrom*//*END*/ " +
        "/*IF schRegDateTo!=null*/and to_char(t1.reg_date, 'yyyy/mm/dd') <= /*schRegDateTo*//*END*/ " +
        "/*IF schKyaName!=null*/and ko.kya_name like '%' || /*schKyaName*/ || '%'/*END*/ " +
        "/*IF schSalHaUserId!=null*/and ko.kya_tantou_cd = /*schSalHaUserId*//*END*/ "
		)
	@Arguments({ "companyCd","officeCd","itemCdList","schRegDateFrom","schRegDateTo","schKyaName","schSalHaUserId","moveFlg" })
	public int selectCountFileListByOfficeCd(Integer companyCd, Integer officeCd,
			List<String> itemCdList, String schRegDateFrom, String schRegDateTo, String schKyaName, String schSalHaUserId, boolean moveFlg);

	/**
	 * 店舗ごとファイル一覧
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
        "select " +
        "t1.*, " +
        "ko.kya_name, " +
        "ko.kya_kbn, " +
        "ko.kya_sex, " +
        "case when hu.ha_user_name is not null then hu.ha_user_name else hup.ha_user_name end as sal_ha_user_name, " +
        "case when hu.ha_user_name is not null then hu.ha_user_sex else hup.ha_user_sex end as sal_ha_user_sex, " +
        "get_item_name('" + HmConst.HCD_FILE_TYPE + "', t1.item_cd) as item_name " +
        "from " +
        "( " + FILE_LIST + ") t1 " +
        "left outer join kokyaku ko " +
        "on (t1.company_cd = ko.company_cd and t1.kokyaku_cd = ko.kokyaku_cd) " +
        "left outer join hansoku_user_of_period hup " +
        "on (t1.company_cd = hup.company_cd and ko.kya_tantou_cd = hup.ha_user_id and " +
        "t1.reg_date between op_start_date and op_end_date) " +
        "left outer join hansoku_user hu " +
        "on (ko.company_cd = hu.company_cd and ko.kya_tantou_cd = hu.ha_user_id ) " +
        "where t1.company_cd = /*companyCd*/ " +
        "/*IF itemCdList!=null*/and t1.item_cd in /*itemCdList*/('1')/*END*/ " +
        "/*IF schRegDateFrom!=null*/and to_char(t1.reg_date, 'yyyy/mm/dd') >= /*schRegDateFrom*//*END*/ " +
        "/*IF schRegDateTo!=null*/and to_char(t1.reg_date, 'yyyy/mm/dd') <= /*schRegDateTo*//*END*/ " +
        "/*IF schKyaName!=null*/and ko.kya_name like '%' || /*schKyaName*/ || '%'/*END*/ " +
        "/*IF schSalHaUserId!=null*/and ko.kya_tantou_cd = /*schSalHaUserId*//*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/ORDER BY t1.reg_date ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_DESC*/ORDER BY t1.reg_date DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_FILE_SIZE_ASC*/ORDER BY t1.file_size ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_FILE_SIZE_DESC*/ORDER BY t1.file_size DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY ko.kya_name ASC /*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY ko.kya_name DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_TAN_NAME_ASC*/ORDER BY hu.ha_user_name ASC, hup.ha_user_name ASC /*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYA_TAN_NAME_DESC*/ORDER BY hu.ha_user_name DESC, hup.ha_user_name DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_ITEM_CD_ASC*/ORDER BY t1.item_cd ASC /*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_ITEM_CD_DESC*/ORDER BY t1.item_cd DESC/*END*/ " +
        "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
		)
	@Arguments({ "companyCd","officeCd","itemCdList","schRegDateFrom","schRegDateTo","schKyaName","schSalHaUserId","sortType", "dispCntFrom", "dispCnt", "moveFlg" })
	public List<StorageLimitFilesDto> selectFileListByOfficeCd(Integer companyCd, Integer officeCd,
			List<String> itemCdList, String schRegDateFrom, String schRegDateTo, String schKyaName, String schSalHaUserId,
			String sortType, int dispCntFrom, int dispCnt, boolean moveFlg);

	/**
	 * 店舗、ファイル種類ごとの合計ファイルサイズ
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param itemCdList
	 * @return
	 */
	@Sql(
        "select " +
        "hm.item_cd, " +
        "hm.item_name, " +
        "case when t2.use_size is null then 0 else t2.use_size end as use_size " +
        "from " +
        "hanyou_mast hm " +
        "left outer join ( " +
        "select " +
        "item_cd, sum(file_size) as use_size " +
        "from " +
        "( " + FILE_LIST + ") t1 " +
        "/*IF itemCdList!=null*/where t1.item_cd in /*itemCdList*/('1')/*END*/ " +
        "group by item_cd) t2 " +
        "on (hm.item_cd = t2.item_cd) " +
        "where " +
        "hm.hanyou_cd = '" + HmConst.HCD_FILE_TYPE + "' " +
        "order by hm.dsp_order"
		)
	@Arguments({ "companyCd","officeCd","itemCdList","moveFlg" })
	public List<FileTypeSizeDto> selectFileSizeByItemCd(Integer companyCd, Integer officeCd, List<String> itemCdList, boolean moveFlg);

	/**
	 * 店舗ごとの合計ファイルサイズ
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
        "select sum(file_size) from ( " + FILE_LIST + ") t1 "
		)
	@Arguments({ "companyCd","officeCd","moveFlg" })
	public long selectFileSizeByOfficeCd(Integer companyCd, Integer officeCd, boolean moveFlg);

	/**
	 * 登録日付が一番古いファイル
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
        "select * from ( " + FILE_LIST + ") t1 order by t1.reg_date limit 1"
		)
	@Arguments({ "companyCd","officeCd","moveFlg" })
	public StorageLimitFilesDto selectOldestFileByOfficeCd(Integer companyCd, Integer officeCd, boolean moveFlg);


	/**
	 * @param companyCd
	 * @param filePath
	 * @return
	 */
	@Sql(
		"delete from storage_limit_files where company_cd = /*companyCd*/ and file_path = /*filePath*/"
		)
	@Arguments({ "companyCd","filePath" })
	public int deleteByKey(Integer companyCd, String filePath);

	/**
	 * 移動フラグの更新
	 *
	 * @param companyCd
	 * @param filePath
	 * @param moveFlg
	 * @return
	 */
	@Sql(
		"update storage_limit_files set move_flg = /*moveFlg*/ where company_cd = /*companyCd*/ and file_path = /*filePath*/"
		)
	@Arguments({ "companyCd","filePath","moveFlg" })
	public int updateMoveFlgByKey(Integer companyCd, String filePath, boolean moveFlg);

	/**
	 * 登録日付の更新
	 *
	 * @param companyCd
	 * @param filePath
	 * @param regDate
	 * @return
	 */
	@Sql(
		"update storage_limit_files set reg_date = /*regDate*/ where company_cd = /*companyCd*/ and file_path = /*filePath*/"
		)
	@Arguments({ "companyCd","filePath","regDate" })
	public int updateRegDateByKey(Integer companyCd, String filePath, Timestamp regDate);


	/**
	 * @param storageLimitFilesDto
	 * @return
	 */
	public int insert(StorageLimitFilesDto storageLimitFilesDto);

	/**
	 * @param storageLimitFilesDto
	 * @return
	 */
	public int update(StorageLimitFilesDto storageLimitFilesDto);

	/**
	 * @param storageLimitFilesDto
	 * @return
	 */
	public int delete(StorageLimitFilesDto storageLimitFilesDto);

}
