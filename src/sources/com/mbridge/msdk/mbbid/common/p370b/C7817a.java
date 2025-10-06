package com.mbridge.msdk.mbbid.common.p370b;

import android.content.Context;
import android.os.Build;
import com.ironsource.environment.globaldata.C6894a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.net.p352h.C7664e;
import com.mbridge.msdk.foundation.same.net.p352h.C7665f;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.p312c.C7354f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: BidRequest.java */
/* renamed from: com.mbridge.msdk.mbbid.common.b.a */
/* loaded from: classes3.dex */
public final class C7817a extends C7665f {
    public C7817a(Context context) {
        super(context);
    }

    @Override // com.mbridge.msdk.foundation.same.net.p352h.C7665f, com.mbridge.msdk.foundation.same.net.p352h.C7661b
    public final void addExtraParams(String str, C7663d c7663d) {
        super.addExtraParams(str, c7663d);
        if (C7354f.m24384a().m24393b(C7535b.m25216d().m25239h()) == null) {
            C7354f.m24384a().m24392b();
        }
        c7663d.m25843a("platform", "1");
        c7663d.m25843a("os_version", Build.VERSION.RELEASE);
        c7663d.m25843a("package_name", C7748w.m26451o(this.mContext));
        c7663d.m25843a("app_version_name", C7748w.m26441j(this.mContext));
        c7663d.m25843a("app_version_code", C7748w.m26438i(this.mContext) + "");
        c7663d.m25843a("model", C7748w.m26439i());
        c7663d.m25843a("brand", C7748w.m26443k());
        c7663d.m25843a(C6894a.f14692v0, "");
        c7663d.m25843a("gaid2", C7748w.m26356c());
        int m26456r = C7748w.m26456r(this.mContext);
        c7663d.m25843a("network_type", m26456r + "");
        c7663d.m25843a("network_str", C7748w.m26421a(this.mContext, m26456r) + "");
        c7663d.m25843a(IjkMediaMeta.IJKM_KEY_LANGUAGE, C7748w.m26435g(this.mContext));
        c7663d.m25843a("timezone", C7748w.m26447m());
        c7663d.m25843a("useragent", C7748w.m26445l());
        c7663d.m25843a("sdk_version", MBConfiguration.SDK_VERSION);
        c7663d.m25843a("screen_size", C7748w.m26444l(this.mContext) + "x" + C7748w.m26446m(this.mContext));
        C7664e.m25847a(c7663d, this.mContext);
        C7664e.m25846a(c7663d);
        C7664e.m25849b(c7663d);
        C7664e.m25850c(c7663d);
    }
}
