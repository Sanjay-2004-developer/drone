package com.applovin.exoplayer2.p062k;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.common.base.Predicate;
import com.applovin.exoplayer2.p062k.InterfaceC1364i;
import com.applovin.exoplayer2.p062k.InterfaceC1375t;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.k.t */
/* loaded from: classes.dex */
public interface InterfaceC1375t extends InterfaceC1364i {
    public static final Predicate<String> aaJ = new Predicate() { // from class: com.applovin.exoplayer2.k.t$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.common.base.Predicate
        public final boolean apply(Object obj) {
            return InterfaceC1375t.CC.m5751aP((String) obj);
        }
    };

    /* renamed from: com.applovin.exoplayer2.k.t$b */
    public interface b extends InterfaceC1364i.a {
        @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i.a
        /* renamed from: of */
        /* synthetic */ InterfaceC1364i mo5695of();

        /* renamed from: ox */
        InterfaceC1375t mo5744ox();

        /* renamed from: com.applovin.exoplayer2.k.t$b$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
        }
    }

    /* renamed from: com.applovin.exoplayer2.k.t$f */
    public static final class f {
        private final Map<String, String> aaO = new HashMap();
        private Map<String, String> aaP;

        /* renamed from: oy */
        public synchronized Map<String, String> m5754oy() {
            if (this.aaP == null) {
                this.aaP = Collections.unmodifiableMap(new HashMap(this.aaO));
            }
            return this.aaP;
        }
    }

    /* renamed from: com.applovin.exoplayer2.k.t$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        static {
            Predicate<String> predicate = InterfaceC1375t.aaJ;
        }

        /* renamed from: aP */
        public static /* synthetic */ boolean m5751aP(String str) {
            if (str == null) {
                return false;
            }
            String lowerCase = Ascii.toLowerCase(str);
            if (TextUtils.isEmpty(lowerCase)) {
                return false;
            }
            return ((lowerCase.contains("text") && !lowerCase.contains(MimeTypes.TEXT_VTT)) || lowerCase.contains("html") || lowerCase.contains("xml")) ? false : true;
        }
    }

    /* renamed from: com.applovin.exoplayer2.k.t$c */
    public static class c extends C1365j {

        /* renamed from: bs */
        public final int f5053bs;

        /* renamed from: tw */
        public final C1367l f5054tw;

        /* renamed from: J */
        private static int m5752J(int i2, int i3) {
            if (i2 == 2000 && i3 == 1) {
                return 2001;
            }
            return i2;
        }

        /* renamed from: a */
        public static c m5753a(IOException iOException, C1367l c1367l, int i2) {
            int i3;
            String message = iOException.getMessage();
            if (iOException instanceof SocketTimeoutException) {
                i3 = 2002;
            } else if (iOException instanceof InterruptedIOException) {
                i3 = 1004;
            } else {
                i3 = (message == null || !Ascii.toLowerCase(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
            }
            if (i3 == 2007) {
                return new a(iOException, c1367l);
            }
            return new c(iOException, c1367l, i3, i2);
        }

        public c(C1367l c1367l, int i2, int i3) {
            super(m5752J(i2, i3));
            this.f5054tw = c1367l;
            this.f5053bs = i3;
        }

        public c(String str, C1367l c1367l, int i2, int i3) {
            super(str, m5752J(i2, i3));
            this.f5054tw = c1367l;
            this.f5053bs = i3;
        }

        public c(IOException iOException, C1367l c1367l, int i2, int i3) {
            super(iOException, m5752J(i2, i3));
            this.f5054tw = c1367l;
            this.f5053bs = i3;
        }

        public c(String str, IOException iOException, C1367l c1367l, int i2, int i3) {
            super(str, iOException, m5752J(i2, i3));
            this.f5054tw = c1367l;
            this.f5053bs = i3;
        }
    }

    /* renamed from: com.applovin.exoplayer2.k.t$a */
    public static final class a extends c {
        public a(IOException iOException, C1367l c1367l) {
            super("Cleartext HTTP traffic not permitted. See https://exoplayer.dev/issues/cleartext-not-permitted", iOException, c1367l, 2007, 1);
        }
    }

    /* renamed from: com.applovin.exoplayer2.k.t$d */
    public static final class d extends c {
        public final String aaK;

        public d(String str, C1367l c1367l) {
            super("Invalid content type: " + str, c1367l, 2003, 1);
            this.aaK = str;
        }
    }

    /* renamed from: com.applovin.exoplayer2.k.t$e */
    public static final class e extends c {
        public final int aaC;
        public final String aaL;
        public final Map<String, List<String>> aaM;
        public final byte[] aaN;

        public e(int i2, String str, IOException iOException, Map<String, List<String>> map, C1367l c1367l, byte[] bArr) {
            super("Response code: " + i2, iOException, c1367l, 2004, 1);
            this.aaC = i2;
            this.aaL = str;
            this.aaM = map;
            this.aaN = bArr;
        }
    }
}
