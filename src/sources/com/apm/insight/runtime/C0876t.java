package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.C0790i;

/* renamed from: com.apm.insight.runtime.t */
/* loaded from: classes.dex */
public final class C0876t {

    /* renamed from: a */
    private String f1521a = null;

    /* renamed from: b */
    private int f1522b = -1;

    public C0876t(Context context) {
    }

    /* renamed from: a */
    public String m2185a() {
        if (!TextUtils.isEmpty(this.f1521a) && !"0".equals(this.f1521a)) {
            return this.f1521a;
        }
        String m2050d = C0790i.m1466a().m2050d();
        this.f1521a = m2050d;
        if (!TextUtils.isEmpty(m2050d) && !"0".equals(this.f1521a)) {
            return this.f1521a;
        }
        String m2169b = C0875s.m2157a().m2169b();
        this.f1521a = m2169b;
        return m2169b;
    }

    /* renamed from: a */
    public void m2186a(String str) {
        this.f1521a = str;
        C0875s.m2157a().m2171b(str);
    }

    /* renamed from: b */
    public boolean m2187b() {
        return this.f1521a != null;
    }
}
