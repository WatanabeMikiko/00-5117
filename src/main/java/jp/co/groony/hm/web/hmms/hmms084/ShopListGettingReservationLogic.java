package jp.co.groony.hm.web.hmms.hmms084;

import java.util.List;

import jp.co.groony.hm.dto.OfficeDto;

/**
 * 店舗一覧取得ロジッククラス(ネット予約用)
 * @author k.nishikawa
 *
 */
public class ShopListGettingReservationLogic extends ShopListGettingLogic {

	/**
	 * @inheritDoc
	 */
	@Override
	protected List<OfficeDto> getShopList(RequestParameter reqParams) {
		// 店舗情報一覧取得
		List<OfficeDto> officeDtoList = officeDao.selectOfficeInAreaForReservation(reqParams.getCompnayCdInt(), reqParams.getTenpoCdInt(), reqParams.getLimitInt(), reqParams.getOffsetInt(), reqParams.memberId);
		return officeDtoList;
	}

	/**
	 * @inheritDoc
	 */
	@Override
	protected String createIsNotMemberResponse() throws Exception {
		// デバイス情報を取得できなかった場合result_cd=2、message="該当する会員がいません" 結果=空のレスポンスを返す
		return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MEMBER_RESERVATION, RESULT_BLANK);
	}

}
