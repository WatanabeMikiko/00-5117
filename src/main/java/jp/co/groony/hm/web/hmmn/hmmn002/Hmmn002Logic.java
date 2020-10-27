/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn002;



import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KeiyakuAppFunctionCtrlDao;
import jp.co.groony.hm.dao.KeiyakuExcludeKounyuServiceDao;
import jp.co.groony.hm.dao.KeiyakuHoukokuDao;
import jp.co.groony.hm.dao.KeiyakuOfficeFileSizeLimitDao;
import jp.co.groony.hm.dao.KeiyakuServiceDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dao.MailProFolderDao;
import jp.co.groony.hm.dao.ReceiptMailDao;
import jp.co.groony.hm.dao.ServiceCategoryDao;
import jp.co.groony.hm.dao.ServiceDao;
import jp.co.groony.hm.dao.ServiceMappingDao;
import jp.co.groony.hm.dao.TantouEigyouDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KeiyakuAppFunctionCtrlDto;
import jp.co.groony.hm.dto.KeiyakuExcludeKounyuServiceDto;
import jp.co.groony.hm.dto.KeiyakuHoukokuDto;
import jp.co.groony.hm.dto.KeiyakuServiceDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.dto.ServiceCategoryDto;
import jp.co.groony.hm.dto.ServiceDto;
import jp.co.groony.hm.dto.ServiceMappingDto;
import jp.co.groony.hm.dto.TantouEigyouDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

/**
 * ロジッククラスの機能階層スーパークラス
 * [契約報告]
 * @author ootsubo
 *
 */
public abstract class Hmmn002Logic extends HmmnLogic{

	/**
	 * 契約報告テーブル共通DAO
	 */
	public KeiyakuHoukokuDao keiyakuHoukokuDao;

	/**
	 * 担当営業テーブルDAO
	 */
	public TantouEigyouDao tantouEigyouDao;

	/**
	 * 汎用マスタテーブルDAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 購入アプリサービステーブル共通DAO
	 */
	public KounyuServiceDao kounyuServiceDao;

	/**
	 * 契約アプリサービステーブル共通DAO
	 */
	public KeiyakuServiceDao keiyakuServiceDao;

	/**
	 * アプリサービステーブル共通DAO
	 */
	public ServiceDao serviceDao;

	/**
	 * アプリカテゴリサービステーブル共通DAO
	 */
	public ServiceCategoryDao serviceCategoryDao;

	/**
	 * アプリサービスマッピングテーブル共通DAO
	 */
	public ServiceMappingDao serviceMappingDao;

	/**
	 * 担当営業メール受信区分テーブルDAO
	 */
	public ReceiptMailDao receiptMailDao;

	/**
	 * 顧客DAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 販促ユーザDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * ジョイントメールアプリケーションDAO
	 */
	public MailProAppDao mailProAppDao;

	/**
	 * ジョイントメールアプリケーションDAO
	 */
	public MailProFolderDao mailProFolderDao;

	/**
	 * 会社DAO
	 */
	public CompanyDao companyDao;

	/**
	 * メール送信処理クラス
	 */
	public HmMailSender hmMailSender;

	/**
	 * 除外サービステーブルDAO
	 */
	public KeiyakuExcludeKounyuServiceDao keiyakuExcludeKounyuServiceDao;

	/**
	 * 有効機能テーブルDAO
	 */
	public KeiyakuAppFunctionCtrlDao keiyakuAppFunctionCtrlDao;

	/**
	 * 店舗ファイル容量制限（契約報告）テーブルDAO
	 */
	public KeiyakuOfficeFileSizeLimitDao keiyakuOfficeFileSizeLimitDao;

	/**
	 * 営業担当者名取得
	 *
	 * @return アプリリスト
	 */
	public String getTaEigyoInfo( final String coTaEigyouCd ) {

		TantouEigyouDto tantouEigyouDto =
			this.tantouEigyouDao.selectById( coTaEigyouCd );

		String taName = null;
		if( null != tantouEigyouDto ) {
			taName = tantouEigyouDto.getTaName();
		}

		return taName;
	}

	/**
	 * 汎用マスタアイテム名取得
	 *
	 * @return アプリリスト
	 */
	public String getHanyouItemName( final String hanyouCd, final String itemCd ) {

		// 画面で何も選択されていない場合
		if( GrStr.isBlank( itemCd ) ) {
			return null;
		}

		HanyouMastDto hanyouMastDto =
			this.hanyouMastDao.selectById( hanyouCd, itemCd );

		String itemName = null;
		if( null != hanyouMastDto ) {
			itemName = hanyouMastDto.getItemName();
		}

		return itemName;
	}

