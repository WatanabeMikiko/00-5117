package jp.co.groony.hm.web.hmme.hmme000;

import java.util.List;

import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dto.EcKokyakuLoginDto;
import jp.co.groony.hm.dto.EcPropertyDto;
import jp.co.groony.hm.dto.EcSessionManagementDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmme.HmmeLogic;
import jp.co.groony.hm.web.hmme.HmmePage;

/**
 *  ECサイト － ログイン画面 ロジック
 *
 * @author ikemoto
 *
 */
public class Hmme00000Logic extends HmmeLogic {

	/**
	 * 利用会社DAO
	 */
	public KounyuServiceDao kounyuServiceDao;

	/**
	 * ECサイトの契約有無
	 * @param companyCd
	 * @param serviceCd
	 * @return
	 */
	public boolean isEcSiteAble(Integer companyCd, String serviceCd) {
		KounyuServiceDto kounyuServiceDto = this.kounyuServiceDao.selectById(companyCd, serviceCd);
		if (kounyuServiceDto != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 *	対象店舗がECサイトか否か
	 * @param officeCd
	 * @return
	 */
	public boolean isEcSiteOffice(Integer officeCd) {

		OfficeDto officeDto = officeDao.selectById(officeCd);

		if (officeDto == null) {
			return false;
		}
		if (officeDto.isOfUseEcSite()) {

			return true;
		} else {
			return false;
		}
	}

	/**
	 *	ユーザ登録が有効か否か
	 * @param officeCd
	 * @return
	 */
	public boolean isEcpUserRegAble(Integer companyCd, Integer officeCd) {

		EcPropertyDto ecPropertyDto = ecPropertyDao.selectById(companyCd, officeCd);
		if (ecPropertyDto == null) {
			return false;
		}
		return ecPropertyDto.isEcpUserRegAbleFlg();
	}

	/**
	 * 一見様許可状態取得
	 * @param eCompanyCd
	 * @param eOfficeCd
	 * @return
	 */
	public boolean isEcpNotRegularCustomer(Integer eCompanyCd, Integer eOfficeCd) {

		EcPropertyDto ecPropertyDto = this.ecPropertyDao.selectById(eCompanyCd, eOfficeCd);
		if (ecPropertyDto == null) {
			return false;
		}
		return ecPropertyDto.isEcpNotRegularCustomer();

	}
	/**
	 * 遷移ページ定数
	 *
	 */
	protected enum GoToPage {
		TOP(1),
		LOGIN(2),
		;
		private int value;
		private GoToPage(int value) {
			this.value = value;
		}
		public static Integer getValue(GoToPage goToPage) {
			for(GoToPage m:values()) {
				if(m.value == goToPage.value) return m.value;
			}
			return null;
		}
	}
	/**
	 * 一見様許可、遷移前ページ、ログイン済を判定し次画面をログインorトップ画面判定を行う。
	 * @param ecpNotRegularCustomerOn 一見様許可
	 * @param logined ログイン済
	 * @param ecKokyakuLoginDto
	 * @return GoToPage 遷移ページ定数
	 */
	public GoToPage isGotoPage(Boolean ecpNotRegularCustomerOn, Boolean logined, EcKokyakuLoginDto ecKokyakuLoginDto) {

		if(!ecpNotRegularCustomerOn) {
    		// 一見様拒否の場合はログイン画面を表示する。
    		return GoToPage.LOGIN;
    	}

		if(ecKokyakuLoginDto.getKokyakuCd() != null) {
			// 一見様許可でログイン済みの場合
			return GoToPage.TOP;
		}

    	if(logined) {
    		// 一見様許可でサイト内でログイン、ログアウトボタンorリンクで遷移した場合
    		return GoToPage.LOGIN;
    	}

		return GoToPage.TOP;
	}

	/**
	 * オートログインの判定を行う
	 * @return
	 */
	public boolean setAutoLoginOn(Hmme00000Page page, String ec_session_id) {

		// 対象セッションIDがクッキーに保存されていない
		if(ec_session_id == null) {
			return false;
		}

		List<EcSessionManagementDto> ecSessionManagementDtoList = getEcSessionManagement(ec_session_id);

		// セッションに紐づくデータが１件以外の場合はログイン画面を表示することでfalseを返却する
		if(ecSessionManagementDtoList.size() != 1) {
			return false;
		}

		// doLoginで使用する変数にあらかじめ設定する。
		KokyakuLoginDto kya = this.kokyakuLoginDao.selectByKokyakuCd(ecSessionManagementDtoList.get(0).ecKokyakuCd);
		page.kyaMailAddress = kya.getKyaMailAddress();
		page.kyaPassword = kya.getKyaPass();

		return true;
	}

	/**
	 * セッション管理テーブルより該当顧客を取得する
	 * @param ec_session_id
	 * @return
	 */
	public List<EcSessionManagementDto> getEcSessionManagement(String ec_session_id) {
		return this.ecSessionManagementDao.selectBySession(ec_session_id);
	}

	/**
	 * オートログインする為にセッション管理テーブルに現在のセッションIDを登録する
	 * @param kyaDto
	 * @param page
	 * @return
	 */
	public void insertEcSessionManagementForDB(KokyakuLoginDto kyaDto, Hmme00000Page page) {

		EcSessionManagementDto ecSessionManagementDto = new EcSessionManagementDto();
		ecSessionManagementDto.ecKokyakuCd = kyaDto.getKokyakuCd();
		ecSessionManagementDto.ecSessionId = page.session.getId();
		this.ecSessionManagementDao.delete(ecSessionManagementDto.ecKokyakuCd);
		this.ecSessionManagementDao.insert(ecSessionManagementDto);

		return;
	}

	/**
	 * オートログインする為にセッション管理テーブルに現在のセッションIDを削除する
	 * @param ecKokyakuLoginDto
	 * @return
	 */
	public int deleteEcSessionManagementFromDB(EcKokyakuLoginDto ecKokyakuLoginDto) {
		return ecSessionManagementDao.delete(ecKokyakuLoginDto.getKokyakuCd());
	}

	/**
	 * オートログイン用のクッキーを発行する(30日間)
	 * @param page
	 */
	public void setEcSessionManagementForCookie(Hmme00000Page page) {
		setCookie(page.response, HmmePage.COOKIE_SESSION_MANAGEMENT, 60*60*24*30, page.session.getId());
	}


}
