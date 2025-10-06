package com.mbridge.msdk.mbbanner.common.a;

import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.tools.w;

/* compiled from: BannerReportData.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private String f14501a;

    /* renamed from: b, reason: collision with root package name */
    private String f14502b;

    /* renamed from: c, reason: collision with root package name */
    private String f14503c;

    /* renamed from: d, reason: collision with root package name */
    private String f14504d;

    /* renamed from: e, reason: collision with root package name */
    private String f14505e;

    /* renamed from: f, reason: collision with root package name */
    private String f14506f;

    /* renamed from: g, reason: collision with root package name */
    private String f14507g;

    /* renamed from: h, reason: collision with root package name */
    private int f14508h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f14509i;

    public final a a(boolean z) {
        this.f14509i = z;
        return this;
    }

    private a() {
    }

    public static a a() {
        return new a();
    }

    public final a a(String str) {
        this.f14501a = str;
        return this;
    }

    public final a b(String str) {
        this.f14502b = str;
        return this;
    }

    public final a c(String str) {
        this.f14503c = str;
        return this;
    }

    public final a d(String str) {
        this.f14505e = str;
        return this;
    }

    public final a e(String str) {
        this.f14504d = str;
        return this;
    }

    public final a f(String str) {
        this.f14506f = str;
        return this;
    }

    public final a g(String str) {
        this.f14507g = str;
        return this;
    }

    public final a a(int i2) {
        this.f14508h = i2;
        return this;
    }

    public final String b() {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(this.f14502b)) {
            sb.append("unit_id=");
            sb.append(this.f14502b);
            sb.append(a.i.f11174c);
        }
        if (!TextUtils.isEmpty(this.f14503c)) {
            sb.append("cid=");
            sb.append(this.f14503c);
            sb.append(a.i.f11174c);
        }
        if (!TextUtils.isEmpty(this.f14504d)) {
            sb.append("rid=");
            sb.append(this.f14504d);
            sb.append(a.i.f11174c);
        }
        if (!TextUtils.isEmpty(this.f14505e)) {
            sb.append("rid_n=");
            sb.append(this.f14505e);
            sb.append(a.i.f11174c);
        }
        if (!TextUtils.isEmpty(this.f14506f)) {
            sb.append("creative_id=");
            sb.append(this.f14506f);
            sb.append(a.i.f11174c);
        }
        if (!TextUtils.isEmpty(this.f14507g)) {
            sb.append("reason=");
            sb.append(this.f14507g);
            sb.append(a.i.f11174c);
        }
        if (this.f14508h != 0) {
            sb.append("result=");
            sb.append(this.f14508h);
            sb.append(a.i.f11174c);
        }
        if (this.f14509i) {
            sb.append("hb=1&");
        }
        sb.append("network_type=");
        sb.append(w.r(com.mbridge.msdk.foundation.controller.b.d().g()));
        sb.append(a.i.f11174c);
        if (!TextUtils.isEmpty(this.f14501a)) {
            sb.append("key=");
            sb.append(this.f14501a);
        }
        return sb.toString();
    }
}
