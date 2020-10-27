/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn005;

import java.io.IOException;

import jp.co.groony.hm.dao.GyousyaDao;
import jp.co.groony.hm.dto.GyousyaDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 業者編集
 * @author matuda
 *
 */
public class Hmmn00503Logic extends HmmnLogic {
	
	/**
	 * 業者テーブルDAO
	 */
	public GyousyaDao gyousyaDao;
	
	/**
	 * 業者変更変更
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int doUpdate(final Hmmn00503Page page)
	throws SRuntimeException,IOException{
				
		int cnt = 0;	//登録結果件数
		
		//引数のチェック
		if(null == page) return cnt;
		
		//画面情報をテーブルDTOにセット
		final GyousyaDto dto = setTableDto(page);

		//登録
		try{
			cnt = this.gyousyaDao.update(dto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}
		
		return cnt;
	}
	
	
	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private GyousyaDto setTableDto(final Hmmn00503Page page){

		GyousyaDto gyDto = this.gyousyaDao.selectById(page.gyousyaCd);  //new GyousyaDto();
		
		gyDto.setGyousyaCd(page.gyousyaCd);			//業者コード
		gyDto.setGySyaMei(page.gySyaMei);			//業者名
		gyDto.setGyFurigana(page.gyFurigana);		//フリガナ
		gyDto.setGyKashira(page.gyKashira);			//頭文字
		gyDto.setGyPostNo1(page.gyPostNo1);			//郵便番号1
//		gyDto.setGyPostNo2(page.gyPostNo2);			//郵便番号1
		gyDto.setGyAddCd(page.gyAddCd);				//都道府県コード
		gyDto.setGyAddress1(page.gyAddress1);		//住所1
		gyDto.setGyAddress2(page.gyAddress2);		//住所2
		gyDto.setGyAddress3(page.gyAddress3);		//住所3
		gyDto.setGyGyousyuCd(page.gyGyousyuCd);		//業者用業種コード
		gyDto.setGyTel1(page.gyTel1);				//電話番号1(市外局番)
//		gyDto.setGyTel2(page.gyTel2);				//電話番号2(市内局番)
//		gyDto.setGyTel3(page.gyTel3);				//電話番号3(加入者番号)
		gyDto.setGyMailAddress(page.gyMailAddress);	//メールアドレス
		gyDto.setGyHpUrl(page.gyHpUrl);				//ホームページアドレス
		gyDto.setSysInfo(
				page.regUser, page.regDate,page.getTantouEigyouDto().getTaEigyoCd(), page.updDate);

		
		return gyDto;
	}

	
	
	/**
	 * 業者情報削除
	 * @param
	 * @return
	 */
	public int deleteById(Hmmn00503Page page)
	throws Exception{
	
		GyousyaDto dto = new GyousyaDto();
		dto.setPkey(page.gyousyaCd);								//キー情報の設定
		dto.setSysInfo(null, null, page.updUser, page.updDate);	//排他情報の設定

		//削除
		int cnt = 0;
		try{
			cnt = this.gyousyaDao.delete(dto);
		}catch (NotSingleRowUpdatedRuntimeException e){
    		//排他警告
			throw new SRuntimeException("Wapp0001");
    	}
		
		return cnt;
	}	
	

	
}
