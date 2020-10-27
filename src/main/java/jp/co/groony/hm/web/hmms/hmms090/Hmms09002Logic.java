/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms090;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SystemDao;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.RezeptLinkReturnDto;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.util.GrAes;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

import org.apache.log4j.Logger;



/**
 * レセコン連携
 * 顧客情報更新
 *
 * @author s.takahashi
 *
 */
public class Hmms09002Logic extends Hmms090Logic {

/*----------------------------------------------*/
/* 変数											*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms09002Logic.class);

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

	/**
	 * 会社 Dao
	 */
	public CompanyDao companyDao;

	/**
	 * オフィス Dao
	 */
	public OfficeDao officeDao;

	/**
	 * 顧客 DAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * パラメータマスタ（会社単位）共通DAO
	 */
	public CParamMastDao cParamMastDao;

	/**
	 * 顧客共通ロジックO
	 */
	public KokyakuLogic kokyakuLogic;

	/**
	 * システムDAO
	 */
	public SystemDao systemDao;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * レセコン連携情報を生成
	 */
	public String[] createRezeptLinkData( final Integer companyCd, final Integer officeCd, final Integer kokyakuCd,
			String paramSei, String paramMei, String paramSex, String paramBirthday,
			final String retParamErr ) {

		String[] paramArray = new String[3];
		RezeptLinkReturnDto rezeptLinkReturn = new RezeptLinkReturnDto(HmConst.RZPT_RET_CD_NORMAL_END, 0, null);

		String retCd = retParamErr; //入力パラメタエラーがあればセット

		//会社コード存在チェック
		if (retCd == null) {
			try {
				CompanyDto company = this.companyDao.selectById(companyCd);
				if (company == null) {
					retCd = HmConst.RZPT_RET_CD_ERR_NOT_EXIST_PARAM_COMPANY_CD; //存在しない会社コード
				}
			} catch (Exception e) {
				logger.error(e);
				retCd = HmConst.RZPT_RET_CD_ERR_UNEXPECTED_ERROR; //予期しないエラー
			}
		}

		//オフィスコード存在チェック
		if (retCd == null) {
			try {
				OfficeDto office = this.officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);
				if (office == null) {
					retCd = HmConst.RZPT_RET_CD_ERR_NOT_EXIST_PARAM_OFFICE_CD; //存在しないオフィスコード
				}
			} catch (Exception e) {
				logger.error(e);
				retCd = HmConst.RZPT_RET_CD_ERR_UNEXPECTED_ERROR; //予期しないエラー
			}
		}

		//複合化キーの取得(以前はリターンコードも暗号化していたが、暗号化不要となったため、エラーのときは取得しない)
		String encryptSourceKey = null;
		if (retCd == null) {
			try {
				//会社単位の複合化キーを取得
				final CParamMastDto cpdto = this.cParamMastDao.selectById(companyCd, HmConst.HMMS_ENCRYPT_KEY_REZEPT_LINK_SENDDATA);
				if(null != cpdto){
					encryptSourceKey = cpdto.getParamValue();
					encryptSourceKey = officeCd.toString() + encryptSourceKey;
				} else {
					//複合化キー取得失敗の場合
					retCd = HmConst.RZPT_RET_CD_ERR_UNEXPECTED_ERROR; //予期しないエラー
				}

			} catch (Exception e) {
				logger.error(e);
				//複合化キー取得失敗の場合
				retCd = HmConst.RZPT_RET_CD_ERR_UNEXPECTED_ERROR; //予期しないエラー
			}
		}

		if (retCd == null) { //エラーがない場合

			try {

				logger.debug("hmms09002(レセコン連携 顧客更新) 開始");

				// データ取得
				KokyakuDto kokyakuDto = this.kokyakuDao.selectById(companyCd, kokyakuCd);


				if (kokyakuDto != null) {

					if (encryptSourceKey != null) {

						//複合
						String encryptKey = GrAes.createKey(encryptSourceKey);
						//姓
						if (!GrStr.isBlank(paramSei)) {
							paramSei = GrAes.decrypt(paramSei, encryptKey);
						}
						//名
						if (!GrStr.isBlank(paramMei)) {
							paramMei = GrAes.decrypt(paramMei, encryptKey);
						}
						//姓名
						String kyaName = this.getName(paramSei, paramMei);
						if (!GrStr.isBlank(kyaName)) {
    						kokyakuDto.setKyaNameSei(paramSei);
    						kokyakuDto.setKyaNameMei(paramMei);
    						kokyakuDto.setKyaName(kyaName);
						}

						//生年月日
						if (!GrStr.isBlank(paramBirthday)) {
							paramBirthday = GrAes.decrypt(paramBirthday, encryptKey);
							if (!GrStr.isBlank(paramBirthday)) {
    							kokyakuDto.setKyaBirthday(GrDate.strToDate3(paramBirthday, "yyyy-MM-dd"));
    							kokyakuDto = this.kokyakuLogic.mathcKokyakuAge(kokyakuDto);
							} else {
    							kokyakuDto.setKyaBirthday(null);
                        		kokyakuDto.setKyaAge(null);
                        		kokyakuDto.setKyaNendai(null);
							}
						} else {
							kokyakuDto.setKyaBirthday(null);
                    		kokyakuDto.setKyaAge(null);
                    		kokyakuDto.setKyaNendai(null);
						}
						//性別
						kokyakuDto.setKyaSex(paramSex);

						//レセコン連携用顧客コード
						if (GrStr.isBlank(kokyakuDto.getKyaPrimaryKokyakuCd())) {
							kokyakuDto.setKyaPrimaryKokyakuCd(this.systemDao.getInetServerAddr() + "-" + kokyakuCd);
						}

						kokyakuDto.setUpdUser("hmms09002");
						//kokyakuDto.setTimestamp(GrDate.getSysTimestamp());

						//顧客更新
						rezeptLinkReturn.setCount(kokyakuDao.update(kokyakuDto));

						logger.debug("hmms09002(レセコン連携 顧客更新) 終了");
					}


				} //データがない場合はコンストラクタ初期値が返る

			} catch (Exception e) {
				logger.error(e);
				rezeptLinkReturn.setReturnCode(HmConst.RZPT_RET_CD_ERR_UNEXPECTED_ERROR); //予期しないエラー
			}

		} else { //エラーの場合
			rezeptLinkReturn.setReturnCode(retCd);
		}

		String jsonData = null;
		try {
			//JSON形式で作成
			jsonData = JSON.encode( rezeptLinkReturn );
		} catch (Exception e) {
			logger.error(e);
			jsonData = "{" + "\"" + "count" + "\"" + ":0," +  "\"" + "returnCode" + "\"" + ":" + "\"" + rezeptLinkReturn.getReturnCode() + "\"" + "," + "\"" + "rezeptLinkList" + "\"" + ":null" + "}" ;
		}

		paramArray[0] = rezeptLinkReturn.getReturnCode();
		paramArray[1] = rezeptLinkReturn.getCount().toString();
		paramArray[2] = jsonData;

		return paramArray;
	}

	/**
	 * 名前取得
	 * @param sei
	 * @param mei
	 * @return
	 */
	private String getName(String sei, String mei){

		if( GrStr.isBlank(sei) ){
			if( GrStr.isBlank(mei) ){
				return "";
			}else{
				return mei;
			}
		}else{
			if( GrStr.isBlank(mei) ){
				return sei;
			}else{
				return sei + "　" + mei;
			}
		}
	}
}
