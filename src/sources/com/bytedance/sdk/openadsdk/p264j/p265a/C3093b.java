package com.bytedance.sdk.openadsdk.p264j.p265a;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2531o;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.p264j.p265a.C3093b;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.com.bytedance.overseas.sdk.p281b.C3196a;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* compiled from: LogStatsBase.java */
/* renamed from: com.bytedance.sdk.openadsdk.j.a.b */
/* loaded from: classes2.dex */
public class C3093b<T extends C3093b> implements InterfaceC3092a {

    /* renamed from: a */
    private String f12583a;

    /* renamed from: b */
    private String f12584b;

    /* renamed from: c */
    private String f12585c;

    /* renamed from: g */
    private String f12589g;

    /* renamed from: i */
    private String f12591i;

    /* renamed from: j */
    private String f12592j;

    /* renamed from: k */
    private String f12593k;

    /* renamed from: l */
    private String f12594l;

    /* renamed from: d */
    private final String f12586d = BuildConfig.VERSION_NAME;

    /* renamed from: e */
    private long f12587e = System.currentTimeMillis() / 1000;

    /* renamed from: f */
    private int f12588f = 0;

    /* renamed from: h */
    private int f12590h = 0;

    /* renamed from: p */
    private T m17753p() {
        return this;
    }

    /* renamed from: b */
    public static C3093b<C3093b> m17751b() {
        return new C3093b<>();
    }

    @Override // com.bytedance.sdk.openadsdk.p264j.p265a.InterfaceC3092a
    @JProtect
    /* renamed from: a */
    public JSONObject mo17750a() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ad_sdk_version", m17767g());
            jSONObject2.put("app_version", C3164ac.m18312g());
            jSONObject2.put("timestamp", m17768h());
            jSONObject2.put("conn_type", C2531o.m13508b(C2985o.m16723a()));
            jSONObject2.put("appid", TextUtils.isEmpty(C2922h.m15900b().m15923d()) ? "" : C2922h.m15900b().m15923d());
            jSONObject2.put("device_info", m17752o());
            if (!TextUtils.isEmpty(m17759c())) {
                jSONObject2.put("type", m17759c());
            }
            jSONObject2.put("error_code", m17772k());
            if (!TextUtils.isEmpty(m17773l())) {
                jSONObject2.put("error_msg", m17773l());
            }
            if (!TextUtils.isEmpty(m17763e())) {
                jSONObject2.put("rit", m17763e());
            }
            if (!TextUtils.isEmpty(m17765f())) {
                jSONObject2.put(CampaignEx.JSON_KEY_CREATIVE_ID, m17765f());
            }
            if (m17770i() > 0) {
                jSONObject2.put("adtype", m17770i());
            }
            if (!TextUtils.isEmpty(m17771j())) {
                jSONObject2.put("req_id", m17771j());
            }
            if (!TextUtils.isEmpty(m17774m())) {
                jSONObject2.put("extra", m17774m());
            }
            String m17761d = m17761d();
            if (TextUtils.isEmpty(m17761d)) {
                jSONObject = new JSONObject();
            } else {
                try {
                    jSONObject = new JSONObject(m17761d);
                } catch (Exception unused) {
                    jSONObject = null;
                }
            }
            if (jSONObject != null) {
                jSONObject.put("os_version_int", Build.VERSION.SDK_INT);
                jSONObject2.put("event_extra", jSONObject.toString());
            } else if (!TextUtils.isEmpty(m17761d)) {
                jSONObject2.put("event_extra", m17761d);
            }
            if (!TextUtils.isEmpty(m17775n())) {
                jSONObject2.put(IronSourceConstants.EVENTS_DURATION, m17775n());
            }
        } catch (Throwable th) {
            C2528l.m13490e("LogStatsBase", th.getMessage());
        }
        return jSONObject2;
    }

    @JProtect
    /* renamed from: o */
    private JSONObject m17752o() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os", 1);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("package_name", C3164ac.m18304e());
            jSONObject.put(C6894a.f14633R, C3164ac.m18295c());
            jSONObject.put(C6894a.f14692v0, C3196a.m18517a().m18519b());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: c */
    public String m17759c() {
        return this.f12583a;
    }

    /* renamed from: a */
    public T m17755a(String str) {
        this.f12583a = str;
        return m17753p();
    }

    /* renamed from: d */
    public String m17761d() {
        return this.f12593k;
    }

    /* renamed from: b */
    public T m17757b(String str) {
        this.f12593k = str;
        return m17753p();
    }

    /* renamed from: e */
    public String m17763e() {
        return this.f12584b;
    }

    /* renamed from: c */
    public T m17758c(String str) {
        this.f12584b = str;
        return m17753p();
    }

    /* renamed from: f */
    public String m17765f() {
        return this.f12585c;
    }

    /* renamed from: d */
    public T m17760d(String str) {
        this.f12585c = str;
        return m17753p();
    }

    /* renamed from: g */
    public String m17767g() {
        return TextUtils.isEmpty(BuildConfig.VERSION_NAME) ? "" : BuildConfig.VERSION_NAME;
    }

    /* renamed from: h */
    public long m17768h() {
        return this.f12587e;
    }

    /* renamed from: i */
    public int m17770i() {
        return this.f12588f;
    }

    /* renamed from: a */
    public T m17754a(int i2) {
        this.f12588f = i2;
        return m17753p();
    }

    /* renamed from: j */
    public String m17771j() {
        return this.f12589g;
    }

    /* renamed from: e */
    public T m17762e(String str) {
        this.f12589g = str;
        return m17753p();
    }

    /* renamed from: k */
    public int m17772k() {
        return this.f12590h;
    }

    /* renamed from: b */
    public T m17756b(int i2) {
        this.f12590h = i2;
        return m17753p();
    }

    /* renamed from: l */
    public String m17773l() {
        return this.f12591i;
    }

    /* renamed from: f */
    public T m17764f(String str) {
        this.f12591i = str;
        return m17753p();
    }

    /* renamed from: m */
    public String m17774m() {
        return this.f12592j;
    }

    /* renamed from: g */
    public T m17766g(String str) {
        this.f12592j = str;
        return m17753p();
    }

    /* renamed from: n */
    public String m17775n() {
        return this.f12594l;
    }

    /* renamed from: h */
    public T m17769h(String str) {
        this.f12594l = str;
        return m17753p();
    }
}