	/**
	 * 汎用マスタアイテム名取得
	 *
	 * @return アプリリスト
	 */
	public String getHanyouItemName( final String hanyouCd, final Integer itemCd ) {

		if( null == itemCd ) {
			return null;
		}

		String itemCdStr = itemCd.toString();

		// 画面で何も選択されていない場合
		if( GrStr.isBlank( itemCdStr ) ) {
			return null;
		}

		HanyouMastDto hanyouMastDto =
			this.hanyouMastDao.selectById( hanyouCd, itemCdStr );

		String itemName = null;
		if( null != hanyouMastDto ) {
			itemName = hanyouMastDto.getItemName();
		}

		return itemName;
	}

	/**
	 * 選択されたアプリカテゴリリスト取得
	 *
	 * @return アプリリスト
	 */
	public List<ServiceCategoryDto> getSelectedSrvCatList( final String[] serviceCats ) {

		if( null == serviceCats ) return new ArrayList<ServiceCategoryDto>();

		// 戻り値となるリストのインスタンス生成
		List<ServiceCategoryDto> serviceCatList = new ArrayList<ServiceCategoryDto>();

		for( int i=0; serviceCats.length > i; i++ ) {

			ServiceCategoryDto srvCatDto = this.serviceCategoryDao.selectById( serviceCats[i] );

			if( null != srvCatDto ) {
				serviceCatList.add( srvCatDto );
			}
		}

		return serviceCatList;
	}

	/**
	 * 追加対象アプリケーションリスト取得
	 * （以前の契約がバッチによる追加・解約が未処理の場合、keiyaku_serviceの内容から設定する。）
	 *
	 * @return アプリリスト
	 */
	public List<FormListDto> getAddServiceListByKeiyakuService( final List<KeiyakuServiceDto> khAddList ) {

		if(null == khAddList) return new ArrayList<FormListDto>();

		//フォーム用リスト生成
		List<FormListDto> formList = new ArrayList<FormListDto>();

		List<ServiceCategoryDto> svcList = this.serviceCategoryDao.selectByServiceKbn( HmConst.SERVICE_KBN_APP );

		for (ServiceCategoryDto svcDto : svcList) {

			boolean match = false;

			List<ServiceMappingDto> scmList =
				this.serviceMappingDao.selectByServiceCatCd( svcDto.getServiceCatCd() );

			for( ServiceMappingDto svmDto : scmList ) {

				for (KeiyakuServiceDto ksDto : khAddList) {

					if( true == svmDto.getServiceCd().equals( ksDto.getServiceCd() )
							|| true == HmConst.KEIYAKU_SERVICE_KBN_DEL.equals( ksDto.getKsKbn() )
							) {
						match = true;
					}
				}

				if( match ) break;
			}

			if( false == match ) {

				final FormListDto fldto = new FormListDto(svcDto.getServiceCatName(), svcDto.getServiceCatCd());
				formList.add(fldto);
			}
		}

		return formList;
	}

	/**
	 * 追加対象アプリケーションリスト取得
	 * （以前の契約がバッチによる追加・解約が未処理の場合、keiyaku_serviceの内容から設定する。）
	 * ※追加・解約の際に、以前の契約が追加・解約の場合に呼ばれる。
	 *
	 * @return アプリリスト
	 */
	public List<FormListDto> getAddServiceListByKeiyakuService2
	( final Integer companyCd, final Integer khCd, final List<KeiyakuServiceDto> keiyakuServiceList ) {

		if(null == keiyakuServiceList) return new ArrayList<FormListDto>();

		//フォーム用リスト生成
		List<FormListDto> formList = new ArrayList<FormListDto>();

		List<ServiceCategoryDto> svcList = this.serviceCategoryDao.selectByServiceKbn( HmConst.SERVICE_KBN_APP );

		for (ServiceCategoryDto svcDto : svcList) {

			boolean addFlg = false;

			List<ServiceMappingDto> scmList =
				this.serviceMappingDao.selectByServiceCatCd( svcDto.getServiceCatCd() );

			String serviceKbn = null;
			for( ServiceMappingDto svmDto : scmList ) {

				for (KeiyakuServiceDto ksDto : keiyakuServiceList) {

					if( true == svmDto.getServiceCd().equals( ksDto.getServiceCd() ) ) {
						serviceKbn = ksDto.getKsKbn();
					}
				}

				if( null == serviceKbn ) {

					KeiyakuHoukokuDto khDto =
						this.keiyakuHoukokuDao.selectOldKeiyakuOnCompany( companyCd, khCd );
					if( false == khDto.isKhMonthlyFlg() ) {

						// 一つ前の契約がバッチ未処理の場合

						// そのサービスの最新の契約サービスデータを取得
						KeiyakuServiceDto ksDto =
							this.keiyakuServiceDao.selectLatestKeiyakuOnCompanyService( companyCd, svmDto.getServiceCd() );

						if( null == ksDto ) {

							// 既に購入済みかどうか
							KounyuServiceDto kounyuServiceDto =
								this.kounyuServiceDao.selectById( companyCd, svmDto.getServiceCd() );
							if( null == kounyuServiceDto ) {
								addFlg = true;
							}

						} else if( true == HmConst.KEIYAKU_SERVICE_KBN_ADD.equals( ksDto.getKsKbn() ) ) {
							addFlg = false;
						} else if( true == HmConst.KEIYAKU_SERVICE_KBN_DEL.equals( ksDto.getKsKbn() ) ) {
							addFlg = true;
						}

					} else {

						// 既に購入済みかどうか
						KounyuServiceDto kounyuServiceDto =
							this.kounyuServiceDao.selectById( companyCd, svmDto.getServiceCd() );
						if( null == kounyuServiceDto ) {
							addFlg = true;
						}
					}

				} else if( true == HmConst.KEIYAKU_SERVICE_KBN_ADD.equals( serviceKbn ) ) {
					addFlg = true;
				} else if( true == HmConst.KEIYAKU_SERVICE_KBN_DEL.equals( serviceKbn ) ) {
					addFlg = false;
				}

				if( addFlg ) break;
			}

			if( true == addFlg ) {

				final FormListDto fldto = new FormListDto(svcDto.getServiceCatName(), svcDto.getServiceCatCd());
				formList.add(fldto);
			}
		}

		return formList;
	}

