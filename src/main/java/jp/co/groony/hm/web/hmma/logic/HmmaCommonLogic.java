/**
 *
 */
package jp.co.groony.hm.web.hmma.logic;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Timestamp;

import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletResponse;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.UserServicePartDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;

/**
 * Hmma共通ロジック
 * @author Administrator
 *
 */
public class HmmaCommonLogic {

	/**
	 * Hm共通ロジック
	 */
	public HmCommonLogic hmCommonLogic;
	/**
	 * ユーザ個別使用サービス権限テーブルDAO
	 */
	public UserServicePartDao userServicePartDao;
	/**
	 * 会社テーブルDAO
	 */
	public CompanyDao companyDao;

	/**
	 * 利用会社DAO
	 */
	public KounyuServiceDao kounyuServiceDao;


	/**
	 * 権限取得
	 * @author
	 * @param
	 * 	hansokuUserDto : ユーザ情報
	 *  pageId : 画面ID
	 *  itemId : 画面アイテムID(画面そのものの権限を判断する場合はnullを渡す)
	 * @return
	 *  true  : 権限あり
	 *  false : 権限なし
	 */
	public boolean isHaveAuthority(final HansokuUserDto hansokuUserDto, final String pageId, final String itemId) {

		int cnt =
			this.userServicePartDao.selectCntPageItemAuthority(
					hansokuUserDto.getHaUserId(),
					hansokuUserDto.getCompanyCd(),
					pageId,
					itemId );

		return cnt > 0 ? true : false;
	}

	/**
	 * ファイル参照／ダウンロード処理
	 * @param
	 *	response	：SeasarによりDIされたインスタンスを指定。自分でnewしたインスタンスは不可。
	 *　facesContext：SeasarによりDIされたインスタンスを指定。自分でnewしたインスタンスは不可。
	 * 	filePath	：ファイル名を含む物理パス
	 *
	 * 【特記事項】----------------
	 * ①この関数を呼び出す画面にdoOnceXXX()がある場合、かならず2重サブミットエラーになります。
	 * 　doOnceをやめるか、以下のページを参考にして対処して下さい。
	 * 　http://ml.seasar.org/archives/seasar-user/2008-May/014509.html
	 * ②本関数内でレスポンス完了指示をしているため、prerender()、ダイナミックプロパティ等の描画処理はコールされなくなります。
	 * ③日本語ファイル名の場合、参照／ダウンロード時のファイル名は"yyMMddHHmmssSSS"となります。
	 * ------------------------
	 * @throws IOException
	 */
	public void refDownloadFile( HttpServletResponse response, FacesContext facesContext, final String filePath ) throws IOException {

		//参照／ダウンロード時のファイル名生成
		String tmpFileName = "";
		if(!GrFile.invalidName(GrFile.getFileName(filePath))){
			tmpFileName = GrFile.getFileName( filePath );
		}else{
			tmpFileName = GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "." + GrFile.getExtention( filePath );
		}

		//ファイルオブジェクト生成
		final File file = new File(filePath);
		// コンテンツタイプを"application/octet-stream"に設定
		// 09/12/01 ootsubo
		// "application/octet-stream"だとsafariはファイルの種類を判断できず、勝手に拡張子を付けてしまう。
//		this.response.setContentType( "application/octet-stream" );
		response.setContentType( "binary/octet-stream" );
		response.setHeader("content-disposition", "attachment; filename=\""
				+ tmpFileName + "\"");
		OutputStream os = null;
		try {
			os = response.getOutputStream();
			os.write(FileUtil.getBytes(file));
		} catch (IOException e) {
			Throwable cause = e.getCause();
			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			} else {
//				System.out.println("user cancelled....");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		facesContext.responseComplete();
	}


	/**
	 * パスワード有効期限が切れているかどうか
	 * @return
	 * 	true : 切れている
	 */
	public boolean isPassValidError(final HansokuUserDto hansokuUserDto){

		//管理者ユーザのパスワードは常に無期限
		if(HmConst.USER_ROLE_ADMIN.equals(hansokuUserDto.getRoleKbn())
				&& true == hansokuUserDto.isHaAdminUserFlg() ) {
			return false;
		}
		//[無期限]設定の場合はfalse
		CompanyDto coDto = this.companyDao.selectById(hansokuUserDto.getCompanyCd());
		if(HmConst.PV_PERIODKBN_NO.equals(coDto.getCoPassvalidPeriodKbn())){
			return false;
		}

		//該当ユーザの有効期限を計算
		Integer validDays = new Integer(coDto.getCoPassvalidDays());
		Timestamp validTimestamp = GrDate.rdownTimestamp(GrDate.addDate(hansokuUserDto.getHaPassUpdDate(), validDays.intValue()-1), "HOUR"); 	//時間以下を切り捨て

		//現在日時を取得（時間以下を切り捨て）
		Timestamp sysTimestamp = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "HOUR");

		//有効期限日を過ぎているか
		if(sysTimestamp.after(validTimestamp)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * パスワード有効期限までの日数を取得
	 * @return
	 */
	public Integer isPassValidWarning( final HansokuUserDto hansokuUserDto ) {

		//　一般ユーザでパスワード有効期限区分=「強制」の場合、パスワード有効期限をチェックする
		CompanyDto companyDto =
			this.companyDao.selectById( hansokuUserDto.getCompanyCd() );
		if( false == HmConst.PV_PERIODKBN_NO.equals( companyDto.getCoPassvalidPeriodKbn() ) ) {

			// 該当ユーザの有効期限を計算
			Integer validDays =
				new Integer( companyDto.getCoPassvalidDays() );

			// 時間以下を切り捨て
			Timestamp validTimestamp =
				GrDate.rdownTimestamp( GrDate.addDate(hansokuUserDto.getHaPassUpdDate(), validDays.intValue()-1 ), "HOUR" );
			// 現在日時を取得（時間以下を切り捨て）
			Timestamp sysTimestamp = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "HOUR");

			// 有効期限日までの日数を取得
			return GrDate.getBetweenDaysTS( sysTimestamp, validTimestamp );
		}

		return null;
	}

	/**
	 * ユーザ個別使用サービス権限を取得
	 * ユーザID、会社コード、サービスコード、サービス権限コードから権限の可否を取得
	 * true : 権限あり
	 * false : 権限なし
	 * @param haUserId
	 * @param companyCd
	 * @param serviceCd
	 * @param funcCd
	 * @return
	 */
	public boolean isUserServicePart(String haUserId, Integer companyCd,String serviceCd, String funcCd){
		if(this.userServicePartDao.selectById(haUserId, companyCd, serviceCd, funcCd) != null){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * サービス購入判断
	 * @param
	 * @return
	 */
	public boolean isOwn(final Integer companyCd, String srvCd){

		KounyuServiceDto dto = this.kounyuServiceDao.selectById(companyCd, srvCd);

		if (dto == null) {
			return false;
		} else {
			return true;
		}
	}


}
