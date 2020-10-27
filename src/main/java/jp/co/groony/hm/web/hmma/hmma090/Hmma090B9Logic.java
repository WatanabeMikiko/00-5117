package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsSectionDao;
import jp.co.groony.hm.dao.GoodsSectionStaffDao;
import jp.co.groony.hm.dao.HaUserNotGoodsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.dto.GoodsSectionStaffDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * スタッフと商品部門の紐付け ロジック
 * @author ikemoto
 */
public class Hmma090B9Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 商品DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * スタッフ対応不可能商品Dao
	 */
	public HaUserNotGoodsDao haUserNotGoodsDao;

	/**
	 * 販促ユーザDAO
	 */
	public transient HansokuUserDao hansokuUserDao;

	/**
	 * 商品部門DAO
	 */
	public GoodsSectionDao goodsSectionDao;

	/**
	 * 商品部門とスタッフ（販促ユーザ）との紐付けDAO
	 */
	public GoodsSectionStaffDao goodsSectionStaffDao;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 販促ユーザの一覧を取得
	 *
	 * @param companyCd   会社コード
	 * @param tenpoGroupNo   店舗グループ
	 * @return
	 */
	public List<HansokuUserDto> getHansokuUserList(Integer companyCd, Integer tenpoGroupNo) {

		if (companyCd == null) throw new SRuntimeException("Eapp0003");

		return this.hansokuUserDao.selectOnCompany(companyCd, null,null,null,tenpoGroupNo, HmConst.SORT_HA_USERNAME_ASC, null, null, null, null, null);
	}

	/**
	 * 商品部門一覧の取得
	 */
	public List<GoodsSectionDto> getGoodsSectionItems(Integer companyCd) {

		return goodsSectionDao.selectByCompanyCd(companyCd);
	}

	/**
	 * スタッフに紐付く部門
	 *
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	public List<GoodsSectionStaffDto> getStaffSection(Integer companyCd, String haUserId) {
		return goodsSectionStaffDao.selectByHaUserId(companyCd, haUserId);
	}

	/**
	 * 商品部門とスタッフ（販促ユーザ）との紐付け登録、削除
	 *
	 * @param companyCd
	 * @param hansokuUserDtoItems
	 */
	public void update(Integer companyCd, List<HansokuUserDto> hansokuUserDtoItems, String loginUserId) {

		GoodsSectionStaffDto goodsSectionStaffDto = null;
		Timestamp timestamp = GrDate.getSysTimestamp();
		for (HansokuUserDto hansokuUserDto : hansokuUserDtoItems) {

			//部門全体フラグの更新
    		hansokuUserDto.setUpdUser(loginUserId);
    		try{
    			this.hansokuUserDao.update(hansokuUserDto);
    		}catch (NotSingleRowUpdatedRuntimeException e){
    			//排他エラー
    			throw new SRuntimeException("Wapp0001");
    		}

			if (hansokuUserDto.getSelectedGoodsSectionItems() != null) {
    			for (GoodsSectionDto goodsSectionDto : hansokuUserDto.getSelectedGoodsSectionItems()) {

    				//部門全体
    				if (Hmma090B9Page.SECTION_ALL == goodsSectionDto.getSectionCd()) {
    					continue;
    				}

   					goodsSectionStaffDto = this.goodsSectionStaffDao.selectById(companyCd, goodsSectionDto.getSectionCd(), hansokuUserDto.getHaUserId());
    				//追加
    				if (goodsSectionDto.isAddFlg()) {

    					if (goodsSectionStaffDto == null) {

                    		goodsSectionStaffDto = new GoodsSectionStaffDto();
                    		goodsSectionStaffDto.setCompanyCd(companyCd);
                    		goodsSectionStaffDto.setSectionCd(goodsSectionDto.getSectionCd());
                    		goodsSectionStaffDto.setHaUserId(hansokuUserDto.getHaUserId());
                    		goodsSectionStaffDto.setRegUser(loginUserId);
                    		goodsSectionStaffDto.setRegDate(timestamp);
                    		goodsSectionStaffDto.setUpdUser(loginUserId);
                    		goodsSectionStaffDto.setTimestamp(timestamp);

                    		this.goodsSectionStaffDao.insert(goodsSectionStaffDto);
    					}

    				//削除
    				} else if (goodsSectionDto.isDelFlg()) {

    					if (goodsSectionStaffDto != null) {
    						this.goodsSectionStaffDao.delete(goodsSectionStaffDto);
    					}
    				}
    			}
			}
		}

	}

}
