package com.huifu.bspay.sdk.demo.v2.trans;

import java.util.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSONArray;
import com.huifu.bspay.sdk.demo.init.OppsMerchantConfigDemo;
import com.huifu.bspay.sdk.opps.core.utils.DateTools;
import com.huifu.bspay.sdk.opps.core.utils.SequenceTools;
import com.huifu.bspay.sdk.demo.core.Identify;
import com.huifu.bspay.sdk.opps.core.request.V2TradeHostingPaymentPreorderWxRequest;

/**
 * 微信小程序预下单接口 - 示例
 *
 * @author sdk-generator
 * @Description
 */
@Identify(requestClass = V2TradeHostingPaymentPreorderWxRequest.class)
public class V2TradeHostingPaymentPreorderWxRequestDemo extends BaseCommonDemo {

    public static void main(String[] args) throws Exception {

        // 1. 数据初始化
        doInit(OppsMerchantConfigDemo.getMerchantConfig());

        // 2.组装请求参数
        V2TradeHostingPaymentPreorderWxRequest request = new V2TradeHostingPaymentPreorderWxRequest();
        // 预下单类型
        request.setPreOrderType("3");
        // 请求日期
        request.setReqDate(DateTools.getCurrentDateYYYYMMDD());
        // 请求流水号
        request.setReqSeqId(SequenceTools.getReqSeqId32());
        // 商户号
        request.setHuifuId("6666000109133323");
        // 交易金额
        request.setTransAmt("0.13");
        // 商品描述
        request.setGoodsDesc("app跳微信消费");
        // 微信小程序扩展参数集合
        request.setMiniappData(get3af138f408f64a088f39A98432ac9e49());

        // 设置非必填字段
        Map<String, Object> extendInfoMap = getExtendInfos();
        request.setExtendInfo(extendInfoMap);

        // 3. 发起API调用
        Map<String, Object> response = doExecute(request);
        System.out.println("返回数据:" + JSONObject.toJSONString(response));
    }

    /**
     * 非必填字段
     * @return
     */
    private static Map<String, Object> getExtendInfos() {
        // 设置非必填字段
        Map<String, Object> extendInfoMap = new HashMap<>();
        // 收款汇付账户号
        // extendInfoMap.put("acct_id", "");
        // 是否延迟交易
        extendInfoMap.put("delay_acct_flag", "Y");
        // 是否合单支付
        // extendInfoMap.put("merge_pay_flag", "");
        // 子单信息列表
        // extendInfoMap.put("sub_orders_request", get9143825f4e4c4d89A43a9b7761ced267());
        // 是否拆单支付
        // extendInfoMap.put("split_pay_flag", "");
        // 拆单支付参数集合
        // extendInfoMap.put("split_pay_data", get3aed07d204df4d00Bad4A1b45ed2ae5c());
        // 分账对象
        extendInfoMap.put("acct_split_bunch", get1a27caaf4d0f4d43Bcca1b32c877da44());
        // 统一收银台扩展参数集合
        // extendInfoMap.put("hosting_data", get072275545b724f46809255f85a93bc26());
        // 交易失效时间
        // extendInfoMap.put("time_expire", "");
        // 业务信息
        // extendInfoMap.put("biz_info", getB9a20bfd2a8c4dc3Af5278ecf486ea99());
        // 交易异步通知地址
        extendInfoMap.put("notify_url", "https://callback.service.com/xx");
        // 微信参数集合
        // extendInfoMap.put("wx_data", getD4b9debf592144be846eB7eb65b13804());
        // 设备信息
        // extendInfoMap.put("terminal_device_data", get69889c1cC4cf4c948329Ab0313a35373());
        // 手续费场景标识
        // extendInfoMap.put("fee_sign", "");
        // 是否交易手续费分摊
        // extendInfoMap.put("fee_split_flag", "");
        // 手续费扣款标志
        // extendInfoMap.put("fee_flag", "");
        // 渠道号
        // extendInfoMap.put("channel_no", "");
        // 场景类型
        // extendInfoMap.put("pay_scene", "");
        return extendInfoMap;
    }

    private static String get9143825f4e4c4d89A43a9b7761ced267() {
        JSONObject dto = new JSONObject();
        // 子单请求流水号
        // dto.put("sub_req_seq_id", "test");
        // 子单商户号
        // dto.put("sub_huifu_id", "test");
        // 子单交易金额
        // dto.put("sub_trans_amt", "test");
        // 子单账户号
        // dto.put("sub_acct_id", "");
        // 是否延迟交易
        // dto.put("delay_acct_flag", "");
        // 子单备注
        // dto.put("sub_remark", "");

        JSONArray dtoList = new JSONArray();
        dtoList.add(dto);
        return dtoList.toJSONString();
    }

    private static String get3aed07d204df4d00Bad4A1b45ed2ae5c() {
        JSONObject dto = new JSONObject();
        // 商户贴息标记
        // dto.put("fq_mer_discount_flag", "");
        // 商户业务信息
        // dto.put("ali_business_params", "");

        return dto.toJSONString();
    }

