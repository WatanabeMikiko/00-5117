package jp.co.groony.hm.batch.dynamic.hmma.hmma013;

import java.math.BigDecimal;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.EnqCrossTotalDao;
import jp.co.groony.hm.dao.EnqSimpleTotalDao;
import jp.co.groony.hm.dao.EnqueteDao;
import jp.co.groony.hm.dao.GenerationDao;
import jp.co.groony.hm.dao.ReplyAnswerDao;
import jp.co.groony.hm.dto.EnqCrossTotalDto;
import jp.co.groony.hm.dto.EnqOneqAnsitemDto;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.EnqSimpleTotalDto;
import jp.co.groony.hm.dto.EnqueteDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GenerationDto;
import jp.co.groony.hm.logic.EnqueteLogic;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.util.GrDate;

import org.apache.log4j.Logger;


/**
 * アンケート集計タスク
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author T.Anzawa
*/
public class Hmma01391DTask extends HmDTask{

	//子クラス用のロガー
    private static Logger clog = Logger.getLogger(Hmma01391DTask.class);

    //アンケート番号（パラメータ）
    private Integer pEnqNo;

    //会社コード（パラメータ）
    private Integer pCompanyCd;

    //アンケート情報（タスク開始時の情報）
    private EnqueteDto enqDto;

    //キャンセル有無
	private boolean cancelFlg;

    //送信エラー有無
	private boolean sendErrFlg;

	//予期しない例外有無
	private boolean exceptionFlg;

	/**
	 * システム共通ロジック(S2コンポーネント)
	 */
	private HmCommonLogic hmCommonLogic;
	/**
	 * アンケート共通ロジック(S2コンポーネント)
	 */
	private EnqueteLogic enqueteLogic;
	/**
	 * アンケートTBL DAO(S2コンポーネント)
	 */
	private EnqueteDao enqueteDao;
	/**
	 * アンケート返答内容TBL DAO(S2コンポーネント)
	 */
	private ReplyAnswerDao replyAnswerDao;
	/**
	 * 単純集計TBL DAO(S2コンポーネント)
	 */
	private EnqSimpleTotalDao enqSimpleTotalDao;
	/**
	 * クロス集計TBL DAO(S2コンポーネント)
	 */
	private EnqCrossTotalDao enqCrossTotalDao;

	/**
	 * 年代マスタTBL DAO
	 */
	private GenerationDao generationDao;
	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 */
	public Hmma01391DTask(String name) {

		//スレッド名称を設定
		super(name);
	}

	/**
	 * アンケート集計タスク処理
	 * @return
	 * 　本タスクではtrue（正常終了）のみ
	 * @throws
	 * 　本タスクでは例外はすべて内部でキャッチします。（漏れがなければ・・）
	 *
	 */
	public boolean executeTask() throws Exception{

		clog.info("[executeTask]アンケート集計タスクを開始します。---------------------------------------------");

		//初期化
		this.cancelFlg = false;
		this.sendErrFlg = false;
		this.exceptionFlg = false;

		try{
			if(this.initProc()){	//タスク初期処理

				//集計処理
				this.totalingEnquete();

			}else{
				this.cancelFlg = true;
			}

		}catch(Exception e){
			this.exceptionPrint(e);
			clog.error("[executeTask]予期しない例外発生[アンケート番号=" + this.pEnqNo + "]");
			this.exceptionFlg = true;

		}finally{
			try{
				//タスク終了処理
				this.endProc();
			}catch(Exception e){
				this.exceptionPrint(e);
				clog.error("[executeTask]タスク終了処理で例外発生[アンケート番号=" + this.pEnqNo + "]");
				this.exceptionFlg = true;
			}

			if(this.exceptionFlg){
				clog.error("[executeTask]アンケート集計タスクを終了します。（予期しない例外）--------------------------");
			}else if(this.cancelFlg){
				clog.warn("[executeTask]アンケート集計タスクを終了します。（キャンセル）-------------------------------");
			}else if(this.sendErrFlg){
				clog.warn("[executeTask]アンケート集計タスクを終了します。（送信エラーあり）---------------------------");
			}else{
				clog.info("[executeTask]アンケート集計タスクを終了します。（正常）-------------------------------------");
			}
		}

		return true;
	}



