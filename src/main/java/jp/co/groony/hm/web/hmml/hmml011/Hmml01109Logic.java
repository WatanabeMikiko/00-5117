package jp.co.groony.hm.web.hmml.hmml011;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.CHanyouMastDao;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.InterviewSheetQuestionDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.util.GrStr;



/**
 * セルフ属性登録 顧客情報編集登録内容確認 ロジック
 * @author shirokawa
 */
public class Hmml01109Logic extends Hmml011Logic {

	/**
	 * 会社DAO
	 */
	public CompanyDao companyDao;

	/**
	 * オフィスDAO
	 */
	public OfficeDao officeDao;

	/**
	 * 顧客DAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 汎用マスタ（会社単位）DAO
	 */
	public CHanyouMastDao cHanyouMastDao;

	/**
	 * 問診票設問DAO
	 */
	public InterviewSheetQuestionDao interviewSheetQuestionDao;

	/**
	 * メール送信クラス
	 */
	public HmMailSender hmMailSender;

	/**
	 * メールアドレスが存在するか？
	 * @param companyCd
	 * @param kyaMailAddress
	 * @return
	 */
	public boolean isExistsKyaMailAddress(Integer companyCd, String kyaMailAddress, Integer notKokyakuCd){
		return this.kokyakuDao.isExistsKyaMailAddress(companyCd, kyaMailAddress, notKokyakuCd);
	}

	/**
	 * Does questions exists
	 *
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public boolean isExistsQuestions(Integer companyCd, Integer kokyakuCd) {
		return this.interviewSheetQuestionDao.selectByCount(companyCd, kokyakuCd) > 0;
	}

	/**
	 * 顧客アップデート
	 * @param kokyakuDto
	 * @return
	 */
	public int updateKokyaku(KokyakuDto kokyakuDto){

		//顧客名設定
		String kyaName = kokyakuDto.getKyaNameSei();
		if(kokyakuDto.getKyaNameMei() != null){
			kyaName += " " + kokyakuDto.getKyaNameMei();
		}
		kokyakuDto.setKyaName(kyaName);

		//簡易登録顧客を無条件で解除
		kokyakuDto.setKyaSimpleRegFlg(false);

		KokyakuDto motoKokyaku = this.kokyakuDao.selectById(kokyakuDto.getCompanyCd(), kokyakuDto.getKokyakuCd());
		if(GrStr.isBlank(kokyakuDto.getKyaMailAddress())){
			//メールアドレス未入力の場合、メルマガ購読フラグとアンケート対象フラグはfalse
			kokyakuDto.setMgFlg(false);
			kokyakuDto.setAfmailFlg(false);
			kokyakuDto.setNlmailFlg(false);
			kokyakuDto.setEnqFlg(false);
		}else if(GrStr.isBlank(motoKokyaku.getKyaMailAddress())){
			//元々メールアドレス未入力でメールアドレス入力の場合、メルマガ購読フラグとアンケート対象フラグはtrue
			kokyakuDto.setMgFlg(true);
			kokyakuDto.setAfmailFlg(true);
			kokyakuDto.setNlmailFlg(true);
			kokyakuDto.setEnqFlg(true);
		}

		kokyakuDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
		return this.kokyakuDao.update(kokyakuDto);

	}

