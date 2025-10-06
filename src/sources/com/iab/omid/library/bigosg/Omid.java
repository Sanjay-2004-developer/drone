package com.iab.omid.library.bigosg;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.bigosg.p293a.C6594a;
import com.iab.omid.library.bigosg.p293a.C6597d;
import com.iab.omid.library.bigosg.p296c.C6618b;
import com.iab.omid.library.bigosg.p296c.C6620d;
import com.iab.omid.library.bigosg.p296c.C6622f;
import com.iab.omid.library.bigosg.p298e.C6628b;
import com.iab.omid.library.bigosg.p298e.C6630d;

/* loaded from: classes3.dex */
public final class Omid {

    /* renamed from: a */
    private static C6599b f13858a = new C6599b();

    private Omid() {
    }

    /* renamed from: a */
    public static void m19445a(Context context) {
        C6599b c6599b = f13858a;
        Context applicationContext = context.getApplicationContext();
        C6630d.m19521a(applicationContext, "Application Context cannot be null");
        if (c6599b.f13865a) {
            return;
        }
        c6599b.f13865a = true;
        C6622f m19502a = C6622f.m19502a();
        m19502a.f13972b = new C6597d(new Handler(), applicationContext, new C6594a(), m19502a);
        C6618b.m19486a().f13954a = applicationContext.getApplicationContext();
        C6628b.m19509a(applicationContext);
        C6620d.m19492a().f13965a = applicationContext != null ? applicationContext.getApplicationContext() : null;
    }

    /* renamed from: a */
    public static boolean m19446a() {
        return f13858a.f13865a;
    }
}
