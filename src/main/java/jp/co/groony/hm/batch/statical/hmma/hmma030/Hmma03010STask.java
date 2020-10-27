package jp.co.groony.hm.batch.statical.hmma.hmma030;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.TenpoGroupDto;

import org.apache.log4j.Logger;


/**
 * POSポータルコメント登録バッチ1（日次動作）
 * @author shirokawa
 */
public abstract class Hmma03010STask extends HmSTask {
	
	private static Logger clog = Logger.getLogger(Hmma03010STask.class);
	
	/**
	 * 店舗グループDAO
	 */
	public TenpoGroupDao tenpoGroupDao;
	/**
	 * POSポータルコメントロジック
	 */
	public PosPortalCommentLogic posPortalCommentLogic;
	
	/**
	 * バッチ処理の実行
	 * @throws Exception
	 */
	public void executeTask() {
		
		clog.info("[executeTask]タスクのメイン処理を開始します。 ");
		
		try {
			this.resettingComment();
		} catch (Exception e) {
			this.exceptionPrint(e);
		}
		
		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
	}
	
	/**
	 * ダミーメソッド
	 * DBのトランザクションをautocommitにさせるため
	 *
	 */
	public void dummyProc(){
		
	}
	
	/**
	 * 更新処理
	 *
	 */
	public void resettingComment() throws IOException {
		clog.info("■■■■■POSポータルコメントバッチ1処理START■■■■■");
		
//		Long s = new Date().getTime();
		
		//全ての店舗グループを取得する
		List<TenpoGroupDto> tgList = this.tenpoGroupDao.selectAll();
		//店舗グループ毎にコメントを設定する
		for(TenpoGroupDto tgDto : tgList){
			//売上(1)
			try{
				this.posPortalCommentLogic.resettingComment(tgDto.getCompanyCd(),tgDto.getTenpoGroupNo(),PosPortalCommentLogic.COMMENT_GROUP_SALES,HmConst.BATCH_SYSTEM_USERID);
			}catch(Exception e){
				this.exceptionPrint(e);
			}
		}
		
//		Long e = new Date().getTime();
//		clog.fatal(new SimpleDateFormat("HH:mm:ss").format(new Time(e - s - 32400000L)));
		
		clog.info("■■■■■POSポータルコメントバッチ1処理END■■■■■");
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
