/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb016;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MailProFolderDao;
import jp.co.groony.hm.dao.MailProStatDao;
import jp.co.groony.hm.dao.ReceiptMailDataDao;
import jp.co.groony.hm.dao.SaveSendMailDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProStatDto;
import jp.co.groony.hm.dto.ReceiptMailDataDto;
import jp.co.groony.hm.dto.RmdLuceneIndexAddDto;
import jp.co.groony.hm.dto.SaveSendMailDto;
import jp.co.groony.hm.dto.SendMailDataDto;
import jp.co.groony.hm.dto.SmdLuceneIndexAddDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.hm.web.hmma.hmma016.MailDataDao;
import jp.co.groony.hm.web.hmma.hmma016.MailDataDto;
import jp.co.groony.hm.web.hmma.hmma016.MailStdDataDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * ジョイントメール - モバイル（メール内容）
 * @author shimajiri:2010/09/02
 * 
 */
public class Hmmb01603Logic extends Hmmb016Logic{

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * ジョイントメールアプリテーブル Dao
	 * @author shimajiri;2010/09/02
	 */
	public MailDataDao mailDataDao;
	
	/**
	 * ジョイントメール状況テーブルDao
	 * @author shimajiri;2010/09/02
	 */
	public MailProStatDao mailProStatDao;
	
	/**
	 * ジョイントメール受信メールデータテーブルDao
	 * @author shimajiri;2010/09/02
	 */
	public ReceiptMailDataDao receiptMailDataDao;
	
	/**
	 * ジョイントメールフォルダ Dao
	 * @author shimajiri2010/09/01
	 */
	public MailProFolderDao mailProFolderDao;

	/**
	 * 未送信メールデータテーブルDao
	 * @author shimajiri;2010/09/01
	 */
	public SaveSendMailDao saveSendMailDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 本文取得
	 * @author shimajiri;2010/09/02
	 * @param companyCd
	 * @param mpaNo
	 * @param mpfNo
	 * @param storageFolderName
	 * @param mailNo
	 * @return
	 * @throws IOException
	 */
	public String getMailText(Integer companyCd,Integer mpaNo,Integer mpfNo,String storageFolderName,Integer mailNo) throws IOException{
    	// メール情報格納ディレクトリパス
    	String mailDir = 
    		this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			companyCd +
			File.separator + 
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			mpaNo +
    		File.separator +
    		mpfNo +
    		File.separator + 
    		storageFolderName + 
    		File.separator + 
    		mailNo;
    	String bodyTextFilePath = mailDir + File.separator + mailNo + ".txt";
		return GrFile.getTextFile( bodyTextFilePath, "windows-31j" ).replace("\n", "<br/>");
	}
	
	/**
	 * 状況リスト取得
	 * @author shimajiri;2010/09/02
	 * @param companyCd
	 * @param mpaNo
	 * @param mpsName
	 * @return
	 */
	public List<FormListDto> getStatList(Integer companyCd, Integer mpaNo, String mpsName){
		// データ取得
		List<MailProStatDto> list = this.mailProStatDao.selectByCompanyCdMpaNo(companyCd, mpaNo, mpsName);
		// FormListDtoのリストに変換
		List<FormListDto> resList = new ArrayList<FormListDto>();
		for(MailProStatDto dto:list){
			resList.add(new FormListDto(dto.getMpsName(),dto.getMpsNo().toString()));
		}
		return resList;
	}
	
