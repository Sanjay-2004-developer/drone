package com.applovin.exoplayer2.p040g;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.C0885ac;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.g.a */
/* loaded from: classes.dex */
public final class C1212a implements Parcelable {
    public static final Parcelable.Creator<C1212a> CREATOR = new Parcelable.Creator<C1212a>() { // from class: com.applovin.exoplayer2.g.a.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public C1212a createFromParcel(Parcel parcel) {
            return new C1212a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: df, reason: merged with bridge method [inline-methods] */
        public C1212a[] newArray(int i2) {
            return new C1212a[i2];
        }
    };

    /* renamed from: IZ */
    private final a[] f3935IZ;

    /* renamed from: com.applovin.exoplayer2.g.a$a */
    public interface a extends Parcelable {

        /* renamed from: com.applovin.exoplayer2.g.a$a$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void $default$F(a _this, C0885ac.a aVar) {
            }

            public static C1468v $default$kE(a _this) {
                return null;
            }

            public static byte[] $default$kF(a _this) {
                return null;
            }
        }

        /* renamed from: F */
        void mo4758F(C0885ac.a aVar);

        /* renamed from: kE */
        C1468v mo4759kE();

        /* renamed from: kF */
        byte[] mo4760kF();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C1212a(a... aVarArr) {
        this.f3935IZ = aVarArr;
    }

    public C1212a(List<? extends a> list) {
        this.f3935IZ = (a[]) list.toArray(new a[0]);
    }

    C1212a(Parcel parcel) {
        this.f3935IZ = new a[parcel.readInt()];
        int i2 = 0;
        while (true) {
            a[] aVarArr = this.f3935IZ;
            if (i2 >= aVarArr.length) {
                return;
            }
            aVarArr[i2] = (a) parcel.readParcelable(a.class.getClassLoader());
            i2++;
        }
    }

    /* renamed from: kD */
    public int m4755kD() {
        return this.f3935IZ.length;
    }

    /* renamed from: de */
    public a m4753de(int i2) {
        return this.f3935IZ[i2];
    }

    /* renamed from: g */
    public C1212a m4754g(C1212a c1212a) {
        return c1212a == null ? this : m4752b(c1212a.f3935IZ);
    }

    /* renamed from: b */
    public C1212a m4752b(a... aVarArr) {
        return aVarArr.length == 0 ? this : new C1212a((a[]) C1392ai.m5872a(this.f3935IZ, aVarArr));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f3935IZ, ((C1212a) obj).f3935IZ);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f3935IZ);
    }

    public String toString() {
        return "entries=" + Arrays.toString(this.f3935IZ);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f3935IZ.length);
        for (a aVar : this.f3935IZ) {
            parcel.writeParcelable(aVar, 0);
        }
    }
}