	/**
	 * 追加対象アプリケーションリスト取得
	 * （以前の契約がバッチによる追加・解約が未処理の場合、keiyaku_serviceの内容から設定する。）
	 * ※追加・解約の際に、以前の契約が新規の場合に呼ばれる。
	 *
	 * @return アプリリスト
	 */
	public List<FormListDto> getAddServiceListByKeiyakuService3
	( final Integer companyCd, final Integer khCd, final List<KeiyakuServiceDto> keiyakuServiceList ) {

		if(null == keiyakuServiceList) return new ArrayList<FormListDto>();

		//フォーム用リスト生成
		List<FormListDto> formList = new ArrayList<FormListDto>();

		List<ServiceCategoryDto> svcList = this.serviceCategoryDao.selectByServiceKbn( HmConst.SERVICE_KBN_APP );

		for (ServiceCategoryDto svcDto : svcList) {

			boolean addFlg = false;

			List<ServiceMappingDto> scmList =
				this.serviceMappingDao.selectByServiceCatCd( svcDto.getServiceCatCd() );

			String serviceKbn = null;
			for( ServiceMappingDto svmDto : scmList ) {

				for (KeiyakuServiceDto ksDto : keiyakuServiceList) {

					if( true == svmDto.getServiceCd().equals( ksDto.getServiceCd() ) ) {
						serviceKbn = ksDto.getKsKbn();
					}
				}

				if( null == serviceKbn ) {

					KeiyakuHoukokuDto khDto =
						this.keiyakuHoukokuDao.selectOldKeiyakuOnCompany( companyCd, khCd );
					if( false == khDto.isKhMonthlyFlg() ) {

						// 一つ前の契約がバッチ未処理の場合

						// そのサービスの最新の契約サービスデータを取得
						KeiyakuServiceDto ksDto =
							this.keiyakuServiceDao.selectLatestKeiyakuOnCompanyService(companyCd, svmDto.getServiceCd() );

						if( null == ksDto ) {

							// 既に購入済みかどうか
							KounyuServiceDto kounyuServiceDto =
								this.kounyuServiceDao.selectById( companyCd, svmDto.getServiceCd() );
							if( null == kounyuServiceDto ) {
								addFlg = true;
							}

						} else if( true == HmConst.KEIYAKU_SERVICE_KBN_ADD.equals( ksDto.getKsKbn() ) ) {
							addFlg = false;
						} else if( true == HmConst.KEIYAKU_SERVICE_KBN_DEL.equals( ksDto.getKsKbn() ) ) {
							addFlg = true;
						}

					} else {

						// 既に購入済みかどうか
						KounyuServiceDto kounyuServiceDto =
							this.kounyuServiceDao.selectById( companyCd, svmDto.getServiceCd() );
						if( null == kounyuServiceDto ) {
							addFlg = true;
						}
					}

				} else if( true == HmConst.KEIYAKU_SERVICE_KBN_ADD.equals( serviceKbn ) ) {
					addFlg = false;
				} else if( true == HmConst.KEIYAKU_SERVICE_KBN_DEL.equals( serviceKbn ) ) {
					addFlg = true;
				}

				if( addFlg ) break;
			}

			if( true == addFlg ) {

				final FormListDto fldto = new FormListDto(svcDto.getServiceCatName(), svcDto.getServiceCatCd());
				formList.add(fldto);
			}
		}

		return formList;
	}