	/**
	 * 状況の更新
	 * @author shimajiri;2010/09/02
	 * @param mailList
	 */
	public int mailStatUpdate( Hmmb01603Page page , final HansokuUserDto loginHaUserDto ) throws Exception{
		
		int cnt = 0;
		
		Integer mpsNo = null;
		if( false == GrStr.isBlank( page.mpsNoInput ) ) {
			mpsNo = Integer.valueOf( page.mpsNoInput );
		}
		
		// 受信メールデータ
		if( false == page.mdDto.isSmdFlg() ) {
			// 20110128 shimajiri 更新情報セット
			ReceiptMailDataDto rmdDto = this.setPageToRmdDto( page, loginHaUserDto.getHaUserId(), page.mdDto.getConfirmOpenStatus() );			
//			ReceiptMailDataDto rmdDto = 
//				this.receiptMailDataDao.selectById( page.mdDto.getCompanyCd(), page.mdDto.getMdNo() );
			
			// 画面で選択された状況を設定
			rmdDto.setMpsNo( mpsNo );
			
			try {
				// 更新
				cnt = this.receiptMailDataDao.update( rmdDto );
			} catch( NotSingleRowUpdatedRuntimeException e ) {
				// 排他エラー
				throw new SRuntimeException("Wapp0001");
			}
			
			//******** 20110128 shimajiri 使用変更によりHmma016MailDataLogicからコピー ******//
			//// 10/02/04 ootsubo コメントが編集された場合のみ、luceneのインデックスを更新
			//// 10/07/15 ootsubo フォルダ移動時にもインデックスを更新するよう改修
			String newComment = GrStr.isBlank( page.commentInput ) == true ? "" : page.commentInput;
			String oldComment = GrStr.isBlank( page.mdDto.getComment() ) == true ? "" : page.mdDto.getComment();
			if( false == newComment.equals( oldComment ) ) {
				this.insertLuceneIndexAdd( rmdDto, page );
			}

		// 送信メールデータ
		} else {
			
			// 20110128 shimajiri 更新情報セット
			SendMailDataDto smdDto = this.setPageToSmdDto( page, loginHaUserDto.getHaUserId() );
//			SendMailDataDto smdDto = 
//				this.sendMailDataDao.selectById( page.mdDto.getCompanyCd(), page.mdDto.getMdNo() );

			// 画面で選択された状況を設定
			smdDto.setMpsNo( mpsNo );
			
			try {
				// 更新
				cnt = this.sendMailDataDao.update( smdDto );
			} catch( NotSingleRowUpdatedRuntimeException e ) {
				// 排他エラー
				throw new SRuntimeException("Wapp0001");
			}
			
			//******** 20110128 shimajiri 使用変更によりHmma016MailDataLogicからコピー ******//
			//// 10/02/04 ootsubo コメントが編集された場合のみ、luceneのインデックスを更新
			//// 10/07/15 ootsubo フォルダ移動時にもインデックスを更新するよう改修
			String newComment = GrStr.isBlank( page.commentInput ) == true ? "" : page.commentInput;
			String oldComment = GrStr.isBlank( page.mdDto.getComment() ) == true ? "" : page.mdDto.getComment();
			if( false == newComment.equals( oldComment ) ) {
				this.insertLuceneIndexAdd( smdDto, page );
			}

		}

//		// 削除対象データ取得
//		ReceiptMailDataDto receiptMailDataDto = 
//			this.receiptMailDataDao.selectById( page.mdDto.getCompanyCd(), page.mdDto.getMdNo() );
//		// データなければエラー
//		if(receiptMailDataDto == null){
//			throw new SRuntimeException("Wapp0001");
//		}
//		// 状況コードセット
//		if( true == GrStr.isBlank( page.mpsNoInput ) ) {
//			receiptMailDataDto.setMpsNo( null );
//		} else {
//			receiptMailDataDto.setMpsNo( Integer.valueOf( page.mpsNoInput ) );
//		}
//		try{
//			// 更新
//			cnt = this.receiptMailDataDao.update(receiptMailDataDto);
//		}catch(NotSingleRowUpdatedRuntimeException e){
//			// 排他エラー
//			throw new SRuntimeException("Wapp0001");
//		}
		
		return cnt;
	}
	

