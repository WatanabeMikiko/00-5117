/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmmh/hmmh001/Hmmh00102Page.java,v 1.1 2010/06/17 08:21:31 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/06/17 08:21:31 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmmh.hmmh001;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HanyouMastDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 顧客種別入力
 * @author kakuta
 *
 */
public class Hmmh00102Page extends Hmmh001Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	
	/**
	 * セール適応（表示）
	 */
	@SubapplicationScope
	public String saleDisp;
	
	/**
	 * セール適応フラグ
	 */
	@SubapplicationScope
	public Boolean saleFlg;
	
	/**
	 * 人数
	 */
	@SubapplicationScope
	@Required(target="doHmmh00103")
	@RegularExpression(pattern = "\\d*", target="doHmmh00103")
	public Integer headCount;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	
	/**
	 * 団体種別リスト
	 */
	@PageScope
	public List<ConsumerGroupKbnRow> consumerGroupKbnRowItems;	
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	

	/**
	 * 消費者種別
	 */
	public String consumerGroupKbn;
		
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	
	/**
	 * 団体種別インデックス
	 */
	public Integer consumerGroupKbnRowIndex;	
	
	/**
	 * 団体種別行
	 */
	public ConsumerGroupKbnRow consumerGroupKbnRow;	
	
	/**
	 * 団体種別列
	 */
	public List<HanyouMastDto> consumerGroupKbnColItems;
	
	/**
	 * 団体種別
	 */
	public HanyouMastDto consumerGroupKbnCol;
	
	/**
	 * 団体種別（アイテムコード）
	 */
	public String itemCd;
	
	/**
	 * 団体種別区分（アイテム名）
	 */
	public String itemName;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public Hmmh00102Logic hmmh00102Logic;
	
	/**
	 * 汎用マスタDTOリスト
	 */
	public List<HanyouMastDto> hanyouMastList;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {
		
		this.saleDisp = "現在セールはありません。";
		this.saleFlg = Boolean.TRUE;
		if ( this.saleFlg.booleanValue() ) {
			this.saleDisp = "現在セール適応中です。";
		} else {
			this.saleDisp = "セールを適用しない";
		}
		this.headCount = 1;
		
		this.hanyouMastList = 
			hmmh00102Logic.selectConsumerGroupKbn();
		
		this.consumerGroupKbnRowItems = hmmh00102Logic.setConsumerGroupKbnRowItems(this.hanyouMastList);
		
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		return null;
	}
				
	/**
	 * 注文情報入力画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="orderFormDto")
	public Class doHmmh00103() {
		
		this.orderFormDto.setSaleFlg(this.saleFlg);
		this.orderFormDto.setHeadCount(this.headCount);
		this.orderFormDto.setConsumerKbn(this.consumerGroupKbn);
		
		//注文情報入力画面に遷移
		return Hmmh00103Page.class;
	}
	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMH_LAYOUT_HTML;
	}
	
	/**
	 * 団体種別１件目
	 * @return
	 */
	public boolean getConsumerGroupFirst() {
		
		return consumerGroupKbnRowIndex == 0 ? true : false;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ								*
/*----------------------------------------------*/	

	/**
	 * ユーザID設定
	 * @return
	 */
	public String getSaleButtonValue() {	
		return this.saleFlg.booleanValue() ? "適用しない" : "適用する";
	}
	
	/**
	 * ユーザID設定
	 * @return
	 */
	public String getConsumerGroupOnclick() {
		return "doHmmh00103Submit('" + this.consumerGroupKbn + "');";
	}
}
