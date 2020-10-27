package jp.co.groony.hm.web.hmme.hmme001;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsOptionDao;
import jp.co.groony.hm.dto.EcSessionCartGoodsAmountDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsOptionDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmme.HmmeLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

/**
 *  ECサイト － 商品詳細 ロジック
 *
 * @author ikemoto
 *
 */
public class Hmme00104Logic extends HmmeLogic {

	/**
	 * 商品オプション DAO
	 */
	public GoodsOptionDao goodsOptionDao;

	/**
	 * 数量リストの取得
	 *
	 * @return
	 */
	public List<FormListDto> getAmountList() {

		List<FormListDto> list = new ArrayList<FormListDto>();

		for (int i = 1; i < 31; i++) {

			list.add(new FormListDto(new Integer(i).toString(), new Integer(i).toString()));
		}

		return list;
	}

	/**
	 * 商品グループの取得
	 *
	 * @param companyCd
	 * @param goodsGroup
	 * @return
	 */
	public GoodsGroupDto getGoodsGroupDto(Integer companyCd, String goodsGroup) {

		return goodsGroupDao.selectById(companyCd, goodsGroup);
	}

	/**
	 * 詳細画像リストの取得
	 */
	public List<String> getImageFileList(Integer companyCd, String goodsId) throws IOException {

		List<String> imageFileList = new ArrayList<String>();

		//商品画像
		String realDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
		String rootUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		String wFilePath =
				realDir + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				companyCd + File.separator +
				HmConst.GOODS_FOLDER_NAME + File.separator +
				goodsId + File.separator +
				HmConst.GOODS_IMG_FOLDER_NAME + File.separator + HmConst.GOODS_DETAIL_FOLDER_NAME;


		String imageFileUrl = wFilePath.replace(realDir + File.separator, rootUrl);
		imageFileUrl = imageFileUrl.replace(File.separator, "/");
		List<File> flist = GrFile.getFileListSortByName(wFilePath);
		for (File file : flist) {
			//ローカル環境でThumbs.dbが勝手にできる
			if (!"Thumbs.db".equals(file.getName())) {
				imageFileList.add(imageFileUrl + "/" + file.getName());
			}
		}

		return imageFileList;
	}


	/**
	 * 問い合わせメールアドレス
	 *
	 * @param officeCd
	 * @return
	 */
	public String getToMailAddress(Integer officeCd) {

		OfficeDto officeDto = officeDao.selectById(officeCd);

		if (officeDto != null) {
			return officeDto.getOfMail();
		} else {
			return "";
		}
	}

	/**
	 * 商品の在庫数を取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param buyGoodsDtoList
	 * @param sessionId
	 * @return
	 */
	public Integer getGoodsStock( Integer companyCd, Integer officeCd, String goodsId, List<BuyGoodsDto> buyGoodsDtoList, String sessionId) {

		Integer goodsStock = goodsDao.selectGoodsStock(companyCd, officeCd, goodsId);
		if (goodsStock == null) {
			return null;
		}

		//他人の買い物カゴに入っている商品数を引く
		goodsStock -= ecSessionCartGoodsAmountDao.selectAmountByOtherSessionId(companyCd, officeCd, goodsId, sessionId);

		//買い物カゴの数量から在庫数を減らす
		if (buyGoodsDtoList != null) {
			for (BuyGoodsDto buyGoodsDto : buyGoodsDtoList) {
				if (goodsId.equals(buyGoodsDto.getGdsGoodsId())) {
					goodsStock = goodsStock - buyGoodsDto.getAmount();
				}
			}
		}

		return goodsStock;
	}
	/**
	 * 商品オプション一覧取得
	 * @param companyCd
	 * @param gdsoptGoodsId
	 * @return
	 */
	public List<GoodsOptionDto> selectGoodsOption(final Integer companyCd, final String gdsoptGoodsId) {
		return goodsOptionDao.selectItemById(companyCd, gdsoptGoodsId);
	}

	/**
	 * 購入商品をDBに保存
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param amount
	 * @param sessionId
	 */
	public void setGooodsToSessionDBCart(Integer companyCd, Integer officeCd, String goodsId, Integer amount, String sessionId) {

		EcSessionCartGoodsAmountDto ecSessionCartGoodsAmountDto = ecSessionCartGoodsAmountDao.selectByKey(companyCd, officeCd, goodsId, sessionId);

		if (ecSessionCartGoodsAmountDto == null) {
			ecSessionCartGoodsAmountDto = new EcSessionCartGoodsAmountDto();
        	ecSessionCartGoodsAmountDto.setCompanyCd(companyCd);
        	ecSessionCartGoodsAmountDto.setOfficeCd(officeCd);
        	ecSessionCartGoodsAmountDto.setEcgaGoodsId(goodsId);
        	ecSessionCartGoodsAmountDto.setEcgaSessionId(sessionId);
        	ecSessionCartGoodsAmountDto.setEcgaAmount(amount);
        	ecSessionCartGoodsAmountDto.setRegDate(GrDate.getSysTimestamp());

        	ecSessionCartGoodsAmountDao.insert(ecSessionCartGoodsAmountDto);
		} else {

        	ecSessionCartGoodsAmountDto.setEcgaAmount(ecSessionCartGoodsAmountDto.getEcgaAmount() + amount);
        	ecSessionCartGoodsAmountDto.setRegDate(GrDate.getSysTimestamp());

        	ecSessionCartGoodsAmountDao.update(ecSessionCartGoodsAmountDto);
		}
	}
}
