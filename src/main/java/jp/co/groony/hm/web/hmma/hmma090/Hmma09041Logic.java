/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.OfficeRaitenDokiDao;
import jp.co.groony.hm.dao.RaitenDokiGroupDao;
import jp.co.groony.hm.dao.RaitenDokiGroupMappingDao;
import jp.co.groony.hm.dao.SequenceDao;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.OfficeRaitenDokiDto;
import jp.co.groony.hm.dto.RaitenDokiGroupDto;
import jp.co.groony.hm.dto.RaitenDokiGroupMappingDto;
import jp.co.groony.util.GrDate;

/**
 * 来店動機メンテナンス　ロジック
 * @author T.Anzawa
 *
 */
public class Hmma09041Logic extends Hmma090Logic {

	/**
	 * シーケンスDAO
	 */
	public SequenceDao sequenceDao;
	/**
	 * 商品DAO
	 */
	public GoodsDao goodsDao;
	/**
	 * 店舗TBL Dao
	 */
	public OfficeDao officeDao;

	/**
	 * 来店動機グループマッピングDao
	 */
	public RaitenDokiGroupMappingDao raitenDokiGroupMappingDao;

	/**
	 * 来店動機グループDao
	 */
	public RaitenDokiGroupDao raitenDokiGroupDao;

	/**
	 * 店舗来店動機Dao
	 */
	public OfficeRaitenDokiDao officeRaitenDokiDao;

