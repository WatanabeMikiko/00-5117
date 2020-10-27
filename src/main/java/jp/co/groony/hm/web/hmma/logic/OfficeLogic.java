/**
 *
 */
package jp.co.groony.hm.web.hmma.logic;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;

import org.seasar.framework.util.StringUtil;



/**
 * オフィス共通ロジック
 * @author kyoya
 *
 */
public class OfficeLogic{

	/**
	 * オフィスDAO
	 */
	public OfficeDao officeDao;

/*----------------------------------------------*/
/* メソッド											*/
/*----------------------------------------------*/


	/**
	 * オフィスリスト取得（フォームリストタイプ）
	 * @param companyCd			会社コード
	 * @param priorityToShort	略称優先
	 * @return　List<FormListDto>オフィスリスト
	 */
	public List<FormListDto> getOfficeCdLis(
			Integer companyCd,
			boolean priorityToShort ) {

		//オフィスリスト生成
		List<OfficeDto> officeLis = officeDao.selectByCompanyCd(companyCd);

		//フォームリスト生成
		List <FormListDto> tgFormLis = new ArrayList<FormListDto>();
		//店舗リストをフォームリスト型に変換
		for( OfficeDto dto : (List<OfficeDto>) officeLis ){
			if (priorityToShort && !StringUtil.isEmpty(dto.getOfNameShort())) {
				tgFormLis.add(new FormListDto(dto.getOfNameShort(),dto.getOfficeCd().toString()));
			}
			else {
				tgFormLis.add(new FormListDto(dto.getOfName(),dto.getOfficeCd().toString()));
			}
		}
		//フォーム型店舗リストを返す。
		return tgFormLis;
	}
}
