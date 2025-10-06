package com.iab.omid.library.bytedance2.internal;

import android.view.View;
import com.iab.omid.library.bytedance2.adsession.C6648a;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.bytedance2.internal.b */
/* loaded from: classes3.dex */
public class C6657b extends C6659d {

    /* renamed from: d */
    private static C6657b f14073d = new C6657b();

    private C6657b() {
    }

    /* renamed from: g */
    public static C6657b m19606g() {
        return f14073d;
    }

    @Override // com.iab.omid.library.bytedance2.internal.C6659d
    /* renamed from: b */
    public void mo19607b(boolean z) {
        Iterator<C6648a> it = C6658c.m19609c().m19612b().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m19677a(z);
        }
    }

    @Override // com.iab.omid.library.bytedance2.internal.C6659d
    /* renamed from: d */
    public boolean mo19608d() {
        Iterator<C6648a> it = C6658c.m19609c().m19610a().iterator();
        while (it.hasNext()) {
            View m19568c = it.next().m19568c();
            if (m19568c != null && m19568c.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
