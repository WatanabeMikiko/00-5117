package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;
import java.util.List;

import javax.faces.internal.ValidatorChain;
import javax.faces.validator.Validator;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CreditSettleFeeDto;
import jp.co.groony.hm.dto.CreditSettlePostageDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.web.hmme.HmmePage;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TextareaSeparatorCharacterConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.validator.EmailValidator;
import org.seasar.teeda.extension.validator.TLengthValidator;
import org.seasar.teeda.extension.validator.TRegularExpressionValidator;
import org.seasar.teeda.extension.validator.TRequiredValidator;

/**
 * ECサイト － お客様情報の入力
 *
 *  @author ikemoto
 *
 */
public class Hmme00106Page extends HmmePage {

	/**
	 * 商品オプション
	 */
	public List<BuyGoodsOptionDto> noteItems;
	public String title;
	public String element;

	/**
	 * 一見様許可時ゲスト購入時の為の変数
	 */
	@RedirectScope
	public String kyaMailAddressXXX;
	@RedirectScope
	public String kyaPassXXX;
	@RedirectScope
	public String kyaNameSeiXXX;
	@RedirectScope
	public String kyaNameMeiXXX;
	@RedirectScope
	public String kyaNameXXX;
	@RedirectScope
	public String kyaFuriganaXXX;
	@RedirectScope
	public String kyaTel1XXX;
	@RedirectScope
	public String kyaMTel1XXX;
	@RedirectScope
	public String kyaPostNo1XXX;
	@RedirectScope
	public String kyaAddCd;
	public List<FormListDto> kyaAddCdItems;
	@RedirectScope
	public String kyaAddress1XXX;
	@RedirectScope
	public String kyaAddress2XXX;
	@RedirectScope
	public String kyaAddress3XXX;
	@RedirectScope
	public boolean option;

	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

	/**
	 * 商品リスト
	 */
	@PageScope
	public List<BuyGoodsDto> buyGoodsDtoItems;
	@PageScope
	public int buyGoodsDtoIndex;

	/**
	 * 商品名
	 */
	@PageScope
	public String gdsGoodsName;

	/**
	 * 顧客グループ金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer kgaGoodsPrice;

	/**
	 * 商品ID
	 */
	@PageScope
	public String gdsGoodsId;

	/**
	 * 数量
	 */
	@PageScope
	public Integer amount;

	/**
	 * 小計
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer subtotal;


	/**
	 * 顧客メールアドレス
	 */
	@PageScope
	public String kyaMailAddress;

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
	 * 社名
	 */
	@PageScope
	public String kyaName;

	/**
	 * 顧客フリガナ
	 */
	@PageScope
	public String kyaFurigana;

	/**
	 * 電話番号1
	 */
	@PageScope
	public String kyaTel1;

	/**
	 * 携帯電話番号
	 */
	@PageScope
	public String kyaMTel1;

	/**
	 * 都道府県
	 */
	@PageScope
	public String kyaAddName;

	/**
	 * 住所1
	 */
	@PageScope
	public String kyaAddress1;

	/**
	 * 住所2
	 */
	@PageScope
	public String kyaAddress2;

	/**
	 * 住所3
	 */
	@PageScope
	public String kyaAddress3;

	/**
	 * 郵便番号1
	 */
	@PageScope
	public String kyaPostNo1;

	/**
	 * 必須入力エラー有り
	 */
	@PageScope
	public boolean requiredErrFlg;

	/**
	 * 一部地域の説明文
	 */
	@TextareaSeparatorCharacterConverter
	public String cspExceptionText;

	/**
	 * 支払い方法備考
	 */
	@TextareaSeparatorCharacterConverter
	public String csfExceptionText;

	/**
	 * 備考
	 */
	@SubapplicationScope
	@Length(maximum=1000, target="doHmme00109")
	public String ecstNotes;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/**
	 * 配送会社リスト
	 */
	@PageScope
	public List<CreditSettlePostageDto> cspPostageCdItems;
	@PageScope
	public int cspPostageCdIndex;

