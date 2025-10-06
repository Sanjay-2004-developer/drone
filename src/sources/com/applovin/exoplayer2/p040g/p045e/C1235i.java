package com.applovin.exoplayer2.p040g.p045e;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.InternalFrame;

/* renamed from: com.applovin.exoplayer2.g.e.i */
/* loaded from: classes.dex */
public final class C1235i extends AbstractC1234h {
    public static final Parcelable.Creator<C1235i> CREATOR = new Parcelable.Creator<C1235i>() { // from class: com.applovin.exoplayer2.g.e.i.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public C1235i createFromParcel(Parcel parcel) {
            return new C1235i(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: du, reason: merged with bridge method [inline-methods] */
        public C1235i[] newArray(int i2) {
            return new C1235i[i2];
        }
    };

    /* renamed from: JN */
    public final String f3998JN;

    /* renamed from: JU */
    public final String f3999JU;

    /* renamed from: oc */
    public final String f4000oc;

    public C1235i(String str, String str2, String str3) {
        super(InternalFrame.f22159ID);
        this.f3999JU = str;
        this.f4000oc = str2;
        this.f3998JN = str3;
    }

    C1235i(Parcel parcel) {
        super(InternalFrame.f22159ID);
        this.f3999JU = (String) C1392ai.m5848R(parcel.readString());
        this.f4000oc = (String) C1392ai.m5848R(parcel.readString());
        this.f3998JN = (String) C1392ai.m5848R(parcel.readString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1235i c1235i = (C1235i) obj;
        return C1392ai.m5926r(this.f4000oc, c1235i.f4000oc) && C1392ai.m5926r(this.f3999JU, c1235i.f3999JU) && C1392ai.m5926r(this.f3998JN, c1235i.f3998JN);
    }

    public int hashCode() {
        String str = this.f3999JU;
        int hashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f4000oc;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f3998JN;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.applovin.exoplayer2.p040g.p045e.AbstractC1234h
    public String toString() {
        return this.f3997do + ": domain=" + this.f3999JU + ", description=" + this.f4000oc;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f3997do);
        parcel.writeString(this.f3999JU);
        parcel.writeString(this.f3998JN);
    }
}
