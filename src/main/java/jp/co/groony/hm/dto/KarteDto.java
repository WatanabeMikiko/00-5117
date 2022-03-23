/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * カルテ情報 DTO
 * @author shirokawa
 */
@Bean(table="karte")
public class KarteDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -306735897755726161L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * オフィスコード
	 */
	private Integer officeCd;
	/**
	 * 端末ID
	 */
	private String termId;
	/**
	 * 予約コード
	 */
	private Long reservationCd;
	/**
	 * サーバ画像保存フラグ（true：サーバ、false：ローカル）
	 */
	private boolean imageServerSaveFlag;
	/**
	 * 画像1
	 */
	private String imagePath1;
	/**
	 * 画像2
	 */
	private String imagePath2;
	/**
	 * 画像3
	 */
	private String imagePath3;
	/**
	 * 画像4
	 */
	private String imagePath4;
	/**
	 * 画像05(拡張)
	 */
	private String imagePath05;
	/**
	 * 画像06(拡張)
	 */
	private String imagePath06;
	/**
	 * 画像07(拡張)
	 */
	private String imagePath07;
	/**
	 * 画像08(拡張)
	 */
	private String imagePath08;
	/**
	 * 画像09(拡張)
	 */
	private String imagePath09;
	/**
	 * 画像10(拡張)
	 */
	private String imagePath10;
	/**
	 * 画像11(拡張)
	 */
	private String imagePath11;
	/**
	 * 画像12(拡張)
	 */
	private String imagePath12;
	/**
	 * 画像13(拡張)
	 */
	private String imagePath13;
	/**
	 * 画像14(拡張)
	 */
	private String imagePath14;
	/**
	 * 画像15(拡張)
	 */
	private String imagePath15;
	/**
	 * 画像16(拡張)
	 */
	private String imagePath16;
	/**
	 * 画像17(拡張)
	 */
	private String imagePath17;
	/**
	 * 画像18(拡張)
	 */
	private String imagePath18;
	/**
	 * 画像19(拡張)
	 */
	private String imagePath19;
	/**
	 * 画像20(拡張)
	 */
	private String imagePath20;
	/**
	 * 画像21(拡張)
	 */
	private String imagePath21;
	/**
	 * 画像22(拡張)
	 */
	private String imagePath22;
	/**
	 * 画像23(拡張)
	 */
	private String imagePath23;
	/**
	 * 画像24(拡張)
	 */
	private String imagePath24;
	/**
	 * 画像25(拡張)
	 */
	private String imagePath25;
	/**
	 * 画像26(拡張)
	 */
	private String imagePath26;
	/**
	 * 画像27(拡張)
	 */
	private String imagePath27;
	/**
	 * 画像28(拡張)
	 */
	private String imagePath28;
	/**
	 * 画像29(拡張)
	 */
	private String imagePath29;
	/**
	 * 画像30(拡張)
	 */
	private String imagePath30;
	/**
	 * 画像31(拡張)
	 */
	private String imagePath31;
	/**
	 * 画像32(拡張)
	 */
	private String imagePath32;
	/**
	 * 画像33(拡張)
	 */
	private String imagePath33;
	/**
	 * 画像34(拡張)
	 */
	private String imagePath34;
	/**
	 * 画像35(拡張)
	 */
	private String imagePath35;
	/**
	 * 画像36(拡張)
	 */
	private String imagePath36;
	/**
	 * 画像37(拡張)
	 */
	private String imagePath37;
	/**
	 * 画像38(拡張)
	 */
	private String imagePath38;
	/**
	 * 画像39(拡張)
	 */
	private String imagePath39;
	/**
	 * 画像40(拡張)
	 */
	private String imagePath40;
	/**
	 * 画像41(拡張)
	 */
	private String imagePath41;
	/**
	 * 画像42(拡張)
	 */
	private String imagePath42;
	/**
	 * 画像43(拡張)
	 */
	private String imagePath43;
	/**
	 * 画像44(拡張)
	 */
	private String imagePath44;
	/**
	 * 画像45(拡張)
	 */
	private String imagePath45;
	/**
	 * 画像46(拡張)
	 */
	private String imagePath46;
	/**
	 * 画像47(拡張)
	 */
	private String imagePath47;
	/**
	 * 画像48(拡張)
	 */
	private String imagePath48;
	/**
	 * 画像49(拡張)
	 */
	private String imagePath49;
	/**
	 * 画像50(拡張)
	 */
	private String imagePath50;
	/**
	 * 動画01(拡張)
	 */
	private String videoPath01;
	/**
	 * 動画02(拡張)
	 */
	private String videoPath02;
	/**
	 * 動画03(拡張)
	 */
	private String videoPath03;
	/**
	 * 動画04(拡張)
	 */
	private String videoPath04;
	/**
	 * 動画05(拡張)
	 */
	private String videoPath05;
	/**
	 * 動画06(拡張)
	 */
	private String videoPath06;
	/**
	 * 動画07(拡張)
	 */
	private String videoPath07;
	/**
	 * 動画08(拡張)
	 */
	private String videoPath08;
	/**
	 * 動画09(拡張)
	 */
	private String videoPath09;
	/**
	 * 動画10(拡張)
	 */
	private String videoPath10;
	/**
	 * 動画11(拡張)
	 */
	private String videoPath11;
	/**
	 * 動画12(拡張)
	 */
	private String videoPath12;
	/**
	 * 動画13(拡張)
	 */
	private String videoPath13;
	/**
	 * 動画14(拡張)
	 */
	private String videoPath14;
	/**
	 * 動画15(拡張)
	 */
	private String videoPath15;
	/**
	 * 動画16(拡張)
	 */
	private String videoPath16;
	/**
	 * 動画17(拡張)
	 */
	private String videoPath17;
	/**
	 * 動画18(拡張)
	 */
	private String videoPath18;
	/**
	 * 動画19(拡張)
	 */
	private String videoPath19;
	/**
	 * 動画20(拡張)
	 */
	private String videoPath20;
	/**
	 * 動画21(拡張)
	 */
	private String videoPath21;
	/**
	 * 動画22(拡張)
	 */
	private String videoPath22;
	/**
	 * 動画23(拡張)
	 */
	private String videoPath23;
	/**
	 * 動画24(拡張)
	 */
	private String videoPath24;
	/**
	 * 動画25(拡張)
	 */
	private String videoPath25;
	/**
	 * 動画26(拡張)
	 */
	private String videoPath26;
	/**
	 * 動画27(拡張)
	 */
	private String videoPath27;
	/**
	 * 動画28(拡張)
	 */
	private String videoPath28;
	/**
	 * 動画29(拡張)
	 */
	private String videoPath29;
	/**
	 * 動画30(拡張)
	 */
	private String videoPath30;
	/**
	 * 動画31(拡張)
	 */
	private String videoPath31;
	/**
	 * 動画32(拡張)
	 */
	private String videoPath32;
	/**
	 * 動画33(拡張)
	 */
	private String videoPath33;
	/**
	 * 動画34(拡張)
	 */
	private String videoPath34;
	/**
	 * 動画35(拡張)
	 */
	private String videoPath35;
	/**
	 * 動画36(拡張)
	 */
	private String videoPath36;
	/**
	 * 動画37(拡張)
	 */
	private String videoPath37;
	/**
	 * 動画38(拡張)
	 */
	private String videoPath38;
	/**
	 * 動画39(拡張)
	 */
	private String videoPath39;
	/**
	 * 動画40(拡張)
	 */
	private String videoPath40;
	/**
	 * 動画41(拡張)
	 */
	private String videoPath41;
	/**
	 * 動画42(拡張)
	 */
	private String videoPath42;
	/**
	 * 動画43(拡張)
	 */
	private String videoPath43;
	/**
	 * 動画44(拡張)
	 */
	private String videoPath44;
	/**
	 * 動画45(拡張)
	 */
	private String videoPath45;
	/**
	 * 動画46(拡張)
	 */
	private String videoPath46;
	/**
	 * 動画47(拡張)
	 */
	private String videoPath47;
	/**
	 * 動画48(拡張)
	 */
	private String videoPath48;
	/**
	 * 動画49(拡張)
	 */
	private String videoPath49;
	/**
	 * 動画50(拡張)
	 */
	private String videoPath50;
	/**
	 * 画像1 Live Members表示フラグ
	 */
	private boolean image1LiveMembersDispFlag;
	/**
	 * 画像2 Live Members表示フラグ
	 */
	private boolean image2LiveMembersDispFlag;
	/**
	 * 画像3 Live Members表示フラグ
	 */
	private boolean image3LiveMembersDispFlag;
	/**
	 * 画像4 Live Members表示フラグ
	 */
	private boolean image4LiveMembersDispFlag;
	/**
	 * 画像05 Live Members表示フラグ(拡張)
	 */
	private boolean image05LiveMembersDispFlag;
	/**
	 * 画像06 Live Members表示フラグ(拡張)
	 */
	private boolean image06LiveMembersDispFlag;
	/**
	 * 画像07 Live Members表示フラグ(拡張)
	 */
	private boolean image07LiveMembersDispFlag;
	/**
	 * 画像08 Live Members表示フラグ(拡張)
	 */
	private boolean image08LiveMembersDispFlag;
	/**
	 * 画像09 Live Members表示フラグ(拡張)
	 */
	private boolean image09LiveMembersDispFlag;
	/**
	 * 画像10 Live Members表示フラグ(拡張)
	 */
	private boolean image10LiveMembersDispFlag;
	/**
	 * 画像11 Live Members表示フラグ(拡張)
	 */
	private boolean image11LiveMembersDispFlag;
	/**
	 * 画像12 Live Members表示フラグ(拡張)
	 */
	private boolean image12LiveMembersDispFlag;
	/**
	 * 画像13 Live Members表示フラグ(拡張)
	 */
	private boolean image13LiveMembersDispFlag;
	/**
	 * 画像14 Live Members表示フラグ(拡張)
	 */
	private boolean image14LiveMembersDispFlag;
	/**
	 * 画像15 Live Members表示フラグ(拡張)
	 */
	private boolean image15LiveMembersDispFlag;
	/**
	 * 画像16 Live Members表示フラグ(拡張)
	 */
	private boolean image16LiveMembersDispFlag;
	/**
	 * 画像17 Live Members表示フラグ(拡張)
	 */
	private boolean image17LiveMembersDispFlag;
	/**
	 * 画像18 Live Members表示フラグ(拡張)
	 */
	private boolean image18LiveMembersDispFlag;
	/**
	 * 画像19 Live Members表示フラグ(拡張)
	 */
	private boolean image19LiveMembersDispFlag;
	/**
	 * 画像20 Live Members表示フラグ(拡張)
	 */
	private boolean image20LiveMembersDispFlag;
	/**
	 * 画像21 Live Members表示フラグ(拡張)
	 */
	private boolean image21LiveMembersDispFlag;
	/**
	 * 画像22 Live Members表示フラグ(拡張)
	 */
	private boolean image22LiveMembersDispFlag;
	/**
	 * 画像23 Live Members表示フラグ(拡張)
	 */
	private boolean image23LiveMembersDispFlag;
	/**
	 * 画像24 Live Members表示フラグ(拡張)
	 */
	private boolean image24LiveMembersDispFlag;
	/**
	 * 画像25 Live Members表示フラグ(拡張)
	 */
	private boolean image25LiveMembersDispFlag;
	/**
	 * 画像26 Live Members表示フラグ(拡張)
	 */
	private boolean image26LiveMembersDispFlag;
	/**
	 * 画像27 Live Members表示フラグ(拡張)
	 */
	private boolean image27LiveMembersDispFlag;
	/**
	 * 画像28 Live Members表示フラグ(拡張)
	 */
	private boolean image28LiveMembersDispFlag;
	/**
	 * 画像29 Live Members表示フラグ(拡張)
	 */
	private boolean image29LiveMembersDispFlag;
	/**
	 * 画像30 Live Members表示フラグ(拡張)
	 */
	private boolean image30LiveMembersDispFlag;
	/**
	 * 画像31 Live Members表示フラグ(拡張)
	 */
	private boolean image31LiveMembersDispFlag;
	/**
	 * 画像32 Live Members表示フラグ(拡張)
	 */
	private boolean image32LiveMembersDispFlag;
	/**
	 * 画像33 Live Members表示フラグ(拡張)
	 */
	private boolean image33LiveMembersDispFlag;
	/**
	 * 画像34 Live Members表示フラグ(拡張)
	 */
	private boolean image34LiveMembersDispFlag;
	/**
	 * 画像35 Live Members表示フラグ(拡張)
	 */
	private boolean image35LiveMembersDispFlag;
	/**
	 * 画像36 Live Members表示フラグ(拡張)
	 */
	private boolean image36LiveMembersDispFlag;
	/**
	 * 画像37 Live Members表示フラグ(拡張)
	 */
	private boolean image37LiveMembersDispFlag;
	/**
	 * 画像38 Live Members表示フラグ(拡張)
	 */
	private boolean image38LiveMembersDispFlag;
	/**
	 * 画像39 Live Members表示フラグ(拡張)
	 */
	private boolean image39LiveMembersDispFlag;
	/**
	 * 画像40 Live Members表示フラグ(拡張)
	 */
	private boolean image40LiveMembersDispFlag;
	/**
	 * 画像41 Live Members表示フラグ(拡張)
	 */
	private boolean image41LiveMembersDispFlag;
	/**
	 * 画像42 Live Members表示フラグ(拡張)
	 */
	private boolean image42LiveMembersDispFlag;
	/**
	 * 画像43 Live Members表示フラグ(拡張)
	 */
	private boolean image43LiveMembersDispFlag;
	/**
	 * 画像44 Live Members表示フラグ(拡張)
	 */
	private boolean image44LiveMembersDispFlag;
	/**
	 * 画像45 Live Members表示フラグ(拡張)
	 */
	private boolean image45LiveMembersDispFlag;
	/**
	 * 画像46 Live Members表示フラグ(拡張)
	 */
	private boolean image46LiveMembersDispFlag;
	/**
	 * 画像47 Live Members表示フラグ(拡張)
	 */
	private boolean image47LiveMembersDispFlag;
	/**
	 * 画像48 Live Members表示フラグ(拡張)
	 */
	private boolean image48LiveMembersDispFlag;
	/**
	 * 画像49 Live Members表示フラグ(拡張)
	 */
	private boolean image49LiveMembersDispFlag;
	/**
	 * 画像50 Live Members表示フラグ(拡張)
	 */
	private boolean image50LiveMembersDispFlag;
	/**
	 * メモテキスト
	 */
	private String memoText;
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
	 * 予約年月日
	 */
	private Timestamp reservationDate;
	/**
	 * 性別
	 */
	private String kyaSex;

	/**
	 * 店舗名
	 */
	private String ofName;

	/**
	 * 表示順番
	 */
	private Integer dispOrder;

	/**
	 * 会員番号
	 */
	private String kaiinNo;

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId セットする termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return reservationCd
	 */
	@Column("reservation_cd")
	public Long getReservationCd() {
		return reservationCd;
	}

	/**
	 * @param reservationCd セットする reservationCd
	 */
	public void setReservationCd(Long reservationCd) {
		this.reservationCd = reservationCd;
	}

	/**
	 * @return imageServerSaveFlag
	 */
	@Column("image_server_save_flag")
	public boolean isImageServerSaveFlag() {
		return imageServerSaveFlag;
	}

	/**
	 * @param imageServerSaveFlag セットする imageServerSaveFlag
	 */
	public void setImageServerSaveFlag(boolean imageServerSaveFlag) {
		this.imageServerSaveFlag = imageServerSaveFlag;
	}

	/**
	 * @return imagePath1
	 */
	@Column("image_path1")
	public String getImagePath1() {
		return imagePath1;
	}

	/**
	 * @param imagePath1 セットする imagePath1
	 */
	public void setImagePath1(String imagePath1) {
		this.imagePath1 = imagePath1;
	}

	/**
	 * @return imagePath2
	 */
	@Column("image_path2")
	public String getImagePath2() {
		return imagePath2;
	}

	/**
	 * @param imagePath2 セットする imagePath2
	 */
	public void setImagePath2(String imagePath2) {
		this.imagePath2 = imagePath2;
	}

	/**
	 * @return imagePath3
	 */
	@Column("image_path3")
	public String getImagePath3() {
		return imagePath3;
	}

	/**
	 * @param imagePath3 セットする imagePath3
	 */
	public void setImagePath3(String imagePath3) {
		this.imagePath3 = imagePath3;
	}

	/**
	 * @return imagePath4
	 */
	@Column("image_path4")
	public String getImagePath4() {
		return imagePath4;
	}

	/**
	 * @param imagePath4 セットする imagePath4
	 */
	public void setImagePath4(String imagePath4) {
		this.imagePath4 = imagePath4;
	}

	/**
	 * @return image1LiveMembersDispFlag
	 */
	public boolean isImage1LiveMembersDispFlag() {
		return image1LiveMembersDispFlag;
	}

	/**
	 * @param image1LiveMembersDispFlag セットする image1LiveMembersDispFlag
	 */
	public void setImage1LiveMembersDispFlag(boolean image1LiveMembersDispFlag) {
		this.image1LiveMembersDispFlag = image1LiveMembersDispFlag;
	}

	/**
	 * @return image2LiveMembersDispFlag
	 */
	public boolean isImage2LiveMembersDispFlag() {
		return image2LiveMembersDispFlag;
	}

	/**
	 * @param image2LiveMembersDispFlag セットする image2LiveMembersDispFlag
	 */
	public void setImage2LiveMembersDispFlag(boolean image2LiveMembersDispFlag) {
		this.image2LiveMembersDispFlag = image2LiveMembersDispFlag;
	}

	/**
	 * @return image3LiveMembersDispFlag
	 */
	public boolean isImage3LiveMembersDispFlag() {
		return image3LiveMembersDispFlag;
	}

	/**
	 * @param image3LiveMembersDispFlag セットする image3LiveMembersDispFlag
	 */
	public void setImage3LiveMembersDispFlag(boolean image3LiveMembersDispFlag) {
		this.image3LiveMembersDispFlag = image3LiveMembersDispFlag;
	}

	/**
	 * @return image4LiveMembersDispFlag
	 */
	public boolean isImage4LiveMembersDispFlag() {
		return image4LiveMembersDispFlag;
	}

	/**
	 * @param image4LiveMembersDispFlag セットする image4LiveMembersDispFlag
	 */
	public void setImage4LiveMembersDispFlag(boolean image4LiveMembersDispFlag) {
		this.image4LiveMembersDispFlag = image4LiveMembersDispFlag;
	}

	/**
	 * @return memoText
	 */
	@Column("memo_text")
	public String getMemoText() {
		return memoText;
	}

	/**
	 * @param memoText セットする memoText
	 */
	public void setMemoText(String memoText) {
		this.memoText = memoText;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser セットする regUser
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
	 * @param regDate セットする regDate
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
	 * @param updUser セットする updUser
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
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return reservationDate
	 */
	public Timestamp getReservationDate() {
		return reservationDate;
	}

	/**
	 * @param reservationDate セットする reservationDate
	 */
	public void setReservationDate(Timestamp reservationDate) {
		this.reservationDate = reservationDate;
	}

	/**
	 * @return kyaSex
	 */
	public String getKyaSex() {
		return kyaSex;
	}

	/**
	 * @param kyaSex セットする kyaSex
	 */
	public void setKyaSex(String kyaSex) {
		this.kyaSex = kyaSex;
	}

	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 *
	 * @param pos
	 * @return
	 */
	public String getImagePath(int pos) {
		switch (pos) {
		case 5:		return getImagePath05();
		case 6:		return getImagePath06();
		case 7:		return getImagePath07();
		case 8:		return getImagePath08();
		case 9:		return getImagePath09();
		case 10:	return getImagePath10();
		case 11:	return getImagePath11();
		case 12:	return getImagePath12();
		case 13:	return getImagePath13();
		case 14:	return getImagePath14();
		case 15:	return getImagePath15();
		case 16:	return getImagePath16();
		case 17:	return getImagePath17();
		case 18:	return getImagePath18();
		case 19:	return getImagePath19();
		case 20:	return getImagePath20();
		case 21:	return getImagePath21();
		case 22:	return getImagePath22();
		case 23:	return getImagePath23();
		case 24:	return getImagePath24();
		case 25:	return getImagePath25();
		case 26:	return getImagePath26();
		case 27:	return getImagePath27();
		case 28:	return getImagePath28();
		case 29:	return getImagePath29();
		case 30:	return getImagePath30();
		case 31:	return getImagePath31();
		case 32:	return getImagePath32();
		case 33:	return getImagePath33();
		case 34:	return getImagePath34();
		case 35:	return getImagePath35();
		case 36:	return getImagePath36();
		case 37:	return getImagePath37();
		case 38:	return getImagePath38();
		case 39:	return getImagePath39();
		case 40:	return getImagePath40();
		case 41:	return getImagePath41();
		case 42:	return getImagePath42();
		case 43:	return getImagePath43();
		case 44:	return getImagePath44();
		case 45:	return getImagePath45();
		case 46:	return getImagePath46();
		case 47:	return getImagePath47();
		case 48:	return getImagePath48();
		case 49:	return getImagePath49();
		case 50:	return getImagePath50();
		}
		return null;
	}

	/**
	 *
	 * @param pos
	 * @param imagePath
	 */
	public void setImagePath(int pos, String imagePath) {
		switch (pos) {
		case 5:		setImagePath05(imagePath);		break;
		case 6:		setImagePath06(imagePath);		break;
		case 7:		setImagePath07(imagePath);		break;
		case 8:		setImagePath08(imagePath);		break;
		case 9:		setImagePath09(imagePath);		break;
		case 10:	setImagePath10(imagePath);		break;
		case 11:	setImagePath11(imagePath);		break;
		case 12:	setImagePath12(imagePath);		break;
		case 13:	setImagePath13(imagePath);		break;
		case 14:	setImagePath14(imagePath);		break;
		case 15:	setImagePath15(imagePath);		break;
		case 16:	setImagePath16(imagePath);		break;
		case 17:	setImagePath17(imagePath);		break;
		case 18:	setImagePath18(imagePath);		break;
		case 19:	setImagePath19(imagePath);		break;
		case 20:	setImagePath20(imagePath);		break;
		case 21:	setImagePath21(imagePath);		break;
		case 22:	setImagePath22(imagePath);		break;
		case 23:	setImagePath23(imagePath);		break;
		case 24:	setImagePath24(imagePath);		break;
		case 25:	setImagePath25(imagePath);		break;
		case 26:	setImagePath26(imagePath);		break;
		case 27:	setImagePath27(imagePath);		break;
		case 28:	setImagePath28(imagePath);		break;
		case 29:	setImagePath29(imagePath);		break;
		case 30:	setImagePath30(imagePath);		break;
		case 31:	setImagePath31(imagePath);		break;
		case 32:	setImagePath32(imagePath);		break;
		case 33:	setImagePath33(imagePath);		break;
		case 34:	setImagePath34(imagePath);		break;
		case 35:	setImagePath35(imagePath);		break;
		case 36:	setImagePath36(imagePath);		break;
		case 37:	setImagePath37(imagePath);		break;
		case 38:	setImagePath38(imagePath);		break;
		case 39:	setImagePath39(imagePath);		break;
		case 40:	setImagePath40(imagePath);		break;
		case 41:	setImagePath41(imagePath);		break;
		case 42:	setImagePath42(imagePath);		break;
		case 43:	setImagePath43(imagePath);		break;
		case 44:	setImagePath44(imagePath);		break;
		case 45:	setImagePath45(imagePath);		break;
		case 46:	setImagePath46(imagePath);		break;
		case 47:	setImagePath47(imagePath);		break;
		case 48:	setImagePath48(imagePath);		break;
		case 49:	setImagePath49(imagePath);		break;
		case 50:	setImagePath50(imagePath);		break;
		}
	}

	/**
	 *
	 * @param pos
	 * @return
	 */
	public String getVideoPath(int pos) {
		switch (pos) {
		case 1:		return getVideoPath01();
		case 2:		return getVideoPath02();
		case 3:		return getVideoPath03();
		case 4:		return getVideoPath04();
		case 5:		return getVideoPath05();
		case 6:		return getVideoPath06();
		case 7:		return getVideoPath07();
		case 8:		return getVideoPath08();
		case 9:		return getVideoPath09();
		case 10:	return getVideoPath10();
		case 11:	return getVideoPath11();
		case 12:	return getVideoPath12();
		case 13:	return getVideoPath13();
		case 14:	return getVideoPath14();
		case 15:	return getVideoPath15();
		case 16:	return getVideoPath16();
		case 17:	return getVideoPath17();
		case 18:	return getVideoPath18();
		case 19:	return getVideoPath19();
		case 20:	return getVideoPath20();
		case 21:	return getVideoPath21();
		case 22:	return getVideoPath22();
		case 23:	return getVideoPath23();
		case 24:	return getVideoPath24();
		case 25:	return getVideoPath25();
		case 26:	return getVideoPath26();
		case 27:	return getVideoPath27();
		case 28:	return getVideoPath28();
		case 29:	return getVideoPath29();
		case 30:	return getVideoPath30();
		case 31:	return getVideoPath31();
		case 32:	return getVideoPath32();
		case 33:	return getVideoPath33();
		case 34:	return getVideoPath34();
		case 35:	return getVideoPath35();
		case 36:	return getVideoPath36();
		case 37:	return getVideoPath37();
		case 38:	return getVideoPath38();
		case 39:	return getVideoPath39();
		case 40:	return getVideoPath40();
		case 41:	return getVideoPath41();
		case 42:	return getVideoPath42();
		case 43:	return getVideoPath43();
		case 44:	return getVideoPath44();
		case 45:	return getVideoPath45();
		case 46:	return getVideoPath46();
		case 47:	return getVideoPath47();
		case 48:	return getVideoPath48();
		case 49:	return getVideoPath49();
		case 50:	return getVideoPath50();
		}
		return null;
	}

	/**
	 *
	 * @param pos
	 * @param videoPath
	 */
	public void setVideoPath(int pos, String videoPath) {
		switch (pos) {
		case 1:		setVideoPath01(videoPath);		break;
		case 2:		setVideoPath02(videoPath);		break;
		case 3:		setVideoPath03(videoPath);		break;
		case 4:		setVideoPath04(videoPath);		break;
		case 5:		setVideoPath05(videoPath);		break;
		case 6:		setVideoPath06(videoPath);		break;
		case 7:		setVideoPath07(videoPath);		break;
		case 8:		setVideoPath08(videoPath);		break;
		case 9:		setVideoPath09(videoPath);		break;
		case 10:	setVideoPath10(videoPath);		break;
		case 11:	setVideoPath11(videoPath);		break;
		case 12:	setVideoPath12(videoPath);		break;
		case 13:	setVideoPath13(videoPath);		break;
		case 14:	setVideoPath14(videoPath);		break;
		case 15:	setVideoPath15(videoPath);		break;
		case 16:	setVideoPath16(videoPath);		break;
		case 17:	setVideoPath17(videoPath);		break;
		case 18:	setVideoPath18(videoPath);		break;
		case 19:	setVideoPath19(videoPath);		break;
		case 20:	setVideoPath20(videoPath);		break;
		case 21:	setVideoPath21(videoPath);		break;
		case 22:	setVideoPath22(videoPath);		break;
		case 23:	setVideoPath23(videoPath);		break;
		case 24:	setVideoPath24(videoPath);		break;
		case 25:	setVideoPath25(videoPath);		break;
		case 26:	setVideoPath26(videoPath);		break;
		case 27:	setVideoPath27(videoPath);		break;
		case 28:	setVideoPath28(videoPath);		break;
		case 29:	setVideoPath29(videoPath);		break;
		case 30:	setVideoPath30(videoPath);		break;
		case 31:	setVideoPath31(videoPath);		break;
		case 32:	setVideoPath32(videoPath);		break;
		case 33:	setVideoPath33(videoPath);		break;
		case 34:	setVideoPath34(videoPath);		break;
		case 35:	setVideoPath35(videoPath);		break;
		case 36:	setVideoPath36(videoPath);		break;
		case 37:	setVideoPath37(videoPath);		break;
		case 38:	setVideoPath38(videoPath);		break;
		case 39:	setVideoPath39(videoPath);		break;
		case 40:	setVideoPath40(videoPath);		break;
		case 41:	setVideoPath41(videoPath);		break;
		case 42:	setVideoPath42(videoPath);		break;
		case 43:	setVideoPath43(videoPath);		break;
		case 44:	setVideoPath44(videoPath);		break;
		case 45:	setVideoPath45(videoPath);		break;
		case 46:	setVideoPath46(videoPath);		break;
		case 47:	setVideoPath47(videoPath);		break;
		case 48:	setVideoPath48(videoPath);		break;
		case 49:	setVideoPath49(videoPath);		break;
		case 50:	setVideoPath50(videoPath);		break;
		}
	}

	/**
	 *
	 * @param pos
	 * @return
	 */
	public boolean isImageLiveMembersDispFlag(int pos) {
		switch (pos) {
		case 5:		return isImage05LiveMembersDispFlag();
		case 6:		return isImage06LiveMembersDispFlag();
		case 7:		return isImage07LiveMembersDispFlag();
		case 8:		return isImage08LiveMembersDispFlag();
		case 9:		return isImage09LiveMembersDispFlag();
		case 10:	return isImage10LiveMembersDispFlag();
		case 11:	return isImage11LiveMembersDispFlag();
		case 12:	return isImage12LiveMembersDispFlag();
		case 13:	return isImage13LiveMembersDispFlag();
		case 14:	return isImage14LiveMembersDispFlag();
		case 15:	return isImage15LiveMembersDispFlag();
		case 16:	return isImage16LiveMembersDispFlag();
		case 17:	return isImage17LiveMembersDispFlag();
		case 18:	return isImage18LiveMembersDispFlag();
		case 19:	return isImage19LiveMembersDispFlag();
		case 20:	return isImage20LiveMembersDispFlag();
		case 21:	return isImage21LiveMembersDispFlag();
		case 22:	return isImage22LiveMembersDispFlag();
		case 23:	return isImage23LiveMembersDispFlag();
		case 24:	return isImage24LiveMembersDispFlag();
		case 25:	return isImage25LiveMembersDispFlag();
		case 26:	return isImage26LiveMembersDispFlag();
		case 27:	return isImage27LiveMembersDispFlag();
		case 28:	return isImage28LiveMembersDispFlag();
		case 29:	return isImage29LiveMembersDispFlag();
		case 30:	return isImage30LiveMembersDispFlag();
		case 31:	return isImage31LiveMembersDispFlag();
		case 32:	return isImage32LiveMembersDispFlag();
		case 33:	return isImage33LiveMembersDispFlag();
		case 34:	return isImage34LiveMembersDispFlag();
		case 35:	return isImage35LiveMembersDispFlag();
		case 36:	return isImage36LiveMembersDispFlag();
		case 37:	return isImage37LiveMembersDispFlag();
		case 38:	return isImage38LiveMembersDispFlag();
		case 39:	return isImage39LiveMembersDispFlag();
		case 40:	return isImage40LiveMembersDispFlag();
		case 41:	return isImage41LiveMembersDispFlag();
		case 42:	return isImage42LiveMembersDispFlag();
		case 43:	return isImage43LiveMembersDispFlag();
		case 44:	return isImage44LiveMembersDispFlag();
		case 45:	return isImage45LiveMembersDispFlag();
		case 46:	return isImage46LiveMembersDispFlag();
		case 47:	return isImage47LiveMembersDispFlag();
		case 48:	return isImage48LiveMembersDispFlag();
		case 49:	return isImage49LiveMembersDispFlag();
		case 50:	return isImage50LiveMembersDispFlag();
		}
		return false;
	}

	/**
	 *
	 * @param pos
	 * @param imageLiveMembersDispFlag
	 */
	public void setImageLiveMembersDispFlag(int pos, boolean imageLiveMembersDispFlag) {
		switch (pos) {
		case 5:		setImage05LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 6:		setImage06LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 7:		setImage07LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 8:		setImage08LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 9:		setImage09LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 10:	setImage10LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 11:	setImage11LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 12:	setImage12LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 13:	setImage13LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 14:	setImage14LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 15:	setImage15LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 16:	setImage16LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 17:	setImage17LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 18:	setImage18LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 19:	setImage19LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 20:	setImage20LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 21:	setImage21LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 22:	setImage22LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 23:	setImage23LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 24:	setImage24LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 25:	setImage25LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 26:	setImage26LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 27:	setImage27LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 28:	setImage28LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 29:	setImage29LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 30:	setImage30LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 31:	setImage31LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 32:	setImage32LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 33:	setImage33LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 34:	setImage34LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 35:	setImage35LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 36:	setImage36LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 37:	setImage37LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 38:	setImage38LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 39:	setImage39LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 40:	setImage40LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 41:	setImage41LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 42:	setImage42LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 43:	setImage43LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 44:	setImage44LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 45:	setImage45LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 46:	setImage46LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 47:	setImage47LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 48:	setImage48LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 49:	setImage49LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		case 50:	setImage50LiveMembersDispFlag(imageLiveMembersDispFlag);		break;
		}
	}

	/**
	 * @return videoPath01
	 */
	@Column("video_path01")
	public String getVideoPath01() {
		return videoPath01;
	}

	/**
	 * @param videoPath01 セットする videoPath01
	 */
	public void setVideoPath01(String videoPath01) {
		this.videoPath01 = videoPath01;
	}

	/**
	 * @return videoPath02
	 */
	@Column("video_path02")
	public String getVideoPath02() {
		return videoPath02;
	}

	/**
	 * @param videoPath02 セットする videoPath02
	 */
	public void setVideoPath02(String videoPath02) {
		this.videoPath02 = videoPath02;
	}

	/**
	 * @return videoPath03
	 */
	@Column("video_path03")
	public String getVideoPath03() {
		return videoPath03;
	}

	/**
	 * @param videoPath03 セットする videoPath03
	 */
	public void setVideoPath03(String videoPath03) {
		this.videoPath03 = videoPath03;
	}

	/**
	 * @return videoPath04
	 */
	@Column("video_path04")
	public String getVideoPath04() {
		return videoPath04;
	}

	/**
	 * @param videoPath04 セットする videoPath04
	 */
	public void setVideoPath04(String videoPath04) {
		this.videoPath04 = videoPath04;
	}

	/**
	 * @return imagePath05
	 */
	@Column("image_path05")
	public String getImagePath05() {
		return imagePath05;
	}

	/**
	 * @param imagePath05 セットする imagePath05
	 */
	public void setImagePath05(String imagePath05) {
		this.imagePath05 = imagePath05;
	}

	/**
	 * @return image05LiveMembersDispFlag
	 */
	@Column("image05_live_members_disp_flag")
	public boolean isImage05LiveMembersDispFlag() {
		return image05LiveMembersDispFlag;
	}

	/**
	 * @param image05LiveMembersDispFlag セットする image05LiveMembersDispFlag
	 */
	public void setImage05LiveMembersDispFlag(boolean image05LiveMembersDispFlag) {
		this.image05LiveMembersDispFlag = image05LiveMembersDispFlag;
	}

	/**
	 * @return videoPath05
	 */
	@Column("video_path05")
	public String getVideoPath05() {
		return videoPath05;
	}

	/**
	 * @param videoPath05 セットする videoPath05
	 */
	public void setVideoPath05(String videoPath05) {
		this.videoPath05 = videoPath05;
	}

	/**
	 * @return imagePath06
	 */
	@Column("image_path06")
	public String getImagePath06() {
		return imagePath06;
	}

	/**
	 * @param imagePath06 セットする imagePath06
	 */
	public void setImagePath06(String imagePath06) {
		this.imagePath06 = imagePath06;
	}

	/**
	 * @return image06LiveMembersDispFlag
	 */
	@Column("image06_live_members_disp_flag")
	public boolean isImage06LiveMembersDispFlag() {
		return image06LiveMembersDispFlag;
	}

	/**
	 * @param image06LiveMembersDispFlag セットする image06LiveMembersDispFlag
	 */
	public void setImage06LiveMembersDispFlag(boolean image06LiveMembersDispFlag) {
		this.image06LiveMembersDispFlag = image06LiveMembersDispFlag;
	}

	/**
	 * @return videoPath06
	 */
	@Column("video_path06")
	public String getVideoPath06() {
		return videoPath06;
	}

	/**
	 * @param videoPath06 セットする videoPath06
	 */
	public void setVideoPath06(String videoPath06) {
		this.videoPath06 = videoPath06;
	}

	/**
	 * @return imagePath07
	 */
	@Column("image_path07")
	public String getImagePath07() {
		return imagePath07;
	}

	/**
	 * @param imagePath07 セットする imagePath07
	 */
	public void setImagePath07(String imagePath07) {
		this.imagePath07 = imagePath07;
	}

	/**
	 * @return image07LiveMembersDispFlag
	 */
	@Column("image07_live_members_disp_flag")
	public boolean isImage07LiveMembersDispFlag() {
		return image07LiveMembersDispFlag;
	}

	/**
	 * @param image07LiveMembersDispFlag セットする image07LiveMembersDispFlag
	 */
	public void setImage07LiveMembersDispFlag(boolean image07LiveMembersDispFlag) {
		this.image07LiveMembersDispFlag = image07LiveMembersDispFlag;
	}

	/**
	 * @return videoPath07
	 */
	@Column("video_path07")
	public String getVideoPath07() {
		return videoPath07;
	}

	/**
	 * @param videoPath07 セットする videoPath07
	 */
	public void setVideoPath07(String videoPath07) {
		this.videoPath07 = videoPath07;
	}

	/**
	 * @return imagePath08
	 */
	@Column("image_path08")
	public String getImagePath08() {
		return imagePath08;
	}

	/**
	 * @param imagePath08 セットする imagePath08
	 */
	public void setImagePath08(String imagePath08) {
		this.imagePath08 = imagePath08;
	}

	/**
	 * @return image08LiveMembersDispFlag
	 */
	@Column("image08_live_members_disp_flag")
	public boolean isImage08LiveMembersDispFlag() {
		return image08LiveMembersDispFlag;
	}

	/**
	 * @param image08LiveMembersDispFlag セットする image08LiveMembersDispFlag
	 */
	public void setImage08LiveMembersDispFlag(boolean image08LiveMembersDispFlag) {
		this.image08LiveMembersDispFlag = image08LiveMembersDispFlag;
	}

	/**
	 * @return videoPath08
	 */
	@Column("video_path08")
	public String getVideoPath08() {
		return videoPath08;
	}

	/**
	 * @param videoPath08 セットする videoPath08
	 */
	public void setVideoPath08(String videoPath08) {
		this.videoPath08 = videoPath08;
	}

	/**
	 * @return imagePath09
	 */
	@Column("image_path09")
	public String getImagePath09() {
		return imagePath09;
	}

	/**
	 * @param imagePath09 セットする imagePath09
	 */
	public void setImagePath09(String imagePath09) {
		this.imagePath09 = imagePath09;
	}

	/**
	 * @return image09LiveMembersDispFlag
	 */
	@Column("image09_live_members_disp_flag")
	public boolean isImage09LiveMembersDispFlag() {
		return image09LiveMembersDispFlag;
	}

	/**
	 * @param image09LiveMembersDispFlag セットする image09LiveMembersDispFlag
	 */
	public void setImage09LiveMembersDispFlag(boolean image09LiveMembersDispFlag) {
		this.image09LiveMembersDispFlag = image09LiveMembersDispFlag;
	}

	/**
	 * @return videoPath09
	 */
	@Column("video_path09")
	public String getVideoPath09() {
		return videoPath09;
	}

	/**
	 * @param videoPath09 セットする videoPath09
	 */
	public void setVideoPath09(String videoPath09) {
		this.videoPath09 = videoPath09;
	}

	/**
	 * @return imagePath10
	 */
	@Column("image_path10")
	public String getImagePath10() {
		return imagePath10;
	}

	/**
	 * @param imagePath10 セットする imagePath10
	 */
	public void setImagePath10(String imagePath10) {
		this.imagePath10 = imagePath10;
	}

	/**
	 * @return image10LiveMembersDispFlag
	 */
	@Column("image10_live_members_disp_flag")
	public boolean isImage10LiveMembersDispFlag() {
		return image10LiveMembersDispFlag;
	}

	/**
	 * @param image10LiveMembersDispFlag セットする image10LiveMembersDispFlag
	 */
	public void setImage10LiveMembersDispFlag(boolean image10LiveMembersDispFlag) {
		this.image10LiveMembersDispFlag = image10LiveMembersDispFlag;
	}

	/**
	 * @return videoPath10
	 */
	@Column("video_path10")
	public String getVideoPath10() {
		return videoPath10;
	}

	/**
	 * @param videoPath10 セットする videoPath10
	 */
	public void setVideoPath10(String videoPath10) {
		this.videoPath10 = videoPath10;
	}

	/**
	 * @return imagePath11
	 */
	@Column("image_path11")
	public String getImagePath11() {
		return imagePath11;
	}

	/**
	 * @param imagePath11 セットする imagePath11
	 */
	public void setImagePath11(String imagePath11) {
		this.imagePath11 = imagePath11;
	}

	/**
	 * @return image11LiveMembersDispFlag
	 */
	@Column("image11_live_members_disp_flag")
	public boolean isImage11LiveMembersDispFlag() {
		return image11LiveMembersDispFlag;
	}

	/**
	 * @param image11LiveMembersDispFlag セットする image11LiveMembersDispFlag
	 */
	public void setImage11LiveMembersDispFlag(boolean image11LiveMembersDispFlag) {
		this.image11LiveMembersDispFlag = image11LiveMembersDispFlag;
	}

	/**
	 * @return videoPath11
	 */
	@Column("video_path11")
	public String getVideoPath11() {
		return videoPath11;
	}

	/**
	 * @param videoPath11 セットする videoPath11
	 */
	public void setVideoPath11(String videoPath11) {
		this.videoPath11 = videoPath11;
	}

	/**
	 * @return imagePath12
	 */
	@Column("image_path12")
	public String getImagePath12() {
		return imagePath12;
	}

	/**
	 * @param imagePath12 セットする imagePath12
	 */
	public void setImagePath12(String imagePath12) {
		this.imagePath12 = imagePath12;
	}

	/**
	 * @return image12LiveMembersDispFlag
	 */
	@Column("image12_live_members_disp_flag")
	public boolean isImage12LiveMembersDispFlag() {
		return image12LiveMembersDispFlag;
	}

	/**
	 * @param image12LiveMembersDispFlag セットする image12LiveMembersDispFlag
	 */
	public void setImage12LiveMembersDispFlag(boolean image12LiveMembersDispFlag) {
		this.image12LiveMembersDispFlag = image12LiveMembersDispFlag;
	}

	/**
	 * @return videoPath12
	 */
	@Column("video_path12")
	public String getVideoPath12() {
		return videoPath12;
	}

	/**
	 * @param videoPath12 セットする videoPath12
	 */
	public void setVideoPath12(String videoPath12) {
		this.videoPath12 = videoPath12;
	}

	/**
	 * @return imagePath13
	 */
	@Column("image_path13")
	public String getImagePath13() {
		return imagePath13;
	}

	/**
	 * @param imagePath13 セットする imagePath13
	 */
	public void setImagePath13(String imagePath13) {
		this.imagePath13 = imagePath13;
	}

	/**
	 * @return image13LiveMembersDispFlag
	 */
	@Column("image13_live_members_disp_flag")
	public boolean isImage13LiveMembersDispFlag() {
		return image13LiveMembersDispFlag;
	}

	/**
	 * @param image13LiveMembersDispFlag セットする image13LiveMembersDispFlag
	 */
	public void setImage13LiveMembersDispFlag(boolean image13LiveMembersDispFlag) {
		this.image13LiveMembersDispFlag = image13LiveMembersDispFlag;
	}

	/**
	 * @return videoPath13
	 */
	@Column("video_path13")
	public String getVideoPath13() {
		return videoPath13;
	}

	/**
	 * @param videoPath13 セットする videoPath13
	 */
	public void setVideoPath13(String videoPath13) {
		this.videoPath13 = videoPath13;
	}

	/**
	 * @return imagePath14
	 */
	@Column("image_path14")
	public String getImagePath14() {
		return imagePath14;
	}

	/**
	 * @param imagePath14 セットする imagePath14
	 */
	public void setImagePath14(String imagePath14) {
		this.imagePath14 = imagePath14;
	}

	/**
	 * @return image14LiveMembersDispFlag
	 */
	@Column("image14_live_members_disp_flag")
	public boolean isImage14LiveMembersDispFlag() {
		return image14LiveMembersDispFlag;
	}

	/**
	 * @param image14LiveMembersDispFlag セットする image14LiveMembersDispFlag
	 */
	public void setImage14LiveMembersDispFlag(boolean image14LiveMembersDispFlag) {
		this.image14LiveMembersDispFlag = image14LiveMembersDispFlag;
	}

	/**
	 * @return videoPath14
	 */
	@Column("video_path14")
	public String getVideoPath14() {
		return videoPath14;
	}

	/**
	 * @param videoPath14 セットする videoPath14
	 */
	public void setVideoPath14(String videoPath14) {
		this.videoPath14 = videoPath14;
	}

	/**
	 * @return imagePath15
	 */
	@Column("image_path15")
	public String getImagePath15() {
		return imagePath15;
	}

	/**
	 * @param imagePath15 セットする imagePath15
	 */
	public void setImagePath15(String imagePath15) {
		this.imagePath15 = imagePath15;
	}

	/**
	 * @return image15LiveMembersDispFlag
	 */
	@Column("image15_live_members_disp_flag")
	public boolean isImage15LiveMembersDispFlag() {
		return image15LiveMembersDispFlag;
	}

	/**
	 * @param image15LiveMembersDispFlag セットする image15LiveMembersDispFlag
	 */
	public void setImage15LiveMembersDispFlag(boolean image15LiveMembersDispFlag) {
		this.image15LiveMembersDispFlag = image15LiveMembersDispFlag;
	}

	/**
	 * @return videoPath15
	 */
	@Column("video_path15")
	public String getVideoPath15() {
		return videoPath15;
	}

	/**
	 * @param videoPath15 セットする videoPath15
	 */
	public void setVideoPath15(String videoPath15) {
		this.videoPath15 = videoPath15;
	}

	/**
	 * @return imagePath16
	 */
	@Column("image_path16")
	public String getImagePath16() {
		return imagePath16;
	}

	/**
	 * @param imagePath16 セットする imagePath16
	 */
	public void setImagePath16(String imagePath16) {
		this.imagePath16 = imagePath16;
	}

	/**
	 * @return image16LiveMembersDispFlag
	 */
	@Column("image16_live_members_disp_flag")
	public boolean isImage16LiveMembersDispFlag() {
		return image16LiveMembersDispFlag;
	}

	/**
	 * @param image16LiveMembersDispFlag セットする image16LiveMembersDispFlag
	 */
	public void setImage16LiveMembersDispFlag(boolean image16LiveMembersDispFlag) {
		this.image16LiveMembersDispFlag = image16LiveMembersDispFlag;
	}

	/**
	 * @return videoPath16
	 */
	@Column("video_path16")
	public String getVideoPath16() {
		return videoPath16;
	}

	/**
	 * @param videoPath16 セットする videoPath16
	 */
	public void setVideoPath16(String videoPath16) {
		this.videoPath16 = videoPath16;
	}

	/**
	 * @return imagePath17
	 */
	@Column("image_path17")
	public String getImagePath17() {
		return imagePath17;
	}

	/**
	 * @param imagePath17 セットする imagePath17
	 */
	public void setImagePath17(String imagePath17) {
		this.imagePath17 = imagePath17;
	}

	/**
	 * @return image17LiveMembersDispFlag
	 */
	@Column("image17_live_members_disp_flag")
	public boolean isImage17LiveMembersDispFlag() {
		return image17LiveMembersDispFlag;
	}

	/**
	 * @param image17LiveMembersDispFlag セットする image17LiveMembersDispFlag
	 */
	public void setImage17LiveMembersDispFlag(boolean image17LiveMembersDispFlag) {
		this.image17LiveMembersDispFlag = image17LiveMembersDispFlag;
	}

	/**
	 * @return videoPath17
	 */
	@Column("video_path17")
	public String getVideoPath17() {
		return videoPath17;
	}

	/**
	 * @param videoPath17 セットする videoPath17
	 */
	public void setVideoPath17(String videoPath17) {
		this.videoPath17 = videoPath17;
	}

	/**
	 * @return imagePath18
	 */
	@Column("image_path18")
	public String getImagePath18() {
		return imagePath18;
	}

	/**
	 * @param imagePath18 セットする imagePath18
	 */
	public void setImagePath18(String imagePath18) {
		this.imagePath18 = imagePath18;
	}

	/**
	 * @return image18LiveMembersDispFlag
	 */
	@Column("image18_live_members_disp_flag")
	public boolean isImage18LiveMembersDispFlag() {
		return image18LiveMembersDispFlag;
	}

	/**
	 * @param image18LiveMembersDispFlag セットする image18LiveMembersDispFlag
	 */
	public void setImage18LiveMembersDispFlag(boolean image18LiveMembersDispFlag) {
		this.image18LiveMembersDispFlag = image18LiveMembersDispFlag;
	}

	/**
	 * @return videoPath18
	 */
	@Column("video_path18")
	public String getVideoPath18() {
		return videoPath18;
	}

	/**
	 * @param videoPath18 セットする videoPath18
	 */
	public void setVideoPath18(String videoPath18) {
		this.videoPath18 = videoPath18;
	}

	/**
	 * @return imagePath19
	 */
	@Column("image_path19")
	public String getImagePath19() {
		return imagePath19;
	}

	/**
	 * @param imagePath19 セットする imagePath19
	 */
	public void setImagePath19(String imagePath19) {
		this.imagePath19 = imagePath19;
	}

	/**
	 * @return image19LiveMembersDispFlag
	 */
	@Column("image19_live_members_disp_flag")
	public boolean isImage19LiveMembersDispFlag() {
		return image19LiveMembersDispFlag;
	}

	/**
	 * @param image19LiveMembersDispFlag セットする image19LiveMembersDispFlag
	 */
	public void setImage19LiveMembersDispFlag(boolean image19LiveMembersDispFlag) {
		this.image19LiveMembersDispFlag = image19LiveMembersDispFlag;
	}

	/**
	 * @return videoPath19
	 */
	@Column("video_path19")
	public String getVideoPath19() {
		return videoPath19;
	}

	/**
	 * @param videoPath19 セットする videoPath19
	 */
	public void setVideoPath19(String videoPath19) {
		this.videoPath19 = videoPath19;
	}

	/**
	 * @return imagePath20
	 */
	@Column("image_path20")
	public String getImagePath20() {
		return imagePath20;
	}

	/**
	 * @param imagePath20 セットする imagePath20
	 */
	public void setImagePath20(String imagePath20) {
		this.imagePath20 = imagePath20;
	}

	/**
	 * @return image20LiveMembersDispFlag
	 */
	@Column("image20_live_members_disp_flag")
	public boolean isImage20LiveMembersDispFlag() {
		return image20LiveMembersDispFlag;
	}

	/**
	 * @param image20LiveMembersDispFlag セットする image20LiveMembersDispFlag
	 */
	public void setImage20LiveMembersDispFlag(boolean image20LiveMembersDispFlag) {
		this.image20LiveMembersDispFlag = image20LiveMembersDispFlag;
	}

	/**
	 * @return videoPath20
	 */
	@Column("video_path20")
	public String getVideoPath20() {
		return videoPath20;
	}

	/**
	 * @param videoPath20 セットする videoPath20
	 */
	public void setVideoPath20(String videoPath20) {
		this.videoPath20 = videoPath20;
	}

	/**
	 * @return imagePath21
	 */
	@Column("image_path21")
	public String getImagePath21() {
		return imagePath21;
	}

	/**
	 * @param imagePath21 セットする imagePath21
	 */
	public void setImagePath21(String imagePath21) {
		this.imagePath21 = imagePath21;
	}

	/**
	 * @return image21LiveMembersDispFlag
	 */
	@Column("image21_live_members_disp_flag")
	public boolean isImage21LiveMembersDispFlag() {
		return image21LiveMembersDispFlag;
	}

	/**
	 * @param image21LiveMembersDispFlag セットする image21LiveMembersDispFlag
	 */
	public void setImage21LiveMembersDispFlag(boolean image21LiveMembersDispFlag) {
		this.image21LiveMembersDispFlag = image21LiveMembersDispFlag;
	}

	/**
	 * @return videoPath21
	 */
	@Column("video_path21")
	public String getVideoPath21() {
		return videoPath21;
	}

	/**
	 * @param videoPath21 セットする videoPath21
	 */
	public void setVideoPath21(String videoPath21) {
		this.videoPath21 = videoPath21;
	}

	/**
	 * @return imagePath22
	 */
	@Column("image_path22")
	public String getImagePath22() {
		return imagePath22;
	}

	/**
	 * @param imagePath22 セットする imagePath22
	 */
	public void setImagePath22(String imagePath22) {
		this.imagePath22 = imagePath22;
	}

	/**
	 * @return image22LiveMembersDispFlag
	 */
	@Column("image22_live_members_disp_flag")
	public boolean isImage22LiveMembersDispFlag() {
		return image22LiveMembersDispFlag;
	}

	/**
	 * @param Image22LiveMembersDispFlag セットする Image22LiveMembersDispFlag
	 */
	public void setImage22LiveMembersDispFlag(boolean Image22LiveMembersDispFlag) {
		this.image22LiveMembersDispFlag = Image22LiveMembersDispFlag;
	}

	/**
	 * @return videoPath22
	 */
	@Column("video_path22")
	public String getVideoPath22() {
		return videoPath22;
	}

	/**
	 * @param videoPath22 セットする videoPath22
	 */
	public void setVideoPath22(String videoPath22) {
		this.videoPath22 = videoPath22;
	}

	/**
	 * @return imagePath23
	 */
	@Column("image_path23")
	public String getImagePath23() {
		return imagePath23;
	}

	/**
	 * @param imagePath23 セットする imagePath23
	 */
	public void setImagePath23(String imagePath23) {
		this.imagePath23 = imagePath23;
	}

	/**
	 * @return image23LiveMembersDispFlag
	 */
	@Column("image23_live_members_disp_flag")
	public boolean isImage23LiveMembersDispFlag() {
		return image23LiveMembersDispFlag;
	}

	/**
	 * @param Image23LiveMembersDispFlag セットする Image23LiveMembersDispFlag
	 */
	public void setImage23LiveMembersDispFlag(boolean Image23LiveMembersDispFlag) {
		this.image23LiveMembersDispFlag = Image23LiveMembersDispFlag;
	}

	/**
	 * @return videoPath23
	 */
	@Column("video_path23")
	public String getVideoPath23() {
		return videoPath23;
	}

	/**
	 * @param videoPath23 セットする videoPath23
	 */
	public void setVideoPath23(String videoPath23) {
		this.videoPath23 = videoPath23;
	}

	/**
	 * @return imagePath24
	 */
	@Column("image_path24")
	public String getImagePath24() {
		return imagePath24;
	}

	/**
	 * @param imagePath24 セットする imagePath24
	 */
	public void setImagePath24(String imagePath24) {
		this.imagePath24 = imagePath24;
	}

	/**
	 * @return image24LiveMembersDispFlag
	 */
	@Column("image24_live_members_disp_flag")
	public boolean isImage24LiveMembersDispFlag() {
		return image24LiveMembersDispFlag;
	}

	/**
	 * @param Image24LiveMembersDispFlag セットする Image24LiveMembersDispFlag
	 */
	public void setImage24LiveMembersDispFlag(boolean Image24LiveMembersDispFlag) {
		this.image24LiveMembersDispFlag = Image24LiveMembersDispFlag;
	}

	/**
	 * @return videoPath24
	 */
	@Column("video_path24")
	public String getVideoPath24() {
		return videoPath24;
	}

	/**
	 * @param videoPath24 セットする videoPath24
	 */
	public void setVideoPath24(String videoPath24) {
		this.videoPath24 = videoPath24;
	}

	/**
	 * @return imagePath25
	 */
	@Column("image_path25")
	public String getImagePath25() {
		return imagePath25;
	}

	/**
	 * @param imagePath25 セットする imagePath25
	 */
	public void setImagePath25(String imagePath25) {
		this.imagePath25 = imagePath25;
	}

	/**
	 * @return image25LiveMembersDispFlag
	 */
	@Column("image25_live_members_disp_flag")
	public boolean isImage25LiveMembersDispFlag() {
		return image25LiveMembersDispFlag;
	}

	/**
	 * @param Image25LiveMembersDispFlag セットする Image25LiveMembersDispFlag
	 */
	public void setImage25LiveMembersDispFlag(boolean Image25LiveMembersDispFlag) {
		this.image25LiveMembersDispFlag = Image25LiveMembersDispFlag;
	}

	/**
	 * @return videoPath25
	 */
	@Column("video_path25")
	public String getVideoPath25() {
		return videoPath25;
	}

	/**
	 * @param videoPath25 セットする videoPath25
	 */
	public void setVideoPath25(String videoPath25) {
		this.videoPath25 = videoPath25;
	}

	/**
	 * @return imagePath26
	 */
	@Column("image_path26")
	public String getImagePath26() {
		return imagePath26;
	}

	/**
	 * @param imagePath26 セットする imagePath26
	 */
	public void setImagePath26(String imagePath26) {
		this.imagePath26 = imagePath26;
	}

	/**
	 * @return image26LiveMembersDispFlag
	 */
	@Column("image26_live_members_disp_flag")
	public boolean isImage26LiveMembersDispFlag() {
		return image26LiveMembersDispFlag;
	}

	/**
	 * @param Image26LiveMembersDispFlag セットする Image26LiveMembersDispFlag
	 */
	public void setImage26LiveMembersDispFlag(boolean Image26LiveMembersDispFlag) {
		this.image26LiveMembersDispFlag = Image26LiveMembersDispFlag;
	}

	/**
	 * @return videoPath26
	 */
	@Column("video_path26")
	public String getVideoPath26() {
		return videoPath26;
	}

	/**
	 * @param videoPath26 セットする videoPath26
	 */
	public void setVideoPath26(String videoPath26) {
		this.videoPath26 = videoPath26;
	}

	/**
	 * @return imagePath27
	 */
	@Column("image_path27")
	public String getImagePath27() {
		return imagePath27;
	}

	/**
	 * @param imagePath27 セットする imagePath27
	 */
	public void setImagePath27(String imagePath27) {
		this.imagePath27 = imagePath27;
	}

	/**
	 * @return image27LiveMembersDispFlag
	 */
	@Column("image27_live_members_disp_flag")
	public boolean isImage27LiveMembersDispFlag() {
		return image27LiveMembersDispFlag;
	}

	/**
	 * @param Image27LiveMembersDispFlag セットする Image27LiveMembersDispFlag
	 */
	public void setImage27LiveMembersDispFlag(boolean Image27LiveMembersDispFlag) {
		this.image27LiveMembersDispFlag = Image27LiveMembersDispFlag;
	}

	/**
	 * @return videoPath27
	 */
	@Column("video_path27")
	public String getVideoPath27() {
		return videoPath27;
	}

	/**
	 * @param videoPath27 セットする videoPath27
	 */
	public void setVideoPath27(String videoPath27) {
		this.videoPath27 = videoPath27;
	}

	/**
	 * @return imagePath28
	 */
	@Column("image_path28")
	public String getImagePath28() {
		return imagePath28;
	}

	/**
	 * @param imagePath28 セットする imagePath28
	 */
	public void setImagePath28(String imagePath28) {
		this.imagePath28 = imagePath28;
	}

	/**
	 * @return image28LiveMembersDispFlag
	 */
	@Column("image28_live_members_disp_flag")
	public boolean isImage28LiveMembersDispFlag() {
		return image28LiveMembersDispFlag;
	}

	/**
	 * @param Image28LiveMembersDispFlag セットする Image28LiveMembersDispFlag
	 */
	public void setImage28LiveMembersDispFlag(boolean Image28LiveMembersDispFlag) {
		this.image28LiveMembersDispFlag = Image28LiveMembersDispFlag;
	}

	/**
	 * @return videoPath28
	 */
	@Column("video_path28")
	public String getVideoPath28() {
		return videoPath28;
	}

	/**
	 * @param videoPath28 セットする videoPath28
	 */
	public void setVideoPath28(String videoPath28) {
		this.videoPath28 = videoPath28;
	}

	/**
	 * @return imagePath29
	 */
	@Column("image_path29")
	public String getImagePath29() {
		return imagePath29;
	}

	/**
	 * @param imagePath29 セットする imagePath29
	 */
	public void setImagePath29(String imagePath29) {
		this.imagePath29 = imagePath29;
	}

	/**
	 * @return image29LiveMembersDispFlag
	 */
	@Column("image29_live_members_disp_flag")
	public boolean isImage29LiveMembersDispFlag() {
		return image29LiveMembersDispFlag;
	}

	/**
	 * @param Image29LiveMembersDispFlag セットする Image29LiveMembersDispFlag
	 */
	public void setImage29LiveMembersDispFlag(boolean Image29LiveMembersDispFlag) {
		this.image29LiveMembersDispFlag = Image29LiveMembersDispFlag;
	}

	/**
	 * @return videoPath29
	 */
	@Column("video_path29")
	public String getVideoPath29() {
		return videoPath29;
	}

	/**
	 * @param videoPath29 セットする videoPath29
	 */
	public void setVideoPath29(String videoPath29) {
		this.videoPath29 = videoPath29;
	}

	/**
	 * @return imagePath30
	 */
	@Column("image_path30")
	public String getImagePath30() {
		return imagePath30;
	}

	/**
	 * @param imagePath30 セットする imagePath30
	 */
	public void setImagePath30(String imagePath30) {
		this.imagePath30 = imagePath30;
	}

	/**
	 * @return image30LiveMembersDispFlag
	 */
	@Column("image30_live_members_disp_flag")
	public boolean isImage30LiveMembersDispFlag() {
		return image30LiveMembersDispFlag;
	}

	/**
	 * @param image30LiveMembersDispFlag セットする image30LiveMembersDispFlag
	 */
	public void setImage30LiveMembersDispFlag(boolean image30LiveMembersDispFlag) {
		this.image30LiveMembersDispFlag = image30LiveMembersDispFlag;
	}

	/**
	 * @return videoPath30
	 */
	@Column("video_path30")
	public String getVideoPath30() {
		return videoPath30;
	}

	/**
	 * @param videoPath30 セットする videoPath30
	 */
	public void setVideoPath30(String videoPath30) {
		this.videoPath30 = videoPath30;
	}

	/**
	 * @return imagePath31
	 */
	@Column("image_path31")
	public String getImagePath31() {
		return imagePath31;
	}

	/**
	 * @param imagePath31 セットする imagePath31
	 */
	public void setImagePath31(String imagePath31) {
		this.imagePath31 = imagePath31;
	}

	/**
	 * @return image31LiveMembersDispFlag
	 */
	@Column("image31_live_members_disp_flag")
	public boolean isImage31LiveMembersDispFlag() {
		return image31LiveMembersDispFlag;
	}

	/**
	 * @param image31LiveMembersDispFlag セットする image31LiveMembersDispFlag
	 */
	public void setImage31LiveMembersDispFlag(boolean image31LiveMembersDispFlag) {
		this.image31LiveMembersDispFlag = image31LiveMembersDispFlag;
	}

	/**
	 * @return videoPath31
	 */
	@Column("video_path31")
	public String getVideoPath31() {
		return videoPath31;
	}

	/**
	 * @param videoPath31 セットする videoPath31
	 */
	public void setVideoPath31(String videoPath31) {
		this.videoPath31 = videoPath31;
	}

	/**
	 * @return imagePath32
	 */
	@Column("image_path32")
	public String getImagePath32() {
		return imagePath32;
	}

	/**
	 * @param imagePath32 セットする imagePath32
	 */
	public void setImagePath32(String imagePath32) {
		this.imagePath32 = imagePath32;
	}

	/**
	 * @return image32LiveMembersDispFlag
	 */
	@Column("image32_live_members_disp_flag")
	public boolean isImage32LiveMembersDispFlag() {
		return image32LiveMembersDispFlag;
	}

	/**
	 * @param Image32LiveMembersDispFlag セットする Image32LiveMembersDispFlag
	 */
	public void setImage32LiveMembersDispFlag(boolean Image32LiveMembersDispFlag) {
		this.image32LiveMembersDispFlag = Image32LiveMembersDispFlag;
	}

	/**
	 * @return videoPath32
	 */
	@Column("video_path32")
	public String getVideoPath32() {
		return videoPath32;
	}

	/**
	 * @param videoPath32 セットする videoPath32
	 */
	public void setVideoPath32(String videoPath32) {
		this.videoPath32 = videoPath32;
	}

	/**
	 * @return imagePath33
	 */
	@Column("image_path33")
	public String getImagePath33() {
		return imagePath33;
	}

	/**
	 * @param imagePath33 セットする imagePath33
	 */
	public void setImagePath33(String imagePath33) {
		this.imagePath33 = imagePath33;
	}

	/**
	 * @return image33LiveMembersDispFlag
	 */
	@Column("image33_live_members_disp_flag")
	public boolean isImage33LiveMembersDispFlag() {
		return image33LiveMembersDispFlag;
	}

	/**
	 * @param Image33LiveMembersDispFlag セットする Image33LiveMembersDispFlag
	 */
	public void setImage33LiveMembersDispFlag(boolean Image33LiveMembersDispFlag) {
		this.image33LiveMembersDispFlag = Image33LiveMembersDispFlag;
	}

	/**
	 * @return videoPath33
	 */
	@Column("video_path33")
	public String getVideoPath33() {
		return videoPath33;
	}

	/**
	 * @param videoPath33 セットする videoPath33
	 */
	public void setVideoPath33(String videoPath33) {
		this.videoPath33 = videoPath33;
	}

	/**
	 * @return imagePath34
	 */
	@Column("image_path34")
	public String getImagePath34() {
		return imagePath34;
	}

	/**
	 * @param imagePath34 セットする imagePath34
	 */
	public void setImagePath34(String imagePath34) {
		this.imagePath34 = imagePath34;
	}

	/**
	 * @return image34LiveMembersDispFlag
	 */
	@Column("image34_live_members_disp_flag")
	public boolean isImage34LiveMembersDispFlag() {
		return image34LiveMembersDispFlag;
	}

	/**
	 * @param Image34LiveMembersDispFlag セットする Image34LiveMembersDispFlag
	 */
	public void setImage34LiveMembersDispFlag(boolean Image34LiveMembersDispFlag) {
		this.image34LiveMembersDispFlag = Image34LiveMembersDispFlag;
	}

	/**
	 * @return videoPath34
	 */
	@Column("video_path34")
	public String getVideoPath34() {
		return videoPath34;
	}

	/**
	 * @param videoPath34 セットする videoPath34
	 */
	public void setVideoPath34(String videoPath34) {
		this.videoPath34 = videoPath34;
	}

	/**
	 * @return imagePath35
	 */
	@Column("image_path35")
	public String getImagePath35() {
		return imagePath35;
	}

	/**
	 * @param imagePath35 セットする imagePath35
	 */
	public void setImagePath35(String imagePath35) {
		this.imagePath35 = imagePath35;
	}

	/**
	 * @return image35LiveMembersDispFlag
	 */
	@Column("image35_live_members_disp_flag")
	public boolean isImage35LiveMembersDispFlag() {
		return image35LiveMembersDispFlag;
	}

	/**
	 * @param Image35LiveMembersDispFlag セットする Image35LiveMembersDispFlag
	 */
	public void setImage35LiveMembersDispFlag(boolean Image35LiveMembersDispFlag) {
		this.image35LiveMembersDispFlag = Image35LiveMembersDispFlag;
	}

	/**
	 * @return videoPath35
	 */
	@Column("video_path35")
	public String getVideoPath35() {
		return videoPath35;
	}

	/**
	 * @param videoPath35 セットする videoPath35
	 */
	public void setVideoPath35(String videoPath35) {
		this.videoPath35 = videoPath35;
	}

	/**
	 * @return imagePath36
	 */
	@Column("image_path36")
	public String getImagePath36() {
		return imagePath36;
	}

	/**
	 * @param imagePath36 セットする imagePath36
	 */
	public void setImagePath36(String imagePath36) {
		this.imagePath36 = imagePath36;
	}

	/**
	 * @return image36LiveMembersDispFlag
	 */
	@Column("image36_live_members_disp_flag")
	public boolean isImage36LiveMembersDispFlag() {
		return image36LiveMembersDispFlag;
	}

	/**
	 * @param Image36LiveMembersDispFlag セットする Image36LiveMembersDispFlag
	 */
	public void setImage36LiveMembersDispFlag(boolean Image36LiveMembersDispFlag) {
		this.image36LiveMembersDispFlag = Image36LiveMembersDispFlag;
	}

	/**
	 * @return videoPath36
	 */
	@Column("video_path36")
	public String getVideoPath36() {
		return videoPath36;
	}

	/**
	 * @param videoPath36 セットする videoPath36
	 */
	public void setVideoPath36(String videoPath36) {
		this.videoPath36 = videoPath36;
	}

	/**
	 * @return imagePath37
	 */
	@Column("image_path37")
	public String getImagePath37() {
		return imagePath37;
	}

	/**
	 * @param imagePath37 セットする imagePath37
	 */
	public void setImagePath37(String imagePath37) {
		this.imagePath37 = imagePath37;
	}

	/**
	 * @return image37LiveMembersDispFlag
	 */
	@Column("image37_live_members_disp_flag")
	public boolean isImage37LiveMembersDispFlag() {
		return image37LiveMembersDispFlag;
	}

	/**
	 * @param Image37LiveMembersDispFlag セットする Image37LiveMembersDispFlag
	 */
	public void setImage37LiveMembersDispFlag(boolean Image37LiveMembersDispFlag) {
		this.image37LiveMembersDispFlag = Image37LiveMembersDispFlag;
	}

	/**
	 * @return videoPath37
	 */
	@Column("video_path37")
	public String getVideoPath37() {
		return videoPath37;
	}

	/**
	 * @param videoPath37 セットする videoPath37
	 */
	public void setVideoPath37(String videoPath37) {
		this.videoPath37 = videoPath37;
	}

	/**
	 * @return imagePath38
	 */
	@Column("image_path38")
	public String getImagePath38() {
		return imagePath38;
	}

	/**
	 * @param imagePath38 セットする imagePath38
	 */
	public void setImagePath38(String imagePath38) {
		this.imagePath38 = imagePath38;
	}

	/**
	 * @return image38LiveMembersDispFlag
	 */
	@Column("image38_live_members_disp_flag")
	public boolean isImage38LiveMembersDispFlag() {
		return image38LiveMembersDispFlag;
	}

	/**
	 * @param Image38LiveMembersDispFlag セットする Image38LiveMembersDispFlag
	 */
	public void setImage38LiveMembersDispFlag(boolean Image38LiveMembersDispFlag) {
		this.image38LiveMembersDispFlag = Image38LiveMembersDispFlag;
	}

	/**
	 * @return videoPath38
	 */
	@Column("video_path38")
	public String getVideoPath38() {
		return videoPath38;
	}

	/**
	 * @param videoPath38 セットする videoPath38
	 */
	public void setVideoPath38(String videoPath38) {
		this.videoPath38 = videoPath38;
	}

	/**
	 * @return imagePath39
	 */
	@Column("image_path39")
	public String getImagePath39() {
		return imagePath39;
	}

	/**
	 * @param imagePath39 セットする imagePath39
	 */
	public void setImagePath39(String imagePath39) {
		this.imagePath39 = imagePath39;
	}

	/**
	 * @return image39LiveMembersDispFlag
	 */
	@Column("image39_live_members_disp_flag")
	public boolean isImage39LiveMembersDispFlag() {
		return image39LiveMembersDispFlag;
	}

	/**
	 * @param Image39LiveMembersDispFlag セットする Image39LiveMembersDispFlag
	 */
	public void setImage39LiveMembersDispFlag(boolean Image39LiveMembersDispFlag) {
		this.image39LiveMembersDispFlag = Image39LiveMembersDispFlag;
	}

	/**
	 * @return videoPath39
	 */
	@Column("video_path39")
	public String getVideoPath39() {
		return videoPath39;
	}

	/**
	 * @param videoPath39 セットする videoPath39
	 */
	public void setVideoPath39(String videoPath39) {
		this.videoPath39 = videoPath39;
	}

	/**
	 * @return imagePath40
	 */
	@Column("image_path40")
	public String getImagePath40() {
		return imagePath40;
	}

	/**
	 * @param imagePath40 セットする imagePath40
	 */
	public void setImagePath40(String imagePath40) {
		this.imagePath40 = imagePath40;
	}

	/**
	 * @return image40LiveMembersDispFlag
	 */
	@Column("image40_live_members_disp_flag")
	public boolean isImage40LiveMembersDispFlag() {
		return image40LiveMembersDispFlag;
	}

	/**
	 * @param image40LiveMembersDispFlag セットする image40LiveMembersDispFlag
	 */
	public void setImage40LiveMembersDispFlag(boolean image40LiveMembersDispFlag) {
		this.image40LiveMembersDispFlag = image40LiveMembersDispFlag;
	}

	/**
	 * @return videoPath40
	 */
	@Column("video_path40")
	public String getVideoPath40() {
		return videoPath40;
	}

	/**
	 * @param videoPath40 セットする videoPath40
	 */
	public void setVideoPath40(String videoPath40) {
		this.videoPath40 = videoPath40;
	}

	/**
	 * @return imagePath41
	 */
	@Column("image_path41")
	public String getImagePath41() {
		return imagePath41;
	}

	/**
	 * @param imagePath41 セットする imagePath41
	 */
	public void setImagePath41(String imagePath41) {
		this.imagePath41 = imagePath41;
	}

	/**
	 * @return image41LiveMembersDispFlag
	 */
	@Column("image41_live_members_disp_flag")
	public boolean isImage41LiveMembersDispFlag() {
		return image41LiveMembersDispFlag;
	}

	/**
	 * @param image41LiveMembersDispFlag セットする image41LiveMembersDispFlag
	 */
	public void setImage41LiveMembersDispFlag(boolean image41LiveMembersDispFlag) {
		this.image41LiveMembersDispFlag = image41LiveMembersDispFlag;
	}

	/**
	 * @return videoPath41
	 */
	@Column("video_path41")
	public String getVideoPath41() {
		return videoPath41;
	}

	/**
	 * @param videoPath41 セットする videoPath41
	 */
	public void setVideoPath41(String videoPath41) {
		this.videoPath41 = videoPath41;
	}

	/**
	 * @return imagePath42
	 */
	@Column("image_path42")
	public String getImagePath42() {
		return imagePath42;
	}

	/**
	 * @param imagePath42 セットする imagePath42
	 */
	public void setImagePath42(String imagePath42) {
		this.imagePath42 = imagePath42;
	}

	/**
	 * @return image42LiveMembersDispFlag
	 */
	@Column("image42_live_members_disp_flag")
	public boolean isImage42LiveMembersDispFlag() {
		return image42LiveMembersDispFlag;
	}

	/**
	 * @param Image42LiveMembersDispFlag セットする Image42LiveMembersDispFlag
	 */
	public void setImage42LiveMembersDispFlag(boolean Image42LiveMembersDispFlag) {
		this.image42LiveMembersDispFlag = Image42LiveMembersDispFlag;
	}

	/**
	 * @return videoPath42
	 */
	@Column("video_path42")
	public String getVideoPath42() {
		return videoPath42;
	}

	/**
	 * @param videoPath42 セットする videoPath42
	 */
	public void setVideoPath42(String videoPath42) {
		this.videoPath42 = videoPath42;
	}

	/**
	 * @return imagePath43
	 */
	@Column("image_path43")
	public String getImagePath43() {
		return imagePath43;
	}

	/**
	 * @param imagePath43 セットする imagePath43
	 */
	public void setImagePath43(String imagePath43) {
		this.imagePath43 = imagePath43;
	}

	/**
	 * @return image43LiveMembersDispFlag
	 */
	@Column("image43_live_members_disp_flag")
	public boolean isImage43LiveMembersDispFlag() {
		return image43LiveMembersDispFlag;
	}

	/**
	 * @param Image43LiveMembersDispFlag セットする Image43LiveMembersDispFlag
	 */
	public void setImage43LiveMembersDispFlag(boolean Image43LiveMembersDispFlag) {
		this.image43LiveMembersDispFlag = Image43LiveMembersDispFlag;
	}

	/**
	 * @return videoPath43
	 */
	@Column("video_path43")
	public String getVideoPath43() {
		return videoPath43;
	}

	/**
	 * @param videoPath43 セットする videoPath43
	 */
	public void setVideoPath43(String videoPath43) {
		this.videoPath43 = videoPath43;
	}

	/**
	 * @return imagePath44
	 */
	@Column("image_path44")
	public String getImagePath44() {
		return imagePath44;
	}

	/**
	 * @param imagePath44 セットする imagePath44
	 */
	public void setImagePath44(String imagePath44) {
		this.imagePath44 = imagePath44;
	}

	/**
	 * @return image44LiveMembersDispFlag
	 */
	@Column("image44_live_members_disp_flag")
	public boolean isImage44LiveMembersDispFlag() {
		return image44LiveMembersDispFlag;
	}

	/**
	 * @param Image44LiveMembersDispFlag セットする Image44LiveMembersDispFlag
	 */
	public void setImage44LiveMembersDispFlag(boolean Image44LiveMembersDispFlag) {
		this.image44LiveMembersDispFlag = Image44LiveMembersDispFlag;
	}

	/**
	 * @return videoPath44
	 */
	@Column("video_path44")
	public String getVideoPath44() {
		return videoPath44;
	}

	/**
	 * @param videoPath44 セットする videoPath44
	 */
	public void setVideoPath44(String videoPath44) {
		this.videoPath44 = videoPath44;
	}

	/**
	 * @return imagePath45
	 */
	@Column("image_path45")
	public String getImagePath45() {
		return imagePath45;
	}

	/**
	 * @param imagePath45 セットする imagePath45
	 */
	public void setImagePath45(String imagePath45) {
		this.imagePath45 = imagePath45;
	}

	/**
	 * @return image45LiveMembersDispFlag
	 */
	@Column("image45_live_members_disp_flag")
	public boolean isImage45LiveMembersDispFlag() {
		return image45LiveMembersDispFlag;
	}

	/**
	 * @param Image45LiveMembersDispFlag セットする Image45LiveMembersDispFlag
	 */
	public void setImage45LiveMembersDispFlag(boolean Image45LiveMembersDispFlag) {
		this.image45LiveMembersDispFlag = Image45LiveMembersDispFlag;
	}

	/**
	 * @return videoPath45
	 */
	@Column("video_path45")
	public String getVideoPath45() {
		return videoPath45;
	}

	/**
	 * @param videoPath45 セットする videoPath45
	 */
	public void setVideoPath45(String videoPath45) {
		this.videoPath45 = videoPath45;
	}

	/**
	 * @return imagePath46
	 */
	@Column("image_path46")
	public String getImagePath46() {
		return imagePath46;
	}

	/**
	 * @param imagePath46 セットする imagePath46
	 */
	public void setImagePath46(String imagePath46) {
		this.imagePath46 = imagePath46;
	}

	/**
	 * @return image46LiveMembersDispFlag
	 */
	@Column("image46_live_members_disp_flag")
	public boolean isImage46LiveMembersDispFlag() {
		return image46LiveMembersDispFlag;
	}

	/**
	 * @param Image46LiveMembersDispFlag セットする Image46LiveMembersDispFlag
	 */
	public void setImage46LiveMembersDispFlag(boolean Image46LiveMembersDispFlag) {
		this.image46LiveMembersDispFlag = Image46LiveMembersDispFlag;
	}

	/**
	 * @return videoPath46
	 */
	@Column("video_path46")
	public String getVideoPath46() {
		return videoPath46;
	}

	/**
	 * @param videoPath46 セットする videoPath46
	 */
	public void setVideoPath46(String videoPath46) {
		this.videoPath46 = videoPath46;
	}

	/**
	 * @return imagePath47
	 */
	@Column("image_path47")
	public String getImagePath47() {
		return imagePath47;
	}

	/**
	 * @param imagePath47 セットする imagePath47
	 */
	public void setImagePath47(String imagePath47) {
		this.imagePath47 = imagePath47;
	}

	/**
	 * @return image47LiveMembersDispFlag
	 */
	@Column("image47_live_members_disp_flag")
	public boolean isImage47LiveMembersDispFlag() {
		return image47LiveMembersDispFlag;
	}

	/**
	 * @param Image47LiveMembersDispFlag セットする Image47LiveMembersDispFlag
	 */
	public void setImage47LiveMembersDispFlag(boolean Image47LiveMembersDispFlag) {
		this.image47LiveMembersDispFlag = Image47LiveMembersDispFlag;
	}

	/**
	 * @return videoPath47
	 */
	@Column("video_path47")
	public String getVideoPath47() {
		return videoPath47;
	}

	/**
	 * @param videoPath47 セットする videoPath47
	 */
	public void setVideoPath47(String videoPath47) {
		this.videoPath47 = videoPath47;
	}

	/**
	 * @return imagePath48
	 */
	@Column("image_path48")
	public String getImagePath48() {
		return imagePath48;
	}

	/**
	 * @param imagePath48 セットする imagePath48
	 */
	public void setImagePath48(String imagePath48) {
		this.imagePath48 = imagePath48;
	}

	/**
	 * @return image48LiveMembersDispFlag
	 */
	@Column("image48_live_members_disp_flag")
	public boolean isImage48LiveMembersDispFlag() {
		return image48LiveMembersDispFlag;
	}

	/**
	 * @param Image48LiveMembersDispFlag セットする Image48LiveMembersDispFlag
	 */
	public void setImage48LiveMembersDispFlag(boolean Image48LiveMembersDispFlag) {
		this.image48LiveMembersDispFlag = Image48LiveMembersDispFlag;
	}

	/**
	 * @return videoPath48
	 */
	@Column("video_path48")
	public String getVideoPath48() {
		return videoPath48;
	}

	/**
	 * @param videoPath48 セットする videoPath48
	 */
	public void setVideoPath48(String videoPath48) {
		this.videoPath48 = videoPath48;
	}

	/**
	 * @return imagePath49
	 */
	@Column("image_path49")
	public String getImagePath49() {
		return imagePath49;
	}

	/**
	 * @param imagePath49 セットする imagePath49
	 */
	public void setImagePath49(String imagePath49) {
		this.imagePath49 = imagePath49;
	}

	/**
	 * @return image49LiveMembersDispFlag
	 */
	@Column("image49_live_members_disp_flag")
	public boolean isImage49LiveMembersDispFlag() {
		return image49LiveMembersDispFlag;
	}

	/**
	 * @param Image49LiveMembersDispFlag セットする Image49LiveMembersDispFlag
	 */
	public void setImage49LiveMembersDispFlag(boolean Image49LiveMembersDispFlag) {
		this.image49LiveMembersDispFlag = Image49LiveMembersDispFlag;
	}

	/**
	 * @return videoPath49
	 */
	@Column("video_path49")
	public String getVideoPath49() {
		return videoPath49;
	}

	/**
	 * @param videoPath49 セットする videoPath49
	 */
	public void setVideoPath49(String videoPath49) {
		this.videoPath49 = videoPath49;
	}

	/**
	 * @return imagePath50
	 */
	@Column("image_path50")
	public String getImagePath50() {
		return imagePath50;
	}

	/**
	 * @param imagePath50 セットする imagePath50
	 */
	public void setImagePath50(String imagePath50) {
		this.imagePath50 = imagePath50;
	}

	/**
	 * @return image50LiveMembersDispFlag
	 */
	@Column("image50_live_members_disp_flag")
	public boolean isImage50LiveMembersDispFlag() {
		return image50LiveMembersDispFlag;
	}

	/**
	 * @param image50LiveMembersDispFlag セットする image50LiveMembersDispFlag
	 */
	public void setImage50LiveMembersDispFlag(boolean image50LiveMembersDispFlag) {
		this.image50LiveMembersDispFlag = image50LiveMembersDispFlag;
	}

	/**
	 * @return videoPath50
	 */
	@Column("video_path50")
	public String getVideoPath50() {
		return videoPath50;
	}

	/**
	 * @param videoPath50 セットする videoPath50
	 */
	public void setVideoPath50(String videoPath50) {
		this.videoPath50 = videoPath50;
	}

	/**
	 * @return dispOrder
	 */
	public Integer getDispOrder() {
		return dispOrder;
	}

	/**
	 * @param dispOrder セットする dispOrder
	 */
	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
	}

	/**
	 * @return kaiinNo
	 */
	public String getKaiinNo() {
		return kaiinNo;
	}

	/**
	 * @param kaiinNo セットする kaiinNo
	 */
	public void setKaiinNo(String kaiinNo) {
		this.kaiinNo = kaiinNo;
	}

}
