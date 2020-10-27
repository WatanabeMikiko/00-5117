/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.MgTmpIndividualDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationOshiraseCategoryDao;
import jp.co.groony.hm.dao.ReservationOshiraseCategoryMstDao;
import jp.co.groony.hm.dao.ReservationOshiraseDao;
import jp.co.groony.hm.dao.ReservationOshiraseKokyakuDao;
import jp.co.groony.hm.dao.ReservationOshiraseOfficeDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationOshiraseCategoryDto;
import jp.co.groony.hm.dto.ReservationOshiraseCategoryMstDto;
import jp.co.groony.hm.dto.ReservationOshiraseDto;
import jp.co.groony.hm.dto.ReservationOshiraseKokyakuDto;
import jp.co.groony.hm.dto.ReservationOshiraseOfficeDto;
import jp.co.groony.hm.dto.SendMailMagazineDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * LiveMembers設定
 * お知らせ一覧
 *
 * @author ikemoto
 *
 */
public class Hmma090M6Logic extends Hmma090Logic {

	/**
	 * テンポラリ配信リストのDAO
	 */
	public MgTmpIndividualDao mgTmpIndividualDao;

	/**
	 * LiveMembers お知らせ カテゴリーマスタ DAO
	 */
	public ReservationOshiraseCategoryMstDao reservationOshiraseCategoryMstDao;

	/**
	 * LiveMembers LiveMembers お知らせ DAO
	 */
	public ReservationOshiraseDao reservationOshiraseDao;

	/**
	 * LiveMembers お知らせのカテゴリー DAO
	 */
	public ReservationOshiraseCategoryDao reservationOshiraseCategoryDao;

	/**
	 * LiveMembers お知らせ 公開店舗 DAO
	 */
	public ReservationOshiraseOfficeDao reservationOshiraseOfficeDao;

	/**
	 * LiveMembers お知らせ 公開顧客
	 */
	public ReservationOshiraseKokyakuDao reservationOshiraseKokyakuDao;

	/**
	 * 店舗
	 */
	public OfficeDao officeDao;

	/**
	 * 販売促進アプリユーザ
	 */
	public HansokuUserDao hansokuUserDao;


	/**
	 * テンポラリ配信リストの削除
	 *
	 * @param sessionId
	 * @return
	 */
    public void delTmpIndividualBySessionId(String sessionId) {

		this.mgTmpIndividualDao.deleteBySessionId(sessionId);
    }


	/**
	 * デフォルトカテゴリの作成
	 *
	 * @param companyCd
	 */
	public void defo_insert_category(Integer companyCd) {

		if (this.reservationOshiraseCategoryMstDao.selectCntBycompanyCd(companyCd) == 0) {

			ReservationOshiraseCategoryMstDto reservationOshiraseCategoryMstDto = new ReservationOshiraseCategoryMstDto();

			//会社コード
			reservationOshiraseCategoryMstDto.setCompanyCd(companyCd);
            reservationOshiraseCategoryMstDto.setRegUser(HmConst.WEB_SYSTEM_USERID);
            reservationOshiraseCategoryMstDto.setRegDate(GrDate.getSysTimestamp());
            reservationOshiraseCategoryMstDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
            reservationOshiraseCategoryMstDto.setTimestamp(GrDate.getSysTimestamp());

            //1:[お知らせ]
            reservationOshiraseCategoryMstDto.setRocCategoryName("お知らせ");
            reservationOshiraseCategoryMstDto.setRocOrder(1);
            reservationOshiraseCategoryMstDto.setRocCategoryKbn("1");
            this.reservationOshiraseCategoryMstDao.insert(reservationOshiraseCategoryMstDto);

            //2:[おすすめメニュー]
            reservationOshiraseCategoryMstDto.setRocCategoryName("おすすめメニュー");
            reservationOshiraseCategoryMstDto.setRocOrder(2);
            reservationOshiraseCategoryMstDto.setRocCategoryKbn("2");
            this.reservationOshiraseCategoryMstDao.insert(reservationOshiraseCategoryMstDto);

            //3:[お得情報]
            reservationOshiraseCategoryMstDto.setRocCategoryName("お得情報");
            reservationOshiraseCategoryMstDto.setRocOrder(3);
            reservationOshiraseCategoryMstDto.setRocCategoryKbn("3");
            this.reservationOshiraseCategoryMstDao.insert(reservationOshiraseCategoryMstDto);

            //4:[その他]
            reservationOshiraseCategoryMstDto.setRocCategoryName("その他");
            reservationOshiraseCategoryMstDto.setRocOrder(4);
            reservationOshiraseCategoryMstDto.setRocCategoryKbn("4");
            this.reservationOshiraseCategoryMstDao.insert(reservationOshiraseCategoryMstDto);
		}
	}

