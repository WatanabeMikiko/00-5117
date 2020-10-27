package jp.co.groony.hm.web.hmma.hmma008;

/**
 * ユーザ定義用紙新規作成 はがき・封筒 ロジック
 * @author shirokawa
 */
public class Hmma00822Logic extends Hmma008Logic {

	/**
	 * ユーザ定義用紙の名前が既に存在するか？
	 * @param companyCd
	 * @param putName
	 * @return
	 */
	public boolean isExistsNamePrintUserType(Integer companyCd, String putName){

		return this.printUserTypeDao.isExistsName(companyCd, putName);

	}

}
