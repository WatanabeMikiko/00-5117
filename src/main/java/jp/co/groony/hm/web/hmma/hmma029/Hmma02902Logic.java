/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma029;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsWorkDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

/**
 * 商品移動情報指定ウィンドウ ロジック
 * @author kubota
 *
 */
public class Hmma02902Logic extends HmmaLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 商品DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 商品DAO
	 */
	public GoodsWorkDao goodsWorkDao;

	/**
	 * 店舗ｸﾞﾙｰﾌﾟDAO
	 */
	public TenpoGroupDao tenpoGroupDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 店販用商品DTO取得(過去の商品も対応)
	 * @param companyCd 	[必須]会社コード
	 * @param goodsId		[必須]商品コード
	 * @return　商品DTO
	 */
	public GoodsDto getGoodsSellDto( Integer companyCd, String goodsId ){
		//商品テーブル参照
		GoodsDto dto = this.goodsDao.selectById(companyCd, goodsId);

		if( null == dto ){
			//売上テーブルから取得
			dto = this.goodsDao.selectSalGdsById(companyCd, goodsId);
		}
		return dto;
	}

	/**
	 * 業務用商品DTO取得
	 * @param companyCd 	[必須]会社コード
	 * @param goodsId		[必須]商品コード
	 * @return　商品DTO
	 */
	public GoodsWorkDto getGoodsWorkDto( Integer companyCd, String goodsId ){
		//商品テーブル参照
		GoodsWorkDto dto = this.goodsWorkDao.selectById(companyCd, goodsId);

		return dto;
	}

	/**
	 * 移動先店舗ﾘｽﾄ取得
	 * 
	 * @param companyCd	会社ｺｰﾄﾞ
	 * @param huTenpoGroupNo	ﾕｰｻﾞ所属店舗ｸﾞﾙｰﾌﾟNo
	 * @param gTenpoGroupNo		商品所属店舗ｸﾞﾙｰﾌﾟNo
	 * @param selfTenpoGroupNo	自店舗ｸﾞﾙｰﾌﾟNo
	 * @return 移動先店舗ﾘｽﾄ
	 */
	public List<FormListDto> getOutShopListItems(Integer companyCd, Integer huTenpoGroupNo, Integer gTenpoGroupNo, Integer selfTenpoGroupNo) {

		List<FormListDto> formWorkList = new ArrayList<FormListDto>();
		List<TenpoGroupDto> huTgmList= this.tenpoGroupDao.selectTenpoGroupKbnOne(companyCd, huTenpoGroupNo);
		List<TenpoGroupDto> gTgmList= this.tenpoGroupDao.selectTenpoGroupKbnOne(companyCd, gTenpoGroupNo);

		if (huTgmList == null || gTgmList == null) {
			return formWorkList;			
		}

		FormListDto fldto = null;
		for (TenpoGroupDto huTgmDto: huTgmList) {
			if (huTgmDto.getTenpoGroupNo().equals(selfTenpoGroupNo)) {
				continue;
			}
			for (TenpoGroupDto gTgmDto: gTgmList) {
				if (huTgmDto.getCompanyCd().equals(gTgmDto.getCompanyCd()) && huTgmDto.getTenpoGroupNo().equals(gTgmDto.getTenpoGroupNo())) {
					fldto = new FormListDto(gTgmDto.getTenpoGroupNameDisp(), gTgmDto.getTenpoGroupNo().toString());
					formWorkList.add(fldto);
				}
			}
		}

		return formWorkList;
	}

}
