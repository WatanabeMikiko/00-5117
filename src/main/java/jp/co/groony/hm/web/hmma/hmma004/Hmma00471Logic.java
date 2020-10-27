/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import jp.co.groony.hm.dto.MailMagazineDto;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;



/**
 * メルマガ管理－購読登録完了クーポン登録　ロジック
 * @author ikemoto
 *
 */
public class Hmma00471Logic extends Hmma004Logic {


	/**
	 * 購読フォーム情報の取得
	 * @param  ページクラス
	 * @return メルマガTBLの登録件数
	 */
	public MailMagazineDto getFormInfo(final Integer companyCd, final Integer mgNo)
	throws SRuntimeException{
		return this.mailMagazineDao.selectById(companyCd, mgNo);
	}

	/**
	 * 登録完了クーポン更新
	 * @param  ページクラス
	 * @return メルマガTBLの登録件数
	 */
	public int doUpdate(final Hmma00471Page page)
	throws SRuntimeException{

		int cnt = 0;	//更新結果件数

		//読者グループを取得
		MailMagazineDto mgDto = this.getFormInfo(page.getHansokuUserDto().getCompanyCd(), page.mgNo);
		//画面の購読フォーム情報をテーブルDTOにセット

        //クーポン適応
        mgDto.setMgCouponUse(page.mgCouponUse);
        //既存顧客クーポン送信なし
        mgDto.setMgCostmCouponSend(page.mgCostmCouponSend);
        //クーポン利用無期限
        mgDto.setMgCouponNoLimit(page.mgCouponNoLimit);
        //クーポン利用期間（from)
        mgDto.setMgCouponLimitDateFrom(page.mgCouponLimitDateFrom);
        //クーポン利用期間（to)
        mgDto.setMgCouponLimitDateTo(page.mgCouponLimitDateTo);
        //クーポンHTML
        mgDto.setMgCouponHtml(page.mgCouponHtml);

		//読者グループ情報更新
		try{
			cnt = this.mailMagazineDao.update(mgDto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}


}
