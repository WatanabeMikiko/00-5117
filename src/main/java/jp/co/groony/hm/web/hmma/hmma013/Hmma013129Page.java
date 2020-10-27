/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqOneqAnsitemDto;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.EnqueteExpDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * アンケート作成（完了画面）
 * @author ikemoto
 *
 */
public class Hmma013129Page extends Hmma013Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

	/**
	 * アンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo4Param;

	/**
	 * アンケート名
	 * ※半角カナ入力不可
	 */
	@SubapplicationScope
	public String enqName;
	/**
	 * 公開開始日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	public Timestamp enqOpenDate;
	/**
	 * 公開開始時間(HH:mm)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm")
	public Timestamp enqOpenTime;

	/**
	 * 公開開始時間(時)
	 */
	@SubapplicationScope
	public String enqOpenTimeHour;

	/**
	 * 公開開始時間(分)
	 */
	@SubapplicationScope
	public String enqOpenTimeMin;

	/**
	 * 公開終了日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	public Timestamp enqCloseDate;
	/**
	 * 公開終了時間(HH:mm)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm")
	public Timestamp enqCloseTime;

	/**
	 * 公開開始時間(時)
	 */
	@SubapplicationScope
	public String enqCloseTimeHour;

	/**
	 * 公開開始時間(分)
	 */
	@SubapplicationScope
	public String enqCloseTimeMin;

	/**
	 * 公開期間無期限フラグ
	 */
	@SubapplicationScope
	public boolean enqNoTermLimit;
	/**
	 * 備考
	 */
	@SubapplicationScope
	public String enqNote;

	/**
	 * 基本設問フラグ（名前）
	 */
	@SubapplicationScope
	public Boolean nameflg;
	/**
	 * 基本設問フラグ（ニックネーム）
	 */
	@SubapplicationScope
	public Boolean nickflg;
	/**
	 * 基本設問フラグ（電話番号）
	 */
	@SubapplicationScope
	public Boolean telflg;
	/**
	 * 基本設問フラグ（年齢）
	 */
	@SubapplicationScope
	public Boolean ageflg;
	/**
	 * 基本設問フラグ（性別）
	 */
	@SubapplicationScope
	public Boolean sexflg;
	/**
	 * 基本設問フラグ（職業）
	 */
	@SubapplicationScope
	public Boolean jobflg;
	/**
	 * 基本設問フラグ（メルアド）
	 */
	@SubapplicationScope
	public Boolean maddflg;
	/**
	 * 基本設問フラグ（都道府県）
	 */
	@SubapplicationScope
	public Boolean addcdflg;
	/**
	 * 基本設問フラグ（住所）
	 */
	@SubapplicationScope
	public Boolean addflg;
	/**
	 * 基本設問フラグ（年収）
	 */
	@SubapplicationScope
	public Boolean incomeflg;
	/**
	 * 基本設問フラグ（家族構成）
	 */
	@SubapplicationScope
	public Boolean familyflg;

	/**
	 * 設問区分
	 */
	@SubapplicationScope
	public String enqqKbn;
	/**
	 * 設問一覧のIndex
	 */
	@SubapplicationScope
	public int enqQuestionIndex;
	/**
	 * 設問一覧
	 */
	@SubapplicationScope
	public List<EnqQuestionExpDto> enqQuestionItems;
	/**
	 * 設問一覧の項目（順序）
	 */
	@SubapplicationScope
	public Integer enqqDispOrder;
	/**
	 * 設問一覧の項目（設問テキスト）
	 */
	@SubapplicationScope
	public String enqqText;

	/**
	 * 設問一覧の項目（必須フラグ）
	 */
	@SubapplicationScope
	public boolean enqqRequiredFlg;


	/**
	 * アンケート公開タイプ
	 */
	@SubapplicationScope
	public String enqOpenType;

	/**
	 * アンケート公開タイプリスト
	 */
	public List<FormListDto> enqOpenTypeItems;

	/**
	 * アンケート送信対象クライアント
	 */
	@SubapplicationScope
	public String enqSendClient;

	/**
	 * アンケート送信対象クライアントリスト
	 */
	public List<FormListDto> enqSendClientItems;
	/**
	 * テキストリンク
	 */
	@SubapplicationScope
	public String linktext;

	/**
	 * 背景色
	 */
	@SubapplicationScope
	public String bgcolfield;
	/**
	 * フォント色
	 */
	@SubapplicationScope
	public String fontcolfield;
	/**
	 * ボーダー色
	 */
	@SubapplicationScope
	public String bdcolfield;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 選択チェックボックス用フラグ
	 */
	@PageScope
	public boolean selFlg;

	/**
	 * 選択項目リスト
	 * 複数選択回答時に使用
	 */
	@PageScope
	public String enqOneAns;
	/**
	 * 選択項目リスト
	 * 複数選択回答時に使用
	 */
	@PageScope
	public List<EnqOneqAnsitemDto> enqOneAnsItems;
	/**
	 * ダミーのhidden値
	 */
	public int chkDumHide;
	/**
	 * 選択肢内容
	 */
	public String aitemText;
	// 09/05/19 ootsubo 追加 ここまで

	/**
	 * アンケートNo
	 */
	@SubapplicationScope
	public String enqNo;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * アンケートURL（埋め込み）
	 */
	@PageScope
	public String formEnqUrl;
	/**
	 * QRコードURL（埋め込み）
	 */
	@PageScope
	public String formEnqQrUrl;

	/**
	 * アンケートURL（PCリンク）
	 */
	@PageScope
	public String pcEnqUrl;
	/**
	 * QRコードURL（PCリンク）
	 */
	@PageScope
	public String pcEnqQrUrl;

	/**
	 * アンケートURL（モバイルリンク）
	 */
	@PageScope
	public String moEnqUrl;
	/**
	 * QRコードURL（PCリンク）
	 */
	@PageScope
	public String moEnqQrUrl;

	/**
	 * アンケートTBL DTO
	 */
	@SubapplicationScope
	public EnqueteExpDto enqueteExpDto;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public String windowRetPage = "hmma_hmma013_hmma01301";

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01301Logic hmma01301Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma013_hmma01301";

	/**
	 * 画面ロジック
	 */
	public transient Hmma01320Logic hmma01320Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if (!GrStr.isBlank(this.enqNo)) {
			this.enqNo4Param = new Integer(this.enqNo);
		}

		// 送信履歴があるかどうか判断
		this.enqueteExpDto = this.hmma01320Logic.getEnqueteDto( this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param );

    	//アンケート名
    	this.enqName = this.enqueteExpDto.getEnqName();
    	//公開開始日(yyyy/MM/dd)
    	enqOpenDate = this.enqueteExpDto.getEnqOpenDatetime();
    	//公開開始時間(HH:mm)
    	enqOpenTime = this.enqueteExpDto.getEnqOpenDatetime();
    	//公開終了日(yyyy/MM/dd)
    	enqCloseDate = this.enqueteExpDto.getEnqCloseDatetime();
    	//公開終了時間(HH:mm)
    	enqCloseTime = this.enqueteExpDto.getEnqCloseDatetime();
    	//公開無期限
    	this.enqNoTermLimit = this.enqueteExpDto.isEnqNoTermLimit();

		if (GrStr.isBlank(this.enqOpenType)) {
			this.enqOpenType = HmConst.ENQ_OPEN_TYPE_IFRAME;
		}

		HmProp hmProp = new HmProp();
		String hmmaSvurl = hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY);

        // 埋め込み
       	this.formEnqUrl = hmmaSvurl + "enquete/form/?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&enqNo=" + this.enqNo4Param;

    	//PCテキストリンク
       	this.pcEnqUrl = hmmaSvurl + "enquete/link/?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&enqNo=" + this.enqNo4Param + "&newwindow=true";

    	//モバイルテキストリンク
       	this.moEnqUrl = hmmaSvurl + "enquete/mobile/?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&enqNo=" + this.enqNo4Param + "&newwindow=true";

		this.pcEnqQrUrl = hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);
		this.pcEnqQrUrl = this.pcEnqQrUrl + HmConst.COMPANY_FOLDER_NAME + "/"
				+ this.getHansokuUserDto().getCompanyCd() + "/" + HmConst.ENQ_FOLDER_NAME + "/" + this.enqNo4Param + "/" + "pc_" + HmConst.ENQ_QR_FILE_NAME;
		this.moEnqQrUrl = hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);
		this.moEnqQrUrl = this.moEnqQrUrl + HmConst.COMPANY_FOLDER_NAME + "/"
				+ this.getHansokuUserDto().getCompanyCd() + "/" + HmConst.ENQ_FOLDER_NAME + "/" + this.enqNo4Param + "/" + "mo_" + HmConst.ENQ_QR_FILE_NAME;

		//QRコードが無ければ生成
		if (!this.existQrCode(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param)) {
			this.createQrCode(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param);
		}

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo,pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01300() {

		//一覧画面に遷移
		return Hmma01300Page.class;
	}

	/**
	 * 公開期間入力画面遷移
	 * @return
	 */
	public Class doHmma013110() {

		//return Hmma013110Page.class;
		return null;
	}


