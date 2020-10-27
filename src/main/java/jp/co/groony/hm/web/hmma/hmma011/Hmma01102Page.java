/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma011;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;
import javax.imageio.ImageIO;
import javax.servlet.ServletContext;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PopDataDto;
import jp.co.groony.hm.dto.PopDataPartsDto;
import jp.co.groony.hm.dto.PopDesignDto;
import jp.co.groony.hm.web.hmma.logic.POPPDFLogic;
import jp.co.groony.hm.web.hmma.logic.POPThumbnailLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;


/**
 * POPデザイン一覧
 * @author ikemoto
 *
 */
public class Hmma01102Page extends Hmma011Page{

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/**
	 * POPカテゴリ番号
	 */
	@SubapplicationScope
	public Integer pcNo;

	/**
	 * POPカテゴリ名
	 */
	@SubapplicationScope
	public String pcName;

	/**
	 * POPデザイン番号
	 */
	@SubapplicationScope
	public Integer pdNo;

	/**
	 * POPデータ番号
	 */
	@PageScope
	public Integer pdtNo;

	/**
	 * アップロード画像の伸縮率
	 */
	@PageScope
	@LongRange(minimum = 10, maximum = 300, target="doImageUpLoad")
	public Integer expandRate;
	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 画像縦サイズ
	 */
	@SubapplicationScope
	public double pdSizeY;

	/**
	 * 画像横サイズ
	 */
	@SubapplicationScope
	public double pdSizeX;

	/**
	 * 画像表示倍率
	 */
	@SubapplicationScope
	public double pdDispRate;

	/**
	 * デザイン名
	 */
	@SubapplicationScope
	public String pdName;

	/**
	 * 画像ファイル
	 */
	@SubapplicationScope
	public String pdImage;

	/**
	 * 画像ファイルURL
	 */
	@SubapplicationScope
	public String imageUrl;

	/**
	 * アップロード画像（表示用）
	 */
	@PageScope
	public int upLoadImageIndex;
	/**
	 * アップロード画像（表示用）
	 */
	@SubapplicationScope
	public List<PopUpLoadImgDto> upLoadImageItems = new ArrayList<PopUpLoadImgDto>();

	/**
	 * 画像のHTMLタグ
	 */
	@PageScope
	public String imgTag;

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * view倍率
	 */
	@Required
	@PageScope
	public String viewRatio;

	/**
	 * 画像
	 */
	@PageScope
	public UploadedFile uploadedFile;

	/**
	 * テキスト
	 */
	@PageScope
	public String popUserComment;

	/**
	 * フォント
	 */
	@Required
	@PageScope
	public String putFont;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * POPデザイン表示列数
	 */
	@SubapplicationScope
	public Integer pcDesignCol;

	/**
	 * 画像ファイルURL（カンマ区切りでアップロードされた画像URLを複数）
	 */
	@PageScope
	public String arreyimageUrl = "";

	/**
	 * アップロード画像のidと表示位置をカンマ区切りで返す
	 * ファイル名:posX:posY,id:posX:posY,......
	 */
	@PageScope
	public String arreyimageData = "";

	/**
	 * ごみ箱へ移動された画像をカンマ区切りで記述
	 */
	@PageScope
	public String removeimage = "";

	/**
	 * クリックで選択した画像
	 */
	@PageScope
	public String activeImage = "";

	/**
	 * ユーザデータURL
	 */
	@PageScope
	public String hmDataUrl = "";

	/**
	 * 選択されている画像
	 */
	@PageScope
	public String currImg = "";

	/**
	 * 選択されている画像の拡大比
	 */
	@PageScope
	public String currImgRatio;

	/**
	 * 画像の拡大実行有無
	 */
	@PageScope
	public boolean currImgZoom = false;

	/**
	 * view倍率変更有無
	 */
	@PageScope
	public boolean chViewRatioVal = false;

	/**
	 * view倍率リスト
	 */
	@PageScope
	public List<FormListDto> viewRatioItems;

	/**
	 * 別名で保存フラグ
	 */
	@PageScope
	public boolean saveAsFlag = false;

	/**
	 * POPデータ名
	 */
	@PageScope
	public String pdtName;

	/**
	 * フォントリスト
	 */
	@PageScope
	public List<FormListDto> putFontItems;
	// 20100411 Hamada Add Start
	/**
	 * 編集する画像名
	 */
	@PageScope
	public String editImageInfo;

	/**
	 * 画像編集する場合のフラグ
	 */
	@PageScope
	public boolean remakeFlg;

	/**
	 * 画像をダブルクリックして編集対象にした時のフラグ
	 */
	@PageScope
	public boolean editFlg;

	@PageScope
	public boolean imgUpFlg;

	@PageScope
	public String divPos;

	@PageScope
	public String beforeRatio;

	// 20100411 Hamada Add End
	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * pdfのプリント時にtrue、画面のonroadでpdfを表示する
	 */
	@PageScope
	public boolean pdfPrintFlg = false;

	/**
	 * 画面表示でカウントされる
	 */
	@PageScope
	public String viewDispCnt = "0";

	/**
	 * カウント前の値
	 * prerenderで比較する
	 */
	@PageScope
	public String viewPreDispCnt = "0";

	/**
	 * 新規テキストフラグ
	 * true：新規テキスト、false：保存済みテキスト
	 */
	@PageScope
	public boolean addNewFlg = true;

	/**
	 * サブミットされた事を示すフラグ
	 */
	@PageScope
	public boolean submitFlg;

	/**
	 * 倍率変更フラグ
	 */
	@PageScope
	public boolean viewRatioChangeFlg;

	/**
	 * 当画面初期表示フラグ
	 */
	@PageScope
	public boolean firstFlg;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画像アップロードtempフォルダー
	 */
	@PageScope
	public String imageTmpFolder = "";

	/**
	 * 画面ロジック
	 */
	public transient Hmma01102Logic hmma01102Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma011_hmma01102";

	/**
	 * アップロード画像
	 */
	@SubapplicationScope
	public HashMap<String, PopUpLoadImgDto> upLoadImageList = new HashMap<String, PopUpLoadImgDto>();


	/**
	 * アップロード画像
	 */
	@SubapplicationScope
	public HashMap<String, PopUpLoadImgDto> upLoadImageList2 = new HashMap<String, PopUpLoadImgDto>();

	/**
	 * アップロード画像(削除用)
	 */
	@PageScope
	public HashMap<String, PopUpLoadImgDto> deleteImageList = new HashMap<String, PopUpLoadImgDto>();

