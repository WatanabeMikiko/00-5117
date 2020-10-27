/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.util.List;

import jp.co.groony.hm.dao.MgTestReciverDao;
import jp.co.groony.hm.dto.MgTestReciverDto;

/**
 * テスト送信先履歴一覧画面
 * @author ikemoto
 *
 */
public class Hmma00524Logic extends Hmma005Logic {
	
	/**
	 * 送信元履歴TBL DAO
	 */
	public MgTestReciverDao mgTestReciverDao;

	/**
	 * 送信先履歴一覧取得
	 * @param
	 * @return
	 */
	public List<MgTestReciverDto> selectMailReciver(final Integer companyCd){
	
		return this.mgTestReciverDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 送信元削除
	 * @param
	 * @return
	 */
	public int deleteMailReciver(final Hmma00524Page page){
		
		MgTestReciverDto dto = this.mgTestReciverDao.selectById(page.getHansokuUserDto().getCompanyCd(),
				page.mgTestReciverItems.get(page.mgTestReciverIndex).getMgtrMailAddress());
		
		return this.mgTestReciverDao.delete(dto);
	}

}
