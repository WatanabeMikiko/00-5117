/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma056;

import java.io.File;
import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.BbsCategoryDao;
import jp.co.groony.hm.dao.BbsFavoriteThreadDao;
import jp.co.groony.hm.dao.BbsThreadDao;
import jp.co.groony.hm.dao.BbsWriteDataDao;
import jp.co.groony.hm.dto.BbsCategoryDto;
import jp.co.groony.hm.dto.BbsFavoriteThreadDto;
import jp.co.groony.hm.dto.BbsThreadDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.seasar.framework.exception.SRuntimeException;



/**
 * 掲示板TOPロジック
 * @author hamada
 *
 */
public class Hmma05600Logic extends Hmma056Logic {
	
/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 掲示板カテゴリーTBL DAO
	 */
	public BbsCategoryDao bbsCategoryDao;
	
	/**
	 * 掲示板スレッドTBL DAO
	 */
	public BbsThreadDao bbsThreadDao;
	
	/**
	 * 掲示板お気に入りTBL DAO
	 */
	public BbsFavoriteThreadDao bbsFavoriteThreadDao;
	
	/**
	 * レスTBL DAO
	 */
	public BbsWriteDataDao bbsWriteDataDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * カテゴリ情報取得
	 */
	public List<BbsCategoryDto> getCategoryList(Integer companyCd) {

		return this.bbsCategoryDao.selectAllByCompanyCd( companyCd );
		
	} 
	
	/**
	 * お気に入り情報取得
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	public 	List<BbsFavoriteThreadDto> getFavoriteThread(Integer companyCd, String haUserId) {
	
		return this.bbsFavoriteThreadDao.selectAllByCoAndUser( companyCd, haUserId );
		
	}

	/**
	 * スレッド情報新着順
	 * @param companyCd
	 * @return
	 */
	public List<BbsThreadDto> getThreadLastedResOrder(Integer companyCd) {
		return this.bbsThreadDao.selectAllByLastedResOrder(companyCd);
	}
	
	/**
	 * 
	 * @param companyCd
	 * @param categoryCd
	 * @return
	 */
	public List<BbsThreadDto> getThreadByCoAndCategory(Integer companyCd, Integer categoryCd) {
		return this.bbsThreadDao.selectAllByCoAndCategory(companyCd,categoryCd);		
	}
	
	/**
	 * スレッド作成
	 * @param companyCd
	 * @param categoryCd
	 * @return
	 */
	public Integer makeThread(Integer companyCd, Integer categoryCd) {
		Integer intVar=0;
		
		return intVar;
	}
	
	/**
	 * 会社コードとカテゴリコードごとの最大カテゴリ番号取得
	 * @param companyCd
	 * @return
	 */
	private Long getThreadMaxCode(Integer companyCd, Long categoryCd) {
		Long lngVar=0l;
		//会社コードによる最大カテゴリ番号取得
		lngVar = this.bbsThreadDao.selectMaxNo(companyCd,categoryCd.intValue());
		if (lngVar == null) {
			lngVar = 1l;
		} else {
			lngVar++;
		}
		return lngVar;
	}

	
	/**
	 * カテゴリ新規登録
	 * @param  ページクラス
	 */
	public void insertThreadInfo(final Hmma05600Page page) throws SRuntimeException{
		
		//画面情報をテーブルDTOにセット
		final BbsThreadDto dto = setInfoThreadDto(page);
		
		//登録
		this.bbsThreadDao.insert(dto);
		
	}	
	
	/**
	 * 画面情報をカテゴリテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private BbsThreadDto setInfoThreadDto(final Hmma05600Page page){
		BbsThreadDto bbsThreadDto = new BbsThreadDto();
		//登録 
		bbsThreadDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		bbsThreadDto.setBbsCategoryCd(page.selectedCateogryCd.intValue());
		bbsThreadDto.setBbsThreadCd(getThreadMaxCode(page.getHansokuUserDto().getCompanyCd(), page.selectedCateogryCd ));
		bbsThreadDto.setBbsThreadName(page.threadTitle);
		bbsThreadDto.setBbsLatestResDate( GrDate.getSysTimestamp() );
		bbsThreadDto.setRegUser( page.getHansokuUserDto().getHaUserId() );	
		bbsThreadDto.setRegDate( GrDate.getSysTimestamp() );					
		bbsThreadDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );	
		bbsThreadDto.setTimestamp( GrDate.getSysTimestamp() );						
		
		return bbsThreadDto;
	}
	
	
	/**
	 * スレッドごとの最大カテゴリ番号取得
	 * @param companyCd
	 * @return
	 */
	public Long getResMaxCode(Integer companyCd, Long categoryCd, Long threadCd) {
		Long lngVar = 0l;
		//会社コードによる最大カテゴリ番号取得
		lngVar = this.bbsWriteDataDao.selectMaxCount(companyCd,categoryCd,threadCd);
		if (lngVar == null) {
			lngVar = 0l;
		}
		return lngVar;
	}		
	
	
	/**
	 * アップロード画像の物理パスを返す
	 */
	public String getUpLoadImgDeskPath(String imageTmpFolder, String upfn) throws IOException {
		
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + 
			HmConst.GADGET_CD_BBS + File.separator +
			imageTmpFolder;
		
		//ディレクトリの作成
		GrFile.makeDirectory(dir);
		
		return dir + File.separator + upfn;
	}	
	
	/**
	 * 選択カテゴリー別スレッド一覧取得
	 * @author shimajiri;2010/08/21
	 * @param companyCd
	 * @param categoryCd
	 * @return
	 */
	public List<BbsThreadDto> getSelectThreadList(Integer companyCd,long categoryCd){
		List<BbsThreadDto> list = this.bbsThreadDao.selectByCoCdAndBbsCateCd(companyCd, categoryCd);
		for(BbsThreadDto dto:list){
			dto.setMaxThread(this.bbsWriteDataDao.selectMaxCount(companyCd,categoryCd,dto.getBbsThreadCd()));
		}
		
		return list;
	}
}
