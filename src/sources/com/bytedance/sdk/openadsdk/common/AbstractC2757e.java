package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.C2941n;
import com.bytedance.sdk.openadsdk.core.model.C2943p;

/* compiled from: LandingPageLoadingStyle.java */
/* renamed from: com.bytedance.sdk.openadsdk.common.e */
/* loaded from: classes2.dex */
public abstract class AbstractC2757e {

    /* renamed from: b */
    protected final C2941n f9858b;

    /* renamed from: c */
    protected String f9859c;

    /* renamed from: d */
    protected String[] f9860d;

    /* renamed from: e */
    protected View f9861e;

    /* renamed from: f */
    protected Context f9862f;

    /* renamed from: g */
    protected C2943p f9863g;

    /* renamed from: a */
    protected abstract void mo14508a();

    /* renamed from: a */
    public abstract void mo14509a(int i2);

    /* renamed from: b */
    public abstract void mo14510b();

    /* renamed from: c */
    public abstract void mo14511c();

    public AbstractC2757e(Context context, String str, String[] strArr, C2941n c2941n, C2943p c2943p) {
        this.f9859c = str;
        this.f9860d = strArr;
        this.f9862f = context;
        this.f9858b = c2941n;
        this.f9863g = c2943p;
        mo14508a();
    }

    /* renamed from: e */
    public View m14525e() {
        return this.f9861e;
    }

    /* renamed from: d */
    public void mo14512d() {
        mo14511c();
        this.f9861e = null;
        this.f9862f = null;
    }
}
