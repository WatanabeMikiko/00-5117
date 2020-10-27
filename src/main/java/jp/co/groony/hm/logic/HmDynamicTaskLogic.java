/**
 * 
 */
package jp.co.groony.hm.logic;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.DtaskCtrlInfoDao;
import jp.co.groony.hm.dao.DynamicTaskDao;
import jp.co.groony.hm.dto.DtaskCtrlInfoDto;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * ダイナミックタスク制御用共通ロジック（API）
 * ※ダイナミックタスクを制御する場合は必ずこのAPIを使用すること
 * 
 * @author T.Anzawa
 *
 */
public class HmDynamicTaskLogic {

	/**
	 * ダイナミックタスク情報 共通DAO
	 */
	public DynamicTaskDao dynamicTaskDao;

	/**
	 * ダイナミックタスクコントローラ 共通DAO
	 */
	public DtaskCtrlInfoDao dtaskCtrlInfoDao;
	
	/**
	 * ダイナミックタスクコントラーラのプロセスがActiveか
	 */
	public boolean isDtcActive(){
		
		//プロセス死活チェック
		DtaskCtrlInfoDto dtcDto = this.dtaskCtrlInfoDao.selectById(1);
		return dtcDto.isProcessActive();
	}
	
	/**
	 * ダイナミックタスク情報取得
	 * @param
	 * 	Integer dTaskId : ダイナミックタスクID
	 * @throws 
	 * 	SRuntimeException(Eapp0003)
	 */
	public DynamicTaskDto selectById(final Integer dTaskId) {

		//引数チェック
		if(null == dTaskId) {
    		throw new SRuntimeException("Eapp0003");
		}
		
		return this.dynamicTaskDao.selectById(dTaskId);
	}


	/**
	 * ダイナミックタスク（即時起動）の登録 【非トランザクション版】
	 * 
	 * @param	
	 * 	String functionId(I/)		: 機能ID（必須）※dTaskApp.diconに指定したタスクのコンポーネント名を指定する。
	 * 	Integer companyCd(I/)		: 会社コード（必須）
	 * 	String dtNote(I/)			: タスク備考（任意）
	 * 	List<String> dtParamList(I/): タスクパラメータリスト（任意）　※10個まで。パラメータ無しの場合はNULL指定。
	 *	final String HUserId(I/)	: ログインユーザID（必須）
	 * @return 
	 * 	ダイナミックタスクID
	 * @throws 
	 * 	SRuntimeException(Eapp0003)
	 * 	SRuntimeException(Eapp0028)
	 */
	public Integer registNonDelayDTask(final String functionId, final Integer companyCd, final String dtNote, final List<String> dtParamList, final String HUserId) {

		//引数チェック
		if(GrStr.isBlank(functionId) || null==companyCd || GrStr.isBlank(HUserId)) {
    		throw new SRuntimeException("Eapp0003");
		}
		
		//プロセス死活チェック
		if(!this.isDtcActive()){
			throw new SRuntimeException("Eapp0028");
		}
		
		//２重起動制御が必要であれば、ここで「会社コード＋機能ID」でチェックするか・・。

		//データ設定
		DynamicTaskDto dtDto = new DynamicTaskDto();
		dtDto.setFunctionId(functionId);
		dtDto.setCompanyCd(companyCd);
		dtDto.setDtControlCd(HmConst.TK_CTRCD_NONDELAY);
		dtDto.setDtStatus(HmConst.TK_STS_INIT);
		if(!GrStr.isBlank(dtNote)) dtDto.setDtNote(dtNote);
		if(null != dtParamList){
			for(int i=0; i<dtParamList.size(); i++){
				if(i==0) dtDto.setDtParam1(dtParamList.get(0));
				if(i==1) dtDto.setDtParam2(dtParamList.get(1));
				if(i==2) dtDto.setDtParam3(dtParamList.get(2));
				if(i==3) dtDto.setDtParam4(dtParamList.get(3));
				if(i==4) dtDto.setDtParam5(dtParamList.get(4));
				if(i==5) dtDto.setDtParam6(dtParamList.get(5));
				if(i==6) dtDto.setDtParam7(dtParamList.get(6));
				if(i==7) dtDto.setDtParam8(dtParamList.get(7));
				if(i==8) dtDto.setDtParam9(dtParamList.get(8));
				if(i==9) dtDto.setDtParam10(dtParamList.get(9));
			}
		}
		dtDto.setSysInfo(HUserId, GrDate.getSysTimestamp(), HUserId, GrDate.getSysTimestamp());
		
		//ダイナミックタスクを登録
		this.dynamicTaskDao.insert(dtDto);

		//ダイナミックタスクIDを返却
		return this.dynamicTaskDao.getCurrvalDTaskIdSeq();
		
	}

