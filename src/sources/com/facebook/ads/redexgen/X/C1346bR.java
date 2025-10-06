package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.bR, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1346bR {
    public final InterfaceC1350bV A00;
    public final String A01;
    public final Collection<C1361bg> A02;
    public final Collection<C1361bg> A03;
    public final List<Rect> A04;

    public C1346bR(String str, InterfaceC1350bV interfaceC1350bV, List<Rect> rects, Collection<C1361bg> collection, Collection<C1361bg> collection2) {
        this.A01 = str;
        this.A00 = interfaceC1350bV;
        this.A04 = new ArrayList(rects);
        this.A02 = collection;
        this.A03 = collection2;
    }
}
