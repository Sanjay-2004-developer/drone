package com.applovin.exoplayer2.p040g.p045e;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.g.e.j */
/* loaded from: classes.dex */
public final class C1236j extends AbstractC1234h {
    public static final Parcelable.Creator<C1236j> CREATOR = new Parcelable.Creator<C1236j>() { // from class: com.applovin.exoplayer2.g.e.j.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public C1236j createFromParcel(Parcel parcel) {
            return new C1236j(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dv, reason: merged with bridge method [inline-methods] */
        public C1236j[] newArray(int i2) {
            return new C1236j[i2];
        }
    };

    /* renamed from: JV */
    public final int f4001JV;

    /* renamed from: JW */
    public final int f4002JW;

    /* renamed from: JX */
    public final int f4003JX;

    /* renamed from: JY */
    public final int[] f4004JY;

    /* renamed from: JZ */
    public final int[] f4005JZ;

    @Override // com.applovin.exoplayer2.p040g.p045e.AbstractC1234h, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C1236j(int i2, int i3, int i4, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f4001JV = i2;
        this.f4002JW = i3;
        this.f4003JX = i4;
        this.f4004JY = iArr;
        this.f4005JZ = iArr2;
    }

    C1236j(Parcel parcel) {
        super("MLLT");
        this.f4001JV = parcel.readInt();
        this.f4002JW = parcel.readInt();
        this.f4003JX = parcel.readInt();
        this.f4004JY = (int[]) C1392ai.m5848R(parcel.createIntArray());
        this.f4005JZ = (int[]) C1392ai.m5848R(parcel.createIntArray());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1236j c1236j = (C1236j) obj;
        return this.f4001JV == c1236j.f4001JV && this.f4002JW == c1236j.f4002JW && this.f4003JX == c1236j.f4003JX && Arrays.equals(this.f4004JY, c1236j.f4004JY) && Arrays.equals(this.f4005JZ, c1236j.f4005JZ);
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f4001JV) * 31) + this.f4002JW) * 31) + this.f4003JX) * 31) + Arrays.hashCode(this.f4004JY)) * 31) + Arrays.hashCode(this.f4005JZ);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f4001JV);
        parcel.writeInt(this.f4002JW);
        parcel.writeInt(this.f4003JX);
        parcel.writeIntArray(this.f4004JY);
        parcel.writeIntArray(this.f4005JZ);
    }
}
