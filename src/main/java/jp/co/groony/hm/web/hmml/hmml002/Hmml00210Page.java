/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 店舗変更画面
 */
package jp.co.groony.hm.web.hmml.hmml002;

import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmml.HmmlPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 *  PC用会員ページ － 店舗変更画面
 *
 * @author abe
 *
 */
public class Hmml00210Page extends HmmlPage {

	/**
	 * 店舗リスト
	 */
	@PageScope
	public List<OfficeDto> officeDtoItems;

	@PageScope
	public Integer officeDtoIndex;		// Teedaが使用

	@PageScope
	public String ofName;				// Teedaが使用

	public transient Hmml00210Logic hmml00210Logic;

	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {

		// スタイル指定
		this.hmmlDataDto.setStyleColor("shop");
		this.hmmlDataDto.setStyleName("white");

		this.hmmlDataDto.setDisplayReservation(false);	// レイアウト予約 非表示

		// 会社に所属する店舗を検索する
		officeDtoItems = hmml00210Logic.getOfficeDtoList(this.sCompanyCd);

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> prerender() {
		this.hasMessages = FacesMessageUtil.hasMessages();

		return null;
	}

	/**
	 * 予約URLパラメータを生成
	 *
	 */
	protected String getChangeOfficeUrlParam(Integer officeCd) {

		StringBuilder urlParam = new StringBuilder();
		urlParam.append("?sCompanyCd=");
		urlParam.append(this.sCompanyCd);
		urlParam.append("&sOfficeCd=");
		urlParam.append(officeCd);
		urlParam.append("&logoutStatus=");
		urlParam.append(this.logoutStatus);

		return urlParam.toString();
	}

	/**
	 * 店舗切替 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getdoChangeTopLinkHref() throws IOException {

		OfficeDto officeDto = this.officeDtoItems.get(this.officeDtoIndex);

		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml010/hmml01000.html" + getChangeOfficeUrlParam(officeDto.getOfficeCd());
	}

	/**
	 * 新規ご予約 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoReservTopHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml010/hmml01000.html" + this.getUrlParam();
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}

}
