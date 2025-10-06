package sg.bigo.ads.core.player.p513b;

import android.content.Context;
import android.widget.FrameLayout;
import sg.bigo.ads.core.p508g.InterfaceC9301a;

/* renamed from: sg.bigo.ads.core.player.b.c */
/* loaded from: classes4.dex */
public abstract class AbstractC9345c extends FrameLayout {

    /* renamed from: a */
    private InterfaceC9301a f27917a;

    public AbstractC9345c(Context context) {
        super(context);
    }

    /* renamed from: a */
    public final void m31611a(String str, int[] iArr) {
        InterfaceC9301a interfaceC9301a = this.f27917a;
        if (interfaceC9301a != null) {
            interfaceC9301a.mo29533a(str, iArr);
        }
    }

    public void setOnEventListener(InterfaceC9301a interfaceC9301a) {
        this.f27917a = interfaceC9301a;
    }
}
