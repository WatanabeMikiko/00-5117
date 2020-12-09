/**
 * マスタメンテ
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HaUserAllDspOrderDao;
import jp.co.groony.hm.dao.HaUserTenpoGroupDspOrderDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.HaUserAllDspOrderDto;
import jp.co.groony.hm.dto.HaUserDspOrderDto;
import jp.co.groony.hm.dto.HaUserTenpoGroupDspOrderDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;

/**
 * 全店担当者表示順設定 ロジック
 * @author
 *
 */
public class Hmma090N1Logic extends Hmma090Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 担当スタッフ全店表示順 Dao
	 */
	public transient HaUserTenpoGroupDspOrderDao haUserTenpoGroupDspOrderDao;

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
	public List<HaUserTenpoGroupDspOrderDto> getHaUserTenpoGroupDspOrderList(Integer companyCd, Integer tenpoGroup) {

		// 会社コード、オフィスコードによる担当スタッフ検索
		List<HaUserTenpoGroupDspOrderDto> tempHaUserTenpoGroupDspOrderDtoList	= this.haUserTenpoGroupDspOrderDao.selectByCompanyCd(companyCd, tenpoGroup);

		return tempHaUserTenpoGroupDspOrderDtoList;
	}

	/**
	 * 担当スタッフ表示順 登録
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 担当スタッフ表示順リスト
	 * @param 販売促進ユーザID
	 * @return 更新件数
	 */
	public int registHaUserDspOrder(Integer companyCd, List<HaUserTenpoGroupDspOrderDto> haUserTenpoGroupDspOrderDtoList, String haUserId, Integer tenpoGroup) {

		int cnt = 0;

		// 担当スタッフ表示順データを全削除
		this.haUserTenpoGroupDspOrderDao.deleteByCompanyCd(companyCd,tenpoGroup);

		for(HaUserTenpoGroupDspOrderDto haUserTenpoGroupDspOrderDto : haUserTenpoGroupDspOrderDtoList) {
			haUserTenpoGroupDspOrderDto.setRegUser(haUserId);
			haUserTenpoGroupDspOrderDto.setUpdUser(haUserId);
			Timestamp current = GrDate.getSysTimestamp();
			haUserTenpoGroupDspOrderDto.setRegDate(current);
			haUserTenpoGroupDspOrderDto.setTimestamp(current);
			this.haUserTenpoGroupDspOrderDao.insert(haUserTenpoGroupDspOrderDto);
			cnt++;
		}

		return cnt;
	}


}
