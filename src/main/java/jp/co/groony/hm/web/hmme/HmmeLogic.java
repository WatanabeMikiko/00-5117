/**
 *
 */
package jp.co.groony.hm.web.hmme;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmLogic;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.ConsumptionTaxRateDao;
import jp.co.groony.hm.dao.EcPropertyDao;
import jp.co.groony.hm.dao.EcSessionCartGoodsAmountDao;
import jp.co.groony.hm.dao.EcSessionManagementDao;
import jp.co.groony.hm.dao.EcSiteLayoutUserCssDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.GoodsTaxDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KokyakuLoginDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesTaxKbnDao;
import jp.co.groony.hm.dto.EcPropertyDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsTaxDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesTaxKbnDto;
import jp.co.groony.hm.web.hmme.hmme001.BuyGoodsDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

import com.sun.org.apache.xerces.internal.impl.xpath.regex.ParseException;

/**
 * 画面ロジッククラスのサブシステム階層スーパークラス
 *
 */
public abstract class HmmeLogic extends HmLogic {

	/**
	 * 汎用マスタ共通DAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 顧客マスタ Dao
	 */
	public transient KokyakuLoginDao kokyakuLoginDao;

	/**
	 * 商品 Dao
	 */
	public transient GoodsDao goodsDao;

	/**
	 * セッション買い物カゴ Dao
	 */
	public transient EcSessionCartGoodsAmountDao ecSessionCartGoodsAmountDao;

	/**
	 * 商品グループ Dao
	 */
	public transient GoodsGroupDao goodsGroupDao;

	/**
	 * 店舗 Dao
	 */
	public transient OfficeDao officeDao;

	/**
	 * ECサイト用属性データ Dao
	 */
	public transient EcPropertyDao ecPropertyDao;
	public transient EcSessionManagementDao ecSessionManagementDao;

	/**
	 * ECサイトデザインレイアウトの店舗アップロードcss Dao
	 */
	public transient EcSiteLayoutUserCssDao ecSiteLayoutUserCssDao;

	/**
	 * 消費税率
	 */
	public ConsumptionTaxRateDao consumptionTaxRateDao;

	/**
	 * 売上税区分 Dao
	 */
	public transient SalesTaxKbnDao salesTaxKbnDao;

	/**
	 * 商品個別消費税 Dao
	 */
	public transient GoodsTaxDao goodsTaxDao;

	/**
	 * 商品リスト
	 */
	private List<BuyGoodsDto> buyGoodsDtoList;

	/**
	 * メール送信処理クラス(DI対象)
	 */
	public HmMailSender hmMailSender;

	/**
	 * 小計
	 */
	private Integer subtotal = 0;

	/**
	 * メールアドレス重複チェック
	 *
	 * @param 会社コード
	 * @param メールアドレス
	 * @return false:一意 true:重複 もしくは エラー
	 */
	public boolean isNotUniqueMailAddress(Integer companyCd, String mailAddress) {

		// 会社コード チェック
		if(null == companyCd){
			return true;
		}

		// パスワード入力必須チェック
		if(null == mailAddress){
			return true;
		}

		// 会社コード、メールアドレスで該当件数取得
		int count = this.kokyakuLoginDao.selectByCompanyCdMailAddressCount(companyCd, mailAddress);
		if(0 < count) {
			// 既に登録されているためエラー
			return true;
		}

		return false;
	}

	/**
	 * 会社コード、メールアドレスで最新の顧客マスタデータ取得
	 *
	 * @param 会社コード
	 * @param メールアドレス
	 * @return KokyakuLoginDto
	 */
	public KokyakuLoginDto getByCompanyCdMailAddressOrderUpd(Integer companyCd, String mailAddress) {

		// 会社コード チェック
		if(null == companyCd){
			return null;
		}

		// パスワード入力必須チェック
		if(null == mailAddress){
			return null;
		}

		List<KokyakuLoginDto> kokyakuList = this.kokyakuLoginDao.selectByCompanyCdMailAddressOrderUpd(companyCd, mailAddress);
		if(0 == kokyakuList.size())
			return null;

		// 最新データのみ取得する
		KokyakuLoginDto kyaDto = kokyakuList.get(0);

		return kyaDto;
	}

