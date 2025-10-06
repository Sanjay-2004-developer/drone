package com.iab.omid.library.amazon.utils;

import android.text.TextUtils;
import com.iab.omid.library.amazon.Omid;
import com.iab.omid.library.amazon.adsession.C6502a;
import com.iab.omid.library.amazon.adsession.CreativeType;
import com.iab.omid.library.amazon.adsession.ImpressionType;
import com.iab.omid.library.amazon.adsession.Owner;

/* renamed from: com.iab.omid.library.amazon.utils.g */
/* loaded from: classes3.dex */
public class C6531g {
    /* renamed from: a */
    public static void m19140a() {
        if (!Omid.isActive()) {
            throw new IllegalStateException("Method called before OM SDK activation");
        }
    }

    /* renamed from: a */
    public static void m19141a(Owner owner, CreativeType creativeType, ImpressionType impressionType) {
        if (owner == Owner.NONE) {
            throw new IllegalArgumentException("Impression owner is none");
        }
        if (creativeType == CreativeType.DEFINED_BY_JAVASCRIPT && owner == Owner.NATIVE) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        if (impressionType == ImpressionType.DEFINED_BY_JAVASCRIPT && owner == Owner.NATIVE) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
    }

    /* renamed from: a */
    public static void m19142a(C6502a c6502a) {
        m19148d(c6502a);
        m19146b(c6502a);
    }

    /* renamed from: a */
    public static void m19143a(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: a */
    public static void m19144a(String str, int i2, String str2) {
        if (str.length() > i2) {
            throw new IllegalArgumentException(str2);
        }
    }

    /* renamed from: a */
    public static void m19145a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(str2);
        }
    }

    /* renamed from: b */
    public static void m19146b(C6502a c6502a) {
        if (c6502a.m18989g()) {
            throw new IllegalStateException("AdSession is finished");
        }
    }

    /* renamed from: c */
    public static void m19147c(C6502a c6502a) {
        if (c6502a.m18992j()) {
            throw new IllegalStateException("AdSession is started");
        }
    }

    /* renamed from: d */
    private static void m19148d(C6502a c6502a) {
        if (!c6502a.m18992j()) {
            throw new IllegalStateException("AdSession is not started");
        }
    }

    /* renamed from: e */
    public static void m19149e(C6502a c6502a) {
        if (!c6502a.m18990h()) {
            throw new IllegalStateException("Impression event is not expected from the Native AdSession");
        }
    }

    /* renamed from: f */
    public static void m19150f(C6502a c6502a) {
        if (!c6502a.m18991i()) {
            throw new IllegalStateException("Cannot create MediaEvents for JavaScript AdSession");
        }
    }

    /* renamed from: g */
    public static void m19151g(C6502a c6502a) {
        if (c6502a.getAdSessionStatePublisher().m19097c() != null) {
            throw new IllegalStateException("AdEvents already exists for AdSession");
        }
    }

    /* renamed from: h */
    public static void m19152h(C6502a c6502a) {
        if (c6502a.getAdSessionStatePublisher().m19098d() != null) {
            throw new IllegalStateException("MediaEvents already exists for AdSession");
        }
    }
}
