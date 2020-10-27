package jp.co.groony.hm.logic;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrFile;

public class EcSalesTemporaryLogic {
	/**
	 * 購入者一覧エクスポートフォルダ名
	 */
	public static final String ECST_FOLDER_NAME = "ecsales";
	/**
	 * エクスポートフォルダ名
	 */
	public static final String ECST_EXPORT_FOLDER_NAME = "exportdata";
	/**
	 * エクスポートファイル名
	 */
	public static final String ECST_EXPORT_FNAME = "ecstExport.csv";
	/**
	 * エクスポート処理結果ファイル名
	 */
	public static final String ECST_EXPORT_RESULT_FNAME = "ecstExportResult.txt";

	/**
	 * インポート・エクスポートステータス（未処理）
	 */
	public static final String IMPEXP_STS_YET = "0";

	/**
	 * インポート・エクスポートステータス（処理中）
	 */
	public static final String IMPEXP_STS_IN = "1";

	/**
	 * インポート・エクスポートステータス（処理済み）
	 */
	public static final String IMPEXP_STS_END = "2";

	/**
	 * インポート・エクスポートステータス（処理キャンセル）
	 */
	public static final String IMPEXP_STS_CANCEL = "3";

	/**
	 * インポート・エクスポートステータス（処理指示）
	 */
	public static final String IMPEXP_STS_INDICATE = "4";

	/**
	 * インポート・エクスポートステータス（処理エラー）
	 */
	public static final String IMPEXP_STS_ERR = "9";

	/**
	 * 購入者一覧情報エクスポートファイルパスの取得
	 * @throws IOException
	 */
	public String getExportFilePath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			ECST_FOLDER_NAME + File.separator +
			ECST_EXPORT_FOLDER_NAME + File.separator +
			ECST_EXPORT_FNAME;

		return ret;
	}
	/**
	 * 購入者一覧情報エクスポート処理結果ディレクトリーパスの取得
	 * @throws IOException 
	 */
	public String getExportResultDirectoryPath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			ECST_FOLDER_NAME + File.separator +
			ECST_EXPORT_FOLDER_NAME + File.separator ;

		return ret;
	}
	/**
	 * 購入者一覧情報エクスポート処理結果ファイルパスの取得
	 * @throws IOException
	 */
	public String getExportResultFilePath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			ECST_FOLDER_NAME + File.separator +
			ECST_EXPORT_FOLDER_NAME + File.separator +
			ECST_EXPORT_RESULT_FNAME;

		return ret;
	}

	/**
	 * 購入者一覧情報エクスポートファイルの有無
	 * @throws IOException
	 */
	public boolean isExistGoodsExportFile(final Integer companyCd) throws IOException{

		return GrFile.isExistFile(this.getExportFilePath(companyCd));

	}

	/**
	 * 状態ステータス
	 * @author s.miki
	 *
	 */
	public enum Status {
		NOT_CREDIT_COMPLETE(HmConst.NOT_CREDIT_COMPLETE, "クレジットカード未決済", 1),
		CREDIT_COMPLETE(HmConst.CREDIT_COMPLETE, "クレジットカード決済済み", 2),
		NOT_MONEY_RECEIVED(HmConst.NOT_MONEY_RECEIVED, "未入金", 3),
		MONEY_RECEIVED(HmConst.MONEY_RECEIVED, "入金済み", 4),
		DELIVERY_COMPLETE(HmConst.DELIVERY_COMPLETE, "配送完了", 5),
		DEFAULT("","", 6),
		;
		private String value;
		private String label;
		private int dispNo;
		private Status(String value, String label, int dispNo) {
			this.value = value;
			this.label = label;
			this.dispNo = dispNo;
		}

		public static String getValueName(String value) {
			for(Status m : values()) {
				if(m.value.equals(value)) return m.label;
			}
			return DEFAULT.label;
		}

		static public List<FormListDto> getList() {
			Status[] org = values();
			Arrays.sort(org, StatusComparator.INSTANCE);
			List<FormListDto> list = new ArrayList<FormListDto>();
			for(Status m : org) {
				if(DEFAULT == m) continue;
				list.add(new FormListDto(m.label, m.value));
			}
			return list;
		}

		private static class StatusComparator implements Comparator<Status> {
			public static final Comparator<? super Status> INSTANCE = new StatusComparator();

			@Override
			public int compare(Status arg0, Status arg1) {
				return arg0.dispNo - arg1.dispNo;
			}
		}
	}
}
