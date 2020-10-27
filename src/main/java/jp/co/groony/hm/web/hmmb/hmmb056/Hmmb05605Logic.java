/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb056;

import jp.co.groony.hm.dto.BbsWriteDataDto;




/**
 * 掲示板Top - モバイル
 * @author shimajiri
 *
 */
public class Hmmb05605Logic extends Hmmb056Logic{
	
	public String bbsUploodFileName(Integer companyCd,long bbsCategoryCd,long bbsThreadCd,long bbsWriteDataCd){
		BbsWriteDataDto dto = this.bbsWriteDataDao.selectById(companyCd, bbsCategoryCd, bbsThreadCd, bbsWriteDataCd);
		return dto.getBbsUploadImgPath();
	}

	
}