package jp.co.groony.hm.batch.statical.hmma.hmma024;

import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.CourseTicketsDetailsDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dao.ProcessDetailsDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.util.GrDate;

/**
 * 商品金額変更バッチ
 *
 * @author kakuta
 *
 */
public abstract class Hmma02485STask extends HmSTask {

    private static Logger clog = Logger.getLogger(Hmma02485STask.class);

    /**
     * 販促アプリの購入会社テーブルDAO
     */
    public CompanyDao companyDao;

	/**
	 * POS管理（会社単位）DAO
	 */
	public PosSystemManageCompanyDao posSystemManageCompanyDao;

	/**
	 * 商品テーブルDAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 商品明細DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 工程詳細DAO
	 */
	public ProcessDetailsDao processDetailsDao;

	/**
	 * コースチケット明細DAO
	 */
	public CourseTicketsDetailsDao courseTicketsDetailsDao;

    /**
     * バッチ処理の実行
     * @throws Exception
     */
    public void executeTask() {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {
			List<CompanyDto> cList = companyDao.selectPsmcApplyNewPriceDate(null, HmConst.SORT_COMPANYCD_ASC);
			clog.info("■■■■■商品金額変更バッチSTART■■■■■");
			for (CompanyDto cDto: cList) {
				try {
					if (cDto.isApplyNewPriceFlag() ||
						cDto.getApplyNewPriceDate() == null ||
						!cDto.getApplyNewPriceDate().equals(GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "HOUR"))) {
						this.companyPirnt("適用年月日不一致 スキップ", cDto);
						continue;
					}
					this.companyPirnt("適用年月日一致 続行", cDto);
					this.goodsPriceChangeProc(cDto);
				} catch (Exception e) {
					this.exceptionPrint(e);
				}
			}
			clog.info("■■■■■商品金額変更バッチEND■■■■■");
		} catch (Exception e) {
			this.exceptionPrint(e);
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }

	/**
	 * 商品金額変更処理
	 *
	 * 会社単位でトランザクションを作成してコミットする。
	 *
	 * @param cDto
	 */
	public void goodsPriceChangeProc(CompanyDto cDto) {

		//商品の商品個別消費税コード更新
		this.companyPirnt("商品の商品個別消費税コード更新", cDto);
		this.goodsDao.updateGoodsTaxCd(cDto.getCompanyCd(), HmConst.BATCH_SYSTEM_USERID);

		//商品の商品金額更新
		this.companyPirnt("商品の商品金額更新", cDto);
		this.goodsDetailsDao.updateGoodsPriceNew(cDto.getCompanyCd(), HmConst.BATCH_SYSTEM_USERID);

		//工程の金額分配率更新
		this.companyPirnt("工程の金額分配率更新", cDto);
		this.processDetailsDao.updateMoneyDivisionNew(cDto.getCompanyCd(), HmConst.BATCH_SYSTEM_USERID);

		//コースチケットの利用金額更新
		this.companyPirnt("コースチケットの利用金額更新", cDto);
		this.courseTicketsDetailsDao.updateAvailablePriceNew(cDto.getCompanyCd(), HmConst.BATCH_SYSTEM_USERID);

		//商品金額適用済フラグを適用済(true)に更新
		this.companyPirnt("商品金額適用済フラグ更新 会社コード：", cDto);
		this.posSystemManageCompanyDao.updateApplyNewPriceFlag(cDto.getCompanyCd(), true, HmConst.BATCH_SYSTEM_USERID);
	}

	/**
	 * 会社コード・会社名をログ出力
	 *
	 * @param companyDto
	 */
	private void companyPirnt(String message, CompanyDto companyDto) {
		try {
			clog.info("[商品金額変更]" + message + " 会社コード:" + companyDto.getCompanyCd().toString() + " 会社名:" + companyDto.getCoSyaMei());
		} catch (Exception e) {
			this.exceptionPrint(e);
		}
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
