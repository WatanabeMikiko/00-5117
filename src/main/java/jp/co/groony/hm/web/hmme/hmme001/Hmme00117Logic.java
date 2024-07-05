package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuKanriGroupDao;
import jp.co.groony.hm.dao.KokyakuKanriGroupLinkDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupLinkDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.PublicKaiinNoLogic;
import jp.co.groony.hm.logic.PublicKaiinNoLogic.PublicKaiinNoLogicException;
import jp.co.groony.hm.web.hmme.HmmeLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 *  ECサイト － ユーザ登録顧客情報画面 ロジック
 *
 * @author ikemoto
 *
 */
public class Hmme00117Logic extends HmmeLogic {

	/**
	 * 顧客マスタDao
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 顧客管理グループDao
	 */
	public KokyakuKanriGroupDao kokyakuKanriGroupDao;

	/**
	 * 顧客管理グループリンクDao
	 */
	public KokyakuKanriGroupLinkDao kokyakuKanriGroupLinkDao;

	/**
	 * 公開会員番号ロジック
	 */
	public transient PublicKaiinNoLogic publicKaiinNoLogic;

	/**
	 * ユーザ登録と完了のお知らせメール送信
	 *
	 * @param page
	 * @throws PublicKaiinNoLogicException
	 */
	public void registKokyakuData(Hmme00117Page page) throws IOException, PublicKaiinNoLogicException {

		// 会員番号を作成
		String kaiinNo = page.eOfficeCd + "-0-" +  this.kokyakuDao.getNextvalKyaKaiinNoSeq();

		//顧客テーブルに追加
		KokyakuDto kokyakuDto = new KokyakuDto();
		kokyakuDto.setCompanyCd(page.eCompanyCd);				// 会社コード
		kokyakuDto.setKyaKaiinNo(kaiinNo);								// 会員番号
		kokyakuDto.setKyaNameSei(page.kyaNameSei);
		kokyakuDto.setKyaNameMei(page.kyaNameMei);
		kokyakuDto.setKyaName(page.kyaNameSei + " " + page.kyaNameMei);	// 顧客名
		kokyakuDto.setKyaKbn(HmConst.KYA_KBN_KOJIN);					// 顧客区分
		kokyakuDto.setKyaFurigana(page.kyaFurigana);					// フリガナ
		kokyakuDto.setKyaMailAddress(page.kyaMailAddress);	// メールアドレス
		kokyakuDto.setMakKbn(page.makKbn);						// メールアドレス区分(PC)
		kokyakuDto.setMgFlg(true);										// メルマガ購読フラグ
		kokyakuDto.setAfmailFlg(true);									// アフターフォローメール購読フラグ
		kokyakuDto.setNlmailFlg(true);									// ニュースレター購読フラグ
		kokyakuDto.setEnqFlg(true);										// アンケート対象フラグ
		kokyakuDto.setKyaPoint(0);										// ポイント
		kokyakuDto.setKyaPass(page.kyaPass);							// パスワード
		kokyakuDto.setKyaKaiinFirstLoginFlg(true);						// 会員ページ初回ログインフラグ
		kokyakuDto.setRegUser(HmConst.WEB_SYSTEM_USERID);				// 登録ユーザ
		kokyakuDto.setRegDate(GrDate.getSysTimestamp());				// 登録日付
		kokyakuDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);				// 更新ユーザ
		kokyakuDto.setTimestamp(GrDate.getSysTimestamp());				// 更新日付
		kokyakuDto.setKyaPublicKaiinNo(this.publicKaiinNoLogic.getNewPublicKaiinNo(page.eCompanyCd, page.eOfficeCd, HmConst.WEB_SYSTEM_USERID));

		this.kokyakuDao.insert(kokyakuDto);

		// 追加したデータを検索し、顧客コード(kokyaku_cd) 取得
		kokyakuDto = null;
		kokyakuDto = this.kokyakuDao.selectByCoKyaNo(page.eCompanyCd, kaiinNo);

		//会員登録時にデフォルトで所属する顧客管理グループの登録
		KokyakuKanriGroupDto kokyakuKanriGroupDto = kokyakuKanriGroupDao.selectEcNewKokyakuAttacheGroup(page.eCompanyCd);
		if (kokyakuKanriGroupDto != null) {

			KokyakuKanriGroupLinkDto kkglDto = new KokyakuKanriGroupLinkDto();
			//顧客グループコード
			kkglDto.setKokyakuGroupCode( kokyakuKanriGroupDto.getKokyakuGroupCode() );
			//顧客コード
			kkglDto.setKokyakuCd( kokyakuDto.getKokyakuCd() );
			//登録ユーザ
			kkglDto.setRegUser( HmConst.WEB_SYSTEM_USERID );
			//登録日付
			kkglDto.setRegDate( GrDate.getSysTimestamp() );
			//更新ユーザ
			kkglDto.setUpdUser( HmConst.WEB_SYSTEM_USERID );
			//更新日付
			kkglDto.setTimestamp( GrDate.getSysTimestamp() );

			//顧客管理グループリンク登録
			this.kokyakuKanriGroupLinkDao.insert(kkglDto);
			kkglDto = null;

		}

        //メール送信失敗時、DB更新はロールバックしない
        try {
        	sendMailToUser(page);
        } catch (Exception e) {
		}

	}


	/**
	 * 完了のお知らせメール送信
	 *
	 * @param page
	 * @throws IOException
	 *
	 */
	private void sendMailToUser(Hmme00117Page page) throws IOException {

		OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(page.eCompanyCd, page.eOfficeCd);

		String ecSiteUrl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) + "eclogin/" + page.eCompanyCd + "/" + page.eOfficeCd + "/";

		// 会員登録メール送信
		String toMailAdd = page.kyaMailAddress;
		String fromMailAdddd = this.hmCommonLogic.getStrParam(null, null, "webmaster.address");	// 送信者アドレス
		String fromName = "";				// 送信者表示名

		if (officeDto != null) {
			fromName = GrStr.nullChanged(officeDto.getOfName(), "");
		}

		// 件名
		String subject = this.hmCommonLogic.getStrParam(null, null, "hmme00117.mail.subject");

		// 本文
		String body = this.hmCommonLogic.getStrParam(null, null, "hmme00117.mail.body");

		if (officeDto != null) {
			body = body.replace(HmConst.EC_MAIL_BODY_LABEL_CONTACT, GrStr.nullChanged(officeDto.getOfMail(), ""));
			body = body.replace(HmConst.EC_MAIL_BODY_LABEL_OFFICE_NAME, GrStr.nullChanged(officeDto.getOfName(), ""));
		}

		body = body.replace( HmConst.EC_MAIL_BODY_LABEL_NAME, page.kyaNameSei + " " + page.kyaNameMei);

		body = body.replace("{ecloginUrl}", GrStr.nullChanged(ecSiteUrl, ""));
		// メール送信
		this.hmMailSender.setSmtpSvrInfo();
		List<String> toMailAddList = new ArrayList<String>();
		toMailAddList.add(toMailAdd);
		this.hmMailSender.setSendMailInfo(subject, body, toMailAddList, fromMailAdddd, fromName, null, null, null);
		this.sendMail();

	}

}
