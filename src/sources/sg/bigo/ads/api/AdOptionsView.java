package sg.bigo.ads.api;

import android.content.Context;
import android.util.AttributeSet;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.core.adview.C9236b;

/* loaded from: classes4.dex */
public class AdOptionsView extends AbstractC8990a<C9236b> {
    public AdOptionsView(Context context) {
        super(context);
    }

    public AdOptionsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AdOptionsView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // sg.bigo.ads.api.AbstractC8990a
    /* renamed from: a */
    protected final /* synthetic */ C9236b mo29963a() {
        return new C9236b(this);
    }

    /* renamed from: a */
    public final void m29965a(InterfaceC9007c interfaceC9007c, String str) {
        getViewImpl().m31056a(interfaceC9007c, str);
    }
}