	/*--20110128 shimajiri--*/
	/*--更新対象を画面情報にするため追加--*/
	/**
	 * 画面入力情報をテーブルDTOに反映(受信データ)
	 * @return
	 */
	private ReceiptMailDataDto setPageToRmdDto( final Hmmb01603Page page, final String haUserId, final String confirmOpenStatus ) {
		
		ReceiptMailDataDto rmdDto = new ReceiptMailDataDto();
		
		page.mdDto = this.getMailData( page.getHansokuUserDto().getCompanyCd(), page.mdDto.getMdNo(), page.smdFlg );
		
		rmdDto.setCompanyCd( page.mdDto.getCompanyCd() );
		rmdDto.setRmdNo( page.mdDto.getMdNo() );
		rmdDto.setRmdReceptDate( page.mdDto.getMdDate() );
		rmdDto.setRmdSubject( page.mdDto.getSubjectFullLength() );
		rmdDto.setRmdFromName( page.mdDto.getName() );
		rmdDto.setRmdFromAdd( page.mdDto.getAddress() );
		rmdDto.setMpaNo( page.mdDto.getMpaNo() );
		if( null != page.mpsNoInput ) {
			rmdDto.setMpsNo( Integer.valueOf( page.mpsNoInput ) );
		} else {
			rmdDto.setMpsNo( null );
		}
		rmdDto.setMpfNo( Integer.valueOf( page.mpfNoInput ) );
		rmdDto.setHaUserId( page.haUserIdInput );
		rmdDto.setRmdAppendFlg( page.mdDto.isAppendFlg() );
		rmdDto.setRmdComment( page.commentInput );
		rmdDto.setRmdEmgFlg( page.emgFlgInput );
		rmdDto.setRmdUid( page.mdDto.getUid() );
		// コピー元と違う場所↓理由：開封フラグ(既読フラグ？)の更新はしないため。
		rmdDto.setRmdReadedFlg( page.mdDto.isReadedFlg() );
		
		rmdDto.setRmdConfirmOpenFlg( page.mdDto.isConfirmOpenFlg() );
		rmdDto.setRmdConfirmOpenStatus( confirmOpenStatus );
		rmdDto.setRmdConfirmOpenToAddress( page.mdDto.getConfirmOpenToAddress() );
		rmdDto.setRmdOriginalMessageId( page.mdDto.getOriginalMessageId() );
		rmdDto.setRmdStorageRecvName( page.mdDto.getStorageFolderName() );
		rmdDto.setRegUser( page.mdDto.getRegUser() );
		rmdDto.setRegDate( page.mdDto.getRegDate() );
		rmdDto.setUpdUser( haUserId );
		rmdDto.setTimestamp( Timestamp.valueOf( page.mailDataUpdDate ) );
		
		return rmdDto;
	}

	/**
	 * 画面入力情報をテーブルDTOに反映(送信データ)
	 * @return
	 */
	private SendMailDataDto setPageToSmdDto( final Hmmb01603Page page, final String haUserId ) {
		
		SendMailDataDto smdDto = new SendMailDataDto();
		
		page.mdDto = this.getMailData( page.getHansokuUserDto().getCompanyCd(), page.mdDto.getMdNo(), page.smdFlg );
		
		smdDto.setCompanyCd( page.mdDto.getCompanyCd() );
		smdDto.setSmdNo( page.mdDto.getMdNo() );
		smdDto.setSmdSendDate( page.mdDto.getMdDate() );
		smdDto.setSmdSubject( page.mdDto.getSubjectFullLength() );
		smdDto.setMpaNo( page.mdDto.getMpaNo() );
		if( null != page.mpsNoInput ) {
			smdDto.setMpsNo( Integer.valueOf( page.mpsNoInput ) );
		} else {
			smdDto.setMpsNo( null );
		}
		smdDto.setMpfNo( Integer.valueOf( page.mpfNoInput ) );
		smdDto.setHaUserId( page.haUserIdInput );
		smdDto.setSmdAppendFlg( page.mdDto.isAppendFlg() );
		smdDto.setSmdComment( page.commentInput );
		smdDto.setSmdConfirmOpenFlg( page.mdDto.isConfirmOpenFlg() );
		smdDto.setSmdStorageSendName( page.mdDto.getStorageFolderName() );
		smdDto.setRegUser( page.mdDto.getRegUser() );
		smdDto.setRegDate( page.mdDto.getRegDate() );
		smdDto.setUpdUser( haUserId );
		smdDto.setTimestamp( Timestamp.valueOf( page.mailDataUpdDate ) );
		
		return smdDto;
	}
	/*--↑↑↑↑↑20110128 shimajiri ここまで追加↑↑↑↑↑↑--*/

	
	/**
	 * 保存フォルダ名取得
	 * @author shimajiri;2010/09/07
	 * @param companyCd
	 * @param mpaNo
	 * @param mpfNo
	 * @return
	 */
	public String getFolderName(Integer companyCd,Integer mpaNo,Integer mpfNo){
		String res = null;
		MailProFolderDto dto = this.mailProFolderDao.selectById(companyCd, mpaNo, mpfNo);
		res = dto.getMpfName();
		return res;
	}

