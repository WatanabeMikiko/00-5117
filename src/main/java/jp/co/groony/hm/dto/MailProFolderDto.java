/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * ジョイントメールフォルダテーブルDTO
 * @author ootsubo
 *
 */
@Bean(table="mail_pro_folder")
public class MailProFolderDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 4150816157709665284L;

/*----------------------------------------------*/
/* DB項目 										*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * ジョイントメールアプリ番号
	 */
	private Integer mpaNo;

	/**
	 * ジョイントメールフォルダ番号
	 */
	private Integer mpfNo;

	/**
	 * ジョイントメールフォルダ名
	 */
	private String mpfName;

	/**
	 * 表示順序
	 */
	private Integer mpfDispOrder;

	/**
	 * 基本フォルダフラグ
	 */
	private boolean mpfStdFlg;
	
	/**
	 * 受信メールデータ保存先フォルダ名
	 */
	private String mpfStorageRecvName;
	
	/**
	 * 受信メールデータ保存先フォルダ内蓄積数
	 */
	private Integer mpfStorageRecvCnt;
	
	/**
	 * 送信メールデータ保存先フォルダ名
	 */
	private String mpfStorageSendName;
	
	/**
	 * 送信メールデータ保存先フォルダ内蓄積数
	 */
	private Integer mpfStorageSendCnt;
	
	/**
	 * 論理削除フラグ
	 */
	private boolean mpfCompDelFlg;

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
/* 画面表示用変数等								*/
/*----------------------------------------------*/
	/**
	 * 新規で追加されたことを示すフラグ
	 */
	private boolean newFlg;
	
	/**
	 * ジョイントメールアプリ名
	 */
	private String mpaName;
	
	/**
	 * ジョイントメール アドレス
	 */
	private String mpaMailAddress;
	
	/**
	 * 未読メール件数
	 */
	private Integer notReadedCnt;
	
	/**
	 * 選択フラグ
	 */
	private boolean selectFlg;
	
	/**
	 * ガジェットに表示する際の表示順序
	 */
	private Integer pdgDispOrder;
	
	/**
	 * 受信メール一覧
	 */
	private List<ReceiptMailDataDto> rmdItems;

	/**
	 * コンストラクタ
	 *
	 */
	public MailProFolderDto(){}
	
	/**
	 * コンストラクタ
	 * @param page
	 * @param nowPageFlg
	 */
	public MailProFolderDto( String mpfName, Integer mpfDispOrder, boolean mpfStdFlg, boolean newFlg, String randomStr ) {
		super();
		this.mpfName = mpfName;
		this.mpfDispOrder = mpfDispOrder;
		this.mpfStdFlg = mpfStdFlg;
		this.newFlg = newFlg;
	}
	
	/**
	 * クローン作成
	 */
	public MailProFolderDto clone() {
	
		MailProFolderDto cloneDto = new MailProFolderDto();
		
		cloneDto.setCompanyCd( this.companyCd );
		cloneDto.setMpaNo( this.mpaNo );
		cloneDto.setMpfNo( this.mpfNo );
		cloneDto.setMpfName( this.mpfName );
		cloneDto.setMpfDispOrder( this.mpfDispOrder );
		cloneDto.setMpfStdFlg( this.mpfStdFlg );
		cloneDto.setRegUser( this.regUser );
		cloneDto.setRegDate( this.regDate );
		cloneDto.setUpdUser( this.updUser );
		cloneDto.setTimestamp( this.timestamp );
		cloneDto.setNewFlg( this.newFlg );
		cloneDto.setMpaName( this.mpaName );
		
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
	 * @return mpfName
	 */
	@Column("mpf_name")
	public String getMpfName() {
		return mpfName;
	}

	/**
	 * @param mpfName 設定する mpfName
	 */
	public void setMpfName(String mpfName) {
		this.mpfName = mpfName;
	}

	/**
	 * @return mpfDispOrder
	 */
	@Column("mpf_disp_order")
	public Integer getMpfDispOrder() {
		return mpfDispOrder;
	}

	/**
	 * @param mpfDispOrder 設定する mpfDispOrder
	 */
	public void setMpfDispOrder(Integer mpfDispOrder) {
		this.mpfDispOrder = mpfDispOrder;
	}

	/**
	 * @return mpfStdFlg
	 */
	@Column("mpf_std_flg")
	public boolean isMpfStdFlg() {
		return mpfStdFlg;
	}

	/**
	 * @param mpfStdFlg 設定する mpfStdFlg
	 */
	public void setMpfStdFlg(boolean mpfStdFlg) {
		this.mpfStdFlg = mpfStdFlg;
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
	 * @return mpaName
	 */
	public String getMpaName() {
		return mpaName;
	}

	/**
	 * @param mpaName 設定する mpaName
	 */
	public void setMpaName(String mpaName) {
		this.mpaName = mpaName;
	}

	/**
	 * @return notReadedCnt
	 */
	public Integer getNotReadedCnt() {
		return notReadedCnt;
	}

	/**
	 * @param notReadedCnt 設定する notReadedCnt
	 */
	public void setNotReadedCnt(Integer notReadedCnt) {
		this.notReadedCnt = notReadedCnt;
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
	 * @return pdgDispOrder
	 */
	public Integer getPdgDispOrder() {
		return pdgDispOrder;
	}

	/**
	 * @param pdgDispOrder 設定する pdgDispOrder
	 */
	public void setPdgDispOrder(Integer pdgDispOrder) {
		this.pdgDispOrder = pdgDispOrder;
	}

	/**
	 * @return rmdItems
	 */
	public List<ReceiptMailDataDto> getRmdItems() {
		return rmdItems;
	}

	/**
	 * @param rmdItems 設定する rmdItems
	 */
	public void setRmdItems(List<ReceiptMailDataDto> rmdItems) {
		this.rmdItems = rmdItems;
	}

	/**
	 * @return mpaMailAddress
	 */
	public String getMpaMailAddress() {
		return mpaMailAddress;
	}

	/**
	 * @param mpaMailAddress 設定する mpaMailAddress
	 */
	public void setMpaMailAddress(String mpaMailAddress) {
		this.mpaMailAddress = mpaMailAddress;
	}

	/**
	 * @return mpfStorageRecvCnt
	 */
	@Column("mpf_storage_recv_cnt")
	public Integer getMpfStorageRecvCnt() {
		return mpfStorageRecvCnt;
	}

	/**
	 * @param mpfStorageRecvCnt 設定する mpfStorageRecvCnt
	 */
	public void setMpfStorageRecvCnt(Integer mpfStorageRecvCnt) {
		this.mpfStorageRecvCnt = mpfStorageRecvCnt;
	}

	/**
	 * @return mpfStorageRecvName
	 */
	@Column("mpf_storage_recv_name")
	public String getMpfStorageRecvName() {
		return mpfStorageRecvName;
	}

	/**
	 * @param mpfStorageRecvName 設定する mpfStorageRecvName
	 */
	public void setMpfStorageRecvName(String mpfStorageRecvName) {
		this.mpfStorageRecvName = mpfStorageRecvName;
	}

	/**
	 * @return mpfStorageSendCnt
	 */
	@Column("mpf_storage_send_cnt")
	public Integer getMpfStorageSendCnt() {
		return mpfStorageSendCnt;
	}

	/**
	 * @param mpfStorageSendCnt 設定する mpfStorageSendCnt
	 */
	public void setMpfStorageSendCnt(Integer mpfStorageSendCnt) {
		this.mpfStorageSendCnt = mpfStorageSendCnt;
	}

	/**
	 * @return mpfStorageSendName
	 */
	@Column("mpf_storage_send_name")
	public String getMpfStorageSendName() {
		return mpfStorageSendName;
	}

	/**
	 * @param mpfStorageSendName 設定する mpfStorageSendName
	 */
	public void setMpfStorageSendName(String mpfStorageSendName) {
		this.mpfStorageSendName = mpfStorageSendName;
	}
	
	/**
	 * @return mpfCompDelFlg
	 */
	@Column("mpf_comp_del_flg")
	public boolean isMpfCompDelFlg() {
		return mpfCompDelFlg;
	}

	/**
	 * @param mpfCompDelFlg セットする mpfCompDelFlg
	 */
	public void setMpfCompDelFlg(boolean mpfCompDelFlg) {
		this.mpfCompDelFlg = mpfCompDelFlg;
	}
}
