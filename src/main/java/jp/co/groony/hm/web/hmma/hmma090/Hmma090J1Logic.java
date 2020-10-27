package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ContractSettingDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.ContractSettingDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;
import jp.co.groony.hm.web.hmma.logic.ContractPdfLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

import com.lowagie.text.DocumentException;


/**
 * 書面設定 ロジック
 * @author shirokawa
 */
public class Hmma090J1Logic extends Hmma090Logic {

	/**
	 * 営業所・店舗DAO
	 */
	public OfficeDao officeDao;
	/**
	 * 契約書設定DAO
	 */
	public ContractSettingDao contractSettingDao;

	/**
	 * 契約書PDFロジック
	 */
	public ContractPdfLogic contractPdfLogic;

	/**
	 * 契約書設定取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public ContractSettingDto selectContractSetting(Integer companyCd, Integer officeCd){
		return this.contractSettingDao.selectById(companyCd, officeCd);
	}

	/**
	 * 契約書設定インサート
	 * @param page
	 * @return
	 * @throws IOException
	 */
	public int insertContractSetting(Hmma090J1Page page) throws IOException{

		ContractSettingDto contractSettingDto = new ContractSettingDto();

		contractSettingDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		contractSettingDto.setOfficeCd(page.selectOffice);
		contractSettingDto.setCsCorporateName(page.csCorporateName);
		contractSettingDto.setCsRepresentativeName(page.csRepresentativeName);
		contractSettingDto.setCsPostNo(page.csPostNo);
		contractSettingDto.setCsAddress(page.csAddress);
		contractSettingDto.setCsTel(page.csTel);
		contractSettingDto.setCsEntranceFeeFlag(page.csEntranceFeeFlag);
		contractSettingDto.setCsAdvancesConservationFlag(page.csAdvancesConservationFlag);
		if(page.csAdvancesConservationFlag){
			contractSettingDto.setCsAdvancesConservationContent(page.csAdvancesConservationContent);
		}else{
			contractSettingDto.setCsAdvancesConservationContent(null);
		}
		if(page.csOutlinePdfUploadTempFile != null){
			this.saveOutlinePdfFile(page.csOutlinePdfUploadTempFile, page.getHansokuUserDto().getCompanyCd(), page.selectOffice);
			contractSettingDto.setCsOutlinePdfUploadFlag(true);
			page.csOutlinePdfUploadTempFile = null;
		}else{
			contractSettingDto.setCsOutlinePdfUploadFlag(false);
		}
		if(page.csClausePdfUploadTempFile != null){
			this.saveClausePdfFile(page.csClausePdfUploadTempFile, page.getHansokuUserDto().getCompanyCd(), page.selectOffice);
			contractSettingDto.setCsClausePdfUploadFlag(true);
			page.csClausePdfUploadTempFile = null;
		}else{
			contractSettingDto.setCsClausePdfUploadFlag(false);
		}
		contractSettingDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		contractSettingDto.setRegDate(GrDate.getSysTimestamp());
		contractSettingDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		contractSettingDto.setTimestamp(GrDate.getSysTimestamp());

		int cnt = this.contractSettingDao.insert(contractSettingDto);

		if(cnt > 0){
			page.contractSettingDto = contractSettingDto;
			page.insertFlag = false;
		}

		return cnt;
	}

	/**
	 * 契約書設定アップデート
	 * @param page
	 * @return
	 * @throws IOException
	 */
	public int updateContractSetting(Hmma090J1Page page) throws IOException{

		ContractSettingDto contractSettingDto = page.contractSettingDto;

		contractSettingDto.setCsCorporateName(page.csCorporateName);
		contractSettingDto.setCsRepresentativeName(page.csRepresentativeName);
		contractSettingDto.setCsPostNo(page.csPostNo);
		contractSettingDto.setCsAddress(page.csAddress);
		contractSettingDto.setCsTel(page.csTel);
		contractSettingDto.setCsEntranceFeeFlag(page.csEntranceFeeFlag);
		contractSettingDto.setCsAdvancesConservationFlag(page.csAdvancesConservationFlag);
		if(page.csAdvancesConservationFlag){
			contractSettingDto.setCsAdvancesConservationContent(page.csAdvancesConservationContent);
		}else{
			contractSettingDto.setCsAdvancesConservationContent(null);
		}
		if(page.csOutlinePdfUploadTempFile != null){
			this.saveOutlinePdfFile(page.csOutlinePdfUploadTempFile, page.getHansokuUserDto().getCompanyCd(), page.selectOffice);
			contractSettingDto.setCsOutlinePdfUploadFlag(true);
			page.csOutlinePdfUploadTempFile = null;
		}
		if(page.csClausePdfUploadTempFile != null){
			this.saveClausePdfFile(page.csClausePdfUploadTempFile, page.getHansokuUserDto().getCompanyCd(), page.selectOffice);
			contractSettingDto.setCsClausePdfUploadFlag(true);
			page.csClausePdfUploadTempFile = null;
		}
		contractSettingDto.setUpdUser(page.getHansokuUserDto().getHaUserId());

		return this.contractSettingDao.update(contractSettingDto);
	}

