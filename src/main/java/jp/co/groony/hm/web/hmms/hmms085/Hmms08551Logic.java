package jp.co.groony.hm.web.hmms.hmms085;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.OfficeDto;

/**
 * LiveMembersオリーブスパ用店舗一覧取得 ロジック
 * @author shirokawa
 */
public class Hmms08551Logic extends Hmms085Logic {

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * 店舗コード一覧取得
	 * @param companyCd
	 * @return
	 */
	public List<Integer> getOfficeCdList(Integer companyCd) {
		List<Integer> officeCdList = new ArrayList<Integer>();
		List<OfficeDto> officeDtoList = this.officeDao.selectByCoCd(companyCd);
		for(OfficeDto officeDto : officeDtoList) {
			officeCdList.add(officeDto.getOfficeCd());
		}
		return officeCdList;
	}

}
