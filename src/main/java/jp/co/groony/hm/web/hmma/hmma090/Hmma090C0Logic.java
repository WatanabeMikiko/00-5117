/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 新規客簡易登録設定 ロジック
 * @author m.kayahara
 *
 */
public class Hmma090C0Logic extends Hmma090Logic {

	/**
	 * 汎用マスタTBL Dao
	 */
	public HanyouMastDao hanyouMastDao;	
	
	
	public int getTotalTenpoCount( Integer companyCd ) {
		return this.posSystemManageDao.selectByIdList(companyCd).size();
	}
	
	/**
	 * 削除猶予区分のselectタグの中身
	 * @return
	 */
	public List<FormListDto> getDelGracePeriodKbnList(){

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		List<HanyouMastDto> gracePeriodList = this.hanyouMastDao.selectByHanyouCd(HmConst.HCD_SIMPLE_KYA_DEL_GRACE_PERIOD_KBN);
		for( HanyouMastDto dto:gracePeriodList ){
			final FormListDto fldto = new FormListDto(dto.getItemName(),dto.getItemCd());
			formList.add(fldto);
		}

		return formList;
	}

	
	/**
	 * 表示用のPOS管理DTO情報を取得する
	 * 
	 * @param page	Hmma090C0Pageクラス
	 * @return		POS管理DTOのリスト
	 */
	public List<PosSystemManageDto> selectToPosSystemManage( Hmma090C0Page page ){
		List<PosSystemManageDto> posSystemManageList = new ArrayList<PosSystemManageDto>();
		
		List<TenpoGroupMappingDto> tenpoGroupMappingList = 
			this.tenpoGroupMappingDao.selectByTenpoGNoCnt(
					page.getHansokuUserDto().getTenpoGroupNo(),
					(page.dispCntFrom-1),
					(page.dispCntTo-page.dispCntFrom+1));
//					page.dispCntFrom-1,to);
		
		for(TenpoGroupMappingDto tenpoGroupMappingDto:tenpoGroupMappingList){
			posSystemManageList.add(this.posSystemManageDao.selectDelGracePeriodKbnByTenpoGroupNo( tenpoGroupMappingDto.getCompanyCd() , tenpoGroupMappingDto.getOfficeCd() ) );
		}
		return posSystemManageList;
	}
	
	/**
	 * 更新メソッド
	 */
	public void update(Hmma090C0Page page){

		for(PosSystemManageDto dto : page.posSystemManageItems){
			PosSystemManageDto posManageDto = this.posSystemManageDao.selectByCoOfId( dto.getCompanyCd() , dto.getOfficeCd() );

			if( null != posManageDto ) {
				posManageDto.setUpdUser(page.getHansokuUserDto().getHaUserId() );
				posManageDto.setPsmSimpleKyaDelGracePeriodKbn( dto.getPsmSimpleKyaDelGracePeriodKbn() );
			
				try{
					posSystemManageDao.update(posManageDto);
				} catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}
		}
	}	
}
