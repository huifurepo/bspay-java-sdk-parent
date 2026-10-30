package com.huifu.bspay.sdk.demo.v2.trans;

import java.util.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSONArray;
import com.huifu.bspay.sdk.demo.init.OppsMerchantConfigDemo;
import com.huifu.bspay.sdk.opps.core.utils.DateTools;
import com.huifu.bspay.sdk.opps.core.utils.SequenceTools;
import com.huifu.bspay.sdk.demo.core.Identify;
import com.huifu.bspay.sdk.opps.core.request.V2TradeHostingPaymentHtrefundRequest;

/**
 * 统一收银台交易退款 - 示例
 *
 * @author sdk-generator
 * @Description
 */
@Identify(requestClass = V2TradeHostingPaymentHtrefundRequest.class)
public class V2TradeHostingPaymentHtrefundRequestDemo extends BaseCommonDemo {

    public static void main(String[] args) throws Exception {

        // 1. 数据初始化
        doInit(OppsMerchantConfigDemo.getMerchantConfig());

        // 2.组装请求参数
        V2TradeHostingPaymentHtrefundRequest request = new V2TradeHostingPaymentHtrefundRequest();
        // 请求日期
        request.setReqDate(DateTools.getCurrentDateYYYYMMDD());
        // 请求流水号
        request.setReqSeqId(SequenceTools.getReqSeqId32());
        // 商户号
        request.setHuifuId("6666000003100616");
        // 申请退款金额
        request.setOrdAmt("0.01");
        // 原交易请求日期
        request.setOrgReqDate("20240229");
        // 安全信息线上交易退款必填，参见线上退款接口；jsonObject字符串
        request.setRiskCheckData(get23e26cf0945b48fa956a9cf1d9de0bc2());
        // 设备信息线上交易退款必填，参见线上退款接口；jsonObject字符串
        request.setTerminalDeviceData(get2a00d4edBc624d72A543F7981bbb91a4());
        // 大额转账支付账户信息数据jsonObject格式；银行大额转账支付交易退款申请时必填
        // request.setBankInfoData(get8715a51e6c3f4b4c8220F0c99a839c2e());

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
        // 原交易全局流水号
        extendInfoMap.put("org_hf_seq_id", "");
        // 原交易微信支付宝的商户单号
        extendInfoMap.put("org_party_order_id", "");
        // 原交易请求流水号
        extendInfoMap.put("org_req_seq_id", "202207099803123123199941");
        // 分账对象
        extendInfoMap.put("acct_split_bunch", get49056c85Ad904b4fB10e9184a2a9ef46());
        // 备注
        // extendInfoMap.put("remark", "");
        // 是否垫资退款
        // extendInfoMap.put("loan_flag", "");
        // 垫资承担者
        // extendInfoMap.put("loan_undertaker", "");
        // 垫资账户类型
        // extendInfoMap.put("loan_acct_type", "");
        // 异步通知地址
        extendInfoMap.put("notify_url", "http://www.baidu.com");
        // 抖音拓展参数集合
        // extendInfoMap.put("dy_data", get5557f4f4Ccc04255820eEe2ef2fae63c());
        // 子单退款信息列表
        // extendInfoMap.put("sub_orders_request", get71c30c76C15b427eB5f138660e74cae2());
        return extendInfoMap;
    }

    private static JSON get8c84d690642f48ce8b4c5b44e6f1441c() {
        JSONObject dto = new JSONObject();
        // 分账金额
        dto.put("div_amt", "0.12");
        // 分账接收方ID
        dto.put("huifu_id", "6666000003100616");
        // 垫资金额
        // dto.put("part_loan_amt", "");

        JSONArray dtoList = new JSONArray();
        dtoList.add(dto);
        return dtoList;
    }

    private static String get49056c85Ad904b4fB10e9184a2a9ef46() {
        JSONObject dto = new JSONObject();
        // 分账明细
        dto.put("acct_infos", get8c84d690642f48ce8b4c5b44e6f1441c());

        return dto.toJSONString();
    }

    private static String get23e26cf0945b48fa956a9cf1d9de0bc2() {
        JSONObject dto = new JSONObject();
        // ip地址
        dto.put("ip_addr", "127.0.0.1");
        // 基站地址
        // dto.put("base_station", "");
        // 纬度
        // dto.put("latitude", "");
        // 经度
        // dto.put("longitude", "");

        return dto.toJSONString();
    }

    private static String get2a00d4edBc624d72A543F7981bbb91a4() {
        JSONObject dto = new JSONObject();
        // 设备类型
        dto.put("device_type", "4");
        // 交易设备IP
        // dto.put("device_ip", "");
        // 交易设备MAC
        // dto.put("device_mac", "");
        // 交易设备GPS
        // dto.put("device_gps", "");
        // 交易设备IMEI
        // dto.put("device_imei", "");
        // 交易设备IMSI
        // dto.put("device_imsi", "");
        // 交易设备ICCID
        // dto.put("device_icc_id", "");
        // 交易设备WIFIMAC
        // dto.put("device_wifi_mac", "");

        return dto.toJSONString();
    }

    private static String get8715a51e6c3f4b4c8220F0c99a839c2e() {
        JSONObject dto = new JSONObject();
        // 省份付款方为对公账户时必填，参见省市地区码；示例值：0013
        // dto.put("province", "test");
        // 地区付款方为对公账户时必填，参见省市地区码；示例值：1301
        // dto.put("area", "test");
        // 银行编号付款方为对公账户时必填，参考：银行编码； 示例值：01040000
        // dto.put("bank_code", "test");
        // 联行号付款方为对公账户时必填，参见：银行支行编码； 示例值：102290026507
        // dto.put("correspondent_code", "test");
        // 付款方账户类型
        // dto.put("card_acct_type", "");

        return dto.toJSONString();
    }

    private static String get5557f4f4Ccc04255820eEe2ef2fae63c() {
        JSONObject dto = new JSONObject();
        // 退款原因
        // dto.put("refund_desc", "");

        return dto.toJSONString();
    }

    private static String get8fc59e80664a4493B9a0796467c8a91a() {
        JSONObject dto = new JSONObject();
        // 分账金额
        // dto.put("div_amt", "test");
        // 分账接收方ID
        // dto.put("huifu_id", "test");

        return dto.toJSONString();
    }

    private static String getE42dd76d256b4a4595b43b74f719c75c() {
        JSONObject dto = new JSONObject();
        // 分账信息列表
        // dto.put("acct_infos", get8fc59e80664a4493B9a0796467c8a91a());

        return dto.toJSONString();
    }

    private static String get71c30c76C15b427eB5f138660e74cae2() {
        JSONObject dto = new JSONObject();
        // 子单请求日期
        // dto.put("sub_req_date", "test");
        // 子单请求流水号
        // dto.put("sub_req_seq_id", "test");
        // 子单商户号
        // dto.put("sub_huifu_id", "test");
        // 子单申请退款金额
        // dto.put("sub_ord_amt", "test");
        // 原子单交易请求日期
        // dto.put("org_sub_req_date", "test");
        // 原子单交易全局流水号
        // dto.put("org_sub_hf_seq_id", "");
        // 原子单交易请求流水号
        // dto.put("org_sub_req_seq_id", "");
        // 分账对象
        // dto.put("acct_split_bunch", getE42dd76d256b4a4595b43b74f719c75c());
        // 子单备注
        // dto.put("sub_remark", "");

        JSONArray dtoList = new JSONArray();
        dtoList.add(dto);
        return dtoList.toJSONString();
    }

}
