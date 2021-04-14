package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsOptionDto;
import jp.co.groony.hm.web.hmme.HmmePage;
import jp.co.groony.util.GrStr;
import jp.co.groony.hm.web.hmme.hmme000.Hmme00001Page;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ECサイト － 商品詳細画面
 *
 *  @author ikemoto
 *
 */
public class Hmme00104Page extends HmmePage {

	@PageScope
	public boolean selectListBox1DispOn = false;
	@PageScope
	public boolean selectListBox2DispOn = false;
	@PageScope
	public boolean selectListBox3DispOn = false;
	@PageScope
	public boolean selectListBox4DispOn = false;
	@PageScope
	public boolean selectListBox5DispOn = false;

	@PageScope
	public String selectBox1Title;
	@PageScope
	public String selectBox2Title;
	@PageScope
	public String selectBox3Title;
	@PageScope
	public String selectBox4Title;
	@PageScope
	public String selectBox5Title;

	public boolean selectBox1DispOn = false;
	public boolean selectBox2DispOn = false;
	public boolean selectBox3DispOn = false;
	public boolean selectBox4DispOn = false;
	public boolean selectBox5DispOn = false;

	public String selectBox1;
	public List<FormListDto> selectBox1Items;
	public String selectBox2;
	public List<FormListDto> selectBox2Items;
	public String selectBox3;
	public List<FormListDto> selectBox3Items;
	public String selectBox4;
	public List<FormListDto> selectBox4Items;
	public String selectBox5;
	public List<FormListDto> selectBox5Items;


	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

	/**
	 * 商品名
	 */
	@PageScope
	public String gdsGoodsName;

	/**
	 * 商品グループ
	 */
	@PageScope
	public String gdsGoodsGroup;

	/**
	 * 商品説明文
	 */
	@PageScope
	public String gdsGoodsText;

	/**
	 * 顧客グループ金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer kgaGoodsPrice;

	/**
	 * 商品金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer gddGoodsPrice;

	/**
	 * 画像リスト
	 */
	@PageScope
	public List<String> imageUrlList;

	/**
	 * 数量リスト
	 */
	@PageScope
	public List<FormListDto> amountItems;

	/**
	 * 商品グループ
	 */
	@PageScope
	public String goodsGroupName;

	/**
	 * 商品画像
	 */
	@PageScope
	public List<String> goodsImageItems;
	@PageScope
	public int goodsImageIndex;

	/**
	 * 最初の一枚
	 */
	@PageScope
	public String firstGoodsImage;

	/**
	 * 問い合わせメールアドレス（店舗）
	 */
	@PageScope
	public String coMailAddress;

	/**
	 * 送料無料フラグ
	 */
	@PageScope
	public boolean kgaPostageFreeFlg;

	/**
	 * 商品の在庫数
	 */
	@PageScope
	public Integer goodsStock;

	/**
	 * 商品フッタフリーペース
	 */
	@PageScope
	public String gdsFooterFreeSpace;

	/**
	 * 公開商品コード
	 */
	@PageScope
	public String gdsPublicGoodsCd;
	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/**
	 * 商品ID
	 */
	@PageScope
	public String gdsGoodsId;

	/**
	 * 数量
	 */
	@PageScope
	@Required(target="doHmme00105")
	public Integer amount;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmme00104Logic hmme00104Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
	 */
	public Class<? extends HmmePage> initialize() throws IOException {

		// 直接商品ページを開かれた場合用に一見様設定値を取得し直す
		ecpNotRegularCustomer = hmme00104Logic.isEcpNotRegularCustomer(eCompanyCd, eOfficeCd);
		session.setAttribute(SESSION_ECP_NOT_REGULAR_CUSTOMER, ecpNotRegularCustomer);

    	//会社コード、オフィスコードをセッションから取得
    	getCompanyParamFromSession();

		officeName = hmme00104Logic.getOfficeName(eOfficeCd);

    	//画像の取得
    	hmme00104Logic.setEcProperty(this);

    	// 直接hmme00104を開かれた場合のためセッションに値を保存する
    	setSessionParam();

		return null;
	}

