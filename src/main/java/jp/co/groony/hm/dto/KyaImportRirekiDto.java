/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 顧客インポート履歴
 * @author matuda
 */
@Bean(table="kya_import_rireki")
public class KyaImportRirekiDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1053210441073777158L;

	/**
	 * 顧客インポートＩＤ（シリアル）
	 */
	private Integer kirId;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 顧客インポート履歴検索キー
	 */
	private String kirSearchKey;

	/**
	 * 表示用インポート日時
	 */
	private String kirDspTime;

	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	@Column("kir_dsp_time")
	public String getKirDspTime() {
		return kirDspTime;
	}

	public void setKirDspTime(String kirDspTime) {
		this.kirDspTime = kirDspTime;
	}

	@Column("kir_id")
	public Integer getKirId() {
		return kirId;
	}

	public void setKirId(Integer kirId) {
		this.kirId = kirId;
	}

	@Column("kir_search_key")
	public String getKirSearchKey() {
		return kirSearchKey;
	}

	public void setKirSearchKey(String kirSearchKey) {
		this.kirSearchKey = kirSearchKey;
	}

}
