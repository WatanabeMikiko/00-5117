package jp.co.groony.hm;

/*
 * システム共通コンスタントデータ
 */
public class HmConst {


/*----------------------------------------------*/
/* コンスタント									*/
/*----------------------------------------------*/
	/**
	 * パラメータ（on）
	 */
	public static final String PARAM_ON = "on";
	/**
	 * パラメータ（off）
	 */
	public static final String PARAM_OFF = "off";
	/**
	 * ソートタイプ－登録日付（昇順）
	 */
	public static final String SORT_REGDATE_ASC = "RD_ASC";
	/**
	 * ソートタイプ－登録日付（降順）
	 */
	public static final String SORT_REGDATE_DESC = "RD_DESC";
	/**
	 * ソートタイプ－メルマガ配信日（昇順）
	 */
	public static final String SORT_SMG_SENDDATE_ASC = "SMG_SENDDATE_ASC";
	/**
	 * ソートタイプ－メルマガ配信日（降順）
	 */
	public static final String SORT_SMG_SENDDATE_DESC = "SMG_SENDDATE_DESC";
	/**
	 * ソートタイプ－配信メルマガタイトル（昇順）
	 */
	public static final String SORT_SMG_TITLE_ASC = "SMG_TITLE_ASC";
	/**
	 * ソートタイプ－配信メルマガタイトル（降順）
	 */
	public static final String SORT_SMG_TITLE_DESC = "SMG_TITLE_DESC";
	/**
	 * ソートタイプ－ステップメール項目（昇順）
	 */
	public static final String SORT_STMG_ITEM_CD_ASC = "SORT_STMG_ITEM_CD_ASC";
	/**
	 * ソートタイプ－ステップメール項目（降順）
	 */
	public static final String SORT_STMG_ITEM_CD_DESC = "SORT_STMG_ITEM_CD_DESC";
	/**
	 * ソートタイプ－店舗名（昇順）
	 */
	public static final String SORT_STMG_OFFICE_NAME_ASC = "SORT_STMG_OFFICE_NAME_ASC";
	/**
	 * ソートタイプ－店舗名（降順）
	 */
	public static final String SORT_STMG_OFFICE_NAME_DESC = "SORT_STMG_OFFICE_NAME_DESC";
	/**
	 * ソートタイプ－メルマガテンプレート名（昇順）
	 */
	public static final String SORT_MGTNAME_ASC = "MGT_ASC";
	/**
	 * ソートタイプ－メルマガテンプレート名（降順）
	 */
	public static final String SORT_MGTNAME_DESC = "MGT_DESC";

	/**
	 * ソートタイプ－アンケートメールテンプレート名（昇順）
	 */
	public static final String SORT_ENQTNAME_ASC = "ENQT_ASC";
	/**
	 * ソートタイプ－アンケートメールテンプレート名（降順）
	 */
	public static final String SORT_ENQTNAME_DESC = "ENQT_DESC";

	/**
	 * ソートタイプ－クーポンテンプレート名（昇順）
	 */
	public static final String SORT_CTNAME_ASC = "CT_ASC";
	/**
	 * ソートタイプ－クーポンテンプレート名（降順）
	 */
	public static final String SORT_CTNAME_DESC = "CT_DESC";
	/**
	 * ソートタイプ－用紙名（昇順）
	 */
	public static final String SORT_PUT_NAME_ASC = "PUT_NAME_ASC";
	/**
	 * ソートタイプ－用紙名（降順）
	 */
	public static final String SORT_PUT_NAME_DESC = "PUT_NAME_DESC";
	/**
	 * ソートタイプ－用紙サイズ（昇順）
	 */
	public static final String SORT_PUT_SIZE_ASC = "PUT_SIZE_ASC";
	/**
	 * ソートタイプ－用紙サイズ（降順）
	 */
	public static final String SORT_PUT_SIZE_DESC = "PUT_SIZE_DESC";
	/**
	 * ソートタイプ－印刷向き（昇順）
	 */
	public static final String SORT_PRINT_DEST_ASC = "PRINT_DEST_ASC";
	/**
	 * ソートタイプ－印刷向き（降順）
	 */
	public static final String SORT_PRINT_DEST_DESC = "PRINT_DEST_DESC";
	/**
	 * ソートタイプ－テキスト向き（昇順）
	 */
	public static final String SORT_TEXT_DEST_ASC = "TEXT_DEST_ASC";
	/**
	 * ソートタイプ－テキスト向き（降順）
	 */
	public static final String SORT_TEXT_DEST_DESC = "TEXT_DEST_DESC";

	/**
	 * ソートタイプ－購入会社コード（昇順）
	 */
	public static final String SORT_COMPANYCD_ASC = "CCD_ASC";
	/**
	 * ソートタイプ－購入会社コード（降順）
	 */
	public static final String SORT_COMPANYCD_DESC = "CCD_DESC";
	/**
	 * ソートタイプ－購入会社更新日付（昇順）
	 */
	public static final String SORT_COMPANY_TIMESTAMP_ASC = "CO_TIMESTAMP_ASC";
	/**
	 * ソートタイプ－購入会社更新日付（降順）
	 */
	public static final String SORT_COMPANY_TIMESTAMP_DESC = "CO_TIMESTAMP_DESC";
	/**
	 * ソートタイプ－購入会社名（昇順）
	 */
	public static final String SORT_CO_SYAMEI_ASC = "CO_SYAMEI_ASC";
	/**
	 * ソートタイプ－購入会社名（降順）
	 */
	public static final String SORT_CO_SYAMEI_DESC = "CO_SYAMEI_DESC";
	/**
	 * ソートタイプ－購入会社住所（昇順）
	 */
	public static final String SORT_CO_ADDRESS_ASC = "CO_ADDRESS_ASC";
	/**
	 * ソートタイプ－購入会社住所（降順）
	 */
	public static final String SORT_CO_ADDRESS_DESC = "CO_ADDRESS_DESC";
	/**
	 * ソートタイプ－業者名（昇順）
	 */
	public static final String SORT_GY_SYAMEI_ASC = "GY_SYAMEI_ASC";
	/**
	 * ソートタイプ－業者名（降順）
	 */
	public static final String SORT_GY_SYAMEI_DESC = "GY_SYAMEI_DESC";
	/**
	 * ソートタイプ－業者住所（昇順）
	 */
	public static final String SORT_GY_ADDRESS_ASC = "GY_ADDRESS_ASC";
	/**
	 * ソートタイプ－業者住所（降順）
	 */
	public static final String SORT_GY_ADDRESS_DESC = "GY_ADDRESS_DESC";

	/**
	 * ソートタイプ－契約コード（昇順）
	 */
	public static final String SORT_KH_CD_ASC = "KH_CD_ASC";
	/**
	 * ソートタイプ－契約コード（降順）
	 */
	public static final String SORT_KH_CD_DESC = "KH_CD_DESC";
	/**
	 * ソートタイプ－契約日付（昇順）
	 */
	public static final String SORT_KH_KEIYAKUDATE_ASC = "KH_DATE_ASC";
	/**
	 * ソートタイプ－契約日付（降順）
	 */
	public static final String SORT_KH_KEIYAKUDATE_DESC = "KH_DATE_DESC";
	/**
	 * ソートタイプ－契約状態（昇順）
	 */
	public static final String SORT_KH_STAT_ASC = "KH_STAT_ASC";
	/**
	 * ソートタイプ－契約状態（降順）
	 */
	public static final String SORT_KH_STAT_DESC = "KH_STAT_DESC";
	/**
	 * ソートタイプ－契約作業種別（昇順）
	 */
	public static final String SORT_KH_SYUBETU_ASC = "KH_SYUBETU_ASC";
	/**
	 * ソートタイプ－契約作業種別（降順）
	 */
	public static final String SORT_KH_SYUBETU_DESC = "KH_SYUBETU_DESC";
	/**
	 * ソートタイプ－契約作業者確認（昇順）
	 */
	public static final String SORT_KH_SAGYOKAKUNIN_ASC = "KH_SAGYOKAKUNIN_ASC";
	/**
	 * ソートタイプ－契約作業者確認（降順）
	 */
	public static final String SORT_KH_SAGYOKAKUNIN_DESC = "KH_SAGYOKAKUNIN_DESC";
	/**
	 * ソートタイプ－契約経理確認（昇順）
	 */
	public static final String SORT_KH_KEIRIKAKUNIN_ASC = "KH_KEIRIKAKUNIN_ASC";
	/**
	 * ソートタイプ－契約経理確認（降順）
	 */
	public static final String SORT_KH_KEIRIKAKUNIN_DESC = "KH_KEIRIKAKUNIN_DESC";
	/**
	 * ソートタイプ－担当営業者名（昇順）
	 */
	public static final String SORT_TA_NAME_ASC = "TA_NAME_ASC";
	/**
	 * ソートタイプ－担当営業者名（降順）
	 */
	public static final String SORT_TA_NAME_DESC = "TA_NAME_DESC";
	/**
	 * ソートタイプ－担当営業者住所（昇順）
	 */
	public static final String SORT_TA_ADDRESS_ASC = "TA_ADDRESS_ASC";
	/**
	 * ソートタイプ－担当営業者住所（降順）
	 */
	public static final String SORT_TA_ADDRESS_DESC = "TA_ADDRESS_DESC";
	/**
	 * ソートタイプ－DTPカテゴリ名（昇順）
	 */
	public static final String SORT_DTP_CA_NAME_ASC = "DTP_CA_NAME_ASC";
	/**
	 * ソートタイプ－DTPカテゴリ名（降順）
	 */
	public static final String SORT_DTP_CA_NAME_DESC = "DTP_CA_NAME_DESC";
	/**
	 * ソートタイプ－メルマガ名（昇順）
	 */
	public static final String SORT_MGNAME_ASC = "MGNAME_ASC";
	/**
	 * ソートタイプ－メルマガ名（降順）
	 */
	public static final String SORT_MGNAME_DESC = "MGNAME_DESC";
	/**
	 * ソートタイプ－メルマガ購読登録日（昇順）
	 */
	public static final String SORT_MG_REQ_DATE_ASC = "MG_REQ_DATE_ASC";
	/**
	 * ソートタイプ－メルマガ購読登録日（降順）
	 */
	public static final String SORT_MG_REQ_DATE_DESC = "MG_REQ_DATE_DESC";
	/**
	 * ソートタイプ－顧客名（昇順）
	 */
	public static final String SORT_KYANAME_ASC = "KYANAME_ASC";
	/**
	 * ソートタイプ－顧客名（降順）
	 */
	public static final String SORT_KYANAME_DESC = "KYANAME_DESC";
	/**
	 * ソートタイプ－顧客住所（昇順）
	 */
	public static final String SORT_KYA_ADDRESS_ASC = "KYA_ADDRESS_ASC";
	/**
	 * ソートタイプ－顧客住所（降順）
	 */
	public static final String SORT_KYA_ADDRESS_DESC = "KYA_ADDRESS_DESC";
	/**
	 * ソートタイプ－顧客担当者名（昇順）
	 */
	public static final String SORT_KYA_TAN_NAME_ASC = "KYA_TAN_NAME_ASC";
	/**
	 * ソートタイプ－顧客担当者名（降順）
	 */
	public static final String SORT_KYA_TAN_NAME_DESC = "KYA_TAN_NAME_DESC";
	/**
	 * ソートタイプ－会員番号（昇順）
	 */
	public static final String SORT_KYA_KAIIN_NO_ASC = "KYA_KAIIN_NO_ASC";
	/**
	 * ソートタイプ－会員番号（降順）
	 */
	public static final String SORT_KYA_KAIIN_NO_DESC = "KYA_KAIIN_NO_DESC";
	/**
	 * ソートタイプ－会員ランク順（昇順）
	 */
	public static final String SORT_MEMBER_RANK_NUMBER_ASC = "MEMBER_RANK_NUMBER_ASC";
	/**
	 * ソートタイプ－会員ランク順（降順）
	 */
	public static final String SORT_MEMBER_RANK_NUMBER_DESC = "MEMBER_RANK_NUMBER_DESC";
	/**
	 * 会員ランク未設定の会員コード（ソート、検索条件で使用）
	 */
	public static final String MEMBER_RANK_UNSET_CODE = "999999999";
	/**
	 * ソートタイプ－Live Members 登録の有無（昇順）
	 */
	public static final String SORT_KYA_LIVE_MEMBERS_ASC = "KYA_LIVE_MEMBERS_ASC";
	/**
	 * ソートタイプ－Live Members 登録の有無（降順）
	 */
	public static final String SORT_KYA_LIVE_MEMBERS_DESC = "KYA_LIVE_MEMBERS_DESC";
	/**
	 * ソートタイプ－メールアドレス（昇順）
	 */
	public static final String SORT_MAIL_ADDRESS_ASC = "MAIL_ADDRESS_ASC";
	/**
	 * ソートタイプ－メールアドレス（降順）
	 */
	public static final String SORT_MAIL_ADDRESS_DESC = "MAIL_ADDRESS_DESC";

	/**
	 * ソートタイプ－通知検索（昇順）
	 */
	public static final String SORT_KGKI_NOTICE_ITEM_ASC = "KGKI_NOTICE_ITEM_ASC";
	/**
	 * ソートタイプ－通知検索（降順）
	 */
	public static final String SORT_KGKI_NOTICE_ITEM_DESC = "KGKI_NOTICE_ITEM_DESC";

	/**
	 * ソートタイプ－DM差出人名（昇順）
	 */
	public static final String SORT_DM_SENDER_NM_ASC = "DM_SENDER_NM_ASC";

	/**
	 * ソートタイプ－DM差出人名（降順）
	 */
	public static final String SORT_DM_SENDER_NM_DESC = "DM_SENDER_NM_DESC";

	/**
	 * ソートタイプ－DM差出人部署（昇順）
	 */
	public static final String SORT_DM_SENDER_BSYO_ASC = "DM_SENDER_BSYO_ASC";

	/**
	 * ソートタイプ－DM差出人部署（降順）
	 */
	public static final String SORT_DM_SENDER_BSYO_DESC = "DM_SENDER_BSYO_DESC";

	/**
	 * ソートタイプ－DM差出人会社（昇順）
	 */
	public static final String SORT_DM_SENDER_CO_ASC = "DM_SENDER_CO_ASC";

	/**
	 * ソートタイプ－DM差出人会社（降順）
	 */
	public static final String SORT_DM_SENDER_CO_DESC = "DM_SENDER_CO_DESC";

	/**
	 * ソートタイプ－販促ユーザ名（昇順）
	 */
	public static final String SORT_HA_USERNAME_ASC = "HA_USER_NAME_ASC";

	/**
	 * ソートタイプ－販促ユーザ名（降順）
	 */
	public static final String SORT_HA_USERNAME_DESC = "HA_USER_NAME_DESC";

	/**
	 * ソートタイプ－販促ユーザグループ名（昇順）
	 */
	public static final String SORT_HA_USERGRP_ASC = "HA_USER_GRP_ASC";

	/**
	 * ソートタイプ－販促ユーザグループ名（降順）
	 */
	public static final String SORT_HA_USERGRP_DESC = "HA_USER_GRP_DESC";

	/**
	 * ソートタイプ－購入時間（昇順）
	 */
	public static final String SORT_SALES_DATE_ASC = "SALES_DATE_ASC";

	/**
	 * ソートタイプ－購入時間（降順）
	 */
	public static final String SORT_SALES_DATE_DESC = "SALES_DATE_DESC";

	/**
	 * ソートタイプ－五十音
	 */
	public static final String SORT_GOJYUUON_ASC = "GOJYUUON_ASC";

	/**
	 * ソートタイプ－営業日（昇順）
	 */
	public static final String SORT_OPEN_DATE_ASC = "OPEN_DATE_ASC";

	/**
	 * ソートタイプ－営業日（降順）
	 */
	public static final String SORT_OPEN_DATE_DESC = "OPEN_DATE_DESC";

	/**
	 * ソートタイプ－購入金額（昇順）
	 */
	public static final String SORT_SAL_TOTAL_ASC = "SAL_TOTAL_ASC";

	/**
	 * ソートタイプ－購入金額（降順）
	 */
	public static final String SORT_SAL_TOTAL_DESC = "SAL_TOTAL_DESC";

	/**
	 * ソートタイプ－メール受信・送信日時（昇順）
	 */
	public static final String SORT_MP_DATE_ASC = "MP_DATE_ASC";
	/**
	 * ソートタイプ－メール受信・送信日時（降順）
	 */
	public static final String SORT_MP_DATE_DESC = "MP_DATE_DESC";
	/**
	 * ソートタイプ－メール状況（昇順）
	 */
	public static final String SORT_MP_STAT_ASC = "MP_STAT_ASC";
	/**
	 * ソートタイプ－メール状況（降順）
	 */
	public static final String SORT_MP_STAT_DESC = "MP_STAT_DESC";
	/**
	 * ソートタイプ－メール緊急フラグ（昇順）
	 */
	public static final String SORT_MP_EMG_ASC = "MP_EMG_ASC";
	/**
	 * ソートタイプ－メール緊急フラグ（降順）
	 */
	public static final String SORT_MP_EMG_DESC = "MP_EMG_DESC";
	/**
	 * ソートタイプ－メール添付ファイル有無（昇順）
	 */
	public static final String SORT_MP_APPEND_ASC = "MP_APPEND_ASC";
	/**
	 * ソートタイプ－メール添付ファイル有無（降順）
	 */
	public static final String SORT_MP_APPEND_DESC = "MP_APPEND_DESC";
	/**
	 * ソートタイプ－メール件名（昇順）
	 */
	public static final String SORT_MP_SUBJECT_ASC = "MP_SUBJECT_ASC";
	/**
	 * ソートタイプ－メール件名（降順）
	 */
	public static final String SORT_MP_SUBJECT_DESC = "MP_SUBJECT_DESC";
	/**
	 * ソートタイプ－メール宛先・差出人名（昇順）
	 */
	public static final String SORT_MP_NAME_ASC = "MP_NAME_ASC";
	/**
	 * ソートタイプ－メール宛先・差出人名（降順）
	 */
	public static final String SORT_MP_NAME_DESC = "MP_NAME_DESC";
	/**
	 * ソートタイプ－メール宛先・差出人アドレス（昇順）
	 */
	public static final String SORT_MP_ADDRESS_ASC = "MP_ADDRESS_ASC";
	/**
	 * ソートタイプ－メール宛先・差出人アドレス（降順）
	 */
	public static final String SORT_MP_ADDRESS_DESC = "MP_ADDRESS_DESC";
	/**
	 * ソートタイプ－メール担当者（昇順）
	 */
	public static final String SORT_MP_HAUSER_ASC = "MP_HAUSER_ASC";
	/**
	 * ソートタイプ－メール担当者（降順）
	 */
	public static final String SORT_MP_HAUSER_DESC = "MP_HAUSER_DESC";
	/**
	 * ソートタイプ－メールテンプレ名称（昇順）
	 */
	public static final String SORT_MPT_NAME_ASC = "MPT_NAME_ASC";
	/**
	 * ソートタイプ－メールテンプレ名称（降順）
	 */
	public static final String SORT_MPT_NAME_DESC = "MPT_NAME_DESC";
	/**
	 * ソートタイプ－メールテンプレカテゴリNo（昇順）
	 */
	public static final String SORT_MPT_CAT_NO_ASC = "MPT_CAT_NO_ASC";
	/**
	 * ソートタイプ－メールテンプレカテゴリNo（降順）
	 */
	public static final String SORT_MPT_CAT_NO_DESC = "MPT_CAT_NO_DESC";
	/**
	 * ソートタイプ－メールグループ表示順序（昇順）
	 */
	public static final String SORT_MAIL_GRP_DISPORDER_ASC = "MAIL_GRP_DISPORDER_ASC";

	/**
	 * ソートタイプ－アンケート公開開始日時（昇順）
	 */
	public static final String SORT_ENQOPENDT_ASC = "ENQOPENDT_ASC";
	/**
	 * ソートタイプ－アンケート公開開始日時（降順）
	 */
	public static final String SORT_ENQOPENDT_DESC = "ENQOPENDT_DESC";
	/**
	 * ソートタイプ－アンケート公開終了日時（昇順）
	 */
	public static final String SORT_ENQCLOSEDT_ASC = "ENQCLOSEDT_ASC";
	/**
	 * ソートタイプ－アンケート公開終了日時（降順）
	 */
	public static final String SORT_ENQCLOSEDT_DESC = "ENQCLOSEDT_DESC";


	/**
	 * ソートタイプ－必要人数の算出：曜日別 順序（昇順）
	 */
	public static final String SORT_DISPORDER_ASC = "DISPORDER_ASC";
	/**
	 * ソートタイプ－必要人数の算出：曜日別 順序（降順）
	 */
	public static final String SORT_DISPORDER_DESC = "DISPORDER_DESC";

	/**
	 * ソートタイプ－必要人数の算出：曜日別 必要職種名（昇順）
	 */
	public static final String SORT_JOBNAME_ASC = "JOBNAME_ASC";
	/**
	 * ソートタイプ－必要人数の算出：曜日別 必要職種名（降順）
	 */
	public static final String SORT_JOBNAME_DESC = "JOBNAME_DESC";

	/**
	 * ソートタイプ－必要人数の算出：曜日別 対応客数限度（昇順）
	 */
	public static final String SORT_LIMIT_ASC = "LIMIT_ASC";
	/**
	 * ソートタイプ－必要人数の算出：曜日別 対応客数限度（降順）
	 */
	public static final String SORT_LIMIT_DESC = "LIMIT_DESC";


	/**
	 * ソートタイプ－アンケート作成日時（昇順）
	 */
	public static final String SORT_ENQREGDT_ASC = "ENQREGDT_ASC";
	/**
	 * ソートタイプ－アンケート作成日時（降順）
	 */
	public static final String SORT_ENQREGDT_DESC = "ENQREGDT_DESC";


	/**
	 * ソートタイプ－アンケートメールテンプレ名称（昇順）
	 */
	public static final String SORT_ENQT_NAME_ASC = "ENQT_NAME_ASC";
	/**
	 * ソートタイプ－アンケートメールテンプレ名称（降順）
	 */
	public static final String SORT_ENQT_NAME_DESC = "ENQT_NAME_DESC";

	/**
	 * ソートタイプ－商品ID（昇順）
	 */
	public static final String SORT_GOODSID_ASC = "GOODSID_ASC";
	/**
	 * ソートタイプ－商品ID（降順）
	 */
	public static final String SORT_GOODSID_DESC = "GOODSID_DESC";
	/**
	 * ソートタイプ－商品名（昇順）
	 */
	public static final String SORT_GOODSNAME_ASC = "GOODSNAME_ASC";
	/**
	 * ソートタイプ－商品名（降順）
	 */
	public static final String SORT_GOODSNAME_DESC = "GOODSNAME_DESC";
	/**
	 * ソートタイプ－商品金額（昇順）
	 */
	public static final String SORT_GOODSPRICE_ASC = "GOODSPRICE_ASC";
	/**
	 * ソートタイプ－商品金額（降順）
	 */
	public static final String SORT_GOODSPRICE_DESC = "GOODSPRICE_DESC";
	/**
	 * ソートタイプ－署名名称（昇順）
	 */
	public static final String SORT_SMS_NAME_ASC = "SMS_NAME_ASC";
	/**
	 * ソートタイプ－署名名称（降順）
	 */
	public static final String SORT_SMS_NAME_DESC = "SMS_NAME_DESC";

	/**
	 * ソートタイプ－署名名称（昇順）
	 */
	public static final String SORT_MMS_NAME_ASC = "MMS_NAME_ASC";
	/**
	 * ソートタイプ－署名名称（降順）
	 */
	public static final String SORT_MMS_NAME_DESC = "MMS_NAME_DESC";

	/**
	 * ソートタイプ－顧客グループ表示順序（昇順）
	 */
	public static final String SORT_KOKYAKU_GROUP_DISPORDER_ASC = "SORT_KOKYAKU_GROUP_DISPORDER_ASC";

	/**
	 * ソートタイプ－顧客グループ表示順序（降順）
	 */
	public static final String SORT_KOKYAKU_GROUP_DISPORDER_DESC = "SORT_KOKYAKU_GROUP_DISPORDER_DESC";

	/**
	 * ソートタイプ－顧客グループコード（昇順）
	 */
	public static final String SORT_KOKYAKU_GROUP_CD_ASC = "SORT_KOKYAKU_GROUP_CD_ASC";

	/**
	 * ソートタイプ－顧客グループコード（降順）
	 */
	public static final String SORT_KOKYAKU_GROUP_CD_DESC = "SORT_KOKYAKU_GROUP_CD_DESC";

	/**
	 * ソートタイプ－顧客グループ名（昇順）
	 */
	public static final String SORT_KOKYAKU_GROUP_NAME_ASC = "SORT_KOKYAKU_GROUP_NAME_ASC";

	/**
	 * ソートタイプ－顧客グループ名（降順）
	 */
	public static final String SORT_KOKYAKU_GROUP_NAME_DESC = "SORT_KOKYAKU_GROUP_NAME_DESC";

	/**
	 * ソートタイプ－最新購入日（昇順）
	 */
	public static final String SORT_KYAEXRFMA_LAST_SAL_OPEN_DATE_ASC = "KYAEXRFMA_LAST_SAL_OPEN_DATE_ASC";
	/**
	 * ソートタイプ－最新購入日（降順）
	 */
	public static final String SORT_KYAEXRFMA_LAST_SAL_OPEN_DATE_DESC = "KYAEXRFMA_LAST_SAL_OPEN_DATE_DESC";
	/**
	 * ソートタイプ－購入回数（RFM分析期間中）（昇順）
	 */
	public static final String SORT_KYAEXRFMA_PURCHASE_FREQUENCY_ASC = "KYAEXRFMA_PURCHASE_FREQUENCY_ASC";
	/**
	 * ソートタイプ－購入回数（RFM分析期間中）（降順）
	 */
	public static final String SORT_KYAEXRFMA_PURCHASE_FREQUENCY_DESC = "KYAEXRFMA_PURCHASE_FREQUENCY_DESC";
	/**
	 * ソートタイプ－購入回数（累計）（昇順）
	 */
	public static final String SORT_KYAEXRFMA_PURCHASE_FREQUENCY_TOTAL_ASC = "KYAEXRFMA_PURCHASE_FREQUENCY_TOTAL_ASC";
	/**
	 * ソートタイプ－購入回数（累計）（降順）
	 */
	public static final String SORT_KYAEXRFMA_PURCHASE_FREQUENCY_TOTAL_DESC = "KYAEXRFMA_PURCHASE_FREQUENCY_TOTAL_DESC";
	/**
	 * ソートタイプ－購入金額（RFM分析期間中）（昇順）
	 */
	public static final String SORT_KYAEXRFMA_PURCHASING_PRICE_ASC = "KYAEXRFMA_PURCHASING_PRICE_ASC";
	/**
	 * ソートタイプ－購入金額（RFM分析期間中）（降順）
	 */
	public static final String SORT_KYAEXRFMA_PURCHASING_PRICE_DESC = "KYAEXRFMA_PURCHASING_PRICE_DESC";
	/**
	 * ソートタイプ－購入金額（累計）（昇順）
	 */
	public static final String SORT_KYAEXRFMA_PURCHASING_PRICE_TOTAL_ASC = "KYAEXRFMA_PURCHASING_PRICE_TOTAL_ASC";
	/**
	 * ソートタイプ－購入金額（累計）（降順）
	 */
	public static final String SORT_KYAEXRFMA_PURCHASING_PRICE_TOTAL_DESC = "KYAEXRFMA_PURCHASING_PRICE_TOTAL_DESC";

	/**
	 * ソートタイプ－オフィス表示順（昇順）
	 */
	public static final String SORT_OF_SORT_NO_ASC = "SORT_OF_SORT_NO_ASC";

	/**
	 * ソートタイプ－オフィス表示順（降順）
	 */
	public static final String SORT_OF_SORT_NO_DESC = "SORT_OF_SORT_NO_DESC";

	/**
	 * ソートタイプ－オフィス名カナ（昇順）
	 */
	public static final String SORT_OF_KNAME_ASC = "SORT_OF_KNAME_ASC";

	/**
	 * ソートタイプ－オフィス名カナ（降順）
	 */
	public static final String SORT_OF_KNAME_DESC = "SORT_OF_KNAME_DESC";

	/**
	 * ソートタイプ－ニュースレターテンプレート名（昇順）
	 */
	public static final String SORT_NLT_NAME_ASC = "NLT_NAME_ASC";
	/**
	 * ソートタイプ－ニュースレターテンプレート名（降順）
	 */
	public static final String SORT_NLT_NAME_DESC = "NLT_NAME_DESC";

	/**
	 * ソートタイプ－アフターフォローメールテンプレート名（昇順）
	 */
	public static final String SORT_AFMTNAME_ASC = "AFMT_ASC";
	/**
	 * ソートタイプ－アフターフォローメールテンプレート名（降順）
	 */
	public static final String SORT_AFMTNAME_DESC = "AFMT_DESC";

	/**
	 * ソートタイプ－アフターフォローメール送信日時（昇順）
	 */
	public static final String SORT_AFM_TITLE_ASC = "AFM_TITLE_ASC";
	/**
	 * ソートタイプ－アフターフォローメール送信日時（降順）
	 */
	public static final String SORT_AFM_TITLE_DESC = "AFM_TITLE_DESC";
	/**
	 * ソートタイプ－アフターフォローメール送信日時（昇順）
	 */
	public static final String SORT_AFM_SENDDATE_ASC = "AFM_SENDDATE_ASC";
	/**
	 * ソートタイプ－アフターフォローメール送信日時（降順）
	 */
	public static final String SORT_AFM_SENDDATE_DESC = "AFM_SENDDATE_DESC";

	/**
	 * ソートタイプ－ECサイト購入者購入日（昇順）
	 */
	public static final String SORT_EC_SALES_TEMPORARY_SALES_DATE_ASC = "SORT_EC_SALES_TEMPORARY_SALES_DATE_ASC";

	/**
	 * ソートタイプ－ECサイト購入者購入日（降順）
	 */
	public static final String SORT_EC_SALES_TEMPORARY_SALES_DATE_DESC = "SORT_EC_SALES_TEMPORARY_SALES_DATE_DESC";

	/**
	 * ソートタイプ－不足数（昇順）
	 */
	public static final String SORT_GOODS_STOCK_SHORT_CNT_ASC = "GOODS_STOCK_SHORT_CNT_ASC";
	/**
	 * ソートタイプ－不足数（降順）
	 */
	public static final String SORT_GOODS_STOCK_SHORT_CNT_DESC = "GOODS_STOCK_SHORT_CNT_DESC";
	/**
	 * ソートタイプ－先週の出庫（昇順）
	 */
	public static final String SORT_LAST_WEEK_GOODS_OUT_CNT_ASC = "LAST_WEEK_GOODS_OUT_CNT_ASC";
	/**
	 * ソートタイプ－先週の出庫（降順）
	 */
	public static final String SORT_LAST_WEEK_GOODS_OUT_CNT_DESC = "LAST_WEEK_GOODS_OUT_CNT_DESC";
	/**
	 * ソートタイプ－先月の出庫（昇順）
	 */
	public static final String SORT_LAST_MONTH_GOODS_OUT_CNT_ASC = "LAST_MONTH_GOODS_OUT_CNT_ASC";
	/**
	 * ソートタイプ－先月の出庫（降順）
	 */
	public static final String SORT_LAST_MONTH_GOODS_OUT_CNT_DESC = "LAST_MONTH_GOODS_OUT_CNT_DESC";
	/**
	 * ソートタイプ－平均出庫（週）（昇順）
	 */
	public static final String SORT_WEEKLY_AVERAGE_GOODS_OUT_CNT_ASC = "WEEKLY_AVERAGE_GOODS_OUT_CNT_ASC";
	/**
	 * ソートタイプ－平均出庫（週）（降順）
	 */
	public static final String SORT_WEEKLY_AVERAGE_GOODS_OUT_CNT_DESC = "WEEKLY_AVERAGE_GOODS_OUT_CNT_DESC";
	/**
	 * ソートタイプ－平均出庫（月）（昇順）
	 */
	public static final String SORT_MONTHLY_AVERAGE_GOODS_OUT_CNT_ASC = "MONTHLY_AVERAGE_GOODS_OUT_CNT_ASC";
	/**
	 * ソートタイプ－平均出庫（月）（降順）
	 */
	public static final String SORT_MONTHLY_AVERAGE_GOODS_OUT_CNT_DESC = "MONTHLY_AVERAGE_GOODS_OUT_CNT_DESC";


	/**
	 * ソートタイプ－有効期限（昇順）
	 */
	public static final String SORT_LIMITDATE_ASC = "LIMITDATE_ASC";
	/**
	 * ソートタイプ－有効期限（降順）
	 */
	public static final String SORT_LIMITDATE_DESC = "LIMITDATE_DESC";

	/**
	 * ソートタイプ－購入店（昇順）
	 */
	public static final String SORT_OFNAME_ASC = "OFNAME_ASC";
	/**
	 * ソートタイプ－購入店（降順）
	 */
	public static final String SORT_OFNAME_DESC = "OFNAME_DESC";

	/**
	 * ソートタイプ－商品販売担当者（昇順）
	 */
	public static final String SORT_SALES_GOODS_TANTOU_NAME_ASC = "SALES_GOODS_TANTOU_NAME_ASC";
	/**
	 * ソートタイプ－商品販売担当者（降順）
	 */
	public static final String SORT_SALES_GOODS_TANTOU_NAME_DESC = "SALES_GOODS_TANTOU_NAME_DESC";


	/**
	 * ソートタイプ－チケットID（昇順）
	 */
	public static final String SORT_TICKETSNOREMARKS_ASC = "TICKETSNOREMARKS_ASC";
	/**
	 * ソートタイプ－チケットID（降順）
	 */
	public static final String SORT_TICKETSNOREMARKS_DESC = "TICKETSNOREMARKS_DESC";

	/**
	 * ソートタイプ－使用済（昇順）
	 */
	public static final String SORT_USEDCNT_ASC = "USEDCNT_ASC";
	/**
	 * ソートタイプ－使用済（降順）
	 */
	public static final String SORT_USEDCNT_DESC = "USEDCNT_DESC";

	/**
	 * ソートタイプ－消化金額（昇順）
	 */
	public static final String SORT_USED_AVAILABLE_PRICE_ASC = "USED_AVAILABLE_PRICE_ASC";
	/**
	 * ソートタイプ－消化金額（降順）
	 */
	public static final String SORT_USED_AVAILABLE_PRICE_DESC = "USED_AVAILABLE_PRICE_DESC";

	/**
	 * ソートタイプ－残（昇順）
	 */
	public static final String SORT_RESTCNT_ASC = "RESTCNT_ASC";
	/**
	 * ソートタイプ－残（降順）
	 */
	public static final String SORT_RESTCNT_DESC = "RESTCNT_DESC";

	/**
	 * ソートタイプ－預かり残高（昇順）
	 */
	public static final String SORT_UN_USED_AVAILABLE_PRICE_ASC = "USED_UN_AVAILABLE_PRICE_ASC";
	/**
	 * ソートタイプ－預かり残高（降順）
	 */
	public static final String SORT_UN_USED_AVAILABLE_PRICE_DESC = "USED_UN_AVAILABLE_PRICE_DESC";

	/**
	 * ソートタイプ－最新チャージ年月日（昇順）
	 */
	public static final String SORT_LASTESTCHARGEDATE_ASC = "LASTESTCHARGEDATE_ASC";
	/**
	 * ソートタイプ－最新チャージ年月日（降順）
	 */
	public static final String SORT_LASTESTCHARGEDATE_DESC = "LASTESTCHARGEDATE_DESC";

	/**
	 * ソートタイプ－特定機材名（昇順）
	 */
	public static final String SORT_SPECIFIC_EQUIPMENT_ASC = "SPECIFIC_EQUIPMENT_ASC";
	/**
	 * ソートタイプ－特定機材名（降順）
	 */
	public static final String SORT_SPECIFIC_EQUIPMENT_DESC = "SPECIFIC_EQUIPMENT_DESC";
	/**
	 * ソートタイプ－工程名（昇順）
	 */
	public static final String SORT_PROCESS_ASC = "PROCESS_ASC";
	/**
	 * ソートタイプ－工程名（降順）
	 */
	public static final String SORT_PROCESS_DESC = "PROCESS_DESC";
	/**
	 * ソートタイプ－レシート番号（昇順）
	 */
	public static final String SORT_SALES_NO_ASC = "SN_ASC";
	/**
	 * ソートタイプ－レシート番号（降順）
	 */
	public static final String SORT_SALES_NO_DESC = "SN_DESC";
	/**
	 * ソートタイプ－カード支払日（昇順）
	 */
	public static final String SORT_PAYMENT_DATE_ASC = "PD_ASC";
	/**
	 * ソートタイプ－カード支払日（降順）
	 */
	public static final String SORT_PAYMENT_DATE_DESC = "PD_DESC";
	/**
	 * ソートタイプ－売掛金残高（昇順）
	 */
	public static final String SORT_ZANDAKA_ASC = "ZANDAKA_ASC";
	/**
	 * ソートタイプ－売掛金残高（降順）
	 */
	public static final String SORT_ZANDAKA_DESC = "ZANDAKA_DESC";
	/**
	 * ソートタイプ－頭金支払日（昇順）
	 */
	public static final String SORT_HANDSEL_DATE_ASC = "SORT_HANDSEL_DATE_ASC";
	/**
	 * ソートタイプ－頭金支払日（降順）
	 */
	public static final String SORT_HANDSEL_DATE_DESC = "SORT_HANDSEL_DATE_DESC";
	/**
	 * ソートタイプ－売掛金　最終支払日（昇順）
	 */
	public static final String SORT_LAST_PAYMENT_DATE_ASC = "LAST_PAYMENT_DATE_ASC";
	/**
	 * ソートタイプ－売掛金　最終支払日（降順）
	 */
	public static final String SORT_LAST_PAYMENT_DATE_DESC = "LAST_PAYMENT_DATE_DESC";

	/**
	 * ソートタイプ－売掛金合計（昇順）
	 */
	public static final String SORT_HIREPURCHASE_TOTAL_ASC = "HIREPURCHASE_TOTAL_ASC";
	/**
	 * ソートタイプ－売掛金合計（降順）
	 */
	public static final String SORT_HIREPURCHASE_TOTAL_DESC = "HIREPURCHASE_TOTAL_DESC";

	/**
	 * ソートタイプ－入金額合計（昇順）
	 */
	public static final String SORT_PAID_TOTAL_ASC = "PAID_TOTAL_ASC";
	/**
	 * ソートタイプ－入金額合計（降順）
	 */
	public static final String SORT_PAID_TOTAL_DESC = "PAID_TOTAL_DESC";

	/**
	 * ソートタイプ－初回掛発生日（昇順）
	 */
	public static final String SORT_FIRST_RECEIVABLE_DATE_ASC = "FIRST_RECEIVABLE_DATE_ASC";
	/**
	 * ソートタイプ－初回掛発生日（降順）
	 */
	public static final String SORT_FIRST_RECEIVABLE_DATE_DESC = "FIRST_RECEIVABLE_DATE_DESC";

	/**
	 * ソートタイプ－最終掛発生日（昇順）
	 */
	public static final String SORT_LAST_RECEIVABLE_DATE_ASC = "LAST_RECEIVABLE_DATE_ASC";
	/**
	 * ソートタイプ－最終掛発生日（降順）
	 */
	public static final String SORT_LAST_RECEIVABLE_DATE_DESC = "LAST_RECEIVABLE_DATE_DESC";

	/**
	 * ソートタイプ－商品区分（昇順）
	 */
	public static final String SORT_SALES_KBN_ASC = "SALES_KBN_ASC";
	/**
	 * ソートタイプ－商品区分（降順）
	 */
	public static final String SORT_SALES_KBN_DESC = "SALES_KBN_DESC";

    // 20140404 T.Ohuchi ADD
	/**
	 * ソートタイプ－商品別売上商品名（昇順）
	 */
	public static final String SORT_KBN_NAME_ASC = "KBN_NAME_ASC";
	/**
	 * ソートタイプ－商品別売上商品名（降順）
	 */
	public static final String SORT_KBN_NAME_DESC = "KBN_NAME_DESC";
	/**
	 * ソートタイプ－商品別売上当日販売数（昇順）
	 */
	public static final String SORT_SALCNT1_ASC = "SALCNT1_ASC";
	/**
	 * ソートタイプ－商品別売上当日販売数（降順）
	 */
	public static final String SORT_SALCNT1_DESC = "SALCNT1_DESC";
	/**
	 * ソートタイプ－商品別売上当日売上高合計（昇順）
	 */
	public static final String SORT_SALTOTAL1_ASC = "SALTOTAL1_ASC";
	/**
	 * ソートタイプ－商品別売上当日売上高合計（降順）
	 */
	public static final String SORT_SALTOTAL1_DESC = "SALTOTAL1_DESC";
	/**
	 * ソートタイプ－商品別売上前日販売数（昇順）
	 */
	public static final String SORT_SALCNT2_ASC = "SALCNT2_ASC";
	/**
	 * ソートタイプ－商品別売上前日販売数（降順）
	 */
	public static final String SORT_SALCNT2_DESC = "SALCNT2_DESC";
	/**
	 * ソートタイプ－商品別売上前日売上高合計（昇順）
	 */
	public static final String SORT_SALTOTAL2_ASC = "SALTOTAL2_ASC";
	/**
	 * ソートタイプ－商品別売上前日売上高合計（降順）
	 */
	public static final String SORT_SALTOTAL2_DESC = "SALTOTAL2_DESC";
	/**
	 * ソートタイプ－商品別売上前週販売数（昇順）
	 */
	public static final String SORT_SALCNT3_ASC = "SALCNT3_ASC";
	/**
	 * ソートタイプ－商品別売上前週販売数（降順）
	 */
	public static final String SORT_SALCNT3_DESC = "SALCNT3_DESC";
	/**
	 * ソートタイプ－商品別売上前週売上高合計（昇順）
	 */
	public static final String SORT_SALTOTAL3_ASC = "SALTOTAL3_ASC";
	/**
	 * ソートタイプ－商品別売上前週売上高合計（降順）
	 */
	public static final String SORT_SALTOTAL3_DESC = "SALTOTAL3_DESC";
	/**
	 * ソートタイプ－商品別売上前年販売数（昇順）
	 */
	public static final String SORT_SALCNT4_ASC = "SALCNT4_ASC";
	/**
	 * ソートタイプ－商品別売上前年販売数（降順）
	 */
	public static final String SORT_SALCNT4_DESC = "SALCNT4_DESC";
	/**
	 * ソートタイプ－商品別売上前年売上高合計（昇順）
	 */
	public static final String SORT_SALTOTAL4_ASC = "SALTOTAL4_ASC";
	/**
	 * ソートタイプ－商品別売上前年売上高合計（降順）
	 */
	public static final String SORT_SALTOTAL4_DESC = "SALTOTAL4_DESC";
	/**
	 * ソートタイプ－ヘルプ日付（昇順）
	 */
	public static final String SORT_HELPDATE_ASC = "HD_ASC";
	/**
	 * ソートタイプ－ヘルプ日付（降順）
	 */
	public static final String SORT_HELPDATE_DESC = "HD_DESC";
	/**
	 * ソートタイプ－ファイルサイズ（昇順）
	 */
	public static final String SORT_FILE_SIZE_ASC = "FILE_SIZE_ASC";
	/**
	 * ソートタイプ－ファイルサイズ（降順）
	 */
	public static final String SORT_FILE_SIZE_DESC = "FILE_SIZE_DESC";
	/**
	 * ソートタイプ－アイテム名（昇順）
	 */
	public static final String SORT_ITEM_CD_ASC = "ITEM_CD_ASC";
	/**
	 * ソートタイプ－アイテム名（降順）
	 */
	public static final String SORT_ITEM_CD_DESC = "ITEM_CD_DESC";

	/**
	 * ソートタイプ－累計売上額（昇順）
	 */
	public static final String SORT_TOTAL_SALES_ASC = "TOTAL_SALES_ASC";

	/**
	 * ソートタイプ－累計売上額（昇順）
	 */
	public static final String SORT_TOTAL_SALES_DESC = "TOTAL_SALES_DESC";

	/**
	 * ソートタイプ－累計来店回数（昇順）
	 */
	public static final String SORT_VISIT_COUNT_ASC = "VISIT_COUNT_ASC";

	/**
	 * ソートタイプ－累計来店回数（昇順）
	 */
	public static final String SORT_VISIT_COUNT_DESC = "VISIT_COUNT_DESC";

	/**
	 * ソートタイプ－登録日付（昇順）
	 */
	public static final String SORT_CANCELDATE_ASC = "CANCELDATE_ASC";

	/**
	 * ソートタイプ－登録日付（降順）
	 */
	public static final String SORT_CANCELDATE_DESC = "CANCELDATE_DESC";

	/**
	 * ソートタイプ－売掛残（昇順）
	 */
	public static final String SORT_RECEIVABLE_ASC = "RECEIVABLE_ASC";

	/**
	 * ソートタイプ－売掛残（降順）
	 */
	public static final String SORT_RECEIVABLE_DESC = "RECEIVABLE_DESC";

	/**
	 * ソートタイプ－購入金額（昇順）
	 */
	public static final String SORT_TOTAL_AVAILABLE_PRICE_ASC = "TOTAL_AVAILABLE_PRICE_ASC";

	/**
	 * ソートタイプ－購入金額（降順）
	 */
	public static final String SORT_TOTAL_AVAILABLE_PRICE_DESC = "TOTAL_AVAILABLE_PRICE_DESC";

	/**
	 * ソートタイプ－解約金額（昇順）
	 */
	public static final String SORT_CANCEL_PRICE_ASC = "CANCEL_PRICE_ASC";

	/**
	 * ソートタイプ－解約金額（降順）
	 */
	public static final String SORT_CANCEL_PRICE_DESC = "CANCEL_PRICE_DESC";

	/**
	 * ソートタイプ－解約料（昇順）
	 */
	public static final String SORT_CANCEL_PRICE_SUM_ASC = "CANCEL_PRICE_SUM_ASC";

	/**
	 * ソートタイプ－解約料（降順）
	 */
	public static final String SORT_CANCEL_PRICE_SUM_DESC = "CANCEL_PRICE_SUM_DESC";

	/**
	 * ソートタイプ－返金金額（昇順）
	 */
	public static final String SORT_RETURN_PRICE_ASC = "RETURN_PRICE_ASC";

	/**
	 * ソートタイプ－返金金額（降順）
	 */
	public static final String SORT_RETURN_PRICE_DESC = "RETURN_PRICE_DESC";

	/**
	 * ソートタイプ－購入金額累計（昇順）
	 */
	public static final String SORT_TOTAL_PURCHASE_PRICE_ASC = "SORT_TOTAL_PURCHASE_PRICE_ASC";

	/**
	 * ソートタイプ－購入金額累計（降順）
	 */
	public static final String SORT_TOTAL_PURCHASE_PRICE_DESC = "SORT_TOTAL_PURCHASE_PRICE_DESC";

	/**
	 * ソートタイプ－利用可能金額（昇順）
	 */
	public static final String SORT_USEABLE_PRICE_ASC = "SORT_USEABLE_PRICE_ASC";

	/**
	 * ソートタイプ－利用可能金額（降順）
	 */
	public static final String SORT_USEABLE_PRICE_DESC = "SORT_USEABLE_PRICE_DESC";

	/**
	 * ソートタイプ－購入金額残高（昇順）
	 */
	public static final String SORT_TOTAL_PURCHASE_REST_PRICE_ASC = "SORT_TOTAL_PURCHASE_REST_PRICE_ASC";

	/**
	 * ソートタイプ－購入金額残高（降順）
	 */
	public static final String SORT_TOTAL_PURCHASE_REST_PRICE_DESC = "SORT_TOTAL_PURCHASE_REST_PRICE_DESC";

	/**
	 * ソートタイプ－初回消化日（昇順）
	 */
	public static final String SORT_FIRST_USED_DATE_ASC = "FIRST_USED_DATE_ASC ";
	/**
	 * ソートタイプ－初回消化日（降順）
	 */
	public static final String SORT_FIRST_USED_DATE_DESC = "FIRST_USED_DATE_DESC";

	/**
	 * ソートタイプ－最終消化日（昇順）
	 */
	public static final String SORT_LAST_USED_DATE_ASC = "SORT_LAST_USED_DATE_ASC";
	/**
	 * ソートタイプ－最終消化日（降順）
	 */
	public static final String SORT_LAST_USED_DATE_DESC = "SORT_LAST_USED_DATE_DESC";

	/**
	 * ソートタイプ－最終来店日（昇順）
	 */
	public static final String SORT_LAST_VISIT_DATE_ASC = "SORT_LAST_VISIT_DATE_ASC";
	/**
	 * ソートタイプ－最終来店日（降順）
	 */
	public static final String SORT_LAST_VISIT_DATE_DESC = "SORT_LAST_VISIT_DATE_DESC";

	/**
	 * ソートタイプ－受信日時（昇順）
	 */
	public static final String SORT_RECEIVE_DATE_ASC = "SORT_RECEIVE_DATE_ASC";
	/**
	 * ソートタイプ－受信日時（降順）
	 */
	public static final String SORT_RECEIVE_DATE_DESC = "SORT_RECEIVE_DATE_DESC";

	/**
	 * ソートタイプ－予約開始時間（昇順）
	 */
	public static final String SORT_RESERVATION_START_TIME_ASC = "SORT_RESERVATION_START_TIME_ASC";
	/**
	 * ソートタイプ－予約開始時間（降順）
	 */
	public static final String SORT_RESERVATION_START_TIME_DESC = "SORT_RESERVATION_START_TIME_DESC";

	/**
	 * ソートタイプ－選択順（昇順）
	 */
	public static final String SORT_SELECTION_ORDER_ASC = "SORT_SELECTION_ORDER_ASC";
	/**
	 * ソートタイプ－選択順（降順）
	 */
	public static final String SORT_SELECTION_ORDER_DESC = "SORT_SELECTION_ORDER_DESC";

	/**
	 * ソートタイプ－最終購入日（昇順）
	 */
	public static final String SORT_LAST_PURCHASE_DATE_ASC = "SORT_LAST_PURCHASE_DATE_ASC";
	/**
	 * ソートタイプ－最終購入日（降順）
	 */
	public static final String SORT_LAST_PURCHASE_DATE_DESC = "SORT_LAST_PURCHASE_DATE_DESC";

	/**
	 * ソートタイプ－LM バナー設定更新日（昇順）
	 */
	public static final String SORT_BANER_UPDATE_ASC = "SORT_BANER_UPDATE_ASC";
	/**
	 * ソートタイプ－LM バナー設定更新日（降順）
	 */
	public static final String SORT_BANER_UPDATE_DESC = "SORT_BANER_UPDATE_DESC";

	/**
	 * ソートタイプ－イベントグループ名（昇順）
	 */
	public static final String SORT_RINX_EVENT_GROUP_NAME_ASC = "SORT_RINX_EVENT_GROUP_NAME_ASC";
	/**
	 * ソートタイプ－イベントグループ名（降順）
	 */
	public static final String SORT_RINX_EVENT_GROUP_NAME_DESC = "SORT_RINX_EVENT_GROUP_NAME_DESC";

	/**
	 * ソートタイプ－仕入先名（昇順）
	 */
	public static final String SORT_SUPPLIERNAME_ASC = "SUPPLIERNAME_ASC";
	/**
	 * ソートタイプ－仕入先名（降順）
	 */
	public static final String SORT_SUPPLIERNAME_DESC = "SUPPLIERNAME_DESC";

	/**
	 * ソートタイプ－LMアプリ利用状況（昇順）
	 */
	public static final String SORT_LMAPP_STATUS_ASC = "SORT_LMAPP_STATUS_ASC";

	/**
	 * ソートタイプ－LMアプリ利用状況（降順）
	 */
	public static final String SORT_LMAPP_STATUS_DESC = "SORT_LMAPP_STATUS_DESC";

	/**
	 * ソートタイプ－LMアプリ登録日（昇順）
	 */
	public static final String SORT_LMAPP_REG_DATE_ASC = "SORT_LMAPP_REG_DATE_ASC";

	/**
	 * ソートタイプ－LMアプリ登録日（降順）
	 */
	public static final String SORT_LMAPP_REG_DATE_DESC = "SORT_LMAPP_REG_DATE_DESC";

	/**
	 * ソートタイプ－LMアプリ最終利用日（昇順）
	 */
	public static final String SORT_LMAPP_USE_DATE_ASC = "SORT_LMAPP_USE_DATE_ASC";

	/**
	 * ソートタイプ－LMアプリ最終利用日（降順）
	 */
	public static final String SORT_LMAPP_USE_DATE_DESC = "SORT_LMAPP_USE_DATE_DESC";

	/**
	 * ソートタイプ－診察券番号（昇順）
	 */
	public static final String SORT_PATIENT_REG_NUM_ASC = "PATIENT_REG_NUM_ASC";

	/**
	 * ソートタイプ－診察券番号（降順）
	 */
	public static final String SORT_PATIENT_REG_NUM_DESC = "PATIENT_REG_NUM_DESC";

	/**
	 * ソートタイプ－商品グループ名（昇順）
	 */
	public static final String SORT_GOODS_GROUP_NAME_ASC = "GOODS_GROUP_NAME_ASC";
	/**
	 * ソートタイプ－商品グループ名（降順）
	 */
	public static final String SORT_GOODS_GROUP_NAME_DESC = "GOODS_GROUP_NAME_DESC";

	/**
	 * ソートタイプ－スタッフ表示順（昇順）
	 */
	public static final String SORT_HA_USER_DSP_ORDER_ASC = "SORT_HA_USER_DSP_ORDER_ASC";

	/**
	 * ソートタイプ－スタッフ表示順（降順）
	 */
	public static final String SORT_HA_USER_DSP_ORDER_DESC = "SORT_HA_USER_DSP_ORDER_DESC";

	/**
	 * ソートタイプ－スタッフ表示順－店舗グループ（昇順）
	 */
	public static final String SORT_HA_USER_TENPO_GROUP_DSP_ORDER_ASC = "SORT_HA_USER_TENPO_GROUP_DSP_ORDER_ASC";

	/**
	 * ソートタイプ－スタッフ表示順－店舗グループ（降順）
	 */
	public static final String SORT_HA_USER_TENPO_GROUP_DSP_ORDER_DESC = "SORT_HA_USER_TENPO_GROUP_DSP_ORDER_DESC";


/*----------------------------------------------*/
/* プロパティファイル関連						*/
/*----------------------------------------------*/
	/**
	 * システム共通プロパティファイル名
	 */
	public static final String HM_PROP_PATH = "hm.properties";

	/**
	 * 自ホスト名
	 */
	public static final String HM_HOST_NAME = "hm.host.name";

	/**
	 * WEBアプリケーションルートKEY
	 */
	public static final String HM_WEBAPP_ROOT_PROPKEY = "hm.webapp.root";

	/**
	 * HmmkアプリケーションルートKEY
	 */
	public static final String HMMK_WEBAPP_ROOT_PROPKEY = "hm.webapp.kroot";

	/**
	 * HmmlアプリケーションルートKEY
	 */
	public static final String HMML_WEBAPP_ROOT_PROPKEY = "hm.webapp.lroot";

	/**
	 * HmmsアプリケーションルートKEY
	 */
	public static final String HMMS_WEBAPP_ROOT_PROPKEY = "hm.webapp.sroot";

	/**
	 * WEBアプリケーションルートKEY(HTTPS)
	 * ※LiveMembers携帯版は通常はhttpで、httpsを使用する場合はでこのURLを使用する。
	 */
	public static final String HM_WEBAPP_ROOT_PROPKEY_HTTPS = "hm.webapp.root.https";

	/**
	 * WEBアプリケーションルートKEY(HTTPS)
	 * ※この文字列が含まれているURLはhttpsへリダイレクトしない。
	 */
	public static final String HM_WEBAPP_ROOT_PROPKEY_HTTPS_IGNORE = "hm.webapp.root.https.ignore";

	/**
	 * システムデータルートKEY
	 */
	public static final String HM_DATA_ROOTDIR_PROPKEY = "hm.data.rootdir";

	/**
	 * システムデータURLルートKEY
	 */
	public static final String HM_DATA_ROOTURL_PROPKEY = "hm.data.rooturl";

	/**
	 * WEBログインルートKEY
	 */
	public static final String HM_LOGIN_ROOT_PROPKEY = "hm.login.root";

	/**
	 * WEBアプリケーションルートKEY
	 */
	public static final String HMMA_LOGIN_COOKIE_PATH_KEY = "hmma.login.cookie.path";

	/**
	 * 店舗グループを残す会社コードKEY
	 */
	public static final String HMMA_TENPOGROUP_COMPANY_PROPKEY = "hmma.tenpogroup.company";

	/**
	 * 予約メールシステム収容環境略称
	 */
	public static final String HMTL_RESERVATION_MAIL_SYSTEM = "hmtl.reservation.mail.system";

	/**
	 * 予約メールドメイン名
	 */
	public static final String HMTL_RESERVATION_MAIL_DOMAIN = "hmtl.reservation.mail.domain";

	/**
	 * エクスポートデータCSVファイル名
	 */
	public static final String EXPDATA_CSV_PATH = "expdata.csv";

	/**
	 * インポートデータCSVファイル名
	 */
	public static final String INPDATA_CSV_PATH = "inpdata.csv";

	/**
	 * エクスポート/インポート処理結果ファイル
	 */
	public static final String RESULT_TXT_PATH = "result.txt";

	/**
	 * メーリングリスト接続ホスト名
	 */
	public static final String HMMA_ML_LIST_HOST = "hmma.ml.list.host";

	/**
	 * メーリングリスト接続ユーザID
	 */
	public static final String HMMA_ML_LIST_USER = "hmma.ml.list.user";

	/**
	 * メーリングリスト接続パスワード
	 */
	public static final String HMMA_ML_LIST_PASSWORD = "hmma.ml.list.password";

	/**
	 * ImageMagickのパス
	 */
	public static final String HMMA_IMAGEMAGICK_PATH = "hmma.imagemagick.path";

	/**
	 * ImageMagickのHOST
	 */
	public static final String HMMA_IMAGEMAGICK_HOST = "hmma.imagemagick.host";

	/**
	 * ImageMagickのHOST
	 */
	public static final String HMMA_IMAGEMAGICK_PORT = "hmma.imagemagick.port";

	/**
	 * ImageMagickのUSER
	 */
	public static final String HMMA_IMAGEMAGICK_USER = "hmma.imagemagick.user";

	/**
	 * ImageMagickのPASS
	 */
	public static final String HMMA_IMAGEMAGICK_PASS = "hmma.imagemagick.password";

	/**
	 * APサーバでImageMagickを動作させるフラグ
	 * AWS上の環境でonにする（合わせてAPサーバにImageMagickのインストールが必要）
	 * 旧来のさくら環境ではoffにする（従来通りNFSサーバのImageMagickが起動される）
	 */
	public static final String HMMA_IMAGEMAGICK_RUN_ON_APSVR = "hmma.imagemagick.run.on.apsvr";

	/**
	 * DMゴシックフォント
	 */
	public static final String HMMA_DM_GOTHICFONT = "hmma.dm.gothic.font";

	/**
	 * DM明朝フォント
	 */
	public static final String HMMA_DM_MINCHOFONT = "hmma.dm.mincho.font";

	/**
	 * メルマガ空メール購読登録の待ち受けメールアカウント
	 */
	public static final String HMMA006_EMP_REG_MAIL_RECIVER_ACOUNT = "hmma006.emp.reg.mail.reciver.acount";

	/**
	 * メルマガ空メール購読登録の待ち受けメールアドレス
	 */
	public static final String HMMA006_EMP_REG_MAIL_RECIVER_ADDRESS = "hmma006.emp.reg.mail.reciver.address";

	/**
	 * メルマガ空メール購読登録の待ち受けメールアカウントのパスワード
	 */
	public static final String HMMA006_EMP_REG_MAIL_RECIVER_ACOUNT_PASS = "hmma006.emp.reg.mail.reciver.acount.pass";

	/**
	 * メルマガ空メール購読解約の待ち受けメールアカウント
	 */
	public static final String HMMA006_EMP_QUIT_MAIL_RECIVER_ACOUNT = "hmma006.emp.quit.mail.reciver.acount";

	/**
	 * メルマガ空メール購読解約の待ち受けメールアドレス
	 */
	public static final String HMMA006_EMP_QUIT_MAIL_RECIVER_ADDRESS = "hmma006.emp.quit.mail.reciver.address";

	/**
	 * メルマガ空メール購読解約の待ち受けメールアカウントのパスワード
	 */
	public static final String HMMA006_EMP_QUIT_MAIL_RECIVER_ACOUNT_PASS = "hmma006.emp.quit.mail.reciver.acount.pass";

	/**
	 * メルマガ宛先不明エラーの待ち受けメールアカウント
	 */
	public static final String HMMA006_ERR_MAIL_RECIVER_ACOUNT = "hmma006.err.mail.reciver.acount";

	/**
	 * メルマガ宛先不明エラーの待ち受けメールアドレス
	 */
	public static final String HMMA006_ERR_MAIL_RECIVER_ADDRESS = "hmma006.err.mail.reciver.address";

	/**
	 * メルマガ宛先不明エラーの待ち受けメールアカウントのパスワード
	 */
	public static final String HMMA006_ERR_MAIL_RECIVER_ACOUNT_PASS = "hmma006.err.mail.reciver.acount.pass";

	/**
	 * アップロードファイルの最大サイズ
	 */
	public static final String UPLOAD_FILE_SIZE_MAX = "upload.file.size.max";

	/**
	 * 営業分析機能 再来店分析のデフォルト期間
	 */
	public static final String HMMA02206_REVISIT_ANALYZE_MONTH_SPAN = "hmma02206.revisit.analyze.month.span";

	/* Add start n.shinki 日本ビューティ対応 */
   	/**
   	 * 日本ビューティ協会会社コード
   	 */
   	public static final String JAPAN_BEAUTY_COMPANYCD = "hmma.japanbeauty.company";
   	/* Add end n.shinki 日本ビューティ対応 */

	/**
	 * webappのパス
	 */
	public static final String WEBAPP_PATH_PROPKEY = "webapp.path";

	/**
	 * PostgreSQL(DB)のバージョン
	 */
	public static final String DB_VERSION = "hm.database.version";

	/**
	 * FQDN_NAME
	 */
	public static final String HM_FQDN_NAME = "hm.fqdn.name";

/*----------------------------------------------*/
/* CSSクラス名									*/
/*----------------------------------------------*/
	/**
	 * ヘッダーの色を指定するクラス名
	 */
	public static final String CLASS_THEADER = "theader";
	/**
	 * 偶数行の色を指定するクラス名
	 */
	public static final String CLASS_EVEN = "even";
	/**
	 * 奇数行の色を指定するクラス名
	 */
	public static final String CLASS_ODD = "table_alt";
	/**
	 * 最大値の行の色を指定するクラス名
	 */
	public static final String CLASS_MAX = "max";
	/**
	 * 休業日色を指定するクラス名(font)
	 */
	public static final String CLASS_HOLIDAY = "holiday";
	/**
	 * 土曜日の色を指定するクラス名(font)
	 */
	public static final String CLASS_SATURDAY = "saturday";
	/**
	 * 日曜日の色を指定するクラス名(font)
	 */
	public static final String CLASS_SUNDAY = "sunday";
	/**
	 * 平日の色を指定するクラス名(font)
	 */
	public static final String CLASS_WEEKDAY = "weekday";
	/**
	 * 行の色(白)を指定するクラス名
	 */
	public static final String CLASS_WHITE = "white";
	/**
	 * 一覧の中で選択された行の色を指定するクラス名
	 */
	public static final String CLASS_SELECT = "select";
	/**
	 * 一覧の中で編集済みの行の色を指定するクラス名
	 */
	public static final String CLASS_EDITED = "edited";
	/**
	 * バッチ等の処理が実行中の色を指定するクラス名
	 */
	public static final String CLASS_BOOT = "boot";
	/**
	 * バッチ等の処理でエラー発生を示す色を指定するクラス名
	 */
	public static final String CLASS_ERROR = "error";

	/**
	 * テーブルの行に右揃えを指定するクラス名
	 */
	public static final String CLASS_CELL_RIGHT = "cellRight ";

	/**
	 * テーブルのセルに右Border クラス名
	 */
	public static final String CLASS_RIGHT_BORDER = "rightBorder ";

	/**
	 * テーブルの行に偶数行の色を指定するクラス名
	 */
	public static final String CLASS_TABLE_ALT = "table_alt ";

	/**
	 * テーブルの行に休日の色を指定するクラス名
	 */
	public static final String CLASS_TABLE_HOLIDAY = "table_holiday ";

	/**
	 * テーブルの行に土曜日の色を指定するクラス名
	 */
	public static final String CLASS_TABLE_SAT = "table_sat ";

	/**
	 * テーブルの行に日曜日の色を指定するクラス名
	 */
	public static final String CLASS_TABLE_SUN = "table_sun ";

	/**
	 * テーブルの行に過去の物の色を指定するクラス名
	 */
	public static final String CLASS_TABLE_OLD_ITEM = "table_oldItem ";

	/**
	 * テーブルの行に赤色を指定するクラス名
	 */
	public static final String CLASS_TR_HILIGHT_RED = "trHilightRed ";

	/**
	 * テーブルの行に青色を指定するクラス名
	 */
	public static final String CLASS_TR_HILIGHT_BLUE = "trHilightBlue ";

	/**
	 * テーブルの行に黄色を指定するクラス名
	 */
	public static final String CLASS_TR_HILIGHT_YELLOW = "trHilightYellow ";

	/**
	 * テーブルの行にオレンジ色を指定するクラス名
	 */
	public static final String CLASS_TR_HILIGHT_ORANGE = "trHilightOrange ";

	/**
	 * テーブルの行に黄色を指定するクラス名
	 */
	public static final String CLASS_CELL_RANK_1 = "cellRank1 ";

	/**
	 * テーブルの行に黄色を指定するクラス名
	 */
	public static final String CLASS_CELL_RANK_2 = "cellRank2 ";

	/**
	 * テーブルの行に黄色を指定するクラス名
	 */
	public static final String CLASS_CELL_RANK_3 = "cellRank3 ";

//	/**
//	 * テーブルのセルに最大値の色を指定するクラス名 廃止→STYLE_MAXを使用
//	 */
//	public static final String CLASS_CELL_MAX = "cellMax ";

	/**
	 * テーブルのセルに合計値の色を指定するクラス名
	 */
	public static final String CLASS_CELL_TOTAL = "cellTotal ";

	/**
	 * 赤文字を指定するクラス名
	 */
	public static final String CLASS_F_RED = "fRed ";

	/**
	 * 選択状態を指定するクラス名
	 */
	public static final String CLASS_STAY = "stay ";

	/**
	 * 店舗グループのアイコンを指定するクラス名
	 */
	public static final String CLASS_ICO_GROUP = "icoGroup ";

	/**
	 * 単独店舗のアイコンを指定するクラス名
	 */
	public static final String CLASS_ICO_SHOP = "icoShop ";

	/**
	 * 最大値の色を指定するクラス名
	 */
	public static final String CLASS_TR_MAX = "trMax ";


	/**
	 * 最大値の色を指定するスタイル
	 */
	public static final String STYLE_MAX = "background:#fef266 !important; border-top:1px solid #d9ce4e; border-bottom:1px solid #d9ce4e; ";

	/**
	 * 時間項目のセルの色01
	 */
	public static final String CLASS_TIME01 = "time01 ";

	/**
	 * 時間項目のセルの色02
	 */
	public static final String CLASS_TIME02 = "time02 ";

	/**
	 * 時間項目のセルの色03
	 */
	public static final String CLASS_TIME03 = "time03 ";

	/**
	 * 時間項目のセルの色04
	 */
	public static final String CLASS_TIME04 = "time04 ";

	/**
	 * 時間項目のセルの色01(RightBorder)
	 */
	public static final String CLASS_TIME01_RIGHT_BORDER = "time01RightBorder ";

	/**
	 * 時間項目のセルの色02(RightBorder)
	 */
	public static final String CLASS_TIME02_RIGHT_BORDER = "time02RightBorder ";

	/**
	 * 時間項目のセルの色03(RightBorder)
	 */
	public static final String CLASS_TIME03_RIGHT_BORDER = "time03RightBorder ";

	/**
	 * 時間項目のセルの色04(RightBorder)
	 */
	public static final String CLASS_TIME04_RIGHT_BORDER = "time04RightBorder ";

	/**
	 * ソートのある箇所のクラス
	 */
	public static final String CLASS_SORT_SORT01 = "sort01 ";
	/**
	 * 昇順ソート中のクラス（CLASS_SORT_SORT01と一緒に使用）
	 */
	public static final String CLASS_SORT_UPPER = "Upper ";
	/**
	 * 降順ソート中のクラス（CLASS_SORT_SORT01と一緒に使用）
	 */
	public static final String CLASS_SORT_LOWER = "Lower ";

/*----------------------------------------------*/
/* 汎用マスタ　汎用コード						*/
/*----------------------------------------------*/
	/**
	 * 都道府県コード
	 */
	public static final String HCD_AREA_CD = "0000000001";
	/**
	 * 業種コード
	 */
	public static final String HCD_GYOUSYU_CD = "0000000002";
	/**
	 * 職業コード
	 */
	public static final String HCD_JOB_CD = "0000000003";
	/**
	 * 一覧件数指定コード
	 */
	public static final String HCD_LISTNUM_CD = "0000000004";
	/**
	 * オフィス区分
	 */
	public static final String HCD_OFFICE_KBN = "0000000005";
	/**
	 * 性別コード
	 */
	public static final String HCD_SEX_CD = "0000000006";
	/**
	 * 血液型コード
	 */
	public static final String HCD_BTYPE_CD = "0000000007";
	/**
	 * 顧客区分
	 */
	public static final String HCD_KOKYAKU_KBN = "0000000008";
	/**
	 * アドレス区分
	 */
	public static final String HCD_TARGET_KBN = "0000000009";
	/**
	 * 年代区分
	 */
	public static final String HCD_GENERATION_KBN = "0000000010";
	/**
	 * 配信ステータス（メルマガ配信）
	 */
	public static final String HCD_SEND_STATUS = "0000000011";
	/**
	 * 年収
	 */
	public static final String HCD_INCOME_KBN = "0000000012";
	/**
	 * 印刷向き
	 */
	public static final String HCD_PRINT_DEST_KBN = "0000000013";
	/**
	 * 切手スペース
	 */
	public static final String HCD_STAMP_SP_KBN = "0000000014";
	/**
	 * 有無
	 */
	public static final String HCD_UMU_KBN = "0000000015";
	/**
	 * 担当者役割
	 */
	public static final String HCD_TANTOU_ROLE_KBN = "0000000016";
	/**
	 * 契約区分
	 */
	public static final String HCD_KEIYAKU_KBN = "0000000017";
	/**
	 * フォントサイズ
	 */
	public static final String HCD_FONT_SIZE_KBN = "0000000018";
	/**
	 * DMフォント種類
	 */
	public static final String HCD_FONT_KBN = "0000000019";
	/**
	 * ダイナミックタスク制御コード
	 */
	public static final String HCD_DT_CTRL_CD = "0000000020";
	/**
	 * ダイナミックタスクステータス
	 */
	public static final String HCD_DT_STS = "0000000021";
	/**
	 * ログインユーザの最初に表示する顧客View
	 */
	public static final String HCD_INIT_KOKYAKU_VIEW = "0000000023";
	/**
	 * 販促ユーザ 権限
	 */
	public static final String HCD_USER_ROLE = "0000000024";
	/**
	 * アプリケーション利用アカウント数
	 */
	public static final String HCD_APP_ACCUNT = "0000000025";
	/**
	 * メールBOXサイズ
	 */
	public static final String HCD_MAIL_BOX_SIZE = "0000000026";
	/**
	 * メールアプリケーション数
	 */
	public static final String HCD_MAIL_APP_CNT = "0000000027";
	/**
	 * メールフォルダ数
	 */
	public static final String HCD_MAIL_FOLDER_CNT = "0000000028";
	/**
	 * 顧客管理レコード数
	 */
	public static final String HCD_KOKYAKU_RECORD_CNT = "0000000029";
	/**
	 * サービス区分
	 */
	public static final String HCD_SERVICE_KBN = "0000000030";
	/**
	 * 業者用業種コード
	 */
	public static final String HCD_GY_GYOUSYU_CD = "0000000031";
	/**
	 * ジョイントメール状況カラー
	 */
	public static final String HCD_MPS_COLOR = "0000000032";
	/**
	 * ジョイントメール振分条件
	 */
	public static final String HCD_MPD_COND = "0000000033";
	/**
	 * 顧客データエクスポートステータス（顧客管理）
	 */
	public static final String HCD_KOKYAKU_EXPORT_STATUS = "0000000034";
	/**
	 * 顧客データインポートステータス（顧客管理）
	 */
	public static final String HCD_KOKYAKU_INPORT_STATUS = "0000000035";
	/**
	 * 家族構成
	 */
	public static final String HCD_FAMILY_STRUCT = "0000000036";
	/**
	 * ポイント付与単価
	 */
	public static final String HCD_POINT_CREATE_PRICE = "0000000037";
	/**
	 * 曜日コード
	 */
	public static final String HCD_WEEK_CD = "0000000038";
	/**
	 * 他社連携 保険 続柄
	 */
	public static final String HCD_RELATIONSHIP_KBN = "0000000155";
	/**
	 * 他社連携 保険 負担割合
	 */
	public static final String HCD_BURDEN_RATIO_KBN = "0000000156";
	/**
	 * 他社連携レセコンコード
	 */
	public static final String HCD_OUTSIDE_REZEPT_CD = "0000000157";
	/**
	 * 他社連携レセコンコード HONET
	 */
	public static final String HCD_OUTSIDE_REZEPT_CD_HONET = "1";
	/**
	 * 他社連携レセコン 記号・番号の暗号化キー
	 */
	public static final String HCD_OUTSIDE_REZEPT_ENCRYPT_KEY = "0000000158";
	/**
	 * パスワード有効期限区分
	 */
	public static final String HCD_PASSVALID_KBN = "0010000001";
	/**
	 * ユーザ情報インポートタイプ
	 */
	public static final String HCD_HAUSER_IMPORT_TYPE = "0010000002";
	/**
	 * ユーザ情報インポートファイルの文字コード
	 */
	public static final String HCD_HAUSER_IMPORT_CHARSET = "0010000003";
	/**
	 * ユーザ情報インポート/エクスポートステータス
	 */
	public static final String HCD_HAUSER_IMPEXP_STS = "0010000004";
	/**
	 * メールデータインポートファイルの文字コード
	 */
	public static final String HCD_MAIL_IMPORT_CHARSET = "0160000001";
	/**
	 * メールデータインポート/エクスポートステータス
	 */
	public static final String HCD_MAIL_IMPEXP_STS = "0160000002";
	/**
	 * メールデータ開封状況
	 */
	public static final String HCD_MAIL_READ_STS = "0160000003";
	/**
	 * メール一覧 設定項目表示タブ
	 */
	public static final String HCD_MAIL_SETTING_KBN = "0160000004";
	/**
	 * メールインポートデータ 対象ファイル出力元メーラ
	 */
	public static final String HCD_IMPORT_DATA_OUT_MAILER = "0160000005";
	/**
	 * メールテンプレートデータインポートファイルの文字コード
	 */
	public static final String HCD_MAIL_TEMPLATE_IMPORT_CHARSET = "0160000006";
	/**
	 * メールテンプレートデータインポート/エクスポートステータス
	 */
	public static final String HCD_MAIL_TEMPLATE_IMPEXP_STS = "0160000007";
	/**
	 * ジョイントメール一覧件数指定コード
	 */
	public static final String HCD_MAIL_LISTNUM_CD = "0160000008";
	/**
	 * ジョイントメールデータ 検索対象項目コード
	 */
	public static final String HCD_MAIL_SEARCH_CONDITION_CD = "0160000009";
	/**
	 * ジョイントメール基本フォルダ
	 */
	public static final String HCD_MPF_STD = "0010600003";
	/**
	 * 契約作業状態
	 */
	public static final String HCD_KH_WORK_STAT = "0020100001";
	/**
	 * 契約作業種別
	 */
	public static final String HCD_KH_SYUBETU = "0020100002";
	/**
	 * 契約アプリサービス区分
	 */
	public static final String HCD_KH_SERVICE_KBN = "0020100003";
	/**
	 * 契約 支払形態
	 */
	public static final String HCD_KH_SHIHARAI_KBN = "0020100004";
	/**
	 * 契約 バッチ処理状況
	 */
	public static final String HCD_KH_BATCH_STAT = "0020100005";
	/**
	 * 契約 契約種別
	 */
	public static final String HCD_KH_KEIYAKU_SYUBETU = "0020100006";
	/**
	 * 担当営業受信メール区分
	 */
	public static final String HCD_TANTOU_EIGYOU_MAIL_KBN = "0030100001";
	/**
	 * メルマガ配信対象アドレス
	 */
	public static final String HCD_MG_TARGET_ADDRESS_KBN = "0040000001";
	/**
	 * メルマガ配信先区分
	 */
	public static final String HCD_MG_TARGET_KBN = "0040000002";
	/**
	 * メルマガ配信区分
	 */
	public static final String HCD_SMG_SEND_KBN = "0040000003";
	/**
	 * メルマガメール送信ステータス
	 */
	public static final String HCD_SMC_SEND_STS = "0040000004";
	/**
	 * メルマガ購読者セットアップステータス
	 */
	public static final String HCD_MG_RD_SETUP_STS = "0040000005";
	/**
	 * アンケート公開ステータス
	 */
	public static final String HCD_ENQ_OPEN_STS = "0130000001";
	/**
	 * アンケート設問区分
	 */
	public static final String HCD_ENQQ_QKBN = "0130000002";
	/**
	 * アンケート配信ステータス
	 */
	public static final String HCD_SENQ_SEND_STS = "0130000003";
	/**
	 * アンケート集計ステータス
	 */
	public static final String HCD_ENQ_TOTALING_STS = "0130000004";
	/**
	 * アンケート配信先区分
	 */
	public static final String HCD_SENQ_TARGET_KBN = "0130000005";
	/**
	 * アンケート配信区分
	 */
	public static final String HCD_SENQ_SEND_KBN = "0130000006";
	/**
	 * アンケートメール送信ステータス
	 */
	public static final String HCD_SEC_SEND_STS = "0130000007";
	/**
	 * アンケート公開タイプ
	 */
	public static final String HCD_ENQ_OPEN_TYPE = "0130000008";
	/**
	 * アンケート送信対象クライアント
	 */
	public static final String HCD_ENQ_SEND_CLIENT = "0130000009";
	/**
	 * アンケート回答クーポンメールfromメアド
	 */
	public static final String HCD_ENQ_COUPON_MAILADD = "0130000010";
	/**
	 * 顧客データエクスポート項目
	 */
	public static final String HCD_KOKYKU_EXPORT_COLUMN = "0170000001";
	/**
	 * 顧客情報インポートファイルの文字コード
	 */
	public static final String HCD_KOKYKU_IMPORT_ENCODE = "0170000002";
	/**
	 * 顧客情報インポート方法
	 */
	public static final String HCD_KOKYKU_IMPORT_TYPE = "0170000004";
	/**
	 * 商品情報インポート方法
	 */
	public static final String HCD_GOODS_IMPORT_TYPE = "0170000003";
	/**
	 * ユーザ情報インポート方法
	 */
	public static final String HCD_USER_IMPORT_TYPE = "0170000003";
	/**
	 * 商品グループ
	 */
	public static final String HCD_GOODS_GROUP = "0240000001";
	/**
	 * 原材料グループ
	 */
	public static final String HCD_MATERIAL_GROUP = "0240000002";
	/**
	 * タイムセール実施区分
	 */
	public static final String HCD_TSALE_OPE_KBN = "0240000003";
	/**
	 * ポイント区分
	 */
	public static final String HCD_GOODSPOINT_KBN = "0240000004";
	/**
	 * 商品情報インポート/エクスポートステータス
	 */
	public static final String HCD_GOODS_IMPEXP_STS = "0240000005";
	/**
	 * 商品情報インポートファイルの文字コード
	 */
	public static final String HCD_GOODS_IMPORT_CHARSET = "0240000006";
	/**
	 * 商品情報エクスポートステータス
	 */
	public static final String HCD_GOODS_EXPORT_STS = "0240000008";
	/**
	 * 売掛入金種別
	 */
	public static final String HCD_DEPOSIT_KIND = "0240000009";

	/**
	 * 消費者種別（POS年代種別）
	 */
	public static final String HCD_CONSUMER_KBN = "0000000040";

	/**
	 * 消費者種別（POS団体種別）
	 */
	public static final String HCD_CONSUMER_GROUP_KBN = "0000000082";

	/**
	 * ラベル枚数（文字列。面）
	 */
	public static final String HCD_LABEL_CNT = "0000000041";

	/**
	 * ラベル枚数（数値）
	 */
	public static final String HCD_LABEL_CNT_NUM = "0000000097";

	/**
	 * メルマガ登録完了fromメアド
	 */
	public static final String HCD_MAIL_MAGAZINE_COMP_MAILADD = "0000000042";

	/**
	 * POPの倍率
	 */
	public static final String HCD_POP_RATIO = "0000000043";

	/**
	 * POP特殊文字
	 */
	public static final String HCD_POP_SPECIAL_STRING = "0000000044";

	/**
	 * POS天候区分
	 */
	public static final String HCD_POS_WEATHER = "0000000045";

	/**
	 * 携帯メールドメイン一覧
	 */
	public static final String HCD_MOBILE_MAIL = "0000000046";

	/**
	 * 年コード
	 */
	public static final String HCD_YEAR_CD = "0000000047";

	/**
	 * 月コード
	 */
	public static final String HCD_MONTH_CD = "0000000048";

	/**
	 * 日コード
	 */
	public static final String HCD_DAY_CD = "0000000049";

	/**
	 * メール配信時間（時）コード
	 */
	public static final String HCD_SEND_HOUR_CD = "0000000060";

	/**
	 * メール配信時間（分）コード
	 */
	public static final String HCD_SEND_MIN_CD = "0000000061";

	/**
	 * メルマガ配信追加数コード
	 */
	public static final String HCD_MAILMAGA_ADD_CNT = "0000000062";

	/**
	 * 携帯メール送信待ち時間
	 */
	public static final String HCD_MAIL_WAIT_SEC = "0000000063";

	/**
	 * 顧客インポート項目
	 */
	public static final String HCD_KOKYAKU_COLUMN = "0000000065";

	/**
	 * 来店動機コード
	 */
	public static final String HCD_RAITEN_CD = "0000000001";

	/**
	 * ニュースレター配信区分
	 */
	public static final String HCD_NEWS_LETTER_SEND_KBN = "0000000064";

	/**
	 * FLコストコード
	 */
	public static final String FL_COST_CD = "0000000066";

	/**
	 * 重要度区分
	 */
	public static final String HCD_IMPORTANT_KBN = "0000000067";

	/**
	 * 公開区分
	 */
	public static final String HCD_OPEN_KBN = "0000000068";

	/**
	 * 繰り返し
	 */
	public static final String HCD_LOOP_KBN = "0000000070";

	/**
	 * 拘束時間
	 */
	public static final String HCD_RESTRICTION_TIME = "0000000071";

	/**
	 * 時間（分単位を15分刻み 00-45）
	 */
	public static final String HCD_15_MINUTE_INTERVAL = "0000000077";

	/**
	 * 会う人 入力区分
	 */
	public static final String HCD_MEETING_PERSON_INPUT_KBN = "0000000078";

	/**
	 * ToDo繰り越し区分
	 */
	public static final String HCD_TI_TAKE_OVER_KBN = "0000000079";

	/**
	 * 時間（分単位を5分刻み 5-60）
	 */
	public static final String HCD_5_MINUTE_INTERVAL = "0000000080";

	/**
	 * ユーザインポート項目
	 */
	public static final String HCD_HA_USER_COLUMN = "0000000083";

	/**
	 * アンケートの回答表示順序
	 */
	public static final String HCD_ENQ_ANS_DISP_ORDER_COLUMN = "0000000084";

	/**
	 * アンケートの質問表示順序
	 */
	public static final String HCD_ENQ_QES_DISP_ORDER_COLUMN = "0000000085";

	/**
	 * レコメンド分析（客層別注文傾向）の表示順位
	 */
	public static final String HCD_ANA_REC_DISP_RANK = "0000000086";

	/**
	 * POS区分
	 */
	public static final String HCD_POS_KBN = "0000000087";

	/**
	 * POS 時間 00:00～23:50
	 */
	public static final String HCD_POS_TIME  = "0000000088";

	/**
	 * DTPデザイン縦横
	 */
	public static final String HCD_DTP_DESINE_TATE  = "0000000089";

	/**
	 * アイデア・要望の受付
	 * アプリ名
	 */
	public static final String HCD_SMG_APP_NAME  = "0000000090";

	/**
	 * アイデア・要望の受付
	 * カテゴリ
	 */
	public static final String HCD_SMG_CATEGORY  = "0000000091";

	/**
	 * 予約メール事前通知日数
	 */
	public static final String HCD_KYA_RESERVATION_MAIL_DAYS  = "0000000092";

	/**
	 * 売上インポート項目
	 */
	public static final String HCD_SALES_COLUMN = "0000000093";

	/**
	 * 売上明細インポート項目
	 */
	public static final String HCD_SALES_DETAIL_COLUMN = "0000000094";

	/**
	 * 祝日
	 */
	public static final String HCD_PUBLIC_HOLIDAY = "0000000095";

	/**
	 * 売上区分
	 */
	public static final String HCD_GOODS_SALES_KBN = "0000000096";

	/**
	 * 機能制限
	 */
	public static final String HCD_APP_FUNCTION_CTRL = "0000000099";

	/**
	 * 顧客グループの項目型
	 */
	public static final String HCD_KOKYAKU_GRP_ITEM_ATTRI = "0000000100";

	/**
	 * ECサイトの契約、顧客グループ項目使用可（ECの契約作るまで、これで判断）
	 */
	public static final String HCD_EC_SERVICE_KEIYAKU = "0000000101";

	/**
	 * 顧客グループの通知検索月ごと
	 */
	public static final String HCD_KOKYAKU_GRP_NOTICE_BY_MONTH = "0000000102";

	/**
	 * 顧客グループの通知検索年ごと
	 */
	public static final String HCD_KOKYAKU_GRP_NOTICE_BY_YEAR = "0000000103";

	/**
	 * クレジット決済方法
	 */
	public static final String HCD_CREDIT_SETTLE_METHOD = "0000000104";

	/**
	 * EC購入商品状態
	 */
	public static final String HCD_EC_SALES_GOODS_STATUS = "0000000105";

	/**
	 * RF分析（一ヶ月）
	 */
	public static final String HCD_RF_1_MONTH = "0000000106";

	/**
	 * チケット（回数券）区分
	 */
	public static final String HCD_GDS_TICKET_KBN  = "0000000108";

	/**
	 * 特別割引範囲
	 */
	public static final String HCD_SPECIAL_DISCOUNT_RANGE = "0000000109";

	// ** St-muka **
	/**
	 * 割引範囲
	 */
	public static final String HCD_DISCOUNT_TICKET_SYU = "0000000109";
	// ** Ed-muka **

	/**
	 * 帳票区分
	 */
	public static final String HCD_GDS_REPORT_KBN = "0000000110";

	/**
	 * 電子マネー・クレジットカード種類
	 */
	public static final String HCD_CARD_KBN = "0000000111";

	/**
	 * 商品券種類
	 */
	public static final String HCD_TICKET_KBN = "0000000116";

	/**
	 * 機種区分
	 */
	public static final String HCD_MODEL_KBN = "0000000112";

	/**
	 * 表示アプリ除外リスト
	 *
	 * WEB管理ページの「設定」-「表示の設定」の「１．最初に表示するアプリケーション」に表示しないアプリケーション
	 */
	public static final String HCD_REMOVE_SERVICE_CD = "0000000113";

	/**
	 * 商品インポート項目
	 */
	public static final String HCD_GOODS_COLUMN = "0000000114";

	/**
	 * 休日設定期間
	 */
	public static final String HCD_AVAILABLE_RESERVE_TERM = "0000000115";

	/**
	 * 簡易登録顧客削除猶予区分
	 */
	public static final String HCD_SIMPLE_KYA_DEL_GRACE_PERIOD_KBN = "0000000117";

	/**
	 * 売掛残金インポート項目
	 */
	public static final String HCD_RECEIVABLE_COLUMN = "0000000120";

	/**
	 * 税区分
	 */
	public static final String HCD_TAX_KBN = "0000000121";

	/**
	 * 診療区分
	 */
	public static final String HCD_MEDICAL_KBN = "0000000130";

	/**
	 * 実費・物販区分
	 */
	public static final String HCD_ACTUAL_EXPENSE_GOODS_SALE_KBN = "0000000131";

	/**
	 * 項目区分
	 */
	public static final String HCD_KOUMOKU_KBN = "0000000154";

	/**
	 * 幹部フラグ
	 */
	public static final String HCD_KANBU_FLG = "0000000155";

	/**
	 * iOS端末名
	 */
	public static final String HCD_IOS_DEVICE_NAME = "0000000162";

	// 20140616 ADD T.Ohuchi
	/**
	 * ブランド選択 (未選択状態：選択してください)
	 */
	public static final String HCD_NOT_CARD_BRAND = "0300000000";

	/**
	 * ブランド (クレジットカード)
	 */
	public static final String HCD_CARD_BRAND = "0300000001";

	/**
	 * 分割回数　VISAクレジットカード
	 */
	public static final String HCD_VISA_CARD_COUNT = "0300000100";

	/**
	 * 分割回数　MasterCardクレジットカード
	 */
	public static final String HCD_MASTER_CARD_COUNT = "0300000200";

	/**
	 * 分割回数　JCBクレジットカード
	 */
	public static final String HCD_JCB_CARD_COUNT = "0300000300";

	/**
	 * 分割回数　AmericanExpressクレジットカード
	 */
	public static final String HCD_AMERICANEXP_CARD_COUNT = "0300000400";

	/**
	 * 分割回数　DinersClubInternationalクレジットカード
	 */
	public static final String HCD_DINERSCLUB_CARD_COUNT = "0300000500";

	/**
	 * カスタマイズ予約受付票商品一覧
	 */
	public static final String HCD_CUSTOMIZE_RESRVATION_RECEPT_GOODS = "0280400001";

	/**
	 * フレキシブルコースチケット設定
	 */
	public static final String HCD_FLEXIBLE_COURSE_TICKET_SETTING = "024C400001";

	/**
	 * 概要書面・契約書 お支払方法区分
	 */
	public static final String HCD_CONTRACT_ISSUE_PAYMENT_KBN = "0283100001";

	/**
	 * 前受機能　前受機能をONにする場合に設定する
	 */
	public static final String HM_MAEUKE_SERVICE_ON = "MAEUKE_SERVICE";

	/**
	 * クレジットカードリーダーの種類
	 */
	public static final String HCD_CREDIT_CARD_READER_TYPE = "090D700001";

	/**
	 * 3Dセキュアバージョン(ベリトランス)
	 */
	public static final String HCD_3DSECURE_VERSION_VERITRANS = "0900000001";

	/**
	 * 3Dセキュアバージョン(イプシロン)
	 */
	public static final String HCD_3DSECURE_VERSION_EPSILON = "0900000002";

	/*----------------------------------------------*/
	/* 汎用マスタ　アイテムコード（共通）			*/
	/*----------------------------------------------*/
	/**
	 * アドレス区分(PC)
	 */
	public static final String MAK_KBN_PC = "1";
	/**
	 * アドレス区分(モバイル)
	 */
	public static final String MAK_KBN_MB = "2";
	/**
	 * 性別(男)
	 */
	public static final String SEX_MAN = "1";
	/**
	 * 性別(女)
	 */
	public static final String SEX_WOMAN = "2";
	/**
	 * 性別(その他)
	 */
	public static final String SEX_OTHER = "9";
	/**
	 * 担当者役割区分(営業)
	 */
	public static final String TANTOU_ROLE_KBN_EIGYO = "1";
	/**
	 * 担当者役割区分(経理)
	 */
	public static final String TANTOU_ROLE_KBN_KEIRI = "2";
	/**
	 * 担当者役割区分(メンテナンス)
	 */
	public static final String TANTOU_ROLE_KBN_MAINTE = "3";
	/**
	 * 契約種別(新規)
	 */
	public static final String KH_SYUBETU_NEW = "1";
	/**
	 * 契約種別(追加・解除)
	 */
	public static final String KH_SYUBETU_EDIT = "2";
	/**
	 * 契約アプリサービス区分(追加)
	 */
	public static final String KEIYAKU_SERVICE_KBN_ADD = "1";
	/**
	 * 契約アプリサービス区分(解除)
	 */
	public static final String KEIYAKU_SERVICE_KBN_DEL = "2";
	/**
	 * 契約作業状態(未処理)
	 */
	public static final String KH_WORK_STAT_YET = "1";
	/**
	 * 契約作業状態(処理中)
	 */
	public static final String KH_WORK_STAT_MID = "2";
	/**
	 * 契約作業状態(処理済)
	 */
	public static final String KH_WORK_STAT_END = "3";
	/**
	 * 契約区分(契約済み)
	 */
	public static final String KH_KBN_KEIYAKU = "1";
	/**
	 * 契約区分(試用期間)
	 */
	public static final String KH_KBN_TRIAL = "2";
	/**
	 * 契約区分(解約)
	 */
	public static final String KH_KBN_END = "3";
	/**
	 * 契約区分(Groony社内用)
	 */
	public static final String KH_KBN_GROONY = "4";
	/**
	 * 契約区分(デモ用)
	 */
	public static final String KH_KBN_DEMO = "5";
	/**
	 * DMフォント(明朝体)
	 */
	public static final String DM_FONT_MIN = "1";
	/**
	 * DMフォント(ゴシック体)
	 */
	public static final String DM_FONT_HEISEI_GO = "3";
	/**
	 * 契約 支払形態(集金)
	 */
	public static final String KH_SHIHARAI_KBN_SYUKIN = "1";
	/**
	 * 契約 支払形態(振込)
	 */
	public static final String KH_SHIHARAI_KBN_FURIKOMI = "2";
	/**
	 * 契約 支払形態(振替)
	 */
	public static final String KH_SHIHARAI_KBN_FURIKAE = "3";
	/**
	 * 契約 支払形態(コンビニ)
	 */
	public static final String KH_SHIHARAI_KBN_CONVENI = "4";
	/**
	 * 契約バッチ処理状況(更新処理中)
	 */
	public static final String KH_BATCH_STAT_UPD = "1";
	/**
	 * 契約バッチ処理状況(更新処理エラー)
	 */
	public static final String KH_BATCH_STAT_UPDERROR = "2";
	/**
	 * 契約バッチ処理状況(削除処理中)
	 */
	public static final String KH_BATCH_STAT_DEL = "3";
	/**
	 * 契約バッチ処理状況(削除処理エラー)
	 */
	public static final String KH_BATCH_STAT_DELERROR = "4";
	/**
	 * 契約バッチ処理状況(追加・解約処理待ち)
	 */
	public static final String KH_BATCH_STAT_WAIT = "5";
	/**
	 * 契約 契約種別（本契約）
	 */
	public static final String KH_KEIYAKU_SYUBETU_REAL = "1";
	/**
	 * 契約 契約種別（無料お試し）
	 */
	public static final String KH_KEIYAKU_SYUBETU_PRE = "2";
	/**
	 * ユーザ個別使用サービスグループ サービスグループ(HMMAアプリケーション)
	 */
	public static final String USG_SVG_HMMA_APP= "1";
	/**
	 * ユーザ個別使用サービスグループ サービスグループ(HMMA管理)
	 */
	public static final String USG_SVG_HMMA_MANAGE= "2";
	/**
	 * 担当営業者メール受信区分(問合せ)
	 */
	public static final String TA_MAIL_KBN_TOIAWASE= "1";
	/**
	 * 担当営業者メール受信区分(ご意見ご要望)
	 */
	public static final String TA_MAIL_KBN_GOIKEN= "2";
	/**
	 * 担当営業者メール受信区分(掲載依頼)
	 */
	public static final String TA_MAIL_KBN_KEISAI= "3";
	/**
	 * 担当営業者メール受信区分(販売依頼)
	 */
	public static final String TA_MAIL_KBN_HANBAI= "4";
	/**
	 * 担当営業者メール受信区分(契約報告)
	 */
	public static final String TA_MAIL_KBN_KEIYAKU= "5";
	/**
	 * 販促ユーザ権限（一般）
	 */
	public static final String USER_ROLE_NORMAL= "1";
	/**
	 * 販促ユーザ権限（管理者）
	 */
	public static final String USER_ROLE_ADMIN= "2";
	/**
	 * 販売促進アプリアカウント区分(10人未満)
	 */
	public static final int APP_ACCUNT_KUBN_S= 1;
	/**
	 * 販売促進アプリアカウント区分(10人以上)
	 */
	public static final int APP_ACCUNT_KUBN_B= 2;
	/**
	 * 販売促進アプリアカウント区分(10人以上)
	 */
	public static final int SERVICE_CD_MAILE_PRO= 5;
	/**
	 * サービス区分(アプリ)
	 */
	public static final String SERVICE_KBN_APP = "1";
	/**
	 * サービス区分(オプション)
	 */
	public static final String SERVICE_KBN_OPTION = "2";
	/**
	 * アプリケーション利用アカウント数(1～3人)
	 */
	public static final String APP_ACCUNT_KBN_3 = "1";
	/**
	 * アプリケーション利用アカウント数(4～6人)
	 */
	public static final String APP_ACCUNT_KBN_6 = "2";
	/**
	 * アプリケーション利用アカウント数(7～9人)
	 */
	public static final String APP_ACCUNT_KBN_9 = "3";
	/**
	 * メールアプリケーション数(5人)
	 */
	public static final String MAIL_APP_ACCUNT_KBN_5 = "1";
	/**
	 * メールアプリケーション数(10人)
	 */
	public static final String MAIL_APP_ACCUNT_KBN_10 = "2";
	/**
	 * メールアプリケーション数(15人)
	 */
	public static final String MAIL_APP_ACCUNT_KBN_15 = "3";
	/**
	 * メールアプリケーション数(20人)
	 */
	public static final String MAIL_APP_ACCUNT_KBN_20 = "4";
	/**
	 * メールアプリケーション数(25人)
	 */
	public static final String MAIL_APP_ACCUNT_KBN_25 = "5";
	/**
	 * メールアプリケーション数(30人)
	 */
	public static final String MAIL_APP_ACCUNT_KBN_30 = "6";
	/**
	 * メールアプリケーション数(35人)
	 */
	public static final String MAIL_APP_ACCUNT_KBN_35 = "7";
	/**
	 * メールアプリケーション数(40人)
	 */
	public static final String MAIL_APP_ACCUNT_KBN_40 = "8";
	/**
	 * メールBOXサイズ(500M)
	 */
	public static final String MAIL_BOX_SIZE_KBN_500M = "1";
	/**
	 * メールBOXサイズ(1G)
	 */
	public static final String MAIL_BOX_SIZE_KBN_1G = "2";
	/**
	 * メールBOXサイズ(1.5G)
	 */
	public static final String MAIL_BOX_SIZE_KBN_1_5G = "3";
	/**
	 * メールBOXサイズ(2G)
	 */
	public static final String MAIL_BOX_SIZE_KBN_2G = "4";
	/**
	 * メールBOXサイズ(2.5G)
	 */
	public static final String MAIL_BOX_SIZE_KBN_2_5G = "5";
	/**
	 * メールBOXサイズ(3G)
	 */
	public static final String MAIL_BOX_SIZE_KBN_3G = "6";
	/**
	 * メールBOXサイズ(5G)
	 */
	public static final String MAIL_BOX_SIZE_KBN_5G = "7";
	/**
	 * メールBOXサイズ(10G)
	 */
	public static final String MAIL_BOX_SIZE_KBN_10G = "8";
	/**
	 * メールBOXサイズ(15G)
	 */
	public static final String MAIL_BOX_SIZE_KBN_15G = "9";
	/**
	 * メールBOXサイズ(20G)
	 */
	public static final String MAIL_BOX_SIZE_KBN_20G = "10";
	/**
	 * メールBOXサイズ(25G)
	 */
	public static final String MAIL_BOX_SIZE_KBN_25G = "11";
	/**
	 * メールBOXサイズ(30G)
	 */
	public static final String MAIL_BOX_SIZE_KBN_30G = "12";
	/**
	 * ジョイントメール基本フォルダ(受信)
	 */
	public static final String MPF_STD_REC = "1";
	/**
	 * ジョイントメール基本フォルダ(送信)
	 */
	public static final String MPF_STD_SEND = "2";
	/**
	 * ジョイントメール基本フォルダ(ごみ箱)
	 */
	public static final String MPF_STD_GARBAGE_BOX  = "4";
	/**
	 * ジョイントメール振分条件(差出人)
	 */
	public static final String MPD_COND_SENDER  = "1";
	/**
	 * ジョイントメール振分条件(宛先)
	 */
	public static final String MPD_COND_TO  = "2";
	/**
	 * ジョイントメール振分条件(件名)
	 */
	public static final String MPD_COND_SUBJECT  = "3";
	/**
	 * ジョイントメール振分条件(本文)
	 */
	public static final String MPD_COND_BODY  = "4";
	/**
	 * ジョイントメール振分条件(CC)
	 */
	public static final String MPD_COND_CC  = "5";
	/**
	 * ジョイントメール振分条件(メールグループ)
	 */
	public static final String MPD_COND_MAIL_GROUP  = "6";

	/**
	 * 顧客区分(個人)
	 */
	public static final String KYA_KBN_KOJIN = "1";

	/**
	 * 顧客区分(企業)
	 */
	public static final String KYA_KBN_KIGYO = "2";

	/**
	 * DM表示住所(個人)
	 */
	public static final String DM_KYA_ADD_KBN_KOJIN = "1";

	/**
	 * DM表示住所(勤務先)
	 */
	public static final String DM_KYA_ADD_KBN_KINMU = "2";

	/**
	 * DM用紙(定形はがき)
	 */
	public static final String DM_HAGAKI = "1";

	/**
	 * DM用紙(封筒)
	 */
	public static final String DM_FUUTOU = "2";

	/**
	 * DM用紙(宛名シール)
	 */
	public static final String DM_SHIIRU = "3";

	/**
	 * DM用紙(ユーザ定義用紙)
	 */
	public static final String DM_USER_PAPER = "user_paper";

	/**
	 * DM用紙(宛名シール１０面（2列×5段）)
	 */
	public static final String DM_SHIIRU_10MEN = "dm11";

	/**
	 * DM用紙(宛名シール１２面（2列×6段）)
	 */
	public static final String DM_SHIIRU_12MEN = "dm12";

	/**
	 * DM用紙(宛名シール14面（2列×7段）)
	 */
	public static final String DM_SHIIRU_14MEN = "dm13";

	/**
	 * DM用紙(宛名シール16面（2列×8段）)
	 */
	public static final String DM_SHIIRU_16MEN = "dm14";

	/**
	 * DM用紙(宛名シール15面（3列×5段）)
	 */
	public static final String DM_SHIIRU_15MEN_THREE = "dm15";

	/**
	 * DM用紙(宛名シール18面（3列×6段）)
	 */
	public static final String DM_SHIIRU_18MEN_THREE = "dm16";

	/**
	 * DM用紙(宛名シール21面（3列×7段）)
	 */
	public static final String DM_SHIIRU_21MEN_THREE = "dm17";

	/**
	 * DM用紙(宛名シール24面（3列×8段）)
	 */
	public static final String DM_SHIIRU_24MEN_THREE = "dm18";

	/**
	 * 顧客用途(基本情報)
	 */
	public static final String INIT_KOKYAKU_YOUTO_KIHON = "0";

	/**
	 * 顧客用途(メルマガ用)
	 */
	public static final String INIT_KOKYAKU_YOUTO_MG = "1";

	/**
	 * 顧客用途(DM用)
	 */
	public static final String INIT_KOKYAKU_YOUTO_DM = "2";

	/**
	 * 顧客用途(アンケート用)
	 */
	public static final String INIT_KOKYAKU_YOUTO_ENQ = "4";

	/**
	 * 顧客用途(ジョイントメール用)
	 */
	public static final String INIT_KOKYAKU_YOUTO_PRO = "5";

	/**
	 * 顧客用途(売上管理用)
	 */
	public static final String INIT_KOKYAKU_YOUTO_URIAGE = "9";

	/**
	 * ジョイントメール状況カラー(黒)
	 */
	public static final String MPS_COLOR_BLACK = "1";
	/**
	 * ジョイントメール状況カラー(赤)
	 */
	public static final String MPS_COLOR_RED = "2";
	/**
	 * ジョイントメール状況カラー(青)
	 */
	public static final String MPS_COLOR_BLUE = "3";
	/**
	 * ジョイントメール状況カラー(緑)
	 */
	public static final String MPS_COLOR_GREEN = "4";
	/**
	 * ジョイントメール状況カラー(オレンジ)
	 */
	public static final String MPS_COLOR_ORANGE = "5";
	/**
	 * ジョイントメール状況カラー(黄色)
	 */
	public static final String MPS_COLOR_YELLOW = "6";
	/**
	 * ジョイントメール状況カラー(グレー)
	 */
	public static final String MPS_COLOR_GRAY = "7";
	/**
	 * ジョイントメール状況カラー(茶)
	 */
	public static final String MPS_COLOR_BROWN = "8";
	/**
	 * 最初に表示するアプリ画面(顧客一覧)
	 */
	public static final String INIT_PART_KOKYAKU = "hmma_hmma017_hmma01700";

	/**
	 * パスワード有効期限区分(無期限)
	 */
	public static final String PV_PERIODKBN_NO = "1";
	/**
	 * パスワード有効期限区分(期限あり[警告])
	 */
	public static final String PV_PERIODKBN_WARN = "2";
	/**
	 * パスワード有効期限区分(期限あり[強制])
	 */
	public static final String PV_PERIODKBN_ENFORCE = "3";
	/**
	 * POS ポイント付与方法(合計支払い金額)
	 */
	public static final String POINT_TARGET_ACCOUNT = "1";
	/**
	 * POS ポイント付与方法(商品ごと支払金額)
	 */
	public static final String POINT_TARGET_GOODS = "2";
	/**
	 * POS ポイント付与方法(来店ごと)
	 */
	public static final String POINT_TARGET_VISIT = "3";
	/**
	 * POS ポイント付与単価区分(円)
	 */
	public static final String POINT_CREATE_PRICE = "1";
	/**
	 * POS ポイント付与単価区分(％)
	 */
	public static final String POINT_CREATE_PERCENT = "2";

	/**
	 * pos システム有効期限
	 */
	public static final Integer POINT_SYSTEM_HAKOUKIGEN_YUKO = 1;
	/**
	 * pos システム有効無期限
	 */
	public static final Integer POINT_SYSTEM_HAKOUKIGEN_MUKO = 1;


	/**
	 * 一括、登録・更新
	 */
	public static final String REGISTER_ALL = "0";
	/**
	 * 店舗ごと、登録・更新
	 */
	public static final String REGISTER_UNIT = "1";

	/**
	 * 商品ポイント設定区分（設定なし）
	 */
	public static final String GOODS_POINTKBN_NO= "0";
	/**
	 * 商品ポイント設定区分（自動）
	 */
	public static final String GOODS_POINTKBN_AUTO= "1";
	/**
	 * 商品ポイント設定区分（手動）
	 */
	public static final String GOODS_POINTKBN_MANUAL= "2";
	/**
	 * セール金額設定区分（金額設定）
	 */
	public static final String GOODS_SALEPRICEKBN_PRICE= "1";
	/**
	 * セール金額設定区分（割引率設定）
	 */
	public static final String GOODS_SALEPRICEKBN_PERCENT= "2";
	/**
	 * タイムセール金額設定区分（金額設定）
	 */
	public static final String GOODS_TSALEPRICEKBN_PRICE= "1";
	/**
	 * タイムセール金額設定区分（割引率設定）
	 */
	public static final String GOODS_TSALEPRICEKBN_PERCENT= "2";
	/**
	 * 商品管理　タイムセール実施区分（毎日）
	 */
	public static final String GOODS_TSALEOPEKBN_DAY = "1";
	/**
	 * 商品管理　タイムセール実施区分（曜日指定）
	 */
	public static final String GOODS_TSALEOPEKBN_WEEK = "2";
	/**
	 * 商品管理　タイムセール実施区分（期間指定）
	 */
	public static final String GOODS_TSALEOPEKBN_TERM = "3";
	/**
	 * 商品管理　インポートタイプ（上書きモード）
	 */
	public static final String GOODS_IMPORTTYPE_OVERWRITE = "1";
	/**
	 * 商品管理　インポートタイプ（スキップモード）
	 */
	public static final String GOODS_IMPORTTYPE_NOTOVERWRITE = "2";

	/**
	 * 曜日（日曜日）
	 */
	public static final String WEEK_SUNDAY = "1";
	/**
	 * 曜日（月曜日）
	 */
	public static final String WEEK_MONDAY = "2";
	/**
	 * 曜日（火曜日）
	 */
	public static final String WEEK_TUESDAY = "3";
	/**
	 * 曜日（水曜日）
	 */
	public static final String WEEK_WEDNESDAY = "4";
	/**
	 * 曜日（木曜日）
	 */
	public static final String WEEK_THURSDAY = "5";
	/**
	 * 曜日（金曜日）
	 */
	public static final String WEEK_FRIDAY = "6";
	/**
	 * 曜日（土曜日）
	 */
	public static final String WEEK_SATURDAY = "7";

	/**
	 * 曜日（日曜日）
	 */
	public static final String WEEK_NAME_SUNDAY = "日曜日";
	/**
	 * 曜日（月曜日）
	 */
	public static final String WEEK_NAME_MONDAY = "月曜日";
	/**
	 * 曜日（火曜日）
	 */
	public static final String WEEK_NAME_TUESDAY = "火曜日";
	/**
	 * 曜日（水曜日）
	 */
	public static final String WEEK_NAME_WEDNESDAY = "水曜日";
	/**
	 * 曜日（木曜日）
	 */
	public static final String WEEK_NAME_THURSDAY = "木曜日";
	/**
	 * 曜日（金曜日）
	 */
	public static final String WEEK_NAME_FRIDAY = "金曜日";
	/**
	 * 曜日（土曜日）
	 */
	public static final String WEEK_NAME_SATURDAY = "土曜日";
	/**
	 * 拘束時間
	 */
	public static final String SCH_RESTRICTION_TIME_30 = "1";
	/**
	 * 拘束時間
	 */
	public static final String SCH_RESTRICTION_TIME_60 = "2";
	/**
	 * 拘束時間
	 */
	public static final String SCH_RESTRICTION_TIME_90 = "3";
	/**
	 * 拘束時間
	 */
	public static final String SCH_RESTRICTION_TIME_120 = "4";
	/**
	 * 拘束時間
	 */
	public static final String SCH_RESTRICTION_TIME_150 = "5";
	/**
	 * 拘束時間
	 */
	public static final String SCH_RESTRICTION_TIME_180 = "6";
	/**
	 * 拘束時間
	 */
	public static final String SCH_RESTRICTION_TIME_210 = "7";
	/**
	 * 拘束時間
	 */
	public static final String SCH_RESTRICTION_TIME_240 = "8";
	/**
	 * 拘束時間
	 */
	public static final String SCH_RESTRICTION_TIME_270 = "9";
	/**
	 * 拘束時間
	 */
	public static final String SCH_RESTRICTION_TIME_300 = "10";

	/**
	 * 顧客年代（14歳以下）
	 */
	public static final String KYA_NENDAI_UNDER_14 = "1";
	/**
	 * 顧客年代（15歳～19歳）
	 */
	public static final String KYA_NENDAI_15_19 = "2";
	/**
	 * 顧客年代（20歳～29歳）
	 */
	public static final String KYA_NENDAI_20_29 = "3";
	/**
	 * 顧客年代（30歳～45歳）
	 */
	public static final String KYA_NENDAI_30_45 = "4";
	/**
	 * 顧客年代（46歳～65歳）
	 */
	public static final String KYA_NENDAI_46_65 = "5";
	/**
	 * 顧客年代（66歳以上）
	 */
	public static final String KYA_NENDAI_OVER_66 = "6";

	/**
	 * 休日設定期間 1ヶ月（30日）
	 */
	public static final String AVAILABLE_RESERVE_TERM_30 = "30";

	/**
	 * 休日設定期間 1ヶ月（60日）
	 */
	public static final String AVAILABLE_RESERVE_TERM_60 = "60";

	/**
	 * 休日設定期間 1ヶ月（90日）
	 */
	public static final String AVAILABLE_RESERVE_TERM_90 = "90";

	/**
	 * 休日設定期間 1ヶ月（120日）
	 */
	public static final String AVAILABLE_RESERVE_TERM_120 = "120";

	/**
	 * 休日設定期間 1ヶ月（150日）
	 */
	public static final String AVAILABLE_RESERVE_TERM_150 = "150";

	/**
	 * 休日設定期間 1ヶ月（180日）
	 */
	public static final String AVAILABLE_RESERVE_TERM_180 = "180";

/*----------------------------------------------*/
/* 汎用マスタ　アイテムコード（メルマガ機能）	*/
/*----------------------------------------------*/
	/**
	 * メルマガ配信ステータス（配信予定）
	 */
	public static final String SMG_SEND_STATUS_EXPECTED= "1";
	/**
	 * メルマガ配信ステータス（配信中）
	 */
	public static final String SMG_SEND_STATUS_IN= "2";
	/**
	 * メルマガ配信ステータス（配信済み）
	 */
	public static final String SMG_SEND_STATUS_END= "3";
	/**
	 * メルマガ配信ステータス（エラー再配信中）
	 */
	public static final String SMG_SEND_STATUS_INRE= "4";
	/**
	 * メルマガ配信ステータス（配信済み（エラーあり））
	 */
	public static final String SMG_SEND_STATUS_ERREND= "5";
	/**
	 * メルマガ配信ステータス（配信キャンセル）
	 */
	public static final String SMG_SEND_STATUS_CANCEL= "6";
	/**
	 * メルマガ配信ステータス（配信停止中）
	 */
	public static final String SMG_SEND_STATUS_STOP= "7";
	/**
	 * メルマガ配信先区分（顧客登録者に配信する）
	 */
	public static final String MG_TARGETKBN_KOKYAKU= "1";
	/**
	 * メルマガ配信先区分（顧客登録者から個別指定して配信する）
	 */
	public static final String MG_TARGETKBN_INDIVIDUAL= "2";
	/**
	 * メルマガ配信先区分（購読登録フォームからの登録者のみに配信する）
	 */
	public static final String MG_TARGETKBN_FORMREGIST= "3";
	/**
	 * メルマガ購読者セットアップステータス（初期状態）
	 */
	public static final String MG_SETUP_STATUS_INIT = "0";
	/**
	 * メルマガ購読者セットアップステータス（処理中）
	 */
	public static final String MG_SETUP_STATUS_IN = "1";
	/**
	 * メルマガ購読者セットアップステータス（完了）
	 */
	public static final String MG_SETUP_STATUS_END = "2";
	/**
	 * メルマガ購読者セットアップステータス（エラーあり）
	 */
	public static final String MG_SETUP_STATUS_ERR = "9";
	/**
	 * 配信メルマガ日時区分（今すぐ配信）
	 */
	public static final String SMG_SEND_DATETIME_NONDELAY = "1";
	/**
	 * 配信メルマガ日時区分（日時指定配信）
	 */
	public static final String SMG_SEND_DATETIME_TIMER = "2";
	/**
	 * 送信ステータス(未送信)
	 */
	public static final String SMC_SEND_STATUS_YET = "0";
	/**
	 * 送信ステータス(送信済み)
	 */
	public static final String SMC_SEND_STATUS_FIN = "1";
	/**
	 * 送信ステータス(宛先不明)
	 * 2010/11/24 ikemoto SMC_SEND_STATUS_ERRORと統一のため現在未使用
	 */
	public static final String SMC_SEND_STATUS_UNKNOWN = "2";
	/**
	 * 送信ステータス(送信エラー)
	 */
	public static final String SMC_SEND_STATUS_ERROR = "9";
	/**
	 * 書式区分（テキスト）
	 */
	public static final String SMG_SEND_FORMAT_TEXT = "1";
	/**
	 * 書式区分（HTML）
	 */
	public static final String SMG_SEND_FORMAT_HTML = "2";

	/**
	 * メルマガ本文作成方法（新しい本文を作成）
	 */
	public static final String MG_TEXT_METHOD_NEW = "1";

	/**
	 * メルマガ本文作成方法（テンプレートから選択）
	 */
	public static final String MG_TEXT_METHOD_TEMPLATE = "2";

	/**
	 * メルマガ本文書式（テキスト）
	 */
	public static final String MG_FORMAT_TEXT = "1";

	/**
	 * メルマガ本文書式（HTML）
	 */
	public static final String MG_FORMAT_HTML = "2";

/*----------------------------------------------*/
/* アイテムコード（アフターフォローメール機能）	*/
/*----------------------------------------------*/
	/**
	 * アフターフォローメール送信ステータス（送信待ち）
	 */
	public static final String AFM_SEND_STATUS_EXPECTED= "1";

	/**
	 * アフターフォローメール送信ステータス（送信中）
	 */
	public static final String AFM_SEND_STATUS_IN= "2";

	/**
	 * アフターフォローメール送信ステータス（送信済み）
	 */
	public static final String AFM_SEND_STATUS_END= "3";

	/**
	 * アフターフォローメール送信ステータス（送信済み（エラーあり））
	 */
	public static final String AFM_SEND_STATUS_ERREND= "5";

	/**
	 * アフターフォローメール送信ステータス（送信キャンセル）
	 */
	public static final String AFM_SEND_STATUS_CANCEL= "6";

	/**
	 * 送信ステータス(未送信)
	 */
	public static final String AFMS_SEND_STATUS_YET = "0";

	/**
	 * 送信ステータス(送信済み)
	 */
	public static final String AFMS_SEND_STATUS_FIN = "1";

	/**
	 * 送信ステータス(送信エラー)
	 */
	public static final String AFMS_SEND_STATUS_ERROR = "9";

	/**
	 * アフターフォローメール本文書式（テキスト）
	 */
	public static final String AFM_FORMAT_TEXT = "1";

	/**
	 * アフターフォローメール本文書式（HTML）
	 */
	public static final String AFM_FORMAT_HTML = "2";

	/**
	 * アフターフォローメール本文作成方法（新しい本文を作成）
	 */
	public static final String AFM_TEXT_METHOD_NEW = "1";

	/**
	 * アフターフォローメール本文作成方法（テンプレートから選択）
	 */
	public static final String AFM_TEXT_METHOD_TEMPLATE = "2";

/*----------------------------------------------*/
/* メルマガ機能									*/
/*----------------------------------------------*/
	/**
	 * メルマガ配信顧客条件（顧客グループ）
	 */
	public static final String MG_CUSTOMER_KOKYAKU_GROUP = "KYA_GROUP";
/*----------------------------------------------*/
/* 汎用マスタ　アイテムコード（アンケート機能）	*/
/*----------------------------------------------*/
	/**
	 * 公開ステータス(公開前)
	 */
	public static final String ENQ_OPEN_STS_BEFORE = "1";
	/**
	 * 公開ステータス(公開中)
	 */
	public static final String ENQ_OPEN_STS_IN = "2";
	/**
	 * 公開ステータス(公開終了)
	 */
	public static final String ENQ_OPEN_STS_END = "3";
	/**
	 * アンケート配信ステータス（配信設定なし）
	 */
	public static final String SENQ_SEND_STS_NON= "0";
	/**
	 * アンケート配信ステータス（配信予定）
	 */
	public static final String SENQ_SEND_STS_EXPECTED= "1";
	/**
	 * アンケート配信ステータス（配信中）
	 */
	public static final String SENQ_SEND_STS_IN= "2";
	/**
	 * アンケート配信ステータス（配信済み）
	 */
	public static final String SENQ_SEND_STS_END= "3";
	/**
	 * アンケート配信ステータス（エラー再配信中）
	 */
	public static final String SENQ_SEND_STS_INRE= "4";
	/**
	 * アンケート配信ステータス（配信済み（エラーあり））
	 */
	public static final String SENQ_SEND_STS_ERREND= "5";
	/**
	 * アンケート配信ステータス（配信キャンセル）
	 */
	public static final String SENQ_SEND_STS_CANCEL= "6";
	/**
	 * アンケート配信ステータス（追加配信予定）
	 */
	public static final String SENQ_SEND_STS_ADDEXPECTED= "7";
	/**
	 * 設問区分（択一回答）
	 */
	public static final String ENQQ_QKBN_ONE= "1";
	/**
	 * 設問区分（フリー回答）
	 */
	public static final String ENQQ_QKBN_FREE= "2";
	/**
	 * 設問区分（複数選択回答）
	 */
	public static final String ENQQ_QKBN_MULTI= "3";
	/**
	 * アンケート集計ステータス（未集計）
	 */
	public static final String ENQ_TOTALING_STS_YET = "0";
	/**
	 * アンケート集計ステータス（集計中）
	 */
	public static final String ENQ_TOTALING_STS_IN = "1";
	/**
	 * アンケート集計ステータス（集計済み）
	 */
	public static final String ENQ_TOTALING_STS_END = "2";
	/**
	 * アンケート集計ステータス（集計キャンセル）
	 */
	public static final String ENQ_TOTALING_STS_CANCEL = "3";
	/**
	 * アンケート集計ステータス（集計指示）
	 */
	public static final String ENQ_TOTALING_STS_INDICATE = "4";
	/**
	 * アンケート集計ステータス（集計エラー）
	 */
	public static final String ENQ_TOTALING_STS_ERR = "9";
	/**
	 * 配信区分（今すぐ配信）
	 */
	public static final String SENQ_SEND_KBN_NONDELAY = "1";
	/**
	 * 配信区分（日時指定配信）
	 */
	public static final String SENQ_SEND_KBN_TIMER = "2";
	/**
	 * アンケートメール配信先区分（顧客に配信）
	 */
	public static final String SENQ_TARGETKBN_KOKYAKU= "1";
	/**
	 * アンケートメール配信先区分（個別指定配信）
	 */
	public static final String SENQ_TARGETKBN_INDIVIDUAL= "2";
	/**
	 * アンケート通知メール送信ステータス(未送信)
	 */
	public static final String SEC_SEND_STATUS_YET = "0";
	/**
	 * アンケート通知メール送信ステータス(送信済み)
	 */
	public static final String SEC_SEND_STATUS_FIN = "1";
	/**
	 * アンケート通知メール送信ステータス(宛先不明)
	 * 2010/11/24 ikemoto SMC_SEND_STATUS_ERRORと統一のため現在未使用
	 */
	public static final String SEC_SEND_STATUS_UNKNOWN = "2";
	/**
	 * アンケート通知メール送信ステータス(送信エラー)
	 */
	public static final String SEC_SEND_STATUS_ERROR = "9";
	/**
	 * アンケート公開タイプ(html埋め込み)
	 */
	public static final String ENQ_OPEN_TYPE_IFRAME = "1";
	/**
	 * アンケート公開タイプ(メール送信)
	 */
	public static final String ENQ_OPEN_TYPE_MAIL = "2";
	/**
	 * アンケート送信対象クライアント(PC)
	 */
	public static final String ENQ_SEND_CLIENT_PC = "1";
	/**
	 * アンケート送信対象クライアント(モバイル)
	 */
	public static final String ENQ_SEND_CLIENT_MOBILE = "2";
	/**
	 * アンケート送信対象クライアント(両方)
	 */
	public static final String ENQ_SEND_CLIENT_BOTH = "3";
	/**
	 * アンケート通知書式区分（テキスト）
	 */
	public static final String SENQ_SEND_FORMAT_TEXT = "1";
	/**
	 * アンケート通知書式区分（HTML）
	 */
	public static final String SENQ_SEND_FORMAT_HTML = "2";

/*----------------------------------------------*/
/* 汎用マスタ アイテムコード（概要書面・契約書）*/
/*----------------------------------------------*/
	/**
	 * お支払方法区分（現金）
	 */
	public static final String CONTRACT_ISSUE_PAYMENT_KBN_CASH_BRING = "1";
	/**
	 * お支払方法区分（お振込み）
	 */
	public static final String CONTRACT_ISSUE_PAYMENT_KBN_CASH_TRANSFER = "2";
	/**
	 * お支払方法区分（デビットカード）
	 */
	public static final String CONTRACT_ISSUE_PAYMENT_KBN_DEBIT_CARD = "3";
	/**
	 * お支払方法区分（クレジット一括）
	 */
	public static final String CONTRACT_ISSUE_PAYMENT_KBN_CREDIT_CARD_SINGLE = "4";
	/**
	 * お支払方法区分（クレジット分割）
	 */
	public static final String CONTRACT_ISSUE_PAYMENT_KBN_CREDIT_CARD_INSTALLMENTS = "5";
	/**
	 * お支払方法区分（ショッピングクレジット）
	 */
	public static final String CONTRACT_ISSUE_PAYMENT_KBN_SHOPPING_CREDIT = "6";
	/**
	 * お支払方法区分（商品券）
	 */
	public static final String CONTRACT_ISSUE_PAYMENT_KBN_GIFT_CERTIFICATES = "7";
	/**
	 * お支払方法区分（電子マネー）
	 */
	public static final String CONTRACT_ISSUE_PAYMENT_KBN_ELECTRONIC_MONEY = "8";
	/**
	 * お支払方法区分（後払い）
	 */
	public static final String CONTRACT_ISSUE_PAYMENT_KBN_DEFERRED_PAYMENT = "9";
	/**
	 * お支払方法区分（その他）
	 */
	public static final String CONTRACT_ISSUE_PAYMENT_KBN_OTHER = "10";

/*----------------------------------------------*/
/* ＴＯＤＯ情報									*/
/*----------------------------------------------*/
	/**
	 * 棚卸承認
	 */
	public static final Integer TODO_KBN_STOCKTAKE_AUTH = 1 ;

	/**
	 * 注文承認
	 */
	public static final Integer TODO_KBN_ORDER_AUTH = 2 ;

	/**
	 * 入庫承認
	 */
	public static final Integer TODO_KBN_IN_AUTH = 3 ;

	/**
	 * 顧客自動追加
	 */
	public static final Integer TODO_KBN_KOKYAKU_AUTO_INSERT = 4;

/*----------------------------------------------*/
/* 棚卸・注文・入庫承認機能						*/
/*----------------------------------------------*/
	/**
	 * 承認スキップ用ユーザＩＤ
	 */
	public static final String SKIP_AUTH_USER_ID = "authSkipD2pLCk9PzwW7";

/*----------------------------------------------*/
/* 配信メールエラー情報							*/
/*----------------------------------------------*/
	/**
	 * その他のメール
	 */
	public static final String SMEI_SERVICE_KBN_OTHER = "0";
	/**
	 * メルマガ
	 */
	public static final String SMEI_SERVICE_KBN_MG = "1";
	/**
	 * アンケート
	 */
	public static final String SMEI_SERVICE_KBN_ENQ = "2";
	/**
	 * アフターフォローメール
	 */
	public static final String SMEI_SERVICE_KBN_AFM = "3";
	/**
	 * ステップメール
	 */
	public static final String SMEI_SERVICE_KBN_STEP = "4";

/*----------------------------------------------*/
/* 顧客管理機能(インポート・エクスポート)		*/
/*----------------------------------------------*/
	/**
	 * 顧客データエクスポートステータス（処理待ち）
	 */
	public static final String EXPORT_STATUS_EXPECTED= "1";
	/**
	 * 顧客データエクスポートステータス（処理中）
	 */
	public static final String EXPORT_STATUS_IN= "2";
	/**
	 * 顧客データエクスポートステータス（処理完了）
	 */
	public static final String EXPORT_STATUS_END= "3";
	/**
	 * 顧客データエクスポートステータス（処理中止））
	 */
	public static final String EXPORT_STATUS_INRE= "4";
	/**
	 * 顧客データエクスポートステータス（処理完了（エラー有り））
	 */
	public static final String EXPORT_STATUS_ERREND= "5";
	/**
	 * 顧客データエクスポートステータス（キャンセル）
	 */
	public static final String EXPORT_STATUS_CANCEL= "6";
	/**
	 * 顧客データインポートステータス（処理待ち）
	 */
	public static final String IMPORT_STATUS_INPECTED= "1";
	/**
	 * 顧客データインポートステータス（処理中）
	 */
	public static final String IMPORT_STATUS_IN= "2";
	/**
	 * 顧客データインポートステータス（処理完了）
	 */
	public static final String IMPORT_STATUS_END= "3";
	/**
	 * 顧客データインポートステータス（処理中止））
	 */
	public static final String IMPORT_STATUS_INRE= "4";
	/**
	 * 顧客データインポートステータス（処理完了（エラー有り））
	 */
	public static final String IMPORT_STATUS_ERREND= "5";
	/**
	 * 顧客データインポートステータス（キャンセル）
	 */
	public static final String IMPORT_STATUS_CANCEL= "6";
	/**
	 * 顧客情報インポート方法（同一データが登録済みの場合、上書きする）
	 */
	public static final String IMPORT_TYPE_OVERWRITE = "1";
	/**
	 * 顧客情報インポート方法（同一データが登録済みの場合、上書きしない）
	 */
	public static final String IMPORT_TYPE_NOT_OVERWRITE = "2";
	/**
	 * 顧客情報インポート方法（CHECKなしでINSERT）
	 */
	public static final String IMPORT_TYPE_NO_CHECK_INSERT = "3";

/*----------------------------------------------*/
/* 商品管理機能									*/
/*----------------------------------------------*/
	/**
	 * インポート・エクスポートステータス（未処理）
	 */
	public static final String GOODS_IMPEXP_STS_YET = "0";
	/**
	 * インポート・エクスポートステータス（処理中）
	 */
	public static final String GOODS_IMPEXP_STS_IN = "1";
	/**
	 * インポート・エクスポートステータス（処理済み）
	 */
	public static final String GOODS_IMPEXP_STS_END = "2";
	/**
	 * インポート・エクスポートステータス（処理キャンセル）
	 */
	public static final String GOODS_IMPEXP_STS_CANCEL = "3";
	/**
	 * インポート・エクスポートステータス（処理指示）
	 */
	public static final String GOODS_IMPEXP_STS_INDICATE = "4";
	/**
	 * インポート・エクスポートステータス（処理エラー）
	 */
	public static final String GOODS_IMPEXP_STS_ERR = "9";
	/**
	 * インポート処理結果ファイル名
	 */
	public static final String GOODS_IMPORT_RESULT_FNAME = "goodsImportResult.txt";
	/**
	 * エクスポート処理結果ファイル名
	 */
	public static final String GOODS_EXPORT_RESULT_FNAME = "goodsExportResult.txt";
	/**
	 * エクスポートファイル名
	 */
	public static final String GOODS_EXPORT_FNAME = "goodsExport.csv";
	/**
	 * 注文票中掲載可能最大商品数
	 */
	public static final Integer ORDER_SHEET_GOODS_MAX_COUNT = 15;
	/**
	 * インポート処理結果ファイル名
	 */
	public static final String SHIFT_IMPORT_RESULT_FNAME = "shiftImportResult.txt";
	/**
	 * エクスポート処理結果ファイル名
	 */
	public static final String SHIFT_EXPORT_RESULT_FNAME = "shiftExportResult.txt";
	/**
	 * エクスポートファイル名
	 */
	public static final String SHIFT_EXPORT_FNAME = "shiftExport.csv";
/*----------------------------------------------*/
/* 売上データ管理機能							*/
/*----------------------------------------------*/
	/**
	 * インポート・エクスポートステータス（未処理）
	 */
	public static final String SALES_IMPEXP_STS_YET = "0";
	/**
	 * インポート・エクスポートステータス（処理中）
	 */
	public static final String SALES_IMPEXP_STS_IN = "1";
	/**
	 * インポート・エクスポートステータス（処理済み）
	 */
	public static final String SALES_IMPEXP_STS_END = "2";
	/**
	 * インポート・エクスポートステータス（処理キャンセル）
	 */
	public static final String SALES_IMPEXP_STS_CANCEL = "3";
	/**
	 * インポート・エクスポートステータス（処理指示）
	 */
	public static final String SALES_IMPEXP_STS_INDICATE = "4";
	/**
	 * インポート・エクスポートステータス（処理エラー）
	 */
	public static final String SALES_IMPEXP_STS_ERR = "9";
	/**
	 * 顧客情報インポート方法（同一データが登録済みの場合、上書きする）
	 */
	public static final String SALES_IMPEXP_TYPE_OVERWRITE = "1";
	/**
	 * 顧客情報インポート方法（同一データが登録済みの場合、上書きしない）
	 */
	public static final String SALES_IMPEXP_TYPE_NOT_OVERWRITE = "2";

/*----------------------------------------------*/
/* 販促ユーザ管理機能							*/
/*----------------------------------------------*/
	/**
	 * 販促ユーザエクスポートファイル名
	 */
	public static final String HAUSER_EXPORT_FNAME = "haUserExport.csv";
	/**
	 * インポート処理結果ファイル名
	 */
	public static final String HAUSER_IMPORT_RESULT_FNAME = "haUserImportResult.txt";
	/**
	 * エクスポート処理結果ファイル名
	 */
	public static final String HAUSER_EXPORT_RESULT_FNAME = "haUserExportResult.txt";
	/**
	 * ユーザデータインポート・エクスポートステータス（未処理）
	 */
	public static final String HAUSER_IMPEXP_STS_YET = "0";
	/**
	 * ユーザデータインポート・エクスポートステータス（処理中）
	 */
	public static final String HAUSER_IMPEXP_STS_IN = "1";
	/**
	 * ユーザデータインポート・エクスポートステータス（処理済み）
	 */
	public static final String HAUSER_IMPEXP_STS_END = "2";
	/**
	 * ユーザデータインポート・エクスポートステータス（処理キャンセル）
	 */
	public static final String HAUSER_IMPEXP_STS_CANCEL = "3";
	/**
	 * ユーザデータインポート・エクスポートステータス（処理指示）
	 */
	public static final String HAUSER_IMPEXP_STS_INDICATE = "4";
	/**
	 * ユーザデータインポート・エクスポートステータス（処理エラー）
	 */
	public static final String HAUSER_IMPEXP_STS_ERREND= "9";
	/**
	 * ユーザデータインポート方法（同一データが登録済みの場合、上書きする）
	 */
	public static final String HAUSER_IMP_TYPE_OVERWRITE = "1";
	/**
	 * ユーザデータインポート方法（同一データが登録済みの場合、上書きしない）
	 */
	public static final String HAUSER_IMP_TYPE_NOT_OVERWRITE = "2";

/*----------------------------------------------*/
/* ジョイントメール機能							*/
/*----------------------------------------------*/
	/**
	 * メールエクスポートファイル名
	 */
	public static final String MAIL_EXPORT_FNAME = "mailDataExport.csv";
	/**
	 * インポート処理結果ファイル名
	 */
	public static final String MAIL_IMPORT_RESULT_FNAME = "mailImportResult.txt";
	/**
	 * エクスポート処理結果ファイル名
	 */
	public static final String MAIL_EXPORT_RESULT_FNAME = "mailExportResult.txt";
	/**
	 * インポート・エクスポートステータス（未処理）
	 */
	public static final String MAIL_IMPEXP_STS_YET = "0";
	/**
	 * インポート・エクスポートステータス（処理中）
	 */
	public static final String MAIL_IMPEXP_STS_IN = "1";
	/**
	 * インポート・エクスポートステータス（処理済み）
	 */
	public static final String MAIL_IMPEXP_STS_END = "2";
	/**
	 * インポート・エクスポートステータス（処理キャンセル）
	 */
	public static final String MAIL_IMPEXP_STS_CANCEL = "3";
	/**
	 * インポート・エクスポートステータス（処理指示）
	 */
	public static final String MAIL_IMPEXP_STS_INDICATE = "4";
	/**
	 * インポート・エクスポートステータス（処理エラー）
	 */
	public static final String MAIL_IMPEXP_STS_ERREND= "9";
	/**
	 * メール開封状況（未読）
	 */
	public static final String MAIL_READ_STS_NO = "1";
	/**
	 * メール開封状況（既読）
	 */
	public static final String MAIL_READ_STS_YES = "2";
	/**
	 * メール一覧 設定項目表示タブ（表示切替）
	 */
	public static final String MAIL_SETTING_KBN_DISP = "1";
	/**
	 * メール一覧 設定項目表示タブ（択メールの一括設定）
	 */
	public static final String MAIL_SETTING_KBN_UPD = "2";
	/**
	 * メール一覧 設定項目表示タブ（選択メールのフォルダ移動）
	 */
	public static final String MAIL_SETTING_KBN_FOLDER = "3";
	/**
	 * メール一覧 設定項目表示タブ（メールデータ取得）
	 */
	public static final String MAIL_SETTING_KBN_DATA = "4";
	/**
	 * メール一覧 設定項目表示タブ（メール管理設定）
	 */
	public static final String MAIL_SETTING_KBN_ADMIN = "5";
//	/**
//	 * メールインポートデータ 対象ファイル出力元メーラ（サイボウズ(R) メールワイズ(R) Version 3.1 (0.4)）
//	 */
//	public static final String IMPORT_DATA_OUT_MAILER_MAILWISE = "1";
	/**
	 * メールインポートデータ 対象ファイル形式（eml）
	 */
	public static final String IMPORT_DATA_OUT_FORMAT_EML = "1";
	/**
	 * メールインポートデータ 対象ファイル形式（csv）
	 */
	public static final String IMPORT_DATA_OUT_FORMAT_CSV = "2";
	/**
	 * 受信メール 開封確認処理ステータス（未処理）
	 */
	public static final String CONFIRM_OPEN_STATUS_YET = "1";
	/**
	 * 受信メール 開封確認処理ステータス（送信しない）
	 */
	public static final String CONFIRM_OPEN_STATUS_NOT = "2";
	/**
	 * 受信メール 開封確認処理ステータス（送信済み）
	 */
	public static final String CONFIRM_OPEN_STATUS_END = "3";
	/**
	 * メールテンプレートエクスポートファイル名
	 */
	public static final String MAIL_TEMPLATE_EXPORT_FNAME = "mailTemplateDataExport.csv";
	/**
	 * テンプレートインポート処理結果ファイル名
	 */
	public static final String MAIL_TEMPLATE_IMPORT_RESULT_FNAME = "mailTemplateImportResult.txt";
	/**
	 * テンプレートエクスポート処理結果ファイル名
	 */
	public static final String MAIL_TEMPLATE_EXPORT_RESULT_FNAME = "mailTemplateExportResult.txt";
	/**
	 * テンプレートインポート・エクスポートステータス（未処理）
	 */
	public static final String MAIL_TEMPLATE_IMPEXP_STS_YET = "0";
	/**
	 * テンプレートインポート・エクスポートステータス（処理中）
	 */
	public static final String MAIL_TEMPLATE_IMPEXP_STS_IN = "1";
	/**
	 * テンプレートインポート・エクスポートステータス（処理済み）
	 */
	public static final String MAIL_TEMPLATE_IMPEXP_STS_END = "2";
	/**
	 * テンプレートインポート・エクスポートステータス（処理キャンセル）
	 */
	public static final String MAIL_TEMPLATE_IMPEXP_STS_CANCEL = "3";
	/**
	 * テンプレートインポート・エクスポートステータス（処理指示）
	 */
	public static final String MAIL_TEMPLATE_IMPEXP_STS_INDICATE = "4";
	/**
	 * テンプレートインポート・エクスポートステータス（処理エラー）
	 */
	public static final String MAIL_TEMPLATE_IMPEXP_STS_ERREND= "9";
	/**
	 * 受信メールluceneインデックスデータ更新区分（登録）
	 */
	public static final String MAIL_LUCENE_INDEX_UPD_KBN_INS= "1";
	/**
	 * 受信メールluceneインデックスデータ更新区分（削除）
	 */
	public static final String MAIL_LUCENE_INDEX_UPD_KBN_DEL= "2";
//	/**
//	 * 受信メールluceneインデックスデータ更新区分（更新）
//	 */
//	public static final String MAIL_LUCENE_INDEX_UPD_KBN_UPD= "3";
	/**
	 * ジョイントメールデータ 検索対象項目コード(差出人)
	 */
	public static final String MAIL_SEARCH_CONDITION_CD_FROM = "1";
	/**
	 * ジョイントメールデータ 検索対象項目コード(宛先)
	 */
	public static final String MAIL_SEARCH_CONDITION_CD_TO = "2";
	/**
	 * ジョイントメールデータ 検索対象項目コード(件名)
	 */
	public static final String MAIL_SEARCH_CONDITION_CD_SUBJECT = "3";
	/**
	 * ジョイントメールデータ 検索対象項目コード(本文)
	 */
	public static final String MAIL_SEARCH_CONDITION_CD_BODY = "4";
	/**
	 * ジョイントメールデータ 検索対象項目コード(コメント)
	 */
	public static final String MAIL_SEARCH_CONDITION_CD_COMMENT = "5";

	/*--------------------------------------------------------*/
	/* 汎用マスタ　アイテムコード（支払方法別手数料編集画面） */
	/*--------------------------------------------------------*/
	/*
	 * 3Dセキュア バージョン1.0(ベリトランス)
	 */
	public static final String CODE_HMMA090_3DSECURE_VERSION_1_VERITRANS = "1";
	/*
	 * 3Dセキュア バージョン2.0(ベリトランス)
	 */
	public static final String CODE_HMMA090_3DSECURE_VERSION_2_VERITRANS = "2";
	/*
	 * 3Dセキュア バージョン1.0(イプシロン)
	 */
	public static final String CODE_HMMA090_3DSECURE_VERSION_1_EPSILON = "21";
	/*
	 * 3Dセキュア バージョン2.0(イプシロン)
	 */
	public static final String CODE_HMMA090_3DSECURE_VERSION_2_EPSILON = "22";

/*----------------------------------------------*/
/* データフォルダ名								*/
/*----------------------------------------------*/
	/**
	 * クーポンテンプレートフォルダ名
	 */
	public static final String CT_FOLDER_NAME = "ct";
	/**
	 * ビューフォルダ名
	 */
	public static final String VIEW_FOLDER__NAME = "view";
	/**
	 * 共通画像フォルダ名
	 */
	public static final String IMAGE_FOLDER__NAME = "img";
	/**
	 * 共通フォルダ名
	 */
	public static final String COMMON_FOLDER_NAME = "common";
	/**
	 * 会社フォルダ名
	 */
	public static final String COMPANY_FOLDER_NAME = "company";

	/**
	 * 店舗フォルダ名
	 */
	public static final String OFFICE_FOLDER_NAME = "office";
	/**
	 * メルマガテンプレートフォルダ名
	 */
	public static final String MGT_FOLDER_NAME = "mgt";
	/**
	 * アンケートメールテンプレートフォルダ名
	 */
	public static final String ENQT_FOLDER_NAME = "enqt";
	/**
	 * 配信メルマガフォルダ名
	 */
	public static final String SMG_FOLDER_NAME = "smg";
	/**
	 * LiveMembers 管理
	 */
	public static final String LM_FOLDER_NAME = "lm";
	/**
	 * LiveMembers 管理
	 * html画像
	 */
	public static final String LM_HTML_IMG_FOLDER_NAME = "html_img";
	/**
	 * LiveMembers 管理
	 * アイキャッチ画像
	 */
	public static final String LM_EYE_IMG_FOLDER_NAME = "eye_img";
	/**
	 * LiveMembers 管理
	 * お知らせ
	 */
	public static final String LM_OSHIRASE_FOLDER_NAME = "lm_oshirase";
	/**
	 * LiveMembers 管理
	 * 新規予約フォーム
	 */
	public static final String LM_NEW_FORM_FOLDER_NAME = "lm_new_form";
	/**
	 * LiveMembers 管理
	 * 店舗情報設定 メイン画像
	 */
	public static final String LM_SYOUKAI_FOLDER_NAME = "lm_syoukai";
	/**
	 * LiveMembers 管理
	 * 店舗情報設定 サブ画像
	 */
	public static final String LM_SYOUKAI_MAIN_IMG_FOLDER_NAME = "main_img";
	/**
	 * LiveMembers 管理
	 * 店舗情報設定
	 */
	public static final String LM_SYOUKAI_SUB_IMG_FOLDER_NAME = "sub_img";
	/**
	 * LiveMembers 管理
	 * 店舗情報 アイキャッチ使用
	 */
	public static final String LM_SYOUKAI_EYE_IMG_0 = "0";
	/**
	 * LiveMembers 管理
	 * 店舗情報 アイキャッチ未使用
	 */
	public static final String LM_SYOUKAI_EYE_IMG_1 = "1";
	/**
	 * LiveMembers 管理
	 * バナー設定 バナー画像
	 */
	public static final String LM_BANER_FOLDER_NAME = "lm_baner";
	/**
	 * LiveMembers 管理
	 * ステップメールお知らせ
	 */
	public static final String LM_STEP_OSHIRASE_FOLDER_NAME = "lm_step_oshirase";
	/**
	 * LiveMembers 管理
	 * デジタル診察券
	 */
	public static final String LM_PATIENT_REGISTRATION_CARD_FOLDER_NAME = "lm_patient_registration_card";
	/**
	 * LiveMembers
	 * バーコードイメージ一時フォルダ名
	 */
	public static final String LM_BARCODEIMG_TEMP_FOLDER_NAME = "lm_barcodeimg_temp";
	/**
	 * LiveMemberアプリ登録
	 * QRコードイメージフォルダ名
	 */
	public static final String LM_AP_REG_QR_FOLDER_NAME = "lm_ap_reg_qr";
	/**
	 * LiveMemberアプリ登録
	 * QRコードイメージファイル名
	 */
	public static final String LM_AP_REG_QR_FILE_NAME = "lm_ap_reg_qr.jpg";

	/**
	 * RINX イベントバナー
	 */
	public static final String RINX_EVENT_BANNER_FOLDER_NAME = "rinx_event_banner";
	/**
	 * RINX 一覧用バナー
	 */
	public static final String RINX_LIST_BANNER_FOLDER_NAME = "rinx_list_banner";
	/**
	 * ステップメールフォルダ名
	 */
	public static final String SMG_STEP_FOLDER_NAME = "smg_step";
	/**
	 * メルマガクーポンフォルダ名
	 */
	public static final String MG_COUPON_FOLDER_NAME = "mgcoupon";
	/**
	 * HTMLメールの画像フォルダ名
	 */
	public static final String MG_HTML_IMG_FOLDER_NAME = "mghtmlimg";
	/**
	 * HTMLメールの画像フォルダ名
	 */
	public static final String ENQ_HTML_IMG_FOLDER_NAME = "enqhtmlimg";
	/**
	 * アンケート回答クーポンの画像フォルダ名
	 */
	public static final String ENQ_COUPON_FOLDER_NAME = "enqcoupon";
	/**
	 * アンケート通知メール画像フォルダ名
	 */
	public static final String ENQ_SENQ_FOLDER_NAME = "senq";
	/**
	 * テンポラリフォルダ名
	 */
	public static final String TEMP_FOLDER_NAME = "temp";
	/**
	 * 配信メルマガ添付画像テンポラリフォルダ名
	 */
	public static final String SMG_IMGTEMP_FOLDER_NAME = "imgtemp";
	/**
	 * 配信メルマガ添付画像フォルダ名
	 */
	public static final String SMG_IMG_FOLDER_NAME = "image";
	/**
	 * 配信メルマガ添付画像フォルダ名（NFS サーバがUTF-8の場合に使用）
	 */
	public static final String SMG_IMG_FOLDER_NAME_UTF8 = "image_utf8";
	/**
	 * メルマガフォルダ名
	 */
	public static final String MG_FOLDER_NAME = "mg";
	/**
	 * アンケートフォルダ名
	 */
	public static final String ENQ_FOLDER_NAME = "enq";
	/**
	 * ジョイントメールフォルダ名
	 */
	public static final String MAIL_FOLDER_NAME = "mail";
	/**
	 * タブレット（アプリインストール）フォルダ名
	 */
	public static final String TABLET_FOLDER_NAME = "tablet";
	/**
	 * QRコードファイル名（アンケート）
	 */
	public static final String ENQ_QR_FILE_NAME = "enq_qr.jpg";
	/**
	 * QRコードファイル名（メルマガ）
	 */
	public static final String MG_QR_FILE_NAME = "mg_qr.jpg";
	/**
	 * QRコードファイル名（タブレット（アプリインストール））
	 */
	public static final String TABLET_QR_FILE_NAME = "tablet_qr.jpg";
	/**
	 * 受信添付ファイル格納フォルダ名
	 */
	public static final String ATTACH_FOLDER_NAME = "attach";
	/**
	 * 受信メール格納フォルダ名
	 */
	public static final String RECV_MAIL_FOLDER_NAME = "recv";
	/**
	 * 送信メール格納フォルダ名
	 */
	public static final String SEND_MAIL_FOLDER_NAME = "send";
	/**
	 * 未送信メール格納フォルダ名
	 */
	public static final String SAVE_MAIL_FOLDER_NAME = "save";
	/**
	 * 受信・送信メール一時バックアップフォルダ名固定部分名称
	 * メールテンプレート添付ファイルのバックアップフォルダの名称にも使用
	 */
	public static final String MAIL_BK_NAME = "_temp";
	/**
	 * 受信メールヘッダ情報ファイル名(先頭部分の固定名称)
	 */
	public static final String RECV_MAIL_HEADER_FILE_NAME = "header_";
	/**
	 * 送信メールヘッダ情報ファイル名(先頭部分の固定名称)
	 */
	public static final String SEND_MAIL_HEADER_FILE_NAME = "header_";
	/**
	 * 顧客管理フォルダ名
	 */
	public static final String KKANRI_FOLDER_NAME = "kkanri";

	/**
	 * 顧客エクスポート検索条件
	 */
	public static final String KKANRI_SEARCH_CRITERIA_FOLDER_NAME = "kkanri_search_criteria";


	/**
	 * 問診票フォルダの書き出し
	 */
	public static final String INTERVIEW_SHEET_FOLDER_NAME = "interview_sheet";

	/**
	 * 質問フォルダ名
	 */
	public static final String QUESTIONERY_FOLDER_NAME = "question_file";

	/**
	 * 美容診断エクスポートフォルダ
	 */
	public static final String BEAUTY_DIAGNOSIS_FOLDER_NAME = "beauty_diagnosis";


	/**
	 * 会計詳細エクスポートフォルダ
	 */
	public static final String SALES_FOLDER_NAME = "sales_total";

	/*
	 * This constant is used to change the total number of data to be retrieved from the database for each iteration of the loop
	 */
	public static final String SYNERGY_JAPAN_CSV_DISP_CNT = "synergyjapan_hmma021c9_custom_csv_dispCnt";


	/**
	 * #セパレータ
	 */
	public static final String HASH_SEPARATOR = "#";



	/**
	 * 売掛金管理フォルダ名
	 */
	public static final String RKANRI_FOLDER_NAME = "rkanri";
	/**
	 * 顧客カルテフォルダ名
	 */
	public static final String KOKYAKU_KARTE_FOLDER_NAME = "karte";
	/**
	 * 顧客データエクスポートフォルダ名
	 */
	public static final String EXPORT_DATA_FOLDER_NAME = "exportdata";
	/**
	 * 顧客データインポートフォルダ名
	 */
	public static final String IMPORT_DATA_FOLDER_NAME = "importdata";
	/**
	 * 顧客データインポートファイル一時格納フォルダ名
	 */
	public static final String IMPORT_DATA_TEMP_FOLDER_NAME = "kyatemp";

	/**
	 * 売掛金データインポートファイル一時格納フォルダ名
	 */
	public static final String IMPORT_HIRE_PURCHASE_DATA_TEMP_FOLDER_NAME = "hirePurchaseTemp";

	/**
	 * 顧客管理フォルダ名
	 */
	public static final String SALES_KANRI_FOLDER_NAME = "skanri";
	/**
	 * 売上データインポートファイル一時格納フォルダ名
	 */
	public static final String IMPORT_SALES_DATA_TEMP_FOLDER_NAME = "salestemp";
	/**
	 * 売上明細データインポートファイル一時格納フォルダ名
	 */
	public static final String IMPORT_SALES_DETAIL_DATA_TEMP_FOLDER_NAME = "salesdetailtemp";
	/**
	 * 販促ユーザデータインポートファイル一時格納フォルダ名
	 */
	public static final String HA_USER_IMPORT_DATA_TEMP_FOLDER_NAME = "usrtemp";
	/**
	 * 掲示板ファイル一時格納フォルダ名
	 */
	public static final String BBS_DATA_TEMP_FOLDER_NAME = "bbstemp";
	/**
	 * 担当営業フォルダ名
	 */
	public static final String TANTOU_EIGYOU_FOLDER__NAME = "manager";
	/**
	 * ユーザフォルダ名
	 */
	public static final String USER_FOLDER_NAME = "user";
	/**
	 * ユーザ画像テンポラリフォルダ名
	 */
	public static final String USER_IMGTEMP_FOLDER_NAME = "imgtemp";
	/**
	 * メールテンプレート添付ファイル一時格納フォルダ名
	 */
	public static final String MPT_TEMP_FOLDER_NAME = "mpttemp";
	/**
	 * 送信メール添付ファイル一時格納フォルダ名
	 */
	public static final String SMD_TEMP_FOLDER_NAME = "smdtemp";
	/**
	 * メールテンプレート添付ファイル格納フォルダ名
	 */
	public static final String MPT_FOLDER_NAME = "mpt";
	/**
	 * ユーザ画像フォルダ名
	 */
	public static final String USER_IMG_FOLDER_NAME = "image";
	/**
	 * POP画像フォルダ名
	 */
	public static final String POP_IMG_FOLDER_NAME = "pop";
	/**
	 * アンケート集計チャートフォルダ名sales_total
	 */
	public static final String ENQ_TOTAL_CHART_FOLDER_NAME = "enq_total";
	/**
	 * 売上管理集計チャートフォルダ名
	 */
	public static final String SALES_TOTAL_CHART_FOLDER_NAME = "sales_total";
	/**
	 * 営業分析チャートフォルダ名
	 */
	public static final String ANALYZE_CHART_FOLDER_NAME = "analyze_graph";
	/**
	 * 商品管理フォルダ名
	 */
	public static final String GOODS_FOLDER_NAME = "goods";

	/**
	 * シフト管理フォルダ名
	 */
	public static final String SHIFT_FOLDER_NAME = "shift";

	/**
	 * 勤怠管理フォルダ名
	 */
	public static final String ATTENDANCE_FOLDER_NAME = "attendance";

	/**
	 * チケットフォルダ名
	 */
	public static final String TICHKETS_FOLDER_NAME = "tickets";

	/**
	 * コースチケット（回目）画像フォルダ名
	 */
	public static final String COURSE_TICKETS_ROUND_IMG_FOLDER_NAME = "course_tickets";

	/**
	 * SNS画像用フォルダ名
	 */
	public static final String SNS_IMG_FOLDER_NAME = "sns";

	/**
	 * 商品画像フォルダ名
	 */
	public static final String GOODS_IMG_FOLDER_NAME = "image";
	/**
	 * 商品サムネイル画像フォルダ名
	 */
	public static final String GOODS_THUMBNAIL_FOLDER_NAME = "thumbnail";
	/**
	 * 商品詳細画像フォルダ名
	 */
	public static final String GOODS_DETAIL_FOLDER_NAME = "detail";
	/**
	 * 商品データインポートフォルダ名
	 */
	public static final String GOODS_IMPORT_FOLDER_NAME = "importdata";
	/**
	 * 商品データエクスポートフォルダ名
	 */
	public static final String GOODS_EXPORT_FOLDER_NAME = "exportdata";
	/**
	 * チケット一覧データエクスポートフォルダ名
	 */
	public static final String TICHKETS_EXPORT_FOLDER_NAME = "exportdata";

	/**
	 * 販促ユーザデータインポートフォルダ名
	 */
	public static final String HAUSER_IMPORT_FOLDER_NAME = "importdata";
	/**
	 * 販促ユーザデータエクスポートフォルダ名
	 */
	public static final String HAUSER_EXPORT_FOLDER_NAME = "exportdata";
	/**
	 * メールデータインポートフォルダ名
	 */
	public static final String MAIL_IMPORT_FOLDER_NAME = "importdata";
	/**
	 * メールデータエクスポートフォルダ名
	 */
	public static final String MAIL_EXPORT_FOLDER_NAME = "exportdata";
	/**
	 * メールテンプレートデータインポートフォルダ名
	 */
	public static final String MAIL_TEMPLATE_IMPORT_FOLDER_NAME = "importdata";
	/**
	 * メールテンプレートデータエクスポートフォルダ名
	 */
	public static final String MAIL_TEMPLATE_EXPORT_FOLDER_NAME = "exportdata";
	/**
	 * HTMLメールの画像フォルダ名
	 */
	public static final String MAIL_HTML_IMG_FOLDER_NAME = "mailhtmlimg";
	/**
	 * ユーザー要望フォルダ名
	 */
	public static final String USRREQ_FOLDER_NAME = "usrreq";
	/**
	 * ユーザー要望添付画像テンポラリフォルダ名
	 */
	public static final String USRREQ__IMGTEMP_FOLDER_NAME = "imgtemp";
	/**
	 * 客席回転数チャートフォルダ名
	 */
	public static final String SALES_COUNT_CHART_FOLDER_NAME = "sales_count";
	/**
	 * 平均売上高チャートフォルダ名
	 */
	public static final String SALES_TOTAL_AVERAGE_CHART_FOLDER_NAME = "sales_total_average";
	/**
	 * 平均入客数チャートフォルダ名
	 */
	public static final String SALES_AVERAGE_CHART_FOLDER_NAME = "sales_count_average";
	/**
	 * POSフォルダ名
	 */
	public static final String POS_FOLDER_NAME = "pos";
	/**
	 * レシートフォルダ名
	 */
	public static final String POS_RECEIPT_FOLDER_NAME = "receipt";

	/**
	 * 会社ロゴフォルダ名
	 */
	public static final String COMPANY_LOGO_FOLDER_NAME = "logo";

	/**
	 * 店舗ロゴフォルダ名 (OMGカスタマイズ)
	 */
	public static final String OFFICE_LOGO_FOLDER_NAME = "logo";

	/**
	 * 店舗バナーフォルダ名
	 */
	public static final String OFFICE_BANNER_FOLDER_NAME = "banner";

	/**
	 * ニュースレターフォルダ名
	 */
	public static final String NL_FOLDER_NAME = "nl";
	/**
	 * ニュースレター添付画像フォルダ名
	 */
	public static final String NL_IMG_FOLDER_NAME = "image";
	/**
	 * HTMLメールの画像フォルダ名
	 */
	public static final String NL_HTML_IMG_FOLDER_NAME = "nlhtmlimg";
	/**
	 * ニュースレターテンプレートフォルダ名
	 */
	public static final String NLT_FOLDER_NAME = "nlt";
	/**
	 * ニュースレター本文書式（テキスト）
	 */
	public static final String NL_FORMAT_TEXT = "1";
	/**
	 * ニュースレター本文書式（HTML）
	 */
	public static final String NL_FORMAT_HTML = "2";

	/**
	 * 平均入客数チャートフォルダ名
	 */
	public static final String SALES_RANK_CHART_FOLDER_NAME = "sales_rank";
	/**
	 * DM画像フォルダ
	 */
	public static final String DM_IMAGE_FOLDER_NAME = "dm";

	/**
	 * アフターフォローメールフォルダ名
	 */
	public static final String AFM_FOLDER_NAME = "afm";

	/**
	 * アフターフォローメールテンプレートフォルダ名
	 */
	public static final String AFMT_FOLDER_NAME = "afmt";

	/**
	 * HTMLメールの画像フォルダ名
	 */
	public static final String AFM_HTML_IMG_FOLDER_NAME = "htmlimg";

	/**
	 * アフターフォローメール添付ファイルテンポラリフォルダ名
	 */
	public static final String AFM_IMGTEMP_FOLDER_NAME = "imgtemp";

	/**
	 * 商品管理チャートフォルダ名
	 */
	public static final String GOODS_LIST_CHART_FOLDER_NAME = "goods_list";

	/**
	 * 来店動機分析チャートフォルダ名
	 */
	public static final String RAITEN_DOUKI_CHART_FOLDER_NAME = "raiten_douki_count";

	/**
	 * 出納簿一覧データエクスポートフォルダ名
	 */
	public static final String CAHSHBOOK_EXPORT_FOLDER_NAME = "exportdata";

	/**
	 * 出納簿フォルダ名
	 */
	public static final String CAHSHBOOK_FOLDER_NAME = "cashbook";

	/**
	 * 基本カルテ画像フォルダ名（タブレット用）
	 */
	public static final String TABLET_KARTE_FOLDER_NAME = "karte";

	/**
	 * サムネイル画像フォルダ名（タブレット用）
	 */
	public static final String TABLET_THUMBNAIL_FOLDER_NAME = "thumbnail";

	/**
	 * カルテ履歴画像フォルダ名（タブレット用）
	 */
	public static final String TABLET_HISTORY_FOLDER_NAME = "history";

	/**
	 * カルテ画像バックアップフォルダ名（タブレット用）
	 */
	public static final String TABLET_BACKUP_FOLDER_NAME = "backup";

	/**
	 * 契約書PDF出力フォルダ名（タブレット用）
	 */
	public static final String TABLET_CONTRACT_FOLDER_NAME = "contract";

	/**
	 * ログ出力フォルダ（タブレット用）
	 */
	public static final String TABLET_LOG_FOLDER_NAME = "log_android_tab";

	/**
	 * 電子カルテログ保存フォルダ
	 */
	public static final String KARTE_LOG_FOLDER_NAME = "log_karte";

	/**
	 * 契約書PDFフォルダ名
	 */
	public static final String CONTRACT_PDF_FOLDER_NAME = "contract_pdf";

	/**
	 * Android POS関連フォルダ名
	 */
	public static final String ANDROID_POS_FOLDER_NAME = "android_pos";
	/**
	 * Android POS関連フォルダ名(PX-1000)
	 */
	public static final String ANDROID_POS_PX1000_FOLDER_NAME = "android_pos_px1000";
	/**
	 * アプリケーションアップデートフォルダ名
	 */
	public static final String APPLICATION_UPDATE_FOLDER__NAME = "application_update";

	/**
	 * POS同期不可時間ファイル名
	 */
	public static final String POS_SYNC_NOT_TIME_FILE_NAME = "pos_sync_not_time.txt";

/*----------------------------------------------*/
/* ダイナミックタスク関連						*/
/*----------------------------------------------*/
	/**
	 * [タスク制御コード]日時指定起動
	 */
	public static final String TK_CTRCD_TIMER_ONCE = "1";
	/**
	 * [タスク制御コード]即時起動指示
	 */
	public static final String TK_CTRCD_NONDELAY = "2";
	/**
	 * [タスク制御コード]停止指示
	 */
	public static final String TK_CTRCD_STOP = "3";

	/**
	 * [タスクステータス]初期状態
	 */
	public static final String TK_STS_INIT = "0";
	/**
	 * [タスクステータス]時間指定起動中
	 */
	public static final String TK_STS_TIMER_BOOT = "1";
	/**
	 * [タスクステータス]即時起動中
	 */
	public static final String TK_STS_NONDELAY_BOOT = "2";
	/**
	 * [タスクステータス]終了(正常)
	 */
	public static final String TK_STS_END = "3";
	/**
	 * [タスクステータス]終了(停止指示)
	 */
	public static final String TK_STS_STOPEND = "4";
	/**
	 * [タスクステータス]終了(エラー)
	 */
	public static final String TK_STS_ERREND = "5";

/*----------------------------------------------*/
/* JavaScript関数名								*/
/*----------------------------------------------*/
	/**
	 * 顧客詳細（個人）ウインドウ
	 */
	public static final String JS_CALL_KOKYAKUKJ = "javaScript:callHmma00011";
	/**
	 * 顧客詳細（企業）ウインドウ
	 */
	public static final String JS_CALL_KIGYO  = "javaScript:callHmma00012";
	/**
	 * アプリ利用会社詳細ウインドウ
	 */
	public static final String JS_CALL_COMPANY  = "callHmmn00011";
	/**
	 * アンケート回答参照ウインドウ
	 */
	public static final String JS_CALL_ENQREF = "callHmma01354";
	/**
	 * 会計詳細ウインドウ
	 */
	public static final String JS_CALL_SALES = "callHmma02141";
	/**
	 * 会計別集計ウインドウ
	 */
	public static final String JS_CALL_SALES_DAY = "callHmma02142";
	/**
	 * 会計日>時間帯集計ウインドウ
	 */
	public static final String JS_CALL_SALES_TIMLY = "callHmma02143";
	/**
	 * 会計日>曜日集計ウインドウ
	 */
	public static final String JS_CALL_SALES_WEEKLY = "callHmma02145";
	/**
	 * 客層別集計日別ウインドウ
	 */
	public static final String JS_CALL_CUSTOMERTYPE_DAY = "callHmma02133";
	/**
	 * 客層別集計月別ウインドウ
	 */
	public static final String JS_CALL_CUSTOMERTYPE_MONTH = "callHmma02135";
	/**
	 * 客層別集計年別ウインドウ
	 */
	public static final String JS_CALL_CUSTOMERTYPE_YEAR = "callHmma02137";
	/**
	 * 会計別集計ウインドウ(商品別)
	 */
	public static final String JS_CALL_GOODS_SALES_DAY = "callHmma02152";

	/**
	 * 月会費商品管理-購入一覧-編集-変更履歴別一覧
	 */
	public static final String JS_CALL_MM_SALES_DETAIL_UPDATE_HISTORY = "callHmma024E6A1";
	/**
	 * 月会費制-購入一覧-登録－更新履歴
	 */
	public static final String JS_CALL_MM_SALES_UPDATE_HISTORY = "callHmma024F2";

	/**
	 * 正規表現[半角カナ以外]
	 */
	public static final String PATTERN_HANKAKU_KANA_OUT = "[^｡-ﾟ]*";

	/**
	 * 正規表現[全角+全角スペース]
	 */
	public static final String PATTERN_ZENKAKU = "^[^ -~｡-ﾟ]*$";

	/**
	 * 正規表現[全角+全角・半角スペース]
	 */
	public static final String PATTERN_ZENKAKU_ALL_SPACE = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$";

	/**
	 * 正規表現[全角カタカナ+全角半角スペース]
	 */
	public static final String PATTERN_ZENKAKU_KATAKANA = "^[ァ-ヶー 　]*$";

	/**
	 * 正規表現[全角カタカナ+全角半角スペース+全角数字]
	 */
	public static final String PATTERN_ZENKAKU_KATAKANA_SUJI = "^[ァ-ヶー 　０-９]*$";

	/**
	 * 正規表現[全角カタカナ+全角半角スペース+ 全角カッコ ]
	 */
	public static final String PATTERN_ZENKAKU_KATAKANA_ZENKAKKO = "^[ァ-ヶー 　（）]*$";

	/**
	 * 正規表現[全角ひらがな]
	 */
	public static final String PATTERN_ZENKAKU_HIRAGANA = "^[ぁ-ん]*$";

	/**
	 * 正規表現[半角数字]
	 */
	public static final String PATTERN_HNKAKU_SUJI = "[0-9]+";

	/**
	 * 正規表現[半角英数字]
	 */
	public static final String PATTERN_HNKAKU_EISUJI = "^[a-zA-Z0-9]+$";

	/**
	 * 正規表現[半角英数+半角記号]
	 */
	public static final String PATTERN_HANKAKU_EISUJI_KIGOU = "[!-~]+(-[!-~]+)*";

	/**
	 * 正規表現[URL]
	 */
	public static final String PATTERN_URL = "https?:\\/\\/[-_.!~*'()a-zA-Z0-9;/?:@&=+$,%#]+";

	/**
	 * 正規表現[メールアドレス]
	 * この正規表現を電子メールアドレスバリデーターに使用しないでください。
	 */
	public static final String PATTERN_MAIL_ADDRESS = "[\\w\\.\\-]+@(?:[\\w\\-]+\\.)+[\\w\\-]+";

	/**
	 * 正規表現[メールアドレス](メールアドレスが含まれている文字列にマッチする)
	 * この正規表現を電子メールアドレスバリデーターに使用しないでください。
	 */
	public static final String PATTERN_MAIL_ADDRESS_IN_STRING = ".*[\\w\\.\\-]+@(?:[\\w\\-]+\\.)+[\\w\\-]+.*";

//	/**
//	 * 正規表現[メールアドレス]（<a>タグ内のアドレスは含まない。）
//	 * この正規表現を電子メールアドレスバリデーターに使用しないでください。
//	 */
//	public static final String PATTERN_MAIL_ADDRESS_NOT_IN_A_TAG = "^(([^<a]|<[^a]|a[^>]*))*[a-z.-]+@[a-z.-]+";

	public static final String EMAIL_VALIDATOR_PATTERN = "^\\p{ASCII}+@(([-a-zA-Z0-9]+.)*[a-zA-Z]+|[\\d{1,3}.\\d{1,3}.\\d{1,3}.\\d{1,3}])";

	/**
	 * A regular expression pattern for validating email addresses.
	 *
	 * 下記の条件に当てはまるかチェックしている。
	 * 1.1文字目がドット(.)で始まらない。
	 * 2.ドメイン名はドット(.)を含む。
	 * 3.ドット(.)は2つ以上連続しない。
	 * 4.ドメイン名は記号を含まない。
	 * 5.ドット(.)で終わらない。
	 * 6.アドレスには半角スペースが含まれない
	 */
	public static final String EMAIL_VALIDATOR_PATTERN_CHECK = "^[a-zA-Z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-zA-Z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-zA-Z0-9](?:[a-zA-Z0-9-]*[a-zA-Z0-9])?\\.)+[a-zA-Z0-9](?:[a-zA-Z0-9-]*[a-zA-Z0-9])?$";

	/**
	 * 正規表現[販促ユーザ ID・パスワード用 半角英数+半角記号]
	 * パスワード仕様の参考サイト：http://www.nobodyplace.com/mutter/2005/09/30/172057.php
	 */
	public static final String PATTERN_HA_USER_IDPASS = "[!-~]+(-[!-~]+)*";

	/**
	 * 正規表現[商品ID用 半角数字-半角数字-半角数字 ]
	 */
	public static final String PATTERN_GOODS_ID = "^[0-9]+[/-]+[0-9]+[/-]+[0-9]+$";

/*----------------------------------------------*/
/* その他定数									*/
/*----------------------------------------------*/

	/**
	 * 検索条件選択リスト（選択なし）
	 */
	public static final String SEARCH_LIST_NO_SELECT_STR = "選択なし";
	/**
	 * システムユーザID（WEB）
	 */
	public static final String WEB_SYSTEM_USERID = "wSysUser";
	/**
	 * システムユーザID（バッチ）
	 */
	public static final String BATCH_SYSTEM_USERID = "bSysUser";
	/**
	 * Integerの限界値
	 */
	public static final int INTEGER_MAXIMUM = 2147483647;
	/**
	 * HMMAレイアウトHTML
	 */
	public static final String HMMA_LAYOUT_HTML = "/layout/hmma/hmmaLayout.html";
	/**
	 * HMMBレイアウトHTML
	 */
	public static final String HMMB_LAYOUT_HTML = "/layout/hmmb/hmmbLayout.html";
	/**
	 * HMMKレイアウトHTML
	 */
	public static final String HMMK_LAYOUT_HTML = "/layout/hmmk/hmmkLayout.html";
	/**
	 * HMMLレイアウトHTML
	 */
	public static final String HMML_LAYOUT_HTML = "/layout/hmml/hmmlLayout.html";
	/**
	 * HMML（LiveMembersアプリ用）レイアウトHTML
	 */
	public static final String HMML_APP_LAYOUT_HTML = "/layout/hmml/hmmlAppLayout.html";
	/**
	 * HMMHレイアウトHTML
	 */
	public static final String HMMH_LAYOUT_HTML = "/layout/hmmh/hmmhLayout.html";
	/**
	 * HMMNレイアウトHTML
	 */
	public static final String HMMN_LAYOUT_HTML = "/layout/hmmn/hmmnLayout.html";
	/**
	 * パスのタイプ（絶対）
	 */
	public static final String ABSOLUTE_PATH = "1";
	/**
	 * パスのタイプ（相対）
	 */
	public static final String RERATIVE_PATH = "2";
	/**
	 * サービスカテゴリコード（メルマガ）
	 */
	public static final String SERVICE_CAT_CD_MM = "1";
	/**
	 * サービスカテゴリコード（DM作成）
	 */
	public static final String SERVICE_CAT_CD_DM = "2";
	/**
	 * サービスカテゴリコード（POP作成）
	 */
	public static final String SERVICE_CAT_CD_POP = "3";
	/**
	 * サービスカテゴリコード（アンケート）
	 */
	public static final String SERVICE_CAT_CD_ENQ = "4";
	/**
	 * サービスカテゴリコード（ジョイントメール）
	 */
	public static final String SERVICE_CAT_CD_PRO = "5";
	/**
	 * サービスカテゴリコード（顧客管理）
	 */
	public static final String SERVICE_CAT_CD_KOKYAKU = "6";
	/**
	 * サービスカテゴリコード（マーケティング）
	 */
	public static final String SERVICE_CAT_CD_MARKETING = "7";
	/**
	 * サービスカテゴリコード（分析）
	 */
	public static final String SERVICE_CAT_CD_BUNSEKI = "8";
	/**
	 * サービスカテゴリコード（アプリケーション利用アカウント9人以下）
	 */
	public static final String SERVICE_CAT_CD_APP_ACCUNT = "9";
	/**
	 * サービスカテゴリコード（ジョイントメールメールBOXサイズ）
	 */
	public static final String SERVICE_CAT_CD_MAIL_BOX = "10";
	/**
	 * サービスカテゴリコード（ジョイントメールアプリケーション）
	 */
	public static final String SERVICE_CAT_CD_MAIL_APP = "11";
	/**
	 * サービスカテゴリコード（ジョイントメールフォルダ）
	 */
	public static final String SERVICE_CAT_CD_MAIL_FOLDER = "12";
	/**
	 * サービスカテゴリコード（グループ企業用統合アプリケーション）
	 */
	public static final String SERVICE_CAT_CD_GROUP = "13";
	/**
	 * サービスカテゴリコード（顧客管理レコード）
	 */
	public static final String SERVICE_CAT_CD_KOKYAKU_RECORD = "14";
	/**
	 * サービスカテゴリコード（メルマガ追加配信数）
	 */
	public static final String SERVICE_CAT_CD_MG_HAISIN = "15";
	/**
	 * サービスカテゴリコード（アプリケーション利用アカウント10人以上）
	 */
	public static final String SERVICE_CAT_CD_APP_ACCUNT_TEN_UP = "16";
	/**
	 * サービスカテゴリコード（POS）
	 */
	public static final String SERVICE_CAT_CD_POS = "17";
	/**
	 * サービスカテゴリコード（メルマガ追加配信）
	 * 毎月の追加に変更のためカテゴリコードを追加
	 */
	public static final String SERVICE_CAT_CD_MG_ADD_HAISIN = "18";
	/**
	 * サービスカテゴリコード（CRM）
	 */
	public static final String SERVICE_CAT_CD_CRM = "19";
	/**
	 * サービスカテゴリコード（店舗数）
	 */
	public static final String SERVICE_CAT_CD_TENPO_CNT = "20";
	/**
	 * サービスカテゴリコード（POS端末数）
	 */
	public static final String SERVICE_CAT_CD_POS_TERM_CNT = "21";
	/**
	 * サービスカテゴリコード（電子カルテ）
	 */
	public static final String SERVICE_CAT_CD_KARTE_CNT = "23";
	/**
	 * サービスカテゴリコード（勤怠管理）
	 */
	public static final String SERVICE_CAT_CD_HA_USER_ATTENDANCE_CNT = "30";
	/**
	 * サービスカテゴリコード（ECサイト）
	 */
	public static final String SERVICE_CAT_CD_HA_USER_EC_CNT = "22";

	/**
	 * サービスコード（メルマガ）
	 */
	public static final String SERVICE_CD_MM = "1";
	/**
	 * サービスコード（DM作成）
	 */
	public static final String SERVICE_CD_DM = "2";
	/**
	 * サービスコード（POP作成）
	 */
	public static final String SERVICE_CD_POP = "3";
	/**
	 * サービスコード（アンケート）
	 */
	public static final String SERVICE_CD_ENQ = "4";
	/**
	 * サービスコード（ジョイントメール）
	 */
	public static final String SERVICE_CD_PRO = "5";
	/**
	 * サービスコード（顧客管理）
	 */
	public static final String SERVICE_CD_KOKYAKU = "6";
	/**
	 * サービスコード（POS）
	 */
	public static final String SERVICE_CD_POS = "11";
	/**
	 * サービスコード（売上集計）
	 */
	public static final String SERVICE_CD_URIAGE = "12";
	/**
	 * サービスコード（営業分析）
	 */
	public static final String SERVICE_CD_ANALYZE = "13";
	/**
	 * サービスコード（商品管理）
	 */
	public static final String SERVICE_CD_GOODS = "14";
	/**
	 * サービスコード（在庫管理）
	 */
	public static final String SERVICE_CD_STOCK = "15";
	/**
	 * サービスコード（マスタメンテ）
	 */
	public static final String SERVICE_CD_MENTE = "16";
	/**
	 * サービスコード（グループウェア-ポータル）
	 */
	public static final String SERVICE_CD_PORTAL = "17";
	/**
	 * サービスコード（グループウェア-ToDo）
	 */
	public static final String SERVICE_CD_TODO = "18";
	/**
	 * サービスコード（グループウェア-スケジュール）
	 */
	public static final String SERVICE_CD_SCHEDULE = "19";
	/**
	 * サービスコード（グループウェア-勤怠管理）
	 */
	public static final String SERVICE_CD_ATTENDANCE = "20";
	/**
	 * サービスコード（グループウェア-日報）
	 */
	public static final String SERVICE_CD_DAILY_REPORT = "21";
	/**
	 * サービスコード（グループウェア-メーリングリスト）
	 */
	public static final String SERVICE_CD_ML = "22";
	/**
	 * サービスコード（グループウェア-掲示板）
	 */
	public static final String SERVICE_CD_BBS = "23";
	/**
	 * サービスコード（グループウェア-プロジェクト管理）
	 */
	public static final String SERVICE_CD_PROJECT = "24";
	/**
	 * サービスコード（目標管理）
	 */
	public static final String SERVICE_CD_OBJECTIVES = "25";
	/**
	 * サービスコード（POSポータル）
	 */
	public static final String SERVICE_CD_POS_PORTAL = "27";
	/**
	 * サービスコード（電子カルテ）
	 */
	public static final String SERVICE_CD_TABLET = "31";
	/**
	 * サービスコード（出納管理）
	 */
	public static final String SERVICE_CD_CASHBOOK = "28";
	/**
	 * サービスコード（ECサイト）
	 */
	public static final String SERVICE_CD_EC = "32";

	/**
	 * サービス権限コード（メルマガ-作成）
	 */
	public static final String FUNC_CD_MM_SAKUSEI = "2";
	/**
	 * サービス権限コード（メルマガ-購読フォーム）
	 */
	public static final String FUNC_CD_MM_KOUDOKU = "4";
	/**
	 * サービス権限コード（DM作成-作成）
	 */
	public static final String FUNC_CD_DM_SAKUSEI = "4";
	/**
	 * サービス権限コード（アンケート-作成）
	 */
	public static final String FUNC_CD_ENQ_SAKUSEI = "7";
	/**
	 * サービス権限コード（ジョイントメール-使用）
	 */
	public static final String FUNC_CD_PRO_USE = "11";
	/**
	 * サービス権限コード（ジョイントメール-グループの追加・編集・削除）
	 */
	public static final String FUNC_CD_PRO_GRPEDIT = "12";
	/**
	 * サービス権限コード（顧客管理-メールアドレスの追加）
	 */
	public static final String FUNC_CD_CSTM_MAIL_ADD = "22";
	/**
	 * サービス権限コード（POS-端末利用）
	 */
	public static final String FUNC_CD_TERMINAL_USE = "24";
	/**
	 * サービス権限コード（売上管理-閲覧）
	 */
	public static final String FUNC_CD_URIAGE_READ = "27";
	/**
	 * サービス権限コード（売上管理-追加・編集・削除）
	 */
	public static final String FUNC_CD_URIAGE_EDIT = "49";
	/**
	 * サービス権限コード（売上管理-売掛入金）
	 */
	public static final String FUNC_CD_URIAGE_URIKAKE_NYUKIN = "50";
	/**
	 * サービス権限コード（営業分析-閲覧）
	 */
	public static final String FUNC_CD_ANALYZE_READ = "28";
	/**
	 * サービス権限コード（営業分析-編集）
	 */
	public static final String FUNC_CD_ANALYZE_EDIT = "29";
	/**
	 * サービス権限コード（商品管理-閲覧）
	 */
	public static final String FUNC_CD_GOODS_READ = "29";
	/**
	 * サービス権限コード（商品管理-追加・編集・削除）
	 */
	public static final String FUNC_CD_GOODS_EDIT = "30";
	/**
	 * サービス権限コード（商品管理-閲覧(原価)）
	 */
	public static final String FUNC_CD_GOODS_BROWSE_COST = "31";
	/**
	 * サービス権限コード（商品管理-在庫の入出庫）
	 */
	public static final String FUNC_CD_GOODS_ZAIKO_INOUT = "31";
	/**
	 * サービス権限コード（商品管理-棚卸）
	 */
	public static final String FUNC_CD_GOODS_INV = "32";
	/**
	 * サービス権限コード（在庫管理-棚卸承認）
	 */
	public static final String FUNC_CD_STOCK_AUTH = "51";
	/**
	 * サービス権限コード（在庫管理-注文承認）
	 */
	public static final String FUNC_CD_ORDER_AUTH = "52";
	/**
	 * サービス権限コード（在庫管理-入庫承認）
	 */
	public static final String FUNC_CD_INBOUND_AUTH = "53";
	/**
	 * サービス権限コード（電子カルテサービス利用）
	 */
	public static final String FUNC_CD_KARTE_AUTH = "56";

//	/**
//	 * サービス権限コード（自動マーケティング-利用）
//	 */
//	public static final String FUNC_CD_AUTOMARKETING_USE = "31";
	/**
	 * サービス権限コード（マスタメンテ-スタッフ管理）
	 */
	public static final String FUNC_CD_MENTE_STAFF = "11";
	/**
	 * サービス権限コード（マスタメンテ-営業設定）
	 */
	public static final String FUNC_CD_MENTE_EIGYO = "12";
	/**
	 * サービス権限コード（マスタメンテ-予約管理設定）
	 */
	public static final String FUNC_CD_MENTE_RESERVE = "13";
	/**
	 * サービス権限コード（マスタメンテ-POSレジ用設定）
	 */
	public static final String FUNC_CD_MENTE_POSREG = "14";
	/**
	 * サービス権限コード（マスタメンテ-POSレジ用初期設定）
	 */
	public static final String FUNC_CD_MENTE_POSREG_INIT = "15";
	/**
	 * サービス権限コード（マスタメンテ-顧客用設定）
	 */
	public static final String FUNC_CD_MENTE_CSTM = "16";
	/**
	 * サービス権限コード（マスタメンテ-商品用設定）
	 */
	public static final String FUNC_CD_MENTE_GOODS = "17";
	/**
	 * サービス権限コード（目標管理-利用）
	 */
	public static final String FUNC_CD_OBJECTIVES_USE = "45";
	/**
	 * サービス権限コード（POSポータル-閲覧）
	 */
	public static final String FUNC_CD_POS_PORTAL_READ = "47";
	/**
	 * サービス権限コード（POS-カルテの編集）
	 */
	public static final String FUNC_CD_KARTE_EDIT = "48";
	/**
	 * サービス権限コード（顧客管理-基本情報の閲覧）
	 */
	public static final String FUNC_CD_KOKYAKU_BROWSE = "14";
	/**
	 * サービス権限コード（顧客管理-基本情報の追加・編集・カルテ編集）
	 */
	public static final String FUNC_CD_KOKYAKU_EDIT = "15";
	/**
	 * サービス権限コード（出納管理-閲覧）
	 */
	public static final String FUNC_CD_CASHBOOK_BROWSE = "55";
	/**
	 * サービス権限コード（出納管理-編集）
	 */
	public static final String FUNC_CD_CASHBOOK_EDIT = "56";
	/**
	 * サービス権限コード（ECサイトポータル利用）
	 */
	public static final String FUNC_CD_EC_PORTLA_AUTH = "61";
	/**
	 * サービス権限コード（ECサイト設定利用）
	 */
	public static final String FUNC_CD_EC_SITE_AUTH = "62";

	/**
	 * サービスグループ１のコード(セールスウェア)
	 */
	public static final String SRV_GRP_1_CD = "1";
	/**
	 * サービスグループ２のコード(POSバックエンド)
	 */
	public static final String SRV_GRP_2_CD = "2";
	/**
	 * サービスグループ３のコード(グループウェア)
	 */
	public static final String SRV_GRP_3_CD = "3";
	/**
	 * アプリケーション利用アカウント数(人数区分"1"(汎用のitem_cd)に対する上限数)
	 */
	public static final int APP_ACCUNT_LIMIT3 = 3;
	/**
	 * アプリケーション利用アカウント数(人数区分"2"(汎用のitem_cd)に対する上限数)
	 */
	public static final int APP_ACCUNT_LIMIT6 = 6;
	/**
	 * アプリケーション利用アカウント数(人数区分"3"(汎用のitem_cd)に対する上限数)
	 */
	public static final int APP_ACCUNT_LIMIT9 = 9;
	/**
	 * メールBOXサイズ(区分"500M"のバイト単位でのファイルサイズ)
	 */
	public static final long MAIL_BOX_SIZE_500M = 524288000L;
	/**
	 * メールBOXサイズ(区分"1G"のバイト単位でのファイルサイズ)
	 */
	public static final long MAIL_BOX_SIZE_1G = 1073741824L;
	/**
	 * メールBOXサイズ(区分"1.5G"のバイト単位でのファイルサイズ)
	 */
	public static final long MAIL_BOX_SIZE_1_5G = 1610612736L;
	/**
	 * メールBOXサイズ(区分"2G"のバイト単位でのファイルサイズ)
	 */
	public static final long MAIL_BOX_SIZE_2G = 2147483648L;
	/**
	 * メールBOXサイズ(区分"2.5G"のバイト単位でのファイルサイズ)
	 */
	public static final long MAIL_BOX_SIZE_2_5G = 2684354560L;
	/**
	 * メールBOXサイズ(区分"3G"のバイト単位でのファイルサイズ)
	 */
	public static final long MAIL_BOX_SIZE_3G = 3221225472L;
	/**
	 * メールBOXサイズ(区分"5G"のバイト単位でのファイルサイズ)
	 */
	public static final long MAIL_BOX_SIZE_5G = 5368709120L;
	/**
	 * メールBOXサイズ(区分"10G"のバイト単位でのファイルサイズ)
	 */
	public static final long MAIL_BOX_SIZE_10G = 10737418240L;
	/**
	 * メールBOXサイズ(区分"15G"のバイト単位でのファイルサイズ)
	 */
	public static final long MAIL_BOX_SIZE_15G = 16106127360L;
	/**
	 * メールBOXサイズ(区分"20G"のバイト単位でのファイルサイズ)
	 */
	public static final long MAIL_BOX_SIZE_20G = 21474836480L;
	/**
	 * メールBOXサイズ(区分"25G"のバイト単位でのファイルサイズ)
	 */
	public static final long MAIL_BOX_SIZE_25G = 26843545600L;
	/**
	 * メールBOXサイズ(区分"30G"のバイト単位でのファイルサイズ)
	 */
	public static final long MAIL_BOX_SIZE_30G = 32212254720L;
	/**
	 * 改行文字列
	 */
	public static final String NEW_LINE = "\n";

	/**
	 * サイドメニューのwidth (px)
	 */
	public static final double HMMA_SIDE_MENU_WIDTH = 184;

	/**
	 * 選択条件指定なし文字列
	 */
	public static final String NO_CHOICE = "指定なし";

	/**
	 * 郵便番号、電話番号に使われるハイフン
	 */
	public static final String HAIFUN_STR = "-";

	/**
	 * 管理APからダイナミックタスク実行時、
	 * dynamic_taskテーブルに代替として登録する会社コード
	 */
	public static final Integer DTASK_CONST_COMPANY_CD = 2147483647;

	/**
	 * テキスト表示開始位置　（左詰め）
	 */
	public static final String TEXT_LEFT = "0";

	/**
	 * テキスト表示開始位置　（上詰め）
	 */
	public static final String TEXT_UP = "0";

	/**
	 * テキスト表示開始位置　（中央揃え）
	 */
	public static final String TEXT_CENTER = "1";

	/**
	 * テキスト表示開始位置　（右詰め）
	 */
	public static final String TEXT_RIGHT = "2";

	/**
	 * テキスト表示開始位置　（下詰め）
	 */
	public static final String TEXT_DOWN = "2";
	/**
	 * 顧客ビュー区分(基本情報ビュー)
	 */
	public static final String KOKYAKU_VIEWKBN_KIHON = "0";

	/**
	 * 顧客ビュー区分（メルマガビュー）
	 */
	public static final String KOKYAKU_VIEWKBN_MG = "1";

	/**
	 * 顧客ビュー区分(DMビュー)
	 */
	public static final String OKYAKU_VIEWKBN_DM = "2";

	/**
	 * 顧客ビュー区分(アンケートビュー)
	 */
	public static final String OKYAKU_VIEWKBN_ENQ = "4";

	/**
	 * 顧客ビュー区分(ジョイントメールビュー)
	 */
	public static final String OKYAKU_VIEWKBN_PRO = "5";

	/**
	 * 顧客ビュー区分(売上管理ビュー)
	 */
	public static final String OKYAKU_VIEWKBN_URIAGE = "9";
	/**
	 * メルマガ置換（顧客名）
	 */
	public static final String MG_REPLACE_NAME = "{name}";
	/**
	 * メルマガ置換（LiveMembers 携帯版 ログインURL）
	 */
	public static final String MG_REPLACE_MLM_URL = "{mlm_url}";
	/**
	 * アンケートメール置換（顧客名）
	 */
	public static final String SENQ_REPLACE_NAME = "{name}";
	/**
	 * アンケートメール置換（回答キー）
	 */
	public static final String SENQ_REPLACE_REPKEY = "{repkey}";
	/**
	 * アフターフォローメール（顧客名）
	 */
	public static final String AFM_REPLACE_NAME = "{name}";
	/**
	 * アフターフォローメール（LiveMembers 携帯版 ログインURL）
	 */
	public static final String AFM_REPLACE_MLM_URL = "{mlm_url}";
	/**
	 * ジョイントメールアプリ名初期値
	 */
	public static final String MP_NAME_FIRST = "新しい名称";

	/**
	 * ジョイントメール基本フォルダ名（受信）
	 */
	public static final String MP_STD_FOLDER_REC = "受信";

	/**
	 * ジョイントメール基本フォルダ名（送信）
	 */
	public static final String MP_STD_FOLDER_SEND = "送信済";

	/**
	 * ジョイントメール基本フォルダ名（ごみ箱）
	 */
	public static final String MP_STD_FOLDER_BOX = "ごみ箱";

	/**
	 * ジョイントメール基本フォルダ名（未送信）
	 */
	public static final String MP_STD_FOLDER_YET_SEND = "未送信";

	/**
	 * ジョイントメール状況基本データ名（未処理）
	 */
	public static final String MP_STD_STAT_YET = "未処理";

	/**
	 * ジョイントメール状況基本データ名（処理済）
	 */
	public static final String MP_STD_STAT_END = "処理済";

	/**
	 * 追加・解約管理（追加注文メール）のジョイントメールアプリ番号
	 */
	public static final Integer MAIL_PRO_ADD_REQUIRE_APP_NO = 1;

	/**
	 * 追加・解約管理（解約メール）のジョイントメールアプリ番号
	 */
	public static final Integer MAIL_PRO_CANCEL_REQUIRE_APP_NO = 2;

	/**
	 * 追加・解約管理（管理者情報変更メール）のジョイントメールアプリ番号
	 */
	public static final Integer MAIL_PRO_UPD_ADMIN_APP_NO = 3;

	/**
	 * 追加・解約管理（オプション変更メール）のジョイントメールアプリ番号
	 */
	public static final Integer MAIL_PRO_UPD_OPTION_APP_NO = 4;

//	/**
//	 * Groony会社コード
//	 */
//	public static final Integer GROONY_COMPANY_CD = 0;

	/**
	 * GroonyユーザID
	 * 管理画面からジョイントメール(契約追加・解約報告)を利用する際のログイン者として使用
	 */
	public static final String GROONY_ADMIN_USERID = "groony";
	/**
	 * Groonyユーザパスワード
	 * 管理画面からジョイントメール(契約追加・解約報告)を利用する際のログイン者として使用
	 */
	public static final String GROONY_ADMIN_USERPASS = "groony";

	/**
	 * ジョイントメール状況カラーSTYLE(黒)
	 */
	public static final String MPS_STYLE_BLACK = "statBlack";
	/**
	 * ジョイントメール状況カラーSTYLE(赤)
	 */
	public static final String MPS_STYLE_RED = "statRed";
	/**
	 * ジョイントメール状況カラーSTYLE(青)
	 */
	public static final String MPS_STYLE_BLUE = "statBlue";
	/**
	 * ジョイントメール状況カラーSTYLE(緑)
	 */
	public static final String MPS_STYLE_GREEN = "statGreen";
	/**
	 * ジョイントメール状況カラーSTYLE(オレンジ)
	 */
	public static final String MPS_STYLE_ORANGE = "statOrange";
	/**
	 * ジョイントメール状況カラーSTYLE(黄色)
	 */
	public static final String MPS_STYLE_YELLOW = "statYellow";
	/**
	 * ジョイントメール状況カラーSTYLE(グレー)
	 */
	public static final String MPS_STYLE_GRAY = "statGray";
	/**
	 * ジョイントメール状況カラーSTYLE(茶)
	 */
	public static final String MPS_STYLE_BROWN = "statBrouwn";

	/**
	 * メール送信形式(html)
	 */
	public static final String CONTENT_TYPE_HTML = "text/html";

	/**
	 * メール送信形式(text)
	 */
	public static final String CONTENT_TYPE_PLAIN = "text/plain";

	/**
	 * メール送信形式(report)
	 */
	public static final String CONTENT_TYPE_REPORT = "multipart/report";

	/**
	 * 購入履歴表示対象（グループ全体）
	 */
	public static final String GRP_KOKYAKU_ALL = "グループ全体";

	/**
	 * 空メールでのメルマガ購読登録受付アドレスのパラメータ名
	 */
	public static final String HMMA00460_EMPTY_REGIST_MAIL_ADDRESS = "hmma00460.empty.regist.mail.address";

	/**
	 * 空メールでのメルマガ購読解除受付アドレスのパラメータ名
	 */
	public static final String HMMA00460_EMPTYQUIT_MAIL_ADDRESS = "hmma00460.empty.quit.mail.address";

	/**
	 * リッチテキストから/が渡されると%5Cに変換される
	 */
	public static final String RITCH_TEXT_SLUSH = "%5C";

	/**
	 *	改行文字
	 */
	public static final String NEWLINE_STR = "\r\n";

	/**
	 * 改行タグ
	 */
	public static final String HTML_BR_TAG = "<br />";

	/**
	 * responseのwriterで出力するデータ種別(ASCII)
	 */
	public static final String PRINT_TYPE_ASCII = "1";

	/**
	 * responseのwriterで出力するデータ種別(BINARY)
	 */
	public static final String PRINT_TYPE_BINARY = "2";

	/**
	 * responseのwriterで出力するデータ種別(PDF)
	 */
	public static final String PRINT_TYPE_PDF = "3";

	/**
	 * Validationエラー時のFacesMessageのsummary
	 */
	public static final String FACES_MESSAGE_VALID_ERROR_SUMMARY = "バリデーションエラー";

	/**
	 * Conveterエラー時のFacesMessageのsummary
	 */
	public static final String FACES_MESSAGE_CONVERT_ERROR_SUMMARY = "変換エラー";

	/**
	 * セッション切れ中にメール内容表示画面へアクセスされたことを示す値。
	 * null以外は全て↑を示す。
	 */
	public static final String HMMA_JM_MAIL_DIRECT_ACCSESS_URL = "HMMA_JM_MAIL_DIRECT_ACCSESS_URL";

	/**
	 * ログイン画面の[ログイン状態を保持する]チェックボックスの状態を保存するcookieの名称
	 */
	public static final String POWERK_LOGIN_CHECK = "h4tS35h";

	/**
	 * ログイン者に関する情報を保存するcookieの名称
	 */
	public static final String POWERK_LOGIN_INFO = "4gAeMKi7";

	/**
	 * ログイン者の会社コードを保存するcookieの名称
	 */
	public static final String POWERK_COMPANY_INFO = "5gAG4ger5";

	/**
	 * 商品の最大個数
	 */
	public static final int GOODS_AMOUNT_MAX = 9999;

/*----------------------------------------------*/
/* 売上集計に関する定数							*/
/*----------------------------------------------*/
	/**
	 * 時間帯リスト「全時間帯」のコード
	 */
	public static final String TIMELY_ALLCD = "99";
	/**
	 * 担当者グループリスト「無所属」のラベル
	 */
	public static final String TANGROUP_MUSYOZOKU_LABEL = "所属無し";
	/**
	 * 担当者グループリスト「無所属」の値
	 */
	public static final String TANGROUP_MUSYOZOKU_VALUE = "free";
	/**
	 * 担当者グループリスト「無所属」の任意で付けた販促ユーザーコード
	 */
	public static final String TANGROUP_MUSYOZOKU_CD = "0";
	/**
	 * 担当者グループリスト「過去の担当者」のラベル
	 */
	public static final String TANGROUP_OB_LABEL = "過去の担当者";
	/**
	 * 担当者グループリスト「過去の担当者」の値
	 */
	public static final String TANGROUP_OB_VALUE = "ob";
	/**
	 * 商品グループリスト「過去の商品」のラベル
	 */
	public static final String GOSGROUP_OLD_LABEL = "過去の商品";
	/**
	 * 商品グループリスト「過去の商品」の値
	 */
	public static final String GOSGROUP_OLD_VALUE = "olb";

/*----------------------------------------------*/
/* LUCENEに関する定数							*/
/*----------------------------------------------*/
	/**
	 * LUCENEデータのルート
	 */
	public static final String LUCENE_ROOT = "lucene";
	/**
	 * 検索対象データファイル格納フォルダ名
	 */
	public static final String LUCENE_DATA_FOLDER = "lucene_data";
	/**
	 * インデックスファイル格納フォルダ名
	 */
	public static final String LUCENE_INDEX_FOLDER = "lucene_index";

/*----------------------------------------------*/
/* POS関連										*/
/*----------------------------------------------*/
	/**
	 * POS区分（飲食用）
	 */
	public static final String POS_SERVICE_RESTRANT = "1";
	/**
	 * POS区分（理美容用）
	 */
	public static final String POS_SERVICE_BARBER = "2";

	/**
	 * POSサーバオフィスコード
	 */
	public static final Integer POS_SERVER_OFFICE_CD = 0;
	/**
	 * POSサーバ端末ID
	 */
	public static final String POS_SERVER_TERM_ID = "0";

	/**
	 * 返品伝票区分(購入データ)
	 */
	public static final String POS_RETURNED_SAL = "0";
	/**
	 * 返品伝票区分（返品データ）
	 */
	public static final String POS_RETURNED_RET = "1";
	/**
	 * 返品伝票区分（返品元データ）
	 */
	public static final String POS_RETURNED_ORI = "2";

	/**
	 * マーケティングクーポン画面モード（新規）
	 */
	public static final String MC_INPUT_MODE = "I";
	/**
	 * マーケティングクーポン画面モード（編集）
	 */
	public static final String MC_EDIT_MODE = "E";
	/**
	 * マーケティングクーポン区分（自動設定）
	 */
	public static final String MC_COUPON_KBN_AUTO = "0";
	/**
	 * マーケティングクーポン区分（手動設定）
	 */
	public static final String MC_COUPON_KBN_MANUAL = "1";
	/**
	 * マーケティングクーポン区分（新規会員用クーポン）
	 */
	public static final String MC_COUPON_KBN_KAIIN = "2";
	/**
	 * マーケティングクーポン割引種別（商品）
	 */
	public static final String MC_WARI_SYU_GOODS = "1";
	/**
	 * マーケティングクーポン割引種別（会計）
	 */
	public static final String MC_WARI_SYU_ACCOUNT = "2";
	/**
	 * マーケティングクーポン割引区分（円）
	 */
	public static final String MC_DISCOUNT_KBN_YEN = "1";
	/**
	 * マーケティングクーポン割引区分（％）
	 */
	public static final String MC_DISCOUNT_KBN_PERCENT = "2";

	/**
	 * マーケティングクーポンフォルダ名
	 */
	public static final String MC_FOLDER_NAME = "mc";
	/**
	 * マーケティングクーポンの画像フォルダ名
	 */
	public static final String MC_HTML_IMG_FOLDER_NAME = "mchtmlimg";

	/**
	 * 発行クーポン券利用履歴 利用区分(売上)
	 */
	public static final String PCT_USE_KBN_USED = "0";
	/**
	 * 発行クーポン券利用履歴 利用区分(返品)
	 */
	public static final String PCT_USE_KBN_RETURN = "1";

	/**
	 * 売上目標 目標フラグ（商品グループ）
	 */
	public static final String SALES_OBJECTIVES_FLAG_GOODS_GROUP = "1";
	/**
	 * 売上目標 目標フラグ（日）
	 */
	public static final String SALES_OBJECTIVES_FLAG_DAILY = "2";
	/**
	 * 売上目標 目標フラグ（月）
	 */
	public static final String SALES_OBJECTIVES_FLAG_MONTHLY = "3";

	/**
	 * 売上目標 画面モード 入力
	 */
	public static final String SALES_OBJECTIVES_INPUT_MODE = "I";

	/**
	 * 売上目標 画面モード 編集
	 */
	public static final String SALES_OBJECTIVES_EDIT_MODE = "E";

	/**
	 * 売上目標 画面モード 確認
	 */
	public static final String SALES_OBJECTIVES_VIEW_MODE = "V";

	/**
	 * セール区分（円）
	 */
	public static final String SALE_PRICE_KBN_PRICE = "1";
	/**
	 * セール区分（％）
	 */
	public static final String SALE_PRICE_KBN_PERCENT = "2";

	/**
	 * タイムセール区分（円）
	 */
	public static final String TIMESALE_PRICE_KBN_PRICE = "1";
	/**
	 * タイムセール区分（％）
	 */
	public static final String TIMESALE_PRICE_KBN_PERCENT = "2";

	/**
	 * タイムセール実施区分（毎日）
	 */
	public static final String TIMESALE_OPE_KBN_EVERYDAY = "1";
	/**
	 * タイムセール実施区分（曜日指定）
	 */
	public static final String TIMESALE_OPE_KBN_WEEK = "2";
	/**
	 * タイムセール実施区分（期間指定）
	 */
	public static final String TIMESALE_OPE_KBN_PERIOD = "3";

	/**
	 * 最初に表示するアプリ画面(POSポータル)
	 */
	public static final String INIT_PART_POS_PORTAL = "hmma_hmma030_hmma03000";

	/**
	 * 売上区分(技術)
	 */
	public static final String GOODS_SALES_KBN_TECH = "1";
	/**
	 * 売上区分(店販)
	 */
	public static final String GOODS_SALES_KBN_SELL = "2";
	/**
	 * 売上区分(業務)
	 */
	public static final String GOODS_SALES_KBN_WORK = "3";

	/**
	 * 商品区分間商品移動
	 */
	public static final String GOODS_MOVE_TYPE_SALES	= "1";
	/**
	 * 店舗間商品移動
	 */
	public static final String GOODS_MOVE_TYPE_SHOP		= "2";
	/**
	 * 業務用商品消費（移動の一種）
	 */
	public static final String GOODS_MOVE_TYPE_USE		= "3";

	/**
	 * 商品入出庫区分（手動）
	 */
	public static final String GOODS_IN_OUT_KBN_MANUAL = "1";
	/**
	 * 商品入出庫区分（会計時自動）
	 */
	public static final String GOODS_IN_OUT_KBN_AUTO = "2";
	/**
	 * 商品入出庫区分（棚卸調整）
	 */
	public static final String GOODS_IN_OUT_KBN_ADJUST = "3";

	/**
	 * 商品棚卸ステータス区分（入力中）
	 */
	public static final String GOODS_STOCKTAKING_STATUS_KBN_INPUT = "1";
	/**
	 * 商品棚卸ステータス区分（完了済）
	 */
	public static final String GOODS_STOCKTAKING_STATUS_KBN_END = "2";
	/**
	 * 商品棚卸ステータス区分（中止）
	 */
	public static final String GOODS_STOCKTAKING_STATUS_KBN_CANCEL = "3";

	/**
	 * 予約可能期間日数 デフォルト値
	 */
	public static final int PSM_AVAILABLE_RESERVE_TERM_DEFAULT = 30;

	/**
	 * 入出庫事象コード 注文に対する入庫
	 */
	public static final int GOODS_IN_OUT_OPERATION_IN_ORDER			= 11;

	/**
	 * 入出庫事象コード 返品に対する入庫
	 */
	public static final int GOODS_IN_OUT_OPERATION_IN_RETRUN		= 12;

	/**
	 * 入出庫事象コード 店舗間商品移動時の入庫
	 */
	public static final int GOODS_IN_OUT_OPERATION_IN_MOVE_OFFICE	= 13;

	/**
	 * 入出庫事象コード 商品区分間商品移動時の入庫
	 */
	public static final int GOODS_IN_OUT_OPERATION_IN_MOVE_SALES	= 14;

	/**
	 * 入出庫事象コード 販売に対する出庫
	 */
	public static final int GOODS_IN_OUT_OPERATION_OUT_SALES		= 21;

	/**
	 * 入出庫事象コード 調整に対する出庫
	 */
	public static final int GOODS_IN_OUT_OPERATION_OUT_DISPOSAL		= 22;

	/**
	 * 入出庫事象コード 店舗間商品移動時の出庫
	 */
	public static final int GOODS_IN_OUT_OPERATION_OUT_MOVE_OFFICE	= 23;

	/**
	 * 入出庫事象コード 商品区分間商品移動時の出庫
	 */
	public static final int GOODS_IN_OUT_OPERATION_OUT_MOVE_SALES	= 24;

	/**
	 * 割引計算順序 割引額を適用後に割引率を適用
	 */
	public static final Integer DISCOUNT_CALC_PRIORITY_PRICE = 1;

	/**
	 * 割引計算順序 割引率を適用後に割引額を適用
	 */
	public static final Integer DISCOUNT_CALC_PRIORITY_PERCENT = 2;

	/**
	 * POSアプリ区分(pos_app_kbn) SG-Lite（リポジトリ：android-pos-as）
	 */
	public static final String POS_TERM_POS_APP_KBN_SGLITE = "1";

	/**
	 * POSアプリ区分(pos_app_kbn) PX-1000（リポジトリ：px-1000）
	 */
	public static final String POS_TERM_POS_APP_KBN_PX1000 = "2";

/*----------------------------------------------*/
/* 店舗グループ関連								*/
/*----------------------------------------------*/
	/**
	 * 店舗グループ区分（全店）
	 */
	public static final String TENPO_GROUP_KBN_ALL = "0";
	/**
	 * 店舗グループ区分（単独店舗）
	 */
	public static final String TENPO_GROUP_KBN_ONE = "1";
	/**
	 * 店舗グループ名（全店）
	 */
	public static final String TENPO_GROUP_NAME_ALL = "全店";



/*----------------------------------------------*/
/* 汎用マスタ　アイテムコード（グループウェア）	*/
/*----------------------------------------------*/
	/**
	 * 重要度区分（低い）
	 */
	public static final String IMPORTANT_KBN_LOW = "1";
	/**
	 * 重要度区分（普通）
	 */
	public static final String IMPORTANT_KBN_NORAML = "2";
	/**
	 * 重要度区分（高い）
	 */
	public static final String IMPORTANT_KBN_HIGH = "3";

	/**
	 * 公開区分（公開しない）
	 */
	public static final String OPEN_KBN_NO = "1";
	/**
	 * 公開区分（公開する）
	 */
	public static final String OPEN_KBN_YES = "2";

	/**
	 * 会う人 入力区分（顧客から選択）
	 */
	public static final String MEETING_PERSON_INPUT_KBN_KOKYAKU = "1";
	/**
	 * 会う人 入力区分（フリー入力）
	 */
	public static final String MEETING_PERSON_INPUT_KBN_FREE = "2";

	/**
	 * ToDo繰り越し区分（繰り越さない）
	 */
	public static final String TI_TAKE_OVER_KBN_NO = "1";
	/**
	 * ToDo繰り越し区分（自動で繰り越す）
	 */
	public static final String TI_TAKE_OVER_KBN_AUTO = "2";
	/**
	 * ToDo繰り越し区分（繰り越すかどうか確認する）
	 */
	public static final String TI_TAKE_OVER_KBN_CONFIRM = "3";

/*----------------------------------------------*/
/* グループウェア関連							*/
/*----------------------------------------------*/
	/**
	 * ガジェットコード(ToDo)
	 */
	public static final String GADGET_CD_TODO = "todo";

	/**
	 * ガジェットコード(シフト表)
	 */
	public static final String GADGET_CD_SHIFT = "shift";

	/**
	 * ガジェットコード(スケジュール)
	 */
	public static final String GADGET_CD_SCHEDULE = "schedule";

	/**
	 * ガジェットコード(新着メール)
	 */
	public static final String GADGET_CD_NEWMAIL = "newmail";

	/**
	 * ガジェットコード(掲示板)
	 */
	public static final String GADGET_CD_BBS = "bbs";

	/**
	 * ガジェットコード(RSS)
	 */
	public static final String GADGET_CD_RSS = "rss";

	/**
	 * ガジェットコード(メーリングリスト)
	 */
	public static final String GADGET_CD_ML = "ml";

	/**
	 * ガジェットコード(ガントチャート)
	 */
	public static final String GADGET_CD_GANT = "gant";

	/**
	 * ガジェットコード(メンバ一覧)
	 */
	public static final String GADGET_CD_PROJECTMEMBER = "projectmember";

	/**
	 * ガジェット表示列ID（1列目）
	 */
	public static final String GADGET_DISP_COLUMN_1 = "sort1";
	/**
	 * ガジェット表示列ID（2列目）
	 */
	public static final String GADGET_DISP_COLUMN_2 = "sort2";
	/**
	 * ガジェット表示列ID（3列目）
	 */
	public static final String GADGET_DISP_COLUMN_3 = "sort3";

	/**
	 * ToDo・スケジュール
	 * 相互データ登録区分（相互登録無し）
	 */
	public static final String TI_SCH_MUTUAL_KBN_NO = "1";
	/**
	 * ToDo・スケジュール
	 * 相互データ登録区分（ToDoからの登録）
	 */
	public static final String TI_SCH_MUTUAL_KBN_TODO = "2";
	/**
	 * ToDo・スケジュール
	 * 相互データ登録区分（スケジュールからの登録）
	 */
	public static final String TI_SCH_MUTUAL_KBN_SCHEDULE = "3";
	/**
	 * 勤怠管理
	 * 更新端末（PCから更新）
	 */
	public static final String AS_UPDATE_TERMINAL_PC = "1";
	/**
	 * 勤怠管理
	 * 更新端末（モバイルから更新）
	 */
	public static final String AS_UPDATE_TERMINAL_MOBILE = "2";

	/**
	 * RSS１サイトあたりの表示件数
	 */
	public static final String RSS_DISP_NUMBER = "5";
/*----------------------------------------------*/
/* 会社別汎用マスタ　汎用コード					*/
/*----------------------------------------------*/
	/**
	 * 行動区分
	 */
	public static final String CHCD_ACTION_KBN = "0000000002";
	/**
	 * 休日区分
	 */
	public static final String CHCD_HOLIDAY_KBN = "0000000003";

	/**
	 * 初診率・継続率分析アイテム(ケイズカスタマイズ)
	 */
	public static final String CHCD_KEIZ_ANALYSIS_ITEM = "02200000J1";

/*----------------------------------------------*/
/* グラフ作成関連	定数						*/
/*----------------------------------------------*/
	/**
	 * グラフデータがないときに表示するメッセージ
	 */
	public static final String GRAPH_NO_DATA = "グラフデータがありません";

/*----------------------------------------------*/
/* 共通			定数								*/
/*----------------------------------------------*/
	/**
	 * ログアウトステータス
	 */
	public static final String LOGOUT_STATUS = "LOGOUT_STATUS";

	/**
	 * 画像伸縮の出力形式 JPG
	 */
	public static final int RESCALER_JPG = 0;

	/**
	 * 画像伸縮の出力形式 PNG
	 */
	public static final int RESCALER_PNG = 1;

/*----------------------------------------------*/
/* モバイル用		定数								*/
/*----------------------------------------------*/
//	/**
//	 *
//	 */
//	public static final String KOKYAKU_LOGIN_ERROR = "hmmb03";
//	/**
//	 *
//	 */
//	public static final String KOKYAKU_LOGIN_PAGE = "hmmb/hmmb031/hmmb03100.html";
	/**
	 * 非販促ユーザーエラーページ
	 */
	public static final String USER_ERROR_PAGE = "hmmb/error/error.html";

	/**
	 * ログインユーザ情報のセッションキー
	 */
	public static final String HMMB_LOGIN_USER_SESSION_KEY = "HMMB_LOGIN_USER_SESSION_KEY";

	/**
	 * ログインユーザ情報のセッションキー
	 */
	public static final String HMMB_LOGIN_SESSION_KEY = "HMMB_LOGIN_SESSION_KEY";

	/**
	 * セッションタイムアウトしたとき用の会社コードのセッションキー
	 */
	public static final String SESSION_TIMEOUT_COMPANY_CD = "SESSION_TIMEOUT_COMPANY_CD";

/*----------------------------------------------*/
/* LiveMembers 携帯版 定数						*/
/*----------------------------------------------*/

	/**
	 * 遷移元アプリ
	 */
	public static final String HMMK_PREVIOUS_VIEWID_ERROR = "hmmk";
	/**
	 * ログイン画面ID
	 */
	public static final String HMMK_LOGIN_PAGE = "hmmk00100.html";
	/**
	 * ログインユーザ情報のセッションキー
	 */
	public static final String HMMK_LOGIN_USER_SESSION_KEY = "HMMK_LOGIN_USER_SESSION_KEY";

	/**
	 * 会員登録空メールの待ち受けメールアドレス
	 */
	public static final String HMMK000_EMP_KAIIN_MAIL_RECIVER_ADDRESS = "hmmk000.emp.kaiin.mail.reciver.address";

	/**
	 * 会員登録空メールの待ち受けメールアカウント
	 */
	public static final String HMMK000_EMP_KAIIN_MAIL_RECIVER_ACOUNT = "hmmk000.emp.kaiin.mail.reciver.acount";

	/**
	 * 会員登録空メールの待ち受けメールアカウントのパスワード
	 */
	public static final String HMMK000_EMP_KAIIN_MAIL_RECIVER_ACOUNT_PASS = "hmmk000.emp.kaiin.mail.reciver.acount.pass";

	/**
	 * 会員メール登録区分（新規）
	 */
	public static final String KAIIN_MAIL_REGISTER_KBN_NEW = "0";

	/**
	 * 会員メール登録区分（既存）
	 */
	public static final String KAIIN_MAIL_REGISTER_KBN_EXISTING = "1";

	/**
	 * 会員メール登録番号（変更）
	 */
	public static final String KAIIN_MAIL_REGISTER_KBN_MODIFY = "2";

	/**
	 * 予約受付画面ID
	 */
	public static final String HMMK01000 = "Hmmk01000";

	/**
	 * 店舗変更画面ID
	 */
	public static final String HMMK01011 = "Hmmk01011";

	/**
	 * LiveMembers 携帯版 メニュー画面URL
	 */
	public static final String HMMK00101_URL = "hmmk/hmmk001/hmmk00101.html";

	/**
	 * LiveMembers 携帯版 会員情報更新完了画面URL
	 */
	public static final String HMMK00402_URL = "hmmk/hmmk004/hmmk00402.html";

	/**
	 * 予約状態 ご予約可能
	 */
	public static final String RESERV_STATUS_OK = "0";

	/**
	 * 予約状態 一部ご予約可能(お電話にてお問合わせください。)
	 */
	public static final String RESERV_STATUS_TEL = "1";

	/**
	 * 予約状態 ご予約不可
	 */
	public static final String RESERV_STATUS_NG = "2";

	/*----------------------------------------------*/
	/* PC Live Members（HMML）	定数				*/
	/*----------------------------------------------*/

	/**
	 * ログインユーザ情報のセッションキー
	 */
	public static final String HMML_LOGIN_USER_SESSION_KEY = "HMML_LOGIN_USER_SESSION_KEY";

	/**
	 * HMML 共通データのセッションキー
	 */
	public static final String HMML_COMMON_DATA_SESSION_KEY = "HMML_COMMON_DATA_SESSION_KEY";

	/*----------------------------------------------*/
	/* ECサイト（HMME）	定数						*/
	/*----------------------------------------------*/

	/**
	 * ログインユーザ情報のセッションキー
	 */
	public static final String HMME_LOGIN_USER_SESSION_KEY = "HMME_LOGIN_USER_SESSION_KEY";

	/**
	 * プレビューフラグ
	 */
	public static final String SESSION_PREVIEW_LAYOUT_FLG_NAME = "previewLayoutFlg";


/*----------------------------------------------*/
/* セッションキー								*/
/*----------------------------------------------*/
	/**
	 * ログインユーザ情報のセッションキー
	 */
	public static final String HMMA_LOGIN_USER_SESSION_KEY = "HMMA_LOGIN_USER_SESSION_KEY";

	/**
	 * 会社コード情報のセッションキー
	 */
	public static final String HMMA_COMPANY_CD_SESSION_KEY = "HMMA_COMPANY_CD_SESSION_KEY";

	/**
	 * CTI着信電話番号のセッションキー
	 */
	public static final String HMMA_CTI_TEL_NO_SESSION_KEY = "HMMA_CTI_TEL_NO_SESSION_KEY";

	/**
	 * CTI着信契約番号のセッションキー
	 */
	public static final String HMMA_CTI_KOKYAKU_CD_SESSION_KEY = "HMMA_CTI_KOKYAKU_CD_SESSION_KEY";

	/**
	 * サイドメニュー開閉状態
	 * session attribute名
	 * #現在未使用
	 */
	public static final String SIDE_MENU_STS = "side_menu_sts";

	/**
	 * アプリメニュー開閉状態
	 * session attribute名
	 * # 10/04/19現在 未使用
	 */
	public static final String APP_MENU_STS = "app_menu_sts";

	/**
	 * アプリメニュー表示部の高さ
	 * session attribute名
	 */
	public static final String APP_MENU_HEIGHT = "app_menu_height";

	/**
	 * デフォルト表示メニューリスト session キー
	 */
	public static final String SESSION_DEFAULT_APP_MENU_KEY = "SESSION_DEFAULT_APP_MENU_KEY";

	/**
	 * その他として表示するメニューリスト session キー
	 */
	public static final String SESSION_ETC_APP_MENU_KEY = "SESSION_ETC_APP_MENU_KEY";

	/**
	 * セールスウェアメニューリスト session キー
	 */
	public static final String SESSION_SALES_APP_MENU_KEY = "SESSION_SALES_APP_MENU_KEY";

	/**
	 * グループウェアメニューリスト session キー
	 */
	public static final String SESSION_GROUP_APP_MENU_KEY = "SESSION_GROUP_APP_MENU_KEY";

	/**
	 * POSメニューリスト session キー
	 */
	public static final String SESSION_POS_APP_MENU_KEY = "SESSION_POS_APP_MENU_KEY";

	/**
	 * 顧客メールアドレス区分のアイコン画像（PC）
	 */
	public static final String MAIL_ADDRESS_KBN_IMG_PC = "../../../img/hmma/icon/pc.gif";

	/**
	 * 顧客メールアドレス区分のアイコン画像（携帯）
	 */
	public static final String MAIL_ADDRESS_KBN_IMG_MOBILE = "../../../img/hmma/icon/mobile.gif";

	/**
	 * POSハンディ 会社コード session キー
	 */
	public static final String HMMH_SESSION_COMPANY_CD = "HMMH_SESSION_COMPANY_CD";

	/**
	 * POSハンディ オフィスコード session キー
	 */
	public static final String HMMH_SESSION_OFFICE_CD = "HMMH_SESSION_OFFICE_CD";

	/**
	 * tochar フォーマット文字列 年
	 */
	public static final String FORMAT_YYYY = "yyyy";

	/**
	 * tochar フォーマット文字列 年月
	 */
	public static final String FORMAT_YYYYMM = "yyyy/MM";

	/**
	 * tochar フォーマット文字列 年月日
	 */
	public static final String FORMAT_YYYYMMDD = "yyyy/MM/dd";

	/**
	 * 白色コード
	 */
	public static final String WHITE_COLOR_CD = "FFFFFF";

	/**
	 * 黒色コード
	 */
	public static final String BLACK_COLOR_CD = "000000";

	/**
	 * ログインロック解除のメール件名
	 */
	public static final String LOGIN_LOCK_CANCEL_SUBJECT = "LOGIN_LOCK_CANCEL_SUBJECT";

	/**
	 * POPサムネイルファイル名
	 */
	public static final String POP_THUMBNAIL_FILE_NAME = "popthumbnail.gif";

	/**
	 * メルマガ購読登録のお知らせデフォルト文言
	 */
	public static final String PARAM_MG_ANNOUNCE_DEFULT_TEXT = "mg.announce.defult.text";

	/**
	 * メルマガ購読登録の備考項目名
	 */
	public static final String PARAM_MG_BIKOU_ITEM_NAME = "mg.bikou.item.name";



/*----------------------------------------------*/
/* ext3に関するETC								*/
/*----------------------------------------------*/
	/**
	 * 1フォルダ内に蓄積するファイル数の上限値
	 * （プログラム側での制限。実際の上限は31998。）
	 */
	public static final Integer MPF_DIRECTORY_LIMIT = 10000;

	/**
	 * 顧客データ１フォルダ内に蓄積するファイル数の上限値
	 * （プログラム側での制限。実際の上限は31998。）
	 */
	public static final Integer KOKYAKU_DIRECTORY_LIMIT = 10000;

	/**
	 * 顧客データディレクトリ名
	 */
	public static final String KOKYAKU_FOLDER_NAME = "kokyaku";


/*----------------------------------------------*/
/* hmmn系 契約情報通知メール関連				*/
/*----------------------------------------------*/
	/**
	 * 新規契約時 通知メール件名
	 */
	public static final String KEIYAKU_NEW_MAIL_SUBJECT = "keiyaku.new.mail.subject";

	/**
	 * 新規契約時 通知メール本文
	 */
	public static final String KEIYAKU_NEW_MAIL_BODY = "keiyaku.new.mail.body";

	/**
	 * 契約追加時 通知メール件名
	 */
	public static final String KEIYAKU_ADD_MAIL_SUBJECT = "keiyaku.add.mail.subject";

	/**
	 * 契約追加時 通知メール本文
	 */
	public static final String KEIYAKU_ADD_MAIL_BODY = "keiyaku.add.mail.body";

	/**
	 * 契約削除時 通知メール件名
	 */
	public static final String KEIYAKU_KAIYAKU_MAIL_SUBJECT = "keiyaku.kaiyaku.mail.subject";

	/**
	 * 契約削除時 通知メール本文
	 */
	public static final String KEIYAKU_KAIYAKU_MAIL_BODY = "keiyaku.kaiyaku.mail.body";

	/**
	 * クライアントへのメールが送信された事をGroony担当者宛てに通知するメール件名
	 */
	public static final String KEIYAKU_GROONY_MAIL_SUBJECT = "keiyaku.groony.mail.subject";

	/**
	 * クライアントへのメールが送信された事をGroony担当者宛てに通知するメール本文
	 */
	public static final String KEIYAKU_GROONY_MAIL_BODY = "keiyaku.groony.mail.body";

	/**
	 * 契約通知メール置換文字列（顧客名）
	 */
	public static final String KEIYAKU_MAIL_REPLACE_CLIENT = "{client}";

	/**
	 * 契約通知メール置換文字列（日付）
	 */
	public static final String KEIYAKU_MAIL_REPLACE_DATE = "{date}";

	/**
	 * 契約通知メール置換文字列（URL）
	 */
	public static final String KEIYAKU_MAIL_REPLACE_URL = "{url}";

	/**
	 * 契約通知メール置換文字列（ID）
	 */
	public static final String KEIYAKU_MAIL_REPLACE_ID = "{id}";

	/**
	 * 契約通知メール置換文字列（パスワード）
	 */
	public static final String KEIYAKU_MAIL_REPLACE_PASS = "{pass}";

	/**
	 * 契約通知メール置換文字列（アプリケーション）
	 */
	public static final String KEIYAKU_MAIL_REPLACE_APP = "{app}";

	/**
	 * クライアントへのメール送信をGroony社員へ通知するメール置換文字列（メール本文）
	 */
	public static final String KEIYAKU_MAIL_REPLACE_CONTENTS = "{contents}";

	/**
	 * クライアントへのメール送信をGroony社員へ通知するメール置換文字列（送信日時）
	 */
	public static final String KEIYAKU_MAIL_REPLACE_SEND_DATE = "{send_date}";

	/**
	 * 契約通知メール　当日の通知メールの日付部分文言
	 */
	public static final String KEIYAKU_MAIL_DATE_TODAY = "本日";
/*----------------------------------------------*/
/* ここまで　hmmn系 契約情報通知メール関連		*/
/*----------------------------------------------*/

	/**
	 * 顧客luceneインデックスデータ更新区分（登録）
	 */
	public static final String KOKYAKU_LUCENE_INDEX_UPD_KBN_INS= "1";

	/**
	 * 顧客luceneインデックスデータ更新区分（削除）
	 */
	public static final String KOKYAKU_LUCENE_INDEX_UPD_KBN_DEL= "2";


/*----------------------------------------------*/
/* マスタメンテの機能制御。汎用マスタの"0000000099"*/
/*----------------------------------------------*/

	/**
	 * 会員登録済みアドレスへの通知
	 */
	public static final String APP_FUNCTION_CTRL_MAIL_SEND_TO_KOKYAKU= "1";
	/**
	 * セカンドディスプレイ物販
	 */
	public static final String APP_FUNCTION_CTRL_BUPAN= "2";
	/**
	 * RF設定
	 */
	public static final String APP_FUNCTION_CTRL_RF= "3";
	/**
	 * 会員ページ予約受付設定
	 */
	public static final String APP_FUNCTION_CTRL_KAIIN_YOYAKU= "4";
	/**
	 * ポイント設定
	 */
	public static final String APP_FUNCTION_CTRL_POINT= "6";
	/**
	 * 会員募集設定
	 */
	public static final String APP_FUNCTION_CTRL_KAIIN_BOSYU= "7";
	/**
	 * セール設定
	 */
	public static final String APP_FUNCTION_CTRL_SALES= "8";

	/**
	 * シフトカスタマイズ用
	 */
	public static final String HMMA_CUSTOMIZE_SHIFT = "hmma09083.customize.shift";

	/**
	 * シフトカスタマイズ表示（Hmma09087.Page表示）
	 */
	public static final String HM_CUSTOMIZE_SHIFT_ON = "on";

	/**
	 * シフトカスタマイズ非表示（Hmma09086.Page表示）
	 */
	public static final String HM_CUSTOMIZE_SHIFT_OFF = "off";

	/**
	 * エクスパンド向けカスタマイズ用
	 */
	public static final String HMMA_CUSTOMIZE_EXPAND = "hmma.customize.expand";

	/**
	 * RINX向けカスタマイズ用
	 */
	public static final String CUSTOMIZE_RINX = "customize.rinx";

	/**
	 * 大器向けカスタマイズ用
	 */
	public static final String HMMA_CUSTOMIZE_DAIKI = "hmma.customize.daiki";

	/**
	 * セルトリカスタマイズ用
	 */
	public static final String HMMA_CUSTOMIZE_CELTORI = "hmma.customize.celtori";

	/**
	 * 施術時間測定用
	 */
	public static final String MEASURE_TIME_MODE = "measure.time.mode";
/*----------------------------------------------*/
/* 登録元サービス								*/
/*----------------------------------------------*/

	/**
	 * 登録元サービス(ライブメンバーPCサイト)
	 */
	public static final String REG_KBN_LMPC = "1";

/*----------------------------------------------*/
/* 顧客グループ項目の入力形式。汎用マスタの"0000000100"*/
/*----------------------------------------------*/

	/**
	 * テキスト形式
	 */
	public static final String KGI_ITEM_ATTRI_TEXT= "1";
	/**
	 * 日付形式
	 */
	public static final String KGI_ITEM_ATTRI_DATE= "2";
	/**
	 * チェック形式
	 */
	public static final String KGI_ITEM_ATTRI_CHECK= "3";
	/**
	 * リスト形式
	 */
	public static final String KGI_ITEM_ATTRI_SELECT= "4";

/*----------------------------------------------*/
/* ECサイト決済方法（汎用マスタに持っているが判断のため）
/*----------------------------------------------*/

	/**
	 * クレジットカード
	 */
	public static final String SETTLEMENT_CREDIT = "1";
	/**
	 * コンビニ決済
	 */
	public static final String SETTLEMENT_CONVENI = "2";
	/**
	 * 銀行振込
	 */
	public static final String SETTLEMENT_BANK = "3";
	/**
	 * 代引き
	 */
	public static final String SETTLEMENT_ACT = "5";
	/**
	 * クレジットカード（ベリトランス）
	 */
	public static final String SETTLEMENT_CREDIT_VERITRANS = "4";

	/**
	 * クレジットカード（ROBOT PAYMENT）
	 */
	public static final String SETTLEMENT_CREDIT_ROBOT_PAYMENT = "6";


/*----------------------------------------------*/
/* ECサイト商品の状態（汎用マスタに持っているが判断のため）
/*----------------------------------------------*/

	/**
	 * クレジットカード未決済
	 */
	public static final String NOT_CREDIT_COMPLETE = "1";

	/**
	 * クレジットカード決済済み
	 */
	public static final String CREDIT_COMPLETE = "2";

	/**
	 * 未入金
	 */
	public static final String NOT_MONEY_RECEIVED = "3";

	/**
	 * 入金済み
	 */
	public static final String MONEY_RECEIVED = "4";

	/**
	 * 配送完了
	 */
	public static final String DELIVERY_COMPLETE = "5";

/*----------------------------------------------*/
/* ECサイト決済手数料
/*----------------------------------------------*/

	/**
	 * 決済手数料区分（無料）
	 */
	public static final Integer FREE_FEE = 1;

	/**
	 * 決済手数料区分（一律）
	 */
	public static final Integer UNIFORMLY_FEE = 2;

	/**
	 * 決済手数料区分（範囲指定）
	 */
	public static final Integer RANGE_FEE = 3;

/*----------------------------------------------*/
/* ECサイト手数料計算方法
/*----------------------------------------------*/

	/**
	 * 手数料計算方法（商品代金合計）
	 */
	public static final Integer BY_SUB_TOTAL = 1;

	/**
	 * 手数料計算方法（決済総額）
	 */
	public static final Integer BY_AMOUNT = 2;

/*----------------------------------------------*/
/* ECサイト送料
/*----------------------------------------------*/

	/**
	 * 送料種別（無料）
	 */
	public static final Integer FREE_POSTAGE = 1;

	/**
	 * 送料種別（一律）
	 */
	public static final Integer UNIFORMLY_POSTAGE = 2;

	/**
	 * 送料種別（都道府県別）
	 */
	public static final Integer BYADDRESS_POSTAGE = 3;

	/**
	 * 送料種別（商品合計金額別）
	 */
	public static final Integer BYGOODSPRICE_POSTAGE = 4;

	/**
	 * 送料種別（別途連絡）
	 */
	public static final Integer CONTACT_POSTAGE = 5;

/*----------------------------------------------*/
/* ECサイト配送完了（テーブルec_customer_mail_bodyのecm_method_cdに使用）
/*----------------------------------------------*/

	/**
	 * 配送完了
	 */
	public static final String ECM_METHOD_CD_DELIVERY_COMPLETE = "delivery_complete";

/*----------------------------------------------*/
/* ECサイト：購入者宛てメール
/*----------------------------------------------*/

	/**
	 * "ECサイト：クレジットカードでの購入者宛てメールタイトル"
	 */
	public static final String EC_CARD_COMPLETE_SUBJECT = "ec.card.complete.subject";
	/**
	 * "ECサイト：クレジットカードでの購入者宛てメール本文"
	 */
	public static final String EC_CARD_COMPLETE_BODY = "ec.card.complete.body";
	/**
	 * "ECサイト：コンビニ決済での購入者宛てメールタイトル"
	 */
	public static final String EC_CONVENI_COMPLETE_SUBJECT = "ec.conveni.complete.subject";
	/**
	 * "ECサイト：コンビニ決済での購入者宛てメール本文"
	 */
	public static final String EC_CONVENI_COMPLETE_BODY = "ec.conveni.complete.body";
	/**
	 * "ECサイト：銀行振込での購入者宛てメールタイトル"
	 */
	public static final String EC_BANK_COMPLETE_SUBJECT = "ec.bank.complete.subject";
	/**
	 * "ECサイト：銀行振込での購入者宛てメール本文"
	 */
	public static final String EC_BANK_COMPLETE_BODY = "ec.bank.complete.body";
	/**
	 * "ECサイト：代引きでの購入者宛てメールタイトル"
	 */
	public static final String EC_ACT_COMPLETE_SUBJECT = "ec.act.complete.subject";
	/**
	 * "ECサイト：代引きでの購入者宛てメール本文"
	 */
	public static final String EC_ACT_COMPLETE_BODY = "ec.act.complete.body";
	/**
	 * "ECサイト：配送完了での購入者宛てメールタイトル"
	 */
	public static final String EC_DELIVERY_COMPLETE_SUBJECT = "ec.delivery.complete.subject";
	/**
	 * "ECサイト：配送完了での購入者宛てメール本文"
	 */
	public static final String EC_DELIVERY_COMPLETE_BODY = "ec.delivery.complete.body";

/*----------------------------------------------*/
/* ECサイト：画像無し画像
/*----------------------------------------------*/

	/**
	 * 一覧サムネイル
	 */
	public static final String EC_GOODS_NO_IMAGE_THUMBNAIL = "noimage-s.png";
	/**
	 * 商品詳細
	 */
	public static final String EC_GOODS_NO_IAMGE = "noimage.png";


/*----------------------------------------------*/
/* ECサイト：メール本文置換ラベル
/*----------------------------------------------*/

	/**
	 * 連絡先メールアドレス
	 */
	public static final String EC_MAIL_BODY_LABEL_CONTACT = "{contact}";
	/**
	 * 店舗名
	 */
	public static final String EC_MAIL_BODY_LABEL_OFFICE_NAME = "{officeName}";
	/**
	 * 顧客名
	 */
	public static final String EC_MAIL_BODY_LABEL_NAME = "{name}";
	/**
	 * 顧客住所
	 */
	public static final String EC_MAIL_BODY_LABEL_ADDRESS = "{address}";
	/**
	 * 顧客電話番号
	 */
	public static final String EC_MAIL_BODY_LABEL_TEL = "{tel}";
	/**
	 * 購入商品
	 */
	public static final String EC_MAIL_BODY_LABEL_ORDER = "{order}";

	/**
	 * 店舗名
	 */
	public static final String EC_MAIL_BODY_LABEL_SHOP = "{shop}";

	/**
	 * ECサイトログアウトステータス
	 */
	public static final String LOGOUT_STATUS_EC = "LOGOUT_STATUS_EC";

/*----------------------------------------------*/

	/**
	 * メール本文に付ける返信不可の文章（textメール)
	 */
	public static final String MAIL_NOT_REPLY_TEXT_BODY = "mail.not.reply.text.body";

	/**
	 * メール本文に付ける返信不可の文章（htmlメール)
	 */
	public static final String MAIL_NOT_REPLY_HTML_BODY = "mail.not.reply.html.body";

	/**
	 * 環境に応じたメールドメイン名のparam_cd値
	 */
	public static final String PK_MAIL_DOMAIN = "pk.mail.domain";

/*----------------------------------------------*/
/* チケット（回数券）区分
/*----------------------------------------------*/

	/**
	 * チケット以外
	 */
	public static final String GDS_TICKET_KBN_NOT_TICKET = "0";

	/**
	 * コースチケット
	 */
	public static final String GDS_TICKET_KBN_COURSE_TICKET = "1";

	/**
	 * チャージチケット
	 */
	public static final String GDS_TICKET_KBN_CHARGE_TICKET = "2";

	/**
	 * 月会費
	 */
	public static final String  GDS_TICKET_KBN_MONTHLY_SUBSCRIPTION_TICKET="5";

/*----------------------------------------------*/
/* 特別割引範囲
/*----------------------------------------------*/

	/**
	 * 合計支払い金額から割引
	 */
	public static final String SPECIAL_DISCOUNT_RANGE_BY_TOTAL = "1";

	/**
	 * 商品ごと支払い金額から割引
	 */
	public static final String SPECIAL_DISCOUNT_RANGE_BY_GOODS = "2";

// ** St-muka **
/*----------------------------------------------*/
/* 割引範囲
/*----------------------------------------------*/

	/**
	 * 合計支払い金額から割引
	 */
	public static final String DISCOUNT_TICKET_SYU_BY_TOTAL = "1";

	/**
	 * 商品ごと支払い金額から割引
	 */
	public static final String DISCOUNT_TICKET_SYU_BY_GOODS = "2";

/*----------------------------------------------*/
/* 割引範囲
/*----------------------------------------------*/

	/**
	 * 割引額(金額割引)
	 */
	public static final String DISCOUNT_TICKET_KBN_BY_PRICE = "1";

	/**
	 * 割引率(％割引)
	 */
	public static final String DISCOUNT_TICKET_KBN_BY_PERCENT = "2";
// ** Ed-muka **

/*----------------------------------------------*/
/* 帳票区分
/*----------------------------------------------*/

	/**
	 * その他
	 */
	public static final String GDS_REPORT_KBN_OTHER = "0";

	/**
	 * 指名料
	 */
	public static final String GDS_REPORT_KBN_NOMINATE_FEE = "1";

	/**
	 * 入会金
	 */
	public static final String GDS_REPORT_KBN_ENTRANCE_FEE = "2";

	/**
	 * 解約料
	 */
	public static final String GDS_REPORT_KBN_CANCELLATION_FEE = "3";

/*----------------------------------------------*/
/*  電子マネー・クレジットカード種類
/*----------------------------------------------*/

	/**
	 * その他
	 */
	public static final String CARD_KBN_OTHER = "0";

	/**
	 * クレジットカード
	 */
	public static final String CARD_KBN_CREDIT_CARD = "1";

	/**
	 * 電子マネー
	 */
	public static final String CARD_KBN_E_MONEY = "2";

	/**
	 * ローン
	 */
	public static final String CARD_KBN_LOAN = "3";

	/**
	 * 振込
	 */
	public static final String CARD_KBN_TRANSFER = "4";

	/**
	 * 電子マネー
	 */
	public static final String CARD_KBN_FACTALING = "5";

/*----------------------------------------------*/
/*  販売済コースチケット 利用済み区分
/*----------------------------------------------*/

	/**
	 * 未利用
	 */
	public static final String USED_KBN_UNUSED = "0";

	/**
	 * 利用済み
	 */
	public static final String USED_KBN_USED = "1";

/*----------------------------------------------*/
/*  スタッフ売上 利用区分
/*----------------------------------------------*/

	/**
	 * 販売(売上明細にデータが存在する)
	 */
	public static final String USE_KBN_SALE = "0";

	/**
	 * コースチケット利用(売上明細にデータが存在しない)
	 */
	public static final String USE_KBN_COURSE_USED = "1";

/*----------------------------------------------*/
/* 機種区分										*/
/*----------------------------------------------*/

	/**
	 * 従来版POSレジ
	 */
	public static final String MODEL_KBN_WINDOWS = "0";

	/**
	 * android版POSレジ
	 */
	public static final String MODEL_KBN_ANDROID = "1";

/*----------------------------------------------*/
/* ECサイト：画像パス
/*----------------------------------------------*/

	/**
	 * 画像フォルダ
	 */
	public static final String EC_SITE_DIR = "ec_site";
	/**
	 * ロゴ画像テンポラリフォルダ
	 */
	public static final String EC_TEMP_LOGO_DIR = "logo";
	/**
	 * メイン画像テンポラリフォルダ
	 */
	public static final String EC_TEMP_MAINIMG_DIR = "mainimg";
	/**
	 * 商品ノーイメージ画像テンポラリフォルダ
	 */
	public static final String EC_TEMP_NOIMAGE_DIR = "noimage";
	/**
	 * 商品ノーイメージ（サムネイル）画像テンポラリフォルダ
	 */
	public static final String EC_TEMP_NOIMAGE_S_DIR = "noimage-s";

/*----------------------------------------------*/

/*----------------------------------------------*/
/* ステップメール：カスタマイズ
/*----------------------------------------------*/

	/**
	 * 顧客抽出後に累計売上データの非表示設定
	 */
	public static final String SALES_DATA_HIDE = "sales_data_dide";

/*----------------------------------------------*/
/* ステップメール：ステップ項目
/*----------------------------------------------*/

	/**
	 * 誕生月ステップメール項目
	 */
	public static final Integer STEP_MAIL_BIRTHDAY = 1;

	/**
	 * 特定商品ステップメール項目
	 */
	public static final Integer STEP_MAIL_GOODS = 2;

	/**
	 * 新規来店ステップメール項目
	 */
	public static final Integer STEP_MAIL_FIRST_SALES = 3;

	/**
	 * 2回目来店ステップメール項目
	 */
	public static final Integer STEP_MAIL_SECOND_SALES = 4;

	/**
	 * 3回目来店ステップメール項目
	 */
	public static final Integer STEP_MAIL_THIRD_SALES = 5;

	/**
	 * 4回目以降来店ステップメール項目
	 */
	public static final Integer STEP_MAIL_FOURTH_SALES = 6;

	/*----------------------------------------------*/
	/* 工程詳細
	/*----------------------------------------------*/

	/**
	 * 金額分配率区分(円)
	 */
	public static final Integer MONEY_DIVISION_PRICE = 1;
	/**
	 * 金額分配率区分(％)
	 */
	public static final Integer MONEY_DIVISION_PERCENT = 2;

	/*----------------------------------------------*/
	/* 予約受付カスタマイズ
	/*----------------------------------------------*/

	/**
	 * 予約受付カスタマイズ(ホットヨガ) PC LiveMembers用
	 */
	public static final String HMML_CUSTOMIZE_HOTYOGA = "hmml.customize.hotyoga";
	/**
	 * 予約受付カスタマイズ(ホットヨガ) Mobile LiveMembers用
	 */
	public static final String HMMK_CUSTOMIZE_HOTYOGA = "hmmk.customize.hotyoga";
	/**
	 * 予約受付カスタマイズ表示
	 */
	public static final String HM_CUSTOMIZE_ON = "on";

	/**
	 * 予約受付カスタマイズ(OMG) PC LiveMembers用
	 */
	public static final String HMML_CUSTOMIZE_OMG = "hmml.customize.omg";

	/**
	 * 予約受付カスタマイズ(OMG) Mobile LiveMembers用
	 */
	public static final String HMMK_CUSTOMIZE_OMG = "hmmk.customize.omg";

	/**
	 * カスタマイズ(ケイズ) Mobile LiveMembers用
	 */
	public static final String POS_CUSTOMIZE_KEIZ = "pos.customize.keiz";

	/**
	 * LiveMembersで指名なしの場合の受付可能数の基準（通常：席数）
	 */
	public static final String HMML_STANDARD_VALUE_NOT_NOMINATE_CAPACITY = "hmml.standerdValue.notNominateCapacity";

	/**
	 * 対応可能人数カスタマイズ
	 */
	public static final String HMML_CUSTOMIZE_RESERVATION_CAPACITY = "hmma.customize.reservation.capacity";

	// 2018/10/4 追加パラメータ
	/*
	 * 対応可能人数、LiveMembers予約可能人数の初期値設定
	 */
	public static final String HMMA_RESERVATION_CAPACITY_DEFAULT = "hmma.reservation.capacity.default";
	public static final String HMMA_RESERVATION_CAPACITY_WEB_DEFAULT = "hmma.reservation.capacity.web.default";

	// 2018/10/16 追加パラメータ
	/*
	 * LiveMembers予約可能人数の初期値設定を「選択してください」とする場合
	 */
	public static final String RESERVATION_CAPACITY_WEB_NONE = "none";

	// 2018/9/24 追加パラメータ
	/**
	 * 予約画面にて同一グループ商品選択可否パラメータ
	 */
	public static final String HMMA_RESERVATION_GOODS_GROUP_NOT_DOUBLE = "hmma.reservation.goods.group.not.double";

	// 2018/10/8 追加パラメータ
	/**
	 * Mobile LiveMembers予約画面にて同一グループ商品選択可否パラメータ
	 */
	public static final String HMMK_RESERVATION_GOODS_GROUP_NOT_DOUBLE = "hmmk.reservation.goods.group.not.double";

	// 2018/10/8 追加パラメータ
	/**
	 * PC LiveMembers予約画面にて同一グループ商品選択可否パラメータ
	 */
	public static final String HMML_RESERVATION_GOODS_GROUP_NOT_DOUBLE = "hmml.reservation.goods.group.not.double";

	/**
	 * 予約0分の時のデフォルト値
	 */
	public static final String RESEVATION_DEFAULT_MINUTE = "resevation.default.minute";

	// 2019/8/22 追加パラメータ
	/**
	 * 複数予約使用可否（on:使用可能）
	 */
	public static final String HMMA_RESERVATION_MULTI_USE = "hmma.reservation.multi.use";

	// 2019/9/2 追加パラメータ
	/**
	 * 複数予約での一覧表示最大数
	 */
	public static final String HMMA_RESERVATION_MULTI_LIST_LIMIT = "hmma.reservation.multi.list.limit";

	// 2019/9/2 追加パラメータ
	/**
	 * 複数予約での一覧表示最大数　デフォルト値：100
	 */
	public static final Integer HMMA_RESERVATION_MULTI_LIST_LIMIT_DEF = 100;

	// 2019/9/2 追加パラメータ
	/**
	 * 複数予約での一覧表示月数（カレンダー当月より）（デフォルト値：3）
	 */
	public static final String HMMA_RESERVATION_MULTI_LIST_MONTH = "hmma.reservation.multi.list.month";

	// 2019/9/2 追加パラメータ
	/**
	 * 複数予約での一覧表示月数（カレンダー当月より）デフォルト値：3
	 */
	public static final Integer HMMA_RESERVATION_MULTI_LIST_MONTH_DEF = 3;

	/**
	 * パラメータ 予約管理(hmma/POS)カルテ帯表示カスタマイズ(表示:on、非表示:on以外)
	 */
	public static final String RESERVATION_CUSTOMIZE_OPKARTEDISP = "reservation.customize.opkartedisp";

	/*----------------------------------------------*/
	/* カルテ画像
	/*----------------------------------------------*/
	/**
	 * カルテ画像登録数
	 */
	public static final Integer KARTE_IMAGE_MAX_SIZE = 6;
	/**
     * 顧客カルテフォルダ分割サイズ
     */
    public static final Integer KOKYAKU_KARTE_SEPARATE_SIZE = 10000;
    /**
     * カルテ画像のファイルサイズ(KB)
     */
    public static final String KARTE_IMAGE_BYTE_SIZE = "upload.karte.size.max";

	/*----------------------------------------------*/
	/* 診療詳細区分(ケイズ向けカスタマイズ)
	/*----------------------------------------------*/
	/**
	 * 診療詳細区分 未設定
	 */
    public static final String MEDICAL_DETAIL_KUBUN_NONE = "0";
	/**
	 * 診療詳細区分 新患
	 */
    public static final String MEDICAL_DETAIL_KUBUN_SINKAN = "1";
	/**
	 * 診療詳細区分 再診
	 */
    public static final String MEDICAL_DETAIL_KUBUN_SAISHIN = "2";
	/**
	 * 診療詳細区分 再来
	 */
    public static final String MEDICAL_DETAIL_KUBUN_SAIRAI = "3";
	/**
	 * 診療詳細区分 お試し
	 */
    public static final String MEDICAL_DETAIL_KUBUN_OTAMESHI = "4";

	/*----------------------------------------------*/
	/* 診療状況区分(ケイズ向けカスタマイズ)
	/*----------------------------------------------*/
	/**
	 * 診療状況 未設定
	 */
    public static final String MEDICAL_STATUS_NONE = "0";
	/**
	 * 診療状況 継続
	 */
    public static final String MEDICAL_STATUS_CONTINUE = "1";
	/**
	 * 診療状況 中止
	 */
    public static final String MEDICAL_STATUS_CANCEL = "2";
	/**
	 * 診療状況 終了 end of treatment
	 */
    public static final String MEDICAL_END_OF_TREATMENT = "3";
	/**
	 * 診療状況 その他
	 */
    public static final String MEDICAL_DETAIL_KUBUN_OTHER = "4";

	/*----------------------------------------------*/
	/* 商品グループ領収書区分(ケイズ向けカスタマイズ)
	/*----------------------------------------------*/
	/**
	 * 診療状況 施術代
	 */
    public static final String RECEIPT_GROUPING_CD_OF_OPERATION = "0000000050";
	/**
	 * 診療状況 鍼灸保険診療代
	 */
    public static final String RECEIPT_GROUPING_CD_OF_INSURANCE_FOR_ACUPUNCTURE = "0000000060";
	/**
	 * 診療状況 その他診療代
	 */
    public static final String RECEIPT_GROUPING_CD_OF_MEDICAL_TREATMENT_ETC = "0000000070";
	/**
	 * 診療状況 物販代
	 */
    public static final String RECEIPT_GROUPING_CD_OF_SALES_OF_GOODS = "0000000080";
	/**
	 * 診療状況 カードご利用分
	 */
    public static final String RECEIPT_GROUPING_CD_OF_CARD_USE = "0000000090";

	/*----------------------------------------------*/
	/* 商品グループ売上分類(ケイズ向けカスタマイズ)
	/*----------------------------------------------*/
	/**
	 * 診療詳細区分リスト
	 */
    public static final String SALES_GROUPING_CD_MEDICAL_DETAIL_KBN = "0000000020";
	/**
	 * 診療状況リスト
	 */
	public static final String SALES_GROUPING_CD_MEDICAL_STATUS = "0000000030";
	/**
	 * 領収書費目(但書)リスト
	 */
	public static final String SALES_GROUPING_CD_RECEIPT_ITEM_TITLE = "0000000040";
	/**
	 * 柔整保険グループリスト
	 */
	public static final String SALES_GROUPING_CD_GROUP_OF_ACUPRESSURE_INSURANCE  = "0000000050";
	/**
	 * 鍼灸保険グループリスト
	 */
	public static final String SALES_GROUPING_CD_GROUP_OF_ACUPUNCTURE_INSURANCE = "0000000060";
	/**
	 * 鍼灸保険(院内)グループリスト
	 */
	public static final String SALES_GROUPING_CD_GROUP_OF_ACUPUNCTURE_INSURANCE_INSIDE = "0000000061";
	/**
	 * 鍼灸保険(訪問)グループリスト
	 */
	public static final String SALES_GROUPING_CD_GROUP_OF_ACUPUNCTURE_INSURANCE_VISIT = "0000000062";
	/**
	 * 交通事故グループリスト
	 */
	public static final String SALES_GROUPING_CD_GROUP_OF_TRAFFIC_ACCIDENT = "0000000100";
	/**
	 * 助成関連グループ
	 */
	public static final String SALES_GROUPING_CD_GROUP_OF_SUBSIDY  = "00000002__";
	/**
	 * 助成券グループリスト
	 */
	public static final String SALES_GROUPING_CD_GROUP_OF_FURTHERANCE_TICKET  = "0000000201";
	/**
	 * 生活保護グループリスト
	 */
	public static final String SALES_GROUPING_CD_GROUP_OF_LIVELIHOOD_PROTECTION  = "0000000202";
	/**
	 * 労働災害グループリスト
	 */
	public static final String SALES_GROUPING_CD_GROUP_OF_WORKMENS_ACCIDENT  = "0000000203";
	/**
	 * 医療助成グループリスト
	 */
	public static final String SALES_GROUPING_CD_GROUP_OF_MEDICAL_SUBSIDY  = "0000000204";
	/**
	 * 自費グループリスト
	 */
	public static final String SALES_GROUPING_CD_GROUP_OF_OWN_POCKET = "0000000070";
	/**
	 * 物販グループリスト
	 */
	public static final String SALES_GROUPING_CD_GROUP_OF_MERCHANDISE = "0000000080";

	/*----------------------------------------------*/
	/* 初診率・継続率分析(ケイズ向けカスタマイズ)
	/*----------------------------------------------*/
	/**
	 * 初診率・継続率：「戻る」に含む日数(ケイズカスタマイズ)
	 */
	public static final String CHM_ITEM_CD_INCLUDE_DAYS = "0";
	/**
	 * 初診率・継続率：「戻る」に含む日数(初期値)(ケイズカスタマイズ)
	 */
	public static final Integer INCLUDE_DAYS_DEFAULT_VAL = 7;

	/*----------------------------------------------*/
	/* レセコン連携(ケイズ向けカスタマイズ)
	/*----------------------------------------------*/

	/**
	 * レセコン送信データ暗号化キー
	 */
	public static final String HMMS_ENCRYPT_KEY_REZEPT_LINK_SENDDATA = "hmms.encrypt.key.rezept.link.senddata";

	/**
	 * 正常終了
	 */
	public static final String RZPT_RET_CD_NORMAL_END = "0";

	/**
	 * パラメータ不足
	 */
	public static final String RZPT_RET_CD_ERR_INSUFFICIENT_PARAM = "1";

	/**
	 * パラメータ異常(会社コード)
	 */
	public static final String RZPT_RET_CD_ERR_ILLEGAL_PARAM_COMPANY_CD = "2";

	/**
	 * パラメータ異常(オフィスコード)
	 */
	public static final String RZPT_RET_CD_ERR_ILLEGAL_PARAM_OFFICE_CD = "3";

	/**
	 * パラメータ異常(営業日)
	 */
	public static final String RZPT_RET_CD_ERR_ILLEGAL_PARAM_OPNE_DATE = "4";

	/**
	 * パラメータ異常(存在しない会社コード)
	 */
	public static final String RZPT_RET_CD_ERR_NOT_EXIST_PARAM_COMPANY_CD = "5";

	/**
	 * パラメータ異常(存在しないオフィスコード)
	 */
	public static final String RZPT_RET_CD_ERR_NOT_EXIST_PARAM_OFFICE_CD = "6";
	/**
	 * パラメータ異常(顧客コード)
	 */
	public static final String RZPT_RET_CD_ERR_ILLEGAL_PARAM_KOKYAKU_CD = "7";

	/**
	 * 予期しないエラー
	 */
	public static final String RZPT_RET_CD_ERR_UNEXPECTED_ERROR = "9";

	/*----------------------------------------------*/
	/* 顧客マイレージ
	/*----------------------------------------------*/

	/**
	 * 売上区分(施術)
	 */
	public static final String KM_SALES_KBN_SEJYUTU = "1";
	/**
	 * 売上区分(店販)
	 */
	public static final String KM_SALES_KBN_TENPAN = "2";
	/**
	 * 売上区分(両方)
	 */
	public static final String KM_SALES_KBN_BOTH = "3";


	/**
	 * 顧客の一括操作、インポート、エクスポート機能の表示切替
	 */
	public static final String HMMA017_CUSTOMERS_DATA_IMPORT_ENABLE = "hmma017.customers.data.import.enable";
	/**
	 * 顧客の一括操作、インポート、エクスポート機能表示
	 */
	public static final String HMMA017_CUSTOMERS_DATA_IMPORT_ENABLE_ON = "on";
	/**
	 * 大量顧客などでエクスポートを実行すると危険な会社は抑制(無効に)するためのフラグ
	 */
	public static final String HMMA017_DATA_EXPORT_DISABLE = "hmma017.data.export.disable";

    /*----------------------------------------------*/
    /*  容量制限
    /*----------------------------------------------*/

	/**
	 * 汎用マスタ
	 * 汎用コード
	 * 容量制限 ファイルの種類
	 */
	public static final String HCD_FILE_TYPE = "0000000118";

	/**
	 * 汎用マスタ
	 * 容量制限 ファイルの種類
	 * アイテムコード
	 * 電子カルテ（画像）
	 */
	public static final String HCD_FILE_TYPE_1 = "1";

	/**
	 * 汎用マスタ
	 * 容量制限 ファイルの種類
	 * アイテムコード
	 * カルテ取り込み画像
	 */
	public static final String HCD_FILE_TYPE_2 = "2";

	/**
	 * 汎用マスタ
	 * 容量制限 ファイルの種類
	 * アイテムコード
	 * 電子カルテ（契約書）
	 */
	public static final String HCD_FILE_TYPE_3 = "3";

	/**
	 * 汎用マスタ
	 * 容量制限 ファイルの種類
	 * アイテムコード
	 * 電子カルテ（バックアップ）
	 */
	public static final String HCD_FILE_TYPE_4 = "4";

	/**
	 * 汎用マスタ
	 * 汎用コード
	 * 容量制限 契約ファイルサイズ
	 */
	public static final String HCD_SIZE_LIMIT = "0000000119";

	/**
	 * 容量制限
	 * 別領域フォルダ名
	 */
	public static final String SIZE_LIMIT_STORE_FOLDER = "store";

	/**
	 * 容量制限
	 * デフォルトサイズ 5G
	 */
	public static final Long SIZE_LIMIT_DEFAULT = 5368709120L;
	public static final String SIZE_LIMIT_DEFAULT_STR = "5368709120";

    /*----------------------------------------------*/
    /*  ブランド　クレジットカード決済
    /*----------------------------------------------*/
	/**
	 * クレジットカード決済なし
	 */
	public static final String CARD_BRAND_ZERO = "0";

    /**
   	 * VISA
   	 */
   	public static final String CARD_BRAND_VISA = "1";

   	/**
   	 * MasterCard
   	 */
   	public static final String CARD_BRAND_MASTERCARD = "2";

   	/**
   	 * JCB
   	 */
   	public static final String CARD_BRAND_JCB = "3";

   	/**
   	 * AmericanExpress
   	 */
   	public static final String CARD_BRAND_AMERICANEXP = "4";

   	/**
   	 * DinersClubInternational
   	 */
   	public static final String CARD_BRAND_DINERSCLUB = "5";

	/*----------------------------------------------*/
	/* 年代
	/*----------------------------------------------*/

	/**
	 * 比較演算子(未満)
	 */
	public static final String OPERATOR_KBN_LESS = "0";
	/**
	 * 比較演算子(以上)
	 */
	public static final String OPERATOR_KBN_NOT_LESS = "1";

	/*----------------------------------------------*/
	/* 日本ビューティ
	/*----------------------------------------------*/

	/**
	 * 区分（預り残高）
	 */
	public static final Integer KBN_DEPOSIT = 3;

	/**
	 * 区分（棚卸）
	 */
	public static final Integer KBN_STOCKTAKING = 10;

	/**
	 * 税種別（税別）
	 */
	public static final String TAX_EXCLUDED = "0";

	/**
	 * 税種別（税込）
	 */
	public static final String TAX_INCLUDED = "1";

	/**
	 * 税区分(税込)
	 */
	public static final String TAX_KBN_ZEIKOMI = "0";

	/**
	 * 税区分(税抜)
	 */
	public static final String TAX_KBN_ZEINUKI = "1";

	/**
	 * 税区分(非課税)
	 */
	public static final String TAX_KBN_HIKAZEI = "2";

	/**
	 * 税区分
	 */
	public static final String HCD_DISCOUNT_TAX_KBN = "0000000122";

	/**
	 * キャンセル数区分
	 */
	public static final String HCD_CANCEL_COUNT_KBN = "0000000127";

	/**
	 * 表示区分
	 */
	public static final String HCD_DSP_KBN = "0000000128";

	/**
	 * 小口現金入金
	 */
	public static final String CASHBOOK_IN_MONERY = "1";

	/**
	 * 小口現金出金
	 */
	public static final String CASHBOOK_OUT_MONERY = "2";

	/**
	 * LiveMembers商品価格表示区分(税込)
	 */
	public static final String LM_GOODS_DISP_TAX_KBN_ZEIKOMI = "0";

	/**
	 * LiveMembers商品価格表示区分(税抜)
	 */
	public static final String LM_GOODS_DISP_TAX_KBN_ZEINUKI = "1";

	/**
	 * 売上区分(業務)
	 */
	public static final String GOODS_SALES_KBN_WORK_BEAUTY = "8";

	/**
	 * 売上区分(店舗間移動)
	 */
	public static final String GOODS_SALES_KBN_MOVE_BEAUTY = "7";

	/*----------------------------------------------*/
	/* 表示区分
	/*----------------------------------------------*/
	/**
	 * 表示
	 */
	public static final String DSP_KBN_ON = "1";

	/**
	 * 非表示
	 */
	public static final String DSP_KBN_OFF = "2";

/*----------------------------------------------*/
/* 売上集計バッチ制御							*/
/*----------------------------------------------*/
	/**
	 * 処理ステータス（未処理）
	 */
	public static final String SALES_DAILY_SUMMARY_PROC_STAT_UNPROCESSED = "0";
	/**
	 * 処理ステータス（処理済）
	 */
	public static final String SALES_DAILY_SUMMARY_PROC_STAT_PROCESSED = "1";
	/**
	 * 処理ステータス（処理エラー）
	 */
	public static final String SALES_DAILY_SUMMARY_PROC_STAT_ERROR = "2";
	/**
	 * 処理ステータス（処理中）
	 */
	public static final String SALES_DAILY_SUMMARY_PROC_STAT_PROCESSING = "3";

	/**
	 * 月別 処理ステータス（未処理）
	 */
	public static final String SALES_MONTHLY_SUMMARY_PROC_STAT_UNPROCESSED = "0";
	/**
	 * 月別 処理ステータス（処理済）
	 */
	public static final String SALES_MONTHLY_SUMMARY_PROC_STAT_PROCESSED = "1";
	/**
	 * 月別 処理ステータス（処理エラー）
	 */
	public static final String SALES_MONTHLY_SUMMARY_PROC_STAT_ERROR = "2";
	/**
	 * 月別 処理ステータス（処理中）
	 */
	public static final String SALES_MONTHLY_SUMMARY_PROC_STAT_PROCESSING = "3";
	/*----------------------------------------------*/
	/* チケット有効期限・枚数						*/
	/*----------------------------------------------*/
	/**
	 * 汎用マスタ
	 * 汎用コード
	 * チケット有効期限
	 */
	public static final String HCD_TICKETS_LIMIT_MONTH = "0000000123";

	/**
	 * 汎用マスタ
	 * 汎用コード
	 * チケット残枚数
	 */
	public static final String HCD_TICKETS_REMNANT_COUNT = "0000000124";

/*----------------------------------------------*/
/* 販売済チケットインポート						*/
/*----------------------------------------------*/

	/**
	 * 販売済コースチケットインポート項目
	 */
	public static final String HCD_SALES_COURSE_TICKETS_COLUMN = "0000000125";

	/**
	 * 販売済チャージチケットインポート項目
	 */
	public static final String HCD_SALES_CHARGE_TICKETS_COLUMN = "0000000126";

	/**
	 * 販売済コースチケット管理フォルダ名
	 */
	public static final String SALES_COURSE_TICKETS_KANRI_FOLDER_NAME = "sales_course_tickets_kanri";
	/**
	 * 販売済チャージチケット管理フォルダ名
	 */
	public static final String SALES_CHARGE_TICKETS_KANRI_FOLDER_NAME = "sales_charge_tickets_kanri";

	/**
	 * 販売済みコースチケットデータインポートファイル一時格納フォルダ名
	 */
	public static final String IMPORT_SALES_COURSE_TICKETS_DATA_TEMP_FOLDER_NAME = "salesCourseTicketsTemp";

	/**
	 * 販売済みチャージチケットデータインポートファイル一時格納フォルダ名
	 */
	public static final String IMPORT_SALES_CHARGE_TICKETS_DATA_TEMP_FOLDER_NAME = "salesChargeTicketsTemp";

/*----------------------------------------------*/
/* sqliteファイル作成						*/
/*----------------------------------------------*/
	/**
	 * SQLiteテンポラリディレクトリ
	 * POS端末のインストール、DB障害発生時にsqliteファイルが作られる
	 */
	public static final String SQLITE_TEMP_DIRECTORY = "sqlite_temp";

/*----------------------------------------------*/
/* 初期データ作成バッチ制御						*/
/*----------------------------------------------*/

	/**
	 * SQLiteファイル格納ディレクトリ
	 */
	public static final String SQLITE_DIRECTORY = "android_tablet";

	/**
	 * SQLiteファイル格納ディレクトリ
	 */
	public static final String SQLITE_SUB_DIRECTORY = "application_update";

	/**
	 * APK
	 */
	public static final String TABLET_APK_FILE = "pkkarte-release.apk";

	/**
	 * SQLiteディレクトリ
	 */
	public static final String PUT_SQLITE_DIRECTORY = "sqlite";

	/**
	 * タブレットディレクトリ
	 */
	public static final String PUT_TABLET_DIRECTORY = "tablet";

	/**
	 * 顧客SQLite
	 */
	public static final String CUSTOMER_SQLITE = "kokyaku.sqlite";
	/**
	 * 売上SQLite
	 */
	public static final String SALES_SQLITE = "sales.sqlite";
	/**
	 * 予約SQLite
	 */
	public static final String RESERVATION_SQLITE = "reservation.sqlite";
	/**
	 * マスタSQLite
	 */
	public static final String MASTER_SQLITE = "master.sqlite";
	/**
	 * その他SQLite
	 */
	public static final String OTHERS_SQLITE = "others.sqlite";
	/**
	 * 会員向け予約受付完了通知メール 件名
	 */
	public static final String HMML01003_KAIIN_MAIL_SUBJECT = "hmmk01003.kaiin.mail.subject";
	/**
	 * 会員向け予約受付完了通知メール 本文
	 */
	public static final String HMMK01003_KAIIN_MAIL_BODY = "hmmk01003.kaiin.mail.body";
	/**
	 * 会員向け予約受付完了通知メール 本文(備考有)
	 */
	public static final String HMMK01018_KAIIN_MAIL_BODY_OMG = "hmmk01018.kaiin.mail.body.omg";
	/**
	 * 会員向け予約件名完了通知メール 件名
	 */
	public static final String HMML01003_KAIIN_MAIL_SUBJECT_DELETE = "hmmk01003.kaiin.mail.subject.delete";
	/**
	 * 会員向け予約削除完了通知メール 本文
	 */
	public static final String HMMK01003_KAIIN_MAIL_BODY_DELETE = "hmmk01003.kaiin.mail.body.delete";
	/**
	 * 店舗向け予約受付完了通知メール 件名
	 */
	public static final String HMML01003_TENPO_MAIL_SUBJECT = "hmmk01003.tenpo.mail.subject";
	/**
	 * 店舗向け予約受付完了通知メール 本文
	 */
	public static final String HMMK01003_TENPO_MAIL_BODY = "hmmk01003.tenpo.mail.body";
	/**
	 * 店舗向け予約受付完了通知メール 本文(備考有)
	 */
	public static final String HMMK01018_TENPO_MAIL_BODY_OMG = "hmmk01018.tenpo.mail.body.omg";
	/**
	 * 店舗向け予約受付完了通知メール 送信者名
	 */
	public static final String HMMK01003_TENPO_MAIL_FROM_NAME = "hmmk01003.tenpo.mail.from.name";
	/**
	 * 店舗向け予約削除完了通知メール 件名
	 */
	public static final String HMML01003_TENPO_MAIL_SUBJECT_DELETE = "hmmk01003.tenpo.mail.subject.delete";
	/**
	 * 店舗向け予約削除完了通知メール 本文
	 */
	public static final String HMMK01003_TENPO_MAIL_BODY_DELETE = "hmmk01003.tenpo.mail.body.delete";
	/**
	 * 店舗向け予約削除完了通知メール 送信者名
	 */
	public static final String HMMK01003_TENPO_MAIL_FROM_NAME_DELETE = "hmmk01003.tenpo.mail.from.name.delete";
	/**
	 * 予約受付完了通知メール 送信アドレス
	 */
	public static final String HMMK01003_MAIL_FROM_ADDRESS = "hmmk01003.mail.from.address";
	/**
	 * 会員向け予約受付完了通知メール 件名
	 */
	public static final String HMML01003_MAIL_SUBJECT = "hmml01003.mail.subject";
	/**
	 * 会員向け予約受付完了通知メール 本文
	 */
	public static final String HMML01003_MAIL_BODY = "hmml01003.mail.body";
	/**
	 * 会員向け予約受付完了通知メール(備考有) 本文
	 */
	public static final String HMML01003_MAIL_BODY_OMG = "hmml01003.mail.body.omg";
	/**
	 * 会員向け予約受付完了通知メール 送信アドレス
	 */
	public static final String HMML01003_MAIL_FROM_ADDRESS = "hmml01003.mail.from.address";
	/**
	 * 店舗向け予約受付完了通知メール 件名
	 */
	public static final String HMML01003_MAIL_TENPO_SUBJECT = "hmml01003.mail.tenpo.subject";
	/**
	 * 店舗向け予約受付完了通知メール 本文
	 */
	public static final String HMML01003_MAIL_TENPO_BODY = "hmml01003.mail.tenpo.body";
	/**
	 * 店舗向け予約受付完了通知メール 本文(備考有)
	 */
	public static final String HMML01003_MAIL_TENPO_BODY_OMG = "hmml01003.mail.tenpo.body.omg";
	/**
	 * 店舗向け予約受付完了通知メール 送信アドレス
	 */
	public static final String HMML01003_MAIL_TENPO_FROM_ADDRESS = "hmml01003.mail.tenpo.from.address";
	/**
	 * 店舗向け予約受付完了通知メール 送信者名
	 */
	public static final String HMML01003_MAIL_TENPO_FROM_NAME = "hmml01003.mail.tenpo.from.name";
	/**
	 * 会員向け予約削除完了通知メール 件名
	 */
	public static final String HMML00501_MAIL_SUBJECT = "hmml00501.mail.subject";
	/**
	 * 会員向け予約削除完了通知メール 本文
	 */
	public static final String HMML00501_MAIL_BODY = "hmml00501.mail.body";
	/**
	 * 会員向け予約受付完了通知メール 送信アドレス
	 */
	public static final String HMML00501_MAIL_FROM_ADDRESS = "hmml00501.mail.from.address";
	/**
	 * 店舗向け予約受付完了通知メール 件名
	 */
	public static final String HMML00501_MAIL_TENPO_SUBJECT = "hmml00501.mail.tenpo.subject";
	/**
	 * 店舗向け予約受付完了通知メール 本文
	 */
	public static final String HMML00501_MAIL_TENPO_BODY = "hmml00501.mail.tenpo.body";
	/**
	 * 店舗向け予約受付完了通知メール 送信アドレス
	 */
	public static final String HMML00501_MAIL_TENPO_FROM_ADDRESS = "hmml00501.mail.tenpo.from.address";
	/**
	 * 店舗向け予約受付完了通知メール 送信者名
	 */
	public static final String HMML00501_MAIL_TENPO_FROM_NAME = "hmml00501.mail.tenpo.from.name";

	public static final String UNDECIDED_NAME = "未定";
	public static final String NONE_STAFF_NAME = "指名なし";	// 担当スタッフ選択 希望なし

/*----------------------------------------------*/
/* 売上管理カスタマイズ							*/
/*----------------------------------------------*/
	/**
	 * 日報（日別帳票）のデフォルト選択日本日カスタマイズ
	 */
	public static final String HMMA021_CUSTOMIZE_DEFAULT_TODAY = "hmma021.customize.default.today";
	/**
	 * モック様用帳票カスタマイズ
	 */
	public static final String HMMA021_CUSTOMIZE_MOCK = "hmma021.customize.mock";
	/**
	 * ヒエイ様専用帳票出力機能
	 */
	public static final String HMMA021_CUSTOMIZE_HIEI = "hmma021.customize.hiei";
	/**
	 * シザーズ様専用帳票出力機能
	 */
	public static final String HMMA021_CUSTOMIZE_SCISSORS = "hmma021.customize.scissors";
	/**
	 * 技術（チケット抜き）帳票出力機能
	 */
	public static final String HMMA021_CUSTOMIZE_DSP_GIJUTSU_TICEKTNUKI = "hmma021.customize.gijutsu.tiketnuki";
	/**
	 * チケット利用帳票出力機能
	 */
	public static final String HMMA021_CUSTOMIZE_DSP_TICKET_USED = "hmma021.customize.ticket.used";
	/**
	 * イマジン様専用帳票出力機能
	 */
	public static final String HMMA021_CUSTOMIZE_IMAGINE = "hmma021.customize.imagine";
	/**
	 * ビューティーサポート様専用帳票出力機能
	 */
	public static final String HMMA021_CUSTOMIZE_BEAUTYSUPPORT = "hmma021.customize.BeautySupport";
	/**
	 * ソニア様専用帳票出力機能
	 */
	public static final String HMMA021_CUSTOMIZE_SONIA = "hmma021.customize.sonia";
	/**
	 * MUSE様専用帳票出力機能
	 */
	public static final String HMMA021_CUSTOMIZE_MUSE = "hmma021.customize.muse";
	/**
	 * MUSE様専用帳票出力機能(スタッフ別売上集計CSVの出力対象月：YYYYMM)
	 */
	public static final String HMMA021_CUSTOMIZE_MUSE_TARGET_MONTH = "hmma021.customize.muse.target.month";
	/**
	 * 会員ランク機能
	 */
	public static final String CUSTOMIZE_MEMBER_RANK = "customize.member.rank";

	/**
	 * 担当月報 再来店率データ非表示（非表示:on、表示:on以外）
	 */
	public static final String HMMA021_RESTART_RATE_DISABLE = "hmma021.restartRate.disable";

	/**
	 * 営業日報/月報 税率別売上表示開始時間
	 */
	public static final String HMMA021_TAX_CHANGE_DATE = "hmma021.tax.change.date";

	/**
	 * [RINX] 顧客の参照範囲を店舗グループに限定
	 */
	public static final String LIMITED_DISPLAY_KOKYAKU1 = "limited.display.kokyaku1";
	/**
	 * スプレッド様専用帳票出力機能
	 */
	public static final String HMMA021_CUSTOMIZE_SPREAD = "hmma021.customize.spread";

	/**
	 * 請求統計集計機能
	 */
	public static final String HMMA021_SEIKYU_TOUKEI = "hmma021.seikyu.toukei";

	/**
	 * 請求統計集計機能 - 店舗ID連携用
	 * "HMMA021_SEIKYU_TOUKEI_SHOPID" + "." + "officeCd"
	 */
	public static final String HMMA021_SEIKYU_TOUKEI_SHOPID = "hmma021.seikyu.toukei.shopid";

	/**
	 * 請求統計集計機能 - API連携キー
	 */
	public static final String SEIKYU_TOUKEI_RECEIPT_API_KEY = "AjsWuAKR-fm202109";

	/**
	 * 請求統計集計機能
	 */
	public static final String SEIKYU_TOUKEI_RECEIPT_API_URL = "seikyu.toukei.receipt.api.url";

	/**
	 *  M&メディカルリハ様用帳票カスタマイズ - 純売上表
	 */
	public static final String HMMA021_CUSTOMIZE_NET_SALES = "hmma021.customize.net.sales";

/*----------------------------------------------*/
/* 売掛管理機能									*/
/*----------------------------------------------*/
	/**
	 * 売掛入金種別（送金）
	 */
	public static final String HCD_DEPOSIT_KIND_REMITTANCE = "1";
	/**
	 * 売掛入金種別（振込）
	 */
	public static final String HCD_DEPOSIT_KIND_TRANSFER = "2";
	/**
	 * 売掛入金種別（振替）
	 */
	public static final String HCD_DEPOSIT_KIND_CHANGE = "3";

/*----------------------------------------------*/
/* 予約Tel表示区分								*/
/*----------------------------------------------*/
	/**
	 * -
	 */
	public static final String RESERVE_TEL_DISP_KBN = "reserve_tel_disp_kbn";
	/**
	 * Tel
	 */
	public static final String RESERVE_TEL_DISP_KBN_TEL = "0";
	/**
	 * -
	 */
	public static final String RESERVE_TEL_DISP_KBN_NG = "1";

	/**
	 * X
	 */
	public static final String RESERVE_TEL_DISP_KBN_NO= "2";
/*----------------------------------------------*/
/* Beauty診断									*/
/*----------------------------------------------*/
	/**
	 * Beauty診断タイトル（表示しない:0）
	 */
	public static final String BEAUTY_TITLE_USEKBN_00 = "0";
	/**
	 * Beauty診断タイトル（表示する:1）
	 */
	public static final String BEAUTY_TITLE_USEKBN_01 = "1";

	/**
	 * Beauty診断項目（表示しない:0）
	 */
	public static final String BEAUTY_DETAILS_USEKBN_00 = "0";
	/**
	 * Beauty診断項目（表示する:1）
	 */
	public static final String BEAUTY_DETAILS_USEKBN_01 = "1";

	/**
	 * Beauty診断回答区分（単一回答:0）
	 */
	public static final String BEAUTY_DETAILS_TITLEKBN_SINGLE = "0";
	/**
	 * Beauty診断回答区分（複数回答:1）
	 */
	public static final String BEAUTY_DETAILS_TITLEKBN_MULTIPLE = "1";
	/**
	 * Beauty診断回答区分（自由回答:2）
	 */
	public static final String BEAUTY_DETAILS_TITLEKBN_FREE = "2";

/*----------------------------------------------*/
/* 電子カルテ									*/
/*----------------------------------------------*/
	/**
	 * カルテ種別：未設定
	 */
	public static final int KARTE_TYPE_NONE = 0;
	/**
	 * カルテ種別：理容室／美容室
	 */
	public static final int KARTE_TYPE_SALON = 1;
	/**
	 * カルテ種別：エステ
	 */
	public static final int KARTE_TYPE_ESTE = 2;
	/**
	 * カルテ種別：整体／整骨
	 */
	public static final int KARTE_TYPE_REZEPT = 3;
	/**
	 * カルテ種別：リラクゼーション
	 */
	public static final int KARTE_TYPE_RELAX = 4;
	/**
	 * カルテ種別：ネイル
	 */
	public static final int KARTE_TYPE_NAIL = 5;
	/**
	 * カルテ種別：脱毛
	 */
	public static final int KARTE_TYPE_DATSUMOU = 6;
	/**
	 * カルテ種別：オザキクリニック
	 */
	public static final int KARTE_TYPE_OZAKI_CLINIC = 100;
	/**
	 * カルテ種別：スプレッド
	 */
	public static final int KARTE_TYPE_SPRED = 101;
	/**
	 * カルテ画像の番号：1
	 */
	public static final int KARTE_1 = 1;
	/**
	 * カルテ画像の番号：2
	 */
	public static final int KARTE_2 = 2;
	/**
	 * カルテ画像の番号：3
	 */
	public static final int KARTE_3 = 3;
	/**
	 * カルテ画像の番号：4
	 */
	public static final int KARTE_4 = 4;

	/**
	 * パラメータ オザキクリニックの画像
	 *  on:デフォルト画像設定の業種に表示される on以外:デフォルト画像設定の業種に表示されない
	 */
	public static final String PARAM_KARTE_OZAKICLINIC_IMAGE= "karte.ozakiclinic.image";

	/**
	 * パラメータ スプレッドの画像
	 *  on:デフォルト画像設定の業種に表示される on以外:デフォルト画像設定の業種に表示されない
	 */
	public static final String PARAM_KARTE_SPRED_IMAGE= "karte.spred.image";

	/**
	 * パラメータ 電子カルテ保存時（サーバ保存）に画像をバックアップする。
	 *  on:有効 on以外:無効
	 */
	public static final String PARAM_HMMS08200_KARTE_IMAGE_BACKUP = "hmms08200.karte.image.backup";

	/**
	 * 画像一覧カスタマイズ(有効:on、無効:on以外)
	 */
	public static final String PARAM_KARTE_CUSTOMIZE_IMEGELIST = "karte.customize.imegelist";

/*----------------------------------------------*/
/* 契約書										*/
/*----------------------------------------------*/
	/**
	 * ファイル名：概要書PDF
	 */
	public static final String OUTLINE_PDF_FILE_NAME = "outline.pdf";
	/**
	 * ファイル名：約款PDF
	 */
	public static final String CLAUSE_PDF_FILE_NAME = "clause.pdf";

/*----------------------------------------------*/
/* レセコン連携用								*/
/*----------------------------------------------*/

	/**
	 * 保険区分(汎用マスタ)
	 */
	public static final String HCD_INSURANCE_KBN = "0000000129";

	/**
	 * 保険区分－通常保険
	 */
	public static final String INSURANCE_KBN_NORMAL = "1";

	/**
	 * 保険区分－自賠責
	 */
	public static final String INSURANCE_KBN_CALI = "2";

	/**
	 * 保険区分－労災
	 */
	public static final String INSURANCE_KBN_WC = "3";

	/**
	 * 保険区分－通常保険(鍼灸)
	 */
	public static final String INSURANCE_KBN_NORMAL_FOR_ACU = "4";

	/**
	 * 保険区分－自賠責(鍼灸)
	 */
	public static final String INSURANCE_KBN_CALI_FOR_ACU = "5";

	/**
	 * 保険区分－労災(鍼灸)
	 */
	public static final String INSURANCE_KBN_WC_FOR_ACU = "6";

	/**
	 * レセコン連携モード(パラメータマスタ（会社単位）キー)
	 */
	public static final String HMMA_REZEPT_LINK_MODE = "hmma.rezept.link.mode";

	/**
	 * レセコン連携URLルート(パラメータマスタ（会社単位）キー)
	 */
	public static final String HMMA_REZEPT_LINK_URL_ROOT = "hmma.rezept.link.url.root";

	/**
	 * レセコン連携新規患者入力URL(パラメータマスタ（会社単位）キー)
	 */
	public static final String HMMA_REZEPT_LINK_ADDNEW_URL = "hmma.rezept.link.addnew.url";

	/**
	 * レセコン連携来院入力URL(パラメータマスタ（会社単位）キー)
	 */
	public static final String HMMA_REZEPT_LINK_ECALLOGIN_URL = "hmma.rezept.link.ecallogin.url";

	/**
	 * レセコン連携支払額取得URL(パラメータマスタ（会社単位）キー)
	 */
	public static final String HMMA_REZEPT_LINK_CASHRECEIPT_URL = "hmma.rezept.link.cashreceipt.url";

	/**
	 * レセコン連携患者ID存在チェックURL(パラメータマスタ（会社単位）キー)
	 */
	public static final String HMMA_REZEPT_LINK_ECALIDCHECK_URL = "hmma.rezept.link.ecalidcheck.url";

	/**
	 * レセコン連携公開会員番号更新URL(パラメータマスタ（会社単位）キー)
	 */
	public static final String HMMA_REZEPT_LINK_KAIINNOSETTER_URL = "hmma.rezept.link.kaiinnosetter.url";

	/**
	 * レセコン連携用ユーザ名(パラメータマスタ（会社単位）キー)
	 */
	public static final String HMMA_REZEPT_LINK_USER_NAME = "hmma.rezept.link.user.name";

	/**
	 * レセコン連携用パスワード(パラメータマスタ（会社単位）キー)
	 */
	public static final String HMMA_REZEPT_LINK_USER_PASS = "hmma.rezept.link.user.pass";

	/**
	 * レセコン連携の予約登録時に保険区分のアラートを表示するか否か(パラメータマスタ（会社単位）キー)
	 */
	public static final String HMMA_REZEPT_LINK_ALERT = "hmma.rezept.link.alert";

	/**
	 * 保険診療外商品
	 */
	public static final String INSURANCE_PRACTICE_OUTSIDE = "0";
	/**
	 * 保険診療商品
	 */
	public static final String HEALTH_INSURANCE_TREATMENT = "1";

/*----------------------------------------------*/
/* 柔整版カスタマイズ							*/
/*----------------------------------------------*/
	/**
	 * 業種コード(43：柔整復師・鍼灸院)
	 */
	public static final String GYOUSYU_CD_JYUSEI = "43";

	/**
	 * レシート印字内容区分－総額表示のみ(デフォルト)
	 */
	public static final String RECEIPT_DETAIL_KBN_DEFAULT = "0";
	/**
	 * レシート印字内容区分－総額表示＋来店月日
	 */
	public static final String RECEIPT_DETAIL_KBN_ADD_VISIT_DAY = "1";
	/**
	 * レシート印字内容区分－総額表示＋来店月日・保険診療金額
	 */
	public static final String RECEIPT_DETAIL_KBN_ADD_VISIT_DAY_AND_MONEY = "2";

	/**
	 * 集計グループ－詳細区分－診療詳細
	 */
	public static final String SUMMARY_GROUP_DETAIL_KBN_MEDICAL_DETAILS = "1";
	/**
	 * 集計グループ－詳細区分－商品グループ
	 */
	public static final String SUMMARY_GROUP_DETAIL_KBN_GOODS_GROUP = "2";

/*----------------------------------------------*/
/*  売上集計バッチ								*/
/*----------------------------------------------*/
	/**
	 * 1回の最大処理件数
	 */
	public static final String HMMA02102STASK_LMIT = "hmma02102stask.limit";


/*----------------------------------------------*/
/*  問診票エクスポートタスクバッチ				*/
/*----------------------------------------------*/
	/**
	 * 1回の最大処理件数
	 */
	public static final String HMMA017E3DTASK_LMIT = "Hmma017E3DTask.limit";

/*----------------------------------------------*/
/*  Beauty診断エクスポートタスクバッチ			*/
/*----------------------------------------------*/
	/**
	 * 1回の最大処理件数
	 */
	public static final String HMMA017E4DTASK_LMIT = "Hmma017E4DTask.limit";

/*----------------------------------------------*/
/*  店舗売上来店総括表CSV項目タイトル           */
/*----------------------------------------------*/

	public static final String CSV_CELL_TITLE_TENPO_GROUP_NAME = "院名";
	public static final String CSV_CELL_TITLE_ROW_TITLE = "比較月";
	public static final String CSV_CELL_TITLE_SALES_TARGET = "売上目標";
	public static final String CSV_CELL_TITLE_PROMPT_SALES_REPORT = "売上速報";
	public static final String CSV_CELL_TITLE_SALES_TARGET_DIFF = "目標差異";
	public static final String CSV_CELL_TITLE_TARGET_GROWTH_RATE = "目標達成率";
	public static final String CSV_CELL_TITLE_EXPECTED_LANDING = "月末着地予測";
	//public static final String CSV_CELL_TITLE_WORK_TIME = "総労働時間数";
	//public static final String CSV_CELL_TITLE_MAN_TIME = "人時";
	public static final String CSV_CELL_TITLE_SALES_PROCEEDS_TODAY = "当日窓口金額";
	public static final String CSV_CELL_TITLE_CUMULATIVE_SALES_PROCEEDS = "累計窓口金額";
	public static final String CSV_CELL_TITLE_AVERAGE_SALES_PROCEEDS = "窓口金額平均";
	public static final String CSV_CELL_TITLE_VISITORS_COUNT_TODAY = "当日総来院数";
	public static final String CSV_CELL_TITLE_CUMULATIVE_VISITORS_COUNT = "累計総来院数";
	public static final String CSV_CELL_TITLE_AVERAGE_VISITORS_COUNT = "総来院数平均";
	public static final String CSV_CELL_TITLE_SHINKAN_COUNT_TODAY = "当日新患数";
	public static final String CSV_CELL_TITLE_CUMULATIVE_SHINKAN_COUNT = "累計新患数";
	public static final String CSV_CELL_TITLE_AVERAGE_SHINKAN_COUNT = "新患数平均";
	public static final String CSV_CELL_TITLE_SAISHIN_COUNT_TODAY = "当日再診数";
	public static final String CSV_CELL_TITLE_CUMULATIVE_SAISHIN_COUNT = "累計再診数";
	public static final String CSV_CELL_TITLE_AVERAGE_SAISHIN_COUNT = "再診数平均";
	public static final String CSV_CELL_TITLE_SAIRAI_COUNT_TODAY = "当日再来数";
	public static final String CSV_CELL_TITLE_CUMULATIVE_SAIRAI_COUNT = "累計再来数";
	public static final String CSV_CELL_TITLE_AVERAGE_SAIRAI_COUNT = "再来数平均";
	public static final String CSV_CELL_TITLE_SHINKYU_COUNT_TODAY = "当日鍼灸保険数";
	public static final String CSV_CELL_TITLE_CUMULATIVE_SHINKYU_COUNT = "累計鍼灸保険数";
	public static final String CSV_CELL_TITLE_AVERAGE_SHINKYU_COUNT = "鍼灸保険数平均";
	public static final String CSV_CELL_TITLE_FIRST_RECURRING_RATE = "お試し新患戻り率";
	public static final String CSV_CELL_TITLE_SECOND_RECURRING_RATE = "新患２回目戻り率";
	public static final String CSV_CELL_TITLE_FIFTH_RECURRING_RATE = "新患５回目戻り率";
	public static final String CSV_CELL_TITLE_FREE_PASS_COUNT = "フリーパス購入本数";
	public static final String CSV_CELL_TITLE_AVERAGE_VISIT_COUNT = "月中来院数";
	public static final String CSV_CELL_TITLE_TRAFFIC_PATIENT_COUNT = "交通事故患者様数";
	public static final String CSV_CELL_TITLE_AVERAGE_TRAFFIC_PATIENT_VISIT_COUNT = "交通事故月中来院数";

/*----------------------------------------------*/
/*  店舗来店集計表CSV項目タイトル           */
/*----------------------------------------------*/
	public static final String CSV_CELL_TITLE_RANKINGNO = "順位";
	public static final String CSV_CELL_TITLE_TH_TENPO_GROUP_NAME = "店舗名";
	public static final String CSV_CELL_TITLE_JUSEI_SINKAN_KYAKUSU = "柔整保険(新患)";
	public static final String CSV_CELL_TITLE_JUSEI_SAISIN_KYAKUSU = "柔整保険(再診)";
	public static final String CSV_CELL_TITLE_JUSEI_SAIRAI_KYAKUSU = "柔整保険(再来)";
	public static final String CSV_CELL_TITLE_JUSEI_GOUKEI_KYAKUSU = "柔整保険(合計)";
	public static final String CSV_CELL_TITLE_JUSEI_KYAKUSU = "柔整保険";
	public static final String CSV_CELL_TITLE_SINKYU_INNAI_SINKAN_KYAKUSU = "鍼灸院内(新患)";
	public static final String CSV_CELL_TITLE_SINKYU_INNAI_SAISIN_KYAKUSU = "鍼灸院内(再診)";
	public static final String CSV_CELL_TITLE_SINKYU_INNAI_SAIRAI_KYAKUSU = "鍼灸院内(再来)";
	public static final String CSV_CELL_TITLE_SINKYU_INNAI_GOUKEI_KYAKUSU = "鍼灸院内(合計)";
	public static final String CSV_CELL_TITLE_SINKYU_INNAI_KYAKUSU = "鍼灸院内";
	public static final String CSV_CELL_TITLE_SINKYU_HOUMON_SINKAN_KYAKUSU = "鍼灸訪問(新患)";
	public static final String CSV_CELL_TITLE_SINKYU_HOUMON_SAISIN_KYAKUSU = "鍼灸訪問(再診)";
	public static final String CSV_CELL_TITLE_SINKYU_HOUMON_SAIRAI_KYAKUSU = "鍼灸訪問(再来)";
	public static final String CSV_CELL_TITLE_SINKYU_HOUMON_GOUKEI_KYAKUSU = "鍼灸訪問(合計)";
	public static final String CSV_CELL_TITLE_SINKYU_HOUMON_KYAKUSU = "鍼灸訪問";
	public static final String CSV_CELL_TITLE_JIKO_SINKAN_KYAKUSU = "交通事故(新患)";
	public static final String CSV_CELL_TITLE_JIKO_SAISIN_KYAKUSU = "交通事故(再診)";
	public static final String CSV_CELL_TITLE_JIKO_SAIRAI_KYAKUSU = "交通事故(再来)";
	public static final String CSV_CELL_TITLE_JIKO_CHUUSI_KYAKUSU = "交通事故(中止)";
	public static final String CSV_CELL_TITLE_JIKO_GOUKEI_KYAKUSU = "交通事故(合計)";
	public static final String CSV_CELL_TITLE_JIKO_KYAKUSU = "交通事故";
	public static final String CSV_CELL_TITLE_TH_HEAD_COUNT = "総来店数";

/*----------------------------------------------*/
/*  店舗売上推計表CSV項目タイトル           */
/*----------------------------------------------*/
	public static final String CSV_21H1_CELL_TITLE_RANKINGNO = "順位";
	public static final String CSV_21H1_CELL_TITLE_TH_TENPO_GROUP_NAME = "院名";
	public static final String CSV_21H1_CELL_TITLE_OPERATING_DAYS = "営業日数";
	public static final String CSV_21H1_CELL_TITLE_CUMULATIVE_SALES_PROCEEDS = "累計窓口金額";
	public static final String CSV_21H1_CELL_TITLE_AVERAGE_SALES_PROCEEDS = "窓口金額平均";
	public static final String CSV_21H1_CELL_TITLE_TH_SUIKEI_TOTAL = "仮売上合計";
	public static final String CSV_21H1_CELL_TITLE_TH_HEAD_COUNT = "来院数";
	public static final String CSV_21H1_CELL_TITLE_TH_SUIKEI_TANKA = "仮売上客単価";
	public static final String CSV_21H1_CELL_TITLE_TH_HEAD_COUNT_AVE = "来院数Av";

/*----------------------------------------------*/
/* 個別カスタマイズ								*/
/*----------------------------------------------*/

	/**
	 * イーサロン向けカスタマイズ用
	 */
	public static final String POS_CUSTOMIZE_ESALON = "pos.customize.esalon";

	/**
	 * CMC向けカスタマイズ用
	 */
	public static final String CUSTOMIZE_CMC = "customize.cmc";

	/**
	 * RAJA向けカスタマイズ用
	 */
	public static final String CUSTOMIZE_RAJA = "customize.raja";

	/**
	 * 予約変更履歴カスタマイズ用
	 */
	public static final String CUSTOMIZE_RESERVATION_CHANGE_LOG = "reservation.change.log";

	/** # 2825 ryu_noguchi add start	 */
	/**
	 * 予約変更メール送信用
	 */
	public static final String RESERVATION_CHANGE_LOG_SEND_MAIL = "reservation.change.log.send_mail";
	/** # 2825 ryu_noguchi add end		 */

	/**
	 * 予約変更履歴カスタマイズ用
	 * 追加の宛先 メールアドレス
	 */
	public static final String RESERVATION_CHANGE_LOG_SEND_MAIL_ADDRESS_ADD = "reservation.change.log.send_mail_address.add";

	/**
	 * リンクスカスタマイズ用会社コード
	 */
	public static final String COMPANY_CODE_RINX = "company_cd.rinx";

	/**
	 * 来店動機ボタン表示（on:表示、on以外:非表示）
	 */
	public static final String POS_RAITEN_DOKI_VISIBLE = "pos.raiten.doki.visible";

	/**
	 * FiNCFit向けカスタマイズ用
	 */
	public static final String CUSTOMIZE_FINCFIT = "customize.fincfit";

	/**
	 * カスタマイズ 売上レポートメール設定
	 */
	public static final String HMMA_CUSTOMIZE_SALESMAIL = "hmma09012.customize.salesmail";

	/**
	 * 丸め残業設定
	 */
	public static final String HMMA_CUSTOMIZE_OVERTIME = "hmma06003.customize.overtime";

	/**
	 * 入出庫管理 設定
	 */
	public static final String HMMA_CUSTOMIZE_GOODS_IN_OUT_HISTORY = "hmma0244A.customize.goodsinouthistory";

	/**
	 * 担当者自動振分設定
	 */
	public static final String HMMA090_AUTO_STAFF_ASSIGN_SETTING = "hmma090.auto.staff.assign.setting";

	/**
	 * 特定顧客専用ホットペッパービューティーメール予約取り込みバッチ
	 */
	public static final String HMMK01014_PRIVATE_MAILIMPORTER = "hmmk01014.customize.private_mailimporter";

	/**
	 * 特定顧客専用ホットペッパービューティーメール予約取り込みバッチ 二重起動制御ファイルパス値 キー名
	 */
	public static final String  HTBMAIL_OPERATION_WBOOTFILE10018 = "htbmail.operation.wbootfile10018.path";

	/**
	 * LiveMembersアプリ 電話問い合わせ誘導表示抑止
	 */
	public static final String HMML_CUSTOMIZE_SUPPRESS_ASK_BY_TEL = "hmml.customize.suppress.ask.by.tel";

	/**
	 * 葉山一色様カスタマイズ
	 */
	public static final String CUSTOMIZE_HAYAMAISSIK = "customize.hayamaissiki";

	/**
	 * スプレッド様カスタマイズ セルフ属性登録時の会員番号自動採番
	 */
	public static final String HMML01109_AUTO_PUBLIC_KAIINNO = "hmml01109.auto.public.kaiinno";

	/**
	 * スプレッド様カスタマイズ 在庫管理商品一覧 ページ番号保持
	 */
	public static final String SPREAD_USER_DISP_ORDER = "spread.user.disp.order";

	/**
	 * スプレッド様カスタマイズ 在庫管理商品一覧 ページ番号保持
	 */
	public static final String HMMA02440_KEEP_PAGE_NUM = "hmma02440.keep.page.num";

	/**
	 * 商品管理(hmma024)注文リスト保存カスタマイズパラメータ
	 */
	public static final String HMMA024_CUSTOMIZE_ORDER_LIST_SAVE = "hmma024.customize.order_list_save";

	/**
	 * AMサロン様カスタマイズ
	 */
	public static final String CUSTOMIZE_AMSALON = "customize.amsalon";

	/**
	 * ビューティラッシュ様カスタマイズ セルフ属性登録 LMアプリ登録QRコード表示
	 */
	public static final String CUSTOMIZE_LM_APP_REG_QR_DISP = "customize.lm.app.reg.qr.disp";

	/**
	 * ビューティラッシュ様カスタマイズ 予約リマインドメール送信バッチ
	 */
	public static final String HMMK01009_RESERVE_REMIND_MAIL = "hmmk01009.reserve.remind.mail";

	/**
	 * ベンチャーバンク様カスタマイズ 会計詳細CSVエクスポート
	 */
	public static final String CUSTOMIZE_VENTUREBANK_HMMA021C9_CSV = "customize.venturebank.hmma021c9.csv";

	/**
	 * ビューティーラッシュ様カスタマイズ スタッフ休日設定 過去日変更 enable or not modify past work shift
	 */
	public static final String CUSTOMIZE_ENABLE_MODIFY_PAST_WORK_SHIFT = "customize.enable.modify.past.work.shift";

	/**
	 * PC版LiveMembers メニューデフォルトクローズカスタマイズ(有効:on、無効:on以外)
	 */
	public static final String HMML01000_CUSTOMIZE_DEFAULT_MENU_CLOSE = "hmml01000.customize.default_menu_close";

	/**
	 * 新規予約フォーム商店の確認
	 */
	public static final String RESERVEBIKOU_LABEL= "hmml01011.reservBikou.label";

	/**
	 * アプリ版LiveMembers メニューデフォルトクローズカスタマイズ(有効:on、無効:on以外)
	 */
	public static final String HMML03000_CUSTOMIZE_DEFAULT_MENU_CLOSE = "hmml03000.customize.default_menu_close";

	/**
	 * ビューティーラッシュ様カスタマイズ 顧客HPアドレスへのリンクを表示する disp customer's HP link
	 */
	public static final String CUSTOMIZE_DISP_CUSTOMERS_HP_LINK = "customize.disp.customers.hp.link";

	/**
	 * シナジージャパン様カスタマイズ Hmml01106にメッセージ追加 add custom message for SYNERGY-JAPAN
	 */
	public static final String SYNERGYJAPAN_HMML01106_ADDITIONAL_MESSAGE = "synergyjapan_hmml01106_additional_message";

	/**
	 * シナジージャパン様カスタマイズ 会計詳細CSVエクスポート hmma021C9 export csv for SYNERGY-JAPAN
	 */
	public static final String SYNERGYJAPAN_HMMA021C9_CUSTOM_CSV = "synergyjapan_hmma021c9_custom_csv";

	/**
	 * LiveMembers文言変更カスタマイズ 「担当」表記を「店舗」表記へ切替
	 */
	public static final String LM_CUSTOMIZE_SHOP_MESSAGE_CONVERT = "lm.customize.shop.message.convert";

	/**
	 * 月会費機能 表示/非表示
	 */
	public static final String MONTHLY_MEMBERSHIP_FEE_GOODS_DISP = "monthly_membership_fee_goods_disp";

	/**
	 * MリハMリハ予約メモカスタマイズ(有効:on、無効:on以外)
	 * 新規予約時に予約メモの編集を開放し、予約編集画面のレイアウトを変更する。
	 */
	public static final String MRIHA_RSV_MEMO_CUSTOMIZE = "mriha.rsv.memo.customize";

	/**
	 * オリーブスパカスタマイズ
	 */
	public static final String CUSTOMIZE_OLIVESPA = "customize.olivespa";

	/**
	 * オリーブスパの会社コード（アプリからの新規登録に使用）
	 */
	public static final String HMMS08553_OLIVESPA_COMPANYCD = "hmms08553.olivespa.companycd";

	/**
	 * 予約同行者機能及び予約項目機能カスタマイズ
	 */
	public static final String CUSTOMIZE_RESERVATION_ACCOMPANY_INQUIRIES = "customize.reservation.accompany.inquiries";

	/**
	 * Hmma08552Log（LiveMembersオリーブスパ用現在予約可能）のログカスタマイズ
	 */
	public static final String CUSTOMIZE_HMMS08552LOG = "customize.hmms08552log";

/*----------------------------------------------*/
/* 環境変数名									*/
/*----------------------------------------------*/

	/**
	 * WEBアプリケーションルート(https)除外
	 * ※この文字列が含まれているURLはhttpsへリダイレクトしない。
	 */
	public static final String HM_HTTPS_IGNORE = "HM_HTTPS_IGNORE";


/*----------------------------------------------*/
/* Android POS アップデート関連ファイル名		*/
/*----------------------------------------------*/

	/**
	 * バージョン情報テキストファイル名
	 */
	public static final String POS_VERSION_FNAME = "posversion.txt";


/*----------------------------------------------*/
/* 金種区分										*/
/* 金種毎のSQLで取得する値を切替等に使う		*/
/*----------------------------------------------*/
	/**
	 * 金種区分 現金
	 */
	public static final String MONEY_TYPE_KBN_CASH = "1";
	/**
	 * 金種区分 クレジット
	 */
	public static final String MONEY_TYPE_KBN_CREDIT = "2";
	/**
	 * 金種区分 金券
	 */
	public static final String MONEY_TYPE_KBN_TICKET = "3";


/*----------------------------------------------*/
/* カンタン宛名 ユーザ定義用紙 種類区分			*/
/*----------------------------------------------*/
	/**
	 * 種類区分 表
	 */
	public static final String PRINT_USER_TYPE_PUT_TYPE_KBN_OMOTE = "0";
	/**
	 * 種類区分 裏
	 */
	public static final String PRINT_USER_TYPE_PUT_TYPE_KBN_URA = "1";

/*----------------------------------------------*/
/* 会計データ移行 処理区分						*/
/*----------------------------------------------*/
	/**
	 * 会計データ移行 処理区分 未処理
	 */
	public static final String SDM_PROCESS_KBN_UNPROCESSED = "0";
	/**
	 * 会計データ移行 処理区分 処理済
	 */
	public static final String SDM_PROCESS_KBN_PROCESSED = "1";
	/**
	 * 会計データ移行 処理区分 処理エラー
	 */
	public static final String SDM_PROCESS_KBN_ERROR = "2";

/*----------------------------------------------*/
/* 帳票データ源泉モード							*/
/*----------------------------------------------*/
	/**
	 * パラメータKEY：帳票データ源泉モード(delay:集計済みデータから)
	 */
	public static final String C_PARAM_REPORT_DATA_MODE = "hmma.report.data_mode";
	/**
	 * パラメータVALUE：delay:集計済みデータから
	 */
	public static final String C_PARAM_DELAY = "delay";

/*----------------------------------------------*/
/* LM お知らせ							*/
/*----------------------------------------------*/

	/**
	 * カテゴリ未設定のID
	 */
	public static final Integer UNSET_CATEGORY_CD = -1;

	/**
	 * 投稿者未設定のID
	 */
	public static final String UNSET_TOUKOU_USER_ID = "Ffsef99##okdfe%$";

/*----------------------------------------------*/
/* 診療区分										*/
/*----------------------------------------------*/
	/**
	 * 診療区分:自由
	 */
	public static final String MEDICAL_KBN_FREE = "1";
	/**
	 * 診療区分:保険
	 */
	public static final String MEDICAL_KBN_INSURANCE = "2";
	/**
	 * 診療区分:交通事故(自賠責)
	 */
	public static final String MEDICAL_KBN_CALI = "3";
	/**
	 * 診療区分:労災
	 */
	public static final String MEDICAL_KBN_ACCIDENT = "4";

/*----------------------------------------------*/
/* 来店動機の分類									*/
/*----------------------------------------------*/
	/**
	 * 自店舗紹介
	 */
	public static final String DOUKI_JITENPO_SHOUKAI = "1";
	/**
	 * 他店舗紹介
	 */
	public static final String DOUKI_TATENPO_SHOUKAI = "2";

/*----------------------------------------------*/
/* RINXイベントの対象項目							*/
/*----------------------------------------------*/
	/**
	 * 売上
	 */
	public static final String RINX_EVENT_URIAGE = "1";
	/**
	 * アビリティ
	 */
	public static final String RINX_EVENT_ABILITY = "2";
	/**
	 * 新規売上
	 */
	public static final String RINX_EVENT_SHINKI = "3";
	/**
	 * 追加売上
	 */
	public static final String RINX_EVENT_TUIKA = "4";

/*----------------------------------------------*/
/* 売掛会計取消の売掛登録区							*/
/*----------------------------------------------*/
	/**
	 * 売掛登録区分(1:会計)
	 */
	public static final String HP_REGIST_KBN_ACCOUNT = "1";
	/**
	 * 売掛登録区分(2:インポート)
	 */
	public static final String HP_REGIST_KBN_IMPORT = "2";

/*----------------------------------------------*/
/* 出納簿							*/
/*----------------------------------------------*/
	/**
	 * 取引金額区分（1:入金）
	 */
	public static final String AMOUNT_KBN_IN = "1";
	/**
	 * 取引金額区分（2:出金）
	 */
	public static final String AMOUNT_KBN_OUT = "2";
	/**
	 * 仕訳科目(売上)
	 */
	public static final String JOURNAL_TYPE_SALES = "売上";
	/**
	 * 仕訳科目(商品券つり銭)
	 */
	public static final String JOURNAL_TYPE_TICKET_CHANGE = "商品券つり銭";
	/**
	 * 摘要項目(売上)
	 */
	public static final String REMARKS_TYPE_SKILL_SALES = "売上";
	/**
	 * 摘要項目(取消)
	 */
	public static final String REMARKS_TYPE_SKILL_CANCEL = "取消";
	/**
	 * 摘要項目(商品券つり銭)
	 */
	public static final String REMARKS_TYPE_TICKET_CHANGE = "商品券つり銭";
	/**
	 * 備考(自動作成)
	 */
	public static final String NOTE_AUTOMATIC = "auto"; //自動でレコードを作成する際、noteにセットする
	/**
	 * 備考(手動作成)
	 */
	public static final String NOTE_MANUAL = "manual"; //手動でレコードを作成する際、noteにセットする
	/**
	 * 変更可能フラグ(編集可)
	 */
	public static final Boolean EDITABLE_FLAG_ON = true;
	/**
	 * 変更可能フラグ(編集不可)
	 */
	public static final Boolean EDITABLE_FLAG_OFF = false;
	/**
	 * 削除フラグ(削除済)
	 */
	public static final Boolean DELETE_FLAG_ON = true;
	/**
	 * 削除フラグ(未削除)
	 */
	public static final Boolean DELETE_FLAG_OFF = false;

	/*----------------------------------------------*/
	/* クレジットカード決済区分						*/
	/*----------------------------------------------*/
	/**
	 * クレジットーカード決済：使用しない
	 */
	public static final String CARD_SETTLEMENT_KBN_UNUSE = "0";
	/**
	 * クレジットーカード決済：使用する
	 */
	public static final String CARD_SETTLEMENT_KBN_USE = "1";

	/*----------------------------------------------*/
	/* クレジットカードリーダー種類					*/
	/*----------------------------------------------*/
	/**
	 * クレジットカードリーダー種類：なし
	 */
	public static final Integer CREDIT_CARD_READER_TYPE_NONE = 0;

/*----------------------------------------------*/
/* 帳票等の店舗グループ対応パラメータ			*/
/*----------------------------------------------*/
	/**
	 * RF分析 店舗グループ対応（対応:on、非対応:on以外）
	 */
	public static final String PARAM_HMMA025_TENPO_GROUP_SUPPORT = "hmma025.tenpo.group.support";

/*----------------------------------------------*/
/* LiveMembersアプリ							*/
/*----------------------------------------------*/
	/**
	 * LiveMembersアプリ マルチログイン on:マルチログイン対応として動作 on以外:現行仕様で動作
	 *  アプリ側リリースタイミングにあわせるためパラメータで現行仕様と新仕様を切り替えられるようにする。
	 */
	public static final String PARAM_LMAPP_MULTI_LOGIN = "lmapp.multi.login";

	/**
	 * アプリ状態区分 利用中
	 */
	public static final String KOKYAKU_LMAPP_REGISTRATION_USE  = "1";
	/**
	 * アプリ状態区分 制限中
	 */
	public static final String KOKYAKU_LMAPP_REGISTRATION_RESTRICT  = "2";
	/**
	 * アプリ状態区分 要認証
	 */
	public static final String KOKYAKU_LMAPP_REGISTRATION_AUTH  = "3";

	/**
	 * LiveMembersアプリ Apple App Store URL
	 */
	public static final String LMAPP_URL_APPLE_APP_STORE = "https://apps.apple.com/jp/app/id1286973217";
	/**
	 * LiveMembersアプリ Google Play URL
	 */
	public static final String LMAPP_URL_GOOGLE_PLAY = "https://play.google.com/store/apps/details?id=jp.co.groony.livemembers";

	/**
	 * パラメータ LiveMembersアプリ評価メール送信アドレス
	 */
	public static final String HMML03004_MAIL_FROM_ADDRESS  = "hmml03004.mail.from.address";

	/**
	 * パラメータ LiveMembersアプリ評価メール送信者名
	 */
	public static final String HMML03004_MAIL_FROM_NAME  = "hmml03004.mail.from.name";

	/**
	 * パラメータ LiveMembersアプリ評価メール受信アドレス（送信先）
	 */
	public static final String HMML03004_MAIL_TO_ADDRESS  = "hmml03004.mail.to.address";

	/**
	 * パラメータ LiveMembersアプリ評価メール件名
	 */
	public static final String HMML03004_MAIL_SUBJECT  = "hmml03004.mail.subject";

	/**
	 * パラメータ LiveMembersアプリ評価メール本文
	 */
	public static final String HMML03004_MAIL_BODY  = "hmml03004.mail.body";

	/**
	 * オリーブスパアプリユーザID（hmms）
	 */
	public static final String OLIVESPA_APP_USERID = "olivespaAppUser";

	public static final String SORT_CONTRACT_DATE_ASC ="CONTRACT_DATE_ASC";

	public static final String SORT_CONTRACT_DATE_DESC ="CONTRACT_DATE_DESC";

	public static final String GOODS_IN_OUT_OPETEXT = "消費";

	public static final String GOODS_IN_OUT_OPENOTE = "注文";

	public static final String SORT_GOODS_RATE_ASC = "GOODS_RATE_ASC";

	public static final String SORT_GOODS_RATE_DESC = "GOODS_RATE_DESC";

	public static final String SORT_GOODS_PRICE_DESC = "GOODS_PRICE_DESC";

	public static final String SORT_GOODS_PRICE_ASC = "GOODS_PRICE_ASC";

	public static final String SORT_GOODS_QUANTITY_ASC = "GOODS_QUANTITY_ASC";

	public static final String SORT_GOODS_QUANTITY_DESC = "GOODS_QUANTITY_DESC";

	public static final String SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_ROUND_NO_ASC = "SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_ROUND_NO_ASC";

	public static final String SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_ROUND_NO_DESC = "SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_ROUND_NO_DESC";

	public static final String SORT_SALES_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_HISTORY_UPD_DATE_ASC = "SORT_SALES_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_HISTORY_UPD_DATE_ASC";

	public static final String SORT_SALES_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_HISTORY_UPD_DATE_DESC = "SORT_SALES_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_HISTORY_UPD_DATE_DESC";

	public static final String SORT_SALES_MONTHLY_MEMBERSHIP_FEE_PAYMENT_SALES_POSTING_DATE_ASC = "SORT_SALES_MONTHLY_MEMBERSHIP_FEE_PAYMENT_SALES_POSTING_DATE_ASC";

	public static final String SORT_SALES_MONTHLY_MEMBERSHIP_FEE_PAYMENT_SALES_POSTING_DATE_DESC = "SORT_SALES_MONTHLY_MEMBERSHIP_FEE_PAYMENT_SALES_POSTING_DATE_DESC";

	public static final String SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_CONTRACT_DATE_ASC ="SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_CONTRACT_DATE_ASC";

	public static final String SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_CONTRACT_DATE_DESC ="SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_CONTRACT_DATE_DESC";

	public static final String SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_START_DATE_DESC ="SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_START_DATE_DESC";

	public static final String SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_START_DATE_ASC ="SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_START_DATE_ASC";

	public static final String SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_EXPIRY_DATE_ASC ="SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_EXPIRY_DATE_ASC";

	public static final String SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_EXPIRY_DATE_DESC ="SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_EXPIRY_DATE_DESC";

	public static final String SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_NEXT_SALES_POSTING_DATE_DESC ="SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_NEXT_SALES_POSTING_DATE_DESC";

	public static final String SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_NEXT_SALES_POSTING_DATE_ASC ="SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_NEXT_SALES_POSTING_DATE_ASC";

/*----------------------------------------------*/
/* 顧客管理パラメータ							*/
/*----------------------------------------------*/
	/**
	 * パラメータ 顧客管理 ダミー顧客フラグ表示
	 *  ※当初バックエンド顧客管理でのみ使用する予定だったが、POSに必要になったためPOSでも使用しています。
	 */
	public static final String HMMA017_DUMMYFLAG_DISP = "hmma017.dummyflag.disp";

/*----------------------------------------------*/
/* デジタル診察券								*/
/*----------------------------------------------*/
	/**
	 * パラメータ デジタル診察券
	 */
	public static final String CUSTOMIZE_PATIENT_REGISTRATION_CARD = "customize.patient_registration_card";

	/**
	 * パラメータ デジタル診察券 ランクアップ診察券
	 */
	public static final String CUSTOMIZE_PATIENT_REGISTRATION_CARD_RANK_UP = "customize.patient_registration_card.rank_up";

	/**
	 * パラメータ デジタル診察券 発行バーコード先頭2桁
	 */
	public static final String PATIENT_REGISTRATION_CARD_BARCODE_FIRST_2_DIGITS = "patient_registration_card.barcode_first_2_digits";

	/**
	 * LiveMembers 管理
	 * ランクアップ診察券
	 */
	public static final String LM_RANK_UP_FOLDER_NAME = "rank_up";

/*----------------------------------------------*/
/* ベリトランス								*/
/*----------------------------------------------*/
	/**
	 * ダミー取引フラグ（何か値が設定されると全ての取引がダミーになる）
	 */
	public static final String POWEREC_VERITRANS_DUMMY_PAYMENT_ONLY = "veritrans.dummy.payment.only";

	/**
	 * ベリトランス PAYMENT KEY取得URLカラム名
	 */
	public static final String COL_SETTLE_URL_VERITRANS = "csaiv_settle_url";

	/**
	 * ベリトランス Pop.js URLカラム名
	 */
	public static final String COL_POPJS_URL_VERITRANS = "csaiv_popjs_url";

	/**
	 * ベリトランス scriptタグテンプレート文字列
	 */
	public static final String COL_SCRIPTTAG_POPJS_VERITRANS = "csaiv_scripttag_popjs";

	/**
	 * ベリトランス COL_SCRIPTTAG_POPJS_VERITRANS置換対象文字列(Pop.js URL)
	 */
	public static final String REPLACE_TGT_POPJS_URL = "{csaivPopjsUrl}";

	/**
	 * ベリトランス COL_SCRIPTTAG_POPJS_VERITRANS置換対象文字列(POP CLIENT KEY)
	 */
	public static final String REPLACE_TGT_POP_CLIENT_KEY = "{csaivPopClientKey}";

	//スプレッド add 20210118 start
	/**
	 * Discount coupon at sales point flag
	 */
	public static final String HMMA_TOTAL_DISCOUNT = "total_discount";

	public static final String DISCOUNT_TICKET_KBN_AT_SALES = "3";
	//スプレッド add 2021120 start

	public static final String HMMA_DISPLAY_DISCOUNT_DIALOG = "display_discount_dialog";
	//スプレッド add 2021120 end


	public static final String HM_DISCOUNT_AT_SALES = "hmma09102.display.discount.at.sales";

	/**
	 * みなし残業（有:on、無:on以外）
	 */
	public static final String HMMA_DEEMED_OVERTIME = "deemed_overtime";

	/**
	 * みなし残業（有:on、無:on以外）
	 */
	public static final String HM_INTERVIEW_ANSWER_SHEET_EXPORT = "interview.sheet.answer.csv.export";

	/**
	 * みなし残業（有:on、無:on以外）
	 */
	public static final String HM_BEAUTY_DIAGNOSIS_SHEET_EXPORT = "karte.feature.beauty.diagnosis.csv.export";

/*----------------------------------------------*/
/* 新規予約フォームカスタマイズトラッキングタグ */
/*----------------------------------------------*/
	/**
	 * パラメータ 新規予約フォームカスタマイズ 予約完了画面以外のトラッキングタグ
	 */
	public static final String HMML01009_14_CUSTOMIZE_TRUCKING_HEAD_TAG = "hmml01009-14.customize.trucking_head_tag";

	/**
	 * パラメータ 新規予約フォームカスタマイズ 予約完了画面のトラッキングタグ
	 */
	public static final String HMML01009_14_CUSTOMIZE_COMPLETION_HEAD_TAG = "hmml01009-14.customize.completion_head_tag";

	/**
	 * パラメータ 新規予約フォーム 店舗敬称（デフォルト：クリニック）
	 */
	public static final String HMML01009_14_OFFICE_HONORIFIC_TITLE = "hmml01009-14.office_honorific_title";


	//ビューティーラッシュ add 2021/02/08 start
	/**
	 * to check customer is beauty rashi or not
	 */
	public static final String IS_CUSTOMER_BEAUTY_RASHI = "is_customer_beauty_rashi";

/*----------------------------------------------*/
/* お知らせパラメータ							*/
/*----------------------------------------------*/
	/**
	 * お知らせ
	 */
	public static final String HMMA_NOTICE = "hmma.notice";

	/**
	 * メンテナンスのお知らせメッセージ（HTML）を表示するかしないかフラグ(true/false)
	 */
	public static final String HMMAINTENANCEMESSAGE_DISP_FLG = "hmMaintenanceMessage.disp.flg";

	/**
	 * メンテナンスメッセージ(Main)
	 */
	public static final String HMMA00000_MAINTENANCEMESSAGE = "hmma00000.MaintenanceMessage";

	/**
	 * メンテナンスメッセージ(hmmk00100)
	 */
	public static final String HMMK00100_MAINTENANCEMESSAGE = "hmmk00100.MaintenanceMessage";

	/**
	 * メンテナンスメッセージ(hmml01000)
	 */
	public static final String HMML01000_MAINTENANCEMESSAGE = "hmml01000.MaintenanceMessage";

	/**
	 * メンテナンスメッセージ(hmml01010)
	 */
	public static final String HMML01010_MAINTENANCEMESSAGE = "hmml01010.MaintenanceMessage";

	/**
	 * メンテナンスメッセージ(hmml02004)
	 */
	public static final String HMML02004_MAINTENANCEMESSAGE = "hmml02004.MaintenanceMessage";

	/**
	 * メンテナンスメッセージ(hmml01006)
	 */
	public static final String HMML01006_MAINTENANCEMESSAGE = "hmml01006.MaintenanceMessage";

	/**
	 * サポートデスクのお知らせメッセージ（HTML）表示非表示切り替えフラグ
	 */
	public static final String HMSUPPORTDESKMESSAGE_DISP_FLG = "hmSupportDeskMessage.disp.flg";

	/**
	 * サポートデスクメッセージ(Main)
	 */
	public static final String HMMA00000_SUPPORTDESKMESSAGE = "hmma00000.SupportDeskMessage";

	/*----------------------------------------------*/
/* 請求統計集計バッチ制御							*/
/*----------------------------------------------*/
	/**
	 * 処理ステータス（未処理）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_PROC_STAT_UNPROCESSED = "0";
	/**
	 * 処理ステータス（処理済）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_PROC_STAT_PROCESSED = "1";
	/**
	 * 処理ステータス（処理エラー）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_PROC_STAT_ERROR = "2";
	/**
	 * 処理ステータス（処理中）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_PROC_STAT_PROCESSING = "3";
	/**
	 * 自費 ID（自費合計）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_ZIHI_ID = "0";
	/**
	 * 自費 名前（自費合計）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_ZIHI_NAME = "自費合計";
	/**
	 * 区分 - 小項目
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_SUB_ITEM = "0";
	/**
	 * 区分 - 大項目
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_PRIMARY_ITEM = "1";

	/**
	 * レセコン ID（国保）
	 */
	public static final Integer SEIKYU_TOUKEI_SUMMARY_KOKUHO_ID = 1;

	/**
	 * レセコン 名前（国保）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_KOKUHO_NAME = "国保";

	/**
	 * レセコン ID（協会）
	 */
	public static final Integer SEIKYU_TOUKEI_SUMMARY_KYOUKAI_ID = 2;

	/**
	 * レセコン 名前（協会）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_KYOUKAI_NAME = "協会";

	/**
	 * レセコン ID（組合）
	 */
	public static final Integer SEIKYU_TOUKEI_SUMMARY_KUMIAI_ID = 3;

	/**
	 * レセコン 名前（組合）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_KUMIAI_NAME = "組合";

	/**
	 * レセコン ID（共済）
	 */
	public static final Integer SEIKYU_TOUKEI_SUMMARY_KYOUSAI_ID = 4;

	/**
	 * レセコン 名前（共済）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_KYOUSAI_NAME = "共済";

	/**
	 * レセコン ID（後高）
	 */
	public static final Integer SEIKYU_TOUKEI_SUMMARY_KOUKOU_ID = 5;

	/**
	 * レセコン 名前（後高）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_KOUKOU_NAME = "後高";

	/**
	 * レセコン ID（日雇）
	 */
	public static final Integer SEIKYU_TOUKEI_SUMMARY_HIYATOI_ID = 6;

	/**
	 * レセコン 名前（日雇）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_HIYATOI_NAME = "日雇";

	/**
	 * レセコン ID（船員）
	 */
	public static final Integer SEIKYU_TOUKEI_SUMMARY_SENIN_ID = 7;

	/**
	 * レセコン 名前（船員）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_SENIN_NAME = "船員";

	/**
	 * レセコン ID（退職国保）
	 */
	public static final Integer SEIKYU_TOUKEI_SUMMARY_TAISYOKU_ID = 8;

	/**
	 * レセコン 名前（退職国保）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_TAISYOKU_NAME = "退職";

	/**
	 * レセコン ID（自衛官）
	 */
	public static final Integer SEIKYU_TOUKEI_SUMMARY_ZIEIKAN_ID = 9;

	/**
	 * レセコン 名前（自衛官）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_ZIEIKAN_NAME = "自衛官";

	/**
	 * レセコン ID（母子）
	 */
	public static final Integer SEIKYU_TOUKEI_SUMMARY_BOSHI_ID = 10;

	/**
	 * レセコン 名前（母子）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_BOSHI_NAME = "母子";

	/**
	 * レセコン ID（身障者）
	 */
	public static final Integer SEIKYU_TOUKEI_SUMMARY_SHINSYOUSYA_ID = 11;

	/**
	 * レセコン 名前（身障者）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_SHINSYOUSYA_NAME = "身障者";

	/**
	 * レセコン ID（被爆）
	 */
	public static final Integer SEIKYU_TOUKEI_SUMMARY_HIBAKU_ID = 12;

	/**
	 * レセコン 名前（被爆）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_HIBAKU_NAME = "被爆";

	/**
	 * レセコン ID（乳幼児）
	 */
	public static final Integer SEIKYU_TOUKEI_SUMMARY_NYUUYOUZI_ID = 13;

	/**
	 * レセコン 名前（乳幼児）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_NYUUYOUZI_NAME = "乳幼児";

	/**
	 * レセコン ID（その他）
	 */
	public static final Integer SEIKYU_TOUKEI_SUMMARY_ROUZIN_ID = 14;

	/**
	 * レセコン 名前（その他）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_ROUZIN_NAME = "老人";

	/**
	 * レセコン ID（生活保護）
	 */
	public static final Integer SEIKYU_TOUKEI_SUMMARY_SEIKATSUHOGO_ID = 15;

	/**
	 * レセコン 名前（生活保護）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_SEIKATSUHOGO_NAME = "生活保護";

	/**
	 * レセコン ID（その他）
	 */
	public static final Integer SEIKYU_TOUKEI_SUMMARY_SONOTA_ID = 16;

	/**
	 * レセコン 名前（その他）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_SONOTA_NAME = "その他";

	/**
	 * レセコン ID（自賠責）
	 */
	public static final Integer SEIKYU_TOUKEI_SUMMARY_ZIBAISEKI_ID = 17;

	/**
	 * レセコン 名前（自賠責）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_ZIBAISEKI_NAME = "自賠責";

	/**
	 * レセコン ID（労災）
	 */
	public static final Integer SEIKYU_TOUKEI_SUMMARY_ROUSAI_ID = 18;

	/**
	 * レセコン 名前（労災）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_ROUSAI_NAME = "労災";

	/**
	 * レセコン ID（健康保険合計）
	 */
	public static final Integer SEIKYU_TOUKEI_SUMMARY_KENKOUHOKEN_ID = 0;
	/**
	 * レセコン 名前（健康保険合計）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_KENKOUHOKEN_NAME = "健康保険合計";

	/**
	 * レセコン ID（健康保険合計）
	 */
	public static final Integer SEIKYU_TOUKEI_SUMMARY_IRYOUZYOSEI_ID = 1;
	/**
	 * レセコン 名前（健康保険合計）
	 */
	public static final String SEIKYU_TOUKEI_SUMMARY_IRYOUZYOSEI_NAME = "医療助成合計";
	/**
	 *削除されたユーザ
	 */
	public static final String DELETED_USER = "削除されたユーザ";
	/*----------------------------------------------*/
	/* 問診票設問:回答区分 */
	/*----------------------------------------------*/
	/**
	 * 回答区分、0:単一回答
	 */
	public static final String INTERVIEW_ANS_CHOICE_SINGLE = "0";
	/**
	 * 回答区分、1:複数回答
	 */
	public static final String INTERVIEW_ANS_CHOICE_MULTIPLE = "1";
	/**
	 * 回答区分、2:自由回答
	 */
	public static final String INTERVIEW_ANS_CHOICE_FREE = "2";


	//constant for the maximum days allowed for selecting the date range for interview sheet csv export
	public static final String INTERVIEW_ANSWER_SHEET_EXPORT_DATE_MAX_PERIOD = "interview.sheet.answer.csv.export.period";

	//constant for the maximum days allowed for selecting the date range for beauty diagnosis csv export
	public static final String BEAUTY_DIAGNOSIS_EXPORT_DATE_MAX_PERIOD = "karte.feature.beauty.diagnosis.csv.export.period";

	//maximum retry count constant for the syncing
	 public static final String HPB_RESERVATION_SYNC_MAX_RETRY_CNT = "hpb.reservation.max.sync.retry.cnt";

	// 予約画面の HPB 同期エラー ボタンを有効または無効にします。
	public static final String HPB_SYNC_ENANBLE_FLAG = "hpb_sync_enanble_flag";

	//hpb maximum retry count error message
	public static final String HPB_MAX_SYNC_RETRY_CNT_ERROR_MSG = "hpb.max.sync.retry.cnt.error.msg";

	// Directory for the logs to be saved for HPB logs and then based on companyCd
	public static final String DIR_NAME_HPB_LOGS = "hpb_logs";

	public static final String SORT_OF_NAME_ASC = "SORT_OF_NAME_ASC";

	public static final String SORT_OF_NAME_DESC = "SORT_OF_NAME_DESC";

	public static final String SORT_COOPERATION_ID_ASC = "SORT_COOPERATION_ID_ASC";

	public static final String SORT_COOPERATION_ID_DESC = "SORT_COOPERATION_ID_DESC";

	public static final String SORT_HPB_SYNC_DATE_ASC = "SORT_HPB_SYNC_DATE_ASC";

	public static final String SORT_HPB_SYNC_DATE_DESC = "SORT_HPB_SYNC_DATE_DESC";

	public static final String SORT_HPB_ERROR_DATE_ASC = "SORT_HPB_ERROR_DATE_ASC";

	public static final String SORT_HPB_ERROR_DATE_DESC = "SORT_HPB_ERROR_DATE_DESC";

	public static final String SORT_RESERVATION_DATE_ASC = "SORT_RESERVATION_DATE_ASC";

	public static final String SORT_RESERVATION_DATE_DESC = "SORT_RESERVATION_DATE_DESC";

	public static final String SORT_HA_USER_NAME_ASC = "SORT_HA_USER_NAME_ASC";

	public static final String SORT_HA_USER_NAME_DESC = "SORT_HA_USER_NAME_DESC";

	public static final String SORT_KYA_NAME_ASC = "SORT_KYA_NAME_ASC";

	public static final String SORT_KYA_NAME_DESC = "SORT_KYA_NAME_DESC";

	public static final String SORT_PUBLIC_KOIIN_NO_ASC = "SORT_PUBLIC_KOIIN_NO_ASC";

	public static final String SORT_PUBLIC_KOIIN_NO_DESC = "SORT_PUBLIC_KOIIN_NO_DESC";



	/*----------------------------------------------*/
	/* 購入済月会費商品 ステータス					*/
	/*----------------------------------------------*/
	/**
	 * 購入済月会費商品 0:継続
	 */
	public static final int SALES_MONTHLY_MEMBERSHIP_STATUS_CONTINUE = 0;
	/**
	 * 購入済月会費商品 1:売掛
	 */
	public static final int SALES_MONTHLY_MEMBERSHIP_STATUS_RECEIVABLE = 1;
	/**
	 * 購入済月会費商品 2:休会
	 */
	public static final int SALES_MONTHLY_MEMBERSHIP_STATUS_ADJOURNMENT = 2;
	/**
	 * 購入済月会費商品 3:退会
	 */
	public static final int SALES_MONTHLY_MEMBERSHIP_STATUS_WITHDRAWAL = 3;
	/**
	 * 購入済月会費商品 4:停止
	 */
	public static final int SALES_MONTHLY_MEMBERSHIP_STATUS_SUSPEND = 4;

	/*----------------------------------------------*/
	/* 購入済月会費商品 決済方法					*/
	/*----------------------------------------------*/
    /**
     * 購入済月会費商品 1:口座引落
     */
    public static final int SALES_MONTHLY_MEMBERSHIP_PAYMENT_METHOD_DIRECT_DEBIT = 1;
    /**
     * 購入済月会費商品 2:カード決済
     */
    public static final int SALES_MONTHLY_MEMBERSHIP_PAYMENT_METHOD_CREDIT_CARD = 2;
    /**
     * 購入済月会費商品 3:振込み
     */
    public static final int SALES_MONTHLY_MEMBERSHIP_PAYMENT_METHOD_TRANSFER = 3;

    public static final String SORT_EFFECTIVE_START_DATE_ASC = "EFFECTIVE_START_DATE_ASC";

	public static final String SORT_EFFECTIVE_START_DATE_DESC = "EFFECTIVE_START_DATE_DESC";

	public static final String SORT_EXPIRATION_DATE_ASC = "EXPIRATION_DATE_ASC";

	public static final String SORT_EXPIRATION_DATE_DESC = "EXPIRATION_DATE_DESC";

	public static final String SORT_KAIIN_NO_ASC = "KAIIN_NO_ASC";

	public static final String SORT_KAIIN_NO_DESC = "KAIIN_NO_DESC";

	public static final String SORT_SALES_POSTING_DATE_ASC = "SALES_POSTING_DATE_ASC";

	public static final String SORT_SALES_POSTING_DATE_DESC = "SALES_POSTING_DATE_DESC";

	public static final String SORT_SALE_PROCEEDS_ASC = "SALE_PROCEEDS_ASC";

	public static final String SORT_SALE_PROCEEDS_DESC = "SALE_PROCEEDS_DESC";

	public static final String SORT_CANCEL_PROC_DATE_ASC = "CANCEL_PROC_DATE_ASC";

	public static final String SORT_CANCEL_PROC_DATE_DESC = "CANCEL_PROC_DATE_DESC";

	public static final String SORT_ACCOUNTING_STATUS_ASC = "SORT_ACCOUNTING_STATUS_ASC";

	public static final String SORT_ACCOUNTING_STATUS_DESC = "SORT_ACCOUNTING_STATUS_DESC";

	public static final String SORT_USE_START_DATE_ASC = "SORT_USE_START_DATE_ASC";

	public static final String SORT_USE_START_DATE_DESC = "SORT_USE_START_DATE_DESC";

	public static final String SORT_DATE_OF_EXPIRY_ASC = "DATE_OF_EXPIRY_ASC";

	public static final String SORT_DATE_OF_EXPIRY_DESC = "DATE_OF_EXPIRY_DESC";

	public static final String SORT_SALES_AMOUNT_ASC = "SALES_AMOUNT_ASC";

	public static final String SORT_SALES_AMOUNT_DESC = "SALES_AMOUNT_DESC";

	public static final String SORT_NUMBER_OF_USER_PER_MONTH_ASC = "NUMBER_OF_USER_PER_MONTH_ASC";

	public static final String SORT_NUMBER_OF_USER_PER_MONTH_DESC = "NUMBER_OF_USER_PER_MONTH_DESC";

	public static final String SORT_ACCOUNT_SETTLEMENT_METHOD_ASC = "ACCOUNT_SETTLEMENT_METHOD_ASC";

	public static final String SORT_ACCOUNT_SETTLEMENT_METHOD_DESC = "ACCOUNT_SETTLEMENT_METHOD_DESC";

	public static final String SORT_RECEIPT_NO_ASC = "RECEIPT_NO_ASC";

	public static final String SORT_RECEIPT_NO_DESC = "RECEIPT_NO_DESC";

	public static final String HPB_EXTENSION_PING_INACTIVITY_MINS = "hpb_extension_ping_inactivity_mins";

	public static final String HPB_RESEND_MAIL_AFTER_X_HOURS = "hpb_resend_mail_after_x_hours";

	public static final String HPB_WATCHDOG_MAIL_SEND_STATUS_SENDING = "1";

	public static final String HPB_WATCHDOG_MAIL_SEND_STATUS_SENT = "2";

	public static final String HPB_CHROME_EXTENSION_USER = "extSysUser";

	/**
	 * 純売上高
	 */
	public static final String NET_SALES = "net_sales";

	/**
	 * ホットペッパービューティー：紫
	 */
	public static final String HPB_PURPLE = "PURPLE";

	/**
	 * ホットペッパービューティー：ピンク
	 */
	public static final String HPB_PINK = "PINK";

	/*----------------------------------------------*/
	/* マーケティングメール購読解除URI暗号化キー    */
	/*----------------------------------------------*/
	public static final String LIST_UNSUBSCRIBE_URI_ENCODE_KEY = "aes.seed.key.list_unsubscribe_password";

	/*----------------------------------------------*/
	/* HmmaLayoutにコード追加機能                   */
	/*----------------------------------------------*/
	/**
	 * コード追加
	 */
	public static final String HMMA_ADDCODE = "hmma.addCode";

}