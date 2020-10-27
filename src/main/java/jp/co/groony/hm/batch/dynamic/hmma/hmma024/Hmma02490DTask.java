package jp.co.groony.hm.batch.dynamic.hmma.hmma024;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

import org.apache.log4j.Logger;
import org.seasar.dao.NotSingleRowUpdatedRuntimeException;

import au.com.bytecode.opencsv.CSVReader;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDataTransitionDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.GoodsTaxDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.GoodsDataTransitionDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsTaxDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;


/**
 * 商品情報インポートタスク
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author T.Anzawa
*/
public class Hmma02490DTask extends HmDTask{

	//子クラス用のロガー
    private static Logger clog = Logger.getLogger(Hmma02490DTask.class);

    //処理結果ファイルのライター
	private BufferedWriter resultWriter;

    //会社コード（パラメータ）
    private Integer pCompanyCd;

    //店舗グループNO（パラメータ）
    private Integer pTenpoGroupNo;

    //文字コード（パラメータ）
    private String pImpCharset;

    //インポートタイプ（パラメータ）
    private String pImpType;

    // 商品項目との関連付けインデックス
    private String pColRefStr;

    //インポートエラー有無
	private boolean importErrFlg;

    //キャンセル有無
	private boolean cancelFlg;

	//予期しない例外有無
	private boolean exceptionFlg;

	//同一商品名があるためスキップした商品IDリスト（※スキップモード時のみ）
	private String skipidList = "";

	//デフォルトの作業時間
	private String defaultWorkingHours;

	/**
	 * システム共通ロジック(S2コンポーネント)
	 */
	private HmCommonLogic hmCommonLogic;
	/**
	 * 商品共通ロジック(S2コンポーネント)
	 */
	private GoodsLogic goodsLogic;
	/**
	 * 商品データ移行管理TBL DAO
	 */
	private GoodsDataTransitionDao goodsDataTransitionDao;
	/**
	 * 商品TBL DAO
	 */
	private GoodsDao goodsDao;
	/**
	 * 商品詳細TBL DAO
	 */
	private GoodsDetailsDao goodsDetailsDao;
	/**
	 * 店舗グループマッピングTBL DAO
	 */
	private TenpoGroupMappingDao tenpoGroupMappingDao;

	/**
	 * 商品グループ DAO
	 */
	private GoodsGroupDao goodsGroupDao;

