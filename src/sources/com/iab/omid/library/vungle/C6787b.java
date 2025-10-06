package com.iab.omid.library.vungle;

import android.content.Context;
import com.iab.omid.library.vungle.internal.C6794a;
import com.iab.omid.library.vungle.internal.C6795b;
import com.iab.omid.library.vungle.internal.C6799f;
import com.iab.omid.library.vungle.internal.C6801h;
import com.iab.omid.library.vungle.utils.C6809a;
import com.iab.omid.library.vungle.utils.C6811c;
import com.iab.omid.library.vungle.utils.C6813e;
import com.iab.omid.library.vungle.utils.C6815g;

/* renamed from: com.iab.omid.library.vungle.b */
/* loaded from: classes3.dex */
public class C6787b {

    /* renamed from: a */
    private boolean f14430a;

    /* renamed from: b */
    private void m20284b(Context context) {
        C6815g.m20431a(context, "Application Context cannot be null");
    }

    /* renamed from: a */
    String m20285a() {
        return "1.4.8-Vungle";
    }

    /* renamed from: a */
    void m20286a(Context context) {
        m20284b(context);
        if (m20288b()) {
            return;
        }
        m20287a(true);
        C6801h.m20355c().m20356a(context);
        C6795b.m20311g().m20323a(context);
        C6809a.m20395a(context);
        C6811c.m20403a(context);
        C6813e.m20425a(context);
        C6799f.m20333b().m20335a(context);
        C6794a.m20305a().m20307a(context);
    }

    /* renamed from: a */
    void m20287a(boolean z) {
        this.f14430a = z;
    }

    /* renamed from: b */
    boolean m20288b() {
        return this.f14430a;
    }

    /* renamed from: c */
    void m20289c() {
        C6815g.m20428a();
        C6794a.m20305a().m20310d();
    }
}
