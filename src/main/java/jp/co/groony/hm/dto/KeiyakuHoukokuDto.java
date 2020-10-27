/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 契約報告テーブルDTO
 *
 * @author ootsubo
 *
 */
@Bean(table="keiyaku_houkoku")
public class KeiyakuHoukokuDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 374232579175071229L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 契約報告コード
	 */
	private Integer khCd;

	/**
	 * 担当者コード
	 */
	private String taEigyoCd;

	/**
	 * 担当者名
	 */
	private String taEigyoName;

	/**
	 * 契約日
	 */
	private Timestamp khKeiyakuDate;

	/**
	 * 支払日
	 */
	private Timestamp khShihaDate;

	/**
	 * 請求書の宛名
	 */
	private String khSeikyuMei;

	/**
	 * 日割金額
	 */
	private Integer khHiwariKin;

	/**
	 * 利用開始日
	 */
	private Timestamp khRiyouDate;

	/**
	 * 支払形態
	 */
	private String khShiharaiKbn;

	/**
	 * 請求先住所
	 */
	private String khSeikyuAddress;

	/**
	 * 合計金額
	 */
	private Integer khGoukeiKin;

	/**
	 * 備考
	 */
	private String khBikou;

	/**
	 * 状態
	 */
	private String khStat;

	/**
	 * 作業種別
	 */
	private String khSyubetu;

	/**
	 * 作業者確認
	 */
	private boolean khSagyoKakunin;

	/**
	 * 経理確認
	 */
	private boolean khKeiriKakunin;

	/**
	 * 処理済日付
	 */
	private Timestamp khSyoriDate;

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
	 * 編集が行われたことを示すフラグ
	 */
	private boolean khEditedFlg;

	/**
	 * アプリケーション利用アカウント数
	 */
	private Integer coAppAccunt;

	/**
	 * メールBOXサイズ
	 */
	private Integer coMailBoxSize;

	/**
	 * メールアプリケーション数(アカウント数)
	 */
	private Integer coMailAppCnt;

	/**
	 * メールフォルダ数
	 */
	//private Integer coMailFolderCnt;

	/**
	 * グループ
	 */
	private boolean coAppGroup;

	/**
	 * メルマガサービス購入数
	 */
	private Integer coMgKounyuCnt;

	/**
	 * その契約時でのメルマガサービス総購入数
	 */
	private Integer coMgLatestTotal;

	/**
	 * メルマガサービス購入数(編集前)
	 */
	private Integer exCoMgKounyuCnt;

	/**
	 * メルマガ毎月配信追加数
	 */
	private Integer coMgMonthlyAddCnt;

	/**
	 * 顧客管理レコード数
	 */
	private Integer coKokyakuRecordCnt;

	/**
	 * 店舗数
	 */
	private Integer coTenpoCnt;

	/**
	 * POS端末数
	 */
	private Integer coPosTermCnt;

	/**
	 * POS区分
	 */
	private String coPosKbn;

	/**
	 * バッチ処理状況
	 */
	private String khBatchStat;

	/**
	 * 月次処理済みフラグ
	 */
	private boolean khMonthlyFlg;

	/**
	 * 契約通知メール送信フラグ
	 */
	private boolean khMailSendFlg;

	/**
	 * 契約種別
	 */
	private String khKeiyakuSyubetu;

	/**
	 * 他社連携レセコンコード
	 */
	private String outsideRezeptCd;

	/**
	 * 他社連携レセコンOCR有無
	 */
	private boolean outsideOcrFlg;
/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/
	/**
	 * 会社名
	 */
	private String coSyaMei;

	/**
	 * 状態名称
	 */
	private String khStatName;

	/**
	 * 作業種別名称
	 */
	private String khSyubetuName;

	/**
	 * 削除フラグ
	 */
	private boolean delflg;

	/**
	 * 支払区分名称
	 */
	private String khShiharaiKbnName;

	/**
	 * 備考(一覧表示用)
	 */
	private String khBikouDisp;

	/**
	 * アプリケーション利用アカウント数(汎用ItemName)
	 */
	private String coAppAccuntName;

	/**
	 * メールBOXサイズ(汎用ItemName)
	 */
	private String coMailBoxSizeName;

	/**
	 * メールアプリケーション数(汎用ItemName)
	 */
	private String coMailAppCntName;

	/**
	 * メールフォルダ数(汎用ItemName)
	 */
	private String coMailFolderCntName;

	/**
	 * グループ(有り：無し)
	 */
	private String coAppGroupName;

	/**
	 * 顧客管理レコード数(汎用ItemName)
	 */
	private String coKokyakuRecordCntName;

	/**
	 * バッチ処理状況
	 */
	private String khBatchStatName;

