/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma025;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.RfValuesDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.web.hmma.hmma022.Hmma02200Page;
import jp.co.groony.hm.web.hmma.hmma022.Hmma02206Page;
import jp.co.groony.hm.web.hmma.hmma022.Hmma02219Page;
import jp.co.groony.hm.web.hmma.hmma022.Hmma02230Page;
import jp.co.groony.hm.web.hmma.hmma022.Hmma02260Page;
import jp.co.groony.hm.web.hmma.hmma022.Hmma02271Page;
import jp.co.groony.hm.web.hmma.hmma022.Hmma022J1Page;
import jp.co.groony.hm.web.hmma.logic.RfmAnalyzeLogic;
import jp.co.groony.util.GrStr;


/**
 * RFM分析 スーパークラス
 *
 * @author shirokawa
 *
 */
public class Hmma025Page extends HmmaPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 調査範囲表示用
	 */
	@SubapplicationScope
	public String rfMonthlyDisp;

	/**
	 * RF値（F-対象日数）
	 */
	@SubapplicationScope
	public Integer rfvFDays;

	/**
	 * RFMグループ
	 */
	@SubapplicationScope
	public Integer rfgCd;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 分析開始年月日（他サブアプリケーション遷移用）
	 */
	@RedirectScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp analyzeStaRedirect;

	/**
	 * 分析終了年月日（他サブアプリケーション遷移用）
	 */
	@RedirectScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp analyzeEndRedirect;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 分析設定（エリア）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> analyzeTargetAreaItems;
	/**
	 * 分析設定（性別）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> analyzeTargetSexItems;
	/**
	 * 分析設定（担当）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> analyzeTargetTantouItems;
	/**
	 * 分析設定（職業）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> analyzeTargetJobItems;
	/**
	 * 分析設定（年代）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> analyzeTargetGeneItems;

	/**
	 * 選択中分析設定（エリア名）
	 */
	@SubapplicationScope
	public String analyzeTargetArea;
	/**
	 * 選択中配信設定（性別）
	 */
	@SubapplicationScope
	public String analyzeTargetSex;
	/**
	 * 選択中分析設定（担当）
	 */
	@SubapplicationScope
	public String analyzeTargetTantou;
	/**
	 * 選択中分析設定（職業）
	 */
	@SubapplicationScope
	public String analyzeTargetJob;
	/**
	 * 選択中分析設定（年代）
	 */
	@SubapplicationScope
	public String analyzeTargetGene;

/*----------------------------------------------*/
/* 店舗グループ									*/
/*----------------------------------------------*/

	/**
	 * 検索条件店舗グループコード　［詳細（会計）以外］
	 */
	@SubapplicationScope
//	@Required	initializeでチェックつけたからコメントアウト：@shimajiri:2010/11/02
	public String schTenpoGroup;

	/**
	 * 検索条件店舗グループコード　［詳細（会計）以外］バックアップ
	 */
	@SubapplicationScope
	public String schTenpoGroupBackup;

	/**
	 * 権限店舗グループ区分
	 */
	@PageScope
	public String kengenTenpoGroupKbn;

	/**
	 * 選択店舗グループ名
	 */
	@PageScope
	public String selectTenpoGroupName;

	/**
	 * 選択店舗グループ区分
	 */
	@PageScope
	public String selectTenpoGroupKbn;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 分析開始年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp analyzeSta;

	/**
	 * 分析終了年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp analyzeEnd;

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/

	/**
	 * 散布図の男性の点を指定するクラス
	 */
	public static final String CLASS_RFM_DOT_MAN = "rfmDotMan";

	/**
	 * 散布図の女性の点を指定するクラス
	 */
	public static final String CLASS_RFM_DOT_WOMAN = "rfmDotWoman";

	/**
	 * 散布図の性別未設定の点を指定するクラス
	 */
	public static final String CLASS_RFM_DOT_NONE = "rfmDotNone";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 *　店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;

	/**
	 * RFM分析ロジック
	 */
	public RfmAnalyzeLogic rfmAnalyzeLogic;

