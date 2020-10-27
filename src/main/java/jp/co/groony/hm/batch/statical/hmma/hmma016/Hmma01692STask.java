package jp.co.groony.hm.batch.statical.hmma.hmma016;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailLuceneUtil;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dao.MailProFolderDao;
import jp.co.groony.hm.dao.ReceiptMailDataDao;
import jp.co.groony.hm.dao.SendMailDataDao;
import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.ReceiptMailDataDto;
import jp.co.groony.hm.dto.SendMailDataDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.hm.web.hmma.hmma016.MailInfoDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.apache.lucene.index.IndexWriter;




/**
 * メール検索用インデックスファイル作成バッチ
 * ※メール検索実装前(受信送信時にインデックス動的に生成)に、
 * 　既に作成されたメールデータのインデックスを作り直す為だけのバッチで、
 * 　システムには直接関係ない。
 * 
 * 一からindexファイルを作成するので注意。
 * 
 * 09/09/15 定期的にこのバッチを起動させるか、要検討。
 * →　インデックス作成はバッチ処理としたので、これは廃案。
 * 
 * 09/11/02 実行テスト
 * 成功率100%と思われる。
 * しかし、速度が…。
 * 450件を捌くのに約2分
 * 1万件で10分 と遅い。
 * あと、outofmemoryが発生する可能性がある(今のところローカルでのみ再現)。
 * 
 * 10/07/19 ReiserFsからext3への移行対応
 * 
 * @author ootsubo
 * 
 */
public abstract class Hmma01692STask extends HmSTask {

    private static Logger clog = Logger.getLogger(Hmma01692STask.class);
    
    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();
	
	/**
	 * ジョイントメールアプリテーブルDAO
	 */
	public MailProAppDao mailProAppDao;
	
	/**
	 * ジョイントメールフォルダテーブルDAO
	 */
	public MailProFolderDao mailProFolderDao;
	
	/**
	 * 受信データテーブルDAO
	 */
	public ReceiptMailDataDao receiptMailDataDao;
	
	/**
	 * 送信データテーブルDAO
	 */
	public SendMailDataDao sendMailDataDao;
	
	/**
	 * Lucene util
	 */
	public HmMailLuceneUtil hmMailLuceneUtil;
	
    /**
     * バッチ処理の実行
     * @throws Exception 
     */
    public void executeTask() throws Exception {
    	
    	System.out.println( GrDate.getSysDateTimeStr("yyyy/MM/dd HH:mm:sss") );
    	
		clog.info("[executeTask]タスクのメイン処理を開始します。 ");
    	
		try {
			// インデックス作成
			this.txMakeIndex();
			
		} catch (Exception e) {
			this.exceptionPrint(e);
		}
		
		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
		
		System.out.println( GrDate.getSysDateTimeStr("yyyy/MM/dd HH:mm:sss") );
    }

	/**
	 * インデックス作成処理
	 *
	 */
	public void txMakeIndex() throws Exception {
		
		clog.info("■■■■■インデックス作成処理START■■■■■");
		
		int recvAllCnt = 0;
		int sendAllCnt = 0;
		
		// アカウント単位でループ
		List<MailProAppDto> mpaDtoList = this.mailProAppDao.selectAll();
		for( MailProAppDto mpaDto : mpaDtoList ) {
			
			// フォルダ単位でループ
			List<MailProFolderDto> mpfDtoList = 
				this.mailProFolderDao.selectByNotMpfName( mpaDto.getCompanyCd(), mpaDto.getMpaNo(), null, true );
			for( MailProFolderDto mpfDto : mpfDtoList ) {
				
				clog.info(
						"■■■■■会社コード：" + mpaDto.getCompanyCd() + "　" + 
						"アプリ：" + mpaDto.getMpaName() + "(" + mpaDto.getMpaNo() + ")　" + "フォルダ：" + mpfDto.getMpfName() + "(" + mpfDto.getMpfNo() + ")■■■■■" );
				
				// 受信データインデックス作成
				recvAllCnt += this.makeRmdIndex( mpaDto, mpfDto );
				
				// 送信データインデックス作成
				sendAllCnt += this.makeSmdIndex( mpaDto, mpfDto );
			}
		}
		
		clog.info("■■■■■インデックス作成処理END■■■■■");
		System.out.println( "受信：" + recvAllCnt + "件" );
		System.out.println("送信：" + sendAllCnt + "件");
		System.out.println("合計：" + (recvAllCnt + sendAllCnt) + "件");
	}
	
