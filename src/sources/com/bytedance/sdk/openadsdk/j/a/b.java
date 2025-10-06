package com.bytedance.sdk.openadsdk.j.a;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.o;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.j.a.b;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* compiled from: LogStatsBase.java */
/* loaded from: classes2.dex */
public class b<T extends b> implements a {

    /* renamed from: a, reason: collision with root package name */
    private String f7304a;

    /* renamed from: b, reason: collision with root package name */
    private String f7305b;

    /* renamed from: c, reason: collision with root package name */
    private String f7306c;

    /* renamed from: g, reason: collision with root package name */
    private String f7310g;

    /* renamed from: i, reason: collision with root package name */
    private String f7312i;

    /* renamed from: j, reason: collision with root package name */
    private String f7313j;

    /* renamed from: k, reason: collision with root package name */
    private String f7314k;

    /* renamed from: l, reason: collision with root package name */
    private String f7315l;

    /* renamed from: d, reason: collision with root package name */
    private final String f7307d = BuildConfig.VERSION_NAME;

    /* renamed from: e, reason: collision with root package name */
    private long f7308e = System.currentTimeMillis() / 1000;

    /* renamed from: f, reason: collision with root package name */
    private int f7309f = 0;

    /* renamed from: h, reason: collision with root package name */
    private int f7311h = 0;

    private T p() {
        return this;
    }

    public static b<b> b() {
        return new b<>();
    }

    @Override // com.bytedance.sdk.openadsdk.j.a.a
    @JProtect
    public JSONObject a() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ad_sdk_version", g());
            jSONObject2.put("app_version", ac.g());
            jSONObject2.put("timestamp", h());
            jSONObject2.put("conn_type", o.b(com.bytedance.sdk.openadsdk.core.o.a()));
            jSONObject2.put("appid", TextUtils.isEmpty(h.b().d()) ? "" : h.b().d());
            jSONObject2.put("device_info", o());
            if (!TextUtils.isEmpty(c())) {
                jSONObject2.put("type", c());
            }
            jSONObject2.put("error_code", k());
            if (!TextUtils.isEmpty(l())) {
                jSONObject2.put("error_msg", l());
            }
            if (!TextUtils.isEmpty(e())) {
                jSONObject2.put("rit", e());
            }
            if (!TextUtils.isEmpty(f())) {
                jSONObject2.put(CampaignEx.JSON_KEY_CREATIVE_ID, f());
            }
            if (i() > 0) {
                jSONObject2.put("adtype", i());
            }
            if (!TextUtils.isEmpty(j())) {
                jSONObject2.put("req_id", j());
            }
            if (!TextUtils.isEmpty(m())) {
                jSONObject2.put("extra", m());
            }
            String d2 = d();
            if (TextUtils.isEmpty(d2)) {
                jSONObject = new JSONObject();
            } else {
                try {
                    jSONObject = new JSONObject(d2);
                } catch (Exception unused) {
                    jSONObject = null;
                }
            }
            if (jSONObject != null) {
                jSONObject.put("os_version_int", Build.VERSION.SDK_INT);
                jSONObject2.put("event_extra", jSONObject.toString());
            } else if (!TextUtils.isEmpty(d2)) {
                jSONObject2.put("event_extra", d2);
            }
            if (!TextUtils.isEmpty(n())) {
                jSONObject2.put(IronSourceConstants.EVENTS_DURATION, n());
            }
        } catch (Throwable th) {
            l.e("LogStatsBase", th.getMessage());
        }
        return jSONObject2;
    }

    @JProtect
    private JSONObject o() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os", 1);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("package_name", ac.e());
            jSONObject.put(com.ironsource.environment.globaldata.a.R, ac.c());
            jSONObject.put(com.ironsource.environment.globaldata.a.v0, com.com.bytedance.overseas.sdk.b.a.a().b());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public String c() {
        return this.f7304a;
    }

    public T a(String str) {
        this.f7304a = str;
        return p();
    }

    public String d() {
        return this.f7314k;
    }

    public T b(String str) {
        this.f7314k = str;
        return p();
    }

    public String e() {
        return this.f7305b;
    }

    public T c(String str) {
        this.f7305b = str;
        return p();
    }

    public String f() {
        return this.f7306c;
    }

    public T d(String str) {
        this.f7306c = str;
        return p();
    }

    public String g() {
        return TextUtils.isEmpty(BuildConfig.VERSION_NAME) ? "" : BuildConfig.VERSION_NAME;
    }

    public long h() {
        return this.f7308e;
    }

    public int i() {
        return this.f7309f;
    }

    public T a(int i2) {
        this.f7309f = i2;
        return p();
    }

    public String j() {
        return this.f7310g;
    }

    public T e(String str) {
        this.f7310g = str;
        return p();
    }

    public int k() {
        return this.f7311h;
    }

    public T b(int i2) {
        this.f7311h = i2;
        return p();
    }

    public String l() {
        return this.f7312i;
    }

    public T f(String str) {
        this.f7312i = str;
        return p();
    }

    public String m() {
        return this.f7313j;
    }

    public T g(String str) {
        this.f7313j = str;
        return p();
    }

    public String n() {
        return this.f7315l;
    }

    public T h(String str) {
        this.f7315l = str;
        return p();
    }
}
