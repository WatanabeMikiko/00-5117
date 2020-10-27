package jp.co.groony.hm.web.hmml.hmml020;

import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrStr;


/**
 * LiveMembersアプリ 系列店追加
 * @author shirokawa
 */
public class Hmml02009Page extends HmmlPage{

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 店舗数
	 */
	@PageScope
	public int officeCount;

	/**
	 * 店舗一覧
	 */
	@PageScope
	public List<Hmml02009OfficeDto> officeItems;

	/**
	 * 店舗一覧
	 */
	@PageScope
	public int officeIndex;

	/**
	 * 表示順序
	 */
	@PageScope
	public Integer dispOrder;

	/**
	 * 元々存在するフラグ
	 */
	@PageScope
	public boolean existFlag;

	/**
	 * チェックフラグ
	 */
	@PageScope
	public boolean checkFlag;

	/**
	 * オフィス名
	 */
	@PageScope
	public String ofName;

	/**
	 * 住所
	 */
	@PageScope
	public String ofAddress;

	/**
	 * 店舗紹介 最寄り駅
	 */
	@PageScope
	public String syoukaiMoyoriEkiText;

	/**
	 * 店舗紹介 営業時間
	 */
	@PageScope
	public String syoukaiEigiyouJikanText;

	/**
	 * 店舗紹介 定休日
	 */
	@PageScope
	public String syoukaiTeikilyuubiText;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml02009Logic hmml02009Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<?> initialize() {

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {

		//マルチログイン対応後この画面は廃止
		if(this.isLmappMultiLogin()){
			return Hmml02000Page.class;
		}

		this.lmappSetSessionStatus(false, this.hmml02009Logic);

		if(this.officeItems == null){
			this.officeItems = this.hmml02009Logic.getOfficeList(this.sCompanyCd, this.sKokyakuCd);
		}

		this.officeCount = this.officeItems.size();

		this.hasMessages = FacesMessageUtil.hasMessages();

		return null;
	}

	/**
	 * 完了
	 * @return
	 */
	public Class<? extends HmmlPage> doDone() throws SRuntimeException{

		if(!this.hmml02009Logic.isCheck(this.officeItems)){
			throw new SRuntimeException("Wapp5019");
		}

		this.hmml02009Logic.updateKokyakuLmappOffice(this.sCompanyCd, this.sKokyakuCd, this.officeItems);

		return Hmml02003Page.class;
	}

	/**
	 * ホーム
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml02003() {
		return Hmml02003Page.class;
	}

	/**
	 * HMMLアプリ用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout() {
		return HmConst.HMML_APP_LAYOUT_HTML;
	}

	/**
	 * アイキャッチ画像表示するか？
	 * @return
	 */
	public boolean isSyoukaiEyeCatchingImg(){
		return !GrStr.isBlank(this.officeItems.get(this.officeIndex).getSyoukaiEyeCatchingImgUrl());
	}

	/**
	 * アイキャッチ画像URL
	 * @return
	 */
	public String getSyoukaiEyeCatchingImgSrc(){
		return this.officeItems.get(this.officeIndex).getSyoukaiEyeCatchingImgUrl();
	}

}