	/**
	 * POPデータ
	 */
	@PageScope
	public PopDataDto popDataDto = new PopDataDto();

	/**
	 * POPデータパーツ
	 */
	@PageScope
	public HashMap<String, PopDataPartsDto> popDataPartsList = new HashMap<String, PopDataPartsDto>();

	/**
	 *  サーブレッドコンテキスト
	 */
	public ServletContext sc;

	/**
	 *  PDF生成ロジック
	 */
	public POPPDFLogic popPdfLogic;

	/**
	 *  サムネイル生成ロジック
	 */
	public transient POPThumbnailLogic popThumbnailLogic;
	// 20100411 Hamada Add Start
	/**
	 * 画像変更前のX座標
	 */
	@PageScope
	public double dblBeforPosX = 0;

	/**
	 * 画像変更前のY座標
	 */
	@PageScope
	public double dblBeforPosY = 0;
	// 20100411 Hamada Add End

	/**
	 * ボタンに表示する文字列（横書き）
	 */
	@PageScope
	public String btnAddImgTextH = "";

	/**
	 * ボタンに表示する文字列（縦書き）
	 */
	@PageScope
	public String btnAddImgTextV = "";
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.pdfPrintFlg = false;
		this.firstFlg = true;

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//初期検索
		//デザイン画像取得
		PopDesignDto dto = this.hmma01102Logic.selectPopDesign(this.pcNo, this.pdNo);
		//ページにセット
		this.setPageInfo(dto);

		//画像のクリア
		if (GrStr.isBlank(arreyimageData)) {
			upLoadImageList = new HashMap<String, PopUpLoadImgDto>();

			//view倍率
			this.viewRatioItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_POP_RATIO);
			this.viewRatio = "100";

