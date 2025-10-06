package com.facebook.ads.redexgen.p284X;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.1O */
/* loaded from: assets/audience_network.dex */
public final class C33941O implements Serializable {
    public static final long serialVersionUID = -2102939945352398575L;
    public long A00;
    public final List<String> A01;

    public C33941O(List<String> screenshots, long j2) {
        this.A01 = screenshots;
        this.A00 = j2;
    }

    public final long A00() {
        return this.A00;
    }

    public final List<String> A01() {
        return Collections.unmodifiableList(this.A01);
    }
}