	/**
	 * 検索条件
	 *
	 * @param page
	 * @return
	 */
	public HashMap<String, Object> schParam(final Hmma090M6Page page) {

		HashMap<String, Object> map = new HashMap<String, Object>();

        //公開日from
		if (page.schFromKoukaiDate != null) {
			map.put("schFromKoukaiDate", GrDate.timestampToStr(page.schFromKoukaiDate, "yyyyMMdd"));
		}

        //公開日to
		if (page.schToKoukaiDate != null) {
			map.put("schToKoukaiDate", GrDate.timestampToStr(page.schToKoukaiDate, "yyyyMMdd"));
		}

        //状況
		if (!GrStr.isBlank(page.schStateKbn) && !"0".equals(page.schStateKbn)) {
			map.put("schStateKbn", page.schStateKbn);
		}

        //投稿者（店舗）
        if (page.schToukouOfficeCd != null) {
        	map.put("schToukouOfficeCd", page.schToukouOfficeCd);
        }

        //投稿者（スタッフ）
        if (!GrStr.isBlank(page.schToukouUserId) && !"0".equals(page.schToukouUserId) ) {
        	map.put("schToukouUserId", page.schToukouUserId);
        }

        //公開範囲（店舗）
        if (page.schKoukaiOfficeCd != null) {
        	map.put("schKoukaiOfficeCd", page.schKoukaiOfficeCd);
        }

		//検索条件 公開範囲（顧客）
		if (page.schKoukaiKyaName != null) {
			String koukaiKyaName = page.schKoukaiKyaName.trim();
    		koukaiKyaName = koukaiKyaName.toLowerCase();
    		koukaiKyaName = koukaiKyaName.replace("　", "");
    		koukaiKyaName = koukaiKyaName.replace(" ", "");
    		koukaiKyaName = GrStr.AlphabetZenkakuToHankaku(koukaiKyaName);
        	map.put("schKoukaiKyaName", koukaiKyaName);
		}

        //カテゴリ
		if (page.schCategoryCd != null) {
        	map.put("schCategoryCd", page.schCategoryCd);
		}

		//検索条件 タイトル
		if (page.schTitle != null ) {
			String title = page.schTitle.trim();
    		title = title.toLowerCase();
    		title = title.replace("　", "");
    		title = title.replace(" ", "");
    		title = GrStr.AlphabetZenkakuToHankaku(title);
        	map.put("schTitle", title);
		}

		return map;

	}


	/**
	 * お知らせ 全件数取得
	 * @return
	 */
	public int selectOshiraseListCnt(Integer companyCd, String haUserId, HashMap<String, Object> map) {

		String fromKoukaiDate = null;
		if (map.get("schFromKoukaiDate") != null) {
			fromKoukaiDate = (String)map.get("schFromKoukaiDate");
		}
		String toKoukaiDate = null;
		if (map.get("schToKoukaiDate") != null) {
			toKoukaiDate = (String)map.get("schToKoukaiDate");
		}
		String stateKbn = null;
		if (map.get("schStateKbn") != null) {
			stateKbn = (String)map.get("schStateKbn");
		}
		Integer toukouOfficeCd = null;
        if (map.get("schToukouOfficeCd") != null) {
			toukouOfficeCd = (Integer)map.get("schToukouOfficeCd");
        }
		String toukouUserId = null;
        if (map.get("schToukouUserId") != null) {
			toukouUserId = (String)map.get("schToukouUserId");
        }
		Integer koukaiOfficeCd = null;
        if (map.get("schKoukaiOfficeCd") != null) {
			koukaiOfficeCd = (Integer)map.get("schKoukaiOfficeCd");
        }
		String koukaiKyaName = null;
		if (map.get("schKoukaiKyaName") != null) {
			koukaiKyaName = (String)map.get("schKoukaiKyaName");
		}
		Integer categoryCd = null;
		if (map.get("schCategoryCd") != null) {
			categoryCd = (Integer)map.get("schCategoryCd");
		}
		String title = null;
		if (map.get("schTitle") != null) {
			title = (String)map.get("schTitle");
		}

		return reservationOshiraseDao.selectListCnt(companyCd, haUserId, fromKoukaiDate, toKoukaiDate, stateKbn,
			toukouOfficeCd, toukouUserId, koukaiOfficeCd, koukaiKyaName, categoryCd, title);

	}

