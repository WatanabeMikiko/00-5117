/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.dao.KeiyakuAnnounceMailAddressDao;
import jp.co.groony.hm.dao.ParamMastDao;
import jp.co.groony.hm.dto.KeiyakuAnnounceMailAddressDto;
import jp.co.groony.hm.dto.ParamMastDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.hm.web.hmmn.HmmnLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.framework.exception.SRuntimeException;

/**
 * アプリ利用会社のスーパークラス
 * @author matuda
 *
 */
public class Hmmn001Logic extends HmmnLogic {
	
	private static Logger log = Logger.getLogger(Hmmn001Logic.class);
	
/*----------------------------------------------*/
/* メンバ変数 */
/*----------------------------------------------*/
	/**
	 * service httpd reloadタスク機能ID
	 */
	public static final String DTASK_RELOAD_FID = "hmmn00100";

	/**
	 * service httpd reloadタスク備考
	 */
	public static final String DTASK_RELOAD_NOTE = "httpd reload";

	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;
	
	/**
	 * 契約情報通知メール送信先TBL DAO
	 */
	public KeiyakuAnnounceMailAddressDao keiyakuAnnounceMailAddressDao;
	
	/**
	 * パラムマスターDAO
	 */
	public ParamMastDao paramMastDao;

/*----------------------------------------------*/
/* メソッド */
/*----------------------------------------------*/
 
	// 11/01/31 ootsubo リライトによる運用を廃止。
//	public void exec(String[] args, String info ) {
//		  
//		  log.info("外部ファイル実行exec");
//		  try {
//			  // プロセスオブジェクトを生成
//			  Process process = Runtime.getRuntime().exec(args);
//			  // 外部コマンドの標準出力を取得するための入力ストリームを取得
//			  InputStream is = process.getInputStream();
//			  BufferedReader br = new BufferedReader(new InputStreamReader(is));
//			  // 標準出力を１行づつ取り出します
//			  String line;
//			  while ((line = br.readLine()) != null) {
//				  log.info(line);
//			   // System.out.println(line);
//			  }
//		  } catch (Exception e) {
//			  log.info(e);
//			  //エラー
//			  throw new SRuntimeException( info );
//		  }
//
//		  log.info("外部ファイル終了exec");
//	}
	
	  
//	  /**
//	   * 外部コマンドを実行します。
//	   * またリタンーン値で、標準出力、エラー出力 、リターンコードを取得します。
//	   * 例：
//	   *     execCommand("notepad.exe");
//	   * 
//	   * @see execCommand(String[] cmds)
//	   *    ※実行するコマンドに引数（パラメータ）がある場合は、
//	   *    以下を使用してください。
//	   * @param cmd 実行するコマンド
//	   * @return コマンド実行結果情報を保持するString配列
//	   *    配列[0] ⇒ 標準出力 
//	   *    配列[1] ⇒ エラー出力 
//	   *    配列[2] ⇒ リターンコード
//	   * @throws IOException 入出力エラーが発生した場合
//	   */
//	  public static String[] execCommand(String cmd) throws IOException,
//	          InterruptedException {
//	      return execCommand(new String[] { cmd });
//	  }
//	  /**
//	   * 外部コマンドを引数（パラメータ）を指定して実行します。
//	   * またリタンーン値で、標準出力、エラー出力 、リターンコードを取得します。
//	   * 例：
//	   *     execCommand(new String[]{"notepad.exe","C:\test.txt"});
//	   * 
//	   * Process.waitFor()を実行していますので、外部コマンドの実行が
//	   * 終了するまでこのメソッドは待機します。
//	   * 
//	   * @see execCommand(String cmd)
//	   *    ※実行するコマンドに引数がない場合は簡易的にこちらを
//	   *      使用してください。
//	   * @param cmds 実行するコマンドと引数を含む配列
//	   * @return コマンド実行結果情報を保持するString配列
//	   *    配列[0] ⇒ 標準出力 
//	   *    配列[1] ⇒ エラー出力 
//	   *    配列[2] ⇒ リターンコード
//	   * @throws IOException 入出力エラーが発生した場合
//	   */
//	// 11/01/31 ootsubo リライトによる運用を廃止。
//	  public static String[] execCommand(String[] cmds) throws IOException,
//	                                                      InterruptedException {
//		  log.info("execCommand実行");
//	  String[] returns = new String[3];
//	  String LINE_SEPA = System.getProperty("line.separator");
//	  Runtime r = Runtime.getRuntime();
//	  Process p = r.exec(cmds);
//	  InputStream in = null;
//	  BufferedReader br = null; 
//	  try {
//	
//	      log.info("execCommand　try");
//	  in = p.getInputStream();
//	  StringBuffer out = new StringBuffer();
//	  br = new BufferedReader(new InputStreamReader(in));
//	  String line;
//	  while ((line = br.readLine()) != null) {
//	      out.append(line + LINE_SEPA);
//	  }
//	  returns[0] = out.toString();
//	  br.close();
//	  in.close();
//	  in = p.getErrorStream();
//	  StringBuffer err = new StringBuffer();
//	  br = new BufferedReader(new InputStreamReader(in));
//	  while ((line = br.readLine()) != null) {
//	      err.append(line + LINE_SEPA);
//	  }
//	  returns[1] = err.toString();
//	  returns[2] = Integer.toString(p.waitFor());
//	  log.info( "標準出力:" + returns[0]);
//	  log.info( "エラー出力:" + returns[1]);
//	  log.info( "リターンコード:" + returns[2]);
//	     
//	  } finally {
//	      if (br != null) {
//	          br.close();
//	      }
//	      if (in != null) {
//	          in.close();
//	      }
//	  }
//	  log.info("execCommand完了");
//	      return returns;
//	  }
	  
	
//	  /**
//	   * service httpd reload バッチリロード未使用
//	   * @param companyCd
//	   * @param haUserId
//	   */
//	  public void httpdReload(final Integer companyCd, final String haUserId ){
//	
//			// 即時起動
//			this.hmDynamicTaskLogic.registNonDelayDTask(
//					DTASK_RELOAD_FID, companyCd,
//					DTASK_RELOAD_NOTE, new ArrayList<String>(), haUserId );
//	  }
		  

