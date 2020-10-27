/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.util.List;

import jp.co.groony.hm.dao.NewsLetterSignDao;
import jp.co.groony.hm.dto.NewsLetterSignDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * ニュースレター署名選択画面
 * @author shirokawa
 *
 */
public class Hmma02617Logic extends Hmma026Logic {

	/**
	 * ニュースレター署名DAO
	 */
	public NewsLetterSignDao nlsDao;
	
	/**
	 * ニュースレター署名取得
	 * @param
	 * @return
	 */
	public List<NewsLetterSignDto> selectNewsLetterSign(final Integer companyCd){
		return this.nlsDao.selectByCompanyCd(companyCd);
	}
	
	/**
	 * 署名全件数取得
	 * @return
	 */
	public int selectSignatureAllCnt( final Integer companyCd ) {

		return this.nlsDao.selectCntByCompanyCd( companyCd );
	}	
	
	/**
	 * 署名一覧取得
	 * @param
	 * @return
	 */
	public List<NewsLetterSignDto> selectSignature( final Hmma02617Page page ) {
	
		return this.nlsDao.selectByCompanyCdLimit(
				page.getHansokuUserDto().getCompanyCd(),
				page.sortType02617,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}	
	
	/**
	 * ニュースレター署名削除
	 * @param
	 * @return
	 */
	public Integer deleteNewsLetterSign(NewsLetterSignDto nlsDto){
		Integer cnt = this.nlsDao.delete(nlsDto);
		return cnt;
	}

	/**
	 * 更新
	 * @return
	 */
	public int doUpdate( final Hmma02617Page page ) {
		
		int cnt = 0;
		int intLoop = 0;
		for( NewsLetterSignDto newsLetterSignDto : page.nlsItems ) {
			
			if( null == newsLetterSignDto.getNlsNo() ) {
				int maxNo = this.nlsDao.selectMaxNo( page.getHansokuUserDto().getCompanyCd() );
				newsLetterSignDto.setNlsNo( maxNo + 1 );
				newsLetterSignDto.setNlsName(page.nlsItems.get(intLoop).getNlsName());
				newsLetterSignDto.setNlsText(page.nlsItems.get(intLoop).getNlsTextView());
				
				newsLetterSignDto.setCompanyCd( page.getHansokuUserDto().getCompanyCd() );
				newsLetterSignDto.setRegUser( page.getHansokuUserDto().getHaUserId() );
				newsLetterSignDto.setRegDate( GrDate.getSysTimestamp() );
				newsLetterSignDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
				newsLetterSignDto.setTimestamp( GrDate.getSysTimestamp() );
				
				cnt += this.nlsDao.insert( newsLetterSignDto );
			} else {
				try {
					// 更新
					newsLetterSignDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
					newsLetterSignDto.setNlsName(page.nlsItems.get(intLoop).getNlsName());
					newsLetterSignDto.setNlsText(page.nlsItems.get(intLoop).getNlsTextView());
					
					cnt += this.nlsDao.update( newsLetterSignDto );
					
				} catch ( NotSingleRowUpdatedRuntimeException e ) {
					
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}
			intLoop++;
		}
		
		return cnt;
	}	
	
	
}
