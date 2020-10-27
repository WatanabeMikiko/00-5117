package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CardTypeDao;
import jp.co.groony.hm.dto.CardBrandDto;
import jp.co.groony.hm.dto.CardBrandInfoDto;
import jp.co.groony.hm.dto.CardTypeDto;
import jp.co.groony.hm.dto.CreditCardReaderTypeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;

/**
 * クレジットカード決済設定 ロジック
 * @author T.Ohuchi
 */
public class Hmma090D1Logic extends Hmma090Logic {

	/**
	 * カード種類DAO
	 */
	public CardTypeDao cardTypeDao;

	/**
	 * クレジットカード決済情報を取得
	 */
	public List<CardBrandInfoDto> getCardBrandInfo(HansokuUserDto huDto){
		List<CardBrandInfoDto> result = cardBrandInfoDao.selectCardBrand(huDto.getCompanyCd(), huDto.getHaUserId());
		for (CardBrandInfoDto row : result) {
			List<CardTypeDto> cardTypeList = cardTypeDao.selectByBrand(row.getCompanyCd(), row.getCardBrand());
			if (cardTypeList != null && cardTypeList.size() > 0) {
				StringBuilder s = new StringBuilder();
				for (int i = 0 ; i < cardTypeList.size() ; ++i) {
					if (i > 0 && (i % 5) == 0) s.append("<br>" + cardTypeList.get(i).getCardName());
					else s.append("　" + cardTypeList.get(i).getCardName());
				}
				row.setTargetCardName(s.substring(1));
			}
		}

		return result;
	}

	/**
	 * カード種類の更新
	 */
	public void updCardBrand(CardBrandInfoDto cardBrandInfoDto, String userId){

		cardBrandInfoDto.setUpdUser(userId);

		cardBrandInfoDao.update(cardBrandInfoDto);

	}

	/**
	 * クレジットカード決済の登録
	 */
	public void insCardBrand(final Hmma090D1Page page){

		CardBrandInfoDto brandTypeDto = new CardBrandInfoDto();

		brandTypeDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		brandTypeDto.setCrTermId(page.crTermIdForIns);//
		brandTypeDto.setSettlementType(Hmma090D1Page.CARD_USEKBN_01);//クレジット:1
		brandTypeDto.setCardIpCd(0);//

		//選択中の店舗グループコードから店舗コード取得
		Integer officeCd = getOfficeCd(page.getHansokuUserDto().getCompanyCd(), page.tenpoGroup);
		brandTypeDto.setOfficeCd(officeCd);

		//決済利用区分
		if(page.cardBrandKbn){
			// 決済利用区分 利用する：1
			brandTypeDto.setCardSettlementKbn(HmConst.CARD_SETTLEMENT_KBN_USE);
		}else{
			// 決済利用区分 利用しない:0
			brandTypeDto.setCardSettlementKbn(HmConst.CARD_SETTLEMENT_KBN_UNUSE);
		}


		brandTypeDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		brandTypeDto.setRegDate(GrDate.getSysTimestamp());
		brandTypeDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		brandTypeDto.setUpdDate(GrDate.getSysTimestamp());

		for(CardBrandDto cardBrandDto : page.cardBrandDtoItems){
			if( null != cardBrandDto.getCardBrand() && !cardBrandDto.getCardBrand().equals("0") &&
				null != cardBrandDto.getCardKbn() && cardBrandDto.getCardKbn().equals(Hmma090D1Page.CARD_USEKBN_01) &&
				null != cardBrandDto.getCardBrandForIns() && cardBrandDto.getCardBrandForIns().equals("true"))
			{
				brandTypeDto.setCardBrand(cardBrandDto.getCardBrand());
				brandTypeDto.setCardTypeCd(cardBrandDto.getCardTypeCd());
				brandTypeDto.setCardKbn(cardBrandDto.getCardKbn());
				// 重複データ　チェック
				Integer countData = cardBrandInfoDao.selectByBrandCount(brandTypeDto.getCompanyCd(), brandTypeDto.getOfficeCd(), brandTypeDto.getCrTermId(),
						brandTypeDto.getCardBrand(), brandTypeDto.getCardTypeCd(), brandTypeDto.getCardKbn());
				if(0 < countData){
					Object[] args = { "新規カードブランド情報を追加"};
					throw new SRuntimeException( "Wapp1916", args );
				}

				// カード種類がクレジット　＆＆　カード種類のクレジット　ブランドが指定済
				// のときのみクレジットカード決済の設定可能
				cardBrandInfoDao.insert(brandTypeDto);
			}
		}
	}

	/**
	 * 店舗グループ番号から店舗コードを取得する
	 * @param companyCd 会社コード
	 * @param tenpoGroupNo 店舗グループ番号
	 * @return 店舗コード
	 */
	public Integer getOfficeCd(Integer companyCd, Integer tenpoGroupNo) {return this.tenpoGroupMappingDao.getOfficeCdByTenpoGroupNo(companyCd, tenpoGroupNo);}

	/**
	 * クレジットカード　ブランド設定情報取得
	 * @param companyCd
	 * @return
	 */
	public  List<CardTypeDto> getCardBrandList(Integer companyCd) {

		return cardTypeDao.selectByCompanyCd(companyCd);

	}

	/**
	 * クレジットカードリーダー種類を登録する
	 * @param dto
	 */
	public void insertCreditCardReaderType(CreditCardReaderTypeDto dto) {creditCardReaderTypeDao.insert(dto);}

	/**
	 * クレジットカードリーダー種類を更新する
	 * @param dto
	 */
	public void updateCreditCardReaderType(CreditCardReaderTypeDto dto) {creditCardReaderTypeDao.update(dto);}
}
