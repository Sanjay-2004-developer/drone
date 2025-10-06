package com.applovin.exoplayer2.d;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.drm.WidevineUtil;
import java.util.Map;

/* loaded from: classes.dex */
public final class u {
    public static Pair<Long, Long> b(f fVar) {
        Map<String, String> hw = fVar.hw();
        if (hw == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(a(hw, WidevineUtil.PROPERTY_LICENSE_DURATION_REMAINING)), Long.valueOf(a(hw, WidevineUtil.PROPERTY_PLAYBACK_DURATION_REMAINING)));
    }

    private static long a(Map<String, String> map, String str) {
        if (map == null) {
            return C.TIME_UNSET;
        }
        try {
            String str2 = map.get(str);
            return str2 != null ? Long.parseLong(str2) : C.TIME_UNSET;
        } catch (NumberFormatException unused) {
            return C.TIME_UNSET;
        }
    }
}
