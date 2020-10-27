package jp.co.groony.hm.batch.dynamic.hmma.hmma001;

import java.io.BufferedWriter;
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
import jp.co.groony.hm.dao.HaUserDataTransitionDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.HaUserDataTransitionDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.logic.HmHansokuUserLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.apache.log4j.Logger;

import au.com.bytecode.opencsv.CSVWriter;


/**
 * 販促ユーザ情報エクスポートタスク
 * 
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *  
 * @author ootsubo
*/
public class Hmma00191DTask extends HmDTask{

	/**
	 * 子クラス用のロガー
	 */
    private static Logger clog = Logger.getLogger(Hmma00191DTask.class);

    /**
     * 処理結果ファイルのライター
     */
	private BufferedWriter resultWriter;	

    /**
     * 会社コード（パラメータ）
     */
    private Integer pCompanyCd;
    
    /**
     * 会社コード（パラメータ）
     */
	private boolean cancelFlg;
	
	/**
	 * 予期しない例外有無
	 */
	private boolean exceptionFlg;
   
	/**
	 * 販促ユーザデータ移行管理TBL DAO
	 */
	private HaUserDataTransitionDao haUserDataTransitionDao;
	/**
	 * 販促ユーザTBL DAO
	 */
	private HansokuUserDao hansokuUserDao;
	/**
	 * 販促ユーザ共通ロジック
	 */
	private HmHansokuUserLogic hmHansokuUserLogic;
	
	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 * 
	 * @param name	：スレッド名称
	 */	
	public Hmma00191DTask( String name ) {

		// スレッド名称を設定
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
	public boolean executeTask() throws Exception {

		clog.info("[executeTask]ユーザ情報エクスポートタスクを開始します。---------------------------------------------");

		//初期化
		this.cancelFlg = false;
		this.exceptionFlg = false;
		
		//カウンタ
		int allcnt = 0;			//エクスポート予定件数
		int endcnt = 0;			//トータルエクスポート済み件数
		int w_endcnt = 0;		//エクスポート件数（ワーク）
		
		CSVWriter csvWriter = null;
		try {
			// タスク初期処理
			if( this.initProc() ) {
				
				// エクスポートユーザ情報リストを取得
				List<HansokuUserDto> haUserDtoList = this.hansokuUserDao.selectByCompanyCd( this.pCompanyCd, null );
				allcnt = haUserDtoList.size();
				writeResultFile("エクスポート予定件数 = " + allcnt + "件");
				this.updExportAllcnt( allcnt );
				
				//エクスポートファイルを削除
				GrFile.del( this.hmHansokuUserLogic.getExportFilePath( this.pCompanyCd ) );
				//エクスポートCSVファイルライターの生成
				csvWriter = 
					new CSVWriter(
							new OutputStreamWriter(
									new FileOutputStream(
											this.hmHansokuUserLogic.getExportFilePath(this.pCompanyCd) ), 
											"windows-31J" ), 
											',' );

				//////////////////////////////////////////////////////////////
        		// エクスポートループ
        		//////////////////////////////////////////////////////////////
				
				
				
				//2010/07/21 ikemoto 項目名の表示
	        	List<String> ttmpLine = new ArrayList<String>();	//1行
	        	// 1.名前[必須]
	        	ttmpLine.add( "名前" );
	        	// 2.ID[必須]
	        	ttmpLine.add( "ID" );
	        	// 3.PASS[必須]
	        	ttmpLine.add( "PASS" );
	        	// 4.メールアドレス[任意]
	        	ttmpLine.add( this.isOutputItem(3) == true ? "メールアドレス" : null );
	        	// 5.備考[任意]
	        	ttmpLine.add( this.isOutputItem(4) == true ? "備考" : null );
	        	// CSV出力
	        	csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );
				
		        for( HansokuUserDto haqUserDto : haUserDtoList ) {

		        	// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
		        	List<String> tmpLine = new ArrayList<String>();	//1行
		        	
		        	// 1.名前[必須]
		        	tmpLine.add( haqUserDto.getHaUserName() );
		        	// 2.ID[必須]
		        	tmpLine.add( haqUserDto.getHaUserId() );
		        	// 3.PASS[必須]
		        	tmpLine.add( haqUserDto.getHaPass() );
		        	// 4.メールアドレス[任意]
		        	tmpLine.add( this.isOutputItem(3) == true ? haqUserDto.getHaUserMail() : null );
		        	// 5.備考[任意]
		        	tmpLine.add( this.isOutputItem(4) == true ? haqUserDto.getHaUserBikou() : null );
		        	
		        	// CSV出力
		        	csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		        	
		        	endcnt += 1;
		        	w_endcnt += 1;
		        		
		        	if( ( 100 == w_endcnt ) || ( haUserDtoList.size() == endcnt ) ) {	//100件単位で
			        	// エクスポート進捗を更新
		        		this.updExportProgress( allcnt, endcnt );
		        		writeResultFile("エクスポート中 ： " + endcnt + "件完了");
		        		// ワークカウンタを初期化
		        		w_endcnt = 0;
		        	}
		        }
	
			} else {
				this.cancelFlg = true;
			}

		} catch( Exception e ) {
			this.exceptionPrint(e);
			clog.error("[executeTask]予期しない例外発生[会社CD=" + this.pCompanyCd + "]");
			this.exceptionFlg = true;
			
		} finally {
			try{
				// タスク終了処理
				this.endProc();
			} catch( Exception e ) {
				this.exceptionPrint(e);
				clog.error("[executeTask]タスク終了処理で例外発生[会社CD=" + this.pCompanyCd + "]");
				this.exceptionFlg = true;
			}

			if( this.exceptionFlg ) {
				writeResultFile("ユーザ情報エクスポート処理完了（予期しない例外）");
				clog.error("[executeTask]ユーザ情報エクスポートタスクを終了します。（予期しない例外）--------------------------");
			} else if( this.cancelFlg ) {
				writeResultFile("ユーザ情報エクスポート処理完了（キャンセル）");
				clog.warn("[executeTask]ユーザ情報エクスポートタスクを終了します。（キャンセル）-------------------------------");
			} else {
				writeResultFile("ユーザ情報エクスポート処理完了（正常）");
				clog.info("[executeTask]ユーザ情報通知メール配信タスクを終了します。（正常）-------------------------------------");
			}

			if( null != csvWriter ) {
				csvWriter.close();	//エクスポートCSVファイルのクローズ
			}
			if( null != this.resultWriter ) {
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
		
		if( null == this.resultWriter ) {
			// 11/03/18 ootsubo ファイル作成と同期を取るよう修正
//			this.resultWriter = 
//				new BufferedWriter(
//						new OutputStreamWriter(
//								new FileOutputStream(
//										this.hmHansokuUserLogic.getExportResultFilePath( this.pCompanyCd ) ), "UTF-8"));
			this.resultWriter = GrFile.getBufferedWriter( this.hmHansokuUserLogic.getExportResultFilePath( this.pCompanyCd ), "UTF-8", true );
		}
		
		String now = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyy/MM/dd HH:mm:ss");
		
		this.resultWriter.write("[" + now + "]" + text);
		this.resultWriter.newLine();
		this.resultWriter.flush();
	}
	
	/**
	 * 出力指示があるかどうか
	 * @param
	 * 
	 */
	private boolean isOutputItem(final int index){

		// パラメータ２（出力指示フラグ文字列）から該当位置のフラグ文字を取得
		String outFlg = this.getDtParamString(2).substring( index, index+1 );
		if( true == outFlg.equals("1") ) {
			// "1"なら出力指示あり
			return true;	
		} else {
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
	public boolean initProc() throws IOException {
		
		// タスクパラメータ１の会社コードを設定
		this.pCompanyCd = this.getDtParamInteger(1);
		
		writeResultFile("ユーザ情報エクスポート処理開始");

		// ユーザ情報移行管理レコードの取得
		HaUserDataTransitionDto haUserDataTransitionDto = 
			this.haUserDataTransitionDao.selectById( this.pCompanyCd );

		// エクスポートステータスの更新
		if( true == HmConst.HAUSER_IMPEXP_STS_INDICATE.equals( haUserDataTransitionDto.getHaExportStatus() ) ) {
			//[処理指示]　→　[処理中]に更新
			this.haUserDataTransitionDao.updateExportStatus(
					this.pCompanyCd, 
					HmConst.HAUSER_IMPEXP_STS_IN, 
					HmConst.BATCH_SYSTEM_USERID );
		} else {
			// [処理指示]でなければタスク終了（データ論理エラー）
			clog.error("[initProc]エクスポートステータス不正[" + haUserDataTransitionDto.getHaExportStatus() + "]");
			return false;
		}

		clog.info("[initProc]ユーザ情報エクスポートタスク初期処理完了[会社CD=" + this.pCompanyCd + "]" );
		
		return true;
	}

	/**
	 * エクスポート予定数更新
	 * ※トランザクション
	 */
	public void updExportAllcnt(final int allcnt) {

		this.haUserDataTransitionDao.updateExportAllcnt(
				this.pCompanyCd, 
				new Integer(allcnt), 
				HmConst.BATCH_SYSTEM_USERID );
		
	}
	
	/**
	 * 進捗更新（エクスポート済み件数、進捗(%)）
	 * ※トランザクション
	 */
	public void updExportProgress( final int allcnt, final int endcnt ) {

		int per = 0;	//進捗(%)
    	if( 0 != allcnt || 0 != endcnt ) {
    		// 計算用に変換
    		BigDecimal bTotalCnt = new BigDecimal( allcnt );
    		BigDecimal bTotalExportEndCnt = new BigDecimal( endcnt );
 
    		BigDecimal bPer = ( ( bTotalExportEndCnt.multiply(new BigDecimal(100) ) ).divide(bTotalCnt, BigDecimal.ROUND_HALF_UP ) );	//四捨五入
    		per = bPer.intValue();
    		if( 100 == per ) {
    			// このタイミングでは100%にしない。ステータスを処理済みに更新するのと同じタイミングで100%にする。
    			per = 99;	
    		}
    	}

    	this.haUserDataTransitionDao.updateExportCnt(this.pCompanyCd, new Integer(endcnt), HmConst.BATCH_SYSTEM_USERID);
		this.haUserDataTransitionDao.updateExportPercent(this.pCompanyCd, per, HmConst.BATCH_SYSTEM_USERID);

		return;
	}
	
	/**
	 * タスク終了処理
	 * ※トランザクション
	 */
	public void endProc(){

		// エクスポートステータスの更新
		if( true == this.exceptionFlg ) {
			// [処理エラー]に更新
			this.haUserDataTransitionDao.updateExportStatus( this.pCompanyCd, HmConst.HAUSER_IMPEXP_STS_ERREND, HmConst.BATCH_SYSTEM_USERID );
		} else if( true == this.cancelFlg) {
			// [処理キャンセル]に更新
			this.haUserDataTransitionDao.updateExportStatus( this.pCompanyCd, HmConst.HAUSER_IMPEXP_STS_CANCEL, HmConst.BATCH_SYSTEM_USERID );
		} else {
			// [処理済み]に更新
			this.haUserDataTransitionDao.updateExportStatus( this.pCompanyCd, HmConst.HAUSER_IMPEXP_STS_END, HmConst.BATCH_SYSTEM_USERID );
		}
		// 進捗を100%に更新
		this.haUserDataTransitionDao.updateExportPercent( this.pCompanyCd, 100, HmConst.BATCH_SYSTEM_USERID );
		// エクスポート日時を更新
		this.haUserDataTransitionDao.updateExportDatetime( this.pCompanyCd, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID );
		
		clog.info("[endProc]ユーザ情報エクスポートタスク終了処理完了[会社CD:" + this.pCompanyCd + "]" );
		
		return;
	}

	/**
	 * @param haUserDataTransitionDao 設定する haUserDataTransitionDao
	 */
	public void setHaUserDataTransitionDao(
			HaUserDataTransitionDao haUserDataTransitionDao) {
		this.haUserDataTransitionDao = haUserDataTransitionDao;
	}


	/**
	 * @param hansokuUserDao 設定する hansokuUserDao
	 */
	public void setHansokuUserDao(HansokuUserDao hansokuUserDao) {
		this.hansokuUserDao = hansokuUserDao;
	}


	/**
	 * @param hmHansokuUserLogic 設定する hmHansokuUserLogic
	 */
	public void setHmHansokuUserLogic(HmHansokuUserLogic hmHansokuUserLogic) {
		this.hmHansokuUserLogic = hmHansokuUserLogic;
	}
	
}