	/**
	 * 来店動機インサート
	 */
	public int insRaitenDoki(final Hmma09041Page page){

		CHanyouMastDto chmDto = new CHanyouMastDto();

		//データ設定
		chmDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		chmDto.setHanyouCd(HmConst.HCD_RAITEN_CD);
		Integer itemCd = this.sequenceDao.getNextvalRaidouItemcdSeq();
		chmDto.setItemCd(itemCd.toString());
		chmDto.setItemName(page.raitenDokiNmForIns);
		chmDto.setDspOrder(page.dspOrderForIns);
		if (!Hmma09041Page.NULL_VALUE.equals(page.itemCategoryCdForIns)) chmDto.setItemValue1(page.itemCategoryCdForIns);
		if ("2".equals(page.itemCategoryCdForIns)) chmDto.setItemValue2(page.introductionOfficeCdForIns);
		chmDto.setSysInfo(page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		int cnt = this.cHanyouMastDao.insert(chmDto);

		// 来店動機グループマッピングにデータを登録する
		if(null != page.raitenDokiGroupCdForIns) {
			RaitenDokiGroupMappingDto dtoRaitenGroupMap = new RaitenDokiGroupMappingDto();
			dtoRaitenGroupMap.setCompanyCd(chmDto.getCompanyCd());
			dtoRaitenGroupMap.setHanyouCd(chmDto.getHanyouCd());
			dtoRaitenGroupMap.setItemCd(chmDto.getItemCd());
			dtoRaitenGroupMap.setRaitenDokiGroupCd(page.raitenDokiGroupCdForIns);
			dtoRaitenGroupMap.setRegDate(chmDto.getRegDate());
			dtoRaitenGroupMap.setRegUser(chmDto.getRegUser());
			dtoRaitenGroupMap.setUpdDate(chmDto.getTimestamp());
			dtoRaitenGroupMap.setUpdUser(chmDto.getUpdUser());
			dtoRaitenGroupMap.setSyncKbn("0");
			dtoRaitenGroupMap.setSyncKeyDate(chmDto.getRegDate());
			raitenDokiGroupMappingDao.insert(dtoRaitenGroupMap);
		}

		// 店舗来店動機にデータを登録する
		List<OfficeDto> lstOffice = officeDao.selectByCoCd(page.getHansokuUserDto().getCompanyCd());
		OfficeRaitenDokiDto dtoOfficeRaitenDoki = null;
		for(OfficeDto office : lstOffice) {
			dtoOfficeRaitenDoki = new OfficeRaitenDokiDto();
			dtoOfficeRaitenDoki.setCompanyCd(chmDto.getCompanyCd());
			dtoOfficeRaitenDoki.setHanyouCd(chmDto.getHanyouCd());
			dtoOfficeRaitenDoki.setItemCd(chmDto.getItemCd());
			dtoOfficeRaitenDoki.setOfficeCd(office.getOfficeCd());
			dtoOfficeRaitenDoki.setDspOrder(chmDto.getDspOrder());
			dtoOfficeRaitenDoki.setDspFlag(true);
			dtoOfficeRaitenDoki.setRegDate(chmDto.getRegDate());
			dtoOfficeRaitenDoki.setRegUser(chmDto.getRegUser());
			dtoOfficeRaitenDoki.setUpdDate(chmDto.getTimestamp());
			dtoOfficeRaitenDoki.setUpdUser(chmDto.getUpdUser());
			dtoOfficeRaitenDoki.setSyncKbn("0");
			dtoOfficeRaitenDoki.setSyncKeyDate(chmDto.getRegDate());
			officeRaitenDokiDao.insert(dtoOfficeRaitenDoki);
		}
		return cnt;
	}

	/**
	 * 来店動機の削除
	 */
	public int delRaitenDoki(final RaitenDokiGroupMappingDto dtoRaitenDoki){

		CHanyouMastDto chmDto = cHanyouMastDao.selectById(dtoRaitenDoki.getCompanyCd(), dtoRaitenDoki.getHanyouCd(), dtoRaitenDoki.getItemCd());
		if(null == chmDto) return 0;

		// 店舗来店動機を削除する
		int delcnt = this.cHanyouMastDao.delete(chmDto);

		return delcnt;
	}

	/**
	 * 店舗グループ全件数取得
	 * @return
	 */
	public int selectPosCoGrpAllCnt(final Integer tenpoGroupNo) {

		return this.tenpoGroupMappingDao.selectCntByTenpoGroupNo(tenpoGroupNo);
	}

	/**
	 * 店舗グループ一覧取得
	 * @param
	 * @return
	 */
	public List<OfficeDto> selectCoGrp(final Hmma09041Page page) {

		return this.officeDao.selectByDoukiSetting(
				page.getHansokuUserDto().getCompanyCd(),
				page.getHansokuUserDto().getTenpoGroupNo(),
				page.sortType09041,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 *
	 * 店舗グループNoに対応する店舗グループ名を取得
	 * @param tenpoGroupNo
	 * @return
	 */
	public String selectTenpoGroup(final Integer tenpoGroupNo){
		return this.tenpoGroupDao.getTenpoGroupName(tenpoGroupNo);
	}

	/**
	 * 来店動機削除変更不可のエラーメッセージ表示
	 * @param page
	 * @return
	 */
	public int isCanDeleteRaitenDouki(Hmma09041Page page) {
		//以下の条件に全て当てはまったらエラー
		//・現在、来店動機の設定数が1である
		//・来店動機入力の設定で必須にしている店舗が存在する
		if (page.raitenItems.size() == 1) {
			for (OfficeDto dto : page.officeItems) {
				if (dto.isPsmRaitenDouki()) return 1;
			}
		}
		return 0;
	}

	/**
	 * 来店動機リストを取得する
	 * @param companyCd
	 * @param hanyouCd
	 * @return
	 */
	public List<RaitenDokiGroupMappingDto> selectRaitenDoki(final Integer companyCd, final String hanyouCd) {
		List<RaitenDokiGroupMappingDto> result = raitenDokiGroupMappingDao.selectByHanyouCd(companyCd, hanyouCd);
		for (RaitenDokiGroupMappingDto dto : result) {
			if (dto.getItemCategoryCd() == null || "".equals(dto.getItemCategoryCd())) dto.setItemCategoryCd(Hmma09041Page.NULL_VALUE);
		}
		return result;
	}

	/**
	 * 来店動機の更新
	 */
	public int updRaitenDoki(final RaitenDokiGroupMappingDto dtoRaitenDoki, final HansokuUserDto huDto ){

		CHanyouMastDto before = cHanyouMastDao.selectById(dtoRaitenDoki.getCompanyCd(), dtoRaitenDoki.getHanyouCd(), dtoRaitenDoki.getItemCd());
		if(null == before) return 0;

		Timestamp tmUpdDate = GrDate.getSysTimestamp();
		int updcnt = 0;

		//データ設定
		CHanyouMastDto after = before.clone();
		after.setItemName(dtoRaitenDoki.getRaitenDokiNm());
		after.setDspOrder(dtoRaitenDoki.getDspOrder());
		if (Hmma09041Page.NULL_VALUE.equals(dtoRaitenDoki.getItemCategoryCd())) after.setItemValue1(null);
		else after.setItemValue1(dtoRaitenDoki.getItemCategoryCd());
		if ("2".equals(dtoRaitenDoki.getItemCategoryCd())) after.setItemValue2(dtoRaitenDoki.getIntroductionOfficeCd());
		else after.setItemValue2(null);

		// 修正前後で値が不一致なら更新を行う
		if(!(before.equals(after))) {
			after.setUpdUser(huDto.getHaUserId());
			updcnt = this.cHanyouMastDao.update(after);
		}

		// 来店動機グループマッピング
		RaitenDokiGroupMappingDto dtoGroupMap = raitenDokiGroupMappingDao.selectById(
				dtoRaitenDoki.getCompanyCd(), dtoRaitenDoki.getHanyouCd(), dtoRaitenDoki.getItemCd());

		if(null != dtoRaitenDoki.getRaitenDokiGroupCd()) {
			if(null != dtoGroupMap) {
				// 更新されていたらupdate
				if(!dtoRaitenDoki.getRaitenDokiGroupCd().equals(dtoGroupMap.getRaitenDokiGroupCd())) {
					dtoGroupMap.setRaitenDokiGroupCd(dtoRaitenDoki.getRaitenDokiGroupCd());
					dtoGroupMap.setUpdUser(huDto.getHaUserId());
					dtoGroupMap.setUpdDate(tmUpdDate);
					raitenDokiGroupMappingDao.update(dtoGroupMap);
				}
			} else {
				// insert
				dtoGroupMap = new RaitenDokiGroupMappingDto();
				dtoGroupMap.setCompanyCd(before.getCompanyCd());
				dtoGroupMap.setHanyouCd(before.getHanyouCd());
				dtoGroupMap.setItemCd(before.getItemCd());
				dtoGroupMap.setRaitenDokiGroupCd(dtoRaitenDoki.getRaitenDokiGroupCd());
				dtoGroupMap.setRegUser(huDto.getHaUserId());
				dtoGroupMap.setRegDate(tmUpdDate);
				dtoGroupMap.setUpdUser(huDto.getHaUserId());
				dtoGroupMap.setUpdDate(tmUpdDate);
				dtoGroupMap.setSyncKbn("0");
				dtoGroupMap.setSyncKeyDate(before.getRegDate());
				raitenDokiGroupMappingDao.insert(dtoGroupMap);
			}
		} else {
			if(null != dtoGroupMap) {
				// delete
				raitenDokiGroupMappingDao.delete(dtoGroupMap);
			}
		}

		return updcnt;
	}
	/**
	 * 来店動機グループを取得する
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> selectRaitenDokiGroup(Integer companyCd) {
		List<RaitenDokiGroupDto> lstGroupDto = raitenDokiGroupDao.selectByCompanyCd(companyCd);
		List<FormListDto> lstForm = new ArrayList<FormListDto>();
		FormListDto item = null;
		for(RaitenDokiGroupDto dto : lstGroupDto) {
			item = new FormListDto(dto.getRaitenDokiGroupNm(), String.valueOf(dto.getRaitenDokiGroupCd()));
			lstForm.add(item);
		}
		return lstForm;
	}

	/**
	 * 紹介店舗を取得する
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> selectIntroductionOffice(Integer companyCd) {
		List<OfficeDto> officeDtoList = officeDao.selectByCoCd(companyCd);
		List<FormListDto> lstForm = new ArrayList<FormListDto>();
		FormListDto item = null;
		for(OfficeDto dto : officeDtoList) {
			item = new FormListDto(dto.getOfNameDisp(), String.valueOf(dto.getOfficeCd()));
			lstForm.add(item);
		}
		return lstForm;
	}
}
