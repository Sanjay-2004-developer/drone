package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    private String f1349a = null;

    /* renamed from: b, reason: collision with root package name */
    private int f1350b = -1;

    public t(Context context) {
    }

    public String a() {
        if (!TextUtils.isEmpty(this.f1349a) && !"0".equals(this.f1349a)) {
            return this.f1349a;
        }
        String d2 = com.apm.insight.i.a().d();
        this.f1349a = d2;
        if (!TextUtils.isEmpty(d2) && !"0".equals(this.f1349a)) {
            return this.f1349a;
        }
        String b2 = s.a().b();
        this.f1349a = b2;
        return b2;
    }

    public void a(String str) {
        this.f1349a = str;
        s.a().b(str);
    }

    public boolean b() {
        return this.f1349a != null;
    }
}
