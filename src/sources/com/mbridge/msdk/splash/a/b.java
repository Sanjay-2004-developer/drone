package com.mbridge.msdk.splash.a;

import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.tools.w;

/* compiled from: ReportData.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private String f15536a;

    /* renamed from: b, reason: collision with root package name */
    private String f15537b;

    /* renamed from: c, reason: collision with root package name */
    private String f15538c;

    /* renamed from: d, reason: collision with root package name */
    private String f15539d;

    /* renamed from: e, reason: collision with root package name */
    private String f15540e;

    /* renamed from: f, reason: collision with root package name */
    private String f15541f;

    /* renamed from: g, reason: collision with root package name */
    private String f15542g;

    /* renamed from: h, reason: collision with root package name */
    private int f15543h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f15544i;

    /* renamed from: j, reason: collision with root package name */
    private int f15545j;

    public final b a(boolean z) {
        this.f15544i = z;
        return this;
    }

    private b() {
    }

    public static b a() {
        return new b();
    }

    public final b a(String str) {
        this.f15536a = str;
        return this;
    }

    public final void a(int i2) {
        this.f15545j = i2;
    }

    public final b b(String str) {
        this.f15537b = str;
        return this;
    }

    public final b c(String str) {
        this.f15538c = str;
        return this;
    }

    public final b d(String str) {
        this.f15539d = str;
        return this;
    }

    public final b e(String str) {
        this.f15541f = str;
        return this;
    }

    public final b f(String str) {
        this.f15542g = str;
        return this;
    }

    public final b b(int i2) {
        this.f15543h = i2;
        return this;
    }

    public final b g(String str) {
        this.f15540e = str;
        return this;
    }

    public final String b() {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(this.f15537b)) {
            sb.append("unit_id=");
            sb.append(this.f15537b);
            sb.append(a.i.f11174c);
        }
        if (!TextUtils.isEmpty(this.f15538c)) {
            sb.append("cid=");
            sb.append(this.f15538c);
            sb.append(a.i.f11174c);
        }
        if (!TextUtils.isEmpty(this.f15539d)) {
            sb.append("rid=");
            sb.append(this.f15539d);
            sb.append(a.i.f11174c);
        }
        if (!TextUtils.isEmpty(this.f15540e)) {
            sb.append("rid_n=");
            sb.append(this.f15540e);
            sb.append(a.i.f11174c);
        }
        if (!TextUtils.isEmpty(this.f15541f)) {
            sb.append("creative_id=");
            sb.append(this.f15541f);
            sb.append(a.i.f11174c);
        }
        if (!TextUtils.isEmpty(this.f15542g)) {
            sb.append("reason=");
            sb.append(this.f15542g);
            sb.append(a.i.f11174c);
        }
        if (this.f15543h != 0) {
            sb.append("result=");
            sb.append(this.f15543h);
            sb.append(a.i.f11174c);
        }
        if (this.f15544i) {
            sb.append("hb=1&");
        }
        if (this.f15545j != 0) {
            sb.append("close_type=");
            sb.append(this.f15545j);
            sb.append(a.i.f11174c);
        }
        sb.append("network_type=");
        sb.append(w.r(com.mbridge.msdk.foundation.controller.b.d().g()));
        sb.append(a.i.f11174c);
        if (!TextUtils.isEmpty(this.f15536a)) {
            sb.append("key=");
            sb.append(this.f15536a);
        }
        return sb.toString();
    }
}
