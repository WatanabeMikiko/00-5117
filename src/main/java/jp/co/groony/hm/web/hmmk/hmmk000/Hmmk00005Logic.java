/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk000;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.dao.KaiinMailRegisterDao;
import jp.co.groony.hm.dao.KokyakuSelfRegistrationSettingDao;
import jp.co.groony.hm.dao.PointAddAddDao;
import jp.co.groony.hm.dto.KaiinMailRegisterDto;
import jp.co.groony.hm.dto.KokyakuSelfRegistrationSettingDto;
import jp.co.groony.hm.web.hmmk.HmmkLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrDes;



/**
 * モバイル－会員情報入力　ロジック
 * @author kakuta
 *
 */
public class Hmmk00005Logic extends HmmkLogic {

	/**
	 * ポイント付与DAO
	 */
	public PointAddAddDao pointAddAddDao;

	/**
	 * 会員メール登録Dao
	 */
	public KaiinMailRegisterDao kaiinMailRegisterDao;

	/**
	 * 顧客セルフ属性登録設定DAO
	 */
	public KokyakuSelfRegistrationSettingDao kokyakuSelfRegistrationSettingDao;

	/**
	 * 会員メール登録追加
	 * @param kmrDto
	 * @return
	 */
	public int insertKaiinMailRegister(KaiinMailRegisterDto kmrDto){
		return this.kaiinMailRegisterDao.insert(kmrDto);
	}

	/**
	 * 会員メール登録番号取得
	 * @return
	 */
	public Integer getCurrvalKaiinMailRegisterNo(){
		return this.kaiinMailRegisterDao.getCurrvalKaiinMailRegisterNoSeq();
	}

	/**
	 * 会員登録(16進)データの複合化
	 * @param pData
	 * @return
	 * @throws Exception
	 */
	public Integer[] decryptHex(String pData)throws Exception{

		byte[] data = this.decryptByteArray(this.strToByteArray(pData));

		byte[] byteCompanyCd = new byte[4];
		byteCompanyCd[0] = 0;
		byteCompanyCd[1] = 0;
		byteCompanyCd[2] = data[0];
		byteCompanyCd[3] = data[1];

		byte[] byteOfficeCd = new byte[4];
		byteOfficeCd[0] = 0;
		byteOfficeCd[1] = data[2];
		byteOfficeCd[2] = data[3];
		byteOfficeCd[3] = data[4];

		byte[] byteTermId = new byte[4];
		byteTermId[0] = 0;
		byteTermId[1] = data[5];
		byteTermId[2] = data[6];
		byteTermId[3] = data[7];

		byte[] byteSalesNo = new byte[4];
		byteSalesNo[0] = data[8];
		byteSalesNo[1] = data[9];
		byteSalesNo[2] = data[10];
		byteSalesNo[3] = data[11];

		Integer[] ret = new Integer[4];

		ret[0] = GrDes.byteToInt(byteCompanyCd);
		ret[1] = GrDes.byteToInt(byteOfficeCd);
		ret[2] = GrDes.byteToInt(byteTermId);
		ret[3] = GrDes.byteToInt(byteSalesNo);

		return ret;
	}

	/**
	 * 代替売上番号により、ポイント付与登録件数取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	public int getPointAddCnt(Integer companyCd, Integer officeCd, String termId, Integer salesNo) {
		return pointAddAddDao.selectCntBySubSalesNo(companyCd, officeCd, termId, salesNo);
	}

	/**
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public KokyakuSelfRegistrationSettingDto getKokyakuSelfRegistrationSetting(Integer companyCd, Integer officeCd) {
		return kokyakuSelfRegistrationSettingDao.selectById(companyCd, officeCd);
	}

}
