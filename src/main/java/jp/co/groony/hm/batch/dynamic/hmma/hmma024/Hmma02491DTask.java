package jp.co.groony.hm.batch.dynamic.hmma.hmma024;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.GoodsDataTransitionDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dto.GoodsDataTransitionDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.apache.log4j.Logger;

import au.com.bytecode.opencsv.CSVWriter;


/**
 * 商品情報エクスポートタスク
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author T.Anzawa
*/
public class Hmma02491DTask extends HmDTask{

	//子クラス用のロガー
    private static Logger clog = Logger.getLogger(Hmma02491DTask.class);

    //処理結果ファイルのライター
	private BufferedWriter resultWriter;

    //会社コード（パラメータ）
    private Integer pCompanyCd;

    //店舗グループNO（パラメータ）
    private Integer pTenpoGroupNo;

    //キャンセル有無
	private boolean cancelFlg;

	//予期しない例外有無
	private boolean exceptionFlg;

	/**
	 * 商品データ移行管理TBL DAO
	 */
	private GoodsDataTransitionDao goodsDataTransitionDao;
//	/**
//	 * 商品TBL DAO
//	 */
//	private GoodsDao goodsDao;
	/**
	 * 商品詳細TBL DAO
	 */
	private GoodsDetailsDao goodsDetailsDao;
	/**
	 * 商品共通ロジック
	 */
	private GoodsLogic goodsLogic;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 */
	public Hmma02491DTask(String name) {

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

		clog.info("[executeTask]商品情報エクスポートタスクを開始します。---------------------------------------------");

		//初期化
		this.cancelFlg = false;
		this.exceptionFlg = false;

		//カウンタ
		int allcnt = 0;			//エクスポート予定件数
		int endcnt = 0;			//トータルエクスポート済み件数

		CSVWriter csvWriter = null;
		try{
			if(this.initProc()){	//タスク初期処理

				//エクスポート商品リストを取得
//				List<GoodsDto> goodsList = this.goodsDao.selByCompanyCd(this.pCompanyCd);
				List<GoodsDetailsDto> gdList = this.goodsDetailsDao.selectByTenpoGroupNoExp(this.pCompanyCd, this.pTenpoGroupNo);

				allcnt = gdList.size();
				writeResultFile("エクスポート予定件数 = " + allcnt + "件");
				this.goodsDataTransitionDao.updateExportAllcnt(this.pCompanyCd, new Integer(allcnt), HmConst.BATCH_SYSTEM_USERID);

				//エクスポートファイルを削除
				GrFile.del(this.goodsLogic.getExportFilePath(this.pCompanyCd));
				//エクスポートCSVファイルライターの生成
				csvWriter = new CSVWriter(new OutputStreamWriter(new FileOutputStream(this.goodsLogic.getExportFilePath(this.pCompanyCd)), "windows-31J"), ',');

				//////////////////////////////////////////////////////////////
        		// エクスポートループ
        		//////////////////////////////////////////////////////////////
		        for(GoodsDetailsDto gdDto : (List<GoodsDetailsDto>) gdList){

		        	//CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
		        	List<String> tmpLine = new ArrayList<String>();	//1行
		        	tmpLine.add(gdDto.getOfficeCd()!=null?gdDto.getOfficeCd().toString():null);							//1.オフィスコード[必須]
		        	if(this.isOutputItem(4)) tmpLine.add(gdDto.getOfName()); else tmpLine.add(null);					//2.オフィス名[任意]
		        	if(this.isOutputItem(7)) tmpLine.add(gdDto.getGdsSalesKbn()); else tmpLine.add(null);				//3.商品区分[任意]
		        	tmpLine.add(gdDto.getGdsPublicGoodsCd());															//4.商品コード[必須]
		        	if(this.isOutputItem(0)) tmpLine.add(gdDto.getGdsGoodsGroup()); else tmpLine.add(null);				//5.商品グループID[任意]
		        	if(this.isOutputItem(1)) tmpLine.add(gdDto.getGdsGoodsGroupName()); else tmpLine.add(null);			//6.商品グループ名称[任意]
		        	tmpLine.add(gdDto.getGdsGoodsName());																//7.商品名[必須]
		        	if(this.isOutputItem(2)) tmpLine.add(gdDto.getGdsGoodsNameKana()); else tmpLine.add(null);			//8.商品名フリガナ[任意]
		        	if(this.isOutputItem(3)) tmpLine.add(gdDto.getGddGoodsPrice()!=null?gdDto.getGddGoodsPrice().toString():null); else tmpLine.add(null);	//9.商品金額[任意]      	
		        	if(this.isOutputItem(8)) tmpLine.add(gdDto.getLiveMembersDispKbn()); else tmpLine.add(null);	    //10.LiveMembersへの表示[任意]
		        	if(this.isOutputItem(5)) tmpLine.add(gdDto.getGdsGoodsTaxCd()!=null?gdDto.getGdsGoodsTaxCd().toString():null); else tmpLine.add(null);	//11.消費税率[任意]
		        	if(this.isOutputItem(6)) tmpLine.add(gdDto.getGddGoodsCost()!=null?gdDto.getGddGoodsCost().toString():null); else tmpLine.add(null);	//12.商品原価[任意]
		        	

		        	//CSV出力
		        	csvWriter.writeNext((String[])tmpLine.toArray(new String[0]));

		        	endcnt += 1;

		        	if((0 != endcnt && 0 == endcnt%100) || (allcnt == endcnt) ){
			        	//エクスポート進捗を更新
		        		this.updExportProgress(allcnt, endcnt);
		        		writeResultFile("エクスポート中 ： " + endcnt + "件完了");
		        	}
		        }//ループエンド

			}else{
				this.cancelFlg = true;
			}

		}catch(Exception e){
			this.exceptionPrint(e);
			clog.error("[executeTask]予期しない例外発生[会社CD=" + this.pCompanyCd + "]");
			this.exceptionFlg = true;

		}finally{
			try{
				//タスク終了処理
				this.endProc();
			}catch(Exception e){
				this.exceptionPrint(e);
				clog.error("[executeTask]タスク終了処理で例外発生[会社CD=" + this.pCompanyCd + "]");
				this.exceptionFlg = true;
			}

			if(this.exceptionFlg){
				writeResultFile("商品情報エクスポート処理完了（予期しない例外）");
				clog.error("[executeTask]商品情報エクスポートタスクを終了します。（予期しない例外）--------------------------");
			}else if(this.cancelFlg){
				writeResultFile("商品情報エクスポート処理完了（キャンセル）");
				clog.warn("[executeTask]商品情報エクスポートタスクを終了します。（キャンセル）-------------------------------");
			}else{
				writeResultFile("商品情報エクスポート処理完了（正常）");
				clog.info("[executeTask]商品情報エクスポートタスクを終了します。（正常）-------------------------------------");
			}

			if(null != csvWriter){
				csvWriter.close();	//エクスポートCSVファイルのクローズ
			}
			if(null != this.resultWriter){
				this.resultWriter.close();	//処理結果ファイルのクローズ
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

		if(null == this.resultWriter){
			if(!GrFile.isExistFile( this.goodsLogic.getExportResultFilePath(this.pCompanyCd) )){
				//ディレクトリ生成
				GrFile.makeDirectory( this.getExportResultDirectoryPath(this.pCompanyCd) );
				//空ファイル生成
				GrFile.createFile( this.goodsLogic.getExportResultFilePath(this.pCompanyCd));
			}

			// 11/03/18 ootsubo ファイル作成と同期を取るよう修正
//			this.resultWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.goodsLogic.getExportResultFilePath(this.pCompanyCd)), "UTF-8"));
			this.resultWriter = GrFile.getBufferedWriter( this.goodsLogic.getExportResultFilePath(this.pCompanyCd), "UTF-8", true );
		}

		String now = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyy/MM/dd HH:mm:ss");

		this.resultWriter.write("[" + now + "]" + text);
		this.resultWriter.newLine();
		this.resultWriter.flush();
	}

	/**
	 * 商品情報エクスポート処理結果ディレクトリーパスの取得
	 * @throws IOException
	 */
	public String getExportResultDirectoryPath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.GOODS_FOLDER_NAME + File.separator +
			HmConst.GOODS_EXPORT_FOLDER_NAME + File.separator ;

		return ret;
	}


	/**
	 * 出力指示があるかどうか
	 * @param
	 * int index : 0から（0:商品ID,1:商品グループ名称・・）
	 *
	 */
	private boolean isOutputItem(final int index){

		//パラメータ２（出力指示フラグ文字列）から該当位置のフラグ文字を取得
		String outFlg = this.getDtParamString(2).substring(index, index+1);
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

		//タスクパラメータ１の会社コードを設定
		this.pCompanyCd = this.getDtParamInteger(1);

		//タスクパラメータ3の会社コードを設定
		this.pTenpoGroupNo = this.getDtParamInteger(3);

		writeResultFile("商品情報エクスポート処理開始");

		//商品情報移行管理レコードの取得
		GoodsDataTransitionDto gdtDto = this.goodsDataTransitionDao.selectById(this.pCompanyCd);

		//エクスポートステータスの更新
		if(HmConst.GOODS_IMPEXP_STS_INDICATE.equals(gdtDto.getGdtExportStatus())){
			//[処理指示]　→　[処理中]に更新
			this.goodsDataTransitionDao.updateExportStatus(this.pCompanyCd, HmConst.GOODS_IMPEXP_STS_IN, HmConst.BATCH_SYSTEM_USERID);
		}else{
			//[処理指示]でなければタスク終了（データ論理エラー）
			clog.error("[initProc]エクスポートステータス不正[" + gdtDto.getGdtExportStatus() + "]");
			return false;
		}

		clog.info("[initProc]商品情報エクスポートタスク初期処理完了[会社CD=" + this.pCompanyCd + "]" );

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

    	this.goodsDataTransitionDao.updateExportCnt(this.pCompanyCd, new Integer(endcnt), HmConst.BATCH_SYSTEM_USERID);
		this.goodsDataTransitionDao.updateExportPercent(this.pCompanyCd, per, HmConst.BATCH_SYSTEM_USERID);

		return;
	}

	/**
	 * タスク終了処理
	 * ※トランザクション
	 */
	public void endProc(){

		//エクスポートステータスの更新
		if(this.exceptionFlg){
			//[処理エラー]に更新
			this.goodsDataTransitionDao.updateExportStatus(this.pCompanyCd, HmConst.GOODS_IMPEXP_STS_ERR, HmConst.BATCH_SYSTEM_USERID);
		}else if(this.cancelFlg){
			//[処理キャンセル]に更新
			this.goodsDataTransitionDao.updateExportStatus(this.pCompanyCd, HmConst.GOODS_IMPEXP_STS_CANCEL, HmConst.BATCH_SYSTEM_USERID);
		}else{
			//[処理済み]に更新
			this.goodsDataTransitionDao.updateExportStatus(this.pCompanyCd, HmConst.GOODS_IMPEXP_STS_END, HmConst.BATCH_SYSTEM_USERID);
		}
		//進捗を100%に更新
		this.goodsDataTransitionDao.updateExportPercent(this.pCompanyCd, 100, HmConst.BATCH_SYSTEM_USERID);
		//エクスポート日時を更新
		this.goodsDataTransitionDao.updateExportDatetime(this.pCompanyCd, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID);

		clog.info("[endProc]商品情報エクスポートタスク終了処理完了[会社CD:" + this.pCompanyCd + "]" );

		return;
	}


	public void setGoodsDataTransitionDao(
			GoodsDataTransitionDao goodsDataTransitionDao) {
		this.goodsDataTransitionDao = goodsDataTransitionDao;
	}

	public void setGoodsLogic(GoodsLogic goodsLogic) {
		this.goodsLogic = goodsLogic;
	}

	public void setGoodsDetailsDao(GoodsDetailsDao goodsDetailsDao) {
		this.goodsDetailsDao = goodsDetailsDao;
	}

}