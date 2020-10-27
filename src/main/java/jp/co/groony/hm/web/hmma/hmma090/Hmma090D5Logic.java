package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.RinxEventGroupDao;
import jp.co.groony.hm.dao.RinxEventGroupMapDao;
import jp.co.groony.hm.dto.RinxEventGroupDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

/**
 * 店舗グループ一覧
 * 
 * @author kakuta
 *
 */
public class Hmma090D5Logic extends HmmaLogic {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * イベント用店舗グループDAO
	 */
	public RinxEventGroupDao rinxEventGroupDao;

	/**
	 * イベント用店舗グループに所属する店舗DAO
	 */
	public RinxEventGroupMapDao rinxEventGroupMapDao;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * イベントグループリスト件数取得
	 * 
	 * @author kakuta
	 * 
	 * @param 会社コード
	 * @return 件数
	 */
	public int getrinxEventGroupCount(Integer companyCd) {
		return this.rinxEventGroupDao.selectCountByCompanyCd(companyCd);
	}

	/**
	 * イベントグループリスト取得
	 * 
	 * @author kakuta
	 * 
	 * @param 会社コード
	 * @param ソートタイプ
	 * @param offset
	 * @param limit
	 * @return イベントグループリスト
	 */
	public List<RinxEventGroupDto> getrinxEventGroupList(Integer companyCd, String sortType, int offset, int limit) {
		List<RinxEventGroupDto> rinxEventGroupList = this.rinxEventGroupDao.selectByCompanyCd(companyCd, sortType,
				offset, limit);
		for (RinxEventGroupDto regDto : rinxEventGroupList) {
			regDto.setOfficeDtoItems(
					this.rinxEventGroupMapDao.selectOfficeList(regDto.getCompanyCd(), regDto.getRinxEventGroupCd()));
		}
		return rinxEventGroupList;
	}

	/**
	 * イベントグループ削除
	 * 
	 * @author kakuta
	 * 
	 * @param イベントグループDTO
	 */
	public void deleteRinxEventGroup(RinxEventGroupDto regDto) {
		this.rinxEventGroupDao.delete(regDto);
	}

	/**
	 * イベントグループ存在確認
	 * 
	 * @author kakuta
	 * 
	 * @param 会社コード
	 * @param イベントグループコード
	 * @return true:レコード有、flase:レコード無
	 */
	public boolean isRinxEventGroup(Integer companyCd, Integer rinxEventGroupCd) {
		int cnt = this.rinxEventGroupDao.selectCountById(companyCd, rinxEventGroupCd);
		if (cnt > 0)
			return true;
		return false;
	}
}
