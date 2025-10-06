package com.bytedance.sdk.openadsdk.core.p244e;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2924j;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.com.bytedance.overseas.sdk.p281b.C3196a;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.pgl.ssdk.ces.out.PglSSManager;
import java.util.HashMap;
import java.util.Map;

/* compiled from: MSSdkImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.e.a */
/* loaded from: classes2.dex */
class C2892a {

    /* renamed from: a */
    private PglSSManager f10961a;

    /* renamed from: b */
    private volatile boolean f10962b;

    /* renamed from: c */
    private volatile boolean f10963c = true;

    public C2892a() {
        m15635a();
    }

    /* renamed from: a */
    public synchronized void m15635a() {
        if (!this.f10962b) {
            try {
                Context m16723a = C2985o.m16723a();
                String m15923d = C2922h.m15900b().m15923d();
                if (TextUtils.isEmpty(m15923d)) {
                    m15923d = C2922h.m15895a("app_id", Long.MAX_VALUE);
                }
                if (TextUtils.isEmpty(m15923d)) {
                    return;
                }
                PglSSManager.init(m16723a, PglSSConfig.builder().setAppId(m15923d).setOVRegionType(0).setAdsdkVersionCode(BuildConfig.VERSION_CODE).build(), null, null, C2924j.m15949a(m16723a), C3196a.m18517a().m18519b());
                m15632e();
                C2528l.m13482c("mssdk", "init: success");
                this.f10962b = true;
            } catch (Throwable th) {
                C2528l.m13482c("mssdk", "init: fail");
                C2528l.m13478b("MSSdkImpl", "appid is empty, initialization failed! or without the mssdk module", th);
                m15633f();
                this.f10962b = false;
            }
        }
    }

    /* renamed from: b */
    public boolean m15638b() {
        return this.f10962b;
    }

    /* renamed from: d */
    private boolean m15631d() {
        if (!this.f10962b && this.f10963c) {
            m15635a();
        }
        return this.f10962b;
    }

    /* renamed from: e */
    private void m15632e() {
        if (this.f10961a == null) {
            this.f10961a = PglSSManager.getInstance();
        }
    }

    /* renamed from: a */
    public void m15636a(String str) {
        if (m15631d()) {
            m15632e();
            PglSSManager pglSSManager = this.f10961a;
            if (pglSSManager != null) {
                pglSSManager.setGaid(str);
            }
        }
    }

    /* renamed from: b */
    public void m15637b(final String str) {
        if (m15631d()) {
            m15632e();
            if (this.f10961a != null) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    C3162aa.m18255b(new AbstractRunnableC2513h("updateDid") { // from class: com.bytedance.sdk.openadsdk.core.e.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (C2892a.this.f10961a != null) {
                                C2892a.this.f10961a.setDeviceId(str);
                            }
                        }
                    });
                } else {
                    this.f10961a.setDeviceId(str);
                }
            }
        }
    }

    /* renamed from: c */
    public void m15640c(String str) {
        if (m15631d()) {
            m15632e();
            PglSSManager pglSSManager = this.f10961a;
            if (pglSSManager != null) {
                pglSSManager.reportNow(str);
            }
        }
    }

    /* renamed from: c */
    public String m15639c() {
        if (!m15631d()) {
            return "";
        }
        m15632e();
        PglSSManager pglSSManager = this.f10961a;
        return pglSSManager != null ? pglSSManager.getToken() : "";
    }

    /* renamed from: a */
    public Map<String, String> m15634a(String str, byte[] bArr) {
        Map<String, String> featureHash;
        return (!m15631d() || (featureHash = this.f10961a.getFeatureHash(str, bArr)) == null) ? new HashMap() : featureHash;
    }

    /* renamed from: f */
    private Class m15633f() {
        Class<?> cls = null;
        try {
            cls = Class.forName("com.pgl.ssdk.ces.out.PglSSManager");
            this.f10963c = true;
            C2528l.m13482c("mssdk", "class found");
            return cls;
        } catch (Throwable unused) {
            C2528l.m13482c("mssdk", "class not found ");
            this.f10963c = false;
            return cls;
        }
    }
}