	/**
	 * 受信メール検索インデックス作成
	 * @param mpaDto
	 * @param mpfDto
	 * @param allCnt
	 */
	private int makeRmdIndex( final MailProAppDto mpaDto, final MailProFolderDto mpfDto ) throws IOException {
		
		int ret = 0;
		
		// 受信
		String storageRecvName = "";
    	String storageRecvNameIdx = "";
		storageRecvName = HmConst.RECV_MAIL_FOLDER_NAME;
		storageRecvNameIdx = mpfDto.getMpfStorageRecvName() == null ? HmConst.RECV_MAIL_FOLDER_NAME :  mpfDto.getMpfStorageRecvName();
		String targetRecvName = "";
		int idx = 1;
		if( storageRecvName.length() < storageRecvNameIdx.length() ) {
			idx = Integer.parseInt( storageRecvNameIdx.substring( storageRecvName.length() ) );
		}
		while( 1 <= idx ) {
			if( 1 < idx ) {
				targetRecvName = storageRecvName + idx;
			} else {
				targetRecvName = storageRecvName;
			}
			
			// Lucene情報格納ディレクトリルート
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
	    		mpfDto.getMpfNo() + 
	    		File.separator +
	    		targetRecvName +
	    		File.separator +
	    		HmConst.LUCENE_ROOT;
			
			// 旧データをすべて削除
			GrFile.del( luceneRootPath );
			
	    	// データファイルパス
	    	String docPath = 
	    		luceneRootPath +
	    		File.separator +
	    		HmConst.LUCENE_DATA_FOLDER;
		   	// インデックスファイルパス
	    	String indexPath = 
	    		luceneRootPath +
	    		File.separator +
	    		HmConst.LUCENE_INDEX_FOLDER;
	    	
			List<ReceiptMailDataDto> rmdList = 
				this.receiptMailDataDao.selectByStorageFolderNameOnMpf( mpfDto.getCompanyCd(), mpfDto.getMpaNo(), mpfDto.getMpfNo(), targetRecvName );
			ret = rmdList.size();
			
			if( 0 == rmdList.size() ) {
				idx--;
				continue;
			}
			
	    	IndexWriter rmdWriter = this.hmMailLuceneUtil.openIndexWriter( indexPath, 1, false );
	    	if( null != rmdWriter ) {
	    		rmdWriter.setMergeFactor(100);
	    		rmdWriter.setMaxBufferedDocs(100);
	    	}
	    	
	    	try {
	    	
				for( ReceiptMailDataDto rmdDto : rmdList ) {
					
					// メール格納ディレクトリ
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
			    		( GrStr.isBlank( rmdDto.getRmdStorageRecvName() ) == true ? HmConst.RECV_MAIL_FOLDER_NAME : rmdDto.getRmdStorageRecvName() ) + 
			    		File.separator + 
			    		rmdDto.getRmdNo();
					
			    	// ↓09/06/25 ootsubo メール本文をテキストファイルから取得するよう修正
			    	// 本文テキストファイル取得
					String bodyTextFilePath = mailDir + File.separator + rmdDto.getRmdNo() + ".txt";
					String body = "";
					body = "";
					if( true == GrFile.isExistFile( bodyTextFilePath ) ) {
						byte[] b=new byte[1];
						try {
							FileInputStream fis = new FileInputStream(bodyTextFilePath);
							ByteArrayOutputStream bo = new ByteArrayOutputStream();
							while(fis.read(b)>0){
								bo.write(b);
							}
							bo.close();
							fis.close();
							b = bo.toByteArray();
							body = new String( b, 0, b.length, "utf-8" );
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
					
					try {
						
						// メール情報格納xmlファイルからメール情報を取得
						MailInfoDto miDto = 
							(MailInfoDto)GrFile.deserialize( mailDir + File.separator + rmdDto.getRmdNo() + ".xml" );
						
						if( false == GrFile.isExistFile( bodyTextFilePath ) ) {
							body = miDto.getBody();
						}
						
				    	String toInfo = "";
				    	if( null != miDto.getToInfoList() ) {
					    	for( String str : miDto.getToInfoList() ) {
					    		toInfo += str + " ";
					    	}
				    	}
				    	if( null != miDto.getCcInfoList() ) {
					    	for( String str : miDto.getCcInfoList() ) {
					    		toInfo += str + " ";
					    	}
				    	}
				    	
				    	this.hmMailLuceneUtil.makeDocumentFile( 
				    			docPath,
				    			rmdDto.getRmdNo().toString(),
				    			toInfo,
				    			rmdDto.getRmdFromAdd() + " " + rmdDto.getRmdFromName(),
				    			miDto.getSubject(),
				    			body,
				    			miDto.getDate(),
				    			rmdDto.isRmdAppendFlg() == false ? "false" : "true",
		    					rmdDto.getRmdComment()
				    			);
				    	
				    	this.hmMailLuceneUtil.makeIndexFile( 
				    			rmdWriter,
				    			indexPath,
				    			rmdDto.getRmdNo().toString(),
				    			toInfo,
				    			rmdDto.getRmdFromAdd() + " " + rmdDto.getRmdFromName(),
				    			miDto.getSubject(),
				    			body,
				    			miDto.getDate(),
				    			rmdDto.isRmdAppendFlg() == false ? "false" : "true",
		    					rmdDto.getRmdComment()
				    			);
					} catch(Exception e) {
						clog.info("会社コード：" + rmdDto.getCompanyCd() + "　" + "アプリ番号：" + rmdDto.getMpaNo() + "　" + "フォルダ番号：" + rmdDto.getMpfNo() + "　" + "受信番号：" + rmdDto.getRmdNo() );
						clog.info("データファイル：" + mailDir + File.separator + rmdDto.getRmdNo() + ".xml" );
						this.exceptionPrint(e);
					}
				} // 受信
				
				// lucene writer rmd close
				if( null != rmdWriter ) {
			        rmdWriter.expungeDeletes();
					rmdWriter.optimize(); 
					rmdWriter.close();
					rmdWriter = null;
				}
				
	    	} catch( Exception e ) {
	    		
	    	} finally {
				// lucene writer rmd close
				if( null != rmdWriter ) {
			        rmdWriter.expungeDeletes();
					rmdWriter.optimize(); 
					rmdWriter.close();
					rmdWriter = null;
				}
	    	}

	    	idx--;
		}
		
		return ret;
	}
	
	/**
	 * 送信メール検索インデックス作成
	 * @param mpaDto
	 * @param mpfDto
	 * @param allCnt
	 */
	private int makeSmdIndex( final MailProAppDto mpaDto, final MailProFolderDto mpfDto ) throws IOException {
		
		int ret = 0;
		
		// 送信
		String storageSendName = "";
    	String storageSendNameIdx = "";
		storageSendName = HmConst.SEND_MAIL_FOLDER_NAME;
		storageSendNameIdx = mpfDto.getMpfStorageSendName() == null ? HmConst.SEND_MAIL_FOLDER_NAME :  mpfDto.getMpfStorageSendName();
		String targetSendName = "";
		int idx = 1;
		if( storageSendName.length() < storageSendNameIdx.length() ) {
			idx = Integer.parseInt( storageSendNameIdx.substring( storageSendName.length() ) );
		}
		while( 1 <= idx ) {
			if( 1 < idx ) {
				targetSendName = storageSendName + idx;
			} else {
				targetSendName = storageSendName;
			}
			
			// Lucene情報格納ディレクトリルート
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
	    		mpfDto.getMpfNo() + 
	    		File.separator +
	    		targetSendName +
	    		File.separator +
	    		HmConst.LUCENE_ROOT;
			
			// 旧データをすべて削除
			GrFile.del( luceneRootPath );
			
	    	// データファイルパス
	    	String docPath = 
	    		luceneRootPath +
	    		File.separator +
	    		HmConst.LUCENE_DATA_FOLDER;
		   	// インデックスファイルパス
	    	String indexPath = 
	    		luceneRootPath +
	    		File.separator +
	    		HmConst.LUCENE_INDEX_FOLDER;
	    	
			List<SendMailDataDto> smdList = 
				this.sendMailDataDao.selectByStorageFolderNameOnMpf( mpfDto.getCompanyCd(), mpfDto.getMpaNo(), mpfDto.getMpfNo(), targetSendName );
			ret += smdList.size();
			
			if( 0 == smdList.size() ) {
				idx--;
				continue;
			}
			
	    	IndexWriter smdWriter = this.hmMailLuceneUtil.openIndexWriter( indexPath, 1, false );
	    	if( null != smdWriter ) {
	    		smdWriter.setMergeFactor(100);
	    		smdWriter.setMaxBufferedDocs(100);
	    	}
	    	
	    	try {
	    	
				for( SendMailDataDto smdDto : smdList ) {
					
					// メール格納ディレクトリ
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
			    		( GrStr.isBlank( smdDto.getSmdStorageSendName() ) == true ? HmConst.SEND_MAIL_FOLDER_NAME : smdDto.getSmdStorageSendName() ) + 
			    		File.separator + 
			    		smdDto.getSmdNo();
					
			    	// ↓09/06/25 ootsubo メール本文をテキストファイルから取得するよう修正
			    	// 本文テキストファイル取得
					String bodyTextFilePath = mailDir + File.separator + smdDto.getSmdNo() + ".txt";
					String body = "";
					body = "";
					if( true == GrFile.isExistFile( bodyTextFilePath ) ) {
						byte[] b=new byte[1];
						try {
							FileInputStream fis = new FileInputStream(bodyTextFilePath);
							ByteArrayOutputStream bo = new ByteArrayOutputStream();
							while(fis.read(b)>0){
								bo.write(b);
							}
							bo.close();
							fis.close();
							b = bo.toByteArray();
							body = new String( b, 0, b.length, "utf-8" );
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
					
					try {
						
						// メール情報格納xmlファイルからメール情報を取得
						MailInfoDto miDto = 
							(MailInfoDto)GrFile.deserialize( mailDir + File.separator + smdDto.getSmdNo() + ".xml" );
						
						if( false == GrFile.isExistFile( bodyTextFilePath ) ) {
							body = miDto.getBody();
						}
						
				    	String toInfo = "";
				    	if( null != miDto.getToInfoList() ) {
					    	for( String str : miDto.getToInfoList() ) {
					    		toInfo += str + " ";
					    	}
				    	}
				    	if( null != miDto.getCcInfoList() ) {
					    	for( String str : miDto.getCcInfoList() ) {
					    		toInfo += str + " ";
					    	}
				    	}
				    	if( null != miDto.getBccInfoList() ) {
					    	for( String str : miDto.getBccInfoList() ) {
					    		toInfo += str + " ";
					    	}
				    	}
				    	
				    	this.hmMailLuceneUtil.makeDocumentFile( 
				    			docPath,
				    			smdDto.getSmdNo().toString(),
				    			toInfo,
				    			mpaDto.getMpaMailAddress() + " " + mpaDto.getMpaName(),
				    			miDto.getSubject(),
				    			body,
				    			miDto.getDate(),
				    			smdDto.isSmdAppendFlg() == false ? "false" : "true",
			    				smdDto.getSmdComment()
				    			);
				    	
				    	this.hmMailLuceneUtil.makeIndexFile( 
				    			smdWriter,
				    			indexPath,
				    			smdDto.getSmdNo().toString(),
				    			toInfo,
				    			mpaDto.getMpaMailAddress() + " " + mpaDto.getMpaName(),
				    			miDto.getSubject(),
				    			body,
				    			miDto.getDate(),
				    			smdDto.isSmdAppendFlg() == false ? "false" : "true",
		    					smdDto.getSmdComment()
				    			);
					} catch(Exception e) {
						clog.info("会社コード：" + smdDto.getCompanyCd() + "　" + "アプリ番号：" + smdDto.getMpaNo() + "　" + "フォルダ番号：" + smdDto.getMpfNo() + "　" + "送信番号：" + smdDto.getSmdNo() );
						clog.info("データファイル：" + mailDir + File.separator + smdDto.getSmdNo() + ".xml" );
						this.exceptionPrint(e);
					}
				} // 送信
				
				// lucene writer smd close
				if( null != smdWriter ) {
			        smdWriter.expungeDeletes();
					smdWriter.optimize(); 
					smdWriter.close();
					smdWriter = null;
				}
				
	    	} catch( Exception e ) {
	    		
	    	} finally {
				// lucene writer smd close
				if( null != smdWriter ) {
			        smdWriter.expungeDeletes();
					smdWriter.optimize(); 
					smdWriter.close();
					smdWriter = null;
				}
	    	}
	    	
	    	idx--;
		}
		
		return ret;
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
