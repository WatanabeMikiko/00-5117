/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqTemplateDto;
import jp.co.groony.hm.dto.EnqueteDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailSignatureDto;
import jp.co.groony.hm.dto.SendEnqueteDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * アンケート－通知メール配信（編集）
 *
 * ※本画面ではモーダルウインドウの呼び出しを行うため、
 * メンバ変数の多くはサブアプリケーションスコープとなっている。
 *
 * @author T.Anzawa
 *
 */
public class Hmma01313Page extends Hmma013Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * アンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo4Param;

	@SubapplicationScope
	public Integer enqNo;

	/**
	 * アンケートページの埋め込みhtml
	 * またはURL
	 * (01320から引き継ぎ)
	 */
	@SubapplicationScope
	public String htmlCode;
	/**
	 * アンケート通知メール配信情報（更新用）
	 */
	@SubapplicationScope
	public SendEnqueteDto senqDtoForUpd;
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
	 * 送信元メールアドレス
	 */
	@SubapplicationScope
	@Required(target="doHmma01314")
	@Email(target="doHmma01314", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doHmma01314")
	public String senqFromMadd;
	/**
	 * 送信元表示名
	 */
	@SubapplicationScope
	@Required(target="doHmma01314")
	@Length(maximum=100, target="doHmma01314")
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
	@Required(target="doHmma01314")
	public String senqSendKbn;
	/**
	 * タイトル
	 */
	@SubapplicationScope
	@Required(target="doHmma01314")
	@Length(maximum=200, target="doHmma01314")
	public String senqSubject;
	/**
	 * 配信日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd", target="doHmma01314,doExceptionWindow,doIndividualWindow,doHmma01371,doOperationOpenSelTempWindow")
	public Timestamp senqSendDate;

	/**
	 * 配信時間(時)
	 */
	@SubapplicationScope
	@Required(target="doHmma01311")
	public String senqSendTimeHour;

	/**
	 * 配信時間(分)
	 */
	@SubapplicationScope
	@Required(target="doHmma01311")
	public String senqSendTimeMin;

	/**
	 * 配信時間(HH:mm)
	 */
	@SubapplicationScope
	//@TimestampConverter(pattern="HH:mm", target="doHmma01314,doExceptionWindow,doIndividualWindow,doHmma01371")
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm")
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
	@Required(target="doHmma01314")
	@Length(maximum=18000, target="doHmma01314")
	public String senqText;
	/**
	 * フッター
	 */
	@SubapplicationScope
	@Length(maximum=3000, target="doHmma01314")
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
	@Length(maximum=1000, target="doHmma01314")
	public String schKyaKeyWord;

	/**
	 * 署名コード
	 */
	@PageScope
	public Integer senqSignatureCd;
	/**
	 * 署名リスト
	 */
	@PageScope
	public List<FormListDto> senqSignatureCdItems;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * アンケート名
	 */
	@SubapplicationScope
	public String enqName;
	/**
	 * 配信先区分名称
	 */
	@SubapplicationScope
	public String senqTargetKbnName;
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
	@Required(target="doHmma01314")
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


	/**
	 * メルマガテンプレート番号（プルダウン）
	 */
	@SubapplicationScope
	public Integer senqtNoPd;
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

	//アンケートフォームまで戻った時用の編集内容保存
	@SubapplicationScope
	public String backSenqFromMadd;
	@SubapplicationScope
	public String backSenqFromName;
	@SubapplicationScope
	public String backSenqSubject;
	@SubapplicationScope
	public Timestamp backSenqSendDate;
	@SubapplicationScope
	public Timestamp backSenqSendTime;
	@SubapplicationScope
	public String backSenqText;
	@SubapplicationScope
	public String backSenqFooter;
	@SubapplicationScope
	public String backSenqSendKbn ;
	@SubapplicationScope
	public String backSenqTargetKokbn;
	@SubapplicationScope
	public String backSenqTargetTadd;
	@SubapplicationScope
	public String backSenqTargetSex;
	@SubapplicationScope
	public String backSenqTargetArea;
	@SubapplicationScope
	public String backSenqTargetJob;
	@SubapplicationScope
	public String backSenqTargetGene;
	@SubapplicationScope
	public String backSenqTargetKyaKanriGrp;
	@SubapplicationScope
	public String backSchAndor;
	@SubapplicationScope
	public String backSchKyaKeyWord;
	@SubapplicationScope
	public String backEnqName;
	@SubapplicationScope
	public String backSenqTargetKbnName;
	@SubapplicationScope
	public String backSenqTextFormat;
	@SubapplicationScope
	public String backSenqTextText;
	@SubapplicationScope
	public String backSenqFooterText;
	@SubapplicationScope
	public String backSenqTextHtml;
	@SubapplicationScope
	public String backSenqFooterHtml;
	@SubapplicationScope
	public boolean backSenqTargetKbnKokyakuFlg;
	@SubapplicationScope
	public boolean backSenqTargetKbnIndividualFlg;

	/**
	 * 一時メール内容（書式HTML用）
	 */
	@SubapplicationScope
	public String senqTextHtmlBuf;

	/**
	 * 一時フッタ内容（書式HTML用）
	 */
	@SubapplicationScope
	public String senqFooterHtmlBuf;



/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 配信先区分が「顧客に配信」かどうかのフラグ
	 */
	@SubapplicationScope
	public boolean senqTargetKbnKokyakuFlg;
	/**
	 * 配信先区分が「個別指定配信」かどうかのフラグ
	 */
	@SubapplicationScope
	public boolean senqTargetKbnIndividualFlg;

	/**
	 * テンプレート選択画面オープン指示フラグ
	 */
	@PageScope
	public boolean openSelTempWindowFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01313Logic hmma01313Logic;
	/**
	 * 画面ID
	 */
	public static final String PAGE_ID = "hmma_hmma013_hmma01313";
	/**
	 * 通知メール配信（編集確定）画面Viewid
	 */
	private static final String HMMA01314_VIEWID = "hmma01314.html";
	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;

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
		if(null == this.senqDtoForUpd){
			this.senqDtoForUpd = this.enqueteLogic.selSendEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param);
		}

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		if (this.senqDtoForUpd != null) {
			this.enqNo4Winp = this.senqDtoForUpd.getEnqNo();
		}
		//戻りページクラスセット
		this.pageRetClass = HMMA01313_VIEWID;

		//通知メール本文の初期値（雛型）
		if( false == GrFile.getFnameFromUrl( this.previousViewId ).equals( "hmma01359If.html" )
				&& false == GrFile.getFnameFromUrl( this.previousViewId ).equals( "hmma01314.html" )
				&& false == GrFile.getFnameFromUrl( this.previousViewId ).equals( "hmma01313.html" )
				&& false == GrFile.getFnameFromUrl( this.previousViewId ).equals( "hmma01394.html" )
				&& false == GrFile.getFnameFromUrl( this.previousViewId ).equals( "hmma01395.html" )
					&& false == GrFile.getFnameFromUrl( this.previousViewId ).equals( "hmma01360If.html" ) ) {

			//配信リストからテンポラリ配信リストへ登録
			this.hmma01313Logic.regMgTmpIndividual(this.enqNo4Param, this.getHansokuUserDto().getCompanyCd(),
					this.getHansokuUserDto().getHaUserId(), this.request.getRequestedSessionId());

		}


		//2010/04/09 ikemoto アンケートのウイザード化により公開の種類に関係なくメールを作成することにしたので
		//メール本文内のリンクはPC、モバイルの両方を表示する
		HmProp hmProp = new HmProp();
		String hmSvurl = hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY);
		this.htmlCode =
			hmSvurl
			+ "enquete/link/"
			+ "?companyCd=" + this.getHansokuUserDto().getCompanyCd()
			+ "&enqNo=" + this.enqNo4Param
			+ "&secRepKey={repkey}"
			+ " （PC用）"
			+ "\n\n"
			+ hmSvurl
			+ "enquete/mobile/"
			+ "?companyCd=" + this.getHansokuUserDto().getCompanyCd()
			+ "&enqNo=" + this.enqNo4Param
			+ "&secRepKey={repkey}"
			+ " （モバイル用）";

		//配信設定（アドレス区分）リストの設定
		if(null == this.senqTargetTaddItems) this.senqTargetTaddItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_TARGET_KBN);
		//配信設定（顧客区分）リストの設定
		if(null == this.senqTargetKokbnItems) this.senqTargetKokbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_KOKYAKU_KBN);
		//配信設定（性別）リストの設定
		if(null == this.senqTargetSexItems) this.senqTargetSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);
		//配信設定（エリア）リストの設定
		if(null == this.senqTargetAreaItems) this.senqTargetAreaItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//配信設定（職業）リストの設定
		if(null == this.senqTargetJobItems) this.senqTargetJobItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_JOB_CD);
		//配信設定（年代）リストの設定
		if(null == this.senqTargetGeneItems) this.senqTargetGeneItems = this.generationLogic.getFormList(this.hansokuUserDto.getCompanyCd());
		//配信設定（顧客グループ）リストの設定
		if(null == this.senqTargetKyaKanriGrpItems) this.senqTargetKyaKanriGrpItems = this.hmKokyakuKanriGroupLogic.getKyaKanrilGrpFormList( this.hansokuUserDto.getCompanyCd() );

		//配信時間（時）リストの設定
		if(null == this.senqSendTimeHourItems) this.senqSendTimeHourItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEND_HOUR_CD);
		//配信時間（時）リストの設定
		if(null == this.senqSendTimeMinItems) this.senqSendTimeMinItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEND_MIN_CD);

		//画面情報の初期設定
    	//アンケートフォームまで戻った時用の編集内容保存
		if (!GrStr.isBlank(this.backSenqSendKbn)) {
        	this.senqFromMadd = this.backSenqFromMadd;
        	this.senqFromName = this.backSenqFromName;
        	this.senqSubject = this.backSenqSubject;
        	this.senqSendDate = this.backSenqSendDate;
        	this.senqSendTime = this.backSenqSendTime;
        	this.senqText = this.backSenqText;
        	this.senqFooter = this.backSenqFooter;
        	this.senqSendKbn = this.backSenqSendKbn;
        	this.senqTargetKokbn = this.backSenqTargetKokbn;
        	this.senqTargetTadd = this.backSenqTargetTadd;
        	this.senqTargetSex = this.backSenqTargetSex;
        	this.senqTargetArea = this.backSenqTargetArea;
        	this.senqTargetJob = this.backSenqTargetJob;
        	this.senqTargetGene = this.backSenqTargetGene;
        	this.senqTargetKyaKanriGrp = this.backSenqTargetKyaKanriGrp;
        	this.enqName = this.backEnqName;
        	this.senqTargetKbnName = this.backSenqTargetKbnName;
        	this.senqTextFormat = this.backSenqTextFormat;
        	this.senqTextText = this.backSenqTextText;
        	this.senqFooterText = this.backSenqFooterText;
        	this.senqTextHtml = this.backSenqTextHtml;
        	this.senqFooterHtml = this.backSenqFooterHtml;
        	this.senqTargetKbnKokyakuFlg = this.backSenqTargetKbnKokyakuFlg;
        	this.senqTargetKbnIndividualFlg = this.backSenqTargetKbnIndividualFlg;
		//if(GrStr.isBlank(this.senqSubject) || GrFile.getFnameFromUrl(this.previousViewId).equals(HMMA01314_VIEWID)){
		//2010/02/08 ike アンケートフォームへ戻り再度、この画面へ遷移した場合に編集したメール本文が元に戻るので
		//初期化の条件を配信区分がNULLの場合に変更
		} else if (GrStr.isBlank(this.senqSendKbn) && this.senqDtoForUpd != null) {
			this.setInitPageInfo();
		}

		//2010/05/20 ikemoto アンケートウイザードを途中で終わらせてメール配信データが無い場合は初期値を設定
		if (this.senqDtoForUpd == null) {
    		this.senqTextFormat = HmConst.SMG_SEND_FORMAT_TEXT;
        	this.senqTargetKbnIndividualFlg = true;

			//配信先区分の初期化
    		this.senqTargetKokbn = HmConst.SENQ_TARGETKBN_INDIVIDUAL;

			//配信日時区分の初期設定
			if(null == this.senqSendKbn) this.senqSendKbn = HmConst.SENQ_SEND_KBN_NONDELAY;	//今すぐ配信

			//配信日、配信時刻の初期設定
			if(null == this.senqSendDate || null == this.senqSendTime){
				Integer rangeMinute = this.hmCommonLogic.getIntegerParam(this.getHansokuUserDto().getCompanyCd(), null, "senq.sendtime.range");
				Timestamp time = GrDate.dateToTimestamp(GrDate.addMinute(GrDate.getSysDate(), rangeMinute.intValue()));	//現在時刻+X分
				this.senqSendDate = time;
				this.senqSendTime = time;
			}
			//通知メール本文の初期値（雛型）
			if( false == GrFile.getFnameFromUrl( this.previousViewId ).equals( "hmma01359If.html" )
					&& false == GrFile.getFnameFromUrl( this.previousViewId ).equals( "hmma01394.html" )
					&& false == GrFile.getFnameFromUrl( this.previousViewId ).equals( "hmma01395.html" )
					&& false == GrFile.getFnameFromUrl( this.previousViewId ).equals( "hmma01360If.html" ) ) {

				this.senqText = this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, "senq.mail.text");

				if (GrStr.isBlank(this.htmlCode)) {
                    this.htmlCode = HmConst.HM_LOGIN_ROOT_PROPKEY + "enquete/link/?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&enqNo=" + this.enqNo4Param + "&secRepKey={repkey} （PC用）";
                    this.htmlCode += "\n\n";
                    this.htmlCode += HmConst.HM_LOGIN_ROOT_PROPKEY + "enquete/mobile/?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&enqNo=" + this.enqNo4Param + "&secRepKey={repkey} （モバイル用）";
				}
				this.senqText = this.senqText.replace( "{0}", this.htmlCode );
	    		this.senqTextText = this.senqText;
	    		this.senqTextHtml = this.senqText.replace("\r\n", "\n");
	    		this.senqTextHtml = this.senqText.replace("\n", "<br/>");

	    		try {
					String hmmaSvurl = hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY);
					int staIdxPc = senqTextHtml.indexOf( hmmaSvurl + "enquete/link" );
					int endIdxPc = senqTextHtml.indexOf( "（PC用）" );
					if( ( 0 <= staIdxPc && 0 <= endIdxPc )
							&& staIdxPc < endIdxPc
							&& endIdxPc <= senqTextHtml.length() ) {
						String target = senqTextHtml.substring( staIdxPc, endIdxPc-1 );
						senqTextHtml = senqTextHtml.replace( target, "<a href='" + target + "' target='_blank'>" + target + "</a>");
					}
					int staIdxMobile = senqTextHtml.indexOf( hmmaSvurl + "enquete/mobile" );
					int endIdxMobile = senqTextHtml.indexOf( "（モバイル用）" );
					if( ( 0 <= staIdxMobile && 0 <= endIdxMobile )
							&& staIdxMobile < endIdxMobile
							&& endIdxMobile <= senqTextHtml.length() ) {
						String target = senqTextHtml.substring( staIdxMobile, endIdxMobile-1 );
						senqTextHtml = senqTextHtml.replace( target, "<a href='" + target + "' target='_blank'>" + target + "</a>");
					}
				} catch( Exception e ) {
					// 特に何もしない。
				}
			}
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

    	//署名の一覧を返す
    	this.senqSignatureCdItems = hmma01313Logic.getSenqSignatureDtoList(this.hansokuUserDto.getCompanyCd());

		//テンプレートの挿入
		if( null != this.refEnqtDto ) {
			this.setEnqtInfo();
		}


		return null;
	}

	/**
	 * テンプレート挿入処理
	 *
	 */
	private void setEnqtInfo() throws IOException {

		// テンプレ番号
		//this.refEnqtNo = this.refEnqtDto.getEnqtNo();

		// 件名
		this.senqSubject = GrStr.isBlank( this.refEnqtDto.getEnqtTitle() ) == true ? "" : this.refEnqtDto.getEnqtTitle();
		// 本文
		this.senqText = GrStr.isBlank( this.refEnqtDto.getEnqtText() ) == true ? "" : this.refEnqtDto.getEnqtText();
		// 署名
		this.senqFooter = GrStr.isBlank( this.refEnqtDto.getEnqtFooter() ) == true ? "" : this.refEnqtDto.getEnqtFooter();

		// メール形式毎の設定
		this.senqTextFormat = this.refEnqtDto.getEnqtTextFormat();
		// テキストの画面表示
		if( true == HmConst.SMG_SEND_FORMAT_TEXT.equals( this.senqTextFormat) ) {
			//アンケートURLの埋め込み
			if (!GrStr.isBlank(this.htmlCode)) {
    			while(this.senqText.indexOf("{enq_url}") > 0) {
    				this.senqText = this.senqText.replace("{enq_url}", this.htmlCode);
    			}
			} else {
   				this.senqText = this.senqText.replaceAll("\\{enq_url\\}", "");
			}
			//2010/07/26 ikemoto 追記はしない。常に上書き
			//if( false == this.saveAlreadyInputBody ) {
				this.senqTextText = this.senqText;
				this.senqFooterText = this.senqFooter;
			/*
			} else {
				String body = true == GrStr.isBlank( this.senqTextText ) ? "" : this.senqTextText;
				this.senqTextText = this.senqText + "\r\n\r\n" + body;

				String footer = true == GrStr.isBlank( this.senqFooterText ) ? "" : this.senqFooterText;
				this.senqFooterText = this.senqFooter + "\r\n\r\n" + footer;
			}
			*/
		} else {
			//画像ファイルのコピー
			this.enqueteLogic.copyTenplateFile(getHansokuUserDto().getCompanyCd(), this.enqNo4Param, this.refEnqtDto.getEnqtNo());
			//URLの書き換え
			this.senqText = this.enqueteLogic.reWriteUrl(this.enqNo4Param, this.senqText);
			this.senqFooter = this.enqueteLogic.reWriteUrl(this.enqNo4Param, this.senqFooter);

			//アンケートURLの埋め込み
			if (!GrStr.isBlank(this.htmlCode)) {
				while(this.senqText.indexOf("{enq_url}") > 0) {
					String[] htmlCodes = this.htmlCode.split("\n");
					String aTags = "";
					for (int i = 0; i < htmlCodes.length; i++) {
            			int s = htmlCodes[i].indexOf(" ");
            			if (s > 0) {
            				String pcOrMobile = htmlCodes[i].substring(s, htmlCodes[i].length());
            				String enqUrl = htmlCodes[i].substring(0, s);
            				aTags += "<a href='" + enqUrl + "' target='_blank'>" + enqUrl + "</a>" + pcOrMobile + "<br/><br/>";
            			}
					}
					aTags = aTags.substring(0, aTags.length()-10);
    				//<a href="http://localhost:8080/enquete/form/?enqNo=262&amp;secRepKey={repkey}&amp;bgColor=FFFFFF&amp;fontColor=000000&amp;bdColor=000000" target="_blank">http://localhost:8080/enquete/form/?enqNo=262&amp;secRepKey={repkey}&amp;bgColor=FFFFFF&amp;fontColor=000000&amp;bdColor=000000</a> （PC用）<
    				this.senqText = this.senqText.replace("{enq_url}", aTags);
				}
			} else {
   				this.senqText = this.senqText.replaceAll("\\{enq_url\\}", "");
			}

			//2010/07/26 ikemoto 追記はしない。常に上書き
			//if( false == this.saveAlreadyInputBody ) {
				this.senqTextHtml = this.senqText;
				this.senqFooterHtml = this.senqFooter;
			/*
			} else {
				String body = true == GrStr.isBlank( this.senqTextHtml ) ? "" : this.senqTextHtml;
				this.senqTextHtml = this.senqText + "<br/><br/>" + body;

				String footer = true == GrStr.isBlank( this.senqFooterHtml ) ? "" : this.senqFooterHtml;
				this.senqFooterHtml = this.senqFooter + "<br/><br/>" + footer;
			}
			*/
		}
		/*
		// 添付ファイル
		String mptAttachPath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +			// company
			hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.MAIL_FOLDER_NAME + File.separator +				// mail
			HmConst.MPT_FOLDER_NAME + File.separator +				// mpt
			this.refMptDto.getMptNo() + File.separator;
		if( null != this.refMptDto.getMptImage() ) {
			List<String> attachList =
				Arrays.asList( this.refMptDto.getMptImage().split(",") );
			this.setAttachFile( mptAttachPath, attachList );
		}
		*/
		this.refEnqtDto = null;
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

	/**
	 * メール画像アップロード(htmlメール対応)
	 * @return
	 */
	public void doAddAttachFileHtmlImg() throws IOException {

		if( null != this.attachFileHtmlImg ) {

			//添付フォルダがなければ生成
			if (GrStr.isBlank(this.enqTempDir)) {
				this.enqTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}
			// ファイル名
			//配信メルマガ添付画像テンポラリフォルダに画像をアップロード
			this.attachFileHtmlImgUrl = this.hmma01313Logic.uploadHtmlImage2Senqtmp(this.attachFileHtmlImg, this.enqTempDir, this.hansokuUserDto);
			this.attachFileHtmlImgFlg = true;
			this.attachFileHtmlImgFlgOffsetTop = true;

    		//htmlで使用している画像の合計サイズチェック
    		String buf = this.hmCommonLogic.getStrParam(null, null, "html.mail.total.image.size");
    		long limSizeNum = new Long(buf.substring(0, buf.indexOf("-")));
    		String limSizeStr = buf.substring(buf.indexOf("-")+1, buf.length());
    		List<String> fList = this.hmCommonLogic.getFilePathFromHtmlImg(this.senqText + this.senqFooter);

    		long fSize = 0;
        	for(String fpath : (List<String>) fList) {
        		File f = new File(fpath);
        		if (f != null) {
        			fSize += f.length();
        		}
        	}
    		if (fSize > limSizeNum) {
    			this.attachFileHtmlImgUrl = "";
    			this.attachFileHtmlImgFlg = false;
    			this.attachFileHtmlImgFlgOffsetTop = false;	//フラグ戻さないと画像にスクロールされる
    			Object[] args = { "アンケート通知本文", limSizeStr };
    			throw new SRuntimeException("Eapp0035",args);
    		}
		}
		this.senqTextFormat = "0";

		this.attachFileHtmlImg = null;
	}

	/**
	 * 画面情報の初期設定
	 * @throws IOException
	 */
	public void setInitPageInfo() throws IOException{

		//画面入力情報の初期設定
		this.senqFromMadd = this.senqDtoForUpd.getSenqFromMadd();
		this.senqFromName = this.senqDtoForUpd.getSenqFromName();
		this.senqSubject = this.senqDtoForUpd.getSenqSubject();
		this.senqSendDate = this.senqDtoForUpd.getSenqSendDatetime();
		this.senqSendTime = this.senqDtoForUpd.getSenqSendDatetime();
		this.senqText = this.senqDtoForUpd.getSenqText();
		this.senqFooter = this.senqDtoForUpd.getSenqFooter();
		this.senqSendKbn = this.senqDtoForUpd.getSenqSendKbn();
		this.senqTargetKokbn = this.senqDtoForUpd.getSenqTargetKokbn();
		this.senqTargetTadd = this.senqDtoForUpd.getSenqTargetTadd();
		this.senqTargetSex = this.senqDtoForUpd.getSenqTargetSex();
		this.senqTargetArea = this.senqDtoForUpd.getSenqTargetArea();
		this.senqTargetJob = this.senqDtoForUpd.getSenqTargetJob();
		this.senqTargetGene = this.senqDtoForUpd.getSenqTargetGene();
		this.senqTargetKyaKanriGrp = this.senqDtoForUpd.getSenqTargetKyaKanriGrp() == null ? null : this.senqDtoForUpd.getSenqTargetKyaKanriGrp().toString();

		//画面表示情報の設定
		this.enqName = this.enqueteLogic.selEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.senqDtoForUpd.getEnqNo()).getEnqName();
		this.senqTargetKbnName = this.senqDtoForUpd.getSenqTargetKbnName();
		this.senqTextFormat = this.senqDtoForUpd.getSenqTextFormat();

		//終了時間の表示
		if (this.senqSendTime != null) {
			this.senqSendTimeHour = GrDate.timestampToStr(this.senqSendTime, "HH");
			this.senqSendTimeMin = GrDate.timestampToStr(this.senqSendTime, "mm");
		}

		//テキストの画面表示
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.senqTextFormat)) {
    		this.senqTextText = this.senqText;
    		this.senqFooterText = this.senqFooter;
		} else {
        	this.senqTextHtml = this.senqText;
        	this.senqFooterHtml = this.senqFooter;
		}

		//画面制御情報の設定
		if(HmConst.SENQ_TARGETKBN_KOKYAKU.equals(this.senqDtoForUpd.getSenqTargetKbn())){
			this.senqTargetKbnKokyakuFlg = true;
			this.senqTargetKbnIndividualFlg = false;
		}else if(HmConst.SENQ_TARGETKBN_INDIVIDUAL.equals(this.senqDtoForUpd.getSenqTargetKbn())){
			this.senqTargetKbnKokyakuFlg = false;
			this.senqTargetKbnIndividualFlg = true;
		}else{
			throw new SRuntimeException("Eapp0015");
		}
	}

	/**
	 * 配信取消ボタン処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo," +
				"pageNum01300,sortType01300,pageLimit01300")
	public Class doCancel() {

		//取消処理
		this.hmma01313Logic.doCancel(this.senqDtoForUpd);

		//一覧画面に遷移
		return Hmma01300Page.class;
	}

	/**
	 * 画面入力情報をアンケート通知メール配信情報（更新用）に設定
	 */
	private void setSenqDtoForUpd() {

		this.senqDtoForUpd.setSenqTargetKokbn(this.senqTargetKokbn);
		this.senqDtoForUpd.setSenqTargetTadd(this.senqTargetTadd);
		this.senqDtoForUpd.setSenqTargetSex(this.senqTargetSex);
		this.senqDtoForUpd.setSenqTargetArea(this.senqTargetArea);
		this.senqDtoForUpd.setSenqTargetJob(this.senqTargetJob);
		this.senqDtoForUpd.setSenqTargetGene(this.senqTargetGene);
		this.senqDtoForUpd.setSenqTargetKyaKanriGrp( this.senqTargetKyaKanriGrp == null ? null : Integer.valueOf( this.senqTargetKyaKanriGrp ) );
		this.senqDtoForUpd.setSenqSubject(this.senqSubject);
		this.senqDtoForUpd.setSenqFooter(this.senqFooter);
		this.senqDtoForUpd.setSenqFromMadd(this.senqFromMadd);
		this.senqDtoForUpd.setSenqFromName(this.senqFromName);
		this.senqDtoForUpd.setSenqTextFormat(this.senqTextFormat);
		this.senqDtoForUpd.setSenqText(this.senqText);
		this.senqDtoForUpd.setSenqSendKbn(this.senqSendKbn);

		if(HmConst.SENQ_SEND_KBN_NONDELAY.equals(this.senqSendKbn)){
			//ここではNULLクリアしないで残しておく。
		}else if(HmConst.SENQ_SEND_KBN_TIMER.equals(this.senqSendKbn)){
			this.senqDtoForUpd.setSenqSendDatetime(GrDate.combineDateTime(this.senqSendDate, this.senqSendTime, "SECOND"));
		}
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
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
	 * 編集確認画面遷移
	 * @return
	 * @throws IOException
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"enqNo4Param,senqDtoForUpd," +
				"schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo," +
				"pageNum01300,sortType01300,pageLimit01300," +
				"senqTextFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,senqTextText,senqTextHtml,senqTextHtmlBuf,senqFooterText,senqFooterHtml,senqFooterHtmlBuf,senqTextFormat," +
				"enqTempDir,schAndor,schKyaKeyWord,enqOpenType,enqSendClient,bgcolfield,fontcolfield,bdcolfield," +
				"senqTargetKokbn,senqTargetSex,senqTargetArea,senqTargetJob,senqTargetGene,senqTargetTadd,senqTargetKyaKanriGrp," +
				"senqSendKbn")
	public Class doHmma01314() throws IOException {

		senqTextHtmlBuf = senqTextHtml;
		senqFooterHtmlBuf = senqFooterHtml;

		this.senqSendTimeStr = GrDate.timestampToStr( this.senqSendTime, "HH:mm" );

		if(null == this.senqDtoForUpd){
			this.senqDtoForUpd = this.enqueteLogic.selSendEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param);
		}

		//終了時間の生成
		if (!GrStr.isBlank(this.senqSendTimeHour) && !GrStr.isBlank(this.senqSendTimeMin)) {
			this.senqSendTime = GrDate.strToTimestamp("1970-01-01 " + this.senqSendTimeHour + ":" + this.senqSendTimeMin + ":00", "yyyy-MM-dd HH:mm:ss");
		}

		EnqueteDto enqEDto = this.enqueteLogic.selEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param);

		//現時点で公開終了なら編集不可
		if(0 < GrDate.getSysTimestamp().compareTo(enqEDto.getEnqCloseDatetime())){
			throw new SRuntimeException("Eapp1132");
		}

		//配信日、配信時間のバリデーション
		if(HmConst.SENQ_SEND_KBN_TIMER.equals(this.senqSendKbn)){
			//配信日・配信時間の必須バリデーション
			boolean requiredFlg = false;
			if(null == this.senqSendDate){
				//配信日未設定
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma01313Form:senqSendDate", "Wapp1132");
	    		requiredFlg = true;
			}
			if(null == this.senqSendTime){
				//配信時間未設定
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma01313Form:senqSendTime", "Wapp1133");
	    		requiredFlg = true;
			}

			if(requiredFlg) return null;	//必須バリデーションに引っかかったのでリターン

			//配信日時が「現在日時+X分」以内かチェック
			Integer minute;
			final Timestamp senqSendDatetime = GrDate.combineDateTime(this.senqSendDate, this.senqSendTime, "SECOND");
			if(null != (minute = this.hmma01313Logic.chkSendDateTime(senqSendDatetime, this.getHansokuUserDto()))){
				//警告メッセージを設定して自画面遷移。
				List<Object> olist = new ArrayList<Object>();
				olist.add(minute);
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma01313Form:senqSendDate", "Wapp1134", olist.toArray());
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma01313Form:senqSendTime", "");
				return null;
			}

			//配信日時が公開終了日時より前かチェック
			if(0 < senqSendDatetime.compareTo(enqEDto.getEnqCloseDatetime())){
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma01313Form:senqSendDate", "Eapp1133");
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma01313Form:senqSendTime", "");
				return null;
			}
		}

		//HTMLの場合、画像ファイルがアップロードされているかチェック
		if (HmConst.MG_FORMAT_HTML.equals(senqTextFormat)) {

			this.senqTextHtml = this.senqText;
			this.senqFooterHtml = this.senqFooter;

    		if (!this.hmCommonLogic.isExistHtmlImg(this.senqText+this.senqFooter)) {
    			FacesMessageUtil.addInfoMessage("Eapp0041");
    			return null;
    		}
		}

		//画面入力情報をアンケート通知メール配信情報（更新用）に設定
		if (this.senqDtoForUpd == null) {
			this.senqDtoForUpd = new SendEnqueteDto();
			this.senqDtoForUpd.setCompanyCd(this.hansokuUserDto.getCompanyCd());
			this.senqDtoForUpd.setEnqNo(this.enqNo4Param);
			this.senqDtoForUpd.setSenqTargetKbn(this.senqTargetKokbn);
		}
		this.setSenqDtoForUpd();

		return Hmma01314Page.class;
	}

	/**
	 * 戻る
	 * @return
	 * @throws IOException
	 */
	public Class doHmma01312() throws IOException {

    	//アンケートフォームまで戻った時用の編集内容保存
    	this.backSenqFromMadd = this.senqFromMadd;
    	this.backSenqFromName = this.senqFromName;
    	this.backSenqSubject = this.senqSubject;
    	this.backSenqSendDate = this.senqSendDate;
    	this.backSenqSendTime = this.senqSendTime;
    	this.backSenqText = this.senqText;
    	this.backSenqFooter = this.senqFooter;
    	this.backSenqSendKbn = this.senqSendKbn;
    	this.backSenqTargetKokbn = this.senqTargetKokbn;
    	this.backSenqTargetTadd = this.senqTargetTadd;
    	this.backSenqTargetSex = this.senqTargetSex;
    	this.backSenqTargetArea = this.senqTargetArea;
    	this.backSenqTargetJob = this.senqTargetJob;
    	this.backSenqTargetGene = this.senqTargetGene;
    	this.backSenqTargetKyaKanriGrp = this.senqTargetKyaKanriGrp;
    	this.backEnqName = this.enqName;
    	this.backSenqTargetKbnName = this.senqTargetKbnName;
    	this.backSenqTextFormat = this.senqTextFormat;
    	this.backSenqTextText = this.senqTextText;
    	this.backSenqFooterText = this.senqFooterText;
    	this.backSenqTextHtml = this.senqTextHtml;
    	this.backSenqFooterHtml = this.senqFooterHtml;
    	this.backSenqTargetKbnKokyakuFlg = this.senqTargetKbnKokyakuFlg;
    	this.backSenqTargetKbnIndividualFlg = this.senqTargetKbnIndividualFlg;

		return Hmma01312Page.class;
	}

	/**
	 * テンプレート一覧画面へ遷移
	 *
	 * @return
	 */
	public Class doHmma01394() {

		//テンプレート一覧画面に遷移
		return Hmma01394Page.class;
	}

	/*
	 * 署名リストからの選択で署名の更新
	 * @return
	 * @throws IOException
	 */
	public Class doChangeSignature() throws IOException {

		MailSignatureDto dto = hmma01313Logic.getSenqSignatureDto(this.hansokuUserDto.getCompanyCd(), this.senqSignatureCd);

    	//テキスト
    	if ("1".equals(this.senqTextFormat)) {
		    senqFooterText = dto.getSigText();
    	}	else {
		    senqFooterHtml = dto.getSigText().replaceAll("\n", "<br/>");
		    senqFooterHtml = dto.getSigText().replaceAll("\r\n", "<br/>");
    	}

		return null;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo," +
				"pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01300() {

		//一覧画面に遷移
		return Hmma01300Page.class;
	}

	/**
	 * 個別指定配信顧客ウインドウの呼び出し
	 * @return
	 */
	public Class doIndividualWindow() {

		senqTextHtmlBuf = senqTextHtml;
		senqFooterHtmlBuf = senqFooterHtml;

		this.senqSendTimeStr = GrDate.timestampToStr( this.senqSendTime, "HH:mm" );
		this.windowRetPage = "hmma_hmma013_hmma01313";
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
	 * 空submit
	 * @return
	 */
	public Class doEmptySubmit() {
		return null;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 編集確定画面へボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma01314Disabled() throws IOException{

		if(null == this.senqDtoForUpd){
			this.senqDtoForUpd = this.enqueteLogic.selSendEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param);
		}

		if(HmConst.SENQ_SEND_KBN_TIMER.equals(this.senqDtoForUpd.getSenqSendKbn()) &&
			HmConst.SENQ_SEND_STS_EXPECTED.equals(this.senqDtoForUpd.getSenqSendStatus())){
			//配信区分が「日時指定配信」で配信ステータスが「配信予定」
			return false;
		}else{
			return true;
		}
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
