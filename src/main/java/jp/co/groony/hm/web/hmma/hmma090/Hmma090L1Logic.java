package jp.co.groony.hm.web.hmma.hmma090;

import java.util.Iterator;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CHanyouMastDao;
import jp.co.groony.hm.dao.GoodsSectionDao;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 月間領収書設定 ロジック
 * @author h.takahashi
 */
public class Hmma090L1Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 商品部門DAO
	 */
	public GoodsSectionDao goodsSectionDao;

	/**
	 * POS管理（会社単位）DAO
	 */
	public transient PosSystemManageCompanyDao posSystemManageCompanyDao;

	/**
	 * 汎用マスタ（会社単位）DAO
	 */
	public transient CHanyouMastDao cHanyouMastDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * レシート印字内容区分取得
	 *
	 * @param companyCd 会社コード
	 * @return レシート印字内容区分有無
	 */
	public String getReceiptDetailKbn(Integer companyCd) {

		if (companyCd == null) return HmConst.RECEIPT_DETAIL_KBN_DEFAULT;

		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(companyCd);

		if(posSystemManageCompanyDto == null) return HmConst.RECEIPT_DETAIL_KBN_DEFAULT;

		return posSystemManageCompanyDto.getReceiptDetailKbn();
	}

	/**
	 * 診療詳細使用有無更新
	 *
	 * @param receiptDetailKbn		レシート印字内容区分
	 * @param receiptKbnNameItems	領収書区分名称一覧
	 * @param hansokuUserDto		販促ユーザDTO
	 */
	public void update(String receiptDetailKbn, List<CHanyouMastDto> receiptKbnNameItems, HansokuUserDto hansokuUserDto) {

		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(hansokuUserDto.getCompanyCd());

		if (posSystemManageCompanyDto == null) {
			posSystemManageCompanyDto = new PosSystemManageCompanyDto();
			//会社コード
			posSystemManageCompanyDto.setCompanyCd(hansokuUserDto.getCompanyCd());
			//レシート印字内容区分更新
			posSystemManageCompanyDto.setReceiptDetailKbn(receiptDetailKbn);
			//登録ユーザ
			posSystemManageCompanyDto.setRegUser(hansokuUserDto.getHaUserId());
			//登録日付
			posSystemManageCompanyDto.setRegDate(GrDate.getSysTimestamp());
			//更新ユーザ
			posSystemManageCompanyDto.setUpdUser(hansokuUserDto.getHaUserId());
			//更新日付
			posSystemManageCompanyDto.setTimestamp(GrDate.getSysTimestamp());

			this.posSystemManageCompanyDao.insert(posSystemManageCompanyDto);
		} else {
			//レシート印字内容区分更新
			posSystemManageCompanyDto.setReceiptDetailKbn(receiptDetailKbn);
			//更新ユーザ
			posSystemManageCompanyDto.setUpdUser(hansokuUserDto.getHaUserId());

			this.posSystemManageCompanyDao.update(posSystemManageCompanyDto);
		}
		
		for(CHanyouMastDto rec : (List<CHanyouMastDto>)receiptKbnNameItems){
			rec.setUpdUser(hansokuUserDto.getHaUserId());

			try{
				cHanyouMastDao.update(rec);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}
	}

	/**
	 * 領収書区分名称一覧の取得
	 * @param companyCd 会社コード
	 * @return 領収書区分名称一覧
	 */
	public List<CHanyouMastDto> getReceiptKbnNameItems(Integer companyCd) {

		List<CHanyouMastDto> chmList = cHanyouMastDao.selectByHanyouCd(companyCd, HmConst.SALES_GROUPING_CD_RECEIPT_ITEM_TITLE);
		//物販代・カードご利用分を除く
		Iterator<CHanyouMastDto> ite = chmList.iterator();
		while(ite.hasNext()) {
			CHanyouMastDto chmDto = ite.next();
		    if("0000000080".equals(chmDto.getItemCd()) || "0000000090".equals(chmDto.getItemCd())) {
		    	ite.remove();
		    }
		}
		return chmList;
	}
}
