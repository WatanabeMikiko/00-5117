/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

/**
 * ajaxでの戻り値に使用
 * （本家のKokyakuDtoを戻すとIllegalArgumentExceptionがでたため）
 * 
 * @author ikemoto
 * 
 */
public class SimpleKokyakuDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -587414074391341793L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/	
	/**
	 * 
	 */
	private Integer kokyakuCd;

	/**
	 * 
	 */
	private Integer companyCd;

	/**
	 * 
	 */
	private String kyaName;

	/**
	 * 2010/07/20 ikemoto 企業でのグループ会社名表示用
	 */
	private String kyaNameGrp;

	/**
	 * 
	 */
	private String kyaMailAddress;

	/**
	 * 
	 */
	private boolean mgFlg;
	
	/**
	 * アンケート通知フラグ
	 */
	private boolean enqFlg;

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/	

	
	/**
	 * 顧客名null排除（表示用）
	 */
	private String kyaNameDsp;
	/**
	 * 顧客名（表示用）
	 */
	private String kyaCutNameDsp;
	/**
	 * 郵便番号（表示用）
	 */
	private String kyaPostNo; 
	/**
	 * 都道府県（表示用）
	 */
	private String kyaAddDsp;
	/**
	 * 住所（表示用）
	 */
	private String kyaAddressDsp;
	/**
	 * 文字カットした住所（表示用）
	 */
	private String kyaCutAddressDsp;
	/**
	 * 文字カットしたメルアド（表示用）
	 */
	private String kyaCutMailAddressDsp;
	/**
	 * 勤務先郵便番号（表示用）
	 */
	private String kyaKinmuSakiPostDsp;
	/**
	 * 勤務先都道府県（表示用）
	 */
	private String kyakinmuSakiAddCdDsp;
	/**
	 * 勤務先住所（表示用）
	 */
	private String kyaKinmuSakiAddDsp;
	/**
	 * 文字カットした勤務先住所（表示用）
	 */
	private String kyaCutKinmuSakiAddDsp;
	/**
	 * 勤務先電話番号（表示用）
	 */
	private String kyaKinmuSakiTelDsp;
	/**
	 * 電話番号（表示用）
	 */
	private String kyaTelDsp;
	/**
	 * 電話番号表示フラグ
	 */
	private boolean kyaTelDspFlg;
	/**
	 * 携帯電話番号（表示用）
	 */
	private String kyaMTelDsp;
	/**
	 * FAX番号（表示用）
	 */
	private String kyaFaxDsp;
	/**
	 * 当社担当名（表示用）
	 */
	private String haUserName;
	/**
	 * 文字カットした担当者（表示用）
	 */
	private String kyaCutHaUserNameDsp;
	/**
	 * 性別（表示用）
	 */
	private String kyaSexDsp;
	/**
	 * 血液型（表示用）
	 */
	private String kyaBtypeDsp;
	/**
	 * 職業（表示用）
	 */
	private String kyaSyokugyoDsp;
	/**
	 * 業種（表示用）
	 */
	private String kyaGyosyuDsp;
	/**
	 * アドレス区分名（表示用）
	 */
	private String makKbnDsp;
	/**
	 * メールグループ名（表示用）
	 */
	private String mailGrpMaiDsp;
	/**
	 * 担当者電話番号（表示用）
	 */
	private String kyaTanTelDsp;
	/**
	 * 担当者携帯電話番号（表示用）
	 */
	private String kyaTanMTelDsp;
	/**
	 * 担当者性別（表示用）
	 */
	private String kyaTanSexDsp;
	/**
	 * 決裁者電話番号（表示用）
	 */
	private String kyaKetTelDsp;
	/**
	 * 決裁者携帯電話番号（表示用）
	 */
	private String kyaKetMTelDsp;
	/**
	 * 決裁者性別（表示用）
	 */
	private String kyaKetSexDsp;
	/**
	 * 代表者電話番号（表示用）
	 */
	private String kyaDaiTelDsp;
	/**
	 * 代表者携帯電話番号（表示用）
	 */
	private String kyaDaiMTelDsp;
	/**
	 * 代表者性別（表示用）
	 */
	private String kyaDaiSexDsp;
	/**
	 * 年代（表示用）
	 */
	private String kyaNendaiDsp;
	/**
	 * 削除チェックボックスの入力値
	 */
	private boolean delflg;
	
	/**
	 * 個人・企業判断フラグ
	 * false:個人　true:企業
	 */
	private boolean kigyouFlg;
	
	/**
	 * 顧客区分(表示用)
	 */
	private String kyaKbnDsp;
	/**
	 * アンケート送信ステータス名称（表示用）
	 */
	private String kyaSecSendStatusName;
	
	/**
	 * 顧客情報インポート時のエラーを示すフラグ
	 */
	private boolean importError;

	/**
	 * @return companyCd
	 */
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
	 * @return haUserName
	 */
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 * @param haUserName 設定する haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	/**
	 * @return importError
	 */
	public boolean isImportError() {
		return importError;
	}

	/**
	 * @param importError 設定する importError
	 */
	public void setImportError(boolean importError) {
		this.importError = importError;
	}

	/**
	 * @return kigyouFlg
	 */
	public boolean isKigyouFlg() {
		return kigyouFlg;
	}

	/**
	 * @param kigyouFlg 設定する kigyouFlg
	 */
	public void setKigyouFlg(boolean kigyouFlg) {
		this.kigyouFlg = kigyouFlg;
	}

	/**
	 * @return kokyakuCd
	 */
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
	 * @return kyaAddDsp
	 */
	public String getKyaAddDsp() {
		return kyaAddDsp;
	}

	/**
	 * @param kyaAddDsp 設定する kyaAddDsp
	 */
	public void setKyaAddDsp(String kyaAddDsp) {
		this.kyaAddDsp = kyaAddDsp;
	}

	/**
	 * @return kyaAddressDsp
	 */
	public String getKyaAddressDsp() {
		return kyaAddressDsp;
	}

	/**
	 * @param kyaAddressDsp 設定する kyaAddressDsp
	 */
	public void setKyaAddressDsp(String kyaAddressDsp) {
		this.kyaAddressDsp = kyaAddressDsp;
	}

	/**
	 * @return kyaBtypeDsp
	 */
	public String getKyaBtypeDsp() {
		return kyaBtypeDsp;
	}

	/**
	 * @param kyaBtypeDsp 設定する kyaBtypeDsp
	 */
	public void setKyaBtypeDsp(String kyaBtypeDsp) {
		this.kyaBtypeDsp = kyaBtypeDsp;
	}

	/**
	 * @return kyaCutAddressDsp
	 */
	public String getKyaCutAddressDsp() {
		return kyaCutAddressDsp;
	}

	/**
	 * @param kyaCutAddressDsp 設定する kyaCutAddressDsp
	 */
	public void setKyaCutAddressDsp(String kyaCutAddressDsp) {
		this.kyaCutAddressDsp = kyaCutAddressDsp;
	}

	/**
	 * @return kyaCutHaUserNameDsp
	 */
	public String getKyaCutHaUserNameDsp() {
		return kyaCutHaUserNameDsp;
	}

	/**
	 * @param kyaCutHaUserNameDsp 設定する kyaCutHaUserNameDsp
	 */
	public void setKyaCutHaUserNameDsp(String kyaCutHaUserNameDsp) {
		this.kyaCutHaUserNameDsp = kyaCutHaUserNameDsp;
	}

	/**
	 * @return kyaCutKinmuSakiAddDsp
	 */
	public String getKyaCutKinmuSakiAddDsp() {
		return kyaCutKinmuSakiAddDsp;
	}

	/**
	 * @param kyaCutKinmuSakiAddDsp 設定する kyaCutKinmuSakiAddDsp
	 */
	public void setKyaCutKinmuSakiAddDsp(String kyaCutKinmuSakiAddDsp) {
		this.kyaCutKinmuSakiAddDsp = kyaCutKinmuSakiAddDsp;
	}

	/**
	 * @return kyaCutMailAddressDsp
	 */
	public String getKyaCutMailAddressDsp() {
		return kyaCutMailAddressDsp;
	}

	/**
	 * @param kyaCutMailAddressDsp 設定する kyaCutMailAddressDsp
	 */
	public void setKyaCutMailAddressDsp(String kyaCutMailAddressDsp) {
		this.kyaCutMailAddressDsp = kyaCutMailAddressDsp;
	}

	/**
	 * @return kyaCutNameDsp
	 */
	public String getKyaCutNameDsp() {
		return kyaCutNameDsp;
	}

	/**
	 * @param kyaCutNameDsp 設定する kyaCutNameDsp
	 */
	public void setKyaCutNameDsp(String kyaCutNameDsp) {
		this.kyaCutNameDsp = kyaCutNameDsp;
	}

	/**
	 * @return kyaDaiMTelDsp
	 */
	public String getKyaDaiMTelDsp() {
		return kyaDaiMTelDsp;
	}

	/**
	 * @param kyaDaiMTelDsp 設定する kyaDaiMTelDsp
	 */
	public void setKyaDaiMTelDsp(String kyaDaiMTelDsp) {
		this.kyaDaiMTelDsp = kyaDaiMTelDsp;
	}

	/**
	 * @return kyaDaiSexDsp
	 */
	public String getKyaDaiSexDsp() {
		return kyaDaiSexDsp;
	}

	/**
	 * @param kyaDaiSexDsp 設定する kyaDaiSexDsp
	 */
	public void setKyaDaiSexDsp(String kyaDaiSexDsp) {
		this.kyaDaiSexDsp = kyaDaiSexDsp;
	}

	/**
	 * @return kyaDaiTelDsp
	 */
	public String getKyaDaiTelDsp() {
		return kyaDaiTelDsp;
	}

	/**
	 * @param kyaDaiTelDsp 設定する kyaDaiTelDsp
	 */
	public void setKyaDaiTelDsp(String kyaDaiTelDsp) {
		this.kyaDaiTelDsp = kyaDaiTelDsp;
	}

	/**
	 * @return kyaFaxDsp
	 */
	public String getKyaFaxDsp() {
		return kyaFaxDsp;
	}

	/**
	 * @param kyaFaxDsp 設定する kyaFaxDsp
	 */
	public void setKyaFaxDsp(String kyaFaxDsp) {
		this.kyaFaxDsp = kyaFaxDsp;
	}

	/**
	 * @return kyaGyosyuDsp
	 */
	public String getKyaGyosyuDsp() {
		return kyaGyosyuDsp;
	}

	/**
	 * @param kyaGyosyuDsp 設定する kyaGyosyuDsp
	 */
	public void setKyaGyosyuDsp(String kyaGyosyuDsp) {
		this.kyaGyosyuDsp = kyaGyosyuDsp;
	}

	/**
	 * @return kyaKbnDsp
	 */
	public String getKyaKbnDsp() {
		return kyaKbnDsp;
	}

	/**
	 * @param kyaKbnDsp 設定する kyaKbnDsp
	 */
	public void setKyaKbnDsp(String kyaKbnDsp) {
		this.kyaKbnDsp = kyaKbnDsp;
	}

	/**
	 * @return kyaKetMTelDsp
	 */
	public String getKyaKetMTelDsp() {
		return kyaKetMTelDsp;
	}

	/**
	 * @param kyaKetMTelDsp 設定する kyaKetMTelDsp
	 */
	public void setKyaKetMTelDsp(String kyaKetMTelDsp) {
		this.kyaKetMTelDsp = kyaKetMTelDsp;
	}

	/**
	 * @return kyaKetSexDsp
	 */
	public String getKyaKetSexDsp() {
		return kyaKetSexDsp;
	}

	/**
	 * @param kyaKetSexDsp 設定する kyaKetSexDsp
	 */
	public void setKyaKetSexDsp(String kyaKetSexDsp) {
		this.kyaKetSexDsp = kyaKetSexDsp;
	}

	/**
	 * @return kyaKetTelDsp
	 */
	public String getKyaKetTelDsp() {
		return kyaKetTelDsp;
	}

	/**
	 * @param kyaKetTelDsp 設定する kyaKetTelDsp
	 */
	public void setKyaKetTelDsp(String kyaKetTelDsp) {
		this.kyaKetTelDsp = kyaKetTelDsp;
	}

	/**
	 * @return kyakinmuSakiAddCdDsp
	 */
	public String getKyakinmuSakiAddCdDsp() {
		return kyakinmuSakiAddCdDsp;
	}

	/**
	 * @param kyakinmuSakiAddCdDsp 設定する kyakinmuSakiAddCdDsp
	 */
	public void setKyakinmuSakiAddCdDsp(String kyakinmuSakiAddCdDsp) {
		this.kyakinmuSakiAddCdDsp = kyakinmuSakiAddCdDsp;
	}

	/**
	 * @return kyaKinmuSakiAddDsp
	 */
	public String getKyaKinmuSakiAddDsp() {
		return kyaKinmuSakiAddDsp;
	}

	/**
	 * @param kyaKinmuSakiAddDsp 設定する kyaKinmuSakiAddDsp
	 */
	public void setKyaKinmuSakiAddDsp(String kyaKinmuSakiAddDsp) {
		this.kyaKinmuSakiAddDsp = kyaKinmuSakiAddDsp;
	}

	/**
	 * @return kyaKinmuSakiPostDsp
	 */
	public String getKyaKinmuSakiPostDsp() {
		return kyaKinmuSakiPostDsp;
	}

	/**
	 * @param kyaKinmuSakiPostDsp 設定する kyaKinmuSakiPostDsp
	 */
	public void setKyaKinmuSakiPostDsp(String kyaKinmuSakiPostDsp) {
		this.kyaKinmuSakiPostDsp = kyaKinmuSakiPostDsp;
	}

	/**
	 * @return kyaKinmuSakiTelDsp
	 */
	public String getKyaKinmuSakiTelDsp() {
		return kyaKinmuSakiTelDsp;
	}

	/**
	 * @param kyaKinmuSakiTelDsp 設定する kyaKinmuSakiTelDsp
	 */
	public void setKyaKinmuSakiTelDsp(String kyaKinmuSakiTelDsp) {
		this.kyaKinmuSakiTelDsp = kyaKinmuSakiTelDsp;
	}

	/**
	 * @return kyaMailAddress
	 */
	public String getKyaMailAddress() {
		return kyaMailAddress;
	}

	/**
	 * @param kyaMailAddress 設定する kyaMailAddress
	 */
	public void setKyaMailAddress(String kyaMailAddress) {
		this.kyaMailAddress = kyaMailAddress;
	}

	/**
	 * @return kyaMTelDsp
	 */
	public String getKyaMTelDsp() {
		return kyaMTelDsp;
	}

	/**
	 * @param kyaMTelDsp 設定する kyaMTelDsp
	 */
	public void setKyaMTelDsp(String kyaMTelDsp) {
		this.kyaMTelDsp = kyaMTelDsp;
	}

	/**
	 * @return kyaName
	 */
	public String getKyaName() {
		return kyaName;
	}

	/**
	 * @param kyaName 設定する kyaName
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	/**
	 * @return kyaNameDsp
	 */
	public String getKyaNameDsp() {
		return kyaNameDsp;
	}

	/**
	 * @param kyaNameDsp 設定する kyaNameDsp
	 */
	public void setKyaNameDsp(String kyaNameDsp) {
		this.kyaNameDsp = kyaNameDsp;
	}

	/**
	 * @return kyaNendaiDsp
	 */
	public String getKyaNendaiDsp() {
		return kyaNendaiDsp;
	}

	/**
	 * @param kyaNendaiDsp 設定する kyaNendaiDsp
	 */
	public void setKyaNendaiDsp(String kyaNendaiDsp) {
		this.kyaNendaiDsp = kyaNendaiDsp;
	}

	/**
	 * @return kyaPostNo
	 */
	public String getKyaPostNo() {
		return kyaPostNo;
	}

	/**
	 * @param kyaPostNo 設定する kyaPostNo
	 */
	public void setKyaPostNo(String kyaPostNo) {
		this.kyaPostNo = kyaPostNo;
	}

	/**
	 * @return kyaSecSendStatusName
	 */
	public String getKyaSecSendStatusName() {
		return kyaSecSendStatusName;
	}

	/**
	 * @param kyaSecSendStatusName 設定する kyaSecSendStatusName
	 */
	public void setKyaSecSendStatusName(String kyaSecSendStatusName) {
		this.kyaSecSendStatusName = kyaSecSendStatusName;
	}

	/**
	 * @return kyaSexDsp
	 */
	public String getKyaSexDsp() {
		return kyaSexDsp;
	}

	/**
	 * @param kyaSexDsp 設定する kyaSexDsp
	 */
	public void setKyaSexDsp(String kyaSexDsp) {
		this.kyaSexDsp = kyaSexDsp;
	}

	/**
	 * @return kyaSyokugyoDsp
	 */
	public String getKyaSyokugyoDsp() {
		return kyaSyokugyoDsp;
	}

	/**
	 * @param kyaSyokugyoDsp 設定する kyaSyokugyoDsp
	 */
	public void setKyaSyokugyoDsp(String kyaSyokugyoDsp) {
		this.kyaSyokugyoDsp = kyaSyokugyoDsp;
	}

	/**
	 * @return kyaTanMTelDsp
	 */
	public String getKyaTanMTelDsp() {
		return kyaTanMTelDsp;
	}

	/**
	 * @param kyaTanMTelDsp 設定する kyaTanMTelDsp
	 */
	public void setKyaTanMTelDsp(String kyaTanMTelDsp) {
		this.kyaTanMTelDsp = kyaTanMTelDsp;
	}

	/**
	 * @return kyaTanSexDsp
	 */
	public String getKyaTanSexDsp() {
		return kyaTanSexDsp;
	}

	/**
	 * @param kyaTanSexDsp 設定する kyaTanSexDsp
	 */
	public void setKyaTanSexDsp(String kyaTanSexDsp) {
		this.kyaTanSexDsp = kyaTanSexDsp;
	}

	/**
	 * @return kyaTanTelDsp
	 */
	public String getKyaTanTelDsp() {
		return kyaTanTelDsp;
	}

	/**
	 * @param kyaTanTelDsp 設定する kyaTanTelDsp
	 */
	public void setKyaTanTelDsp(String kyaTanTelDsp) {
		this.kyaTanTelDsp = kyaTanTelDsp;
	}

	/**
	 * @return kyaTelDsp
	 */
	public String getKyaTelDsp() {
		return kyaTelDsp;
	}

	/**
	 * @param kyaTelDsp 設定する kyaTelDsp
	 */
	public void setKyaTelDsp(String kyaTelDsp) {
		this.kyaTelDsp = kyaTelDsp;
	}

	/**
	 * @return kyaTelDspFlg
	 */
	public boolean isKyaTelDspFlg() {
		return kyaTelDspFlg;
	}

	/**
	 * @param kyaTelDspFlg 設定する kyaTelDspFlg
	 */
	public void setKyaTelDspFlg(boolean kyaTelDspFlg) {
		this.kyaTelDspFlg = kyaTelDspFlg;
	}

	/**
	 * @return mailGrpMaiDsp
	 */
	public String getMailGrpMaiDsp() {
		return mailGrpMaiDsp;
	}

	/**
	 * @param mailGrpMaiDsp 設定する mailGrpMaiDsp
	 */
	public void setMailGrpMaiDsp(String mailGrpMaiDsp) {
		this.mailGrpMaiDsp = mailGrpMaiDsp;
	}

	/**
	 * @return makKbnDsp
	 */
	public String getMakKbnDsp() {
		return makKbnDsp;
	}

	/**
	 * @param makKbnDsp 設定する makKbnDsp
	 */
	public void setMakKbnDsp(String makKbnDsp) {
		this.makKbnDsp = makKbnDsp;
	}

	/**
	 * @return mgFlg
	 */
	public boolean isMgFlg() {
		return mgFlg;
	}

	/**
	 * @param mgFlg 設定する mgFlg
	 */
	public void setMgFlg(boolean mgFlg) {
		this.mgFlg = mgFlg;
	}

	/**
	 * @return enqFlg
	 */
	public boolean isEnqFlg() {
		return enqFlg;
	}

	/**
	 * @param enqFlg 設定する enqFlg
	 */
	public void setEnqFlg(boolean enqFlg) {
		this.enqFlg = enqFlg;
	}

	/**
	 * @return kyaNameGrp
	 */
	public String getKyaNameGrp() {
		return kyaNameGrp;
	}

	/**
	 * @param kyaNameGrp 設定する kyaNameGrp
	 */
	public void setKyaNameGrp(String kyaNameGrp) {
		this.kyaNameGrp = kyaNameGrp;
	}
	
	

}