/*----------------------------------------------*/
/* プロパティ									*/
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
	 * @return khCd
	 */
	@Column("kh_cd")
	public Integer getKhCd() {
		return khCd;
	}

	/**
	 * @param khCd 設定する khCd
	 */
	public void setKhCd(Integer khCd) {
		this.khCd = khCd;
	}

	/**
	 * @return khKeiyakuDate
	 */
	@Column("kh_keiyaku_date")
	public Timestamp getKhKeiyakuDate() {
		return khKeiyakuDate;
	}

	/**
	 * @param khKeiyakuDate 設定する khKeiyakuDate
	 */
	public void setKhKeiyakuDate(Timestamp khKeiyakuDate) {
		this.khKeiyakuDate = khKeiyakuDate;
	}

	/**
	 * @return khShihaDate
	 */
	@Column("kh_shiha_date")
	public Timestamp getKhShihaDate() {
		return khShihaDate;
	}

	/**
	 * @param khShihaDate 設定する khShihaDate
	 */
	public void setKhShihaDate(Timestamp khShihaDate) {
		this.khShihaDate = khShihaDate;
	}

	/**
	 * @return khSeikyuMei
	 */
	@Column("kh_seikyu_mei")
	public String getKhSeikyuMei() {
		return khSeikyuMei;
	}

	/**
	 * @param khSeikyuMei 設定する khSeikyuMei
	 */
	public void setKhSeikyuMei(String khSeikyuMei) {
		this.khSeikyuMei = khSeikyuMei;
	}

	/**
	 * @return khHiwariKin
	 */
	@Column("kh_hiwari_kin")
	public Integer getKhHiwariKin() {
		return khHiwariKin;
	}

	/**
	 * @param khHiwariKin 設定する khHiwariKin
	 */
	public void setKhHiwariKin(Integer khHiwariKin) {
		this.khHiwariKin = khHiwariKin;
	}

	/**
	 * @return khRiyouDate
	 */
	@Column("kh_riyou_date")
	public Timestamp getKhRiyouDate() {
		return khRiyouDate;
	}

	/**
	 * @param khRiyouDate 設定する khRiyouDate
	 */
	public void setKhRiyouDate(Timestamp khRiyouDate) {
		this.khRiyouDate = khRiyouDate;
	}

	/**
	 * @return khShiharaiKbn
	 */
	@Column("kh_shiharai_kbn")
	public String getKhShiharaiKbn() {
		return khShiharaiKbn;
	}

	/**
	 * @param khShiharaiKbn 設定する khShiharaiKbn
	 */
	public void setKhShiharaiKbn(String khShiharaiKbn) {
		this.khShiharaiKbn = khShiharaiKbn;
	}

	/**
	 * @return khSeikyuAddress
	 */
	@Column("kh_seikyu_address")
	public String getKhSeikyuAddress() {
		return khSeikyuAddress;
	}

	/**
	 * @param khSeikyuAddress 設定する khSeikyuAddress
	 */
	public void setKhSeikyuAddress(String khSeikyuAddress) {
		this.khSeikyuAddress = khSeikyuAddress;
	}

	/**
	 * @return khGoukeiKin
	 */
	@Column("kh_goukei_kin")
	public Integer getKhGoukeiKin() {
		return khGoukeiKin;
	}

	/**
	 * @param khGoukeiKin 設定する khGoukeiKin
	 */
	public void setKhGoukeiKin(Integer khGoukeiKin) {
		this.khGoukeiKin = khGoukeiKin;
	}

	/**
	 * @return khBikou
	 */
	@Column("kh_bikou")
	public String getKhBikou() {
		return khBikou;
	}

	/**
	 * @param khBikou 設定する khBikou
	 */
	public void setKhBikou(String khBikou) {
		this.khBikou = khBikou;
	}

	/**
	 * @return khStat
	 */
	@Column("kh_stat")
	public String getKhStat() {
		return khStat;
	}

	/**
	 * @param khStat 設定する khStat
	 */
	public void setKhStat(String khStat) {
		this.khStat = khStat;
	}

	/**
	 * @return khSyubetu
	 */
	@Column("kh_syubetu")
	public String getKhSyubetu() {
		return khSyubetu;
	}

	/**
	 * @param khSyubetu 設定する khSyubetu
	 */
	public void setKhSyubetu(String khSyubetu) {
		this.khSyubetu = khSyubetu;
	}

	/**
	 * @return khSagyoKakunin
	 */
	@Column("kh_sagyo_kakunin")
	public boolean isKhSagyoKakunin() {
		return khSagyoKakunin;
	}

	/**
	 * @param khSagyoKakunin 設定する khSagyoKakunin
	 */
	public void setKhSagyoKakunin(boolean khSagyoKakunin) {
		this.khSagyoKakunin = khSagyoKakunin;
	}

	/**
	 * @return khKeiriKakunin
	 */
	@Column("kh_keiri_kakunin")
	public boolean isKhKeiriKakunin() {
		return khKeiriKakunin;
	}

	/**
	 * @param khKeiriKakunin 設定する khKeiriKakunin
	 */
	public void setKhKeiriKakunin(boolean khKeiriKakunin) {
		this.khKeiriKakunin = khKeiriKakunin;
	}

	/**
	 * @return khSyoriDate
	 */
	@Column("kh_syori_date")
	public Timestamp getKhSyoriDate() {
		return khSyoriDate;
	}

	/**
	 * @param khSyoriDate 設定する khSyoriDate
	 */
	public void setKhSyoriDate(Timestamp khSyoriDate) {
		this.khSyoriDate = khSyoriDate;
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
	 * @return coSyaMei
	 */
	@Column("co_sya_mei")
	public String getCoSyaMei() {
		return coSyaMei;
	}

	/**
	 * @param coSyaMei 設定する coSyaMei
	 */
	public void setCoSyaMei(String coSyaMei) {
		this.coSyaMei = coSyaMei;
	}

	/**
	 * @return delflg
	 */
	public boolean isDelflg() {
		return delflg;
	}

	/**
	 * @param delflg 設定する delflg
	 */
	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	/**
	 * @return khStatName
	 */
	public String getKhStatName() {
		return khStatName;
	}

	/**
	 * @param khStatName 設定する khStatName
	 */
	public void setKhStatName(String khStatName) {
		this.khStatName = khStatName;
	}

	/**
	 * @return khSyubetuName
	 */
	public String getKhSyubetuName() {
		return khSyubetuName;
	}

	/**
	 * @param khSyubetuName 設定する khSyubetuName
	 */
	public void setKhSyubetuName(String khSyubetuName) {
		this.khSyubetuName = khSyubetuName;
	}

	/**
	 * @return taEigyoCd
	 */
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
	 * @return taEigyoName
	 */
	public String getTaEigyoName() {
		return taEigyoName;
	}

	/**
	 * @param taEigyoName 設定する taEigyoName
	 */
	public void setTaEigyoName(String taEigyoName) {
		this.taEigyoName = taEigyoName;
	}

	/**
	 * @return khShiharaiKbnName
	 */
	public String getKhShiharaiKbnName() {
		return khShiharaiKbnName;
	}

	/**
	 * @param khShiharaiKbnName 設定する khShiharaiKbnName
	 */
	public void setKhShiharaiKbnName(String khShiharaiKbnName) {
		this.khShiharaiKbnName = khShiharaiKbnName;
	}

	/**
	 * @return khBikouDisp
	 */
	public String getKhBikouDisp() {
		return khBikouDisp;
	}

	/**
	 * @param khBikouDisp 設定する khBikouDisp
	 */
	public void setKhBikouDisp(String khBikouDisp) {
		this.khBikouDisp = khBikouDisp;
	}

	/**
	 * @return khEditedFlg
	 */
	@Column("kh_edited_flg")
	public boolean isKhEditedFlg() {
		return khEditedFlg;
	}

	/**
	 * @param khEditedFlg 設定する khEditedFlg
	 */
	public void setKhEditedFlg(boolean khEditedFlg) {
		this.khEditedFlg = khEditedFlg;
	}

	/**
	 * @return coAppAccunt
	 */
	@Column("co_app_accunt")
	public Integer getCoAppAccunt() {
		return coAppAccunt;
	}

	/**
	 * @param coAppAccunt 設定する coAppAccunt
	 */
	public void setCoAppAccunt(Integer coAppAccunt) {
		this.coAppAccunt = coAppAccunt;
	}

	/**
	 * @return coAppGroup
	 */
	@Column("co_app_group")
	public boolean isCoAppGroup() {
		return coAppGroup;
	}

	/**
	 * @param coAppGroup 設定する coAppGroup
	 */
	public void setCoAppGroup(boolean coAppGroup) {
		this.coAppGroup = coAppGroup;
	}

	/**
	 * @return coMgKounyuCnt
	 */
	@Column("co_mg_kounyu_cnt")
	public Integer getCoMgKounyuCnt() {
		return coMgKounyuCnt;
	}

	/**
	 * @param coMgKounyuCnt 設定する coMgKounyuCnt
	 */
	public void setCoMgKounyuCnt(Integer coMgKounyuCnt) {
		this.coMgKounyuCnt = coMgKounyuCnt;
	}

	/**
	 * @return coKokyakuRecordCnt
	 */
	@Column("co_kokyaku_record_cnt")
	public Integer getCoKokyakuRecordCnt() {
		return coKokyakuRecordCnt;
	}

	/**
	 * @param coKokyakuRecordCnt 設定する coKokyakuRecordCnt
	 */
	public void setCoKokyakuRecordCnt(Integer coKokyakuRecordCnt) {
		this.coKokyakuRecordCnt = coKokyakuRecordCnt;
	}

	/**
	 * @return coMailAppCnt
	 */
	@Column("co_mail_app_cnt")
	public Integer getCoMailAppCnt() {
		return coMailAppCnt;
	}

	/**
	 * @param coMailAppCnt 設定する coMailAppCnt
	 */
	public void setCoMailAppCnt(Integer coMailAppCnt) {
		this.coMailAppCnt = coMailAppCnt;
	}

	/**
	 * @return coMailBoxSize
	 */
	@Column("co_mail_box_size")
	public Integer getCoMailBoxSize() {
		return coMailBoxSize;
	}

	/**
	 * @param coMailBoxSize 設定する coMailBoxSize
	 */
	public void setCoMailBoxSize(Integer coMailBoxSize) {
		this.coMailBoxSize = coMailBoxSize;
	}

	/**
	 * @return coMailFolderCnt
	 */
	/*
	@Column("co_mail_folder_cnt")
	public Integer getCoMailFolderCnt() {
		return coMailFolderCnt;
	}
	*/
	/**
	 * @param coMailFolderCnt 設定する coMailFolderCnt
	 */
	/*
	public void setCoMailFolderCnt(Integer coMailFolderCnt) {
		this.coMailFolderCnt = coMailFolderCnt;
	}
	*/
	/**
	 * @return coAppAccuntName
	 */
	public String getCoAppAccuntName() {
		return coAppAccuntName;
	}

	/**
	 * @param coAppAccuntName 設定する coAppAccuntName
	 */
	public void setCoAppAccuntName(String coAppAccuntName) {
		this.coAppAccuntName = coAppAccuntName;
	}

	/**
	 * @return coAppGroupName
	 */
	public String getCoAppGroupName() {
		return coAppGroupName;
	}

	/**
	 * @param coAppGroupName 設定する coAppGroupName
	 */
	public void setCoAppGroupName(String coAppGroupName) {
		this.coAppGroupName = coAppGroupName;
	}

	/**
	 * @return coKokyakuRecordCntName
	 */
	public String getCoKokyakuRecordCntName() {
		return coKokyakuRecordCntName;
	}

	/**
	 * @param coKokyakuRecordCntName 設定する coKokyakuRecordCntName
	 */
	public void setCoKokyakuRecordCntName(String coKokyakuRecordCntName) {
		this.coKokyakuRecordCntName = coKokyakuRecordCntName;
	}

	/**
	 * @return coMailAppCntName
	 */
	public String getCoMailAppCntName() {
		return coMailAppCntName;
	}

	/**
	 * @param coMailAppCntName 設定する coMailAppCntName
	 */
	public void setCoMailAppCntName(String coMailAppCntName) {
		this.coMailAppCntName = coMailAppCntName;
	}

	/**
	 * @return coMailBoxSizeName
	 */
	public String getCoMailBoxSizeName() {
		return coMailBoxSizeName;
	}

	/**
	 * @param coMailBoxSizeName 設定する coMailBoxSizeName
	 */
	public void setCoMailBoxSizeName(String coMailBoxSizeName) {
		this.coMailBoxSizeName = coMailBoxSizeName;
	}

	/**
	 * @return coMailFolderCntName
	 */
	public String getCoMailFolderCntName() {
		return coMailFolderCntName;
	}

	/**
	 * @param coMailFolderCntName 設定する coMailFolderCntName
	 */
	public void setCoMailFolderCntName(String coMailFolderCntName) {
		this.coMailFolderCntName = coMailFolderCntName;
	}

	/**
	 * @return exCoMgKounyuCnt
	 */
	@Column("ex_co_mg_kounyu_cnt")
	public Integer getExCoMgKounyuCnt() {
		return exCoMgKounyuCnt;
	}

	/**
	 * @param exCoMgKounyuCnt 設定する exCoMgKounyuCnt
	 */
	public void setExCoMgKounyuCnt(Integer exCoMgKounyuCnt) {
		this.exCoMgKounyuCnt = exCoMgKounyuCnt;
	}

	/**
	 * @return khBatchStat
	 */
	@Column("kh_batch_stat")
	public String getKhBatchStat() {
		return khBatchStat;
	}

	/**
	 * @param khBatchStat 設定する khBatchStat
	 */
	public void setKhBatchStat(String khBatchStat) {
		this.khBatchStat = khBatchStat;
	}

	/**
	 * @return khBatchStatName
	 */
	public String getKhBatchStatName() {
		return khBatchStatName;
	}

	/**
	 * @param khBatchStatName 設定する khBatchStatName
	 */
	public void setKhBatchStatName(String khBatchStatName) {
		this.khBatchStatName = khBatchStatName;
	}

	/**
	 * @return coMgLatestTotal
	 */
	@Column("co_mg_latest_total")
	public Integer getCoMgLatestTotal() {
		return coMgLatestTotal;
	}

	/**
	 * @param coMgLatestTotal 設定する coMgLatestTotal
	 */
	public void setCoMgLatestTotal(Integer coMgLatestTotal) {
		this.coMgLatestTotal = coMgLatestTotal;
	}

	/**
	 * @return khMonthlyFlg
	 */
	public boolean isKhMonthlyFlg() {
		return khMonthlyFlg;
	}

	/**
	 * @param khMonthlyFlg 設定する khMonthlyFlg
	 */
	public void setKhMonthlyFlg(boolean khMonthlyFlg) {
		this.khMonthlyFlg = khMonthlyFlg;
	}

	/**
	 * @return coMgMonthlyAddCnt
	 */
	public Integer getCoMgMonthlyAddCnt() {
		return coMgMonthlyAddCnt;
	}

	/**
	 * @param coMgMonthlyAddCnt 設定する coMgMonthlyAddCnt
	 */
	public void setCoMgMonthlyAddCnt(Integer coMgMonthlyAddCnt) {
		this.coMgMonthlyAddCnt = coMgMonthlyAddCnt;
	}

	/**
	 * @return coPosTermCnt
	 */
	public Integer getCoPosTermCnt() {
		return coPosTermCnt;
	}

	/**
	 * @param coPosTermCnt 設定する coPosTermCnt
	 */
	public void setCoPosTermCnt(Integer coPosTermCnt) {
		this.coPosTermCnt = coPosTermCnt;
	}

	/**
	 * @return coTenpoCnt
	 */
	public Integer getCoTenpoCnt() {
		return coTenpoCnt;
	}

	/**
	 * @param coTenpoCnt 設定する coTenpoCnt
	 */
	public void setCoTenpoCnt(Integer coTenpoCnt) {
		this.coTenpoCnt = coTenpoCnt;
	}

	/**
	 * @return coPosKbn
	 */
	@Column("co_pos_kbn")
	public String getCoPosKbn() {
		return coPosKbn;
	}

	/**
	 * @param coPosKbn セットする coPosKbn
	 */
	public void setCoPosKbn(String coPosKbn) {
		this.coPosKbn = coPosKbn;
	}

	/**
	 * @return khMailSendFlg
	 */
	@Column("kh_mail_send_flg")
	public boolean isKhMailSendFlg() {
		return khMailSendFlg;
	}

	/**
	 * @param khMailSendFlg セットする khMailSendFlg
	 */
	public void setKhMailSendFlg(boolean khMailSendFlg) {
		this.khMailSendFlg = khMailSendFlg;
	}

	/**
	 * @return khKeiyakuSyubetu
	 */
	@Column("kh_keiyaku_syubetu")
	public String getKhKeiyakuSyubetu() {
		return khKeiyakuSyubetu;
	}

	/**
	 * @param khKeiyakuSyubetu セットする khKeiyakuSyubetu
	 */
	public void setKhKeiyakuSyubetu(String khKeiyakuSyubetu) {
		this.khKeiyakuSyubetu = khKeiyakuSyubetu;
	}

	public String getOutsideRezeptCd() {
		return outsideRezeptCd;
	}

	public void setOutsideRezeptCd(String outsideRezeptCd) {
		this.outsideRezeptCd = outsideRezeptCd;
	}

	public boolean isOutsideOcrFlg() {
		return outsideOcrFlg;
	}

	public void setOutsideOcrFlg(boolean outsideOcrFlg) {
		this.outsideOcrFlg = outsideOcrFlg;
	}



}
