package com.unad.sdk;

import android.content.Context;
import android.os.Build;
import android.util.Base64;
import com.aliyun.sls.android.producer.Log;
import com.aliyun.sls.android.producer.LogProducerCallback;
import com.aliyun.sls.android.producer.LogProducerClient;
import com.aliyun.sls.android.producer.LogProducerConfig;
import com.amazon.device.ads.AdRegistration;
import com.applovin.sdk.AppLovinSdk;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.google.android.gms.ads.MobileAds;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.sdk.constants.C7198a;
import com.unad.sdk.dto.AlyLogDTO;
import com.unad.sdk.util.ClassUtils;
import com.unad.sdk.util.IPSharedPreferencesUtil;
import sg.bigo.ads.BigoAdSdk;

/* compiled from: AlyLogs.java */
/* renamed from: com.unad.sdk.b */
/* loaded from: classes4.dex */
public class C8703b {

    /* renamed from: c */
    private static C8703b f24984c;

    /* renamed from: a */
    private LogProducerConfig f24985a;

    /* renamed from: b */
    private LogProducerClient f24986b;

    /* compiled from: AlyLogs.java */
    /* renamed from: com.unad.sdk.b$a */
    class a implements LogProducerCallback {
        a(C8703b c8703b) {
        }

        @Override // com.aliyun.sls.android.producer.LogProducerCallback
        public void onCall(int i2, String str, String str2, int i3, int i4) {
        }
    }

    private C8703b() {
    }

    /* renamed from: a */
    public static C8703b m29192a() {
        if (f24984c == null) {
            f24984c = new C8703b();
        }
        return f24984c;
    }

