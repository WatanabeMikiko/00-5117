package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.RankUpPatientRegistrationCardDao;
import jp.co.groony.hm.dao.RankUpPatientRegistrationCardGoodsDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.RankUpPatientRegistrationCardDto;
import jp.co.groony.hm.dto.RankUpPatientRegistrationCardGoodsDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrImage;
import jp.co.groony.util.GrStr;

public class Hmma090M15Logic extends Hmma090Logic {

	/**
	 * RankUpPatientRegistrationCardDao
	 */
	public RankUpPatientRegistrationCardDao rankUpPatientRegistrationCardDao;

	/**
	 * RankUpPatientRegistrationCardGoodsDao
	 */
	public RankUpPatientRegistrationCardGoodsDao rankUpPatientRegistrationCardGoodsDao;

	/**
	 * Setting goods name from goods list
	 * @param ruprDto
	 * @param sbGoodsName
	 */
	public void setGoodsNames(RankUpPatientRegistrationCardDto ruprDto,StringBuilder sbGoodsName) {

		for(GoodsDto goodsDto : ruprDto.getGoodsList()) {

			if(GrStr.isBlank(sbGoodsName.toString())) {
				sbGoodsName.append(goodsDto.getGdsGoodsName());
			}else {
				sbGoodsName.append(", ").append(goodsDto.getGdsGoodsName());
			}
		}
		ruprDto.setGoodsName(sbGoodsName.toString());
	}

	/**
	 * Get list of rankup registration cards
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	public List<RankUpPatientRegistrationCardDto> getRankupPatientRegistrationCardItems(Integer companyCd,List<Integer> tenpoList) {

			List<RankUpPatientRegistrationCardDto> ruprcList = rankUpPatientRegistrationCardDao.getRankupPatientRegistrationCardByTenpo(companyCd,tenpoList);


			if(ruprcList != null && ruprcList.size() > 0) {
				StringBuilder sbGoodsName = new StringBuilder("");
			for(RankUpPatientRegistrationCardDto ruprcDto: ruprcList) {

				ruprcDto.setGoodsList(rankUpPatientRegistrationCardGoodsDao.selectGoodsListByRuprcNo(ruprcDto.getCompanyCd(),ruprcDto.getRuprcNo()));

				this.setGoodsNames(ruprcDto,sbGoodsName);


				sbGoodsName = new StringBuilder("");
			}
		}
		return ruprcList;
	}

	/**
	 * Insert patient registration card and goods
	 * @param page
	 * @param hansokuUserDto
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public void doInsertRankupPatientRegistrationCard(Hmma090M15Page page,HansokuUserDto hansokuUserDto) throws IOException, InterruptedException {
		TenpoGroupDto tenpoGroupDto = page.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(page.insTenpoGroup));

		RankUpPatientRegistrationCardDto ruprDto = this.setRankUpPatientRegistrationCardDto(null, page, hansokuUserDto);
		ruprDto.setTenpoGroupNo(tenpoGroupDto.getTenpoGroupNo());
		ruprDto.setTenpoGroupNameDisp(tenpoGroupDto.getTenpoGroupName());
		/*
		 * increase disp order of all entries as in goods group (2420Page)
		 */
		this.rankUpPatientRegistrationCardDao.updatePriorityOrderAndAdd(ruprDto.getCompanyCd(),
				ruprDto.getRuprcPriority());

		this.rankUpPatientRegistrationCardDao.insert(ruprDto);

