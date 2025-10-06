package sg.bigo.ads.core.adview;

import sg.bigo.ads.api.AbstractC8990a;
import sg.bigo.ads.common.view.AdImageView;

/* renamed from: sg.bigo.ads.core.adview.a */
/* loaded from: classes4.dex */
public final class C9235a extends AbstractC9237c {
    public C9235a(AbstractC8990a<?> abstractC8990a) {
        super(abstractC8990a);
    }

    /* renamed from: a */
    public final void m31055a(String str, boolean z) {
        this.f27253a.removeAllViews();
        AdImageView adImageView = new AdImageView(this.f27253a.getContext());
        mo31058a(adImageView);
        adImageView.m30815a(str, z);
    }
}
