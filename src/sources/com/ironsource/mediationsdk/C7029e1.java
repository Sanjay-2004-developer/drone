package com.ironsource.mediationsdk;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import com.ironsource.environment.C6889c;
import com.ironsource.environment.C6905n;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.StringUtils;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.services.C7300a;
import com.ironsource.services.C7304e;
import com.ironsource.services.InterfaceC7303d;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.e1 */
/* loaded from: classes3.dex */
class C7029e1 {

    /* renamed from: c */
    private static C7029e1 f15656c;

    /* renamed from: b */
    private final InterfaceC7303d f15658b = C7304e.m23953e().mo23948b();

    /* renamed from: a */
    private JSONObject f15657a = new JSONObject();

    /* renamed from: com.ironsource.mediationsdk.e1$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C7029e1 c7029e1 = C7029e1.this;
                c7029e1.m21393a(c7029e1.m21395c());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private C7029e1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m21393a(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            m21398a(next, jSONObject.opt(next));
        }
    }

    /* renamed from: b */
    private void m21394b() {
        m21393a(m21400e());
        m21393a(m21399d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public JSONObject m21395c() {
        String str;
        JSONObject jSONObject = new JSONObject();
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        if (applicationContext != null) {
            try {
                String m23890N = C7300a.m23890N(applicationContext);
                String m23891O = C7300a.m23891O(applicationContext);
                if (TextUtils.isEmpty(m23890N)) {
                    m23890N = C7300a.m23946z(applicationContext);
                    str = !TextUtils.isEmpty(m23890N) ? IronSourceConstants.TYPE_UUID : "";
                } else {
                    str = IronSourceConstants.TYPE_GAID;
                }
                if (!TextUtils.isEmpty(m23890N)) {
                    jSONObject.put(C6905n.f14815b, m23890N);
                    jSONObject.put(C6905n.f14766D, str);
                }
                if (!TextUtils.isEmpty(m23891O)) {
                    jSONObject.put(C6905n.f14768E, Boolean.parseBoolean(m23891O));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return jSONObject;
    }

    /* renamed from: f */
    public static synchronized C7029e1 m21396f() {
        C7029e1 c7029e1;
        synchronized (C7029e1.class) {
            if (f15656c == null) {
                f15656c = new C7029e1();
            }
            c7029e1 = f15656c;
        }
        return c7029e1;
    }

    /* renamed from: a */
    void m21397a() {
        try {
            new Thread(new a()).start();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    synchronized void m21398a(String str, Object obj) {
        try {
            this.f15657a.put(str, obj);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: d */
    JSONObject m21399d() {
        JSONObject jSONObject = new JSONObject();
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        int m23934q = C7300a.m23934q();
        int m23932p = C7300a.m23932p();
        float m23914g = C7300a.m23914g();
        if (applicationContext != null) {
            try {
                ConcurrentHashMap<String, List<String>> m21237c = C6996d.m21220b().m21237c();
                m21237c.putAll(C7049h0.m21734b().m21739c());
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, List<String>> entry : m21237c.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                Boolean m21675j = C7044g0.m21602o().m21675j();
                if (m21675j != null) {
                    jSONObject.put("consent", m21675j.booleanValue());
                }
                String m23892P = C7300a.m23892P(applicationContext);
                if (!TextUtils.isEmpty(m23892P)) {
                    jSONObject.put("asid", m23892P);
                }
                jSONObject.put(C6905n.f14827f, IronSourceUtils.getConnectionType(applicationContext));
                jSONObject.put(C6905n.f14802V, C7300a.m23878B(applicationContext));
                jSONObject.put(C6905n.f14884y, C7300a.m23939s());
                jSONObject.put("bat", C7300a.m23917h(applicationContext));
                jSONObject.put(C6905n.f14887z, C7300a.m23910e());
                jSONObject.put(C6905n.f14762B, jSONObject2);
                jSONObject.put(C6905n.f14839j, new Date().getTime());
                jSONObject.put(C6905n.f14830g, m23934q);
                jSONObject.put(C6905n.f14833h, m23932p);
                jSONObject.put(C6905n.f14784M, String.valueOf(m23914g));
                jSONObject.put(C6905n.f14845l, this.f15658b.mo23949a(IronSource.AD_UNIT.INTERSTITIAL));
                jSONObject.put(C6905n.f14842k, this.f15658b.mo23949a(IronSource.AD_UNIT.REWARDED_VIDEO));
                jSONObject.put(C6905n.f14772G, C7300a.m23912f());
            } catch (JSONException e2) {
                IronLog.INTERNAL.error("got the following error " + e2.getMessage());
                e2.printStackTrace();
            }
        }
        return jSONObject;
    }

    /* renamed from: e */
    JSONObject m21400e() {
        JSONObject jSONObject = new JSONObject();
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        if (applicationContext != null) {
            try {
                String language = applicationContext.getResources().getConfiguration().locale.getLanguage();
                if (!TextUtils.isEmpty(language)) {
                    jSONObject.put(C6905n.f14760A, StringUtils.toUpperCase(language));
                }
                String pluginType = ConfigFile.getConfigFile().getPluginType();
                if (!TextUtils.isEmpty(pluginType)) {
                    jSONObject.put(C6905n.f14851n, pluginType);
                }
                String m23904c = C7300a.m23904c();
                if (m23904c != null) {
                    jSONObject.put(C6905n.f14857p, m23904c);
                    jSONObject.put(C6905n.f14854o, m23904c.replaceAll("[^0-9/.]", ""));
                }
                String m23913f = C7300a.m23913f(applicationContext);
                if (m23913f != null) {
                    jSONObject.put("auid", m23913f);
                }
                jSONObject.put(C6905n.f14848m, IronSourceUtils.getSessionId());
                jSONObject.put("appKey", C7044g0.m21602o().m21681p());
                jSONObject.put(C6905n.f14821d, C7300a.m23944x(applicationContext));
                jSONObject.put(C6905n.f14824e, IronSourceUtils.getSDKVersion());
                jSONObject.put(C6905n.f14836i, Build.MODEL);
                jSONObject.put(C6905n.f14860q, DtbConstants.NATIVE_OS_NAME);
                jSONObject.put(C6905n.f14863r, Build.MANUFACTURER);
                jSONObject.put(C6905n.f14866s, String.valueOf(Build.VERSION.SDK_INT));
                jSONObject.put(C6905n.f14869t, applicationContext.getPackageName());
                jSONObject.put(C6905n.f14872u, C6889c.m20533b(applicationContext, applicationContext.getPackageName()));
                String m21682q = C7044g0.m21602o().m21682q();
                if (!TextUtils.isEmpty(m21682q)) {
                    jSONObject.put(C6905n.f14875v, m21682q);
                }
            } catch (JSONException e2) {
                IronLog.INTERNAL.error("got the following error " + e2.getMessage());
                e2.printStackTrace();
            }
        }
        return jSONObject;
    }

    /* renamed from: g */
    JSONObject m21401g() {
        m21394b();
        return this.f15657a;
    }
}
