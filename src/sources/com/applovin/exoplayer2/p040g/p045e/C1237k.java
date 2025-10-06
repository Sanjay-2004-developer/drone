package com.applovin.exoplayer2.p040g.p045e;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.PrivFrame;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.g.e.k */
/* loaded from: classes.dex */
public final class C1237k extends AbstractC1234h {
    public static final Parcelable.Creator<C1237k> CREATOR = new Parcelable.Creator<C1237k>() { // from class: com.applovin.exoplayer2.g.e.k.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public C1237k createFromParcel(Parcel parcel) {
            return new C1237k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dw, reason: merged with bridge method [inline-methods] */
        public C1237k[] newArray(int i2) {
            return new C1237k[i2];
        }
    };

    /* renamed from: Ka */
    public final byte[] f4006Ka;
    public final String owner;

    public C1237k(String str, byte[] bArr) {
        super(PrivFrame.f22160ID);
        this.owner = str;
        this.f4006Ka = bArr;
    }

    C1237k(Parcel parcel) {
        super(PrivFrame.f22160ID);
        this.owner = (String) C1392ai.m5848R(parcel.readString());
        this.f4006Ka = (byte[]) C1392ai.m5848R(parcel.createByteArray());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1237k c1237k = (C1237k) obj;
        return C1392ai.m5926r(this.owner, c1237k.owner) && Arrays.equals(this.f4006Ka, c1237k.f4006Ka);
    }

    public int hashCode() {
        String str = this.owner;
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f4006Ka);
    }

    @Override // com.applovin.exoplayer2.p040g.p045e.AbstractC1234h
    public String toString() {
        return this.f3997do + ": owner=" + this.owner;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.owner);
        parcel.writeByteArray(this.f4006Ka);
    }
}
