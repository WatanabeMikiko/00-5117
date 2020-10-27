package jp.co.groony.hm.batch.statical.hmma.hmma016;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailLuceneUtil;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.MailLuceneDataCtrlInfoDao;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dao.ReceiptMailDataDao;
import jp.co.groony.hm.dao.RmdLuceneIndexAddDao;
import jp.co.groony.hm.dao.SendMailDataDao;
import jp.co.groony.hm.dao.SmdLuceneIndexAddDao;
import jp.co.groony.hm.dto.MailLuceneDataCtrlInfoDto;
import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.dto.ReceiptMailDataDto;
import jp.co.groony.hm.dto.RmdLuceneIndexAddDto;
import jp.co.groony.hm.dto.SendMailDataDto;
import jp.co.groony.hm.dto.SmdLuceneIndexAddDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.hm.web.hmma.hmma016.MailInfoDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.apache.lucene.index.IndexWriter;
import org.apache.lucene.index.Term;
import org.apache.lucene.store.AlreadyClosedException;


/**
 * メールデータluceneインデックス更新タスク
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * 10/07/19 ext3移行後のバッチ。最新。
 *
 * @author ootsubo
*/
public class Hmma01683STask extends HmSTask{

	/**
	 * 子クラス用のロガー
	 */
    private static Logger clog = Logger.getLogger(Hmma01683STask.class);

    /**
	 * Lucene util
	 */
	private HmMailLuceneUtil hmMailLuceneUtil;

	/**
	 * Lucene IndexWriter Rmd
	 */
	private IndexWriter rmdWriter;

	/**
	 * Lucene IndexWriter Smd
	 */
	private IndexWriter smdWriter;

    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();

	/**
	 * メールアプリTBL DAO
	 */
	private MailProAppDao mailProAppDao;

	/**
	 * 受信メールluceneインデックス作成予定データTBL DAO
	 */
	private RmdLuceneIndexAddDao rmdLuceneIndexAddDao;

	/**
	 * 受信メールデータTBL DAO
	 */
	private ReceiptMailDataDao receiptMailDataDao;

	/**
	 * 送信メールluceneインデックス更新予定データTBL DAO
	 */
	private SmdLuceneIndexAddDao smdLuceneIndexAddDao;

	/**
	 * 送信メールデータTBL DAO
	 */
	private SendMailDataDao sendMailDataDao;

	/**
	 * ジョイントメールLuceneデータ処理コントローラ情報TBL DAO
	 */
	private MailLuceneDataCtrlInfoDao mailLuceneDataCtrlInfoDao;

