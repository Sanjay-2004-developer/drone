package com.applovin.exoplayer2.p040g.p043c;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.C0885ac;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.constants.C7198a;

/* renamed from: com.applovin.exoplayer2.g.c.b */
/* loaded from: classes.dex */
public final class C1221b implements C1212a.a {
    public static final Parcelable.Creator<C1221b> CREATOR = new Parcelable.Creator<C1221b>() { // from class: com.applovin.exoplayer2.g.c.b.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public C1221b createFromParcel(Parcel parcel) {
            return new C1221b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dj, reason: merged with bridge method [inline-methods] */
        public C1221b[] newArray(int i2) {
            return new C1221b[i2];
        }
    };

    /* renamed from: Jn */
    public final String f3956Jn;

    /* renamed from: Jx */
    public final String f3957Jx;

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

    public C1221b(String str, String str2) {
        this.f3957Jx = str;
        this.f3956Jn = str2;
    }

    C1221b(Parcel parcel) {
        this.f3957Jx = (String) C1392ai.m5848R(parcel.readString());
        this.f3956Jn = (String) C1392ai.m5848R(parcel.readString());
    }

    @Override // com.applovin.exoplayer2.p040g.C1212a.a
    /* renamed from: F */
    public void mo4758F(C0885ac.a aVar) {
        String str = this.f3957Jx;
        str.hashCode();
        switch (str) {
            case "ALBUM":
                aVar.m2528c(this.f3956Jn);
                break;
            case "TITLE":
                aVar.m2519a(this.f3956Jn);
                break;
            case "DESCRIPTION":
                aVar.m2539g(this.f3956Jn);
                break;
            case "ALBUMARTIST":
                aVar.m2532d(this.f3956Jn);
                break;
            case "ARTIST":
                aVar.m2524b(this.f3956Jn);
                break;
        }
    }

    public String toString() {
        return "VC: " + this.f3957Jx + C7198a.i.f17663b + this.f3956Jn;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1221b c1221b = (C1221b) obj;
        return this.f3957Jx.equals(c1221b.f3957Jx) && this.f3956Jn.equals(c1221b.f3956Jn);
    }

    public int hashCode() {
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f3957Jx.hashCode()) * 31) + this.f3956Jn.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f3957Jx);
        parcel.writeString(this.f3956Jn);
    }
}
