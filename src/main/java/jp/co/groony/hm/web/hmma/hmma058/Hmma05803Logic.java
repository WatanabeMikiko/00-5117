/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma058;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.MailProFolderDao;
import jp.co.groony.hm.dao.ReceiptMailDataDao;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.ReceiptMailDataDto;




/**
 * 新着メール表示ガジェット ロジック
 * @author ootsubo
 *
 */
public class Hmma05803Logic extends Hmma058Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * ジョイントメールフォルダTBL DAO
	 */
	public MailProFolderDao mailProFolderDao;
	
	/**
	 * 受信メールデータTBL DAO
	 */
	public ReceiptMailDataDao receiptMailDataDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * フォルダ単位での新着メールリスト取得
	 */
	public List<MailProFolderDto> getMpfList( final Integer companyCd, final String haUserId ) {
		
		List<MailProFolderDto> mpfList = 
			this.mailProFolderDao.selectGadgetDispMpf( companyCd, haUserId );
		
		Integer dispLimit = 
			this.hmCommonLogic.getIntegerParam( null, null, "mail.gadget.disp.limit" );
		if( null == dispLimit ) {
			dispLimit = 5;
		}
		
		List<MailProFolderDto> retList = new ArrayList<MailProFolderDto>();
		for( MailProFolderDto mpfDto : mpfList ) {
			
			List<ReceiptMailDataDto> li =
				this.receiptMailDataDao.selectGadgetDispRmd( companyCd, mpfDto.getMpaNo(), mpfDto.getMpfNo(), dispLimit );
			
			if( null != li && 0 < li.size() ) {	
				mpfDto.setRmdItems( li );
				retList.add( mpfDto );
			}
		}
		
		return retList;
	}
}
