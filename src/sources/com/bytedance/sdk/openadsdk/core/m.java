package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import com.bytedance.sdk.openadsdk.ApmHelper;

/* compiled from: InitLifecycleHelper.java */
/* loaded from: classes2.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.utils.a f6244a = new com.bytedance.sdk.openadsdk.utils.a();

    /* renamed from: b, reason: collision with root package name */
    private boolean f6245b;

    public static m a() {
        return a.f6246a;
    }

    /* compiled from: InitLifecycleHelper.java */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final m f6246a = new m();
    }

    public void b() {
        try {
            Context a2 = o.a();
            if (a2 instanceof Application) {
                ((Application) a2).registerActivityLifecycleCallbacks(this.f6244a);
                this.f6245b = true;
            } else if (a2 != null && a2.getApplicationContext() != null) {
                ((Application) a2.getApplicationContext()).registerActivityLifecycleCallbacks(this.f6244a);
                this.f6245b = true;
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("registerActivityLifecycleError", "registerActivityLifecycle", th);
        }
    }

    public boolean c() {
        return this.f6245b;
    }

    public boolean d() {
        return this.f6244a.a();
    }

    public boolean a(boolean z) {
        return this.f6244a.a(z);
    }

    public com.bytedance.sdk.openadsdk.utils.a e() {
        return this.f6244a;
    }
}
