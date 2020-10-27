package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.ContractIssueDao;
import jp.co.groony.hm.dao.ContractSettingDao;
import jp.co.groony.hm.dto.ContractIssueDto;
import jp.co.groony.hm.dto.ContractSettingDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;

/**
 * 概要書面・契約書一覧画面 ロジック
 * @author shirokawa
 */
public class Hmma02830Logic extends Hmma028Logic {

	/**
	 * 契約書発行データDAO
	 */
	public ContractIssueDao contractIssueDao;
	/**
	 * 契約書設定DAO
	 */
	public ContractSettingDao contractSettingDao;


	/**
	 * 契約書設定取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public ContractSettingDto getContractSetting(Integer companyCd, Integer officeCd){
		return this.contractSettingDao.selectById(companyCd, officeCd);
	}

	/**
	 * 担当者一覧取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<FormListDto> getTantouList(Integer companyCd, Integer officeCd){
		List<HansokuUserDto> huList = this.hansokuUserDao.selectByOfficeCd(companyCd, officeCd, null, null);
		ArrayList<FormListDto> flList = new ArrayList<FormListDto>();
		for(HansokuUserDto hu : huList){
			flList.add(new FormListDto(hu.getHaUserName(), hu.getHaUserId()));
		}
		return flList;
	}

	/**
	 * 契約書発行データの件数取得
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDateStart
	 * @param reservationDateEnd
	 * @param schTantouCd
	 * @param schKyaName
	 * @param schKyaPublicKaiinNo
	 * @return
	 */
	public int selectCntContractIssue(Integer companyCd, Integer officeCd,
			Timestamp reservationDateStart, Timestamp reservationDateEnd, String schTantouCd, String schKyaName, String schKyaPublicKaiinNo){
		return this.contractIssueDao.selectCntContractIssue(companyCd, officeCd, reservationDateStart, reservationDateEnd, schTantouCd, schKyaName, schKyaPublicKaiinNo);
	}

	/**
	 * 契約書発行データリスト取得
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDateStart
	 * @param reservationDateEnd
	 * @param schTantouCd
	 * @param schKyaName
	 * @param schKyaPublicKaiinNo
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	public List<ContractIssueDto> selectContractIssueList(Integer companyCd, Integer officeCd,
			Timestamp reservationDateStart, Timestamp reservationDateEnd, String schTantouCd,
			String schKyaName, String schKyaPublicKaiinNo,
			String sortType, int dispCntFrom, int dispCnt){
		return this.contractIssueDao.selectContractIssueList(companyCd, officeCd,
				reservationDateStart, reservationDateEnd, schTantouCd, 
				schKyaName, schKyaPublicKaiinNo,
				sortType, dispCntFrom, dispCnt);
	}
	
	
	

	/**
	 * 削除チェックされた契約書発行データを削除する
	 * @param contractIssueList
	 * @return
	 */
	public int deleteContractIssue(List<ContractIssueDto> contractIssueList){
		int cnt = 0;
		for(ContractIssueDto contractIssueDto : contractIssueList){
			if(contractIssueDto.isDelflg()){
				cnt += this.contractIssueDao.delete(contractIssueDto);
			}
		}
		return cnt;
	}

}