	/**
	 * 契約書一括設定
	 * @param page
	 * @return
	 * @throws IOException
	 */
	public int allConfigurationContractSetting(Hmma090J1Page page) throws IOException{

		Integer tenpoGroupNo = page.getHansokuUserDto().getTenpoGroupNo();
		List<TenpoGroupMappingDto> tenpoList= this.tenpoGroupMappingDao.selectByTenpoGroupNo(tenpoGroupNo);

		int cnt = 0;
		boolean insertFlag;

		for(TenpoGroupMappingDto tgm : tenpoList){

			ContractSettingDto contractSettingDto = this.contractSettingDao.selectById(page.getHansokuUserDto().getCompanyCd(), tgm.getOfficeCd());

			if(contractSettingDto == null){
				contractSettingDto = new ContractSettingDto();
				insertFlag = true;
			}else{
				insertFlag = false;
			}

			if(insertFlag){
				contractSettingDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
				contractSettingDto.setOfficeCd(tgm.getOfficeCd());
			}
			contractSettingDto.setCsCorporateName(page.csCorporateName);
			contractSettingDto.setCsRepresentativeName(page.csRepresentativeName);
			contractSettingDto.setCsPostNo(page.csPostNo);
			contractSettingDto.setCsAddress(page.csAddress);
			contractSettingDto.setCsTel(page.csTel);
			contractSettingDto.setCsEntranceFeeFlag(page.csEntranceFeeFlag);
			contractSettingDto.setCsAdvancesConservationFlag(page.csAdvancesConservationFlag);
			if(page.csAdvancesConservationFlag){
				contractSettingDto.setCsAdvancesConservationContent(page.csAdvancesConservationContent);
			}else{
				contractSettingDto.setCsAdvancesConservationContent(null);
			}
			if(page.csOutlinePdfUploadTempFile != null){
				this.saveOutlinePdfFile(page.csOutlinePdfUploadTempFile, page.getHansokuUserDto().getCompanyCd(), tgm.getOfficeCd());
				contractSettingDto.setCsOutlinePdfUploadFlag(true);

			}else{
				contractSettingDto.setCsOutlinePdfUploadFlag(false);
			}
			if(page.csClausePdfUploadTempFile != null){
				this.saveClausePdfFile(page.csClausePdfUploadTempFile, page.getHansokuUserDto().getCompanyCd(), tgm.getOfficeCd());
				contractSettingDto.setCsClausePdfUploadFlag(true);
				
			}else{
				contractSettingDto.setCsClausePdfUploadFlag(false);
			}
			if(insertFlag){
				contractSettingDto.setRegUser(page.getHansokuUserDto().getHaUserId());
				contractSettingDto.setRegDate(GrDate.getSysTimestamp());
			}
			contractSettingDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			if(insertFlag)contractSettingDto.setTimestamp(GrDate.getSysTimestamp());

			if(insertFlag){
				cnt += this.contractSettingDao.insert(contractSettingDto);
			}else{
				cnt += this.contractSettingDao.update(contractSettingDto);
			}

		}

		page.csOutlinePdfUploadTempFile = null;
		page.csClausePdfUploadTempFile = null;

		return cnt;
	}

