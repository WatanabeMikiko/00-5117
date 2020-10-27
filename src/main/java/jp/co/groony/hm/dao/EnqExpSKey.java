/**
 * 
 */
package jp.co.groony.hm.dao;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * アンケートTBL拡張 検索キー
 * @author T.Anzawa
 *
 */
public class EnqExpSKey implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1146840897683007463L;
	
	/**
	 * 会社コード
	 */
	private Integer schCompanyCd;
	/**
	 * アンケート名
	 */
	private String schEnqName;
	/**
	 * アンケート一覧画面の公開開始日FROM【検索キー】
	 */
	private Timestamp schEnqOpenDtFrom;
	/**
	 * アンケート一覧画面の公開開始日TO【検索キー】
	 */
	private Timestamp schEnqOpenDtTo;
	/**
	 * アンケート一覧画面の公開終了日FROM【検索キー】
	 */
	private Timestamp schEnqCloseDtFrom;
	/**
	 * アンケート一覧画面の公開終了日TO【検索キー】
	 */
	private Timestamp schEnqCloseDtTo;
	
	
	public Integer getSchCompanyCd() {
		return schCompanyCd;
	}
	public void setSchCompanyCd(Integer schCompanyCd) {
		this.schCompanyCd = schCompanyCd;
	}
	public Timestamp getSchEnqCloseDtFrom() {
		return schEnqCloseDtFrom;
	}
	public void setSchEnqCloseDtFrom(Timestamp schEnqCloseDtFrom) {
		this.schEnqCloseDtFrom = schEnqCloseDtFrom;
	}
	public Timestamp getSchEnqCloseDtTo() {
		return schEnqCloseDtTo;
	}
	public void setSchEnqCloseDtTo(Timestamp schEnqCloseDtTo) {
		this.schEnqCloseDtTo = schEnqCloseDtTo;
	}
	public String getSchEnqName() {
		return schEnqName;
	}
	public void setSchEnqName(String schEnqName) {
		this.schEnqName = schEnqName;
	}
	public Timestamp getSchEnqOpenDtFrom() {
		return schEnqOpenDtFrom;
	}
	public void setSchEnqOpenDtFrom(Timestamp schEnqOpenDtFrom) {
		this.schEnqOpenDtFrom = schEnqOpenDtFrom;
	}
	public Timestamp getSchEnqOpenDtTo() {
		return schEnqOpenDtTo;
	}
	public void setSchEnqOpenDtTo(Timestamp schEnqOpenDtTo) {
		this.schEnqOpenDtTo = schEnqOpenDtTo;
	}
	
}
