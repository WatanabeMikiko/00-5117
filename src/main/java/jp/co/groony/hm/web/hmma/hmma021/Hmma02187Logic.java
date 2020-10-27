/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsSectionDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrNumeric;
import au.com.bytecode.opencsv.CSVWriter;



/**
 * スタッフ別入金ランキング ロジック
 * ビューティサポートのみで使用
 *
 * @author ikemoto
 *
 */
public class Hmma02187Logic extends Hmma021Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

//	/**
//	 * 店舗グループDAO
//	 */
//	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 商品部門DAO
	 */
	public GoodsSectionDao goodsSectionDao;

	/**
	 * スタッフランキングDAO
	 */
	public StaffMoneyReceivedRankingDao staffMoneyReceivedRankingDao;

	/**
	 * 店舗グループテキスト共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;

	/**
	 * 施術欄に表示する部門
	 */
	private List<GoodsSectionDto> goodsSectionUsedCourseTicketsDtoList = null;

	/**
	 * 人数欄に表示する商品グループ
	 */
	private List<GoodsGroupDto> goodsGroupHeadCountDtoList = null;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * スタッフランキングの取得
	 *
	 * @param companyCd
	 * @param year
	 * @param month
	 * @return
	 */
	public List<StaffMoneyReceivedRankingDto> selectRanking(Integer companyCd, Integer year, Integer month, Integer tenpoGroupNo) throws ParseException {

		//集計月作成
		Timestamp startDate = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));
		Calendar cal = Calendar.getInstance();
	    cal.set(year,month-1,1);
		int last;
		if(this.isThisMonth(year,month)){
			last = Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"));//昨日
		}else{
			last = cal.getActualMaximum(Calendar.DATE);//月末
		}
	    cal.set(year,month-1,last);
	    Timestamp endDate = new Timestamp(cal.getTimeInMillis());

	    startDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(startDate), "HOUR");
	    endDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(endDate), "HOUR");

	    String startDateStr = GrDate.timestampToStr(startDate, "yyyyMMdd");
	    String endDateStr = GrDate.timestampToStr(endDate, "yyyyMMdd");

		//入金、解約金の対象日。この日より前に売り上げた「掛け支払い」、「解約」は無効
		String minContractDate = this.hmCommonLogic.getStrParam(companyCd, null, "hmma02187.min.contract.date");
		if (minContractDate == null) {
			//未設定なら無効にするため 1900/01/01
			minContractDate = "19000101";
		}

		// 中間テーブルの生成
		this.staffMoneyReceivedRankingDao.createSalThisMonthTemp(companyCd, startDate, endDate);
		this.staffMoneyReceivedRankingDao.createSalThisMonthTempPkey();
		this.staffMoneyReceivedRankingDao.createSadThisMonthTemp(companyCd, startDate, endDate);
		this.staffMoneyReceivedRankingDao.createSadThisMonthTempPkey();

		//スタッフごと入金
	    List<StaffMoneyReceivedRankingDto> rankingList = this.staffMoneyReceivedRankingDao.selectRanking(companyCd, startDateStr, endDateStr, minContractDate);

	    //コースチケット部門ごとの施術時間、金額、人数
	    List<StaffMoneySectionUsedCourseTicketsDto> sectionList = this.staffMoneyReceivedRankingDao.selectSectionUsedCourseTickets(companyCd, startDateStr, endDateStr);
	    //部門名の保持
    	this.goodsSectionUsedCourseTicketsDtoList = new ArrayList<GoodsSectionDto>();
    	GoodsSectionDto eGoodsSectionDto = null;
	    if (sectionList != null) {
	    	for (StaffMoneySectionUsedCourseTicketsDto staffMoneySectionUsedCourseTicketsDto : sectionList) {
	    		boolean existsFlg = false;
	    		for (GoodsSectionDto goodsSectionDto : this.goodsSectionUsedCourseTicketsDtoList) {
	    			if (goodsSectionDto.getSectionCd().equals(staffMoneySectionUsedCourseTicketsDto.getSectionCd())) {
	    				existsFlg = true;
	    				break;
	    			}
				}
	    		if (!existsFlg) {
    	    		eGoodsSectionDto = new GoodsSectionDto();
                	//部門コード
                	eGoodsSectionDto.setSectionCd(staffMoneySectionUsedCourseTicketsDto.getSectionCd());
                	//部門名
                	eGoodsSectionDto.setSectionName(staffMoneySectionUsedCourseTicketsDto.getSectionName());
                	//並び順
                	eGoodsSectionDto.setDspOrder(staffMoneySectionUsedCourseTicketsDto.getDspOrder());
    	    		this.goodsSectionUsedCourseTicketsDtoList.add(eGoodsSectionDto);
	    		}
			}
	    }
		Collections.sort(this.goodsSectionUsedCourseTicketsDtoList, new Comparator<GoodsSectionDto>() {
            public int compare(GoodsSectionDto arg0, GoodsSectionDto arg1) {
            	return arg0.getDspOrder().compareTo(arg1.getDspOrder());
            }
		});

	    //商品グループごと人数
	    List<StaffMoneyGoodsGroupHeadCountDto> goodsGroupList = this.staffMoneyReceivedRankingDao.selectGoodsGroupHeadCount(companyCd, startDateStr, endDateStr);
	    //商品グループ名の保持
	    this.goodsGroupHeadCountDtoList = new ArrayList<GoodsGroupDto>();
    	GoodsGroupDto eGoodsGroupDto = null;
	    if (goodsGroupList != null) {
	    	for (StaffMoneyGoodsGroupHeadCountDto staffMoneyGoodsGroupHeadCountDto : goodsGroupList) {
	    		boolean existsFlg = false;
	    		for (GoodsGroupDto goodsGroupDto : this.goodsGroupHeadCountDtoList) {
	    			if (goodsGroupDto.getGoodsGroup().equals(staffMoneyGoodsGroupHeadCountDto.getGoodsGroup())) {
	    				existsFlg = true;
	    				break;
	    			}
				}
	    		if (!existsFlg) {
    	    		eGoodsGroupDto = new GoodsGroupDto();
                	//商品グループ
                	eGoodsGroupDto.setGoodsGroup(staffMoneyGoodsGroupHeadCountDto.getGoodsGroup());
                	//商品グループ名
                	eGoodsGroupDto.setGoodsGroupName(staffMoneyGoodsGroupHeadCountDto.getGoodsGroupName());
                	//並び順
                	eGoodsGroupDto.setDspOrder(staffMoneyGoodsGroupHeadCountDto.getDspOrder());
    	    		this.goodsGroupHeadCountDtoList.add(eGoodsGroupDto);
	    		}
			}
	    }
		Collections.sort(this.goodsGroupHeadCountDtoList, new Comparator<GoodsGroupDto>() {
            public int compare(GoodsGroupDto arg0, GoodsGroupDto arg1) {
            	return arg0.getDspOrder().compareTo(arg1.getDspOrder());
            }
		});

		//スタッフごとループ
	    Iterator<StaffMoneyReceivedRankingDto> itr = rankingList.iterator();
	    StaffMoneyReceivedRankingDto staffMoneyReceivedRankingDto = null;
        while(itr.hasNext()){
            staffMoneyReceivedRankingDto = (StaffMoneyReceivedRankingDto)itr.next();

            //条件の店舗以外
            if (tenpoGroupNo != null && !tenpoGroupNo.equals(staffMoneyReceivedRankingDto.getTenpoGroupNo())) {
            	itr.remove();
            	continue;
            }

            //商品別契約高
	    	staffMoneyReceivedRankingDto.setSellGroupSalesItems(this.staffMoneyReceivedRankingDao.selectSellGroupSales(
	    			staffMoneyReceivedRankingDto.getCompanyCd(), startDateStr, endDateStr, staffMoneyReceivedRankingDto.getHaUserId()));

	    	//施術
            //施術合計 時間
            Integer sectionWorkingMinsSumally = 0;
            //施術合計 金額
            Integer sectionSaleProceedsSumally = 0;
            //施術合計 人数
            Float sectionHeadCountSumally = 0f;
            //施術時間、金額、人数
            List<StaffMoneySectionUsedCourseTicketsDto> sectionUsedCourseTicketsItems = new ArrayList<StaffMoneySectionUsedCourseTicketsDto>();
            StaffMoneySectionUsedCourseTicketsDto smsUsedCTDto = null;
            for (GoodsSectionDto goodsSectionDto : this.goodsSectionUsedCourseTicketsDtoList) {
                //部門ごと
            	smsUsedCTDto = new StaffMoneySectionUsedCourseTicketsDto();
            	smsUsedCTDto.setSectionCd(goodsSectionDto.getSectionCd());
                smsUsedCTDto.setWorkingMins(0);
                smsUsedCTDto.setSaleProceeds(0);
                smsUsedCTDto.setHeadCount(0f);
                sectionUsedCourseTicketsItems.add(smsUsedCTDto);
            }
	    	if (sectionList != null) {
	    		boolean findFlg = false;
	    		for (StaffMoneySectionUsedCourseTicketsDto staffMoneySectionUsedCourseTicketsDto : sectionList) {
	    			if (staffMoneyReceivedRankingDto.getHaUserId().equals(staffMoneySectionUsedCourseTicketsDto.getHaUserId())) {
	    				findFlg = true;

                        //施術合計 時間
                        sectionWorkingMinsSumally += staffMoneySectionUsedCourseTicketsDto.getWorkingMins();
                        //施術合計 金額
                        sectionSaleProceedsSumally += staffMoneySectionUsedCourseTicketsDto.getSaleProceeds();
                        //施術合計 人数
                        sectionHeadCountSumally += staffMoneySectionUsedCourseTicketsDto.getHeadCount();
                        //部門ごと施術
                        for (StaffMoneySectionUsedCourseTicketsDto sectionDto : sectionUsedCourseTicketsItems) {
                        	if (sectionDto.getSectionCd().equals(staffMoneySectionUsedCourseTicketsDto.getSectionCd())) {
                            	//施術時間（分）
                                sectionDto.setWorkingMins(staffMoneySectionUsedCourseTicketsDto.getWorkingMins());
                            	//施術金額
                                sectionDto.setSaleProceeds(staffMoneySectionUsedCourseTicketsDto.getSaleProceeds());
                            	//施術人数
                                sectionDto.setHeadCount(staffMoneySectionUsedCourseTicketsDto.getHeadCount());
                        	}
                        }
	    			} else if (findFlg) {
	    				break;
	    			}
	    		}
	    	}
            //施術合計 時間
            staffMoneyReceivedRankingDto.setSectionWorkingMinsSumally(sectionWorkingMinsSumally);
            //施術合計 金額
            staffMoneyReceivedRankingDto.setSectionSaleProceedsSumally(sectionSaleProceedsSumally);
            //施術合計 人数
            staffMoneyReceivedRankingDto.setSectionHeadCountSumally(sectionHeadCountSumally);
            //部門ごと施術
            staffMoneyReceivedRankingDto.setSectionUsedCourseTicketsItems(sectionUsedCourseTicketsItems);

            //商品ごと人数
            List<StaffMoneyGoodsGroupHeadCountDto> goodsGroupHeadCountItems = new ArrayList<StaffMoneyGoodsGroupHeadCountDto>();
            StaffMoneyGoodsGroupHeadCountDto smsGoodsGHCDto = null;
            for (GoodsGroupDto goodsGroupDto : this.goodsGroupHeadCountDtoList) {
                //商品グループごと
            	smsGoodsGHCDto = new StaffMoneyGoodsGroupHeadCountDto();
            	smsGoodsGHCDto.setGoodsGroup(goodsGroupDto.getGoodsGroup());
                smsGoodsGHCDto.setHeadCount(0f);
                goodsGroupHeadCountItems.add(smsGoodsGHCDto);
            }
	    	if (goodsGroupList != null) {
	    		boolean findFlg = false;
	    		for (StaffMoneyGoodsGroupHeadCountDto staffMoneyGoodsGroupHeadCountDto : goodsGroupList) {
	    			if (staffMoneyReceivedRankingDto.getHaUserId().equals(staffMoneyGoodsGroupHeadCountDto.getHaUserId())) {
	    				findFlg = true;

                        for (StaffMoneyGoodsGroupHeadCountDto goodsGroupDto : goodsGroupHeadCountItems) {
                        	if (goodsGroupDto.getGoodsGroup().equals(staffMoneyGoodsGroupHeadCountDto.getGoodsGroup())) {
                            	//人数
                                goodsGroupDto.setHeadCount(staffMoneyGoodsGroupHeadCountDto.getHeadCount());
                        	}
                        }
	    			} else if (findFlg) {
	    				break;
	    			}
	    		}
	    	}
	    	staffMoneyReceivedRankingDto.setGoodsGroupHeadCountItems(goodsGroupHeadCountItems);
        }

		// 中間テーブルの破棄
		this.staffMoneyReceivedRankingDao.deleteSalThisMonthTemp();
		this.staffMoneyReceivedRankingDao.deleteSadThisMonthTemp();

	    return rankingList;

	}

	/**
	 * エクスポートするデータのCSVファイルを作成
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param salesTechSellItems エクスポートするデータ
	 * @throws IOException
	 */
	public void createExportFile(String tmpFolder, final Hmma02187Page page ) throws IOException {

		// エクスポートファイルパスの作成
		//ファイル削除(exportdataを利用する)
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		String dir = getExportResultDirectoryPath( companyCd ) + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////

		List<String> ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add( "店舗" );
		ttmpLine.add( "名前" );
		ttmpLine.add( "入金" );
		ttmpLine.add( "入金順位" );
		ttmpLine.add( "当月入金" );
		ttmpLine.add( "当月入金率" );
		ttmpLine.add( "当月契約" );
		ttmpLine.add( "当月施術" );

		//商品別契約高
		if (page.isExsistsGoodsSection()) {
			for (GoodsSectionDto goodsSectionDto : page.goodsSectionItems) {
				ttmpLine.add( "契約高（" + goodsSectionDto.getSectionName() + "）" );
			}
		}

		//施術
		if (page.isExsistsSectionUsedCourseTickets()) {
    		ttmpLine.add( "施術合計時間" );
    		ttmpLine.add( "施術合計金額" );
    		ttmpLine.add( "施術合計人数" );

    		for (GoodsSectionDto goodsSectionDto : page.titleSectionUsedCourseTicketsDtoItems) {
        		ttmpLine.add( "施術時間（" + goodsSectionDto.getSectionName() + "）" );
    		}
    		for (GoodsSectionDto goodsSectionDto : page.titleSectionUsedCourseTicketsDtoItems) {
        		ttmpLine.add( "施術金額（" + goodsSectionDto.getSectionName() + "）" );
    		}
    		for (GoodsSectionDto goodsSectionDto : page.titleSectionUsedCourseTicketsDtoItems) {
        		ttmpLine.add( "施術人数（" + goodsSectionDto.getSectionName() + "）" );
    		}
		}

		//商品グループ人数
		if (page.isExsistsGoodsGroupHeadCount()) {
			for (GoodsGroupDto goodsGroupDto : page.titleGoodsGroupHeadCountItems) {
				ttmpLine.add( "商品グループ人数（" + goodsGroupDto.getGoodsGroupName() + "）" );
			}
		}

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( StaffMoneyReceivedRankingDto staffMoneyReceivedRankingDto : page.srthItems ) {

			// CSVに出力する1行を作成（順番は画面表示に準拠する）
			tmpLine = new ArrayList<String>();	//1行

			//店舗
			tmpLine.add(staffMoneyReceivedRankingDto.getTenpoGroupName());
			//名前
			tmpLine.add(staffMoneyReceivedRankingDto.getHaUserName());
			//入金
			tmpLine.add(GrNumeric.n2z(staffMoneyReceivedRankingDto.getTotalSaleProceedsReceiveSummary()).toString());
			//入金順位
			tmpLine.add(GrNumeric.n2z(staffMoneyReceivedRankingDto.getSaleProceedsRanking()).toString());
			//当月入金
			tmpLine.add(GrNumeric.n2z(staffMoneyReceivedRankingDto.getTotalSaleProceedsReceive()).toString());
			//当月入金率
			tmpLine.add(GrNumeric.n2z(staffMoneyReceivedRankingDto.getSaleProceedsRatio()).toString());
			//当月契約
			tmpLine.add(GrNumeric.n2z(staffMoneyReceivedRankingDto.getTotalSaleProceeds()).toString());
			//当月施術
			tmpLine.add(GrNumeric.n2z(staffMoneyReceivedRankingDto.getUsedCourseTicketsSales()).toString());
			//商品別契約高
			if (staffMoneyReceivedRankingDto.getSellGroupSalesItems() != null && staffMoneyReceivedRankingDto.getSellGroupSalesItems().size() > 0) {
    			for (Integer sellGroupSales : staffMoneyReceivedRankingDto.getSellGroupSalesItems()) {
    				tmpLine.add(GrNumeric.n2z(sellGroupSales).toString());
    			}
			}
			//施術
			if (staffMoneyReceivedRankingDto.getSectionUsedCourseTicketsItems() != null && staffMoneyReceivedRankingDto.getSectionUsedCourseTicketsItems().size() > 0) {
				//施術合計時間
				tmpLine.add(GrNumeric.n2z(staffMoneyReceivedRankingDto.getSectionWorkingMinsSumally()).toString());
				//施術合計金額
				tmpLine.add(GrNumeric.n2z(staffMoneyReceivedRankingDto.getSectionSaleProceedsSumally()).toString());
				//施術合計人数
				BigDecimal sectionHeadCountSumally = new BigDecimal(GrNumeric.n2zf(staffMoneyReceivedRankingDto.getSectionHeadCountSumally()));
				sectionHeadCountSumally = sectionHeadCountSumally.setScale(1, BigDecimal.ROUND_HALF_UP);
				tmpLine.add(sectionHeadCountSumally.toString());

				//施術時間
				for (StaffMoneySectionUsedCourseTicketsDto staffMoneySectionUsedCourseTicketsDto : staffMoneyReceivedRankingDto.getSectionUsedCourseTicketsItems()) {
					tmpLine.add(GrNumeric.n2z(staffMoneySectionUsedCourseTicketsDto.getWorkingMins()).toString());
				}
				//施術金額
				for (StaffMoneySectionUsedCourseTicketsDto staffMoneySectionUsedCourseTicketsDto : staffMoneyReceivedRankingDto.getSectionUsedCourseTicketsItems()) {
					tmpLine.add(GrNumeric.n2z(staffMoneySectionUsedCourseTicketsDto.getSaleProceeds()).toString());
				}
				//施術人数
				for (StaffMoneySectionUsedCourseTicketsDto staffMoneySectionUsedCourseTicketsDto : staffMoneyReceivedRankingDto.getSectionUsedCourseTicketsItems()) {
					BigDecimal val = new BigDecimal(GrNumeric.n2zf(staffMoneySectionUsedCourseTicketsDto.getHeadCount()));
					val = val.setScale(1, BigDecimal.ROUND_HALF_UP);
					tmpLine.add(val.toString());
				}
			}

			//商品グループ人数
			if (staffMoneyReceivedRankingDto.getGoodsGroupHeadCountItems() != null && staffMoneyReceivedRankingDto.getGoodsGroupHeadCountItems().size() > 0) {
				for (StaffMoneyGoodsGroupHeadCountDto staffMoneyGoodsGroupHeadCountDto : staffMoneyReceivedRankingDto.getGoodsGroupHeadCountItems()) {
					BigDecimal val = new  BigDecimal(GrNumeric.n2zf(staffMoneyGoodsGroupHeadCountDto.getHeadCount()));
					val = val.setScale(1, BigDecimal.ROUND_HALF_UP);
					tmpLine.add(val.toString());
				}
			}

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

	/**
	 * 商品情報エクスポート処理結果ディレクトリーパスの取得
	 * @throws IOException
	 */
	public String getExportResultDirectoryPath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.GOODS_FOLDER_NAME + File.separator +
			HmConst.TICHKETS_FOLDER_NAME + File.separator +
			HmConst.TICHKETS_EXPORT_FOLDER_NAME;

		return ret;
	}


	/**
	 * 部門リストの取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<GoodsSectionDto> selectGoodsSectionList(Integer companyCd) {
		return goodsSectionDao.selectListByExistGoodsGroup(companyCd);
	}

	/**
	 * 店舗リストの取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> selectTenpoGroupList(Integer companyCd, String haUserId) {

		return tenpoGroupLogic.getTenpoGroupLis(companyCd, haUserId, true, true, true);

	}

	/**
	 * @return goodsSectionUsedCourseTicketsDtoList
	 */
	public List<GoodsSectionDto> getGoodsSectionUsedCourseTicketsDtoList() {
		return goodsSectionUsedCourseTicketsDtoList;
	}

	/**
	 * @return goodsGroupHeadCountDtoList
	 */
	public List<GoodsGroupDto> getGoodsGroupHeadCountDtoList() {
		return goodsGroupHeadCountDtoList;
	}



}
