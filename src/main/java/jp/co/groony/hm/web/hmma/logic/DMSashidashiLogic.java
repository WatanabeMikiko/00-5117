/**
 *
 */
package jp.co.groony.hm.web.hmma.logic;

import org.apache.commons.lang.StringUtils;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DmSenderDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.util.GrStr;



/**
 * DM差出人ロジック
 * @author ikemoto
 *
 */
public class DMSashidashiLogic  extends DMTextLogic{

	/**
	 * 差出人データ
	 */
	private DmSenderDto dmSenderDto;

	/**
	 * 差出人横幅
	 */
	private float putSashiWidth;
	/**
	 * 差出人縦幅
	 */
	private float putSashiHeight;
	/**
	 * 差出人住所横幅
	 */
	private float putSashiAddWidth;
	/**
	 * 差出人住所縦幅
	 */
	private float putSashiAddHeight;
	/**
	 * 部署の改行桁数
	 */
	private int bsyoNewLine = 12;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 差出人に表示する名前を返す
	 * @return
	 */
	public String getName() {

		String sashiName = "";
		String sName = "";
		String bsyo = "";
		String comp = "";

//		// フォント設定範囲が未設定 or 全体指定 or 改行領域が未設定の場合
//		if (StringUtils.isEmpty(this.fontSettingScope)
//				|| "0".equals(this.fontSettingScope)
//				|| StringUtils.isEmpty(this.putTextSashi)) {

			if (dmSenderDto.isDmsNameFlg()) {
				sName = GrStr.trim(dmSenderDto.getDmsName());
			}
			if (dmSenderDto.isDmsBusyoFlg()) {
				bsyo = GrStr.trim(dmSenderDto.getDmsBusyo()) + " " + GrStr.trim(dmSenderDto.getDmsBuka());
			}
			if (dmSenderDto.isDmsCoNameFlg()) {
				comp = GrStr.trim(dmSenderDto.getDmsCoName());
			}

			//会社名
			if (dmSenderDto.isDmsCoNameFlg()) {
				sashiName = comp + "\n";
			}
			//部署
			if (dmSenderDto.isDmsBusyoFlg()) {
				sashiName += StringUtils.repeat("　", this.bsyoSpace) + bsyo;
	    		//会社名を表示した場合、部署＋氏名の長さが会社名の長さを超えたら部署で改行
				if (dmSenderDto.isDmsCoNameFlg()) {
					if (comp.length() < (bsyo+sName).length()) {
						sashiName += "\n";
					}
				} else {
	    		//会社名を表示しない場合、部署が１２文字を超えたら改行
					if (bsyo.length() > bsyoNewLine) {
						sashiName += "\n";
					}
				}
			}
			//会社または部署を表示した場合は段落を下げる
			if (comp.length() > 0 || bsyo.length() > 0) {
				if (sashiName.indexOf("\n" + StringUtils.repeat("　", this.bsyoSpace)) != -1) {
					sashiName += StringUtils.repeat("　", nameSpaceCnt(sashiName, sName, true));
				} else {
					sashiName += StringUtils.repeat("　", nameSpaceCnt(sashiName, sName, false));
				}
			}
			//氏名
			if (dmSenderDto.isDmsNameFlg()) {
				sashiName += sName;
			}
//		// 個別設定の場合は改行領域の設定を生かす。
//		} else {
//			sashiName = this.putTextSashi;
//		}

		//テキスト方向縦
		if (this.putTextDest) {
			//明朝、ゴシックは変換の必要なし
			if (!(HmConst.DM_FONT_MIN.equals(this.putFont) && !HmConst.DM_FONT_HEISEI_GO.equals(this.putFont))) {
    			sashiName = sashiName.replace('-', 'l');
    			sashiName = sashiName.replace('－', 'ｌ');
    			sashiName = sashiName.replace('―', 'ｌ');
    			sashiName = sashiName.replace('ー', 'ｌ');
			}
		}
		return sashiName;
	}

