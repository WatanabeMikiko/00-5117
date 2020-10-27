/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;
import org.seasar.framework.container.annotation.tiger.Component;
import org.seasar.framework.container.annotation.tiger.InstanceType;

/**
 * 担当者テーブルDTO
 * ※HMMNログイン者情報として扱うため本コンポーネントはセッションスコープとする。
 * @author ootsubo
 *
 */
@Bean(table="tantou_eigyou")
@Component(instance = InstanceType.SESSION)
public class TantouEigyouDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 6789604062499798212L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 担当者コード
	 */
	private String taEigyoCd;

	/**
	 * 担当者名
	 */
	private String taName;

	/**
	 * 担当者パスワード
	 */
	private String taPass;

	/**
	 * 担当者メールアドレス
	 */
	private String taMail;

	/**
	 * 担当者電話番号(市外局番)
	 */
	private String taTel1;

	/**
	 * 担当者電話番号(市内局番)
	 */
	private String taTel2;

	/**
	 * 担当者電話番号(加入者番号)
	 */
	private String taTel3;

	/**
	 * 担当者携帯電話番号(1から3桁)
	 */
	private String taMTel1;

	/**
	 * 担当者携帯電話番号(4から7桁)
	 */
	private String taMTel2;

	/**
	 * 担当者携帯電話番号(8から11桁)
	 */
	private String taMTel3;

	/**
	 * 郵便番号1
	 */
	private String taPostNo1;

	/**
	 * 郵便番号2
	 */
	private String taPostNo2;

	/**
	 * 都道府県コード
	 */
	private String taAddCd;

	/**
	 * 住所１
	 */
	private String taAddress1;

	/**
	 * 住所２
	 */
	private String taAddress2;

	/**
	 * 住所３
	 */
	private String taAddress3;

	/**
	 * 担当者画像ファイル
	 */
	private String taImage;

	/**
	 * 担当者備考
	 */
	private String taBikou;

	/**
	 * 担当者役割
	 */
	private String taRole;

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
	
