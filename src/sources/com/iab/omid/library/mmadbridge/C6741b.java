package com.iab.omid.library.mmadbridge;

import android.content.Context;
import com.iab.omid.library.mmadbridge.internal.C6748a;
import com.iab.omid.library.mmadbridge.internal.C6749b;
import com.iab.omid.library.mmadbridge.internal.C6753f;
import com.iab.omid.library.mmadbridge.internal.C6755h;
import com.iab.omid.library.mmadbridge.utils.C6763a;
import com.iab.omid.library.mmadbridge.utils.C6765c;
import com.iab.omid.library.mmadbridge.utils.C6767e;
import com.iab.omid.library.mmadbridge.utils.C6769g;

/* renamed from: com.iab.omid.library.mmadbridge.b */
/* loaded from: classes3.dex */
public class C6741b {

    /* renamed from: a */
    private boolean f14305a;

    /* renamed from: b */
    private void m20049b(Context context) {
        C6769g.m20196a(context, "Application Context cannot be null");
    }

    /* renamed from: a */
    String m20050a() {
        return "1.4.2-Mmadbridge";
    }

    /* renamed from: a */
    void m20051a(Context context) {
        m20049b(context);
        if (m20053b()) {
            return;
        }
        m20052a(true);
        C6755h.m20120c().m20121a(context);
        C6749b.m20076g().m20088a(context);
        C6763a.m20160a(context);
        C6765c.m20168a(context);
        C6767e.m20190a(context);
        C6753f.m20098b().m20100a(context);
        C6748a.m20070a().m20072a(context);
    }

    /* renamed from: a */
    void m20052a(boolean z) {
        this.f14305a = z;
    }

    /* renamed from: b */
    boolean m20053b() {
        return this.f14305a;
    }

    /* renamed from: c */
    void m20054c() {
        C6769g.m20193a();
        C6748a.m20070a().m20075d();
    }
}
