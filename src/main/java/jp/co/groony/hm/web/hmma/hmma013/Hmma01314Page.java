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

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.SendEnqueteDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * アンケート－通知メール配信（編集確定）
 * @author T.Anzawa
 *
 */
public class Hmma01314Page extends Hmma013Page {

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
	 * アンケート通知メール配信情報（更新用）
	 */
	@SubapplicationScope
	public SendEnqueteDto senqDtoForUpd;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * テスト送信先メールアドレス
	 */
	@PageScope
	@Required(target="doSendTest")
	@Email(target="doSendTest", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	public String sendTestMadd;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * アンケート名
	 */
	@PageScope
	public String enqName;
	/**
	 * アドレス区分名称
	 */
	@PageScope
	public String senqTargetTaddName;
	/**
	 * 配信先区分名称
	 */
	@PageScope
	public String senqTargetKbnName;
	/**
	 * 配信先（顧客区分）名称
	 */
	@PageScope
	public String senqTargetKokbnName;
	/**
	 * 配信先（性別）名称
	 */
	@PageScope
	public String senqTargetSexName;
	/**
	 * 配信先（エリア）名称
	 */
	@PageScope
	public String senqTargetAreaName;
	/**
	 * 配信先（職業）名称
	 */
	@PageScope
	public String senqTargetJobName;
	/**
	 * 配信先（年代）名称
	 */
	@PageScope
	public String senqTargetGeneName;
	/**
	 * 配信先（顧客グループ）名称
	 */
	@PageScope
	public String senqTargetKyaKanriGrpName;
	/**
	 * 配信区分名称
	 */
	@PageScope
	public String senqSendKbnName;
	/**
	 * 個別指定顧客登録人数
	 */
	@PageScope
	public Integer senqIndividualKokyakuCnt;
	/**
	 * 送信元メールアドレス
	 */
	@PageScope
	public String senqFromMadd;
	/**
	 * 送信元表示名
	 */
	@PageScope
	public String senqFromName;
	/**
	 * タイトル
	 * ※半角カナ入力不可
	 */
	@PageScope
	public String senqSubject;
	/**
	 * 配信日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日")
	public Timestamp senqSendDate;
	/**
	 * 配信時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH時mm分")
	public Timestamp senqSendTime;
	/**
	 * 配信時間(HH:mm)String
	 */
	@SubapplicationScope
	public String senqSendTimeStr;
	/**
	 * メール本文
	 */
	@PageScope
	public String senqText;
	/**
	 * フッター
	 */
	@PageScope
	public String senqFooter;

//--------htmlメール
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
	public boolean attachFileHtmlImgFlg;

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
	 * HTMLで使用している画像ファイルの物理パス
	 */
	@PageScope
	public List<String> htmlImgFileList;

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String enqTempDir;

	/**
	 * ANDまたはOR
	 */
	@PageScope
	public boolean schAndorFlg;

	/**
	 * キーワード
	 */
	@PageScope
	public boolean schKyaKeyWordFlg;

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

	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public String windowRetPage;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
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
	 * 顧客グループコード
	 */
	@SubapplicationScope
	public String senqTargetKyaKanriGrp;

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
	@PageScope
	public boolean senqTargetKbnKokyakuFlg;
	/**
	 * 配信先区分が「個別指定配信」かどうかのフラグ
	 */
	@PageScope
	public boolean senqTargetKbnIndividualFlg;
	/**
	 * 配信日時区分が「日時指定配信」かどうかのフラグ
	 */
	@PageScope
	public boolean senqSendDatetimeTimerFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01314Logic hmma01314Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma013_hmma01314";
	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;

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

		if(null == this.senqDtoForUpd){
			this.senqDtoForUpd = this.enqueteLogic.selSendEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param);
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

		//画面表示情報の設定
		this.setInitPageInfo();

		return null;
	}

	/**
	 * 画面情報の初期設定
	 * @throws IOException
	 */
	public void setInitPageInfo() throws IOException{

		if(null == this.senqDtoForUpd){
			this.senqDtoForUpd = this.enqueteLogic.selSendEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param);
		}

