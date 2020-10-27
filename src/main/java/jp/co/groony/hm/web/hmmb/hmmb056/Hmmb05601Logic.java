/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb056;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.BbsFavoriteThreadDto;
import jp.co.groony.hm.dto.BbsThreadDto;
import jp.co.groony.hm.dto.BbsWriteDataDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * 掲示板カテゴリー別一覧 - モバイル
 * @author shimajiri
 *
 */
public class Hmmb05601Logic extends Hmmb056Logic{
	
	/**
	 * お気に入り掲示板取得
	 * @author shimajiri;2010/05/26
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	public List<BbsFavoriteThreadDto> getFavoriteList(Integer companyCd,String haUserId,long bbsCategoryCd){
		List<BbsFavoriteThreadDto> list = new ArrayList<BbsFavoriteThreadDto>();
		list = this.bbsFavoriteThreadDao.selectAllByBbsCategoryMob(companyCd, haUserId,bbsCategoryCd);
		return list;
	}
	/**
	 * 新規投稿3件取得
	 * @author shimajiri;2010/05/26
	 * @param companyCd
	 * @return
	 */
	public List<BbsThreadDto> getNewThreadList(Integer companyCd ,long bbsCategoryCd){
		List<BbsThreadDto> list = new ArrayList<BbsThreadDto>();
		list = this.bbsThreadDao.selectBYComAndCategoryNewBbs(companyCd, bbsCategoryCd);
		return list;
	}
	
	/**
	 * 登録処理
	 * @author shimajiri;2010/05/26
	 * @param page
	 */
	public long insBbsThread(Hmmb05601Page page){
		BbsThreadDto dto = new BbsThreadDto();
		// 掲示板名
		dto.setBbsThreadName(page.bbsThreadNameInput);
		// カテゴリーコード
		dto.setBbsCategoryCd(page.bbsCategoryCd);
		// スレッドコード
		long threadCd = this.bbsThreadDao.selectMaxNo(page.getHansokuUserDto().getCompanyCd(), page.bbsCategoryCd);
		dto.setBbsThreadCd(threadCd + 1);
		// 会社コード
		dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		// 最終投稿時間
		dto.setBbsLatestResDate(GrDate.getSysTimestamp());
		// 登録ユーザ
		dto.setRegUser(page.getHansokuUserDto().getHaUserId());
		// 登録日時
		dto.setRegDate(GrDate.getSysTimestamp());
		// 更新ユーザ
		dto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		// 更新日時
		dto.setTimestamp(GrDate.getSysTimestamp());
		try{
			// 登録
			this.bbsThreadDao.insert(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
		long threadNo = this.bbsThreadDao.selectMaxNo(page.getHansokuUserDto().getCompanyCd(), page.bbsCategoryCd);

		return threadNo;
	}
	/**
	 * 投稿処理
	 * @author shimajiri;2010/05/26
	 * @param page
	 */
	public void insBbsWriteData(Hmmb05601Page page ,long bbsThreadCd){
		BbsWriteDataDto dto = new BbsWriteDataDto();
		// カテゴリーコード
		dto.setBbsCategoryCd(page.bbsCategoryCd);
//		// 画像パス
//		if(page.imagePath != null){
//			dto.setBbsUploadImgPath(page.imagePath);
//		}
		// 投稿コード
		dto.setBbsWriteDataCd(new Long(1));
		// 会社コード
		dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		// 掲示板コード
		dto.setBbsThreadCd(bbsThreadCd);
		// 掲示板本文
		dto.setBbsWriteText(page.bbsWriteText);
		// 削除フラグ
		dto.setBbsWriteDelFlg(false);
		// 販促ユーザID
		dto.setHaUserId(page.getHansokuUserDto().getHaUserId());
		// 販促ユーザ名
		dto.setHaUserName(page.getHansokuUserDto().getHaUserName());
		// 登録ユーザ
		dto.setRegUser(page.getHansokuUserDto().getHaUserId());
		// 登録日時
		dto.setRegDate(GrDate.getSysTimestamp());
		// 更新ユーザ
		dto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		// 更新日時
		dto.setTimestamp(GrDate.getSysTimestamp());
		
		try{
			// 投稿
			this.bbsWriteDataDao.insert(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
		
	}
}