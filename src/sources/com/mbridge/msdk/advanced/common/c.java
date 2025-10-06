package com.mbridge.msdk.advanced.common;

import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.tools.w;

/* compiled from: ReportData.java */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private String f12185a;

    /* renamed from: b, reason: collision with root package name */
    private String f12186b;

    /* renamed from: c, reason: collision with root package name */
    private String f12187c;

    /* renamed from: d, reason: collision with root package name */
    private String f12188d;

    /* renamed from: e, reason: collision with root package name */
    private String f12189e;

    /* renamed from: f, reason: collision with root package name */
    private String f12190f;

    /* renamed from: g, reason: collision with root package name */
    private String f12191g;

    /* renamed from: h, reason: collision with root package name */
    private int f12192h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f12193i;

    /* renamed from: j, reason: collision with root package name */
    private int f12194j;

    public final c a(boolean z) {
        this.f12193i = z;
        return this;
    }

    private c() {
    }

    public static c a() {
        return new c();
    }

    public final c a(String str) {
        this.f12185a = str;
        return this;
    }

    public final void a(int i2) {
        this.f12194j = i2;
    }

    public final c b(String str) {
        this.f12186b = str;
        return this;
    }

    public final c c(String str) {
        this.f12187c = str;
        return this;
    }

    public final c d(String str) {
        this.f12188d = str;
        return this;
    }

    public final c e(String str) {
        this.f12190f = str;
        return this;
    }

    public final c f(String str) {
        this.f12191g = str;
        return this;
    }

    public final c b(int i2) {
        this.f12192h = i2;
        return this;
    }

    public final c g(String str) {
        this.f12189e = str;
        return this;
    }

    public final String b() {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(this.f12186b)) {
            sb.append("unit_id=");
            sb.append(this.f12186b);
            sb.append(a.i.f11174c);
        }
        if (!TextUtils.isEmpty(this.f12187c)) {
            sb.append("cid=");
            sb.append(this.f12187c);
            sb.append(a.i.f11174c);
        }
        if (!TextUtils.isEmpty(this.f12188d)) {
            sb.append("rid=");
            sb.append(this.f12188d);
            sb.append(a.i.f11174c);
        }
        if (!TextUtils.isEmpty(this.f12189e)) {
            sb.append("rid_n=");
            sb.append(this.f12189e);
            sb.append(a.i.f11174c);
        }
        if (!TextUtils.isEmpty(this.f12190f)) {
            sb.append("creative_id=");
            sb.append(this.f12190f);
            sb.append(a.i.f11174c);
        }
        if (!TextUtils.isEmpty(this.f12191g)) {
            sb.append("reason=");
            sb.append(this.f12191g);
            sb.append(a.i.f11174c);
        }
        if (this.f12192h != 0) {
            sb.append("result=");
            sb.append(this.f12192h);
            sb.append(a.i.f11174c);
        }
        if (this.f12193i) {
            sb.append("hb=1&");
        }
        if (this.f12194j != 0) {
            sb.append("close_type=");
            sb.append(this.f12194j);
            sb.append(a.i.f11174c);
        }
        sb.append("network_type=");
        sb.append(w.r(com.mbridge.msdk.foundation.controller.b.d().g()));
        sb.append(a.i.f11174c);
        if (!TextUtils.isEmpty(this.f12185a)) {
            sb.append("key=");
            sb.append(this.f12185a);
        }
        return sb.toString();
    }
}
