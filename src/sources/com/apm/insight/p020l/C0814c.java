package com.apm.insight.p020l;

import android.os.Debug;

/* renamed from: com.apm.insight.l.c */
/* loaded from: classes.dex */
public class C0814c {

    /* renamed from: a */
    static final a f1325a = new b();

    /* renamed from: com.apm.insight.l.c$a */
    private static class a {
        private a() {
        }

        /* renamed from: a */
        public int mo1641a(Debug.MemoryInfo memoryInfo) {
            return -1;
        }

        /* renamed from: b */
        public int mo1642b(Debug.MemoryInfo memoryInfo) {
            return -1;
        }

        /* renamed from: c */
        public int mo1643c(Debug.MemoryInfo memoryInfo) {
            return -1;
        }
    }

    /* renamed from: com.apm.insight.l.c$b */
    private static class b extends a {
        private b() {
            super();
        }

        @Override // com.apm.insight.p020l.C0814c.a
        /* renamed from: a */
        public int mo1641a(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalPrivateClean();
        }

        @Override // com.apm.insight.p020l.C0814c.a
        /* renamed from: b */
        public int mo1642b(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalSharedClean();
        }

        @Override // com.apm.insight.p020l.C0814c.a
        /* renamed from: c */
        public int mo1643c(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalSwappablePss();
        }
    }

    /* renamed from: a */
    public static int m1638a(Debug.MemoryInfo memoryInfo) {
        return f1325a.mo1641a(memoryInfo);
    }

    /* renamed from: b */
    public static int m1639b(Debug.MemoryInfo memoryInfo) {
        return f1325a.mo1642b(memoryInfo);
    }

    /* renamed from: c */
    public static int m1640c(Debug.MemoryInfo memoryInfo) {
        return f1325a.mo1643c(memoryInfo);
    }
}
