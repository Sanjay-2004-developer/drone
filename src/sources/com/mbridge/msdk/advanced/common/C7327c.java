package com.mbridge.msdk.advanced.common;

import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7748w;

/* compiled from: ReportData.java */
/* renamed from: com.mbridge.msdk.advanced.common.c */
/* loaded from: classes3.dex */
public final class C7327c {

    /* renamed from: a */
    private String f18836a;

    /* renamed from: b */
    private String f18837b;

    /* renamed from: c */
    private String f18838c;

    /* renamed from: d */
    private String f18839d;

    /* renamed from: e */
    private String f18840e;

    /* renamed from: f */
    private String f18841f;

    /* renamed from: g */
    private String f18842g;

    /* renamed from: h */
    private int f18843h;

    /* renamed from: i */
    private boolean f18844i;

    /* renamed from: j */
    private int f18845j;

    /* renamed from: a */
    public final C7327c m24141a(boolean z) {
        this.f18844i = z;
        return this;
    }

    private C7327c() {
    }

    /* renamed from: a */
    public static C7327c m24139a() {
        return new C7327c();
    }

    /* renamed from: a */
    public final C7327c m24140a(String str) {
        this.f18836a = str;
        return this;
    }

    /* renamed from: a */
    public final void m24142a(int i2) {
        this.f18845j = i2;
    }

    /* renamed from: b */
    public final C7327c m24144b(String str) {
        this.f18837b = str;
        return this;
    }

    /* renamed from: c */
    public final C7327c m24146c(String str) {
        this.f18838c = str;
        return this;
    }

    /* renamed from: d */
    public final C7327c m24147d(String str) {
        this.f18839d = str;
        return this;
    }

    /* renamed from: e */
    public final C7327c m24148e(String str) {
        this.f18841f = str;
        return this;
    }

    /* renamed from: f */
    public final C7327c m24149f(String str) {
        this.f18842g = str;
        return this;
    }

    /* renamed from: b */
    public final C7327c m24143b(int i2) {
        this.f18843h = i2;
        return this;
    }

    /* renamed from: g */
    public final C7327c m24150g(String str) {
        this.f18840e = str;
        return this;
    }

    /* renamed from: b */
    public final String m24145b() {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(this.f18837b)) {
            sb.append("unit_id=");
            sb.append(this.f18837b);
            sb.append(C7198a.i.f17665c);
        }
        if (!TextUtils.isEmpty(this.f18838c)) {
            sb.append("cid=");
            sb.append(this.f18838c);
            sb.append(C7198a.i.f17665c);
        }
        if (!TextUtils.isEmpty(this.f18839d)) {
            sb.append("rid=");
            sb.append(this.f18839d);
            sb.append(C7198a.i.f17665c);
        }
        if (!TextUtils.isEmpty(this.f18840e)) {
            sb.append("rid_n=");
            sb.append(this.f18840e);
            sb.append(C7198a.i.f17665c);
        }
        if (!TextUtils.isEmpty(this.f18841f)) {
            sb.append("creative_id=");
            sb.append(this.f18841f);
            sb.append(C7198a.i.f17665c);
        }
        if (!TextUtils.isEmpty(this.f18842g)) {
            sb.append("reason=");
            sb.append(this.f18842g);
            sb.append(C7198a.i.f17665c);
        }
        if (this.f18843h != 0) {
            sb.append("result=");
            sb.append(this.f18843h);
            sb.append(C7198a.i.f17665c);
        }
        if (this.f18844i) {
            sb.append("hb=1&");
        }
        if (this.f18845j != 0) {
            sb.append("close_type=");
            sb.append(this.f18845j);
            sb.append(C7198a.i.f17665c);
        }
        sb.append("network_type=");
        sb.append(C7748w.m26456r(C7535b.m25216d().m25238g()));
        sb.append(C7198a.i.f17665c);
        if (!TextUtils.isEmpty(this.f18836a)) {
            sb.append("key=");
            sb.append(this.f18836a);
        }
        return sb.toString();
    }
}
