/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma027/Hmma027Page.java,v 1.6 2010/09/06 08:40:40 anzawa Exp $
 * VERSION   : $Revision: 1.6 $
 * DATE      : $Date: 2010/09/06 08:40:40 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma027;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 目標管理画面
 * @author fukuie
 *
 */
public class Hmma027Page extends HmmaPage {

/*----------------------------------------------*/
/* 画面制御    										*/
/*----------------------------------------------*/

	/**
	 * 画面モード
	 */
	@SubapplicationScope
	public String screenMode;
	
	/**
	 * 期リスト
	 */
	@SubapplicationScope
	public List<FormListDto> periodItems;
	
	/**
	 * 期
	 */
	@Required
	@SubapplicationScope
	public String period;
		
	/**
	 * 期（表示用）
	 */
	@Required
	@SubapplicationScope
	public String periodLabel;
		
	/**
	 * 年格納Lst
	 */
	@SubapplicationScope
	public List<FormListDto> yearItems;
	
	/**
	 * 年
	 */
	@Required
	@SubapplicationScope
	public Integer year;

	/**
	 * 月格納Lst
	 */
	@SubapplicationScope
	public List<FormListDto> monthItems;
	
	/**
	 * 月
	 */
	@Required
	@SubapplicationScope
	public Integer month;
	
	
/*----------------------------------------------*/
/* 店舗グループ									*/
/*----------------------------------------------*/
	
	/**
	 * 検索条件店舗グループコード　［詳細（会計）以外］
	 */
	@SubapplicationScope
	@Required
	public String schTenpoGroup;
		
	/**
	 * 権限店舗グループ区分
	 */
	@PageScope
	public String kengenTenpoGroupKbn;
		
	/**
	 * 選択店舗グループ名
	 */
	@SubapplicationScope
	public String selectTenpoGroupName;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma027Logic hmma027Logic;
	
	/**
	 *　店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;
	
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	
	/**
	 * 店舗グループ初期処理
	 * groupFlg:true=グループ単位　false=単独店舗単位
	 */
	protected void initTenpoGroup(boolean groupFlg){
		
		//店舗グループリスト取得
		List<TenpoGroupDto> tenpoGroupItems = 
			this.tenpoGroupLogic.getTenpoGroup(
					this.getHansokuUserDto().getCompanyCd(),	//会社コード
					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
					groupFlg,									//所属権限グループ表示
					groupFlg, 									//権限内店舗グループ表示
					true);										//権限内単独店舗表示
		
		//リストが存在しなかった場合NULLを設定してリターン
		if(tenpoGroupItems.size() == 0){
			this.schTenpoGroup = null;
			this.selectTenpoGroupName = null;
			this.kengenTenpoGroupKbn = null;
			return;
		}
		
		//権限店舗グループ区分セット
		this.kengenTenpoGroupKbn = this.tenpoGroupLogic.kengenTnpoGroupDto.getTenpoGroupKbn();
		
		//初期店舗グループセット
		TenpoGroupDto selTenpoGroupDto = null;		
		if( GrStr.isBlank(this.schTenpoGroup)  ){
			//選択店舗グループがNULLの場合、リストの先頭を設定
			selTenpoGroupDto = tenpoGroupItems.get(0);
		}else{
			//選択店舗グループが設定済みの場合、リスト内に選択店舗グループがあるか検索
			for(TenpoGroupDto tenpoGroupDto : tenpoGroupItems){
				if(this.schTenpoGroup.equals(tenpoGroupDto.getTenpoGroupNo().toString())){
					//リスト内に選択店舗グループがある場合、その店舗を設定
					selTenpoGroupDto = tenpoGroupDto;
					break;
				}
			}
			//リスト内に選択店舗グループがない場合、その店舗グループは選択できないため、リストの先頭を設定
			if(selTenpoGroupDto == null)selTenpoGroupDto = tenpoGroupItems.get(0);
		}
		
		//選択店舗グループNO設定
		this.schTenpoGroup = selTenpoGroupDto.getTenpoGroupNo().toString();
		
		//選択店舗グループ名設定
		this.selectTenpoGroupName = selTenpoGroupDto.getTenpoGroupName();

	}

	/**
	 * 店舗グループ名設定処理
	 */
	protected void setTenpoGroupName(){
		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )
			this.selectTenpoGroupName = 
				this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();
	}

	/**
	 * 売上目標 画面モード 入力
	 * @return
	 */
	public boolean isScreenModeInput() {
		
		return HmConst.SALES_OBJECTIVES_INPUT_MODE.equals(this.screenMode);
		
	}	

	/**
	 * 売上目標 画面モード 編集
	 * @return
	 */
	public boolean isScreenModeEdit() {
		
		return HmConst.SALES_OBJECTIVES_EDIT_MODE.equals(this.screenMode);
		
	}	
	
	/**
	 * 売上目標 画面モード 確認
	 * @return
	 */
	public boolean isScreenModeView() {
		
		return HmConst.SALES_OBJECTIVES_VIEW_MODE.equals(this.screenMode);
		
	}	
}
