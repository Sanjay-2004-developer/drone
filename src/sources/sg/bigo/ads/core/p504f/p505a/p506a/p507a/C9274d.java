package sg.bigo.ads.core.p504f.p505a.p506a.p507a;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.ironsource.mediationsdk.metadata.C7069a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Node;
import sg.bigo.ads.common.utils.C9126k;
import sg.bigo.ads.core.p504f.C9268a;
import sg.bigo.ads.core.p504f.p505a.p506a.InterfaceC9270a;
import sg.bigo.ads.core.p504f.p505a.p506a.InterfaceC9279c;
import sg.bigo.ads.core.p504f.p505a.p506a.InterfaceC9280d;
import sg.bigo.ads.core.p504f.p505a.p506a.InterfaceC9283g;

/* renamed from: sg.bigo.ads.core.f.a.a.a.d */
/* loaded from: classes4.dex */
public final class C9274d implements InterfaceC9280d {

    /* renamed from: a */
    private final Node f27481a;

    /* renamed from: b */
    private final String f27482b;

    /* renamed from: c */
    private final int f27483c;

    /* renamed from: d */
    private final int f27484d;

    /* renamed from: g */
    private String f27487g;

    /* renamed from: h */
    private InterfaceC9270a f27488h;

    /* renamed from: i */
    private String f27489i;

    /* renamed from: e */
    private final List<InterfaceC9283g> f27485e = new ArrayList();

    /* renamed from: f */
    private final List<String> f27486f = new ArrayList();

    /* renamed from: j */
    private final List<InterfaceC9279c> f27490j = new ArrayList();

    public C9274d(Node node) {
        this.f27481a = node;
        this.f27482b = C9268a.m31270e(node, "id");
        this.f27483c = C9268a.m31269d(node, "width").intValue();
        this.f27484d = C9268a.m31269d(node, "height").intValue();
        m31278g();
    }

    /* renamed from: g */
    private void m31278g() {
        List<Node> m31267b = C9268a.m31267b(this.f27481a, "StaticResource", null, null);
        if (!C9126k.m30750a((Collection) m31267b)) {
            for (Node node : m31267b) {
                this.f27485e.add(new C9277g(C9268a.m31270e(node, "creativeType"), C9268a.m31261a(node)));
            }
        }
        List<Node> m31267b2 = C9268a.m31267b(this.f27481a, "IFrameResource", null, null);
        if (!C9126k.m30750a((Collection) m31267b2)) {
            Iterator<Node> it = m31267b2.iterator();
            while (it.hasNext()) {
                this.f27485e.add(new C9276f(C9268a.m31265b(it.next())));
            }
        }
        List<Node> m31267b3 = C9268a.m31267b(this.f27481a, "HTMLResource", null, null);
        if (!C9126k.m30750a((Collection) m31267b3)) {
            Iterator<Node> it2 = m31267b3.iterator();
            while (it2.hasNext()) {
                this.f27485e.add(new C9275e(C9268a.m31265b(it2.next())));
            }
        }
        Node m31263a = C9268a.m31263a(this.f27481a, "AltText", null, null);
        if (m31263a != null) {
            this.f27487g = C9268a.m31265b(m31263a);
        }
        Node m31263a2 = C9268a.m31263a(this.f27481a, "AdParameters", null, null);
        if (m31263a2 != null) {
            this.f27488h = new C9271a(TextUtils.equals(C9268a.m31270e(m31263a2, "xmlEncoded"), C7069a.f16126e), C9268a.m31265b(m31263a2));
        }
        Node m31263a3 = C9268a.m31263a(this.f27481a, "CompanionClickThrough", null, null);
        if (m31263a3 != null) {
            this.f27489i = C9268a.m31261a(m31263a3);
        }
        List<Node> m31267b4 = C9268a.m31267b(this.f27481a, "CompanionClickTracking", null, null);
        if (!C9126k.m30750a((Collection) m31267b4)) {
            for (Node node2 : m31267b4) {
                this.f27490j.add(new C9273c(C9268a.m31270e(node2, "id"), C9268a.m31261a(node2)));
            }
        }
        Node m31263a4 = C9268a.m31263a(this.f27481a, "TrackingEvents", null, null);
        if (m31263a4 != null) {
            List<Node> m31267b5 = C9268a.m31267b(m31263a4, "Tracking", NotificationCompat.CATEGORY_EVENT, Arrays.asList("creativeView"));
            if (C9126k.m30750a((Collection) m31267b5)) {
                return;
            }
            Iterator<Node> it3 = m31267b5.iterator();
            while (it3.hasNext()) {
                String m31261a = C9268a.m31261a(it3.next());
                if (!TextUtils.isEmpty(m31261a)) {
                    this.f27486f.add(m31261a);
                }
            }
        }
    }

    @Override // sg.bigo.ads.core.p504f.p505a.p506a.InterfaceC9280d
    /* renamed from: a */
    public final int mo31279a() {
        return this.f27483c;
    }

    @Override // sg.bigo.ads.core.p504f.p505a.p506a.InterfaceC9280d
    /* renamed from: b */
    public final int mo31280b() {
        return this.f27484d;
    }

    @Override // sg.bigo.ads.core.p504f.p505a.p506a.InterfaceC9280d
    /* renamed from: c */
    public final List<InterfaceC9283g> mo31281c() {
        return this.f27485e;
    }

    @Override // sg.bigo.ads.core.p504f.p505a.p506a.InterfaceC9280d
    /* renamed from: d */
    public final String mo31282d() {
        return this.f27489i;
    }

    @Override // sg.bigo.ads.core.p504f.p505a.p506a.InterfaceC9280d
    /* renamed from: e */
    public final List<InterfaceC9279c> mo31283e() {
        return this.f27490j;
    }

    @Override // sg.bigo.ads.core.p504f.p505a.p506a.InterfaceC9280d
    /* renamed from: f */
    public final List<String> mo31284f() {
        return this.f27486f;
    }
}
