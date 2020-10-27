/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;



import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsGroupWorkDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 業務商品グループのメンテナンス
 * @author shirokawa
 *
 */
public class Hmma02426Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	//追加用項目
	/**
	 * 順序（追加用）
	 */
	@Required(target="doInsert")
	@NumberLength(integralMax=9, target="doInsert")
	@PageScope
	public Integer dspOrderForIns;
	/**
	 * 商品名（追加用）
	 */
	@Required(target="doInsert")
	@Length(maximum=100, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	@PageScope
	public String itemNameForIns;
	/**
	 * 選択店舗グループ
	 */
	@Required(target="doInsert")
	@PageScope
	public String insTenpoGroup;
	/**
	 * 選択店舗グループ名
	 */
	@PageScope
	public String selectInsTenpoGroupName;
	
	//一覧項目
	/**
	 * 業務商品グループリストインデックス
	 */
	@PageScope
	public int goodsGroupWorkIndex;
	/**
	 * 業務商品グループリスト
	 */
	@PageScope
	public List<GoodsGroupWorkDto> goodsGroupWorkItems;
	/**
	 * 業務商品グループ
	 */
	@PageScope
	public String goodsGroupWork;
	/**
	 * 業務商品グループ名
	 */
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	@PageScope
	public String goodsGroupWorkName;
	/**
	 * 表示順序
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	@PageScope
	public Integer dspOrder;
	/**
	 * 編集可否フラグ
	 */
	@PageScope
	public boolean editFlg;
	/**
	 * 店舗グループ
	 */
	@PageScope
	@Required(target="doUpdate")
	public Integer tenpoGroupNo;
	/**
	 * 店舗グループ(比較用)
	 */
	@PageScope
	public Integer tenpoGroupNoTemp;
	/**
	 * 店舗グループ名
	 */
	@PageScope
	public String tenpoGroupName;
	/**
	 * 表示用店舗グループ名
	 */
	@PageScope
	public String tenpoGroupNameDisp;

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
	 * 自分を除いた親店舗グループ格納リスト
	 */
	@SubapplicationScope
	public List<Integer> parentTenpoGroupList;

	/**
	 * 自分を含めた子店舗グループ格納リスト
	 */
	@PageScope
	public List<Integer> childTenpoGroupList;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02426Logic hmma02426Logic;
	
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02426";
	
	/**
	 * 店舗グループロジック
	 */
	public transient TenpoGroupLogic tenpoGroupLogic;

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
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}
		
		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma02426Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());
		
		//親店舗グループNO・子店舗グループNO設定
		this.famTenpoGroup();
		
		//初期店舗グループ設定
		if(GrStr.isBlank(this.insTenpoGroup)){
			this.insTenpoGroup = this.getHansokuUserDto().getTenpoGroupNo().toString();
		}
		
		//店舗グループ初期処理（追加用）
		this.initTenpoGroup(true);
		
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
		
		//商品グループの取得
		//自分を除いた親店舗のサイズが０＝全店　
		if(this.parentTenpoGroupList != null && this.parentTenpoGroupList.size() != 0){
			//店舗グループNOから取得
			this.goodsGroupWorkItems
				= this.hmma02426Logic.selGoodsGroupWorkByFamTgNo
									(this.getHansokuUserDto().getCompanyCd(),
										this.childTenpoGroupList,
										this.parentTenpoGroupList);
		}else{
			//会社コードから取得
			this.goodsGroupWorkItems
				= this.hmma02426Logic.selGoodsGroupWorkByCoCd
									(this.getHansokuUserDto().getCompanyCd());
		}
		
		return null;
	}
	
	/**
	 * 追加
	 * @return
	 */
	public Class doInsert(){
		
		//登録（汎用マスタ）
		this.hmma02426Logic.insGoodsGroupWorkIns(this);
		
		//自画面へ画面遷移（再読込による2重追加防止のためnullにしない）
		return Hmma02426Page.class;
	}
	
	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() {
		
		for (GoodsGroupWorkDto ggwDto : this.goodsGroupWorkItems) {
			if (ggwDto.isEditFlg()) {
				//更新
				this.hmma02426Logic.updGoodsGroupWork(ggwDto, this.getHansokuUserDto());
				this.hmma02426Logic.updGoodsWorkByTenpoGroupNo(ggwDto, this.getHansokuUserDto());
			}
		}

		//自画面へ画面遷移
		return Hmma02426Page.class;
	}
	
	/**
	 * 削除
	 * @return
	 */
	public Class doDelete() {
		
		//削除
		this.hmma02426Logic.delGoodsGroupWork(this.goodsGroupWorkItems.get(this.goodsGroupWorkIndex));
		
		return Hmma02426Page.class;
	}
	
	/**
	 * 権限設定
	 */
	private void setAuthority(){
		
	}
	
	/**
	 * 店舗グループ初期処理（追加の店舗選択用）
	 * groupFlg:true=グループ単位　false=単独店舗単位
	 */
	private void initTenpoGroup(boolean groupFlg){
		
		//店舗グループリスト取得
		List<TenpoGroupDto> tenpoGroupItems = 
			this.tenpoGroupLogic.getTenpoGroup(
					this.getHansokuUserDto().getCompanyCd(),	//会社コード
					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
					groupFlg,										//所属権限グループ表示
					groupFlg, 										//権限内店舗グループ表示
					true);										//権限内単独店舗表示
		
		//リストが存在しなかった場合NULLを設定してリターン
		if(tenpoGroupItems.size() == 0){
			this.insTenpoGroup = null;
			this.selectInsTenpoGroupName = null;
			this.kengenTenpoGroupKbn = null;
			return;
		}
		
		//権限店舗グループ区分セット
		this.kengenTenpoGroupKbn = this.tenpoGroupLogic.kengenTnpoGroupDto.getTenpoGroupKbn();
		
		//初期店舗グループセット
		TenpoGroupDto selTenpoGroupDto = null;		
		if( GrStr.isBlank(this.insTenpoGroup)  ){
			//選択店舗グループがNULLの場合、リストの先頭を設定
			selTenpoGroupDto = tenpoGroupItems.get(0);
		}else{
			//選択店舗グループが設定済みの場合、リスト内に選択店舗グループがあるか検索
			for(TenpoGroupDto tenpoGroupDto : tenpoGroupItems){
				if(this.insTenpoGroup.equals(tenpoGroupDto.getTenpoGroupNo().toString())){
					//リスト内に選択店舗グループがある場合、その店舗を設定
					selTenpoGroupDto = tenpoGroupDto;
					break;
				}
			}
			//リスト内に選択店舗グループがない場合、その店舗グループは選択できないため、リストの先頭を設定
			if(selTenpoGroupDto == null)selTenpoGroupDto = tenpoGroupItems.get(0);
		}
		
		//選択店舗グループNO設定
		this.insTenpoGroup = selTenpoGroupDto.getTenpoGroupNo().toString();
		
		//選択店舗グループ名設定
		this.selectInsTenpoGroupName = selTenpoGroupDto.getTenpoGroupName();
		
		//選択店舗グループ区分設定
//		this.selectTenpoGroupKbn = selTenpoGroupDto.getTenpoGroupKbn();
		
	}
	
	/**
	 * 親店舗グループNO・子店舗グループNO取得
	 * @return
	 */
	private void famTenpoGroup(){
		
		//親店舗用リスト
		this.parentTenpoGroupList = new ArrayList<Integer>();
		//子店舗用リスト
		this.childTenpoGroupList = new ArrayList<Integer>();
		
		//自分を含めた親店舗一覧を取得する。
		List<TenpoGroupDto> tnpList = this.tenpoGroupLogic.getUpTenpoGroupList(this.getHansokuUserDto().getTenpoGroupNo());
		
		for(TenpoGroupDto tgDto:tnpList){
			//自分を除いた親店舗情報を追加する。
			if(!tgDto.getTenpoGroupNo().equals(this.hansokuUserDto.getTenpoGroupNo())){
				this.parentTenpoGroupList.add(tgDto.getTenpoGroupNo());
			}
		}
		
		//自店舗の権限内にある店舗一覧を取得する。
		List<TenpoGroupDto> tgList =
			this.tenpoGroupLogic.getTenpoGroup(
					this.getHansokuUserDto().getCompanyCd(),
					this.getHansokuUserDto().getHaUserId(), true, true, true);
		
		for(TenpoGroupDto tgDto:tgList){
			this.childTenpoGroupList.add(tgDto.getTenpoGroupNo());
		}
		
	}
	
	/*----------------------------------------------*/
	/* 画面遷移メソッド								*/
	/*----------------------------------------------*/
	
	/**
	 * 商品一覧
	 * @return
	 */
	public Class doHmma02400() {
		
		return Hmma02400Page.class;
	}
	
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGgwRowStyleClass() {
		return (this.goodsGroupWorkIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}
	
	/**
	 * 一覧の店舗変更ボタン
	 * @return
	 */
	public String gettenpoSelectOnclick(){
		return "openTenpoGroupDialog(true,'"+this.goodsGroupWorkIndex+"',true);";
	}
	
//	/**
//	 * 更新
//	 * @return
//	 */
//	public String getupdateLinkOnclick(){
//		return "linkSubmit('includeChildBody:hmma02426Form:goodsGroupWorkItems:"+this.goodsGroupWorkIndex+":doUpdate');";
//	}
	
//	/**
//	 * 更新ボタン
//	 * @return
//	 */
//	public String getdoUpdateOnclick(){
//		return "return updateConfirm02426(" + this.goodsGroupWorkIndex + ");";
//	}
	
	/**
	 * 削除
	 * @return
	 */
	public String getdeleteLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma02426Form:goodsGroupWorkItems:"+this.goodsGroupWorkIndex+":doDelete');";
	}
	
	/**
	 * 店舗切り替えボタン表示可否
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup(){
		
		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}
		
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
	
	/**
	 * 業務商品グループ0件の場合true、それ以外false
	 * @return
	 */
	public boolean isGoodsGroupWorkItemsZero(){
		if(this.goodsGroupWorkItems == null || this.goodsGroupWorkItems.size() == 0)return true;
		return false;
	}
}