		this.insertRankupPatientRegistrationGoods(ruprDto, page);


	}

	/**
	 * Set rankup registration card dto
	 * @param ruprDto
	 * @param page
	 * @param hansokuUserDto
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	private RankUpPatientRegistrationCardDto setRankUpPatientRegistrationCardDto(RankUpPatientRegistrationCardDto ruprDto,
			Hmma090M15Page page,HansokuUserDto hansokuUserDto) throws IOException, InterruptedException {

		/*
		 * Setting new dto for insert
		 */
		if(ruprDto == null) {
			ruprDto = new RankUpPatientRegistrationCardDto();
			ruprDto.setRuprcNo(this.rankUpPatientRegistrationCardDao.getRuprcNextSeq());
			ruprDto.setCompanyCd(hansokuUserDto.getCompanyCd());
			ruprDto.setTimestamp(GrDate.getSysTimestamp());
			ruprDto.setUpdUser(hansokuUserDto.getHaUserId());
			ruprDto.setRegDate(GrDate.getSysTimestamp());
			ruprDto.setRegUser(hansokuUserDto.getHaUserId());
		}

		ruprDto.setRuprcImgUrl(page.templateImgeUrl);
		this.moveTemplateFromTemp(hansokuUserDto,ruprDto,page.tempDir);
		ruprDto.setRuprcPriority(page.priorityOrderForIns);

		return ruprDto;
	}

	/**
	 * Insert goods for each rankup patient registration card
	 * @param ruprDto
	 * @param page
	 */
	private void insertRankupPatientRegistrationGoods(RankUpPatientRegistrationCardDto ruprDto,Hmma090M15Page page) {

		RankUpPatientRegistrationCardGoodsDto ruprcgDto = null;

		if(page.goodsIdItems != null && page.goodsIdItems.size() > 0 ) {

			for(String goodsId : page.goodsIdItems) {

				ruprcgDto = new RankUpPatientRegistrationCardGoodsDto();
				ruprcgDto.setRuprcNo(ruprDto.getRuprcNo());
				ruprcgDto.setCompanyCd(ruprDto.getCompanyCd());
				ruprcgDto.setGoodsId(goodsId);
				ruprcgDto.setUpdDate(GrDate.getSysTimestamp());
				ruprcgDto.setUpdUser(ruprDto.getUpdUser());
				ruprcgDto.setRegDate(GrDate.getSysTimestamp());
				ruprcgDto.setRegUser(ruprDto.getRegUser());

				rankUpPatientRegistrationCardGoodsDao.insert(ruprcgDto);
			}

		}

	}

	/**
	 * Update goods of individual rankup patient registration
	 * @param ruprDto
	 */
	public void updateRankupPatientRegistrationGoods(RankUpPatientRegistrationCardDto ruprDto) {

		if(ruprDto != null && ruprDto.getGoodsList() != null && ruprDto.getGoodsList().size() > 0) {
			RankUpPatientRegistrationCardGoodsDto ruprcgDto = null;
			StringBuilder sbGoodsName = new StringBuilder("");
			for(GoodsDto goodsDto : ruprDto.getGoodsList()) {

				ruprcgDto = new RankUpPatientRegistrationCardGoodsDto();
				ruprcgDto.setRuprcNo(ruprDto.getRuprcNo());
				ruprcgDto.setCompanyCd(ruprDto.getCompanyCd());
				ruprcgDto.setGoodsId(goodsDto.getGdsGoodsId());
				ruprcgDto.setUpdDate(GrDate.getSysTimestamp());
				ruprcgDto.setUpdUser(ruprDto.getUpdUser());
				ruprcgDto.setRegDate(GrDate.getSysTimestamp());
				ruprcgDto.setRegUser(ruprDto.getRegUser());

				rankUpPatientRegistrationCardGoodsDao.insert(ruprcgDto);

				if(GrStr.isBlank(sbGoodsName.toString())) {
					sbGoodsName.append(goodsDto.getGdsGoodsName());
				}else {
					sbGoodsName.append(", ").append(goodsDto.getGdsGoodsName());
				}
			}
			ruprDto.setGoodsName(sbGoodsName.toString());
		}

	}

	/**
	 * Update individual rankup patient registration card data
	 * @param page
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public void  doUpdateRankupPatientRegistrationCards(Hmma090M15Page page) throws IOException, InterruptedException {

		for (RankUpPatientRegistrationCardDto ruprDto : page.rankUpPatientCardItems) {

			if(GrStr.isBlank(ruprDto.getRuprcImgUrl())){
				throw new SRuntimeException("デジタル診察券画像を選択してください。");
			}

			if(ruprDto.getGoodsList() == null || ruprDto.getGoodsList().size() == 0) {
				throw new SRuntimeException("ランクアップ対象チケットを選択してください。");
			}

			if(ruprDto.getRuprcPriority() == null || ruprDto.getRuprcPriority() <= 0) {
				throw new SRuntimeException("数字のみを入力してください");
			}

			RankUpPatientRegistrationCardDto checkDto = this.rankUpPatientRegistrationCardDao.selectById(ruprDto.getCompanyCd(),ruprDto.getRuprcNo());
			if(!checkDto.getRuprcPriority().equals(ruprDto.getRuprcPriority())) {
				this.rankUpPatientRegistrationCardDao.updatePriorityOrderAndAdd(ruprDto.getCompanyCd(), ruprDto.getRuprcPriority());
			}

			if(ruprDto.isEditFlag()) {
				this.moveTenpoImageFromTemp(page.getHansokuUserDto(), ruprDto,page.tempDir);
			}

			this.rankUpPatientRegistrationCardGoodsDao.deleteGoodsByRuprcNo(ruprDto.getCompanyCd(),
					ruprDto.getRuprcNo());
			this.rankUpPatientRegistrationCardDao.update(ruprDto);
			this.updateRankupPatientRegistrationGoods(ruprDto);
		}

		if(page.rankUpPatientCardDeleteItems != null && page.rankUpPatientCardDeleteItems.size() > 0 ) {
			for (RankUpPatientRegistrationCardDto ruprDto : page.rankUpPatientCardDeleteItems) {
				this.rankUpPatientRegistrationCardGoodsDao.deleteGoodsByRuprcNo(ruprDto.getCompanyCd(),
						ruprDto.getRuprcNo());
				this.rankUpPatientRegistrationCardDao.delete(ruprDto);
			}
			page.rankUpPatientCardDeleteItems.clear();

		}

		this.deleteTempImageDir(page.getHansokuUserDto());
	}

	/**
	 * Delete temp image
	 * @param huDto
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public void deleteTemplateImage(final HansokuUserDto huDto,String tempDir) throws IOException, InterruptedException{

		StringBuilder baseTempDir = new StringBuilder();
		baseTempDir.append(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) ).append( File.separator ).append(
				HmConst.COMPANY_FOLDER_NAME ).append( File.separator ).append( huDto.getCompanyCd() ).append( File.separator ).append(
				HmConst.LM_FOLDER_NAME ).append( File.separator ).append(
				HmConst.LM_PATIENT_REGISTRATION_CARD_FOLDER_NAME ).append( File.separator ).append(
				HmConst.TEMP_FOLDER_NAME).append(File.separator).append(tempDir).append(File.separator);

		GrFile.del(baseTempDir.toString());

	}

	/**
	 * Upload temp image
	 * @param uploadedFile
	 * @param huDto
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public String uploadTemplateImage(final UploadedFile uploadedFile, final HansokuUserDto huDto,String tempDir) throws IOException, InterruptedException{

		StringBuilder baseTempDir = new StringBuilder();
		baseTempDir.append( this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) ).append( File.separator ).append(
				HmConst.COMPANY_FOLDER_NAME ).append( File.separator ).append( huDto.getCompanyCd() ).append( File.separator ).append(
				HmConst.LM_FOLDER_NAME ).append( File.separator ).append(
				HmConst.LM_PATIENT_REGISTRATION_CARD_FOLDER_NAME ).append( File.separator ).append(
				HmConst.TEMP_FOLDER_NAME).append(File.separator).append(tempDir).append(File.separator);

		String randomFileName = GrStr.getRandomStr(5,5);

		randomFileName = setTempRankUpPatientRegistrationCardImg(uploadedFile,baseTempDir.toString(),randomFileName,null);

		return this.getImageFileUrl(huDto.getCompanyCd(),null,true,randomFileName,tempDir);
	}

	/**
	 * Upload image to temp folder
	 * @param uploadedFile
	 * @param dirPath
	 * @param randomFileName
	 * @param wFilePath
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	private String setTempRankUpPatientRegistrationCardImg(final UploadedFile uploadedFile, final String dirPath,String randomFileName,String wFilePath) throws IOException, InterruptedException{

		GrFile.del(dirPath);
		GrFile.makeDirectory(dirPath);

		randomFileName = randomFileName + "." + GrFile.getExtention(uploadedFile.getName());
		wFilePath = dirPath + File.separator + randomFileName;

		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);

		return randomFileName;
	}

	/**
	 * Get image url path after uploading images
	 * @param companyCd
	 * @param ruprcNo
	 * @param isTemp
	 * @param randomFileName
	 * @return
	 * @throws IOException
	 */
	public String getImageFileUrl(Integer companyCd,Integer ruprcNo,boolean isTemp,String randomFileName,String tempDir) throws IOException {

		StringBuilder fileUrl = new  StringBuilder();
		fileUrl.append(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) ).append(
				HmConst.COMPANY_FOLDER_NAME ).append( "/" ).append(
				companyCd ).append( "/" ).append( HmConst.LM_FOLDER_NAME ).append( "/" ).append(
				HmConst.LM_PATIENT_REGISTRATION_CARD_FOLDER_NAME ).append( "/" ).append(
				HmConst.TEMP_FOLDER_NAME).append("/").append(tempDir).append("/");

		/*
		 * Temp folder image url
		 */
		if(isTemp && ruprcNo == null) {
			fileUrl.append( randomFileName);

		} else if(!isTemp && ruprcNo != null) {
			/*
			 * Image url of destination folder
			 */
			fileUrl.append( ruprcNo ).append( "/" ).append( randomFileName);

		} else if(isTemp && ruprcNo != null ) {
			/*
			 * Temp image url for individual tenpo
			 */
			fileUrl.append( ruprcNo ).append( "/" ).append( randomFileName);
		}

		return fileUrl.toString();

	}

	/**
	 * Delete uploaded image of individual tenpo
	 * @param huDto
	 * @param ruprcDto
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public void deleteRankUpPatientImageUrl(final HansokuUserDto huDto,RankUpPatientRegistrationCardDto ruprcDto) throws IOException, InterruptedException {

		StringBuilder baseTempDir = new StringBuilder();
		baseTempDir.append(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) ).append( File.separator ).append(
				HmConst.COMPANY_FOLDER_NAME ).append( File.separator ).append( huDto.getCompanyCd() ).append( File.separator ).append(
				HmConst.LM_FOLDER_NAME ).append( File.separator ).append(
				HmConst.LM_PATIENT_REGISTRATION_CARD_FOLDER_NAME ).append( File.separator ).append(ruprcDto.getRuprcNo() ).append( File.separator) ;

		//GrFile.del(baseTempDir.toString());

		ruprcDto.setRuprcImgUrl(null);
		ruprcDto.setRuprcImgDisp(false);
		//ruprcDto.setEditFlag(true);
	}

	/**
	 * Move temp images to destination folder
	 * @param huDto
	 * @param ruprDto
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public void moveTemplateFromTemp(final HansokuUserDto huDto, RankUpPatientRegistrationCardDto ruprDto,String tempDir)
			throws IOException, InterruptedException {

		StringBuilder baseDir = new StringBuilder();
		baseDir.append(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY)).append(File.separator)
				.append(HmConst.COMPANY_FOLDER_NAME).append(File.separator).append(huDto.getCompanyCd())
				.append(File.separator).append(HmConst.LM_FOLDER_NAME).append(File.separator)
				.append(HmConst.LM_PATIENT_REGISTRATION_CARD_FOLDER_NAME).append(File.separator)
				.append(HmConst.LM_RANK_UP_FOLDER_NAME).append(File.separator);

		StringBuilder baseTempDir = new StringBuilder();
		baseTempDir.append(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY)).append(File.separator)
				.append(HmConst.COMPANY_FOLDER_NAME).append(File.separator).append(huDto.getCompanyCd())
				.append(File.separator).append(HmConst.LM_FOLDER_NAME).append(File.separator)
				.append(HmConst.LM_PATIENT_REGISTRATION_CARD_FOLDER_NAME).append(File.separator).append(HmConst.TEMP_FOLDER_NAME)
				.append(File.separator).append(tempDir).append(File.separator);

		baseDir.append(ruprDto.getRuprcNo()).append(File.separator);

		GrFile.del(baseDir.toString());

		GrFile.copyDirectory(baseTempDir.toString(), baseDir.toString());
		String replaceStr = HmConst.TEMP_FOLDER_NAME+"/"+tempDir;
		ruprDto.setRuprcImgUrl(ruprDto.getRuprcImgUrl().replace(replaceStr, HmConst.LM_RANK_UP_FOLDER_NAME+"/"+ruprDto.getRuprcNo()));
		ruprDto.setRuprcImgDisp(true);

	}

	/**
	 * Upload image for individual tenpo group
	 * @param uploadedFile
	 * @param huDto
	 * @param ruprDto
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public void uploadRankUpPatientRegistrationCardImgForEachTenpo(final UploadedFile uploadedFile,
			final HansokuUserDto huDto,RankUpPatientRegistrationCardDto ruprDto,String tempDir) throws IOException, InterruptedException{

			StringBuilder baseTempDir = new StringBuilder();
			baseTempDir.append(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) ).append( File.separator ).append(
					HmConst.COMPANY_FOLDER_NAME ).append( File.separator ).append( huDto.getCompanyCd() ).append( File.separator ).append(
					HmConst.LM_FOLDER_NAME ).append( File.separator ).append(
					HmConst.LM_PATIENT_REGISTRATION_CARD_FOLDER_NAME ).append( File.separator ).append(
					HmConst.TEMP_FOLDER_NAME).append(File.separator).append(tempDir).append(File.separator)
					.append(ruprDto.getRuprcNo() ).append( File.separator) ;

			String randomFileName = GrStr.getRandomStr(5,5);
			//アップロード先パス（書き込み先）
			String wFilePath = "";

			randomFileName = setTempRankUpPatientRegistrationCardImg(uploadedFile,baseTempDir.toString(),randomFileName,wFilePath);
			ruprDto.setCompanyCd(huDto.getCompanyCd());
			ruprDto.setRuprcImgUrl(this.getImageFileUrl(huDto.getCompanyCd(),ruprDto.getRuprcNo(),true,randomFileName,tempDir));
			ruprDto.setEditFlag(true);
			ruprDto.setRuprcImgDisp(true);

	}

	/**
	 * Delete image uploaded to temp folder
	 * @param huDto
	 * @throws IOException
	 */
	public void deleteTempImageDir(final HansokuUserDto huDto) throws IOException {

		StringBuilder baseTempDir = new StringBuilder();
		baseTempDir.append( this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) ).append( File.separator ).append(
			HmConst.COMPANY_FOLDER_NAME ).append( File.separator ).append( huDto.getCompanyCd() ).append( File.separator ).append(
			HmConst.LM_FOLDER_NAME ).append( File.separator ).append(
			HmConst.LM_PATIENT_REGISTRATION_CARD_FOLDER_NAME ).append( File.separator ).append(HmConst.TEMP_FOLDER_NAME ).append( File.separator)  ;

		GrFile.del(baseTempDir.toString());
	}


	public void moveTenpoImageFromTemp(final HansokuUserDto huDto, RankUpPatientRegistrationCardDto ruprDto,String tempDir)
			throws IOException, InterruptedException {

		StringBuilder baseDir = new StringBuilder();
		baseDir.append(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY)).append(File.separator)
				.append(HmConst.COMPANY_FOLDER_NAME).append(File.separator).append(huDto.getCompanyCd())
				.append(File.separator).append(HmConst.LM_FOLDER_NAME).append(File.separator)
				.append(HmConst.LM_PATIENT_REGISTRATION_CARD_FOLDER_NAME).append(File.separator)
				.append(HmConst.LM_RANK_UP_FOLDER_NAME).append(File.separator)
				.append(ruprDto.getRuprcNo()).append(File.separator);

		StringBuilder baseTempDir = new StringBuilder();
		baseTempDir.append(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY)).append(File.separator)
				.append(HmConst.COMPANY_FOLDER_NAME).append(File.separator).append(huDto.getCompanyCd())
				.append(File.separator).append(HmConst.LM_FOLDER_NAME).append(File.separator)
				.append(HmConst.LM_PATIENT_REGISTRATION_CARD_FOLDER_NAME).append(File.separator).append(HmConst.TEMP_FOLDER_NAME)
				.append(File.separator).append(tempDir).append(File.separator).append(ruprDto.getRuprcNo()).append(File.separator);



		GrFile.del(baseDir.toString());

		GrFile.copyDirectory(baseTempDir.toString(), baseDir.toString());
		String replaceStr = HmConst.TEMP_FOLDER_NAME + "/" + tempDir + "/" + ruprDto.getRuprcNo();
		ruprDto.setRuprcImgUrl(ruprDto.getRuprcImgUrl().replace(replaceStr, HmConst.LM_RANK_UP_FOLDER_NAME+"/"+ruprDto.getRuprcNo()));
		ruprDto.setRuprcImgDisp(true);

	}
}
