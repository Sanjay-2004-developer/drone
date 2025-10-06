package sg.bigo.ads.ad.interstitial;

import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.lang.reflect.Array;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    int f17857a = 1;

    /* renamed from: b, reason: collision with root package name */
    int f17858b = 2;

    /* renamed from: c, reason: collision with root package name */
    int f17859c = 3;

    /* renamed from: d, reason: collision with root package name */
    int f17860d = 4;

    /* renamed from: e, reason: collision with root package name */
    int f17861e = 5;

    /* renamed from: f, reason: collision with root package name */
    int f17862f = 6;

    /* renamed from: g, reason: collision with root package name */
    int f17863g = 7;

    /* renamed from: h, reason: collision with root package name */
    int f17864h = 8;

    /* renamed from: i, reason: collision with root package name */
    int f17865i = 1;

    /* renamed from: j, reason: collision with root package name */
    int f17866j = 2;

    /* renamed from: k, reason: collision with root package name */
    long f17867k = 0;

    /* renamed from: l, reason: collision with root package name */
    long f17868l = 0;

    /* renamed from: m, reason: collision with root package name */
    long f17869m = 0;

    /* renamed from: n, reason: collision with root package name */
    int[] f17870n = new int[10];

    /* renamed from: o, reason: collision with root package name */
    long[] f17871o = new long[10];

    /* renamed from: p, reason: collision with root package name */
    long[] f17872p = new long[10];

    /* renamed from: q, reason: collision with root package name */
    boolean[][] f17873q = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, 10, 10);

    /* renamed from: r, reason: collision with root package name */
    boolean[][] f17874r = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, 10, 10);

    /* renamed from: s, reason: collision with root package name */
    boolean f17875s = false;

    private int a() {
        return (this.f17867k == 0 || SystemClock.elapsedRealtime() - this.f17867k > DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) ? this.f17866j : this.f17865i;
    }

    private void a(sg.bigo.ads.api.core.c cVar, int i2, int i3) {
        try {
            boolean[] zArr = this.f17874r[i3];
            if (zArr[i2]) {
                return;
            }
            zArr[i2] = true;
            sg.bigo.ads.core.d.a.a(cVar, i2, i3, SystemClock.elapsedRealtime() - this.f17872p[i2]);
        } catch (Exception unused) {
        }
    }

    private void a(sg.bigo.ads.api.core.c cVar, int i2, int i3, int i4, int i5, int i6, int i7) {
        long elapsedRealtime;
        long j2;
        try {
            if (this.f17875s) {
                return;
            }
            boolean[] zArr = this.f17873q[i3];
            if (zArr[i2]) {
                return;
            }
            zArr[i2] = true;
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - this.f17871o[i2];
            if (i2 == this.f17857a) {
                elapsedRealtime = SystemClock.elapsedRealtime();
                j2 = this.f17871o[i2];
            } else {
                elapsedRealtime = SystemClock.elapsedRealtime();
                j2 = this.f17868l;
            }
            sg.bigo.ads.core.d.a.a(cVar, i2, i3, elapsedRealtime2, elapsedRealtime - j2, i4, i5, i6, i7);
        } catch (Exception unused) {
        }
    }

    final void a(int i2) {
        try {
            long[] jArr = this.f17871o;
            if (jArr[i2] == 0) {
                jArr[i2] = SystemClock.elapsedRealtime();
            }
        } catch (Exception unused) {
        }
    }

    final void a(sg.bigo.ads.api.core.c cVar, int i2) {
        try {
            long[] jArr = this.f17871o;
            if (jArr[i2] == 0) {
                jArr[i2] = SystemClock.elapsedRealtime();
            }
            if (this.f17872p[i2] != 0) {
                int[] iArr = this.f17870n;
                int i3 = iArr[i2];
                iArr[i2] = 0;
                a(cVar, i2, i3);
            }
        } catch (Exception unused) {
        }
    }

    final void a(sg.bigo.ads.api.core.c cVar, int i2, int i3, int i4, int i5, int i6) {
        try {
            this.f17872p[i2] = SystemClock.elapsedRealtime();
            this.f17870n[i2] = a();
            a(cVar, i2, this.f17870n[i2], i3, i4, i5, i6);
        } catch (Exception unused) {
        }
    }
}