	/**
	 * 決済方法リスト
	 */
	@PageScope
	public List<CreditSettleFeeDto> csfMethodCdItems;
	@PageScope
	public int csfMethodCdIndex;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmme00106Logic hmme00106Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
	 */
	public Class<? extends HmmePage> initialize() throws IOException {

    	//会社コード、オフィスコードをセッションから取得
    	getCompanyParamFromSession();

		officeName = hmme00106Logic.getOfficeName(eOfficeCd);

    	//タイトル
    	titleValue = "買い物カゴ＞お客様情報入力│" + officeName;

    	//画像の取得
    	hmme00106Logic.setEcProperty(this);

    	//商品情報、小計を設定
    	hmme00106Logic.initGoodsBasketDetail(eCompanyCd, eOfficeCd, getGoodsBasket());
    	buyGoodsDtoItems = hmme00106Logic.getBuyGoodsDtoList();
        subtotal = hmme00106Logic.getSubtotal();

    	//顧客メールアドレス
    	kyaMailAddress = ecKokyakuLoginDto.getKyaMailAddress();
    	//顧客　姓
    	kyaNameSei = ecKokyakuLoginDto.getKyaNameSei();
    	//顧客　名
    	kyaNameMei = ecKokyakuLoginDto.getKyaNameMei();
    	//社名
    	kyaName = ecKokyakuLoginDto.getKyaName();
    	//顧客フリガナ
    	kyaFurigana = ecKokyakuLoginDto.getKyaFurigana();
    	//電話番号1
    	kyaTel1 = ecKokyakuLoginDto.getKyaTel1();
    	//携帯電話番号
    	kyaMTel1 = ecKokyakuLoginDto.getKyaMTel1();
    	//都道府県
    	kyaAddName = hmme00106Logic.getAddName(ecKokyakuLoginDto.getKyaAddCd());
    	//住所1
    	kyaAddress1 = ecKokyakuLoginDto.getKyaAddress1();
    	//住所2
    	kyaAddress2 = ecKokyakuLoginDto.getKyaAddress2();
    	//住所3
    	kyaAddress3 = ecKokyakuLoginDto.getKyaAddress3();
    	//郵便番号1
    	kyaPostNo1 = ecKokyakuLoginDto.getKyaPostNo1();

    	//配送会社
        cspPostageCdItems = hmme00106Logic.getCreditSettlePostageDtoList(eCompanyCd);
        //決済方法
        csfMethodCdItems = hmme00106Logic.getCreditSettleFeeDtoList(eCompanyCd);

        //確認画面、顧客情報更新画面から戻った時以外は、配送会社、決済方法をクリア
        if (previousViewId.indexOf("hmme00109") == -1 && previousViewId.indexOf("hmme00108") == -1) {
        	selCspPostageCd = null;
        	selCsfMethodCd = null;
        	ecstNotes = null;
        }

        //必須入力項目が登録されていない場合
       	requiredErrFlg = false;

       	//メールアドレス
        if (GrStr.isBlank(kyaMailAddress)) {
        	requiredErrFlg = true;
        }

        //氏名
        //個人
		if (HmConst.KYA_KBN_KOJIN.equals(ecKokyakuLoginDto.getKyaKbn())) {
            if (GrStr.isBlank(kyaNameSei) || GrStr.isBlank(kyaNameMei)) {
            	requiredErrFlg = true;
            }
        //企業
		} else {
            if (GrStr.isBlank(kyaName)) {
            	requiredErrFlg = true;
            }
		}
        //フリガナ
        if (GrStr.isBlank(kyaFurigana)) {
        	requiredErrFlg = true;
        }
        //都道府県
        if (GrStr.isBlank(kyaAddName)) {
        	requiredErrFlg = true;
        }
        //郵便番号
        if (GrStr.isBlank(kyaPostNo1)) {
        	requiredErrFlg = true;
        }
        //住所１
        if (GrStr.isBlank(kyaAddress1)) {
        	requiredErrFlg = true;
        }

        //電話番号、携帯番号
        if (GrStr.isBlank(kyaTel1) && GrStr.isBlank(kyaMTel1)) {
        	requiredErrFlg = true;
        }

        //プレビュー時
        if (previewLayoutFlg) {
        	requiredErrFlg = false;
        	return null;
        }

        //一見様許可
        if(loginBtnDispOn) {
        	//ならば必須項目はこの時点では未入力のため次へボタン押下時に必須入力チェック実施するので押下可能とする。
        	requiredErrFlg = false;
        	//一見様は個人として処理をする為の設定
        	ecKokyakuLoginDto.setKyaKbn("1");
        }

		//都道府県リストを取得
		this.kyaAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);

