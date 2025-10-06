package com.apm.insight.runtime;

import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.C0873q;
import java.util.Comparator;

/* renamed from: com.apm.insight.runtime.g */
/* loaded from: classes.dex */
public class C0863g {

    /* renamed from: a */
    private static final Comparator<a> f1468a = new Comparator<a>() { // from class: com.apm.insight.runtime.g.1
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final int compare(a aVar, a aVar2) {
            int i2 = aVar.f1471b + aVar.f1472c;
            int i3 = aVar2.f1471b + aVar2.f1472c;
            if (i2 != i3) {
                return i2 > i3 ? -1 : 1;
            }
            return 0;
        }
    };

    /* renamed from: b */
    private static byte[] f1469b = new byte[4096];

    /* renamed from: com.apm.insight.runtime.g$a */
    public static class a {

        /* renamed from: a */
        public String f1470a = "unknown";

        /* renamed from: b */
        public int f1471b;

        /* renamed from: c */
        public int f1472c;

        a() {
        }
    }

    /* renamed from: a */
    public static long m2068a(int i2) {
        return NativeImpl.m1854c(i2) * C0873q.a.m2148a();
    }
}
