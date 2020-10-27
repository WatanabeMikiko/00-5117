/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma024/Hmma024D7Page.java,v 1.2 2010/08/02 10:02:33 anzawa Exp $
 * VERSION   : $Revision: 1.2 $
 * DATE      : $Date: 2010/08/02 10:02:33 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 使用回数算出詳細
 * @author a.satou
 */
public class Hmma024D7Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * オフィス名
	 */
	@PageScope
	public String ofName;
	/**
	 * 表示用オフィス名
	 */
	@PageScope
	public String ofNameDisp;

	/**
	 * 業務商品名
	 */
	@SubapplicationScope
	public String goodsWorkNameDisp;

	/**
	 * 業務商品リスト
	 */
	@SubapplicationScope
	public List<GoodsWorkDetailsDto> goodsWorkDetailsDtoItems;

	public Integer goodsWorkDetailsDtoIndex;

	/**
	 * 商品明細リスト(業務商品名用)
	 */
	@SubapplicationScope
	public List<GoodsWorkDetailsDto> goodsWorkDetailsTempDtoItems;

	public Integer goodsWorkDetailsTempDtoIndex;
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
	 * 商品明細リストIndex
	 * POS端末有りのみ表示するので行の色を変える場合にgoodsDetailsIndexを使わず
	 * この変数を使う
	 */
	@PageScope
	public int dspIndex;

	/**
	 * 商品原価閲覧権限
	 */
	@PageScope
	public boolean authBrowseCost;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma024D7Logic hmma024D7Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma024D7";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェク	トの再設定
		this.setSessionObjects();

		//選択中の単独店舗グループコードから店舗コード取得
		Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(this.getHansokuUserDto().getTenpoGroupNo());

		//使用回数算出－表示設定されている商品を取得
		this.goodsWorkDetailsTempDtoItems = hmma024D7Logic.selectGoodsGoodsWorkNameList(this.getHansokuUserDto().getCompanyCd(), schOfficeCd);

		//選択している業務商品名を設定
		for(GoodsWorkDetailsDto wDto : this.goodsWorkDetailsTempDtoItems){
			if(goodsId.equals(wDto.getGwdGoodsWorkId())){
				this.goodsWorkNameDisp = wDto.getGwGoodsWorkName();
				break;
			}
		}

		this.goodsWorkDetailsDtoItems = hmma024D7Logic.selectByTenpoGroup(this.getHansokuUserDto().getCompanyCd(), goodsId, this.getHansokuUserDto().getTenpoGroupNo());

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class prerender() throws IOException {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getGoodsDetailsrowClass() {

		String ret = (goodsWorkDetailsDtoIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
		return ret;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);
	}

	/**
	 * 表示設定表示
	 * 店舗設定の場合は表示、一括の場合は新規追加商品のみ表示
	 * @return
	 */
	public boolean isGoodsWorkUsageCountKbn(){

		if(this.goodsWorkDetailsDtoItems.get(goodsWorkDetailsDtoIndex).getGoodsWorkUsageCountKbn() == true){
			return true;
		} else {
			return false;
		}
	}
}
