/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma031;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.CashbookDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CashbookDto;
import jp.co.groony.hm.dto.CashbookSettingDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrDate;

/**
 * 出納簿設定　ロジック
 * 
 * @author S.Kubota
 * 
 */
public class Hmma03102Logic extends Hmma031Logic {

	/**
	 * 出納簿DAO
	 */
	public transient CashbookDao cashbookDao;

	/**
	 * 店舗TBL DAO
	 */
	public OfficeDao officeDao;

	/*----------------------------------------------*/
	/* メソッド                                     */
	/*----------------------------------------------*/

	/**
	 * 出納簿設定-管理方法更新
	 * 
	 * @param managementType 管理方法
	 * @param hansokuUserDto 販促ユーザDTO
	 */
	public void updateManagementType(Integer managementType, HansokuUserDto hansokuUserDto) {

		// DBより出納簿設定を取得
		CashbookSettingDto cashbookSettingDto
				= this.cashbookSettingDao.selectById(hansokuUserDto.getCompanyCd());

		// 取得できなかった場合、初回設定と判定してINSERT処理を行う。
		if (cashbookSettingDto == null) {

			// DTOの準備
			cashbookSettingDto = new CashbookSettingDto();

			// 会社コード
			cashbookSettingDto.setCompanyCd(hansokuUserDto.getCompanyCd());
			// 管理方法
			cashbookSettingDto.setManagementType(managementType);
			// 管理方法変更日
			cashbookSettingDto.setMtUpdDate(GrDate.getSysDate());
			// 登録ユーザ
			cashbookSettingDto.setRegUser(hansokuUserDto.getHaUserId());
			// 登録日時
			cashbookSettingDto.setRegDate(GrDate.getSysTimestamp());
			// 更新ユーザ
			cashbookSettingDto.setUpdUser(hansokuUserDto.getHaUserId());
			// 更新日時
			cashbookSettingDto.setUpdDate(GrDate.getSysTimestamp());

			// 登録実行
			this.cashbookSettingDao.insert(cashbookSettingDto);

		// 取得できた場合は更新処理を行う。
		} else {

			// 管理方法
			cashbookSettingDto.setManagementType(managementType);
			// 管理方法変更日
			cashbookSettingDto.setMtUpdDate(GrDate.getSysDate());
			// 更新ユーザ
			cashbookSettingDto.setUpdUser(hansokuUserDto.getHaUserId());
			// 更新日時
			cashbookSettingDto.setUpdDate(GrDate.getSysTimestamp());

			// 更新実行
			this.cashbookSettingDao.update(cashbookSettingDto);
		}
	}
	
	/**
	 * ドロア残高登録が行えるかどうか
	 * 現在の出納簿設定が有効、かつ、ドロア在高管理の場合trueを返す
	 * 現在の出納簿設定が無効、かつ、別在高管理の場合もtrueを返す(今日はまだドロア在高管理なので)
	 * @param companyCd
	 * @return
	 */
	public boolean isAvailableBalanceInput(Integer companyCd) {
		if ((isAvailableManagementType(companyCd)) && (getManagementType(companyCd) == 1)) return true;
		if (!(isAvailableManagementType(companyCd)) && (getManagementType(companyCd) == 2)) return true;
		return false;
	}

	/**
	 * 会社に紐付く店舗をすべて取得
	 * 
	 * @param companyCd 会社コード
	 * @return
	 */
	public List<FormListDto> getSchOfficeList(final Hmma03102Page page) {

		List<OfficeDto> OfficeDtoList = this.officeDao.selectByTenpoGroupNo(
				page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getTenpoGroupNo());

		if (OfficeDtoList == null) {
			return null;
		}
		List<FormListDto> list = new ArrayList<FormListDto>();
		for (OfficeDto officeDto : OfficeDtoList) {
			list.add(new FormListDto(
					officeDto.getOfName(), officeDto.getOfficeCd().toString()));
		}

		return list;
	}

	public int insertBalance(
			HansokuUserDto hansokuUserDto, Integer schOfficeCd, Date createDate, Integer drawerBalance) {
		//マイナス金額で会計される場合は出金として登録する。マイナスも除去する。
		String strAmountKbn = (drawerBalance >= 0) ? AMOUNT_KBN_IN : AMOUNT_KBN_OUT;
		int iAmount = Math.abs(drawerBalance);
		Timestamp currentTimestamp = GrDate.getSysTimestamp();
		String userId = hansokuUserDto.getHaUserId();

		CashbookDto cashbookDto = new CashbookDto();
		cashbookDto.setCompanyCd(hansokuUserDto.getCompanyCd());
		cashbookDto.setOfficeCd(schOfficeCd);
		cashbookDto.setPtTermId("0");
		cashbookDto.setCreateDate(createDate);
		cashbookDto.setJournalName(JOURNAL_TYPE_TRANSFER);
		cashbookDto.setRemarksName(REMARKS_TYPE_DRAWER_BALANCE);
		cashbookDto.setAmountKbn(strAmountKbn);
		cashbookDto.setAmount(iAmount);
		cashbookDto.setDeleteFlag(FLAG_OFF);
		cashbookDto.setNote(NOTE_AUTOMATIC);
		cashbookDto.setEditableFlag(FLAG_OFF);
		cashbookDto.setRegUser(userId);
		cashbookDto.setRegDate(currentTimestamp);
		cashbookDto.setUpdUser(userId);
		cashbookDto.setUpdDate(currentTimestamp);
		
		return cashbookDao.insert(cashbookDto);
	}
}