	/**
	 * ログイン処理
	 * ※ログインに失敗した場合はメッセージ例外を返却します。
	 *  SRuntimeException("Wapp0005") : ログインID未登録
	 *  SRuntimeException("Wapp0006") : パスワードが異なる
	 *  @param 会社コード
	 *  @param メールアドレス
	 *  @param パスワード
	 * @return ログインユーザ情報
	 * @throws SRuntimeException
	 */
	public KokyakuLoginDto loginProc(Integer companyCd, String mailAddress, String password) throws SRuntimeException {

		//会社コード チェック
		if(null == companyCd){
			throw new SRuntimeException("Wapp0009");
		}
		//パスワード入力必須チェック
		if(null == mailAddress || null == password){
			throw new SRuntimeException("Wapp0009");
		}

		// 会社コード、メールアドレスでユーザ取得
		List<KokyakuLoginDto> kyaList = this.kokyakuLoginDao.selectByCompanyCdMailAddressOrderUpd(companyCd, mailAddress);

		KokyakuLoginDto kyaDto;
		if(null == kyaList || 0 == kyaList.size()) {
			// メールアドレス未登録
    		throw new SRuntimeException("Wapp0005");
		} else {
			// 更新日付が最新のデータのみ処理対象とする。（同一メールアドレスが複数存在する場合は最新を対象とする）
			kyaDto = kyaList.get(0);
			if(true != password.equals(kyaDto.getKyaPass())) {
				// ログイン失敗
	    		throw new SRuntimeException("Wapp0006");
			}
		}
		return kyaDto;
	}



	/**
	 * 商品の取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param gdsGoodsId
	 * @return
	 */
	public GoodsDto getGoodsDto(HmmePage page, String gdsGoodsId) {

		// 返却用商品リスト
		GoodsDto goodsDto = null;

		//プレビュー時
		if (page.previewLayoutFlg) {
			goodsDto = goodsDao.selectNoLoginGoodsECPrice(page.eCompanyCd, page.eOfficeCd, gdsGoodsId);
		}
		//一見様許可時
		if (page.ecpNotRegularCustomer && page.getEcKokyakuLoginDto().getKokyakuCd() == null) {
			goodsDto = goodsDao.selectNoLoginGoodsECPrice(page.eCompanyCd, page.eOfficeCd, gdsGoodsId);
		}

		if (goodsDto == null) {
			goodsDto = goodsDao.selectGoodsECPrice(page.eCompanyCd, page.eOfficeCd, page.ecKokyakuLoginDto.getKokyakuCd(), gdsGoodsId);
		}

		// 税区分にて商品金額を計算する
		// 売上税区分Tから税区分を取得する
		String takKbn = salesTaxKbnDao.selectById(page.eCompanyCd, page.eOfficeCd, goodsDto.getGdsSalesKbn()).getTaxKbn();

		// 税区分が税込の場合は、そのままセット
		// 税区分が税抜の場合
		if (HmConst.TAX_KBN_ZEINUKI.equals(takKbn)) {

			Float goodsTax = 0.0f;
			GoodsTaxDto goodsTaxDto = goodsTaxDao.selectByCompanyCdGoodsId(page.eCompanyCd, gdsGoodsId);
			if (goodsTaxDto == null) {
				// 商品個別の消費税が取得できなかった場合、システム日付で消費税マスタより消費税を取得
				goodsTax = consumptionTaxRateDao.selectCtrRateByCompanyCdDate(page.eCompanyCd, new Timestamp(System.currentTimeMillis()));
			}
			else {
				goodsTax = goodsTaxDto.getGoodsTaxRate();
			}

			// 定価の計算
			BigDecimal b = new BigDecimal(goodsDto.getGddGoodsPrice());
			b = b.multiply(new BigDecimal(100 + goodsTax));
			b = b.divide(new BigDecimal(100), BigDecimal.ROUND_DOWN);
			goodsDto.setGddGoodsPrice(b.intValue());

			// 販売価格の計算
			b = new BigDecimal(goodsDto.getKgaGoodsPrice());
			b = b.multiply(new BigDecimal(100 + goodsTax));
			b = b.divide(new BigDecimal(100), BigDecimal.ROUND_DOWN);
			goodsDto.setKgaGoodsPrice(b.intValue());
		}

		return goodsDto;
	}

