package jp.co.groony.hm.batch.statical.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.KokyakuMemberRankDao;
import jp.co.groony.hm.dao.MemberRankDownHistoryDao;
import jp.co.groony.hm.dto.CParamMastDto;

import org.apache.log4j.Logger;

/**
 * 会員ランクダウン バッチ
 * @author ikemoto
 */
public abstract class Hmma09004STask extends HmSTask {

	private static Logger clog = Logger.getLogger(Hmma09004STask.class);

	/**
	 * パラメータマスタ（会社単位）Dao
	 */
	public CParamMastDao cParamMastDao;

	/**
	 * 会員ランクと顧客の紐付けDao
	 */
	public KokyakuMemberRankDao kokyakuMemberRankDao;

	/**
	 * 会員ランクダウン履歴Dao
	 */
	public MemberRankDownHistoryDao memberRankDownHistoryDao;


	/**
	 * バッチ処理の実行
	 * @throws Exception
	 */
	public void executeTask() {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {
			this.rankDownMain();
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
	 * カスタマイズ対象の会社ごとに会員ランクダウン
	 * @throws InterruptedException
	 *
	 */
	public void rankDownMain() throws InterruptedException {
		clog.info("■■■■■会員ランクダウン START■■■■■");

		//1年前の履歴を削除
		this.deleteHistory();

		//会社単位で実行
		List<CParamMastDto> cParamMastDtoList = this.cParamMastDao.selectByParamCd(HmConst.CUSTOMIZE_MEMBER_RANK);
		if (cParamMastDtoList != null) {
			for (CParamMastDto cParamMastDto : cParamMastDtoList) {

				this.rankDown(cParamMastDto.getCompanyCd());
			}
		}

		clog.info("■■■■■会員ランクダウン END■■■■■");
	}

	/**
	 * 1年前の履歴を削除
	 */
	public void deleteHistory() {
		this.memberRankDownHistoryDao.deleteHistory();
	}

	/**
	 * ランクダウン
	 *
	 * @param companyCd
	 * @throws InterruptedException
	 */
	public void rankDown(Integer companyCd) throws InterruptedException {

		//ランクは有効期限が無いのにランクとの紐付けでは有効期間が設定されているものは、有効期間をnullで更新
		this.kokyakuMemberRankDao.updateRankLimitDateNull(companyCd);

		//対象を履歴に保存
		this.memberRankDownHistoryDao.insertRankDownHistory(companyCd);

		Thread.sleep(100);
		//有効期間が切れた顧客のランクダウン
		this.kokyakuMemberRankDao.updateRankDown(companyCd);

		Thread.sleep(100);
		//ランクダウンで現ランクより低ランクが無い顧客の会員ランク紐付けを削除
		this.kokyakuMemberRankDao.deleteRankDown(companyCd);

		Thread.sleep(100);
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
