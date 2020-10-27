/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.io.File;
import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.util.GrFile;

import org.seasar.framework.exception.SRuntimeException;

/**
 * メルマガ管理－メルマガ一覧　ロジック
 * @author T.Anzawa
 *
 */
public class Hmma00400Logic extends Hmma004Logic {

	/**
	 * メルマガ全件数取得
	 * @return
	 */
	public int selectMgDataCnt(Integer companyCd, String schMgName, boolean isLimitedDisplayKokyaku1, String haUserId) {

		return this.mailMagazineDao.selCntBySchKey(companyCd, schMgName, isLimitedDisplayKokyaku1, haUserId);
	}

	/**
	 * メルマガ一覧取得
	 * @param
	 * @return
	 */
	public List<MailMagazineDto> selectMgPage(final Hmma00400Page page){

		return this.mailMagazineDao.selPageBySchKey(
				page.getHansokuUserDto().getCompanyCd(),
				page.schMgName, page.isLimitedDisplayKokyaku1, page.getHansokuUserDto().getHaUserId(),
				page.sortType00400,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * メルマガ削除フラグ更新
	 * @param
	 * @return 削除フラグ=trueにした件数
	 */
	public int updMgDelFlg(final List<MailMagazineDto> mgItems, boolean isLimitedDisplayKokyaku1, final HansokuUserDto huDto) throws IOException {

		int delTrueCnt = 0;
        for(MailMagazineDto mgDto : (List<MailMagazineDto>) mgItems){

        	//メルマガで配信グループが使用されている場合はエラー
        	int smgCnt = this.sendMailMagazineDao.selCntBySchKey(mgDto.getCompanyCd(), mgDto.getMgNo(), null, null, null, null, isLimitedDisplayKokyaku1, huDto.getHaUserId());
        	if (smgCnt > 0 && mgDto.isMgDelflg()) {
    			final Object[] args = { mgDto.getMgName() };
    			throw new SRuntimeException("Eapp1041",args);
        	}

        	/*2009/04/12 ikemoto 構成変更。メルマガを読者グループに変更したので即時に削除する。プ
        	//メルマガ削除フラグを更新
        	this.mailMagazineDao.updateMgDelFlg(mgDto.getMgNo(), mgDto.isMgDelflg(), huDto.getHaUserId());
        	*/
        	if(mgDto.isMgDelflg()) {
            	this.mailMagazineDao.delete(mgDto);

        		//フォルダ削除
        		String mgDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			mgDto.getCompanyCd() + File.separator + HmConst.MG_FOLDER_NAME + File.separator +
    			mgDto.getMgNo();
        		GrFile.del(mgDir);

            	delTrueCnt++;
        	}
        }

		return delTrueCnt;
	}

}
