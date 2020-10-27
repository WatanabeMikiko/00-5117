/**
 *
 */
package jp.co.groony.hm.web.hmma.logic;

import org.apache.commons.lang.StringUtils;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.util.GrStr;



/**
 * DM宛先ロジック
 * @author ikemoto
 *
 */
public class DMAtesakiLogic extends DMTextLogic{

	/**
	 * 宛先データ
	 */
	private KokyakuDto kokyakuDto;

	/**
	 * 編集後の宛先名文字列
	 */
	private String name = "";

	/**
	 * 編集後の宛先住所
	 */
	private String address = "";

	/**
	 * 編集後の連名1名
	 */
	private String renNm1 = "";

	/**
	 * 編集後の連名2名
	 */
	private String renNm2 = "";

	/**
	 * 編集後の連名3名
	 */
	private String renNm3 = "";

	/**
	 * 編集後の連名4名
	 */
	private String renNm4 = "";

	/**
	 * 勤務先名
	 */
	private String kinmuMei = "";

	/**
	 * 勤務先部署
	 */
	private String kinmuBusyo = "";

	/**
	 * 勤務先役職
	 */
	private String kinmuYaku = "";

	/**
	 * 宛先横幅
	 */
	private float putAteWidth;
	/**
	 * 宛先縦幅
	 */
	private float putAteHeight;
	/**
	 * 宛先住所横幅
	 */
	private float putAteAddWidth;
	/**
	 * 宛先住所縦幅
	 */
	private float putAteAddHeight;
	/**
	 * 勤務先、部署、役職の改行表示数
	 */
	private int kinmuCnt = 0;

	/**
	 * 個人呼称
     * 0:様,1:殿
	 */
	private String putKojinSyo;

