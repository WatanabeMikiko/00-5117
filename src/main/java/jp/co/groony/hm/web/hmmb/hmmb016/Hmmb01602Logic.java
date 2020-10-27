/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb016;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailReceiver;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dao.MailProDivideConditionDao;
import jp.co.groony.hm.dao.MailProDivideDao;
import jp.co.groony.hm.dao.MailProFolderDao;
import jp.co.groony.hm.dao.MailProStatDao;
import jp.co.groony.hm.dao.ReceiptMailDataDao;
import jp.co.groony.hm.dao.SaveSendMailDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupLinkDto;
import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.dto.MailProDivideConditionDto;
import jp.co.groony.hm.dto.MailProDivideDto;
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
import jp.co.groony.hm.web.hmma.hmma016.MailInfoDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * ジョイントメール - モバイル（メール一覧）
 * @author shimajiri:2010/08/31
 * 
 */
public class Hmmb01602Logic extends Hmmb016Logic{

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * ジョイントメールアプリテーブル Dao
	 * @author shimajiri;2010/08/31
	 */
	public MailDataDao mailDataDao;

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

	/**
	 * ジョイントメール状況テーブルDao
	 * @author shimajiri;2010/09/01
	 */
	public MailProStatDao mailProStatDao;

	/**
	 * ジョイントメール受信メールデータテーブルDao
	 * @author shimajiri;2010/09/01
	 */
	public ReceiptMailDataDao receiptMailDataDao;

	/**
	 * メール振り分け条件テーブルDAO
	 */
	public MailProDivideConditionDao mailProDivideConditionDao;

	/**
	 * メール振分テーブルDAO
	 */
	public MailProDivideDao mailProDivideDao;
	/**
	 * ジョイントメールアプリテーブルDAO
	 */
	public MailProAppDao mailProAppDao;

	/**
	 * メール受信処理共通クラス
	 */
	public HmMailReceiver hmMailReceiver;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * ジョイントメールフォルダリスト取得
	 * @param companyCd
	 * @param mpaNo
	 * @param page
	 * @param mpfNo
	 * @param haUserId
	 * @param mpfName
	 * @param startMailNo
	 * @return
	 * @throws IOException 
	 */
	public List<MailDataDto> getMpfRowList( final Hmmb01602Page page,
			final String mpsNo,final Integer companyCd, final Integer mpaNo, final Integer mpfNo,final String haUserId,String mpfName ,Integer startMailNo) throws IOException
			{

		// 状態『処理済み』の状態番号を取得
		Integer mpsNoStatEnd =
			this.mailProStatDao.selectByMpsName( 
					companyCd, 
					mpaNo, 
					HmConst.MP_STD_STAT_END );
		
		String mpsNoCondRecv = this.getSelectSQLMpsNoCondition( mpsNo, mpsNoStatEnd, false );
		String mpsNoCondSend = this.getSelectSQLMpsNoCondition( mpsNo, mpsNoStatEnd, true );
		
		MailProFolderDto mpfDto =
			this.mailProFolderDao.selectById( companyCd, mpaNo, mpfNo );
		
	   	// Lucene検索クエリ生成
    	String queryString = this.makeLuceneQuery(page);

		List<MailDataDto> list = new ArrayList<MailDataDto>();

		if( true == HmConst.MP_STD_FOLDER_REC.equals( mpfName ) ) {
			List<Integer> rmdNoList = null;
			if( null != queryString ) {
				rmdNoList = this.luceneSearch( companyCd, mpaNo, mpfDto, false, queryString );
				if( null == rmdNoList || 0 == rmdNoList.size() ) {
					return new ArrayList<MailDataDto>();
				}
			}
			
			// 受信箱
			list = this.mailDataDao.selectRmdByInputCond(companyCd, mpaNo, mpfNo,
					mpsNoCondRecv, null, null, null,null, null, HmConst.SORT_MP_DATE_DESC,
					startMailNo,10);
		}else if( true == HmConst.MP_STD_FOLDER_SEND.equals( mpfName ) ){
			
			List<Integer> smdNoList = null;
			if( null != queryString ) {
				smdNoList = this.luceneSearch( companyCd, mpaNo, mpfDto, true, queryString );
				if( null == smdNoList || 0 == smdNoList.size() ) {
					return new ArrayList<MailDataDto>();
				}
			}
			
			// 送信済み
			list = this.mailDataDao.selectSmdByInputCond(companyCd, mpaNo, mpfNo,
					mpsNoCondSend, null, null, null,null, null, HmConst.SORT_MP_DATE_DESC,
					startMailNo,10);
		}else {
			List<Integer> rmdNoList = null;
			List<Integer> smdNoList = null;
			if( null != queryString ) {
				rmdNoList = this.luceneSearch( companyCd, mpaNo, mpfDto, false, queryString );
				smdNoList = this.luceneSearch( companyCd, mpaNo, mpfDto, true, queryString );
			}
			if( ( null == rmdNoList || 0 == rmdNoList.size() )
					&& ( null == smdNoList || 0 == smdNoList.size() ) 
					&& null != queryString ) {
				return new ArrayList<MailDataDto>();
			}

			// 上記以外(未送信は含まない)
			list = this.mailDataDao.selectMdByInputCond(companyCd, mpaNo, mpfNo,
					mpsNoCondRecv, mpsNoCondSend, null, null, null, null, null, null,HmConst.SORT_MP_DATE_DESC,
					startMailNo,10);
		}
		return list;
	}

	/**
	 * 未送信メール取得
	 * @author shimajiri;2010/09/01
	 * @param companyCd
	 * @param mpaNo
	 * @param startMailNo
	 * @return
	 */
	public List<SaveSendMailDto> getSavesendMailList(Integer companyCd,Integer mpaNo,Integer startMailNo){
		return this.saveSendMailDao.selectDraftByMpaNo(
				companyCd, 
				mpaNo,
				HmConst.SORT_MP_DATE_DESC,
				startMailNo,10);
	}

