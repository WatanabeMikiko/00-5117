package jp.co.groony.hm.web.hmms.hmms081;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

import jp.co.groony.hm.dao.ContractIssueCourseTicketsDao;
import jp.co.groony.hm.dao.ContractIssueDao;
import jp.co.groony.hm.dao.ContractIssueGoodsSellDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dto.ContractIssueCourseTicketsDto;
import jp.co.groony.hm.dto.ContractIssueDto;
import jp.co.groony.hm.dto.ContractIssueGoodsSellDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

/**
 * android POS 契約内容送信の受信 ロジッククラス
 * @author shirokawa
 */
public class Hmms08102Logic extends Hmms081Logic {

	/**
	 * 顧客マスタDao
	 */
	public KokyakuDao kokyakuDao;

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
	 * HTTPレスポンスOK
	 */
	private static final String HTTP_RESPONSE_OK = "0";

	/**
	 * HTTPレスポンス会員なしNG
	 */
	private static final String HTTP_RESPONSE_KAIIN_NG = "1";

	/**
	 * パラメータから会員番号を発行しPOSに返す形にする
	 * @param parameter
	 * @return
	 * @throws Exception
	 */
	public String parameterToResponse(String parameter) throws Exception{

		LinkedHashMap<String, Object> map = JSON.decode(parameter);

		ContractIssueDto contractIssue = new ContractIssueDto();

		Integer companyCd = this.objectToInteger(map.get("companyCd"));
		Integer officeCd = this.objectToInteger(map.get("officeCd"));
		String termId = this.objectToString(map.get("termId"));
		Long reservationCd = this.objectToLong(map.get("reservationCd"));

		String kaiinNo = this.objectToString(map.get("kaiinNo"));
		if(GrStr.isBlank(kaiinNo))return HTTP_RESPONSE_KAIIN_NG;
		int cnt = this.kokyakuDao.selectCntByKaiinNo(companyCd, kaiinNo);
		if(cnt == 0)return HTTP_RESPONSE_KAIIN_NG;

		this.contractIssueDao.deleteById(companyCd, officeCd, termId, reservationCd);

		contractIssue.setCompanyCd(companyCd);
		contractIssue.setOfficeCd(officeCd);
		contractIssue.setTermId(termId);
		contractIssue.setReservationCd(reservationCd);

		contractIssue.setReceiveDate(GrDate.getSysTimestamp());

		contractIssue.setReservationDate(this.objectToTimestamp(map.get("reservationDate")));
		contractIssue.setReservationStartTime(this.objectToTimestamp(map.get("reservationStartTime")));
		contractIssue.setKaiinNo(kaiinNo);
		contractIssue.setReceiveKyaName(this.objectToString(map.get("kyaName")));
		contractIssue.setTantouId(this.objectToString(map.get("tantouId")));
		contractIssue.setReceiveTantouName(this.objectToString(map.get("tantouName")));
		contractIssue.setEntranceFeeTotal(this.objectToInteger(map.get("entranceFeeTotal")));
		contractIssue.setMaxLimitDate(this.objectToTimestamp(map.get("maxLimitDate")));

		contractIssue.setContractIssueFlag(false);

		contractIssue.setCiPrintContractNo(null);
		contractIssue.setCiPrintTantouName(null);
		contractIssue.setCiPrintContractDate(null);
		contractIssue.setCiPrintKyaPublicKaiinNo(null);
		contractIssue.setCiPrintKyaName(null);
		contractIssue.setCiPrintKyaNamePrintFlag(true);
		contractIssue.setCiPrintKyaFurigana(null);
		contractIssue.setCiPrintKyaBirthday(null);
		contractIssue.setCiPrintKyaBirthdayWarekiFlag(false);
		contractIssue.setCiPrintKyaPostNo(null);
		contractIssue.setCiPrintKyaAddress(null);
		contractIssue.setCiPrintKyaSyokugyoCd(null);
		contractIssue.setCiPrintKyaKinmuSakiMei(null);
		contractIssue.setCiPrintKyaKinmuSakiPost(null);
		contractIssue.setCiPrintKyaKinmuSakiAdd(null);
		contractIssue.setCiPrintEntranceStartDate(null);
		contractIssue.setCiPrintEntranceEndDate(null);
		contractIssue.setCiPrintServiceStartDate(null);
		contractIssue.setCiPrintServiceEndDate(null);
		contractIssue.setCiPrintPaymentKbn(null);
		contractIssue.setCiPrintPaymentDate(null);
		contractIssue.setCiPrintPaymentDebitDay(null);
		contractIssue.setCiPrintPaymentCount(null);
		contractIssue.setCiPrintPaymentCreditCompanyName(null);
		contractIssue.setCiPrintPaymentAmountFirst(null);
		contractIssue.setCiPrintPaymentAmountLast(null);
		contractIssue.setCiPrintPaymentAmountUsually(null);
		contractIssue.setCiPrintCorporateName(null);
		contractIssue.setCiPrintCorporateRepresentativeName(null);
		contractIssue.setCiPrintCorporatePostNo(null);
		contractIssue.setCiPrintCorporateAddress(null);
		contractIssue.setCiPrintCorporateTel(null);
		contractIssue.setCiPrintCorporateSellerFlag(false);
		contractIssue.setCiPrintCorporateSellerName(null);
		contractIssue.setCiPrintCorporateSellerRepresentativeName(null);
		contractIssue.setCiPrintCorporateSellerPostNo(null);
		contractIssue.setCiPrintCorporateSellerAddress(null);
		contractIssue.setCiPrintCorporateSellerTel(null);

		String userId = this.objectToString(map.get("userId"));
		contractIssue.setRegUser(userId);
		contractIssue.setRegDate(GrDate.getSysTimestamp());
		contractIssue.setUpdUser(userId);
		contractIssue.setTimestamp(GrDate.getSysTimestamp());

		this.contractIssueDao.insert(contractIssue);

		int no = 1;

		@SuppressWarnings("unchecked")
		List<HashMap<String, Object>> courseTicketsMapList = (List<HashMap<String, Object>>)map.get("courseTicketsList");
		for(HashMap<String, Object> courseTicketsMap : courseTicketsMapList){

			ContractIssueCourseTicketsDto courseTickets = new ContractIssueCourseTicketsDto();

			courseTickets.setCompanyCd(companyCd);
			courseTickets.setOfficeCd(officeCd);
			courseTickets.setTermId(termId);
			courseTickets.setReservationCd(reservationCd);
			courseTickets.setContractIssueCourseTicketsNo(no);
			no++;

			courseTickets.setGoodsId(this.objectToString(courseTicketsMap.get("goodsId")));
			courseTickets.setGoodsName(GrStr.cutByteLength(this.objectToString(courseTicketsMap.get("goodsName")), 50));
			courseTickets.setTotalRound(this.objectToInteger(courseTicketsMap.get("totalRound")));
			courseTickets.setTotalWorkingMins(this.objectToTimestamp(courseTicketsMap.get("totalWorkingMins")));
			courseTickets.setSaleProceeds(this.objectToInteger(courseTicketsMap.get("saleProceeds")));

			courseTickets.setRegUser(userId);
			courseTickets.setRegDate(GrDate.getSysTimestamp());
			courseTickets.setUpdUser(userId);
			courseTickets.setTimestamp(GrDate.getSysTimestamp());

			this.contractIssueCourseTicketsDao.insert(courseTickets);

		}

		no = 1;

		@SuppressWarnings("unchecked")
		List<HashMap<String, Object>> goodsSellMapList = (List<HashMap<String, Object>>)map.get("goodsSellList");
		for(HashMap<String, Object> goodsSellMap : goodsSellMapList){

			ContractIssueGoodsSellDto goodsSellDto = new ContractIssueGoodsSellDto();

			goodsSellDto.setCompanyCd(companyCd);
			goodsSellDto.setOfficeCd(officeCd);
			goodsSellDto.setTermId(termId);
			goodsSellDto.setReservationCd(reservationCd);
			goodsSellDto.setContractIssueGoodsSellNo(no);
			no++;

			goodsSellDto.setGoodsId(this.objectToString(goodsSellMap.get("goodsId")));
			goodsSellDto.setGoodsName(GrStr.cutByteLength(this.objectToString(goodsSellMap.get("goodsName")),50));
			goodsSellDto.setAmount(this.objectToInteger(goodsSellMap.get("amount")));
			goodsSellDto.setSaleProceeds(this.objectToInteger(goodsSellMap.get("saleProceeds")));

			goodsSellDto.setGoodsSellKind(null);

			goodsSellDto.setRegUser(userId);
			goodsSellDto.setRegDate(GrDate.getSysTimestamp());
			goodsSellDto.setUpdUser(userId);
			goodsSellDto.setTimestamp(GrDate.getSysTimestamp());

			this.contractIssueGoodsSellDao.insert(goodsSellDto);

		}

		return HTTP_RESPONSE_OK;

	}
}
