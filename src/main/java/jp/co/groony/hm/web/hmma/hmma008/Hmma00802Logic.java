/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma008;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PrintRegularType1Dto;
import jp.co.groony.hm.dto.PrintRegularType2Dto;
import jp.co.groony.hm.dto.PrintUserSealDto;
import jp.co.groony.hm.dto.PrintUserTypeDto;


/**
 * DM用紙の設定（表面用）レイアウト画面ロジッククラス
 * @author ikemoto
 *
 */
public class Hmma00802Logic extends Hmma008Logic {

	/**
	 * 印刷の種類①名を取得
	 * @param companyCd
	 * @param regType1
	 * @return
	 */
	public String getPRegType1Name(String regType1){
		if(HmConst.DM_USER_PAPER.equals(regType1)){
			return "ユーザ定義用紙";
		}else{
			PrintRegularType1Dto prt1 = this.printRegularType1Dao.selectById(regType1);
			if(prt1 == null)return null;
			return prt1.getPrt1Name();
		}
	}

	/**
	 * 印刷の種類②名を取得
	 * @param companyCd
	 * @param regType1
	 * @return
	 */
	public String getPRegType2Name(Integer companyCd, String regType1, String regType2){
		if(HmConst.DM_USER_PAPER.equals(regType1)){
			PrintUserTypeDto put = this.getPrintUserType(companyCd, Integer.valueOf(regType2));
			return put.getPutName();
		}else if(HmConst.DM_SHIIRU.equals(regType1) && regType2.indexOf("u_") >= 0){
			PrintUserSealDto pus = this.printUserSealDao.selectById(Integer.valueOf(regType2.replaceAll("u_", "")), companyCd);
			return pus.getPusName();
		}else{
			PrintRegularType2Dto prt2 = this.printRegularType2Dao.selectById(regType1, regType2);
			if(prt2 == null)return null;
			return prt2.getPrt2Name();
		}
	}

	/**
	 * ユーザ定義用紙の名前が既に存在するか？
	 * @param companyCd
	 * @param putName
	 * @return
	 */
	public boolean isExistsNamePrintUserType(Integer companyCd, String putName){

		return this.printUserTypeDao.isExistsName(companyCd, putName);

	}

	/**
	 * ユーザ定義用紙インサート
	 * @param put
	 * @return
	 */
	public PrintUserTypeDto insertPrintUserType(PrintUserTypeDto put){

		int cnt = this.printUserTypeDao.insert(put);

		if(cnt == 0)return null;

		int currvalPutNoSeq = this.printUserTypeDao.getCurrvalPutNoSeq();
		put.setPutNo(currvalPutNoSeq);

		return put;

	}

	/**
	 * ユーザ定義用紙アップデート
	 * @param put
	 * @return
	 */
	public int updatePrintUserType(PrintUserTypeDto put){

		return this.printUserTypeDao.update(put);

	}

	/**
	 * ユーザ定義用紙（シール）の名前が既に存在するか？
	 * @param companyCd
	 * @param putName
	 * @return
	 */
	public boolean isExistsNamePrintUserSeal(Integer companyCd, String pusName){

		return this.printUserSealDao.isExistsName(companyCd, pusName);

	}

	/**
	 * ユーザ定義用紙（シール）インサート
	 * @param put
	 * @return
	 */
	public PrintUserSealDto insertPrintUserSeal(PrintUserSealDto pus){

		pus.setPusNo(this.printUserSealDao.getNextvalPusNoSeq());

		int cnt = this.printUserSealDao.insert(pus);

		if(cnt == 0)return null;

		return pus;

	}

	/**
	 * ユーザ定義用紙（シール）アップデート
	 * @param put
	 * @return
	 */
	public int updatePrintUserSeal(PrintUserSealDto pus){

		return this.printUserSealDao.update(pus);

	}

}
