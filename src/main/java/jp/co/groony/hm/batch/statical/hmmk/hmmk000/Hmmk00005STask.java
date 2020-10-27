package jp.co.groony.hm.batch.statical.hmmk.hmmk000;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KokyakuDto;

import org.apache.log4j.Logger;

/**
 * 顧客最終購入日更新バッチ
 * @author shirokawa
 */
public abstract class Hmmk00005STask extends HmSTask {
	
	private static Logger clog = Logger.getLogger(Hmmk00005STask.class);
	
	/**
	 * 会社Dao
	 */
	public CompanyDao companyDao;
	
	/**
	 * 顧客Dao
	 */
	public KokyakuDao kokyakuDao;
	
	/**
	 * 売上テーブルDAO
	 */
	public SalesDao salesDao;
	
	
	/**
	 * バッチ処理の実行
	 * @throws Exception
	 */
	public void executeTask() {
		
		clog.info("[executeTask]タスクのメイン処理を開始します。 ");
		
		try {
			this.updateKyaLastPurchaseDate();
		}catch (Exception e) {
			this.exceptionPrint(e);
		}
		
		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
	}
	
	/**
	 * ダミーメソッド
	 * DBのトランザクションをautocommitにさせるため
	 *
	 */
	public void dummyProc(){
		
	}
	
	/**
	 * 更新処理
	 *
	 */
	public void updateKyaLastPurchaseDate() throws IOException {
		clog.info("■■■■■顧客最終購入日更新START■■■■■");
		
		int limit = 1000;
		
		//POS契約会社を取得する
		List<CompanyDto> coList = this.companyDao.selectByKounyuService(HmConst.SERVICE_CD_POS);
		//会社ごとに処理を行う
		for(CompanyDto coDto : coList){
			
			int lineCnt = 0;
			int updCnt = 0;
			int totalCnt = this.kokyakuDao.selectCntKaiinNoIsNotNull(coDto.getCompanyCd());
			
			for (int cnt=0; cnt<totalCnt; cnt+=limit) {
				//会員（会員番号がある顧客）を取得する
				List<KokyakuDto> kyaList = this.kokyakuDao.selectKaiinNoIsNotNull(coDto.getCompanyCd(), cnt, limit);
				//会員ごとに処理を行う
				for(KokyakuDto kyaDto : kyaList){
					try{
						lineCnt++;
						//最終購入日を取得する
						Timestamp lastts = this.salesDao.selectLastSalesTimestamp(coDto.getCompanyCd(),kyaDto.getKyaKaiinNo(),kyaDto.getKyaLastPurchaseDate(),isDbVerUnder9());
						//取得した最終購入日が現在の最終購入日以降の場合、取得した値を更新する
						if(lastts != null && ( kyaDto.getKyaLastPurchaseDate() == null || lastts.compareTo(kyaDto.getKyaLastPurchaseDate()) > 0 ) ){
							updCnt++;
							kyaDto.setKyaLastPurchaseDate(lastts);
							kyaDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
							this.kokyakuDao.update(kyaDto);
						}
					}catch(Exception e){
						clog.info("顧客最終購入日更新：会社コード［" + coDto.getCompanyCd() + "］対象レコード［" + lineCnt + "］更新レコード［" + updCnt + "］");
						clog.error("顧客最終購入日更新失敗：会社コード［" + coDto.getCompanyCd() + "］顧客コード［" + kyaDto.getKokyakuCd() + "］会員番号［" + kyaDto.getKyaKaiinNo() + "］");
						this.exceptionPrint(e);
					}
				}
			}
			clog.info("顧客最終購入日更新：会社コード［" + coDto.getCompanyCd() + "］対象レコード［" + lineCnt + "］更新レコード［" + updCnt + "］");
		}
		
		clog.info("■■■■■顧客最終購入日更新END■■■■■");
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
