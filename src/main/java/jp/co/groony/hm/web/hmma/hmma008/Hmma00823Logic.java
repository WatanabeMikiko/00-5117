package jp.co.groony.hm.web.hmma.hmma008;

import jp.co.groony.hm.dto.PrintUserTypeDto;

/**
 * ユーザ定義用紙新規作成 はがき・封筒 ロジック
 * @author shirokawa
 */
public class Hmma00823Logic extends Hmma008Logic {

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

}
