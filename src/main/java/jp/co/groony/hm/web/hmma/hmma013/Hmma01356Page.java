/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.EnqueteExpDto;
import jp.co.groony.hm.logic.EnqueteLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * アンケートレポートウインドウ
 *
 * @author h.ikemoto
 *
 */
public class Hmma01356Page extends Hmma013Page {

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
	 * 表題
	 */
	@SubapplicationScope
	public String etoTitle;

	/**
	 * 作成日
	 */
	@SubapplicationScope
	@DateTimeConverter(target="doPdfPrint")
	public Timestamp etoCreateDate;

	/**
	 * 作成者
	 */
	@PageScope
	public String etoCreator;

	/**
	 * 単純集計設問リストのインデックス
	 */
	@PageScope
	public int simpleEnqqIndex;

	/**
	 * 単純集計設問リスト
	 */
	@SubapplicationScope
	public List<EnqQuestionTotalDto> simpleEnqqItems;

	/**
	 * 設問の選択
	 */
	@PageScope
	public boolean checkFlg;

	/**
	 * メルマガ一覧項目（チェックボックスダミー）
	 */
	@PageScope
	public String dummyChk;

	/**
	 * 設問の内容
	 *
	 */
	@PageScope
	public String enqqText;

	/**
	 * クロス集計設問リストのインデックス
	 */
	@PageScope
	public int crossEnqqIndex;

	/**
	 * クロス集計設問リスト
	 */
	@SubapplicationScope
	public List<EnqQuestionTotalDto> crossEnqqItems;

	/**
	 * 基本設問フラグ（年齢）
	 */
	public boolean enqQageFlg;

	/**
	 * 基本設問フラグ（性別）
	 */
	public boolean enqQsexFlg;

	/**
	 * 基本設問フラグ（職業）
	 */
	public boolean enqQjobFlg;

	/**
	 * 基本設問フラグ（都道府県コード）
	 */
	public boolean enqQaddFlg;

	/**
	 * 基本設問フラグ（年収）
	 */
	public boolean enqQincomeFlg;

	/**
	 * 基本設問フラグ（家族構成）
	 */
	public boolean enqQfamilyFlg;

	/**
	 * フリー回答リストのインデックス
	 */
	@PageScope
	public int freeEnqqIndex;

	/**
	 * フリー回答リスト
	 */
	@SubapplicationScope
	public List<EnqQuestionTotalDto> freeEnqqItems;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * ユーザデータURL
	 */
	@PageScope
	public String hmDataUrl = "";


/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * pdfのプリント時にtrue、画面のonroadでpdfを表示する
	 */
	@PageScope
	public boolean pdfPrintFlg = false;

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
	 * チャートtempフォルダー
	 */
	@PageScope
	public String tmpFolder = "";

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
	 * 画面ロジック
	 */
	public transient Hmma01356Logic hmma01356Logic;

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

