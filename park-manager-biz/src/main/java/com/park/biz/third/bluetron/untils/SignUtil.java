package com.park.biz.third.bluetron.untils;

import com.park.biz.third.bluetron.config.BluetronConfig;
import lombok.RequiredArgsConstructor;
import org.apache.commons.codec.digest.HmacAlgorithms;
import org.apache.commons.codec.digest.HmacUtils;

import java.util.*;

/**
 * @ClassName SignUtil
 * @Description TODO
 * @Author fanxq
 * @Date 2026/4/8 14:49
 * @Version 1.0
 */
public class SignUtil {
    private static final String CARRIAGE_RETURN = "\n";
    private static final String CONTENT_TYPE = "Content-Type";
    private static final String X_MC_PREFIX = "x-mc-";

//    public static void main(String[] args) {
//        BluetronConfig config = new BluetronConfig();
//        config.setAk("9710058d096e36439b5b8be6e11d41b4");
//        config.setSk("f79c6365c13281332c2e2db97904906b");
//        SignUtil a = new SignUtil(config);
//        Map<String, String> headers = new HashMap<>();
//        headers.put("Content-Type", "application/json");
//        List<String> inputsList = Arrays.asList(
//            "system.RemoteCollector.test.system.testTAG0",
//            "system.RemoteCollector.test.system.testTAG1"
//        );
//        Map<String, Object> query = new HashMap<>();
////        query.put("pageIndex", "1");
////        query.put("pageSize", "20");
////        query.put("inputs", inputsList);
//
//        // 注意：uri应为相对路径部分
//        String uri = "/open-api/supos/oodm/v2/template/system/LinkObject/instance/test/attribute/self";
//
//        String url = "/open-api/supos/oodm/v2/attribute/current";
////        a.signHeader(uri, "GET", headers, query);
//        a.signHeader(url, "POST", headers, query);
//
//        System.out.println("Authorization: " + headers.get("Authorization"));
//    }

    public static void signHeader(String uri,
                                  String methodName,
                                  Map<String, String> headerMap,
                                  Map<String, Object> queryMap,
                           BluetronConfig bluetronConfig) {
        StringBuffer sb = buildSignSource(uri, methodName, headerMap, queryMap);
        System.out.println("签名源内容：\n" + sb);

        HmacUtils hmacSha256 = new HmacUtils(HmacAlgorithms.HMAC_SHA_256, bluetronConfig.getSk());
        String signature = hmacSha256.hmacHex(sb.toString());

        String finalSignature = "Sign " + bluetronConfig.getAk() + "-" + signature;
        headerMap.put("Authorization", finalSignature);
    }

    private static StringBuffer buildSignSource(String uri,
                                                String methodName,
                                                Map<String, String> headerMap,
                                                Map<String, Object> queryMap) {
        StringBuffer signStr = new StringBuffer();
        // HTTP Method
        signStr.append(methodName.toUpperCase(Locale.ROOT)).append(CARRIAGE_RETURN);
        // URI
        signStr.append(uri).append(CARRIAGE_RETURN);
        // Content-Type
        signStr.append(getContentType(headerMap)).append(CARRIAGE_RETURN);
        // Query String
        signStr.append(buildCanonicalQuery(queryMap)).append(CARRIAGE_RETURN);
        // Headers
        signStr.append(buildCanonicalHeaders(headerMap)).append(CARRIAGE_RETURN);
        return signStr;
    }

    private static String getContentType(Map<String, String> headers) {
        return headers.entrySet().stream()
            .filter(e -> CONTENT_TYPE.equalsIgnoreCase(e.getKey()))
            .map(Map.Entry::getValue)
            .findFirst()
            .orElse("application/json");
    }

    private static String buildCanonicalQuery(Map<String, Object> queryMap) {
        if (queryMap == null || queryMap.isEmpty()) return "";

        TreeMap<String, Object> sorted = new TreeMap<>();
        queryMap.forEach((k, v) -> sorted.put(k.toLowerCase(Locale.ROOT), v));

        StringBuilder sb = new StringBuilder();
        sorted.forEach((k, v) -> {
            if (sb.length() > 0) sb.append("&");
            sb.append(k).append("=").append(v);
        });
        return sb.toString();
    }

    private static String buildCanonicalHeaders(Map<String, String> headers) {
        TreeMap<String, String> sorted = new TreeMap<>();

        headers.forEach((k, v) -> {
            if (k.toLowerCase(Locale.ROOT).startsWith(X_MC_PREFIX)) {
                String normalizedKey = k.toLowerCase(Locale.ROOT);
                String normalizedValue = (v != null) ? v.trim() : "";
                sorted.put(normalizedKey, normalizedValue);
            }
        });

        StringBuilder sb = new StringBuilder();
        sorted.forEach((k, v) -> {
            if (sb.length() > 0) sb.append(";");
            sb.append(k).append(":").append(v);
        });
        return sb.toString();
    }
}
