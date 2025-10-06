package com.applovin.exoplayer2.p062k;

import android.net.Uri;
import com.applovin.exoplayer2.p063l.C1383a;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.sdk.constants.C7198a;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.k.l */
/* loaded from: classes.dex */
public final class C1367l {

    /* renamed from: Jx */
    public final String f4991Jx;

    /* renamed from: ZA */
    public final Map<String, String> f4992ZA;

    /* renamed from: ZB */
    @Deprecated
    public final long f4993ZB;

    /* renamed from: ZC */
    public final Object f4994ZC;

    /* renamed from: Zx */
    public final long f4995Zx;

    /* renamed from: Zy */
    public final int f4996Zy;

    /* renamed from: Zz */
    public final byte[] f4997Zz;

    /* renamed from: ef */
    public final Uri f4998ef;

    /* renamed from: jF */
    public final int f4999jF;

    /* renamed from: uc */
    public final long f5000uc;

    /* renamed from: wC */
    public final long f5001wC;

    /* renamed from: com.applovin.exoplayer2.k.l$a */
    public static final class a {

        /* renamed from: Jx */
        private String f5002Jx;

        /* renamed from: ZA */
        private Map<String, String> f5003ZA;

        /* renamed from: ZC */
        private Object f5004ZC;

        /* renamed from: Zx */
        private long f5005Zx;

        /* renamed from: Zy */
        private int f5006Zy;

        /* renamed from: Zz */
        private byte[] f5007Zz;

        /* renamed from: ef */
        private Uri f5008ef;

        /* renamed from: jF */
        private int f5009jF;

        /* renamed from: uc */
        private long f5010uc;

        /* renamed from: wC */
        private long f5011wC;

        public a() {
            this.f5006Zy = 1;
            this.f5003ZA = Collections.emptyMap();
            this.f5011wC = -1L;
        }

        private a(C1367l c1367l) {
            this.f5008ef = c1367l.f4998ef;
            this.f5005Zx = c1367l.f4995Zx;
            this.f5006Zy = c1367l.f4996Zy;
            this.f5007Zz = c1367l.f4997Zz;
            this.f5003ZA = c1367l.f4992ZA;
            this.f5010uc = c1367l.f5000uc;
            this.f5011wC = c1367l.f5001wC;
            this.f5002Jx = c1367l.f4991Jx;
            this.f5009jF = c1367l.f4999jF;
            this.f5004ZC = c1367l.f4994ZC;
        }

        /* renamed from: aK */
        public a m5703aK(String str) {
            this.f5008ef = Uri.parse(str);
            return this;
        }

        /* renamed from: e */
        public a m5707e(Uri uri) {
            this.f5008ef = uri;
            return this;
        }

        /* renamed from: fh */
        public a m5708fh(int i2) {
            this.f5006Zy = i2;
            return this;
        }

        /* renamed from: G */
        public a m5702G(byte[] bArr) {
            this.f5007Zz = bArr;
            return this;
        }

        /* renamed from: d */
        public a m5706d(Map<String, String> map) {
            this.f5003ZA = map;
            return this;
        }

        /* renamed from: bl */
        public a m5705bl(long j2) {
            this.f5010uc = j2;
            return this;
        }

        /* renamed from: aL */
        public a m5704aL(String str) {
            this.f5002Jx = str;
            return this;
        }

        /* renamed from: fi */
        public a m5709fi(int i2) {
            this.f5009jF = i2;
            return this;
        }

        /* renamed from: oj */
        public C1367l m5710oj() {
            C1383a.m5795q(this.f5008ef, "The uri must be set.");
            return new C1367l(this.f5008ef, this.f5005Zx, this.f5006Zy, this.f5007Zz, this.f5003ZA, this.f5010uc, this.f5011wC, this.f5002Jx, this.f5009jF, this.f5004ZC);
        }
    }

    /* renamed from: ff */
    public static String m5698ff(int i2) {
        if (i2 == 1) {
            return "GET";
        }
        if (i2 == 2) {
            return "POST";
        }
        if (i2 == 3) {
            return VersionInfo.GIT_BRANCH;
        }
        throw new IllegalStateException();
    }

    private C1367l(Uri uri, long j2, int i2, byte[] bArr, Map<String, String> map, long j3, long j4, String str, int i3, Object obj) {
        byte[] bArr2 = bArr;
        long j5 = j2 + j3;
        boolean z = true;
        C1383a.checkArgument(j5 >= 0);
        C1383a.checkArgument(j3 >= 0);
        if (j4 <= 0 && j4 != -1) {
            z = false;
        }
        C1383a.checkArgument(z);
        this.f4998ef = uri;
        this.f4995Zx = j2;
        this.f4996Zy = i2;
        this.f4997Zz = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f4992ZA = Collections.unmodifiableMap(new HashMap(map));
        this.f5000uc = j3;
        this.f4993ZB = j5;
        this.f5001wC = j4;
        this.f4991Jx = str;
        this.f4999jF = i3;
        this.f4994ZC = obj;
    }

    /* renamed from: fg */
    public boolean m5699fg(int i2) {
        return (this.f4999jF & i2) == i2;
    }

    /* renamed from: oh */
    public final String m5700oh() {
        return m5698ff(this.f4996Zy);
    }

    /* renamed from: oi */
    public a m5701oi() {
        return new a();
    }

    public String toString() {
        return "DataSpec[" + m5700oh() + " " + this.f4998ef + ", " + this.f5000uc + ", " + this.f5001wC + ", " + this.f4991Jx + ", " + this.f4999jF + C7198a.i.f17669e;
    }
}
