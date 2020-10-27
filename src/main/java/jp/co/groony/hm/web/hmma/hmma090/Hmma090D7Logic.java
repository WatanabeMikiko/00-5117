package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.CardBrandInfoDto;
import jp.co.groony.hm.dto.CreditCardReaderTypeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;


/**
 * クレジットカードリーダー設定 ロジック
 * @author T.Kitagawa
 */
public class Hmma090D7Logic extends Hmma090Logic {
	/** 販促ユーザーDAO */
	public HansokuUserDao hansokuUserDao;


	/**
	 * 汎用マスタに登録されているクレジットカードリーダーを取得する
	 * @return クレジットカードリーダーのリスト
	 */
	public Map<String, Integer> selectCreditCardReader() {
		Map<String, Integer> result = new LinkedHashMap<String, Integer>();

		List<HanyouMastDto> list = super.hanyouMastDao.selectByHanyouCd(HmConst.HCD_CREDIT_CARD_READER_TYPE);
		for (HanyouMastDto row : list) result.put(row.getItemName(), Integer.parseInt(row.getItemCd()));

		return result;
	}

	/**
	 * クレジットカードリーダー種類を取得する
	 * @param companyCd 会社コード
	 * @param haUserId ログインユーザーＩＤ
	 * @return クレジットカードリーダー種類のリスト
	 */
	public List<CreditCardReaderTypeDto> select(Integer companyCd, String haUserId) {
		return creditCardReaderTypeDao.selectByStaff(companyCd, haUserId);
	}

	/**
	 * クレジットカードリーダー種類を更新する
	 * @param list クレジットカードリーダー種類のリスト
	 * @param haUserId 更新者ＩＤ
	 */
	public void update(CreditCardReaderTypeDto dto, String haUserId) {
		final Timestamp updDate = GrDate.getSysTimestamp();

		dto.setUpdUser(haUserId);
		dto.setUpdDate(updDate);

		if (dto.getRegUser() == null) {
			dto.setRegUser(haUserId);
			dto.setRegDate(updDate);
			creditCardReaderTypeDao.insert(dto);
		} else {
			creditCardReaderTypeDao.update(dto);
		}

		return;
	}

	/**
	 * ログインユーザーの所属店舗グループの種類を取得する
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザーID
	 * @return 所属店舗グループの種類
	 */
	public String getTenpoGroupKbn(Integer companyCd, String haUserId) {
		HansokuUserDto user = hansokuUserDao.selectById(companyCd, haUserId);
		if (user == null) return null;

		Integer tenpoGroupNo = user.getTenpoGroupNo();
		TenpoGroupDto tenpoGroup = tenpoGroupDao.selectByCompanyCdTenpoGroupNo(companyCd, tenpoGroupNo);
		if (tenpoGroup == null) return null;

		return tenpoGroup.getTenpoGroupKbn();
	}

	/**
	 * カード決済情報を更新する
	 * @param dto カード決済情報
	 */
	public void updateCardBrandInfo(CardBrandInfoDto dto) {cardBrandInfoDao.update(dto);}
}
