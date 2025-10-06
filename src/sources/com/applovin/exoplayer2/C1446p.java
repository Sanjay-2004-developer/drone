package com.applovin.exoplayer2;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.applovin.exoplayer2.InterfaceC1211g;
import com.applovin.exoplayer2.p048h.C1276o;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1395c;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.p */
/* loaded from: classes.dex */
public final class C1446p extends C0893ak {

    /* renamed from: br */
    public static final InterfaceC1211g.a<C1446p> f5172br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.p$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.InterfaceC1211g.a
        public final InterfaceC1211g fromBundle(Bundle bundle) {
            return C1446p.$r8$lambda$eNlJ4lrbvCLcY1ApNbk1B6ELKYw(bundle);
        }
    };

    /* renamed from: bs */
    public final int f5173bs;

    /* renamed from: bt */
    public final String f5174bt;

    /* renamed from: bu */
    public final int f5175bu;

    /* renamed from: bv */
    public final C1468v f5176bv;

    /* renamed from: bw */
    public final int f5177bw;

    /* renamed from: bx */
    public final C1276o f5178bx;

    /* renamed from: by */
    final boolean f5179by;

    public static /* synthetic */ C1446p $r8$lambda$eNlJ4lrbvCLcY1ApNbk1B6ELKYw(Bundle bundle) {
        return new C1446p(bundle);
    }

    /* renamed from: a */
    public static C1446p m6292a(IOException iOException, int i2) {
        return new C1446p(0, iOException, i2);
    }

    /* renamed from: a */
    public static C1446p m6295a(Throwable th, String str, int i2, C1468v c1468v, int i3, boolean z, int i4) {
        return new C1446p(1, th, null, i4, str, i2, c1468v, c1468v == null ? 4 : i3, z);
    }

    @Deprecated
    /* renamed from: a */
    public static C1446p m6293a(RuntimeException runtimeException) {
        return m6294a(runtimeException, 1000);
    }

    /* renamed from: a */
    public static C1446p m6294a(RuntimeException runtimeException, int i2) {
        return new C1446p(2, runtimeException, i2);
    }

    private C1446p(int i2, Throwable th, int i3) {
        this(i2, th, null, i3, null, -1, null, 4, false);
    }

    private C1446p(int i2, Throwable th, String str, int i3, String str2, int i4, C1468v c1468v, int i5, boolean z) {
        this(m6296a(i2, str, str2, i4, c1468v, i5), th, i3, i2, str2, i4, c1468v, i5, null, SystemClock.elapsedRealtime(), z);
    }

    private C1446p(Bundle bundle) {
        super(bundle);
        this.f5173bs = bundle.getInt(m2653t(1001), 2);
        this.f5174bt = bundle.getString(m2653t(1002));
        this.f5175bu = bundle.getInt(m2653t(1003), -1);
        this.f5176bv = (C1468v) C1395c.m5938a(C1468v.f5507br, bundle.getBundle(m2653t(1004)));
        this.f5177bw = bundle.getInt(m2653t(1005), 4);
        this.f5179by = bundle.getBoolean(m2653t(1006), false);
        this.f5178bx = null;
    }

    private C1446p(String str, Throwable th, int i2, int i3, String str2, int i4, C1468v c1468v, int i5, C1276o c1276o, long j2, boolean z) {
        super(str, th, i2, j2);
        C1383a.checkArgument(!z || i3 == 1);
        C1383a.checkArgument(th != null || i3 == 3);
        this.f5173bs = i3;
        this.f5174bt = str2;
        this.f5175bu = i4;
        this.f5176bv = c1468v;
        this.f5177bw = i5;
        this.f5178bx = c1276o;
        this.f5179by = z;
    }

    /* renamed from: a */
    C1446p m6297a(C1276o c1276o) {
        return new C1446p((String) C1392ai.m5848R(getMessage()), getCause(), this.errorCode, this.f5173bs, this.f5174bt, this.f5175bu, this.f5176bv, this.f5177bw, c1276o, this.f1779gp, this.f5179by);
    }

    /* renamed from: a */
    private static String m6296a(int i2, String str, String str2, int i3, C1468v c1468v, int i4) {
        String str3;
        if (i2 == 0) {
            str3 = "Source error";
        } else if (i2 != 1) {
            str3 = i2 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            str3 = str2 + " error, index=" + i3 + ", format=" + c1468v + ", format_supported=" + C1253h.m4881q(i4);
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        return str3 + ": " + str;
    }
}
