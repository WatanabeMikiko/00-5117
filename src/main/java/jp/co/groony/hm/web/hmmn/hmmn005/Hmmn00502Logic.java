/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn005;

import jp.co.groony.hm.dao.GyousyaDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dto.GyousyaDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;
import jp.co.groony.util.GrStr;

/**
 * 業者詳細情報
 * @author matuda
 *
 */
public class Hmmn00502Logic extends HmmnLogic {
		
	/**
	 * 業者テーブルDAO
	 */
	public GyousyaDao gyousyaDao;	
	/**
	 * 汎用マスタ共通DAO
	 */
	public HanyouMastDao hanyouMastDao;
		
	/**
	 * 業者データを取得
	 * @param gyousyaCd
	 * @return
	 */
	public GyousyaDto gyousyaSelectById( String gyousyaCd ){
		
		//業者(表示用)をDBより取得
		return this.gyousyaDao.dispGyousyaById(gyousyaCd);
		
	}

	/**
	 * 画面情報を業者テーブルDTOに設定
	 * @param  ページクラス
	 * @return 
	 */
	public void setPageInfo(final Hmmn00502Page page,GyousyaDto gyDto){

		//nullDto対応
		if( gyDto == null ){
			gyDto = new GyousyaDto();
		}
			
		page.gySyaMei = gyDto.getGySyaMei();						//業者名
//		page.gySyaMeiOld = gyDto.getGySyaMei();						//業者名変更前
		page.gyFurigana = gyDto.getGyFurigana();					//フリガナ
		page.gyKashira = gyDto.getGyKashira();						//頭文字
		page.gyGyousyuCd = gyDto.getGyGyousyuCd();					//業者用業種コード
		page.gyPostNo = gyDto.getGyPostNo();						//郵便番号
		page.gyPostNo1 = gyDto.getGyPostNo1();						//郵便番号1(編集画面用)
		page.gyPostNo2 = gyDto.getGyPostNo2();						//郵便番号2(編集画面用)
		page.gyAddress = gyDto.getGyAddress();						//住所
		page.gyAddCd = gyDto.getGyAddCd();							//都道府県コード
		page.gyAddress1 = gyDto.getGyAddress1();					//住所1(編集画面用)
		page.gyAddress2 = gyDto.getGyAddress2();					//住所2(編集画面用)
		page.gyAddress3 = gyDto.getGyAddress3();					//住所3(編集画面用)
		page.gyTel1 = gyDto.getGyTel1();							//電話番号1(編集画面用)
		page.gyTel2 = gyDto.getGyTel2();							//電話番号2(編集画面用)
		page.gyTel3 = gyDto.getGyTel3();							//電話番号3(編集画面用)
		page.gyGyousyuName = gyDto.getGyGyousyuName(); 				//業者用業種名
		page.gyGyousyuCd = gyDto.getGyGyousyuCd();					//業者用業種コード
		page.gyTel = gyDto.getGyTel();								//電話番号
		page.gyMailAddress = gyDto.getGyMailAddress(); 				//メールアドレス
		page.gyHpUrl = gyDto.getGyHpUrl();							//ホームページアドレス
		if( !GrStr.isBlank(gyDto.getGyHpUrl()) )page.goGyHpUrlFlg = true; //ホームページリンクフラグ
		page.regUser = gyDto.getRegUser();
		page.regDate = gyDto.getRegDate();
		page.updUser = gyDto.getUpdUser();
		page.updDate = gyDto.getTimestamp();	
		
	}
	
}
