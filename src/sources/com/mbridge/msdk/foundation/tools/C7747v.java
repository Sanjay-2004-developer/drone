package com.mbridge.msdk.foundation.tools;

import android.os.SystemClock;

/* compiled from: SameDeviceTimeTool.java */
/* renamed from: com.mbridge.msdk.foundation.tools.v */
/* loaded from: classes3.dex */
public final class C7747v {
    /* renamed from: a */
    public static final long m26416a() {
        try {
            long currentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
            if (currentTimeMillis > 0) {
                return (currentTimeMillis / 10) * 10;
            }
        } catch (Exception unused) {
        }
        return 0L;
    }
}
