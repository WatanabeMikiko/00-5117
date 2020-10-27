package jp.co.groony.hm.batch.statical.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.ConsumptionTaxRateDao;
import jp.co.groony.hm.dao.EcSalesTemporaryDao;
import jp.co.groony.hm.dao.EcSalesTemporaryDetailDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesDetailsDao;
import jp.co.groony.hm.dao.SalesDetailsTaxDao;
import jp.co.groony.hm.dao.SalesStaffDao;
import jp.co.groony.hm.dao.SalesStaffTaxDao;
import jp.co.groony.hm.dao.SalesTaxCreateParamDao;
import jp.co.groony.hm.dao.SalesTaxDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.EcSalesTemporaryDetailDto;
import jp.co.groony.hm.dto.EcSalesTemporaryDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesDetailsTaxDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.SalesStaffDto;
import jp.co.groony.hm.dto.SalesStaffTaxDto;
import jp.co.groony.hm.dto.SalesTaxCreateParamDto;
import jp.co.groony.hm.dto.SalesTaxDto;
import jp.co.groony.util.GrDate;

import org.apache.log4j.Logger;

/**
 * 売上消費税移行バッチ
 *
 * @author t.obara
 *
 */
public abstract class Hmma02101STask extends HmSTask {

    private static Logger clog = Logger.getLogger(Hmma02101STask.class);

    /**
     * 会社Dao
     */
    public CompanyDao companyDao;

    /**
	 * 売上DAO
	 */
	public SalesDao salesDao;

	/**
	 * 売上消費税DAO
	 */
	public SalesTaxDao salesTaxDao;

	/**
	 * 売上明細DAO
	 */
	public SalesDetailsDao salesDetailsDao;

	/**
	 * 売上明細消費税DAO
	 */
	public SalesDetailsTaxDao salesDetailsTaxDao;

	/**
	 * 消費税DAO
	 */
	public ConsumptionTaxRateDao consumptionTaxRateDao;

    /**
	 * 仮売上DAO
	 */
	public EcSalesTemporaryDao ecSalesTemporaryDao;

    /**
	 * 仮売上明細DAO
	 */
	public EcSalesTemporaryDetailDao ecSalesTemporaryDetailDao;

    /**
	 * スタッフ売上DAO
	 */
	public SalesStaffDao salesStaffDao;

    /**
	 * スタッフ売上消費税DAO
	 */
	public SalesStaffTaxDao salesStaffTaxDao;

    /**
	 * 売上消費税移行バッチパラメータDAO
	 */
	public SalesTaxCreateParamDao salesTaxCreateParamDao;

