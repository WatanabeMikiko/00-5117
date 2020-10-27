/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma030;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.NewsLetterDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * POSポータル　スーパークラス
 * @author shirokawa
 *
 */
public abstract class Hmma030Page extends HmmaPage{

/*----------------------------------------------*/
/* 店舗グループ									*/
/*----------------------------------------------*/
	
	/**
	 * 検索条件店舗グループコード　［詳細（会計）以外］
	 */
	@SubapplicationScope
	@Required
	public String schTenpoGroup;
	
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
	 * 次画面のページID
	 * ※必須
	 */
	@SubapplicationScope
	public String nextPage;
	
	/**
	 * 次画面の検索条件店舗グループコード　［詳細（会計）以外］
	 */
	@SubapplicationScope
	public String nextSchTenpoGroup;
	
	/**
	 * 次画面の選択した日付
	 *   →予約確認
	 */
	@SubapplicationScope
	public Timestamp nextOpenDate;
	
	/**
	 * 次画面の基準日
	 *   →売上管理の各画面（日単位の画面）
	 */
	@SubapplicationScope
	public Date nextKijyunDate;
	
	/**
	 * 次画面の年(基準年)
	 *   →売上管理の各画面（月単位の画面）
	 */
	@SubapplicationScope
	public Integer nextYear;
	
	/**
	 * 次画面の月(基準月)
	 *   →売上管理の各画面（月単位の画面）
	 */
	@SubapplicationScope
	public Integer nextMonth;
	
	/**
	 * 次画面の会計期間(基準会計期間)
	 *   →売上管理の各画面（会計期間単位の画面）
	 */
	@SubapplicationScope
	public Integer nextAccountingPeriod;
	
	/**
	 * 次画面の開始日（基準日(start)）
	 *   →売上管理の各画面（曜日別・時間帯別の画面）
	 */
	@SubapplicationScope
	public Date nextKijyunDateStart;
	
	/**
	 * 次画面の終了日（基準日(end)）
	 *   →売上管理の各画面（曜日別・時間帯別の画面）
	 */
	@SubapplicationScope
	public Date nextKijyunDateEnd;
	
	/**
	 * 次画面の店舗グループ単位表示フラグ
	 *   →店舗別予算実績
	 */
	@SubapplicationScope
	public boolean nextGroupFlg;
	
	/**
	 * 次画面の分析開始年月日
	 *   →営業分析の各画面
	 */
	@SubapplicationScope
	public Timestamp nextAnalyzeSta;

	/**
	 * 次画面の分析終了年月日
	 *   →営業分析の各画面
	 */
	@SubapplicationScope
	public Timestamp nextAnalyzeEnd;
	
	/**
	 * 次画面のRFMグループ
	 *   →ニュースレターの各画面
	 */
	@SubapplicationScope
	public Integer nextRfgCd;
	
	/**
	 * 次画面のニュースレター
	 *   →ニュースレターの詳細画面
	 */
	@SubapplicationScope
	public NewsLetterDto nextNlDto;
	
/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	/**
	 *　店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;
	
	/**
	 * 会計別売上（日別）画面ID
	 */
	protected static final String HMMA02105 = "hmma02105";
	/**
	 * 会計別売上（時間帯別）画面ID
	 */
	protected static final String HMMA02103 = "hmma02103";
	
	/**
	 * 会計別別予算実績（日別）画面ID
	 */
	protected static final String HMMA02180 = "hmma02180";
	/**
	 * 商品別売上（日別）画面ID
	 */
	protected static final String HMMA02115 = "hmma02115";
	
	/**
	 * 店舗別予算実績（月別）画面ID
	 */
	protected static final String HMMA021A1 = "hmma021A1";
	/**
	 * 担当別予算実績（日別）画面ID
	 */
	protected static final String HMMA02182 = "hmma02182";
	
	/**
	 * ニュースレター詳細画面ID
	 */
	protected static final String HMMA02611 = "hmma02611";
	/**
	 * ニュースレター編集画面ID
	 */
	protected static final String HMMA02609 = "hmma02609";
	
	/**
	 * 予約管理画面ID
	 */
	protected static final String HMMA02800 = "hmma02800";
	
	/**
	 * 売上管理メニュー画面ID
	 */
	protected static final String HMMA02100 = "hmma02100";
	/**
	 * 会計別売上（月別）画面ID
	 */
	protected static final String HMMA02107 = "hmma02107";
	/**
	 * 担当者別売上（日別）画面ID
	 */
	protected static final String HMMA02125 = "hmma02125";
	/**
	 * 目標管理画面ID
	 */
	protected static final String HMMA02700 = "hmma02700";
	/**
	 * 営業分析メニュー画面ID
	 */
	protected static final String HMMA02200 = "hmma02200";
	/**
	 * 売上動向分析画面ID
	 */
	protected static final String HMMA02219 = "hmma02219";
	/**
	 * RF分析画面ID
	 */
	protected static final String HMMA02500 = "hmma02500";
	/**
	 * 再来店分析画面ID
	 */
	protected static final String HMMA02206 = "hmma02206";
	/**
	 * レコメンド分析画面ID
	 */
	protected static final String HMMA02203 = "hmma02203";
	/**
	 * 商品一覧画面ID
	 */
	protected static final String HMMA02400 = "hmma02400";
	/**
	 * 商品追加画面ID
	 */
	protected static final String HMMA02401 = "hmma02401";
	/**
	 * 商品グループ画面ID
	 */
	protected static final String HMMA02420 = "hmma02420";
	/**
	 * マスタメンテメニュー画面ID
	 */
	protected static final String HMMA09000 = "hmma09000";
	/**
	 * 営業設定画面ID
	 */
	protected static final String HMMA09033 = "hmma09033";
	/**
	 * 天候設定画面ID
	 */
	protected static final String HMMA09035 = "hmma09035";
	/**
	 * ポイント設定画面ID
	 */
	protected static final String HMMA09044 = "hmma09044";
	/**
	 * 会員募集設定画面ID
	 */
	protected static final String HMMA09049 = "hmma09049";
	
	/**
	 * 会計別売上（曜日別）画面ID
	 */
	protected static final String HMMA02109 = "hmma02109";
	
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
	
}
