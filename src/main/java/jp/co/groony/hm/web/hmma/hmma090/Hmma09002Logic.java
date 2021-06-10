package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.FirstVisitOpenDateDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesDataMigrationDao;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.dto.FirstVisitOpenDateDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.SalesDataMigrationDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.util.GrDate;

/**
 * 会計データ移行ロジック
 * @author shirokawa
 */
public class Hmma09002Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 売上テーブルDAO
	 */
	public SalesDao salesDao;

	/**
	 * 顧客マスタDao
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 顧客共通ロジック
	 */
	public KokyakuLogic kokyakuLogic;

	/**
	 * 会計データ移行DAO
	 */
	public SalesDataMigrationDao salesDataMigrationDao;

	/**
	 * 初回来店営業日DAO
	 */
	public FirstVisitOpenDateDao firstVisitOpenDateDao;

	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public HmDynamicTaskLogic hmDynamicTaskLogic;

	/**
	 * 会計データ移行タスク機能ID
	 */
	public static final String DTASK_SDM_FID = "hmma09003";

	/**
	 * 会計データ移行タスク
	 */
	public static final String DTASK_SDM_NOTE = "会計データ移行タスク";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 会員番号がnullのデータ件数を取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	public int selectSalesCount(Integer companyCd, Integer tenpoGroupNo){

		return this.salesDao.selectKaiinNullSalesCount(companyCd, tenpoGroupNo);
	}

	/**
	 * 会員番号がnullのデータを取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param dispCntFrom
	 * @param dispCn
	 * @param sortType
	 * @return
	 */
	public List<SalesDto> selectSales(Integer companyCd, Integer tenpoGroupNo, int dispCntFrom, int dispCn, String sortType){

		return this.salesDao.selectKaiinNullSales(companyCd, tenpoGroupNo, dispCntFrom, dispCn, sortType);
	}

	/**
	 * 顧客の件数を取得
	 * @param companyCd
	 * @param kyaName
	 * @param kyaKaiinNo
	 * @param kyaTel
	 * @return
	 */
	public int selectKokyakuCount(Integer companyCd, String kyaName, String kyaKaiinNo, String kyaTel){

		return this.kokyakuDao.selectCountKokyakuSalesMigration(companyCd, kyaName, kyaKaiinNo, kyaTel);
	}

	/**
	 * 顧客一覧を取得
	 * @param companyCd
	 * @param kyaName
	 * @param kyaKaiinNo
	 * @param kyaTel
	 * @param dispCntFrom
	 * @param dispCn
	 * @param sortType
	 * @return
	 */
	public List<KokyakuDto> selectKokyaku(Integer companyCd, String kyaName, String kyaKaiinNo, String kyaTel, int dispCntFrom, int dispCn, String sortType){

		return this.kokyakuDao.selectKokyakuSalesMigration(companyCd, kyaName, kyaKaiinNo, kyaTel, dispCntFrom, dispCn, sortType);
	}

	/**
	 * 所属店舗設定
	 * @param companyCd
	 * @param kokyakuItems
	 */
	public void setKokyakuOfficeStr(Integer companyCd, List<KokyakuDto> kokyakuItems) {

		this.kokyakuLogic.setKokyakuOfficeStr(companyCd, kokyakuItems);
	}

	/**
	 * 会計データ移行タスク登録
	 * @param companyCd
	 * @param fromSalesDto
	 * @param fromKokyakuDto
	 * @param toKokyakuDto
	 * @param userId
	 * @return
	 */
	public Integer registSalesDataMigrationDTask(Integer companyCd, SalesDto fromSalesDto, KokyakuDto fromKokyakuDto, KokyakuDto toKokyakuDto, String userId){

		SalesDataMigrationDto salesDataMigrationDto = new SalesDataMigrationDto();

		salesDataMigrationDto.setCompanyCd(companyCd);
		salesDataMigrationDto.setSdmProcessKbn(HmConst.SDM_PROCESS_KBN_UNPROCESSED);

		if(fromSalesDto != null){
			salesDataMigrationDto.setSdmFromOfficeCd(fromSalesDto.getOfficeCd());
			salesDataMigrationDto.setSdmFromTermId(fromSalesDto.getSalTermId());
			salesDataMigrationDto.setSdmFromSalesNo(fromSalesDto.getSalesNo());
			salesDataMigrationDto.setSdmFromKyaName(fromSalesDto.getSalKyaName());
		}

		if(fromKokyakuDto != null){
			salesDataMigrationDto.setSdmFromKokyakuCd(fromKokyakuDto.getKokyakuCd());
			salesDataMigrationDto.setSdmFromKyaName(fromKokyakuDto.getKyaName());
		}

		if(toKokyakuDto != null){
			salesDataMigrationDto.setSdmToKokyakuCd(toKokyakuDto.getKokyakuCd());
			salesDataMigrationDto.setSdmToKyaName(toKokyakuDto.getKyaName());
		}

		salesDataMigrationDto.setRegUser(userId);
		salesDataMigrationDto.setRegDate(GrDate.getSysTimestamp());
		salesDataMigrationDto.setUpdUser(userId);
		salesDataMigrationDto.setTimestamp(GrDate.getSysTimestamp());

		this.salesDataMigrationDao.insert(salesDataMigrationDto);
		Integer sdmCd = this.salesDataMigrationDao.getCurrvalSdmCdSeq();

		//会計データ移行タスクのパラメータ作成
		List<String> dtParamList = new ArrayList<String>();
		//会社コード
		dtParamList.add(companyCd.toString());
		//会計データ移行コード
		dtParamList.add(sdmCd.toString());
		//即時起動
		return this.hmDynamicTaskLogic.registNonDelayDTask( DTASK_SDM_FID, companyCd, DTASK_SDM_NOTE, dtParamList, userId);

	}

	/**
	 * 会計データ移行タスク終了確認
	 * @param dTaskId
	 * @return
	 */
	public boolean isEndSalesDataMigrationDTaskStatus(Integer dTaskId){

		if(dTaskId == null)return false;

		DynamicTaskDto dTask = this.hmDynamicTaskLogic.selectById(dTaskId);

		if(dTask == null)return false;

		if(HmConst.TK_STS_END.equals(dTask.getDtStatus())){
			return true;
		}else if(HmConst.TK_STS_STOPEND.equals(dTask.getDtStatus())){
			return true;
		}else if(HmConst.TK_STS_ERREND.equals(dTask.getDtStatus())){
			return true;
		}else{
			return false;
		}

	}

	/**
	 * 会計データ移行タスクの処理区分が処理済で終了しているか？
	 * @param dTaskId
	 * @return
	 */
	public boolean isSalesDataMigrationProcessed(Integer dTaskId){

		if(dTaskId == null)return false;

		DynamicTaskDto dTask = this.hmDynamicTaskLogic.selectById(dTaskId);

		if(dTask == null)return false;

		SalesDataMigrationDto salesDataMigrationDto = this.salesDataMigrationDao.selectById(Integer.parseInt(dTask.getDtParam1()), Integer.parseInt(dTask.getDtParam2()));

		if(salesDataMigrationDto == null)return false;

		return HmConst.SDM_PROCESS_KBN_PROCESSED.equals(salesDataMigrationDto.getSdmProcessKbn());
	}

	/**
	 * 初回来店日の更新
	 * @param companyCd
	 * @param fromSalesDto
	 * @param fromKokyakuDto
	 * @param toKokyakuDto
	 * @param userId
	 */
	public void firstVisitDateUpd(Integer companyCd, SalesDto fromSalesDto, KokyakuDto fromKokyakuDto, KokyakuDto toKokyakuDto){
		List<FirstVisitOpenDateDto> firstVisitOpenDateDtoList = firstVisitOpenDateDao.selectByKaiinNo(companyCd,toKokyakuDto.getKyaKaiinNo());
		if(firstVisitOpenDateDtoList != null || firstVisitOpenDateDtoList.size() != 0) {
			if(fromSalesDto != null) {
				//未登録施術履歴の統合時
				firstVisitOpenDateDao.updateOpenDateKaiinNo(companyCd,fromSalesDto.getOfficeCd(),toKokyakuDto.getKyaKaiinNo());
			}else if(fromKokyakuDto != null) {
				//重複顧客の統合時
				for(FirstVisitOpenDateDto fvodDto : firstVisitOpenDateDtoList) {
					firstVisitOpenDateDao.updateOpenDateKaiinNo(companyCd,fvodDto.getOfficeCd(),toKokyakuDto.getKyaKaiinNo());
				}
			}
		}
		//初回来店日登録
		firstVisitOpenDateDao.insertOpenDateKaiinNo(companyCd,toKokyakuDto.getKyaKaiinNo());
	}

}