    /**
     * バッチ処理の実行
     * @throws Exception
     */
    public void executeTask() {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {
			Date startOpenDate = null;
			Date endOpenDate = null;
			boolean createSalesTax = true;
			boolean createSalesDetailTax = true;
			boolean createEcSalesTax = true;
			boolean createStaffSalesTax = true;
			
			List<SalesTaxCreateParamDto> stcpList = this.salesTaxCreateParamDao.selectAll();
			if(stcpList == null) {
				stcpList = new ArrayList<SalesTaxCreateParamDto>();
			}
			if(stcpList.size() == 1 && stcpList.get(0).getCompanyCd() == null) {
				startOpenDate = stcpList.get(0).getStartOpenDate();
				endOpenDate = stcpList.get(0).getEndOpenDate();
				createSalesTax = stcpList.get(0).isCreateSalesTax();
				createSalesDetailTax = stcpList.get(0).isCreateSalesDetailTax();
				createEcSalesTax = stcpList.get(0).isCreateEcSalesTax();
				createStaffSalesTax = stcpList.get(0).isCreateStaffSalesTax();
				stcpList.clear();
			}
			if(stcpList.size() == 0) {
				SalesTaxCreateParamDto stcpDto = null;
				int idx = 0;
				// 会社を取得する
				List<CompanyDto> cList = companyDao.selectAll();
				for(CompanyDto cDto : cList) {
					stcpDto = new SalesTaxCreateParamDto();
					//パラメータNO(主キー)
					stcpDto.setParamNo(idx);
					//会社コード(NULL:会社指定無し)
					stcpDto.setCompanyCd(cDto.getCompanyCd());
					//店舗コード(NULL:店舗指定無し)
					stcpDto.setOfficeCd(null);
					//開始営業日(NULL:指定無し)
					stcpDto.setStartOpenDate(startOpenDate);
					//終了営業日(NULL:指定無し)
					stcpDto.setEndOpenDate(endOpenDate);
					//売上消費税額登録(true:登録する false:登録しない)
					stcpDto.setCreateSalesTax(createSalesTax);
					//売上明細消費税額登録(true:登録する false:登録しない)
					stcpDto.setCreateSalesDetailTax(createSalesDetailTax);
					//ECサイト仮売上消費税額登録(true:登録する false:登録しない)
					stcpDto.setCreateEcSalesTax(createEcSalesTax);
					//スタッフ売上消費税額登録(true:登録する false:登録しない)
					stcpDto.setCreateStaffSalesTax(createStaffSalesTax);
					stcpList.add(stcpDto);
				}
			}

			for(SalesTaxCreateParamDto stcpDto : stcpList) {
				if (stcpDto.getCompanyCd() == null) {
					continue;
				}

				// 売上消費税額登録
				if (stcpDto.isCreateSalesTax()) {
					this.createSalesTax(stcpDto);
				}

				// 売上明細消費税額登録
				if (stcpDto.isCreateSalesDetailTax()) {
					this.createSalesDetailTax(stcpDto);
				}

				// ECサイト仮売上消費税額登録
				if (stcpDto.isCreateEcSalesTax()) {
					this.createEcSalesTax(stcpDto);
				}

				// スタッフ売上消費税額登録
				if (stcpDto.isCreateStaffSalesTax()) {
					this.createStaffSalesTax(stcpDto);
				}
			}

		} catch (Exception e) {
			this.exceptionPrint(e);
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }

    public void createSalesTax(SalesTaxCreateParamDto stcpDto) throws Exception {
		clog.info("■■■■■売上消費税登録START■■■■■");

    	List<SalesDto> lstSalesDto = 
    			this.salesDao.selectListNotExistSalesTax(
    					stcpDto.getCompanyCd(), stcpDto.getOfficeCd(), stcpDto.getStartOpenDate(), stcpDto.getEndOpenDate(), isDbVerUnder9());

    	// 取得件数分繰り返す
    	for(SalesDto sales : lstSalesDto) {

    		SalesTaxDto dtoSalesTax = new SalesTaxDto();
    		dtoSalesTax.copyKey(sales);
    		// 金額が一致しない売上消費税がある場合は、削除
    		if(null != this.salesTaxDao.selectById(
    				sales.getCompanyCd(), sales.getOfficeCd(), sales.getSalTermId(), sales.getSalesNo())) {
    			this.salesTaxDao.delete(dtoSalesTax);
    		}

    		// 消費税初期化
    		dtoSalesTax.setCashConsumptionTax(0);
			dtoSalesTax.setCreditConsumptionTax(0);
			dtoSalesTax.setTicketConsumptionTax(0);
			dtoSalesTax.setReceivableConsumptionTax(0);

    		// 売上の消費税
    		BigDecimal bdSalesTax = new BigDecimal(sales.getSalConsumptionTax());
    		// 売上金額が0でない場合
    		if(!sales.getSalSaleProceeds().equals(0)) {
    			int henpin_flg = 1;
    			// 返品か確認する
    			if(sales.getSalSaleProceeds() < 0) henpin_flg = -1;

    			// 売上金額
    			BigDecimal bdProceeds = new BigDecimal(sales.getSalSaleProceeds());
    			// 売上金額[現金]
    			BigDecimal bdProceedsCash = new BigDecimal(sales.getSalSaleProceedsCash());
    			// 売上金額[クレジット]
    			BigDecimal bdProceedsCredit = new BigDecimal(sales.getSalSaleProceedsCredit());
    			// 売上金額[商品券]
    			BigDecimal bdProceedsTicket = new BigDecimal(sales.getSalSaleProceedsTicket());
    			// 売上金額[売掛金]
    			BigDecimal bdProceedsReceivable = new BigDecimal(sales.getSalSaleProceedsReceivable());
	    		// 現金売上の割合
	    		BigDecimal divideCash = bdProceedsCash.divide(bdProceeds, 5, BigDecimal.ROUND_HALF_UP);
	    		// クレジット売上の割合
	    		BigDecimal divideCredit = bdProceedsCredit.divide(bdProceeds, 5, BigDecimal.ROUND_HALF_UP);
	    		// 商品券売上の割合
	    		BigDecimal divideTicket = bdProceedsTicket.divide(bdProceeds, 5, BigDecimal.ROUND_HALF_UP);
	    		// 売掛金売上の割合
	    		BigDecimal divideReceivable = bdProceedsReceivable.divide(bdProceeds, 5, BigDecimal.ROUND_HALF_UP);

	    		BigDecimal compareZero = new BigDecimal("0.00000");
	    		// 消費税[現金]
	    		BigDecimal taxCash = BigDecimal.ZERO;
	    		if(!divideCash.equals(compareZero)) {
	    			taxCash = bdSalesTax.multiply(divideCash);
	    			taxCash.setScale(0, BigDecimal.ROUND_DOWN);
	    		}
	    		// 消費税[クレジット]
	    		BigDecimal taxCredit = BigDecimal.ZERO;
	    		if(!divideCredit.equals(compareZero)) {
	    			taxCredit = bdSalesTax.multiply(divideCredit);
	    			taxCredit.setScale(0, BigDecimal.ROUND_DOWN);
	    		}
	    		// 消費税[商品券]
	    		BigDecimal taxTicket = BigDecimal.ZERO;
	    		if(!divideTicket.equals(compareZero)) {
	    			taxTicket = bdSalesTax.multiply(divideTicket);
	    			taxTicket.setScale(0, BigDecimal.ROUND_DOWN);
	    		}
	    		// 消費税[売掛金]
	    		BigDecimal taxReceivable = BigDecimal.ZERO;
	    		if(!divideReceivable.equals(compareZero)) {
	    			taxReceivable = bdSalesTax.multiply(divideReceivable);
	    			taxReceivable.setScale(0, BigDecimal.ROUND_DOWN);
	    		}

	    		// 足した分の差分を求める
	    		Integer sumTax = taxCash.intValue() + taxCredit.intValue() + taxTicket.intValue() + taxReceivable.intValue();
	    		int diff = sales.getSalConsumptionTax() - sumTax;
	    		diff = diff * henpin_flg;

	    		// 売上の割合取れない場合は0登録（データ不正）
	    		if(divideCash.equals(compareZero)
	    				&& divideCredit.equals(compareZero)
	    				&& divideTicket.equals(compareZero)
	    				&& divideReceivable.equals(compareZero)) {
	    			diff = 0;
	    		}

	    		// 按分する
	    		int divideType = 0;
	    		while(diff > 0) {
	    			if(divideType >= 4) divideType = 0;
	    			divideType++;
	    			// 現金
	    			if(divideType == 1 && !divideCash.equals(compareZero)) {
	    				taxCash = taxCash.add(new BigDecimal(1 * henpin_flg));
	    				diff--;
	    				continue;
	    			}
	    			// クレジット
	    			if(divideType == 2 && !divideCredit.equals(compareZero)) {
	    				taxCredit = taxCredit.add(new BigDecimal(1 * henpin_flg));
	    				diff--;
	    				continue;
	    			}
	    			// 商品券
	    			if(divideType == 3 && !divideTicket.equals(compareZero)) {
	    				taxTicket = taxTicket.add(new BigDecimal(1 * henpin_flg));
	    				diff--;
	    				continue;
	    			}
	    			// 売掛金
	    			if(divideType == 4 && !divideReceivable.equals(compareZero)) {
	    				taxReceivable = taxReceivable.add(new BigDecimal(1 * henpin_flg));
	    				diff--;
	    				continue;
	    			}
	    		}

	    		dtoSalesTax.setCashConsumptionTax(taxCash.intValue());
				dtoSalesTax.setCreditConsumptionTax(taxCredit.intValue());
				dtoSalesTax.setTicketConsumptionTax(taxTicket.intValue());
				dtoSalesTax.setReceivableConsumptionTax(taxReceivable.intValue());
    		}

    		dtoSalesTax.setRegUser(HmConst.BATCH_SYSTEM_USERID);
    		dtoSalesTax.setRegDate(new Timestamp(System.currentTimeMillis()));
    		dtoSalesTax.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
    		dtoSalesTax.setTimestamp(new Timestamp(System.currentTimeMillis()));

    		// 挿入
    		this.salesTaxDao.insert(dtoSalesTax);
    	}

    	clog.info("■■■■■売上消費税登録END■■■■■");
    }

	public void createSalesDetailTax(SalesTaxCreateParamDto stcpDto) throws Exception {

		clog.info("■■■■■売上明細消費税登録START■■■■■");

		List<SalesDto> salesDtoList = 
				this.salesDao.selectListForSalesTaxMigration(
						stcpDto.getCompanyCd(), stcpDto.getOfficeCd(), stcpDto.getStartOpenDate(), stcpDto.getEndOpenDate(), isDbVerUnder9());

		// 取得件数分処理する
		for (SalesDto sales : salesDtoList) {

			// 売上日付から消費税率を取得
			int taxRate = 0;
			Timestamp tsDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(sales.getSalSalesDate()), "HOUR");
			Float consumptionTaxRate = consumptionTaxRateDao.selectCtrRateByCompanyCdDate(sales.getCompanyCd(), tsDate);
			if(null != consumptionTaxRate) {
				taxRate = consumptionTaxRate.intValue();
			}

			// 同一レシート番号のレコードを売上明細消費税から削除
			this.salesDetailsTaxDao.deleteBySalesNo(sales.getCompanyCd(), sales.getOfficeCd(), sales.getSalTermId(), sales.getSalesNo());

			// 対象のレシート番号のレコードを売上明細から取得
			List<SalesDetailsDto> salesDetailsDtoList =
					this.salesDetailsDao.selectBySalesNoSortSalesDetailsNo(sales.getCompanyCd(), sales.getOfficeCd(), sales.getSalTermId(), sales.getSalesNo());

			// レシート単位の消費税額
			BigDecimal salesTotalTax = new BigDecimal(0);

			// 商品ごとの消費税額
			BigDecimal salesDetailTotalTax = new BigDecimal(0);

			// 商品ごとの消費税額リスト（按分用）
			List<BigDecimal> salesDetailTotalTaxList = new ArrayList<BigDecimal>();

			// レシート単位の消費税額と商品ごとの消費税額を算出
			for (SalesDetailsDto salesDetaisList : salesDetailsDtoList) {
				// レシート単位の消費税額計算用に集計
				salesTotalTax = salesTotalTax.add(new BigDecimal(salesDetaisList.getSadSaleProceeds()));

				// 商品ごとの消費税額算出
				BigDecimal detailTax = new BigDecimal(salesDetaisList.getSadSaleProceeds() * taxRate);

				// 税率が0でない場合のみ計算
				if (taxRate != 0) {
					detailTax = detailTax.divide(new BigDecimal(100+taxRate), 0, BigDecimal.ROUND_DOWN);
				}

				salesDetailTotalTaxList.add(detailTax);
				salesDetailTotalTax = salesDetailTotalTax.add(detailTax);
			}
			// レシート単位の消費税額算出
			salesTotalTax = salesTotalTax.multiply(new BigDecimal(taxRate));

			// 税率が0でない場合のみ計算
			if (taxRate != 0) {
				salesTotalTax = salesTotalTax.divide(new BigDecimal(100 + taxRate), 0, BigDecimal.ROUND_DOWN);
			}

			// レシート全体と商品毎の集計との差分を算出
			int diff = salesTotalTax.subtract(salesDetailTotalTax).intValue();

			// 消費税の按分
			while(diff > 0) {
				for (int i = 0; i < salesDetailTotalTaxList.size(); i++) {
					salesDetailTotalTaxList.set(i, salesDetailTotalTaxList.get(i).add(new BigDecimal(1)));
					diff--;
					if (diff == 0) {
						break;
					}
				}
			}

			for (int i = 0; i < salesDetailTotalTaxList.size(); i++) {

				SalesDetailsTaxDto salesDetailsTaxDto = new SalesDetailsTaxDto();
				salesDetailsTaxDto.setCompanyCd(salesDetailsDtoList.get(i).getCompanyCd());
				salesDetailsTaxDto.setOfficeCd(salesDetailsDtoList.get(i).getOfficeCd());
				salesDetailsTaxDto.setTermId(salesDetailsDtoList.get(i).getSadTermId());
				salesDetailsTaxDto.setSalesNo(salesDetailsDtoList.get(i).getSalesNo());
				salesDetailsTaxDto.setSalesDetailsNo(salesDetailsDtoList.get(i).getSalesDetailsNo());
				salesDetailsTaxDto.setConsumptionTaxRate(new Double(taxRate));
				salesDetailsTaxDto.setConsumptionTaxPrice(salesDetailsDtoList.get(i).getSadSaleProceeds() - salesDetailTotalTaxList.get(i).intValue());
				salesDetailsTaxDto.setConsumptionTax(salesDetailTotalTaxList.get(i).intValue());
				salesDetailsTaxDto.setConsumptionTaxKbn("0");
				salesDetailsTaxDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
				salesDetailsTaxDto.setRegDate(new Timestamp(System.currentTimeMillis()));
				salesDetailsTaxDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
				salesDetailsTaxDto.setUpdDate(new Timestamp(System.currentTimeMillis()));

				this.salesDetailsTaxDao.insert(salesDetailsTaxDto);
			}
		}

		clog.info("■■■■■売上明細消費税登録END■■■■■");
	}

