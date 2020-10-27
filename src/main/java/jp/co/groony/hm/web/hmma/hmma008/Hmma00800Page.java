/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma008;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.util.GrStr;

/**
 * DM用紙の設定（表面用）
 *
 * @author ikemoto
 *
 */
public class Hmma00800Page extends Hmma008Page {

	/**
	 * 後納縦位置
	 */
	@SubapplicationScope
	public float fputKouY;

	/**
	 * 後納横位置
	 */
	@SubapplicationScope
	public float fputKouX;

	/**
	 * 郵便番号枠縦位置
	 */
	@SubapplicationScope
	public float fputAddNoY;

	/**
	 * 郵便番号枠横位置
	 */
	@SubapplicationScope
	public float fputAddNoX;

	/**
	 * 宛先縦位置
	 */
	@SubapplicationScope
	public float fputAtesakiY;

	/**
	 * 宛先横位置
	 */
	@SubapplicationScope
	public float fputAtesakiX;

	/**
	 * 宛先住所縦位置
	 */
	@SubapplicationScope
	public float fputAtesakiAddY;

	/**
	 * 宛先住所横位置
	 */
	@SubapplicationScope
	public float fputAtesakiAddX;

	/**
	 * 差出人縦位置
	 */
	@SubapplicationScope
	public float fputSashiY;

	/**
	 * 差出人縦位置
	 */
	@SubapplicationScope
	public float fputSashiX;

	/**
	 * 差出人住所縦位置
	 */
	@SubapplicationScope
	public float fputSashiAddY;

	/**
	 * 差出人住所縦位置
	 */
	@SubapplicationScope
	public float fputSashiAddX;

	/**
	 * 差出人郵便番号縦位置
	 */
	@SubapplicationScope
	public float fputSashiAddNoY;

	/**
	 * 差出人郵便番号横位置
	 */
	@SubapplicationScope
	public float fputSashiAddNoX;

	/**
	 * 用紙サイズ（縦）
	 */
	@SubapplicationScope
	public float fputFormY;

	/**
	 * 用紙サイズ（横）
	 */
	@SubapplicationScope
	public float fputFormX;

	@SubapplicationScope
	public boolean blnDoPrevDisabled;

	@SubapplicationScope
	public boolean blnDoNextDisabled;
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 宛先郵便番号フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeAtePost;

	/**
	 * 宛先住所フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeAteAddress;

	/**
	 * 宛先氏名フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeAte;

	/**
	 * 差出人郵便番号フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeSashiPost;

	/**
	 * 差出人住所フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeSashiAddress;

	/**
	 * 差出人氏名フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeSashi;

	/**
	 * 宛先住所改行入力領域
	 */
	@SubapplicationScope
	public String putTextAteAddress;

	/**
	 * 宛先氏名改行入力領域
	 */
	@SubapplicationScope
	public String putTextAte;

	/**
	 * 差出人住所改行入力領域
	 */
	@SubapplicationScope
	public String putTextSashiAddress;

	/**
	 * 差出人住所改行入力領域
	 */
	@SubapplicationScope
	public String putTextSashi;

	/**
	 * 差出人住所改行入力領域(初期化用)
	 */
	@SubapplicationScope
	public String putTextSashiAddressInit;

	/**
	 * 差出人住所改行入力領域(初期化用)
	 */
	@SubapplicationScope
	public String putTextSashiInit;

	/**
	 * 宛先住所テキスト開始位置
	 */
	@SubapplicationScope
	public String putAteAddTP;

	/**
	 * 宛先指名テキスト開始位置
	 */
	@SubapplicationScope
	public String putAteTP;

	/**
	 * 差出人住所テキスト開始位置
	 */
	@SubapplicationScope
	public String putSashiAddTP;

	/**
	 * 差出人氏名テキスト開始位置
	 */
	@SubapplicationScope
	public String putSashiTP;

	/**
	 * 印刷の種類１
	 */
	@SubapplicationScope
	@Required
	public String pRegType1;
	/**
	 * 印刷の種類２
	 */
	@SubapplicationScope
	@Required
	public String pRegType2;

	/**
	 * 変更前の印刷の種類１
	 */
	@SubapplicationScope
	public String prePRegType1;

	/**
	 * 変更前の印刷の種類２
	 */
	@SubapplicationScope
	public String prePRegType2;

