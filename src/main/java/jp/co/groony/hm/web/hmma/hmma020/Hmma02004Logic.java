/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma020;

import java.util.List;

import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.SendMailSignatureDao;
import jp.co.groony.hm.dto.SendMailSignatureDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * 署名一覧
 * @author ootsubo
 *
 */
public class Hmma02004Logic extends Hmma020Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 汎用マスタテーブルDAO
	 */
	public HanyouMastDao hanyouMastDao;
	
	/**
	 * 顧客テーブルDAO
	 */
	public KokyakuDao kokyakuDao;
	
	/**
	 * 署名テーブルDAO
	 */
	public SendMailSignatureDao sendMailSignatureDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 署名全件数取得
	 * @return
	 */
	public int selectSignatureAllCnt( final Integer companyCd ) {

		return this.sendMailSignatureDao.selectCntByCompanyCd( companyCd );
	}
	
	/**
	 * 署名一覧取得
	 * @param
	 * @return
	 */
	public List<SendMailSignatureDto> selectSignature( final Hmma02004Page page ) {
	
		return this.sendMailSignatureDao.selectByCompanyCd(
				page.getHansokuUserDto().getCompanyCd(),
				page.sortType02004,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}
	
	/**
	 * 更新
	 * @return
	 */
	public int doUpdate( final Hmma02004Page page ) {
		
		int cnt = 0;
		
		for( SendMailSignatureDto smsDto : page.signatureItems ) {
			
			if( null == smsDto.getSmsNo() ) {
				int maxNo = this.sendMailSignatureDao.selectMaxNo( page.getHansokuUserDto().getCompanyCd() );
				smsDto.setSmsNo( maxNo + 1 );
				smsDto.setCompanyCd( page.getHansokuUserDto().getCompanyCd() );
				smsDto.setRegUser( page.getHansokuUserDto().getHaUserId() );
				smsDto.setRegDate( GrDate.getSysTimestamp() );
				smsDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
				smsDto.setTimestamp( GrDate.getSysTimestamp() );
				
				cnt += this.sendMailSignatureDao.insert( smsDto );
			} else {
				try {
					// 更新
					smsDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
					cnt += this.sendMailSignatureDao.update( smsDto );
					
				} catch ( NotSingleRowUpdatedRuntimeException e ) {
					
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}
		}
		
		return cnt;
	}
	
	/**
	 * 削除
	 * @param
	 * @return 削除件数
	 */
	public int doDelete( final Hmma02004Page page ) {
		
		int cnt = 0;
		
		for( SendMailSignatureDto smsDto : page.signatureItems ) {
			
			if( true == smsDto.isChkFlgInput() ) {
				try {
					// 削除
					cnt += this.sendMailSignatureDao.delete( smsDto );
					
				} catch ( NotSingleRowUpdatedRuntimeException e ) {
					
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}
		}
		
		return cnt;
	}
}
