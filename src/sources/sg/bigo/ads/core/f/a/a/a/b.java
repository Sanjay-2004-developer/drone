package sg.bigo.ads.core.f.a.a.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Node;

/* loaded from: classes4.dex */
public final class b implements sg.bigo.ads.core.f.a.a.b {

    /* renamed from: a, reason: collision with root package name */
    private final Node f19611a;

    /* renamed from: b, reason: collision with root package name */
    private List<sg.bigo.ads.core.f.a.a.d> f19612b;

    public b(Node node) {
        this.f19611a = node;
    }

    @Override // sg.bigo.ads.core.f.a.a.b
    public final List<sg.bigo.ads.core.f.a.a.d> a() {
        if (this.f19612b == null) {
            this.f19612b = new ArrayList();
            Iterator<Node> it = sg.bigo.ads.core.f.a.c(this.f19611a, "Companion").iterator();
            while (it.hasNext()) {
                this.f19612b.add(new d(it.next()));
            }
        }
        return this.f19612b;
    }
}
