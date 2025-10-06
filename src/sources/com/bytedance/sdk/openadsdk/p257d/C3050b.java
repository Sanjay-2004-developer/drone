package com.bytedance.sdk.openadsdk.p257d;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bykv.p106vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.p106vk.openvk.preload.geckox.GeckoHubImp;
import com.bykv.p106vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bykv.p106vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2924j;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* compiled from: GeckoHub.java */
/* renamed from: com.bytedance.sdk.openadsdk.d.b */
/* loaded from: classes2.dex */
public class C3050b {

    /* renamed from: a */
    private static final String[] f12479a = {"gecko-pangle-sg.byteoversea.com"};

    /* compiled from: GeckoHub.java */
    /* renamed from: com.bytedance.sdk.openadsdk.d.b$a */
    private static class a {

        /* renamed from: a */
        private static final C3050b f12482a = new C3050b();
    }

    /* renamed from: a */
    public static C3050b m17628a() {
        return a.f12482a;
    }

    /* renamed from: b */
    public ILoader m17637b() {
        try {
            return GeckoHubImp.inst(C2985o.m16723a()).getGeckoResLoader();
        } catch (Throwable th) {
            C2528l.m13483c("GeckoHub", "getGeckoResLoader error", th);
            return null;
        }
    }

    private C3050b() {
        try {
            GeckoHubImp.inst(C2985o.m16723a());
        } catch (Throwable th) {
            C2528l.m13483c("GeckoHub", "GeckoHubImp init error", th);
        }
    }

    /* renamed from: c */
    private static String m17632c() {
        String[] mo16867aa = C2985o.m16727d().mo16867aa();
        StringBuilder sb = new StringBuilder("GeckoLog:get gecko hosts from settings ");
        sb.append(mo16867aa == null ? 0 : mo16867aa.length);
        C2528l.m13477b("GeckoHub", sb.toString());
        if (mo16867aa == null) {
            mo16867aa = f12479a;
        }
        String str = mo16867aa[new SecureRandom().nextInt(mo16867aa.length)];
        if (TextUtils.isEmpty(str)) {
            SecureRandom secureRandom = new SecureRandom();
            String[] strArr = f12479a;
            str = strArr[secureRandom.nextInt(strArr.length)];
        }
        C2528l.m13477b("GeckoHub", "GeckoLog:random host " + str);
        return str;
    }

    /* renamed from: a */
    public void m17636a(final Map<String, AbstractC2944q> map) {
        try {
            String m15949a = C2924j.m15949a(C2985o.m16723a());
            if (TextUtils.isEmpty(m15949a)) {
                C2528l.m13477b("GeckoHub", "no did so don't preload");
                return;
            }
            Iterator<AbstractC2944q> it = map.values().iterator();
            while (it.hasNext()) {
                C2703c.a.m14253a(it.next());
            }
            GeckoHubImp.setRandomHost(m17632c());
            GeckoHubImp.inst(C2985o.m16723a()).preload(m15949a, new IStatisticMonitor() { // from class: com.bytedance.sdk.openadsdk.d.b.1
                @Override // com.bykv.p106vk.openvk.preload.geckox.statistic.IStatisticMonitor
                public void upload(String str, JSONObject jSONObject) {
                    if ("geckosdk_update_stats".equals(str)) {
                        AbstractC2944q abstractC2944q = (AbstractC2944q) map.get(jSONObject.optString("channel"));
                        if (abstractC2944q != null) {
                            C2703c.a.m14255a(str, jSONObject, abstractC2944q);
                            return;
                        }
                        return;
                    }
                    if ("download_gecko_end".equals(str)) {
                        C3050b.m17631b(map, jSONObject, "");
                    }
                }
            }, map.keySet(), new C3049a());
        } catch (Throwable th) {
            m17631b(map, null, th.toString());
            C2528l.m13483c("GeckoHub", "releaseGeckoResLoader error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m17631b(Map<String, AbstractC2944q> map, JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (jSONObject == null) {
                jSONObject2.put("success", false);
                jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, str);
                jSONObject2.put("code", 1);
                jSONObject = jSONObject2;
            }
            Iterator<AbstractC2944q> it = map.values().iterator();
            while (it.hasNext()) {
                C2703c.a.m14254a(it.next(), jSONObject);
            }
        } catch (Throwable th) {
            C2528l.m13483c("GeckoHub", "upLoadStateEvent error", th);
        }
    }

    /* renamed from: a */
    public void m17635a(ILoader iLoader) {
        if (iLoader != null) {
            try {
                GeckoHubImp.inst(C2985o.m16723a()).releaseGeckoResLoader(iLoader);
            } catch (Throwable th) {
                C2528l.m13483c("GeckoHub", "releaseGeckoResLoader error", th);
            }
        }
    }

    /* renamed from: a */
    public WebResourceResponseModel m17634a(ILoader iLoader, String str, String str2) {
        if (iLoader == null) {
            return null;
        }
        try {
            return GeckoHubImp.inst(C2985o.m16723a()).findResAndMsg(iLoader, str, str2);
        } catch (Throwable th) {
            C2528l.m13483c("GeckoHub", "findRes error", th);
            return null;
        }
    }

    /* renamed from: a */
    public int m17633a(ILoader iLoader, String str) {
        try {
            return GeckoHubImp.inst(C2985o.m16723a()).getResCount(iLoader, str);
        } catch (Throwable th) {
            C2528l.m13483c("GeckoHub", "getResCount error", th);
            return 0;
        }
    }

    /* renamed from: a */
    public static void m17630a(ThreadPoolExecutor threadPoolExecutor) {
        try {
            GeckoHubImp.setThreadPoolExecutor(threadPoolExecutor);
        } catch (Throwable th) {
            C2528l.m13483c("GeckoHub", "setThreadPoolExecutor error", th);
        }
    }
}
