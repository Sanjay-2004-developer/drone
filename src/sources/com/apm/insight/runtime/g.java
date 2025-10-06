package com.apm.insight.runtime;

import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.q;
import java.util.Comparator;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static final Comparator<a> f1296a = new Comparator<a>() { // from class: com.apm.insight.runtime.g.1
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final int compare(a aVar, a aVar2) {
            int i2 = aVar.f1299b + aVar.f1300c;
            int i3 = aVar2.f1299b + aVar2.f1300c;
            if (i2 != i3) {
                return i2 > i3 ? -1 : 1;
            }
            return 0;
        }
    };

    /* renamed from: b, reason: collision with root package name */
    private static byte[] f1297b = new byte[4096];

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public String f1298a = "unknown";

        /* renamed from: b, reason: collision with root package name */
        public int f1299b;

        /* renamed from: c, reason: collision with root package name */
        public int f1300c;

        a() {
        }
    }

    public static long a(int i2) {
        return NativeImpl.c(i2) * q.a.a();
    }
}
