package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.p206f.C2481a;
import com.bytedance.sdk.component.utils.C2517a;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2539w;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.common.C2753a;
import com.bytedance.sdk.openadsdk.core.p244e.C2894c;
import com.bytedance.sdk.openadsdk.core.settings.C2992c;
import com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3185t;
import com.bytedance.sdk.openadsdk.utils.C3186u;
import com.com.bytedance.overseas.sdk.p281b.C3196a;
import com.ironsource.environment.globaldata.C6894a;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: TTAdManagerImpl.java */
@Deprecated
/* renamed from: com.bytedance.sdk.openadsdk.core.w */
/* loaded from: classes2.dex */
public class C3032w implements InterfaceC3007u {

    /* renamed from: e */
    private static final Map<Integer, String> f12249e = new HashMap<Integer, String>(12) { // from class: com.bytedance.sdk.openadsdk.core.w.1
        {
            put(1, "abtest");
            put(2, "user_data");
            put(3, C6894a.f14692v0);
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

    /* renamed from: a */
    boolean f12250a = false;

    /* renamed from: b */
    boolean f12251b = false;

    /* renamed from: c */
    String f12252c = "com.union_test.internationad";

    /* renamed from: d */
    String f12253d = "8025677";

    /* renamed from: f */
    private int f12254f = 0;

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3007u
    /* renamed from: d */
    public String mo16995d() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3007u
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C3032w mo16985a(String str) {
        C2922h.m15900b().m15912a(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3007u
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public C3032w mo16990b(String str) {
        C2922h.m15900b().m15917b(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3007u
    /* renamed from: a */
    public InterfaceC3007u mo16984a(int i2) {
        C2922h.m15900b().m15928e(i2);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3007u
    /* renamed from: a */
    public InterfaceC3007u mo16983a() {
        C2528l.m13475b();
        C2481a.m13202a();
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3007u
    /* renamed from: a */
    public InterfaceC3007u mo16986a(boolean z) {
        C2922h.m15900b().m15921c(z);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3007u
    /* renamed from: b */
    public InterfaceC3007u mo16989b(int i2) {
        C2922h.m15900b().m15916b(i2);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3007u
    /* renamed from: b */
    public int mo16988b() {
        return C2922h.m15900b().m15931g();
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3007u
    /* renamed from: c */
    public InterfaceC3007u mo16992c(int i2) {
        C2922h.m15900b().m15920c(i2);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3007u
    /* renamed from: c */
    public int mo16991c() {
        return C2922h.m15900b().m15932h();
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3007u
    /* renamed from: e */
    public String mo16997e() {
        return mo16993c((String) null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3007u
    /* renamed from: c */
    public String mo16993c(String str) {
        int i2;
        C3164ac.m18324j("getBiddingToken");
        C2894c.m15650a();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("is_init", C2926l.m15963e() ? 1 : 0);
            String mo16896j = C2985o.m16727d().mo16896j();
            String mo16916t = C2985o.m16727d().mo16916t();
            if (mo16896j != null && mo16916t != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("version", mo16896j);
                jSONObject3.put("param", mo16916t);
                jSONObject2.put("abtest", jSONObject3);
            }
            jSONObject2.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject2.put("package_name", C3164ac.m18304e());
            jSONObject2.put("user_data", C2987q.m16741a(TextUtils.isEmpty(str) ? null : new AdSlot.Builder().setCodeId(str).build()));
            jSONObject2.put("ts", System.currentTimeMillis() / 1000);
            if (jSONObject2.toString().getBytes().length <= 2680) {
                InterfaceC2994e m16727d = C2985o.m16727d();
                if (m16727d.mo16833A(C6894a.f14692v0)) {
                    jSONObject2.put(C6894a.f14692v0, C3196a.m18517a().m18519b());
                }
                Context m16723a = C2985o.m16723a();
                jSONObject2.put("apk-sign", C2753a.m14506g());
                jSONObject2.put("app_set_id_scope", C2992c.m16817b());
                jSONObject2.put("app_set_id", C2992c.m16819c());
                jSONObject2.put("installed_source", C2992c.m16820d());
                jSONObject2.put("app_running_time", (System.currentTimeMillis() - C2926l.m15957a()) / 1000);
                jSONObject2.put("vendor", Build.MANUFACTURER);
                jSONObject2.put("model", Build.MODEL);
                jSONObject2.put("user_agent_device", C3164ac.m18289b());
                jSONObject2.put("user_agent_webview", C3164ac.m18295c());
                jSONObject2.put("sys_compiling_time", C2924j.m15952b(m16723a));
                jSONObject2.put("screen_height", C3165ad.m18387d(m16723a));
                jSONObject2.put("screen_width", C3165ad.m18382c(m16723a));
                jSONObject2.put("rom_version", C3185t.m18454a());
                jSONObject2.put("carrier_name", C3186u.m18482a());
                jSONObject2.put("os_version", Build.VERSION.RELEASE);
                jSONObject2.put("conn_type", C3164ac.m18328l(m16723a));
                if (m16727d.mo16833A("boot")) {
                    jSONObject2.put("boot", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                }
                C2894c.m15652a(jSONObject2);
                i2 = f12249e.size();
            } else {
                i2 = 2;
            }
            while (i2 >= 1 && jSONObject2.toString().getBytes().length > 2680) {
                jSONObject2.remove(f12249e.get(Integer.valueOf(i2)));
                i2--;
            }
            jSONObject = C2517a.m13426a(jSONObject2);
            while (i2 >= 1 && jSONObject.toString().getBytes().length > 4096) {
                jSONObject2.remove(f12249e.get(Integer.valueOf(i2)));
                jSONObject = C2517a.m13426a(jSONObject2);
                i2--;
            }
            if (C2528l.m13488d()) {
                C2528l.m13482c("mssdk", "bidding token: " + jSONObject + "\nbidding token length: " + jSONObject.toString().getBytes().length);
            }
            C2703c.m14228a(str);
        } catch (Throwable unused) {
        }
        C2528l.m13477b("TTAdManagerImpl", "bidding token: " + jSONObject);
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3007u
    /* renamed from: a */
    public boolean mo16987a(String str, int i2, String str2, String str3, String str4) {
        if (!this.f12252c.equals(C2985o.m16723a().getPackageName()) || !this.f12253d.equals(C2922h.m15900b().m15923d()) || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Method m13563a = C2539w.m13563a("com.bytedance.sdk.openadsdk.TTC3Proxy", "verityPlayable", String.class, Integer.TYPE, String.class, String.class, String.class);
            if (m13563a != null) {
                m13563a.invoke(null, str, Integer.valueOf(i2), str2, str3, str4);
            }
        } catch (Throwable th) {
            C2528l.m13478b("TTAdManagerImpl", "reward component maybe not exist, pls check", th);
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3007u
    /* renamed from: d */
    public InterfaceC3007u mo16994d(int i2) {
        C2922h.m15900b().m15930f(i2);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3007u
    /* renamed from: f */
    public int mo16998f() {
        return C2922h.m15900b().m15944t();
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3007u
    /* renamed from: e */
    public InterfaceC3007u mo16996e(int i2) {
        this.f12254f = i2;
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3007u
    /* renamed from: g */
    public int mo17000g() {
        return this.f12254f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3007u
    /* renamed from: f */
    public InterfaceC3007u mo16999f(int i2) {
        C2922h.m15900b().m15911a(i2);
        return this;
    }
}
