package jp.co.groony.hm.batch.dynamic.hmma.hmma090;

import java.io.IOException;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuVisitInfoDao;
import jp.co.groony.hm.dao.PointAddAddDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesDataMigrationDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PointAddAddDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.SalesDataMigrationDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrNumeric;


/**
 * 会計データ移行タスク
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author shirokawa
*/
public class Hmma09003DTask extends HmDTask{

	/**
	 * 子クラス用のロガー
	 */
	private static Logger clog = Logger.getLogger(Hmma09003DTask.class);

	/**
	 * 会社コード（パラメータ）
	 */
	private Integer pCompanyCd;

	/**
	 * 会計データ移行コード（パラメータ）
	 */
	private Integer pSdmCd;

	/**
	 * 会計データ移行DAO
	 */
	private SalesDataMigrationDao salesDataMigrationDao;
	/**
	 * 顧客マスタDao
	 */
	private KokyakuDao kokyakuDao;
	/**
	 * 売上テーブルDAO
	 */
	private SalesDao salesDao;
	/**
	 * 予約Dao
	 */
	private ReservationDao reservationDao;
	/**
	 * ポイント付与２
	 */
	private PointAddAddDao pointAddAddDao;
	/**
	 * 来店回数
	 */
	private KokyakuVisitInfoDao kokyakuVisitInfoDao;

	/**
	 * キャンセル有無
	 */
	private boolean cancelFlg;

	/**
	 * 予期しない例外有無
	 */
	private boolean exceptionFlg;

	/**
	 * 会計データ移行DTO
	 */
	private SalesDataMigrationDto salesDataMigrationDto;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 */
	public Hmma09003DTask(String name) {

		// スレッド名称を設定
		super(name);
	}

	/**
	 * タスクメイン処理
	 * @return
	 * 　本タスクではtrue（正常終了）のみ
	 * @throws
	 * 　本タスクでは例外はすべて内部でキャッチします。（漏れがなければ・・）
	 *
	 */
	public boolean executeTask() throws Exception{

		clog.info("[executeTask]会計データ移行タスクを開始します。---------------------------------------------");

		try {

			// タスク初期処理
			if( true == this.initProc() ) {

				try{

					this.salesDataMigration();

					this.salesDataMigrationDto.setSdmProcessKbn(HmConst.SDM_PROCESS_KBN_PROCESSED);
					this.salesDataMigrationDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
					this.salesDataMigrationDao.update(this.salesDataMigrationDto);

				}catch(Exception e){

					this.salesDataMigrationDto.setSdmProcessKbn(HmConst.SDM_PROCESS_KBN_ERROR);
					this.salesDataMigrationDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
					this.salesDataMigrationDao.update(this.salesDataMigrationDto);

					throw e;
				}

			} else {
				this.cancelFlg = true;
			}

		} catch( Exception e ) {

			this.exceptionPrint( e );
			clog.error("[executeTask]会計データ移行タスク 予期しない例外発生 会社コード:" + this.pCompanyCd + " 会計データ移行コード:" + this.pSdmCd);
			this.exceptionFlg = true;

		} finally {

			if( this.exceptionFlg ) {
				clog.error("[executeTask]会計データ移行タスクを終了します。（予期しない例外）--------------------------");
			} else if( this.cancelFlg ) {
				clog.warn("[executeTask]会計データ移行タスクを終了します。（キャンセル）-------------------------------");
			} else {
				clog.info("[executeTask]会計データ移行タスクを終了します。（正常）-------------------------------------");
			}

		}

		return true;
	}

	/**
	 * タスク初期処理
	 * ※トランザクション
	 * @return
	 * 		true : 正常
	 * 		false : タスクキャンセル（のため）
	 * @throws IOException
	 */
	public boolean initProc() throws IOException{

		// タスクパラメータを設定
		this.pCompanyCd = this.getDtParamInteger(1);
		this.pSdmCd = this.getDtParamInteger(2);

		//タスクパラメータチェック
		if(this.pCompanyCd == null || this.pSdmCd == null){
			clog.error("[initProc]会計データ移行タスク タスクパラメータ不正 会社コード:" + this.pCompanyCd + " 会計データ移行コード:" + this.pSdmCd);
			return false;
		}

		this.salesDataMigrationDto = this.salesDataMigrationDao.selectById(this.pCompanyCd, this.pSdmCd);

		if(this.salesDataMigrationDto == null){
			clog.error("[initProc]会計データ移行タスク 会計データ移行が存在しない 会社コード:" + this.pCompanyCd + " 会計データ移行コード:" + this.pSdmCd);
			return false;
		}

		clog.info("[initProc]会計データ移行タスク 初期処理完了 会社コード:" + this.pCompanyCd + " 会計データ移行コード:" + this.pSdmCd);

		return true;
	}

