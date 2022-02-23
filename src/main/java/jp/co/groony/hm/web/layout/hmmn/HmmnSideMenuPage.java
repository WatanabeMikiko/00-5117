/**
 *
 */
package jp.co.groony.hm.web.layout.hmmn;

import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.TantouEigyouDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.web.hmmn.hmmn001.Hmmn00100Page;
import jp.co.groony.hm.web.hmmn.hmmn001.Hmmn00101Page;
import jp.co.groony.hm.web.hmmn.hmmn001.Hmmn00111Page;
import jp.co.groony.hm.web.hmmn.hmmn002.Hmmn00201Page;
import jp.co.groony.hm.web.hmmn.hmmn002.Hmmn00202Page;
import jp.co.groony.hm.web.hmmn.hmmn002.Hmmn00206Page;
import jp.co.groony.hm.web.hmmn.hmmn003.Hmmn00300Page;
import jp.co.groony.hm.web.hmmn.hmmn004.Hmmn00400Page;
import jp.co.groony.hm.web.hmmn.hmmn004.Hmmn00401Page;
import jp.co.groony.hm.web.hmmn.hmmn004.Hmmn00402Page;
import jp.co.groony.hm.web.hmmn.hmmn004.Hmmn00403Page;
import jp.co.groony.hm.web.hmmn.hmmn004.Hmmn00404Page;
import jp.co.groony.hm.web.hmmn.hmmn004.Hmmn00405Page;
import jp.co.groony.hm.web.hmmn.hmmn004.Hmmn00406Page;
import jp.co.groony.hm.web.hmmn.hmmn005.Hmmn00500Page;
import jp.co.groony.hm.web.hmmn.hmmn006.Hmmn00600Page;
import jp.co.groony.hm.web.hmmn.hmmn007.Hmmn00700Page;
import jp.co.groony.hm.web.hmmn.hmmn008.Hmmn00800Page;
import jp.co.groony.hm.web.hmmn.hmmn010.Hmmn01000Page;

/**
 * @author Administrator
 *
 */
public class HmmnSideMenuPage {


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * システム共通ロジック
	 */
	public HmCommonLogic hmCommonLogic;

	/**
	 * 販売促進ユーザ（ログイン者）
	 * ※本コンポーネントはセッションスコープです。
	 */
	private HansokuUserDto hansokuUserDto;

	/**
	 * 共通DAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 担当営業ユーザ（ログイン者）
	 * ※本コンポーネントはセッションスコープです。
	 */
	public TantouEigyouDto tantouEigyouDto;

/*----------------------------------------------*/
/* 内部定数										*/
/*----------------------------------------------*/
	/**
	 * HMMNアプリケーション用アイコンファイル名
	 */
	private static final String APP_MENU_ICON = "hmmnAppMenuIcon.png";
	/**
	 * HMMN管理用アイコンファイル名
	 */
	private static final String MANAGER_MENU_ICON = "hmmnManagerMenuIcon.png";

	/**
	 * @return
	 */
	public Class initialize() {
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		return null;
	}

	/**
	 * １番目のメニューアイコン[ダイナミックプロパティ]
	 * @return
	 * @throws IOException
	 */
	public String getMenuIcon1Src() throws IOException{
		return this.hmCommonLogic.getImageUrl() + "hmmn/" + APP_MENU_ICON;
	}
	/**
	 * ２番目のメニューアイコン[ダイナミックプロパティ]
	 * @return
	 * @throws IOException
	 */
	public String getMenuIcon2Src() throws IOException{
		return this.hmCommonLogic.getImageUrl() + "hmmn/" + MANAGER_MENU_ICON;
	}

