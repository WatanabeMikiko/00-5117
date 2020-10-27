/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma009;

import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DmSenderDto;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * DM差出人詳細画面ページクラス
 * @author ikemoto
 *
 */
public class Hmma00902Page extends Hmma009Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * DM差出人コード（必須）
	 */
	@SubapplicationScope
	public Integer dmsNo;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	
	/**
	 * 会社名表示フラグ
	 */
	@PageScope
	public boolean dmsCoNameFlg;
	/**
	 * 会社名
	 */
	@PageScope
	public String dmsCoName;
	
	/**
	 * 部署・部課名表示フラグ
	 */
	@PageScope
	public boolean dmsBusyoFlg;
	/**
	 * 部署
	 */
	@PageScope
	public String dmsBusyo;
	/**
	 * 部課
	 */
	@PageScope
	public String dmsBuka;
	
	/**
	 * 名前表示フラグ
	 */
	@PageScope
	public boolean dmsNameFlg;
	/**
	 * 名前
	 */
	@PageScope
	public String dmsName;
	
	/**
	 * 住所表示フラグ
	 */
	@PageScope
	public boolean dmsAddressFlg;
	/**
	 * 郵便番号
	 */
	@PageScope
	public String dmsPostNo;
	
	/**
	 * 都道府県
	 */
	@PageScope
	public String dmsAddName;
	
	/**
	 * 住所１
	 */
	@PageScope
	public String dmsAddress1;
	/**
	 * 住所２
	 */
	@PageScope
	public String dmsAddress2;
	/**
	 * 住所３
	 */
	@PageScope
	public String dmsAddress3;
	
	/**
	 * 電話番号表示フラグ
	 */
	@PageScope
	public boolean dmsTelFlg;
	/**
	 * 電話番号
	 */
	@PageScope
	public String dmsTel;
	
	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分ss秒")
	public Timestamp regDate;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	/**
	 * DM差出人情報（更新用）
	 */
	@SubapplicationScope
	public DmSenderDto dmsDtoForUpd;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmma00902Logic hmma00902Logic;
	
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma009_hmma00902";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schDmsCoName,schDmsName,schDmsBusyo,schDmsBuka,pageNum00900,sortType00900,pageLimit00900")
	public Class doHmma00900() {

		//一覧画面に遷移
		return Hmma00900Page.class;
	}
	
	/**
	 * 変更画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="dmsDtoForUpd,schDmsCoName,schDmsName,schDmsBusyo,schDmsBuka,pageNum00900,sortType00900,pageLimit00900")
	public Class doHmma00903() {

		//変更画面に遷移
		return Hmma00903Page.class;
	}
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
		
		//画面入力パラメータチェック
		if(null == this.dmsNo) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		
		//DM差出人情報の取得
		this.dmsDtoForUpd = this.hmma00902Logic.selectById(
				this.getHansokuUserDto().getCompanyCd(), this.dmsNo);
		//ページにセット
		this.setInitPageInfo();
		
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
		this.setAuthority(PAGE_ID);
		
		return null;
	}
	
	/**
	 * 画面情報の初期設定
	 */
	private void setInitPageInfo(){
		
		//画面情報の初期設定
		
    	//会社名表示フラグ
    	this.dmsCoNameFlg = this.dmsDtoForUpd.isDmsCoNameFlg();
    	//会社名
    	this.dmsCoName = this.dmsDtoForUpd.getDmsCoName();
    	//部署・部課名表示フラグ
    	this.dmsBusyoFlg = this.dmsDtoForUpd.isDmsBusyoFlg();
    	//部署
    	this.dmsBusyo = this.dmsDtoForUpd.getDmsBusyo();
    	//部課
    	this.dmsBuka = this.dmsDtoForUpd.getDmsBuka();
    	//名前表示フラグ
    	this.dmsNameFlg = this.dmsDtoForUpd.isDmsNameFlg();
    	//名前
    	this.dmsName = this.dmsDtoForUpd.getDmsName();
    	//住所表示フラグ
    	this.dmsAddressFlg = this.dmsDtoForUpd.isDmsAddressFlg();
    	//郵便番号
    	this.dmsPostNo = this.dmsDtoForUpd.getDmsPostNo();
    	//都道府県
    	this.dmsAddName = this.dmsDtoForUpd.getDmsAddName();
    	//住所１
    	this.dmsAddress1 = this.dmsDtoForUpd.getDmsAddress1();
    	//住所２
    	this.dmsAddress2 = this.dmsDtoForUpd.getDmsAddress2();
    	//住所３
    	this.dmsAddress3 = this.dmsDtoForUpd.getDmsAddress3();
    	//電話番号表示フラグ
    	this.dmsTelFlg = this.dmsDtoForUpd.isDmsTelFlg();
    	//電話番号
    	this.dmsTel = this.dmsDtoForUpd.getDmsTel();
		
		this.regDate = this.dmsDtoForUpd.getRegDate();
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
	
}
