/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.ConsumerKbnDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 年代マスタテーブルDAO
 * @author n.shinki
 *
 */
@S2Dao(bean=ConsumerKbnDto.class)
public interface ConsumerKbnDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<ConsumerKbnDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @return
	 */
	@Arguments("consumer_kbn_no")
	public ConsumerKbnDto selectById(Integer consumerKbnNo);

	/**
	 * 会社コードによる検索
	 * @param companyCd
	 * @return
	 */
	@Sql("SELECT consumer_kbn_cd AS item_cd, consumer_kbn_name AS item_name, * FROM consumer_kbn WHERE company_cd = /*companyCd*/ ORDER BY dsp_order")
	@Arguments("companyCd")
	public List<ConsumerKbnDto> selectListByCompanyCd(Integer companyCd);

	/**
	 * 年代種別コードによる検索
	 * @param companyCd
	 * @return
	 */
	@Arguments({"company_cd", "consumer_kbn_cd"})
	public ConsumerKbnDto selectByConsumerKbnCd(Integer companyCd, String consumerKbnCd);

/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(ConsumerKbnDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(ConsumerKbnDto dto);

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(ConsumerKbnDto dto);


	/**
	 * 年代種別連番シーケンスを取得する
	 * @return consumer_kbn_no
	 */
	@Sql( "SELECT NEXTVAL('consumer_kbn_consumer_kbn_no_seq') AS seq")
	public Integer getNextvalConsumerKbnNoSeq();

	/**
	 * 年代コードが一致するレコードを削除
	 * @author kyoya
	 * @param companyCd
	 * @param generationCd
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"consumer_kbn " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND " +
				"generation_cd = /*generationCd*/ "
			)
	@Arguments( {"companyCd", "generationCd"})
	public void deleteByGenerationCd(Integer companyCd, String generationCd);

	/**
	 * 年代種別名の取得（文字数制限）
	 * @author n.shinki
	 * @param companyCd
	 * @param cutItemNameSize
	 * @return
	 */
	@Sql(
			"SELECT " +
			"/*IF cutItemNameSize != null */CASE WHEN /*cutItemNameSize*/10 < CHAR_LENGTH( consumer_kbn_name ) THEN SUBSTR( consumer_kbn_name,1,/*cutItemNameSize*/10) || '...' ELSE consumer_kbn_name END AS cutItemNameDsp,/*END*/" +
			" consumer_kbn_cd AS item_cd, " +
			" consumer_kbn_name AS item_name, " +
			" * " +
			"FROM " +
				"consumer_kbn " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"ORDER BY dsp_order ASC "
			)
	@Arguments( {"companyCd", "cutItemNameSize"})
	public List<ConsumerKbnDto> selectCutConsumerKbnNameDsp(Integer companyCd, Integer cutItemNameSize);


	/**
	 * 年代と性別から種別を取得する
	 * @param companyCd
	 * @param generationCd
	 * @param sex
	 * @return
	 */
	@Sql(" SELECT " +
			"  * " +
			" FROM  " +
			"  consumer_kbn " +
			" WHERE " +
			"  company_cd = /*companyCd*/ " +
			" AND generation_cd = /*generationCd*/ " +
			" AND sex = /*sex*/")
	@Arguments({"companyCd", "generationCd", "sex"})
	public ConsumerKbnDto selectByNendaiSex(Integer companyCd, String generationCd, String sex);;

//	/**
//	 * 年代種別名の取得（コード指定）
//	 * @author n.shinki
//	 * @param companyCd
//	 * @param customerKbnCd
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//			" consumer_kbn_name " +
//			"FROM " +
//				"consumer_kbn " +
//			"WHERE " +
//				"company_cd = /*companyCd*/ " +
//			"AND " +
//				"consumer_kbn_cd = /*consumerKbnCd*/"
//			)
//	@Arguments( {"companyCd", "consumerKbnCd"})
//	public String selectCutConsumerKbnNameByConsumerKbnCd(Integer companyCd, String consumerKbnCd);

	/**
	 * 年代種別設定
	 * @param companyCd
	 * @return
	 */
	@Sql("SELECT ins_consumer_kbn_default(/*companyCd*/)")
	@Arguments({"companyCd"})
	public void selectInsConsumerKbnDefault(Integer companyCd);
}
