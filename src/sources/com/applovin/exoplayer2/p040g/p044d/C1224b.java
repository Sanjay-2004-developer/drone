package com.applovin.exoplayer2.p040g.p044d;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.C0885ac;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: com.applovin.exoplayer2.g.d.b */
/* loaded from: classes.dex */
public final class C1224b implements C1212a.a {
    public static final Parcelable.Creator<C1224b> CREATOR = new Parcelable.Creator<C1224b>() { // from class: com.applovin.exoplayer2.g.d.b.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C1224b createFromParcel(Parcel parcel) {
            return new C1224b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dk, reason: merged with bridge method [inline-methods] */
        public C1224b[] newArray(int i2) {
            return new C1224b[i2];
        }
    };

    /* renamed from: JB */
    public final String f3962JB;

    /* renamed from: JC */
    public final boolean f3963JC;

    /* renamed from: JD */
    public final int f3964JD;

    /* renamed from: Jj */
    public final String f3965Jj;

    /* renamed from: dv */
    public final int f3966dv;
    public final String name;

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

    /* JADX WARN: Removed duplicated region for block: B:12:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0061  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.applovin.exoplayer2.p040g.p044d.C1224b m4778c(java.util.Map<java.lang.String, java.util.List<java.lang.String>> r14) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p040g.p044d.C1224b.m4778c(java.util.Map):com.applovin.exoplayer2.g.d.b");
    }

    public C1224b(int i2, String str, String str2, String str3, boolean z, int i3) {
        C1383a.checkArgument(i3 == -1 || i3 > 0);
        this.f3966dv = i2;
        this.f3962JB = str;
        this.name = str2;
        this.f3965Jj = str3;
        this.f3963JC = z;
        this.f3964JD = i3;
    }

    C1224b(Parcel parcel) {
        this.f3966dv = parcel.readInt();
        this.f3962JB = parcel.readString();
        this.name = parcel.readString();
        this.f3965Jj = parcel.readString();
        this.f3963JC = C1392ai.m5844K(parcel);
        this.f3964JD = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1224b c1224b = (C1224b) obj;
        return this.f3966dv == c1224b.f3966dv && C1392ai.m5926r(this.f3962JB, c1224b.f3962JB) && C1392ai.m5926r(this.name, c1224b.name) && C1392ai.m5926r(this.f3965Jj, c1224b.f3965Jj) && this.f3963JC == c1224b.f3963JC && this.f3964JD == c1224b.f3964JD;
    }

    public int hashCode() {
        int i2 = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f3966dv) * 31;
        String str = this.f3962JB;
        int hashCode = (i2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.name;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f3965Jj;
        return ((((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f3963JC ? 1 : 0)) * 31) + this.f3964JD;
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.name + "\", genre=\"" + this.f3962JB + "\", bitrate=" + this.f3966dv + ", metadataInterval=" + this.f3964JD;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f3966dv);
        parcel.writeString(this.f3962JB);
        parcel.writeString(this.name);
        parcel.writeString(this.f3965Jj);
        C1392ai.m5863a(parcel, this.f3963JC);
        parcel.writeInt(this.f3964JD);
    }
}
