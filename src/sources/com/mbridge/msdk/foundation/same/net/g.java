package com.mbridge.msdk.foundation.same.net;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.al;

/* compiled from: LoadUrlTool.java */
/* loaded from: classes3.dex */
public final class g {
    public static String a(String str) {
        int aI;
        com.mbridge.msdk.c.e g2 = com.mbridge.msdk.c.f.a().g(com.mbridge.msdk.foundation.controller.b.d().h());
        if (TextUtils.isEmpty(str)) {
            aI = g2.aJ();
        } else {
            aI = g2.aI();
        }
        String a2 = com.mbridge.msdk.foundation.same.net.g.d.a().a(str, aI);
        return TextUtils.isEmpty(a2) ? "" : al.a(a2);
    }
}
