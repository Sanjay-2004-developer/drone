package com.applovin.exoplayer2.p040g.p042b;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.C0885ac;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.g.b.a */
/* loaded from: classes.dex */
public final class C1216a implements C1212a.a {

    /* renamed from: Jm */
    public final String f3940Jm;

    /* renamed from: Jn */
    public final String f3941Jn;

    /* renamed from: Jo */
    public final long f3942Jo;

    /* renamed from: Jp */
    public final long f3943Jp;

    /* renamed from: Jq */
    public final byte[] f3944Jq;

    /* renamed from: dS */
    private int f3945dS;

    /* renamed from: Jk */
    private static final C1468v f3938Jk = new C1468v.a().m6711m(MimeTypes.APPLICATION_ID3).m6702bT();

    /* renamed from: Jl */
    private static final C1468v f3939Jl = new C1468v.a().m6711m(MimeTypes.APPLICATION_SCTE35).m6702bT();
    public static final Parcelable.Creator<C1216a> CREATOR = new Parcelable.Creator<C1216a>() { // from class: com.applovin.exoplayer2.g.b.a.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C1216a createFromParcel(Parcel parcel) {
            return new C1216a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dh, reason: merged with bridge method [inline-methods] */
        public C1216a[] newArray(int i2) {
            return new C1216a[i2];
        }
    };

    @Override // com.applovin.exoplayer2.p040g.C1212a.a
    /* renamed from: F */
    public /* synthetic */ void mo4758F(C0885ac.a aVar) {
        C1212a.a.CC.$default$F(this, aVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C1216a(String str, String str2, long j2, long j3, byte[] bArr) {
        this.f3940Jm = str;
        this.f3941Jn = str2;
        this.f3942Jo = j2;
        this.f3943Jp = j3;
        this.f3944Jq = bArr;
    }

    C1216a(Parcel parcel) {
        this.f3940Jm = (String) C1392ai.m5848R(parcel.readString());
        this.f3941Jn = (String) C1392ai.m5848R(parcel.readString());
        this.f3942Jo = parcel.readLong();
        this.f3943Jp = parcel.readLong();
        this.f3944Jq = (byte[]) C1392ai.m5848R(parcel.createByteArray());
    }

    @Override // com.applovin.exoplayer2.p040g.C1212a.a
    /* renamed from: kE */
    public C1468v mo4759kE() {
        String str = this.f3940Jm;
        str.hashCode();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f3939Jl;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f3938Jk;
            default:
                return null;
        }
    }

    @Override // com.applovin.exoplayer2.p040g.C1212a.a
    /* renamed from: kF */
    public byte[] mo4760kF() {
        if (mo4759kE() != null) {
            return this.f3944Jq;
        }
        return null;
    }

    public int hashCode() {
        if (this.f3945dS == 0) {
            String str = this.f3940Jm;
            int hashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f3941Jn;
            int hashCode2 = str2 != null ? str2.hashCode() : 0;
            long j2 = this.f3942Jo;
            int i2 = (((hashCode + hashCode2) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.f3943Jp;
            this.f3945dS = ((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + Arrays.hashCode(this.f3944Jq);
        }
        return this.f3945dS;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1216a c1216a = (C1216a) obj;
        return this.f3942Jo == c1216a.f3942Jo && this.f3943Jp == c1216a.f3943Jp && C1392ai.m5926r(this.f3940Jm, c1216a.f3940Jm) && C1392ai.m5926r(this.f3941Jn, c1216a.f3941Jn) && Arrays.equals(this.f3944Jq, c1216a.f3944Jq);
    }

    public String toString() {
        return "EMSG: scheme=" + this.f3940Jm + ", id=" + this.f3943Jp + ", durationMs=" + this.f3942Jo + ", value=" + this.f3941Jn;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f3940Jm);
        parcel.writeString(this.f3941Jn);
        parcel.writeLong(this.f3942Jo);
        parcel.writeLong(this.f3943Jp);
        parcel.writeByteArray(this.f3944Jq);
    }
}
