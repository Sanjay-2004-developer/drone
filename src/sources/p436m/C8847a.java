package p436m;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: m.a */
/* loaded from: classes4.dex */
public class C8847a {

    /* renamed from: a */
    private boolean f25103a = true;

    /* renamed from: b */
    private IronSourceError f25104b = null;

    /* renamed from: a */
    public IronSourceError m29379a() {
        return this.f25104b;
    }

    /* renamed from: a */
    public void m29380a(IronSourceError ironSourceError) {
        this.f25103a = false;
        this.f25104b = ironSourceError;
    }

    /* renamed from: b */
    public boolean m29381b() {
        return this.f25103a;
    }

    /* renamed from: c */
    public void m29382c() {
        this.f25103a = true;
        this.f25104b = null;
    }

    public String toString() {
        StringBuilder sb;
        if (m29381b()) {
            sb = new StringBuilder("valid:");
            sb.append(this.f25103a);
        } else {
            sb = new StringBuilder("valid:");
            sb.append(this.f25103a);
            sb.append(", IronSourceError:");
            sb.append(this.f25104b);
        }
        return sb.toString();
    }
}
