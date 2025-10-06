package com.applovin.exoplayer2.p027d;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.C1253h;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* renamed from: com.applovin.exoplayer2.d.e */
/* loaded from: classes.dex */
public final class C1068e implements Parcelable, Comparator<a> {
    public static final Parcelable.Creator<C1068e> CREATOR = new Parcelable.Creator<C1068e>() { // from class: com.applovin.exoplayer2.d.e.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1068e createFromParcel(Parcel parcel) {
            return new C1068e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: bD, reason: merged with bridge method [inline-methods] */
        public C1068e[] newArray(int i2) {
            return new C1068e[i2];
        }
    };

    /* renamed from: dS */
    private int f2683dS;

    /* renamed from: tb */
    private final a[] f2684tb;

    /* renamed from: tc */
    public final String f2685tc;

    /* renamed from: td */
    public final int f2686td;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C1068e(List<a> list) {
        this(null, false, (a[]) list.toArray(new a[0]));
    }

    public C1068e(a... aVarArr) {
        this(null, aVarArr);
    }

    public C1068e(String str, a... aVarArr) {
        this(str, true, aVarArr);
    }

    private C1068e(String str, boolean z, a... aVarArr) {
        this.f2685tc = str;
        aVarArr = z ? (a[]) aVarArr.clone() : aVarArr;
        this.f2684tb = aVarArr;
        this.f2686td = aVarArr.length;
        Arrays.sort(aVarArr, this);
    }

    C1068e(Parcel parcel) {
        this.f2685tc = parcel.readString();
        a[] aVarArr = (a[]) C1392ai.m5848R((a[]) parcel.createTypedArray(a.CREATOR));
        this.f2684tb = aVarArr;
        this.f2686td = aVarArr.length;
    }

    /* renamed from: bC */
    public a m3736bC(int i2) {
        return this.f2684tb[i2];
    }

    /* renamed from: B */
    public C1068e m3734B(String str) {
        return C1392ai.m5926r(this.f2685tc, str) ? this : new C1068e(str, false, this.f2684tb);
    }

    public int hashCode() {
        if (this.f2683dS == 0) {
            String str = this.f2685tc;
            this.f2683dS = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f2684tb);
        }
        return this.f2683dS;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1068e c1068e = (C1068e) obj;
        return C1392ai.m5926r(this.f2685tc, c1068e.f2685tc) && Arrays.equals(this.f2684tb, c1068e.f2684tb);
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(a aVar, a aVar2) {
        if (C1253h.f4075aj.equals(aVar.f2689ey)) {
            return C1253h.f4075aj.equals(aVar2.f2689ey) ? 0 : 1;
        }
        return aVar.f2689ey.compareTo(aVar2.f2689ey);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2685tc);
        parcel.writeTypedArray(this.f2684tb, 0);
    }

    /* renamed from: com.applovin.exoplayer2.d.e$a */
    public static final class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.applovin.exoplayer2.d.e.a.1
            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: bE, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i2) {
                return new a[i2];
            }
        };

        /* renamed from: dS */
        private int f2687dS;

        /* renamed from: eg */
        public final String f2688eg;

        /* renamed from: ey */
        public final UUID f2689ey;

        /* renamed from: te */
        public final String f2690te;

        /* renamed from: tf */
        public final byte[] f2691tf;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public a(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        public a(UUID uuid, String str, String str2, byte[] bArr) {
            this.f2689ey = (UUID) C1383a.checkNotNull(uuid);
            this.f2690te = str;
            this.f2688eg = (String) C1383a.checkNotNull(str2);
            this.f2691tf = bArr;
        }

        a(Parcel parcel) {
            this.f2689ey = new UUID(parcel.readLong(), parcel.readLong());
            this.f2690te = parcel.readString();
            this.f2688eg = (String) C1392ai.m5848R(parcel.readString());
            this.f2691tf = parcel.createByteArray();
        }

        /* renamed from: a */
        public boolean m3739a(UUID uuid) {
            return C1253h.f4075aj.equals(this.f2689ey) || uuid.equals(this.f2689ey);
        }

        /* renamed from: o */
        public a m3740o(byte[] bArr) {
            return new a(this.f2689ey, this.f2690te, this.f2688eg, bArr);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            a aVar = (a) obj;
            return C1392ai.m5926r(this.f2690te, aVar.f2690te) && C1392ai.m5926r(this.f2688eg, aVar.f2688eg) && C1392ai.m5926r(this.f2689ey, aVar.f2689ey) && Arrays.equals(this.f2691tf, aVar.f2691tf);
        }

        public int hashCode() {
            if (this.f2687dS == 0) {
                int hashCode = this.f2689ey.hashCode() * 31;
                String str = this.f2690te;
                this.f2687dS = ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f2688eg.hashCode()) * 31) + Arrays.hashCode(this.f2691tf);
            }
            return this.f2687dS;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeLong(this.f2689ey.getMostSignificantBits());
            parcel.writeLong(this.f2689ey.getLeastSignificantBits());
            parcel.writeString(this.f2690te);
            parcel.writeString(this.f2688eg);
            parcel.writeByteArray(this.f2691tf);
        }
    }
}
