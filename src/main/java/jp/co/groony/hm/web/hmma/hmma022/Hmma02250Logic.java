/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.AfterFollowMailDao;
import jp.co.groony.hm.dto.AfterFollowMailDto;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * アフターフォローメール一覧画面
 * @author kakuta
 *
 */
public class Hmma02250Logic extends Hmma022Logic {

	/**
	 * アフターフォローメールDAO
	 */
	public AfterFollowMailDao afterFollowMailDao;

	/**
	 * アフターフォローメール全件数取得
	 * @return
	 */
	public int selectSmgDataCnt(final Hmma02250Page page) {

		return this.afterFollowMailDao.selCntBySchKey(
				page.getHansokuUserDto().getCompanyCd(),
				page.schAfmTitle, page.schAfmSendDatetimeFrom, page.schAfmSendDatetimeTo);
	}

	/**
	 * アフターフォローメール一覧取得
	 * @param
	 * @return
	 */
	public List<AfterFollowMailDto> selectSmgPage(final Hmma02250Page page){

		return this.afterFollowMailDao.selPageBySchKey(
				page.getHansokuUserDto().getCompanyCd(),
				page.schAfmTitle, page.schAfmSendDatetimeFrom, page.schAfmSendDatetimeTo,
				page.sortType02250,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * アフターフォローメール削除
	 * @param afmList
	 * @return 件数
	 */
	public int deleteAfm(final List<AfterFollowMailDto> afmList) {

		int delCnt = 0;
		for(AfterFollowMailDto afmDto : (List<AfterFollowMailDto>) afmList){

			if (afmDto.isDelflg()) {
				try{
					this.afterFollowMailDao.delete(afmDto);
					this.delAfmDir(afmDto.getCompanyCd(), afmDto.getAfmNo());
					delCnt++;
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					delCnt = 0;	//初期化
					List<Object> olist = new ArrayList<Object>();
					olist.add(afmDto.getAfmTitle() + "[afmNo=" + afmDto.getAfmNo() + "]");
					throw new SRuntimeException("Wapp0007", olist.toArray());
				} catch (IOException e) {
					delCnt = 0;	//初期化
					List<Object> olist = new ArrayList<Object>();
					olist.add(afmDto.getAfmTitle() + "[afmNo=" + afmDto.getAfmNo() + "]");
					throw new SRuntimeException("Wapp1221", olist.toArray());
				}
			}
		}

		return delCnt;
	}

}
