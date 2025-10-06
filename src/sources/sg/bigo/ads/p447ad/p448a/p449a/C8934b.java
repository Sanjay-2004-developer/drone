package sg.bigo.ads.p447ad.p448a.p449a;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.api.p454a.InterfaceC8998h;
import sg.bigo.ads.p447ad.p448a.C8932a;
import sg.bigo.ads.p447ad.p448a.C8937d;

/* renamed from: sg.bigo.ads.ad.a.a.b */
/* loaded from: classes4.dex */
public final class C8934b extends C8937d {

    /* renamed from: n */
    private InterfaceC8998h f25239n;

    public C8934b(C9011g c9011g) {
        super(c9011g);
        InterfaceC8998h mo30027w = c9011g.f26071b.mo30027w();
        this.f25239n = mo30027w;
        this.f25280u = mo30027w.mo30004c();
    }

    @Override // sg.bigo.ads.p447ad.p448a.C8936c
    /* renamed from: a */
    public final void mo29483a(ViewGroup viewGroup, MediaView mediaView, View view, AdOptionsView adOptionsView, List<View> list, int i2, View... viewArr) {
        super.mo29483a(viewGroup, mediaView, view, adOptionsView, list, i2, viewArr);
        if (this.f25239n.mo30003b()) {
            C8932a.m29477a(viewGroup, viewGroup, i2, this, this.f25280u);
        }
        if (!this.f25239n.mo30002a() || mediaView == null) {
            return;
        }
        mediaView.m29975b().mo29977a(false);
    }
}
