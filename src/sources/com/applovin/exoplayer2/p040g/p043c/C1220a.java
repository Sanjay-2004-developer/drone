package com.applovin.exoplayer2.p040g.p043c;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.C0885ac;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.g.c.a */
/* loaded from: classes.dex */
public final class C1220a implements C1212a.a {
    public static final Parcelable.Creator<C1220a> CREATOR = new Parcelable.Creator<C1220a>() { // from class: com.applovin.exoplayer2.g.c.a.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C1220a createFromParcel(Parcel parcel) {
            return new C1220a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: di, reason: merged with bridge method [inline-methods] */
        public C1220a[] newArray(int i2) {
            return new C1220a[i2];
        }
    };

    /* renamed from: Jt */
    public final int f3949Jt;

    /* renamed from: Ju */
    public final int f3950Ju;

    /* renamed from: Jv */
    public final int f3951Jv;

    /* renamed from: Jw */
    public final byte[] f3952Jw;

    /* renamed from: dE */
    public final int f3953dE;

    /* renamed from: eg */
    public final String f3954eg;
    public final int height;

    /* renamed from: oc */
    public final String f3955oc;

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

    public C1220a(int i2, String str, String str2, int i3, int i4, int i5, int i6, byte[] bArr) {
        this.f3949Jt = i2;
        this.f3954eg = str;
        this.f3955oc = str2;
        this.f3953dE = i3;
        this.height = i4;
        this.f3950Ju = i5;
        this.f3951Jv = i6;
        this.f3952Jw = bArr;
    }

    C1220a(Parcel parcel) {
        this.f3949Jt = parcel.readInt();
        this.f3954eg = (String) C1392ai.m5848R(parcel.readString());
        this.f3955oc = (String) C1392ai.m5848R(parcel.readString());
        this.f3953dE = parcel.readInt();
        this.height = parcel.readInt();
        this.f3950Ju = parcel.readInt();
        this.f3951Jv = parcel.readInt();
        this.f3952Jw = (byte[]) C1392ai.m5848R(parcel.createByteArray());
    }

    @Override // com.applovin.exoplayer2.p040g.C1212a.a
    /* renamed from: F */
    public void mo4758F(C0885ac.a aVar) {
        aVar.m2521a(this.f3952Jw, this.f3949Jt);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f3954eg + ", description=" + this.f3955oc;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1220a c1220a = (C1220a) obj;
        return this.f3949Jt == c1220a.f3949Jt && this.f3954eg.equals(c1220a.f3954eg) && this.f3955oc.equals(c1220a.f3955oc) && this.f3953dE == c1220a.f3953dE && this.height == c1220a.height && this.f3950Ju == c1220a.f3950Ju && this.f3951Jv == c1220a.f3951Jv && Arrays.equals(this.f3952Jw, c1220a.f3952Jw);
    }

    public int hashCode() {
        return ((((((((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f3949Jt) * 31) + this.f3954eg.hashCode()) * 31) + this.f3955oc.hashCode()) * 31) + this.f3953dE) * 31) + this.height) * 31) + this.f3950Ju) * 31) + this.f3951Jv) * 31) + Arrays.hashCode(this.f3952Jw);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f3949Jt);
        parcel.writeString(this.f3954eg);
        parcel.writeString(this.f3955oc);
        parcel.writeInt(this.f3953dE);
        parcel.writeInt(this.height);
        parcel.writeInt(this.f3950Ju);
        parcel.writeInt(this.f3951Jv);
        parcel.writeByteArray(this.f3952Jw);
    }
}
