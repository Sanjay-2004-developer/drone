package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.p284X.C4115Dd;
import com.facebook.ads.redexgen.p284X.C4361Hh;
import com.facebook.ads.redexgen.p284X.C4373Ht;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* loaded from: assets/audience_network.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static String[] A02 = {"sG", "SKgiCa5d9ZEELz", "pKJUtOIsmSdeWRhSmfkg", "RYqFvMPt4ygOGY", "4ulFqSy6k9HwIYoxn5tcLFNrNsE", "F6U", "Ool37D46w9DvUWXVHkToeSd93UD8I33w", "iJFoxGzstNUDxHZj"};
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new C4115Dd();
    public final long A00;
    public final long A01;

    public TimeSignalCommand(long j2, long j3) {
        this.A01 = j2;
        this.A00 = j3;
    }

    public /* synthetic */ TimeSignalCommand(long j2, long j3, C4115Dd c4115Dd) {
        this(j2, j3);
    }

    public static long A00(C4361Hh c4361Hh, long j2) {
        long A0E = c4361Hh.A0E();
        if ((128 & A0E) == 0) {
            return C7963C.TIME_UNSET;
        }
        long j3 = (1 & A0E) << 32;
        long A0M = c4361Hh.A0M();
        String[] strArr = A02;
        if (strArr[7].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[1] = "aue9bKRLYwGt4M";
        strArr2[3] = "U8dfBAcmUh1N3t";
        return ((j3 | A0M) + j2) & 8589934591L;
    }

    public static TimeSignalCommand A01(C4361Hh c4361Hh, long j2, C4373Ht c4373Ht) {
        long A00 = A00(c4361Hh, j2);
        return new TimeSignalCommand(A00, c4373Ht.A07(A00));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A00);
    }
}
