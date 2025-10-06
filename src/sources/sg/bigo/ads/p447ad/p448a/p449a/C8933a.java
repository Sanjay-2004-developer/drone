package sg.bigo.ads.p447ad.p448a.p449a;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.api.p454a.InterfaceC8998h;
import sg.bigo.ads.p447ad.p448a.C8932a;
import sg.bigo.ads.p447ad.p448a.C8936c;

/* renamed from: sg.bigo.ads.ad.a.a.a */
/* loaded from: classes4.dex */
public final class C8933a extends C8936c {

    /* renamed from: n */
    private InterfaceC8998h f25238n;

    public C8933a(C9011g c9011g) {
        super(c9011g);
        InterfaceC8998h mo30027w = c9011g.f26071b.mo30027w();
        this.f25238n = mo30027w;
        this.f25280u = mo30027w.mo30004c();
    }

    @Override // sg.bigo.ads.p447ad.p448a.C8936c
    /* renamed from: a */
    public final void mo29483a(ViewGroup viewGroup, MediaView mediaView, View view, AdOptionsView adOptionsView, List<View> list, int i2, View... viewArr) {
        super.mo29483a(viewGroup, mediaView, view, adOptionsView, list, i2, viewArr);
        if (this.f25238n.mo30003b()) {
            C8932a.m29477a(viewGroup, viewGroup, i2, this, this.f25280u);
        }
    }
}