	/**
	 * 印刷の向き
	 */
	@SubapplicationScope
	public Boolean putPrintDest;

	/**
	 * テキストの向き
	 */
	@SubapplicationScope
	public Boolean putTextDest;

	/**
	 * 変更前の印刷の向き
	 */
	@SubapplicationScope
	public Boolean prePutPrintDest;

	/**
	 * 変更前のテキストの向き
	 */
	@SubapplicationScope
	public Boolean prePutTextDest;

	/**
	 * 変更前の顧客コード
	 */
	@SubapplicationScope
	public Integer preKokyakuCd;

	/**
	 * ポストカード上部記載文字
	 */
	@SubapplicationScope
	public String putPostCardStr;
	/**
	 * 郵便番号枠
	 */
	@SubapplicationScope
	public String putAddWaku;
	/**
	 * 切手スペース
	 */
	@SubapplicationScope
	public Boolean putPostSp;
	/**
	 * 差出人
	 */
	@SubapplicationScope
	public String pDmSender;

	/**
	 * 配信先区分
	 */
	@SubapplicationScope
	public String mgTargetKbn;
	/**
	 * 配信設定（顧客区分）
	 */
	@SubapplicationScope
	public String mgTargetKokbn;
	/**
	 * 配信設定（アドレス）
	 */
	@SubapplicationScope
	public String mgTargetTadd;
	/**
	 * 配信設定（性別）
	 */
	@SubapplicationScope
	public String mgTargetSex;
	/**
	 * 配信設定（エリア）
	 */
	@SubapplicationScope
	public String mgTargetArea;
	/**
	 * 配信設定（職業）
	 */
	@SubapplicationScope
	public String mgTargetJob;
	/**
	 * 配信設定（年代）
	 */
	@SubapplicationScope
	public String mgTargetGene;

	/**
	 * 配信設定（顧客グループ）
	 */
	@SubapplicationScope
	public Integer kyaKanriGrpCd;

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
	 * ラベルの数
	 */
	@SubapplicationScope
	public String dmLblCount;

	/**
     * 0:1枚に単一顧客を印刷,1:1枚に複数顧客を印刷
	 */
	@SubapplicationScope
	public String putSheeruKyaku;

	/**
	 * 個人呼称
     * 0:様,1:殿
	 */
	@SubapplicationScope
	public String putKojinSyo;

	/**
	 * 企業呼称
     * 0:担当者抜き(御中),1:担当者(様),2:担当者＋代表者(様)※2部印刷
	 */
	@SubapplicationScope
	public String putKigyoSyo;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 印刷の種類１
	 */
	@SubapplicationScope
	public List<FormListDto> pRegType1Items;

	/**
	 * 印刷の種類２
	 */
	@SubapplicationScope
	public List<FormListDto> pRegType2Items;

	/**
	 * 差出人
	 */
	@SubapplicationScope
	public List<FormListDto> pDmSenderItems;

	/**
	 * 配信設定（顧客区分）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetKokbnItems;
	/**
	 * 配信設定（アドレス）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetTaddItems;
	/**
	 * 配信設定（性別）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetSexItems;
	/**
	 * 配信設定（エリア）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetAreaItems;
	/**
	 * 配信設定（職業）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetJobItems;
	/**
	 * 配信設定（年代）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetGeneItems;
	/**
	 * 配信設定（顧客グループ）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> kyaKanriGrpCdItems;
	/**
	 * 配信除外者登録人数
	 */
	@SubapplicationScope
	public Integer mgExceptKokyakuCnt;
	/**
	 * 個別指定人数
	 */
	@SubapplicationScope
	public Integer mgIndividualKokyakuCnt;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 宛先
	 */
	@SubapplicationScope
	public Boolean putAtesaki;

	/**
	 * 差出人
	 */
	@SubapplicationScope
	public Boolean putSashi;

	/**
	 * 用紙サイズ（縦）
	 */
	@SubapplicationScope
	public double putFormY;

	/**
	 * 用紙サイズ（横）
	 */
	@SubapplicationScope
	public double putFormX;

	/**
	 * フォント
	 */
	@SubapplicationScope
	public String putFont;

	@SubapplicationScope
	public boolean fontStyle;

	/**
	 * 後納縦位置
	 */
	@SubapplicationScope
	public double putKouY;

	/**
	 * 後納横位置
	 */
	@SubapplicationScope
	public double putKouX;

