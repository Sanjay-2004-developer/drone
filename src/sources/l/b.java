package l;

import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.q;

/* loaded from: classes4.dex */
public class b extends a {
    @Override // l.a
    public void a(AdInfo adInfo, boolean z) {
        q.a().a(adInfo, z);
    }

    @Override // l.a
    public void a(Placement placement, AdInfo adInfo) {
        q.a().b(adInfo);
    }

    @Override // l.a
    public void b(AdInfo adInfo) {
        q.a().c(adInfo);
    }

    @Override // l.a
    public void e(AdInfo adInfo) {
        q.a().d(adInfo);
    }

    @Override // l.a
    public void f(AdInfo adInfo) {
        q.a().e(adInfo);
    }
}
