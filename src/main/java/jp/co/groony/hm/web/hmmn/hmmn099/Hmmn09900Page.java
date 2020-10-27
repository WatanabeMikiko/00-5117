/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn099;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.DtaskCtrlInfoDao;
import jp.co.groony.hm.dao.DynamicTaskDao;
import jp.co.groony.hm.dao.MailLuceneDataCtrlInfoDao;
import jp.co.groony.hm.dto.DtaskCtrlInfoDto;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailLuceneDataCtrlInfoDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.hm.web.hmmn.HmmnPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * ダイナミックタスクモニタ
 *
 * ※バッチと同じサーバにおきたい。→いや、置いちゃ駄目だろ。
 *
 * @author T.Anzawa
 *
 */
public class Hmmn09900Page extends HmmnPage {

/*----------------------------------------------*/
/* DTASKに関する項目							*/
/*----------------------------------------------*/
	/**
	 * プロセス状態
	 */
	@PageScope
	public String pactSts;

	/**
	 * エラーファイルの有無
	 */
	@PageScope
	public boolean errFileFlg;

	/**
	 * ２重起動制御ファイルの有無
	 */
	@PageScope
	public boolean wbootFileFlg;

	/**
	 * 現在時刻
	 */
	@PageScope
	public String nowTime;

	/**
	 * タスク監視間隔
	 */
	@PageScope
	public Integer tskInterval;

	/**
	 * バッチスケジューラの停止フラグ
	 */
	public boolean stopFlg;

	/**
	 *
	 */
	public int dTaskIndex;

	/**
	 * バッチ制御情報一覧
	 */
	@PageScope
	public List<DynamicTaskDto> dTaskItems;

	/**
	 * 削除選択チェックボックス
	 */
	public boolean delFlg;

	/**
	 * バッチ制御情報項目
	 */
	@PageScope
	public Integer dtaskId;

	/**
	 * バッチ制御情報項目
	 */
	@PageScope
	public String functionId;

	/**
	 * バッチ制御情報項目
	 */
	@PageScope
	public Integer companyCd;

	/**
	 * バッチ制御情報項目
	 */
	@PageScope
	public String dtNote;

	/**
	 * バッチ制御情報項目
	 */
	@PageScope
	public String dtControlCd;

	/**
	 * バッチ制御情報項目
	 */
	@PageScope
	public String dtControlCdName;

	/**
	 * バッチ制御情報項目
	 */
	@PageScope
	public String dtStatus;

	/**
	 * バッチ制御情報項目
	 */
	@PageScope
	public String dtStatusName;

	/**
	 * バッチ制御情報項目
	 */
	@PageScope
	public String dtSpecifiedTime;

	/**
	 * 更新ユーザ
	 */
	@PageScope
	public String updUser;

	/**
	 * 更新日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm:ss")
	public Timestamp timestamp;

//	APIテスト用コード　ここから-----------------------------------
	/**
	 * APIテスト用
	 */
	public Integer tDtaskCId;
	public String tFunctionId;
	public Integer tCompanyCd;
	public String tDxNote;
	public String tSpecifiedTime;
	public HmDynamicTaskLogic hmDynamicTaskLogic;
//	APIテスト用コード　ここまで-----------------------------------

	/**
	 *　ドロップダウンリスト
	 */
	@PageScope
	public List<FormListDto> dtControlCdItems;

	/**
	 *　ドロップダウンリスト
	 */
	@PageScope
	public List<FormListDto> dtStatusItems;

	/**
	 * 共通DAO ※ツールなのでとりあえずDAO使ってます・・。
	 */
	public DynamicTaskDao dynamicTaskDao;

	/**
	 * 共通DAO ※ツールなのでとりあえずDAO使ってます・・。
	 */
	public DtaskCtrlInfoDao dtaskCtrlInfoDao;