	/**
	 * タスク初期処理
	 * ※トランザクション
	 * @return
	 * 		true : 正常
	 * 		false : タスクキャンセル（配信データなしまたは削除フラグ=trueまたは配信ステータス論理エラーのため）
	 */
	public boolean initProc(){

		//タスクパラメータのアンケート番号を設定
		this.pEnqNo = this.getDtParamInteger(1);
		//タスクパラメータの会社コードを設定
		this.pCompanyCd = this.getDtParamInteger(2);

		//アンケート情報の取得
		this.enqDto = this.enqueteLogic.selEnqueteById(this.pCompanyCd, this.pEnqNo);

		//データ有無、削除フラグのチェック
		if(null == this.enqDto){
			clog.warn("[initProc]アンケート情報なし");
			return false;
		}else if(true == this.enqDto.isEnqDelflg()){
			clog.warn("[initProc]削除フラグ=true");
			return false;
		}

		//集計ステータスの更新
		if(!HmConst.ENQ_TOTALING_STS_INDICATE.equals(this.enqDto.getEnqTotalingStatus())){
			clog.warn("[initProc]集計ステータス不正（集計指示以外）[" + this.enqDto.getEnqTotalingStatus() + "]");
			return false;
		}else{
			//集計ステータスを”集計中”に更新
			this.enqueteDao.updateEnqTotalingSts(this.pCompanyCd, this.pEnqNo, HmConst.ENQ_TOTALING_STS_IN, HmConst.BATCH_SYSTEM_USERID);
		}

		clog.info("[initProc]アンケート集計タスク初期処理完了[アンケート番号=" + this.pEnqNo + "]" );

		return true;
	}

	/**
	 * 集計処理
	 * ※トランザクション
	 */
	public void totalingEnquete(){

		//アンケート設問情報（拡張）リストの取得
		List<EnqQuestionExpDto> enqqEDtoList = this.enqueteLogic.selEnqQuestionExpList(this.pCompanyCd, this.pEnqNo);
		if(null == enqqEDtoList || 0 == enqqEDtoList.size()){
			clog.error("[initProc]アンケート設問情報なし");
			this.exceptionFlg = true;
			return;
		}

		//まずアンケート番号で集計データを削除
		this.enqSimpleTotalDao.deleteByEnqNo(this.pCompanyCd, this.pEnqNo);
		this.enqCrossTotalDao.deleteByEnqNo(this.pCompanyCd, this.pEnqNo);

		//単純集計
		this.simpleTotalingProc(enqqEDtoList);

        //クロス集計
		this.crossTotalingProc(enqqEDtoList);

        return;
	}

	/**
	 * 単純集計処理
	 */
	private void simpleTotalingProc(final List<EnqQuestionExpDto> enqqEDtoList){

        for(EnqQuestionExpDto enqqDto : (List<EnqQuestionExpDto>) enqqEDtoList){

        	//フリー回答設問の場合はcontinue
        	if( true == HmConst.ENQQ_QKBN_FREE.equals(enqqDto.getEnqqKbn()) ) {
        		continue;
        	}

        	//設問に対する総回答数を取得
        	final BigDecimal allcntForEnqq = this.replyAnswerDao.selectCount(this.pCompanyCd, enqqDto.getEnqqNo());

            for(EnqOneqAnsitemDto eoaDto : (List<EnqOneqAnsitemDto>) enqqDto.getEnqOneAnsItems()){

            	EnqSimpleTotalDto estDto = new EnqSimpleTotalDto();
            	estDto.setAitemNo(eoaDto.getAitemNo());
            	estDto.setCompanyCd(eoaDto.getCompanyCd());
            	estDto.setEnqNo(eoaDto.getEnqNo());
            	estDto.setEnqqNo(eoaDto.getEnqqNo());
            	BigDecimal totalCnt = this.replyAnswerDao.selTotalCntForAitem(this.pCompanyCd, eoaDto.getAitemNo());
            	estDto.setTotalCnt(totalCnt);
            	BigDecimal totalRate;
            	if(0 == allcntForEnqq.intValue() || 0 == totalCnt.intValue()){
            		totalRate = new BigDecimal(0);
            	}else{
            		totalRate = ((totalCnt.multiply(new BigDecimal(100))).divide(allcntForEnqq, BigDecimal.ROUND_HALF_UP));	//四捨五入
            	}
            	estDto.setTotalRate(new Integer(totalRate.intValue()));
            	estDto.setSysInfo(HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp());
            	//登録
            	this.enqSimpleTotalDao.insert(estDto);
            }
        }
	}

