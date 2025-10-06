package com.iab.omid.library.amazon;

import android.content.Context;
import com.iab.omid.library.amazon.internal.C6510a;
import com.iab.omid.library.amazon.internal.C6511b;
import com.iab.omid.library.amazon.internal.C6515f;
import com.iab.omid.library.amazon.internal.C6517h;
import com.iab.omid.library.amazon.utils.C6525a;
import com.iab.omid.library.amazon.utils.C6527c;
import com.iab.omid.library.amazon.utils.C6529e;
import com.iab.omid.library.amazon.utils.C6531g;

/* renamed from: com.iab.omid.library.amazon.b */
/* loaded from: classes3.dex */
public class C6503b {

    /* renamed from: a */
    private boolean f13621a;

    /* renamed from: b */
    private void m18996b(Context context) {
        C6531g.m19143a(context, "Application Context cannot be null");
    }

    /* renamed from: a */
    String m18997a() {
        return "1.4.3-Amazon";
    }

    /* renamed from: a */
    void m18998a(Context context) {
        m18996b(context);
        if (m19000b()) {
            return;
        }
        m18999a(true);
        C6517h.m19067c().m19068a(context);
        C6511b.m19023g().m19035a(context);
        C6525a.m19107a(context);
        C6527c.m19115a(context);
        C6529e.m19137a(context);
        C6515f.m19045b().m19047a(context);
        C6510a.m19017a().m19019a(context);
    }

    /* renamed from: a */
    void m18999a(boolean z) {
        this.f13621a = z;
    }

    /* renamed from: b */
    boolean m19000b() {
        return this.f13621a;
    }

    /* renamed from: c */
    void m19001c() {
        C6531g.m19140a();
        C6510a.m19017a().m19022d();
    }
}
