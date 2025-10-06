package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import com.amazon.device.ads.DTBMetricsConfiguration;
import com.amazon.device.ads.DtbConstants;
import com.ironsource.network.C7167b;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;

/* compiled from: NetworkUtils.java */
/* renamed from: com.bytedance.sdk.component.utils.o */
/* loaded from: classes2.dex */
public class C2531o {
    /* renamed from: a */
    public static boolean m13506a(Context context) {
        return m13509c(context) != 0;
    }

    /* renamed from: b */
    public static int m13508b(Context context) {
        int m13509c = m13509c(context);
        if (m13509c == 1) {
            return 0;
        }
        if (m13509c == 4) {
            return 1;
        }
        if (m13509c == 5) {
            return 4;
        }
        if (m13509c != 6) {
            return m13509c;
        }
        return 6;
    }

    /* renamed from: c */
    public static int m13509c(Context context) {
        return C2538v.m13548a(context, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
    }

    /* renamed from: d */
    public static boolean m13510d(Context context) {
        return m13509c(context) == 4;
    }

    /* renamed from: e */
    public static boolean m13511e(Context context) {
        return m13509c(context) == 5;
    }

    /* renamed from: f */
    public static boolean m13512f(Context context) {
        return m13509c(context) == 6;
    }

    /* renamed from: g */
    public static String m13513g(Context context) {
        int m13509c = m13509c(context);
        return m13509c != 2 ? m13509c != 3 ? m13509c != 4 ? m13509c != 5 ? m13509c != 6 ? DTBMetricsConfiguration.APSMETRICS_LEVEL2_KEY : "5g" : "4g" : C7167b.f17126b : C7167b.f17125a : "2g";
    }

    /* renamed from: a */
    public static boolean m13507a(String str) {
        return !TextUtils.isEmpty(str) && (str.startsWith("http://") || str.startsWith(DtbConstants.HTTPS));
    }

    /* renamed from: h */
    public static boolean m13514h(Context context) {
        if (context == null) {
            return false;
        }
        int m13509c = m13509c(context);
        char c2 = 2;
        if (m13509c != 2) {
            c2 = 3;
            if (m13509c != 3) {
                c2 = 4;
                if (m13509c == 4) {
                    c2 = 1;
                } else if (m13509c != 5) {
                    c2 = m13509c != 6 ? (char) 0 : (char) 5;
                }
            }
        }
        return c2 != 0;
    }
}