	/**
	 * 会計データ移行
	 * @throws Exception
	 */
	private void salesDataMigration() throws Exception{

		if(this.salesDataMigrationDto.getSdmFromOfficeCd() != null && this.salesDataMigrationDto.getSdmFromTermId() != null
				&& this.salesDataMigrationDto.getSdmFromSalesNo() != null && this.salesDataMigrationDto.getSdmFromKokyakuCd() == null
				&& this.salesDataMigrationDto.getSdmToKokyakuCd() != null){

			//会計→顧客
			this.salesDataMigrationSalesToKokyaku(this.pCompanyCd,
					this.salesDataMigrationDto.getSdmFromOfficeCd(), this.salesDataMigrationDto.getSdmFromTermId(), this.salesDataMigrationDto.getSdmFromSalesNo(),
					this.salesDataMigrationDto.getSdmToKokyakuCd());

		}else if((this.salesDataMigrationDto.getSdmFromOfficeCd() == null && this.salesDataMigrationDto.getSdmFromTermId() == null
				&& this.salesDataMigrationDto.getSdmFromSalesNo() == null && this.salesDataMigrationDto.getSdmFromKokyakuCd() != null
				&& this.salesDataMigrationDto.getSdmToKokyakuCd() != null)){

			//顧客→顧客
			this.salesDataMigrationKokyakuToKokyaku(this.pCompanyCd,
					this.salesDataMigrationDto.getSdmFromKokyakuCd(),
					this.salesDataMigrationDto.getSdmToKokyakuCd());

		}else{

			clog.error("会計データ移行タスク データ不正 会社コード:" + this.pCompanyCd + " 会計データ移行コード:" + this.pSdmCd);
			throw new Exception("データ不正 会社コード:" + this.pCompanyCd + " 会計データ移行コード:" + this.pSdmCd);
		}

	}

	/**
	 * 会計データ移行 会計から顧客
	 * @param companyCd
	 * @param fromOfficeCd
	 * @param fromTermId
	 * @param fromSalesNo
	 * @param toKokyakuCd
	 */
	private void salesDataMigrationSalesToKokyaku(Integer companyCd, Integer fromOfficeCd, String fromTermId, Integer fromSalesNo, Integer toKokyakuCd){

		SalesDto sales = this.salesDao.selectById(companyCd, fromOfficeCd, fromTermId, fromSalesNo);
		ReservationDto reservation = this.reservationDao.selectBySalesNo(companyCd, fromOfficeCd, fromTermId, fromSalesNo);
		KokyakuDto toKokyaku = this.kokyakuDao.selectById(companyCd, toKokyakuCd);

		sales.setSalKaiinNo(toKokyaku.getKyaKaiinNo());
		sales.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		int salesCnt = this.salesDao.update(sales);

		int reservationCnt = 0;
		if(reservation != null){
			reservation.setKaiinNo(toKokyaku.getKyaKaiinNo());
			reservation.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
			reservationCnt = this.reservationDao.update(reservation);
		}

		int toKokyakuVisitInfoDelCnt = this.kokyakuVisitInfoDao.deleteByKaiinNo(companyCd, toKokyaku.getKyaKaiinNo());
		int toKokyakuVisitInfoInsCnt = this.kokyakuVisitInfoDao.insertRecountByKaiinNo(companyCd, toKokyaku.getKyaKaiinNo(), HmConst.BATCH_SYSTEM_USERID);

		PointAddAddDto point = new PointAddAddDto();
		point.setCompanyCd(companyCd);
		point.setOfficeCd(sales.getOfficeCd());
		point.setTermId(HmConst.POS_SERVER_TERM_ID);
		point.setSalesNo(0);
		point.setKokyakuCd(toKokyaku.getKokyakuCd());
		point.setKyaKaiinNo(toKokyaku.getKyaKaiinNo());
		point.setAccrualPoint(GrNumeric.n2z(sales.getSalAccrualPoint()));
		point.setUsePoint(GrNumeric.n2z(sales.getSalUsePoint()));
		point.setSubSalOfficeCd(sales.getOfficeCd());
		point.setSubSalTermId(sales.getSalTermId());
		point.setSubSalesNo(sales.getSalesNo());
		point.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		point.setRegDate(GrDate.getSysTimestamp());
		point.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		point.setTimestamp(GrDate.getSysTimestamp());
		this.pointAddAddDao.insert(point);

		clog.info("会計データ移行タスク 会計→顧客 会社コード:" + this.pCompanyCd + " 会計データ移行コード:" + this.pSdmCd
				+ " toKaiinNo:" + toKokyaku.getKyaKaiinNo()
				+ " sales件数:" + Integer.valueOf(salesCnt).toString() + " reservation件数:" + Integer.valueOf(reservationCnt).toString()
				+ " kokyaku_visit_info(to)削除件数:" + Integer.valueOf(toKokyakuVisitInfoDelCnt).toString()
				+ " kokyaku_visit_info(to)追加件数:" + Integer.valueOf(toKokyakuVisitInfoInsCnt).toString());

	}

