/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;


import java.io.File;
import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.NewsLetterTemplateDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.NewsLetterTemplateDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * テンプレート新規登録画面ロジッククラス
 * @author T.Anzawa
 *
 */
public class Hmma02628Logic extends Hmma026Logic {
	
	/**
	 * ニュースレターテンプレートテーブルDAO
	 */
	public NewsLetterTemplateDao newsLetterTemplateDao;	
	
	/**
	 * INSERTデータのメルマガテンプレート番号
	 */
	private Integer insNltNo;
	
	/**
	 * メルマガテンプレート新規登録
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int doInsert(final Hmma02628Page page)
	throws SRuntimeException{
		
		int cnt = 0;	//登録結果件数

		//画面情報をテーブルDTOにセット
		final NewsLetterTemplateDto dto = setTableDto(page);
		
		//登録
		cnt = this.newsLetterTemplateDao.insert(dto);

		//INSERTデータのメルマガテンプレートコードをメンバに設定
		this.insNltNo = new Integer(this.newsLetterTemplateDao.getCurrvalNltNoSeq());
		
		return cnt;
	}

	/**
	 * 配信メルマガ情報更新
	 * @throws IOException 
	 */
	public void updMgTemplate(final Hmma02628Page page) throws IOException{
		
		this.newsLetterTemplateDao.updateTextAndSign(page.insNlNo, page.nlText, page.nlSign);
		
	}
	
	
	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private NewsLetterTemplateDto setTableDto(final Hmma02628Page page){

		NewsLetterTemplateDto nlTemplateDto = new NewsLetterTemplateDto();
		
		nlTemplateDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		nlTemplateDto.setNltName(page.nltName);
		nlTemplateDto.setNltTitle(page.nlTitle);
		nlTemplateDto.setNltText(page.nlText);
		nlTemplateDto.setNltTextFormat(page.nlTextFormat);
		if(null != page.attachFileNameItems && page.attachFileNameItems.size() > 0){
			nlTemplateDto.setNltImage("true");
		}
		
		nlTemplateDto.setNltSign(page.nlSign);
		nlTemplateDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		nlTemplateDto.setRegDate(GrDate.getSysTimestamp());
		nlTemplateDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		nlTemplateDto.setTimestamp(GrDate.getSysTimestamp());
		
		return nlTemplateDto;
	}

	public Integer getInsMgtNo() {
		return insNltNo;
	}
	
	
	/**
	 * 配信メルマガ添付画像テンポラリフォルダに画像をアップロードする ※バリデーション含む
	 * ※配信メルマガ添付画像テンポラリフォルダは再作成されます。
	 * @throws IOException、SRuntimeException
	 */
	public void uploadImage2Smgtmp(final UploadedFile uploadedFile, final HansokuUserDto huDto, final Integer idx ) throws IOException{
		
		//バリデーション ※エラーであればSRuntimeExceptionを発生させます
//		this.hmCommonLogic.validateUploadImg(uploadedFile);
		
		//配信メルマガ添付画像テンポラリフォルダ再作成
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.MGT_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId() + File.separator + idx;

		GrFile.del(smgtmpDir);
		GrFile.makeDirectory(smgtmpDir);

		//アップロード先パス（書き込み先）
		String wFilePath = smgtmpDir + File.separator + GrFile.getFileName(uploadedFile.getName());
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);
		
	}
	
	/**
	 * 配信メルマガ添付画像テンポラリフォルダから配信メルマガ添付画像フォルダに画像ファイルをコピーする
	 * ※配信メルマガ添付画像フォルダは再作成されます。
	 * 
	 * @throws IOException,SRuntimeException
	 */
	public void copySmgTmpImage2Smg(final Integer mgtNo, final HansokuUserDto huDto) throws IOException{

		//配信メルマガ添付画像テンポラリフォルダの画像ファイル名取得
		String smgImageName = this.getSmgTempImage(huDto);
		
		//配信メルマガ添付画像テンポラリフォルダ
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();

		//フォルダ内から画像ファイルを取得
		List<File> imgList = GrFile.getFileListInDir(smgtmpDir);
		if(null == imgList || 0 == imgList.size()){
			smgImageName = null;
		}else{
			smgImageName = imgList.get(0).getName();	//※フォルダ内には画像が1つのみの前提
		}
		
		//テンプレート以外で画面から追加した添付ファイルがある場合
		if(!GrStr.isBlank(smgImageName)){
    		//配信メルマガ添付画像フォルダ再作成
    		String smgImageDir = 
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			huDto.getCompanyCd() + File.separator +
    			HmConst.MGT_FOLDER_NAME + File.separator + mgtNo + File.separator + HmConst.SMG_IMG_FOLDER_NAME;
    		GrFile.del(smgImageDir);
    		GrFile.makeDirectory(smgImageDir);
    		
    		//コピー
    		GrFile.copyDirectory(smgtmpDir, smgImageDir);
		}
	
		//テンプレートの添付ファイルをコピー
		
	}
	
	/**
	 * メール使用画像の一時フォルダを正規フォルダに移動する
	 * @throws IOException、SRuntimeException
	 */
	public void moveMgttmp(final Hmma02628Page page) throws IOException{
		
		//テンポラリフォルダ再作成
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			page.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.SMG_FOLDER_NAME + File.separator + 
			HmConst.TEMP_FOLDER_NAME + File.separator + page.nlTempDir + File.separator + 
			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator;
		
		//メルマガフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			page.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.MGT_FOLDER_NAME + File.separator + 
			page.insNlNo + File.separator + 
			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator;
		
		//フォルダ移動
		GrFile.copyDirectory(srcDir, destDir);
		//一時フォルダの削除
		//GrFile.del(srcDir);
		
	}
	
	
	/**
	 * 配信メルマガ添付画像テンポラリフォルダの画像ファイル名取得
	 * ※フォルダ内には画像が1つのみの前提
	 * @return 無い場合はNULL返却
	 * @throws IOException 
	 */
	public String getSmgTempImage(final HansokuUserDto huDto) throws IOException{

		//配信メルマガ添付画像テンポラリフォルダ
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.MGT_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();

		//フォルダ内から画像ファイルを取得
		List<File> imgList = GrFile.getFileListInDir(smgtmpDir);
		if(null == imgList || 0 == imgList.size()){
			return null;
		}else{
			return imgList.get(0).getName();	//※フォルダ内には画像が1つのみの前提
		}
	}
	
}
