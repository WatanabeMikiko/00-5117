/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.util.List;

import jp.co.groony.hm.dto.AfterFollowMailTestReciverDto;

/**
 * アフターフォローメール作成
 * テスト送信先履歴一覧画面
 * @author kakuta
 *
 */
public class Hmma02248Logic extends Hmma022Logic {

	/**
	 * 送信先履歴一覧取得
	 * @param companyCd 会社コード
	 * @return
	 */
	public List<AfterFollowMailTestReciverDto> selectMailReciver(final Integer companyCd){
	
		return this.afterFollowMailTestReciverDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 送信元削除
	 * @param 
	 * @return
	 */
	public int deleteMailReciver(final Hmma02248Page page){
		
		AfterFollowMailTestReciverDto dto = 
			this.afterFollowMailTestReciverDao.selectById(
				page.getHansokuUserDto().getCompanyCd(),
				page.afmtrItems.get(page.afmtrIndex).getAfmtrMailAddress());
		
		return this.afterFollowMailTestReciverDao.delete(dto);
	}

}
