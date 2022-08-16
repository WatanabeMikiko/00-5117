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
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PrintRegularType2Dao;
import jp.co.groony.hm.dao.PrintUserSealDao;
import jp.co.groony.hm.dto.DmSenderDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.PrintRegularType2Dto;
import jp.co.groony.hm.dto.PrintUserSealDto;
import jp.co.groony.hm.dto.PrintUserTypeDto;
import jp.co.groony.hm.web.hmma.logic.DMPDFLogic;
import jp.co.groony.hm.web.hmma.logic.DMSashidashiLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;


/**
 * DM用紙の設定（表面用）レイアウト
 * @author ikemoto
 *
 */
public class Hmma00808Page extends Hmma008Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	//子クラス用のロガー
    private static Logger clog = Logger.getLogger(Hmma00808Page.class);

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

	@SubapplicationScope
	public boolean fontStyle;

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
	public int displayKokyakuIndex;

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
	 * テンプレート選択画面オープン指示フラグ
	 */
	@PageScope
	public boolean openSelTempWindowFlg;

	/**
	 * 「2. 送信元情報の入力」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan2Flg = true;
	/**
	 * 「3. 本文の作成」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan3Flg = true;

	@SubapplicationScope
	public boolean stepLevel3;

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
	 * 印刷の種類①が宛名シール
	 */
	@PageScope
	public boolean sheeruFlg;

	/**
	 * その他条件の表示
	 */
	@PageScope
	public boolean helpMessageOpen;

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
	 * 左余白調整
	 */
	@PageScope
	public float hidariAdjust;
	/**
	 * 右余白調整
	 */
	@PageScope
	public float migiAdjust;
	/**
	 * 上余白調整
	 */
	@PageScope
	public float ueAdjust;
	/**
	 * 下余白調整
	 */
	@PageScope
	public float shitaAdjust;


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00808Logic hmma00808Logic;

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
	 * 宛名シール
	 */
	public PrintUserSealDao printUserSealDao;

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
	@SubapplicationScope
	public String imageTmpFolder = "";

	/**
	 * 画像アップロードtempフォルダー
	 */
	@SubapplicationScope
	public String wFilePath = "";

	/**
	 * 画像アップロードtempフォルダー
	 */
	@SubapplicationScope
	public String wFilePath2 = "";

	/**
	 * 画像アップロードtempフォルダー
	 */
	@SubapplicationScope
	public String wFilePath3 = "";

	/**
	 * 表示データIndex
	 */
	@SubapplicationScope
	public Integer intIndex;

	/**
	 * 表示対象件数
	 */
	@SubapplicationScope
	public Integer intMaxIndex;

	/**
	 * ラベルの数
	 */
	@SubapplicationScope
	public String dmLblCount;

	/**
	 * 選択順
	 */
	@PageScope
	public Integer selectionOrder;

	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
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
	 * 一覧表示項目(公開会員番号)
	 */
	@PageScope
	public String kyaPublicKaiinNo;

	/**
	 * 一覧表示項目(来店動機)
	 */
	@PageScope
	public String kyaDoukiDisp;

	/**
	 * 一覧表示項目(累計売上高)
	 */
	@PageScope

	public Integer total;
	/**
	 * 一覧表示項目(累計来店回数)
	 */
	@PageScope
	public Integer kviVisitCount;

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
	 * pdfの印刷件数リスト
	 */
	@PageScope
	public List<FormListDto> pdfKokyakuFromtoItems;

	/**
	 * pdfの印刷件数
	 */
	@SubapplicationScope
	@Required
	public String pdfKokyakuFromto;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * 印刷対象一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType008;

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00808;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00808;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00808;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00808;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00808;

	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit00808Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit00808Index;

	/**
	 * 配信メルマガ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00808;

	/**
	 * 配信メルマガ一覧画面の１ページのデータ表示件数【検索キー】
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00808;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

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

		//2010/08/06 ikemoto　宛先リストが空の場合（ブラウザの戻る）の場合は選択画面へ遷移

		int intChk = this.hmma00808Logic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());
		if (intChk == 0) {
			return Hmma00851IfPage.class;
		}

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit00808Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// ImageMagickを動かすサーバの設定パラメータ取得
		this.imageMagickRunOnApsrvFlg = getImageMagickRunOnApsvrFlg();

		this.doSerch(false);

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		stepLevel3 = true;

		//印刷の種類１が「宛名シール」の場合
		this.sheeruFlg = HmConst.DM_SHIIRU.equals(this.pRegType1);

		//呼び出し元が自画面の場合は処理しない
		if (!this.firstFlg && (this.previousViewId.indexOf("hmma00808") > 0
				|| this.previousViewId.indexOf("Hmma00808") > 0)) {
			//フォントリストの設定
			this.putFontItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_FONT_KBN);
    		//用紙設定画面で用紙が初期化されたらレイアウトの初期化表示
			//または、ユーザ定義用紙以外
    		if (initFormFlg || !HmConst.DM_USER_PAPER.equals(this.pRegType1)) {
    			initFormFlg = false;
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
			if ((this.firstFlg || this.previousViewId.indexOf("hmma00851If") > 0 || this.previousViewId.indexOf("Hmma00851If") > 0)) {
        		//印刷の種類１が「定形はがき」、「封筒」の場合は宛先を表示
        		//差出人は選択されていれば表示
        		if (HmConst.DM_HAGAKI.equals(this.pRegType1) || HmConst.DM_FUUTOU.equals(this.pRegType1)) {
        			this.putAtesaki = true;
        			this.putSashi = true;

        		//印刷の種類１が「宛名シール」の場合は差出人を非表示
        		} else if (HmConst.DM_SHIIRU.equals(this.pRegType1)) {
        			this.putAtesaki = true;
        			this.putSashi = false;

        			//初期値
                	this.horizonSP = 3;
                	this.verticalSP = 0;


                	this.putPrintDest = false;
                	this.putTextDest = false;
                	this.putAddWaku = "2";
                	this.putPostCardStr = "2";
                	this.putPostSp = true;


        		//印刷の種類１が「ユーザ定義用紙」の場合は登録済の内容を取得
        		} else if (HmConst.DM_USER_PAPER.equals(this.pRegType1)) {
        			PrintUserTypeDto printUserTypeDto =
        				this.hmma00808Logic.getPrintUserType(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(pRegType2));
        			this.setPageInfo(printUserTypeDto);

        			//項目位置は登録されている値で表示する
            		this.setXYFlg = true;
        		}

        		//宛名シールの場合は用紙サイズを設定
        		if (this.sheeruFlg) {

        			// 20110208 shimajiri ユーザ定義シール追加のため変更
        			if(this.pRegType2.indexOf("u_") >= 0){
        				PrintUserSealDto dto = new PrintUserSealDto();
        				Integer pusNo = Integer.parseInt(this.pRegType2.substring(2));
        				dto = printUserSealDao.selectById(pusNo,this.getHansokuUserDto().getCompanyCd());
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
        				PrintRegularType2Dto dto = new PrintRegularType2Dto();
        				dto = printRegularType2Dao.selectById(this.pRegType1, this.pRegType2);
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

		}
		//フォントリストの設定
		this.putFontItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_FONT_KBN);

		//用紙設定画面で用紙が初期化されたらレイアウトの初期化表示
		//または、ユーザ定義用紙以外
		if (initFormFlg || !HmConst.DM_USER_PAPER.equals(this.pRegType1)) {
   			initFormFlg = false;
		}

   		//一覧から呼び出された
   		this.firstFlg = false;

   		if (this.intIndex == null) {
   			this.intIndex = 0;
   		}

   		// 顧客選択サイズが2件以上の場合
   		if (this.displayKokyakuItems.size() > 1) {
   			// 変更前顧客コードをクリア
   			this.preKokyakuCd = null;
   			// 宛先住所改行入力領域をクリア
   			this.putTextAteAddress = StringUtils.EMPTY;
   			// 宛先氏名改行入力領域をクリア
   			this.putTextAte = StringUtils.EMPTY;
   		// 顧客選択サイズが1件の場合
   		} else if (this.displayKokyakuItems.size() == 1) {

   			// 変更前顧客と現在選択の顧客が違う場合
   			if (!this.displayKokyakuItems.get(0).getKokyakuCd().equals(this.preKokyakuCd)) {
   	   			// 宛先住所改行入力領域をクリア
   	   			this.putTextAteAddress = StringUtils.EMPTY;
   	   			// 宛先氏名改行入力領域をクリア
   	   			this.putTextAte = StringUtils.EMPTY;
   			}
   			// 変更前顧客コードを保持
   			this.preKokyakuCd = this.displayKokyakuItems.get(0).getKokyakuCd();
   		}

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

		return null;
	}

	/**
	 * 配信リスト取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void doSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit00808Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//全件数取得
		//2010/08/21 ikemoto 企業呼称で[担当者＋代表者(様)]が選択された場合に２レコード作成するので
		//顧客一覧に表示するリストも２レコードにする
    	if ("2".equals(this.putKigyoSyo)) {
    		this.allDataCnt = this.hmma00808Logic.selCntTmpIndividualBySessionIdBy2(this.request.getRequestedSessionId());
    	} else {
    		this.allDataCnt = this.hmma00808Logic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());
    	}
		this.intMaxIndex = this.allDataCnt;

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 2014/07/14 #602 宛名印刷の積み残し(ソート機能)
		if(GrStr.isBlank(this.sortType008)){
			//デフォルトソートは商品名の昇順
			this.sortType008 = HmConst.SORT_SELECTION_ORDER_ASC;
		}


		//一覧の取得（ページ単位）
		//2010/08/21 ikemoto 企業呼称で[担当者＋代表者(様)]が選択された場合に２レコード作成するので
		//顧客一覧に表示するリストも２レコードにする
    	if ("2".equals(this.putKigyoSyo)) {
//   			this.displayKokyakuItems = this.hmma00808Logic.selTmpIndividualBy2Record(this.request.getRequestedSessionId(), this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1, this.sortType008 );
   			this.displayKokyakuItems = this.hmma00808Logic.selTmpIndividualBy2RecordWithCompanyCd(
   					this.request.getRequestedSessionId(), this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1,
   					this.sortType008, this.hansokuUserDto.getCompanyCd() );
   		} else {
//   			this.displayKokyakuItems = this.hmma00808Logic.selTmpIndividualBy1Record(this.request.getRequestedSessionId(), this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1, this.sortType008 );
   			this.displayKokyakuItems = this.hmma00808Logic.selTmpIndividualBy1RecordWithCompanyCd(
   					this.request.getRequestedSessionId(), this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1,
   					this.sortType008, this.hansokuUserDto.getCompanyCd() );
    	}

    	//プレビューのインデックスを先頭に移動
		this.intIndex = this.dispCntFrom-1;

		//pdfの印刷件数リスト
		int limCnt = 1000;

		//シールで1枚に複数顧客を出力する場合
		if (this.pRegType1.equals(HmConst.DM_SHIIRU) && "1".equals(this.putSheeruKyaku)) {
    		PrintRegularType2Dto dto = new PrintRegularType2Dto();
    		dto = printRegularType2Dao.selectById(this.pRegType1, this.pRegType2);
    		if (dto != null && dto.getLabelCnt() != null) {
    			int lcnt = new Integer(hmCommonLogic.getItemName(HmConst.HCD_LABEL_CNT_NUM, dto.getLabelCnt()));
    			int mpage = limCnt/lcnt;
    			limCnt = mpage*lcnt;
    		}
		}

		int endPage = this.allDataCnt / limCnt;
		if ((this.allDataCnt%limCnt) != 0) {
			endPage++;
		}
		this.pdfKokyakuFromtoItems = new ArrayList<FormListDto>();
		FormListDto fdto;
		for (int i = 0; i < endPage; i++) {
			int fromCnt = i*limCnt+1;
			int toCnt = i*limCnt+limCnt;
			if (toCnt > this.allDataCnt) {
				toCnt = this.allDataCnt;
			}
			fdto = new FormListDto(fromCnt+"人目から"+toCnt+"人目まで印刷", new Integer(fromCnt-1).toString()+"-"+new Integer(toCnt).toString());
			this.pdfKokyakuFromtoItems.add(fdto);
		}

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00808 == null ? 0 : this.page00808;
		this.clkPrevFlg = this.clkPrevFlg00808 == null ? false : this.clkPrevFlg00808;
		this.clkNextFlg = this.clkNextFlg00808 == null ? false : this.clkNextFlg00808;
		this.clkLastFlg = this.clkLastFlg00808 == null ? false : this.clkLastFlg00808;
		this.lastPageNum = this.lastPageNum00808 == null ? 0 : this.lastPageNum00808;

		this.page00808 = null;
		this.clkPrevFlg00808 = null;
		this.clkNextFlg00808 = null;
		this.clkLastFlg00808 = null;
		this.lastPageNum00808 = null;
	}

	/**
	 * プレビューのため顧客1件分のpdfを作る
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<?> doMakePdf() throws Exception {

		//2010/08/02 ikemoto ユーザ用紙選択時、ステップで用紙選択から印刷へ遷移すると用紙の情報がnullで落ちる
		if (this.putTextDest == null) {
			PrintUserTypeDto printUserTypeDto =
				this.hmma00808Logic.getPrintUserType(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(pRegType2));
			this.setPageInfo(printUserTypeDto);

			//項目位置は登録されている値で表示する
    		this.setXYFlg = true;
		}

		this.dmPdfLogic.setSc(this.sc);
    	this.dmPdfLogic.setResponse(this.response);

		if (GrStr.isBlank(this.imageTmpFolder)) {
			this.imageTmpFolder = "temp" + File.separator +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
		}
		//フォルダクリア
		GrFile.delUnderDirectory(HmConst.DM_IMAGE_FOLDER_NAME + File.separator + this.imageTmpFolder, null);
		//ファイル名
		String upfnbase = "fn" + GrStr.getRandomStr();

		String upfn =  upfnbase + "basePdf.pdf";
    	String upfn2 = upfnbase + "convimage.jpg";

		//アップロードパス生成
		this.wFilePath = this.hmma00808Logic.getUpLoadImgDeskPath(this.imageTmpFolder, upfn);
		this.wFilePath2 = this.hmma00808Logic.getUpLoadImgDeskPath(this.imageTmpFolder, upfn2);

		//プレビュー画像のパス
		this.preViewImgPath = HmConst.DM_IMAGE_FOLDER_NAME + File.separator + this.imageTmpFolder + File.separator + upfn2;

    	//用紙の属性
		// 一部DB上はdoubleでpdf処理側がfloatで型変換できなかったので専用の型を用意しjavascript側で代入
    	this.dmPdfLogic.setPutAddNoX(this.fputAddNoX);
    	this.dmPdfLogic.setPutAddNoY(this.fputAddNoY);
    	this.dmPdfLogic.setPutAddWaku(this.putAddWaku);
    	this.dmPdfLogic.setPutPostCardStr(this.putPostCardStr);
    	this.dmPdfLogic.setPutAteAddHeight(this.putAteAddHeight);
    	this.dmPdfLogic.setPutAteAddWidth(this.putAteAddWidth);
    	this.dmPdfLogic.setPutAteHeight(this.putAteHeight);
    	this.dmPdfLogic.setPutAtesaki(this.putAtesaki);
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

    	this.dmPdfLogic.setUeYohaku(this.ueYohaku + this.ueAdjust);
    	this.dmPdfLogic.setShitaYohaku(this.shitaYohaku);
    	this.dmPdfLogic.setHidariYohaku(this.hidariYohaku + this.hidariAdjust);
    	this.dmPdfLogic.setMigiYohaku(this.migiYohaku);
    	this.dmPdfLogic.setSheYoko(this.sheYoko - this.hidariAdjust - this.migiAdjust);
    	this.dmPdfLogic.setSheTate(this.sheTate - this.ueAdjust - this.shitaAdjust);
    	this.dmPdfLogic.setHorizonSP(this.horizonSP + this.hidariAdjust + this.migiAdjust);
    	this.dmPdfLogic.setVerticalSP(this.verticalSP + this.ueAdjust + this.shitaAdjust);
    	this.dmPdfLogic.setPutAteAddTP(this.putAteAddTP);
    	this.dmPdfLogic.setPutAteTP(this.putAteTP);
    	this.dmPdfLogic.setPutSashiAddTP(this.putSashiAddTP);
    	this.dmPdfLogic.setPutSashiTP(this.putSashiTP);
    	this.dmPdfLogic.setPutSashiAddNoY(this.fputSashiAddNoY);
    	this.dmPdfLogic.setPutSashiAddNoX(this.fputSashiAddNoX);
    	this.dmPdfLogic.setPutSashiPostHeight(this.putSashiPostHeight);
    	this.dmPdfLogic.setPutSashiPostWidth(this.putSashiPostWidth);
    	this.dmPdfLogic.setOmoteUra(this.omoteUra);
    	this.dmPdfLogic.setFontStyle(this.fontStyle);
    	this.dmPdfLogic.setBlnOutPut(true);
    	this.dmPdfLogic.setStrPdfFilePath(wFilePath);

    	this.dmPdfLogic.setPutSheeruKyaku(this.putSheeruKyaku);
    	this.dmPdfLogic.setPutKojinSyo(this.putKojinSyo);
    	this.dmPdfLogic.setPutKigyoSyo(this.putKigyoSyo);

    	// #602 宛名印刷改修 Add
    	this.dmPdfLogic.setPutFontSizeAtePost(this.putFontSizeAtePost);
    	this.dmPdfLogic.setPutFontSizeAteAddress(this.putFontSizeAteAddress);
    	this.dmPdfLogic.setPutFontSizeAte(this.putFontSizeAte);
    	this.dmPdfLogic.setPutTextAteAddress(this.putTextAteAddress);
    	this.dmPdfLogic.setPutTextAte(this.putTextAte);

		//1ページに表示する顧客数
		int page1KyaCnt = 1;
		//シールで1ページに複数顧客ならば複数レコード取得
		if (this.pRegType1.equals(HmConst.DM_SHIIRU) && "1".equals(this.putSheeruKyaku)) {
			if (HmConst.DM_SHIIRU_10MEN.equals(this.dmLblCount)) {
				// 1P 10件の場合
				page1KyaCnt = 10;
			} else if (HmConst.DM_SHIIRU_12MEN.equals(this.dmLblCount)) {
				// 1P 12件の場合
				page1KyaCnt = 12;
			} else if (HmConst.DM_SHIIRU_14MEN.equals(this.dmLblCount)) {
				// 1P 14件の場合
				page1KyaCnt = 14;
			} else if (HmConst.DM_SHIIRU_16MEN.equals(this.dmLblCount)) {
				// 1P 16件の場合
				page1KyaCnt = 16;
			} else if (HmConst.DM_SHIIRU_15MEN_THREE.equals(this.dmLblCount)) {
				// 1P 15件の場合
				page1KyaCnt = 15;
			} else if (HmConst.DM_SHIIRU_18MEN_THREE.equals(this.dmLblCount)) {
				// 1P 18件の場合
				page1KyaCnt = 18;
			} else if (HmConst.DM_SHIIRU_21MEN_THREE.equals(this.dmLblCount)) {
				// 1P 21件の場合
				page1KyaCnt = 21;
			} else if (HmConst.DM_SHIIRU_24MEN_THREE.equals(this.dmLblCount)) {
				// 1P 24件の場合
				page1KyaCnt = 24;
			}

		}
		//選択された顧客の中から画面に表示される顧客を1件のみリストに取得
		//DBから取ってくると代表者、担当者を出すときに
		List<KokyakuDto> previewKokyaku;
		if ("2".equals(this.putKigyoSyo)) {
			previewKokyaku = this.hmma00808Logic.selTmpIndividualBy2RecordWithCompanyCd(
					this.request.getRequestedSessionId(), this.intIndex, page1KyaCnt, this.sortType008, this.hansokuUserDto.getCompanyCd() );
		} else {
			previewKokyaku = this.hmma00808Logic.selTmpIndividualBy1RecordWithCompanyCd(
					this.request.getRequestedSessionId(), this.intIndex, page1KyaCnt, this.sortType008, this.hansokuUserDto.getCompanyCd() );
		}

		/*
		List<KokyakuDto> previewKokyaku = new ArrayList<KokyakuDto>();
		if (this.displayKokyakuItems != null) {
    		KokyakuDto kdto = this.displayKokyakuItems.get(this.intIndex);
    		previewKokyaku.add(kdto);
		}
		*/

   		dmPdfLogic.setAtesakiDataList(previewKokyaku);
   		//リストの最初を表示
		this.dmPdfLogic.setIntIndex(null);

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

	        // 差出人Dto
	        this.dMSashidashiLogic.setDmSenderDto(this.dmSenderDto);
			// 印刷の種類①
	        this.dMSashidashiLogic.setPRegType1(this.pRegType1);
			// テキストの向き
	        this.dMSashidashiLogic.setPutTextDest(false);
			// フォントの種類
	        this.dMSashidashiLogic.setPutFont(this.putFont);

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
			this.dmSenderDto = this.hmma00808Logic.getDmSender(this.getHansokuUserDto().getCompanyCd(), pDmSender);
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

    	// #602 宛名印刷改修 Add※クリア後に設定する必要有り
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

		//2010/08/22 ikemoto サイズが別画面から戻ると消えるので再設定
		/*
   		if (this.displayKokyakuItems != null) {
   			this.intMaxIndex = this.displayKokyakuItems.size();
   		}
		*/

		if (GrStr.nullChanged(this.pRegType1,"") != "") {
			//シール以外または、シールかつ1枚に単一顧客の場合
			if (!this.pRegType1.equals(HmConst.DM_SHIIRU) || (HmConst.DM_SHIIRU.equals(this.pRegType1) && "0".equals(this.putSheeruKyaku))) {
		   		//this.blnDoNextDisabled = false;
				// まだ次ページが存在するか
				if (this.intIndex >= this.intMaxIndex -1) {
					this.blnDoNextDisabled = true;
				} else {
					this.blnDoNextDisabled = false;
				}
		   		if (this.intIndex == 0) {
		   			this.blnDoPrevDisabled = true;
		   		} else {
		   			this.blnDoPrevDisabled = false;
		   		}
			} else {
				if (this.intMaxIndex > page1KyaCnt) {
					//this.blnDoNextDisabled = false;
					if (this.intIndex == 0) {
						this.blnDoPrevDisabled = true;
					} else {
						this.blnDoPrevDisabled = false;
					}
				} else {
					//this.blnDoNextDisabled = true;
					if (this.intIndex == 0) {
						this.blnDoPrevDisabled = true;
					} else {
						this.blnDoPrevDisabled = false;
					}
				}

				// まだ次ページが存在するか
				if (this.intIndex + page1KyaCnt > this.intMaxIndex -1) {
					this.blnDoNextDisabled = true;
				} else {
					this.blnDoNextDisabled = false;
				}

			}
		}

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
			if (intLoop >= 100) {
				clog.error("「basePdf.pdf」の読込可能待ちでタイムアウト(10秒)");
				break;
			}
			Thread.sleep(100);
			intLoop++;
		} while (file.canRead() == false);

		// ファイル名の後ろの[No]がページ指定、指定しない場合で変換元が複数ページの場合filename_1のようにファイル名の後に番号が付く

		String cmdline = null;
		if (hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY).equals("http://localhost:8080/")) {
			// Windows環境下でのテスト用
			cmdline = hmProp.rPropStr(HmConst.HMMA_IMAGEMAGICK_PATH) + " -quality 100 -resize 100% " + this.wFilePath + " " + this.wFilePath2;
			try {
				Integer result = hmma00808Logic.doProcOnApSvr(cmdline, 10);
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
					Integer result = hmma00808Logic.doProcOnApSvr(cmdline, 10);
					if (result != 0) {
						clog.error("■■■Shell Command returns error (" + cmdline + ") = " + result.toString());
					}
				} catch(Exception e) {
					clog.error("■■■doProcOnApSvr() throws " + e.getClass().getSimpleName());
				}
			} else {
				// NFSサーバでImageMagickを実行する
				hmma00808Logic.doProc(cmdline);
				intLoop = 0;
		    	//HTML表示時に画像生成が追いついてないことがあったので読み込み可能になるまでループ
		    	file = new File(this.wFilePath2);
		    	do {
		    		// 規定回数に達した場合ループを抜ける
					if (intLoop >= 100) {
						clog.error("「convimage.jpg」の読込可能待ちでタイムアウト(10秒)");
						break;
					}
					Thread.sleep(100);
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
	 * １つ前のデータを表示
	 * @return
	 * @throws Exception
	 */
	public Class<?> doPrevImage() throws Exception {

		//2010/08/22 ikemoto サイズが別画面から戻ると消えるので再設定
		/*
   		if (this.displayKokyakuItems != null) {
   			this.intMaxIndex = this.displayKokyakuItems.size();
   		}
		*/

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
		this.preViewImgPath = "";

		//1ページに表示する顧客数
		int page1KyaCnt = 1;
		if (HmConst.DM_SHIIRU_10MEN.equals(this.dmLblCount)) {
			// 1P 10件の場合
			page1KyaCnt = 10;
		} else if (HmConst.DM_SHIIRU_12MEN.equals(this.dmLblCount)) {
			// 1P 12件の場合
			page1KyaCnt = 12;
		} else if (HmConst.DM_SHIIRU_14MEN.equals(this.dmLblCount)) {
			// 1P 14件の場合
			page1KyaCnt = 14;
		} else if (HmConst.DM_SHIIRU_16MEN.equals(this.dmLblCount)) {
			// 1P 16件の場合
			page1KyaCnt = 16;
		} else if (HmConst.DM_SHIIRU_15MEN_THREE.equals(this.dmLblCount)) {
			// 1P 15件の場合
			page1KyaCnt = 15;
		} else if (HmConst.DM_SHIIRU_18MEN_THREE.equals(this.dmLblCount)) {
			// 1P 18件の場合
			page1KyaCnt = 18;
		} else if (HmConst.DM_SHIIRU_21MEN_THREE.equals(this.dmLblCount)) {
			// 1P 21件の場合
			page1KyaCnt = 21;
		} else if (HmConst.DM_SHIIRU_24MEN_THREE.equals(this.dmLblCount)) {
			// 1P 24件の場合
			page1KyaCnt = 24;
		}

		if (GrStr.nullChanged(this.pRegType1,"") != "") {
			//シール以外または、シールかつ1枚に単一顧客の場合
			if (!this.pRegType1.equals(HmConst.DM_SHIIRU) || (HmConst.DM_SHIIRU.equals(this.pRegType1) && "0".equals(this.putSheeruKyaku))) {
				if (this.intIndex == null) {
					this.intIndex = 0;
				}
				if (this.intIndex != 0) {
					this.intIndex --;
				}
			} else {
				if (this.intIndex == null) {
					this.intIndex = 0;
				}
				if (this.intIndex > page1KyaCnt) {
					this.intIndex -= page1KyaCnt;
				} else {
					this.intIndex = 0;
				}
			}
		}
		// pdf作成
		doMakePdf();
		this.blnDoNextDisabled = false;
		this.blnDoPrevDisabled = false;
		if (GrStr.nullChanged(this.pRegType1,"") != "") {
			//シール以外または、シールかつ1枚に単一顧客の場合
			if (!this.pRegType1.equals(HmConst.DM_SHIIRU) || (HmConst.DM_SHIIRU.equals(this.pRegType1) && "0".equals(this.putSheeruKyaku))) {
				// まだ前ページが存在するか
				if (intIndex == 0) {
					this.blnDoPrevDisabled = true;
				}
			} else {
				// まだ前ページが存在するか
				if (this.intIndex <= page1KyaCnt) {
					this.blnDoPrevDisabled = true;
				}

			}
		}
		return null;
	}

	/**
	 * １つ次のデータを表示
	 * @return
	 * @throws Exception
	 */
	public Class<?> doNextImage() throws Exception {

		//2010/08/22 ikemoto サイズが別画面から戻ると消えるので再設定
		/*
   		if (this.displayKokyakuItems != null) {
   			this.intMaxIndex = this.displayKokyakuItems.size();
   		}
   		*/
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

		//1ページに表示する顧客数
		int page1KyaCnt = 1;
		if (HmConst.DM_SHIIRU_10MEN.equals(this.dmLblCount)) {
			// 1P 10件の場合
			page1KyaCnt = 10;
		} else if (HmConst.DM_SHIIRU_12MEN.equals(this.dmLblCount)) {
			// 1P 12件の場合
			page1KyaCnt = 12;
		} else if (HmConst.DM_SHIIRU_14MEN.equals(this.dmLblCount)) {
			// 1P 14件の場合
			page1KyaCnt = 14;
		} else if (HmConst.DM_SHIIRU_16MEN.equals(this.dmLblCount)) {
			// 1P 16件の場合
			page1KyaCnt = 16;
		} else if (HmConst.DM_SHIIRU_15MEN_THREE.equals(this.dmLblCount)) {
			// 1P 15件の場合
			page1KyaCnt = 15;
		} else if (HmConst.DM_SHIIRU_18MEN_THREE.equals(this.dmLblCount)) {
			// 1P 18件の場合
			page1KyaCnt = 18;
		} else if (HmConst.DM_SHIIRU_21MEN_THREE.equals(this.dmLblCount)) {
			// 1P 21件の場合
			page1KyaCnt = 21;
		} else if (HmConst.DM_SHIIRU_24MEN_THREE.equals(this.dmLblCount)) {
			// 1P 24件の場合
			page1KyaCnt = 24;
		}

		this.blnDoNextDisabled = false;
		this.blnDoPrevDisabled = false;
		if (GrStr.nullChanged(this.pRegType1,"") != "") {
			//シール以外または、シールかつ1枚に単一顧客の場合
			if (!this.pRegType1.equals(HmConst.DM_SHIIRU) || (HmConst.DM_SHIIRU.equals(this.pRegType1) && "0".equals(this.putSheeruKyaku))) {
				if (this.intIndex == null) {
					this.intIndex = 0;
				}
				if (this.intMaxIndex -1 > this.intIndex) {
					this.intIndex ++;
				}
			} else {
				if (this.intIndex == null) {
					this.blnDoNextDisabled = true;
					this.intIndex = 0;
				}
				if (this.intMaxIndex - page1KyaCnt > this.intIndex) {
					this.blnDoNextDisabled = false;
					this.intIndex += page1KyaCnt;
				}
			}
		}
		// pdf作成
		doMakePdf();
		this.blnDoNextDisabled = false;
		this.blnDoPrevDisabled = false;
		if (GrStr.nullChanged(this.pRegType1,"") != "") {
			//シール以外または、シールかつ1枚に単一顧客の場合
			if (!this.pRegType1.equals(HmConst.DM_SHIIRU) || (HmConst.DM_SHIIRU.equals(this.pRegType1) && "0".equals(this.putSheeruKyaku))) {
				// まだ次ページが存在するか
				if (this.intIndex >= this.intMaxIndex -1) {
					this.blnDoNextDisabled = true;
				}
			} else {
				// まだ次ページが存在するか
				if (this.intIndex + page1KyaCnt >= this.intMaxIndex -1) {
					this.blnDoNextDisabled = true;
				}
			}
		}
		return null;
	}

	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo(PrintUserTypeDto dto){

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
	public Class<?> prerender() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

        //レイアウト情報設定
        this.setInfoForLayout();

		//権限設定
		this.setAuthority(PAGE_ID);

        this.putFontItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_FONT_KBN);

		if (this.blnConf == true) {
			this.blnConf = false;
			//this.initFlg = true;
			//this.doMakePdf();
		}


		return null;
	}

	public Class<?> doSelectedDetail() throws Exception {

		//2010/08/22 ikemoto サイズが別画面から戻ると消えるので再設定
		/*
   		if (this.displayKokyakuItems != null) {
   			this.intMaxIndex = this.displayKokyakuItems.size();
   		}
   		*/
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

		this.blnDoNextDisabled = false;
		this.blnDoPrevDisabled = false;

 		if (GrStr.nullChanged(this.pRegType1,"") != "") {
			//シール以外または、シールかつ1枚に単一顧客の場合
			if (!this.pRegType1.equals(HmConst.DM_SHIIRU) || (HmConst.DM_SHIIRU.equals(this.pRegType1) && "0".equals(this.putSheeruKyaku))) {
				// まだ前ページが存在するか
				if (intIndex == 0) {
					this.blnDoPrevDisabled = true;
				}
				// まだ次ページが存在するか
				if (this.intIndex == this.intMaxIndex -1) {
					this.blnDoNextDisabled = true;
				}
			} else {
				// まだ前ページが存在するか
				if (this.intIndex == 0) {
					this.blnDoPrevDisabled = true;
				}
				// まだ次ページが存在するか
				if (this.intIndex >= this.intMaxIndex -1) {
					this.blnDoNextDisabled = true;
				}
			}
		}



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
		//this.openSelTempWindowFlg = true;
		return Hmma00802Page.class;
	}

	/**
	 * 差出人の編集
	 *
	 */
	public Class<?> doSenderEdit() {
		return Hmma00810Page.class;
	}

	/**
	 * アップロード画像のURLを返す
	 */
	public String getUpLoadImgUrl(String imageTmpFolder, String upfn) throws IOException {

		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.DM_IMAGE_FOLDER_NAME + "/" +
			imageTmpFolder + "/" +
			upfn;
	}

	/**
	 * アップロード画像のURLをセット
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
		return strVar;	}

	/**
	 * ページ数表示
	 * @return
	 */
	public String getdisplayIndexStyle() {
		String strVar="display:none;";
		if (this.preViewImgPath != null) {
			if (this.preViewImgPath != "") {
				strVar = "";
			}
		}
		return strVar;
	}

	/**
	 * 前へボタン画像ダイナミックプロパティ
	 * @return
	 */
	public String getdoPrevImageButtonSrc() {
		String strVar = "../../../img/hmma/buttons/btn_prev_atena_down.png";

		if (this.wFilePath3 != null) {
			if (this.wFilePath3 != "") {
				if (this.blnDoPrevDisabled == false) {
					strVar = "../../../img/hmma/buttons/btn_prev_atena_off.png";
				}
			}
		}
		return strVar;
	}

	/**
	 * 次へボタン画像ダイナミックプロパティ
	 * @return
	 */
	public String getdoNextImageButtonSrc() {
		String strVar = "../../../img/hmma/buttons/btn_next_atena_down.png";
		if (this.wFilePath3 != null) {
			if (this.wFilePath3 != "") {
				if (this.blnDoNextDisabled == false) {
					strVar = "../../../img/hmma/buttons/btn_next_atena_off.png";
				}
			}
		}
		return strVar;
	}

	/**
	 * 前へボタンダイナミックプロパティ
	 * @return
	 */
	public boolean getdoPrevImageLinkDisabled() {
		boolean blnVar = true;
		if (this.wFilePath3 != null) {
			if (this.wFilePath3 != "") {
				if (this.blnDoPrevDisabled == false) {
					blnVar = false;
				}
			}
		}
		return blnVar;
	}

	/**
	 * 次へボタンダイナミックプロパティ
	 * @return
	 */
	public boolean getdoNextImageLinkDisabled() {
		boolean blnVar = true;
		if (this.wFilePath3 != null) {
			if (this.wFilePath3 != "") {
				if (this.blnDoNextDisabled == false) {
					blnVar = false;
				}
			}
		}
		return blnVar;
	}

	/**
	 * 前へボタンダイナミックプロパティ
	 * @return
	 */
	public String getdoPrevImageLinkOnclick() {
		String strVar = "";
		if (this.wFilePath3 != null) {
			if (this.wFilePath3 != "") {
				if (this.blnDoPrevDisabled == false) {
					strVar = "setPdfToImagePrev();";
				}
			}
		}
		return strVar;
	}

	/**
	 * 次へボタンダイナミックプロパティ
	 * @return
	 */
	public String getdoNextImageLinkOnclick() {
		String strVar = "";
		if (this.wFilePath3 != null) {
			if (this.wFilePath3 != "") {
				if (this.blnDoNextDisabled == false) {
					strVar = "setPdfToImageNext();";
				}
			}
		}
		return strVar;
	}

	/**
	 * 顧客一覧のプレビュー有無
	 * @return
	 */
	public boolean isPreview() {

		//シールかつ1ページに複数顧客ならばプレビュー無し
		if (this.sheeruFlg && "1".equals(putSheeruKyaku)) {
			return false;
		} else {
			return true;
		}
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

		if(HmConst.DM_SHIIRU.equals(this.pRegType1)){
			//印刷の種類１が「宛名シール」の場合は差出人を非表示
			return true;
		}else{
			//印刷の種類１が「宛名シール」以外の場合（「定形はがき」、「封筒」、「ユーザ定義用紙」）
			//差出人が選択されていなければ非表示
			if(this.pDmSender == null){
				return true;
			}else{
				return false;
			}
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
	 *  顧客リストの住所ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKyaAddTpTitle() {
		return this.displayKokyakuItems.get(this.displayKokyakuIndex).getKyaAddressDsp();
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getmgIndividualKokyakurowStyleClass() {
		return (this.displayKokyakuIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 累計売上高 ソートボタン処理
	 * @return
	 */
	public Class<Hmma00808Page> doTotalSort() throws Exception {

		//データ検索
		this.sortType008 = true == HmConst.SORT_TOTAL_SALES_ASC.equals( this.sortType008 ) ? HmConst.SORT_TOTAL_SALES_DESC : HmConst.SORT_TOTAL_SALES_ASC;
		//再検索
		this.doSerch(true);

		//プレビュー再作成
		this.doMakePdf();

		return null;
	}

	/**
	 * 累計売上高 ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoTotalSortLinkStyleClass(){

		if(HmConst.SORT_TOTAL_SALES_ASC.equals( this.sortType008 )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_TOTAL_SALES_DESC.equals( this.sortType008 )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}

	}

	/**
	 * 累計来店回数 ソートボタン処理
	 * @return
	 */
	public Class<Hmma00808Page> doVisitCountSort() throws Exception {

		//データ検索
		this.sortType008 = true == HmConst.SORT_VISIT_COUNT_ASC.equals( this.sortType008 ) ? HmConst.SORT_VISIT_COUNT_DESC : HmConst.SORT_VISIT_COUNT_ASC;
		//再検索
		this.doSerch(true);

		//プレビュー再作成
		this.doMakePdf();

		return null;
	}

	/**
	 * 累計来店回数 ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoVisitCountSortLinkStyleClass(){

		if(HmConst.SORT_VISIT_COUNT_ASC.equals( this.sortType008 )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_VISIT_COUNT_DESC.equals( this.sortType008 )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}

	}

	/**
	 * 編集ボタンオンクリックイベント
	 * @return
	 */
	public String getdoselectedDetailLinkOnclick() {
		int intfrom = this.dispCntFrom - 1 + this.displayKokyakuIndex;
		return 	"setRenderStyle('includeChildBody:hmma00808Form:displayKokyakuItems:" + this.displayKokyakuIndex + ":doSelectedDetail', " + intfrom + ");";
	}

	/**
	 * 顧客名ソートボタン処理
	 * @return
	 */
	public Class<?> doKyaNameSort() throws Exception {

		// ソートタイプ指定
		this.sortType008 = true == HmConst.SORT_KYANAME_ASC.equals( this.sortType008 ) ? HmConst.SORT_KYANAME_DESC : HmConst.SORT_KYANAME_ASC;

		// 印刷対象一覧検索処理
		this.doSerch(true);

		//プレビュー再作成
		this.doMakePdf();

		return null;
	}

	/**
	 * 顧客名ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoKyaNameSortLinkStyleClass(){

		if(HmConst.SORT_KYANAME_ASC.equals( this.sortType008 )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_KYANAME_DESC.equals( this.sortType008 )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}

	}

	/**
	 * 会員番号ソートボタン処理
	 * @return
	 */
	public Class<?> doKyakaiinNoSort() throws Exception {

		// ソートタイプ指定
		this.sortType008 = true == HmConst.SORT_KYA_KAIIN_NO_ASC.equals( this.sortType008 ) ? HmConst.SORT_KYA_KAIIN_NO_DESC : HmConst.SORT_KYA_KAIIN_NO_ASC;

		// 印刷対象一覧検索処理
		this.doSerch(true);

		//プレビュー再作成
		this.doMakePdf();

		return null;
	}

	/**
	 * 会員番号ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoKyakaiinNoSortLinkStyleClass(){

		if(HmConst.SORT_KYA_KAIIN_NO_ASC.equals( this.sortType008 )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_KYA_KAIIN_NO_DESC.equals( this.sortType008 )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}

	}

	/**
	 * 選択順ソートボタン処理
	 * @return
	 */
	public Class<?> doSelectionOrderSort() throws Exception {

		// ソートタイプ指定
		this.sortType008 = true == HmConst.SORT_SELECTION_ORDER_ASC.equals( this.sortType008 ) ? HmConst.SORT_SELECTION_ORDER_DESC : HmConst.SORT_SELECTION_ORDER_ASC;

		// 印刷対象一覧検索処理
		this.doSerch(true);

		//プレビュー再作成
		this.doMakePdf();

		return null;
	}

	/**
	 * 選択順ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoSelectionOrderSortLinkStyleClass(){

		if(HmConst.SORT_SELECTION_ORDER_ASC.equals( this.sortType008 )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_SELECTION_ORDER_DESC.equals( this.sortType008 )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}

	}

	/**
	 * 現在表示するページ番号
	 * @return
	 */
	public int getdisplayPageNo() {

		int intVar = 0;
		if (this.intIndex != null) {
			intVar = this.intIndex;
		}

		intVar = (this.pageNum00808-1)*(new Integer(this.pageLimit00808));

		//1ページに表示する顧客数
		int page1KyaCnt = 1;
		if (HmConst.DM_SHIIRU_10MEN.equals(this.dmLblCount)) {
			// 1P 10件の場合
			page1KyaCnt = 10;
		} else if (HmConst.DM_SHIIRU_12MEN.equals(this.dmLblCount)) {
			// 1P 12件の場合
			page1KyaCnt = 12;
		} else if (HmConst.DM_SHIIRU_14MEN.equals(this.dmLblCount)) {
			// 1P 14件の場合
			page1KyaCnt = 14;
		} else if (HmConst.DM_SHIIRU_16MEN.equals(this.dmLblCount)) {
			// 1P 16件の場合
			page1KyaCnt = 16;
		} else if (HmConst.DM_SHIIRU_15MEN_THREE.equals(this.dmLblCount)) {
			// 1P 15件の場合
			page1KyaCnt = 15;
		} else if (HmConst.DM_SHIIRU_18MEN_THREE.equals(this.dmLblCount)) {
			// 1P 18件の場合
			page1KyaCnt = 18;
		} else if (HmConst.DM_SHIIRU_21MEN_THREE.equals(this.dmLblCount)) {
			// 1P 21件の場合
			page1KyaCnt = 21;
		} else if (HmConst.DM_SHIIRU_24MEN_THREE.equals(this.dmLblCount)) {
			// 1P 24件の場合
			page1KyaCnt = 24;
		}

		//シール以外または、シールかつ1枚に単一顧客の場合
		if (!this.pRegType1.equals(HmConst.DM_SHIIRU) || (HmConst.DM_SHIIRU.equals(this.pRegType1) && "0".equals(this.putSheeruKyaku))) {
			intVar = intVar + 1;
		} else {
			// 1P 10件の場合
			intVar = (intVar / page1KyaCnt)+1;
		}
		return intVar;
	}

	/**
	 * 空submit
	 * @return
	 */
	public Class<?> doEmptySubmit() {
		return Hmma00808Page.class;
	}

	public Class<?> doHmma00851() {
		return Hmma00851IfPage.class;
	}

	/**
	 *  その他検索条件の表示
	 * @return　cssのクラス名
	 */
	public String gethelpMessageStyle() {
		if (this.helpMessageOpen) {
			return "";
		} else {
			return "display:none;";
		}
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage008('00808','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage008('00808','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit00808Items.get( this.pageLimit00808Index );

		if( null == this.pageLimit00808 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00808 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00808 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00808;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00808;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00808 = pageLimit;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws Exception {

		FormListDto formListDto =
			this.pageLimit00808Items.get( this.pageLimit00808Index );

		this.pageLimit00808 = formListDto.getValue();

		//再検索
		this.doSerch(true);

		//プレビュー再作成
		this.doMakePdf();

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00808Form:pageLimit00808Items:" + this.pageLimit00808Index + ":doSelectPageLimit');";
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		this.initFlg = false;
		return Hmma00808Page.class;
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
