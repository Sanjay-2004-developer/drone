package com.iab.omid.library.vungle.internal;

import android.view.View;
import com.iab.omid.library.vungle.adsession.C6786a;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.vungle.internal.b */
/* loaded from: classes3.dex */
public class C6795b extends C6797d {

    /* renamed from: d */
    private static C6795b f14449d = new C6795b();

    private C6795b() {
    }

    /* renamed from: g */
    public static C6795b m20311g() {
        return f14449d;
    }

    @Override // com.iab.omid.library.vungle.internal.C6797d
    /* renamed from: b */
    public void mo20312b(boolean z) {
        Iterator<C6786a> it = C6796c.m20314c().m20317b().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m20382a(z);
        }
    }

    @Override // com.iab.omid.library.vungle.internal.C6797d
    /* renamed from: d */
    public boolean mo20313d() {
        Iterator<C6786a> it = C6796c.m20314c().m20315a().iterator();
        while (it.hasNext()) {
            View m20273c = it.next().m20273c();
            if (m20273c != null && m20273c.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