/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * QRコードURL（PCリンク）
	 * @return
	 */
	public String getpcEnqQrUrlSrc(){

		return this.pcEnqQrUrl;
	}

	/**
	 * QRコードURL（モバイルリンク）
	 * @return
	 */
	public String getmoEnqQrUrlSrc(){

		return this.moEnqQrUrl;
	}

	/**
	 * PCアンケートリンク
	 * @return
	 */
	public String getpcEnqFormHref() throws IOException {

		return this.hmProp.rPropStr("hmma.webapp.view.url") + "hmma/hmma013/hmma01322.html?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&enqNo=" + this.enqNo4Param;
	}

	/**
	 * 携帯アンケートリンク
	 * @return
	 */
	public String getmbEnqFormHref() throws IOException {

		return this.hmProp.rPropStr("hmmb.webapp.view.url") + "hmmb/hmmb013/hmmb01323.html?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&enqNo=" + this.enqNo4Param;
	}


/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 公開開始時間(HH時mm分)
	 */
	@TimestampConverter(pattern="HH時mm分")
	public Timestamp getenqOpenTimeDisp() {
		return this.enqOpenTime;
	}

	/**
	 * 公開終了時間(HH時mm分)
	 */
	@TimestampConverter(pattern="HH時mm分")
	public Timestamp getenqCloseTimeDisp() {
		return this.enqCloseTime;
	}

}
