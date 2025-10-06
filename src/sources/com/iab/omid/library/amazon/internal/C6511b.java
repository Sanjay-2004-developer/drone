package com.iab.omid.library.amazon.internal;

import android.view.View;
import com.iab.omid.library.amazon.adsession.C6502a;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.amazon.internal.b */
/* loaded from: classes3.dex */
public class C6511b extends C6513d {

    /* renamed from: d */
    private static C6511b f13640d = new C6511b();

    private C6511b() {
    }

    /* renamed from: g */
    public static C6511b m19023g() {
        return f13640d;
    }

    @Override // com.iab.omid.library.amazon.internal.C6513d
    /* renamed from: b */
    public void mo19024b(boolean z) {
        Iterator<C6502a> it = C6512c.m19026c().m19029b().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m19094a(z);
        }
    }

    @Override // com.iab.omid.library.amazon.internal.C6513d
    /* renamed from: d */
    public boolean mo19025d() {
        Iterator<C6502a> it = C6512c.m19026c().m19027a().iterator();
        while (it.hasNext()) {
            View m18985c = it.next().m18985c();
            if (m18985c != null && m18985c.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
