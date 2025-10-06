package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.p284X.C4109DX;
import com.facebook.ads.redexgen.p284X.C4110DY;
import com.facebook.ads.redexgen.p284X.C4361Hh;
import com.facebook.ads.redexgen.p284X.C4373Ht;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static String[] A0D = {"rwcuqOJ6EdQ67q2Mv0J2HHeiL", "WP4j4wUrwc9dHeO22M7i1JH5Vq97obJg", "mJZdPTUXLZu74", "VLU2rxkJGeQdQarAjhhUo7gMPCvQOQS9", "TorhhvAEpNk7fEbKtUMeNjy7yeYkErzW", "2cgHesvtXq3tKj0PCMbQTWS3l1m9KzOv", "jB5ZWs0uqsLPN", "ipEqGNR1nINtqeP5fHPEDulQW"};
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new C4109DX();
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final List<C4110DY> A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public SpliceInsertCommand(long j2, boolean z, boolean z2, boolean z3, boolean z4, long j3, long j4, List<C4110DY> list, boolean z5, long j5, int i2, int i3, int i4) {
        this.A06 = j2;
        this.A0B = z;
        this.A09 = z2;
        this.A0A = z3;
        this.A0C = z4;
        this.A05 = j3;
        this.A04 = j4;
        this.A07 = Collections.unmodifiableList(list);
        this.A08 = z5;
        this.A03 = j5;
        this.A02 = i2;
        this.A00 = i3;
        this.A01 = i4;
    }

    public SpliceInsertCommand(Parcel parcel) {
        this.A06 = parcel.readLong();
        this.A0B = parcel.readByte() == 1;
        this.A09 = parcel.readByte() == 1;
        this.A0A = parcel.readByte() == 1;
        this.A0C = parcel.readByte() == 1;
        this.A05 = parcel.readLong();
        this.A04 = parcel.readLong();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            arrayList.add(C4110DY.A00(parcel));
        }
        this.A07 = Collections.unmodifiableList(arrayList);
        int componentSpliceListSize = parcel.readByte();
        this.A08 = componentSpliceListSize == 1;
        this.A03 = parcel.readLong();
        int componentSpliceListSize2 = parcel.readInt();
        this.A02 = componentSpliceListSize2;
        int componentSpliceListSize3 = parcel.readInt();
        this.A00 = componentSpliceListSize3;
        int componentSpliceListSize4 = parcel.readInt();
        this.A01 = componentSpliceListSize4;
    }

    public /* synthetic */ SpliceInsertCommand(Parcel parcel, C4109DX c4109dx) {
        this(parcel);
    }

    public static SpliceInsertCommand A00(C4361Hh c4361Hh, long j2, C4373Ht c4373Ht) {
        long A0M = c4361Hh.A0M();
        boolean z = (c4361Hh.A0E() & 128) != 0;
        boolean z2 = false;
        boolean outOfNetworkIndicator = false;
        boolean z3 = false;
        long j3 = C7963C.TIME_UNSET;
        List emptyList = Collections.emptyList();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        boolean z4 = false;
        long j4 = C7963C.TIME_UNSET;
        if (!z) {
            int A0E = c4361Hh.A0E();
            if (A0D[1].charAt(24) != '7') {
                A0D[4] = "wCIdN9eSc7apWAr1IiSVHk4IDh7dTuFq";
                z2 = (A0E & 128) != 0;
                outOfNetworkIndicator = (A0E & 64) != 0;
                boolean autoReturn = (A0E & 32) != 0;
                z3 = (A0E & 16) != 0;
                if (outOfNetworkIndicator && !z3) {
                    j3 = TimeSignalCommand.A00(c4361Hh, j2);
                }
                if (!outOfNetworkIndicator) {
                    int componentCount = c4361Hh.A0E();
                    emptyList = new ArrayList(componentCount);
                    for (int i5 = 0; i5 < componentCount; i5++) {
                        int componentTag = c4361Hh.A0E();
                        long j5 = C7963C.TIME_UNSET;
                        if (!z3) {
                            j5 = TimeSignalCommand.A00(c4361Hh, j2);
                        }
                        emptyList.add(new C4110DY(componentTag, j5, c4373Ht.A07(j5), null));
                    }
                }
                if (autoReturn) {
                    long A0E2 = c4361Hh.A0E();
                    z4 = (A0E2 & 128) != 0;
                    j4 = (1000 * (((A0E2 & 1) << 32) | c4361Hh.A0M())) / 90;
                }
                i2 = c4361Hh.A0I();
                i3 = c4361Hh.A0E();
                i4 = c4361Hh.A0E();
            } else {
                throw new RuntimeException();
            }
        }
        return new SpliceInsertCommand(A0M, z, z2, outOfNetworkIndicator, z3, j3, c4373Ht.A07(j3), emptyList, z4, j4, i2, i3, i4);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.A06);
        parcel.writeByte(this.A0B ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A09 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A0A ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A0C ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.A05);
        parcel.writeLong(this.A04);
        int size = this.A07.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            List<C4110DY> list = this.A07;
            if (A0D[3].length() != 32) {
                throw new RuntimeException();
            }
            String[] strArr = A0D;
            strArr[6] = "cIZczz40pT0Gu";
            strArr[2] = "8BKfMUSS1QcQc";
            list.get(i3).A01(parcel);
        }
        parcel.writeByte(this.A08 ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.A03);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
    }
}
