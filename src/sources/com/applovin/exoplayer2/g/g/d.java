package com.applovin.exoplayer2.g.g;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.l.ag;
import com.applovin.exoplayer2.l.y;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class d extends b {
    public static final Parcelable.Creator<d> CREATOR = new Parcelable.Creator<d>() { // from class: com.applovin.exoplayer2.g.g.d.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: A, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dF, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i2) {
            return new d[i2];
        }
    };
    public final boolean KA;
    public final long KB;
    public final int KC;
    public final int KD;
    public final int KE;
    public final long Ks;
    public final boolean Kt;
    public final boolean Ku;
    public final boolean Kv;
    public final boolean Kw;
    public final long Kx;
    public final long Ky;
    public final List<a> Kz;

    private d(long j2, boolean z, boolean z2, boolean z3, boolean z4, long j3, long j4, List<a> list, boolean z5, long j5, int i2, int i3, int i4) {
        this.Ks = j2;
        this.Kt = z;
        this.Ku = z2;
        this.Kv = z3;
        this.Kw = z4;
        this.Kx = j3;
        this.Ky = j4;
        this.Kz = Collections.unmodifiableList(list);
        this.KA = z5;
        this.KB = j5;
        this.KC = i2;
        this.KD = i3;
        this.KE = i4;
    }

    private d(Parcel parcel) {
        this.Ks = parcel.readLong();
        this.Kt = parcel.readByte() == 1;
        this.Ku = parcel.readByte() == 1;
        this.Kv = parcel.readByte() == 1;
        this.Kw = parcel.readByte() == 1;
        this.Kx = parcel.readLong();
        this.Ky = parcel.readLong();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            arrayList.add(a.C(parcel));
        }
        this.Kz = Collections.unmodifiableList(arrayList);
        this.KA = parcel.readByte() == 1;
        this.KB = parcel.readLong();
        this.KC = parcel.readInt();
        this.KD = parcel.readInt();
        this.KE = parcel.readInt();
    }

    static d a(y yVar, long j2, ag agVar) {
        List list;
        boolean z;
        boolean z2;
        long j3;
        boolean z3;
        long j4;
        int i2;
        int i3;
        int i4;
        boolean z4;
        boolean z5;
        long j5;
        long pv = yVar.pv();
        boolean z6 = (yVar.po() & 128) != 0;
        List emptyList = Collections.emptyList();
        if (z6) {
            list = emptyList;
            z = false;
            z2 = false;
            j3 = C.TIME_UNSET;
            z3 = false;
            j4 = C.TIME_UNSET;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            z4 = false;
        } else {
            int po = yVar.po();
            boolean z7 = (po & 128) != 0;
            boolean z8 = (po & 64) != 0;
            boolean z9 = (po & 32) != 0;
            boolean z10 = (po & 16) != 0;
            long e2 = (!z8 || z10) ? C.TIME_UNSET : g.e(yVar, j2);
            if (!z8) {
                int po2 = yVar.po();
                ArrayList arrayList = new ArrayList(po2);
                for (int i5 = 0; i5 < po2; i5++) {
                    int po3 = yVar.po();
                    long e3 = !z10 ? g.e(yVar, j2) : C.TIME_UNSET;
                    arrayList.add(new a(po3, e3, agVar.br(e3)));
                }
                emptyList = arrayList;
            }
            if (z9) {
                long po4 = yVar.po();
                boolean z11 = (128 & po4) != 0;
                j5 = ((((po4 & 1) << 32) | yVar.pv()) * 1000) / 90;
                z5 = z11;
            } else {
                z5 = false;
                j5 = C.TIME_UNSET;
            }
            i2 = yVar.pp();
            z4 = z8;
            i3 = yVar.po();
            i4 = yVar.po();
            list = emptyList;
            long j6 = e2;
            z3 = z5;
            j4 = j5;
            z2 = z10;
            z = z7;
            j3 = j6;
        }
        return new d(pv, z6, z, z4, z2, j3, agVar.br(j3), list, z3, j4, i2, i3, i4);
    }

    public static final class a {
        public final int KF;
        public final long KG;
        public final long KH;

        private a(int i2, long j2, long j3) {
            this.KF = i2;
            this.KG = j2;
            this.KH = j3;
        }

        public void B(Parcel parcel) {
            parcel.writeInt(this.KF);
            parcel.writeLong(this.KG);
            parcel.writeLong(this.KH);
        }

        public static a C(Parcel parcel) {
            return new a(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.Ks);
        parcel.writeByte(this.Kt ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.Ku ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.Kv ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.Kw ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.Kx);
        parcel.writeLong(this.Ky);
        int size = this.Kz.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            this.Kz.get(i3).B(parcel);
        }
        parcel.writeByte(this.KA ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.KB);
        parcel.writeInt(this.KC);
        parcel.writeInt(this.KD);
        parcel.writeInt(this.KE);
    }
}