	/**
	 * 郵便番号枠縦位置
	 */
	@SubapplicationScope
	public double putAddNoY;

	/**
	 * 郵便番号枠横位置
	 */
	@SubapplicationScope
	public double putAddNoX;

	/**
	 * 宛先縦位置
	 */
	@SubapplicationScope
	public double putAtesakiY;

	/**
	 * 宛先横位置
	 */
	@SubapplicationScope
	public double putAtesakiX;

	/**
	 * 宛先住所縦位置
	 */
	@SubapplicationScope
	public double putAtesakiAddY;

	/**
	 * 宛先住所横位置
	 */
	@SubapplicationScope
	public double putAtesakiAddX;

	/**
	 * 差出人縦位置
	 */
	@SubapplicationScope
	public double putSashiY;

	/**
	 * 差出人縦位置
	 */
	@SubapplicationScope
	public double putSashiX;

	/**
	 * 差出人住所縦位置
	 */
	@SubapplicationScope
	public double putSashiAddY;

	/**
	 * 差出人住所縦位置
	 */
	@SubapplicationScope
	public double putSashiAddX;

	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class<?> windowRetPage;

	/**
	 * 差出人編集内容（会社名）
	 */
	@SubapplicationScope
	public String dmsCoName;

	/**
	 * 差出人編集内容（部署）
	 */
	@SubapplicationScope
	public String dmsBusyo;

	/**
	 * 差出人編集内容（部課名）
	 */
	@SubapplicationScope
	public String dmsBuka;

	/**
	 * 差出人編集内容（名前）
	 */
	@SubapplicationScope
	public String dmsName;

	/**
	 * 差出人編集内容（郵便番号）
	 */
	@SubapplicationScope
	public String dmsPostNo1;

	/**
	 * 差出人編集内容（都道府県）
	 */
	@SubapplicationScope
	public String dmsAddcd;

	/**
	 * 差出人編集内容（市・区）
	 */
	@SubapplicationScope
	public String dmsAddress1;

	/**
	 * 差出人編集内容（番地）
	 */
	@SubapplicationScope
	public String dmsAddress2;

	/**
	 * 差出人編集内容（アパート・マンション）
	 */
	@SubapplicationScope
	public String dmsAddress3;

	/**
	 * 差出人編集内容（電話番号）
	 */
	@SubapplicationScope
	public String dmsTel1;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * ウインドウ制御変数(hidden)
	 */
	@PageScope
	public String windowCtrl;

	/**
	 * 「2. 宛先の選択」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan2Flg = false;
	/**
	 * 「3. 送信内容の確認」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan3Flg = false;


	@SubapplicationScope
	public boolean stepLevel3;

	/**
	 * 用紙がシールか否か
	 */
	@PageScope
	public boolean sheeruFlg = false;

	/**
	 * 変更前差出人
	 */
	@PageScope
	public String preDmSender;

	/**
	 * 変更前の差出人コード(会社コード＋差出人No)
	 */
	@SubapplicationScope
	public String preSenderCd;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00800Logic hmma00800Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma008_hmma00800";