	/**
	 * システム利用者検索遷移
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 * @throws IOException
	 */
	public Class doFinishHmmn00100() throws IOException{

		return Hmmn00100Page.class;
	}
	/**
	 * 新規利用者登録遷移
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 * @throws IOException
	 */
	public Class doFinishHmmn00101() throws IOException{

		return Hmmn00101Page.class;
	}
	/**
	 * 契約報告遷移
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 * @throws IOException
	 */
	public Class doFinishHmmn00202() throws IOException{

		return Hmmn00202Page.class;
	}
	/**
	 * 追加・解約管理遷移
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 * @throws IOException
	 */
	public Class doFinishHmmn00206() throws IOException{

		return Hmmn00206Page.class;
	}
//	/**
//	 * 追加・解約報告遷移
//	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
//	 * @return
//	 * @throws IOException
//	 */
//	public Class doFinishHmma01600() throws IOException{
//
//		HansokuUserDto huDto =
//			this.hansokuUserDao.selectByIdPass(
//					HmConst.GROONY_COMPANY_CD,
//					HmConst.GROONY_ADMIN_USERID,
//					HmConst.GROONY_ADMIN_USERPASS );
//
//		this.hansokuUserDto.setCompanyCd(huDto.getCompanyCd());
//		this.hansokuUserDto.setHaUserId(huDto.getHaUserId());
//		this.hansokuUserDto.setHaUserName(huDto.getHaUserName());
//		this.hansokuUserDto.setHaPass(huDto.getHaPass());
//		this.hansokuUserDto.setHaUserMail(huDto.getHaUserMail());
//		this.hansokuUserDto.setHaUserImage(huDto.getHaUserImage());
//		this.hansokuUserDto.setHaUserBikou(huDto.getHaUserBikou());
//		this.hansokuUserDto.setRoleKbn(huDto.getRoleKbn());
//		this.hansokuUserDto.setInitServiceCd(huDto.getInitServiceCd());
//		this.hansokuUserDto.setInitPartId(huDto.getInitPartId());
//		this.hansokuUserDto.setInitKokyakuYoutoKbn(huDto.getInitKokyakuYoutoKbn());
//		this.hansokuUserDto.setRegUser(huDto.getRegUser());
//		this.hansokuUserDto.setRegDate(huDto.getRegDate());
//		this.hansokuUserDto.setUpdUser(huDto.getUpdUser());
//		this.hansokuUserDto.setTimestamp(huDto.getTimestamp());
//		this.hansokuUserDto.setInitMailApp( huDto.getInitMailApp() );
//		this.hansokuUserDto.setInitMailFolder( huDto.getInitMailFolder() );
//		this.hansokuUserDto.setGroonyAdminFlg( true );
//
//		return jp.co.groony.hm.web.hmma.hmma016.Hmma01600Page.class;
//	}
	/**
	 * 契約作業進捗遷移
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 * @throws IOException
	 */
	public Class doFinishHmmn00201() throws IOException{

		return Hmmn00201Page.class;
	}
	/**
	 * システム利用者検索遷移
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 * @throws IOException
	 */
	public Class doFinishHmmn00300() throws IOException{

		return Hmmn00300Page.class;
	}
	/**
	 * 業種登録進捗遷移
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 * @throws IOException
	 */
	public Class doFinishHmmn00400() throws IOException{

		return Hmmn00400Page.class;
	}
	/**
	 * 職業登録進捗遷移
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 * @throws IOException
	 */
	public Class doFinishHmmn00401() throws IOException{

		return Hmmn00401Page.class;
	}
	/**
	 * 業者登録進捗遷移
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 * @throws IOException
	 */
	public Class doFinishHmmn00500() throws IOException{

		return Hmmn00500Page.class;
	}

	/**
	 * 業者登録進捗遷移
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 * @throws IOException
	 */
	public Class doFinishHmmn00600() throws IOException{

		return Hmmn00600Page.class;
	}

	/**
	 * DTPデザイン登録遷移
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 * @throws IOException
	 */
	public Class doFinishHmmn00700() throws IOException{

		return Hmmn00700Page.class;
	}

	/**
	 * ログインメール進捗遷移
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 * @throws IOException
	 */
	public Class doFinishHmmn00111() throws IOException{

		return Hmmn00111Page.class;
	}

	/**
	 * 商品金額適用年月日登録遷移
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 * @throws IOException
	 */
	public Class doFinishHmmn00800() throws IOException{

		return Hmmn00800Page.class;
	}

	/**
	 * パラメータマスタ(会社単位)遷移
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 * @throws IOException
	 */
	public Class doFinishHmmn00402() throws IOException{

		return Hmmn00402Page.class;
	}

	/**
	 * 電子カルテ契約画面遷移
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 * @throws IOException
	 */
	public Class<?> doFinishHmmn01000() throws IOException{

		return Hmmn01000Page.class;
	}

