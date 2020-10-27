package jp.co.groony.hm.web.hmms.hmms084;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.dto.AlbumInfoDto;
import jp.co.groony.hm.dto.DeviceInfoDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;

/**
 * メモリーズ情報更新ロジッククラス
 * @author k.sekihara
 *
 */
public class MemoriesUpdatingLogic extends ResponseCreatorLogic {
	/**
	 * アルバムタイトル(文字列長)
	 */
	private static final int ALBUM_INFO_TITLE_LENGTH = 50;
	/**
	 * メモリーズID(0)
	 */
	private static final String MEM_ID_ZERO = "0";
	/**
	 * 背景画像ID(0)
	 */
	private static final String COVER_ID_ZERO = "0";

	/**
	 * メモリーズ情報更新レスポンス取得
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@Override
	protected String getResponse(HttpServletRequest request) throws Exception {
		//パラメーター取得
		String token = request.getParameter(PARAM_ITEM_T);
		String updType = request.getParameter(PARAM_ITEM_P);
		String albumName = request.getParameter(PARAM_ITEM_V);
		String memId = request.getParameter(PARAM_ITEM_E);
		String coverId = request.getParameter(PARAM_ITEM_C);

		//会社コード取得
		String companyCd = paramMastDao.selectById(COMPANY_CODE_RINX).getParamValue();

		//必須パラメーターが設定されていない場合、
		if (isEmpty(companyCd) || isEmpty(token)) {
			//必須パラメーターが設定されていない場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す			
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
		}
		if (isEmpty(memId)) {
			memId = MEM_ID_ZERO;
		}
		if (isEmpty(coverId)) {
			coverId = COVER_ID_ZERO;
		}
		if (updType.equals(UPD_TYPE_UPDATE) || updType.equals(UPD_TYPE_DELETE)) {
			if (memId.equals(MEM_ID_ZERO)) {
				//更新、削除であるのに投稿IDが設定されていない場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す			
				return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
			}
		}

		if (!isEmpty(albumName) && albumName.length() > ALBUM_INFO_TITLE_LENGTH) {
			//入力フィールドの値がDBの制限値を超えていた場合はresult_cd=2、message="リクエストパラメーター不正" 結果=空のレスポンスを返す			
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_RIQPARA, RESULT_BLANK);
		}

		Integer companyCdInt = Integer.parseInt(companyCd);

		//トークンからデバイス情報を取得
		DeviceInfoDto deviceInfoDto = this.deviceInfoDao.selectByCompanyCdToken(companyCdInt, token);
		if (deviceInfoDto == null) {
			//デバイス情報を取得できなかった場合result_cd=2、message="該当するメンバーがいません" 結果=空のレスポンスを返す			
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MEMBER, RESULT_BLANK);
		}

		//デバイス情報からユーザーID(識別子(文字))を取得
		String userId = deviceInfoDto.getIdString();

		HansokuUserDto hansokuhansokuUserDto = hansokuUserDao.selectById(companyCdInt, userId);

		if (!hansokuhansokuUserDto.isExecutiveFlg()) {
			//ユーザが一般の場合result_cd=2、message="該当するメンバーに権限はありません。" 結果=空のレスポンスを返す			
			return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MEMBER_AUTHORITY, RESULT_BLANK);
		}

		if (updType.equals(UPD_TYPE_UPDATE) || updType.equals(UPD_TYPE_DELETE)) {
			Integer cnt = albumInfoDao.selectCntByid(companyCdInt, Integer.parseInt(memId));
			if (cnt == 0) {
				//更新、削除であるのに該当メモリーズIDが設定されていない場合はresult_cd=2、message="該当するメモリーズIDがありません。" 結果=空のレスポンスを返す			
				return createResponse(RESULT_CODE_AUTH_ERR, MESSAGE_NG_MEM_ID, RESULT_BLANK);
			}
		}

		AlbumInfoDto albumInfoDto = new AlbumInfoDto();
		if (updType.equals(UPD_TYPE_INSERT)) {
			//追加時
			albumInfoDto.setCompanyCd(companyCdInt);
			albumInfoDto.setAlbumId(albumInfoDao.getNextvalAlbumIdSeq());
			albumInfoDto.setAlbumTitle(albumName);
			if (!COVER_ID_ZERO.equals(coverId)) {
				albumInfoDto.setCoverId(Integer.parseInt(coverId));
			}
			albumInfoDto.setRegUser(userId);
			albumInfoDto.setRegDate(GrDate.getSysTimestamp());
			albumInfoDto.setUpdUser(userId);
			albumInfoDto.setTimestamp(GrDate.getSysTimestamp());
			albumInfoDao.insert(albumInfoDto);

		} else if (updType.equals(UPD_TYPE_UPDATE)) {
			//更新時
			if (!isEmpty(albumName)) {
				albumInfoDao.updateAlbumTitle(companyCdInt, albumName, userId, Integer.parseInt(memId));
			}
			if (!COVER_ID_ZERO.equals(coverId)) {
				albumInfoDao.updateCoverId(companyCdInt, Integer.parseInt(coverId), userId, Integer.parseInt(memId));
			}
		} else if (updType.equals(UPD_TYPE_DELETE)) {
			//削除時
			albumInfoDao.deleteAlbumInfo(companyCdInt, Integer.parseInt(memId));

		}
		//正常終了レスポンスを返す
		return createResponse(RESULT_CODE_OK, MESSAGE_OK, RESULT_BLANK);

	}

}