	public void createEcSalesTax(SalesTaxCreateParamDto stcpDto) throws Exception {

		clog.info("■■■■■ECサイト仮売上消費税登録START■■■■■");

		// ECサイト仮売上から対象データ取得
		List<EcSalesTemporaryDto> ecSalesTemporaryDtoList = 
				this.ecSalesTemporaryDao.selectListForSalesTaxMigration(
						stcpDto.getCompanyCd(), stcpDto.getOfficeCd(), stcpDto.getStartOpenDate(), stcpDto.getEndOpenDate());

		// 取得件数分処理する
		for (EcSalesTemporaryDto ecSalesTemporaryList : ecSalesTemporaryDtoList) {

			// 売上日付から消費税率を取得
			Timestamp tsDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(ecSalesTemporaryList.getEcstSalesDate()), "HOUR");
			Float fltTaxRate = this.consumptionTaxRateDao.selectCtrRateByCompanyCdDate(ecSalesTemporaryList.getCompanyCd(), tsDate);
			if(null == fltTaxRate) {
				// 消費税がとれないので飛ばす
				continue;
			}
			int taxRate = fltTaxRate.intValue();

			// 商品合計金額から消費税額を算出し更新する
			int totalTax = ecSalesTemporaryList.getEcstSubtotal() * taxRate / (100 + taxRate);
			ecSalesTemporaryList.setEcstConsumptionTax(totalTax);
			this.ecSalesTemporaryDao.update(ecSalesTemporaryList);

			// 仮売上明細取得
			List<EcSalesTemporaryDetailDto> ecSalesTemporaryDetailDtoList =
					this.ecSalesTemporaryDetailDao.selectByEcstNoSortEcstNoSeq(ecSalesTemporaryList.getCompanyCd(), ecSalesTemporaryList.getOfficeCd(), ecSalesTemporaryList.getEcstNo());

			// 仮売上番号単位の消費税額
			BigDecimal salesTotalTax = new BigDecimal(0);

			// 商品ごとの消費税額
			BigDecimal salesDetailTotalTax = new BigDecimal(0);

			// 商品ごとの消費税額リスト（按分用）
			List<BigDecimal> salesDetailTotalTaxList = new ArrayList<BigDecimal>();

			// 仮売上番号単位の消費税額と商品ごとの消費税額を算出
			for (EcSalesTemporaryDetailDto edSalesTemporaryDetaisList : ecSalesTemporaryDetailDtoList) {

				// 仮売上番号単位の消費税額計算用に集計
				salesTotalTax = salesTotalTax.add(new BigDecimal(edSalesTemporaryDetaisList.getEcstdGoodsTotal()));

				// 商品ごとの消費税額算出
				BigDecimal detailTax = new BigDecimal(edSalesTemporaryDetaisList.getEcstdGoodsTotal() * taxRate);

				// 税率が0でない場合のみ計算
				if (taxRate != 0) {
					detailTax = detailTax.divide(new BigDecimal(100+taxRate), BigDecimal.ROUND_DOWN);
				}
				salesDetailTotalTaxList.add(detailTax);
				salesDetailTotalTax = salesDetailTotalTax.add(detailTax);
			}
			// 仮売上番号単位の消費税額算出
			salesTotalTax = salesTotalTax.multiply(new BigDecimal(taxRate));

			// 税率が0でない場合のみ計算
			if (taxRate != 0) {
				salesTotalTax = salesTotalTax.divide(new BigDecimal(100 + taxRate), BigDecimal.ROUND_DOWN);
			}

			// レシート全体と商品毎の集計との差分を算出
			int diff = salesTotalTax.subtract(salesDetailTotalTax).intValue();

			// 消費税の按分
			while(diff > 0) {
				for (int i = 0; i < salesDetailTotalTaxList.size(); i++) {
					salesDetailTotalTaxList.set(i, salesDetailTotalTaxList.get(i).add(new BigDecimal(1)));
					diff--;
					if (diff == 0) {
						break;
					}
				}
			}

			// 算出した値で更新する
			for (int i = 0; i < salesDetailTotalTaxList.size(); i++) {

				EcSalesTemporaryDetailDto ecSalesTemporaryDetailDto = ecSalesTemporaryDetailDtoList.get(i);
				ecSalesTemporaryDetailDto.setEcstdConsumptionTaxRate(salesDetailTotalTaxList.get(i).doubleValue());
				ecSalesTemporaryDetailDto.setEcstdConsumptionTaxPrice(ecSalesTemporaryDetailDtoList.get(i).getEcstdGoodsTotal() - salesDetailTotalTaxList.get(i).intValue());
				ecSalesTemporaryDetailDto.setEcstdConsumptionTax(salesDetailTotalTaxList.get(i).intValue());
				ecSalesTemporaryDetailDto.setEcstdConsumptionTaxKbn("0");
				this.ecSalesTemporaryDetailDao.update(ecSalesTemporaryDetailDto);
			}

		}