	/**
	 * 差出人に表示する名前のフォントサイズを返す
	 * @return
	 */
	public float getNameFontSize() {

		float fontSize;
		float nameLen;

		String sName = this.getName();
		nameLen = this.getMaxLength(sName);
		if (nameLen < 0) {
			return 0;
		}

		//12は氏名の基準フォントサイズ
//		float stFontSize = 12;
		float stFontSize = this.putFontSizeSashi.floatValue();
//		// 全体フォント設定の場合は従来どおりの処理を行う
//		if (this.isSashiAllFontSize()) {

			//会社名の表示
			if (dmSenderDto.isDmsCoNameFlg() && !GrStr.isBlank(dmSenderDto.getDmsCoName())) {
				stFontSize -= 2;
			}
			//部署の表示
			if (dmSenderDto.isDmsBusyoFlg() && (!GrStr.isBlank(dmSenderDto.getDmsBuka()) || !GrStr.isBlank(dmSenderDto.getDmsBusyo()))) {
				stFontSize -= 2;
			}

			fontSize = stFontSize;

			//文字列が枠内に収まるまでフォントサイズを減らす。
			//テキスト方向縦
			if (this.putTextDest) {
				fontSize = this.fixFontSize(this.putSashiHeight, fontSize+this.fontRate, nameLen);
			} else {
			//テキスト方向横
				fontSize = this.fixFontSize(this.putSashiWidth, fontSize+this.fontRate, nameLen);
			}
//		// 個別設定でフォントサイズの設定がなく、改行領域は設定有りの場合
//		} else if (this.putFontSizeSashi == null
//				&& !StringUtils.isEmpty(this.putTextSashi)) {
//
//			// 改行数を取得する。
//			int newLineLength = sName.split("\n").length;
//			// 改行の数分、フォントサイズを下げる
//			for (int cnt = 0; cnt < newLineLength - 1; cnt++) {
//				stFontSize -= 2;
//			}
//			fontSize = stFontSize;
//
//		// フォントサイズ、改行領域ともに設定がある場合はそのまま適用
//		} else {
//			fontSize = this.putFontSizeSashi.floatValue();
//		}

		return fontSize;
	}

	/**
	 * 差出人に表示する名前の行数を返す
	 * @return
	 */
	public int getNameCol() {

//		return 4;
		int col = 0;

		String name = this.getName();

		if (!GrStr.isBlank(name)) {
			col = name.split(HmConst.NEW_LINE).length + 2;
		}
		return col;
	}

	/**
	 * 住所の行間スペースを返す
	 * @return
	 */
	public float getNameColSpace() {

		float fontSize = this.getNameFontSize();
		//フォントサイズの１/１０を行間に設定
		return (fontSize*1.1f);
	}

	/**
	 * 差出人の表示開始位置を返す
	 *
	 * @param aligin
	 * @param wSize(mm)
	 * @return
	 */
	public float getNameStPoint(String aligin, float sPoint, float wSize) {

		//宛名の文字数
		String sName = this.getName();
		float nameLen = this.getMaxLength(sName);

		return getStartPoint(nameLen, this.getNameFontSize(), aligin, sPoint, wSize);
	}

