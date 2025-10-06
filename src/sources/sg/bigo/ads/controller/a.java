package sg.bigo.ads.controller;

import android.util.Pair;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.api.core.g;

/* loaded from: classes4.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    private final b f18769a;

    public a(b bVar) {
        this.f18769a = bVar;
    }

    @Override // sg.bigo.ads.controller.d
    public final void a(int i2, int i3, int i4, String str, Pair<sg.bigo.ads.api.b, i> pair) {
        b bVar = this.f18769a;
        if (bVar != null) {
            bVar.a(i2, i3, i4, str, pair);
        }
    }

    @Override // sg.bigo.ads.controller.d
    public final /* bridge */ /* synthetic */ void a(int i2, g gVar) {
        g gVar2 = gVar;
        b bVar = this.f18769a;
        if (bVar != null) {
            bVar.a(i2, gVar2);
        }
    }
}
