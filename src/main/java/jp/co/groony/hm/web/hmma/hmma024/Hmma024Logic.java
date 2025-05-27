/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;


import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import javax.imageio.ImageIO;

import org.seasar.framework.exception.SRuntimeException;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.HeaderFooter;
import com.lowagie.text.PageSize;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.AppFunctionCtrlDao;
import jp.co.groony.hm.dao.ApproachGoodsDao;
import jp.co.groony.hm.dao.CHanyouMastDao;
import jp.co.groony.hm.dao.CardTypeDao;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.GoodsStocktakingDetailsDao;
import jp.co.groony.hm.dao.GoodsWorkDao;
import jp.co.groony.hm.dao.GoodsWorkLinkDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KokyakuGroupGoodsAmountDao;
import jp.co.groony.hm.dao.KokyakuKanriGroupDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dao.ReceiptGroupingGoodsDao;
import jp.co.groony.hm.dao.SalesCreditDao;
import jp.co.groony.hm.dao.SupplierDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.AppFunctionCtrlDto;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.hm.dto.CardTypeDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsInManagementDetailsDto;
import jp.co.groony.hm.dto.GoodsInOutInputTempDto;
import jp.co.groony.hm.dto.GoodsStocktakingDetailsDto;
import jp.co.groony.hm.dto.GoodsStocktakingDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KokyakuGroupGoodsAmountDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.OrderListDetailsDto;
import jp.co.groony.hm.dto.ReceiptGroupingGoodsDto;
import jp.co.groony.hm.dto.SalesChargeTicketsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.hm.dto.SalesCreditDto;
import jp.co.groony.hm.dto.SupplierDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.dto.TicketPaymentDetailsDto;
import jp.co.groony.hm.dto.TicketPaymentDetailsDto.PaymentType;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

/**
 * 商品管理の機能階層スーパークラス
 * @author T.Anzawa
 *
 */
public class Hmma024Logic extends HmmaLogic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 汎用マスタ（会社単位）DAO
	 */
	public CHanyouMastDao cHanyouMastDao;

	/**
	 * 店舗グループDAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 商品グループDAO
	 */
	public GoodsGroupDao goodsGroupDao;

	/**
	 * POS管理DAO
	 */
	public transient PosSystemManageDao posSystemManageDao;

	/**
	 * 有効機能TBL DAO
	 */
	public AppFunctionCtrlDao appFunctionCtrlDao;

	/**
	 * 汎用マスタ
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 顧客グループごと商品料金
	 */
	public KokyakuGroupGoodsAmountDao kokyakuGroupGoodsAmountDao;

	/**
	 * 顧客管理グループ
	 */
	public KokyakuKanriGroupDao kokyakuKanriGroupDao;

	/**
	 * 商品棚卸明細DAO
	 */
	public GoodsStocktakingDetailsDao goodsStocktakingDetailsDao;

	/**
	 * 販売促進アプリユーザ
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 仕入先DAO
	 */
	public SupplierDao supplierDao;

	/**
	 * アプローチ商品TBL DAO
	 */
	public ApproachGoodsDao approachGoodsDao;

	/**
	 * 領収書区分商品DAO
	 */
	public ReceiptGroupingGoodsDao receiptGroupingGoodsDao;

	/**
	 * 業務商品紐付DAO
	 */
	public GoodsWorkLinkDao goodsWorkLinkDao;

	/**
	 * 業務商品DAO
	 */
	public GoodsWorkDao goodsWorkDao;

	/**
	 * 支払い電子マネー・クレジットカードDAO
	 */
	public SalesCreditDao salesCreditDao;

	/**
	 * カード種類DAO
	 */
	public CardTypeDao cardTypeDao;

	/**
	 * コースチケット部位アイコンフォルダー名
	 */
	public static final String COURCE_TIKET_FOLDER = "course_tickets";

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 汎用マスタ（会社単位）リスト取得
	 */
	public List<CHanyouMastDto> selCHanyouMastByHcd(final Integer companyCd, final String hanyouCd){

		return this.cHanyouMastDao.selectByHanyouCd(companyCd, hanyouCd);
	}

	/**
	 * 汎用マスタ（会社単位）更新
	 */
	public int updCHanyouMast(final CHanyouMastDto chmDto, final HansokuUserDto huDto ){

		//データ設定
		chmDto.setSysInfo(
				chmDto.getRegUser(), chmDto.getRegDate(), huDto.getHaUserId(), chmDto.getTimestamp());

		int updcnt = this.cHanyouMastDao.update(chmDto);

		return updcnt;
	}

	/**
	 * 商品グループ（会社単位）リスト取得
	 */
	public List<GoodsGroupDto> selGoodsGroupByCoCd(final Integer companyCd){

		List<GoodsGroupDto> gdsGrpItems = this.goodsGroupDao.selectByCoNo(companyCd);

		return gdsGrpItems;
	}

	/**
	 * 商品グループ（会社単位）リスト取得
	 * @param companyCd		会社コード
	 * @param parent		親店舗グループNOリスト
	 * @param child			子店舗グループNOリスト
	 */
	public List<GoodsGroupDto> selGoodsGroupByFamTgNo(final Integer companyCd,List<Integer> parent,List<Integer> child){

		List<GoodsGroupDto> gdsGrpItems = this.goodsGroupDao.selectByFamCoTenpoNo(companyCd,parent.toArray(new Integer[0]),child.toArray(new Integer[0]));

		return gdsGrpItems;
	}

	/**
	 * 店舗グループ名取得。店舗グループNOを比較用に設定
	 * @author shimajiri;2010/08/12
	 * @return
	 */
	public List<GoodsGroupDto> getGoodsAndTenpo(List<GoodsGroupDto> goodsList){

		for(GoodsGroupDto dto:goodsList){
			TenpoGroupDto groupDto = new TenpoGroupDto();

			groupDto = this.tenpoGroupDao.selectById(dto.getTenpoGroupNo());

			if (groupDto != null) {
				dto.setTenpoGroupName(groupDto.getTenpoGroupName());
			}
			dto.setTenpoGroupNoTemp(dto.getTenpoGroupNo());
		}

		return goodsList;
	}

	/**
	 * 店舗グループ名取得
	 * @param tenpoGroupNo 店舗グループNO
	 * @return 店舗グループ名
	 */
	public String getTenpoGroupName(Integer tenpoGroupNo){
		if(tenpoGroupNo == null) return null;
		return this.tenpoGroupDao.selectById(tenpoGroupNo).getTenpoGroupName();
	}

	/**
	 * ポイントシステム使用区分
	 * @param companyCd 会社コード
	 * @return
	 */
	public boolean getPointSystem(Integer companyCd) {

		return (this.posSystemManageDao.selectPointSystemCountByCompanyCd(companyCd) > 0) ? true : false;
	}

	/**
	 * ポイントシステム商品単位使用区分
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo	店舗グループNO
	 * @return
	 */
	public boolean getPointSystemGoods(Integer companyCd, Integer tenpoGroupNo) {

		return (this.posSystemManageDao.selectPointSystemGoodsCountByCompanyCdTenpoGroupNo(companyCd, tenpoGroupNo) > 0) ? true : false;
	}

	/**
	 * 有効機能の取得
	 * @param companyCd
	 * @return
	 */
	public String[] getAppFunctionCdArray(Integer companyCd){

		List<AppFunctionCtrlDto> dtoList = appFunctionCtrlDao.selectByCompanyCd(companyCd);
		List<String> list = new ArrayList<String>();

		for (AppFunctionCtrlDto dto : dtoList) {
			list.add(dto.getAppFunctionCd());
		}

		return (String[])list.toArray(new String[0]);
	}

	/**
	 * ECサイトの契約有無
	 * @param companyCd
	 * @return
	 */
	public boolean isEcSiteAble(Integer companyCd) {
		HanyouMastDto hanyouMastDto = hanyouMastDao.selectById(HmConst.HCD_EC_SERVICE_KEIYAKU, companyCd.toString());
		if (hanyouMastDto != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 顧客グループごと商品金額
	 * @param companyCd
	 * @return
	 */
	public List<KokyakuGroupGoodsAmountDto> selectByKgaGoodsId(Integer companyCd, String kgaGoodsId) {

		return kokyakuGroupGoodsAmountDao.selectByKgaGoodsId(companyCd, kgaGoodsId);
	}

	/**
	 * 顧客グループ取得
	 * @param companyCd
	 * @return
	 */
	public List<KokyakuKanriGroupDto> selectKokyakuGrpList(Integer companyCd) {

		return kokyakuKanriGroupDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 棚卸リスト印刷用PDF作成
	 * @param gsDto
	 * @param tmpFolder
	 * @param endFlg
	 * @param completed
	 * @param authBrowseCost
	 * @return
	 * @throws Exception
	 */
	public String createGoodsStocktakingListPdf(GoodsStocktakingDto gsDto, String tmpFolder, boolean endFlg, boolean completed, boolean authBrowseCost) throws Exception{
		//文字フォント（ゴシック11pt)の設定

		Font font_g11 = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),11);
		Font font_g8 = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),8);
		//タイトル行（表の1行目）の色の定義
		Color titleColor = new Color(217,217,217);
		//罫線の太さの定義
		float borderWidthNormal = 1f;
		float borderWidthBold = 2f;
		//１ページの件数の定義
		int pageSize = 20;
		//ページサイズの定義（A4縦で指定　A4横PageSize.A4.rotate()）
		Document doc = new Document(PageSize.A4, 50, 50, 50, 50);
		//ＰＤＦファイルの作成
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.GOODS_LIST_CHART_FOLDER_NAME + File.separator + tmpFolder;
		GrFile.makeDirectory(dir);
		PdfWriter pdfwriter = PdfWriter.getInstance(doc, new FileOutputStream(dir + File.separator + "goods_stocktaking_list.pdf"));
		//ヘッダータイトルの設定
		List<GoodsStocktakingDetailsDto> gsdList =
			this.goodsStocktakingDetailsDao.selectByGoodsStocktakingNo(
				gsDto.getCompanyCd(),
				gsDto.getOfficeCd(),
				gsDto.getGoodsStocktakingNo(),
				null, 0, 0
			);

		HansokuUserDto authUsr = this.hansokuUserDao.selectById(gsDto.getCompanyCd(), gsDto.getAuthUser());

		//ヘッダ文字列
		String tenpoName = "";
		TenpoGroupDto tgDto = this.tenpoGroupDao.selectByGroupKbn(gsDto.getOfficeCd());
		if(!(tgDto == null)){
			tenpoName = "店舗名:" + tgDto.getTenpoGroupName() + "　　";
		}
