package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.RinxDailyReportDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * RINX専用日報DAO
 * @author t.kitagawa
 *
 */
@S2Dao(bean=RinxDailyReportDto.class)
public interface RinxDailyReportDao {

	/**
	 * 全件取得
	 * @return
	 */
	public RinxDailyReportDto[] selectAll();

	/**
	 * 主キーでの単一レコード取得
	 * @param companyCd 会社コード
	 * @param officdCd 店舗コード
	 * @param openDate 営業日
	 * @return
	 */
	@Arguments({"company_cd", "office_cd", "open_date"})
	public RinxDailyReportDto selectById(Integer companyCd, Integer officdCd, String openDate);

	/**
	 * 登録
	 * @param dto
	 */
	public void insert(RinxDailyReportDto dto);

	/**
	 * 更新
	 * @param dto
	 */
	public void update(RinxDailyReportDto dto);

	/**
	 * 削除
	 * @param dto
	 */
	public void delete(RinxDailyReportDto dto);
}
