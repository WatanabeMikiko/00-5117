/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;



import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.UserRoleDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 職種のメンテナンス
 * @author ikemoto
 *
 */
public class Hmma09098Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/**
	 * 職種名（追加用）
	 */
	@Required(target="doInsert")
	@Length(maximum=100, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	@PageScope
	public String userRoleNameForIns;
	/**
	 * 予約担当者表示（追加用）
	 */
	@Required(target="doInsert")
	@PageScope
	public Boolean reservationDispForIns;

	/**
	 * 職種リストインデックス
	 */
	@PageScope
	public int userRoleDtoIndex;
	/**
	 * 職種リスト項目（職種コード）
	 */
	@PageScope
	public Integer userRoleCd;
	/**
	 * 職種リスト項目（職種名）
	 */
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	@PageScope
	public String userRoleName;
	/**
	 * 職種リスト項目（予約担当者表示）
	 */
	@Required(target="doUpdate")
	@PageScope
	public Boolean reservationDisp;
	/**
	 * 職種リスト
	 */
	@PageScope
	public List<UserRoleDto> userRoleDtoItems;

	/**
	 * 全てチェックフラグ
	 */
	@PageScope
	public boolean allChk;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma09098Logic hmma09098Logic;
	/**
	 * 画面ID
	 */
	//private static final String PAGE_ID = "hmma_hmma090_hmma09041";

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		//if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
		//	throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		//}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma09098Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//予約担当者表示
		if (reservationDispForIns == null) {
    		reservationDispForIns = true;
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		//職種リストの取得
		this.userRoleDtoItems = this.hmma09098Logic.getUserRoleDtoList(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * 追加
	 */
	public Class doInsert(){

		//登録
		this.hmma09098Logic.insUserRole(this);

		//入力領域のクリア
		this.userRoleNameForIns = null;
		this.reservationDispForIns = true;


		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() {

		//カード種類リストの取得
		List<UserRoleDto> tempUserRoleDtoItems = this.hmma09098Logic.getUserRoleDtoList(this.getHansokuUserDto().getCompanyCd());

		//変更されている場合のみ更新
		for(UserRoleDto userRoleDto : this.userRoleDtoItems){
			//同一エントリを検索する
			for(UserRoleDto tempUserRoleDto : tempUserRoleDtoItems){
				if(	userRoleDto.getCompanyCd().equals(tempUserRoleDto.getCompanyCd()) &&
					userRoleDto.getUserRoleCd().equals(tempUserRoleDto.getUserRoleCd()))
				{
					//変更されている場合更新する
					if(!(userRoleDto.getUserRoleName().equals(tempUserRoleDto.getUserRoleName()) &&
						userRoleDto.isReservationDisp().equals(tempUserRoleDto.isReservationDisp()) &&
						userRoleDto.getRegUser().equals(tempUserRoleDto.getRegUser()) &&
						userRoleDto.getRegDate().equals(tempUserRoleDto.getRegDate()) &&
						userRoleDto.getUpdUser().equals(tempUserRoleDto.getUpdUser()) &&
						userRoleDto.getTimestamp().equals(tempUserRoleDto.getTimestamp()) ))
					{
						//更新
						this.hmma09098Logic.updUserRole(userRoleDto,this.getHansokuUserDto().getHaUserId());
					}
					break;
				}
			}
		}

		FacesMessageUtil.addInfoMessage("Iapp1923");

		return null;

	}

	/**
	 * 削除
	 * @return
	 */
	public Class doDelete() {

		//削除
		this.hmma09098Logic.delUserRole(this.userRoleDtoItems.get(this.userRoleDtoIndex));

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * @return
	 */
	public String getUserRoleDelLinkOnclick(){
		return "linkUserRoleDelRow('"+ this.userRoleDtoIndex +"');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {

		String ret = HmConst.CLASS_CELL_RIGHT;

		//奇数行
		if((userRoleDtoIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
