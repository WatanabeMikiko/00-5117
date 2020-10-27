/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.io.Serializable;

import jp.co.groony.hm.dto.KeiyakuHoukokuDto;

/**
 * 契約報告テーブルDTO
 * 
 * @author matuda
 *
 */
public class KeiyakuHoukokuExpDto extends KeiyakuHoukokuDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3299438646044414479L;

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/

	/**
	 * サービスカテゴリーコード
	 */
	private String serviceCatCd;
	
	/**
	 * サービスカテゴリー名
	 */
	private String serviceCatName;

	/**
	 * サービス価格
	 */
	private Integer servicePrice;

	/**
	 * アプリケーション利用アカウント使用料
	 */
	private Integer coAppAccuntPrice;

	/**
	 * グループ企業用統合アプリケーション使用料
	 */
	private Integer coAppGroupPrice;

	/**
	 * 顧客管理レコード使用料
	 */
	private Integer coKokyakuRecordPrice;

	/**
	 * ジョイントメールメールBOXサイズ使用料
	 */
	private Integer coMailBoxSizePrice;

	/**
	 * ジョイントメールアプリケーション使用料
	 */
	private Integer coMailAppPrice;

	/**
	 * ジョイントメールフォルダ使用料
	 */
	private Integer coMailFolderPrice;
	
	/**
	 * ジョイントメールフラグ
	 */
	private boolean meilProFlg;
	
	/**
	 * 店舗使用料
	 */
	private Integer coTenpoCntPrice;
	
	/**
	 * POS端末使用料
	 */
	private Integer coPosTermCntPrice;
	
	/**
	 * POSフラグ
	 */
	private boolean posFlg;
	
	/**
	 * 処理日付(YYYY-MM-DD)
	 */
	private String syoriYmd;
	
	/**
	 * 契約日付(YYYY-MM-DD)
	 */
	private String khKeiyakuDateYmd;

	
	public String getServiceCatName() {
		return serviceCatName;
	}

	public void setServiceCatName(String serviceCatName) {
		this.serviceCatName = serviceCatName;
	}


	public Integer getServicePrice() {
		return servicePrice;
	}

	public void setServicePrice(Integer servicePrice) {
		this.servicePrice = servicePrice;
	}

	public boolean isMeilProFlg() {
		return meilProFlg;
	}

	public void setMeilProFlg(boolean meilProFlg) {
		this.meilProFlg = meilProFlg;
	}

	public String getSyoriYmd() {
		return syoriYmd;
	}

	public void setSyoriYmd(String syoriYmd) {
		this.syoriYmd = syoriYmd;
	}

	public Integer getCoAppAccuntPrice() {
		return coAppAccuntPrice;
	}

	public void setCoAppAccuntPrice(Integer coAppAccuntPrice) {
		this.coAppAccuntPrice = coAppAccuntPrice;
	}

	public Integer getCoAppGroupPrice() {
		return coAppGroupPrice;
	}

	public void setCoAppGroupPrice(Integer coAppGroupPrice) {
		this.coAppGroupPrice = coAppGroupPrice;
	}

	public Integer getCoKokyakuRecordPrice() {
		return coKokyakuRecordPrice;
	}

	public void setCoKokyakuRecordPrice(Integer coKokyakuRecordPrice) {
		this.coKokyakuRecordPrice = coKokyakuRecordPrice;
	}


	public Integer getCoMailBoxSizePrice() {
		return coMailBoxSizePrice;
	}

	public void setCoMailBoxSizePrice(Integer coMailBoxSizePrice) {
		this.coMailBoxSizePrice = coMailBoxSizePrice;
	}


	public String getServiceCatCd() {
		return serviceCatCd;
	}

	public void setServiceCatCd(String serviceCatCd) {
		this.serviceCatCd = serviceCatCd;
	}

	public Integer getCoMailAppPrice() {
		return coMailAppPrice;
	}

	public void setCoMailAppPrice(Integer coMailAppPrice) {
		this.coMailAppPrice = coMailAppPrice;
	}

	public Integer getCoMailFolderPrice() {
		return coMailFolderPrice;
	}

	public void setCoMailFolderPrice(Integer coMailFolderPrice) {
		this.coMailFolderPrice = coMailFolderPrice;
	}

	public String getKhKeiyakuDateYmd() {
		return khKeiyakuDateYmd;
	}

	public void setKhKeiyakuDateYmd(String khKeiyakuDateYmd) {
		this.khKeiyakuDateYmd = khKeiyakuDateYmd;
	}

	/**
	 * @return posFlg
	 */
	public boolean isPosFlg() {
		return posFlg;
	}

	/**
	 * @param posFlg 設定する posFlg
	 */
	public void setPosFlg(boolean posFlg) {
		this.posFlg = posFlg;
	}

	/**
	 * @return coPosTermCntPrice
	 */
	public Integer getCoPosTermCntPrice() {
		return coPosTermCntPrice;
	}

	/**
	 * @param coPosTermCntPrice 設定する coPosTermCntPrice
	 */
	public void setCoPosTermCntPrice(Integer coPosTermCntPrice) {
		this.coPosTermCntPrice = coPosTermCntPrice;
	}

	/**
	 * @return coTenpoCntPrice
	 */
	public Integer getCoTenpoCntPrice() {
		return coTenpoCntPrice;
	}

	/**
	 * @param coTenpoCntPrice 設定する coTenpoCntPrice
	 */
	public void setCoTenpoCntPrice(Integer coTenpoCntPrice) {
		this.coTenpoCntPrice = coTenpoCntPrice;
	}
	
	
}