	/**
	 * ダイナミックタスク（即時起動）の登録 【トランザクション版】
	 */ 
	public Integer txRegistNonDelayDTask(final String functionId, final Integer companyCd, final String dtNote, final List<String> dtParamList, final String HUserId) {
		
		return this.registNonDelayDTask(functionId, companyCd, dtNote, dtParamList, HUserId); 
	}
	
	/**
	 * ダイナミックタスク（日時指定起動）の登録 【非トランザクション版】
	 * 
	 * ※指定日時が現在日時より以前であれば、即時起動処理となります。
	 * 
	 * @param	
	 * 	String functionId(I/)		: 機能ID（必須）
	 * 	Integer companyCd(I/)		: 会社コード（必須）
	 * 	String dtSpecifiedTime(I/)	: 指定日時（必須）　※yyyy/MM/dd HH:mm
	 * 	String dtNote(I/)			: タスク備考（任意）
	 * 	List<String> dtParamList(I/): タスクパラメータリスト（任意）　※10個まで。パラメータ無しの場合はNULL指定。
	 *	final String HUserId(I/)	: ログインユーザID（必須）
	 * @return 
	 * 	ダイナミックタスクID
	 * @throws 
	 * 	SRuntimeException(Eapp0003)
	 * 	SRuntimeException(Eapp0028)
	 */
	public Integer registTimerBootDTask(final String functionId, final Integer companyCd, final String dtSpecifiedTime, final String dtNote, final List<String> dtParamList, final String HUserId) {

		Integer retDTaskId = null;
		
		//引数チェック
		if(GrStr.isBlank(functionId) || null==companyCd || GrStr.isBlank(dtSpecifiedTime) || GrStr.isBlank(HUserId)) {
    		throw new SRuntimeException("Eapp0003");
		}

		//プロセス死活チェック
		if(!this.isDtcActive()){
			throw new SRuntimeException("Eapp0028");
		}
		
		//２重起動制御が必要であれば、ここで「会社コード＋機能ID」でチェックするか・・。

		
		if(0 <= GrDate.getSysDateTimeStr("yyyy/MM/dd HH:mm").compareTo(dtSpecifiedTime)){
			//指定日時が現在日時より以前であれば、即時起動処理とする。
			retDTaskId = this.registNonDelayDTask(functionId, companyCd, dtNote, dtParamList, HUserId);
			
		}else{
		
			//データ設定
			DynamicTaskDto dtDto = new DynamicTaskDto();
			dtDto.setFunctionId(functionId);
			dtDto.setCompanyCd(companyCd);
			dtDto.setDtControlCd(HmConst.TK_CTRCD_TIMER_ONCE);
			dtDto.setDtStatus(HmConst.TK_STS_INIT);
			dtDto.setDtSpecifiedTime(dtSpecifiedTime);
			if(!GrStr.isBlank(dtNote)) dtDto.setDtNote(dtNote);
			if(null != dtParamList){
				for(int i=0; i<dtParamList.size(); i++){
					if(i==0) dtDto.setDtParam1(dtParamList.get(0));
					if(i==1) dtDto.setDtParam2(dtParamList.get(1));
					if(i==2) dtDto.setDtParam3(dtParamList.get(2));
					if(i==3) dtDto.setDtParam4(dtParamList.get(3));
					if(i==4) dtDto.setDtParam5(dtParamList.get(4));
					if(i==5) dtDto.setDtParam6(dtParamList.get(5));
					if(i==6) dtDto.setDtParam7(dtParamList.get(6));
					if(i==7) dtDto.setDtParam8(dtParamList.get(7));
					if(i==8) dtDto.setDtParam9(dtParamList.get(8));
					if(i==9) dtDto.setDtParam10(dtParamList.get(9));
				}
			}
			dtDto.setSysInfo(HUserId, GrDate.getSysTimestamp(), HUserId, GrDate.getSysTimestamp());
			
			//ダイナミックタスクを登録
			this.dynamicTaskDao.insert(dtDto);
	
			//ダイナミックタスクIDを取得
			retDTaskId = this.dynamicTaskDao.getCurrvalDTaskIdSeq();
		}
		
		return retDTaskId;
	}

