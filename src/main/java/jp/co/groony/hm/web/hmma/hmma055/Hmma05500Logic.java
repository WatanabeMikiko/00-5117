/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma055;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;



/**
 * ML
 * @author shimajiri;2010/06/06
 *
 */
public class Hmma05500Logic extends Hmma055Logic{
	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 *
	 * @author shimajiri;2010/06/06
	 */
	public String res;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * MLリスト取得
	 * @author shimajiri;2010/06/05
	 * @param companyCd
	 * @return
	 */
	public List<MlAccountDto> getMlList(final Integer companyCd,String haUserMail){
		List<MlAccountDto> list = new ArrayList<MlAccountDto>();
		List<MlAccountDto> list2 = new ArrayList<MlAccountDto>();
		this.doProc("/usr/lib/mailman/bin/list_lists");
		String[] res = null;
		String admin = this.haUserMlChkDao.selectAdminUser(companyCd);
		try{
			res = this.res.split("\n");
			for(int cnt = 0;cnt < res.length;cnt++){

				if(cnt != 0){

					if(!res[cnt].split(" - ")[0].replace(" ", "").matches("Mailman")){

						MlAccountDto dto = new MlAccountDto();
						dto.setMlName(res[cnt].split(" - ")[0].replace(" ", ""));
						dto.setMlSummary(res[cnt].split(" - ")[1].replace(" ", ""));
						list.add(dto);
					}
				}
			}

			if(!admin.equals(haUserMail)){
				for(MlAccountDto dto:list){
					String mlName = dto.getMlName();
					this.doProc("/usr/lib/mailman/bin/list_members " + mlName.toLowerCase() );
					if(this.res != null){
						String[] ress = this.res.split("\n");
						for(int cnt = 0;cnt < ress.length;cnt++){

							if(ress[cnt].equals(haUserMail)){
								list2.add(dto);
								break;
							}
						}
					}
				}
			}

		}catch(Exception e){
			//
			throw new SRuntimeException("");
		}

		if(!admin.equals(haUserMail)){
			return list2;
		}else{
			return list;
		}
	}

	/**
	 *
	 * @author shimajiri;2010/06/06
	 * @throws IOException
	 */
	public void doProc(String command){
		// 10/09/21 ootsubo ↓try・catchしてConnectionを破棄しないと、接続が生きてしまう。
//		connect & login
//		// ホスト名設定
//		Connection conn = new Connection(this.hmCommonLogic.getStrParam(null,null, HmConst.HMMA_ML_LIST_HOST ));
//		try{
//
//			// ホストに接続
//			conn.connect(null,1000,1000);
//			conn.connect();
//			// ユーザ名とパスワードで接続確認
//			boolean result = conn.authenticateWithPassword(this.hmCommonLogic.getStrParam(null,null, HmConst.HMMA_ML_LIST_USER ) , this.hmCommonLogic.getStrParam(null,null, HmConst.HMMA_ML_LIST_PASSWORD ) );
//
//			if (result) {
//				// exec "ls -l"
//				Session session = conn.openSession();
//				session.execCommand(command);
//	//			session.execCommand("cat /var/lib/mailman/archives/private/pk/2010-May.txt");
//				String str = streamToString( session.getStdout() );
//				this.res = str;
//				session.close();
//			}
//		}catch(IOException e){
//			e.printStackTrace();
//
//		}finally{
//
//			conn.close();
//		}
	}

}

