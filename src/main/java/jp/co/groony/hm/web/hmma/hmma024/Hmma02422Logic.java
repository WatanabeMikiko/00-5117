/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.GoodsMaterialDao;
import jp.co.groony.hm.dao.MaterialDao;
import jp.co.groony.hm.dao.SequenceDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.MaterialDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;

/**
 * 原材料メンテナンス　ロジック
 * @author T.Anzawa
 *
 */
public class Hmma02422Logic extends Hmma024Logic {

	/**
	 * シーケンスDAO
	 */
	public SequenceDao sequenceDao;
	/**
	 * 原材料DAO
	 */
	public MaterialDao materialDao;
	/**
	 * 商品使用材料DAO
	 */
	public GoodsMaterialDao goodsMaterialDao;

	/**
	 * 原材料リストの取得
	 */
	public List<MaterialDto> selMaterialList(final Integer companyCd){

		return this.materialDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 登録
	 */
	public int insMaterial(final Hmma02422Page page){

		MaterialDto matDto = new MaterialDto();

		//データ設定
		matDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		matDto.setMatMaterialGroup(page.matMaterialGroupForIns);
		matDto.setMatMaterialName(page.matMaterialNameForIns);
		matDto.setMatDispOrder(page.matDispOrderForIns);
		matDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		int cnt = this.materialDao.insert(matDto);

		return cnt;
	}

	/**
	 * 更新
	 */
	public int updMaterial(final MaterialDto matDto, final HansokuUserDto huDto ){

		//データ設定
		matDto.setSysInfo(
				matDto.getRegUser(), matDto.getRegDate(), huDto.getHaUserId(), matDto.getTimestamp());

		int cnt = this.materialDao.update(matDto);

		return cnt;
	}

	/**
	 * 削除
	 * @throws Exception
	 */
	public int delMaterial(final MaterialDto matDto) throws Throwable{

		//原材料コードで商品使用材料TBLを検索
		int cnt = this.goodsMaterialDao.selCntByMatcd(matDto.getCompanyCd(), matDto.getMatMaterialCd());
		if(0 != cnt){
			//商品使用材料TBLにある場合は削除不可
			throw new SRuntimeException("Wapp1903");
		}

		//削除
		int delcnt = this.materialDao.delete(matDto);
		return delcnt;
	}
}
