package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: TTAdManagerImpl.java */
@Deprecated
/* loaded from: classes2.dex */
public class w implements u {

    /* renamed from: e, reason: collision with root package name */
    private static final Map<Integer, String> f6994e = new HashMap<Integer, String>(12) { // from class: com.bytedance.sdk.openadsdk.core.w.1
        {
            put(1, "abtest");
            put(2, "user_data");
            put(3, com.ironsource.environment.globaldata.a.v0);
            put(4, "apk-sign");
            put(5, "app_set_id_scope");
            put(6, "app_set_id");
            put(7, "installed_source");
            put(8, "app_running_time");
            put(9, "vendor");
            put(10, "model");
            put(11, "user_agent_device");
            put(12, "user_agent_webview");
            put(13, "sys_compiling_time");
            put(14, "sec_did");
            put(15, "url");
            put(16, "X-Argus");
            put(17, "X-Ladon");
            put(18, "X-Khronos");
            put(19, "X-Gorgon");
            put(20, "pangle_m");
            put(21, "screen_height");
            put(22, "screen_width");
            put(23, "rom_version");
            put(24, "carrier_name");
            put(25, "os_version");
            put(26, "conn_type");
            put(27, "boot");
        }
    };

    /* renamed from: a, reason: collision with root package name */
    boolean f6995a = false;

    /* renamed from: b, reason: collision with root package name */
    boolean f6996b = false;

    /* renamed from: c, reason: collision with root package name */
    String f6997c = "com.union_test.internationad";

    /* renamed from: d, reason: collision with root package name */
    String f6998d = "8025677";

    /* renamed from: f, reason: collision with root package name */
    private int f6999f = 0;

    @Override // com.bytedance.sdk.openadsdk.core.u
    public String d() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.bytedance.sdk.openadsdk.core.u
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public w a(String str) {
        h.b().a(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.u
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public w b(String str) {
        h.b().b(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.u
    public u a(int i2) {
        h.b().e(i2);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.u
    public u a() {
        com.bytedance.sdk.component.utils.l.b();
        com.bytedance.sdk.component.f.a.a();
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.u
    public u a(boolean z) {
        h.b().c(z);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.u
    public u b(int i2) {
        h.b().b(i2);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.u
    public int b() {
        return h.b().g();
    }

    @Override // com.bytedance.sdk.openadsdk.core.u
    public u c(int i2) {
        h.b().c(i2);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.u
    public int c() {
        return h.b().h();
    }

    @Override // com.bytedance.sdk.openadsdk.core.u
    public String e() {
        return c((String) null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.u
    public String c(String str) {
        int i2;
        ac.j("getBiddingToken");
        com.bytedance.sdk.openadsdk.core.e.c.a();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("is_init", l.e() ? 1 : 0);
            String j2 = o.d().j();
            String t = o.d().t();
            if (j2 != null && t != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("version", j2);
                jSONObject3.put("param", t);
                jSONObject2.put("abtest", jSONObject3);
            }
            jSONObject2.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject2.put("package_name", ac.e());
            jSONObject2.put("user_data", q.a(TextUtils.isEmpty(str) ? null : new AdSlot.Builder().setCodeId(str).build()));
            jSONObject2.put("ts", System.currentTimeMillis() / 1000);
            if (jSONObject2.toString().getBytes().length <= 2680) {
                com.bytedance.sdk.openadsdk.core.settings.e d2 = o.d();
                if (d2.A(com.ironsource.environment.globaldata.a.v0)) {
                    jSONObject2.put(com.ironsource.environment.globaldata.a.v0, com.com.bytedance.overseas.sdk.b.a.a().b());
                }
                Context a2 = o.a();
                jSONObject2.put("apk-sign", com.bytedance.sdk.openadsdk.common.a.g());
                jSONObject2.put("app_set_id_scope", com.bytedance.sdk.openadsdk.core.settings.c.b());
                jSONObject2.put("app_set_id", com.bytedance.sdk.openadsdk.core.settings.c.c());
                jSONObject2.put("installed_source", com.bytedance.sdk.openadsdk.core.settings.c.d());
                jSONObject2.put("app_running_time", (System.currentTimeMillis() - l.a()) / 1000);
                jSONObject2.put("vendor", Build.MANUFACTURER);
                jSONObject2.put("model", Build.MODEL);
                jSONObject2.put("user_agent_device", ac.b());
                jSONObject2.put("user_agent_webview", ac.c());
                jSONObject2.put("sys_compiling_time", j.b(a2));
                jSONObject2.put("screen_height", ad.d(a2));
                jSONObject2.put("screen_width", ad.c(a2));
                jSONObject2.put("rom_version", com.bytedance.sdk.openadsdk.utils.t.a());
                jSONObject2.put("carrier_name", com.bytedance.sdk.openadsdk.utils.u.a());
                jSONObject2.put("os_version", Build.VERSION.RELEASE);
                jSONObject2.put("conn_type", ac.l(a2));
                if (d2.A("boot")) {
                    jSONObject2.put("boot", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                }
                com.bytedance.sdk.openadsdk.core.e.c.a(jSONObject2);
                i2 = f6994e.size();
            } else {
                i2 = 2;
            }
            while (i2 >= 1 && jSONObject2.toString().getBytes().length > 2680) {
                jSONObject2.remove(f6994e.get(Integer.valueOf(i2)));
                i2--;
            }
            jSONObject = com.bytedance.sdk.component.utils.a.a(jSONObject2);
            while (i2 >= 1 && jSONObject.toString().getBytes().length > 4096) {
                jSONObject2.remove(f6994e.get(Integer.valueOf(i2)));
                jSONObject = com.bytedance.sdk.component.utils.a.a(jSONObject2);
                i2--;
            }
            if (com.bytedance.sdk.component.utils.l.d()) {
                com.bytedance.sdk.component.utils.l.c("mssdk", "bidding token: " + jSONObject + "\nbidding token length: " + jSONObject.toString().getBytes().length);
            }
            com.bytedance.sdk.openadsdk.b.c.a(str);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.utils.l.b("TTAdManagerImpl", "bidding token: " + jSONObject);
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.core.u
    public boolean a(String str, int i2, String str2, String str3, String str4) {
        if (!this.f6997c.equals(o.a().getPackageName()) || !this.f6998d.equals(h.b().d()) || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Method a2 = com.bytedance.sdk.component.utils.w.a("com.bytedance.sdk.openadsdk.TTC3Proxy", "verityPlayable", String.class, Integer.TYPE, String.class, String.class, String.class);
            if (a2 != null) {
                a2.invoke(null, str, Integer.valueOf(i2), str2, str3, str4);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.b("TTAdManagerImpl", "reward component maybe not exist, pls check", th);
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.u
    public u d(int i2) {
        h.b().f(i2);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.u
    public int f() {
        return h.b().t();
    }

    @Override // com.bytedance.sdk.openadsdk.core.u
    public u e(int i2) {
        this.f6999f = i2;
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.u
    public int g() {
        return this.f6999f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.u
    public u f(int i2) {
        h.b().a(i2);
        return this;
    }
}
