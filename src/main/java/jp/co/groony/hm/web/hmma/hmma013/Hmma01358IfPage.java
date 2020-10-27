/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CrossListDto;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.EnqueteExpDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.logic.EnqueteLogic;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * アンケート－クロス集計ウインドウ（インライン）
 *
 * @author h.ikemoto
 *
 */
public class Hmma01358IfPage extends Hmma013Page {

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
	 * 設問番号
	 */
	@PageScope
	@Required(target="doResult")
	public String enqqNo;

	/**
	 * 設問リスト
	 */
	@PageScope
	public List<FormListDto> enqqNoItems;

	/**
	 * 基本設問番号
	 */
	@PageScope
	@Required(target="doResult")
	public String bItemNo;

	/**
	 * 設問の内容
	 *
	 */
	@SubapplicationScope
	public String enqqText;

	/**
	 * 基本設問リスト
	 */
	@PageScope
	public List<FormListDto> bItemNoItems;

	/**
	 * グラフ画像
	 */
	@PageScope
	public String enqCrossChartImg;

	/**
	 * ツールチップマップタグ
	 */
	@PageScope
	public String enqCrossChartmap;

	/**
	 * ツールチップマップタグ名
	 */
	@PageScope
	public String enqCrossChartName;

	/**
	 * 表データ
	 */
	@PageScope
	public List<EnqCrossTotalTableDto> tableItems;

	/**
	 * 表データIndex
	 */
	@PageScope
	public Integer tableIndex;

	/**
	 * テーブルタグ制御
	 */
	@PageScope
	public Boolean tableCtrl;

	/**
	 * クロス集計データ
	 */
	@PageScope
	public List<FormListDto> enqCrossTotalItems;

	/**
	 * クロス集計データ
	 */
	@PageScope
	public FormListDto enqCrossTotal;

	/**
	 * 表示ラベル
	 */
	public String label;

// 20100329 Hamada Add Start
	/**
	 * クロス集計データ
	 */
	@PageScope
	public List<CrossListDto> crossItems;
// 20100329 Hamada Add End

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
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * チャートtempフォルダー
	 */
	@PageScope
	public String tmpFolder = "";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * アンケート情報（更新用）
	 */
	@PageScope
	public EnqueteExpDto enqueteDto;

	/**
	 * アンケート共通ロジック
	 */
	public transient EnqueteLogic enqueteLogic;

	/**
	 * アンケート集計ロジック
	 */
	public transient EnqTotalChartLogic enqTotalChartLogic;

	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class initialize() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//設問リスト
		if (this.enqqNoItems == null) {
			this.enqqNoItems = new ArrayList<FormListDto>();
    		List<EnqQuestionExpDto> enqqList = this.enqueteLogic.selEnqQuestionExpList(this.getHansokuUserDto().getCompanyCd(), this.enqNo);
    		for(EnqQuestionExpDto enqqDto : (List<EnqQuestionExpDto>) enqqList){
    			//設問区分（択一回答・複数選択回答）
    			if (HmConst.ENQQ_QKBN_ONE.equals(enqqDto.getEnqqKbn())
    					|| HmConst.ENQQ_QKBN_MULTI.equals(enqqDto.getEnqqKbn()) ) {
    				FormListDto fDto = new FormListDto(enqqDto.getEnqqText(), enqqDto.getEnqqNo().toString());
    				this.enqqNoItems.add(fDto);
    			}
    		}
		}

