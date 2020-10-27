/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProStatDto;
import jp.co.groony.hm.dto.ReceiptMailDataDto;
import jp.co.groony.hm.dto.RmdLuceneIndexAddDto;
import jp.co.groony.hm.dto.SendMailDataDto;
import jp.co.groony.hm.dto.SmdLuceneIndexAddDto;
import jp.co.groony.hm.dto.UserServicePartDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.hm.web.hmma.logic.HmmaCommonLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SQLRuntimeException;





/**
 * メール内容の表示画面ロジック スーパークラス
 * @author ootsubo
 *
 */
public class Hmma016MailDetailLogic extends Hmma016Logic {

	/**
	 * Hmmaサブシステム共通ロジック
	 */
	public transient HmmaCommonLogic hmmaCommonLogic;

	/**
	 * データ削除ではなくゴミ箱への移動を示すフラグ
	 */
	private boolean moveDustBox;

	/**
	 * メール情報取得
	 * (更新対象として保持)
	 * @param page
	 * @param loginHaUserDto
	 * @return
	 */
	public MailDataDto getMailData( final Hmma016MailDetailPage page, final Integer companyCd ) {

		MailDataDto mdDto = new MailDataDto();

		// 受信データ
		if( false == page.smdFlg ) {
			mdDto = this.mailDataDao.selectRmdByRmdNo( companyCd, page.mailNo );
			mdDto.setStorageFolderName( mdDto.getStorageFolderName() == null ? HmConst.RECV_MAIL_FOLDER_NAME : mdDto.getStorageFolderName() );

		// 送信データ
		} else {
			mdDto = this.mailDataDao.selectSmdBySmdNo( companyCd, page.mailNo );
			mdDto.setStorageFolderName( mdDto.getStorageFolderName() == null ? HmConst.SEND_MAIL_FOLDER_NAME : mdDto.getStorageFolderName() );
		}

		return mdDto;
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
	 * メール情報更新
	 */
	public int updMailData( final Hmma016MailDetailPage page, final HansokuUserDto loginHaUserDto )
	throws Exception {

		// 更新件数
		int cnt = 0;
		// フォルダ移動の有無
		boolean mpfMove = false;
		// 移動後のフォルダ番号
		Integer mpfNoTo = null;
		// 格納フォルダ情報
		String storageFolderNameDest = page.mdDto.getStorageFolderName();
		String storageFolderNameSrc = page.mdDto.getStorageFolderName();
		Integer storageFolderCnt = 0;

		try {

			// 受信データ
			if( false == page.smdFlg ) {

				ReceiptMailDataDto rmdDto = this.setPageToRmdDto( page, loginHaUserDto.getHaUserId(), page.mdDto.getConfirmOpenStatus() );

				if( false == page.mdDto.getMpfNo().equals( rmdDto.getMpfNo() ) ) {
					mpfMove = true;
					mpfNoTo = rmdDto.getMpfNo();

					MailProFolderDto mpfDto =
						this.mailProFolderDao.selectById( loginHaUserDto.getCompanyCd(), rmdDto.getMpaNo(), mpfNoTo );

					// 10/07/11 ootsubo ext3 ディレクトリ上限対応
					// 移動先のフォルダ情報設定
					if( true == GrStr.isBlank( mpfDto.getMpfStorageRecvName() ) ) {
				   		int storageCnt =
					   		this.receiptMailDataDao.selectCntByMpf(
					   				mpfDto.getCompanyCd(),
					   				mpfDto.getMpaNo(),
					   				mpfDto.getMpfNo() );

				   		if( HmConst.MPF_DIRECTORY_LIMIT <= storageCnt ) {
				   			storageFolderNameDest = HmConst.RECV_MAIL_FOLDER_NAME + "2";
				   			storageFolderCnt = 1;
					   	} else {
					   		storageFolderNameDest = HmConst.RECV_MAIL_FOLDER_NAME;
					   		storageFolderCnt = storageCnt + 1;
					   	}
					} else {
						if( HmConst.MPF_DIRECTORY_LIMIT <= mpfDto.getMpfStorageRecvCnt() ) {
							if( 4 < mpfDto.getMpfStorageRecvName().length() ) {
								storageFolderNameDest =
									mpfDto.getMpfStorageRecvName().substring( 0, 4 )
									+ ( Integer.parseInt( mpfDto.getMpfStorageRecvName().substring( 4 ) ) + 1 );
				   			} else {
				   				storageFolderNameDest =	mpfDto.getMpfStorageRecvName() + "2";
				   			}
							storageFolderCnt = 1;
						} else {
							storageFolderNameDest = mpfDto.getMpfStorageRecvName();
							storageFolderCnt = mpfDto.getMpfStorageRecvCnt() + 1;
						}
					}
					rmdDto.setRmdStorageRecvName( storageFolderNameDest );
					this.mailProFolderDao.updateStorageInfoRecv(
							mpfDto.getCompanyCd(), mpfDto.getMpaNo(), mpfDto.getMpfNo(),
							storageFolderNameDest, storageFolderCnt );

					if( true == HmConst.MP_STD_FOLDER_BOX.equals( mpfDto.getMpfName() ) ) {
						rmdDto.setRmdDelFlg( true );
					} else {
						rmdDto.setRmdDelFlg( false );
					}
				}

				// 処理済みに設定する場合、開封状況を既読に更新する。
				MailProStatDto mpsDto =
					this.mailProStatDao.selectById( page.getHansokuUserDto().getCompanyCd(), page.selMpaNo, rmdDto.getMpsNo() );
				if( true == HmConst.MP_STD_STAT_END.equals( mpsDto.getMpsName() ) ) {
					rmdDto.setRmdReadedFlg( true );
				}

				cnt = this.receiptMailDataDao.update( rmdDto );

				// 10/02/04 ootsubo コメントが編集された場合のみ、luceneのインデックスを更新
				// 10/07/15 ootsubo フォルダ移動時にもインデックスを更新するよう改修
				String newComment = GrStr.isBlank( page.commentInput ) == true ? "" : page.commentInput;
				String oldComment = GrStr.isBlank( page.mdDto.getComment() ) == true ? "" : page.mdDto.getComment();
				if( false == newComment.equals( oldComment ) || false == Integer.valueOf( page.mpfNoInput ).equals( page.mdDto.getMpfNo() ) ) {
					this.insertLuceneIndexAdd( rmdDto, page );
				}

			// 送信データ
			} else {
				SendMailDataDto smdDto = this.setPageToSmdDto( page, loginHaUserDto.getHaUserId() );

				if( false == page.mdDto.getMpfNo().equals( smdDto.getMpfNo() ) ) {
					mpfMove = true;
					mpfNoTo = smdDto.getMpfNo();

					MailProFolderDto mpfDto =
						this.mailProFolderDao.selectById( loginHaUserDto.getCompanyCd(), smdDto.getMpaNo(), mpfNoTo );

					// 10/07/11 ootsubo ext3 ディレクトリ上限対応
					// 移動先のフォルダ情報設定
					if( true == GrStr.isBlank( mpfDto.getMpfStorageSendName() ) ) {
				   		int storageCnt =
					   		this.sendMailDataDao.selectCntByMpf(
					   				mpfDto.getCompanyCd(),
					   				mpfDto.getMpaNo(),
					   				mpfDto.getMpfNo() );

				   		if( HmConst.MPF_DIRECTORY_LIMIT <= storageCnt ) {
				   			storageFolderNameDest = HmConst.SEND_MAIL_FOLDER_NAME + "2";
				   			storageFolderCnt = 1;
					   	} else {
					   		storageFolderNameDest = HmConst.SEND_MAIL_FOLDER_NAME;
					   		storageFolderCnt = storageCnt + 1;
					   	}
					} else {
						if( HmConst.MPF_DIRECTORY_LIMIT <= mpfDto.getMpfStorageSendCnt() ) {
							if( 4 < mpfDto.getMpfStorageSendName().length() ) {
								storageFolderNameDest =
									mpfDto.getMpfStorageSendName().substring( 0, 4 )
									+ ( Integer.parseInt( mpfDto.getMpfStorageSendName().substring( 4 ) ) + 1 );
				   			} else {
				   				storageFolderNameDest =	mpfDto.getMpfStorageSendName() + "2";
				   			}
							storageFolderCnt = 1;
						} else {
							storageFolderNameDest = mpfDto.getMpfStorageSendName();
							storageFolderCnt = mpfDto.getMpfStorageSendCnt() + 1;
						}
					}
					smdDto.setSmdStorageSendName( storageFolderNameDest );
					this.mailProFolderDao.updateStorageInfoSend(
							mpfDto.getCompanyCd(), mpfDto.getMpaNo(), mpfDto.getMpfNo(),
							storageFolderNameDest, storageFolderCnt );

					if( true == HmConst.MP_STD_FOLDER_BOX.equals( mpfDto.getMpfName() ) ) {
						smdDto.setSmdDelFlg( true );
					} else {
						smdDto.setSmdDelFlg( false );
					}
				}

				cnt = this.sendMailDataDao.update( smdDto );

				// 10/02/04 ootsubo コメントが編集された場合のみ、luceneのインデックスを更新
				// 10/07/15 ootsubo フォルダ移動時にもインデックスを更新するよう改修
				String newComment = GrStr.isBlank( page.commentInput ) == true ? "" : page.commentInput;
				String oldComment = GrStr.isBlank( page.mdDto.getComment() ) == true ? "" : page.mdDto.getComment();
				if( false == newComment.equals( oldComment ) || false == Integer.valueOf( page.mpfNoInput ).equals( page.mdDto.getMpfNo() ) ) {
					this.insertLuceneIndexAdd( smdDto, page );
				}
			}

		} catch( NotSingleRowUpdatedRuntimeException e ){
			// 排他エラー
//			throw new SRuntimeException( "Wapp0001" );
			return -100;
		}

		// ファイルを移動
		if( true == mpfMove ) {
			this.moveFolder(
					loginHaUserDto.getCompanyCd(), page.mdDto.getMpaNo(), page.mdDto.getMpfNo(), mpfNoTo, page.mdDto.getMdNo(), page.smdFlg,
					storageFolderNameDest, storageFolderNameSrc );
		}

		return cnt;
	}

	/**
	 * メール情報（状況）更新
	 */
	public int updMailDataStat( final Hmma016MailDetailPage page, final HansokuUserDto loginHaUserDto )
	throws Exception {

		// 更新件数
		int cnt = 0;

		try {

			// 受信データ
			if( false == page.smdFlg ) {

				ReceiptMailDataDto rmdDto = this.receiptMailDataDao.selectById( loginHaUserDto.getCompanyCd(), page.mdDto.getMdNo() );
				Integer mpsNo =
					this.mailProStatDao.selectByMpsName( page.getHansokuUserDto().getCompanyCd(), page.selMpaNo, HmConst.MP_STD_STAT_END );
				rmdDto.setMpsNo( mpsNo );
				rmdDto.setHaUserId( page.haUserIdInput );
				rmdDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
				rmdDto.setTimestamp( Timestamp.valueOf( page.mailDataUpdDate ) );

				// 処理済みに設定する場合、開封状況を既読に更新する。
				MailProStatDto mpsDto =
					this.mailProStatDao.selectById( page.getHansokuUserDto().getCompanyCd(), page.selMpaNo, rmdDto.getMpsNo() );
				if( true == HmConst.MP_STD_STAT_END.equals( mpsDto.getMpsName() ) ) {
					rmdDto.setRmdReadedFlg( true );
				}

				cnt = this.receiptMailDataDao.update( rmdDto );

			// 送信データ
			} else {

				SendMailDataDto smdDto = this.sendMailDataDao.selectById( loginHaUserDto.getCompanyCd(), page.mdDto.getMdNo() );
				Integer mpsNo =
					this.mailProStatDao.selectByMpsName( page.getHansokuUserDto().getCompanyCd(), page.selMpaNo, HmConst.MP_STD_STAT_END );
				smdDto.setMpsNo( mpsNo );
				smdDto.setHaUserId( page.haUserIdInput );
				smdDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
				smdDto.setTimestamp( Timestamp.valueOf( page.mailDataUpdDate ) );

				cnt = this.sendMailDataDao.update( smdDto );
			}

		} catch( NotSingleRowUpdatedRuntimeException e ){
			// 排他エラー
//			throw new SRuntimeException( "Wapp0001" );
			return -100;
		}

		return cnt;
	}

	/**
	 * 開封確認状況更新
	 * @param sendConfirmOpenFlg
	 */
	public void updConfirmOpenStatus( final Hmma016MailDetailPage page, final boolean sendConfirmOpenFlg ) {

		String confirmOpenStatus = sendConfirmOpenFlg == true ?  HmConst.CONFIRM_OPEN_STATUS_END : HmConst.CONFIRM_OPEN_STATUS_NOT;

		ReceiptMailDataDto rmdDto = this.setPageToRmdDto( page, page.getHansokuUserDto().getHaUserId(), confirmOpenStatus );

		// 開封確認メール送信
		if( true == sendConfirmOpenFlg ) {

			// 送信者情報
			MailProAppDto mpaDto =
				this.mailProAppDao.selectById( page.getHansokuUserDto().getCompanyCd(), page.selMpaNo );

			String account = GrStr.isBlank( mpaDto.getSmtpAccount() ) == true ? mpaDto.getMpaAccount() : mpaDto.getSmtpAccount();
			String password = GrStr.isBlank( mpaDto.getSmtpPassword() ) == true ? mpaDto.getMpaPassword() : mpaDto.getSmtpPassword();
			this.hmMailSender.setSmtpSvrInfo(
					mpaDto.getSmtpServer(),
					account,
					password,
					mpaDto.getSmtpPort(),
					mpaDto.isSmtpAuth() == true ? "true" : "false",
					HmConst.CONTENT_TYPE_REPORT,
					mpaDto.isSmtpsFlg() );

			// 宛先
			List<String> toList = new ArrayList<String>();
			toList.add( rmdDto.getRmdConfirmOpenToAddress() );
			// 本文
			String to = "";
			if( false == GrStr.isBlank( page.toInfoDisp ) ) {
				to = page.toInfoDisp.replaceAll( "【", "<" );
				to = to.replaceAll( "】", ">" );
			}
			String cc = "";
			if( false == GrStr.isBlank( page.ccInfoDisp ) ) {
				cc = page.ccInfoDisp.replaceAll( "【", "<" );
				cc = cc.replaceAll( "】", ">" );
			}
			String sendText =
				String.format(
						this.hmCommonLogic.getStrParam(null, null, "mail.text.confirm.open"),
						GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyy/MM/dd HH:mm" ),
						GrStr.unSanitizing( page.subjectDisp ),
						page.mdDateDisp,
						to,
						cc );

			// 送信情報を設定
			this.hmMailSender.setSendMailInfo(
					"開封確認メール：" + rmdDto.getRmdSubject(),	// 件名
					sendText,						// 内容
					toList, 						// 宛先(TO)
					null,							// 宛先(CC)
					null,							// 宛先(BCC)
					mpaDto.getMpaMailAddress(), 	// 送信者アドレス
					mpaDto.getMpaName(), 			// 送信者名
					null,							// 添付ファイル
					null,
					false,
					null,
					null
					);

			// messageId
			this.hmMailSender.setReportOriginalMessageId( page.mdDto.getOriginalMessageId() );

			// 送信
			this.hmMailSender.send();
		}

		this.receiptMailDataDao.update( rmdDto );
	}

	/**
	 * 画面入力情報をテーブルDTOに反映(受信データ)
	 * @return
	 */
	private ReceiptMailDataDto setPageToRmdDto( final Hmma016MailDetailPage page, final String haUserId, final String confirmOpenStatus ) {

		ReceiptMailDataDto rmdDto = new ReceiptMailDataDto();

		page.mdDto = this.getMailData( page.getHansokuUserDto().getCompanyCd(), page.mailNo, page.smdFlg );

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
		if( null == page.readedStsInput
				|| true == HmConst.MAIL_READ_STS_NO.equals( page.readedStsInput ) ) {
			rmdDto.setRmdReadedFlg( false );
		} else {
			rmdDto.setRmdReadedFlg( true );
		}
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
	private SendMailDataDto setPageToSmdDto( final Hmma016MailDetailPage page, final String haUserId ) {

		SendMailDataDto smdDto = new SendMailDataDto();

		page.mdDto = this.getMailData( page.getHansokuUserDto().getCompanyCd(), page.mailNo, page.smdFlg );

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

	/**
	 * メール関連ファイルを移動する
	 */
	private void moveFolder
	( final Integer companyCd, final Integer mpaNo,
			final Integer mpfNoFrom, final Integer mpfNoTo, final Integer mdNo, final boolean smdFlg,
			final String storageFolderNameDest, final String storageFolderNameSrc )
	throws Exception {

		Hashtable<String, String> bkDirHt = new Hashtable<String, String>();
		List<String> moveList = new ArrayList<String>();
		List<String> bkList = new ArrayList<String>();
		List<String> toList = new ArrayList<String>();

		boolean error = false;
		Exception ex = new Exception();

		try {
			// メールフォルダ
			String mailDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				companyCd +
				File.separator +
				HmConst.MAIL_FOLDER_NAME;

			// 移動先フォルダ
			String toDir =
				mailDir +
				File.separator +
				mpaNo +
				File.separator +
				mpfNoTo +
				File.separator +
				storageFolderNameDest;

			// 存在しなければ作成する
			GrFile.makeDirectory( toDir );

			// 移動元ディレクトリ
			String mailFromDir =
				mailDir +
				File.separator +
				mpaNo +
				File.separator +
				mpfNoFrom +
				File.separator +
				storageFolderNameSrc +
				File.separator +
				mdNo;

			// メールファイルバックアップ
			String mailDataBkDir = mailFromDir + HmConst.MAIL_BK_NAME;
			GrFile.copyDirectory( mailFromDir, mailDataBkDir );
			bkDirHt.put( mailFromDir, mailDataBkDir );
			bkList.add( mailDataBkDir );
			moveList.add( mailFromDir );

			// 移動
			String mailToDir =
				toDir +
				File.separator +
				mdNo;
			toList.add( mailToDir );
			GrFile.moveDirectory( mailFromDir, mailToDir );

		} catch( Exception e ) {

			error = true;
			ex = e;

			try {
				for( String dir : moveList ) {

					String bkDir = bkDirHt.get( dir );

					// メールファイルリストア
					GrFile.moveDirectory( bkDir, dir );
				}

				for( String dir : toList ) {
					// 移動先のフォルダを削除
					GrFile.del( dir );
				}
			} catch( Exception ee ) {
				throw ee;
			}

		} finally {

			// バックアップフォルダ削除
			try {
				for( String dir : bkList ) {

					// 削除
					GrFile.del( dir );
				}
			} catch( Exception e ) {
				throw e;
			}
		}

		// メソッド内でエラーをcatchしているので、
		// エラー時はExceptinをthrowする。
		if( true == error ) {
			throw ex;
		}
	}

	/**
	 * アドレス帳の登録権限判断
	 * @return
	 * 		true  : 許可しない
	 * 		false : 許可する
	 */
	public boolean validateAddressAuth( final HansokuUserDto haUserDto, final String kyaMailAddress ) {

//		boolean alreadyFlg = this.validateAddressIns( haUserDto, kyaMailAddress );
//		if( true == alreadyFlg ) {
//			return true;
//		}

		// 顧客登録数の上限判断
		CompanyDto companyDto =
			this.companyDao.selectById( haUserDto.getCompanyCd() );
		if( null != companyDto ) {
			if( null == companyDto.getCoKokyakuRecordCnt() ) {
				return true;
			} else {
				HanyouMastDto hanyouMastDto =
					this.hanyouMastDao.selectById( HmConst.HCD_KOKYAKU_RECORD_CNT, String.valueOf( companyDto.getCoKokyakuRecordCnt() ) );
				int kokyakuCnt = this.kokyakuDao.selectByCompanyCd( haUserDto.getCompanyCd() );
				if( kokyakuCnt >= Integer.valueOf( hanyouMastDto.getItemName() ) ) {
					return true;
				}
			}
		} else {
			return true;
		}

		// 権限チェック
		UserServicePartDto uspDto =
			this.userServicePartDao.selectByServiceFunc(
					haUserDto.getHaUserId(),
					haUserDto.getCompanyCd(),
					HmConst.SERVICE_CD_KOKYAKU,
					HmConst.FUNC_CD_CSTM_MAIL_ADD );

		if( null == uspDto ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * アドレスの重複チェック
	 * @return
	 * 		true  : 重複
	 * 		false : 重複していない
	 */
	public boolean validateAddressIns( final HansokuUserDto haUserDto, final String kyaMailAddress ) {

		// アドレスの重複チェック
		KokyakuDto kyaDto =
			this.kokyakuDao.selByMailAddress( haUserDto.getCompanyCd(), kyaMailAddress );
		if( null != kyaDto ) {
//			throw new SRuntimeException("Wapp1168");
			return true;
		}

		return false;
	}

	/**
	 * メールデータ(コードのみ)取得
	 * @param
	 * @return
	 */
	public MailStdDataDto selectMailDataByInputCond( final Hmma016MailDetailPage page, final Integer companyCd, final int offsetFrom )
	throws IOException {

		// 状態『処理済み』の状態番号を取得
		Integer mpsNoStatEnd =
			this.mailProStatDao.selectByMpsName(
					companyCd,
					page.selMpaNo,
					HmConst.MP_STD_STAT_END );

		String mpsNoCondRecv = this.getSelectSQLMpsNoCondition( page.mpsNo, mpsNoStatEnd, false );
		String mpsNoCondSend = this.getSelectSQLMpsNoCondition( page.mpsNo, mpsNoStatEnd, true );

		MailProFolderDto mpfDto =
			this.mailProFolderDao.selectById( companyCd, page.selMpaNo, page.selMpfNo );

	   	// Lucene検索クエリ生成
    	String queryString = this.makeLuceneQuery( page );

    	// 添付有無フラグ
    	Boolean appendFlg = null;
    	if( false == GrStr.isBlank( page.searchAppend ) ) {
    		if( true == Hmma01600Page.SEARCH_APPEND_NOT_EXSIT.equals( page.searchAppend ) ) {
    			appendFlg = false;
    		} else {
    			appendFlg = true;
    		}
    	}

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
			if( null != queryString ) {
				rmdNoList = this.luceneSearch( companyCd, page.selMpaNo, mpfDto, false, queryString );
				if( null == rmdNoList || 0 == rmdNoList.size() ) {
					return null;
				}
			}

			return this.mailStdDataDao.selectRmdNoByInputCond(
					companyCd,
					page.selMpaNo,
					page.selMpfNo,
					mpsNoCondRecv,
					rmdNoList,
					page.haUserId,
					page.searchTermSta,
					page.searchTermEnd,
					appendFlg,
					page.sortType01600,
					offsetFrom);

		// 送信
		} else if( true == HmConst.MP_STD_FOLDER_SEND.equals( page.selMpfName ) ) {

			List<Integer> smdNoList = null;
			if( null != queryString ) {
				smdNoList = this.luceneSearch( companyCd, page.selMpaNo, mpfDto, true, queryString );
				if( null == smdNoList || 0 == smdNoList.size() ) {
					return null;
				}
			}

			return this.mailStdDataDao.selectSmdNoByInputCond(
					companyCd,
					page.selMpaNo,
					page.selMpfNo,
					mpsNoCondSend,
					smdNoList,
					page.haUserId,
					page.searchTermSta,
					page.searchTermEnd,
					appendFlg,
					page.sortType01600,
					offsetFrom);

		// ごみ箱
		} else if( true == HmConst.MP_STD_FOLDER_BOX.equals( page.selMpfName ) ) {

			List<Integer> rmdNoList = null;
			List<Integer> smdNoList = null;
			if( null != queryString ) {
				rmdNoList = this.luceneSearch( companyCd, page.selMpaNo, mpfDto, false, queryString );
				smdNoList = this.luceneSearch( companyCd, page.selMpaNo, mpfDto, true, queryString );
			}
			if( ( null == rmdNoList || 0 == rmdNoList.size() )
					&& ( null == smdNoList || 0 == smdNoList.size() )
					&& null != queryString ) {
				return null;
			}
			if( null != rmdNoList && null != smdNoList ) {
				if( ( 0 < rmdNoList.size() && 0 == smdNoList.size() ) ){
					return this.mailStdDataDao.selectRmdNoByInputCond(
							companyCd,
							page.selMpaNo,
							page.selMpfNo,
							mpsNoCondRecv,
							rmdNoList,
							page.haUserId,
							page.searchTermSta,
							page.searchTermEnd,
							appendFlg,
							page.sortType01600,
							offsetFrom);
				} else if( ( 0 < smdNoList.size() && 0 == rmdNoList.size() ) ){
					return this.mailStdDataDao.selectSmdNoByInputCond(
							companyCd,
							page.selMpaNo,
							page.selMpfNo,
							mpsNoCondSend,
							smdNoList,
							page.haUserId,
							page.searchTermSta,
							page.searchTermEnd,
							appendFlg,
							page.sortType01600,
							offsetFrom);
				}
			}

			return this.mailStdDataDao.selectMdNoByInputCond(
					companyCd,
					page.selMpaNo,
					page.selMpfNo,
					mpsNoCondRecv,
					mpsNoCondSend,
					rmdNoList,
					smdNoList,
					page.haUserId,
					page.searchTermSta,
					page.searchTermEnd,
					appendFlg,
					page.sortType01600,
					offsetFrom);

		// その他フォルダ
		} else {

			List<Integer> rmdNoList = null;
			List<Integer> smdNoList = null;
			if( null != queryString ) {
				rmdNoList = this.luceneSearch( companyCd, page.selMpaNo, mpfDto, false, queryString );
				smdNoList = this.luceneSearch( companyCd, page.selMpaNo, mpfDto, true, queryString );
			}
			if( ( null == rmdNoList || 0 == rmdNoList.size() )
					&& ( null == smdNoList || 0 == smdNoList.size() )
					&& null != queryString ) {
				return null;
			}
			if( null != rmdNoList && null != smdNoList ) {
				if( ( 0 < rmdNoList.size() && 0 == smdNoList.size() ) ){
					return this.mailStdDataDao.selectRmdNoByInputCond(
							companyCd,
							page.selMpaNo,
							page.selMpfNo,
							mpsNoCondRecv,
							rmdNoList,
							page.haUserId,
							page.searchTermSta,
							page.searchTermEnd,
							appendFlg,
							page.sortType01600,
							offsetFrom);
				} else if( ( 0 < smdNoList.size() && 0 == rmdNoList.size() ) ){
					return this.mailStdDataDao.selectSmdNoByInputCond(
							companyCd,
							page.selMpaNo,
							page.selMpfNo,
							mpsNoCondSend,
							smdNoList,
							page.haUserId,
							page.searchTermSta,
							page.searchTermEnd,
							appendFlg,
							page.sortType01600,
							offsetFrom);
				}
			}

			return this.mailStdDataDao.selectMdNoByInputCond(
					companyCd,
					page.selMpaNo,
					page.selMpfNo,
					mpsNoCondRecv,
					mpsNoCondSend,
					rmdNoList,
					smdNoList,
					page.haUserId,
					page.searchTermSta,
					page.searchTermEnd,
					appendFlg,
					page.sortType01600,
					offsetFrom);
		}
	}

	/**
	 * Lucene検索のクエリを作成
	 * @param page
	 * @return
	 */
	private String makeLuceneQuery( final Hmma016MailDetailPage page ) {

		String queryString = null;

		String searchToInfo = GrStr.replaceLuceneSearchCode( page.searchToInfo );
    	if( false == GrStr.isBlank( searchToInfo ) ) {
    		queryString = "to:" + searchToInfo;
    	}
    	String searchFromInfo = GrStr.replaceLuceneSearchCode( page.searchFromInfo );
    	if( false == GrStr.isBlank( searchFromInfo ) ) {
    		if( null == queryString ) {
    			queryString = "from:" + searchFromInfo;
    		} else {
    			queryString += " AND from:" + searchFromInfo;
    		}
    	}
    	String searchSubject = GrStr.replaceLuceneSearchCode( page.searchSubject );
    	if( false == GrStr.isBlank( searchSubject ) ) {
    		if( null == queryString ) {
    			queryString = "subject:" + searchSubject;
    		} else {
    			queryString += " AND subject:" + searchSubject;
    		}
    	}
    	String searchComment = GrStr.replaceLuceneSearchCode( page.searchComment );
    	if( false == GrStr.isBlank( searchComment ) ) {
    		if( null == queryString ) {
    			queryString = "comment:" + searchComment;
    		} else {
    			queryString += " AND comment:" + searchComment;
    		}
    	}
    	String  searchBody = GrStr.replaceLuceneSearchCode( page.searchBody );
    	if( false == GrStr.isBlank( searchBody ) ) {
    		if( null == queryString ) {
    			queryString = "body:" + searchBody;
    		} else {
    			queryString += " AND body:" + searchBody;
    		}
    	}
//    	if( null != date && "" != date ) {
//    		if( null == queryString ) {
//    			queryString = "date:" + date;
//    		} else {
//    			queryString += " AND date:" + date;
//    		}
//    	}
//    	if( false == GrStr.isBlank( page.searchAppend ) ) {
//    		String append = null;
//    		if( true == Hmma01600Page.SEARCH_APPEND_NOT_EXSIT.equals( page.searchAppend ) ) {
//    			append = "false";
//    		} else {
//    			append = "true";
//    		}
//    		if( null == queryString ) {
//    			queryString = "append:" + append;
//    		} else {
//    			queryString += " AND append:" + append;
//    		}
//    	}

    	return queryString;
	}

	/**
	 * 受信履歴データ取得
	 * @param
	 * @return
	 */
	public MailStdDataDto selectRmdByInputCond( final Hmma01607Page page, final Integer companyCd ){

		return this.mailStdDataDao.selectRmdByAddress(
				companyCd,
				page.selMpaNo,
				page.mailAddressDisp,
				page.sortType01605,
				page.selRmdHistIndex);
	}

	/**
	 * 送信履歴データ取得
	 * @param
	 * @return
	 */
	public MailStdDataDto selectSmdByInputCond( final Hmma01608Page page, final Integer companyCd ){

		return this.mailStdDataDao.selectSmdByAddress(
				companyCd,
				page.selMpaNo,
				page.mailAddressDisp,
				page.sortType01604,
				page.selSmdHistIndex);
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

	/**
	 * メール削除
	 *
	 */
	public int deleteMailData( final Hmma016MailDetailPage page, final HansokuUserDto loginHaUserDto ) throws Exception {

		int cnt = 0;

		page.mdDto = this.getMailData( page.getHansokuUserDto().getCompanyCd(), page.mailNo, page.smdFlg );

		MailProFolderDto mpfDto =
			this.mailProFolderDao.selectById( page.mdDto.getCompanyCd(), page.selMpaNo, page.mdDto.getMpfNo() );
		if( false == HmConst.MP_STD_FOLDER_BOX.equals( mpfDto.getMpfName() ) ) {

			this.moveDustBox = true;

			// ごみ箱へ移動
			Integer dustboxMpfNo =
				this.mailProFolderDao.selectByMpfName( page.mdDto.getCompanyCd(), page.selMpaNo, HmConst.MP_STD_FOLDER_BOX );
			page.mpfNoInput = dustboxMpfNo.toString();
			cnt = this.updMailData(page, loginHaUserDto);
			if( -100 == cnt ) {
				return cnt;
			}
		} else {

			this.moveDustBox = false;

			// 受信データ
			if( false == page.smdFlg ) {

				ReceiptMailDataDto rmdDto = this.setPageToRmdDto( page, loginHaUserDto.getHaUserId(), page.mdDto.getConfirmOpenStatus() );

				// → 09/11/03 論理削除に変更し、物理削除は日時バッチで行うよう修正。
				rmdDto.setRmdCompDelFlg( true );
				cnt += this.receiptMailDataDao.update( rmdDto );

			// 送信データ
			} else {

				SendMailDataDto smdDto = this.setPageToSmdDto( page, loginHaUserDto.getHaUserId() );

				// → 09/11/03 論理削除に変更し、物理削除は日時バッチで行うよう修正。
				smdDto.setSmdCompDelFlg( true );
				cnt += this.sendMailDataDao.update( smdDto );
			}
		}

		return cnt;
	}

	/**
	 * メール開封状況更新
	 * @return
	 */
	public int updateRmdReaded( final MailDataDto mdDto ) {

		return this.mailDataDao.updateRmdReaded( mdDto.getCompanyCd(), mdDto.getMpaNo(), mdDto.getMdNo(), true );
	}

	/**
	 * 受信メールluceneインデックス作成予定データ登録
	 * @param rmdDto
	 */
	private void insertLuceneIndexAdd( final ReceiptMailDataDto rmdDto, final Hmma016MailDetailPage page ) throws IOException {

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

	/**
	 * 送信メールluceneインデックス更新予定データ登録
	 * @param smdDto
	 */
	private void insertLuceneIndexAdd( final SendMailDataDto smdDto, final Hmma016MailDetailPage page ) throws IOException {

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
	 */
	private void insertLuceneIndexAddAjaxRmd( final Integer companyCd, final MailDetailDataJsonDto mailDetailDataJsonDto )
	throws IOException {

		HmProp hmProp = new HmProp();
		String lucenePath =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			companyCd +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			mailDetailDataJsonDto.getMpaNo() +
			File.separator  +
			mailDetailDataJsonDto.getMpfNo() +
			File.separator  +
			mailDetailDataJsonDto.getStorageFolderName() +
			File.separator  +
			HmConst.LUCENE_ROOT;
		String lucenePathSrc = new String( lucenePath );

		RmdLuceneIndexAddDto dto =
			this.rmdLuceneIndexAddDao.selectById( companyCd, mailDetailDataJsonDto.getMpaNo(), mailDetailDataJsonDto.getMdNo() );
		if( null != dto ) {
			lucenePathSrc = dto.getLucenePathOld();
			this.rmdLuceneIndexAddDao.delete( dto );
		}

		RmdLuceneIndexAddDto rliaDto = new RmdLuceneIndexAddDto();
		rliaDto.setCompanyCd( companyCd );
		rliaDto.setMpaNo( mailDetailDataJsonDto.getMpaNo() );
		rliaDto.setRmdNo( mailDetailDataJsonDto.getMdNo() );
		rliaDto.setUpdKbn( HmConst.MAIL_LUCENE_INDEX_UPD_KBN_INS );
		rliaDto.setRegUser( "system" );
		rliaDto.setRegDate( GrDate.getSysTimestamp() );
		rliaDto.setUpdUser( "system" );
		rliaDto.setTimestamp( GrDate.getSysTimestamp() );
		rliaDto.setMpfNo( mailDetailDataJsonDto.getMpfNo() );
		rliaDto.setLucenePath( lucenePath );
		rliaDto.setLucenePathOld( lucenePathSrc );
		rliaDto.setStorageRecvName( mailDetailDataJsonDto.getStorageFolderName() );

    	this.rmdLuceneIndexAddDao.insert( rliaDto );
	}

	/**
	 * 受信メールluceneインデックス作成予定データ登録
	 * @param rmdDto
	 */
	private void insertLuceneIndexAddAjaxRmd
	( final Integer companyCd, final ReceiptMailDataDto rmdDto, final Integer mpfNoSrc, final String storageFolderNameSrc )
	throws IOException {

		HmProp hmProp = new HmProp();
		String lucenePath =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			companyCd +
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
			companyCd +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			rmdDto.getMpaNo() +
			File.separator  +
			mpfNoSrc +
			File.separator  +
			storageFolderNameSrc +
			File.separator  +
			HmConst.LUCENE_ROOT;

		RmdLuceneIndexAddDto dto =
			this.rmdLuceneIndexAddDao.selectById( companyCd, rmdDto.getMpaNo(), rmdDto.getRmdNo() );
		if( null != dto ) {
			if( false == GrStr.isBlank( dto.getLucenePathOld() ) ) {
				lucenePathSrc = dto.getLucenePathOld();
			}
			this.rmdLuceneIndexAddDao.delete( dto );
		}

		RmdLuceneIndexAddDto rliaDto = new RmdLuceneIndexAddDto();
		rliaDto.setCompanyCd( companyCd );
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

	/**
	 * 送信メールluceneインデックス更新予定データ登録
	 * @param rmdDto
	 */
	private void insertLuceneIndexAddAjaxSmd( final Integer companyCd, final MailDetailDataJsonDto mailDetailDataJsonDto )
	throws IOException {

		HmProp hmProp = new HmProp();
		String lucenePath =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			companyCd +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			mailDetailDataJsonDto.getMpaNo() +
			File.separator  +
			mailDetailDataJsonDto.getMpfNo() +
			File.separator  +
			mailDetailDataJsonDto.getStorageFolderName() +
			File.separator  +
			HmConst.LUCENE_ROOT;

		String lucenePathSrc = new String( lucenePath );

		SmdLuceneIndexAddDto dto =
			this.smdLuceneIndexAddDao.selectById( companyCd, mailDetailDataJsonDto.getMpaNo(), mailDetailDataJsonDto.getMdNo() );
		if( null != dto ) {
			lucenePathSrc = dto.getLucenePathOld();
			this.smdLuceneIndexAddDao.delete( dto );
		}

		SmdLuceneIndexAddDto sliaDto = new SmdLuceneIndexAddDto();
		sliaDto.setCompanyCd( companyCd );
		sliaDto.setMpaNo( mailDetailDataJsonDto.getMpaNo() );
		sliaDto.setSmdNo( mailDetailDataJsonDto.getMdNo() );
		sliaDto.setUpdKbn( HmConst.MAIL_LUCENE_INDEX_UPD_KBN_INS );
		sliaDto.setRegUser( "system" );
		sliaDto.setRegDate( GrDate.getSysTimestamp() );
		sliaDto.setUpdUser( "system" );
		sliaDto.setTimestamp( GrDate.getSysTimestamp() );
		sliaDto.setMpfNo( mailDetailDataJsonDto.getMpfNo() );
		sliaDto.setLucenePath( lucenePath );
		sliaDto.setLucenePathOld( lucenePathSrc );
		sliaDto.setStorageSendName( mailDetailDataJsonDto.getStorageFolderName() );

    	this.smdLuceneIndexAddDao.insert( sliaDto );
	}

	/**
	 * 送信メールluceneインデックス更新予定データ登録
	 * @param rmdDto
	 */
	private void insertLuceneIndexAddAjaxSmd
	( final Integer companyCd, final SendMailDataDto smDto, final Integer mpfNoSrc, final String storageFolderNameSrc )
	throws IOException {

		String lucenePathSrc =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			companyCd +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			smDto.getMpaNo() +
			File.separator  +
			mpfNoSrc +
			File.separator  +
			storageFolderNameSrc +
			File.separator  +
			HmConst.LUCENE_ROOT;
		HmProp hmProp = new HmProp();
		String lucenePath =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			companyCd +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			smDto.getMpaNo() +
			File.separator  +
			smDto.getMpfNo() +
			File.separator  +
			smDto.getSmdStorageSendName() +
			File.separator  +
			HmConst.LUCENE_ROOT;

		SmdLuceneIndexAddDto dto =
			this.smdLuceneIndexAddDao.selectById( companyCd, smDto.getMpaNo(), smDto.getSmdNo() );
		if( null != dto ) {
			if( false == GrStr.isBlank( dto.getLucenePathOld() ) ) {
				lucenePathSrc = dto.getLucenePathOld();
			}
			this.smdLuceneIndexAddDao.delete( dto );
		}

		SmdLuceneIndexAddDto sliaDto = new SmdLuceneIndexAddDto();
		sliaDto.setCompanyCd( companyCd );
		sliaDto.setMpaNo( smDto.getMpaNo() );
		sliaDto.setSmdNo( smDto.getSmdNo() );
		sliaDto.setUpdKbn( HmConst.MAIL_LUCENE_INDEX_UPD_KBN_INS );
		sliaDto.setRegUser( "system" );
		sliaDto.setRegDate( GrDate.getSysTimestamp() );
		sliaDto.setUpdUser( "system" );
		sliaDto.setTimestamp( GrDate.getSysTimestamp() );
		sliaDto.setMpfNo( smDto.getMpfNo() );
		sliaDto.setLucenePath( lucenePath );
		sliaDto.setLucenePathOld( lucenePathSrc );
		sliaDto.setStorageSendName( smDto.getSmdStorageSendName() );

    	this.smdLuceneIndexAddDao.insert( sliaDto );
	}

	/**
	 * @return moveDustBox
	 */
	public boolean isMoveDustBox() {
		return moveDustBox;
	}

/*----------------------------------------------*/
/* 01600専用ロジック							*/
/*----------------------------------------------*/
	/**
	 * 開封確認状況更新
	 * @param sendConfirmOpenFlg
	 */
	public void updConfirmOpenStatus01600( final Hmma01600Page page, final boolean sendConfirmOpenFlg ) {

		String confirmOpenStatus = sendConfirmOpenFlg == true ?  HmConst.CONFIRM_OPEN_STATUS_END : HmConst.CONFIRM_OPEN_STATUS_NOT;
		ReceiptMailDataDto rmdDto = this.receiptMailDataDao.selectById( page.getHansokuUserDto().getCompanyCd(), Integer.valueOf( page.mdNoSplit ) );
		rmdDto.setRmdConfirmOpenStatus( confirmOpenStatus );

		// 開封確認メール送信
		if( true == sendConfirmOpenFlg ) {

			// 送信者情報
			MailProAppDto mpaDto =
				this.mailProAppDao.selectById( page.getHansokuUserDto().getCompanyCd(), page.mpaNoSplit );

			String account = GrStr.isBlank( mpaDto.getSmtpAccount() ) == true ? mpaDto.getMpaAccount() : mpaDto.getSmtpAccount();
			String password = GrStr.isBlank( mpaDto.getSmtpPassword() ) == true ? mpaDto.getMpaPassword() : mpaDto.getSmtpPassword();
			this.hmMailSender.setSmtpSvrInfo(
					mpaDto.getSmtpServer(),
					account,
					password,
					mpaDto.getSmtpPort(),
					mpaDto.isSmtpAuth() == true ? "true" : "false",
					HmConst.CONTENT_TYPE_REPORT,
					mpaDto.isSmtpsFlg() );

			// 宛先
			List<String> toList = new ArrayList<String>();
			toList.add( rmdDto.getRmdConfirmOpenToAddress() );
			// 本文
			String to = "";
			if( false == GrStr.isBlank( page.toInfoDispSplit ) ) {
				to = page.toInfoDispSplit.replaceAll( "【", "<" );
				to = to.replaceAll( "】", ">" );
			}
			String cc = "";
			if( false == GrStr.isBlank( page.ccInfoDispSplit ) ) {
				cc = page.ccInfoDispSplit.replaceAll( "【", "<" );
				cc = cc.replaceAll( "】", ">" );
			}
			String sendText =
				String.format(
						this.hmCommonLogic.getStrParam(null, null, "mail.text.confirm.open"),
						GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyy/MM/dd HH:mm" ),
						GrStr.unSanitizing( page.subjectSplitData ),
						page.dateSplitData,
						to,
						cc );

			// 送信情報を設定
			this.hmMailSender.setSendMailInfo(
					"開封確認メール：" + rmdDto.getRmdSubject(),	// 件名
					sendText,						// 内容
					toList, 						// 宛先(TO)
					null,							// 宛先(CC)
					null,							// 宛先(BCC)
					mpaDto.getMpaMailAddress(), 	// 送信者アドレス
					mpaDto.getMpaName(), 			// 送信者名
					null,							// 添付ファイル
					null,
					false,
					null,
					null
					);

			// messageId
			this.hmMailSender.setReportOriginalMessageId( rmdDto.getRmdOriginalMessageId() );

			// 送信
			this.hmMailSender.send();
		}

		this.receiptMailDataDao.update( rmdDto );
	}

	/**
	 * メール情報更新
	 */
	public int txUpdMailDataAjax(
			final Integer companyCd, final String haUserId,
			final MailDetailDataJsonDto mailDetailDataJsonDto, final Timestamp timestamp ) throws Exception {

		// 更新件数
		int cnt = 0;

		try {

			// 受信データ
			if( false == mailDetailDataJsonDto.isSmdFlg() ) {

				cnt = this.receiptMailDataDao.updateByAjax(
						companyCd, mailDetailDataJsonDto.getMpaNo(), mailDetailDataJsonDto.getMdNo(),
						Timestamp.valueOf( mailDetailDataJsonDto.getMailDataUpdDate() ),
						mailDetailDataJsonDto.getMpsNo(), mailDetailDataJsonDto.getHaUserId(),
						mailDetailDataJsonDto.getComment(), mailDetailDataJsonDto.getEmgFlg(), haUserId, timestamp );

				// コメントが編集された場合のみ、luceneのインデックスを更新
				String newComment = GrStr.isBlank( mailDetailDataJsonDto.getComment() ) == true ? "" : mailDetailDataJsonDto.getComment() ;
				String oldComment = GrStr.isBlank( mailDetailDataJsonDto.getOldComment() ) == true ? "" : mailDetailDataJsonDto.getOldComment();
				if( false == newComment.equals( oldComment ) ) {
					this.insertLuceneIndexAddAjaxRmd( companyCd, mailDetailDataJsonDto );
				}

			// 送信データ
			} else {

				cnt = this.sendMailDataDao.updateByAjax(
						companyCd, mailDetailDataJsonDto.getMpaNo(), mailDetailDataJsonDto.getMdNo(),
						Timestamp.valueOf( mailDetailDataJsonDto.getMailDataUpdDate() ),
						mailDetailDataJsonDto.getMpsNo(), mailDetailDataJsonDto.getHaUserId(),
						mailDetailDataJsonDto.getComment(), haUserId, timestamp );

				// コメントが編集された場合のみ、luceneのインデックスを更新
				String newComment = GrStr.isBlank( mailDetailDataJsonDto.getComment() ) == true ? "" : mailDetailDataJsonDto.getComment();
				String oldComment = GrStr.isBlank( mailDetailDataJsonDto.getOldComment() ) == true ? "" : mailDetailDataJsonDto.getOldComment();
				if( false == newComment.equals( oldComment ) ) {
					this.insertLuceneIndexAddAjaxSmd( companyCd, mailDetailDataJsonDto );
				}
			}

		} catch( SQLRuntimeException e ){
			return -1;
		}
		catch( Exception e ){
			return -2;
		}

		return cnt;
	}

	/**
	 * メール情報更新（状況のみ）
	 */
	public int txUpdMailDataStatAjax(
			final Integer companyCd, final String haUserId, final String updUserId,
			final Integer mpaNo, final Integer mpfNo, final Integer mdNo, final Integer mpsNo,
			final boolean smdFlg, final String targetDate, final Timestamp timestamp ) throws Exception {

		// 更新件数
		int cnt = 0;

		try {

			// 受信データ
			if( false == smdFlg ) {

				cnt = this.receiptMailDataDao.updateStatByAjax(
						companyCd, mpaNo, mdNo, Timestamp.valueOf( targetDate ), mpsNo, haUserId, updUserId, timestamp );
			// 送信データ
			} else {

				cnt = this.sendMailDataDao.updateStatByAjax(
						companyCd, mpaNo, mdNo, Timestamp.valueOf(targetDate ), mpsNo, haUserId, updUserId, timestamp );
			}
		} catch( SQLRuntimeException e ){
			return -1;
		}
		catch( Exception e ){
			return -2;
		}

		return cnt;
	}

	/**
	 * メール削除
	 *
	 */
	public int deleteMailData( final Hmma01600Page page, final HansokuUserDto loginHaUserDto ) throws Exception {

		int cnt = 0;

		MailProFolderDto mpfDto =
			this.mailProFolderDao.selectById( loginHaUserDto.getCompanyCd(), page.mpaNoSplit, page.mpfNoSplit );
		if( false == HmConst.MP_STD_FOLDER_BOX.equals( mpfDto.getMpfName() ) ) {

			this.moveDustBox = true;

			// ごみ箱へ移動
			cnt = this.moveMailData( page, loginHaUserDto );
			if( -100 == cnt ) {
				return cnt;
			}
		} else {

			this.moveDustBox = false;

			// 受信データ
			if( false == page.smdFlgSplit ) {

				ReceiptMailDataDto rmdDto = this.receiptMailDataDao.selectById( loginHaUserDto.getCompanyCd(), page.mdNoSplit );
				rmdDto.setTimestamp( Timestamp.valueOf( page.mailDataUpdDateSplit ) );

				// → 09/11/03 論理削除に変更し、物理削除は日時バッチで行うよう修正。
				rmdDto.setRmdCompDelFlg( true );
				cnt += this.receiptMailDataDao.update( rmdDto );

			// 送信データ
			} else {

				SendMailDataDto smdDto = this.sendMailDataDao.selectById( loginHaUserDto.getCompanyCd(), page.mdNoSplit );
				smdDto.setTimestamp( Timestamp.valueOf( page.mailDataUpdDateSplit ) );

				// → 09/11/03 論理削除に変更し、物理削除は日時バッチで行うよう修正。
				smdDto.setSmdCompDelFlg( true );
				cnt += this.sendMailDataDao.update( smdDto );
			}
		}

		return cnt;
	}

	/**
	 * メール移動
	 */
	public int moveMailData( final Hmma01600Page page, final HansokuUserDto loginHaUserDto )
	throws Exception {

		// 更新件数
		int cnt = 0;
		// 移動後のフォルダ番号
		Integer mpfNoTo = null;
		// 格納フォルダ情報
		String storageFolderNameDest;
		String storageFolderNameSrc;
		Integer storageFolderCnt = 0;

		try {

			// 受信データ
			if( false == page.smdFlgSplit ) {
				ReceiptMailDataDto rmdDto = this.receiptMailDataDao.selectById( loginHaUserDto.getCompanyCd(), page.mdNoSplit );
				storageFolderNameSrc = rmdDto.getRmdStorageRecvName() == null ? HmConst.RECV_MAIL_FOLDER_NAME : rmdDto.getRmdStorageRecvName();
				rmdDto.setUpdUser( loginHaUserDto.getHaUserId() );
				rmdDto.setHaUserId( page.haUserIdInputSplit );
				rmdDto.setTimestamp( Timestamp.valueOf( page.mailDataUpdDateSplit ) );

				MailProFolderDto mpfDto =
					this.mailProFolderDao.selectDtoByMpfName( loginHaUserDto.getCompanyCd(), page.mpaNoSplit, HmConst.MP_STD_FOLDER_BOX );

				mpfNoTo = mpfDto.getMpfNo();

				// 10/07/11 ootsubo ext3 ディレクトリ上限対応
				// 移動先のフォルダ情報設定
				if( true == GrStr.isBlank( mpfDto.getMpfStorageRecvName() ) ) {
			   		int storageCnt =
				   		this.receiptMailDataDao.selectCntByMpf(
				   				mpfDto.getCompanyCd(),
				   				mpfDto.getMpaNo(),
				   				mpfDto.getMpfNo() );

			   		if( HmConst.MPF_DIRECTORY_LIMIT <= storageCnt ) {
			   			storageFolderNameDest = HmConst.RECV_MAIL_FOLDER_NAME + "2";
			   			storageFolderCnt = 1;
				   	} else {
				   		storageFolderNameDest = HmConst.RECV_MAIL_FOLDER_NAME;
				   		storageFolderCnt = storageCnt + 1;
				   	}
				} else {
					if( HmConst.MPF_DIRECTORY_LIMIT <= mpfDto.getMpfStorageRecvCnt() ) {
						if( 4 < mpfDto.getMpfStorageRecvName().length() ) {
							storageFolderNameDest =
								mpfDto.getMpfStorageRecvName().substring( 0, 4 )
								+ ( Integer.parseInt( mpfDto.getMpfStorageRecvName().substring( 4 ) ) + 1 );
			   			} else {
			   				storageFolderNameDest =	mpfDto.getMpfStorageRecvName() + "2";
			   			}
						storageFolderCnt = 1;
					} else {
						storageFolderNameDest = mpfDto.getMpfStorageRecvName();
						storageFolderCnt = mpfDto.getMpfStorageRecvCnt() + 1;
					}
				}
				rmdDto.setRmdStorageRecvName( storageFolderNameDest );
				this.mailProFolderDao.updateStorageInfoRecv(
						mpfDto.getCompanyCd(), mpfDto.getMpaNo(), mpfDto.getMpfNo(),
						storageFolderNameDest, storageFolderCnt );

				if( mpfDto.getMpfNo() == rmdDto.getMpfNo() ) {
					rmdDto.setRmdDelFlg( true );
				} else {
					rmdDto.setRmdDelFlg( false );
				}
				Integer mpfNoSrc = rmdDto.getMpfNo();
				rmdDto.setMpfNo( mpfDto.getMpfNo() );

				cnt = this.receiptMailDataDao.update( rmdDto );

				this.insertLuceneIndexAddAjaxRmd( loginHaUserDto.getCompanyCd(), rmdDto, mpfNoSrc, storageFolderNameSrc );

			// 送信データ
			} else {
				SendMailDataDto smdDto = this.sendMailDataDao.selectById( loginHaUserDto.getCompanyCd(), page.mdNoSplit );
				storageFolderNameSrc = smdDto.getSmdStorageSendName() == null ? HmConst.SEND_MAIL_FOLDER_NAME : smdDto.getSmdStorageSendName();
				smdDto.setUpdUser( loginHaUserDto.getHaUserId() );
				smdDto.setHaUserId( page.haUserIdInputSplit );
				smdDto.setTimestamp( Timestamp.valueOf( page.mailDataUpdDateSplit ) );

				MailProFolderDto mpfDto =
					this.mailProFolderDao.selectDtoByMpfName( loginHaUserDto.getCompanyCd(), page.mpaNoSplit, HmConst.MP_STD_FOLDER_BOX );

				mpfNoTo = mpfDto.getMpfNo();

				// 10/07/11 ootsubo ext3 ディレクトリ上限対応
				// 移動先のフォルダ情報設定
				if( true == GrStr.isBlank( mpfDto.getMpfStorageSendName() ) ) {
			   		int storageCnt =
				   		this.sendMailDataDao.selectCntByMpf(
				   				mpfDto.getCompanyCd(),
				   				mpfDto.getMpaNo(),
				   				mpfDto.getMpfNo() );

			   		if( HmConst.MPF_DIRECTORY_LIMIT <= storageCnt ) {
			   			storageFolderNameDest = HmConst.SEND_MAIL_FOLDER_NAME + "2";
			   			storageFolderCnt = 1;
				   	} else {
				   		storageFolderNameDest = HmConst.SEND_MAIL_FOLDER_NAME;
				   		storageFolderCnt = storageCnt + 1;
				   	}
				} else {
					if( HmConst.MPF_DIRECTORY_LIMIT <= mpfDto.getMpfStorageSendCnt() ) {
						if( 4 < mpfDto.getMpfStorageSendName().length() ) {
							storageFolderNameDest =
								mpfDto.getMpfStorageSendName().substring( 0, 4 )
								+ ( Integer.parseInt( mpfDto.getMpfStorageSendName().substring( 4 ) ) + 1 );
			   			} else {
			   				storageFolderNameDest =	mpfDto.getMpfStorageSendName() + "2";
			   			}
						storageFolderCnt = 1;
					} else {
						storageFolderNameDest = mpfDto.getMpfStorageSendName();
						storageFolderCnt = mpfDto.getMpfStorageSendCnt() + 1;
					}
				}
				smdDto.setSmdStorageSendName( storageFolderNameDest );
				this.mailProFolderDao.updateStorageInfoSend(
						mpfDto.getCompanyCd(), mpfDto.getMpaNo(), mpfDto.getMpfNo(),
						storageFolderNameDest, storageFolderCnt );

				if( mpfDto.getMpfNo() == smdDto.getMpfNo() ) {
					smdDto.setSmdDelFlg( true );
				} else {
					smdDto.setSmdDelFlg( false );
				}
				Integer mpfNoSrc = smdDto.getMpfNo();
				smdDto.setMpfNo( mpfDto.getMpfNo() );

				cnt = this.sendMailDataDao.update( smdDto );

				this.insertLuceneIndexAddAjaxSmd( loginHaUserDto.getCompanyCd(), smdDto, mpfNoSrc, storageFolderNameSrc );
			}

		} catch( NotSingleRowUpdatedRuntimeException e ){
			// 排他エラー
//			throw new SRuntimeException( "Wapp0001" );
			return -100;
		}

		// ファイルを移動
		this.moveFolder( loginHaUserDto.getCompanyCd(), page.mpaNoSplit, page.mpfNoSplit, mpfNoTo, page.mdNoSplit, page.smdFlgSplit,
				storageFolderNameDest, storageFolderNameSrc );

		return cnt;
	}
}
