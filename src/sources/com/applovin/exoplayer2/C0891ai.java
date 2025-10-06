package com.applovin.exoplayer2;

import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.ai */
/* loaded from: classes.dex */
public class C0891ai extends IOException {

    /* renamed from: gm */
    public final boolean f1774gm;

    /* renamed from: gn */
    public final int f1775gn;

    /* renamed from: b */
    public static C0891ai m2644b(String str, Throwable th) {
        return new C0891ai(str, th, true, 0);
    }

    /* renamed from: c */
    public static C0891ai m2645c(String str, Throwable th) {
        return new C0891ai(str, th, true, 1);
    }

    /* renamed from: p */
    public static C0891ai m2646p(String str) {
        return new C0891ai(str, null, false, 1);
    }

    protected C0891ai(String str, Throwable th, boolean z, int i2) {
        super(str, th);
        this.f1774gm = z;
        this.f1775gn = i2;
    }
}
