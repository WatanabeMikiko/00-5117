package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.CreateCsvFileTaskDto;

/**
 * CSV作成バッチ制御DAO
 * @author k.nishikawa
 *
 */
@S2Dao(bean=CreateCsvFileTaskDto.class)
public interface CreateCsvFileTaskDao {

	public CreateCsvFileTaskDto[] selectAll();

	@Arguments({ "company_cd", "proc_no" })
	public CreateCsvFileTaskDto selectById(Integer companyCd, Integer procNo);

	public int insert(CreateCsvFileTaskDto createCsvFileTaskDto);

	public int update(CreateCsvFileTaskDto createCsvFileTaskDto);

	public int delete(CreateCsvFileTaskDto createCsvFileTaskDto);

	@Sql("SELECT * "
			+ "FROM create_csv_file_task "
			+ "WHERE company_cd = /*companyCd*/ "
			+ "AND proc_stat = /*procStat*/ "
			+ "AND param_cd = /*paramCd*/ "
			+ "ORDER BY param_value DESC "
			+ "/*IF limit != null*/LIMIT /*limit*/ /*END*/ ")
	@Arguments( { "companyCd", "procStat", "paramCd", "limit" })
	public List<CreateCsvFileTaskDto> selectTask(Integer companyCd, String procStat, String paramCd, Integer limit);

}
