package com.iab.omid.library.ironsrc.internal;

import android.view.View;
import com.iab.omid.library.ironsrc.adsession.C6694a;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.ironsrc.internal.b */
/* loaded from: classes3.dex */
public class C6703b extends C6705d {

    /* renamed from: d */
    private static C6703b f14199d = new C6703b();

    private C6703b() {
    }

    /* renamed from: g */
    public static C6703b m19841g() {
        return f14199d;
    }

    @Override // com.iab.omid.library.ironsrc.internal.C6705d
    /* renamed from: b */
    public void mo19842b(boolean z) {
        Iterator<C6694a> it = C6704c.m19844c().m19847b().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m19912a(z);
        }
    }

    @Override // com.iab.omid.library.ironsrc.internal.C6705d
    /* renamed from: d */
    public boolean mo19843d() {
        Iterator<C6694a> it = C6704c.m19844c().m19845a().iterator();
        while (it.hasNext()) {
            View m19803c = it.next().m19803c();
            if (m19803c != null && m19803c.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