	/**
	 * 差出人に表示する住所を返す
	 * @return
	 */
	public String getAddress() {

		String address = "";

//		// フォント設定範囲が未設定 or 全体指定 or 改行領域が未設定の場合
//		if (StringUtils.isEmpty(this.fontSettingScope)
//				|| "0".equals(this.fontSettingScope)
//				|| StringUtils.isEmpty(this.putTextSashiAddress)) {
			//住所の表示
			if(dmSenderDto.isDmsAddressFlg()) {
	    		if (dmSenderDto.getDmsAddCd() == null) {
	    			return "";
	    		}
	    		//印刷の種類①が宛名シールならば郵便番号を住所に含める
	    		if (HmConst.DM_SHIIRU.equals(this.pRegType1)) {
	    			address = "〒 " + dmSenderDto.getDmsPostNo() + "\n";
	    		}
	    		HanyouMastDto hanyouMastDto = hanyouMastDao.selectById(HmConst.HCD_AREA_CD, dmSenderDto.getDmsAddCd());

	    		address += hanyouMastDto.getItemName() +
	    			GrStr.trim(dmSenderDto.getDmsAddress1()) +
	    			"\n　　" + GrStr.trim(dmSenderDto.getDmsAddress2());
	    		if (!GrStr.isBlank(dmSenderDto.getDmsAddress3())) {
	    			address += "\n　　" + GrStr.trim(dmSenderDto.getDmsAddress3());
	    		}
			}

			//電話番号があれば表示
			if (dmSenderDto.isDmsTelFlg() && !GrStr.isBlank(dmSenderDto.getDmsTel())) {
				if (dmSenderDto.isDmsAddressFlg()) {
					address += "\nTEL " + dmSenderDto.getDmsTel();
				} else {
					address += "TEL " + dmSenderDto.getDmsTel();
				}
			}
//		// 個別設定の場合は改行領域の設定を生かす。
//		} else {
//			address = this.putTextSashiAddress;
//		}

		//テキスト方向縦
		if (this.putTextDest) {
			//明朝、ゴシックは変換の必要なし
			if (!(HmConst.DM_FONT_MIN.equals(this.putFont) && !HmConst.DM_FONT_HEISEI_GO.equals(this.putFont))) {
    			address = address.replace('-', 'l');
    			address = address.replace('－', 'ｌ');
    			address = address.replace('―', 'ｌ');
    			address = address.replace('ー', 'ｌ');
			}
		}
		return address;
	}

	/**
	 * 差出人に表示する住所のフォントサイズを返す
	 * @return
	 */
	public float getAddressFontSize() {

		float fontSize;
		String sAdd = this.getAddress();
		float addressLen = this.getMaxLength(sAdd);

		if (addressLen < 0) {
			return 0;
		}

		//11は住所の基準フォントサイズ
//		float stFontSize = 12;
		float stFontSize = this.putFontSizeSashiAddress.floatValue();
//		// 全体フォント設定の場合は従来どおりの処理を行う
//		if (this.isSashiAddressAllFontSize()) {

			//住所２があればフォントサイズを下げる
			if (dmSenderDto.isDmsAddressFlg() && !GrStr.isBlank(dmSenderDto.getDmsAddress2())) {
				stFontSize -= 1.5;
			}
			//住所3があればフォントサイズを下げる
			if (dmSenderDto.isDmsAddressFlg() && !GrStr.isBlank(dmSenderDto.getDmsAddress3())) {
				stFontSize -= 1.5;
			}
			//電話番号の表示
			if (dmSenderDto.isDmsTelFlg() && !GrStr.isBlank(dmSenderDto.getDmsTel())) {
				stFontSize -= 1.5;
			}

			fontSize = stFontSize;

			//文字列が枠内に収まるまでフォントサイズを減らす。
			//テキスト方向縦
			if (this.putTextDest) {
				fontSize = this.fixFontSize(this.putSashiAddHeight, fontSize+this.fontRate, addressLen);
			} else {
			//テキスト方向横
				fontSize = this.fixFontSize(this.putSashiAddWidth, fontSize+this.fontRate, addressLen);
			}
//		// 個別設定でフォントサイズの設定がなく、改行領域は設定有りの場合
//		} else if (this.putFontSizeSashiAddress == null
//				&& !StringUtils.isEmpty(this.putTextSashiAddress)) {
//
//			// 改行数を取得する。
//			int newLineLength = sAdd.split("\n").length;
//			// 改行の数分、フォントサイズを下げる
//			for (int cnt = 0; cnt < newLineLength - 1; cnt++) {
//				stFontSize -= 1.5;
//			}
//			fontSize = stFontSize;
//
//		// フォントサイズ、改行領域ともに設定がある場合はそのまま適用
//		} else {
//			fontSize = this.putFontSizeSashiAddress.floatValue();
//		}

		return fontSize;
	}

