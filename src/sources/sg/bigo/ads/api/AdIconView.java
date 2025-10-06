package sg.bigo.ads.api;

import android.content.Context;
import android.util.AttributeSet;
import sg.bigo.ads.core.adview.C9235a;

@Deprecated
/* loaded from: classes4.dex */
public class AdIconView extends AbstractC8990a<C9235a> {
    public AdIconView(Context context) {
        super(context);
    }

    public AdIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AdIconView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // sg.bigo.ads.api.AbstractC8990a
    /* renamed from: a */
    protected final /* synthetic */ C9235a mo29963a() {
        return new C9235a(this);
    }

    /* renamed from: a */
    public final void m29964a(String str, boolean z) {
        getViewImpl().m31055a(str, z);
    }
}
