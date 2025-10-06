package com.applovin.exoplayer2.p040g.p046f;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.C0885ac;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.common.p026b.C1003d;
import com.applovin.exoplayer2.p040g.C1212a;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: com.applovin.exoplayer2.g.f.b */
/* loaded from: classes.dex */
public final class C1242b implements C1212a.a {
    public static final Parcelable.Creator<C1242b> CREATOR = new Parcelable.Creator<C1242b>() { // from class: com.applovin.exoplayer2.g.f.b.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public C1242b createFromParcel(Parcel parcel) {
            return new C1242b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dA, reason: merged with bridge method [inline-methods] */
        public C1242b[] newArray(int i2) {
            return new C1242b[i2];
        }
    };

    /* renamed from: Ke */
    public final long f4025Ke;

    /* renamed from: Kf */
    public final long f4026Kf;

    /* renamed from: Kg */
    public final long f4027Kg;

    /* renamed from: Kh */
    public final long f4028Kh;

    /* renamed from: wy */
    public final long f4029wy;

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

    public C1242b(long j2, long j3, long j4, long j5, long j6) {
        this.f4025Ke = j2;
        this.f4026Kf = j3;
        this.f4029wy = j4;
        this.f4027Kg = j5;
        this.f4028Kh = j6;
    }

    private C1242b(Parcel parcel) {
        this.f4025Ke = parcel.readLong();
        this.f4026Kf = parcel.readLong();
        this.f4029wy = parcel.readLong();
        this.f4027Kg = parcel.readLong();
        this.f4028Kh = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1242b c1242b = (C1242b) obj;
        return this.f4025Ke == c1242b.f4025Ke && this.f4026Kf == c1242b.f4026Kf && this.f4029wy == c1242b.f4029wy && this.f4027Kg == c1242b.f4027Kg && this.f4028Kh == c1242b.f4028Kh;
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + C1003d.m3601ae(this.f4025Ke)) * 31) + C1003d.m3601ae(this.f4026Kf)) * 31) + C1003d.m3601ae(this.f4029wy)) * 31) + C1003d.m3601ae(this.f4027Kg)) * 31) + C1003d.m3601ae(this.f4028Kh);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f4025Ke + ", photoSize=" + this.f4026Kf + ", photoPresentationTimestampUs=" + this.f4029wy + ", videoStartPosition=" + this.f4027Kg + ", videoSize=" + this.f4028Kh;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f4025Ke);
        parcel.writeLong(this.f4026Kf);
        parcel.writeLong(this.f4029wy);
        parcel.writeLong(this.f4027Kg);
        parcel.writeLong(this.f4028Kh);
    }
}
