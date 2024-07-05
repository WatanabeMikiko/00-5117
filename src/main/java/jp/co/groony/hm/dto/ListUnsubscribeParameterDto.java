package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import jp.co.groony.util.GrStr;

/**
 * List-Unsubscribeメールヘッダー用データクラス
 * @author m.sano
 *
 */
public class ListUnsubscribeParameterDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -4379939868376334657L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;

	/**
	 * メール種別（英小文字2文字、HmConst.LIST_UNSUBSCRIBE_MAILTYPE_XX を用いて指定する。）
	 */
	private String mailType;

	/**
	 * メールアドレス
	 */
	private String kyaMailAddress;

	/**
	 * 購読者特定用パラメータ文字列にマッチする正規表現パターン
	 */
	private static final String regexPatternSubscriberInfo = "(\\d+)-(\\d+)-([a-z]{2})-(.*)";

	/**
	 * 引数で指定した会社コード、顧客コード、顧客メールアドレスが格納済みのListUnsubscribeParameterDtoインスタンスを作成する
	 * @param companyCd 会社コード
	 * @param kokyakuCd 顧客コード
	 * @param mailType メール種別
	 * @param kyaMailAddress 顧客メールアドレス
	 * @return ListUnsubscribeParameterDtoインスタンス
	 */
	public static ListUnsubscribeParameterDto createLupDtoWithParameters(final Integer companyCd, final Integer kokyakuCd, final String mailType, final String kyaMailAddress) {
		ListUnsubscribeParameterDto lupDto = new ListUnsubscribeParameterDto();
		lupDto.setCompanyCd(companyCd);
		lupDto.setKokyakuCd(kokyakuCd);
		lupDto.setMailType(mailType);
		lupDto.setKyaMailAddress(kyaMailAddress);
		return lupDto;
	}

	/**
	 * 引数で指定した平文の購読者特定用パラメータが格納済みのListUnsubscribeParameterDtoインスタンスを作成する
	 * 引数がregexSubscriberInfoPatternにマッチしない場合nullを返す
	 * 会社コード／顧客コードが32ビット整数の範囲外の場合nullを返す
	 * @param subscriberInfo "会社コード-顧客コード-メール種別-顧客メールアドレス"
	 * @return ListUnsubscribeParameterDtoインスタンス
	 */
	public static ListUnsubscribeParameterDto createLupDtoWithSubscriberInfoString(final String subscriberInfo) {
		Pattern compiledPattern = Pattern.compile(regexPatternSubscriberInfo);
		Matcher matcher = compiledPattern.matcher(subscriberInfo);
		if (matcher.matches() && matcher.groupCount() >= 4) {
			ListUnsubscribeParameterDto lupDto = new ListUnsubscribeParameterDto();
			try {
				lupDto.setCompanyCd(Integer.valueOf(matcher.group(1)));
			} catch(NumberFormatException e) {
				return null;
			}
			try {
				lupDto.setKokyakuCd(Integer.valueOf(matcher.group(2)));
			} catch(NumberFormatException e) {
				return null;
			}
			lupDto.setMailType(matcher.group(3));
			lupDto.setKyaMailAddress(matcher.group(4));
			return lupDto;
		}
		return null;
	}

	/**
	 * @return companyCd
	 */
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return kokyakuCd
	 */
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd セットする kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 * @return kyaMailAddress
	 */
	public String getKyaMailAddress() {
		return kyaMailAddress;
	}

	/**
	 * @param kyaMailAddress セットする kyaMailAddress
	 */
	public void setKyaMailAddress(String kyaMailAddress) {
		this.kyaMailAddress = kyaMailAddress;
	}

	/**
	 * List-Unsubscribeヘッダに設定する購読者特定用パラメータを作成して返す（"会社コード-顧客コード-メール種別-メールアドレス"）
	 * 戻り値作成時、値が未設定のメンバ変数は無視される（最悪の場合 文字列"---"が返る）
	 * @return 購読者特定用パラメータ文字列
	 */
	public String getSubscriberIdentificationParamaterString() {
		StringBuilder ret = new StringBuilder(128);
		ret.append(GrStr.n2b(this.companyCd));
		ret.append("-");
		ret.append(GrStr.n2b(this.kokyakuCd));
		ret.append("-");
		ret.append(GrStr.n2b(this.mailType));
		ret.append("-");
		ret.append(GrStr.n2b(this.kyaMailAddress));
		return ret.toString();
	}

	/**
	 * @return mailType
	 */
	public String getMailType() {
		return mailType;
	}

	/**
	 * @param mailType セットする mailType
	 */
	public void setMailType(String mailType) {
		this.mailType = mailType;
	}
}
