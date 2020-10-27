/**
 *
 */
package jp.co.groony.hm.logic;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsWorkDao;
import jp.co.groony.hm.dao.GoodsWorkDetailsDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;


/**
 * 商品管理共通ロジック
 * @author shirokawa
 *
 */
public class GoodsWorkLogic{

	/**
	 * 業務商品TBL DAO
	 */
	public GoodsWorkDao goodsWorkDao;

	/**
	 * 業務商品明細TBL DAO
	 */
	public GoodsWorkDetailsDao goodsWorkDetailsDao;

	/**
	 * 店販商品TBL DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 商品名存在チェック
	 * @return true : 同一商品名あり
	 */
	public boolean chkGoodsWorkName(final Integer companyCd, final String chkGoodsWorkName,String goodsGroupWork){

		//引数チェック
		if(null == companyCd || GrStr.isBlank(chkGoodsWorkName) ){
			throw new SRuntimeException("Eapp0003");
		}

		//商品名で検索
		int ret = this.goodsWorkDao.selCntByGoodsName(companyCd, chkGoodsWorkName,goodsGroupWork);

		if(0==ret){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * 商品情報の取得
	 * @throws IOException
	 */
	public GoodsWorkDto selGoodsWorkById(final Integer companyCd, final String goodsId) throws IOException{

		if(null == goodsId) return null;

		return this.goodsWorkDao.selectById(companyCd, goodsId);
	}

	/**
	 * 商品情報の取得
	 * @throws IOException
	 */
	public GoodsDto selGoodsSellById(final Integer companyCd, final String goodsId) throws IOException{

		if(null == goodsId) return null;

		return this.goodsDao.selectById(companyCd, goodsId);
	}

	/**
	 * 業務商品明細情報の取得
	 * @return 業務商品明細リスト
	 * @throws IOException
	 */
	public List<GoodsWorkDetailsDto> selGoodsWorkDetailsByTenpoGroup(
			final Integer companyCd,
			final String gwdGoodsWorkId,
			final Integer tenpoGroupNo) throws IOException{

		if(null == gwdGoodsWorkId) return null;

		return this.goodsWorkDetailsDao.selectByTenpoGroup(companyCd, gwdGoodsWorkId, tenpoGroupNo);
	}

	/**
	 * 業務商品明細情報の取得
	 * @return 業務商品明細リスト
	 * @throws IOException
	 */
	public boolean selectByTenpoFlag(
			final Integer companyCd,
			final String gwdGoodsWorkId) throws IOException{

		if(null == gwdGoodsWorkId) return false;

		return this.goodsWorkDetailsDao.selectByTenpoFlag(companyCd, gwdGoodsWorkId);
	}

}