	/**
	 * 追加対象アプリケーションリスト取得
	 * （以前の契約がバッチによる追加・解約が処理済みの場合、kounyu_serviceの内容から設定する。）
	 *
	 * @return アプリリスト
	 */
	public List<FormListDto> getAddServiceListByKounyuService( final List<KounyuServiceDto> khAddList ) {

		if(null == khAddList) return new ArrayList<FormListDto>();

		//フォーム用リスト生成
		List<FormListDto> formList = new ArrayList<FormListDto>();

		List<ServiceCategoryDto> svcList = this.serviceCategoryDao.selectByServiceKbn( HmConst.SERVICE_KBN_APP );

		for (ServiceCategoryDto svcDto : svcList) {

			boolean match = false;

			List<ServiceMappingDto> scmList =
				this.serviceMappingDao.selectByServiceCatCd( svcDto.getServiceCatCd() );

			for( ServiceMappingDto svmDto : scmList ) {

				for (KounyuServiceDto ksDto : khAddList) {

					if( svmDto.getServiceCd().equals( ksDto.getServiceCd() ) ) {
						match = true;
					}
				}

				if( match ) break;
			}

			if( false == match ) {

				final FormListDto fldto = new FormListDto(svcDto.getServiceCatName(), svcDto.getServiceCatCd());
				formList.add(fldto);
			}
		}

		return formList;
	}

	/**
	 * 解約対象アプリケーションリスト取得
	 * （以前の契約がバッチによる追加・解約が未処理の場合、keiyaku_serviceの内容から設定する。）
	 *
	 * @return アプリリスト
	 */
	public List<FormListDto> getCancelServiceListByKeiyakuService( final List<KeiyakuServiceDto> kouSrvList ) {

		if(null == kouSrvList) return new ArrayList<FormListDto>();

		//フォーム用リスト生成
		List<FormListDto> formList = new ArrayList<FormListDto>();

		Hashtable<String, String> ht = new Hashtable<String, String>();

		for( KeiyakuServiceDto ksDto : kouSrvList ) {

			String srvCatCd =
				this.serviceMappingDao.selectCategoryByServiceCd( ksDto.getServiceCd() );


			ServiceCategoryDto srvCatDto =
				this.serviceCategoryDao.selectById( srvCatCd );

			if( null == ht.get( srvCatDto.getServiceCatCd() ) ) {

				if( true == HmConst.KEIYAKU_SERVICE_KBN_ADD.equals( ksDto.getKsKbn() ) ) {

					final FormListDto fldto = new FormListDto(srvCatDto.getServiceCatName(), srvCatDto.getServiceCatCd());
					formList.add(fldto);
				}

				ht.put( srvCatDto.getServiceCatCd(), srvCatDto.getServiceCatCd() );
			}
		}

	    return formList;
	}

	/**
	 * 解約対象アプリケーションリスト取得
	 * （以前の契約がバッチによる追加・解約が未処理の場合、keiyaku_serviceの内容から設定する。）
	 * ※追加・解約の際に、以前の契約が追加・解約の場合に呼ばれる。
	 *
	 * @return アプリリスト
	 */
	public List<FormListDto> getCancelServiceListByKeiyakuService2
	( final Integer companyCd, final Integer khCd, final List<KeiyakuServiceDto> keiyakuServiceList ) {

		if(null == keiyakuServiceList) return new ArrayList<FormListDto>();

		//フォーム用リスト生成
		List<FormListDto> formList = new ArrayList<FormListDto>();

		List<ServiceCategoryDto> svcList = this.serviceCategoryDao.selectByServiceKbn( HmConst.SERVICE_KBN_APP );

		for (ServiceCategoryDto svcDto : svcList) {

			boolean addFlg = false;

			List<ServiceMappingDto> scmList =
				this.serviceMappingDao.selectByServiceCatCd( svcDto.getServiceCatCd() );

			String serviceKbn = null;
			for( ServiceMappingDto svmDto : scmList ) {

				for (KeiyakuServiceDto ksDto : keiyakuServiceList) {

					if( true == svmDto.getServiceCd().equals( ksDto.getServiceCd() ) ) {
						serviceKbn = ksDto.getKsKbn();
					}
				}

				if( null == serviceKbn ) {

					KeiyakuHoukokuDto khDto =
						this.keiyakuHoukokuDao.selectOldKeiyakuOnCompany( companyCd, khCd );
					if( false == khDto.isKhMonthlyFlg() ) {

						// 一つ前の契約がバッチ未処理の場合

						// そのサービスの最新の契約サービスデータを取得
						KeiyakuServiceDto ksDto =
							this.keiyakuServiceDao.selectLatestKeiyakuOnCompanyService( companyCd, svmDto.getServiceCd() );

						if( null == ksDto ) {

							// 既に購入済みかどうか
							KounyuServiceDto kounyuServiceDto =
								this.kounyuServiceDao.selectById( companyCd, svmDto.getServiceCd() );
							if( null != kounyuServiceDto ) {
								addFlg = true;
							}

						} else if( true == HmConst.KEIYAKU_SERVICE_KBN_ADD.equals( ksDto.getKsKbn() ) ) {
							addFlg = true;
						} else if( true == HmConst.KEIYAKU_SERVICE_KBN_DEL.equals( ksDto.getKsKbn() ) ) {
							addFlg = false;
						}

					} else {

						// 既に購入済みかどうか
						KounyuServiceDto kounyuServiceDto =
							this.kounyuServiceDao.selectById( companyCd, svmDto.getServiceCd() );
						if( null != kounyuServiceDto ) {
							addFlg = true;
						}
					}

				} else if( true == HmConst.KEIYAKU_SERVICE_KBN_ADD.equals( serviceKbn ) ) {
					addFlg = false;
				} else if( true == HmConst.KEIYAKU_SERVICE_KBN_DEL.equals( serviceKbn ) ) {
					addFlg = true;
				}

				if( addFlg ) break;
			}

			if( true == addFlg ) {

				final FormListDto fldto = new FormListDto(svcDto.getServiceCatName(), svcDto.getServiceCatCd());
				formList.add(fldto);
			}
		}

		return formList;
	}

