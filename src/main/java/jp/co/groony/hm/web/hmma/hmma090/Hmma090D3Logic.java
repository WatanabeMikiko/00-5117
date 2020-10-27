/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.RinxEventDao;
import jp.co.groony.hm.dao.RinxEventPointDao;
import jp.co.groony.hm.dao.RinxEventUserRoleDao;
import jp.co.groony.hm.dao.UserRoleDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.RinxEventDto;
import jp.co.groony.hm.dto.RinxEventUserRoleDto;
import jp.co.groony.hm.dto.UserRoleDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * RINX イベント一覧
 *
 * @author ikemoto
 *
 */
public class Hmma090D3Logic extends Hmma090Logic {

	/**
	 * イベントDAO
	 */
	public RinxEventDao rinxEventDao;

	/**
	 * イベントの対象職種DAO
	 */
	public RinxEventUserRoleDao rinxEventUserRoleDao;

	/**
	 * イベントで付与するポイントDAO
	 */
	public RinxEventPointDao rinxEventPointDao;

	/**
	 * ユーザ職種テーブルDAO
	 */
	public UserRoleDao userRoleDao;


	/**
	 * イベント 全件数取得
	 * @return
	 */
	public int selectEventListCnt(final Hmma090D3Page page) {

		String schEventTitle = null;
        //イベントタイトル
		if (page.schEventTitle != null) {
			schEventTitle = "%"+page.schEventTitle+"%";
		}
		//対象項目
		List<String> schTargetDataKbnList = null;
		for (FormListDto formListDto : page.schTargetDataKbnItems) {
			if (formListDto.isSelectedFlg()) {
				if (schTargetDataKbnList == null) {
					schTargetDataKbnList = new ArrayList<String>();
				}
				schTargetDataKbnList.add(formListDto.getValue());
			}
		}
		//対象職種
		List<Integer> schUserRoleList = null;
		for (FormListDto formListDto : page.schUserRoleItems) {
			if (formListDto.isSelectedFlg()) {
				if (schUserRoleList == null) {
					schUserRoleList = new ArrayList<Integer>();
				}
				schUserRoleList.add(Integer.parseInt(formListDto.getValue()));
			}

		}

		return rinxEventDao.selectListCnt(page.getHansokuUserDto().getCompanyCd(), schEventTitle, page.schYear, page.schMonth, schTargetDataKbnList, schUserRoleList);

	}

	/**
	 * イベント 一覧取得
	 * @param
	 * @return
	 */
	public List<RinxEventDto> selectEventList(final Hmma090D3Page page){

		String schEventTitle = null;
        //イベントタイトル
		if (page.schEventTitle != null) {
			schEventTitle = "%"+page.schEventTitle+"%";
		}
		//対象項目
		List<String> schTargetDataKbnList = null;
		for (FormListDto formListDto : page.schTargetDataKbnItems) {
			if (formListDto.isSelectedFlg()) {
				if (schTargetDataKbnList == null) {
					schTargetDataKbnList = new ArrayList<String>();
				}
				schTargetDataKbnList.add(formListDto.getValue());
			}
		}
		//対象職種
		List<Integer> schUserRoleList = null;
		for (FormListDto formListDto : page.schUserRoleItems) {
			if (formListDto.isSelectedFlg()) {
				if (schUserRoleList == null) {
					schUserRoleList = new ArrayList<Integer>();
				}
				schUserRoleList.add(Integer.parseInt(formListDto.getValue()));
			}

		}

		return rinxEventDao.selectList(page.getHansokuUserDto().getCompanyCd(), schEventTitle, page.schYear, page.schMonth, schTargetDataKbnList, schUserRoleList,
				page.sortType090D3, page.dispCntFrom-1, page.dispCntTo-page.dispCntFrom+1);

	}

	/**
	 * 削除
	 * @param
	 * @return 削除件数
	 */
	public int delete(final List<RinxEventDto> rinxEventItems) throws IOException {

		int cnt = 0;
        for(RinxEventDto dto : rinxEventItems){

        	if(dto.isDelflg()) {
        		this.rinxEventDao.deleteById(dto.getCompanyCd(), dto.getEventId());
        		cnt++;
        	}
        }

        //画像削除
        for(RinxEventDto dto : rinxEventItems){

        	if(dto.isDelflg()) {
        		//本番フォルダ
				String smgtmpDir =
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.COMPANY_FOLDER_NAME + File.separator +
					dto.getCompanyCd() + File.separator + HmConst.RINX_EVENT_BANNER_FOLDER_NAME + File.separator +
					dto.getEventBanner();

        		//フォルダの削除
        		GrFile.del(smgtmpDir);
        	}
        }

        return cnt;
	}

	/**
	 * 対象職種の取得
	 *
	 * @param companyCd
	 * @param eventId
	 * @return
	 */
	public String getEventUserRoleName(Integer companyCd, Integer eventId) {

		String ret = "";

		List<RinxEventUserRoleDto> list = this.rinxEventUserRoleDao.selectByEventId(companyCd, eventId);

		if (list == null || list.size() == 0) {
			return "全職種";
		}

		if (list != null) {
			for (RinxEventUserRoleDto dto : list) {
				ret += dto.getUserRoleName() + "/";
			}
		}

		if (!GrStr.isBlank(ret)) {
			ret = ret.substring(0, ret.lastIndexOf("/"));
		}

		return ret;
	}

	/**
	 * 付与総ポイント
	 *
	 * @param companyCd
	 * @param eventId
	 * @return
	 */
	public Integer getPointSum(Integer companyCd, Integer eventId) {
		return this.rinxEventPointDao.selectPointSum(companyCd, eventId);
	}

	/**
	 * ユーザ職種リスト
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getUserRoleDtoList(Integer companyCd) {

		List<FormListDto> ret = new ArrayList<FormListDto>();
		List<UserRoleDto> list = this.userRoleDao.selectByCompanyCd(companyCd);

		for (UserRoleDto userRoleDto : list) {
			ret.add(new FormListDto(userRoleDto.getUserRoleName(), userRoleDto.getUserRoleCd().toString()));
		}
		return ret;
	}
}