	/**
	 * 企業呼称
     * 0:担当者抜き(御中),1:担当者(様),2:担当者＋代表者(様)※2部印刷
	 */
	private String putKigyoSyo;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 宛先に表示する名前を返す
	 * @return
	 */
	public String getName() {

		String atesakiNm = "";
		this.name = "";
		this.renNm1 = "";
		this.renNm2 = "";
		this.renNm3 = "";
		this.renNm4 = "";

		//宛名氏名
		String kName = "";
		//宛名部署
		String bsyo = "";
		//宛名部課
		String buka = "";
		//役職
		String yaku = "";
		String comp = "";

		this.kinmuCnt = 0;

//		// フォント設定範囲が未設定 or 全体指定 or 改行領域が未設定の場合
//		if (StringUtils.isEmpty(this.fontSettingScope)
//				|| "0".equals(this.fontSettingScope)
//				|| StringUtils.isEmpty(this.putTextAte)) {

			//企業ならば
			if (HmConst.KYA_KBN_KIGYO.equals(kokyakuDto.getKyaKbn())) {
				//2010/08/20 ikemoto 敬称は顧客TBLから取得せずに印刷画面で設定するように変更
				/*
				//敬称
				if (!GrStr.isBlank(kokyakuDto.getKyaKeisyo())) {
					atesakiNm = GrStr.trim(kokyakuDto.getKyaName()) + "　" + GrStr.trim(kokyakuDto.getKyaKeisyo());
				} else {
					atesakiNm = GrStr.trim(kokyakuDto.getKyaName());
				}
				*/
				atesakiNm = GrStr.trim(kokyakuDto.getKyaName());
				/*
				//社名が20文字を超えていれば、20文字以前の空白で改行
				if (atesakiNm.length() > 18) {
					String buf = atesakiNm;
					buf = buf.replaceAll("　", " ");
					int idx = buf.lastIndexOf(" ");
					if (idx > 0) {
						atesakiNm = atesakiNm.substring(0, idx) + "\n　　" + atesakiNm.substring(idx, atesakiNm.length());
					}
					this.kinmuCnt++;
				}
				*/
				//2010/10/18 ikemoto 空白2個で改行する
				if (atesakiNm.indexOf("　　") > 0) {
					String buf[] = atesakiNm.split("　　");
					this.kinmuCnt += buf.length-1;
					atesakiNm = atesakiNm.replaceAll("　　", "\n");
				}

				this.kinmuMei = atesakiNm;

				boolean kosyoFlg = false;

				if (!"0".equals(this.putKigyoSyo)) {

					//担当者(様)
					if (GrStr.isBlank(this.kokyakuDto.getKigyoAtenaKbn()) || "0".equals(this.kokyakuDto.getKigyoAtenaKbn())) {
						if (!GrStr.isBlank(this.kokyakuDto.getKyaTanName())) {
	           				kName = GrStr.trim(this.kokyakuDto.getKyaTanName());
	           				bsyo = GrStr.trim(this.kokyakuDto.getKyaTanBsyo());
	           				buka = GrStr.trim(this.kokyakuDto.getKyaTanBuka());
						}
					} else {
					//代表者（様）
						if (!GrStr.isBlank(this.kokyakuDto.getKyaDaiName())) {
	           				kName = GrStr.trim(this.kokyakuDto.getKyaDaiName());
						}
					}
					if (!GrStr.isBlank(kName)) {
						atesakiNm += "\n";
	       				kosyoFlg = true;
	        			//敬称をつける
	        			kName += "　様";
	        			//部署の表示
	        			if (!GrStr.isBlank(bsyo)) {
	        				atesakiNm += StringUtils.repeat("　", this.bsyoSpace) + bsyo;
	        				this.kinmuBusyo = bsyo;
	        			}
	        			//部課の表示
	        			if (!GrStr.isBlank(buka)) {
	        				this.kinmuYaku = buka;
	        				//部署+部課が10文字以上ならば改行を入れる
	        				if (bsyo.length() + buka.length() >= 15) {
	        					atesakiNm += "\n" + StringUtils.repeat("　", this.bsyoSpace) + buka;
	        					this.kinmuCnt++;
	        					//部課+氏名が8文字以上ならば改行を入れる
	        					if (buka.length()+kName.length() >= 15) {
	                				atesakiNm += "\n" + StringUtils.repeat("　", nameSpaceCnt(atesakiNm, kName, true)) + kName;
	                				this.kinmuCnt++;
	        					} else {
	        						atesakiNm += "　" + kName;
	        					}
	        				} else {
	        					atesakiNm += "　" + buka;
	        					//部署+部課+氏名が8文字以上ならば改行を入れる
	        					if (bsyo.length() + buka.length()+kName.length() >= 15) {
	        						//改行＋段落がある
	        						if (atesakiNm.indexOf("\n" + StringUtils.repeat("　", this.bsyoSpace)) != -1) {
	        							atesakiNm += "\n" + StringUtils.repeat("　", nameSpaceCnt(atesakiNm, kName, true)) + kName;
	        						} else {
	        							atesakiNm += "\n" + StringUtils.repeat("　", nameSpaceCnt(atesakiNm, kName, false)) + kName;
	        						}
	                				this.kinmuCnt++;
	        					} else {
	        						atesakiNm += "　" + kName;
	        					}
	        				}
	        			} else {
	        				//部署+部課+氏名が8文字以上ならば改行を入れる
	        				if (bsyo.length()+kName.length() >= 15) {
	        					//改行＋段落がある
	        					if (atesakiNm.indexOf("\n" + StringUtils.repeat("　", this.bsyoSpace)) != -1) {
	        						atesakiNm += "\n" + StringUtils.repeat("　", nameSpaceCnt(atesakiNm, kName, true)) + kName;
	        					} else {
	        						atesakiNm += "\n" + StringUtils.repeat("　", nameSpaceCnt(atesakiNm, kName, false)) + kName;
	        					}
	            				this.kinmuCnt++;
	        				} else {
	        					//改行＋段落がある
	        					if (atesakiNm.indexOf("\n" + StringUtils.repeat("　", this.bsyoSpace)) != -1) {
	        						atesakiNm += StringUtils.repeat("　", nameSpaceCnt(atesakiNm, kName, true)) + kName;
	        					} else {
	        						atesakiNm += StringUtils.repeat("　", nameSpaceCnt(atesakiNm, kName, false)) + kName;
	        					}
	        				}
	        			}
					}
				}

				//担当者抜き(御中)
				if (!kosyoFlg) {
					atesakiNm += "　御中";
				}

				this.name = atesakiNm;
			} else {
			//個人
				kName = GrStr.trim(kokyakuDto.getKyaNameSei());
				if (!GrStr.isBlank(kokyakuDto.getKyaNameMei())) {
					kName += "　" + GrStr.trim(kokyakuDto.getKyaNameMei());
				}
				//2010/08/20 ikemoto 敬称は顧客TBLから取得せずに印刷画面で設定するように変更
				/*
				//登録されている敬称をつける
				if (!GrStr.isBlank(kokyakuDto.getKyaKeisyo())) {
					kName += "　" + GrStr.trim(kokyakuDto.getKyaKeisyo());
				}
				*/

				if ("0".equals(this.putKojinSyo)) {
					kName += "　様";
				} else {
					kName += "　殿";
				}

				//勤務先の表示
				if (kokyakuDto.isKyaKinmuSakiDmFlg()) {
					comp = GrStr.trim(kokyakuDto.getKyaKinmuSakiMei());
					atesakiNm = comp + "\n";
					this.kinmuMei = comp;
					this.kinmuCnt++;
				}
				//勤務先が１０文字超えていたら改行入れる
				/*
				if (comp.length() >= 15) {
					atesakiNm += "\n";
					this.kinmuCnt++;
				}
				*/
				//部署の表示
				if (kokyakuDto.isKyaBsyoDmFlg()) {
					bsyo = GrStr.trim(kokyakuDto.getKyaBsyo());
					atesakiNm += StringUtils.repeat("　", this.bsyoSpace) + bsyo;
					this.kinmuBusyo = bsyo;
				}
				//役職の表示
				if (kokyakuDto.isKyaYakusyokuDmFlg()) {
					yaku = GrStr.trim(kokyakuDto.getKyaYakusyoku());
					this.kinmuYaku = yaku;
					//部署+役職が10文字以上ならば改行を入れる
					if (bsyo.length() + yaku.length() >= 15) {
						atesakiNm += "\n" + StringUtils.repeat("　", this.bsyoSpace) + yaku;
						this.kinmuCnt++;
						//役職+氏名が8文字以上ならば改行を入れる
						if (yaku.length()+kName.length() >= 15) {
	        				atesakiNm += "\n" + StringUtils.repeat("　", nameSpaceCnt(atesakiNm, kName, true)) + kName;
	        				this.kinmuCnt++;
						} else {
							atesakiNm += "　" + kName;
						}
					} else {
						atesakiNm += "　" + yaku;
						//部署+役職+氏名が8文字以上ならば改行を入れる
						if (bsyo.length() + yaku.length()+kName.length() >= 15) {
							//改行＋段落がある
							if (atesakiNm.indexOf("\n" + StringUtils.repeat("　", this.bsyoSpace)) != -1) {
								atesakiNm += "\n" + StringUtils.repeat("　", nameSpaceCnt(atesakiNm, kName, true)) + kName;
							} else {
								atesakiNm += "\n" + StringUtils.repeat("　", nameSpaceCnt(atesakiNm, kName, false)) + kName;
							}
	        				this.kinmuCnt++;
						} else {
							atesakiNm += "　" + kName;
						}
					}
				} else {
					//部署+役職+氏名が8文字以上ならば改行を入れる
					if (bsyo.length()+kName.length() >= 15) {
						//改行＋段落がある
						if (atesakiNm.indexOf("\n" + StringUtils.repeat("　", this.bsyoSpace)) != -1) {
							atesakiNm += "\n" + StringUtils.repeat("　", nameSpaceCnt(atesakiNm, kName, true)) + kName;
						} else {
							atesakiNm += "\n" + StringUtils.repeat("　", nameSpaceCnt(atesakiNm, kName, false)) + kName;
						}
	    				this.kinmuCnt++;
					} else {
						//改行＋段落がある
						if (atesakiNm.indexOf("\n" + StringUtils.repeat("　", this.bsyoSpace)) != -1) {
							atesakiNm += StringUtils.repeat("　", nameSpaceCnt(atesakiNm, kName, true)) + kName;
						} else {
							atesakiNm += StringUtils.repeat("　", nameSpaceCnt(atesakiNm, kName, false)) + kName;
						}
					}
				}

				this.name = atesakiNm;
				//連名１
				if (!GrStr.isBlank(kokyakuDto.getKyaRenmei1Mei())) {
					this.name = this.name + HmConst.NEW_LINE;
					//姓が登録されていなければ空白を表示する
					if (GrStr.isBlank(kokyakuDto.getKyaRenmei1Sei())) {
						this.renNm1 = GrStr.conStr( GrStr.trim(kokyakuDto.getKyaNameSei()).length(), "　");
					} else {
						this.renNm1 = "";
					}
					this.renNm1 += "　　" + GrStr.trim(kokyakuDto.getKyaRenmei1Sei()) + "　" + GrStr.trim(kokyakuDto.getKyaRenmei1Mei())/*+ "　" + GrStr.trim(kokyakuDto.getKyaKeisyo())*/;
					if ("0".equals(this.putKojinSyo)) {
						this.renNm1 += "　様";
					} else {
						this.renNm1 += "　殿";
					}
					this.name += this.renNm1;
				}
				//連名２
				if (!GrStr.isBlank(kokyakuDto.getKyaRenmei2Mei())) {
					this.name = this.name + HmConst.NEW_LINE;
					//姓が登録されていなければ空白を表示する
					if (GrStr.isBlank(kokyakuDto.getKyaRenmei2Sei())) {
						this.renNm2 = GrStr.conStr( GrStr.trim(kokyakuDto.getKyaNameSei()).length(), "　");
					} else {
						this.renNm2 = "";
					}
					this.renNm2 += "　　" + GrStr.trim(kokyakuDto.getKyaRenmei2Sei()) + "　" + GrStr.trim(kokyakuDto.getKyaRenmei2Mei())/*+ "　" + GrStr.trim(kokyakuDto.getKyaKeisyo())*/;
					if ("0".equals(this.putKojinSyo)) {
						this.renNm2 += "　様";
					} else {
						this.renNm2 += "　殿";
					}
					this.name += this.renNm2;
				}
				//連名３
				if (!GrStr.isBlank(kokyakuDto.getKyaRenmei3Mei())) {
					this.name = this.name + HmConst.NEW_LINE;
					//姓が登録されていなければ空白を表示する
					if (GrStr.isBlank(kokyakuDto.getKyaRenmei3Sei())) {
						this.renNm3 = GrStr.conStr( GrStr.trim(kokyakuDto.getKyaNameSei()).length(), "　");
					} else {
						this.renNm3 = "";
					}
					this.renNm3 += "　　" + GrStr.trim(kokyakuDto.getKyaRenmei3Sei()) + "　" + GrStr.trim(kokyakuDto.getKyaRenmei3Mei())/*+ "　" + GrStr.trim(kokyakuDto.getKyaKeisyo())*/;
					if ("0".equals(this.putKojinSyo)) {
						this.renNm3 += "　様";
					} else {
						this.renNm3 += "　殿";
					}
					this.name += this.renNm3;

				}
				//連名４
				if (!GrStr.isBlank(kokyakuDto.getKyaRenmei4Mei())) {
					this.name = this.name + HmConst.NEW_LINE;
					//姓が登録されていなければ空白を表示する
					if (GrStr.isBlank(kokyakuDto.getKyaRenmei4Sei())) {
						this.renNm4 = GrStr.conStr( GrStr.trim(kokyakuDto.getKyaNameSei()).length(), "　");
					} else {
						this.renNm4 = "";
					}
					this.renNm4 += "　　" + GrStr.trim(kokyakuDto.getKyaRenmei4Sei()) + "　" + GrStr.trim(kokyakuDto.getKyaRenmei4Mei())/*+ "　" + GrStr.trim(kokyakuDto.getKyaKeisyo())*/;
					if ("0".equals(this.putKojinSyo)) {
						this.renNm4 += "　様";
					} else {
						this.renNm4 += "　殿";
					}
					this.name += this.renNm4;
				}
			}
//		// 個別設定の場合は改行領域の設定を生かす。
//		} else {
//			this.name = this.putTextAte;
//		}

		//テキスト方向縦
		if (this.putTextDest ) {
			//明朝、ゴシックは変換の必要なし
			if (!(HmConst.DM_FONT_MIN.equals(this.putFont) && !HmConst.DM_FONT_HEISEI_GO.equals(this.putFont))) {
    			name = name.replace('-', 'l');
    			name = name.replace('－', 'ｌ');
    			name = name.replace('―', 'ｌ');
    			name = name.replace('ー', 'ｌ');
			}
		}
		return this.name;
	}