	/**
	 *　ドロップダウンリスト（抽出条件制御コード）
	 */
	@PageScope
	public List<FormListDto> filterControlCdItems;
	/**
	 * 抽出条件会社CD
	 */
	@PageScope
	public Integer filterCompanyCd;
	/**
	 * 抽出条件制御コード
	 */
	@PageScope
	public String filterControlCd;
	/**
	 *　ドロップダウンリスト（抽出条件ステータス）
	 */
	@PageScope
	public List<FormListDto> filterStatusItems;
	/**
	 * 抽出条件ステータス
	 */
	@PageScope
	public String filterStatus;
/*----------------------------------------------*/
/* ジョイントメールLucene処理に関する示項目		*/
/*----------------------------------------------*/
	/**
	 * ジョイントメールLuceneデータ処理コントローラ情報TBL DAO
	 */
	public MailLuceneDataCtrlInfoDao mailLuceneDataCtrlInfoDao;

	/**
	 * タスク監視間隔
	 */
	@PageScope
	public Integer tskIntervalMailLucene;

	/**
	 * バッチスケジューラの停止フラグ
	 */
	public boolean stopFlgMailLucene;

	/**
	 * プロセス状態
	 */
	@PageScope
	public String mailLuceneTaskSts;

	/**
	 * ２重起動制御ファイルの有無
	 */
	@PageScope
	public boolean wbootFileFlgMailLucene;

/*----------------------------------------------*/
/* スタティックタスクデーモンに関する示項目		*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 自ホスト情報（debug用）						*/
/*----------------------------------------------*/
	/**
	 * ホスト名
	 */
	public String hostName;

	/**
	 * IP
	 */
	public String hostAddress;