//		//商品区分
//		String salesKbn = "-" ;
//		if (gsdList != null && gsdList.size() > 0) {
//			if (HmConst.GOODS_SALES_KBN_SELL.equals(gsdList.get(0).getGoodsSalesKbn())) {
//				salesKbn = "店販";
//			} else if (HmConst.GOODS_SALES_KBN_WORK.equals(gsdList.get(0).getGoodsSalesKbn())) {
//				salesKbn = "業務";
//			}
//		}
//		String headerTitle = "棚卸リスト\n\n" + tenpoName + "作成日:" + GrDate.getSysDateTimeStr("yyyy/M/d") + "　　" + "商品区分:" + salesKbn + "\n";
		String headerTitle = "棚卸リスト\n\n" + tenpoName + "作成日:" + GrDate.getSysDateTimeStr("yyyy/M/d") + "\n";
		if(gsDto.getAuthDate() != null) {
			headerTitle += "完了日:" + GrDate.timestampToStr(gsDto.getGoodsStocktakingDate(), "yyyy/M/d");
			headerTitle += "　作業者:" + gsDto.getGoodsStocktakingTantouName();
			headerTitle += "　承認日:" + GrDate.timestampToStr(gsDto.getAuthDate(), "yyyy/M/d");
			if(authUsr == null) {
				headerTitle += "　承認者:" + HmConst.DELETED_USER + "\n";
			} else {
				headerTitle += "　承認者:" + authUsr.getHaUserName() + "\n";
			}
		}

		//ヘッダーの設定
		HeaderFooter header = new HeaderFooter(new Phrase( headerTitle, font_g11), false);
		header.setAlignment(Element.ALIGN_LEFT);
		header.setBorder(Rectangle.NO_BORDER);
		doc.setHeader(header);

		//フッターの設定
		HeaderFooter footer = new HeaderFooter(new Phrase("--"), new Phrase("--"));
		footer.setAlignment(Element.ALIGN_CENTER);
		footer.setBorder(Rectangle.NO_BORDER);
		doc.setFooter(footer);

		//テーブルの表示属性定義
		Map<Integer, Map<String, String>> tableDefine = new HashMap<Integer, Map<String, String>>();
		Map<String, String> row ;
		int cnt = 0 ;
		row = new HashMap<String, String>();
		row.put("labelName",	"商品コード");
		row.put("width",		"14");
		row.put("titleAlign",		Integer.toString(Element.ALIGN_LEFT));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"商品名");
		row.put("width",		"40");
		row.put("titleAlign",		Integer.toString(Element.ALIGN_LEFT));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"商品グループ");
		row.put("width",		"18");
		row.put("titleAlign",		Integer.toString(Element.ALIGN_LEFT));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"システム\n在庫数");
		row.put("width",		"10");
		row.put("titleAlign",		Integer.toString(Element.ALIGN_LEFT));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		if(authBrowseCost){
			row.put("labelName",	"在庫金額\n在庫原価");
		}else{
			row.put("labelName",	"在庫金額");
		}
		row.put("width",		"10");
		row.put("titleAlign",		Integer.toString(Element.ALIGN_LEFT));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"在庫数");
		row.put("width",		"10");
		row.put("titleAlign",		Integer.toString(Element.ALIGN_LEFT));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		if(authBrowseCost){
			row.put("labelName",	"在庫金額\n在庫原価");
		}else{
			row.put("labelName",	"在庫金額");
		}
		row.put("width",		"10");
		row.put("titleAlign",		Integer.toString(Element.ALIGN_LEFT));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"備考");
		row.put("width",		"18");
		row.put("titleAlign",		Integer.toString(Element.ALIGN_LEFT));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		int length = tableDefine.size() ;

		//表の出力
		PdfPTable table		= new PdfPTable(length);
		// 各セルの幅の設定
		int[] table_width	= new int[length];
		for(int i=0 ; i < length ; i++) {
			row = tableDefine.get(i) ;
			int width = Integer.parseInt(row.get("width")) ;
			table_width[i] = width ;
		}
		table.setWidths(table_width);
		//各ページの先頭表示行の設定
		table.setHeaderRows(1);
		//表の幅の設定
		table.setTotalWidth(500f);

		//タイトル出力
		for ( Integer key : tableDefine.keySet() ) {
			row = tableDefine.get( key );
			PdfPCell headerCell = new PdfPCell(new Phrase( row.get("labelName"), font_g8)) ;
			headerCell.setHorizontalAlignment(Integer.parseInt(row.get("titleAlign"))) ;
			headerCell.setBackgroundColor(titleColor) ;
			headerCell.setBorderWidthTop(Float.parseFloat(row.get("titleBorderWidthTop"))) ;
			headerCell.setBorderWidthBottom(Float.parseFloat(row.get("titleBorderWidthBottom"))) ;
			headerCell.setBorderWidthRight(Float.parseFloat(row.get("titleBorderWidthRight"))) ;
			headerCell.setBorderWidthLeft(Float.parseFloat(row.get("titleBorderWidthLeft"))) ;
			table.addCell(headerCell);
		}

		//出力の開始
		doc.open();

		//テーブル内データ作成
		int tableRow					= 0;		//処理対象の行数
		boolean prevGoodsGroupLastFlg	= false;	//罫線幅切替フラグ
		for( GoodsStocktakingDetailsDto gsdDto : gsdList ){
			//次行数へシフト
			tableRow++;
			//改ページの判定
			boolean newPage = (tableRow >= pageSize);
			//上下罫線幅の設定
			float borderWidthTop	= prevGoodsGroupLastFlg ? borderWidthBold / 2 : borderWidthNormal / 2;
			float borderWidthBottom	= newPage ? borderWidthNormal : borderWidthNormal / 2;
			int nextIndex			= gsdList.indexOf(gsdDto) + 1;
			prevGoodsGroupLastFlg	= false;
			GoodsStocktakingDetailsDto nextGsdDto = null;
			if(gsdList.size() > nextIndex){
				nextGsdDto = gsdList.get(nextIndex);
//				//商品区分が変われば改ページ
//				if( !gsdDto.getGoodsSalesKbn().equals(nextGsdDto.getGoodsSalesKbn()) ){
//					newPage = true;
//					borderWidthBottom = borderWidthNormal;
//				}else
				String goodsGroup = (gsdDto.getGoodsGroup() == null) ? "" : gsdDto.getGoodsGroup();
				String nextGoodsGroup = (nextGsdDto.getGoodsGroup() == null) ? "" : nextGsdDto.getGoodsGroup();
				if( !goodsGroup.equals(nextGoodsGroup) ){
					borderWidthBottom = borderWidthBold / 2;
					prevGoodsGroupLastFlg = true;
				}
			}else if(gsdList.size() == nextIndex){
				borderWidthBottom = borderWidthNormal;
			}

			LinkedList<String> cell_list = new LinkedList<String>();
			cell_list.add(gsdDto.getGdsPublicGoodsCd()) ;
			cell_list.add(gsdDto.getGoodsName()) ;
			cell_list.add(gsdDto.getGoodsGroupName()) ;
			cell_list.add(gsdDto.getGoodsStockCalcCnt().toString()) ;

			if(authBrowseCost){
				if(HmConst.GOODS_SALES_KBN_WORK.equals(gsdDto.getGoodsSalesKbn())){
					cell_list.add("-\n" + gsdDto.getGoodsStockCost().toString()) ;
				}else{
					cell_list.add(gsdDto.getGoodsStockMoney().toString() + "\n" + gsdDto.getGoodsStockCost().toString()) ;
				}
			}else{
				if(HmConst.GOODS_SALES_KBN_WORK.equals(gsdDto.getGoodsSalesKbn())){
					cell_list.add("-") ;
				}else{
					cell_list.add(gsdDto.getGoodsStockMoney().toString()) ;
				}
			}

			if (true == completed) {
				cell_list.add(gsdDto.getGoodsStockCnt().toString()) ;
			} else {
				cell_list.add("") ;
			}

			Integer goodsStockMoney = 0;
			Integer goodsStockCost = 0;

			if (true == completed) {
				goodsStockMoney = gsdDto.getGoodsStockCnt() * gsdDto.getGoodsPrice();
				goodsStockCost = gsdDto.getGoodsStockCnt() * gsdDto.getGoodsCost();
			}else{
				goodsStockMoney = gsdDto.getGoodsStockMoney();
				goodsStockCost = gsdDto.getGoodsStockCost();
			}

			if (true == completed) {
				if(authBrowseCost){
					if(HmConst.GOODS_SALES_KBN_WORK.equals(gsdDto.getGoodsSalesKbn())){
						cell_list.add("-\n" + goodsStockCost.toString()) ;
					}else{
						cell_list.add(goodsStockMoney.toString() + "\n" + goodsStockCost.toString()) ;
					}
				}else{
					if(HmConst.GOODS_SALES_KBN_WORK.equals(gsdDto.getGoodsSalesKbn())){
						cell_list.add("-") ;
					}else{
						cell_list.add(goodsStockMoney.toString()) ;
					}
				}
			}else{
				cell_list.add("") ;
			}
			cell_list.add(gsdDto.getGoodsStockNote()) ;

			for (int i = 0; i < cell_list.size(); i++) {
				PdfPCell cell = new PdfPCell(new Phrase(cell_list.get(i), font_g8));
				row = tableDefine.get( i );
				cell.setHorizontalAlignment(Integer.parseInt(row.get("dataAlign")));
				cell.setBorderWidthTop(borderWidthTop);
				cell.setBorderWidthBottom(borderWidthBottom);
				cell.setBorderWidthRight(Float.parseFloat(row.get("dataBorderWidthRight")));
				cell.setBorderWidthLeft(Float.parseFloat(row.get("dataBorderWidthLeft")));
				//高さ固定（2行分）
				cell.setFixedHeight(30f);
				if(!endFlg){
					cell.setPaddingTop(5);
					cell.setPaddingBottom(8);
				}
				table.addCell(cell);
			}

			//改ページ処理
			if (newPage) {

        		//ヘッダ文字列
//        		//商品区分
//        		salesKbn = "-" ;
//    			if (nextGsdDto != null && HmConst.GOODS_SALES_KBN_SELL.equals(nextGsdDto.getGoodsSalesKbn())) {
//    				salesKbn = "店販";
//    			} else if (nextGsdDto != null && HmConst.GOODS_SALES_KBN_WORK.equals(nextGsdDto.getGoodsSalesKbn())) {
//    				salesKbn = "業務";
//    			}
//    			headerTitle = "棚卸リスト\n\n" + tenpoName + "作成日:" + GrDate.getSysDateTimeStr("yyyy/M/d") + "　　" + "商品区分:" + salesKbn + "\n";
    			headerTitle = "棚卸リスト\n\n" + tenpoName + "作成日:" + GrDate.getSysDateTimeStr("yyyy/M/d") + "\n";
				if(gsDto.getAuthDate() != null) {
					headerTitle += "完了日:" + GrDate.timestampToStr(gsDto.getGoodsStocktakingDate(), "yyyy/M/d");
					headerTitle += "　作業者:" + gsDto.getGoodsStocktakingTantouName();
					headerTitle += "　承認日:" + GrDate.timestampToStr(gsDto.getAuthDate(), "yyyy/M/d");
					if(authUsr == null) {
						headerTitle += "　承認者:" + HmConst.DELETED_USER + "\n";
					} else {
						headerTitle += "　承認者:" + authUsr.getHaUserName() + "\n";
					}
				}

        		//ヘッダーの設定
        		header = new HeaderFooter(new Phrase( headerTitle, font_g11), false);
        		header.setAlignment(Element.ALIGN_LEFT);
        		header.setBorder(Rectangle.NO_BORDER);
        		doc.setHeader(header);

				//表の表示
				table.writeSelectedRows(0, -1, 45, 740, pdfwriter.getDirectContent());
				//改ページ
				doc.newPage();
				//テーブルのクリア
				table.deleteBodyRows();
				//先頭行に戻す
				tableRow = 0;
			}
		}

		//表の表示
		table.writeSelectedRows(0, -1, 45, 740, pdfwriter.getDirectContent());
		//出力の終了
		doc.close();

		return dir;
	}

	/**
	 * 画像の伸縮
	 *
	 * @param wFilePath
	 * @param scale
	 * @throws IOException
	 */
	public void imageResize(String wFilePath, int width, int height) throws IOException, InterruptedException {

        BufferedImage org = ImageIO.read(new File(wFilePath));

        BufferedImage dst = this.hmCommonLogic.rescaleSmooth(org, width, height);

        GrFile.del(wFilePath);
        ImageIO.write(dst, "png", new File(wFilePath));
    }
	/**
	 * 仕入先リスト取得
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getSupplierList(Integer companyCd){

		List<SupplierDto> supplierList = this.supplierDao.selectByCompanyCd(companyCd, 0, 0);

		List <FormListDto> supplierFormList = new ArrayList<FormListDto>();
		for(SupplierDto dto : supplierList)
			supplierFormList.add(new FormListDto(dto.getSupplierName(),dto.getSupplierCd().toString()));

		return supplierFormList;
	}

	/**
	 * 在庫管理表（ＰＤＦ形式）作成
	 * @param officeCd
	 * @param paramOldList
	 * @param tmpFolder
	 * @return
	 * @throws Exception
	 */
	public String createGoodsInOutTablePdf(Integer officeCd, List<GoodsInOutInputTempDto> dataList, String tmpFolder, boolean authBrowseCost) throws Exception{
		//文字フォント（ゴシック11pt）の定義
		Font font_g11			= new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),7);
		//タイトル行（表の1行目）の色の定義
		Color titleColor		= new Color(217,217,217);
		//罫線の太さの定義
		float borderWidthNormal	= 1f;
		float borderWidthBold	= 2f;
		//１ページの件数の定義
		int pageSize			= 25;
		//ページサイズの定義（A4縦で指定　A4横PageSize.A4.rotate()）
		Document doc			= new Document(PageSize.A4, 20, 0, 20, 20);
		//ＰＤＦファイルの作成
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.GOODS_LIST_CHART_FOLDER_NAME + File.separator + tmpFolder;
		GrFile.makeDirectory(dir);
		PdfWriter pdfwriter = PdfWriter.getInstance(doc, new FileOutputStream(dir + File.separator + "stock_table.pdf"));
		//ヘッダータイトルの設定
		String tenpoName = "";
		TenpoGroupDto tgDto = this.tenpoGroupDao.selectByGroupKbn(officeCd);
		if(!(tgDto == null)){
			tenpoName = "店舗名:" + tgDto.getTenpoGroupName() + "　　";
		}
		String headerTitle = "在庫管理表\n\n" + tenpoName + "作成日:" + GrDate.getSysDateTimeStr("yyyy/M/d") + "\n";

		//ヘッダーの設定
		HeaderFooter header = new HeaderFooter(new Phrase( headerTitle, font_g11), false);
		header.setAlignment(Element.ALIGN_LEFT);
		header.setBorder(Rectangle.NO_BORDER);
		doc.setHeader(header);
		//フッターの設定
		HeaderFooter footer = new HeaderFooter(new Phrase("--"), new Phrase("--"));
		footer.setAlignment(Element.ALIGN_CENTER);
		footer.setBorder(Rectangle.NO_BORDER);
		doc.setFooter(footer);

		//テーブルの表示属性定義
		Map<Integer, Map<String, String>> tableDefine = new HashMap<Integer, Map<String, String>>();
		Map<String, String> row ;
		int cnt = 0 ;
		row = new HashMap<String, String>();
		row.put("labelName",	"商品コード");
		row.put("width",		"40");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"商品名");
		row.put("width",		"60");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"商品\n区分");
		row.put("width",		"20");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal));
		tableDefine.put(cnt++, row) ;
		if(officeCd != 0) {
			row = new HashMap<String, String>();
			row.put("labelName",	"仕入先");
			row.put("width",		"40");
			row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
			row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
			row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
			row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal));
			row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
			row.put("dataAlign",				Integer.toString(Element.ALIGN_LEFT));
			row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal));
			row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
			tableDefine.put(cnt++, row) ;
		}
		row = new HashMap<String, String>();
		row.put("labelName",	"繰越数");
		row.put("width",		"20");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"入庫数");
		row.put("width",		"20");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"店販販売・\n業務消費数");
		row.put("width",		"30");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"調整数");
		row.put("width",		"20");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"移動\n出庫数");
		row.put("width",		"20");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"移動\n入庫数");
		row.put("width",		"20");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"在庫数\n(理論)");
		row.put("width",		"20");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"不足数");
		row.put("width",		"20");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"適正\n在庫数");
		row.put("width",		"20");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"在庫金額");
		row.put("width",		"35");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		if(authBrowseCost){
			row = new HashMap<String, String>();
			row.put("labelName",	"在庫原価");
			row.put("width",		"35");
			row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
			row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
			row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
			row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal));
			row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
			row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
			row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal));
			row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
			tableDefine.put(cnt++, row) ;
		}
		int length = tableDefine.size() ;

		//表の出力
		PdfPTable table		= new PdfPTable(length);
		// 各セルの幅の設定
		int[] table_width	= new int[length];
		for(int i=0 ; i < length ; i++) {
			row = tableDefine.get(i) ;
			int width = Integer.parseInt(row.get("width")) ;
			table_width[i] = width ;
		}
		table.setWidths(table_width);
		//各ページの先頭表示行の設定
		table.setHeaderRows(1);
		//表の幅の設定
		table.setTotalWidth(500f);

		//タイトル出力
		for ( Integer key : tableDefine.keySet() ) {
			row = tableDefine.get( key );
			PdfPCell headerCell = new PdfPCell(new Phrase( row.get("labelName"), font_g11)) ;
			headerCell.setHorizontalAlignment(Integer.parseInt(row.get("titleAlign"))) ;
			headerCell.setBackgroundColor(titleColor) ;
			headerCell.setBorderWidthTop(Float.parseFloat(row.get("titleBorderWidthTop"))) ;
			headerCell.setBorderWidthBottom(Float.parseFloat(row.get("titleBorderWidthBottom"))) ;
			headerCell.setBorderWidthRight(Float.parseFloat(row.get("titleBorderWidthRight"))) ;
			headerCell.setBorderWidthLeft(Float.parseFloat(row.get("titleBorderWidthLeft"))) ;
			table.addCell(headerCell);
		}

		//出力の開始
		doc.open();

		//テーブル内データ作成
		int tableRow					= 0;		//処理対象の行数
		boolean prevBorderWidthBoldFlg	= false;	//罫線幅切替フラグ
		int goodsStockMoneyTotal = 0;
		int goodsStockCostTotal = 0;
		NumberFormat numFormat = NumberFormat.getNumberInstance();
		for( GoodsInOutInputTempDto dataDto : dataList ){
			//次行数へシフト
			tableRow++;
			//改ページの判定
			boolean newPage			= (tableRow >= pageSize);
			//上下罫線幅の設定
			float borderWidthTop	= prevBorderWidthBoldFlg ? borderWidthBold / 2 : borderWidthNormal / 2;
			float borderWidthBottom	= newPage ? borderWidthNormal : borderWidthNormal / 2;
			int nextIndex			= dataList.indexOf(dataDto) + 1;
			prevBorderWidthBoldFlg	= false;
			if(dataList.size() > nextIndex){
//				GoodsInOutInputTempDto nextOldDto = dataList.get(nextIndex);

//				if( !this.compareInteger(dataDto.getSupplierCd(),nextOldDto.getSupplierCd()) ){
//					borderWidthBottom		= borderWidthBold / 2;
//					prevBorderWidthBoldFlg	= true;
//				}
			}else if(dataList.size() == nextIndex){
				borderWidthBottom	= borderWidthNormal;
			}
			//商品区分名の設定
			String salesKbn = "";
			if(HmConst.GOODS_SALES_KBN_SELL.equals(dataDto.getGoodsSalesKbn()))salesKbn			= "店販";
			else if(HmConst.GOODS_SALES_KBN_WORK.equals(dataDto.getGoodsSalesKbn()))salesKbn	= "業務";

			//データの出力
			LinkedList<String> cell_list = new LinkedList<String>();
			cell_list.add(dataDto.getPublicGoodsCd());											//商品ｺｰﾄﾞ
			cell_list.add(dataDto.getGoodsName());												//商品名
			cell_list.add(salesKbn);															//商品区分
			if(officeCd != 0) {
				cell_list.add(dataDto.getSupplierName());
			}
			cell_list.add(Integer.toString(dataDto.getGsdGoodsStockCnt()));						//繰越数
			cell_list.add(Integer.toString(dataDto.getGoodsInCnt()));							//入庫数
			cell_list.add(Integer.toString(dataDto.getGoodsOutSalesCnt()));						//店販販売・業務消費数
			cell_list.add(Integer.toString(dataDto.getGoodsOutDisposalCnt()));					//調整数
			cell_list.add(Integer.toString(dataDto.getGoodsOutMoveCnt()));						//移動出庫数
			cell_list.add(Integer.toString(dataDto.getGoodsInMoveCnt()));						//移動入庫数
			cell_list.add(Integer.toString(dataDto.getGoodsStockCnt()));						//在庫数(理論)
			//適正在庫数-在庫数=不足数
			Integer shortCnt = dataDto.getGoodsProperStockCnt() - dataDto.getGoodsStockCnt();
			//マイナスの場合0
			if (shortCnt < 0) shortCnt = 0;
			cell_list.add(Integer.toString(shortCnt));											//不足数
			cell_list.add(Integer.toString(dataDto.getGoodsProperStockCnt()));					//適正在庫数
			if(HmConst.GOODS_SALES_KBN_WORK.equals(dataDto.getGoodsSalesKbn())){				//在庫金額
				cell_list.add("-");
			}else{
				cell_list.add(numFormat.format(dataDto.getGoodsStockMoney()) + "円");
			}
			if(authBrowseCost){																	//在庫原価
				cell_list.add(numFormat.format(dataDto.getGoodsStockCost()) + "円");
			}

			goodsStockMoneyTotal += dataDto.getGoodsStockMoney();
			goodsStockCostTotal += dataDto.getGoodsStockCost();

			for (int i = 0; i < cell_list.size(); i++) {
				PdfPCell cell = new PdfPCell(new Phrase(cell_list.get(i), font_g11));
				row = tableDefine.get( i );
				cell.setHorizontalAlignment(Integer.parseInt(row.get("dataAlign")));
				cell.setFixedHeight(27);
				cell.setBorderWidthTop(borderWidthTop);
				cell.setBorderWidthBottom(borderWidthBottom);
				cell.setBorderWidthRight(Float.parseFloat(row.get("dataBorderWidthRight")));
				cell.setBorderWidthLeft(Float.parseFloat(row.get("dataBorderWidthLeft")));
				table.addCell(cell);
			}

			//改ページ処理
			if (newPage) {
				//表の表示
				table.writeSelectedRows(0, -1, 45, 740, pdfwriter.getDirectContent());
				//改ページ
				doc.newPage();
				//テーブルのクリア
				table.deleteBodyRows();
				//先頭行に戻す
				tableRow = 0;
			}
		}

		LinkedList<String> cell_list = new LinkedList<String>();
		cell_list.add("合計\n") ;
		cell_list.add("") ;
		cell_list.add("") ;
		if(officeCd != 0) {
			cell_list.add("") ;
		}
		cell_list.add("") ;
		cell_list.add("") ;
		cell_list.add("") ;
		cell_list.add("") ;
		cell_list.add("") ;
		cell_list.add("") ;
		cell_list.add("") ;
		cell_list.add("") ;
		cell_list.add("") ;
		cell_list.add(numFormat.format(goodsStockMoneyTotal) + "円") ;
		if(authBrowseCost){
			cell_list.add(numFormat.format(goodsStockCostTotal) + "円") ;
		}

		for (int i = 0; i < cell_list.size(); i++) {
			PdfPCell cell = new PdfPCell(new Phrase(cell_list.get(i), font_g11));
			row = tableDefine.get( i );
			cell.setHorizontalAlignment(Integer.parseInt(row.get("dataAlign")));
			cell.setFixedHeight(27);
			cell.setBackgroundColor(titleColor) ;
			cell.setBorderWidthTop(borderWidthBold / 2);
			cell.setBorderWidthBottom(borderWidthNormal);
			if(i == 0){
				cell.setBorderWidthRight(0);
				cell.setBorderWidthLeft(Float.parseFloat(row.get("dataBorderWidthLeft")));
			}else if(i == 11){
				cell.setBorderWidthRight(Float.parseFloat(row.get("dataBorderWidthRight")));
				cell.setBorderWidthLeft(0);
			}else if(i == 12 || i == 13 || i == 14){
				cell.setBorderWidthRight(Float.parseFloat(row.get("dataBorderWidthRight")));
				cell.setBorderWidthLeft(Float.parseFloat(row.get("dataBorderWidthLeft")));
			}else{
				cell.setBorderWidthRight(0);
				cell.setBorderWidthLeft(0);
			}
			table.addCell(cell);
		}


		//表の表示
		table.writeSelectedRows(0, -1, 45, 740, pdfwriter.getDirectContent());
		//出力の終了
		doc.close();

		return dir;
	}

	/**
	 * 注文リスト印刷用PDF作成
	 * @param officeCd
	 * @param paramOldList
	 * @param tmpFolder
	 * @return
	 * @throws Exception
	 */
	public String createOrderListPdf(Integer officeCd, List<OrderListDetailsDto> oldList, String tmpFolder) throws Exception{
		//文字フォント（ゴシック11pt）の定義
		Font font_g11			= new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),11);
		//タイトル行（表の1行目）の色の定義
		Color titleColor		= new Color(217,217,217);
		//罫線の太さの定義
		float borderWidthNormal	= 1f;
		float borderWidthBold	= 2f;
		//１ページの件数の定義
		int pageSize			= 40;
		//ページサイズの定義（A4縦で指定　A4横PageSize.A4.rotate()）
		Document doc			= new Document(PageSize.A4, 50, 50, 50, 50);
		//ＰＤＦファイルの作成
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.GOODS_LIST_CHART_FOLDER_NAME + File.separator + tmpFolder;
		GrFile.makeDirectory(dir);
		PdfWriter pdfwriter = PdfWriter.getInstance(doc, new FileOutputStream(dir + File.separator + "order_list.pdf"));
		//ヘッダータイトルの設定
		String tenpoName = "";
		TenpoGroupDto tgDto = this.tenpoGroupDao.selectByGroupKbn(officeCd);
		if(!(tgDto == null)){
			tenpoName = "店舗名:" + tgDto.getTenpoGroupName() + "　　";
		}
		String headerTitle = "注文リスト\n\n" + tenpoName + "作成日:" + GrDate.getSysDateTimeStr("yyyy/M/d") + "\n";

		//ヘッダーの設定
		HeaderFooter header = new HeaderFooter(new Phrase( headerTitle, font_g11), false);
		header.setAlignment(Element.ALIGN_LEFT);
		header.setBorder(Rectangle.NO_BORDER);
		doc.setHeader(header);
		//フッターの設定
		HeaderFooter footer = new HeaderFooter(new Phrase("--"), new Phrase("--"));
		footer.setAlignment(Element.ALIGN_CENTER);
		footer.setBorder(Rectangle.NO_BORDER);
		doc.setFooter(footer);

		//テーブルの表示属性定義
		Map<Integer, Map<String, String>> tableDefine = new HashMap<Integer, Map<String, String>>();
		Map<String, String> row ;
		int cnt = 0 ;
		row = new HashMap<String, String>();
		row.put("labelName",	"区分");
		row.put("width",		"6");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"商品名");
		row.put("width",		"37");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"注文数");
		row.put("width",		"20");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"仕入先");
		row.put("width",		"37");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		int length = tableDefine.size() ;

		//表の出力
		PdfPTable table		= new PdfPTable(length);
		// 各セルの幅の設定
		int[] table_width	= new int[length];
		for(int i=0 ; i < length ; i++) {
			row = tableDefine.get(i) ;
			int width = Integer.parseInt(row.get("width")) ;
			table_width[i] = width ;
		}
		table.setWidths(table_width);
		//各ページの先頭表示行の設定
		table.setHeaderRows(1);
		//表の幅の設定
		table.setTotalWidth(500f);

		//タイトル出力
		for ( Integer key : tableDefine.keySet() ) {
			row = tableDefine.get( key );
			PdfPCell headerCell = new PdfPCell(new Phrase( row.get("labelName"), font_g11)) ;
			headerCell.setHorizontalAlignment(Integer.parseInt(row.get("titleAlign"))) ;
			headerCell.setBackgroundColor(titleColor) ;
			headerCell.setBorderWidthTop(Float.parseFloat(row.get("titleBorderWidthTop"))) ;
			headerCell.setBorderWidthBottom(Float.parseFloat(row.get("titleBorderWidthBottom"))) ;
			headerCell.setBorderWidthRight(Float.parseFloat(row.get("titleBorderWidthRight"))) ;
			headerCell.setBorderWidthLeft(Float.parseFloat(row.get("titleBorderWidthLeft"))) ;
			table.addCell(headerCell);
		}

		//出力の開始
		doc.open();

		//テーブル内データ作成
		int tableRow					= 0;		//処理対象の行数
		boolean prevBorderWidthBoldFlg	= false;	//罫線幅切替フラグ
		for( OrderListDetailsDto oldDto : oldList ){
			//次行数へシフト
			tableRow++;
			//改ページの判定
			boolean newPage			= (tableRow >= pageSize);
			//上下罫線幅の設定
			float borderWidthTop	= prevBorderWidthBoldFlg ? borderWidthBold / 2 : borderWidthNormal / 2;
			float borderWidthBottom	= newPage ? borderWidthNormal : borderWidthNormal / 2;
			int nextIndex			= oldList.indexOf(oldDto) + 1;
			prevBorderWidthBoldFlg	= false;
			if(oldList.size() > nextIndex){
				OrderListDetailsDto nextOldDto = oldList.get(nextIndex);

				if( !this.compareInteger(oldDto.getSupplierCd(),nextOldDto.getSupplierCd()) ){
					borderWidthBottom		= borderWidthBold / 2;
					prevBorderWidthBoldFlg	= true;
				}
			}else if(oldList.size() == nextIndex){
				borderWidthBottom	= borderWidthNormal;
			}
			//商品区分名の設定
			String salesKbn = "";
			if(HmConst.GOODS_SALES_KBN_SELL.equals(oldDto.getGoodsSalesKbn()))salesKbn		= "店販";
			else if(HmConst.GOODS_SALES_KBN_WORK.equals(oldDto.getGoodsSalesKbn()))salesKbn	= "業務";

			//データの出力
			LinkedList<String> cell_list = new LinkedList<String>();
			cell_list.add(salesKbn) ;
			cell_list.add(oldDto.getGoodsName()) ;
			cell_list.add(oldDto.getOrderCnt().toString()) ;
			cell_list.add(oldDto.getSupplierName()) ;
			for (int i = 0; i < cell_list.size(); i++) {
				PdfPCell cell = new PdfPCell(new Phrase(cell_list.get(i), font_g11));
				row = tableDefine.get( i );
				cell.setHorizontalAlignment(Integer.parseInt(row.get("dataAlign")));
				cell.setBorderWidthTop(borderWidthTop);
				cell.setBorderWidthBottom(borderWidthBottom);
				cell.setBorderWidthRight(Float.parseFloat(row.get("dataBorderWidthRight")));
				cell.setBorderWidthLeft(Float.parseFloat(row.get("dataBorderWidthLeft")));
				table.addCell(cell);
			}

			//改ページ処理
			if (newPage) {
				//表の表示
				table.writeSelectedRows(0, -1, 45, 740, pdfwriter.getDirectContent());
				//改ページ
				doc.newPage();
				//テーブルのクリア
				table.deleteBodyRows();
				//先頭行に戻す
				tableRow = 0;
			}
		}

		//表の表示
		table.writeSelectedRows(0, -1, 45, 740, pdfwriter.getDirectContent());
		//出力の終了
		doc.close();

		return dir;
	}

	/**
	 * 注文リスト印刷用PDF作成
	 * @param officeCd
	 * @param paramOldList
	 * @param tmpFolder
	 * @return
	 * @throws Exception
	 */
	public String createOrderListBrowseCostPdf(Integer officeCd, List<OrderListDetailsDto> oldList, String tmpFolder) throws Exception{
		//文字フォント（ゴシック11pt）の定義
		Font font_g11			= new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),11);
		//タイトル行（表の1行目）の色の定義
		Color titleColor		= new Color(217,217,217);
		//罫線の太さの定義
		float borderWidthNormal	= 1f;
		float borderWidthBold	= 2f;
		//１ページの件数の定義
		int pageSize			= 40;
		//ページサイズの定義（A4縦で指定　A4横PageSize.A4.rotate()）
		Document doc			= new Document(PageSize.A4, 50, 50, 50, 50);
		//ＰＤＦファイルの作成
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.GOODS_LIST_CHART_FOLDER_NAME + File.separator + tmpFolder;
		GrFile.makeDirectory(dir);
		PdfWriter pdfwriter = PdfWriter.getInstance(doc, new FileOutputStream(dir + File.separator + "order_list.pdf"));
		//ヘッダータイトルの設定
		String tenpoName = "";
		TenpoGroupDto tgDto = this.tenpoGroupDao.selectByGroupKbn(officeCd);
		if(!(tgDto == null)){
			tenpoName = "店舗名:" + tgDto.getTenpoGroupName() + "　　";
		}
		String headerTitle = "注文リスト\n\n" + tenpoName + "作成日:" + GrDate.getSysDateTimeStr("yyyy/M/d") + "\n";

		//ヘッダーの設定
		HeaderFooter header = new HeaderFooter(new Phrase( headerTitle, font_g11), false);
		header.setAlignment(Element.ALIGN_LEFT);
		header.setBorder(Rectangle.NO_BORDER);
		doc.setHeader(header);
		//フッターの設定
		HeaderFooter footer = new HeaderFooter(new Phrase("--"), new Phrase("--"));
		footer.setAlignment(Element.ALIGN_CENTER);
		footer.setBorder(Rectangle.NO_BORDER);
		doc.setFooter(footer);

		//テーブルの表示属性定義
		Map<Integer, Map<String, String>> tableDefine = new HashMap<Integer, Map<String, String>>();
		Map<String, String> row ;
		int cnt = 0 ;
		row = new HashMap<String, String>();
		row.put("labelName",	"区分");
		row.put("width",		"6");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"商品名");
		row.put("width",		"37");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"注文数");
		row.put("width",		"8");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"仕入先");
		row.put("width",		"32");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"原価単価");
		row.put("width",		"15");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		int length = tableDefine.size() ;

		//表の出力
		PdfPTable table		= new PdfPTable(length);
		// 各セルの幅の設定
		int[] table_width	= new int[length];
		for(int i=0 ; i < length ; i++) {
			row = tableDefine.get(i) ;
			int width = Integer.parseInt(row.get("width")) ;
			table_width[i] = width ;
		}
		table.setWidths(table_width);
		//各ページの先頭表示行の設定
		table.setHeaderRows(1);
		//表の幅の設定
		table.setTotalWidth(500f);

		//タイトル出力
		for ( Integer key : tableDefine.keySet() ) {
			row = tableDefine.get( key );
			PdfPCell headerCell = new PdfPCell(new Phrase( row.get("labelName"), font_g11)) ;
			headerCell.setHorizontalAlignment(Integer.parseInt(row.get("titleAlign"))) ;
			headerCell.setBackgroundColor(titleColor) ;
			headerCell.setBorderWidthTop(Float.parseFloat(row.get("titleBorderWidthTop"))) ;
			headerCell.setBorderWidthBottom(Float.parseFloat(row.get("titleBorderWidthBottom"))) ;
			headerCell.setBorderWidthRight(Float.parseFloat(row.get("titleBorderWidthRight"))) ;
			headerCell.setBorderWidthLeft(Float.parseFloat(row.get("titleBorderWidthLeft"))) ;
			table.addCell(headerCell);
		}

		//出力の開始
		doc.open();

		//テーブル内データ作成
		int tableRow					= 0;		//処理対象の行数
		boolean prevBorderWidthBoldFlg	= false;	//罫線幅切替フラグ
		for( OrderListDetailsDto oldDto : oldList ){
			//次行数へシフト
			tableRow++;
			//改ページの判定
			boolean newPage			= (tableRow >= pageSize);
			//上下罫線幅の設定
			float borderWidthTop	= prevBorderWidthBoldFlg ? borderWidthBold / 2 : borderWidthNormal / 2;
			float borderWidthBottom	= newPage ? borderWidthNormal : borderWidthNormal / 2;
			int nextIndex			= oldList.indexOf(oldDto) + 1;
			prevBorderWidthBoldFlg	= false;
			if(oldList.size() > nextIndex){
				OrderListDetailsDto nextOldDto = oldList.get(nextIndex);

				if( !this.compareInteger(oldDto.getSupplierCd(),nextOldDto.getSupplierCd()) ){
					borderWidthBottom		= borderWidthBold / 2;
					prevBorderWidthBoldFlg	= true;
				}
			}else if(oldList.size() == nextIndex){
				borderWidthBottom	= borderWidthNormal;
			}
			//商品区分名の設定
			String salesKbn = "";
			if(HmConst.GOODS_SALES_KBN_SELL.equals(oldDto.getGoodsSalesKbn()))salesKbn		= "店販";
			else if(HmConst.GOODS_SALES_KBN_WORK.equals(oldDto.getGoodsSalesKbn()))salesKbn	= "業務";

			//原価単価の設定
			String orderGoodsCostStr = "";
			if(oldDto.getOrderGoodsCost() != null){
				//注文商品原価を取得(String)
				orderGoodsCostStr = BigDecimal.valueOf(oldDto.getOrderGoodsCost()).stripTrailingZeros().toPlainString();
				//小数部0の場合は整数部のみにする
				String[] numPart = orderGoodsCostStr.split("\\.");
				if(numPart.length > 1){
					if(numPart[1].equals("0") || numPart[1].equals("00")){
						orderGoodsCostStr = numPart[0];
					}
				}
			}

			//データの出力
			LinkedList<String> cell_list = new LinkedList<String>();
			cell_list.add(salesKbn) ;
			cell_list.add(oldDto.getGoodsName()) ;
			cell_list.add(oldDto.getOrderCnt().toString()) ;
			cell_list.add(oldDto.getSupplierName()) ;
			cell_list.add(orderGoodsCostStr);
			for (int i = 0; i < cell_list.size(); i++) {
				PdfPCell cell = new PdfPCell(new Phrase(cell_list.get(i), font_g11));
				row = tableDefine.get( i );
				cell.setHorizontalAlignment(Integer.parseInt(row.get("dataAlign")));
				cell.setBorderWidthTop(borderWidthTop);
				cell.setBorderWidthBottom(borderWidthBottom);
				cell.setBorderWidthRight(Float.parseFloat(row.get("dataBorderWidthRight")));
				cell.setBorderWidthLeft(Float.parseFloat(row.get("dataBorderWidthLeft")));
				table.addCell(cell);
			}

			//改ページ処理
			if (newPage) {
				//表の表示
				table.writeSelectedRows(0, -1, 45, 740, pdfwriter.getDirectContent());
				//改ページ
				doc.newPage();
				//テーブルのクリア
				table.deleteBodyRows();
				//先頭行に戻す
				tableRow = 0;
			}
		}

		//表の表示
		table.writeSelectedRows(0, -1, 45, 740, pdfwriter.getDirectContent());
		//出力の終了
		doc.close();

		return dir;
	}

	/**
	 * 入庫管理表（ＰＤＦ形式）作成
	 * @param officeCd
	 * @param paramOldList
	 * @param tmpFolder
	 * @return
	 * @throws Exception
	 */
	public String createGoodsInManagementTablePdf(Integer officeCd, List<GoodsInManagementDetailsDto> dataList, String tmpFolder) throws Exception{
		//文字フォント（ゴシック11pt）の定義
		Font font_g11			= new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),11);
		//タイトル行（表の1行目）の色の定義
		Color titleColor		= new Color(217,217,217);
		//罫線の太さの定義
		float borderWidthNormal	= 1f;
		float borderWidthBold	= 2f;
		//１ページの件数の定義
		int pageSize			= 30;
		//ページサイズの定義（A4縦で指定　A4横PageSize.A4.rotate()）
		Document doc			= new Document(PageSize.A4, 50, 50, 50, 50);
		//ＰＤＦファイルの作成
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.GOODS_LIST_CHART_FOLDER_NAME + File.separator + tmpFolder;
		GrFile.makeDirectory(dir);
		PdfWriter pdfwriter = PdfWriter.getInstance(doc, new FileOutputStream(dir + File.separator + "stock_table.pdf"));
		//ヘッダータイトルの設定
		String tenpoName = "";
		TenpoGroupDto tgDto = this.tenpoGroupDao.selectByGroupKbn(officeCd);
		if(!(tgDto == null)){
			tenpoName = "店舗名:" + tgDto.getTenpoGroupName() + "　　";
		}
		String headerTitle = "入庫管理表\n\n" + tenpoName + "作成日:" + GrDate.getSysDateTimeStr("yyyy/M/d") + "\n";

		//ヘッダーの設定
		HeaderFooter header = new HeaderFooter(new Phrase( headerTitle, font_g11), false);
		header.setAlignment(Element.ALIGN_LEFT);
		header.setBorder(Rectangle.NO_BORDER);
		doc.setHeader(header);
		//フッターの設定
		HeaderFooter footer = new HeaderFooter(new Phrase("--"), new Phrase("--"));
		footer.setAlignment(Element.ALIGN_CENTER);
		footer.setBorder(Rectangle.NO_BORDER);
		doc.setFooter(footer);

		//テーブルの表示属性定義
		Map<Integer, Map<String, String>> tableDefine = new HashMap<Integer, Map<String, String>>();
		Map<String, String> row ;
		int cnt = 0 ;
		row = new HashMap<String, String>();
		row.put("labelName",	"商品コード");											// 0
		row.put("width",		"37");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"商品名");												// 1
		row.put("width",		"60");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_LEFT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"区分");												// 2
		row.put("width",		"20");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"在庫数\n(実在)");										// 3
		row.put("width",		"20");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal / 2));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"注文数");												// 4
		row.put("width",		"20");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"入庫数");												// 5
		row.put("width",		"20");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row = new HashMap<String, String>();
		row.put("labelName",	"欠品数");												// 6
		row.put("width",		"20");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"在庫数\n(入庫後)");									// 7
		row.put("width",		"20");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_RIGHT));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		row.put("labelName",	"承認有無");											// 8
		row.put("width",		"20");
		row.put("titleAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("titleBorderWidthTop",		Float.toString(borderWidthNormal));
		row.put("titleBorderWidthBottom",	Float.toString(borderWidthNormal / 2));
		row.put("titleBorderWidthRight",	Float.toString(borderWidthNormal));
		row.put("titleBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		row.put("dataAlign",				Integer.toString(Element.ALIGN_CENTER));
		row.put("dataBorderWidthRight",		Float.toString(borderWidthNormal));
		row.put("dataBorderWidthLeft",		Float.toString(borderWidthNormal / 2));
		tableDefine.put(cnt++, row) ;
		int length = tableDefine.size() ;

		//表の出力
		PdfPTable table		= new PdfPTable(length);
		// 各セルの幅の設定
		int[] table_width	= new int[length];
		for(int i=0 ; i < length ; i++) {
			row = tableDefine.get(i) ;
			int width = Integer.parseInt(row.get("width")) ;
			table_width[i] = width ;
		}
		table.setWidths(table_width);
		//各ページの先頭表示行の設定
		table.setHeaderRows(1);
		//表の幅の設定
		table.setTotalWidth(500f);

		//タイトル出力
		for ( Integer key : tableDefine.keySet() ) {
			row = tableDefine.get( key );
			PdfPCell headerCell = new PdfPCell(new Phrase( row.get("labelName"), font_g11)) ;
			headerCell.setHorizontalAlignment(Integer.parseInt(row.get("titleAlign"))) ;
			headerCell.setBackgroundColor(titleColor) ;
			headerCell.setBorderWidthTop(Float.parseFloat(row.get("titleBorderWidthTop"))) ;
			headerCell.setBorderWidthBottom(Float.parseFloat(row.get("titleBorderWidthBottom"))) ;
			headerCell.setBorderWidthRight(Float.parseFloat(row.get("titleBorderWidthRight"))) ;
			headerCell.setBorderWidthLeft(Float.parseFloat(row.get("titleBorderWidthLeft"))) ;
			table.addCell(headerCell);
		}

		//出力の開始
		doc.open();

		//テーブル内データ作成
		int tableRow					= 0;		//処理対象の行数
		boolean prevBorderWidthBoldFlg	= false;	//罫線幅切替フラグ
		for( GoodsInManagementDetailsDto dataDto : dataList ){
			//次行数へシフト
			tableRow++;
			//改ページの判定
			boolean newPage			= (tableRow >= pageSize);
			//上下罫線幅の設定
			float borderWidthTop	= prevBorderWidthBoldFlg ? borderWidthBold / 2 : borderWidthNormal / 2;
			float borderWidthBottom	= newPage ? borderWidthNormal : borderWidthNormal / 2;
			int nextIndex			= dataList.indexOf(dataDto) + 1;
			prevBorderWidthBoldFlg	= false;
			if(dataList.size() > nextIndex){
//				GoodsInOutInputTempDto nextOldDto = dataList.get(nextIndex);

//				if( !this.compareInteger(dataDto.getSupplierCd(),nextOldDto.getSupplierCd()) ){
//					borderWidthBottom		= borderWidthBold / 2;
//					prevBorderWidthBoldFlg	= true;
//				}
			}else if(dataList.size() == nextIndex){
				borderWidthBottom	= borderWidthNormal;
			}
			//商品区分名の設定
			String salesKbn = "";
			if(HmConst.GOODS_SALES_KBN_SELL.equals(dataDto.getGoodsSalesKbn()))salesKbn			= "店販";
			else if(HmConst.GOODS_SALES_KBN_WORK.equals(dataDto.getGoodsSalesKbn()))salesKbn	= "業務";

			//データの出力
			LinkedList<String> cell_list = new LinkedList<String>();
			cell_list.add(dataDto.getGoodsId()) ;										// 0
			cell_list.add(dataDto.getGoodsName()) ;										// 1
			cell_list.add(salesKbn) ;													// 2
			cell_list.add(Integer.toString(dataDto.getGoodsStockBeforeCnt())) ;			// 3
			cell_list.add(Integer.toString(dataDto.getGoodsInPlanCnt())) ;				// 4
			cell_list.add(Integer.toString(dataDto.getGoodsInResultCnt())) ;			// 5
			cell_list.add(Integer.toString(dataDto.getGoodsStockoutCnt())) ;			// 6
			cell_list.add(Integer.toString(dataDto.getGoodsStockAfterCnt())) ;			// 7
			if ( null != dataDto.getAuthUser()) {
				cell_list.add("○") ;													// 8
			} else {
				cell_list.add("×") ;													// 8
			}
			for (int i = 0; i < cell_list.size(); i++) {
				PdfPCell cell = new PdfPCell(new Phrase(cell_list.get(i), font_g11));
				row = tableDefine.get( i );
				cell.setHorizontalAlignment(Integer.parseInt(row.get("dataAlign")));
				cell.setBorderWidthTop(borderWidthTop);
				cell.setBorderWidthBottom(borderWidthBottom);
				cell.setBorderWidthRight(Float.parseFloat(row.get("dataBorderWidthRight")));
				cell.setBorderWidthLeft(Float.parseFloat(row.get("dataBorderWidthLeft")));
				table.addCell(cell);
			}

			//改ページ処理
			if (newPage) {
				//表の表示
				table.writeSelectedRows(0, -1, 45, 740, pdfwriter.getDirectContent());
				//改ページ
				doc.newPage();
				//テーブルのクリア
				table.deleteBodyRows();
				//先頭行に戻す
				tableRow = 0;
			}
		}

		//表の表示
		table.writeSelectedRows(0, -1, 45, 740, pdfwriter.getDirectContent());
		//出力の終了
		doc.close();

		return dir;
	}

	/**
	 * 数値比較
	 */
	private boolean compareInteger (Integer val1, Integer val2){

		try{
			if(val1.equals(val2)){
				return true;
			}else{
				return false;
			}
		}catch(NullPointerException e){
			//NULL同士の場合、同じ値とする
			if(val1 == null && val2 == null){
				return true;
			}else{
				return false;
			}
		}
	}

	/**
	 * アプローチ商品用エラーチェック
	 *
	 * @param page
	 * @return エラー：true
	 */
	public boolean validateApproach(Hmma024Page page) {

		//アプローチ商品が一括選択されている場合、アプローチ商品が店舗グループで使用可能か否か
		if (HmConst.REGISTER_ALL.equals(page.gdsApproachFlg) && page.lumpApproachGoodsDtoItems != null && page.lumpApproachGoodsDtoItems.size() > 0) {

			List<TenpoGroupDto> tenpoGroupDtoList = page.tenpoGroupLogic.getFollowers(page.getHansokuUserDto().getCompanyCd(), page.tenpoGroup);

			for (GoodsDto goodsDto : page.lumpApproachGoodsDtoItems) {
    			if (!page.goodsLogic.isGoodsUseableInTenpoGroup(page.getHansokuUserDto().getCompanyCd(), tenpoGroupDtoList, goodsDto.getGdsGoodsId())) {
    				//アプローチ商品をクリア
    				page.lumpApproachGoodsDtoItems = null;
       	    		page.facesMessageHelper.addWarnMessage("Eapp1253");
    				return true;
    			}
			}

		}

		return false;

	}
//	public boolean groupTenpoDispOn(final Integer companyCd) {
//		String[] customizeTenpogroupCompanyCdList;
//		try {
//			customizeTenpogroupCompanyCdList = this.hmProp.rPropStr(HmConst.HMMA_TENPOGROUP_COMPANY_PROPKEY).split(",");
//			for(String customizeTenpogroupCompanyCd : customizeTenpogroupCompanyCdList){
//				Integer cCompanyCd = Integer.parseInt(customizeTenpogroupCompanyCd);
//				if(companyCd.equals(cCompanyCd)){
//					//店舗グループ機能あり
//					return true;
//				}
//			}
//		} catch (IOException e) {
//			return false;
//		}
//		return false;
//	}

	/***
	 * パラメータマスタ（会社単位）からレセコン連携モードを取得
	 * @param 会社コード
	 * @return レセコン連携モード値
	 */
	public boolean getRezeptLinkMode(Integer companyCd) {
		String hmRezeptLinkMode = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_MODE);
		if(hmRezeptLinkMode != null && !hmRezeptLinkMode.trim().equals("")){
			return true;
		}

		return false;
	}

	/**
	 * 領収書区分リストを取得する
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> selectListReceiptGrouping(Integer companyCd) {
		List<FormListDto> lstFormDto = new ArrayList<FormListDto>();
		List<CHanyouMastDto> lstChm = this.cHanyouMastDao.selectByHanyouCd(companyCd, HmConst.SALES_GROUPING_CD_RECEIPT_ITEM_TITLE);

		FormListDto formDto = null;

		// 初期値格納
		formDto = new FormListDto("－", null);
		lstFormDto.add(formDto);

		// DB取得データ格納
		for(CHanyouMastDto chm : lstChm) {
			if( !(
					// 「カードご利用分」, 「物販代」は除外
					HmConst.RECEIPT_GROUPING_CD_OF_CARD_USE.equals(chm.getItemCd())
					|| HmConst.RECEIPT_GROUPING_CD_OF_SALES_OF_GOODS.equals(chm.getItemCd())
				)
			){
				formDto = new FormListDto(chm.getItemName(), chm.getItemCd());
				lstFormDto.add(formDto);
			}

		}
		return lstFormDto;
	}

	/**
	 * 領収書区分をテーブルに登録
	 * @author kakuta
	 *
	 * @param gDto
	 * @param huDto
	 */
	public void saveReceiptGroupingGoods(GoodsDto gDto, HansokuUserDto huDto) {

		this.receiptGroupingGoodsDao.deleteByGoodsId(gDto.getCompanyCd(), gDto.getGdsGoodsId());
		if (gDto.getReceiptGroupingCd() != null && !"－".equals(gDto.getReceiptGroupingCd())) {
			ReceiptGroupingGoodsDto rggDto = new ReceiptGroupingGoodsDto();
			rggDto = new ReceiptGroupingGoodsDto();
			rggDto.setCompanyCd(gDto.getCompanyCd());
			rggDto.setReceiptGroupingCd(gDto.getReceiptGroupingCd());
			rggDto.setGoodsId(gDto.getGdsGoodsId());
			rggDto.setRegUser(huDto.getHaUserId());
			rggDto.setRegDate(GrDate.getSysTimestamp());
			rggDto.setUpdUser(huDto.getHaUserId());
			rggDto.setTimestamp(GrDate.getSysTimestamp());
			this.receiptGroupingGoodsDao.insert(rggDto);
			rggDto = null;
		}
	}

	/**
	 * 支払金種のプルダウンリストを作成する
	 * @return
	 */
	protected List<FormListDto> createPaymentTypeList() {
		List<FormListDto> result = new ArrayList<FormListDto>();
		result.add(new FormListDto("現金"      , "1"));
		result.add(new FormListDto("クレジット", "2"));
		result.add(new FormListDto("商品券"    , "3"));
		result.add(new FormListDto("チャージ"  , "4"));
		result.add(new FormListDto("ポイント"  , "5"));

		// **** 2018/7/2 追加(start)
		result.add(new FormListDto("送金"      , "6"));
		result.add(new FormListDto("振込"      , "7"));
		result.add(new FormListDto("振替"      , "8"));
		// **** 2018/7/2 追加(end)

		return result;
	}

	/**
	 * カード種類リストを作成する
	 * @param companyCd 会社コード
	 * @return
	 */
	protected List<FormListDto> createCardTypeList(Integer companyCd) {
		List<FormListDto> result = new ArrayList<FormListDto>();
		List<CardTypeDto> cardTypes = this.cardTypeDao.selectByCompanyCd(companyCd);
		for (CardTypeDto cardType : cardTypes) result.add(new FormListDto(cardType.getCardName(), cardType.getCardTypeCd().toString()));
		return result;
	}

	/**
	 * コースチケットの支払内訳を設定する
	 * @param tickets コースチケットのリスト
	 */
	// （こちらは従来版）2018/6/11 ※CSV出力形式差分のため下記にパラメータ違いのメソッド追加
	protected void setCourseTicketPaymentDetails(List<SalesCourseTicketsDto> tickets) {
		if (tickets == null || tickets.size() == 0) return;

		for (SalesCourseTicketsDto ticket : tickets) {
			setCourseTicketPaymentDetails(ticket);
		}
		return;
	}

	/**
	 * コースチケットの支払内訳を設定する
	 * @param ticket コースチケット
	 */
	// （こちらは従来版）2018/6/11 ※CSV出力形式差分のため下記にパラメータ違いのメソッド追加
	protected void setCourseTicketPaymentDetails(SalesCourseTicketsDto ticket) {
		List<TicketPaymentDetailsDto> paymentDetails = new ArrayList<TicketPaymentDetailsDto>();
		// 現金の場合
		if (ticket.getSadSaleProceedsCash() != null && ticket.getSadSaleProceedsCash() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.CASH);
			details.setPayment(ticket.getSadSaleProceedsCash());
			paymentDetails.add(details);
		}
		// クレジットカードの場合
		if (ticket.getSadSaleProceedsCredit() != null && ticket.getSadSaleProceedsCredit() != 0) {
			paymentDetails.addAll(createCreditPaymentDetails(selectCardPayment(ticket), ticket.getSadSaleProceedsCredit()));
		}
		// 商品券の場合
		if (ticket.getSadSaleProceedsTicket() != null && ticket.getSadSaleProceedsTicket() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.TICKET);
			details.setPayment(ticket.getSadSaleProceedsTicket());
			paymentDetails.add(details);
		}
		// チャージチケット利用の場合
		if (ticket.getSadUseCharge() != null && ticket.getSadUseCharge() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.CHARGE);
			details.setPayment(ticket.getSadUseCharge());
			paymentDetails.add(details);
		}
		// ポイント利用の場合
		if (ticket.getSadUsePoint() != null && ticket.getSadUsePoint() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.POINT);
			details.setPayment(ticket.getSadUsePoint());
			paymentDetails.add(details);
		}

		// **** 2018/7/2 追加(satrt)
		// Hmma02474、Hmma02475使用
		// 送金
		// *********************************** 必要事項：TicketPaymentDetailsDtoに変数追加とメソッド改造等
		if (ticket.getSadReceivableRemittance() != null && ticket.getSadReceivableRemittance() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.REMITTANCE);
			details.setPayment(ticket.getSadReceivableRemittance());
			paymentDetails.add(details);
		}

		// 振込
		if (ticket.getSadReceivableTransfer() != null && ticket.getSadReceivableTransfer() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.TRANSFER);
			details.setPayment(ticket.getSadReceivableTransfer());
			paymentDetails.add(details);
		}

		// 振替
		if (ticket.getSadReceivableChange() != null && ticket.getSadReceivableChange() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.CHANGE);
			details.setPayment(ticket.getSadReceivableChange());
			paymentDetails.add(details);
		}
		// **** 2018/7/2 追加(end)

		ticket.setPaymentDetailsItems(paymentDetails);
		return;
	}


	// 2018/6/11 追加(start)

	/**
	 * コースチケットの支払内訳を設定する
	 * @param tickets コースチケットのリスト
	 */
	// 2018/6/11 CSV出力形式差分のため上記（既存）を用いてここにパラメータ違いのメソッド追加
	protected void setCourseTicketPaymentDetails(List<SalesCourseTicketsDto> tickets, List<TicketPaymentDetailsDto> allPayments) {
		// 支払種別（金種）を列出力するため
		// allPaymentsパラメータ追加：コースチケット全体における支払種別格納

		if (tickets == null || tickets.size() == 0) return;

		// 2018/6/11 金種個別に列設定
		// allPayments.add();

		for (SalesCourseTicketsDto ticket : tickets) {
			setCourseTicketPaymentDetails(ticket, allPayments);
		}
		return;
	}

	/**
	 * コースチケットの支払内訳を設定する
	 * @param ticket コースチケット
	 */
	// 2018/6/11 CSV出力形式差分のため上記（既存）を用いてここにパラメータ違いのメソッド追加
	protected void setCourseTicketPaymentDetails(SalesCourseTicketsDto ticket, List<TicketPaymentDetailsDto> allPayments) {
		List<TicketPaymentDetailsDto> paymentDetails = new ArrayList<TicketPaymentDetailsDto>();

		// 2018/6/11 追加(start)
		int flgAddPayments = 0;
		PaymentType chkType;
		PaymentType chkAllPaymentType;
		// 2018/6/11 追加(end)

		// 現金の場合
		if (ticket.getSadSaleProceedsCash() != null && ticket.getSadSaleProceedsCash() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.CASH);
			details.setPayment(ticket.getSadSaleProceedsCash());
			paymentDetails.add(details);
		}
		// クレジットカードの場合
		if (ticket.getSadSaleProceedsCredit() != null && ticket.getSadSaleProceedsCredit() != 0) {
			paymentDetails.addAll(createCreditPaymentDetails(selectCardPayment(ticket), ticket.getSadSaleProceedsCredit()));
		}
		// 商品券の場合
		if (ticket.getSadSaleProceedsTicket() != null && ticket.getSadSaleProceedsTicket() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.TICKET);
			details.setPayment(ticket.getSadSaleProceedsTicket());
			paymentDetails.add(details);
		}
		// チャージチケット利用の場合
		if (ticket.getSadUseCharge() != null && ticket.getSadUseCharge() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.CHARGE);
			details.setPayment(ticket.getSadUseCharge());
			paymentDetails.add(details);
		}
		// ポイント利用の場合
		if (ticket.getSadUsePoint() != null && ticket.getSadUsePoint() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.POINT);
			details.setPayment(ticket.getSadUsePoint());
			paymentDetails.add(details);
		}

		// 2018/7/5 追加(start)
		// 送金の場合
		if (ticket.getSadReceivableRemittance() != null && ticket.getSadReceivableRemittance() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.REMITTANCE);
			details.setPayment(ticket.getSadReceivableRemittance());
			paymentDetails.add(details);
		}
		// 振込の場合
		if (ticket.getSadReceivableTransfer() != null && ticket.getSadReceivableTransfer() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.TRANSFER);
			details.setPayment(ticket.getSadReceivableTransfer());
			paymentDetails.add(details);
		}
		// 振替の場合
		if (ticket.getSadReceivableChange() != null && ticket.getSadReceivableChange() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.CHANGE);
			details.setPayment(ticket.getSadReceivableChange());
			paymentDetails.add(details);
		}
		// 2018/7/5 追加(end)

		// 2018/6/11 追加(start)

		for (TicketPaymentDetailsDto paymentDetail: paymentDetails){
			// 合致無ければ追加
			flgAddPayments = 1;

			chkType = paymentDetail.getPaymentType();

			for (TicketPaymentDetailsDto allPayment : allPayments) {
				// 支払種別とカード種別
				chkAllPaymentType = allPayment.getPaymentType();

				// 2018/7/5 支払種別追加、送金:REMITTANCE、振込:TRANSFER、振替:CHANGE
				if(chkType == TicketPaymentDetailsDto.PaymentType.CASH
						|| chkType == TicketPaymentDetailsDto.PaymentType.TICKET
						|| chkType == TicketPaymentDetailsDto.PaymentType.CHARGE
						|| chkType == TicketPaymentDetailsDto.PaymentType.POINT
						|| chkType == TicketPaymentDetailsDto.PaymentType.REMITTANCE
						|| chkType == TicketPaymentDetailsDto.PaymentType.TRANSFER
						|| chkType == TicketPaymentDetailsDto.PaymentType.CHANGE){
					// これらの場合は支払方法のみ
					if(chkType.equals(chkAllPaymentType)){
						// 合致なので追加しない
						flgAddPayments = 0;
					}
				} else {
					// クレジットの場合
					if(chkType == TicketPaymentDetailsDto.PaymentType.CREDIT
						&& chkAllPaymentType == TicketPaymentDetailsDto.PaymentType.CREDIT
						&& allPayment.getCardTypeCd().equals(paymentDetail.getCardTypeCd()) ){
						// 両方合致なので追加しない
						flgAddPayments = 0;
					}
				}
			}

			// データが１件も存在しない場合、重複が存在しない場合は追加
			// allPaymentsは支払種別とカード種別のみ使用
			if(flgAddPayments == 0 && allPayments.size() == 0){
				allPayments.add(paymentDetail);
			} else if(flgAddPayments == 1){
				allPayments.add(paymentDetail);
			}
		}

		// 2018/6/11 追加(end)

		ticket.setPaymentDetailsItems(paymentDetails);
		return;
	}


	// 2018/6/11 追加(end)



	/**
	 * コースチケット購入時に使用したクレジットカードの情報を取得する
	 * @param ticket コースチケットの情報
	 * @return コースチケット購入時に使用したクレジットカードの情報
	 */
	private List<SalesCreditDto> selectCardPayment(SalesCourseTicketsDto ticket) {
		return this.salesCreditDao.selectUsedCreditCardsBySalesNo(ticket.getCompanyCd(), ticket.getOfficeCd(), ticket.getTermId(), ticket.getSalesNo());
	}

	/**
	 * コースチケットの支払内訳を設定する
	 * @param tickets コースチケットのリスト
	 */
	// （こちらは従来版）2018/6/19 ※CSV出力形式差分のため上記にパラメータ違いのメソッド追加
	protected void setChargeTicketPaymentDetails(List<SalesChargeTicketsDto> tickets) {
		if (tickets == null || tickets.size() == 0) return;

		for (SalesChargeTicketsDto ticket : tickets) {
			setChargeTicketPaymentDetails(ticket);
		}
		return;
	}

	/**
	 * チャージチケットの支払内訳を設定する
	 * @param ticket コースチケット
	 */
	// （こちらは従来版）2018/6/19 ※CSV出力形式差分のため上記にパラメータ違いのメソッド追加
	// 2018/6/29 金種追加
	protected void setChargeTicketPaymentDetails(SalesChargeTicketsDto ticket) {
		List<TicketPaymentDetailsDto> paymentDetails = new ArrayList<TicketPaymentDetailsDto>();
		// 現金の場合
		if (ticket.getSadSaleProceedsCash() != null && ticket.getSadSaleProceedsCash() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.CASH);
			details.setPayment(ticket.getSadSaleProceedsCash());
			paymentDetails.add(details);
		}
		// クレジットカードの場合
		if (ticket.getSadSaleProceedsCredit() != null && ticket.getSadSaleProceedsCredit() != 0) {
			paymentDetails.addAll(createCreditPaymentDetails(selectCardPayment(ticket), ticket.getSadSaleProceedsCredit()));
		}
		// 商品券の場合
		if (ticket.getSadSaleProceedsTicket() != null && ticket.getSadSaleProceedsTicket() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.TICKET);
			details.setPayment(ticket.getSadSaleProceedsTicket());
			paymentDetails.add(details);
		}
		// チャージチケット利用の場合
		if (ticket.getSadUseCharge() != null && ticket.getSadUseCharge() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.CHARGE);
			details.setPayment(ticket.getSadUseCharge());
			paymentDetails.add(details);
		}
		// ポイント利用の場合
		if (ticket.getSadUsePoint() != null && ticket.getSadUsePoint() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.POINT);
			details.setPayment(ticket.getSadUsePoint());
			paymentDetails.add(details);
		}

		// **** 2018/6/29 追加(start)
		// Hmma02477Page使用
		// 送金
		// *********************************** 必要事項：TicketPaymentDetailsDtoに変数追加とメソッド改造等
		if (ticket.getSadReceivableRemittance() != null && ticket.getSadReceivableRemittance() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.REMITTANCE);
			details.setPayment(ticket.getSadReceivableRemittance());
			paymentDetails.add(details);
		}

		// 振込
		if (ticket.getSadReceivableTransfer() != null && ticket.getSadReceivableTransfer() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.TRANSFER);
			details.setPayment(ticket.getSadReceivableTransfer());
			paymentDetails.add(details);
		}

		// 振替
		if (ticket.getSadReceivableChange() != null && ticket.getSadReceivableChange() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.CHANGE);
			details.setPayment(ticket.getSadReceivableChange());
			paymentDetails.add(details);
		}
		// **** 2018/6/29 追加(end)

		ticket.setPaymentDetailsItems(paymentDetails);
		return;
	}


	// 2018/6/19 追加(start)

	/**
	 * コースチケットの支払内訳を設定する
	 * @param tickets コースチケットのリスト
	 */
	// 2018/6/19 CSV出力形式差分のため上記（既存）を用いてここにパラメータ違いのメソッド追加
	protected void setChargeTicketPaymentDetails(List<SalesChargeTicketsDto> tickets, List<TicketPaymentDetailsDto> allPayments) {
		// 支払種別（金種）を列出力するため
		// allPaymentsパラメータ追加：コースチケット全体における支払種別格納

		if (tickets == null || tickets.size() == 0) return;

		for (SalesChargeTicketsDto ticket : tickets) {
			setChargeTicketPaymentDetails(ticket, allPayments);
		}
		return;
	}

	/**
	 * チャージチケットの支払内訳を設定する
	 * @param ticket コースチケット
	 */
	// 2018/6/19 CSV出力形式差分のため上記（既存）を用いてここにパラメータ違いのメソッド追加
	protected void setChargeTicketPaymentDetails(SalesChargeTicketsDto ticket, List<TicketPaymentDetailsDto> allPayments) {
		List<TicketPaymentDetailsDto> paymentDetails = new ArrayList<TicketPaymentDetailsDto>();

		// 2018/6/19 追加(start)
		int flgAddPayments = 0;
		PaymentType chkType;
		PaymentType chkAllPaymentType;
		// 2018/6/19 追加(end)

		// 現金の場合
		if (ticket.getSadSaleProceedsCash() != null && ticket.getSadSaleProceedsCash() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.CASH);
			details.setPayment(ticket.getSadSaleProceedsCash());
			paymentDetails.add(details);
		}
		// クレジットカードの場合
		if (ticket.getSadSaleProceedsCredit() != null && ticket.getSadSaleProceedsCredit() != 0) {
			paymentDetails.addAll(createCreditPaymentDetails(selectCardPayment(ticket), ticket.getSadSaleProceedsCredit()));
		}
		// 商品券の場合
		if (ticket.getSadSaleProceedsTicket() != null && ticket.getSadSaleProceedsTicket() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.TICKET);
			details.setPayment(ticket.getSadSaleProceedsTicket());
			paymentDetails.add(details);
		}
		// チャージチケット利用の場合
		if (ticket.getSadUseCharge() != null && ticket.getSadUseCharge() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.CHARGE);
			details.setPayment(ticket.getSadUseCharge());
			paymentDetails.add(details);
		}
		// ポイント利用の場合
		if (ticket.getSadUsePoint() != null && ticket.getSadUsePoint() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.POINT);
			details.setPayment(ticket.getSadUsePoint());
			paymentDetails.add(details);
		}

		// 2018/7/5 追加(start)
		// 送金の場合
		if (ticket.getSadReceivableRemittance() != null && ticket.getSadReceivableRemittance() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.REMITTANCE);
			details.setPayment(ticket.getSadReceivableRemittance());
			paymentDetails.add(details);
		}
		// 振込の場合
		if (ticket.getSadReceivableTransfer() != null && ticket.getSadReceivableTransfer() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.TRANSFER);
			details.setPayment(ticket.getSadReceivableTransfer());
			paymentDetails.add(details);
		}
		// 振替の場合
		if (ticket.getSadReceivableChange() != null && ticket.getSadReceivableChange() != 0) {
			TicketPaymentDetailsDto details = new TicketPaymentDetailsDto();
			details.setPaymentType(TicketPaymentDetailsDto.PaymentType.CHANGE);
			details.setPayment(ticket.getSadReceivableChange());
			paymentDetails.add(details);
		}
		// 2018/7/5 追加(end)


		// 2018/6/19 追加(start)

		for (TicketPaymentDetailsDto paymentDetail: paymentDetails){
			// 合致無ければ追加
			flgAddPayments = 1;

			chkType = paymentDetail.getPaymentType();

			for (TicketPaymentDetailsDto allPayment : allPayments) {
				// 支払種別とカード種別
				chkAllPaymentType = allPayment.getPaymentType();

				// 2018/7/5 支払種別追加、送金:REMITTANCE、振込:TRANSFER、振替:CHANGE
				if(chkType == TicketPaymentDetailsDto.PaymentType.CASH
						|| chkType == TicketPaymentDetailsDto.PaymentType.TICKET
						|| chkType == TicketPaymentDetailsDto.PaymentType.CHARGE
						|| chkType == TicketPaymentDetailsDto.PaymentType.POINT
						|| chkType == TicketPaymentDetailsDto.PaymentType.REMITTANCE
						|| chkType == TicketPaymentDetailsDto.PaymentType.TRANSFER
						|| chkType == TicketPaymentDetailsDto.PaymentType.CHANGE){
					// これらの場合は支払方法のみ
					if(chkType.equals(chkAllPaymentType)){
						// 合致なので追加しない
						flgAddPayments = 0;
					}
				} else {
					// クレジットの場合
					if(chkType == TicketPaymentDetailsDto.PaymentType.CREDIT
						&& chkAllPaymentType == TicketPaymentDetailsDto.PaymentType.CREDIT
						&& allPayment.getCardTypeCd().equals(paymentDetail.getCardTypeCd()) ){
						// 両方合致なので追加しない
						flgAddPayments = 0;
					}
				}
			}

			// データが１件も存在しない場合、重複が存在しない場合は追加
			// allPaymentsは支払種別とカード種別のみ使用
			if(flgAddPayments == 0 && allPayments.size() == 0){
				allPayments.add(paymentDetail);
			} else if(flgAddPayments == 1){
				allPayments.add(paymentDetail);
			}
		}

		// 2018/6/19 追加(end)

		ticket.setPaymentDetailsItems(paymentDetails);
		return;
	}

	// 2018/6/19 追加(end)



	/**
	 * チャージチケット購入時に使用したクレジットカードの情報を取得する
	 * @param ticket チャージチケットの情報
	 * @return チャージチケット購入時に使用したクレジットカードの情報
	 */
	private List<SalesCreditDto> selectCardPayment(SalesChargeTicketsDto ticket) {
		return this.salesCreditDao.selectUsedCreditCardsByChargeTicketNo(ticket.getCompanyCd(), ticket.getOfficeCd(), ticket.getTermId(), ticket.getSalesChargeTicketsNo());
	}

	/**
	 * コースチケット・チャージチケット購入時に使用したクレジットカードの情報と商品代金を使用してカード支払いの内訳を作成する
	 * @param creditList コースチケット・チャージチケット購入時に使用したクレジットカードの情報
	 * @param goodsSalesProceeds 商品代金
	 * @return 商品購入時に使用したクレジットカードの内訳
	 */
	private List<TicketPaymentDetailsDto> createCreditPaymentDetails(List<SalesCreditDto> creditList, Integer goodsSalesProceeds) {
		if (creditList == null || creditList.size() == 0) return new ArrayList<TicketPaymentDetailsDto>();

		Map<Integer, TicketPaymentDetailsDto> result = new LinkedHashMap<Integer, TicketPaymentDetailsDto>();
		BigDecimal maxGoodsSales = new BigDecimal(goodsSalesProceeds);
		Integer totalGoodsSales = 0;
		Integer maxPaymentCardType = null;
		for (SalesCreditDto credit : creditList) {
			// カード毎の支払い金額を算出
			BigDecimal useCreditRate = new BigDecimal(credit.getPaymentRate());
			BigDecimal useCreditAmount = maxGoodsSales.multiply(useCreditRate);
			useCreditAmount.setScale(0, RoundingMode.HALF_UP);

			// 支払内訳を作成
			TicketPaymentDetailsDto paymentDetails = new TicketPaymentDetailsDto();
			paymentDetails.setPaymentType(PaymentType.CREDIT);
			paymentDetails.setCardTypeCd(credit.getCardTypeCd());
			paymentDetails.setCardName(credit.getCardName());
			paymentDetails.setCardDispOrder(credit.getDispOrder());
			// 2018/7/5 変更(start)
			// paymentDetails.setPayment(useCreditAmount.intValue());	// 変更前
			if(credit.getDeposit() == null){
				paymentDetails.setPayment(useCreditAmount.intValue());
			} else {
				paymentDetails.setPayment(credit.getDeposit());
			}
			// 2018/7/5 変更(end)
			result.put(paymentDetails.getCardTypeCd(), paymentDetails);

			// カード毎の支払金額を合計する（あとで誤差を修正するため）
			totalGoodsSales += paymentDetails.getPayment();

			// 支払金額の割合が一番大きいカードを特定する
			if (credit.isMaxPaymentRateFlg()) maxPaymentCardType = paymentDetails.getCardTypeCd();
		}

		// カード毎の支払金額の合計と商品金額の誤差を支払金額の割合が一番大きいカードの支払い金額で調整する
		TicketPaymentDetailsDto maxPaymentCard = result.get(maxPaymentCardType);
		Integer maxPayment = maxPaymentCard.getPayment();
		maxPayment += goodsSalesProceeds - totalGoodsSales;
		maxPaymentCard.setPayment(maxPayment);
		result.put(maxPaymentCardType, maxPaymentCard);

		return new ArrayList<TicketPaymentDetailsDto>(result.values());
	}


	/**
	 * 支払金種（内訳）をCSV出力用の文字列に変換する
	 * @param paymentDetailsList 支払金種（内訳）
	 * @return CSV出力用文字列
	 */
	protected String convertPaymentDetailsToStr(List<TicketPaymentDetailsDto> paymentDetailsList) {
		StringBuilder result = new StringBuilder("");
		if (paymentDetailsList == null || paymentDetailsList.size() == 0) return result.toString();
		for (TicketPaymentDetailsDto payment : paymentDetailsList) result.append("　" + payment.getPaymentName() + ":" + payment.getPayment() + "円");
		return result.substring(1);
	}


	/**
	 * 支払金種（内訳）をCSV出力用の文字列に変換する
	 * @param paymentDetailsList 支払金種（内訳）
	 * @return CSV出力用文字列
	 *
	 * 2018/6/11 added
	 */
	protected String convertPaymentDetailsToStr(List<TicketPaymentDetailsDto> paymentDetailsList, TicketPaymentDetailsDto allPayment) {
//	protected String convertPaymentDetailsToStr(List<TicketPaymentDetailsDto> paymentDetailsList, List<TicketPaymentDetailsDto> allPayments) {
		// 半角スペース１個入れる（数値無い場合の空白）
		StringBuilder result = new StringBuilder(" ");
		if (paymentDetailsList == null || paymentDetailsList.size() == 0) return result.toString();
		for (TicketPaymentDetailsDto payment : paymentDetailsList){
			// 支払種別
			if(payment.getPaymentType().equals(allPayment.getPaymentType())){
				// 支払種別同一
				if(payment.getPaymentType().equals(TicketPaymentDetailsDto.PaymentType.CREDIT)){
					if(payment.getCardTypeCd().equals(allPayment.getCardTypeCd())){
						// クレジットカード支払いの場合は
						// カード種別合致時
						result.append( payment.getPayment() );
					}
				} else {
					// クレジットカード支払以外は支払種別合致時
					result.append( payment.getPayment() );
				}
			}
		}
		return result.substring(1);
	}

	/**
	 * vacuum実行中チェック
	 */
	public void checkVacuum() {
		if (this.hanyouMastDao.selectVacuum()) {
			throw new SRuntimeException("Eapp0062");
		}
	}
}
