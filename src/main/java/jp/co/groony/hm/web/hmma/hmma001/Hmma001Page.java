/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma001;



import java.io.IOException;
import java.util.List;

import javax.faces.context.FacesContext;

import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.HaUserDataTransitionDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.HmHaUserGroupLogic;
import jp.co.groony.hm.logic.HmHansokuUserLogic;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.web.hmma.hmma002.Hmma00200Page;
import jp.co.groony.hm.web.hmma.hmma002.Hmma00221Page;
import jp.co.groony.hm.web.hmma.hmma003.Hmma00300Page;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * ユーザ管理機能　スーパークラス
 * @author ootsubo
 *
 */
public abstract class Hmma001Page extends HmmaPage{
/*----------------------------------------------*/
/* 定数
/*----------------------------------------------*/
	/**
	 * 権限　改行する数
	 */
	protected static final int FUNC_BR_ITEM_CNT = 5;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * FacesContext
	 */
	public transient FacesContext facesContext;

	/**
	 * 販促ユーザに関する共通ロジック
	 */
	public transient HmHansokuUserLogic hmHansokuUserLogic;

	/**
	 * 販促ユーザグループに関する共通ロジック
	 */
	public transient HmHaUserGroupLogic hmHaUserGroupLogic;

	/**
	 * ユーザ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00100;
	/**
	 * ユーザ一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00100;
	/**
	 * ユーザ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit00100;

	/**
	 * ユーザグループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00106;
	/**
	 * ユーザグループ一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00106;
	/**
	 * ユーザグループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit00106;

	/**
	 * ユーザグループ一覧画面のユーザ一覧リスト
	 */
	@SubapplicationScope
	public List<HansokuUserDto> haUserItems;

	/**
	 *　店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;

	/**
	 *　店舗グループDAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 *　店舗グループマッピングDAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;

	/**
	 * 店舗グループ一覧画面の店舗グループ一覧リスト
	 */
	@SubapplicationScope
	public List<TenpoGroupDto> tenpoGroupItems;

/*----------------------------------------------*/
/* 一覧(00100)検索条件							*/
/*----------------------------------------------*/
	/**
	 * ユーザ名
	 */
	@SubapplicationScope
	public String haUserNameSearch;

	/**
	 * ユーザグループコード
	 */
	@SubapplicationScope
	public String haUserGrpCdSerach;

	/**
	 * 役割
	 */
	@SubapplicationScope
	public String roleKbnSearch;

	/**
	 * 店舗グループ
	 */
	@SubapplicationScope
	public Integer tenpoGroupNoSearch;

	/**
	 * フィード投稿閲覧範囲（検索条件）
	 */
	@SubapplicationScope
	public Integer rinxFeedRenpoGroupNoSearch;
	
	/**
	 * 幹部フラグ（検索条件）
	 */
	@SubapplicationScope
	public Boolean executiveFlgSearch;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * ユーザ登録・編集への遷移
	 * @return
	 */
	public Class doFinishHmma00100() {
		return Hmma00100Page.class;
	}

	/**
	 * 各種設定画面への遷移
	 * @return
	 */
	public Class doFinishHmma00200() {
		return Hmma00200Page.class;
	}

	/**
	 * 表示の設定画面遷移への処理
	 * @return
	 */
	public Class doFinishHmma00300() {
		return Hmma00300Page.class;
	}

	/**
	 * 自社情報の編集画面への遷移
	 * @return
	 */
	public Class doFinishHmma00221() {
		return Hmma00221Page.class;
	}

	/**
	 * インポート／エクスポート進捗状況取得
	 * ※Ajax関数
	 * @throws IOException
	 */
	public HaUserDataTransitionDto ajaxGetProgress() throws IOException{

		HaUserDataTransitionDto dto = this.hmHansokuUserLogic.selectHaUSerDataTransition( this.getHansokuUserDto().getCompanyCd() );

		return dto;
	}
}
