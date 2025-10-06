package com.applovin.exoplayer2.p040g.p045e;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.g.e.b */
/* loaded from: classes.dex */
public final class C1228b extends AbstractC1234h {
    public static final Parcelable.Creator<C1228b> CREATOR = new Parcelable.Creator<C1228b>() { // from class: com.applovin.exoplayer2.g.e.b.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public C1228b createFromParcel(Parcel parcel) {
            return new C1228b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dn, reason: merged with bridge method [inline-methods] */
        public C1228b[] newArray(int i2) {
            return new C1228b[i2];
        }
    };

    /* renamed from: tf */
    public final byte[] f3973tf;

    public C1228b(String str, byte[] bArr) {
        super(str);
        this.f3973tf = bArr;
    }

    C1228b(Parcel parcel) {
        super((String) C1392ai.m5848R(parcel.readString()));
        this.f3973tf = (byte[]) C1392ai.m5848R(parcel.createByteArray());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1228b c1228b = (C1228b) obj;
        return this.f3997do.equals(c1228b.f3997do) && Arrays.equals(this.f3973tf, c1228b.f3973tf);
    }

    public int hashCode() {
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f3997do.hashCode()) * 31) + Arrays.hashCode(this.f3973tf);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f3997do);
        parcel.writeByteArray(this.f3973tf);
    }
}
