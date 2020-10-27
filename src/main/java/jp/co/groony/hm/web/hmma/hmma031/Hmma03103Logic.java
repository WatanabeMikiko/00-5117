/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma031;

import java.util.List;

import jp.co.groony.hm.dao.JournalTypeDao;
import jp.co.groony.hm.dto.JournalTypeDto;
import jp.co.groony.util.GrDate;

/**
 * 仕訳科目メンテナンス　ロジック
 * 
 * @author S.Kubota
 * 
 */
public class Hmma03103Logic extends Hmma031Logic {

	/**
	 * 仕訳科目DAO
	 */
	public JournalTypeDao journalTypeDao;

	/**
	 * 仕訳科目リストの取得
	 * 
	 * @param companyCd
	 * @return
	 */
	public List<JournalTypeDto> getJournalTypeDtoList(Integer companyCd) {

		// 検索実行
		return journalTypeDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 仕訳科目の登録
	 */
	public void insertJournalType(final Hmma03103Page page) {

		// 仕訳科目マスタDTOの準備
		JournalTypeDto journalTypeDto = new JournalTypeDto();

		// 仕訳科目コード
		journalTypeDto.setJournalTypeCd("0-0-" + this.journalTypeDao.getNextvalJournalTypeCdSeq());//（オフィスコード:0+"-"+端末ID:0+"-"+シリアル）
		// 会社コード
		journalTypeDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		// 順序
		journalTypeDto.setDispOrder(page.dispOrderForIns);
		// 仕分科目名
		journalTypeDto.setJournalName(page.journalNameForIns);
		// 登録ユーザー
		journalTypeDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		// 登録日時
		journalTypeDto.setRegDate(GrDate.getSysTimestamp());
		// 更新ユーザー
		journalTypeDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		// 更新日時
		journalTypeDto.setUpdDate(GrDate.getSysTimestamp());

		// 登録実行
		journalTypeDao.insert(journalTypeDto);
	}

	/**
	 * 仕訳科目の更新
	 */
	public void updateJournalType(JournalTypeDto journalTypeDto, String userId) {

		// 更新ユーザー
		journalTypeDto.setUpdUser(userId);
		// 更新日時
		journalTypeDto.setUpdDate(GrDate.getSysTimestamp());

		// 更新実行
		journalTypeDao.update(journalTypeDto);
	}

	/**
	 * 仕訳科目の削除
	 */
	public void deleteJournalType(JournalTypeDto journalTypeDto) {

		// 削除実行
		journalTypeDao.delete(journalTypeDto);
	}
}
