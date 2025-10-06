package com.applovin.exoplayer2.g.g;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.y;

/* loaded from: classes.dex */
public final class a extends b {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.applovin.exoplayer2.g.g.a.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: z, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dE, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i2) {
            return new a[i2];
        }
    };
    public final long Ko;
    public final long Kp;
    public final byte[] Kq;

    private a(long j2, byte[] bArr, long j3) {
        this.Ko = j3;
        this.Kp = j2;
        this.Kq = bArr;
    }

    private a(Parcel parcel) {
        this.Ko = parcel.readLong();
        this.Kp = parcel.readLong();
        this.Kq = (byte[]) ai.R(parcel.createByteArray());
    }

    static a a(y yVar, int i2, long j2) {
        long pv = yVar.pv();
        int i3 = i2 - 4;
        byte[] bArr = new byte[i3];
        yVar.r(bArr, 0, i3);
        return new a(pv, bArr, j2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.Ko);
        parcel.writeLong(this.Kp);
        parcel.writeByteArray(this.Kq);
    }
}
