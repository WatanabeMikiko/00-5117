/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma007;

import jp.co.groony.hm.dao.MailSignatureDao;
import jp.co.groony.hm.dto.MailSignatureDto;
import jp.co.groony.util.GrDate;





/**
 * メルマガ署名登録画面
 * @author ikemoto
 *
 */
public class Hmma00705Logic extends Hmma007Logic {

	/**
	 * メルマガ署名TBL DAO
	 */
	public MailSignatureDao mailMagazineSignatureDao;


	/**
	 * 署名取得
	 * @param
	 * @return
	 */
	public MailSignatureDto getSig( final Integer companyCd, Integer mmsNo ) {

		return mailMagazineSignatureDao.selectById(companyCd, mmsNo);

	}

	/**
	 * 署名登録
	 * @param
	 * @return
	 */
	public void regSig( final Hmma00705Page page ) {

   		MailSignatureDto dto = new MailSignatureDto();

		//新規登録
		if (page.selectedMmsNo == null) {

    		Integer mmsNo = this.mailMagazineSignatureDao.selectMaxNo(page.getHansokuUserDto().getCompanyCd());
    		if (mmsNo == null) {
    			mmsNo = 1;
    		} else {
    			mmsNo++;
    		}
    		dto.setSigNo(mmsNo);
    		dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
    		dto.setSigName(page.mmsName);
    		dto.setSigText(page.mmsText);
    		dto.setRegDate(GrDate.getSysTimestamp());
    		dto.setRegUser(page.getHansokuUserDto().getHaUserId());
    		dto.setTimestamp(GrDate.getSysTimestamp());
    		dto.setUpdUser(page.getHansokuUserDto().getHaUserId());

    		this.mailMagazineSignatureDao.insert(dto);
		} else {
		//更新
			dto = this.mailMagazineSignatureDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.selectedMmsNo);

    		dto.setSigName(page.mmsName);
    		dto.setSigText(page.mmsText);
    		dto.setTimestamp(page.updDate);
    		dto.setUpdUser(page.getHansokuUserDto().getHaUserId());

    		this.mailMagazineSignatureDao.update(dto);
		}
	}
}
