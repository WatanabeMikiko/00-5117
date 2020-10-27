package jp.co.groony.hm.web.hmma.hmma090;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.TabletTermDao;
import jp.co.groony.hm.dto.TabletTermDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrDes;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * タブレット端末設定
 * @author tamura;20147/08/29
 *
 */
public class Hmma090F1Logic extends Hmma090Logic {

	/**
	 * タブレット端末情報 Dao
	 */
	public TabletTermDao tabletTermDao;

	/**
	 * 会社情報 Dao
	 * @author shimajiri;2010/12/03
	 */
	public CompanyDao companyDao;

	/**
	 * 端末リスト取得
	 * @author shimajiri;2010/12/07
	 * @param companyCd
	 * @param officeCd
	 * @return
	 * @throws IOException
	 */
	public List<TabletTermDto> getTabletTermList(Integer companyCd, Integer officeCd) throws IOException {
		List<TabletTermDto> list = new ArrayList<TabletTermDto>();
		list = this.tabletTermDao.selectOfficeTermList(companyCd, officeCd);

		String rootDir = hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);
		if (rootDir.length() - 1 == rootDir.lastIndexOf("/")) {
			rootDir = rootDir.substring(0, rootDir.length() - 1);
		}
		for (TabletTermDto dto : list) {
			String qrPath = makeQrPath(rootDir, companyCd, "/");
			String tabletQrPath = makeTabletQrPath(qrPath, officeCd, dto.getModelName().toLowerCase().replace(" ", ""), String.valueOf(dto
					.getTabTermId()), "/");
			dto.setTabletQrUrl(tabletQrPath);
		}

