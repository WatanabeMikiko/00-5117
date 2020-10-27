/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CardTypeDao;
import jp.co.groony.hm.dto.CardBrandInfoDto;
import jp.co.groony.hm.dto.CardTypeDto;
import jp.co.groony.hm.dto.CreditCardReaderTypeDto;
import jp.co.groony.util.GrDate;

/**
 * 電子マネー・クレジットカード種類メンテナンス　ロジック
 * @author ikemoto
 *
 */
public class Hmma09097Logic extends Hmma090Logic {

	/**
	 * カード種類DAO
	 */
	public CardTypeDao cardTypeDao;

	/**
	 * カード種類リストの取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<CardTypeDto> getCardTypeDtoList(Integer companyCd) {

		return cardTypeDao.selectByCompanyCd(companyCd);
	}

	/**
	 * カード種類の登録
	 */
	public void insCardType(final Hmma09097Page page){

		CardTypeDto cardTypeDto = new CardTypeDto();

		cardTypeDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		cardTypeDto.setCardName(page.cardNameForIns);
		cardTypeDto.setCardKbn(page.cardKbnForIns);
		cardTypeDto.setDispOrder(page.dispOrderForIns);
		cardTypeDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		cardTypeDto.setRegDate(GrDate.getSysTimestamp());
		cardTypeDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		cardTypeDto.setTimestamp(GrDate.getSysTimestamp());
		if( null == page.cardBrandForIns ){
			page.cardBrandForIns = "0";
		}
		if(page.cardBrandForIns.equals(HmConst.HCD_NOT_CARD_BRAND)){
			cardTypeDto.setCardBrand("0");
		}else{
			cardTypeDto.setCardBrand(page.cardBrandForIns);
		}

		cardTypeDao.insert(cardTypeDto);

	}

	/**
	 * カード種類の更新
	 */
	public void updCardType(CardTypeDto cardTypeDto, String userId){

		cardTypeDto.setUpdUser(userId);

		cardTypeDao.update(cardTypeDto);

	}

	/**
	 * カード種類の削除
	 */
	public void delCardType(CardTypeDto cardTypeDto, String userId){
		// カード種類の削除
		cardTypeDao.delete(cardTypeDto);

		// 削除したカード種類にカードブランドが紐付いていない場合は即終了
		if (cardTypeDto.getCardBrand() == null || "".equals(cardTypeDto.getCardBrand())) return;

		// 同じカードブランドに紐付いているクレジットカードを検索
		List<CardTypeDto> cardTypeList = cardTypeDao.selectByBrand(cardTypeDto.getCompanyCd(), cardTypeDto.getCardBrand());

		// 同じカードブランドに紐付いているクレジットカードが存在する場合は即終了
		if (cardTypeList != null && cardTypeList.size() > 0) return;

		// 削除したカード種類に紐付いているカードブランドの決済設定を「使用しない」に更新する（カード種類は全店舗で共通の設定なので、決済設定を変更するのも全店舗分となる）
		List<CardBrandInfoDto> officeList = cardBrandInfoDao.selectByCardBrandOfAllOffice(cardTypeDto.getCompanyCd(), cardTypeDto.getCardBrand());
		if (officeList != null && officeList.size() > 0) {
			Timestamp updDate = GrDate.getSysTimestamp();
			for (CardBrandInfoDto office : officeList) {
				// クレジットカード決済設定を更新
				office.setCardSettlementKbn(HmConst.CARD_SETTLEMENT_KBN_UNUSE);
				office.setUpdUser(userId);
				office.setUpdDate(updDate);
				cardBrandInfoDao.update(office);

				// クレジットカード決済設定の更新によりクレジットカード決済を行うブランドがひとつもなくなった場合、クレジットカードリーダー設定を「なし」に変更する
				List<CardBrandInfoDto> brandList = cardBrandInfoDao.selectAllByOfficeCd(cardTypeDto.getCompanyCd(), office.getOfficeCd());
				boolean isUpdate = true;
				for (CardBrandInfoDto brand : brandList) isUpdate &= HmConst.CARD_SETTLEMENT_KBN_UNUSE.equals(brand.getCardSettlementKbn());
				if (isUpdate) {
					CreditCardReaderTypeDto creditCardReaderType = creditCardReaderTypeDao.selectByOfficeCd(cardTypeDto.getCompanyCd(), office.getOfficeCd());
					creditCardReaderType.setCreditCardReaderTypeCd(HmConst.CREDIT_CARD_READER_TYPE_NONE);
					office.setUpdUser(userId);
					office.setUpdDate(updDate);
					creditCardReaderTypeDao.update(creditCardReaderType);
				}
			}
		}

		return;
	}
}
