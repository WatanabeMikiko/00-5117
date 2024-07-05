package jp.co.groony.hm.web.hmml.hmml030;

import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuLmappDao;
import jp.co.groony.hm.dao.KokyakuLoginDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuLmappDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.hm.web.hmml.HmmlAppLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

public class Hmml03071Logic extends HmmlAppLogic{

	/**
	 * 顧客ログイン情報 Dao
	 */
	public KokyakuLoginDao kokyakuLoginDao;

	/**
	 * 年代ロジック
	 */
	public GenerationLogic generationLogic;

	/**
	 * 売上DAO
	 */
	public SalesDao salesDao;

	/**
	 * 営業所情報格納DAOクラス
	 */
	public OfficeDao officeDao;

	/**
	 * 顧客LiveMembersアプリ追加項目Dao
	 */
	public KokyakuLmappDao kokyakuLmappDao;

	/**
	 * 店舗取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public OfficeDto getOffice(Integer companyCd, Integer officeCd){
		return this.officeDao.selectByCompanyCdOfficeCd2(companyCd, officeCd);
	}

	/**
	 * 顧客ログイン情報（顧客マスタ)
	 * @param 顧客コード
	 * @return 顧客ログイン情報 Dto
	 */
	public KokyakuLoginDto getKokyakuData(Integer kokyakuCd){

		return this.kokyakuLoginDao.selectById(kokyakuCd);
	}

	/***
	 * 汎用マスタから月のリスト取得
	 * @return 年リスト
	 */
	public List<FormListDto> getYearFormList() {

		List<FormListDto> result = new ArrayList<FormListDto>();
		List<FormListDto> items = this.hmCommonLogic.getFormList(null, HmConst.HCD_YEAR_CD);

		int nowYear = GrDate.getNowYear();
		for (FormListDto m : items) {
			if (Integer.valueOf(m.getValue()) > nowYear -1 )
				continue;
			result.add(m);
		}
		return result;
	}

	/***
	 * 汎用マスタから月のリスト取得
	 * @return 月リスト
	 */
	public List<FormListDto> getMonthFormList() {
		return this.hmCommonLogic.getFormList(null, HmConst.HCD_MONTH_CD);
	}

	/***
	 * 汎用マスタから日のリスト取得
	 * @return 日リスト
	 */
	public List<FormListDto> getDayFormList() {
		return this.hmCommonLogic.getFormList(null, HmConst.HCD_DAY_CD);
	}

	/**
	 * 年代リスト取得
	 * @return 年代リスト
	 */
	public List<FormListDto> getKyaNendaiFormList(Integer companyCd) {
		return this.generationLogic.getFormList(companyCd);
	}

	/**
	 * 予約通知リスト取得
	 * @return
	 */
	public List<FormListDto> getReservationMailDaysFormList() {
		return this.hmCommonLogic.getFormList(null, HmConst.HCD_KYA_RESERVATION_MAIL_DAYS);
	}

