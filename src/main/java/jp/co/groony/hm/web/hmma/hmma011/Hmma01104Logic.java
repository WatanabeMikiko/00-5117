/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma011;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PopDataDao;
import jp.co.groony.hm.dto.PopDataDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

/**
 * POPデザイン一覧画面
 * @author ikemoto
 *
 */
public class Hmma01104Logic extends HmmaLogic {

	/**
	 * POPデータテーブル共通DAO
	 */
	public PopDataDao popDataDao;

	/**
	 * POPデータ一覧取得
	 * 指定された列数でリストをまとめる
	 * @param
	 * @return
	 */
	public List<PopDataRowDto> selectPopData(Integer pcNo, int col, Integer CompanyCd, int dispCntFrom, int dispCnt) throws IOException {

		List<PopDataDto> popDataList =
			this.popDataDao.selectByCategoryNo(
					pcNo, this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY),
					CompanyCd.toString(),dispCntFrom, dispCnt);

		List<PopDataRowDto> rowList = new ArrayList<PopDataRowDto>();
		PopDataRowDto rowDto = new PopDataRowDto();
		rowDto.setPopDataColItems(new ArrayList<PopDataDto>());

		if (col <= 0) {
			return rowList;
		}
		if (popDataList == null || popDataList.size() <= 0) {
			return rowList;
		}

        for(int i = 0; i < popDataList.size(); i++) {
        	if (i != 0 && (i % col) == 0) {
        		rowList.add(rowDto);
        		rowDto = new PopDataRowDto();
        		rowDto.setPopDataColItems(new ArrayList<PopDataDto>());
        	}
        	rowDto.getPopDataColItems().add(popDataList.get(i));
        }
        if (rowDto.getPopDataColItems().size() > 0) {
        	rowList.add(rowDto);
        }
		return rowList;
	}

	/**
	 * 件数取得
	 * @param strPcNo
	 * @param companyCd
	 * @return
	 */
	public Integer getDataCount(Integer pcNo, Integer companyCd) {
		Integer intVar = 0;
		intVar = this.popDataDao.getSelectedCategoryNoCount(pcNo, companyCd.toString());
		return intVar;
	}

}
