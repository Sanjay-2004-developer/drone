package com.bytedance.sdk.openadsdk.utils;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.util.Log;
import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;

/* compiled from: BatteryDataWatcher.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.e */
/* loaded from: classes2.dex */
public class C3170e {

    /* renamed from: a */
    static int f13078a = -1;

    /* renamed from: b */
    static float f13079b;

    /* renamed from: c */
    private static long f13080c;

    /* renamed from: a */
    private static void m18414a(Intent intent) {
        if (intent.getIntExtra("status", -1) == 2) {
            f13078a = 1;
        } else {
            f13078a = 0;
        }
        f13079b = (intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) * 100) / intent.getIntExtra("scale", -1);
        C2528l.m13477b("BatteryDataWatcher", "updateFromIntent: status=" + f13078a + ", level=" + f13079b);
    }

    /* renamed from: a */
    public static a m18413a() {
        if (f13080c == 0 || SystemClock.elapsedRealtime() - f13080c > ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) {
            Intent registerReceiver = C2985o.m16723a().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            Log.d("BatteryDataWatcher", "obtainCurrentState: registerReceiver result is " + registerReceiver);
            if (registerReceiver != null) {
                m18414a(registerReceiver);
                f13080c = SystemClock.elapsedRealtime();
            }
        }
        a aVar = new a(f13078a, f13079b);
        C2528l.m13477b("BatteryDataWatcher", "obtainCurrentState: " + aVar.f13081a + ", " + aVar.f13082b);
        return aVar;
    }

    /* compiled from: BatteryDataWatcher.java */
    /* renamed from: com.bytedance.sdk.openadsdk.utils.e$a */
    public static class a {

        /* renamed from: a */
        public final int f13081a;

        /* renamed from: b */
        public final float f13082b;

        public a(int i2, float f2) {
            this.f13081a = i2;
            this.f13082b = f2;
        }
    }
}
