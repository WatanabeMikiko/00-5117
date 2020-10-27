package jp.co.groony.hm.batch.statical.hmma.hmma022;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.ConsumerKbnDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesCombineBaseDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesTrendTotalDao;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ParamMastDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.util.GrDate;

import org.apache.log4j.Logger;




/**
 * 売上動向集計バッチ
 *
 * @author ikemoto
 *
 */
public abstract class Hmma02200STask extends HmSTask {

    private static Logger clog = Logger.getLogger(Hmma02200STask.class);

    /**
	 * 売上データDAO
	 */
	public SalesDao salesDao;

    /**
	 * 店舗DAO
	 */
	public OfficeDao officeDao;

    /**
	 * 売上動向集計データDAO
	 */
	public SalesTrendTotalDao salesTrendTotalDao;

    /**
	 * 契約サービスDAO
	 */
	public KounyuServiceDao kounyuServiceDao;

	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

    /**
	 * 合算前売上DAO
	 */
	public SalesCombineBaseDao salesCombineBaseDao;

	/**
	 * 年代種別DAO
	 */
	public ConsumerKbnDao consumerKbnDao;

    /**
     * バッチ処理の実行
     * @throws Exception
     */
    @Override
	public void executeTask() {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {

			salesTrendTotal();

		} catch (Exception e) {
			this.exceptionPrint(e);
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }

    public void salesTrendTotal () {

    	clog.info("■■■■■売上動向集計START■■■■■");

    	//処理対象日付from
    	String from_date = null;
    	ParamMastDto paramMastDto = hmCommonLogic.getParam("Hmma02200STask.from_date");
    	if (paramMastDto != null && paramMastDto.getParamValue() != null) {
    		from_date = paramMastDto.getParamValue();
    	}

		//「別に会計」した売上を未集計に変更
		cancelSalesCombineBase(from_date);

		//会社コードの条件無くすと遅いので会社単位で実行
		Integer companyCds[] = kounyuServiceDao.selectCompanyCdByServiceCd(HmConst.SERVICE_CD_POS);
    	for (Integer companyCd : companyCds) {

    		List<String> menslist = new ArrayList<String>();
    		List<String> wemenslist = new ArrayList<String>();
    		List<String> otherlist = new ArrayList<String>();

    		List<ConsumerKbnDto> lstConKbnDto = this.consumerKbnDao.selectListByCompanyCd(companyCd);
    		for(ConsumerKbnDto dtoConKbn : lstConKbnDto) {
    			if(HmConst.SEX_MAN.equals(dtoConKbn.getSex())) {
    				menslist.add(dtoConKbn.getConsumerKbnCd());
    				otherlist.add(dtoConKbn.getConsumerKbnCd());
    				continue;
    			}
    			else if(HmConst.SEX_WOMAN.equals(dtoConKbn.getSex())) {
    				wemenslist.add(dtoConKbn.getConsumerKbnCd());
    				otherlist.add(dtoConKbn.getConsumerKbnCd());
    				continue;
    			}
    		}

    		// 変換
    		String[] mensCustomerList = menslist.toArray(new String[0]);
    		String[] wemensCustomerList = wemenslist.toArray(new String[0]);
    		String[] otherCustomerList = otherlist.toArray(new String[0]);

    		salesTrendTotalByCompany(mensCustomerList, wemensCustomerList, otherCustomerList, companyCd, from_date);

			try{
				Thread.sleep(300);
			}catch(InterruptedException e){}

    	}

		clog.info("■■■■■売上動向集計END■■■■■");
    }

    /**
     * 合算会計の「別に会計」売上のある営業日を未集計にする。
     * 売上動向集計テーブルから未集計にした営業日のレコードを削除する。
     * 合算前売上テーブルの「売上動向集計済みフラグ」を集計済み(true)にする。
     */
    public void cancelSalesCombineBase(String from_date) {
		clog.info("■■■■■売上動向集計：「別に会計」した売上を未集計に変更■■■■■");
		salesDao.updateSalesTrendTotalFlgCancelForBatch(from_date);
		try{
			Thread.sleep(300);
		}catch(InterruptedException e){}
		salesTrendTotalDao.deleteBySalesCombineBaseForBatch(from_date);
		try{
			Thread.sleep(300);
		}catch(InterruptedException e){}
		salesCombineBaseDao.updateSalesTrendTotalFlgForBatch(from_date);
		try{
			Thread.sleep(300);
		}catch(InterruptedException e){}
    }

    /**
     * 売上動向集計
     *
     * @param mensCustomerList
     * @param wemensCustomerList
     * @param otherCustomerList
     * @param companyCd
     */
    public void salesTrendTotalByCompany (String[] mensCustomerList, String[] wemensCustomerList, String[] otherCustomerList, Integer companyCd, String from_date) {

		String upReturnFlgs[] = {HmConst.POS_RETURNED_SAL, HmConst.POS_RETURNED_ORI, HmConst.POS_RETURNED_RET};
		String insReturnFlgs[] = {HmConst.POS_RETURNED_SAL};

    	List<OfficeDto> officeDtoList = this.officeDao.selectByCoCd(companyCd);
    	if (officeDtoList != null) {
    		for (OfficeDto officeDto : officeDtoList) {

				//処理対象売上日時
				Timestamp targetUpdDate = salesDao.getNoCommitSalesTrendMaxUpdDate(companyCd, officeDto.getOfficeCd(), from_date);
				if (targetUpdDate != null) {

					//店舗ごとに更新
					this.salesTrendTotalByCompanyOffice(mensCustomerList, wemensCustomerList, otherCustomerList,
							companyCd, officeDto.getOfficeCd(), targetUpdDate, upReturnFlgs, insReturnFlgs, from_date);

				}
				try{
					Thread.sleep(300);
				}catch(InterruptedException e){}
			}
    	}
    }

    /**
     * 店舗ごとに更新
     *
     * @param mensCustomerList
     * @param wemensCustomerList
     * @param otherCustomerList
     * @param companyCd
     * @param officeCd
     * @param targetUpdDate
     * @param upReturnFlgs
     * @param insReturnFlgs
     * @param from_date
     */
    public void salesTrendTotalByCompanyOffice(String[] mensCustomerList, String[] wemensCustomerList, String[] otherCustomerList,
    		Integer companyCd, Integer officeCd, Timestamp targetUpdDate, String[] upReturnFlgs, String[] insReturnFlgs, String from_date) {

		clog.info("■■■■■売上動向集計：会社コード:" + companyCd + " 店舗コード：" + officeCd + "■■■■■");

		String targetUpdDateStr = GrDate.timestampToStr(targetUpdDate, "yyyyMMddHHmmssS");

		//対象データ 一時テーブル作成
		salesTrendTotalDao.createHmma02200SalesTrendTmp( targetUpdDateStr, companyCd, officeCd,
					mensCustomerList,wemensCustomerList,otherCustomerList, upReturnFlgs, from_date );

		salesTrendTotalDao.createHmma02200SalesTrendTmpIndex();

		//集計データが存在する未集計売上→返品伝票区分:0
		//返品データの消し込み(元売上の加算。既に集計済みならばなにもしない）→返品伝票区分:2
		//返品データの消し込み(消し込みデータの減算。）→返品伝票区分:1
		salesTrendTotalDao.updateTotal( targetUpdDateStr, companyCd, officeCd,
				mensCustomerList,wemensCustomerList,otherCustomerList, upReturnFlgs, from_date );

		//集計データが存在しない未集計売上
		salesTrendTotalDao.insertTotal( targetUpdDateStr, companyCd, officeCd,
				mensCustomerList,wemensCustomerList,otherCustomerList, insReturnFlgs, from_date );

		//対象データ 一時テーブル削除
		salesTrendTotalDao.deleteHmma02200SalesTrendTmp();

		//処理した売上データの集計済みフラグを更新
		salesDao.updateSalesTrendTotalFlg(targetUpdDateStr, companyCd, officeCd, from_date);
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
