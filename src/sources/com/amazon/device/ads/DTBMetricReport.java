package com.amazon.device.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
class DTBMetricReport {
    private static final String ADAPTER_VERSION = "adapter_version";
    private static final String ADSERVER = "mediation";
    private static final String APP_NAME = "app_id";
    private static final String CONNECTION = "connection";
    private static final String LATENCY = "latency";
    private static final String LOG_TAG = "DTBMetricReport";
    private static final String PROJECT = "project";
    private static final String PROJECT_NAME = "aps_mobile";
    private static final String SDK = "sdk";
    private static final String TIME = "time";
    private static final String TYPE = "type";
    private BidWrapper bidWrapper;
    private int latency;
    private JSONObject propertiesMap;
    private String type;

    protected static class BidWrapper {
        String bidId;
        String hostname;

        BidWrapper(String str, String str2) {
            this.bidId = str;
            this.hostname = str2;
        }
    }

    private DTBMetricReport(String str, BidWrapper bidWrapper, int i2) {
        this.bidWrapper = bidWrapper;
        this.latency = i2;
        setStandardProperties(str);
    }

    private DTBMetricReport(String str, BidWrapper bidWrapper) {
        this.latency = -1;
        this.bidWrapper = bidWrapper;
        setStandardProperties(str);
    }

    private DTBMetricReport(String str, Map<String, Object> map) {
        this.latency = -1;
        setStandardProperties(str);
        addExtraProperties(map);
    }

    private DTBMetricReport(String str, Map<String, Object> map, BidWrapper bidWrapper) {
        this(str, map);
        this.bidWrapper = bidWrapper;
    }

    String getBidId() {
        BidWrapper bidWrapper = this.bidWrapper;
        if (bidWrapper == null) {
            return null;
        }
        return bidWrapper.bidId;
    }

    String getHostname() {
        BidWrapper bidWrapper = this.bidWrapper;
        if (bidWrapper == null) {
            return null;
        }
        return bidWrapper.hostname;
    }

    static BidWrapper addBid(String str, String str2) {
        return new BidWrapper(str, str2);
    }

