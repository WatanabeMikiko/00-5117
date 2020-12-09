/**
 * マスタメンテ
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.HaUserAllDspOrderDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.HaUserAllDspOrderDto;
import jp.co.groony.hm.dto.HaUserDspOrderDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;

/**
 * 全店担当者表示順設定 ロジック
 * @author
 *
 */
public class Hmma090N0Logic extends Hmma090Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 担当スタッフ全店表示順 Dao
	 */
	public transient HaUserAllDspOrderDao haUserAllDspOrderDao;

	/**
	 * 販促ユーザーDAO（担当）
	 */
	public HansokuUserDao hansokuUserDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/***
	 * 販促ユーザ情報を取得する。
	 * @param 会社コード
	 * @param  オフィスコード
	 * @return 担当スタッフ表示順リスト
	 */
	public List<HaUserAllDspOrderDto> getHaUserAllDspOrderList(Integer companyCd, Integer officeCd) {

		// 会社コード、オフィスコードによる担当スタッフ検索
		List<HaUserAllDspOrderDto> tempHaUserAllDspOrderDtoList	= this.haUserAllDspOrderDao.selectByCompanyCd(companyCd);
		List<HaUserAllDspOrderDto> haUserAllDspOrderDtoList		= new ArrayList<HaUserAllDspOrderDto>();

		for(HaUserAllDspOrderDto haUserAllDspOrderDto : tempHaUserAllDspOrderDtoList)
		{
			HansokuUserDto hansokuUserDto = hansokuUserDao.selectById(companyCd, haUserAllDspOrderDto.getHaUserId());
			TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectById(hansokuUserDto.getTenpoGroupNo());
			if(tenpoGroupDto != null && tenpoGroupDto.getOyaTenpoGroupNo() == null) {
				haUserAllDspOrderDtoList.add(haUserAllDspOrderDto);
			}
		}

		return haUserAllDspOrderDtoList;
	}

	/**
	 * 担当スタッフ表示順 登録
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 担当スタッフ表示順リスト
	 * @param 販売促進ユーザID
	 * @return 更新件数
	 */
	public int registHaUserDspOrder(Integer companyCd, List<HaUserAllDspOrderDto> haUserAllDspOrderDtoList, String haUserId) {

		int cnt = 0;

		// 担当スタッフ表示順データを全削除
		this.haUserAllDspOrderDao.deleteByCompanyCd(companyCd);

		for(HaUserAllDspOrderDto haUserAllDspOrderDto : haUserAllDspOrderDtoList) {
			haUserAllDspOrderDto.setRegUser(haUserId);
			haUserAllDspOrderDto.setUpdUser(haUserId);
			Timestamp current = GrDate.getSysTimestamp();
			haUserAllDspOrderDto.setRegDate(current);
			haUserAllDspOrderDto.setTimestamp(current);
			this.haUserAllDspOrderDao.insert(haUserAllDspOrderDto);
			cnt++;
		}

		return cnt;
	}

}
