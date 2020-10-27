package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * クレジットカードリーダー種類DTO
 * @author t.kitagawa
 */
@Bean(table="credit_card_reader_type")
public class CreditCardReaderTypeDto implements Serializable {
	/** serialVersionUID */
	private static final long serialVersionUID = 3711385449596374786L;

	/** 会社コード */
	private Integer companyCd;
	/** 店舗コード */
	private Integer officeCd;
	/** 店舗名 */
	private String ofName;
	/** クレジットカードリーダー種類コード */
	private Integer creditCardReaderTypeCd;
	/** 登録ユーザ */
	private String regUser;
	/** 登録日付 */
	private Timestamp regDate;
	/** 更新ユーザ */
	private String updUser;
	/** 更新日付 */
	private Timestamp updDate;

	/**
	 * 会社コードを取得する
	 * @return 会社コード
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * 会社コードを設定する
	 * @param companyCd 会社コード
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * 店舗コードを取得する
	 * @return 店舗コード
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * 店舗コードを設定する
	 * @param officeCd 店舗コード
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * 店舗名を取得する
	 * @return 店舗名
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * 店舗名を設定する
	 * @param ofName 店舗名
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * クレジットカードリーダー種類コードを取得する
	 * @return クレジットカードリーダー種類コード
	 */
	@Column("credit_card_reader_type_cd")
	public Integer getCreditCardReaderTypeCd() {
		return creditCardReaderTypeCd;
	}

	/**
	 * クレジットカードリーダー種類コードを設定する
	 * @param creditCardRederTypeCd クレジットカードリーダー種類コード
	 */
	public void setCreditCardReaderTypeCd(Integer creditCardReaderTypeCd) {
		this.creditCardReaderTypeCd = creditCardReaderTypeCd;
	}

	/**
	 * 登録ユーザを取得する
	 * @return 登録ユーザ
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * 登録ユーザを設定する
	 * @param regUser 登録ユーザ
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * 登録日時を取得する
	 * @return 登録日時
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * 登録日時を設定する
	 * @param regDate 登録日時
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * 更新ユーザを取得する
	 * @return 更新ユーザ
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * 更新ユーザを設定する
	 * @param updUser 更新ユーザ
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * 更新日時を取得する
	 * @return 更新日時
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * 更新日時を設定する
	 * @param updDate 更新日時
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}
}
