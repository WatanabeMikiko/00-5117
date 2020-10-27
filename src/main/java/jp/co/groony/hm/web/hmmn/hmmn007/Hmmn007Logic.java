/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn007;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PopCategoryDao;
import jp.co.groony.hm.dao.PopDesignDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PopCategoryDto;
import jp.co.groony.hm.dto.PopDesignDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrImage;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * DTPデザイン登録共通
 * @author ikemoto
 *
 */
public class Hmmn007Logic extends HmmnLogic {

	/**
	 * DTPカテゴリテーブル共通DAO
	 */
	public PopCategoryDao popCategoryDao;

	/**
	 * DTPデザインテーブル共通DAO
	 */
	public PopDesignDao popDesignDao;

	/**
	 * DTPカテゴリ全件数取得
	 * @return
	 */
	public List<FormListDto> selectCategory() {

		List<PopCategoryDto> list = this.popCategoryDao.selectAll();

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

        for(PopCategoryDto dto : (List<PopCategoryDto>) list)
        {
    		final FormListDto fldto = new FormListDto(dto.getPcName(), dto.getPcNo().toString());
    		formList.add(fldto);
        }

        return formList;
	}

	/**
	 * DTPデザイン新規登録データチェック
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public void validateData(final UploadedFile uploadedFile)
	throws SRuntimeException{
		//アップロード画像ファイルのヴァリデーション
		this.hmCommonLogic.validateUploadImg(uploadedFile);

	}

	/**
	 * 画像のアップロードとDBに登録されているサイズを更新
	 * @param dto
	 * @param uploadedFile
	 */
	public double[] imageUpload(UploadedFile uploadedFile, Integer pcNo, Integer pdNo)
	throws IOException, InterruptedException {

		double[] imgSize = {0,0};

		//ファイルアップロード
		if(null != uploadedFile){
			//アップロードパス生成
			String wFilePath =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.POP_IMG_FOLDER_NAME + File.separator +
				pcNo + File.separator +
				pdNo + "." + GrFile.getExtention(GrFile.getFileName(uploadedFile.getName()));
			//アップロード
			this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);

        	imgSize = GrImage.getImageSize(wFilePath);
		}

		return imgSize;
	}

	/**
	 * フォルダー削除
	 * @param pcNo
	 * @param pdNo
	 * @throws Exception
	 */
	public void deleteDirectory( Integer pcNo, String pdImage )
	throws Exception{

		String delFilePath =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.POP_IMG_FOLDER_NAME + File.separator +
				pcNo + File.separator +pdImage;

		//フォルダー削除
		GrFile.del(delFilePath);
	}

	/**
	 * DTPデザイン情報取得
	 * @param
	 * @return
	 */
	public PopDesignDto imageSelectById(Integer pcNo, Integer pdNo)
	throws IOException {

		String imgUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
		HmConst.POP_IMG_FOLDER_NAME + "/";
		//DTPデザイン情報をDBより取得
		return this.popDesignDao.selectByDesignNo(pcNo, pdNo, imgUrl);
	}

}
