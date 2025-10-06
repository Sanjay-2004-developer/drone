package com.iab.omid.library.adcolony;

import android.content.Context;
import com.iab.omid.library.adcolony.p288b.C6468b;
import com.iab.omid.library.adcolony.p288b.C6470d;
import com.iab.omid.library.adcolony.p288b.C6472f;
import com.iab.omid.library.adcolony.p290d.C6479b;
import com.iab.omid.library.adcolony.p290d.C6482e;

/* renamed from: com.iab.omid.library.adcolony.b */
/* loaded from: classes3.dex */
public class C6466b {

    /* renamed from: a */
    private boolean f13509a;

    /* renamed from: b */
    private void m18790b(Context context) {
        C6482e.m18883a(context, "Application Context cannot be null");
    }

    /* renamed from: a */
    String m18791a() {
        return "1.3.30-Adcolony";
    }

    /* renamed from: a */
    void m18792a(Context context) {
        m18790b(context);
        if (m18794b()) {
            return;
        }
        m18793a(true);
        C6472f.m18835a().m18837a(context);
        C6468b.m18802a().m18805a(context);
        C6479b.m18861a(context);
        C6470d.m18815a().m18816a(context);
    }

    /* renamed from: a */
    void m18793a(boolean z) {
        this.f13509a = z;
    }

    /* renamed from: b */
    boolean m18794b() {
        return this.f13509a;
    }
}