	/**
	 * 未送信メール取得
	 * @author shimajiri;2010/09/01
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	public List<SaveSendMailDto> getSavesendMailList(Integer companyCd,Integer mpaNo){
		return this.saveSendMailDao.selectDraftByMpaNo(
				companyCd, 
				mpaNo,
				HmConst.SORT_MP_DATE_DESC,
				-1,-1);
	}

	/**
	 * メール開封状況更新
	 * @return
	 */
	public int updateRmdReaded( final MailDataDto mdDto ) {
		
		return this.mailDataDao.updateRmdReaded( mdDto.getCompanyCd(), mdDto.getMpaNo(), mdDto.getMdNo(), true );
	}
	
	/**
	 * メールデータ(コードのみ)取得
	 * @param
	 * @return
	 */
	public MailStdDataDto selectMailDataByInputCond( final Hmmb01603Page page, final Integer companyCd, final int offsetFrom )
	throws IOException {
		// 状態『処理済み』の状態番号を取得
		Integer mpsNoStatEnd =
			this.mailProStatDao.selectByMpsName( 
					companyCd, 
					page.selMpaNo, 
					HmConst.MP_STD_STAT_END );
		
		String mpsNoCondRecv = this.getSelectSQLMpsNoCondition( page.mpsNo, mpsNoStatEnd, false );
		String mpsNoCondSend = this.getSelectSQLMpsNoCondition( page.mpsNo, mpsNoStatEnd, true );

    	// 添付有無フラグ
    	Boolean appendFlg = null;
		
    	// フォルダ名取得
    	if( true == GrStr.isBlank( page.selMpfName ) ) {
			MailProFolderDto mailProFolderDto = page.hmMailProFolderLogic.getMpfDto( page.getHansokuUserDto().getCompanyCd(), page.selMpaNo, page.selMpfNo );
			if( null != mailProFolderDto ) {
				page.selMpfName = mailProFolderDto.getMpfName();
			}
		}
    	
		// 受信
		if( true == HmConst.MP_STD_FOLDER_REC.equals( page.selMpfName ) ) {
			
			List<Integer> rmdNoList = null;
			
			return this.mailStdDataDao.selectRmdNoByInputCond(
					companyCd,
					page.selMpaNo,
					page.selMpfNo,
					mpsNoCondRecv,
					rmdNoList,
					null,
					null,
					null,
					appendFlg,
					HmConst.SORT_MP_DATE_DESC,
					offsetFrom);
			
		// 送信
		} else if( true == HmConst.MP_STD_FOLDER_SEND.equals( page.selMpfName ) ) {
			
			List<Integer> smdNoList = null;
			
			return this.mailStdDataDao.selectSmdNoByInputCond(
					companyCd,
					page.selMpaNo,
					page.selMpfNo,
					mpsNoCondSend,
					smdNoList,
					null,
					null,
					null,
					appendFlg,
					HmConst.SORT_MP_DATE_DESC,
					offsetFrom);
			
		// ごみ箱
		} else if( true == HmConst.MP_STD_FOLDER_BOX.equals( page.selMpfName ) ) {
			
			List<Integer> rmdNoList = null;
			List<Integer> smdNoList = null;
			
			return this.mailStdDataDao.selectMdNoByInputCond(
					companyCd,
					page.selMpaNo,
					page.selMpfNo,
					mpsNoCondRecv,
					mpsNoCondSend,
					rmdNoList,
					smdNoList,
					null,
					null,
					null,
					appendFlg,
					HmConst.SORT_MP_DATE_DESC,
					offsetFrom);
			
		// その他フォルダ	
		} else {
			
			List<Integer> rmdNoList = null;
			List<Integer> smdNoList = null;
			
			return this.mailStdDataDao.selectMdNoByInputCond(
					companyCd,
					page.selMpaNo,
					page.selMpfNo,
					mpsNoCondRecv,
					mpsNoCondSend,
					rmdNoList,
					smdNoList,
					null,
					null,
					null,
					appendFlg,
					HmConst.SORT_MP_DATE_DESC,
					offsetFrom);
		}
	}
	
