/**
 *
 */
package jp.co.groony.hm.logic;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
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
import jp.co.groony.util.GrFile;



/**
 * ディスク使用容量更新
 *
 * @author ikemoto
 */
public class HmMailProUpdMailBoxUsedSizeLogic{

/*----------------------------------------------*/
/* ロジック等    								*/
/*----------------------------------------------*/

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
	private CompanyDao companyDao;

/*----------------------------------------------*/
/* JM関連DAO    								*/
/*----------------------------------------------*/
	/**
	 * メールアカウントテーブルDAO
	 */
	private MailProAppDao mailProAppDao;

	/**
	 * メールフォルダテーブルDAO
	 */
	private MailProFolderDao mailProFolderDao;

	/**
	 * 受信メールTBL DAO
	 */
	private ReceiptMailDataDao receiptMailDataDao;

	/**
	 * 送信メールTBL DAO
	 */
	private SendMailDataDao sendMailDataDao;

	/**
	 * メールテンプレートTBL DAO
	 */
	private MailProTemplateDao mailProTemplateDao;

	/**
	 * 未送信メールTBL DAO
	 */
	private SaveSendMailDao saveSendMailDao;

/*----------------------------------------------*/
/* その他変数    								*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

/*----------------------------------------------*/
/* JMディスク使用容量計算						*/
/*----------------------------------------------*/
	/**
	 * JMディスク使用量更新
	 */
	public void updMailBoxUsedSize(Timestamp timestamp) throws IOException {

		//テーブルmail_pro_folderでロックが掛かるので容量計算しない
		/*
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
			this.companyDao.updateMailBoxUsedSize( this.companyCd, discSize );
		}
		*/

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
	 * @return companyDao
	 */
	public CompanyDao getCompanyDao() {
		return companyDao;
	}

	/**
	 * @param companyDao セットする companyDao
	 */
	public void setCompanyDao(CompanyDao companyDao) {
		this.companyDao = companyDao;
	}

	/**
	 * @return mailProAppDao
	 */
	public MailProAppDao getMailProAppDao() {
		return mailProAppDao;
	}

	/**
	 * @param mailProAppDao セットする mailProAppDao
	 */
	public void setMailProAppDao(MailProAppDao mailProAppDao) {
		this.mailProAppDao = mailProAppDao;
	}

	/**
	 * @return mailProFolderDao
	 */
	public MailProFolderDao getMailProFolderDao() {
		return mailProFolderDao;
	}

	/**
	 * @param mailProFolderDao セットする mailProFolderDao
	 */
	public void setMailProFolderDao(MailProFolderDao mailProFolderDao) {
		this.mailProFolderDao = mailProFolderDao;
	}

	/**
	 * @return receiptMailDataDao
	 */
	public ReceiptMailDataDao getReceiptMailDataDao() {
		return receiptMailDataDao;
	}

	/**
	 * @param receiptMailDataDao セットする receiptMailDataDao
	 */
	public void setReceiptMailDataDao(ReceiptMailDataDao receiptMailDataDao) {
		this.receiptMailDataDao = receiptMailDataDao;
	}

	/**
	 * @return sendMailDataDao
	 */
	public SendMailDataDao getSendMailDataDao() {
		return sendMailDataDao;
	}

	/**
	 * @param sendMailDataDao セットする sendMailDataDao
	 */
	public void setSendMailDataDao(SendMailDataDao sendMailDataDao) {
		this.sendMailDataDao = sendMailDataDao;
	}

	/**
	 * @return mailProTemplateDao
	 */
	public MailProTemplateDao getMailProTemplateDao() {
		return mailProTemplateDao;
	}

	/**
	 * @param mailProTemplateDao セットする mailProTemplateDao
	 */
	public void setMailProTemplateDao(MailProTemplateDao mailProTemplateDao) {
		this.mailProTemplateDao = mailProTemplateDao;
	}

	/**
	 * @return saveSendMailDao
	 */
	public SaveSendMailDao getSaveSendMailDao() {
		return saveSendMailDao;
	}

	/**
	 * @param saveSendMailDao セットする saveSendMailDao
	 */
	public void setSaveSendMailDao(SaveSendMailDao saveSendMailDao) {
		this.saveSendMailDao = saveSendMailDao;
	}

	/**
	 * @return companyCd
	 */
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

}
