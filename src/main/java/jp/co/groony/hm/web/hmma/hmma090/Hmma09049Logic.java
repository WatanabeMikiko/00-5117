/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma090/Hmma09049Logic.java,v 1.3 2010/09/07 03:53:33 anzawa Exp $
 * VERSION   : $Revision: 1.3 $
 * DATE      : $Date: 2010/09/07 03:53:33 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.util.GrDate;

/**
 * 会員募集設定 ロジック
 * @author kakuta
 */
public class Hmma09049Logic extends Hmma090Logic {

	/**
	 * POS管理 Dao
	 */
	public PosSystemManageDao posSystemManageDao;

	/**
	 * POS管理から会員募集区分を取得
	 */
	public List<PosSystemManageDto> getPosSystemManage(HansokuUserDto huDto){
		return posSystemManageDao.selectByTenpoGroupNo(huDto.getCompanyCd(), huDto.getTenpoGroupNo());
	}

	/**
	 * 更新メソッド
	 */
	public void update(Hmma09049Page page){

		for(PosSystemManageDto dto:page.posSystemManageItems){

			PosSystemManageDto posSystemManageDto =
				this.posSystemManageDao.selectByCoOfId(dto.getCompanyCd(), dto.getOfficeCd());

			if(posSystemManageDto == null){
				posSystemManageDto = new PosSystemManageDto();
				posSystemManageDto.setCompanyCd(dto.getCompanyCd());
				posSystemManageDto.setOfficeCd(dto.getOfficeCd());
				//会員募集区分
				posSystemManageDto.setPsmKaiinrecruitKbn(dto.isPsmKaiinRecruitKbn());
				//新規会員クーポンマスタ番号
				posSystemManageDto.setPsmKaiinCouponMastNo(dto.getPsmKaiinCouponMastNo());
//				//アプリ版QR区分
//				posSystemManageDto.setPsmLiveMembersQrKbn(dto.isPsmLiveMembersQrKbn());
				posSystemManageDto.setSysInfo(
						page.getHansokuUserDto().getHaUserId(),
						GrDate.getSysTimestamp(),
						page.getHansokuUserDto().getHaUserId(),
						GrDate.getSysTimestamp());
				try{
					this.posSystemManageDao.insert(posSystemManageDto);
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}else{
				//会員募集区分
				posSystemManageDto.setPsmKaiinrecruitKbn(dto.isPsmKaiinRecruitKbn());
				//新規会員クーポンマスタ番号
				posSystemManageDto.setPsmKaiinCouponMastNo(dto.getPsmKaiinCouponMastNo());
				//アプリ版QR区分
				posSystemManageDto.setPsmLiveMembersQrKbn(dto.isPsmLiveMembersQrKbn());
				try{
					this.posSystemManageDao.update(posSystemManageDto);
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}
		}
	}
}
