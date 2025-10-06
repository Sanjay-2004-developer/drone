package com.iab.omid.library.ironsrc;

import android.content.Context;
import com.iab.omid.library.ironsrc.internal.C6702a;
import com.iab.omid.library.ironsrc.internal.C6703b;
import com.iab.omid.library.ironsrc.internal.C6707f;
import com.iab.omid.library.ironsrc.internal.C6709h;
import com.iab.omid.library.ironsrc.utils.C6717a;
import com.iab.omid.library.ironsrc.utils.C6719c;
import com.iab.omid.library.ironsrc.utils.C6721e;
import com.iab.omid.library.ironsrc.utils.C6723g;

/* renamed from: com.iab.omid.library.ironsrc.b */
/* loaded from: classes3.dex */
public class C6695b {

    /* renamed from: a */
    private boolean f14180a;

    /* renamed from: b */
    private void m19814b(Context context) {
        C6723g.m19961a(context, "Application Context cannot be null");
    }

    /* renamed from: a */
    String m19815a() {
        return "1.4.2-Ironsrc";
    }

    /* renamed from: a */
    void m19816a(Context context) {
        m19814b(context);
        if (m19818b()) {
            return;
        }
        m19817a(true);
        C6709h.m19885c().m19886a(context);
        C6703b.m19841g().m19853a(context);
        C6717a.m19925a(context);
        C6719c.m19933a(context);
        C6721e.m19955a(context);
        C6707f.m19863b().m19865a(context);
        C6702a.m19835a().m19837a(context);
    }

    /* renamed from: a */
    void m19817a(boolean z) {
        this.f14180a = z;
    }

    /* renamed from: b */
    boolean m19818b() {
        return this.f14180a;
    }

    /* renamed from: c */
    void m19819c() {
        C6723g.m19958a();
        C6702a.m19835a().m19840d();
    }
}
