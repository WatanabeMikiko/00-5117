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
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * アンケート－通知メール配信（入力確定）
 * @author T.Anzawa
 *
 */
public class Hmma013118Page extends Hmma013Page {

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
	 * 配信設定（アドレス区分）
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
	 * 顧客グループコード
	 */
	@SubapplicationScope
	public String senqTargetKyaKanriGrp;
	/**
	 * 配信日時区分（ラジオボタン）
	 */
	@SubapplicationScope
	public String senqSendKbn;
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
	@PageScope
	@TimestampConverter(pattern="HH時mm分")
	public Timestamp senqSendTimeDisp;
	/**
	 * 配信時間
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm")
	public Timestamp senqSendTime;
	/**
	 * 配信時間(HH:mm)String
	 */
	@SubapplicationScope
	public String senqSendTimeStr;

	/**
	 * 配信時間(時)
	 */
	@SubapplicationScope
	public String senqSendTimeHour;

	/**
	 * 配信時間(分)
	 */
	@SubapplicationScope
	public String senqSendTimeMin;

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
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * テスト送信先メールアドレス
	 */
	@PageScope
	@Required(target="doSendTest")
	@Email(target="doSendTest", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doSendTest")
	public String sendTestMadd;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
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
	 * 配信除外顧客登録人数
	 */
	@PageScope
	public Integer senqExceptKokyakuCnt;
	/**
	 * 個別指定顧客登録人数
	 */
	@PageScope
	public Integer senqIndividualKokyakuCnt;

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

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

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
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public String windowRetPage;

	/**
	 * 本文作成方法
	 */
	@SubapplicationScope
	public String mgTextMethod;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 配信先区分が「顧客に配信」かどうかのフラグ
	 */
	@PageScope
	public boolean senqTargetkbnKokyakuFlg;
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

	/**
	 * 書式区分（ラジオボタン）
	 */
	@SubapplicationScope
	public String senqTextFormat;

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
	public transient Hmma013118Logic hmma013118Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma013_hmma01311";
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

		/*
		//画面入力パラメータチェック
		if(null == this.enqNo4Param || GrStr.isBlank(this.senqTargetKbn) || GrStr.isBlank(this.senqFromMadd) ||
				GrStr.isBlank(this.senqFromName) || GrStr.isBlank(this.senqSubject) ){
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}
		*/

		senqSendTimeDisp = senqSendTime;

		//アンケート名
		//this.enqName = this.enqueteLogic.selEnqueteById(this.enqNo4Param).getEnqName();

		//2010/06/30 ikemoto 個別選択固定
		this.senqTargetKbn = HmConst.SENQ_TARGETKBN_INDIVIDUAL;

		//配信先情報の設定
		if(HmConst.SENQ_TARGETKBN_KOKYAKU.equals(this.senqTargetKbn)){
			this.senqTargetkbnKokyakuFlg = true;
			this.senqTargetKbnIndividualFlg = false;
			//配信先絞込み設定
			this.senqTargetKokbnName = this.hmCommonLogic.getItemName(HmConst.HCD_KOKYAKU_KBN, this.senqTargetKokbn);
			if(null == this.senqTargetKokbnName) this.senqTargetKokbnName = "指定なし";
			this.senqTargetSexName = this.hmCommonLogic.getItemName(HmConst.HCD_SEX_CD, this.senqTargetSex);
			if(null == this.senqTargetSexName) this.senqTargetSexName = "指定なし";
			this.senqTargetAreaName = this.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, this.senqTargetArea);
			if(null == this.senqTargetAreaName) this.senqTargetAreaName = "指定なし";
			this.senqTargetJobName = this.hmCommonLogic.getItemName(HmConst.HCD_JOB_CD, this.senqTargetJob);
			if(null == this.senqTargetJobName) this.senqTargetJobName = "指定なし";
			this.senqTargetGeneName = this.generationLogic.getGenerationName(this.hansokuUserDto.getCompanyCd(), this.senqTargetGene);
			if(null == this.senqTargetGeneName) this.senqTargetGeneName = "指定なし";
			this.senqTargetTaddName = this.hmCommonLogic.getItemName(HmConst.HCD_TARGET_KBN, this.senqTargetTadd);
			if(null == this.senqTargetTaddName) this.senqTargetTaddName = "指定なし";
			if( null != this.senqTargetKyaKanriGrp ) {
				KokyakuKanriGroupDto kokyakuKanriGroupDto =
					this.hmKokyakuKanriGroupLogic.getKyaKanrilGrp( Integer.valueOf( this.senqTargetKyaKanriGrp ) );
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


		}else if(HmConst.SENQ_TARGETKBN_INDIVIDUAL.equals(this.senqTargetKbn)){
			this.senqTargetkbnKokyakuFlg = false;
			this.senqTargetKbnIndividualFlg = true;
		}

		this.senqIndividualKokyakuCnt = this.enqueteLogic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());

