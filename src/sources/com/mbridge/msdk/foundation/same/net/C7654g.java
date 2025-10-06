package com.mbridge.msdk.foundation.same.net;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.tools.C7723al;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;

/* compiled from: LoadUrlTool.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.g */
/* loaded from: classes3.dex */
public final class C7654g {
    /* renamed from: a */
    public static String m25815a(String str) {
        int m24280aI;
        C7353e m24403g = C7354f.m24384a().m24403g(C7535b.m25216d().m25239h());
        if (TextUtils.isEmpty(str)) {
            m24280aI = m24403g.m24281aJ();
        } else {
            m24280aI = m24403g.m24280aI();
        }
        String m25831a = C7658d.m25828a().m25831a(str, m24280aI);
        return TextUtils.isEmpty(m25831a) ? "" : C7723al.m26319a(m25831a);
    }
}
