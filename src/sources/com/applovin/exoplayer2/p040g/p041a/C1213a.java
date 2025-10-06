package com.applovin.exoplayer2.p040g.p041a;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.C0885ac;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p063l.C1383a;

/* renamed from: com.applovin.exoplayer2.g.a.a */
/* loaded from: classes.dex */
public final class C1213a implements C1212a.a {
    public static final Parcelable.Creator<C1213a> CREATOR = new Parcelable.Creator<C1213a>() { // from class: com.applovin.exoplayer2.g.a.a.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C1213a createFromParcel(Parcel parcel) {
            return new C1213a(parcel.readInt(), (String) C1383a.checkNotNull(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dg, reason: merged with bridge method [inline-methods] */
        public C1213a[] newArray(int i2) {
            return new C1213a[i2];
        }
    };

    /* renamed from: Ji */
    public final int f3936Ji;

    /* renamed from: Jj */
    public final String f3937Jj;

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

    public C1213a(int i2, String str) {
        this.f3936Ji = i2;
        this.f3937Jj = str;
    }

    public String toString() {
        return "Ait(controlCode=" + this.f3936Ji + ",url=" + this.f3937Jj + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f3937Jj);
        parcel.writeInt(this.f3936Ji);
    }
}
