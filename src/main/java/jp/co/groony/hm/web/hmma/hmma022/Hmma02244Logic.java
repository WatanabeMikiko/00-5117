/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import jp.co.groony.hm.dao.AfterFollowMailTemplateDao;
import jp.co.groony.hm.dto.AfterFollowMailTemplateDto;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * テンプレート変更画面ロジッククラス
 * @author kakuta
 *
 */
public class Hmma02244Logic extends Hmma022Logic {
	
	/**
	 * アフターフォローメールテンプレートDAO
	 */
	public AfterFollowMailTemplateDao afmDao;

	/**
	 * メルマガテンプレート変更
	 * @param  ページクラス
	 * @return 更新データ
	 */
	public int doUpdate(final Hmma02244Page page){
		
		int cnt = 0;	//登録結果件数

		//引数のチェック
		if(null == page) return cnt;
		
		//画面情報をテーブルDTOにセット
		final AfterFollowMailTemplateDto dto = setTableDto(page);
		
		//更新
		try{
			cnt = this.afmDao.update(dto);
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
	private AfterFollowMailTemplateDto setTableDto(final Hmma02244Page page){

		AfterFollowMailTemplateDto afmtDto = new AfterFollowMailTemplateDto();

		afmtDto.setAfmtNo(page.afmtDtoForUpdItems.get(0).getAfmtNo());
		afmtDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		afmtDto.setAfmtName(page.afmtName);
		afmtDto.setAfmtTitle(page.afmtTitle);
		afmtDto.setAfmtText(page.afmtText);
		afmtDto.setAfmtTextFormat(page.afmtTextFormat);
		afmtDto.setRegUser(page.afmtDtoForUpdItems.get(0).getRegUser());
		afmtDto.setRegDate(page.afmtDtoForUpdItems.get(0).getRegDate());
		afmtDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		afmtDto.setTimestamp(page.afmtDtoForUpdItems.get(0).getTimestamp());

		//イメージファイル名
		if(true == page.delOption){
			//削除指示のためクリア
			afmtDto.setAfmtFileFlag(false);
		}else if(null != page.attachFileNameItems && page.attachFileNameItems.size() > 0){
			afmtDto.setAfmtFileFlag(true);
		}else{
			//元のまま
			afmtDto.setAfmtFileFlag(page.afmtDtoForUpdItems.get(0).isAfmtFileFlag());
		}
		
		return afmtDto;
	}
	
	/**
	 * テンプレート情報削除
	 * @param page Hmma02244Pageクラス
	 * @return
	 */
	public int deleteById(Hmma02244Page page){
	
		AfterFollowMailTemplateDto afmtDto = new AfterFollowMailTemplateDto();
		afmtDto.setAfmtNo(page.afmtDtoForUpdItems.get(0).getAfmtNo());	//キー情報の設定
		afmtDto.setTimestamp(page.afmtDtoForUpdItems.get(0).getTimestamp());

		//削除
		int cnt = 0;
		try{
			//DB削除
			cnt = this.afmDao.delete(afmtDto);
		}catch (NotSingleRowUpdatedRuntimeException e){
    		//排他警告
			throw new SRuntimeException("Wapp0001");
		}
		
		return cnt;
	}
}
