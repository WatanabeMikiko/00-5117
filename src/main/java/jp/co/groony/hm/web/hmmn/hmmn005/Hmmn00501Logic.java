/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn005;

import jp.co.groony.hm.dao.GyousyaDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.GyousyaDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 業者新規登録
 * @author matuda
 *
 */
public class Hmmn00501Logic extends HmmnLogic {
		
	/**
	 * 業者テーブルDAO
	 */
	public GyousyaDao gyousyaDao;
	
	/**
	 * 販売促進アプリユーザDAO
	 */
	public HansokuUserDao hansokuUserDao;
		
	/**
	 * アプリ購入会社新規登録
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int doInsert(final Hmmn00501Page page)
	throws SRuntimeException{
		
		int cnt = 0;	//登録結果件数
		
		//登録
		try{
			//業者情報をテーブルDTOにセット
			final GyousyaDto gyDto = setDto(page);
			//業者登録
			cnt = this.gyousyaDao.insert(gyDto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}
		
		return cnt;
	}
	


	
	/**
	 * 画面情報を業者テーブルDTOに設定
	 * @param  ページクラス
	 * @return 
	 */
	private GyousyaDto setDto(final Hmmn00501Page page){

		GyousyaDto gyousyaDto = new GyousyaDto();
		
		gyousyaDto.setGyousyaCd(this.gyousyaDao.getNextvalCompanyCdSeq().toString()); //業者コード
		gyousyaDto.setGyGyousyuCd(page.gyGyousyuCd);		//業者用業種コード
		gyousyaDto.setGySyaMei(page.gySyaMei);				//業者名
		gyousyaDto.setGyFurigana(page.gyFurigana);			//振り仮名
		gyousyaDto.setGyKashira(page.gyKashira);			//頭文字
		gyousyaDto.setGyPostNo1(page.gyPostNo1);			//郵便番号1
//		gyousyaDto.setGyPostNo2(page.gyPostNo2);			//郵便番号2
		gyousyaDto.setGyAddCd(page.gyAddCd);				//都道府県コード
		gyousyaDto.setGyAddress1(page.gyAddress1);			//住所1
		gyousyaDto.setGyAddress2(page.gyAddress2);			//住所2
		gyousyaDto.setGyAddress3(page.gyAddress3);			//住所3
		gyousyaDto.setGyTel1(page.gyTel1);					//電話番号1
//		gyousyaDto.setGyTel2(page.gyTel2);					//電話番号2
//		gyousyaDto.setGyTel3(page.gyTel3);					//電話番号3
		gyousyaDto.setGyMailAddress(page.gyMailAddress);	//メールアドレス
		gyousyaDto.setGyHpUrl(page.gyHpUrl);				//ＨＰアドレス
		gyousyaDto.setSysInfo(
				page.getTantouEigyouDto().getTaEigyoCd(), GrDate.getSysTimestamp(), page.getTantouEigyouDto().getTaEigyoCd(), GrDate.getSysTimestamp());
		

		return gyousyaDto;
	}

			
}
