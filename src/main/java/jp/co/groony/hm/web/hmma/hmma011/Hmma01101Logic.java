/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma011;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PopDesignDao;
import jp.co.groony.hm.dto.PopDesignDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

/**
 * POPデザイン一覧画面
 * @author ikemoto
 *
 */
public class Hmma01101Logic extends HmmaLogic {

	/**
	 * POPデザインテーブル共通DAO
	 */
	public PopDesignDao popDesignDao;

	/**
	 * POPデザイン一覧取得
	 * 指定された列数でリストをまとめる
	 * @param
	 * @return
	 */
	public List<PopDesignRowDto> selectPopDesign(Integer pcNo, int col, int dispCntFrom, int dispCnt) throws IOException {

		List<PopDesignDto> popDesList = this.popDesignDao.selectByCategoryNo(pcNo, this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY), dispCntFrom, dispCnt);

		List<PopDesignRowDto> rowList = new ArrayList<PopDesignRowDto>();
		PopDesignRowDto rowDto = new PopDesignRowDto();
		rowDto.setPopDesignColItems(new ArrayList<PopDesignDto>());

		if (col <= 0) {
			return rowList;
		}
		if (popDesList == null || popDesList.size() <= 0) {
			return rowList;
		}

        for(int i = 0; i < popDesList.size(); i++) {
        	if (i != 0 && (i % col) == 0) {
        		rowList.add(rowDto);
        		rowDto = new PopDesignRowDto();
        		rowDto.setPopDesignColItems(new ArrayList<PopDesignDto>());
        	}
        	rowDto.getPopDesignColItems().add(popDesList.get(i));
        }
        if (rowDto.getPopDesignColItems().size() > 0) {
        	rowList.add(rowDto);
        }
		return rowList;
	}

	/**
	 *
	 * @param strPcNo
	 * @return
	 */
	public Integer getDataCount(Integer pcNo) {
		Integer intVar = 0;
		intVar = this.popDesignDao.selectedCategoryCount(pcNo);
		return intVar;
	}

}
