/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.KarteDao;
import jp.co.groony.hm.dao.KokyakuMileageDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.web.hmma.logic.KarteLogic;
import jp.co.groony.util.GrDate;



/**
 * 予約管理-複数予約ダイアログ ロジック
 * @author maetani
 *
 */
public class Hmma02840Logic extends Hmma028RegistReservationLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 商品グループDAO
	 */
	public GoodsDao goodsDao;

	/**
	 * カルテ情報 DAO
	 */
	public KarteDao karteDao;

	/** #3235 ryu_noguchi add start	 */
	/**
	 * 顧客マイレージ情報　DAO
	 */
	public KokyakuMileageDao KokyakuMileageDao;
	/** #3235 ryu_noguchi add end	 */

	/**
	 * 電子カルテロジック
	 */
	public KarteLogic karteLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	GoodsDto goodsDto;

	public String getGoodsNameNotTicket(Integer companyCd, String oneGoodsId){
		String retGoodsName = null;
		String kbna = "1";
		String kbnb = "2";

		goodsDto = this.goodsDao.selectByGoodsId(companyCd, oneGoodsId);

		if(goodsDto == null){
			return retGoodsName;
		}

		if( !(goodsDto.getGdsTicketKbn().equals(kbna) || goodsDto.getGdsTicketKbn().equals(kbnb)) ){
			retGoodsName = goodsDto.getGdsGoodsName();
		}

		return retGoodsName;
	}


	public String getGoodsGroupIdNotTicket(Integer companyCd, String oneGoodsId){
		String getGoodsGroupIdNotTicket = null;
		String kbna = "1";
		String kbnb = "2";
		String kbnc = "5"; // 月会費

		goodsDto = this.goodsDao.selectByGoodsId(companyCd, oneGoodsId);

		if(goodsDto == null){
			return getGoodsGroupIdNotTicket;
		}

		if( !(goodsDto.getGdsTicketKbn().equals(kbna) || goodsDto.getGdsTicketKbn().equals(kbnb) || goodsDto.getGdsTicketKbn().equals(kbnc)) ){
			getGoodsGroupIdNotTicket = goodsDto.getGdsGoodsGroup();
		}

		return getGoodsGroupIdNotTicket;
	}

	/*
	while (iteratorGoodIdItems.hasNext()) {
	    String oneGoodsId = iteratorGoodIdItems.next();
		// 商品IDよりチケット種別を取得する
		// もし1または2ならば削除

	    goodsDto = this.goodsDao.selectByGoodsId(companyCd, oneGoodsId);

		// goods情報でチケット該当であれば削除
	    if (goodsDto.getGdsTicketKbn() == "1" || goodsDto.getGdsTicketKbn() == "2") {
	        // 1と2 は削除
	        iteratorGoodIdItems.remove();
	        iteratorGroupIdItems.remove();
	        iteratorGoodsNameItems.remove();
	    }
	}
	*/

	/**
	 * 予約日一覧取得（2019/8/19）（Hmma02840 カレンダー用）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @param year
	 * @param month
	 * @return
	 */
	public List<Integer> selectReservationDateThisMonth(Integer companyCd, Integer officeCd, String haUserId, Integer year, Integer month) {

		return this.reservationDao.selectReservationDateThisMonth(companyCd, officeCd, haUserId, year, month);
	}


	/**
	 * 予約日一覧取得（2019/8/19）（Hmma02840 一覧用）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @param year
	 * @param month
	 * @param maxMonthNum
	 * @param limitCnt
	 * @return
	 */
	public List<String> selectReservationFromThisMonth(Integer companyCd, Integer officeCd, String haUserId, Integer year, Integer month, Integer maxMonthNum, Integer limitCnt) {
		// 変更
		// return this.reservationDao.selectReservationFromThisMonth(companyCd, officeCd, year, month);
		String strFromYMD;
		String strToYMD;
		Date fromYMD;
		Date workToYMD;
		Date toYMD;

		fromYMD = GrDate.changeDate(year, month, 1);
		strFromYMD = GrDate.dateToStr(fromYMD, "yyyy-MM-dd");
		workToYMD = GrDate.addMonth(fromYMD, maxMonthNum);	// 月数を加算
		toYMD = GrDate.addDate(workToYMD, -1);		// 日付を-1（前月の最終日を取得）
		strToYMD = GrDate.dateToStr(toYMD, "yyyy-MM-dd");

		return this.reservationDao.selectReservationFromThisMonth(companyCd, officeCd, haUserId, strFromYMD, strToYMD, limitCnt);
	}

}
