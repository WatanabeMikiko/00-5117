/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma007;

import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MgTemplateDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.MgTemplateDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * メルマガテンプレート変更画面ロジッククラス
 * @author T.Anzawa
 *
 */
public class Hmma00703Logic extends Hmma007Logic {
	
	/**
	 * メルマガテンプレートテーブル共通DAO
	 */
	public MgTemplateDao mgTemplateDao;

	/**
	 * メルマガテンプレート変更
	 * @param  ページクラス
	 * @return 更新データ
	 */
	public int doUpdate(final Hmma00703Page page){
		
		int cnt = 0;	//登録結果件数

		//引数のチェック
		if(null == page) return cnt;
		
		//画面情報をテーブルDTOにセット
		final MgTemplateDto dto = setTableDto(page);
		
		//更新
		try{
			cnt = this.mgTemplateDao.update(dto);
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
	private MgTemplateDto setTableDto(final Hmma00703Page page){

		MgTemplateDto mgTemplateDto = new MgTemplateDto();

		mgTemplateDto.setMgtNo(page.mgtDtoForUpdItems.get(0).getMgtNo());
		//mgTemplateDto.setMgNo(page.mgNoPd);
		mgTemplateDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		mgTemplateDto.setMgtName(page.mgtName);
		mgTemplateDto.setMgtTitle(page.mgtTitle);
		mgTemplateDto.setMgtText(page.mgtText);
		mgTemplateDto.setMgtTextFormat(page.mgtTxtFormat);
		mgTemplateDto.setMgtFooter(page.mgtFooter);
		mgTemplateDto.setSysInfo(
				page.mgtDtoForUpdItems.get(0).getRegUser(), page.mgtDtoForUpdItems.get(0).getRegDate(), page.getHansokuUserDto().getHaUserId(), page.mgtDtoForUpdItems.get(0).getTimestamp());
		
		//イメージファイル名
		if(true == page.delOption){
			//削除指示のためクリア
			mgTemplateDto.setMgtImage(null);
		}else if(null != page.attachFileNameItems && page.attachFileNameItems.size() > 0){
			mgTemplateDto.setMgtImage("true");
		}else{
			//元のまま
			mgTemplateDto.setMgtImage(page.mgtDtoForUpdItems.get(0).getMgtImage());
		}
		
		return mgTemplateDto;
	}
	
	/**
	 * メルマガテンプレート情報削除
	 * @param
	 * @return
	 */
	public int deleteById(Hmma00703Page page){
	
		MgTemplateDto mgtDto = new MgTemplateDto();
		mgtDto.setMgtNo(page.mgtDtoForUpdItems.get(0).getMgtNo());	//キー情報の設定
		mgtDto.setSysInfo(null, null, null, page.mgtDtoForUpdItems.get(0).getTimestamp());	//排他情報の設定

		//削除
		int cnt = 0;
		try{
			//DB削除
			cnt = this.mgTemplateDao.delete(mgtDto);
		}catch (NotSingleRowUpdatedRuntimeException e){
    		//排他警告
			throw new SRuntimeException("Wapp0001");
		}
		
		return cnt;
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
		if(GrStr.isBlank(smgImageName)){
			throw new SRuntimeException("Eapp1051");
		}
		
		//配信メルマガ添付画像フォルダ再作成
		String smgImageDir = 
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.MGT_FOLDER_NAME + File.separator + mgtNo + File.separator + HmConst.SMG_IMG_FOLDER_NAME;
		GrFile.del(smgImageDir);
		GrFile.makeDirectory(smgImageDir);
		
		//コピー元（配信メルマガ添付画像テンポラリフォルダの画像）
		String smgtmpImage =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.MGT_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();

		//コピー
		GrFile.copyDirectory(smgtmpImage, smgImageDir);
		
	}
	
	/**
	 * 配信メルマガ添付画像フォルダから配信メルマガ添付画像テンポラリフォルダに画像ファイルをコピーする
	 * ※配信メルマガ添付画像テンポラリフォルダは再作成されます。
	 * 
	 * @throws IOException,SRuntimeException
	 */
	public void copySmgImage2Smgtmp(final Integer mgtNo, final HansokuUserDto huDto) throws IOException{

		String td = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.MGT_FOLDER_NAME + File.separator +
			mgtNo.toString() + File.separator +
			HmConst.SMG_IMG_FOLDER_NAME;
		
		//作業フォルダーへファイルをコピー
		//コピー元（配信メルマガ添付画像テンポラリフォルダの画像）
		String smgtmpImage =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.MGT_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();
		GrFile.del(smgtmpImage);
		GrFile.makeDirectory(smgtmpImage);
    		
		//コピー
		GrFile.copyDirectory(td, smgtmpImage);
    		
	}

	/**
	 * メール使用画像の一時フォルダを正規フォルダに移動する
	 * @throws IOException、SRuntimeException
	 */
	public void moveMgttmp(final Hmma00703Page page) throws IOException{
		
		//テンポラリフォルダ再作成
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			page.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.MGT_FOLDER_NAME + File.separator + 
			HmConst.TEMP_FOLDER_NAME + File.separator + page.mgtTempDir + File.separator + 
			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator;
		
		//メルマガフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			page.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.MGT_FOLDER_NAME + File.separator + 
			page.mgtDtoForUpdItems.get(0).getMgtNo() + File.separator + 
			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator;
		
		//フォルダ移動
		GrFile.moveDirectory(srcDir, destDir);
		//一時フォルダの削除
		GrFile.del(srcDir);
		
	}
}
