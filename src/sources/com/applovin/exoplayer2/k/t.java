package com.applovin.exoplayer2.k;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.common.base.Predicate;
import com.applovin.exoplayer2.k.i;
import com.applovin.exoplayer2.k.t;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface t extends i {
    public static final Predicate<String> aaJ = new Predicate() { // from class: com.applovin.exoplayer2.k.t$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.common.base.Predicate
        public final boolean apply(Object obj) {
            return t.CC.aP((String) obj);
        }
    };

    public interface b extends i.a {
        @Override // com.applovin.exoplayer2.k.i.a
        /* synthetic */ i of();

        t ox();

        /* renamed from: com.applovin.exoplayer2.k.t$b$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
        }
    }

    public static final class f {
        private final Map<String, String> aaO = new HashMap();
        private Map<String, String> aaP;

        public synchronized Map<String, String> oy() {
            if (this.aaP == null) {
                this.aaP = Collections.unmodifiableMap(new HashMap(this.aaO));
            }
            return this.aaP;
        }
    }

    /* renamed from: com.applovin.exoplayer2.k.t$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        static {
            Predicate<String> predicate = t.aaJ;
        }

        public static /* synthetic */ boolean aP(String str) {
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

    public static class c extends j {
        public final int bs;
        public final l tw;

        private static int J(int i2, int i3) {
            if (i2 == 2000 && i3 == 1) {
                return 2001;
            }
            return i2;
        }

        public static c a(IOException iOException, l lVar, int i2) {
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
                return new a(iOException, lVar);
            }
            return new c(iOException, lVar, i3, i2);
        }

        public c(l lVar, int i2, int i3) {
            super(J(i2, i3));
            this.tw = lVar;
            this.bs = i3;
        }

        public c(String str, l lVar, int i2, int i3) {
            super(str, J(i2, i3));
            this.tw = lVar;
            this.bs = i3;
        }

        public c(IOException iOException, l lVar, int i2, int i3) {
            super(iOException, J(i2, i3));
            this.tw = lVar;
            this.bs = i3;
        }

        public c(String str, IOException iOException, l lVar, int i2, int i3) {
            super(str, iOException, J(i2, i3));
            this.tw = lVar;
            this.bs = i3;
        }
    }

    public static final class a extends c {
        public a(IOException iOException, l lVar) {
            super("Cleartext HTTP traffic not permitted. See https://exoplayer.dev/issues/cleartext-not-permitted", iOException, lVar, 2007, 1);
        }
    }

    public static final class d extends c {
        public final String aaK;

        public d(String str, l lVar) {
            super("Invalid content type: " + str, lVar, 2003, 1);
            this.aaK = str;
        }
    }

    public static final class e extends c {
        public final int aaC;
        public final String aaL;
        public final Map<String, List<String>> aaM;
        public final byte[] aaN;

        public e(int i2, String str, IOException iOException, Map<String, List<String>> map, l lVar, byte[] bArr) {
            super("Response code: " + i2, iOException, lVar, 2004, 1);
            this.aaC = i2;
            this.aaL = str;
            this.aaM = map;
            this.aaN = bArr;
        }
    }
}
