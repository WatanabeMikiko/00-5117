/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CustomerPerJobDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.SequenceDao;
import jp.co.groony.hm.dto.CustomerPerJobDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.util.GrStr;

/**
 * 天候分析
 * @author matuda
 *
 */
public class Hmma02204Logic extends Hmma022Logic {
	
	/**
	 *　店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;
	
	/**
	 * シーケンスDAO
	 */
	public SequenceDao sequenceDao;
	
	/**
	 * DAO
	 */
	public SalesCustomerDao salesCustomerDao;
	
	/**
	 * 
	 */
	public CustomerPerJobDao customerPerJobDao;
	
	/**
	 * 商品Dao
	 */
	public GoodsDao goodsDao;
	
	/**
	 * 最大値Dto
	 */
	public SalesCustomerDto maxDto;
	
	/**
	 * 時間帯をString 変換
	 * @return　String hh24で返す
	 */
	private String timelyStr( Integer timely ){
		
		//null処理
		if( null == timely ) return null;
 	
		//時間帯String生成
		if( timely <= 9 ){
			return "0" + Integer.toString(timely);
		}else{
			return Integer.toString(timely);
		}
	}
	/**
	 * 合計時間帯取得
	 * @param fastInt　オープン時間（週の中で一番早い時間）
	 * @param i	オープン時間にプラスする時間
	 * @param fastInt
	 */
	private Integer addTimelyInt( int fastInt, int i ){
		
		//オープン時間+追加時間
		Integer addTimely = fastInt + i;
		
		//24以降を0からに変換
		if ( addTimely >= 24 ) addTimely = addTimely -24;
		
		return addTimely;
		
	}
	
	
	/**
	 * 天候別商品売上リスト
	 */
	public List<SalesCustomerDto> selGoodsLisDataSet( final Hmma02204Page page ){
		
		//営業時間のチェック(営業開始時間)
		int fastInt = 0;
		
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup));
		
		//一番早い営業時間を取得
		Time fastTime = this.changeDateTimeDao.selFastOpenTimeByCompanyCdOfficeCd(page.getHansokuUserDto().getCompanyCd(),officeCd);
		if( null != fastTime ){
			final String fastStr = fastTime.toString().substring(0, 2);
			fastInt = Integer.valueOf(fastStr);
		}
		//各時間取得
		page.timely0 = this.addTimelyInt(fastInt,0 );
		page.timely1 = this.addTimelyInt(fastInt,1 );
		page.timely2 = this.addTimelyInt(fastInt,2 );
		page.timely3 = this.addTimelyInt(fastInt,3 );
		page.timely4 = this.addTimelyInt(fastInt,4 );
		page.timely5 = this.addTimelyInt(fastInt,5 );
		page.timely6 = this.addTimelyInt(fastInt,6 );
		page.timely7 = this.addTimelyInt(fastInt,7 );
		page.timely8 = this.addTimelyInt(fastInt,8 );
		page.timely9 = this.addTimelyInt(fastInt,9 );
		page.timely10 = this.addTimelyInt(fastInt,10 );
		page.timely11 = this.addTimelyInt(fastInt,11 );
		page.timely12 = this.addTimelyInt(fastInt,12 );
		page.timely13 = this.addTimelyInt(fastInt,13 );
		page.timely14 = this.addTimelyInt(fastInt,14 );
		page.timely15 = this.addTimelyInt(fastInt,15 );
		page.timely16 = this.addTimelyInt(fastInt,16 );
		page.timely17 = this.addTimelyInt(fastInt,17 );
		page.timely18 = this.addTimelyInt(fastInt,18 );
		page.timely19 = this.addTimelyInt(fastInt,19 );
		page.timely20 = this.addTimelyInt(fastInt,20 );
		page.timely21 = this.addTimelyInt(fastInt,21 );
		page.timely22 = this.addTimelyInt(fastInt,22 );
		page.timely23 = this.addTimelyInt(fastInt,23 );
		
		
		
		//検索時間帯セット
		String timely0 = this.timelyStr( page.timely0 );
		String timely1 = this.timelyStr( page.timely1 );
		String timely2 = this.timelyStr( page.timely2 );
		String timely3 = this.timelyStr( page.timely3 );
		String timely4 = this.timelyStr( page.timely4 );
		String timely5 = this.timelyStr( page.timely5 );
		String timely6 = this.timelyStr( page.timely6 );
		String timely7 = this.timelyStr( page.timely7 );
		String timely8 = this.timelyStr( page.timely8 );
		String timely9 = this.timelyStr( page.timely9 );
		String timely10 = this.timelyStr( page.timely10 );
		String timely11 = this.timelyStr( page.timely11 );
		String timely12 = this.timelyStr( page.timely12 );
		String timely13 = this.timelyStr( page.timely13 );
		String timely14 = this.timelyStr( page.timely14 );
		String timely15 = this.timelyStr( page.timely15 );
		String timely16 = this.timelyStr( page.timely16 );
		String timely17 = this.timelyStr( page.timely17 );
		String timely18 = this.timelyStr( page.timely18 );
		String timely19 = this.timelyStr( page.timely19 );
		String timely20 = this.timelyStr( page.timely20 );
		String timely21 = this.timelyStr( page.timely21 );
		String timely22 = this.timelyStr( page.timely22 );
		String timely23 = this.timelyStr( page.timely23 );
		
		//気候指定時間帯別表生成
		List<SalesCustomerDto> salLis = new ArrayList<SalesCustomerDto>();
