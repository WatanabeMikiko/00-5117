/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 */
package jp.co.groony.hm.web.layout.hmme;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.dto.EcPropertyDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.web.hmme.HmmePage;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * ECサイト レイアウト
 *
 * @author ikemoto
 *
 */
public abstract class HmmeLayoutPage extends HmmePage {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 商品グループリスト
	 */
	@PageScope
	public List<GoodsGroupDto> goodsGroupDtoItems;
	@PageScope
	public int goodsGroupDtoIndex;

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;

	/**
	 * ログインユーザ名
	 */
	@PageScope
	public String loginUserName;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient HmmeLayoutLogic hmmeLayoutLogic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 * @throws Exception
	 */
	public Class<? extends HmmePage> initialize() throws IOException {

    	//会社コード、オフィスコードをセッションから取得
    	getCompanyParamFromSession();

		officeName = hmmeLayoutLogic.getOfficeName(eOfficeCd);

    	//画像の取得
    	hmmeLayoutLogic.setEcProperty(this);

    	//レイアウト番号を保持
   		this.session.setAttribute(SESSION_ECP_LAYOUT_NO_NAME, this.ecpLayoutNo);

    	// フリースペース
    	EcPropertyDto ecPropertyDto = hmmeLayoutLogic.selectEcPropertyById(eCompanyCd, eOfficeCd);
    	ecpCommonHeaderFreeSpace = ecPropertyDto.getEcpCommonHeaderFreeSpace();
    	ecpCommonFooterFreeSpace = ecPropertyDto.getecpCommonFooterFreeSpace();
    	ecpCommonSidebarFreeSpace = ecPropertyDto.getEcpCommonSidebarFreeSpace();
    	ecpTopHeaderFreeSpace = ecPropertyDto.getEcpTopHeaderFreeSpace();
    	ecpTopFooterFreeSpace = ecPropertyDto.getEcpTopFooterFreeSpace();

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmePage> prerender() throws IOException{

    	//カテゴリリスト
    	goodsGroupDtoItems = hmmeLayoutLogic.getGoodsGroupDtoList(this);

    	//ログインユーザ名
    	if (ecKokyakuLoginDto.getKyaName() != null) {
        	loginUserName = ecKokyakuLoginDto.getKyaName();
    	} else if(ecKokyakuLoginDto.getKyaMailAddress() != null) {
        	loginUserName = ecKokyakuLoginDto.getKyaMailAddress();
    	} else {
    		loginUserName = "ゲスト";
    	}

		return null;
	}

	/**
	 * 商品グループの遷移先
	 * Layoutから移植
	 *
	 * @return
	 */
	public String getGoodsGroupSearchHref() {

		return "../hmme001/hmme00111.html?layoutSearchFlg=true&allGoodsGroup=false&searchKeyWord=&selGoodsGroup=" + goodsGroupDtoItems.get(goodsGroupDtoIndex).getGoodsGroup() + "&eCompanyCd=" + eCompanyCd + "&eOfficeCd=" + eOfficeCd;
	}

	/**
	 * 商品カテゴリ検索条件のcss
	 */
	public String getgoodsGroupLiStyleClass() {
		if (goodsGroupDtoItems != null) {

			return "ca" + goodsGroupDtoItems.get(goodsGroupDtoIndex).getGoodsGroup();
		} else {
			return "";
		}
	}


}
