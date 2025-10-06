package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.p;

/* compiled from: LandingPageLoadingStyle.java */
/* loaded from: classes2.dex */
public abstract class e {

    /* renamed from: b, reason: collision with root package name */
    protected final n f5012b;

    /* renamed from: c, reason: collision with root package name */
    protected String f5013c;

    /* renamed from: d, reason: collision with root package name */
    protected String[] f5014d;

    /* renamed from: e, reason: collision with root package name */
    protected View f5015e;

    /* renamed from: f, reason: collision with root package name */
    protected Context f5016f;

    /* renamed from: g, reason: collision with root package name */
    protected p f5017g;

    protected abstract void a();

    public abstract void a(int i2);

    public abstract void b();

    public abstract void c();

    public e(Context context, String str, String[] strArr, n nVar, p pVar) {
        this.f5013c = str;
        this.f5014d = strArr;
        this.f5016f = context;
        this.f5012b = nVar;
        this.f5017g = pVar;
        a();
    }

    public View e() {
        return this.f5015e;
    }

    public void d() {
        c();
        this.f5015e = null;
        this.f5016f = null;
    }
}
