package jp.co.groony.hm.batch.statical.hmma.hmma016;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTaskCommonLogic;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dao.MailProFolderDao;
import jp.co.groony.hm.dao.MailProTemplateDao;
import jp.co.groony.hm.dao.ReceiptMailDataDao;
import jp.co.groony.hm.dao.SaveSendMailDao;
import jp.co.groony.hm.dao.SendMailDataDao;
import jp.co.groony.hm.dto.MailProTemplateDto;
import jp.co.groony.hm.dto.ReceiptMailDataDto;
import jp.co.groony.hm.dto.SaveSendMailDto;
import jp.co.groony.hm.dto.SendMailDataDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.apache.log4j.Logger;
import org.seasar.framework.container.S2Container;
import org.seasar.framework.container.factory.S2ContainerFactory;




/**
 * ディスク使用容量更新バッチ 子スレッド
 *
 * @author ootsubo
 *
 */
public class Hmma01698STask extends Thread {

/*----------------------------------------------*/
/* ロジック等    								*/
/*----------------------------------------------*/
	/**
	 * Logger
	 */
    private static Logger clog = Logger.getLogger(Hmma01698STask.class);

    /**
	 * S2コンテナ(非Singleton)
	 */
	private S2Container container;

    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();

/*----------------------------------------------*/
/* 共通DAO	    								*/
/*----------------------------------------------*/
	/**
	 * 会社テーブルDAO
	 */
	public CompanyDao companyDao;

/*----------------------------------------------*/
/* JM関連DAO    								*/
/*----------------------------------------------*/
	/**
	 * メールアカウントテーブルDAO
	 */
	public MailProAppDao mailProAppDao;

	/**
	 * メールフォルダテーブルDAO
	 */
	public MailProFolderDao mailProFolderDao;

	/**
	 * 受信メールTBL DAO
	 */
	public ReceiptMailDataDao receiptMailDataDao;

	/**
	 * 送信メールTBL DAO
	 */
	public SendMailDataDao sendMailDataDao;

	/**
	 * メールテンプレートTBL DAO
	 */
	public MailProTemplateDao mailProTemplateDao;

	/**
	 * 未送信メールTBL DAO
	 */
	public SaveSendMailDao saveSendMailDao;

/*----------------------------------------------*/
/* その他変数    								*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 呼び出し元親クラス
	 */
	private Hmma01697STask hmma01697STask;

/*----------------------------------------------*/
/* コンストラクタ  								*/
/*----------------------------------------------*/
	/**
	 * コンストラクタ
	 *
	 */
	public Hmma01698STask( Integer CompanyCd, Hmma01697STask hmma01697STask ) {

		// 親
		this.companyCd = CompanyCd;
		this.hmma01697STask = hmma01697STask;

		this.container = S2ContainerFactory.create( "jp/co/groony/hm/batch/statical/hmma/hmma016/hmma01697.dicon" );

    	this.companyDao = (CompanyDao)container.getComponent("CompanyDao");
    	this.mailProAppDao = (MailProAppDao)container.getComponent("MailProAppDao");
    	this.mailProFolderDao = (MailProFolderDao)container.getComponent("MailProFolderDao");
    	this.receiptMailDataDao = (ReceiptMailDataDao)container.getComponent("ReceiptMailDataDao");
    	this.sendMailDataDao = (SendMailDataDao)container.getComponent("SendMailDataDao");
    	this.mailProTemplateDao = (MailProTemplateDao)container.getComponent("MailProTemplateDao");
    	this.saveSendMailDao = (SaveSendMailDao)container.getComponent("SaveSendMailDao");
	}

/*----------------------------------------------*/
/* runメソッド    								*/
/*----------------------------------------------*/
	/**
	 * 更新処理
	 *
	 */
	public void run() {

		// マシン日時から5分前の日時を取得
		// (確実にファイルが作成されているデータを対象とする為、
		//	データ作成後、5分以上経過したデータを計算対象とする。)
		Timestamp timestamp = GrDate.addMinuteTimestamp( GrDate.getSysTimestamp(), -5 );

		// JMディスク使用量更新
		this.txUpdMailBoxUsedSize( timestamp );
	}

/*----------------------------------------------*/
/* JMディスク使用容量計算						*/
/*----------------------------------------------*/
	/**
	 * JMディスク使用量更新
	 */
	public void txUpdMailBoxUsedSize( final Timestamp timestamp ) {

		try {

			// 使用ディスクサイズ
			long discSize = 0;

			// 受信データ計算
			discSize = this.calcRmdData( timestamp, discSize );

			// 送信データ計算
			discSize = this.calcSmdData( timestamp, discSize );

			// テンプレートデータ計算
			discSize = this.calcMptData( timestamp, discSize );

			// 未送信データ計算
			discSize = this.calcSsmData( timestamp, discSize );

			// 会社TBLのJMディスク使用量更新
			if( 0 != discSize ) {
				try {
					this.companyDao.updateMailBoxUsedSize( this.companyCd, discSize );
				} catch( Exception e ) {
					// 例外発生時はログ出力を行い、何もせず次の処理へ
					clog.error( "会社コード：" + this.companyCd );
					this.exceptionPrint(e);
				}
			}

		} catch( Exception e ) {

			this.exceptionPrint( e );

		} finally {

    		// スレッドの終了を親に知らせる
    		this.hmma01697STask.delSync( this.companyCd );

			// containerで生成したインスタンスを破棄
    		this.companyDao = null;
        	this.mailProAppDao = null;
        	this.mailProFolderDao = null;
        	this.receiptMailDataDao = null;
        	this.sendMailDataDao = null;
        	this.mailProTemplateDao = null;
        	this.saveSendMailDao = null;
    		// コネクションプールを閉じる。
    		HmSTaskCommonLogic.closeConnectionPool( this.container );
    		// コンテナインスタンス破棄
    		this.container.destroy();
    		this.container = null;
		}
	}

