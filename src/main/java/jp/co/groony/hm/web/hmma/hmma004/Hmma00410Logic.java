/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import jp.co.groony.hm.dto.MailMagazineDto;

import org.seasar.framework.exception.SRuntimeException;




/**
 * メルマガ管理－メルマガ詳細　ロジック
 * @author T.Anzawa
 *
 */
public class Hmma00410Logic extends Hmma004Logic {

	/**
	 * フォームからの登録顧客を読者グループに追加フラグをtrueに更新
	 * @param  会社コード
	 * @param  メルマガ番号
	 * @return メルマガTBLの更新件数
	 */
	public int formUserEnable(Integer companyCd, Integer mgNo)
	throws SRuntimeException{

		int cnt = 0;	//登録結果件数

		//メルマガ情報登録
		cnt = this.mailMagazineDao.updateSubscribeFlg(companyCd, mgNo);

		return cnt;
	}

	/**
	 * 購読フォーム情報の取得
	 * @param  ページクラス
	 * @return メルマガTBLの登録件数
	 */
	public MailMagazineDto getFormInfo(final Integer companyCd, final Integer mgNo)
	throws SRuntimeException{
		return this.mailMagazineDao.selectById(companyCd, mgNo);
	}


}
