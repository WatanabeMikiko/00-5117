package jp.co.groony.hm.batch.statical.hmma.hmma017;

import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.logic.KokyakuLogic;

import org.apache.log4j.Logger;
import org.seasar.extension.jdbc.IterationCallback;
import org.seasar.extension.jdbc.IterationContext;
import org.seasar.extension.jdbc.JdbcManager;

/**
 * 顧客年代設定バッチ
 *  元は日次バッチ処理(HmDayBatchSTask)のhmma01710Proc
 * @author shirokawa
 */
public class Hmma01795STask extends HmSTask{
	
	/**
	 * 子クラス用のロガー
	 */
	private static Logger clog = Logger.getLogger(Hmma01795STask.class);
	
	/**
	 * 会社テーブルDAO
	 */
	public CompanyDao companyDao;
	
	/**
	 * 顧客テーブルDAO
	 */
	public KokyakuDao kokyakuDao;
	
	/**
	 * 顧客共通ロジック
	 */
	public KokyakuLogic kokyakuLogic;
	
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
	 *  生年月日と年代が入っていない顧客は更新の必要がないため取得しない。
	 */
	private static final String KOKYAKU_SELECT_SQL = 
		"SELECT " +
			"kokyaku_cd, company_cd, kya_kaiin_no, kya_birthday, kya_temp_birthday, kya_nendai, kya_age, reg_date " +
		"FROM " +
			"kokyaku " +
		"WHERE " +
			"company_cd = ? " +
			"AND kya_birthday <= now() " + // 未来日付の誕生日は処理対象外とする
			"AND ( " +
				"kya_birthday IS NOT NULL " +
				"OR kya_nendai IS NOT NULL " +
			");";
	
	/**
	 * バッチ処理の実行
	 */
	public void executeTask() throws Exception{
		
		clog.info("[executeTask]タスクのメイン処理を開始します。");
		
		try {
			
			int allCompanyCnt = 0;
			
			List<CompanyDto> companyList = this.companyDao.selectAll();
			
			for(CompanyDto companyDto : companyList){
				Integer cnt = this.jdbcManager
					.selectBySql(KokyakuDto.class, KOKYAKU_SELECT_SQL, companyDto.getCompanyCd())
					.iterate(new IterationCallback<KokyakuDto, Integer>(){
						private Integer cnt = 0;
						@Override
						public Integer iterate(KokyakuDto kokyakuDto, IterationContext context){
							this.cnt += Hmma01795STask.this.updateKokyaku(kokyakuDto);
							//1000件になったら処理を打ち切り次回更新に回す（POSの同期件数増加により同期ができなくなってしまうことの防止策）
							if(this.cnt >= 1000)context.setExit(true);
							return this.cnt;
						}
					});
				
				if(cnt == null)cnt = 0;
				clog.info("会社コード:" + companyDto.getCompanyCd().toString() + " 会社名:" + companyDto.getCoSyaMei() + " " + cnt.toString() + "件更新しました。");
				allCompanyCnt += cnt;
			}
			
			clog.info("全会社:" + Integer.valueOf(allCompanyCnt).toString() + "件更新しました。");
			
		}catch(Exception e){
			this.exceptionPrint(e);
		}
		
		clog.info("[executeTask]タスクのメイン処理を終了します。");
		
	}
	
	/**
	 * 顧客の年齢、仮生年月日、年代の更新を行う
	 * @param kokyakuDto
	 * @return
	 */
	private int updateKokyaku(KokyakuDto kokyakuDto){
		
		//更新が必要フラグ
		boolean updateFlg = false;
		
		//現在値の保存（変更があったかチェックするため）
		Integer kyaAgeOld = kokyakuDto.getKyaAge();
		Date kyaTempBirthdayOld = kokyakuDto.getKyaTempBirthday();
		String kyaNendaiOld = kokyakuDto.getKyaNendai();
		
		//年齢、仮生年月日、年代の更新
		kokyakuDto = this.kokyakuLogic.mathcKokyakuAge(kokyakuDto);
		
		//更新する値（nullの場合更新なし、null以外の場合更新する）
		Integer kyaAge = null;
		Date kyaTempBirthday = null;
		String kyaNendai = null;
		
		//年齢が変更されている場合
		if(kokyakuDto.getKyaAge() != null && !kokyakuDto.getKyaAge().equals(kyaAgeOld)){
			//更新が必要
			updateFlg = true;
			//更新する値に年齢を設定
			kyaAge = kokyakuDto.getKyaAge();
		}
		
		//仮生年月日が変更されている場合
		if(kokyakuDto.getKyaTempBirthday() != null && !kokyakuDto.getKyaTempBirthday().equals(kyaTempBirthdayOld)){
			//更新が必要
			updateFlg = true;
			//更新する値に仮生年月日を設定
			kyaTempBirthday = kokyakuDto.getKyaTempBirthday();
		}
		
		//年代が変更されている場合
		if(kokyakuDto.getKyaNendai() != null && !kokyakuDto.getKyaNendai().equals(kyaNendaiOld)){
			//更新が必要
			updateFlg = true;
			//更新する値に年代を設定
			kyaNendai = kokyakuDto.getKyaNendai();
		}
		
		//更新が必要な場合のみ更新を行う
		int cnt = 0;
		if(updateFlg){
			cnt += this.kokyakuDao.updateKokyakuAgeNendai(kokyakuDto.getCompanyCd(), kokyakuDto.getKokyakuCd(), kyaAge, kyaTempBirthday, kyaNendai, HmConst.BATCH_SYSTEM_USERID);
			//更新した場合ログを残す
			String log = "顧客データを更新しました。 会社コード:" + kokyakuDto.getCompanyCd().toString() + "、顧客コード:" + kokyakuDto.getKokyakuCd().toString() + "、更新件数:" + Integer.valueOf(cnt).toString() + "件 ";
			if(kyaAge != null){
				log += "[kya_age:" + kyaAgeOld + "→" + kyaAge + "] ";
			}
			if(kyaTempBirthday != null){
				log += "[kya_temp_birthday:" + kyaTempBirthdayOld + "→" + kyaTempBirthday + "] ";
			}
			if(kyaNendai != null){
				log += "[kya_nendai:" + kyaNendaiOld + "→" + kyaNendai + "] ";
			}
			clog.debug(log);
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
