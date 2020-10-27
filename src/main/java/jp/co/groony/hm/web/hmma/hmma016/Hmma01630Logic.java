/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.util.List;

import jp.co.groony.hm.dto.MailProStatDto;

import org.seasar.framework.exception.SRuntimeException;



/**
 * ジョイントメール状況の設定画面
 * @author ootsubo
 *
 */
public class Hmma01630Logic extends Hmma016Logic {
	
	/**
	 * 状況一覧取得
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	public List<MailProStatDto> getMpsList( final Integer companyCd, final Integer mpaNo ) {
		
		return this.mailProStatDao.selectByCompanyCdMpaNo( companyCd, mpaNo, null );
	}
	
	/**
	 * 入力値の重複チェック
	 * @param mpsList
	 * @param mpsName
	 * @param selectedIdx
	 */
	public void validateInputData
	( final List<MailProStatDto> mpsList, final String mpsName, final Integer mpsDispOrder, final Integer selectedIdx ) {
		
		int i = 0;
		for( MailProStatDto mpsDto : mpsList ) {
			
			if( null == selectedIdx || i != selectedIdx ) {
				
				// 状況名称の重複チェック
				if( mpsDto.getMpsName().equals( mpsName ) ) {
					throw new SRuntimeException( "Wapp1203" );
				}
			}
			
//			// 表示順序の重複チェック
//			if( null != mpsDto.getMpsDispOrder() 
//					&& mpsDto.getMpsDispOrder().equals( mpsDispOrder ) ) {
//				throw new SRuntimeException( "Wapp1205" );
//			}
			
			i++;
		}
	}
	
	/**
	 * 削除許可
	 * @param companyCd
	 * @param mpsNo
	 */
	public void validateDelete( final Integer companyCd, final Integer mpsNo ) {
		
		// 既にメール受信データに割り当てられている状態は削除できない
		int recCnt = this.receiptMailDataDao.selectCntByMps( companyCd, mpsNo );
		int sendCnt = this.sendMailDataDao.selectCntByMps( companyCd, mpsNo );
		
		if( 0 < recCnt || 0 < sendCnt ) {
			throw new SRuntimeException( "Eapp1203" );
		}
	}
	
	/**
	 * 状況登録
	 *
	 */
	public void insertMps( final MailProStatDto mpsDto ) {
		
		this.mailProStatDao.insert( mpsDto );
	}
	
	/**
	 * 状況更新
	 *
	 */
	public int updateMps( final MailProStatDto mpsDto ) {
		
		return this.mailProStatDao.update( mpsDto );
	}
	
	/**
	 * 状況 表示順序一括更新
	 *
	 */
	public int updateMpsList( final List<MailProStatDto> mpsDtoList, final String haUserId ) {
		
		int cnt = 0;
		
		for( MailProStatDto mpsDto : mpsDtoList ) {
			
			mpsDto.setUpdUser( haUserId );
			
			cnt += this.mailProStatDao.update( mpsDto );
		}
		
		return cnt;
	}
	
	/**
	 * 状況削除
	 * @param mpsDto
	 * @return
	 */
	public int deleteMps( final MailProStatDto mpsDto ) {
		
		return this.mailProStatDao.delete( mpsDto );
	}
}
