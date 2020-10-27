/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;


import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.AfterFollowMailTemplateDao;
import jp.co.groony.hm.dto.AfterFollowMailTemplateDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.seasar.framework.exception.SRuntimeException;

/**
 * テンプレート新規登録画面ロジッククラス
 * @author kakuta
 *
 */
public class Hmma02239Logic extends Hmma022Logic {
	
	/**
	 * アフターフォローメールテンプレートDAO
	 */
	public AfterFollowMailTemplateDao afterFollowMailTemplateDao;

	/**
	 * INSERTデータのアフターフォローメールテンプレート番号
	 */
	private Integer insAfmtNo;
	
	/**
	 * メルマガテンプレート新規登録
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int doInsert(final Hmma02239Page page)
	throws SRuntimeException{
		
		int cnt = 0;	//登録結果件数

		//画面情報をテーブルDTOにセット
		final AfterFollowMailTemplateDto dto = setTableDto(page);
		
		//登録
		cnt = this.afterFollowMailTemplateDao.insert(dto);

		//INSERTデータのメルマガテンプレートコードをメンバに設定
		this.insAfmtNo = new Integer(this.afterFollowMailTemplateDao.getCurrvalAfmtNoSeq());
		
		return cnt;
	}

	/**
	 * メルマガテンプレート更新
	 * @param afmtNo	アフターフォローメールテンプレート番号
	 * @param afmtText	本文
	 * @throws IOException 
	 */
	public void updAfterFollowMailTemplate(final Integer afmtNo, final String afmtText) throws IOException{
		
		this.afterFollowMailTemplateDao.updateText(afmtNo, afmtText);
	}

	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return アフターフォローメールテンプレートDTO
	 */
	private AfterFollowMailTemplateDto setTableDto(final Hmma02239Page page){

		AfterFollowMailTemplateDto afterFollowMailTemplateDto = new AfterFollowMailTemplateDto();

		afterFollowMailTemplateDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		afterFollowMailTemplateDto.setAfmtName(page.afmtName);
		afterFollowMailTemplateDto.setAfmtTitle(page.afmTitle);
		afterFollowMailTemplateDto.setAfmtText(page.afmText);
		afterFollowMailTemplateDto.setAfmtTextFormat(page.afmTextFormat);
		if(null != page.attachFileNameItems && page.attachFileNameItems.size() > 0) {
			afterFollowMailTemplateDto.setAfmtFileFlag(true);
		} else {
			afterFollowMailTemplateDto.setAfmtFileFlag(false);
		}
		afterFollowMailTemplateDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		afterFollowMailTemplateDto.setRegDate(GrDate.getSysTimestamp());
		afterFollowMailTemplateDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		afterFollowMailTemplateDto.setTimestamp(GrDate.getSysTimestamp());

		return afterFollowMailTemplateDto;
	}

	public Integer getInsAfmtNo() {
		return insAfmtNo;
	}
	
	/**
	 * メール使用画像の一時フォルダを正規フォルダに移動する
	 * @param afmtNo		メルマガテンプレート番号
	 * @param afmTempDir	
	 * @param huDto			
	 * @throws IOException、SRuntimeException
	 */
	public void moveAfmttmp(final Integer afmtNo, final String afmTempDir, final HansokuUserDto huDto) throws IOException{
		
		//テンポラリフォルダ再作成
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.AFM_FOLDER_NAME + File.separator + 
			HmConst.TEMP_FOLDER_NAME + File.separator + afmTempDir + File.separator + 
			HmConst.AFM_HTML_IMG_FOLDER_NAME + File.separator;
		
		//アフターフォローメールフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.AFMT_FOLDER_NAME + File.separator + 
			afmtNo + File.separator + 
			HmConst.AFM_HTML_IMG_FOLDER_NAME + File.separator;
		
		//フォルダ移動
		GrFile.copyDirectory(srcDir, destDir);
	}
	
}
