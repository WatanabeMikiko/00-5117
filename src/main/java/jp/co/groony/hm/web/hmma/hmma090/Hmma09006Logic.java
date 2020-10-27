package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.NewReservationFormDao;
import jp.co.groony.hm.dao.NewReservationFormGoodsDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.NewReservationFormDto;
import jp.co.groony.hm.dto.NewReservationFormGoodsDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrImage;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.util.UploadedFile;

/**
 * 新規予約フォーム
 * 商品選択
 *
 * @author ikemoto
 */
public class Hmma09006Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 商品DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 新規予約フォーム DAO
	 */
	public NewReservationFormDao newReservationFormDao;

	/**
	 * 新規予約フォーム 商品DAO
	 */
	public NewReservationFormGoodsDao newReservationFormGoodsDao;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 新規予約フォームの取得
	 *
	 * @param companyCd
	 * @param formNo
	 * @return
	 */
	public NewReservationFormDto getNewReservationFormDto(Integer companyCd, Integer formNo) {
		return this.newReservationFormDao.selectById(companyCd, formNo);
	}
	/**
	 * 登録済商品リストを取得する
	 * @param companyCd
	 * @param formNo
	 * @return
	 */
	public List<GoodsDto> getFormGoodsList(Integer companyCd, Integer formNo){
		return this.newReservationFormGoodsDao.selectGoodsByFormNo(companyCd, formNo);
	}

	/**
	 * 商品グループ取得
	 * @param companyCd
	 * @return
	 */
	public List<GoodsGroupDto> getGoodsGroupList(Integer companyCd){
		return this.goodsGroupDao.selectBySalesKbn(companyCd, HmConst.GOODS_SALES_KBN_TECH, HmConst.GDS_TICKET_KBN_NOT_TICKET);
	}

	/**
	 * 商品取得
	 * @param companyCd
	 * @param goodsGroup
	 * @param selectedGoodsList
	 * @return
	 */
	public List<GoodsDto> getGoodsList(Integer companyCd, String goodsGroup, List<GoodsDto> selectedGoodsList){

		List<GoodsDto> goodsList = this.goodsDao.selectByGoodsGroupSalesKbn(companyCd, goodsGroup, HmConst.GOODS_SALES_KBN_TECH, HmConst.GDS_TICKET_KBN_NOT_TICKET);

		//選択済み商品を探して選択済みにする
		for(GoodsDto goods : goodsList){
			//削除フラグを選択済みフラグとして代用する
			goods.setDelflg(false);
			//選択済みの商品があればdelflgをtrueにする
			for(GoodsDto selectedGoods : selectedGoodsList){
				if(goods.getGdsGoodsId().equals(selectedGoods.getGdsGoodsId())){
					goods.setDelflg(true);
					break;
				}
			}
		}

		return goodsList;
	}

	/**
	 * 商品の更新
	 * @param companyCd
	 * @param formNo
	 * @param formTitle
	 * @param tempDir
	 * @param imgfileName
	 * @param selectedGoodsList
	 * @param haUserId
	 * @return フォーム番号
	 * @throws IOException
	 */
	public Integer update(Integer companyCd, Integer formNo, String formTitle, String tempDir, String imgfileName, List<GoodsDto> selectedGoodsList, String haUserId,
			String agreementTitle, String agreementText, String agreementUrl) throws IOException{


		Timestamp timestamp = GrDate.getSysTimestamp();

		//新規ならば予約フォームを登録
		if (formNo == null) {

			NewReservationFormDto newReservationFormDto = new NewReservationFormDto();

			newReservationFormDto.setCompanyCd(companyCd);
			newReservationFormDto.setFormTitle(formTitle);
			newReservationFormDto.setFormTitleImage(imgfileName);
			newReservationFormDto.setAgreementTitle(agreementTitle);
			newReservationFormDto.setAgreementText(agreementText);
			newReservationFormDto.setAgreementUrl(agreementUrl);

			newReservationFormDto.setRegUser(haUserId);
			newReservationFormDto.setRegDate(timestamp);
			newReservationFormDto.setUpdUser(haUserId);
			newReservationFormDto.setTimestamp(timestamp);

			this.newReservationFormDao.insert(newReservationFormDto);
			formNo = this.newReservationFormDao.getCurrvalFormNoSeq();

		} else {
		//更新

			NewReservationFormDto newReservationFormDto = this.newReservationFormDao.selectById(companyCd, formNo);
			if (newReservationFormDto == null) {
				return null;
			}

			newReservationFormDto.setFormTitle(formTitle);
			newReservationFormDto.setFormTitleImage(imgfileName);
			newReservationFormDto.setAgreementTitle(agreementTitle);
			newReservationFormDto.setAgreementText(agreementText);
			newReservationFormDto.setAgreementUrl(agreementUrl);

			newReservationFormDto.setUpdUser(haUserId);
			//newReservationFormDto.setTimestamp(timestamp);
			this.newReservationFormDao.update(newReservationFormDto);
		}

		//フォームタイトル画像
		if (!GrStr.isBlank(imgfileName)) {

    		//一時フォルダから本番フォルダへHTML画像を移動
    		//テンポラリフォルダ
    		String srcDir =
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_NEW_FORM_FOLDER_NAME + File.separator +
    			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator;

    		//本番フォルダ
    		String destDir =
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_NEW_FORM_FOLDER_NAME + File.separator +
    			formNo + File.separator;

    		GrFile.del(destDir);
    		GrFile.makeDirectory(destDir);
    		GrFile.moveFile(srcDir+imgfileName, destDir+imgfileName);

    		//一時フォルダの削除
    		GrFile.del(srcDir);

		} else {

    		//本番フォルダ
    		String destDir =
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_NEW_FORM_FOLDER_NAME + File.separator +
    			formNo + File.separator;

    		GrFile.del(destDir);
		}

		if (formNo != null) {
			//更新ならば、登録済商品を削除
			this.newReservationFormGoodsDao.deleteByFormNo(companyCd ,formNo);
		}

		//商品がない場合終了する
		if(selectedGoodsList == null || selectedGoodsList.size() == 0) return -1;

		//選択済み商品リスト
		List<NewReservationFormGoodsDto> newReservationFormGoodsDtoList = new ArrayList<NewReservationFormGoodsDto>();
		NewReservationFormGoodsDto newReservationFormGoodsDto = null;
		for(GoodsDto goods : selectedGoodsList){

			newReservationFormGoodsDto = new NewReservationFormGoodsDto();
			//会社コード
			newReservationFormGoodsDto.setCompanyCd(companyCd);
			//フォーム番号
			newReservationFormGoodsDto.setFormNo(formNo);
			//対応不可能商品ID
			newReservationFormGoodsDto.setGoodsId(goods.getGdsGoodsId());
			//登録ユーザ
			newReservationFormGoodsDto.setRegUser(haUserId);
			//登録日付
			newReservationFormGoodsDto.setRegDate(GrDate.getSysTimestamp());
			//更新ユーザ
			newReservationFormGoodsDto.setUpdUser(haUserId);
			//更新日付
			newReservationFormGoodsDto.setTimestamp(GrDate.getSysTimestamp());

			newReservationFormGoodsDtoList.add(newReservationFormGoodsDto);

		}

		this.newReservationFormGoodsDao.insertBatch(newReservationFormGoodsDtoList);

		return formNo;
	}

	/**
	 * タイトル画像をアップロードする
	 *
	 * @param uploadedFile
	 * @param tempDir
	 * @param huDto
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public String uploadTitleImage(final UploadedFile uploadedFile, final String tempDir, final Integer companyCd) throws IOException, InterruptedException{

		//テンポラリフォルダ作成
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_NEW_FORM_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator;

		GrFile.del(smgtmpDir);
		GrFile.makeDirectory(smgtmpDir);

		String randomFileName = GrStr.getRandomStr(5,5);

		randomFileName = randomFileName + "." + GrFile.getExtention(uploadedFile.getName());

		//アップロード先パス（書き込み先）
		String wFilePath = smgtmpDir + File.separator + randomFileName;
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);
		GrImage.fix_size(750, wFilePath);

		String fileUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.COMPANY_FOLDER_NAME + "/" +
			companyCd + "/" + HmConst.LM_FOLDER_NAME + "/" + HmConst.LM_NEW_FORM_FOLDER_NAME + "/" +
			HmConst.TEMP_FOLDER_NAME + "/" + tempDir + "/" + randomFileName;

		return fileUrl;
	}

	/**
	 * タイトル画像の削除
	 *
	 * @param tempDir
	 * @param huDto
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public void deleteTitleImage(final String tempDir, final Integer companyCd) throws IOException, InterruptedException{

		if (GrStr.isBlank(tempDir)) {
			return;
		}
		//テンポラリフォルダ削除
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_NEW_FORM_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator;

		GrFile.del(smgtmpDir);
	}

	/**
	 * タイトル画像をテンポラリフォルダにコピー
	 * @param companyCd
	 * @param formNo
	 * @param tempDir
	 * @param imgFileName
	 * @return
	 * @throws IOException
	 */
	public String copyImageTemp(Integer companyCd, Integer formNo, String tempDir, String imgFileName) throws IOException {

		//一時フォルダから本番フォルダへHTML画像を移動
		//テンポラリフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_NEW_FORM_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator;

		//本番フォルダ
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_NEW_FORM_FOLDER_NAME + File.separator +
			formNo + File.separator;

		GrFile.copyDirectory(srcDir, destDir);

		//画像URL
		String fileUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.COMPANY_FOLDER_NAME + "/" +
			companyCd + "/" + HmConst.LM_FOLDER_NAME + "/" + HmConst.LM_NEW_FORM_FOLDER_NAME + "/" +
			HmConst.TEMP_FOLDER_NAME + "/" + tempDir + "/" + imgFileName;

		return fileUrl;

	}


	/**
	 * テンポラリフォルダを削除
	 * @param companyCd
	 * @param tempDir
	 * @return
	 * @throws IOException
	 */
	public void delImageTemp(Integer companyCd, String tempDir) throws IOException {

		if (GrStr.isBlank(tempDir)) {
			return;
		}

		//一時フォルダから本番フォルダへHTML画像を移動
		//テンポラリフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_NEW_FORM_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator;

		GrFile.del(destDir);
	}

}
