/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import jp.co.groony.hm.dao.EnqueteDao;
import jp.co.groony.hm.dao.EnqueteExpDao;
import jp.co.groony.hm.dto.EnqueteExpDto;


/**
 * アンケート－回答フォーム作成
 * @author ootsubo
 *
 */
public class Hmma01320Logic extends Hmma013Logic {

	/**
	 * アンケートTBL DAO
	 */
	public EnqueteDao enqueteDao;

	/**
	 * アンケートTBL拡張 DAO
	 */
	public EnqueteExpDao enqueteExpDao;

	/**
	 * アンケート情報DTO 取得
	 * @param enqNo
	 * @return
	 */
	public EnqueteExpDto getEnqueteDto( final Integer companyCd, final Integer enqNo ) {

		EnqueteExpDto EnqueteExpDto =
			this.enqueteExpDao.selectByIdJoinSenq( companyCd, enqNo );

		return EnqueteExpDto;
	}

	/**
	 * アンケートフォームの更新
	 * @param enqNo
	 * @return
	 */
	public void updateEnqeteForm( final Hmma01320Page page ) {

		this.enqueteDao.updateEnqueteForm(
				page.getHansokuUserDto().getCompanyCd(), page.enqNo, page.enqOpenType, page.enqSendClient, page.bgcolfield, page.fontcolfield, page.bdcolfield, page.linktext, page.getHansokuUserDto().getHaUserId() );

	}
}