	/**
	 * POSレジ情報一覧遷移
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 * @throws IOException
	 */
	public Class doFinishHmmn00403() throws IOException{

		return Hmmn00403Page.class;
	}

	/**
	 * groonyレセコン連携設定
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 * @throws IOException
	 */
	public Class<?> doFinishHmmn00404() throws IOException{

		return Hmmn00404Page.class;
	}

	/**
	 * 日別売上集計バッチ制御
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 * @throws IOException
	 */
	public Class<?> doFinishHmmn00405() throws IOException{

		return Hmmn00405Page.class;
	}

	/**
	 * @return hansokuUserDto
	 */
	public HansokuUserDto getHansokuUserDto() {
		return hansokuUserDto;
	}

	/**
	 * @param hansokuUserDto 設定する hansokuUserDto
	 */
	public void setHansokuUserDto(HansokuUserDto hansokuUserDto) {
		this.hansokuUserDto = hansokuUserDto;
	}

//	/**
//	 * システム利用者検索遷移先URL[ダイナミックプロパティ]
//	 * @return
//	 * @throws IOException
//	 */
//	public String getGoHmmn00100Href() throws IOException{
//
//		return this.hmCommonLogic.getViewUrl(HmConst.ABSOLUTE_PATH) + "hmmn/hmmn001/hmmn00100.html";
//	}
//	/**
//	 * 新規利用者登録遷移先URL[ダイナミックプロパティ]
//	 * @return
//	 * @throws IOException
//	 */
//	public String getGoHmmn00101Href() throws IOException{
//
//		return this.hmCommonLogic.getViewUrl(HmConst.ABSOLUTE_PATH) + "hmmn/hmmn001/hmmn00101.html";
//	}
//	/**
//	 * 契約報告遷移先URL[ダイナミックプロパティ]
//	 * @return
//	 * @throws IOException
//	 */
//	public String getGoHmmn00202Href() throws IOException{
//
//		return this.hmCommonLogic.getViewUrl(HmConst.ABSOLUTE_PATH) + "hmmn/hmmn002/hmmn00202.html";
//	}
//	/**
//	 * 追加・解約管理遷移先URL[ダイナミックプロパティ]
//	 * @return
//	 * @throws IOException
//	 */
//	public String getGoHmmn00206Href() throws IOException{
//
//		return this.hmCommonLogic.getViewUrl(HmConst.ABSOLUTE_PATH) + "hmmn/hmmn002/hmmn00206.html";
//	}
//	/**
//	 * 契約作業進捗遷移先URL[ダイナミックプロパティ]
//	 * @return
//	 * @throws IOException
//	 */
//	public String getGoHmmn00201Href() throws IOException{
//
//		return this.hmCommonLogic.getViewUrl(HmConst.ABSOLUTE_PATH) + "hmmn/hmmn002/hmmn00201.html";
//	}
//	/**
//	 * システム利用者検索遷移先URL[ダイナミックプロパティ]
//	 * @return
//	 * @throws IOException
//	 */
//	public String getGoHmmn00300Href() throws IOException{
//
//		return this.hmCommonLogic.getViewUrl(HmConst.ABSOLUTE_PATH) + "hmmn/hmmn003/hmmn00300.html";
//	}
//	/**
//	 * 業種登録進捗遷移先URL[ダイナミックプロパティ]
//	 * @return
//	 * @throws IOException
//	 */
//	public String getGoHmmn00400Href() throws IOException{
//
//		return this.hmCommonLogic.getViewUrl(HmConst.ABSOLUTE_PATH) + "hmmn/hmmn004/hmmn00400.html";
//	}

	/**
	 * ログインユーザが経理かどうかの判断
	 */
	public boolean isKeiri() {

		if( true == HmConst.TANTOU_ROLE_KBN_EIGYO.equals( this.tantouEigyouDto.getTaRole() ) ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * ログインユーザがメンテナンスかどうかの判断
	 */
	public boolean isMainte() {

		return HmConst.TANTOU_ROLE_KBN_MAINTE.equals( this.tantouEigyouDto.getTaRole());
	}

	/**
	 * パラメータマスタ(環境単位)遷移
	 * ※doFinishメソッドなのでサブアプリケーションスコープの内容はクリアされます。
	 * @return
	 * @throws IOException
	 */
	public Class doFinishHmmn00406() throws IOException{

		return Hmmn00406Page.class;
	}

}