	/**
	 * 商品情報、小計を設定
	 * @param companyCd
	 * @param list
	 * @return
	 */
	public void initGoodsBasketDetail(Integer companyCd, Integer officeCd, List<BuyGoodsDto> list) {

		buyGoodsDtoList = new ArrayList<BuyGoodsDto>();

		//商品情報の取得（セッションには最小限の情報しか持たせてない）
		for (BuyGoodsDto buyGoodsDto : list) {
			GoodsDto goodsDto = goodsDao.selectById(companyCd, buyGoodsDto.getGdsGoodsId());

			GoodsGroupDto goodsGroupDto = goodsGroupDao.selectById(companyCd, buyGoodsDto.getGdsGoodsGroup());

			BuyGoodsDto detailBuyGoodsDto = new BuyGoodsDto();
			detailBuyGoodsDto.setCompanyCd(goodsDto.getCompanyCd());
			detailBuyGoodsDto.setGdsGoodsName(goodsDto.getGdsGoodsName());
			detailBuyGoodsDto.setGdsGoodsImage(goodsDto.getGdsGoodsImage());

			detailBuyGoodsDto.setGdsGoodsId(goodsDto.getGdsGoodsId());
			detailBuyGoodsDto.setGdsPublicGoodsCd(goodsDto.getGdsPublicGoodsCd());
			detailBuyGoodsDto.setKgaGoodsPrice(buyGoodsDto.getKgaGoodsPrice());
			detailBuyGoodsDto.setKgaPostageFreeFlg(buyGoodsDto.isKgaPostageFreeFlg());
			detailBuyGoodsDto.setAmount(buyGoodsDto.getAmount());

			detailBuyGoodsDto.setGdsGoodsGroup(goodsGroupDto.getGoodsGroup());
			detailBuyGoodsDto.setGdsGoodsGroupName(goodsGroupDto.getGoodsGroupName());

			detailBuyGoodsDto.setStockFlg(buyGoodsDto.isStockFlg());

			//商品備考
			detailBuyGoodsDto.setNoteList(buyGoodsDto.getNoteList());

			Double taxRate = getCtrRate(companyCd);
			if(null != goodsDto.getGdsGoodsTaxCd()) {
				GoodsTaxDto goodTaxDto = goodsTaxDao.selectById(goodsDto.getGdsGoodsTaxCd(), companyCd);
				if(null != goodTaxDto) {
					taxRate = goodTaxDto.getGoodsTaxRate().doubleValue();
				}
			}
			detailBuyGoodsDto.setConsumptionTaxRate(taxRate);

			SalesTaxKbnDto salesTaxKbnDto = salesTaxKbnDao.selectById(companyCd, officeCd, goodsDto.getGdsSalesKbn());
			detailBuyGoodsDto.setConsumptionTaxKbn(HmConst.TAX_KBN_ZEIKOMI);
			if(null != salesTaxKbnDto) {
				detailBuyGoodsDto.setConsumptionTaxKbn(salesTaxKbnDto.getTaxKbn());
			}

			// 非課税の場合は消費税は0
			if(HmConst.TAX_KBN_HIKAZEI.equals(salesTaxKbnDto.getTaxKbn())) {
				detailBuyGoodsDto.setConsumptionTaxRate(0.0);
			}
			// 消費税が0の場合は非課税
			if(0 == detailBuyGoodsDto.getConsumptionTaxRate()) {
				detailBuyGoodsDto.setConsumptionTaxKbn(HmConst.TAX_KBN_HIKAZEI);
			}

			buyGoodsDtoList.add(detailBuyGoodsDto);

			//小計
			subtotal = subtotal + (buyGoodsDto.getKgaGoodsPrice() * buyGoodsDto.getAmount());
		}

	}

	/**
	 * 都道府県名の取得
	 *
	 * @param kyaAddCd
	 * @return
	 */
	public String getAddName(String kyaAddCd) {

		if (GrStr.isBlank(kyaAddCd)) {
			return "";
		}
		HanyouMastDto hanyouMastDto = hanyouMastDao.selectById(HmConst.HCD_AREA_CD, kyaAddCd);

		return hanyouMastDto.getItemName();
	}

	/**
	 * 会社名の取得
	 * @param companyCd
	 * @return
	 */
	public String getOfficeName(Integer officeCd) {
		OfficeDto officeDto = officeDao.selectById(officeCd);

		if (officeDto != null) {
			return officeDto.getOfName();
		}

		return "";
	}

