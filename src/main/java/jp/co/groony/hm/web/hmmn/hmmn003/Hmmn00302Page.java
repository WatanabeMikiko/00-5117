/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn003;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.TantouEigyouDto;

import org.seasar.teeda.extension.annotation.convert.TextareaSeparatorCharacterConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * @author Administrator
 *
 */
public class Hmmn00302Page extends Hmmn003Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * 担当営業名
	 */
	@SubapplicationScope
	public String taName;
	/**
	 * 役割名
	 */
	@SubapplicationScope
	public String taRoleName;
	/**
	 * 担当営業コード(ログインＩＤ)
	 */
	@SubapplicationScope
	public String taEigyoCd;
	/**
	 * パスワード
	 */
	@SubapplicationScope
	public String taPass;
	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	public String taMail;
	/**
	 * 電話番号(表示用)
	 */
	@PageScope
	public String taTel;
	/**
	 * 携帯番号(表示用)
	 */
	@PageScope
	public String taMTel;
	/**
	 * 郵便番号
	 */
	@PageScope
	public String taPostNo;
	/**
	 * 住所
	 */
	@SubapplicationScope
	public String taAddress;
	/**
	 * 担当営業画像URL
	 */
	@SubapplicationScope
	public String imageUrl;	
	/**
	 * メール受信アプリリスト
	 */
	@PageScope
	public List<String> recMailAppNameItems;
	/**
	 * メール受信アプリ名称
	 */
	@PageScope
	public String recMailAppName;
	/**
	 * 備考
	 */
	@SubapplicationScope
	@TextareaSeparatorCharacterConverter
	public String taBikou;
	/**
	 * 登録日付
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分ss秒")
	public Timestamp regDate;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 役割
	 */
	@SubapplicationScope
	public String taRole;
	/**
	 * 画像ファイル
	 */
	@SubapplicationScope
	public String taImage;
	/**
	 * 電話番号1(市外局番)
	 */
	@SubapplicationScope
	public String taTel1;
	/**
	 * 電話番号2(市内局番)
	 */
	@SubapplicationScope
	public String taTel2;
	/**
	 * 電話番号3(加入者番号)
	 */
	@SubapplicationScope
	public String taTel3;
	/**
	 * 携帯番号1(1から3桁)
	 */
	@SubapplicationScope
	public String taMTel1;
	/**
	 * 携帯番号2(4から7桁)
	 */
	@SubapplicationScope
	public String taMTel2;
	/**
	 * 携帯番号3(8から11桁)
	 */
	@SubapplicationScope
	public String taMTel3;
	/**
	 * 郵便番号1(編集画面用)
	 */
	@SubapplicationScope
	public String taPostNo1;
	/**
	 * 郵便番号2(編集画面用)
	 */
	@SubapplicationScope
	public String taPostNo2;
	/**
	 * 都道府県コード
	 */
	@SubapplicationScope
	public String taAddCd;
	/**
	 * 住所1(編集画面用)
	 */
	@SubapplicationScope
	public String taAddress1;
	/**
	 * 住所2(編集画面用)
	 */
	@SubapplicationScope
	public String taAddress2;
	/**
	 * 住所3(編集画面用)
	 */
	@SubapplicationScope
	public String taAddress3;
	/**
	 * 登録ユーザ
	 */
	@SubapplicationScope
	public String regUser;
	/**
	 * 更新ユーザ
	 */
	@SubapplicationScope
	public String updUser;
	/**
	 * 更新日付
	 */
	@SubapplicationScope
	public Timestamp updDate;	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 画像の有無
	 */
	@SubapplicationScope
	public boolean imageFlg;
	/**
	 * 削除表示
	 */
	@SubapplicationScope
	public boolean delDispFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public Hmmn00302Logic hmmn00302Logic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/		
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_003)
	public Class doHmmn00300() {
		
		//一覧画面に遷移
		return Hmmn00300Page.class;
	}

	/**
	 * 変更画面遷移
	 * @return
	 */
	public Class doHmmn00303() {

		//変更画面に遷移
		return Hmmn00303Page.class;
	}

	/**
	 * @return
	 */
	public Class initialize() throws IOException,Exception{
		//画面入力パラメータチェック
		if(null == this.taEigyoCd) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		
		//担当情報の取得
		TantouEigyouDto dto = this.hmmn00302Logic.imageSelectById(taEigyoCd);
		//メール受信区分名取得
		this.recMailAppNameItems = this.hmmn00302Logic.getTaMailKbnList(taEigyoCd);
		//ページにセット
		this.setPageInfo(dto);
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//レイアウト情報設定
		this.setInfoForLayout();
		
		return null;
	}

	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo(TantouEigyouDto dto){
		
		this.taName = dto.getTaName();
		this.taRoleName = dto.getTaRoleName();
		this.taRole = dto.getTaRole();
		this.taEigyoCd = dto.getTaEigyoCd();
		this.taPass = dto.getTaPass();
		this.taMail = dto.getTaMail();
		this.taTel = dto.getTaTel();
		this.taTel1 = dto.getTaTel1();
		this.taTel2 = dto.getTaTel2();
		this.taTel3 = dto.getTaTel3();
		this.taMTel = dto.getTaMTel();
		this.taMTel1 = dto.getTaMTel1();
		this.taMTel2 = dto.getTaMTel2();
		this.taMTel3 = dto.getTaMTel3();
		this.taPostNo = dto.getTaPostNo();
		this.taAddress = dto.getTaAddress();
		this.taPostNo1 = dto.getTaPostNo1();
		this.taPostNo2 = dto.getTaPostNo2();
		this.taAddCd = dto.getTaAddCd();
		this.taAddress1 = dto.getTaAddress1();
		this.taAddress2 = dto.getTaAddress2();
		this.taAddress3 = dto.getTaAddress3();
		this.taImage = dto.getTaImage();
		this.taBikou = dto.getTaBikou();
		this.regUser = dto.getRegUser();
		this.regDate = dto.getRegDate();
		this.updUser = dto.getUpdUser();
		this.updDate = dto.getTimestamp();
		if(null != dto.getImageUrl()){
			this.imageUrl = dto.getImageUrl() + "?newwindow=true";
		}
		this.imageFlg = dto.isImageFlg();
		this.delDispFlg = dto.isDelDispFlg();
	}
	
	/**
	 * 画像URL[ダイナミックプロパティ]
	 * @return
	 */
	public String getImageUrlHref(){
		return this.imageUrl;
	}
	
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMN_LAYOUT_HTML;
	}
}
