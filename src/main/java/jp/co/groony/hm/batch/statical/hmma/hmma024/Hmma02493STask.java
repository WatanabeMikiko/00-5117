package jp.co.groony.hm.batch.statical.hmma.hmma024;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.GoodsInOutDao;
import jp.co.groony.hm.dao.GoodsStocktakingDao;
import jp.co.groony.hm.dao.GoodsStocktakingDetailsDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.PosTermDao;
import jp.co.groony.hm.dto.GoodsStocktakingDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrDate;

import org.apache.log4j.Logger;




/**
 * 入出庫集計棚卸データ作成バッチ
 * @author shirokawa
 *
 */
public abstract class Hmma02493STask extends HmSTask {

	private static Logger clog = Logger.getLogger(Hmma02493STask.class);

	/**
	 * オフィスDAO
	 */
	public OfficeDao officeDao;

	/**
	 * POS端末DAO
	 */
	public PosTermDao posTermDao;

	/**
	 * 商品棚卸DAO
	 */
	public GoodsStocktakingDao goodsStocktakingDao;

	/**
	 * 商品棚卸明細DAO
	 */
	public GoodsStocktakingDetailsDao goodsStocktakingDetailsDao;

	/**
	 * 商品入出庫DAO
	 */
	public GoodsInOutDao goodsInOutDao;

	/**
	 * バッチ処理の実行
	 * @throws Exception
	 */
	public void executeTask() {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {
			//商品別日別
			this.goodsDailySalesTotale();
		} catch (Exception e) {
			this.exceptionPrint(e);
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
	}

	/**
	 * 入出庫集計棚卸データ作成
	 *
	 */
	public void goodsDailySalesTotale() throws Exception {

		clog.info("■■■■■入出庫集計棚卸データ作成バッチSTART■■■■■");

		//棚卸前の入出庫の有る会社コードオフィスコードを求める
		List<OfficeDto> ofList = this.officeDao.selectGoodsStocktakingNull();

		for(OfficeDto ofDto : ofList){

			//最後の棚卸を取得
			GoodsStocktakingDto lastGsDto = this.goodsStocktakingDao.selectLastByOfficeCd(ofDto.getCompanyCd(), ofDto.getOfficeCd());

			//POS端末の最終同期日時を取得する
			Timestamp posSyncDate = this.posTermDao.selectPosSyncDate(ofDto.getCompanyCd(), ofDto.getOfficeCd());

			//同期されていないときやらない
			if(posSyncDate == null)continue;

			//棚卸データを追加するかどうかの判定
			if(isInsert(lastGsDto,posSyncDate)){

				//棚卸データ作成
				GoodsStocktakingDto gsDto = new GoodsStocktakingDto();
				gsDto.setCompanyCd(ofDto.getCompanyCd());
				gsDto.setOfficeCd(ofDto.getOfficeCd());
				gsDto.setGoodsStocktakingDate(posSyncDate);
				gsDto.setGoodsStocktakingTantouCd(HmConst.BATCH_SYSTEM_USERID);
				gsDto.setGoodsStocktakingTantouName(HmConst.BATCH_SYSTEM_USERID);
				gsDto.setGoodsStocktakingStatusKbn(HmConst.GOODS_STOCKTAKING_STATUS_KBN_INPUT);
				//登録ユーザ
				gsDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
				//登録日付
				gsDto.setRegDate(GrDate.getSysTimestamp());
				//更新ユーザ
				gsDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
				//更新日付
				gsDto.setTimestamp(GrDate.getSysTimestamp());
				//集計フラグ（集計用棚卸）
				gsDto.setGoodsStocktakingAggregateFlg(true);

				//棚卸追加
				this.goodsStocktakingDao.insert(gsDto);

				//追加した棚卸NOを取得
				Integer goodsStocktakingNo = this.goodsStocktakingDao.getCurrvalGoodsStocktakingNoSeq();
				//追加した棚卸を取得
				gsDto = this.goodsStocktakingDao.selectById(ofDto.getCompanyCd(), ofDto.getOfficeCd(), goodsStocktakingNo);

				//明細データ作成
				this.goodsStocktakingDetailsDao.insertMakeDetailsList(ofDto.getCompanyCd(), ofDto.getOfficeCd(), gsDto.getGoodsStocktakingNo(), HmConst.BATCH_SYSTEM_USERID, gsDto.getGoodsStocktakingDate());
				//明細データの商品削除をキャンセルする
				this.goodsStocktakingDetailsDao.updateGoodsDeleteCancel(ofDto.getCompanyCd(), ofDto.getOfficeCd(), gsDto.getGoodsStocktakingNo());

				//棚卸日時までの入出庫に対して今回の棚卸NOを設定する
				this.goodsInOutDao.updateGoodsStocktakingNo(ofDto.getCompanyCd(), ofDto.getOfficeCd(),
						gsDto.getGoodsStocktakingNo(), gsDto.getGoodsStocktakingDate(), HmConst.BATCH_SYSTEM_USERID);

				//棚卸完了
				gsDto.setGoodsStocktakingStatusKbn(HmConst.GOODS_STOCKTAKING_STATUS_KBN_END);
				this.goodsStocktakingDao.insert(gsDto);
				clog.info("■■■■■集計棚卸作成：会社コード:" + gsDto.getCompanyCd() + "、オフィスコード:" + gsDto.getOfficeCd() + "、棚卸NO:" + gsDto.getGoodsStocktakingNo() + "■■■■■");

			}
		}
		clog.info("■■■■■入出庫集計棚卸データ作成バッチEND■■■■■");
	}

	/**
	 * 棚卸データを追加するかどうかの判定
	 * @param gsDto
	 * @param posSyncDate
	 * @return
	 */
	private boolean isInsert(GoodsStocktakingDto gsDto, Timestamp posSyncDate){

		//一度も棚卸して無い場合は行う
		if(gsDto == null)return true;

		//最後の棚卸が入力中の場合は行わない
		if(HmConst.GOODS_STOCKTAKING_STATUS_KBN_INPUT.equals(gsDto.getGoodsStocktakingStatusKbn())) return false;

		//最終同期日時の1ヶ月前を求める
		Timestamp syncLastMonth = GrDate.addMonthTs(posSyncDate, -1);
		//最後の棚卸がPOS同期の1ヶ月前より前の場合は行う
		if(gsDto.getGoodsStocktakingDate().compareTo(syncLastMonth) <= 0)return true;
		else return false;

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
