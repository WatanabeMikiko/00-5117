package jp.co.groony.hm.batch.statical.hmma.hmma017;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.sql.Timestamp;
import java.util.List;

import org.apache.log4j.Logger;
import org.seasar.extension.jdbc.JdbcManager;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.KokyakuMileageKokyakuGroupDao;
import jp.co.groony.hm.dao.KokyakuMileageMappingDao;
import jp.co.groony.hm.dao.KokyakuMileageMappingTempDao;
import jp.co.groony.hm.dao.KokyakuMileageSalesStaffTempDao;
import jp.co.groony.hm.dto.KokyakuMileageDto;
import jp.co.groony.hm.dto.KokyakuMileageMappingTempDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

/**
 * 顧客マイレージ紐付けバッチ
 *
 * @author kyoya
 */
public class Hmma017B1STask extends HmSTask {

	/**
	 * 子クラス用のロガー
	 */
	private static Logger clog = Logger.getLogger(Hmma017B1STask.class);

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public HmProp hmProp;

	/**
	 * 顧客マイレージマッピングテーブルDAO
	 */
	public KokyakuMileageMappingDao kokyakuMileageMappingDao;

	/**
	 * 顧客マイレージマッピングの一時テーブルDAO
	 */
	public KokyakuMileageMappingTempDao kokyakuMileageMappingTempDao;

	/**
	 * 顧客マイレージマッピング用スタッフ売上ワークテーブルDAO
	 */
	public KokyakuMileageSalesStaffTempDao kokyakuMileageSalesStaffTempDao;

	/**
	 * 顧客マイレージ顧客グループDao
	 */
	public KokyakuMileageKokyakuGroupDao kokyakuMileageKokyakuGroupDao;

	/**
	 * S2JDBC JdbcManager
	 */
	public JdbcManager jdbcManager;

	/**
	 * 顧客マイレージが登録されている会社CDリストを取得するSQL
	 */
	private static final String COMPANY_SELECT_SQL =
		"SELECT DISTINCT " +
			"company_cd " +
		"FROM " +
			"tenpo_group tg " +
		"WHERE " +
			"EXISTS ( " +
				"SELECT " +
					"* " +
				"FROM " +
					"kokyaku_mileage km " +
				"WHERE " +
					"km.tenpo_group_no = tg.tenpo_group_no " +
			") ";

	/**
	 * 顧客CDリストを取得するSQL
	 */
	private static final String KOKYAKU_SELECT_SQL =
		"SELECT " +
			"kokyaku_cd " +
		"FROM " +
			"kokyaku k " +
		"WHERE " +
			"company_cd = ? ";


	/**
	 * 顧客の会員番号を取得するSQL
	 */
	private static final String KOKYAKU_KAIIN_NO_SELECT_SQL =
		"SELECT " +
			"kya_kaiin_no " +
		"FROM " +
			"kokyaku k " +
		"WHERE " +
			"company_cd = ? " +
		"AND " +
			"kokyaku_cd = ? ";

	/**
	 * 会社・店舗グループ区分を指定し、該当する顧客マイレージを取得するSQL
	 */
	private static final String KOKYAKU_MILEAGE_SELECT_SQL =
		"SELECT " +
			"km.kya_mileage_no, " +
			"km.mileage_term, " +
			"km.tenpo_group_no, " +
			"km.km_sales_kbn, " +
			"km.km_sales_uri_s, " +
			"km.km_sales_uri_e, " +
			"km.km_come_count_s, " +
			"km.km_come_count_e, " +
			"EXISTS(SELECT * FROM kokyaku_mileage_kokyaku_group kmkg WHERE km.company_cd = kmkg.company_cd AND km.kya_mileage_no = kmkg.kya_mileage_no) AS kokyaku_group_exists " +
		"FROM " +
			"kokyaku_mileage km " +
		"INNER JOIN " +
			"tenpo_group tg " +
		"ON " +
			"tg.tenpo_group_no = km.tenpo_group_no " +
		"WHERE " +
			"km.company_cd = ? " +
			"AND tg.tenpo_group_kbn = ? " +
		"ORDER BY " +
			"km.tenpo_group_no ASC, km.mileage_priority ASC ";

