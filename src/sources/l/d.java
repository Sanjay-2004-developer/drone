package l;

import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.b0;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;

/* loaded from: classes4.dex */
public class d extends a {
    @Override // l.a
    public void a(AdInfo adInfo) {
        b0.a().c(adInfo);
    }

    @Override // l.a
    public void a(AdInfo adInfo, boolean z) {
        b0.a().e(adInfo);
    }

    @Override // l.a
    public void a(IronSourceError ironSourceError, AdInfo adInfo) {
        b0.a().a(ironSourceError, adInfo);
    }

    @Override // l.a
    public void a(Placement placement, AdInfo adInfo) {
        b0.a().b(adInfo);
    }

    @Override // l.a
    public void d(AdInfo adInfo) {
        b0.a().d(adInfo);
    }

    @Override // l.a
    public void g(AdInfo adInfo) {
        b0.a().f(adInfo);
    }
}
