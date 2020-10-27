package jp.co.groony.hm.web.hmma.hmma008;

import jp.co.groony.hm.dto.PrintUserSealDto;

/**
 * ユーザ定義用紙新規作成 シール ロジック
 * @author shirokawa
 */
public class Hmma00824Logic extends Hmma008Logic {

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

}