	/**
	 * 宛先に表示する名前のフォントサイズを返す
	 * @return
	 */
	public float getNameFontSize() {

		float fontSize;
		float nameLen;

		String sName = this.getName();

		//宛名長
		nameLen = this.getMaxLength(sName);
		if (nameLen < 0) {
			return 0;
		}

		//20は氏名の基準フォントサイズ
//		fontSize = 20;
		fontSize = this.putFontSizeAte.floatValue();

//		// 全体フォント設定の場合は従来どおりの処理を行う
//		if (this.isAteAllFontSize()) {

			//勤務先名、部署、役職、連名によるフォントサイズの変更
			float renCnt = this.getRenmeiCnt();
			if (renCnt > 0) {
				//印刷の種類①が宛名シール
				if (HmConst.DM_SHIIRU.equals(this.pRegType1)){
					//連名1人ごとに1.3ポイントずつ減らす（5文字を超えたらさらに0.1ポイント減らす）
					fontSize += (5.0*this.plusTo0(1-renCnt) + this.renmeiFontSize(0.9f));
				}
				//テキストの向き横
				else if (!this.putTextDest) {
					//印刷の向きが縦
					if (this.putPrintDest) {
	    				//連名1人ごとに1.5ポイントずつ減らす（5文字を超えたらさらに1.5ポイント減らす）
	    				fontSize += (0.9*this.plusTo0(1-renCnt) + this.renmeiFontSize(1.5f));

	    			//印刷の向きが横
					} else {
	    				//連名1人ごとに2.8ポイントずつ減らす（5文字を超えたらさらに0.8ポイント減らす）
	    				fontSize += (5.0*this.plusTo0(1-renCnt) + this.renmeiFontSize(0.9f));
					}
				//テキスト向き縦
				} else {
					//連名1人ごとに1.2ポイントずつ減らす（5文字を超えたらさらに0.5ポイント減らす）
					fontSize += (2.0*this.plusTo0(1-renCnt) + this.renmeiFontSize(0.5f));
				}
			}

			//文字列が枠内に収まるまでフォントサイズを減らす。
			//テキスト方向縦
			if (this.putTextDest) {
				fontSize = this.fixFontSize(this.putAteHeight, fontSize+this.fontRate, nameLen);
			} else {
			//テキスト方向横
				fontSize = this.fixFontSize(this.putAteWidth, fontSize+this.fontRate, nameLen);
			}
//		// 個別設定でフォントサイズの設定がなく、改行領域は設定有りの場合
//		} else if (this.putFontSizeAte == null
//				&& !StringUtils.isEmpty(this.putTextAte)) {
//
//			// 改行数を取得する。
//			int newLineLength = sName.split("\n").length;
//			if (newLineLength > 0) {
//				//印刷の種類①が宛名シール
//				if (HmConst.DM_SHIIRU.equals(this.pRegType1)){
//					//改行ごとに1.3ポイントずつ減らす（5文字を超えたらさらに0.1ポイント減らす）
//					fontSize += (5.0*this.plusTo0(1-newLineLength) + this.renmeiFontSize(0.9f));
//				}
//				//テキストの向き横
//				else if (!this.putTextDest) {
//					//印刷の向きが縦
//					if (this.putPrintDest) {
//	    				// 改行ごとに1.5ポイントずつ減らす（5文字を超えたらさらに1.5ポイント減らす）
//	    				fontSize += (0.9*this.plusTo0(1-newLineLength) + this.renmeiFontSize(1.5f));
//
//	    			//印刷の向きが横
//					} else {
//	    				// 改行ごとに2.8ポイントずつ減らす（5文字を超えたらさらに0.8ポイント減らす）
//	    				fontSize += (5.0*this.plusTo0(1-newLineLength) + this.renmeiFontSize(0.9f));
//					}
//				//テキスト向き縦
//				} else {
//					// 改行ごとに1.2ポイントずつ減らす（5文字を超えたらさらに0.5ポイント減らす）
//					fontSize += (2.0*this.plusTo0(1-newLineLength) + this.renmeiFontSize(0.5f));
//				}
//			}
//		// フォントサイズ、改行領域ともに設定がある場合はそのまま適用
//		} else {
//			fontSize = this.putFontSizeAte.floatValue();
//		}

		return fontSize;
	}