			//フォントリストの設定
			this.putFontItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_FONT_KBN);
		}

		//データロード
		if(pdtNo == null){
			this.addNewFlg = true;
		} else {
			this.hmma01102Logic.loadPopData(this);
			this.addNewFlg = false;
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws IOException, InterruptedException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 不要なメッセージを消去
		this.clearMessages();

		//レイアウト情報設定
		this.setInfoForLayout();

		if( true == this.viewRatioChangeFlg ) {
			this.submitFlg = true;
		}
		//this.viewRatioChangeFlg = false;

		if (this.editFlg == false) {
			this.btnAddImgTextH = "横書きテキスト追加";
			this.btnAddImgTextV = "縦書きテキスト追加";
		} else {
			this.btnAddImgTextH = "横書きテキスト更新";
			this.btnAddImgTextV = "縦書きテキスト更新";
		}

		//F5で呼ばれた場合は処理しない
		//(F5で呼ばれた場合はカウントされないので前の値と同じになる)
		if (this.viewDispCnt.equals(this.viewPreDispCnt)) {
			return null;
		}

		this.viewPreDispCnt = this.viewDispCnt;

		Integer intMPosX = 0;
		Integer intMPosY = 0;

		if (GrStr.isBlank(this.beforeRatio)) {
			intMPosX = 2;
			intMPosY = 2;
		} else if (this.beforeRatio.equals("200")) {
			intMPosX = 1;
			intMPosY = 1;
		} else if (this.beforeRatio.equals("150")) {
			intMPosX = 1;
			intMPosY = 1;
		} else if (this.beforeRatio.equals("120")) {
			intMPosX = 2;
			intMPosY = 2;
		} else if (this.beforeRatio.equals("100")) {
			intMPosX = 2;
			intMPosY = 2;
		} else if (this.beforeRatio.equals("75")) {
			intMPosX = 3;
			intMPosY = 3;
		} else if (this.beforeRatio.equals("50")) {
			intMPosX = 4;
			intMPosY = 4;
		} else if (this.beforeRatio.equals("25")) {
			intMPosX = 8;
			intMPosY = 8;
		}

		/*
		//画像の拡大
		if (this.currImgZoom) {
			this.imgZoom();
			this.currImgZoom = false;
		}
		 */
		//view倍率変更
		if (this.chViewRatioVal) {
			if (!GrStr.isBlank(this.editImageInfo)) {
				if (this.editImageInfo.indexOf(":") >= -1) {
					String[] imgS = this.editImageInfo.split(":");
					//String[] strDivPos = this.divPos.split(":");
					double dRatio;
					if (this.beforeRatio != null) {
						dRatio = Double.parseDouble(this.viewRatio) / Integer.parseInt(this.beforeRatio);
					} else {
						dRatio = Double.parseDouble(this.viewRatio) / 100;
					}
					for(int i = 0; i < imgS.length; i++) {
						if (imgS[i].indexOf("txtimage") == -1) {


							String strFileNameBefor = this.hmma01102Logic.getUploadFilePath(this, this.upLoadImageList, imgS[i],2);

							String strFileNameBefor2 = this.hmma01102Logic.getUploadFilePath(this, this.upLoadImageList, imgS[i],3);

							if (strFileNameBefor != "") {
								//double dxPos = Integer.valueOf(strDivPos[i].substring(0,strDivPos[i].indexOf(",")));
								//double dyPos = Integer.valueOf(strDivPos[i].substring(strDivPos[i].indexOf(",")+1, strDivPos[i].length()));

								double dxPos = Integer.valueOf(strFileNameBefor.substring(strFileNameBefor.indexOf("image")+5,strFileNameBefor.indexOf("-"))) * dRatio;
								double dyPos = Integer.valueOf(	strFileNameBefor.substring(strFileNameBefor.indexOf("-")+1,strFileNameBefor.indexOf("."))) * dRatio;
								int ixPos  = (int)dxPos;
								int iyPos = (int)dyPos;
								String xPos = String.valueOf(ixPos);
								String yPos = String.valueOf(iyPos);

								this.dblBeforPosX =	new Double(imgS[i].substring(imgS[i].indexOf(",")+1,imgS[i].lastIndexOf(",")));
								this.dblBeforPosY = new Double(imgS[i].substring(imgS[i].lastIndexOf(",")+1,imgS[i].length()));
								// 画像再作成
								this.imageResize(xPos, yPos, strFileNameBefor2);
							}
						}
					}
				}
			}

			this.beforeRatio = this.viewRatio;

			this.editImageInfo = "";
			this.divPos = "";

			//アップロード画像の表示位置をセットする
			//this.hmma01102Logic.setImgDataStrM(this.arreyimageData, this.upLoadImageList, this.removeimage, this.deleteImageList, intMPosY, intMPosX);
			this.hmma01102Logic.setImgDataStr(this.arreyimageData, this.upLoadImageList, this.removeimage, this.deleteImageList);
			//現在までにアップロードされた画像のURLをカンマ区切りで表示
			this.arreyimageUrl = this.hmma01102Logic.getImgUrlStr(upLoadImageList);
			//現在までにアップロードされた画像のIDと表示位置をカンマ区切りで表示
			this.arreyimageData = this.hmma01102Logic.getImgDataStr(upLoadImageList);
			// 倍率変更フラグオフ
			this.chViewRatioVal = false;
			//ゴミ箱に入れた画像のクリア
			this.removeimage = "";
			this.uploadedFile = null;
			this.imgUpFlg = false;
		}

		setImgDataStrRevision(this.arreyimageData, this.upLoadImageList, this.removeimage, this.deleteImageList, intMPosY, intMPosX);
		//現在までにアップロードされた画像のIDと表示位置をカンマ区切りで表示
		this.arreyimageData = this.hmma01102Logic.getImgDataStr(upLoadImageList);

		/*
		//画像を表示用リストに入れ替える
        java.util.Set stKey = upLoadImageList.entrySet();
        java.util.Iterator ite = stKey.iterator();
        while (ite.hasNext())
        {
            Object o = ite.next();
            java.util.Map.Entry ent = (java.util.Map.Entry)o;
            //String key = (String)ent.getKey();
            PopUpLoadImgDto val = (PopUpLoadImgDto)ent.getValue();
            val.setImgTag("<img id='" + val.getImgId() + "' src='" + val.getImgSrc() + "' height='200' width='200'/>");
            upLoadImageItems.add(val);

        }
		 */

		return null;
	}


	public void resizeConfig() throws Exception {

		if (!GrStr.isBlank(this.arreyimageData)) {
			if (this.arreyimageData.indexOf(",") >= -1) {
				String[] imgS = this.arreyimageData.split(",");
				//String[] strDivPos = this.divPos.split(":");
				double dRatio;
				//				if (this.beforeRatio != null) {
				//					dRatio = Double.parseDouble(this.viewRatio) / Integer.parseInt(this.beforeRatio);
				//				} else {
				//					dRatio = Double.parseDouble(this.viewRatio) / 100;
				//				}

				for(int i = 0; i < imgS.length; i++) {
					//					if (imgS[i].indexOf("txtimage") == -1) {

					if (imgS[i].indexOf("txtimage") >= 0) {
						dRatio = 1;
					} else {
						if (this.beforeRatio != null) {
							dRatio = Double.parseDouble(this.viewRatio) / Integer.parseInt(this.beforeRatio);
						} else {
							dRatio = Double.parseDouble(this.viewRatio) / 100;
						}
					}

					String strFileNameBefor = this.hmma01102Logic.getUploadFilePath2(this, this.upLoadImageList, imgS[i],2);
					String strFileNameBefor2 = this.hmma01102Logic.getUploadFilePath2(this, this.upLoadImageList, imgS[i],3);

					if (strFileNameBefor != "") {
						//double dxPos = Integer.valueOf(strDivPos[i].substring(0,strDivPos[i].indexOf(",")));
						//double dyPos = Integer.valueOf(strDivPos[i].substring(strDivPos[i].indexOf(",")+1, strDivPos[i].length()));

						double dxPos = Integer.valueOf(strFileNameBefor.substring(strFileNameBefor.indexOf("image")+5,strFileNameBefor.indexOf("-"))) * dRatio;
						double dyPos = Integer.valueOf(	strFileNameBefor.substring(strFileNameBefor.indexOf("-")+1,strFileNameBefor.indexOf("."))) * dRatio;
						int ixPos  = (int)dxPos;
						int iyPos = (int)dyPos;
						String xPos = String.valueOf(ixPos);
						String yPos = String.valueOf(iyPos);

						String[] imgS2 = imgS[i].split(":");


						this.dblBeforPosX =	new Double(imgS2[1]);
						this.dblBeforPosY = new Double(imgS2[2]);
						// 画像再作成
						this.imageResizePdf(xPos, yPos, strFileNameBefor2, strFileNameBefor, dRatio);
					}
					//					}
				}

			}
		}

	}



	/**
	 *
	 * サブミットが起こると位置がずれるようなので
	 * @param  ページクラス
	 */
	public void setImgDataStrRevision(
			String arreyimageData, HashMap<String, PopUpLoadImgDto> upLoadImageList, String removeimage
			, HashMap<String, PopUpLoadImgDto> deleteImageList,Integer intMPosY,Integer intMPosX) {

		if (GrStr.isBlank(arreyimageData)) {
			return;
		}
		String[] imgS = arreyimageData.split(",");

		for(int i = 0; i < imgS.length; i++) {
			String[] imgD = imgS[i].split(":");
			String imgId = imgD[0].substring(0, imgD[0].lastIndexOf('.'));

			PopUpLoadImgDto imgDto = upLoadImageList.get(imgId);
			if (imgDto != null) {
				//表示位置横
				imgDto.setPosX(new Double(imgD[1]) - intMPosX);
				//表示位置縦
				imgDto.setPosY(new Double(imgD[2]) - intMPosY);
				//重なり順
				imgDto.setZIndex(new Integer(imgD[3]));
			}
		}

		return;
	}


	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo(PopDesignDto dto){

		//画像縦サイズ
		this.pdSizeY = dto.getPdSizeY();
		//画像横サイズ
		this.pdSizeX = dto.getPdSizeX();
		//画像表示倍率
		this.pdDispRate = dto.getPdDispRate();
		//デザイン名
		this.pdName = dto.getPdName();
		//画像ファイル
		this.pdImage = dto.getPdImage();
		//画像ファイルURL
		this.imageUrl = dto.getImageUrl();

	}

	/**
	 * 画像の追加
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doImageUpLoad()
	throws Exception {

		this.submitFlg = true;

		String imgId = null;

		this.pdfPrintFlg = false;

		this.imgUpFlg = true;

		try {

			//F5で呼ばれた場合は処理しない
			//(F5で呼ばれた場合はカウントされないので前の値と同じになる)
			if (this.viewDispCnt.equals(this.viewPreDispCnt)) {
				return null;
			}

			//データチェック
			this.hmma01102Logic.validateData(this);

			//ファイルアップロード
			if(null != this.uploadedFile){
				// アップロードするファイルの容量チェック
				if (this.uploadedFile.getSize() <= 0) {
					return null;
				}

				if (GrStr.isBlank(this.imageTmpFolder)) {
					this.imageTmpFolder = "temp" + "/" +
					GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
					this.getHansokuUserDto().getCompanyCd() + "_" +
					this.getHansokuUserDto().getHaUserId() + "_" +
					GrStr.getRandomStr();


				}
				//ファイル名
				String upfn = "fn" + GrStr.getRandomStr() + "image." + GrFile.getExtention(this.uploadedFile.getName());

				String upfnBase = "fn" + GrStr.getRandomStr() + "image." + GrFile.getExtention(this.uploadedFile.getName());

				//アップロードパス生成
				String wFilePath = this.hmma01102Logic.getUpLoadImgDeskPath(this.imageTmpFolder, upfn);

				String wFilePathBase = this.hmma01102Logic.getUpLoadImgDeskPath(this.imageTmpFolder, upfnBase);

				//アップロード
				this.hmCommonLogic.uploadFile(this.uploadedFile, wFilePath);

				GrFile.copyFile(wFilePath, wFilePathBase);

//				this.hmCommonLogic.uploadFile(this.uploadedFile, wFilePathBase);

				//伸縮率が入力されている場合はサイズ変更
				if (this.expandRate != null) {
					this.hmCommonLogic.RescalerByDrawImage(wFilePath, this.expandRate, HmConst.RESCALER_PNG);
					this.expandRate = null;
				}

				if ( this.viewRatio != null ) {
					this.hmCommonLogic.RescalerByDrawImage(wFilePath, Integer.parseInt(this.viewRatio), HmConst.RESCALER_PNG);
				}

				/*
        		//追加画像がデザイン画像のサイズを超えているかチェックする
        		if (this.hmma01102Logic.IsImageSizeOver(false,
        				this.pdSizeY, this.pdSizeX, this.pdDispRate, wFilePath)) {
        			GrFile.del(wFilePath);
        			throw new SRuntimeException("Eapp1111");
        		}
				 */

				//ファイル名に画像サイズを追加する
				upfn = this.hmma01102Logic.setSizeToFileName(wFilePath);

				upfnBase = this.hmma01102Logic.setSizeToFileName(wFilePathBase);

				//アップロード画像のデータを保存
				PopUpLoadImgDto imgDto = this.hmma01102Logic.toPopUpLoadImgDto(this.imageTmpFolder, upfn, upfnBase);
				//        		imgDto.setZIndex(upLoadImageList.size() + 1);
				imgId = imgDto.getImgId();
				upLoadImageList.put(imgId, imgDto);
			} else {
				this.imgUpFlg = false;
			}
		} finally {
			//アップロード画像の表示位置をセットする
			this.hmma01102Logic.setImgDataStr(this.arreyimageData, this.upLoadImageList, this.removeimage, this.deleteImageList);
			//ZIndex並び替え
			if (!GrStr.isBlank(imgId)) {
				this.hmma01102Logic.sortZIndex(imgId, this.upLoadImageList, false);
			}
			//現在までにアップロードされた画像のURLをカンマ区切りで表示
			this.arreyimageUrl = this.hmma01102Logic.getImgUrlStr(upLoadImageList);
			//現在までにアップロードされた画像のIDと表示位置をカンマ区切りで表示
			this.arreyimageData = this.hmma01102Logic.getImgDataStr(upLoadImageList);
			//ゴミ箱に入れた画像のクリア
			this.removeimage = "";
			this.uploadedFile = null;
		}
		//一覧画面に遷移
		return null;
	}

	/**
	 * 画像の拡大縮小
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public void imageResize(String xPos, String yPos, String baseName) throws Exception {
		this.submitFlg = true;

		String imgId = null;

		this.pdfPrintFlg = false;

		//		this.imgUpFlg = true;

		try{
			if (this.chViewRatioVal == false) {
				//F5で呼ばれた場合は処理しない
				//(F5で呼ばれた場合はカウントされないので前の値と同じになる)
				if (this.viewDispCnt.equals(this.viewPreDispCnt)) {
					return ;
				}
			}
			if (GrStr.isBlank(this.imageTmpFolder)) {
				this.imageTmpFolder = "temp" + "/" +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
			}

			//ファイル名
			String upfn = "fn" + GrStr.getRandomStr() + "image" + baseName.substring(baseName.lastIndexOf("."), baseName.length());

			//アップロードパス生成
			String wFilePath = this.hmma01102Logic.getUpLoadImgDeskPath(this.imageTmpFolder, upfn);
			String wFilePath2 = this.hmma01102Logic.getUpLoadImgDeskPath(this.imageTmpFolder, baseName);

			this.hmma01102Logic.copyTransfer(wFilePath2,wFilePath);

			//伸縮率が入力されている場合はサイズ変更
			this.hmma01102Logic.RescalerByDrawImageCustom(wFilePath,Integer.parseInt(yPos),Integer.parseInt(xPos));

			//ファイル名に画像サイズを追加する
			upfn = this.hmma01102Logic.setSizeToFileName(wFilePath);
			wFilePath = this.hmma01102Logic.getUpLoadImgDeskPath(this.imageTmpFolder, upfn);

			//アップロード画像のデータを保存
			PopUpLoadImgDto imgDto = this.hmma01102Logic.toPopUpLoadImgDto(this.imageTmpFolder, upfn, baseName);

			//2010/10/06 ikemoto 画像のシリアルキーを設定
			PopUpLoadImgDto srcDto = this.upLoadImageList.get(GrFile.getNoExtencionFileName(baseName));
			if (srcDto != null) {
				imgDto.setPptNo(srcDto.getPptNo());
			}

			imgDto.setPosX(this.dblBeforPosX);
			imgDto.setPosY(this.dblBeforPosY);
			if (this.chViewRatioVal == false) {
				imgDto.setImgBaseDeskRatioPath(wFilePath);
			}
			editImageInfo = "";
			this.dblBeforPosX = 0;
			this.dblBeforPosY = 0;


			//    		imgDto.setZIndex(upLoadImageList.size() + 1);
			imgId = imgDto.getImgId();
			upLoadImageList.put(imgId, imgDto);
		} finally {
			//ZIndex並び替え
			if (!GrStr.isBlank(imgId)) {
				this.hmma01102Logic.sortZIndex(imgId, this.upLoadImageList, false);
			}

			if (this.chViewRatioVal == false) {
				//アップロード画像の表示位置をセットする
				this.hmma01102Logic.setImgDataStr(this.arreyimageData, this.upLoadImageList, this.removeimage, this.deleteImageList);
				//現在までにアップロードされた画像のURLをカンマ区切りで表示
				this.arreyimageUrl = this.hmma01102Logic.getImgUrlStr(upLoadImageList);
				//現在までにアップロードされた画像のIDと表示位置をカンマ区切りで表示
				this.arreyimageData = this.hmma01102Logic.getImgDataStr(upLoadImageList);
				//ゴミ箱に入れた画像のクリア
				this.removeimage = "";
				this.uploadedFile = null;
				this.imgUpFlg = false;
			}
		}

	}


	/**
	 * 画像の拡大縮小
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public void imageResizePdf(String xPos, String yPos, String baseName, String beforName, double dRatio) throws Exception {
		this.submitFlg = true;

		String imgId = null;

		this.pdfPrintFlg = false;

		//		this.imgUpFlg = true;

		try{
			if (this.chViewRatioVal == false) {
				//F5で呼ばれた場合は処理しない
				//(F5で呼ばれた場合はカウントされないので前の値と同じになる)
				if (this.viewDispCnt.equals(this.viewPreDispCnt)) {
					return ;
				}
			}
			if (GrStr.isBlank(this.imageTmpFolder)) {
				this.imageTmpFolder = "temp" + "/" +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
			}

			//ファイル名
			String upfn = "";
			if (baseName.indexOf("txtimage") < 0) {
				//画像
				upfn = "fn" + GrStr.getRandomStr() + "image" + baseName.substring(baseName.lastIndexOf("."), baseName.length());
			} else {
				//テキスト画像
				upfn = "fn" + GrStr.getRandomStr() + "txtimage" + baseName.substring(baseName.lastIndexOf("."), baseName.length());
			}

			//アップロードパス生成
			String wFilePath = this.hmma01102Logic.getUpLoadImgDeskPath(this.imageTmpFolder, upfn);
			String wFilePath2 = this.hmma01102Logic.getUpLoadImgDeskPath(this.imageTmpFolder, baseName);

			this.hmma01102Logic.copyTransfer(wFilePath2,wFilePath);

			//伸縮率が入力されている場合はサイズ変更
			this.hmma01102Logic.RescalerByDrawImageCustom(wFilePath,Integer.parseInt(yPos),Integer.parseInt(xPos));

			//ファイル名に画像サイズを追加する
			upfn = this.hmma01102Logic.setSizeToFileName(wFilePath);
			wFilePath = this.hmma01102Logic.getUpLoadImgDeskPath(this.imageTmpFolder, upfn);

			//アップロード画像のデータを保存
			PopUpLoadImgDto imgDto = this.hmma01102Logic.toPopUpLoadImgDtoPdf(this.imageTmpFolder, upfn, baseName , beforName, dRatio, this.upLoadImageList);

			imgDto.setPosX(this.dblBeforPosX);
			imgDto.setPosY(this.dblBeforPosY);
			if (this.chViewRatioVal == false) {
				imgDto.setImgBaseDeskRatioPath(wFilePath);
			}
			editImageInfo = "";
			this.dblBeforPosX = 0;
			this.dblBeforPosY = 0;


			//    		imgDto.setZIndex(upLoadImageList.size() + 1);
			imgId = imgDto.getImgId();
			upLoadImageList2.put(imgId, imgDto);
		} finally {
			//ZIndex並び替え
			if (!GrStr.isBlank(imgId)) {
				this.hmma01102Logic.sortZIndexPdf(imgId, this.upLoadImageList2, false);
			}

			if (this.chViewRatioVal == false) {
				//アップロード画像の表示位置をセットする
				this.hmma01102Logic.setImgDataStr(this.arreyimageData, this.upLoadImageList2, this.removeimage, this.deleteImageList);
				//現在までにアップロードされた画像のURLをカンマ区切りで表示
				//				this.arreyimageUrl = this.hmma01102Logic.getImgUrlStr(upLoadImageList2);
				//				//現在までにアップロードされた画像のIDと表示位置をカンマ区切りで表示
				//				this.arreyimageData = this.hmma01102Logic.getImgDataStr(upLoadImageList2);
				//ゴミ箱に入れた画像のクリア
				this.removeimage = "";
				this.uploadedFile = null;
				this.imgUpFlg = false;
			}
		}

	}


	/**
	 * 特殊文字の変換
	 * @return
	 */
	private void replaceText() {

		List<FormListDto> list = this.hmCommonLogic.getFormList(null, HmConst.HCD_POP_SPECIAL_STRING);
		for(FormListDto fDto : (List<FormListDto>) list){
			this.popUserComment = this.popUserComment.replaceAll(fDto.getValue(), fDto.getLabel());
		}

	}

	/**
	 * テキストの追加（横書き）
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doCreateTxtImgH()
	throws Exception {

		this.submitFlg = true;

		String imgId = null;

		this.pdfPrintFlg = false;

		try {

			//F5で呼ばれた場合は処理しない
			//(F5で呼ばれた場合はカウントされないので前の値と同じになる)
			if (this.viewDispCnt.equals(this.viewPreDispCnt)) {
				return null;
			}

			if (!GrStr.isBlank(this.popUserComment)) {
				//    			特殊文字の変換
				replaceText();
				if (GrStr.isBlank(this.imageTmpFolder)) {
					this.imageTmpFolder = "temp" + "/" +
					GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
					this.getHansokuUserDto().getCompanyCd() + "_" +
					this.getHansokuUserDto().getHaUserId() + "_" +
					GrStr.getRandomStr();
				}
				//ファイル名
				String upfn = "fn" + GrStr.getRandomStr() + "txtimage.gif";
				//アップロードパス生成
				String wFilePath = this.hmma01102Logic.getUpLoadImgDeskPath(this.imageTmpFolder, upfn);

				//アップロード画像のデータを保存
				this.hmma01102Logic.createTxtImg(this, false, wFilePath);




				/*
        		//追加画像がデザイン画像のサイズを超えているかチェックする
        		if (this.hmma01102Logic.IsImageSizeOver(true,
        				this.pdSizeY, this.pdSizeX, this.pdDispRate, wFilePath)) {
        			GrFile.del(wFilePath);
           			throw new SRuntimeException("Eapp1112");
        		}
				 */

				//ファイル名に画像サイズを追加する
				upfn = this.hmma01102Logic.setSizeToFileName(wFilePath);

				//アップロード画像のデータを保存
				PopUpLoadImgDto imgDto = this.hmma01102Logic.toPopUpLoadImgDto(this.imageTmpFolder, upfn, upfn);
				//テキストの保存
				imgDto.setUserComment(this.popUserComment);
				imgDto.setTateFlg(false);
				imgDto.setPutFont(this.putFont);
				//        		imgDto.setZIndex(upLoadImageList.size() + 1);
				// 20100411 Hamada Add Start
				if (this.remakeFlg == true) {
					imgDto.setPosX(this.dblBeforPosX);
					imgDto.setPosY(this.dblBeforPosY);
					editImageInfo = "";
					this.dblBeforPosX = 0;
					this.dblBeforPosY = 0;
				}
				this.popUserComment = "";
				this.editFlg = false;
				this.remakeFlg = false;
				// 20100411 Hamada Add End
				imgId = imgDto.getImgId();
				upLoadImageList.put(imgId, imgDto);

			}
		} finally {
			//アップロード画像の表示位置をセットする
			this.hmma01102Logic.setImgDataStr(this.arreyimageData, this.upLoadImageList, this.removeimage, this.deleteImageList);
			//ZIndex並び替え
			if (!GrStr.isBlank(imgId)) {
				this.hmma01102Logic.sortZIndex(imgId, this.upLoadImageList, true);
			}
			//現在までにアップロードされた画像のURLをカンマ区切りで表示
			this.arreyimageUrl = this.hmma01102Logic.getImgUrlStr(upLoadImageList);
			//現在までにアップロードされた画像のIDと表示位置をカンマ区切りで表示
			this.arreyimageData = this.hmma01102Logic.getImgDataStr(upLoadImageList);
			//ゴミ箱に入れた画像のクリア
			this.removeimage = "";
		}

		return null;
	}

	/**
	 * テキストの追加（縦書き）
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doCreateTxtImgV()
	throws Exception {

		this.submitFlg = true;

		String imgId = null;

		this.pdfPrintFlg = false;

		try {

			//F5で呼ばれた場合は処理しない
			//(F5で呼ばれた場合はカウントされないので前の値と同じになる)
			if (this.viewDispCnt.equals(this.viewPreDispCnt)) {
				return null;
			}

			if (!GrStr.isBlank(this.popUserComment)) {

				//特殊文字の変換
				replaceText();
				if (GrStr.isBlank(this.imageTmpFolder)) {
					this.imageTmpFolder = "temp" + "/" +
					GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
					this.getHansokuUserDto().getCompanyCd() + "_" +
					this.getHansokuUserDto().getHaUserId() + "_" +
					GrStr.getRandomStr();
				}
				//ファイル名
				String upfn = "fn" + GrStr.getRandomStr() + "txtimage.gif";
				//アップロードパス生成
				String wFilePath = this.hmma01102Logic.getUpLoadImgDeskPath(this.imageTmpFolder, upfn);

				//アップロード画像のデータを保存
				this.hmma01102Logic.createTxtImg(this, true, wFilePath);

				/*
        		//追加画像がデザイン画像のサイズを超えているかチェックする
        		if (this.hmma01102Logic.IsImageSizeOver(true,
        				this.pdSizeY, this.pdSizeX, this.pdDispRate, wFilePath)) {
        			GrFile.del(wFilePath);
           			throw new SRuntimeException("Eapp1112");
        		}
				 */

				//ファイル名に画像サイズを追加する
				upfn = this.hmma01102Logic.setSizeToFileName(wFilePath);

				//アップロード画像のデータを保存
				PopUpLoadImgDto imgDto = this.hmma01102Logic.toPopUpLoadImgDto(this.imageTmpFolder, upfn, upfn);
				//テキストの保存
				imgDto.setUserComment(this.popUserComment);
				imgDto.setTateFlg(true);
				imgDto.setPutFont(this.putFont);
				//        		imgDto.setZIndex(upLoadImageList.size() + 1);
				// 20100411 Hamada Add Start
				if (this.remakeFlg == true) {
					imgDto.setPosX(this.dblBeforPosX);
					imgDto.setPosY(this.dblBeforPosY);
					editImageInfo = "";
					this.dblBeforPosX = 0;
					this.dblBeforPosY = 0;
				}
				this.popUserComment = "";
				this.editFlg = false;
				this.remakeFlg = false;
				// 20100411 Hamada Add End
				imgId = imgDto.getImgId();
				upLoadImageList.put(imgId, imgDto);
			}
		} finally {
			//アップロード画像の表示位置をセットする
			this.hmma01102Logic.setImgDataStr(this.arreyimageData, this.upLoadImageList, this.removeimage, this.deleteImageList);
			//ZIndex並び替え
			if (!GrStr.isBlank(imgId)) {
				this.hmma01102Logic.sortZIndex(imgId, this.upLoadImageList, true);
			}
			//現在までにアップロードされた画像のURLをカンマ区切りで表示
			this.arreyimageUrl = this.hmma01102Logic.getImgUrlStr(upLoadImageList);
			//現在までにアップロードされた画像のIDと表示位置をカンマ区切りで表示
			this.arreyimageData = this.hmma01102Logic.getImgDataStr(upLoadImageList);
			//ゴミ箱に入れた画像のクリア
			this.removeimage = "";
		}

		return null;
	}

	/**
	 * PDFの出力へ遷移
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doPdfPrint()
	throws Exception {

		this.submitFlg = true;

		this.pdfPrintFlg = false;


		String strBk;
		//view倍率変更
		//		if (this.viewRatio != "100") {
		strBk = this.viewRatio;
		this.viewRatio = "100";
		resizeConfig();
		this.viewRatio = strBk;
		//		}

		//F5で呼ばれた場合は処理しない
		//(F5で呼ばれた場合はカウントされないので前の値と同じになる)
		if (this.viewDispCnt.equals(this.viewPreDispCnt)) {
			return null;
		}

		//tempフォルダの作成
		if (GrStr.isBlank(this.imageTmpFolder)) {
			this.imageTmpFolder = "temp" + "/" +
			GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
			this.getHansokuUserDto().getCompanyCd() + "_" +
			this.getHansokuUserDto().getHaUserId() + "_" +
			GrStr.getRandomStr();
		}
		//アップロード画像の表示位置をセットする
		this.hmma01102Logic.setImgDataStr(this.arreyimageData, this.upLoadImageList, this.removeimage, this.deleteImageList);
		//現在までにアップロードされた画像のURLをカンマ区切りで表示
		this.arreyimageUrl = this.hmma01102Logic.getImgUrlStr(upLoadImageList);
		//現在までにアップロードされた画像のIDと表示位置をカンマ区切りで表示
		this.arreyimageData = this.hmma01102Logic.getImgDataStr(upLoadImageList);
		//ゴミ箱に入れた画像のクリア
		this.removeimage = "";

		this.popPdfLogic = new POPPDFLogic();
		this.popPdfLogic.setSc(this.sc);
		this.popPdfLogic.setResponse(this.response);
		this.popPdfLogic.setRequest(request);
		//POPデザインDTO
		this.popPdfLogic.setPopDesignDto(hmma01102Logic.selectPopDesign(this.pcNo, this.pdNo));
		//画像アップロードtempフォルダー
		this.popPdfLogic.setImageTmpFolder(this.imageTmpFolder);

		//アップロード画像
		this.popPdfLogic.setUpLoadImageList(this.upLoadImageList2);
		//hm_dataパス
		this.popPdfLogic.setHmDataPath(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));



		//PDFの出力
		this.popPdfLogic.exec();

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);


		this.upLoadImageList2.clear();

		return null;
	}

	/**
	 * 保存
	 * @return
	 * @throws IOException
	 * @throws Exception
	 */
	public Class doSave() throws Exception {

		this.submitFlg = true;

		this.pdfPrintFlg = false;

		//F5で呼ばれた場合は処理しない
		//(F5で呼ばれた場合はカウントされないので前の値と同じになる)
		if (this.viewDispCnt.equals(this.viewPreDispCnt)) {
			return null;
		}

		String strBk;
		strBk = this.viewRatio;
		this.viewRatio = "100";
		resizeConfig();
		this.viewRatio = strBk;


		//サーバの容量チェック
		String folderMaxSize = this.hmma01102Logic.hmCommonLogic.getStrParam(null, null, "hmma01102.folder.maxsize");
		if (this.hmma01102Logic.checkFolderSize(this, Integer.parseInt(folderMaxSize), this.saveAsFlag)) {
			olist = new ArrayList<Object>();
			olist.add(folderMaxSize);
			throw new SRuntimeException( "Eapp1114", olist.toArray() );
		}

		//アップロード画像の表示位置をセットする
		this.hmma01102Logic.setImgDataStr(this.arreyimageData, this.upLoadImageList, this.removeimage, this.deleteImageList);
		//現在までにアップロードされた画像のURLをカンマ区切りで表示
		this.arreyimageUrl = this.hmma01102Logic.getImgUrlStr(upLoadImageList);
		//現在までにアップロードされた画像のIDと表示位置をカンマ区切りで表示
		this.arreyimageData = this.hmma01102Logic.getImgDataStr(upLoadImageList);
		//ゴミ箱に入れた画像のクリア
		this.removeimage = "";

		this.popThumbnailLogic.setSc(this.sc);
		//POPデザインDTO
		this.popThumbnailLogic.setPopDesignDto(hmma01102Logic.selectPopDesign(this.pcNo, this.pdNo));
		//画像アップロードtempフォルダー
		this.popThumbnailLogic.setImageTmpFolder(this.imageTmpFolder);
		//アップロード画像
		this.popThumbnailLogic.setUpLoadImageList(this.upLoadImageList2);
		//hm_dataパス
		this.popThumbnailLogic.setHmDataPath(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
		//サムネイル出力
		this.popThumbnailLogic.exec();

		if (this.saveAsFlag) {
			//データ番号・パーツ番号のクリア
			hmma01102Logic.clearPopNo(this);
		}

		//POPデータの登録
		hmma01102Logic.savePopData(this);

		//POPデータファイルのコピー
		hmma01102Logic.copyPopPartsFile(this);


		this.upLoadImageList2.clear();

		olist = new ArrayList<Object>();
		olist.add(this.pdtName);
		if (this.saveAsFlag) {
			FacesMessageUtil.addInfoMessage("Iapp1112", olist.toArray());
		} else {
			FacesMessageUtil.addInfoMessage("Iapp1111", olist.toArray());
		}
		//別名で保存フラグ
		this.saveAsFlag=false;
		//新規テキストフラグ
		this.addNewFlg = false;

		return null;
	}

	//	/**
	//	 * 別に保存
	//	 * @return
	//	 * @throws IOException
	//	 * @throws Exception
	//	 */
	//	public Class doSaveAs() throws Exception {
	//
	//		this.pdfPrintFlg = false;
	//
	//		//F5で呼ばれた場合は処理しない
	//		//(F5で呼ばれた場合はカウントされないので前の値と同じになる)
	//		if (this.viewDispCnt.equals(this.viewPreDispCnt)) {
	//			return null;
	//		}
	//
	//		//サーバの容量チェック
	//		String folderMaxSize = this.hmma01102Logic.hmCommonLogic.getStrParam(null, null, "hmma01102.folder.maxsize");
	//		if (this.hmma01102Logic.checkFolderSize(this, Integer.parseInt(folderMaxSize), true)) {
	//			olist = new ArrayList<Object>();
	//			olist.add(folderMaxSize);
	//			throw new SRuntimeException( "Eapp1114" );
	//		}
	//
	//		//アップロード画像の表示位置をセットする
	//		this.hmma01102Logic.setImgDataStr(this.arreyimageData, this.upLoadImageList, this.removeimage, this.deleteImageList);
	//		//現在までにアップロードされた画像のURLをカンマ区切りで表示
	//		this.arreyimageUrl = this.hmma01102Logic.getImgUrlStr(upLoadImageList);
	//		//現在までにアップロードされた画像のIDと表示位置をカンマ区切りで表示
	//		this.arreyimageData = this.hmma01102Logic.getImgDataStr(upLoadImageList);
	//
	//		//データ番号・パーツ番号のクリア
	//		hmma01102Logic.clearPopNo(this);
	//
	//		//POPデータの登録
	//		hmma01102Logic.savePopData(this);
	//
	//		//POPデータファイルのコピー
	//		hmma01102Logic.copyPopPartsFile(this);
	//
	//		List<Object> olist = new ArrayList<Object>();
	//		olist.add(this.pdtNo.toString());
	//		FacesMessageUtil.addInfoMessage("Iapp1112", olist.toArray());
	//
	//		return null;
	//	}

	/**
	 * 削除
	 * @return
	 * @throws IOException
	 * @throws Exception
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="olist,popDeleteFlag")
	public Class doDelete() throws Exception {

		this.submitFlg = true;

		this.pdfPrintFlg = false;

		//F5で呼ばれた場合は処理しない
		//(F5で呼ばれた場合はカウントされないので前の値と同じになる)
		if (this.viewDispCnt.equals(this.viewPreDispCnt)) {
			return null;
		}

		//POPデータの削除
		hmma01102Logic.deletePopData(this);

		//POPデータフォルダの削除
		hmma01102Logic.deletePopPartsFolder(this);

		this.olist = new ArrayList<Object>();
		this.olist.add(this.pdtName);
		this.popDeleteFlag=true;

		return Hmma01100Page.class;
	}

	/**
	 * デザイン画像のダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getImageUrlSrc() {

		return this.imageUrl;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 画像の拡大
	 * @return
	 */
	private void imgZoom() throws IOException, InterruptedException {

		if (GrStr.isBlank(this.imageTmpFolder)) {
			this.imageTmpFolder = "temp" + "/" +
			GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
			this.getHansokuUserDto().getCompanyCd() + "_" +
			this.getHansokuUserDto().getHaUserId() + "_" +
			GrStr.getRandomStr();
		}

		PopUpLoadImgDto iDto = (PopUpLoadImgDto)upLoadImageList.get(this.currImg);
		if (!GrStr.isBlank(this.currImgRatio)) {
			float ratio = new Float(this.currImgRatio);
			ratio *= 100;
			this.hmCommonLogic.RescalerByDrawImage(iDto.getImgDeskPath(), Math.round(ratio), HmConst.RESCALER_PNG);
			//アップロード画像のデータを保存（画像の生成途中でこのメソッドが終わらないように
			//画像ファイルを読み込んで画像ファイルの生成を待つ）
			File orgImageFile = new File( iDto.getImgDeskPath() );
			BufferedImage orgImage = ImageIO.read(orgImageFile);

			//imgの縦幅
			iDto.setHeight(orgImage.getHeight());
			//imgの横幅
			iDto.setWidth(orgImage.getWidth());
			upLoadImageList.put(iDto.getImgId(), iDto);
		}
	}

	// 20100411 Hamada Add Start
	/**
	 * 画像IDから画像のテキストを取得
	 * @return
	 * @throws Exception
	 */
	public Class doEditImage() throws Exception {
		// 一度pdfを出力した後に処理が走るとpdfが出力されてしまうのでfalseをセット
		this.pdfPrintFlg = false;
		this.imgUpFlg = false;
		//アップロード画像の表示位置をセットする
		this.hmma01102Logic.setImgDataStr(this.arreyimageData, this.upLoadImageList, this.removeimage, this.deleteImageList);
		//現在までにアップロードされた画像のURLをカンマ区切りで表示
		this.arreyimageUrl = this.hmma01102Logic.getImgUrlStr(upLoadImageList);
		//現在までにアップロードされた画像のIDと表示位置をカンマ区切りで表示
		this.arreyimageData = this.hmma01102Logic.getImgDataStr(upLoadImageList);
		//ゴミ箱に入れた画像のクリア
		this.removeimage = "";
		// 画像IDから入力したテキスト情報取得
		this.popUserComment = this.hmma01102Logic.getTextToImage(this, this.upLoadImageList,this.editImageInfo);
		//	現在までにアップロードされた画像のIDと表示位置をカンマ区切りで表示
		this.arreyimageData = this.hmma01102Logic.getImgDataStr(upLoadImageList);
		return null;
	}

	/**
	 * 画像作成（横書き）
	 * @return
	 * @throws Exception
	 */
	public Class doEditTxtImgH() throws Exception {
		// 一度pdfを出力した後に処理が走るとpdfが出力されてしまうのでfalseをセット
		this.pdfPrintFlg = false;
		this.imgUpFlg = false;
		if (this.editFlg == true) {
			//画像を更新した場合に元画像が残るので削除に追加
			PopUpLoadImgDto imgDto  = this.hmma01102Logic.getImageDto(this.upLoadImageList, this.editImageInfo);
			this.deleteImageList.put(imgDto.getImgId(), imgDto);
			this.remakeFlg = true;
			doCreateTxtImgH();
		}

		return null;
	}

	/**
	 * 画像作成（縦書き）
	 * @return
	 * @throws Exception
	 */
	public Class doEditTxtImgV() throws Exception {
		// 一度pdfを出力した後に処理が走るとpdfが出力されてしまうのでfalseをセット
		this.pdfPrintFlg = false;
		this.imgUpFlg = false;
		if (this.editFlg == true) {
			//画像を更新した場合に元画像が残るので削除に追加
			PopUpLoadImgDto imgDto  = this.hmma01102Logic.getImageDto(this.upLoadImageList, this.editImageInfo);
			this.deleteImageList.put(imgDto.getImgId(), imgDto);
			this.remakeFlg = true;
			doCreateTxtImgV();
		}
		return null;
	}

	/**
	 * 画像編集ボタン（横書き）のダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoEditTxtImgHDisabled() throws IOException{
		boolean blnDisabled = true;
		if (this.editFlg == true) {
			blnDisabled = false;
		}
		return blnDisabled;
	}

	/**
	 * 画像編集ボタン（縦書き）のダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoEditTxtImgVDisabled() throws IOException{
		boolean blnDisabled = true;
		if (this.editFlg == true) {
			blnDisabled = false;
		}
		return blnDisabled;
	}
	// 20100411 Hamada Add End

	public Class doRemakeImage() throws Exception {
		String ret = "";

		if (!GrStr.isBlank(this.editImageInfo)) {

			String xPos = this.divPos.substring(0,this.divPos.indexOf(","));
			String yPos = this.divPos.substring(this.divPos.indexOf(",")+1, this.divPos.length());

			String strFileNameBefor = this.hmma01102Logic.getUploadFilePath(this, this.upLoadImageList, this.editImageInfo,1);

			this.dblBeforPosX =	new Double(this.editImageInfo.substring(this.editImageInfo.indexOf(",")+1,this.editImageInfo.lastIndexOf(",")));
			this.dblBeforPosY = new Double(this.editImageInfo.substring(this.editImageInfo.lastIndexOf(",")+1,this.editImageInfo.length()));

			//アップロード画像の表示位置をセットする
			this.hmma01102Logic.setImgDataStr(this.arreyimageData, this.upLoadImageList, this.removeimage, this.deleteImageList);
			//現在までにアップロードされた画像のURLをカンマ区切りで表示
			this.arreyimageUrl = this.hmma01102Logic.getImgUrlStr(upLoadImageList);
			//現在までにアップロードされた画像のIDと表示位置をカンマ区切りで表示
			this.arreyimageData = this.hmma01102Logic.getImgDataStr(upLoadImageList);
			//ゴミ箱に入れた画像のクリア
			this.removeimage = "";
			// 画像再作成
			this.imageResize(xPos, yPos, strFileNameBefor);
			//	現在までにアップロードされた画像のIDと表示位置をカンマ区切りで表示
			this.arreyimageData = this.hmma01102Logic.getImgDataStr(upLoadImageList);
			this.divPos = "";
		}
		return null;
	}
}
