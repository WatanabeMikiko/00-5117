/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma008;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrFile;

import org.apache.log4j.Logger;

import ch.ethz.ssh2.Connection;
import ch.ethz.ssh2.Session;


/**
 * DM用紙の設定（表面用）レイアウト画面ロジッククラス
 * @author ikemoto
 *
 */
public class Hmma00808Logic extends Hmma008Logic {

	//子クラス用のロガー
    @SuppressWarnings("unused")
	private static Logger clog = Logger.getLogger(Hmma00808Logic.class);

	/**
	 * テンポラリ配信リストの件数取得
	 *
	 * @param sessionId
	 * @return
	 */
    public int selCntTmpIndividualBySessionId(String sessionId) {

		return this.letterTmpIndividualDao.selectCountBySessionId(sessionId);
    }

	/**
	 * テンポラリ配信リストの件数取得
	 * 画面で「担当者＋代表者(様)※2部印刷」が選択された場合
	 * 1件の顧客につき担当者用、代表者用の2レコード返す
	 *
	 * @param sessionId
	 * @return
	 */
    public int selCntTmpIndividualBySessionIdBy2(String sessionId) {

		return this.letterTmpIndividualDao.selectCountBySessionIdBy2(sessionId);
    }

	/**
	 * アップロード画像の物理パスを返す
	 */
	public String getUpLoadImgDeskPath(String imageTmpFolder, String upfn) throws IOException {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.DM_IMAGE_FOLDER_NAME + File.separator +
			imageTmpFolder;

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		return dir + File.separator + upfn;
	}

	/**
	 *
	 * @author shimajiri;2010/06/06
	 * @throws IOException
	 */
	public void doProc(String command) throws IOException {
//		connect & login
		// ホスト名設定
		Connection conn = new Connection(this.hmProp.rPropStr( HmConst.HMMA_IMAGEMAGICK_HOST ), Integer.valueOf( this.hmProp.rPropStr( HmConst.HMMA_IMAGEMAGICK_PORT )));
		// ホストに接続
		conn.connect();
		// ユーザ名とパスワードで接続確認
		boolean result = conn.authenticateWithPassword(this.hmProp.rPropStr( HmConst.HMMA_IMAGEMAGICK_USER ) , this.hmProp.rPropStr( HmConst.HMMA_IMAGEMAGICK_PASS ) );

		if (result) {
			// exec "ls -l"
			Session session = conn.openSession();
			session.execCommand(command);
			//session.execCommand("cat /var/lib/mailman/archives/private/pk/2010-May.txt");
			//String str = streamToString( session.getStdout() );
			//clog.error("■■■ImageMagick" + str);
			//this.res = str;
			session.close();
		}
		conn.close();
	}

	/**
	 * InputStreamをStringに変換
	 * @author shimajiri;2010/06/09
	 * @param in
	 * @return
	 * @throws IOException
	 */
	// read InputStream and return output as String
	public String streamToString(InputStream in) throws IOException {

		byte[] buf = new byte[BUFFER_SIZE];

		ByteArrayOutputStream out = new ByteArrayOutputStream();

		int len;

		while ((len = in.read(buf, 0, BUFFER_SIZE))>0){
			out.write(buf, 0, len);
		}

		return out.toString( "euc-jp" );
	}

}
