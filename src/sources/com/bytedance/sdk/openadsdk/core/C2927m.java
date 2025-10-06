package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.utils.C3161a;

/* compiled from: InitLifecycleHelper.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.m */
/* loaded from: classes2.dex */
public class C2927m {

    /* renamed from: a */
    private final C3161a f11203a = new C3161a();

    /* renamed from: b */
    private boolean f11204b;

    /* renamed from: a */
    public static C2927m m15965a() {
        return a.f11205a;
    }

    /* compiled from: InitLifecycleHelper.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.m$a */
    private static class a {

        /* renamed from: a */
        private static final C2927m f11205a = new C2927m();
    }

    /* renamed from: b */
    public void m15967b() {
        try {
            Context m16723a = C2985o.m16723a();
            if (m16723a instanceof Application) {
                ((Application) m16723a).registerActivityLifecycleCallbacks(this.f11203a);
                this.f11204b = true;
            } else if (m16723a != null && m16723a.getApplicationContext() != null) {
                ((Application) m16723a.getApplicationContext()).registerActivityLifecycleCallbacks(this.f11203a);
                this.f11204b = true;
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("registerActivityLifecycleError", "registerActivityLifecycle", th);
        }
    }

    /* renamed from: c */
    public boolean m15968c() {
        return this.f11204b;
    }

    /* renamed from: d */
    public boolean m15969d() {
        return this.f11203a.m18247a();
    }

    /* renamed from: a */
    public boolean m15966a(boolean z) {
        return this.f11203a.m18248a(z);
    }

    /* renamed from: e */
    public C3161a m15970e() {
        return this.f11203a;
    }
}