	/**
	 * 概要書PDF保存（一時保存ファイル→本保存）
	 * @param outlinePdfFile
	 * @param companyCd
	 * @param officeCd
	 * @throws IOException
	 */
	private void saveOutlinePdfFile(File outlinePdfFile, Integer companyCd, Integer officeCd) throws IOException{
		String path =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd.toString() + File.separator +
			HmConst.OFFICE_FOLDER_NAME + File.separator +
			officeCd.toString() + File.separator +
			HmConst.CONTRACT_PDF_FOLDER_NAME + File.separator +
			HmConst.OUTLINE_PDF_FILE_NAME;
		File destFile = new File(path);
		destFile.getParentFile().mkdirs();
		GrFile.copyFile(outlinePdfFile, destFile);
	}

	/**
	 * 約款PDF保存（一時保存ファイル→本保存）
	 * @param outlinePdfFile
	 * @param companyCd
	 * @param officeCd
	 * @throws IOException
	 */
	private void saveClausePdfFile(File clausePdfFile, Integer companyCd, Integer officeCd) throws IOException{
		String path =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd.toString() + File.separator +
			HmConst.OFFICE_FOLDER_NAME + File.separator +
			officeCd.toString() + File.separator +
			HmConst.CONTRACT_PDF_FOLDER_NAME + File.separator +
			HmConst.CLAUSE_PDF_FILE_NAME;
		File destFile = new File(path);
		destFile.getParentFile().mkdirs();
		GrFile.copyFile(clausePdfFile, destFile);
	}

	/**
	 * アップロードされたPDFを一時保存する
	 * @param csOutlinePdfUploadedFile
	 * @param companyCd
	 * @return
	 * @throws SRuntimeException
	 * @throws IOException
	 */
	public File uploadTempPdf(UploadedFile csOutlinePdfUploadedFile, Integer companyCd) throws SRuntimeException, IOException{
		//アップロード先パス（書き込み先）
		String wFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.CONTRACT_PDF_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator +
			GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" + companyCd.toString() + "_" + GrStr.getRandomStr() + File.separator +
			GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + ".pdf";
		//アップロード
		this.hmCommonLogic.uploadFile(csOutlinePdfUploadedFile, wFilePath);

		File wFile = new File(wFilePath);

		if(wFile.exists() && wFile.isFile()){
			return wFile;
		}else{
			return null;
		}
	}

	/**
	 * 概要書PDFファイルが存在するか？
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public boolean isOutlinePdfFileExists(Integer companyCd, Integer officeCd){
		try{
			return new File(this.getOutlinePdfFilePath(companyCd, officeCd)).exists();
		}catch(IOException e){
			return false;
		}
	}

	/**
	 * 概要書PDFファイルのパス取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 * @throws IOException
	 */
	public String getOutlinePdfFilePath(Integer companyCd, Integer officeCd) throws IOException{
		String path =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd.toString() + File.separator +
			HmConst.OFFICE_FOLDER_NAME + File.separator +
			officeCd.toString() + File.separator +
			HmConst.CONTRACT_PDF_FOLDER_NAME + File.separator +
			HmConst.OUTLINE_PDF_FILE_NAME;
		return path;
	}

	/**
	 * 約款PDFファイルが存在するか？
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public boolean isClausePdfFileExists(Integer companyCd, Integer officeCd){
		try{
			String path =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				companyCd.toString() + File.separator +
				HmConst.OFFICE_FOLDER_NAME + File.separator +
				officeCd.toString() + File.separator +
				HmConst.CONTRACT_PDF_FOLDER_NAME + File.separator +
				HmConst.CLAUSE_PDF_FILE_NAME;
			return new File(path).exists();
		}catch(IOException e){
			return false;
		}
	}

	/**
	 * プレビュー用の概要書面（2枚目）PDF作成
	 * @param companyCd
	 * @param basePdfPath
	 * @return
	 * @throws IOException
	 * @throws DocumentException
	 */
	public String createPdfOutlinePreview(Integer companyCd, String basePdfPath) throws IOException, DocumentException{

		//一時書き込み先
		String tempFolder = GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" + companyCd.toString() + "_" + GrStr.getRandomStr();
		String tempPath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.CONTRACT_PDF_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator +
			tempFolder + File.separator;

		GrFile.makeDirectory(tempPath);

		String pdfPath = this.contractPdfLogic.createPdfOutlinePreview(basePdfPath, tempPath);

		return HmConst.CONTRACT_PDF_FOLDER_NAME + "/" +
			HmConst.TEMP_FOLDER_NAME + "/" +
			tempFolder + "/" +
			GrFile.getFileName(pdfPath);

	}

}
