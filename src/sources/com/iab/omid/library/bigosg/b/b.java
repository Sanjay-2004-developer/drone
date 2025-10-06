package com.iab.omid.library.bigosg.b;

import android.view.View;
import com.iab.omid.library.bigosg.Omid;

/* loaded from: classes3.dex */
public abstract class b {
    public static b a(c cVar, d dVar) {
        if (!Omid.a()) {
            throw new IllegalStateException("Method called before OM SDK activation");
        }
        com.iab.omid.library.bigosg.e.d.a(cVar, "AdSessionConfiguration is null");
        com.iab.omid.library.bigosg.e.d.a(dVar, "AdSessionContext is null");
        return new l(cVar, dVar);
    }

    public abstract void a();

    public abstract void a(View view);

    public abstract void b();

    public abstract void b(View view);

    public abstract String c();
}
