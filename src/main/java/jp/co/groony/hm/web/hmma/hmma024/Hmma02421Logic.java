/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MaterialDao;
import jp.co.groony.hm.dao.SequenceDao;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;

/**
 * 原材料グループメンテナンス　ロジック
 * @author T.Anzawa
 *
 */
public class Hmma02421Logic extends Hmma024Logic {

	/**
	 * シーケンスDAO
	 */
	public SequenceDao sequenceDao;
	/**
	 * 原材料DAO
	 */
	public MaterialDao materialDao;

	/**
	 * 汎用マスタ（会社単位）インサート
	 */
	public int insCHanyouMast(final Hmma02421Page page){

		CHanyouMastDto chmDto = new CHanyouMastDto();

		//データ設定
		chmDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		chmDto.setHanyouCd(HmConst.HCD_MATERIAL_GROUP);
		Integer itemCd = this.sequenceDao.getNextvalMaterialgItemcdSeq();
		chmDto.setItemCd(itemCd.toString());
		chmDto.setItemName(page.itemNameForIns);
		chmDto.setDspOrder(page.dspOrderForIns);
		chmDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		int cnt = this.cHanyouMastDao.insert(chmDto);

		return cnt;
	}

	/**
	 * 原材料グループの削除（汎用マスタ）
	 */
	public int delMaterialGroup(final CHanyouMastDto cHanyouMastDto){

		//原材料グループコードで原材料TBLを検索
		int cnt = this.materialDao.selCntByMgrp(cHanyouMastDto.getCompanyCd(), cHanyouMastDto.getItemCd());
		if(0 != cnt){
			//原材料TBLにある場合は削除不可
			throw new SRuntimeException("Wapp1902");
		}

		//削除
		int delcnt = this.cHanyouMastDao.delete(cHanyouMastDto);

		return delcnt;
	}
}
