package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.container.annotation.tiger.Binding;
import org.seasar.framework.container.annotation.tiger.BindingType;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CourseTicketsDetailsDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsSpecificEquipmentDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.ProcessDetailsDto;
import jp.co.groony.hm.dto.ProcessRoundDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * チケット詳細設定
 * @author ikemoto
 */
public class Hmma02470Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 追加行数
	 */
	@PageScope
	@Length(maximum=2, target="doAddRow")
	@Required(target="doAddRow")
	public Integer addRows;

	/**
	 * 削除チェック
	 */
	@PageScope
	public boolean delflg;

	/**
	 * 回目
	 */
	@PageScope
	public Integer roundNo;

	/**
	 * 施術名称
	 */
	@PageScope
	@Length(maximum=200, target= "doSetValue, doProcessRow")
	@Required(target="doSetValue, doProcessRow")
	public String ctdName;

	/**
	 * 施術略称
	 */
	@SubapplicationScope
	@Length(maximum=2, target="doSetValue")
	public String abbreviateCtdName;

	/**
	 * 施術時間
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 1440, target="doSetValue")
	@Required(target="doSetValue")
	public Integer inputWorkingMins;

	/**
	 * 利用金額
	 */
	@NumberLength(integralMax=6, target="doSetValue, doProcessRow")
	@Required(target="doSetValue, doProcessRow")
	public Integer availablePrice;

	/**
	 * 最低施術間隔（日数）
	 */
	@PageScope
	@NumberLength(integralMax=6, target="doSetValue")
	public Integer medicalIntervalDays;
	/* Start Hmma02470Page */
	/**
	 * 一括入力 施術名称
	 */
	@SubapplicationScope
	@Required(target="doHmma02406c")
	@Length(maximum=200, target="doCopyAll")
	public String ctdNameCopy;

	/**
	 * 一括入力 施術略称
	 */
	@SubapplicationScope
	@Length(maximum=2, target="doCopyAll")
	public String abbreviateCtdNameCopy;

	/**
	 * 一括入力 施術時間
	 */
	@SubapplicationScope
	@LongRange(minimum = 0, maximum = 1440, target="doCopyAll")
	public Integer inputWorkingMinsCopy;

	/**
	 * 一括入力 利用金額
	 */
	@SubapplicationScope
	@Required(target="doHmma02406c")
	@NumberLength(integralMax=6, target="doCopyAll")
	public Integer availablePriceCopy;

	/**
	 * 一括入力 最低施術間隔（日数）
	 */
	@SubapplicationScope
	@NumberLength(integralMax=6, target="doCopyAll")
	public Integer medicalIntervalDaysCopy;
	/* End Hmma02470Page */
	/**
	 * 一括入力　サムネイル画像
	 */
	@PageScope
	@Binding(bindingType=BindingType.MAY)
    public UploadedFile uploadThumbnailFileCopy;

	/**
	 * 一括入力　サムネイル画像URL
	 */
	@PageScope
	public String thumbnailImageUrlCopy;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 工程名称
	 */
	@PageScope
	public String processName;
	/**
	 * 分配率
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer moneyDivision;
	/**
	 * スコア
	 */
	@PageScope
	public Integer workPoint;
	/**
	 * 金額分配率区分（1:円、2:%）
	 */
	@PageScope
	public Integer moneyDivisionKbn;
	/**
	 * 削除フラグ
	 */
	@PageScope
	public Boolean deleteFlg;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 工程回目リスト
	 */
	@PageScope
	public List<ProcessRoundDto> processRoundItems;

	/**
	 * コースチケット詳細リスト（バックアップ）
	 *
	 *	PageScopeだと次ページに遷移したときにバックアップが消えて作りかけのコースチケット詳細リストを
	 *	バックアップするのでSubapplicationScopeに変更。SubapplicationScopeだと残るので残っていたらバックアップしない。
	 */
	@SubapplicationScope
	public List<CourseTicketsDetailsDto> courseTicketsDetailsDtoItemsBackup;

	/**
	 * 選択特定機材（バックアップ）
	 */
	@SubapplicationScope
	public List<GoodsSpecificEquipmentDto> goodsSpecificEquipmentItemsBackup;

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02470Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02470Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02470;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02470;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02470;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02470;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02470;

