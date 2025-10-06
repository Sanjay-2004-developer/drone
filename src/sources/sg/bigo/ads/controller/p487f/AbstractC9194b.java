package sg.bigo.ads.controller.p487f;

import android.app.Activity;
import android.content.Intent;
import sg.bigo.ads.api.core.BaseAdActivityImpl;
import sg.bigo.ads.controller.p488g.C9204d;
import sg.bigo.ads.p447ad.AbstractC8940b;

/* renamed from: sg.bigo.ads.controller.f.b */
/* loaded from: classes4.dex */
public abstract class AbstractC9194b<T extends AbstractC8940b<?>> extends BaseAdActivityImpl {

    /* renamed from: D */
    protected T f26971D;

    protected AbstractC9194b(Activity activity) {
        super(activity);
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: A */
    public void mo29587A() {
        try {
            this.f26971D = (T) C9204d.m30963b(this.f26047C.getIntent().getIntExtra("ad_identifier", -1));
        } catch (Exception unused) {
        }
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: F */
    public void mo29588F() {
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: a */
    public final void mo30057a(int i2, int i3, Intent intent) {
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: d */
    public void mo29727d() {
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: e */
    public void mo29728e() {
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: x */
    public void mo29744x() {
        T t = this.f26971D;
        if (t != null) {
            C9204d.m30964c(t.hashCode());
        }
    }
}
