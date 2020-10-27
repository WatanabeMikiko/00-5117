package jp.co.groony.hm.batch.statical.hmma.hmma030;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.TenpoGroupDto;

import org.apache.log4j.Logger;




/**
 * POSポータルコメント登録バッチ3（毎時動作）
 * @author shirokawa
 */
public abstract class Hmma03012STask extends HmSTask {
	
	private static Logger clog = Logger.getLogger(Hmma03012STask.class);
	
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
		clog.info("■■■■■POSポータルコメントバッチ3処理START■■■■■");
		
		//全ての店舗グループを取得する
		List<TenpoGroupDto> tgList = this.tenpoGroupDao.selectAll();
		//店舗グループ毎にコメントを設定する
		for(TenpoGroupDto tgDto : tgList){
			//目標1(3)
			try{
				this.posPortalCommentLogic.resettingComment(tgDto.getCompanyCd(),tgDto.getTenpoGroupNo(),PosPortalCommentLogic.COMMENT_GROUP_OBJECTIVES1,HmConst.BATCH_SYSTEM_USERID);
			}catch(Exception e){
				this.exceptionPrint(e);
			}
			//同期(7)
			try{
				this.posPortalCommentLogic.resettingComment(tgDto.getCompanyCd(),tgDto.getTenpoGroupNo(),PosPortalCommentLogic.COMMENT_GROUP_SYNC,HmConst.BATCH_SYSTEM_USERID);
			}catch(Exception e){
				this.exceptionPrint(e);
			}
		}
		
		clog.info("■■■■■POSポータルコメントバッチ3処理END■■■■■");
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
