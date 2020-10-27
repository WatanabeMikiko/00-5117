package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dao.GoodsSectionDao;
import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 部門設定 ロジック
 * @author kyoya
 */
public class Hmma090B7Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 商品部門DAO
	 */
	public GoodsSectionDao goodsSectionDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 商品部門一覧の取得
	 */
	public List<GoodsSectionDto> getGoodsSectionItems(final Hmma090B7Page page) {

		return goodsSectionDao.selectByCompanyCd(
				page.getHansokuUserDto().getCompanyCd());
	}

	/**
	 * 商品部門の登録
	 */
	public int insGoodsSection(final Hmma090B7Page page){

		GoodsSectionDto gsDto = new GoodsSectionDto();

		// 登録
		gsDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		gsDto.setSectionName(page.insSectionName);
		gsDto.setSectionNameShort(page.insSectionNameShort);
		gsDto.setDspOrder(page.insDspOrder);
		gsDto.setSyncKeyDate(new Timestamp(System.currentTimeMillis()));
		gsDto.setSyncKeyDate(new Timestamp(System.currentTimeMillis()));
		gsDto.setSyncKbn("0");
		gsDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		gsDto.setRegDate(GrDate.getSysTimestamp());
		gsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		gsDto.setUpdDate(GrDate.getSysTimestamp());

		int cnt;

		try{
			cnt = goodsSectionDao.insert(gsDto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * 商品部門の更新
	 * @author fukuie
	 */
	public int updGoodsSection(final GoodsSectionDto gsDto, final HansokuUserDto huDto){

		// 更新
		gsDto.setUpdUser(huDto.getHaUserId());
		gsDto.setUpdDate(GrDate.getSysTimestamp());

		int cnt;

		try{
			cnt = goodsSectionDao.update(gsDto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * 商品部門の削除
	 */
	public int delGoodsSection(final GoodsSectionDto dto){

		int cnt;

		try{
			cnt = goodsSectionDao.delete(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;

	}

}
