package com.applovin.exoplayer2.p027d;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import com.applovin.exoplayer2.C1253h;
import com.applovin.exoplayer2.p027d.C1066c;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.facebook.ads.AdError;

/* renamed from: com.applovin.exoplayer2.d.j */
/* loaded from: classes.dex */
public final class C1073j {
    /* renamed from: b */
    public static int m3760b(Exception exc, int i2) {
        if (C1392ai.acV >= 21 && b.m3763d(exc)) {
            return b.m3764e(exc);
        }
        if (C1392ai.acV >= 23 && c.m3765f(exc)) {
            return 6006;
        }
        if (C1392ai.acV >= 18 && a.m3761b(exc)) {
            return AdError.ICONVIEW_MISSING_ERROR_CODE;
        }
        if (C1392ai.acV >= 18 && a.m3762c(exc)) {
            return 6007;
        }
        if (exc instanceof C1083t) {
            return AdError.MEDIAVIEW_MISSING_ERROR_CODE;
        }
        if (exc instanceof C1066c.d) {
            return AdError.AD_ASSETS_UNSUPPORTED_TYPE_ERROR_CODE;
        }
        if (exc instanceof C1080q) {
            return 6008;
        }
        if (i2 == 1) {
            return 6006;
        }
        if (i2 == 2) {
            return 6004;
        }
        if (i2 == 3) {
            return AdError.ICONVIEW_MISSING_ERROR_CODE;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: com.applovin.exoplayer2.d.j$a */
    private static final class a {
        /* renamed from: b */
        public static boolean m3761b(Throwable th) {
            return th instanceof NotProvisionedException;
        }

        /* renamed from: c */
        public static boolean m3762c(Throwable th) {
            return th instanceof DeniedByServerException;
        }
    }

    /* renamed from: com.applovin.exoplayer2.d.j$b */
    private static final class b {
        /* renamed from: d */
        public static boolean m3763d(Throwable th) {
            return th instanceof MediaDrm.MediaDrmStateException;
        }

        /* renamed from: e */
        public static int m3764e(Throwable th) {
            return C1253h.m4882r(C1392ai.m5888bl(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        }
    }

    /* renamed from: com.applovin.exoplayer2.d.j$c */
    private static final class c {
        /* renamed from: f */
        public static boolean m3765f(Throwable th) {
            return th instanceof MediaDrmResetException;
        }
    }
}
