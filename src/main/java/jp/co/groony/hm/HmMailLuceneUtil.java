/**
 * 
 */
package jp.co.groony.hm;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;

import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.apache.lucene.document.Document;
import org.apache.lucene.document.Field;
import org.apache.lucene.document.Field.Index;
import org.apache.lucene.index.IndexReader;
import org.apache.lucene.index.IndexWriter;
import org.apache.lucene.index.IndexWriter.MaxFieldLength;
import org.apache.lucene.index.Term;
import org.apache.lucene.store.LockObtainFailedException;


/**
 * メールデータに対するLucene処理util
 * @author ootsubo
 *
 */
public class HmMailLuceneUtil {    
	
	/**
	 * Logger
	 */
	private static Logger logger = Logger.getLogger(HmMailLuceneUtil.class);
	
	/**
	 * データファイル作成
	 * @param docPath
	 * @param mpaDto
	 * @param rmdDto
	 * @param miDto
	 * @throws IOException
	 */
	public void makeDocumentFile( 
			final String docPath, final String fileName, final String toInfo, final String fromInfo,
			final String subject, final String body, final String date, final String append,
			final String comment ) 
	throws IOException {
		
	    // 書き込みストリームバッファ
        BufferedWriter bw = null;
//        // 書き込みストリームのクローズ
//        if(bw != null){
//            bw.flush();
//            bw.close();
//        }
        
		try {
	        // 書き込みストリームの生成
			GrFile.makeDirectory( docPath );
			Writer fw = new OutputStreamWriter( new FileOutputStream( docPath + File.separator + fileName + ".txt" ), "UTF-8" );
	        bw = new BufferedWriter( fw );
	        
	        // 宛先
	        String to = GrStr.isBlank( toInfo ) == true ? "" : toInfo.replace( " ", "　" );
	        bw.write( to );
	        bw.newLine();
	        bw.newLine();
	        // 差出人
	        String from = GrStr.isBlank( fromInfo ) == true ? "" : fromInfo.replace( " ", "　" );
	        bw.write( from );
	        bw.newLine();
	        bw.newLine();
	        // 件名
	        String sub = GrStr.isBlank( subject ) == true ? "" : subject.replace( " ", "　" ).replace( "\r\n", "" ).replace( "\n", "" );
	        bw.write( sub );
	        bw.newLine();
	        bw.newLine();
	        // 本文
	        String bod = GrStr.isBlank( body ) == true ? "" : body.replace( " ", "　" );
	        bw.write( bod );
	        bw.newLine();
	        bw.newLine();
	        // 10/08/06 ootsubo 日時と添付ファイル有無についての検索は直接SQLクエリで検索する。
	        // keyが多い場合、インデックス作成処理のパフォーマンスが下がる可能性がある為。
	        // 日時
//	        bw.write( date );
//	        bw.newLine();
//	        bw.newLine();
//	        // 添付有無
//	        bw.write( append );
//	        bw.newLine();
//	        bw.newLine();
	        // コメント
	        String com = GrStr.isBlank( comment ) == true ? "" : comment.replace( " ", "　" ).replace( "\r\n", "" ).replace( "\n", "" );
	        bw.write( com );
	        bw.newLine();
	        bw.newLine();
		} catch( Exception e ) {
			
		} finally {
		    // 書き込みストリームのクローズ
		    if(bw != null){
		        bw.flush();
		        bw.close();
		    }
		}
	}
	