	/**
	 * タスクメイン処理
	 *
	 */
	public void executeTask() throws IOException {

		clog.info("■■■■■メールデータ検索インデックス更新処理START■■■■■");

		boolean wBootFlg = false;
		String wbootFilePath = hmProp.rPropStr( "stask.maillucene.wbootfile.path" );

   		// メールデータ検索インデックス更新タスクの２重起動制御ファイルの確認
		if( true == GrFile.isExistFile( wbootFilePath ) ) {
			clog.error( "メールデータ検索インデックス更新タスクの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了" );
			wBootFlg = true;
			clog.info("■■■■■メールデータ検索インデックス更新処理END■■■■■");
			return;		//プロセス終了
		} else {
			//２重起動制御ファイルの生成
				Writer fw = new OutputStreamWriter( new FileOutputStream( wbootFilePath ), "UTF-8" );
				fw.write( GrDate.getSysDateTimeStr( "yyyy/MM/dd HH:mm" ) );
				fw.close();
				clog.info( "２重起動制御ファイル[" + wbootFilePath + "]を生成しました。" );
		}

		clog.info("********************メールデータ検索インデックス更新タスク起動。********************");

		//初期化
		boolean exceptionFlg = false;

		try {

			while( true ) {

//				clog.info("■■■■■メールデータ検索インデックス更新開始■■■■■");

				MailLuceneDataCtrlInfoDto mldciDto = this.mailLuceneDataCtrlInfoDao.selectById(1);

				if( true == mldciDto.isStopFlg() ) {
					break;
				}

				this.updMailLuceneIndex();

				if( true == mldciDto.isStopFlg() ) {
					break;
				}

//				clog.info("■■■■■メールデータ検索インデックス更新終了■■■■■");

				Thread.sleep( mldciDto.getTskInterval() );
			}

		} catch( Exception e ) {
			clog.error("[executeTask]予期しない例外発生");
			exceptionPrint(e);
			exceptionFlg = true;

		} finally {

			if( exceptionFlg ) {
				clog.error("[executeTask]メールデータ検索インデックス更新タスクを終了します。（予期しない例外）--------------------------");
			} else {
				clog.info("[executeTask]メールデータ検索インデックス更新タスクを終了します。（停止指示により正常終了）-------------------------------------");
			}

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
	}

	/**
	 * メールluceneインデックス更新
	 * ※非トランザクション
	 */
	public void updMailLuceneIndex() throws Exception {

		// エラーログ用
		Integer companyCd = null;
		Integer mpaNo = null;
		String mpaName = null;

		try {

			MailProAppDto mpaDto = new MailProAppDto();

			// **************１．受信メールインデックス更新************** //

			// 会社コード・アプリ番号・フォルダ番号・格納フォルダ名でグループ化して一覧取得
			List<RmdLuceneIndexAddDto> rliaDtoList =
				this.rmdLuceneIndexAddDao.selectOnGroupStorageFolder();

//			// 内部フォルダ単位開始ログ
//			if( null != rliaDtoList && 0 < rliaDtoList.size() ) {
//				if( null != rliaDtoList && 0 < rliaDtoList.size() ) {
//					RmdLuceneIndexAddDto logRliaDto = rliaDtoList.get(0);
//					clog.info( "[受信メールデータluceneインデックス更新開始]" + "会社コード：" + logRliaDto.getCompanyCd() +
//							"　アプリ：" + logRliaDto.getMpaNo() + "フォルダ：" + logRliaDto.getMpfNo()  +
//							"　内部フォルダ名：" +  logRliaDto.getStorageRecvName() + "　" + rliaDtoList.size() + "件" );
//				}
//			}

			for( RmdLuceneIndexAddDto rliaDto : rliaDtoList ) {

				if( rliaDto.getMpaNo() != mpaDto.getMpaNo() ) {
					mpaDto = this.mailProAppDao.selectById( rliaDto.getCompanyCd(), rliaDto.getMpaNo() );
					companyCd = mpaDto.getCompanyCd();
					mpaNo = mpaDto.getMpaNo();
					mpaName = mpaDto.getMpaName();
				}

			   	// luceneルートパス
				String luceneRootPath =
					hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
					File.separator  +
					HmConst.COMPANY_FOLDER_NAME +
					File.separator +
					mpaDto.getCompanyCd() +
					File.separator +
					HmConst.MAIL_FOLDER_NAME +
					File.separator  +
					mpaDto.getMpaNo() +
		    		File.separator +
		    		rliaDto.getMpfNo() +
		    		File.separator +
		    		rliaDto.getStorageRecvName() +
		    		File.separator +
		    		HmConst.LUCENE_ROOT;
			   	// インデックスファイルパス
		    	String indexPathRmd =
		    		luceneRootPath +
		    		File.separator +
		    		HmConst.LUCENE_INDEX_FOLDER;
		    	// データファイルパス
		    	String docPathRmd =
		    		luceneRootPath +
		    		File.separator +
		    		HmConst.LUCENE_DATA_FOLDER;

				this.rmdWriter = this.hmMailLuceneUtil.openIndexWriter( indexPathRmd, 1, false );
		    	if( null != this.rmdWriter ) {
		    		this.rmdWriter.setMergeFactor(100);
		    		this.rmdWriter.setMaxBufferedDocs(100);
		    	}

				// luceneファイル単位 更新予定リスト取得
				List<RmdLuceneIndexAddDto> rliaDtoList2 =
					this.rmdLuceneIndexAddDao.selectByStorageFolderNameOnMpf(
							rliaDto.getCompanyCd(), rliaDto.getMpaNo(), rliaDto.getMpfNo(), rliaDto.getStorageRecvName() );

				// インデックス更新予定データ毎にループ
				boolean ret = false;
				List<RmdLuceneIndexAddDto> rliaDelList = new ArrayList<RmdLuceneIndexAddDto>();
				for( RmdLuceneIndexAddDto rliaDto2 : rliaDtoList2 ) {

					// 受信メールインデックス削除
					if( true == HmConst.MAIL_LUCENE_INDEX_UPD_KBN_DEL.equals( rliaDto2.getUpdKbn() ) ) {
						Term term = new Term( "filename", GrFile.getNoExtencionFileName( rliaDto2.getRmdNo() + ".txt" ) );
						this.rmdWriter.deleteDocuments( term );
						this.delRmdLuceneDataFile( rliaDto2 );
		    			rliaDelList.add( rliaDto2 );
						continue;
					}

			    	if( null != this.rmdWriter ) {
						// 受信メールインデックス追加
			    		ret = this.addRmdLuceneIndex( mpaDto, rliaDto2, docPathRmd, indexPathRmd );

			    		if( true == ret ) {
			    			// インデックス作成に成功したデータのみ予定TBLから削除する。
			    			rliaDelList.add( rliaDto2 );
			    		}
			    	}
				}

				// ************************３．後処理************************ //
				// lucene writer rmd close
				if( null != this.rmdWriter ) {
			        this.rmdWriter.expungeDeletes();
					this.rmdWriter.optimize();
					this.rmdWriter.close();
					// 10/09/26 ootsubo
					this.rmdWriter = null;
					// 更新予定テーブル削除
					// writerがnullの場合は、インデックス更新に失敗したとみなし、更新予定を削除せず保持する。
					for( RmdLuceneIndexAddDto rliaDelDto : rliaDelList ) {
						this.rmdLuceneIndexAddDao.delete( rliaDelDto );
					}

				}
//				// 更新予定テーブル削除
//				// writerがnullの場合は、インデックス更新に失敗したとみなし、更新予定を削除せず保持する。
//				if( null != this.rmdWriter ) {
//					for( RmdLuceneIndexAddDto rliaDelDto : rliaDelList ) {
//						this.rmdLuceneIndexAddDao.delete( rliaDelDto );
//					}
//				}
//				this.rmdWriter = null;
			}

//			// 内部フォルダ単位終了ログ
//			if( null != rliaDtoList && 0 < rliaDtoList.size() ) {
//				if( null != rliaDtoList && 0 < rliaDtoList.size() ) {
//					RmdLuceneIndexAddDto logRliaDto = rliaDtoList.get(0);
//					clog.info( "[受信メールデータluceneインデックス更新終了]" + "会社コード：" + logRliaDto.getCompanyCd() +
//							"　アプリ：" + logRliaDto.getMpaNo() + "フォルダ：" + logRliaDto.getMpfNo()  +
//							"　内部フォルダ名：" +  logRliaDto.getStorageRecvName() + "　" + rliaDtoList.size() + "件" );
//				}
//			}

			// **************２．送信メールインデックス更新************** //

			// 会社コード・アプリ番号・フォルダ番号・格納フォルダ名でグループ化して一覧取得
			List<SmdLuceneIndexAddDto> sliaDtoList =
				this.smdLuceneIndexAddDao.selectOnGroupStorageFolder();

//			// 内部フォルダ単位開始ログ
//			if( null != sliaDtoList && 0 < sliaDtoList.size() ) {
//				if( null != sliaDtoList && 0 < sliaDtoList.size() ) {
//					SmdLuceneIndexAddDto logSliaDto = sliaDtoList.get(0);
//					clog.info( "[送信メールデータluceneインデックス更新開始]" + "会社コード：" + logSliaDto.getCompanyCd() +
//							"　アプリ：" + logSliaDto.getMpaNo() + "フォルダ：" + logSliaDto.getMpfNo()  +
//							"　内部フォルダ名：" +  logSliaDto.getStorageSendName() + "　" + rliaDtoList.size() + "件" );
//				}
//			}

			for( SmdLuceneIndexAddDto sliaDto : sliaDtoList ) {

				if( sliaDto.getMpaNo() != mpaDto.getMpaNo() ) {
					mpaDto = this.mailProAppDao.selectById( sliaDto.getCompanyCd(), sliaDto.getMpaNo() );
					companyCd = mpaDto.getCompanyCd();
					mpaNo = mpaDto.getMpaNo();
					mpaName = mpaDto.getMpaName();
				}

			   	// luceneルートパス
				String luceneRootPath =
					hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
					File.separator  +
					HmConst.COMPANY_FOLDER_NAME +
					File.separator +
					mpaDto.getCompanyCd() +
					File.separator +
					HmConst.MAIL_FOLDER_NAME +
					File.separator  +
					mpaDto.getMpaNo() +
		    		File.separator +
		    		sliaDto.getMpfNo() +
		    		File.separator +
		    		sliaDto.getStorageSendName() +
		    		File.separator +
		    		HmConst.LUCENE_ROOT;
			   	// インデックスファイルパス
		    	String indexPathSmd =
		    		luceneRootPath +
		    		File.separator +
		    		HmConst.LUCENE_INDEX_FOLDER;
		    	// データファイルパス
		    	String docPathSmd =
		    		luceneRootPath +
		    		File.separator +
		    		HmConst.LUCENE_DATA_FOLDER;

		    	this.smdWriter = this.hmMailLuceneUtil.openIndexWriter( indexPathSmd, 1, false );
		    	if( null != this.smdWriter ) {
		    		this.smdWriter.setMergeFactor(100);
		    		this.smdWriter.setMaxBufferedDocs(100);
		    	}

				// luceneファイル単位 更新予定リスト取得
				List<SmdLuceneIndexAddDto> sliaDtoList2 =
					this.smdLuceneIndexAddDao.selectByStorageFolderNameOnMpf(
							sliaDto.getCompanyCd(), sliaDto.getMpaNo(), sliaDto.getMpfNo(), sliaDto.getStorageSendName() );

				// インデックス更新予定データ毎にループ
				boolean ret = false;
				List<SmdLuceneIndexAddDto> sliaDelList = new ArrayList<SmdLuceneIndexAddDto>();
				for( SmdLuceneIndexAddDto sliaDto2 : sliaDtoList2 ) {

					// 送信メールインデックス削除
					if( true == HmConst.MAIL_LUCENE_INDEX_UPD_KBN_DEL.equals( sliaDto2.getUpdKbn() ) ) {
						Term term = new Term( "filename", GrFile.getNoExtencionFileName( sliaDto2.getSmdNo() + ".txt" ) );
						this.smdWriter.deleteDocuments( term );
						this.delSmdLuceneFileData( sliaDto2 );
						sliaDelList.add( sliaDto2 );
						continue;
					}

			    	if( null != this.smdWriter ) {
						// 送信メールインデックス追加
						ret = this.addSmdLuceneIndex( mpaDto, sliaDto2, docPathSmd, indexPathSmd );

						if( true == ret ) {
			    			// インデックス作成に成功したデータのみ予定TBLから削除する。
							sliaDelList.add( sliaDto2 );
			    		}
			    	}
				}

				// ************************３．後処理************************ //
				// lucene writer smd close
				if( null != this.smdWriter ) {
			        this.smdWriter.expungeDeletes();
					this.smdWriter.optimize();
					this.smdWriter.close();
					// 10/09/26 ootsubo
					this.smdWriter = null;
					// 更新予定テーブル削除
					// writerがnullの場合は、インデックス更新に失敗したとみなし、更新予定を削除せず保持する。
					for( SmdLuceneIndexAddDto sliaDelDto : sliaDelList ) {
						this.smdLuceneIndexAddDao.delete( sliaDelDto );
					}
				}
//
//				// 更新予定テーブル削除
//				// writerがnullの場合は、インデックス更新に失敗したとみなし、更新予定を削除せず保持する。
//				if( null != this.smdWriter ) {
//					for( SmdLuceneIndexAddDto sliaDelDto : sliaDelList ) {
//						this.smdLuceneIndexAddDao.delete( sliaDelDto );
//					}
//				}
//				this.smdWriter = null;
			}

//			// 内部フォルダ単位終了ログ
//			if( null != sliaDtoList && 0 < sliaDtoList.size() ) {
//				if( null != sliaDtoList && 0 < sliaDtoList.size() ) {
//					SmdLuceneIndexAddDto logSliaDto = sliaDtoList.get(0);
//					clog.info( "[送信メールデータluceneインデックス更新終了]" + "会社コード：" + logSliaDto.getCompanyCd() +
//							"　アプリ：" + logSliaDto.getMpaNo() + "フォルダ：" + logSliaDto.getMpfNo()  +
//							"　内部フォルダ名：" +  logSliaDto.getStorageSendName() + "　" + rliaDtoList.size() + "件" );
//				}
//			}

		} catch( Exception e ) {
			clog.error( "[メールデータluceneインデックス更新エラー]" + "会社コード：" + companyCd + "　アプリ：" + mpaName + "(" + mpaNo + ")" );
			exceptionPrint(e);
		} finally {

			// lucene writer rmd close
			if( null != this.rmdWriter ) {
				try {
			        this.rmdWriter.expungeDeletes();
					this.rmdWriter.optimize();
					this.rmdWriter.close();
				} catch( AlreadyClosedException e ) {

				} finally {
					this.rmdWriter = null;
				}
			}
			// lucene writer smd close
			if( null != this.smdWriter ) {
				try {
			        this.smdWriter.expungeDeletes();
					this.smdWriter.optimize();
					this.smdWriter.close();
				} catch( AlreadyClosedException e ) {

				} finally {
					this.smdWriter = null;
				}
			}
		}
	}

	/**
	 * 受信メールインデックス追加
	 *
	 */
	private boolean addRmdLuceneIndex( final MailProAppDto mpaDto, final RmdLuceneIndexAddDto rliaDto, final String docPath, final String indexPath ) throws IOException {

		try {

			// 受信データ取得
			ReceiptMailDataDto rmdDto =
				this.receiptMailDataDao.selectById( rliaDto.getCompanyCd(), rliaDto.getRmdNo() );

			// 既にごみ箱から消去されたデータはインデックスの削除のみを行う
			if( null == rmdDto ) {
				Term term = new Term( "filename", GrFile.getNoExtencionFileName( rliaDto.getRmdNo() + ".txt" ) );
				this.rmdWriter.deleteDocuments( term );
				this.delRmdLuceneDataFile( rliaDto );
				return true;
			}

			// メールデータディレクトリ
			String mailDir =
	    		hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator  +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				rmdDto.getCompanyCd() +
				File.separator +
				HmConst.MAIL_FOLDER_NAME +
				File.separator  +
				rmdDto.getMpaNo() +
	    		File.separator +
	    		rmdDto.getMpfNo() +
	    		File.separator +
	    		rliaDto.getStorageRecvName() +
	    		File.separator +
	    		rmdDto.getRmdNo();

			// メールデータ取得
			MailInfoDto miDto = null;
			try {
				miDto = (MailInfoDto)GrFile.deserialize( mailDir + File.separator + rmdDto.getRmdNo() + ".xml" );
			} catch( Exception e ) {
				clog.error( "[受信データ格納ファイルエラー]" + "会社コード：" + rmdDto.getCompanyCd() + "　アプリ：" + mpaDto.getMpaName() + "(" + rmdDto.getMpaNo() + ")" );
				exceptionPrint(e);
			}
			// 宛先
			String toInfo = "";
	    	if( null != miDto && null != miDto.getToInfoList() ) {
		    	for( String str : miDto.getToInfoList() ) {
		    		toInfo += str + " ";
		    	}
	    	}
	    	if( null != miDto && null != miDto.getCcInfoList() ) {
		    	for( String str : miDto.getCcInfoList() ) {
		    		toInfo += str + " ";
		    	}
	    	}

	    	// 本文
	    	String bodyTextFilePath = mailDir + File.separator + rmdDto.getRmdNo() + ".txt";
			String body = "";
			if( true == GrFile.isExistFile( bodyTextFilePath ) ) {
				body = GrFile.getTextFile( bodyTextFilePath, "utf-8" );
			}

			// 更新前(移動前)のインデックスを削除
			if( false == rliaDto.getLucenePath().equals( rliaDto.getLucenePathOld() ) ) {
				this.delRmdLuceneIndex( rliaDto );
			}

			this.hmMailLuceneUtil.makeDocumentFile(
	    			docPath,
	    			rmdDto.getRmdNo().toString(),
	    			toInfo,
	    			rmdDto.getRmdFromAdd() + " " + rmdDto.getRmdFromName(),
	    			miDto == null ? rmdDto.getRmdSubject() : miDto.getSubject(),
	    			body,
	    			miDto == null ? "" : miDto.getDate(),
	    			rmdDto.isRmdAppendFlg() == false ? "false" : "true",
	    			rmdDto.getRmdComment()
	    			);

	    	this.hmMailLuceneUtil.makeIndexFile(
	    			this.rmdWriter,
	    			indexPath,
	    			rmdDto.getRmdNo().toString(),
	    			toInfo,
	    			rmdDto.getRmdFromAdd() + " " + rmdDto.getRmdFromName(),
	    			miDto == null ? rmdDto.getRmdSubject() : miDto.getSubject(),
	    			body,
	    			miDto == null ? "" : miDto.getDate(),
	    			rmdDto.isRmdAppendFlg() == false ? "false" : "true",
					rmdDto.getRmdComment()
	    			);
		} catch( Exception e ) {
			clog.error( "[受信データインデックス作成エラー]" + "会社コード：" + rliaDto.getCompanyCd() + "　アプリNo：" + rliaDto.getMpaNo() + "受信番号：" + rliaDto.getRmdNo() );
			exceptionPrint(e);
			return false;
		}

		return true;
	}

	/**
	 * 受信メールデーファイル削除
	 *
	 */
	private void delRmdLuceneDataFile( final RmdLuceneIndexAddDto rliaDto ) throws Exception {

		if( true == GrStr.isBlank( rliaDto.getLucenePathOld() ) ) {
			return;
		}

		// 10/08/05 ここではデータファイルの削除のみを実行するよう修正
		String docPath =
		rliaDto.getLucenePathOld() +
		File.separator +
		HmConst.LUCENE_DATA_FOLDER;

		File file = new File( docPath + File.separator + rliaDto.getRmdNo() + ".txt" );
		file.delete();
	}

	/**
	 * 受信メールインデックス削除
	 *
	 */
	private void delRmdLuceneIndex( final RmdLuceneIndexAddDto rliaDto ) throws Exception {

		if( true == GrStr.isBlank( rliaDto.getLucenePathOld() ) ) {
			return;
		}

		String docPath =
			rliaDto.getLucenePathOld() +
			File.separator +
			HmConst.LUCENE_DATA_FOLDER;

		String indexPath =
			rliaDto.getLucenePathOld() +
			File.separator +
			HmConst.LUCENE_INDEX_FOLDER;

		this.hmMailLuceneUtil.deleteLuceneFileNoOptimize(
				docPath,
				indexPath,
				rliaDto.getRmdNo() + ".txt" );
	}

	/**
	 * 送信メールインデックス追加
	 *
	 */
	private boolean addSmdLuceneIndex( final MailProAppDto mpaDto, final SmdLuceneIndexAddDto sliaDto, final String docPath, final String indexPath ) throws Exception {

		try {
			// 送信データ取得
			SendMailDataDto smdDto =
				this.sendMailDataDao.selectById( sliaDto.getCompanyCd(), sliaDto.getSmdNo() );

			// 既にごみ箱から消去されたデータはインデックスの削除のみを行う
			if( null == smdDto ) {
				Term term = new Term( "filename", GrFile.getNoExtencionFileName( sliaDto.getSmdNo() + ".txt" ) );
				this.smdWriter.deleteDocuments( term );
				this.delSmdLuceneFileData( sliaDto );
				return true;
			}

			// メールデータディレクトリ
			String mailDir =
	    		hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator  +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				smdDto.getCompanyCd() +
				File.separator +
				HmConst.MAIL_FOLDER_NAME +
				File.separator  +
				smdDto.getMpaNo() +
	    		File.separator +
	    		smdDto.getMpfNo() +
	    		File.separator +
	    		sliaDto.getStorageSendName() +
	    		File.separator +
	    		smdDto.getSmdNo();

			// メールデータ取得
			MailInfoDto miDto = null;
			try {
				miDto = (MailInfoDto)GrFile.deserialize( mailDir + File.separator + smdDto.getSmdNo() + ".xml" );
			} catch( Exception e ) {
				clog.error( "[送信データ格納ファイルエラー]" + "会社コード：" + mpaDto.getCompanyCd() + "　アプリ：" + mpaDto.getMpaName() + "(" + mpaDto.getMpaNo() + ")" );
				exceptionPrint(e);
			}
			// 宛先
			String toInfo = "";
	    	if( null != miDto && null != miDto.getToInfoList() ) {
		    	for( String str : miDto.getToInfoList() ) {
		    		toInfo += str + " ";
		    	}
	    	}
	    	if( null != miDto && null != miDto.getCcInfoList() ) {
		    	for( String str : miDto.getCcInfoList() ) {
		    		toInfo += str + " ";
		    	}
	    	}
	    	if( null != miDto && null != miDto.getBccInfoList() ) {
		    	for( String str : miDto.getBccInfoList() ) {
		    		toInfo += str + " ";
		    	}
	    	}

	    	// 本文
	    	String bodyTextFilePath = mailDir + File.separator + smdDto.getSmdNo() + ".txt";
			String body = "";
			if( true == GrFile.isExistFile( bodyTextFilePath ) ) {
				body = GrFile.getTextFile( bodyTextFilePath, "utf-8" );
			}

			// 更新前(移動前)のインデックスを削除
			if( false == sliaDto.getLucenePath().equals( sliaDto.getLucenePathOld() ) ) {
				this.delSmdLuceneIndex( sliaDto );
			}

			this.hmMailLuceneUtil.makeDocumentFile(
	    			docPath,
	    			smdDto.getSmdNo().toString(),
	    			toInfo,
	    			mpaDto.getMpaMailAddress() + " " + mpaDto.getMpaName(),
	    			miDto == null ? smdDto.getSmdSubject() : miDto.getSubject(),
	    			body,
	    			miDto == null ? "" : miDto.getDate(),
	    			smdDto.isSmdAppendFlg() == false ? "false" : "true",
	    			smdDto.getSmdComment()
	    			);

	    	this.hmMailLuceneUtil.makeIndexFile(
	    			this.smdWriter,
	    			indexPath,
	    			smdDto.getSmdNo().toString(),
	    			toInfo,
	    			mpaDto.getMpaMailAddress() + " " + mpaDto.getMpaName(),
	    			miDto == null ? smdDto.getSmdSubject() : miDto.getSubject(),
	    			body,
	    			miDto == null ? "" : miDto.getDate(),
	    			smdDto.isSmdAppendFlg() == false ? "false" : "true",
					smdDto.getSmdComment()
	    			);
		} catch( Exception e ) {
			clog.error( "[送信メールデータインデックス作成エラー]" + "会社コード：" + sliaDto.getCompanyCd() + "　アプリNo：" + sliaDto.getMpaNo() + "送信番号：" + sliaDto.getSmdNo() );
			exceptionPrint(e);
			return false;
		}

		return true;
	}

	/**
	 * 送信メールデータ削除
	 *
	 */
	private void delSmdLuceneFileData( final SmdLuceneIndexAddDto sliaDto ) throws Exception {

		if( true == GrStr.isBlank( sliaDto.getLucenePathOld() ) ) {
			return;
		}

		String docPath =
		sliaDto.getLucenePathOld() +
		File.separator +
		HmConst.LUCENE_DATA_FOLDER;

		File file = new File( docPath + File.separator + sliaDto.getSmdNo() + ".txt" );
		file.delete();
	}

	/**
	 * 送信メールインデックス削除
	 *
	 */
	private void delSmdLuceneIndex( final SmdLuceneIndexAddDto sliaDto ) throws Exception {

		if( true == GrStr.isBlank( sliaDto.getLucenePathOld() ) ) {
			return;
		}

		String docPath =
			sliaDto.getLucenePathOld() +
			File.separator +
			HmConst.LUCENE_DATA_FOLDER;

		String indexPath =
			sliaDto.getLucenePathOld() +
			File.separator +
			HmConst.LUCENE_INDEX_FOLDER;

		this.hmMailLuceneUtil.deleteLuceneFileNoOptimize(
				docPath,
				indexPath,
				sliaDto.getSmdNo() + ".txt" );
	}

	/**
     * 例外ログ出力
     */
    private static void exceptionPrint( Exception e ){
        clog.error("############################################################");
        clog.error(e);
        StackTraceElement elements[] = e.getStackTrace();
        for (int i=0, n=elements.length; i<n; i++) {
            clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
                elements[i].getMethodName()+"()");
        }
        clog.error("############################################################");
    }

