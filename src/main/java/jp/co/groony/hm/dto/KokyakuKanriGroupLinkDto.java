package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 顧客管理グループテーブルDTO
 * @author kakuta
 *
 */
@Bean(table="kokyaku_kanri_group_link")
public class KokyakuKanriGroupLinkDto  implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1959688655724952449L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	
	/**
	 * 顧客グループコード
	 */
	public Integer kokyakuGroupCode;
	
	/**
	 * 顧客コード
	 */
	public Integer kokyakuCd;

	/**
	 * 登録ユーザ
	 */
	public String regUser;

	/**
	 * 登録日付
	 */
	public Timestamp regDate;

	/**
	 * 更新ユーザ
	 */
	public String updUser;

	/**
	 * 更新日付
	 */
	public Timestamp timestamp;
	
	/**
	 * 顧客グループ名(顧客管理グループ結合で使用)
	 */
	public String kokyakuGroupName;
	
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

		/**
		 * システム設定
		 */
		public void setSysInfo(String regUser, Timestamp regDate, String updUser, Timestamp timestamp){
				
			//登録者
			if(null != regUser){
				this.regUser = regUser;	
			}
			//登録日付
			if(null != regDate){
				this.regDate = regDate;	
			}
			//更新者
			if(null != updUser){
				this.updUser = updUser;	
			}
			//更新日付
			if(null != timestamp){
				this.timestamp = timestamp;	
			}
		}

		/**
		 * @return kokyakuGroupCode
		 */
		@Column("kokyaku_group_code")
		public Integer getKokyakuGroupCode() {
			return kokyakuGroupCode;
		}

		/**
		 * @param kokyakuGroupCode 設定する kokyakuGroupCode
		 */
		public void setKokyakuGroupCode(Integer kokyakuGroupCode) {
			this.kokyakuGroupCode = kokyakuGroupCode;
		}
		
		/**
		 * @return kokyakuCd
		 */
		@Column("kokyaku_cd")
		public Integer getKokyakuCd() {
			return kokyakuCd;
		}

		/**
		 * @param kokyakuCd 設定する kokyakuCd
		 */
		public void setKokyakuCd(Integer kokyakuCd) {
			this.kokyakuCd = kokyakuCd;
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
		 * @return updUser
		 */
		@Column("kokyaku_group_name")
		public String getKokyakuGroupName() {
			return kokyakuGroupName;
		}

		/**
		 * @param kokyakuGroupName 設定する kokyakuGroupName
		 */
		public void setKokyakuGroupName(String kokyakuGroupName) {
			this.kokyakuGroupName = kokyakuGroupName;
		}
}
