package com.mbridge.msdk.mbbanner.common.p363a;

import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7748w;

/* compiled from: BannerReportData.java */
/* renamed from: com.mbridge.msdk.mbbanner.common.a.a */
/* loaded from: classes3.dex */
public final class C7788a {

    /* renamed from: a */
    private String f21432a;

    /* renamed from: b */
    private String f21433b;

    /* renamed from: c */
    private String f21434c;

    /* renamed from: d */
    private String f21435d;

    /* renamed from: e */
    private String f21436e;

    /* renamed from: f */
    private String f21437f;

    /* renamed from: g */
    private String f21438g;

    /* renamed from: h */
    private int f21439h;

    /* renamed from: i */
    private boolean f21440i;

    /* renamed from: a */
    public final C7788a m26670a(boolean z) {
        this.f21440i = z;
        return this;
    }

    private C7788a() {
    }

    /* renamed from: a */
    public static C7788a m26667a() {
        return new C7788a();
    }

    /* renamed from: a */
    public final C7788a m26669a(String str) {
        this.f21432a = str;
        return this;
    }

    /* renamed from: b */
    public final C7788a m26671b(String str) {
        this.f21433b = str;
        return this;
    }

    /* renamed from: c */
    public final C7788a m26673c(String str) {
        this.f21434c = str;
        return this;
    }

    /* renamed from: d */
    public final C7788a m26674d(String str) {
        this.f21436e = str;
        return this;
    }

    /* renamed from: e */
    public final C7788a m26675e(String str) {
        this.f21435d = str;
        return this;
    }

    /* renamed from: f */
    public final C7788a m26676f(String str) {
        this.f21437f = str;
        return this;
    }

    /* renamed from: g */
    public final C7788a m26677g(String str) {
        this.f21438g = str;
        return this;
    }

    /* renamed from: a */
    public final C7788a m26668a(int i2) {
        this.f21439h = i2;
        return this;
    }

    /* renamed from: b */
    public final String m26672b() {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(this.f21433b)) {
            sb.append("unit_id=");
            sb.append(this.f21433b);
            sb.append(C7198a.i.f17665c);
        }
        if (!TextUtils.isEmpty(this.f21434c)) {
            sb.append("cid=");
            sb.append(this.f21434c);
            sb.append(C7198a.i.f17665c);
        }
        if (!TextUtils.isEmpty(this.f21435d)) {
            sb.append("rid=");
            sb.append(this.f21435d);
            sb.append(C7198a.i.f17665c);
        }
        if (!TextUtils.isEmpty(this.f21436e)) {
            sb.append("rid_n=");
            sb.append(this.f21436e);
            sb.append(C7198a.i.f17665c);
        }
        if (!TextUtils.isEmpty(this.f21437f)) {
            sb.append("creative_id=");
            sb.append(this.f21437f);
            sb.append(C7198a.i.f17665c);
        }
        if (!TextUtils.isEmpty(this.f21438g)) {
            sb.append("reason=");
            sb.append(this.f21438g);
            sb.append(C7198a.i.f17665c);
        }
        if (this.f21439h != 0) {
            sb.append("result=");
            sb.append(this.f21439h);
            sb.append(C7198a.i.f17665c);
        }
        if (this.f21440i) {
            sb.append("hb=1&");
        }
        sb.append("network_type=");
        sb.append(C7748w.m26456r(C7535b.m25216d().m25238g()));
        sb.append(C7198a.i.f17665c);
        if (!TextUtils.isEmpty(this.f21432a)) {
            sb.append("key=");
            sb.append(this.f21432a);
        }
        return sb.toString();
    }
}
