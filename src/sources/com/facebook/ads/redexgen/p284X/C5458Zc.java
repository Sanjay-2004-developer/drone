package com.facebook.ads.redexgen.p284X;

import android.content.SharedPreferences;

/* renamed from: com.facebook.ads.redexgen.X.Zc */
/* loaded from: assets/audience_network.dex */
public final class C5458Zc implements InterfaceC34542M {
    public final SharedPreferences A00;

    public C5458Zc(SharedPreferences sharedPreferences) {
        this.A00 = sharedPreferences;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34542M
    public final C5459Zd A5N() {
        return new C5459Zd(this.A00.edit());
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34542M
    public final long A7C(String str, long j2) {
        return this.A00.getLong(str, j2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34542M
    public final String A7x(String str, String str2) {
        return this.A00.getString(str, str2);
    }
}
