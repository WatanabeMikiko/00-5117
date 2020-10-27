/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmmh/hmmh001/Hmmh00100Page.java,v 1.1 2010/06/17 08:21:32 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/06/17 08:21:32 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmmh.hmmh001;

import java.sql.Timestamp;
import java.util.Calendar;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.OrderFormDto;
import jp.co.groony.hm.util.exception.HmmhSessionTimeoutException;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 注文入力
 * @author kakuta
 *
 */
public class Hmmh00100Page extends Hmmh001Page {
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	

	/**
	 * テーブル番号
	 */
	@PageScope
	@Length(minimum = 0, maximum = 10)
	@Required(target="doHmmh00101")
	public String tableNo;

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
	public Hmmh00100Logic hmmh00100Logic;
	
	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;
	
	/**
	 * オフィスコード
	 */
	@PageScope
	public Integer officeCd;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {
		
		if (this.getSessionCompanyCd() == null || this.getSessionOfficeCd() == null) {
			if (this.companyCd == null || this.officeCd == null) {
				return null;
			}
			this.setSessionCompanyCd(this.companyCd);
			this.setSessionOfficeCd(this.officeCd);
		}
				
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		
		if( null != this.exception ) {
			if( true == HmmhSessionTimeoutException.class.equals( this.exception.getClass() ) ) {
				this.clearMessages();
				FacesMessageUtil.addInfoMessage( "Eapp0031" );
			}
		}
		
		return null;
	}
				
	/**
	 * 担当選択画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="orderFormDto")
	public Class doHmmh00101() {
		
		this.orderFormDto = this.orderFormLogic.getOrderForm(
				this.getSessionCompanyCd(), this.getSessionOfficeCd(), this.tableNo);
		
		if (this.orderFormDto == null) {
			this.orderFormDto = new OrderFormDto();
			
			//会社コード
			this.orderFormDto.setCompanyCd(this.getSessionCompanyCd());
			//オフィスコード
			this.orderFormDto.setOfficeCd(this.getSessionOfficeCd());
			//テーブルNo
			this.orderFormDto.setTableNo(this.tableNo);
			//注文開始日時
			this.orderFormDto.setCheckInDate(new Timestamp(Calendar.getInstance().getTime().getTime()));
			//会計済みフラグ
			this.orderFormDto.setCheckOutFlag(Boolean.FALSE);
			//売上時消費税率
			this.orderFormDto.setConsumptionTaxRate(hmmh00100Logic.getCtrRate());
		}
		
		//担当選択画面に遷移
		return Hmmh00101Page.class;
	}
	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMH_LAYOUT_HTML;
	}
}
