/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.EnqSimpleTotalDto;
import jp.co.groony.hm.dto.EnqueteExpDto;
import jp.co.groony.hm.logic.EnqueteLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * アンケート分析
 *
 * @author h.ikemoto
 *
 */
public class Hmma01331Page extends Hmma013Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * アンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * アンケート名
	 */
	@SubapplicationScope
	public String enqName;
	/**
	 * 公開開始日時
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分")
	public Timestamp enqOpenDatetime;
	/**
	 * 公開終了日時
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分")
	public Timestamp enqCloseDatetime;
	/**
	 * 公開期間無期限フラグ
	 */
	@PageScope
	public boolean enqNoTermLimit;
	/**
	 * アンケート公開ステータス名称
	 */
	@SubapplicationScope
	public String enqOpenStsName;
	/**
	 * アンケート集計ステータス名称
	 */
	@SubapplicationScope
	public String enqTotalingStatusName;
	/**
	 * アンケート最終集計日時
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分")
	public Timestamp enqTotalingDatetime;

	/**
	 * 集計設問リストのインデックス
	 */
	@SubapplicationScope
	public int totalEnqqIndex;

	/**
	 * 単純集計設問リスト
	 */
	@SubapplicationScope
	public List<EnqQuestionTotalDto> totalEnqqItems;

	/**
	 * 単純集計設問リスト
	 */
	@SubapplicationScope
	public EnqQuestionTotalDto totalEnqq;

	/**
	 * 設問の内容
	 *
	 */
	@SubapplicationScope
	public String enqqText;

	/**
	 * フリー回答リストのインデックス
	 */
	@SubapplicationScope
	public int freeEnqqIndex;

	/**
	 * フリー回答リスト
	 */
	@SubapplicationScope
	public List<EnqQuestionTotalDto> freeEnqqItems;

	/**
	 * 単純集計リスト
	 */
	@SubapplicationScope
	public List<EnqSimpleTotalDto> enqSimpleTotalItems;

	/**
	 * 単純集計リスト
	 */
	@SubapplicationScope
	public EnqSimpleTotalDto enqSimpleTotal;

	/**
	 * 回答項目テキスト
	 */
	@SubapplicationScope
	public String aitemText;

	/**
	 * 集計数
	 */
	@SubapplicationScope
	@NumberConverter(pattern = "#,###,##0")
	public BigDecimal totalCnt;

	/**
	 * 集計割合
	 */
	@SubapplicationScope
	public int totalRate;

	/**
	 * 回答件数
	 */
	@SubapplicationScope
	@NumberConverter(pattern = "#,###,##0")
	public BigDecimal answerCnt;

	/**
	 * グラフ画像のパス
	 */
	@SubapplicationScope
	public String enqChartImg;

	/**
	 * ツールチップマップタグ
	 */
	@SubapplicationScope
	public String enqChartMap;

	/**
	 * 画面表示メッセージ1
	 */
	@PageScope
	public String enqDisplayMess1;

	/**
	 * 画面表示メッセージ2
	 */
	@PageScope
	public String enqDisplayMess2;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * チャートtempフォルダー
	 */
	@PageScope
	public String tmpFolder = "";
	/**
	 * アンケート番号（回答一覧画面のパラメータ用）
	 */
	@SubapplicationScope
	public Integer enqNo4Param;
	/**
	 * 設問番号（フリー回答参照ウインドウのパラメータ用）
	 */
	@SubapplicationScope
	public Integer enqqNo4Param;

	/**
	 * アンケート集計状況
	 */
	@PageScope
	public String enqStatus;
	/**
	 * 初回読み込みフラグ
	 */
	@PageScope
	public String initFlg;

	@PageScope
	public Integer intChkGraph;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * アンケート回答クーポン権限フラグ
	 */
	@PageScope
	public boolean doHmma01380999AuthFlg;
	/**
	 * 結果分析権限フラグ
	 */
	@PageScope
	public boolean doHmma01330999AuthFlg;
	/**
	 * アンケート作成権限フラグ
	 */
	@PageScope
	public boolean doHmma01301999AuthFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * アンケート情報（更新用）
	 */
	@SubapplicationScope
	public EnqueteExpDto enqueteDto;

	/**
	 * 画面ロジック
	 */
	public transient Hmma01331Logic hmma01331Logic;

	/**
	 * アンケート共通ロジック
	 */
	public transient EnqueteLogic enqueteLogic;

	/**
	 * アンケート集計ロジック
	 */
	public transient EnqTotalChartLogic enqTotalChartLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma013_hmma01300";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
 		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//画面入力パラメータチェック
		if(null == this.enqNo){
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}

		doTotaling();

		return null;
	}

	public void makeGraph() throws Exception {

		//アンケート設問拡張リストの取得
		this.totalEnqqItems = new ArrayList<EnqQuestionTotalDto>();
		this.freeEnqqItems = new ArrayList<EnqQuestionTotalDto>();

		List<EnqQuestionExpDto> enqqList = this.enqueteLogic.selEnqQuestionExpList(this.getHansokuUserDto().getCompanyCd(), this.enqNo);
		for(EnqQuestionExpDto enqqDto : (List<EnqQuestionExpDto>) enqqList){

			EnqQuestionTotalDto etoDto = new EnqQuestionTotalDto();

			etoDto.setCompanyCd(enqqDto.getCompanyCd());
			etoDto.setEnqNo(enqqDto.getEnqNo());
			etoDto.setEnqqKbn(enqqDto.getEnqqKbn());
			etoDto.setEnqqNo(enqqDto.getEnqqNo());
			etoDto.setEnqqText(enqqDto.getEnqqText());
			etoDto.setCheckFlg(false);

			//設問区分（択一回答・複数選択回答）
			if ( HmConst.ENQQ_QKBN_ONE.equals(enqqDto.getEnqqKbn()) ) {
				//グラフの作成
				enqTotalChartLogic.setChartWidth(800);
				enqTotalChartLogic.setChartHeight(400);
//				etoDto.setEnqChartImg(
//						enqTotalChartLogic.createSimpleChartJpeg(etoDto.getCompanyCd(), etoDto.getEnqqNo(),
//								etoDto.getEnqqText(), this.tmpFolder, true));

				etoDto.setEnqChartImg(
						enqTotalChartLogic.createSimpleChartCircleJpeg(etoDto.getCompanyCd(), etoDto.getEnqqNo(),
								"", this.tmpFolder, true));


				etoDto.setEnqChartMap(enqTotalChartLogic.getChartMapTag());
				etoDto.setEnqChartName(enqTotalChartLogic.getChartMapName());
				//表データ
				List<EnqSimpleTotalDto> tableList = enqTotalChartLogic.getSimpleData(etoDto.getCompanyCd(), etoDto.getEnqqNo());
				//合計値
				BigDecimal sum = new BigDecimal(0);
				for(EnqSimpleTotalDto tabelDto : (List<EnqSimpleTotalDto>) tableList){
					sum = sum.add(tabelDto.getTotalCnt());
				}
				EnqSimpleTotalDto tabelDto = new EnqSimpleTotalDto();
				tabelDto.setAitemText("集計母数");
				tabelDto.setTotalCnt(sum);
				tabelDto.setTotalRate(100);
				tableList.add(tabelDto);
				etoDto.setEnqSimpleTotalItems(tableList);


        		this.totalEnqqItems.add(etoDto);

			//設問区分（フリー回答）
			} else if (HmConst.ENQQ_QKBN_FREE.equals(enqqDto.getEnqqKbn())) {
				//回答数の取得
				etoDto.setAnswerCnt(
						enqTotalChartLogic.getAnswerCnt(etoDto.getCompanyCd(), etoDto.getEnqqNo()));

				this.freeEnqqItems.add(etoDto);

   			//設問区分（複数選択回答）
			} else if (HmConst.ENQQ_QKBN_MULTI.equals(enqqDto.getEnqqKbn())) {
				//グラフの作成
				enqTotalChartLogic.setChartWidth(800);
//				enqTotalChartLogic.setChartHeight(400);
				enqTotalChartLogic.setChartHeight(800);

//				etoDto.setEnqChartImg(
//						enqTotalChartLogic.createSimpleChartJpeg(etoDto.getCompanyCd(), etoDto.getEnqqNo(),
//								etoDto.getEnqqText(), this.tmpFolder, true));

				etoDto.setEnqChartImg(
						enqTotalChartLogic.createSimpleChartJpeg(etoDto.getCompanyCd(), etoDto.getEnqqNo(),
								"", this.tmpFolder, true));


				etoDto.setEnqChartMap(enqTotalChartLogic.getChartMapTag());
				etoDto.setEnqChartName(enqTotalChartLogic.getChartMapName());
				//表データ
				List<EnqSimpleTotalDto> tableList = enqTotalChartLogic.getSimpleData(etoDto.getCompanyCd(), etoDto.getEnqqNo());
				//合計値
				BigDecimal sum = new BigDecimal(0);
				for(EnqSimpleTotalDto tabelDto : (List<EnqSimpleTotalDto>) tableList){
					sum = sum.add(tabelDto.getTotalCnt());
				}
				EnqSimpleTotalDto tabelDto = new EnqSimpleTotalDto();
				tabelDto.setAitemText("集計母数");
				tabelDto.setTotalCnt(sum);
				tabelDto.setTotalRate(100);
				tableList.add(tabelDto);
				etoDto.setEnqSimpleTotalItems(tableList);

        		this.totalEnqqItems.add(etoDto);
			}
		}


	}

	/**
	 * @return
	 */
	public Class prerender() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		// ステータス取得
		if ( this.initFlg == null || this.initFlg.equals("1")) {
			this.chkTotaling();
		}

		//チャートtempフォルダの作成
		if (GrStr.isBlank(this.tmpFolder)) {
			this.tmpFolder = "temp" + "/" +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
		}

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.ENQ_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		//アンケート情報の取得
		this.enqueteDto = this.enqueteLogic.selEnqueteExpById(this.getHansokuUserDto().getCompanyCd(), this.enqNo);

		//画面表示情報
		this.enqName = this.enqueteDto.getEnqName();
		this.enqNoTermLimit = this.enqueteDto.isEnqNoTermLimit();
		this.enqOpenDatetime = this.enqueteDto.getEnqOpenDatetime();
		this.enqCloseDatetime = this.enqueteDto.getEnqCloseDatetime();
		this.enqTotalingDatetime = this.enqueteDto.getEnqTotalingDatetime();
		this.enqTotalingStatusName = this.enqueteDto.getEnqTotalingStatusName();
		this.enqOpenStsName = this.enqueteDto.getEnqOpenStsName();

		if (this.enqueteDto.getEnqTotalingDatetime() != null) {
			SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy'年'MM'月'dd'日' HH'時'mm'分'");
			this.enqDisplayMess1 = sdf1.format(this.enqueteDto.getEnqTotalingDatetime()) ;
			this.enqDisplayMess1 = this.enqDisplayMess1 + "に集計した回答を表示しています。";
		}
		this.enqDisplayMess2 = "最新の回答を見る場合は[最新の情報に更新]ボタンをクリックしてください。";

		// 初回読み込みフラグ
		if (this.initFlg == null) {
			this.initFlg = "1";
		}

		//if (this.totalEnqqItems == null && this.freeEnqqItems == null) {
			// グラフ作成
			makeGraph();
			/*
    		//アンケート設問拡張リストの取得
    		this.totalEnqqItems = new ArrayList<EnqQuestionTotalDto>();
    		this.freeEnqqItems = new ArrayList<EnqQuestionTotalDto>();

    		List<EnqQuestionExpDto> enqqList = this.enqueteLogic.selEnqQuestionExpList(this.enqNo);
    		for(EnqQuestionExpDto enqqDto : (List<EnqQuestionExpDto>) enqqList){

    			EnqQuestionTotalDto etoDto = new EnqQuestionTotalDto();

    			etoDto.setCompanyCd(enqqDto.getCompanyCd());
    			etoDto.setEnqNo(enqqDto.getEnqNo());
    			etoDto.setEnqqKbn(enqqDto.getEnqqKbn());
    			etoDto.setEnqqNo(enqqDto.getEnqqNo());
    			etoDto.setEnqqText(enqqDto.getEnqqText());
    			etoDto.setCheckFlg(false);

    			//設問区分（択一回答・複数選択回答）
    			if ( HmConst.ENQQ_QKBN_ONE.equals(enqqDto.getEnqqKbn()) ) {
    				//グラフの作成
    				enqTotalChartLogic.setChartWidth(800);
    				enqTotalChartLogic.setChartHeight(400);
//    				etoDto.setEnqChartImg(
//    						enqTotalChartLogic.createSimpleChartJpeg(etoDto.getCompanyCd(), etoDto.getEnqqNo(),
//    								etoDto.getEnqqText(), this.tmpFolder, true));

    				etoDto.setEnqChartImg(
    						enqTotalChartLogic.createSimpleChartCircleJpeg(etoDto.getCompanyCd(), etoDto.getEnqqNo(),
    								etoDto.getEnqqText(), this.tmpFolder, true));


    				etoDto.setEnqChartMap(enqTotalChartLogic.getChartMapTag());
    				etoDto.setEnqChartName(enqTotalChartLogic.getChartMapName());
    				//表データ
    				List<EnqSimpleTotalDto> tableList = enqTotalChartLogic.getSimpleData(etoDto.getCompanyCd(), etoDto.getEnqqNo());
    				//合計値
    				BigDecimal sum = new BigDecimal(0);
    				for(EnqSimpleTotalDto tabelDto : (List<EnqSimpleTotalDto>) tableList){
    					sum = sum.add(tabelDto.getTotalCnt());
    				}
    				EnqSimpleTotalDto tabelDto = new EnqSimpleTotalDto();
    				tabelDto.setAitemText("集計母数");
    				tabelDto.setTotalCnt(sum);
    				tabelDto.setTotalRate(100);
    				tableList.add(tabelDto);
    				etoDto.setEnqSimpleTotalItems(tableList);


            		this.totalEnqqItems.add(etoDto);

    			//設問区分（フリー回答）
    			} else if (HmConst.ENQQ_QKBN_FREE.equals(enqqDto.getEnqqKbn())) {
    				//回答数の取得
    				etoDto.setAnswerCnt(
    						enqTotalChartLogic.getAnswerCnt(etoDto.getCompanyCd(), etoDto.getEnqqNo()));

    				this.freeEnqqItems.add(etoDto);

       			//設問区分（複数選択回答）
				} else if (HmConst.ENQQ_QKBN_MULTI.equals(enqqDto.getEnqqKbn())) {
    				//グラフの作成
    				enqTotalChartLogic.setChartWidth(800);
//    				enqTotalChartLogic.setChartHeight(400);
    				enqTotalChartLogic.setChartHeight(600);

    				etoDto.setEnqChartImg(
    						enqTotalChartLogic.createSimpleChartJpeg(etoDto.getCompanyCd(), etoDto.getEnqqNo(),
    								etoDto.getEnqqText(), this.tmpFolder, true));
    				etoDto.setEnqChartMap(enqTotalChartLogic.getChartMapTag());
    				etoDto.setEnqChartName(enqTotalChartLogic.getChartMapName());
    				//表データ
    				List<EnqSimpleTotalDto> tableList = enqTotalChartLogic.getSimpleData(etoDto.getCompanyCd(), etoDto.getEnqqNo());
    				//合計値
    				BigDecimal sum = new BigDecimal(0);
    				for(EnqSimpleTotalDto tabelDto : (List<EnqSimpleTotalDto>) tableList){
    					sum = sum.add(tabelDto.getTotalCnt());
    				}
    				EnqSimpleTotalDto tabelDto = new EnqSimpleTotalDto();
    				tabelDto.setAitemText("集計母数");
    				tabelDto.setTotalCnt(sum);
    				tabelDto.setTotalRate(100);
    				tableList.add(tabelDto);
    				etoDto.setEnqSimpleTotalItems(tableList);


            		this.totalEnqqItems.add(etoDto);
				}
    		}
    		*/
		//}
		return null;
	}

	/**
	 * 画面リフレッシュ
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="enqNo")
	public Class doRefreshPage() {

		return Hmma01331Page.class;
	}

	/**
	 * バッチ集計ボタン処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="enqNo")
	public Class doTotaling() {
		if (this.initFlg != null && this.initFlg.equals("0")) {
			return null;
		}
		this.enqueteDto = this.enqueteLogic.selEnqueteExpById(this.getHansokuUserDto().getCompanyCd(), this.enqNo);
		if( null == this.enqueteDto ) {
			return Hmma01331Page.class;
		}

		//ステータスチェック
		if(HmConst.ENQ_TOTALING_STS_IN.equals(this.enqueteDto.getEnqTotalingStatus()) ||
			HmConst.ENQ_TOTALING_STS_INDICATE.equals(this.enqueteDto.getEnqTotalingStatus())){
			FacesMessageUtil.addInfoMessage("Eapp1138");
			return null;
		}

		//集計指示
		this.hmma01331Logic.totalingIndicate(this);

		//自画面
		return null;
	}


	/**
	 * バッチ集計ボタン処理
	 * @return
	 */
	public Class chkTotaling() throws Exception {

		this.enqDisplayMess1 = "";
		this.enqDisplayMess2 = "只今、集計しています。しばらくお待ちください。";


		this.enqTotalingStatusName	= "集計中";
		this.enqTotalingDatetime = null;

		if( null != this.enqueteDto ) {
			this.enqueteDto = this.enqueteLogic.selEnqueteExpById(this.getHansokuUserDto().getCompanyCd(), this.enqNo);
			if( null != this.enqueteDto ) {
				this.enqStatus = this.enqueteDto.getEnqTotalingStatus();
				// ステータスが集計済み、キャンセル、エラーのいずれかで監視停止
				if(HmConst.ENQ_TOTALING_STS_END.equals(this.enqueteDto.getEnqTotalingStatus()) ||
						HmConst.ENQ_TOTALING_STS_CANCEL.equals(this.enqueteDto.getEnqTotalingStatus()) ||
						HmConst.ENQ_TOTALING_STS_ERR.equals(this.enqueteDto.getEnqTotalingStatus())){
					this.initFlg = "2";
					this.enqTotalingDatetime = this.enqueteDto.getEnqTotalingDatetime();
					this.enqTotalingStatusName = this.enqueteDto.getEnqTotalingStatusName();
					// メッセージ表示
					if (this.enqueteDto.getEnqTotalingDatetime() != null) {
						SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy'年'MM'月'dd'日' HH'時'mm'分'");
						this.enqDisplayMess1 = sdf1.format(this.enqueteDto.getEnqTotalingDatetime()) ;
						this.enqDisplayMess1 = this.enqDisplayMess1 + "に集計した回答を表示しています。";
					}
					this.enqDisplayMess2 = "最新の回答を見る場合は[最新の情報に更新]ボタンをクリックしてください。";

					// ステータスが返ってきたので画面表示
					makeGraph();
					return null;
				}
			}
		}

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		//クーポン作成　権限コード決定後仕様
		this.doHmma01380999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "hmma_hmma013_hmma01300");
		//結果分析権限
		this.doHmma01330999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01330");
		//アンケート作成権限
		this.doHmma01301999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01301");
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/

	/**
	 * レポート作成画面へ
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="enqNo,enqChartImg")
	public Class dohmma01356() {
		return Hmma01356Page.class;
	}

	/**
	 * クロス集計画面へ
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="enqNo")
	public Class dohmma01358() {

		return Hmma01358IfPage.class;
	}

	/**
	 * フリー回答参照ウインドウ表示
	 * @return
	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="enqqNo4Param")
	public Class doHmma01355() {

		//パラメータ設定
		this.enqqNo4Param = this.freeEnqqItems.get(this.freeEnqqIndex).getEnqqNo();

		return Hmma01355IfPage.class;
	}

	/**
	 * アンケート回答一覧へ戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"enqNo4Param,schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo," +
				"pageNum01300,sortType01300,pageLimit01300")
	public Class dohmma01330() {

		//パラメータを設定
		if (this.enqNo != null) {
			this.enqNo4Param = this.enqNo;
		}

		return Hmma01330Page.class;
	}

	/**
	 * アンケートTOPへ戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo," +
				"pageNum01300,sortType01300,pageLimit01300")
	public Class dohmma01300() {

		return Hmma01300Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ					　　*/
