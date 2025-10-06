package com.applovin.exoplayer2.p040g.p045e;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterTocFrame;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.g.e.d */
/* loaded from: classes.dex */
public final class C1230d extends AbstractC1234h {
    public static final Parcelable.Creator<C1230d> CREATOR = new Parcelable.Creator<C1230d>() { // from class: com.applovin.exoplayer2.g.e.d.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public C1230d createFromParcel(Parcel parcel) {
            return new C1230d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dp, reason: merged with bridge method [inline-methods] */
        public C1230d[] newArray(int i2) {
            return new C1230d[i2];
        }
    };

    /* renamed from: JJ */
    private final AbstractC1234h[] f3980JJ;

    /* renamed from: JK */
    public final String f3981JK;

    /* renamed from: JL */
    public final boolean f3982JL;

    /* renamed from: JM */
    public final String[] f3983JM;

    /* renamed from: vd */
    public final boolean f3984vd;

    public C1230d(String str, boolean z, boolean z2, String[] strArr, AbstractC1234h[] abstractC1234hArr) {
        super(ChapterTocFrame.f22155ID);
        this.f3981JK = str;
        this.f3982JL = z;
        this.f3984vd = z2;
        this.f3983JM = strArr;
        this.f3980JJ = abstractC1234hArr;
    }

    C1230d(Parcel parcel) {
        super(ChapterTocFrame.f22155ID);
        this.f3981JK = (String) C1392ai.m5848R(parcel.readString());
        this.f3982JL = parcel.readByte() != 0;
        this.f3984vd = parcel.readByte() != 0;
        this.f3983JM = (String[]) C1392ai.m5848R(parcel.createStringArray());
        int readInt = parcel.readInt();
        this.f3980JJ = new AbstractC1234h[readInt];
        for (int i2 = 0; i2 < readInt; i2++) {
            this.f3980JJ[i2] = (AbstractC1234h) parcel.readParcelable(AbstractC1234h.class.getClassLoader());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1230d c1230d = (C1230d) obj;
        return this.f3982JL == c1230d.f3982JL && this.f3984vd == c1230d.f3984vd && C1392ai.m5926r(this.f3981JK, c1230d.f3981JK) && Arrays.equals(this.f3983JM, c1230d.f3983JM) && Arrays.equals(this.f3980JJ, c1230d.f3980JJ);
    }

    public int hashCode() {
        int i2 = (((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (this.f3982JL ? 1 : 0)) * 31) + (this.f3984vd ? 1 : 0)) * 31;
        String str = this.f3981JK;
        return i2 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f3981JK);
        parcel.writeByte(this.f3982JL ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3984vd ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f3983JM);
        parcel.writeInt(this.f3980JJ.length);
        for (AbstractC1234h abstractC1234h : this.f3980JJ) {
            parcel.writeParcelable(abstractC1234h, 0);
        }
    }
}