	/**
	 * お知らせ 一覧取得
	 * @param
	 * @return
	 */
	public List<ReservationOshiraseDto> selectOshiraseList(Integer companyCd, String haUserId, HashMap<String, Object> map, String sortType, int dispCntFrom, int dispCntTo){

		String fromKoukaiDate = null;
		if (map.get("schFromKoukaiDate") != null) {
			fromKoukaiDate = (String)map.get("schFromKoukaiDate");
		}
		String toKoukaiDate = null;
		if (map.get("schToKoukaiDate") != null) {
			toKoukaiDate = (String)map.get("schToKoukaiDate");
		}
		String stateKbn = null;
		if (map.get("schStateKbn") != null) {
			stateKbn = (String)map.get("schStateKbn");
		}
		Integer toukouOfficeCd = null;
        if (map.get("schToukouOfficeCd") != null) {
			toukouOfficeCd = (Integer)map.get("schToukouOfficeCd");
        }
		String toukouUserId = null;
        if (map.get("schToukouUserId") != null) {
			toukouUserId = (String)map.get("schToukouUserId");
        }
		Integer koukaiOfficeCd = null;
        if (map.get("schKoukaiOfficeCd") != null) {
			koukaiOfficeCd = (Integer)map.get("schKoukaiOfficeCd");
        }
		String koukaiKyaName = null;
		if (map.get("schKoukaiKyaName") != null) {
			koukaiKyaName = (String)map.get("schKoukaiKyaName");
		}
		Integer categoryCd = null;
		if (map.get("schCategoryCd") != null) {
			categoryCd = (Integer)map.get("schCategoryCd");
		}
		String title = null;
		if (map.get("schTitle") != null) {
			title = (String)map.get("schTitle");
		}

		return reservationOshiraseDao.selectList(companyCd, haUserId, fromKoukaiDate, toKoukaiDate, stateKbn,
			toukouOfficeCd, toukouUserId, koukaiOfficeCd, koukaiKyaName, categoryCd, title,
			sortType, dispCntFrom-1, dispCntTo-dispCntFrom+1);

	}