/*----------------------------------------------*/

	/**
	 * 回答者一覧を見るボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getdohmma01330Disabled() {
		//2010/08/02 ikemoto 集計が完了していなくてもリンクを有効にする
		/*
		if (this.initFlg.equals("1")) {
			return true;
		} else {
			return false;
		}
		*/
		return false;
	}

	/**
	 * 回答者一覧を見るボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getdohmma01330LinkDisabled() {
		//2010/08/02 ikemoto 集計が完了していなくてもリンクを有効にする
		/*
		if (this.initFlg.equals("1")) {
			return true;
		} else {
			return false;
		}
		*/
		return false;
	}


	/**
	 * 回答者一覧を見るボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getdoRefreshPageDisabled() {
		if (this.initFlg.equals("1")) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 回答者一覧を見るボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getdoRefreshPageLinkDisabled() {
		if (this.initFlg.equals("1")) {
			return true;
		} else {
			return false;
		}
	}


	/**
	 * バッチ集計ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoTotalingDisabled() throws IOException{

		if( null == this.enqueteDto ) {
			this.enqueteDto = this.enqueteLogic.selEnqueteExpById(this.getHansokuUserDto().getCompanyCd(), this.enqNo);
			if( null == this.enqueteDto ) {
				return true;
			}
		}

		if (this.initFlg.equals("1")) {
			return true;
		}

		//ステータスチェック
		if(HmConst.ENQ_TOTALING_STS_IN.equals(this.enqueteDto.getEnqTotalingStatus()) ||
			HmConst.ENQ_TOTALING_STS_INDICATE.equals(this.enqueteDto.getEnqTotalingStatus())){
			return false;
		}

		//公開期間チェック（公開前は使用不可）
		/*
		if(0 > GrDate.getSysTimestamp().compareTo(this.enqueteDto.getEnqOpenDatetime())){
			return true;
		}
		*/

		return false;
	}

	/**
	 * グラフのURLを隠すダイナミックプロパティ
	 * @return
	 */
	public String getEnqChartImgSrc() {

		return "hmma01399.html?printType=" + HmConst.PRINT_TYPE_BINARY + "&dataPath=" + this.enqChartImg;
	}

	/**
	 * @return
	 * @throws IOException
	 */
