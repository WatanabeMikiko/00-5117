/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma024/Hmma02410Page.java,v 1.2 2010/08/02 10:02:33 anzawa Exp $
 * VERSION   : $Revision: 1.2 $
 * DATE      : $Date: 2010/08/02 10:02:33 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma040;

import java.io.IOException;
import java.math.BigDecimal;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EcSalesTemporaryDto;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 顧客詳細
 * @author ikemoto
 */
public class Hmma04002Page extends HmmaPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 仮売上番号
	 */
	@PageScope
	public BigDecimal ecstNo;

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer ecstOfficeCd;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * メールアドレス
	 */
	@PageScope
    public String ecstKyaMailAddress;

	/**
	 * 氏名（姓）
	 */
	@PageScope
    public String ecstKyaNameSei;

	/**
	 * 氏名（名）
	 */
	@PageScope
    public String ecstKyaNameMei;

	/**
	 * 氏名（フリガナ）
	 */
	@PageScope
    public String ecstKyaFurigana;

	/**
	 * 電話番号
	 */
	@PageScope
    public String ecstKyaTel1;

	/**
	 * 携帯番号
	 */
	@PageScope
    public String ecstKyaMTel1;

	/**
	 * 郵便番号
	 */
	@PageScope
    public String ecstKyaPostNo1;

	/**
	 * 都道府県
	 */
	@PageScope
    public String ecstKyaAddName;

	/**
	 * 市町村区
	 */
	@PageScope
    public String ecstKyaAddress1;

	/**
	 * 番地
	 */
	@PageScope
    public String ecstKyaAddress2;

	/**
	 * マンション・ビル名
	 */
	@PageScope
    public String ecstKyaAddress3;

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
	public transient Hmma04001Logic hmma04001Logic;

	/**
	 * 画面ID
	 */
	//private static final String PAGE_ID = "hmma_hmma024_hmma02410";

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

		EcSalesTemporaryDto ecSalesTemporaryDto = hmma04001Logic.getEcSalesTemporaryDto(getHansokuUserDto().getCompanyCd(), ecstOfficeCd, ecstNo);

    	//メールアドレス
        this.ecstKyaMailAddress = ecSalesTemporaryDto.getEcstKyaMailAddress();
    	//氏名（姓）
        this.ecstKyaNameSei = ecSalesTemporaryDto.getEcstKyaNameSei();
    	//氏名（名）
        this.ecstKyaNameMei = ecSalesTemporaryDto.getEcstKyaNameMei();
    	//氏名（フリガナ）
        this.ecstKyaFurigana = ecSalesTemporaryDto.getEcstKyaFurigana();
    	//電話番号
        this.ecstKyaTel1 = ecSalesTemporaryDto.getEcstKyaTel1();
    	//携帯番号
        this.ecstKyaMTel1 = ecSalesTemporaryDto.getEcstKyaMTel1();
    	//郵便番号
        this.ecstKyaPostNo1 = ecSalesTemporaryDto.getEcstKyaPostNo1();
    	//都道府県
        this.ecstKyaAddName = this.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, ecSalesTemporaryDto.getEcstKyaAddCd());
    	//市町村区
        this.ecstKyaAddress1 = ecSalesTemporaryDto.getEcstKyaAddress1();
    	//番地
        this.ecstKyaAddress2 = ecSalesTemporaryDto.getEcstKyaAddress2();
    	//マンション・ビル名
        this.ecstKyaAddress3 = ecSalesTemporaryDto.getEcstKyaAddress3();

		ecSalesTemporaryDto = null;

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

		return null;
	}

	/**
	 * 電話番号の有無
	 *
	 * @return
	 */
	public boolean isExistsEcstKyaTel1() {

		if (GrStr.isBlank(this.ecstKyaTel1)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 携帯番号の有無
	 *
	 * @return
	 */
	public boolean isExistsEcstKyaMTel1() {

		if (GrStr.isBlank(this.ecstKyaMTel1)) {
			return false;
		} else {
			return true;
		}
	}
}
