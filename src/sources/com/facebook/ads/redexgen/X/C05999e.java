package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* renamed from: com.facebook.ads.redexgen.X.9e, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C05999e {
    public final int A00;
    public final long A01;
    public final long A02;
    public final AbstractC06199z A03;
    public final EW A04;
    public final TrackGroupArray A05;
    public final GS A06;
    public final Object A07;
    public final boolean A08;
    public volatile long A09;
    public volatile long A0A;

    public C05999e(AbstractC06199z abstractC06199z, long j2, TrackGroupArray trackGroupArray, GS gs) {
        this(abstractC06199z, null, new EW(0), j2, C.TIME_UNSET, 1, false, trackGroupArray, gs);
    }

    public C05999e(AbstractC06199z abstractC06199z, Object obj, EW ew, long j2, long j3, int i2, boolean z, TrackGroupArray trackGroupArray, GS gs) {
        this.A03 = abstractC06199z;
        this.A07 = obj;
        this.A04 = ew;
        this.A02 = j2;
        this.A01 = j3;
        this.A0A = j2;
        this.A09 = j2;
        this.A00 = i2;
        this.A08 = z;
        this.A05 = trackGroupArray;
        this.A06 = gs;
    }

    public static void A00(C05999e c05999e, C05999e c05999e2) {
        c05999e2.A0A = c05999e.A0A;
        c05999e2.A09 = c05999e.A09;
    }

    public final C05999e A01(int i2) {
        C05999e c05999e = new C05999e(this.A03, this.A07, this.A04.A00(i2), this.A02, this.A01, this.A00, this.A08, this.A05, this.A06);
        A00(this, c05999e);
        return c05999e;
    }

    public final C05999e A02(int i2) {
        C05999e playbackInfo = new C05999e(this.A03, this.A07, this.A04, this.A02, this.A01, i2, this.A08, this.A05, this.A06);
        A00(this, playbackInfo);
        return playbackInfo;
    }

    public final C05999e A03(AbstractC06199z abstractC06199z, Object obj) {
        C05999e playbackInfo = new C05999e(abstractC06199z, obj, this.A04, this.A02, this.A01, this.A00, this.A08, this.A05, this.A06);
        A00(this, playbackInfo);
        return playbackInfo;
    }

    public final C05999e A04(EW ew, long j2, long j3) {
        long j4 = j3;
        AbstractC06199z abstractC06199z = this.A03;
        Object obj = this.A07;
        if (!ew.A01()) {
            j4 = C.TIME_UNSET;
        }
        return new C05999e(abstractC06199z, obj, ew, j2, j4, this.A00, this.A08, this.A05, this.A06);
    }

    public final C05999e A05(TrackGroupArray trackGroupArray, GS gs) {
        C05999e playbackInfo = new C05999e(this.A03, this.A07, this.A04, this.A02, this.A01, this.A00, this.A08, trackGroupArray, gs);
        A00(this, playbackInfo);
        return playbackInfo;
    }

    public final C05999e A06(boolean z) {
        C05999e playbackInfo = new C05999e(this.A03, this.A07, this.A04, this.A02, this.A01, this.A00, z, this.A05, this.A06);
        A00(this, playbackInfo);
        return playbackInfo;
    }
}
