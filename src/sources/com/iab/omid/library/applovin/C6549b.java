package com.iab.omid.library.applovin;

import android.content.Context;
import com.iab.omid.library.applovin.internal.C6556a;
import com.iab.omid.library.applovin.internal.C6557b;
import com.iab.omid.library.applovin.internal.C6561f;
import com.iab.omid.library.applovin.internal.C6563h;
import com.iab.omid.library.applovin.utils.C6571a;
import com.iab.omid.library.applovin.utils.C6573c;
import com.iab.omid.library.applovin.utils.C6575e;
import com.iab.omid.library.applovin.utils.C6577g;

/* renamed from: com.iab.omid.library.applovin.b */
/* loaded from: classes3.dex */
public class C6549b {

    /* renamed from: a */
    private boolean f13747a;

    /* renamed from: b */
    private void m19231b(Context context) {
        C6577g.m19377a(context, "Application Context cannot be null");
    }

    /* renamed from: a */
    String m19232a() {
        return "1.4.9-Applovin";
    }

    /* renamed from: a */
    void m19233a(Context context) {
        m19231b(context);
        if (m19235b()) {
            return;
        }
        m19234a(true);
        C6563h.m19301c().m19302a(context);
        C6557b.m19258g().m19270a(context);
        C6571a.m19341a(context);
        C6573c.m19349a(context);
        C6575e.m19371a(context);
        C6561f.m19280b().m19282a(context);
        C6556a.m19252a().m19254a(context);
    }

    /* renamed from: a */
    void m19234a(boolean z) {
        this.f13747a = z;
    }

    /* renamed from: b */
    boolean m19235b() {
        return this.f13747a;
    }

    /* renamed from: c */
    void m19236c() {
        C6577g.m19374a();
        C6556a.m19252a().m19257d();
    }
}
