package com.applovin.exoplayer2.p040g.p047g;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.g.g.f */
/* loaded from: classes.dex */
public final class C1251f extends AbstractC1247b {
    public static final Parcelable.Creator<C1251f> CREATOR = new Parcelable.Creator<C1251f>() { // from class: com.applovin.exoplayer2.g.g.f.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: E, reason: merged with bridge method [inline-methods] */
        public C1251f createFromParcel(Parcel parcel) {
            return new C1251f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dH, reason: merged with bridge method [inline-methods] */
        public C1251f[] newArray(int i2) {
            return new C1251f[i2];
        }
    };

    /* renamed from: KI */
    public final List<b> f4059KI;

    /* renamed from: com.applovin.exoplayer2.g.g.f$b */
    public static final class b {

        /* renamed from: KA */
        public final boolean f4062KA;

        /* renamed from: KB */
        public final long f4063KB;

        /* renamed from: KC */
        public final int f4064KC;

        /* renamed from: KD */
        public final int f4065KD;

        /* renamed from: KE */
        public final int f4066KE;

        /* renamed from: KJ */
        public final long f4067KJ;

        /* renamed from: Ks */
        public final long f4068Ks;

        /* renamed from: Kt */
        public final boolean f4069Kt;

        /* renamed from: Ku */
        public final boolean f4070Ku;

        /* renamed from: Kv */
        public final boolean f4071Kv;

        /* renamed from: Kz */
        public final List<a> f4072Kz;

        private b(long j2, boolean z, boolean z2, boolean z3, List<a> list, long j3, boolean z4, long j4, int i2, int i3, int i4) {
            this.f4068Ks = j2;
            this.f4069Kt = z;
            this.f4070Ku = z2;
            this.f4071Kv = z3;
            this.f4072Kz = Collections.unmodifiableList(list);
            this.f4067KJ = j3;
            this.f4062KA = z4;
            this.f4063KB = j4;
            this.f4064KC = i2;
            this.f4065KD = i3;
            this.f4066KE = i4;
        }

        private b(Parcel parcel) {
            this.f4068Ks = parcel.readLong();
            this.f4069Kt = parcel.readByte() == 1;
            this.f4070Ku = parcel.readByte() == 1;
            this.f4071Kv = parcel.readByte() == 1;
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i2 = 0; i2 < readInt; i2++) {
                arrayList.add(a.m4865F(parcel));
            }
            this.f4072Kz = Collections.unmodifiableList(arrayList);
            this.f4067KJ = parcel.readLong();
            this.f4062KA = parcel.readByte() == 1;
            this.f4063KB = parcel.readLong();
            this.f4064KC = parcel.readInt();
            this.f4065KD = parcel.readInt();
            this.f4066KE = parcel.readInt();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: Z */
        public static b m4871Z(C1417y c1417y) {
            ArrayList arrayList;
            boolean z;
            long j2;
            boolean z2;
            long j3;
            int i2;
            int i3;
            int i4;
            boolean z3;
            boolean z4;
            long j4;
            long m6105pv = c1417y.m6105pv();
            boolean z5 = (c1417y.m6098po() & 128) != 0;
            ArrayList arrayList2 = new ArrayList();
            if (z5) {
                arrayList = arrayList2;
                z = false;
                j2 = C7963C.TIME_UNSET;
                z2 = false;
                j3 = C7963C.TIME_UNSET;
                i2 = 0;
                i3 = 0;
                i4 = 0;
                z3 = false;
            } else {
                int m6098po = c1417y.m6098po();
                boolean z6 = (m6098po & 128) != 0;
                boolean z7 = (m6098po & 64) != 0;
                boolean z8 = (m6098po & 32) != 0;
                long m6105pv2 = z7 ? c1417y.m6105pv() : C7963C.TIME_UNSET;
                if (!z7) {
                    int m6098po2 = c1417y.m6098po();
                    ArrayList arrayList3 = new ArrayList(m6098po2);
                    for (int i5 = 0; i5 < m6098po2; i5++) {
                        arrayList3.add(new a(c1417y.m6098po(), c1417y.m6105pv()));
                    }
                    arrayList2 = arrayList3;
                }
                if (z8) {
                    long m6098po3 = c1417y.m6098po();
                    boolean z9 = (128 & m6098po3) != 0;
                    j4 = ((((m6098po3 & 1) << 32) | c1417y.m6105pv()) * 1000) / 90;
                    z4 = z9;
                } else {
                    z4 = false;
                    j4 = C7963C.TIME_UNSET;
                }
                int m6099pp = c1417y.m6099pp();
                int m6098po4 = c1417y.m6098po();
                z3 = z7;
                i4 = c1417y.m6098po();
                j3 = j4;
                arrayList = arrayList2;
                long j5 = m6105pv2;
                i2 = m6099pp;
                i3 = m6098po4;
                j2 = j5;
                boolean z10 = z6;
                z2 = z4;
                z = z10;
            }
            return new b(m6105pv, z5, z, z3, arrayList, j2, z2, j3, i2, i3, i4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: B */
        public void m4868B(Parcel parcel) {
            parcel.writeLong(this.f4068Ks);
            parcel.writeByte(this.f4069Kt ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f4070Ku ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f4071Kv ? (byte) 1 : (byte) 0);
            int size = this.f4072Kz.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                this.f4072Kz.get(i2).m4864B(parcel);
            }
            parcel.writeLong(this.f4067KJ);
            parcel.writeByte(this.f4062KA ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f4063KB);
            parcel.writeInt(this.f4064KC);
            parcel.writeInt(this.f4065KD);
            parcel.writeInt(this.f4066KE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: H */
        public static b m4869H(Parcel parcel) {
            return new b(parcel);
        }
    }

    /* renamed from: com.applovin.exoplayer2.g.g.f$a */
    public static final class a {

        /* renamed from: KF */
        public final int f4060KF;

        /* renamed from: KJ */
        public final long f4061KJ;

        private a(int i2, long j2) {
            this.f4060KF = i2;
            this.f4061KJ = j2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: F */
        public static a m4865F(Parcel parcel) {
            return new a(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: B */
        public void m4864B(Parcel parcel) {
            parcel.writeInt(this.f4060KF);
            parcel.writeLong(this.f4061KJ);
        }
    }

    private C1251f(List<b> list) {
        this.f4059KI = Collections.unmodifiableList(list);
    }

    private C1251f(Parcel parcel) {
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            arrayList.add(b.m4869H(parcel));
        }
        this.f4059KI = Collections.unmodifiableList(arrayList);
    }

    /* renamed from: Y */
    static C1251f m4861Y(C1417y c1417y) {
        int m6098po = c1417y.m6098po();
        ArrayList arrayList = new ArrayList(m6098po);
        for (int i2 = 0; i2 < m6098po; i2++) {
            arrayList.add(b.m4871Z(c1417y));
        }
        return new C1251f(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        int size = this.f4059KI.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            this.f4059KI.get(i3).m4868B(parcel);
        }
    }
}
