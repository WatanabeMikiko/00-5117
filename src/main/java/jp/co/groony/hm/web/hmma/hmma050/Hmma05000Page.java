/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma050;

import java.io.IOException;
import java.util.List;

import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PortalDispGadgetDto;
import jp.co.groony.util.GrStr;

/**
 * マイポータル
 * @author ootsubo
 *
 */
public class Hmma05000Page extends Hmma050Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma05000Logic hmma05000Logic;
	
/*----------------------------------------------*/
/* 表示項目 									*/
/*----------------------------------------------*/	
	/**
	 * ガジェットリスト(列１)
	 */
	public List<PortalDispGadgetDto> pdg1Items;
	
	/**
	 * ガジェットリスト(列１) インデックス
	 */
	public int pdg1Index;
	
	/**
	 * ガジェットリスト(列２)
	 */
	public List<PortalDispGadgetDto> pdg2Items;
	
	/**
	 * ガジェットリスト(列２) インデックス
	 */
	public int pdg2Index;
	
	/**
	 * ガジェットリスト(列３)
	 */
	public List<PortalDispGadgetDto> pdg3Items;
	
	/**
	 * ガジェットリスト(列３) インデックス
	 */
	public int pdg3Index;
	
	/**
	 * ガジェット表示に関するタグ
	 */
	public String gadgetTags;
	
/*----------------------------------------------*/
/* 制御項目 									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* ajax処理パラメータ							*/
/*----------------------------------------------*/
	/**
	 * ガジェット位置情報
	 */
	public String dispInfo;
	
	/**
	 * 削除対象ガジェットコード
	 */
	public String delTargetGadgetCd;
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 保持項目										*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception, IOException, MessagingException {
		
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// 画面に表示する情報を取得
		this.settingDispData();

		return null;
	}
	
	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {
		
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// レイアウト情報設定
		this.setInfoForLayout();
		
		return null;
	}
	
	/**
	 * 画面に表示する情報を取得
	 *
	 */
	public void settingDispData() {
		
		// 1列目の表示ガジェットを取得
		this.pdg1Items = 
			this.hmma05000Logic.selectPortalDispGadget( 
					this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), PDG_DISP_COLUMN_1 );
		
		for( PortalDispGadgetDto pdgDto : this.pdg1Items ) {
			
			pdgDto.setGadgetTags(
					this.makeGadgetElement(
							pdgDto.getGadgetCd(), 
							pdgDto.getGadgetName(), 
							pdgDto.getGadgetLinkPath(), 
							pdgDto.getGadgetSrc(), 
							pdgDto.getGadgetWidth(), 
							pdgDto.getGadgetHeight() 
							)
						);
		}
		
		// 2列目の表示ガジェットを取得
		this.pdg2Items = 
			this.hmma05000Logic.selectPortalDispGadget( 
					this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), PDG_DISP_COLUMN_2 );
		
		for( PortalDispGadgetDto pdgDto : this.pdg2Items ) {
			
			pdgDto.setGadgetTags(
					this.makeGadgetElement(
							pdgDto.getGadgetCd(), 
							pdgDto.getGadgetName(), 
							pdgDto.getGadgetLinkPath(), 
							pdgDto.getGadgetSrc(), 
							pdgDto.getGadgetWidth(), 
							pdgDto.getGadgetHeight() 
							)
						);
		}
		
		// 3列目の表示ガジェットを取得
		this.pdg3Items = 
			this.hmma05000Logic.selectPortalDispGadget( 
					this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), PDG_DISP_COLUMN_3 );
		
		for( PortalDispGadgetDto pdgDto : this.pdg3Items ) {
			
			pdgDto.setGadgetTags(
					this.makeGadgetElement(
							pdgDto.getGadgetCd(), 
							pdgDto.getGadgetName(), 
							pdgDto.getGadgetLinkPath(), 
							pdgDto.getGadgetSrc(), 
							pdgDto.getGadgetWidth(), 
							pdgDto.getGadgetHeight() 
							)
						);
		}
	}
	
	/**
	 * ガジェット要素となるタグを生成
	 * @param gadgetCd
	 * @param gadgetName
	 * @param gadgetLinkPath
	 * @param gadgetSrc
	 * @param gadgetWidth
	 * @param gadgetHeight
	 * @return
	 */
	private String makeGadgetElement
	( final String gadgetCd, final String gadgetName, final String gadgetLinkPath, final String gadgetSrc,
			final Integer gadgetWidth, final Integer gadgetHeight ) {
		
		String ret = 
			"<div id=\""+gadgetCd+"\" class=\"groupItem\">" +
			"<div class=\"itemHeader\">" + gadgetName +
			"<a href=\"#\" class=\"closeEl\">[-]</a>" +
			( GrStr.isBlank( gadgetLinkPath ) == false ? "<a href=\""+gadgetLinkPath+"\">□</a>" : "" ) +
			"<a href=\"#\" class=\"deleteEl\">削除</a>" +
			"</div>" +
			"<div class=\"itemContent\">" +
			"<iframe src=\""+gadgetSrc+"\" width='"+gadgetWidth+"px' height='"+gadgetHeight+"px'></iframe>" +
			"</div>" +
			"</div>";
		
		return ret;
	}
	
/*----------------------------------------------*/
/* ajax処理										*/
/*----------------------------------------------*/
	/**
	 * ガジェットの位置情報を更新する。
	 */
	public void ajaxUpdGadgetDispInfo() {
		
		this.hmma05000Logic.updGadgetDispInfo( this );
	}
	
	/**
	 * ガジェットを削除する。
	 */
	public void ajaxDeleteGadgetDispInfo() {
		
		this.hmma05000Logic.delGadgetDispInfo( this );
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * ガジェット追加画面への遷移
	 */
	public Class doHmma05001() {
		return Hmma05001Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
}
