/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuRezeptDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuMemberRankDto;
import jp.co.groony.hm.dto.KokyakuRezeptDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.logic.OutsideKokyakuRezeptLinkLogic;
import jp.co.groony.util.GrCipher;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;
import net.lingala.zip4j.exception.ZipException;

/**
 * 顧客登録画面（個人）
 * @author matuda
 *
 */
public class Hmma01701Logic extends Hmma017Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 顧客 他社レセコン連携DAO
	 */
	public KokyakuRezeptDao kokyakuRezeptDao;

	/**
	 * 他社レセコン csv顧客連携ロジック
	 */
	public OutsideKokyakuRezeptLinkLogic outsideKokyakuRezeptLinkLogic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/


	/**
	 * 担当営業新規登録データチェック
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public void validateData(final Hmma01701Page page)
	throws SRuntimeException {

		//必須項目チェック
		if( GrStr.isBlank(page.kyaNameSei) && GrStr.isBlank(page.kyaNameMei) && GrStr.isBlank(page.kyaMailAddress) )throw new SRuntimeException("Eapp1171");
		//メールアドレスチェック
		if(!GrStr.isBlank(page.kyaMailAddress)){
			if( this.chkKyaMailAddress(page.getHansokuUserDto().getCompanyCd(), page.kyaMailAddress) ){
				List<Object> olist = new ArrayList<Object>();
				olist.add(page.kyaMailAddress);
				throw new SRuntimeException("Eapp1172", olist.toArray());
			}
			//メール登録時アドレス区分選択必須
			if( GrStr.isBlank(page.makKbn) )throw new SRuntimeException("Eapp1175");
		}
//		//会員番号チェック
//		if(!GrStr.isBlank(page.kyaKaiinNo)){
//			if( this.chkKyaKaiinNo(page.getHansokuUserDto().getCompanyCd(), page.kyaKaiinNo) ){
//				List<Object> olist = new ArrayList<Object>();
//				olist.add(page.kyaKaiinNo);
//				throw new SRuntimeException("Eapp1173", olist.toArray());
//			}
//		}
		//生年月日桁数チェック
		if (page.kyaBirthday != null && GrDate.dateToStr(page.kyaBirthday, "yyyy/MM/dd").length() > 10) {
//			List<Object> olist = new ArrayList<Object>();
//			olist.add(page.kyaKaiinNo);
			throw new SRuntimeException("Eapp117c"/*, olist.toArray()*/);
		}

		//初回来店動機が必須の場合のチェック
		if(page.kokyakuOfficeItems.size() != 0){
			for(OfficeDto o : page.kokyakuOfficeItems) {
				//所属店舗のチェックがあるか
				if(o.isKomFlg()) {
					PosSystemManageDto pDto = this.selectPosSystemManageDto(page.getHansokuUserDto().getCompanyCd(), o.getOfficeCd());
					//初回来店動機が必須かチェック
					if(pDto.isPsmRaitenDouki()) {
						//初回来店動機が必須の場合、未設定はエラー
						if(page.kyaDoukiCd == null) {
							throw new SRuntimeException("Eapp1975");
						}
					}
				}
			}
		}

		//会員ランク機能が有効、かつランク有、ランクに有効期限有
		if (page.customizeMemberRankFlg && page.memberRankCd != null && page.selectMemberRankLimitFlg) {

			//有効期間 開始があって終了が無い
			if (page.rankLimitStartDate != null && page.rankLimitEndDate == null) {
				throw new SRuntimeException("Eapp117t");

			//開始が無くて、終了がある
			} else if (page.rankLimitStartDate == null && page.rankLimitEndDate != null) {

				throw new SRuntimeException("Eapp117s");

			//両方入力有
			} else if (page.rankLimitStartDate != null && page.rankLimitEndDate != null) {

				if (GrDate.compareToTimestamp(page.rankLimitStartDate, page.rankLimitEndDate) == 1) {
					throw new SRuntimeException("Eapp117u");
				}
			}
		}
	}

	/**
	 * 他社レセコン連携 入力チェック
	 *
	 * @param page
	 * @throws SRuntimeException
	 * @throws ParseException
	 */
	public void validateDataOutsideRezeptLink(final Hmma01701Page page) throws SRuntimeException, ParseException{

		//String insuranceStr = "保険者情報ありの場合は、";
		String insuranceStr = "";

		//患者名は必須
		if (GrStr.isBlank(page.kyaNameSei) || GrStr.isBlank(page.kyaNameMei)) {
			Object[] args = {"",insuranceStr+"患者の名前"};
			throw new SRuntimeException("Eapp0048", args);
		}
		//患者の性別は必須
		if (GrStr.isBlank(page.kyaSex)) {
			Object[] args = {"",insuranceStr+"患者の性別"};
			throw new SRuntimeException("Eapp0048", args);
		}

		//生年月日は必須
		if (page.kyaBirthday == null) {
			Object[] args = {"",insuranceStr+"患者の生年月日"};
			throw new SRuntimeException("Eapp0048", args);
		}

		//住所は必須（郵便番号、番地、アパート・マンションは任意）
		if (GrStr.isBlank(page.kyaAddress1) || GrStr.isBlank(page.kyaAddCd)) {
			Object[] args = {"",insuranceStr+"患者の住所（都道府県、市・区）"};
			throw new SRuntimeException("Eapp0048", args);
		}

		//保険者番号は必須
		if (GrStr.isBlank(page.insuranceNumber)) {
			Object[] args = {"",insuranceStr+"保険者番号"};
			throw new SRuntimeException("Eapp0048", args);
		}

		//保険者番号の存在確認
		String[] buf = this.hmCommonLogic.getInsuranceName(page.outsideRezeptCd, page.insuranceNumber);
		if (buf == null) {
			throw new SRuntimeException("Eapp117w");
		}

		//資格取得日（取得日＞期限日でエラー）
		if (page.licenseDate != null && page.licenseLimitDate != null) {
			if (GrDate.checkTime(page.licenseDate, page.licenseLimitDate)) {
				throw new SRuntimeException("Eapp117x");
			}
		}

		//続柄は必須
		if (GrStr.isBlank(page.relationshipKbn)) {
			Object[] args = {"","続柄"};
			throw new SRuntimeException("Eapp0048", args);
		}

		//負担割合は必須
		if (GrStr.isBlank(page.burdenRatioKbn)) {
			Object[] args = {"","負担割合"};
			throw new SRuntimeException("Eapp0048", args);
		}

		//続柄が本人以外なら被保険者は必須（名前、住所、性別）
		if (!"1".equals(page.relationshipKbn)) {
			//名前は必須
			if (GrStr.isBlank(page.insuredNameSei) || GrStr.isBlank(page.insuredNameMei)) {
				Object[] args = {"","被保険者の名前"};
				throw new SRuntimeException("Eapp0048", args);
			}
			//フリガナは必須
			if (GrStr.isBlank(page.insuredNameKana)) {
				Object[] args = {"","被保険者のフリガナ"};
				throw new SRuntimeException("Eapp0048", args);
			}
			//性別は必須
			if (GrStr.isBlank(page.insuredGenderKbn)) {
				Object[] args = {"","被保険者の性別"};
				throw new SRuntimeException("Eapp0048", args);
			}
			//住所は必須（郵便番号、番地、アパート・マンションは任意）
			if (GrStr.isBlank(page.insuredAddress1) || GrStr.isBlank(page.insuredAddCd)) {
				Object[] args = {"","被保険者の住所（都道府県、市・区）"};
				throw new SRuntimeException("Eapp0048", args);
			}
		}

		//保険種別
		String insuranceType = this.hmCommonLogic.getInsuranceType(page.outsideRezeptCd, page.insuranceNumber);

		//後期高齢は番号(8桁)必須
		if ("10".equals(insuranceType) && (GrStr.isBlank(page.insNumber) || page.insNumber.length() != 8)) {
			Object[] args = {"","後期高齢は番号(8桁)"};
			throw new SRuntimeException("Eapp0048", args);
		}

		//船員かつ続柄が本人以外かつ負担0割ならエラー
		if ("03".equals(insuranceType) && !"1".equals(page.relationshipKbn) && "11".equals(page.burdenRatioKbn)) {
			Object[] args = {"船員0割は続柄が本人以外で登録できません。"};
			throw new SRuntimeException("Eapp0051", args);
		}
	}


	/**
	 * 担当営業新規登録
	 * @param  ページクラス
	 * @return 登録件数
	 * @throws NoSuchPaddingException
	 * @throws NoSuchAlgorithmException
	 * @throws BadPaddingException
	 * @throws IllegalBlockSizeException
	 * @throws InvalidKeyException
	 * @throws ZipException
	 */
	public int doInsert(final Hmma01701Page page)
	throws SRuntimeException, IOException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException, ZipException {

		int cnt = 0;	//登録結果件数

		// 画面情報をテーブルDTOにセット
		final KokyakuDto dto = setTableDto(page);
		// 登録
		try {

			cnt = this.kokyakuDao.insert(dto);
			// 新規登録で自動登録した顧客コードを取得
			Integer kokyakuCd = this.kokyakuDao.getCurrvalKokyakuCdSeq();

			// メルマガ購読顧客登録
			if (page.mgLisDspFlg) {
				this.insMgReaderByform(
				// メルマガリスト
						page.mailMagazineItems,
						// 新規登録顧客コード
						kokyakuCd,
						// ログイン者ID
						page.getHansokuUserDto().getHaUserId());
			}

			//顧客グループリンク登録
			this.insertKokyakuKanriGroup(
					page.kokyakuGroupItems,
					kokyakuCd,
					page.getHansokuUserDto());

			//顧客所属店舗マッピング登録
			this.insertKokyakuOfficeMapping(
					page.kokyakuOfficeItems,
					kokyakuCd,
					dto.getKyaKaiinNo(),
					page.getHansokuUserDto());


			//会員ランク機能が有効、かつランク有
			if (page.customizeMemberRankFlg && page.memberRankCd != null) {

				KokyakuMemberRankDto kokyakuMemberRankDto = new KokyakuMemberRankDto();

				kokyakuMemberRankDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
				kokyakuMemberRankDto.setKokyakuCd(kokyakuCd);
				kokyakuMemberRankDto.setMemberRankCd(page.memberRankCd);
				if (page.selectMemberRankLimitFlg) {
					kokyakuMemberRankDto.setRankLimitStartDate(page.rankLimitStartDate);
					kokyakuMemberRankDto.setRankLimitEndDate(page.rankLimitEndDate);
				} else {
					kokyakuMemberRankDto.setRankLimitStartDate(null);
					kokyakuMemberRankDto.setRankLimitEndDate(null);
				}
				kokyakuMemberRankDto.setRegUser(page.getHansokuUserDto().getHaUserId());
				kokyakuMemberRankDto.setRegDate(GrDate.getSysTimestamp());
				kokyakuMemberRankDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
				kokyakuMemberRankDto.setTimestamp(GrDate.getSysTimestamp());
				kokyakuMemberRankDao.insert(kokyakuMemberRankDto);

			}

			dto.setKokyakuCd(kokyakuCd);

		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		//他社レセコン連携の顧客登録
		insertOutsideRezeptLink(page, dto);


		return cnt;
	}

	/**
	 * 他社レセコン連携の顧客登録
	 *
	 * @param  page
	 * @param  dto
	 *
	 * @throws NoSuchPaddingException
	 * @throws NoSuchAlgorithmException
	 * @throws BadPaddingException
	 * @throws IllegalBlockSizeException
	 * @throws InvalidKeyException
	 * @throws IOException
	 * @throws ZipException
	 */
	private void insertOutsideRezeptLink(final Hmma01701Page page, final KokyakuDto dto) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException, ZipException, IOException {

		//他社レセコン連携
		if (page.outsideRezeptLinkFlg) {

			KokyakuRezeptDto kokyakuRezeptDto = new KokyakuRezeptDto();

			CompanyDto companyDto = this.companyDao.selectById(dto.getCompanyCd());
			//他社連携レセコン種別
			String outsideRezeptCd = companyDto.getOutsideRezeptCd();
			//他社連携レセコン 会社識別子
			String outsideRezeptLinkKey = companyDto.getOutsideRezeptLinkKey();
			companyDto = null;


			//会社コード
			kokyakuRezeptDto.setCompanyCd(dto.getCompanyCd());
			//顧客コード
			kokyakuRezeptDto.setKokyakuCd(dto.getKokyakuCd());
			//顧客連携キー（PK、レセコンで共通の顧客識別子）
			kokyakuRezeptDto.setRezeptLinkKey(outsideRezeptLinkKey+"-"+dto.getKokyakuCd());
			//保険者情報の有無
			kokyakuRezeptDto.setInsuranceFlg(page.insuranceFlg);
			//保険開始日
			kokyakuRezeptDto.setMedicalDate(page.medicalDate);
			//登録ユーザ
			kokyakuRezeptDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			//登録日付
			kokyakuRezeptDto.setRegDate(GrDate.getSysTimestamp());
			//更新ユーザ
			kokyakuRezeptDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			//更新日付
			kokyakuRezeptDto.setTimestamp(GrDate.getSysTimestamp());

			//保険情報有
			if (page.insuranceFlg) {

				//保険者番号
				kokyakuRezeptDto.setInsuranceNumber(page.insuranceNumber);

				//記号・番号の暗号化キー
				GrCipher grCipher = null;
				if (!GrStr.isBlank(page.insSymbol) || !GrStr.isBlank(page.insNumber)) {
					HanyouMastDto hanyouMastDto = this.hanyouMastDao.selectByPKey(HmConst.HCD_OUTSIDE_REZEPT_ENCRYPT_KEY, outsideRezeptCd);
					if (hanyouMastDto != null && !GrStr.isBlank(hanyouMastDto.getItemName())) {
						grCipher = new GrCipher(hanyouMastDto.getItemName());
					}
				}
				//記号（暗号化した値で保存される）
				if (!GrStr.isBlank(page.insSymbol)) {
					if (grCipher != null) {
						kokyakuRezeptDto.setInsSymbol(grCipher.encryptHexString(page.insSymbol));
					} else {
						kokyakuRezeptDto.setInsSymbol(page.insSymbol);
					}
				} else {
					kokyakuRezeptDto.setInsSymbol(null);
				}
				//番号（暗号化した値で保存される）
				if (!GrStr.isBlank(page.insNumber)) {
					if (grCipher != null) {
						kokyakuRezeptDto.setInsNumber(grCipher.encryptHexString(page.insNumber));
					} else {
						kokyakuRezeptDto.setInsNumber(page.insNumber);
					}
				} else {
					kokyakuRezeptDto.setInsNumber(null);
				}
				//保険 資格取得日
				kokyakuRezeptDto.setLicenseDate(page.licenseDate);
				//保険 期限
				kokyakuRezeptDto.setLicenseLimitDate(page.licenseLimitDate);
				//保険 事業所名
				kokyakuRezeptDto.setInsOfficeName(page.insOfficeName);
				//保険 事業所住所
				kokyakuRezeptDto.setInsOfficeAddress(page.insOfficeAddress);
				//保険 続柄（本人：1、家族：2、退職世帯主別/準世帯主：3）
				kokyakuRezeptDto.setRelationshipKbn(page.relationshipKbn);
				//保険 負担割合（3割：1、未収10割：2、就学前2割：3、前期高齢1割：4、前期高齢2割：5、前期高齢3割：6、...
				kokyakuRezeptDto.setBurdenRatioKbn(page.burdenRatioKbn);

				//続柄が本人で被保険者が未入力なら患者の値を入れる
				boolean himselfFlg = "1".equals(page.relationshipKbn);
				//被保険者・世帯主 名前（姓）
				if (himselfFlg && GrStr.isBlank(page.insuredNameSei)) {
					kokyakuRezeptDto.setInsuredNameSei(page.kyaNameSei);
				} else {
					kokyakuRezeptDto.setInsuredNameSei(page.insuredNameSei);
				}
				//被保険者・世帯主 名前（名）
				if (himselfFlg && GrStr.isBlank(page.insuredNameMei)) {
					kokyakuRezeptDto.setInsuredNameMei(page.kyaNameMei);
				} else {
					kokyakuRezeptDto.setInsuredNameMei(page.insuredNameMei);
				}
				//被保険者・世帯主 フリガナ
				if (himselfFlg && GrStr.isBlank(page.insuredNameKana)) {
					kokyakuRezeptDto.setInsuredNameKana(page.kyaFurigana);
				} else {
					kokyakuRezeptDto.setInsuredNameKana(page.insuredNameKana);
				}
				//被保険者・世帯主 性別（男：1、女：2）
				if (himselfFlg && GrStr.isBlank(page.insuredGenderKbn)) {
					kokyakuRezeptDto.setInsuredGenderKbn(page.kyaSex);
				} else {
					kokyakuRezeptDto.setInsuredGenderKbn(page.insuredGenderKbn);
				}
				//被保険者・世帯主 郵便番号
				if (himselfFlg && GrStr.isBlank(page.insuredPostNo)) {
					kokyakuRezeptDto.setInsuredPostNo(page.kyaPostNo1);
				} else {
					kokyakuRezeptDto.setInsuredPostNo(page.insuredPostNo);
				}
				//被保険者・世帯主 都道府県コード
				if (himselfFlg && GrStr.isBlank(page.insuredAddCd)) {
					kokyakuRezeptDto.setInsuredAddCd(page.kyaAddCd);
				} else {
					kokyakuRezeptDto.setInsuredAddCd(page.insuredAddCd);
				}
				//被保険者・世帯主 住所１
				if (himselfFlg && GrStr.isBlank(page.insuredAddress1)) {
					kokyakuRezeptDto.setInsuredAddress1(page.kyaAddress1);
				} else {
					kokyakuRezeptDto.setInsuredAddress1(page.insuredAddress1);
				}
				//被保険者・世帯主 住所２
				if (himselfFlg && GrStr.isBlank(page.insuredAddress2)) {
					kokyakuRezeptDto.setInsuredAddress2(page.kyaAddress2);
				} else {
					kokyakuRezeptDto.setInsuredAddress2(page.insuredAddress2);
				}
				//被保険者・世帯主 住所３
				if (himselfFlg && GrStr.isBlank(page.insuredAddress3)) {
					kokyakuRezeptDto.setInsuredAddress3(page.kyaAddress3);
				} else {
					kokyakuRezeptDto.setInsuredAddress3(page.insuredAddress3);
				}
				//被保険者・世帯主 電話番号
				if (himselfFlg && GrStr.isBlank(page.insuredTel)) {
					//携帯番号を優先
					if (!GrStr.isBlank(page.kyaMTel1)) {
						kokyakuRezeptDto.setInsuredTel(page.kyaMTel1);
					} else if (!GrStr.isBlank(page.kyaTel1)) {
						kokyakuRezeptDto.setInsuredTel(page.kyaTel1);
					}
				} else {
					kokyakuRezeptDto.setInsuredTel(page.insuredTel);
				}
				//医療助成の有無
				kokyakuRezeptDto.setAssistFlg(page.assistFlg);
				//保険者名
				kokyakuRezeptDto.setInsuranceName(page.insuranceName);
				//保険者種別
				kokyakuRezeptDto.setInsuranceType(page.insuranceType);

			}
			this.kokyakuRezeptDao.insert(kokyakuRezeptDto);

			List<HashMap<String, Object>> kokyaku_data_list = new ArrayList<HashMap<String, Object>>();
			HashMap<String, Object> kokyaku_data = new HashMap<String, Object>();
			kokyaku_data.put("KokyakuDto", dto);
			kokyakuRezeptDto.setCsvOpeKbn("I");
			kokyaku_data.put("KokyakuRezeptDto", kokyakuRezeptDto);
			kokyaku_data_list.add(kokyaku_data);
			//csvファイル出力(パスワード付きzip)
			this.outsideKokyakuRezeptLinkLogic.createKokyakuRezeptCsv(page.getHansokuUserDto().getCompanyCd(), kokyaku_data_list, page.getHansokuUserDto().getHaUserId());
		}
	}

	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private KokyakuDto setTableDto(final Hmma01701Page page){

		KokyakuDto kyaDto = new KokyakuDto();
		kyaDto.setCompanyCd(
				page.getHansokuUserDto().getCompanyCd());		//会社コード（ログイン者会社コード）
		kyaDto.setKyaKbn(HmConst.KYA_KBN_KOJIN);				//顧客区分(個人)
		kyaDto.setKyaTantouCd(page.kyaTantouCd);				//担当者コード（当社担当者）
		kyaDto.setKyaNameSei(page.kyaNameSei);					//顧客名（姓）
		kyaDto.setKyaNameMei(page.kyaNameMei);					//顧客名（名）
		kyaDto.setKyaName(
			this.getName(page.kyaNameSei, page.kyaNameMei));	//顧客名
		kyaDto.setKyaFurigana(page.kyaFurigana);				//フリガナ
		kyaDto.setKyaKeisyo(page.kyaKeisyo);					//敬称
		kyaDto.setKyaSex(page.kyaSex);							//性別
		kyaDto.setKyaBType(page.kyaBType);						//血液型
		kyaDto.setKyaPostNo1(page.kyaPostNo1);					//郵便番号1
//		kyaDto.setKyaPostNo2(page.kyaPostNo2);					//郵便番号2
		kyaDto.setKyaAddCd(page.kyaAddCd);						//都道府県コード
		kyaDto.setKyaAddress1(page.kyaAddress1);				//住所1
		kyaDto.setKyaAddress2(page.kyaAddress2);				//住所2
		kyaDto.setKyaAddress3(page.kyaAddress3);				//住所3
		kyaDto.setKyaBirthday(page.kyaBirthday);				//生年月日
		kyaDto.setKyaNendai(page.kyaNendai);					//年代
		kyaDto.setKyaTel1(page.kyaTel1);						//電話番号1
//		kyaDto.setKyaTel2(page.kyaTel2);						//電話番号2
//		kyaDto.setKyaTel3(page.kyaTel3);						//電話番号3
		kyaDto.setKyaMTel1(page.kyaMTel1);						//携帯番号1
//		kyaDto.setKyaMTel2(page.kyaMTel2);						//携帯番号2
//		kyaDto.setKyaMTel3(page.kyaMTel3);						//携帯番号3
		kyaDto.setKyaFax1(page.kyaFax1);						//FAX番号1
//		kyaDto.setKyaFax2(page.kyaFax2);						//FAX番号2
//		kyaDto.setKyaFax3(page.kyaFax3);						//FAX番号3
		kyaDto.setKyaHpUrl(page.kyaHpUrl);						//ホームページアドレス
		kyaDto.setKyaMailAddress(page.kyaMailAddress);			//メールアドレス
		kyaDto.setMakKbn(page.makKbn);							//アドレス区分
		kyaDto.setMgFlg(page.mgFlg);							//メルマガ購入フラグ
		kyaDto.setAfmailFlg(page.afmailFlg);					//アフターフォローメール購読フラグ
		kyaDto.setNlmailFlg(page.nlmailFlg);					//ニュースレター購読フラグ
		kyaDto.setLmappPushFlg(page.lmappPushFlg);				//LMアプリプッシュ通知対象フラグ
		kyaDto.setEnqFlg(page.enqFlg);							//アンケート通知フラグ
//		if (GrStr.isBlank(page.kyaKaiinNo)
//				&& this.kounyuServiceDao.selectCntByServiceCatCd(
//						page.getHansokuUserDto().getCompanyCd(),
//						HmConst.SERVICE_CAT_CD_POS) > 0) {
//			try {
//				//会員番号
//				page.kyaKaiinNo =
//					this.kokyakuLogic.createKaiinNoByHaUser(
//							page.getHansokuUserDto().getCompanyCd(),
//							page.getHansokuUserDto().getHaUserId());
//			} catch (Exception e) {
//				throw new SRuntimeException("Wapp1178");
//			}
//		}
		kyaDto.setKyaKaiinNo(this.kokyakuLogic.createKaiinNo());//会員番号
		kyaDto.setKyaPublicKaiinNo(page.kyaPublicKaiinNo);		//公開会員番号
		kyaDto.setKyaSyokugyoCd(page.kyaSyokugyoCd);			//職業コード
		kyaDto.setKyaKinmuSakiMei(page.kyaKinmuSakiMei);		//勤務先名
		kyaDto.setKyaBsyo(page.kyaBsyo);						//部署名
		kyaDto.setKyaYakusyoku(page.kyaYakusyoku);				//役職名
		kyaDto.setKyaKinmuSakiTel1(page.kyaKinmuSakiTel1);		//勤務先電話番号1
//		kyaDto.setKyaKinmuSakiTel2(page.kyaKinmuSakiTel2);		//勤務先電話番号2
//		kyaDto.setKyaKinmuSakiTel3(page.kyaKinmuSakiTel3);		//勤務先電話番号3
		kyaDto.setKyaKinmuSakiPost1(page.kyaKinmuSakiPost1);	//勤務先郵便番号1
//		kyaDto.setKyaKinmuSakiPost2(page.kyaKinmuSakiPost2);	//勤務先郵便番号2
		kyaDto.setKyaKinmuSakiAddCd(page.kyaKinmuSakiAddCd);	//勤務先都道府県コード
		kyaDto.setKyaKinmuSakiAdd1(page.kyaKinmuSakiAdd1);		//勤務先住所1
		kyaDto.setKyaKinmuSakiAdd2(page.kyaKinmuSakiAdd2);		//勤務先住所2
		kyaDto.setKyaKinmuSakiAdd3(page.kyaKinmuSakiAdd3);		//勤務先住所3
		kyaDto.setKyaRenmei1Sei(page.kyaRenmei1Sei);			//連名１（姓）
		kyaDto.setKyaRenmei1Mei(page.kyaRenmei1Mei);			//連名１（名）
		kyaDto.setKyaRenmei2Sei(page.kyaRenmei2Sei);			//連名２（姓）
		kyaDto.setKyaRenmei2Mei(page.kyaRenmei2Mei);			//連名２（名）
		kyaDto.setKyaRenmei3Sei(page.kyaRenmei3Sei);			//連名３（姓）
		kyaDto.setKyaRenmei3Mei(page.kyaRenmei3Mei);			//連名３（名）
		kyaDto.setKyaRenmei4Sei(page.kyaRenmei4Sei);			//連名４（姓）
		kyaDto.setKyaRenmei4Mei(page.kyaRenmei4Mei);			//連名４（名）
		kyaDto.setKyaVisitCount(page.kyaVisitCount);			//購入回数
		kyaDto.setKyaPoint(page.kyaPoint);			//累計ポイント
		if( null != page.kyaLastPurchaseTime ){
			if( null == page.kyaLastPurchaseDay ){
				//最新来店日
				page.kyaLastPurchaseDay = this.combineKyaLastPurchaseDateTime(GrDate.getSysTimestamp(), page.kyaLastPurchaseTime);
			}else{
				page.kyaLastPurchaseDay = this.combineKyaLastPurchaseDateTime(page.kyaLastPurchaseDay, page.kyaLastPurchaseTime);
			}
		}
		kyaDto.setKyaLastPurchaseDate(page.kyaLastPurchaseDay);//最新来店日時
		kyaDto.setKyaBikou(page.kyaBikou);						//備考
		kyaDto.setKyaDmFlg(page.kyaDmFlg);						//DM配信フラグ
		kyaDto.setDmAddressKbn(page.dmAddressKbn);				//DM宛先住所
		kyaDto.setKyaKinmuSakiDmFlg(page.kyaKinmuSakiDmFlg);	//DM宛先に勤務先名を表示フラグ
		kyaDto.setKyaBsyoDmFlg(page.kyaBsyoDmFlg);				//DM宛先に部署名を表示フラグ
		kyaDto.setKyaYakusyokuDmFlg(page.kyaYakusyokuDmFlg);	//DM宛先に役職名を表示フラグ

		kyaDto.setKyaDouki(page.kyaDoukiCd);					//来店動機
		if( null != page.kyaDoukiDateTime ){
			if( null == page.kyaDoukiDateDay ){
				page.kyaDoukiDateDay = this.combineKyaLastPurchaseDateTime(GrDate.getSysTimestamp(), page.kyaDoukiDateTime);
			}else{
				page.kyaDoukiDateDay = this.combineKyaLastPurchaseDateTime(page.kyaDoukiDateDay, page.kyaDoukiDateTime);
			}
		}else{
			if( null == page.kyaDoukiDateDay ){
				page.kyaDoukiDateDay = GrDate.getSysTimestamp();
			}
		}
		if(null != page.kyaDoukiCd) {
			kyaDto.setKyaDoukiDate(page.kyaDoukiDateDay);//初回来店動機登録日
		}else{
			kyaDto.setKyaDoukiDate(null);//初回来店動機登録日
		}

		kyaDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		//FEJのためパスワード追加
		kyaDto.setKyaPass(page.kyaPass);

		kyaDto.setKyaDummyFlag(page.kyaDummyFlag);
		if(page.isCustomizePatientRegistrationCard()) {
			kyaDto.setPatientRegistrationCardNumber(page.patientRegistrationCardNumber);
		}

		kyaDto.setCourse(page.course);
		kyaDto.setChargeUserId(page.chargeUserId);
		kyaDto.setSpaUserId(page.spaUserId);
		kyaDto.setShokaisyaCd(page.shokaisyaCd);
		kyaDto.setAdmissionDate(page.admissionDate);
		kyaDto.setExperienceDate(page.experienceDate);

		return kyaDto;
	}

	/**
	 * 名前取得
	 * @param sei
	 * @param mei
	 * @return
	 */
	private String getName(String sei, String mei){

		if( GrStr.isBlank(sei) ){
			if( GrStr.isBlank(mei) ){
				return "";
			}else{
				return mei;
			}
		}else{
			if( GrStr.isBlank(mei) ){
				return sei;
			}else{
				return sei + "　" + mei;
			}
		}
	}

	/**
	 * POS管理テーブルを取得する
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public PosSystemManageDto selectPosSystemManageDto(final Integer companyCd, final Integer officeCd) {
		return posSystemManageDao.selectByCoOfId(companyCd, officeCd);
	}

}
