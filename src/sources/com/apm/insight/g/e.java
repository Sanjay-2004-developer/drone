package com.apm.insight.g;

import com.apm.insight.i;
import com.apm.insight.l.r;

/* loaded from: classes.dex */
public class e {
    public static boolean a(long j2) {
        if (r.a(2)) {
            return true;
        }
        if (r.a(1024)) {
            return false;
        }
        return (com.apm.insight.runtime.a.b.c() == -1 || j2 - com.apm.insight.runtime.a.b.c() <= i.i().getLaunchCrashInterval()) && !(i.m() && i.p() == 0);
    }
}
