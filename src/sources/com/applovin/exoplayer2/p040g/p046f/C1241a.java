package com.applovin.exoplayer2.p040g.p046f;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.C0885ac;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.g.f.a */
/* loaded from: classes.dex */
public final class C1241a implements C1212a.a {
    public static final Parcelable.Creator<C1241a> CREATOR = new Parcelable.Creator<C1241a>() { // from class: com.applovin.exoplayer2.g.f.a.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public C1241a createFromParcel(Parcel parcel) {
            return new C1241a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dz, reason: merged with bridge method [inline-methods] */
        public C1241a[] newArray(int i2) {
            return new C1241a[i2];
        }
    };

    /* renamed from: Jx */
    public final String f4021Jx;

    /* renamed from: Kb */
    public final byte[] f4022Kb;

    /* renamed from: Kc */
    public final int f4023Kc;

    /* renamed from: Kd */
    public final int f4024Kd;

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

    public C1241a(String str, byte[] bArr, int i2, int i3) {
        this.f4021Jx = str;
        this.f4022Kb = bArr;
        this.f4023Kc = i2;
        this.f4024Kd = i3;
    }

    private C1241a(Parcel parcel) {
        this.f4021Jx = (String) C1392ai.m5848R(parcel.readString());
        this.f4022Kb = (byte[]) C1392ai.m5848R(parcel.createByteArray());
        this.f4023Kc = parcel.readInt();
        this.f4024Kd = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1241a c1241a = (C1241a) obj;
        return this.f4021Jx.equals(c1241a.f4021Jx) && Arrays.equals(this.f4022Kb, c1241a.f4022Kb) && this.f4023Kc == c1241a.f4023Kc && this.f4024Kd == c1241a.f4024Kd;
    }

    public int hashCode() {
        return ((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f4021Jx.hashCode()) * 31) + Arrays.hashCode(this.f4022Kb)) * 31) + this.f4023Kc) * 31) + this.f4024Kd;
    }

    public String toString() {
        return "mdta: key=" + this.f4021Jx;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f4021Jx);
        parcel.writeByteArray(this.f4022Kb);
        parcel.writeInt(this.f4023Kc);
        parcel.writeInt(this.f4024Kd);
    }
}
