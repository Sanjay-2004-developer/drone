package com.applovin.exoplayer2.p040g.p047g;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1417y;

/* renamed from: com.applovin.exoplayer2.g.g.a */
/* loaded from: classes.dex */
public final class C1246a extends AbstractC1247b {
    public static final Parcelable.Creator<C1246a> CREATOR = new Parcelable.Creator<C1246a>() { // from class: com.applovin.exoplayer2.g.g.a.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: z, reason: merged with bridge method [inline-methods] */
        public C1246a createFromParcel(Parcel parcel) {
            return new C1246a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dE, reason: merged with bridge method [inline-methods] */
        public C1246a[] newArray(int i2) {
            return new C1246a[i2];
        }
    };

    /* renamed from: Ko */
    public final long f4037Ko;

    /* renamed from: Kp */
    public final long f4038Kp;

    /* renamed from: Kq */
    public final byte[] f4039Kq;

    private C1246a(long j2, byte[] bArr, long j3) {
        this.f4037Ko = j3;
        this.f4038Kp = j2;
        this.f4039Kq = bArr;
    }

    private C1246a(Parcel parcel) {
        this.f4037Ko = parcel.readLong();
        this.f4038Kp = parcel.readLong();
        this.f4039Kq = (byte[]) C1392ai.m5848R(parcel.createByteArray());
    }

    /* renamed from: a */
    static C1246a m4851a(C1417y c1417y, int i2, long j2) {
        long m6105pv = c1417y.m6105pv();
        int i3 = i2 - 4;
        byte[] bArr = new byte[i3];
        c1417y.m6110r(bArr, 0, i3);
        return new C1246a(m6105pv, bArr, j2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f4037Ko);
        parcel.writeLong(this.f4038Kp);
        parcel.writeByteArray(this.f4039Kq);
    }
}
