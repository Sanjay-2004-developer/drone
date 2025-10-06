package com.applovin.exoplayer2.p040g.p046f;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.C0885ac;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.common.p026b.C1001b;
import com.applovin.exoplayer2.p040g.C1212a;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: com.applovin.exoplayer2.g.f.d */
/* loaded from: classes.dex */
public final class C1244d implements C1212a.a {
    public static final Parcelable.Creator<C1244d> CREATOR = new Parcelable.Creator<C1244d>() { // from class: com.applovin.exoplayer2.g.f.d.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: y, reason: merged with bridge method [inline-methods] */
        public C1244d createFromParcel(Parcel parcel) {
            return new C1244d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dD, reason: merged with bridge method [inline-methods] */
        public C1244d[] newArray(int i2) {
            return new C1244d[i2];
        }
    };

    /* renamed from: Km */
    public final float f4035Km;

    /* renamed from: Kn */
    public final int f4036Kn;

    @Override // com.applovin.exoplayer2.p040g.C1212a.a
    /* renamed from: F */
    public /* synthetic */ void mo4758F(C0885ac.a aVar) {
        C1212a.a.CC.$default$F(this, aVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.applovin.exoplayer2.p040g.C1212a.a
    /* renamed from: kE */
    public /* synthetic */ C1468v mo4759kE() {
        return C1212a.a.CC.$default$kE(this);
    }

    @Override // com.applovin.exoplayer2.p040g.C1212a.a
    /* renamed from: kF */
    public /* synthetic */ byte[] mo4760kF() {
        return C1212a.a.CC.$default$kF(this);
    }

    public C1244d(float f2, int i2) {
        this.f4035Km = f2;
        this.f4036Kn = i2;
    }

    private C1244d(Parcel parcel) {
        this.f4035Km = parcel.readFloat();
        this.f4036Kn = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1244d c1244d = (C1244d) obj;
        return this.f4035Km == c1244d.f4035Km && this.f4036Kn == c1244d.f4036Kn;
    }

    public int hashCode() {
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + C1001b.m3587n(this.f4035Km)) * 31) + this.f4036Kn;
    }

    public String toString() {
        return "smta: captureFrameRate=" + this.f4035Km + ", svcTemporalLayerCount=" + this.f4036Kn;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeFloat(this.f4035Km);
        parcel.writeInt(this.f4036Kn);
    }
}
