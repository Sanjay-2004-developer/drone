package com.applovin.exoplayer2.p027d;

import com.applovin.exoplayer2.p024c.InterfaceC0940b;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.util.UUID;

/* renamed from: com.applovin.exoplayer2.d.n */
/* loaded from: classes.dex */
public final class C1077n implements InterfaceC0940b {

    /* renamed from: to */
    public static final boolean f2706to;

    /* renamed from: ey */
    public final UUID f2707ey;

    /* renamed from: su */
    public final byte[] f2708su;

    /* renamed from: tp */
    public final boolean f2709tp;

    static {
        f2706to = "Amazon".equals(C1392ai.acX) && ("AFTM".equals(C1392ai.acY) || "AFTB".equals(C1392ai.acY));
    }

    public C1077n(UUID uuid, byte[] bArr, boolean z) {
        this.f2707ey = uuid;
        this.f2708su = bArr;
        this.f2709tp = z;
    }
}
