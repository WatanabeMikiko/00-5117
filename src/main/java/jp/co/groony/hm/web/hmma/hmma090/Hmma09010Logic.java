/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SequenceDao;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.util.GrDate;

/**
 * 職業メンテナンス　ロジック
 * @author matuda
 *
 */
public class Hmma09010Logic extends Hmma090Logic {
	
	/**
	 * シーケンスDAO
	 */
	public SequenceDao sequenceDao;

	/**
	 * 汎用マスタ（会社単位）インサート
	 */
	public int insCHanyouMast(final Hmma09010Page page){
		
		CHanyouMastDto chmDto = new CHanyouMastDto();
		
		//データ設定
		chmDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		chmDto.setHanyouCd(HmConst.HCD_JOB_CD);
		Integer itemCd = this.sequenceDao.getNextvalSyogItemcdSeq();
		chmDto.setItemCd(itemCd.toString());
		chmDto.setItemName(page.itemNameForIns);
		chmDto.setDspOrder(page.dspOrderForIns);
		chmDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
				
		int cnt = this.cHanyouMastDao.insert(chmDto);
		
		return cnt;
	}
	
	/**
	 * 職業の削除（汎用マスタ）
	 */
	public int delCHanyouMast(final CHanyouMastDto cHanyouMastDto){
	
		//削除
		int delcnt = this.cHanyouMastDao.delete(cHanyouMastDto);
		
		return delcnt;
	}
}
