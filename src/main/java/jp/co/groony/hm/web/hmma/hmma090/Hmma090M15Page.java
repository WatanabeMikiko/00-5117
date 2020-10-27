package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.RankUpPatientRegistrationCardDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

public class Hmma090M15Page extends Hmma090Page {

	/**
	 * priorityOrderForIns
	 */
	@Required(target = "doInsertRankUpImgAndGoods")
	@NumberLength(integralMax = 9, target = "doInsertRankUpImgAndGoods")
	@SubapplicationScope
	public Integer priorityOrderForIns;

	/**
	 *  選択店舗グループ名
	*/
	@SubapplicationScope
	public String selectInsTenpoGroupName;

	/**
	 * 店舗リスト
	 */
	@SubapplicationScope
	public List<FormListDto> insTenpoGroupItems;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	@Required(target = "doInsertRankUpImgAndGoods")
	public String insTenpoGroup;

	/**
	 * Template image
	 */
	@SubapplicationScope
	public UploadedFile templateImgeFile;

	/**
	 * Image upload for each rankup patient
	 */
	@SubapplicationScope
	public UploadedFile rankUpPatientCardImg;

	/**
	 * ruprcImage
	 */
	@SubapplicationScope
	public UploadedFile ruprcImage;

	/**
	 * templateImgeUrl
	 */
	@SubapplicationScope
	public String templateImgeUrl;

	/**
	 * templateImgeDisplayFlg
	 */
	@SubapplicationScope
	public boolean templateImgeDisplayFlg = false;

	/**
	 * rankUpPatientCardItems
	 */
	@SubapplicationScope
	public List<RankUpPatientRegistrationCardDto> rankUpPatientCardItems;

	/**
	 * rankUpPatientCardIndex
	 */
	@SubapplicationScope
	public int rankUpPatientCardIndex;

	/**
	 * rankUpPatientCardDeleteItems
	 */
	@SubapplicationScope
	public List<RankUpPatientRegistrationCardDto> rankUpPatientCardDeleteItems;

	/**
	 * 自分を除いた親店舗グループ格納リスト
	 */
	@SubapplicationScope
	public List<Integer> parentTenpoGroupList;

	/**
	 * 自分を含めた子店舗グループ格納リスト
	 */
	@SubapplicationScope
	public List<Integer> childTenpoGroupList;

	/**
	 * tenpoGroupNameDisp
	 */
	@PageScope
	public String tenpoGroupNameDisp;

	/**
	 * ruprcPriority
	 */
	@NumberLength(integralMax = 9, target = "doInsertRankUpImgAndGoods")
	@SubapplicationScope
	public Integer ruprcPriority;

	/**
	 * goodsIdItems
	 */
	@SubapplicationScope
	@Required(target = "doInsertRankUpImgAndGoods")
	public List<String> goodsIdItems;

	/**
	 * goodsNameItems
	 */
	@SubapplicationScope
	@Required(target = "doInsertRankUpImgAndGoods")
	public List<String> goodsNameItems;

	/**
	 * goodsNamesDisp
	 */
	@PageScope
	public String goodsNamesDisp;

	/**
	 * schRuprcNo
	 */
	@SubapplicationScope
	public Integer schRuprcNo;

	/**
	 * rankupEditDto
	 */
	@SubapplicationScope
	public RankUpPatientRegistrationCardDto rankupEditDto;

	/**
	 * selectedGoodsItems
	 */
	@SubapplicationScope
	public List<GoodsDto> selectedGoodsItems;

	/**
	 * goodsName
	 */
	@PageScope
	public String goodsName;

	/**
	 * goodsList
	 */
	@PageScope
	@Required(target = "doUpdateRankUpImageAndGoods")
	public List<GoodsDto> goodsList;

	/**
	 * goodsEditFlag
	 */
	@SubapplicationScope
	public boolean goodsEditFlag = false;

	/**
	 * tenpoGroupNo
	 */
	@PageScope
	public Integer tenpoGroupNo;

	/**
	 * priorityBackup
	 */
	@SubapplicationScope
	public Integer priorityBackup;

