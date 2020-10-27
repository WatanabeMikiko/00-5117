package jp.co.groony.hm.web.hmma.hmma028;

import java.util.List;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ContractIssueCourseTicketsDao;
import jp.co.groony.hm.dao.ContractIssueDao;
import jp.co.groony.hm.dao.ContractIssueGoodsSellDao;
import jp.co.groony.hm.dao.ContractSettingDao;
import jp.co.groony.hm.dto.ContractIssueCourseTicketsDto;
import jp.co.groony.hm.dto.ContractIssueDto;
import jp.co.groony.hm.dto.ContractIssueGoodsSellDto;
import jp.co.groony.hm.dto.ContractSettingDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 予約管理-新規顧客ダイアログ ロジック
 * @author shirokawa
 */
public class Hmma02831Logic extends Hmma028Logic {

	/**
	 * 契約書発行データDAO
	 */
	public ContractIssueDao contractIssueDao;
	/**
	 * 契約書発行データ（コースチケット）DAO
	 */
	public ContractIssueCourseTicketsDao contractIssueCourseTicketsDao;
	/**
	 * 契約書発行データ（店販商品）DAO
	 */
	public ContractIssueGoodsSellDao contractIssueGoodsSellDao;
	/**
	 * 契約書設定DAO
	 */
	public ContractSettingDao contractSettingDao;

	/***
	 * 汎用マスタから月のリストを取得
	 * @return 年リスト
	 */
	public List<FormListDto> getYearFormList() {
		return this.hmCommonLogic.getFormList(null, HmConst.HCD_YEAR_CD);
	}

	/***
	 * 汎用マスタから月のリストを取得
	 * @return 月リスト
	 */
	public List<FormListDto> getMonthFormList() {
		return this.hmCommonLogic.getFormList(null, HmConst.HCD_MONTH_CD);
	}

	/***
	 * 汎用マスタから日のリストを取得
	 * @return 日リスト
	 */
	public List<FormListDto> getDayFormList() {
		return this.hmCommonLogic.getFormList(null, HmConst.HCD_DAY_CD);
	}

