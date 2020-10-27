/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;

import jp.co.groony.hm.dao.NewsLetterTemplateDao;
import jp.co.groony.hm.dto.NewsLetterTemplateDto;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * ニュースレターテンプレート変更画面ロジッククラス
 * @author shirokawa
 *
 */
public class Hmma02623Logic extends Hmma026Logic {
	
	/**
	 * ニュースレターテンプレートテーブル共通DAO
	 */
	public NewsLetterTemplateDao newsLetterTemplateDao;

	/**
	 * メルマガテンプレート変更
	 * @param  ページクラス
	 * @return 更新データ
	 */
	public int doUpdate(final Hmma02623Page page){
		
		int cnt = 0;	//登録結果件数

		//引数のチェック
		if(null == page) return cnt;
		
		//画面情報をテーブルDTOにセット
		final NewsLetterTemplateDto dto = setTableDto(page);
		
		//更新
		try{
			cnt = this.newsLetterTemplateDao.update(dto);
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
	private NewsLetterTemplateDto setTableDto(final Hmma02623Page page){

		NewsLetterTemplateDto nlTemplateDto = new NewsLetterTemplateDto();

		nlTemplateDto.setNltNo(page.nltDtoForUpdItems.get(0).getNltNo());
		nlTemplateDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		nlTemplateDto.setNltName(page.nltName);
		nlTemplateDto.setNltTitle(page.nltTitle);
		nlTemplateDto.setNltText(page.nltText);
		nlTemplateDto.setNltTextFormat(page.nltTxtFormat);
		nlTemplateDto.setNltSign(page.nltSign);
		nlTemplateDto.setRegUser(page.nltDtoForUpdItems.get(0).getRegUser());
		nlTemplateDto.setRegDate(page.nltDtoForUpdItems.get(0).getRegDate());
		nlTemplateDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		nlTemplateDto.setTimestamp(page.nltDtoForUpdItems.get(0).getTimestamp());
		
		//イメージファイル名
		if(true == page.delOption){
			//削除指示のためクリア
			nlTemplateDto.setNltImage(null);
		}else if(null != page.attachFileNameItems && page.attachFileNameItems.size() > 0){
			nlTemplateDto.setNltImage("true");
		}else{
			//元のまま
			nlTemplateDto.setNltImage(page.nltDtoForUpdItems.get(0).getNltImage());
		}
		
		return nlTemplateDto;
	}
	
	/**
	 * 同名のテンプレート名の存在チェック
	 */
	public boolean chkNltName(final Integer companyCd, final String chkNltName){
		
		//引数チェック
		if(null == companyCd || GrStr.isBlank(chkNltName)){
			throw new SRuntimeException("Eapp0003");
		}
		
		//テンプレート名で検索
		int ret = this.newsLetterTemplateDao.selCntByNltName(companyCd, chkNltName);
		
		if(0==ret){
			return false;
		}else{
			return true;
		}
		
	}

}