	/**
	 * 各連名ごとに減らすフォントポイントを返す
	 * @param degPoint
	 * @return
	 */
	private float renmeiFontSize(float degPoint) {

		float renDegP = 0;
		int limitNameLen = 5;

		this.getName();
		//連名１
		if (renNm1.length() > 0) {
			renDegP =+ degPoint*this.plusTo0(limitNameLen-renNm1.length());
		}
		//連名２
		if (renNm2.length() > 0) {
			renDegP =+ degPoint*this.plusTo0(limitNameLen-renNm2.length());
		}
		//連名３
		if (renNm3.length() > 0) {
			renDegP =+ degPoint*this.plusTo0(limitNameLen-renNm3.length());
		}
		//連名４
		if (renNm4.length() > 0) {
			renDegP =+ degPoint*this.plusTo0(limitNameLen-renNm4.length());
		}
		//勤務先名
		if (kinmuMei.length() > 0) {
			renDegP =+ degPoint*this.plusTo0(limitNameLen-this.largeLengthRowStr(kinmuMei).length());
		}
		//部署
		if (kinmuBusyo.length() > 0) {
			renDegP =+ degPoint*this.plusTo0(limitNameLen-this.largeLengthRowStr(kinmuBusyo).length());
		}
		//役職
		if (kinmuYaku.length() > 0) {
			renDegP =+ degPoint*this.plusTo0(limitNameLen-this.largeLengthRowStr(kinmuYaku).length());
		}

		return renDegP;

	}

