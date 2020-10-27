/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 釣銭TBL DTO
 * @author matsuda
 */
@Bean(table="change")
public class ChangeDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -4211380747703568698L;

	/**
	 * 会社コード
	 */
	private int companyCd;

	/**
	 * 端末ID
	 */
	private String ptTermId;

	/**
	 * 営業開始日時（営業開始で登録、更新した時間）
	 */
	private Timestamp chaStartDate;

	/**
	 * レジ締め日時（レジ締めで登録更新した時間）
	 */
	private Timestamp chaEndDate;

	/**
	 * 釣銭準備金（現金）
	 */
	private int chaPreparationMoneyCash;

	/**
	 * 出金（現金）
	 */
	private int chaOutMoneyCash;

	/**
	 * ドロア在高（クレジット）
	 */
	private int chaPreparationMoneyCredit;

	/**
	 * ドロア在高（金券）
	 */
	private int chaPreparationMoneyTicket;

	/**
	 * 登録ユーザ
	 */
	private String regUser;

	/**
	 * 登録日付
	 */
	private Timestamp regDate;

	/**
	 * 更新ユーザ
	 */
	private String updUser;

	/**
	 * 更新日付
	 */
	private Timestamp timestamp;

	/**
	 * 店舗コード
	 */
	private int officeCd;

	/**
	 * レジ開始時金額（現金）
	 */
	private Integer chaStartMoneyCash;

	/**
	 * 金種枚数入力 10,000円 枚数
	 */
	private Integer chaCash10000Cnt;
	/**
	 * 金種枚数入力 5,000円 枚数
	 */
	private Integer chaCash5000Cnt;
	/**
	 * 金種枚数入力 2,000円 枚数
	 */
	private Integer chaCash2000Cnt;
	/**
	 * 金種枚数入力 1,000円 枚数
	 */
	private Integer chaCash1000Cnt;
	/**
	 * 金種枚数入力 500円 枚数
	 */
	private Integer chaCash500Cnt;
	/**
	 * 金種枚数入力 100円 枚数
	 */
	private Integer chaCash100Cnt;
	/**
	 * 金種枚数入力 50円 枚数
	 */
	private Integer chaCash50Cnt;
	/**
	 * 金種枚数入力 10円 枚数
	 */
	private Integer chaCash10Cnt;
	/**
	 * 金種枚数入力 5円 枚数
	 */
	private Integer chaCash5Cnt;
	/**
	 * 金種枚数入力 1円 枚数
	 */
	private Integer chaCash1Cnt;
	/**
	 * 金種枚数入力 合計金額
	 */
	private Integer chaCashTotal;
	/**
	 * レジ締め後現金出金
	 */
	private Integer chaOutMoneyCashClosed;
	/**
	 * WEB管理ページからの売掛入金取消を反映するフラグ(ture:有効、false:無効)
	 */
	private boolean cancelReceivableApplyFlag;

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public int getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(int companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return ptTermId
	 */
	@Column("pt_term_id")
	public String getPtTermId() {
		return ptTermId;
	}

	/**
	 * @param ptTermId 設定する ptTermId
	 */
	public void setPtTermId(String ptTermId) {
		this.ptTermId = ptTermId;
	}

	/**
	 * @return chaStartDate
	 */
	@Column("cha_start_date")
	public Timestamp getChaStartDate() {
		return chaStartDate;
	}

	/**
	 * @param chaStartDate 設定する chaStartDate
	 */
	public void setChaStartDate(Timestamp chaStartDate) {
		this.chaStartDate = chaStartDate;
	}

	/**
	 * @return chaEndDate
	 */
	@Column("cha_end_date")
	public Timestamp getChaEndDate() {
		return chaEndDate;
	}

	/**
	 * @param chaEndDate 設定する chaEndDate
	 */
	public void setChaEndDate(Timestamp chaEndDate) {
		this.chaEndDate = chaEndDate;
	}

	/**
	 * @return chaPreparationMoneyCash
	 */
	@Column("cha_preparation_money_cash")
	public int getChaPreparationMoneyCash() {
		return chaPreparationMoneyCash;
	}

	/**
	 * @param chaPreparationMoneyCash 設定する chaPreparationMoneyCash
	 */
	public void setChaPreparationMoneyCash(int chaPreparationMoneyCash) {
		this.chaPreparationMoneyCash = chaPreparationMoneyCash;
	}

	/**
	 * @return chaOutMoneyCash
	 */
	@Column("cha_out_money_cash")
	public int getChaOutMoneyCash() {
		return chaOutMoneyCash;
	}

	/**
	 * @param chaOutMoneyCash 設定する chaOutMoneyCash
	 */
	public void setChaOutMoneyCash(int chaOutMoneyCash) {
		this.chaOutMoneyCash = chaOutMoneyCash;
	}

	/**
	 * @return chaPreparationMoneyCredit
	 */
	@Column("cha_preparation_money_credit")
	public int getChaPreparationMoneyCredit() {
		return chaPreparationMoneyCredit;
	}

	/**
	 * @param chaPreparationMoneyCredit 設定する chaPreparationMoneyCredit
	 */
	public void setChaPreparationMoneyCredit(int chaPreparationMoneyCredit) {
		this.chaPreparationMoneyCredit = chaPreparationMoneyCredit;
	}

	/**
	 * @return chaPreparationMoneyTicket
	 */
	@Column("cha_preparation_money_ticket")
	public int getChaPreparationMoneyTicket() {
		return chaPreparationMoneyTicket;
	}

	/**
	 * @param chaPreparationMoneyTicket 設定する chaPreparationMoneyTicket
	 */
	public void setChaPreparationMoneyTicket(int chaPreparationMoneyTicket) {
		this.chaPreparationMoneyTicket = chaPreparationMoneyTicket;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate 設定する regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser 設定する updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public int getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd 設定する officeCd
	 */
	public void setOfficeCd(int officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return chaStartMoneyCash
	 */
	@Column("cha_start_money_cash")
	public Integer getChaStartMoneyCash() {
		return chaStartMoneyCash;
	}

	/**
	 * @param chaStartMoneyCash セットする chaStartMoneyCash
	 */
	public void setChaStartMoneyCash(Integer chaStartMoneyCash) {
		this.chaStartMoneyCash = chaStartMoneyCash;
	}

	/**
	 * @return chaCash10000Cnt
	 */
	@Column("cha_cash_10000_cnt")
	public Integer getChaCash10000Cnt() {
		return chaCash10000Cnt;
	}

	/**
	 * @param chaCash10000Cnt セットする chaCash10000Cnt
	 */
	public void setChaCash10000Cnt(Integer chaCash10000Cnt) {
		this.chaCash10000Cnt = chaCash10000Cnt;
	}

	/**
	 * @return chaCash5000Cnt
	 */
	@Column("cha_cash_5000_cnt")
	public Integer getChaCash5000Cnt() {
		return chaCash5000Cnt;
	}

	/**
	 * @param chaCash5000Cnt セットする chaCash5000Cnt
	 */
	public void setChaCash5000Cnt(Integer chaCash5000Cnt) {
		this.chaCash5000Cnt = chaCash5000Cnt;
	}

	/**
	 * @return chaCash2000Cnt
	 */
	@Column("cha_cash_2000_cnt")
	public Integer getChaCash2000Cnt() {
		return chaCash2000Cnt;
	}

	/**
	 * @param chaCash2000Cnt セットする chaCash2000Cnt
	 */
	public void setChaCash2000Cnt(Integer chaCash2000Cnt) {
		this.chaCash2000Cnt = chaCash2000Cnt;
	}

	/**
	 * @return chaCash1000Cnt
	 */
	@Column("cha_cash_1000_cnt")
	public Integer getChaCash1000Cnt() {
		return chaCash1000Cnt;
	}

	/**
	 * @param chaCash1000Cnt セットする chaCash1000Cnt
	 */
	public void setChaCash1000Cnt(Integer chaCash1000Cnt) {
		this.chaCash1000Cnt = chaCash1000Cnt;
	}

	/**
	 * @return chaCash500Cnt
	 */
	@Column("cha_cash_500_cnt")
	public Integer getChaCash500Cnt() {
		return chaCash500Cnt;
	}

	/**
	 * @param chaCash500Cnt セットする chaCash500Cnt
	 */
	public void setChaCash500Cnt(Integer chaCash500Cnt) {
		this.chaCash500Cnt = chaCash500Cnt;
	}

	/**
	 * @return chaCash100Cnt
	 */
	@Column("cha_cash_100_cnt")
	public Integer getChaCash100Cnt() {
		return chaCash100Cnt;
	}

	/**
	 * @param chaCash100Cnt セットする chaCash100Cnt
	 */
	public void setChaCash100Cnt(Integer chaCash100Cnt) {
		this.chaCash100Cnt = chaCash100Cnt;
	}

	/**
	 * @return chaCash50Cnt
	 */
	@Column("cha_cash_50_cnt")
	public Integer getChaCash50Cnt() {
		return chaCash50Cnt;
	}

	/**
	 * @param chaCash50Cnt セットする chaCash50Cnt
	 */
	public void setChaCash50Cnt(Integer chaCash50Cnt) {
		this.chaCash50Cnt = chaCash50Cnt;
	}

	/**
	 * @return chaCash10Cnt
	 */
	@Column("cha_cash_10_cnt")
	public Integer getChaCash10Cnt() {
		return chaCash10Cnt;
	}

	/**
	 * @param chaCash10Cnt セットする chaCash10Cnt
	 */
	public void setChaCash10Cnt(Integer chaCash10Cnt) {
		this.chaCash10Cnt = chaCash10Cnt;
	}

	/**
	 * @return chaCash5Cnt
	 */
	@Column("cha_cash_5_cnt")
	public Integer getChaCash5Cnt() {
		return chaCash5Cnt;
	}

	/**
	 * @param chaCash5Cnt セットする chaCash5Cnt
	 */
	public void setChaCash5Cnt(Integer chaCash5Cnt) {
		this.chaCash5Cnt = chaCash5Cnt;
	}

	/**
	 * @return chaCash1Cnt
	 */
	@Column("cha_cash_1_cnt")
	public Integer getChaCash1Cnt() {
		return chaCash1Cnt;
	}

	/**
	 * @param chaCash1Cnt セットする chaCash1Cnt
	 */
	public void setChaCash1Cnt(Integer chaCash1Cnt) {
		this.chaCash1Cnt = chaCash1Cnt;
	}

	/**
	 * @return chaCashTotal
	 */
	@Column("cha_cash_total")
	public Integer getChaCashTotal() {
		return chaCashTotal;
	}

	/**
	 * @param chaCashTotal セットする chaCashTotal
	 */
	public void setChaCashTotal(Integer chaCashTotal) {
		this.chaCashTotal = chaCashTotal;
	}

	/**
	 * @return chaOutMoneyCashClosed
	 */
	@Column("cha_out_money_cash_closed")
	public Integer getChaOutMoneyCashClosed() {
		return chaOutMoneyCashClosed;
	}

	/**
	 * @param chaOutMoneyCashClosed セットする chaOutMoneyCashClosed
	 */
	public void setChaOutMoneyCashClosed(Integer chaOutMoneyCashClosed) {
		this.chaOutMoneyCashClosed = chaOutMoneyCashClosed;
	}

	/**
	 * @return cancelReceivableApplyFlag
	 */
	public boolean isCancelReceivableApplyFlag() {
		return cancelReceivableApplyFlag;
	}

	/**
	 * @param cancelReceivableApplyFlag セットする cancelReceivableApplyFlag
	 */
	public void setCancelReceivableApplyFlag(boolean cancelReceivableApplyFlag) {
		this.cancelReceivableApplyFlag = cancelReceivableApplyFlag;
	}

}