	/**
	 * メール情報取得
	 * (更新対象として保持)
	 * @param page
	 * @param loginHaUserDto
	 * @return
	 */
	public MailDataDto getMailData( final Integer companyCd, final Integer mdNo, final boolean smdFlg ) {
		
		MailDataDto mdDto = new MailDataDto();
		
		// 受信データ
		if( false == smdFlg ) {
			mdDto = this.mailDataDao.selectRmdByRmdNo( companyCd, mdNo );
			mdDto.setStorageFolderName( mdDto.getStorageFolderName() == null ? HmConst.RECV_MAIL_FOLDER_NAME : mdDto.getStorageFolderName() );
			
		// 送信データ
		} else {
			mdDto = this.mailDataDao.selectSmdBySmdNo( companyCd, mdNo );
			mdDto.setStorageFolderName( mdDto.getStorageFolderName() == null ? HmConst.SEND_MAIL_FOLDER_NAME : mdDto.getStorageFolderName() );
		}
		
		return mdDto;
	}

	/**
	 * ユーザIDからユーザ名を取得
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	public String selectHaUserName( final Integer companyCd, final String haUserId ) {
		
		HansokuUserDto haUserDto = 
			this.hansokuUserDao.selectById( companyCd, haUserId );
		
		if( null == haUserDto ) {
			return haUserId;
		}
		
		return haUserDto.getHaUserName();
	}
	
	
	/*--20110128 shimajiri--*/
	/*--更新対象のルシーンへの追加--*/
	/**
	 * 送信メールluceneインデックス更新予定データ登録
	 * @param smdDto
	 * @param hmmb01603page
	 */
	private void insertLuceneIndexAdd( final SendMailDataDto smdDto, final Hmmb01603Page page ) throws IOException {
	
		HmProp hmProp = new HmProp();
		String lucenePath =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			smdDto.getCompanyCd() +
			File.separator + 
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			smdDto.getMpaNo() +
			File.separator  +
			smdDto.getMpfNo() +
			File.separator  +
			smdDto.getSmdStorageSendName() +
			File.separator  +
			HmConst.LUCENE_ROOT;
		String lucenePathSrc =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			page.mdDto.getCompanyCd() +
			File.separator + 
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			page.mdDto.getMpaNo() +
			File.separator  +
			page.mdDto.getMpfNo() +
			File.separator  +
			( GrStr.isBlank( page.mdDto.getStorageFolderName() ) == true ? HmConst.RECV_MAIL_FOLDER_NAME : page.mdDto.getStorageFolderName() ) +
			File.separator  +
			HmConst.LUCENE_ROOT;
		
		SmdLuceneIndexAddDto dto = 
			this.smdLuceneIndexAddDao.selectById( smdDto.getCompanyCd(), smdDto.getMpaNo(), smdDto.getSmdNo() );
		if( null != dto ) {
			if( false == GrStr.isBlank( dto.getLucenePathOld() ) ) {
				lucenePathSrc = dto.getLucenePathOld();
			}
			this.smdLuceneIndexAddDao.delete( dto );
		}
		
		SmdLuceneIndexAddDto sliaDto = new SmdLuceneIndexAddDto();
		sliaDto.setCompanyCd( smdDto.getCompanyCd() );
		sliaDto.setMpaNo( smdDto.getMpaNo() );
		sliaDto.setSmdNo( smdDto.getSmdNo() );
		sliaDto.setUpdKbn( HmConst.MAIL_LUCENE_INDEX_UPD_KBN_INS );
		sliaDto.setRegUser( "system" );
		sliaDto.setRegDate( GrDate.getSysTimestamp() );
		sliaDto.setUpdUser( "system" );
		sliaDto.setTimestamp( GrDate.getSysTimestamp() );
		sliaDto.setMpfNo( smdDto.getMpfNo() );
		sliaDto.setLucenePath( lucenePath );
		sliaDto.setLucenePathOld( lucenePathSrc );
		sliaDto.setStorageSendName( smdDto.getSmdStorageSendName() );
    	
    	this.smdLuceneIndexAddDao.insert( sliaDto );
	}

	
	/**
	 * 受信メールluceneインデックス作成予定データ登録
	 * @param rmdDto
	 * @param hmmb01603page
	 */
	private void insertLuceneIndexAdd( final ReceiptMailDataDto rmdDto, final Hmmb01603Page page ) throws IOException {
		
		HmProp hmProp = new HmProp();
		String lucenePath =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			rmdDto.getCompanyCd() +
			File.separator + 
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			rmdDto.getMpaNo() +
			File.separator  +
			rmdDto.getMpfNo() +
			File.separator  +
			rmdDto.getRmdStorageRecvName() +
			File.separator  +
			HmConst.LUCENE_ROOT;
		String lucenePathSrc =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			page.mdDto.getCompanyCd() +
			File.separator + 
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			page.mdDto.getMpaNo() +
			File.separator  +
			page.mdDto.getMpfNo() +
			File.separator  +
			( GrStr.isBlank( page.mdDto.getStorageFolderName() ) == true ? HmConst.RECV_MAIL_FOLDER_NAME : page.mdDto.getStorageFolderName() ) +
			File.separator  +
			HmConst.LUCENE_ROOT;
		
		RmdLuceneIndexAddDto dto = 
			this.rmdLuceneIndexAddDao.selectById( rmdDto.getCompanyCd(), rmdDto.getMpaNo(), rmdDto.getRmdNo() );
		if( null != dto ) {
			if( false == GrStr.isBlank( dto.getLucenePathOld() ) ) {
				lucenePathSrc = dto.getLucenePathOld();
			}
			this.rmdLuceneIndexAddDao.delete( dto );
		}
		
		RmdLuceneIndexAddDto rliaDto = new RmdLuceneIndexAddDto();
		rliaDto.setCompanyCd( rmdDto.getCompanyCd() );
		rliaDto.setMpaNo( rmdDto.getMpaNo() );
		rliaDto.setRmdNo( rmdDto.getRmdNo() );
		rliaDto.setUpdKbn( HmConst.MAIL_LUCENE_INDEX_UPD_KBN_INS );
		rliaDto.setRegUser( "system" );
		rliaDto.setRegDate( GrDate.getSysTimestamp() );
		rliaDto.setUpdUser( "system" );
		rliaDto.setTimestamp( GrDate.getSysTimestamp() );
		rliaDto.setMpfNo( rmdDto.getMpfNo() );
		rliaDto.setLucenePath( lucenePath );
		rliaDto.setLucenePathOld( lucenePathSrc );
		rliaDto.setStorageRecvName( rmdDto.getRmdStorageRecvName() );
    	
    	this.rmdLuceneIndexAddDao.insert( rliaDto );
	}
	/*--↑↑↑↑↑20110128 shimajiri ここまで追加↑↑↑↑↑↑--*/
	
}
