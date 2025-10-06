package com.applovin.exoplayer2.p040g.p047g;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.p063l.C1390ag;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.g.g.d */
/* loaded from: classes.dex */
public final class C1249d extends AbstractC1247b {
    public static final Parcelable.Creator<C1249d> CREATOR = new Parcelable.Creator<C1249d>() { // from class: com.applovin.exoplayer2.g.g.d.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: A, reason: merged with bridge method [inline-methods] */
        public C1249d createFromParcel(Parcel parcel) {
            return new C1249d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dF, reason: merged with bridge method [inline-methods] */
        public C1249d[] newArray(int i2) {
            return new C1249d[i2];
        }
    };

    /* renamed from: KA */
    public final boolean f4043KA;

    /* renamed from: KB */
    public final long f4044KB;

    /* renamed from: KC */
    public final int f4045KC;

    /* renamed from: KD */
    public final int f4046KD;

    /* renamed from: KE */
    public final int f4047KE;

    /* renamed from: Ks */
    public final long f4048Ks;

    /* renamed from: Kt */
    public final boolean f4049Kt;

    /* renamed from: Ku */
    public final boolean f4050Ku;

    /* renamed from: Kv */
    public final boolean f4051Kv;

    /* renamed from: Kw */
    public final boolean f4052Kw;

    /* renamed from: Kx */
    public final long f4053Kx;

    /* renamed from: Ky */
    public final long f4054Ky;

    /* renamed from: Kz */
    public final List<a> f4055Kz;

    private C1249d(long j2, boolean z, boolean z2, boolean z3, boolean z4, long j3, long j4, List<a> list, boolean z5, long j5, int i2, int i3, int i4) {
        this.f4048Ks = j2;
        this.f4049Kt = z;
        this.f4050Ku = z2;
        this.f4051Kv = z3;
        this.f4052Kw = z4;
        this.f4053Kx = j3;
        this.f4054Ky = j4;
        this.f4055Kz = Collections.unmodifiableList(list);
        this.f4043KA = z5;
        this.f4044KB = j5;
        this.f4045KC = i2;
        this.f4046KD = i3;
        this.f4047KE = i4;
    }

    private C1249d(Parcel parcel) {
        this.f4048Ks = parcel.readLong();
        this.f4049Kt = parcel.readByte() == 1;
        this.f4050Ku = parcel.readByte() == 1;
        this.f4051Kv = parcel.readByte() == 1;
        this.f4052Kw = parcel.readByte() == 1;
        this.f4053Kx = parcel.readLong();
        this.f4054Ky = parcel.readLong();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            arrayList.add(a.m4857C(parcel));
        }
        this.f4055Kz = Collections.unmodifiableList(arrayList);
        this.f4043KA = parcel.readByte() == 1;
        this.f4044KB = parcel.readLong();
        this.f4045KC = parcel.readInt();
        this.f4046KD = parcel.readInt();
        this.f4047KE = parcel.readInt();
    }

    /* renamed from: a */
    static C1249d m4854a(C1417y c1417y, long j2, C1390ag c1390ag) {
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
        long m6105pv = c1417y.m6105pv();
        boolean z6 = (c1417y.m6098po() & 128) != 0;
        List emptyList = Collections.emptyList();
        if (z6) {
            list = emptyList;
            z = false;
            z2 = false;
            j3 = C7963C.TIME_UNSET;
            z3 = false;
            j4 = C7963C.TIME_UNSET;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            z4 = false;
        } else {
            int m6098po = c1417y.m6098po();
            boolean z7 = (m6098po & 128) != 0;
            boolean z8 = (m6098po & 64) != 0;
            boolean z9 = (m6098po & 32) != 0;
            boolean z10 = (m6098po & 16) != 0;
            long m4875e = (!z8 || z10) ? C7963C.TIME_UNSET : C1252g.m4875e(c1417y, j2);
            if (!z8) {
                int m6098po2 = c1417y.m6098po();
                ArrayList arrayList = new ArrayList(m6098po2);
                for (int i5 = 0; i5 < m6098po2; i5++) {
                    int m6098po3 = c1417y.m6098po();
                    long m4875e2 = !z10 ? C1252g.m4875e(c1417y, j2) : C7963C.TIME_UNSET;
                    arrayList.add(new a(m6098po3, m4875e2, c1390ag.m5833br(m4875e2)));
                }
                emptyList = arrayList;
            }
            if (z9) {
                long m6098po4 = c1417y.m6098po();
                boolean z11 = (128 & m6098po4) != 0;
                j5 = ((((m6098po4 & 1) << 32) | c1417y.m6105pv()) * 1000) / 90;
                z5 = z11;
            } else {
                z5 = false;
                j5 = C7963C.TIME_UNSET;
            }
            i2 = c1417y.m6099pp();
            z4 = z8;
            i3 = c1417y.m6098po();
            i4 = c1417y.m6098po();
            list = emptyList;
            long j6 = m4875e;
            z3 = z5;
            j4 = j5;
            z2 = z10;
            z = z7;
            j3 = j6;
        }
        return new C1249d(m6105pv, z6, z, z4, z2, j3, c1390ag.m5833br(j3), list, z3, j4, i2, i3, i4);
    }

    /* renamed from: com.applovin.exoplayer2.g.g.d$a */
    public static final class a {

        /* renamed from: KF */
        public final int f4056KF;

        /* renamed from: KG */
        public final long f4057KG;

        /* renamed from: KH */
        public final long f4058KH;

        private a(int i2, long j2, long j3) {
            this.f4056KF = i2;
            this.f4057KG = j2;
            this.f4058KH = j3;
        }

        /* renamed from: B */
        public void m4858B(Parcel parcel) {
            parcel.writeInt(this.f4056KF);
            parcel.writeLong(this.f4057KG);
            parcel.writeLong(this.f4058KH);
        }

        /* renamed from: C */
        public static a m4857C(Parcel parcel) {
            return new a(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f4048Ks);
        parcel.writeByte(this.f4049Kt ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f4050Ku ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f4051Kv ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f4052Kw ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f4053Kx);
        parcel.writeLong(this.f4054Ky);
        int size = this.f4055Kz.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            this.f4055Kz.get(i3).m4858B(parcel);
        }
        parcel.writeByte(this.f4043KA ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f4044KB);
        parcel.writeInt(this.f4045KC);
        parcel.writeInt(this.f4046KD);
        parcel.writeInt(this.f4047KE);
    }
}
