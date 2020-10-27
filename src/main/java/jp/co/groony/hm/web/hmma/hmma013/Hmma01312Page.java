/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqueteDto;
import jp.co.groony.hm.dto.SendEnqueteDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * アンケート－通知メール配信（参照）
 * @author T.Anzawa
 *
 */
public class Hmma01312Page extends Hmma013Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * アンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo4Param;

	/**
	 * アンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * テスト送信先メールアドレス
	 */
	@PageScope
	public String sendTestMadd;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * アンケート名
	 */
	@SubapplicationScope
	public String enqName;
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
	 * タイトル
	 * ※半角カナ入力不可
	 */
	@SubapplicationScope
	public String senqSubject;
	/**
	 * 配信日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy年MM月dd日")
	public Timestamp senqSendDate;
	/**
	 * 配信時間
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="HH時mm分")
	public Timestamp senqSendTime;
	/**
	 * メール本文
	 */
	@SubapplicationScope
	public String senqText;
	/**
	 * フッター
	 */
	@SubapplicationScope
	public String senqFooter;
	/**
	 * 配信先区分名称
	 */
	@SubapplicationScope
	public String senqTargetKbnName;
	/**
	 * アドレス区分名称
	 */
	@SubapplicationScope
	public String senqTargetTaddName;
	/**
	 * 配信先（顧客区分）名称
	 */
	@SubapplicationScope
	public String senqTargetKokbnName;
	/**
	 * 配信先（性別）名称
	 */
	@SubapplicationScope
	public String senqTargetSexName;
	/**
	 * 配信先（エリア）名称
	 */
	@SubapplicationScope
	public String senqTargetAreaName;
	/**
	 * 配信先（職業）名称
	 */
	@SubapplicationScope
	public String senqTargetJobName;
	/**
	 * 配信先（年代）名称
	 */
	@SubapplicationScope
	public String senqTargetGeneName;
	/**
	 * 配信先（顧客グループ）名称
	 */
	@SubapplicationScope
	public String senqTargetKyaKanriGrpName;
	/**
	 * 配信区分名称
	 */
	@SubapplicationScope
	public String senqSendKbnName;
	/**
	 * 配信ステータス名称
	 */
	@SubapplicationScope
	public String senqSendStatusName;
	/**
	 * 配信除外顧客登録人数
	 */
	@SubapplicationScope
	public Integer senqExceptKokyakuCnt;
	/**
	 * 個別指定顧客登録人数
	 */
	@SubapplicationScope
	public Integer senqIndividualKokyakuCnt;

	/**
	 * ANDまたはOR
	 */
	@SubapplicationScope
	public boolean schAndorFlg;

	/**
	 * キーワード
	 */
	@SubapplicationScope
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
	 * 書式区分（ラジオボタン）
	 */
	@SubapplicationScope
	public String senqTextFormat;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * アンケート通知メール配信情報（更新用）
	 */
	@SubapplicationScope
	public SendEnqueteDto senqDtoForUpd;
	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public String windowRetPage;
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
	 * アンケートページの埋め込みhtml
	 * またはURL
	 * (01320から引き継ぎ)
	 */
	@SubapplicationScope
	public String htmlCode;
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
	 * 配信区分が「日時指定配信」かどうかのフラグ
	 */
	@SubapplicationScope
	public boolean senqSendDatetimeTimerFlg;

	/**
	 * メール本文のPREタグ表示有無フラグ
	 * 書式がテキストならば改行を表示するためPREタグを表示する
	 */
	@PageScope
	public boolean preFlg;

	/**
	 * HTMLで使用している画像ファイルの物理パス
	 */
	@PageScope
	public List<String> htmlImgFileList;

	/**
	 * 配信がに登録の場合はtrue
	 */
	@PageScope
	public boolean newFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01312Logic hmma01312Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma013_hmma01312";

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

		//画面入力パラメータチェック
		if(null == this.enqNo){
			if (null == this.enqNo4Param) {
				throw new Exception(this.labelHelper.getLabelValue("E0000001"));
			} else {
				this.enqNo = this.enqNo4Param;
			}
		}
		if (this.enqNo != null) {
			this.enqNo4Param = this.enqNo;
		}
		//アンケート通知メール配信情報の取得
		this.senqDtoForUpd = this.enqueteLogic.selSendEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param);
		//2010/05/02 ikemoto アンケートのウイザードを途中で終わらせた場合に配信のデータが無ければ、ここで終了
		if (this.senqDtoForUpd == null) {
			return null;
		}
		//画面情報の初期設定
		this.setInitPageInfo();

		//個別指定顧客リストの取得（サブウインドウでの表示用）
		this.senqIndividualKokyakuCnt = this.enqueteLogic.selSenqIndividualKokyakuCnt(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param, true, "true");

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

		if (this.senqDtoForUpd == null) {
			this.newFlg = true;
			return null;
		}

		//PREタグの表示有無
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.senqDtoForUpd.getSenqTextFormat())) {
			this.preFlg = true;
		}

		return null;
	}

	/**
	 * 画面情報の初期設定
	 * @throws IOException
	 */
	public void setInitPageInfo() throws IOException{

		//画面情報の初期設定
		this.enqName = this.enqueteLogic.selEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param).getEnqName();
		this.senqFromMadd = this.senqDtoForUpd.getSenqFromMadd();
		this.senqFromName = this.senqDtoForUpd.getSenqFromName();
		this.senqSubject = this.senqDtoForUpd.getSenqSubject();
		this.senqSendDate = this.senqDtoForUpd.getSenqSendDatetime();
		this.senqSendTime = this.senqDtoForUpd.getSenqSendDatetime();
		this.senqText = this.senqDtoForUpd.getSenqText();
		this.senqFooter = this.senqDtoForUpd.getSenqFooter();
		this.senqTargetKbnName = this.senqDtoForUpd.getSenqTargetKbnName();
		this.senqTargetTaddName = this.senqDtoForUpd.getSenqTargetTaddName();
		this.senqTargetKokbnName = this.senqDtoForUpd.getSenqTargetKokbnName();
		this.senqTargetSexName = this.senqDtoForUpd.getSenqTargetSexName();
		this.senqTargetAreaName = this.senqDtoForUpd.getSenqTargetAreaName();
		this.senqTargetJobName = this.senqDtoForUpd.getSenqTargetJobName();
		this.senqTargetGeneName = this.senqDtoForUpd.getSenqTargetGeneName();
		this.senqSendKbnName = this.senqDtoForUpd.getSenqSendKbnName();
		this.senqSendStatusName = this.senqDtoForUpd.getSenqSendStatusName();
		this.senqTargetKyaKanriGrpName = this.senqDtoForUpd.getSenqTargetKyaKanriGrpName();
		this.senqTextFormat = this.senqDtoForUpd.getSenqTextFormat();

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

		if(HmConst.SENQ_SEND_KBN_TIMER.equals(this.senqDtoForUpd.getSenqSendKbn())){
			this.senqSendDatetimeTimerFlg = true;
		}else{
			this.senqSendDatetimeTimerFlg = false;
		}

	}

	/**
	 * テストメール送信
	 * @throws IOException
	 */
	public Class doSendTest() throws IOException{

		//HTML内のファイルパスを取得
		this.htmlImgFileList = hmCommonLogic.getFilePathFromHtmlImg(this.senqText + this.senqFooter);
		//送信
		this.hmma01312Logic.sendTestMail(this);

		//正常送信完了メッセージ
		FacesMessageUtil.addInfoMessage("Iapp1131");

		return null;
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * アンケート一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo," +
				"pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01300() {

		return Hmma01300Page.class;
	}

	/**
	 * 編集画面遷移
	 * @return
	 */
	public Class doHmma01313() {

		//公開終了なら編集不可
		if(0 < GrDate.getSysTimestamp().compareTo(this.enqueteLogic.selEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param).getEnqCloseDatetime())){
			throw new SRuntimeException("Eapp1132");
		}


		return Hmma01313Page.class;
	}

	/**
	 * 回答フォーム作成画面遷移
	 * @return
	 */
	public Class doHmma01320() {

		return Hmma01320Page.class;
	}

	/**
	 * 配信除外顧客参照ウインドウの呼び出し
	 * @return
	 */
	public Class doHmma01361() {

		this.windowRetPage = "hmma_hmma013_hmma01312";
		return Hmma01361Page.class;
	}

	/**
	 * 個別配信顧客参照ウインドウの呼び出し
	 * @return
	 */
	public Class doHmma01364() {

		this.windowRetPage = "hmma_hmma013_hmma01312";
		return Hmma01364Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 編集ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma01313Disabled() throws IOException{

		if(null == this.senqDtoForUpd){
			//アンケート通知メール配信情報の取得
			this.senqDtoForUpd = this.enqueteLogic.selSendEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param);
		}

		//アンケートのウイザードを途中で終わらせてメール配信データが登録されていない場合は編集ボタンは有効
		if (this.senqDtoForUpd == null) {
			return false;
		}
		//アンケート情報取得
		EnqueteDto enqDto = this.enqueteLogic.selEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param);

		//アンケートTBLの削除フラグ=false　かつ
		//現在日時が公開終了日時より前（公開終了前）かつ
		//配信区分が「日時指定配信」で配信ステータスが「配信予定」の場合に編集可能
		/*
		if(false == enqDto.isEnqDelflg() &&
			0 >= GrDate.getSysTimestamp().compareTo(enqDto.getEnqCloseDatetime()) &&
			HmConst.SENQ_SEND_KBN_TIMER.equals(this.senqDtoForUpd.getSenqSendKbn()) &&
			HmConst.SENQ_SEND_STS_EXPECTED.equals(this.senqDtoForUpd.getSenqSendStatus()) ){
		*/
		//2010/05/19 ikemoto 既に配信していてもメール内容の変更をできるようにする
		//追加配信ボタンは使わないように変更
		//今すぐ配信ならば配信がおわっているもの
		if(false == enqDto.isEnqDelflg() && 0 >= GrDate.getSysTimestamp().compareTo(enqDto.getEnqCloseDatetime())
			&& (HmConst.SENQ_SEND_KBN_TIMER.equals(this.senqDtoForUpd.getSenqSendKbn()) ||
					(HmConst.SENQ_SEND_KBN_NONDELAY.equals(this.senqDtoForUpd.getSenqSendKbn()) &&
							(!HmConst.SENQ_SEND_STS_EXPECTED.equals(this.senqDtoForUpd.getSenqSendStatus()) && !HmConst.SENQ_SEND_STS_IN.equals(this.senqDtoForUpd.getSenqSendStatus()))))
			){
			return false;
		}else{
			return true;
		}