	/**
	 * 描画前処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmePage> prerender() throws IOException  {

		// 一見様お断りかつ未ログイン時はメンテナンス中画面に遷移する
		Boolean logined = false;
		if (this.ecKokyakuLoginDto != null) {
			logined = this.ecKokyakuLoginDto.getKokyakuCd() == null ? false : true;
		}
		if (!this.ecpNotRegularCustomer && !logined) {
			return Hmme00001Page.class;
		}
    	//商品の取得
    	GoodsDto goodsDto = hmme00104Logic.getGoodsDto(this, gdsGoodsId);
    	//公開商品コード
    	gdsPublicGoodsCd = goodsDto.getGdsPublicGoodsCd();
    	//商品名
    	gdsGoodsName = goodsDto.getGdsGoodsName();
    	//商品グループ
    	gdsGoodsGroup = goodsDto.getGdsGoodsGroup();
    	//商品説明文
    	gdsGoodsText = goodsDto.getGdsGoodsText();
    	//顧客グループ金額
    	kgaGoodsPrice = goodsDto.getKgaGoodsPrice();
    	//商品金額
    	gddGoodsPrice = goodsDto.getGddGoodsPrice();
    	//送料無料フラグ
    	kgaPostageFreeFlg = goodsDto.isKgaPostageFreeFlg();

    	//数量
    	amountItems = hmme00104Logic.getAmountList();

    	//商品グループ
    	GoodsGroupDto goodsGroupDto = hmme00104Logic.getGoodsGroupDto(eCompanyCd, gdsGoodsGroup);
    	goodsGroupName = goodsGroupDto.getGoodsGroupName();

    	//商品画像
    	goodsImageItems = hmme00104Logic.getImageFileList(eCompanyCd, gdsGoodsId);
    	//最初の一枚
    	if (goodsImageItems != null && goodsImageItems.size() > 0) {
    		firstGoodsImage = goodsImageItems.get(0);
    	} else {

			//登録されたノーイメージ画像
    		if (!GrStr.isBlank(ecpNoimageFileImage)) {
    			firstGoodsImage = ecpNoimageFileImage;
    		} else {

        		//プレビュー時
        		if (this.previewLayoutFlg) {

    				firstGoodsImage = "../../../img/hmme/ec_site_layout/" + previewLayoutNo + "/" + HmConst.EC_GOODS_NO_IAMGE;
        		} else {

    				if (ecpLayoutNo != null) {
    					firstGoodsImage = "../../../img/hmme/ec_site_layout/" + ecpLayoutNo + "/" + HmConst.EC_GOODS_NO_IAMGE;
    				} else {
    					firstGoodsImage = "../../../img/hmme/ec_site_layout/1/" + HmConst.EC_GOODS_NO_IAMGE;
    				}
        		}
    		}
    	}

    	//タイトル
    	titleValue = gdsGoodsName + "(" + goodsGroupName + ")" + "│" + officeName;

    	//問い合わせメールアドレス
    	coMailAddress = hmme00104Logic.getToMailAddress(eOfficeCd);

    	//商品の在庫数
    	List<BuyGoodsDto> buyGoodsDtoList = getGoodsBasket();
    	goodsStock = hmme00104Logic.getGoodsStock(eCompanyCd, eOfficeCd, gdsGoodsId, buyGoodsDtoList, session.getId());
    	buyGoodsDtoList = null;

    	//商品フッタフリーペース
    	gdsFooterFreeSpace = goodsDto.getGdsFooterFreeSpace();

		//レイアウト情報設定
		this.setInfoForLayout();

		// 商品オプション設定表示
		List<GoodsOptionDto> itemList = hmme00104Logic.selectGoodsOption(eCompanyCd, gdsGoodsId);

		// 表示するチェックボックスまたはラジオボタンを作成
		createCheckBoxAndRadioList(itemList);

		return null;
	}

	/**
	 * チェックボックスやラジオボタンを作成
	 * @param itemList
	 */
	private String[] getElementList(GoodsOptionDto m) {
		return new String[] {
				m.getGdsoptTitleElement01(), m.getGdsoptTitleElement02(), m.getGdsoptTitleElement03(),
				m.getGdsoptTitleElement04(), m.getGdsoptTitleElement05(), m.getGdsoptTitleElement06(),
				m.getGdsoptTitleElement07(), m.getGdsoptTitleElement08(), m.getGdsoptTitleElement09(),
				m.getGdsoptTitleElement10() };
	}
	private void createCheckBoxAndRadioList(List<GoodsOptionDto> itemList) {
		if(itemList.size() == 0) return;
		ArrayList<List<FormListDto>> list = new ArrayList<List<FormListDto>>();
		ArrayList<String> title = new ArrayList<String>();
		boolean[] listDispOn = new boolean[itemList.size()];
		boolean[] radioDispOn = new boolean[itemList.size()];

		int index = 0;
		for(GoodsOptionDto m : itemList) {
			if(ShowType.NONDISP == ShowType.getShowType(m.getGdsoptTitleType())) continue;

			List<FormListDto> work = new ArrayList<FormListDto>();
			for(String s: getElementList(m)) {
				if(s == null) continue;
				work.add(new FormListDto(s,s));
			}
			list.add(work);
			title.add(m.getGdsoptTitle());

			if(ShowType.CHECKBOX == ShowType.getShowType(m.getGdsoptTitleType())) {
				listDispOn[index] = true;
				radioDispOn[index] = false;
			} else if(ShowType.RADIOBOX == ShowType.getShowType(m.getGdsoptTitleType())) {
				listDispOn[index] = false;
				radioDispOn[index] = true;
			}
			index++;
		}

		// フィールドメンバ変数に設定する。
		// 良いやり方があるのかもしれないが時間との兼ね合いでできなかったのでリファクタリング対象とする。
		selectBox1DispOn = listDispOn[0] || radioDispOn[0] ? true : false;
		selectBox2DispOn = listDispOn[1] || radioDispOn[1] ? true : false;
		selectBox3DispOn = listDispOn[2] || radioDispOn[2] ? true : false;
		selectBox4DispOn = listDispOn[3] || radioDispOn[3] ? true : false;
		selectBox5DispOn = listDispOn[4] || radioDispOn[4] ? true : false;
		if(selectBox1DispOn) selectListBox1DispOn = (listDispOn[0] ? true : false);
		if(selectBox2DispOn) selectListBox2DispOn = (listDispOn[1] ? true : false);
		if(selectBox3DispOn) selectListBox3DispOn = (listDispOn[2] ? true : false);
		if(selectBox4DispOn) selectListBox4DispOn = (listDispOn[3] ? true : false);
		if(selectBox5DispOn) selectListBox5DispOn = (listDispOn[4] ? true : false);

		for(int i = 0; i < list.size(); i++) {
			if(i == 0) selectBox1Items = list.get(i);
			if(i == 1) selectBox2Items = list.get(i);
			if(i == 2) selectBox3Items = list.get(i);
			if(i == 3) selectBox4Items = list.get(i);
			if(i == 4) selectBox5Items = list.get(i);
		}
		for(int i = 0; i < title.size(); i++) {
			if(i == 0) selectBox1Title = title.get(i)+":";
			if(i == 1) selectBox2Title = title.get(i)+":";
			if(i == 2) selectBox3Title = title.get(i)+":";
			if(i == 3) selectBox4Title = title.get(i)+":";
			if(i == 4) selectBox5Title = title.get(i)+":";
		}
	}

