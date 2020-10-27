/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * ジョイントメールテンプレートDTO
 * @author ootsubo
 *
 */
@Bean(table="mail_pro_template")
public class MailProTemplateDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3400241845882439329L;

	/**
	 * 会社コード
	 */
	private int companyCd;

	/**
	 * メールテンプレート番号
	 */
	private Integer mptNo;

	/**
	 * メールテンプレート名
	 */
	private String mptName;

	/**
	 * メールカテゴリ番号
	 */
	private Integer mptCategoryNo;

	/**
	 * メールタイトル
	 */
	private String mptTitle;

	/**
	 * 添付画像
	 */
	private String mptImage;

	/**
	 * メール本文
	 */
	private String mptText;

	/**
	 * メールフッタ
	 */
	private String mptFooter;
	
	/**
	 * メール形式区分
	 */
	private String mptMailFormat;
	
	/**
	 * 物理削除予定フラグ
	 */
	private boolean mptCompDelFlg;
	
	/**
	 * ファイル作成時容量計算済みフラグ
	 */
	private boolean mptCalcAddFlg;
	
	/**
	 * ファイル削除時容量計算済みフラグ
	 */
	private boolean mptCalcDelFlg;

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
	
	// DB項目以外
	/**
	 * メールカテゴリ名称(メールアプリ名)
	 */
	private String mptCategoryName;
	
	/**
	 * 選択テンプレ番号
	 */
	private Integer selectedRadio;
	
	/**
	 * メールテンプレート名(文字数制限)
	 */
	private String mptNameCut;
	
	/**
	 * 選択フラグ
	 */
	private boolean selectFlg;
	
	/**
	 * テンプレート挿入時に
	 * 既に入力されている本文を残すかどうかの判断フラグ
	 */
	private boolean saveAlreadyInputBody;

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
	 * @return mptNo
	 */
	@Column("mpt_no")
	public Integer getMptNo() {
		return mptNo;
	}

	/**
	 * @param mptNo 設定する mptNo
	 */
	public void setMptNo(Integer mptNo) {
		this.mptNo = mptNo;
	}

	/**
	 * @return mptName
	 */
	@Column("mpt_name")
	public String getMptName() {
		return mptName;
	}

	/**
	 * @param mptName 設定する mptName
	 */
	public void setMptName(String mptName) {
		this.mptName = mptName;
	}

	/**
	 * @return mptCategoryNo
	 */
	@Column("mpt_category_no")
	public Integer getMptCategoryNo() {
		return mptCategoryNo;
	}

	/**
	 * @param mptCategoryNo 設定する mptCategoryNo
	 */
	public void setMptCategoryNo(Integer mptCategoryNo) {
		this.mptCategoryNo = mptCategoryNo;
	}

	/**
	 * @return mptTitle
	 */
	@Column("mpt_title")
	public String getMptTitle() {
		return mptTitle;
	}

	/**
	 * @param mptTitle 設定する mptTitle
	 */
	public void setMptTitle(String mptTitle) {
		this.mptTitle = mptTitle;
	}

	/**
	 * @return mptImage
	 */
	@Column("mpt_image")
	public String getMptImage() {
		return mptImage;
	}

	/**
	 * @param mptImage 設定する mptImage
	 */
	public void setMptImage(String mptImage) {
		this.mptImage = mptImage;
	}

	/**
	 * @return mptText
	 */
	@Column("mpt_text")
	public String getMptText() {
		return mptText;
	}

	/**
	 * @param mptText 設定する mptText
	 */
	public void setMptText(String mptText) {
		this.mptText = mptText;
	}

	/**
	 * @return mptFooter
	 */
	@Column("mpt_footer")
	public String getMptFooter() {
		return mptFooter;
	}

	/**
	 * @param mptFooter 設定する mptFooter
	 */
	public void setMptFooter(String mptFooter) {
		this.mptFooter = mptFooter;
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
	 * @return mptCategoryName
	 */
	public String getMptCategoryName() {
		return mptCategoryName;
	}

	/**
	 * @param mptCategoryName 設定する mptCategoryName
	 */
	public void setMptCategoryName(String mptCategoryName) {
		this.mptCategoryName = mptCategoryName;
	}

	/**
	 * @return selectedRadio
	 */
	public Integer getSelectedRadio() {
		return selectedRadio;
	}

	/**
	 * @param selectedRadio 設定する selectedRadio
	 */
	public void setSelectedRadio(Integer selectedRadio) {
		this.selectedRadio = selectedRadio;
	}

	/**
	 * @return mptNameCut
	 */
	public String getMptNameCut() {
		return mptNameCut;
	}

	/**
	 * @param mptNameCut 設定する mptNameCut
	 */
	public void setMptNameCut(String mptNameCut) {
		this.mptNameCut = mptNameCut;
	}

	/**
	 * @return mptMailFormat
	 */
	@Column("mpt_mail_format")
	public String getMptMailFormat() {
		return mptMailFormat;
	}

	/**
	 * @param mptMailFormat 設定する mptMailFormat
	 */
	public void setMptMailFormat(String mptMailFormat) {
		this.mptMailFormat = mptMailFormat;
	}

	/**
	 * @return selectFlg
	 */
	public boolean isSelectFlg() {
		return selectFlg;
	}

	/**
	 * @param selectFlg 設定する selectFlg
	 */
	public void setSelectFlg(boolean selectFlg) {
		this.selectFlg = selectFlg;
	}

	/**
	 * @return saveAlreadyInputBody
	 */
	public boolean isSaveAlreadyInputBody() {
		return saveAlreadyInputBody;
	}

	/**
	 * @param saveAlreadyInputBody 設定する saveAlreadyInputBody
	 */
	public void setSaveAlreadyInputBody(boolean saveAlreadyInputBody) {
		this.saveAlreadyInputBody = saveAlreadyInputBody;
	}

	/**
	 * @return mptCompDelFlg
	 */
	@Column("mpt_comp_del_flg")
	public boolean isMptCompDelFlg() {
		return mptCompDelFlg;
	}

	/**
	 * @param mptCompDelFlg セットする mptCompDelFlg
	 */
	public void setMptCompDelFlg(boolean mptCompDelFlg) {
		this.mptCompDelFlg = mptCompDelFlg;
	}

	/**
	 * @return mptCalcAddFlg
	 */
	@Column("mpt_calc_add_flg")
	public boolean isMptCalcAddFlg() {
		return mptCalcAddFlg;
	}

	/**
	 * @param mptCalcAddFlg セットする mptCalcAddFlg
	 */
	public void setMptCalcAddFlg(boolean mptCalcAddFlg) {
		this.mptCalcAddFlg = mptCalcAddFlg;
	}

	/**
	 * @return mptCalcDelFlg
	 */
	@Column("mpt_calc_del_flg")
	public boolean isMptCalcDelFlg() {
		return mptCalcDelFlg;
	}

	/**
	 * @param mptCalcDelFlg セットする mptCalcDelFlg
	 */
	public void setMptCalcDelFlg(boolean mptCalcDelFlg) {
		this.mptCalcDelFlg = mptCalcDelFlg;
	}

}
