package jp.co.groony.hm.batch.statical.hmmk.hmmk010;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.HashSet;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.PosTermDao;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.dto.PosTermDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

/**
 * ホットペッパービューティメール受信バッチ(特定会社専用取り込みバッチ)
 * @author sano
 */
public abstract class Hmmk01014STask extends HmSTask {

	private static Logger clog = Logger.getLogger(Hmmk01014STask.class);

	/**
	 * 端末Dao
	 */
	public PosTermDao posTermDao;

	/**
	 * メール受信ロジック
	 */
	public Hmmk010HtbMailReceiver hmmk010HtbMailReceiver;

	/**
	 * 会社単位パラメータマスタ
	 */
	public CParamMastDao cParamMastDao;

	/**
	 * バッチ処理の実行
	 * @throws Exception
	 */
	public void executeTask() throws Exception {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		boolean wBootFlg = false;
		@SuppressWarnings("static-access")
		String wbootFilePath = this.hmmk010HtbMailReceiver.getResProp(HmConst.HTBMAIL_OPERATION_WBOOTFILE10018);

		// 契約追加・解約バッチの２重起動制御ファイルの確認
		if( true == GrFile.isExistFile( wbootFilePath ) ) {
			clog.error( "特定会社専用HPBメール取込バッチの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了" );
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
			this.hmmk010HtbMailReceiver.init();

			// メール取得対象会社を取得する
			List<CParamMastDto> companyList = cParamMastDao.selectByParamCd(HmConst.HMMK01014_PRIVATE_MAILIMPORTER);
			HashSet<Integer> companySet = new HashSet<Integer>();
			for (CParamMastDto dto : companyList) {
				companySet.add(dto.getCompanyCd());
			}

			// すべての端末を取得する
			PosTermDto[] aryPosTermDto = posTermDao.selectAll();
			clog.info("端末数 = " + aryPosTermDto.length);

			String system = this.hmmk010HtbMailReceiver.getResProp(HmConst.HMTL_RESERVATION_MAIL_SYSTEM);
			clog.info("予約メールシステム収容環境略称 = " + system);
			String domain = this.hmmk010HtbMailReceiver.getResProp(HmConst.HMTL_RESERVATION_MAIL_DOMAIN);
			clog.info("予約メールドメイン名 = " + domain);

			// パスワードを取得する
			String password = this.hmmk010HtbMailReceiver.getMailPassword();

			StringBuffer sbMailAddr = null;
			for(PosTermDto posTermDto : aryPosTermDto) {
				// 専用バッチ対象会社"以外"はスキップする
				if (false == companySet.contains(posTermDto.getCompanyCd())) {
					clog.info("□□□□□処理対象外 ( " + posTermDto.getCompanyCd().toString() + " ) SKIP□□□□□");
					continue;
				}
				// 外部予約を使用していないPOSはスキップする
				if (false == posTermDto.getUsingHpbReservationImportMail() ) {
					clog.info("■■■■■外部予約未使用 ( " + posTermDto.getCompanyCd().toString() + "_" + posTermDto.getOfficeCd().toString() + "_" + posTermDto.getPotTermId() + " ) SKIP■■■■■");
					continue;
				}

				sbMailAddr = new StringBuffer();
				sbMailAddr.append(system);
				sbMailAddr.append(String.format("%03d", posTermDto.getCompanyCd()));
				sbMailAddr.append(String.format("%03d", posTermDto.getOfficeCd()));
				sbMailAddr.append(posTermDto.getPotTermId());

				String pop3Account = sbMailAddr.toString();

				sbMailAddr.append("@");
				sbMailAddr.append(domain);
				clog.info("メールアドレス = " + sbMailAddr.toString());

			// 「develop.groony.jp」への特例は廃止されました(2016-08)
			//	if ("develop.groony.jp".equals(domain)) {
			//		//develop.groony.jpはアカウントがドメイン名を含まない
			//		this.hmmk010HtbMailReceiver.setPop3Account(pop3Account);
			//	} else {
					this.hmmk010HtbMailReceiver.setPop3Account(sbMailAddr.toString());
			//	}
				this.hmmk010HtbMailReceiver.setPop3Password(password);

				// 値を保持
				this.hmmk010HtbMailReceiver.setCompanyCd(posTermDto.getCompanyCd());
				this.hmmk010HtbMailReceiver.setOfficeCd(posTermDto.getOfficeCd());
				this.hmmk010HtbMailReceiver.setTermId(posTermDto.getPotTermId());

				// メール受信
				this.receiveMail();
			}

			// テスト ////////////////////////////////////////////////////////////////
//			this.hmmk010HtbMailReceiver.setPop3Account("h.yamada@groony.co.jp");
//			this.hmmk010HtbMailReceiver.setPop3Password(this.hmmk010HtbMailReceiver.getMailPassword());
//			// 値を保持
//			this.hmmk010HtbMailReceiver.setCompanyCd(13);
//			this.hmmk010HtbMailReceiver.setOfficeCd(14);
//			this.hmmk010HtbMailReceiver.setTermId("1");
//			// メール受信
//			this.receiveMail();

		}catch (Exception e) {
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
	 * メール受信
	 *
	 */
	public void receiveMail() throws IOException {
		clog.info("■■■■■特定会社専用HPBメール取込バッチSTART■■■■■");

		try {
			this.hmmk010HtbMailReceiver.receiveProc();

		} catch( Exception e ) {
			// 例外が発生した場合、ログを出力して処理を継続する
			this.exceptionPrint( e );
		}

		clog.info("■■■■■特定会社専用HPBメール取込バッチEND■■■■■");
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
