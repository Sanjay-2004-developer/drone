package com.apm.insight.p020l;

import android.app.ActivityManager;

/* renamed from: com.apm.insight.l.n */
/* loaded from: classes.dex */
public class C0825n {

    /* renamed from: a */
    static final a f1343a = new b();

    /* renamed from: com.apm.insight.l.n$a */
    private static class a {
        private a() {
        }

        /* renamed from: a */
        public long mo1730a(ActivityManager.MemoryInfo memoryInfo) {
            return 0L;
        }
    }

    /* renamed from: com.apm.insight.l.n$b */
    private static class b extends a {
        private b() {
            super();
        }

        @Override // com.apm.insight.p020l.C0825n.a
        /* renamed from: a */
        public long mo1730a(ActivityManager.MemoryInfo memoryInfo) {
            return memoryInfo.totalMem;
        }
    }

    /* renamed from: a */
    public static long m1729a(ActivityManager.MemoryInfo memoryInfo) {
        return f1343a.mo1730a(memoryInfo);
    }
}
