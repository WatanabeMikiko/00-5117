/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.text.ParseException;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dao.SequenceDao;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.util.GrDate;

/**
 * 特定コースチケット売上分析設定　ロジック
 * @author a.satou
 *
 */
public class Hmma024E1Logic extends Hmma024Logic {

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
	 * POS管理DAO
	 */
	public PosSystemManageDao posSystemManageDao;

	/**
	 * 店舗グループ一覧取得
	 * @param
	 * @return
	 */
	public List<PosSystemManageDto> selectPsmTicketsMaxGoodsId(final Hmma024E1Page page) {

		return this.posSystemManageDao.selectPsmTicketsMaxGoodsId(
				page.getHansokuUserDto().getCompanyCd(),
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

//	/**
//	 * 特定コースチケット情報を削除
//	 * @param  ページクラス
//	 * @return 業務商品紐付DTO
//	 * @throws ParseException
//	 */
//	public PosSystemManageDto delTicketsMaxGoodsId(Hmma024E1Page page) {
//
//		PosSystemManageDto psmDto = new PosSystemManageDto();
//		//POS管理TBL登録情報取得
//    	psmDto = this.posSystemManageDao.selectByCoOfId(page.posSystemManageItems.get(page.posSystemManageIndex).getCompanyCd(),
//    			page.posSystemManageItems.get(page.posSystemManageIndex).getOfficeCd());
//
//    	//特定コースチケット名
//    	psmDto.setGoodsName(null);
//    	//特定コースチケットID
//    	psmDto.setTicketsMaxGoodsId(null);
//    	//登録ユーザ
//    	psmDto.setRegUser(page.getHansokuUserDto().getHaUserId());
//    	//登録日付
//    	psmDto.setRegDate(GrDate.getSysTimestamp());
//    	//更新ユーザ
//    	psmDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
//
//    	this.posSystemManageDao.update(psmDto);
//
//		return psmDto;
//	}
}
