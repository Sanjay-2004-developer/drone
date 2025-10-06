package sg.bigo.ads.ad.a.a;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import sg.bigo.ads.ad.a.c;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.a.h;
import sg.bigo.ads.api.core.g;

/* loaded from: classes4.dex */
public final class a extends c {

    /* renamed from: n, reason: collision with root package name */
    private h f17538n;

    public a(g gVar) {
        super(gVar);
        h w = gVar.f18299b.w();
        this.f17538n = w;
        this.u = w.c();
    }

    @Override // sg.bigo.ads.ad.a.c
    public final void a(ViewGroup viewGroup, MediaView mediaView, View view, AdOptionsView adOptionsView, List<View> list, int i2, View... viewArr) {
        super.a(viewGroup, mediaView, view, adOptionsView, list, i2, viewArr);
        if (this.f17538n.b()) {
            sg.bigo.ads.ad.a.a.a(viewGroup, viewGroup, i2, this, this.u);
        }
    }
}
