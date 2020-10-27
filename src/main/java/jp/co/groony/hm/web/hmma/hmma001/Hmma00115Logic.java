/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma001/Hmma00115Logic.java,v 1.5 2010/08/09 08:14:57 shimajiri Exp $
 * VERSION   : $Revision: 1.5 $
 * DATE      : $Date: 2010/08/09 08:14:57 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma001;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 店舗グループ作成
 * @author kakuta
 *
 */
public class Hmma00115Logic extends Hmma001Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 店舗
	 * @author shimajiri;2010/08/06
	 */
	public OfficeDao officeDao;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	
	/**
	 * 店舗グループ登録
	 * 
	 * @param	Hmma00115Page
	 * 
	 * @author kakuta
	 */
	public void insert(final Hmma00115Page page,final HansokuUserDto haUserDto) {
		
		TenpoGroupDto tgDto = new TenpoGroupDto();
		
		tgDto.setCompanyCd(haUserDto.getCompanyCd());				//会社コード
		tgDto.setTenpoGroupName(page.tenpoGroupName);				//店舗グループ名
		tgDto.setOyaTenpoGroupNo(page.syozokuGroupNo);				//親店舗グループNO
		tgDto.setNote(page.note);									//説明
		tgDto.setRegUser(haUserDto.getHaUserId());					//登録ユーザ
		tgDto.setRegDate(GrDate.getSysTimestamp());					//登録日付
		tgDto.setUpdUser(haUserDto.getHaUserId());					//更新ユーザ
		tgDto.setTimestamp(GrDate.getSysTimestamp());				//更新日付
		
		tenpoGroupDao.insert(tgDto);
		
		Integer tenpoGroupNo = tenpoGroupDao.getCurrvalTenpoGroupNoSeq();
		
		if (page.regOfficeCdList == null) {
			return;
		}
		
		String[] officeCdList = page.regOfficeCdList.split(",");
		
		for (String officeCd : officeCdList) {
			// 2010/12/21 shimajiri nullチェック
			if(GrStr.isBlank(officeCd))continue;
			
			TenpoGroupMappingDto tgmDto = new TenpoGroupMappingDto();
			
			tgmDto.setTenpoGroupNo(tenpoGroupNo);					//店舗グループNO
			tgmDto.setOfficeCd(Integer.valueOf(officeCd));			//オフィスコード
			tgmDto.setCompanyCd(haUserDto.getCompanyCd());			//会社コード
			tgmDto.setRegUser(haUserDto.getHaUserId());				//登録ユーザ
			tgmDto.setRegDate(GrDate.getSysTimestamp());			//登録日付
			tgmDto.setUpdUser(haUserDto.getHaUserId());				//更新ユーザ
			tgmDto.setTimestamp(GrDate.getSysTimestamp());			//更新日付	
			
			tenpoGroupMappingDao.insert(tgmDto);
		}
	}

	public OfficeDto getOffice(Integer officeCd){
		OfficeDto dto = new OfficeDto();
		dto = this.officeDao.selectById(officeCd);
		return dto;
	}
	
}
