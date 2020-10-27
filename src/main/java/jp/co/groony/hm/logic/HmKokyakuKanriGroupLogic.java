/**
 * 
 */
package jp.co.groony.hm.logic;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.KokyakuKanriGroupDao;
import jp.co.groony.hm.dao.KokyakuKanriGroupLinkDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupLinkDto;

/**
 * 顧客グループに関する共通ロジック
 * @author ootsubo
 *
 */
public class HmKokyakuKanriGroupLogic {
	/**
	 * 顧客グループ共通DAO
	 */
	public KokyakuKanriGroupDao kokyakuKanriGroupDao;
	
	/**
	 * 顧客グループ共通DAO
	 */
	public KokyakuKanriGroupLinkDao kokyakuKanriGroupLinkDao;
	
	/**
	 * 顧客グループ一覧取得処理
	 * @param companyCd
	 * @return
	 */
	public List<KokyakuKanriGroupDto> getKyaKanrilGrpList( final Integer companyCd ) {
		
		return this.kokyakuKanriGroupDao.selectByCompanyCd( companyCd );
	}
	
	/**
	 * 顧客グループ一覧取得処理
	 * @author ootsubo
	 * @return
	 */
	public List<FormListDto> getKyaKanrilGrpFormList( final Integer companyCd ) {
	
		List<KokyakuKanriGroupDto> kyaKanriGrpList = 
			this.kokyakuKanriGroupDao.selectByCompanyCd( companyCd );
		
		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		
    	for( KokyakuKanriGroupDto kyaKanriGrpDto : kyaKanriGrpList ) {
    		
    		 final FormListDto fldto = 
    			 new FormListDto( kyaKanriGrpDto.getKokyakuGroupName(), kyaKanriGrpDto.kokyakuGroupCode.toString() );
    		 
    		 formList.add(fldto);
    	}

	    return formList;
	}
	
	/**
	 * ジョイントメール受信振分規則にマッチするか判断
	 * @param companyCd
	 * @return
	 */
	public KokyakuKanriGroupLinkDto getKyaKanrilGrpLink( final Integer kokyakuGroupCode, final Integer kokyakuCd ) {
		
		return this.kokyakuKanriGroupLinkDao.selectById( kokyakuGroupCode, kokyakuCd );
	}
	
	/**
	 * 顧客グループの取得
	 * @param kokyakuGroupCode
	 * @return
	 */
	public KokyakuKanriGroupDto getKyaKanrilGrp( final Integer kokyakuGroupCode ) {
		
		if (kokyakuGroupCode == null) {
			return new KokyakuKanriGroupDto();
		}
		return this.kokyakuKanriGroupDao.selectById( kokyakuGroupCode );
	}
	
	
}
