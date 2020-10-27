/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma008;

import java.math.BigDecimal;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.DoubleRange;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.PrintRegularType2Dao;
import jp.co.groony.hm.dao.PrintUserSealDao;
import jp.co.groony.hm.dto.DmSenderDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PrintRegularType2Dto;
import jp.co.groony.hm.dto.PrintUserSealDto;
import jp.co.groony.hm.dto.PrintUserTypeDto;
import jp.co.groony.hm.web.hmma.logic.DMAtesakiLogic;
import jp.co.groony.hm.web.hmma.logic.DMSashidashiLogic;
import jp.co.groony.util.GrDate;


/**
 * DM用紙の設定（表面用）レイアウト
 * @author ikemoto
 */
public class Hmma00802Page extends Hmma008Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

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
	@DoubleRange(minimum = 0)
	public float ueYohaku;

	/**
	 * 用紙下余白
	 */
	@SubapplicationScope
	@DoubleRange(minimum = 0)
	public float shitaYohaku;

	/**
	 * 用紙左余白
	 */
	@SubapplicationScope
	@DoubleRange(minimum = 0)
	public float hidariYohaku;

	/**
	 * 用紙右余白
	 */
	@SubapplicationScope
	@DoubleRange(minimum = 0)
	public float migiYohaku;

	/**
	 * シール横幅
	 */
	@SubapplicationScope
	@DoubleRange(minimum = 0)
	public float sheYoko;

	/**
	 * シール縦幅
	 */
	@SubapplicationScope
	@DoubleRange(minimum = 0)
	public float sheTate;

	/**
	 * 宛名シール横間隔
	 */
	@SubapplicationScope
	@DoubleRange(minimum = 0)
	public float horizonSP;

	/**
	 * 宛名シール上下間隔
	 */
	@SubapplicationScope
	@DoubleRange(minimum = 0)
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
	 * 郵便番号枠
	 */
	@SubapplicationScope
	public String putAddWaku;

	/**
	 * ポストカード上部記載文字
	 */
	@SubapplicationScope
	public String putPostCardStr;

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
	@Required
	@SubapplicationScope
	public String putFont;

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

	@SubapplicationScope
	public boolean fontStyle;

	/**
	 * 宛先郵便番号フォントサイズ
	 */
	@SubapplicationScope
	@NumberLength(fractionMax = 1, integralMax = 2)
	public BigDecimal putFontSizeAtePost;

	/**
	 * 宛先住所フォントサイズ
	 */
	@SubapplicationScope
	@NumberLength(fractionMax = 1, integralMax = 2)
	public BigDecimal putFontSizeAteAddress;

	/**
	 * 宛先氏名フォントサイズ
	 */
	@SubapplicationScope
	@NumberLength(fractionMax = 1, integralMax = 2)
	public BigDecimal putFontSizeAte;

	/**
	 * 差出人郵便番号フォントサイズ
	 */
	@SubapplicationScope
	@NumberLength(fractionMax = 1, integralMax = 2)
	public BigDecimal putFontSizeSashiPost;

	/**
	 * 差出人住所フォントサイズ
	 */
	@SubapplicationScope
	@NumberLength(fractionMax = 1, integralMax = 2)
	public BigDecimal putFontSizeSashiAddress;

	/**
	 * 差出人氏名フォントサイズ
	 */
	@SubapplicationScope
	@NumberLength(fractionMax = 1, integralMax = 2)
	public BigDecimal putFontSizeSashi;

	/**
	 * 差出人Dto
	 */
	@SubapplicationScope
	public DmSenderDto dmSenderDto;

	/**
	 * 変更前の顧客コード
	 */
	@SubapplicationScope
	public Integer preKokyakuCd;

	/**
	 * 変更前の差出人コード(会社コード＋差出人No)
	 */
	@SubapplicationScope
	public String preSenderCd;

	/**
	 * ユーザ定義用紙に名前を付けて保存するときの用紙名
	 */
	@PageScope
	@Required(target="doSaveAs")
	@Length(maximum=30, target="doSaveAs")
	public String newPutName;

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
	 * 個別指定顧客リスト（表示用）
	 */
	@SubapplicationScope
	public List<KokyakuDto> displayKokyakuItems;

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

	/**
	 * pdfの印刷件数
	 */
	@SubapplicationScope
	public String pdfKokyakuFromto;

	//戻る用バックアップ
	/**
	 * 用紙上余白バックアップ
	 */
	@PageScope
	public float ueYohakuBackup;
	/**
	 * 用紙左余白バックアップ
	 */
	@PageScope
	public float hidariYohakuBackup;
	/**
	 * シール横幅バックアップ
	 */
	@PageScope
	public float sheYokoBackup;
	/**
	 * シール縦幅バックアップ
	 */
	@PageScope
	public float sheTateBackup;
	/**
	 * 宛名シール横間隔バックアップ
	 */
	@PageScope
	public float horizonSPBackup;
	/**
	 * 宛名シール上下間隔バックアップ
	 */
	@PageScope
	public float verticalSPBackup;
	/**
	 * 宛先住所テキスト開始位置バックアップ
	 */
	@PageScope
	public String putAteAddTPBackup;
	/**
	 * 宛先指名テキスト開始位置バックアップ
	 */
	@PageScope
	public String putAteTPBackup;
	/**
	 * 差出人住所テキスト開始位置バックアップ
	 */
	@PageScope
	public String putSashiAddTPBackup;
	/**
	 * 差出人氏名テキスト開始位置バックアップ
	 */
	@PageScope
	public String putSashiTPBackup;
	/**
	 * フォントバックアップ
	 */
	@PageScope
	public String putFontBackup;
	/**
	 * フォント（太字）バックアップ
	 */
	@PageScope
	public boolean fontStyleBackup;
	/**
	 * 宛先郵便番号フォントサイズバックアップ
	 */
	@PageScope
	public BigDecimal putFontSizeAtePostBackup;
	/**
	 * 宛先住所フォントサイズバックアップ
	 */
	@PageScope
	public BigDecimal putFontSizeAteAddressBackup;
	/**
	 * 宛先氏名フォントサイズバックアップ
	 */
	@PageScope
	public BigDecimal putFontSizeAteBackup;
	/**
	 * 差出人住所フォントサイズバックアップ
	 */
	@PageScope
	public BigDecimal putFontSizeSashiAddressBackup;
	/**
	 * 差出人氏名フォントサイズバックアップ
	 */
	@PageScope
	public BigDecimal putFontSizeSashiBackup;
	/**
	 * 差出人郵便番号フォントサイズバックアップ
	 */
	@PageScope
	public BigDecimal putFontSizeSashiPostBackup;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 印刷の種類①が宛名シール
	 */
	@PageScope
	public boolean sheeruFlg = false;

	/**
	 * ラジオボタン
	 */
	@PageScope
	public String saveRadio = "save";

	/**
	 * 前画面のクラス
	 */
	@SubapplicationScope
	public Class<?> previousClass;

	/**
	 * PDF印刷用ページ
	 */
	@SubapplicationScope
	public String printPdfHtml;

	/**
	 * 裏面フラグ
	 */
	@PageScope
	public boolean uraFlag;

	/**
	 * 宛名シールの列数
	 */
	@PageScope
	public int columns;
	/**
	 * 宛名シールの行数
	 */
	@PageScope
	public int rows;

	/**
	 * 宛名、差出人ダミーフラグ
	 */
	@PageScope
	public boolean dummyFlag;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 *  顧客DAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 *  DM宛先ロジック
	 */
	public DMAtesakiLogic dMAtesakiLogic;

	/**
	 *  DM差出人ロジック
	 */
	public DMSashidashiLogic dMSashidashiLogic;

	/**
	 * 画面ロジック
	 */
	public transient Hmma00802Logic hmma00802Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma008_hmma00802";

	/**
	 * 宛名シール
	 */
	public PrintRegularType2Dao printRegularType2Dao;

	/**
	 * 宛名シール
	 */
	public PrintUserSealDao printUserSealDao;

	/**
	 * 設定完了フラグ
	 */
	@PageScope
	public boolean selectedFlg;

	/**
	 * 表示データIndex
	 */
	@SubapplicationScope
	public Integer intIndex;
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

		if(this.previousViewId.indexOf("hmma00808") != -1 || this.previousViewId.indexOf("Hmma00808") != -1){
			this.previousClass = Hmma00808Page.class;
			this.printPdfHtml = "hmma00806.html";
			this.uraFlag = false;
		}else if(this.previousViewId.indexOf("hmma00809") != -1 || this.previousViewId.indexOf("Hmma00809") != -1){
			this.previousClass = Hmma00809Page.class;
			this.printPdfHtml = "hmma00807.html";
			this.uraFlag = true;
		}else if(this.previousViewId.indexOf("hmma00820") != -1 || this.previousViewId.indexOf("Hmma00820") != -1
				|| this.previousViewId.indexOf("hmma00823") != -1 || this.previousViewId.indexOf("Hmma00823") != -1
				|| this.previousViewId.indexOf("hmma00824") != -1 || this.previousViewId.indexOf("Hmma00824") != -1){
			this.previousClass = Hmma00820Page.class;
			this.printPdfHtml = "hmma00806.html";
		}

		if(this.previousClass == null){
			this.previousClass = Hmma00808Page.class;
		}
		if(this.printPdfHtml == null){
			this.printPdfHtml = "hmma00806.html";
		}

		//ユーザ定義用紙一覧からきた場合は宛名、差出人ダミーフラグをtrueにする
		this.dummyFlag = Hmma00820Page.class.equals(this.previousClass);

		//宛名、差出人ダミーの場合、個人呼称を様にする
		if(this.dummyFlag){
			this.putKojinSyo = "0";
		}

		//2010/08/12 ikemoto ブラウザの更新ボタン押下で宛名などの位置がずれるため最初の一回のみしか処理しない
		//ブラウザで更新ボタンが押された場合は前画面に戻る
		if (this.previousViewId.indexOf("hmma00802") != -1 || this.previousViewId.indexOf("Hmma00802") != -1) {
			return this.previousClass;
		}

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//印刷の種類１が「宛名シール」の場合
		this.sheeruFlg = HmConst.DM_SHIIRU.equals(this.pRegType1);

		/*
		 * 戻ったとき値を戻すためにバックアップをとる
		 */
		//用紙上余白
		this.ueYohakuBackup = this.ueYohaku;
		//用紙左余白
		this.hidariYohakuBackup = this.hidariYohaku;
		//シール横幅
		this.sheYokoBackup = this.sheYoko;
		//シール縦幅
		this.sheTateBackup = this.sheTate;
		//宛名シール横間隔
		this.horizonSPBackup = this.horizonSP;
		//宛名シール上下間隔
		this.verticalSPBackup = this.verticalSP;
		//宛先住所テキスト開始位置
		this.putAteAddTPBackup = this.putAteAddTP;
		//宛先指名テキスト開始位置
		this.putAteTPBackup = this.putAteTP;
		//差出人住所テキスト開始位置
		this.putSashiAddTPBackup = this.putSashiAddTP;
		//差出人氏名テキスト開始位置
		this.putSashiTPBackup = this.putSashiTP;
		//フォント
		this.putFontBackup = this.putFont;
		//フォント（太字）
		this.fontStyleBackup = this.fontStyle;
		//宛先郵便番号フォントサイズ
		this.putFontSizeAtePostBackup = this.putFontSizeAtePost;
		//宛先住所フォントサイズ
		this.putFontSizeAteAddressBackup = this.putFontSizeAteAddress;
		//宛先氏名フォントサイズ
		this.putFontSizeAteBackup = this.putFontSizeAte;
		//差出人住所フォントサイズ
		this.putFontSizeSashiAddressBackup = this.putFontSizeSashiAddress;
		//差出人氏名フォントサイズ
		this.putFontSizeSashiBackup = this.putFontSizeSashi;
		//差出人郵便番号フォントサイズ
		this.putFontSizeSashiPostBackup = this.putFontSizeSashiPost;

		//呼び出し元が自画面の場合は処理しない
		if (!this.firstFlg && (this.previousViewId.indexOf("hmma00808") > 0
				|| this.previousViewId.indexOf("Hmma00808") > 0
				|| this.previousViewId.indexOf("hmma00809") > 0
				|| this.previousViewId.indexOf("Hmma00809") > 0
				|| this.previousViewId.indexOf("hmma00820") > 0
				|| this.previousViewId.indexOf("Hmma00820") > 0
				|| this.previousViewId.indexOf("hmma00823") > 0
				|| this.previousViewId.indexOf("Hmma00823") > 0
				|| this.previousViewId.indexOf("hmma00824") > 0
				|| this.previousViewId.indexOf("Hmma00824") > 0)) {
			//フォントリストの設定
			this.putFontItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_FONT_KBN);
    		//用紙設定画面で用紙が初期化されたらレイアウトの初期化表示
			//または、ユーザ定義用紙以外
    		if (initFormFlg || !HmConst.DM_USER_PAPER.equals(this.pRegType1)) {
    			initFormFlg = false;
    			//項目位置を初期表示する
    			this.setXYFlg = false;
    		}

    		//宛名シールの列数と行数を設定
    		this.setColumnsAndRows();

    		//一覧から呼び出された
    		this.firstFlg = false;
    		//表示位置を初期化しない
    		this.setXYFlg = true;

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
			if ((this.firstFlg
					|| this.previousViewId.indexOf("hmma00808") > 0
					|| this.previousViewId.indexOf("Hmma00808") > 0
					|| this.previousViewId.indexOf("hmma00809") > 0
					|| this.previousViewId.indexOf("Hmma00809") > 0
					|| this.previousViewId.indexOf("hmma00820") > 0
					|| this.previousViewId.indexOf("Hmma00820") > 0
					|| this.previousViewId.indexOf("hmma00823") > 0
					|| this.previousViewId.indexOf("Hmma00823") > 0
					|| this.previousViewId.indexOf("hmma00824") > 0
					|| this.previousViewId.indexOf("Hmma00824") > 0)) {
        		//印刷の種類１が「定形はがき」、「封筒」の場合は宛先を表示
        		//差出人は選択されていれば表示
        		if (HmConst.DM_HAGAKI.equals(this.pRegType1) || HmConst.DM_FUUTOU.equals(this.pRegType1)) {
        			this.putAtesaki = true;
        			this.putSashi = true;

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
        				this.hmma00802Logic.getPrintUserType(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(pRegType2));
        			this.setPageInfo(printUserTypeDto);

        			//項目位置は登録されている値で表示する
            		this.setXYFlg = true;

            		//種類区分により裏面フラグを設定する
            		this.uraFlag = HmConst.PRINT_USER_TYPE_PUT_TYPE_KBN_URA.equals(printUserTypeDto.getPutTypeKbn());

        		}

        		//宛名シールの場合は用紙サイズを設定
        		if (this.sheeruFlg) {

        			if(this.pRegType2.indexOf("u_") >= 0){
        				Integer pusNo = Integer.parseInt(this.pRegType2.substring(2));
        				PrintUserSealDto dto = printUserSealDao.selectById(pusNo,this.getHansokuUserDto().getCompanyCd());
        				if (dto != null) {
        					//用紙上余白
        					this.ueYohaku = dto.getUeYohaku();
        					//用紙左余白
        					this.hidariYohaku = dto.getHidariYohaku();
        					//シール横幅
        					this.sheYoko = dto.getSheYoko();
        					//シール縦幅
        					this.sheTate = dto.getSheTate();
        					//宛名シール横間隔
        					this.horizonSP = dto.getHorizonSp();
        					//宛名シール上下間隔
        					this.verticalSP = dto.getVerticalSp();
        					//シールレイアウト
        					this.dmLblCount = dto.getLabelCnt().toString();
        					//フォント
        					this.putFont = dto.getPusFont();
        					//フォント（太字）
        					this.fontStyle = dto.isPusFontStyle();
        					//宛名住所テキスト表示位置
        					this.putAteAddTP = dto.getPusAtesakiAddTextP();
        					//宛名テキスト表示位置
        					this.putAteTP = dto.getPusAtesakiTextP();
        					//宛先住所フォントサイズ
        					this.putFontSizeAteAddress = dto.getPusFontSizeAteAddress();
        					//宛先氏名フォントサイズ
        					this.putFontSizeAte = dto.getPusFontSizeAte();
        				}
        			}else{
        				PrintRegularType2Dto dto = printRegularType2Dao.selectById(this.pRegType1, this.pRegType2);
        				if (dto != null) {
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
        					//シールレイアウト
        					this.dmLblCount = dto.getLabelCnt().toString();
        				}
        			}

        		}
			}

		} else {
			//項目位置を初期表示する
			this.setXYFlg = false;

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

		//裏面の場合、ポストカード上部記載文字をなし、切手スペースを無しに強制設定する
		if(this.uraFlag){
			this.putPostCardStr = "2";
			this.putPostSp = true;
		}

		//宛名シールの列数と行数を設定
		this.setColumnsAndRows();

   		//一覧から呼び出された
   		this.firstFlg = false;

		return null;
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
        this.putPostCardStr = dto.getPutPostCardStr(); 								//'ポストカード上部記載文字';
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

		this.putFontSizeAtePost = dto.getPutFontSizeAtePost();				//宛先郵便番号フォントサイズ
		this.putFontSizeAteAddress = dto.getPutFontSizeAteAddress();		//宛先住所フォントサイズ
		this.putFontSizeAte = dto.getPutFontSizeAte();						//宛先氏名フォントサイズ
		this.putFontSizeSashiPost = dto.getPutFontSizeSashiPost();			//差出人郵便番号フォントサイズ
		this.putFontSizeSashiAddress = dto.getPutFontSizeSashiAddress();	//差出人住所フォントサイズ
		this.putFontSizeSashi = dto.getPutFontSizeSashi();					//差出人氏名フォントサイズ
		this.fontStyle = dto.isPutFontStyle();								//フォント（太字）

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

		return null;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

//	public Class<?> doConfirm() {
//		this.blnConf = true;
//		this.selectedFlg = true;
//		this.initFlg = false;
//		this.setXYFlg = true;
//		return Hmma00808Page.class;
//	}

	public Class<?> doBack() {
		/*
		 * 戻ったとき元の値に戻るようにバックアップから復元
		 */
		//用紙上余白
		this.ueYohaku = this.ueYohakuBackup;
		//用紙左余白
		this.hidariYohaku = this.hidariYohakuBackup;
		//シール横幅
		this.sheYoko = this.sheYokoBackup;
		//シール縦幅
		this.sheTate = this.sheTateBackup;
		//宛名シール横間隔
		this.horizonSP = this.horizonSPBackup;
		//宛名シール上下間隔
		this.verticalSP = this.verticalSPBackup;
		//宛先住所テキスト開始位置
		this.putAteAddTP = this.putAteAddTPBackup;
		//宛先指名テキスト開始位置
		this.putAteTP = this.putAteTPBackup;
		//差出人住所テキスト開始位置
		this.putSashiAddTP = this.putSashiAddTPBackup;
		//差出人氏名テキスト開始位置
		this.putSashiTP = this.putSashiTPBackup;
		//フォント
		this.putFont = this.putFontBackup;
		//フォント（太字）
		this.fontStyle = this.fontStyleBackup;
		//宛先郵便番号フォントサイズ
		this.putFontSizeAtePost = this.putFontSizeAtePostBackup;
		//宛先住所フォントサイズ
		this.putFontSizeAteAddress = this.putFontSizeAteAddressBackup;
		//宛先氏名フォントサイズ
		this.putFontSizeAte = this.putFontSizeAteBackup;
		//差出人住所フォントサイズ
		this.putFontSizeSashiAddress = this.putFontSizeSashiAddressBackup;
		//差出人氏名フォントサイズ
		this.putFontSizeSashi = this.putFontSizeSashiBackup;
		//差出人郵便番号フォントサイズ
		this.putFontSizeSashiPost = this.putFontSizeSashiPostBackup;

		this.initFlg = false;
		this.setXYFlg = true;
		return this.previousClass;
	}

	/**
	 * 用紙設定
	 * @return
	 */
	public Class<?> doHmma00812(){
		return Hmma00812Page.class;
	}

	/**
	 * 保存
	 * @return
	 */
	public Class<?> doSave(){

		if(!this.sheeruFlg){

			if(!HmConst.DM_USER_PAPER.equals(this.pRegType1))return null;

			PrintUserTypeDto put = this.hmma00802Logic.getPrintUserType(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(this.pRegType2));

			//用紙縦サイズ
			put.setPutFormY(this.putFormY);
			//用紙横サイズ
			put.setPutFormX(this.putFormX);
			//印刷向き
			put.setPutPrintDest(this.putPrintDest);
			//テキスト向き
			put.setPutTextDest(this.putTextDest);
			//郵便番号枠
			put.setPutAddWaku(this.putAddWaku);
			//切手スペース
			put.setPutPostSp(this.putPostSp);
			//宛先
			put.setPutAtesaki(this.putAtesaki);
			//差出人
			put.setPutSashi(this.putSashi);
			//後納縦位置
			put.setPutKouY(this.putKouY);
			//後納横位置
			put.setPutKouX(this.putKouX);
			//郵便番号縦位置
			put.setPutAddNoY(this.putAddNoY);
			//郵便番号横位置
			put.setPutAddNoX(this.putAddNoX);
			//宛先縦位置
			put.setPutAtesakiY(this.putAtesakiY);
			//宛先横位置
			put.setPutAtesakiX(this.putAtesakiX);
			//差出人縦位置
			put.setPutSashiY(this.putSashiY);
			//差出人横位置
			put.setPutSashiX(this.putSashiX);
			//フォント
			put.setPutFont(this.putFont);
			//フォント（太字）
			put.setPutFontStyle(this.fontStyle);
			//更新ユーザ
			put.setUpdUser(this.getHansokuUserDto().getHaUserId());
			//宛先住所縦位置
			put.setPutAtesakiAddY(this.putAtesakiAddY);
			//宛先住所横位置
			put.setPutAtesakiAddX(this.putAtesakiAddX);
			//差出人住所縦位置
			put.setPutSashiAddY(this.putSashiAddY);
			//差出人住所横位置
			put.setPutSashiAddX(this.putSashiAddX);
			//宛名テキスト表示位置
			put.setPutAtesakiTextP(this.putAteTP);
			//宛名住所テキスト表示位置
			put.setPutAtesakiAddTextP(this.putAteAddTP);
			//差出人テキスト表示位置
			put.setPutSashiTextP(this.putSashiTP);
			//差出人住所テキスト表示位置
			put.setPutSashiAddTextP(this.putSashiAddTP);
			//差出人郵便番号縦位置
			put.setPutSashiAddNoY(this.putSashiAddNoY);
			//差出人郵便番号横位置
			put.setPutSashiAddNoX(this.putSashiAddNoX);
			//ポストカード上部記載文字
			put.setPutPostCardStr(this.putPostCardStr);
			//宛先郵便番号フォントサイズ
			put.setPutFontSizeAtePost(this.putFontSizeAtePost);
			//宛先住所フォントサイズ
			put.setPutFontSizeAteAddress(this.putFontSizeAteAddress);
			//宛先氏名フォントサイズ
			put.setPutFontSizeAte(this.putFontSizeAte);
			//差出人郵便番号フォントサイズ
			put.setPutFontSizeSashiPost(this.putFontSizeSashiPost);
			//差出人住所フォントサイズ
			put.setPutFontSizeSashiAddress(this.putFontSizeSashiAddress);
			//差出人氏名フォントサイズ
			put.setPutFontSizeSashi(this.putFontSizeSashi);
			//種類区分
			put.setPutTypeKbn(!this.uraFlag ? HmConst.PRINT_USER_TYPE_PUT_TYPE_KBN_OMOTE : HmConst.PRINT_USER_TYPE_PUT_TYPE_KBN_URA);

			this.hmma00802Logic.updatePrintUserType(put);

		}else{

			if(this.pRegType2.indexOf("u_") < 0)return null;

			PrintUserSealDto pus = this.hmma00802Logic.getPrintUserSeal(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(this.pRegType2.replaceAll("u_", "")));

			//枚数
			pus.setLabelCnt(this.dmLblCount);
			//上余白
			pus.setUeYohaku(this.ueYohaku);
			//左余白
			pus.setHidariYohaku(this.hidariYohaku);
			//シール横幅
			pus.setSheYoko(this.sheYoko);
			//シール縦幅
			pus.setSheTate(this.sheTate);
			//シール横間隔
			pus.setHorizonSp(this.horizonSP);
			//シール上下間隔
			pus.setVerticalSp(this.verticalSP);
			//更新ユーザ
			pus.setUpdUser(this.getHansokuUserDto().getHaUserId());
			//フォント
			pus.setPusFont(this.putFont);
			//フォント（太字）
			pus.setPusFontStyle(this.fontStyle);
			//宛名住所テキスト表示位置
			pus.setPusAtesakiAddTextP(this.putAteAddTP);
			//宛名テキスト表示位置
			pus.setPusAtesakiTextP(this.putAteTP);
			//宛先住所フォントサイズ
			pus.setPusFontSizeAteAddress(this.putFontSizeAteAddress);
			//宛先氏名フォントサイズ
			pus.setPusFontSizeAte(this.putFontSizeAte);

			this.hmma00802Logic.updatePrintUserSeal(pus);

		}

		this.blnConf = true;
		this.selectedFlg = true;
		this.initFlg = false;
		this.setXYFlg = true;
		return this.previousClass;

	}

	/**
	 * 名前を付けて保存
	 * @return
	 */
	public Class<?> doSaveAs(){

		if(!this.sheeruFlg){

			//名前がかぶってるか？
			if(this.hmma00802Logic.isExistsNamePrintUserType(this.getHansokuUserDto().getCompanyCd(), this.newPutName)){
				FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma00802Form:newPutName", "Wapp1082", new Object[]{this.newPutName});
				return null;
			}

			//ユーザー定義用紙は印刷の向きが縦だけなので縦にする
			if(!this.putPrintDest){
				this.putPrintDest = true;
				double work = this.putFormX;
				this.putFormX = this.putFormY;
				this.putFormY = work;
			}

			PrintUserTypeDto put = new PrintUserTypeDto();

			//会社コード
			put.setCompanyCd(this.getHansokuUserDto().getCompanyCd());
			//用紙名
			put.setPutName(this.newPutName);
			//用紙縦サイズ
			put.setPutFormY(this.putFormY);
			//用紙横サイズ
			put.setPutFormX(this.putFormX);
			//印刷向き
			put.setPutPrintDest(this.putPrintDest);
			//テキスト向き
			put.setPutTextDest(this.putTextDest);
			//郵便番号枠
			put.setPutAddWaku(this.putAddWaku);
			//切手スペース
			put.setPutPostSp(this.putPostSp);
			//宛先
			put.setPutAtesaki(this.putAtesaki);
			//差出人
			put.setPutSashi(this.putSashi);
			//後納縦位置
			put.setPutKouY(this.putKouY);
			//後納横位置
			put.setPutKouX(this.putKouX);
			//郵便番号縦位置
			put.setPutAddNoY(this.putAddNoY);
			//郵便番号横位置
			put.setPutAddNoX(this.putAddNoX);
			//宛先縦位置
			put.setPutAtesakiY(this.putAtesakiY);
			//宛先横位置
			put.setPutAtesakiX(this.putAtesakiX);
			//差出人縦位置
			put.setPutSashiY(this.putSashiY);
			//差出人横位置
			put.setPutSashiX(this.putSashiX);
			//フォント
			put.setPutFont(this.putFont);
			//フォント（太字）
			put.setPutFontStyle(this.fontStyle);
			//登録ユーザ
			put.setRegUser(this.getHansokuUserDto().getHaUserId());
			//登録日付
			put.setRegDate(GrDate.getSysTimestamp());
			//更新ユーザ
			put.setUpdUser(this.getHansokuUserDto().getHaUserId());
			//更新日付
			put.setTimestamp(GrDate.getSysTimestamp());
			//宛先住所縦位置
			put.setPutAtesakiAddY(this.putAtesakiAddY);
			//宛先住所横位置
			put.setPutAtesakiAddX(this.putAtesakiAddX);
			//差出人住所縦位置
			put.setPutSashiAddY(this.putSashiAddY);
			//差出人住所横位置
			put.setPutSashiAddX(this.putSashiAddX);
			//宛名テキスト表示位置
			put.setPutAtesakiTextP(this.putAteTP);
			//宛名住所テキスト表示位置
			put.setPutAtesakiAddTextP(this.putAteAddTP);
			//差出人テキスト表示位置
			put.setPutSashiTextP(this.putSashiTP);
			//差出人住所テキスト表示位置
			put.setPutSashiAddTextP(this.putSashiAddTP);
			//差出人郵便番号縦位置
			put.setPutSashiAddNoY(this.putSashiAddNoY);
			//差出人郵便番号横位置
			put.setPutSashiAddNoX(this.putSashiAddNoX);
			//ポストカード上部記載文字
			put.setPutPostCardStr(this.putPostCardStr);
			//宛先郵便番号フォントサイズ
			put.setPutFontSizeAtePost(this.putFontSizeAtePost);
			//宛先住所フォントサイズ
			put.setPutFontSizeAteAddress(this.putFontSizeAteAddress);
			//宛先氏名フォントサイズ
			put.setPutFontSizeAte(this.putFontSizeAte);
			//差出人郵便番号フォントサイズ
			put.setPutFontSizeSashiPost(this.putFontSizeSashiPost);
			//差出人住所フォントサイズ
			put.setPutFontSizeSashiAddress(this.putFontSizeSashiAddress);
			//差出人氏名フォントサイズ
			put.setPutFontSizeSashi(this.putFontSizeSashi);
			//種類区分
			put.setPutTypeKbn(!this.uraFlag ? HmConst.PRINT_USER_TYPE_PUT_TYPE_KBN_OMOTE : HmConst.PRINT_USER_TYPE_PUT_TYPE_KBN_URA);

			put = this.hmma00802Logic.insertPrintUserType(put);

			if(put != null){
				//保存したユーザ定義用紙を選択状態にする
				this.pRegType1 = HmConst.DM_USER_PAPER;
				this.pRegType2 = put.getPutNo().toString();
			}

		}else{

			//名前がかぶってるか？
			if(this.hmma00802Logic.isExistsNamePrintUserSeal(this.getHansokuUserDto().getCompanyCd(), this.newPutName)){
				FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma00802Form:newPutName", "Wapp1082", new Object[]{this.newPutName});
				return null;
			}

			PrintUserSealDto pus = new PrintUserSealDto();

			//会社コード
			pus.setCompanyCd(this.getHansokuUserDto().getCompanyCd());
			//用紙名
			pus.setPusName(this.newPutName);
			//枚数
			pus.setLabelCnt(this.dmLblCount);
			//上余白
			pus.setUeYohaku(this.ueYohaku);
			//左余白
			pus.setHidariYohaku(this.hidariYohaku);
			//シール横幅
			pus.setSheYoko(this.sheYoko);
			//シール縦幅
			pus.setSheTate(this.sheTate);
			//シール横間隔
			pus.setHorizonSp(this.horizonSP);
			//シール上下間隔
			pus.setVerticalSp(this.verticalSP);
			//登録ユーザ
			pus.setRegUser(this.getHansokuUserDto().getHaUserId());
			//登録日付
			pus.setRegDate(GrDate.getSysTimestamp());
			//更新ユーザ
			pus.setUpdUser(this.getHansokuUserDto().getHaUserId());
			//更新日付
			pus.setTimestamp(GrDate.getSysTimestamp());
			//フォント
			pus.setPusFont(this.putFont);
			//フォント（太字）
			pus.setPusFontStyle(this.fontStyle);
			//宛名住所テキスト表示位置
			pus.setPusAtesakiAddTextP(this.putAteAddTP);
			//宛名テキスト表示位置
			pus.setPusAtesakiTextP(this.putAteTP);
			//宛先住所フォントサイズ
			pus.setPusFontSizeAteAddress(this.putFontSizeAteAddress);
			//宛先氏名フォントサイズ
			pus.setPusFontSizeAte(this.putFontSizeAte);

			pus = this.hmma00802Logic.insertPrintUserSeal(pus);

			if(pus != null){
				//保存したユーザ定義用紙を選択状態にする
				this.pRegType2 = "u_" + pus.getPusNo().toString();
			}

		}

		this.blnConf = true;
		this.selectedFlg = true;
		this.initFlg = false;
		this.setXYFlg = true;
		return this.previousClass;

	}

	/**
	 * ユーザ定義用紙か？
	 * @return
	 */
	public boolean isDmUserPaper(){
		return HmConst.DM_USER_PAPER.equals(this.pRegType1) || (HmConst.DM_SHIIRU.equals(this.pRegType1) && this.pRegType2.indexOf("u_") >= 0);
	}

	/**
	 * 印刷の種類①名
	 * @return
	 */
	public String getpRegType1Name(){
		return this.hmma00802Logic.getPRegType1Name(this.pRegType1);
	}

	/**
	 * 印刷の種類②名
	 * @return
	 */
	public String getpRegType2Name(){
		return this.hmma00802Logic.getPRegType2Name(this.getHansokuUserDto().getCompanyCd(), this.pRegType1, this.pRegType2);
	}

	/**
	 * 前画面がHmma00808か？
	 * @return
	 */
	public boolean isPreviousHmma00808(){
		return Hmma00808Page.class.equals(this.previousClass);
	}

	/**
	 * 前画面がHmma00809か？
	 * @return
	 */
	public boolean isPreviousHmma00809(){
		return Hmma00809Page.class.equals(this.previousClass);
	}

	/**
	 * 前画面がHmma00820か？
	 * @return
	 */
	public boolean isPreviousHmma00820(){
		return Hmma00820Page.class.equals(this.previousClass);
	}

	/**
	 * 宛名シールの列数と行数を設定
	 */
	private void setColumnsAndRows(){
		this.columns = 0;
		this.rows = 0;
		if(this.sheeruFlg){
			if(HmConst.DM_SHIIRU_10MEN.equals(this.dmLblCount)){
				//宛名シール10面（2列×5段）
				this.columns = 2;
				this.rows = 5;
			}else if(HmConst.DM_SHIIRU_12MEN.equals(this.dmLblCount)){
				//宛名シール12面（2列×6段）
				this.columns = 2;
				this.rows = 6;
			}else if(HmConst.DM_SHIIRU_14MEN.equals(this.dmLblCount)){
				//宛名シール14面（2列×7段）
				this.columns = 2;
				this.rows = 7;
			}else if(HmConst.DM_SHIIRU_16MEN.equals(this.dmLblCount)){
				//宛名シール16面（2列×8段）
				this.columns = 2;
				this.rows = 8;
			}else if(HmConst.DM_SHIIRU_15MEN_THREE.equals(this.dmLblCount)){
				//宛名シール15面（3列×5段）
				this.columns = 3;
				this.rows = 5;
			}else if(HmConst.DM_SHIIRU_18MEN_THREE.equals(this.dmLblCount)){
				//宛名シール18面（3列×6段）
				this.columns = 3;
				this.rows = 6;
			}else if(HmConst.DM_SHIIRU_21MEN_THREE.equals(this.dmLblCount)){
				//宛名シール21面（3列×7段）
				this.columns = 3;
				this.rows = 7;
			}else if(HmConst.DM_SHIIRU_24MEN_THREE.equals(this.dmLblCount)) {
				//宛名シール24面（3列×8段）
				this.columns = 3;
				this.rows = 8;
			}
		}
	}

}
