package com.applovin.exoplayer2.p040g.p045e;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.C0885ac;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ApicFrame;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.g.e.a */
/* loaded from: classes.dex */
public final class C1227a extends AbstractC1234h {
    public static final Parcelable.Creator<C1227a> CREATOR = new Parcelable.Creator<C1227a>() { // from class: com.applovin.exoplayer2.g.e.a.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public C1227a createFromParcel(Parcel parcel) {
            return new C1227a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dm, reason: merged with bridge method [inline-methods] */
        public C1227a[] newArray(int i2) {
            return new C1227a[i2];
        }
    };

    /* renamed from: Jt */
    public final int f3969Jt;

    /* renamed from: Jw */
    public final byte[] f3970Jw;

    /* renamed from: eg */
    public final String f3971eg;

    /* renamed from: oc */
    public final String f3972oc;

    public C1227a(String str, String str2, int i2, byte[] bArr) {
        super(ApicFrame.f22153ID);
        this.f3971eg = str;
        this.f3972oc = str2;
        this.f3969Jt = i2;
        this.f3970Jw = bArr;
    }

    C1227a(Parcel parcel) {
        super(ApicFrame.f22153ID);
        this.f3971eg = (String) C1392ai.m5848R(parcel.readString());
        this.f3972oc = parcel.readString();
        this.f3969Jt = parcel.readInt();
        this.f3970Jw = (byte[]) C1392ai.m5848R(parcel.createByteArray());
    }

    @Override // com.applovin.exoplayer2.p040g.p045e.AbstractC1234h, com.applovin.exoplayer2.p040g.C1212a.a
    /* renamed from: F */
    public void mo4758F(C0885ac.a aVar) {
        aVar.m2521a(this.f3970Jw, this.f3969Jt);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1227a c1227a = (C1227a) obj;
        return this.f3969Jt == c1227a.f3969Jt && C1392ai.m5926r(this.f3971eg, c1227a.f3971eg) && C1392ai.m5926r(this.f3972oc, c1227a.f3972oc) && Arrays.equals(this.f3970Jw, c1227a.f3970Jw);
    }

    public int hashCode() {
        int i2 = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f3969Jt) * 31;
        String str = this.f3971eg;
        int hashCode = (i2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f3972oc;
        return ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f3970Jw);
    }

    @Override // com.applovin.exoplayer2.p040g.p045e.AbstractC1234h
    public String toString() {
        return this.f3997do + ": mimeType=" + this.f3971eg + ", description=" + this.f3972oc;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f3971eg);
        parcel.writeString(this.f3972oc);
        parcel.writeInt(this.f3969Jt);
        parcel.writeByteArray(this.f3970Jw);
    }
}
