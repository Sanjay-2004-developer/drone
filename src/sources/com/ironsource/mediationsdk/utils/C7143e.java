package com.ironsource.mediationsdk.utils;

import java.util.Date;

/* renamed from: com.ironsource.mediationsdk.utils.e */
/* loaded from: classes3.dex */
public class C7143e {

    /* renamed from: a */
    private long f16769a = new Date().getTime();

    /* renamed from: a */
    public static long m22607a(C7143e c7143e) {
        if (c7143e == null) {
            return 0L;
        }
        return new Date().getTime() - c7143e.f16769a;
    }
}
