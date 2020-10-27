/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import javax.faces.context.FacesContext;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmDynamicResponse;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;


/**
 * 動的レスポンス処理
 * @author ootsubo
 *
 */
public class Hmma00112Page extends Hmma001Page {
	
/*----------------------------------------------*/
/* 保持変数										*/
/*----------------------------------------------*/
	/**
	 * ユーザグループ名
	 */
	@SubapplicationScope
	public String haUserGrpName;
	
	/**
	 * 名前
	 */
	@SubapplicationScope
	public String haUserName;

	/**
	 * ユーザID
	 */
	@SubapplicationScope
	public String haUserId;
	
	/**
	 * ユーザID（編集前）
	 */
	@SubapplicationScope
	public String haUserIdOld;

	/**
	 * パスワード
	 */
	@SubapplicationScope
	public String haPass;

	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	public String haUserMail;

	/**
	 * 備考
	 */
	@SubapplicationScope
	public String haUserBikou;
	
	// 販促ユーザテーブルDTO保持項目
	/**
	 * 会社コード
	 */
	@SubapplicationScope
	public Integer companyCd;
	/**
	 * ユーザ画像ファイル名
	 */
	@SubapplicationScope
	public String haUserImage;
	/**
	 * ユーザ画像有無
	 */
	@SubapplicationScope
	public boolean haUserImgFlg;
	/**
	 * ユーザ画像URL
	 */
	@SubapplicationScope
	public String haUserImgUrl;
	/**
	 * 権限区分
	 */
	@SubapplicationScope
	public String roleKbn;
	/**
	 * 最初に表示するアプリコード
	 */
	@SubapplicationScope
	public String initServiceCd;
	/**
	 * 最初に表示する画面ID
	 */
	@SubapplicationScope
	public String initPartId;
	/**
	 * 最初に表示するジョイントメールアプリ番号
	 */
	@SubapplicationScope
	public Integer initMailApp;
	/**
	 * 最初に表示するジョイントメールフォルダ番号
	 */
	@SubapplicationScope
	public Integer initMailFolder;
	/**
	 * 最初に表示する顧客用途
	 */
	@SubapplicationScope
	public String initKokyakuYoutoKbn;
	/**
	 * ユーザグループコード
	 */
	@SubapplicationScope
	public Integer haUserGrpCd;
	/**
	 * 登録ユーザ
	 */
	@SubapplicationScope
	public String regUser;
	/**
	 * 登録日付
	 */
	@SubapplicationScope
	public Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	@SubapplicationScope
	public String updUser;
	/**
	 * 更新日付
	 */
	@SubapplicationScope
	public Timestamp timestamp;
	/**
	 * パスワード変更日時
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分")
	public Timestamp haPassUpdDate;
	/**
	 * パスワード有効期限日時
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy年MM月dd日")
	public Timestamp haPassValidDate;
	
	/**
	 * １会社につき一人のみの管理者を示すフラグ
	 */
	@SubapplicationScope
	public boolean haAdminUserFlg;
	
	/**
	 * ユーザグループリスト
	 */
	@SubapplicationScope
	public List<FormListDto> haUserGrpCdItems;

	/**
	 * 現パスワード
	 */
	@SubapplicationScope
	public String oldPassword;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 出力するデータ種別
	 * １：テキスト
	 * ２：画像
	 */
	@PageScope
	public String printType;
	
	/**
	 * 出力元データのパス
	 */
	@PageScope
	public String dataPath;
	
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws IOException {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		HmDynamicResponse hmDynamicResponse = new HmDynamicResponse();
		hmDynamicResponse.setHmProp( this.hmProp );
		hmDynamicResponse.setRequest( this.request );
		hmDynamicResponse.setResponse( this.response );
		
		if( HmConst.PRINT_TYPE_ASCII.equals( printType ) ) {
			hmDynamicResponse.outAsciiData( this.dataPath );
		} else {
			hmDynamicResponse.outBinaryData( this.dataPath );
		}
		
		// レスポンス出力が完了したことを通知する
		final FacesContext context = FacesContext.getCurrentInstance();
		context.responseComplete();
		
		return null;
	}
}
