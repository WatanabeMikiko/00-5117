/**
 * マスタメンテ
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.HaUserDspOrderDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.HaUserDspOrderDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;

/**
 * 担当者表示順設定 ロジック
 * @author abe
 *
 */
public class Hmma09084Logic extends Hmma090Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 担当スタッフ表示順 Dao
	 */
	public transient HaUserDspOrderDao haUserDspOrderDao;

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
	public List<HaUserDspOrderDto> getHaUserDspOrderList(Integer companyCd, Integer officeCd) {

		// 会社コード、オフィスコードによる担当スタッフ検索
		List<HaUserDspOrderDto> tempHaUserDspOrderDtoList	= this.haUserDspOrderDao.selectByOfficeCd(companyCd, officeCd);
		List<HaUserDspOrderDto> haUserDspOrderDtoList		= new ArrayList<HaUserDspOrderDto>();

		for(HaUserDspOrderDto haUserDspOrderDto : tempHaUserDspOrderDtoList)
		{
			HansokuUserDto hansokuUserDto = hansokuUserDao.selectById(companyCd, haUserDspOrderDto.getHaUserId());
			TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectById(hansokuUserDto.getTenpoGroupNo());
			if(tenpoGroupDto != null && tenpoGroupDto.getOyaTenpoGroupNo() == null) {
				haUserDspOrderDtoList.add(haUserDspOrderDto);
			}
		}

		return haUserDspOrderDtoList;
	}

	/**
	 * 担当スタッフ表示順 登録
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 担当スタッフ表示順リスト
	 * @param 販売促進ユーザID
	 * @return 更新件数
	 */
	public int registHaUserDspOrder(Integer companyCd, Integer officeCd, List<HaUserDspOrderDto> haUserDspOrderDtoList, String haUserId) {

		int cnt = 0;

		// 担当スタッフ表示順データを全削除
		this.haUserDspOrderDao.deleteByOfficeCd(companyCd, officeCd);

		for(HaUserDspOrderDto haUserDspOrderDto : haUserDspOrderDtoList) {
			haUserDspOrderDto.setRegUser(haUserId);
			haUserDspOrderDto.setUpdUser(haUserId);
			Timestamp current = GrDate.getSysTimestamp();
			haUserDspOrderDto.setRegDate(current);
			haUserDspOrderDto.setTimestamp(current);
			this.haUserDspOrderDao.insert(haUserDspOrderDto);
			cnt++;
		}

		return cnt;
	}

}