		if (this.bItemNoItems == null) {
			this.bItemNoItems = new ArrayList<FormListDto>();
    		//アンケート情報の取得
    		this.enqueteDto = this.enqueteLogic.selEnqueteExpById(this.getHansokuUserDto().getCompanyCd(), this.enqNo);
            //年齢
            if (this.enqueteDto.isEnqQageFlg()) {
            	FormListDto fDto = new FormListDto(
            			this.labelHelper.getLabelValue(HmConst.HCD_GENERATION_KBN), HmConst.HCD_GENERATION_KBN);
            	this.bItemNoItems.add(fDto);
            }
            //性別
            if (this.enqueteDto.isEnqQsexFlg()) {
            	FormListDto fDto = new FormListDto(
            			this.labelHelper.getLabelValue(HmConst.HCD_SEX_CD), HmConst.HCD_SEX_CD);
            	this.bItemNoItems.add(fDto);
            }
            //職業
            if (this.enqueteDto.isEnqQjobFlg()) {
            	FormListDto fDto = new FormListDto(
            			this.labelHelper.getLabelValue(HmConst.HCD_JOB_CD), HmConst.HCD_JOB_CD);
            	this.bItemNoItems.add(fDto);
            }
            //都道府県
            if (this.enqueteDto.isEnqQaddFlg()) {
            	FormListDto fDto = new FormListDto(
            			this.labelHelper.getLabelValue(HmConst.HCD_AREA_CD), HmConst.HCD_AREA_CD);
            	this.bItemNoItems.add(fDto);
            }
            //年収
            if (this.enqueteDto.isEnqQincomeFlg()) {
            	FormListDto fDto = new FormListDto(
            			this.labelHelper.getLabelValue(HmConst.HCD_INCOME_KBN), HmConst.HCD_INCOME_KBN);
            	this.bItemNoItems.add(fDto);
            }
            //家族構成
            if (this.enqueteDto.isEnqQfamilyFlg()) {
            	FormListDto fDto = new FormListDto(
            			this.labelHelper.getLabelValue(HmConst.HCD_FAMILY_STRUCT), HmConst.HCD_FAMILY_STRUCT);
            	this.bItemNoItems.add(fDto);
            }
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		return null;
	}




