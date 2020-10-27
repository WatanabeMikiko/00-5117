/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma008;

import java.math.BigDecimal;
import java.util.List;

import org.seasar.framework.util.StringUtil;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PrintRegularType2Dao;
import jp.co.groony.hm.dto.DmSenderDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PrintRegularType2Dto;
import jp.co.groony.hm.dto.PrintUserTypeDto;
import jp.co.groony.hm.web.hmma.logic.DMSashidashiLogic;

/**
 * DM用紙の設定（裏面用）レイアウト
 * @author ikemoto
 *
 */
public class Hmma00804Page extends Hmma008Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 差出人郵便番号フォントサイズ
	 */
	@SubapplicationScope
	@NumberLength(fractionMax = 1, integralMax = 2)
	public BigDecimal putFontSizeSashiPost;

	/**
	 * 差出人住所フォントサイズ
	 */
	@NumberLength(fractionMax = 1, integralMax = 2)
	@SubapplicationScope
	public BigDecimal putFontSizeSashiAddress;

	/**
	 * 差出人氏名フォントサイズ
	 */
	@SubapplicationScope
	@NumberLength(fractionMax = 1, integralMax = 2)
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
	 * 太字
	 */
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
	 * 初回表示フラグ
	 */
	@SubapplicationScope
	public boolean initFlg;

	@SubapplicationScope
	public boolean blnConf;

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

	/**
	 * 設定完了フラグ
	 */
	@PageScope
	public boolean selectedFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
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
	private static final String PAGE_ID = "hmma_hmma008_hmma00804";

	/**
	 * 宛名シール
	 */
	public PrintRegularType2Dao printRegularType2Dao;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 前画面へ戻る
	 * @return
	 */
	public Class<?> doHmma00803() {
		//一覧画面に遷移
		return Hmma00803Page.class;
	}

	/**
	 * @return
	 */
	public Class<?> initialize() throws Exception {

		//2010/08/12 ikemoto ブラウザの更新ボタン押下で宛名などの位置がずれるため最初の一回のみしか処理しない
		//ブラウザで更新ボタンが押された場合は前画面に戻る
		if (this.previousViewId.indexOf("hmma00804") != -1) {
			return Hmma00809Page.class;
		}

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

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
    		//表示位置を初期化しない
    		this.setXYFlg = true;

    		// 個別フォント設定
    		this.setIndividualFontField();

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
        		//印刷の種類１が「ユーザ定義用紙」の場合は登録済の内容を取得
        		if (HmConst.DM_USER_PAPER.equals(this.pRegType1)) {
        			PrintUserTypeDto printUserTypeDto =
        				this.hmma00802Logic.getPrintUserType(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(pRegType2));
        			this.setPageInfo(printUserTypeDto);

        			//項目位置は登録されている値で表示する
            		this.setXYFlg = true;
        		} else {
        			//項目位置を初期表示する
        			this.setXYFlg = false;
                	this.horizonSP = 3;
                	this.verticalSP = 0;

        		}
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

   		//一覧から呼び出された
   		this.firstFlg = false;

    	//郵便番号枠なし
    	//this.putAddWaku = false;
    	//切手スペース
    	this.putPostSp = true;
    	//宛先なし
    	this.putAtesaki = false;
    	//差出人あり
    	this.putSashi = true;

		// 個別フォント設定
		this.setIndividualFontField();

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

	public Class<?> doConfirm() {
		this.blnConf = true;
		this.selectedFlg = true;
		return Hmma00809Page.class;
	}

	public Class<?> doHmma00809() {
		return Hmma00809Page.class;
	}


	/**
	 * 個別フォント設定の領域設定
	 */
	private void setIndividualFontField() {

//TODO:要確認
//		// フォント設定範囲の初期化を行う
//		if (StringUtils.isEmpty(this.fontSettingScope)) {
//			this.fontSettingScope = "0";
			this.putFontSizeSashiPost = BigDecimal.valueOf(11);
			this.putFontSizeSashiAddress = BigDecimal.valueOf(11.5);
			this.putFontSizeSashi = BigDecimal.valueOf(12);
//		}
		// 差出人が変わった場合のみ
		if (StringUtil.isEmpty(this.putTextSashiAddress)) {
			this.putTextSashiAddress = this.getSashiAddress();
		}
		// 差出人が変わった場合のみ
		if (StringUtil.isEmpty(this.putTextSashi)) {
			this.putTextSashi = this.getSashiName();
		}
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
		// 変更前差出人コードを取得する。
		this.preSenderCd = String.valueOf(dmSenderDto.getCompanyCd()) + String.valueOf(dmSenderDto.getDmsNo());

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
		// 変更前差出人コードを取得する。
		this.preSenderCd = String.valueOf(dmSenderDto.getCompanyCd()) + String.valueOf(dmSenderDto.getDmsNo());

        return this.dMSashidashiLogic.getName();
	}
}
