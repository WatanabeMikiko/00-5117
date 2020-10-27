/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.StepMailGoodsRankDao;
import jp.co.groony.hm.dao.StepSendMailMagazineDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.StepSendMailMagazineDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrStr;

/**
 * ステップメール一覧画面
 *
 * @author ikemoto
 *
 */
public class Hmma00557Logic extends Hmma005Logic {

	/**
	 * 店舗グループTBL DAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 店舗TBL DAO
	 */
	public OfficeDao officeDao;

	/**
	 * ステップメールTBL DAO
	 */
	public StepSendMailMagazineDao stepSendMailMagazineDao;

	/**
	 * ステップメール特定商品の優先順位TBL DAO
	 */
	public StepMailGoodsRankDao stepMailGoodsRankDao;

	/**
	 * 所属店舗の取得
	 *
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	public OfficeDto selectOfficeByTenpoGroupNo(Integer companyCd, Integer tenpoGroupNo) {

		List<OfficeDto> officeDtoList = this.officeDao.selectByTenpoGroupNo(companyCd, tenpoGroupNo);

		if (officeDtoList != null && officeDtoList.size() > 0) {
			return officeDtoList.get(0);
		} else {
			return null;
		}
	}

	/**
	 * 店舗グループの取得
	 *
	 * @param tenpoGroupNo
	 * @return
	 */
	public TenpoGroupDto selectTenpoGroupById(Integer tenpoGroupNo) {

		return tenpoGroupDao.selectById(tenpoGroupNo);
	}

	/**
	 * 配信メルマガ全件数取得
	 * @return
	 */
	public int selectSmgDataCnt(final Hmma00557Page page) {

		return this.stepSendMailMagazineDao.selCntBySchKey(
				page.getHansokuUserDto().getCompanyCd(),
				page.schStmgTitle, page.schStmgSendStatus, page.schStmgOfficeCd, page.permitOfficeCdList, page.isLimitedDisplayKokyaku1, page.getHansokuUserDto().getHaUserId());
	}

	/**
	 * 配信メルマガ一覧取得
	 * @param
	 * @return
	 */
	public List<StepSendMailMagazineDto> selectSmgPage(final Hmma00557Page page){

		return this.stepSendMailMagazineDao.selPageBySchKey(
				page.getHansokuUserDto().getCompanyCd(),
				page.schStmgTitle, page.schStmgSendStatus, page.schStmgOfficeCd, page.permitOfficeCdList, page.isLimitedDisplayKokyaku1, page.getHansokuUserDto().getHaUserId(),
				page.sortType00557,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * ステップメール削除
	 * @param
	 * @return 削除した件数
	 */
	public int deleteStepMail(final List<StepSendMailMagazineDto> stmgItems, String userId) {

		int delTrueCnt = 0;
        for(StepSendMailMagazineDto stmgDto : (List<StepSendMailMagazineDto>) stmgItems){

        	if(stmgDto.isStmgDelflg()) {
        		this.stepSendMailMagazineDao.updateStmgDelFlg(stmgDto.getCompanyCd(), stmgDto.getStmgNo(), true, userId);

        		//特定商品メールなら優先順も削除
        		if (HmConst.STEP_MAIL_GOODS.equals(stmgDto.getStmgStepItemCd())) {
        			this.stepMailGoodsRankDao.deleteByOfficeCdGoodsId(stmgDto.getCompanyCd(), stmgDto.getOfficeCd(), stmgDto.getStmgGoodsId());
        		}

        		delTrueCnt++;
        	}
        }

		return delTrueCnt;
	}

	/**
	 * 店舗一覧取得
	 * @param
	 * @return
	 */
	public List<FormListDto> selectCoGrp(final Integer tenpoGroupNo) {

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		List<OfficeDto> officeDtoList = this.officeDao.selectOnCompany(tenpoGroupNo, HmConst.SORT_OF_SORT_NO_ASC, 0, 99999);

		if(null != officeDtoList){

	        for(OfficeDto officeDto : officeDtoList)
	        {
	        	if (!GrStr.isBlank(officeDto.getOfNameShort())){
		    		final FormListDto fldto = new FormListDto(officeDto.getOfNameShort(), officeDto.getOfficeCd().toString());
		    		formList.add(fldto);
	        	}
	        	else{
		    		final FormListDto fldto = new FormListDto(officeDto.getOfName(), officeDto.getOfficeCd().toString());
		    		formList.add(fldto);
	        	}
	        }
		}

		return formList;

	}

	/**
	 * ステップメール項目ごとの件数を取得
	 * @return
	 */
	public List<Map> selectStepItemCnt(final Integer companyCd, final Integer officeCd) {

		return stepSendMailMagazineDao.selectStepItemCntByOfficeCd(companyCd, officeCd);
	}

}
