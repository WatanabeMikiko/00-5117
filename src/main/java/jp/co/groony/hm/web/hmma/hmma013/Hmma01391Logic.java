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
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * テンプレート新規登録画面ロジッククラス
 * @author ikemoto
 *
 */
public class Hmma01391Logic extends Hmma013Logic {
	
	/**
	 * アンケートメールテンプレートテーブル共通DAO
	 */
	public EnqTemplateDao enqTemplateDao;

	/**
	 * INSERTデータのテンプレート番号
	 */
	private Integer insEnqtNo;
	
	/**
	 * テンプレート新規登録
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int doInsert(final Hmma01391Page page)
	throws SRuntimeException{
		
		int cnt = 0;	//登録結果件数

		//画面情報をテーブルDTOにセット
		final EnqTemplateDto dto = setTableDto(page);
		
		//登録
		cnt = this.enqTemplateDao.insert(dto);

		//INSERTデータのテンプレートコードをメンバに設定
		this.insEnqtNo = new Integer(this.enqTemplateDao.getCurrvalEnqtNoSeq());
		
		return cnt;
	}

	/**
	 * 本文画像パスの変更
	 * @throws IOException 
	 */
	public void updEnqTemplate(final Hmma01391Page page) throws IOException{
		
		this.enqTemplateDao.updateTextAndFooter(page.insEnqtNo, page.enqtText, page.enqtFooter);
		
	}
	
	
	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private EnqTemplateDto setTableDto(final Hmma01391Page page){

		EnqTemplateDto enqTemplateDto = new EnqTemplateDto();

		//mgTemplateDto.setMgNo(page.mgNoPd);
		enqTemplateDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		enqTemplateDto.setEnqtName(page.enqtName);
		enqTemplateDto.setEnqtTitle(page.enqtTitle);
		enqTemplateDto.setEnqtText(page.enqtText);
		enqTemplateDto.setEnqtTextFormat(page.enqtTxtFormat);
		if(null != page.attachFileNameItems && page.attachFileNameItems.size() > 0){
			enqTemplateDto.setEnqtImage("true");
		}
		
		enqTemplateDto.setEnqtFooter(page.enqtFooter);
		enqTemplateDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		return enqTemplateDto;
	}

	public Integer getInsEnqtNo() {
		return insEnqtNo;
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
		String enqtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.ENQT_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId() + File.separator + idx;

		GrFile.del(enqtmpDir);
		GrFile.makeDirectory(enqtmpDir);

		//アップロード先パス（書き込み先）
		String wFilePath = enqtmpDir + File.separator + GrFile.getFileName(uploadedFile.getName());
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
		String enqImageDir = 
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.ENQT_FOLDER_NAME + File.separator + enqtNo + File.separator + HmConst.SMG_IMG_FOLDER_NAME;
		GrFile.del(enqImageDir);
		GrFile.makeDirectory(enqImageDir);
		
		//コピー元（配信メルマガ添付画像テンポラリフォルダの画像）
		String enqtmpImage =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.ENQT_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();

		//コピー
		GrFile.copyDirectory(enqtmpImage, enqImageDir);
		
	}
	
	/**
	 * メール使用画像の一時フォルダを正規フォルダに移動する
	 * @throws IOException、SRuntimeException
	 */
	public void moveEnqttmp(final Hmma01391Page page) throws IOException{
		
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
			page.insEnqtNo + File.separator + 
			HmConst.ENQ_HTML_IMG_FOLDER_NAME + File.separator;
		
		GrFile.makeDirectory(destDir);
		//フォルダ移動
		GrFile.moveDirectory(srcDir, destDir);
		//一時フォルダの削除
		GrFile.del(srcDir);
		
	}
	
}