    private void addExtraProperties(Map<String, Object> map) {
        try {
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                if (obj instanceof String) {
                    this.propertiesMap.put(str, obj);
                } else if (obj instanceof Integer) {
                    this.propertiesMap.put(str, obj);
                } else if (obj instanceof Long) {
                    this.propertiesMap.put(str, obj);
                } else if (obj instanceof Boolean) {
                    this.propertiesMap.put(str, obj);
                }
            }
        } catch (JSONException e2) {
            DtbLog.error(LOG_TAG, "Invalid JSON conversion:" + e2.getMessage());
        }
    }

    static DTBMetricReport reportWithBidTypeLatency(BidWrapper bidWrapper, String str, int i2) {
        return new DTBMetricReport(str, bidWrapper, i2);
    }

    static DTBMetricReport reportWithBidIdAndType(BidWrapper bidWrapper, String str) {
        return new DTBMetricReport(str, bidWrapper);
    }

    static DTBMetricReport reportWithTypeAndExtraProperties(String str, Map<String, Object> map) {
        return new DTBMetricReport(str, map);
    }

    static DTBMetricReport reportWithTypeAndExtraProperties(String str, Map<String, Object> map, BidWrapper bidWrapper) {
        return new DTBMetricReport(str, map, bidWrapper);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076 A[Catch: JSONException -> 0x00c0, TRY_ENTER, TryCatch #3 {JSONException -> 0x00c0, blocks: (B:3:0x000b, B:5:0x0031, B:6:0x0038, B:9:0x003c, B:11:0x0044, B:13:0x0053, B:17:0x0076, B:18:0x007d, B:21:0x009c, B:23:0x00a5, B:24:0x00ac, B:28:0x008f, B:34:0x0058, B:36:0x006f), top: B:2:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a5 A[Catch: JSONException -> 0x00c0, TryCatch #3 {JSONException -> 0x00c0, blocks: (B:3:0x000b, B:5:0x0031, B:6:0x0038, B:9:0x003c, B:11:0x0044, B:13:0x0053, B:17:0x0076, B:18:0x007d, B:21:0x009c, B:23:0x00a5, B:24:0x00ac, B:28:0x008f, B:34:0x0058, B:36:0x006f), top: B:2:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008f A[Catch: JSONException -> 0x00c0, TryCatch #3 {JSONException -> 0x00c0, blocks: (B:3:0x000b, B:5:0x0031, B:6:0x0038, B:9:0x003c, B:11:0x0044, B:13:0x0053, B:17:0x0076, B:18:0x007d, B:21:0x009c, B:23:0x00a5, B:24:0x00ac, B:28:0x008f, B:34:0x0058, B:36:0x006f), top: B:2:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void setStandardProperties(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "getVersion"
            r5.type = r6
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            r5.propertiesMap = r1
            java.lang.String r2 = "type"
            r1.put(r2, r6)     // Catch: org.json.JSONException -> Lc0
            org.json.JSONObject r6 = r5.propertiesMap     // Catch: org.json.JSONException -> Lc0
            java.lang.String r1 = "sdk"
            java.lang.String r2 = "9.8.4"
            r6.put(r1, r2)     // Catch: org.json.JSONException -> Lc0
            org.json.JSONObject r6 = r5.propertiesMap     // Catch: org.json.JSONException -> Lc0
            java.lang.String r1 = "app_id"
            java.lang.String r2 = com.amazon.device.ads.AdRegistration.getAppKey()     // Catch: org.json.JSONException -> Lc0
            r6.put(r1, r2)     // Catch: org.json.JSONException -> Lc0
            org.json.JSONObject r6 = r5.propertiesMap     // Catch: org.json.JSONException -> Lc0
            java.lang.String r1 = "project"
            java.lang.String r2 = "aps_mobile"
            r6.put(r1, r2)     // Catch: org.json.JSONException -> Lc0
            int r6 = r5.latency     // Catch: org.json.JSONException -> Lc0
            if (r6 <= 0) goto L38
            org.json.JSONObject r1 = r5.propertiesMap     // Catch: org.json.JSONException -> Lc0
            java.lang.String r2 = "latency"
            r1.put(r2, r6)     // Catch: org.json.JSONException -> Lc0
        L38:
            r6 = 0
            java.lang.Class[] r6 = new java.lang.Class[r6]     // Catch: org.json.JSONException -> Lc0
            r1 = 0
            java.lang.String r2 = "com.amazon.admob_adapter.APSAdMobAdapter"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch: java.lang.Exception -> L57 org.json.JSONException -> Lc0
            java.lang.String r3 = "admob"
            java.lang.reflect.Method r2 = r2.getMethod(r0, r6)     // Catch: java.lang.Exception -> L58 org.json.JSONException -> Lc0
            r4 = r1
            java.lang.Object[] r4 = (java.lang.Object[]) r4     // Catch: java.lang.Exception -> L58 org.json.JSONException -> Lc0
            java.lang.Object r2 = r2.invoke(r1, r1)     // Catch: java.lang.Exception -> L58 org.json.JSONException -> Lc0
            boolean r4 = r2 instanceof java.lang.String     // Catch: java.lang.Exception -> L58 org.json.JSONException -> Lc0
            if (r4 == 0) goto L74
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L58 org.json.JSONException -> Lc0
            r1 = r2
            goto L74
        L57:
            r3 = r1
        L58:
            java.lang.String r2 = "com.amazon.mopub_adapter.APSMopubAdapter"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch: java.lang.Exception -> L73 org.json.JSONException -> Lc0
            java.lang.String r3 = "mopub"
            java.lang.reflect.Method r6 = r2.getMethod(r0, r6)     // Catch: java.lang.Exception -> L73 org.json.JSONException -> Lc0
            r0 = r1
            java.lang.Object[] r0 = (java.lang.Object[]) r0     // Catch: java.lang.Exception -> L73 org.json.JSONException -> Lc0
            java.lang.Object r6 = r6.invoke(r1, r1)     // Catch: java.lang.Exception -> L73 org.json.JSONException -> Lc0
            boolean r0 = r6 instanceof java.lang.String     // Catch: java.lang.Exception -> L73 org.json.JSONException -> Lc0
            if (r0 == 0) goto L74
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L73 org.json.JSONException -> Lc0
            r1 = r6
            goto L74
        L73:
        L74:
            if (r3 == 0) goto L7d
            org.json.JSONObject r6 = r5.propertiesMap     // Catch: org.json.JSONException -> Lc0
            java.lang.String r0 = "mediation"
            r6.put(r0, r3)     // Catch: org.json.JSONException -> Lc0
        L7d:
            com.amazon.device.ads.DtbDeviceData.getDeviceDataInstance()     // Catch: org.json.JSONException -> Lc0
            java.lang.String r6 = com.amazon.device.ads.DtbDeviceData.getConnectionType()     // Catch: org.json.JSONException -> Lc0
            java.lang.String r0 = "Wifi"
            boolean r0 = r6.equals(r0)     // Catch: org.json.JSONException -> Lc0
            if (r0 == 0) goto L8f
            java.lang.String r6 = "wifi"
            goto L9c
        L8f:
            java.lang.String r0 = "0"
            boolean r6 = r6.equals(r0)     // Catch: org.json.JSONException -> Lc0
            if (r6 == 0) goto L9a
            java.lang.String r6 = "unknown"
            goto L9c
        L9a:
            java.lang.String r6 = "cellular"
        L9c:
            org.json.JSONObject r0 = r5.propertiesMap     // Catch: org.json.JSONException -> Lc0
            java.lang.String r2 = "connection"
            r0.put(r2, r6)     // Catch: org.json.JSONException -> Lc0
            if (r1 == 0) goto Lac
            org.json.JSONObject r6 = r5.propertiesMap     // Catch: org.json.JSONException -> Lc0
            java.lang.String r0 = "adapter_version"
            r6.put(r0, r1)     // Catch: org.json.JSONException -> Lc0
        Lac:
            org.json.JSONObject r6 = r5.propertiesMap     // Catch: org.json.JSONException -> Lc0
            java.lang.String r0 = "time"
            java.util.Date r1 = new java.util.Date     // Catch: org.json.JSONException -> Lc0
            r1.<init>()     // Catch: org.json.JSONException -> Lc0
            long r1 = r1.getTime()     // Catch: org.json.JSONException -> Lc0
            r3 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 / r3
            r6.put(r0, r1)     // Catch: org.json.JSONException -> Lc0
            goto Ld8
        Lc0:
            r6 = move-exception
            java.lang.String r0 = com.amazon.device.ads.DTBMetricReport.LOG_TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "JSON conversion error:"
            r1.<init>(r2)
            java.lang.String r6 = r6.getMessage()
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            com.amazon.device.ads.DtbLog.warn(r0, r6)
        Ld8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazon.device.ads.DTBMetricReport.setStandardProperties(java.lang.String):void");
    }

    String getType() {
        return this.type;
    }

    String toEncodedString() throws UnsupportedEncodingException {
        return URLEncoder.encode(this.propertiesMap.toString(), C7963C.UTF8_NAME);
    }

    public String toString() {
        return this.propertiesMap.toString();
    }
}