	/**
	 * 解約対象アプリケーションリスト取得
	 * （以前の契約がバッチによる追加・解約が未処理の場合、keiyaku_serviceの内容から設定する。）
	 * ※追加・解約の際に、以前の契約が新規の場合に呼ばれる。
	 *
	 * @return アプリリスト
	 */
	public List<FormListDto> getCancelServiceListByKeiyakuService3
	( final Integer companyCd, final Integer khCd, final List<KeiyakuServiceDto> keiyakuServiceList ) {

		if(null == keiyakuServiceList) return new ArrayList<FormListDto>();

		//フォーム用リスト生成
		List<FormListDto> formList = new ArrayList<FormListDto>();

		List<ServiceCategoryDto> svcList = this.serviceCategoryDao.selectByServiceKbn( HmConst.SERVICE_KBN_APP );

		for (ServiceCategoryDto svcDto : svcList) {

			boolean addFlg = false;

			List<ServiceMappingDto> scmList =
				this.serviceMappingDao.selectByServiceCatCd( svcDto.getServiceCatCd() );

			String serviceKbn = null;
			for( ServiceMappingDto svmDto : scmList ) {

				for (KeiyakuServiceDto ksDto : keiyakuServiceList) {

					if( true == svmDto.getServiceCd().equals( ksDto.getServiceCd() ) ) {
						serviceKbn = ksDto.getKsKbn();
					}
				}

				if( null == serviceKbn ) {

					KeiyakuHoukokuDto khDto =
						this.keiyakuHoukokuDao.selectOldKeiyakuOnCompany( companyCd, khCd );
					if( false == khDto.isKhMonthlyFlg() ) {

						// 一つ前の契約がバッチ未処理の場合

						// そのサービスの最新の契約サービスデータを取得
						KeiyakuServiceDto ksDto =
							this.keiyakuServiceDao.selectLatestKeiyakuOnCompanyService( companyCd, svmDto.getServiceCd() );

						if( null == ksDto ) {

							// 既に購入済みかどうか
							KounyuServiceDto kounyuServiceDto =
								this.kounyuServiceDao.selectById( companyCd, svmDto.getServiceCd() );
							if( null != kounyuServiceDto ) {
								addFlg = true;
							}

						} else if( true == HmConst.KEIYAKU_SERVICE_KBN_ADD.equals( ksDto.getKsKbn() ) ) {
							addFlg = true;
						} else if( true == HmConst.KEIYAKU_SERVICE_KBN_DEL.equals( ksDto.getKsKbn() ) ) {
							addFlg = false;
						}

					} else {

						// 既に購入済みかどうか
						KounyuServiceDto kounyuServiceDto =
							this.kounyuServiceDao.selectById( companyCd, svmDto.getServiceCd() );
						if( null != kounyuServiceDto ) {
							addFlg = true;
						}
					}

				} else if( true == HmConst.KEIYAKU_SERVICE_KBN_ADD.equals( serviceKbn ) ) {
					addFlg = true;
				} else if( true == HmConst.KEIYAKU_SERVICE_KBN_DEL.equals( serviceKbn ) ) {
					addFlg = false;
				}

				if( addFlg ) break;
			}

			if( true == addFlg ) {

				final FormListDto fldto = new FormListDto(svcDto.getServiceCatName(), svcDto.getServiceCatCd());
				formList.add(fldto);
			}
		}

		return formList;
	}

