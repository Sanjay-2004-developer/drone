package com.iab.omid.library.bigosg.p294b;

import android.view.View;
import com.iab.omid.library.bigosg.Omid;
import com.iab.omid.library.bigosg.p298e.C6630d;

/* renamed from: com.iab.omid.library.bigosg.b.b */
/* loaded from: classes3.dex */
public abstract class AbstractC6605b {
    /* renamed from: a */
    public static AbstractC6605b m19464a(C6606c c6606c, C6607d c6607d) {
        if (!Omid.m19446a()) {
            throw new IllegalStateException("Method called before OM SDK activation");
        }
        C6630d.m19521a(c6606c, "AdSessionConfiguration is null");
        C6630d.m19521a(c6607d, "AdSessionContext is null");
        return new C6615l(c6606c, c6607d);
    }

    /* renamed from: a */
    public abstract void mo19465a();

    /* renamed from: a */
    public abstract void mo19466a(View view);

    /* renamed from: b */
    public abstract void mo19467b();

    /* renamed from: b */
    public abstract void mo19468b(View view);

    /* renamed from: c */
    public abstract String mo19469c();
}
