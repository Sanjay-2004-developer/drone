package com.facebook.ads.redexgen.p284X;

import android.database.ContentObserver;
import android.os.Handler;

/* renamed from: com.facebook.ads.redexgen.X.Pi */
/* loaded from: assets/audience_network.dex */
public final class C4851Pi extends ContentObserver {
    public final C4857Po A00;

    public C4851Pi(Handler handler, C4857Po c4857Po) {
        super(handler);
        this.A00 = c4857Po;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        return false;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.A00.A0Z();
    }
}
