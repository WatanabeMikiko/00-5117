/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dao.EnqExpSKey;
import jp.co.groony.hm.dao.EnqueteDao;
import jp.co.groony.hm.dao.EnqueteExpDao;
import jp.co.groony.hm.dto.EnqueteExpDto;
import jp.co.groony.hm.dto.HansokuUserDto;

/**
 * アンケート－アンケート一覧　ロジック
 * @author T.Anzawa
 *
 */
public class Hmma01300Logic extends Hmma013Logic {

	/**
	 * アンケートDAO
	 */
	public EnqueteDao enqueteDao;
	/**
	 * アンケートTBL拡張 DAO
	 */
	public EnqueteExpDao enqueteExpDao;

	/**
	 * アンケート全件数取得
	 * @return
	 */
	public int selectEnqDataCnt(final Hmma01300Page page) {

		EnqExpSKey enqExpSKey = new EnqExpSKey();
		enqExpSKey.setSchCompanyCd(page.getHansokuUserDto().getCompanyCd());
		enqExpSKey.setSchEnqName(page.schEnqName);
		enqExpSKey.setSchEnqOpenDtFrom(page.schEnqOpenDtFrom);
		enqExpSKey.setSchEnqOpenDtTo(page.schEnqOpenDtTo);
		enqExpSKey.setSchEnqCloseDtFrom(page.schEnqCloseDtFrom);
		enqExpSKey.setSchEnqCloseDtTo(page.schEnqCloseDtTo);

		return this.enqueteExpDao.selCntBySchKey(enqExpSKey);
	}

	/**
	 * アンケート一覧取得
	 * @param
	 * @return
	 */
	public List<EnqueteExpDto> selectEnqPage(final Hmma01300Page page){

		EnqExpSKey enqExpSKey = new EnqExpSKey();
		enqExpSKey.setSchCompanyCd(page.getHansokuUserDto().getCompanyCd());
		enqExpSKey.setSchEnqName(page.schEnqName);
		enqExpSKey.setSchEnqOpenDtFrom(page.schEnqOpenDtFrom);
		enqExpSKey.setSchEnqOpenDtTo(page.schEnqOpenDtTo);
		enqExpSKey.setSchEnqCloseDtFrom(page.schEnqCloseDtFrom);
		enqExpSKey.setSchEnqCloseDtTo(page.schEnqCloseDtTo);

		return this.enqueteExpDao.selPageBySchKey(
				enqExpSKey,
				page.sortType01300,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * アンケート削除フラグ更新
	 * @param
	 * @return 削除フラグ=trueにした件数
	 */
	public int updEnqDelFlg(final List<EnqueteExpDto> enqItems, final HansokuUserDto huDto){

		int delTrueCnt = 0;
        for(EnqueteExpDto enqDto : (List<EnqueteExpDto>) enqItems){

        	//アンケート削除フラグを更新
        	this.enqueteDao.updateEnqDelFlg(enqDto.getCompanyCd(), enqDto.getEnqNo(), enqDto.isEnqDelflg(), huDto.getHaUserId());
        	if(enqDto.isEnqDelflg()) delTrueCnt++;
        }

		return delTrueCnt;
	}

	/**
	 * アンケート公開終了日時更新
	 * @param
	 * @return
	 */
	public int updEnqCloseDatetime(final Integer companyCd, final Integer enqNo, final Timestamp enqCloseDatetime, final HansokuUserDto huDto){

    	//アンケート公開終了日時更新
    	return this.enqueteDao.updateEnqCloseDatetime(companyCd, enqNo, enqCloseDatetime, huDto.getHaUserId());

	}

}