	/**
	 * 宛先に表示する名前の行数を返す
	 * @return
	 */
	public int getNameCol() {

		int col;

		this.getName();

		if (GrStr.isBlank(this.name)) {
			col = 0;
		} else{
			col = this.name.split(HmConst.NEW_LINE).length + 2;
		}
		return col;
	}

	/**
	 * 宛名の行間スペースを返す
	 * @return
	 */
	public float getNameColSpace() {

		float fontSize = this.getNameFontSize();
		//フォントサイズの１/１０を行間に設定
		return (fontSize*1.1f);
	}

	/**
	 * 宛名の表示開始位置を返す
	 *
	 * @param aligin
	 * @param wSize(mm)
	 * @return
	 */
	public float getNameStPoint(String aligin, float sPoint, float wSize) {

		String sName = this.getName();

		//宛名長
		float nameLen = this.getMaxLength(sName);
		return getStartPoint(nameLen, this.getNameFontSize(), aligin, sPoint, wSize);
	}

	/**
	 * 宛先に表示する住所を返す
	 * @return
	 */
	public String getAddress() {

		HanyouMastDto hanyouMastDto;

//		if (StringUtils.isEmpty(this.fontSettingScope)
//				|| "0".equals(this.fontSettingScope)
//				|| StringUtils.isEmpty(this.putTextAteAddress)) {
			//顧客が企業または個人住所
			if (kokyakuDto.getDmAddressKbn() == null ||
					kokyakuDto.getDmAddressKbn().equals(HmConst.DM_KYA_ADD_KBN_KOJIN)) {
	    		//印刷の種類①が宛名シールならば郵便番号を住所に含める
	    		if (HmConst.DM_SHIIRU.equals(this.pRegType1) && !GrStr.isBlank(this.kokyakuDto.getKyaPostNo())) {
	    			this.address = "〒 " + this.kokyakuDto.getKyaPostNo() + "\n";
	    		} else {
	    			this.address = "";
	    		}
	    		if (!GrStr.isBlank(kokyakuDto.getKyaAddCd())) {
	    			hanyouMastDto = this.	hanyouMastDao.selectById(HmConst.HCD_AREA_CD, kokyakuDto.getKyaAddCd());
	    			this.address += hanyouMastDto.getItemName();
	    		}
	    		this.address += GrStr.trim(kokyakuDto.getKyaAddress1());
	    		if (!GrStr.isBlank(kokyakuDto.getKyaAddress2())) {
	    			this.address += "\n　　" + GrStr.trim(kokyakuDto.getKyaAddress2());
	    		}
	    		if (!GrStr.isBlank(kokyakuDto.getKyaAddress3())) {
	    			this.address += "\n　　" + GrStr.trim(kokyakuDto.getKyaAddress3());
	    		}
			} else {
	    		//印刷の種類①が宛名シールならば郵便番号を住所に含める
	    		if (HmConst.DM_SHIIRU.equals(this.pRegType1) && !GrStr.isBlank(this.kokyakuDto.getKyaKinmuSakiPostDsp())) {
	    			this.address = "〒 " + this.kokyakuDto.getKyaKinmuSakiPostDsp() + "\n";
	    		} else {
	    			this.address = "";
	    		}
	    		if (!GrStr.isBlank(kokyakuDto.getKyaKinmuSakiAddCd())) {
	    			hanyouMastDto = this.	hanyouMastDao.selectById(HmConst.HCD_AREA_CD, kokyakuDto.getKyaKinmuSakiAddCd());
	    			this.address += hanyouMastDto.getItemName();
	    		}
	    		this.address += GrStr.trim(kokyakuDto.getKyaKinmuSakiAdd1());
	    		if (!GrStr.isBlank(kokyakuDto.getKyaKinmuSakiAdd2())) {
	    			this.address += GrStr.trim(kokyakuDto.getKyaKinmuSakiAdd2());
	    		}
	    		if (!GrStr.isBlank(kokyakuDto.getKyaKinmuSakiAdd3())) {
	    			this.address += GrStr.trim(kokyakuDto.getKyaKinmuSakiAdd3());
	    		}
			}
//		} else {
//			this.address = this.putTextAteAddress;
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

		return this.address;
	}

