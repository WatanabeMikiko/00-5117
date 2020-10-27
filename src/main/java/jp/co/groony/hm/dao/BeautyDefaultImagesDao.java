package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.BeautyDefaultImagesDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean = BeautyDefaultImagesDto.class)
public interface BeautyDefaultImagesDao {

	/**
	 * 画像ファイル一覧取得
	 *
	 * @param companyCd
	 *            会社コード
	 * @param officeCd
	 *            店舗コード
	 * @param baseDate
	 *            基準日
	 * @return
	 */
	@Sql("SELECT  file_name FROM beauty_default_images " +
			"WHERE company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				" /*IF baseDate!=null */ " +
					"AND upd_date > /*baseDate*/ " +
				"/*END*/")
	@Arguments({ "companyCd", "officeCd", "baseDate" })
	public List<BeautyDefaultImagesDto> selectByImage(Integer companyCd, Integer officeCd, Timestamp baseDate);

	/**
	 * 会社コード・店舗コードに紐づくカルテ画像リストを取得する
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @return
	 */
	@Sql(" SELECT " +
			"  company_cd " +
			"   , office_cd " +
			"   , image_seq " +
			"   , image_name " +
			"   , file_name " +
			"   , reg_user " +
			"   , reg_date " +
			"   , upd_user " +
			"   , upd_date  " +
			"   , company_cd  " +
			" FROM " +
			"   beauty_default_images  " +
			" WHERE " +
			"   company_cd = /*companyCd*/ " +
			" AND " +
			"   office_cd = /*officeCd*/ " +
			" ORDER BY company_cd, office_cd, image_seq " +
			" LIMIT 3 ")

	@Arguments({"companyCd","officeCd"})
	public  List<BeautyDefaultImagesDto> selectByCoOfId(Integer companyCd,Integer officeCd);


	/**
	 * 画像ファイル件数取得
	 *
	 * @param companyCd
	 *            会社コード
	 * @param officeCd
	 *            店舗コード
	 * @return
	 */
	@Sql(
        "select count(company_cd) from beauty_default_images where company_cd = /*companyCd*/ and office_cd = /*officeCd*/  "
		)
	@Arguments({ "companyCd", "officeCd" })
	public Integer selectByImagesCount(Integer companyCd, Integer officeCd );


	/**
	 * @param beautyDefaultImagesDto
	 * @return
	 */
	@NoPersistentProperty("imageSeq")
	public int insert(BeautyDefaultImagesDto beautyDefaultImagesDto);

	/**
	 * @param beautyDefaultImagesDto
	 * @return
	 */
	@NoPersistentProperty("imageSeq")
	public int update(BeautyDefaultImagesDto beautyDefaultImagesDto);

	/**
	 * @param beautyDefaultImagesDto
	 * @return
	 */
	public int delete(BeautyDefaultImagesDto beautyDefaultImagesDto);

}
