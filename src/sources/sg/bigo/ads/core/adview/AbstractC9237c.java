package sg.bigo.ads.core.adview;

import android.view.View;
import sg.bigo.ads.api.AbstractC8990a;
import sg.bigo.ads.common.utils.C9136u;

/* renamed from: sg.bigo.ads.core.adview.c */
/* loaded from: classes4.dex */
public abstract class AbstractC9237c {

    /* renamed from: a */
    final AbstractC8990a<?> f27253a;

    protected AbstractC9237c(AbstractC8990a<?> abstractC8990a) {
        this.f27253a = abstractC8990a;
    }

    /* renamed from: a */
    protected final void m31057a(int i2) {
        this.f27253a.setTag(Integer.valueOf(i2));
    }

    /* renamed from: a */
    protected void mo31058a(View view) {
        C9136u.m30810a(view, this.f27253a, null, -1);
    }

    /* renamed from: a */
    public boolean mo31059a(int i2, int i3) {
        return C9136u.m30812a(this.f27253a, i2, i3);
    }
}
