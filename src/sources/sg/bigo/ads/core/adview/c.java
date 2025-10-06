package sg.bigo.ads.core.adview;

import android.view.View;
import sg.bigo.ads.common.utils.u;

/* loaded from: classes4.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    final sg.bigo.ads.api.a<?> f19389a;

    protected c(sg.bigo.ads.api.a<?> aVar) {
        this.f19389a = aVar;
    }

    protected final void a(int i2) {
        this.f19389a.setTag(Integer.valueOf(i2));
    }

    protected void a(View view) {
        u.a(view, this.f19389a, null, -1);
    }

    public boolean a(int i2, int i3) {
        return u.a(this.f19389a, i2, i3);
    }
}
