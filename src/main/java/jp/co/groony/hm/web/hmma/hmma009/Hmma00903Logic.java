/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma009;

import jp.co.groony.hm.dao.DmSenderDao;
import jp.co.groony.hm.dto.DmSenderDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * DM差出人変更画面ロジッククラス
 * @author ikemoto
 *
 */
public class Hmma00903Logic extends HmmaLogic {
	
	/**
	 * DM差出人テーブル共通DAO
	 */
	public DmSenderDao dmSenderDao;

	/**
	 * DM差出人変更
	 * @param  ページクラス
	 * @return 更新データ
	 */
	public int doUpdate(final Hmma00903Page page){
		
		int cnt = 0;	//登録結果件数

		//引数のチェック
		if(null == page) return cnt;
		
		//画面情報をテーブルDTOにセット
		final DmSenderDto dto = setTableDto(page);
		
		//更新
		try{
			cnt = this.dmSenderDao.update(dto);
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
	private DmSenderDto setTableDto(final Hmma00903Page page){

		DmSenderDto dmSenderDto = new DmSenderDto();
		
    	//会社コード
    	dmSenderDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
    	//差出人番号
    	dmSenderDto.setDmsNo(page.dmsNo);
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
    	//電話番号２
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
				page.dmsDtoForUpd.getRegUser(), page.dmsDtoForUpd.getRegDate(), page.getHansokuUserDto().getHaUserId(), page.dmsDtoForUpd.getTimestamp());
		
		return dmSenderDto;
	}
	
	/**
	 * DM差出人情報削除
	 * @param
	 * @return
	 */
	public int deleteById(Hmma00903Page page){
	
		DmSenderDto dmsDto = new DmSenderDto();
		dmsDto.setPkey(page.getHansokuUserDto().getCompanyCd(), page.dmsNo);
		dmsDto.setSysInfo(null, null, null, page.dmsDtoForUpd.getTimestamp());	//排他情報の設定

		//削除
		int cnt = 0;
		try{
			//DB削除
			cnt = this.dmSenderDao.delete(dmsDto);
		}catch (NotSingleRowUpdatedRuntimeException e){
    		//排他警告
			throw new SRuntimeException("Wapp0001");
		}
		
		return cnt;
	}
	
	
}