		clog.info("■■■■■ECサイト仮売上消費税登録END■■■■■");
	}

	public void createStaffSalesTax(SalesTaxCreateParamDto stcpDto) {

		clog.info("■■■■■スタッフ売上消費税登録START■■■■■");

		List<SalesStaffDto> salesStaffDtoList = 
				this.salesStaffDao.selectListForSalesTaxMigration(
						stcpDto.getCompanyCd(), stcpDto.getOfficeCd(), stcpDto.getStartOpenDate(), stcpDto.getEndOpenDate());

		// 取得件数分処理する
		for (SalesStaffDto salesList : salesStaffDtoList) {

			// レシート番号を元に売上から消費税率を取得
			Integer taxRate = this.salesDao.getConsumputionTaxRateBySalesNo(salesList.getCompanyCd(), salesList.getOfficeCd(), salesList.getTermId(), salesList.getSalesNo(), isDbVerUnder9());
			if(null == taxRate) {
				// 売上に紐づかないデータ 生成しないで飛ばす
				continue;
			}
			// 同一スタッフ番号のレコードをスタッフ売上消費税から削除
			this.salesStaffTaxDao.deleteBySalesStaffNo(salesList.getCompanyCd(), salesList.getOfficeCd(), salesList.getTermId(), salesList.getSalesStaffNo(), salesList.getRegistKbn());

			// コースチケット利用区分が0以外の場合は0
			int tax = 0;

			// コースチケット利用区分が0の場合のみ消費税額計算
			if ("0".equals(salesList.getUseKbn())) {
				BigDecimal bTax = new BigDecimal(salesList.getSaleProceeds());
				bTax = bTax.multiply(new BigDecimal(taxRate));

				// 税率が0でない場合のみ計算
				if (taxRate != 0) {
					tax = bTax.divide(new BigDecimal(100 + taxRate), BigDecimal.ROUND_DOWN).intValue();
				}
			}

			SalesStaffTaxDto salesStaffTaxDto = new SalesStaffTaxDto();
			salesStaffTaxDto.setCompanyCd(salesList.getCompanyCd());
			salesStaffTaxDto.setOfficeCd(salesList.getOfficeCd());
			salesStaffTaxDto.setTermId(salesList.getTermId());
			salesStaffTaxDto.setSalesStaffNo(salesList.getSalesStaffNo());
			salesStaffTaxDto.setRegistKbn(salesList.getRegistKbn());
			salesStaffTaxDto.setConsumptionTaxPrice(salesList.getSaleProceeds() - tax);
			salesStaffTaxDto.setConsumptionTax(tax);
			salesStaffTaxDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
			salesStaffTaxDto.setRegDate(new Timestamp(System.currentTimeMillis()));
			salesStaffTaxDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
			salesStaffTaxDto.setUpdDate(new Timestamp(System.currentTimeMillis()));

			this.salesStaffTaxDao.insert(salesStaffTaxDto);

		}

		clog.info("■■■■■スタッフ売上消費税登録END■■■■■");
	}

	/**
	 * 例外ログ出力
	 */
	protected void exceptionPrint( Exception e ){
		clog.error("############################################################");
		clog.error(e);
	    StackTraceElement elements[] = e.getStackTrace();
	    for (int i=0, n=elements.length; i<n; i++) {
	    	clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
	    			elements[i].getMethodName()+"()");
	    }
	    clog.error("############################################################");
	}
}