	/**
	 * 解約対象アプリケーションリスト取得
	 * （以前の契約がバッチによる追加・解約が処理済みの場合、kounyu_serviceの内容から設定する。）
	 *
	 * @return アプリリスト
	 */
	public List<FormListDto> getCancelServiceListByKounyuService( final List<KounyuServiceDto> kouSrvList ) {

		if(null == kouSrvList) return new ArrayList<FormListDto>();

		//フォーム用リスト生成
		List<FormListDto> formList = new ArrayList<FormListDto>();

		Hashtable<String, String> ht = new Hashtable<String, String>();

		for( KounyuServiceDto kouSrvDto : (List<KounyuServiceDto>) kouSrvList ) {

			String srvCatCd =
				this.serviceMappingDao.selectCategoryByServiceCd( kouSrvDto.getServiceCd() );


			ServiceCategoryDto srvCatDto =
				this.serviceCategoryDao.selectById( srvCatCd );

			if( null == ht.get( srvCatDto.getServiceCatCd() ) ) {

				final FormListDto fldto = new FormListDto(srvCatDto.getServiceCatName(), srvCatDto.getServiceCatCd());
				formList.add(fldto);

				ht.put( srvCatDto.getServiceCatCd(), srvCatDto.getServiceCatCd() );
			}
		}

	    return formList;
	}


	/**
	 * アプリケーション利用アカウント数チェック
	 * @param companyCd
	 * @param appAccunt
	 * @param appAccuntOver
	 */
	public void validateAppAccunt( final Integer companyCd,  final Integer appAccunt, final Integer appAccuntOver ) {

		int appCnt = 0;
		if( null != appAccuntOver && 10 <= appAccuntOver ) {
			appCnt = appAccuntOver;
		} else {
			appCnt = this.getAppAccunt( appAccunt );
		}
		List<HansokuUserDto> huDtoList = this.hansokuUserDao.selectByCompanyCd(companyCd, null);
		int huCnt = huDtoList.size();
		if( huCnt > appCnt ) {
			Object[] args = { "アプリケーション利用アカウント数", huCnt};
			throw new SRuntimeException( "Wapp2023", args );
		}
	}

	/**
	 * 汎用マスタからアプリケーション利用アカウント数を取得
	 * @param appAccunt
	 * @return
	 */
	private int getAppAccunt( final Integer appAccunt ) {

		HanyouMastDto hmDto =
			this.hanyouMastDao.selectById(HmConst.HCD_APP_ACCUNT, String.valueOf(appAccunt));

		if( null != hmDto ) {
			if( HmConst.APP_ACCUNT_KBN_3.equals( hmDto.getItemCd() ) ) {
				return HmConst.APP_ACCUNT_LIMIT3;
			} else if( HmConst.APP_ACCUNT_KBN_6.equals( hmDto.getItemCd() ) ) {
				return HmConst.APP_ACCUNT_LIMIT6;
			} else if( HmConst.APP_ACCUNT_KBN_9.equals( hmDto.getItemCd() ) ) {
				return HmConst.APP_ACCUNT_LIMIT9;
			}
		}

		return appAccunt == null ? 0 : appAccunt;
	}

	/**
	 * メールBOXサイズチェック
	 * @param companyCd
	 * @param mailBoxSizeKbn
	 */
	public void validateMailBoxSize( final Integer companyCd, final Integer mailBoxSizeKbn ) throws IOException {

		long fileSize = 0;
		CompanyDto companyDto = this.companyDao.selectById( companyCd );
		if( null != companyDto && null != companyDto.getCoMailBoxUsedSize() ) {
			fileSize = companyDto.getCoMailBoxUsedSize().longValue();
		}
		long mailBoxSize = this.getMailBoxSize(mailBoxSizeKbn);
		if( fileSize > mailBoxSize ) {
			HanyouMastDto hmDto =
				this.hanyouMastDao.selectById(HmConst.HCD_MAIL_BOX_SIZE, String.valueOf(mailBoxSizeKbn));
			Object[] args = { hmDto.getItemName() };
			throw new SRuntimeException( "Wapp2024", args );
		}
	}

