/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.StepOshiraseDeliveryDao;
import jp.co.groony.hm.dao.StepSendMailMagazineDao;
import jp.co.groony.hm.dao.StepSendMailMagazineHistoryDao;
import jp.co.groony.hm.dao.StepSendMgControlHistoryDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.StepSendMailMagazineDto;
import jp.co.groony.hm.dto.StepSendMailMagazineHistoryDto;
import jp.co.groony.hm.dto.StepSendMgControlHistoryDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;


/**
 * 配信状況
 *
 * @author ikemoto
 *
 */
public class Hmma00569Logic extends Hmma005Logic {

	/**
	 * ステップメールTBL DAO
	 */
	public StepSendMailMagazineDao stepSendMailMagazineDao;

	/**
	 * ステップメール履歴TBL DAO
	 */
	public StepSendMailMagazineHistoryDao stepSendMailMagazineHistoryDao;

	/**
	 * ステップメール配信先DAO
	 */
	public StepSendMgControlHistoryDao stepSendMgControlHistoryDao;
	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;

	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 店舗TBL DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 店舗グループTBL DAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * ステップメール LiveMembersお知らせ配信DAO
	 */
	public StepOshiraseDeliveryDao stepOshiraseDeliveryDao;

	/**
	 * 配信顧客一覧全件数取得
	 * @return
	 */
	public int selectSmcKokyakuCnt(final Hmma00569Page page) {

		return this.stepSendMgControlHistoryDao.selCntBySchKey(page.getHansokuUserDto().getCompanyCd(),
				page.stmgNo, page.schKyaMailAddress, page.schKyaName, page.schSmcSendStatus, page.schStmgSendDatetime);
	}

