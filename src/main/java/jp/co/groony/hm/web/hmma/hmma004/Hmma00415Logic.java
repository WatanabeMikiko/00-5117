/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CouponTemplateDao;
import jp.co.groony.hm.dto.CouponTemplateDto;
import jp.co.groony.util.GrFile;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * クーポンテンプレート変更画面ロジッククラス
 * @author ikemoto
 *
 */
public class Hmma00415Logic extends Hmma004Logic {

	/**
	 * クーポンテンプレートテーブル共通DAO
	 */
	public CouponTemplateDao couponTemplateDao;

	/**
	 * テンプレート変更
	 * @param  ページクラス
	 * @return 更新データ
	 */
	public int doUpdate(final Hmma00415Page page){

		int cnt = 0;	//登録結果件数

		//引数のチェック
		if(null == page) return cnt;

		//画面情報をテーブルDTOにセット
		final CouponTemplateDto dto = setTableDto(page);

		//更新
		try{
			cnt = this.couponTemplateDao.update(dto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private CouponTemplateDto setTableDto(final Hmma00415Page page){

		CouponTemplateDto cTemplateDto = new CouponTemplateDto();

		cTemplateDto.setCtNo(page.ctDtoForUpdItems.get(0).getCtNo());
		//mgTemplateDto.setMgNo(page.mgNoPd);
		cTemplateDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		cTemplateDto.setCtName(page.ctName);
		cTemplateDto.setCtCouponHtml(page.ctText);
		cTemplateDto.setSysInfo(
				page.ctDtoForUpdItems.get(0).getRegUser(), page.ctDtoForUpdItems.get(0).getRegDate(), page.getHansokuUserDto().getHaUserId(), page.ctDtoForUpdItems.get(0).getTimestamp());

		return cTemplateDto;
	}

	/**
	 * テンプレート情報削除
	 * @param
	 * @return
	 */
	public int deleteById(Hmma00415Page page){

		CouponTemplateDto ctDto = new CouponTemplateDto();
		ctDto.setCtNo(page.ctDtoForUpdItems.get(0).getCtNo());	//キー情報の設定
		ctDto.setSysInfo(null, null, null, page.ctDtoForUpdItems.get(0).getTimestamp());	//排他情報の設定

		//削除
		int cnt = 0;
		try{
			//DB削除
			cnt = this.couponTemplateDao.delete(ctDto);
		}catch (NotSingleRowUpdatedRuntimeException e){
    		//排他警告
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * メール使用画像の一時フォルダを正規フォルダに移動する
	 * @throws IOException、SRuntimeException
	 */
	public void moveMgcttmp(final Hmma00415Page page) throws IOException{

		//テンポラリフォルダ再作成
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			page.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.CT_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + page.ctTempDir + File.separator +
			HmConst.IMAGE_FOLDER__NAME + File.separator;

		//メルマガフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			page.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.CT_FOLDER_NAME + File.separator +
			page.ctDtoForUpdItems.get(0).getCtNo() + File.separator +
			HmConst.IMAGE_FOLDER__NAME + File.separator;

		//フォルダ移動
		GrFile.moveDirectory(srcDir, destDir);
		//一時フォルダの削除
		GrFile.del(srcDir);

	}
}
