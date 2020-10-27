/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma007;



import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.web.hmma.hmma004.Hmma00400Page;
import jp.co.groony.hm.web.hmma.hmma004.Hmma00405Page;
import jp.co.groony.hm.web.hmma.hmma004.Hmma00412Page;
import jp.co.groony.hm.web.hmma.hmma004.Hmma00460Page;
import jp.co.groony.hm.web.hmma.hmma005.Hmma00500Page;
import jp.co.groony.hm.web.hmma.hmma005.Hmma00523Page;
import jp.co.groony.hm.web.hmma.hmma005.Hmma00554IfPage;
import jp.co.groony.hm.web.hmma.hmma005.Hmma00557Page;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ページクラスの機能階層スーパークラス
 * [メルマガテンプレート機能]
 * @author T.Anzawa
 *
 */
public abstract class Hmma007Page extends HmmaPage{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 存在チェック用のテンプレート名（ajaxパラメータ）
	 */
	@PageScope
	public String chkMgtName;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * テンプレート一覧画面のテンプレート名【検索キー】
	 */
	@SubapplicationScope
	public String schMgtName;
	/**
	 * テンプレート一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00700;
	/**
	 * テンプレート一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00700;
	/**
	 * テンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00700;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * サブメニューのメルマガ管理リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00400999AuthFlg;
	/**
	 * サブメニューのメルマガ配信リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00500999AuthFlg;
	/**
	 * サブメニューのメルマガ作成リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00507999AuthFlg;
	/**
	 * サブメニューの購読フォーム管理リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00600999AuthFlg;
	/**
	 * 読者グループ作成リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00405999AuthFlg;

	/**
	 * ステップメール作成リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00557999AuthFlg;

/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/
	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * メルマガテンプレート名存在チェック
	 * @return
	 * 		true  : 同一のテンプレート名あり
	 * 		false : 同一のテンプレート名なし
	 */
	public boolean ajaxChkMgtName(){

		if(null == this.chkMgtName) throw new SRuntimeException("Eapp0001");

		//存在チェック
		boolean ret = this.mailMagazineLogic.chkMgtName(this.hansokuUserDto.getCompanyCd(), this.chkMgtName);
		return ret;
	}

	/**
	 * テンプレート一覧画面遷移処理（サブメニュー）
	 * @return
	 */
	public Class<?> doFinishHmma00700() {

		return Hmma00700Page.class;
	}

	/**
	 * メルマガ一覧画面遷移処理（サブメニュー）
	 * @return
	 */
	public Class<?> doFinishHmma00400() {

		return Hmma00400Page.class;
	}
	/**
	 * 配信メルマガ一覧画面遷移処理（サブメニュー）
	 * @return
	 */
	public Class<?> doFinishHmma00500() {

		return Hmma00500Page.class;
	}
	/**
	 * ステップメール一覧画面遷移処理（サブメニュー）
	 * @return
	 */
	public Class<?> doFinishHmma00557() {

		return Hmma00557Page.class;
	}
	/**
	 * 購読フォーム作成画面遷移処理（サブメニュー）
	 * @return
	 */
	public Class<?> doHmma00600() {

		return Hmma00460Page.class;
	}

	/**
	 * 読者登録フォーム画面遷移
	 * @return
	 */
	public Class<?> doHmma00405() {

		return Hmma00405Page.class;
	}

	/**
	 * クーポンテンプレート管理画面遷移
	 * @return
	 */
	public Class<?> doFinishHmma00412() {

		return Hmma00412Page.class;
	}

	/**
	 * 新規登録画面遷移（ウイザード版）
	 * @return
	 */
	public Class<?> doFinishHmma00554If() throws IOException {

		//メルマガ登録画面の共通初期処理
		mailMagazineLogic.regMailMagazineInit(hansokuUserDto.getCompanyCd(), hansokuUserDto.getHaUserId(), this.request.getRequestedSessionId(), this.hmProp);

		return Hmma00554IfPage.class;
	}

	/**
	 * 一意の添付ファイル名を返す
	 * ※ファイル名が重複した場合は末尾に連番を振る
	 * @param fileName
	 * @return
	 */
	protected String getAttachFileName( final String fileName, final List<String> attachFileNameList )
	throws IOException {

		String extNew = GrFile.getExtention( fileName );
		String noExtNameNew = GrFile.getNoExtencionFileName( fileName );

		Integer max = null;
		for( String oldFileName : attachFileNameList ) {

			String extOld = GrFile.getExtention( oldFileName );
			String noExtNameOld = GrFile.getNoExtencionFileName( oldFileName );

			if( -1 < noExtNameOld.indexOf( noExtNameNew )
					&& extNew.equals( extOld ) ) {

				String numStr =
					noExtNameOld.substring( noExtNameNew.length() );

				if( GrStr.isBlank( numStr ) ) {
					max = 0;
					continue;
				}

				// 末尾の文字が数値以外の場合は、無視する。
				// (マイナスや少数以下も無視)
				if( true == GrStr.isMatchRegularExpression( numStr, "^[0-9]+$" ) ) {

					if( null == max || max < Integer.valueOf( numStr ) ) {
						max = Integer.valueOf( numStr );
					}
				}
			}
		}

		if( null != max ) {
			max++;
			String retName = noExtNameNew + max.toString() + "." + extNew;
			return retName;
		} else {
			return fileName;
		}
	}

	/**
	 * 添付ファイルダウンロード処理
	 * @throws IOException
	 */
	protected void dlAttachFile( final String fileName, final String attachFilePath ) throws IOException {

		this.dlFile( fileName, attachFilePath );
	}

	/**
	 * 署名一覧画面遷移
	 * @return
	 */
	public Class<?> doFinishHmma00523() {

		return Hmma00523Page.class;
	}

	/**
	 * POS契約有り
	 *
	 * @return
	 */
	public boolean isContractPos() {

		return mailMagazineLogic.isPosUse(hansokuUserDto.getCompanyCd());
	}

	/**
	 * 指定された販促ユーザーが全店所属かどうかを確認する
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザＩＤ
	 * @return 指定された販促ユーザーが全店所属であれば true
	 */
	protected boolean isAllTenpoUser(Integer companyCd, String haUserId) {return "0".equals(this.tenpoGroupDao.selectSyozokuTenpoGroup(companyCd, haUserId).getTenpoGroupKbn());}
}