	/**
	 * 配信顧客一覧取得
	 * ※ソートはメルアド（昇順）+ 顧客名（昇順）+ 登録日付（降順）
	 * @param
	 * @return
	 */
	public List<StepSendMgControlHistoryDto> selectSmcKokyakuPage(final Hmma00569Page page){

		return this.stepSendMgControlHistoryDao.selPageBySchKey(page.getHansokuUserDto().getCompanyCd(),
				page.stmgNo,
				page.schKyaMailAddress, page.schKyaName, page.schSmcSendStatus, page.schStmgSendDatetime,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * 再送
	 * @throws IOException
	 */
	public void reSendForErr(final Hmma00569Page page){

		//メルマガ配信タスクを登録
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add(page.stmgNo.toString());	//配信メルマガ番号
		dtParamList.add(page.getHansokuUserDto().getCompanyCd().toString());	//会社コード
		dtParamList.add(page.schStmgSendDatetime);	//配信日時
		Integer smgDTaskId = null;	//タスクID
		//即時起動
		smgDTaskId = this.hmDynamicTaskLogic.registNonDelayDTask(
						"hmma00592", page.getHansokuUserDto().getCompanyCd(),
						null, dtParamList, page.getHansokuUserDto().getHaUserId());

		//配信メルマガTBLのダイナミックタスクID更新
		this.stepSendMailMagazineHistoryDao.updateStmgReSendingDtaskId(page.getHansokuUserDto().getCompanyCd(), page.stmgNo,
				smgDTaskId, page.getHansokuUserDto().getHaUserId(), page.schStmgSendDatetime);

		return;
	}

	/**
	 * 配信エラー顧客削除
	 * @param
	 * @return 削除した件数
	 */
	public int delSmc(final Integer companyCd, final Integer stmgNo, final Integer smgSendAllcnt, final Integer smgSendErrcnt,
			final List<StepSendMgControlHistoryDto> smcItems, final HansokuUserDto huDto, String stmgSendStatus, String stmgSendDatetime) throws IOException {

		int delTrueCnt = 0;
		int delErrCnt = 0;
        for(StepSendMgControlHistoryDto smcDto : (List<StepSendMgControlHistoryDto>) smcItems){

       		//選択されたレコードを削除
        	if(smcDto.isStmcDelflg()
        			&& (HmConst.SMC_SEND_STATUS_ERROR.equals(smcDto.getStmcSendStatus())
        					|| HmConst.SMC_SEND_STATUS_UNKNOWN.equals(smcDto.getStmcSendStatus())
        					|| HmConst.SMC_SEND_STATUS_YET.equals(smcDto.getStmcSendStatus()))) {
            	this.stepSendMgControlHistoryDao.delete(smcDto);
            	delTrueCnt++;
            	if (HmConst.SMC_SEND_STATUS_ERROR.equals(smcDto.getStmcSendStatus())
            			|| HmConst.SMC_SEND_STATUS_UNKNOWN.equals(smcDto.getStmcSendStatus())) {
            		delErrCnt++;
            	}
        	}
        }

        //配信停止以外でエラーあて先が全て削除されたら、ステータスを「配信済み」に更新
        if (delTrueCnt > 0 && !HmConst.SMG_SEND_STATUS_STOP.equals(stmgSendStatus)) {

            //メルマガ配信ステータスの更新
            int errCnt = 0;
            errCnt = this.stepSendMgControlHistoryDao.selCntBySchKey(companyCd, stmgNo, null, null, HmConst.SMC_SEND_STATUS_YET, stmgSendDatetime);
            errCnt += this.stepSendMgControlHistoryDao.selCntBySchKey(companyCd, stmgNo, null, null, HmConst.SMC_SEND_STATUS_ERROR, stmgSendDatetime);
            errCnt += this.stepSendMgControlHistoryDao.selCntBySchKey(companyCd, stmgNo, null, null, HmConst.SMC_SEND_STATUS_UNKNOWN, stmgSendDatetime);
            if (errCnt == 0) {
            	//配信メルマガ-配信ステータスの更新
            	this.stepSendMailMagazineDao.updateStmgSendStatus(companyCd, stmgNo, HmConst.SMG_SEND_STATUS_END);
            }

        }

		return delTrueCnt;
	}

	/**
	 * ステップメールの取得
	 *
	 * @param companyCd
	 * @param stmgNo
	 * @return
	 */
	public StepSendMailMagazineDto getStepSendMailMagazineDto(Integer companyCd, Integer stmgNo) {

		return this.stepSendMailMagazineDao.selectById(companyCd, stmgNo);
	}

	/**
	 * 特定商品の取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public GoodsDto getGoodsDto(final Integer companyCd, final String goodsId) {

		return this.goodsDao.selectByGoodsId(companyCd, goodsId);

	}

	/**
	 * 店舗の取得
	 *
	 * @param officeCd
	 * @return
	 */
	public OfficeDto getOfficeDto(Integer officeCd) {

		return this.officeDao.selectById(officeCd);
	}

	/**
	 * 店舗グループの取得
	 *
	 * @param tenpoGroupNo
	 * @return
	 */
	public TenpoGroupDto selectTenpoGroupById(Integer tenpoGroupNo) {

		return tenpoGroupDao.selectById(tenpoGroupNo);
	}

	/**
	 * 配信日時リストの取得
	 *
	 * @param stmgNo
	 * @return
	 */
	public List<FormListDto> selectStmgSendDatetimeList(Integer stmgNo) {

		List<FormListDto> formListDtoList = new ArrayList<FormListDto>();
		FormListDto formListDto = null;
		List<Map> mapList = this.stepSendMailMagazineHistoryDao.selectStmgSendDatetimeList(stmgNo);
		for (Map map : mapList) {
			formListDto = new FormListDto((String)map.get("label"), (String)map.get("value"));
			formListDtoList.add(formListDto);
		}
		mapList = null;

		return formListDtoList;
	}


	/**
	 * ステップメール履歴の取得
	 *
	 * @param companyCd
	 * @param stmgNo
	 * @return
	 */
	public StepSendMailMagazineHistoryDto selectByStmgNoStmgSendDatetime(Integer stmgNo, String stmgSendDatetime) {

		return this.stepSendMailMagazineHistoryDao.selectByStmgNoStmgSendDatetime(stmgNo, stmgSendDatetime);
	}

	/**
	 * テップメール LiveMembersお知らせ配信数取得
	 * @param companyCd
	 * @param stmgNo
	 * @return
	 */
	public int getStepOshiraseDeliveryCnt(Integer companyCd, Integer stmgNo) {
		return this.stepOshiraseDeliveryDao.selectCntByStmgNo(companyCd, stmgNo);
	}

}
