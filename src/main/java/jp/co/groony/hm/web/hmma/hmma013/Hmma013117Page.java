/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.EnqTemplateDto;
import jp.co.groony.hm.dto.EnqueteDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * アンケート－通知メール配信（入力）
 *
 * ※本画面ではモーダルウインドウの呼び出しを行うため、
 * メンバ変数の多くはサブアプリケーションスコープとなっている。
 *
 * @author T.Anzawa
 *
 */
public class Hmma013117Page extends Hmma013Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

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
	 * アンケート公開タイプリスト
	 */
	public List<FormListDto> enqOpenTypeItems;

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
	 * 一覧からの遷移ならばtrue
	 *
	 */
	@SubapplicationScope
	public boolean fromListFlg;

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * アンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo4Param;
	/**
	 * 戻り先ページクラス
	 */
	@SubapplicationScope
	public String pageRetClass;

	/**
	 * テンプレートDTO
	 * ※子画面から受け取る
	 */
	@SubapplicationScope
	public EnqTemplateDto refEnqtDto;

	/**
	 * テンプレート挿入時に
	 * 既に入力されている本文を残すかどうかの判断フラグ
	 */
	@SubapplicationScope
	public boolean saveAlreadyInputBody;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 配信先区分
	 */
	@SubapplicationScope
	public String senqTargetKbn;
	/**
	 * 送信元メールアドレス
	 */
	@SubapplicationScope
	public String senqFromMadd;
	/**
	 * 送信元表示名
	 */
	@SubapplicationScope
	public String senqFromName;
	/**
	 * アドレス区分
	 */
	@SubapplicationScope
	public String senqTargetTadd;
	/**
	 * 配信設定（顧客区分）
	 */
	@SubapplicationScope
	public String senqTargetKokbn;
	/**
	 * 配信設定（性別）
	 */
	@SubapplicationScope
	public String senqTargetSex;
	/**
	 * 配信設定（エリア）
	 */
	@SubapplicationScope
	public String senqTargetArea;
	/**
	 * 配信設定（職業）
	 */
	@SubapplicationScope
	public String senqTargetJob;
	/**
	 * 配信設定（年代）
	 */
	@SubapplicationScope
	public String senqTargetGene;
	/**
	 * 配信日時区分（ラジオボタン）
	 */
	@SubapplicationScope
	@Required(target="doHmma013118,doHmma013110,doHmma013112,doHmma013113,doHmma013117")
	public String senqSendKbn;
	/**
	 * タイトル
	 */
	@SubapplicationScope
	public String senqSubject;
	/**
	 * 配信日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd", target="doHmma013118,doHmma013110,doHmma013112,doHmma013113,doHmma013117")
	public Timestamp senqSendDate;

	/**
	 * 配信時間(時)
	 */
	@SubapplicationScope
	@Required(target="doHmma013118,doHmma013110,doHmma013112,doHmma013113,doHmma013117")
	public String senqSendTimeHour;

	/**
	 * 配信時間(分)
	 */
	@SubapplicationScope
	@Required(target="doHmma013118,doHmma013110,doHmma013112,doHmma013113,doHmma013117")
	public String senqSendTimeMin;

	/**
	 * 配信時間(HH:mm)
	 */
	@SubapplicationScope
	//@TimestampConverter(pattern="HH:mm", target="doHmma01311,doExceptionWindow,doIndividualWindow,doHmma01371")
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm" ,target="doHmma013118,doHmma013110,doHmma013112,doHmma013113,doHmma013117")
	public Timestamp senqSendTime;
	/**
	 * 配信時間(HH:mm)String
	 */
	@SubapplicationScope
	public String senqSendTimeStr;
	/**
	 * メール本文
	 */
	@SubapplicationScope
	public String senqText;
	/**
	 * 署名
	 */
	@SubapplicationScope
	public String senqFooter;

	/**
	 * 顧客グループコード
	 */
	@SubapplicationScope
	public String senqTargetKyaKanriGrp;
	/**
	 * 顧客グループリスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetKyaKanriGrpItems;

	/**
	 * ANDまたはOR
	 */
	@SubapplicationScope
	public String schAndor;

	/**
	 * キーワード
	 */
	@SubapplicationScope
	public String schKyaKeyWord;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 配信設定（アドレス区分）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetTaddItems;
	/**
	 * 配信設定（顧客区分）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetKokbnItems;
	/**
	 * 配信設定（性別）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetSexItems;
	/**
	 * 配信設定（エリア）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetAreaItems;
	/**
	 * 配信設定（職業）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetJobItems;
	/**
	 * 配信設定（年代）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetGeneItems;
	/**
	 * 配信除外者登録人数
	 */
	@PageScope
	public Integer senqExceptKokyakuCnt;
	/**
	 * 個別指定人数
	 */
	@PageScope
	public Integer senqIndividualKokyakuCnt;

	/**
	 * 書式区分（ラジオボタン）
	 */
	@SubapplicationScope
	public String senqTextFormat;

	/**
	 * メール画像
	 */
	@PageScope
	public UploadedFile attachFileHtmlImg;

	/**
	 * メール画像アップロードURL
	 */
	@SubapplicationScope
	public String attachFileHtmlImgUrl;

	/**
	 * メール画像アップロード有無
	 */
	@SubapplicationScope
	public boolean attachFileHtmlImgFlg = false;

	/**
	 * メール画像アップロード有無（ロード後ページ内移動用フラグ）
	 */
	@PageScope
	public boolean attachFileHtmlImgFlgOffsetTop = false;

	/**
	 * 一時メール内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String senqTextText;

	/**
	 * 一時メール内容（書式HTML用）
	 */
	@SubapplicationScope
	public String senqTextHtml;

	/**
	 * 一時フッター内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String senqFooterText;

	/**
	 * 一時フッター内容（書式HTML用）
	 */
	@SubapplicationScope
	public String senqFooterHtml;

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String enqTempDir;

	/**
	 * 配信時間(時)
	 */
	@SubapplicationScope
	public List<FormListDto> senqSendTimeHourItems;

	/**
	 * 配信時間(分)
	 */
	@SubapplicationScope
	public List<FormListDto> senqSendTimeMinItems;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public String windowRetPage;
	/**
	 * 個別指定顧客ウインドウに渡すアンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo4Winp;
	/**
	 * アンケートページの埋め込みhtml
	 * またはURL
	 * (01320から引き継ぎ)
	 */
	@SubapplicationScope
	public String htmlCode;
	/**
	 * アンケート公開タイプ
	 * (01320から引き継ぎ)
	 */
	@SubapplicationScope
	public String enqOpenType;
	/**
	 * アンケート送信対象クライアント
	 * (01320から引き継ぎ)
	 */
	@SubapplicationScope
	public String enqSendClient;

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

	/**
	 * 本文作成方法
	 */
	@SubapplicationScope
	public String mgTextMethod;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * テンプレート選択画面オープン指示フラグ
	 */
	@PageScope
	public boolean openSelTempWindowFlg;

	/**
	 * 「2. 送信元情報の入力」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan2Flg = false;
	/**
	 * 「3. 本文の作成」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan3Flg = false;
	/**
	 * 「4. 配信日時の入力」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan4Flg = false;
	/**
	 * 「5. 登録内容の確認」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan5Flg = false;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma013CommonLogic hmma013CommonLogic;
	/**
	 * 画面ID
	 */
	public static final String PAGE_ID = "hmma_hmma013_hmma01310";
	/**
	 * 作成確認画面Viewid
	 */
	private static final String HMMA01311_VIEWID = "hmma01311.html";
	/**
	 * 署名選択画面Viewid
	 */
	private static final String HMMA01371_VIEWID = "hmma01371.html";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * ※サブウインドウから戻ったときもコールされます。
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面入力パラメータチェック
		//if(null == this.enqNo4Param) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}


		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		this.senqIndividualKokyakuCnt = this.enqueteLogic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());
		/*
		//テンプレートの挿入
		if( null != this.refEnqtDto ) {
			this.setEnqtInfo();
		}
		*/

        //前画面での情報が入力されていればリンクを有効にする
    	//「2. 送信元情報の入力」のリンクを有効にするか否か
        if (this.enqNo4Param != null
        		&& this.senqFromMadd != null && this.senqFromName != null) {
        	this.pan2Flg = true;
        } else {
        	this.pan2Flg = false;
        }
    	//「3. 本文の作成」のリンクを有効にするか否か
        if (this.pan2Flg && this.senqFromMadd != null && this.senqFromName != null) {
        	this.pan3Flg = true;
        } else {
        	this.pan3Flg = false;
        }
    	//「4. 配信日時の入力」のリンクを有効にするか否か
        if (this.pan3Flg && this.mgTextMethod != null
        		&& this.senqTextFormat != null && this.senqSubject != null && this.senqText != null
        		&& this.senqSendKbn != null) {
        	this.pan4Flg = true;
        } else {
        	this.pan4Flg = false;
        }
    	//「5. 登録内容の確認」のリンクを有効にするか否か
        if (this.pan4Flg && this.senqSendKbn != null) {
        	this.pan5Flg = true;
        } else {
        	this.pan5Flg = false;
        }

		this.enqNo4Winp = this.enqNo4Param;

		//配信時間（時）リストの設定
		if(null == this.senqSendTimeHourItems) this.senqSendTimeHourItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEND_HOUR_CD);
		//配信時間（時）リストの設定
		if(null == this.senqSendTimeMinItems) this.senqSendTimeMinItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEND_MIN_CD);

		//アンケート名
		if(GrStr.isBlank(this.enqName)){
			this.enqName = this.enqueteLogic.selEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param).getEnqName();
		}

		// 作成確認画面・署名選択画面からの戻る時でなければ各種初期設定を行う
		//if( false == GrFile.getFnameFromUrl( this.previousViewId ).equals( HMMA01311_VIEWID )
		//		&& false == GrFile.getFnameFromUrl( this.previousViewId ).equals( HMMA01371_VIEWID ) ) {
		//2010/02/08 ike アンケートフォームへ戻り再度、この画面へ遷移した場合に編集したメール本文が元に戻るので
		//初期化の条件を配信区分がNULLの場合に変更
		if (GrStr.isBlank(this.senqSendKbn)) {
			//配信先区分の初期化
			if(null == this.senqTargetKbn) this.senqTargetKbn = HmConst.SENQ_TARGETKBN_INDIVIDUAL;

			//配信日時区分の初期設定
			if(null == this.senqSendKbn) this.senqSendKbn = HmConst.SENQ_SEND_KBN_NONDELAY;	//今すぐ配信

			//配信日、配信時刻の初期設定
			if(null == this.senqSendDate || null == this.senqSendTime){
				Integer rangeMinute = this.hmCommonLogic.getIntegerParam(this.getHansokuUserDto().getCompanyCd(), null, "senq.sendtime.range");
				Timestamp time = GrDate.dateToTimestamp(GrDate.addMinute(GrDate.getSysDate(), rangeMinute.intValue()));	//現在時刻+X分
				this.senqSendDate = time;
				this.senqSendTime = time;
			}
		}

		if( GrStr.isBlank(this.senqTextFormat) )this.senqTextFormat = HmConst.SENQ_SEND_FORMAT_TEXT;

		return null;
	}

	/**
	 * アップロード画像のソース(htmlメール対応)
	 * @return
	 * @throws IOException
	 */
	public String getAttachFileHtmlImgUrlSrc() throws IOException{
		if (GrStr.isBlank(this.attachFileHtmlImgUrl)) {
			return "";
		} else {
			return this.attachFileHtmlImgUrl;
		}
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 作成確認画面遷移
	 * @return
	 * @throws IOException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=
		"enqNo4Param,senqTargetKbn," +
		"senqFromMadd,senqFromName,senqTargetTadd,senqTargetKokbn,senqTargetSex,senqTargetArea,senqTargetJob,senqTargetGene,senqTargetKyaKanriGrp," +
		"senqSendKbn,senqSubject,senqSendDate,senqSendTime,senqText,senqFooter,senqTextText,senqFooterText,senqTextHtml,senqFooterHtml," +
		"schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo," +
		"pageNum01300,sortType01300,pageLimit01300," +
		"enqOpenType,enqSendClient,senqTextFormat,enqTempDir,schAndor,schKyaKeyWord,bgcolfield,fontcolfield,bdcolfield," +
		"senqSendTimeHour,senqSendTimeMin")
	public Class doHmma01311() throws IOException {

		EnqueteDto enqEDto = this.enqueteLogic.selEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param);

		//公開終了なら不可
		if(0 < GrDate.getSysTimestamp().compareTo(enqEDto.getEnqCloseDatetime())){
			FacesMessageUtil.addWarnMessage("Eapp1132");
			return null;
		}

		//終了時間の生成
		if (!GrStr.isBlank(this.senqSendTimeHour) && !GrStr.isBlank(this.senqSendTimeMin)) {
			this.senqSendTime = GrDate.strToTimestamp("1970-01-01 " + this.senqSendTimeHour + ":" + this.senqSendTimeMin + ":00", "yyyy-MM-dd HH:mm:ss");
		}

		//配信日、配信時間のバリデーション
		if(HmConst.SENQ_SEND_KBN_TIMER.equals(this.senqSendKbn)){
			//配信日・配信時間の必須バリデーション
			boolean requiredFlg = false;
			if(null == this.senqSendDate){
				//配信日未設定
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma01310Form:senqSendDate", "Wapp1132");
	    		requiredFlg = true;
			}
			if(null == this.senqSendTime){
				//配信時間未設定
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma01310Form:senqSendTime", "Wapp1133");
	    		requiredFlg = true;
			}

			if(requiredFlg) return null;	//必須バリデーションに引っかかったのでリターン

			//配信日時が「現在日時+X分」以内かチェック
			Integer minute;
			final Timestamp senqSendDatetime = GrDate.combineDateTime(this.senqSendDate, this.senqSendTime, "SECOND");
			if(null != (minute = this.hmma013CommonLogic.chkSendDateTime(senqSendDatetime, this.getHansokuUserDto()))){
				//警告メッセージを設定して自画面遷移。
				List<Object> olist = new ArrayList<Object>();
				olist.add(minute);
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma01310Form:senqSendDate", "Wapp1134", olist.toArray());
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma01310Form:senqSendTime", "");
				return null;
			}

			//配信日時が公開終了日時より前かチェック
			if(!enqNoTermLimit && 0 < senqSendDatetime.compareTo(enqEDto.getEnqCloseDatetime())){
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma01310Form:senqSendDate", "Eapp1133");
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma01310Form:senqSendTime", "");
				return null;
			}
		}

		if( HmConst.SENQ_SEND_FORMAT_TEXT.equals(this.senqTextFormat)){
			//テキストメールセット
			this.senqText = this.senqTextText;
			this.senqFooter = this.senqFooterText;
		}else{
			//htmlメールセット
			this.senqText = this.senqTextHtml;
			this.senqFooter = this.senqFooterHtml;
		}


		return Hmma01311Page.class;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo,pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01300()throws IOException {

		if( !GrStr.isBlank(this.enqTempDir) ){
			//一時添付フォルダー削除
			GrFile.del( this.enqTempPath( this.hansokuUserDto.getCompanyCd() ,this.enqTempDir) );
		}
		//一覧画面に遷移
		return Hmma01300Page.class;
	}

	/**
	 * 署名選択画面遷移
	 * @return
	 */
	public Class doHmma01371() {

		// 署名選択画面に遷移
		this.senqSendTimeStr = GrDate.timestampToStr( this.senqSendTime, "HH:mm" );
		return Hmma01371Page.class;
	}

	/**
	 * 公開日付の入力チェック
	 *
	 */
	private boolean openDateChecker() {

		Timestamp enqCloseDatetime = GrDate.combineDateTime(this.enqCloseDate, this.enqCloseTime, "SECOND");
		//公開終了なら不可
		if(0 < GrDate.getSysTimestamp().compareTo(enqCloseDatetime)){
			throw new SRuntimeException("Eapp1132");
		}

		//終了時間の生成
		if (!GrStr.isBlank(this.senqSendTimeHour) && !GrStr.isBlank(this.senqSendTimeMin)) {
			this.senqSendTime = GrDate.strToTimestamp("1970-01-01 " + this.senqSendTimeHour + ":" + this.senqSendTimeMin + ":00", "yyyy-MM-dd HH:mm:ss");
		}

		//配信日、配信時間のバリデーション
		if(HmConst.SENQ_SEND_KBN_TIMER.equals(this.senqSendKbn)){
			//配信日・配信時間の必須バリデーション
			boolean requiredFlg = false;
			if(null == this.senqSendDate){
				//配信日未設定
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma01310Form:senqSendDate", "Wapp1132");
	    		requiredFlg = true;
			}
			if(null == this.senqSendTime){
				//配信時間未設定
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma01310Form:senqSendTime", "Wapp1133");
	    		requiredFlg = true;
			}

			if(requiredFlg) return false;	//必須バリデーションに引っかかったのでリターン

			//配信日時が「現在日時+X分」以内かチェック
			Integer minute;
			final Timestamp senqSendDatetime = GrDate.combineDateTime(this.senqSendDate, this.senqSendTime, "SECOND");
			if(null != (minute = this.hmma013CommonLogic.chkSendDateTime(senqSendDatetime, this.getHansokuUserDto()))){
				//警告メッセージを設定して自画面遷移。
				List<Object> olist = new ArrayList<Object>();
				olist.add(minute);
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma01310Form:senqSendDate", "Wapp1134", olist.toArray());
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma01310Form:senqSendTime", "");
				return false;
			}

			//配信日時が公開終了日時より前かチェック
			if(!enqNoTermLimit && 0 < senqSendDatetime.compareTo(enqCloseDatetime)){
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma01310Form:senqSendDate", "Eapp1133");
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma01310Form:senqSendTime", "");
				return false;
			}
		}

		return true;
	}

	/**
	 * 確認画面遷移
	 * @return
	 */
	public Class doHmma013118() {

		//公開日付の入力チェック
		if (!openDateChecker()) {
			return null;
		}
		// 確認画面に遷移
		return Hmma013118Page.class;
	}

	/**
	 * 確認画面遷移
	 * @return
	 */
	public Class doHmma013116() {

		// 確認画面に遷移
		return Hmma013116Page.class;
	}

	/**
	 * 個別指定ウインドウの呼び出し
	 * @return
	 */
	public Class doIndividualWindow() {

		this.windowRetPage = "hmma_hmma013_hmma01310";
		this.senqSendTimeStr = GrDate.timestampToStr( this.senqSendTime, "HH:mm" );
		return Hmma01360IfPage.class;
	}

	/**
	 * テンプレート選択画面オープン指示
	 *
	 */
	public void doOperationOpenSelTempWindow() {
		this.openSelTempWindowFlg = true;
	}

	/**
	 * 配信対象の選択画面へ遷移
	 */
	public Class doHmma013110() {

		//公開日付の入力チェック
		if (!openDateChecker()) {
			return null;
		}

		return Hmma013110Page.class;
	}

	/**
	 * 送信元情報の入力画面へ遷移
	 */
	public Class doHmma013112() {

		//公開日付の入力チェック
		if (!openDateChecker()) {
			return null;
		}

		return Hmma013112Page.class;
	}

	/**
	 * 本文の作成画面へ遷移
	 */
	public Class doHmma013113() {

		//公開日付の入力チェック
		if (!openDateChecker()) {
			return null;
		}

		return Hmma013113Page.class;
	}

	/**
	 * 配信日時の入力画面へ遷移
	 */
	public Class doHmma013117() {

		//公開日付の入力チェック
		if (!openDateChecker()) {
			return null;
		}

		return Hmma013117Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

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

	/**
	 * step4と5の矢印画像
	 * @return　
	 */
	public String getstep4to5ImgSrc() {

        if (this.pan4Flg && this.pan5Flg) {
        	return "../../../img/hmma/step/step_on_end.gif";
        } else {
        	return "../../../img/hmma/step/step_on_off_.gif";
        }
	}

	/**
	 * step5のパン屑クラス
	 * @return　
	 */
	public String getstep5PanClass() {

        if (this.pan5Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}

	/**
	 * アンケート作成タブのClass
	 * @return　
	 */
	public String getcreateEnqTabClass() {
		if (this.fromListFlg) {
			return "off";
		} else {
			return "stay";
		}
	}
}
