package com.applovin.exoplayer2.p028e.p031c;

import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p063l.C1417y;

/* renamed from: com.applovin.exoplayer2.e.c.d */
/* loaded from: classes.dex */
abstract class AbstractC1095d {

    /* renamed from: wl */
    protected final InterfaceC1194x f2827wl;

    /* renamed from: a */
    protected abstract boolean mo3888a(C1417y c1417y, long j2) throws C0891ai;

    /* renamed from: e */
    protected abstract boolean mo3889e(C1417y c1417y) throws C0891ai;

    /* renamed from: com.applovin.exoplayer2.e.c.d$a */
    public static final class a extends C0891ai {
        public a(String str) {
            super(str, null, false, 1);
        }
    }

    protected AbstractC1095d(InterfaceC1194x interfaceC1194x) {
        this.f2827wl = interfaceC1194x;
    }

    /* renamed from: b */
    public final boolean m3910b(C1417y c1417y, long j2) throws C0891ai {
        return mo3889e(c1417y) && mo3888a(c1417y, j2);
    }
}
