package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import com.amazon.device.ads.DTBMetricsConfiguration;
import com.amazon.device.ads.DtbConstants;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;

/* compiled from: NetworkUtils.java */
/* loaded from: classes2.dex */
public class o {
    public static boolean a(Context context) {
        return c(context) != 0;
    }

    public static int b(Context context) {
        int c2 = c(context);
        if (c2 == 1) {
            return 0;
        }
        if (c2 == 4) {
            return 1;
        }
        if (c2 == 5) {
            return 4;
        }
        if (c2 != 6) {
            return c2;
        }
        return 6;
    }

    public static int c(Context context) {
        return v.a(context, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
    }

    public static boolean d(Context context) {
        return c(context) == 4;
    }

    public static boolean e(Context context) {
        return c(context) == 5;
    }

    public static boolean f(Context context) {
        return c(context) == 6;
    }

    public static String g(Context context) {
        int c2 = c(context);
        return c2 != 2 ? c2 != 3 ? c2 != 4 ? c2 != 5 ? c2 != 6 ? DTBMetricsConfiguration.APSMETRICS_LEVEL2_KEY : "5g" : "4g" : com.ironsource.network.b.f10810b : com.ironsource.network.b.f10809a : "2g";
    }

    public static boolean a(String str) {
        return !TextUtils.isEmpty(str) && (str.startsWith("http://") || str.startsWith(DtbConstants.HTTPS));
    }

    public static boolean h(Context context) {
        if (context == null) {
            return false;
        }
        int c2 = c(context);
        char c3 = 2;
        if (c2 != 2) {
            c3 = 3;
            if (c2 != 3) {
                c3 = 4;
                if (c2 == 4) {
                    c3 = 1;
                } else if (c2 != 5) {
                    c3 = c2 != 6 ? (char) 0 : (char) 5;
                }
            }
        }
        return c3 != 0;
    }
}
