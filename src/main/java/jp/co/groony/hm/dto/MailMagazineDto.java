/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * メルマガTBL
 * @author T.Anzawa
 *
 */
@Bean(table="mail_magazine")
public class MailMagazineDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2624926079313782530L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 *
	 */
	private Integer mgNo;

	/**
	 *
	 */
	private Integer companyCd;

	/**
	 *
	 */
	private String mgName;

	/**
	 *
	 */
	private String mgPcwebUrl;

	/**
	 *
	 */
	private String mgMbwebUrl;

	/**
	 *
	 */
	private String mgTargetKbn;

	/**
	 *
	 * 顧客絞り込み条件（顧客区分）
	 * 2010/11/03 ikemoto 複数選択に変更になったため未使用
	 * MgGroupCustomerCondDtoに移動
	 */
	private String mgTargetKokbn;

	/**
	 *
	 * 顧客絞り込み条件（メールアドレス区分）
	 * 2010/11/03 ikemoto 複数選択に変更になったため未使用
	 * MgGroupCustomerCondDtoに移動
	 */
	private String mgTargetTadd;

	/**
	 *
	 * 顧客絞り込み条件（性別）
	 * 2010/11/03 ikemoto 複数選択に変更になったため未使用
	 * MgGroupCustomerCondDtoに移動
	 */
	private String mgTargetSex;

	/**
	 * 顧客絞り込み条件（都道府県）
	 * 2010/11/03 ikemoto 複数選択に変更になったため未使用
	 * MgGroupCustomerCondDtoに移動
	 */
	private String mgTargetArea;

	/**
	 *
	 * 顧客絞り込み条件（職業）
	 * 2010/11/03 ikemoto 複数選択に変更になったため未使用
	 * MgGroupCustomerCondDtoに移動
	 */
	private String mgTargetJob;

	/**
	 *
	 * 顧客絞り込み条件（年代）
	 * 2010/11/03 ikemoto 複数選択に変更になったため未使用
	 * MgGroupCustomerCondDtoに移動
	 */
	private String mgTargetGene;

	/**
	 *
	 * 顧客絞り込み条件（顧客グループ）
	 * 2010/11/03 ikemoto 複数選択に変更になったため未使用
	 * MgGroupCustomerCondDtoに移動
	 */
	private Integer mgKyaKanriGrpCd;

	/**
	 *
	 */
	private String mgNote;

	/**
	 *
	 */
	private Integer mgAllSendCnt;

	/**
	 *
	 */
	private boolean mgDelflg;

	/**
	 *
	 */
	private String mgRdSetupSts;

	/**
	 *
	 */
	private boolean mgSendGrp;

	/**
	 *
	 */
	private boolean mgSubscribeFlg;


	/**
    *設置タイプ
	 */
    private String mgHtmltype;
	/**
    *メールアドレス
	 */
    private boolean mgIMailaddress;
	/**
    *名前
	 */
    private boolean mgIName;
	/**
    *電話番号
	 */
    private boolean mgITel;
	/**
    *携帯電話
	 */
    private boolean mgICell_tel;
	/**
    *生年月日
	 */
    private boolean mgIBirthday;
	/**
    *性別
	 */
    private boolean mgISex;
	/**
    *郵便番号
	 */
    private boolean mgIPostNo;
	/**
    *都道府県
	 */
    private boolean mgIAddCd;
	/**
    *住所１
	 */
    private boolean mgIAdd1;
	/**
    *住所２
	 */
    private boolean mgIAdd2;
	/**
    *住所３
	 */
    private boolean mgIAdd3;
	/**
    *職業
	 */
    private boolean mgIJob;
	/**
    *備考
	 */
    private boolean mgINote;
	/**
    *リンクテキスト
	 */
    private String mgLinkText;
	/**
    *空メール登録用リンクテキスト
	 */
    private String mgEmpRegLinkText;
	/**
    *空メール解除用リンクテキスト
	 */
    private String mgEmpQuiLinkText;
	/**
    *背景色
	 */
    private String mgBackGroundColor;
	/**
    *文字色
	 */
    private String mgCharColor;
	/**
    *ボーダー色
	 */
    private String mgBoderColor;

    /**
     * クーポン適応
     */
    private boolean mgCouponUse;

    /**
     * 既存顧客クーポン送信なし
     */
    private boolean mgCostmCouponSend;

    /**
     * クーポン利用無期限
     */
    private boolean mgCouponNoLimit;

    /**
     * クーポン利用期間（from)
     */
    private Timestamp mgCouponLimitDateFrom;

    /**
     * クーポン利用期間（to)
     */
    private Timestamp mgCouponLimitDateTo;

    /**
     * クーポンHTML
     */
    private String mgCouponHtml;

    /**
     * キーワードANDまたはOR
     */
    private String mgTargetKeywordAndOr;

    /**
     * キーワード
     */
    private String mgTargetKeyword;

	/**
	 *
	 */
	private String regUser;

	/**
	 *
	 */
	private Timestamp regDate;

	/**
	 *
	 */
	private String updUser;

	/**
	 *
	 */
	private Timestamp timestamp;

    /**
     * 埋め込み用お知らせテキスト
     */
    private String announceTextFrame;

    /**
     * PCリンク用お知らせテキスト
     */
    private String announceTextPcLink;

    /**
     * 携帯リンク用お知らせテキスト
     */
    private String announceTextMoLink;

    /**
     * 空メール用お知らせテキスト
     */
    private String announceTextEmpt;

    /**
     * 備考項目名
     */
    private String bikouItemName;


