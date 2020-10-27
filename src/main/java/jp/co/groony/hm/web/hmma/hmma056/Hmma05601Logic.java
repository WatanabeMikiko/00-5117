/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma056;

import java.io.File;
import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.BbsFavoriteThreadDao;
import jp.co.groony.hm.dao.BbsThreadDao;
import jp.co.groony.hm.dao.BbsWriteDataDao;
import jp.co.groony.hm.dto.BbsFavoriteThreadDto;
import jp.co.groony.hm.dto.BbsThreadDto;
import jp.co.groony.hm.dto.BbsWriteDataDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;



/**
 * 掲示板スレッドロジック
 * @author hamada
 *
 */
public class Hmma05601Logic extends Hmma056Logic {
	
/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 掲示板スレッドTBL DAO
	 */
	public BbsThreadDao bbsThreadDao;
	
	
	/**
	 * レス内容TBL DAO
	 */
	public BbsWriteDataDao bbsWriteDataDao;
	
	
	/**
	 * お気に入りスレッドTBL DAO
	 */
	public BbsFavoriteThreadDao bbsFavoriteThreadDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * スレッド情報取得
	 */
	public BbsThreadDto getThreadTitleInfo(final Hmma05601Page page) throws SRuntimeException{ 
		BbsThreadDto dto = new BbsThreadDto();
		
		dto = this.bbsThreadDao.selectById( page.getHansokuUserDto().getCompanyCd(), page.selectedCateogryCd, page.selectedThreadCd);
		return dto;
	}
	
	/**
	 * レス一覧取得
	 * @param page
	 * @return
	 * @throws SRuntimeException
	 */
	public List<BbsWriteDataDto> getThreadWriteData(final Hmma05601Page page) throws SRuntimeException{
		return this.bbsWriteDataDao.selectAllDisplayFormat( page.getHansokuUserDto().getCompanyCd(), page.selectedCateogryCd, page.selectedThreadCd);		
	}
	
	/**
	 * レス新規登録
	 * @param  ページクラス
	 */
	public void insertResInfo(final Hmma05601Page page) throws SRuntimeException{
		
		//画面情報をテーブルDTOにセット
		final BbsWriteDataDto dto = setInfoWriteDataDto(page,0);
		
		//登録
		this.bbsWriteDataDao.insert(dto);
		
		this.updateThreadLastedWriteDate(page);		
	}
	
	/**
	 * 画面情報をレスDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private BbsWriteDataDto setInfoWriteDataDto(final Hmma05601Page page, Integer intMode){
		BbsWriteDataDto bbsWriteDataDto = new BbsWriteDataDto();
		if (intMode == 0) {
			//登録
			bbsWriteDataDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd() );
			bbsWriteDataDto.setBbsCategoryCd(page.selectedCateogryCd);
			bbsWriteDataDto.setBbsThreadCd(page.selectedThreadCd);
			bbsWriteDataDto.setBbsWriteDataCd(this.getThreadMaxCode(page.getHansokuUserDto().getCompanyCd(),page.selectedCateogryCd,page.selectedThreadCd));
			bbsWriteDataDto.setHaUserId(page.getHansokuUserDto().getHaUserId());
			bbsWriteDataDto.setHaUserName(page.getHansokuUserDto().getHaUserName());
			bbsWriteDataDto.setBbsWriteText(page.resText);
			bbsWriteDataDto.setBbsUploadImgPath( page.imagePath);
			bbsWriteDataDto.setBbsWriteDelFlg(false);
			bbsWriteDataDto.setRegUser( page.getHansokuUserDto().getHaUserId() );	
			bbsWriteDataDto.setRegDate( GrDate.getSysTimestamp() );					
			bbsWriteDataDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );	
			bbsWriteDataDto.setTimestamp( GrDate.getSysTimestamp() );						
		} else if (intMode == 1) {
			//更新
			bbsWriteDataDto = this.bbsWriteDataDao.selectById(page.getHansokuUserDto().getCompanyCd()
															, page.selectedCateogryCd
															, page.selectedThreadCd
															, page.selectedResCd );
			bbsWriteDataDto.setBbsWriteText(page.resText);
			bbsWriteDataDto.setBbsUploadImgPath(page.imagePath);
			bbsWriteDataDto.setBbsWriteDelFlg(false);
		} else if (intMode == 2) {
			//削除 カテゴリテーブル
			bbsWriteDataDto = this.bbsWriteDataDao.selectById(page.getHansokuUserDto().getCompanyCd()
															, page.selectedCateogryCd
															, page.selectedThreadCd
															, page.selectedResCd );
			bbsWriteDataDto.setBbsWriteDelFlg(true);
		}
		
		return bbsWriteDataDto;
	}	

	
	/**
	 * スレッドごとの最大カテゴリ番号取得
	 * @param companyCd
	 * @return
	 */
	private Long getThreadMaxCode(Integer companyCd, Long categoryCd, Long threadCd) {
		Long lngVar = 0l;
		//会社コードによる最大カテゴリ番号取得
		lngVar = this.bbsWriteDataDao.selectMaxNo(companyCd,categoryCd,threadCd);
		if (lngVar == null) {
			lngVar = 1l;
		} else {
			lngVar++;
		}
		return lngVar;
	}	
	
