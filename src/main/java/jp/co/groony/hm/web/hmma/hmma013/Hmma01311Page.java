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
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.logic.GenerationLogic;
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

/**
 * アンケート－通知メール配信（入力確定）
 * @author T.Anzawa
 *
 */
public class Hmma01311Page extends Hmma013Page {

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
	@SubapplicationScope
	@TimestampConverter(pattern="HH時mm分")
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
	 * 配信除外顧客リスト
	 */
	@SubapplicationScope
	public List<KokyakuDto> senqExceptKokyakuItems;
	/**
	 * 個別指定顧客リスト
	 */
	@SubapplicationScope
	public List<KokyakuDto> senqIndividualKokyakuItems;
	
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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01311Logic hmma01311Logic;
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

		//画面入力パラメータチェック
		if(null == this.enqNo4Param || GrStr.isBlank(this.senqTargetKbn) || GrStr.isBlank(this.senqFromMadd) ||
				GrStr.isBlank(this.senqFromName) || GrStr.isBlank(this.senqSubject) ){
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}

		//アンケート名
		this.enqName = this.enqueteLogic.selEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param).getEnqName();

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

		}else if(HmConst.SENQ_TARGETKBN_INDIVIDUAL.equals(this.senqTargetKbn)){
			this.senqTargetkbnKokyakuFlg = false;
			this.senqTargetKbnIndividualFlg = true;
		}

		//配信除外顧客数の設定
		if(null != this.senqExceptKokyakuItems){
			this.senqExceptKokyakuCnt = this.senqExceptKokyakuItems.size();
		}else{
			this.senqExceptKokyakuCnt = 0;
		}

		//個別指定配信顧客数の設定
		if(null != this.senqIndividualKokyakuItems){
			this.senqIndividualKokyakuCnt = this.senqIndividualKokyakuItems.size();
		}else{
			this.senqIndividualKokyakuCnt = 0;
		}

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

		return null;
	}

	/**
	 * 登録
	 * @throws IOException
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doSenqRegist() throws IOException{

		//公開終了なら不可
		if(0 < GrDate.getSysTimestamp().compareTo(this.enqueteLogic.selEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param).getEnqCloseDatetime())){
			throw new SRuntimeException("Eapp1132");
		}

		//配信日時のチェック
		if(HmConst.SENQ_SEND_KBN_TIMER.equals(this.senqSendKbn)){
			Integer minute;
			final Timestamp senqSendDatetime = GrDate.combineDateTime(this.senqSendDate, this.senqSendTime, "SECOND");
			if(null != (minute = this.hmma01311Logic.chkSendDateTime(senqSendDatetime, this.getHansokuUserDto()))){
				//配信日時が「現在日時+X分」以内であれば、警告メッセージを設定して自画面遷移。
				List<Object> olist = new ArrayList<Object>();
				olist.add(minute);
				FacesMessageUtil.addInfoMessage("Wapp1134", olist.toArray());
				return null;
			}
		}



		if (GrStr.isBlank(this.senqFooter)) { this.senqFooter = ""; }
		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		this.senqText = this.senqText.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.senqText = this.senqText.replace("\\", "/");
		this.senqFooter = this.senqFooter.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.senqFooter = this.senqFooter.replace("\\", "/");

		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + this.enqTempDir + "/";
		String destStr = this.enqNo4Param + "/";
		this.senqText = this.senqText.replace(srcStr, destStr);
		this.senqFooter = this.senqFooter.replace(srcStr, destStr);

		//イメージフォルダのパス
		String destDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.COMPANY_FOLDER_NAME + File.separator +
		this.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.ENQ_FOLDER_NAME + File.separator +
		this.enqNo4Param + File.separator +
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

		//登録処理
		this.hmma01311Logic.registSendEnquete(this);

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
		this.hmma01311Logic.sendTestMail(this);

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

}