    private static JSON get9b9a6c95A13f4c6b9fd69a2f41f9d2c3() {
        JSONObject dto = new JSONObject();
        // 分账金额
        dto.put("div_amt", "0.01");
        // 分账接收方ID
        dto.put("huifu_id", "6666000109133323");
        // 收款汇付账户号
        // dto.put("acct_id", "");
        // 分账百分比%
        // dto.put("percentage_div", "");

        JSONArray dtoList = new JSONArray();
        dtoList.add(dto);
        return dtoList;
    }

    private static String get1a27caaf4d0f4d43Bcca1b32c877da44() {
        JSONObject dto = new JSONObject();
        // 分账明细
        dto.put("acct_infos", get9b9a6c95A13f4c6b9fd69a2f41f9d2c3());
        // 百分比分账标志
        // dto.put("percentage_flag", "");
        // 是否净值分账
        // dto.put("is_clean_split", "");

        return dto.toJSONString();
    }

    private static String get072275545b724f46809255f85a93bc26() {
        JSONObject dto = new JSONObject();
        // 项目号
        // dto.put("project_id", "");

        return dto.toJSONString();
    }

    private static String get3af138f408f64a088f39A98432ac9e49() {
        JSONObject dto = new JSONObject();
        // 是否生成scheme_code
        dto.put("need_scheme", "Y");
        // 应用ID
        dto.put("seq_id", "APP_2022100912694428");
        // 私有信息
        dto.put("private_info", "oppsHosting://");

        return dto.toJSONString();
    }

    private static JSON get663201c25e1b4c678b0c241434e58ad0() {
        JSONObject dto = new JSONObject();
        // 指定支付者
        // dto.put("limit_payer", "");
        // 微信实名验证
        // dto.put("real_name_flag", "");

        return dto;
    }

    private static JSON get7b416ac5A2624f95Bb779a1ae47c3c22() {
        JSONObject dto = new JSONObject();
        // 姓名
        // dto.put("name", "");
        // 证件类型
        // dto.put("cert_type", "");
        // 证件号
        // dto.put("cert_no", "");

        return dto;
    }

    private static String getB9a20bfd2a8c4dc3Af5278ecf486ea99() {
        JSONObject dto = new JSONObject();
        // 付款人验证（微信）
        // dto.put("payer_check_wx", get663201c25e1b4c678b0c241434e58ad0());
        // 个人付款人信息
        // dto.put("person_payer", get7b416ac5A2624f95Bb779a1ae47c3c22());

        return dto.toJSONString();
    }

    private static JSON get38f2595f939e450dA5693c68155dc8a6() {
        JSONObject dto = new JSONObject();
        // 商品编码
        // dto.put("goods_id", "");
        // 商品名称
        // dto.put("goods_name", "");
        // 商品单价(元)
        // dto.put("price", "");
        // 商品数量
        // dto.put("quantity", "");
        // 微信侧商品编码
        // dto.put("wxpay_goods_id", "");

        JSONArray dtoList = new JSONArray();
        dtoList.add(dto);
        return dtoList;
    }

    private static JSON getE5b7f3ebE834421fBa1a4347d5559700() {
        JSONObject dto = new JSONObject();
        // 单品列表
        // dto.put("goods_detail", get38f2595f939e450dA5693c68155dc8a6());
        // 订单原价(元)
        // dto.put("cost_price", "");
        // 商品小票ID
        // dto.put("receipt_id", "");

        return dto;
    }

    private static JSON getD16c2f5aB29142e3B8a04ead1c6e5af8() {
        JSONObject dto = new JSONObject();
        // 门店id
        // dto.put("id", "");
        // 门店名称
        // dto.put("name", "");
        // 门店行政区划码
        // dto.put("area_code", "");
        // 门店详细地址
        // dto.put("address", "");

        return dto;
    }

    private static JSON getC04e503eE2fe4166Aa9b0a5dd323b83f() {
        JSONObject dto = new JSONObject();
        // 门店信息
        // dto.put("store_info", getD16c2f5aB29142e3B8a04ead1c6e5af8());

        return dto;
    }

    private static String getD4b9debf592144be846eB7eb65b13804() {
        JSONObject dto = new JSONObject();
        // 子商户应用ID
        // dto.put("sub_appid", "");
        // 子商户用户标识
        // dto.put("sub_openid", "");
        // 附加数据
        // dto.put("attach", "");
        // 商品描述
        // dto.put("body", "");
        // 商品详情
        // dto.put("detail", getE5b7f3ebE834421fBa1a4347d5559700());
        // 设备号
        // dto.put("device_info", "");
        // 订单优惠标记
        // dto.put("goods_tag", "");
        // 实名支付
        // dto.put("identity", "");
        // 开发票入口开放标识
        // dto.put("receipt", "");
        // 场景信息
        // dto.put("scene_info", getC04e503eE2fe4166Aa9b0a5dd323b83f());
        // 终端ip
        // dto.put("spbill_create_ip", "");
        // 单品优惠标识
        // dto.put("promotion_flag", "");
        // 新增商品ID
        // dto.put("product_id", "");
        // 指定支付者
        // dto.put("limit_payer", "");

        return dto.toJSONString();
    }

    private static String get69889c1cC4cf4c948329Ab0313a35373() {
        JSONObject dto = new JSONObject();
        // 汇付机具号
        // dto.put("devs_id", "test");

        return dto.toJSONString();
    }

}
