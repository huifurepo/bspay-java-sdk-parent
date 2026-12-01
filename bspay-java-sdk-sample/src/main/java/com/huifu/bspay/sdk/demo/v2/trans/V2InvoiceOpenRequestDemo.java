package com.huifu.bspay.sdk.demo.v2.trans;

import java.util.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSONArray;
import com.huifu.bspay.sdk.demo.init.OppsMerchantConfigDemo;
import com.huifu.bspay.sdk.opps.core.utils.DateTools;
import com.huifu.bspay.sdk.opps.core.utils.SequenceTools;
import com.huifu.bspay.sdk.demo.core.Identify;
import com.huifu.bspay.sdk.opps.core.request.V2InvoiceOpenRequest;

/**
 * 发票开具 - 示例
 *
 * @author sdk-generator
 * @Description
 */
@Identify(requestClass = V2InvoiceOpenRequest.class)
public class V2InvoiceOpenRequestDemo extends BaseCommonDemo {

    public static void main(String[] args) throws Exception {

        // 1. 数据初始化
        doInit(OppsMerchantConfigDemo.getMerchantConfig());

        // 2.组装请求参数
        V2InvoiceOpenRequest request = new V2InvoiceOpenRequest();
        // 请求流水号
        request.setReqSeqId(SequenceTools.getReqSeqId32());
        // 请求时间
        request.setReqDate(DateTools.getCurrentDateYYYYMMDD());
        // 汇付商户号huifu_id与ext_mer_id二选一必填，汇付商户号优先；&lt;font color&#x3D;&quot;green&quot;&gt;示例值：6666000109812123&lt;/font&gt;
        request.setHuifuId("6666000107430944");
        // 外部商户号&lt;font color&#x3D;&quot;green&quot;&gt;示例值：&lt;/font&gt;
        request.setExtMerId("");
        // 开票方式乐企联用模式下非斗拱交易必填 枚举： TRADE-交易即开票  PAY-支付即开票
        // request.setIvcModeCode("test");
        // 渠道号汇付商户号为空时，必传；&lt;font color&#x3D;&quot;green&quot;&gt;示例值：6666000109812124&lt;/font&gt;
        // request.setChannelId("test");
        // 发票类型
        request.setIvcType("1");
        // 开票类型
        request.setOpenType("0");
        // 购方单位名称
        request.setBuyerName("张三");
        // 含税合计金额(元)
        request.setOrderAmt("70.00");
        // 冲红原因open_type&#x3D;1时必填01：开票有误02：销货退回03：服务终止04：销售转让
        // request.setRedApplyReason("test");
        // 冲红申请来源open_type&#x3D;1时必填01：销方02：购方03：第三方
        // request.setRedApplySource("test");
        // 原发票代码openType&#x3D;1时必填；参见[发票右上角](https://paas.huifu.com/open/doc/api/#/fp/api_fp_yanglitu.md)；&lt;font color&#x3D;&quot;green&quot;&gt;示例值：144032209110&lt;/font&gt;
        request.setOriIvcCode("90222082");
        // 原发票号码openType&#x3D;1时必填；参见[发票右上角](https://paas.huifu.com/open/doc/api/#/fp/api_fp_yanglitu.md)；&lt;font color&#x3D;&quot;green&quot;&gt;示例值：20685767&lt;/font&gt;
        request.setOriIvcNumber("150000020026");
        // 开票商品信息
        request.setGoodsInfos(getD1fcc134C8d94816Abad0b9152862767());
        // 不动产销售特殊字段specialFlag为05时，必填；jsonArray格式
        // request.setEstateSales(get6864982958ae4b9f8de2A59ec7b09685());
        // 不动产租赁特殊字段specialFlag为16时，必填；jsonArray格式
        // request.setEstateLease(get81f5eb4e9af747d1B40fF827975f25d0());
        // 交易订单信息jsonArray格式，订单信息（乐企联用，AT联用模式必填）
        request.setOrderInfos(getAd75427321054450Bc9f8362ae4af648());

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
        // 开票模式
        // extendInfoMap.put("issue_mode", "");
        // 子商户号
        // extendInfoMap.put("sub_mer_id", "");
        // 税控盘编号
        extendInfoMap.put("tax_device_id", "661919694739");
        // 购方单位识别号
        extendInfoMap.put("buyer_no", "");
        // 购方单位地址
        extendInfoMap.put("buyer_address", "");
        // 购方单位电话
        extendInfoMap.put("buyer_tel", "");
        // 购方开户行名称
        extendInfoMap.put("buyer_bank_name", "");
        // 购方银行账号
        extendInfoMap.put("buyer_acct_no", "");
        // 购方企业类型
        extendInfoMap.put("buyer_ent_type", "");
        // 收票人邮件
        extendInfoMap.put("rec_ivc_email", "test@126.com");
        // 备注
        extendInfoMap.put("resv", "备注");
        // 特殊票种标识
        extendInfoMap.put("special_flag", "00");
        // 红字信息表编号
        extendInfoMap.put("red_info_number", "");
        // 开票人信息
        extendInfoMap.put("payer_info", getBec4c18aBfe34857909c87d0a0988559());
        // 开票结果异步通知地址
        extendInfoMap.put("callback_url", "virgo://http://192.168.85.157:30031/sspm/testVirgo");
        // 强制开票标识
        extendInfoMap.put("buyer_info_confirm", "");
        // 购方自然人标识
        // extendInfoMap.put("buyer_nature_person_type", "");
        // 购方自然人证件类型
        // extendInfoMap.put("buyer_nature_person_card_type", "");
        // 购方自然人证件号码
        // extendInfoMap.put("buyer_nature_person_card_no", "");
        // 购方自然人国籍代码
        // extendInfoMap.put("buyer_nature_person_nation_no", "");
        // 减按征税类型代码
        // extendInfoMap.put("reduced_tax_type", "");
        // 二手车信息
        // extendInfoMap.put("used_car", get201739ce59e840a795106380c090f6c0());
        return extendInfoMap;
    }

