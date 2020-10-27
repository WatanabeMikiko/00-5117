/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.text.ParseException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.logic.GoodsLogic;

/**
 * 商品の新規登録　ロジック
 * @author T.Anzawa
 *
 */
public class Hmma024E2Logic extends Hmma024Logic {

	/**
	 * 商品共通ロジック
	 */
	public transient GoodsLogic goodsLogic;

	/**
	 * POS管理DAO
	 */
	public PosSystemManageDao posSystemManageDao;

	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 店舗TBL DAO
	 */
	public transient OfficeDao officeDao;

	/**
	 * 販促ユーザDAO
	 */
	public transient HansokuUserDao hansokuUserDao;

	/**
	 * 商品の取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public GoodsDto getGoodsIdDto(Integer companyCd, String goodsId) {

		return goodsDao.selectById(companyCd, goodsId);
	}

	/**
	 * 店舗グループ一覧取得
	 * @param
	 * @return
	 */
	public List<PosSystemManageDto> selectPsmTicketsMaxGoodsId(final Hmma024E2Page page) {

		return this.posSystemManageDao.selectPsmTicketsMaxGoodsId(
				page.getHansokuUserDto().getCompanyCd(),
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * 特定コースチケットの登録
	 *
	 * @param page
	 */
	public void insertTicketsMaxGoodsId(Hmma024E2Page page) {

		if (page.posSystemManageItems != null) {

			//一括
			if (HmConst.REGISTER_ALL.equals(page.ticketsMaxGoodsIdFlg)) {

				//一括設定のため店舗情報を取り直す
				page.posSystemManageItems = this.posSystemManageDao.selectTicketChangeKbnByTenpoGroupNo(page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getTenpoGroupNo());
	    		//POS管理TBL登録
	    		for (PosSystemManageDto psmUpDto : page.posSystemManageItems) {

        			this.posSystemManageDao.update(this.setTicketsMaxGoodsId(page, psmUpDto));
    			}

    		//店舗ごと
			} else {

		    	PosSystemManageDto psmDto = new PosSystemManageDto();
		    	//POS管理TBL登録情報取得
		    	psmDto = this.posSystemManageDao.selectByCoOfId(page.posSystemManageItems.get(page.posSystemManageIndex).getCompanyCd(),
		    			page.posSystemManageItems.get(page.posSystemManageIndex).getOfficeCd());

		    	//特定コースチケット名
		    	psmDto.setGoodsName(page.goodsName);
		    	//特定コースチケットID
		    	psmDto.setTicketsMaxGoodsId(page.goodsId);
		    	//更新ユーザ
		    	psmDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		    	this.posSystemManageDao.update(psmDto);

    		}
		}
	}

	/**
	 * 一括特定コースチケットをPOS管理TBL登録情報設定
	 * @param  ページクラス
	 * @return 業務商品紐付DTO
	 * @throws ParseException
	 */
	private PosSystemManageDto setTicketsMaxGoodsId(Hmma024E2Page page, PosSystemManageDto psmUpDto) {

		PosSystemManageDto psmDto = new PosSystemManageDto();
		//POS管理TBL登録情報取得
    	psmDto = this.posSystemManageDao.selectByCoOfId(psmUpDto.getCompanyCd(),
    			psmUpDto.getOfficeCd());

    	//特定コースチケット名
    	if(page.goodsName != null){
    		psmDto.setGoodsName(page.goodsName);
    		//特定コースチケットID
        	psmDto.setTicketsMaxGoodsId(page.goodsId);
        	//更新ユーザ
        	psmDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
    	} else {
    		psmDto.setGoodsName(null);
    		//特定コースチケットID
        	psmDto.setTicketsMaxGoodsId(null);
        	//更新ユーザ
        	psmDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
    	}

		return psmDto;
	}
}
