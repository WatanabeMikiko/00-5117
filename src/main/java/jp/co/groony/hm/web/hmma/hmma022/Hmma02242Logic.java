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
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * テンプレート新規登録画面ロジッククラス
 * @author kakuta
 *
 */
public class Hmma02242Logic extends Hmma022Logic {
	
	/**
	 * メルマガテンプレートテーブル共通DAO
	 */
	public AfterFollowMailTemplateDao afmtDao;

	/**
	 * INSERTデータのメルマガテンプレート番号
	 */
	private Integer insMgtNo;
	
	/**
	 * メルマガテンプレート新規登録
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int doInsert(final Hmma02242Page page)
	throws SRuntimeException{
		
		int cnt = 0;	//登録結果件数

		//画面情報をテーブルDTOにセット
		final AfterFollowMailTemplateDto dto = setTableDto(page);
		
		//登録
		cnt = this.afmtDao.insert(dto);

		//INSERTデータのメルマガテンプレートコードをメンバに設定
		this.insMgtNo = new Integer(this.afmtDao.getCurrvalAfmtNoSeq());
		
		return cnt;
	}

	/**
	 * メルマガテンプレート情報更新
	 * @throws IOException 
	 */
	public void updAfmt(final Hmma02242Page page) throws IOException{
		
		this.afmtDao.updateText(page.insAfmtNo, page.afmtText);
		
	}
	
	
	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private AfterFollowMailTemplateDto setTableDto(final Hmma02242Page page){

		AfterFollowMailTemplateDto afmtDto = new AfterFollowMailTemplateDto();

		afmtDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		afmtDto.setAfmtName(page.afmtName);
		afmtDto.setAfmtTitle(page.afmtTitle);
		afmtDto.setAfmtText(page.afmtText);
		afmtDto.setAfmtTextFormat(page.afmtTextFormat);
		if(null != page.attachFileNameItems && page.attachFileNameItems.size() > 0){
			afmtDto.setAfmtFileFlag(true);
		}
		afmtDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		afmtDto.setRegDate(GrDate.getSysTimestamp());
		afmtDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		afmtDto.setTimestamp(GrDate.getSysTimestamp());

		return afmtDto;
	}

	public Integer getInsMgtNo() {
		return insMgtNo;
	}
	
	
	/**
	 * 添付ファイルのテンポラリフォルダに画像をアップロードする ※バリデーション含む
	 * @throws IOException、SRuntimeException
	 */
	public void uploadImage2Afmtmp(final UploadedFile uploadedFile, final HansokuUserDto huDto, final Integer idx ) throws IOException{

		//配信メルマガ添付画像テンポラリフォルダ再作成
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.AFMT_FOLDER_NAME + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId() + File.separator + idx;

		GrFile.del(smgtmpDir);
		GrFile.makeDirectory(smgtmpDir);

		//アップロード先パス（書き込み先）
		String wFilePath = smgtmpDir + File.separator + GrFile.getFileName(uploadedFile.getName());
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);
		
	}
	
	/**
	 * 添付ファイルのテンポラリフォルダから添付ファイルフォルダにファイルをコピーする
	 * 
	 * @throws IOException,SRuntimeException
	 */
	public void copyAfmTmpImage2Afm(final Integer afmtNo, final HansokuUserDto huDto) throws IOException{

		//添付ファイルフォルダ再作成
		String afmtImageDir = 
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.AFMT_FOLDER_NAME + File.separator + afmtNo + File.separator + HmConst.AFM_IMGTEMP_FOLDER_NAME;
		GrFile.del(afmtImageDir);
		GrFile.makeDirectory(afmtImageDir);
		
		//コピー元（添付ファイルのテンポラリフォルダ）
		String afmttmpImage =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.AFMT_FOLDER_NAME + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();

		//コピー
		GrFile.copyDirectory(afmttmpImage, afmtImageDir);
		
	}
}
