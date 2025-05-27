/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

import jp.co.groony.hm.dto.HanyouMastDto;

/**
 * 汎用マスタDAO
 * @author Administrator
 *
 */
@S2Dao(bean=HanyouMastDto.class)
public interface HanyouMastDao {

	/**
	 * @return
	 */
	public List<HanyouMastDto> selectAll();

	/**
	 * アイテム名重複チェック()
	 * @return
	 */
	@Query(
			"hanyou_cd = /*hanyouCd*/ " +
			"AND " +
			"( item_cd != /*itemCd*/ OR /*itemCd*/ IS NULL ) " +
			"AND " +
			"item_name = /*itemName*/ "
		)
	@Arguments( { "hanyouCd","itemCd","itemName" })
	public List<HanyouMastDto> selectByItemName(String hanyouCd, String itemCd, String itemName );

	@Sql(
			"SELECT " +
				"item_name " +
			"FROM " +
				"hanyou_mast " +
			"WHERE " +
				"hanyou_cd = /*hanyouCd*/ " +
			"ORDER BY dsp_order ASC "
	)
	@Arguments( { "hanyouCd" })
	public List<String> selectItemNameByHanyouCd( String hanyouCd );

	/**
	 * PKEY検索
	 * @return
	 */
	@Arguments( { "hanyou_cd", "item_cd" })
	public HanyouMastDto selectById(String hanyouCd, String itemCd);

	/**
	 * PKEY検索
	 * selectByIdだとヒットしなかったときにNullを返さないので別に追加
	 * @return
	 */
	@Sql(
			"SELECT " +
				"item_name " +
			"FROM " +
				"hanyou_mast " +
			"WHERE " +
				"hanyou_cd = /*hanyou_cd*/ " +
			"AND " +
				"item_cd = /*item_cd*/ " +
			"ORDER BY dsp_order ASC "
	)
	@Arguments( { "hanyou_cd", "item_cd" })
	public HanyouMastDto selectByPKey(String hanyouCd, String itemCd);

	/**
	 * 汎用コード検索
	 * @return
	 */
	@Query("ORDER BY dsp_order")
	@Arguments( { "hanyou_cd" })
	public List<HanyouMastDto> selectByHanyouCd(String hanyouCd);

	/**
	 * 汎用コード検索削除業種フラグ対応
	 * @return
	 */
	@SqlFile
	@Arguments( { "hanyou_cd" })
	public List<HanyouMastDto> selectByHanyouCdGyousyuDelFlg(String hanyouCd);

	/**
	 * 汎用コード検索削除職業フラグ対応
	 * @return
	 */
	@SqlFile
	@Arguments( { "hanyou_cd" })
	public List<HanyouMastDto> selectByHanyouCdSyokugyoDelFlg(String hanyouCd);

	/**
	 * アイテムコード取得
	 * @param hanyouCd
	 * @return
	 */
	@SqlFile
	@Arguments( { "hanyou_cd" })
	public int[] selectByHanyouCdItemCdint( String hanyouCd );

	/**
	 * アイテムネームからの取得
	 * @return
	 */
	@Sql(
		"select * from hanyou_mast where hanyou_cd = /*hanyouCd*/ and item_name = /*itemName*/ order by item_cd"
	)
	@Arguments( { "hanyouCd", "itemName" })
	public List<HanyouMastDto> selectItemCdByItemName(String hanyouCd, String itemName);

	/**
	 *　文字数制限アイテムテキスト取得
	 * @param hanyouCd
	 * @param cutItemNameSize
	 * @return
	 */
	@Sql(
			"SELECT " +
				"/*IF cutItemNameSize != null */CASE WHEN /*cutItemNameSize*/10 < CHAR_LENGTH( item_name ) THEN SUBSTR( item_name,1,/*cutItemNameSize*/10) || '...' ELSE item_name END AS cutItemNameDsp,/*END*/" +
				"* " +
			"FROM " +
				"hanyou_mast " +
			"WHERE " +
				"hanyou_cd = /*hanyouCd*/ " +
			"ORDER BY dsp_order ASC "
	)
	@Arguments( { "hanyouCd", "cutItemNameSize" })
	public List<HanyouMastDto> selectCutItemNameByHanyouCd( String hanyouCd, Integer cutItemNameSize );

	/**
	 * @param dto
	 * @return
	 */
	public int insert(HanyouMastDto dto);

//	/**
//	 * Listでinsert出来るかテスト
//	 * @param dto
//	 * @return
//	 * @author ootsubo
//	 */
//	public int insertListde( List<HanyouMastDto> list );

	/**
	 * @param dto
	 * @return
	 */
	public int update(HanyouMastDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(HanyouMastDto dto);

	/**
	 * 業種コードシーケンスを取得する
	 * @param hanyouCd
	 * @return
	 */
	@Sql( "SELECT NEXTVAL('gyousyu_item_cd_seq') AS seq")
	public Integer getNextvalGyousyuItemCdSeq();

	/**
	 * 職業コードシーケンスを取得する
	 * @param hanyouCd
	 * @return
	 */
	@Sql( "SELECT NEXTVAL('job_item_cd_seq') AS seq")
	public Integer getNextvalJobItemCdSeq();

	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"hanyou_mast " +
			"WHERE " +
				"hanyou_cd = /*hanyouCd*/ " +
				"and item_cd in /*itemCds*/(aaa) " +
			"ORDER BY dsp_order ASC "
	)
	@Arguments( { "hanyouCd", "itemCds" })
	public List<HanyouMastDto> selectByItemCdArray( String hanyouCd, String[] itemCds);

	/**
	 * ECサイト：未登録の支払い方法を取得
	 *
	 * @param hanyouCd
	 * @param itemCds
	 * @return
	 */
	@Sql(
        "select * from hanyou_mast hm " +
        "where " +
        "hm.hanyou_cd = '0000000104' " +
        "and not exists ( " +
        "select csf_method_cd from credit_settle_fee where company_cd = /*companyCd*/ " +
        "and csf_method_cd = hm.item_cd) " +
        "order by hm.dsp_order"
	)
	@Arguments( { "companyCd" })
	public List<HanyouMastDto> selectNotRegSettleFee( Integer companyCd);

	/**
	 * 関東、東北など都道府県のエリアを返す
	 * 汎用マスタではなくビュー(local_area_view)
	 *
	 * @return
	 */
	@Sql(
        "select " +
        "local_area_cd as item_cd, " +
        "local_area_name as item_name " +
        "from local_area_view " +
        "group by local_area_cd, local_area_name " +
        "order by local_area_cd"
	)
	public List<HanyouMastDto> selectLocalArea();

	/**
	 * 祝日一覧取得
	 * @author kakuta
	 *
	 * @param year
	 * @param month
	 * @return
	 */
	@Sql(
		"SELECT substring(item_cd, 9, 2)::int \n" +
		"FROM hanyou_mast \n" +
		"WHERE hanyou_cd = '0000000095' \n" +
		"AND substring(item_cd, 1, 4)::int = /*year*/2019 \n" +
		"AND substring(item_cd, 6, 2)::int = /*month*/5 \n" +
		"ORDER BY dsp_order"
	)
	@Arguments({"year", "month"})
	public List<Integer> selectPublicHoliday(Integer year, Integer month);

	/**
	 * vacuum実行確認
	 *
	 * @return true:実行中、false:未実行
	 */
	@Sql("SELECT COUNT(1) > 0 FROM pg_stat_activity WHERE UPPER(query) LIKE 'VACUUM%' AND state <> 'idle'")
	public boolean selectVacuum();
}
