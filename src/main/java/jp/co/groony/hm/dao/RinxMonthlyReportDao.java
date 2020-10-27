package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.RinxMonthlyReportDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * RINX専用月報DAO
 * @author t.kitagawa
 *
 */
@S2Dao(bean=RinxMonthlyReportDto.class)
public interface RinxMonthlyReportDao {

	/**
	 * 全件取得
	 * @return
	 */
	public RinxMonthlyReportDto[] selectAll();

	/**
	 * 主キーでの単一レコード取得
	 * @param companyCd 会社コード
	 * @param officdCd 店舗コード
	 * @param openMonth 営業月
	 * @return
	 */
	@Arguments({"company_cd", "office_cd", "open_month"})
	public RinxMonthlyReportDto selectById(Integer companyCd, Integer officdCd, String openMonth);

	/**
	 * 登録
	 * @param dto
	 */
	public void insert(RinxMonthlyReportDto dto);

	/**
	 * 更新
	 * @param dto
	 */
	public void update(RinxMonthlyReportDto dto);

	/**
	 * 削除
	 * @param dto
	 */
	public void delete(RinxMonthlyReportDto dto);
}
