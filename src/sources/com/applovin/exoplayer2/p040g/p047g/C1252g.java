package com.applovin.exoplayer2.p040g.p047g;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.p063l.C1390ag;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.g.g.g */
/* loaded from: classes.dex */
public final class C1252g extends AbstractC1247b {
    public static final Parcelable.Creator<C1252g> CREATOR = new Parcelable.Creator<C1252g>() { // from class: com.applovin.exoplayer2.g.g.g.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public C1252g createFromParcel(Parcel parcel) {
            return new C1252g(parcel.readLong(), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dI, reason: merged with bridge method [inline-methods] */
        public C1252g[] newArray(int i2) {
            return new C1252g[i2];
        }
    };

    /* renamed from: KK */
    public final long f4073KK;

    /* renamed from: KL */
    public final long f4074KL;

    private C1252g(long j2, long j3) {
        this.f4073KK = j2;
        this.f4074KL = j3;
    }

    /* renamed from: b */
    static C1252g m4874b(C1417y c1417y, long j2, C1390ag c1390ag) {
        long m4875e = m4875e(c1417y, j2);
        return new C1252g(m4875e, c1390ag.m5833br(m4875e));
    }

    /* renamed from: e */
    static long m4875e(C1417y c1417y, long j2) {
        long m6098po = c1417y.m6098po();
        return (128 & m6098po) != 0 ? 8589934591L & ((((m6098po & 1) << 32) | c1417y.m6105pv()) + j2) : C7963C.TIME_UNSET;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f4073KK);
        parcel.writeLong(this.f4074KL);
    }
}