	/**
	 * 店舗リスト取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getKyaMyTenpoFormList(Integer companyCd) {

		List<FormListDto> FormListList = new ArrayList<FormListDto>();

		if (companyCd == null) return FormListList;

		List<OfficeDto> officeList = this.officeDao.selectByCompanyCd(companyCd) ;

		for (OfficeDto officeDto : officeList) {
			FormListDto formListDto = new FormListDto(officeDto.getOfName(), String.valueOf(officeDto.getOfficeCd()));
			FormListList.add(formListDto);
		}

		return FormListList;
	}

	/**
	 * 顧客テーブル更新
	 * @throws SRuntimeException
	 */
	public void updKokyaku(final Hmml03071Page page) throws SRuntimeException {

		KokyakuLoginDto kokyakuDto = new KokyakuLoginDto();

		kokyakuDto = this.getKokyakuData(page.getKokyakuLoginDto().getKokyakuCd());

		kokyakuDto.setKyaNameSei(page.kyaNameSei);
		kokyakuDto.setKyaNameMei(page.kyaNameMei);
		kokyakuDto.setKyaName(page.kyaNameSei+" "+page.kyaNameMei);
		kokyakuDto.setKyaFurigana(page.kyaFurigana);
		kokyakuDto.setKyaTel1(page.kyaTel1);
		kokyakuDto.setKyaMailAddress(page.kyaMailAddress);
		kokyakuDto.setKyaPostNo1(page.kyaPostNo1);
		kokyakuDto.setKyaAddCd(page.kyaAddCd);
		kokyakuDto.setKyaAddress1(GrStr.cnvZenkaku(page.kyaAddress1));
		kokyakuDto.setKyaAddress2(GrStr.cnvZenkaku(page.kyaAddress2));
		kokyakuDto.setKyaAddress3(GrStr.cnvZenkaku(page.kyaAddress3));
		if(false == GrStr.isBlank(page.kyaPass))
			kokyakuDto.setKyaPass(page.kyaPass);	// パスワードは設定されている場合のみ更新する
		kokyakuDto.setKyaSex(page.kyaSex);
		kokyakuDto.setKyaNendai(page.kyaNendai);
		kokyakuDto.setKyaMTel1(page.kyaMTel1);
		kokyakuDto.setMgFlg(page.mgFlg);
		kokyakuDto.setAfmailFlg(page.afmailFlg);
		kokyakuDto.setNlmailFlg(page.nlmailFlg);
		kokyakuDto.setEnqFlg(page.enqFlg);
		kokyakuDto.setKyaReservationMaildays(page.kyaReservationMailDays);
		kokyakuDto.setKyaMyTenpo(page.kyaMyTenpo);

		// 生年月日
		if (null != page.kyaBirthdayYear && null != page.kyaBirthdayMonth && null != page.kyaBirthdayDay) {
			kokyakuDto.setKyaBirthday(GrDate.changeDate(page.kyaBirthdayYear, page.kyaBirthdayMonth, page.kyaBirthdayDay));
		} else
			kokyakuDto.setKyaBirthday(null);

		// 簡易登録顧客の設定を無効にする
		kokyakuDto.setKyaSimpleRegFlg(false);

		try {
			this.kokyakuLoginDao.update(kokyakuDto);
		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		page.getKokyakuLoginDto().setKyaMailAddress(kokyakuDto.getKyaMailAddress());
		page.getKokyakuLoginDto().setKyaName(kokyakuDto.getKyaName());
		page.getKokyakuLoginDto().setKyaMyTenpo(kokyakuDto.getKyaMyTenpo());

		// 売上情報更新 - 該当顧客の売上最新1件に対し、消費者種別を更新
		boolean changeSexFlg = GrStr.compareString( page.kyaSex, page.kyaSexBefore );
		boolean changeNendaiFlg = GrStr.compareString( page.kyaNendai, page.kyaNendaiBefore );
		if( changeSexFlg == false || changeNendaiFlg == false ) {
			SalesDto salesDto = this.salesDao.selectByCompanyCdSalKaiinNo( kokyakuDto.getCompanyCd(), page.kyaKaiinNo, isDbVerUnder9() );
			if( salesDto != null ) {
				String salConsumerKbn = this.hmCommonLogic.getConsumerKbn( page.kyaNendai, page.kyaSex );
				salesDto.setSalConsumerKbn( salConsumerKbn );
				this.salesDao.update( salesDto );
			}
		}

	}

	/**
	 * Firebase Cloud Messaging トークン削除
	 * @param kokyakuCd
	 */
	public void deleteFcmToken(Integer kokyakuCd){

		//顧客コードからユーザ取得
		KokyakuLoginDto kyaDto = this.kokyakuLoginDao.selectByKokyakuCd(kokyakuCd);

		KokyakuLmappDto kl = this.kokyakuLmappDao.selectById(kokyakuCd);
		if(kl != null){
			kl.setFcmToken(null);
			kl.setUpdUser(kyaDto.getKokyakuCd().toString());
			this.kokyakuLmappDao.update(kl);
		}


	}

}
