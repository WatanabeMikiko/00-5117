/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.RinxEventDto;
import jp.co.groony.hm.dto.RinxEventGroupDto;
import jp.co.groony.hm.dto.RinxEventPointDto;
import jp.co.groony.hm.dto.RinxEventTeamDto;
import jp.co.groony.hm.dto.RinxEventTeamGroupDto;
import jp.co.groony.hm.dto.RinxEventTeamOfficeDto;
import jp.co.groony.hm.dto.RinxEventUserRoleDto;
import jp.co.groony.hm.dto.UserRoleDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * RINX イベント登録更新
 *
 * @author ikemoto
 *
 */
public class Hmma090D4Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

	/**
	 * イベントID
	 */
	@SubapplicationScope
	public Integer eventId;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * タイトル
	 */
	@Required(target="doSave")
	@Length(maximum=50, target="doSave")
	@PageScope
    public String eventTitle;

    /**
     * イベント開催月
     */
	@Required(target="doSave")
	@TimestampConverter(pattern="yyyy/MM")
	@PageScope
    public Timestamp eventYYYYMM;

	/**
	 * イベントチーム名
	 */
	@Length(maximum=100, target="doSave")
	@PageScope
	public String eventTeamName;

	/**
	 * バナー画像アップロードファイル
	 */
	@PageScope
	public UploadedFile roEyeCatchingImgFile;

    /**
     * バナー画像 絶対URL
     */
	@PageScope
    public String roEyeCatchingImgUrl;

	/**
	 * イベント概要
	 */
	@Length(maximum=1000, target="doSave")
	@PageScope
	public String eventOverview;

	/**
	 * コメント枠
	 */