		//配信区分名称の取得
		this.senqSendKbnName = this.hmCommonLogic.getItemName(HmConst.HCD_SENQ_SEND_KBN, this.senqSendKbn);

		//配信先区分名称の取得
		this.senqTargetKbnName = this.hmCommonLogic.getItemName(HmConst.HCD_SENQ_TARGET_KBN, this.senqTargetKbn);

		//配信日時区分が「日時指定配信」かどうかのフラグ設定
		if(HmConst.SENQ_SEND_KBN_TIMER.equals(this.senqSendKbn)){
			this.senqSendDatetimeTimerFlg = true;
		}else{
			this.senqSendDatetimeTimerFlg = false;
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

		return null;
	}

	/**
	 * 登録
	 * @throws IOException
	 */
	public Class doSenqRegist() throws IOException{
		/*
		Timestamp enqCloseDatetime = GrDate.combineDateTime(this.enqCloseDate, this.enqCloseTime, "SECOND");
		//公開終了なら不可
		if(0 < GrDate.getSysTimestamp().compareTo(enqCloseDatetime)){
			throw new SRuntimeException("Eapp1132");
		}
		*/
		//配信日時のチェック
		if(HmConst.SENQ_SEND_KBN_TIMER.equals(this.senqSendKbn)){
			Integer minute;
			final Timestamp senqSendDatetime = GrDate.combineDateTime(this.senqSendDate, this.senqSendTime, "SECOND");
			if(null != (minute = this.hmma013118Logic.chkSendDateTime(senqSendDatetime, this.getHansokuUserDto()))){
				//配信日時が「現在日時+X分」以内であれば、警告メッセージを設定して自画面遷移。
				List<Object> olist = new ArrayList<Object>();
				olist.add(minute);
				FacesMessageUtil.addInfoMessage("Wapp1134", olist.toArray());
				return null;
			}
		}

		//登録処理
		this.hmma013118Logic.registSendEnquete(this);

		//一覧から来た場合はクーポン作成画面には遷移しない
		if (this.fromListFlg) {
			return Hmma01300Page.class;
		} else {
    		//クーポン作成画面に遷移
    		return Hmma013122Page.class;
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
		this.hmma013118Logic.sendTestMail(this);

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
	@TakeOver(type=TakeOverType.INCLUDE, properties="schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo,pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01300() {

		return Hmma01300Page.class;
	}

	/**
	 * 配信日時画面遷移
	 * @return
	 */
	public Class doHmma013117() {

		// 配信日時画面に遷移
		return Hmma013117Page.class;
	}

	/**
	 * 個別配信顧客参照ウインドウの呼び出し
	 * @return
	 */
	public Class doHmma01362() {

		this.windowRetPage = "hmma_hmma013_hmma013118";
		return Hmma01362Page.class;
	}

	/**
	 * 配信対象の選択画面へ遷移
	 */
	public Class doHmma013110() {

		return Hmma013110Page.class;
	}

	/**
	 * 送信元情報の入力画面へ遷移
	 */
	public Class doHmma013112() {

		return Hmma013112Page.class;
	}

	/**
	 * 本文の作成画面へ遷移
	 */
	public Class doHmma013113() {

		return Hmma013113Page.class;
	}

	/**
	 * 登録内容の確認画面へ遷移
	 */
	public Class doHmma013118() {

		return Hmma013118Page.class;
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