	/**
	 * 商品カゴに入れるボタン処理
	 * @return
	 */
	public Class<?> doHmme00105() {

    	//商品の在庫数
    	List<BuyGoodsDto> buyGoodsDtoList = getGoodsBasket();
    	goodsStock = hmme00104Logic.getGoodsStock(eCompanyCd, eOfficeCd, gdsGoodsId, buyGoodsDtoList, session.getId());
    	buyGoodsDtoList = null;

		//在庫不足
		if (!isNullStock()) {
    		if (goodsStock != null && goodsStock <= 0) {
    			throw new SRuntimeException("Eapp6027");
    		}
    		if (goodsStock != null && goodsStock < amount) {
    			String[] olist = new String[1];
    			olist[0] =String.valueOf(goodsStock);
    			throw new SRuntimeException("Eapp6026", olist);
    		}
		}

		//商品をカゴに入れる
		List<BuyGoodsDto> list = getGoodsBasket();
		BuyGoodsDto buyGoodsDto = new BuyGoodsDto();
		buyGoodsDto.setGdsGoodsId(gdsGoodsId);
		buyGoodsDto.setKgaGoodsPrice(kgaGoodsPrice);
		buyGoodsDto.setAmount(amount);
		buyGoodsDto.setGdsGoodsGroup(gdsGoodsGroup);
		buyGoodsDto.setKgaPostageFreeFlg(kgaPostageFreeFlg);
		buyGoodsDto.setStockFlg(!isNullStock());

		if(selectBox1 != null) {
			BuyGoodsOptionDto buyGoodsTitle = new BuyGoodsOptionDto();
			buyGoodsTitle.setTitle(selectBox1Title);
			buyGoodsTitle.setElement(selectBox1);
			buyGoodsDto.getNoteList().add(buyGoodsTitle);
		}
		if(selectBox2 != null) {
			BuyGoodsOptionDto buyGoodsTitle = new BuyGoodsOptionDto();
			buyGoodsTitle.setTitle(selectBox2Title);
			buyGoodsTitle.setElement(selectBox2);
			buyGoodsDto.getNoteList().add(buyGoodsTitle);
		}
		if(selectBox3 != null) {
			BuyGoodsOptionDto buyGoodsTitle = new BuyGoodsOptionDto();
			buyGoodsTitle.setTitle(selectBox3Title);
			buyGoodsTitle.setElement(selectBox3);
			buyGoodsDto.getNoteList().add(buyGoodsTitle);
		}
		if(selectBox4 != null) {
			BuyGoodsOptionDto buyGoodsTitle = new BuyGoodsOptionDto();
			buyGoodsTitle.setTitle(selectBox4Title);
			buyGoodsTitle.setElement(selectBox4);
			buyGoodsDto.getNoteList().add(buyGoodsTitle);
		}
		if(selectBox5 != null) {
			BuyGoodsOptionDto buyGoodsTitle = new BuyGoodsOptionDto();
			buyGoodsTitle.setTitle(selectBox5Title);
			buyGoodsTitle.setElement(selectBox5);
			buyGoodsDto.getNoteList().add(buyGoodsTitle);
		}
		list.add(buyGoodsDto);

		if (!previewLayoutFlg) {
    		//購入商品をDBに保存
    		hmme00104Logic.setGooodsToSessionDBCart(eCompanyCd, eOfficeCd, gdsGoodsId, amount, session.getId());
		}

		return Hmme00105Page.class;
	}

