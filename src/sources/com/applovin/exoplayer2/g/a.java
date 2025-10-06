package com.applovin.exoplayer2.g;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.ac;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.v;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.applovin.exoplayer2.g.a.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: df, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i2) {
            return new a[i2];
        }
    };
    private final InterfaceC0040a[] IZ;

    /* renamed from: com.applovin.exoplayer2.g.a$a, reason: collision with other inner class name */
    public interface InterfaceC0040a extends Parcelable {

        /* renamed from: com.applovin.exoplayer2.g.a$a$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void $default$F(InterfaceC0040a _this, ac.a aVar) {
            }

            public static v $default$kE(InterfaceC0040a _this) {
                return null;
            }

            public static byte[] $default$kF(InterfaceC0040a _this) {
                return null;
            }
        }

        void F(ac.a aVar);

        v kE();

        byte[] kF();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public a(InterfaceC0040a... interfaceC0040aArr) {
        this.IZ = interfaceC0040aArr;
    }

    public a(List<? extends InterfaceC0040a> list) {
        this.IZ = (InterfaceC0040a[]) list.toArray(new InterfaceC0040a[0]);
    }

    a(Parcel parcel) {
        this.IZ = new InterfaceC0040a[parcel.readInt()];
        int i2 = 0;
        while (true) {
            InterfaceC0040a[] interfaceC0040aArr = this.IZ;
            if (i2 >= interfaceC0040aArr.length) {
                return;
            }
            interfaceC0040aArr[i2] = (InterfaceC0040a) parcel.readParcelable(InterfaceC0040a.class.getClassLoader());
            i2++;
        }
    }

    public int kD() {
        return this.IZ.length;
    }

    public InterfaceC0040a de(int i2) {
        return this.IZ[i2];
    }

    public a g(a aVar) {
        return aVar == null ? this : b(aVar.IZ);
    }

    public a b(InterfaceC0040a... interfaceC0040aArr) {
        return interfaceC0040aArr.length == 0 ? this : new a((InterfaceC0040a[]) ai.a(this.IZ, interfaceC0040aArr));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.IZ, ((a) obj).IZ);
    }

    public int hashCode() {
        return Arrays.hashCode(this.IZ);
    }

    public String toString() {
        return "entries=" + Arrays.toString(this.IZ);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.IZ.length);
        for (InterfaceC0040a interfaceC0040a : this.IZ) {
            parcel.writeParcelable(interfaceC0040a, 0);
        }
    }
}
