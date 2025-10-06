package com.mbridge.msdk.splash.p387a;

import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7748w;

/* compiled from: ReportData.java */
/* renamed from: com.mbridge.msdk.splash.a.b */
/* loaded from: classes3.dex */
public final class C8117b {

    /* renamed from: a */
    private String f22698a;

    /* renamed from: b */
    private String f22699b;

    /* renamed from: c */
    private String f22700c;

    /* renamed from: d */
    private String f22701d;

    /* renamed from: e */
    private String f22702e;

    /* renamed from: f */
    private String f22703f;

    /* renamed from: g */
    private String f22704g;

    /* renamed from: h */
    private int f22705h;

    /* renamed from: i */
    private boolean f22706i;

    /* renamed from: j */
    private int f22707j;

    /* renamed from: a */
    public final C8117b m27561a(boolean z) {
        this.f22706i = z;
        return this;
    }

    private C8117b() {
    }

    /* renamed from: a */
    public static C8117b m27559a() {
        return new C8117b();
    }

    /* renamed from: a */
    public final C8117b m27560a(String str) {
        this.f22698a = str;
        return this;
    }

    /* renamed from: a */
    public final void m27562a(int i2) {
        this.f22707j = i2;
    }

    /* renamed from: b */
    public final C8117b m27564b(String str) {
        this.f22699b = str;
        return this;
    }

    /* renamed from: c */
    public final C8117b m27566c(String str) {
        this.f22700c = str;
        return this;
    }

    /* renamed from: d */
    public final C8117b m27567d(String str) {
        this.f22701d = str;
        return this;
    }

    /* renamed from: e */
    public final C8117b m27568e(String str) {
        this.f22703f = str;
        return this;
    }

    /* renamed from: f */
    public final C8117b m27569f(String str) {
        this.f22704g = str;
        return this;
    }

    /* renamed from: b */
    public final C8117b m27563b(int i2) {
        this.f22705h = i2;
        return this;
    }

    /* renamed from: g */
    public final C8117b m27570g(String str) {
        this.f22702e = str;
        return this;
    }

    /* renamed from: b */
    public final String m27565b() {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(this.f22699b)) {
            sb.append("unit_id=");
            sb.append(this.f22699b);
            sb.append(C7198a.i.f17665c);
        }
        if (!TextUtils.isEmpty(this.f22700c)) {
            sb.append("cid=");
            sb.append(this.f22700c);
            sb.append(C7198a.i.f17665c);
        }
        if (!TextUtils.isEmpty(this.f22701d)) {
            sb.append("rid=");
            sb.append(this.f22701d);
            sb.append(C7198a.i.f17665c);
        }
        if (!TextUtils.isEmpty(this.f22702e)) {
            sb.append("rid_n=");
            sb.append(this.f22702e);
            sb.append(C7198a.i.f17665c);
        }
        if (!TextUtils.isEmpty(this.f22703f)) {
            sb.append("creative_id=");
            sb.append(this.f22703f);
            sb.append(C7198a.i.f17665c);
        }
        if (!TextUtils.isEmpty(this.f22704g)) {
            sb.append("reason=");
            sb.append(this.f22704g);
            sb.append(C7198a.i.f17665c);
        }
        if (this.f22705h != 0) {
            sb.append("result=");
            sb.append(this.f22705h);
            sb.append(C7198a.i.f17665c);
        }
        if (this.f22706i) {
            sb.append("hb=1&");
        }
        if (this.f22707j != 0) {
            sb.append("close_type=");
            sb.append(this.f22707j);
            sb.append(C7198a.i.f17665c);
        }
        sb.append("network_type=");
        sb.append(C7748w.m26456r(C7535b.m25216d().m25238g()));
        sb.append(C7198a.i.f17665c);
        if (!TextUtils.isEmpty(this.f22698a)) {
            sb.append("key=");
            sb.append(this.f22698a);
        }
        return sb.toString();
    }
}
