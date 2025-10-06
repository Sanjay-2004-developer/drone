package com.applovin.exoplayer2.p040g.p045e;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.CommentFrame;

/* renamed from: com.applovin.exoplayer2.g.e.e */
/* loaded from: classes.dex */
public final class C1231e extends AbstractC1234h {
    public static final Parcelable.Creator<C1231e> CREATOR = new Parcelable.Creator<C1231e>() { // from class: com.applovin.exoplayer2.g.e.e.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public C1231e createFromParcel(Parcel parcel) {
            return new C1231e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dq, reason: merged with bridge method [inline-methods] */
        public C1231e[] newArray(int i2) {
            return new C1231e[i2];
        }
    };

    /* renamed from: JN */
    public final String f3985JN;

    /* renamed from: dq */
    public final String f3986dq;

    /* renamed from: oc */
    public final String f3987oc;

    public C1231e(String str, String str2, String str3) {
        super(CommentFrame.f22156ID);
        this.f3986dq = str;
        this.f3987oc = str2;
        this.f3985JN = str3;
    }

    C1231e(Parcel parcel) {
        super(CommentFrame.f22156ID);
        this.f3986dq = (String) C1392ai.m5848R(parcel.readString());
        this.f3987oc = (String) C1392ai.m5848R(parcel.readString());
        this.f3985JN = (String) C1392ai.m5848R(parcel.readString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1231e c1231e = (C1231e) obj;
        return C1392ai.m5926r(this.f3987oc, c1231e.f3987oc) && C1392ai.m5926r(this.f3986dq, c1231e.f3986dq) && C1392ai.m5926r(this.f3985JN, c1231e.f3985JN);
    }

    public int hashCode() {
        String str = this.f3986dq;
        int hashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f3987oc;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f3985JN;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.applovin.exoplayer2.p040g.p045e.AbstractC1234h
    public String toString() {
        return this.f3997do + ": language=" + this.f3986dq + ", description=" + this.f3987oc;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f3997do);
        parcel.writeString(this.f3986dq);
        parcel.writeString(this.f3985JN);
    }
}
