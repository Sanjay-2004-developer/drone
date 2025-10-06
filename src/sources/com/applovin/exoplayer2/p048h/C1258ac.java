package com.applovin.exoplayer2.p048h;

import android.os.Bundle;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.InterfaceC1211g;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1395c;
import com.applovin.exoplayer2.p063l.C1409q;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.h.ac */
/* loaded from: classes.dex */
public final class C1258ac implements InterfaceC1211g {

    /* renamed from: br */
    public static final InterfaceC1211g.a<C1258ac> f4121br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.h.ac$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.InterfaceC1211g.a
        public final InterfaceC1211g fromBundle(Bundle bundle) {
            C1258ac m4927v;
            m4927v = C1258ac.m4927v(bundle);
            return m4927v;
        }
    };

    /* renamed from: NF */
    private final C1468v[] f4122NF;

    /* renamed from: dS */
    private int f4123dS;

    /* renamed from: fR */
    public final int f4124fR;

    /* renamed from: ea */
    private static int m4924ea(int i2) {
        return i2 | 16384;
    }

    public C1258ac(C1468v... c1468vArr) {
        C1383a.checkArgument(c1468vArr.length > 0);
        this.f4122NF = c1468vArr;
        this.f4124fR = c1468vArr.length;
        m4925lL();
    }

    /* renamed from: dZ */
    public C1468v m4928dZ(int i2) {
        return this.f4122NF[i2];
    }

    /* renamed from: w */
    public int m4929w(C1468v c1468v) {
        int i2 = 0;
        while (true) {
            C1468v[] c1468vArr = this.f4122NF;
            if (i2 >= c1468vArr.length) {
                return -1;
            }
            if (c1468v == c1468vArr[i2]) {
                return i2;
            }
            i2++;
        }
    }

    public int hashCode() {
        if (this.f4123dS == 0) {
            this.f4123dS = IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Arrays.hashCode(this.f4122NF);
        }
        return this.f4123dS;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1258ac c1258ac = (C1258ac) obj;
        return this.f4124fR == c1258ac.f4124fR && Arrays.equals(this.f4122NF, c1258ac.f4122NF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public static /* synthetic */ C1258ac m4927v(Bundle bundle) {
        return new C1258ac((C1468v[]) C1395c.m5939a(C1468v.f5507br, bundle.getParcelableArrayList(m4926t(0)), AbstractC0992s.m3514ga()).toArray(new C1468v[0]));
    }

    /* renamed from: t */
    private static String m4926t(int i2) {
        return Integer.toString(i2, 36);
    }

    /* renamed from: lL */
    private void m4925lL() {
        String m4923aa = m4923aa(this.f4122NF[0].f5530dq);
        int m4924ea = m4924ea(this.f4122NF[0].f5532ds);
        int i2 = 1;
        while (true) {
            C1468v[] c1468vArr = this.f4122NF;
            if (i2 >= c1468vArr.length) {
                return;
            }
            if (!m4923aa.equals(m4923aa(c1468vArr[i2].f5530dq))) {
                m4922a("languages", this.f4122NF[0].f5530dq, this.f4122NF[i2].f5530dq, i2);
                return;
            } else {
                if (m4924ea != m4924ea(this.f4122NF[i2].f5532ds)) {
                    m4922a("role flags", Integer.toBinaryString(this.f4122NF[0].f5532ds), Integer.toBinaryString(this.f4122NF[i2].f5532ds), i2);
                    return;
                }
                i2++;
            }
        }
    }

    /* renamed from: aa */
    private static String m4923aa(String str) {
        return (str == null || str.equals(C7963C.LANGUAGE_UNDETERMINED)) ? "" : str;
    }

    /* renamed from: a */
    private static void m4922a(String str, String str2, String str3, int i2) {
        C1409q.m5997c("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i2 + ")"));
    }
}
