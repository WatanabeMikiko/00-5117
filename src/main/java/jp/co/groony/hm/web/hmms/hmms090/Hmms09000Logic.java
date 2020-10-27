/**
 * 
 */
package jp.co.groony.hm.web.hmms.hmms090;

import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesDetailsDao;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.RezeptLinkDto;
import jp.co.groony.hm.dto.RezeptLinkReturnDto;
import jp.co.groony.util.GrDes;
import net.arnx.jsonic.JSON;



/**
 * レセコン連携 ロジッククラス
 * 
 * @author s.takahashi
 *
 */
public class Hmms09000Logic extends Hmms090Logic {

/*----------------------------------------------*/
/* 変数											*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms09000Logic.class);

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
	 * レセコン連携 売上明細情報 Dao
	 */
	public SalesDetailsDao salesDetailsDao;

	/**
	 * パラメータマスタ（会社単位）共通DAO
	 */
	public CParamMastDao cParamMastDao;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * レセコン連携情報を生成
	 */
	public String[] createRezeptLinkData( final Integer companyCd, final Integer officeCd, final String openDate, final String retParamErr ) {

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
				retCd = HmConst.RZPT_RET_CD_ERR_UNEXPECTED_ERROR; //予期しないエラー
			}
		}

		//ケイズカスタマイズ判定
		String hmmsCustomizeKEIZ = null;
		if (retCd == null) {
			try {
				CParamMastDto cpmdto = this.cParamMastDao.selectById(companyCd, HmConst.POS_CUSTOMIZE_KEIZ);
				if (null != cpmdto) {
					hmmsCustomizeKEIZ = cpmdto.getParamValue();
				}
				
				if (!HmConst.HM_CUSTOMIZE_ON.equals(hmmsCustomizeKEIZ)) {
					//ケイズカスタマイズでない会社コードを指定された場合は会社コード異常とする
					retCd = HmConst.RZPT_RET_CD_ERR_ILLEGAL_PARAM_COMPANY_CD;
				}
			} catch (Exception e) {
				retCd = HmConst.RZPT_RET_CD_ERR_UNEXPECTED_ERROR; //予期しないエラー
			}
		}

		//暗号化キーの取得(以前はリターンコードも暗号化していたが、暗号化不要となったため、エラーのときは取得しない)
		String encryptSourceKey = null;
		if (retCd == null) {
			try {
				//会社単位の暗号化キーを取得
				final CParamMastDto cpdto = this.cParamMastDao.selectById(companyCd, HmConst.HMMS_ENCRYPT_KEY_REZEPT_LINK_SENDDATA);
				if(null != cpdto){
					encryptSourceKey = cpdto.getParamValue();
					encryptSourceKey = officeCd.toString() + encryptSourceKey;
				} else {
					//暗号化キー取得失敗の場合
					retCd = HmConst.RZPT_RET_CD_ERR_UNEXPECTED_ERROR; //予期しないエラー
				}

			} catch (Exception e) {
				//暗号化キー取得失敗の場合
				retCd = HmConst.RZPT_RET_CD_ERR_UNEXPECTED_ERROR; //予期しないエラー
			}
		}

		//レセコン連携情報取得
		String rezeptLinkInfo = null;
		if (retCd == null) { //エラーがない場合

			try {

				logger.debug("hmms09000(レセコン連携) 情報取得開始");

				// データ取得
				List<RezeptLinkDto> rezeptLinkList = this.salesDetailsDao.selectRezeptLinkListByOpenDate( companyCd, officeCd, openDate );

				logger.debug("hmms09000(レセコン連携) 情報取得終了");

				if (rezeptLinkList != null && rezeptLinkList.size() > 0) {
					String jsonValue = JSON.encode(rezeptLinkList);

					//レセコンサーバに送信する値を暗号化
					if (encryptSourceKey != null) {

						//送信データをバイト配列化
						byte[] jsonByteData = jsonValue.getBytes("UTF-8");

						//バイト配列を暗号化
						String encryptKey = GrDes.createKey(encryptSourceKey);
						byte[] encryptData = GrDes.encrypt(jsonByteData, encryptKey);

						//バイト配列を16進文字列に変換
						rezeptLinkInfo = GrDes.byteArrayToStr(encryptData);

					}

					rezeptLinkReturn.setCount(rezeptLinkList.size());
					rezeptLinkReturn.setRezeptLinkList(rezeptLinkInfo);

				} //データがない場合はコンストラクタ初期値が返る

			} catch (Exception e) {
				rezeptLinkReturn.setReturnCode(HmConst.RZPT_RET_CD_ERR_UNEXPECTED_ERROR); //予期しないエラー
				rezeptLinkReturn.setCount(0);
				rezeptLinkReturn.setRezeptLinkList(null);
			}

		} else { //エラーの場合
			rezeptLinkReturn.setReturnCode(retCd);
			rezeptLinkReturn.setCount(0);
			rezeptLinkReturn.setRezeptLinkList(null);
		}

		String jsonData = null;
		try {
			//JSON形式で作成
			jsonData = JSON.encode( rezeptLinkReturn );
		} catch (Exception e) {
			jsonData = "{" + "\"" + "count" + "\"" + ":0," +  "\"" + "returnCode" + "\"" + ":" + "\"" + rezeptLinkReturn.getReturnCode() + "\"" + "," + "\"" + "rezeptLinkList" + "\"" + ":null" + "}" ;
		}

		paramArray[0] = rezeptLinkReturn.getReturnCode();
		paramArray[1] = rezeptLinkReturn.getCount().toString();
		paramArray[2] = jsonData;

		return paramArray;
	}

}