/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/	
	/**
	 * 削除チェックボックスの入力値
	 */
	private boolean delflg;
	/**
	 * 削除チェックボックスの表示フラグ
	 */
	private boolean delDispFlg;
	/**
	 * 画像URL
	 */
	private String imageUrl;
	/**
	 * 画像の有無
	 */
	private boolean imageFlg;
	/**
	 * 担当者役割名
	 */
	private String taRoleName;
	/**
	 * 担当者電話番号(表示用)
	 */
	private String taTel;
	/**
	 * 担当者携帯電話番号(表示用)
	 */
	private String taMTel;
	/**
	 * 郵便番号(表示用)
	 */
	private String taPostNo;

	/**
	 * 住所(表示用)
	 */
	private String taAddress;

	/**
	 * 
	 */
	private Integer companyCd;
	
	/**
	 * キー情報設定
	 */
	public void setPkey(String taEigyoCd){
			
		this.taEigyoCd = taEigyoCd;
	}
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
	 * @return taBikou
	 */
	@Column("ta_bikou")
	public String getTaBikou() {
		return taBikou;
	}

	/**
	 * @param taBikou 設定する taBikou
	 */
	public void setTaBikou(String taBikou) {
		this.taBikou = taBikou;
	}

	/**
	 * @return taEigyoCd
	 */@Column("ta_eigyo_cd")
	public String getTaEigyoCd() {
		return taEigyoCd;
	}

	/**
	 * @param taEigyoCd 設定する taEigyoCd
	 */
	public void setTaEigyoCd(String taEigyoCd) {
		this.taEigyoCd = taEigyoCd;
	}

	/**
	 * @return taImage
	 */
	@Column("ta_image")
	public String getTaImage() {
		return taImage;
	}

	/**
	 * @param taImage 設定する taImage
	 */
	public void setTaImage(String taImage) {
		this.taImage = taImage;
	}

	/**
	 * @return taMail
	 */
	@Column("ta_mail")
	public String getTaMail() {
		return taMail;
	}

	/**
	 * @param taMail 設定する taMail
	 */
	public void setTaMail(String taMail) {
		this.taMail = taMail;
	}

	/**
	 * @return taName
	 */@Column("ta_name")
	public String getTaName() {
		return taName;
	}

	/**
	 * @param taName 設定する taName
	 */
	public void setTaName(String taName) {
		this.taName = taName;
	}

	/**
	 * @return taPass
	 */
	@Column("ta_pass")
	public String getTaPass() {
		return taPass;
	}

	/**
	 * @param taPass 設定する taPass
	 */
	public void setTaPass(String taPass) {
		this.taPass = taPass;
	}

	/**
	 * @return taRole
	 */
	@Column("ta_role")
	public String getTaRole() {
		return taRole;
	}

	/**
	 * @param taRole 設定する taRole
	 */
	public void setTaRole(String taRole) {
		this.taRole = taRole;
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

	public boolean isDelflg() {
		return delflg;
	}

	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	public boolean isImageFlg() {
		return imageFlg;
	}

	public void setImageFlg(boolean imageFlg) {
		this.imageFlg = imageFlg;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
	public String getTaRoleName() {
		return taRoleName;
	}
	public void setTaRoleName(String taRoleName) {
		this.taRoleName = taRoleName;
	}
	public String getTaMTel1() {
		return taMTel1;
	}
	public void setTaMTel1(String taMTel1) {
		this.taMTel1 = taMTel1;
	}
	public String getTaMTel2() {
		return taMTel2;
	}
	public void setTaMTel2(String taMTel2) {
		this.taMTel2 = taMTel2;
	}
	public String getTaMTel3() {
		return taMTel3;
	}
	public void setTaMTel3(String taMTel3) {
		this.taMTel3 = taMTel3;
	}
	public String getTaTel1() {
		return taTel1;
	}
	public void setTaTel1(String taTel1) {
		this.taTel1 = taTel1;
	}
	public String getTaTel2() {
		return taTel2;
	}
	public void setTaTel2(String taTel2) {
		this.taTel2 = taTel2;
	}
	public String getTaTel3() {
		return taTel3;
	}
	public void setTaTel3(String taTel3) {
		this.taTel3 = taTel3;
	}
	public String getTaMTel() {
		return taMTel;
	}
	public void setTaMTel(String taMTel) {
		this.taMTel = taMTel;
	}
	public String getTaTel() {
		return taTel;
	}
	public void setTaTel(String taTel) {
		this.taTel = taTel;
	}
	public Integer getCompanyCd() {
		return companyCd;
	}
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}
	public boolean isDelDispFlg() {
		return delDispFlg;
	}
	public void setDelDispFlg(boolean delDispFlg) {
		this.delDispFlg = delDispFlg;
	}
	public String getTaAddCd() {
		return taAddCd;
	}
	public void setTaAddCd(String taAddCd) {
		this.taAddCd = taAddCd;
	}
	public String getTaAddress1() {
		return taAddress1;
	}
	public void setTaAddress1(String taAddress1) {
		this.taAddress1 = taAddress1;
	}
	public String getTaAddress2() {
		return taAddress2;
	}
	public void setTaAddress2(String taAddress2) {
		this.taAddress2 = taAddress2;
	}
	public String getTaAddress3() {
		return taAddress3;
	}
	public void setTaAddress3(String taAddress3) {
		this.taAddress3 = taAddress3;
	}
	public String getTaPostNo1() {
		return taPostNo1;
	}
	public void setTaPostNo1(String taPostNo1) {
		this.taPostNo1 = taPostNo1;
	}
	public String getTaPostNo2() {
		return taPostNo2;
	}
	public void setTaPostNo2(String taPostNo2) {
		this.taPostNo2 = taPostNo2;
	}
	public String getTaAddress() {
		return taAddress;
	}
	public void setTaAddress(String taAddress) {
		this.taAddress = taAddress;
	}
	public String getTaPostNo() {
		return taPostNo;
	}
	public void setTaPostNo(String taPostNo) {
		this.taPostNo = taPostNo;
	}


}
