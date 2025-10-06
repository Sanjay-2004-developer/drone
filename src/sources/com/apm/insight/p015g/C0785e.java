package com.apm.insight.p015g;

import com.apm.insight.C0790i;
import com.apm.insight.p020l.C0829r;
import com.apm.insight.runtime.p021a.C0847b;

/* renamed from: com.apm.insight.g.e */
/* loaded from: classes.dex */
public class C0785e {
    /* renamed from: a */
    public static boolean m1428a(long j2) {
        if (C0829r.m1784a(2)) {
            return true;
        }
        if (C0829r.m1784a(1024)) {
            return false;
        }
        return (C0847b.m1973c() == -1 || j2 - C0847b.m1973c() <= C0790i.m1488i().getLaunchCrashInterval()) && !(C0790i.m1492m() && C0790i.m1495p() == 0);
    }
}
