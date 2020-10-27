/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.GoodsWorkDetailsDao;
import jp.co.groony.hm.dao.SupplierDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.SupplierDto;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 仕入先一覧ロジック
 * @author shirokawa
 */
public class Hmma09090Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	/**
	 * 仕入先Dao
	 */
	public SupplierDao supplierDao;
	
	/**
	 * 商品明細TBL DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;
	
	/**
	 * 業務商品明細TBL DAO
	 */
	public GoodsWorkDetailsDao goodsWorkDetailsDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	
	/**
	 * 会社コードから仕入先の件数を取得する
	 * @param companyCd
	 * @return
	 */
	public Integer selectCountByCompanyCd(Integer companyCd){
		return this.supplierDao.selectCountByCompanyCd(companyCd);
	}
	
	/**
	 * 会社コードから仕入先リストを取得する
	 * @param companyCd
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	public List<SupplierDto> selectByCompanyCd(Integer companyCd, int dispCntFrom, int dispCnt){
		return this.supplierDao.selectByCompanyCd(companyCd,dispCntFrom,dispCnt);
	}
	
	/**
	 * 仕入先を削除する
	 * @param huDto
	 * @param supplierList
	 * @return
	 */
	public int delete(HansokuUserDto huDto, List<SupplierDto> supplierList){
		int delCnt = 0;
		for(SupplierDto dto : supplierList){
			if(dto.isDelflg()){
				try{
					if(dto.isGoodsUseFlg()){
						//商品明細から削除する仕入先をNullにする
						this.goodsDetailsDao.updateSupplierCdNull(huDto.getCompanyCd(), dto.getSupplierCd(), huDto.getHaUserId());
						//業務商品明細から削除する仕入先をNullにする
						this.goodsWorkDetailsDao.updateSupplierCdNull(huDto.getCompanyCd(), dto.getSupplierCd(), huDto.getHaUserId());
					}
					//DB削除
					this.supplierDao.delete(dto);
					delCnt++;
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					delCnt = 0;	//初期化
					List<Object> olist = new ArrayList<Object>();
					olist.add(dto.getSupplierName());
					throw new SRuntimeException("Wapp0007", olist.toArray());
				}
			}
		}
		return delCnt;
	}

}
