/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn004;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PosTermDao;
import jp.co.groony.hm.dto.PosTermDto;
import jp.co.groony.hm.web.hmmn.HmmnPage;

/**
 * POSレジ情報一覧
 * @author kakuta
 */
public class Hmmn00403Page extends HmmnPage{


/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;
	/**
	 * 会社名
	 */
	@PageScope
	public String coSyaMei;
	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;
	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;
	/**
	 * 端末ID
	 */
	@PageScope
	public String potTermId;
	/**
	 * 端末バージョン
	 */
	@PageScope
	public String termVersion;
	/**
	 * OSバージョン
	 */
	@PageScope
	public String termOsVersion;
	/**
	 * テーブル名
	 */
	@PageScope
	public String tableName;
	/**
	 * 同期日時(開始)
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm:ss")
	public Timestamp syncKeyDateStart;
	/**
	 * 同期日時(終了)
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm:ss")
	public Timestamp syncKeyDateEnd;
	/**
	 * 同期データ件数
	 */
	@PageScope
	public Integer syncDataCount;
	/**
	 * POS同期(下り)制御更新日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm:ss")
	public Timestamp psdmUpdDate;
	/**
	 * 端末バージョンチェックフラグ(ture:有効、false:無効)
	 */
	@PageScope
	public boolean termVersionCheckFlag;
	/**
	 * OSバージョンチェックフラグ(ture:有効、false:無効)
	 */
	@PageScope
	public boolean osVersionCheckFlag;
	/**
	 * 未同期チェックフラグ(ture:有効、false:無効)
	 */
	@PageScope
	public boolean syncDateCheckFlag;
	/**
	 * テストモードフラグ(ture:有効、false:無効)
	 */
	@PageScope
	public boolean testModeFlag;
	/**
	 * 外部予約利用(true:利用あり、false:利用なし)
	 */
	@PageScope
	public boolean usingHpbReservationImportMail;

	/**
	 * POSレジ情報一覧Index
	 */
	public int ptIndex;
	/**
	 * POSレジ情報一覧リスト
	 */
	@PageScope
	public List<PosTermDto> ptItems;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient PosTermDao posTermDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class<?> initialize() {

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//POSレジ情報一覧取得
		this.ptItems = this.posTermDao.selectPosSyncDownManagement();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

    /**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getCpmRowStyleClass() {
		return (ptIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_WHITE;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMN_LAYOUT_HTML;
	}

	/**
	 * 更新
	 *
	 * @return
	 */
	public Class<?> doUpdate() {
		PosTermDto ptDto = this.ptItems.get(ptIndex);
		PosTermDto posTermDto = this.posTermDao.selectById(ptDto.getCompanyCd(), ptDto.getOfficeCd(), ptDto.getPotTermId());
		posTermDto.setTermVersionCheckFlag(ptDto.isTermVersionCheckFlag());
		posTermDto.setOsVersionCheckFlag(ptDto.isOsVersionCheckFlag());
		posTermDto.setSyncDateCheckFlag(ptDto.isSyncDateCheckFlag());
		posTermDto.setTestModeFlag(ptDto.isTestModeFlag());
		posTermDto.setUsingHpbReservationImportMail(ptDto.getUsingHpbReservationImportMail());
		int cnt = this.posTermDao.update(posTermDto);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0002", olist.toArray());
		return null;
	}
}