    /* renamed from: b */
    private void m29195b(AlyLogDTO alyLogDTO, Context context) {
        try {
            if (UNAD.isOpenLogsBoolean) {
                Log m29191a = m29191a(alyLogDTO, context);
                LogProducerClient logProducerClient = this.f24986b;
                if (logProducerClient != null) {
                    logProducerClient.addLog(m29191a, 1);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: c */
    private void m29196c(AlyLogDTO alyLogDTO, Context context) {
        try {
            Log m29191a = m29191a(alyLogDTO, context);
            LogProducerClient logProducerClient = this.f24986b;
            if (logProducerClient != null) {
                logProducerClient.addLog(m29191a, 1);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: d */
    protected void m29205d(Context context, String str, String str2, String str3) {
        C8703b m29192a = m29192a();
        AlyLogDTO m29197a = m29192a.m29197a(context, str3, str);
        m29197a.setReal_request_valid("1");
        m29197a.setShow_ad(str2);
        m29192a.m29195b(m29197a, context);
    }

    /* renamed from: e */
    protected void m29206e(Context context, String str, String str2, String str3) {
        C8703b m29192a = m29192a();
        AlyLogDTO m29197a = m29192a.m29197a(context, str3, str);
        m29197a.setReal_request("1");
        m29197a.setShow_ad(str2);
        m29192a.m29195b(m29197a, context);
    }

    /* renamed from: f */
    protected void m29207f(Context context, String str, String str2, String str3) {
        C8703b m29192a = m29192a();
        AlyLogDTO m29197a = m29192a.m29197a(context, str3, str);
        m29197a.setReal_reward("1");
        m29197a.setShow_ad(str2);
        m29192a.m29195b(m29197a, context);
    }

    /* renamed from: g */
    protected void m29208g(Context context, String str, String str2, String str3) {
        C8703b m29192a = m29192a();
        AlyLogDTO m29197a = m29192a.m29197a(context, str3, str);
        m29197a.setReal_show("1");
        m29197a.setShow_ad(str2);
        m29192a.m29195b(m29197a, context);
    }

    /* renamed from: h */
    protected void m29209h(Context context, String str, String str2, String str3) {
        C8703b m29192a = m29192a();
        AlyLogDTO m29197a = m29192a.m29197a(context, str3, str);
        m29197a.setQuantity_request("1");
        m29197a.setReal_request("1");
        m29197a.setShow_ad(str2);
        m29192a.m29195b(m29197a, context);
    }

    /* renamed from: i */
    protected void m29210i(Context context, String str, String str2, String str3) {
        C8703b m29192a = m29192a();
        AlyLogDTO m29197a = m29192a.m29197a(context, str3, str);
        m29197a.setQuantity_reward("1");
        m29197a.setReal_reward("1");
        m29197a.setShow_ad(str2);
        m29192a.m29195b(m29197a, context);
    }

    /* renamed from: j */
    protected void m29211j(Context context, String str, String str2, String str3) {
        C8703b m29192a = m29192a();
        AlyLogDTO m29197a = m29192a.m29197a(context, str3, str);
        m29197a.setQuantity_show("1");
        m29197a.setReal_show("1");
        m29197a.setShow_ad(str2);
        m29192a.m29195b(m29197a, context);
    }

    /* renamed from: a */
    protected void m29199a(Context context, String str) {
        try {
            LogProducerConfig logProducerConfig = new LogProducerConfig("https://cn-guangzhou.log.aliyuncs.com", "adgotest", "adgotest", new String(Base64.decode("QURMVEFJNXRKRFh2czZNc1I5aEVEVlZ4MkZHTw==", 0)).replace("AD", "").replace("GO", ""), new String(Base64.decode("QURuSjQ2a0dsaXhjSzM2cFI3Um5mSjZ3dzBEVndzU3BHTw==", 0)).replace("AD", "").replace("GO", ""));
            this.f24985a = logProducerConfig;
            logProducerConfig.setConnectTimeoutSec(20);
            this.f24985a.setSendTimeoutSec(20);
            this.f24985a.setPersistent(1);
            this.f24985a.setPersistentFilePath(context.getFilesDir() + "/" + str + "unadGWlog.dat");
            this.f24985a.setPersistentForceFlush(1);
            this.f24985a.setPersistentMaxFileCount(10);
            this.f24985a.setPersistentMaxFileSize(5242880);
            this.f24985a.setPersistentMaxLogCount(65536);
            this.f24986b = new LogProducerClient(this.f24985a, new a(this));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: c */
    protected void m29204c(Context context, String str, String str2, String str3) {
        C8703b m29192a = m29192a();
        AlyLogDTO m29197a = m29192a.m29197a(context, str3, str);
        m29197a.setReal_click("1");
        m29197a.setShow_ad(str2);
        m29192a.m29195b(m29197a, context);
    }

    /* renamed from: b */
    private String m29194b() {
        String str;
        String str2;
        String str3;
        String str4;
        try {
            if (ClassUtils.m29223a("com.google.android.gms.ads.MobileAds")) {
                str = "google:" + MobileAds.getVersion() + ",";
            } else {
                str = "google:0,";
            }
            if (ClassUtils.m29223a("com.bytedance.sdk.openadsdk.api.init.PAGSdk")) {
                str2 = str + "pangle:" + PAGSdk.getSDKVersion() + ",";
            } else {
                str2 = str + "pangle:0,";
            }
            if (ClassUtils.m29223a("sg.bigo.ads.BigoAdSdk")) {
                str3 = str2 + "bigo:" + BigoAdSdk.getSDKVersionName() + ",";
            } else {
                str3 = str2 + "bigo:0,";
            }
            if (ClassUtils.m29223a("com.applovin.sdk.AppLovinSdk")) {
                str4 = str3 + "max:" + AppLovinSdk.VERSION + ",";
            } else {
                str4 = str3 + "max:0,";
            }
            if (ClassUtils.m29223a("com.amazon.device.ads.AdRegistration")) {
                return str4 + "amazon:" + AdRegistration.getVersion() + ",";
            }
            return str4 + "amazon:0,";
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: a */
    protected AlyLogDTO m29197a(Context context, String str, String str2) {
        AlyLogDTO alyLogDTO = new AlyLogDTO();
        alyLogDTO.setSdk_version(UNAD.VERSION);
        alyLogDTO.setApp_version(C8704c.m29213b(context));
        alyLogDTO.setClient_id(C8704c.m29212a(context));
        alyLogDTO.setService_id(UNAD.serviceId);
        alyLogDTO.setAd_type(str);
        alyLogDTO.setApp_id(UNAD.APPID);
        alyLogDTO.setSpace_id(str2);
        return alyLogDTO;
    }

    /* renamed from: a */
    private Log m29191a(AlyLogDTO alyLogDTO, Context context) {
        Log log = new Log();
        log.putContent("sdk_version", alyLogDTO.getSdk_version());
        log.putContent("app_version", alyLogDTO.getApp_version());
        log.putContent(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, (context.getResources().getConfiguration().locale.getCountry() + "").toUpperCase());
        if (alyLogDTO.getClient_id() != null) {
            log.putContent("client_id", alyLogDTO.getClient_id());
        }
        if (alyLogDTO.getService_id() != null && alyLogDTO.getService_id().length() > 0) {
            log.putContent("service_id", alyLogDTO.getService_id());
        }
        if (alyLogDTO.getApp_id() != null) {
            log.putContent("app_id", alyLogDTO.getApp_id());
        }
        log.putContent("space_id", alyLogDTO.getSpace_id());
        log.putContent("adtime", alyLogDTO.getAdtime());
        if (alyLogDTO.getQuantity_request() != null) {
            log.putContent("quantity_request", alyLogDTO.getQuantity_request() + "");
        }
        if (alyLogDTO.getReal_request() != null) {
            log.putContent("real_request", alyLogDTO.getReal_request() + "");
        }
        if (alyLogDTO.getQuantity_request_valid() != null) {
            log.putContent("quantity_request_valid", alyLogDTO.getQuantity_request_valid() + "");
        }
        if (alyLogDTO.getQuantity_show() != null) {
            log.putContent("quantity_show", alyLogDTO.getQuantity_show() + "");
        }
        if (alyLogDTO.getQuantity_click() != null) {
            log.putContent("quantity_click", alyLogDTO.getQuantity_click() + "");
        }
        if (alyLogDTO.getReal_request_valid() != null) {
            log.putContent("real_request_valid", alyLogDTO.getReal_request_valid() + "");
        }
        if (alyLogDTO.getReal_show() != null) {
            log.putContent("real_show", alyLogDTO.getReal_show() + "");
        }
        if (alyLogDTO.getReal_click() != null) {
            log.putContent("real_click", alyLogDTO.getReal_click() + "");
        }
        if (alyLogDTO.getDevice() != null) {
            log.putContent(C7198a.h.f17559G, alyLogDTO.getDevice());
        }
        if (alyLogDTO.getAd_type() != null) {
            log.putContent("ad_type", alyLogDTO.getAd_type());
        }
        if (alyLogDTO.getShow_ad() != null) {
            log.putContent("show_ad", alyLogDTO.getShow_ad() + "");
        }
        if (alyLogDTO.getQuantity_reward() != null) {
            log.putContent("quantity_reward", alyLogDTO.getQuantity_reward() + "");
        }
        if (alyLogDTO.getReal_reward() != null) {
            log.putContent("real_reward", alyLogDTO.getReal_reward() + "");
        }
        if (alyLogDTO.getRequest_error() != null) {
            log.putContent("request_error", alyLogDTO.getRequest_error() + ("##" + Build.VERSION.RELEASE + " " + Build.MODEL + " " + Build.BRAND));
        }
        return log;
    }

    /* renamed from: b */
    protected void m29202b(Context context, String str) {
        try {
            C8703b m29192a = m29192a();
            AlyLogDTO m29197a = m29192a.m29197a(context, "0", null);
            m29197a.setQuantity_request("1");
            m29197a.setQuantity_request_valid("0");
            m29197a.setRequest_error(str + m29194b());
            m29192a.m29196c(m29197a, context);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    protected void m29203b(Context context, String str, String str2, String str3) {
        C8703b m29192a = m29192a();
        AlyLogDTO m29197a = m29192a.m29197a(context, str3, str);
        m29197a.setQuantity_request_valid("1");
        m29197a.setReal_request_valid("1");
        m29197a.setShow_ad(str2);
        m29192a.m29195b(m29197a, context);
    }

    /* renamed from: a */
    private boolean m29193a(String str) {
        return str == null || str.trim().length() == 0;
    }

    /* renamed from: a */
    protected void m29201a(Context context, String str, String str2, String str3, String str4) {
        if (context == null || m29193a(str2)) {
            return;
        }
        AlyLogDTO m29197a = m29197a(context, str3, str);
        m29197a.setShow_ad(str4);
        m29197a.setRequest_error(str2);
        m29195b(m29197a, context);
        new IPSharedPreferencesUtil(context).m29226a(IPSharedPreferencesUtil.f25004d, "");
    }

    /* renamed from: a */
    protected void m29198a(Context context) {
        try {
            C8703b m29192a = m29192a();
            AlyLogDTO m29197a = m29192a.m29197a(context, "0", null);
            m29197a.setQuantity_request("1");
            m29197a.setQuantity_request_valid("1");
            m29197a.setRequest_error(m29194b());
            m29192a.m29196c(m29197a, context);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    protected void m29200a(Context context, String str, String str2, String str3) {
        C8703b m29192a = m29192a();
        AlyLogDTO m29197a = m29192a.m29197a(context, str3, str);
        m29197a.setQuantity_click("1");
        m29197a.setReal_click("1");
        m29197a.setShow_ad(str2);
        m29192a.m29195b(m29197a, context);
    }
}
