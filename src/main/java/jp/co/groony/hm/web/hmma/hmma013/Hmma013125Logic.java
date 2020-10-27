/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.util.List;

import jp.co.groony.hm.dao.EnqTestReciverDao;
import jp.co.groony.hm.dto.EnqTestReciverDto;

/**
 * テスト送信先履歴一覧画面
 * @author ikemoto
 *
 */
public class Hmma013125Logic extends Hmma013Logic {
	
	/**
	 * 送信元履歴TBL DAO
	 */
	public EnqTestReciverDao enqTestReciverDao;

	/**
	 * 送信先履歴一覧取得
	 * @param
	 * @return
	 */
	public List<EnqTestReciverDto> selectMailReciver(final Integer companyCd){
	
		return this.enqTestReciverDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 送信元削除
	 * @param
	 * @return
	 */
	public int deleteMailReciver(final Hmma013125Page page){
		
		EnqTestReciverDto dto = this.enqTestReciverDao.selectById(page.getHansokuUserDto().getCompanyCd(),
				page.enqTestReciverItems.get(page.enqTestReciverIndex).getEnqtrMailAddress());
		
		return this.enqTestReciverDao.delete(dto);
	}

}