	/**
	 * @return
	 */
	public Class initialize() {

		// メールLuceneインデックス更新タスク制御情報の設定
		MailLuceneDataCtrlInfoDto mldciDto = mailLuceneDataCtrlInfoDao.selectById(1);
		this.tskIntervalMailLucene = mldciDto.getTskInterval();
		this.stopFlgMailLucene = mldciDto.isStopFlg();

		//バッチスケジューラ制御情報の設定
		DtaskCtrlInfoDto dtciDto = this.dtaskCtrlInfoDao.selectById(1);
		this.tskInterval = dtciDto.getTskInterval();
		this.stopFlg = dtciDto.isStopFlg();

		//制御コードリストの設定
		this.dtControlCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_DT_CTRL_CD);
		//ステータスリストの設定
		this.dtStatusItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_DT_STS);

		//抽出条件ステータスリストの設定
		this.filterControlCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_DT_CTRL_CD);
		//抽出条件ステータスリストの設定
		this.filterStatusItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_DT_STS);

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class prerender() throws IOException {

		//現在時刻の取得
		this.nowTime = GrDate.getSysDateTimeStr("yyyy/MM/dd HH:mm:ss");

		/************************** ダイナミックタスク **************************/
		//プロセス状態の取得
		if(this.hmDynamicTaskLogic.isDtcActive()){
			this.pactSts = "アクティブ";
		}else{
			this.pactSts = "非アクティブ";
		}

		//ダイナミックタスク情報一覧の取得
		this.dTaskItems = this.dynamicTaskDao.selectWeekTaskList(filterCompanyCd, filterControlCd, filterStatus);

		//ダイナミックタスクコントローラのエラーファイル確認
		String errFilePath = this.hmProp.rPropStr("dtask.controler.errfile.path");
		if(GrFile.isExistFile(errFilePath)){
			this.errFileFlg = true;
		}else{
			this.errFileFlg = false;
		}

		//ダイナミックタスクコントローラの２重起動制御ファイル確認
		String wbootFilePath = this.hmProp.rPropStr("dtask.controler.wbootfile.path");
		if(GrFile.isExistFile(wbootFilePath)){
			this.wbootFileFlg = true;
		}else{
			this.wbootFileFlg = false;
		}




		/********************** Luceneインデックス更新タスク **********************/
		//プロセス状態の取得
		MailLuceneDataCtrlInfoDto mldciDto = mailLuceneDataCtrlInfoDao.selectById(1);
		if(mldciDto.isProcessActive()){
			this.mailLuceneTaskSts = "アクティブ";
		}else{
			this.mailLuceneTaskSts = "非アクティブ";
		}

		//Luceneインデックス更新タスクの２重起動制御ファイル確認
		String wbootFilePathMailLucene = this.hmProp.rPropStr("stask.maillucene.wbootfile.path");
		if(GrFile.isExistFile(wbootFilePathMailLucene)){
			this.wbootFileFlgMailLucene = true;
		}else{
			this.wbootFileFlgMailLucene = false;
		}


		// 10/09/29 ootsubo debug用 アプリサーバのIP・ホスト名を画面に表示。
		try {
			InetAddress local = InetAddress.getLocalHost();
			this.hostName = local.getHostName();
			this.hostAddress = local.getHostAddress();
		} catch( UnknownHostException e ) {
			e.printStackTrace();
		}

		return null;
	}

	/**
	 * バッチ制御情報の更新トランザクション
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	public Class doOnceUpdate()
	throws SRuntimeException, IOException {

		//画面指定情報の取得
		DynamicTaskDto pageDtDto = this.dTaskItems.get(this.dTaskIndex);

		//現在データ取得
		DynamicTaskDto dtDto = this.dynamicTaskDao.selectById(pageDtDto.getDtaskId());

		//画面入力情報の設定
		dtDto.setDtControlCd(pageDtDto.getDtControlCd());			//バッチ制御コード
		dtDto.setDtStatus(pageDtDto.getDtStatus());					//タスクステータス
		dtDto.setDtSpecifiedTime(pageDtDto.getDtSpecifiedTime());	//日時指定起動の指定時間
		dtDto.setSysInfo(dtDto.getRegUser(), dtDto.getRegDate(), "hmtlUser", dtDto.getTimestamp());

		//登録
		this.dynamicTaskDao.update(dtDto);

		return null;
	}

	/**
	 * バッチ制御情報の削除トランザクション
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	public Class doOnceDelete()
	throws SRuntimeException, IOException {

		//画面指定情報の取得
		DynamicTaskDto pageDtDto = this.dTaskItems.get(this.dTaskIndex);

		//削除
		this.dynamicTaskDao.delete(pageDtDto);

		return null;
	}

	/**
	 * バッチ情報選択削除
	 * @return
	 */
	public Class doOnceSelectDelete() {

		if( null == this.dTaskItems || 0 == this.dTaskItems.size() ) {
			return null;
		}

		for( DynamicTaskDto dtaskDto : dTaskItems ) {

			if( true == dtaskDto.isDelFlg() ) {

				this.dynamicTaskDao.delete( dtaskDto );
			}
		}

		return null;
	}

	/**
	 * バッチスケジューラ制御情報の更新トランザクション
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	public Class doOnceUpdateBsc()
	throws SRuntimeException, IOException {

		DtaskCtrlInfoDto dtciDto = this.dtaskCtrlInfoDao.selectById(1);
		dtciDto.setTskInterval(this.tskInterval);
		dtciDto.setStopFlg(this.stopFlg);
		dtciDto.setUpdDate(GrDate.getSysTimestamp());

		this.dtaskCtrlInfoDao.update(dtciDto);

		return null;
	}

	/**
	 * メール検索インデックス更新タスク制御情報の更新トランザクション
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	public Class doUpdateMailLucene()
	throws SRuntimeException, IOException {

		MailLuceneDataCtrlInfoDto mldciDto = this.mailLuceneDataCtrlInfoDao.selectById(1);
		mldciDto.setTskInterval(this.tskIntervalMailLucene);
		mldciDto.setStopFlg(this.stopFlgMailLucene);
		mldciDto.setUpdDate(GrDate.getSysTimestamp());

		this.mailLuceneDataCtrlInfoDao.update(mldciDto);

		return null;
	}

	/**
	 * エラーファイル削除
	 * @throws IOException
	 */
	public Class doOnceDelErrFile() throws IOException {

		String errFilePath = this.hmProp.rPropStr("dtask.controler.errfile.path");
		GrFile.del(errFilePath);

		return null;
	}

	/**
	 * ２重起動制御ファイル削除(タスクコントローラ)
	 * @throws IOException
	 */
	public Class doOnceDelWBootFile() throws IOException {

		String wbootFilePath = this.hmProp.rPropStr("dtask.controler.wbootfile.path");
		GrFile.del(wbootFilePath);

		return null;
	}

	/**
	 * ２重起動制御ファイル削除(メール検索インデックス更新タスク)
	 * @throws IOException
	 */
	public Class doDelWBootFileMailLucene() throws IOException {

		String wbootFilePath = this.hmProp.rPropStr("stask.maillucene.wbootfile.path");
		GrFile.del(wbootFilePath);

		return null;
	}

	/**
	 * ダイナミックプロパティ
	 * @throws IOException
	 */
	public String getLogWindowHref() throws IOException {

		String ftpurl = this.hmProp.rPropStr("hm.ftpsv.url");
		if(null == ftpurl){
			//ローカル環境用
			return "";
		}else{
			return ftpurl + "var/www/default/webapps-4/hmlog/hm_dtask.log";
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getBcrowStyleClass() {

		String ret;

		DynamicTaskDto pageDtDto = this.dTaskItems.get(this.dTaskIndex);
		if(HmConst.TK_STS_NONDELAY_BOOT.equals(pageDtDto.getDtStatus()) || HmConst.TK_STS_TIMER_BOOT.equals(pageDtDto.getDtStatus())){
			ret = "boot";
		}else if(HmConst.TK_STS_END.equals(pageDtDto.getDtStatus()) || HmConst.TK_STS_STOPEND.equals(pageDtDto.getDtStatus()) || HmConst.TK_STS_ERREND.equals(pageDtDto.getDtStatus())){
			ret = "end";
		}else{
			ret = "init";
//			ret = (this.dTaskIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
		}

		return ret;
	}


//APIテスト用コード　ここから-----------------------------------
	/**
	 *
	 */
	public Class doOnceRegistNonDelay() {

		ArrayList<String> pList = new ArrayList<String>();
		pList.add("p1");
		pList.add("p2");
		pList.add("p3");
		pList.add("p4");
		pList.add("p5");
		pList.add("p6");
		pList.add("p7");
		pList.add("p8");
		pList.add("p9");
		pList.add("p10");

		Integer dtaskId = null;
		if(!GrStr.isBlank(this.tFunctionId) && null != this.tCompanyCd){
			dtaskId = this.hmDynamicTaskLogic.txRegistNonDelayDTask(this.tFunctionId, this.tCompanyCd, this.tDxNote, pList, "hmtluser");
		}
		return null;
	}

	/**
	 *
	 */
	public Class doOnceRegistTimerBoot() {

		ArrayList<String> pList = new ArrayList<String>();
		pList.add("p1");
		pList.add("p2");
		pList.add("p3");

		Integer dtaskId = null;
		if(!GrStr.isBlank(this.tFunctionId) && null != this.tCompanyCd && !GrStr.isBlank(this.tSpecifiedTime)){
			dtaskId = this.hmDynamicTaskLogic.txRegistTimerBootDTask(this.tFunctionId, this.tCompanyCd, this.tSpecifiedTime, this.tDxNote, pList, "hmtluser");
		}

		return null;
	}

	/**
	 *
	 */
	public Class doOnceChangeTimerBoot() {

		if(null != this.tDtaskCId){
			this.hmDynamicTaskLogic.txChangeSpecifiedTime(this.tDtaskCId, this.tSpecifiedTime, "hmtluser");
		}

		return null;
	}

	/**
	 *
	 */
	public Class doOnceCancelTimerBoot() {

		if(null != this.tDtaskCId){
			this.hmDynamicTaskLogic.txCancelDTask(this.tDtaskCId);
		}

		return null;
	}

	/**
	 *
	 */
	public Class doOnceTaskStop() {

		if(null != this.tDtaskCId){
			this.hmDynamicTaskLogic.txStopDTask(this.tDtaskCId, "hmtluser");
		}

		return null;
	}


//APIテスト用コード　ここまで-----------------------------------

	/**
	 * 抽出
	 */
	public Class doFilter() {
		return null;
	}
}
