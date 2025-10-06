package sg.bigo.ads.api;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import sg.bigo.ads.api.core.InterfaceC9018n;
import sg.bigo.ads.common.p467h.InterfaceC9073e;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.core.adview.C9239e;
import sg.bigo.ads.core.p504f.p505a.C9299p;
import sg.bigo.ads.core.p508g.InterfaceC9301a;
import sg.bigo.ads.core.player.p513b.C9344b;

/* loaded from: classes4.dex */
public class MediaView extends AbstractC8990a<C9239e> {

    /* renamed from: sg.bigo.ads.api.MediaView$a */
    public interface InterfaceC8985a {
        /* renamed from: a */
        void mo29977a(boolean z);
    }

    public MediaView(Context context) {
        super(context);
    }

    public MediaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MediaView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // sg.bigo.ads.api.AbstractC8990a
    /* renamed from: a */
    protected final /* synthetic */ C9239e mo29963a() {
        return new C9239e(this);
    }

    /* renamed from: a */
    public final void m29971a(String str) {
        getViewImpl().m31065a(str);
    }

    /* renamed from: a */
    public final void m29972a(InterfaceC9018n interfaceC9018n, InterfaceC9073e interfaceC9073e) {
        getViewImpl().m31066a(interfaceC9018n, interfaceC9073e);
    }

    /* renamed from: a */
    public final void m29973a(InterfaceC9018n interfaceC9018n, C9299p c9299p, InterfaceC9301a interfaceC9301a) {
        getViewImpl().m31067a(interfaceC9018n, c9299p, interfaceC9301a);
    }

    /* renamed from: b */
    public final float m29974b(int i2, int i3) {
        C9239e viewImpl = getViewImpl();
        if (viewImpl.f27265c == null) {
            return 0.0f;
        }
        return viewImpl.m31064a() > viewImpl.m31068b() ? (((i3 * viewImpl.m31064a()) / viewImpl.m31068b()) * 1.0f) / i2 : (((i2 * viewImpl.m31068b()) / viewImpl.m31064a()) * 1.0f) / i3;
    }

    /* renamed from: b */
    public final InterfaceC8985a m29975b() {
        return getViewImpl();
    }

    /* renamed from: c */
    public final void m29976c() {
        C9239e viewImpl = getViewImpl();
        if (viewImpl.f27265c != null) {
            viewImpl.f27265c.setImageBitmap(null);
            viewImpl.f27265c.m30814a();
            viewImpl.f27265c = null;
        }
        if (viewImpl.f27264b != null) {
            C9344b c9344b = viewImpl.f27264b;
            C9080a.m30531a(0, 3, "VideoPlayView", "destroy player");
            c9344b.m31601a(false);
            c9344b.m31607l();
            c9344b.setOnEventListener(null);
            c9344b.f27882d = null;
            viewImpl.f27264b = null;
        }
    }

    public View getImage() {
        return getViewImpl().f27265c;
    }

    public VideoController getVideoController() {
        return getViewImpl().f27268f;
    }

    public void setMediaAreaClickable(boolean z) {
        getViewImpl().f27267e = Boolean.valueOf(z);
    }

    public void setOtherClickAreaClick(boolean z) {
        getViewImpl().f27266d = Boolean.valueOf(z);
    }
}
