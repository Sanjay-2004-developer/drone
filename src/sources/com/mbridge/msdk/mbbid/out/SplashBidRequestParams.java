package com.mbridge.msdk.mbbid.out;

import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7748w;

/* loaded from: classes3.dex */
public class SplashBidRequestParams extends BannerBidRequestParams {

    /* renamed from: b */
    private static int f21632b = 1;

    /* renamed from: c */
    private static int f21633c;

    /* renamed from: d */
    private static int f21634d;

    /* renamed from: a */
    private boolean f21635a;

    public SplashBidRequestParams(String str, String str2) {
        this(str, str2, "");
    }

    public SplashBidRequestParams(String str, String str2, String str3) {
        this(str, str2, str3, false, f21632b, f21634d, f21633c);
    }

    public SplashBidRequestParams(String str, String str2, boolean z, int i2, int i3, int i4) {
        this(str, str2, "", z, i2, i4, i3);
    }

    public SplashBidRequestParams(String str, String str2, String str3, boolean z, int i2, int i3, int i4) {
        super(str, str2, str3, 0, 0);
        this.f21635a = false;
        f21632b = i2;
        int m26444l = C7748w.m26444l(C7535b.m25216d().m25238g());
        int m26446m = C7748w.m26446m(C7535b.m25216d().m25238g());
        int i5 = f21632b;
        if (i5 == 1) {
            if (m26446m > i4 * 4) {
                setHeight(m26446m - i4);
                setWidth(m26444l);
            } else {
                setHeight(0);
                setWidth(0);
            }
        } else if (i5 == 2) {
            if (m26444l > i3 * 4) {
                setWidth(m26444l - i3);
                setHeight(m26446m);
            } else {
                setHeight(0);
                setWidth(0);
            }
        }
        this.f21635a = z;
    }

    /* renamed from: a */
    protected final boolean m26828a() {
        return this.f21635a;
    }

    public int getOrientation() {
        return f21632b;
    }
}
