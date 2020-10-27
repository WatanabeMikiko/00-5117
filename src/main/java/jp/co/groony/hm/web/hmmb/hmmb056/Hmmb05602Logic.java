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
 * 掲示板Top - モバイル
 * @author shimajiri
 *
 */
public class Hmmb05602Logic extends Hmmb056Logic{

	/**
	 * 掲示板名取得
	 * @author shimajiri;2010/05/28
	 * @param companyCd
	 * @param bbsCategoryCd
	 * @param bbsThreadCd
	 * @return
	 */
	public String getBbsThreadName(Integer companyCd,long bbsCategoryCd,long bbsThreadCd){
		BbsThreadDto dto = this.bbsThreadDao.selectById(companyCd, bbsCategoryCd, bbsThreadCd);
		return dto.getBbsThreadName();
	}
	/**
	 * 投稿内容リスト取得
	 * @author shimajiri;2010/05/26
	 * @param companyCd
	 * @param categoryCd
	 * @param bbsThreadCd
	 * @return
	 */
	public List<BbsWriteDataDto> getWrigteList(final Integer companyCd,final long bbsCategoryCd,final long bbsThreadCd,long startCd,long endCd,final String haUserId){
		List<BbsWriteDataDto> list = new ArrayList<BbsWriteDataDto>();
		list = this.bbsWriteDataDao.selectResToMob(companyCd, bbsCategoryCd, bbsThreadCd,endCd , startCd);
		for(BbsWriteDataDto dataDto:list){
			// 画像タグ表示フラグ
			if(dataDto.getBbsUploadImgPath() != null){
				dataDto.setLoodImgFlg(true);
			}else{
				dataDto.setLoodImgFlg(false);
			}
			// 編集ボタン表示フラグ
			if(haUserId.equals(dataDto.getHaUserId())){
				dataDto.setCompileFlg(true);
			}else{
				dataDto.setCompileFlg(false);
			}
		}
		return list;
	}

	/**
	 * 投稿処理
	 * @author shimajiri;2010/05/26
	 * @param page
	 * @param bbsThreadCd
	 */
	public long insBbsWriteData(final Hmmb05602Page page,final long bbsThreadCd){
		BbsWriteDataDto dto = new BbsWriteDataDto();
		// カテゴリーコード
		dto.setBbsCategoryCd(page.bbsCategoryCd);
		// 投稿コード
		long writeCd = 0;
		try{
			writeCd = this.bbsWriteDataDao.selectMaxNo(page.getHansokuUserDto().getCompanyCd(), page.bbsCategoryCd, bbsThreadCd);
		}catch(Exception e){
			writeCd = 0;
		}
		dto.setBbsWriteDataCd(writeCd + 1);
		// 会社コード
		dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		// 掲示板コード
		dto.setBbsThreadCd(bbsThreadCd);
		// 掲示板本文
		dto.setBbsWriteText(page.bbsWriteTextInput);
		// 販促ユーザID
		dto.setHaUserId(page.getHansokuUserDto().getHaUserId());
		// 削除フラグ
		dto.setBbsWriteDelFlg(false);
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
		// 登録
		try{
			this.bbsWriteDataDao.insert(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
		// 最終投稿日付更新
		BbsThreadDto bbsThreadDto = new BbsThreadDto();
		bbsThreadDto = this.bbsThreadDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.bbsCategoryCd, bbsThreadCd);
		bbsThreadDto.setBbsLatestResDate(GrDate.getSysTimestamp());
		try{
			this.bbsThreadDao.update(bbsThreadDto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
		return writeCd + 1;
	}
	/**
	 * お気に入り登録
	 * @author shimajiri;2010/05/28
	 * @param page
	 */
	public void insOrDelFavoriteBbs(Hmmb05602Page page){
		// お気に入りスレッドデータ取得
		BbsFavoriteThreadDto dto = new BbsFavoriteThreadDto();
		dto = this.bbsFavoriteThreadDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(),
				page.bbsCategoryCd, page.bbsThreadCd);
		if(dto == null){
			dto = new BbsFavoriteThreadDto();
			// スレッドデータ取得
			BbsThreadDto bbsThreadDto = new BbsThreadDto();
			bbsThreadDto = this.bbsThreadDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.bbsCategoryCd, page.bbsThreadCd);
			// 会社コード
			dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			// 販促ユーザID
			dto.setHaUserId(page.getHansokuUserDto().getHaUserId());
			// カテゴリーコード
			dto.setBbsCategoryCd(bbsThreadDto.getBbsCategoryCd());
			// スレッドコード
			dto.setBbsThreadCd(bbsThreadDto.getBbsThreadCd());
			// 登録ユーザ
			dto.setRegUser(page.getHansokuUserDto().getHaUserId());
			// 登録日付
			dto.setRegDate(GrDate.getSysTimestamp());
			// 更新ユーザ
			dto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			// 更新日付
			dto.setTimestamp(GrDate.getSysTimestamp());
			try{
				// 登録
				this.bbsFavoriteThreadDao.insert(dto);
			}catch(NotSingleRowUpdatedRuntimeException e){
				// 排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}else{
			try{
				// 削除
				this.bbsFavoriteThreadDao.delete(dto);
			}catch(NotSingleRowUpdatedRuntimeException e){
				// 排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}
	}
	/**
	 * 
	 * @author shimajiri;2010/06/03
	 * @param companyCd
	 * @param bbsCategoryCd
	 * @param bbsThreadCd
	 * @return
	 */
	public long getMaxWriteCd(Integer companyCd, long bbsCategoryCd, long bbsThreadCd){
		long maxThreCd = 0;
		try{
			maxThreCd = this.bbsWriteDataDao.selectMaxNo(companyCd, bbsCategoryCd, bbsThreadCd);
		}catch(Exception e){
			maxThreCd = 0;
		}

		return maxThreCd;
	}
	
	
}