	/**
	 * 売上高を取得するSQL
	 */
	private static final String SALES_URI_SELECT_SQL =
		"SELECT SUM(sad.sad_sale_proceeds) " +
		"FROM "+
			"sales s "+
		"INNER JOIN " +
			"sales_details sad " +
		"ON " +
			"sad.company_cd = s.company_cd " +
			"AND sad.sales_no = s.sales_no " +
			"AND sad.office_cd = s.office_cd " +
			"AND sad.sad_term_id = s.sal_term_id " +
		"INNER JOIN " +
			"kokyaku_mileage_sales_staff_temp kmsst " +
		"ON " +
			"kmsst.company_cd = s.company_cd "+
			"AND kmsst.office_cd = s.office_cd "+
			"AND kmsst.term_id = s.sal_term_id "+
			"AND kmsst.sales_no = s.sales_no "+
		"WHERE "+
			"s.sal_kaiin_no IS NOT NULL "+
			"AND ( "+
			" s.sal_kaiin_no = ? AND s.sal_kumikyaku_payer_kaiin_no IS NULL "+
			" OR s.sal_kumikyaku_payer_kaiin_no = ? " +
			") "+
			"AND s.sal_open_date BETWEEN CURRENT_DATE - ? AND CURRENT_DATE "+
			"AND s.sal_company_sales_flag = false "+
			"AND sad.sad_sales_kbn IN (?, ?) " +
			"AND s.company_cd = ? ";

	/**
	 * 来店数を取得するSQL
	 */
	private static final String COME_COUNT_SELECT_SQL =
		"SELECT SUM(sal_head_count) " +
		"FROM "+
			"sales s "+
		"INNER JOIN " +
			"kokyaku_mileage_sales_staff_temp kmsst " +
		"ON " +
			"kmsst.company_cd = s.company_cd "+
			"AND kmsst.office_cd = s.office_cd "+
			"AND kmsst.term_id = s.sal_term_id "+
			"AND kmsst.sales_no = s.sales_no "+
		"WHERE "+
			"s.sal_kaiin_no IS NOT NULL "+
			"AND s.sal_kaiin_no = ? "+
			"AND s.sal_open_date BETWEEN CURRENT_DATE - ? AND CURRENT_DATE "+
			"AND s.sal_company_sales_flag = false "+
			//"AND s.sal_returned_resheet_no = 0 "+
			"AND EXISTS " +
			"(" +
				"SELECT " +
					"1 " +
				"FROM " +
					"sales_details sad " +
				"WHERE " +
					"sad.company_cd = s.company_cd " +
					"AND sad.sales_no = s.sales_no " +
					"AND sad.office_cd = s.office_cd " +
					"AND sad.sad_term_id = s.sal_term_id " +
					"AND sad.sad_sales_kbn IN (?, ?) " +
			") " +
			"AND s.company_cd = ? ";

	/**
	 * 店舗グループNoでofficeを絞り込むSQL（個別店舗用）
	 */
	private static final String SALES_MARGE_WHERE_TENPO_GROUP_SQL =
		"AND EXISTS " +
		"( " +
			"SELECT " +
				"1 " +
			"FROM " +
				"tenpo_group_mapping tgm " +
			"WHERE "+
				"tgm.tenpo_group_no = ? " +
				"AND tgm.office_cd = s.office_cd " +
		") ";

