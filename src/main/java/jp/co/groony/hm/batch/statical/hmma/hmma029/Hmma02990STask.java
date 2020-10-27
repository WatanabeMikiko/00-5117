package jp.co.groony.hm.batch.statical.hmma.hmma029;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.extension.jdbc.IterationCallback;
import org.seasar.extension.jdbc.IterationContext;
import org.seasar.extension.jdbc.JdbcManager;

/**
 * 担当者更新バッチ
 *  元は日次バッチ処理(HmDayBatchSTask)のhmma02901Proc
 * @author shirokawa
 */
public class Hmma02990STask extends HmSTask{
	
	/**
	 * 子クラス用のロガー
	 */
	private static Logger clog = Logger.getLogger(Hmma02990STask.class);
	
	/**
	 * 顧客テーブルDAO
	 */
	public KokyakuDao kokyakuDao;
	
	/**
	 * 売上テーブルDAO
	 */
	public SalesDao salesDao;
	
	/**
	 * S2JDBC JdbcManager
	 */
	public JdbcManager jdbcManager;
	
	/**
	 * 顧客取得SQL
	 *  SELECT句を*で取得すると消費メモリが増えるため必要最低限のカラムを取得する。
	 *   ※取得していないカラムはnullになります。
	 *   　バッチ修正する場合は気をつけてください。
	 *   　必要なカラムが増えた場合はSELECT句に追加してください。
	 *  POS購入会社の顧客のみ、会員番号がnullの顧客は更新対象外となるため取得しない。
	 */
	private static final String KOKYAKU_SELECT_SQL = 
		"SELECT " +
			"kokyaku_cd, company_cd, kya_kaiin_no, kya_tantou_cd " +
		"FROM " +
			"kokyaku k " +
		"WHERE " +
			"kya_kaiin_no IS NOT NULL " +
			"AND EXISTS( " +
				"SELECT " +
					"* " +
				"FROM " +
					"kounyu_service ks " +
				"WHERE " +
					"ks.srv_grp_cd = '" + HmConst.SRV_GRP_2_CD + "' " +
					"AND ( " +
						"ks.service_cd = '" + HmConst.SERVICE_CD_POS + "' " +
						"OR " +
						"ks.service_cd = '" + HmConst.SERVICE_CD_POS_PORTAL + "' " +
					") " +
					"AND k.company_cd = ks.company_cd " +
			");";
	
	/**
	 * バッチ処理の実行
	 */
	public void executeTask() throws Exception{
		
		clog.info("[executeTask]タスクのメイン処理を開始します。");
		
		try {
			
			Integer cnt = this.jdbcManager
				.selectBySql(KokyakuDto.class, KOKYAKU_SELECT_SQL)
				.iterate(new IterationCallback<KokyakuDto, Integer>(){
					private Integer cnt = 0;
					@Override
					public Integer iterate(KokyakuDto kokyakuDto, IterationContext context){
						this.cnt += Hmma02990STask.this.updateKokyaku(kokyakuDto);
						return this.cnt;
					}
				});
			
			if(cnt == null)cnt = 0;
			clog.info(cnt.toString() + "件更新しました。");
			
		}catch(Exception e){
			this.exceptionPrint(e);
		}
		
		clog.info("[executeTask]タスクのメイン処理を終了します。");
		
	}
	
	/**
	 * 顧客の担当者コードの更新を行う
	 * @param kokyakuDto
	 * @return
	 */
	private int updateKokyaku(KokyakuDto kokyakuDto){
		
		int cnt = 0;
		
		// 顧客の最後の売上データを取得
		SalesDto salesDto = this.salesDao.selectTantouToSale(kokyakuDto.getCompanyCd(), kokyakuDto.getKyaKaiinNo(),isDbVerUnder9());
		if (salesDto != null) {
			if (GrStr.isBlank(salesDto.getSalKaiinNo()) == false) {
				// 顧客データと売上データの担当者コードを比較、違う場合のみ更新
				if (salesDto.getSalHaUserId().equals(kokyakuDto.getKyaTantouCd()) == false) {
					cnt += this.kokyakuDao.updateKyaTantouCdBatch(kokyakuDto.getCompanyCd(), kokyakuDto.getKokyakuCd(), salesDto.getSalHaUserId());
					//更新した場合ログを残す
					String log = "顧客データを更新しました。 会社コード:" + kokyakuDto.getCompanyCd().toString() + "、顧客コード:" + kokyakuDto.getKokyakuCd().toString() + "、更新件数:" + Integer.valueOf(cnt).toString() + "件 ";
					if(salesDto.getSalHaUserId() != null){
						log += "[kya_tantou_cd:" + kokyakuDto.getKyaTantouCd() + "→" + salesDto.getSalHaUserId() + "] ";
					}
					clog.debug(log);
				}
			}
		}
		
		return cnt;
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