//	@Required(target="doSave")
	@Length(maximum=1000, target="doSave")
	@PageScope
	public String listComment;

	/**
	 * 一覧用バナー画像アップロードファイル
	 */
	@PageScope
	public UploadedFile listBannerImgFile;

    /**
     * 一覧用バナー 絶対URL
     */
	@PageScope
    public String listBannerImgUrl;

	/**
	 * 対象データ（1:売上、2:アビリティ、3:新規売上、4:追加売上）
	 */
	@PageScope
	@Required
	public String targetDataKbn;
	@PageScope
	public List<FormListDto> targetDataKbnItems;
	@PageScope
	public int targetDataKbnIndex;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 選択
	 */
	@PageScope
	public boolean selectedFlg;

	/**
	 * 店舗グループコード
	 */
	@PageScope
	public Integer rinxEventGroupCd;

	/**
	 * 店舗グループ名
	 */
	@PageScope
	public String rinxEventGroupName;

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 営業所名
	 */
	@PageScope
	public String ofName;

	/**
	 * 店舗グループリスト
	 */
	@PageScope
	public List<RinxEventGroupDto> rinxEventGroupDtoItems;
	@PageScope
	public int rinxEventGroupDtoIndex;

	/**
	 * 店舗リスト
	 */
	@PageScope
	public List<OfficeDto> officeDtoItems;
	@PageScope
	public int officeDtoIndex;

	/**
	 * イベントに参加するチーム
	 */
	@PageScope
	public List<RinxEventTeamDto> rinxEventTeamDtoItems;
	@PageScope
	public int rinxEventTeamDtoIndex;

	/**
	 * 付与ポイント
	 */
	@PageScope
	public Integer rank;
	@PageScope
	public Integer point;
	@PageScope
	public List<RinxEventPointDto> pointItems;
	@PageScope
	public int pointIndex;

	/**
	 * チーム所属店舗グループリスト
	 */
	@PageScope
	public List<RinxEventTeamGroupDto> rinxEventTeamGroupDtoItems;
	@PageScope
	public int rinxEventTeamGroupDtoIndex;

	/**
	 * チーム所属店舗リスト
	 */
	@PageScope
	public List<RinxEventTeamOfficeDto> rinxEventTeamOfficeDtoItems;
	@PageScope
	public int rinxEventTeamOfficeDtoIndex;

	/**
	 * ユーザ職種リスト
	 */
	@PageScope
	public List<UserRoleDto> userRoleDtoItems;
	@PageScope
	public int userRoleDtoIndex;
	@PageScope
	public String userRoleName;


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 	チーム作成 選択タブ
	 * 1:グループ、2:店舗
	 */
	@PageScope
	public String teamTab;
	/**
	 * イベント参加チーム削除リスト
	 */
	@PageScope
	public List<RinxEventTeamDto> rinxEventTeamDtoDelList;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * バナーアップロード画像有無
	 */
	@PageScope
	public boolean attachFileEyecatchImgFlg = false;

	/**
	 * 一覧用バナーアップロード画像有無
	 */
	@PageScope
	public boolean attachFileListBannerImgFlg = false;

	/**
	 * 画像の一時フォルダ
	 */
	@PageScope
	public String tempDir;

	/**
	 * 使用禁止フラグ
	 */
	@PageScope
	public boolean disabledFlag = false;


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090D4Logic hmma090D4Logic;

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

		//店舗グループ
		this.rinxEventGroupDtoItems = this.hmma090D4Logic.getTenpoGroupList(this.hansokuUserDto.getCompanyCd());

		//イベント用店舗グループに所属する店舗名リスト設定
		this.hmma090D4Logic.setOfficeList(this.rinxEventGroupDtoItems);

		//店舗
		this.officeDtoItems = this.hmma090D4Logic.getOfficeList(this.hansokuUserDto.getCompanyCd());

		//ユーザ職種
		this.userRoleDtoItems = this.hmma090D4Logic.getUserRoleDtoList(this.hansokuUserDto.getCompanyCd());

		//対象項目
		this.targetDataKbnItems = new ArrayList<FormListDto>();
		this.targetDataKbnItems.add(new FormListDto("売上", "1"));
		this.targetDataKbnItems.add(new FormListDto("アビリティ", "2"));
		this.targetDataKbnItems.add(new FormListDto("新規売上", "3"));
		this.targetDataKbnItems.add(new FormListDto("追加売上", "4"));

		//チーム作成 選択タブ
		this.teamTab = "1";

		//新規登録
		if (eventId == null) {
			//イベント開催月
			this.eventYYYYMM = GrDate.getSysTimestamp();
			//付与ポイント
			this.pointItems = new ArrayList<RinxEventPointDto>();
			this.pointItems.add(new RinxEventPointDto(1));
			this.pointItems.add(new RinxEventPointDto(2));

			this.rinxEventTeamDtoItems = new ArrayList<RinxEventTeamDto>();

		//更新
		} else {
			//イベント取得
			this.getRinxEvent();
			//イベント参加チーム削除リストをnewする。
			this.rinxEventTeamDtoDelList = new ArrayList<RinxEventTeamDto>();

			if (this.eventYYYYMM != null && Integer.parseInt(GrDate.getSysDateTimeStr("yyyyMM")) > Integer.parseInt(GrDate.timestampToStr(this.eventYYYYMM, "yyyyMM"))) {
				this.disabledFlag = true;
			}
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
		//権限設定
		this.setAuthority();

		//バナーアップロード画像有無
		if (!GrStr.isBlank(roEyeCatchingImgUrl)) {
			this.attachFileEyecatchImgFlg = true;
		} else {
			this.attachFileEyecatchImgFlg = false;
		}

		//一覧用バナーアップロード画像有無
		if (!GrStr.isBlank(listBannerImgUrl)) {
			this.attachFileListBannerImgFlg = true;
		} else {
			this.attachFileListBannerImgFlg = false;
		}

		return null;
	}

	/**
	 * チーム追加
	 * @return
	 */
	public Class<?> doAddEventTeam() {

		String tmpTeamName = "";
		//グループ、店舗が複数選択されているが、チーム名が無い
		if (GrStr.isBlank(this.eventTeamName)) {
			int cnt = 0;
			//店舗グループ
			if (this.rinxEventGroupDtoItems != null) {
				for (RinxEventGroupDto rinxEventGroupDto : this.rinxEventGroupDtoItems) {
					if (rinxEventGroupDto.isSelectedFlg()) {
						cnt++;
						tmpTeamName = rinxEventGroupDto.getRinxEventGroupName();
					}
				}
			}
			//店舗
			if (this.officeDtoItems != null) {
				for (OfficeDto officeDto : this.officeDtoItems) {
					if (officeDto.isSelectedFlg()) {
						cnt++;
						tmpTeamName = officeDto.getOfName();
					}
				}
			}
			if (cnt > 1) {
				throw new SRuntimeException("Eapp1976");
			//選択が１つの場合は選択されている店舗名、グループ名をチーム名にする
			} else {
				this.eventTeamName = tmpTeamName;
			}

		}

		//同じチーム名がすでにある
		if (this.rinxEventTeamDtoItems != null) {
			for (RinxEventTeamDto rinxEventTeamDto : this.rinxEventTeamDtoItems) {
				if (this.eventTeamName.equals(rinxEventTeamDto.getEventTeamName())) {
					List<Object> olist = new ArrayList<Object>();
					olist.add(this.eventTeamName);
					throw new SRuntimeException("Eapp1977", olist.toArray());
				}
			}
		}

		//チーム
		RinxEventTeamDto rinxEventTeamDto = new RinxEventTeamDto();
		rinxEventTeamDto.setEventTeamName(this.eventTeamName);

		//店舗グループ
		if (this.rinxEventGroupDtoItems != null) {
			List<RinxEventTeamGroupDto> rinxEventTeamGroupDtoList = new ArrayList<RinxEventTeamGroupDto>();
			for (RinxEventGroupDto rinxEventGroupDto : this.rinxEventGroupDtoItems) {
				if (rinxEventGroupDto.isSelectedFlg()) {
					RinxEventTeamGroupDto rinxEventTeamGroupDto = new RinxEventTeamGroupDto();
					rinxEventTeamGroupDto.setRinxEventGroupCd(rinxEventGroupDto.getRinxEventGroupCd());
					rinxEventTeamGroupDto.setRinxEventGroupName(rinxEventGroupDto.getRinxEventGroupName());
					rinxEventTeamGroupDto.setOfficeDtoItems(rinxEventGroupDto.getOfficeDtoItems());
					rinxEventTeamGroupDtoList.add(rinxEventTeamGroupDto);
				}
			}
			rinxEventTeamDto.setRinxEventTeamGroupDtoItems(rinxEventTeamGroupDtoList);
		}

		//店舗
		if (this.officeDtoItems != null) {
			List<RinxEventTeamOfficeDto> rinxEventTeamOfficeDtoList = new ArrayList<RinxEventTeamOfficeDto>();
			for (OfficeDto officeDto : this.officeDtoItems) {
				if (officeDto.isSelectedFlg()) {
					RinxEventTeamOfficeDto rinxEventTeamOfficeDto = new RinxEventTeamOfficeDto();
					rinxEventTeamOfficeDto.setOfficeCd(officeDto.getOfficeCd());
					rinxEventTeamOfficeDto.setOfName(officeDto.getOfName());
					rinxEventTeamOfficeDtoList.add(rinxEventTeamOfficeDto);
				}
			}
			rinxEventTeamDto.setRinxEventTeamOfficeDtoItems(rinxEventTeamOfficeDtoList);
		}

		//他のチームに同じ店舗が所属している
		if (!this.hmma090D4Logic.validateAddTeam(this.rinxEventTeamDtoItems, rinxEventTeamDto)) {
			List<Object> olist = new ArrayList<Object>();
			olist.add(rinxEventTeamDto.getEventTeamName());
			throw new SRuntimeException("Eapp1978", olist.toArray());
		}

		//チーム追加
		this.rinxEventTeamDtoItems.add(rinxEventTeamDto);

		//付与ポイント
		if (this.rinxEventTeamDtoItems.size() > 2) {
			this.pointItems.add(new RinxEventPointDto(this.rinxEventTeamDtoItems.size()));
		}

		//入力項目初期化
		this.eventTeamName = null;
		//店舗グループ
		if (this.rinxEventGroupDtoItems != null) {
			for (RinxEventGroupDto rinxEventGroupDto : this.rinxEventGroupDtoItems) {
				rinxEventGroupDto.setSelectedFlg(false);
			}
		}
		//店舗
		if (this.officeDtoItems != null) {
			for (OfficeDto officeDto : this.officeDtoItems) {
				officeDto.setSelectedFlg(false);
			}
		}

		return null;
	}

	/**
	 * チーム削除
	 * @return
	 */
	public Class<?> doDelEventTeam() {

		RinxEventTeamDto retDto = this.rinxEventTeamDtoItems.get(this.rinxEventTeamDtoIndex);
		this.rinxEventTeamDtoItems.remove(retDto);

		//更新の場合、イベント参加チーム削除リストに追加する。
		if (this.eventId != null) {
			this.rinxEventTeamDtoDelList.add(retDto);
		}

		//3位以下がある場合は付与ポイントを削除する。
		if(pointItems.size() > 2) {
			pointItems.remove(pointItems.size()-1);
		}

		return null;
	}


	/**
	 * バナー画像アップロード
	 *
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public Class<?> doEyecatchImageUpLoad() throws IOException, InterruptedException {

		if (this.roEyeCatchingImgFile != null) {

			// アップロードファイル拡張子チェック
			if( false == GrFile.isImageFile( this.roEyeCatchingImgFile.getName(), false ) ) {
				Object[] args = { this.roEyeCatchingImgFile.getName() };
				throw new SRuntimeException( "Wapp0004", args );
			}

			//一時フォルダ
			if (GrStr.isBlank(this.tempDir)) {
				this.tempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}

			this.roEyeCatchingImgUrl =  this.hmma090D4Logic.uploadEyecatchImage(this.roEyeCatchingImgFile, this.tempDir, this.hansokuUserDto);
		} else {
			this.roEyeCatchingImgUrl = null;
		}

		return null;
	}

	/**
	 * バナー画像削除
	 *
	 * @return
	 * @throws InterruptedException
	 * @throws IOException
	 */
	public Class<?> doEyecatchImageDelete() throws IOException, InterruptedException {

		this.hmma090D4Logic.deleteEyecatchImage(this.tempDir, this.hansokuUserDto);

		this.roEyeCatchingImgUrl = null;

		return null;
	}

	/**
	 * 一覧用バナー画像アップロード
	 *
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public Class<?> doListBannerImageUpLoad() throws IOException, InterruptedException {

		if (this.listBannerImgFile != null) {

			// アップロードファイル拡張子チェック
			if( false == GrFile.isImageFile( this.listBannerImgFile.getName(), false ) ) {
				Object[] args = { this.listBannerImgFile.getName() };
				throw new SRuntimeException( "Wapp0004", args );
			}

			//一時フォルダ
			if (GrStr.isBlank(this.tempDir)) {
				this.tempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}

			this.listBannerImgUrl =  this.hmma090D4Logic.uploadListBannerImage(this.listBannerImgFile, this.tempDir, this.hansokuUserDto);
		} else {
			this.listBannerImgUrl = null;
		}

		return null;
	}

	/**
	 * 一覧用バナー画像削除
	 *
	 * @return
	 * @throws InterruptedException
	 * @throws IOException
	 */
	public Class<?> doListBannerImageDelete() throws IOException, InterruptedException {

		this.hmma090D4Logic.deleteListBannerImage(this.tempDir, this.hansokuUserDto);

		this.listBannerImgUrl = null;

		return null;
	}

	/**
	 * 送信
	 *
	 *
	 * @return
	 */
	public Class<?> doSave() throws Exception {

		this.hmma090D4Logic.validateSave(this);

		this.hmma090D4Logic.save(this);

		return Hmma090D3Page.class;

	}

	/**
	 * イベントの取得
	 * @throws IOException
	 */
	private void getRinxEvent() throws IOException {

		//イベント取得
		RinxEventDto rinxEventDto = this.hmma090D4Logic.getRinxEventDto(this.getHansokuUserDto().getCompanyCd(), this.eventId);
		if (rinxEventDto != null) {

			//イベントタイトル
			this.eventTitle = rinxEventDto.getEventTitle();
			//イベント開始月
			this.eventYYYYMM = rinxEventDto.getEventStartDate();
			//イベント概要
			this.eventOverview = rinxEventDto.getEventOverview();
			//コメント枠
			this.listComment = rinxEventDto.getListComment();

			//対象データ（1:売上、2:アビリティ、3:新規売上、4:追加売上）
			this.targetDataKbn = rinxEventDto.getTargetDataKbn();
		}

		//イベントで付与するポイント
		this.pointItems = this.hmma090D4Logic.getRinxEventPointDtoList(this.getHansokuUserDto().getCompanyCd(), this.eventId);

		//イベントの対象職種
		if (this.userRoleDtoItems != null) {
			List<RinxEventUserRoleDto> rinxEventUserRoleDtoList = this.hmma090D4Logic.getRinxEventUserRoleDtoList(this.getHansokuUserDto().getCompanyCd(), this.eventId);
			if (rinxEventUserRoleDtoList != null) {
				for (RinxEventUserRoleDto rinxEventUserRoleDto : rinxEventUserRoleDtoList) {
					for (UserRoleDto userRoleDto : this.userRoleDtoItems) {
						if (rinxEventUserRoleDto.getUserRoleCd().equals(userRoleDto.getUserRoleCd())) {
							userRoleDto.setSelectedFlg(true);
							break;
						}
					}
				}
			}
		}

		//イベントに参加するチーム
		this.rinxEventTeamDtoItems = this.hmma090D4Logic.getRinxEventTeamDtoList(this.getHansokuUserDto().getCompanyCd(), this.eventId);

		this.tempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();

		//画像をテンポラリフォルダへ移動し、画像srcをテンポラリフォルダに変更
		if (!GrStr.isBlank(rinxEventDto.getEventBanner())) {
			//画像をテンポラリへ移動
			String tmpFileName = this.hmma090D4Logic.imageToTemp(this.getHansokuUserDto().getCompanyCd(), this.eventId, this.tempDir, rinxEventDto.getEventBanner());
			this.roEyeCatchingImgUrl = this.hmma090D4Logic.toTempUrl(this.getHansokuUserDto().getCompanyCd(), tmpFileName, this.tempDir);
		}

		//画像をテンポラリフォルダへ移動し、画像srcをテンポラリフォルダに変更
		if (!GrStr.isBlank(rinxEventDto.getListBanner())) {		
			//画像をテンポラリへ移動
			String tmpListFileName = this.hmma090D4Logic.imageToListTemp(this.getHansokuUserDto().getCompanyCd(), this.eventId, this.tempDir, rinxEventDto.getListBanner());
			this.listBannerImgUrl = this.hmma090D4Logic.toListTempUrl(this.getHansokuUserDto().getCompanyCd(), tmpListFileName, this.tempDir);
		}
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * アップロードバナー画像
	 *
	 * @return
	 */
	public String geteyecatchUploadImageSrc() {
		return this.roEyeCatchingImgUrl;
	}

	/**
	 * アップロード一覧用バナー画像
	 *
	 * @return
	 */
	public String getlistBannerUploadImageSrc() {
		return this.listBannerImgUrl;
	}

	/**
	 * 戻る
	 * @return
	 * @throws IOException
	 */
	public Class<?> doBack() throws IOException {

		//テンポラリ画像の削除
		this.hmma090D4Logic.delTempImage(this.hansokuUserDto.getCompanyCd(), this.tempDir);

		return Hmma090D3Page.class;
	}

	/**
	 * チーム削除ボタンオンクリックイベント
	 * @return
	 */
	public String getDoDelEventTeamLinkOnclick() {
		return 	"linkSubmit('includeChildBody:hmma090D4Form:rinxEventTeamDtoItems:" + this.rinxEventTeamDtoIndex + ":doDelEventTeam');";
	}

	/**
	 * 開催月のDisabled制御
	 * @author kakuta
	 * 
	 * @return
	 */
	public boolean getEventYYYYMMDisabled() {
		return this.disabledFlag;
	}

	/**
	 * 対象項目のDisabled制御
	 * @author kakuta
	 * 
	 * @return
	 */
	public boolean getTargetDataKbnDisabled() {
		return this.disabledFlag;
	}

	/**
	 * 対象職種のDisabled制御
	 * @author kakuta
	 * 
	 * @return
	 */
	public boolean getSelectedFlgDisabled() {
		return this.disabledFlag;
	}

	/**
	 * タイトルのDisabled制御
	 * @author kakuta
	 * 
	 * @return
	 */
	public boolean getEventTitleDisabled() {
		return this.disabledFlag;
	}

	/**
	 * 概要のDisabled制御
	 * @author kakuta
	 * 
	 * @return
	 */
	public boolean getEventOverviewDisabled() {
		return this.disabledFlag;
	}

	/**
	 * 付与ポイントのDisabled制御
	 * @author kakuta
	 * 
	 * @return
	 */
	public boolean getPointDisabled() {
		return this.disabledFlag;
	}

	/**
	 * コメント枠のDisabled制御
	 * @author kakuta
	 * 
	 * @return
	 */
	public boolean getListCommentDisabled() {
		return this.disabledFlag;
	}

	/**
	 * 表示制御
	 * @author kakuta
	 * 
	 * @return
	 */
	public boolean isShow() {
		return !this.disabledFlag;
	}

	/**
	 * 新規判定
	 * @author kakuta
	 * 
	 * @return true:新規、false:以外(追加)
	 */
	public boolean isAddMode() {
		if (this.eventId == null) {
			return true;
		}
		return false;
	}
}