	/**
	 * 選択した顧客のセッションキー
	 */
	public final String SELECTED_KOKYAKU_LIST_KEY = "hmma00851If_selected_kokyaku";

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
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}


		//選択顧客リストをNULL
		this.session.setAttribute(this.SELECTED_KOKYAKU_LIST_KEY, null);


		//サブウインドウの戻り先ページを設定
		this.windowRetPage = Hmma00800Page.class;

		//配信先区分の初期化
		if(null == this.mgTargetKbn) this.mgTargetKbn = HmConst.MG_TARGETKBN_KOKYAKU;
		//配信除外者登録人数の初期化　※モーダルウインドウで設定されている場合は初期化しない
		if(null == this.mgExceptKokyakuCnt) this.mgExceptKokyakuCnt = 0;
		//個別指定人数の初期化　※モーダルウインドウで設定されている場合は初期化しない
		if(null == this.mgIndividualKokyakuCnt) this.mgIndividualKokyakuCnt = 0;

		//配信設定（顧客区分）リストの設定
		if(null == this.mgTargetKokbnItems) this.mgTargetKokbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_KOKYAKU_KBN);
		//配信設定（アドレス）リストの設定
		if(null == this.mgTargetTaddItems) this.mgTargetTaddItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_TARGET_KBN);
		//配信設定（性別）リストの設定
		if(null == this.mgTargetSexItems) this.mgTargetSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);
		//配信設定（エリア）リストの設定
		if(null == this.mgTargetAreaItems) this.mgTargetAreaItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//配信設定（職業）リストの設定
		if(null == this.mgTargetJobItems) this.mgTargetJobItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_JOB_CD);
		//配信設定（年代）リストの設定
		if(null == this.mgTargetGeneItems) this.mgTargetGeneItems = this.generationLogic.getFormList(this.hansokuUserDto.getCompanyCd());

		// 顧客グループリスト
		this.kyaKanriGrpCdItems =
			this.hmKokyakuKanriGroupLogic.getKyaKanrilGrpFormList( this.hansokuUserDto.getCompanyCd() );

		if (GrStr.isBlank(this.putAddWaku)) {
			this.putAddWaku = "0";
		}
		//初期値の設定
		if (this.firstFlg || (this.previousViewId.indexOf("00800") < 0 && this.previousViewId.indexOf("00851If") < 0 && this.previousViewId.indexOf("00808") < 0)) {
    		this.putPrintDest = true;
        	this.putTextDest = true;
        	this.putAddWaku = "0";
        	this.putPostCardStr = "0";
        	//個人呼称の初期値
       		this.putKojinSyo = "0";
        	//企業呼称の初期値
        	this.putKigyoSyo = "0";

    		this.putPostSp = true;
    		this.putAtesaki = true;
    		this.putSashi = true;

    		//用紙設定初期化
    		this.pRegType1 = "";
    		this.pRegType2 = "";
    		this.pDmSender = null;

    		this.putFont = null;
    		this.fontStyle = false;

	   		// 手動フォント設定を初期化
			this.initFontSetting();

    		this.firstFlg = false;

    		//テンポラリ配信リストの削除。ニュースレターの場合は配信リスト登録前に消してるので、ここでは削除しない
    		if (this.previousViewId.indexOf("02501") < 0) {
    			this.hmma00800Logic.delTmpIndividualBySessionId(this.request.getRequestedSessionId());
    		}

    		// ステップではない画面遷移(タブ遷移)の場合、下記『用紙サイズ（縦）』が初期化されないため
    		// ステップ遷移以外の場合は初期化を行う。
    		this.putFormY = 0.0;
		}

		//変更前の差出人を取得
		this.preDmSender = this.pDmSender;

    	//キーワード初期値
    	if (GrStr.isBlank(this.schAndor)) {
    		this.schAndor = "AND";
    	}

		return null;
	}

	/**
	 * 編集した差出人のクリア
	 *
	 */
	private void clearEditSender() {

    	//差出人編集内容（会社名）
    	this.dmsCoName = null;
    	//差出人編集内容（部署）
    	this.dmsBusyo = null;
    	//差出人編集内容（部課名）
    	this.dmsBuka = null;
    	//差出人編集内容（名前）
    	this.dmsName = null;
    	//差出人編集内容（郵便番号）
    	this.dmsPostNo1 = null;
    	//差出人編集内容（都道府県）
    	this.dmsAddcd = null;
    	//差出人編集内容（市・区）
    	this.dmsAddress1 = null;
    	//差出人編集内容（番地）
    	this.dmsAddress2 = null;
    	//差出人編集内容（アパート・マンション）
    	this.dmsAddress3 = null;
    	//差出人編集内容（電話番号）
    	this.dmsTel1 = null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority(PAGE_ID);

        //前画面での情報が入力されていればリンクを有効にする
    	//「2. DM用紙の選択」のリンクを有効にするか否か
		int koCnt = this.hmma00800Logic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());
        if (koCnt > 0) {
        	this.pan2Flg = true;
        } else {
        	this.pan2Flg = false;
        }
    	//「3. DM用紙の選択」のリンクを有効にするか否か
        if (this.pan2Flg) {
        	this.pan3Flg = true;
        } else {
        	this.pan3Flg = false;
        }

        //2010/08/05 ikemoto 用紙種類の選択後にメニューで別機能へ遷移しブラウザで戻ると用紙の種類が変わらないので
		//印刷の種類１リスト
		this.pRegType1Items = this.hmma00800Logic.getType1List(this.getHansokuUserDto().getCompanyCd(), HmConst.PRINT_USER_TYPE_PUT_TYPE_KBN_OMOTE);

		//印刷の種類１が選択されていない場合はリストの先頭を設定
		if (GrStr.isBlank(this.pRegType1) && this.pRegType1Items != null) {
			this.pRegType1 = this.pRegType1Items.get(0).getValue();
		}
        //ajaxをやめた
		//印刷の種類２リスト
		this.pRegType2Items = this.hmma00800Logic.getType2List(
				this.getHansokuUserDto().getCompanyCd(), this.pRegType1, HmConst.PRINT_USER_TYPE_PUT_TYPE_KBN_OMOTE);
		//「定型はがき」の場合、デフォルトを「官製はがき 100 × 148」にする。
		if ("1".equals(this.pRegType1)) {
			boolean mFlg = false;
			for (FormListDto fl: this.pRegType2Items) {
				if (fl.getValue() != null && fl.getValue().equals(this.pRegType2)) {
					mFlg = true;
					break;
				}

			}
			if (!mFlg) {
				this.pRegType2 = "dm2";
			}
		}
		if (GrStr.isBlank(this.pRegType2)) {
			this.pRegType2 = this.pRegType2Items.get(0).getValue();
		}

		//差出人リスト
		if(null == this.pDmSenderItems) this.pDmSenderItems = this.hmma00800Logic.getSenderList(this.getHansokuUserDto().getCompanyCd());

		//宛名シールの場合は用紙方向を設定
		if (HmConst.DM_SHIIRU.equals(this.pRegType1)) {
    		this.sheeruFlg = true;
    		if (GrStr.isBlank(this.putSheeruKyaku)) {
    			this.putSheeruKyaku = "1";
    		}
		} else {
    		this.sheeruFlg = false;
		}

		return null;
	}

	/**
	 * 個別指定ウインドウの呼び出し
	 * @return
	 */
	public Class<?> doIndividualWindow() {

		//一覧画面に遷移
		//this.windowCtrl = "INDIVIDUAL_WINDOW";

		//差出人が変更された場合は差出人の編集内容をクリアする
		preDmSender = GrStr.trim(preDmSender);
		if (!preDmSender.equals(pDmSender)) {
			this.clearEditSender();
		}

		//Eapp1081=「印刷の向きを横」、「テキストの向きを縦」での印刷はできません。
		if (this.putPrintDest != null && this.putTextDest != null
				&& !this.putPrintDest && this.putTextDest) {
			throw new SRuntimeException("Eapp1081", null);
		}

		return Hmma00851IfPage.class;
	}

	/**
	 * 個別指定ウインドウの呼び出し
	 * @return
	 */
	public Class<?> doHmma00851() {

		//差出人が変更された場合は差出人の編集内容をクリアする
		preDmSender = GrStr.trim(preDmSender);
		if (!preDmSender.equals(pDmSender)) {
			this.clearEditSender();
		}

		//Eapp1081=「印刷の向きを横」、「テキストの向きを縦」での印刷はできません。
		if (this.putPrintDest != null && this.putTextDest != null
				&& !this.putPrintDest && this.putTextDest) {
			throw new SRuntimeException("Eapp1081", null);
		}

		return Hmma00851IfPage.class;
	}

	/**
	 * 印刷画面の呼び出し
	 * @return
	 */
	public Class<?> doHmma00808() {

		//差出人が変更された場合は差出人の編集内容をクリアする
		preDmSender = GrStr.trim(preDmSender);
		if (!preDmSender.equals(pDmSender)) {
			this.clearEditSender();
		}

		//Eapp1081=「印刷の向きを横」、「テキストの向きを縦」での印刷はできません。
		if (this.putPrintDest != null && this.putTextDest != null
				&& !this.putPrintDest && this.putTextDest) {
			throw new SRuntimeException("Eapp1081", null);
		}

		this.firstFlg = true;
		this.initFormFlg = false;
		this.initFlg = false;

        // 印刷の種類１、印刷の種類２が変わった場合は初期位置をクリアする
        if (!this.pRegType1.equals(this.prePRegType1)
        		|| !this.pRegType2.equals(this.prePRegType2)) {

    		this.setXYFlg = false;
        }

        // 印刷の向き(disableの場合、postされてこないのでnullチェック)
        if (this.setXYFlg) {

	        if (this.putPrintDest != null) {
	        	// 印刷の向きが変わったら初期位置変更
	        	this.setXYFlg = this.putPrintDest.equals(this.prePutPrintDest);
	        } else {
	        	// 変更前印刷の向きが存在する場合初期位置変更
	        	this.setXYFlg = this.prePutPrintDest == null;
	        }
        }

        // テキストの向き(disableの場合、postされてこないのでnullチェック)
        if (this.setXYFlg) {

	        if (this.putTextDest != null) {
	        	// テキストの向きが変わったら初期位置変更
	        	this.setXYFlg = this.putTextDest.equals(this.prePutTextDest);
	        } else {
	        	// 変更前印刷の向きが存在する場合初期位置変更
	        	this.setXYFlg = this.prePutTextDest == null;
	        }
        }

        // 用紙が切り替わるタイミングにて
        if (!this.setXYFlg) {
        	// 手動フォントサイズも初期化する。
            this.initFontSetting();
        }

        this.prePRegType1 = this.pRegType1;
        this.prePRegType2 = this.pRegType2;
        this.prePutPrintDest = this.putPrintDest;
        this.prePutTextDest = this.putTextDest;

		return Hmma00808Page.class;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * step1と2の矢印画像
	 * @return　
	 */
	public String getstep1to2ImgSrc() {

        if (this.pan2Flg) {
        	return "../../../img/hmma/step/step_on_end.gif";
        } else {
        	return "../../../img/hmma/step/step_on_off_.gif";
        }
	}
	/**
	 * step2のパン屑クラス
	 * @return　
	 */
	public String getstep2PanClass() {

        if (this.pan2Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}

	/**
	 * step2と3の矢印画像
	 * @return　
	 */
	public String getstep2to3ImgSrc() {

        if (this.pan2Flg && this.pan3Flg) {
        	return "../../../img/hmma/step/step_end_end.gif";
        } else if (this.pan2Flg && !this.pan3Flg) {
        	return "../../../img/hmma/step/step_end_off.gif";
        } else {
        	return "../../../img/hmma/step/step_off_off_.gif";
        }
	}

	/**
	 * step3のパン屑クラス
	 * @return　
	 */
	public String getstep3PanClass() {

        if (this.pan3Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}

	/**
	 * 空サブミット用のダミー
	 * @return
	 */
	public Class<?> doReflesh() {
		return null;
	}

	/**
	 * 手動フォント設定を初期化する。
	 */
	private void initFontSetting() {

		// 宛先郵便番号フォントサイズを初期化
		this.putFontSizeAtePost = BigDecimal.valueOf(22);
		// 宛先住所フォントサイズを初期化
		this.putFontSizeAteAddress = BigDecimal.valueOf(14);
		// 宛先氏名フォントサイズを初期化
		this.putFontSizeAte = BigDecimal.valueOf(20);
		// 差出人郵便番号フォントサイズを初期化
		this.putFontSizeSashiPost = BigDecimal.valueOf(11);
		// 差出人住所フォントサイズを初期化
		this.putFontSizeSashiAddress = BigDecimal.valueOf(11.5);
		// 差出人氏名フォントサイズを初期化
		this.putFontSizeSashi = BigDecimal.valueOf(12);
		// 宛先住所改行入力領域をクリア
		this.putTextAteAddress = StringUtils.EMPTY;
		// 宛先氏名改行入力領域をクリア
		this.putTextAte = StringUtils.EMPTY;
		// 差出人住所改行入力領域をクリア
		this.putTextSashiAddress = StringUtils.EMPTY;
		// 差出人氏名改行入力領域をクリア
		this.putTextSashi = StringUtils.EMPTY;
		// 変更前差出人をクリア
		this.preSenderCd = StringUtils.EMPTY;
		// 変更前顧客コードをクリア
		this.preKokyakuCd = null;
		// 変更前の印刷の種類１をクリア
		this.prePRegType1 = StringUtils.EMPTY;
		// 変更前の印刷の種類２をクリア
		this.prePRegType2 = StringUtils.EMPTY;
		// 変更前の印刷の向きをクリア
		this.prePutPrintDest = null;
		// 変更前のテキストの向きをクリア
		this.prePutTextDest = null;
		// 差出人住所の初期化領域をクリア
		this.putTextSashiAddressInit = StringUtils.EMPTY;
		// 差出人氏名の初期化領域をクリア
		this.putTextSashiInit = StringUtils.EMPTY;
	}
}
