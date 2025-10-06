package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.facebook.ads.redexgen.X.9e */
/* loaded from: assets/audience_network.dex */
public final class C38879e {
    public final int A00;
    public final long A01;
    public final long A02;
    public final AbstractC39089z A03;
    public final C4168EW A04;
    public final TrackGroupArray A05;
    public final C4284GS A06;
    public final Object A07;
    public final boolean A08;
    public volatile long A09;
    public volatile long A0A;

    public C38879e(AbstractC39089z abstractC39089z, long j2, TrackGroupArray trackGroupArray, C4284GS c4284gs) {
        this(abstractC39089z, null, new C4168EW(0), j2, C7963C.TIME_UNSET, 1, false, trackGroupArray, c4284gs);
    }

    public C38879e(AbstractC39089z abstractC39089z, Object obj, C4168EW c4168ew, long j2, long j3, int i2, boolean z, TrackGroupArray trackGroupArray, C4284GS c4284gs) {
        this.A03 = abstractC39089z;
        this.A07 = obj;
        this.A04 = c4168ew;
        this.A02 = j2;
        this.A01 = j3;
        this.A0A = j2;
        this.A09 = j2;
        this.A00 = i2;
        this.A08 = z;
        this.A05 = trackGroupArray;
        this.A06 = c4284gs;
    }

    public static void A00(C38879e c38879e, C38879e c38879e2) {
        c38879e2.A0A = c38879e.A0A;
        c38879e2.A09 = c38879e.A09;
    }

    public final C38879e A01(int i2) {
        C38879e c38879e = new C38879e(this.A03, this.A07, this.A04.A00(i2), this.A02, this.A01, this.A00, this.A08, this.A05, this.A06);
        A00(this, c38879e);
        return c38879e;
    }

    public final C38879e A02(int i2) {
        C38879e playbackInfo = new C38879e(this.A03, this.A07, this.A04, this.A02, this.A01, i2, this.A08, this.A05, this.A06);
        A00(this, playbackInfo);
        return playbackInfo;
    }

    public final C38879e A03(AbstractC39089z abstractC39089z, Object obj) {
        C38879e playbackInfo = new C38879e(abstractC39089z, obj, this.A04, this.A02, this.A01, this.A00, this.A08, this.A05, this.A06);
        A00(this, playbackInfo);
        return playbackInfo;
    }

    public final C38879e A04(C4168EW c4168ew, long j2, long j3) {
        long j4 = j3;
        AbstractC39089z abstractC39089z = this.A03;
        Object obj = this.A07;
        if (!c4168ew.A01()) {
            j4 = C7963C.TIME_UNSET;
        }
        return new C38879e(abstractC39089z, obj, c4168ew, j2, j4, this.A00, this.A08, this.A05, this.A06);
    }

    public final C38879e A05(TrackGroupArray trackGroupArray, C4284GS c4284gs) {
        C38879e playbackInfo = new C38879e(this.A03, this.A07, this.A04, this.A02, this.A01, this.A00, this.A08, trackGroupArray, c4284gs);
        A00(this, playbackInfo);
        return playbackInfo;
    }

    public final C38879e A06(boolean z) {
        C38879e playbackInfo = new C38879e(this.A03, this.A07, this.A04, this.A02, this.A01, this.A00, z, this.A05, this.A06);
        A00(this, playbackInfo);
        return playbackInfo;
    }
}