	/**
	 * 契約書発行データ取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public ContractIssueDto getContractIssue(Integer companyCd, Integer officeCd, String termId, Long reservationCd){

		ContractIssueDto ci = this.contractIssueDao.selectById(companyCd, officeCd, termId, reservationCd);

		//未設定の場合、初期設定する
		if(!ci.isContractIssueFlag()){

			//契約日（参照元：予約日）
			ci.setCiPrintContractDate(ci.getReservationDate());

			//担当者名（参照元：担当者IDから取得した担当者名、無い場合は受信時の担当者名）
			String tantouName = null;
			HansokuUserDto tantou = this.hansokuUserDao.selectById(companyCd, ci.getTantouId());
			if(tantou != null)tantouName = tantou.getHaUserName();
			if(tantouName == null)tantouName = ci.getReceiveTantouName();
			ci.setCiPrintTantouName(GrStr.cutByteLength(tantouName, 32));

			//顧客名（参照元：会員番号から取得した顧客名、無い場合は受信時の顧客名）
			String kyaName = null;
			KokyakuDto kya = this.kokyakuDao.selectByKaiinNo(companyCd, ci.getKaiinNo());
			if(kya != null)kyaName = kya.getKyaName();
			if(kyaName == null)kyaName = ci.getReceiveKyaName();
			ci.setCiPrintKyaName(GrStr.cutByteLength(kyaName, 32));

			//顧客の各値は顧客が取得できた場合のみ設定する
			if(kya != null){

				//顧客のフリガナ（参照元：会員番号から取得したフリガナ）
				ci.setCiPrintKyaFurigana(GrStr.cutByteLength(kya.getKyaFurigana(), 32));

				//顧客の公開会員番号（参照元：会員番号から取得した公開会員番号）
				ci.setCiPrintKyaPublicKaiinNo(GrStr.cutByteLength(kya.getKyaPublicKaiinNo(), 25));

				//顧客の誕生日（参照元：会員番号から取得した誕生日）
				ci.setCiPrintKyaBirthday(GrDate.dateToTimestamp(kya.getKyaBirthday()));

				//顧客の郵便番号（参照元：会員番号から取得した郵便番号）
				ci.setCiPrintKyaPostNo(GrStr.cutByteLength(kya.getKyaPostNo1(), 20));

				//顧客の住所（参照元：会員番号から取得した住所）
				String kyaAddress = "";
				if(!GrStr.isBlank(kya.getKyaAddCd()))kyaAddress += this.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, kya.getKyaAddCd());
				if(!GrStr.isBlank(kya.getKyaAddress1()))kyaAddress += kya.getKyaAddress1();
				if(!GrStr.isBlank(kya.getKyaAddress2()))kyaAddress += kya.getKyaAddress2();
				if(!GrStr.isBlank(kya.getKyaAddress3()))kyaAddress += kya.getKyaAddress3();
				ci.setCiPrintKyaAddress(GrStr.cutByteLength(kyaAddress, 87));

				//顧客の電話番号（参照元：会員番号から取得した電話番号）
				ci.setCiPrintKyaTel(kya.getKyaTel1());

				//顧客の職業コード（参照元：会員番号から取得した職業コード）
				ci.setCiPrintKyaSyokugyoCd(kya.getKyaSyokugyoCd());

				//顧客の勤務先名（参照元：会員番号から取得した勤務先名）
				ci.setCiPrintKyaKinmuSakiMei(GrStr.cutByteLength(kya.getKyaKinmuSakiMei(), 59));

				//顧客の勤務先郵便番号（参照元：会員番号から取得した勤務先郵便番号）
				ci.setCiPrintKyaKinmuSakiPost(GrStr.cutByteLength(kya.getKyaKinmuSakiPost1(), 22));

				//顧客の勤務先住所（参照元：会員番号から取得した勤務先住所）
				String KyaKinmuSakiAdd = "";
				if(!GrStr.isBlank(kya.getKyaKinmuSakiAddCd()))KyaKinmuSakiAdd += this.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, kya.getKyaKinmuSakiAddCd());
				if(!GrStr.isBlank(kya.getKyaKinmuSakiAdd1()))KyaKinmuSakiAdd += kya.getKyaKinmuSakiAdd1();
				if(!GrStr.isBlank(kya.getKyaKinmuSakiAdd2()))KyaKinmuSakiAdd += kya.getKyaKinmuSakiAdd2();
				if(!GrStr.isBlank(kya.getKyaKinmuSakiAdd3()))KyaKinmuSakiAdd += kya.getKyaKinmuSakiAdd3();
				ci.setCiPrintKyaKinmuSakiAdd(GrStr.cutByteLength(KyaKinmuSakiAdd, 60));

			}

			//入会期間（開始）（参照元：予約日）
			ci.setCiPrintEntranceStartDate(ci.getReservationDate());

			//入会期間（終了）（参照元：予約日）
			ci.setCiPrintEntranceEndDate(ci.getReservationDate());

			//役務提供期間（開始）（参照元：予約日）
			ci.setCiPrintServiceStartDate(ci.getReservationDate());

			//役務提供期間（終了）（参照元：最大利用期限）
			ci.setCiPrintServiceEndDate(ci.getMaxLimitDate());

			//契約書設定で設定した内容を取得（マスタメンテで文字数は制限済み）
			ContractSettingDto cs =  this.contractSettingDao.selectById(companyCd, officeCd);
			if(cs != null){
				//会社情報の法人名（参照元：契約書設定で設定した内容）
				ci.setCiPrintCorporateName(cs.getCsCorporateName());
				//会社情報の代表者名（参照元：契約書設定で設定した内容）
				ci.setCiPrintCorporateRepresentativeName(cs.getCsRepresentativeName());
				//会社情報の郵便番号（参照元：契約書設定で設定した内容）
				ci.setCiPrintCorporatePostNo(cs.getCsPostNo());
				//会社情報の住所（参照元：契約書設定で設定した内容）
				ci.setCiPrintCorporateAddress(cs.getCsAddress());
				//会社情報の電話（参照元：契約書設定で設定した内容）
				ci.setCiPrintCorporateTel(cs.getCsTel());
			}

		}

		return ci;

	}

	/**
	 * 契約書発行データ（コースチケット）取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public List<ContractIssueCourseTicketsDto> getContractIssueCourseTickets(Integer companyCd, Integer officeCd, String termId, Long reservationCd){
		return this.contractIssueCourseTicketsDao.selectByReservationCd(companyCd, officeCd, termId, reservationCd);
	}

	/**
	 * 契約書発行データ（店販商品）取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public List<ContractIssueGoodsSellDto> getContractIssueGoodsSell(Integer companyCd, Integer officeCd, String termId, Long reservationCd){
		return this.contractIssueGoodsSellDao.selectByReservationCd(companyCd, officeCd, termId, reservationCd);
	}

	/**
	 * 契約書発行データ更新
	 * @param contractIssueDto
	 * @param contractIssueGoodsSellDtoList
	 * @param userId
	 * @return
	 */
	public int updateContractIssue(ContractIssueDto contractIssueDto, List<ContractIssueGoodsSellDto> contractIssueGoodsSellDtoList, String userId, Integer companyCd, Integer officeCd, String termId, Long reservationCd){

		int cnt = 0;

		ContractIssueDto ci = this.contractIssueDao.selectById(companyCd, officeCd, termId, reservationCd);

		contractIssueDto.setUpdUser(userId);
		if(ci.getTimestamp().equals(contractIssueDto.getTimestamp())){
			cnt += this.contractIssueDao.update(contractIssueDto);

			for(ContractIssueGoodsSellDto contractIssueGoodsSellDto : contractIssueGoodsSellDtoList){
				contractIssueGoodsSellDto.setUpdUser(userId);
				cnt += this.contractIssueGoodsSellDao.update(contractIssueGoodsSellDto);
			}
		} else {
			throw new SRuntimeException("Eapp1967");
		}
		return cnt;
	}

}
