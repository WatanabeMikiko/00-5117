/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma031;

import java.util.List;

import jp.co.groony.hm.dao.RemarksTypeDao;
import jp.co.groony.hm.dto.RemarksTypeDto;
import jp.co.groony.util.GrDate;

/**
 * 摘要項目メンテナンス　ロジック
 * 
 * @author S.Kubota
 * 
 */
public class Hmma03105Logic extends Hmma031Logic {

	/**
	 * 摘要項目DAO
	 */
	public RemarksTypeDao remarksTypeDao;

	/**
	 * 摘要項目リストの取得
	 * 
	 * @param companyCd
	 * @return
	 */
	public List<RemarksTypeDto> getRemarksTypeDtoList(Integer companyCd) {

		// 検索実行
		return remarksTypeDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 摘要項目の登録
	 */
	public void insertRemarksType(final Hmma03105Page page) {

		// 摘要項目マスタDTOの準備
		RemarksTypeDto remarksTypeDto = new RemarksTypeDto();

		// 適用項目コード
		remarksTypeDto.setRemarksTypeCd("0-0-" + this.remarksTypeDao.getNextvalRemarksTypeCdSeq());//（オフィスコード:0+"-"+端末ID:0+"-"+シリアル）
		// 会社コード
		remarksTypeDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		// 順序
		remarksTypeDto.setDispOrder(page.dispOrderForIns);
		// 摘要項目
		remarksTypeDto.setRemarksName(page.remarksNameForIns);
		// 登録ユーザー
		remarksTypeDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		// 登録日時
		remarksTypeDto.setRegDate(GrDate.getSysTimestamp());
		// 更新ユーザー
		remarksTypeDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		// 更新日時
		remarksTypeDto.setUpdDate(GrDate.getSysTimestamp());

		// 登録実行
		remarksTypeDao.insert(remarksTypeDto);
	}

	/**
	 * 摘要項目の更新
	 */
	public void updateRemarksType(RemarksTypeDto remarksTypeDto, String userId) {

		// 更新ユーザー
		remarksTypeDto.setUpdUser(userId);
		// 更新日時
		remarksTypeDto.setUpdDate(GrDate.getSysTimestamp());

		// 更新実行
		remarksTypeDao.update(remarksTypeDto);
	}

	/**
	 * 摘要項目の削除
	 */
	public void deleteRemarksType(RemarksTypeDto remarksTypeDto) {

		// 削除実行
		remarksTypeDao.delete(remarksTypeDto);
	}
}
