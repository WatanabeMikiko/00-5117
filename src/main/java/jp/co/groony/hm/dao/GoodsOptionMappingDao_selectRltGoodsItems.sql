SELECT
	gom.company_cd AS company_cd,
	gom.opt_goods_id AS opt_goods_id,
	gom.rlt_goods_id AS rlt_goods_id,
	gom.reg_user AS reg_user,
	gom.reg_date AS reg_date,
	gom.upd_user AS upd_user,
	gom.upd_date AS upd_date,
	gds.gds_public_goods_cd AS taiouPublicGoodsCd,
	gg.goods_group_name AS taiouGoodsGroupName,
	gds.gds_goods_name AS taiouGoodsName,
	gdd.gdd_goods_price AS taiouGoodsPrice,
	CASE WHEN gds.gds_goods_price_flg = '0' THEN  true ELSE false END AS taiouGoodsPriceFlg,
	false AS taiouGoodsDeleteFlg,
	gdd.gdd_price_input_flg AS taiouGoodsPriceInputFlg,
	tenpo.tenpo_group_no AS tenpoGroupNo
FROM
	goods_option_mapping gom
INNER JOIN
	goods_details gdd
	ON gdd.gdd_goods_id = gom.rlt_goods_id
	AND gdd.company_cd = gom.company_cd
INNER JOIN
(
		SELECT
			DISTINCT tgm1.office_cd AS office_cd,
			tg1.tenpo_group_kbn AS tenpo_group_kbn,
			tg1.tenpo_group_no
		FROM
			tenpo_group tg1
		INNER JOIN
			tenpo_group_mapping tgm1
			ON tg1.tenpo_group_no = tgm1.tenpo_group_no
			AND tgm1.company_cd = /*companyCd*/310
			AND tg1.company_cd = /*companyCd*/310
		INNER JOIN
			tenpo_group_mapping tgm2
			ON tgm1.office_cd = tgm2.office_cd
			AND tgm1.company_cd = tgm2.company_cd
		WHERE
			tg1.oya_tenpo_group_no IN /*tenpoGroupNoAry*/(839,697)
			OR tgm2.tenpo_group_no IN /*tenpoGroupNoAry*/(839,697)
			AND tg1.tenpo_group_kbn = '1'
			AND NOT EXISTS (
				SELECT
					*
				FROM
					tenpo_group tg3
				INNER JOIN
					tenpo_group_mapping tgm3
					ON tg3.tenpo_group_no = tgm3.tenpo_group_no
				WHERE
					tg3.company_cd = /*companyCd*/310
					AND tg3.oya_tenpo_group_no IN /*tenpoGroupNoAry*/(839,697)
					AND tgm1.office_cd = tgm3.office_cd
			)
) tenpo
ON tenpo.office_cd = gdd.office_cd
INNER JOIN
	goods gds
	ON gds.gds_goods_id = gom.rlt_goods_id
	AND gds.company_cd = gom.company_cd
INNER JOIN
	goods_group gg
	ON gg.goods_group = gds.gds_goods_group
	AND gg.company_cd = gds.company_cd
WHERE
	gom.company_cd = /*companyCd*/310
	AND gom.opt_goods_id=/*optionGoodsId*/'0-0-2972'
GROUP BY gom.company_cd,
	gom.opt_goods_id,
	gom.rlt_goods_id,
	gom.reg_user,
	gom.reg_date,
	gom.upd_user,
	gom.upd_date,
	taiouPublicGoodsCd,
	taiouGoodsGroupName,
	taiouGoodsName,
	taiouGoodsPrice,
	taiouGoodsPriceFlg,
	taiouGoodsDeleteFlg,
	taiouGoodsPriceInputFlg,
	tenpoGroupNo
ORDER BY gom.company_cd,
	gom.opt_goods_id,
	gom.rlt_goods_id