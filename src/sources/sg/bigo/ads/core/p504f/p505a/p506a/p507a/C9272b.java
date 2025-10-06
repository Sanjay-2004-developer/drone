package sg.bigo.ads.core.p504f.p505a.p506a.p507a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Node;
import sg.bigo.ads.core.p504f.C9268a;
import sg.bigo.ads.core.p504f.p505a.p506a.InterfaceC9278b;
import sg.bigo.ads.core.p504f.p505a.p506a.InterfaceC9280d;

/* renamed from: sg.bigo.ads.core.f.a.a.a.b */
/* loaded from: classes4.dex */
public final class C9272b implements InterfaceC9278b {

    /* renamed from: a */
    private final Node f27477a;

    /* renamed from: b */
    private List<InterfaceC9280d> f27478b;

    public C9272b(Node node) {
        this.f27477a = node;
    }

    @Override // sg.bigo.ads.core.p504f.p505a.p506a.InterfaceC9278b
    /* renamed from: a */
    public final List<InterfaceC9280d> mo31276a() {
        if (this.f27478b == null) {
            this.f27478b = new ArrayList();
            Iterator<Node> it = C9268a.m31268c(this.f27477a, "Companion").iterator();
            while (it.hasNext()) {
                this.f27478b.add(new C9274d(it.next()));
            }
        }
        return this.f27478b;
    }
}