//	public String getEnqChartImgSrc() {

//		return totalEnqqItems.get(this.totalEnqqIndex).getEnqChartImg();
//	}

	/**
	 * @return
	 * @throws IOException
	 */
	public String getEnqChartImgUsemap() {

		return "#"+totalEnqqItems.get(this.totalEnqqIndex).getEnqChartName();
	}

	/**
	 * 編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma01355LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01331Form:freeEnqqItems:" + this.freeEnqqIndex + ":doHmma01355');";

	}



/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws IOException
	 */
	public boolean isReply() {

		if (new BigDecimal(0).compareTo(freeEnqqItems.get(freeEnqqIndex).getAnswerCnt()) == 0) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public boolean isTotalEnqq() {

		if (this.totalEnqqItems != null && this.totalEnqqItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public boolean isFreeEnqq() {

		if (this.freeEnqqItems != null && this.freeEnqqItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * クロス集計の可否
	 * @return
	 * @throws IOException
	 */
	public boolean isEnableCrossCount() {

		if( null == this.enqueteDto ) {
			this.enqueteDto = this.enqueteLogic.selEnqueteExpById(this.getHansokuUserDto().getCompanyCd(), this.enqNo);
			if( null == this.enqueteDto ) {
				return false;
			}
		}

		//基本設問（年齢、性別、職業、都道府県、年収、家族構成）が登録されている場合にクロス集計可能
		if (this.enqueteDto.isEnqQageFlg() ||
				this.enqueteDto.isEnqQsexFlg() ||
				this.enqueteDto.isEnqQjobFlg() ||
				this.enqueteDto.isEnqQaddFlg() ||
				this.enqueteDto.isEnqQincomeFlg() ||
				this.enqueteDto.isEnqQfamilyFlg()) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * 無期限アンケートの場合
	 * @return
	 */
	public boolean isEnqNoTerm() {

		if( false == this.enqNoTermLimit ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 期限有りアンケートの場合
	 * @return
	 */
	public boolean isNotEnqNoTerm() {

		if( false == this.enqNoTermLimit ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
