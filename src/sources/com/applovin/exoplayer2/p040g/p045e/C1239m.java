package com.applovin.exoplayer2.p040g.p045e;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: com.applovin.exoplayer2.g.e.m */
/* loaded from: classes.dex */
public final class C1239m extends AbstractC1234h {
    public static final Parcelable.Creator<C1239m> CREATOR = new Parcelable.Creator<C1239m>() { // from class: com.applovin.exoplayer2.g.e.m.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public C1239m createFromParcel(Parcel parcel) {
            return new C1239m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dy, reason: merged with bridge method [inline-methods] */
        public C1239m[] newArray(int i2) {
            return new C1239m[i2];
        }
    };

    /* renamed from: Jj */
    public final String f4009Jj;

    /* renamed from: oc */
    public final String f4010oc;

    public C1239m(String str, String str2, String str3) {
        super(str);
        this.f4010oc = str2;
        this.f4009Jj = str3;
    }

    C1239m(Parcel parcel) {
        super((String) C1392ai.m5848R(parcel.readString()));
        this.f4010oc = parcel.readString();
        this.f4009Jj = (String) C1392ai.m5848R(parcel.readString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1239m c1239m = (C1239m) obj;
        return this.f3997do.equals(c1239m.f3997do) && C1392ai.m5926r(this.f4010oc, c1239m.f4010oc) && C1392ai.m5926r(this.f4009Jj, c1239m.f4009Jj);
    }

    public int hashCode() {
        int hashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f3997do.hashCode()) * 31;
        String str = this.f4010oc;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f4009Jj;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.applovin.exoplayer2.p040g.p045e.AbstractC1234h
    public String toString() {
        return this.f3997do + ": url=" + this.f4009Jj;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f3997do);
        parcel.writeString(this.f4010oc);
        parcel.writeString(this.f4009Jj);
    }
}
