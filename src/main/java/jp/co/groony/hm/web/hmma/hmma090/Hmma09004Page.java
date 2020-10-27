/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;



import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MemberRankDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 会員種別マスタ
 * @author ikemoto
 *
 */
public class Hmma09004Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/**
	 * 会員ランク名（追加用）
	 */
	@Required(target="doInsert")
	@Length(maximum=100, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	@PageScope
	public String memberRankNameIns;

	/**
	 * ランク（追加用）
	 */
	@Required(target="doInsert")
	@LongRange(minimum = 0, maximum = 9999, target="doInsert")
	@PageScope
	public Integer memberRankNumberIns;

	/**
	 * ランク有効期限有無（追加用）
	 */
	@Required(target="doInsert")
	@PageScope
	public boolean memberRankLimitFlgIns;

	/**
	 * 期限切れ間近のお知らせ日数（追加用）
	 */
	@LongRange(minimum = 0, maximum = 9999, target="doInsert")
	@PageScope
	public Integer memberRankNoticeDayIns;

	/**
	 * LiveMembersからの予約を許可（追加用）
	 */
	@Required(target="doInsert")
	@PageScope
	public boolean memberRankReservationFlgIns;


	/**
	 * 会員ランクリスト
	 */
	@PageScope
	public List<MemberRankDto> memberRankDtoItems;
	/**
	 * 会員ランクリストインデックス
	 */
	@PageScope
	public int memberRankDtoIndex;

	/**
	 * 会員ランクコード（リスト項目）
	 */
	@PageScope
	public String memberRankCd;

	/**
	 * 会員ランク名（リスト項目）
	 */
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	@PageScope
	public String memberRankName;

	/**
	 * ランク（リスト項目）
	 */
	@Required(target="doUpdate")
	@LongRange(minimum = 0, maximum = 9999, target="doUpdate")
	@PageScope
	public Integer memberRankNumber;

	/**
	 * ランク有効期限有無（リスト項目）
	 */
	@Required(target="doUpdate")
	@PageScope
	public boolean memberRankLimitFlg;

	/**
	 * 期限切れ間近のお知らせ日数（リスト項目）
	 */
	@LongRange(minimum = 0, maximum = 9999, target="doUpdate")
	@PageScope
	public Integer memberRankNoticeDay;

	/**
	 * LiveMembersからの予約を許可（リスト項目）
	 */
	@Required(target="doUpdate")
	@PageScope
	public boolean memberRankReservationFlg;





	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * 編集権限有無
	 */
	@PageScope
	public boolean lMServiceFuncEdit;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma09004Logic hmma09004Logic;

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

		//登録項目のクリア
		this.clearInsVal();

    	//LM設定の権限
    	this.hmma09004Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	//編集権限有無
    	this.lMServiceFuncEdit = this.hmma09004Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
    			"29", "18");

		return null;
	}

	/**
	 * 登録項目のクリア
	 */
	private void clearInsVal() {

		this.memberRankNumberIns = null;
		this.memberRankNameIns = null;
		this.memberRankLimitFlgIns = false;
		this.memberRankNoticeDayIns = null;
		this.memberRankReservationFlgIns = false;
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

		//会員ランクリストの取得
		if (this.memberRankDtoItems == null) {
			this.memberRankDtoItems = this.hmma09004Logic.getMemberRankDtoList(this.getHansokuUserDto().getCompanyCd());
		}

		return null;
	}

	/**
	 * 追加
	 */
	public Class doInsert(){

		//同順位のランクが登録済みならばエラー
		List<MemberRankDto> memberRankDtoList = this.hmma09004Logic.getMemberRankDtoList(this.getHansokuUserDto().getCompanyCd());
		for(MemberRankDto memberRankDto : memberRankDtoList){
			if (memberRankNumberIns.equals(memberRankDto.getMemberRankNumber())) {

				//メッセージ設定
				FacesMessageUtil.addInfoMessage("Eapp1985");
				return null;
			}
		}

		//登録
		this.hmma09004Logic.insMemberRank(this);

		//会員ランクリストの取得
		this.memberRankDtoItems = this.hmma09004Logic.getMemberRankDtoList(this.getHansokuUserDto().getCompanyCd());

		//登録項目のクリア
		this.clearInsVal();

		//メッセージ設定
		FacesMessageUtil.addInfoMessage("Iapp1989");

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() {

		//登録項目のクリア
		this.clearInsVal();

		//同順位のランクがあればエラー
		for(MemberRankDto memberRankDto_1 : this.memberRankDtoItems){
			for(MemberRankDto memberRankDto_2 : this.memberRankDtoItems){
				if (!memberRankDto_1.getMemberRankCd().equals(memberRankDto_2.getMemberRankCd())
						&& memberRankDto_1.getMemberRankNumber().equals(memberRankDto_2.getMemberRankNumber())) {

					//メッセージ設定
					FacesMessageUtil.addInfoMessage("Eapp1985");
					return null;
				}
			}
		}


		//リストの取得
		List<MemberRankDto> memberRankDtoList = this.hmma09004Logic.getMemberRankDtoList(this.getHansokuUserDto().getCompanyCd());
		for(MemberRankDto before_memberRankDto : memberRankDtoList){
			boolean existFlg = false;
			for(MemberRankDto memberRankDto : this.memberRankDtoItems){
				//更新
				if (before_memberRankDto.getMemberRankCd().equals(memberRankDto.getMemberRankCd())) {
					this.hmma09004Logic.updMemberRank(memberRankDto,this.getHansokuUserDto().getHaUserId());
					existFlg = true;
					break;
				}
			}

			//削除
			if (!existFlg) {
				this.hmma09004Logic.delMemberRank(before_memberRankDto);
			}
		}

		//会員ランクリストの取得
		this.memberRankDtoItems = this.hmma09004Logic.getMemberRankDtoList(this.getHansokuUserDto().getCompanyCd());

		FacesMessageUtil.addInfoMessage("Iapp1990");

		return null;

	}

	/**
	 * 削除
	 * @return
	 */
	public Class doDelete() {

		this.memberRankDtoItems.remove(this.memberRankDtoIndex);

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
	public String getmemberRankDelLinkOnclick(){
		return 	"linkSubmit('includeChildBody:hmma09004Form:memberRankDtoItems:" + this.memberRankDtoIndex + ":doDelete');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {

		String ret = HmConst.CLASS_CELL_RIGHT;

		//奇数行
		if((memberRankDtoIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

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
