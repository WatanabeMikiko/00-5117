/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.dto.NewsLetterPeriodDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;



/**
 * ニュースレターTOP　ロジック
 * @author shimajiri
 *
 */
public class Hmma02640Logic extends Hmma026Logic {
	
	/**
	 * 自動マーケティング設定
	 */
	public int setPosSystemManage(final Hmma02640Page page) throws Exception{
		
		//開始年月日と終了年月日の大小チェック
		if(page.psmNewsLetterStart.compareTo(page.psmNewsLetterEnd) > 0){
			throw new SRuntimeException("Wapp1261");
		}
	
		NewsLetterPeriodDto nlDto = new NewsLetterPeriodDto();
		int cnt;
		
		//元データが存在しない場合は追加、存在する場合は更新。
		if(page.nlPeriodDto == null){
			
			//データ設定
			nlDto.setTenpoGroupNo(Integer.valueOf(page.schTenpoGroup));
			nlDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			nlDto.setPsmNewsLetterStart(page.psmNewsLetterStart);
			nlDto.setPsmNewsLetterEnd(page.psmNewsLetterEnd);
			nlDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			nlDto.setRegDate(GrDate.getSysTimestamp());
			nlDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			nlDto.setTimestamp(GrDate.getSysTimestamp());
			
			//追加
			cnt = this.newsLetterPeriodDao.insert(nlDto);
			FacesMessageUtil.addInfoMessage("Iapp1267");
			
		}else{
			
			//元データ
			nlDto = page.nlPeriodDto;
			
			//データ設定
			nlDto.setPsmNewsLetterStart(page.psmNewsLetterStart);
			nlDto.setPsmNewsLetterEnd(page.psmNewsLetterEnd);
			
			nlDto.setUpdUser(page.getHansokuUserDto().getHaUserId());

			//更新
			try{
				cnt = this.newsLetterPeriodDao.update(nlDto);
				FacesMessageUtil.addInfoMessage("Iapp1267");
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}
		
		return cnt;

	}
	
}