	/**
	 * 受信データ計算
	 * @param timestamp
	 * @param discSize
	 * @return
	 * @throws IOException
	 */
	private long calcRmdData( final Timestamp timestamp, long discSize ) throws IOException {

		// インクリメント対象の受信データ取得
		List<ReceiptMailDataDto> rmdAddList =
			this.receiptMailDataDao.selectCalcAddTarget( this.companyCd, timestamp );

		// インクリメント対象の受信データ分ループ
		for( ReceiptMailDataDto rmdDto : rmdAddList ) {

			String path =
				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				rmdDto.getCompanyCd() +
				File.separator +
				HmConst.MAIL_FOLDER_NAME +
				File.separator +
				rmdDto.getMpaNo() +
				File.separator +
				rmdDto.getMpfNo() +
				File.separator +
				rmdDto.getRmdStorageRecvName() +
				File.separator +
				rmdDto.getRmdNo();

			discSize += GrFile.getFileSize( path );

			this.receiptMailDataDao.updateDiscCalcStatus(
					rmdDto.getCompanyCd(), rmdDto.getMpaNo(), rmdDto.getRmdNo(),
					true, rmdDto.isRmdCalcDelFlg() );
		}

		// デクリメント対象の受信データ取得
		List<ReceiptMailDataDto> rmdDelList =
			this.receiptMailDataDao.selectCalcDelTarget( this.companyCd, timestamp );

		// デクリメント対象の受信データ分ループ
		for( ReceiptMailDataDto rmdDto : rmdDelList ) {

			String path =
				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				rmdDto.getCompanyCd() +
				File.separator +
				HmConst.MAIL_FOLDER_NAME +
				File.separator +
				rmdDto.getMpaNo() +
				File.separator +
				rmdDto.getMpfNo() +
				File.separator +
				rmdDto.getRmdStorageRecvName() +
				File.separator +
				rmdDto.getRmdNo();

			discSize -= GrFile.getFileSize( path );

			this.receiptMailDataDao.updateDiscCalcStatus(
					rmdDto.getCompanyCd(), rmdDto.getMpaNo(), rmdDto.getRmdNo(),
					rmdDto.isRmdCalcAddFlg(), true );
		}

		return discSize;
	}

	/**
	 * 送信データ計算
	 * @param timestamp
	 * @param discSize
	 * @return
	 * @throws IOException
	 */
	private long calcSmdData( final Timestamp timestamp, long discSize ) throws IOException {

		// インクリメント対象の送信データ取得
		List<SendMailDataDto> smdAddList =
			this.sendMailDataDao.selectCalcAddTarget( this.companyCd, timestamp );

		// インクリメント対象の送信データ分ループ
		for( SendMailDataDto smdDto : smdAddList ) {

			String path =
				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				smdDto.getCompanyCd() +
				File.separator +
				HmConst.MAIL_FOLDER_NAME +
				File.separator +
				smdDto.getMpaNo() +
				File.separator +
				smdDto.getMpfNo() +
				File.separator +
				smdDto.getSmdStorageSendName() +
				File.separator +
				smdDto.getSmdNo();

			discSize += GrFile.getFileSize( path );

			this.sendMailDataDao.updateDiscCalcStatus(
					smdDto.getCompanyCd(), smdDto.getMpaNo(), smdDto.getSmdNo(),
					true, smdDto.isSmdCalcDelFlg() );
		}

		// デクリメント対象の送信データ取得
		List<SendMailDataDto> smdDelList =
			this.sendMailDataDao.selectCalcDelTarget( this.companyCd, timestamp );

		// デクリメント対象の送信データ分ループ
		for( SendMailDataDto smdDto : smdDelList ) {

			String path =
				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				smdDto.getCompanyCd() +
				File.separator +
				HmConst.MAIL_FOLDER_NAME +
				File.separator +
				smdDto.getMpaNo() +
				File.separator +
				smdDto.getMpfNo() +
				File.separator +
				smdDto.getSmdStorageSendName() +
				File.separator +
				smdDto.getSmdNo();

			discSize -= GrFile.getFileSize( path );

			this.sendMailDataDao.updateDiscCalcStatus(
					smdDto.getCompanyCd(), smdDto.getMpaNo(), smdDto.getSmdNo(),
					smdDto.isSmdCalcAddFlg(), true );
		}

		return discSize;
	}