	/**
	 * 画像の取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 * @throws IOException
	 */
	public void setEcProperty(HmmePage page) throws IOException {


		//プレビュー時
		if (page.previewLayoutFlg) {

    		String srcPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) + HmConst.EC_SITE_DIR + "/" + "temp" + "/" + page.previewImageTmpDir + "/";
    		String realPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.EC_SITE_DIR + File.separator + "temp" + File.separator + page.previewImageTmpDir + File.separator;

    		List<File> fileList = null;
        	//ロゴ画像
    		fileList = null;
    		fileList = GrFile.getImgListInDir(realPath + HmConst.EC_TEMP_LOGO_DIR);
    		if (fileList != null && fileList.size() > 0) {
    			page.ecpLogoFileImage = srcPath + HmConst.EC_TEMP_LOGO_DIR + "/" + fileList.get(0).getName();
    		} else {
    			page.ecpLogoFileImage = null;
    		}
        	//店舗メイン画像
    		fileList = null;
    		fileList = GrFile.getImgListInDir(realPath + HmConst.EC_TEMP_MAINIMG_DIR);
    		if (fileList != null && fileList.size() > 0) {
    			page.ecpMainimgFileImage = srcPath + HmConst.EC_TEMP_MAINIMG_DIR + "/" + fileList.get(0).getName();
    		} else {
    			page.ecpMainimgFileImage = null;
    		}
        	//商品ノーイメージ画像
    		fileList = null;
    		fileList = GrFile.getImgListInDir(realPath + HmConst.EC_TEMP_NOIMAGE_DIR);
    		if (fileList != null && fileList.size() > 0) {
    			page.ecpNoimageFileImage = srcPath + HmConst.EC_TEMP_NOIMAGE_DIR + "/" + fileList.get(0).getName();
    		} else {
    			page.ecpNoimageFileImage = null;
    		}
        	//商品ノーイメージサムネイル画像
    		fileList = null;
    		fileList = GrFile.getImgListInDir(realPath + HmConst.EC_TEMP_NOIMAGE_S_DIR);
    		if (fileList != null && fileList.size() > 0) {
    			page.ecpNoimageSFileImage = srcPath + HmConst.EC_TEMP_NOIMAGE_S_DIR + "/" + fileList.get(0).getName();
    		} else {
    			page.ecpNoimageSFileImage = null;
    		}

			EcPropertyDto ecPropertyDto = ecPropertyDao.selectById(page.eCompanyCd, page.eOfficeCd);
			if (ecPropertyDto != null) {
            	//残り在庫表示数
            	page.ecpStockDisplayLimit = ecPropertyDto.getEcpStockDisplayLimit();
			}
		} else {

			EcPropertyDto ecPropertyDto = ecPropertyDao.selectById(page.eCompanyCd, page.eOfficeCd);

    		if (ecPropertyDto == null) {
            	page.ecpLogoFileImage = null;
            	page.ecpMainimgFileImage = null;
            	page.ecpNoimageFileImage = null;
            	page.ecpNoimageSFileImage = null;
    			return;
    		}

    		String srcPath =
    				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
    				HmConst.COMPANY_FOLDER_NAME + "/" +
    				page.eCompanyCd + "/" +
    				HmConst.EC_SITE_DIR + "/" + page.eOfficeCd;

        	//ロゴ画像
    		if (!GrStr.isBlank(ecPropertyDto.getEcpLogoFile())) {
    			page.ecpLogoFileImage = srcPath + "/" + ecPropertyDto.getEcpLogoFile();
    		} else {
    			page.ecpLogoFileImage = null;
    		}
        	//店舗メイン画像
    		if (!GrStr.isBlank(ecPropertyDto.getEcpMainimgFile())) {
    			page.ecpMainimgFileImage = srcPath + "/" + ecPropertyDto.getEcpMainimgFile();
    		} else {
    			page.ecpMainimgFileImage = null;
    		}
        	//商品ノーイメージ画像
    		if (!GrStr.isBlank(ecPropertyDto.getEcpNoimageFile())) {
    			page.ecpNoimageFileImage = srcPath + "/" + ecPropertyDto.getEcpNoimageFile();
    		} else {
    			page.ecpNoimageFileImage = null;
    		}
        	//商品ノーイメージサムネイル画像
    		if (!GrStr.isBlank(ecPropertyDto.getEcpNoimageSFile())) {
    			page.ecpNoimageSFileImage = srcPath + "/" + ecPropertyDto.getEcpNoimageSFile();
    		} else {
    			page.ecpNoimageSFileImage = null;
    		}

    		//レイアウト番号
    		if (ecPropertyDto.getEcpLayoutNo() != null) {
    			page.ecpLayoutNo = ecPropertyDto.getEcpLayoutNo();
    		} else {
    			page.ecpLayoutNo = 1;
    		}

    		//ユーザ登録cssファイル
    		page.layoutUserCssFile = ecSiteLayoutUserCssDao.selectLayoutCssFile(page.eCompanyCd, page.eOfficeCd, page.ecpLayoutNo);

        	//残り在庫表示数
        	page.ecpStockDisplayLimit = ecPropertyDto.getEcpStockDisplayLimit();
		}


