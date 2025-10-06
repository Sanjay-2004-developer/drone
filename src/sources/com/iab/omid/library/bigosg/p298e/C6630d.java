package com.iab.omid.library.bigosg.p298e;

import android.text.TextUtils;
import com.iab.omid.library.bigosg.p294b.C6615l;

/* renamed from: com.iab.omid.library.bigosg.e.d */
/* loaded from: classes3.dex */
public final class C6630d {
    /* renamed from: a */
    public static void m19520a(C6615l c6615l) {
        if (c6615l.f13937e) {
            throw new IllegalStateException("AdSession is finished");
        }
    }

    /* renamed from: a */
    public static void m19521a(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: a */
    public static void m19522a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(str2);
        }
    }

    /* renamed from: b */
    public static void m19523b(C6615l c6615l) {
        m19525d(c6615l);
        m19520a(c6615l);
    }

    /* renamed from: c */
    public static void m19524c(C6615l c6615l) {
        if (!c6615l.m19477g()) {
            throw new IllegalStateException("Impression event is not expected from the Native AdSession");
        }
    }

    /* renamed from: d */
    private static void m19525d(C6615l c6615l) {
        if (!c6615l.f13936d) {
            throw new IllegalStateException("AdSession is not started");
        }
    }
}
