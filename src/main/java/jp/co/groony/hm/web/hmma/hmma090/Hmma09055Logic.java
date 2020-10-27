/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma090/Hmma09055Logic.java,v 1.1 2010/08/30 08:59:28 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/08/30 08:59:28 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.MarketingCouponDao;
import jp.co.groony.hm.dao.PosTermDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.MarketingCouponDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.util.UploadedFile;

/**
 * 新規会員用クーポンの追加ロジッククラス
 * @author kakuta
 */
public class Hmma09055Logic extends Hmma090Logic {

	/**
	 * マーケティングクーポンマスタTBL DAO
	 */
	public MarketingCouponDao marketingCouponDao;

	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 商品詳細TBL DAO
	 * @author shimajiri;2010/10/21
	 */
	public GoodsDetailsDao goodsDetailsDao;
	
	/**
	 * POS端末Dao
	 */
	public PosTermDao posTermDao;

	/**
	 * INSERTデータのクーポンマスタ番号
	 */
	private Integer insMcNo;

	/**
	 * クーポン新規登録
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int insertMc(final Hmma09055Page page) {

		int cnt = 0;	//登録結果件数

		//画面情報をテーブルDTOにセット
		final MarketingCouponDto dto = this.setTableDto(page);

		//登録
		cnt = this.marketingCouponDao.insert(dto);

		//INSERTデータのクーポンマスタ番号をメンバに設定
		this.insMcNo = new Integer(this.marketingCouponDao.getCurrvalMcCouponMastNoSeq());

		return cnt;
	}

	/**
	 *
	 * @author kakuta
	 * @param page
	 * @return
	 */
	public int updateMc(Hmma09055Page page) {

		int cnt = 0;	//登録結果件数

		//画面情報をテーブルDTOにセット
		final MarketingCouponDto dto = this.setTableDto(page);

		//更新
		cnt = this.marketingCouponDao.update(dto);

		//UPDATEデータのクーポンマスタ番号をメンバに設定
		this.insMcNo = dto.getMcCouponMastNo();

		return cnt;
	}

	/**
	 * クーポン内容の画像パスの変更
	 * @throws IOException
	 */
	public void updateMcTextHtml(final Hmma09055Page page) {

		this.marketingCouponDao.updateMcTextHtml(
				page.getHansokuUserDto().getCompanyCd(),
				page.insMcNo, page.mcTextHtml);
	}


	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return マーケティングクーポンマスタDTO
	 */
	private MarketingCouponDto setTableDto(final Hmma09055Page page) {

		MarketingCouponDto mcDto = new MarketingCouponDto();

		if (HmConst.MC_EDIT_MODE.equals(page.screenMode)) {
			mcDto = page.marketingCouponDto;
		}

		mcDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());		//会社コード
		mcDto.setTenpoGroupNo(page.getHansokuUserDto().getTenpoGroupNo());	//店舗グループNO
		mcDto.setMcTitle(page.mcTitle);										//タイトル
		mcDto.setMcCouponKbn(HmConst.MC_COUPON_KBN_KAIIN);					//クーポン区分
		mcDto.setMcLimitFlg(page.mcLimitFlg);								//適応期限有無
		if (page.mcLimitFlg) mcDto.setMcLimitDate(page.mcLimitDate);		//適応期限
		mcDto.setMcWariSyu(page.mcWariSyu);									//割引種別
		if (HmConst.MC_WARI_SYU_GOODS.equals(page.mcWariSyu)) {				//商品ID
			mcDto.setMcGoodsId(page.mcGoodsId);
		} else {
			mcDto.setMcGoodsId(null);
		}
		mcDto.setMcDiscountKbn(page.mcDiscountKbn);							//割引区分
		if (HmConst.MC_DISCOUNT_KBN_YEN.equals(page.mcDiscountKbn)) {		//割引円
			mcDto.setMcDiscountPrice(page.mcDiscountPrice);
		} else {
			mcDto.setMcDiscountPrice(null);
		}
		if (HmConst.MC_DISCOUNT_KBN_PERCENT.equals(page.mcDiscountKbn))	{	//割引％引き
			mcDto.setMcDiscountPercent(page.mcDiscountPercent);
		} else {
			mcDto.setMcDiscountPercent(null);
		}
		mcDto.setMcNote(page.mcNote);										//レジ表示コメント
		mcDto.setMcTextHtml(page.mcTextHtml);								//クーポン内容（新規会員用）
		mcDto.setMcActive(true);											//有効

		if (HmConst.MC_INPUT_MODE.equals(page.screenMode)) {
			mcDto.setRegUser(page.getHansokuUserDto().getHaUserId());		//登録ユーザ
			mcDto.setRegDate(GrDate.getSysTimestamp());						//登録日付
			mcDto.setTimestamp(GrDate.getSysTimestamp());					//更新日付
		}
		mcDto.setUpdUser(page.getHansokuUserDto().getHaUserId());			//更新ユーザ

