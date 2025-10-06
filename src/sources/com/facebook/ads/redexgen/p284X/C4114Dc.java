package com.facebook.ads.redexgen.p284X;

import android.os.Parcel;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Dc */
/* loaded from: assets/audience_network.dex */
public final class C4114Dc {
    public static String[] A0B = {"WSNeg6N0n7AIShfXSzX5HQmTc8kFkZEc", "6rZRvoV62oNyzf", "F27AMpNiqyccCa5EB6sKY7eKfEMSqhrd", "FVKbL9f5FAHwz7hiZMN0u1v1YdCbdeYK", "vVfLkZocD1NxPHhP9fXAXrt0GsgaX4xN", "cFmUa63iy9OAJJOa0jT7jB1cdvdJ4hQa", "2QFrNOOxadMtahUuhILPt16xKsmCtJsL", "J"};
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final List<C4113Db> A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C4114Dc A02(C4361Hh c4361Hh) {
        long A0M = c4361Hh.A0M();
        boolean z = (c4361Hh.A0E() & 128) != 0;
        boolean z2 = false;
        boolean z3 = false;
        long j2 = C7963C.TIME_UNSET;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        boolean z4 = false;
        long j3 = C7963C.TIME_UNSET;
        if (!z) {
            int A0E = c4361Hh.A0E();
            z2 = (A0E & 128) != 0;
            z3 = (A0E & 64) != 0;
            if (A0B[7].length() != 1) {
                throw new RuntimeException();
            }
            A0B[1] = "02B3CRg7kTq01s";
            boolean z5 = (A0E & 32) != 0;
            if (z3) {
                j2 = c4361Hh.A0M();
            }
            if (z3) {
                String[] strArr = A0B;
                if (strArr[0].charAt(5) == strArr[5].charAt(5)) {
                    A0B[1] = "Wfp3iGqyia9VmI";
                }
            } else {
                int A0E2 = c4361Hh.A0E();
                arrayList = new ArrayList(A0E2);
                for (int i5 = 0; i5 < A0E2; i5++) {
                    arrayList.add(new C4113Db(c4361Hh.A0E(), c4361Hh.A0M(), null));
                }
            }
            if (z5) {
                long A0E3 = c4361Hh.A0E();
                z4 = (128 & A0E3) != 0;
                j3 = (1000 * (((1 & A0E3) << 32) | c4361Hh.A0M())) / 90;
            }
            i2 = c4361Hh.A0I();
            i3 = c4361Hh.A0E();
            i4 = c4361Hh.A0E();
        }
        return new C4114Dc(A0M, z, z2, z3, arrayList, j2, z4, j3, i2, i3, i4);
    }

    public C4114Dc(long j2, boolean z, boolean z2, boolean z3, List<C4113Db> list, long j3, boolean z4, long j4, int i2, int i3, int i4) {
        this.A04 = j2;
        this.A0A = z;
        this.A08 = z2;
        this.A09 = z3;
        this.A06 = Collections.unmodifiableList(list);
        this.A05 = j3;
        this.A07 = z4;
        this.A03 = j4;
        this.A02 = i2;
        this.A00 = i3;
        this.A01 = i4;
    }

    public C4114Dc(Parcel parcel) {
        C4113Db A00;
        this.A04 = parcel.readLong();
        this.A0A = parcel.readByte() == 1;
        this.A08 = parcel.readByte() == 1;
        this.A09 = parcel.readByte() == 1;
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            A00 = C4113Db.A00(parcel);
            arrayList.add(A00);
        }
        this.A06 = Collections.unmodifiableList(arrayList);
        this.A05 = parcel.readLong();
        int componentSpliceListLength = parcel.readByte();
        this.A07 = componentSpliceListLength == 1;
        this.A03 = parcel.readLong();
        int componentSpliceListLength2 = parcel.readInt();
        this.A02 = componentSpliceListLength2;
        int componentSpliceListLength3 = parcel.readInt();
        this.A00 = componentSpliceListLength3;
        int componentSpliceListLength4 = parcel.readInt();
        this.A01 = componentSpliceListLength4;
    }

    public static C4114Dc A00(Parcel parcel) {
        return new C4114Dc(parcel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04(Parcel parcel) {
        parcel.writeLong(this.A04);
        parcel.writeByte(this.A0A ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A08 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A09 ? (byte) 1 : (byte) 0);
        int size = this.A06.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.A06.get(i2).A02(parcel);
        }
        parcel.writeLong(this.A05);
        byte b2 = this.A07 ? (byte) 1 : (byte) 0;
        if (A0B[1].length() != 14) {
            throw new RuntimeException();
        }
        A0B[1] = "FoD8YYsiaA11j5";
        parcel.writeByte(b2);
        parcel.writeLong(this.A03);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
    }
}
