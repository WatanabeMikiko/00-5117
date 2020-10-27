/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * ジョイントメール振分テーブルDTO
 * @author ootsubo
 *
 */
@Bean(table="mail_pro_divide")
public class MailProDivideDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 524260859865325485L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * ジョイントメールアプリ番号
	 */
	private Integer mpaNo;

	/**
	 * ジョイントメール振分番号
	 */
	private Integer mpdNo;

	/**
	 * ジョイントメール振分名
	 */
	private String mpdName;

	/**
	 * ジョイントメールフォルダ番号
	 */
	private Integer mpfNo;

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
	 * 振分条件DTOリスト
	 */
	private List<MailProDivideConditionDto> mpdcList;
	
	/**
	 * クローン作成
	 */
	public MailProDivideDto clone() {
	
		MailProDivideDto cloneDto = new MailProDivideDto();
		
		cloneDto.setCompanyCd( this.companyCd );
		cloneDto.setMpaNo( this.mpaNo );
		cloneDto.setMpdNo( this.mpdNo );
		cloneDto.setMpdName( this.mpdName );
		cloneDto.setMpfNo( this.mpfNo );
		cloneDto.setRegUser( this.regUser );
		cloneDto.setRegDate( this.regDate );
		cloneDto.setUpdUser( this.updUser );
		cloneDto.setTimestamp( this.timestamp );
		cloneDto.setNewFlg( this.newFlg );
		
		List<MailProDivideConditionDto> condList = 
			new ArrayList<MailProDivideConditionDto>();
		
		for( MailProDivideConditionDto condDto : this.mpdcList ) {
			condList.add( condDto.clone() );
		}
		 
		 cloneDto.setMpdcList( condList );
		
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
	 * @return mpdNo
	 */
	@Column("mpd_no")
	public Integer getMpdNo() {
		return mpdNo;
	}

	/**
	 * @param mpdNo 設定する mpdNo
	 */
	public void setMpdNo(Integer mpdNo) {
		this.mpdNo = mpdNo;
	}

	/**
	 * @return mpdName
	 */
	@Column("mpd_name")
	public String getMpdName() {
		return mpdName;
	}

	/**
	 * @param mpdName 設定する mpdName
	 */
	public void setMpdName(String mpdName) {
		this.mpdName = mpdName;
	}

	/**
	 * @return mpfNo
	 */
	@Column("mpf_no")
	public Integer getMpfNo() {
		return mpfNo;
	}

	/**
	 * @param mpfNo 設定する mpfNo
	 */
	public void setMpfNo(Integer mpfNo) {
		this.mpfNo = mpfNo;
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
	 * @return mpdcList
	 */
	public List<MailProDivideConditionDto> getMpdcList() {
		return mpdcList;
	}

	/**
	 * @param mpdcList 設定する mpdcList
	 */
	public void setMpdcList(List<MailProDivideConditionDto> mpdcList) {
		this.mpdcList = mpdcList;
	}
}