//		//時間帯セット
//		SalesCustomerDto dto = new SalesCustomerDto();
//		dto.setKbnName("項目");
//		dto.setKbnCutName("項目");
//		dto.setZeroData( new BigDecimal(timely0));
//		dto.setOneData( new BigDecimal(timely1));
//		dto.setTwoData( new BigDecimal(timely2));
//		dto.setThrData( new BigDecimal(timely3));
//		dto.setFouData( new BigDecimal(timely4));
//		dto.setFivData( new BigDecimal(timely5));
//		dto.setSixData( new BigDecimal(timely6));
//		dto.setSvnData( new BigDecimal(timely7));
//		dto.setEitData( new BigDecimal(timely8));
//		dto.setNinData( new BigDecimal(timely9));
//		dto.setTenData( new BigDecimal(timely10));
//		dto.setElvData( new BigDecimal(timely11));
//		dto.setTwlData( new BigDecimal(timely12));
//		dto.setTrtData( new BigDecimal(timely13));
//		dto.setFotData( new BigDecimal(timely14));
//		dto.setFitData( new BigDecimal(timely15));
//		dto.setSitData( new BigDecimal(timely16));
//		dto.setSvtData( new BigDecimal(timely17));
//		dto.setEtnData( new BigDecimal(timely18));
//		dto.setNitData( new BigDecimal(timely19));
//		dto.setTwtData( new BigDecimal(timely20));
//		dto.setTtoData( new BigDecimal(timely21));
//		dto.setTttData( new BigDecimal(timely22));
//		dto.setTtsData( new BigDecimal(timely23));
//		dto.setDataTaniName( "時台" );
//		dto.setKbnTotalTaniName( "合計" );
//		salLis.add(dto);
		//各時間帯客数取得
		salLis.add( this.salesCustomerDao.selectHeadCnt(page.getHansokuUserDto().getCompanyCd(),officeCd, new Date( page.analyzeSta.getTime()), new Date( page.analyzeEnd.getTime()), page.schWeather, "客数", "客数", "人", "人", timely0, timely1, timely2, timely3, timely4, timely5, timely6, timely7, timely8, timely9, timely10, timely11, timely12, timely13, timely14, timely15, timely16, timely17, timely18, timely19, timely20, timely21, timely22, timely23) );
		//各時間帯売上高取得
		salLis.add( this.salesCustomerDao.selectSalTotal(page.getHansokuUserDto().getCompanyCd(),officeCd, new Date( page.analyzeSta.getTime()), new Date( page.analyzeEnd.getTime()), page.schWeather, "売上高", "売上高", "円", "円", timely0, timely1, timely2, timely3, timely4, timely5, timely6, timely7, timely8, timely9, timely10, timely11, timely12, timely13, timely14, timely15, timely16, timely17, timely18, timely19, timely20, timely21, timely22, timely23) );	

		//選択中の単独店舗グループコードから店舗コード取得
		//Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup));
		
		//商品別販売数取得
		List<GoodsDto> goodsLis = 
			this.goodsDao.selectByGgrpNameCut(
					page.getHansokuUserDto().getCompanyCd(), 
					officeCd, 
					page.schGoodsGroup, 
					page.cutGdsGoodsNameSize );
		//商品毎に時間帯販売数取得
		for( GoodsDto goodsDto : goodsLis ){
			//商品毎の時間帯別販売個数セット
			salLis.add(this.salesCustomerDao.selectAmountBygoods( page.getHansokuUserDto().getCompanyCd(),officeCd, new Date( page.analyzeSta.getTime()), new Date( page.analyzeEnd.getTime()), page.schWeather, goodsDto.getGdsGoodsName(), goodsDto.getGdsCutGoodsNameDsp(), goodsDto.getGdsGoodsId(), "個", "個", false, timely0, timely1, timely2, timely3, timely4, timely5, timely6, timely7, timely8, timely9, timely10, timely11, timely12, timely13, timely14, timely15, timely16, timely17, timely18, timely19, timely20, timely21, timely22, timely23) );
		}
		
		if( GrStr.isBlank( page.schGoodsGroup ) || HmConst.GOSGROUP_OLD_VALUE.equals( page.schGoodsGroup ) ){
			//過去の商品リスト取得(全グループOR過去の商品選択)
			List<GoodsDto> goodsOldLis = this.goodsDao.selectByGgrpNameCutByOld(page.getHansokuUserDto().getCompanyCd(),officeCd , page.cutGdsGoodsNameSize);
			//商品毎に時間帯販売数取得
			for( GoodsDto goodsOldDto : goodsOldLis ){
				//商品毎の時間帯別販売個数セット
				salLis.add(this.salesCustomerDao.selectAmountBygoods( page.getHansokuUserDto().getCompanyCd(),officeCd, new Date( page.analyzeSta.getTime()), new Date( page.analyzeEnd.getTime()), page.schWeather, goodsOldDto.getGdsGoodsName(), goodsOldDto.getGdsCutGoodsNameDsp(), goodsOldDto.getGdsGoodsId(), "個", "個", true, timely0, timely1, timely2, timely3, timely4, timely5, timely6, timely7, timely8, timely9, timely10, timely11, timely12, timely13, timely14, timely15, timely16, timely17, timely18, timely19, timely20, timely21, timely22, timely23) );
			}
		}
		
		//最大値取得
		this.maxDto = this.salesCustomerDao.selectAmountBygoodsByMax(page.getHansokuUserDto().getCompanyCd(),officeCd, new Date( page.analyzeSta.getTime()), new Date( page.analyzeEnd.getTime()), page.schWeather, page.schGoodsGroup, timely0, timely1, timely2, timely3, timely4, timely5, timely6, timely7, timely8, timely9, timely10, timely11, timely12, timely13, timely14, timely15, timely16, timely17, timely18, timely19, timely20, timely21, timely22, timely23);
		
		return salLis;
		
	}

	/**
	 * 天候リスト表示
	 */
	public void weatherKbnLis( final Hmma02204Page page ){
		
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup));
		
		//天候名リストセット
		page.weatherNameItems = this.hmCommonLogic.hanyouMastDao.selectItemNameByHanyouCd( HmConst.HCD_POS_WEATHER );
		//天候別客数リストセット
		page.headCntItems = this.salesCustomerDao.selectHeadCountGroupWeather(page.getHansokuUserDto().getCompanyCd(),officeCd, new Date(page.analyzeSta.getTime()), new Date(page.analyzeEnd.getTime()));
		//天候別売上高リストセット
		page.salTotalItems = this.salesCustomerDao.selectSalTotalGroupWeather(page.getHansokuUserDto().getCompanyCd(),officeCd, new Date(page.analyzeSta.getTime()), new Date(page.analyzeEnd.getTime()));
		
	}
	
	
	
	/**
	 * 期間付き売上高合計をselect
	 */
	public List<String> selectCustomerJobName(Hmma02202Page page){
		List<CustomerPerJobDto> cpjList = this.selectCustomerPerJob(page);
		ArrayList<String> cpjArray = new ArrayList<String>();
		for(int i = 0;i< cpjList.size();i++){
			cpjArray.add(cpjList.get(i).getCpjJobName());
		}
		List<String> selectCpj = cpjArray;
		return selectCpj;
		
	}

	/**
	 * 期間付き売上高合計をselect
	 */
	public List<CustomerPerJobDto> selectCustomerPerJob(Hmma02202Page page){
		
		//暫定
		return null;//this.customerPerJobDao.selectByCompanyCd(page.getHansokuUserDto().getCompanyCd() );
	}
	
	