		return mcDto;
	}

	/**
	 * クーポンマスタ番号の取得
	 * @throws IOException、SRuntimeException
	 */
	public Integer getInsMcNo() {
		return insMcNo;
	}

	/**
	 * メール使用画像の一時フォルダを正規フォルダに移動する
	 * @throws IOException、SRuntimeException
	 */
	public void moveMcTmp(final Hmma09055Page page) throws IOException{

		//テンポラリフォルダ再作成
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			page.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.MC_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + page.mcTempDir + File.separator +
			HmConst.MC_HTML_IMG_FOLDER_NAME + File.separator;

		//マーケティングクーポンフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			page.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.MC_FOLDER_NAME + File.separator +
			page.insMcNo + File.separator +
			HmConst.MC_HTML_IMG_FOLDER_NAME + File.separator;

		//フォルダ移動
		GrFile.moveDirectory(srcDir, destDir);
		//一時フォルダの削除
		GrFile.del(srcDir);
	}

	/**
	 * 商品取得
	 * @param
	 * @return
	 */
	public GoodsDto selectGoods(final Integer companyCd, final String goodsId){

		return this.goodsDao.selectById2(companyCd, goodsId);
	}

	/**
	 * 画像テンポラリフォルダに画像をアップロードする（新規会員用クーポン用）
	 * @throws IOException、SRuntimeException
	 */
	public String uploadHtmlImage2Mgctmp(final UploadedFile uploadedFile, final String tempDir,
			final HansokuUserDto huDto, Integer expandRate) throws IOException, InterruptedException {

		//テンポラリフォルダ再作成
		String enqtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.MC_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.MC_HTML_IMG_FOLDER_NAME + File.separator ;

		GrFile.makeDirectory(enqtmpDir);

		String randomFileName = GrStr.getRandomStr(5,5);

		randomFileName = randomFileName + "." + GrFile.getExtention(uploadedFile.getName());

		//アップロード先パス（書き込み先）
		String wFilePath = enqtmpDir + File.separator + randomFileName;
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);

		//伸縮率
    	if (expandRate != null) {
    		this.hmCommonLogic.RescalerByDrawImage(wFilePath, expandRate, HmConst.RESCALER_JPG);
    	}

		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.MC_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.MC_HTML_IMG_FOLDER_NAME + File.separator  + randomFileName;

	}

//	/**
//	 * 画像の伸縮
//	 *
//	 * @param wFilePath
//	 * @param scale
//	 * @throws IOException
//	 */
//	public void RescalerByDrawImage(String wFilePath, int scale) throws IOException, InterruptedException {
//		int width = 1;
//		int height = 1;
//
//		File orgImageFile = new File( wFilePath );
//		BufferedImage orgImage = ImageIO.read(orgImageFile);
//
//		width = (int)(orgImage.getWidth()*((double)scale/100));
//		height = (int)(orgImage.getHeight()*((double)scale/100));
//
//		BufferedImage resizeImage = new BufferedImage(width, height, orgImage.getType());
//
//		resizeImage.getGraphics().drawImage(
//                  orgImage.getScaledInstance(width, height, Image.SCALE_AREA_AVERAGING),
//                    0, 0, width, height, null);
//
//		ImageOutputStream imageStream = ImageIO.createImageOutputStream(new File(wFilePath));
//		ImageWriter writer = null;
//		Iterator it = (Iterator) ImageIO.getImageWritersByFormatName("jpg");
//		writer = (ImageWriter) it.next();
//		writer.setOutput(imageStream);
//		JPEGImageWriteParam jpgWriter = new JPEGImageWriteParam(Locale.getDefault());
//		jpgWriter.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
//		jpgWriter.setCompressionQuality(1f);
//		writer.write(null, new IIOImage(resizeImage, null, null), jpgWriter);
//		imageStream.flush();
//		writer.dispose();
//		imageStream.close();
//
//    }

	/**
	 * 会計時に金額入力の商品がないか判断
	 * @author shimajiri;2010/10/21
	 * @param page
	 * @return
	 */
	public boolean salseInputFlg(Hmma09055Page page){

		if( page.mcWariSyu.equals( "1" ) ){
			List<GoodsDetailsDto> list = new ArrayList<GoodsDetailsDto>();
			list = this.goodsDetailsDao.selectByComCdGoodsId(page.mcGoodsId, page.getHansokuUserDto().getCompanyCd());
			for(GoodsDetailsDto dto:list){
				if(true == dto.isGddPriceInputFlg()){
					return true;
				}
			}
		}
		return false;
	}

	/**
	 * POS端末テーブル(pos_term)から下記の条件に当てはまるレコード件数を取得する。
	 * 会社コード(company_cd) ：引数の会社コード
	 * 店舗コート(office_cd)  ：引数の店舗コート
	 * 機種区分(pot_model_kbn)：「1」(SG 101 - 103)
	 * 
	 * @return n > 0：true、以外：false
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コート
	 */
	public boolean isMcNoteDispFlag(Integer companyCd, Integer officeCd) {
		int cnt = this.posTermDao.selectPotModelKbnCount(companyCd, officeCd, HmConst.MODEL_KBN_WINDOWS);
		if (cnt > 0) return true;
		return false;
	}
}
