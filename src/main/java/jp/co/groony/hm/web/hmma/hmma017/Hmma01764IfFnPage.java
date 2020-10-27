/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma017;


import java.io.IOException;
import java.sql.Timestamp;

import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.logic.CompanyLogic;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;


/**
 * 顧客データインポート処理日付画面
 * @author ootsubo
 *
 */
public class Hmma01764IfFnPage extends Hmma017Page {
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * CSVファイル名
	 */
	@PageScope
	public String csvFileName;
	
	/**
	 * インポート日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp importDatetime;	
	
/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/
	/**
	 * アプリ利用会社共通ロジック
	 */
	public transient CompanyLogic companyLogic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize()throws Exception {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		CompanyDto companyDto = 
			this.companyLogic.getCompanyById( this.hansokuUserDto.getCompanyCd() );
		
		this.importDatetime = companyDto.getInportDatetime();
		this.csvFileName = this.getCsvFileName();
		
		return null;
	}
	
	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		
		return null;
	}
	
	/**
	 * CSVファイル名取得
	 * @return
	 * @throws IOException
	 */
	private String getCsvFileName() throws IOException {
		
//		String csvFilePath = 
//			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
//			File.separator + 
//			HmConst.COMPANY_FOLDER_NAME + 
//			File.separator + 
//			this.hansokuUserDto.getCompanyCd() + 
//			File.separator + 
//			HmConst.KKANRI_FOLDER_NAME + 
//			File.separator + 
//			HmConst.IMPORT_DATA_FOLDER_NAME;
//		
//		List<File> li = GrFile.getFileListInDir( csvFilePath );
//		for( File file : li ) {
//			if( true == GrFile.isCSVFile( file.getName() ) ) {
//				return file.getName();
//			}
//		}
		
		CompanyDto companyDto = 
			this.companyLogic.getCompanyById( this.hansokuUserDto.getCompanyCd() );
		
		if( null == companyDto ) {
			return null;
		}
		
		return companyDto.getImportFile();
	}
}
			

