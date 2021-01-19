/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.UserRoleDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.dto.UserRoleDto;

/**
 * RF値設定　ロジック
 * @author T.Anzawa
 *
 */
public class Hmma09081Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 販促ユーザDAO
	 */
	public transient HansokuUserDao hansokuUserDao;

	/**
	 * ユーザ職種DAO
	 */
	public transient UserRoleDao userRoleDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 販促ユーザの件数を取得
	 *
	 * @param companyCd 会社コード
	 */
	public int getHansokuUserCount(Integer companyCd, Integer tenpoGroupNo) {

		if (companyCd == null) throw new SRuntimeException("Eapp0003");

		return this.hansokuUserDao.selectCntByCompanyCd(companyCd, null,null,null,tenpoGroupNo, null, null);
	}

	/**
	 * 販促ユーザの一覧を取得
	 *
	 * @param companyCd   会社コード
	 * @param dispCntFrom 開始数
	 * @param dispCntTo   終了数
	 * @return
	 */
	public List<HansokuUserDto> getHansokuUserList(Integer companyCd, Integer tenpoGroupNo, Integer dispCntFrom, Integer dispCntTo) {

		if (companyCd == null) throw new SRuntimeException("Eapp0003");

		List<HansokuUserDto> hansokuUserList;
		if (dispCntFrom == null || dispCntTo == null) {
					hansokuUserList = this.hansokuUserDao.selectOnCompany(companyCd, null,null,null,tenpoGroupNo, HmConst.SORT_HA_USERNAME_ASC, null, null, null, null, null);
			} else {
				hansokuUserList = this.hansokuUserDao.selectOnCompany(companyCd, null,null,null,tenpoGroupNo, HmConst.SORT_HA_USERNAME_ASC, (dispCntFrom-1), (dispCntTo-dispCntFrom+1), null, null, null);
			}
		if (hansokuUserList == null) hansokuUserList = new  ArrayList<HansokuUserDto>();

		return hansokuUserList;
	}

	/**
	 * 対応可能人数の更新
	 * @param companyCd
	 * @param hansokuUserFullItems
	 */
	public void doReservationCapacityUpdate(Integer companyCd, List<HansokuUserDto> hansokuUserFullItems ) {

		List<HansokuUserDto> hansokuUserList
			= this.hansokuUserDao.selectOnCompany(companyCd, null,null,null,null, HmConst.SORT_HA_USERNAME_ASC, null, null, null, null, null);
		for (HansokuUserDto dtoInput : (List<HansokuUserDto>) hansokuUserFullItems) {
			for (HansokuUserDto dto : (List<HansokuUserDto>) hansokuUserList) {
				if (dtoInput.getHaUserId().equals(dto.getHaUserId())) {
					//変更されている場合更新する
					String dtoInputReservationCapacity = "";
					String dtoReservationCapacity = "";
					String dtoInputUserRoleCd = "";
					String dtoUserRoleCd = "";
					String dtoInputReservationCapacityWeb = "";
					String dtoReservationCapacityWeb = "";
					String dtoInputTreatmentAvailableFlg = "";
					String dtoTreatmentAvailableFlg = "";
					String dtoReservationWebPriority = "";
					String dtoInputReservationWebPriority = "";
					if (dtoInput.getReservationCapacity() != null) {
						dtoInputReservationCapacity = dtoInput.getReservationCapacity().toString();
					}
					if (dto.getReservationCapacity() != null) {
						dtoReservationCapacity = dto.getReservationCapacity().toString();
					}
					if (dtoInput.getUserRoleCd() != null) {
						dtoInputUserRoleCd = dtoInput.getUserRoleCd().toString();
					}
					if (dto.getUserRoleCd() != null) {
						dtoUserRoleCd = dto.getUserRoleCd().toString();
					}
					if (dtoInput.getReservationCapacityWeb() != null) {
						dtoInputReservationCapacityWeb = dtoInput.getReservationCapacityWeb().toString();
					}
					if (dto.getReservationCapacityWeb() != null) {
						dtoReservationCapacityWeb = dto.getReservationCapacityWeb().toString();
					}
					//施術可能
					if (dtoInput.getTreatmentAvailableFlg() != null) {
						dtoInputTreatmentAvailableFlg = dtoInput.getTreatmentAvailableFlg().toString();
					}
					if (dto.getTreatmentAvailableFlg() != null) {
						dtoTreatmentAvailableFlg = dto.getTreatmentAvailableFlg().toString();
					}
					if (dtoInput.getReservationWebPriority() != null) {
						dtoInputReservationWebPriority = dtoInput.getReservationWebPriority().toString();
					}
					if (dto.getReservationWebPriority() != null) {
						dtoReservationWebPriority = dto.getReservationWebPriority().toString();
					}
					if (!(dtoInputReservationCapacity.equals(dtoReservationCapacity)
							&& dtoInputUserRoleCd.equals(dtoUserRoleCd)
							&& dtoInputReservationCapacityWeb.equals(dtoReservationCapacityWeb)
							&& dtoInputTreatmentAvailableFlg.equals(dtoTreatmentAvailableFlg)
							&& dtoReservationWebPriority.equals(dtoInputReservationWebPriority))) {
						this.hansokuUserDao.update(dtoInput);
					}
				}
			}
		}
	}

	public List<FormListDto> getUserRoleList(Integer companyCd) {

		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		List<UserRoleDto> userRoleDtoList = userRoleDao.selectByCompanyCd(companyCd);

        for(UserRoleDto userRoleDto : (List<UserRoleDto>) userRoleDtoList)
        {
    		final FormListDto fldto = new FormListDto(userRoleDto.getUserRoleName(), userRoleDto.getUserRoleCd().toString());
    		formList.add(fldto);
        }

        return formList;
	}

	/**
	 * 店舗グループか単独店舗か判定する
	 * @param groupTenpoNo
	 * @return
	 */
	public boolean isTenpoGroupCheck(Integer groupTenpoNo) {
		TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectById(groupTenpoNo);
		if(HmConst.TENPO_GROUP_KBN_ONE.equals(tenpoGroupDto.getTenpoGroupKbn())){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * 販促ユーザの一覧を取得（スプレッドカスタマイズ）
	 *
	 * @param companyCd   会社コード
	 * @param dispCntFrom 開始数
	 * @param dispCntTo   終了数
	 * @return
	 */
	public List<HansokuUserDto> getHansokuUserListCst(Integer companyCd, Integer tenpoGroupNo, Integer dispCntFrom, Integer dispCntTo) {

		if (companyCd == null) throw new SRuntimeException("Eapp0003");

		List<HansokuUserDto> hansokuUserList;
		if (dispCntFrom == null || dispCntTo == null) {
				hansokuUserList = this.hansokuUserDao.selectOnCompany(companyCd, null,null,null,tenpoGroupNo, HmConst.SORT_HA_USER_DSP_ORDER_ASC, null, null, null, null, null);
			} else {
				hansokuUserList = this.hansokuUserDao.selectOnCompany(companyCd, null,null,null,tenpoGroupNo, HmConst.SORT_HA_USER_DSP_ORDER_ASC, (dispCntFrom-1), (dispCntTo-dispCntFrom+1), null, null, null);
			}
		if (hansokuUserList == null) hansokuUserList = new  ArrayList<HansokuUserDto>();

		return hansokuUserList;
	}


}
