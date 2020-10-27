/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma009;


import jp.co.groony.hm.dao.DmSenderDao;
import jp.co.groony.hm.dto.DmSenderDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;

/**
 * DM差出人新規登録画面ロジッククラス
 * @author ikemoto
 *
 */
public class Hmma00901Logic extends HmmaLogic {
	
	/**
	 * DM差出人テーブル共通DAO
	 */
	public DmSenderDao dmSenderDao;

	/**
	 * DM差出人新規登録
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int doInsert(final Hmma00901Page page)
	throws SRuntimeException{
		
		int cnt = 0;	//登録結果件数

		//画面情報をテーブルDTOにセット
		final DmSenderDto dto = setTableDto(page);
		
		//登録
		cnt = this.dmSenderDao.insert(dto);

		return cnt;
	}

	
	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private DmSenderDto setTableDto(final Hmma00901Page page){

		DmSenderDto dmSenderDto = new DmSenderDto();

    	//会社コード
    	dmSenderDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
    	//部署
    	dmSenderDto.setDmsBusyo(page.dmsBusyo);
    	//部課
    	dmSenderDto.setDmsBuka(page.dmsBuka);
    	//差出人名
    	dmSenderDto.setDmsName(page.dmsName);
    	//郵便番号１
    	dmSenderDto.setDmsPostNo1(page.dmsPostNo1);
    	//郵便番号２
//    	dmSenderDto.setDmsPostNo2(page.dmsPostNo2);
    	//都道府県コード
    	dmSenderDto.setDmsAddCd(page.dmsAddCd);
    	//住所１
    	dmSenderDto.setDmsAddress1(page.dmsAddress1);
    	//住所２
    	dmSenderDto.setDmsAddress2(page.dmsAddress2);
    	//住所３
    	dmSenderDto.setDmsAddress3(page.dmsAddress3);
    	//電話番号１
    	dmSenderDto.setDmsTel1(page.dmsTel1);
//    	//電話番号２
//    	dmSenderDto.setDmsTel2(page.dmsTel2);
//    	//電話番号３
//    	dmSenderDto.setDmsTel3(page.dmsTel3);
    	//会社名
    	dmSenderDto.setDmsCoName(page.dmsCoName);
    	//会社名表示フラグ
    	dmSenderDto.setDmsCoNameFlg(page.dmsCoNameFlg);
    	//部署表示フラグ
    	dmSenderDto.setDmsBusyoFlg(page.dmsBusyoFlg);
    	//氏名表示フラグ
    	dmSenderDto.setDmsNameFlg(page.dmsNameFlg);
    	//住所表示フラグ
    	dmSenderDto.setDmsAddressFlg(page.dmsAddressFlg);
    	//電話番号表示フラグ
    	dmSenderDto.setDmsTelFlg(page.dmsTelFlg);
	
		dmSenderDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		return dmSenderDto;
	}
}
