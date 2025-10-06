package com.iab.omid.library.applovin.internal;

import android.view.View;
import com.iab.omid.library.applovin.adsession.C6548a;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.applovin.internal.b */
/* loaded from: classes3.dex */
public class C6557b extends C6559d {

    /* renamed from: d */
    private static C6557b f13766d = new C6557b();

    private C6557b() {
    }

    /* renamed from: g */
    public static C6557b m19258g() {
        return f13766d;
    }

    @Override // com.iab.omid.library.applovin.internal.C6559d
    /* renamed from: b */
    public void mo19259b(boolean z) {
        Iterator<C6548a> it = C6558c.m19261c().m19264b().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m19328a(z);
        }
    }

    @Override // com.iab.omid.library.applovin.internal.C6559d
    /* renamed from: d */
    public boolean mo19260d() {
        Iterator<C6548a> it = C6558c.m19261c().m19262a().iterator();
        while (it.hasNext()) {
            View m19220c = it.next().m19220c();
            if (m19220c != null && m19220c.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
