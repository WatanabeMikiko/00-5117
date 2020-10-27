/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma001/Hmma00113Logic.java,v 1.3 2010/03/10 10:07:59 anzawa Exp $
 * VERSION   : $Revision: 1.3 $
 * DATE      : $Date: 2010/03/10 10:07:59 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.util.List;

import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.TenpoGroupDto;


/**
 * 店舗グループ一覧
 * @author kakuta
 *
 */
public class Hmma00113Logic extends Hmma001Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 店舗グループ一覧取得
	 * @param
	 * @return
	 */
	public List<TenpoGroupDto> selectTenpoGroup(final Hmma00113Page page) {

		return this.tenpoGroupDao.selectGroupOnCompanyCd(
				page.getHansokuUserDto().getCompanyCd(),
				page.syozokuGroupNo,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * 表示順保存
	 * @param tgDto
	 * @param hansokuUserDto
	 */
	public void update(TenpoGroupDto tgDto, HansokuUserDto huDto) {

		tgDto.setUpdUser(huDto.getHaUserId());
		this.tenpoGroupDao.update(tgDto);
	}
}
