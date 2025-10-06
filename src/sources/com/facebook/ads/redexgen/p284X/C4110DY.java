package com.facebook.ads.redexgen.p284X;

import android.os.Parcel;

/* renamed from: com.facebook.ads.redexgen.X.DY */
/* loaded from: assets/audience_network.dex */
public final class C4110DY {
    public final int A00;
    public final long A01;
    public final long A02;

    public C4110DY(int i2, long j2, long j3) {
        this.A00 = i2;
        this.A02 = j2;
        this.A01 = j3;
    }

    public /* synthetic */ C4110DY(int i2, long j2, long j3, C4109DX c4109dx) {
        this(i2, j2, j3);
    }

    public static C4110DY A00(Parcel parcel) {
        return new C4110DY(parcel.readInt(), parcel.readLong(), parcel.readLong());
    }

    public final void A01(Parcel parcel) {
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A02);
        parcel.writeLong(this.A01);
    }
}
