package com.mbridge.msdk.foundation.same.net.p351g;

import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.foundation.same.net.p345a.C7633a;
import com.mbridge.msdk.foundation.same.net.p348d.C7642b;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7722ak;
import com.mbridge.msdk.foundation.tools.C7723al;
import com.mbridge.msdk.p330f.C7524b;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.List;

/* compiled from: HttpUtils.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.g.b */
/* loaded from: classes3.dex */
public class C7656b {

    /* renamed from: a */
    private static final String f20719a = "b";

    /* renamed from: a */
    public static String m25817a(List<C7642b> list) {
        C7642b m25821b = m25821b(list, "Content-Type");
        if (m25821b != null) {
            String m25796b = m25821b.m25796b();
            if (!TextUtils.isEmpty(m25796b)) {
                String[] split = m25796b.split(";");
                for (int i2 = 1; i2 < split.length; i2++) {
                    String[] split2 = split[i2].trim().split(C7198a.i.f17663b);
                    if (split2.length == 2 && split2[0].equals(C7199b.f17715K)) {
                        return split2[1];
                    }
                }
            }
        }
        return C7963C.UTF8_NAME;
    }

    /* renamed from: b */
    private static C7642b m25821b(List<C7642b> list, String str) {
        if (list != null) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                C7642b c7642b = list.get(i2);
                if (c7642b != null && str.equals(c7642b.m25795a())) {
                    return c7642b;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public static String m25818a(List<C7642b> list, String str) {
        C7642b m25821b = m25821b(list, str);
        return m25821b != null ? m25821b.m25796b() : "";
    }

    /* renamed from: b */
    public static boolean m25822b(List<C7642b> list) {
        return TextUtils.equals(m25818a(list, HttpHeaders.CONTENT_ENCODING), "gzip");
    }

    /* renamed from: a */
    public static void m25819a(C7663d c7663d, String str, String str2) {
        if (c7663d != null) {
            try {
                if (!C7722ak.m26317a(str) && !C7722ak.m26317a(str2)) {
                    c7663d.m25843a(str, str2);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m25820a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (str.startsWith("http")) {
                str = C7723al.m26319a(str);
            }
            if (!TextUtils.isEmpty(str) && C7524b.m25064c()) {
                C7633a.m25770a().m25772a(str);
            }
        } catch (Throwable th) {
            C7712aa.m26198d(f20719a, th.getMessage());
        }
    }
}