	/**
	 * @param mailProAppDao 設定する mailProAppDao
	 */
	public void setMailProAppDao(MailProAppDao mailProAppDao) {
		this.mailProAppDao = mailProAppDao;
	}


	/**
	 * @param rmdLuceneIndexAddDao 設定する rmdLuceneIndexAddDao
	 */
	public void setRmdLuceneIndexAddDao(RmdLuceneIndexAddDao rmdLuceneIndexAddDao) {
		this.rmdLuceneIndexAddDao = rmdLuceneIndexAddDao;
	}


	/**
	 * @param receiptMailDataDao 設定する receiptMailDataDao
	 */
	public void setReceiptMailDataDao(ReceiptMailDataDao receiptMailDataDao) {
		this.receiptMailDataDao = receiptMailDataDao;
	}


	/**
	 * @param sendMailDataDao 設定する sendMailDataDao
	 */
	public void setSendMailDataDao(SendMailDataDao sendMailDataDao) {
		this.sendMailDataDao = sendMailDataDao;
	}


	/**
	 * @param smdLuceneIndexAddDao 設定する smdLuceneIndexAddDao
	 */
	public void setSmdLuceneIndexAddDao(SmdLuceneIndexAddDao smdLuceneIndexAddDao) {
		this.smdLuceneIndexAddDao = smdLuceneIndexAddDao;
	}

	/**
	 * @param hmMailLuceneUtil 設定する hmMailLuceneUtil
	 */
	public void setHmMailLuceneUtil(HmMailLuceneUtil hmMailLuceneUtil) {
		this.hmMailLuceneUtil = hmMailLuceneUtil;
	}

	/**
	 * @param mailLuceneDataCtrlInfoDao 設定する mailLuceneDataCtrlInfoDao
	 */
	public void setMailLuceneDataCtrlInfoDao(
			MailLuceneDataCtrlInfoDao mailLuceneDataCtrlInfoDao) {
		this.mailLuceneDataCtrlInfoDao = mailLuceneDataCtrlInfoDao;
	}
}