package jp.co.groony.hm.batch.statical.hmma.hmma021;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesDailySummaryTaskRecoveryParameterDao;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesDailySummaryTaskRecoveryParameterDto;
import jp.co.groony.hm.logic.SalesDailySummaryLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.apache.log4j.Logger;

/**
 * 売上集計(パーティショニング) リカバリー処理
 *
 * @author shirokawa
 */
public abstract class Hmma02103STask extends HmSTask {

	private static Logger clog = Logger.getLogger(Hmma02103STask.class);

	/**
	 * 売上集計バッチ制御 リカバリー処理のパラメータDAO
	 */
	public SalesDailySummaryTaskRecoveryParameterDao salesDailySummaryTaskRecoveryParameterDao;

	/**
	 * 営業所・店舗DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 売上集計(パーティショニング)作成ロジック
	 */
	public SalesDailySummaryLogic salesDailySummaryLogic;

    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();

	/**
	 * バッチ処理の実行
	 * @throws IOException
	 */
	public void executeTask() throws IOException {

		clog.info("■■■■■売上集計バッチSTART■■■■■");

		boolean wBootFlg = false;
		String wbootFilePath = hmProp.rPropStr( "sales.summary.wbootfile.path" );

   		// 売上集計バッチの２重起動制御ファイルの確認
		if( true == GrFile.isExistFile( wbootFilePath ) ) {
			clog.error( "売上集計バッチの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了" );
			wBootFlg = true;
			clog.info("■■■■■売上集計バッチEND■■■■■");
			return;		//プロセス終了
		} else {
			//２重起動制御ファイルの生成
				Writer fw = new OutputStreamWriter( new FileOutputStream( wbootFilePath ), "UTF-8" );
				fw.write( GrDate.getSysDateTimeStr( "yyyy/MM/dd HH:mm" ) );
				fw.close();
				clog.info( "２重起動制御ファイル[" + wbootFilePath + "]を生成しました。" );
		}

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		//初期化
		boolean exceptionFlg = false;

		try {
			// 売上集計(パーティショニング) リカバリー処理
			this.createSalesDailySummaryRecovery();

		} catch (Exception e) {
			this.exceptionPrint(e);
		} finally {

			if( exceptionFlg ) {
				clog.error("[executeTask]売上集計バッチを終了します。(予期しない例外)");
			} else {
				clog.info("[executeTask]売上集計バッチを終了します。(停止指示により正常終了)");
			}

	        //２重起動制御ファイルの削除
	        if(false == wBootFlg){
				try {
		    		GrFile.del(wbootFilePath);
		    		clog.info("２重起動制御ファイルを削除しました。");
				} catch (IOException e) {
					exceptionPrint(e);
				}
	        }
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
	}

	/**
	 * 売上集計(パーティショニング) リカバリー処理
	 */
	public void createSalesDailySummaryRecovery() throws Exception {

		clog.info("■■■■■売上集計 リカバリー処理START■■■■■");

		// パラメータ取得
		List<SalesDailySummaryTaskRecoveryParameterDto> parameterList = this.salesDailySummaryTaskRecoveryParameterDao
				.selectAll();

		for (SalesDailySummaryTaskRecoveryParameterDto parameter : parameterList) {

			List<OfficeDto> officeList;
			if (parameter.getCompanyCd() != null
					&& parameter.getOfficeCd() != null) {
				// 会社指定有り、店舗指定有り
				officeList = new ArrayList<OfficeDto>();
				OfficeDto office = this.officeDao.selectByCompanyCdOfficeCd(
						parameter.getCompanyCd(), parameter.getOfficeCd());
				if (office != null)
					officeList.add(office);
			} else if (parameter.getCompanyCd() != null
					&& parameter.getOfficeCd() == null) {
				// 会社指定有り、店舗指定無し
				officeList = this.officeDao.selectByCoCd(parameter
						.getCompanyCd());
			} else if (parameter.getCompanyCd() == null
					&& parameter.getOfficeCd() == null) {
				// 会社指定無し、店舗指定無し
				officeList = this.officeDao.selectAll();
			} else {
				// パラメータ不正
				officeList = new ArrayList<OfficeDto>();
				clog.warn("売上集計(パーティショニング) リカバリー処理:パラメータ不正 パラメータNO:"
						+ parameter.getParameterNo().toString());
			}

			for (OfficeDto office : officeList) {
				int cnt = this.salesDailySummaryLogic
						.insertSalesDailySummaryTask(office.getCompanyCd(),
								office.getOfficeCd(),
								parameter.getStartOpenDate(),
								parameter.getEndOpenDate(),
								HmConst.BATCH_SYSTEM_USERID,
								parameter.isRecoveryFlag());
				clog.debug("売上集計(パーティショニング)(リカバリー) " + "会社:"
						+ Integer.valueOf(office.getCompanyCd()).toString()
						+ " " + "店舗:"
						+ Integer.valueOf(office.getOfficeCd()).toString()
						+ " " + "インサート:" + Integer.valueOf(cnt).toString()
						+ "件");
			}

			// 未処理データ分の集計データを作成する
			List<Exception> exceptionList = this.salesDailySummaryLogic.create(
					parameter.getCompanyCd(), parameter.getOfficeCd(),
					parameter.getStartOpenDate(), parameter.getEndOpenDate(),
					HmConst.BATCH_SYSTEM_USERID);

			// エラーログ
			for (Exception exception : exceptionList) {
				this.exceptionPrint(exception);
			}

		}

		clog.info("■■■■■売上集計 リカバリー処理END■■■■■");
	}

	/**
	 * 例外ログ出力
	 */
	protected void exceptionPrint(Exception e) {
		clog.error("############################################################");
		clog.error(e);
		StackTraceElement elements[] = e.getStackTrace();
		for (int i = 0, n = elements.length; i < n; i++) {
			clog.error(elements[i].getFileName() + ":"
					+ elements[i].getLineNumber() + " ==> "
					+ elements[i].getMethodName() + "()");
		}
		clog.error("############################################################");
	}

}