	  /**
	   * 契約情報送信先メールアドレス取得
	   * @param page
	   */
	  public List<KeiyakuAnnounceMailAddressDto> selectKeiyakuAnnounceMailAddress( final Integer companyCd ) {
		  
		  // 当該会社のデータを全て削除
		  return this.keiyakuAnnounceMailAddressDao.selectByCompanyCd( companyCd );
		  
	  }
	  
	  /**
	   * 契約情報送信先メールアドレス登録
	   * @param page
	   */
	  public void InsertKeiyakuAnnounceMailAddress( final Hmmn001Page page, final Integer companyCd ) {
		  
		  // 3つの入力項目の内、最低1つは必須入力とする。
		  if( true == GrStr.isBlank( page.keiyakuAnnounceMailTo1 ) 
				  && true == GrStr.isBlank( page.keiyakuAnnounceMailTo2 ) 
				  && true == GrStr.isBlank( page.keiyakuAnnounceMailTo3 ) ) {
			  
			  throw new SRuntimeException("Wapp2011");
		  }
		  
		  // 当該会社のデータを全て削除
		  this.keiyakuAnnounceMailAddressDao.deleteByCompanyCd( companyCd );
		  
		  String[] addressArray = 
			  new String[]{ page.keiyakuAnnounceMailTo1, page.keiyakuAnnounceMailTo2, page.keiyakuAnnounceMailTo3 };
		  
		  Hashtable<String, String> ht = new Hashtable<String, String>();
		  for( String address : addressArray ) {
			  
			  if( true == GrStr.isBlank( address ) ) {
				  continue;
			  }
			  
			  // 重複チェック
			  if( null != ht.get( address ) ) {
				  throw new SRuntimeException("Wapp2012");
			  }
			  ht.put( address, address );
			  
			  KeiyakuAnnounceMailAddressDto kamaDto = new KeiyakuAnnounceMailAddressDto();
			  kamaDto.setCompanyCd( companyCd );
			  kamaDto.setKamaMailAddress( address );
			  kamaDto.setRegUser( page.getTantouEigyouDto().getTaEigyoCd() );
			  kamaDto.setRegDate( GrDate.getSysTimestamp() );
			  kamaDto.setUpdUser( page.getTantouEigyouDto().getTaEigyoCd() );
			  kamaDto.setTimestamp( GrDate.getSysTimestamp() );
			  
			  this.keiyakuAnnounceMailAddressDao.insert( kamaDto );
			  
		  }
	  }
	  
	  /**
	   * 新規契約時送信メール更新
	   */
	  public void doUpdate( ParamMastDto paraDto ) throws Exception{
		
		  if( null == paraDto.getParamValue() ) {
			  paraDto.setParamValue( "" );
		  }
		  
		  ParamMastDto paramMastDto = 
			  this.paramMastDao.selectById( paraDto.getParamCd() );
		  
		  if( null == paramMastDto ) {
			  // 存在しない場合は新規登録
			  this.paramMastDao.insert(paraDto);
		  } else {
			  // 更新
			  this.paramMastDao.update(paraDto);
		  }
	  }

}
