package sg.bigo.ads.controller;

import android.util.Pair;
import sg.bigo.ads.api.AbstractC9003b;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.api.p454a.InterfaceC8999i;

/* renamed from: sg.bigo.ads.controller.a */
/* loaded from: classes4.dex */
public final class C9138a implements InterfaceC9157b {

    /* renamed from: a */
    private final InterfaceC9157b f26541a;

    public C9138a(InterfaceC9157b interfaceC9157b) {
        this.f26541a = interfaceC9157b;
    }

    @Override // sg.bigo.ads.controller.InterfaceC9185d
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final void mo29674a(int i2, int i3, int i4, String str, Pair<AbstractC9003b, InterfaceC8999i> pair) {
        InterfaceC9157b interfaceC9157b = this.f26541a;
        if (interfaceC9157b != null) {
            interfaceC9157b.mo29674a(i2, i3, i4, str, pair);
        }
    }

    @Override // sg.bigo.ads.controller.InterfaceC9185d
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo29675a(int i2, C9011g c9011g) {
        C9011g c9011g2 = c9011g;
        InterfaceC9157b interfaceC9157b = this.f26541a;
        if (interfaceC9157b != null) {
            interfaceC9157b.mo29675a(i2, c9011g2);
        }
    }
}