	/**
	 * クロス集計処理
	 */
	private void crossTotalingProc(final List<EnqQuestionExpDto> enqqEDtoList){

        for(EnqQuestionExpDto enqqDto : (List<EnqQuestionExpDto>) enqqEDtoList){

        	//フリー回答設問の場合はcontinue
        	if( true == HmConst.ENQQ_QKBN_FREE.equals(enqqDto.getEnqqKbn()) ) {
        		continue;
        	}

        	//クロス集計（都道府県）
            if(this.enqDto.isEnqQaddFlg()){
            	this.crossTotalingByAddcd(enqqDto);
            }
	        //クロス集計（性別）
	        if(this.enqDto.isEnqQsexFlg()){
	        	this.crossTotalingBySexCd(enqqDto);
	        }
	        //クロス集計（年代）
	        if(this.enqDto.isEnqQageFlg()){
	        	this.crossTotalingByGeneKbn(enqqDto);
	        }
	        //クロス集計（職業）
	        if(this.enqDto.isEnqQjobFlg()){
	        	this.crossTotalingByJobCd(enqqDto);
	        }
	        //クロス集計（収入）
	        if(this.enqDto.isEnqQincomeFlg()){
	        	this.crossTotalingByIncomeCd(enqqDto);
	        }
	        //クロス集計（家族構成）
	        if(this.enqDto.isEnqQfamilyFlg()){
	        	this.crossTotalingByFamilyCd(enqqDto);
	        }
		}
	}

	/**
	 * 都道府県でのクロス集計処理
	 */
	private void crossTotalingByAddcd(final EnqQuestionExpDto enqqDto){

    	//都道府県コードリストの取得
    	List<FormListDto> addcdList = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);

