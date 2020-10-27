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
 * ML編集
 * @author shimajiri;2010/06/17
 *
 */
public class Hmma05502Logic extends Hmma055Logic {

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * リスト(文字列取得)
	 * @author shimajiri;2010/06/17
	 */
	public String res;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 販促ユーザリスト取得
	 * @author shimajiri;2010/06/17
	 * @param companyCd
	 * @return
	 */
	public List<HaUserMlChkDto> getHaUserList(Integer companyCd,String mlName,String userMail){
		List<HaUserMlChkDto> list = new ArrayList<HaUserMlChkDto>();
		list = this.haUserMlChkDao.selectHaUserList(companyCd);
		try{
			this.doProc("/usr/lib/mailman/bin/list_members " + mlName.toLowerCase());
		}catch(IOException e){
			e.printStackTrace();
		}
//		String admin = this.haUserMlChkDao.selectAdminUser(companyCd);

		if(this.res != null && !this.res.equals("")){

			// ML内にいるメンバーの洗い出し
			String[] address = this.res.split("\n");
			for(int cnt = 0; cnt<list.size();cnt++){
				for(int adCnt = 0;adCnt < address.length;adCnt++){
					if(list.get(cnt).getHaUserMail().indexOf(address[adCnt]) >= 0){
						// メンバーがいた
						list.get(cnt).setHaUserCheck(true);
						break;
					}
				}
			}

//			if(admin.equals(userMail)){
//				// 管理者削除
//				for(int cnt = 0;cnt < list.size();cnt++){
//					if(list.get(cnt).getHaUserMail().equals(admin)){
//						list.remove(cnt);
//					}
//				}
//			}
		}
		return list;
	}

	/**
	 * MLのメンバー更新
	 * @author shimajiri;2010/06/17
	 * @param mlName
	 * @param haUserList
	 * @param mailUserList
	 * @param mlSummary
	 */
	public boolean updMlMembers(String mlName,List<HaUserMlChkDto> haUserList,List<HaUserMlChkDto> mailUserList){
		try{
			// メンバー削除
			this.delMember(mlName, haUserList, mailUserList);
			// メンバーリスト(文字列形式)作成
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
			String[] ress = this.res.split("\n");
			for(String te :ress){
				if(te.equals("temp.txt")){
					// 作成するML
					this.doProc("/usr/lib/mailman/bin/add_members -r /usr/lib/mailman/bin/temp.txt " + mlName);
					// 一時ファイル消去
					this.doProc("rm -fr /usr/lib/mailman/bin/temp.txt");
					break;
				}
			}
		}catch(IOException e){
			//
			throw new SRuntimeException("Eapp1552");
		}
		// メールアドレスのエラー判断
		if(this.res != null && this.res.indexOf("無効な") != -1){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * メーリングリスト説明
	 * :"チ"が入っているとエラーになるので"チ"の文字コード変換を別にしてやる。
	 * :"チ"以外はnew String("aaa".getBytes(""),"")で行い、
	 * :"チ"はnew String("チ".getBytes(""))で行う
	 * @author shimajiri;2010/06/28
	 * @param mlName
	 * @param mlSummary
	 */
	public void description(String mlName,String mlSummary){
		// 説明
		String ti = "";
		int cnt = 0;
		if(mlSummary != null){
			try{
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

				if(this.res.indexOf("test") >= 0){

					// 文字コードを変更して保存
					this.doProc("nkf --overwrite -e /usr/lib/mailman/bin/test.txt");


					// "チ"があれば実行
					if(mlSummary.indexOf("チ") >= 0){
						// 文字数分繰り返し
						while(mlSummary.length() > cnt ){
							// 初期化
							ti = "";
							int i = 0;
							for(i = cnt;i < mlSummary.length();i++){
								// 文字取得
								String str = new String (mlSummary.substring(i,i+1).getBytes("euc-jp"),"euc-jp");

								if(!str.equals("チ")){
									ti += str;
									cnt = i;
								}else{
									// "チ"の保存
									this.doProc("echo -ne \"" + new String ("チ".getBytes("EUC-JP")) + "\" >> /usr/lib/mailman/bin/test.txt");
									cnt = i;
									break;
								}
							}
							cnt++;
							// ファイルに書き出し
							this.doProc("echo -ne \"" + ti + "\" > /usr/lib/mailman/bin/dummy.txt");
							this.doProc("nkf -e /usr/lib/mailman/bin/dummy.txt >> /usr/lib/mailman/bin/test.txt");
							this.doProc("rm -fr /usr/lib/mailman/bin/dummy.txt");
						}
					}
					this.doProc("echo -e \"'\" >> /usr/lib/mailman/bin/test.txt");


					// 説明付加
					this.doProc("/usr/lib/mailman/bin/config_list -i /usr/lib/mailman/bin/test.txt " + mlName);
					// 一時ファイル削除
					this.doProc("rm -fr /usr/lib/mailman/bin/test.txt");
				}
			} catch (Exception ex) {
				// 更新エラー
				throw new SRuntimeException("Wapp0001");
			}
		}

	}

	/**
	 * リスト削除
	 * @author shimajiri;2010/06/17
	 * @param mlName
	 */
	public void delMl(String mlName){
		String ml = mlName.toLowerCase();
		try{
			this.doProc("/usr/lib/mailman/bin/rmlist -a	 " + ml);
		}catch(IOException e){
			// 更新エラー
			throw new SRuntimeException("Wapp0001");
		}
	}

	/**
	 * メンバー削除
	 * @author shimajiri;2010/06/17
	 * @param mlName
	 * @param newMemList
	 * @param oldMemList
	 */
	public void delMember(String mlName,List<HaUserMlChkDto> newMemList,List<HaUserMlChkDto> oldMemList){
		String member = "";
		// 削除対象メンバーの洗い出し
		for(int cnt = 0; cnt < newMemList.size();cnt++){
			if(
					newMemList.get(cnt).isHaUserCheck() == false &&
					oldMemList.get(cnt).isHaUserCheck() == true &&
					member.indexOf(newMemList.get(cnt).getHaUserMail()) < 0){
				// 削除対象メンバー追加
				member += newMemList.get(cnt).getHaUserMail() + " ";
			}
		}
		// 削除対象者いればコマンド実行
		if(!member.equals("")){
			// コマンド実行(削除)
			try{
				this.doProc("/usr/lib/mailman/bin/remove_members " + mlName + " " +member);

			}catch(IOException e){
				// 更新エラー
				throw new SRuntimeException("Wapp0001");
			}
		}
	}

	/**
	 * 仮想PCのコマンドを実行
	 * @author shimajiri;2010/06/17
	 * @param command
	 * @throws IOException
	 */
	public void doProc(String command) throws IOException {
		// connect & login
		// ホスト名設定
		Connection conn = new Connection(this.hmCommonLogic.getStrParam(null,null, HmConst.HMMA_ML_LIST_HOST ) );
		try{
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
					if( command.matches( "ls.*" ) || command.matches(".*list_members.*")){
						String str = this.streamToString( session.getStdout() );
						if(str == null || str.equals( "" )){

							str = this.streamToString( session.getStderr() );
						}
						this.res = str;
					}
					// エラー判断(メンバー追加時)
					if( command.matches(".*/add_members.*") && session.getStdout().available() > 0){
						this.res = this.streamToString(session.getStdout());
					}
					if( command.indexOf("echo -e") >= 0 && session.getStderr().available() > 0){
						System.out.println(this.streamToString( session.getStderr() ));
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