	/**
	 * 書き込み可能チェック 100以上のレスはつけれない
	 * @param companyCd
	 * @param categoryCd
	 * @param threadCd
	 * @return
	 */
	public boolean chkMaxResCount(Integer companyCd, Long categoryCd, Long threadCd) {
		Long lngChk = 0l;
		lngChk = this.getThreadMaxCode(companyCd, categoryCd, threadCd);		
		if (lngChk > 100) {
			return true;
		} else {
			return false;
		}
		
	}
	
	
	/**
	 * 編集
	 * @param page
	 */
	public void updateResInfo(final Hmma05601Page page) {

		//画面情報をテーブルDTOにセット
		final BbsWriteDataDto dto = setInfoWriteDataDto(page,1);
		
		//更新
		this.bbsWriteDataDao.update(dto);
		
	}
	
	/**
	 * 削除
	 * @param page
	 */
	public void deleteResInfo(final Hmma05601Page page) {
		
		//画面情報をテーブルDTOにセット
		final BbsWriteDataDto dto = setInfoWriteDataDto(page,2); 
		
		//削除
		this.bbsWriteDataDao.update(dto);
	}
	
	
	/**
	 * お気に入り情報取得
	 */
	public BbsFavoriteThreadDto getFavoriteInfo(final Hmma05601Page page) throws SRuntimeException{ 
		BbsFavoriteThreadDto dto = new BbsFavoriteThreadDto();
		
		dto = this.bbsFavoriteThreadDao.selectById( page.getHansokuUserDto().getCompanyCd()
												   ,page.loginUserId
												   ,page.selectedCateogryCd
												   ,page.selectedThreadCd);
		return dto;
	}	
	
	
	/**
	 * スレッドお気に入り追加
	 * @param page
	 */
	public void insertFavoriteInfo(final Hmma05601Page page) {
		//画面情報をテーブルDTOにセット
		final BbsFavoriteThreadDto dto = setInfoFavorite(page,0);
		
		//登録
		this.bbsFavoriteThreadDao.insert(dto);
				
	}
	
	/**
	 * スレッドお気に入り削除
	 * @param page
	 */
	public void deleteFavoriteInfo(final Hmma05601Page page) {
		//画面情報をテーブルDTOにセット
		final BbsFavoriteThreadDto dto = setInfoFavorite(page,1);
		
		//登録
		this.bbsFavoriteThreadDao.delete(dto);
		
	}
	
