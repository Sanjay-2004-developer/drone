package com.applovin.exoplayer2.p040g.p045e;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterFrame;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.g.e.c */
/* loaded from: classes.dex */
public final class C1229c extends AbstractC1234h {
    public static final Parcelable.Creator<C1229c> CREATOR = new Parcelable.Creator<C1229c>() { // from class: com.applovin.exoplayer2.g.e.c.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public C1229c createFromParcel(Parcel parcel) {
            return new C1229c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: do, reason: merged with bridge method [inline-methods] */
        public C1229c[] newArray(int i2) {
            return new C1229c[i2];
        }
    };

    /* renamed from: JF */
    public final String f3974JF;

    /* renamed from: JG */
    public final int f3975JG;

    /* renamed from: JH */
    public final int f3976JH;

    /* renamed from: JI */
    public final long f3977JI;

    /* renamed from: JJ */
    private final AbstractC1234h[] f3978JJ;

    /* renamed from: wE */
    public final long f3979wE;

    @Override // com.applovin.exoplayer2.p040g.p045e.AbstractC1234h, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C1229c(String str, int i2, int i3, long j2, long j3, AbstractC1234h[] abstractC1234hArr) {
        super(ChapterFrame.f22154ID);
        this.f3974JF = str;
        this.f3975JG = i2;
        this.f3976JH = i3;
        this.f3979wE = j2;
        this.f3977JI = j3;
        this.f3978JJ = abstractC1234hArr;
    }

    C1229c(Parcel parcel) {
        super(ChapterFrame.f22154ID);
        this.f3974JF = (String) C1392ai.m5848R(parcel.readString());
        this.f3975JG = parcel.readInt();
        this.f3976JH = parcel.readInt();
        this.f3979wE = parcel.readLong();
        this.f3977JI = parcel.readLong();
        int readInt = parcel.readInt();
        this.f3978JJ = new AbstractC1234h[readInt];
        for (int i2 = 0; i2 < readInt; i2++) {
            this.f3978JJ[i2] = (AbstractC1234h) parcel.readParcelable(AbstractC1234h.class.getClassLoader());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1229c c1229c = (C1229c) obj;
        return this.f3975JG == c1229c.f3975JG && this.f3976JH == c1229c.f3976JH && this.f3979wE == c1229c.f3979wE && this.f3977JI == c1229c.f3977JI && C1392ai.m5926r(this.f3974JF, c1229c.f3974JF) && Arrays.equals(this.f3978JJ, c1229c.f3978JJ);
    }

    public int hashCode() {
        int i2 = (((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f3975JG) * 31) + this.f3976JH) * 31) + ((int) this.f3979wE)) * 31) + ((int) this.f3977JI)) * 31;
        String str = this.f3974JF;
        return i2 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f3974JF);
        parcel.writeInt(this.f3975JG);
        parcel.writeInt(this.f3976JH);
        parcel.writeLong(this.f3979wE);
        parcel.writeLong(this.f3977JI);
        parcel.writeInt(this.f3978JJ.length);
        for (AbstractC1234h abstractC1234h : this.f3978JJ) {
            parcel.writeParcelable(abstractC1234h, 0);
        }
    }
}
