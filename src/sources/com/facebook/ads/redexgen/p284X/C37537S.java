package com.facebook.ads.redexgen.p284X;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.facebook.ads.redexgen.X.7S */
/* loaded from: assets/audience_network.dex */
public class C37537S extends ContextWrapper {
    public final InterfaceC37557U A00;
    public final AtomicReference<String> A01;

    public C37537S(Context context, InterfaceC37557U interfaceC37557U) {
        super(context.getApplicationContext());
        this.A01 = new AtomicReference<>();
        this.A00 = interfaceC37557U;
    }

    public final InterfaceC37066U A00() {
        return this.A00.A6G();
    }

    public final C5370Y9 A01() {
        return this.A00.A7j(this);
    }

    public final InterfaceC37547T A02() {
        return this.A00.A65(this);
    }

    public final InterfaceC37567V A03() {
        return this.A00.A6o(this);
    }

    public final InterfaceC37587X A04() {
        return this.A00.A7i(this);
    }

    public final InterfaceC37597Y A05() {
        return this.A00.A7y();
    }

    public final InterfaceC37707j A06() {
        return this.A00.A6d(this);
    }

    public final InterfaceC37837w A07() {
        return this.A00.A6e(this);
    }

    public final C38098N A08() {
        return this.A00.A7q();
    }

    public final InterfaceC4419If A09() {
        return this.A00.A5q(A01());
    }

    public final InterfaceC4431Ir A0A() {
        return this.A00.A7k(A01());
    }

    public final String A0B() {
        return this.A01.get();
    }

    public final void A0C(String str) {
        this.A01.set(str);
    }
}
