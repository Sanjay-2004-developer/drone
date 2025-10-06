package sg.bigo.ads.core.adview;

import sg.bigo.ads.common.view.AdImageView;

/* loaded from: classes4.dex */
public final class a extends c {
    public a(sg.bigo.ads.api.a<?> aVar) {
        super(aVar);
    }

    public final void a(String str, boolean z) {
        this.f19389a.removeAllViews();
        AdImageView adImageView = new AdImageView(this.f19389a.getContext());
        a(adImageView);
        adImageView.a(str, z);
    }
}
