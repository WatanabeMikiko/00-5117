/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.RaitenDokiGroupDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.RaitenDokiGroupDto;
import jp.co.groony.util.GrDate;

/**
 * 来店動機グループメンテナンス　ロジック
 * @author h.yamada
 *
 */
public class Hmma090E1Logic extends Hmma090Logic {

	/**
	 * 来店動機グループDao
	 */
	public RaitenDokiGroupDao raitenDokiGroupDao;

	/**
	 * 登録
	 * @param page
	 * @return
	 */
	public int insert(Hmma090E1Page page) {
		RaitenDokiGroupDto dtoRaitenGroup = new RaitenDokiGroupDto();
		dtoRaitenGroup.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		dtoRaitenGroup.setRaitenDokiGroupCd(raitenDokiGroupDao.getNextvalSeq());
		dtoRaitenGroup.setRaitenDokiGroupNm(page.raitenDokiGroupNmForIns);
		dtoRaitenGroup.setDspOrder(page.dspOrderForIns);
		dtoRaitenGroup.setRegDate(GrDate.getSysTimestamp());
		dtoRaitenGroup.setRegUser(page.getHansokuUserDto().getHaUserId());
		dtoRaitenGroup.setUpdDate(GrDate.getSysTimestamp());
		dtoRaitenGroup.setUpdUser(page.getHansokuUserDto().getHaUserId());
		dtoRaitenGroup.setSyncKbn("0");
		dtoRaitenGroup.setSyncKeyDate(GrDate.getSysTimestamp());

		int nCnt = raitenDokiGroupDao.insert(dtoRaitenGroup);

		return nCnt;
	}

	/**
	 * 更新
	 * @param dtoUpd
	 * @return
	 */
	public int update(RaitenDokiGroupDto dto, final HansokuUserDto huDto) {
		RaitenDokiGroupDto dtoUpd = raitenDokiGroupDao.selectById(dto.getRaitenDokiGroupCd(), dto.getCompanyCd());
		if(null == dtoUpd) return 0;

		int nCnt = 0;
		if(!(dto.getDspOrder().equals(dtoUpd.getDspOrder())
				&& dto.getRaitenDokiGroupNm().equals(dtoUpd.getRaitenDokiGroupNm()))) {

			dtoUpd.setRaitenDokiGroupNm(dto.getRaitenDokiGroupNm());
			dtoUpd.setDspOrder(dto.getDspOrder());
			dtoUpd.setUpdDate(GrDate.getSysTimestamp());
			dtoUpd.setUpdUser(huDto.getHaUserId());

			nCnt = raitenDokiGroupDao.update(dtoUpd);
		}
		return nCnt;
	}

	/**
	 * 削除
	 * @param dtoDel
	 * @return
	 */
	public int delete(RaitenDokiGroupDto dtoDel) {
		int nCnt = raitenDokiGroupDao.delete(dtoDel);
		return nCnt;
	}

	/**
	 * リスト取得
	 * @param companyCd
	 * @return
	 */
	public List<RaitenDokiGroupDto> selectList(Integer companyCd) {
		return raitenDokiGroupDao.selectByCompanyCd(companyCd);
	}
}
