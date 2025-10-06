package com.mbridge.msdk.foundation.same.net.g;

import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.foundation.tools.al;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.List;

/* compiled from: HttpUtils.java */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f13856a = "b";

    public static String a(List<com.mbridge.msdk.foundation.same.net.d.b> list) {
        com.mbridge.msdk.foundation.same.net.d.b b2 = b(list, "Content-Type");
        if (b2 != null) {
            String b3 = b2.b();
            if (!TextUtils.isEmpty(b3)) {
                String[] split = b3.split(";");
                for (int i2 = 1; i2 < split.length; i2++) {
                    String[] split2 = split[i2].trim().split(a.i.f11173b);
                    if (split2.length == 2 && split2[0].equals(com.ironsource.sdk.constants.b.K)) {
                        return split2[1];
                    }
                }
            }
        }
        return C.UTF8_NAME;
    }

    private static com.mbridge.msdk.foundation.same.net.d.b b(List<com.mbridge.msdk.foundation.same.net.d.b> list, String str) {
        if (list != null) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                com.mbridge.msdk.foundation.same.net.d.b bVar = list.get(i2);
                if (bVar != null && str.equals(bVar.a())) {
                    return bVar;
                }
            }
        }
        return null;
    }

    public static String a(List<com.mbridge.msdk.foundation.same.net.d.b> list, String str) {
        com.mbridge.msdk.foundation.same.net.d.b b2 = b(list, str);
        return b2 != null ? b2.b() : "";
    }

    public static boolean b(List<com.mbridge.msdk.foundation.same.net.d.b> list) {
        return TextUtils.equals(a(list, HttpHeaders.CONTENT_ENCODING), "gzip");
    }

    public static void a(com.mbridge.msdk.foundation.same.net.h.d dVar, String str, String str2) {
        if (dVar != null) {
            try {
                if (!ak.a(str) && !ak.a(str2)) {
                    dVar.a(str, str2);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static void a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (str.startsWith("http")) {
                str = al.a(str);
            }
            if (!TextUtils.isEmpty(str) && com.mbridge.msdk.f.b.c()) {
                com.mbridge.msdk.foundation.same.net.a.a.a().a(str);
            }
        } catch (Throwable th) {
            aa.d(f13856a, th.getMessage());
        }
    }
}
