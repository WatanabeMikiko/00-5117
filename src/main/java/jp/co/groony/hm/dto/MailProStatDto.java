/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * ジョイントメール状況テーブルDTO
 * @author ootsubo
 *
 */
@Bean(table="mail_pro_stat")
public class MailProStatDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7848004880599792091L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * ジョイントメールアプリ番号
	 */
	private Integer mpaNo;

	/**
	 * ジョイントメール状況番号
	 */
	private Integer mpsNo;

	/**
	 * ジョイントメール状況名
	 */
	private String mpsName;

	/**
	 * ジョイントメール状況の色
	 */
	private String mpsColor;

	/**
	 * 基本状況フラグ
	 */
	private boolean mpsStdFlg;
	
	/**
	 * 表示順序
	 */
	private Integer mpsDispOrder;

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
	 * 新規で追加されたことを示すフラグ
	 */
	private boolean newFlg;
	
	/**
	 * コンストラクタ
	 *
	 */
	public MailProStatDto(){}
	
	/**
	 * コンストラクタ
	 * @param page
	 * @param nowPageFlg
	 */
	public MailProStatDto( String mpsName, String mpsColor, boolean mpsStdFlg, boolean newFlg, final Integer mpsDispOrder ) {
		super();
		this.mpsName = mpsName;
		this.mpsColor = mpsColor;
		this.mpsStdFlg = mpsStdFlg;
		this.newFlg = newFlg;
		this.mpsDispOrder = mpsDispOrder;
	}
	
	/**
	 * クローン作成
	 */
	public MailProStatDto clone() {
	
		MailProStatDto cloneDto = new MailProStatDto();
		
		cloneDto.setCompanyCd( this.companyCd );
		cloneDto.setMpaNo( this.mpaNo );
		cloneDto.setMpsNo( this.mpsNo );
		cloneDto.setMpsName( this.mpsName );
		cloneDto.setMpsColor( this.mpsColor );
		cloneDto.setMpsDispOrder( this.mpsDispOrder );
		cloneDto.setMpsStdFlg( this.mpsStdFlg );
		cloneDto.setRegUser( this.regUser );
		cloneDto.setRegDate( this.regDate );
		cloneDto.setUpdUser( this.updUser );
		cloneDto.setTimestamp( this.timestamp );
		cloneDto.setNewFlg( this.newFlg );
		
		return cloneDto;
	}
	
	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return mpaNo
	 */
	@Column("mpa_no")
	public Integer getMpaNo() {
		return mpaNo;
	}

	/**
	 * @param mpaNo 設定する mpaNo
	 */
	public void setMpaNo(Integer mpaNo) {
		this.mpaNo = mpaNo;
	}


	/**
	 * @return mpsNo
	 */
	@Column("mps_no")
	public Integer getMpsNo() {
		return mpsNo;
	}

	/**
	 * @param mpsNo 設定する mpsNo
	 */
	public void setMpsNo(Integer mpsNo) {
		this.mpsNo = mpsNo;
	}

	/**
	 * @return mpsName
	 */
	@Column("mps_name")
	public String getMpsName() {
		return mpsName;
	}

	/**
	 * @param mpsName 設定する mpsName
	 */
	public void setMpsName(String mpsName) {
		this.mpsName = mpsName;
	}

	/**
	 * @return mpsColor
	 */
	@Column("mps_color")
	public String getMpsColor() {
		return mpsColor;
	}

	/**
	 * @param mpsColor 設定する mpsColor
	 */
	public void setMpsColor(String mpsColor) {
		this.mpsColor = mpsColor;
	}

	/**
	 * @return mpsStdFlg
	 */
	@Column("mps_std_flg")
	public boolean isMpsStdFlg() {
		return mpsStdFlg;
	}

	/**
	 * @param mpsStdFlg 設定する mpsStdFlg
	 */
	public void setMpsStdFlg(boolean mpsStdFlg) {
		this.mpsStdFlg = mpsStdFlg;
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
	 * @return newFlg
	 */
	public boolean isNewFlg() {
		return newFlg;
	}

	/**
	 * @param newFlg 設定する newFlg
	 */
	public void setNewFlg(boolean newFlg) {
		this.newFlg = newFlg;
	}

	/**
	 * @return mpsDispOrder
	 */
	@Column("mps_disp_order")
	public Integer getMpsDispOrder() {
		return mpsDispOrder;
	}

	/**
	 * @param mpsDispOrder 設定する mpsDispOrder
	 */
	public void setMpsDispOrder(Integer mpsDispOrder) {
		this.mpsDispOrder = mpsDispOrder;
	}
}