/**
	 * @return announceTextFrame
	 */
	public String getAnnounceTextFrame() {
		return announceTextFrame;
	}

	/**
	 * @param announceTextFrame セットする announceTextFrame
	 */
	public void setAnnounceTextFrame(String announceTextFrame) {
		this.announceTextFrame = announceTextFrame;
	}

	/**
	 * @return announceTextPcLink
	 */
	public String getAnnounceTextPcLink() {
		return announceTextPcLink;
	}

	/**
	 * @param announceTextPcLink セットする announceTextPcLink
	 */
	public void setAnnounceTextPcLink(String announceTextPcLink) {
		this.announceTextPcLink = announceTextPcLink;
	}

	/**
	 * @return announceTextMoLink
	 */
	public String getAnnounceTextMoLink() {
		return announceTextMoLink;
	}

	/**
	 * @param announceTextMoLink セットする announceTextMoLink
	 */
	public void setAnnounceTextMoLink(String announceTextMoLink) {
		this.announceTextMoLink = announceTextMoLink;
	}

	/**
	 * @return announceTextEmpt
	 */
	public String getAnnounceTextEmpt() {
		return announceTextEmpt;
	}

	/**
	 * @param announceTextEmpt セットする announceTextEmpt
	 */
	public void setAnnounceTextEmpt(String announceTextEmpt) {
		this.announceTextEmpt = announceTextEmpt;
	}

	/**
	 * @return bikouItemName
	 */
	public String getBikouItemName() {
		return bikouItemName;
	}

	/**
	 * @param bikouItemName セットする bikouItemName
	 */
	public void setBikouItemName(String bikouItemName) {
		this.bikouItemName = bikouItemName;
	}

	/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/
	/**
	 * 配信先区分名称
	 */
	private String mgTargetKbnName;
	/**
	 * 配信先（顧客区分）名称
	 */
	private String mgTargetKokbnName;
	/**
	 * 配信先（アドレス）名称
	 */
	private String mgTargetTaddName;
	/**
	 * 配信先（性別）名称
	 */
	private String mgTargetSexName;
	/**
	 * 配信先（エリア）名称
	 */
	private String mgTargetAreaName;
	/**
	 * 配信先（職業）名称
	 */
	private String mgTargetJobName;
	/**
	 * 配信先（年代）名称
	 */
	private String mgTargetGeneName;
	/**
	 * メルマガ購読者セットアップステータス名称
	 */
	private String mgRdSetupStsName;
	/**
	 * セレクトフラグ
	 */
	private boolean selectFlg;
	/**
	 * 更新ユーザ名
	 */
	private String updUserName;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * キー情報設定
	 */
	public void setPkey(Integer mgNo){

		this.mgNo = mgNo;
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
	 * @return mgNo
	 */
	@Column("mg_no")
	public Integer getMgNo() {
		return mgNo;
	}

	/**
	 * @param mgNo 設定する mgNo
	 */
	public void setMgNo(Integer mgNo) {
		this.mgNo = mgNo;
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
	 * @return mgName
	 */
	@Column("mg_name")
	public String getMgName() {
		return mgName;
	}

	/**
	 * @param mgName 設定する mgName
	 */
	public void setMgName(String mgName) {
		this.mgName = mgName;
	}

	/**
	 * @return mgPcwebUrl
	 */
	@Column("mg_pcweb_url")
	public String getMgPcwebUrl() {
		return mgPcwebUrl;
	}

	/**
	 * @param mgPcwebUrl 設定する mgPcwebUrl
	 */
	public void setMgPcwebUrl(String mgPcwebUrl) {
		this.mgPcwebUrl = mgPcwebUrl;
	}

	/**
	 * @return mgMbwebUrl
	 */
	@Column("mg_mbweb_url")
	public String getMgMbwebUrl() {
		return mgMbwebUrl;
	}

	/**
	 * @param mgMbwebUrl 設定する mgMbwebUrl
	 */
	public void setMgMbwebUrl(String mgMbwebUrl) {
		this.mgMbwebUrl = mgMbwebUrl;
	}

	/**
	 * @return mgTargetKbn
	 */
	@Column("mg_target_kbn")
	public String getMgTargetKbn() {
		return mgTargetKbn;
	}

	/**
	 * @param mgTargetKbn 設定する mgTargetKbn
	 */
	public void setMgTargetKbn(String mgTargetKbn) {
		this.mgTargetKbn = mgTargetKbn;
	}

	/**
	 * @return mgTargetKokbn
	 */
	@Column("mg_target_kokbn")
	public String getMgTargetKokbn() {
		return mgTargetKokbn;
	}

	/**
	 * @param mgTargetKokbn 設定する mgTargetKokbn
	 */
	public void setMgTargetKokbn(String mgTargetKokbn) {
		this.mgTargetKokbn = mgTargetKokbn;
	}

	/**
	 * @return mgTargetTadd
	 */
	@Column("mg_target_tadd")
	public String getMgTargetTadd() {
		return mgTargetTadd;
	}

	/**
	 * @param mgTargetTadd 設定する mgTargetTadd
	 */
	public void setMgTargetTadd(String mgTargetTadd) {
		this.mgTargetTadd = mgTargetTadd;
	}

	/**
	 * @return mgTargetSex
	 */
	@Column("mg_target_sex")
	public String getMgTargetSex() {
		return mgTargetSex;
	}

	/**
	 * @param mgTargetSex 設定する mgTargetSex
	 */
	public void setMgTargetSex(String mgTargetSex) {
		this.mgTargetSex = mgTargetSex;
	}

	/**
	 * @return mgTargetArea
	 */
	@Column("mg_target_area")
	public String getMgTargetArea() {
		return mgTargetArea;
	}

	/**
	 * @param mgTargetArea 設定する mgTargetArea
	 */
	public void setMgTargetArea(String mgTargetArea) {
		this.mgTargetArea = mgTargetArea;
	}

	/**
	 * @return mgTargetJob
	 */
	@Column("mg_target_job")
	public String getMgTargetJob() {
		return mgTargetJob;
	}

	/**
	 * @param mgTargetJob 設定する mgTargetJob
	 */
	public void setMgTargetJob(String mgTargetJob) {
		this.mgTargetJob = mgTargetJob;
	}

	/**
	 * @return mgTargetGene
	 */
	@Column("mg_target_gene")
	public String getMgTargetGene() {
		return mgTargetGene;
	}

	/**
	 * @param mgTargetGene 設定する mgTargetGene
	 */
	public void setMgTargetGene(String mgTargetGene) {
		this.mgTargetGene = mgTargetGene;
	}

	/**
	 * @return mgNote
	 */
	@Column("mg_note")
	public String getMgNote() {
		return mgNote;
	}

	/**
	 * @param mgNote 設定する mgNote
	 */
	public void setMgNote(String mgNote) {
		this.mgNote = mgNote;
	}

	/**
	 * @return mgAllSendCnt
	 */
	@Column("mg_all_send_cnt")
	public Integer getMgAllSendCnt() {
		return mgAllSendCnt;
	}

	/**
	 * @param mgAllSendCnt 設定する mgAllSendCnt
	 */
	public void setMgAllSendCnt(Integer mgAllSendCnt) {
		this.mgAllSendCnt = mgAllSendCnt;
	}

	/**
	 * @return mgDelflg
	 */
	@Column("mg_delflg")
	public boolean isMgDelflg() {
		return mgDelflg;
	}

	/**
	 * @param mgDelflg 設定する mgDelflg
	 */
	public void setMgDelflg(boolean mgDelflg) {
		this.mgDelflg = mgDelflg;
	}

	/**
	 * @return mgDelflg
	 */
	@Column("mg_rd_setup_sts")
	public String getMgRdSetupSts() {
		return mgRdSetupSts;
	}

	/**
	 * @param mgRdSetupSts 設定する mgRdSetupSts
	 */
	public void setMgRdSetupSts(String mgRdSetupSts) {
		this.mgRdSetupSts = mgRdSetupSts;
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

	public String getMgTargetAreaName() {
		return mgTargetAreaName;
	}

	public void setMgTargetAreaName(String mgTargetAreaName) {
		this.mgTargetAreaName = mgTargetAreaName;
	}

	public String getMgTargetGeneName() {
		return mgTargetGeneName;
	}

	public void setMgTargetGeneName(String mgTargetGeneName) {
		this.mgTargetGeneName = mgTargetGeneName;
	}

	public String getMgTargetJobName() {
		return mgTargetJobName;
	}

	public void setMgTargetJobName(String mgTargetJobName) {
		this.mgTargetJobName = mgTargetJobName;
	}

	public String getMgTargetKokbnName() {
		return mgTargetKokbnName;
	}

	public void setMgTargetKokbnName(String mgTargetKokbnName) {
		this.mgTargetKokbnName = mgTargetKokbnName;
	}

	public String getMgTargetSexName() {
		return mgTargetSexName;
	}

	public void setMgTargetSexName(String mgTargetSexName) {
		this.mgTargetSexName = mgTargetSexName;
	}

	public String getMgTargetTaddName() {
		return mgTargetTaddName;
	}

	public void setMgTargetTaddName(String mgTargetTaddName) {
		this.mgTargetTaddName = mgTargetTaddName;
	}

	public String getMgTargetKbnName() {
		return mgTargetKbnName;
	}

	public void setMgTargetKbnName(String mgTargetKbnName) {
		this.mgTargetKbnName = mgTargetKbnName;
	}

	public String getMgRdSetupStsName() {
		return mgRdSetupStsName;
	}

	public void setMgRdSetupStsName(String mgRdSetupStsName) {
		this.mgRdSetupStsName = mgRdSetupStsName;
	}

	public boolean isSelectFlg() {
		return selectFlg;
	}

	public void setSelectFlg(boolean selectFlg) {
		this.selectFlg = selectFlg;
	}

	/**
	 * @return mgSendGrp
	 */
	@Column("mg_send_grp")
	public boolean isMgSendGrp() {
		return mgSendGrp;
	}

	/**
	 * @param mgSendGrp 設定する mgSendGrp
	 */
	public void setMgSendGrp(boolean mgSendGrp) {
		this.mgSendGrp = mgSendGrp;
	}

	/**
	 * @return mgSubscribeFlg
	 */
	@Column("mg_subscribe_flg")
	public boolean isMgSubscribeFlg() {
		return mgSubscribeFlg;
	}

	/**
	 * @param mgSubscribeFlg 設定する mgSubscribeFlg
	 */
	public void setMgSubscribeFlg(boolean mgSubscribeFlg) {
		this.mgSubscribeFlg = mgSubscribeFlg;
	}

	/**
	 * @return mgBackGroundColor
	 */
	@Column("mg_back_ground_color")
	public String getMgBackGroundColor() {
		return mgBackGroundColor;
	}

	/**
	 * @param mgBackGroundColor 設定する mgBackGroundColor
	 */
	public void setMgBackGroundColor(String mgBackGroundColor) {
		this.mgBackGroundColor = mgBackGroundColor;
	}

	/**
	 * @return mgBoderColor
	 */
	@Column("mg_boder_color")
	public String getMgBoderColor() {
		return mgBoderColor;
	}

	/**
	 * @param mgBoderColor 設定する mgBoderColor
	 */
	public void setMgBoderColor(String mgBoderColor) {
		this.mgBoderColor = mgBoderColor;
	}

	/**
	 * @return mgCharColor
	 */
	@Column("mg_char_color")
	public String getMgCharColor() {
		return mgCharColor;
	}

	/**
	 * @param mgCharColor 設定する mgCharColor
	 */
	public void setMgCharColor(String mgCharColor) {
		this.mgCharColor = mgCharColor;
	}

	/**
	 * @return mgHtmltype
	 */
	@Column("mg_html_type")
	public String getMgHtmltype() {
		return mgHtmltype;
	}

	/**
	 * @param mgHtmltype 設定する mgHtmltype
	 */
	public void setMgHtmltype(String mgHtmltype) {
		this.mgHtmltype = mgHtmltype;
	}

	/**
	 * @return mgIAdd1
	 */
	@Column("mg_i_add1")
	public boolean isMgIAdd1() {
		return mgIAdd1;
	}

	/**
	 * @param mgIAdd1 設定する mgIAdd1
	 */
	public void setMgIAdd1(boolean mgIAdd1) {
		this.mgIAdd1 = mgIAdd1;
	}

	/**
	 * @return mgIAdd2
	 */
	@Column("mg_i_add2")
	public boolean isMgIAdd2() {
		return mgIAdd2;
	}

	/**
	 * @param mgIAdd2 設定する mgIAdd2
	 */
	public void setMgIAdd2(boolean mgIAdd2) {
		this.mgIAdd2 = mgIAdd2;
	}

	/**
	 * @return mgIAdd3
	 */
	@Column("mg_i_add3")
	public boolean isMgIAdd3() {
		return mgIAdd3;
	}

	/**
	 * @param mgIAdd3 設定する mgIAdd3
	 */
	public void setMgIAdd3(boolean mgIAdd3) {
		this.mgIAdd3 = mgIAdd3;
	}

	/**
	 * @return mgIAddCd
	 */
	@Column("mg_i_add_cd")
	public boolean isMgIAddCd() {
		return mgIAddCd;
	}

	/**
	 * @param mgIAddCd 設定する mgIAddCd
	 */
	public void setMgIAddCd(boolean mgIAddCd) {
		this.mgIAddCd = mgIAddCd;
	}

	/**
	 * @return mgIBirthday
	 */
	@Column("mg_i_birthday")
	public boolean isMgIBirthday() {
		return mgIBirthday;
	}

	/**
	 * @param mgIBirthday 設定する mgIBirthday
	 */
	public void setMgIBirthday(boolean mgIBirthday) {
		this.mgIBirthday = mgIBirthday;
	}

	/**
	 * @return mgICell_tel
	 */
	@Column("mg_i_cell_tel")
	public boolean isMgICell_tel() {
		return mgICell_tel;
	}

	/**
	 * @param mgICell_tel 設定する mgICell_tel
	 */
	public void setMgICell_tel(boolean mgICell_tel) {
		this.mgICell_tel = mgICell_tel;
	}

	/**
	 * @return mgIJob
	 */
	@Column("mg_i_job")
	public boolean isMgIJob() {
		return mgIJob;
	}

	/**
	 * @param mgIJob 設定する mgIJob
	 */
	public void setMgIJob(boolean mgIJob) {
		this.mgIJob = mgIJob;
	}

	/**
	 * @return mgIMailaddress
	 */
	@Column("mg_i_mailaddress")
	public boolean isMgIMailaddress() {
		return mgIMailaddress;
	}

	/**
	 * @param mgIMailaddress 設定する mgIMailaddress
	 */
	public void setMgIMailaddress(boolean mgIMailaddress) {
		this.mgIMailaddress = mgIMailaddress;
	}

	/**
	 * @return mgIName
	 */
	@Column("mg_i_name")
	public boolean isMgIName() {
		return mgIName;
	}

	/**
	 * @param mgIName 設定する mgIName
	 */
	public void setMgIName(boolean mgIName) {
		this.mgIName = mgIName;
	}

	/**
	 * @return mgINote
	 */
	@Column("mg_i_note")
	public boolean isMgINote() {
		return mgINote;
	}

	/**
	 * @param mgINote 設定する mgINote
	 */
	public void setMgINote(boolean mgINote) {
		this.mgINote = mgINote;
	}

	/**
	 * @return mgISex
	 */
	@Column("mg_i_sex")
	public boolean isMgISex() {
		return mgISex;
	}

	/**
	 * @param mgISex 設定する mgISex
	 */
	public void setMgISex(boolean mgISex) {
		this.mgISex = mgISex;
	}

	/**
	 * @return mgITel
	 */
	@Column("mg_i_tel")
	public boolean isMgITel() {
		return mgITel;
	}

	/**
	 * @param mgITel 設定する mgITel
	 */
	public void setMgITel(boolean mgITel) {
		this.mgITel = mgITel;
	}

	/**
	 * @return mgLinkText
	 */
	@Column("mg_link_text")
	public String getMgLinkText() {
		return mgLinkText;
	}

	/**
	 * @param mgLinkText 設定する mgLinkText
	 */
	public void setMgLinkText(String mgLinkText) {
		this.mgLinkText = mgLinkText;
	}

	/**
	 * @return updUserName
	 */
	public String getUpdUserName() {
		return updUserName;
	}

	/**
	 * @param updUserName 設定する updUserName
	 */
	public void setUpdUserName(String updUserName) {
		this.updUserName = updUserName;
	}

	/**
	 * @return mgEmpQuiLinkText
	 */
	@Column("mg_emp_qui_link_text")
	public String getMgEmpQuiLinkText() {
		return mgEmpQuiLinkText;
	}

	/**
	 * @param mgEmpQuiLinkText 設定する mgEmpQuiLinkText
	 */
	public void setMgEmpQuiLinkText(String mgEmpQuiLinkText) {
		this.mgEmpQuiLinkText = mgEmpQuiLinkText;
	}

	/**
	 * @return mgEmpRegLinkText
	 */
	@Column("mg_emp_reg_link_text")
	public String getMgEmpRegLinkText() {
		return mgEmpRegLinkText;
	}

	/**
	 * @param mgEmpRegLinkText 設定する mgEmpRegLinkText
	 */
	public void setMgEmpRegLinkText(String mgEmpRegLinkText) {
		this.mgEmpRegLinkText = mgEmpRegLinkText;
	}

	/**
	 * @return mgKyaKanriGrpCd
	 */
	public Integer getMgKyaKanriGrpCd() {
		return mgKyaKanriGrpCd;
	}

	/**
	 * @param mgKyaKanriGrpCd 設定する mgKyaKanriGrpCd
	 */
	public void setMgKyaKanriGrpCd(Integer mgKyaKanriGrpCd) {
		this.mgKyaKanriGrpCd = mgKyaKanriGrpCd;
	}

	/**
	 * @return mgCostmCouponSend
	 */
	public boolean isMgCostmCouponSend() {
		return mgCostmCouponSend;
	}

	/**
	 * @param mgCostmCouponSend 設定する mgCostmCouponSend
	 */
	public void setMgCostmCouponSend(boolean mgCostmCouponSend) {
		this.mgCostmCouponSend = mgCostmCouponSend;
	}

	/**
	 * @return mgCouponHtml
	 */
	public String getMgCouponHtml() {
		return mgCouponHtml;
	}

	/**
	 * @param mgCouponHtml 設定する mgCouponHtml
	 */
	public void setMgCouponHtml(String mgCouponHtml) {
		this.mgCouponHtml = mgCouponHtml;
	}

	/**
	 * @return mgCouponLimitDateFrom
	 */
	public Timestamp getMgCouponLimitDateFrom() {
		return mgCouponLimitDateFrom;
	}

	/**
	 * @param mgCouponLimitDateFrom 設定する mgCouponLimitDateFrom
	 */
	public void setMgCouponLimitDateFrom(Timestamp mgCouponLimitDateFrom) {
		this.mgCouponLimitDateFrom = mgCouponLimitDateFrom;
	}

	/**
	 * @return mgCouponLimitDateTo
	 */
	public Timestamp getMgCouponLimitDateTo() {
		return mgCouponLimitDateTo;
	}

	/**
	 * @param mgCouponLimitDateTo 設定する mgCouponLimitDateTo
	 */
	public void setMgCouponLimitDateTo(Timestamp mgCouponLimitDateTo) {
		this.mgCouponLimitDateTo = mgCouponLimitDateTo;
	}

	/**
	 * @return mgCouponNoLimit
	 */
	public boolean isMgCouponNoLimit() {
		return mgCouponNoLimit;
	}

	/**
	 * @param mgCouponNoLimit 設定する mgCouponNoLimit
	 */
	public void setMgCouponNoLimit(boolean mgCouponNoLimit) {
		this.mgCouponNoLimit = mgCouponNoLimit;
	}

	/**
	 * @return mgCouponUse
	 */
	public boolean isMgCouponUse() {
		return mgCouponUse;
	}

	/**
	 * @param mgCouponUse 設定する mgCouponUse
	 */
	public void setMgCouponUse(boolean mgCouponUse) {
		this.mgCouponUse = mgCouponUse;
	}

	/**
	 * @return mgTargetKeyword
	 */
	public String getMgTargetKeyword() {
		return mgTargetKeyword;
	}

	/**
	 * @param mgTargetKeyword 設定する mgTargetKeyword
	 */
	public void setMgTargetKeyword(String mgTargetKeyword) {
		this.mgTargetKeyword = mgTargetKeyword;
	}

	/**
	 * @return mgTargetKeywordAndOr
	 */
	public String getMgTargetKeywordAndOr() {
		return mgTargetKeywordAndOr;
	}

	/**
	 * @param mgTargetKeywordAndOr 設定する mgTargetKeywordAndOr
	 */
	public void setMgTargetKeywordAndOr(String mgTargetKeywordAndOr) {
		this.mgTargetKeywordAndOr = mgTargetKeywordAndOr;
	}

	/**
	 * @return mgIPostNo
	 */
	@Column("mg_i_post_no")
	public boolean isMgIPostNo() {
		return mgIPostNo;
	}

	/**
	 * @param mgIPostNo 設定する mgIPostNo
	 */
	public void setMgIPostNo(boolean mgIPostNo) {
		this.mgIPostNo = mgIPostNo;
	}


}
