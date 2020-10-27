package jp.co.groony.hm.batch.dynamic.hmma.hmma004;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.MailMagazineDao;
import jp.co.groony.hm.dao.MgReaderByformDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MgReaderByformDto;
import jp.co.groony.util.GrDate;

import org.apache.log4j.Logger;



/**
 * メルマガ購読顧客セットアップタスク
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author T.Anzawa
*/
public class Hmma00491DTask extends HmDTask{

	//子クラス用のロガー
    private static Logger clog = Logger.getLogger(Hmma00491DTask.class);

	/**
	 * メールマガジンDAO(S2コンポーネント)
	 */
	private MailMagazineDao mailMagazineDao;
	/**
	 * 顧客DAO(S2コンポーネント)
	 */
	private KokyakuDao kokyakuDao;
	/**
	 * メルマガ購読顧客DAO(S2コンポーネント)
	 */
	private MgReaderByformDao mgReaderByformDao;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 * @param companyCd　：　会社コード
	 */
	public Hmma00491DTask(String name) {

		//スレッド名称を設定
		super(name);
	}


	/**
	 * メルマガ購読顧客セットアップタスク処理
	 * ※本タスクはトランザクションにはしていません。1行コミットです。
	 * @return
	 * 　本タスクではtrue（正常終了）のみ
	 * @throws
	 * 　本タスクでは例外はすべて内部でキャッチします。（漏れがなければ・・）
	 *
	 */
	public boolean executeTask() throws Exception{

		clog.info("[executeTask]メルマガ購読顧客セットアップタスクを開始します。---------------------------------------------");

		//初期化
		boolean cancelFlg = false;
		boolean inserrFlg = false;		//登録処理でエラーありフラグ
		boolean exceptionFlg = false;
		int insCnt = 0;	//登録数

		Integer mgNo = this.getDtParamInteger(1);	//パラメータ（メルマガ番号）の取得
		Integer companyCd = this.getDtParamInteger(2);	//パラメータ（会社コード）の取得
		try{
			//処理対象のメルマガ情報の取得
			MailMagazineDto mgDto = this.mailMagazineDao.selectById(companyCd, mgNo);
			if(null == mgDto || mgDto.isMgDelflg()){
				clog.warn("[executeTask]メルマガ情報が存在しない、または削除フラグが立っているため処理をキャンセルします。[メルマガ番号=" + mgNo + "]");
				cancelFlg = true;
				return true;
			}
			clog.info("[executeTask]処理対象メルマガ：[" + mgDto.getMgName() + "(メルマガ番号=" + mgDto.getMgNo() + ")]");

			//メルマガ購読者セットアップステータスのチェック
			if(!HmConst.MG_SETUP_STATUS_INIT.equals(mgDto.getMgRdSetupSts())){
				clog.warn("[executeTask]メルマガ購読者セットアップステータスが初期状態でないため処理をキャンセルします。");
				cancelFlg = true;
				return true;
			}else{
				//メルマガ購読者セットアップステータスを[処理中]に更新
				this.mailMagazineDao.updateMgRdSetupSts(companyCd, mgNo, HmConst.MG_SETUP_STATUS_IN, HmConst.BATCH_SYSTEM_USERID);
			}

			//メルマガ購読登録していない顧客リストを取得
			List<KokyakuDto> koDtoList = this.kokyakuDao.selKokyakuMgNotReader(mgDto.getCompanyCd(), mgDto.getMgNo(), mgDto.getMgTargetTadd());
	        for(KokyakuDto koDto : (List<KokyakuDto>) koDtoList){
				//メルマガ購読顧客TBLに登録
	        	try{
		        	MgReaderByformDto mgrDto = new MgReaderByformDto();
		        	mgrDto.setMgNo(mgNo);
		        	mgrDto.setKokyakuCd(koDto.getKokyakuCd());
		        	mgrDto.setCompanyCd(koDto.getCompanyCd());
		        	mgrDto.setSysInfo(HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp(),
		        			HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp());
		        	this.mgReaderByformDao.insert(mgrDto);
		        	insCnt++;
	        	}catch(Exception e){
	    			this.exceptionPrint(e);
	    			clog.error("[executeTask]メルマガ購読顧客TBLの登録でエラー[顧客番号=" + koDto.getKokyakuCd() + "]");
	    			inserrFlg = true;
	    			continue;	//スキップして処理継続
	        	}
	        }
		}catch(Exception e){
			this.exceptionPrint(e);
			clog.error("[executeTask]予期しない例外発生");
			exceptionFlg = true;
		}finally{
			clog.info("[executeTask]" + insCnt + "件登録しました。");

			if(exceptionFlg){
				//メルマガ購読者セットアップステータスを[エラーあり]に更新
				this.mailMagazineDao.updateMgRdSetupSts(companyCd, mgNo, HmConst.MG_SETUP_STATUS_ERR, HmConst.BATCH_SYSTEM_USERID);
				clog.error("[executeTask]メルマガ購読顧客セットアップタスクを終了します。（予期しない例外）--------------------------");
			}else if(cancelFlg){
				//メルマガ購読者セットアップステータスを[完了]に更新
				this.mailMagazineDao.updateMgRdSetupSts(companyCd, mgNo, HmConst.MG_SETUP_STATUS_END, HmConst.BATCH_SYSTEM_USERID);
				clog.warn("[executeTask]メルマガ購読顧客セットアップタスクを終了します。（キャンセル）-------------------------------");
			}else if(inserrFlg){
				//メルマガ購読者セットアップステータスを[エラーあり]に更新
				this.mailMagazineDao.updateMgRdSetupSts(companyCd, mgNo, HmConst.MG_SETUP_STATUS_ERR, HmConst.BATCH_SYSTEM_USERID);
				clog.warn("[executeTask]メルマガ購読顧客セットアップタスクを終了します。（登録エラーあり）---------------------------");
			}else{
				//メルマガ購読者セットアップステータスを[完了]に更新
				this.mailMagazineDao.updateMgRdSetupSts(companyCd, mgNo, HmConst.MG_SETUP_STATUS_END, HmConst.BATCH_SYSTEM_USERID);
				clog.info("[executeTask]メルマガ購読顧客セットアップタスクを終了します。（正常）-------------------------------------");
			}
		}

		return true;
	}


	public void setKokyakuDao(KokyakuDao kokyakuDao) {
		this.kokyakuDao = kokyakuDao;
	}


	public void setMailMagazineDao(MailMagazineDao mailMagazineDao) {
		this.mailMagazineDao = mailMagazineDao;
	}


	public void setMgReaderByformDao(MgReaderByformDao mgReaderByformDao) {
		this.mgReaderByformDao = mgReaderByformDao;
	}

}