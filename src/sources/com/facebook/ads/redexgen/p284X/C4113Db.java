package com.facebook.ads.redexgen.p284X;

import android.os.Parcel;

/* renamed from: com.facebook.ads.redexgen.X.Db */
/* loaded from: assets/audience_network.dex */
public final class C4113Db {
    public final int A00;
    public final long A01;

    public C4113Db(int i2, long j2) {
        this.A00 = i2;
        this.A01 = j2;
    }

    public /* synthetic */ C4113Db(int i2, long j2, C4112Da c4112Da) {
        this(i2, j2);
    }

    public static C4113Db A00(Parcel parcel) {
        return new C4113Db(parcel.readInt(), parcel.readLong());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02(Parcel parcel) {
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A01);
    }
}
