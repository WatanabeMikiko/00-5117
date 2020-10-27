/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;

/**
 * 決裁者編集画面
 * @author matuda
 *
 */
public class Hmmn00105Logic extends HmmnLogic {
	
	
	/**
	 * 販促アプリの購入会社テーブルDAO
	 */
	public CompanyDao companyDao;
	
	/**
	 * 担当者項目取得
	 * @return　新規は項目データ初期化　更新はＤＢデータ取得
	 */
	public void getKeTantou(final Hmmn00105Page page){
		
		CompanyDto coDto = new CompanyDto();
		if( page.upDateFlg ) {
			//更新画面からの場合アプリ購入会社データ取得
			coDto = this.companyDao.selectById(page.companyCd);
		}
		//担当項目セット
		this.setDto(page, coDto);
		
	}
	
	
	/**
	 * 担当項目削除
	 * @return　項目データ初期化
	 */
	public void deletKeTantou(final Hmmn00105Page page){
		//担当項目セット
		this.setDto(page, new CompanyDto());
	}
	
	/**
	 * 決裁者項目セット
	 * @param page
	 * @param coDto
	 */
	private void setDto( final Hmmn00105Page page ,CompanyDto coDto){
		
		page.coKetName = coDto.getCoKetName();		//ユーザー名
		page.coKetMail = coDto.getCoKetMail();		//メールアドレス
		page.coKetTel1 = coDto.getCoKetTel1();		//決裁者電話番号(市外局番)
//		page.coKetTel2 = coDto.getCoKetTel2();		//決裁者電話番号(市内局番)
//		page.coKetTel3 = coDto.getCoKetTel3();		//決裁者電話番号(加入者番号)
		page.coKetMTel1 = coDto.getCoKetMTel1();	//決裁者携帯電話番号(0から3桁)
//		page.coKetMTel2 = coDto.getCoKetMTel2();	//決裁者携帯電話番号(4から7桁)
//		page.coKetMTel3 = coDto.getCoKetMTel3();	//決裁者携帯電話番号(8から11桁)
		page.coKetAge = coDto.getCoKetAge();		//決裁者年齢
		page.coKetYaku = coDto.getCoKetYaku();		//決裁者役職
		page.coKetBikou = coDto.getCoKetBikou();	//決裁者備考
		page.coKetSexCd = coDto.getCoKetSexCd();	//決裁者性別コード
		page.coKetRegDate = coDto.getCoKetRegDate();//決裁者登録日付
	}
	
}
