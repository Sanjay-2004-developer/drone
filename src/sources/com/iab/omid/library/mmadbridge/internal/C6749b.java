package com.iab.omid.library.mmadbridge.internal;

import android.view.View;
import com.iab.omid.library.mmadbridge.adsession.C6740a;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.mmadbridge.internal.b */
/* loaded from: classes3.dex */
public class C6749b extends C6751d {

    /* renamed from: d */
    private static C6749b f14324d = new C6749b();

    private C6749b() {
    }

    /* renamed from: g */
    public static C6749b m20076g() {
        return f14324d;
    }

    @Override // com.iab.omid.library.mmadbridge.internal.C6751d
    /* renamed from: b */
    public void mo20077b(boolean z) {
        Iterator<C6740a> it = C6750c.m20079c().m20082b().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m20147a(z);
        }
    }

    @Override // com.iab.omid.library.mmadbridge.internal.C6751d
    /* renamed from: d */
    public boolean mo20078d() {
        Iterator<C6740a> it = C6750c.m20079c().m20080a().iterator();
        while (it.hasNext()) {
            View m20038c = it.next().m20038c();
            if (m20038c != null && m20038c.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