	/**
	 * メールアプリケーション数チェック
	 * @param companyCd
	 * @param mailAppCntKbn
	 */
	public void validateMailAppCnt( final Integer companyCd,  final Integer mailAppCntKbn ) {

		if( null == mailAppCntKbn ) {
			throw new SRuntimeException( "Wapp2022" );
		}

		HanyouMastDto hanyouMastDto =
			this.hanyouMastDao.selectById(HmConst.HCD_MAIL_APP_CNT, String.valueOf(mailAppCntKbn));

		List<MailProAppDto> mpaDtoList = this.mailProAppDao.selectByCompany(companyCd, false);
		int mailAppCnt = mpaDtoList.size();
		if( mailAppCnt > Integer.valueOf( hanyouMastDto.getItemName() ) ) {
			Object[] args = { "メールアプリケーション数", mailAppCnt};
			throw new SRuntimeException( "Wapp2023", args );
		}
	}

	/**
	 * メールフォルダ数チェック
	 * (画面で入力されるのは1メールアプリケーションに対してのフォルダ数)
	 * @param companyCd
	 * @param mailAppCntKbn
	 */
	//2010/09/02 ikemoto メールフォルダー数の削除
	/*
	public void validateMailFolderCnt( final Integer companyCd,  final Integer mailFolderCntKbn ) {

		if( null == mailFolderCntKbn ) {
			throw new SRuntimeException( "Wapp2022" );
		}

		HanyouMastDto hanyouMastDto =
			this.hanyouMastDao.selectById(HmConst.HCD_MAIL_FOLDER_CNT, String.valueOf(mailFolderCntKbn));

		// アプリごとのフォルダ数のリストの取得
		int[] mpfCntArray =
			this.mailProFolderDao.selectMpfCntByCompanyCd(companyCd);
		for( int cnt : mpfCntArray ) {

			if( cnt > Integer.valueOf( hanyouMastDto.getItemName() ) ) {
				Object[] args = { cnt };
				throw new SRuntimeException( "Wapp2026", args );
			}
		}
	}
	*/

	/**
	 * 汎用マスタからメールBOXサイズを取得
	 * @param mailBoxSizeKbn
	 * @return
	 */
	private long getMailBoxSize( final Integer mailBoxSizeKbn ) {

		if( null == mailBoxSizeKbn ) {
			throw new SRuntimeException( "Wapp2022" );
		}

		HanyouMastDto hmDto =
			this.hanyouMastDao.selectById(HmConst.HCD_MAIL_BOX_SIZE, String.valueOf(mailBoxSizeKbn));

		if( true == HmConst.MAIL_BOX_SIZE_KBN_500M.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_500M;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_1G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_1G;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_1_5G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_1_5G;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_2G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_2G;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_2_5G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_2_5G;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_3G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_3G;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_5G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_5G;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_10G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_10G;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_15G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_15G;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_20G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_20G;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_25G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_25G;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_30G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_30G;
		}

		return 0;
	}

	/**
	 * 顧客レコード数チェック
	 * @param companyCd
	 * @param kokyakuRecordCnt
	 */
	public void validateKokyakuRecordCnt( final Integer companyCd,  final Integer kokyakuRecordCnt) {

		HanyouMastDto hanyouMastDto =
			this.hanyouMastDao.selectById(HmConst.HCD_KOKYAKU_RECORD_CNT, String.valueOf(kokyakuRecordCnt));
		int kokyakuCnt = this.kokyakuDao.selectByCompanyCd(companyCd);
		if( kokyakuCnt > Integer.valueOf( hanyouMastDto.getItemName() ) ) {
			Object[] args = { "顧客管理レコード数", kokyakuCnt};
			throw new SRuntimeException( "Wapp2023", args );
		}
	}

	/**
	 * 除外サービス一覧取得
	 */
	public List<FormListDto> getExcludeServices() {

		List<ServiceDto> list = serviceDao.selectExcludeService();

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		 for( ServiceDto dto : (List<ServiceDto>) list ) {

			 final FormListDto fldto = new FormListDto(dto.getServiceName(), dto.getServiceCd());
			 formList.add(fldto);
		 }

	    return formList;

	}

	/**
	 * 除外選択されたサービスリスト取得
	 *
	 */
	public List<ServiceDto> getSelectedExcludeServiceList( final String[] serviceCds ) {

		if( null == serviceCds ) return new ArrayList<ServiceDto>();

		List<ServiceDto> serviceList = new ArrayList<ServiceDto>();

		for( int i=0; serviceCds.length > i; i++ ) {

			ServiceDto serviceDto = this.serviceDao.selectById( serviceCds[i] );

			if( null != serviceDto ) {
				serviceList.add( serviceDto );
			}
		}

		return serviceList;
	}