	/**
	 * 差出人に表示する住所の行数を返す
	 * @return
	 */
	public int getAddressCol() {

		//return 5;
		int col = 0;

		String address = this.getAddress();

		if (!GrStr.isBlank(address)) {
			col = address.split(HmConst.NEW_LINE).length + 2;
		}
		return col;
	}

	/**
	 * 住所の行間スペースを返す
	 * @return
	 */
	public float getAddressColSpace() {

		float fontSize = this.getAddressFontSize();
		//フォントサイズの１/１０を行間に設定
		return (fontSize*1.1f);
	}

	/**
	 * 住所の表示開始位置を返す
	 *
	 * @param aligin
	 * @param wSize(mm)
	 * @return
	 */
	public float getAddressStPoint(String aligin, float sPoint, float wSize) {

		//住所の文字数
		String sAdd = this.getAddress();
		float addressLen = this.getMaxLength(sAdd);
		return getStartPoint(addressLen, this.getAddressFontSize(), aligin, sPoint, wSize);
	}

//	/**
//	 * 差出人住所のフォントサイズが全体設定であるか判定する。
//	 * @return true：全体設定、false：個別設定
//	 */
//	private boolean isSashiAddressAllFontSize() {
//
//		// 返却値：初期化→フォント範囲指定で全体が指定されていた、またはデザイン編集画面前の場合
//		boolean isSashiAddressAllFontSize = StringUtils.isEmpty(this.fontSettingScope) || "0".equals(this.fontSettingScope);
//
//		// 個別が指定されていた場合
//		if (!isSashiAddressAllFontSize) {
//			// アドレス個別フォントサイズ、改行領域ともに空設定の場合
//			isSashiAddressAllFontSize = this.putFontSizeSashiAddress == null && StringUtils.isEmpty(this.putTextSashiAddress);
//		}
//
//		return isSashiAddressAllFontSize;
//	}

//	/**
//	 * 差出人氏名のフォントサイズが全体設定であるか判定する。
//	 * @return true：全体設定、false：個別設定
//	 */
//	private boolean isSashiAllFontSize() {
//
//		// 返却値：初期化→フォント範囲指定で全体が指定されていた、またはデザイン編集画面前の場合
//		boolean isSashiAllFontSize = StringUtils.isEmpty(this.fontSettingScope) || "0".equals(this.fontSettingScope);
//
//		// 個別が指定されていた場合
//		if (!isSashiAllFontSize) {
//			// 氏名個別フォントサイズ、改行領域ともに空設定の場合
//			isSashiAllFontSize = this.putFontSizeSashi == null && StringUtils.isEmpty(this.putTextSashi);
//		}
//
//		return isSashiAllFontSize;
//	}

	/**
	 * @param dmSenderDto 設定する dmSenderDto
	 */
	public void setDmSenderDto(DmSenderDto dmSenderDto) {
		this.dmSenderDto = dmSenderDto;
	}

	/**
	 * @param putSashiAddHeight 設定する putSashiAddHeight
	 */
	public void setPutSashiAddHeight(float putSashiAddHeight) {
		this.putSashiAddHeight = putSashiAddHeight;
	}

	/**
	 * @param putSashiAddWidth 設定する putSashiAddWidth
	 */
	public void setPutSashiAddWidth(float putSashiAddWidth) {
		this.putSashiAddWidth = putSashiAddWidth;
	}

	/**
	 * @param putSashiHeight 設定する putSashiHeight
	 */
	public void setPutSashiHeight(float putSashiHeight) {
		this.putSashiHeight = putSashiHeight;
	}

	/**
	 * @param putSashiWidth 設定する putSashiWidth
	 */
	public void setPutSashiWidth(float putSashiWidth) {
		this.putSashiWidth = putSashiWidth;
	}

}