/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/

	/**
	 * 店舗グループ初期処理
	 * groupFlg:true=グループ単位　false=単独店舗単位
	 */
	protected void initTenpoGroup(boolean groupFlg){

		//店舗グループリスト取得
		List<TenpoGroupDto> tenpoGroupItems =
			this.tenpoGroupLogic.getTenpoGroup(
					this.getHansokuUserDto().getCompanyCd(),	//会社コード
					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
					groupFlg,										//所属権限グループ表示
					groupFlg, 										//権限内店舗グループ表示
					true);										//権限内単独店舗表示

		//リストが存在しなかった場合NULLを設定してリターン
		if(tenpoGroupItems.size() == 0){
			this.schTenpoGroup = null;
			this.selectTenpoGroupName = null;
			this.kengenTenpoGroupKbn = null;
			return;
		}

		//権限店舗グループ区分セット
		this.kengenTenpoGroupKbn = this.tenpoGroupLogic.kengenTnpoGroupDto.getTenpoGroupKbn();

		//初期店舗グループセット
		TenpoGroupDto selTenpoGroupDto = null;
		if( GrStr.isBlank(this.schTenpoGroup)  ){
			//選択店舗グループがNULLの場合、リストの先頭を設定
			selTenpoGroupDto = tenpoGroupItems.get(0);
		}else{
			//選択店舗グループが設定済みの場合、リスト内に選択店舗グループがあるか検索
			for(TenpoGroupDto tenpoGroupDto : tenpoGroupItems){
				if(this.schTenpoGroup.equals(tenpoGroupDto.getTenpoGroupNo().toString())){
					//リスト内に選択店舗グループがある場合、その店舗を設定
					selTenpoGroupDto = tenpoGroupDto;
					break;
				}
			}
			//リスト内に選択店舗グループがない場合、その店舗グループは選択できないため、リストの先頭を設定
			if(selTenpoGroupDto == null)selTenpoGroupDto = tenpoGroupItems.get(0);
		}

		//選択店舗グループNO設定
		this.schTenpoGroup = selTenpoGroupDto.getTenpoGroupNo().toString();

		//選択店舗グループ名設定
		this.selectTenpoGroupName = selTenpoGroupDto.getTenpoGroupName();

		//選択店舗グループ区分設定
		this.selectTenpoGroupKbn = selTenpoGroupDto.getTenpoGroupKbn();

	}

	/**
	 * 店舗グループ名・区分設定処理
	 */
	protected void setTenpoGroupName(){
		//選択店舗グループ名・区分取得
		if( !GrStr.isBlank(this.schTenpoGroup) ){
			TenpoGroupDto selTenpoGroupDto = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup));
			//選択店舗グループ名設定
			this.selectTenpoGroupName = selTenpoGroupDto.getTenpoGroupName();
			//選択店舗グループ区分設定
			this.selectTenpoGroupKbn = selTenpoGroupDto.getTenpoGroupKbn();
		}

	}

	/**
	 * RF値DTO取得
	 * @return
	 */
	protected RfValuesDto getRfvDto(){
		String rfMonthly;

		//対象日数から各調査範囲を選択状態にする
		switch(this.rfvFDays){
		case 30://1ヵ月
			rfMonthly = "1";
			break;
		case 90://3ヵ月
			rfMonthly = "3";
			break;
		case 180://6ヵ月
			rfMonthly = "6";
			break;
		case 360://1年
			rfMonthly = "12";
			break;
		case 720://2年
			rfMonthly = "24";
			break;
		default:
			//対象日数が想定外の場合1ヵ月を選択状態にする
			rfMonthly = "1";
		}

		return this.rfmAnalyzeLogic.setTempRfValues(rfMonthly,new RfValuesDto());
	}

	/**
	 * 営業分析TOPページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="analyzeStaRedirect,analyzeEndRedirect")
	public Class doHmma02200() {

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02200Page.class;
	}

	/**
	 * [購入動向分析]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class doHmma02219() {

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02219Page.class;
	}

	/**
	 * [RFM分析]ページ遷移
	 * @return
	 */
	public Class doHmma02500() {

		return Hmma02500Page.class;
	}

	/**
	 * [再来店分析]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class doHmma02206() {

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02206Page.class;
	}

	/**
	 * [アフターフォロー分析]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class doHmma02230() {

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02230Page.class;
	}

	/**
	 * [初診率・継続率分析]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class doHmma022J1() {

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma022J1Page.class;

	}

	/**
	 * [リピート率集計]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class doHmma02271() {

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02271Page.class;

	}

	/**
	 * RF値（F-対象日数）設定
	 * @author kakuta
	 *
	 */
	protected void setRfvFDays() {
		//RF値・現在設定取得
		RfValuesDto rfvDto = this.rfmAnalyzeLogic.selectRFValues(this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup));

		if(rfvDto != null){
			//RF値（F-対象日数）設定
			this.rfvFDays = rfvDto.getRfvFDays();
		}else{
			//RF値が存在しない場合、1か月(30)を設定する
			this.rfvFDays = 30;
		}
	}

	/**
	 * 継続率表－日別への遷移
	 * @return
	 */
	public Class doHmma02260() {
		return Hmma02260Page.class;
	}

	/**
	 * 店舗グループ対応
	 * @return
	 */
	public boolean isTenpoGroupSupport(Integer companyCd) {
		String param = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.PARAM_HMMA025_TENPO_GROUP_SUPPORT);
		return HmConst.PARAM_ON.equals(param);
	}
}