	/**
	 * インデックスファイル作成
	 * （writerを外から渡す）
	 * @param indexPath
	 * @param mpaDto
	 * @param rmdDto
	 * @param miDto
	 * @throws IOException
	 */
	public void makeIndexFile( final IndexWriter writer, final String indexPath, final String fileName, 
			final String toInfo, final String fromInfo,
			final String subject, final String body, final String date, final String append, final String comment )
	throws IOException {
		
	    if( null == writer ) {
	    	logger.info( "インデックス作成失敗----indexPath：" + indexPath + " ファイル名：" + fileName );
	    	return;
	    }
	    
	    try {
	        // ドキュメント設定
	        Document doc = new Document();
	        doc.add( new Field( "filepath", indexPath + "\\" + fileName + ".txt", Field.Store.YES, Index.NOT_ANALYZED ) );
	        doc.add( new Field( "filename", fileName, Field.Store.YES, Index.NOT_ANALYZED ) );
	        
	        // 宛先
	        String to = GrStr.isBlank( toInfo ) == true ? "" : toInfo.replace( " ", "　" );
	        to = to.replace( "\"", "" );
	        doc.add( new Field( "to", to, Field.Store.YES, Index.ANALYZED ) );
	        // 差出人
	        String from = GrStr.isBlank( fromInfo ) == true ? "" : fromInfo.replace( " ", "　" );
	        from = from.replace( "\"", "" );
	        doc.add( new Field( "from", from, Field.Store.YES, Index.ANALYZED ) );
	        // 件名
	        String sub = GrStr.isBlank( subject ) == true ? "" : subject.replace( " ", "　" ).replace( "\r\n", "" ).replace( "\n", "" );
	        sub = sub.replace( "\"", "" );
	        doc.add( new Field( "subject", sub, Field.Store.YES, Index.ANALYZED ) );
	        // 本文
	        if( false == GrStr.isBlank( body ) ) {
		        String[] lines = body.split("\r\n");
		        for( int i=0; i<lines.length; i++ ) {
		        	String bod = GrStr.isBlank( lines[i] ) == true ? "" : lines[i].replace( " ", "　" );
		        	bod = bod.replace( "\"", "" );
		        	doc.add( new Field( "body", bod, Field.Store.YES, Index.ANALYZED ) );
		        }
	        }
	        // 10/08/06 ootsubo 日時と添付ファイル有無についての検索は直接SQLクエリで検索する。
	        // keyが多い場合、インデックス作成処理のパフォーマンスが下がる可能性がある為。
//	        // 日時
//	        doc.add( new Field( "date", date, Field.Store.YES, Index.ANALYZED ) );
//	        // 添付有無
//	        doc.add( new Field( "append", append, Field.Store.YES, Index.ANALYZED ) );
	        // コメント
	        String com = GrStr.isBlank( comment ) == true ? "" : comment.replace( " ", "　" ).replace( "\r\n", "" ).replace( "\n", "" );
	        com = com.replace( "\"", "" );
	        doc.add( new Field( "comment", com, Field.Store.YES, Index.ANALYZED ) );
	        
	        writer.addDocument(doc);
	    } catch( Exception e ) {
	    	logger.info( "インデックス作成失敗----indexPath：" + indexPath + " ファイル名：" + fileName );
	    } finally {
	    }
	}
	
	/**
	 * IndexWriter Open
	 * @param indexPath
	 * @param cnt
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public IndexWriter openIndexWriter( final String indexPath, int cnt, final boolean updateFlg ) 
	throws IOException {
		
		IndexWriter writer = null;
		
		try {
			writer = new IndexWriter( indexPath, new HmMailLuceneAnalyzer( 1, 3 ), updateFlg, MaxFieldLength.UNLIMITED );
	    } catch( FileNotFoundException e ) {
	    	writer = this.openIndexWriter( indexPath, cnt+1, true );
	    } catch( LockObtainFailedException ee ) {
	    	if( cnt > 10 ) {
	    		logger.error( "インデックスファイルロックの為、WriterOpen失敗----indexPath：" + indexPath );
	    		
	    		// 09/09/15 ootsubo 無理やり割り込んで、自分でlockファイルを削除すると、
	    		// それまでの全てのindexが失われてしまう。
//	    		GrFile.del( indexPath + File.separator + "write.lock" );
//	    		writer = this.openIndexWriter( indexPath, cnt+1, true );
				return writer;
			}
			try {
				Thread.sleep(500);
			} catch( InterruptedException eee ) {
	    		
	    	}
			writer = this.openIndexWriter( indexPath, cnt+1, false );
	    }

	    return writer;
	}
	
	
	/**
	 * インデックス削除
	 * @param docPath
	 * @param indexPath
	 * @param fileName ※拡張子込みで受け取る
	 * @throws Exception
	 */
	public void deleteLuceneFile( final String docPath, final String indexPath, final String fileName ) throws Exception {
		
		IndexReader reader;
		try {
			reader = IndexReader.open( indexPath );
		} catch ( FileNotFoundException e ) {
			return;
		}
		
	    // インデックス削除
	    Term term = new Term( "filename", GrFile.getNoExtencionFileName( fileName ) );
	    reader.deleteDocuments( term );
	    reader.close();
	    
	    IndexWriter writer;
	    try {
	    	writer = new IndexWriter( indexPath, new HmMailLuceneAnalyzer(), false, MaxFieldLength.UNLIMITED );
	    } catch( FileNotFoundException e ) {
	    	return;
	    }
		writer.expungeDeletes();
		writer.optimize(); 
		writer.close();
		
		// データファイル削除
		File file = new File( docPath + File.separator + fileName );
		file.delete();
	}
	
	/**
	 * インデックス削除
	 * (IndexWriterによるoptimizeは当メソッド内で行わない。)
	 * @param docPath
	 * @param indexPath
	 * @param fileName ※拡張子込みで受け取る
	 * @throws Exception
	 */
	public void deleteLuceneFileNoOptimize( final String docPath, final String indexPath, final String fileName ) throws Exception {
		
		IndexReader reader;
		try {
			reader = IndexReader.open( indexPath );
		} catch ( FileNotFoundException e ) {
			return;
		}
		
	    // インデックス削除
	    Term term = new Term( "filename", GrFile.getNoExtencionFileName( fileName ) );
	    reader.deleteDocuments( term );
	    reader.close();
	    
		// データファイル削除
		File file = new File( docPath + File.separator + fileName );
		file.delete();
	}
}