		return list;
	}

	/**
	 * 更新
	 * @author shimajiri;2010/12/07
	 * @param posTermList
	 * @param posTermNewList
	 * @return
	 */
	public int updTabletTerm(List<TabletTermDto> tabletTermList, List<TabletTermDto> tabletTermNewList, String updUser) {
		Integer res = 0;
		// 同じ端末検索
		for (TabletTermDto dto : tabletTermList) {
			for (TabletTermDto dto2 : tabletTermNewList) {
				// 同期番号で
				if (dto.getTabSerialIdPara().equals(dto2.getTabSerialIdPara()) == false) {
					continue;
				}
				// 更新フラグ
				boolean insFlg = false;
				if (dto.getModelName().equals(dto2.getModelName()) == false) {
					insFlg = true;
				}
				if (dto.getTermName().equals(dto2.getTermName()) == false) {
					insFlg = true;
				}
				if (dto.getAppType().equals(dto2.getAppType()) == false) {
					insFlg = true;
				}
				if ((dto.isSyncFlag() == dto2.isSyncFlag()) == false) {
					insFlg = true;
				}
				if (insFlg) {
					// 更新
					try {
						res += this.tabletTermDao.update(dto2);
					} catch (NotSingleRowUpdatedRuntimeException e) {
						// 排他エラー
						throw new SRuntimeException("Wapp0001");
					}
					// SQLから更新時の排他エラーが出ない時のため、自前エラー排出
					if (res.equals(0)) {
						// 排他エラー
						throw new SRuntimeException("Wapp0001");
					}

					try {
						// QRコード削除
						delQrCode(dto.getCompanyCd(), dto.getOfficeCd(), dto.getModelName().toLowerCase().replace(" ", ""),
								String.valueOf(dto.getTabTermId()));
						// QRコード作成
						createQrCode(dto.getCompanyCd(), dto2.getOfficeCd(), dto2.getModelName().toLowerCase().replace(" ", ""),
								String.valueOf(dto2.getTabTermId()));
					} catch (Exception e) {
						e.printStackTrace();
					}

					break;
				}
			}
		}

		return res;

	}

	/**
	 * 削除
	 * @author shimajiri;2010/12/07
	 * @param posTermList
	 * @return
	 */
	public int delPosTerm(Long tabtermId) {
		Integer res = 0;
		TabletTermDto dto = new TabletTermDto();
		dto = this.tabletTermDao.selectByUniqueId(tabtermId);
		// 削除
		try {
			res = this.tabletTermDao.delete(dto);
		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
		return res;
	}

	/**
	 * 登録
	 * @author shimajiri;2010/12/07
	 * @param page
	 * @throws Exception
	 */
	public void insPosTerm(Hmma090F1Page page) {

		Integer posCnt = this.tabletTermDao.selectUnycName(page.getHansokuUserDto().getCompanyCd(), page.selectOffice,
				page.termNameIns);
		// 同じ名前はエラー
		if (posCnt.equals(1) == true) {
			throw new SRuntimeException("Eapp1912");
		}

		TabletTermDto dto = new TabletTermDto();
		// いろいろセット
		dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		dto.setOfficeCd(page.selectOffice);
		dto.setSyncFlag(true);
		dto.setTermName(page.termNameIns);
		dto.setModelName(page.tabSerialNoIns);
		dto.setChangeAutoUpdateFlag(false);
		dto.setRegUser(page.getHansokuUserDto().getHaUserId());
		dto.setRegDate(GrDate.getSysTimestamp());
		dto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		dto.setTimestamp(GrDate.getSysTimestamp());

		// 登録
		try {
			this.tabletTermDao.insert(dto);
		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		// QRコード作成
		try {
			createQrCode(dto.getCompanyCd(), dto.getOfficeCd(), dto.getModelName().toLowerCase().replace(" ", ""), String
					.valueOf(dto.getTabTermId() + 1));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * 全端末台数取得（会社）
	 * @author shimajiri;2010/12/03
	 * @param companyCd
	 * @return
	 */
	public Integer getCAllPtCnt(Integer companyCd) {
		Integer ptCAllCnt = 0;
		ptCAllCnt = this.tabletTermDao.selectByCompanyCd(companyCd);
		return ptCAllCnt;
	}

	/**
	 * 端末契約可能台数
	 * @author shimajiri;2010/12/03
	 * @param companyCd
	 * @return
	 */
	public Integer getCPosTermCnt(Integer companyCd) {
		return this.companyDao.selectPosTermCnt(companyCd);
	}

	/**
	 * QRコードファイルの生成
	 * 端末IDに半角スペースが入るとエラーになるため、半角文字に置換した上でスペースを除去
	 * @param companyCd
	 * @param officeCd
	 * @param tabSerialId
	 * @throws IOException
	 */
	private void createQrCode(Integer companyCd, Integer officeCd, String tabSerialId, String tabUniqe)
			throws Exception {

		// QRコードに設定するIPアドレスを取得
		String data = hmProp.rPropStr(HmConst.HM_WEBAPP_ROOT_PROPKEY);

		URL url = new URL(data);

		String domain = url.getHost();

		// タブレット情報
		String info = companyCd + "," + officeCd + "," + tabSerialId + "," + tabUniqe + "," + domain;

		//POSに返す値を暗号化する
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(baos);
		dos.writeBytes(info);
		byte[] byteData = baos.toByteArray();
		dos.close();
		baos.close();

		String key = GrDes.createKey(this.hmCommonLogic.getStrParam(null, null, "des.seed.key.login.password"));

		byte[] encryptData = GrDes.encrypt(byteData, key);

		String vales = "";
		for (byte b : encryptData) {
			vales += b;
		}
		System.out.println(vales);

		vales = GrDes.byteArrayToStr(encryptData);

		String rootDir = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
		// フォルダパス
		String qrPath = makeQrPath(rootDir, companyCd, File.separator);

		// フォルダ生成
		if (!GrFile.isExistFile(qrPath)) {
			GrFile.makeDirectory(qrPath);
		}
		// ファイルパス作成
		String tabletQrPath = makeTabletQrPath(qrPath, officeCd, tabSerialId, tabUniqe, File.separator);
		// ファイルの削除
		if (GrFile.isExistFile(tabletQrPath)) {
			GrFile.del(tabletQrPath);
		}
		GrStr.createQRCode(vales, tabletQrPath);

	}

	/**
	 * 変更前QRコードの削除
	 * @param companyCd
	 * @param officeCd
	 * @param tabSerialId
	 * @throws Exception
	 */
	public void delQrCode(Integer companyCd, Integer officeCd, String tabSerialId, String tabUniq) throws Exception {
		String rootDir = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
		// フォルダパス
		String qrPath = makeQrPath(rootDir, companyCd, File.separator);
		// ファイルパス作成
		String tabletQrPath = makeTabletQrPath(qrPath, officeCd, tabSerialId, tabUniq, File.separator);
		// ファイルの削除
		if (GrFile.isExistFile(tabletQrPath)) {
			GrFile.del(tabletQrPath);
		}
	}

	/**
	 * QRコード用のフォルダパス
	 * @param rootDir
	 * @param companyCd
	 * @return
	 */
	public String makeQrPath(String rootDir, Integer companyCd, String sep) {
		return rootDir
				+ sep
				+ HmConst.COMPANY_FOLDER_NAME
				+ sep
				+ companyCd
				+ sep
				+ HmConst.TABLET_FOLDER_NAME;
		//		+ File.separator
		//		+ tabSerialId;
	}

	/**
	 * ファイル名作成（タブレットQRコード）
	 * @param qrPath
	 * @param officeCd
	 * @param tabSerialId
	 * @return
	 */
	public String makeTabletQrPath(String qrPath, Integer officeCd, String tabSerialId, String tabUniqe, String sep) {
		return qrPath + sep + officeCd + "_" + tabSerialId + "_" + tabUniqe + "_" + HmConst.TABLET_QR_FILE_NAME;
	}

}