    private static JSON get281ce70598b54c45A7ce515306928f19() {
        JSONObject dto = new JSONObject();
        // 加油站名称
        // dto.put("station", "test");
        // 油枪号
        // dto.put("gun_number", "test");
        // 加油时间
        // dto.put("oil_time", "test");

        return dto;
    }

    private static String getD1fcc134C8d94816Abad0b9152862767() {
        JSONObject dto = new JSONObject();
        // 发票行性质
        dto.put("ivc_nature", "0");
        // 商品序号ivc_type&#x3D;1 红票必填，要与开具的蓝票商品一致；&lt;font color&#x3D;&quot;green&quot;&gt;示例值：备注&lt;/font&gt;
        dto.put("goods_serial_num", "");
        // 商品id二选一必填，税收分类编码优先；&lt;font color&#x3D;&quot;green&quot;&gt;示例值：&lt;/font&gt;
        dto.put("goods_id", "");
        // 商品税收分类编码参考[商品编码](https://cloudpnrcdn.oss-cn-shanghai.aliyuncs.com/opps/api/prod/download_file/fp/%E7%94%B5%E5%AD%90%E5%8F%91%E7%A5%A8%E5%95%86%E5%93%81%E7%BC%96%E7%A0%81.xlsx)；&lt;font color&#x3D;&quot;green&quot;&gt;示例值：1010101090000000000&lt;/font&gt;
        dto.put("goods_code", "6010000000000000000");
        // 商品名称goods_code不为空时必填；&lt;font color&#x3D;&quot;green&quot;&gt;示例值：&lt;/font&gt;
        dto.put("goods_name", "预付卡");
        // 税率goods_code不为空时必填，最多三位小数；&lt;font color&#x3D;&quot;green&quot;&gt;示例值：0.130&lt;/font&gt;
        dto.put("tax_rate", "0.03");
        // 含税标识
        dto.put("is_price_con_tax", "1");
        // 金额(元)
        dto.put("trans_amt", "70.00");
        // 成品油信息乐企联用、AT乐企联用模式下成品油票种必传
        // dto.put("oil_info", get281ce70598b54c45A7ce515306928f19());
        // 规格型号
        dto.put("goods_model", "");
        // 计量单位
        dto.put("goods_unit", "");
        // 优惠政策标识
        dto.put("preferential_flag", "0");
        // 零税率标示
        dto.put("zero_tax_rate_flag", "");
        // 增值税特殊管理
        dto.put("add_tax_spec_manage", "");
        // 商品数量
        dto.put("goods_count", "7");
        // 单价
        dto.put("goods_price", "10");
        // 折扣金额(元)
        dto.put("sale_amt", "");

        JSONArray dtoList = new JSONArray();
        dtoList.add(dto);
        return dtoList.toJSONString();
    }

    private static String getBec4c18aBfe34857909c87d0a0988559() {
        JSONObject dto = new JSONObject();
        // 收款人
        dto.put("payee", "收款人");
        // 复核人
        dto.put("reviewer", "复核");
        // 开票人
        dto.put("payer_name", "开票人");

        return dto.toJSONString();
    }