		//画面表示情報の設定
		this.enqName = this.enqueteLogic.selEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.senqDtoForUpd.getEnqNo()).getEnqName();
		this.senqFromMadd = this.senqDtoForUpd.getSenqFromMadd();
		this.senqFromName = this.senqDtoForUpd.getSenqFromName();
		this.senqSubject = this.senqDtoForUpd.getSenqSubject();
		this.senqSendDate = this.senqDtoForUpd.getSenqSendDatetime();
		this.senqSendTime = this.senqDtoForUpd.getSenqSendDatetime();
		this.senqText = this.senqDtoForUpd.getSenqText();
		this.senqFooter = this.senqDtoForUpd.getSenqFooter();
		this.senqSendKbnName = this.hmCommonLogic.getItemName(HmConst.HCD_SENQ_SEND_KBN, this.senqDtoForUpd.getSenqSendKbn());
		this.senqTargetKbnName = this.senqDtoForUpd.getSenqTargetKbnName();
		this.senqTargetKokbnName = this.hmCommonLogic.getItemName(HmConst.HCD_KOKYAKU_KBN, this.senqDtoForUpd.getSenqTargetKokbn());
		if(null == this.senqTargetKokbnName) this.senqTargetKokbnName = "指定なし";
		this.senqTargetSexName = this.hmCommonLogic.getItemName(HmConst.HCD_SEX_CD, this.senqDtoForUpd.getSenqTargetSex());
		if(null == this.senqTargetSexName) this.senqTargetSexName = "指定なし";
		this.senqTargetAreaName = this.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, this.senqDtoForUpd.getSenqTargetArea());
		if(null == this.senqTargetAreaName) this.senqTargetAreaName = "指定なし";
		this.senqTargetJobName = this.hmCommonLogic.getItemName(HmConst.HCD_JOB_CD, this.senqDtoForUpd.getSenqTargetJob());
		if(null == this.senqTargetJobName) this.senqTargetJobName = "指定なし";
		this.senqTargetGeneName = this.generationLogic.getGenerationName(this.hansokuUserDto.getCompanyCd(), this.senqDtoForUpd.getSenqTargetGene());
		if(null == this.senqTargetGeneName) this.senqTargetGeneName = "指定なし";
		this.senqTargetTaddName = this.hmCommonLogic.getItemName(HmConst.HCD_TARGET_KBN, this.senqDtoForUpd.getSenqTargetTadd());
		if(null == this.senqTargetTaddName) this.senqTargetTaddName = "指定なし";
		if( null != this.senqDtoForUpd.getSenqTargetKyaKanriGrp() ) {
			KokyakuKanriGroupDto kokyakuKanriGroupDto =
				this.hmKokyakuKanriGroupLogic.getKyaKanrilGrp( Integer.valueOf( this.senqDtoForUpd.getSenqTargetKyaKanriGrp() ) );
			if( null == kokyakuKanriGroupDto ) {
				this.senqTargetKyaKanriGrpName = "指定なし";
			} else {
				this.senqTargetKyaKanriGrpName = kokyakuKanriGroupDto.getKokyakuGroupName();
				if(null == this.senqTargetKyaKanriGrpName) {
					this.senqTargetKyaKanriGrpName = "指定なし";
				}
			}
		} else {
			this.senqTargetKyaKanriGrpName = "指定なし";
		}

		//キーワード
		this.schAndor = this.senqDtoForUpd.getSenqTargetKeywordAndOr();
		this.schKyaKeyWord = this.senqDtoForUpd.getSenqTargetKeyword();
		if ("AND".equals(this.schAndor)) {
			this.schAndorFlg = true;
		} else {
			this.schAndorFlg = false;
		}
		if (GrStr.isBlank(this.schKyaKeyWord)) {
			schKyaKeyWordFlg = false;
		} else {
			schKyaKeyWordFlg = true;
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

		//個別指定配信顧客数の設定
		this.senqIndividualKokyakuCnt = this.enqueteLogic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());

		//配信日時区分が「日時指定配信」かどうかのフラグ設定
		if(HmConst.SENQ_SEND_KBN_TIMER.equals(this.senqDtoForUpd.getSenqSendKbn())){
			this.senqSendDatetimeTimerFlg = true;
		}else{
			this.senqSendDatetimeTimerFlg = false;
		}

	}

	/**
	 * 更新
	 * @throws IOException
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo," +
				"pageNum01300,sortType01300,pageLimit01300")
	public Class doSenqUpdate() throws IOException{

		if(null == this.senqDtoForUpd){
			// senqDtoForUpdがnullの場合、全ての項目を設定し直す。
			this.senqDtoForUpd = this.enqueteLogic.selSendEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param);
			this.setSenqDtoForUpd();
		}

		//公開終了なら編集不可
		if(0 < GrDate.getSysTimestamp().compareTo(this.enqueteLogic.selEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.senqDtoForUpd.getEnqNo()).getEnqCloseDatetime())){
			throw new SRuntimeException("Eapp1132");
		}

		//配信日時のチェック
		if(HmConst.SENQ_SEND_KBN_TIMER.equals(this.senqDtoForUpd.getSenqSendKbn())){
			Integer minute;
			final Timestamp senqSendDatetime = GrDate.combineDateTime(this.senqSendDate, this.senqSendTime, "SECOND");
			if(null != (minute = this.hmma01314Logic.chkSendDateTime(senqSendDatetime, this.getHansokuUserDto()))){
				//配信日時が「現在日時+X分」以内であれば、警告メッセージを設定して自画面遷移。
				List<Object> olist = new ArrayList<Object>();
				olist.add(minute);
				FacesMessageUtil.addInfoMessage("Wapp1134", olist.toArray());
				return null;
			}
		}

		if (GrStr.isBlank(this.senqFooter)) { this.senqFooter = ""; }
		if (GrStr.isBlank(this.senqFooterHtmlBuf)) { this.senqFooterHtmlBuf = ""; }
		if (HmConst.SMG_SEND_FORMAT_HTML.equals(this.senqTextFormat)) {
			this.senqText = this.senqTextHtmlBuf;
			this.senqFooter = this.senqFooterHtmlBuf;
		}
		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		this.senqText = this.senqText.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.senqText = this.senqText.replace("\\", "/");
		this.senqFooter = this.senqFooter.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.senqFooter = this.senqFooter.replace("\\", "/");

		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + this.enqTempDir + "/";
		String destStr = this.senqDtoForUpd.getEnqNo() + "/";
		this.senqText = this.senqText.replace(srcStr, destStr);
		this.senqFooter = this.senqFooter.replace(srcStr, destStr);

		//イメージフォルダのパス
		String destDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.COMPANY_FOLDER_NAME + File.separator +
		this.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.ENQ_FOLDER_NAME + File.separator +
		this.senqDtoForUpd.getEnqNo() + File.separator +
		HmConst.ENQ_SENQ_FOLDER_NAME + File.separator;

		if( !GrStr.isBlank(this.enqTempDir) ){
			String enqTempPath = this.enqTempPath(this.getHansokuUserDto().getCompanyCd(), this.enqTempDir );
			//フォルダ移動
			GrFile.moveDirectory(enqTempPath + File.separator +
					HmConst.ENQ_SENQ_FOLDER_NAME + File.separator, destDir);
			//一時添付フォルダー削除
			GrFile.del( enqTempPath );
		}

		//HTMLで未使用のファイルを削除
		this.hmCommonLogic.deleteNoUseHtmlImgFile(this.senqText + this.senqFooter, destDir);

		//登録変更処理
		this.hmma01314Logic.updateSendEnquete(this);

		//一覧画面に遷移
		return Hmma01300Page.class;
	}

	/**
	 * テストメール送信
	 * @throws IOException
	 */
	public Class doSendTest() throws IOException{

		//HTML内のファイルパスを取得
		this.htmlImgFileList = hmCommonLogic.getFilePathFromHtmlImg(this.senqText + this.senqFooter);
		//送信
		this.hmma01314Logic.sendTestMail(this);

		//正常送信完了メッセージ
		FacesMessageUtil.addInfoMessage("Iapp1131");

		return null;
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
		this.senqDtoForUpd.setSenqTargetKeywordAndOr(this.schAndor);
		this.senqDtoForUpd.setSenqTargetKeyword(this.schKyaKeyWord);

		if(HmConst.SENQ_SEND_KBN_NONDELAY.equals(this.senqSendKbn)){
			//ここではNULLクリアしないで残しておく。
		}else if(HmConst.SENQ_SEND_KBN_TIMER.equals(this.senqSendKbn)){
			this.senqDtoForUpd.setSenqSendDatetime(GrDate.combineDateTime(this.senqSendDate, this.senqSendTime, "SECOND"));
		}
	}


	/**
	 * 個別指定ウインドウの呼び出し
	 * @return
	 */

	public Class doIndividualWindow() {

		this.windowRetPage = "hmma_hmma013_hmma01314";
		return Hmma01362Page.class;
	}
