package jp.co.groony.hm.web.hmms.hmms084;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrStr;

public abstract class ShopGettingLogic extends ResponseCreatorLogic {

	//子クラス用のロガー
	private static Logger clog = Logger.getLogger(ShopGettingLogic.class);

	/**
	 * リクエストパラメータ取得
	 */
	@Override
	protected RequestParameter getRequestParameter(HttpServletRequest request) {
		RequestParameter reqParams = super.getRequestParameter(request);
		// 店舗CD取得
		reqParams.tenpoCd = request.getParameter(PARAM_ITEM_E);
		return reqParams;
	}


	/**
	 * 店舗バナーURL取得
	 * 
	 * @param 店舗DTO
	 * @return 店舗バナーURL
	 */
	protected String getOfficeBannerUrl(OfficeDto officeDto) {
		try {
			if (!GrStr.isBlank(officeDto.getOfficeBanner())) {
				return hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
						HmConst.COMPANY_FOLDER_NAME + "/" +
						officeDto.getCompanyCd() + "/" +
						HmConst.OFFICE_FOLDER_NAME + "/" +
						officeDto.getOfficeCd() + "/" +
						HmConst.OFFICE_BANNER_FOLDER_NAME + "/" +
						officeDto.getOfficeBanner();
			} else {
				return "";
			}
		} catch (IOException e) {
			clog.error("店舗バナーURL取得エラー", e);
			throw new SRuntimeException("Eapp0001");
		}
	}
}
