package m;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private boolean f17427a = true;

    /* renamed from: b, reason: collision with root package name */
    private IronSourceError f17428b = null;

    public IronSourceError a() {
        return this.f17428b;
    }

    public void a(IronSourceError ironSourceError) {
        this.f17427a = false;
        this.f17428b = ironSourceError;
    }

    public boolean b() {
        return this.f17427a;
    }

    public void c() {
        this.f17427a = true;
        this.f17428b = null;
    }

    public String toString() {
        StringBuilder sb;
        if (b()) {
            sb = new StringBuilder("valid:");
            sb.append(this.f17427a);
        } else {
            sb = new StringBuilder("valid:");
            sb.append(this.f17427a);
            sb.append(", IronSourceError:");
            sb.append(this.f17428b);
        }
        return sb.toString();
    }
}
