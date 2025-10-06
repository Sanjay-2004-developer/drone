package com.applovin.exoplayer2.p040g.p045e;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.GeobFrame;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.g.e.f */
/* loaded from: classes.dex */
public final class C1232f extends AbstractC1234h {
    public static final Parcelable.Creator<C1232f> CREATOR = new Parcelable.Creator<C1232f>() { // from class: com.applovin.exoplayer2.g.e.f.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public C1232f createFromParcel(Parcel parcel) {
            return new C1232f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dr, reason: merged with bridge method [inline-methods] */
        public C1232f[] newArray(int i2) {
            return new C1232f[i2];
        }
    };

    /* renamed from: JO */
    public final String f3988JO;

    /* renamed from: eg */
    public final String f3989eg;

    /* renamed from: oc */
    public final String f3990oc;

    /* renamed from: tf */
    public final byte[] f3991tf;

    public C1232f(String str, String str2, String str3, byte[] bArr) {
        super(GeobFrame.f22157ID);
        this.f3989eg = str;
        this.f3988JO = str2;
        this.f3990oc = str3;
        this.f3991tf = bArr;
    }

    C1232f(Parcel parcel) {
        super(GeobFrame.f22157ID);
        this.f3989eg = (String) C1392ai.m5848R(parcel.readString());
        this.f3988JO = (String) C1392ai.m5848R(parcel.readString());
        this.f3990oc = (String) C1392ai.m5848R(parcel.readString());
        this.f3991tf = (byte[]) C1392ai.m5848R(parcel.createByteArray());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1232f c1232f = (C1232f) obj;
        return C1392ai.m5926r(this.f3989eg, c1232f.f3989eg) && C1392ai.m5926r(this.f3988JO, c1232f.f3988JO) && C1392ai.m5926r(this.f3990oc, c1232f.f3990oc) && Arrays.equals(this.f3991tf, c1232f.f3991tf);
    }

    public int hashCode() {
        String str = this.f3989eg;
        int hashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f3988JO;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f3990oc;
        return ((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f3991tf);
    }

    @Override // com.applovin.exoplayer2.p040g.p045e.AbstractC1234h
    public String toString() {
        return this.f3997do + ": mimeType=" + this.f3989eg + ", filename=" + this.f3988JO + ", description=" + this.f3990oc;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f3989eg);
        parcel.writeString(this.f3988JO);
        parcel.writeString(this.f3990oc);
        parcel.writeByteArray(this.f3991tf);
    }
}