		return null;
	}

	/**
	 * 描画前処理
	 * @return Class
	 */
	public Class<? extends HmmePage> prerender() {

    	//カテゴリリスト
    	goodsGroupDtoItems = hmme00106Logic.getGoodsGroupDtoList(this);

    	//ログインユーザ名
    	if (ecKokyakuLoginDto.getKyaName() != null) {
        	loginUserName = ecKokyakuLoginDto.getKyaName();
    	} else {
        	loginUserName = ecKokyakuLoginDto.getKyaMailAddress();
    	}

		//レイアウト情報設定
		this.setInfoForLayout();

		//都道府県リストを取得
		this.kyaAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);

		return null;
	}

	/**
	 * 郵便番号から住所を設定
	 */
	public void doSetAddressByZipCode() {

		String[] address = GrStr.getaddressByZipCode(this.kyaPostNo1XXX);
		if (address != null) {
    		//都道府県
			this.kyaAddCd = this.hmme00106Logic.hmCommonLogic.getAreaCode(address[0]);
    		//市・区
    		this.kyaAddress1XXX = address[1] + address[2];
		} else {
			this.kyaAddCd = null;
    		this.kyaAddress1XXX = null;
    		if (!GrStr.isBlank(this.kyaPostNo1XXX)) {
    			throw new SRuntimeException("Eapp0047");
    		}
		}
	}

	/**
	 * お客情報編集ボタン処理
	 * @return
	 */
	public Class<?> doHmme00108() {

		return Hmme00108Page.class;
	}
	/**
	 * 登録ボタン処理
	 * @return
	 */
	public Class<?> doUpdate() {
		return null;
	}
	/**
	 * 次へ進むボタン処理
	 * @return
	 */
	public Class<?> doHmme00109() {

		//カゴを空にして戻るボタンで戻って再び注文
   		List<BuyGoodsDto> buyGoodsDtoList = getGoodsBasket();
		if (buyGoodsDtoList == null || buyGoodsDtoList.size() == 0) {
    		return Hmme00105Page.class;
		}

		//バリデータで必須入力、文字列長、禁則など実施し正常の場合にはメールアドレス重複チェックを行う。
		if(loginBtnDispOn) {
			checkExceptOfValidation(this);
		}

		//配送会社が選択されていない
		if (selCspPostageCd == null) {
			throw new SRuntimeException("Eapp6016");
		}

		//決済方法が選択されていない
		if (selCsfMethodCd == null) {
			throw new SRuntimeException("Eapp6017");
		}

		// LM登録済み会員の購入時チェック
		// 2024-07現在はベリトランスだけの対応だが、カードブランドの要請による変更であるため今後他の決済代行会社にも適用を求められる可能性はある
		if (!loginBtnDispOn) {
			// ベリトランス利用時は、メールアドレス／電話番号／携帯電話番号のいずれか最低1つが設定されている必要がある
			if (HmConst.SETTLEMENT_CREDIT_VERITRANS.equals(selCsfMethodCd)){
				checkSetEmailOrPhoneVeritrans();
			}
		}

		return Hmme00109Page.class;
	}
	/**
	 * @param Hmme00106Page page
	 */
	private void checkExceptOfValidation(Hmme00106Page page) {
		hmme00106Logic.checkExceptOfValidation(page);
	}
	/**
	 * LM登録済み会員がベリトランス決済を用いて購入時にメールアドレス／電話番号／携帯電話番号のいずれかが設定されているかチェックする
	 * メールアドレスが設定ありかつ形式が不正の場合はSRuntimeException(Eapp6051)をスローする
	 * いずれも未設定の場合SRuntimeException(Eapp6052)をスローする
	 * @param page Hmme00106Pageインスタンス
	 */
	private void checkSetEmailOrPhoneVeritrans() {
		boolean isMailAddr = GrStr.isBlank(this.kyaMailAddress);
		boolean isPhoneNumber = GrStr.isBlank(this.kyaTel1);
		boolean isMobilePhoneNumber = GrStr.isBlank(this.kyaMTel1);
		if (isMailAddr && isPhoneNumber && isMobilePhoneNumber) {
			throw new SRuntimeException("Eapp6052");
		}
		if (!isMailAddr) {
			// ベリトランス決済時はメールアドレスのフォーマットが適正かどうかチェックする
			boolean isCollectMailAddr = hmme00106Logic.isCorrectMailAddressFormat(this.kyaMailAddress);
			if (!isCollectMailAddr) {
    			String[] olist = new String[1];
    			olist[0] = this.kyaMailAddress;
				throw new SRuntimeException("Eapp6051", olist);
			}
		}
	}
	/**
	 * 商品サムネイル画像
	 * @return
	 */
	public String getthumbnailImageSrc() throws IOException {

		if (buyGoodsDtoItems != null) {
			return getGoodsThumbnailImageSrc(this, buyGoodsDtoItems.get(buyGoodsDtoIndex).getThumbnailImageUrl());
		}

		return null;
	}

	/**
	 * 単価×数量
	 * @return
	 */
	@NumberConverter(pattern="#,###")
	public Integer getAmountPrice() {

		if (buyGoodsDtoItems != null) {

			return buyGoodsDtoItems.get(buyGoodsDtoIndex).getAmount() * buyGoodsDtoItems.get(buyGoodsDtoIndex).getKgaGoodsPrice();
		} else {
			return null;
		}
	}

	/**
	 * 配送会社名
	 * @return
	 */
	public String getcspPostageLabel() {

		return cspPostageCdItems.get(cspPostageCdIndex).getCspDeliveryCompanyName();
	}

	/**
	 * 一部地域の説明文
	 * @return
	 */
	@TextareaSeparatorCharacterConverter
	public String getcspExceptionText() {

		if (cspPostageCdItems.get(cspPostageCdIndex).isCspExceptionFlg()) {

			return cspPostageCdItems.get(cspPostageCdIndex).getCspExceptionText();
		} else {
			return "";
		}
	}

	/**
	 * 配送会社のOnClick
	 * @return
	 */
	public String getcspPostageOnclick() {

		return "cspPostageClick(" + cspPostageCdItems.get(cspPostageCdIndex).getCspPostageCd() + ");";
	}

	/**
	 * 配送会社の選択
	 * @return
	 */
	public boolean getcspPostageChecked() {

		if (selCspPostageCd != null) {

			if (selCspPostageCd.equals(cspPostageCdItems.get(cspPostageCdIndex).getCspPostageCd())) {
				return true;
			} else {
				return false;
			}
		} else {
			return false;
		}
	}

	/**
	 * 決済方法名
	 * @return
	 */
	public String getcsfMethodLabel() {

		return csfMethodCdItems.get(csfMethodCdIndex).getCsfMethodName();
	}

	/**
	 * 決済方法備考
	 * @return
	 */
	@TextareaSeparatorCharacterConverter
	public String getcsfExceptionText() {

		if (csfMethodCdItems.get(csfMethodCdIndex).isCsfExceptionFlg()) {

			return csfMethodCdItems.get(csfMethodCdIndex).getCsfExceptionText();
		} else {
			return "";
		}
	}

	/**
	 * 決済方法のOnClick
	 * @return
	 */
	public String getcsfMethodOnclick() {

		return "csfMethodClick(" + csfMethodCdItems.get(csfMethodCdIndex).getCsfMethodCd() + ");";
	}

	/**
	 * 決済方法の選択
	 * @return
	 */
	public boolean getcsfMethodChecked() {

		if (selCsfMethodCd != null) {

			if (selCsfMethodCd.toString().equals(csfMethodCdItems.get(csfMethodCdIndex).getCsfMethodCd())) {
				return true;
			} else {
				return false;
			}
		} else {
			return false;
		}
	}

	/**
	 * ユーザが個人か否か
	 * @return
	 */
	public boolean isPersonal() {

		if (HmConst.KYA_KBN_KOJIN.equals(ecKokyakuLoginDto.getKyaKbn())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 郵便番号の有無
	 * @return
	 */
	public boolean isNullPostNo() {
		return GrStr.isBlank(kyaPostNo1);
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		super.getLayout();

		if (this.isLayoutTemplate1()) {

			return null;

		} else if (this.isLayoutTemplate2()) {

			return HMME_LAYOUT_2_HTML;

		} else if (this.isLayoutTemplate3()) {

			return HMME_LAYOUT_3_HTML;

		} else {

			return null;
		}
	}
	/**
	 * 顧客メールアドレスのバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaMailAddressXXXValidator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getRequiredEMailValidator("doHmme00109", 100, HmConst.EMAIL_VALIDATOR_PATTERN_CHECK);
    }

	/**
	 * 氏名（姓）のバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaNameSeiXXXValidator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getRequiredStringValidator("doHmme00109", 49, HmConst.PATTERN_ZENKAKU_ALL_SPACE, "Eapp6029");
    }

	/**
	 * 氏名（名）のバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaNameMeiXXXValidator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getRequiredStringValidator("doHmme00109", 49, HmConst.PATTERN_ZENKAKU_ALL_SPACE, "Eapp6030");
    }

	/**
	 * 氏名（フリガナ）のバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaFuriganaXXXValidator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getRequiredStringValidator("doHmme00109", 100, HmConst.PATTERN_ZENKAKU_KATAKANA, "Eapp6031");
    }

	/**
	 * 電話番号1のバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaTel1XXXValidator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getStringValidator("doHmme00109", 30, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, "Eapp6032");
    }

	/**
	 * 携帯電話番号のバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaMTel1XXXValidator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getStringValidator("doHmme00109", 30, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, "Eapp6033");
    }

	/**
	 * 住所1のバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaAddress1XXXValidator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getRequiredStringValidator("doHmme00109", 50, HmConst.PATTERN_ZENKAKU_ALL_SPACE, "Eapp6034");
    }

	/**
	 * 住所2のバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaAddress2XXXValidator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getStringValidator("doHmme00109", 50, HmConst.PATTERN_ZENKAKU_ALL_SPACE, "Eapp6035");
    }

	/**
	 * 住所3のバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaAddress3XXXValidator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getStringValidator("doHmme00109", 50, HmConst.PATTERN_ZENKAKU_ALL_SPACE, "Eapp6036");
    }


	/**
	 * 郵便番号1のバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaPostNo1XXXValidator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getRequiredStringValidator("doHmme00109", 30, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, "Eapp6037");
    }

	/**
	 * メールアドレスのバリデータ生成
	 *
	 * @param target
	 * @param maximum
	 * @param pattern
	 * @param messageId
	 * @return
	 */
	private Validator getRequiredEMailValidator(String target, int maximum, String pattern) {

    	ValidatorChain chain = new ValidatorChain();

    	TRequiredValidator tRequiredValidator = new TRequiredValidator();
    	tRequiredValidator.setTarget(target);
        chain.add(tRequiredValidator);

    	TLengthValidator tLengthValidator = new TLengthValidator();
    	tLengthValidator.setTarget(target);
    	tLengthValidator.setMaximum(maximum);
        chain.add(tLengthValidator);

    	EmailValidator emailValidator = new EmailValidator();
    	emailValidator.setTarget(target);
    	emailValidator.setPattern(pattern);
        chain.add(emailValidator);

        return chain;

	}

	/**
	 * 必須文字列項目のバリデータ生成
	 *
	 * @param target
	 * @param maximum
	 * @param pattern
	 * @param messageId
	 * @return
	 */
	private Validator getRequiredStringValidator(String target, int maximum, String pattern, String messageId) {

    	ValidatorChain chain = new ValidatorChain();

    	TRequiredValidator tRequiredValidator = new TRequiredValidator();
    	tRequiredValidator.setTarget(target);
        chain.add(tRequiredValidator);

    	TLengthValidator tLengthValidator = new TLengthValidator();
    	tLengthValidator.setTarget(target);
    	tLengthValidator.setMaximum(maximum);
        chain.add(tLengthValidator);

    	TRegularExpressionValidator tRegularExpressionValidator = new TRegularExpressionValidator();
    	tRegularExpressionValidator.setTarget(target);
		tRegularExpressionValidator.setMessageId(messageId);
    	tRegularExpressionValidator.setPattern(pattern);
        chain.add(tRegularExpressionValidator);

        return chain;

	}

	/**
	 * 文字列項目のバリデータ生成
	 *
	 * @param target
	 * @param maximum
	 * @param pattern
	 * @param messageId
	 * @return
	 */
	private Validator getStringValidator(String target, int maximum, String pattern, String messageId) {

    	ValidatorChain chain = new ValidatorChain();

    	TLengthValidator tLengthValidator = new TLengthValidator();
    	tLengthValidator.setTarget(target);
    	tLengthValidator.setMaximum(maximum);
        chain.add(tLengthValidator);

    	TRegularExpressionValidator tRegularExpressionValidator = new TRegularExpressionValidator();
    	tRegularExpressionValidator.setTarget(target);
    	if (messageId != null) {
    		tRegularExpressionValidator.setMessageId(messageId);
    	}
    	tRegularExpressionValidator.setPattern(pattern);
        chain.add(tRegularExpressionValidator);

        return chain;

	}
	/**
	 * html側で一行表示する際の内側ループでオプションタイトル＆内容のリストを返す
	 * @return noteItems
	 */
	public List<BuyGoodsOptionDto> getNoteItems() {
		return buyGoodsDtoItems.get(buyGoodsDtoIndex).getNoteList();
	}
}

