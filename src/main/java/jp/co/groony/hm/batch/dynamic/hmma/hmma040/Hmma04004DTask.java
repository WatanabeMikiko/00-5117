package jp.co.groony.hm.batch.dynamic.hmma.hmma040;

import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.EcSalesTemporaryDao;
import jp.co.groony.hm.dao.EcSalesTemporaryDataTransitionDao;
import jp.co.groony.hm.dao.EcSalesTemporaryDetailDao;
import jp.co.groony.hm.dto.EcSalesTemporaryDataTransition;
import jp.co.groony.hm.dto.EcSalesTemporaryDetailDto;
import jp.co.groony.hm.dto.EcSalesTemporaryDto;
import jp.co.groony.hm.logic.EcSalesTemporaryLogic;
import jp.co.groony.hm.logic.EcSalesTemporaryLogic.Status;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.apache.log4j.Logger;

import au.com.bytecode.opencsv.CSVWriter;

/**
 * 購入者一覧情報エクスポートタスク
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author T.Anzawa
*/
public class Hmma04004DTask extends HmDTask {

	//子クラス用のロガー
    private static Logger clog = Logger.getLogger(Hmma04004DTask.class);

    //処理結果ファイルのライター
	private BufferedWriter resultWriter;

    // 会社コード（パラメータ）
    private Integer pCompanyCd;

    // 出力チェックボックス値（パラメータ）
	private String pCheckOutPut;

	//オフィスコード（パラメータ）
	private Integer pOfficeCd;

	// 購入日（FROM）（パラメータ）
	private Timestamp pEcstSalesDateFrom;

	// 購入日（TO）（パラメータ）
	private Timestamp pEcstSalesDateTo;

	// ソートタイプ（パラメータ）
	private String pSortType;

    //キャンセル有無
	private boolean cancelFlg;

	//予期しない例外有無
	private boolean exceptionFlg;

	/**
	 * 購入者一覧データ移行管理TBL DAO
	 */
	private EcSalesTemporaryDataTransitionDao ecSalesTemporaryDataTransitionDao;
	/**
	 * ECサイトでの仮売上DAO
	 */
	public EcSalesTemporaryDao ecSalesTemporaryDao;

	/**
	 * ECサイトでの仮売上明細DAO
	 */
	public EcSalesTemporaryDetailDao ecSalesTemporaryDetailDao;

	public EcSalesTemporaryLogic ecSalesTemporaryLogic;

