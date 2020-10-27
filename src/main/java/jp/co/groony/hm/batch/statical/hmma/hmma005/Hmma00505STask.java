package jp.co.groony.hm.batch.statical.hmma.hmma005;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;


/**
 * 3回目来店ステップメールバッチ
 *
 * @author ikemoto
 *
 */
public abstract class Hmma00505STask extends Hmma00500STask {

    /**
     * バッチ処理の実行
     * @throws Exception
     */
    public void executeTask() throws Exception {

		clog.info("■■■■■3回目来店ステップメールバッチSTART■■■■■");

		boolean wBootFlg = false;
		String wbootFilePath = "/var/www/default/hm-batch/hm-hmtl/stask/Hmma00505STaskWBoot.ctl";

   		// 3回目来店ステップメールバッチの２重起動制御ファイルの確認
		if( true == GrFile.isExistFile( wbootFilePath ) ) {
			clog.error( "3回目来店ステップメールバッチの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了" );
			wBootFlg = true;
			clog.info("■■■■■3回目来店ステップメールバッチEND■■■■■");
			return;		//プロセス終了
		} else {
			//２重起動制御ファイルの生成
				Writer fw = new OutputStreamWriter( new FileOutputStream( wbootFilePath ), "UTF-8" );
				fw.write( GrDate.getSysDateTimeStr( "yyyy/MM/dd HH:mm" ) );
				fw.close();
				clog.info( "２重起動制御ファイル[" + wbootFilePath + "]を生成しました。" );
		}

		clog.info("◆3回目来店後メール◆[executeTask]タスクのメイン処理を開始します。 ");

		try {

			this.startSendMail(stepSendMailMagazineDao.selectByStepItemCd(HmConst.STEP_MAIL_THIRD_SALES));

		} finally {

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

		clog.info("◆3回目来店後メール◆[executeTask]タスクのメイン処理を終了します。 ");
    }


}
