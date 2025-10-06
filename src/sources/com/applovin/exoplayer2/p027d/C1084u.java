package com.applovin.exoplayer2.p027d;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.drm.WidevineUtil;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.d.u */
/* loaded from: classes.dex */
public final class C1084u {
    /* renamed from: b */
    public static Pair<Long, Long> m3802b(InterfaceC1069f interfaceC1069f) {
        Map<String, String> mo3680hw = interfaceC1069f.mo3680hw();
        if (mo3680hw == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(m3801a(mo3680hw, WidevineUtil.PROPERTY_LICENSE_DURATION_REMAINING)), Long.valueOf(m3801a(mo3680hw, WidevineUtil.PROPERTY_PLAYBACK_DURATION_REMAINING)));
    }

    /* renamed from: a */
    private static long m3801a(Map<String, String> map, String str) {
        if (map == null) {
            return C7963C.TIME_UNSET;
        }
        try {
            String str2 = map.get(str);
            return str2 != null ? Long.parseLong(str2) : C7963C.TIME_UNSET;
        } catch (NumberFormatException unused) {
            return C7963C.TIME_UNSET;
        }
    }
}
