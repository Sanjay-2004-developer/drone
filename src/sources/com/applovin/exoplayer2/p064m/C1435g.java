package com.applovin.exoplayer2.p064m;

import android.view.Surface;
import com.applovin.exoplayer2.p039f.C1205h;
import com.applovin.exoplayer2.p039f.C1206i;

/* renamed from: com.applovin.exoplayer2.m.g */
/* loaded from: classes.dex */
public class C1435g extends C1205h {
    public final int adJ;
    public final boolean adK;

    public C1435g(Throwable th, C1206i c1206i, Surface surface) {
        super(th, c1206i);
        this.adJ = System.identityHashCode(surface);
        this.adK = surface == null || surface.isValid();
    }
}
