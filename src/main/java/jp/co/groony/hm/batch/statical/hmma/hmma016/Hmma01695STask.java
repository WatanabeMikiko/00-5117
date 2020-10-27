package jp.co.groony.hm.batch.statical.hmma.hmma016;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.apache.log4j.Logger;




/**
 * メールデータ削除バッチ（親プロセス）
 * 論理削除済みのメールデータを物理削除する。
 * 
 * @author ootsubo
 * 
 */
public abstract class Hmma01695STask extends HmSTask {

    private static Logger clog = Logger.getLogger(Hmma01695STask.class);
    
    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();
	
	/**
	 * 会社テーブルDAO
	 */
	public CompanyDao companyDao;
	
	/**
	 * ジョイントメールアプリテーブルDAO
	 */
	public MailProAppDao mailProAppDao;
	
	/**
	 * アクティブスレッド数
	 */ 
    private int threadCnt = 0; 
	
    /**
     * バッチ処理の実行
     * @throws Exception 
     */
    public void executeTask() throws Exception {
    	
		clog.info("[executeTask]タスクのメイン処理を開始します。 ");
    	
		try {
			// メール削除
			this.deleteMailData();
			
		} catch (Exception e) {
			this.exceptionPrint(e);
		}
		
		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }

	/**
	 * メール削除処理
	 *
	 */
	public void deleteMailData() throws IOException {
		
		clog.info("■■■■■メール関連データ削除処理START■■■■■");
		
		boolean wBootFlg = false;
		String wbootFilePath = hmProp.rPropStr( "stask.maildel.wbootfile.path" );
		try {
		
	   		// メール削除タスクの２重起動制御ファイルの確認
			if( true == GrFile.isExistFile( wbootFilePath ) ) {
				clog.error( "メール削除タスクの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了" );
				wBootFlg = true; 
				clog.info("■■■■■メール関連データ削除処理END■■■■■");
				return;		//プロセス終了
			} else {
				//２重起動制御ファイルの生成
					Writer fw = new OutputStreamWriter( new FileOutputStream( wbootFilePath ), "UTF-8" );
					fw.write( GrDate.getSysDateTimeStr( "yyyy/MM/dd HH:mm" ) );
					fw.close();
					clog.info( "２重起動制御ファイル[" + wbootFilePath + "]を生成しました。" );
			}
			
			// ジョイントメールを購入している会社一覧
			List<CompanyDto> companyList = 
				this.companyDao.selectByKounyuService( HmConst.SERVICE_CD_PRO );
			
//			this.threadCnt = 1; 
			this.threadCnt = companyList.size(); 
			
			for( CompanyDto companyDto : companyList ) {
				
//				// debug!!
//				if( 3 != companyDto.getCompanyCd() ) {
//					continue;
//				}
				
				Hmma01696STask hmma01696STask = new Hmma01696STask( companyDto.getCompanyCd(), this );
				
				hmma01696STask.start();
			}
			
	        // 子スレッドの終了を待つ
	        this.waitSync();
			
		} catch( Exception e ) {
			
			this.exceptionPrint(e);
			
		} finally {
		
	        //２重起動制御ファイルの削除
	        if(false == wBootFlg){
				try {
		    		GrFile.del(wbootFilePath);
		    		clog.info("２重起動制御ファイルを削除しました。");
				} catch (IOException e) {
					this.exceptionPrint(e);
				}
	        }
		}
		
		clog.info("■■■■■メール削除処理END■■■■■");
	}
	
	/**
	 * 子スレッドの処理終了時に実行される
	 *
	 */
	public synchronized void delSync( Integer compnayCd ) {
		
		clog.debug("[delSync]【子スレッド：" + compnayCd + 	"】からの通知【処理終了】");
        // 同期オブジェクトの削除
        this.threadCnt--;
        try {
          notify();
        } catch (Exception e) {
          clog.error("####################◆" + compnayCd + "◆ delSync()  ######################");
          this.exceptionPrint(e);
        }
	}
	
	/**
	 * 子スレッドの終了まで待機する
	 *
	 */
	public synchronized void waitSync() {
		
		clog.debug("◆[waitSync]全子スレッドの終了まで待機。");
        // 同期オブジェクトの待ち合わせ（子がすべて終了するまで待つ）
        while( 0 < this.threadCnt ) {
          try {
            wait();
          } catch (Exception e) {
        	  clog.error("#################### waitSync()  ######################");
        	  this.exceptionPrint(e);
          }
        }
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
