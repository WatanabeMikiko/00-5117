/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.SalesTaxKbnDao;

import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.SalesTaxKbnDto;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 消費税の扱いのロジック
 * @author ube
 *
 */
public class Hmma090A8Logic extends Hmma090Logic {

	/**
	 * 汎用マスタDAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 売上税区分DAO
	 */
	public SalesTaxKbnDao ctrDao;

	/**
	 * 税区分リスト取得
	 * @return
	 */
	public List<FormListDto> getTaxKbnList(){

		// フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		List<HanyouMastDto> taxList = this.hanyouMastDao.selectByHanyouCd(HmConst.HCD_TAX_KBN);
		for( HanyouMastDto dto:taxList ){
			final FormListDto fldto = new FormListDto(dto.getItemName(),dto.getItemCd());
			formList.add(fldto);
		}

		return formList;
	}

	/**
	 * 売上税区分（会社単位）リスト取得
	 *
	 * @return
	 */
	public List<SalesTaxKbnDto> getSalesTaxKbnItems( Hmma090A8Page page ){

		return this.ctrDao.selectListByCompanyCd(page.getHansokuUserDto()
				.getCompanyCd());
	}

	/**
	 * 更新メソッド
	 */
	public void updSalesTaxKbn(Hmma090A8Page page){

		for(SalesTaxKbnDto dto : page.salesTaxKbnItems){

			// 税区分（技術）の更新
			SalesTaxKbnDto techDto = this.ctrDao.selectById( dto.getCompanyCd() ,
					dto.getOfficeCd(), HmConst.GOODS_SALES_KBN_TECH );

			if (techDto == null) {
				// 排他エラー
				throw new SRuntimeException("Wapp0001");
			}

			if (!techDto.getTaxKbn().equals(dto.getTaxKbnTech())){

				techDto.setTaxKbn(dto.getTaxKbnTech());
				techDto.setUpdUser(page.getHansokuUserDto().getHaUserId());

				try {
					// 更新
					ctrDao.update(techDto);
				} catch (NotSingleRowUpdatedRuntimeException e) {
					// 排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}

			// 税区分（店販）の更新
			SalesTaxKbnDto sellDto = this.ctrDao.selectById( dto.getCompanyCd() ,
					dto.getOfficeCd(), HmConst.GOODS_SALES_KBN_SELL );

			if (sellDto == null) {
				// 排他エラー
				throw new SRuntimeException("Wapp0001");
			}

			if (!sellDto.getTaxKbn().equals(dto.getTaxKbnSell())){

				// 更新
				sellDto.setTaxKbn(dto.getTaxKbnSell());
				sellDto.setUpdUser(page.getHansokuUserDto().getHaUserId());

				try {
					// 更新
					ctrDao.update(sellDto);
				} catch (NotSingleRowUpdatedRuntimeException e) {
					// 排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}
		}
	}

}