	/**
	 * 宛先に表示する住所のフォントサイズを返す
	 * @return
	 */
	public float getAddressFontSize() {

		float fontSize;
		float addressLen;

		String sAdd = this.getAddress();
		addressLen = this.getMaxLength(sAdd);
		if (addressLen < 0) {
			return 0;
		}

		//16は住所の基準フォントサイズ
//		float stFontSize = 14;
		float stFontSize = this.putFontSizeAteAddress.floatValue();

//		// 全体フォント設定の場合は従来どおりの処理を行う
//		if (this.isAddressAllFontSize()) {
			//住所2があればフォントサイズを下げる
			if (!GrStr.isBlank(kokyakuDto.getKyaAddress2())) {
				if (HmConst.DM_SHIIRU.equals(this.pRegType1)) {
					stFontSize -= 3;
				} else {
					stFontSize -= 2;
				}
			}
			//住所３があればフォントサイズを下げる
			if (!GrStr.isBlank(kokyakuDto.getKyaAddress3())) {
				if (HmConst.DM_SHIIRU.equals(this.pRegType1)) {
					stFontSize -= 3;
				} else {
					stFontSize -= 2;
				}
			}

			fontSize = stFontSize;
			//文字列が枠内に収まるまでフォントサイズを減らす。
			//テキスト方向縦
			if (this.putTextDest) {
				fontSize = this.fixFontSize(this.putAteAddHeight, fontSize+this.fontRate, addressLen);
			} else {
			//テキスト方向横
				fontSize = this.fixFontSize(this.putAteAddWidth, fontSize+this.fontRate, addressLen);
			}
//		// 個別設定でフォントサイズの設定がなく、改行領域は設定有りの場合
//		} else if (this.putFontSizeAteAddress == null
//				&& !StringUtils.isEmpty(this.putTextAteAddress)) {
//
//			// 改行数を取得する。
//			int newLineLength = sAdd.split("\n").length;
//			// 改行の数分、フォントサイズを下げる
//			for (int cnt = 0; cnt < newLineLength - 1; cnt++) {
//				// シールの場合
//				if (HmConst.DM_SHIIRU.equals(this.pRegType1)) {
//					stFontSize -= 3;
//				// はがき、封筒の場合
//				} else {
//					stFontSize -= 2;
//				}
//			}
//			fontSize = stFontSize;
//
//		// フォントサイズ、改行領域ともに設定がある場合はそのまま適用
//		} else {
//			fontSize = this.putFontSizeAteAddress.floatValue();
//		}

		return fontSize;
	}