		this.pdfPrintFlg = false;

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}


		//画面入力パラメータチェック
		if(null == this.enqNo){
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}

		//アンケート情報の取得
		this.enqueteDto = this.enqueteLogic.selEnqueteExpById(this.getHansokuUserDto().getCompanyCd(), this.enqNo);

		if (this.simpleEnqqItems == null && this.crossEnqqItems == null && this.freeEnqqItems == null) {

    		//アンケート設問拡張リストの取得
    		this.simpleEnqqItems = new ArrayList<EnqQuestionTotalDto>();
    		this.crossEnqqItems = new ArrayList<EnqQuestionTotalDto>();
    		this.freeEnqqItems = new ArrayList<EnqQuestionTotalDto>();

    		List<EnqQuestionExpDto> enqqList = this.enqueteLogic.selEnqQuestionExpList(this.getHansokuUserDto().getCompanyCd(), this.enqNo);
    		for(EnqQuestionExpDto enqqDto : (List<EnqQuestionExpDto>) enqqList){
    			EnqQuestionTotalDto etoDto = new EnqQuestionTotalDto();

    			etoDto.setCompanyCd(enqqDto.getCompanyCd());
    			etoDto.setEnqNo(enqqDto.getEnqNo());
    			etoDto.setEnqqKbn(enqqDto.getEnqqKbn());
    			etoDto.setEnqqNo(enqqDto.getEnqqNo());
    			etoDto.setEnqqText(enqqDto.getEnqqText());
    			etoDto.setCheckFlg(true);

    			//設問区分（択一回答・複数選択回答）
    			if (HmConst.ENQQ_QKBN_ONE.equals(etoDto.getEnqqKbn())
    					|| HmConst.ENQQ_QKBN_MULTI.equals(etoDto.getEnqqKbn())) {
            		this.simpleEnqqItems.add(etoDto);

        			EnqQuestionTotalDto crossDto = new EnqQuestionTotalDto();
        			crossDto.setCompanyCd(enqqDto.getCompanyCd());
        			crossDto.setEnqNo(enqqDto.getEnqNo());
        			crossDto.setEnqqKbn(enqqDto.getEnqqKbn());
        			crossDto.setEnqqNo(enqqDto.getEnqqNo());
        			crossDto.setEnqqText(enqqDto.getEnqqText());
        			crossDto.setCheckFlg(true);
                	crossDto.setEnqQageFlg( this.enqueteDto.isEnqQageFlg() );
                	crossDto.setEnqQsexFlg( this.enqueteDto.isEnqQsexFlg() );
                	crossDto.setEnqQjobFlg( this.enqueteDto.isEnqQjobFlg() );
                	crossDto.setEnqQaddFlg( this.enqueteDto.isEnqQaddFlg() );
                	crossDto.setEnqQincomeFlg( this.enqueteDto.isEnqQincomeFlg() );
                	crossDto.setEnqQfamilyFlg( this.enqueteDto.isEnqQfamilyFlg() );
            		this.crossEnqqItems.add(crossDto);
    			//設問区分（フリー回答）
    			} else if (HmConst.ENQQ_QKBN_FREE.equals(etoDto.getEnqqKbn())) {
    				this.freeEnqqItems.add(etoDto);
    			}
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

		return null;
	}

	/**
	 * PDF印刷
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doPdfPrint() throws Exception {
//
//		this.pdfPrintFlg = false;
//
//		//tmpフォルダの削除
//		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
//			HmConst.ENQ_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
//		GrFile.del(dir);
//
//		hmma01356Logic.createPdf(this);
//
		// フラグ変更 20110222 shimajiri
		this.pdfPrintFlg = true;

//		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/**
	 * アンケート分析画面へ
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="enqNo")
	public Class dohmma01331() {
		return Hmma01331Page.class;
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

		//アンケート情報の取得
		this.enqueteDto = this.enqueteLogic.selEnqueteExpById(this.getHansokuUserDto().getCompanyCd(), this.enqNo);

		//画面表示情報
		this.enqName = this.enqueteDto.getEnqName();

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
	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSimpleEnqqrowStyleClass() {
		return (this.simpleEnqqIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getCrossEnqqrowStyleClass() {
		return (this.crossEnqqIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getFreeEnqqrowStyleClass() {
		return (this.freeEnqqIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}


	/**
	 * 単純集計リストの有無
	 */
	public boolean isSimpleEnqq() {
		if (this.simpleEnqqItems != null && this.simpleEnqqItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	public Class doHmma01357() {
		return Hmma01357Page.class;
	}

	/**
	 * クロス集計リストの有無
	 */
	public boolean isCrossEnqq() {
		if (this.crossEnqqItems != null && this.crossEnqqItems.size() > 0) {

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

		} else {
			return false;
		}
	}

	/**
	 * フリー回答リストの有無
	 */
	public boolean isFreeEnqq() {
		if (this.freeEnqqItems != null && this.freeEnqqItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 基本設問フラグ（年齢）の有無
	 */
	public boolean isEnqQage() {
		if (this.enqueteDto != null) {
			return this.enqueteDto.isEnqQageFlg();
		} else {
			return false;
		}
	}

	/**
	 * 基本設問フラグ（性別）の有無
	 */
	public boolean isEnqQsex() {
		if (this.enqueteDto != null) {
			return this.enqueteDto.isEnqQsexFlg();
		} else {
			return false;
		}
	}

	/**
	 * 基本設問フラグ（職業）の有無
	 */
	public boolean isEnqQjob() {
		if (this.enqueteDto != null) {
			return this.enqueteDto.isEnqQjobFlg();
		} else {
			return false;
		}
	}

	/**
	 * 基本設問フラグ（都道府県コード）の有無
	 */
	public boolean isEnqQadd() {
		if (this.enqueteDto != null) {
			return this.enqueteDto.isEnqQaddFlg();
		} else {
			return false;
		}
	}

	/**
	 * 基本設問フラグ（年収）の有無
	 */
	public boolean isEnqQincome() {
		if (this.enqueteDto != null) {
			return this.enqueteDto.isEnqQincomeFlg();
		} else {
			return false;
		}
	}

	/**
	 * 基本設問フラグ（家族構成）の有無
	 */
	public boolean isEnqQfamily() {
		if (this.enqueteDto != null) {
			return this.enqueteDto.isEnqQfamilyFlg();
		} else {
			return false;
		}
	}

}
