package com.facebook.ads.redexgen.p284X;

import android.content.SharedPreferences;

/* renamed from: com.facebook.ads.redexgen.X.Zd */
/* loaded from: assets/audience_network.dex */
public class C5459Zd implements InterfaceC34532L {
    public final SharedPreferences.Editor A00;

    public C5459Zd(SharedPreferences.Editor editor) {
        this.A00 = editor;
    }

    public final C5459Zd A00(String str, long j2) {
        this.A00.putLong(str, j2);
        return this;
    }

    public final C5459Zd A01(String str, String str2) {
        this.A00.putString(str, str2);
        return this;
    }

    public final void A02() {
        this.A00.apply();
    }
}
