/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma030;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import jp.co.groony.hm.dao.AccountingPeriodDao;
import jp.co.groony.hm.dao.AppFunctionCtrlDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.NewsLetterDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.PosPortalCommentDao;
import jp.co.groony.hm.dao.PosPortalCommentDisplayDao;
import jp.co.groony.hm.dao.PosTermDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.AppFunctionCtrlDto;
import jp.co.groony.hm.dto.NewsLetterDto;
import jp.co.groony.hm.dto.PosPortalCommentDisplayDto;
import jp.co.groony.hm.dto.PosPortalCommentDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;


/**
 * POSポータルロジック
 * @author shirokawa
 *
 */
public class Hmma03000Logic extends HmmaLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * オフィスDAO
	 */
	public OfficeDao officeDao;

	/**
	 * 予約DAO
	 */
	public ReservationDao reservationDao;

	/**
	 * ニュースレターDAO
	 */
	public NewsLetterDao newsLetterDao;

	/**
	 * POS端末DAO
	 */
	public PosTermDao posTermDao;

	/**
	 * 会計期間DAO
	 */
	public AccountingPeriodDao accountingPeriodDao;

	/**
	 * POSポータルコメントDAO
	 */
	public PosPortalCommentDao posPortalCommentDao;

	/**
	 * POSポータル表示コメントDAO
	 */
	public PosPortalCommentDisplayDao posPortalCommentDisplayDao;

	/**
	 * 売上グラフ用売上DAO
	 */
	public SalesGraphDao salesGraphDao;

	/**
	 * 商品（商品グループ）別円グラフ用DAO
	 */
	public SalesPieGraphAnalyzeDao salesPieGraphAnalyzeDao;

	/**
	 * ポータル用売上DAO
	 */
	public SalesPortalDao salesPortalDao;

	/**
	 * 売上ランキングDAO
	 */
	public SalesRankingDao salesRankingDao;

	/**
	 * 購入サービスDAO
	 */
	public KounyuServiceDao kounyuServiceDao;

	/**
	 * 有効機能TBL DAO
	 */
	public AppFunctionCtrlDao appFunctionCtrlDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 最終同期時間取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public Timestamp selectPosSyncDate(Integer companyCd,Integer officeCd){
		return posTermDao.selectPosSyncDate(companyCd,officeCd);
	}

	/**
	 * ポータル用の売上取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	public List<SalesPortalDto> selectSalesPortal(Integer companyCd,Integer tenpoGroupNo,Timestamp ts){
		return this.salesPortalDao.selectSalesPortal(companyCd, tenpoGroupNo,ts);
	}

	/**
	 * 表示コメント取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	public PosPortalCommentDisplayDto selectPosPortalCommentDisplay(Integer companyCd,Integer tenpoGroupNo){

		List<PosPortalCommentDisplayDto> ppcdList = this.posPortalCommentDisplayDao.selectByCompanyCdTenpoGroupNo(companyCd,tenpoGroupNo);
		//重さの合計を取得する
		int sum = 0;
		for(PosPortalCommentDisplayDto ppcdDto:ppcdList){
			sum += ppcdDto.getPpcdWeighted();
		}
		//0の時リターン
		if(sum == 0)return null;
		//0～(sum-1)の乱数を取得する
		int dispInt = new Random().nextInt(sum);
		//乱数部分のコメントを返す
		int index = 0;
		for(PosPortalCommentDisplayDto ppcdDto:ppcdList){
			if(index <= dispInt
					&& dispInt < index + ppcdDto.getPpcdWeighted()){
				//埋め込み文字を埋め込んでから返す
				if(ppcdDto.getPpcdEmbedded1() != null)ppcdDto.setPosPortalCommentBody(ppcdDto.getPosPortalCommentBody().replace("{0}",ppcdDto.getPpcdEmbedded1()));
				if(ppcdDto.getPpcdEmbedded2() != null)ppcdDto.setPosPortalCommentBody(ppcdDto.getPosPortalCommentBody().replace("{1}",ppcdDto.getPpcdEmbedded2()));
				if(ppcdDto.getPpcdEmbedded3() != null)ppcdDto.setPosPortalCommentBody(ppcdDto.getPosPortalCommentBody().replace("{2}",ppcdDto.getPpcdEmbedded3()));
				return ppcdDto;
			}
			index += ppcdDto.getPpcdWeighted();
		}

		return null;
	}

	/**
	 * 過去日の表示コメント取得
	 * @param ts
	 * @return
	 */
	public PosPortalCommentDisplayDto getPosPortalCommentDisplayDate(Timestamp ts){
		//過去の日付用コメントを取得
		PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(9,1);
		//コメント本文、CSSクラスを設定する
		PosPortalCommentDisplayDto ppcdDto = new PosPortalCommentDisplayDto();
		ppcdDto.setPosPortalCommentBody(ppcDto.getPosPortalCommentBody().replace("{0}",GrDate.timestampToStr(ts,"yyyy年M月")));
		ppcdDto.setPpcCssClass(ppcDto.getPpcCssClass());
		return ppcdDto;
	}

	/**
	 * 年のグラフ用売上取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	public List<SalesGraphDto> selectSalesGraphYear(Integer companyCd,Integer tenpoGroupNo,Timestamp ts){
//		return salesGraphDao.selectSalesGraphYear(companyCd, tenpoGroupNo,ts);
		return salesGraphDao.selectSalesGraphYearOver9(companyCd, tenpoGroupNo, ts);
	}

	/**
	 * 月のグラフ用売上取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	public List<SalesGraphDto> selectSalesGraphMonth(Integer companyCd,Integer tenpoGroupNo,Timestamp ts){
//		return salesGraphDao.selectSalesGraphMonth(companyCd, tenpoGroupNo,ts);
		return salesGraphDao.selectSalesGraphMonthOver9(companyCd, tenpoGroupNo, ts);
	}

	/**
	 * 商品グループ別売上の円グラフデータ作成
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param sex
	 * @return
	 */
	public List<SalesPieGraphDto> selectGoodsGroupSalesPieGraph(Integer companyCd,Integer tenpoGroupNo,String sex,Timestamp ts){
		List<SalesPieGraphDto> retData = new ArrayList<SalesPieGraphDto>();
		List<SalesPieGraphAnalyzeDto> nowData = this.salesPieGraphAnalyzeDao.selectGoodsGroupPieGraphNow(companyCd, tenpoGroupNo,sex,ts);
		String firstGoodsGroup = null;
		String secondGoodsGroup = null;
		String thirdGoodsGroup = null;
		if(nowData.size() != 0){
			if(nowData.size() >= 1)firstGoodsGroup = nowData.get(0).getGoodsGroup();
			if(nowData.size() >= 2)secondGoodsGroup = nowData.get(1).getGoodsGroup();
			if(nowData.size() >= 3)thirdGoodsGroup = nowData.get(2).getGoodsGroup();
			List<SalesPieGraphAnalyzeDto> previousData = this.salesPieGraphAnalyzeDao.selectGoodsGroupPieGraphPrevious(companyCd, tenpoGroupNo, sex,ts, firstGoodsGroup, secondGoodsGroup, thirdGoodsGroup);
			for(int i = 0 ; i < nowData.size() ; i++ ){
				SalesPieGraphDto spgDto = new SalesPieGraphDto();
				if(nowData.get(i).getGoodsGroupName() != null) spgDto.setGoodsName(nowData.get(i).getGoodsGroupName());
				else spgDto.setGoodsName("その他");
				spgDto.setNowTotal(nowData.get(i).getTotal());
				if(this.compareString(nowData.get(i).getGoodsGroup(),previousData.get(i).getGoodsGroup())) spgDto.setPreviousTotal(previousData.get(i).getTotal());
				else spgDto.setPreviousTotal(0L);
				retData.add(spgDto);
			}
		}
		//retDataが4個ないと円グラフが表示されないのでダミーを追加する。
		//0個の場合は「売上データがありません。」を表示する。
		while(retData.size() != 0 && retData.size() < 4) {
			SalesPieGraphDto spgDto = new SalesPieGraphDto();
			spgDto.setGoodsName("-");
			spgDto.setNowTotal(0L);
			spgDto.setPreviousTotal(0L);
			retData.add(spgDto);
		}
		return retData;
	}

	/**
	 * 商品別売上の円グラフデータ作成
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param sex
	 * @return
	 */
	public List<SalesPieGraphDto> selectGoodsSalesPieGraph(Integer companyCd,Integer tenpoGroupNo,String sex,Timestamp ts){
		List<SalesPieGraphDto> retData = new ArrayList<SalesPieGraphDto>();
		List<SalesPieGraphAnalyzeDto> nowData = salesPieGraphAnalyzeDao.selectGoodsPieGraphNow(companyCd, tenpoGroupNo,sex,ts);
		String firstGoodsId = null;
		String secondGoodsId = null;
		String thirdGoodsId = null;
		if(nowData.size() != 0){
			if(nowData.size() >= 1)firstGoodsId = nowData.get(0).getGoodsId();
			if(nowData.size() >= 2)secondGoodsId = nowData.get(1).getGoodsId();
			if(nowData.size() >= 3)thirdGoodsId = nowData.get(2).getGoodsId();
			List<SalesPieGraphAnalyzeDto> previousData = this.salesPieGraphAnalyzeDao.selectGoodsPieGraphPrevious(companyCd, tenpoGroupNo, sex,ts, firstGoodsId, secondGoodsId, thirdGoodsId);
			for(int i = 0 ; i < nowData.size() ; i++ ){
				SalesPieGraphDto spgDto = new SalesPieGraphDto();
				if(nowData.get(i).getGoodsName() != null) spgDto.setGoodsName(nowData.get(i).getGoodsName());
				else spgDto.setGoodsName("その他");
				spgDto.setNowTotal(nowData.get(i).getTotal());
				if(this.compareString(nowData.get(i).getGoodsId(),previousData.get(i).getGoodsId())) spgDto.setPreviousTotal(previousData.get(i).getTotal());
				else spgDto.setPreviousTotal(0L);
				retData.add(spgDto);
			}
		}
		//retDataが4個ないと円グラフが表示されないのでダミーを追加する。
		//0個の場合は「売上データがありません。」を表示する。
		while(retData.size() != 0 && retData.size() < 4) {
			SalesPieGraphDto spgDto = new SalesPieGraphDto();
			spgDto.setGoodsName("-");
			spgDto.setNowTotal(0L);
			spgDto.setPreviousTotal(0L);
			retData.add(spgDto);
		}
		return retData;
	}

	/**
	 * 今日から7日後までに配信予定のニュースレターを取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	public List<NewsLetterDto> selectNewsLetter(Integer companyCd,Integer tenpoGroupNo){

		Timestamp staTs = GrDate.getSysTimestamp();
		Timestamp endTs = GrDate.addDate(GrDate.getSysTimestamp(), 7);

		boolean monthAstride = !GrDate.timestampToStr(staTs, "MM").equals(GrDate.timestampToStr(endTs, "MM"));

		return this.newsLetterDao.selectPortalNewsLetter(companyCd, tenpoGroupNo, staTs, endTs, GrDate.getNowMonth(), monthAstride);
	}

	/**
	 * 本日の予約取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<ReservationDto> selectReservation(Integer companyCd,Integer officeCd){
		return this.reservationDao.selectReservationToday2Hours(companyCd, officeCd);
	}

	/**
	 * 店舗数取得
	 * @param companyCd
	 * @return
	 */
	public int selectOfficeCnt(Integer companyCd){
		return this.officeDao.selectByCoCd(companyCd).size();
	}

	/**
	 * 店舗売上ランキング取得
	 * @param companyCd
	 * @return
	 */
	public List<SalesRankingDto> selectTenpoRanking(Integer companyCd,Timestamp ts){
		return this.salesRankingDao.selectTenpoRanking(companyCd,ts);
	}

	/**
	 * 担当別売上ランキング取得
	 * @param companyCd
	 * @return
	 */
	public List<SalesRankingDto> selectHaUserRanking(Integer companyCd,Timestamp ts){
		return this.salesRankingDao.selectHaUserRanking(companyCd,ts);
	}

	/**
	 * 現在の会計期間NOを取得
	 * @param companyCd
	 * @return
	 */
	public Integer getNowAccountingPeriod(Integer companyCd){
		AccountingPeriodDto apDto = this.accountingPeriodDao.selectByDateAndCompanyCd(companyCd, GrDate.getSysDate());
		return apDto!=null ? apDto.getApNo() : null;
	}

	/**
	 * 最初の月を取得
	 * @return
	 */
	public Timestamp getFirstMonth(Integer companyCd){
		Date date = this.accountingPeriodDao.selectFirstPeriodBeginning(companyCd);
		if(date == null)date = GrDate.getSysDate();
		return GrDate.dateToTimestamp(date);
	}

	/**
	 * 文字列比較
	 */
	private boolean compareString (String val1, String val2){

		try{
			if(val1.equals(val2)){
				return true;
			}else{
				return false;
			}
		}catch(NullPointerException e){
			//NULL同士の場合、同じ値とする
			if(val1 == null && val2 == null){
				return true;
			}else{
				return false;
			}
		}
	}

	/**
	 * 契約サービスの有無
	 * @return
	 */
	public boolean isContractAble(Integer companyCd, String serviceCd){

		if (null == kounyuServiceDao.selectNotExcludeById(companyCd, serviceCd)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 有効機能の取得
	 * @param companyCd
	 * @return
	 */
	public String[] getAppFunctionCdArray(Integer companyCd){

		List<AppFunctionCtrlDto> dtoList = appFunctionCtrlDao.selectByCompanyCd(companyCd);
		List<String> list = new ArrayList<String>();

		for (AppFunctionCtrlDto dto : dtoList) {
			list.add(dto.getAppFunctionCd());
		}

		return (String[])list.toArray(new String[0]);
	}

}
