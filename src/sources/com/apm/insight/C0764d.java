package com.apm.insight;

import com.apm.insight.p014f.C0778a;
import com.apm.insight.p014f.C0779b;
import com.apm.insight.p020l.C0821j;
import com.apm.insight.runtime.C0869m;
import java.util.Map;

/* renamed from: com.apm.insight.d */
/* loaded from: classes.dex */
public class C0764d {
    public C0764d() {
        C0778a.m1381a();
    }

    /* renamed from: a */
    public void m1265a(String str) {
        m1266a(str, "EnsureNotReachHere", null);
    }

    /* renamed from: a */
    public void m1266a(String str, String str2, Map<String, String> map) {
        if (C0790i.m1488i().isEnsureEnable()) {
            C0779b.m1390a(Thread.currentThread().getStackTrace(), 5, str, str2, map);
        }
    }

    /* renamed from: a */
    public void m1267a(String str, Throwable th) {
        C0869m.m2088a(th, str);
    }

    /* renamed from: a */
    public void m1268a(Throwable th, String str) {
        if (m1269a(th)) {
            C0779b.m1385a(th, str, true);
        }
    }

    /* renamed from: a */
    public boolean m1269a(Throwable th) {
        return C0790i.m1488i().isEnsureEnable() && !C0821j.m1697a(th);
    }
}
