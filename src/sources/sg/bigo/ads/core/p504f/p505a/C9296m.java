package sg.bigo.ads.core.p504f.p505a;

import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

/* renamed from: sg.bigo.ads.core.f.a.m */
/* loaded from: classes4.dex */
public final class C9296m {

    /* renamed from: a */
    Document f27534a;

    /* renamed from: a */
    public final List<C9287d> m31326a() {
        ArrayList arrayList = new ArrayList();
        Document document = this.f27534a;
        if (document == null) {
            return arrayList;
        }
        NodeList elementsByTagName = document.getElementsByTagName("Ad");
        for (int i2 = 0; i2 < elementsByTagName.getLength(); i2++) {
            arrayList.add(new C9287d(elementsByTagName.item(i2)));
        }
        return arrayList;
    }
}