	/**
	 * 集計結果表示
	 */
	public Class doResultCross() throws Exception {

		//設問のテキスト
		String title = "";

		// 20100326 Hamada Add Start
		String qKubun = "";
		// 20100326 Hamada Add End

		List<EnqQuestionExpDto> enqqList = this.enqueteLogic.selEnqQuestionExpList(this.getHansokuUserDto().getCompanyCd(), this.enqNo);

		// 20100326 Hamada Add Start
		for(EnqQuestionExpDto enqqDto : (List<EnqQuestionExpDto>) enqqList){
			//設問区分（択一回答・複数選択回答）
			if (enqqDto.getEnqqNo().equals(Integer.parseInt(this.enqqNo))) {
				if (HmConst.ENQQ_QKBN_ONE.equals(enqqDto.getEnqqKbn())
					|| HmConst.ENQQ_QKBN_MULTI.equals(enqqDto.getEnqqKbn()) ) {
					qKubun = enqqDto.getEnqqKbn();
   					break;
    			}
    		}
    	}
		// 20100326 Hamada Add End

    	for(FormListDto fDto : (List<FormListDto>) enqqNoItems){
    		if (fDto.getValue().equals(this.enqqNo)) {
    			title = fDto.getLabel();
    			break;
    		}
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

		this.enqTotalChartLogic.setChartHeight(400);
		this.enqTotalChartLogic.setChartWidth(700);

		this.crossItems = new ArrayList<CrossListDto>();

		Integer intLoop = 0;
		if (HmConst.ENQQ_QKBN_ONE.equals(qKubun)) {

			List<FormListDto> bItems;
			if (HmConst.HCD_GENERATION_KBN.equals(this.bItemNo)) {
				bItems = this.generationLogic.getFormList(this.hansokuUserDto.getCompanyCd());
			}
			else {
				bItems = this.hmCommonLogic.getFormList(null, this.bItemNo);
			}
			for(FormListDto fDto : (List<FormListDto>) bItems) {
    			CrossListDto crossItemsList = new CrossListDto();


//    			crossItemsList.setenqCrossChartImg(
//						this.enqTotalChartLogic.createCrossChartCircleJpeg(getHansokuUserDto().getCompanyCd(), new Integer(enqqNo),
//						this.bItemNo, title + "(" + this.labelHelper.getLabelValue(this.bItemNo) + "別：" + hDto.getItemName() + ")", this.tmpFolder, true , hDto.getItemCd()));


				crossItemsList.setenqCrossChartImg(
						this.enqTotalChartLogic.createCrossChartCircleJpeg(getHansokuUserDto().getCompanyCd(), new Integer(enqqNo),
						this.bItemNo, "", this.tmpFolder, true , fDto.getValue()));


				crossItemsList.setEnqCrossChartmap(this.enqTotalChartLogic.getChartMapTag());
				this.crossItems.add(crossItemsList);
				this.crossItems.get(intLoop).setEnqqText(title + "<br/>(" + this.labelHelper.getLabelValue(this.bItemNo) + "別：" + fDto.getLabel() + ")");
				intLoop ++;
			}

		} else {
//			this.enqCrossChartImg = this.enqTotalChartLogic.createCrossChartJpeg(getHansokuUserDto().getCompanyCd(), new Integer(enqqNo),
//					this.bItemNo, title, this.tmpFolder, true);
//			this.enqCrossChartmap = this.enqTotalChartLogic.getChartMapTag();
			CrossListDto crossItemsList = new CrossListDto();

//			crossItemsList.setenqCrossChartImg(this.enqCrossChartImg = this.enqTotalChartLogic.createCrossChartJpeg(getHansokuUserDto().getCompanyCd(), new Integer(enqqNo),
//					this.bItemNo, title, this.tmpFolder, true));

			crossItemsList.setenqCrossChartImg(this.enqCrossChartImg = this.enqTotalChartLogic.createCrossChartJpeg(getHansokuUserDto().getCompanyCd(), new Integer(enqqNo),
					this.bItemNo, "", this.tmpFolder, true));


			String bItemNm = this.labelHelper.getLabelValue(this.bItemNo);

			crossItemsList.setEnqCrossChartmap(this.enqTotalChartLogic.getChartMapTag());
			this.crossItems.add(crossItemsList);
			this.crossItems.get(0).setEnqqText(title + "<br/>（" + bItemNm + "別）");
		}
//		this.enqCrossChartmap = this.enqTotalChartLogic.getChartMapTag();
//		this.enqCrossChartName = this.enqTotalChartLogic.getChartMapName();

		this.tableItems = this.enqTotalChartLogic.getCrossTableData(getHansokuUserDto().getCompanyCd(), new Integer(enqqNo), this.bItemNo);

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
	 * 戻る
	 * @return
	 */
	public Class doBackPage() {

		return Hmma01331Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
// 20100329 Hamada Add Start
	/**
	 * @return
	 */
/**
	public String getEnqCrossChartImgSrc() {

		return this.enqCrossChartImg;
	}
**/
	/**
	 * グラフのURLを隠すダイナミックプロパティ
	 * @return
	 */
	public String getEnqCrossChartImgSrc() {

		return "hmma01399.html?printType=" + HmConst.PRINT_TYPE_BINARY + "&dataPath=" + this.enqCrossChartImg;
	}

// 20100329 Hamada Add End
	/**
	 * @return
	 */
	public String getEnqCrossChartImgUsemap() {

		return "#"+this.enqCrossChartName;
	}

	/**
	 * @return
	 */
	public boolean getTableCtrl() {
		boolean blnVar = true;
		/*
		if (this.tableIndex != 0) {
			blnVar = false;
		}
		*/
		return blnVar;
	}

	/**
	 * データの有無
	 *
	 * @return
	 */
	public boolean isDataExist() {

		if (this.tableItems != null && this.tableItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}


/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
// 20100329 Hamada Add Start
/*
	public boolean isChartCreated() {

		return !GrStr.isBlank(this.enqCrossChartImg);
	}
*/
// 20100329 Hamada Add End
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
