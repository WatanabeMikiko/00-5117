/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma055;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.framework.exception.SRuntimeException;

import ch.ethz.ssh2.Connection;
import ch.ethz.ssh2.Session;



/**
 * ML新規作成
 * @author shimajiri;2010/06/06
 *
 */
public class Hmma05501Logic extends Hmma055Logic{

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * リスト(文字列取得)
	 * @author shimajiri;2010/06/11
	 */
	public String res;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 販促ユーザリスト取得
	 * @author shimajiri;2010/06/10
	 * @param companyCd
	 * @return
	 */
	public List<HaUserMlChkDto> getHaUserList(Integer companyCd,String userMail){
		List<HaUserMlChkDto> list = new ArrayList<HaUserMlChkDto>();
//		List<HaUserMlChkDto> list2 = new ArrayList<HaUserMlChkDto>();

		list = this.haUserMlChkDao.selectHaUserList(companyCd);

//		String admin = this.haUserMlChkDao.selectAdminUser(companyCd);
//
//		if(admin.equals(userMail)){
//			for(HaUserMlChkDto dto:list){
//				if(!dto.getHaUserMail().equals(admin)){
//					list2.add(dto);
//				}
//			}
//			return list2;
//		}

		return list;
	}
	/**
	 * MLリスト登録
	 * @author shimajiri;2010/06/09
	 * @param mlName
	 * @param pass
	 * @param mlSummary
	 */
	public boolean newMlList(String mlName,String pass,Integer companyCd){
		try {

//			String adminMail = this.haUserMlChkDao.selectAdminUser(companyCd);

			//リスト登録
			this.doProc("/usr/lib/mailman/bin/newlist " + mlName + " shimajir@lm-dev.power-k.jp " + pass);
//			this.doProc("/usr/lib/mailman/bin/newlist " + mlName + " "+adminMail+" " + pass);
			this.doProc("/usr/lib/mailman/bin/genaliases");

		} catch (IOException ex) {
			// 登録エラー
			throw new SRuntimeException("Wapp0001");
		}
		// ML名のエラー判断
		if(this.res != null && this.res.indexOf("登録済み") != -1){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * メーリングリスト説明
	 * @author shimajiri;2010/06/28
	 * @param mlName
	 * @param mlSummary
	 */
	public void description(String mlName,String mlSummary){
		try{
			// 説明
			String ti = "";
			int cnt = 0;
			if(mlSummary != null){
				for(int i = 0;i < mlSummary.length();i++){
					String str = mlSummary.substring(i,i+1);

					if(str.equals("チ")){
						cnt = i;
						break;
					}else{
						ti += str;
					}
				}
				String description = "# -*- coding: euc-jp -*- \nmax_message_size = '20000'\ndescription = '" + new String (ti.getBytes("euc-jp"),"euc-jp");

				// エスケープシーケンス有効にして保存
				this.doProc("echo -ne \"" + description + "\" > /usr/lib/mailman/bin/test.txt");
				this.doProc("ls /usr/lib/mailman/bin/");

				if(this.res.indexOf("test") > 0){
					// 文字コードを変更して保存
					this.doProc("nkf --overwrite -e /usr/lib/mailman/bin/test.txt ");

					// "チ"があれば実行
					if(mlSummary.indexOf("チ") >= 0){
						// 文字数分繰り返し
						while(mlSummary.length() > cnt ){
							// 初期化
							ti = "";
							for(int i = cnt;i < mlSummary.length();i++){
								// 文字取得
								String str = new String (mlSummary.substring(i,i+1).getBytes("euc-jp"),"euc-jp");

								if(!str.equals("チ")){
									ti += str;
									cnt = i;
								}else{
									cnt = i;
									// "チ"の保存
									this.doProc("echo -ne \"" + new String ("チ".getBytes("EUC-JP")) + "\" >> /usr/lib/mailman/bin/test.txt");
									break;
								}
							}
							cnt++;
							// ファイルに書き出し
							this.doProc("echo -ne \"" + ti + "\" > /usr/lib/mailman/bin/dummy.txt");

							this.doProc("nkf -e /usr/lib/mailman/bin/dummy.txt >> /usr/lib/mailman/bin/test.txt ");
							this.doProc("rm -fr /usr/lib/mailman/bin/dummy.txt");
						}
					}
					this.doProc("echo -e \"'\" >> /usr/lib/mailman/bin/test.txt");


					// 説明付加
					this.doProc("/usr/lib/mailman/bin/config_list -i /usr/lib/mailman/bin/test.txt " + mlName);
					// 一時ファイル削除
					this.doProc("rm -fr /usr/lib/mailman/bin/test.txt");
				}
			}

		} catch (IOException ex) {
			// 登録エラー
			throw new SRuntimeException("Wapp0001");
		}
	}

	/**
	 * MLにメンバー追加
	 * @author shimajiri;2010/06/10
	 * @param mlName
	 * @param haUserList
	 */
	public boolean addMlMembers(String mlName,List<HaUserMlChkDto> haUserList){
		try{
			String mem = "shimajiri@lm-dev.power-k.jp\n";
			int menCnt = 0;
			for(HaUserMlChkDto chkDto:haUserList){
				if(chkDto.isHaUserCheck()){
					mem += chkDto.getHaUserMail()+"\n" ;
					menCnt++;
				}
			}
			// 追加メンバーがいなければエラー
			if(menCnt == 0 ){
				throw new SRuntimeException("Eapp1553");
			}
			// 一時ファイル作成
			this.doProc("echo -e \"" + mem + "\" > /usr/lib/mailman/bin/temp.txt");
			// ファイル一覧取得
			this.doProc("ls /usr/lib/mailman/bin/");
			//
			if(res.indexOf("temp.txt") > 0){
				// 作成するML
				this.doProc("/usr/lib/mailman/bin/add_members -r /usr/lib/mailman/bin/temp.txt " + mlName);
				// 一時ファイル消去
				this.doProc("rm -fr /usr/lib/mailman/bin/temp.txt");
			}
		}catch(IOException e){
			//
			throw new SRuntimeException("Eapp1552");
		}
		// メールアドレスのエラー判断
		if(this.res != null && this.res.indexOf("無効な") > -1){
			return false;
		}else{
			return true;
		}
	}
	/**
	 * 仮想PCのコマンドを実行
	 * @author shimajiri;2010/06/09
	 * @throws IOException
	 */
	public void doProc(String command) throws IOException {
		// connect & login
		// ホスト名設定
		Connection conn = new Connection(this.hmCommonLogic.getStrParam(null,null, HmConst.HMMA_ML_LIST_HOST ) );
		try{
			//
			// ホストに接続
			conn.connect();
			// ユーザ名とパスワードで接続確認
			boolean result = conn.authenticateWithPassword(this.hmCommonLogic.getStrParam(null,null, HmConst.HMMA_ML_LIST_USER ) , this.hmCommonLogic.getStrParam(null,null, HmConst.HMMA_ML_LIST_PASSWORD ) );

			if (result) {
				// exec "ls -l"
				Session session = null;
				if(session == null){

					session = conn.openSession();
					// コマンド実行
					session.execCommand( command );
					// コマンド内で戻り値ある時
					if( command.matches( "ls.*" ) ){
						String str = this.streamToString( session.getStdout() );
						if(str == null || str.equals( "" )){

							str = this.streamToString( session.getStderr() );
						}
						this.res = str;
					}
					// エラー判断(新規ML登録時)
					if( command.matches(".*/newlist.*") && session.getStderr().available() > 0 ){
						this.res = this.streamToString(session.getStderr());
					}
					// エラー判断(メンバー追加時)
					if( command.matches(".*/add_members.*") && session.getStdout().available() > 0){
						this.res = this.streamToString(session.getStdout());
					}

					session.close()	;
				}
			}
		}catch(IOException e){
			e.printStackTrace();

		}finally{

			conn.close();
		}
	}


}

