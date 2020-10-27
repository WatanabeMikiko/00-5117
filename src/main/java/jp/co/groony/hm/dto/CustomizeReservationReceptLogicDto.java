package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.util.List;

public class CustomizeReservationReceptLogicDto implements Serializable{

	private static final long serialVersionUID = -2336418739246798564L;
	private int denNo;
	private String publicKaiinNo;
	private String kyaName;
	private String kyaNote;
	private String dir;
	private OfficeDto office;
	private List<FormListDto> dataOfBody1;
	private List<SalesExpHistoryDto> dataOfBody2;
	private List<SalesHistoryDto> dataOfBody3;

	public int getDenNo() {
		return denNo;
	}
	public void setDenNo(int denNo) {
		this.denNo = denNo;
	}
	public String getPublicKaiinNo() {
		return publicKaiinNo;
	}
	public void setPublicKaiinNo(String publicKaiinNo) {
		this.publicKaiinNo = publicKaiinNo;
	}
	public String getKyaName() {
		return kyaName;
	}
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}
	public String getDir() {
		return dir;
	}
	public void setDir(String dir) {
		this.dir = dir;
	}
	public OfficeDto getOffice() {
		return office;
	}
	public void setOffice(OfficeDto office) {
		this.office = office;
	}
	public List<SalesExpHistoryDto> getDataOfBody2() {
		return dataOfBody2;
	}
	public void setDataOfBody2(List<SalesExpHistoryDto> dataOfBody2) {
		this.dataOfBody2 = dataOfBody2;
	}
	public List<SalesHistoryDto> getDataOfBody3() {
		return dataOfBody3;
	}
	public void setDataOfBody3(List<SalesHistoryDto> dataOfBody3) {
		this.dataOfBody3 = dataOfBody3;
	}
	/**
	 * @return dataOfBody1
	 */
	public List<FormListDto> getDataOfBody1() {
		return dataOfBody1;
	}
	/**
	 * @param dataOfBody1 セットする dataOfBody1
	 */
	public void setDataOfBody1(List<FormListDto> dataOfBody1) {
		this.dataOfBody1 = dataOfBody1;
	}
	/**
	 * @return kyaNote
	 */
	public String getKyaNote() {
		return kyaNote;
	}
	/**
	 * @param kyaNote セットする kyaNote
	 */
	public void setKyaNote(String kyaNote) {
		this.kyaNote = kyaNote;
	}
}
