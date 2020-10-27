/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma008;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.util.GrStr;

/**
 * DM用紙の設定（裏面用）
 *
 * @author ikemoto
 *
 */
public class Hmma00803Page extends Hmma008Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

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
	 * 印刷の種類１
	 */
	@SubapplicationScope
	@Required(target="doNext")
	public String pRegType1;
	/**
	 * 印刷の種類２
	 */
	@SubapplicationScope
	@Required(target="doNext")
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
	 * 郵便番号枠
	 */
	@SubapplicationScope
	public String putAddWaku;

	/**
	 * 差出人
	 */
	@SubapplicationScope
	@Required(target="doNext")
	public String pDmSender;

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
	public boolean stepLevel2;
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


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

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

	/**
	 * 個別指定顧客リスト（モーダルウインドウにて設定される）
	 */
	@SubapplicationScope
	public List<KokyakuDto> mgIndividualKokyakuItems;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 一覧から呼び出された
	 */
	@SubapplicationScope
	public boolean firstFlg;

	/**
	 * 用紙サイズ初期化
	 */
	@SubapplicationScope
	public boolean initFormFlg = false;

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

	/**
	 * 表示データIndex
	 */
	@SubapplicationScope
	public Integer intIndex;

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
	private static final String PAGE_ID = "hmma_hmma008_hmma00803";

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

		//初期値の設定
		if (GrStr.isBlank(this.putAddWaku)
				|| (this.previousViewId.indexOf("00803") < 0 && this.previousViewId.indexOf("00809") < 0)) {

			this.putPrintDest = true;
			this.putTextDest = true;
			this.putAddWaku = "0";

			this.putSashi = false;

			// 用紙設定初期化
			this.pRegType1 = "";
			this.pRegType2 = "";

			this.stepLevel2 = false;

			this.mgIndividualKokyakuItems = null;

			this.pDmSender = StringUtils.EMPTY;
			// フォント設定範囲をクリア
			this.initFontSetting();

			// ページIndexが初期化されないパターンがあるので初期表示時に0初期化する。
			this.intIndex = Integer.valueOf(0);

			this.firstFlg = false;
		}

		//変更前の差出人を取得
		this.preDmSender = this.pDmSender;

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
	 * 印刷の種類２リストの取得
	 * @return
	 */
	public List<FormListDto> ajaxpRegType2List() {

		//最初に表示する画面のリスト
        this.pRegType2Items = this.hmma00800Logic.getType2List(
        		this.getHansokuUserDto().getCompanyCd(), pRegType1, HmConst.PRINT_USER_TYPE_PUT_TYPE_KBN_URA);
        return this.pRegType2Items;
	}

	/**
	 * DMユーザ定義用紙レイアウト編集へ遷移
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	public Class<?> doNext() {

		//宛名シールの場合は用紙方向を設定
		if (HmConst.DM_SHIIRU.equals(this.pRegType1)) {
    		this.putPrintDest = false;
    		this.putTextDest = false;
    		this.putAddWaku = "2";
    		this.putSashi = false;
		} else {
    		//差出人が選択されていれば出力
    		if (GrStr.isBlank(pDmSender)) {
    			this.putSashi = false;
    		} else {
    			this.putSashi = true;
    		}
		}

		//Eapp1081=「印刷の向きを横」、「テキストの向きを縦」での印刷はできません。
		if (putPrintDest != null && putTextDest != null
				&& !putPrintDest && putTextDest) {
			throw new SRuntimeException("Eapp1081", null);
		}

		this.firstFlg = true;
		this.initFormFlg = false;

		//差出人が変更された場合は差出人の編集内容をクリアする
		preDmSender = GrStr.trim(preDmSender);
		if (!preDmSender.equals(pDmSender)) {
			this.clearEditSender();
		}

		// フォント設定初期化判定
		this.confirmFontSetting();

		//DMユーザ定義用紙レイアウト編集へ遷移
		//return Hmma00804Page.class;
		return Hmma00809Page.class;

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
        if (this.stepLevel2 == true) {
        	this.pan2Flg = true;
        } else {
        	this.pan2Flg = false;
        }

        //2010/08/05 ikemoto 用紙種類の選択後にメニューで別機能へ遷移しブラウザで戻ると用紙の種類が変わらないので
		//印刷の種類１リスト
		this.pRegType1Items = this.hmma00800Logic.getType1ListNotSheeru(this.getHansokuUserDto().getCompanyCd(), HmConst.PRINT_USER_TYPE_PUT_TYPE_KBN_URA);

		//印刷の種類１が選択されていない場合はリストの先頭を設定
		if (GrStr.isBlank(this.pRegType1) && this.pRegType1Items != null) {
			this.pRegType1 = this.pRegType1Items.get(0).getValue();
		}
		//印刷の種類２リスト
		this.pRegType2Items = this.hmma00800Logic.getType2List(
				this.getHansokuUserDto().getCompanyCd(), this.pRegType1, HmConst.PRINT_USER_TYPE_PUT_TYPE_KBN_URA);
		this.pRegType2 = this.pRegType2Items.get(0).getValue();

		//差出人リスト
		if(null == this.pDmSenderItems) this.pDmSenderItems = this.hmma00800Logic.getSenderList(this.getHansokuUserDto().getCompanyCd());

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
	 * @return
	 */
	public Class<?> doHmma00809() {

		//Eapp1081=「印刷の向きを横」、「テキストの向きを縦」での印刷はできません。
		if (putPrintDest != null && putTextDest != null
				&& !putPrintDest && putTextDest) {
			throw new SRuntimeException("Eapp1081", null);
		}

		//差出人が変更された場合は差出人の編集内容をクリアする
		preDmSender = GrStr.trim(preDmSender);
		if (!preDmSender.equals(pDmSender)) {
			this.clearEditSender();
		}

		// フォント設定初期化判定
		this.confirmFontSetting();

		return Hmma00809Page.class;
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

		// 差出人郵便番号フォントサイズを初期化
		this.putFontSizeSashiPost = BigDecimal.valueOf(11);
		// 差出人住所フォントサイズを初期化
		this.putFontSizeSashiAddress = BigDecimal.valueOf(11.5);
		// 差出人氏名フォントサイズを初期化
		this.putFontSizeSashi = BigDecimal.valueOf(12);
		// 差出人住所改行入力領域をクリア
		this.putTextSashiAddress = StringUtils.EMPTY;
		// 差出人氏名改行入力領域をクリア
		this.putTextSashi = StringUtils.EMPTY;
		// 変更前差出人をクリア
		this.preSenderCd = StringUtils.EMPTY;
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

	/**
	 * 座標再設置を確認する
	 */
	private void confirmFontSetting() {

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

		// 用紙や向きなど変わっていれば初期化
		if (isConfirmXyFlg) {
			// 差出人郵便番号フォントサイズを初期化
			this.putFontSizeSashiPost = BigDecimal.valueOf(11);
			// 差出人住所フォントサイズを初期化
			this.putFontSizeSashiAddress = BigDecimal.valueOf(11.5);
			// 差出人氏名フォントサイズを初期化
			this.putFontSizeSashi = BigDecimal.valueOf(12);
			// 差出人住所改行入力領域をクリア
			this.putTextSashiAddress = StringUtils.EMPTY;
			// 差出人氏名改行入力領域をクリア
			this.putTextSashi = StringUtils.EMPTY;
		}
	}
}
