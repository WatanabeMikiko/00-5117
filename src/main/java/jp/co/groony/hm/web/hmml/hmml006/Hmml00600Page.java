/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 会員情報画面
 */
package jp.co.groony.hm.web.hmml.hmml006;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 *  PC用会員ページ － ご意見ご要望画面
 *
 * @author abe
 *
 */
public class Hmml00600Page extends HmmlPage {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 本文
	 */
	@SubapplicationScope
	@Length(maximum=18000)
	@Required(target="doHmml00601")
	public String smgText;
	/**
	 * 本文
	 */
	@SubapplicationScope
	public String smgTextMessage;

	/**
	 * 表示フラグ（エラー時送信フォームを表示させないようにするため）
	 */
	public boolean dispFlag;

//	/**
//	 * マイ店舗
//	 */
//	@PageScope
//	public String kyaMyTenpoDisp;
//
//	/**
//	 * メールアドレス
//	 */
//	@PageScope
//	public String kyaMailAddress;
//
//	/**
//	 * 客のパスワード
//	 */
//	@PageScope
//	public String kyaPass;
//
//	/**
//	 * 会員番号
//	 */
//	@PageScope
//	public String kyaKaiinNo;
//
//	/**
//	 * 公開会員番号
//	 */
//	@PageScope
//	public String kyaPublicKaiinNo;
//
//	/**
//	 * 累計ポイント
//	 */
//	@PageScope
//	public Integer kyaPoint;
//
//	/**
//	 * 顧客　姓
//	 */
//	@PageScope
//	public String kyaNameSei;
//
//	/**
//	 * 顧客　名
//	 */
//	@PageScope
//	public String kyaNameMei;
//
//	/**
//	 * 顧客フリガナ
//	 */
//	@PageScope
//	public String kyaFurigana;
//
//	/**
//	 * 顧客名
//	 */
//	@PageScope
//	public String kyaName;
//
//	/**
//	 * 性別（表示用）
//	 */
//	@PageScope
//	public String kyaSexDsp;
//
//	/**
//	 * 年代（表示用）
//	 */
//	@PageScope
//	public String kyaNendaiDsp;
//
//	/**
//	 * 生年月日
//	 */
//	@PageScope
//	@DateTimeConverter(pattern="yyyy/MM/dd")
//	public Date kyaBirthday;
//
//	/**
//	 * 電話番号1
//	 */
//	@PageScope
//	public String kyaTel1;
//
//	/**
//	 * 携帯電話番号（1～3桁）
//	 */
//	@PageScope
//	public String kyaMTel1;
//
//	/**
//	 * 都道府県名
//	 */
//	@PageScope
//	public String kyaAddDsp;
//
//	/**
//	 * 住所1(市町村)
//	 */
//	@PageScope
//	public String kyaAddress1;
//
//	/**
//	 * 住所2(区番地建物)
//	 */
//	@PageScope
//	public String kyaAddress2;
//
//	/**
//	 * 住所3(予備)
//	 */
//	@PageScope
//	public String kyaAddress3;
//
//	/**
//	 * メルマガ購読フラグ
//	 */
//	@PageScope
//	public boolean mgFlg;
//
//	/**
//	 * アンケート対象フラグ
//	 */
//	@PageScope
//	public boolean enqFlg;
//
//	/**
//	 * 予約メール事前通知
//	 */
//	@PageScope
//	public String kyaReservationMailDaysDisp;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
//	/**
//	 * 画面ロジック
//	 */
//	public transient Hmml00600Logic hmml00600Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {

		this.dispFlag = true;

		//顧客のメールアドレスの設定が無い場合エラー
		if(GrStr.isBlank(this.kokyakuLoginDto.getKyaMailAddress())) {
			this.dispFlag = false;
			//エラーメッセージ
			throw new SRuntimeException("Eapp1141");
		}

		//顧客の名前の設定が無い場合エラー
		if(GrStr.isBlank(this.kokyakuLoginDto.getKyaName())) {
			this.dispFlag = false;
			//エラーメッセージ
			throw new SRuntimeException("Eapp1142");
		}

		//パラメータマスタに送信先メールアドレスの設定が無い場合エラー
		if(GrStr.isBlank(this.hmCommonLogic.getStrParam(null, null, "hmmk00501.mail.address"))) {
			this.dispFlag = false;
			//エラーメッセージ
			throw new SRuntimeException("Eapp1143");
		}

		// スタイル指定
		this.hmmlDataDto.setStyleColor("opinion");
		this.hmmlDataDto.setStyleName("white");

//		this.hmmlDataDto.setDisplayReservation(false);	// レイアウト予約 非表示
//
//		this.kokyakuLoginDto = this.hmml00600Logic.getKokyakuData(this.kokyakuLoginDto.getKokyakuCd());
//
//		this.kyaKaiinNo = this.kokyakuLoginDto.getKyaKaiinNo();
//		this.kyaPublicKaiinNo = this.kokyakuLoginDto.getKyaPublicKaiinNo();
//		this.kyaName = this.kokyakuLoginDto.getKyaName();
//		this.kyaNameSei= this.kokyakuLoginDto.getKyaNameSei();
//		this.kyaNameMei = this.kokyakuLoginDto.getKyaNameMei();
//		this.kyaFurigana = this.kokyakuLoginDto.getKyaFurigana();
//		this.kyaMailAddress = this.kokyakuLoginDto.getKyaMailAddress();
//		this.kyaAddDsp = GrStr.isBlank(this.kokyakuLoginDto.getKyaAddCd()) ? "" : this.hmml00600Logic.hanyouGetItemName(HmConst.HCD_AREA_CD, this.kokyakuLoginDto.getKyaAddCd());
//		this.kyaAddress1 = this.kokyakuLoginDto.getKyaAddress1();
//		this.kyaAddress2 = this.kokyakuLoginDto.getKyaAddress2();
//		this.kyaAddress3 = this.kokyakuLoginDto.getKyaAddress3();
//		this.kyaPass = this.kokyakuLoginDto.getKyaPass();
//		this.kyaSexDsp = this.kokyakuLoginDto.getKyaSexDsp();
//		this.kyaTel1 = this.kokyakuLoginDto.getKyaTel1();
//		this.kyaMTel1 = this.kokyakuLoginDto.getKyaMTel1();
//		this.kyaPoint = this.kokyakuLoginDto.getKyaPoint();
//
//		kyaBirthday = this.kokyakuLoginDto.getKyaBirthday();
//
//		this.kyaNendaiDsp = this.hmml00600Logic.getKyaNendaiDsp(this.kokyakuLoginDto.getKyaNendai());	// 年代
//		this.kyaMyTenpoDisp =this.hmml00600Logic.getKyaMyTenpoDsp(this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKyaMyTenpo());
//
//		this.mgFlg = this.kokyakuLoginDto.isMgFlg();
//		this.enqFlg = this.kokyakuLoginDto.isEnqFlg();
//		this.kyaReservationMailDaysDisp = this.hmml00600Logic.getKyaReservationMailDaysDsp(this.kokyakuLoginDto.getKyaReservationMaildays());

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> prerender() {

		this.hasMessages = FacesMessageUtil.hasMessages();

		return null;
	}

	/**
	 * メール送信確認画面
	 */
	public Class doHmml00601(){
		return Hmml00601Page.class;
	}

	/**
	 * 編集処理
	 * @return Class
	 */
	public Class<?> doEdit() {
		return Hmml00601Page.class;
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}
}