	/**
	 * 商品個別消費税 DAO
	 */
	private GoodsTaxDao goodsTaxDao;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 */
	public Hmma02490DTask(String name) {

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

		clog.info("[executeTask]商品情報インポートタスクを開始します。---------------------------------------------");

		//初期化
		this.cancelFlg = false;
		this.exceptionFlg = false;
		this.importErrFlg = false;

		//カウンタ
		int allcnt = 0;		//インポート予定件数（CSVファイル行数）
		int endcnt = 0;		//処理済み件数（正常、エラー含むトータル処理件数）
		int errcnt = 0;		//処理エラー件数

		CSVReader csvReader = null;
		try{
			if(this.initProc()){	//タスク初期処理

				//インポートCSVファイルの行数を取得
				allcnt = GrFile.getTextLine(this.goodsLogic.getImportFilePath(this.pCompanyCd), this.pImpCharset);
				writeResultFile("予定件数 = " + String.valueOf(allcnt) + "件");
				this.goodsDataTransitionDao.updateImportAllcnt(this.pCompanyCd, Integer.valueOf(allcnt), HmConst.BATCH_SYSTEM_USERID);		//コミットでOK

				//インポートCSVファイルリーダーの生成
				csvReader = new CSVReader(new InputStreamReader(new FileInputStream(this.goodsLogic.getImportFilePath(this.pCompanyCd)), this.pImpCharset));

				//////////////////////////////////////////////////////////////
				// インポートループ
				//////////////////////////////////////////////////////////////
				String [] csvline;	//CSVの1行
				while (null != (csvline = csvReader.readNext())) {
					try{

						// 1レコードのカラム単位でリスト作成。
		            	List<String> goodsColumns = this.reOrderColumns(Arrays.asList( csvline ));

						//データチェック
						String valiMessage;
						if(null != (valiMessage = this.validateData(goodsColumns))){
			        		writeResultFile("データ不正[行番号=" + String.valueOf(endcnt+1) + "]" + valiMessage);
							this.importErrFlg = true;
							errcnt += 1;
							continue;
						}

						//レコード処理
						this.impotrGoodsRecode(goodsColumns,endcnt);

						//レコード処理後にエラーチェックを行う。
						if (this.importErrFlg == true){
							errcnt += 1;
							continue;
						}

		        	}catch(NotSingleRowUpdatedRuntimeException e){
						this.exceptionPrint(e);
						this.importErrFlg = true;
						errcnt += 1;
						clog.error("[executeTask]排他制御エラー[行番号=" + endcnt+1 + "]");
		        		continue;
		        	}catch(Exception e){
						this.exceptionPrint(e);
						this.importErrFlg = true;
						errcnt += 1;
						clog.error("[executeTask]予期しない例外発生のためスキップ[行番号=" + endcnt+1 + "]");
		        		continue;
		        	}finally{
		        		endcnt++;
			        	if((0 != endcnt && 0 == endcnt%100) || (allcnt == endcnt) ){
				        	//進捗を更新
			        		this.updImportProgress(allcnt, endcnt, errcnt);
			        		writeResultFile("進捗 ： " + endcnt + "件完了（内" + String.valueOf(errcnt) + "件エラー）");
			        	}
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

			if(HmConst.GOODS_IMPORTTYPE_NOTOVERWRITE.equals(this.pImpType) && GrStr.isBlank( skipidList ) == false){
				writeResultFile("同一商品名ありのためスキップ[商品ID=" + this.skipidList + "]");
			}

			if(this.exceptionFlg){
				writeResultFile("商品情報インポート処理完了（予期しない例外）");
				clog.error("[executeTask]商品情報インポートタスクを終了します。（予期しない例外）--------------------------");
			}else if(this.cancelFlg){
				writeResultFile("商品情報インポート処理完了（キャンセル）");
				clog.warn("[executeTask]商品情報インポートタスクを終了します。（キャンセル）-------------------------------");
			}else if(this.importErrFlg){
				writeResultFile("商品情報インポート処理完了（エラーあり）");
				clog.warn("[executeTask]商品情報インポートタスクを終了します。（エラーあり）---------------------------");
			}else{
				writeResultFile("商品情報インポート処理完了（正常）");
				clog.info("[executeTask]アンケート通知メール配信タスクを終了します。（正常）-------------------------------------");
			}

			if(null != csvReader){
				csvReader.close();	//インポートCSVファイルのクローズ
			}
			if(null != this.resultWriter){
				this.resultWriter.close();	//処理結果ファイルのクローズ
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

		//タスクパラメータを設定
		this.pCompanyCd = this.getDtParamInteger(1);
		this.pImpCharset = this.getDtParamString(2);
		this.pImpType = this.getDtParamString(3);
		this.pTenpoGroupNo = this.getDtParamInteger(4);
		this.pColRefStr = this.getDtParamString(7);

		writeResultFile("商品情報インポート処理開始[" + this.pImpCharset + "," + this.hmCommonLogic.getItemName(HmConst.HCD_GOODS_IMPORT_TYPE, this.pImpType) + "]");

		//デフォルトの作業時間を作成する
		int defaultMinute = GrNumeric.n2z(this.hmCommonLogic.getIntegerParam(this.pCompanyCd, null, HmConst.RESEVATION_DEFAULT_MINUTE));
		if(defaultMinute <= 0)defaultMinute = 30;
		this.defaultWorkingHours = GrDate.timestampToStr(GrDate.addMinuteTimestamp(GrDate.strToTimestamp("00:00", "HH:mm"), defaultMinute), "HH:mm");

		//商品情報移行管理レコードの取得
		GoodsDataTransitionDto gdtDto = this.goodsDataTransitionDao.selectById(this.pCompanyCd);

		//インポートステータスの更新
		if(HmConst.GOODS_IMPEXP_STS_INDICATE.equals(gdtDto.getGdtImportStatus())){
			//[処理指示]　→　[処理中]に更新
			this.goodsDataTransitionDao.updateImportStatus(this.pCompanyCd, HmConst.GOODS_IMPEXP_STS_IN, HmConst.BATCH_SYSTEM_USERID);
		}else{
			//[処理指示]でなければタスク終了（データ論理エラー）
			clog.error("[initProc]インポートステータス不正[" + gdtDto.getGdtImportStatus() + "]");
			return false;
		}

		clog.info("[initProc]商品情報インポートタスク初期処理完了[会社CD=" + this.pCompanyCd + "]" );

		return true;
	}

	/**
	 * 商品項目の関連付けにより項目の並び順を変える
	 *
	 * @param goodsColumns
	 * @param colRefStr
	 * @return
	 */
	private List<String> reOrderColumns(List<String> goodsColumns) {

		List<String> bufList = new ArrayList<String>();

		String[] colNum = this.pColRefStr.split(",");
		Integer idx = null;

        // 商品区分
		if (!GrStr.isBlank(colNum[0])) {
			idx = new Integer(colNum[0]);
			bufList.add(GrStr.zenkakuToHankaku(goodsColumns.get(idx)));
		} else {
			bufList.add("");
		}

		// 商品名
		if (!GrStr.isBlank(colNum[1])) {
			idx = new Integer(colNum[1]);
			bufList.add(GrStr.cnvZenkaku(goodsColumns.get(idx)));
		} else {
			bufList.add("");
		}

		// 商品名（フリガナ）
		if (!GrStr.isBlank(colNum[2])) {
			idx = new Integer(colNum[2]);
			bufList.add(GrStr.cnvZenkaku(goodsColumns.get(idx)));
		} else {
			bufList.add("");
		}

		// 商品グループID
		if (!GrStr.isBlank(colNum[3])) {
			idx = new Integer(colNum[3]);
			bufList.add(GrStr.zenkakuToHankaku(goodsColumns.get(idx)));
		} else {
			bufList.add("");
		}

		// 商品金額
		if (!GrStr.isBlank(colNum[4])) {
            try {
    			idx = new Integer(colNum[4]);
    			bufList.add(goodsColumns.get(idx));
            } catch (NumberFormatException e){
            	bufList.add("");
            }
		} else {
			bufList.add("");
		}

		// 帳票区分
		if (!GrStr.isBlank(colNum[5])) {
			idx = new Integer(colNum[5]);
			bufList.add(GrStr.zenkakuToHankaku(goodsColumns.get(idx)));
		} else {
			bufList.add("");
		}

		// 作業時間
		if (!GrStr.isBlank(colNum[6])) {
			idx = new Integer(colNum[6]);
			bufList.add(GrStr.zenkakuToHankaku(goodsColumns.get(idx)));
		} else {
			bufList.add("");
		}

		// LiveMembersへの表示
		if (!GrStr.isBlank(colNum[7])) {
			idx = new Integer(colNum[7]);
			bufList.add(GrStr.zenkakuToHankaku(goodsColumns.get(idx)));
		} else {
			bufList.add("");
		}

		// 商品個別消費税コード
		if (!GrStr.isBlank(colNum[8])) {
			idx = new Integer(colNum[8]);
			bufList.add(GrStr.zenkakuToHankaku(goodsColumns.get(idx)));
		} else {
			bufList.add("");
		}

		// 商品原価
		if (!GrStr.isBlank(colNum[9])) {
            try {
    			idx = new Integer(colNum[9]);
    			bufList.add(goodsColumns.get(idx));
            } catch (NumberFormatException e){
            	bufList.add("");
            }
		} else {
			bufList.add("");
		}

		return bufList;
	}

	/**
	 * データチェック
	 * @return
	 * 		エラーなし : null
	 * 		エラーあり : エラーメッセージ文字列
	 * @throws IOException
	 */
	private String validateData(List<String> goodsColumns) throws IOException{

		String retMessage = "";
		int idx = 1;

		if(10 != goodsColumns.size()){
			return retMessage += "{項目数不正}";
		}

		for( String columnData : goodsColumns ) {

			// 書式チェック(全角+全角・半角スペース)
			boolean isZenkakuAllSpace = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_ZENKAKU_ALL_SPACE );
			// 書式チェック(全角カタカナ+全角半角スペース+全角数字)
			boolean isZenkakuKatakanaSuji = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_ZENKAKU_KATAKANA_SUJI );
			// 書式チェック(半角数字)
			boolean isHankakuSuji = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_HNKAKU_SUJI );

			columnData = false == GrStr.isBlank( columnData ) ? columnData : null;


			switch( idx ) {

			// 1.商品区分
			case 1:
				// 存在チェック(汎用マスタ)
				if( false == this.isRealizeHanyou( HmConst.HCD_GOODS_SALES_KBN, columnData ) ) {
					// エラー
					retMessage += "{商品区分：データ不正}";
				}
				break;

			// 2.商品名
			case 2:
				// 書式チェック(全角+全角・半角スペース)
				if( false == isZenkakuAllSpace && null != columnData ) {
					// エラー
					retMessage += "{商品名：書式エラー}";
				}
				break;

			// 3.商品名（フリガナ）
			case 3:
				// 書式チェック(全角+全角・半角スペース)
				if( false == isZenkakuKatakanaSuji ) {
					// エラー
					retMessage += "{商品名（フリガナ）：書式エラー}";
				}
				break;

			// 4.商品グループID
			case 4:
				// 存在チェック(商品グループ)
				if( false == this.isRealizeGoodsGroup( columnData ) ) {
					// エラー
					retMessage += "{商品グループID：データ不正}";
				}
				break;

			// 5.商品金額
			case 5:
				// 書式チェック(半角数字)
				if( null != columnData && false == isHankakuSuji ) {
					retMessage += "{商品金額：書式エラー}";
				}
				// 桁数チェック(最大6桁)
				if( null != columnData && columnData.length() > 6 ) {
					retMessage += "{商品金額：桁数エラー(最大6桁)}";
				}
				break;

			// 6.帳票区分
			case 6:
				// 存在チェック(汎用マスタ)
				if( false == this.isRealizeHanyou( HmConst.HCD_GDS_REPORT_KBN, columnData ) ) {
					// エラー
					retMessage += "{帳票区分：データ不正}";
				}
				break;

			// 7.作業時間
			case 7:
				// 書式チェック(時刻型)
				if( null != columnData && null == GrDate.strToTime( columnData, "HH:mm" ) ) {
					retMessage += "{作業時間：書式エラー}";
				}else if(null != columnData && GrDate.addDate(GrDate.strToTimestamp("00:00", "HH:mm"), 1).compareTo(GrDate.strToTimestamp(columnData, "HH:mm")) <= 0){
					retMessage += "{作業時間：24時間以上}";
				}
				break;

			// 8.LiveMembersへの表示
			case 8:
				// 書式チェック(半角数字)
				if( false == isHankakuSuji ) {
					retMessage += "{LiveMembersへの表示 ：書式エラー}";
				}
				break;

			// 9.消費税率
			case 9:
				// 書式チェック(半角数字)
				if( null != columnData && false == isHankakuSuji ) {
					retMessage += "{消費税率 ：書式エラー}";
				}
				// 存在チェック
				if( null != columnData && false == isRealizeGoodsTax(columnData)) {
					retMessage += "{消費税率 ：データ不正}";
				}
				break;

			// 10.商品原価
			case 10:
				// 書式チェック(半角数字)
				if( null != columnData && false == isHankakuSuji ) {
					retMessage += "{商品原価：書式エラー}";
				}
				// 桁数チェック(最大6桁)
				if( null != columnData && columnData.length() > 6 ) {
					retMessage += "{商品原価：桁数エラー(最大6桁)}";
				}
				break;
			}

			idx++;
		}

		if(GrStr.isBlank(retMessage)) return null; else return retMessage;
	}

	/**
	 * 汎用マスタデータの存在チェック
	 * @param hanyouCd
	 * @param itemCd
	 * @return
	 */
	private boolean isRealizeHanyou( String hanyouCd, String itemCd ) {

		HanyouMastDto hanyouMastDto =
			this.hmCommonLogic.hanyouMastDao.selectByPKey( hanyouCd, itemCd );
		if( null != hanyouMastDto ) {
			// 存在する場合
			return true;
		}

		return false;
	}

	/**
	 * 商品グループIDの存在チェック
	 * @param hanyouCd
	 * @param itemCd
	 * @return
	 */
	private boolean isRealizeGoodsGroup( String goodsGroup ) {

		GoodsGroupDto goodsGroupDto = this.goodsGroupDao.selectById( this.pCompanyCd, goodsGroup );
		if( null != goodsGroupDto ) {
			// 存在する場合
			return true;
		}

		return false;
	}

	/**
	 * 商品個別消費税IDの存在チェック
	 * @param goodsTax
	 * @return
	 */
	private boolean isRealizeGoodsTax( String goodsTaxCd ) {

		if(!GrStr.isBlank(goodsTaxCd)) {
			GoodsTaxDto GoodsTaxDto = this.goodsTaxDao.selectById( Integer.parseInt(goodsTaxCd), this.pCompanyCd );
			if( null != GoodsTaxDto ) {
				// 存在する場合
				return true;
			}
		}

		return false;
	}

	/**
	 * 商品インポート処理(1行）
	 * @param goodsColumns
	 * @param endcnt
	 * ※トランザクション
	 * @throws IOException
	 */
	public void impotrGoodsRecode(List<String> goodsColumns, int endcnt) throws IOException,NotSingleRowUpdatedRuntimeException{

		//CSV情報の設定
		String salesKbn = goodsColumns.get(0);			//商品区分
		String goodsName = goodsColumns.get(1);			//商品名
		String goodsNameKana = goodsColumns.get(2);		//フリガナ
		String goodsGroup = goodsColumns.get(3);		//商品グループ
		String goodsPrice = goodsColumns.get(4);		//商品金額
		String reportKbn = goodsColumns.get(5);			//帳票区分
		String workingHours = goodsColumns.get(6);		//作業時間
		String serviceDispKbn = goodsColumns.get(7);	//LiveMembers表示設定フラグ（0：一括、1：店舗ごと）
		String goodsTaxCd = goodsColumns.get(8);		//商品個別消費税コード
		String goodsCost = goodsColumns.get(9);			//商品原価

		if (HmConst.GOODS_SALES_KBN_TECH.equals(salesKbn)) {
			if (GrStr.isBlank(workingHours) ) {
				//workingHours = "01:00";
				workingHours = this.defaultWorkingHours;
	    		writeResultFile("データ変更[行番号=" + String.valueOf(endcnt+1) + "]技術商品の作業時間が未設定。" + workingHours + "を設定。");
			}else{
				Calendar cal = GrDate.cnvTimestamp2Calendar(GrDate.strToTimestamp(workingHours, "HH:mm"));
				int workingHoursMinutes = ((cal.get(Calendar.HOUR_OF_DAY) * 60) + cal.get(Calendar.MINUTE));
				if(workingHoursMinutes <= 0){
					workingHours = this.defaultWorkingHours;
					writeResultFile("データ変更[行番号=" + String.valueOf(endcnt+1) + "]技術商品の作業時間が0分。" + workingHours + "を設定。");
				}
			}
		} else if (HmConst.GOODS_SALES_KBN_SELL.equals(salesKbn)) {
			if (!GrStr.isBlank(workingHours) ) {
				workingHours = null;
	    		writeResultFile("データ変更[行番号=" + String.valueOf(endcnt+1) + "]店販商品に作業時間を設定。未設定に変更。");
			}
		}

		GoodsDto goodsDto = this.goodsDao.selByGoodsName(this.pCompanyCd, goodsName);
		if(null == goodsDto){
			//登録処理
			GoodsDto goodsDto4Ins = new GoodsDto();
			goodsDto4Ins.setCompanyCd(this.pCompanyCd);									//会社コード
			goodsDto4Ins.setGdsGoodsId("0-0-" + this.goodsDao.getNextvalGoodsIdSeq());	//商品ＩＤ生成セット（オフィスコード:0+"-"+端末ID:0+"-"+シリアル）
			goodsDto4Ins.setGdsGoodsGroup(goodsGroup);									//商品グループ
			goodsDto4Ins.setGdsGoodsName(goodsName);									//商品名
			goodsDto4Ins.setGdsTicketKbn(HmConst.GDS_TICKET_KBN_NOT_TICKET);			//チケット（回数券）区分
			if(!GrStr.isBlank(goodsNameKana)){
				goodsDto4Ins.setGdsGoodsNameKana(goodsNameKana);						//フリガナ
				goodsDto4Ins.setGdsGoodsKashira(goodsNameKana.substring(0,1));			//頭文字
			}

			goodsDto4Ins.setGdsGoodsPriceFlg(HmConst.REGISTER_ALL);						//商品金額フラグ（0：一括、1：店舗ごと）
			goodsDto4Ins.setGdsPointFlg(HmConst.REGISTER_ALL);							//ポイントフラグ（0：一括、1：店舗ごと）

			goodsDto4Ins.setGdsSalesKbn( salesKbn );									//商品区分
			goodsDto4Ins.setGdsReportKbn( reportKbn );									//帳票区分
			try {
				int serviceDispKbnInt = Integer.valueOf( serviceDispKbn );
				goodsDto4Ins.setGdsServiceDispKbn( serviceDispKbnInt == 1 ? true : false );	//LiveMembers表示設定フラグ（0：一括、1：店舗ごと）
			} catch( NumberFormatException e ) {
				goodsDto4Ins.setGdsServiceDispKbn( false );
			}
			goodsDto4Ins.setTenpoGroupNo(this.pTenpoGroupNo);							//店舗グループ
			//登録ユーザ,登録日付,更新ユーザ,更新日付
			goodsDto4Ins.setSysInfo(
					HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp());
			if(this.isRealizeGoodsTax(goodsTaxCd)){
				goodsDto4Ins.setGdsGoodsTaxCd( Integer.parseInt(goodsTaxCd) );
			}

			//登録
			this.goodsDao.insert(goodsDto4Ins);

			List<TenpoGroupMappingDto> tgmList =
				this.tenpoGroupMappingDao.selectByTenpoGroupNo(goodsDto4Ins.getTenpoGroupNo());

			for (TenpoGroupMappingDto tgmDao : tgmList) {

				GoodsDetailsDto goodsDetailsDto4Ins = new GoodsDetailsDto();
				goodsDetailsDto4Ins.setCompanyCd(this.pCompanyCd);					//会社コード
				goodsDetailsDto4Ins.setGddGoodsId(goodsDto4Ins.getGdsGoodsId());	//商品ID
				goodsDetailsDto4Ins.setOfficeCd(tgmDao.getOfficeCd());				//店舗コード
				goodsDetailsDto4Ins.setGddGoodsPrice(new Integer(goodsPrice));		//商品金額
				goodsDetailsDto4Ins.setGddPriceInputFlg(false);						//価格入力フラグ(ture:価格入力,false:価格固定)
				goodsDetailsDto4Ins.setGddPointKbn(HmConst.GOODS_POINTKBN_NO);		//ポイント区分
				goodsDetailsDto4Ins.setWorkingHours( GrDate.strToTimestamp( workingHours, "HH:mm" ));	//作業時間
				if(!GrStr.isBlank(goodsCost)){
					goodsDetailsDto4Ins.setGddGoodsCost(new Integer(goodsCost));		//商品原価
				}
				//登録ユーザ,登録日付,更新ユーザ,更新日付
				goodsDetailsDto4Ins.setSysInfo(
						HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp());
				//登録
				this.goodsDetailsDao.insert(goodsDetailsDto4Ins);
			}

		}else{
			//インポート区分が「上書き」の場合は更新。
			if(HmConst.IMPORT_TYPE_OVERWRITE.equals(this.pImpType)){
				GoodsGroupDto goodsGroupDto = this.goodsGroupDao.selectById(this.pCompanyCd, goodsGroup);

				//指定店舗グループ、商品、商品グループの店舗グループが異なる場合、更新を行わない。
				if(this.pTenpoGroupNo.equals(goodsDto.getTenpoGroupNo())
						&& this.pTenpoGroupNo.equals(goodsGroupDto.getTenpoGroupNo())){

					goodsDto.setCompanyCd(this.pCompanyCd);							//会社コード
					goodsDto.setGdsGoodsGroup(goodsGroup);							//商品グループ
					goodsDto.setGdsGoodsName(goodsName);							//商品金額
					goodsDto.setGdsTicketKbn(HmConst.GDS_TICKET_KBN_NOT_TICKET);	//チケット（回数券）区分
					if(!GrStr.isBlank(goodsNameKana)){
						goodsDto.setGdsGoodsNameKana(goodsNameKana);				//フリガナ
						goodsDto.setGdsGoodsKashira(goodsNameKana.substring(0,1));	//頭文字
					}

					goodsDto.setGdsGoodsPriceFlg(HmConst.REGISTER_ALL);				//商品金額フラグ（0：一括、1：店舗ごと）
					goodsDto.setGdsPointFlg(HmConst.REGISTER_ALL);					//ポイントフラグ（0：一括、1：店舗ごと）

					goodsDto.setGdsSalesKbn( salesKbn );							//商品区分
					goodsDto.setGdsReportKbn( reportKbn );							//帳票区分
					try {
						int serviceDispKbnInt = Integer.valueOf( serviceDispKbn );
						goodsDto.setGdsServiceDispKbn( serviceDispKbnInt == 1 ? true : false );	////LiveMembers表示設定フラグ（0：一括、1：店舗ごと）
					} catch( NumberFormatException e ) {
						goodsDto.setGdsServiceDispKbn( false );
					}

					goodsDto.setTenpoGroupNo(this.pTenpoGroupNo);					//店舗グループ
					goodsDto.setUpdUser( HmConst.BATCH_SYSTEM_USERID );				//更新ユーザ

					if(this.isRealizeGoodsTax(goodsTaxCd)){
						goodsDto.setGdsGoodsTaxCd( Integer.parseInt(goodsTaxCd) );	//商品個別消費税コード
					}

					//更新（排他制御エラーは上位でキャッチ）
					this.goodsDao.update(goodsDto);

					List<GoodsDetailsDto> gdList =
						goodsDetailsDao.selectByTenpoGroupNo2(
								this.pCompanyCd, goodsDto.getGdsGoodsId(), goodsDto.getTenpoGroupNo());
					for (GoodsDetailsDto goodsDetailsDto4Upd : gdList) {

						goodsDetailsDto4Upd.setGddGoodsPrice(new Integer(goodsPrice));		//商品金額
						goodsDetailsDto4Upd.setGddPriceInputFlg(false);						//価格入力フラグ(ture:価格入力,false:価格固定)
						goodsDetailsDto4Upd.setGddManualPoint(null);						//手動設定ポイント
						goodsDetailsDto4Upd.setGddPointKbn(HmConst.GOODS_POINTKBN_NO);		//ポイント区分
						goodsDetailsDto4Upd.setWorkingHours( GrDate.strToTimestamp( workingHours, "HH:mm" ));	//作業時間
						if(!GrStr.isBlank(goodsCost)){
							goodsDetailsDto4Upd.setGddGoodsCost(new Integer(goodsCost));		//商品原価
						}
						if (GrStr.isBlank(goodsNameKana)) {
							/*
							 * なぜフリガナがブランクの場合に商品IDを設定しているか意味不明
							 * たぶん商品IDがブランクのときに商品明細をインサートしたかったのではないか？
							 */
							goodsDetailsDto4Upd.setGddGoodsId(goodsDto.getGdsGoodsId());	//商品ID
							goodsDetailsDto4Upd.setUpdUser(HmConst.BATCH_SYSTEM_USERID);	//更新ユーザ
							//挿入
							this.goodsDetailsDao.update(goodsDetailsDto4Upd);
						} else {
							goodsDetailsDto4Upd.setUpdUser(HmConst.BATCH_SYSTEM_USERID);	//更新ユーザ
							//更新
							this.goodsDetailsDao.update(goodsDetailsDto4Upd);
						}
					}
				}else{
					//更新を行わない
					writeResultFile("データ不正[行番号=" + String.valueOf(endcnt+1) + "]所属店舗グループ不一致のため上書きできません。");
					//インポートエラーとして扱う
					this.importErrFlg = true;
				}
			}else{
				//何もしない
				this.skipidList += (goodsDto.getGdsGoodsId().toString() + "/");
			}
		}
	}

	/**
	 * 進捗更新（インポート済み件数、エラー件数、進捗(%)）
	 * ※トランザクション
	 */
	public void updImportProgress(final int allcnt, final int endcnt, final int errcnt) {

    	this.goodsDataTransitionDao.updateImportCnt(this.pCompanyCd, new Integer(endcnt), HmConst.BATCH_SYSTEM_USERID);
    	this.goodsDataTransitionDao.updateImportErrcnt(this.pCompanyCd, new Integer(errcnt), HmConst.BATCH_SYSTEM_USERID);

		int per = 0;	//進捗(%)
    	if(0 != allcnt || 0 != (endcnt + errcnt) ){
    		//計算用に変換
    		BigDecimal bTotalCnt = new BigDecimal(allcnt);
    		BigDecimal bTotalImportEndCnt = new BigDecimal(endcnt + errcnt);

    		BigDecimal bPer = ((bTotalImportEndCnt.multiply(new BigDecimal(100))).divide(bTotalCnt, BigDecimal.ROUND_HALF_UP));	//四捨五入
    		per = bPer.intValue();
    		if(100 == per){
    			per = 99;	//このタイミングでは100%にしない。ステータスを処理済みに更新するのと同じタイミングで100%にする。
    		}
    	}
    	this.goodsDataTransitionDao.updateImportPercent(this.pCompanyCd, per, HmConst.BATCH_SYSTEM_USERID);

		return;
	}

	/**
	 * タスク終了処理
	 * ※トランザクション
	 */
	public void endProc(){

		//インポートステータスの更新
		if(this.exceptionFlg || this.importErrFlg){
			//[処理エラー]に更新
			this.goodsDataTransitionDao.updateImportStatus(this.pCompanyCd, HmConst.GOODS_IMPEXP_STS_ERR, HmConst.BATCH_SYSTEM_USERID);
		}else if(this.cancelFlg){
			//[処理キャンセル]に更新
			this.goodsDataTransitionDao.updateImportStatus(this.pCompanyCd, HmConst.GOODS_IMPEXP_STS_CANCEL, HmConst.BATCH_SYSTEM_USERID);
		}else{
			//[処理済み]に更新
			this.goodsDataTransitionDao.updateImportStatus(this.pCompanyCd, HmConst.GOODS_IMPEXP_STS_END, HmConst.BATCH_SYSTEM_USERID);
		}
		//進捗を100%に更新
		this.goodsDataTransitionDao.updateImportPercent(this.pCompanyCd, 100, HmConst.BATCH_SYSTEM_USERID);
		//インポート日時を更新
		this.goodsDataTransitionDao.updateImportDatetime(this.pCompanyCd, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID);

		clog.info("[endProc]商品情報インポートタスク終了処理完了[会社CD:" + this.pCompanyCd + "]" );

		return;
	}

	/**
	 * 処理結果ファイルの書き込み
	 * @throws IOException
	 * @throws FileNotFoundException
	 * @throws UnsupportedEncodingException
	 */
	private void writeResultFile(final String text) throws IOException{

		if(null == this.resultWriter){
			if(!GrFile.isExistFile( this.goodsLogic.getImportResultFilePath(this.pCompanyCd)) ){
				//ディレクトリ生成
				GrFile.makeDirectory( this.getImportResultDirectoryPath(this.pCompanyCd) );
				//空ファイル生成
				GrFile.createFile( this.goodsLogic.getImportResultFilePath(this.pCompanyCd) );
			}

			// 11/03/18 ootsubo ファイル作成と同期を取るよう修正
//			this.resultWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.goodsLogic.getImportResultFilePath(this.pCompanyCd)), "UTF-8"));
			this.resultWriter = GrFile.getBufferedWriter( this.goodsLogic.getImportResultFilePath(this.pCompanyCd), "UTF-8", true );
		}

		String now = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyy/MM/dd HH:mm:ss");

		this.resultWriter.write("[" + now + "]" + text);
		this.resultWriter.newLine();
		this.resultWriter.flush();
	}

	/**
	 * 商品情報インポート処理結果ファイルパスの取得
	 * @throws IOException
	 */
	public String getImportResultDirectoryPath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.GOODS_FOLDER_NAME + File.separator +
			HmConst.GOODS_IMPORT_FOLDER_NAME + File.separator ;

		return ret;
	}

	public void setGoodsDataTransitionDao(
			GoodsDataTransitionDao goodsDataTransitionDao) {
		this.goodsDataTransitionDao = goodsDataTransitionDao;
	}


	public void setGoodsDao(GoodsDao goodsDao) {
		this.goodsDao = goodsDao;
	}

	public void setGoodsDetailsDao(GoodsDetailsDao goodsDetailsDao) {
		this.goodsDetailsDao = goodsDetailsDao;
	}

	public void setGoodsLogic(GoodsLogic goodsLogic) {
		this.goodsLogic = goodsLogic;
	}

	public void setHmCommonLogic(HmCommonLogic hmCommonLogic) {
		this.hmCommonLogic = hmCommonLogic;
	}

	public void setGoodsGroupDao(GoodsGroupDao goodsGroupDao) {
		this.goodsGroupDao = goodsGroupDao;
	}

	public GoodsGroupDao getGoodsGroupDao() {
		return goodsGroupDao;
	}

	public void setGoodsTaxDao(GoodsTaxDao goodsTaxDao) {
		this.goodsTaxDao = goodsTaxDao;
	}

	public GoodsTaxDao getGoodsTaxDao() {
		return goodsTaxDao;
	}

	public void setTenpoGroupMappingDao(TenpoGroupMappingDao tenpoGroupMappingDao) {
		this.tenpoGroupMappingDao = tenpoGroupMappingDao;
	}


}