	/**
	 * 商品グループでの検索
	 * @return
	 */
	public String getGdsGoodsGroupHref() {

		//プレビュー時パラメータがたまに消えるのでパラメータに追加した
		//（商品検索した後に消える）
        String param = "";
		if (previewLayoutFlg != null) {
			param += "&previewLayoutFlg=" + previewLayoutFlg.toString();
		}
		if (previewLayoutNo != null) {
			param += "&previewLayoutNo=" + previewLayoutNo.toString();
		}
		if (previewLayoutTmpDir != null) {
			param += "&previewLayoutTmpDir=" + previewLayoutTmpDir.toString();
		}
		if (previewLayoutCssFile != null) {
			param += "&previewLayoutCssFile=" + previewLayoutCssFile.toString();
		}
		if (previewLayoutUserCssFlg != null) {
			param += "&previewLayoutUserCssFlg=" + previewLayoutUserCssFlg.toString();
		}
		if (previewImageTmpDir != null) {
			param += "&previewImageTmpDir=" + previewImageTmpDir.toString();
		}

		return "hmme00111.html?page00101=1&layoutSearchFlg=false&allGoodsGroup=false&searchKeyWord=&selGoodsGroup=" +
			gdsGoodsGroup + "&eCompanyCd=" + eCompanyCd + "&eOfficeCd=" + eOfficeCd + param;
	}

	/**
	 * 最初の1枚画像のurl
	 * @return
	 */
	public String getfirstGoodsImageSrc(){

		return firstGoodsImage;
	}

	/**
	 * 詳細画像のurl
	 * @return
	 */
	public String getGoodsImageSrc(){

		return goodsImageItems.get(goodsImageIndex);
	}

	/**
	 * 詳細画像のリンク
	 * @return
	 */
	public String getGoodsImageLinkHref(){

		return goodsImageItems.get(goodsImageIndex);
	}

	/**
	 * メールアドレスの有無
	 * @return
	 */
	public boolean isExistCoMailAddress() {

		if (GrStr.isBlank(coMailAddress)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * この商品の問い合わせ
	 * @return
	 */
	public String getAboutGoodsMailToHref() {

		return "mailto:" + coMailAddress;
	}

	/**
	 * 在庫有無
	 *
	 * @return
	 */
	public boolean isOutOfStock() {

		//在庫が設定されていない場合は在庫有り
		if (goodsStock == null) {
			return false;
		}
		if (goodsStock <= 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 在庫数が残り在庫表示数以下でtrue
	 *
	 * @return
	 */
	public boolean isUnderLimitStockDisplay() {

		if (ecpStockDisplayLimit == null) {
			return true;
		}

		if (goodsStock <= ecpStockDisplayLimit) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 在庫設定の有無
	 * @return
	 */
	public boolean isNullStock() {

		if (goodsStock == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 複数画像有り
	 *
	 * @return
	 */
	public boolean isMultiImage() {

		if (goodsImageItems != null && goodsImageItems.size() > 1) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		if (this.ecpLayoutNo == null) {
			getCompanyParamFromSession();
			try {
				this.hmme00104Logic.setEcProperty(this);
			} catch(IOException e) {
				// throwしない
			}
		}

		super.getLayout();

		if (this.isLayoutTemplate1()) {

			return HMME_LAYOUT_1_HTML;

		} else if (this.isLayoutTemplate2()) {

			return HMME_LAYOUT_2_HTML;

		} else if (this.isLayoutTemplate3()) {

			return HMME_LAYOUT_3_HTML;

		} else {

			return null;
		}
	}

	/**
	 * 商品コードの有無
	 *
	 * @return
	 */
	public boolean isNullGdsPublicGoodsCd() {

		if (GrStr.isBlank(gdsPublicGoodsCd)) {
			return true;
		} else {
			return false;
		}
	}
}

