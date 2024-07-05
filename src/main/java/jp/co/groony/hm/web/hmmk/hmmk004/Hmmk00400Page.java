/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk004;

import java.io.IOException;
import java.util.Date;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * モバイル－会員情報編集　ページ
 *
 *
 * @author fukuie
 *
 */
public class Hmmk00400Page extends HmmkPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 会員番号
	 */
	@PageScope
	public String kyaKaiinNo;

	/**
	 * 公開会員番号
	 */
	@PageScope
	public String kyaPublicKaiinNo;

	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaName;

	/**
	 * 顧客　姓
	 */
	@PageScope
	public String kyaNameSei;

	/**
	 * 顧客　名
	 */
	@PageScope
	public String kyaNameMei;

	/**
	 * 顧客フリガナ
	 */
	@PageScope
	public String kyaFurigana;

	/**
	 * メールアドレス
	 */
	@PageScope
	public String kyaMailAddress;

	/**
	 * 電話番号1
	 */
	@PageScope
	public String kyaTel1;

	/**
	 * 郵便番号
	 */
	@PageScope
	public String kyaPostNo1;

	/**
	 * 都道府県コード
	 */
	@PageScope
	public String kyaAddCd;

	/**
	 * 客のパスワード
	 */
	@PageScope
	public String kyaPass;

	/**
	 * 都道府県名
	 */
	@PageScope
	public String kyaAddDsp;

	/**
	 * 住所1(市町村)
	 */
	@PageScope
	public String kyaAddress1;

	/**
	 * 住所2(区番地建物)
	 */
	@PageScope
	public String kyaAddress2;

	/**
	 * 住所3(予備)
	 */
	@PageScope
	public String kyaAddress3;

	/**
	 * 性別（表示用）
	 */
	@PageScope
	public String kyaSexDsp;

	/**
	 * 携帯電話番号（1～3桁）
	 */
	@PageScope
	public String kyaMTel1;

	/**
	 * メルマガ/ステップメール購読フラグ
	 */
	@PageScope
	public boolean mgFlg;

	/**
	 * アフターフォローメール購読フラグ
	 */
	@PageScope
	public boolean afmailFlg;

	/**
	 * ニュースレター購読フラグ
	 */
	@PageScope
	public boolean nlmailFlg;

	/**
	 * アンケート対象フラグ
	 */
	@PageScope
	public boolean enqFlg;

	/**
	 * 累計ポイント
	 */
	@PageScope
	public Integer kyaPoint;

	/**
	 * セッションID
	 */
	@PageScope
	public String sessionid;

	/**
	 * 生年月日
	 */

	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date kyaBirthday;

	/**
	 * 予約メール事前通知
	 */
	@PageScope
	public String kyaReservationMailDaysDisp;

	/**
	 * マイ店舗
	 */
	@PageScope
	public String kyaMyTenpoDisp;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmk00400Logic hmmk00400Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		if (this.isUrlRedirect()) {
			this.replaceUrlRedirect();
			return null;
		}

		this.kokyakuLoginDto = this.hmmk00400Logic.getKokyakuData(this.kokyakuLoginDto.getKokyakuCd());

		this.kyaKaiinNo = this.kokyakuLoginDto.getKyaKaiinNo();
		this.kyaPublicKaiinNo = this.kokyakuLoginDto.getKyaPublicKaiinNo();
		this.kyaName = this.kokyakuLoginDto.getKyaName();
		this.kyaNameSei= this.kokyakuLoginDto.getKyaNameSei();
		this.kyaNameMei = this.kokyakuLoginDto.getKyaNameMei();
		this.kyaFurigana = this.kokyakuLoginDto.getKyaFurigana();
		this.kyaMailAddress = this.kokyakuLoginDto.getKyaMailAddress();
		this.kyaTel1 = this.kokyakuLoginDto.getKyaTel1();
		this.kyaPostNo1 = this.kokyakuLoginDto.getKyaPostNo1();
		this.kyaAddDsp = GrStr.isBlank(this.kokyakuLoginDto.getKyaAddCd()) ? "" : this.hmmk00400Logic.hanyouGetItemName(HmConst.HCD_AREA_CD, this.kokyakuLoginDto.getKyaAddCd());
		this.kyaAddress1 = this.kokyakuLoginDto.getKyaAddress1();
		this.kyaAddress2 = this.kokyakuLoginDto.getKyaAddress2();
		this.kyaAddress3 = this.kokyakuLoginDto.getKyaAddress3();
		this.kyaPass = this.kokyakuLoginDto.getKyaPass();
		this.kyaSexDsp = this.kokyakuLoginDto.getKyaSexDsp();
		this.kyaMTel1 = this.kokyakuLoginDto.getKyaMTel1();
		this.mgFlg = this.kokyakuLoginDto.isMgFlg();
		this.afmailFlg = this.kokyakuLoginDto.isAfmailFlg();
		this.nlmailFlg = this.kokyakuLoginDto.isNlmailFlg();
		this.enqFlg = this.kokyakuLoginDto.isEnqFlg();
		this.kyaPoint = this.kokyakuLoginDto.getKyaPoint();
		//生年月日
		this.kyaBirthday = this.kokyakuLoginDto.getKyaBirthday();
		this.kyaReservationMailDaysDisp = this.hmmk00400Logic.getKyaReservationMailDaysDisp(this.kokyakuLoginDto.getKyaReservationMaildays());
		this.kyaMyTenpoDisp =this.hmmk00400Logic.getKyaMyTenpoDisp(this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKyaMyTenpo());
		this.pointActiveFlg = this.hmmk00400Logic.getPointActiveFlg(this.kokyakuLoginDto.getCompanyCd());

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class prerender() throws IOException {

		if (this.replaceUrlRedirectFlg) return null;

		this.addUrlParam();

		return null;
	}

	/**
	 * 会員メニュー画面遷移
	 * @return
	 * @throws IOException
	 */
	public Class doHmmk00401() throws IOException{

		return Hmmk00401Page.class;
	}

	/**
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMK_LAYOUT_HTML;
	}

	/**
	 * 都道府県と市区町村が入力されているか
	 * @return
	 */
	public boolean isAddressInput(){
		KokyakuLoginDto kokyakuLoginDto = this.hmmk00400Logic.getKokyakuData(this.kokyakuLoginDto.getKokyakuCd());
		return !(GrStr.isBlank(kokyakuLoginDto.getKyaAddCd()) || GrStr.isBlank(kokyakuLoginDto.getKyaAddress1()));
	}


}
