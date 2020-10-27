/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.GoodsGroupWorkDao;
import jp.co.groony.hm.dao.GoodsWorkDao;
import jp.co.groony.hm.dao.PublicGoodsCdNumberingPartsDetailsDao;
import jp.co.groony.hm.dao.SequenceDao;
import jp.co.groony.hm.dto.GoodsGroupWorkDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PublicGoodsCdNumberingPartsDetailsDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;

/**
 * 業務商品グループメンテナンス　ロジック
 * @author shirokawa
 *
 */
public class Hmma02426Logic extends Hmma024Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	/**
	 * シーケンスDAO
	 */
	public SequenceDao sequenceDao;
	
	/**
	 * 業務商品DAO
	 */
	public GoodsGroupWorkDao goodsGroupWorkDao;
	
	/**
	 * 業務商品DAO
	 */
	public GoodsWorkDao goodsWorkDao;
	
	/**
	 * 公開商品コード発番部品明細DAO
	 */
	public PublicGoodsCdNumberingPartsDetailsDao publicGoodsCdNumberingPartsDetailsDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	
	/**
	 * 会社コードから業務商品グループ取得
	 * @param companyCd		会社コード
	 * @return
	 */
	public List<GoodsGroupWorkDto> selGoodsGroupWorkByCoCd(final Integer companyCd){
		
		//業務商品グループ取得
		List<GoodsGroupWorkDto> ggwItems = this.goodsGroupWorkDao.selectByCompanyCd(companyCd);
		//店舗グループNOを比較用にコピーする
		for(GoodsGroupWorkDto ggwDto : ggwItems)ggwDto.setTenpoGroupNoTemp(ggwDto.getTenpoGroupNo());
		
		return ggwItems;
	}
	
	/**
	 * 店舗グループNOから業務商品グループ取得
	 * @param companyCd		会社コード
	 * @param parent		親店舗グループNOリスト
	 * @param child			子店舗グループNOリスト
	 */
	public List<GoodsGroupWorkDto> selGoodsGroupWorkByFamTgNo(final Integer companyCd,List<Integer> parent,List<Integer> child){
		
		//業務商品グループ取得
		List<GoodsGroupWorkDto> ggwItems = this.goodsGroupWorkDao.selectByFamCoTenpoNo(companyCd,parent,child);
		//店舗グループNOを比較用にコピーする
		for(GoodsGroupWorkDto ggwDto : ggwItems)ggwDto.setTenpoGroupNoTemp(ggwDto.getTenpoGroupNo());
		
		return ggwItems;
	}
	
	/**
	 * 業務商品グループ追加
	 * @param page
	 * @return
	 */
	public int insGoodsGroupWorkIns(final Hmma02426Page page){
		
		GoodsGroupWorkDto ggwDto = new GoodsGroupWorkDto();
		
		//データ設定
		ggwDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		Integer itemCd = this.sequenceDao.getNextvalSyogItemcdSeq();
		ggwDto.setTenpoGroupNo(Integer.parseInt(page.insTenpoGroup));
		ggwDto.setGoodsGroupWork(itemCd.toString());
		ggwDto.setGoodsGroupWorkName(page.itemNameForIns);
		ggwDto.setDspOrder(page.dspOrderForIns);
		ggwDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
		
		int cnt = this.goodsGroupWorkDao.updateDspOrderAdd(ggwDto.getCompanyCd(),ggwDto.getDspOrder());
		cnt = this.goodsGroupWorkDao.insert(ggwDto);
		
		return cnt;
	}
	
	/**
	 * 業務商品グループ更新
	 * @param ggwDto
	 * @param huDto
	 * @return
	 */
	public int updGoodsGroupWork(final GoodsGroupWorkDto ggwDto, final HansokuUserDto huDto){
		
		//データ設定
		ggwDto.setSysInfo(null, null, huDto.getHaUserId(), ggwDto.getTimestamp());
		//更新前データ取得
		GoodsGroupWorkDto checkGgwDto = this.goodsGroupWorkDao.selectById(ggwDto.getCompanyCd(), ggwDto.getGoodsGroupWork());
		
		//順序変更せずに更新を押した際、自分+１の順序がある場合に起こる値ずらし処理の不具合解消用
		if(!checkGgwDto.getDspOrder().equals(ggwDto.getDspOrder())){
			this.goodsGroupWorkDao.updateDspOrderAdd(ggwDto.getCompanyCd(),ggwDto.getDspOrder());
		}
		
		int updcnt = this.goodsGroupWorkDao.update(ggwDto);
		
		return updcnt;
	}
	
	/**
	 * 業務商品の店舗グループNo更新
	 * @param ggwDto	業務商品グループDTO
	 * @param huDto		販促ユーザDTO
	 * @return			更新件数
	 */
	public int updGoodsWorkByTenpoGroupNo(final GoodsGroupWorkDto ggwDto, final HansokuUserDto huDto){
		
		List<GoodsWorkDto> gwList = this.goodsWorkDao.selByGoodsGroupWork(ggwDto.getCompanyCd(), ggwDto.getGoodsGroupWork());
		
		if (gwList != null && gwList.size() > 0 && gwList.get(0).getTenpoGroupNo().equals(ggwDto.getTenpoGroupNo())) {
			return 0;
		}
		
		for(GoodsWorkDto gwDto:gwList){
			gwDto.setTenpoGroupNo(ggwDto.getTenpoGroupNo());
			gwDto.setUpdUser(huDto.getHaUserId());
		}
		
		int updcnt = this.goodsWorkDao.updateList(gwList);
		
		return updcnt;
	}
	
	/**
	 * 業務商品グループの削除
	 * @param ggwDto
	 * @return
	 */
	public int delGoodsGroupWork(final GoodsGroupWorkDto ggwDto){
		
		//商品グループコードで商品マスタを検索
		int cnt = this.goodsWorkDao.selCntByGoodsGroupWork(ggwDto.getCompanyCd(), ggwDto.getGoodsGroupWork());
		if(0 != cnt){
			//商品マスタにある場合は削除不可
			throw new SRuntimeException("Wapp1901");
		}
		
		//削除
		int delcnt = this.goodsGroupWorkDao.delete(ggwDto);
		
		//公開商品コード発番部品明細を削除する
		List<PublicGoodsCdNumberingPartsDetailsDto> pgnpdList = this.publicGoodsCdNumberingPartsDetailsDao.selectByGoodsGroup(ggwDto.getCompanyCd(), ggwDto.getGoodsGroupWork());
		for(PublicGoodsCdNumberingPartsDetailsDto pgnpd : pgnpdList){
			this.publicGoodsCdNumberingPartsDetailsDao.delete(pgnpd);
		}
		
		return delcnt;
	}
	
}