	/**
	 * 既に顧客マイレージマッピングの一時テーブルにレコードが存在する店舗グループNo以外のofficeに絞り込むSQL（本店用）
	 */
	private static final String SALES_MARGE_WHERE_NOT_EXISTS_TENPO_GROUP_SQL =
		"AND NOT EXISTS " +
		"( " +
			"SELECT " +
				"1 " +
			"FROM " +
				"kokyaku_mileage_mapping_temp kmmt " +
			"INNER JOIN " +
				"kokyaku_mileage km " +
			"ON " +
				"km.kya_mileage_no = kmmt.kya_mileage_no " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"tgm.tenpo_group_no = km.tenpo_group_no " +
			"WHERE "+
				"kmmt.kokyaku_cd = ? " +
				"AND tgm.office_cd = s.office_cd " +
		") ";

	/**
	 * バッチ処理の実行
	 */
	public void executeTask() throws Exception{

		clog.info("[executeTask]タスクのメイン処理を開始します。");

		boolean wBootFlg = false;
		@SuppressWarnings("static-access")
		String wbootFilePath = this.hmProp.rPropStr("mileage.operation.wbootfile.path");

		// バッチの２重起動制御ファイルの確認
		if( true == GrFile.isExistFile( wbootFilePath ) ) {
			clog.error( "顧客マイレージ紐付バッチの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了" );
			wBootFlg = true;
			clog.info("[executeTask]タスクのメイン処理を終了します。");
			return;		//プロセス終了
		} else {
			//２重起動制御ファイルの生成
			Writer fw = new OutputStreamWriter( new FileOutputStream( wbootFilePath ), "UTF-8" );
			fw.write( GrDate.getSysDateTimeStr( "yyyy/MM/dd HH:mm" ) );
			fw.close();
			clog.info( "２重起動制御ファイル[" + wbootFilePath + "]を生成しました。" );
		}

		try {

			// 処理件数
			Integer cnt;

			clog.info("■■■■■マッピングテーブル全削除処理START■■■■■");

			// マッピング一時テーブルのレコードを全削除
			cnt = kokyakuMileageMappingTempDao.deleteAll();

			clog.info("■■■■■マッピングテーブル全削除処理END（削除件数" + cnt.toString() + "）■■■■■");

			clog.info("■■■■■スタッフ売上ワークテーブル全削除処理START■■■■■");

			// スタッフ売上ワークテーブルのレコードを全削除
			cnt = kokyakuMileageSalesStaffTempDao.deleteAll();

			clog.info("■■■■■スタッフ売上ワークテーブル全削除処理END（削除件数" + cnt.toString() + "）■■■■■");

			clog.info("■■■■■スタッフ売上ワークテーブル作成処理START■■■■■");

			// スタッフ売上ワークテーブルのレコードを登録
			cnt = kokyakuMileageSalesStaffTempDao.insertAllSelect(HmConst.BATCH_SYSTEM_USERID);

			clog.info("■■■■■スタッフ売上ワークテーブル作成処理END（登録件数" + cnt.toString() + "）■■■■■");

			clog.info("■■■■■マッピング一時テーブル登録処理START■■■■■");

			cnt = 0;

			// 現在のタイムスタンプを取得
			Timestamp now = GrDate.getSysTimestamp();

			// 顧客マイレージリスト(個別用/全店用)
			List<KokyakuMileageDto> mileageListOfTnepoGroupOne = null;
			List<KokyakuMileageDto> mileageListOfTnepoGroupAll = null;

			// 顧客マイレージマッピングの一時テーブルDTO(登録用)
			KokyakuMileageMappingTempDto kokyakuMileageMappingTempDto = new KokyakuMileageMappingTempDto();
			kokyakuMileageMappingTempDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
			kokyakuMileageMappingTempDto.setRegDate(now);
			kokyakuMileageMappingTempDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
			kokyakuMileageMappingTempDto.setUpdDate(now);

			// SQL文事前作成
			String salesMargeSalesUriTenpoSql = SALES_URI_SELECT_SQL + SALES_MARGE_WHERE_TENPO_GROUP_SQL;
			String salesMargeComeCountTenpoSql = COME_COUNT_SELECT_SQL + SALES_MARGE_WHERE_TENPO_GROUP_SQL;
			String salesMargeSalesUriAllSql = SALES_URI_SELECT_SQL + SALES_MARGE_WHERE_NOT_EXISTS_TENPO_GROUP_SQL;
			String salesMargeComeCountAllSql = COME_COUNT_SELECT_SQL + SALES_MARGE_WHERE_NOT_EXISTS_TENPO_GROUP_SQL;

			// 顧客マイレージが登録されている会社のリストを取得する。
			List<Integer> companyCdList = this.jdbcManager.selectBySql(Integer.class, COMPANY_SELECT_SQL).getResultList();

			for (Integer companyCd : companyCdList) {

				// 会社コードに紐付く顧客マイレージ（単独店舗）のリストを取得
				mileageListOfTnepoGroupOne = this.jdbcManager.selectBySql(
						KokyakuMileageDto.class,
						KOKYAKU_MILEAGE_SELECT_SQL,
						toParams(companyCd, HmConst.TENPO_GROUP_KBN_ONE)
						).getResultList();

				// 会社コードに紐付く顧客マイレージ（全店）のリストを取得
				mileageListOfTnepoGroupAll = this.jdbcManager.selectBySql(
						KokyakuMileageDto.class,
						KOKYAKU_MILEAGE_SELECT_SQL,
						toParams(companyCd, HmConst.TENPO_GROUP_KBN_ALL)
						).getResultList();

				// 会社内の顧客リストを取得する。（顧客マイレージリストの最大期間内にsalesのレコードが存在する顧客のみ）
				List<Integer> kokyakuCdList = this.jdbcManager.selectBySql(
						Integer.class,
						KOKYAKU_SELECT_SQL,
						toParams(companyCd)).getResultList();

				for (Integer kokyakuCd : kokyakuCdList) {

					// 会員番号を取得
					String kaiinNo = this.jdbcManager.selectBySql(String.class, KOKYAKU_KAIIN_NO_SELECT_SQL, toParams(companyCd, kokyakuCd)).getSingleResult();

					// 会員番号がnullの顧客は、salesの検索ができないので処理をスキップ。
					if (kaiinNo == null) {
						continue;
					}

					// 静的検索パラメータ設定
					Object[] paramsUri = new Object[7];
					Object[] paramsCome = new Object[6];
					paramsUri[0] = paramsUri[1] = paramsCome[0] = kaiinNo;

					// 顧客マイレージ（単独店舗）の中で条件に合致するレコードを検索し、顧客マイレージマッピングテーブルに登録する。
					if (mileageListOfTnepoGroupOne != null && !mileageListOfTnepoGroupOne.isEmpty()) {

						// 登録済み店舗グループNo
						Integer insertedTenpoGroupNo = null;

						for (KokyakuMileageDto mileage : mileageListOfTnepoGroupOne) {

							// 既に登録されている店舗グループの場合は処理をスキップ
							if (mileage.getTenpoGroupNo().equals(insertedTenpoGroupNo)) {
								continue;
							}

							// 動的検索パラメータ設定
							paramsUri[2] = paramsCome[1] = mileage.getMileageTerm();
							if (HmConst.GOODS_SALES_KBN_TECH.equals(mileage.getKmSalesKbn())) {
								paramsUri[3] = paramsUri[4] = paramsCome[2] = paramsCome[3] = HmConst.GOODS_SALES_KBN_TECH;
							}
							else if (HmConst.GOODS_SALES_KBN_SELL.equals(mileage.getKmSalesKbn())) {
								paramsUri[3] = paramsUri[4] = paramsCome[2] = paramsCome[3] = HmConst.GOODS_SALES_KBN_SELL;
							}
							else {
								paramsUri[3] = paramsCome[2] = HmConst.GOODS_SALES_KBN_TECH;
								paramsUri[4] = paramsCome[3] = HmConst.GOODS_SALES_KBN_SELL;
							}
							paramsUri[5] = paramsCome[4] = companyCd;
							paramsUri[6] = paramsCome[5] = mileage.getTenpoGroupNo();

							// 売上高判定
							boolean selesUriJudge = true;
							if (mileage.getKmSalesUriS() != null || mileage.getKmSalesUriE() != null) {

								// 売上高を取得
								Long salesUri = this.jdbcManager.selectBySql(Long.class, salesMargeSalesUriTenpoSql, paramsUri).getSingleResult();

								// 開始～終了に収まっているか判定
								selesUriJudge = between(salesUri, mileage.getKmSalesUriS(), mileage.getKmSalesUriE());
							}

							// 来店数判定（売上高判定がOKの場合のみ）
							boolean comeCountJudge = true;
							if (selesUriJudge) {
								if (mileage.getKmComeCountS() != null || mileage.getKmComeCountE() != null) {

									// 来店数を取得
									Integer comeCount = this.jdbcManager.selectBySql(Integer.class, salesMargeComeCountTenpoSql, paramsCome).getSingleResult();

									// 開始～終了に収まっているか判定
									comeCountJudge = between(comeCount, mileage.getKmComeCountS(), mileage.getKmComeCountE());
								}
							}

							//顧客グループ判定（売上高判定と来店数判定がOKの場合のみ）
							boolean kokyakuGroupJudge = true;
							if(selesUriJudge && comeCountJudge) {
								if(mileage.isKokyakuGroupExists()) {
									kokyakuGroupJudge = this.kokyakuMileageKokyakuGroupDao.selectExistsKyaMileageNoKokyakuCd(companyCd, mileage.getKyaMileageNo(), kokyakuCd);
								}
							}

							// 判定OKの場合
							if (selesUriJudge && comeCountJudge && kokyakuGroupJudge) {

								// 登録
								kokyakuMileageMappingTempDto.setKokyakuCd(kokyakuCd);
								kokyakuMileageMappingTempDto.setKyaMileageNo(mileage.getKyaMileageNo());
								kokyakuMileageMappingTempDto.setCompanyCd(companyCd);
								cnt += kokyakuMileageMappingTempDao.insert(kokyakuMileageMappingTempDto);

								// 登録済み店舗グループNoを更新
								insertedTenpoGroupNo = mileage.getTenpoGroupNo();
							}
						}
					}

					// 個別店舗グループの中でマイレージ登録されなかった店舗グループの値を集計し、
					// 全店グループの中で条件に合致するレコードを検索し、顧客マイレージマッピングテーブルに登録する。
					if (mileageListOfTnepoGroupAll != null && !mileageListOfTnepoGroupAll.isEmpty()) {

						for (KokyakuMileageDto mileage : mileageListOfTnepoGroupAll) {

							// 動的検索パラメータ設定
							paramsUri[2] = paramsCome[1] = mileage.getMileageTerm();
							if (HmConst.GOODS_SALES_KBN_TECH.equals(mileage.getKmSalesKbn())) {
								paramsUri[3] = paramsUri[4] = paramsCome[2] = paramsCome[3] = HmConst.GOODS_SALES_KBN_TECH;
							}
							else if (HmConst.GOODS_SALES_KBN_SELL.equals(mileage.getKmSalesKbn())) {
								paramsUri[3] = paramsUri[4] = paramsCome[2] = paramsCome[3] = HmConst.GOODS_SALES_KBN_SELL;
							}
							else {
								paramsUri[3] = paramsCome[2] = HmConst.GOODS_SALES_KBN_TECH;
								paramsUri[4] = paramsCome[3] = HmConst.GOODS_SALES_KBN_SELL;
							}
							paramsUri[5] = paramsCome[4] = companyCd;
							paramsUri[6] = paramsCome[5] = kokyakuCd;

							// 売上高判定
							boolean selesUriJudge = true;
							if (mileage.getKmSalesUriS() != null || mileage.getKmSalesUriE() != null) {

								// 売上高を取得
								Long salesUri = this.jdbcManager.selectBySql(Long.class, salesMargeSalesUriAllSql, paramsUri).getSingleResult();

								// 開始～終了に収まっているか判定
								selesUriJudge = between(salesUri, mileage.getKmSalesUriS(), mileage.getKmSalesUriE());
							}

							// 来店数判定（売上高判定がOKの場合のみ）
							boolean comeCountJudge = true;
							if (selesUriJudge) {
								if (mileage.getKmComeCountS() != null || mileage.getKmComeCountE() != null) {

									// 来店数を取得
									Integer comeCount = this.jdbcManager.selectBySql(Integer.class, salesMargeComeCountAllSql, paramsCome).getSingleResult();

									// 開始～終了に収まっているか判定
									comeCountJudge = between(comeCount, mileage.getKmComeCountS(), mileage.getKmComeCountE());
								}
							}

							//顧客グループ判定（売上高判定と来店数判定がOKの場合のみ）
							boolean kokyakuGroupJudge = true;
							if(selesUriJudge && comeCountJudge) {
								if(mileage.isKokyakuGroupExists()) {
									kokyakuGroupJudge = this.kokyakuMileageKokyakuGroupDao.selectExistsKyaMileageNoKokyakuCd(companyCd, mileage.getKyaMileageNo(), kokyakuCd);
								}
							}

							// 判定OKの場合
							if (selesUriJudge && comeCountJudge && kokyakuGroupJudge) {

								// 登録
								kokyakuMileageMappingTempDto.setKokyakuCd(kokyakuCd);
								kokyakuMileageMappingTempDto.setKyaMileageNo(mileage.getKyaMileageNo());
								kokyakuMileageMappingTempDto.setCompanyCd(companyCd);
								cnt += kokyakuMileageMappingTempDao.insert(kokyakuMileageMappingTempDto);

								break;
							}
						}
					}

					Thread.sleep(30);
				}
			}

			clog.info("■■■■■マッピング一時テーブル登録処理END（登録件数" + cnt.toString() + "）■■■■■");

			clog.info("■■■■■マッピングテーブルマージ処理START■■■■■");

			// 一時テーブルの内容を本テーブルにマージする
			Integer cntDelete = kokyakuMileageMappingDao.deleteNotExistsTempData();
			Integer cntInsert = kokyakuMileageMappingDao.insertNotExistsTempData(now);

			clog.info("■■■■■マッピングテーブルマージ処理END（削除件数" + cntDelete.toString() + "、登録件数" + cntInsert.toString() + "）■■■■■");

			// マッピング一時テーブルのレコードを全削除
			kokyakuMileageMappingTempDao.deleteAll();

			// スタッフ売上ワークテーブルのレコードを全削除
			kokyakuMileageSalesStaffTempDao.deleteAll();


		}catch(Exception e){
			this.exceptionPrint(e);
		} finally {
			//２重起動制御ファイルの削除
	        if(false == wBootFlg){
				try {
		    		clog.info("２重起動制御ファイルを削除開始。"+GrDate.getSysDateTimeStr( "yyyy/MM/dd HH:mm" ));
		    		GrFile.del(wbootFilePath);
		    		clog.info("２重起動制御ファイルを削除しました。");
				} catch (IOException e) {
					exceptionPrint(e);
				}
	        }
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。");

	}

	/**
	 * オブジェクト配列化
	 */
	private Object[] toParams(Object... param) {
		return param;
	}

	/**
	 * 範囲内判定
	 */
	private boolean between(Object value, Object from, Object to) {

		if (from == null && to == null) {
			return true;
		}

		Long pValue;
		if (value == null) {
			pValue = 0L;
		}
		else {
			pValue = Long.valueOf(value.toString());
		}

		if (from != null) {
			Long pFrom = Long.valueOf(from.toString());
			if (pValue < pFrom) {
				return false;
			}
		}

		if (to != null) {
			Long pTo = Long.valueOf(to.toString());
			if (pValue > pTo) {
				return false;
			}
		}

		return true;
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
