/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma023;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ConsumerKbnDao;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;




/**
 * 売上高別高低比較(客層別入客数)
 * @author shimajiri
 *
 */
public class Hmma02306Logic extends Hmma023Logic {
	/**
	 * 合計値(上位20％)
	 */
	private BigDecimal up;
	/**
	 * 合計値(下位20％)
	 */
	private BigDecimal dwn;

	/**
	 * 年代種別
	 */
	public ConsumerKbnDao consumerKbnDao;
	/**
	 * 客層別入客数平均の算出
	 * @param page
	 * @return
	 * @throws Exception
	 */
	public List<SalesRankDto> rankDaysList(Hmma02306Page page) throws Exception{
		//初期化
		Integer officeCd = page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup));

		up = new BigDecimal(0);
		dwn = new BigDecimal(0);
		List<SalesRankDto> salesRunkList = new ArrayList<SalesRankDto>();
		//分析開始日から分析終了日までの休日を抜いた日数×20％(端数切り上げ)
		BigDecimal limit = new BigDecimal(
				this.salesRankDao.selectWeekCount(page.getHansokuUserDto().getCompanyCd(),
						null, GrDate.timestampToStr(page.analyzeSta,"yyyy/MM/dd"),
						GrDate.timestampToStr(page.analyzeEnd,"yyyy/MM/dd"),page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup))) * 0.2).setScale(0, BigDecimal.ROUND_UP);
		//上位日20％
		List<String> upList = this.salesRankDao.selectSalesUp(
				page.getHansokuUserDto().getCompanyCd(),
				GrDate.timestampToStr(page.analyzeSta,"yyyy/MM/dd"),
				GrDate.timestampToStr(page.analyzeEnd,"yyyy/MM/dd"),
				HmConst.POS_RETURNED_SAL,limit.intValue(),officeCd);
		//下位日20％
		List<String> dwnList = this.salesRankDao.selectSalesDwn(
				page.getHansokuUserDto().getCompanyCd(),
				GrDate.timestampToStr(page.analyzeSta,"yyyy/MM/dd"),
				GrDate.timestampToStr(page.analyzeEnd,"yyyy/MM/dd"),
				HmConst.POS_RETURNED_SAL,limit.intValue(),officeCd);

		if( (upList == null || upList.size() == 0) || (dwnList == null || dwnList.size() == 0) ){
			//分析期間中に営業時間が存在しない
			FacesMessageUtil.addInfoMessage("Iapp1235");
			return null;
		}

		String[] upDate = (String[])upList.toArray(new String[]{});
		String[] dwnDate = (String[])dwnList.toArray(new String[]{});

		//データ取得＆セット
		List<ConsumerKbnDto> lstConsumerKbnDtos = this.consumerKbnDao.selectListByCompanyCd(page.getHansokuUserDto().getCompanyCd());
		for(ConsumerKbnDto consumerKbnDto : lstConsumerKbnDtos) {
			salesRunkList.add(this.selectSalesDto(page.getHansokuUserDto().getCompanyCd(),officeCd,upDate,dwnDate,limit,consumerKbnDto.getConsumerKbnName(),consumerKbnDto.getConsumerKbnCd()));
		}

		//四捨五入した値を加算すると、メニュー画面の数値と異なる為再取得。表示上の合計と違うことがあるが問題なし。
		this.up = this.salesRankDao.selectByDayToCustomerKbm(page.getHansokuUserDto().getCompanyCd(), upDate, HmConst.POS_RETURNED_SAL, officeCd, null).divide(limit,1,BigDecimal.ROUND_HALF_UP);

		this.dwn =this.salesRankDao.selectByDayToCustomerKbm(page.getHansokuUserDto().getCompanyCd(), dwnDate, HmConst.POS_RETURNED_SAL, officeCd, null).divide(limit,1,BigDecimal.ROUND_HALF_UP);


//		//合計値計算
//		for(SalesRankDto salDto:salesRunkList){
//			//合計値上位
//			this.up = this.up.add(salDto.getSalesUp() != null ?salDto.getSalesUp():new BigDecimal(0));
//			//合計値下位
//			this.dwn = this.dwn.add(salDto.getSalesDwn() != null ?salDto.getSalesDwn():new BigDecimal(0));
//		}
		return salesRunkList;
	}
	/**
	 * データ取得
	 * @param companyCd
	 * @param officeCd
	 * @param startTime
	 * @param endTime
	 * @param upList
	 * @param dwnList
	 * @param limit
	 * @return salRankList
	 * @throws Exception
	 */
	public SalesRankDto selectSalesDto(Integer companyCd,
			Integer officeCd,
			String[] salesUpDate,
			String[] salesDwnDate,
			BigDecimal limit,
			String name,
			String customerKbn) throws Exception{
		//初期化
		SalesRankDto salesRankDto = new SalesRankDto();
		//客層別入客数
		BigDecimal salesUp = this.salesRankDao.selectByDayToCustomerKbm(companyCd, salesUpDate, HmConst.POS_RETURNED_SAL, officeCd, customerKbn).divide(limit,1,BigDecimal.ROUND_HALF_UP);

		BigDecimal salesDwn = this.salesRankDao.selectByDayToCustomerKbm(companyCd, salesDwnDate, HmConst.POS_RETURNED_SAL, officeCd, customerKbn).divide(limit,1,BigDecimal.ROUND_HALF_UP);

		String salesUpText = GrStr.fractionSpace(String.valueOf(salesUp.floatValue()),1,"&nbsp;",false);

		String salesDwnText = GrStr.fractionSpace(String.valueOf(salesDwn.floatValue()),1,"&nbsp;",false);

		//データセット
		salesRankDto.setSalesUp(salesUp);

		salesRankDto.setSalesUpText(salesUpText);

		salesRankDto.setSalesDwn(salesDwn);

		salesRankDto.setSalesDwnText(salesDwnText);

		salesRankDto.setOpenTime(name);



		return salesRankDto;
	}

	/**
	 *
	 * @return up
	 */
	public BigDecimal getUp() {
		return up;
	}

	/**
	 *
	 * @return dwn
	 */
	public BigDecimal getDwn() {
		return dwn;
	}

}
