/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma031;

import java.util.List;

import jp.co.groony.hm.dao.MerchantTypeDao;
import jp.co.groony.hm.dto.MerchantTypeDto;
import jp.co.groony.util.GrDate;

/**
 * 取引先名メンテナンス　ロジック
 * 
 * @author S.Kubota
 * 
 */
public class Hmma03104Logic extends Hmma031Logic {

	/**
	 * 取引先名DAO
	 */
	public MerchantTypeDao merchantTypeDao;

	/**
	 * 取引先名リストの取得
	 * 
	 * @param companyCd
	 * @return
	 */
	public List<MerchantTypeDto> getMerchantTypeDtoList(Integer companyCd) {

		// 検索実行
		return merchantTypeDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 取引先名の登録
	 */
	public void insertMerchantType(final Hmma03104Page page) {

		// 取引先名マスタDTOを準備
		MerchantTypeDto merchantTypeDto = new MerchantTypeDto();

		// 取引先名コード
		merchantTypeDto.setMerchantTypeCd("0-0-" + this.merchantTypeDao.getNextvalMerchantTypeCdSeq());//（オフィスコード:0+"-"+端末ID:0+"-"+シリアル）
		// 会社コード
		merchantTypeDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		// 順序
		merchantTypeDto.setDispOrder(page.dispOrderForIns);
		// 取引先名
		merchantTypeDto.setMerchantName(page.merchantNameForIns);

		// 登録ユーザー
		merchantTypeDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		// 登録日時
		merchantTypeDto.setRegDate(GrDate.getSysTimestamp());
		// 更新ユーザー
		merchantTypeDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		// 更新日時
		merchantTypeDto.setUpdDate(GrDate.getSysTimestamp());

		// 登録実行
		merchantTypeDao.insert(merchantTypeDto);
	}

	/**
	 * 取引先名の更新
	 */
	public void updateMerchantType(MerchantTypeDto merchantTypeDto, String userId) {

		// 更新ユーザー
		merchantTypeDto.setUpdUser(userId);
		// 更新日時
		merchantTypeDto.setUpdDate(GrDate.getSysTimestamp());

		// 更新実行
		merchantTypeDao.update(merchantTypeDto);
	}

	/**
	 * 取引先名の削除
	 */
	public void deleteMerchantType(MerchantTypeDto merchantTypeDto) {

		// 削除実行
		merchantTypeDao.delete(merchantTypeDto);
	}
}
