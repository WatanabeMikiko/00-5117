/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.EnqTemplateDao;
import jp.co.groony.hm.dto.EnqTemplateDto;
import jp.co.groony.hm.dto.HansokuUserDto;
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
public class Hmma01393Logic extends Hmma013Logic {
	
	/**
	 * アンケートメールテンプレートテーブル共通DAO
	 */
	public EnqTemplateDao enqTemplateDao;

	/**
	 * テンプレート変更
	 * @param  ページクラス
	 * @return 更新データ
	 */
	public int doUpdate(final Hmma01393Page page){
		
		int cnt = 0;	//登録結果件数

		//引数のチェック
		if(null == page) return cnt;
		
		//画面情報をテーブルDTOにセット
		final EnqTemplateDto dto = setTableDto(page);
		
		//更新
		try{
			cnt = this.enqTemplateDao.update(dto);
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
	private EnqTemplateDto setTableDto(final Hmma01393Page page){

		EnqTemplateDto enqTemplateDto = new EnqTemplateDto();

		enqTemplateDto.setEnqtNo(page.enqtDtoForUpdItems.get(0).getEnqtNo());
		//mgTemplateDto.setMgNo(page.mgNoPd);
		enqTemplateDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		enqTemplateDto.setEnqtName(page.enqtName);
		enqTemplateDto.setEnqtTitle(page.enqtTitle);
		enqTemplateDto.setEnqtText(page.enqtText);
		enqTemplateDto.setEnqtTextFormat(page.enqtTxtFormat);
		enqTemplateDto.setEnqtFooter(page.enqtFooter);
		enqTemplateDto.setSysInfo(
				page.enqtDtoForUpdItems.get(0).getRegUser(), page.enqtDtoForUpdItems.get(0).getRegDate(), page.getHansokuUserDto().getHaUserId(), page.enqtDtoForUpdItems.get(0).getTimestamp());
		
		//イメージファイル名
		if(true == page.delOption){
			//削除指示のためクリア
			enqTemplateDto.setEnqtImage(null);
		}else if(null != page.attachFileNameItems && page.attachFileNameItems.size() > 0){
			enqTemplateDto.setEnqtImage("true");
		}else{
			//元のまま
			enqTemplateDto.setEnqtImage(page.enqtDtoForUpdItems.get(0).getEnqtImage());
		}
		
		return enqTemplateDto;
	}
	
	/**
	 * テンプレート情報削除
	 * @param
	 * @return
	 */
	public int deleteById(Hmma01393Page page){
	
		EnqTemplateDto enqtDto = new EnqTemplateDto();
		enqtDto.setEnqtNo(page.enqtDtoForUpdItems.get(0).getEnqtNo());	//キー情報の設定
		enqtDto.setSysInfo(null, null, null, page.enqtDtoForUpdItems.get(0).getTimestamp());	//排他情報の設定

		//削除
		int cnt = 0;
		try{
			//DB削除
			cnt = this.enqTemplateDao.delete(enqtDto);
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
	public void uploadImage2Enqtmp(final UploadedFile uploadedFile, final HansokuUserDto huDto, final Integer idx ) throws IOException{
		
		//バリデーション ※エラーであればSRuntimeExceptionを発生させます
//		this.hmCommonLogic.validateUploadImg(uploadedFile);
		
		//配信メルマガ添付画像テンポラリフォルダ再作成
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.ENQT_FOLDER_NAME + File.separator +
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
	public void copyEnqTmpImage2Enq(final Integer enqtNo, final HansokuUserDto huDto) throws IOException{

		//配信メルマガ添付画像テンポラリフォルダの画像ファイル名取得
		String enqImageName = this.getEnqTempImage(huDto);
		if(GrStr.isBlank(enqImageName)){
			throw new SRuntimeException("Eapp1051");
		}
		
		//配信メルマガ添付画像フォルダ再作成
		String smgImageDir = 
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.ENQT_FOLDER_NAME + File.separator + enqtNo + File.separator + HmConst.SMG_IMG_FOLDER_NAME;
		GrFile.del(smgImageDir);
		GrFile.makeDirectory(smgImageDir);
		
		//コピー元（配信メルマガ添付画像テンポラリフォルダの画像）
		String smgtmpImage =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.ENQT_FOLDER_NAME + File.separator +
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
	public void copyEnqImage2Enqtmp(final Integer enqtNo, final HansokuUserDto huDto) throws IOException{

		String td = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.ENQT_FOLDER_NAME + File.separator +
			enqtNo.toString() + File.separator +
			HmConst.SMG_IMG_FOLDER_NAME;
		
		//作業フォルダーへファイルをコピー
		//コピー元（配信メルマガ添付画像テンポラリフォルダの画像）
		String smgtmpImage =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.ENQT_FOLDER_NAME + File.separator +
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
	public void moveEnqttmp(final Hmma01393Page page) throws IOException{
		
		//テンポラリフォルダ再作成
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			page.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.ENQT_FOLDER_NAME + File.separator + 
			HmConst.TEMP_FOLDER_NAME + File.separator + page.enqtTempDir + File.separator + 
			HmConst.ENQ_HTML_IMG_FOLDER_NAME + File.separator;
		
		//メルマガフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			page.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.ENQT_FOLDER_NAME + File.separator + 
			page.enqtDtoForUpdItems.get(0).getEnqtNo() + File.separator + 
			HmConst.ENQ_HTML_IMG_FOLDER_NAME + File.separator;
		
		//フォルダ移動
		GrFile.moveDirectory(srcDir, destDir);
		//一時フォルダの削除
		GrFile.del(srcDir);
		
	}
}