	public HmCommonLogic hmCommonLogic;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 */
	public Hmma04004DTask(String name) {

		//スレッド名称を設定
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

		clog.info("[executeTask]購入者一覧情報エクスポートタスクを開始します。---------------------------------------------");

		//初期化
		cancelFlg = false;
		exceptionFlg = false;

		CSVWriter csvWriter = null;
		try{
			if(initProc()){	//タスク初期処理

				//カウンタ
				int allcnt = 0;			//エクスポート予定件数
				int endcnt = 0;			//トータルエクスポート済み件数

				//エクスポートファイルを削除
				GrFile.del(ecSalesTemporaryLogic.getExportFilePath(pCompanyCd));

				//エクスポートCSVファイルライターの生成
				csvWriter = new CSVWriter(new OutputStreamWriter(new FileOutputStream(ecSalesTemporaryLogic.getExportFilePath(pCompanyCd)), "windows-31J"), ',');

				// 購入者一覧取得件数を取得
				allcnt = ecSalesTemporaryDao.selectOutPutCSVdataByKey(
						pCompanyCd,
						pOfficeCd,
						pEcstSalesDateFrom,
						pEcstSalesDateTo
						);

				writeResultFile("エクスポート予定件数 = " + allcnt + "件");
				ecSalesTemporaryDataTransitionDao.updateExportAllcnt(pCompanyCd, allcnt, HmConst.BATCH_SYSTEM_USERID);

				// CSVヘッダ出力
				List<String> header = new ArrayList<String>(); // ヘッダ行
				header.add("注文番号");
				header.add("購入日付");
				header.add("商品合計金額");
				header.add("送料");
				header.add("手数料");
				header.add("決済総額");
				header.add("決済方法");
				header.add("配送会社");
				header.add("購入商品");
				header.add("商品コード");
				header.add("商品名");
				header.add("単価");
				header.add("数量");
				header.add("合計金額");
				header.add("状態");
				if(isOutputItem(0)) {
					header.add("顧客名");
				}
				if(isOutputItem(1)) {
					header.add("顧客住所");
				}
				if(isOutputItem(2)) {
					header.add("電話番号１");
					header.add("電話番号２");
				}
				// ヘッダ出力
				csvWriter.writeNext((String[]) header.toArray(new String[0]));

				// 増加件数分データを取得する
				int breakLimit = 1000;
				for(int i = 0; i < allcnt; i = i + breakLimit) {

					// 購入者一覧リストを取得
					List<EcSalesTemporaryDto> ecstList = ecSalesTemporaryDao.selPageBySchKey(
							pCompanyCd,
							pEcstSalesDateFrom,
							pEcstSalesDateTo,
							null/*page.schEcstStatus*/,
							null/*page.schEcstKyaName*/,
							null/*page.schEcstNo*/,
							pOfficeCd,
							null/*page.schGoodsId*/,
							pSortType/*page.sortType04000*/,
							i/*page.dispCntFrom-1*/,
							breakLimit/*cntFrom*/);

					for(EcSalesTemporaryDto ecstItem : ecstList) {
						List<EcSalesTemporaryDetailDto> ecstdList = ecSalesTemporaryDetailDao.selectByEcstNo(ecstItem.getCompanyCd(), ecstItem.getOfficeCd(), ecstItem.getEcstNo());

						for(EcSalesTemporaryDetailDto ecstdlItem : ecstdList) {

							// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
							List<String> tmpLine = new ArrayList<String>(); // 1行

							tmpLine.add(ecstItem.getEcstNo().toString());				// 伝票番号
							tmpLine.add(ecstItem.getEcstSalesDate().toString());		// 購入日付
							tmpLine.add(ecstItem.getEcstSubtotal().toString());			// 商品合計金額
							tmpLine.add(ecstItem.getEcstPostage().toString());			// 送料
							tmpLine.add(ecstItem.getEcstFee().toString());				// 手数料
							tmpLine.add(ecstItem.getEcstTotal().toString());			// 決済総額
							tmpLine.add(ecstItem.getEcstMethodName());					// 決済方法
							tmpLine.add(ecstItem.getCspDeliveryCompanyName());			// 配送会社
							tmpLine.add(ecstdlItem.getEcstdGoodsName());				// 購入商品
							tmpLine.add(ecstdlItem.getEcstdPublicGoodsCd());			// 商品コード
							tmpLine.add(ecstdlItem.getEcstdGoodsName());				// 商品名
							tmpLine.add(ecstdlItem.getEcstdGoodsPrice().toString());	// 単価
							tmpLine.add(ecstdlItem.getEcstdAmount().toString());		// 数量
							tmpLine.add(ecstdlItem.getEcstdGoodsTotal().toString());	// 合計金額
							//状態
							String status = Status.getValueName(ecstItem.getEcstStatus());
							// 配送完了
							if (!HmConst.DELIVERY_COMPLETE.equals(ecstItem.getEcstStatus()) && ecstItem.isDeliveryCompleteFlg()) {
								status += " 配送完了";
							}
							// 売上計上
							if (ecstItem.isSalesAccountCompleteFlg()) {
								status += " 売上計上";
							}
							tmpLine.add(status);	// 状態

							if(isOutputItem(0)) {
								tmpLine.add(ecstItem.getEcstKyaNameSei()+ecstItem.getEcstKyaNameMei());
							}
							if(isOutputItem(1)) {
								String work = hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, ecstItem.getEcstKyaAddCd());
								String line = "〒" + ecstItem.getEcstKyaPostNo1() + " ";
								line = line + (work == null ? "" : work) + " ";
								line = line + ecstItem.getEcstKyaAddress1();
								line = line + (ecstItem.getEcstKyaAddress2() == null ? " " : ecstItem.getEcstKyaAddress2());
								line = line + (ecstItem.getEcstKyaAddress3() == null ? " " : ecstItem.getEcstKyaAddress3());
								tmpLine.add(line);
							}
							if(isOutputItem(2)) {
								tmpLine.add(ecstItem.getEcstKyaTel1() == null ? "" : ecstItem.getEcstKyaTel1());
								tmpLine.add(ecstItem.getEcstKyaMTel1() == null ? "" : ecstItem.getEcstKyaMTel1());
							}

							// CSV出力
							csvWriter.writeNext((String[]) tmpLine.toArray(new String[0]));

							endcnt += 1;

							if ((0 != endcnt && 0 == endcnt % breakLimit) || (allcnt == endcnt)) {
								// エクスポート進捗を更新
								updExportProgress(allcnt, endcnt);
								writeResultFile("エクスポート中 ： " + endcnt + "件完了");
							}
						}
					}
				}
			}else{
				cancelFlg = true;
			}

		}catch(Exception e){
			exceptionPrint(e);
			clog.error("[executeTask]予期しない例外発生[会社CD=" + pCompanyCd + "]");
			exceptionFlg = true;

		}finally{
			try{
				//タスク終了処理
				endProc();
			}catch(Exception e){
				exceptionPrint(e);
				clog.error("[executeTask]タスク終了処理で例外発生[会社CD=" + pCompanyCd + "]");
				exceptionFlg = true;
			}

			if(exceptionFlg){
				writeResultFile("購入者一覧情報エクスポート処理完了（予期しない例外）");
				clog.error("[executeTask]購入者一覧情報エクスポートタスクを終了します。（予期しない例外）--------------------------");
			}else if(cancelFlg){
				writeResultFile("購入者一覧情報エクスポート処理完了（キャンセル）");
				clog.warn("[executeTask]購入者一覧情報エクスポートタスクを終了します。（キャンセル）-------------------------------");
			}else{
				writeResultFile("購入者一覧情報エクスポート処理完了（正常）");
				clog.info("[executeTask]購入者一覧情報エクスポートタスクを終了します。（正常）-------------------------------------");
			}

			if(null != csvWriter){
				csvWriter.close();	//エクスポートCSVファイルのクローズ
			}
			if(null != resultWriter){
				resultWriter.close();	//処理結果ファイルのクローズ
			}
		}
		return true;
	}

	/**
	 * 処理結果ファイルの書き込み
	 * @throws IOException
	 * @throws FileNotFoundException
	 * @throws UnsupportedEncodingException
	 */
	private void writeResultFile(final String text) throws IOException{

		if(null == resultWriter){
			if(!GrFile.isExistFile(ecSalesTemporaryLogic.getExportResultFilePath(pCompanyCd))){
				//ディレクトリ生成
				GrFile.makeDirectory(ecSalesTemporaryLogic.getExportResultDirectoryPath(pCompanyCd));
				//空ファイル生成
				GrFile.createFile(ecSalesTemporaryLogic.getExportResultFilePath(pCompanyCd));
			}
			resultWriter = GrFile.getBufferedWriter(ecSalesTemporaryLogic.getExportResultFilePath(pCompanyCd), "UTF-8", true );
		}

		String now = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyy/MM/dd HH:mm:ss");

		resultWriter.write("[" + now + "]" + text);
		resultWriter.newLine();
		resultWriter.flush();
	}

	/**
	 * 出力指示があるかどうか
	 * @param
	 * int index : 0から（0:購入者名ID,1:購入者住所,3:購入者電話番号）
	 *
	 */
	private boolean isOutputItem(final int index){

		//パラメータ２（出力指示フラグ文字列）から該当位置のフラグ文字を取得
		String outFlg = pCheckOutPut.substring(index, index+1);
		if(outFlg.equals("1")){
			return true;	//"1"なら出力指示あり
		}else{
			return false;
		}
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

		// タスクパラメータ１の会社コードを設定
		pCompanyCd = getDtParamInteger(1);

		// タスクパラメータ２の出力対象を設定
		pCheckOutPut = getDtParamString(2);

		// タスクパラメータ3の店舗コードを設定
		pOfficeCd = getDtParamInteger(3);

		// タスクパラメータ４の購入日（FROM）を設定
		pEcstSalesDateFrom = getDtParamString(4) == null ? null : Timestamp.valueOf(getDtParamString(4));

		// タスクパラメータ５の購入日（TO）を設定
		pEcstSalesDateTo = getDtParamString(5) == null ? null : Timestamp.valueOf(getDtParamString(5));

		// タスクパラメータ６のソートタイプを設定
		pSortType = getDtParamString(6);

		writeResultFile("購入者一覧情報エクスポート処理開始");

		//購入者一覧情報移行管理レコードの取得
		EcSalesTemporaryDataTransition ecTransitionDto = ecSalesTemporaryDataTransitionDao.selectById(pCompanyCd);

		//エクスポートステータスの更新
		if(EcSalesTemporaryLogic.IMPEXP_STS_INDICATE.equals(ecTransitionDto.getEcstExportStatus())){
			//[処理指示]　→　[処理中]に更新
			ecSalesTemporaryDataTransitionDao.updateExportStatus(pCompanyCd, EcSalesTemporaryLogic.IMPEXP_STS_IN, HmConst.BATCH_SYSTEM_USERID);
		}else{
			//[処理指示]でなければタスク終了（データ論理エラー）
			clog.error("[initProc]エクスポートステータス不正[" + ecTransitionDto.getEcstExportStatus() + "]");
			return false;
		}

		clog.info("[initProc]購入者一覧情報エクスポートタスク初期処理完了[会社CD=" + pCompanyCd + "]" );

		return true;
	}

	/**
	 * 進捗更新（エクスポート済み件数、進捗(%)）
	 * ※トランザクション
	 */
	public void updExportProgress(final int allcnt, final int endcnt) {

		int per = 0;	//進捗(%)
    	if(0 != allcnt || 0 != endcnt){
    		//計算用に変換
    		BigDecimal bTotalCnt = new BigDecimal(allcnt);
    		BigDecimal bTotalExportEndCnt = new BigDecimal(endcnt);

    		BigDecimal bPer = ((bTotalExportEndCnt.multiply(new BigDecimal(100))).divide(bTotalCnt, BigDecimal.ROUND_HALF_UP));	//四捨五入
    		per = bPer.intValue();
    		if(100 == per){
    			per = 99;	//このタイミングでは100%にしない。ステータスを処理済みに更新するのと同じタイミングで100%にする。
    		}
    	}

    	ecSalesTemporaryDataTransitionDao.updateExportCnt(pCompanyCd, new Integer(endcnt), HmConst.BATCH_SYSTEM_USERID);
    	ecSalesTemporaryDataTransitionDao.updateExportPercent(pCompanyCd, per, HmConst.BATCH_SYSTEM_USERID);

		return;
	}

	/**
	 * タスク終了処理
	 * ※トランザクション
	 */
	public void endProc(){

		//エクスポートステータスの更新
		if(exceptionFlg){
			//[処理エラー]に更新
			ecSalesTemporaryDataTransitionDao.updateExportStatus(pCompanyCd, EcSalesTemporaryLogic.IMPEXP_STS_ERR, HmConst.BATCH_SYSTEM_USERID);
		}else if(cancelFlg){
			//[処理キャンセル]に更新
			ecSalesTemporaryDataTransitionDao.updateExportStatus(pCompanyCd, EcSalesTemporaryLogic.IMPEXP_STS_CANCEL, HmConst.BATCH_SYSTEM_USERID);
		}else{
			//[処理済み]に更新
			ecSalesTemporaryDataTransitionDao.updateExportStatus(pCompanyCd, EcSalesTemporaryLogic.IMPEXP_STS_END, HmConst.BATCH_SYSTEM_USERID);
		}
		//進捗を100%に更新
		ecSalesTemporaryDataTransitionDao.updateExportPercent(pCompanyCd, 100, HmConst.BATCH_SYSTEM_USERID);
		//エクスポート日時を更新
		ecSalesTemporaryDataTransitionDao.updateExportDatetime(pCompanyCd, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID);

		clog.info("[endProc]購入者一覧情報エクスポートタスク終了処理完了[会社CD:" + pCompanyCd + "]" );

		return;
	}

	/**
	 * @return ecSalesTemporaryDataTransitionDao
	 */
	public EcSalesTemporaryDataTransitionDao getEcSalesTemporaryDataTransitionDao() {
		return ecSalesTemporaryDataTransitionDao;
	}

	/**
	 * @param ecSalesTemporaryDataTransitionDao セットする ecSalesTemporaryDataTransitionDao
	 */
	public void setEcSalesTemporaryDataTransitionDao(EcSalesTemporaryDataTransitionDao ecSalesTemporaryDataTransitionDao) {
		this.ecSalesTemporaryDataTransitionDao = ecSalesTemporaryDataTransitionDao;
	}

	/**
	 * @return ecSalesTemporaryDao
	 */
	public EcSalesTemporaryDao getEcSalesTemporaryDao() {
		return ecSalesTemporaryDao;
	}

	/**
	 * @param ecSalesTemporaryDao セットする ecSalesTemporaryDao
	 */
	public void setEcSalesTemporaryDao(EcSalesTemporaryDao ecSalesTemporaryDao) {
		this.ecSalesTemporaryDao = ecSalesTemporaryDao;
	}

	/**
	 * @return ecSalesTemporaryDetailDao
	 */
	public EcSalesTemporaryDetailDao getEcSalesTemporaryDetailDao() {
		return ecSalesTemporaryDetailDao;
	}

	/**
	 * @param ecSalesTemporaryDetailDao セットする ecSalesTemporaryDetailDao
	 */
	public void setEcSalesTemporaryDetailDao(EcSalesTemporaryDetailDao ecSalesTemporaryDetailDao) {
		this.ecSalesTemporaryDetailDao = ecSalesTemporaryDetailDao;
	}

	/**
	 * @return ecSalesTemporaryLogic
	 */
	public EcSalesTemporaryLogic getEcSalesTemporaryLogic() {
		return ecSalesTemporaryLogic;
	}

	/**
	 * @param ecSalesTemporaryLogic セットする ecSalesTemporaryLogic
	 */
	public void setEcSalesTemporaryLogic(EcSalesTemporaryLogic ecSalesTemporaryLogic) {
		this.ecSalesTemporaryLogic = ecSalesTemporaryLogic;
	}
}