	/**
	 * 状況リスト取得
	 * @author shimajiri;2010/09/01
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
	 * ゴミ箱移動の更新
	 * @author shimajiri;2010/09/01
	 * @param companyCd
	 * @param mailDataItems
	 * @param mpaNo
	 * @param mpfName
	 */
	public void mailDelBox(final Integer companyCd, final List<MailDataDto> mailDataItems, final Integer mpaNo, final String mpfName)throws IOException,Exception {
		int cnt = 0;
		List<MailDataDto> moveDustBoxList = new ArrayList<MailDataDto>();

		// ごみ箱フォルダのフォルダ番号を取得
		MailProFolderDto mpfDto =  
			this.mailProFolderDao.selectDtoByMpfName(
					companyCd, 
					mpaNo, 
					HmConst.MP_STD_FOLDER_BOX );

		for( MailDataDto mdDto : mailDataItems ) {

			if( true == mdDto.isChkFlgInput() ) {

				try {

					// 受信メールデータ
					if( false == mdDto.isSmdFlg() ) {

						if( true == GrStr.isBlank( mdDto.getStorageFolderName() ) ) {
							mdDto.setStorageFolderName( HmConst.RECV_MAIL_FOLDER_NAME );
						}

						// 画面表示DTOからテーブルDTOに値を移す
						ReceiptMailDataDto rmdDto = 
							this.setRmdDto( mdDto );

						if( false == HmConst.MP_STD_FOLDER_BOX.equals( mpfName ) ) {

							// 10/07/11 ootsubo ext3 ディレクトリ上限対応
							// 移動先のフォルダ情報設定
							Integer storageFolderCnt = 0;
							if( true == GrStr.isBlank( mpfDto.getMpfStorageRecvName() ) ) {
								int storageCnt = 
									this.receiptMailDataDao.selectCntByMpf( 
											mpfDto.getCompanyCd(), 
											mpfDto.getMpaNo(), 
											mpfDto.getMpfNo() );

								if( HmConst.MPF_DIRECTORY_LIMIT <= storageCnt ) {
									mdDto.setStorageFolderNameSrc( HmConst.RECV_MAIL_FOLDER_NAME + "2" );
									storageFolderCnt = 1;
								} else {
									mdDto.setStorageFolderNameSrc( HmConst.RECV_MAIL_FOLDER_NAME );
									storageFolderCnt = storageCnt + 1;
								}
							} else {
								if( HmConst.MPF_DIRECTORY_LIMIT <= mpfDto.getMpfStorageRecvCnt() ) {
									if( 4 < mpfDto.getMpfStorageRecvName().length() ) {
										mdDto.setStorageFolderNameSrc( 
												mpfDto.getMpfStorageRecvName().substring( 0, 4 ) 
												+ ( Integer.parseInt( mpfDto.getMpfStorageRecvName().substring( 4 ) ) + 1 ) );
									} else {
										mdDto.setStorageFolderNameSrc( mpfDto.getMpfStorageRecvName() + "2" );
									}
									storageFolderCnt = 1;
								} else {
									mdDto.setStorageFolderNameSrc( mpfDto.getMpfStorageRecvName() );
									storageFolderCnt = mpfDto.getMpfStorageRecvCnt() + 1;
								}
							}
							this.mailProFolderDao.updateStorageInfoRecv(
									mpfDto.getCompanyCd(), mpfDto.getMpaNo(), mpfDto.getMpfNo(), 
									mdDto.getStorageFolderNameSrc(), storageFolderCnt );

							// ごみ箱以外ににあるデータは格納先フォルダをごみ箱に変更
							rmdDto.setRmdDelFlg( true );
							rmdDto.setMpfNo( mpfDto.getMpfNo() );
							rmdDto.setRmdStorageRecvName( mdDto.getStorageFolderNameSrc() );
							cnt += this.receiptMailDataDao.update( rmdDto );

							// 10/07/19 ootsubo 
							this.insertLuceneIndexAdd( mdDto, rmdDto );


							// DB更新後に関連ファイルをごみ箱フォルダへ移動する
							moveDustBoxList.add( mdDto );
						} else {

							// 09/08/11 ootsubo 速度が気になる場合は日時バッチに処理を移行する。
							// → 09/09/23 論理削除に変更し、物理削除は日時バッチで行うよう修正。
							cnt += this.receiptMailDataDao.updateCompDelFlg(
									companyCd, 
									mpaNo,
									mpfDto.getMpfNo(),
									rmdDto.getRmdNo() );
						}

						// 送信メールデータ
					} else {

						if( true == GrStr.isBlank( mdDto.getStorageFolderName() ) ) {
							mdDto.setStorageFolderName( HmConst.SEND_MAIL_FOLDER_NAME );
						}

						// 10/07/11 ootsubo ext3 ディレクトリ上限対応
						// 移動先のフォルダ情報設定
						Integer storageFolderCnt = 0;
						if( true == GrStr.isBlank( mpfDto.getMpfStorageSendName() ) ) {
							int storageCnt = 
								this.receiptMailDataDao.selectCntByMpf( 
										mpfDto.getCompanyCd(), 
										mpfDto.getMpaNo(), 
										mpfDto.getMpfNo() );

							if( HmConst.MPF_DIRECTORY_LIMIT <= storageCnt ) {
								mdDto.setStorageFolderNameSrc( HmConst.SEND_MAIL_FOLDER_NAME + "2" );
								storageFolderCnt = 1;
							} else {
								mdDto.setStorageFolderNameSrc( HmConst.SEND_MAIL_FOLDER_NAME );
								storageFolderCnt = storageCnt + 1;
							}
						} else {
							if( HmConst.MPF_DIRECTORY_LIMIT <= mpfDto.getMpfStorageSendCnt() ) {
								if( 4 < mpfDto.getMpfStorageSendName().length() ) {
									mdDto.setStorageFolderNameSrc( 
											mpfDto.getMpfStorageSendName().substring( 0, 4 ) 
											+ ( Integer.parseInt( mpfDto.getMpfStorageSendName().substring( 4 ) ) + 1 ) );
								} else {
									mdDto.setStorageFolderNameSrc( mpfDto.getMpfStorageSendName() + "2" );
								}
								storageFolderCnt = 1;
							} else {
								mdDto.setStorageFolderNameSrc( mpfDto.getMpfStorageSendName() );
								storageFolderCnt = mpfDto.getMpfStorageSendCnt() + 1;
							}
						}
						this.mailProFolderDao.updateStorageInfoSend(
								mpfDto.getCompanyCd(), mpfDto.getMpaNo(), mpfDto.getMpfNo(), 
								mdDto.getStorageFolderNameSrc(), storageFolderCnt );

						// 画面表示DTOからテーブルDTOに値を移す
						SendMailDataDto smdDto = 
							this.setSmdDto( mdDto );

						if( false == HmConst.MP_STD_FOLDER_BOX.equals( mpfName ) ) {

							// ごみ箱以外ににあるデータは格納先フォルダをごみ箱に変更
							smdDto.setSmdDelFlg( true );
							smdDto.setMpfNo( mpfDto.getMpfNo() );
							smdDto.setSmdStorageSendName( mdDto.getStorageFolderNameSrc() );
							cnt += this.sendMailDataDao.update( smdDto );

							// 10/07/19 ootsubo 
							this.insertLuceneIndexAdd( mdDto, smdDto );

							// DB更新後に関連ファイルをごみ箱フォルダへ移動する
							moveDustBoxList.add( mdDto );
						} else {

							// 09/08/11 ootsubo 速度が気になる場合は日時バッチに処理を移行する。
							// → 09/09/23 論理削除に変更し、物理削除は日時バッチで行うよう修正。
							cnt += this.sendMailDataDao.updateCompDelFlg(
									companyCd, 
									mpaNo,
									mpfDto.getMpfNo(),
									smdDto.getSmdNo() );
						}
					}
				} catch ( NotSingleRowUpdatedRuntimeException e ) {
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}
		}

		// ファイルをごみ箱へ移動
		this.moveDustBoxFolder( companyCd, moveDustBoxList, mpaNo, mpfDto.getMpfNo() );

	}

//	/**
//	 * 状況の更新
//	 * @author shimajiri;2010/09/01
//	 * @param mailList
//	 * @param companyCd
//	 * @param mpsNo
//	 */
//	public int mailStatUpdate( List<MailDataDto> mailList, String mpsNoInput ) {
//		
//		int cnt = 0;
//		
//		Integer mpsNo = null;
//		if( false == GrStr.isBlank( mpsNoInput ) ) {
//			mpsNo = Integer.valueOf( mpsNoInput );
//		}
//		
//		for( MailDataDto mdDto : mailList ) {
//			
//			// 更新対象として選択されていなければ更新しない。
//			if( false == mdDto.isChkFlgInput() ) {
//				continue;
//			}
//			
//			// 受信メールデータ
//			if( false == mdDto.isSmdFlg() ) {
//				
//				ReceiptMailDataDto rmdDto = 
//					this.receiptMailDataDao.selectById( mdDto.getCompanyCd(), mdDto.getMdNo() );
//				
//				if( null == rmdDto ) {
//					continue;
//				}
//				
//				// 画面で選択された状況を設定
//				rmdDto.setMpsNo( mpsNo );
//				
//				try {
//					// 更新
//					cnt += this.receiptMailDataDao.update( rmdDto );
//				} catch( NotSingleRowUpdatedRuntimeException e ) {
//					// 排他エラー
//					throw new SRuntimeException("Wapp0001");
//				}
//				
//			// 送信メールデータ
//			} else {
//				
//				SendMailDataDto smdDto = 
//					this.sendMailDataDao.selectById( mdDto.getCompanyCd(), mdDto.getMdNo() );
//				
//				if( null == smdDto ) {
//					continue;
//				}
//				
//				// 画面で選択された状況を設定
//				smdDto.setMpsNo( mpsNo );
//				
//				try {
//					// 更新
//					cnt += this.sendMailDataDao.update( smdDto );
//				} catch( NotSingleRowUpdatedRuntimeException e ) {
//					// 排他エラー
//					throw new SRuntimeException("Wapp0001");
//				}
//			}
//		}
//		
//		return cnt;
//	}
	/**
	 * フォルダ移動・振分ルール適用処理
	 * @author shimajiri
	 * @param page
	 * @throws Exception
	 */
	public int doMoveFolder( final Hmmb01602Page page ) throws Exception {

		int cnt = 0;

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
				page.getHansokuUserDto().getCompanyCd() + 
				File.separator +
				HmConst.MAIL_FOLDER_NAME;

			for( MailDataDto mdDto : page.mailProItems ) {

				if( true == mdDto.isChkFlgInput() ) {

					if( true == page.MOVE_FOLDER.equals( page.selUpdInfo ) ) {

						// 移動先フォルダが選択されていなければ何もしない
						if( null == page.mpfNoInput ) {
							return 0;
						}

						// 移動先のフォルダ番号取得
						Integer toMpfNo = Integer.parseInt( page.mpfNoInput );

						// 現在保存されているフォルダが移動先として選択された場合は何もしない。
						// エラー時、finallyで移動先のファイルを削除するため、
						// 同じフォルダへの移動は絶対させない。
						if( page.selMpfNo.intValue() == toMpfNo ) {
							return 0;
						}
						if( true == mdDto.getMpfNo().equals( toMpfNo ) ) {
							return 0;
						}
						// 移動先のフォルダ名取得
						String mpfName = null;
						MailProFolderDto mpfDto = 
							this.mailProFolderDao.selectById( 
									page.getHansokuUserDto().getCompanyCd(), 
									page.selMpaNo, 
									Integer.valueOf( page.mpfNoInput ) );
						mpfName = mpfDto.getMpfName();

						// フォルダ移動
						cnt += this.moveFolder( page, toMpfNo, mdDto, mpfName, mailDir, bkDirHt, moveList, bkList, toList, mpfDto );

					} else {

						// 振分ルールが選択されていなければ何もしない
						if( null == page.mpdNoInput ) {
							return 0;
						}

						// 振分ルール適用
						cnt += this.applyDivide( page, mdDto, mailDir, bkDirHt, moveList, bkList, toList );
					}

				}
			}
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

		return cnt;	}

	/**
	 * フォルダ移動処理
	 * @author shimajiri
	 * @param page
	 * @param mdDto
	 * @param mpfName
	 * @param mailDir
	 * @param bkDirHt
	 * @param moveList
	 * @param bkList
	 * @throws Exception
	 */
	private int moveFolder
	( final Hmmb01602Page page, final Integer toMpfNo, final MailDataDto mdDto, final String mpfName, final String mailDir,
			final Hashtable<String, String> bkDirHt, final List<String> moveList, final List<String> bkList, final List<String> toList,
			final MailProFolderDto mpfDto ) throws Exception {

		// 移動先フォルダ名が取得出来ない場合は何もしない
		if( null == mpfName ) {
			return 0;
		}

		String storageFolderNameDest = mdDto.getStorageFolderName();
		String storageFolderNameSrc = mdDto.getStorageFolderName();

		if( false == mdDto.isSmdFlg() ) {
			if( true == HmConst.MP_STD_FOLDER_SEND.equals( mpfName ) ) {
				// 受信メールを送信フォルダに移動しようとした場合は無視する。
				return 0;
			}
			if( true == GrStr.isBlank( storageFolderNameSrc ) ) {
				storageFolderNameSrc = HmConst.RECV_MAIL_FOLDER_NAME;
			}
		} else if( true == mdDto.isSmdFlg() ) {
			if( true == HmConst.MP_STD_FOLDER_REC.equals( mpfName ) ) {
				// 送信メールを受信フォルダに移動しようとした場合は無視する。
				return 0;
			}
			if( true == GrStr.isBlank( storageFolderNameSrc ) ) {
				storageFolderNameSrc = HmConst.SEND_MAIL_FOLDER_NAME;
			}
		}


		// 受信メールデータ
		if( false == mdDto.isSmdFlg() ) {


			// 10/07/11 ootsubo ext3 ディレクトリ上限対応
			// 移動先のフォルダ情報設定
			Integer storageFolderCnt = 0;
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
			this.mailProFolderDao.updateStorageInfoRecv(
					mpfDto.getCompanyCd(), mpfDto.getMpaNo(), mpfDto.getMpfNo(), 
					storageFolderNameDest, storageFolderCnt );


			// 送信メールデータ
		} else {


			// 10/07/11 ootsubo ext3 ディレクトリ上限対応
			// 移動先のフォルダ情報設定
			Integer storageFolderCnt = 0;
			if( true == GrStr.isBlank( mpfDto.getMpfStorageSendName() ) ) {
				int storageCnt = 
					this.receiptMailDataDao.selectCntByMpf( 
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
			this.mailProFolderDao.updateStorageInfoSend(
					mpfDto.getCompanyCd(), mpfDto.getMpaNo(), mpfDto.getMpfNo(), 
					storageFolderNameDest, storageFolderCnt );

		}

		// 移動先フォルダ
		String moveToDir = 
			mailDir +
			File.separator +
			page.selMpaNo +
			File.separator +
			toMpfNo +
			File.separator +
			storageFolderNameDest;
		// 存在しなければ作成する
		GrFile.makeDirectory( moveToDir );

		// メール格納フォルダ(移動元)
		String mailDataDir = 
			mailDir + 
			File.separator +
			mdDto.getMpaNo() +
			File.separator +
			mdDto.getMpfNo() +
			File.separator +
			storageFolderNameSrc +
			File.separator +
			mdDto.getMdNo();

		// メールファイルバックアップ
		String mailDataBkDir = mailDataDir + HmConst.MAIL_BK_NAME;
		GrFile.copyDirectory( mailDataDir, mailDataBkDir );
		bkDirHt.put( mailDataDir, mailDataBkDir );
		bkList.add( mailDataBkDir );
		moveList.add( mailDataDir );

		// 指定フォルダへ移動
		String mailMoveToDir =
			moveToDir + 
			File.separator +
			mdDto.getMdNo();
		toList.add( mailMoveToDir );
		GrFile.moveDirectory( mailDataDir, mailMoveToDir );

		return 1;
	}

	/**
	 * ゴミ箱のフォルダNo取得
	 * @author shimajiri;2010/09/02
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	public String getDustBoxNo(Integer companyCd,Integer mpaNo){

		return
		this.mailProFolderDao.selectByMpfName(companyCd, mpaNo, HmConst.MP_STD_FOLDER_BOX).toString();

	}
	/**
	 * 振分処理
	 * @author shimajiri
	 * @return
	 */
	private int applyDivide
	( final Hmmb01602Page page, final MailDataDto mdDto, final String mailDir,
			final Hashtable<String, String> bkDirHt, final List<String> moveList, final List<String> bkList, final List<String> toList ) throws Exception {

		Integer toMpfNo = null;
		MailProDivideDto mpdDto = 
			this.mailProDivideDao.selectById( mdDto.getCompanyCd(), mdDto.getMpaNo(), Integer.valueOf( page.mpdNoInput ) );

		String rsDir = "";
		if( false == mdDto.isSmdFlg() ) {
			rsDir = HmConst.RECV_MAIL_FOLDER_NAME;
		} else {
			rsDir = HmConst.SEND_MAIL_FOLDER_NAME;
		}

		// メール情報ファイルパス
		String mailDataFile = 
			mailDir + 
			File.separator +
			mdDto.getMpaNo() +
			File.separator +
			mdDto.getMpfNo() +
			File.separator +
			( mdDto.getStorageFolderName() == null ? rsDir : mdDto.getStorageFolderName() ) +
			File.separator +
			mdDto.getMdNo();
		// メール情報格納xmlファイルからメール情報を取得
		MailInfoDto miDto = null;
		try {
			miDto = (MailInfoDto)GrFile.deserialize( mailDataFile + File.separator + mdDto.getMdNo() + ".xml" );
		} catch( FileNotFoundException e ) {

		}
		if( null == miDto ) {
			return 0;
		}
		String body = "";
		String bodyTextFilePath = mailDataFile + File.separator + mdDto.getMdNo() + ".txt";
		if( true == GrFile.isExistFile( bodyTextFilePath ) ) {
			body = GrFile.getTextFile( bodyTextFilePath, "utf-8" );
		} else {
			body = miDto.getBody();
		}

		List<MailProDivideConditionDto> mpdcList = 
			this.mailProDivideConditionDao.selectOnMpd( mpdDto.getCompanyCd(), mpdDto.getMpaNo(), mpdDto.getMpdNo() );

		for( MailProDivideConditionDto mpdcDto : mpdcList ) {

			// 差出人
			if( true == HmConst.MPD_COND_SENDER.equals( mpdcDto.getMpdItem() ) ) {

				// 名前
				if( null == miDto.getSendName() ) {
					continue;
				}

				if( -1 < miDto.getSendName().indexOf( mpdcDto.getMpdText() ) ) {
					toMpfNo = mpdDto.getMpfNo();
					break;
				}

				// アドレス
				if( null == miDto.getSendAddress() ) {
					continue;
				}

				if( -1 < miDto.getSendAddress().indexOf( mpdcDto.getMpdText() ) ) {
					toMpfNo = mpdDto.getMpfNo();
					break;
				}

				// 	宛先
			} else if( true == HmConst.MPD_COND_TO.equals( mpdcDto.getMpdItem() ) ) {

				if( null == miDto.getToInfoList() ) {
					continue;
				}

				for( String toInfo : miDto.getToInfoList() ) {

					if( null == toInfo ) {
						continue;
					}

					if( -1 < toInfo.indexOf( mpdcDto.getMpdText() ) ) {
						toMpfNo = mpdDto.getMpfNo();
						break;
					}
				}

				// 件名
			} else if( true == HmConst.MPD_COND_SUBJECT.equals( mpdcDto.getMpdItem() ) ) {

				if( null == mdDto.getSubjectFullLength() ) {
					continue;
				}
				if( -1 < mdDto.getSubjectFullLength().replace( "\r\n", "" ).replace( "\n", "" ).indexOf( mpdcDto.getMpdText() ) ) {
					toMpfNo = mpdDto.getMpfNo();
					break;
				}

				// 本文
			} else if( true == HmConst.MPD_COND_BODY.equals( mpdcDto.getMpdItem() ) ) {

				if( null == body ) {
					continue;
				}

				if( -1 < body.indexOf( mpdcDto.getMpdText() ) ) {
					toMpfNo = mpdDto.getMpfNo();
					break;
				}

				// CC
			} else if( true == HmConst.MPD_COND_CC.equals( mpdcDto.getMpdItem() ) ) {

				if( null == miDto.getCcInfoList() ) {
					continue;
				}

				for( String ccInfo : miDto.getCcInfoList() ) {

					if( null == ccInfo ) {
						continue;
					}

					if( -1 < ccInfo.indexOf( mpdcDto.getMpdText() ) ) {
						toMpfNo = mpdDto.getMpfNo();
						break;
					}
				}

				// メールグループ
			} else if( true == HmConst.MPD_COND_MAIL_GROUP.equals( mpdcDto.getMpdItem() ) ) {

				KokyakuDto kyaDto = 
					this.kokyakuDao.selByMailAddress( mdDto.getCompanyCd(), miDto.getSendAddress() );

				if( null == kyaDto ) {
					continue;
				}

				KokyakuKanriGroupLinkDto kyaKanriGrpLinkDto = 
					this.hmKokyakuKanriGroupLogic.getKyaKanrilGrpLink( kyaDto.getKyaMailGrpCd(), kyaDto.getKokyakuCd() );
				if( null != kyaKanriGrpLinkDto ) {
					toMpfNo = mpdDto.getMpfNo();
					break;
				}
			}
		}
		// 現在保存されているフォルダが移動先として選択された場合は何もしない。
		// エラー時、finallyで移動先のファイルを削除するため、
		// 同じフォルダへの移動は絶対させない。
		if( mdDto.getMpfNo() == toMpfNo ) {
			return 0;
		}
		if( true == mdDto.getMpfNo().equals( toMpfNo ) ) {
			return 0;
		}

		// 移動先のフォルダ名取得
		String mpfName = null;
		if( null == toMpfNo ) {
			return 0;
		}

		MailProFolderDto mpfDto = 
			this.mailProFolderDao.selectById( 
					page.getHansokuUserDto().getCompanyCd(), 
					page.selMpaNo, 
					Integer.valueOf( toMpfNo ) );
		mpfName = mpfDto.getMpfName();

		// フォルダ移動
		return this.moveFolder( page, toMpfNo, mdDto, mpfName, mailDir, bkDirHt, moveList, bkList, toList, mpfDto );
	}
	/**
	 * 送信メールluceneインデックス更新予定データ登録
	 * @author shimajiri
	 * @param smdDto
	 */
	private void insertLuceneIndexAdd( final MailDataDto mdDto, final SendMailDataDto smdDto ) throws IOException {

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
			mdDto.getCompanyCd() +
			File.separator + 
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			mdDto.getMpaNo() +
			File.separator  +
			mdDto.getMpfNo() +
			File.separator  +
			( GrStr.isBlank( mdDto.getStorageFolderName() ) == true ? HmConst.SEND_MAIL_FOLDER_NAME : mdDto.getStorageFolderName() ) +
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
	 * @author shimajiri
	 * @param rmdDto
	 */
	private void insertLuceneIndexAdd( final MailDataDto mdDto, final ReceiptMailDataDto rmdDto ) throws IOException {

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
			mdDto.getCompanyCd() +
			File.separator + 
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			mdDto.getMpaNo() +
			File.separator  +
			mdDto.getMpfNo() +
			File.separator  +
			( GrStr.isBlank( mdDto.getStorageFolderName() ) == true ? HmConst.RECV_MAIL_FOLDER_NAME : mdDto.getStorageFolderName() ) +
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
	 * ごみ箱フォルダにメール関連ファイルを移動する
	 * @author shimajiri
	 */
	private void moveDustBoxFolder
	( final Integer companyCd, final List<MailDataDto> moveDustBoxList, final Integer mpaNo, final Integer mpfDustBoxNo )
	throws Exception {

		Hashtable<String, String> bkDirHt = new Hashtable<String, String>();
		List<String> delList = new ArrayList<String>();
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

			for( MailDataDto mdDto : moveDustBoxList ) {

				// ごみ箱フォルダ
				String dustBoxDir = 
					mailDir +
					File.separator +
					mpaNo +
					File.separator +
					mpfDustBoxNo +
					File.separator +
					mdDto.getStorageFolderNameSrc();
				// 存在しなければ作成する
				GrFile.makeDirectory( dustBoxDir );

				// メール格納フォルダ（移動元）
				String mailDataDir = 
					mailDir + 
					File.separator +
					mdDto.getMpaNo() +
					File.separator +
					mdDto.getMpfNo() +
					File.separator +
					mdDto.getStorageFolderName() +
					File.separator +
					mdDto.getMdNo();

				// メールファイルバックアップ
				String mailDataBkDir = mailDataDir + HmConst.MAIL_BK_NAME;
				GrFile.copyDirectory( mailDataDir, mailDataBkDir );
				bkDirHt.put( mailDataDir, mailDataBkDir );
				bkList.add( mailDataBkDir );
				delList.add( mailDataDir );

				// ゴミ箱へ移動
				String mailDustBoxDir =
					dustBoxDir + 
					File.separator +
					mdDto.getMdNo();
				toList.add( mailDustBoxDir );
				GrFile.moveDirectory( mailDataDir, mailDustBoxDir );
			}

		} catch( Exception e ) {

			error = true;
			ex = e;

			try {
				for( String dir : delList ) {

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
	 * 画面表示DTOから受信メールデータテーブルDTOに値を移す
	 * @author shimajiri
	 * @param mdDto
	 * @return
	 */
	private ReceiptMailDataDto setRmdDto( MailDataDto mdDto ) {

		ReceiptMailDataDto rmdDto = 
			this.receiptMailDataDao.selectById( mdDto.getCompanyCd(), mdDto.getMdNo() );

		if( false == GrStr.isBlank( mdDto.getTimestampStrPrevUpd() ) ) {
			rmdDto.setTimestamp( GrDate.strToTimestamp( mdDto.getTimestampStrPrevUpd(), "yyyy-MM-dd HH:mm:ss.SSS" ) );
		} else {
			rmdDto.setTimestamp( mdDto.getTimestamp() );
		}

		return rmdDto;
	}
	/**
	 * 画面表示DTOから送信メールデータテーブルDTOに値を移す
	 * @author shimajiri
	 * @param mdDto
	 * @return
	 */
	private SendMailDataDto setSmdDto( MailDataDto mdDto ) {

		SendMailDataDto smdDto = 
			this.sendMailDataDao.selectById( mdDto.getCompanyCd(), mdDto.getMdNo() );

		if( false == GrStr.isBlank( mdDto.getTimestampStrPrevUpd() ) ) {
			smdDto.setTimestamp( GrDate.strToTimestamp( mdDto.getTimestampStrPrevUpd(), "yyyy-MM-dd HH:mm:ss.SSS" ) );
		} else {
			smdDto.setTimestamp( mdDto.getTimestamp() );
		}

		return smdDto;
	}

	/**
	 * メール削除
	 * @author shimajiri
	 * @param mailDataItems
	 * @param smdFlg
	 * @return
	 */
	public int doDelete
	( final Integer companyCd, final List<MailDataDto> mailDataItems, final Integer mpaNo, final String mpfName )
	throws Exception {

		int cnt = 0;
		List<MailDataDto> moveDustBoxList = new ArrayList<MailDataDto>();

		// ごみ箱フォルダのフォルダ番号を取得
		MailProFolderDto mpfDto =  
			this.mailProFolderDao.selectDtoByMpfName(
					companyCd, 
					mpaNo, 
					HmConst.MP_STD_FOLDER_BOX );

		for( MailDataDto mdDto : mailDataItems ) {

			if( true == mdDto.isChkFlgInput() ) {

				try {

					// 受信メールデータ
					if( false == mdDto.isSmdFlg() ) {

						if( true == GrStr.isBlank( mdDto.getStorageFolderName() ) ) {
							mdDto.setStorageFolderName( HmConst.RECV_MAIL_FOLDER_NAME );
						}

						// 画面表示DTOからテーブルDTOに値を移す
						ReceiptMailDataDto rmdDto = 
							this.setRmdDto( mdDto );

						if( false == HmConst.MP_STD_FOLDER_BOX.equals( mpfName ) ) {

							// 10/07/11 ootsubo ext3 ディレクトリ上限対応
							// 移動先のフォルダ情報設定
							Integer storageFolderCnt = 0;
							if( true == GrStr.isBlank( mpfDto.getMpfStorageRecvName() ) ) {
								int storageCnt = 
									this.receiptMailDataDao.selectCntByMpf( 
											mpfDto.getCompanyCd(), 
											mpfDto.getMpaNo(), 
											mpfDto.getMpfNo() );

								if( HmConst.MPF_DIRECTORY_LIMIT <= storageCnt ) {
									mdDto.setStorageFolderNameSrc( HmConst.RECV_MAIL_FOLDER_NAME + "2" );
									storageFolderCnt = 1;
								} else {
									mdDto.setStorageFolderNameSrc( HmConst.RECV_MAIL_FOLDER_NAME );
									storageFolderCnt = storageCnt + 1;
								}
							} else {
								if( HmConst.MPF_DIRECTORY_LIMIT <= mpfDto.getMpfStorageRecvCnt() ) {
									if( 4 < mpfDto.getMpfStorageRecvName().length() ) {
										mdDto.setStorageFolderNameSrc( 
												mpfDto.getMpfStorageRecvName().substring( 0, 4 ) 
												+ ( Integer.parseInt( mpfDto.getMpfStorageRecvName().substring( 4 ) ) + 1 ) );
									} else {
										mdDto.setStorageFolderNameSrc( mpfDto.getMpfStorageRecvName() + "2" );
									}
									storageFolderCnt = 1;
								} else {
									mdDto.setStorageFolderNameSrc( mpfDto.getMpfStorageRecvName() );
									storageFolderCnt = mpfDto.getMpfStorageRecvCnt() + 1;
								}
							}
							this.mailProFolderDao.updateStorageInfoRecv(
									mpfDto.getCompanyCd(), mpfDto.getMpaNo(), mpfDto.getMpfNo(), 
									mdDto.getStorageFolderNameSrc(), storageFolderCnt );

							// ごみ箱以外ににあるデータは格納先フォルダをごみ箱に変更
							rmdDto.setRmdDelFlg( true );
							rmdDto.setMpfNo( mpfDto.getMpfNo() );
							rmdDto.setRmdStorageRecvName( mdDto.getStorageFolderNameSrc() );
							cnt += this.receiptMailDataDao.update( rmdDto );

							// 10/07/19 ootsubo 
							this.insertLuceneIndexAdd( mdDto, rmdDto );


							// DB更新後に関連ファイルをごみ箱フォルダへ移動する
							moveDustBoxList.add( mdDto );
						} else {

							// 09/08/11 ootsubo 速度が気になる場合は日時バッチに処理を移行する。
							// → 09/09/23 論理削除に変更し、物理削除は日時バッチで行うよう修正。
							cnt += this.receiptMailDataDao.updateCompDelFlg(
									companyCd, 
									mpaNo,
									mpfDto.getMpfNo(),
									rmdDto.getRmdNo() );
						}

						// 送信メールデータ
					} else {

						if( true == GrStr.isBlank( mdDto.getStorageFolderName() ) ) {
							mdDto.setStorageFolderName( HmConst.SEND_MAIL_FOLDER_NAME );
						}

						// 10/07/11 ootsubo ext3 ディレクトリ上限対応
						// 移動先のフォルダ情報設定
						Integer storageFolderCnt = 0;
						if( true == GrStr.isBlank( mpfDto.getMpfStorageSendName() ) ) {
							int storageCnt = 
								this.receiptMailDataDao.selectCntByMpf( 
										mpfDto.getCompanyCd(), 
										mpfDto.getMpaNo(), 
										mpfDto.getMpfNo() );

							if( HmConst.MPF_DIRECTORY_LIMIT <= storageCnt ) {
								mdDto.setStorageFolderNameSrc( HmConst.SEND_MAIL_FOLDER_NAME + "2" );
								storageFolderCnt = 1;
							} else {
								mdDto.setStorageFolderNameSrc( HmConst.SEND_MAIL_FOLDER_NAME );
								storageFolderCnt = storageCnt + 1;
							}
						} else {
							if( HmConst.MPF_DIRECTORY_LIMIT <= mpfDto.getMpfStorageSendCnt() ) {
								if( 4 < mpfDto.getMpfStorageSendName().length() ) {
									mdDto.setStorageFolderNameSrc( 
											mpfDto.getMpfStorageSendName().substring( 0, 4 ) 
											+ ( Integer.parseInt( mpfDto.getMpfStorageSendName().substring( 4 ) ) + 1 ) );
								} else {
									mdDto.setStorageFolderNameSrc( mpfDto.getMpfStorageSendName() + "2" );
								}
								storageFolderCnt = 1;
							} else {
								mdDto.setStorageFolderNameSrc( mpfDto.getMpfStorageSendName() );
								storageFolderCnt = mpfDto.getMpfStorageSendCnt() + 1;
							}
						}
						this.mailProFolderDao.updateStorageInfoSend(
								mpfDto.getCompanyCd(), mpfDto.getMpaNo(), mpfDto.getMpfNo(), 
								mdDto.getStorageFolderNameSrc(), storageFolderCnt );

						// 画面表示DTOからテーブルDTOに値を移す
						SendMailDataDto smdDto = 
							this.setSmdDto( mdDto );

						if( false == HmConst.MP_STD_FOLDER_BOX.equals( mpfName ) ) {

							// ごみ箱以外ににあるデータは格納先フォルダをごみ箱に変更
							smdDto.setSmdDelFlg( true );
							smdDto.setMpfNo( mpfDto.getMpfNo() );
							smdDto.setSmdStorageSendName( mdDto.getStorageFolderNameSrc() );
							cnt += this.sendMailDataDao.update( smdDto );

							// 10/07/19 ootsubo 
							this.insertLuceneIndexAdd( mdDto, smdDto );

							// DB更新後に関連ファイルをごみ箱フォルダへ移動する
							moveDustBoxList.add( mdDto );
						} else {

							// 09/08/11 ootsubo 速度が気になる場合は日時バッチに処理を移行する。
							// → 09/09/23 論理削除に変更し、物理削除は日時バッチで行うよう修正。
							cnt += this.sendMailDataDao.updateCompDelFlg(
									companyCd, 
									mpaNo,
									mpfDto.getMpfNo(),
									smdDto.getSmdNo() );
						}
					}
				} catch ( NotSingleRowUpdatedRuntimeException e ) {
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}
		}

		// ファイルをごみ箱へ移動
		this.moveDustBoxFolder( companyCd, moveDustBoxList, mpaNo, mpfDto.getMpfNo() );

		return cnt;
	}

	/**
	 * メールデータ全件数取得
	 * @return
	 */
	public int selectCntByInputCond( final Hmmb01602Page page, final Integer companyCd ) throws IOException {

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
//		if( false == GrStr.isBlank( page.searchAppend ) ) {
//		if( true == Hmmb01602Page.SEARCH_APPEND_NOT_EXSIT.equals( page.searchAppend ) ) {
//		appendFlg = false;
//		} else {
//		appendFlg = true;
//		}
//		}

		// 受信
		if( true == HmConst.MP_STD_FOLDER_REC.equals( page.mpfName ) ) {

			List<Integer> rmdNoList = null;
			if( null != queryString ) {
				rmdNoList = this.luceneSearch( companyCd, page.selMpaNo, mpfDto, false, queryString );
				if( null == rmdNoList || 0 == rmdNoList.size() ) {
					return 0;
				}
			}

			return this.mailDataDao.selectRmdCntByInputCond(
					companyCd,
					page.selMpaNo,
					page.selMpfNo,
					mpsNoCondRecv,
					null,
					null,
					null,
					null,
					appendFlg
			);

			// 送信
		} else if( true == HmConst.MP_STD_FOLDER_SEND.equals( page.mpfName ) ) {

			List<Integer> smdNoList = null;
			if( null != queryString ) {
				smdNoList = this.luceneSearch( companyCd, page.selMpaNo, mpfDto, true, queryString );
				if( null == smdNoList || 0 == smdNoList.size() ) {
					return 0;
				}
			}

			return this.mailDataDao.selectSmdCntByInputCond(
					companyCd,
					page.selMpaNo,
					page.selMpfNo,
					mpsNoCondSend,
					smdNoList,
					null,
					null,
					null,
					appendFlg
			);

			// ごみ箱
		} else if( true == HmConst.MP_STD_FOLDER_BOX.equals( page.mpfName ) ) {

			List<Integer> rmdNoList = null;
			List<Integer> smdNoList = null;
			if( null != queryString ) {
				rmdNoList = this.luceneSearch( companyCd, page.selMpaNo, mpfDto, false, queryString );
				smdNoList = this.luceneSearch( companyCd, page.selMpaNo, mpfDto, true, queryString );
			}
			if( ( null == rmdNoList || 0 == rmdNoList.size() )
					&& ( null == smdNoList || 0 == smdNoList.size() ) 
					&& null != queryString ) {
				return 0;
			}
			if( null != rmdNoList && null != smdNoList ) {
				if( ( 0 < rmdNoList.size() && 0 == smdNoList.size() ) ){
					return this.mailDataDao.selectRmdCntByInputCond(
							companyCd,
							page.selMpaNo,
							page.selMpfNo,
							mpsNoCondRecv,
							rmdNoList,
							null,
							null,
							null,
							appendFlg
					);
				} else if( ( 0 < smdNoList.size() && 0 == rmdNoList.size() ) ){
					return this.mailDataDao.selectSmdCntByInputCond(
							companyCd,
							page.selMpaNo,
							page.selMpfNo,
							mpsNoCondSend,
							smdNoList,
							null,
							null,
							null,
							appendFlg
					);
				}
			}

			return this.mailDataDao.selectMdCntByInputCond(
					companyCd,
					page.selMpaNo,
					page.selMpfNo,
					mpsNoCondRecv,
					null,
					rmdNoList,
					smdNoList,
					null,
					null,
					null,
					appendFlg
			);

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
				return 0;
			}
			if( null != rmdNoList && null != smdNoList ) {
				if( ( 0 < rmdNoList.size() && 0 == smdNoList.size() ) ){
					return this.mailDataDao.selectRmdCntByInputCond(
							companyCd,
							page.selMpaNo,
							page.selMpfNo,
							mpsNoCondRecv,
							rmdNoList,
							null,
							null,
							null,
							appendFlg
					);
				} else if( ( 0 < smdNoList.size() && 0 == rmdNoList.size() ) ){
					return this.mailDataDao.selectSmdCntByInputCond(
							companyCd,
							page.selMpaNo,
							page.selMpfNo,
							mpsNoCondSend,
							smdNoList,
							null,
							null,
							null,
							appendFlg
					);
				}
			}

			return this.mailDataDao.selectMdCntByInputCond(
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
					appendFlg
			);
		}
	}

	/**
	 * メール下書きデータ全件数取得
	 * @return
	 */
	public int selectDraftCnt( final Integer companyCd, final Integer mpaNo ) {

		return this.saveSendMailDao.selectDraftCntByMpaNo( companyCd, mpaNo );
	}
	
	/** 
	 * Lucene検索のクエリを作成
	 * @param page
	 * @return
	 */
	private String makeLuceneQuery( final Hmmb01602Page page ) {

		String queryString = null;

//		String searchToInfo = this.hmMailLuceneUtil.replaceCode( page.searchToInfo );
//		if( false == GrStr.isBlank( searchToInfo ) ) {
//		queryString = "to:" + searchToInfo;
//		}
//		String searchFromInfo = this.hmMailLuceneUtil.replaceCode( page.searchFromInfo );
//		if( false == GrStr.isBlank( searchFromInfo ) ) {
//		if( null == queryString ) {
//		queryString = "from:" + searchFromInfo;
//		} else {
//		queryString += " AND from:" + searchFromInfo;
//		}
//		}
//		String searchSubject = this.hmMailLuceneUtil.replaceCode( page.searchSubject );
//		if( false == GrStr.isBlank( searchSubject ) ) {
//		if( null == queryString ) {
//		queryString = "subject:" + searchSubject;
//		} else {
//		queryString += " AND subject:" + searchSubject;
//		}
//		}
//		String searchComment = this.hmMailLuceneUtil.replaceCode( page.searchComment );
//		if( false == GrStr.isBlank( searchComment ) ) {
//		if( null == queryString ) {
//		queryString = "comment:" + searchComment;
//		} else {
//		queryString += " AND comment:" + searchComment;
//		}
//		}
//		String  searchBody = this.hmMailLuceneUtil.replaceCode( page.searchBody );
//		if( false == GrStr.isBlank( searchBody ) ) {
//		if( null == queryString ) {
//		queryString = "body:" + searchBody;
//		} else {
//		queryString += " AND body:" + searchBody;
//		}
//		}
//		if( null != date && "" != date ) {
//		if( null == queryString ) {
//		queryString = "date:" + date;
//		} else {
//		queryString += " AND date:" + date;
//		}
//		}
//		if( false == GrStr.isBlank( page.searchAppend ) ) {
//		String append = null;
//		if( true == Hmma01600Page.SEARCH_APPEND_NOT_EXSIT.equals( page.searchAppend ) ) {
//		append = "false";
//		} else {
//		append = "true";
//		}
//		if( null == queryString ) {
//		queryString = "append:" + append;
//		} else {
//		queryString += " AND append:" + append;
//		}
//		}

		return queryString;
	}

	/**
	 * メール受信
	 *
	 */
	public void doReceiveMail( final Integer companyCd, final Integer mpaNo ) 
	throws IOException, MessagingException {

		// ジョイントメールアプリ情報取得
		MailProAppDto mpaDto = 
			this.mailProAppDao.selectById( companyCd, mpaNo );

		if( null == mpaDto
				|| null == mpaDto.getMpaAccount() 
				|| null == mpaDto.getMpaPassword() ) {
			return;
		}

		this.hmMailReceiver.popSvrInfo( mpaDto );

		this.hmMailReceiver.receiveProc();
	}
	
	/**
	 * メール削除
	 * @return
	 */
	public int doDelete
	( final Integer companyCd, final List<SaveSendMailDto> saveMailDataItems )
	throws Exception {
		
		int cnt = 0;
		
//		List<SaveSendMailDto> delSsmList = new ArrayList<SaveSendMailDto>();
		
		for( SaveSendMailDto ssmDto : saveMailDataItems ) {
		
			if( true == ssmDto.isChkFlgInput() ) {
				try {
					// 10/12/20 ootsubo 論理削除に変更
//					cnt += this.saveSendMailDao.delete( ssmDto );
					this.saveSendMailDao.updateCompDelFlg( ssmDto.getCompanyCd(), ssmDto.getMpaNo(), ssmDto.getSsmNo() );
				} catch ( NotSingleRowUpdatedRuntimeException e ) {
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
//				// DB更新後に関連ファイルを削除する
//				delSsmList.add( ssmDto );
			}
		}
		
//		// 下書きメール格納フォルダ削除
//		this.delSaveMailFolder( companyCd, delSsmList );
		
		return cnt;
	}
	
//	/**
//	 * 下書きメール格納フォルダを削除する
//	 * @param delMdList
//	 */
//	private void delSaveMailFolder( final Integer companyCd, final List<SaveSendMailDto> delSsmList )
//	throws Exception {
//
//		Hashtable<String, String> bkDirHt = new Hashtable<String, String>();
//		List<String> delList = new ArrayList<String>();
//		List<String> bkList = new ArrayList<String>();
//		
//		boolean error = false;
//		Exception ex = new Exception();
//		
//		try {
//			// メールフォルダ
//			String saveMailDir =
//				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
//				File.separator +
//				HmConst.COMPANY_FOLDER_NAME + 
//				File.separator +
//				companyCd + 
//				File.separator +
//				HmConst.MAIL_FOLDER_NAME;
//			
//			for( SaveSendMailDto ssmDto : delSsmList ) {
//				
//				String mailDataDir = null;
//				String mailDataBkDir = null;
//				
//				mailDataDir = 
//					saveMailDir + 
//					File.separator +
//					ssmDto.getMpaNo() +
//					File.separator +
//					HmConst.SAVE_MAIL_FOLDER_NAME +
//					File.separator +
//					ssmDto.getSsmNo();
//
//				// メールファイルバックアップ
//				mailDataBkDir = mailDataDir + HmConst.MAIL_BK_NAME;
//				GrFile.copyDirectory( mailDataDir, mailDataBkDir );
//				bkDirHt.put( mailDataDir, mailDataBkDir );
//				bkList.add( mailDataBkDir );
//
//				// 削除
//				GrFile.del( mailDataDir );
//				delList.add( mailDataDir );
//			}
//			
//		} catch( Exception e ) {
//			
//			error = true;
//			ex = e;
//			
//			try {
//				for( String dir : delList ) {
//					
//					String bkDir = bkDirHt.get( dir );
//					
//					// メールファイルリストア
//					GrFile.moveDirectory( bkDir, dir );
//				}
//			} catch( Exception ee ) {
//				ex = e;
//			}
//			
//		} finally {
//			
//			// バックアップフォルダ削除
//			try {
//				for( String dir : bkList ) {
//					
//					// 削除
//					GrFile.del( dir );
//				}
//			} catch( Exception e ) {
//				throw e;
//			}
//		}
//		
//		// メソッド内でエラーをcatchしているので、
//		// エラー時はExceptinをthrowする。
//		if( true == error ) {
//			throw ex;
//		}
//	}
	public void dateTimeCut(Hmmb01602Page page){
		for(MailDataDto dto:page.mailProItems){
			String today = GrDate.getSysDateTimeStr("yyyy/MM/dd");
			String mdTimeStr = dto.getMdDateStr().substring(11);
			String mdDateStr = dto.getMdDateStr().substring(0,11);
			
			if(dto.getMdDateStr().indexOf(today) >= 0){
				dto.setMdDateStr(mdTimeStr);
			}else{
				dto.setMdDateStr(mdDateStr);
			}
		}
	}
}
