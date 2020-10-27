package jp.co.groony.hm.web.hmms.hmms084;

import java.util.List;

import jp.co.groony.hm.dto.OfficeDto;

/**
 * 店舗一覧取得ロジッククラス(SNS用)
 * @author k.nishikawa
 *
 */
public class ShopListGettingSNSLogic extends ShopListGettingLogic {

	/**
	 * @inheritDoc
	 */
	@Override
	protected List<OfficeDto> getShopList(RequestParameter reqParams) {
		// 店舗情報一覧取得
		List<OfficeDto> officeDtoList = officeDao.selectOfficeInAreaForSns(reqParams.getCompnayCdInt(), reqParams.getTenpoCdInt(), reqParams.getLimitInt(), reqParams.getOffsetInt());
		return officeDtoList;
	}

	/**
	 * @inheritDoc
	 */
	@Override
	protected String createIsNotMemberResponse() throws Exception {
		// デバイス情報を取得できなかった場合result_cd=2、message="該当するメンバーがいません" 結果=空のレスポンスを返す
		return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MEMBER, RESULT_BLANK);
	}

}
