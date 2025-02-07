package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.ValidatorChain;
import javax.faces.validator.Validator;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.validator.TLengthValidator;
import org.seasar.teeda.extension.validator.TRequiredValidator;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmPreView;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.ReservationAccompanyLmDto;
import jp.co.groony.hm.web.hmml.HmmlPage;

/**
 * PC用会員ページ － 同行者登録
 * @author shirokawa
 */
public class Hmml01016Page extends Hmml010Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 同行者人数
	 */
	@PageScope
	public int accompanyCount;

	/**
	 * 同行者 1人目 名前 姓
	 */
	@PageScope
	@Required(target="doNext", messageId="Wapp5008")
	@Length(maximum=50, target="doNext")
	public String accompany1NameSei;
	/**
	 * 同行者 1人目 名前 名
	 */
	@PageScope
	@Length(maximum=50, target="doNext", maximumMessageId="Wapp5011")
	public String accompany1NameMei;
	/**
	 * 同行者 1人目 フリガナ
	 */
	@PageScope
	@Length(maximum=100, target="doNext", maximumMessageId="Wapp5011")
	@RegularExpression( messageId="Wapp5010",pattern = HmConst.PATTERN_ZENKAKU_KATAKANA, target="doNext")
	public String accompany1Furigana;
	/**
	 * 同行者 1人目 性別
	 */
	@PageScope
	public String accompany1kyaSex;
	/**
	 * 同行者 1人目 性別リスト
	 */
	@PageScope
	public List<FormListDto> accompany1kyaSexItems;

	/**
	 * 同行者 2人目 名前 姓
	 */
	@PageScope
	public String accompany2NameSei;
	/**
	 * 同行者 2人目 名前 名
	 */
	@PageScope
	@Length(maximum=50, target="doNext", maximumMessageId="Wapp5011")
	public String accompany2NameMei;
	/**
	 * 同行者 2人目 フリガナ
	 */
	@PageScope
	@Length(maximum=100, target="doNext", maximumMessageId="Wapp5011")
	@RegularExpression( messageId="Wapp5010",pattern = HmConst.PATTERN_ZENKAKU_KATAKANA, target="doNext")
	public String accompany2Furigana;
	/**
	 * 同行者 2人目 性別
	 */
	@PageScope
	public String accompany2kyaSex;
	/**
	 * 同行者 2人目 性別リスト
	 */
	@PageScope
	public List<FormListDto> accompany2kyaSexItems;

	/**
	 * 同行者 3人目 名前 姓
	 */
	@PageScope
	public String accompany3NameSei;
	/**
	 * 同行者 3人目 名前 名
	 */
	@PageScope
	@Length(maximum=50, target="doNext", maximumMessageId="Wapp5011")
	public String accompany3NameMei;
	/**
	 * 同行者 3人目 フリガナ
	 */
	@PageScope
	@Length(maximum=100, target="doNext", maximumMessageId="Wapp5011")
	@RegularExpression( messageId="Wapp5010",pattern = HmConst.PATTERN_ZENKAKU_KATAKANA, target="doNext")
	public String accompany3Furigana;
	/**
	 * 同行者 3人目 性別
	 */
	@PageScope
	public String accompany3kyaSex;
	/**
	 * 同行者 3人目 性別リスト
	 */
	@PageScope
	public List<FormListDto> accompany3kyaSexItems;

	/**
	 * 同行者 4人目 名前 姓
	 */
	@PageScope
	public String accompany4NameSei;
	/**
	 * 同行者 4人目 名前 名
	 */
	@PageScope
	@Length(maximum=50, target="doNext", maximumMessageId="Wapp5011")
	public String accompany4NameMei;
	/**
	 * 同行者 4人目 フリガナ
	 */
	@PageScope
	@Length(maximum=100, target="doNext", maximumMessageId="Wapp5011")
	@RegularExpression( messageId="Wapp5010",pattern = HmConst.PATTERN_ZENKAKU_KATAKANA, target="doNext")
	public String accompany4Furigana;
	/**
	 * 同行者 4人目 性別
	 */
	@PageScope
	public String accompany4kyaSex;
	/**
	 * 同行者 4人目 性別リスト
	 */
	@PageScope
	public List<FormListDto> accompany4kyaSexItems;

	/**
	 * 同行者 5人目 名前 姓
	 */
	@PageScope
	public String accompany5NameSei;
	/**
	 * 同行者 5人目 名前 名
	 */
	@PageScope
	@Length(maximum=50, target="doNext", maximumMessageId="Wapp5011")
	public String accompany5NameMei;
	/**
	 * 同行者 5人目 フリガナ
	 */
	@PageScope
	@Length(maximum=100, target="doNext", maximumMessageId="Wapp5011")
	@RegularExpression( messageId="Wapp5010",pattern = HmConst.PATTERN_ZENKAKU_KATAKANA, target="doNext")
	public String accompany5Furigana;
	/**
	 * 同行者 5人目 性別
	 */
	@PageScope
	public String accompany5kyaSex;
	/**
	 * 同行者 5人目 性別リスト
	 */
	@PageScope
	public List<FormListDto> accompany5kyaSexItems;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * initialize
	 * @return
	 */
	public Class<? extends HmmlPage> initialize() {

		this.accompanyFlag = true;

		if(this.reservationAccompanyLmItems != null) {
			this.accompanyCount = this.reservationAccompanyLmItems.size();

			if(this.accompanyCount >= 1) {
				ReservationAccompanyLmDto reservationAccompanyLmDto = this.reservationAccompanyLmItems.get(0);
				this.accompany1NameSei = reservationAccompanyLmDto.getRalNameSei();
				this.accompany1NameMei = reservationAccompanyLmDto.getRalNameMei();
				this.accompany1Furigana = reservationAccompanyLmDto.getRalFurigana();
				this.accompany1kyaSex = reservationAccompanyLmDto.getRalSex();
			}

			if(this.accompanyCount >= 2) {
				ReservationAccompanyLmDto reservationAccompanyLmDto = this.reservationAccompanyLmItems.get(1);
				this.accompany2NameSei = reservationAccompanyLmDto.getRalNameSei();
				this.accompany2NameMei = reservationAccompanyLmDto.getRalNameMei();
				this.accompany2Furigana = reservationAccompanyLmDto.getRalFurigana();
				this.accompany2kyaSex = reservationAccompanyLmDto.getRalSex();
			}

			if(this.accompanyCount >= 3) {
				ReservationAccompanyLmDto reservationAccompanyLmDto = this.reservationAccompanyLmItems.get(2);
				this.accompany3NameSei = reservationAccompanyLmDto.getRalNameSei();
				this.accompany3NameMei = reservationAccompanyLmDto.getRalNameMei();
				this.accompany3Furigana = reservationAccompanyLmDto.getRalFurigana();
				this.accompany3kyaSex = reservationAccompanyLmDto.getRalSex();
			}

			if(this.accompanyCount >= 4) {
				ReservationAccompanyLmDto reservationAccompanyLmDto = this.reservationAccompanyLmItems.get(3);
				this.accompany4NameSei = reservationAccompanyLmDto.getRalNameSei();
				this.accompany4NameMei = reservationAccompanyLmDto.getRalNameMei();
				this.accompany4Furigana = reservationAccompanyLmDto.getRalFurigana();
				this.accompany4kyaSex = reservationAccompanyLmDto.getRalSex();
			}

			if(this.accompanyCount >= 5) {
				ReservationAccompanyLmDto reservationAccompanyLmDto = this.reservationAccompanyLmItems.get(4);
				this.accompany5NameSei = reservationAccompanyLmDto.getRalNameSei();
				this.accompany5NameMei = reservationAccompanyLmDto.getRalNameMei();
				this.accompany5Furigana = reservationAccompanyLmDto.getRalFurigana();
				this.accompany5kyaSex = reservationAccompanyLmDto.getRalSex();
			}

		}else {
			this.accompanyCount = 1;
		}

		return null;
	}

	/**
	 * prerender
	 * @return
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {

		// 性別リストの設定
		this.accompany1kyaSexItems = this.accompany2kyaSexItems = this.accompany3kyaSexItems = this.accompany4kyaSexItems = this.accompany5kyaSexItems =
				this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);

		return null;
	}

	/**
	 * 戻る
	 * @return Class
	 */
	public Class<? extends HmmlPage> doBack() {

		if(HmPreView.ON == preViewStatus || HmPreView.CALENDER == preViewStatus || HmPreView.CONFIRMATION == preViewStatus){
			return null;
		}

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		return Hmml01015Page.class;
	}

	/**
	 * 次へ
	 * @return Class
	 */
	public Class<? extends HmmlPage> doNext() {

		if(HmPreView.ON == preViewStatus || HmPreView.CALENDER == preViewStatus || HmPreView.CONFIRMATION == preViewStatus){
			return null;
		}

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		this.reservationAccompanyLmItems = new ArrayList<ReservationAccompanyLmDto>();

		ReservationAccompanyLmDto reservationAccompanyLmDto = new ReservationAccompanyLmDto();
		reservationAccompanyLmDto.setRalNameSei(this.accompany1NameSei);
		reservationAccompanyLmDto.setRalNameMei(this.accompany1NameMei);
		reservationAccompanyLmDto.setRalFurigana(this.accompany1Furigana);
		reservationAccompanyLmDto.setRalSex(this.accompany1kyaSex);
		this.reservationAccompanyLmItems.add(reservationAccompanyLmDto);

		if(this.accompanyCount >= 2) {
			reservationAccompanyLmDto = new ReservationAccompanyLmDto();
			reservationAccompanyLmDto.setRalNameSei(this.accompany2NameSei);
			reservationAccompanyLmDto.setRalNameMei(this.accompany2NameMei);
			reservationAccompanyLmDto.setRalFurigana(this.accompany2Furigana);
			reservationAccompanyLmDto.setRalSex(this.accompany2kyaSex);
			this.reservationAccompanyLmItems.add(reservationAccompanyLmDto);
		}

		if(this.accompanyCount >= 3) {
			reservationAccompanyLmDto = new ReservationAccompanyLmDto();
			reservationAccompanyLmDto.setRalNameSei(this.accompany3NameSei);
			reservationAccompanyLmDto.setRalNameMei(this.accompany3NameMei);
			reservationAccompanyLmDto.setRalFurigana(this.accompany3Furigana);
			reservationAccompanyLmDto.setRalSex(this.accompany3kyaSex);
			this.reservationAccompanyLmItems.add(reservationAccompanyLmDto);
		}

		if(this.accompanyCount >= 4) {
			reservationAccompanyLmDto = new ReservationAccompanyLmDto();
			reservationAccompanyLmDto.setRalNameSei(this.accompany4NameSei);
			reservationAccompanyLmDto.setRalNameMei(this.accompany4NameMei);
			reservationAccompanyLmDto.setRalFurigana(this.accompany4Furigana);
			reservationAccompanyLmDto.setRalSex(this.accompany4kyaSex);
			this.reservationAccompanyLmItems.add(reservationAccompanyLmDto);
		}

		if(this.accompanyCount >= 5) {
			reservationAccompanyLmDto = new ReservationAccompanyLmDto();
			reservationAccompanyLmDto.setRalNameSei(this.accompany5NameSei);
			reservationAccompanyLmDto.setRalNameMei(this.accompany5NameMei);
			reservationAccompanyLmDto.setRalFurigana(this.accompany5Furigana);
			reservationAccompanyLmDto.setRalSex(this.accompany5kyaSex);
			this.reservationAccompanyLmItems.add(reservationAccompanyLmDto);
		}

		return Hmml01001Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}