/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * アンケート編集配信画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"enqNo4Param,senqDtoForUpd," +
				"schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo," +
				"pageNum01300,sortType01300,pageLimit01300," +
				"senqTextFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,senqTextText,senqTextHtml,senqTextHtmlBuf,senqFooterText,senqFooterHtml,senqFooterHtmlBuf," +
				"enqTempDir,schAndor,schKyaKeyWord,enqOpenType,enqSendClient,bgcolfield,fontcolfield,bdcolfield")
	public Class doHmma01313() {

		senqTextHtml = senqTextHtmlBuf;
		senqFooterHtml = senqFooterHtmlBuf;

		if( false == GrStr.isBlank( this.senqSendTimeStr ) ) {
			this.senqSendTime = GrDate.strToTimestamp( "1970/01/01 " + this.senqSendTimeStr, "yyyy/MM/dd HH:mm" );
		}

		return Hmma01313Page.class;
	}

	/**
	 * 配信メルマガ一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo," +
				"pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01300() {

		return Hmma01300Page.class;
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

	/**
	 * メール形式の判断
	 * false : text
	 * true  : html
	 * @return
	 */
	public boolean isHtmlMail() {

		if( true == HmConst.SENQ_SEND_FORMAT_TEXT.equals( this.senqTextFormat ) ) {
			return false;
		} else {
			return true;
		}
	}
}