//	/**
//	 * 職種別一人当たり客数マスタインサート
//	 */
//	public int insCustomerPerJob(final Hmma02202Page page){
//		//エラー判断
//		this.validate(page,true);
//		CustomerPerJobDto cpjDto = new CustomerPerJobDto();
//
//		//データ設定
//		cpjDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
//		Integer cpjJobNo = this.sequenceDao.getNextvalCustomerPerJobCpjJobNoSeq();
//		cpjDto.setCpjJobNo(cpjJobNo);
//		cpjDto.setCpjDispOrder(page.cpjDispOrderIns);
//		cpjDto.setCpjJobName(page.cpjJobNameIns);
//		cpjDto.setCpjLimit(page.cpjLimitIns);
//		//暫定
//		//cpjDto.setSysInfo(page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
//		int cnt = this.customerPerJobDao.insert(cpjDto);
//		return cnt;
//	}
	
//	/**
//	 * 職種別一人当たり客数の削除
//	 */
//	public int delCustomerPerJob(final Hmma02202Page page){
//
//		//削除
//		int delcnt = this.customerPerJobDao.delete(page.cpjPerJobItems.get(page.cpjPerJobIndex));
//
//		return delcnt;
//	}
	
//	/**
//	 * 職種別一人当たり客数の更新
//	 * @param customerPerJobDto
//	 * @return
//	 */
//	public int updateCustomerPerJob(final Hmma02202Page page){
//		this.validate(page,false);
//		return this.customerPerJobDao.update(page.cpjPerJobItems.get(page.cpjPerJobIndex));
//	}
//	/**
//	 * エラー判断
//	 * @param page
//	 */
//	public void validate(Hmma02202Page page,boolean flg){
//		if(flg){
//			if(page.analyzeSta == null){
//				throw new SRuntimeException("Eapp1221");
//			}
//			if(page.analyzeEnd == null){
//				throw new SRuntimeException("Eapp1222");
//			}
//			if(page.cpjDispOrderIns == null){
//				List<Object> olist = new ArrayList<Object>();
//				olist.add("表示順序(入力用)");
//				throw new SRuntimeException("Eapp1223", olist.toArray());
//			}
//			if(page.cpjJobNameIns == null){
//				List<Object> olist = new ArrayList<Object>();
//				olist.add("必要職種名(入力用)");
//				throw new SRuntimeException("Eapp1223", olist.toArray());
//			}
//			if(page.cpjLimitIns == null){
//				List<Object> olist = new ArrayList<Object>();
//				olist.add("対応客数限度(入力用)");
//				throw new SRuntimeException("Eapp1223", olist.toArray());
//			}
//			if(GrDate.checkTime(page.analyzeSta, page.analyzeEnd)){
//				throw new SRuntimeException("Eapp1226");
//			}
//		}else{
//			CustomerPerJobDto cpjDto = page.cpjPerJobItems.get(page.cpjPerJobIndex);
//			if(cpjDto.getCpjDispOrder() == null){
//				List<Object> olist = new ArrayList<Object>();
//				olist.add("表示順序(変更用)");
//				throw new SRuntimeException("Eapp1223", olist.toArray());
//			}
//			if(cpjDto.getCpjJobName() == null){
//				List<Object> olist = new ArrayList<Object>();
//				olist.add("必要職種名(変更用)");
//				throw new SRuntimeException("Eapp1223", olist.toArray());
//			}
//			if(cpjDto.getCpjLimit() == null){
//				List<Object> olist = new ArrayList<Object>();
//				olist.add("対応客数限度(変更用)");
//				throw new SRuntimeException("Eapp1223", olist.toArray());
//			}
//		}
//	}

	
	/**
	 * 2つの時間の差を求めます。
	 * java.sql.Time 型の時間 time1 - time2 が何時間かを返します。
	 * 
	 * 計算方法は以下となります。
	 * 1.最初に2つの時間を long 値に変換します。
	 * 　※この long 値は 1970 年 1 月 1 日 00:00:00 GMT からの
	 * 　経過ミリ秒数となります。
	 * 2.次にその差を求めます。
	 * 3.上記の計算で出た数量を 1 時間で割ることで
	 * 　時間の差を求めることができます。
	 * 　※２４時間 は、3,600,000 ミリ秒です。
	 * 
	 * @param date1
	 * @param date2 
	 * @return    2つの時間の差
	 */
	public int differenceTimes(Timestamp time1,Timestamp time2) {
		
		if( null == time1 || null == time2 ) return 0;
	    long datetime1 = time1.getTime();
	    long datetime2 = time2.getTime();
	    long one_date_time = 1000 * 60 * 60;
	    long diffDays = (datetime1 - datetime2) / one_date_time;
	    return (int)diffDays; 
	}

	/**
	 * 2つの日付の差を求めます。
	 * java.util.Date 型の日付 date1 - date2 が何日かを返します。
	 * 
	 * 計算方法は以下となります。
	 * 1.最初に2つの日付を long 値に変換します。
	 * 　※この long 値は 1970 年 1 月 1 日 00:00:00 GMT からの
	 * 　経過ミリ秒数となります。
	 * 2.次にその差を求めます。
	 * 3.上記の計算で出た数量を 1 日の時間で割ることで
	 * 　日付の差を求めることができます。
	 * 　※1 日 ( 24 時間) は、86,400,000 ミリ秒です。
	 * 
	 * @param date1
	 * @param date2 
	 * @return    2つの日付の差
	 */
	public int differenceTimestamp(Timestamp date1,Timestamp date2) {
		
		if( null == date1 || null == date2 ) return 0;
	    long datetime1 = date1.getTime();
	    long datetime2 = date2.getTime();
	    long one_date_time = 1000 * 60 * 60 * 24;
	    long diffDays = (datetime1 - datetime2) / one_date_time;
	    return (int)diffDays; 
	}

	public SalesCustomerDto getMaxDto() {
		return maxDto;
	}
	
}
