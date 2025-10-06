package com.applovin.exoplayer2.p040g.p044d;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.C0885ac;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p063l.C1383a;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.g.d.c */
/* loaded from: classes.dex */
public final class C1225c implements C1212a.a {
    public static final Parcelable.Creator<C1225c> CREATOR = new Parcelable.Creator<C1225c>() { // from class: com.applovin.exoplayer2.g.d.c.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public C1225c createFromParcel(Parcel parcel) {
            return new C1225c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dl, reason: merged with bridge method [inline-methods] */
        public C1225c[] newArray(int i2) {
            return new C1225c[i2];
        }
    };

    /* renamed from: JE */
    public final byte[] f3967JE;

    /* renamed from: Jj */
    public final String f3968Jj;
    public final String title;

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

    public C1225c(byte[] bArr, String str, String str2) {
        this.f3967JE = bArr;
        this.title = str;
        this.f3968Jj = str2;
    }

    C1225c(Parcel parcel) {
        this.f3967JE = (byte[]) C1383a.checkNotNull(parcel.createByteArray());
        this.title = parcel.readString();
        this.f3968Jj = parcel.readString();
    }

    @Override // com.applovin.exoplayer2.p040g.C1212a.a
    /* renamed from: F */
    public void mo4758F(C0885ac.a aVar) {
        String str = this.title;
        if (str != null) {
            aVar.m2519a(str);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f3967JE, ((C1225c) obj).f3967JE);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f3967JE);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.title, this.f3968Jj, Integer.valueOf(this.f3967JE.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeByteArray(this.f3967JE);
        parcel.writeString(this.title);
        parcel.writeString(this.f3968Jj);
    }
}
