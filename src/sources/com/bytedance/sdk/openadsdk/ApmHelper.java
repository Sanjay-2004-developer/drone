package com.bytedance.sdk.openadsdk;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import com.apm.insight.AttachUserData;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.MonitorCrash;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2517a;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2924j;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.C2729g;
import com.bytedance.sdk.openadsdk.p221b.p223b.InterfaceC2700a;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3167b;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ApmHelper {

    /* renamed from: a */
    private static boolean f8833a = false;

    /* renamed from: b */
    private static String f8834b = null;

    /* renamed from: c */
    private static boolean f8835c = false;

    /* renamed from: d */
    private static boolean f8836d = false;

    /* renamed from: e */
    private static InterfaceC2554b f8837e;

    /* renamed from: f */
    private static C2553a f8838f;

    /* renamed from: com.bytedance.sdk.openadsdk.ApmHelper$b */
    private interface InterfaceC2554b {
        /* renamed from: a */
        void mo13661a(String str, String str2, Throwable th);
    }

    public static void initApm(final Context context, final InitConfig initConfig) {
        C3162aa.m18251a(new AbstractRunnableC2513h("init-apm") { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1
            @Override // java.lang.Runnable
            public void run() {
                if (ApmHelper.f8833a) {
                    return;
                }
                InterfaceC2994e m16727d = C2985o.m16727d();
                boolean unused = ApmHelper.f8835c = m16727d.mo16850R();
                if (!ApmHelper.f8835c || TextUtils.isEmpty(m16727d.mo16841I())) {
                    return;
                }
                String unused2 = ApmHelper.f8834b = initConfig.getAppId();
                String[] strArr = {"com.bytedance.sdk.component", "com.bytedance.sdk.mediation", BuildConfig.LIBRARY_PACKAGE_NAME, "com.com.bytedance.overseas.sdk", "com.pgl.ssdk.ces", "com.bykv.vk", "com.iab.omid.library.bytedance2"};
                String m15949a = C2924j.m15949a(context);
                String mo16841I = m16727d.mo16841I();
                try {
                    final MonitorCrash initSDK = MonitorCrash.initSDK(context, "10000001", 5603L, BuildConfig.VERSION_NAME, strArr);
                    initSDK.setCustomDataCallback(new AttachUserData() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.1
                        @Override // com.apm.insight.AttachUserData
                        public Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                            Map<? extends String, ? extends String> m13659i = ApmHelper.m13659i();
                            if (m13659i.containsKey("render_type")) {
                                initSDK.addTags("render_type", m13659i.get("render_type"));
                            } else {
                                initSDK.addTags("render_type", "-2");
                            }
                            return m13659i;
                        }
                    });
                    if (m16727d.mo16873ag()) {
                        initSDK.config().setSoList(new String[]{"libnms.so", "libtobEmbedPagEncrypt.so"});
                    }
                    initSDK.config().setDeviceId(m15949a);
                    initSDK.setReportUrl(mo16841I);
                    initSDK.addTags("host_appid", ApmHelper.f8834b);
                    initSDK.addTags("sdk_version", BuildConfig.VERSION_NAME);
                    initSDK.config().setChannel(ApmHelper.m13660j());
                    InterfaceC2554b unused3 = ApmHelper.f8837e = new InterfaceC2554b() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.2
                        @Override // com.bytedance.sdk.openadsdk.ApmHelper.InterfaceC2554b
                        /* renamed from: a */
                        public void mo13661a(String str, String str2, Throwable th) {
                            initSDK.reportCustomErr(str, str2, th);
                        }
                    };
                    boolean unused4 = ApmHelper.f8833a = true;
                    ApmHelper.m13651c(m15949a, mo16841I);
                    initSDK.registerCrashCallback(new ICrashCallback() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.3
                        @Override // com.apm.insight.ICrashCallback
                        public void onCrash(CrashType crashType, String str, Thread thread) {
                            if (!ApmHelper.f8836d) {
                                ApmHelper.m13654d(crashType.getName());
                            }
                            boolean unused5 = ApmHelper.f8836d = true;
                        }
                    }, CrashType.ALL);
                    C2553a c2553a = ApmHelper.f8838f;
                    C2553a unused5 = ApmHelper.f8838f = null;
                    if (c2553a != null) {
                        ApmHelper.f8837e.mo13661a(c2553a.f8848a, c2553a.f8849b, c2553a.f8850c);
                    }
                } catch (Throwable unused6) {
                    C2528l.m13486d("ApmHelper", "init Apm fail or not include Apm module");
                    boolean unused7 = ApmHelper.f8833a = false;
                }
            }
        });
    }

    public static void reportCustomError(String str, String str2, Throwable th) {
        InterfaceC2554b interfaceC2554b = f8837e;
        if (interfaceC2554b != null) {
            interfaceC2554b.mo13661a(str, str2, th);
        } else {
            f8838f = new C2553a(str, str2, th);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ApmHelper$a */
    private static class C2553a {

        /* renamed from: a */
        public final String f8848a;

        /* renamed from: b */
        public final String f8849b;

        /* renamed from: c */
        public final Throwable f8850c;

        public C2553a(String str, String str2, Throwable th) {
            this.f8848a = str;
            this.f8849b = str2;
            this.f8850c = th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static Map<String, String> m13659i() {
        HashMap hashMap = new HashMap();
        AbstractC2944q m18407a = C3167b.m18407a();
        if (m18407a != null) {
            hashMap.put("adType", String.valueOf(m18407a.mo16294aT()));
            hashMap.put("aid", String.valueOf(m18407a.mo16295aU()));
            hashMap.put(BidResponsedEx.KEY_CID, m18407a.mo16250Y());
            hashMap.put("reqId", m18407a.mo16336bc());
            hashMap.put("rit", m18407a.mo16426x("-1"));
            int mo16425x = m18407a.mo16425x();
            if (m18407a.mo16416u() != 2) {
                mo16425x = -1;
            }
            hashMap.put("render_type", String.valueOf(mo16425x));
        }
        return hashMap;
    }

    /* renamed from: b */
    private static void m13646b(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        C2985o.m16726c().mo16738a(m13650c(str), DtbConstants.HTTPS + str2 + "/monitor/collect/c/session?version_code=5603&device_platform=android&aid=10000001");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m13651c(String str, String str2) {
        m13646b(str, str2);
    }

    public static void reportPvFromBackGround() {
        if (f8835c) {
            m13646b(C2924j.m15949a(C2985o.m16723a()), C2985o.m16727d().mo16841I());
        }
    }

    /* renamed from: c */
    private static JSONObject m13650c(String str) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject3.put("host_app_id", f8834b);
            jSONObject2.putOpt("custom", jSONObject3);
            jSONObject2.put("os", "Android");
            jSONObject2.put("os_version", Build.VERSION.RELEASE);
            jSONObject2.put("device_model", Build.MODEL);
            jSONObject2.put("device_brand", Build.BRAND);
            jSONObject2.put("sdk_version_name", "0.0.5");
            jSONObject2.put("channel", m13660j());
            jSONObject2.put("aid", "10000001");
            jSONObject2.put("update_version_code", BuildConfig.VERSION_CODE);
            jSONObject2.put("bd_did", str);
            jSONObject.putOpt("header", jSONObject2);
            jSONObject.putOpt("local_time", Long.valueOf(System.currentTimeMillis()));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(new JSONObject().put("local_time_ms", System.currentTimeMillis()));
            jSONObject.putOpt("launch", jSONArray);
        } catch (JSONException e2) {
            C2528l.m13490e("ApmHelper", e2.getMessage());
        }
        return jSONObject;
    }

    public static boolean isIsInit() {
        return f8833a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m13654d(final String str) {
        final AbstractC2944q m18407a = C3167b.m18407a();
        if (m18407a != null) {
            String m18276a = C3164ac.m18276a(m18407a);
            if (TextUtils.isEmpty(m18276a)) {
                return;
            }
            C2703c.m14203a(System.currentTimeMillis(), m18407a, m18276a, "sdk_crash_info", new JSONObject(), (C2729g) null, new InterfaceC2700a() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.2
                @Override // com.bytedance.sdk.openadsdk.p221b.p223b.InterfaceC2700a
                /* renamed from: a */
                public void mo13662a(JSONObject jSONObject) throws JSONException {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("type", str);
                    jSONObject2.put("material", C2517a.m13426a(m18407a.mo16315ao()).toString());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public static String m13660j() {
        InterfaceC2994e m16727d = C2985o.m16727d();
        return m16727d != null ? m16727d.mo16900l() ? "support_mem_dynamic_1" : "support_mem_dynamic_0" : "release";
    }
}
