package sg.bigo.ads.core.f.a.a.a;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Node;
import sg.bigo.ads.common.utils.k;

/* loaded from: classes4.dex */
public final class d implements sg.bigo.ads.core.f.a.a.d {

    /* renamed from: a, reason: collision with root package name */
    private final Node f19615a;

    /* renamed from: b, reason: collision with root package name */
    private final String f19616b;

    /* renamed from: c, reason: collision with root package name */
    private final int f19617c;

    /* renamed from: d, reason: collision with root package name */
    private final int f19618d;

    /* renamed from: g, reason: collision with root package name */
    private String f19621g;

    /* renamed from: h, reason: collision with root package name */
    private sg.bigo.ads.core.f.a.a.a f19622h;

    /* renamed from: i, reason: collision with root package name */
    private String f19623i;

    /* renamed from: e, reason: collision with root package name */
    private final List<sg.bigo.ads.core.f.a.a.g> f19619e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private final List<String> f19620f = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private final List<sg.bigo.ads.core.f.a.a.c> f19624j = new ArrayList();

    public d(Node node) {
        this.f19615a = node;
        this.f19616b = sg.bigo.ads.core.f.a.e(node, "id");
        this.f19617c = sg.bigo.ads.core.f.a.d(node, "width").intValue();
        this.f19618d = sg.bigo.ads.core.f.a.d(node, "height").intValue();
        g();
    }

    private void g() {
        List<Node> b2 = sg.bigo.ads.core.f.a.b(this.f19615a, "StaticResource", null, null);
        if (!k.a((Collection) b2)) {
            for (Node node : b2) {
                this.f19619e.add(new g(sg.bigo.ads.core.f.a.e(node, "creativeType"), sg.bigo.ads.core.f.a.a(node)));
            }
        }
        List<Node> b3 = sg.bigo.ads.core.f.a.b(this.f19615a, "IFrameResource", null, null);
        if (!k.a((Collection) b3)) {
            Iterator<Node> it = b3.iterator();
            while (it.hasNext()) {
                this.f19619e.add(new f(sg.bigo.ads.core.f.a.b(it.next())));
            }
        }
        List<Node> b4 = sg.bigo.ads.core.f.a.b(this.f19615a, "HTMLResource", null, null);
        if (!k.a((Collection) b4)) {
            Iterator<Node> it2 = b4.iterator();
            while (it2.hasNext()) {
                this.f19619e.add(new e(sg.bigo.ads.core.f.a.b(it2.next())));
            }
        }
        Node a2 = sg.bigo.ads.core.f.a.a(this.f19615a, "AltText", null, null);
        if (a2 != null) {
            this.f19621g = sg.bigo.ads.core.f.a.b(a2);
        }
        Node a3 = sg.bigo.ads.core.f.a.a(this.f19615a, "AdParameters", null, null);
        if (a3 != null) {
            this.f19622h = new a(TextUtils.equals(sg.bigo.ads.core.f.a.e(a3, "xmlEncoded"), com.ironsource.mediationsdk.metadata.a.f10009e), sg.bigo.ads.core.f.a.b(a3));
        }
        Node a4 = sg.bigo.ads.core.f.a.a(this.f19615a, "CompanionClickThrough", null, null);
        if (a4 != null) {
            this.f19623i = sg.bigo.ads.core.f.a.a(a4);
        }
        List<Node> b5 = sg.bigo.ads.core.f.a.b(this.f19615a, "CompanionClickTracking", null, null);
        if (!k.a((Collection) b5)) {
            for (Node node2 : b5) {
                this.f19624j.add(new c(sg.bigo.ads.core.f.a.e(node2, "id"), sg.bigo.ads.core.f.a.a(node2)));
            }
        }
        Node a5 = sg.bigo.ads.core.f.a.a(this.f19615a, "TrackingEvents", null, null);
        if (a5 != null) {
            List<Node> b6 = sg.bigo.ads.core.f.a.b(a5, "Tracking", NotificationCompat.CATEGORY_EVENT, Arrays.asList("creativeView"));
            if (k.a((Collection) b6)) {
                return;
            }
            Iterator<Node> it3 = b6.iterator();
            while (it3.hasNext()) {
                String a6 = sg.bigo.ads.core.f.a.a(it3.next());
                if (!TextUtils.isEmpty(a6)) {
                    this.f19620f.add(a6);
                }
            }
        }
    }

    @Override // sg.bigo.ads.core.f.a.a.d
    public final int a() {
        return this.f19617c;
    }

    @Override // sg.bigo.ads.core.f.a.a.d
    public final int b() {
        return this.f19618d;
    }

    @Override // sg.bigo.ads.core.f.a.a.d
    public final List<sg.bigo.ads.core.f.a.a.g> c() {
        return this.f19619e;
    }

    @Override // sg.bigo.ads.core.f.a.a.d
    public final String d() {
        return this.f19623i;
    }

    @Override // sg.bigo.ads.core.f.a.a.d
    public final List<sg.bigo.ads.core.f.a.a.c> e() {
        return this.f19624j;
    }

    @Override // sg.bigo.ads.core.f.a.a.d
    public final List<String> f() {
        return this.f19620f;
    }
}