	/**
	 * カテゴリ名（複数を/区切り）
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	public String getCategoryName(Integer companyCd, Integer reservationOshiraseId) {

		String ret = "";

		List<ReservationOshiraseCategoryDto> list = this.reservationOshiraseCategoryDao.selectByOshiraseId(companyCd, reservationOshiraseId);
		if (list != null) {
			for (ReservationOshiraseCategoryDto dto : list) {
				ret += dto.getRocCategoryName() + "/";
			}
		}

		if (!GrStr.isBlank(ret)) {
			ret = ret.substring(0, ret.lastIndexOf("/"));
		}

		return ret;
	}

	/**
	 * 公開店舗名（複数を/区切り）
	 * 最大5件 5件を超えたら件数を返す
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	public String getKoukaiOfficeName(Integer companyCd, Integer reservationOshiraseId) {

		String ret = "";

		//件数
		int cnt = this.reservationOshiraseOfficeDao.selectCntByOshiraseId(companyCd, reservationOshiraseId);

		if (cnt != 0 && cnt <= 5) {

			List<ReservationOshiraseOfficeDto> list = this.reservationOshiraseOfficeDao.selectByOshiraseId(companyCd, reservationOshiraseId, 5);

    		if (list != null) {
    			for (ReservationOshiraseOfficeDto dto : list) {
    				ret += dto.getOfName() + "/";
    			}
    		}

    		if (!GrStr.isBlank(ret)) {
    			ret = ret.substring(0, ret.lastIndexOf("/"));
    		}
		} else {
			ret = cnt + " 店舗";
		}

		return ret;
	}

	/**
	 * 公開顧客名（複数を/区切り）
	 * 最大5件 5件を超えたら件数を返す
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	public String getKoukaiKokyakuName(Integer companyCd, Integer reservationOshiraseId) {

		String ret = "";

		//件数
		int cnt = this.reservationOshiraseKokyakuDao.selectCntByOshiraseId(companyCd, reservationOshiraseId);

		if (cnt != 0 && cnt <= 5) {

			List<ReservationOshiraseKokyakuDto> list = this.reservationOshiraseKokyakuDao.selectNameByOshiraseId(companyCd, reservationOshiraseId, 5);

    		if (list != null) {
    			for (ReservationOshiraseKokyakuDto dto : list) {
    				ret += dto.getKyaName() + "/";
    			}
    		}

    		if (!GrStr.isBlank(ret)) {
    			ret = ret.substring(0, ret.lastIndexOf("/"));
    		}
		} else {
			ret = cnt + " 名";
		}

		return ret;
	}

	/**
	 * 所属店舗リスト
	 *
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	public List<OfficeDto> getOfficeDtoList(Integer companyCd, String haUserId) {

		return this.officeDao.selectByUserId2(companyCd, haUserId);
	}

	/**
	 * 投稿スタッフリストの取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<FormListDto> getHansokuUserDtoList(Integer companyCd, Integer officeCd) {

		List<FormListDto> list = new ArrayList<FormListDto>();

		list.add(new FormListDto("選択してください", "0"));

		List<HansokuUserDto> hansokuUserDtoList = this.hansokuUserDao.selectAllowUserByOfficeCd(companyCd,officeCd, "29", "10");
		if (hansokuUserDtoList != null) {

			for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {
				list.add(new FormListDto(hansokuUserDto.getHaUserName(),hansokuUserDto.getHaUserId()));
			}
		}

		return list;
	}

	/**
	 * カテゴリリストの取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getCategoryMstDtoList(Integer companyCd) {

		List<FormListDto> list = new ArrayList<FormListDto>();

		List<ReservationOshiraseCategoryMstDto> reservationOshiraseCategoryMstDtoList = this.reservationOshiraseCategoryMstDao.selectByCompanyCd(companyCd);
		if (reservationOshiraseCategoryMstDtoList != null) {

			for (ReservationOshiraseCategoryMstDto reservationOshiraseCategoryMstDto : reservationOshiraseCategoryMstDtoList) {
				list.add(new FormListDto(reservationOshiraseCategoryMstDto.getRocCategoryName(),reservationOshiraseCategoryMstDto.getReservationOshiraseCategoryCd().toString()));
			}
		}

		return list;

	}

	/**
	 * 削除
	 * @param
	 * @return 削除件数
	 */
	public int delete(final List<ReservationOshiraseDto> oshiraseItems) throws IOException {

		int cnt = 0;
        for(ReservationOshiraseDto dto : oshiraseItems){

        	if(dto.isDelflg()) {
        		this.reservationOshiraseDao.deleteById(dto.getCompanyCd(), dto.getReservationOshiraseId());
        		cnt++;
        	}
        }

        //画像フォルダ削除
        for(ReservationOshiraseDto dto : oshiraseItems){

        	if(dto.isDelflg()) {
        		//本番フォルダ
        		String destDir =
        			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
        			HmConst.COMPANY_FOLDER_NAME + File.separator +
        			dto.getCompanyCd() + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_OSHIRASE_FOLDER_NAME + File.separator +
        			dto.getReservationOshiraseId() + File.separator;

        		//フォルダの削除
        		GrFile.del(destDir);
        	}
        }

        return cnt;
	}

	/**
	 * 投稿店舗、公開店舗に所属店舗以外があれば削除不可
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @param roToukouOfficeCd
	 * @param officeCdList
	 * @return true 削除可
	 */
	public boolean isDeleteable(Integer companyCd, Integer reservationOshiraseId, Integer roToukouOfficeCd, List<Integer> officeCdList) {

		if (officeCdList == null) {
			return false;
		}
		//投稿店舗が所属店舗に無い
		boolean existsFlg = false;
		for (Integer officeCd : officeCdList) {
			if (officeCd.equals(roToukouOfficeCd)) {
				existsFlg = true;
				break;
			}
		}

		if (existsFlg) {
			//所属店舗以外の公開店舗数
			int cnt = this.reservationOshiraseOfficeDao.selectCntByNotInOfficeCd(companyCd, reservationOshiraseId, officeCdList);
			if (cnt == 0) {
				return true;
			} else {
				return false;
			}

		} else {
			return false;
		}
	}

}