/*----------------------------------------------*/
/* ダイナミックバリデータ						*/
/*----------------------------------------------*/

	/**
	 * 同行者 2人目 名前 姓バリデータ
	 */
	public Validator getAccompany2NameSeiValidator(){

		ValidatorChain validatorChain = new ValidatorChain();

		TLengthValidator length = new TLengthValidator();
		length.setMaximum(50);
		length.setTarget("doNext");
		length.setMaximumMessageId("Wapp5011");
		validatorChain.add(length);

		if(this.accompanyCount >= 2) {
			TRequiredValidator required = new TRequiredValidator();
			required.setTarget("doNext");
			required.setMessageId("Wapp5008");
			validatorChain.add(required);
		}

		return validatorChain;
	}

	/**
	 * 同行者 3人目 名前 姓バリデータ
	 */
	public Validator getAccompany3NameSeiValidator(){

		ValidatorChain validatorChain = new ValidatorChain();

		TLengthValidator length = new TLengthValidator();
		length.setMaximum(50);
		length.setTarget("doNext");
		length.setMaximumMessageId("Wapp5011");
		validatorChain.add(length);

		if(this.accompanyCount >= 3) {
			TRequiredValidator required = new TRequiredValidator();
			required.setTarget("doNext");
			required.setMessageId("Wapp5008");
			validatorChain.add(required);
		}

		return validatorChain;
	}

	/**
	 * 同行者 4人目 名前 姓バリデータ
	 */
	public Validator getAccompany4NameSeiValidator(){

		ValidatorChain validatorChain = new ValidatorChain();

		TLengthValidator length = new TLengthValidator();
		length.setMaximum(50);
		length.setTarget("doNext");
		length.setMaximumMessageId("Wapp5011");
		validatorChain.add(length);

		if(this.accompanyCount >= 4) {
			TRequiredValidator required = new TRequiredValidator();
			required.setTarget("doNext");
			required.setMessageId("Wapp5008");
			validatorChain.add(required);
		}

		return validatorChain;
	}

	/**
	 * 同行者 5人目 名前 姓バリデータ
	 */
	public Validator getAccompany5NameSeiValidator(){

		ValidatorChain validatorChain = new ValidatorChain();

		TLengthValidator length = new TLengthValidator();
		length.setMaximum(50);
		length.setTarget("doNext");
		length.setMaximumMessageId("Wapp5011");
		validatorChain.add(length);

		if(this.accompanyCount >= 5) {
			TRequiredValidator required = new TRequiredValidator();
			required.setTarget("doNext");
			required.setMessageId("Wapp5008");
			validatorChain.add(required);
		}

		return validatorChain;
	}

}
