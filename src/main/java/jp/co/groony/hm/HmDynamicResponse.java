/**
 *
 */
package jp.co.groony.hm;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrFile;


/**
 * 動的レスポンス処理
 * @author ootsubo
 *
 */
public class HmDynamicResponse {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * HttpServletResponse
	 */
	public HttpServletResponse response;
	/**
	 * HttpServletRequest
	 */
	public HttpServletRequest request;
	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public transient HmProp hmProp;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * ASCIIデータ出力
	 * @throws IOException
	 */
	public void outAsciiData( final String dataPath ) throws IOException {

		this.response.setContentType( "text/html; charset=utf-8" );
		PrintWriter writer = this.response.getWriter();

		try {

			String tmp;
			String code = "";
			tmp = this.request.getParameter( "code" );
		    if( tmp == null || tmp.length() == 0 ) {
		      code = "200";
		    }else{
		      code = tmp;
		    }

		    if( "200".equals( code ) ) {
		    	this.response.setStatus( HttpServletResponse.SC_OK );

		    	String hmDataRootdir = this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY );
		    	String path = "";
		    	if (dataPath.indexOf(hmDataRootdir) == -1) {
    		    	path = hmDataRootdir + File.separator  + dataPath;
		    	} else {
		    		path = dataPath;
		    	}

			    String html = GrFile.getTextFile( path, "utf-8" );

			    writer.println( html );
		    	writer.close();

		    } else {
		    	if( "404".equals( code ) ) {
		    		this.response.sendError( HttpServletResponse.SC_NOT_FOUND, "見つかりません" );
		    	} else if( "500".equals( code ) ) {
		    		this.response.sendError( HttpServletResponse.SC_INTERNAL_SERVER_ERROR );
		    	}
		    }

		} catch( Exception e ) {
			this.response.sendError( HttpServletResponse.SC_INTERNAL_SERVER_ERROR );
		} finally {
			writer.close();
		}
	}

	/**
	 * BINARYデータ出力
	 * @throws IOException
	 */
	public void outBinaryData( final String dataPath ) throws IOException {

		String extension = GrFile.getExtention( dataPath );
		this.response.setContentType( "image/" + extension );

		// ファイルをバイト単位で応答オブジェクトに転送
    	String hmDataRootdir = this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY );
    	String path = "";
		if (dataPath.indexOf(hmDataRootdir) == -1) {
    		path = hmDataRootdir + File.separator  + dataPath;
    	} else {
    		path = dataPath;
    	}

		File fileToDownload = new File( path );
		FileInputStream fileInputStream = new FileInputStream( fileToDownload );
		OutputStream out = this.response.getOutputStream();

		try {

			String tmp;
			String code = "";
			tmp = this.request.getParameter( "code" );
		    if( tmp == null || tmp.length() == 0 ) {
		      code = "200";
		    }else{
		      code = tmp;
		    }

		    if( "200".equals( code ) ) {
		    	this.response.setStatus( HttpServletResponse.SC_OK );

				int i;
				try {
					while( ( i = fileInputStream.read() ) != -1 ) {
						out.write(i);
					}

				} catch( IOException e ) {

					fileInputStream.close();
					out.close();
					throw e;

				} finally {

					// 入出力ストリームを閉じる
					fileInputStream.close();
					out.close();
				}

		    } else {
		    	if( "404".equals( code ) ) {
		    		this.response.sendError( HttpServletResponse.SC_NOT_FOUND, "見つかりません" );
		    	} else if( "500".equals( code ) ) {
		    		this.response.sendError( HttpServletResponse.SC_INTERNAL_SERVER_ERROR );
		    	}
		    }

		} catch( Exception e ) {
			this.response.sendError( HttpServletResponse.SC_INTERNAL_SERVER_ERROR );
		} finally {
			out.close();
		}
	}

	/**
	 * PDFデータ出力
	 * @throws IOException
	 */
	public void outPdfData( final String dataPath ) throws IOException {

		String extension = GrFile.getExtention( dataPath );
		this.response.setContentType( "application/pdf" );

		// ファイルをバイト単位で応答オブジェクトに転送
    	String hmDataRootdir = this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY );
    	String path = "";
		if (dataPath.indexOf(hmDataRootdir) == -1) {
    		path = hmDataRootdir + File.separator  + dataPath;
    	} else {
    		path = dataPath;
    	}

		File fileToDownload = new File( path );
		FileInputStream fileInputStream = new FileInputStream( fileToDownload );
		OutputStream out = this.response.getOutputStream();

		try {

			String tmp;
			String code = "";
			tmp = this.request.getParameter( "code" );
		    if( tmp == null || tmp.length() == 0 ) {
		      code = "200";
		    }else{
		      code = tmp;
		    }

		    if( "200".equals( code ) ) {
		    	this.response.setStatus( HttpServletResponse.SC_OK );

				int i;
				try {
					while( ( i = fileInputStream.read() ) != -1 ) {
						out.write(i);
					}

				} catch( IOException e ) {

					fileInputStream.close();
					out.close();
					throw e;

				} finally {

					// 入出力ストリームを閉じる
					fileInputStream.close();
					out.close();
				}

		    } else {
		    	if( "404".equals( code ) ) {
		    		this.response.sendError( HttpServletResponse.SC_NOT_FOUND, "見つかりません" );
		    	} else if( "500".equals( code ) ) {
		    		this.response.sendError( HttpServletResponse.SC_INTERNAL_SERVER_ERROR );
		    	}
		    }

		} catch( Exception e ) {
			this.response.sendError( HttpServletResponse.SC_INTERNAL_SERVER_ERROR );
		} finally {
			out.close();
		}
	}

	/**
	 * @param hmProp 設定する hmProp
	 */
	public void setHmProp(HmProp hmProp) {
		this.hmProp = hmProp;
	}

	/**
	 * @param request 設定する request
	 */
	public void setRequest(HttpServletRequest request) {
		this.request = request;
	}

	/**
	 * @param response 設定する response
	 */
	public void setResponse(HttpServletResponse response) {
		this.response = response;
	}
}
