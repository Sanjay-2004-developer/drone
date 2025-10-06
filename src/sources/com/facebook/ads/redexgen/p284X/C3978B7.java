package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.facebook.ads.redexgen.X.B7 */
/* loaded from: assets/audience_network.dex */
public final class C3978B7 {
    public final CopyOnWriteArrayList<C3977B6> A00 = new CopyOnWriteArrayList<>();

    public final void A00() {
        Iterator<C3977B6> it = this.A00.iterator();
        while (it.hasNext()) {
            C3977B6 next = it.next();
            InterfaceC3979B8 listener = next.A01;
            next.A00.post(new RunnableC3973B2(this, listener));
        }
    }

    public final void A01() {
        Iterator<C3977B6> it = this.A00.iterator();
        while (it.hasNext()) {
            C3977B6 next = it.next();
            InterfaceC3979B8 listener = next.A01;
            next.A00.post(new RunnableC3976B5(this, listener));
        }
    }

    public final void A02() {
        Iterator<C3977B6> it = this.A00.iterator();
        while (it.hasNext()) {
            C3977B6 next = it.next();
            InterfaceC3979B8 listener = next.A01;
            next.A00.post(new RunnableC3975B4(this, listener));
        }
    }

    public final void A03(Handler handler, InterfaceC3979B8 interfaceC3979B8) {
        C4336HI.A03((handler == null || interfaceC3979B8 == null) ? false : true);
        this.A00.add(new C3977B6(handler, interfaceC3979B8));
    }

    public final void A04(Exception exc) {
        Iterator<C3977B6> it = this.A00.iterator();
        while (it.hasNext()) {
            C3977B6 next = it.next();
            InterfaceC3979B8 listener = next.A01;
            next.A00.post(new RunnableC3974B3(this, listener, exc));
        }
    }
}
