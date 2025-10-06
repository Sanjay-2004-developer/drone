package com.bykv.p106vk.openvk.component.video.p107a.p120e;

import android.os.Build;
import android.view.View;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;

/* compiled from: MediaHelper.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.e.a */
/* loaded from: classes.dex */
public class C1917a {

    /* renamed from: a */
    private static final int f6136a = Build.VERSION.SDK_INT;

    /* renamed from: a */
    public static int m10499a(long j2, long j3) {
        return Math.min(Math.max(0, j3 > 0 ? (int) (((j2 * 1.0d) / j3) * 100.0d) : 0), 100);
    }

    /* renamed from: a */
    public static String m10500a(long j2) {
        StringBuilder sb = new StringBuilder();
        long j3 = j2 / ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        long j4 = ((j2 % 3600000) % ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) / 1000;
        if (j3 >= 10) {
            sb.append(j3);
        } else if (j3 > 0) {
            sb.append(0);
            sb.append(j3);
        } else {
            sb.append("00");
        }
        sb.append(":");
        if (j4 >= 10) {
            sb.append(j4);
        } else if (j4 > 0) {
            sb.append(0);
            sb.append(j4);
        } else {
            sb.append("00");
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static void m10501a(View view, boolean z) {
        if (view == null) {
            return;
        }
        if (z) {
            view.setSystemUiVisibility(0);
            return;
        }
        int i2 = f6136a;
        if (i2 >= 19) {
            view.setSystemUiVisibility(3846);
        } else if (i2 >= 16) {
            view.setSystemUiVisibility(5);
        } else {
            view.setSystemUiVisibility(1);
        }
    }
}