	/**
	 * tempDir
	 */
	@SubapplicationScope
	public String tempDir;
	/**
	 * Authorized Tenpo Group numbers
	 */
	@SubapplicationScope
	public List<Integer> authorizedTenpoList;

	/**
	 * 編集権限有無
	 */
	@PageScope
	public boolean lMServiceFuncEdit;

	/**
	 * 店舗グループロジック
	 */
	public transient TenpoGroupLogic tenpoGroupLogic;

	/**
	 * 商品部門ロジック
	 */
	public transient Hmma090M15Logic hmma090M15Logic;

	public Class<?> initialize() {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		if (!this.previousViewId.equals("/view/hmma/hmma090/hmma090M16.html")) {
			this.resetPage();
		}
		this.insTenpoGroupItems = this.tenpoGroupLogic.getTenpoGroupLis(
				this.getHansokuUserDto().getCompanyCd(),
				this.getHansokuUserDto().getHaUserId(), true, true, true);
		this.hmma090M15Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(),
				this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());
		tenpoGroup(true);
		famTenpoGroup();

		if (!goodsEditFlag && this.selectedGoodsItems == null) {

			rankUpPatientCardItems = this.hmma090M15Logic.getRankupPatientRegistrationCardItems(
					this.getHansokuUserDto().getCompanyCd(),
					authorizedTenpoList);
		}

