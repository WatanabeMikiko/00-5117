/**
 *
 */
package jp.co.groony.hm.logic;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GenerationDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GenerationDto;

/**
 * 年代に関する共通ロジック
 *
 * @author kyoya
 *
 */
public class GenerationLogic {

	/**
	 * 年代DAO
	 */
	public GenerationDao generationDao;

	/**
	 * 年代のリスト取得
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getFormList(final Integer companyCd) {

		// フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		// 年代マスタ（会社単位）取得
		final List<GenerationDto> genList = this.generationDao
				.selectListByCompanyCd(companyCd);

		for (GenerationDto dto : genList) {
			final FormListDto fldto = new FormListDto(dto.getGenName(), dto
					.getGenerationCd().toString());
			formList.add(fldto);
		}

		return formList;
	}

	/**
	 * 年代の名称取得
	 * @param companyCd
	 * @param generationCd
	 * @return
	 */
	public String getGenerationName(final Integer companyCd,
			final String generationCd) {

		GenerationDto dto = generationDao.selectById(companyCd, generationCd);

		if (dto == null) {
			return null;
		}

		return dto.getGenName();
	}
}
