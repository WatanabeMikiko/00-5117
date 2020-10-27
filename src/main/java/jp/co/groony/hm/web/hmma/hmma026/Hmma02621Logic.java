/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;


import java.io.IOException;

import jp.co.groony.hm.dao.NewsLetterTemplateDao;
import jp.co.groony.hm.dto.NewsLetterTemplateDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

/**
 * ニュースレターテンプレート新規登録画面ロジッククラス
 * @author shirokawa
 *
 */
public class Hmma02621Logic extends Hmma026Logic {
	
	/**
	 * ニュースレターテンプレートテーブルDAO
	 */
	public NewsLetterTemplateDao newsLetterTemplateDao;

	/**
	 * INSERTデータのニュースレターテンプレート番号
	 */
	private Integer insNltNo;
	
	/**
	 * ニュースレターテンプレート新規登録
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int doInsert(final Hmma02621Page page)
	throws SRuntimeException{
		
		int cnt = 0;	//登録結果件数

		//画面情報をテーブルDTOにセット
		final NewsLetterTemplateDto dto = setTableDto(page);
		
		//登録
		cnt = this.newsLetterTemplateDao.insert(dto);

		//INSERTデータのニュースレターテンプレートコードをメンバに設定
		this.insNltNo = new Integer(this.newsLetterTemplateDao.getCurrvalNltNoSeq());
		
		return cnt;
	}

	/**
	 * ニュースレターテンプレート情報更新
	 * @throws IOException 
	 */
	public void updNlTemplate(final Hmma02621Page page) throws IOException{
		
		this.newsLetterTemplateDao.updateTextAndSign(page.insNltNo, page.nltText, page.nltSign);
		
	}
	
	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private NewsLetterTemplateDto setTableDto(final Hmma02621Page page){

		NewsLetterTemplateDto nlTemplateDto = new NewsLetterTemplateDto();
		
		nlTemplateDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		nlTemplateDto.setNltName(page.nltName);
		nlTemplateDto.setNltTitle(page.nltTitle);
		nlTemplateDto.setNltText(page.nltText);
		nlTemplateDto.setNltTextFormat(page.nltTxtFormat);
		if(null != page.attachFileNameItems && page.attachFileNameItems.size() > 0){
			nlTemplateDto.setNltImage("true");
		}
		
		nlTemplateDto.setNltSign(page.nltSign);
		nlTemplateDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		nlTemplateDto.setRegDate(GrDate.getSysTimestamp());
		nlTemplateDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		nlTemplateDto.setTimestamp(GrDate.getSysTimestamp());
		
		return nlTemplateDto;
	}

	public Integer getInsNltNo() {
		return insNltNo;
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
