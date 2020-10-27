/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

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
import jp.co.groony.hm.dao.BeautyContractDetailsDao;
import jp.co.groony.hm.dao.BeautyContractTitleDao;
import jp.co.groony.hm.dto.BeautyContractDetailsDto;
import jp.co.groony.hm.dto.BeautyContractTitleDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

/**
 * 契約書タイトル メンテナンス　ロジック
 * @author T.Ohuchi
 *
 */
public class Hmma090G5Logic extends Hmma090Logic {

	/**
	 * 契約書タイトル（出力しない:0、出力する:1）
	 */
    public static final String BEAUTY_TITLE_USEKBN_00 = "0";
    public static final String BEAUTY_TITLE_USEKBN_01 = "1";

	/**
	 * 契約書タイトルDAO
	 */
	public BeautyContractTitleDao beautyContractTitleDao;

	/**
	 * 契約条項DAO
	 */
	public BeautyContractDetailsDao beautyContractDetailsDao;


	/**
	 * 契約書タイトルリストの取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<BeautyContractTitleDto> getBeautyContractTitleDtoList(Integer companyCd) {

		return beautyContractTitleDao.selectBeautyContractTitleDto(companyCd);

	}

	/**
	 * 契約書タイトルリスト件数の取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param titleCategoryCd
	 * @return
	 */
	public Integer getSelectBytitleCount(Integer companyCd, Integer officeCd, Integer titleCategoryCd) {

		return beautyContractTitleDao.selectByTitleUpdateCount(companyCd, officeCd, titleCategoryCd);

	}


	/**
	 * 契約書項目リスト件数の取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param titleCategoryCd
	 * @return
	 */
	public Integer getSelectBydetailsCount(Integer companyCd, Integer officeCd, Integer titleCategoryCd) {

		return beautyContractTitleDao.selectBydetailsCount(companyCd, officeCd, titleCategoryCd);

	}


	/**
	 * 契約書タイトルの登録
	 */
	public void insBeautyContractTitle(final Hmma090G5Page page){

		BeautyContractTitleDto BeautyContractTitleDto = new BeautyContractTitleDto();

		//選択中の店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupMappingDao.getOfficeCdByTenpoGroupNo(page.getHansokuUserDto().getCompanyCd(), Integer.valueOf(page.tenpoGroup));

		BeautyContractTitleDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		BeautyContractTitleDto.setOfficeCd(officeCd);
		BeautyContractTitleDto.setTitleCategoryName(page.titleNameForIns);
		BeautyContractTitleDto.setTitleDspOrder(page.dispOrderForIns);
		BeautyContractTitleDto.setTitleDspKbn(page.titleNameUseKbnForIns);
		BeautyContractTitleDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		BeautyContractTitleDto.setRegDate(GrDate.getSysTimestamp());
		BeautyContractTitleDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		BeautyContractTitleDto.setUpdDate(GrDate.getSysTimestamp());

		beautyContractTitleDao.insert(BeautyContractTitleDto);

	}

	/**
	 * 契約書タイトルの更新
	 */
	public void updBeautyContractTitle(BeautyContractTitleDto BeautyContractTitleDto, String userId){

		BeautyContractTitleDto.setUpdUser(userId);

		beautyContractTitleDao.update(BeautyContractTitleDto);

	}

	/**
	 * 契約書タイトルの削除
	 */
	public void delBeautyContractTitle(BeautyContractTitleDto BeautyContractTitleDto){

		beautyContractTitleDao.delete(BeautyContractTitleDto);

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
	 * 契約書印刷用PDF作成
	 * @param contList
	 * @param tmpFolder
	 * @return
	 * @throws Exception
	 */
	public String createContractListPdf(List<BeautyContractDetailsDto> contList, String workFolder) throws Exception{
		//タイトル文字フォント（ゴシック14pt）の定義
		Font font_g14			= new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),14);
		//文字フォント（ゴシック8pt）の定義
		Font font_g8			= new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),8);
		//タイトル行（表の1行目）の色の定義
		Color titleColor		= new Color(217,217,217);
		//１ページの件数の定義
		int pageSize			= 40;
		//ページサイズの定義（A4縦で指定　A4横PageSize.A4.rotate()）
		Document doc			= new Document(PageSize.A4, 50, 50, 50, 50);
		//ＰＤＦファイルの作成
		//PDF保存フォルダ
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
//					HmConst.COMPANY_FOLDER_NAME +
//					File.separator +
//					contList.get(0).getCompanyCd() +
//					File.separator +
//					HmConst.OFFICE_FOLDER_NAME +
//					File.separator +
//					contList.get(0).getOfficeCd() +
//					File.separator +
					HmConst.TABLET_CONTRACT_FOLDER_NAME +
					File.separator +
					workFolder ;

		GrFile.makeDirectory(dir);
		PdfWriter pdfwriter = PdfWriter.getInstance(doc, new FileOutputStream(dir + File.separator + "contract_list.pdf"));


		//ヘッダータイトルの設定
		String tenpoName = contList.get(0).getOfName();

		// タイトル
		String headerTitle = contList.get(0).getTitleCategoryName() ;

		//ヘッダーの設定
		HeaderFooter header = new HeaderFooter(new Phrase( headerTitle, font_g14), false);
		header.setAlignment(Element.ALIGN_CENTER);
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
		// 条項項番
		row.put("width",		"30");
		row.put("dataAlign",				Integer.toString(Element.ALIGN_LEFT));
		tableDefine.put(cnt++, row) ;
		row = new HashMap<String, String>();
		// 条項内容
		row.put("width",		"100");
		row.put("dataAlign",				Integer.toString(Element.ALIGN_LEFT));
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

		//出力の開始
		doc.open();

		//テーブル内データ作成
		int tableRow					= 0;		//処理対象の行数
		boolean prevBorderWidthBoldFlg	= false;	//罫線幅切替フラグ
		for( BeautyContractDetailsDto conDto : contList ){
			//次行数へシフト
			tableRow++;
			//改ページの判定
			boolean newPage			= (tableRow >= pageSize);

			//データの出力
			LinkedList<String> cell_list = new LinkedList<String>();
			// 条項項番
			cell_list.add(conDto.getDetailsCategoryDspNo()) ;
			// 条項内容
			cell_list.add(conDto.getDetailsCategoryName()) ;
			for (int i = 0; i < cell_list.size(); i++) {
				PdfPCell cell = new PdfPCell(new Phrase(cell_list.get(i), font_g8));
				row = tableDefine.get( i );
				cell.setHorizontalAlignment(Integer.parseInt(row.get("dataAlign")));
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


}
