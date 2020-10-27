/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.dao.GoodsTaxDao;
import jp.co.groony.hm.dto.GoodsTaxDto;
import jp.co.groony.util.GrDate;

/**
 * 商品個別消費税率のロジック
 * @author ube
 *
 */
public class Hmma090A6Logic extends Hmma090Logic {

	/**
	 * 商品個別消費税DAO
	 */
	public GoodsTaxDao ctrDao;

	/**
	 * 商品個別消費税（会社単位）リスト取得
	 */
	public List<GoodsTaxDto> getGoodsTaxItems(final Hmma090A6Page page){

		return this.ctrDao.selectListByCompanyCd(page.getHansokuUserDto()
				.getCompanyCd());
	}

	/**
	 * 商品個別消費税の追加
	 */
	public int insGoodsTax(final Hmma090A6Page page){

		int cnt = 0;

		GoodsTaxDto ctrDto = new GoodsTaxDto();

		// 同一キーの商品個別消費税コードの最大値取得
		String maxGoodsTaxCd = ctrDao.getNextValGtcSeq().toString();

		//データ設定
		ctrDto.setGoodsTaxCd(Integer.parseInt(maxGoodsTaxCd) + 1);
		ctrDto.setGoodsTaxName(page.insGoodsTaxName);
		ctrDto.setGoodsTaxRate((float)page.insGoodsTax.doubleValue());
		ctrDto.setVatReliefFlag(page.insVatReliefFlag);
		ctrDto.setSyncKeyDate(new Timestamp(System.currentTimeMillis()));
		ctrDto.setSyncKbn("0");
		ctrDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		ctrDto.setRegDate(GrDate.getSysTimestamp());
		ctrDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		ctrDto.setTimestamp(GrDate.getSysTimestamp());
		ctrDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());

		try {
			// 追加
			cnt = this.ctrDao.insert(ctrDto);
		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * 商品個別消費税の更新
	 */
	public int updGoodsTax(final Hmma090A6Page page){

		int cnt = 0;

		for (GoodsTaxDto dto : page.goodsTaxItems) {

			GoodsTaxDto oldDto = this.ctrDao.selectById(dto.getGoodsTaxCd(),
					dto.getCompanyCd());
			if (oldDto == null) {
				// 排他エラー
				throw new SRuntimeException("Wapp0001");
			}

			if (isModify(dto, oldDto)) {

				// 更新
				dto.setUpdUser(page.getHansokuUserDto().getHaUserId());

				try {
					// 更新
					cnt += ctrDao.update(dto);
				} catch (NotSingleRowUpdatedRuntimeException e) {
					// 排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}
		}

		return cnt;
	}

	/**
	 * 修正されたか判断する
	 *
	 * @param newDto
	 * @param oldDto
	 * @return
	 */
	private boolean isModify(GoodsTaxDto newDto, GoodsTaxDto oldDto) {

		// 名称不一致
		if (!newDto.getGoodsTaxName().equals(oldDto.getGoodsTaxName()))
			return true;

		// 消費税率不一致
		if (!newDto.getGoodsTaxRate().equals(oldDto.getGoodsTaxRate()))
			return true;

		// 軽減税率フラグ不一致
		if (!newDto.isVatReliefFlag() == oldDto.isVatReliefFlag())
			return true;

		return false;
	}

	/**
	 * 商品個別消費税の削除
	 */
	public int delGoodsTax(final GoodsTaxDto ctrDto){

		int cnt = 0;

		try {
			// 削除
			cnt = ctrDao.delete(ctrDto);
		} catch (NotSingleRowUpdatedRuntimeException e) {
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * 店舗グループ名取得
	 *
	 * @param tenpoGroupNo
	 *            店舗グループNO
	 * @return 店舗グループ名
	 */
	public String getTenpoGroupName(Integer tenpoGroupNo) {
		if (tenpoGroupNo == null)
			return null;
		return this.tenpoGroupDao.selectById(tenpoGroupNo).getTenpoGroupName();
	}

}