	/**
	 * 会計データ移行 顧客から顧客
	 * @param companyCd
	 * @param fromKokyakuCd
	 * @param toKokyakuCd
	 */
	private void salesDataMigrationKokyakuToKokyaku(Integer companyCd, Integer fromKokyakuCd, Integer toKokyakuCd){

		KokyakuDto fromKokyaku = this.kokyakuDao.selectById(companyCd, fromKokyakuCd);
		KokyakuDto toKokyaku = this.kokyakuDao.selectById(companyCd, toKokyakuCd);

		int salesCnt = this.salesDao.updateSalKaiinNoBySalKaiinNo(companyCd, fromKokyaku.getKyaKaiinNo(), toKokyaku.getKyaKaiinNo(), HmConst.BATCH_SYSTEM_USERID);
		int reservationCnt = this.reservationDao.updateKaiinNoByKaiinNo(companyCd, fromKokyaku.getKyaKaiinNo(), toKokyaku.getKyaKaiinNo(), HmConst.BATCH_SYSTEM_USERID);

		int fromKokyakuVisitInfoDelCnt = this.kokyakuVisitInfoDao.deleteByKaiinNo(companyCd, fromKokyaku.getKyaKaiinNo());
		int toKokyakuVisitInfoDelCnt = this.kokyakuVisitInfoDao.deleteByKaiinNo(companyCd, toKokyaku.getKyaKaiinNo());
		int toKokyakuVisitInfoInsCnt = this.kokyakuVisitInfoDao.insertRecountByKaiinNo(companyCd, toKokyaku.getKyaKaiinNo(), HmConst.BATCH_SYSTEM_USERID);

		clog.info("会計データ移行タスク 顧客→顧客 会社コード:" + this.pCompanyCd + " 会計データ移行コード:" + this.pSdmCd
				+ " fromKaiinNo:" + fromKokyaku.getKyaKaiinNo() + " toKaiinNo:" + toKokyaku.getKyaKaiinNo()
				+ " sales件数:" + Integer.valueOf(salesCnt).toString() + " reservation件数:" + Integer.valueOf(reservationCnt).toString()
				+ " kokyaku_visit_info(from)削除件数:" + Integer.valueOf(fromKokyakuVisitInfoDelCnt).toString()
				+ " kokyaku_visit_info(to)削除件数:" + Integer.valueOf(toKokyakuVisitInfoDelCnt).toString()
				+ " kokyaku_visit_info(to)追加件数:" + Integer.valueOf(toKokyakuVisitInfoInsCnt).toString());

	}

	/**
	 * @return salesDataMigrationDao
	 */
	public SalesDataMigrationDao getSalesDataMigrationDao() {
		return salesDataMigrationDao;
	}

	/**
	 * @param salesDataMigrationDao セットする salesDataMigrationDao
	 */
	public void setSalesDataMigrationDao(SalesDataMigrationDao salesDataMigrationDao) {
		this.salesDataMigrationDao = salesDataMigrationDao;
	}

	/**
	 * @return kokyakuDao
	 */
	public KokyakuDao getKokyakuDao() {
		return kokyakuDao;
	}

	/**
	 * @param kokyakuDao セットする kokyakuDao
	 */
	public void setKokyakuDao(KokyakuDao kokyakuDao) {
		this.kokyakuDao = kokyakuDao;
	}

	/**
	 * @return salesDao
	 */
	public SalesDao getSalesDao() {
		return salesDao;
	}

	/**
	 * @param salesDao セットする salesDao
	 */
	public void setSalesDao(SalesDao salesDao) {
		this.salesDao = salesDao;
	}

	/**
	 * @return reservationDao
	 */
	public ReservationDao getReservationDao() {
		return reservationDao;
	}

	/**
	 * @param reservationDao セットする reservationDao
	 */
	public void setReservationDao(ReservationDao reservationDao) {
		this.reservationDao = reservationDao;
	}

	/**
	 * @return pointAddAddDao
	 */
	public PointAddAddDao getPointAddAddDao() {
		return pointAddAddDao;
	}

	/**
	 * @param pointAddAddDao セットする pointAddAddDao
	 */
	public void setPointAddAddDao(PointAddAddDao pointAddAddDao) {
		this.pointAddAddDao = pointAddAddDao;
	}

	/**
	 * @return kokyakuVisitInfoDao
	 */
	public KokyakuVisitInfoDao getKokyakuVisitInfoDao() {
		return kokyakuVisitInfoDao;
	}

	/**
	 * @param kokyakuVisitInfoDao セットする kokyakuVisitInfoDao
	 */
	public void setKokyakuVisitInfoDao(KokyakuVisitInfoDao kokyakuVisitInfoDao) {
		this.kokyakuVisitInfoDao = kokyakuVisitInfoDao;
	}

}