	/**
	 * テンプレートデータ計算
	 * @param timestamp
	 * @param discSize
	 * @return
	 * @throws IOException
	 */
	private long calcMptData( final Timestamp timestamp, long discSize ) throws IOException {

		// インクリメント対象のテンプレデータ取得
		List<MailProTemplateDto> mptAddList =
			this.mailProTemplateDao.selectCalcAddTarget( this.companyCd, timestamp );

		// インクリメント対象の受信データ分ループ
		for( MailProTemplateDto mptDto : mptAddList ) {

			String path =
				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				mptDto.getCompanyCd() +
				File.separator +
				HmConst.MAIL_FOLDER_NAME +
				File.separator +
				HmConst.MPT_FOLDER_NAME +
				File.separator +
				mptDto.getMptNo();

			discSize += GrFile.getFileSize( path );

			this.mailProTemplateDao.updateDiscCalcStatus(
					mptDto.getCompanyCd(), mptDto.getMptNo(), true, mptDto.isMptCalcDelFlg() );
		}

		// デクリメント対象の受信データ取得
		List<MailProTemplateDto> mptDelList =
			this.mailProTemplateDao.selectCalcDelTarget( this.companyCd, timestamp );

		// デクリメント対象の受信データ分ループ
		for( MailProTemplateDto mptDto : mptDelList ) {

			String path =
				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				mptDto.getCompanyCd() +
				File.separator +
				HmConst.MAIL_FOLDER_NAME +
				File.separator +
				HmConst.MPT_FOLDER_NAME +
				File.separator +
				mptDto.getMptNo();

			discSize -= GrFile.getFileSize( path );

			this.mailProTemplateDao.updateDiscCalcStatus(
					mptDto.getCompanyCd(), mptDto.getMptNo(), mptDto.isMptCalcAddFlg(), true );
		}

		return discSize;
	}

	/**
	 * 未送信データ計算
	 * @param timestamp
	 * @param discSize
	 * @return
	 * @throws IOException
	 */
	private long calcSsmData( final Timestamp timestamp, long discSize ) throws IOException {

		// インクリメント対象のテンプレデータ取得
		List<SaveSendMailDto> ssmAddList =
			this.saveSendMailDao.selectCalcAddTarget( this.companyCd, timestamp );

		// インクリメント対象の受信データ分ループ
		for( SaveSendMailDto ssmDto : ssmAddList ) {

			String path =
				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				ssmDto.getCompanyCd() +
				File.separator +
				HmConst.MAIL_FOLDER_NAME +
				File.separator +
				ssmDto.getMpaNo() +
				File.separator +
				HmConst.SAVE_MAIL_FOLDER_NAME +
				File.separator +
				ssmDto.getSsmNo();

			discSize += GrFile.getFileSize( path );

			this.saveSendMailDao.updateDiscCalcStatus(
					ssmDto.getCompanyCd(), ssmDto.getSsmNo(), true, ssmDto.isSsmCalcDelFlg() );
		}

		// デクリメント対象の受信データ取得
		List<SaveSendMailDto> ssmDelList =
			this.saveSendMailDao.selectCalcDelTarget( this.companyCd, timestamp );

		// デクリメント対象の受信データ分ループ
		for( SaveSendMailDto ssmDto : ssmDelList ) {

			String path =
				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				ssmDto.getCompanyCd() +
				File.separator +
				HmConst.MAIL_FOLDER_NAME +
				File.separator +
				ssmDto.getMpaNo() +
				File.separator +
				HmConst.SAVE_MAIL_FOLDER_NAME +
				File.separator +
				ssmDto.getSsmNo();

			discSize -= GrFile.getFileSize( path );

			this.saveSendMailDao.updateDiscCalcStatus(
					ssmDto.getCompanyCd(), ssmDto.getSsmNo(), ssmDto.isSsmCalcAddFlg(), true );
		}

		return discSize;
	}

/*----------------------------------------------*/
/* その他共通									*/
/*----------------------------------------------*/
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
