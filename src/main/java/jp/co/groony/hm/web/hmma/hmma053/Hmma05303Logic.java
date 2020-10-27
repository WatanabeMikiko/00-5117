/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma053;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CHanyouMastDao;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 *
 * @author shimajiri
 *
 */
public class Hmma05303Logic extends Hmma053Logic{
	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 会社別汎用マスタDao
	 */
	public CHanyouMastDao cHanyouMastDao;
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 会社別汎用マスタから休日区分取得
	 * @author shimajiri
	 * @return
	 */
	public List<CHanyouMastDto> getList(Hmma05303Page page){
		List<CHanyouMastDto> list = new ArrayList<CHanyouMastDto>();
		list =
			this.cHanyouMastDao.selectByHanyouCd(
					page.getHansokuUserDto().getCompanyCd(), HmConst.CHCD_HOLIDAY_KBN);
		return list;
	}
	/**
	 * 会社別汎用マスタにある休日区分を更新
	 * @author shimajiri
	 * @param page
	 * @return
	 */
	public int updateHoliday(Hmma05303Page page){
		int cnt = 0;
		for(CHanyouMastDto dto : page.holidayItems){
			CHanyouMastDto hanyouMastDto =
				this.cHanyouMastDao.selectById(page.getHansokuUserDto().getCompanyCd(), HmConst.CHCD_HOLIDAY_KBN, dto.getItemCd());
			// 表示順序が違うと更新
			if(hanyouMastDto.getDspOrder() != dto.getDspOrder()){
				// 表示順序
				hanyouMastDto.setDspOrder(dto.getDspOrder());
				// 名前
				hanyouMastDto.setItemName(dto.getItemName());
				try{
					// 更新
					this.cHanyouMastDao.update(hanyouMastDto);
					cnt++;
				}catch(NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}else{
				// 名前が違うと更新
				if(!hanyouMastDto.getItemName().equals(dto.getItemName())){
					// 名前
					hanyouMastDto.setItemName(dto.getItemName());
					try{
						// 更新
						this.cHanyouMastDao.update(hanyouMastDto);
						cnt++;
					}catch(NotSingleRowUpdatedRuntimeException e){
						//排他エラー
						throw new SRuntimeException("Wapp0001");
					}
				}
			}
		}
		return cnt;
	}
	/**
	 * 登録処理
	 * @author shimajiri
	 * @param page
	 */
	public void holidayIns(Hmma05303Page page){
		CHanyouMastDto dto = new CHanyouMastDto();
		// 会社コードセット
		dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		// 表示順序セット
		if(page.holidayDisp == null){

			Integer disp =
				this.cHanyouMastDao.selectMaxDispOrder(page.getHansokuUserDto().getCompanyCd(),HmConst.CHCD_HOLIDAY_KBN);
			dto.setDspOrder(disp + 1);
		}else{
			dto.setDspOrder(page.holidayDisp);
		}

		// 汎用コードセット
		dto.setHanyouCd(HmConst.CHCD_HOLIDAY_KBN);
		// アイテム名セット
		dto.setItemName(page.holidayName);
		// システム情報セット
		dto.setSysInfo(page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
		// 次のアイテムコード取得
		int nextItemCd = this.cHanyouMastDao.getNextvalActionKbnItemCdSeq();
		// アイテムコードセット
		dto.setItemCd(String.valueOf(nextItemCd));

		try{
			// 登録
			this.cHanyouMastDao.insert(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}
	}
	/**
	 * 削除処理
	 * @author shimajiri
	 * @param page
	 * @param itemCd
	 * @return
	 */
	public void holidayDel(Hmma05303Page page,String itemCd){
		CHanyouMastDto dto =
			this.cHanyouMastDao.selectById(page.getHansokuUserDto().getCompanyCd(), HmConst.CHCD_HOLIDAY_KBN, itemCd);
		try{
			this.cHanyouMastDao.delete(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			throw new SRuntimeException("Wapp0001");
		}
	}

}