/*----------------------------------------------*/
/* メンバ変数	/							*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02470Logic hmma02470Logic;

	/**
	 * サムネイルURL(一括入力)
	 */
	public List<String> thumbnailImageUrlCopyList;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.blnInitFlg = true;

		//コースチケット詳細リスト
		if (courseTicketsDetailsDtoItems == null || courseTicketsDetailsDtoItems.size() == 0) {
			//バックアップ(空)
			this.courseTicketsDetailsDtoItemsBackup = new ArrayList<CourseTicketsDetailsDto>();
			//初期値として1行表示する
			courseTicketsDetailsDtoItems = new ArrayList<CourseTicketsDetailsDto>();
			for (int i = 0; i < 1; i++) {
				courseTicketsDetailsDtoItems.add(new CourseTicketsDetailsDto());
				courseTicketsDetailsDtoItems.get(i).setRoundNo(i+1);
			}
		} else {
			if(isCustomizeRinx()){
				for(CourseTicketsDetailsDto CourseTicketsDetailsDto : courseTicketsDetailsDtoItems){
					if(CourseTicketsDetailsDto.getThumbnailImageUrl() == null){
						//画像ファイルを本フォルダからテンポラリフォルダにコピーする
						String imageUrl = hmma02470Logic.copyImageTotemp(this,CourseTicketsDetailsDto.getRoundNo(),CourseTicketsDetailsDto.getGoodsId(),CourseTicketsDetailsDto.getRoundBanner());
						//画像URLをコースチケット詳細リストにつめる。
						CourseTicketsDetailsDto.setThumbnailImageUrl(imageUrl);
					}
				}
			}

			//バックアップ
			if(this.courseTicketsDetailsDtoItemsBackup == null) {
				this.courseTicketsDetailsDtoItemsBackup = new ArrayList<CourseTicketsDetailsDto>();
				for (CourseTicketsDetailsDto courseTicketsDetailsDto : this.courseTicketsDetailsDtoItems) {
					this.courseTicketsDetailsDtoItemsBackup.add(courseTicketsDetailsDto.clone());
				}
			}
		}
		if(null == this.courseTicketsDetailsDtoDispItems){
			this.serch(false);
		}

		//商品と紐付く特定機材
		if (this.goodsSpecificEquipmentItems == null && this.goodsDto4Upd != null) {

			this.goodsSpecificEquipmentItems = hmma02470Logic.getGoodsSpecificEquipmentDtoList(this.hansokuUserDto.getCompanyCd(), this.goodsDto4Upd.getGdsGoodsId());
		}

   		//バックアップ
		if (this.goodsSpecificEquipmentItems != null) {
			this.goodsSpecificEquipmentItemsBackup = new ArrayList<GoodsSpecificEquipmentDto>();
    		for (GoodsSpecificEquipmentDto goodsSpecificEquipmentDto : this.goodsSpecificEquipmentItems) {
    			this.goodsSpecificEquipmentItemsBackup.add(goodsSpecificEquipmentDto.clone());
    		}
		}

		if (this.addRows == null) {
			this.addRows = 1;
		}

		if ((this.processRoundEditKbn == 0 || this.processRoundEditKbn == 1) && null != this.courseTicketsDetailsDto
				&& null != this.courseTicketsDetailsDto.getProcessRoundItems()) {
			this.processRoundItems = this.courseTicketsDetailsDto.getProcessRoundItems();
		} else {
			this.processRoundItems = new ArrayList<ProcessRoundDto>();
		}

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class<?> prerender() throws IOException {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit02470Items){
			this.pageLimit02470Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
			this.pageLimit02470Items.remove(this.pageLimit02470Items.size()-1);	//100行表示を削る
		}

		return null;
	}

	/**
	 * 設定ボタン処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 )
	public Class<?> doSetValue() {

		saveCourseTicketsDetailsDtoDispItems();
		String err = "", priceErr = "", priceErrArgs = "";
		for (CourseTicketsDetailsDto ctdDto: this.courseTicketsDetailsDtoItems) {
			if (GrStr.isBlank(ctdDto.getCtdName()) || ctdDto.getInputWorkingMins() == null || ctdDto.getAvailablePrice() == null) {
				if (!"".equals(err)) {
					err += "、";
				}
				err += ctdDto.getRoundNo().toString();
			}

			if (null != ctdDto.getProcessRoundItems() && ctdDto.getProcessRoundItems().size() > 0) {
				// 1つでも設定されているかチェック
				boolean settingFlg = false;
				int price = 0;
				int div = 0;
				Integer moneyDivisionKbn = null;
				for (ProcessRoundDto prDto : ctdDto.getProcessRoundItems()) {
					if (prDto.isDeleteFlg()) {
						continue;
					}
					if (prDto.getMoneyDivision() != null) {
						settingFlg = true;
						moneyDivisionKbn = prDto.getMoneyDivisionKbn();
						if (HmConst.MONEY_DIVISION_PRICE.equals(prDto.getMoneyDivisionKbn())) {
							price += prDto.getMoneyDivision();
						} else {
							div += prDto.getMoneyDivision();
						}
					}
				}
				if (settingFlg) {
					if (HmConst.MONEY_DIVISION_PRICE.equals(moneyDivisionKbn)) {
						if (price != ctdDto.getAvailablePrice()) {
							// エラーメッセージ
							priceErr = "Wapp1321";
							if (!"".equals(priceErrArgs)) {
								priceErrArgs += "、";
							}
							priceErrArgs += ctdDto.getRoundNo().toString();
						}
					} else {
						if (div != 100) {
							// エラーメッセージ
							priceErr = "Wapp1322";
							if (!"".equals(priceErrArgs)) {
								priceErrArgs += "、";
							}
							priceErrArgs += ctdDto.getRoundNo().toString();
						}
					}

					// 会計時入力で金額分配率区分が円ならばエラー
					if (this.gddPriceInputFlg && HmConst.MONEY_DIVISION_PRICE
							.equals(ctdDto.getProcessRoundItems().get(0).getMoneyDivisionKbn())) {

						// エラーメッセージ
						priceErr = "Wapp1323";
						if (!"".equals(priceErrArgs)) {
							priceErrArgs += "、";
						}
						priceErrArgs += ctdDto.getRoundNo().toString();
					}
				}
			}
		}
		if (!"".equals(err)) {
			Object[] args = { err };
			throw new SRuntimeException("Eapp1312", args);
		}
		if (!"".equals(priceErrArgs)) {
			Object[] args = { priceErrArgs };
			throw new SRuntimeException(priceErr, args);
		}

		//遷移元画面に遷移
		Class<?> page = null;
		if (this.editKbn == 0) {
			page = Hmma02401Page.class;
		} else if (this.editKbn == 1) {
			page = Hmma02403Page.class;
		}

		return page;
	}

	/**
	 * 自前バリデーション
	 * 
	 * @return true : バリデーションエラーあり
	 */
	protected boolean myValidate(CourseTicketsDetailsDto ctdDto) {
		boolean retflg = false;
		// 商品工程
		if (HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsSalesKbn)
				&& HmConst.GDS_TICKET_KBN_NOT_TICKET.equals(gdsTicketKbn)) {
			if (HmConst.REGISTER_ALL.equals(this.gdsCourseTicketPriceFlg)) {
				if (ctdDto.getProcessRoundItems() != null && ctdDto.getProcessRoundItems().size() > 0) {
					// 1つでも設定されているかチェック
					boolean settingFlg = false;
					int price = 0;
					int div = 0;
					Integer moneyDivisionKbn = null;
					for (ProcessRoundDto prDto : ctdDto.getProcessRoundItems()) {
						if (prDto.isDeleteFlg()) {
							continue;
						}
						if (prDto.getMoneyDivision() != null) {
							settingFlg = true;
							moneyDivisionKbn = prDto.getMoneyDivisionKbn();
							if (HmConst.MONEY_DIVISION_PRICE.equals(prDto.getMoneyDivisionKbn())) {
								price += prDto.getMoneyDivision();
							} else {
								div += prDto.getMoneyDivision();
							}
						}
					}
					if (settingFlg) {
						if (HmConst.MONEY_DIVISION_PRICE.equals(moneyDivisionKbn)) {
							if (price != this.gddGoodsPrice) {
								// エラーメッセージ
								this.facesMessageHelper.addErrorMessage("Eapp1269");
								retflg = true;
							}
						} else {
							if (div != 100) {
								// エラーメッセージ
								this.facesMessageHelper.addErrorMessage("Eapp1270");
								retflg = true;
							}
						}

						// 会計時入力で金額分配率区分が円ならばエラー
						if (this.gddPriceInputFlg && HmConst.MONEY_DIVISION_PRICE
								.equals(this.processDetailsItems.get(0).getMoneyDivisionKbn())) {

							// エラーメッセージ
							this.facesMessageHelper.addErrorMessage("Eapp1310");
							retflg = true;
						}
					}
				}
			} else {
				if (this.goodsDetailsItems != null) {
					for (GoodsDetailsDto gdDto : this.goodsDetailsItems) {
						if (gdDto.getProcessDetailsItems() == null) {
							continue;
						}
						if (gdDto.getProcessDetailsItems() != null && gdDto.getProcessDetailsItems().size() > 0) {
							// 1つでも設定されているかチェック
							boolean settingFlg = false;
							int price = 0;
							int div = 0;
							Integer moneyDivisionKbn = null;
							for (ProcessDetailsDto pdDto : gdDto.getProcessDetailsItems()) {
								if (pdDto.isDeleteFlg()) {
									continue;
								}
								if (pdDto.getMoneyDivision() != null) {
									settingFlg = true;
									moneyDivisionKbn = pdDto.getMoneyDivisionKbn();
									if (HmConst.MONEY_DIVISION_PRICE.equals(pdDto.getMoneyDivisionKbn())) {
										price += pdDto.getMoneyDivision();
									} else {
										div += pdDto.getMoneyDivision();
									}
								}
							}
							if (settingFlg) {
								if (HmConst.MONEY_DIVISION_PRICE.equals(moneyDivisionKbn)) {
									if (price != gdDto.getGddGoodsPrice()) {
										// エラーメッセージ
										this.facesMessageHelper.addErrorMessage("Eapp1269");
										retflg = true;
										break;
									}
								} else {
									if (div != 100) {
										// エラーメッセージ
										this.facesMessageHelper.addErrorMessage("Eapp1270");
										retflg = true;
										break;
									}
								}

								// 会計時入力で金額分配率区分が円ならばエラー
								if (gdDto.isGddPriceInputFlg() && HmConst.MONEY_DIVISION_PRICE
										.equals(gdDto.getProcessDetailsItems().get(0).getMoneyDivisionKbn())) {

									// エラーメッセージ
									this.facesMessageHelper.addErrorMessage("Eapp1310");
									retflg = true;
								}
							}
						}
					}
				}
			}
		}
		return retflg;
	}

	/**
	 * 遷移元画面に遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809)
	public Class<?> doBack() {

		//バックアップから戻す。
		this.courseTicketsDetailsDtoItems = null;
		this.courseTicketsDetailsDtoItems = this.courseTicketsDetailsDtoItemsBackup;

		if (this.goodsSpecificEquipmentItemsBackup != null) {
    		this.goodsSpecificEquipmentItems = null;
    		this.goodsSpecificEquipmentItems = this.goodsSpecificEquipmentItemsBackup;
		}

		//遷移元画面に遷移
		Class<?> page = null;
		if (this.editKbn == null) {
			// ifを抜ける。
		} else if (this.editKbn == 0) {
			page = Hmma02401Page.class;
		} else if (this.editKbn == 1) {
			page = Hmma02403Page.class;
		}

		return page;
	}

	/**
	 * 範囲指定の一行削除
	 * @throws IOException
	 */
	public Class<?> doProcessRow() throws IOException {

		if (courseTicketsDetailsDtoDispItems == null) {
			return null;
		}
		this.processRoundEditKbn = 1;

		this.gdsCourseTicketPriceFlg = HmConst.REGISTER_ALL;

		// 商品価格画面に遷移
		return Hmma02406cPage.class;
	}

	/**
	 * 範囲指定の一行削除
	 * @throws IOException
	 */
	public Class<?> doDelRow() throws IOException {

		if (courseTicketsDetailsDtoDispItems == null) {
			return null;
		}
		CourseTicketsDetailsDto ctdDto = courseTicketsDetailsDtoDispItems.get(courseTicketsDetailsDtoDispIndex);
		delRow(ctdDto);
		int idx = 1;
		for (CourseTicketsDetailsDto ctdDto2: courseTicketsDetailsDtoItems) {
			ctdDto2.setRoundNo(idx);
			idx++;
		}
		this.serch(false);

		return null;
	}

	/**
	 * @author kakuta
	 *
	 * @param ctdDto
	 * @throws IOException
	 */
	private void delRow(CourseTicketsDetailsDto ctdDto) throws IOException {
		if (goodsSpecificEquipmentItems != null) {
			//対象の特定機材を削除
			Iterator<GoodsSpecificEquipmentDto> iterator = goodsSpecificEquipmentItems.iterator();

			GoodsSpecificEquipmentDto goodsSpecificEquipmentDto = null;
			while(iterator.hasNext()){
				goodsSpecificEquipmentDto = (GoodsSpecificEquipmentDto)iterator.next();
				if (goodsSpecificEquipmentDto.getRoundNo() != null && goodsSpecificEquipmentDto.getRoundNo() == ctdDto.getRoundNo()) {
					iterator.remove();
				}
				goodsSpecificEquipmentDto = null;
			}

			for (GoodsSpecificEquipmentDto forGoodsSpecificEquipmentDto : this.goodsSpecificEquipmentItems) {
				//削除した施術以下の特定機材を繰り上げる
				if (forGoodsSpecificEquipmentDto.getRoundNo() > ctdDto.getRoundNo()) {
					forGoodsSpecificEquipmentDto.setRoundNo(forGoodsSpecificEquipmentDto.getRoundNo()-1);
				}
			}
		}
		saveCourseTicketsDetailsDtoDispItems();
		for (CourseTicketsDetailsDto ctdDto2: courseTicketsDetailsDtoItems) {
			if(ctdDto.getRoundNo().equals(ctdDto2.getRoundNo())) {
				courseTicketsDetailsDtoItems.remove(ctdDto2);
				break;
			}
		}
	}

	/**
	 * 範囲指定の一行追加
	 * @return
	 */
	public Class<?> doAddRow() {

		if (this.addRows != null) {
			for (int i = 0; i < this.addRows; i++) {
				if (courseTicketsDetailsDtoItems.size() >= 99) {
					FacesMessageUtil.addInfoMessage("Wapp1256");
					break;
				}
				courseTicketsDetailsDtoItems.add(new CourseTicketsDetailsDto());
				courseTicketsDetailsDtoItems.get(courseTicketsDetailsDtoItems.size()-1).setRoundNo(courseTicketsDetailsDtoItems.size());
			}
		}
		saveCourseTicketsDetailsDtoDispItems();
		this.serch(false);

		return null;
	}

	/**
	 * 画面遷移
	 * 
	 * @return
	 */
	public Class<?> doHmma02406c() {

		// 詳細画像の並び変え
		// sortImageFile();
		this.gdsCourseTicketPriceFlg = HmConst.REGISTER_ALL;
		this.processRoundEditKbn = 0;
		
		this.courseTicketsDetailsDto = new CourseTicketsDetailsDto();

		// 施術名称
		if (!GrStr.isBlank(ctdNameCopy)) {
			this.courseTicketsDetailsDto.setCtdName(ctdNameCopy);
		}
		// 施術略称
		if (!GrStr.isBlank(abbreviateCtdNameCopy)) {
			this.courseTicketsDetailsDto.setAbbreviateCtdName(abbreviateCtdNameCopy);
		}
		// 施術時間（分）
		if (inputWorkingMinsCopy != null) {
			this.courseTicketsDetailsDto.setInputWorkingMins(inputWorkingMinsCopy);
		}
		// 利用金額
		if (availablePriceCopy != null) {
			this.courseTicketsDetailsDto.setAvailablePrice(availablePriceCopy);
		}
		// 最低施術間隔（日数）
		if (medicalIntervalDaysCopy != null) {
			this.courseTicketsDetailsDto.setMedicalIntervalDays(medicalIntervalDaysCopy);
		}
		// 商品工程
		if (this.processRoundItems != null) {
			this.courseTicketsDetailsDto.setProcessRoundItems(this.processRoundItems);
		}

		// 商品価格画面に遷移
		return Hmma02406cPage.class;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ								*/
/*----------------------------------------------*/

	/**
	 * 行を商品工程設定するオンクリックイベント
	 * @return
	 */
	public String getdoProcessRowLinkOnclick() {

		return "linkSubmit('includeChildBody:hmma02470Form:courseTicketsDetailsDtoDispItems:" + courseTicketsDetailsDtoDispIndex + ":doProcessRow');";
	}

	/**
	 * 行を削除するオンクリックイベント
	 * @return
	 */
	public String getdoDelRowLinkOnclick() {

		return "linkSubmit('includeChildBody:hmma02470Form:courseTicketsDetailsDtoDispItems:" + courseTicketsDetailsDtoDispIndex + ":doDelRow');";
	}

	/**
	 * 行削除可能か否か
	 * @return
	 */
	public boolean isRowDelAble() {

		//一行しかない場合は不可
		if (courseTicketsDetailsDtoItems != null) {
			if (courseTicketsDetailsDtoItems.size() >= 1) {
				return true;
			}
		}

		return false;
	}

	/**
	 * 行追加可能か否か
	 * @return
	 */
	public boolean isRowAddAble() {

		if (courseTicketsDetailsDtoItems != null) {
			if (courseTicketsDetailsDtoItems.size() >= 99) {
				return false;
			}
		}

		return true;
	}

//	public int getRoundNo() {
//		return courseTicketsDetailsDtoIndex+1;
//	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		saveCourseTicketsDetailsDtoDispItems();
		return Hmma02470Page.class;
	}

	/**
	 * 入力項目保存
	 * @author kakuta
	 *
	 */
	private void saveCourseTicketsDetailsDtoDispItems() {
		for (CourseTicketsDetailsDto ctdDispDto :this.courseTicketsDetailsDtoDispItems) {
			for (CourseTicketsDetailsDto ctdDto :this.courseTicketsDetailsDtoItems) {
				if (ctdDispDto.getRoundNo().equals(ctdDto.getRoundNo())) {
					ctdDto.setCtdName(ctdDispDto.getCtdName()); 						//施術名称
					ctdDto.setAbbreviateCtdName(ctdDispDto.getAbbreviateCtdName());		//施術略称
					ctdDto.setInputWorkingMins(ctdDispDto.getInputWorkingMins()); 		//施術時間
					ctdDto.setAvailablePrice(ctdDispDto.getAvailablePrice()); 			//利用金額
					ctdDto.setMedicalIntervalDays(ctdDispDto.getMedicalIntervalDays());	//最低施術間隔（日数）
					ctdDto.setThumbnailImageUrl(ctdDispDto.getThumbnailImageUrl());     //サムネイルURL
					ctdDto.setProcessRoundItems(ctdDispDto.getProcessRoundItems());     //商品工程
					break;
				}
			}
		}
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum02470 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum02470;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit02470;
	}
	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02470 = pageLimit;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02470','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02470','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02470','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02470','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('02470','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('02470','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02470Form:pageLimit02470Items:" + this.pageLimit02470Index + ":doSelectPageLimit');";
	}

	/**
	 * ファイルアップロードのオンチェンジイベント
	 * @return
	 */
	public String getuploadThumbnailFileOnchange() {

		return 	"linkSubmit('includeChildBody:hmma02470Form:courseTicketsDetailsDtoDispItems:" + this.courseTicketsDetailsDtoDispIndex + ":doThumbnailFileUpLoad');";

	}


	/**
	 * サムネイル画像ファイル削除のオンクリックイベント
	 * @return
	 */
	public String getDoThumbnaiFileDelLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02470Form:courseTicketsDetailsDtoDispItems:" + this.courseTicketsDetailsDtoDispIndex + ":doThumbnaiFileDel');";

	}



	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit02470Items.get( this.pageLimit02470Index );

		this.pageLimit02470 = formListDto.getValue();

		saveCourseTicketsDetailsDtoDispItems();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 表示対象検索
	 * @author kakuta
	 *
	 * @param initPageFlg
	 */
	private void serch(final boolean initPageFlg) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.courseTicketsDetailsDtoItems.size();

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品一覧の取得（ページ単位）
		this.courseTicketsDetailsDtoDispItems = this.hmma02470Logic.getCourseTicketsDetailsDtoDispItems(this);
	}

	/**
	 * 削除ボタン処理
	 * @return
	 */
	public Class<?> doDelete()throws Exception {

		saveCourseTicketsDetailsDtoDispItems();

		for (CourseTicketsDetailsDto ctdDto: this.courseTicketsDetailsDtoDispItems) {
			if (ctdDto.isDelflg()) {
				delRow(ctdDto);
			}
		}
		int idx = 1;
		for (CourseTicketsDetailsDto ctdDto2: courseTicketsDetailsDtoItems) {
			ctdDto2.setRoundNo(idx);
			idx++;
		}
		this.serch(false);

		return null;
	}

	/**
	 * 一括入力ボタン処理
	 * @return
	 */
	public Class<?> doCopyAll()throws Exception {

		saveCourseTicketsDetailsDtoDispItems();

		for (CourseTicketsDetailsDto ctdDto2: courseTicketsDetailsDtoItems) {
			//施術名称
			if (!GrStr.isBlank(ctdNameCopy)) {
				ctdDto2.setCtdName(ctdNameCopy);
			}
			//施術略称
			if (!GrStr.isBlank(abbreviateCtdNameCopy)) {
				ctdDto2.setAbbreviateCtdName(abbreviateCtdNameCopy);
			}
			//施術時間（分）
			if (inputWorkingMinsCopy != null) {
				ctdDto2.setInputWorkingMins(inputWorkingMinsCopy);
			}
			//利用金額
			if (availablePriceCopy != null) {
				ctdDto2.setAvailablePrice(availablePriceCopy);
			}
			//最低施術間隔（日数）
			if (medicalIntervalDaysCopy != null) {
				ctdDto2.setMedicalIntervalDays(medicalIntervalDaysCopy);
			}
			if(isCustomizeRinx()){
				//サムネイルURL
				if (thumbnailImageUrlCopy != null) {
					String realPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
					String wFilePath =
							realPath + File.separator +
							HmConst.COMPANY_FOLDER_NAME + File.separator +
							this.hansokuUserDto.getCompanyCd() + File.separator +
							HmConst.GOODS_FOLDER_NAME + File.separator +
							"temp" + File.separator + tempFolder2 + File.separator +
							HmConst.GOODS_THUMBNAIL_FOLDER_NAME;

					wFilePath = wFilePath + File.separator +
								GrStr.getRandomStr() + "." + GrFile.getExtention(GrFile.getFnameFromUrl(thumbnailImageUrlCopy));

					//URLから実フォルダに変換
					String thumbnailRoundImageUrl = thumbnailImageUrlCopy.replace(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY),realPath + File.separator);
					thumbnailRoundImageUrl =thumbnailRoundImageUrl.replace("/",File.separator);
					GrFile.copyFile(thumbnailRoundImageUrl,wFilePath);

					//実フォルダからURLに変換
					wFilePath = wFilePath.replace(realPath + File.separator,this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
					wFilePath = wFilePath.replace(File.separator,"/");

					ctdDto2.setThumbnailImageUrl(wFilePath);
				}
			}

			// 商品工程
			if (this.processRoundItems != null) {
				ctdDto2.setProcessRoundItems(this.processRoundItems);
			}
		}
		this.serch(false);

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02470 == null ? 0 : this.page02470;
		this.clkPrevFlg = this.clkPrevFlg02470 == null ? false : this.clkPrevFlg02470;
		this.clkNextFlg = this.clkNextFlg02470 == null ? false : this.clkNextFlg02470;
		this.clkLastFlg = this.clkLastFlg02470 == null ? false : this.clkLastFlg02470;
		this.lastPageNum = this.lastPageNum02470 == null ? 0 : this.lastPageNum02470;

		this.page02470 = null;
		this.clkPrevFlg02470 = null;
		this.clkNextFlg02470 = null;
		this.clkLastFlg02470 = null;
		this.lastPageNum02470 = null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02470Items.get( this.pageLimit02470Index );

		if( null == this.pageLimit02470 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02470 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * サムネイル画像のアップロード（アップロードファイルは一つのみ）
	 * @return
	 * @throws IOException
	 */
	public Class<?> doThumbnailFileUpLoad() throws IOException, InterruptedException {


		if (tempFolder2 == null) {
			tempFolder2 = createTempDirName();
		}
		CourseTicketsDetailsDto courseTicketsDetailsDto = courseTicketsDetailsDtoDispItems.get(courseTicketsDetailsDtoDispIndex);
		uploadThumbnailFile = courseTicketsDetailsDto.getUploadThumbnailFile();

		//ファイルアップロード
		if(null != courseTicketsDetailsDto.getUploadThumbnailFile()){

			//画像ファイルの拡張子チェック
			if (!GrFile.isImageFile(courseTicketsDetailsDto.getUploadThumbnailFile().getName(), false)) {

				throw new SRuntimeException("Eapp1244");
			}
			//画像ファイルのサイズチェック100KB
			if (courseTicketsDetailsDto.getUploadThumbnailFile().getSize() > 100000) {
				throw new SRuntimeException("Eapp1246");
			}

			String realPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);

			String wFilePath =
				realPath + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				this.hansokuUserDto.getCompanyCd() + File.separator +
				HmConst.GOODS_FOLDER_NAME + File.separator +
				"temp" + File.separator + tempFolder2 + File.separator +
				HmConst.GOODS_THUMBNAIL_FOLDER_NAME;

    		GrFile.makeDirectory(wFilePath);

			wFilePath = wFilePath + File.separator +
				GrStr.getRandomStr() + "." + GrFile.getExtention(courseTicketsDetailsDto.getUploadThumbnailFile().getName());

			//アップロード
			this.hmCommonLogic.uploadFile(courseTicketsDetailsDto.getUploadThumbnailFile(), wFilePath);

			thumbnailImageUrlCourseTickets = wFilePath.replace(realPath + File.separator, this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
			thumbnailImageUrlCourseTickets = thumbnailImageUrlCourseTickets.replace(File.separator, "/");
		}
		courseTicketsDetailsDto.setThumbnailImageUrl(thumbnailImageUrlCourseTickets);

		return null;
	}

	/**
	 * テンポラリフォルダ名の作成
	 * @return
	 */
	private String createTempDirName() {
		return GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" + GrStr.getRandomStr();
	}

	/**
	 * サムネイル画像の有無
	 * @return
	 */
	public boolean isUpedthumbnailImage(){

		CourseTicketsDetailsDto courseTicketsDetailsDto = courseTicketsDetailsDtoDispItems.get(courseTicketsDetailsDtoDispIndex);
		if (GrStr.isBlank(courseTicketsDetailsDto.getThumbnailImageUrl())) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * サムネイル画像のurl
	 * @return
	 */
	public String getthumbnailImageSrc(){

		CourseTicketsDetailsDto courseTicketsDetailsDto = courseTicketsDetailsDtoDispItems.get(courseTicketsDetailsDtoDispIndex);
		return GrStr.nullChanged(courseTicketsDetailsDto.getThumbnailImageUrl(), "");
	}

	/**
	 * サムネイル画像の削除
	 * @return
	 * @throws IOException
	 */
	public Class<?> doThumbnaiFileDel() throws IOException {

		CourseTicketsDetailsDto courseTicketsDetailsDto = courseTicketsDetailsDtoDispItems.get(courseTicketsDetailsDtoDispIndex);

		thumbnailImageUrlCourseTickets = courseTicketsDetailsDto.getThumbnailImageUrl();

		courseTicketsDetailsDto.setThumbnailImageUrl(null);
		return null;
	}

	/**
	 * サムネイル画像のアップロード（一括入力）
	 * @return
	 * @throws IOException
	 */
	public Class<?> doThumbnailFileUpLoadCopy() throws IOException, InterruptedException {


		if (tempFolder2 == null) {
			tempFolder2 = createTempDirName();
		}
		//ファイルアップロード
		if(null != this.uploadThumbnailFileCopy){

			//画像ファイルの拡張子チェック
			if (!GrFile.isImageFile(uploadThumbnailFileCopy.getName(), false)) {
				throw new SRuntimeException("Eapp1244");
			}
			//画像ファイルのサイズチェック100KB
			if (uploadThumbnailFileCopy.getSize() > 100000) {
				throw new SRuntimeException("Eapp1246");
			}

			String realPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);

			String wFilePath =
				realPath + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				this.hansokuUserDto.getCompanyCd() + File.separator +
				HmConst.GOODS_FOLDER_NAME + File.separator +
				"temp" + File.separator + tempFolder2 + File.separator +
				HmConst.GOODS_THUMBNAIL_FOLDER_NAME;

			//アップロード済みファイルの削除
    		GrFile.del(wFilePath);
    		GrFile.makeDirectory(wFilePath);


			wFilePath = wFilePath + File.separator +
					GrStr.getRandomStr() + "." + GrFile.getExtention(uploadThumbnailFileCopy.getName());

			//アップロード
			this.hmCommonLogic.uploadFile(this.uploadThumbnailFileCopy, wFilePath);

			thumbnailImageUrlCopy = wFilePath.replace(realPath + File.separator, this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
			thumbnailImageUrlCopy = thumbnailImageUrlCopy.replace(File.separator, "/");

		}
		return null;
	}

	/**
	 * サムネイル画像の削除(一括入力)
	 * @return
	 * @throws IOException
	 */
	public Class<?> doThumbnaiFileDelCopy() throws IOException {

		String wFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.GOODS_FOLDER_NAME + File.separator +
			"temp" + File.separator + tempFolder2 + File.separator +
			HmConst.GOODS_THUMBNAIL_FOLDER_NAME + File.separator +
			GrFile.getFnameFromUrl(thumbnailImageUrlCourseTickets);

		//アップロード済みファイルの削除
		GrFile.del(wFilePath);

		thumbnailImageUrlCourseTickets = null;

		return null;
	}

	/**
	 * サムネイル画像の有無(一括)
	 * @return
	 */
	public boolean isUpedthumbnailImageCopy(){

		if (GrStr.isBlank(thumbnailImageUrlCopy)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * サムネイル画像のurl(一括)
	 * @return
	 */
	public String getthumbnailImageCopySrc(){

		return thumbnailImageUrlCopy;
	}

	/**
	 * 金額分配率区分が「円」の場合にtrue
	 *
	 * @return
	 */
	public boolean isMoneyDivisionMoney() {
		if (HmConst.MONEY_DIVISION_PRICE.equals(this.moneyDivisionKbn)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 金額分配率区分が「%」の場合にtrue
	 *
	 * @return
	 */
	public boolean isMoneyDivisionDivision() {
		if (HmConst.MONEY_DIVISION_PERCENT.equals(this.moneyDivisionKbn)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 金額分配率が null以外はtrue
	 *
	 * @return
	 */
	public boolean isMoneyDivisionValue() {
		if (this.moneyDivision != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 作業ポイントが null以外はtrue
	 *
	 * @return
	 */
	public boolean isWorkPointValue() {
		if (this.workPoint != null) {
			return true;
		} else {
			return false;
		}
	}
}
