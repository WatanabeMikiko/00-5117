/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.KokyakuKarteImagesDto;

/**
 * 顧客カルテ画像Dao
 * @author h.yamada
 *
 */
@S2Dao(bean=KokyakuKarteImagesDto.class)
public interface KokyakuKarteImagesDao {

	@Arguments({"kokyaku_cd", "krt_image_no"})
	public KokyakuKarteImagesDto selectByPrimaryKey(Integer kokyakuCd, Integer krtImageNo);

	/**
	 * 顧客コードに紐づくカルテ画像リストを取得する(登録順)
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(" SELECT " +
			"   kokyaku_cd " +
			"   , krt_image_no " +
			"   , image_name " +
			"   , file_name " +
			"   , sort_no " +
			"   , reg_user " +
			"   , reg_date " +
			"   , upd_user " +
			"   , upd_date  " +
			"   , company_cd  " +
			" FROM " +
			"   kokyaku_karte_images  " +
			" WHERE " +
			"   kokyaku_cd = /*kokyaku_cd*/  " +
			" ORDER BY " +
			"   krt_image_no ")
	@Arguments("kokyaku_cd")
	public List<KokyakuKarteImagesDto> selectListByKokyakuCd(Integer kokyakuCd);

	/**
	 * 顧客コードに紐づくカルテ画像リストを取得する(表示順)
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(" SELECT " +
			"   kokyaku_cd " +
			"   , krt_image_no " +
			"   , image_name " +
			"   , file_name " +
			"   , sort_no " +
			"   , reg_user " +
			"   , reg_date " +
			"   , upd_user " +
			"   , upd_date  " +
			"   , company_cd  " +
			" FROM " +
			"   kokyaku_karte_images  " +
			" WHERE " +
			"   kokyaku_cd = /*kokyaku_cd*/  " +

				//表示順(sort_no)が重複すると正常に表示できなくなるため重複分を排除する
				"AND krt_image_no IN ( " +
					"SELECT DISTINCT first_value(krt_image_no) OVER(PARTITION BY sort_no ORDER BY krt_image_no) " +
					"FROM kokyaku_karte_images " +
					"WHERE kokyaku_cd = /*kokyaku_cd*/ " +
				") " +

			" ORDER BY " +
			"   sort_no ")
	@Arguments("kokyaku_cd")
	public List<KokyakuKarteImagesDto> selectListByKokyakuCdSort(Integer kokyakuCd);

	/**
	 * カルテ番号の最大値を取得する
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(" SELECT " +
			"   COALESCE(MAX(krt_image_no), 0) AS krt_image_no " +
			" FROM " +
			"   kokyaku_karte_images  " +
			" WHERE " +
			"   kokyaku_cd = /*kokyaku_cd*/")
	@Arguments("kokyaku_cd")
	public Integer selectMaxKrtImageNo(Integer kokyakuCd);

	/**
	 * 表示順(sort_no)が存在するか
	 * @param kokyakuCd
	 * @param sortNo
	 * @return
	 */
	@Sql(	"SELECT EXISTS( " +
				"SELECT * " +
				"FROM kokyaku_karte_images " +
				"WHERE kokyaku_cd = /*kokyakuCd*/ " +
				"AND sort_no = /*sortNo*/ " +
			") ")
	@Arguments({"kokyakuCd", "sortNo"})
	public boolean isExistsSortNo(Integer kokyakuCd, Integer sortNo);

	/**
	 * 挿入
	 * @param dto
	 * @return
	 */
	public int insert(KokyakuKarteImagesDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(KokyakuKarteImagesDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(KokyakuKarteImagesDto dto);

	/**
	 * カルテデータを全件取得
	 * カルテ画像を容量制限に移行するために使用
	 * @return
	 */
	@Sql(
        "select " +
        "kki.company_cd, " +
        "kki.kokyaku_cd, " +
        "kki.krt_image_no, " +
        "kki.file_name, " +
        "kki.reg_date " +
        "from kokyaku_karte_images kki " +
        "where " +
        "not exists (select 1 " +
        "from storage_limit_files slf " +
        "where " +
        "slf.company_cd = kki.company_cd " +
        "and slf.kokyaku_cd = kki.kokyaku_cd " +
        "and slf.file_path like '%' || kki.file_name || '%')"
	)
	public List<KokyakuKarteImagesDto> selectAllNotExistsStorageLimitFiles();

}
