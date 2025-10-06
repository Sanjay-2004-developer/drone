package com.bytedance.sdk.openadsdk.utils;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.util.Log;
import com.applovin.sdk.AppLovinEventTypes;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;

/* compiled from: BatteryDataWatcher.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    static int f7710a = -1;

    /* renamed from: b, reason: collision with root package name */
    static float f7711b;

    /* renamed from: c, reason: collision with root package name */
    private static long f7712c;

    private static void a(Intent intent) {
        if (intent.getIntExtra("status", -1) == 2) {
            f7710a = 1;
        } else {
            f7710a = 0;
        }
        f7711b = (intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) * 100) / intent.getIntExtra("scale", -1);
        com.bytedance.sdk.component.utils.l.b("BatteryDataWatcher", "updateFromIntent: status=" + f7710a + ", level=" + f7711b);
    }

    public static a a() {
        if (f7712c == 0 || SystemClock.elapsedRealtime() - f7712c > ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) {
            Intent registerReceiver = com.bytedance.sdk.openadsdk.core.o.a().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            Log.d("BatteryDataWatcher", "obtainCurrentState: registerReceiver result is " + registerReceiver);
            if (registerReceiver != null) {
                a(registerReceiver);
                f7712c = SystemClock.elapsedRealtime();
            }
        }
        a aVar = new a(f7710a, f7711b);
        com.bytedance.sdk.component.utils.l.b("BatteryDataWatcher", "obtainCurrentState: " + aVar.f7713a + ", " + aVar.f7714b);
        return aVar;
    }

    /* compiled from: BatteryDataWatcher.java */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f7713a;

        /* renamed from: b, reason: collision with root package name */
        public final float f7714b;

        public a(int i2, float f2) {
            this.f7713a = i2;
            this.f7714b = f2;
        }
    }
}
