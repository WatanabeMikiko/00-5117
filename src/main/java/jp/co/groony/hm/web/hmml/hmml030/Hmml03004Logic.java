/**
 *
 */
package jp.co.groony.hm.web.hmml.hmml030;

import java.util.Arrays;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.KokyakuLmappReviewLogDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;
import jp.co.groony.hm.dto.KokyakuLmappReviewLogDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmml.HmmlAppLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;



/**
 *LMアプリ用会員ページ － 予約登録完了画面　ロジック
 *
 * @author ikemoto
 *
 */
public class Hmml03004Logic extends HmmlAppLogic {

	/**
	 * 顧客LiveMembersアプリレビューログDao
	 */
	public KokyakuLmappReviewLogDao kokyakuLmappReviewLogDao;

	/**
	 * 販促アプリの購入会社テーブルDAO
	 */
	public CompanyDao companyDao;

	/**
	 * メール送信処理クラス(DI対象)
	 */
	public transient HmMailSender hmMailSender;

	/**
	 * logger
	 */
	public static Logger clog = Logger.getLogger(Hmml03004Logic.class);

	/**
	 * 顧客LiveMembersアプリ登録情報取得
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @param appPassword
	 * @return
	 */
	public KokyakuLmappRegistrationDto getKokyakuLmappRegistration(Integer companyCd, Integer officeCd, Integer kokyakuCd, String appPassword) {
		return this.kokyakuLmappRegistrationDao.selectById(companyCd, officeCd, kokyakuCd, appPassword);
	}

	/**
	 * 顧客LiveMembersアプリ登録情報更新
	 * @param kokyakuLmappRegistrationDto
	 * @return
	 */
	public int updateKokyakuLmappRegistration(KokyakuLmappRegistrationDto kokyakuLmappRegistrationDto) {
		return this.kokyakuLmappRegistrationDao.update(kokyakuLmappRegistrationDto);
	}

	/**
	 * レビュー記録
	 * @param kokyakuLmappRegistrationDto
	 * @param ratingStar
	 * @param reviewComment
	 */
	public void loggingReview(KokyakuLmappRegistrationDto kokyakuLmappRegistrationDto, Integer ratingStar, String reviewComment) {

		try {

			//入力データチェック等
			if(kokyakuLmappRegistrationDto == null) {
				clog.warn("Hmml03004Logic.loggingReview kokyakuLmappRegistrationDtoがnullで処理不可");
				return;
			}
			if(ratingStar == null) {
				ratingStar = 0;
			}
			if(reviewComment != null) {
				reviewComment = GrStr.headStrings(reviewComment, 500);
			}

			//顧客LiveMembersアプリレビューログ追加
			KokyakuLmappReviewLogDto kokyakuLmappReviewLogDto = new KokyakuLmappReviewLogDto();

			kokyakuLmappReviewLogDto.setCompanyCd(kokyakuLmappRegistrationDto.getCompanyCd());
			kokyakuLmappReviewLogDto.setOfficeCd(kokyakuLmappRegistrationDto.getOfficeCd());
			kokyakuLmappReviewLogDto.setKokyakuCd(kokyakuLmappRegistrationDto.getKokyakuCd());
			kokyakuLmappReviewLogDto.setAppPassword(kokyakuLmappRegistrationDto.getAppPassword());
			kokyakuLmappReviewLogDto.setRatingStar(ratingStar);
			kokyakuLmappReviewLogDto.setReviewComment(reviewComment);
			kokyakuLmappReviewLogDto.setRegUser(Integer.valueOf(kokyakuLmappRegistrationDto.getKokyakuCd()).toString());
			kokyakuLmappReviewLogDto.setRegDate(GrDate.getSysTimestamp());
			kokyakuLmappReviewLogDto.setUpdUser(Integer.valueOf(kokyakuLmappRegistrationDto.getKokyakuCd()).toString());
			kokyakuLmappReviewLogDto.setTimestamp(GrDate.getSysTimestamp());

			this.kokyakuLmappReviewLogDao.insert(kokyakuLmappReviewLogDto);


			//送信アドレス
			String fromAddress = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML03004_MAIL_FROM_ADDRESS);
			//送信者表示名
			String fromName = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML03004_MAIL_FROM_NAME);
			//受信アドレス（送信先）
			List<String> toAddressList = Arrays.asList(this.hmCommonLogic.getStrParam(null, null, HmConst.HMML03004_MAIL_TO_ADDRESS).split(","));
			//件名
			String subject = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML03004_MAIL_SUBJECT);

			//本文
			String body = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML03004_MAIL_BODY);

			//本文の環境
			String kankyou = "開発";
			try {
				String rootUrl = hmProp.rPropStr("hm.webapp.root");
				kankyou = rootUrl.substring(rootUrl.indexOf("//") + 2, rootUrl.indexOf("."));
			} catch( Exception e ) {
				//Exceptionが発生した場合はスルーする。
			}
			body = body.replace("{kankyou}", GrStr.nullChanged(kankyou, ""));

			//本文の会社コード会社名
			body = body.replace("{companyCd}", GrStr.n2b(kokyakuLmappRegistrationDto.getCompanyCd()));
			CompanyDto companyDto = this.companyDao.selectById(kokyakuLmappRegistrationDto.getCompanyCd());
			body = body.replace("{coSyaMei}", GrStr.nullChanged(companyDto.getCoSyaMei(), ""));

			//本文の店舗コード店舗名
			body = body.replace("{officeCd}", GrStr.n2b(kokyakuLmappRegistrationDto.getOfficeCd()));
			OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(kokyakuLmappRegistrationDto.getCompanyCd(), kokyakuLmappRegistrationDto.getOfficeCd());
			body = body.replace("{ofName}", GrStr.nullChanged(officeDto.getOfName(), ""));

			//本文の顧客コード顧客名
			body = body.replace("{kokyakuCd}", GrStr.n2b(kokyakuLmappRegistrationDto.getKokyakuCd()));
			KokyakuDto kokyakuDto = this.kokyakuDao.selectById(kokyakuLmappRegistrationDto.getCompanyCd(), kokyakuLmappRegistrationDto.getKokyakuCd());
			body = body.replace("{kyaName}", GrStr.nullChanged(kokyakuDto.getKyaName(), ""));

			//本文の星とコメント
			body = body.replace("{ratingStar}", GrStr.n2b(ratingStar));
			body = body.replace("{reviewComment}", GrStr.nullChanged(reviewComment, ""));

			//テキストメール
			this.hmMailSender.setSmtpSvrInfo();

			//送信情報設定
			this.hmMailSender.setSendMailInfo(subject, body, toAddressList, fromAddress, fromName, null, null, null);

			//送信
			this.hmMailSender.sendSimpleMail();

		}catch(Exception e) {

			clog.warn("Hmml03004Logic.loggingReview の処理中にException発生 ", e);

		}

	}

}