	/**
	 * 宛先に表示する住所の行数を返す
	 * @return
	 */
	public int getAddressCol() {

		//2010/07/29 ikemoto シールで住所に宛名が被るので変更
		//return 5;

		int col;

		this.getAddress();

		if (GrStr.isBlank(this.address)) {
			col = 0;
		} else{
			col = this.address.split(HmConst.NEW_LINE).length + 2;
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
		float addressLen;

		String sAdd = this.getAddress();
		addressLen = this.getMaxLength(sAdd);
		return getStartPoint(addressLen, this.getAddressFontSize(), aligin, sPoint, wSize);
	}

	/**
	 * @param kokyakuDto 設定する kokyakuDto
	 */
	public void setKokyakuDto(KokyakuDto kokyakuDto) {
		this.kokyakuDto = kokyakuDto;
	}

	/**
	 * 連名数の取得
	 * @return
	 */
	public int getRenmeiCnt() {

		int ret = 0;

		//連名１
		if (!GrStr.isBlank(kokyakuDto.getKyaRenmei1Mei())) {
			ret++;
		}
		//連名２
		if (!GrStr.isBlank(kokyakuDto.getKyaRenmei2Mei())) {
			ret++;
		}
		//連名３
		if (!GrStr.isBlank(kokyakuDto.getKyaRenmei3Mei())) {
			ret++;
		}
		//連名４
		if (!GrStr.isBlank(kokyakuDto.getKyaRenmei4Mei())) {
			ret++;
		}

		return ret + this.kinmuCnt;
	}

//	/**
//	 * 宛先住所のフォントサイズが全体設定であるか判定する。
//	 * @return true：全体設定、false：個別設定
//	 */
//	private boolean isAddressAllFontSize() {
//
//		// 返却値：初期化→フォント範囲指定で全体が指定されていた、またはデザイン編集画面前の場合
//		boolean isAddressAllFontSize
//				= StringUtils.isEmpty(this.fontSettingScope)
//						|| "0".equals(this.fontSettingScope);
//
//		// 個別が指定されていた場合
//		if (!isAddressAllFontSize) {
//			// アドレス個別フォントサイズ、改行領域ともに空設定の場合
//			isAddressAllFontSize
//					= this.putFontSizeAteAddress == null
//							&& StringUtils.isEmpty(this.putTextAteAddress);
//		}
//
//		return isAddressAllFontSize;
//	}

//	/**
//	 * 宛先氏名のフォントサイズが全体設定であるか判定する。
//	 * @return true：全体設定、false：個別設定
//	 */
//	private boolean isAteAllFontSize() {
//
//		// 返却値：初期化→フォント範囲指定で全体が指定されていた、またはデザイン編集画面前の場合
//		boolean isAteAllFontSize
//				= StringUtils.isEmpty(this.fontSettingScope)
//						|| "0".equals(this.fontSettingScope);
//
//		// 個別が指定されていた場合
//		if (!isAteAllFontSize) {
//			// 氏名個別フォントサイズ、改行領域ともに空設定の場合
//			isAteAllFontSize
//					= this.putFontSizeAte == null
//							&& StringUtils.isEmpty(this.putTextAte);
//		}
//
//		return isAteAllFontSize;
//	}

	/**
	 * @param putAteAddHeight 設定する putAteAddHeight
	 */
	public void setPutAteAddHeight(float putAteAddHeight) {
		this.putAteAddHeight = putAteAddHeight;
	}

	/**
	 * @param putAteAddWidth 設定する putAteAddWidth
	 */
	public void setPutAteAddWidth(float putAteAddWidth) {
		this.putAteAddWidth = putAteAddWidth;
	}

	/**
	 * @param putAteHeight 設定する putAteHeight
	 */
	public void setPutAteHeight(float putAteHeight) {
		this.putAteHeight = putAteHeight;
	}

	/**
	 * @param putAteWidth 設定する putAteWidth
	 */
	public void setPutAteWidth(float putAteWidth) {
		this.putAteWidth = putAteWidth;
	}

	/**
	 * @param putKigyoSyo 設定する putKigyoSyo
	 */
	public void setPutKigyoSyo(String putKigyoSyo) {
		this.putKigyoSyo = putKigyoSyo;
	}

	/**
	 * @param putKojinSyo 設定する putKojinSyo
	 */
	public void setPutKojinSyo(String putKojinSyo) {
		this.putKojinSyo = putKojinSyo;
	}
}