	/**
	 * 除外サービス、有効機能の設定
	 * @param companyCd
	 * @param coPosTermCnt
	 * @param excludeService
	 * @param appFunctionCtrl
	 * @param taEigyoCd
	 */
	protected void setAppDetail(Integer khCd, Integer companyCd, Integer coPosTermCnt, String[] excludeService, String[] appFunctionCtrl) {

		//除外サービスのクリア
		keiyakuExcludeKounyuServiceDao.deleteByKhCd(khCd);
		//有効機能のクリア
		keiyakuAppFunctionCtrlDao.deleteByKhCd(khCd);
		//POSが契約されている場合のみ除外サービス、有効機能を登録
		if (coPosTermCnt != null) {
			insertExcludeService( khCd, companyCd, excludeService);
			insertAppFunctionCtrl( khCd, companyCd, appFunctionCtrl);
		}

	}

	/**
	 * 除外サービスの登録
	 *
	 */
	private void insertExcludeService(Integer khCd, Integer companyCd, String[] excludeService) {

		//除外サービス（チェックされていないサービスを登録する）
		List<ServiceDto> excludeServiceList = serviceDao.selectExcludeService();
		for( ServiceDto dto : (List<ServiceDto>) excludeServiceList ) {
			boolean exsFlg = false;
			if (excludeService != null) {
        		for( int i=0; excludeService.length > i; i++ ) {
        			if (dto.getServiceCd().equals(excludeService[i])) {
        				exsFlg = true;
        				break;
        			}
        		}
			}
    		if (!exsFlg) {
    			KeiyakuExcludeKounyuServiceDto keiyakuExcludeKounyuServiceDto = new KeiyakuExcludeKounyuServiceDto();
    			keiyakuExcludeKounyuServiceDto.setKhCd(khCd);
    			keiyakuExcludeKounyuServiceDto.setCompanyCd(companyCd);
    			keiyakuExcludeKounyuServiceDto.setServiceCd(dto.getServiceCd());
    			keiyakuExcludeKounyuServiceDto.setRegDate(GrDate.getSysTimestamp());
    			keiyakuExcludeKounyuServiceDao.insert(keiyakuExcludeKounyuServiceDto);
    		}
		}
	}

	/**
	 * 除外サービスの登録
	 *
	 */
	private void insertAppFunctionCtrl( Integer khCd, Integer companyCd, String[] appFunctionCtrl) {

		//有効機能
        for( int i=0; appFunctionCtrl.length > i; i++ ) {
			KeiyakuAppFunctionCtrlDto keiyakuAppFunctionCtrlDto = new KeiyakuAppFunctionCtrlDto();
			keiyakuAppFunctionCtrlDto.setKhCd(khCd);
			keiyakuAppFunctionCtrlDto.setCompanyCd(companyCd);
			keiyakuAppFunctionCtrlDto.setAppFunctionCd(appFunctionCtrl[i]);
			keiyakuAppFunctionCtrlDto.setRegDate(GrDate.getSysTimestamp());
			keiyakuAppFunctionCtrlDao.insert(keiyakuAppFunctionCtrlDto);
		}
	}

	/**
	 * 登録済除外サービスの取得
	 * @param  会社コード
	 * @return
	 */
	public String[] getRegExcludeServiceArray(final Integer khCd, List<FormListDto> excludeServiceList) {

		List<KeiyakuExcludeKounyuServiceDto> keiyakuExcludeKounyuServiceDtoList = keiyakuExcludeKounyuServiceDao.selectByKhCd(khCd);
		List<String> list = new ArrayList<String>();

		//登録されていないサービスを返す
		for (FormListDto excludeServiceDto: excludeServiceList) {
			boolean isExsSrv = false;
    		for (KeiyakuExcludeKounyuServiceDto keiyakuExcludeKounyuServiceDto: keiyakuExcludeKounyuServiceDtoList) {
    			if (excludeServiceDto.getValue().equals(keiyakuExcludeKounyuServiceDto.getServiceCd())) {
    				isExsSrv = true;
    				break;
    			}
    		}
    		if (!isExsSrv) {
    			list.add(excludeServiceDto.getValue());
    		}
		}

		return (String[])list.toArray(new String[0]);

	}

	/**
	 * 登録済有効機能の取得
	 * @param  会社コード
	 * @return
	 */
	public String[] getRegAppFunctionCtrlArray(final Integer khCd) {

		List<KeiyakuAppFunctionCtrlDto> keiyakuAppFunctionCtrlDtoList = keiyakuAppFunctionCtrlDao.selectByKhCd(khCd);
		List<String> list = new ArrayList<String>();

		for (KeiyakuAppFunctionCtrlDto keiyakuAppFunctionCtrlDto: keiyakuAppFunctionCtrlDtoList) {
			list.add(keiyakuAppFunctionCtrlDto.getAppFunctionCd());
		}

		return (String[])list.toArray(new String[0]);

	}
}
