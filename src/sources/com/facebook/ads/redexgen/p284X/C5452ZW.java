package com.facebook.ads.redexgen.p284X;

import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* renamed from: com.facebook.ads.redexgen.X.ZW */
/* loaded from: assets/audience_network.dex */
public class C5452ZW<K, V> extends AbstractC34802m<K, V> {
    public final /* synthetic */ C5451ZV A00;

    public C5452ZW(C5451ZV c5451zv) {
        this.A00 = c5451zv;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC34802m
    public final int A04() {
        return ((C34832p) this.A00).A00;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC34802m
    public final int A05(Object obj) {
        return this.A00.A08(obj);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC34802m
    public final int A06(Object obj) {
        return this.A00.A07(obj);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC34802m
    public final Map<K, V> A07() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC34802m
    public final Object A0B(int i2, int i3) {
        return this.A00.A02[(i2 << 1) + i3];
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC34802m
    public final V A0C(int i2, V value) {
        return this.A00.A0C(i2, value);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC34802m
    public final void A0D() {
        this.A00.clear();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC34802m
    public final void A0E(int i2) {
        this.A00.A0A(i2);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC34802m
    public final void A0F(K key, V value) {
        this.A00.put(key, value);
    }
}