		this.lMServiceFuncEdit = this.hmma090M15Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
				"29", "25");
		return null;
	}

	public Class<?> prerender() {

		// レイアウト情報設定
		this.setInfoForLayout();

		if (GrStr.isBlank(this.insTenpoGroup)) {
			this.insTenpoGroup = this.getHansokuUserDto().getTenpoGroupNo().toString();
		}
		this.selectInsTenpoGroupName = this.selectTenpoGroupName;

		templateImgeDisplayFlg = GrStr.isBlank(this.templateImgeUrl) ? false : true;

		if (this.isGoodsNameExist()) {
			createGoodsNameDisp();
		}

		return null;
	}

	/**
	 * Convert goods list to goods name string
	 */
	private void createGoodsNameDisp() {
		StringBuffer sbGoodsName = new StringBuffer();
		for (String goodsName : goodsNameItems) {
			if (GrStr.isBlank(sbGoodsName.toString())) {
				sbGoodsName.append(goodsName);
			} else {
				sbGoodsName.append(",").append(goodsName);
			}
		}

		this.goodsNamesDisp = sbGoodsName.toString();

	}

	/**
	 * doTemplateImgeUpLoad
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public Class<?> doTemplateImgeUpLoad() throws IOException, InterruptedException {
		this.tenpoGroup(true);

		if (this.templateImgeFile != null) {

			// アップロードファイル拡張子チェック
			if (false == GrFile.isImageFile(this.templateImgeFile.getName(), false)) {
				Object[] args = { this.templateImgeFile.getName() };
				throw new SRuntimeException("Wapp0004", args);
			}

			if (GrStr.isBlank(this.tempDir)) {
				this.tempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}

			this.templateImgeUrl = this.hmma090M15Logic.uploadTemplateImage(this.templateImgeFile, this.hansokuUserDto,
					this.tempDir);

		} else {
			this.templateImgeUrl = null;
		}

		return null;
	}

	/**
	 * Getting tenpo group items
	 * @param groupFlg
	 */
	protected void tenpoGroup(boolean groupFlg) {
		//店舗グループリスト取得
		this.insTenpoGroupItems = this.tenpoGroupLogic.getTenpoGroupLis(
				this.getHansokuUserDto().getCompanyCd(), //会社コード
				this.getHansokuUserDto().getHaUserId(), //販促ユーザＩＤ
				groupFlg, //所属権限グループ表示（グループ単位の時true）
				groupFlg, //権限内店舗グループ表示（グループ単位の時true）
				true); //権限内単独店舗表示
		//店舗グループ初期値セット(リスト存在する場合)
		if (GrStr.isBlank(this.insTenpoGroup) && this.insTenpoGroupItems.size() >= 1)
			this.insTenpoGroup = this.insTenpoGroupItems.get(0).getValue();
		//選択店舗グループ名取得
		if (!GrStr.isBlank(this.insTenpoGroup))
			this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.insTenpoGroup))
					.getTenpoGroupName();
		//権限店舗グループ区分セット
		if (this.insTenpoGroupItems.size() >= 1)
			this.kengenTenpoGroupKbn = this.tenpoGroupLogic.kengenTnpoGroupDto.getTenpoGroupKbn();
		this.famTenpoGroup();
	}

	/**
	 * Get tenpo group family items
	 * @return
	 */
	public Class<?> famTenpoGroup() {

		//親店舗用リスト
		this.parentTenpoGroupList = new ArrayList<Integer>();
		//子店舗用リスト
		this.childTenpoGroupList = new ArrayList<Integer>();

		this.authorizedTenpoList = new ArrayList<Integer>();

		//自分を含めた親店舗一覧を取得する。
		List<TenpoGroupDto> tnpList = this.tenpoGroupLogic
				.getUpTenpoGroupList(this.getHansokuUserDto().getTenpoGroupNo());

		for (TenpoGroupDto tgDto : tnpList) {
			//自分を除いた親店舗情報を追加する。
			if (!tgDto.getTenpoGroupNo().equals(this.hansokuUserDto.getTenpoGroupNo())) {
				this.parentTenpoGroupList.add(tgDto.getTenpoGroupNo());
			}
		}

		//自店舗の権限内にある店舗一覧を取得する。
		List<TenpoGroupDto> tgList = this.tenpoGroupLogic.getTenpoGroup(
				this.getHansokuUserDto().getCompanyCd(),
				this.getHansokuUserDto().getHaUserId(), true, true, true);

		for (TenpoGroupDto tgDto : tgList) {
			this.childTenpoGroupList.add(tgDto.getTenpoGroupNo());
		}

		this.authorizedTenpoList.addAll(this.childTenpoGroupList);
		this.authorizedTenpoList.addAll(this.parentTenpoGroupList);
		return null;
	}

	/**
	 * Insert image and goods entry for rankup patient registration cards
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public Class<?> doInsertRankUpImgAndGoods() throws IOException, InterruptedException {

		if (!templateImgeDisplayFlg || templateImgeFile == null || GrStr.isBlank(this.templateImgeUrl)) {
			throw new SRuntimeException("デジタル診察券画像を選択してください。");
		}

		if (goodsIdItems == null || goodsIdItems.size() == 0) {
			throw new SRuntimeException("ランクアップ対象チケットを選択してください。");
		}

		this.hmma090M15Logic.doInsertRankupPatientRegistrationCard(this, this.hansokuUserDto);

		if(authorizedTenpoList == null || authorizedTenpoList.size() == 0) {

			tenpoGroup(true);
			famTenpoGroup();
		}
		rankUpPatientCardItems = this.hmma090M15Logic.getRankupPatientRegistrationCardItems(
				this.getHansokuUserDto().getCompanyCd(),
				authorizedTenpoList);
		resetBulkSectionValues();
		tenpoGroup(true);
		famTenpoGroup();
		this.selectInsTenpoGroupName = this.selectTenpoGroupName;
		return null;
	}

	/**
	 * Delete temp image
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public Class<?> doTemplateImgeDelete() throws IOException, InterruptedException {

		this.hmma090M15Logic.deleteTemplateImage(this.hansokuUserDto, this.tempDir);
		this.templateImgeDisplayFlg = false;
		this.templateImgeUrl = null;

		return null;
	}

	/**
	 * Upload temp image
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public Class<?> doUpdateTemplateImgeUpLoad() throws IOException, InterruptedException {

		this.rankUpPatientCardImg = this.rankUpPatientCardItems.get(this.rankUpPatientCardIndex).getRuprcImage();

		if (this.rankUpPatientCardImg != null) {

			// アップロードファイル拡張子チェック
			if (false == GrFile.isImageFile(this.rankUpPatientCardImg.getName(), false)) {
				Object[] args = { this.rankUpPatientCardImg.getName() };
				throw new SRuntimeException("Wapp0004", args);
			}
		}

		if (GrStr.isBlank(this.tempDir)) {
			this.tempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
		}
		this.hmma090M15Logic.uploadRankUpPatientRegistrationCardImgForEachTenpo(this.rankUpPatientCardImg,
				this.hansokuUserDto,
				this.rankUpPatientCardItems.get(this.rankUpPatientCardIndex), this.tempDir);
		return null;

	}

	/**
	 * Delete individual tenpo image
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public Class<?> doPatientRegistrationCardImgUrlDelete() throws IOException, InterruptedException {

		RankUpPatientRegistrationCardDto ruprDto = this.rankUpPatientCardItems.get(this.rankUpPatientCardIndex);
		ruprDto.setTenpoGroupNo(ruprDto.getTenpoGroupNo());
		ruprDto.setTenpoGroupNameDisp(
				this.tenpoGroupLogic.getTenpoGroupDto(ruprDto.getTenpoGroupNo()).getTenpoGroupName());
		this.hmma090M15Logic.deleteRankUpPatientImageUrl(this.hansokuUserDto,
				this.rankUpPatientCardItems.get(this.rankUpPatientCardIndex));
		return null;
	}

	/**
	 * Upload image to individual image
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public Class<?> doUpdateRankUpImageAndGoods() throws IOException, InterruptedException {
		this.hmma090M15Logic.doUpdateRankupPatientRegistrationCards(this);
		this.resetPage();
		return Hmma090M15Page.class;
	}

	/**
	 * Image source for temp image
	 * @return
	 */
	public String getTemplateImgeUrlSrc() {
		return this.templateImgeUrl;
	}

	/**
	 * Flag to hide/show temp image
	 * @return
	 */
	public boolean isTemplateImgeDisplayFlg() {

		return this.templateImgeDisplayFlg;
	}

	/**
	 * Image url for each tenpo image
	 * @return
	 */
	public String getRuprcImgUrlSrc() {
		return this.rankUpPatientCardItems.get(this.rankUpPatientCardIndex).getRuprcImgUrl();
	}

	/**
	 * Flag to hide/show individual tenpo image
	 * @return
	 */
	public boolean isRankUpPatientRegistrationCardImgUrlDisp() {
		return this.rankUpPatientCardItems.get(this.rankUpPatientCardIndex).isRuprcImgDisp();
	}

	/**
	 * On click for tenpo pop-up
	 * @return
	 */
	public String getTenpoSelectOnclick() {
		RankUpPatientRegistrationCardDto ruprDto = this.rankUpPatientCardItems.get(this.rankUpPatientCardIndex);
		ruprDto.setTenpoGroupBackUp(ruprDto.getTenpoGroupNo());
		return "openTenpoGroupDialog(true,'" + this.rankUpPatientCardIndex + "',true);";
	}

	/**
	 * Delete rankup patient registration card items
	 * @return
	 */
	public Class<?> doDelete() {
		rankUpPatientCardDeleteItems = rankUpPatientCardDeleteItems == null
				? new ArrayList<RankUpPatientRegistrationCardDto>()
				: rankUpPatientCardDeleteItems;
		rankUpPatientCardDeleteItems.add(this.rankUpPatientCardItems.get(this.rankUpPatientCardIndex));
		this.rankUpPatientCardItems.remove(this.rankUpPatientCardIndex);
		return null;
	}

	/**
	 * Delete individual tenpo image
	 * @return
	 */
	public String getDoPatientRegistrationCardImgUrlDeleteLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma090M15Form:rankUpPatientCardItems:" + this.rankUpPatientCardIndex
				+ ":doPatientRegistrationCardImgUrlDelete');";
	}

	/**
	 * On change for individual rankup image
	 * @return
	 */
	public String getRuprcImageOnchange() {
		return "linkSubmit('includeChildBody:hmma090M15Form:rankUpPatientCardItems:" + this.rankUpPatientCardIndex
				+ ":doUpdateTemplateImgeUpLoad');";
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * Goods name flag
	 * @return
	 */
	public boolean isGoodsNameExist() {
		if (this.goodsNameItems != null && this.goodsNameItems.size() > 0) {
			return true;
		}
		return false;
	}

	/**
	 * On click to redirect to goods edit for each rankup entry
	 * @return
	 */
	public String getDoHmma090M16ConfigLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma090M15Form:rankUpPatientCardItems:" + this.rankUpPatientCardIndex
				+ ":doHmma090M16Config');";
	}

	/**
	 * On click for delete link
	 * @return
	 */
	public String getDeleteLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma090M15Form:rankUpPatientCardItems:" + this.rankUpPatientCardIndex
				+ ":doDelete');";
	}

	/**
	 * Redirection to goods edit page
	 * @return
	 */
	public Class<?> doHmma090M16Config() {
		RankUpPatientRegistrationCardDto ruprDto = this.rankUpPatientCardItems.get(this.rankUpPatientCardIndex);
		ruprDto.setTenpoGroupNo(ruprDto.getTenpoGroupNo());
		ruprDto.setTenpoGroupNameDisp(
				this.tenpoGroupLogic.getTenpoGroupDto(ruprDto.getTenpoGroupNo()).getTenpoGroupName());
		this.schRuprcNo = this.rankUpPatientCardItems.get(this.rankUpPatientCardIndex).getRuprcNo();

		goodsEditFlag = true;
		return Hmma090M16Page.class;
	}

	/**
	 * Redirection to goods page from bulk setting section
	 * @return
	 */
	public Class<?> doHmma090M16() {
		if (goodsEditFlag) {
			this.selectedGoodsItems = null;
		}
		goodsEditFlag = false;

		this.schRuprcNo = null;
		return Hmma090M16Page.class;
	}

	/**
	 * Reset sub application values under bulk setting
	 */
	public void resetBulkSectionValues() {

		this.priorityOrderForIns = null;
		this.templateImgeDisplayFlg = false;
		this.templateImgeFile = null;
		this.templateImgeUrl = null;
		this.goodsIdItems = null;
		this.goodsNameItems = null;
		this.selectedGoodsItems = null;

	}

	/**
	 * Reset all sub application values of complete page
	 */
	public void resetPage() {
		this.resetBulkSectionValues();
		this.selectInsTenpoGroupName = null;
		this.insTenpoGroup = null;
		this.templateImgeUrl = null;
		this.templateImgeDisplayFlg = false;
		this.rankUpPatientCardItems = null;
		this.goodsEditFlag = false;
		this.selectedGoodsItems = null;
		this.priorityOrderForIns = null;
		this.schRuprcNo = null;
		this.goodsIdItems = null;
		this.goodsNameItems = null;
		this.rankupEditDto = null;
		this.rankUpPatientCardDeleteItems = null;
	}

	/**
	 *
	 * @return
	 */
	public Class<?> doBack() {
		this.resetPage();

		return Hmma090M14Page.class;
	}

	/**
	 *
	 * @return
	 */
	public String getRankUpPatientCardRowStyleClass() {

		return (this.rankUpPatientCardIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 *
	 * @return
	 * @throws IOException
	 */
	public String getCallPatientCardHmmlLinkOnclick() throws IOException {
		Integer company = this.rankUpPatientCardItems.get(this.rankUpPatientCardIndex).getCompanyCd();
		String imageUrl = this.rankUpPatientCardItems.get(this.rankUpPatientCardIndex).getRuprcImgUrl();
		return "callHmml02090('" + this.hmProp.rPropStr(HmConst.HMML_WEBAPP_ROOT_PROPKEY) + "','" + company + "','"
				+ imageUrl + "')";
	}

	/**
	 *
	 * @return
	 * @throws IOException
	 */
	public String getcallTempHmmlLinkOnclick() throws IOException {

		return "callHmml02090('" + this.hmProp.rPropStr(HmConst.HMML_WEBAPP_ROOT_PROPKEY) + "','"
				+ this.hansokuUserDto.getCompanyCd() + "','" + this.templateImgeUrl + "')";
	}

}