        for(FormListDto addcdDto : (List<FormListDto>) addcdList){
        	//設問に対する総回答数（都道府県）
        	BigDecimal TCntByAddcd = this.replyAnswerDao.selTotalCntByAddCd(this.pCompanyCd, enqqDto.getEnqqNo(), addcdDto.getValue());

        	for(EnqOneqAnsitemDto eoaDto : (List<EnqOneqAnsitemDto>) enqqDto.getEnqOneAnsItems()){
        		//回答項目に対する回答数（都道府県）
        		BigDecimal cntByAddcd = this.replyAnswerDao.selCntByAddCd(this.pCompanyCd, eoaDto.getAitemNo(), addcdDto.getValue());

            	//集計テーブルに登録
            	EnqCrossTotalDto ectDto = new EnqCrossTotalDto();
            	ectDto.setEnqBitemKbn(HmConst.HCD_AREA_CD);
            	ectDto.setBitemCdval(addcdDto.getValue());
            	ectDto.setAitemNo(eoaDto.getAitemNo());
            	ectDto.setCompanyCd(eoaDto.getCompanyCd());
            	ectDto.setEnqNo(eoaDto.getEnqNo());
            	ectDto.setEnqqNo(eoaDto.getEnqqNo());
            	ectDto.setTotalCnt(new Integer(cntByAddcd.intValue()));
            	BigDecimal totalRate;
            	if(0 == TCntByAddcd.intValue() || 0 == cntByAddcd.intValue()){
            		totalRate = new BigDecimal(0);
            	}else{
	            	totalRate = ((cntByAddcd.multiply(new BigDecimal(100))).divide(TCntByAddcd, BigDecimal.ROUND_HALF_UP));	//四捨五入
            	}
            	ectDto.setTotalRate(new Integer(totalRate.intValue()));
            	ectDto.setSysInfo(HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp());
            	//登録
            	this.enqCrossTotalDao.insert(ectDto);
        	}
        }
	}

	/**
	 * 性別でのクロス集計処理
	 */
	private void crossTotalingBySexCd(final EnqQuestionExpDto enqqDto){

    	//性別コードリストの取得
    	List<FormListDto> sexcdList = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);

        for(FormListDto sexcdDto : (List<FormListDto>) sexcdList){
        	//設問に対する総回答数（性別）
        	BigDecimal tCntBySexcd = this.replyAnswerDao.selTotalCntBySexCd(this.pCompanyCd, enqqDto.getEnqqNo(), sexcdDto.getValue());

        	for(EnqOneqAnsitemDto eoaDto : (List<EnqOneqAnsitemDto>) enqqDto.getEnqOneAnsItems()){
        		//回答項目に対する回答数（性別）
        		BigDecimal cntBySexcd = this.replyAnswerDao.selCntBySexCd(this.pCompanyCd, eoaDto.getAitemNo(), sexcdDto.getValue());

            	//集計テーブルに登録
            	EnqCrossTotalDto ectDto = new EnqCrossTotalDto();
            	ectDto.setEnqBitemKbn(HmConst.HCD_SEX_CD);
            	ectDto.setBitemCdval(sexcdDto.getValue());
            	ectDto.setAitemNo(eoaDto.getAitemNo());
            	ectDto.setCompanyCd(eoaDto.getCompanyCd());
            	ectDto.setEnqNo(eoaDto.getEnqNo());
            	ectDto.setEnqqNo(eoaDto.getEnqqNo());
            	ectDto.setTotalCnt(new Integer(cntBySexcd.intValue()));
            	BigDecimal totalRate;
            	if(0 == tCntBySexcd.intValue() || 0 == cntBySexcd.intValue()){
            		totalRate = new BigDecimal(0);
            	}else{
	            	totalRate = ((cntBySexcd.multiply(new BigDecimal(100))).divide(tCntBySexcd, BigDecimal.ROUND_HALF_UP));	//四捨五入
            	}
            	ectDto.setTotalRate(new Integer(totalRate.intValue()));
            	ectDto.setSysInfo(HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp());
            	//登録
            	this.enqCrossTotalDao.insert(ectDto);
        	}
        }
	}

	/**
	 * 年代でのクロス集計処理
	 */
	private void crossTotalingByGeneKbn(final EnqQuestionExpDto enqqDto){

    	//年代リストの取得
		/* Change start n.shinki 年代マスタの設定 */
//    	List<FormListDto> geneList = this.hmCommonLogic.getFormList(null, HmConst.HCD_GENERATION_KBN);
    	List<GenerationDto> geneList = this.generationDao.selectListByCompanyCd(this.pCompanyCd);
		/* Change end n.shinki 年代マスタの設定 */

//        for(FormListDto geneDto : (List<FormListDto>) geneList){
          for(GenerationDto geneDto : (List<GenerationDto>) geneList){
        	//設問に対する総回答数（年代）
//        	BigDecimal tCntByGene = this.replyAnswerDao.selTotalCntByGeneKbn(this.pCompanyCd, enqqDto.getEnqqNo(), geneDto.getValue());
        	BigDecimal tCntByGene = this.replyAnswerDao.selTotalCntByGeneKbn(this.pCompanyCd, enqqDto.getEnqqNo(), geneDto.getGenName());

        	for(EnqOneqAnsitemDto eoaDto : (List<EnqOneqAnsitemDto>) enqqDto.getEnqOneAnsItems()){
        		//回答項目に対する回答数（年代）
//        		BigDecimal cntByGeneKbn = this.replyAnswerDao.selCntByGeneKbn(this.pCompanyCd, eoaDto.getAitemNo(), geneDto.getValue());
        		BigDecimal cntByGeneKbn = this.replyAnswerDao.selCntByGeneKbn(this.pCompanyCd, eoaDto.getAitemNo(), geneDto.getGenName());

            	//集計テーブルに登録
            	EnqCrossTotalDto ectDto = new EnqCrossTotalDto();
            	ectDto.setEnqBitemKbn(HmConst.HCD_GENERATION_KBN);
//            	ectDto.setBitemCdval(geneDto.getValue());
            	ectDto.setBitemCdval(geneDto.getGenerationCd());
            	ectDto.setAitemNo(eoaDto.getAitemNo());
            	ectDto.setCompanyCd(eoaDto.getCompanyCd());
            	ectDto.setEnqNo(eoaDto.getEnqNo());
            	ectDto.setEnqqNo(eoaDto.getEnqqNo());
            	ectDto.setTotalCnt(new Integer(cntByGeneKbn.intValue()));
            	BigDecimal totalRate;
            	if(0 == tCntByGene.intValue() || 0 == cntByGeneKbn.intValue()){
            		totalRate = new BigDecimal(0);
            	}else{
	            	totalRate = ((cntByGeneKbn.multiply(new BigDecimal(100))).divide(tCntByGene, BigDecimal.ROUND_HALF_UP));	//四捨五入
            	}
            	ectDto.setTotalRate(new Integer(totalRate.intValue()));
            	ectDto.setSysInfo(HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp());
            	//登録
            	this.enqCrossTotalDao.insert(ectDto);
        	}
        }
	}

	/**
	 * 職業でのクロス集計処理
	 */
	private void crossTotalingByJobCd(final EnqQuestionExpDto enqqDto){

    	//職業リストの取得
    	List<FormListDto> jobList = this.hmCommonLogic.getFormList(null, HmConst.HCD_JOB_CD);

        for(FormListDto jobDto : (List<FormListDto>) jobList){
        	//設問に対する総回答数（職業）
        	BigDecimal tCntByJobCd = this.replyAnswerDao.selTotalCntByJobCd(this.pCompanyCd, enqqDto.getEnqqNo(), jobDto.getValue());

        	for(EnqOneqAnsitemDto eoaDto : (List<EnqOneqAnsitemDto>) enqqDto.getEnqOneAnsItems()){
        		//回答項目に対する回答数（職業）
        		BigDecimal cntByJobCd = this.replyAnswerDao.selCntByJobCd(this.pCompanyCd, eoaDto.getAitemNo(), jobDto.getValue());

            	//集計テーブルに登録
            	EnqCrossTotalDto ectDto = new EnqCrossTotalDto();
            	ectDto.setEnqBitemKbn(HmConst.HCD_JOB_CD);
            	ectDto.setBitemCdval(jobDto.getValue());
            	ectDto.setAitemNo(eoaDto.getAitemNo());
            	ectDto.setCompanyCd(eoaDto.getCompanyCd());
            	ectDto.setEnqNo(eoaDto.getEnqNo());
            	ectDto.setEnqqNo(eoaDto.getEnqqNo());
            	ectDto.setTotalCnt(new Integer(cntByJobCd.intValue()));
            	BigDecimal totalRate;
            	if(0 == tCntByJobCd.intValue() || 0 == cntByJobCd.intValue()){
            		totalRate = new BigDecimal(0);
            	}else{
	            	totalRate = ((cntByJobCd.multiply(new BigDecimal(100))).divide(tCntByJobCd, BigDecimal.ROUND_HALF_UP));	//四捨五入
            	}
            	ectDto.setTotalRate(new Integer(totalRate.intValue()));
            	ectDto.setSysInfo(HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp());
            	//登録
            	this.enqCrossTotalDao.insert(ectDto);
        	}
        }
	}

	/**
	 * 収入でのクロス集計処理
	 */
	private void crossTotalingByIncomeCd(final EnqQuestionExpDto enqqDto){

    	//年収リストの取得
    	List<FormListDto> incomeList = this.hmCommonLogic.getFormList(null, HmConst.HCD_INCOME_KBN);

        for(FormListDto incomeDto : (List<FormListDto>) incomeList){
        	//設問に対する総回答数（収入）
        	BigDecimal tCntByIncomeCd = this.replyAnswerDao.selTotalCntByIncomeCd(this.pCompanyCd, enqqDto.getEnqqNo(), incomeDto.getValue());

        	for(EnqOneqAnsitemDto eoaDto : (List<EnqOneqAnsitemDto>) enqqDto.getEnqOneAnsItems()){
        		//回答項目に対する回答数（収入）
        		BigDecimal cntByIncomeCd = this.replyAnswerDao.selCntByIncomeCd(this.pCompanyCd, eoaDto.getAitemNo(), incomeDto.getValue());

            	//集計テーブルに登録
            	EnqCrossTotalDto ectDto = new EnqCrossTotalDto();
            	ectDto.setEnqBitemKbn(HmConst.HCD_INCOME_KBN);
            	ectDto.setBitemCdval(incomeDto.getValue());
            	ectDto.setAitemNo(eoaDto.getAitemNo());
            	ectDto.setCompanyCd(eoaDto.getCompanyCd());
            	ectDto.setEnqNo(eoaDto.getEnqNo());
            	ectDto.setEnqqNo(eoaDto.getEnqqNo());
            	ectDto.setTotalCnt(new Integer(cntByIncomeCd.intValue()));
            	BigDecimal totalRate;
            	if(0 == tCntByIncomeCd.intValue() || 0 == cntByIncomeCd.intValue()){
            		totalRate = new BigDecimal(0);
            	}else{
	            	totalRate = ((cntByIncomeCd.multiply(new BigDecimal(100))).divide(tCntByIncomeCd, BigDecimal.ROUND_HALF_UP));	//四捨五入
            	}
            	ectDto.setTotalRate(new Integer(totalRate.intValue()));
            	ectDto.setSysInfo(HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp());
            	//登録
            	this.enqCrossTotalDao.insert(ectDto);
        	}
        }
	}

	/**
	 * 家族構成でのクロス集計処理
	 */
	private void crossTotalingByFamilyCd(final EnqQuestionExpDto enqqDto){

    	//家族構成リストの取得
    	List<FormListDto> familyList = this.hmCommonLogic.getFormList(null, HmConst.HCD_FAMILY_STRUCT);

        for(FormListDto familyDto : (List<FormListDto>) familyList){
        	//設問に対する総回答数（家族構成）
        	BigDecimal tCntByFamilyCd = this.replyAnswerDao.selTotalCntByFamilyCd(this.pCompanyCd, enqqDto.getEnqqNo(), familyDto.getValue());

        	for(EnqOneqAnsitemDto eoaDto : (List<EnqOneqAnsitemDto>) enqqDto.getEnqOneAnsItems()){
        		//回答項目に対する回答数（家族構成）
        		BigDecimal cntByFamilyCd = this.replyAnswerDao.selCntByFamilyCd(this.pCompanyCd, eoaDto.getAitemNo(), familyDto.getValue());

            	//集計テーブルに登録
            	EnqCrossTotalDto ectDto = new EnqCrossTotalDto();
            	ectDto.setEnqBitemKbn(HmConst.HCD_FAMILY_STRUCT);
            	ectDto.setBitemCdval(familyDto.getValue());
            	ectDto.setAitemNo(eoaDto.getAitemNo());
            	ectDto.setCompanyCd(eoaDto.getCompanyCd());
            	ectDto.setEnqNo(eoaDto.getEnqNo());
            	ectDto.setEnqqNo(eoaDto.getEnqqNo());
            	ectDto.setTotalCnt(new Integer(cntByFamilyCd.intValue()));
            	BigDecimal totalRate;
            	if(0 == tCntByFamilyCd.intValue() || 0 == cntByFamilyCd.intValue()){
            		totalRate = new BigDecimal(0);
            	}else{
	            	totalRate = ((cntByFamilyCd.multiply(new BigDecimal(100))).divide(tCntByFamilyCd, BigDecimal.ROUND_HALF_UP));	//四捨五入
            	}
            	ectDto.setTotalRate(new Integer(totalRate.intValue()));
            	ectDto.setSysInfo(HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp());
            	//登録
            	this.enqCrossTotalDao.insert(ectDto);
        	}
        }
	}

	/**
	 * タスク終了処理
	 * ※トランザクション
	 */
	public void endProc(){

		if(null == this.enqDto){
			clog.warn("[endProc]アンケート情報なし");
			return;
		}

		//集計日時を更新
		this.enqueteDao.updateTotalingDatetime(this.pCompanyCd, this.pEnqNo, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID);

		//集計ステータスの更新
		if(this.exceptionFlg || this.sendErrFlg){
			//[集計エラー]に更新
			this.enqueteDao.updateEnqTotalingSts(this.pCompanyCd, this.pEnqNo, HmConst.ENQ_TOTALING_STS_ERR, HmConst.BATCH_SYSTEM_USERID);
		}else if(this.cancelFlg){
			//[集計キャンセル]に更新
			this.enqueteDao.updateEnqTotalingSts(this.pCompanyCd, this.pEnqNo, HmConst.ENQ_TOTALING_STS_CANCEL, HmConst.BATCH_SYSTEM_USERID);
		}else{
			//[集計済み]に更新
			this.enqueteDao.updateEnqTotalingSts(this.pCompanyCd, this.pEnqNo, HmConst.ENQ_TOTALING_STS_END, HmConst.BATCH_SYSTEM_USERID);
		}

		clog.info("[endProc]アンケート集計タスク終了処理完了[アンケート番号:" + this.pEnqNo + "]" );

		return;
	}


	public void setEnqueteLogic(EnqueteLogic enqueteLogic) {
		this.enqueteLogic = enqueteLogic;
	}


	public void setEnqueteDao(EnqueteDao enqueteDao) {
		this.enqueteDao = enqueteDao;
	}

	public void setEnqSimpleTotalDao(EnqSimpleTotalDao enqSimpleTotalDao) {
		this.enqSimpleTotalDao = enqSimpleTotalDao;
	}


	public void setReplyAnswerDao(ReplyAnswerDao replyAnswerDao) {
		this.replyAnswerDao = replyAnswerDao;
	}


	public void setEnqCrossTotalDao(EnqCrossTotalDao enqCrossTotalDao) {
		this.enqCrossTotalDao = enqCrossTotalDao;
	}


	public void setHmCommonLogic(HmCommonLogic hmCommonLogic) {
		this.hmCommonLogic = hmCommonLogic;
	}

}