		return;
	}

	/**
	 * メール送信
	 * エラー発生時に3回リトライ、リトライ間隔250ms
	 *
	 * @return
	 */
	protected boolean sendMail() {

		// 送信
		boolean exitFlg = false;
		int execCnt = 0;
		do {
    		try {
    			this.hmMailSender.sendSimpleMail();
    			exitFlg = true;
    		} catch (Exception e) {

    			exitFlg = false;
    			execCnt++;

    			try {
    				Thread.sleep(250);
    			} catch (Exception ee) {
				}
    		}
		} while (!exitFlg && execCnt < 3);

		return exitFlg;
	}

	/**
	 * @return buyGoodsDtoList
	 */
	public List<BuyGoodsDto> getBuyGoodsDtoList() {
		return buyGoodsDtoList;
	}

	/**
	 * @return subtotal
	 */
	public Integer getSubtotal() {
		return subtotal;
	}

	/**
	 * 商品グループリストの取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 */
	public List<GoodsGroupDto> getGoodsGroupDtoList(HmmePage page) {

		//プレビュー時
		if (page.previewLayoutFlg) {
			return goodsGroupDao.selectNoLoginECGoodsGroup(page.eCompanyCd, page.eOfficeCd);
		}

		//一見様許可時
		if(page.ecpNotRegularCustomer && page.getEcKokyakuLoginDto().getKokyakuCd() == null) {
			return goodsGroupDao.selectNoLoginECGoodsGroup(page.eCompanyCd, page.eOfficeCd);
		}
		return goodsGroupDao.selectECGoodsGroup(page.eCompanyCd, page.eOfficeCd, page.ecKokyakuLoginDto.getKokyakuCd());
	}
	/**
	 * 一見様許可状態取得
	 * @param eCompanyCd
	 * @param eOfficeCd
	 * @return
	 */
	public boolean isEcpNotRegularCustomer(Integer eCompanyCd, Integer eOfficeCd) {

		EcPropertyDto ecPropertyDto = this.ecPropertyDao.selectById(eCompanyCd, eOfficeCd);
		if (ecPropertyDto == null) {
			return false;
		}
		return ecPropertyDto.isEcpNotRegularCustomer();

	}
	/**
	 * ECサイトプロパティ取得
	 * @param eCompanyCd
	 * @param eOfficeCd
	 * @return
	 */
	public EcPropertyDto selectEcPropertyById(Integer eCompanyCd, Integer eOfficeCd) {

		return this.ecPropertyDao.selectById(eCompanyCd, eOfficeCd);

	}

	/**
	 * 購入商品をDBから削除（セッション単位）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param sessionId
	 */
	public void delGooodsFromSessionDBCartBySession(Integer companyCd, Integer officeCd, String sessionId) {

		ecSessionCartGoodsAmountDao.deleteGoodsBySessionId(companyCd, officeCd, sessionId);

	}

	/**
	 * オートログイン用のクッキーを消去する
	 * @param page
	 */
	public void clearEcSessionManagementFromCookie(HmmePage page) {
		setCookie(page.response, HmmePage.COOKIE_SESSION_MANAGEMENT, 0, null);
	}

	/**
	 * クッキー作成共通関数
	 * @param response
	 * @param cookieName
	 * @param aliveTime
	 * @param setValue
	 */
	protected void setCookie(HttpServletResponse response, String cookieName, int aliveTime, String setValue) {

		// クッキー作成
		Cookie cookie = new Cookie(cookieName, setValue);

		// 生存時間
		cookie.setMaxAge(aliveTime);

		// ドメイン設定判定
		String domain = this.hmCommonLogic.getStrParam(null, null, "cookie_domain");
		if (false == GrStr.isBlank(domain)) {
			cookie.setDomain(domain);
		}

		// 暗号化された通信時のみcookieを使用するかどうかの設定
		if (true == "true".equals(this.hmCommonLogic.getStrParam(null, null, "cookie_secure_flg"))) {
			cookie.setSecure(true);
		} else {
			cookie.setSecure(false);
		}

		// パス設定
		cookie.setPath("/");

		// クッキー設定
		response.addCookie(cookie);
	}

	/**
	 * 消費税率の取得
	 *
	 * @param companyCd
	 * @return
	 */
	public Double getCtrRate(Integer companyCd) {

		Double rate = 0.0;
		try {
			rate = Double.parseDouble(consumptionTaxRateDao.selectCtrRate(companyCd).toString());
		} catch(ParseException e) {}
		return rate;
	}
}
