/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.AfterFollowMailTemplateDao;
import jp.co.groony.hm.dto.AfterFollowMailTemplateDto;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * テンプレート一覧画面
 * @author kakuta
 *
 */
public class Hmma02241Logic extends Hmma022Logic {
	
	/**
	 * テンプレートテーブル共通DAO
	 */
	public AfterFollowMailTemplateDao afmtDao;

	/**
	 * テンプレート全件数取得
	 * @param companyCd		会社コード
	 * @param schAfmtName	テンプレート名（検索文字）
	 * @return
	 */
	public int selectAfmtListCnt(Integer companyCd, String schAfmtName) {

		return this.afmtDao.selCntBySchKey(companyCd, schAfmtName);
	}
	
	/**
	 * テンプレート一覧取得
	 * @param
	 * @return
	 */
	public List<AfterFollowMailTemplateDto> selectAfmtList(final Hmma02241Page page){
	
		return this.afmtDao.selPageBySchKey(
				page.getHansokuUserDto().getCompanyCd(),
				page.schAfmtName,
				page.sortType02241,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * テンプレート削除
	 * @param afmtItems アフターフォローメールリスト
	 * @return
	 */
	public int deleteAfmt(final List<AfterFollowMailTemplateDto> afmtItems){
	
		int delCnt = 0;
		for(AfterFollowMailTemplateDto afmtDto : (List<AfterFollowMailTemplateDto>) afmtItems){
			//削除チェックありなら削除
			if(true == afmtDto.isDelflg()){
				try{
					//DB削除
					this.afmtDao.delete(afmtDto);
					this.delAfmtDir(afmtDto.getCompanyCd(), afmtDto.getAfmtNo());
					delCnt++;
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					delCnt = 0;	//初期化
					List<Object> olist = new ArrayList<Object>();
					olist.add(afmtDto.getAfmtName() + "[afmtNo=" + afmtDto.getAfmtNo() + "]");
					throw new SRuntimeException("Wapp0007", olist.toArray());
				} catch (IOException e) {
					delCnt = 0;	//初期化
					List<Object> olist = new ArrayList<Object>();
					olist.add(afmtDto.getAfmtName() + "[afmtNo=" + afmtDto.getAfmtNo() + "]");
					throw new SRuntimeException("Wapp1221", olist.toArray());
				}
			}
		}

		return delCnt;
	}
	
}