/*
		//アンケートTBLの削除フラグ=false　かつ
		//現在日時が公開終了日時より前（公開終了前）かつ
		//配信ステータスが「配信中」「エラー再配信中」以外
		//の場合に編集可能
		if(false == enqDto.isEnqDelflg() &&
			0 >= GrDate.getSysTimestamp().compareTo(enqDto.getEnqCloseDatetime()) &&
			!HmConst.SENQ_SEND_STS_IN.equals(this.senqDtoForUpd.getSenqSendStatus()) &&
			!HmConst.SENQ_SEND_STS_INRE.equals(this.senqDtoForUpd.getSenqSendStatus())){
			return false;
		}else{
			return true;
		}
*/
	}

	/**
	 * 追加配信ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getDoHmma01316Style() throws IOException{

		if(null == this.senqDtoForUpd){
			//アンケート通知メール配信情報の取得
			this.senqDtoForUpd = this.enqueteLogic.selSendEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param);
		}

		//アンケート情報取得
		EnqueteDto enqDto = this.enqueteLogic.selEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param);

		//アンケートTBLの削除フラグ=false　かつ
		//現在日時が公開終了日時より前（公開終了前）かつ
		//配信ステータスが「配信済み」の場合に編集可能
		if(false == enqDto.isEnqDelflg() &&
			0 >= GrDate.getSysTimestamp().compareTo(enqDto.getEnqCloseDatetime())
			&& HmConst.SENQ_SEND_STS_END.equals(this.senqDtoForUpd.getSenqSendStatus()) ){
			return "";
		}else{
			return "display:none;";
		}
	}

	/**
	 * 追加配信ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getSendingFlgStyle() throws IOException{

		if (getDoHmma01313Disabled()) {
			return "";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 編集ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getdoHmma01313LinkClass() throws IOException{
		if (getDoHmma01313Disabled()) {
			return "btn btn_15c_disabled centerAuto";
		} else {
			return "btn btn_15c centerAuto";
		}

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

}
