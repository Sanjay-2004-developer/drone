package sg.bigo.ads.p447ad.interstitial;

import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.lang.reflect.Array;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.core.p498d.C9252a;

/* renamed from: sg.bigo.ads.ad.interstitial.f */
/* loaded from: classes4.dex */
public final class C8968f {

    /* renamed from: a */
    int f25587a = 1;

    /* renamed from: b */
    int f25588b = 2;

    /* renamed from: c */
    int f25589c = 3;

    /* renamed from: d */
    int f25590d = 4;

    /* renamed from: e */
    int f25591e = 5;

    /* renamed from: f */
    int f25592f = 6;

    /* renamed from: g */
    int f25593g = 7;

    /* renamed from: h */
    int f25594h = 8;

    /* renamed from: i */
    int f25595i = 1;

    /* renamed from: j */
    int f25596j = 2;

    /* renamed from: k */
    long f25597k = 0;

    /* renamed from: l */
    long f25598l = 0;

    /* renamed from: m */
    long f25599m = 0;

    /* renamed from: n */
    int[] f25600n = new int[10];

    /* renamed from: o */
    long[] f25601o = new long[10];

    /* renamed from: p */
    long[] f25602p = new long[10];

    /* renamed from: q */
    boolean[][] f25603q = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, 10, 10);

    /* renamed from: r */
    boolean[][] f25604r = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, 10, 10);

    /* renamed from: s */
    boolean f25605s = false;

    /* renamed from: a */
    private int m29813a() {
        return (this.f25597k == 0 || SystemClock.elapsedRealtime() - this.f25597k > DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) ? this.f25596j : this.f25595i;
    }

    /* renamed from: a */
    private void m29814a(InterfaceC9007c interfaceC9007c, int i2, int i3) {
        try {
            boolean[] zArr = this.f25604r[i3];
            if (zArr[i2]) {
                return;
            }
            zArr[i2] = true;
            C9252a.m31131a(interfaceC9007c, i2, i3, SystemClock.elapsedRealtime() - this.f25602p[i2]);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private void m29815a(InterfaceC9007c interfaceC9007c, int i2, int i3, int i4, int i5, int i6, int i7) {
        long elapsedRealtime;
        long j2;
        try {
            if (this.f25605s) {
                return;
            }
            boolean[] zArr = this.f25603q[i3];
            if (zArr[i2]) {
                return;
            }
            zArr[i2] = true;
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - this.f25601o[i2];
            if (i2 == this.f25587a) {
                elapsedRealtime = SystemClock.elapsedRealtime();
                j2 = this.f25601o[i2];
            } else {
                elapsedRealtime = SystemClock.elapsedRealtime();
                j2 = this.f25598l;
            }
            C9252a.m31132a(interfaceC9007c, i2, i3, elapsedRealtime2, elapsedRealtime - j2, i4, i5, i6, i7);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    final void m29816a(int i2) {
        try {
            long[] jArr = this.f25601o;
            if (jArr[i2] == 0) {
                jArr[i2] = SystemClock.elapsedRealtime();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    final void m29817a(InterfaceC9007c interfaceC9007c, int i2) {
        try {
            long[] jArr = this.f25601o;
            if (jArr[i2] == 0) {
                jArr[i2] = SystemClock.elapsedRealtime();
            }
            if (this.f25602p[i2] != 0) {
                int[] iArr = this.f25600n;
                int i3 = iArr[i2];
                iArr[i2] = 0;
                m29814a(interfaceC9007c, i2, i3);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    final void m29818a(InterfaceC9007c interfaceC9007c, int i2, int i3, int i4, int i5, int i6) {
        try {
            this.f25602p[i2] = SystemClock.elapsedRealtime();
            this.f25600n[i2] = m29813a();
            m29815a(interfaceC9007c, i2, this.f25600n[i2], i3, i4, i5, i6);
        } catch (Exception unused) {
        }
    }
}
