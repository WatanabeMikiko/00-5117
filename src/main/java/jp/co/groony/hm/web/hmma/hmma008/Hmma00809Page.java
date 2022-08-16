/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma008;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PrintRegularType2Dao;
import jp.co.groony.hm.dto.DmSenderDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PrintRegularType2Dto;
import jp.co.groony.hm.dto.PrintUserTypeDto;
import jp.co.groony.hm.web.hmma.logic.DMPDFLogic;
import jp.co.groony.hm.web.hmma.logic.DMSashidashiLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;


/**
 * DM用紙の設定（裏面用）レイアウト
 * @author ikemoto
 *
 */
public class Hmma00809Page extends Hmma008Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	//子クラス用のロガー
    private static Logger clog = Logger.getLogger(Hmma00809Page.class);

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
	 * 差出人Dto
	 */
	@SubapplicationScope
	public DmSenderDto dmSenderDto;

	/**
	 * 変更前の差出人コード(会社コード＋差出人No)
	 */
	@SubapplicationScope
	public String preSenderCd;

	/**
	 * 差出人住所変更フラグ
	 */
	@SubapplicationScope
	public boolean dmsAddressConfirmFlg;

	/**
	 * 差出人氏名変更フラグ
	 */
	@SubapplicationScope
	public boolean dmsNameConfirmFlg;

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
	 * 用紙上余白
	 */
	@SubapplicationScope
	public float ueYohaku;

	/**
	 * 用紙下余白
	 */
	@SubapplicationScope
	public float shitaYohaku;

	/**
	 * 用紙左余白
	 */
	@SubapplicationScope
	public float hidariYohaku;

	/**
	 * 用紙右余白
	 */
	@SubapplicationScope
	public float migiYohaku;

	/**
	 * シール横幅
	 */
	@SubapplicationScope
	public float sheYoko;

	/**
	 * シール縦幅
	 */
	@SubapplicationScope
	public float sheTate;

	/**
	 * 宛名シール横間隔
	 */
	@SubapplicationScope
	public float horizonSP;

	/**
	 * 宛名シール上下間隔
	 */
	@SubapplicationScope
	public float verticalSP;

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
	 * フォント
	 */
	@SubapplicationScope
	public String putFont;

	/**
	 * フォント
	 */
	@SubapplicationScope
	public String putFontSave;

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
	 * 差出人郵便番号縦位置
	 */
	@SubapplicationScope
	public double putSashiAddNoY;

	/**
	 * 差出人郵便番号横位置
	 */
	@SubapplicationScope
	public double putSashiAddNoX;

	/**
	 * フォントリスト
	 */
	@PageScope
	public List<FormListDto> putFontItems;

	/**
	 * 太字
	 */
	@SubapplicationScope
	public boolean fontStyle;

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

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 印刷の種類１
	 */
	@SubapplicationScope
	public String pRegType1;

	/**
	 * 印刷の種類２
	 */
	@SubapplicationScope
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
	 * ラベルの数
	 */
	@SubapplicationScope
	public String dmLblCount;

	/**
	 * 差出人
	 */
	@SubapplicationScope
	public Integer pDmSender;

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
	 * 顧客一覧のIndex
	 */
	public int mgIndividualKokyakuIndex;

	/**
	 * 配信除外顧客リスト（モーダルウインドウにて設定される）
	 */
	@SubapplicationScope
	public List<KokyakuDto> mgExceptKokyakuItems;
	/**
	 * 個別指定顧客リスト（モーダルウインドウにて設定される）
	 */
	@SubapplicationScope
	public List<KokyakuDto> mgIndividualKokyakuItems;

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
	 * テンプレート選択画面オープン指示フラグ
	 */
	@PageScope
	public boolean openSelTempWindowFlg;

	/**
	 * 「2. 宛先の選択」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan2Flg = false;

	@SubapplicationScope
	public boolean stepLevel2;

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
	 * 用紙サイズ設定済み
	 */
	@PageScope
	public boolean setXYFlg = true;

	/**
	 * 用紙サイズ初期化
	 */
	@SubapplicationScope
	public boolean initFormFlg = false;

	/**
	 * 一覧から呼び出された
	 */
	@SubapplicationScope
	public boolean firstFlg;

	/**
	 * 印刷の種類①が宛名シール
	 */
	@PageScope
	public boolean sheeruFlg = false;


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00809Logic hmma00809Logic;

	/**
	 * 画面ロジック
	 */
	public transient Hmma008Logic hmma008Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma008_hmma00802";

	/**
	 * 宛名シール
	 */
	public PrintRegularType2Dao printRegularType2Dao;


	/**
	 *  PDF生成ロジック
	 */
	public transient DMPDFLogic dmPdfLogic;

	/**
	 *  DM差出人ロジック
	 */
	public DMSashidashiLogic dMSashidashiLogic;

	/**
	 *  サーブレッドコンテキスト
	 */
	private ServletContext sc;

	/**
	 * 宛先住所縦幅
	 */
	@SubapplicationScope
	public float putAteAddHeight;

	/**
	 * 宛先住所横幅
	 */
	@SubapplicationScope
	public float putAteAddWidth;

	/**
	 * 宛先縦幅
	 */
	@SubapplicationScope
	public float putAteHeight;

	/**
	 * 宛先横幅
	 */
	@SubapplicationScope
	public float putAteWidth;

	/**
	 * 後納マーク縦幅
	 */
	@SubapplicationScope
	public float putKouHeight;

	/**
	 * 後納マーク横幅
	 */
	@SubapplicationScope
	public float putKouWidth;

	/**
	 * 郵便番号マーク縦幅
	 */
	@SubapplicationScope
	public float putPostHeight;

	/**
	 * 郵便番号マーク横幅
	 */
	@SubapplicationScope
	public float putPostWidth;

	/**
	 * 差出人住所縦幅
	 */
	@SubapplicationScope
	public float putSashiAddHeight;

	/**
	 * 差出人住所横幅
	 */
	@SubapplicationScope
	public float putSashiAddWidth;

	/**
	 * 差出人縦幅
	 */
	@SubapplicationScope
	public float putSashiHeight;

	/**
	 * 差出人横幅
	 */
	@SubapplicationScope
	public float putSashiWidth;

	/**
	 * すべて印刷フラグ
	 */
	@PageScope
	public boolean allPrint;

	/**
	 * 差出人郵便番号縦幅
	 */
	@SubapplicationScope
	public float putSashiPostHeight;

	/**
	 * 差出人郵便番号横幅
	 */
	@SubapplicationScope
	public float putSashiPostWidth;

	/**
	 * 差出人郵便番号横幅
	 */
	@SubapplicationScope
	public Integer omoteUra;

	/**
	 * ファイル出力フラグ
	 */
	@PageScope
	public boolean blnOutPut;

	/**
	 * 画像アップロードtempフォルダー
	 */
	@PageScope
	public String imageTmpFolder = "";

	/**
	 * 画像アップロードtempフォルダー
	 */
	@PageScope
	public String wFilePath = "";

	/**
	 * 画像アップロードtempフォルダー
	 */
	@PageScope
	public String wFilePath2 = "";

	/**
	 * 画像アップロードtempフォルダー
	 */
	@PageScope
	public String wFilePath3 = "";

	/**
	 * 初回表示フラグ
	 */
	@PageScope
	public boolean initFlg;

	/**
	 * 表示データIndex
	 */
	@SubapplicationScope
	public Integer intIndex;

	/**
	 * 表示対象件数
	 */
	@PageScope
	public Integer intMaxIndex;

	/**
	 * 画面表示メッセージ1
	 */
	@PageScope
	public String pdfToImageInfo;

	@SubapplicationScope
	public boolean blnConf;



	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm")
	public Timestamp regDate;

	/**
	 *
	 */
	@PageScope
	public String kyaName;
	/**
	 * 一覧表示項目（住所）
	 */
	@PageScope
	public String kyaAddressDsp;

	/**
	 * 一覧表示項目(電話番号)
	 */
	@PageScope
	public String kyaTel1;

	/**
	 * 一覧表示項目(会員番号)
	 */
	@PageScope
	public String kyaKaiinNo;

	/**
	 * 顧客一覧の顧客区分個人フラグ　09-06-22matuda顧客区分による画面遷移制御追加
	 */
	@SubapplicationScope
	public boolean kojinFlg;

	/**
	 * 一覧項目（顧客コード）
	 */
	@SubapplicationScope
	public Integer kokyakuCd;

	/**
	 * プレビュー画像のファイルパス
	 */
	@PageScope
	public String preViewImgPath = "";

	/**
	 * 画面ロジック
	 */
	public transient Hmma00806Logic hmma00806Logic;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 前画面へ戻る
	 * @return
	 */
	public Class<?> doHmma00800() {
		//一覧画面に遷移
		return Hmma00800Page.class;
	}

	/**
	 * @return
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// ImageMagickを動かすサーバの設定パラメータ取得
		this.imageMagickRunOnApsrvFlg = getImageMagickRunOnApsvrFlg();

		stepLevel2 = true;

		//印刷の種類１が「宛名シール」の場合
		this.sheeruFlg = HmConst.DM_SHIIRU.equals(this.pRegType1);

		//呼び出し元が自画面の場合は処理しない
		if (!this.firstFlg && (this.previousViewId.indexOf("hmma00809") > 0
				|| this.previousViewId.indexOf("Hmma00809") > 0)) {
			//フォントリストの設定
			this.putFontItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_FONT_KBN);
    		//用紙設定画面で用紙が初期化されたらレイアウトの初期化表示
			//または、ユーザ定義用紙以外
    		if (initFormFlg || !HmConst.DM_USER_PAPER.equals(this.pRegType1)) {
    			initFormFlg = false;
    			//項目位置を初期表示する
    			this.setXYFlg = false;
    		}
    		//一覧から呼び出された
    		this.firstFlg = false;
			return null;
		}
		//用紙サイズが入力されていなければ登録されている値を取得
		//呼び出し元がHMMA00217の場合も同様
		if (this.firstFlg) {
			//テキスト横位置の初期値
        	this.putAteAddTP = HmConst.TEXT_LEFT;
        	this.putAteTP = HmConst.TEXT_LEFT;
        	this.putSashiAddTP = HmConst.TEXT_LEFT;
        	this.putSashiTP = HmConst.TEXT_LEFT;
			//最初の画面から呼び出された場合は用紙番号から用紙サイズを取得する。
			if ((this.firstFlg || this.previousViewId.indexOf("hmma00800") > 0 || this.previousViewId.indexOf("Hmma00800") > 0)) {
        		//印刷の種類１が「定形はがき」、「封筒」の場合は宛先を表示
        		//差出人は選択されていれば表示
        		if (HmConst.DM_HAGAKI.equals(this.pRegType1) || HmConst.DM_FUUTOU.equals(this.pRegType1)) {
        			this.putAtesaki = true;
        			if (this.pDmSender == null) {
        				this.putSashi = false;
        			} else {
        				this.putSashi = true;
        			}

        			//項目位置を初期表示する
        			this.setXYFlg = false;
        		//印刷の種類１が「宛名シール」の場合は差出人を非表示
        		} else if (HmConst.DM_SHIIRU.equals(this.pRegType1)) {
        			this.putAtesaki = true;
        			this.putSashi = false;

        			//項目位置を初期表示する
        			this.setXYFlg = false;
        			//初期値
                	this.horizonSP = 3;
                	this.verticalSP = 0;
        		//印刷の種類１が「ユーザ定義用紙」の場合は登録済の内容を取得
        		} else if (HmConst.DM_USER_PAPER.equals(this.pRegType1)) {
        			PrintUserTypeDto printUserTypeDto =
        				this.hmma00809Logic.getPrintUserType(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(pRegType2));
        			this.setPageInfo(printUserTypeDto);

        			//項目位置は登録されている値で表示する
            		this.setXYFlg = true;
        		}

        		//宛名シールの場合は用紙サイズを設定
        		if (this.sheeruFlg) {
        			PrintRegularType2Dto dto = printRegularType2Dao.selectById(this.pRegType1, this.pRegType2);
                	//用紙上余白
                	this.ueYohaku = dto.getUeYohaku();
                	//用紙左余白
                	this.hidariYohaku = dto.getHidariYohaku();
                	//シール横幅
                	this.sheYoko = dto.getSheYoko();
                	//シール縦幅
                	this.sheTate = dto.getSheTate();
                	//宛名シール横間隔
                	this.horizonSP = dto.getHorizonSP();
                	//宛名シール上下間隔
                	this.verticalSP = dto.getVerticalSP();
            		this.dmLblCount = dto.getLabelCnt().toString();
        		}
			}

		} else {
			//項目位置を初期表示する
			this.setXYFlg = false;

			//印刷の種類１が「ユーザ定義用紙」の場合は登録済の内容を取得
			if (HmConst.DM_USER_PAPER.equals(this.pRegType1)) {
				PrintUserTypeDto printUserTypeDto =
					this.hmma00809Logic.getPrintUserType(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(pRegType2));
				this.setPageInfo(printUserTypeDto);

				//項目位置は登録されている値で表示する
	    		this.setXYFlg = true;
			}
		}
		//フォントリストの設定
		this.putFontItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_FONT_KBN);

		//用紙設定画面で用紙が初期化されたらレイアウトの初期化表示
		//または、ユーザ定義用紙以外
		if (initFormFlg || !HmConst.DM_USER_PAPER.equals(this.pRegType1)) {
   			initFormFlg = false;
			//項目位置を初期表示する
			this.setXYFlg = false;
		}

		// 座標更新について再確認
		if (!this.setXYFlg) {
			this.confirmXyFlg();
		}

		//一覧から呼び出された
   		this.firstFlg = false;

    	//切手スペース
    	this.putPostSp = true;
    	//宛先なし
    	this.putAtesaki = false;
    	//差出人あり
    	this.putSashi = true;


   		this.pdfToImageInfo = "処理中です、しばらくお待ちください。";
   		if (this.intIndex == null) {
   			this.intIndex = 0;
   		}

   		initFlg = false;
		return null;
	}


	public Class<?> doMakePdf() throws Exception {

		this.dmPdfLogic.setSc(this.sc);
    	this.dmPdfLogic.setResponse(this.response);

    	this.omoteUra = 1;
		if (GrStr.isBlank(this.imageTmpFolder)) {
			this.imageTmpFolder = "temp" + File.separator +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
		}
		//ファイル名
		String upfnbase = "fn" + GrStr.getRandomStr();

		String upfn =  upfnbase + "basePdf.pdf";
    	String upfn2 = upfnbase + "convimage.jpg";

		//アップロードパス生成
		this.wFilePath = this.hmma00809Logic.getUpLoadImgDeskPath(this.imageTmpFolder, upfn);
		this.wFilePath2 = this.hmma00809Logic.getUpLoadImgDeskPath(this.imageTmpFolder, upfn2);

		//プレビュー画像のパス
		this.preViewImgPath = HmConst.DM_IMAGE_FOLDER_NAME + File.separator + this.imageTmpFolder + File.separator + upfn2;

    	this.dmPdfLogic.setSc(this.sc);
    	this.dmPdfLogic.setResponse(this.response);

    	//用紙の属性
    	this.dmPdfLogic.setPutAddNoX(this.fputAddNoX);
    	this.dmPdfLogic.setPutAddNoY(this.fputAddNoY);
    	this.dmPdfLogic.setPutAddWaku(this.putAddWaku);
    	this.dmPdfLogic.setPutAteAddHeight(this.putAteAddHeight);
    	this.dmPdfLogic.setPutAteAddWidth(this.putAteAddWidth);
    	this.dmPdfLogic.setPutAteHeight(this.putAteHeight);
    	this.dmPdfLogic.setPutAtesaki(false);//(this.putAtesaki);
    	this.dmPdfLogic.setPutAtesakiAddX(this.fputAtesakiAddX);
    	this.dmPdfLogic.setPutAtesakiAddY(this.fputAtesakiAddY);
    	this.dmPdfLogic.setPutAtesakiX(this.fputAtesakiX);
    	this.dmPdfLogic.setPutAtesakiY(this.fputAtesakiY);
    	this.dmPdfLogic.setPutAteWidth(this.putAteWidth);
    	this.dmPdfLogic.setPutFont(this.putFont);
    	if (this.putFont != null) {
    		this.putFontSave = this.putFont;
    	}
    	this.dmPdfLogic.setPutFormX(this.fputFormX);
    	this.dmPdfLogic.setPutFormY(this.fputFormY);
    	this.dmPdfLogic.setPutKouHeight(this.putKouHeight);
    	this.dmPdfLogic.setPutKouWidth(this.putKouWidth);
    	this.dmPdfLogic.setPutKouX(this.fputKouX);
    	this.dmPdfLogic.setPutKouY(this.fputKouY);
    	this.dmPdfLogic.setPutPostHeight(this.putPostHeight);
    	this.dmPdfLogic.setPutPostSp(this.putPostSp);
    	this.dmPdfLogic.setPutPostWidth(this.putPostWidth);
    	this.dmPdfLogic.setPutPrintDest(this.putPrintDest);
    	this.dmPdfLogic.setPutSashi(this.putSashi);
    	this.dmPdfLogic.setPutSashiAddHeight(this.putSashiAddHeight);
    	this.dmPdfLogic.setPutSashiAddWidth(this.putSashiAddWidth);
    	this.dmPdfLogic.setPutSashiAddX(this.fputSashiAddX);
    	this.dmPdfLogic.setPutSashiAddY(this.fputSashiAddY);
    	this.dmPdfLogic.setPutSashiHeight(this.putSashiHeight);
    	this.dmPdfLogic.setPutSashiWidth(this.putSashiWidth);
    	this.dmPdfLogic.setPutSashiX(this.fputSashiX);
    	this.dmPdfLogic.setPutSashiY(this.fputSashiY);
    	this.dmPdfLogic.setPutTextDest(this.putTextDest);
    	this.dmPdfLogic.setAllPrint(this.allPrint);
    	this.dmPdfLogic.setPRegType1(this.pRegType1);
    	this.dmPdfLogic.setPRegType2(this.pRegType2);
    	this.dmPdfLogic.setDmLblCount(this.dmLblCount);

    	this.dmPdfLogic.setUeYohaku(this.ueYohaku);
    	this.dmPdfLogic.setShitaYohaku(this.shitaYohaku);
    	this.dmPdfLogic.setHidariYohaku(this.hidariYohaku);
    	this.dmPdfLogic.setMigiYohaku(this.migiYohaku);
    	this.dmPdfLogic.setSheYoko(this.sheYoko);
    	this.dmPdfLogic.setSheTate(this.sheTate);
    	this.dmPdfLogic.setHorizonSP(this.horizonSP);
    	this.dmPdfLogic.setVerticalSP(this.verticalSP);

    	this.dmPdfLogic.setPutAteAddTP(GrStr.nullChanged(this.putAteAddTP,"0"));
    	this.dmPdfLogic.setPutAteTP(GrStr.nullChanged(this.putAteTP,"0"));
    	this.dmPdfLogic.setPutSashiAddTP(GrStr.nullChanged(this.putSashiAddTP,"0"));
    	this.dmPdfLogic.setPutSashiTP(GrStr.nullChanged(this.putSashiTP,"0"));

    	this.dmPdfLogic.setPutSashiAddNoY(this.fputSashiAddNoY);
    	this.dmPdfLogic.setPutSashiAddNoX(this.fputSashiAddNoX);
    	this.dmPdfLogic.setPutSashiPostHeight(this.putSashiPostHeight);
    	this.dmPdfLogic.setPutSashiPostWidth(this.putSashiPostWidth);
    	this.dmPdfLogic.setOmoteUra(this.omoteUra);
    	this.dmPdfLogic.setFontStyle(this.fontStyle);
    	this.dmPdfLogic.setBlnOutPut(true);
    	this.dmPdfLogic.setStrPdfFilePath(wFilePath);
    	this.dmPdfLogic.setIntIndex(this.intIndex);
		//this.dmPdfLogic.setBlnOutPut(this.blnOutPut);

    	//空白の顧客
    	KokyakuDto kokyakuDto = new KokyakuDto();
    	List<KokyakuDto> kList = new ArrayList<KokyakuDto>();

    	//１ページ１０面
    	if (HmConst.DM_SHIIRU_10MEN.equals(this.dmLblCount)) {
    		//10枚出力
    		for (int i = 0; i < 10; i++) {
    			kList.add(kokyakuDto);
    		}
    	//１ページ１２面
    	} else if (HmConst.DM_SHIIRU_12MEN.equals(this.dmLblCount)) {
    		//12枚出力
    		for (int i = 0; i < 12; i++) {
    			kList.add(kokyakuDto);
    		}
    	//１ページ14面
    	} else if (HmConst.DM_SHIIRU_14MEN.equals(this.dmLblCount)) {
    		//14枚出力
    		for (int i = 0; i < 14; i++) {
    			kList.add(kokyakuDto);
    		}
    	//１ページ16面
    	} else if (HmConst.DM_SHIIRU_16MEN.equals(this.dmLblCount)) {
    		//16枚出力
    		for (int i = 0; i < 16; i++) {
    			kList.add(kokyakuDto);
    		}
    	//１ページ15面
    	} else if (HmConst.DM_SHIIRU_15MEN_THREE.equals(this.dmLblCount)) {
    		//15枚出力
    		for (int i = 0; i < 15; i++) {
    			kList.add(kokyakuDto);
    		}
    	//１ページ18面
    	} else if (HmConst.DM_SHIIRU_18MEN_THREE.equals(this.dmLblCount)) {
    		//18枚出力
    		for (int i = 0; i < 18; i++) {
    			kList.add(kokyakuDto);
    		}
    	//１ページ21面
    	} else if (HmConst.DM_SHIIRU_21MEN_THREE.equals(this.dmLblCount)) {
    		//21枚出力
    		for (int i = 0; i < 21; i++) {
    			kList.add(kokyakuDto);
    		}
    	//１ページ24面
    	} else if (HmConst.DM_SHIIRU_24MEN_THREE.equals(this.dmLblCount)) {
    		//24枚出力
    		for (int i = 0; i < 24; i++) {
    			kList.add(kokyakuDto);
    		}
    	} else {
    	//その他用紙は1枚出力
   			kList.add(kokyakuDto);
    	}
    	dmPdfLogic.setAtesakiDataList(kList);

    	//差出人
        //編集内容が有る場合はそちらを表示
		if (!GrStr.isBlank(dmsCoName) || !GrStr.isBlank(dmsBusyo) ||
        	!GrStr.isBlank(dmsBuka) || !GrStr.isBlank(dmsName) || !GrStr.isBlank(dmsPostNo1) ||
        	!GrStr.isBlank(dmsAddcd) || !GrStr.isBlank(dmsAddress1) || !GrStr.isBlank(dmsAddress2) ||
        	!GrStr.isBlank(dmsAddress3) || !GrStr.isBlank(dmsTel1)) {
            this.dmSenderDto = new DmSenderDto();
            this.dmSenderDto.setCompanyCd(this.hansokuUserDto.getCompanyCd());
            this.dmSenderDto.setDmsNo(this.pDmSender);
        	//会社名
			if (!GrStr.isBlank(this.dmsCoName)) {
				this.dmSenderDto.setDmsCoName(this.dmsCoName);
				this.dmSenderDto.setDmsCoNameFlg(true);
			}
        	//部署
			if (!GrStr.isBlank(this.dmsBusyo)) {
				this.dmSenderDto.setDmsBusyo(this.dmsBusyo);
				this.dmSenderDto.setDmsBusyoFlg(true);
			}
        	//部課名
			if (!GrStr.isBlank(this.dmsBuka)) {
				this.dmSenderDto.setDmsBuka(this.dmsBuka);
				this.dmSenderDto.setDmsBusyoFlg(true);
			}
        	//名前
			if (!GrStr.isBlank(this.dmsName)) {
				this.dmSenderDto.setDmsName(this.dmsName);
				this.dmSenderDto.setDmsNameFlg(true);
			}
        	//郵便番号
			if (!GrStr.isBlank(this.dmsPostNo1)) {
				this.dmSenderDto.setDmsPostNo1(this.dmsPostNo1);
				this.dmSenderDto.setDmsPostNo(this.dmsPostNo1);
				this.dmSenderDto.setDmsAddressFlg(true);
			}
        	//都道府県
			if (!GrStr.isBlank(this.dmsAddcd)) {
				this.dmSenderDto.setDmsAddCd(this.dmsAddcd);
				this.dmSenderDto.setDmsAddressFlg(true);
			}
        	//市・区
			if (!GrStr.isBlank(this.dmsAddress1)) {
				this.dmSenderDto.setDmsAddress1(this.dmsAddress1);
				this.dmSenderDto.setDmsAddressFlg(true);
			}
        	//番地
			if (!GrStr.isBlank(this.dmsAddress2)) {
				this.dmSenderDto.setDmsAddress2(this.dmsAddress2);
				this.dmSenderDto.setDmsAddressFlg(true);
			}
        	//アパート・マンション
			if (!GrStr.isBlank(this.dmsAddress3)) {
				this.dmSenderDto.setDmsAddress3(this.dmsAddress3);
				this.dmSenderDto.setDmsAddressFlg(true);
			}
        	//電話番号
			if (!GrStr.isBlank(this.dmsTel1)) {
				this.dmSenderDto.setDmsTel1(this.dmsTel1);
				this.dmSenderDto.setDmsTel(this.dmsTel1);
				this.dmSenderDto.setDmsTelFlg(true);
			}

	        if (this.dmsNameConfirmFlg) {
				// 差出人氏名の取得
		        this.putTextSashi = this.getSashiName();
		        this.dmsNameConfirmFlg = false;
	        }

	        if (this.dmsAddressConfirmFlg) {
		        // 差出人住所の取得
		        this.putTextSashiAddress = this.getSashiAddress();
		        this.dmsAddressConfirmFlg = false;
	        }
		} else {
			this.dmSenderDto = this.hmma00806Logic.getDmSender(this.getHansokuUserDto().getCompanyCd(), pDmSender);
		}

		// 変更前差出人コードを取得
		// 変更前顧客と現在選択の顧客が違う場合
		String senderCd = String.valueOf(dmSenderDto.getCompanyCd()) + String.valueOf(dmSenderDto.getDmsNo());
		if (!senderCd.equals(this.preSenderCd)) {
			// 差出人住所改行入力領域をクリア
			this.putTextSashiAddress = StringUtils.EMPTY;
			// 差出人氏名改行入力領域をクリア
			this.putTextSashi = StringUtils.EMPTY;
	    	// 差出人住所→初期化用保持
			this.putTextSashiAddressInit = this.getSashiAddress();
			// 差出人氏名→初期化保持
			this.putTextSashiInit = this.getSashiName();
		}
		// 変更前差出人コードを保持
		this.preSenderCd = String.valueOf(dmSenderDto.getCompanyCd()) + String.valueOf(dmSenderDto.getDmsNo());

    	// #602 宛名印刷改修 Add
    	this.dmPdfLogic.setPutFontSizeSashiPost(this.putFontSizeSashiPost);
    	this.dmPdfLogic.setPutFontSizeSashiAddress(this.putFontSizeSashiAddress);
    	this.dmPdfLogic.setPutFontSizeSashi(this.putFontSizeSashi);
    	this.dmPdfLogic.setPutTextSashiAddress(this.putTextSashiAddress);
    	this.dmPdfLogic.setPutTextSashi(this.putTextSashi);

    	dmPdfLogic.setDmSenderDto(this.dmSenderDto);

    	//PDFの出力
    	dmPdfLogic.exec();

    	convertPdfToImage();
		this.wFilePath3 = getUpLoadImgUrl(this.imageTmpFolder, upfn2);

    	return null;
	}


	public void convertPdfToImage() throws Exception {
		// 変換
		Integer intLoop = 0;
		try {
		File file = new File(this.wFilePath);
		// pdfが読み込み可能になるまでループ
		do {
    		// 規定回数に達した場合ループを抜ける
			if (intLoop == 1000000) {
				clog.error("■■■ループ回数が1000000に到達");
				break;
			}
			intLoop++;
		} while (file.canRead() == false);

		// ファイル名の後ろの[No]がページ指定、指定しない場合で変換元が複数ページの場合filename_1のようにファイル名の後に番号が付く

		String cmdline = null;
		if (hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY).equals("http://localhost:8080/")) {
			// Windows環境下でのテスト用
			cmdline = hmProp.rPropStr(HmConst.HMMA_IMAGEMAGICK_PATH) + " " + this.wFilePath + " " + this.wFilePath2;
			try {
				Integer result = hmma00809Logic.doProcOnApSvr(cmdline, 10);
				if (result != 0) {
					clog.error("■■■Shell Command returns error (" + cmdline + ") = " + result.toString());
				}
			} catch(Exception e) {
				clog.error("■■■doProcOnApSvr() throws " + e.getClass().getSimpleName());
			}
		} else {
			// Linux環境下
			cmdline = hmProp.rPropStr(HmConst.HMMA_IMAGEMAGICK_PATH) + " " + this.wFilePath + " " + this.wFilePath2;
			if (true == this.imageMagickRunOnApsrvFlg) {
				// APサーバでImageMagickを実行する
				try {
					Integer result = hmma00809Logic.doProcOnApSvr(cmdline, 10);
					if (result != 0) {
						clog.error("■■■Shell Command returns error (" + cmdline + ") = " + result.toString());
					}
				} catch(Exception e) {
					clog.error("■■■doProcOnApSvr() throws " + e.getClass().getSimpleName());
				}
			} else {
				// NFSサーバでImageMagickを実行する
				hmma00809Logic.doProc(cmdline);
				intLoop = 0;
		    	//HTML表示時に画像生成が追いついてないことがあったので読み込み可能になるまでループ
		    	file = new File(this.wFilePath2);
		    	do {
		    		// 規定回数に達した場合ループを抜ける
					if (intLoop == 1000000) {
						clog.error("■■■ループ回数が1000000に到達");
						break;
					}
					intLoop++;
				} while (file.canRead() == false);
			}
		}
		//clog.error("■■■ImageMagick実行コマンド" + hmProp.rPropStr(HmConst.HMMA_IMAGEMAGICK_PATH) + " " + this.wFilePath + " " + this.wFilePath2);

		file = new File(wFilePath);
		if (file.exists()){
			file.delete();
		}

		} catch (IOException e) {
			clog.error("■■■ImageMagick：" + e.getMessage());
		}
	}


	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo(PrintUserTypeDto dto){

//        this.putFormY = dto.getPutFormY(); 									//'用紙縦サイズ';
//        this.putFormX = dto.getPutFormX(); 									//'用紙横サイズ';
//        this.putPrintDest = dto.isPutPrintDest(); 							//'印刷向き';
//        this.putTextDest = dto.isPutTextDest(); 								//'テキスト向き';
//        this.putAddWaku = dto.getPutAddWaku(); 								//'郵便番号枠';
//        this.putPostSp = dto.isPutPostSp(); 									//'切手スペース';
//        this.putAtesaki = dto.isPutAtesaki(); 								//'宛先';
//        this.putSashi = dto.isPutSashi(); 									//'差出人';
//        this.putKouY = dto.getPutKouY(); 										//'後納縦位置';
//        this.putKouX = dto.getPutKouX(); 										//'後納横位置';
//        this.putAddNoY = dto.getPutAddNoY(); 									//'郵便番号縦位置';
//        this.putAddNoX = dto.getPutAddNoX(); 									//'郵便番号横位置';
//        this.putAtesakiY = dto.getPutAtesakiY(); 								//'宛先縦位置';
//        this.putAtesakiX = dto.getPutAtesakiX(); 								//'宛先横位置';
//        this.putAtesakiAddY = dto.getPutAtesakiAddY(); 								//'宛先住所縦位置';
//        this.putAtesakiAddX = dto.getPutAtesakiAddX(); 								//'宛先住所横位置';
//        this.putSashiY = dto.getPutSashiY(); 									//'差出人縦位置';
//        this.putSashiX = dto.getPutSashiX(); 									//'差出人横位置';
//        this.putSashiAddY = dto.getPutSashiAddY(); 									//'差出人住所縦位置';
//        this.putSashiAddX = dto.getPutSashiAddX(); 									//'差出人住所横位置';
//        this.putFont = dto.getPutFont(); 										//'フォント';
//        this.putAteTP = dto.getPutAtesakiTextP(); 										//'宛名テキスト表示位置';
//        this.putAteAddTP = dto.getPutAtesakiAddTextP(); 										//'宛名住所テキスト表示位置';
//        this.putSashiTP = dto.getPutSashiTextP(); 										//'差出人テキスト表示位置';
//        this.putSashiAddTP = dto.getPutSashiAddTextP(); 										//'差出人住所テキスト表示位置';
//        this.putSashiAddNoX = dto.getPutSashiAddNoX();			//差出人郵便番号横位置
//        this.putSashiAddNoY = dto.getPutSashiAddNoY();			//差出人郵便番号横位置


		String strVar = "";

        this.putFormY = dto.getPutFormY(); 									//'用紙縦サイズ';
        strVar = String.valueOf(this.putFormY);
        this.fputFormY = Float.parseFloat(strVar);

        this.putFormX = dto.getPutFormX(); 									//'用紙横サイズ';
        strVar = String.valueOf(this.putFormX);
        this.fputFormX = Float.parseFloat(strVar);

        this.putPrintDest = dto.isPutPrintDest(); 							//'印刷向き';
        this.putTextDest = dto.isPutTextDest(); 								//'テキスト向き';
        this.putAddWaku = dto.getPutAddWaku(); 								//'郵便番号枠';
        this.putPostSp = dto.isPutPostSp(); 									//'切手スペース';
        this.putAtesaki = dto.isPutAtesaki(); 								//'宛先';
        this.putSashi = dto.isPutSashi(); 									//'差出人';

        this.putKouY = dto.getPutKouY(); 										//'後納縦位置';
        strVar = String.valueOf(this.putKouY);
        this.fputKouY = Float.parseFloat(strVar);

        this.putKouX = dto.getPutKouX(); 										//'後納横位置';
        strVar = String.valueOf(this.putKouX);
        this.fputKouX = Float.parseFloat(strVar);

        this.putAddNoY = dto.getPutAddNoY(); 									//'郵便番号縦位置';
        strVar = String.valueOf(this.putAddNoY);
        this.fputAddNoY = Float.parseFloat(strVar);

        this.putAddNoX = dto.getPutAddNoX(); 									//'郵便番号横位置';
        strVar = String.valueOf(this.putAddNoX);
        this.fputAddNoX = Float.parseFloat(strVar);

        this.putAtesakiY = dto.getPutAtesakiY(); 								//'宛先縦位置';
        strVar = String.valueOf(this.putAtesakiY);
        this.fputAtesakiY = Float.parseFloat(strVar);

        this.putAtesakiX = dto.getPutAtesakiX(); 								//'宛先横位置';
        strVar = String.valueOf(this.putAtesakiX);
        this.fputAtesakiX = Float.parseFloat(strVar);

        this.putAtesakiAddY = dto.getPutAtesakiAddY(); 								//'宛先住所縦位置';
        strVar = String.valueOf(this.putAtesakiAddY);
        this.fputAtesakiAddY = Float.parseFloat(strVar);

        this.putAtesakiAddX = dto.getPutAtesakiAddX(); 								//'宛先住所横位置';
        strVar = String.valueOf(this.putAtesakiAddX);
        this.fputAtesakiAddX = Float.parseFloat(strVar);

        this.putSashiY = dto.getPutSashiY(); 									//'差出人縦位置';
        strVar = String.valueOf(this.putSashiY);
        this.fputSashiY = Float.parseFloat(strVar);

        this.putSashiX = dto.getPutSashiX(); 									//'差出人横位置';
        strVar = String.valueOf(this.putSashiX);
        this.fputSashiX = Float.parseFloat(strVar);

        this.putSashiAddY = dto.getPutSashiAddY(); 									//'差出人住所縦位置';
        strVar = String.valueOf(this.putSashiAddY);
        this.fputSashiAddY = Float.parseFloat(strVar);

        this.putSashiAddX = dto.getPutSashiAddX(); 									//'差出人住所横位置';
        strVar = String.valueOf(this.putSashiAddX);
        this.fputSashiAddX = Float.parseFloat(strVar);

        this.putFont = dto.getPutFont(); 										//'フォント';
        this.putAteTP = dto.getPutAtesakiTextP(); 										//'宛名テキスト表示位置';
        this.putAteAddTP = dto.getPutAtesakiAddTextP(); 										//'宛名住所テキスト表示位置';
        this.putSashiTP = dto.getPutSashiTextP(); 										//'差出人テキスト表示位置';
        this.putSashiAddTP = dto.getPutSashiAddTextP(); 										//'差出人住所テキスト表示位置';

        this.putSashiAddNoX = dto.getPutSashiAddNoX();			//差出人郵便番号横位置
        strVar = String.valueOf(this.putSashiAddNoX);
        this.fputSashiAddNoX = Float.parseFloat(strVar);

        this.putSashiAddNoY = dto.getPutSashiAddNoY();			//差出人郵便番号横位置
        strVar = String.valueOf(this.putSashiAddNoY);
        this.fputSashiAddNoY = Float.parseFloat(strVar);

		this.putFontSizeSashiPost = dto.getPutFontSizeSashiPost();			//差出人郵便番号フォントサイズ
		this.putFontSizeSashiAddress = dto.getPutFontSizeSashiAddress();	//差出人住所フォントサイズ
		this.putFontSizeSashi = dto.getPutFontSizeSashi();					//差出人氏名フォントサイズ
		this.fontStyle = dto.isPutFontStyle();								//フォント（太字）

	}
	/**
	 * @return
	 */
	public Class<?> prerender() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

        //レイアウト情報設定
        this.setInfoForLayout();

        this.putFontItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_FONT_KBN);

        //前画面での情報が入力されていればリンクを有効にする
    	//「2. DM用紙の選択」のリンクを有効にするか否か
        if (this.stepLevel2 == true) {
        	this.pan2Flg = true;
        } else {
        	this.pan2Flg = false;
        }

		//権限設定
		this.setAuthority(PAGE_ID);
		if (this.blnConf == true) {
			this.blnConf = false;
			this.initFlg = true;
			this.doMakePdf();
		}

		return null;
	}

	public Class<?> doSelectedDetail() throws Exception {

		this.intIndex = this.mgIndividualKokyakuIndex;

		// 表示されている画像元のpdfを削除
		File file = new File(wFilePath);
		if (file.exists()){
			file.delete();
		}

		//表示されている画像を削除
		file = new File(wFilePath2);
		if (file.exists()){
			file.delete();
		}

		// 画像表示URL初期化
		this.wFilePath3 = "";
		preViewImgPath = "";

 		this.doMakePdf();
		return null;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * @return
	 */
	public Class<?> doHmma00803() {
		return Hmma00803Page.class;
	}


	/**
	 *
	 * @param response
	 */
	public void setResponse(HttpServletResponse response) {
		this.response = response;
	}

	public void setSc(ServletContext sc) {
		this.sc = sc;
	}

	/**
	 * 設定画面へ遷移
	 * @return
	 */
	public Class<?> doHmma00802() {
		return Hmma00802Page.class	;
	}

	/**
	 * テンプレート選択画面オープン指示
	 *
	 */
	public Class<?> doOperationOpenSelTempWindow() {
		this.openSelTempWindowFlg = true;
		return Hmma00802Page.class	;
	}

	/**
	 * 差出人の編集
	 *
	 */
	public Class<?> doSenderEdit() {
		return Hmma00811Page.class;
	}

	/**
	 * アップロード画像のURLを返す
	 */
	public String getUpLoadImgUrl(String imageTmpFolder, String upfn) throws IOException {

		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.DM_IMAGE_FOLDER_NAME + "/" +
			imageTmpFolder.replace("\\", "/") + "/" +
			upfn;
	}

	/**
	 * アップロード画像のURLをセット
	 * @throws IOException
	 */
	public String getpdfToImageSrc() throws IOException {

		if (this.preViewImgPath != null) {
			if (this.preViewImgPath != "") {
				return this.hmCommonLogic.getViewUrl() + "hmma/hmma090/hmma09099.html?dataPath=" + this.preViewImgPath + "&newwindow=true";
			}
		}

		return "../../../img/dm/dummy.jpg";
	}

	/**
	 *  処理中メッセージ表示ダイナミックプロパティ
	 * @return
	 */
	public String getpdfToImageInfoStyle() {
		String strVar="";
		if (this.wFilePath3 != null) {
			if (this.wFilePath3 != "") {
				strVar = "display:none;";
			}
		}
		return strVar;
	}

	/**
	 * 前へボタンダイナミックプロパティ
	 * @return
	 */
	public boolean getdoPrevImageButtonDisabled() {
		boolean blnVar = true;
		if (this.wFilePath3 != null) {
			if (this.wFilePath3 != "") {
				blnVar = false;
			}
		}
		return blnVar;
	}

	/**
	 * 次へボタンダイナミックプロパティ
	 * @return
	 */
	public boolean getdoNextImageButtonDisabled() {
		boolean blnVar = true;
		if (this.wFilePath3 != null) {
			if (this.wFilePath3 != "") {
				blnVar = false;
			}
		}
		return blnVar;
	}

	/**
	 * レイアウト設定ボタンダイナミックプロパティ
	 * @return
	 */
	public boolean getdoOperationOpenSelTempWindowDisabled() {
		boolean blnVar = true;
		if (this.wFilePath3 != null) {
			if (this.wFilePath3 != "") {
				blnVar = false;
			}
		}
		return blnVar;
	}

	/**
	 * レイアウト設定ボタンダイナミックプロパティ
	 * @return
	 */
	public String getdoOperationOpenSelTempWindowLinkClass() {

		if (!this.getdoOperationOpenSelTempWindowDisabled()) {
			return "btn btn_7c fleft";
		} else {
			return "btn btn_7c_disabled fleft";
		}
	}

	/**
	 * 差出人編集ボタンダイナミックプロパティ
	 * @return
	 */
	public boolean getdoSenderEditDisabled() {
		if (this.putSashi) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 差出人編集ボタンダイナミックプロパティ
	 * @return
	 */
	public String getdoSenderEditLinkClass() {

		if (!this.getdoSenderEditDisabled()) {
			return "btn btn_7c fleft";
		} else {
			return "btn btn_7c_disabled fleft";
		}
	}

	/**
	 * 印刷ボタンダイナミックプロパティ
	 * @return
	 */
	public String getdoPrintPdfLinkClass() {
		if (this.wFilePath3 != null) {
			if (this.wFilePath3 != "") {
				return "btn btn_13c bold mr2 fleft";
			}
		}
		return "btn btn_13c_disabled bold mr2 fleft";
	}

	/**
	 * step1と2の矢印画像
	 * @return　
	 */
	public String getstep1to2ImgSrc() {

        if (this.pan2Flg) {
        	return "../../../img/hmma/step/step_end_on.gif";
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
        	return "stepOn";
        } else {
        	return "stepEnd";
        }
	}


	/**
	 *  顧客リストの住所ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKyaAddTpTitle() {
		return this.mgIndividualKokyakuItems.get(this.mgIndividualKokyakuIndex).getKyaAddressDsp();
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getmgIndividualKokyakurowStyleClass() {
		return (this.mgIndividualKokyakuIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 編集ボタンオンクリックイベント
	 * @return
	 */
	public String getdoselectedDetailLinkOnclick() {
		return 	"setRenderStyle('includeChildBody:hmma00809Form:mgIndividualKokyakuItems:" + this.mgIndividualKokyakuIndex + ":doSelectedDetail');";
	}

	/**
	 * 座標再設置を確認する
	 */
	private void confirmXyFlg() {

		boolean isConfirmXyFlg = false;

		// 印刷の種類１が変わった場合は初期位置をクリアする
		isConfirmXyFlg = !this.pRegType1.equals(this.prePRegType1);

		// 印刷の種類２が変わった場合は初期位置をクリアする
		if (!isConfirmXyFlg) {
			isConfirmXyFlg = !this.pRegType2.equals(this.prePRegType2) ;
		}

		if (!isConfirmXyFlg) {
			// 印刷の向き(disableの場合、postされてこないのでnullチェック)
			if (this.putPrintDest != null) {
				// 印刷の向きが変わったら初期位置変更
				isConfirmXyFlg = !this.putPrintDest.equals(this.prePutPrintDest);
			} else {
				// 変更前印刷の向きが存在する場合初期位置変更
				isConfirmXyFlg = this.prePutPrintDest != null;
			}
		}

		if (!isConfirmXyFlg) {
			// テキストの向き(disableの場合、postされてこないのでnullチェック)
			if (this.putTextDest != null) {
				// テキストの向きが変わったら初期位置変更
				isConfirmXyFlg = !this.putTextDest.equals(this.prePutTextDest);
			} else {
				// 変更前印刷の向きが存在する場合初期位置変更
				isConfirmXyFlg = this.prePutTextDest != null;
			}
		}

		// 用紙や向きなど変わっていなければ再設定無し
		if (!isConfirmXyFlg) {
			this.setXYFlg = true;
		}

		// 変更前の値を設定
		this.prePRegType1 = this.pRegType1;
		this.prePRegType2 = this.pRegType2;
		this.prePutPrintDest = this.putPrintDest;
		this.prePutTextDest = this.putTextDest;

	}

	/**
	 * 差出人住所を取得する。
	 * @return 差出人住所
	 */
	private String getSashiAddress() {

        // 差出人Dto
        this.dMSashidashiLogic.setDmSenderDto(this.dmSenderDto);
		// 印刷の種類①
        this.dMSashidashiLogic.setPRegType1(this.pRegType1);
		// テキストの向き
        this.dMSashidashiLogic.setPutTextDest(false);
		// フォントの種類
        this.dMSashidashiLogic.setPutFont(this.putFont);

        return this.dMSashidashiLogic.getAddress();
	}

	/**
	 * 差出人氏名を取得する。
	 * @return 差出人氏名
	 */
	private String getSashiName() {

        // 差出人Dto
        this.dMSashidashiLogic.setDmSenderDto(this.dmSenderDto);
		// 印刷の種類①
        this.dMSashidashiLogic.setPRegType1(this.pRegType1);
		// テキストの向き
        this.dMSashidashiLogic.setPutTextDest(false);
		// フォントの種類
        this.dMSashidashiLogic.setPutFont(this.putFont);

        return this.dMSashidashiLogic.getName();
	}
}
