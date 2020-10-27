package jp.co.groony.hm.batch.statical.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.AppFunctionCtrlDao;
import jp.co.groony.hm.dao.ConsumerKbnDao;
import jp.co.groony.hm.dao.GoodsRankByConsumerKbnDao;
import jp.co.groony.hm.dao.GoodsRankByRfKbnDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.AppFunctionCtrlDto;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.OfficeDto;

import org.apache.log4j.Logger;




/**
 * SD物販お勧め商品バッチ
 *
 * @author ikemoto
 *
 */
public abstract class Hmma02400STask extends HmSTask {

    private static Logger clog = Logger.getLogger(Hmma02400STask.class);

    /**
	 * 契約サービスDAO
	 */
	public KounyuServiceDao kounyuServiceDao;

    /**
	 * 店舗DAO
	 */
	public OfficeDao officeDao;

    /**
	 * 汎用マスタ共通DAO
	 */
	public HanyouMastDao hanyouMastDao;

    /**
	 * レコメンド分析お勧め商品DAO
	 */
	public GoodsRankByConsumerKbnDao goodsRankByConsumerKbnDao;

    /**
	 * RF分析お勧め商品DAO
	 */
	public GoodsRankByRfKbnDao goodsRankByRfKbnDao;

    /**
	 * 有効機能DAO
	 */
	public AppFunctionCtrlDao appFunctionCtrlDao;

	/**
	 * 年代種別DAO
	 */
	public ConsumerKbnDao consumerKbnDao;

    /**
     * バッチ処理の実行
     * @throws Exception
     */
    public void executeTask() {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {

			//RF分析用最終購入日、購入回数
			List<HanyouMastDto> rf1MonthList = hanyouMastDao.selectByHanyouCd(HmConst.HCD_RF_1_MONTH);
			List<RfParamDto> rfParamDtoList = new ArrayList<RfParamDto>();
			for (HanyouMastDto hanyouMastDto : rf1MonthList) {

				String itemStr = hanyouMastDto.getItemName();
				String[] itemArray = itemStr.split(",");

				//最終購入日
				String rfDayStr = itemArray[0];
				String[] rfDayArrary = rfDayStr.split("-");
				//購入回数
				String rfCountStr = itemArray[1];
				String[] rfCountArrary = rfCountStr.split("-");

				RfParamDto rfParamDto = new RfParamDto();
				rfParamDto.setRfKbn(hanyouMastDto.getItemCd());
				rfParamDto.setDayFrom(Integer.parseInt(rfDayArrary[0]));
				if (rfDayArrary.length > 1) {
					rfParamDto.setDayTo(Integer.parseInt(rfDayArrary[1]));
				} else {
					rfParamDto.setDayTo(null);
				}
				rfParamDto.setCountFrom(Integer.parseInt(rfCountArrary[0]));
				if (rfCountArrary.length > 1) {
					rfParamDto.setCountTo(Integer.parseInt(rfCountArrary[1]));
				} else {
					rfParamDto.setCountTo(null);
				}
				rfParamDtoList.add(rfParamDto);
			}

			//POS契約会社
			Integer companyCds[] = kounyuServiceDao.selectCompanyCdByServiceCd(HmConst.SERVICE_CD_POS);

			for (Integer companyCd : companyCds) {

				insGoodsRank(companyCd, rfParamDtoList);
				Thread.sleep(1000);
			}

		} catch (Exception e) {
			this.exceptionPrint(e);
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }

    /**
     * 商品ランキングの登録
     *
     * @param companyCd
     * @param rfParamDtoList
     */
    private void insGoodsRank(Integer companyCd, List<RfParamDto> rfParamDtoList) {

    	// 年代種別を取得する
    	List<ConsumerKbnDto> lstConKbnDto = this.consumerKbnDao.selectListByCompanyCd(companyCd);

		goodsRankByConsumerKbnDao.deleteByCompanyCd(companyCd);
		goodsRankByRfKbnDao.deleteByCompanyCd(companyCd);

		//お奨め店販商品を契約していない場合は終了
		AppFunctionCtrlDto appFunctionCtrlDto = appFunctionCtrlDao.selectById(companyCd, HmConst.APP_FUNCTION_CTRL_BUPAN);
		if (appFunctionCtrlDto == null) {
			return;
		}

		//店舗
		List<OfficeDto> officeDtoList = officeDao.selectByCoCd(companyCd);
		for (OfficeDto officeDto : officeDtoList) {

			//レコメンド分析の客層別上位３件
			for (ConsumerKbnDto consumerKbnDto : lstConKbnDto) {
				goodsRankByConsumerKbnDao.insertBySelect(companyCd, officeDto.getOfficeCd(), consumerKbnDto.getConsumerKbnCd());
			}

			//RF分析の客層別上位３件
			for (RfParamDto rfParamDto : rfParamDtoList) {
				goodsRankByRfKbnDao.insertBySelect(companyCd, officeDto.getOfficeCd(), rfParamDto.getRfKbn(),
						rfParamDto.getDayFrom(), rfParamDto.getDayTo(), rfParamDto.getCountFrom(), rfParamDto.getCountTo());
			}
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