	/**
	 * 画面情報をDTOに設定
	 * @param page
	 * @param intMode
	 * @return
	 */
	public BbsFavoriteThreadDto setInfoFavorite(final Hmma05601Page page, Integer intMode) {
		BbsFavoriteThreadDto bbsFavoriteThreadDto = new BbsFavoriteThreadDto();
		if (intMode == 0) {
			bbsFavoriteThreadDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			bbsFavoriteThreadDto.setHaUserId(page.loginUserId);
			bbsFavoriteThreadDto.setBbsCategoryCd(page.selectedCateogryCd);
			bbsFavoriteThreadDto.setBbsThreadCd(page.selectedThreadCd);
			bbsFavoriteThreadDto.setRegUser( page.getHansokuUserDto().getHaUserId() );	
			bbsFavoriteThreadDto.setRegDate( GrDate.getSysTimestamp() );					
			bbsFavoriteThreadDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );	
			bbsFavoriteThreadDto.setTimestamp( GrDate.getSysTimestamp() );						
		} else if (intMode == 1) {
			//削除 カテゴリテーブル
			bbsFavoriteThreadDto = this.bbsFavoriteThreadDao.selectById(page.getHansokuUserDto().getCompanyCd()
																		,page.loginUserId
																		,page.selectedCateogryCd
																		,page.selectedThreadCd );
		}	
		return bbsFavoriteThreadDto;
	}
	
	public void updateThreadLastedWriteDate(final Hmma05601Page page) {
		BbsThreadDto bbsThreadDto = new BbsThreadDto();
		bbsThreadDto = this.bbsThreadDao.selectById(page.getHansokuUserDto().getCompanyCd() , page.selectedCateogryCd, page.selectedThreadCd);
		bbsThreadDto.setBbsLatestResDate(GrDate.getSysTimestamp());
		// 更新
		this.bbsThreadDao.update(bbsThreadDto);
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
			HmConst.GADGET_CD_BBS + File.separator +
			HmConst.GADGET_CD_BBS + "_" + huDto.getHaUserId() + File.separator + idx;

		GrFile.del(smgtmpDir);
		GrFile.makeDirectory(smgtmpDir);

		//アップロード先パス（書き込み先）
		String wFilePath = smgtmpDir + File.separator + GrFile.getFileName(uploadedFile.getName());
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);
		
	}	
	
	/**
	 * メルマガクーポン画像テンポラリフォルダに画像をアップロードする 
	 * @throws IOException、SRuntimeException
	 */
	public String uploadHtmlImage2Smgtmp(final UploadedFile uploadedFile, final String tempDir,
			final HansokuUserDto huDto, Integer expandRate) throws IOException, InterruptedException {
		
		//バリデーション ※エラーであればSRuntimeExceptionを発生させます
//		this.hmCommonLogic.validateUploadImg(uploadedFile);
		
		//配信メルマガ添付画像テンポラリフォルダ再作成
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.GADGET_CD_BBS + File.separator + 
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator + 
			HmConst.GADGET_CD_BBS + File.separator ;

		GrFile.makeDirectory(smgtmpDir);

		//アップロード先パス（書き込み先）
		String wFilePath = smgtmpDir + File.separator + GrFile.getFileName(uploadedFile.getName());
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);
		
		//伸縮率
    	if (expandRate != null) { 
    		this.hmCommonLogic.RescalerByDrawImage(wFilePath, expandRate, HmConst.RESCALER_PNG);
    	}
    			
		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) + 
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.GADGET_CD_BBS + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator + 
			HmConst.GADGET_CD_BBS + File.separator  + GrFile.getFileName(uploadedFile.getName());
		
	}	
	
	/**
	 * アップロードした画像を作業フォルダにコピー
	 * @throws IOException,SRuntimeException
	 */
	public void copySmgImage2Smgtmp(final Long categoryCd
									, final Long threadCd 
									, final HansokuUserDto huDto) throws IOException{
		String td =	this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
					File.separator +
					HmConst.COMPANY_FOLDER_NAME + 
					File.separator +
					huDto.getCompanyCd() + 
					File.separator +
					HmConst.USER_FOLDER_NAME + 
					File.separator +
					huDto.getHaUserId() + 
					File.separator +
					HmConst.BBS_DATA_TEMP_FOLDER_NAME +
					File.separator +
					categoryCd +
					File.separator +
					threadCd;				

		
		String smgtmpImage = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
					File.separator +
					HmConst.COMPANY_FOLDER_NAME + 
					File.separator +
					huDto.getCompanyCd() + 
					File.separator +
					HmConst.USER_FOLDER_NAME + 
					File.separator +
					huDto.getHaUserId() + 
					File.separator +
					HmConst.BBS_DATA_TEMP_FOLDER_NAME +
					File.separator +
					HmConst.BBS_DATA_TEMP_FOLDER_NAME + "_" + huDto.getHaUserId();				

		
		GrFile.del(smgtmpImage);
		GrFile.makeDirectory(smgtmpImage);
    		
		//コピー
		GrFile.copyDirectory(td, smgtmpImage);
    		
	}
	
	/**
	 * 
	 * @author shimajiri;2010/08/21
	 * @param companyCd
	 * @param bbsCategoryCd
	 * @param threadCd
	 */
	public void delThread(Integer companyCd,long bbsCategoryCd,long threadCd){
		this.bbsThreadDao.deleteById(companyCd, bbsCategoryCd, threadCd);
	}
	
}
