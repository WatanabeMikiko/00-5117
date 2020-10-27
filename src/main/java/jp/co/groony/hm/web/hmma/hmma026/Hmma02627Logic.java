/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.util.List;

import jp.co.groony.hm.dao.NlTestReciverDao;
import jp.co.groony.hm.dto.NlTestReciverDto;

/**
 * テスト送信先履歴一覧画面
 * @author ikemoto
 *
 */
public class Hmma02627Logic extends Hmma026Logic {
	
	/**
	 * 送信元履歴TBL DAO
	 */
	public NlTestReciverDao nlTestReciverDao;

	/**
	 * 送信先履歴一覧取得
	 * @param
	 * @return
	 */
	public List<NlTestReciverDto> selectMailReciver(final Integer companyCd){

		return this.nlTestReciverDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 送信元削除
	 * @param
	 * @return
	 */
	public int deleteMailReciver(final Hmma02627Page page){
		
		NlTestReciverDto dto = this.nlTestReciverDao.selectById(page.getHansokuUserDto().getCompanyCd(),
				page.nlTestReciverItems.get(page.nlTestReciverIndex).getNltrMailAddress());
		
		return this.nlTestReciverDao.delete(dto);
	}

}
