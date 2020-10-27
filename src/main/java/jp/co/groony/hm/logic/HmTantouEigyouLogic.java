/**
 * 
 */
package jp.co.groony.hm.logic;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.TantouEigyouDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.TantouEigyouDto;

/**
 * 担当営業に関する共通ロジック
 * @author ootsubo
 *
 */
public class HmTantouEigyouLogic {
	/**
	 * 担当営業共通DAO
	 */
	public TantouEigyouDao tantouEigyouDao;
	
	/**
	 * 担当営業一覧取得処理
	 * @author ootsubo
	 * @param taRole：役割（指定しない場合はnullを渡す）
	 * @return
	 */
	public List<FormListDto> getTaEigyouList( final String taRole ) {
	
		List<TantouEigyouDto> taEiDtoList = this.tantouEigyouDao.selectByRole( taRole );
		
		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		
		 for( TantouEigyouDto taEiDto : (List<TantouEigyouDto>) taEiDtoList ) {
			
			 final FormListDto fldto = new FormListDto(taEiDto.getTaName(), taEiDto.getTaEigyoCd());
			 formList.add(fldto);
		 }

	    return formList;
	}
}