    private static String get6864982958ae4b9f8de2A59ec7b09685() {
        JSONObject dto = new JSONObject();
        // 不动产地址
        // dto.put("addr", "test");
        // 不动产详细地址
        // dto.put("detail_addr", "test");
        // 跨地（市）标志
        // dto.put("area_flag", "test");
        // 土地增值税项目编号
        // dto.put("tax_item_no", "test");
        // 不动产单元代码/网签合同备案编号
        // dto.put("record_no", "test");
        // 核定计税价格
        // dto.put("total_amt", "test");
        // 实际成交含税金额
        // dto.put("deal_amt", "test");
        // 房屋产权证书/不动产产权号
        // dto.put("estate_no", "test");
        // 不动产单位
        // dto.put("unit", "test");

        JSONArray dtoList = new JSONArray();
        dtoList.add(dto);
        return dtoList.toJSONString();
    }

    private static String get81f5eb4e9af747d1B40fF827975f25d0() {
        JSONObject dto = new JSONObject();
        // 不动产地址
        // dto.put("addr", "test");
        // 不动产详细地址
        // dto.put("detail_addr", "test");
        // 跨地（市）标志
        // dto.put("area_flag", "test");
        // 租赁日期起
        // dto.put("start_date", "test");
        // 租赁日期止
        // dto.put("end_date", "test");
        // 房屋产权证书/不动产产权号
        // dto.put("estate_no", "test");
        // 不动产单位
        // dto.put("unit", "test");

        JSONArray dtoList = new JSONArray();
        dtoList.add(dto);
        return dtoList.toJSONString();
    }

    private static String getD628094c417c4194A739A4946734cdc6() {
        JSONObject dto = new JSONObject();
        // 支付方式
        // dto.put("pay_way", "");
        // 支付金额
        // dto.put("trade_amt", "");
        // 支付通道订单号
        // dto.put("trade_no", "");
        // 支付时间
        // dto.put("trade_time", "");

        JSONArray dtoList = new JSONArray();
        dtoList.add(dto);
        return dtoList.toJSONString();
    }

    private static String getAd75427321054450Bc9f8362ae4af648() {
        JSONObject dto = new JSONObject();
        // 交易订单号
        dto.put("order_id", "002900TOP4A260519173506P786ac13683b000015");
        // 交易金额示例值：1.00 单位元，is_dg_trans &#x3D; N，必填
        dto.put("amt", "");
        // 支付方式jsonArray格式，支付信息明细，is_dg_trans&#x3D;N时必填
        dto.put("pay_infos", getD628094c417c4194A739A4946734cdc6());
        // 交易订单日期
        dto.put("order_date", "20260701");
        // 是否斗拱交易
        dto.put("is_dg_trans", "");

        JSONArray dtoList = new JSONArray();
        dtoList.add(dto);
        return dtoList.toJSONString();
    }

    private static String get792913fb8f5642dc8126Be4c55572e61() {
        JSONObject dto = new JSONObject();
        // 车牌号码
        // dto.put("plate_number", "");
        // 登记证号
        // dto.put("register_cert_number", "");
        // 厂牌型号
        // dto.put("factory_plate_model", "");
        // 车辆类型代码
        // dto.put("car_type", "");
        // 转入地车辆管理所名称
        // dto.put("into_vehicle_manage_name", "");
        // 车架号
        // dto.put("vehicle_identification_number", "");

        return dto.toJSONString();
    }

    private static String get201739ce59e840a795106380c090f6c0() {
        JSONObject dto = new JSONObject();
        // 二手车销售统一发票正向开票标识
        // dto.put("direction_type", "");
        // 二手车企业性质
        // dto.put("ent_prop_type", "");
        // 二手车销售统一发票号码
        // dto.put("unified_sales_inv_number", "");
        // 卖方自然人标识
        // dto.put("car_nature_person_type", "");
        // 卖方自然人证件类型
        // dto.put("car_nature_person_card_type", "");
        // 卖方自然人证件号码
        // dto.put("car_nature_person_card_no", "");
        // 卖方自然人国籍代码
        // dto.put("car_nature_person_nation_no", "");
        // 卖方单位名称/自然人姓名
        // dto.put("car_nature_ent_name", "");
        // 卖方税号
        // dto.put("car_ent_no", "");
        // 卖方地址/自然人地址
        // dto.put("car_nature_ent_address", "");
        // 卖方电话/自然人电话
        // dto.put("car_nature_ent_tell", "");
        // 车辆费基本信息集合
        // dto.put("car_base_list", get792913fb8f5642dc8126Be4c55572e61());

        return dto.toJSONString();
    }

}
