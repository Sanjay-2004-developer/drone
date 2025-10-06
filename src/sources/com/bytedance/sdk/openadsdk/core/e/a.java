package com.bytedance.sdk.openadsdk.core.e;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.j;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.pgl.ssdk.ces.out.PglSSManager;
import java.util.HashMap;
import java.util.Map;

/* compiled from: MSSdkImpl.java */
/* loaded from: classes2.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    private PglSSManager f6007a;

    /* renamed from: b, reason: collision with root package name */
    private volatile boolean f6008b;

    /* renamed from: c, reason: collision with root package name */
    private volatile boolean f6009c = true;

    public a() {
        a();
    }

    public synchronized void a() {
        if (!this.f6008b) {
            try {
                Context a2 = o.a();
                String d2 = h.b().d();
                if (TextUtils.isEmpty(d2)) {
                    d2 = h.a("app_id", Long.MAX_VALUE);
                }
                if (TextUtils.isEmpty(d2)) {
                    return;
                }
                PglSSManager.init(a2, PglSSConfig.builder().setAppId(d2).setOVRegionType(0).setAdsdkVersionCode(BuildConfig.VERSION_CODE).build(), null, null, j.a(a2), com.com.bytedance.overseas.sdk.b.a.a().b());
                e();
                l.c("mssdk", "init: success");
                this.f6008b = true;
            } catch (Throwable th) {
                l.c("mssdk", "init: fail");
                l.b("MSSdkImpl", "appid is empty, initialization failed! or without the mssdk module", th);
                f();
                this.f6008b = false;
            }
        }
    }

    public boolean b() {
        return this.f6008b;
    }

    private boolean d() {
        if (!this.f6008b && this.f6009c) {
            a();
        }
        return this.f6008b;
    }

    private void e() {
        if (this.f6007a == null) {
            this.f6007a = PglSSManager.getInstance();
        }
    }

    public void a(String str) {
        if (d()) {
            e();
            PglSSManager pglSSManager = this.f6007a;
            if (pglSSManager != null) {
                pglSSManager.setGaid(str);
            }
        }
    }

    public void b(final String str) {
        if (d()) {
            e();
            if (this.f6007a != null) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    aa.b(new com.bytedance.sdk.component.g.h("updateDid") { // from class: com.bytedance.sdk.openadsdk.core.e.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (a.this.f6007a != null) {
                                a.this.f6007a.setDeviceId(str);
                            }
                        }
                    });
                } else {
                    this.f6007a.setDeviceId(str);
                }
            }
        }
    }

    public void c(String str) {
        if (d()) {
            e();
            PglSSManager pglSSManager = this.f6007a;
            if (pglSSManager != null) {
                pglSSManager.reportNow(str);
            }
        }
    }

    public String c() {
        if (!d()) {
            return "";
        }
        e();
        PglSSManager pglSSManager = this.f6007a;
        return pglSSManager != null ? pglSSManager.getToken() : "";
    }

    public Map<String, String> a(String str, byte[] bArr) {
        Map<String, String> featureHash;
        return (!d() || (featureHash = this.f6007a.getFeatureHash(str, bArr)) == null) ? new HashMap() : featureHash;
    }

    private Class f() {
        Class<?> cls = null;
        try {
            cls = Class.forName("com.pgl.ssdk.ces.out.PglSSManager");
            this.f6009c = true;
            l.c("mssdk", "class found");
            return cls;
        } catch (Throwable unused) {
            l.c("mssdk", "class not found ");
            this.f6009c = false;
            return cls;
        }
    }
}
