package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Column;

/**
 * POS同期（下り）一時テーブルDTO
 * @author shirokawa
 */
public class PosSyncDownTempDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -707800777322184219L;
	
	/**
	 * 同期データ順
	 */
	private Integer syncDataOrder;
	/**
	 * 同期データ回数（何回目か）
	 */
	private Integer syncCount;
	/**
	 * 同期データ区分
	 */
	private boolean syncDataDeleteFlag;
	/**
	 * 同期データ
	 */
	private String syncData;

	/**
	 * @return syncDataOrder
	 */
	@Column("sync_data_order")
	public Integer getSyncDataOrder() {
		return syncDataOrder;
	}

	/**
	 * @param syncDataOrder セットする syncDataOrder
	 */
	public void setSyncDataOrder(Integer syncDataOrder) {
		this.syncDataOrder = syncDataOrder;
	}

	/**
	 * @return syncCount
	 */
	@Column("sync_count")
	public Integer getSyncCount() {
		return syncCount;
	}

	/**
	 * @param syncCount セットする syncCount
	 */
	public void setSyncCount(Integer syncCount) {
		this.syncCount = syncCount;
	}

	/**
	 * @return syncDataDeleteFlag
	 */
	@Column("sync_data_delete_flag")
	public boolean isSyncDataDeleteFlag() {
		return syncDataDeleteFlag;
	}

	/**
	 * @param syncDataDeleteFlag セットする syncDataDeleteFlag
	 */
	public void setSyncDataDeleteFlag(boolean syncDataDeleteFlag) {
		this.syncDataDeleteFlag = syncDataDeleteFlag;
	}

	/**
	 * @return syncData
	 */
	@Column("sync_data")
	public String getSyncData() {
		return syncData;
	}

	/**
	 * @param syncData セットする syncData
	 */
	public void setSyncData(String syncData) {
		this.syncData = syncData;
	}

}