	/**
	 * ダイナミックタスク（日時指定起動）の登録 【トランザクション版】
	 */
	public Integer txRegistTimerBootDTask(final String functionId, final Integer companyCd, final String dtSpecifiedTime, final String dtNote, final List<String> dtParamList, final String HUserId) {

		return this.registTimerBootDTask(functionId, companyCd, dtSpecifiedTime, dtNote, dtParamList, HUserId);
	}
	
	/**
	 * 指定日時の変更 【非トランザクション版】
	 * 
	 * タスクが初期状態でなければ変更できません。
	 * 
	 * @param	
	 * 	String dTaskId(I/)			: ダイナミックタスクID（必須）
	 * 	String dtSpecifiedTime(I/)	: 指定日時（必須）　※yyyy/MM/dd HH:mm
	 *	final String HUserId(I/)	: ログインユーザID（必須）
	 * @return
	 * 	更新件数
	 * @throws 
	 * 	SRuntimeException(Eapp0001)
	 * 	SRuntimeException(Eapp0003)
	 * 	SRuntimeException(Eapp0004)
	 * 	SRuntimeException(Wapp0001)
	 * 	SRuntimeException(Iapp0003)
	 * 	SRuntimeException(Eapp0028)
	 */
	public int changeSpecifiedTime(final Integer dTaskId, final String dtSpecifiedTime, final String HUserId) {

		int cnt = 0;
		
		//引数チェック
		if(null==dTaskId || GrStr.isBlank(dtSpecifiedTime) || GrStr.isBlank(HUserId)) {
    		throw new SRuntimeException("Eapp0003");
		}

		//プロセス死活チェック
		if(!this.isDtcActive()){
			throw new SRuntimeException("Eapp0028");
		}
		
		//ダイナミックタスク情報取得
		DynamicTaskDto dtDto = this.dynamicTaskDao.selectById(dTaskId);
		if(null == dtDto){
			final Object[] args = { "ダイナミックタスク情報" };
			throw new SRuntimeException("Eapp0004",args);
		}
		
		if(!HmConst.TK_CTRCD_TIMER_ONCE.equals(dtDto.getDtControlCd())){
			//タスク制御コードが「日時指定起動」でなければ例外スロー
			throw new SRuntimeException("Eapp0001");
		}

		//指定日時の変更が可能かチェックする
		if(HmConst.TK_STS_INIT.equals(dtDto.getDtStatus())){
			//ステータス='初期状態'の場合に可能
			dtDto.setDtSpecifiedTime(dtSpecifiedTime);
			dtDto.setSysInfo(dtDto.getRegUser(), dtDto.getRegDate(), HUserId, dtDto.getTimestamp());
			try{
				cnt = this.dynamicTaskDao.update(dtDto);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}else{
    		throw new SRuntimeException("Iapp0003");
		}
		
		return cnt;
	}

	/**
	 * 指定日時の変更 【トランザクション版】
	 */
	public int txChangeSpecifiedTime(final Integer dTaskId, final String dtSpecifiedTime, final String HUserId) {
	
		return this.changeSpecifiedTime(dTaskId, dtSpecifiedTime, HUserId);
	}

	
	/**
	 * ダイナミックタスクのキャンセル 【非トランザクション版】
	 * 
 	 * タスクが初期状態でなければキャンセルできません。
	 * 
	 * @param	
	 * 	String dTaskId(I/)			: ダイナミックタスクID（必須）
	 * @return
	 * 	キャンセル件数
	 * @throws 
	 * 	SRuntimeException(Eapp0001)
	 * 	SRuntimeException(Eapp0003)
	 * 	SRuntimeException(Eapp0004)
	 * 	SRuntimeException(Wapp0001)
	 * 	SRuntimeException(Iapp0004)
	 */
	public int cancelDTask(final Integer dTaskId) {

		int cnt = 0;
		
		//引数チェック
		if(null==dTaskId) {
    		throw new SRuntimeException("Eapp0003");
		}
		
		//ダイナミックタスク情報取得
		final DynamicTaskDto dtDto = this.dynamicTaskDao.selectById(dTaskId);
		if(null == dtDto){
			final Object[] args = { "ダイナミックタスク情報" };
			throw new SRuntimeException("Eapp0004",args);
		}

		//ダイナミックタスクのキャンセルが可能かチェックする
		if(HmConst.TK_STS_INIT.equals(dtDto.getDtStatus())){
			//ステータス='初期状態'の場合に可能
			try{
				cnt = this.dynamicTaskDao.delete(dtDto);
			}catch (NotSingleRowUpdatedRuntimeException e){
	    		//排他警告
				throw new SRuntimeException("Wapp0001");
	    	}
		}else{
    		throw new SRuntimeException("Iapp0004");
		}
		
		return cnt;
	}

	/**
	 * ダイナミックタスクのキャンセル 【トランザクション版】
	 */
	public int txCancelDTask(final Integer dTaskId) {
		
		return this.cancelDTask(dTaskId);
	}
	
	/**
	 * タスクの停止指示 【非トランザクション版】
	 * 
 	 * タスクが初期状態でなければ停止指示はできません。
	 * タスクの強制終了ではない。⇒タスク停止のタイミングはタスク側の実装によります。
	 * 
	 * @param
	 * 	String dTaskId(I/)			: ダイナミックタスクID（必須）
	 *	final String HUserId(I/)	: ログインユーザID（必須）
	 * @return
	 * 	停止したタスク件数
	 * @throws
	 * 	SRuntimeException(Eapp0003)
	 * 	SRuntimeException(Eapp0004)
	 * 	SRuntimeException(Wapp0001)
	 * 	SRuntimeException(Iapp0005)
	 * 	SRuntimeException(Eapp0028)
	 */
	public int stopDTask(final Integer dTaskId, final String HUserId){
		
		int cnt = 0;
		
		//引数チェック
		if(null == dTaskId || GrStr.isBlank(HUserId)) throw new SRuntimeException("Eapp0003");

		//プロセス死活チェック
		if(!this.isDtcActive()){
			throw new SRuntimeException("Eapp0028");
		}
		
		//ダイナミックタスク情報取得
		DynamicTaskDto dtDto = this.dynamicTaskDao.selectById(dTaskId);
		if(null == dtDto){
			final Object[] args = { "ダイナミックタスク情報" };
			throw new SRuntimeException("Eapp0004",args);
		}

		//タスクの停止指示が可能かチェックする
		if(!HmConst.TK_STS_INIT.equals(dtDto.getDtStatus())){
			//ステータス='初期状態'でなければ可能
			dtDto.setDtControlCd(HmConst.TK_CTRCD_STOP);	//制御コード
			dtDto.setSysInfo(dtDto.getRegUser(), dtDto.getRegDate(), HUserId, dtDto.getTimestamp());
			try{
				cnt = this.dynamicTaskDao.update(dtDto);;
			}catch (NotSingleRowUpdatedRuntimeException e){
	    		//排他警告
				throw new SRuntimeException("Wapp0001");
	    	}
		}else{
    		throw new SRuntimeException("Iapp0005");
		}
		
		return cnt;
	}

	/**
	 * タスクの停止指示 【トランザクション版】
	 */
	public int txStopDTask(final Integer dTaskId, final String HUserId){
	
		return this.stopDTask(dTaskId, HUserId);
	}
}
