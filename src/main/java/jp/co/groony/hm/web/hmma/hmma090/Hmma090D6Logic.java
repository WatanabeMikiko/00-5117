/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma001/Hmma00116Logic.java,v 1.5 2010/08/10 02:22:46 shimajiri Exp $
 * VERSION   : $Revision: 1.5 $
 * DATE      : $Date: 2010/08/10 02:22:46 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.RinxEventGroupDao;
import jp.co.groony.hm.dao.RinxEventGroupMapDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.RinxEventGroupDto;
import jp.co.groony.hm.dto.RinxEventGroupMapDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * イベント用店舗グループ追加・編集
 * @author kakuta
 *
 */
public class Hmma090D6Logic extends HmmaLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 *　店舗DAO
	 */
	public OfficeDao officeDao;

	/**
	 *　イベント用店舗グループDAO
	 */
	public RinxEventGroupDao rinxEventGroupDao;

	/**
	 *　イベント用店舗グループに所属する店舗DAO
	 */
	public RinxEventGroupMapDao rinxEventGroupMapDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 店舗グループ登録
	 *
	 * @param	Hmma090D6Page
	 *
	 * @author kakuta
	 */
	public void insertUpdate(final Hmma090D6Page page,final HansokuUserDto haUserDto) {

		List<RinxEventGroupMapDto> regmList = new ArrayList<RinxEventGroupMapDto>();
		RinxEventGroupMapDto regmDto = null;

		page.rinxEventGroupDto.setRinxEventGroupName(page.rinxEventGroupName);	//店舗グループ名

		if (page.rinxEventGroupCd == null) {
			//新規
			page.rinxEventGroupDto.setCompanyCd(haUserDto.getCompanyCd());		//会社コード
			page.rinxEventGroupDto.setRegUser(haUserDto.getHaUserId());			//登録ユーザ
			page.rinxEventGroupDto.setRegDate(GrDate.getSysTimestamp());		//登録日付
			page.rinxEventGroupDto.setUpdUser(haUserDto.getHaUserId());			//更新ユーザ
			page.rinxEventGroupDto.setTimestamp(GrDate.getSysTimestamp());		//更新日時
			this.rinxEventGroupDao.insert(page.rinxEventGroupDto);
			//イベントグループコード取得
			page.rinxEventGroupDto.setRinxEventGroupCd(this.rinxEventGroupDao.getCurrvalRinxEventGroupCdSeq());
			page.rinxEventGroupCd  = page.rinxEventGroupDto.getRinxEventGroupCd();

			String[] newOfficeStrList = (!GrStr.isBlank(page.regOfficeCdList) ? page.regOfficeCdList : "").split(",");
			for(String officeCd : newOfficeStrList){
				regmDto = new RinxEventGroupMapDto();
				regmDto.setCompanyCd(page.rinxEventGroupDto.getCompanyCd());				//店舗グループNO
				regmDto.setRinxEventGroupCd(page.rinxEventGroupDto.getRinxEventGroupCd());	//イベントグループコード
				regmDto.setOfficeCd(Integer.parseInt(officeCd));							//店舗コード
				regmDto.setRegUser(haUserDto.getHaUserId());								//登録ユーザ
				regmDto.setRegDate(GrDate.getSysTimestamp());								//登録日付
				regmDto.setUpdUser(haUserDto.getHaUserId());								//更新ユーザ
				regmDto.setTimestamp(GrDate.getSysTimestamp());								//更新日付
				regmList.add(regmDto);
			}
			this.rinxEventGroupMapDao.insertBatch(regmList);
		} else {
			//更新
			page.rinxEventGroupDto.setUpdUser(haUserDto.getHaUserId());			//更新ユーザ
			this.rinxEventGroupDao.update(page.rinxEventGroupDto);

			//現リスト作成
			List<OfficeDto> oldOList = this.rinxEventGroupMapDao.selectOfficeList(haUserDto.getCompanyCd(), page.rinxEventGroupCd);
			List<Integer> oldOfficeCdList = new ArrayList<Integer>();
			for(OfficeDto oldODto:oldOList)oldOfficeCdList.add(oldODto.getOfficeCd());
	
			//新リスト作成
			String[] newOfficeStrList = (!GrStr.isBlank(page.regOfficeCdList) ? page.regOfficeCdList : "").split(",");
			List<Integer> newOfficeCdList = new ArrayList<Integer>();
			for (String newOfficeCd : newOfficeStrList)if(!GrStr.isBlank(newOfficeCd))newOfficeCdList.add(Integer.valueOf(newOfficeCd));
	
			//現リストと新リストから追加オフィスリストを取得
			List<OfficeDto> insOfficeList = this.officeDao.selectOfficeDiff(page.getHansokuUserDto().getCompanyCd(),newOfficeCdList,oldOfficeCdList);
			//追加オフィスリストから編集中の店舗グループマッピングへ追加を行う
			for(OfficeDto insOfficdDto : insOfficeList){
				regmDto = new RinxEventGroupMapDto();
				regmDto.setCompanyCd(page.rinxEventGroupDto.getCompanyCd());				//店舗グループNO
				regmDto.setRinxEventGroupCd(page.rinxEventGroupDto.getRinxEventGroupCd());	//イベントグループコード
				regmDto.setOfficeCd(insOfficdDto.getOfficeCd());							//店舗コード
				regmDto.setRegUser(haUserDto.getHaUserId());								//登録ユーザ
				regmDto.setRegDate(GrDate.getSysTimestamp());								//登録日付
				regmDto.setUpdUser(haUserDto.getHaUserId());								//更新ユーザ
				regmDto.setTimestamp(GrDate.getSysTimestamp());								//更新日付
				regmList.add(regmDto);
			}
			this.rinxEventGroupMapDao.insertBatch(regmList);
	
			//現リストと新リストから削除リストを作成
			List<OfficeDto> delOfficeList = this.officeDao.selectOfficeDiff(page.getHansokuUserDto().getCompanyCd(),oldOfficeCdList,newOfficeCdList);
			List<Integer> delOfficeCdList = new ArrayList<Integer>();
			for(OfficeDto delOfficdDto : delOfficeList)delOfficeCdList.add(delOfficdDto.getOfficeCd());
			if(delOfficeCdList.size() > 0) {
				this.rinxEventGroupMapDao.deleteByOfficeCdList(page.rinxEventGroupDto.getCompanyCd(), page.rinxEventGroupDto.getRinxEventGroupCd(), delOfficeCdList);
			}
			
		}
	}

	/**
	 * 店舗DTO取得
	 * @author kakuta
	 * 
	 * @param officeCd
	 * @return 店舗DTO
	 */
	public OfficeDto getOffice(Integer companyCd, Integer officeCd) {
		return this.officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);
	}

	/**
	 * イベント用店舗グループDTO取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param rinxEventGroupCd
	 * @return イベント用店舗グループDTO
	 */
	public RinxEventGroupDto getRinxEventGroupDto(Integer companyCd, Integer rinxEventGroupCd) {
		return this.rinxEventGroupDao.selectById(companyCd, rinxEventGroupCd);
	}

	/**
	 * グループに所属する店舗DTOリストを取得
	 * ※DTOには店舗コード・店舗名のみ設定している。
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param rinxEventGroupCd
	 * @return グループに所属する店舗DTOリスト
	 */
	public List<OfficeDto> getOfficeList(Integer companyCd, Integer rinxEventGroupCd) {
		return this.rinxEventGroupMapDao.selectOfficeList(companyCd, rinxEventGroupCd);
	}

	/**
	 * 全店舗DTOリストを取得
	 * ※DTOには店舗コード・店舗名のみ設定している。
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @return 全店舗DTOリスト
	 */
	public List<OfficeDto> getOfficeListAll(Integer companyCd) {
		return this.officeDao.selectSimpleByCompanyCd(companyCd);
	}
}