	/**
	 * 顧客アップデートとLiveMembers会員登録
	 * @param kokyakuDto
	 * @param officeCd
	 * @throws IOException
	 */
	public void registKokyaku(KokyakuDto kokyakuDto, Integer officeCd) throws IOException{

		//顧客名設定
		String kyaName = kokyakuDto.getKyaNameSei();
		if(kokyakuDto.getKyaNameMei() != null){
			kyaName += " " + kokyakuDto.getKyaNameMei();
		}
		kokyakuDto.setKyaName(kyaName);

		//簡易登録顧客を無条件で解除
		kokyakuDto.setKyaSimpleRegFlg(false);

		KokyakuDto motoKokyaku = this.kokyakuDao.selectById(kokyakuDto.getCompanyCd(), kokyakuDto.getKokyakuCd());
		if(GrStr.isBlank(kokyakuDto.getKyaMailAddress())){
			//メールアドレス未入力の場合、メルマガ購読フラグとアンケート対象フラグはfalse
			kokyakuDto.setMgFlg(false);
			kokyakuDto.setAfmailFlg(false);
			kokyakuDto.setNlmailFlg(false);
			kokyakuDto.setEnqFlg(false);
		}else if(GrStr.isBlank(motoKokyaku.getKyaMailAddress())){
			//元々メールアドレス未入力でメールアドレス入力の場合、メルマガ購読フラグとアンケート対象フラグはtrue
			kokyakuDto.setMgFlg(true);
			kokyakuDto.setAfmailFlg(true);
			kokyakuDto.setNlmailFlg(true);
			kokyakuDto.setEnqFlg(true);
		}

		//マイ店舗を登録店舗にする
		kokyakuDto.setKyaMyTenpo(officeCd);

		kokyakuDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
		this.kokyakuDao.update(kokyakuDto);

		CompanyDto companyDto = this.companyDao.selectById(kokyakuDto.getCompanyCd());
		OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(kokyakuDto.getCompanyCd(), officeCd);

		ReservationTextManagementDto reservationTextManagementDto = this.reservationTextManagementDao.selectById(kokyakuDto.getCompanyCd(), officeCd);

		//メールに表示する店舗名 1:店舗名のみ、2:会社名 店舗名、3:会社名のみ
		int mailTenpoNameKbn = 1;
		if (reservationTextManagementDto != null && reservationTextManagementDto.getMailTenpoNameKbn() != null) {
			mailTenpoNameKbn = reservationTextManagementDto.getMailTenpoNameKbn();
		}

		//店舗名
		String shopName = "";
		String coKaiinSyaMei = "";
		String ofName = "";
		if (companyDto != null) {
			coKaiinSyaMei = GrStr.nullChanged(this.getKaiinSyaMei(companyDto), "");
		}
		if (officeDto != null) {
			ofName = GrStr.nullChanged(officeDto.getOfName(), "");
		}

		shopName = ofName;
		switch (mailTenpoNameKbn) {
		//店舗名のみ
		case 1:
			break;
		//会社名 店舗名
		case 2:
			shopName = coKaiinSyaMei + " " + ofName;
			break;
		//会社名のみ
		case 3:
			shopName = coKaiinSyaMei;
			break;
		}


		String kloginUrl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) + "klogin/" + companyDto.getCompanyCd().toString() + "/" + kokyakuDto.getKokyakuCd().toString() + "/";

		// 会員登録メール送信
		String toMailAdd = kokyakuDto.getKyaMailAddress();
		String fromMailAdddd = this.hmCommonLogic.getStrParam(null, null, "webmaster.address");	// 送信者アドレス
		String fromName = shopName;				// 送信者表示名

		// 件名
		String subject = this.hmCommonLogic.getStrParam(null, null, "hmml00101.mail.subject");

		// 本文
		String body = this.hmCommonLogic.getStrParam(null, null, "hmml00101.mail.body");

		/*
		if (companyDto != null) {
			subject = subject.replace("{coKaiinSyaMei}", GrStr.nullChanged(companyDto.getCoKaiinSyaMei(), ""));
			body = body.replace("{coKaiinSyaMei}", GrStr.nullChanged(companyDto.getCoKaiinSyaMei(), ""));
		}
		*/
		subject = subject.replace("{shopName}", shopName);
		body = body.replace("{shopName}", shopName);

		if (officeDto != null) {
			//subject = subject.replace("{ofName}", GrStr.nullChanged(officeDto.getOfName(), ""));
			//body = body.replace("{ofName}", GrStr.nullChanged(officeDto.getOfName(), ""));
			body = body.replace("{ofTel1}", GrStr.nullChanged(officeDto.getOfTel1(), ""));
			body = body.replace("{ofAddName}", GrStr.nullChanged(hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()), ""));
			body = body.replace("{ofAddress1}", GrStr.nullChanged(officeDto.getOfAddress1(), ""));
			body = body.replace("{ofAddress2}", GrStr.nullChanged(officeDto.getOfAddress2(), ""));
			body = body.replace("{ofAddress3}", GrStr.nullChanged(officeDto.getOfAddress3(), ""));
		}
		body = body.replace("{kyaName}", GrStr.nullChanged(kokyakuDto.getKyaName(), ""));
		body = body.replace("{kloginUrl}", GrStr.nullChanged(kloginUrl, ""));
		// メール送信
		this.hmMailSender.setSmtpSvrInfo();
		List<String> toMailAddList = new ArrayList<String>();
		toMailAddList.add(toMailAdd);
		this.hmMailSender.setSendMailInfo(subject, body, toMailAddList, fromMailAdddd, fromName, null, null, null);
		this.hmMailSender.sendSimpleMail();

	}

	/**
	 * 会社コードから会員向け会社名
	 *
	 * @param companyCd
	 * @return 会員向け会社名（未設定の場合は会社名）
	 */
	public String getKaiinSyaMei(CompanyDto companyDto) {

		return (companyDto == null || GrStr.isBlank(companyDto.getCoKaiinSyaMei()) ) ? companyDto.getCoSyaMei() : companyDto.getCoKaiinSyaMei();
	}

	//来店動機コードから来店動機名を取得する
	public String getRaitenDoukiDisp(Integer companyCd, String doukiCd) {
		String str = "";
		if (doukiCd == null) return str;

		CHanyouMastDto dto = this.cHanyouMastDao.selectById(companyCd, HmConst.HCD_RAITEN_CD, doukiCd);
		if (dto != null) {
			str = dto.getItemName();
		}
		return str;
	}

}
